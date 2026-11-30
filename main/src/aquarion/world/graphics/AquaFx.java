package aquarion.world.graphics;

import aquarion.content.AquaItems;
import aquarion.content.AquaLiquids;
import aquarion.content.AquaStatuses;
import aquarion.world.blocks.units.UnitBlock;
import arc.Core;
import arc.func.Floatc2;
import arc.graphics.Blending;
import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Fill;
import arc.graphics.g2d.Lines;
import arc.graphics.g2d.TextureRegion;
import arc.math.Angles;
import arc.math.Interp;
import arc.math.Mathf;
import arc.math.Rand;
import arc.math.geom.Vec2;
import arc.struct.Seq;
import arc.util.Time;
import arc.util.Tmp;
import mindustry.content.Liquids;
import mindustry.entities.Effect;
import mindustry.entities.effect.MultiEffect;
import mindustry.entities.effect.ParticleEffect;
import mindustry.entities.effect.SeqEffect;
import mindustry.gen.Building;
import mindustry.graphics.Drawf;
import mindustry.graphics.Layer;
import mindustry.graphics.Pal;
import mindustry.type.Item;
import mindustry.world.Block;
import mindustry.world.blocks.payloads.Payload;

import static arc.graphics.g2d.Draw.*;
import static arc.graphics.g2d.Lines.lineAngle;
import static arc.graphics.g2d.Lines.stroke;
import static arc.math.Angles.*;
import static mindustry.Vars.world;


public class AquaFx {
    /** Rotation is splash size; particle variation is stable for the lifetime of each splash. */
    public static final Effect waterSplash = new Effect(40f, 240f, e -> {
        float scale = e.rotation;
        e.lifetime = 25f + scale * 10f;
        Draw.color(e.color, Color.white, 0.35f);
        Lines.stroke(e.fout() * 1.2f);
        Lines.circle(e.x, e.y, (2f + e.fin() * 8f) * scale);
        int droplets = Mathf.clamp((int)(6 + scale * 4), 6, 24);
        for(int i = 0; i < droplets; i++){
            float angle = randomParticle(e.id * 17L + i, 360f);
            float distance = randomParticle(e.id * 31L + i, 4f, 14f) * scale * e.fin();
            float lift = Mathf.sin(e.fin() * Mathf.PI) * randomParticle(e.id * 43L + i, 3f, 8f) * scale;
            Fill.circle(e.x + Angles.trnsx(angle, distance), e.y + Angles.trnsy(angle, distance) + lift,
                e.fout() * scale * randomParticle(e.id * 59L + i, 0.6f, 1.4f));
        }
        Draw.reset();
    }).layer(Layer.effect);

    public static final Effect weaponDebris = new Effect(180f, 600f, e -> {
        if(!(e.data instanceof WeaponDebrisState part)) return;
        float flight = Mathf.clamp(e.time / part.flightTime);
        float travel = 1f - (1f - flight) * (1f - flight);
        float x = e.x + Angles.trnsx(part.angle, part.distance * travel);
        float y = e.y + Angles.trnsy(part.angle, part.distance * travel);
        float sink = Mathf.clamp((e.time - part.flightTime) / part.sinkTime);
        float lift = Mathf.sin(flight * Mathf.PI) * part.height;
        float rotation = e.rotation + part.spin * travel;
        if(flight < 1f){
            var tile = world.tileWorld(x, y);
            if(tile != null && tile.floor().canShadow){
                Draw.z(Layer.debris - 0.01f);
                Draw.color(Pal.shadow);
                Draw.alpha(Pal.shadow.a * Mathf.lerp(0.8f, 0.4f, lift / part.height));
                float shadowScale = 1f - lift / part.height * 0.15f;
                Draw.rect(part.region, x - lift * 0.25f, y - lift * 0.25f,
                    part.region.width * part.region.scl() * part.scaleX * shadowScale,
                    part.region.height * part.region.scl() * part.scaleY * shadowScale, rotation);
                Draw.reset();
            }
        }
        Draw.z(Layer.debris);
        Draw.color(Color.white);
        if(part.waterLanding){
            Draw.alpha(1f - sink * sink);
            y -= sink * Math.min(part.spriteSize * 0.25f, 6f);
        }else{
            Draw.alpha(Mathf.clamp(e.fout() * 5f));
        }
        Draw.rect(part.region, x, y + lift, part.region.width * part.region.scl() * part.scaleX,
            part.region.height * part.region.scl() * part.scaleY, rotation);
        Draw.reset();
    });
    public static void scatterWeaponDebris(TextureRegion region, float x, float y, float rotation,
                                          float scaleX, float scaleY, float unitSize){
        if(mindustry.Vars.headless || region == null || !region.found() || !Core.settings.getBool("effects", true)) return;
        var part = new WeaponDebrisState();
        part.region = region;
        part.scaleX = scaleX;
        part.scaleY = scaleY;
        part.spriteSize = Math.max(region.width * Math.abs(scaleX), region.height * Math.abs(scaleY)) * region.scl();
        float relativeSize = Mathf.clamp(Mathf.sqrt(Math.max(unitSize, 1f) / Math.max(part.spriteSize, 1f)), 0.6f, 1.6f);
        part.angle = Mathf.random(360f);
        part.distance = Mathf.clamp((unitSize * 1.2f + part.spriteSize * 0.4f + 8f) * relativeSize * Mathf.random(0.65f, 1.5f), 8f, 180f);
        part.flightTime = Mathf.clamp(Mathf.random(20f, 35f) + Mathf.sqrt(part.distance) * 3f, 25f, 85f);
        part.height = Mathf.clamp(part.distance * Mathf.random(0.15f, 0.35f) + part.spriteSize * 0.2f, 4f, 35f);
        part.spin = Mathf.range(300f) * relativeSize;
        part.sinkTime = Mathf.clamp((35f + part.spriteSize * 2f) * Mathf.random(0.8f, 1.3f), 35f, 120f);
        part.splashScale = Mathf.clamp((Mathf.sqrt(part.spriteSize) * 0.25f + unitSize * 0.012f)
            * Mathf.clamp(part.distance / part.flightTime, 0.6f, 2f) * Mathf.random(0.8f, 1.25f), 0.35f, 3f);
        part.effect = weaponDebris;
        part.data = part;
        part.lifetime = part.flightTime + part.sinkTime;
        part.rotation = rotation;
        part.set(x, y);
        part.add();
    }
    private static class WeaponDebrisState extends mindustry.gen.EffectState{
        TextureRegion region;
        float scaleX, scaleY, spriteSize, angle, distance, flightTime, height, spin, sinkTime, splashScale, bubbleTimer;
        boolean landed, waterLanding;
        Color waterColor;

        @Override public void update(){
            float impactX = x + Angles.trnsx(angle, distance);
            float impactY = y + Angles.trnsy(angle, distance);
            if(!landed && time + Time.delta >= flightTime){
                landed = true;
                var tile = world.tileWorld(impactX, impactY);
                if(tile != null && tile.floor().isLiquid && !tile.block().solid){
                    waterLanding = true;
                    waterColor = tile.floor().mapColor.cpy();
                    waterSplash.at(impactX, impactY, splashScale, waterColor);
                    mindustry.content.Fx.bubble.at(impactX, impactY, splashScale * 4f, waterColor);
                }else if(tile != null){
                    legStepDust.at(impactX, impactY, Mathf.clamp(splashScale * Mathf.random(0.7f, 1.1f), 0.3f, 2.5f),
                        tile.floor().mapColor);
                }
            }
            if(waterLanding){
                bubbleTimer -= Time.delta;
                if(bubbleTimer <= 0f){
                    bubbleTimer = Mathf.random(9f, 20f);
                    float radius = Math.min(spriteSize * 0.3f, 10f);
                    mindustry.content.Fx.bubble.at(impactX + Mathf.range(radius), impactY + Mathf.range(radius),
                        splashScale * 3f, waterColor);
                }
            }
            super.update();
        }
    }
    public static Effect itemVortex(arc.func.Floatp halfWidth, float duration, float turns){
        return new Effect(duration, 240f, e -> {
            if(!(e.data instanceof Item item) || item.fullIcon == null) return;
            float maxSize = Math.max(item.fullIcon.width, item.fullIcon.height);
            if(maxSize <= 0f) return;
            float edge = halfWidth.get() / Math.max(Math.abs(Mathf.cosDeg(e.rotation)), Math.abs(Mathf.sinDeg(e.rotation)));
            float radius = edge * e.fout();
            float angle = e.rotation + turns * 360f * e.fin() * e.fin();
            float x = e.x + Angles.trnsx(angle, radius), y = e.y + Angles.trnsy(angle, radius);
            float progress = e.fin();
            float scale = 10f * 4f * progress * (1f - progress) / maxSize;
            Draw.color(Color.white);
            Draw.rect(item.fullIcon, x, y, item.fullIcon.width * scale, item.fullIcon.height * scale, angle);
            Draw.reset();
        }).layer(Layer.power - 2f);
    }

    //Intellij banned me from AquaPal
    private static final Color  smoke1 = Color.valueOf("4a4848"), smoke2 = Color.valueOf("989592"),smoke3 = Color.valueOf("706c59");
    private static final Color fire1 = Color.valueOf("ff6b26"), fire2 = Color.valueOf("ffce75"), fire3 = Color.valueOf("ff681c");

    /** Stable per-particle sample in [0, 1), independent of the shared random state. */
    public static float randomParticle(long seed){
        seed = (seed ^ (seed >>> 30)) * 0xbf58476d1ce4e5b9L;
        seed = (seed ^ (seed >>> 27)) * 0x94d049bb133111ebL;
        seed ^= seed >>> 31;
        return (seed >>> 40) / 16777216f;
    }

    public static float randomParticle(long seed, float max){
        return randomParticle(seed) * max;
    }

    public static float randomParticle(long seed, float min, float max){
        return Mathf.lerp(min, max, randomParticle(seed));
    }

    public static void Flash(float elapsed){
        if(elapsed > 135f) return;
        float white = 1f - Mathf.clamp((elapsed - 23f) / 22f);
        float glow = Mathf.clamp((135f - elapsed) / 90f) * 0.16f;
        Draw.z(Layer.end - 0.1f);
        Draw.color(Color.white, fire2, Mathf.clamp((elapsed - 45f) / 60f));
        Draw.alpha(Math.max(white, glow));
        Fill.rect(Core.camera.position.x, Core.camera.position.y, Core.camera.width + 4f, Core.camera.height + 4f);
        Draw.reset();
    }

    public static final Effect nuclearFireball = mindustry.content.Fx.impactReactorExplosion;

    public static final Effect hitIncend2 = new Effect(600f, 320f, e -> {
        Building target = world.buildWorld(e.x, e.y);
        if(!(e.data instanceof Integer id) || target == null || target.id != id) return;
        Draw.z(Layer.blockOver + 1f);
        for(int i = 0; i < 12; i++){
            float angle = Mathf.randomSeed(e.id + i * 17L, 360f);
            float distance = Mathf.randomSeed(e.id + i * 23L, e.rotation * 0.45f);
            float pulse = (Mathf.sin(e.time / 7f + i * 2f) + 1f) * 0.5f;
            float size = (2.5f + pulse * 3.5f) * Mathf.clamp(e.fout() * 5f);
            float x = e.x + Angles.trnsx(angle, distance), y = e.y + Angles.trnsy(angle, distance);
            Draw.color(fire3);
            Draw.alpha(0.9f);
            Fill.circle(x, y, size);
            Draw.color(fire2);
            Fill.circle(x, y, size * 0.45f);
        }
        Draw.reset();
    });
    public static void BigassExplosionCloud(int id, float originX, float originY, float elapsed, float radius, int particles, float duration){
        float time = elapsed - 25f;
        if(time < 0f || time >= duration) return;
        Draw.z(Layer.effect + 0.2f);
        float growth = Interp.pow2Out.apply(Mathf.clamp(time / 210f));
        float envelope = Mathf.clamp(time / 60f) * Mathf.clamp((duration - time) / 360f);
        float coverage = 0f;
        for(int i = 0; i < particles; i++){
            // THERE ARE SO MANY VARIABLES
            long anchor = id + i * 127L;
            float period = randomParticle(anchor + 1, 180f, 320f);
            float clock = time + randomParticle(anchor + 2, period);
            int cycle = Mathf.floor(clock / period);
            float age = clock / period - cycle;
            long seed = anchor + cycle * 104729L;
            float angle = randomParticle(seed + 3, 360f);
            float travel = radius * 0.72f * Mathf.sqrt(randomParticle(seed + 4)) * growth;
            float turn = age * Mathf.PI2 * randomParticle(seed + 7, 0.65f, 1.4f) + randomParticle(seed + 8, Mathf.PI2);
            float curl = randomParticle(seed + 6, 14f, 35f) * growth;
            float radial = travel + Mathf.sin(turn) * curl + age * 24f;
            float tangent = Mathf.cos(turn) * curl;
            float x = originX + Angles.trnsx(angle, radial) + Angles.trnsx(angle + 90f, tangent) + time * 0.018f;
            float y = originY + Angles.trnsy(angle, radial) + Angles.trnsy(angle + 90f, tangent) + time * 0.004f;
            float billow = Mathf.sin(age * Mathf.PI);
            float size = randomParticle(seed + 5, 18f, 42f) * (0.4f + growth * 0.6f) * (0.5f + billow * 0.6f);
            float opacity = billow * billow * envelope * randomParticle(seed + 10, 0.28f, 0.46f);
            float cooling = Mathf.clamp(travel / (radius * 0.72f) * 0.32f + time / 1600f + age * 0.1f);
            nuclearPuff(seed, x, y, size, cooling, opacity);
            coverage = Math.max(coverage, opacity);
        }
        if(coverage > 0f){
            CircleDistort.drawSmoke(originX + 15f, originY, radius * 0.95f, time, coverage);
        }
        Draw.reset();
    }
    public static void ShockwaveDust(int id, float originX, float originY, float elapsed, float radius, float delay, float waveDuration){
        Draw.z(Layer.effect + 0.1f);
        for(int i = 0; i < 1400; i++){
            long seed = id + i * 67L;
            float angle = randomParticle(seed, 360f);
            float r = radius * Mathf.sqrt(randomParticle(seed + 1));
            // Randomize both position and release time so smoke forms scattered pockets.
            if(nuclearNoise(Angles.trnsx(angle, r) / 120f, Angles.trnsy(angle, r) / 120f, id) < 0.3f) continue;
            float age = elapsed - delay - waveDuration * r / radius - randomParticle(seed + 3, 0f, 45f);
            if(age < 0f || age > 600f) continue;
            float t = age / 600f;
            float size = randomParticle(seed + 2, 10f, 23f) * (0.7f + t);
            float x = originX + Angles.trnsx(angle, r + t * 40f) + t * 30f;
            float y = originY + Angles.trnsy(angle, r + t * 40f) + Mathf.sin(age / 35f + i) * 7f;
            nuclearPuff(seed, x, y, size, 0.45f + t * 0.55f, Mathf.clamp(age / 15f) * (1f - t) * 0.6f);
        }
        Draw.reset();
    }

    public static final Effect debris = new Effect(150f, 700f, e -> {
        if(!(e.data instanceof Block block)) return;
        TextureRegion[] regions = block.getGeneratedIcons();
        if(regions == null) return;
        for(int i = 0; i < regions.length; i++){
            TextureRegion region = regions[i];
            if(region == null || !region.found()) continue;
            float angle = e.rotation + Mathf.randomSeed(e.id + i * 31L, -55f, 55f);
            float travel = Mathf.randomSeed(e.id + i * 71L, 55f, 210f) * e.finpow();
            Draw.color(Color.white, smoke3, e.fin());
            Draw.alpha(e.fout());
            Draw.rect(region, e.x + Angles.trnsx(angle, travel),
                e.y + Angles.trnsy(angle, travel) + Mathf.sin(e.fin() * Mathf.PI) * 45f,
                e.rotation + e.fin() * Mathf.randomSeed(e.id + i, -330f, 330f));
        }
        Draw.reset();
    }).layer(Layer.debris);

    /** Draw local fallout; elapsed/lifetime include the preceding wave delay. */
    public static void nuclearFallout(int id, float originX, float originY, float elapsed, float lifetime, float radius, float delay, float waveDuration){
            Draw.z(Layer.flyingUnit + 0.1f);
            Draw.color(smoke3);
            float fade = Mathf.clamp((elapsed - delay - waveDuration) / 120f) * Mathf.clamp((lifetime - elapsed) / 180f);
            for(int i = 0; i < 180; i++){
                long anchor = id + i * 43L;
                float period = randomParticle(anchor, 160f, 280f);
                float clock = elapsed - delay - waveDuration + randomParticle(anchor + 1, period);
                int cycle = Mathf.floor(clock / period);
                float age = clock / period - cycle;
                long seed = anchor + cycle * 104729L;
                float dx = randomParticle(seed + 2, -radius, radius);
                float dy = randomParticle(seed + 3, -radius, radius);
                if(!nuclearFalloutContains(dx, dy, radius, id)) continue;
                float x = originX + dx + age * randomParticle(seed + 5, -20f, 50f) + Mathf.sin(elapsed / 65f + i) * 7f;
                float y = originY + dy + age * randomParticle(seed + 6, -25f, 30f);
                float size = randomParticle(seed + 4, 3f, 8f) * (0.6f + age);
                nuclearPuff(seed, x, y, size, 0.6f + age * 0.4f, Mathf.sin(age * Mathf.PI) * 0.28f * fade);
            }
            Draw.color(smoke3);
            Draw.alpha(0.3f * fade);
            for(int i = 0; i < 100; i++){
                float dx = randomParticle(id + i * 7L, -radius, radius);
                float dy = randomParticle(id + i * 13L, -radius, radius);
                if(!nuclearFalloutContains(dx, dy, radius, id)) continue;
                float fall = (elapsed * 0.35f + i * 19f) % 60f;
                Fill.circle(originX + dx, originY + dy - fall, 1.4f);
            }
            Draw.reset();
    }



    // Smooth seeded fields keep terrain damage coherent rather than random tile speckle.
    private static float nuclearNoise(float x, float y, int seed){
        int ix = Mathf.floor(x), iy = Mathf.floor(y);
        float fx = x - ix, fy = y - iy;
        fx = fx * fx * (3f - 2f * fx);
        fy = fy * fy * (3f - 2f * fy);
        float a = Mathf.randomSeed(seed + ix * 734287L + iy * 912271L);
        float b = Mathf.randomSeed(seed + (ix + 1) * 734287L + iy * 912271L);
        float c = Mathf.randomSeed(seed + ix * 734287L + (iy + 1) * 912271L);
        float d = Mathf.randomSeed(seed + (ix + 1) * 734287L + (iy + 1) * 912271L);
        return Mathf.lerp(Mathf.lerp(a, b, fx), Mathf.lerp(c, d, fx), fy);
    }

    public static boolean nuclearFalloutContains(float dx, float dy, float radius, int seed){
        float x = (dx - radius * 0.15f) / (radius * 0.85f);
        float y = dy / (radius * 0.5f);
        return x * x + y * y < 0.45f + nuclearNoise(dx / 100f, dy / 100f, seed + 31) * 0.95f;
    }

    public static void drawNuclearShockwave(float x, float y, float progress, float radius){
        progress = Mathf.clamp(progress);
        float currentRadius = radius * progress;
        float fade = Mathf.pow(1f - progress, 1.8f);
        CircleDistort.draw(x, y, currentRadius, fade);
        Draw.z(Layer.light + 2f);
        Draw.color(Color.white, fire2, progress);
        Draw.alpha(0.42f * fade);
        Lines.stroke(0.6f + 2.4f * fade);
        Lines.circle(x, y, currentRadius);
        Lines.stroke(2f);
        Draw.alpha(0.12f * fade);
        Lines.circle(x, y, Math.max(0f, currentRadius - 18f));
        Draw.reset();
    }

    public static void drawNuclearTerrainImpact(long id, float originX, float originY, float direction, float elapsed, Color material){
        if(elapsed < 0f || elapsed > 90f) return;
        Draw.z(Layer.end - 1f);
        float age = elapsed / 90f, fade = 1f - age;
        rand.setSeed(id);
        for(int i = 0; i < 6; i++){
            float angle = direction + rand.random(-85f, 85f);
            float travel = rand.random(12f, 55f) * (1f - fade * fade);
            float x = originX + Angles.trnsx(angle, travel), y = originY + Angles.trnsy(angle, travel);
            Draw.color(material);
            Draw.alpha(fade * 0.85f);
            Fill.square(x, y, rand.random(2f, 5f) * fade, angle + age * 120f);
            Draw.alpha(fade * 0.45f);
            Fill.circle(x, y, (3f + age * rand.random(5f, 12f)) * fade);
        }
        Draw.reset();
    }

    public static void nuclearPuff(long id, float x, float y, float radius, float progress, float opacity){
        float tint = Mathf.randomSeed(id + 5);
        float cool = Interp.pow2Out.apply(Mathf.clamp(progress * 2.8f));
        Tmp.c1.set(fire1).lerp(Pal.lightOrange, Mathf.randomSeed(id + 1));
        Tmp.c2.set(smoke1).lerp(smoke2, tint);
        Draw.color(Tmp.c1.lerp(Tmp.c2, cool));
        Draw.alpha(opacity);
        float phase = Mathf.randomSeed(id + 9, 360f);
        Fill.polyBegin();
        for(int i = 0; i < 40; i++){
            float angle = i * 9f;
            float edge = radius * (1f + 0.1f * Mathf.sinDeg(angle * 3f + phase)
                + 0.065f * Mathf.sinDeg(angle * 5f - phase));
            Fill.polyPoint(x + Angles.trnsx(angle, edge), y + Angles.trnsy(angle, edge));
        }
        Fill.polyEnd();
    }

    public static final Effect nuclearFalloutSmoke = new Effect(180f, 100f, e -> {
        float age = e.fin();
        float direction = Mathf.randomSeed(e.id, 360f);
        float drift = e.finpow() * Mathf.randomSeed(e.id + 1, 7f, 18f);
        float x = e.x + Angles.trnsx(direction, drift);
        float y = e.y + Angles.trnsy(direction, drift);
        float size = Mathf.randomSeed(e.id + 2, 3f, 6f) * (0.5f + age);
        nuclearPuff(e.id, x, y, size, 0.65f + age * 0.35f,
            Mathf.sin(age * Mathf.PI) * 0.5f);
        Draw.reset();
    }).layer(Layer.effect);

    public static final Rand rand = new Rand();
    public static final Vec2 v = new Vec2();

    public static final Effect nuclearTerrainHit = new Effect(72f, 160f, e -> {
        rand.setSeed(e.id);
        Draw.color(e.color, Color.gray, e.fin());
        Draw.alpha(e.fout() * 0.65f);
        Angles.randLenVectors(e.id + 19, 4, 2f + e.finpow() * 15f, (x, y) -> {
            Fill.circle(e.x + x, e.y + y, (3f + e.fin() * 7f) * e.fout());
        });
        Draw.reset();
    }).layer(Layer.light + 2.5f);

    /** Rotation is the size multiplier, including the individual particles. */
    public static final Effect legStepDust = new Effect(30f, e -> {
        float size = Math.max(0f, e.rotation);
        color(Tmp.c1.set(e.color).mul(1.1f));
        randLenVectors(e.id, Math.max(1, (int)(6 * size)), 12f * e.finpow() * size, (x, y) -> {
            Fill.circle(e.x + x, e.y + y, (e.fout() * 3f + 0.1f) * size);
        });
    }).layer(Layer.debris);

    public static final Effect mechFootprint = new Effect(180f, 160f, e -> {
        if(!(e.data instanceof TextureRegion foot) || !foot.found()) return;
        Draw.color(Color.white);
        Draw.mixcol(e.color, 1f);
        Draw.alpha(0.35f * e.fout());
        Draw.rect(foot, e.x, e.y, e.rotation);
        Draw.reset();
    }).layer(Layer.debris);

    public static final Effect strutBulletTrail = new Effect(16, e -> {
        color(Color.white, e.color, e.fin());
        stroke(0.5f + e.fout() * 1.2f);
        rand.setSeed(e.id);

        for (int i = 0; i < 2; i++) {
            float rot = e.rotation + rand.range(90f) + 180f;
            v.trns(rot, rand.random(e.fin() * 27f));
            lineAngle(e.x + v.x, e.y + v.y, rot, e.fout() * rand.random(2f, 7f) + 1.5f);
        }
    }),
    acceptPayload = new Effect(60, e->{
        if(e.data instanceof Payload pay){
            scl(e.fout());
            alpha(Interp.pow2Out.apply(e.fout()));
            rect(pay.icon(), e.x, e.y, 0);
        }
    }).layer(Layer.blockOver+1),
            hitUranium = new Effect(12, e -> {
                color(AquaItems.uranium.color);
                stroke(e.fout() * 2.5f);

                randLenVectors(e.id, 9, e.finpow() * 24, (x, y) -> {
                    float ang = Mathf.angle(x, y);
                    lineAngle(e.x + x, e.y + y, ang, e.fout() * 6 + 1f);
                });
            }),
            uraniumExplosion = new Effect(35f, 50f, e -> {
                color(AquaItems.uranium.color);
                stroke(e.fout() * 2.5f);
                float circleRad = 6f + e.finpow() * 20f;
                Lines.circle(e.x, e.y, circleRad);

                rand.setSeed(e.id);
                for(int i = 0; i < 8; i++){
                    float angle = rand.random(360f);
                    float lenRand = rand.random(0.5f, 1f);
                    Tmp.v1.trns(angle, circleRad);

                    for(int s : Mathf.signs){
                        Drawf.tri(e.x + Tmp.v1.x, e.y + Tmp.v1.y, e.foutpow() * 15f, e.fout() * 20f * lenRand + 6f, angle + 90f + s * 90f);
                    }
                }
            }),
            healWave = new Effect(35, e -> {
                color(Color.valueOf("74aff8"));
                stroke(Interp.pow2In.apply(e.fout()) * 2f);
                Lines.circle(e.x, e.y, e.rotation/8+4f + e.foutpowdown() * e.rotation);
                Drawf.light(e.x, e.y, 20f, e.color, 0.6f * e.fout());
            }),
            statusSmoke = new Effect(25f, e -> {
                color(Pal.slagOrange);
                alpha(0.6f);

                rand.setSeed(e.id);
                for(int i = 0; i < 3; i++){
                    float len = rand.random(6f), rot = rand.range(40f) + e.rotation;

                    e.scaled(e.lifetime * rand.random(0.5f, 1f), b -> {
                        v.trns(rot+180, len * b.finpow());
                        Fill.square(e.x + v.x, e.y + v.y, 3f * b.fslope() + 0.2f);
                    });
                }
            }),
            statusSmoke2 = new Effect(15f, e -> {
                color(AquaLiquids.argon.color);
                alpha(0.6f);

                rand.setSeed(e.id);
                for(int i = 0; i < 3; i++){
                    float len = rand.random(6f), rot = rand.range(40f) + e.rotation;

                    e.scaled(e.lifetime * rand.random(0.5f, 1f), b -> {
                        v.trns(rot+180, len * b.finpow());
                        Fill.circle(e.x + v.x, e.y + v.y, 3f * b.fslope() + 0.2f);
                    });
                }
            }),
            dumpItem = new Effect(23, e -> {
                float scl = 1;
                color(Tmp.c1.set(e.color).mul(1.1f));
                randLenVectors(e.id, 6, 6f * e.finpow() * scl, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, e.fout() * 1.5f * scl + 0.3f);
                });
            }).layer(Layer.debris),
            healSquares = new Effect(14, e -> {
                color(Color.white, Color.valueOf("74aff8"), e.fin());


                randLenVectors(e.id, 5, e.fout() * 17f, (x, y) -> {
                    float ang = Mathf.angle(x, y);
                    Fill.square(e.x + x, e.y + y, e.fin() * 3.2f, ang);
                });

                Drawf.light(e.x, e.y, 20f, e.color, 0.6f * e.fout());
            }),
            shootMassive = new Effect(15, e -> {
                color(Pal.lighterOrange, Pal.lightOrange, e.fin());
                float w = 1f + 10 * e.fout();
                Drawf.tri(e.x, e.y, w, 45f * e.fout(), e.rotation);
                Drawf.tri(e.x, e.y, w, 12f * e.fout(), e.rotation + 180f);
            }),
            shootBigger = new Effect(10, e -> {
                color(Pal.lightOrange, Color.gray, e.fin());
                float w = 1.8f + 8 * e.fout();
                Drawf.tri(e.x, e.y, w, 34f * e.fout(), e.rotation);
                Drawf.tri(e.x, e.y, w, 5f * e.fout(), e.rotation + 180f);
            }),
            lightning = new Effect(15f, 500f, e -> {
                if (!(e.data instanceof Seq)) return;
                Seq<Vec2> lines = e.data();

                float totalSegments = lines.size - 1;
                float t = Interp.pow10In.apply(e.fin());

                color(e.color);

                int visibleSegments = Mathf.clamp(Mathf.floor(totalSegments * t), 0, lines.size - 1);

                for (int i = 0; i < visibleSegments; i++) {
                    Vec2 cur = lines.get(i);
                    Vec2 next = lines.get(i + 1);
                    rand.setSeed(e.id + i + 1);
                    stroke(4f * e.fin() + i / 2f + rand.random(0, .5f));
                    float offsetCurX = cur.x;
                    float offsetCurY = cur.y;
                    float offsetNextX = next.x;
                    float offsetNextY = next.y;
                    Lines.line(offsetCurX, offsetCurY, offsetNextX, offsetNextY, false);
                }
                for (int i = 0; i <= visibleSegments; i++) {
                    Vec2 p = lines.get(i);
                    Drawf.light(e.x, e.y, p.getX(), p.getY(), 2000f, Color.white, Interp.pow10In.apply(e.fout()));

                }
                Draw.z(Renderer.Layer.glitch);
                Renderer.requestGlitchPass();
                TextureRegion tex = Core.atlas.find("circle-shadow");
                Draw.alpha(e.fout());
                Draw.rect(tex, e.x, e.y, 2000 * e.fin(), 2000 * e.fin());
                Draw.reset();
            }),

    snow = new Effect(15, e -> {
        randLenVectors(e.id, 4, e.fin() * 4f, (x, y) -> {
            float size = 2f + e.fout() * 6f;
            color(Color.white);
            Fill.circle(e.x + x, e.y + y, size);
        });
    }),
            shootHori = new Effect(12, e -> {
                color(Color.white, Pal.lightOrange, e.fin());
                float w = 1.2f + 7 * Interp.pow2Out.apply(e.fout());
                Drawf.tri(e.x, e.y, w / 1.5f, 30f * e.fout(), e.rotation - 90);
                Drawf.tri(e.x, e.y, w / 1.5f, 5f * e.fout(), e.rotation - 90f);
                Drawf.tri(e.x, e.y, w / 1.5f, 30f * e.fout(), e.rotation + 90);
                Drawf.tri(e.x, e.y, w / 1.5f * e.fout(), 5f * e.fout(), e.rotation + 90f);
                Drawf.tri(e.x, e.y, w, 45f * Interp.pow5Out.apply(e.fout()), e.rotation);
                Drawf.tri(e.x, e.y, w, 5f * Interp.pow5Out.apply(e.fout()), e.rotation + 180);
            }),
            shootLong = new Effect(12, e -> {
                color(Color.white, Pal.lightOrange, e.fin());
                float w = 1.2f + 7 * e.fout();
                Drawf.tri(e.x, e.y, w, 45f * e.fout(), e.rotation);
                Drawf.tri(e.x, e.y, w, 5f * e.fout(), e.rotation + 180f);
            }),
            ionizing = new Effect(35f, e -> {
                color(Color.valueOf("ffab84"), Color.valueOf("ba3838"), e.fin());

                randLenVectors(e.id, 3, 2f + e.fin() * 7f, (x, y) ->
                        Fill.poly(e.x + x, e.y + y, 4, 0.1f + e.fout() * 1.4f)
                );
            }),
            t1TrailZoarcid = new MultiEffect(
                    new ParticleEffect() {{
                        //it's too much of a pain to do the usual fx
                        lifetime = 35;
                        sizeFrom = 3f;
                        baseRotation = 180;
                        rotWithParent = true;
                        sizeTo = 0;
                        particles = 3;
                        colorFrom = Color.valueOf("181b1c");
                        colorTo = Color.valueOf("181b1c");
                        sizeInterp = Interp.pow10Out;
                        randLength = true;
                        length = 14;
                        interp = Interp.linear;
                        cone = 12;
                        layer = Layer.flyingUnitLow - 2f;
                    }},
                    new ParticleEffect() {{
                        lifetime = 30;
                        sizeFrom = 2f;
                        baseRotation = 180;
                        rotWithParent = true;
                        sizeTo = 0;
                        particles = 3;
                        colorFrom = Color.valueOf("2e3235");
                        colorTo = Color.valueOf("2e3235");
                        randLength = true;
                        length = 8;
                        interp = Interp.linear;
                        sizeInterp = Interp.pow10Out;
                        cone = 8;
                        layer = Layer.flyingUnitLow - 1.9f;
                    }},
                    new ParticleEffect() {{
                        lifetime = 30;
                        sizeFrom = 1f;
                        sizeTo = 0;
                        particles = 2;
                        baseRotation = 180;
                        rotWithParent = true;
                        colorFrom = Color.valueOf("6d89dd");
                        colorTo = Color.valueOf("444b5e");
                        randLength = true;
                        length = 4;
                        interp = Interp.linear;
                        sizeInterp = Interp.pow10Out;
                        cone = 6;
                        layer = Layer.flyingUnitLow - 1.8f;
                    }}

            ),
            t2TrailAnguilli = new MultiEffect(
                    new ParticleEffect() {{
                        //it's too much of a pain to do the usual fx
                        lifetime = 90;
                        sizeFrom = 10f;
                        baseRotation = 180;
                        rotWithParent = true;
                        sizeTo = 0;
                        particles = 3;
                        colorFrom = Color.valueOf("181b1c");
                        colorTo = Color.valueOf("181b1c");
                        sizeInterp = Interp.pow10Out;
                        randLength = false;
                        length = 18;
                        interp = Interp.linear;
                        cone = 13;
                        layer = Layer.flyingUnitLow - 2f;
                    }},
                    new ParticleEffect() {{
                        lifetime = 70;
                        sizeFrom = 6f;
                        rotWithParent = true;
                        sizeTo = 0;
                        particles = 3;
                        baseRotation = 180;
                        colorFrom = Color.valueOf("2e3235");
                        colorTo = Color.valueOf("2e3235");
                        randLength = true;
                        length = 10;
                        interp = Interp.linear;
                        sizeInterp = Interp.pow10Out;
                        cone = 9;
                        layer = Layer.flyingUnitLow - 1.9f;
                    }},
                    new ParticleEffect() {{
                        lifetime = 50;
                        sizeFrom = 4f;
                        sizeTo = 0;
                        particles = 2;
                        baseRotation = 180;
                        rotWithParent = true;
                        colorFrom = Color.valueOf("6d89dd");
                        colorTo = Color.valueOf("444b5e");
                        randLength = true;
                        length = 8;
                        interp = Interp.linear;
                        sizeInterp = Interp.pow10Out;
                        cone = 7;
                        layer = Layer.flyingUnitLow - 1.8f;
                    }}

            ),

    fomentShootSmoke = new MultiEffect(new Effect(85f, e -> {
        color(Color.gray, Color.black, e.color, e.fin());

        randLenVectors(e.id, 9, Interp.pow5Out.apply(e.finpow()) * 25f, e.rotation, 35f, (x, y) -> {
                    Draw.alpha(0.5f);
                    Fill.circle(e.x + x / Interp.pow2Out.apply(e.fout()), e.y + y / Interp.pow2Out.apply(e.fout()), Interp.pow2In.apply(e.fout()) * 4f + 0.1f);
                    Draw.alpha(1);
                }
        );

    }), new Effect(45f, e -> {
        color(Color.white, AquaPal.fireLight1, Color.black, e.fin());

        randLenVectors(e.id, 12, Interp.pow5Out.apply(e.finpow()) * 25f, e.rotation, 26f, (x, y) ->
                Fill.circle(e.x + x, e.y + y, Interp.pow2Out.apply(e.fout()) * 2.5f + 0.1f)
        );

    }), new Effect(40, e -> {
        color(AquaPal.fireLight2, AquaPal.fireLight1, e.color, e.fin());
        stroke(2f * e.fout());
        rand.setSeed(e.id);

        for (int i = 0; i < 6; i++) {
            float rot = e.rotation + rand.range(34f);
            v.trns(rot, rand.random(e.fin() * 27f));
            lineAngle(e.x + v.x, e.y + v.y, rot, Interp.pow2In.apply(e.fout()) * rand.random(4f, 12f) + 2.5f);
        }
    })),
            fomentHitColor = new Effect(18, e -> {
                color(Color.white, e.color, e.fin());

                e.scaled(7f, s -> {
                    stroke(0.5f + s.fout());
                    Lines.circle(e.x, e.y, s.fin() * 5f);
                });
                color(Color.gray, Color.black, e.color, e.fin());
                stroke(0.5f + e.fout());

                randLenVectors(e.id, 5, e.fin() * 17f, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, e.fout() * 4.2f);
                });
                color(AquaPal.fireLight2, AquaPal.fireLight1, e.color, e.fin());
                randLenVectors(e.id + 1, 7, e.fin() * 17f, (x, y) -> {
                    Fill.poly(e.x + x, e.y + y, 3, Interp.pow2Out.apply(e.fout()) * 2.2f, rand.random(360f));
                });
                Drawf.light(e.x, e.y, 20f, e.color, 0.6f * e.fout());
            }),
    pentagonShootSmoke = new Effect(65f, e -> {
        color(Color.valueOf("ffbfc8"), Color.valueOf("e8586c"), e.fin());

        rand.setSeed(e.id);
        for (int i = 0; i < 3; i++) {
            float rot = e.rotation + rand.range(15f);
            v.trns(rot, rand.random(e.finpow() * 15f));
            float randomRotationSpeed = rand.random(180f, 360f);
            float slowRotation = Interp.pow2In.apply(randomRotationSpeed * e.fout());
            Fill.poly(e.x + v.x, e.y + v.y, 5, e.fout() * 2.5f, rand.random(700f) + slowRotation);
        }
    }),
            heatEngineGenerate = new Effect(180f, e -> {
                color(Pal.lightOrange, AquaPal.smoke, Interp.pow2In.apply(e.fin()));
                alpha(Interp.pow2In.apply(e.fout()));
                randLenVectors(e.id, 4, Interp.pow5In.apply(e.finpow()) * 56f, 32f, 26f, (x, y) ->
                        Fill.circle(e.x + x, e.y + y, Interp.pow5In.apply(e.finpow()) * 3.5f + 0.1f)
                );
            }),
            diffuserSmoke = new Effect(40, e -> {
                color(Pal.darkestestGray, Pal.darkishGray, e.foutpowdown());
                Draw.z(Layer.effect - 1);
                blend(Blending.normal);
                Draw.z(Layer.effect);
                randLenVectors(e.id, 4, e.fin() * 8, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, 6 * e.fout());
                });
                rand.setSeed(e.id);
                Color base = Pal.turretHeat.cpy().lerp(Pal.accent, rand.random(1f));
                Draw.alpha(e.foutpowdown());
                Draw.z(Layer.effect + 1);

                blend(Blending.additive);
                color(Pal.darkestestGray, base, Interp.circleIn.apply(e.foutpowdown()));
                randLenVectors(e.id + 1, 3, e.fin() * 6, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, 4 * e.fout());
                });
                Draw.alpha(1);
                blend();
            }),
            diffuserCraft = new Effect(110, e -> {
                color(Color.black, Pal.darkishGray, e.fin());
                alpha(1);
                blend(Blending.normal);
                z(Layer.effect - 1);
                randLenVectors(e.id, 18, Interp.circleOut.apply(e.finpow()) * 44, 0 + e.rotation, 18, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, 8 * e.fout());
                });
                rand.setSeed(e.id);

                Color base = Pal.turretHeat.cpy().lerp(Pal.accent, rand.random(1f));
                Draw.alpha(e.foutpowdown());
                Draw.z(Layer.effect + 1);

                blend(Blending.additive);
                color(Pal.darkestestGray, base, Interp.circleOut.apply(e.foutpowdown()));
                alpha(e.foutpowdown());
                randLenVectors(e.id + 1, 7, Interp.circleOut.apply(e.finpow()) * 25, 0 + e.rotation, 12, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, 4.5f * e.fout());
                });
                blend();
            }),
            ovenCraft = new Effect(70, e -> {
                color(Pal.darkishGray, Pal.lightishGray, e.fin());
                alpha(1 * e.fout());
                blend(Blending.normal);
                z(Layer.effect - 1);
                randLenVectors(e.id, 6, Interp.circleOut.apply(e.finpow()) * 15, 0 + e.rotation, 180, (x, y) -> {
                    Fill.circle(e.x + x - 27 / 4f, e.y + y - 66 / 4f, 3.5f * e.fin());
                });
                randLenVectors(e.id, 6, Interp.circleOut.apply(e.finpow()) * 15, 0 + e.rotation, 180, (x, y) -> {
                    Fill.circle(e.x + x - 56 / 4f, e.y + y - 66 / 4f, 3.5f * e.fin());
                });
                rand.setSeed(e.id);
            }),
            deflectorSteam = new Effect(150f, e -> {
                rand.setSeed(e.id);
                blend(Blending.normal);
                color(Color.white);
                z(Layer.effect - 1);

                for (int i = 0; i < 5; i++) {
                    float len = Interp.pow5Out.apply(e.finpow()) * 100f;
                    float rot = rand.range(180f);

                    e.scaled(e.lifetime * rand.random(0.3f, 1f), b -> {
                        alpha(0.9f * Interp.pow3Out.apply(b.fout()));
                        v.trns(rot, len * b.finpow());
                        float scale = Interp.pow5Out.apply(b.fin());
                        Fill.circle(e.x + v.x, e.y + v.y, 14.5f * scale);
                    });
                }
            }),
            boilerSmoke = new Effect(220f, e -> {
                for (int i = 0; i < 4; i++) {
                    int f = i;
                    rand.setSeed(e.id);
                    blend(Blending.normal);
                    Color base2 = Pal.darkestGray.cpy().lerp(Pal.darkerMetal, rand.random(1f));
                    color(base2, Pal.darkestestGray, Interp.circleIn.apply(e.foutpowdown()));
                    Draw.alpha(e.foutpowdown());
                    Draw.z(Layer.effect - 1);
                    randLenVectors(e.id + i, 3, Interp.pow5In.apply(e.finpow()) * 38f, 13f, 15f, 1.5f, (x, y) ->
                            Fill.circle(e.x + x + 24, e.y + y + (16 - (f * 8.5f)), Interp.pow2In.apply(e.finpow()) * 5.5f + 0.1f));
                    blend(Blending.additive);
                    Draw.z(Layer.effect);
                    Color base = Pal.turretHeat.cpy().lerp(Pal.accent, rand.random(1f));
                    color(base, Pal.darkestestGray, Interp.circleIn.apply(e.foutpowdown()));
                    Draw.alpha(e.foutpowdown());
                    randLenVectors(e.id + i, 2, Interp.pow5In.apply(e.finpow()) * 24f, 13f, 12f, 1.5f, (x, y) ->
                            Fill.circle(e.x + x + 24, e.y + y + (16 - (f * 8.5f)), Interp.pow2In.apply(e.finpow()) * 2.5f + 0.1f));

                }
                Draw.alpha(1);
                blend();
            }),
            cold = new Effect(20.0F, (e) -> {
                Draw.color(Liquids.cryofluid.color);
                Angles.randLenVectors((long) e.id, 1, 1.0F + e.fin() * 1.5F, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, e.fout() * 0.9F);
                });
            }),

    vent1 = new Effect(220f, e -> {
        rand.setSeed(e.id + 1);

        Color base = Color.valueOf("f2f17f").lerp(Color.valueOf("99784f"), rand.random(0, 1));
        rand.setSeed(e.id + 5);
        color(base, AquaPal.smoke.a(0.5f).lerp(Color.valueOf("4a3f3c"), rand.random(0, 1)), Interp.pow2Out.apply(e.fin()));
        alpha(Interp.pow2In.apply(e.fout()));
        rand.setSeed(e.id + 2);
        randLenVectors(e.id, 4, Interp.pow5In.apply(e.finpow()) * 110f, 32f + Time.time / 100, 25f, (x, y) ->
        {
            rand.setSeed(e.id + 4);
            float lift = Interp.pow2Out.apply(e.fin()) * rand.random(0, 72);
            rand.setSeed(e.id + 7);
            Fill.circle(e.x + x + rand.random(-4, 4), e.y + lift + y + rand.random(-4, 4), Interp.pow5In.apply(e.finpow()) * 9.5f + 0.4f);
        });
    }),
            vent2 = new Effect(150f, e -> {
                rand.setSeed(e.id + 1);

                Color base = Color.valueOf("ffffff").lerp(Color.valueOf("e4e4d0"), rand.random(0, 1));
                rand.setSeed(e.id + 5);
                color(base, AquaPal.smoke.a(0.5f).lerp(Color.valueOf("4a3f3c"), rand.random(0, 1)), Interp.pow2Out.apply(e.fin()));
                alpha(Interp.pow2In.apply(e.fout()));
                rand.setSeed(e.id + 2);
                randLenVectors((long) e.id, (int) e.rotation, Interp.pow5In.apply(e.finpow()) * 80f, 32f + Time.time / 100, 25f, (x, y) ->
                {
                    rand.setSeed(e.id + 4);
                    float lift = Interp.pow2Out.apply(e.fin()) * rand.random(0, 47);
                    rand.setSeed(e.id + 7);
                    Fill.circle(e.x + x + rand.random(-4, 4), e.y + lift + y + rand.random(-4, 4), Interp.pow5In.apply(e.finpow()) * 9.5f + 0.4f);
                });
            }),
            // bro, Fx suck, i have no clue what im doing
            geysers = new MultiEffect(
                    //literally stole smokePuff Fx from vanilla (i dont know how to adjust its color otherwise)
                    new Effect(30.0F, (e) -> {
                        Draw.color(87/255f,115/255f,200/255f);
                        Angles.randLenVectors((long)e.id, 6, 4.0F + 30.0F * e.finpow(), (x, y) -> {
                            Fill.circle(e.x + x, e.y + y, e.fout() * 3.0F);
                            Fill.circle(e.x + x / 2.0F, e.y + y / 2.0F, e.fout());
                        });
                    }),
                    //this one is also copy-pasted, again because idk how to adjust the color otherwise
                    new Effect(70.0F, (e) -> {
                        Draw.color(1, 1, 1);
                        Draw.alpha(e.fout());
                        Angles.randLenVectors((long)e.id, 3, 2.0F + e.finpow() * 11.0F, (x, y) -> Fill.circle(e.x + x, e.y + y, 0.6F + e.fin() * 5.0F));
                    })
            ),
            turbineGenerate = new Effect(180f, e -> {
                color(Color.white, AquaPal.smoke.a(0.5f), Interp.pow2In.apply(e.fin()));
                alpha(Interp.pow2In.apply(e.fout()));
                TextureRegion region = Core.atlas.find("circle-shadow");
                blend(Blending.normal);
                randLenVectors(e.id, 2, Interp.pow5In.apply(e.finpow()) * 80f, 32f, 30f, (x, y) ->
                {
                    Draw.rect(region, e.x + x + 77 / 4f, e.y + y - 90 / 4f, Interp.pow5In.apply(e.finpow()) * 6.5f*8,Interp.pow5In.apply(e.finpow()) * 9.5f*8 ,Interp.pow5In.apply(e.finpow()) * 6.5f + 0.1f);
                });
                randLenVectors(e.id + 1, 2, Interp.pow5In.apply(e.finpow()) * 80f, 32f, 30f, (x, y) ->
                {
                    Draw.rect(region,e.x + x + 77 / 4f, e.y + y - 72 / 4f, Interp.pow5In.apply(e.finpow()) * 6.5f*8,Interp.pow5In.apply(e.finpow()) * 9.5f*8 ,Interp.pow5In.apply(e.finpow()) * 6.5f + 0.1f);
                });
                randLenVectors(e.id + 2, 2, Interp.pow5In.apply(e.finpow()) * 80f, 32f, 30f, (x, y) ->
                {
                    Draw.rect(region,e.x + x + 77 / 4f, e.y + y - 110 / 4f, Interp.pow5In.apply(e.finpow()) * 6.5f*8,Interp.pow5In.apply(e.finpow()) * 9.5f*8,Interp.pow5In.apply(e.finpow()) * 6.5f + 0.1f);
                });
                blend();
            }),
            hydroxideReactorGenerate = new Effect(220f, e -> {
                color(Pal.sap, AquaPal.smoke, Interp.pow2In.apply(e.fin()));
                alpha(Interp.pow2In.apply(e.fout()));
                randLenVectors(e.id, 5, Interp.pow5In.apply(e.finpow()) * 70f, 32f, 28f, (x, y) ->
                        Fill.circle(e.x + x, e.y + y, Interp.pow5In.apply(e.finpow()) * 5f + 0.1f)
                );
            }),
            tyrqExplode = new Effect(45f, 160f, e -> {
                color(Color.valueOf("d8f99d"));
                stroke(e.fout() * 2f);
                float circleRad = 3f + e.finpow() * 44f;
                Lines.circle(e.x, e.y, circleRad);

                rand.setSeed(e.id);
                for (int i = 0; i < 5; i++) {
                    float angle = rand.random(360f);
                    float lenRand = rand.random(0.8f, 1f);
                    Tmp.v1.trns(angle, circleRad);

                    for (int s : Mathf.signs) {
                        Drawf.tri(e.x + Tmp.v1.x, e.y + Tmp.v1.y, e.foutpow() * 10f, e.fout() * 22 * lenRand + 4f, angle - 90f + s * 90f);
                    }
                }
                alpha(e.fin());
                randLenVectors(e.id, 12, Interp.pow5Out.apply(e.fin()) * 40f, e.rotation, 180f, (x, y) -> {
                            Fill.circle(e.x + x / Interp.pow2In.apply(e.fout()), e.y + y / Interp.pow2In.apply(e.fout()), Interp.pow2In.apply(e.fout()) * 6f + 0.1f);
                        }
                );
            }),
            parzilLeaf = new Effect(420f, 160f, e -> {
                rand.setSeed(e.id + 4);
                Color base = Color.valueOf("8fc3d7").lerp(Color.valueOf("2f5074"), rand.random(0, 1));
                color(base);
                Draw.z(Layer.blockOver + 5);
                alpha(e.fout());
                randLenVectors(e.id, 1, Interp.pow5Out.apply(e.fin()) * 60f, e.rotation, 180f, 4, (x, y) -> {
                            Drawf.tri(e.x + x, e.y + y, 4 * Interp.pow5In.apply(e.fout()), 4 * Interp.pow5In.apply(e.fout()), rand.random(0, 720) * Interp.pow2Out.apply(e.fin()));
                        }
                );
                reset();
            }),
            thrashExplosion = new Effect(90f, 160f, e -> {
                color(Pal.lightOrange);
                stroke(e.fout() * 4f);
                float circleRad = 6f + e.finpow() * 64f;
                Lines.circle(e.x, e.y, circleRad);

                rand.setSeed(e.id);
                for (int i = 0; i < 6; i++) {
                    float angle = rand.random(360f);
                    float lenRand = rand.random(0.8f, 1f);
                    Tmp.v1.trns(angle, circleRad);

                    for (int s : Mathf.signs) {
                        Drawf.tri(e.x + Tmp.v1.x, e.y + Tmp.v1.y, e.foutpow() * 30f, e.fout() * 50f * lenRand + 7f, angle - 90f + s * 90f);
                    }
                }
            }),
            GyreShootSmoke = new Effect(48, e -> {
                color(Color.valueOf("e8586c"), e.fin());
                stroke(0.8f + e.fout() * 2.7f);
                rand.setSeed(e.id);

                for (int i = 0; i < 2; i++) {
                    float rot = e.rotation + rand.range(15f);
                    v.trns(rot, rand.random(e.fin() * 32f));
                    lineAngle(e.x + v.x, e.y + v.y, rot, e.fout() * rand.random(6f, 7f) + 1.5f);
                }
            }),
            shootSmokeMassive = new Effect(120f, e -> {
                rand.setSeed(e.id);
                for (int i = 0; i < 18; i++) {
                    v.trns(e.rotation + rand.range(25f), rand.random(e.finpow() * 60f));
                    e.scaled(e.lifetime * rand.random(0.6f, 1f), b -> {
                        color(e.color, Pal.lightishGray, b.fin());
                        Fill.circle(e.x + v.x, e.y + v.y, b.fout() * 7.4f + 0.3f);
                    });
                }
            }),
            shootLudicrous = new Effect(14, e -> {
                color(Pal.lighterOrange, Pal.lightOrange, e.fin());
                float w = 1.2f + 12 * e.fout();
                Drawf.tri(e.x, e.y, w, 40f * e.fout(), e.rotation);
                Drawf.tri(e.x, e.y, w, 15f * e.fout(), e.rotation - 90);
                Drawf.tri(e.x, e.y, w, 15f * e.fout(), e.rotation + 90);
                Drawf.tri(e.x, e.y, w, 7f * e.fout(), e.rotation + 180f);

            }),
            thrashShootSmoke = new Effect(145f, e -> {
                color(Pal.lightOrange, Pal.lightishGray, e.fin());
                randLenVectors(e.id, 7, e.finpow() * 22f, e.rotation, 10f, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, Interp.pow2Out.apply(e.fout()) * 7f);
                });
                color(Color.white, Pal.lightishOrange, e.fin());
                randLenVectors(e.id, 3, e.finpow() * 17f, e.rotation, 4f, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, Interp.pow2Out.apply(e.fout()) * 6f);
                });
            }),
            thrashExplodeSmoke = new Effect(100f, e -> {
                blend(Blending.normal);
                color(e.color, Pal.darkerGray, e.fin());
                randLenVectors(e.id, 15, e.finpow() * 44f, e.rotation,  (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, Interp.pow2Out.apply(e.fout()) * 9f);
                });
                blend(Blending.additive);
                color(Color.white, Pal.lightishOrange, e.fin());
                randLenVectors(e.id, 12, e.finpow() * 38f, e.rotation,(x, y) -> {
                    Fill.circle(e.x + x, e.y + y, Interp.pow2Out.apply(e.fout()) * 6f);
                });
                blend();
            }),
            flagellateExplosion = new Effect(30, 500f, b -> {
                float intensity = 4.8f;
                float baseLifetime = 25f + intensity * 11f;
                b.lifetime = 50f + intensity * 65f;
                rand.setSeed(b.id);

                color(Pal.lighterOrange, Pal.stoneGray, Interp.pow2In.apply(b.fin()));
                alpha(0.7f);
                for (int i = 0; i < 4; i++) {
                    rand.setSeed(b.id * 2L + i);
                    float lenScl = rand.random(0.4f, 1f);
                    int fi = i;
                    b.scaled(b.lifetime * lenScl, e -> {
                        randLenVectors(e.id + fi - 1, e.fin(Interp.pow10Out), (int) (2.9f * intensity), 24f * intensity, (x, y, in, out) -> {
                            float fout = e.fout(Interp.pow5Out) * rand.random(0.5f, 1f);
                            float rad = fout * ((3f + intensity) * 2.35f);

                            Fill.circle(e.x + x, e.y + y, rad);
                            Drawf.light(e.x + x, e.y + y, rad * 3.5f, Pal.reactorPurple, 1f);
                        });
                    });
                }

                b.scaled(baseLifetime, e -> {
                    Draw.color();
                    e.scaled(15 + intensity * 2f, i -> {
                        stroke((4.1f + intensity / 5f) * i.fout());
                        Lines.circle(e.x, e.y, (3f + i.fin() * 20f) * intensity);
                        Drawf.light(e.x, e.y, i.fin() * 14f * 2f * intensity, Color.white, 0.9f * e.fout());
                    });

                    color(Pal.lighterOrange, Pal.turretHeat, e.fin());
                    stroke((2f * e.fout()));

                    Draw.z(Layer.effect + 0.001f);
                    randLenVectors(e.id + 1, e.finpow() + 0.001f, (int) (8 * intensity), 32f * intensity, (x, y, in, out) -> {
                        lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), 1f + out * 6 * (4f + intensity));
                        Drawf.light(e.x + x, e.y + y, (out * 5 * (3f + intensity)) * 3.5f, Draw.getColor(), 0.8f);
                    });
                });
            }),
            shootGrace = new Effect(14f, e -> {
                Draw.z(Layer.effect);
                color(Pal.lightOrange, Color.gray, e.fin());
                float w = 3f + 8f * e.fout();
                Drawf.tri(e.x, e.y, w * 0.9f, 40f * e.fout(), e.rotation);
                Drawf.tri(e.x, e.y, w * 0.9f, 5.5f * e.fout(), e.rotation + 180f);
                color(Color.white, Color.gray, e.fin());
                Drawf.tri(e.x, e.y, w, 24f * e.fout(), e.rotation);
                Drawf.tri(e.x, e.y, w, 4f * e.fout(), e.rotation + 180f);
                w = 1f + 6f * e.fout();
                color(Pal.lightOrange, Color.gray, e.fin());
                Drawf.tri(e.x, e.y, w, 29f * e.fout(), e.rotation + 45);
                Drawf.tri(e.x, e.y, w, 2.5f * e.fout(), e.rotation - 225);
                Drawf.tri(e.x, e.y, w, 29f * e.fout(), e.rotation - 45);
                Drawf.tri(e.x, e.y, w, 2.5f * e.fout(), e.rotation + 225);
                color(Color.white, Color.gray, e.fin());
                Drawf.tri(e.x, e.y, w * 0.9f, 25f * e.fout(), e.rotation + 45);
                Drawf.tri(e.x, e.y, w * 0.9f, 2.5f * e.fout(), e.rotation -225);
                Drawf.tri(e.x, e.y, w * 0.9f, 25f * e.fout(), e.rotation - 45);
                Drawf.tri(e.x, e.y, w * 0.9f, 2.5f * e.fout(), e.rotation + 225);
                Draw.reset();
            }),

            graceExplosion = new Effect(30, 500f, b -> {
                float intensity = 0.8f;
                float baseLifetime = 25f + intensity * 11f;
                b.lifetime = 30f + intensity * 35f;
                rand.setSeed(b.id);

                color(Color.white, b.color, Interp.pow2In.apply(b.fin()));
                alpha(0.7f);
                for (int i = 0; i < 4; i++) {
                    rand.setSeed(b.id * 2L + i);
                    float lenScl = rand.random(0.4f, 1f);
                    int fi = i;
                    b.scaled(b.lifetime * lenScl, e -> {
                        randLenVectors(e.id + fi - 1, e.fin(Interp.pow10Out), (int) (2.9f * intensity), 24f * intensity, (x, y, in, out) -> {
                            float fout = e.fout(Interp.pow5Out) * rand.random(0.5f, 1f);
                            float rad = fout * ((3f + intensity) * 2.35f);

                            Fill.circle(e.x + x, e.y + y, rad);
                            Drawf.light(e.x + x, e.y + y, rad * 3.5f, b.color, 1f);
                        });
                    });
                }

                b.scaled(baseLifetime, e -> {
                    Draw.color();
                    e.scaled(15 + intensity * 2f, i -> {
                        stroke((4.1f + intensity / 5f) * i.fout());
                        Lines.circle(e.x, e.y, (3f + i.fin() * 20f) * intensity);
                        Drawf.light(e.x, e.y, i.fin() * 14f * 2f * intensity, Color.white, 0.9f * e.fout());
                    });

                    color(Pal.lighterOrange, Pal.turretHeat, e.fin());
                    stroke((2f * e.fout()));

                    Draw.z(Layer.effect + 0.001f);
                    randLenVectors(e.id + 1, e.finpow() + 0.001f, (int) (8 * intensity), 32f * intensity, (x, y, in, out) -> {
                        lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), 1f + out * 6 * (4f + intensity));
                        Drawf.light(e.x + x, e.y + y, (out * 5 * (3f + intensity)) * 3.5f, Draw.getColor(), 0.8f);
                    });
                });
            }),
                    blockExplosion = new Effect(45, 500f, b -> {
                        float intensity = 0.5f + (0.3f*b.rotation);
                        float baseLifetime = 25f + intensity * 11f;
                        b.lifetime = 30f + intensity * 35f;
                        int add = (int) (b.rotation % 3);
                        alpha(Interp.pow5In.apply(b.fin()));
                        for (int i = 0; i < 5+add; i++) {
                            rand.setSeed(b.id * 3L + i);
                            float lenScl = rand.random(0.4f, 1f);
                            int fi = i;
                            b.scaled(b.lifetime * lenScl, e -> {
                                rand.setSeed(e.id * 3L * fi);
                                color(Pal.darkishGray.lerp(Pal.darkerGray, rand.random(1)), Pal.stoneGray, Interp.pow2In.apply(b.fin()));
                                randLenVectors(e.id + fi - 1, e.fin(Interp.pow10Out), (int) (3.1f * intensity), 24f * intensity, (x, y, in, out) -> {
                                    float fout = e.fout(Interp.pow5Out) * rand.random(0.5f, 1f);
                                    float rad = fout * ((3f + intensity) * 2.35f);

                                    Fill.circle(e.x + x, e.y + y, rad*1.1f);
                                });
                            });
                        }
                        rand.setSeed(b.id);

                        alpha(0.7f);
                        for (int i = 0; i < 4+add; i++) {
                            rand.setSeed(b.id * 2L + i);
                            float lenScl = rand.random(0.4f, 1f);
                            int fi = i;

                            b.scaled(b.lifetime * lenScl, e -> {
                                rand.setSeed(e.id * 2L * fi);
                                color(Pal.lightOrange.lerp(Pal.accent, rand.random(1)), Pal.stoneGray, Interp.pow2In.apply(b.fin()));

                                randLenVectors(e.id + fi - 1, e.fin(Interp.pow10Out), (int) (2.9f * intensity), 24f * intensity, (x, y, in, out) -> {
                                    float fout = e.fout(Interp.pow5Out) * rand.random(0.5f, 1f);
                                    float rad = fout * ((3f + intensity) * 2.35f);

                                    Fill.circle(e.x + x, e.y + y, rad);
                                    Drawf.light(e.x + x, e.y + y, rad * 3.5f, b.color, 1f);
                                });
                            });

                        }

                        b.scaled(baseLifetime, e -> {
                            Draw.color();
                            e.scaled(10 * intensity/2f, i -> {
                                stroke((4.1f * intensity / 5f) * i.fout());
                                Lines.circle(e.x, e.y, (3f + i.fin() * 20f) * intensity);
                                Drawf.light(e.x, e.y, i.fin() * 14f * 2f * intensity, Color.white, 0.9f * e.fout());
                            });

                            color(Pal.lighterOrange, Pal.turretHeat, e.fin());
                            stroke((2f * e.fout()));

                            Draw.z(Layer.effect + 0.001f);
                            randLenVectors(e.id + 1, e.finpow() + 0.001f, (int) (8 * intensity), 32f * intensity, (x, y, in, out) -> {
                                lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), 1f + out * 6 * (4f + intensity));
                                Drawf.light(e.x + x, e.y + y, (out * 5 * (3f + intensity)) * 3.5f, Draw.getColor(), 0.8f);
                            });
                        });
                    }),

            thrashTrailSmoke = new Effect(90f, e -> {
                color(Pal.lightOrange, Color.black, e.color, e.fin());

                randLenVectors(e.id, 4, Interp.pow5Out.apply(e.fin()) * 5f, e.rotation, 180f, (x, y) -> {
                            Fill.circle(e.x + x / Interp.pow2In.apply(e.fout()), e.y + y / Interp.pow2In.apply(e.fout()), Interp.pow2In.apply(e.fout()) * 3f + 0.1f);
                        }
                );

            }),
            shootSmokeTriLarge = new Effect(70f, e -> {
                color(e.color, e.color, e.fin());

                rand.setSeed(e.id);
                for (int i = 0; i < 12; i++) {
                    float rot = e.rotation + rand.range(60f);
                    v.trns(rot, rand.random(e.finpow() * 30f));
                    Fill.poly(e.x + v.x, e.y + v.y, 3, e.fout() * 5f + 0.6f, rand.random(360f));
                }
            }),
    shootSmokeTri = new Effect(45f, e -> {
        color(e.color, e.color, e.fin());

        rand.setSeed(e.id);
        for (int i = 0; i < 3; i++) {
            float rot = e.rotation + rand.range(35f);
            v.trns(rot, rand.random(e.finpow() * 30f));
            Fill.poly(e.x + v.x, e.y + v.y, 3, e.fout() * 3.8f + 0.2f, rand.random(360f));
        }
    }),
            SiliconHearthSmoke = new Effect(65f, e ->
                    randLenVectors(e.id, 0.65f + e.fin(), 6, 14.3f, (x, y, fin, out) -> {
                        color(Color.darkGray, Pal.coalBlack, e.finpowdown());
                        Fill.circle(e.x + x, e.y + y, out * 8.5f + 0.45f);
                    })
            ),
            cuproNickelSmeltSmoke = new Effect(190f, e -> {
                color(Color.valueOf("df9c887f"));
                rand.setSeed(e.id);
                for (int i = 0; i < 3; i++) {
                    float len = rand.random(12f);

                    e.scaled(e.lifetime * rand.random(0.45f, 1f), b ->
                            Fill.circle(e.x + v.x, e.y + v.y, 3.5f * b.fslope() + 0.4f)
                    );
                }
            }),

    hitCryoSmall = new Effect(14, e -> {
        color(Pal.techBlue, Color.blue, e.fin());
        stroke(0.5f + e.fout());

        randLenVectors(e.id, 2, 1f + e.fin() * 15f, e.rotation, 50f, (x, y) -> {
            float ang = Mathf.angle(x, y);
            lineAngle(e.x + x, e.y + y, ang, e.fout() * 3 + 1f);
        });
    }),
            shootSmallCryo = new Effect(32f, 80f, e -> {
                color(Pal.techBlue, Color.blue, Liquids.cryofluid.color, e.fin());

                randLenVectors(e.id, 8, e.finpow() * 60f, e.rotation, 10f, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, 0.65f + e.fout() * 1.5f);
                });
            }),
            shootBigCryo = new Effect(42f, 120f, e -> {
                color(Pal.techBlue, Color.blue, Liquids.cryofluid.color, e.fin());

                randLenVectors(e.id, 12, e.finpow() * 85f, e.rotation, 14f, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, 1.23f + e.fout() * 1.5f);
                });
            }),
            fleshyDeathSmall = new Effect(100, e -> {
                rand.setSeed(e.id);
                color(Color.valueOf("ffffff"), Color.valueOf("ffffff").a(e.fin()), e.fin());

                for (int i = 0; i < 9; i++) {
                    float rot = e.rotation + rand.range(360f);
                    int regionId = rand.random(1, 6);
                    TextureRegion region = Core.atlas.find("aquarion-gib-" + regionId);
                    v.trns(rot, rand.random(e.finpow() * 28f));
                    float fout = Math.max(e.fout(), 0.1f);
                    float size = fout * 12f;
                    Draw.rect(region, e.x + v.x, e.y + v.y, size, size, rand.random(180) * e.fout());
                }
            }).layer(Layer.flyingUnitLow),
            nickelDestroy = new Effect(100, e -> {
                rand.setSeed(e.id);
                color(Color.valueOf("ffffff"), Color.valueOf("ffffff").a(e.fin()), e.fin());

                for (int i = 0; i < e.rotation *4; i++) {
                    float rot = e.rotation + rand.range(360f);
                    int regionId = (int) rand.random(1, 4);
                    TextureRegion region = Core.atlas.find("aquarion-nickel-debris" + regionId);
                    v.trns(rot, rand.random(e.finpow() * 28f * e.rotation));
                    float fout = Math.max(e.fout(), 0.1f);
                    float size = fout * 12f;
                    Draw.rect(region, e.x + v.x, e.y + v.y, size, size, rand.random(270) * e.fout());
                }
            }).layer(Layer.flyingUnitLow),
            aluminumDestroy = new Effect(100, e -> {
                rand.setSeed(e.id);
                color(Color.valueOf("ffffff"), Color.valueOf("ffffff").a(e.fin()), e.fin());

                for (int i = 0; i < e.rotation *4; i++) {
                    float rot = e.rotation + rand.range(360f);
                    int regionId = (int) rand.random(1, 4);
                    TextureRegion region = Core.atlas.find("aquarion-aluminum-debris" + regionId);
                    v.trns(rot, rand.random(e.finpow() * 28f * e.rotation));
                    float fout = Math.max(e.fout(), 0.1f);
                    float size = fout * 12f;
                    Draw.rect(region, e.x + v.x, e.y + v.y, size, size, rand.random(270) * e.fout());
                }
            }).layer(Layer.flyingUnitLow),
            polymerDestroy = new Effect(100, e -> {
                rand.setSeed(e.id);
                color(Color.valueOf("ffffff"), Color.valueOf("ffffff").a(e.fin()), e.fin());

                for (int i = 0; i < e.rotation *4; i++) {
                    float rot = e.rotation + rand.range(360f);
                    int regionId = (int) rand.random(1, 4);
                    TextureRegion region = Core.atlas.find("aquarion-polymer-debris" + regionId);
                    v.trns(rot, rand.random(e.finpow() * 28f * e.rotation));
                    float fout = Math.max(e.fout(), 0.1f);
                    float size = fout * 12f;
                    Draw.rect(region, e.x + v.x, e.y + v.y, size, size, rand.random(270) * e.fout());
                }
            }).layer(Layer.flyingUnitLow),
            steelDestroy = new Effect(100, e -> {
                rand.setSeed(e.id);
                color(Color.valueOf("ffffff"), Color.valueOf("ffffff").a(e.fin()), e.fin());

                for (int i = 0; i < e.rotation *4; i++) {
                    float rot = e.rotation + rand.range(360f);
                    int regionId = (int) rand.random(1, 4);
                    TextureRegion region = Core.atlas.find("aquarion-steel-debris" + regionId);
                    v.trns(rot, rand.random(e.finpow() * 28f * e.rotation));
                    float fout = Math.max(e.fout(), 0.1f);
                    float size = fout * 12f;
                    Draw.rect(region, e.x + v.x, e.y + v.y, size, size, rand.random(270) * e.fout());
                }
            }).layer(Layer.flyingUnitLow),
            cuproDestroy = new Effect(100, e -> {
                rand.setSeed(e.id);
                color(Color.valueOf("ffffff"), Color.valueOf("ffffff").a(e.fin()), e.fin());

                for (int i = 0; i < e.rotation *4; i++) {
                    float rot = e.rotation + rand.range(360f);
                    int regionId = (int) rand.random(1, 4);
                    TextureRegion region = Core.atlas.find("aquarion-cupro-debris" + regionId);
                    v.trns(rot, rand.random(e.finpow() * 28f * e.rotation));
                    float fout = Math.max(e.fout(), 0.1f);
                    float size = fout * 12f;
                    Draw.rect(region, e.x + v.x, e.y + v.y, size, size, rand.random(270) * e.fout());
                }
            }).layer(Layer.flyingUnitLow),
            ferroDestroy = new Effect(100, e -> {
                rand.setSeed(e.id);
                color(Color.valueOf("ffffff"), Color.valueOf("ffffff").a(e.fin()), e.fin());

                for (int i = 0; i < e.rotation *4; i++) {
                    float rot = e.rotation + rand.range(360f);
                    int regionId = (int) rand.random(1, 4);
                    TextureRegion region = Core.atlas.find("aquarion-ferro-debris" + regionId);
                    v.trns(rot, rand.random(e.finpow() * 28f * e.rotation));
                    float fout = Math.max(e.fout(), 0.1f);
                    float size = fout * 12f;
                    Draw.rect(region, e.x + v.x, e.y + v.y, size, size, rand.random(270) * e.fout());
                }
            }).layer(Layer.flyingUnitLow),
            bauxiteDestroy = new Effect(100, e -> {
                rand.setSeed(e.id);
                color(Color.valueOf("ffffff"), Color.valueOf("ffffff").a(e.fin()), e.fin());

                for (int i = 0; i < e.rotation *4; i++) {
                    float rot = e.rotation + rand.range(360f);
                    int regionId = (int) rand.random(1, 4);
                    TextureRegion region = Core.atlas.find("aquarion-bauxite-debris" + regionId);
                    v.trns(rot, rand.random(e.finpow() * 28f *e.rotation));
                    float fout = Math.max(e.fout(), 0.1f);
                    float size = fout * 12f;
                    Draw.rect(region, e.x + v.x, e.y + v.y, size, size, rand.random(270) * e.fout());
                }
            }).layer(Layer.flyingUnitLow),
            factoryDestroyDefunct = new Effect(120, e -> {
                rand.setSeed(e.id);
                color(Color.valueOf("ffffff"), Color.valueOf("ffffff").a(e.fin()), e.fin());

                for (int i = 0; i < e.rotation * e.rotation*4+2; i++) {
                    float rot = e.rotation + rand.range(360f);
                    int regionId = (int) rand.random(1, 12);
                    TextureRegion region = Core.atlas.find("aquarion-defunct-gore" + regionId);
                    v.trns(rot, rand.random(e.finpow() * 28f *e.rotation));
                    float fout = Math.max(e.fout(), 0.1f);
                    float size = fout * 14f;
                    Draw.rect(region, e.x + v.x, e.y + v.y, size, size, rand.random(270) * e.fout());
                }
            }).layer(Layer.flyingUnitLow),
            factoryDestroy = new Effect(100f, 600f, e -> {}){
                @Override protected void add(float x, float y, float rotation, Color color, Object data){
                    float size = Mathf.clamp(rotation, 0.5f, 8f);
                    int pieces = Mathf.clamp((int)(size * size * 4f + 2f), 3, 64);
                    for(int i = 0; i < pieces; i++){
                        TextureRegion region = Core.atlas.find("aquarion-factory-debris" + Mathf.random(1, 12));
                        float dimension = Math.max(region.width, region.height) * region.scl();
                        float scale = 14f * Mathf.random(0.65f, 1.15f) / Math.max(dimension, 1f);
                        scatterWeaponDebris(region, x, y, Mathf.random(360f), scale, scale, size * 16f);
                    }
                }
            },
            distriDestroy = new Effect(50, e -> {
                rand.setSeed(e.id);
                color(Color.valueOf("ffffff"), Color.valueOf("ffffff").a(e.fin()), e.fin());

                for (int i = 0; i < e.rotation * e.rotation+1; i++) {
                    float rot = e.rotation + rand.range(360f);
                    int regionId = (int) rand.random(1, 4);
                    TextureRegion region = Core.atlas.find("aquarion-distribution-debris" + regionId);
                    v.trns(rot, rand.random(e.finpow() * 14f *e.rotation));
                    float fout = Math.max(e.fout(), 0.1f);
                    float size = fout * 14f;
                    Draw.rect(region, e.x + v.x, e.y + v.y, size, size, rand.random(270) * e.fout());
                }
            }).layer(Layer.flyingUnitLow),
            siphonDestroy = new Effect(75, e -> {
                rand.setSeed(e.id);
                color(Color.valueOf("ffffff"), Color.valueOf("ffffff").a(e.fin()), e.fin());

                for (int i = 0; i < e.rotation * e.rotation+1; i++) {
                    float rot = e.rotation + rand.range(360f);
                    int regionId = (int) rand.random(1, 4);
                    TextureRegion region = Core.atlas.find("aquarion-siphon-debris" + regionId);
                    v.trns(rot, rand.random(e.finpow() * 14f *e.rotation));
                    float fout = Math.max(e.fout(), 0.1f);
                    float size = fout * 14f;
                    Draw.rect(region, e.x + v.x, e.y + v.y, size, size, rand.random(270) * e.fout());
                }
            }).layer(Layer.flyingUnitLow),
            zincDestroy = new Effect(100, e -> {
                rand.setSeed(e.id);
                color(Color.valueOf("ffffff"), Color.valueOf("ffffff").a(e.fin()), e.fin());

                for (int i = 0; i < e.rotation *4; i++) {
                    float rot = e.rotation + rand.range(360f);
                    int regionId = (int) rand.random(1, 4);
                    TextureRegion region = Core.atlas.find("aquarion-zinc-debris" + regionId);
                    v.trns(rot, rand.random(e.finpow() * 28f *e.rotation));
                    float fout = Math.max(e.fout(), 0.1f);
                    float size = fout * 12f;
                    Draw.rect(region, e.x + v.x, e.y + v.y, size, size, rand.random(270) * e.fout());
                }
            }).layer(Layer.flyingUnitLow),
            bonyDeathSmall = new Effect(100, e -> {
                rand.setSeed(e.id);
                color(Color.valueOf("ffffff"), Color.valueOf("ffffff").a(e.fin()), e.fin());

                for (int i = 0; i < 9; i++) {
                    float rot = e.rotation + rand.range(360f);
                    int regionId = rand.random(1, 4);
                    TextureRegion region = Core.atlas.find("aquarion-small-bone-" + regionId);
                    v.trns(rot, rand.random(e.finpow() * 28f));
                    float fout = Math.max(e.fout(), 0.1f);
                    float size = fout * 12f;
                    Draw.rect(region, e.x + v.x, e.y + v.y, size, size, rand.random(180) * e.fout());
                }
            }).layer(Layer.flyingUnitLow),
            bonyDeathMedium = new Effect(80, e -> {
                rand.setSeed(e.id);
                color(Color.valueOf("ffffff"), Color.valueOf("ffffff").a(e.fin()), e.fin());

                for (int i = 0; i < 20; i++) {
                    float rot = e.rotation + rand.range(360f);
                    int regionId = rand.random(1, 6);
                    TextureRegion region = Core.atlas.find("aquarion-medium-bone-" + regionId);
                    v.trns(rot, rand.random(e.finpow() * 45f));
                    float fout = Math.max(e.fout(), 0.1f);
                    float size = fout * 32f;
                    rect(region, e.x + v.x, e.y + v.y, size, size, rand.random(360) * e.fout());
                }
            }).layer(Layer.flyingUnitLow),
            parzilDebrisSmall = new Effect(85, e -> {
                rand.setSeed(e.id);
                color(Color.valueOf("ffffff"), Color.valueOf("ffffff").a(e.fin()), e.fin());

                for (int i = 0; i < 25; i++) {
                    float rot = e.rotation + rand.range(360f);
                    int regionId = rand.random(1, 3);
                    TextureRegion region = Core.atlas.find("aquarion-parzil-debris" + regionId);
                    v.trns(rot, rand.random(e.finpow() * 21f));
                    float fout = Math.max(e.fout(), 0.1f);
                    float size = fout * 24f + 0.2f;
                    Draw.rect(region, e.x + v.x, e.y + v.y, size, size, rand.random(45) + Interp.pow2In.apply(rand.random(10f, 20f) * e.fout()));
                }
            }).layer(Layer.debris),
            boing = new Effect(85, e -> {
                rand.setSeed(e.id);
                color(Color.valueOf("ffffff"), Color.valueOf("ffffff").a(e.fin()), e.fin());

                float rot = e.rotation + rand.range(360f);
                if(e.data instanceof UnitBlock b){
                    TextureRegion region = b.inactiveRegion;
                    v.trns(rot, rand.random(e.finpow() * 21f));
                    float fout = Math.max(e.fout(), 0.1f);
                    float size = fout * (b.size *8);
                    Draw.rect(region, e.x + v.x, e.y + v.y, size, size, rand.random(45) + Interp.pow2In.apply(rand.random(10f, 20f) * e.fout()));
                }}).layer(Layer.flyingUnitLow),
            parzilDebrisLarge = new Effect(120, e -> {
                rand.setSeed(e.id);
                color(Color.valueOf("ffffff"), Color.valueOf("ffffff").a(e.fin()), e.fin());

                for (int i = 0; i < 40; i++) {
                    float rot = e.rotation + rand.range(360f);
                    int regionId = rand.random(1, 3);
                    TextureRegion region = Core.atlas.find("aquarion-parzil-debris" + regionId);
                    v.trns(rot, rand.random(e.finpow() * 30f));
                    float fout = Math.max(e.fout(), 0.1f);
                    float size = fout * 28f + 0.2f;
                    Draw.rect(region, e.x + v.x, e.y + v.y, size, size, rand.random(45) + Interp.pow2In.apply(rand.random(10f, 20f) * e.fout()));
                }
            }).layer(Layer.debris),
            PermafrostExplosion = new Effect(30, 500f, b -> {
                float intensity = 6f;
                float baseLifetime = 25f + intensity * 15f;
                b.lifetime = 65f + intensity * 64f;

                color(Pal.techBlue);
                alpha(0.8f);
                for (int i = 0; i < 5; i++) {
                    rand.setSeed(b.id * 4L + i);
                    float lenScl = rand.random(0.35f, 1.5f);
                    int fi = i;
                    b.scaled(b.lifetime * lenScl, e -> {
                        randLenVectors(e.id + fi - 1, e.fin(Interp.pow10Out), (int) (3f * intensity), 40f * intensity, (x, y, in, out) -> {
                            float fout = e.fout(Interp.pow10Out) * rand.random(0.5f, 1f);
                            float rad = fout * ((1.5f + intensity) * 2.35f);

                            Fill.circle(e.x + x, e.y + y, rad);
                            Drawf.light(e.x + x, e.y + y, rad * 3.6f, Color.valueOf("8ca9e8"), 0.7f);
                        });
                    });
                }

                b.scaled(baseLifetime, e -> {
                    Draw.color();
                    e.scaled(5 + intensity * 2f, i -> {
                        stroke((3.1f + intensity / 5f) * i.fout());
                        Lines.circle(e.x, e.y, (3f + i.fin() * 14f) * intensity);
                        Drawf.light(e.x, e.y, i.fin() * 14f * 2f * intensity, Color.white, 0.9f * e.fout());
                    });

                    color(Color.white, Pal.lighterOrange, e.fin());
                    stroke((2f * e.fout()));

                    Draw.z(Layer.effect + 0.001f);
                    randLenVectors(e.id + 1, e.finpow() + 0.001f, (int) (8 * intensity), 30f * intensity, (x, y, in, out) -> {
                        lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), 1f + out * 4 * (4f + intensity));
                        Drawf.light(e.x + x, e.y + y, (out * 4 * (3f + intensity)) * 3.5f, Draw.getColor(), 0.8f);
                    });
                });
            }),
            casing1 = new Effect(60f, e -> {
                color(Pal.lightOrange, Color.lightGray, Pal.lightishGray, e.fin());
                alpha(e.fout(0.5f));
                float rot = Math.abs(e.rotation) + 90f;
                int i = -Mathf.sign(e.rotation);

                float len = (2f + e.finpow() * 6f) * i;
                float lr = rot + e.fin() * 30f * i;
                Fill.rect(
                        e.x + trnsx(lr, len) + Mathf.randomSeedRange(e.id + i + 7, 3f * e.fin()),
                        e.y + trnsy(lr, len) + Mathf.randomSeedRange(e.id + i + 8, 3f * e.fin()),
                        4f, 6f, rot + e.fin() * 50f * i
                );

            }).layer(Layer.bullet),
            liquidSpill = new Effect(20f, e -> {
                color(e.color);
                randLenVectors(e.id, 4, 1.5f + e.finpow() * 5f, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, 0.8f + e.fin() * 5f);
                });
            }),
            bloodPool = new Effect(12 * 60, e -> {
                color(Color.valueOf("a3e765"), Interp.pow10Out.apply(e.fin()));
                alpha(e.fout(0.2f));
                randLenVectors(e.id, 5, 4f + Interp.pow5Out.apply(e.finpow()) * 3f, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, 7 * e.fout());
                });
            }).layer(Layer.groundUnit - 2f),
            bloodPoolLarge = new Effect(14 * 60, e -> {
                color(Color.valueOf("a3e765"), Interp.pow10Out.apply(e.fin()));
                alpha(e.fout(0.9f));
                randLenVectors(e.id, 8, 6f + Interp.pow5Out.apply(e.finpow()) * 3f, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, 9 * e.fout());
                });
            }).layer(Layer.groundUnit - 2f),
            bloodtrail = new Effect(12 * 60, e -> {
                color(Color.valueOf("a3e765"), Interp.pow10Out.apply(e.fin()));
                alpha(e.fout(0.9f));
                randLenVectors(e.id, 5, 4f + Interp.pow5Out.apply(e.fin()) * 3f, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, 7 * e.fin());
                });
            }).layer(Layer.groundUnit - 2f),
            infantryDeath = new Effect(20 * 60f, e -> {
                TextureRegion reg = Core.atlas.find("aquarion-infantry-corpse");
                float fadeStart = 0.8f; // 80% of lifetime passed before fade begins
                float alpha;

                if (e.fin() < fadeStart) {
                    alpha = 1f;
                } else {
                    alpha = 1f - (e.fin() - fadeStart) / (1f - fadeStart);
                }
                rand.setSeed(e.id);
                color(e.color, Interp.pow10Out.apply(e.fin()));
                Draw.alpha(alpha);
                Draw.xscl = (Mathf.randomSeed(e.id, (int)(0), (int)(0)) == 1) ? 1 : -1;
                Draw.rect(reg, e.x, e.y, e.rotation+180+Interp.pow5In.apply(e.fin())*rand.random(-180, 180));
                Draw.alpha(1f);
                Draw.reset();
            }).layer(Layer.groundUnit - 1f),
            diminished = new Effect(40f, e -> {
                color(Color.white, Pal.sap, Interp.pow2In.apply(e.fin()));

                randLenVectors(e.id, 3, 1f + e.fin() * 2f, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, e.fslope() * 1.3f);
                });
            }),
            recovery = new Effect(100f, e -> {
                color(Pal.heal);

                randLenVectors(e.id, 2, 1f + e.fin() * 2f, (x, y) -> {
                    Fill.square(e.x + x, e.y + y, e.fout() * 1.3f);
                });
            }),
    concDeath = new Effect(20 * 60f, e -> {
        TextureRegion reg = Core.atlas.find("aquarion-concussor-corpse");
        float fadeStart = 0.8f;
        float alpha;

        if (e.fin() < fadeStart) {
            alpha = 1f;
        } else {
            alpha = 1f - (e.fin() - fadeStart) / (1f - fadeStart);
        }

        color(e.color, Interp.pow10Out.apply(e.fin()));
        Draw.alpha(alpha);
        rand.setSeed(e.id);
        Draw.xscl = (Mathf.randomSeed(e.id, (int)(0), (int)(0)) == 1) ? 1 : -1;
        Draw.rect(reg, e.x, e.y, e.rotation+180+Interp.pow5In.apply(e.fin())*rand.random(-180, 180));
        Draw.alpha(1f);
        Draw.reset();
    }).layer(Layer.groundUnit - 1f),
            breakDeath = new Effect(20 * 60f, e -> {
                TextureRegion reg = Core.atlas.find("aquarion-breaker-corpse");
                float fadeStart = 0.8f;
                float alpha;

                if (e.fin() < fadeStart) {
                    alpha = 1f;
                } else {
                    alpha = 1f - (e.fin() - fadeStart) / (1f - fadeStart);
                }

                color(e.color, Interp.pow10Out.apply(e.fin()));
                Draw.alpha(alpha);
                rand.setSeed(e.id);
                Draw.xscl = (Mathf.randomSeed(e.id, (int)(0), (int)(0)) == 1) ? 1 : -1;
                Draw.rect(reg, e.x, e.y, e.rotation+180+Interp.pow5In.apply(e.fin())*rand.random(-180, 180));
                Draw.alpha(1f);
                Draw.reset();
            }).layer(Layer.groundUnit - 1f),
            droppod = new Effect(  240f, e -> {
                TextureRegion reg = Core.atlas.find("aquarion-drop-pod-vanguard");
                float fadeStart = 0.8f;
                float alpha;

                if (e.fin() < fadeStart) {
                    alpha = 1f;
                } else {
                    alpha = 1f - (e.fin() - fadeStart) / (1f - fadeStart);
                }

                color(e.color, Interp.pow10Out.apply(e.fin()));
                rand.setSeed(e.id);
                Draw.xscl = (Mathf.randomSeed(e.id, (int)(0), (int)(0)) == 1) ? 1 : -1;
                Draw.rect(reg, e.x, e.y, e.rotation+180);
                color(e.color, Interp.pow10Out.apply(e.fin()));
                Draw.alpha(-alpha);
                color(e.color, Color.valueOf("f9ffe7"), Interp.pow10In.apply(e.fin()));
                Draw.rect(reg, e.x, e.y, e.rotation+180);
                blend();
                Draw.reset();
            }).layer(Layer.legUnit + 0.1f),
            ltruckDeath = new Effect(  120f, e -> {
                TextureRegion reg = Core.atlas.find("aquarion-gerb-ltruck-corpse");
                float fadeStart = 0.8f;
                float alpha;

                if (e.fin() < fadeStart) {
                    alpha = 1f;
                } else {
                    alpha = 1f - (e.fin() - fadeStart) / (1f - fadeStart);
                }

                color(e.color, Interp.pow10Out.apply(e.fin()));
                rand.setSeed(e.id);
                Draw.xscl = (Mathf.randomSeed(e.id, (int)(0), (int)(0)) == 1) ? 1 : -1;
                Draw.rect(reg, e.x, e.y, e.rotation+180);
                color(e.color, Interp.pow10Out.apply(e.fin()));
                Draw.alpha(-alpha);
                color(e.color, Color.valueOf("f9ffe7"), Interp.pow10In.apply(e.fin()));
                Draw.rect(reg, e.x, e.y, e.rotation+180);
                Draw.reset();
            }).layer(Layer.scorch - 0.1f),
            mtruckDeath = new Effect(  120f, e -> {
                TextureRegion reg = Core.atlas.find("aquarion-medium-truck-corpse");
                float fadeStart = 0.8f;
                float alpha;

                if (e.fin() < fadeStart) {
                    alpha = 1f;
                } else {
                    alpha = 1f - (e.fin() - fadeStart) / (1f - fadeStart);
                }

                color(e.color, Interp.pow10Out.apply(e.fin()));
                rand.setSeed(e.id);
                Draw.xscl = (Mathf.randomSeed(e.id, (int)(0), (int)(0)) == 1) ? 1 : -1;
                Draw.rect(reg, e.x, e.y, e.rotation+180);
                color(e.color, Interp.pow10Out.apply(e.fin()));
                Draw.alpha(-alpha);
                color(e.color, Color.valueOf("f9ffe7"), Interp.pow10In.apply(e.fin()));
                Draw.rect(reg, e.x, e.y, e.rotation+180);
                Draw.reset();
            }).layer(Layer.scorch - 0.1f),
            shootSmokeMissile1 = new Effect(130f, 300f, e -> {
                color(Pal.redLight);
                alpha(0.5f);
                rand.setSeed(e.id);
                for(int i = 0; i < 10; i++){
                    v.trns(e.rotation + 180f + rand.range(21f), rand.random(e.finpow() * 90f)).add(rand.range(3f), rand.range(3f));
                    e.scaled(e.lifetime * rand.random(0.2f, 1f), b -> {
                        Fill.circle(e.x + v.x, e.y + v.y, b.fout() * 4f + 0.3f);
                    });
                }
            }),
            smokePuff1 = new Effect(120, e -> {
                color(Pal.darkerGray, Pal.darkestMetal, e.fout());
                alpha(Interp.pow5In.apply(e.fout()));
                randLenVectors(e.id, 6, 4f + 8f * Interp.pow2Out.apply(e.finpow()), (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, Interp.pow2Out.apply(e.fin() * 3f));
                });
            }).layer(Layer.bullet-1f),
            smokePuff2 = new Effect(140, e -> {
                color(Pal.darkerGray, Pal.darkestMetal, e.fout());
                alpha(Interp.pow5In.apply(e.fout()));
                randLenVectors(e.id, 7, 4f + 10f * Interp.pow2Out.apply(e.finpow()), (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, Interp.pow2Out.apply(e.fin() * 6f));
                });
            }).layer(Layer.bullet-1f),
            spark1 = new Effect(10f, e -> {
                color(Color.white, e.color, e.fin());
                stroke(e.fout() * 1.1f + 0.2f);

                randLenVectors(e.id, 4, e.fin(), 4f, (x, y) -> {
                    lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), e.fslope() * 3f + 0.5f);
                });
            }),
    shootSmoke1 = new Effect(30f, e -> {
                color(Pal.lighterOrange, Color.valueOf("1f1c19"), Color.valueOf("0f0d0b"), e.fin());

                randLenVectors(e.id, 7, e.finpow() * 14f, e.rotation, 24f, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, Interp.pow2Out.apply(e.fout()) * 2.5f);
                });
                color(Color.white,Pal.lightishOrange, e.fin());
                randLenVectors(e.id, 4, e.finpow() * 12f, e.rotation, 22f, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, Interp.pow2Out.apply(e.fout()));
                });
            }),
            shootSmoke2 = new Effect(45f, e -> {
                color(Pal.lighterOrange, Pal.lightishGray, Color.lightGray, e.fin());

                randLenVectors(e.id, 9, e.finpow() * 30f, e.rotation, 24f, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, Interp.pow2Out.apply(e.fout()) * 3f);
                });
            }),
            shootSmoke3 = new Effect(50f, e -> {
                color(e.color,Color.grays(0.2f), Interp.pow2In.apply(e.fin()));
                rand.setSeed(e.id+1);
                randLenVectors(e.id, rand.random(5,9), Interp.pow2In.apply(e.finpow()) * 50f, e.rotation, 20f, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, Interp.pow5Out.apply(e.fout()) * 3.5f);
                });
            }),
            shootSmokeRadioactive = new Effect(75f, e -> {
                color(AquaItems.uranium.color, Pal.slagOrange, Color.lightGray, Interp.pow2Out.apply(e.fin()));
                rand.setSeed(e.id+1);
                randLenVectors(e.id, rand.random(7,12), Interp.pow2In.apply(e.finpow()) * 60f, e.rotation, 32f, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, Interp.pow5Out.apply(e.fout()) * 5.5f);
                });
            }),
            neoplasiaPlace = new Effect(400f, 300f, b -> {
                float intensity = 0.8f;

                color(Pal.neoplasm2);
                for(int i = 0; i < 4; i++){
                    rand.setSeed(b.id*2L + i);
                    float lenScl = rand.random(0.5f, 1f);
                    int fi = i;
                    b.scaled(b.lifetime * lenScl, e -> {
                        randLenVectors(e.id + fi - 1, e.fin(Interp.pow10Out), (int)(5f * intensity), 22f * intensity, (x, y, in, out) -> {
                            float fout = e.fout(Interp.pow5Out) * rand.random(0.5f, 1f);
                            float rad = fout * ((2f + intensity) * 1.35f);

                            Fill.circle(e.x + x, e.y + y, rad);
                            Drawf.light(e.x + x, e.y + y, rad * 2.5f, b.color, 0.5f);
                        });
                    });
                }
            }).layer(Layer.debris),

    diminutionRing = new Effect(200, e->{
        Draw.color(Pal.sap);
        Lines.stroke(4*Interp.pow5Out.apply(e.fout()));
        Lines.circle(e.x,e.y, 125*2*Interp.pow2Out.apply(e.fin()));
    }),
            ambrosiaLand = new Effect(100, e->{
                color(Tmp.c1.set(e.color).mul(1.1f));
                Lines.stroke(4*Interp.pow5In.apply(e.fout()));
                Lines.circle(e.x,e.y, 90*2*Interp.pow2Out.apply(e.fin()));
            }),

            recoveryRing = new SeqEffect(new Effect(90, e->{
                Draw.color(Pal.heal.a(0.6f));
                Lines.stroke(4.5f);
                Lines.circle(e.x,e.y, 90*2*Interp.pow2Out.apply(e.fin()));
                TextureRegion reg = Core.atlas.find("aquarion-soft-circle-inv");
                Draw.alpha(Interp.pow2Out.apply(e.fout())*0.6f);
                Draw.rect(reg,e.x,e.y, 90*4*Interp.pow2Out.apply(e.fin()),90*4*Interp.pow2Out.apply(e.fin()),0);
            }), new Effect(30, e->{
                Draw.color(Pal.heal.a(0.6f), Color.white, e.fin());
                Lines.stroke(4.5f*e.fout());
                Lines.circle(e.x,e.y, 90*2+(30*2*Interp.pow2Out.apply(e.fin())));
            })),
                   deliverFasterShoot = new Effect(30f, e -> {
                        color(AquaStatuses.faster.applyColor.a(Interp.pow2In.apply(e.fout())));
                       randLenVectors(e.id, 7, 20, e.rotation, 12f, (x, y) -> {
                           lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), e.fout() * 9f);
                       });
                    }),
                    fasterRing = new SeqEffect(new Effect(25, e->{
                        Draw.color(AquaStatuses.faster.applyColor.a(0.6f));
                        Lines.stroke(2.5f);
                        Lines.circle(e.x,e.y, 30*2*Interp.pow2Out.apply(e.fin()));
                        TextureRegion reg = Core.atlas.find("aquarion-soft-circle-inv");
                        Draw.alpha(Interp.pow2Out.apply(e.fout())*0.6f);
                        Draw.rect(reg,e.x,e.y, 30*4*Interp.pow2Out.apply(e.fin()),30*4*Interp.pow2Out.apply(e.fin()),0);
                    }), new Effect(30, e->{
                        Draw.color(AquaStatuses.faster.applyColor.a(0.6f), Color.white, e.fin());
                        Lines.stroke(2.5f*e.fout());
                        Lines.circle(e.x,e.y, 30*2+(30*2*Interp.pow2Out.apply(e.fin())));
                    })),
                    deliverToughShoot = new Effect(30f, e -> {
                        color(AquaStatuses.tough.applyColor.a(Interp.pow2In.apply(e.fout())));
                        randLenVectors(e.id, 7, 20, e.rotation, 12f, (x, y) -> {
                            lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), e.fout() * 9f);
                        });
                    }),
                    toughRing = new SeqEffect(new Effect(25, e->{
                        Draw.color(AquaStatuses.tough.applyColor.a(0.6f));
                        Lines.stroke(2.5f);
                        Lines.circle(e.x,e.y, 30*2*Interp.pow2Out.apply(e.fin()));
                        TextureRegion reg = Core.atlas.find("aquarion-soft-circle-inv");
                        Draw.alpha(Interp.pow2Out.apply(e.fout())*0.6f);
                        Draw.rect(reg,e.x,e.y, 30*4*Interp.pow2Out.apply(e.fin()),30*4*Interp.pow2Out.apply(e.fin()),0);
                    }), new Effect(30, e->{
                        Draw.color(AquaStatuses.tough.applyColor.a(0.6f), Color.white, e.fin());
                        Lines.stroke(2.5f*e.fout());
                        Lines.circle(e.x,e.y, 30*2+(30*2*Interp.pow2Out.apply(e.fin())));
                    })),
                    deliverLoadingShoot = new Effect(30f, e -> {
                        color(AquaStatuses.loading.applyColor.a(Interp.pow2In.apply(e.fout())));
                        randLenVectors(e.id, 7, 20, e.rotation, 12f, (x, y) -> {
                            lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), e.fout() * 9f);
                        });
                    }),
                    fasterApply = new Effect(40f, e -> {
                        color(AquaStatuses.faster.applyColor);

                        randLenVectors(e.id, 4, 1f + e.fin() * 4f, (x, y) -> {
                            Fill.square(e.x + x, e.y + y, e.fslope() * 1.1f, 45f);
                        });
                    }),
                    toughApply = new Effect(40f, e -> {
                        color(AquaStatuses.tough.applyColor);

                        randLenVectors(e.id, 4, 1f + e.fin() * 4f, (x, y) -> {
                            Fill.circle(e.x + x, e.y + y, e.fslope() * 1.1f);
                        });
                    }),
                    loadingApply = new Effect(40f, e -> {
                        color(AquaStatuses.faster.applyColor);
                        randLenVectors(e.id, 7, 10, e.rotation, 360, (x, y) -> {
                            lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), e.fout() * 5f);
                        });
                    }),

                        loadingRing = new SeqEffect(new Effect(25, e->{
                        Draw.color(AquaStatuses.loading.applyColor.a(0.6f));
                        Lines.stroke(2.5f);
                        Lines.circle(e.x,e.y, 30*2*Interp.pow2Out.apply(e.fin()));
                        TextureRegion reg = Core.atlas.find("aquarion-soft-circle-inv");
                        Draw.alpha(Interp.pow2Out.apply(e.fout())*0.6f);
                        Draw.rect(reg,e.x,e.y, 30*4*Interp.pow2Out.apply(e.fin()),30*4*Interp.pow2Out.apply(e.fin()),0);
                    }), new Effect(30, e->{
                        Draw.color(AquaStatuses.loading.applyColor.a(0.6f), Color.white, e.fin());
                        Lines.stroke(2.5f*e.fout());
                        Lines.circle(e.x,e.y, 30*2+(30*2*Interp.pow2Out.apply(e.fin())));
                    })),
    hitBulletColor1 = new Effect(14, e -> {
                color(Color.white, e.color, e.fin());

                e.scaled(12f, s -> {
                    stroke(0.5f + s.fout());
                    Lines.circle(e.x, e.y, s.fin() * 5f);
                });

                stroke(0.5f + e.fout());

                randLenVectors(e.id, 5, Interp.pow2Out.apply(e.fin()) * 15f, (x, y) -> {
                    float ang = Mathf.angle(x, y);
                    lineAngle(e.x + x, e.y + y, ang, Interp.pow2Out.apply(e.fout()) * 3 + 1.5f);
                });

                Drawf.light(e.x, e.y, 20f, e.color, 0.6f * e.fout());
            }),
            hitBulletColor2 = new Effect(16, e -> {
                color(Color.white, e.color, e.fin());

                e.scaled(12f, s -> {
                    stroke(0.5f + s.fout());
                    Lines.circle(e.x, e.y, s.fin() * 5f);
                });

                stroke(0.6f + e.fout());

                randLenVectors(e.id, 5, Interp.pow2Out.apply(e.fin()) * 18f, (x, y) -> {
                    float ang = Mathf.angle(x, y);
                    lineAngle(e.x + x, e.y + y, ang, Interp.pow2Out.apply(e.fout()) * 3 + 1.5f);
                });

                Drawf.light(e.x, e.y, 20f, e.color, 0.6f * e.fout());
            }),
            trailSmoke1 = new Effect(50, e -> {
                color(e.color);
                rand.setSeed(e.id);
                for(int i = 0; i < 9; i++){
                    float fin = e.fin() / rand.random(0.5f, 1f), fout = 1f - fin, angle = rand.random(360f), len = rand.random(0.5f, 1f);

                    if(fin <= 1f){
                        Tmp.v1.trns(angle, fin * 15f * len);

                        alpha((0.5f - Math.abs(fin - 0.5f)) * 2f);
                        Fill.circle(e.x + Tmp.v1.x, e.y + Tmp.v1.y, 0.5f + fout * 2f);
                    }
                }
            }),
            azuriteSmelt = new Effect(45, e -> {
                color(Color.valueOf("9eb8f5"), Color.lightGray, e.fin());
                randLenVectors(e.id, 4, e.fin() * 5f, (x, y) ->
                        Fill.square(e.x + x, e.y + y, e.fout() + 0.5f, 0)
                );
            }),
            translatorCharge = new Effect(90, e -> {
                if(e.data instanceof Float data) {
                    stroke(e.fin() * 1.5f * data);
                    alpha(e.fin()* e.fout());
                    color(Color.white);
                    randLenVectors(e.id, 16, Interp.pow2In.apply(e.foutpow()) * 32 * data, (x, y) -> {
                        float ang = Mathf.angle(x, y);
                        lineAngle(e.x + x, e.y + y, ang, (e.fout() * 6 + 1f)* data);
                    });
                }
            }).layer(Layer.blockOver+1),
            liquidDump = new Effect(35f, 80f, e -> {
                color(e.color.mul(1.002f));
                float data;
                if(e.data instanceof Float fg) data = fg;
                else {
                    data = 0;
                }
                randLenVectors(e.id, 3, e.finpow() * 10f, e.rotation, 12f, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, 300f*data + Interp.pow2In.apply(e.fout()));
                });
            }).layer(Layer.blockUnder - 2),
            vaporizeItem = new Effect(140, 50, e -> {
                Item item = (Item) e.data;
                if(item == null) return;

                float fin = e.fin();

                // bright flash at the start
                float flash = 1f - Mathf.clamp(fin * 4f);
                if(flash > 0f){
                    blend(Blending.additive);
                    color(Color.white, fin * 3f);
                    alpha(flash * 0.8f);
                    Fill.circle(e.x, e.y, 40f * flash);
                    blend();
                }
                CircleDistort.draw(e.x,e.y, 12*e.fout(), .5f*e.fout());
                float iconAlpha = Mathf.clamp(1f - fin * 1.5f);
                float iconSize = 16f;//iunno
                if(iconAlpha > 0f && item.fullIcon != null){
                    rand.setSeed(e.id);
                    color(Color.white);
                    alpha(iconAlpha * 0.7f);
                    Draw.rect(item.fullIcon, e.x+ rand.random(-9,9) * Interp.pow2In.apply(fin), e.y + rand.random(-9,9) * Interp.pow2In.apply(fin), (iconSize * 1.3f)*Interp.pow2In.apply(fin), (iconSize * 1.3f)*Interp.pow2In.apply(fin), rand.random(-360, 360)*fin);

                    color(Color.black);
                    alpha(iconAlpha);
                    Draw.rect(item.fullIcon, e.x+ rand.random(-9,9) * Interp.pow2In.apply(fin), e.y + rand.random(-9,9) * Interp.pow2In.apply(fin),(iconSize*1.2f)*Interp.pow2In.apply(fin), (iconSize*1.2f)*Interp.pow2In.apply(fin), rand.random(-360, 360)*fin);
                }
                rand.setSeed(e.id);
                for(int i = 0; i < 18; i++){
                    float angle = rand.random(360f);
                    float speed = rand.random(0.15f, 0.5f);
                    float drift = fin * 40f * speed;
                    Tmp.v1.trns(angle, drift);
                    float px = e.x + Tmp.v1.x;
                    float py = e.y + Tmp.v1.y;
                    float size = rand.random(0.4f, 1.4f) * (1f - fin * 0.6f);

                    color(Color.white);
                    alpha(1);
                    Fill.circle(px+ e.x+ rand.random(3, -3) * fin, py+ rand.random(3, -3) * fin, size);
                }
                if(fin < 0.6f){
                    float ringFin = fin / 0.6f;
                    color(Color.white);
                    alpha((1f - ringFin) * 0.2f);
                    stroke(1.2f * (1f - ringFin));
                    Lines.circle(e.x, e.y, 6f + ringFin * 32);
                }
                Draw.z(Layer.blockUnder-0.1f);
                if(fin < 0.2f){
                    float ringFin = fin / 0.2f;
                    color(Color.white);
                    alpha((1f - ringFin) * 0.6f);
                    stroke(2f * (1f - ringFin));
                    Lines.circle(e.x, e.y, 12f + ringFin * 40);
                }
                Draw.z(Layer.flyingUnitLow);
                color(Color.white);
                stroke(e.fout() * 1.4f);

                randLenVectors(e.id, 12, e.finpow() * 40, (x, y) -> {
                    float ang = Mathf.angle(x, y);
                    lineAngle(e.x + x, e.y + y, ang, e.fout() * 4 + 1f);
                });
            }).layer(Layer.flyingUnitLow);

    private static final Vec2 rv = new Vec2();

    public static void randMinLenVectors(long seed, int amount, float minLength, float maxLength, float angle, float range, float spread, Floatc2 cons) {
        rand.setSeed(seed);

        for (int i = 0; i < amount; ++i) {
            float len = minLength + rand.random(maxLength - minLength); // ensures len >= minLength
            rv.trns(angle + rand.range(range), len);
            cons.get(rv.x + rand.range(spread), rv.y + rand.range(spread));
        }
    }
}
