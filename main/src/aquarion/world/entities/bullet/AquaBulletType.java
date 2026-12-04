package aquarion.world.entities.bullet;

import aquarion.world.graphics.StyledTrail;
import arc.Events;
import arc.graphics.Color;
import arc.math.Angles;
import arc.math.Mathf;
import arc.math.geom.Geometry;
import arc.math.geom.Point2;
import arc.math.geom.Rect;
import arc.struct.ObjectMap;
import arc.struct.Seq;
import arc.util.Time;
import mindustry.content.StatusEffects;
import mindustry.entities.Fires;
import mindustry.entities.Units;
import mindustry.entities.bullet.BasicBulletType;
import mindustry.entities.units.WeaponMount;
import mindustry.game.EventType;
import mindustry.gen.*;
import mindustry.world.Tile;
import mindustry.world.blocks.defense.turrets.Turret;

import static mindustry.Vars.tilesize;
import static mindustry.Vars.world;

public class AquaBulletType extends BasicBulletType {
    /** Same gradient and wave settings as AquaUnitType's trails. */
    public Color trailTailColor;
    public float trailTailAlpha = 0f;
    public float trailWaveAmplitude = 0f;
    public float trailWaveScale = 12f;
    public float trailWaveCycles = 2f;
    public float trailWavePhase = 0f;
    /** This bullet will hit allied units instead of enemies **/
    public boolean targetAllied = false;
    private final Rect alliedQuery = new Rect();
    @Override
    public void updateTrail(Bullet bullet){
        if(!mindustry.Vars.headless && trailLength > 0){
            if(!(bullet.trail instanceof StyledTrail)) bullet.trail = new StyledTrail(trailLength);
            StyledTrail trail = (StyledTrail)bullet.trail;
            trail.tailColor = trailTailColor;
            trail.tailAlpha = trailTailAlpha;
            trail.waveAmplitude = trailWaveAmplitude;
            trail.waveScale = trailWaveScale;
            trail.waveCycles = trailWaveCycles;
            trail.wavePhase = bullet.id * 0.37f + trailWavePhase;
        }
        super.updateTrail(bullet);
    }

    public AquaBulletType(float speed, float damage, String bulletSprite){
        super(speed, damage);
        this.sprite = bulletSprite;
    }
    public AquaBulletType(float speed, float damage){
        super(speed, damage);
    }

    @Override
    public void init(){
        super.init();
        // Allied-target bullets use the unit-only collision path below.
        if(targetAllied) collides = false;
    }
    //Can this bullet extinguish fires?
    public boolean extinguishFires = false;
    public float extinguishIntensity = 150;
    //Determines if the bullet should follow the parent unit's rotation'
    public boolean followParentRotation = false;
    //Recoil rotation behavior
    public boolean shouldRecoilRotation = false;
    public float rotationRecoil = 180;
    public float rotationRecoilTime = 60;
    public boolean flipRotationRecoil = true;
    public static class rotting {
        public float remaining;
        public float perTick;
        public Unit owner;
    }

    //Really jank.
    public static ObjectMap<WeaponMount, Seq<rotting>> tasks = new ObjectMap<>();
    //Really jank.
    public static ObjectMap<Turret.TurretBuild, Seq<rotting>> turtasks = new ObjectMap<>();
    static {
        Events.run(EventType.Trigger.update, AquaBulletType::updateRotationRecoil);
        Events.on(EventType.ResetEvent.class, event -> {
            tasks.clear();
            turtasks.clear();
        });
    }

    private static float recoilStep(rotting task){
        return Math.copySign(Math.min(task.perTick * Time.delta, Math.abs(task.remaining)), task.remaining);
    }

    private static void updateRotationRecoil(){
        var mounts = tasks.entries();
        while(mounts.hasNext()){
            var entry = mounts.next();
            WeaponMount mount = entry.key;
            Seq<rotting> list = entry.value;
            for(int i = list.size - 1; i >= 0; i--){
                rotting task = list.get(i);
                if(task.owner == null || !task.owner.isAdded() || task.owner.dead){
                    list.remove(i);
                    continue;
                }
                float step = recoilStep(task);
                if(mount.weapon.rotate){
                    mount.rotation += step;
                }else{
                    task.owner.rotation += step;
                }
                task.remaining -= step;
                if(Math.abs(task.remaining) <= 0.0001f) list.remove(i);
            }
            if(list.isEmpty()) mounts.remove();
        }

        var turrets = turtasks.entries();
        while(turrets.hasNext()){
            var entry = turrets.next();
            Seq<rotting> list = entry.value;
            if(!entry.key.isAdded() || entry.key.dead()){
                turrets.remove();
                continue;
            }
            for(int i = list.size - 1; i >= 0; i--){
                rotting task = list.get(i);
                float step = recoilStep(task);
                entry.key.rotation += step;
                task.remaining -= step;
                if(Math.abs(task.remaining) <= 0.0001f) list.remove(i);
            }
            if(list.isEmpty()) turrets.remove();
        }
    }
    @Override
    public void init(Bullet b) {
        super.init(b);
        //Unit code for mount rotation recoil behavior
        if (shouldRecoilRotation) {
            if ((b.owner instanceof Unit u)) {
                for (WeaponMount mount : u.mounts) {
                    if (mount.weapon.bullet == this) {
                        rotting task = new rotting();
                        task.remaining = flipRotationRecoil ? mount.totalShots % 2 == 0 ? rotationRecoil : -rotationRecoil : rotationRecoil;
                        task.perTick = Math.abs(rotationRecoil) / Math.max(rotationRecoilTime, 0.001f);
                        task.owner = u;
                        tasks.get(mount, Seq::new).add(task);
                    }
                }
            }
            //Turret support for rotation recoil behavior
            if (b.owner instanceof Turret.TurretBuild turret) {
                rotting task = new rotting();
                task.remaining = flipRotationRecoil ? turret.totalShots % 2 == 0 ? rotationRecoil : -rotationRecoil : rotationRecoil;
                task.perTick = Math.abs(rotationRecoil) / Math.max(rotationRecoilTime, 0.001f);
                turtasks.get(turret, Seq::new).add(task);
            }
        }
    }
    @Override
    public void update(Bullet b){
        super.update(b);

        if(targetAllied && b.isAdded()) collideAlliedUnit(b);

        if(followParentRotation) {
            float rot = (b.owner instanceof Unitc c) ? c.rotation() : (b.owner instanceof Turret.TurretBuild turret) ? turret.rotation : 0;
            b.vel.setAngle(rot).setLength(speed);
            b.rotation(rot);
        }
        if(extinguishFires){
            Tile tile = world.tileWorld(b.x, b.y);
            if(tile != null && Fires.has(tile.x, tile.y)){
                Fires.extinguish(tile, 100f);
                b.remove();
                hit(b);
            }
        }
    }
    @Override
    public void hit(Bullet b, float hitx, float hity, boolean createFrags){
        super.hit(b,hitx,hity,createFrags);
        if(extinguishFires){
            Fires.extinguish(world.tileWorld(hitx, hity), extinguishIntensity);
            for(Point2 p : Geometry.d4){
                Fires.extinguish(world.tileWorld(hitx + p.x * tilesize, hity + p.y * tilesize), extinguishIntensity);
            }
        }
    }
    @Override
    public void updateHoming(Bullet b){
        if(targetAllied){
            if(homingPower > 0.0001f && b.time >= homingDelay){
                float realAimX = b.aimX < 0 ? b.x : b.aimX;
                float realAimY = b.aimY < 0 ? b.y : b.aimY;
                Unit target = Units.closest(b.team, realAimX, realAimY, homingRange,
                    e -> e != null && e.team == b.team && e.checkTarget(collidesAir, collidesGround) && !b.hasCollided(e.id));

                if(target != null){
                    b.vel.setAngle(Angles.moveToward(b.rotation(), b.angleTo(target), homingPower * Time.delta * 50f));
                }
            }

            if(followAimSpeed > 0f && b.shooter instanceof Unit u){
                float angle = b.angleTo(u.aimX, u.aimY);
                b.vel.setAngle(Angles.moveToward(b.vel.angle(), angle, followAimSpeed * Time.delta));
            }
        } else {
            super.updateHoming(b);
        }
    }

    private void collideAlliedUnit(Bullet bullet){
        float x1 = bullet.lastX, y1 = bullet.lastY, x2 = bullet.x, y2 = bullet.y;
        float dx = x2 - x1, dy = y2 - y1;
        float len2 = dx * dx + dy * dy;
        float pad = Math.max(hitSize, 4f) + 256f;
        alliedQuery.set(Math.min(x1, x2) - pad, Math.min(y1, y2) - pad,
            Math.abs(dx) + pad * 2f, Math.abs(dy) + pad * 2f);

        Unit[] target = {null};
        float[] bestT = {Float.MAX_VALUE}, hitX = {x2}, hitY = {y2};
        Groups.unit.intersect(alliedQuery.x, alliedQuery.y, alliedQuery.width, alliedQuery.height, unit -> {
            if(unit.team != bullet.team || unit.dead || !unit.hittable() || !unit.checkTarget(collidesAir, collidesGround)
                || bullet.hasCollided(unit.id())) return;

            float radius = (unit.hitSize + hitSize) / 2f;
            float t = len2 <= 0.0001f ? 0f : Mathf.clamp(((unit.x - x1) * dx + (unit.y - y1) * dy) / len2);
            float px = x1 + dx * t, py = y1 + dy * t;
            if(unit.dst2(px, py) <= radius * radius && t < bestT[0]){
                target[0] = unit;
                bestT[0] = t;
                hitX[0] = px;
                hitY[0] = py;
            }
        });

        Unit unit = target[0];
        if(unit == null) return;

        hit(bullet, hitX[0], hitY[0]);
        if(!pierce || (pierceCap >= 0 && bullet.collided.size + 1 >= pierceCap)){
            bullet.remove();
        }else{
            bullet.collided.add(unit.id());
        }
        if(heals()){
            healEffect.at(unit.x, unit.y, 0f, healColor);
            unit.heal(healPercent / 100f * unit.maxHealth() + healAmount);
            if(status != StatusEffects.none && Mathf.chance(statusChance)) unit.apply(status, statusDuration);
        }else{
            hitEntity(bullet, unit, unit.health());
            // The standard hitEntity path may not leave the allied target with
            // the configured effect, so make sure allied-target bullets do.
            if(status != StatusEffects.none && !unit.hasEffect(status) && Mathf.chance(statusChance)){
                unit.apply(status, statusDuration);
            }
        }
    }

    @Override
    public void createSplashDamage(Bullet b, float x, float y){
        if(!targetAllied){
            super.createSplashDamage(b, x, y);
            return;
        }
        if(splashDamageRadius <= 0f || b.absorbed) return;

        Rect area = alliedQuery.setSize(splashDamageRadius * 2f).setCenter(x, y);
        Groups.unit.intersect(area.x, area.y, area.width, area.height, unit -> {
            if(unit.team != b.team || unit.dead || !unit.hittable() || !unit.checkTarget(collidesAir, collidesGround)
                || !unit.within(x, y, splashDamageRadius)) return;

            if(heals()){
                healEffect.at(unit.x, unit.y, 0f, healColor);
                unit.heal(healPercent / 100f * unit.maxHealth() + healAmount);
            }else if(splashDamage > 0f){
                float amount = splashDamage * b.damageMultiplier();
                if(splashDamagePierce){
                    unit.damagePierce(amount);
                }else if(armorMultiplier != 1f){
                    unit.damageArmorMult(amount, armorMultiplier);
                }else{
                    unit.damage(amount);
                }
            }
            if(status != StatusEffects.none && Mathf.chance(statusChance)){
                unit.apply(status, statusDuration);
            }
        });
    }

    @Override
    public boolean testCollision(Bullet bullet, Building tile){
        if(targetAllied){
            return false;
        }
        return super.testCollision(bullet, tile);
    }
}
