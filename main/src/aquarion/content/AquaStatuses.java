package aquarion.content;

import aquarion.world.graphics.AquaFx;
import arc.Events;
import arc.graphics.Color;
import arc.math.Interp;
import arc.math.Mathf;
import arc.util.Time;
import mindustry.content.Fx;
import mindustry.entities.Effect;
import mindustry.entities.bullet.BulletType;
import mindustry.entities.units.StatusEntry;
import mindustry.game.EventType;
import mindustry.gen.Unit;
import mindustry.graphics.Pal;
import mindustry.type.StatusEffect;

import static mindustry.Vars.state;
import static mindustry.content.StatusEffects.*;

public class AquaStatuses {
    public static StatusEffect ionized, flung, concussed, corroding, cold, weighted, rearmed, retrofit, armored, diminished, recovery, faster, tough, overloaded, loading, crammed, glassCannon, fortified, turreted, critical;
    public static void load(){
        // Tier 3
        glassCannon = new AquaStatusEffect("glass-cannon"){{
            healthMultiplier = 0.2f;
            speedMultiplier = 1.5f;
            reloadMultiplier = 3f;
            damageMultiplier = 1.4f;
            applyColor = Color.white;
        }};
        critical = new AquaStatusEffect("critical"){{
            speedMultiplier = 2.5f;
            healthMultiplier = 2;
            damageMultiplier = 0.2f;
            applyColor = Color.valueOf("e24c4c");
        }};
        turreted = new AquaStatusEffect("turreted"){{
            healthMultiplier = 4;
            speedMultiplier = 0;
            reloadMultiplier = 1.2f;
            damageMultiplier  = 2;
            applyColor = Color.valueOf("c8ff00");
        }};
        // Tier 2
        crammed = new AquaStatusEffect("crammed"){{
            healthMultiplier = 0.8f;
            speedMultiplier = 1.1f;
            reloadMultiplier = 1.6f;
            applyColor = Color.valueOf("f6baa3");
        }};
        fortified = new AquaStatusEffect("fortified"){{
            healthMultiplier = 2.5f;
            speedMultiplier = 0.8f;
            reloadMultiplier = 1.2f;
            init(()->{
                affinityBoth(this, crammed, (unit, result, time) -> {
                    unit.apply(turreted, 30 * Time.toSeconds);
                });
            });
        }};
        overloaded = new AquaStatusEffect("overloaded"){{
            healthMultiplier = 1.1f;
            speedMultiplier = 1.7f;
            damageMultiplier = 0.75f;
            dragMultiplier = 0.5f;

            applyColor = Color.valueOf("f87ea9");
            init(() -> {
                affinityBoth(this, crammed, (unit, result, time) -> {
                    unit.apply(glassCannon, 30 * Time.toSeconds);
                });
                affinityBoth(this, fortified, (unit, result, time) -> {
                    unit.apply(critical, 30 * Time.toSeconds );
                });
            });
        }};
        // Tier 1
        faster = new AquaStatusEffect("faster"){{
            speedMultiplier = 1.4f;
            applyEffect = AquaFx.fasterApply;
            applyColor = Color.valueOf("48f95d");
        }};
        tough = new AquaStatusEffect("tough"){{
            healthMultiplier = 1.5f;
            applyColor = Color.valueOf("f99548");
            applyEffect = AquaFx.toughApply;
            init(() -> {
                affinityBoth(this, faster, (unit, result, time) -> {
                    unit.apply(overloaded, 25 * Time.toSeconds);
                });
            });
        }};
        loading = new AquaStatusEffect("loading"){{
            reloadMultiplier = 1.3f;
            applyColor = Color.valueOf("f6cb62");
            applyEffect = AquaFx.loadingApply;
            init(() -> {
                affinityBoth(this, faster, (unit, result, time) -> {
                    unit.apply(crammed, 25 * Time.toSeconds);
                });
                affinityBoth(this, tough, (unit, result, time) -> {
                    unit.apply(fortified, 25 * Time.toSeconds);
                });
            });
        }};
        //End of alchemical statuses or smth
        cold = new StatusEffect("cold"){{
            speedMultiplier = 0.8f;
            damageMultiplier = 0.8f;
            reloadMultiplier = 0.9f;
            applyColor = Color.valueOf("a8b1ff");
            outline = false;
            buildSpeedMultiplier = 0.8f;
            effect = AquaFx.cold;
            allDatabaseTabs = true;
            transitionDamage = 15;
            init(() -> {
                affinityBoth(this, blasted, (unit, result, time) -> {
                    unit.damagePierce(transitionDamage);
                    if(unit.team == state.rules.waveTeam){
                        Events.fire(EventType.Trigger.blastFreeze);
                    }
                });
            });
        }};
        flung = new AquaStatusEffect("flung"){{
            dragMultiplier = 0.1f;
            color = Pal.health;
            effect = AquaFx.trailSmoke1;
            speedMultiplier = 0;
            fling = true;
            reloadMultiplier = 0.25f;
        }};
        weighted = new StatusEffect("weighted"){{
            dragMultiplier = 1.3f;
            show = true;
            color = Pal.accent;
            outline = false;
            speedMultiplier = 0.8f;
            permanent = true;
            healthMultiplier = 1.1f;
            effect = Fx.none;
        }};
        rearmed = new StatusEffect("rearmed"){{
            reloadMultiplier = 1.2f;
            damageMultiplier = 1.1f;
            show = true;
            color = Pal.accent;
            permanent = true;
            outline = false;
            effect = Fx.none;
            healthMultiplier = 0.9f;
        }};
        retrofit = new StatusEffect("retrofit"){{
            healthMultiplier = 1.5f;
            color = Pal.accent;
            speedMultiplier = 1.3f;
            show = true;
            outline = false;
            permanent = true;
            dragMultiplier = 0.9f;
            effect = Fx.none;
        }};
        armored = new StatusEffect("armored"){{
            speedMultiplier = 0.7f;
            color = Pal.accent;
            healthMultiplier = 1.8f;
            permanent = true;
            outline = false;
            dragMultiplier = 1.1f;
            show = true;
            reloadMultiplier = 0.8f;
        }};
        ionized = new StatusEffect("ionized"){{
            color = Color.valueOf("ffab84");
            damage = 0.167f;
            effect = AquaFx.ionizing;
            transitionDamage = 8f;
            outline = false;
            init(() -> {
                opposite(wet, freezing);
                affinityBoth(this, melting, (unit, result, time) -> {
                    unit.damagePierce(transitionDamage);
                    AquaFx.ionizing.at(unit.x + Mathf.range(unit.bounds() / 2f), unit.y + Mathf.range(unit.bounds() / 2f));
                    result.set(burning, Math.min(time + result.time, 300f));
                });
            });
        }};
        concussed = new StatusEffect("concussed"){{
            color = Color.valueOf("5e533f");
            effect = Fx.none;
            speedMultiplier = 0.6f;
            healthMultiplier = 0.8f;
            reloadMultiplier = 0.6f;
            outline = false;
        }};
        corroding = new StatusEffect("corroding"){{
            color = Color.valueOf("ffab84");
            damage = 0.05f;
            effect = Fx.none;
            transitionDamage = 8f;
            speedMultiplier = 0.9f;
            healthMultiplier = 0.8f;
            damageMultiplier = 1.1f;
            reloadMultiplier = 0.7f;
            outline = false;
        }};
        diminished = new StatusEffect("diminished"){{
            effect = AquaFx.diminished;
            speedMultiplier = 0.8f;
            damageMultiplier = 0.9f;
            healthMultiplier = 0.8f;
        }};
        recovery = new StatusEffect("recovery"){{
            effect = AquaFx.recovery;
            damage = -1.5f;
            speedMultiplier = 1.1f;
        }};
    }

    /** Registers a status reaction regardless of which effect is applied first. */
    private static void affinityBoth(StatusEffect existing, StatusEffect applied, StatusEffect.TransitionHandler handler){
        existing.affinity(applied, handler);
        applied.trans(existing, handler);
    }

    public static class AquaStatusEffect extends StatusEffect{
        public boolean fling = false;
        public BulletType deathBullet;
        public Effect deathEffect = Fx.none;
        public AquaStatusEffect(String name) {
            super(name);
        }
        @Override
        public boolean showUnlock(){
            return false;
        }

        /** Runs every tick on the affected unit while time is greater than 0. */
        public void update(Unit unit, StatusEntry entry){
            super.update(unit, entry);
            if(unit.dead){
                deathEffect.at(unit.x, unit.y);
            }
            if(deathBullet != null && unit.health <= 5){
                deathBullet.create(unit, unit.x, unit.y, unit.rotation);
                unit.kill();
            }
            if(fling){
                float prog = entry.time;
                unit.rotation += 0.01f;
                unit.elevation = Interp.pow2In.apply(Mathf.clamp(4*(prog+(-Mathf.pow(prog, 2)))));
            };
        }
    }
}
