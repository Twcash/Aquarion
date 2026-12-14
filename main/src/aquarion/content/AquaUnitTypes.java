package aquarion.content;

//import aquarion.gen.AquaLegsUnit;

import aquarion.annotations.Annotations;
import aquarion.gen.*;
import aquarion.units.abilities.DeathFxAbility;
import aquarion.units.effect.UnitTrail;
import aquarion.units.type.*;
import aquarion.units.type.rail.LiquidRailUnitType;
import aquarion.units.type.rail.PayloadRailUnitType;
import aquarion.units.type.rail.RailUnitType;
import aquarion.world.AI.*;
import aquarion.world.abilities.LightningFieldAbility;
import aquarion.world.entities.AquaLegConfig;
import aquarion.world.entities.DroneSpawnerBulletType;
import aquarion.world.entities.bullet.AquaBulletType;
import aquarion.world.entities.bullet.HarpoonBulletType;
import aquarion.world.entities.bullet.TentacleBulletType;
import aquarion.world.entities.parts.EnginePart;
import aquarion.world.graphics.AquaFx;
import aquarion.world.graphics.AquaPal;
import aquarion.world.units.UnitDamageState;
import aquarion.world.units.newTankUnitType;
import arc.graphics.Blending;
import arc.graphics.Color;
import arc.graphics.g2d.Fill;
import arc.graphics.g2d.Lines;
import arc.math.Interp;
import arc.math.Mathf;
import arc.math.geom.Rect;
import arc.math.geom.Vec2;
import mindustry.ai.UnitCommand;
import mindustry.ai.types.BuilderAI;
import mindustry.ai.types.FlyingFollowAI;
import mindustry.content.Fx;
import mindustry.content.Liquids;
import mindustry.content.StatusEffects;
import mindustry.entities.Effect;
import mindustry.entities.abilities.LiquidExplodeAbility;
import mindustry.entities.abilities.MoveEffectAbility;
import mindustry.entities.abilities.RepairFieldAbility;
import mindustry.entities.abilities.ShieldArcAbility;
import mindustry.entities.bullet.*;
import mindustry.entities.effect.ExplosionEffect;
import mindustry.entities.effect.MultiEffect;
import mindustry.entities.effect.SeqEffect;
import mindustry.entities.part.HoverPart;
import mindustry.entities.part.RegionPart;
import mindustry.entities.pattern.ShootAlternate;
import mindustry.entities.pattern.ShootBarrel;
import mindustry.gen.*;
import mindustry.graphics.Drawf;
import mindustry.graphics.Layer;
import mindustry.graphics.Pal;
import mindustry.type.UnitType;
import mindustry.type.Weapon;
import mindustry.type.unit.ErekirUnitType;
import mindustry.type.unit.MissileUnitType;
import mindustry.type.unit.TankUnitType;
import mindustry.type.weapons.RepairBeamWeapon;
import mindustry.world.meta.BlockFlag;
import mindustry.world.meta.Env;

import static aquarion.world.entities.parts.AquaPart.APartProg.*;
import static arc.graphics.g2d.Draw.color;
import static arc.graphics.g2d.Lines.stroke;
import static arc.math.Angles.randLenVectors;
import static mindustry.Vars.tilePayload;

public class AquaUnitTypes {
    public static ErekirUnitType recoil;
    //cruxahh
    public static UnitType fabricantDrone;
    public static UnitType path;
    public static UnitType isop, empusa, oratoria, rhombodera, parasphendale;
    public static UnitType frost, rime, verglas, glaciate, permafrost;
    public static UnitType cog, tenon, assembly, fabricant;
    //malis
    public static UnitType pawn, bishop, rook, malisKnight;
    public static @Annotations.EntityDef(value = {Unitc.class, JetUnitc.class}, serialize = false) UnitType martyr;
    public static @Annotations.EntityDef(value = {Unitc.class, DialogueUnitc.class, LegsUnit.class}, serialize = false) DefunctUnitType endure;
    public static @Annotations.EntityDef(value = {Unitc.class, FlyingDialogueUnitc.class}, serialize = false) DefunctUnitType vilify, maintainer;
    public static @Annotations.EntityDef(value ={Unitc.class, DropShipc.class}, serialize = false) AquaUnitType vanguard;
    public static @Annotations.EntityDef(value ={Unitc.class,  AquaLegsc.class}, serialize = false) AquaLegUnitType regality, voltaic, rally, timmy;
    public static @Annotations.EntityDef(value = {Unitc.class, AquaLegsc.class}, serialize = false) AquaLegUnitType mite, bulwark, rampart;
    public static UnitType visitor, mediumTruck, lightTruck, healCraft, revenant, triumph, wretch, haint, ghoul, wraith, chimera, amalgam, corpse, popper, spewer;
    public static @Annotations.EntityDef(value = {Unitc.class, Gerbc.class}, serialize = false) UnitType infantry, concussor, breaker, suppressor;
    public static @Annotations.EntityDef(value = {Unitc.class, Gerbc.class}, serialize = false) UnitType engineer;
    public static @Annotations.EntityDef({Unitc.class, GerbCorpsec.class}) UnitType infantryCorpse, engineerCorpse,
        concussorCorpse, breakerCorpse, suppressorCorpse;
    public static @Annotations.EntityDef(value = {Unitc.class, AquaMechc.class}) UnitType knight;
    //core units and transport

    public static @Annotations.EntityDef(value = {Unitc.class, Amphibiousc.class}) AmphibiousUnitType wort, maltose, kestose, trisacc, ambrosia;
    public static @Annotations.EntityDef(value = {Unitc.class, Buggyc.class}) BuggyUnitType krait;
    public static @Annotations.EntityDef(value = {Unitc.class, Burrowc.class}) BurrowUnitType trawl, trawlBody;
    public static UnitType gorge, burden;
    public static UnitType
        //Sharded units
            weld, pugnate, pillage, crest, reave, soar, raze, shatter, solder, castellan, index, byteUnit, apothecary;
        public static  UnitType  cull, quantify, simplify, multiply, cullButScorch;
    public static void loadContent() {
        burden = new PayloadRailUnitType("burden"){{
            health = 200;
            hitSize = 12;
            speed = 2f;
            railLength = 14f;
            railGap = 2f;
            outlineColor = AquaPal.tantDarkestTone;
        }};
        gorge = new LiquidRailUnitType("gorge"){{
            health = 200;
            speed = 2f;
            railGap = 1;
            railLength = 8f;
            liquidCapacity = 1500;
            outlineColor = AquaPal.tantDarkestTone;
        }};
        path = new RailUnitType("path"){{
            health = 200;
            accel = 0.02f;
            drag = 0.01f;
            railGap = 1;
            speed = 2;
            railLength = 8;
            outlineColor = AquaPal.tantDarkestTone;
            itemCapacity = 120;
        }};
        visitor = new UnitType("visitor") {{
            hitSize = 6;
            speed = 1.8f;
            outlineColor = AquaPal.tantDarkestTone;
            drawCell = false;
            constructor = MechUnit::create;
            boostMultiplier = 1.8f;
            canBoost = true;
            drownTimeMultiplier = 0.1f;
        }};
        cullButScorch = new UnitType("cull-but-scorch") {{
            payloadCapacity = (2 * 2) * tilePayload;
            outlineColor = AquaPal.tantDarkerTone;
            lowAltitude = flying = coreUnitDock = true;
            aiController = BuilderAI::new;
            constructor = UnitEntity::create;
            health = 80;
            healColor = Pal.accent;
            envRequired = Env.scorching;
            envDisabled = Env.none;

            engines.add(
                    new UnitEngine(0, -18 / 4f, 2.5f, -90),
                    new UnitEngine(0, 18 / 4f, 2.5f, 90)
            );
            setEnginesMirror(
                    new UnitEngine(16 / 4f, 0, 2.5f, 0)
            );
            speed = 9;
            fogRadius = 2;
            buildRange = 160;
            mineSpeed = 9;
            accel = 0.08f;
            drag = 0.1f;
            mineWalls = true;
            mineFloor = true;
            buildSpeed = 1.3f;
            rotateSpeed = 12;
            engineSize = 0;
            mineTier = 2;
            hitSize = 16;
            envEnabled |= Env.terrestrial | Env.underwater;
            envDisabled = Env.none;
            weapons.add(
                    new RepairBeamWeapon("cull-b") {{
                        mirror = false;
                        rotate = true;
                        autoTarget = true;
                        name = "cull-b";
                        x = 0;
                        y = 0;
                        controllable = false;
                        targetUnits = true;
                        targetBuildings = true;
                        fractionRepairSpeed = 0.03f;
                        widthSinMag = 0.11f;
                        healColor = laserColor = Pal.accent;
                        bullet = new BulletType() {{
                            maxRange = 80;
                        }};
                    }}
            );
        }};
        cull = new DamageStateUnitType("cull") {{
            payloadCapacity = (2 * 2) * tilePayload;
            outlineColor = AquaPal.tantDarkerTone;
            lowAltitude = flying = coreUnitDock = true;
            aiController = BuilderAI::new;
            constructor = UnitEntity::create;
            health = 80;
            healColor = Pal.accent;
            outlineColor = AquaPal.tantDarkestTone;

            engines.add(
                    new UnitEngine(0, -18 / 4f, 2.5f, -90),
                    new UnitEngine(0, 18 / 4f, 2.5f, 90)
            );
            setEnginesMirror(
                    new UnitEngine(16 / 4f, 0, 2.5f, 0)
            );
            speed = 9;
            fogRadius = 2;
            buildRange = 160;
            mineSpeed = 9;
            accel = 0.08f;
            drag = 0.1f;
            mineWalls = true;
            mineFloor = true;
            buildSpeed = 1.3f;
            rotateSpeed = 12;
            engineSize = 0;
            mineTier = 2;
            hitSize = 16;
            envEnabled |= Env.terrestrial | Env.underwater;
            envDisabled = Env.none;
            weapons.add(
                    new RepairBeamWeapon("cull-b") {{
                        mirror = false;
                        rotate = true;
                        autoTarget = true;
                        name = "cull-b";
                        x = 0;
                        y = 0;
                        controllable = false;
                        targetUnits = true;
                        targetBuildings = true;
                        fractionRepairSpeed = 0.03f;
                        widthSinMag = 0.11f;
                        healColor = laserColor = Pal.accent;
                        bullet = new BulletType() {{
                            maxRange = 80;
                        }};
                    }}
            );
        }};
        quantify = new UnitType("quantify"){{
            outlineColor = AquaPal.tantDarkerTone;
            lowAltitude = flying = coreUnitDock = true;
            aiController = BuilderAI::new;
            constructor = UnitEntity::create;
            health = 250;
            healColor = Pal.accent;
            outlineColor = AquaPal.tantDarkestTone;
            setEnginesMirror(
                    new UnitEngine(22 / 4f, 22/4f, 3f, -45),
                    new UnitEngine(22 / 4f, -22/4f, 3f, 180+45)
            );
            speed = 7.5f;
            fogRadius = 5;
            buildRange = 350;
            accel = 0.08f;
            drag = 0.1f;
            mineWalls = false;
            mineFloor = false;
            drawCell = false;
            buildSpeed = 4f;
            rotateSpeed = 9;
            engineSize = 0;
            mineTier = 2;
            hitSize = 20;
            envEnabled |= Env.terrestrial | Env.underwater;
            envDisabled = Env.none;
        }};
        multiply = new AquaUnitType("multiply"){{
            outlineColor = AquaPal.tantDarkerTone;
            lowAltitude = flying = coreUnitDock = true;
            aiController = BuilderAI::new;
            constructor = UnitEntity::create;
            health = 70;
            setTrails(new UnitTrail(){{
                this.length = 12;
                this.swayScale = 2;
                swayPhase = 2;
                swayAmplitude = 3;
                swayYAmplitude = 0;
                color =  Pal.accent;
                this.tailAlpha = 0.1f;
                tailColor = Pal.accent;
            }}, new UnitTrail(){{
                this.length = 12;
                this.width = 2;
                this.tailAlpha = 0;
                this.tailColor = Pal.accentBack;
                pulseAmplitude = 0.1f;
                pulseScale = 12;
            }},new UnitTrail(){{
                this.length = 12;
                this.swayScale = 2;
                swayPhase = 0;
                swayAmplitude = 3;
                swayYAmplitude = 0;
                this.tailAlpha = 0.1f;
                color = Pal.accent;
                tailColor = Pal.accent;
            }});
            healColor = Pal.accent;
            outlineColor = AquaPal.tantDarkestTone;
            engineOffset = 22/4f;
            engineSize = 4;
            speed = 16;
            fogRadius = 5;
            buildRange = 120;
            mineSpeed = 20;
            accel = 0.08f;
            drag = 0.1f;
            mineWalls = true;
            mineFloor = true;
            buildSpeed = 1f;
            drawCell = false;
            rotateSpeed = 9;
            mineTier = 2;
            hitSize = 20;
            envEnabled |= Env.terrestrial | Env.underwater;
            envDisabled = Env.none;
            weapons.add(
                    new RepairBeamWeapon() {{
                        mirror = false;
                        rotate = true;
                        autoTarget = true;
                        x = 0;
                        y = 0;
                        controllable = false;
                        targetUnits = true;
                        targetBuildings = true;
                        fractionRepairSpeed = 0.06f;
                        widthSinMag = 0.11f;
                        healColor = laserColor = Pal.accent;
                        bullet = new BulletType() {{
                            maxRange = 80;
                        }};
                    }}
            );
        }};
        simplify = new UnitType("simplify"){{
            payloadCapacity = (2 * 2) * tilePayload;
            outlineColor = AquaPal.tantDarkerTone;
            lowAltitude = flying = coreUnitDock = true;
            aiController = BuilderAI::new;
            constructor = UnitEntity::create;
            health = 300;
            healColor = Pal.accent;
            outlineColor = AquaPal.tantDarkestTone;
            engineOffset = 20/4f;
            speed = 5;
            fogRadius = 2;
            buildRange = 200;
            mineSpeed = 0;
            accel = 0.08f;
            drag = 0.1f;
            mineWalls = false;
            mineFloor = false;
            drawCell = false;
            strafePenalty = 0.9f;
            buildSpeed = 1.3f;
            rotateSpeed = 12;
            engineSize = 2;
            mineTier = 0;
            hitSize = 20;
            envEnabled |= Env.terrestrial | Env.underwater;
            envDisabled = Env.none;
            weapons.add(
                    new Weapon("simplify-weapon") {{
                        x = 0;
                        y = 2;
                        shoot.shots = 4;
                        inaccuracy = 4;
                        shoot.shotDelay = 1;
                        reload = 60;
                        shootSound = Sounds.shootLaser;
                        bullet = new BasicBulletType(8,11, "aquarion-bolt"){{
                            frontColor = backColor = lightColor = trailColor = hitColor = Pal.accent;
                            homingPower = 0.05f;
                            shootEffect = Fx.shootSmallColor;
                            smokeEffect = AquaFx.shootSmoke1;
                            lifetime = 15;
                            buildingDamageMultiplier = 0.5f;
                            keepVelocity = false;
                            width = 6;
                            height = 12;
                            trailLength = 9;
                            hitEffect = AquaFx.hitBulletColor1;
                        }};
                    }}
            );
        }};
//        gerbTest = new GerbUnitType("light-infantry") {{
//            health = 210;
//            armor = 1;
//            legCount = 6;
//            envEnabled |= Env.terrestrial | Env.underwater;
//            envDisabled = Env.none;
//            legStraightness = 0.3f;
//            baseLegStraightness = 0.5f;
//            lockLegBase = true;
//            speed = 0.45f;
//            constructor = LegsUnit::create;
//            abilities.add(
//                    new DamageStateEffectAbility(0f, -7f, Pal.sapBulletBack, new ParticleEffect() {{
//                        particles = 1;
//                        sizeFrom = 8;
//                        sizeTo = 0;
//                        sizeInterp = Interp.pow10Out;
//                        length = 0;
//                        baseLength = 9;
//                        layer = 10;
//                        lifetime = 2000;
//                        colorFrom = Color.valueOf("65d45330");
//                        colorTo = Color.valueOf("48903c0");
//                    }}, 90f, .3f) {{
//                    }}, new SpawnDeathAbility(InfantryGerbCorpse, 0, 1) {{
//                        randAmount = 1;
//                    }});
//            legMinLength = 0.9f;
//            legMaxLength = 1.1f;
//            hitSize = 12;
//            legMoveSpace = 1.2f;
//            legLength = 9;
//            legPairOffset = 1;
//            legExtension = 0.5f;
//            variants = 7;
//            rotateSpeed = 6;
//            legBaseOffset = 4;
//            faceTarget = false;
//            allowLegStep = false;
//            drownTimeMultiplier = 9000; //too lazy to implement java
//            mechStepParticles = true;
//            weapons.add(new Weapon("aquarion-infantry-rifle") {{
//                            mirror = false;
//                            x = 6;
//                            y = -1f;
//                            recoil = 2f;
//                            layerOffset = 1f;
//                            outlineColor = AquaPal.tantDarkerTone;
//                            recoilTime = 15f;
//                            rotate = true;
//                            rotateSpeed = 1.2f;
//                            reload = 20;
//                            shootY = 22;
//                            range = 90;
//                            bullet = new BasicBulletType(2.5f, 9) {{
//                                width = 9f;
//                                height = 12f;
//                                shootEffect = AquaFx.shootLong;
//                                shootSound = Sounds.blaster;
//                                trailLength = 9;
//                                trailWidth = 2;
//                                lifetime = 45f;
//                                maxRange = 80;
//                                frontColor = hitColor = lightColor = Color.white;
//                                backColor = trailColor = Pal.techBlue;
//                            }};
//                        }}
//            );
//        }};
//        rivulet = new UnitType("rivulet") {{
//            controller = u -> new CargoAI();
//            isEnemy = false;
//            allowedInPayloads = false;
//            logicControllable = false;
//            playerControllable = false;
//            envDisabled = 0;
//
//            drag = 0.06f;
//            rotateSpeed = 9f;
//            accel = 0.15f;
//
//            speed = 0.6f;
//            hidden = true;
//            targetable = false;
//            envEnabled |= Env.underwater;
//            outlineColor = AquaPal.tantDarkestTone;
//            payloadCapacity = 0f;
//            health = 200f;
//            drawCell = false;
//            engineSize = 0;
//            constructor = BuildingTetherPayloadUnit::create;
//            flying = true;
//            itemCapacity = 100;
//        }};
//        iris = new UnitType("iris") {{
//            constructor = UnitEntity::create;
//            hitSize = 4;
//            speed = 6f;
//            accel = 0.04f;
//            drag = 0.02f;
//            isEnemy = false;
//            coreUnitDock = true;
//            itemCapacity = 30;
//            //builds slow bc I hate fun
//            buildSpeed = 0.05f;
//            health = 30;
//            //more armored
//            armor = 5;
//            engineSize = 0;
//            drawCell = false;
//            targetable = false;
//            hittable = false;
//            buildRange = 200;
//            allowedInPayloads = false;
//            canAttack = false;
//            lowAltitude = false;
//            rotateMoveFirst = true;
//            outlineColor = AquaPal.tantDarkestTone;
//            drawBuildBeam = true;
//            rotateSpeed = 360;
//            flying = true;
//        }};
//        weep = new MultiLegSegmentUnit("weep") {{
//            constructor = LegsUnit::create;
//            legCount = 6;
//            legLength = 35;
//            legSegments = 5;
//            hitSize = 25;
//            speed = 0.65f;
//            legBaseOffset = 5;
//            rotateSpeed = 1.6f;
//            lockLegBase = true;
//            drawCell = false;
//            baseLegStraightness = 0.2f;
//            legStraightness = 0.1f;
//            shadowElevation = 0.25f;
//            stepShake = 0;
//            legPairOffset = 1;
//            outlineColor = Color.valueOf("0e0512");
//            hovering = true;
//            health = 540;
//            armor = 4;
//        }};
//        strut = new MechanicalUnitType("strut") {{
//            weapons.add(new Weapon("aquarion-strut-weapon") {{
//                mirror = true;
//                reload = 25;
//                x = 7.5f;
//                top = false;
//                recoil = 0;
//                flipSprite = true;
//                rotate = false;
//                shootY = 5;
//                shootCone = 5;
//                shootSound = Sounds.shootAlt;
//                bullet = new BasicBulletType(4f, 25, "aquarion-bolt") {{
//                    frontColor = hitColor = Color.white;
//                    width = 18;
//                    shrinkX = 0f;
//                    shrinkY = 0.75f;
//                    height = 18;
//                    trailLength = 9;
//                    trailWidth = 2;
//                    shootEffect = Fx.shootBig2;
//                    hitEffect = despawnEffect = Fx.hitBulletColor;
//                    trailRotation = true;
//                    trailEffect = AquaFx.strutBulletTrail;
//                    trailInterval = 5;
//                    backColor = trailColor = lightColor = Pal.lightOrange;
//                    lifetime = 25;
//
//                }};
//            }});
//            constructor = MechUnit::create;
//            speed = 0.8f;
//            stepShake = 0.5f;
//            rotateSpeed = 1.75f;
//            drawCell = false;
//            baseRotateSpeed = 2f;
//            drag = 0.5f;
//            accel = 0.75f;
//            health = 550;
//            hitSize = 15;
//            armor = 0;
//            mechLegColor = AquaPal.tantDarkestTone;
//            outlineColor = AquaPal.tantDarkestTone;
//            abilities.add(
//                    new DamageStateEffectAbility(0f, 0f, Pal.sapBulletBack, new ParticleEffect() {{
//                        particles = 3;
//                        sizeFrom = 8;
//                        sizeTo = 0;
//                        lenFrom = 0;
//                        lenTo = 6;
//                        line = true;
//                        length = 15;
//                        baseLength = 2;
//                        layer = 90;
//                        lifetime = 10;
//                        colorFrom = Color.valueOf("ffea97");
//                        colorTo = Color.valueOf("ffea9710");
//                    }}, 90f, .6f) {{
//                    }},
//                    new DamageStateEffectAbility(0f, 0f, Pal.sapBulletBack, new ParticleEffect() {{
//                        particles = 3;
//                        sizeFrom = 0;
//                        sizeTo = 4;
//                        lifetime = 80;
//                        layer = 80;
//                        colorFrom = Color.valueOf("262323");
//                        colorTo = Color.valueOf("746f6f10");
//                    }}, 15f, .4f) {{
//                    }});
//        }};
//        truss = new MechanicalUnitType("truss") {{
//            weapons.add(new Weapon() {{
//                mirror = true;
//                reload = 60;
//                x = 8f;
//                top = false;
//                recoil = 0;
//                flipSprite = true;
//                rotate = false;
//                shootY = 5;
//                inaccuracy = 4;
//                shoot = new ShootSine() {{
//                    shots = 10;
//                    shotDelay = 5;
//                }};
//                shootSound = Sounds.shootSnap;
//                bullet = new MissileBulletType(4f, 25, "missile-large") {{
//                    frontColor = hitColor = Color.white;
//                    width = 12;
//                    homingPower = 0.05f;
//                    shrinkX = 0.1f;
//                    shrinkY = 0f;
//                    velocityRnd = 0.17f;
//                    height = 12;
//                    knockback = 0.1f;
//                    trailLength = 9;
//                    trailWidth = 2;
//                    shootEffect = Fx.shootBig;
//                    hitEffect = despawnEffect = Fx.hitBulletColor;
//                    trailRotation = true;
//                    trailEffect = AquaFx.strutBulletTrail;
//                    trailInterval = 2;
//                    backColor = trailColor = lightColor = Pal.lightOrange;
//                    lifetime = 30;
//
//                }};
//            }});
//            constructor = MechUnit::create;
//            speed = 0.65f;
//            stepShake = 0.6f;
//            rotateSpeed = 1.95f;
//            drawCell = false;
//            baseRotateSpeed = 3.5f;
//            drag = 0.7f;
//            accel = 0.85f;
//            health = 950;
//            hitSize = 20;
//            armor = 3;
//            mechLegColor = AquaPal.tantDarkestTone;
//            outlineColor = AquaPal.tantDarkestTone;
//            abilities.add(
//                    new DamageStateEffectAbility(0f, 0f, Pal.sapBulletBack, new ParticleEffect() {{
//                        particles = 3;
//                        sizeFrom = 8;
//                        sizeTo = 0;
//                        lenFrom = 0;
//                        lenTo = 6;
//                        line = true;
//                        length = 15;
//                        baseLength = 2;
//                        layer = 90;
//                        lifetime = 10;
//                        colorFrom = Color.valueOf("ffea97");
//                        colorTo = Color.valueOf("ffea9710");
//                    }}, 90f, .6f) {{
//                    }},
//                    new DamageStateEffectAbility(0f, 0f, Pal.sapBulletBack, new ParticleEffect() {{
//                        particles = 3;
//                        sizeFrom = 0;
//                        sizeTo = 4;
//                        lifetime = 80;
//                        layer = 80;
//                        colorFrom = Color.valueOf("262323");
//                        colorTo = Color.valueOf("746f6f10");
//                    }}, 15f, .4f) {{
//                    }});
//        }};
//        joist = new MechanicalUnitType("joist") {{
//            weapons.add(new Weapon() {{
//                mirror = true;
//                reload = 60;
//                x = 12f;
//                top = false;
//                recoil = 0;
//                rotate = false;
//                shootY = 9;
//                shootCone = 5;
//                shoot.shots = 3;
//                shoot.shotDelay = 5;
//                shootSound = Sounds.shootBig;
//                bullet = new FlakBulletType(4f, 25) {{
//                    frontColor = hitColor = Color.white;
//                    width = 16;
//                    sprite = "missile-large";
//                    homingPower = 0.01f;
//                    shrinkX = 0f;
//                    shrinkY = 0.85f;
//                    height = 19;
//                    trailLength = 12;
//                    trailWidth = 6;
//                    homingDelay = 15f;
//                    explodeRange = 5f;
//                    collidesGround = true;
//                    collidesAir = false;
//                    explodeDelay = 0f;
//                    flakInterval = 20f;
//                    despawnShake = 1f;
//                    shootEffect = Fx.shootSmokeSquareBig;
//                    smokeEffect = Fx.shootSmokeDisperse;
//                    hitEffect = despawnEffect = Fx.hitBulletColor;
//                    trailRotation = true;
//                    trailEffect = AquaFx.strutBulletTrail;
//                    trailInterval = 5;
//                    backColor = trailColor = lightColor = Color.valueOf("ffcb64");
//                    lifetime = 45;
//                    fragBullets = 3;
//                    fragBullet = new BasicBulletType(4f, 5, "aquarion-bolt") {{
//                        frontColor = hitColor = Color.white;
//                        width = 18;
//                        shrinkX = 0f;
//                        shrinkY = 0.75f;
//                        height = 18;
//                        trailLength = 12;
//                        trailWidth = 3;
//                        shootEffect = Fx.shootBig2;
//                        hitEffect = despawnEffect = Fx.hitBulletColor;
//                        trailRotation = true;
//                        trailEffect = AquaFx.strutBulletTrail;
//                        trailInterval = 5;
//                        lightning = 3;
//                        lightningLength = 5;
//                        lightningDamage = 5;
//                        backColor = trailColor = lightColor = Pal.lightOrange;
//                        lifetime = 25;
//
//                    }};
//                }};
//            }});
//            abilities.add(
//                    new DamageStateEffectAbility(0f, 0f, Pal.sapBulletBack, new ParticleEffect() {{
//                        particles = 6;
//                        sizeFrom = 10;
//                        sizeTo = 0;
//                        lenFrom = 0;
//                        lenTo = 9;
//                        line = true;
//                        length = 15;
//                        baseLength = 2;
//                        layer = 90;
//                        lifetime = 10;
//                        colorFrom = Color.valueOf("ffea97");
//                        colorTo = Color.valueOf("ffea9710");
//                    }}, 90f, .6f) {{
//                    }},
//                    new DamageStateEffectAbility(0f, 0f, Pal.sapBulletBack, new ParticleEffect() {{
//                        particles = 6;
//                        sizeFrom = 0;
//                        sizeTo = 6;
//                        lifetime = 80;
//                        layer = 80;
//                        colorFrom = Color.valueOf("262323");
//                        colorTo = Color.valueOf("746f6f10");
//                    }}, 15f, .4f) {{
//                    }});
//            constructor = MechUnit::create;
//            speed = 0.5f;
//            stepShake = 0.7f;
//            rotateSpeed = 1.25f;
//            drawCell = false;
//            baseRotateSpeed = 2f;
//            drag = 0.7f;
//            accel = 0.85f;
//            health = 2250;
//            hitSize = 25;
//            armor = 6;
//            mechLegColor = AquaPal.tantDarkestTone;
//            outlineColor = AquaPal.tantDarkestTone;
//            shadowElevation = 0.5f;
//        }};
//        buttress = new MechanicalUnitType("buttress") {{
//            weapons.add(new Weapon() {{
//                mirror = true;
//                reload = 60;
//                x = 12f;
//                top = false;
//                recoil = 0;
//                rotate = false;
//                shootY = 9;
//                shootCone = 5;
//                shoot.shots = 3;
//                shoot.shotDelay = 5;
//                shootSound = Sounds.shootBig;
//            }});
//            constructor = MechUnit::create;
//            speed = 0.35f;
//            stepShake = 0.8f;
//            rotateSpeed = 1.15f;
//            drawCell = false;
//            baseRotateSpeed = 1.75f;
//            drag = 0.7f;
//            accel = 0.85f;
//            health = 6500;
//            hitSize = 35;
//            armor = 12;
//            mechLegColor = AquaPal.tantDarkestTone;
//            outlineColor = AquaPal.tantDarkestTone;
//            shadowElevation = 0.9f;
//            abilities.add(
//                    new DamageStateEffectAbility(0f, 0f, Pal.sapBulletBack, Fx.burning, 5, 25),
//                    new DamageStateEffectAbility(0f, 0f, Pal.sapBulletBack, new ParticleEffect() {{
//                        particles = 6;
//                        sizeFrom = 10;
//                        sizeTo = 0;
//                        lenFrom = 0;
//                        lenTo = 9;
//                        line = true;
//                        length = 15;
//                        baseLength = 2;
//                        layer = 90;
//                        lifetime = 10;
//                        colorFrom = Color.valueOf("ffea97");
//                        colorTo = Color.valueOf("ffea9710");
//                    }}, 90f, .6f) {{
//                    }},
//                    new DamageStateEffectAbility(0f, 0f, Pal.sapBulletBack, new ParticleEffect() {{
//                        particles = 9;
//                        sizeFrom = 0;
//                        sizeTo = 9;
//                        lifetime = 80;
//                        layer = 80;
//                        colorFrom = Color.valueOf("262323");
//                        colorTo = Color.valueOf("746f6f10");
//                    }}, 15f, .4f) {{
//                    }});
//        }};
//        stanchion = new MechanicalUnitType("stanchion") {{
//            weapons.add(new Weapon() {{
//                mirror = true;
//                reload = 60;
//                x = 12f;
//                top = false;
//                recoil = 0;
//                rotate = false;
//                shootY = 9;
//                shootCone = 5;
//                shoot.shots = 3;
//                shoot.shotDelay = 5;
//                shootSound = Sounds.shootBig;
//            }});
//            constructor = MechUnit::create;
//
//            speed = 0.25f;
//            stepShake = 1f;
//            rotateSpeed = 1f;
//            drawCell = false;
//            baseRotateSpeed = 1.5f;
//            drag = 0.7f;
//            accel = 0.85f;
//            health = 15280;
//            hitSize = 58;
//            armor = 34;
//            mechLegColor = AquaPal.tantDarkestTone;
//            outlineColor = AquaPal.tantDarkestTone;
//            shadowElevation = 1.2f;
//            abilities.add(
//                    new DamageStateEffectAbility(0f, 0f, Pal.sapBulletBack, new ParticleEffect() {{
//                        particles = 6;
//                        sizeFrom = 10;
//                        sizeTo = 0;
//                        lenFrom = 0;
//                        lenTo = 9;
//                        line = true;
//                        length = 15;
//                        baseLength = 2;
//                        layer = 90;
//                        lifetime = 10;
//                        colorFrom = Color.valueOf("ffea97");
//                        colorTo = Color.valueOf("ffea9710");
//                    }}, 90f, .6f) {{
//                    }},
//                    new DamageStateEffectAbility(0f, 0f, Pal.sapBulletBack, new ParticleEffect() {{
//                        particles = 12;
//                        sizeFrom = 0;
//                        sizeTo = 18;
//                        lifetime = 80;
//                        layer = 80;
//                        colorFrom = Color.valueOf("262323");
//                        colorTo = Color.valueOf("746f6f10");
//                    }}, 10f, .4f) {{
//                    }});
//        }};
        mite = new AquaLegUnitType("mite"){{
            stepEffectScale = 0.25f;
            liquidStepEffectScale = 0.35f;
            stepSound = Sounds.mechStepSmall;
            damageState = new UnitDamageState(){{
                firstEffect  = AquaFx.smokePuff1;
                firstColor = Color.gray;
                secondColor = Pal.lighterOrange;
                firstChance = 0.08f;
                secondChance = 0.04f;
                firstPower = 2f;
                secondPower = 3f;
                radiusScale = 0.35f;
            }};
            hitSize = 4;
            bodySway = 0.1f;
            bodySwayForward = 0.1f;
            speed = 0.9f;
            legMoveSpace =2f;
            legSequence.addAll(
                new AquaLegConfig(2.5f, 2.5f, -45f, 3f){{segments = 1;}},
                new AquaLegConfig(-2.5f, 2.5f, 45f, 3f){{segments = 1;}},
                new AquaLegConfig(2.5f, -2.5f, -135f, 3f){{segments = 1;}},
                new AquaLegConfig(-2.5f, -2.5f, 135f, 3f){{segments = 1;}}
            );
            mechStepParticles = false;
            legContinuousMove = lockLegBase = true;
            drawCell = false;
            legLength = 4;
            legBaseOffset = 2.5f;
            faceTarget = true;
            legCount = 4;
            outlineColor = AquaPal.tantDarkestTone;
            legGroupSize = 2;
            weapons.add(new Weapon("mite-weapon"){{
                x = 0;
                y = 0;
                reload = 90;
                rotate = false;
                cooldownTime = 120;
                recoil = 0;
                bullet = new LaserBoltBulletType(4, 25){{
                    frontColor = backColor = AquaPal.redDecal1;
                    hitEffect = despawnEffect = AquaFx.hitBulletColor1;
                    shootEffect = Fx.shootSmallColor;
                    smokeEffect = AquaFx.shootSmoke1;
                    lifetime = 30;
                }};
            }});
        }};
        bulwark = new AquaLegUnitType("bulwark") {{
            speed = 0.45f;
            hitSize = 8;
            range = 150;
            allDatabaseTabs = true;
            drownTimeMultiplier = 2.5f;
            health = 650;
            armor = 2;
            lockLegBase = true;
            stepSound = Sounds.mechStepSmall;
            targetAir = false;
            rotateMoveFirst = true;
            mechLegColor = AquaPal.tantDarkestTone;
            rotateSpeed = 0.75f;
            shadowElevation = 0.12f;
            outlines = true;
            legMoveSpace = 2.5f;
            drawLegSoftShadow = false;
            drawCell = false;
            legSequence.addAll(new AquaLegConfig(-4, -7, -10, 10){{segments = 1;}}
            ,new AquaLegConfig(4, -7, -0, 10){{segments = 1;}});
            outlineColor = AquaPal.tantDarkestTone;
            damageState = new UnitDamageState(){{
                firstEffect  = AquaFx.smokePuff2;
                firstColor = Color.gray;
                secondColor = Pal.lighterOrange;
                firstChance = 0.08f;
                secondChance = 0.04f;
                firstPower = 2f;
                secondPower = 3f;
                radiusScale = 0.6f;
            }};
            weapons.addAll(new Weapon("aquarion-bulwark-weapon") {{
                rotate = true;
                rotateSpeed = 1.3f;
                mirror = false;
                x = 0;
                y = -4;
                recoil = 2;
                shootSound = AquaSounds.shootGrace;
                shootY = 6;
                reload = 180;
                ;
                parts.addAll(new RegionPart("-barrel") {{
                    moveY = -3f;
                    y = 3;
                    outline = false;
                    progress = PartProgress.recoil.curve(Interp.pow2In);
                    heatColor = new Color(1f, 0.1f, 0.1f);
                    mirror = false;
                    under = true;
                }}, new RegionPart("-sink") {{
                    progress = PartProgress.recoil.curve(Interp.pow5In);
                    y = 3;
                    outline = false;
                    heatColor = new Color(1f, 0.1f, 0.1f);
                    moveY = -4f;
                    under = true;
                }});
                bullet = new BasicBulletType() {{
                    collidesAir = false;
                    speed = 3.5f;
                    damage = 30;
                    shrinkY = 0;
                    shootEffect = AquaFx.shootBigger;
                    smokeEffect = AquaFx.shootSmoke1;
                    shrinkX = 0.2f;
                    hitSize = 4;
                    recoil = 1;
                    fragBullets = 3;
                    hitEffect = despawnEffect = AquaFx.hitBulletColor2;
                    frontColor = AquaPal.fireLight1;
                    status = StatusEffects.burning;
                    statusDuration = 4 * 60f;
                    backColor = lightColor = trailColor = AquaPal.fireLight2;
                    width = height = 12;
                    knockback = 2;
                    trailLength = 12;
                    trailInterp = v -> Math.max(Interp.pow2Out.apply(v), 0.95f);
                    fragBullet = new BasicBulletType(4, 9) {{
                        frontColor = AquaPal.fireLight1;
                        backColor = lightColor = trailColor = AquaPal.fireLight2;
                        lifetime = 20;
                        status = StatusEffects.burning;
                        statusDuration = 1.5f * 60f;
                        trailLength = 4;
                        width = 8;
                        height = 4;
                        hitEffect = despawnEffect = AquaFx.hitBulletColor2;
                    }};
                }};
            }});
        }};
        regality = new AquaLegUnitType("regality"){{
            health = 1280;
            armor = 6;
            hitSize = 8*3f;
            speed = 0.55f;
            rotateSpeed = 0.9f;
            baseRotateSpeed = 0.5f;
            drawCell = false;
            strafePenalty = 0.8f;
            shadowElevation = 0.5f;
            outlineColor = AquaPal.tantDarkestTone;
            legLengthScl = 1;
            legMoveSpace = 2.9f;
            parts.addAll(new RegionPart(){{
                moveX = -8;
                this.name = "aquarion-regality-rack";
                layerOffset = -0.02f;
                weaponIndex = 1;
                progress = PartProgress.smoothReload;
            }}, new RegionPart("-missile"){{
                layerOffset = -0.01f;
                moveX = -8;
                weaponIndex = 1;
                progress = PartProgress.smoothReload;
            }});
            legBaseUnder = true;
            stepSound = Sounds.mechStepHeavy;
            groundLayer = Layer.legUnit+1;
            legSequence.addAll(
                    new AquaLegConfig(70/4f/2f, -60/2f/4f, -9f, 14),
                    new AquaLegConfig(-70/2f/4f, -60/2f/4f, 9f, 14)
            );
            weapons.add(new Weapon(){{
                shootY = 10;
                rotate = false;
                mirror = false;
                reload = 120;
                y = 80/8f;
                x = -128/8f;
                shootSound = Sounds.shootConquer;
                recoil = 0;
                ejectEffect = Fx.casing2;
                bullet = new AquaBulletType(10, 120, "aquarion-bolt"){{
                    shootEffect = Fx.shootBigColor;
                    smokeEffect = AquaFx.shootSmoke3;
                    width = 8;
                    height = 12;
                    keepVelocity = false;
                    splashDamageRadius = 48;
                    splashDamage = 120;
                    rotationRecoilTime = 2;
                    shouldRecoilRotation = true;
                    recoil = 1;
                    lifetime = 45f;
                    shootCone = 5;
                    knockback = 2;
                    flipRotationRecoil = false;
                    rotationRecoil = 40;
                    despawnHit = true;
                    despawnEffect = hitEffect = AquaFx.graceExplosion;
                    trailLength = 12;
                    frontColor = AquaPal.redDecal1;
                    backColor = trailColor = lightColor = hitColor = AquaPal.redDecal1Dark;
                }};
            }},new Weapon(){{
                reload = 240;
                recoil = 1;
                shootCone = 5;
                x = 128/8f;
                y = 0;
                mirror = false;
                rotate = false;
                bullet = new AquaBulletType(2, 0, "aquarion-regality-missile-thing"){{
                    splashDamageRadius = 50;
                    splashDamage = 200;
                    frontColor = backColor = Color.valueOf("f3a155");
                    //trailEffect = Fx.missileTrailSmokeSmall;
                    trailLength = 12;
                    smokeEffect = AquaFx.shootSmokeMissile1;
                    shootEffect = Fx.none;
                    trailTailAlpha = 0;
                    shrinkX = shrinkY = 0;
                    trailInterval = 2;
                    homingPower = 0.01f;
                    lifetime = 50;
                    drag = -0.05f;
                    knockback = 15;
                    layer = Layer.bullet - 1;
                    despawnEffect = hitEffect = Fx.titanExplosionLarge;
                    width = 32/4f;
                    height = 96/4f;
                }};
            }});

        }};
        voltaic = new AquaLegUnitType("voltaic"){{
            health = 3500;
            armor = 20;
            hitSize = 8 * 3f;
            speed = 0.9f;
            rotateSpeed = 1.2f;
            baseRotateSpeed = 0.5f;
            drawCell = false;
            strafePenalty = 0.8f;
            shadowElevation = 0.5f;
            outlineColor = AquaPal.tantDarkestTone;
            legLengthScl = 1;
            legMoveSpace = 2.8f;
            lockLegBase = true;
            legBaseUnder = true;
            stepSound = Sounds.mechStep;
            allowLegStep = true;
            legGroupSize = 1;
            groundLayer = Layer.legUnit + 1;
            legSequence.addAll(
                    new AquaLegConfig(70 / 4f / 2f, -60 / 2f / 4f, -30f, 22){{segments = 5;this.legExtension = 5f;}},
                    new AquaLegConfig(-70 / 2f / 4f, -60 / 2f / 4f, 30f, 22){{segments = 5;this.legExtension = 5f;}},
                    new AquaLegConfig(0,-4, 180f, 22){{segments = 5;this.legExtension = 5f;}}
            );
            weapons.addAll(new Weapon("voltaic-weapon"){{
                rotate = false; mirror = false;
                x = -43/4f;
                shoot.shotDelay = 2;
                shoot.shots = 10;
                reload = 90;
                shootSound = Sounds.shootArc;
                bullet = new LightningBulletType(){{
                    damage = 10;
                    lightningLength = 20;
                    lightningAngle = 15;
                }};
            }});
        }};
        pillage = new AquaUnitType("pillage") {{
            constructor = LegsUnit::create;
            speed = 0.34f;
            outlineColor = AquaPal.tantDarkestTone;
            hitSize = 8;
            range = 150;
            health = 350;
            legCount = 8;
            legGroupSize = 4;
            legMoveSpace = 0.7f;
            drawCell = false;
            legLength = 11;
            legBaseOffset = 6;
            legExtension = -1;
            legMaxLength = 1.1f;
            legMinLength = 0.8f;
            legStraightLength = 0.9f;
            legStraightness = 0.4f;
            damageState = new UnitDamageState(){{
                firstEffect  = AquaFx.smokePuff2;
                firstColor = Color.gray;
                secondColor = Pal.lighterOrange;
                firstChance = 0.08f;
                secondChance = 0.04f;
                firstPower = 2f;
                secondPower = 3f;
                radiusScale = 0.6f;
            }};
            weapons.add(new Weapon("aquarion-pillage-weapon") {{
                mirror = false;
                x = 0;
                y = 0;
                shootY = 6f;
                reload = 240;
                rotate = false;
                shootCone = 15;
                shoot.shots = 3;
                inaccuracy = 12;
                shootSound = Sounds.shootTank;
                cooldownTime = 90;
                bullet = new BasicBulletType(2, 45) {{
                    scaleLife = true;
                    splashDamage = 30;
                    splashDamageRadius = 10;
                    splashDamagePierce = false;
                    trailEffect = AquaFx.trailSmoke1;
                    hitEffect = AquaFx.hitBulletColor2;
                    despawnEffect = AquaFx.hitBulletColor2;
                    trailInterval = 5;
                    width = 8;
                    height = 10;
                    lifetime = 160;
                    shootEffect = AquaFx.shootGrace;
                    hitSound = Sounds.explosionDull;
                    frontColor = AquaPal.fireLight1;
                    backColor = lightColor = trailColor = AquaPal.fireLight2;
                }};
            }});

        }};
        weld = new AquaUnitType("weld") {{
            constructor = UnitWaterMove::create;
            speed = 0.9f;
            hitSize = 8;
            range = 80;
            health = 1100;
            armor = 4;
            allDatabaseTabs = true;
            targetAir = false;
            rotateMoveFirst = false;
            omniMovement = false;
            rotateSpeed = 2f;
            waveTrailX = 9;
            waveTrailY = -6f;
            trailLength = 12;
            outlines = true;
            drawCell = false;
            outlineColor = AquaPal.tantDarkestTone;
            weapons.addAll(new Weapon("aquarion-weld-weapon") {{
                rotate = true;
                rotateSpeed = 1.5f;
                mirror = false;
                x = 0;
                y = -1;
                recoil = 3;
                shootY = 5;
                reload = 30;
                shoot.shots = 2;
                shootSound = Sounds.shootArc;
                damageState = new UnitDamageState(){{
                    firstEffect  = AquaFx.smokePuff2;
                    firstColor = Color.gray;
                    secondColor = Pal.lighterOrange;
                    firstChance = 0.08f;
                    secondChance = 0.04f;
                    firstPower = 2f;
                    secondPower = 3f;
                    radiusScale = 0.6f;
                }};
                bullet = new LightningBulletType() {{
                    lightningColor = hitColor = Pal.techBlue;
                    damage = 25f;
                    lightningLength = 17;
                    lightningCone = 2f;
                    lightningLengthRand = 5;
                    shootEffect = Fx.shootSmokeSquareSparse;
                    lightningType = new BulletType(0.0001f, 0f) {{
                        lifetime = Fx.lightning.lifetime;
                        hitEffect = Fx.hitLancer;
                        despawnEffect = Fx.none;
                        status = StatusEffects.shocked;
                        statusDuration = 45f;
                        hittable = false;
                        collidesTeam = true;
                    }};
                }};
            }});
        }};
        solder = new AquaUnitType("solder") {{
            constructor = UnitWaterMove::create;
            speed = 0.55f;
            hitSize = 8 * 1.5f;
            range = 120;
            health = 600;
            armor = 4;
            allDatabaseTabs = true;
            targetAir = false;
            rotateMoveFirst = false;
            omniMovement = true;
            rotateSpeed = 1.1f;
            outlines = true;
            drawCell = false;
            waveTrailX = 9;
            trailLength = 12;
            trailScl = 5;
            outlineColor = AquaPal.tantDarkestTone;
            weapons.addAll(new Weapon("aquarion-solder-weapon") {{
                rotate = true;
                rotateSpeed = 1.3f;
                mirror = false;
                x = 0;
                y = 0;
                recoil = 3;
                shootY = 5;
                shoot = new ShootAlternate(17 * 2 / 4f);
                reload = 60;
                shoot.shots = 2;
                shootSound = Sounds.shootLaser;
                bullet = new LaserBoltBulletType() {{
                    speed = 8;
                    lifetime = 20f;
                    damage = 20;
                    smokeEffect = AquaFx.shootSmoke2;
                    shootEffect = AquaFx.shootHori;
                    hitEffect = despawnEffect = AquaFx.hitBulletColor2;
                    frontColor = Pal.techBlue;
                    backColor = Pal.techBlue;
                    width = 2;
                    height = 12;
                }};
            }});
        }};
        rampart = new AquaLegUnitType("rampart") {{
            speed = 0.6f;
            hitSize = 8;
            range = 110;
            health = 300;
            targetAir = true;
            rotateSpeed = 1.1f;
            shadowElevation = 0.3f;
            outlines = true;
            drawCell = false;
            legMoveSpace = 2.5f;
            allDatabaseTabs = true;
            outlineColor = AquaPal.tantDarkestTone;
            legSequence.addAll(new AquaLegConfig(-4, -7, -10, 10){{segments = 1;}}
                    ,new AquaLegConfig(4, -7, -0, 10){{segments = 1;}});
            damageState = new UnitDamageState(){{
                firstEffect  = AquaFx.smokePuff2;
                firstColor = Color.gray;
                secondColor = Pal.lighterOrange;
                firstChance = 0.08f;
                secondChance = 0.04f;
                firstPower = 2f;
                secondPower = 3f;
                radiusScale = 0.6f;
            }};
            weapons.addAll(new Weapon("aquarion-rampart-weapon") {{
                rotate = false;
                mirror = false;
                x = 5;
                y = 0;
                recoil = 2;
                shootSound = AquaSounds.shootRampart;
                shootY = 4;
                shootSoundVolume = 0.5f;
                reload = 20;
                parts.addAll(new RegionPart("-side") {{
                    x = -7f;
                    moveX = 3;
                    progress = PartProgress.warmup.curve(Interp.pow2Out);
                    moves.addAll(new PartMove(PartProgress.recoil.curve(Interp.pow2In), 0, -3, 0));
                }});
                bullet = new BasicBulletType(8, 20, "aquarion-bolt") {{
                    shrinkY = 0;
                    lifetime = 30;
                    shrinkX = 0.2f;
                    hitSize = 2;
                    shootEffect = Fx.shootBig;
                    smokeEffect = Fx.shootSmallColor;
                    despawnEffect = hitEffect = AquaFx.hitBulletColor1;
                    frontColor = AquaPal.fireLight1;
                    backColor = lightColor = trailColor = AquaPal.fireLight2;
                    width = height = 10;
                    trailLength = 8;
                }};
            }});
        }};
        pugnate = new AquaUnitType("pugnate") {{
            constructor = LegsUnit::create;
            speed = 1.4f;
            hitSize = 8;
            range = 130;
            health = 420;
            stepShake = 0;
            targetAir = true;
            rotateSpeed = 1.2f;
            shadowElevation = 0.2f;
            outlines = true;
            drawCell = false;
            allDatabaseTabs = true;
            outlineColor = AquaPal.tantDarkestTone;
            legCount = 4;
            legLength = 12f;
            lockLegBase = true;
            legContinuousMove = true;
            legExtension = -1f;
            legBaseOffset = 3f;
            legMaxLength = 1f;
            legMinLength = 0.7f;
            legLengthScl = 0.95f;
            legForwardScl = 0.75f;
            legMoveSpace = 1.2f;
            damageState = new UnitDamageState(){{
                firstEffect  = AquaFx.smokePuff2;
                firstColor = Color.gray;
                secondColor = Pal.lighterOrange;
                firstChance = 0.08f;
                secondChance = 0.04f;
                firstPower = 2f;
                secondPower = 3f;
                radiusScale = 0.6f;
            }};
            weapons.addAll(new Weapon("aquarion-pugnate-weapon") {{
                rotate = true;
                rotateSpeed = 0.9f;
                mirror = false;
                x = 3;
                recoil = 2;
                shootSound = Sounds.shootArtillerySmall;
                shootY = 4;
                reload = 160;
                range = 90;
                bullet = new BasicBulletType(8f, 200, "aquarion-flechette") {{
                    shrinkY = 0;
                    shrinkX = 0.2f;
                    hitSize = 4;
                    lifetime = 10;
                    pierceCap = 2;
                    shootEffect = Fx.shootBig;
                    smokeEffect = Fx.shootSmallColor;
                    frontColor = AquaPal.fireLight1;
                    backColor = trailColor = lightColor = AquaPal.fireLight2;
                    width = height = 15;
                    trailLength = 14;
                }};
            }});

        }};
        crest = new AquaUnitType("crest") {{
            flying = true;
            lowAltitude = true;
            constructor = UnitEntity::create;
            speed = 2f;
            hitSize = 8;
            range = 110;
            health = 125;
            allDatabaseTabs = true;
            armor = 0;
            engineSize = 0;
            setEnginesMirror(
                    new UnitEngine(25 / 4f, 25 / 4f, 2.3f, 45f),
                    new UnitEngine(25 / 4f, -25 / 4f, 2.3f, 315f)
            );
            targetAir = true;
            rotateSpeed = 5f;
            shadowElevation = 0.2f;
            outlines = true;
            drawCell = false;
            outlineColor = AquaPal.tantDarkestTone;
            damageState = new UnitDamageState(){{
                firstEffect  = AquaFx.smokePuff2;
                firstColor = Color.gray;
                secondColor = Pal.lighterOrange;
                firstChance = 0.08f;
                secondChance = 0.04f;
                firstPower = 2f;
                secondPower = 3f;
                radiusScale = 0.6f;
            }};
            weapons.addAll(new Weapon("aquarion-crest-weapon") {{
                rotate = true;
                rotateSpeed = 0.9f;
                mirror = false;
                x = 0;
                y = -1;
                recoil = 2;
                shootSound = Sounds.shootDuo;
                shootY = 3;
                reload = 5;
                inaccuracy = 5;
                bullet = new BasicBulletType(7, 5, "aquarion-bolt") {{
                    shrinkY = 0;
                    lifetime = 15;
                    shrinkX = 0.2f;
                    hitSize = 2;
                    shootEffect = Fx.shootBig;
                    smokeEffect = Fx.shootSmallColor;
                    frontColor = AquaPal.fireLight1;
                    backColor = trailColor = lightColor = AquaPal.fireLight2;
                    width = height = 7;
                    trailLength = 8;
                }};
            }});
        }};
        byteUnit = new AquaUnitType("byte") {{
            flying = true;
            lowAltitude = true;
            constructor = UnitEntity::create;
            speed = 2f;
            hitSize = 8;
            range = 110;
            health = 100;
            armor = 3;
            engineSize = 3.5f;
            allDatabaseTabs = true;
            defaultCommand = UnitCommand.repairCommand;
            engineOffset = 3;
            isEnemy = false;
            canAttack = false;
            rotateSpeed = 5f;
            shadowElevation = 0.4f;
            outlines = true;
            drawCell = false;
            outlineColor = AquaPal.tantDarkestTone;
            damageState = new UnitDamageState(){{
                firstEffect  = AquaFx.smokePuff2;
                firstColor = Color.gray;
                secondColor = Pal.lighterOrange;
                firstChance = 0.08f;
                secondChance = 0.04f;
                firstPower = 2f;
                secondPower = 3f;
                radiusScale = 0.6f;
            }};
            weapons.add(new RepairBeamWeapon() {{
                widthSinMag = 0.12f;
                reload = 20f;
                x = 0f;
                y = 2f;
                rotate = false;
                shootY = 0f;
                beamWidth = 0.6f;
                repairSpeed = 3.1f;
                fractionRepairSpeed = 0.035f;
                aimDst = 0f;
                shootCone = 15f;
                mirror = false;

                targetUnits = false;
                targetBuildings = true;
                autoTarget = false;
                controllable = true;
                laserColor = Pal.heal;
                healColor = Pal.heal;

                bullet = new BulletType() {{
                    maxRange = 75f;
                }};
            }});
            range = 60;
        }};
        reave = new AquaUnitType("reave") {{
            constructor = LegsUnit::create;
            speed = 0.45f;
            hitSize = 16;
            range = 160;
            health = 580;
            stepShake = 0.1f;
            armor = 5;
            targetAir = true;
            rotateSpeed = 1.4f;
            shadowElevation = 0.25f;
            outlines = true;
            drawCell = false;
            outlineColor = AquaPal.tantDarkestTone;

            legCount = 4;
            baseLegStraightness = 0.25f;
            legStraightness = 0.1f;
            allDatabaseTabs = true;
            legLength = 18f;
            lockLegBase = true;
            legContinuousMove = true;
            legExtension = -.5f;
            legBaseOffset = 6f;
            legMaxLength = 1.05f;
            legMinLength = 0.8f;
            legLengthScl = 0.95f;
            legForwardScl = 0.8f;
            legPairOffset = 2;

            legMoveSpace = 0.9f;

            weapons.addAll(new Weapon("aquarion-reave-weapon") {{
                rotate = true;
                rotateSpeed = 0.9f;
                mirror = false;
                x = -4;
                y = -3;
                recoil = 2;
                shootSound = Sounds.shootDiffuse;
                shootY = 4;
                reload = 90;
                bullet = new BasicBulletType(8f, 65, "aquarion-bolt") {{
                    shrinkY = 0;
                    shrinkX = 0.2f;
                    hitSize = 4;
                    lifetime = 15;
                    pierceCap = 3;
                    shootEffect = Fx.shootBig;
                    smokeEffect = Fx.shootSmallColor;
                    frontColor = AquaPal.fireLight1;
                    backColor = trailColor = lightColor = AquaPal.fireLight2;
                    width = height = 15;
                    trailLength = 14;
                }};
            }}, new Weapon("aquarion-reave-side-weapon") {{
                rotate = true;
                rotateSpeed = 1.1f;
                mirror = false;
                x = 6f;
                y = 6f;
                shootSound = Sounds.shootBreach;
                shootY = 4;
                reload = 90;
                inaccuracy = 7;
                bullet = new BasicBulletType(3f, 20, "aquarion-flechette") {{
                    shrinkY = 0.1f;
                    shrinkX = 0.4f;
                    knockback = 5;
                    hitSize = 4;
                    lifetime = 20;
                    shootEffect = Fx.shootSmallColor;
                    smokeEffect = Fx.shootSmallColor;
                    frontColor = AquaPal.fireLight1;
                    backColor = trailColor = lightColor = AquaPal.fireLight2;
                    width = height = 8;
                    trailLength = 7;
                }};
            }});
        }};
        soar = new AquaUnitType("soar") {{
            parts.add(new RegionPart("-glow") {{
                color = Color.red;
                blending = Blending.additive;
                layer = -1f;
                outline = false;
            }});
            flying = true;
            lowAltitude = true;
            constructor = UnitEntity::create;
            speed = 1.8f;
            omniMovement = false;
            circleTarget = true;
            hitSize = 16;
            allDatabaseTabs = true;
            range = 40;
            health = 550;
            armor = 8;
            engineOffset = 6;
            engineSize = 4;
            setEnginesMirror(
                    new UnitEngine(25 / 4f, -25 / 4f, 2.3f, -315f)
            );
            targetAir = true;
            rotateSpeed = 5f;
            shadowElevation = 1.5f;
            outlines = true;
            autoDropBombs = true;
            faceTarget = false;
            targetAir = false;
            accel = 0.08f;
            drag = 0.016f;
            drawCell = false;
            lowAltitude = false;
            outlineColor = AquaPal.tantDarkestTone;
            weapons.add(new Weapon() {{
                minShootVelocity = 0.75f;
                x = 3f;
                shootY = 0f;
                shootCone = 180f;
                lowAltitude = false;
                ejectEffect = Fx.casing2;
                inaccuracy = 15f;
                ignoreRotation = true;
                shoot.shots = 5;
                shoot.shotDelay = 10;
                shootSound = Sounds.shootHorizon;
                reload = 200;
                bullet = new BombBulletType(60f, 40f) {{
                    lifetime = 60;
                    shrinkX = 0.5f;
                    shrinkY = 0.5f;
                    width = 10f;
                    height = 10f;
                    despawnEffect = Fx.blastExplosion;
                    hitEffect = Fx.blastExplosion;
                    shootEffect = Fx.none;
                    smokeEffect = Fx.none;
                    frontColor = AquaPal.fireLight1;
                    backColor = lightColor = hitColor = AquaPal.fireLight2;
                    status = AquaStatuses.concussed;
                    statusDuration = 3 * 60f;
                    collidesAir = false;
                }};
            }});
        }};
        raze = new AquaUnitType("raze") {{
            constructor = LegsUnit::create;
            speed = 0.35f;
            hitSize = 16;
            range = 70;
            health = 850;
            stepShake = 0.2f;
            armor = 25;
            targetAir = true;
            rotateSpeed = 1.2f;
            shadowElevation = 0.2f;
            outlines = true;
            drawCell = false;
            allDatabaseTabs = true;
            outlineColor = AquaPal.tantDarkestTone;
            legCount = 6;
            baseLegStraightness = 0.6f;
            legStraightness = 0.5f;
            legLength = 18f;
            lockLegBase = true;
            legContinuousMove = true;
            legExtension = -.5f;
            legBaseOffset = 6f;
            legMaxLength = 1.2f;
            legMinLength = 0.4f;
            legLengthScl = 0.95f;
            legForwardScl = 0.9f;
            legPairOffset = 2;
            legGroupSize = 3;

            legMoveSpace = 0.9f;
            weapons.addAll(new Weapon("aquarion-raze-weapon") {{
                mirror = false;
                x = 0;
                y = 0;
                recoil = 2;
                rotate = false;
                shootSound = Sounds.shootFlame;
                reload = 5;
                shootX = -7;
                shootY = 7;
                shootCone = 15;
                inaccuracy = 15;
                bullet = new BulletType(4.2f, 15f) {{
                    hitSize = 7f;
                    lifetime = 14f;
                    pierce = true;
                    pierceBuilding = true;
                    pierceCap = 2;
                    statusDuration = 60f * 4;
                    status = StatusEffects.burning;
                    shootEffect = Fx.shootSmallFlame;
                    hitEffect = Fx.hitFlameSmall;
                    keepVelocity = false;
                    hittable = false;
                }};
            }});
        }};
        shatter = new AquaUnitType("shatter") {{
            constructor = MechUnit::create;
            speed = 0.25f;
            hitSize = 16;
            range = 90;
            health = 300;
            armor = 3;
            targetAir = true;
            rotateSpeed = 1.1f;
            shadowElevation = 0.4f;
            outlines = true;
            drawCell = false;
            allDatabaseTabs = true;
            outlineColor = AquaPal.tantDarkestTone;
            weapons.addAll(new Weapon("aquarion-shatter-weapon") {{
                rotateSpeed = 0.3f;
                mirror = false;
                x = 0;
                y = 0;
                recoil = 3;
                shootStatus = StatusEffects.slow;
                shootStatusDuration = 180;
                shootSound = Sounds.shootDiffuse;
                shootY = 4;
                reload = 120;
                bullet = new BasicBulletType(4, 300, "aquarion-flechette") {{
                    shrinkY = 0;
                    this.recoil = 10;
                    shrinkX = 0.2f;
                    knockback = 4;
                    lifetime = 50;
                    hitSize = 4;
                    shootEffect = Fx.shootBig;
                    smokeEffect = Fx.shootSmallColor;
                    frontColor = AquaPal.fireLight1;
                    backColor = trailColor = lightColor = AquaPal.fireLight2;
                    width = height = 16;
                    trailLength = 12;
                }};
            }});
        }};
        rally = new AquaLegUnitType("rally"){{
            hitSize = 4*8;
            speed = 0.6f;
            health = 1700;
            armor = 5;
            omniMovement = false;
            drawCell = false;
            stepShake = 0.1f;
            legMoveSpace = 1.4f;
            legContinuousMove = true;
            envDisabled = Env.space;
            lockLegBase = true;
            legMinLength = 0.25f;
            groundLayer = Layer.legUnit+1;
            outlineColor = AquaPal.tantDarkestTone;
            legSequence.addAll(
                    new AquaLegConfig(4, 4, -22.5f, 11){{suffix = "-front";legExtension = 5;}},
                    new AquaLegConfig(-6, 6, 22.5f, 11){{suffix = "-front";legExtension = 5;}},
                    new AquaLegConfig(-10, -5, 110, 8){{legExtension = 5;}},
                    new AquaLegConfig(10, -5, -110, 8){{legExtension = 5;}}
            );
        }};
//        retaliate = new newTankUnitType("retaliate") {{
//            constructor = TankUnit::create;
//            speed = 0.45f;
//            armor = 20;
//            health = 2250;
//            omniMovement = true;
//            targetAir = false;
//            shadowElevation = 0.1f;
//            hitSize = 8 * 6 / 2f;
//            outlines = true;
//            drawCell = false;
//            outlineColor = AquaPal.tantDarkestTone;
//            //NOTE Do not yoink code for vanilla tread rects.
//            treadRects = new Rect[]{
//                    new Rect(-192, -192, 192, 192),
//                    new Rect(-192, -192, 192, 192),
//            };
//            weapons.addAll(new Weapon("aquarion-retaliate-weapon") {{
//                rotate = true;
//                rotateSpeed = 0.9f;
//                mirror = false;
//                x = -2;
//                y = -1;
//                recoil = 4;
//                shootY = 8;
//                shootSound = Sounds.largeCannon;
//                reload = 150;
//                bullet = new ArtilleryBulletType(9f, 150, "aquarion-bolt") {{
//                    shrinkY = 0.4f;
//                    shrinkX = 0.3f;
//                    lifetime = 30;
//                    splashDamage = 120;
//                    splashDamageRadius = 50f;
//                    collidesAir = false;
//                    trailRotation = true;
//                    trailEffect = AquaFx.pentagonShootSmoke;
//                    shootEffect = AquaFx.shootLong;
//                    smokeEffect = AquaFx.GyreShootSmoke;
//                    frontColor = AquaPal.fireLight1;
//                    backColor = trailColor = lightColor = AquaPal.fireLight2;
//                    width = height = 15;
//                    trailLength = 5;
//                    despawnShake = 2;
//                    despawnSound = Sounds.largeExplosion;
//                }};
//            }});
//        }};
        castellan = new newTankUnitType("castellan") {{
            constructor = TankUnit::create;
            speed = 0.3f;
            armor = 12;
            health = 250;
            omniMovement = false;
            envDisabled = Env.space;
            targetAir = false;
            shadowElevation = 0.05f;
            hitSize = 16;
            outlines = true;
            drawCell = false;
            treadFrames = 4;
            outlineColor = AquaPal.tantDarkestTone;
            //NOTE Do not yoink code for vanilla tread rects.
            treadRects = new Rect[]{
                    new Rect(-96f / 2f, -96 / 2f, 96, 96),
                    new Rect(-96 / 2f, -96 / 2f, 96, 96)
            };
            weapons.addAll(new Weapon("aquarion-castellan-weapon") {{
                rotate = true;
                rotateSpeed = 0.9f;
                mirror = false;
                x = -2;
                y = -1;
                recoil = 2;
                shootSound = Sounds.shootLocus;
                shootY = 5;
                reload = 90;
                shoot = new ShootBarrel() {{
                    barrels = new float[]{
                            -3, 0f, 0,
                            0, 0, 0,
                            3, 0f, 0
                    };
                    shots = 3;
                    shotDelay = 2f;
                }};
                bullet = new ArtilleryBulletType(1f, 0, "aquarion-bolt") {{
                    shrinkY = 0.4f;
                    shrinkX = 0.3f;
                    lifetime = 140;
                    splashDamage = 40;
                    splashDamageRadius = 45f;
                    collidesAir = false;
                    trailRotation = true;
                    trailEffect = AquaFx.pentagonShootSmoke;
                    shootEffect = AquaFx.shootLong;
                    smokeEffect = AquaFx.GyreShootSmoke;
                    frontColor = AquaPal.fireLight1;
                    backColor = trailColor = lightColor = AquaPal.fireLight2;
                    width = height = 15;
                    trailLength = 2;
                }};
            }});
        }};
        index = new AquaUnitType("index") {{
            flying = true;
            flyingLayer = Layer.flyingUnitLow;
            speed = 2f;
            hitSize = 12;
            fallSpeed = 0.01f;
            health = 150;
            armor = 0;
            buildRange = 128;
            buildSpeed = 0.1f;
            wobble = true;
            outlines = true;
            drawCell = false;
            outlineColor = AquaPal.tantDarkestTone;
            constructor = UnitEntity::create;
            engineOffset = 8;
            engineSize = 2f;
            omniMovement = false;
            damageState = new UnitDamageState(){{
                firstEffect  = AquaFx.smokePuff2;
                firstColor = Color.gray;
                secondColor = Pal.lighterOrange;
                firstChance = 0.08f;
                secondChance = 0.04f;
                firstPower = 2f;
                secondPower = 3f;
                radiusScale = 0.6f;
            }};
            /*setEnginesMirror(
                    new UnitEngine(5, -6, 2f, -45f)
            );*/
        }};
        apothecary = new UnitType("apothecary") {{
            flying = true;
            flyingLayer = Layer.flyingUnitLow;
            speed = 0.8f;
            hitSize = 24f;
            fallSpeed = 0.04f;
            health = 550;
            armor = 6;
            wobble = true;
            outlines = true;
            outlineColor = AquaPal.tantDarkestTone;
            constructor = UnitEntity::create;
            drawCell = false;
            abilities.add(new RepairFieldAbility(){{
                amount = 15f;
                reload = 30f;
                range = 50f;
                sameTypeHealMult = 0.1f;
            }});
            setEnginesMirror(
                    new UnitEngine(8.5f, -11, 2f, -90f)
            );
        }};
        isop = new UnitType("isop") {{
            squareShape = true;
            omniMovement = false;
            rotateMoveFirst = true;
            rotateSpeed = 1.5f;
            envDisabled = Env.none;
            speed = 0.65f;
            crushDamage = 0.002f;
            constructor = TankUnit::create;
            treadRects = new Rect[]{
                    new Rect(-15.5f, -25f, 30, 52)
            };
            hitSize = 14;
            treadPullOffset = 3;
            health = 320;
            armor = 2;
            weapons.add(new Weapon("aquarion-small-missiles") {{
                rotate = true;
                x = 4;
                y = -0.5f;
                reload = 90;
                mirror = true;
                shootSound = Sounds.shootMissile;
                shoot.shots = 2;
                inaccuracy = 5f;
                shake = 0.5f;
                bullet = new MissileBulletType(2.5f, 30) {{
                    width = 8f;
                    height = 8;
                    trailLength = 5;
                    sprite = "missile";
                    shrinkY = 0.2f;
                    drag = -0.002f;
                    homingRange = 80f;
                    keepVelocity = false;
                    lifetime = 65f;
                    trailColor = Color.valueOf("974861");
                    backColor = Color.valueOf("974861");
                    frontColor = Color.valueOf("ff81a8");
                    hitEffect = Fx.blastExplosion;
                    despawnEffect = Fx.blastExplosion;
                    weaveScale = 4f;
                    weaveMag = 1.5f;
                    velocityRnd = 0.3f;
                }};
            }});
        }};
        empusa = new UnitType("empusa") {{
            squareShape = true;
            omniMovement = false;
            rotateMoveFirst = true;
            rotateSpeed = 1.5f;
            envDisabled = Env.none;
            speed = 0.75f;
            crushDamage = 0.002f;
            constructor = TankUnit::create;
            treadRects = new Rect[]{
                    new Rect(-36f, -17f, 17, 49),
                    new Rect(-18f, -43f, 35, 84)

            };
            hitSize = 14;
            treadPullOffset = 3;
            health = 500;
            armor = 4;
            weapons.add(new Weapon("aquarion-missile-weapon") {{
                rotate = true;
                x = 0;
                y = -3;
                reload = 70;
                mirror = false;
                shootSound = Sounds.shootMissile;
                shoot.shots = 3;
                shoot.shotDelay = 3;
                inaccuracy = 5f;
                shake = 0.5f;
                bullet = new MissileBulletType(2.5f, 15) {{
                    width = 10f;
                    height = 10f;
                    trailLength = 7;
                    sprite = "missile-large";
                    shrinkY = 0.2f;
                    drag = -0.002f;
                    homingRange = 80f;
                    keepVelocity = false;
                    splashDamage = 20;
                    splashDamageRadius = 20;
                    lifetime = 65f;
                    trailColor = Color.valueOf("974861");
                    backColor = Color.valueOf("974861");
                    frontColor = Color.valueOf("ff81a8");
                    hitEffect = Fx.blastExplosion;
                    despawnEffect = Fx.blastExplosion;
                    weaveScale = 4f;
                    weaveMag = 1.5f;
                    velocityRnd = 0.3f;
                }};
            }});

        }};
        oratoria = new UnitType("oratoria") {{
            squareShape = true;
            omniMovement = false;
            rotateMoveFirst = true;
            rotateSpeed = 1.2f;
            envDisabled = Env.none;
            speed = 0.45f;
            crushDamage = 0.004f;
            constructor = TankUnit::create;
            treadRects = new Rect[]{
                    new Rect(-40f, -44.5f, 15, 96)
            };
            hitSize = 18;
            treadPullOffset = 2;
            health = 1200;
            armor = 7;

            weapons.add(new Weapon("aquarion-small-missiles") {{
                rotate = true;
                x = 12;
                y = -2;
                reload = 45;
                shootSound = Sounds.shootMissile;
                shoot.shots = 2;
                inaccuracy = 5f;
                shake = 1;
                bullet = new MissileBulletType(3, 8) {{
                    width = 8f;
                    height = 8f;
                    shrinkY = 0.2f;
                    drag = -0.003f;
                    homingRange = 60f;
                    keepVelocity = false;
                    splashDamage = 15;
                    splashDamageRadius = 12;
                    lifetime = 40f;
                    trailColor = Color.valueOf("974861");
                    backColor = Color.valueOf("974861");
                    frontColor = Color.valueOf("ff81a8");
                    hitEffect = Fx.blastExplosion;
                    despawnEffect = Fx.blastExplosion;
                    weaveScale = 3f;
                    weaveMag = 1.5f;
                    velocityRnd = 0.2f;
                }};
            }});
            weapons.addAll(new Weapon("aquarion-large-missiles") {{
                rotate = true;
                x = 0;
                y = -1;
                shadowElevation = 0.1f;
                shadow = 8f;
                rotateSpeed = 1.1f;
                reload = 100;
                mirror = false;
                shootSound = Sounds.shootBreach;
                shoot.shots = 6;
                shoot.shotDelay = 1;
                inaccuracy = 5f;
                shake = 0.25f;
                xRand = 5;
                bullet = new MissileBulletType(4f, 15) {{
                    width = 10f;
                    height = 10f;

                    trailLength = 7;
                    shrinkY = 0.2f;
                    drag = -0.003f;
                    homingRange = 60f;
                    keepVelocity = false;
                    splashDamage = 25;
                    splashDamageRadius = 25;
                    lifetime = 60f;
                    trailColor = Color.valueOf("974861");
                    backColor = Color.valueOf("974861");
                    frontColor = Color.valueOf("ff81a8");
                    hitEffect = Fx.blastExplosion;
                    despawnEffect = Fx.blastExplosion;
                    weaveScale = 2f;
                    weaveMag = 1f;
                    velocityRnd = 0.4f;
                }};
            }});
        }};
        rhombodera = new UnitType("rhombodera") {{
            squareShape = true;
            omniMovement = false;
            rotateMoveFirst = true;
            rotateSpeed = 1f;
            envDisabled = Env.none;
            speed = 0.35f;
            crushDamage = 0.006f;
            constructor = TankUnit::create;
            treadRects = new Rect[]{
                    new Rect(-41f, -62f, 25, 132),
                    new Rect(-74f, 30f, 15, 21)
            };
            hitSize = 22;
            treadPullOffset = 3;
            health = 7800;
            armor = 8;

            weapons.add(new Weapon("aquarion-small-missiles") {{
                rotate = true;
                x = 11;
                y = -8;
                reload = 45;
                shootSound = Sounds.shootMissile;
                shoot.shots = 2;
                inaccuracy = 5f;
                shake = 1;
                bullet = new MissileBulletType(3, 8) {{
                    width = 8f;
                    height = 8f;
                    shrinkY = 0.2f;
                    drag = -0.003f;
                    homingRange = 60f;
                    keepVelocity = false;
                    splashDamage = 15;
                    splashDamageRadius = 12;
                    lifetime = 40f;
                    trailColor = Color.valueOf("974861");
                    backColor = Color.valueOf("974861");
                    frontColor = Color.valueOf("ff81a8");
                    hitEffect = Fx.blastExplosion;
                    despawnEffect = Fx.blastExplosion;
                    weaveScale = 3f;
                    weaveMag = 1.5f;
                    velocityRnd = 0.2f;
                }};
            }});
            weapons.add(new Weapon("aquarion-small-missiles") {{
                rotate = true;
                x = 11;
                y = 9;
                reload = 45;
                shootSound = Sounds.shootMissile;
                shoot.shots = 2;
                inaccuracy = 5f;
                shake = 1;
                bullet = new MissileBulletType(3, 8) {{
                    width = 8f;
                    height = 8f;
                    shrinkY = 0.2f;
                    drag = -0.003f;
                    homingRange = 60f;
                    keepVelocity = false;
                    splashDamage = 15;
                    splashDamageRadius = 12;
                    lifetime = 40f;
                    trailColor = Color.valueOf("974861");
                    backColor = Color.valueOf("974861");
                    frontColor = Color.valueOf("ff81a8");
                    hitEffect = Fx.blastExplosion;
                    despawnEffect = Fx.blastExplosion;
                    weaveScale = 3f;
                    weaveMag = 1.5f;
                    velocityRnd = 0.2f;
                }};
            }});
            weapons.addAll(new Weapon("aquarion-huge-missiles") {{
                rotate = true;
                x = 0;
                y = -3;
                shadowElevation = 0.1f;
                shadow = 8f;
                rotateSpeed = 1.1f;
                reload = 10;
                mirror = false;
                shootSound = Sounds.shootBreach;
                shoot.shots = 2;
                shoot.shotDelay = 1;
                inaccuracy = 5f;
                shake = 0.25f;
                xRand = 7;
                bullet = new MissileBulletType(4f, 20) {{
                    width = 9f;
                    height = 9f;

                    trailLength = 9;
                    shrinkY = 0.2f;
                    drag = -0.003f;
                    homingRange = 60f;
                    keepVelocity = false;
                    splashDamage = 30;
                    splashDamageRadius = 30;
                    lifetime = 75f;
                    trailColor = Color.valueOf("974861");
                    backColor = Color.valueOf("974861");
                    frontColor = Color.valueOf("ff81a8");
                    hitEffect = Fx.blastExplosion;
                    despawnEffect = Fx.blastExplosion;
                    weaveScale = 4f;
                    weaveMag = 1f;
                    velocityRnd = 0.3f;
                }};
            }});
        }};
        parasphendale = new UnitType("parasphendale") {{
            squareShape = true;
            omniMovement = false;
            rotateMoveFirst = true;
            rotateSpeed = 0.8f;
            envDisabled = Env.none;
            speed = 0.25f;
            crushDamage = 0.01f;
            constructor = TankUnit::create;
            treadRects = new Rect[]{
                    new Rect(-82f, -101.5f, 39, 41),
                    new Rect(-115f, -13.5f, 55, 54),
                    new Rect(-60f, 74.5f, 28, 40),
                    new Rect(-81f, -60.5f, 20, 151)
            };
            treadFrames = 151;
            hitSize = 28;
            treadPullOffset = 1;
            health = 10500;
            armor = 12;
            weapons.addAll(new Weapon("aquarion-massive-missiles") {{
                rotate = true;
                x = 0;
                y = -12;
                shadowElevation = 0.2f;
                shadow = 16f;
                rotateSpeed = 0.8f;
                reload = 120;
                mirror = false;
                shootSound = Sounds.shootMissileLarge;
                shake = 2f;
                parts.add(new RegionPart("-missile") {{
                    progress = PartProgress.reload.curve(Interp.pow2In);

                    colorTo = new Color(1f, 1f, 1f, 0f);
                    color = Color.white;
                    mixColorTo = Pal.accent;
                    mixColor = new Color(1f, 1f, 1f, 0f);

                    moves.add(new PartMove(PartProgress.warmup.inv(), 0f, 4f, 0f));
                }});
                bullet = new MissileBulletType(3, 8) {
                    {
                        smokeEffect = Fx.shootSmokeTitan;
                        spawnUnit = new MissileUnitType("parasphendale-missile") {{
                            speed = 6f;
                            maxRange = 15f;
                            health = 350;
                            engineLayer = Layer.effect;
                            homingDelay = 10f;
                            lowAltitude = true;
                            loopSound = Sounds.loopMissileTrail;
                            engineSize = 3f;
                            loopSoundVolume = 0.1f;
                            weapons.add(new Weapon() {{
                                shootCone = 360f;
                                mirror = false;
                                reload = 1f;
                                shootOnDeath = true;
                                shootSound = Sounds.explosionMissile;
                                bullet = new ExplosionBulletType(650, 95f) {{
                                    collidesAir = true;
                                    shootEffect = new ExplosionEffect() {{
                                        lifetime = 120f;
                                        waveStroke = 9f;
                                        waveLife = 30f;
                                        waveColor = Color.white;
                                        sparkColor = smokeColor = Color.valueOf("ff81a8");
                                        waveRad = 80f;
                                        smokeSize = 8f;
                                        smokes = 12;
                                        smokeSizeBase = 4f;
                                        sparks = 20;
                                        sparkRad = 80f;
                                        sparkLen = 9f;
                                        sparkStroke = 4f;
                                    }};
                                }};
                            }});
                        }};
                    }
                };
            }});
        }};
        frost = new UnitType("frost") {{
            hitSize = 10;
            constructor = ElevationMoveUnit::create;
            useEngineElevation = false;
            faceTarget = false;

            shadowElevation = 0.1f;
            hovering = true;
            canDrown = false;
            speed = 2f;
            rotateSpeed = 6;
            engineSize = 2.5f;
            health = 120;
            armor = 0;
            engineOffset = 6;
            abilities.add(new MoveEffectAbility(0f, -7f, Pal.sapBulletBack, Fx.missileTrailShort, 4f) {{
                teamColor = true;
            }});
            for (float f : new float[]{-3f, 3f}) {
                parts.add(new HoverPart() {{
                    x = 4f;
                    y = f;
                    mirror = true;
                    radius = 5f;
                    phase = 90f;
                    stroke = 2f;
                    sides = 5;
                    layerOffset = -0.001f;
                    color = Color.valueOf("d1efff");
                }});
            }
            immunities.add(StatusEffects.freezing);
            weapons.add(new Weapon("aquarion-frost-weapon") {{
                mirror = false;
                x = 0;
                y = -1;
                rotate = true;
                reload = 5;
                shootSound = Sounds.shootFlame;
                recoil = 1f;
                ejectEffect = Fx.none;
                bullet = new BulletType(5f, 12f) {{
                    ammoMultiplier = 3f;
                    hitSize = 7f;
                    pierce = true;
                    pierceBuilding = true;
                    pierceCap = 2;
                    lifetime = 13;
                    statusDuration = 60f * 4;
                    shootEffect = AquaFx.shootSmallCryo;
                    hitEffect = AquaFx.hitCryoSmall;
                    despawnEffect = Fx.none;
                    status = StatusEffects.freezing;
                    keepVelocity = false;
                    hittable = false;
                }};
            }});
        }};
        rime = new UnitType("rime") {{
            hitSize = 15;
            faceTarget = false;

            constructor = ElevationMoveUnit::create;
            useEngineElevation = false;
            shadowElevation = 0.1f;
            hovering = true;
            canDrown = false;
            speed = 1.8f;
            engineSize = 3.5f;
            rotateSpeed = 3.5f;
            health = 280;
            armor = 1;
            engineOffset = 8;
            abilities.add(new MoveEffectAbility(0f, -7f, Pal.sapBulletBack, Fx.missileTrailShort, 4f) {{
                teamColor = true;
            }});
            for (float f : new float[]{-6f, 6f}) {
                parts.add(new HoverPart() {{
                    x = 5f;
                    y = f;
                    mirror = true;
                    radius = 6f;
                    phase = 90f;
                    stroke = 2f;
                    sides = 6;
                    layerOffset = -0.001f;
                    color = Color.valueOf("d1efff");
                }}, new HoverPart() {{
                    x = 5.5f;
                    y = 2;
                    mirror = true;
                    radius = 6f;
                    phase = 90f;
                    stroke = 2f;
                    sides = 6;
                    layerOffset = -0.001f;
                    color = Color.valueOf("d1efff");
                }});
            }
            immunities.add(StatusEffects.freezing);
            weapons.add(new Weapon("aquarion-rime-weapon") {{
                mirror = true;
                flipSprite = true;
                x = 4;
                y = -4;
                lifetime = 30;
                rotate = true;
                reload = 25;
                shootSound = Sounds.shootLaser;
                recoil = 1.5f;
                ejectEffect = Fx.none;
                bullet = new BasicBulletType(2f, 35) {{
                    ammoMultiplier = 3f;
                    hitSize = 7f;
                    lifetime = 45;
                    pierce = true;
                    width = height = 6;
                    pierceBuilding = true;
                    pierceCap = 2;
                    statusDuration = 60f * 4;
                    shootEffect = Fx.shootSmall;
                    hitEffect = AquaFx.hitCryoSmall;
                    despawnEffect = Fx.none;
                    splashDamage = 15;
                    splashDamageRadius = 10;
                    trailLength = 6;
                    frontColor = hitColor = Pal.techBlue;
                    backColor = trailColor = lightColor = Liquids.cryofluid.color;
                    status = StatusEffects.freezing;
                    despawnEffect = new ExplosionEffect() {{
                        waveColor = Color.blue;
                        smokeColor = sparkColor = Pal.techBlue;
                    }};
                    keepVelocity = false;
                    hittable = false;
                }};
            }});
        }};
        verglas = new UnitType("verglas") {{
            hitSize = 18;
            faceTarget = false;

            constructor = ElevationMoveUnit::create;
            useEngineElevation = false;
            shadowElevation = 0.1f;
            hovering = true;
            rotateSpeed = 2.5f;
            canDrown = false;
            speed = 1.2f;
            setEnginesMirror(
                    new UnitEngine() {{
                        x = 9f;
                        y = -14f;
                        engineSize = 4.5f;
                        rotation = 22.5f;
                    }}
            );
            engineSize = 0f;
            health = 1400;
            armor = 5;
            rotateSpeed = 0.9f;
            engineOffset = 8;
            for (float f : new float[]{-9f, 9f}) {
                parts.add(new HoverPart() {{
                    x = 8.5f;
                    y = f;
                    mirror = true;
                    radius = 8f;
                    phase = 120f;
                    stroke = 2.5f;
                    sides = 8;
                    layerOffset = -0.001f;
                    color = Color.valueOf("d1efff");
                }});
            }
            immunities.add(StatusEffects.freezing);
            weapons.add(new Weapon("aquarion-verglas-weapon") {{
                mirror = false;
                x = 0;
                y = -6;
                lifetime = 30;
                rotate = true;
                reload = 100;
                shootSound = Sounds.shootAvert;
                recoil = 2f;
                ejectEffect = Fx.none;
                bullet = new BasicBulletType(4f, 45) {{
                    ammoMultiplier = 3f;
                    hitSize = 7f;
                    lifetime = 70;
                    pierce = true;
                    width = height = 12;
                    pierceBuilding = true;
                    pierceCap = 2;
                    sprite = "circle-bullet";

                    statusDuration = 60f * 6;
                    shootEffect = Fx.shootBig2;
                    despawnEffect = Fx.none;
                    splashDamage = 40;
                    splashDamageRadius = 35;
                    trailLength = 12;
                    bulletInterval = 5;
                    hitEffect = despawnEffect = new Effect(45f * 1.2f, 250f, e -> {
                        color(Liquids.cryofluid.color, 0.55f);

                        randLenVectors(e.id, 12, 25f, (x, y) -> {
                            Fill.circle(e.x + x, e.y + y, 4f * Mathf.clamp(e.fin() / 0.1f) * Mathf.clamp(e.fout() / 0.1f));
                        });
                    });
                    trailInterval = 5;
                    trailEffect = new Effect(45f * 1.2f, 250f, e -> {
                        color(Liquids.cryofluid.color, 0.55f);
                        randLenVectors(e.id, 12, 25f, (x, y) -> {
                            Fill.circle(e.x + x, e.y + y, 4f * Mathf.clamp(e.fin() / 0.1f) * Mathf.clamp(e.fout() / 0.1f));
                        });
                    });
                    intervalBullet = new EmptyBulletType() {{
                        fragBullets = 3;
                        fragBullet = new EmptyBulletType() {{
                            lifetime = 35f;
                            bulletInterval = 10f;
                            loopSound = Sounds.loopSpray;
                            loopSoundVolume = 0.02f;
                            hitEffect = despawnEffect = Fx.none;
                            intervalBullet = new EmptyBulletType() {{
                                splashDamage = 5f;
                                collidesGround = true;
                                collidesAir = true;
                                collides = false;
                                hitEffect = Fx.none;
                                pierce = true;
                                despawnEffect = Fx.none;
                                instantDisappear = true;
                                splashDamageRadius = 20f;
                                statusDuration = 60 * 5f;
                                status = StatusEffects.freezing;
                                buildingDamageMultiplier = 0.2f;
                            }};
                        }};
                    }};
                    frontColor = hitColor = Color.white;
                    backColor = trailColor = lightColor = Pal.techBlue;
                    status = StatusEffects.freezing;
                    keepVelocity = false;
                }};
            }});
        }};
        glaciate = new UnitType("glaciate") {{
            hitSize = 22;
            constructor = ElevationMoveUnit::create;
            useEngineElevation = false;
            shadowElevation = 0.15f;
            hovering = true;
            canDrown = false;
            speed = 1.6f;
            drag = 0.4f;
            accel = 0.45f;
            rotateSpeed = 0.85f;
            setEnginesMirror(
                    new UnitEngine() {{
                        x = 13f;
                        y = -14f;
                        engineSize = 4.5f;
                        rotation = 22.5f;
                    }}
            );
            engineSize = 0f;
            health = 9500;
            armor = 12;
            faceTarget = false;

            engineOffset = 8;
            for (float f : new float[]{-13f, 11f}) {
                parts.add(new HoverPart() {{
                    x = 13.5f;
                    y = f;
                    mirror = true;
                    radius = 8f;
                    phase = 120f;
                    stroke = 2.5f;
                    sides = 8;
                    layerOffset = -0.001f;
                    color = Color.valueOf("d1efff");
                }});
            }
            immunities.add(StatusEffects.freezing);
            weapons.add(new Weapon("aquarion-glaciate-weapon") {{
                mirror = false;
                x = 0;
                y = -8;
                rotate = true;
                reload = 8.5f;
                rotateSpeed = 1.5f;
                shootSound = Sounds.shootFlame;
                recoil = 1f;
                ejectEffect = Fx.none;
                bullet = new BulletType(8f, 55) {{
                    ammoMultiplier = 3f;
                    hitSize = 9f;
                    lifetime = 12;
                    pierce = true;
                    pierceBuilding = true;
                    pierceCap = 3;
                    statusDuration = 60f * 8;
                    shootEffect = AquaFx.shootBigCryo;
                    despawnEffect = Fx.none;
                    hitEffect = AquaFx.hitCryoSmall;
                    splashDamage = 40;
                    splashDamageRadius = 35;
                    bulletInterval = 5;
                    status = StatusEffects.freezing;
                    keepVelocity = false;
                }};
            }});
        }};
        permafrost = new UnitType("permafrost") {{
            hitSize = 28;
            constructor = ElevationMoveUnit::create;
            useEngineElevation = false;
            shadowElevation = 0.2f;
            faceTarget = false;
            rotateSpeed = 0.8f;
            hovering = true;
            canDrown = false;
            speed = 0.7f;
            drag = 0.3f;
            accel = 0.35f;
            setEnginesMirror(
                    new UnitEngine() {{
                        x = 15f;
                        y = -18f;
                        engineSize = 4.5f;
                        rotation = 22.5f;
                    }}
            );
            engineSize = 0f;
            health = 22000;
            deathExplosionEffect = AquaFx.PermafrostExplosion;
            armor = 18;
            engineOffset = 8;
            for (float f : new float[]{-15f, 14f}) {
                parts.add(new HoverPart() {{
                    x = 15.5f;
                    y = f;
                    mirror = true;
                    radius = 12f;
                    phase = 120f;
                    stroke = 2.5f;
                    sides = 8;
                    layerOffset = -0.001f;
                    color = Color.valueOf("d1efff");
                }}, new HoverPart() {{
                    x = 16.5f;
                    y = 7;
                    mirror = true;
                    radius = 12f;
                    phase = 120f;
                    stroke = 2.5f;
                    sides = 8;
                    layerOffset = -0.001f;
                    color = Color.valueOf("d1efff");
                }});
            }
            immunities.add(StatusEffects.freezing);
            weapons.add(new Weapon("aquarion-permafrost-weapon") {{
                mirror = false;
                x = 0;
                y = -12;
                rotate = true;
                continuous = true;
                alwaysContinuous = true;

                rotateSpeed = 0.9f;
                shootSound = Sounds.shootFlame;
                recoil = 1f;
                ejectEffect = Fx.none;
                bullet = new ContinuousFlameBulletType() {{
                    lightStroke = 35;
                    divisions = 45;
                    width = 4.5f;
                    drawFlare = false;
                    length = 170;
                    pierce = true;
                    pierceBuilding = true;
                    pierceCap = 3;
                    damageInterval = 5;
                    colors = new Color[]{Color.valueOf("465ab850"), Color.valueOf("66a6d290"), Color.valueOf("98d5ff"), Color.valueOf("d1efff")};
                }};
            }}, new Weapon() {{
                controllable = false;
                shootOnDeath = true;
                reload = 0;
                shootCone = 360;
                bullet = new ExplosionBulletType() {{
                    killShooter = true;
                    splashDamagePierce = true;
                    splashDamage = 12000;
                    splashDamageRadius = 80 * 4;
                    fragBullets = 20;
                    fragOffsetMax = 300;
                    fragOffsetMin = 30;
                    fragBullet = new EmptyBulletType() {{
                        instantDisappear = true;
                        hitEffect = despawnEffect = Fx.none;
                        fragBullets = 8;
                        fragOffsetMax = 35;
                        fragOffsetMin = 0;
                        fragBullet = new EmptyBulletType() {{
                            hitEffect = despawnEffect = new Effect(240f * 1.4f, 250f, e -> {
                                color(Liquids.cryofluid.color, 0.55f);
                                randLenVectors(e.id, 19, 40f, (x, y) -> {
                                    Fill.circle(e.x + x, e.y + y, 8.5f * Mathf.clamp(e.fin() / 0.1f) * Mathf.clamp(e.fout() / 0.1f));
                                });
                                fragBullet = new EmptyBulletType() {{
                                    lifetime = 240f;
                                    bulletInterval = 10f;
                                    loopSound = Sounds.loopSpray;
                                    loopSoundVolume = 0.02f;
                                    hitEffect = despawnEffect = Fx.none;
                                    intervalBullet = new EmptyBulletType() {{
                                        splashDamage = 80f;
                                        collidesGround = true;
                                        collidesAir = true;
                                        collides = false;
                                        hitEffect = Fx.none;
                                        pierce = true;
                                        despawnEffect = Fx.none;
                                        instantDisappear = true;
                                        splashDamageRadius = 45f;
                                        statusDuration = 60 * 10f;
                                        status = StatusEffects.freezing;
                                        buildingDamageMultiplier = 0.3f;
                                    }};
                                }};
                            });


                        }};
                    }};
                }};
            }});
        }};
        cog = new UnitType("cog") {{
            health = 110;
            armor = 2;
            lowAltitude = true;
            flying = true;
            constructor = UnitEntity::create;
            speed = 2.2f;
            rotateSpeed = 3f;
            accel = 0.08f;
            drag = 0.04f;
            buildSpeed = 0.25f;
            targetFlags = new BlockFlag[]{BlockFlag.turret, null};
            hitSize = 9;
            engineOffset = 5f;
            abilities.add(new LightningFieldAbility(35f, 110f, 110f) {{
                statusDuration = 60f * 6f;
                status = AquaStatuses.ionized;
                color = AquaStatuses.ionized.color;
                sectors = 0;
                effectRadius = 0.5f;
                maxTargets = 3;
            }});
            canAttack = true;
            weapons.add(new Weapon() {{
                x = 0;
                y = 0;
                rotate = false;
                mirror = false;
                reload = 90;
                velocityRnd = 0.1f;
                inaccuracy = 1f;
                bullet = new FlakBulletType() {{
                    lifetime = 35f;
                    sprite = "missile";
                    collidesGround = collidesAir = true;
                    explodeRange = 40f;
                    width = height = 3.5f;
                    frontColor = Color.white;
                    lightColor = backColor = trailColor = hitColor = Pal.accent;
                    hitEffect = new ExplosionEffect() {{
                        smokeColor = Pal.accentBack;
                        waveColor = Color.white;
                        sparkColor = Pal.accent;
                        smokes = 8;
                    }};
                    splashDamageRadius = 30;
                    splashDamage = 10;
                    fragBullets = 10;
                    homingPower = 0.05f;
                    weaveScale = 8f;
                    weaveMag = 1f;
                    fragBullet = new ArtilleryBulletType(2.3f, 5) {{
                        lifetime = 15;
                        frontColor = Pal.accent;
                        backColor = lightColor = hitColor = Pal.accentBack;
                        width = 7;
                        homingPower = 0.2f;
                    }};
                }};
            }});
        }};
        tenon = new UnitType("tenon") {{
            health = 360;
            armor = 3;
            lowAltitude = true;
            flying = true;
            constructor = UnitEntity::create;
            speed = 2.3f;
            rotateSpeed = 2.2f;
            accel = 0.08f;
            drag = 0.016f;
            buildSpeed = 0.4f;
            targetFlags = new BlockFlag[]{BlockFlag.turret, null};
            hitSize = 12;
            engineOffset = 7f;
            abilities.add(new LightningFieldAbility(50f, 90f, 135f) {{
                statusDuration = 60f * 8f;
                status = AquaStatuses.ionized;
                color = AquaStatuses.ionized.color;
                effectRadius = 1f;
                sectors = 3;
                maxTargets = 4;
            }});
            weapons.add(new Weapon() {{
                x = 0;
                y = 0;
                rotate = false;
                mirror = false;
                reload = 60;
                velocityRnd = 0.1f;
                inaccuracy = 1f;
                bullet = new FlakBulletType() {{
                    lifetime = 35f;
                    sprite = "missile-large";
                    collidesGround = collidesAir = true;
                    explodeRange = 40f;
                    width = height = 4.5f;
                    frontColor = Color.white;
                    lightColor = backColor = trailColor = hitColor = Pal.accent;
                    hitEffect = new ExplosionEffect() {{
                        smokeColor = Pal.accentBack;
                        waveColor = Color.white;
                        sparkColor = Pal.accent;
                        smokes = 8;
                    }};
                    splashDamageRadius = 30;
                    splashDamage = 10;
                    fragBullets = 10;
                    homingPower = 0.05f;
                    weaveScale = 8f;
                    weaveMag = 1f;
                    fragBullet = new ArtilleryBulletType(2.3f, 5) {{
                        lifetime = 15;
                        frontColor = Pal.accent;
                        backColor = lightColor = hitColor = Pal.accentBack;
                        width = 7;
                        homingPower = 0.2f;
                    }};
                }};
            }});
        }};
        assembly = new UnitType("assembly") {{
            health = 850;
            armor = 5;
            lowAltitude = true;
            flying = true;
            constructor = UnitEntity::create;
            speed = 1.8f;
            rotateSpeed = 1.9f;
            accel = 0.04f;
            drag = 0.08f;
            buildSpeed = 1.2f;
            targetFlags = new BlockFlag[]{BlockFlag.turret, null};
            hitSize = 16;
            engineOffset = 8f;
            abilities.add(new LightningFieldAbility(50f, 140f, 180f) {{
                statusDuration = 60f * 12f;
                status = AquaStatuses.ionized;
                color = AquaStatuses.ionized.color;
                effectRadius = 1f;
                sectors = 5;
                maxTargets = 6;
            }});
            weapons.add(new Weapon() {{
                x = 0;
                y = 0;
                rotate = false;
                mirror = false;
                reload = 10;
                velocityRnd = 0.1f;
                inaccuracy = 5f;
                bullet = new BombBulletType() {{
                    lifetime = 10f;
                    sprite = "missile-large";
                    collidesGround = true;
                    width = height = 4.5f;
                    frontColor = Color.white;
                    lightColor = backColor = trailColor = hitColor = Pal.accent;
                    hitEffect = new ExplosionEffect() {{
                        smokeColor = Pal.accentBack;
                        waveColor = Color.white;
                        sparkColor = Pal.accent;
                        smokeRad = 14;
                        waveRad = 17;
                        smokes = 12;
                    }};
                    splashDamageRadius = 8 * 6f;
                    splashDamage = 45;
                }};
            }});
        }};
        fabricantDrone = new UnitType("fabricant-drone") {{
            constructor = TimedKillUnit::create;
            useUnitCap = false;
            flying = true;
            allowedInPayloads = false;
            speed = 2.7f;
            rotateSpeed = 2.5f;
            lifetime = 1200;
            controller = u -> new DroneAI();
            lowAltitude = true;
            playerControllable = false;
            trailLength = 7;
            targetPriority = -1;
            circleTarget = true;
            health = 400;
            armor = 2;
            weapons.add(new Weapon() {{
                x = 0;
                y = 0;
                rotate = false;
                shootCone = 45;
                reload = 90;
                shootSound = Sounds.shockBullet;
                bullet = new LightningBulletType() {{
                    lightning = 1;
                    lightningDamage = 10;
                    lightningCone = 30;
                    lightningLength = 14;
                    lightningColor = Pal.accent;
                }};
            }});
        }};
        fabricant = new UnitType("fabricant") {
            {
                health = 3400;
                lowAltitude = false;
                flying = true;
                constructor = UnitEntity::create;
                speed = 1.3f;
                rotateSpeed = 1f;
                accel = 0.04f;
                drag = 0.08f;
                buildSpeed = 3f;
                engineOffset = 10.5f;
                engineSize = 5.5f;
                targetFlags = new BlockFlag[]{BlockFlag.generator, null};
                hitSize = 20;
                range = 650;
                engineOffset = 8f;
                circleTarget = true;
                weapons.add(new Weapon() {
                    {
                        x = 0;
                        y = 0;
                        shoot.shots = 3;
                        alwaysShooting = true;
                        rotate = false;
                        mirror = false;
                        reload = 270;
                        velocityRnd = 0.1f;
                        inaccuracy = 5f;
                        bullet = new DroneSpawnerBulletType() {{
                            spawnUnit = fabricantDrone;
                            rangeOverride = 650;
                        }};
                    }
                }, new Weapon(){{
                    minShootVelocity = 1f;
                    x = 3f;
                    shootY = 0f;
                    reload = 12f;
                    shootCone = 180f;
                    ejectEffect = Fx.none;
                    inaccuracy = 15f;
                    ignoreRotation = true;
                    shootSound = Sounds.shootHorizon;
                    soundPitchMax = 1.2f;
                    bullet = new BombBulletType(40f, 35f){{
                        width = 10f;
                        height = 14f;
                        hitEffect = Fx.flakExplosion;
                        shootEffect = Fx.none;
                        smokeEffect = Fx.none;
                        frontColor = Pal.accent;
                        backColor = Pal.accentBack;
                        trailLength = 3;
                        status = StatusEffects.blasted;
                        statusDuration = 60f;
                        damage = splashDamage * 0.5f;
                    }};
                }});
            }
        };
        endure = new DefunctUnitType("endure") {{
            aiController = GroundDefunctAI::new;
            controller = u -> new GroundDefunctAI();
            singleTarget = true;
            legCount = 4;
            legLength = 9;
            legMaxLength = 1.2f;
            legMinLength = 0.7f;
            hitSize = 16;
            speed = 0.9f;
            health = 900;
            spawnLines = new String[]{"@endureSpawn1", "@endureSpawn2", "@endureSpawn3", "@endureSpawn4", "@endureSpawn5"};
            hurtLines = new String[]{"@endureHurt1", "@endureHurt2", "@endureHurt3", "@endureHurt4", "@endureHurt5", "@endureHurt6", "@endureHurt7"};
            deathLines = new String[]{"@endureDeath1", "@endureDeath2", "@endureDeath3", "@endureDeath4", "@endureDeath5", "@endureDeath6", "@endureDeath7", "@endureDeath8", "@endureDeath8", "@endureDeath9", "@endureDeath10"};
            victorLines = new String[]{"@endureWin1", "@endureWin2", "@endureWin3", "@endureWin4", "@endureWin5", "@endureWin6", "@endureWin7", "@endureWin8", "@endureWin9", "@endureWin10", "@endureWin11", "@endureWin12"};
            outlineColor = Color.valueOf("2d2e37");
            drawCell = false;
            stepShake = 0.001f;
            lockLegBase = true;
            armor = 12;
            weapons.add(new Weapon("aquarion-endure-weapon") {{
                rotate = false;
                mirror = true;
                reload = 90;
                x = 15 / 4f;
                shootSound = Sounds.shoot;
                top = false;
                recoil = 4;
                legMoveSpace = 1.1f;
                recoilTime = 20;
                alternate = false;
                y = 0.25f;
                shootY = 32 / 4f;
                bullet = new FlakBulletType(3, 40) {{
                    lifetime = 40;
                    explodeRange = 8 * 5;
                    fragBullets = 5;
                    collidesGround = true;
                    fragRandomSpread = 0;
                    fragSpread = 5;
                    width = 6;
                    height = 9;
                    backColor = trailColor = lightColor = hitColor = Pal.berylShot;
                    frontColor = Color.white;
                    homingDelay = 10;
                    homingPower = 0.005f;
                    homingRange = 40;
                    trailLength = 12;
                    fragBullet = new BasicBulletType(4, 25) {{
                        backColor = trailColor = lightColor = hitColor = Pal.berylShot;
                        frontColor = Color.white;
                        width = 4;
                        height = 7;
                        trailLength = 6;
                        lifetime = 20;
                    }};
                }};
            }});
        }};
        maintainer = new DefunctUnitType("maintainer"){{
            aiController = DeconstructAI::new;
            controller = u -> new DeconstructAI();
            hitSize = 6;
            health = 400;
            speed = 1.6f;
            isEnemy = false;
            buildRange = 100;
            buildSpeed = 2f;
            engineOffset = 2;
            engineSize = 2;
            flying = true;
            lowAltitude = false;
            specialSector = "aquarion-resurgence";
            specialLines = new String[]{"@maintainer-resurgence"};
            spawnLines = new String[]{"@maintainerSpawn1", "@maintainerSpawn2", "@maintainerSpawn3", "@maintainerSpawn4", "@maintainerSpawn5"};
            nearLines = new String[]{"@maintainerPlayer1","@maintainerPlayer2","@maintainerPlayer3","@maintainerPlayer4","@maintainerPlayer5","@maintainerPlayer6","@maintainerPlayer7","@maintainerPlayer8","@maintainerPlayer9","@maintainerPlayer10"};
            idleLines = new String[]{"@maintainerIdle1", "@maintainerIdle2", "@maintainerIdle3", "@maintainerIdle4", "@maintainerIdle5","@maintainerIdle6","@maintainerIdle7","@maintainerIdle8","@maintainerIdle9","@maintainerIdle10"};
            hurtLines = new String[]{"@maintainerHurt1", "@maintainerHurt2", "@maintainerHurt3", "@maintainerHurt4", "@maintainerHurt5"};
            deathLines = new String[]{"@maintainerDeath1", "@maintainerDeath2", "@maintainerDeath3", "@maintainerDeath4", "@maintainerDeath5"};
            victorLines = new String[]{"@maintainerWin1", "@maintainerWin2", "@maintainerWin3", "@maintainerWin4", "@maintainerWin5"};
            outlineColor = Color.valueOf("2d2e37");
            drawCell = false;
        }};
        vilify = new DefunctUnitType("vilify") {{
            hitSize = 8;
            speed = 2.2f;
            health = 700;
            useUnitCap = false;
            targetGround = true;
            targetAir = false;
            aiController = FlyingDefunctAI::new;
            controller = u -> new FlyingDefunctAI();
            flying = true;
            accel = 0.06f;
            drag = 0.04f;
            flying = true;
            lowAltitude = false;
            engineOffset = 5f;
            engineSize = 4;
            circleTarget = true;
            spawnLines = new String[]{"@vilifySpawn1", "@vilifySpawn2", "@vilifySpawn3", "@vilifySpawn4", "@vilifySpawn5"};
            hurtLines = new String[]{"@vilifyHurt1", "@vilifyHurt2", "@vilifyHurt3", "@vilifyHurt4", "@vilifyHurt5"};
            deathLines = new String[]{"@vilifyDeath1", "@vilifyDeath2", "@vilifyDeath3", "@vilifyDeath4", "@vilifyDeath5"};
            victorLines = new String[]{"@vilifyWin1", "@vilifyWin2", "@vilifyWin3", "@vilifyWin4", "@vilifyWin5"};
            outlineColor = Color.valueOf("2d2e37");
            drawCell = false;
            armor = 9;
            weapons.add(new Weapon() {{
                rotate = false;
                mirror = true;
                reload = 15;
                x = 8 / 4f;
                shootSound = Sounds.shoot;
                top = false;
                legMoveSpace = 1.1f;
                recoilTime = 20;
                alternate = false;
                y = 0.25f;
                shootY = 16 / 4f;
                bullet = new BombBulletType(40f, 40) {{
                    lifetime = 25;
                    collidesGround = true;
                    collidesAir = true;
                    width = 6;
                    height = 9;
                    shrinkX = 1;
                    shrinkY = 1;
                    backColor = trailColor = lightColor = hitColor = Pal.berylShot;
                    frontColor = Color.white;
                    trailLength = 12;
                }};
            }});
        }};
        infantry = new UnitType("gerb-infantry") {{
            legCount = 4;
            legLength = 9;
            speed = 1.1f;
            rotateSpeed = 4f;
            health = 300;
            outlineColor = Color.valueOf("1b241e");
            armor = 2;
            legMinLength = 0.9f;
            legMaxLength = 1.1f;
            legExtension = 1;
            legGroupSize = 2;
            legPairOffset = 1;
            legMoveSpace = 1.1f;
            drawCell = false;
            aiController = GerbBrainAI::new;
            weapons.add(new Weapon("aquarion-gerb-autogun") {{
                rotate = false;
                x = 4;
                mirror = true;
                reload = 30;
                shootSound = Sounds.shoot;
                bullet = new BasicBulletType(4, 18) {{
                    lifetime = 60;
                    frontColor = Color.white;
                    backColor = trailColor = Pal.gray;
                    trailLength = 5;

                }};
            }});
        }};
        engineer = new UnitType("engineer") {
            {
                legCount = 4;
                legLength = 9;
                legMinLength = 0.9f;
                legMaxLength = 1.1f;
                legContinuousMove = true;
                legExtension = 1;
                legGroupSize = 2;
                legPairOffset = 1;
                legMoveSpace = 1.1f;
                speed = 1.0f;
                rotateSpeed = 4f;
                health = 600;
                armor = 2;
                outlineColor = Color.valueOf("1b241e");
                drawCell = false;
                itemCapacity = 50;
                buildSpeed = 0.2f;
                buildRange = 120;
                aiController = GerbEngineerAI::new;
            }
        };
        concussor = new UnitType("gerb-concussor") {{
            legCount = 6;
            legLength = 11;
            speed = 0.85f;
            rotateSpeed = 2.5f;
            outlineColor = Color.valueOf("1b241e");
            health = 550;
            armor = 3;
            legMinLength = 0.9f;
            legMaxLength = 1.2f;
            legExtension = 1;
            legGroupSize = 2;
            legPairOffset = 1;
            baseLegStraightness = 0.1f;
            legMoveSpace = 1.25f;
            drawCell = false;
            aiController = GerbBrainAI::new;
            weapons.add(new Weapon("aquarion-gerb-concussion-rifle") {{
                rotate = true;
                x = 0;
                y = -5;
                mirror = false;
                reload = 90;
                rotationLimit = 45;
                rotateSpeed = 1.1f;
                shootStatus = StatusEffects.slow;
                shootStatusDuration = 45;
                shootSound = Sounds.shootAvert;
                bullet = new BasicBulletType(4, 35) {{
                    lifetime = 60;
                    shootEffect = Fx.shootBigColor;
                    smokeEffect = Fx.shootBigSmoke;
                    frontColor = Color.white;
                    backColor = trailColor = Pal.gray;
                    homingPower = 0.01f;
                    splashDamage = 25;
                    splashDamageRadius = 24;
                    trailLength = 14;
                    trailWidth = 2;
                    width = 8;
                    height = 14;
                }};
            }});
        }};
        breaker = new UnitType("gerb-breaker") {{
            legCount = 6;
            legLength = 12;
            speed = 0.75f;
            rotateSpeed = 2.2f;
            outlineColor = Color.valueOf("1b241e");
            health = 550;
            armor = 6;
            legMinLength = 0.9f;
            legMaxLength = 1.2f;
            legExtension = 1;
            legGroupSize = 3;
            legPairOffset = 1;
            baseLegStraightness = 0.1f;
            legMoveSpace = 1.25f;
            drawCell = false;
            aiController = GerbBrainAI::new;
            weapons.add(new Weapon("aquarion-gerb-medium-autogun") {{
                rotate = true;
                x = 2;
                y = -3;
                mirror = true;
                reload = 15;
                rotationLimit = 60;
                rotateSpeed = 1.4f;
                shootStatus = StatusEffects.slow;
                shootStatusDuration = 45;
                shootSound = Sounds.shootAvert;
                bullet = new BasicBulletType(4, 30) {{
                    lifetime = 60;
                    shootEffect = Fx.shootBigColor;
                    smokeEffect = Fx.shootBigSmoke;
                    frontColor = Color.white;
                    backColor = trailColor = Pal.gray;
                    trailLength = 14;
                    trailWidth = 1;
                    width = 8;
                    height = 14;
                }};
            }});
        }};
        suppressor = new UnitType("suppressor") {{
            legCount = 6;
            legLength = 16;
            speed = 0.75f;
            rotateSpeed = 2.2f;
            outlineColor = Color.valueOf("1b241e");
            health = 1200;
            armor = 8;
            legBaseOffset = 4;
            legMinLength = 0.9f;
            legMaxLength = 1.2f;
            legExtension = 1;
            legGroupSize = 3;
            legPairOffset = 1;
            baseLegStraightness = 0.1f;
            legMoveSpace = 1.25f;
            drawCell = false;
            aiController = GerbBrainAI::new;
            weapons.add(new Weapon("aquarion-gerb-large-autogun") {{
                            rotate = true;
                            x = 6.5f;
                            y = 1.5f;
                            mirror = true;
                            targetSwitchInterval = 25f;
                            reload = 25;
                            rotationLimit = 60;
                            rotateSpeed = 1.4f;
                            shootStatus = StatusEffects.slow;
                            shootStatusDuration = 45;
                            shootSound = Sounds.shootAvert;
                            bullet = new BasicBulletType(3.5f, 45) {{
                                lifetime = 60;
                                shootEffect = Fx.shootBigColor;
                                smokeEffect = Fx.shootBigSmoke;
                                frontColor = Color.white;
                                backColor = trailColor = Pal.gray;
                                trailLength = 14;
                                trailWidth = 1;
                                width = 8;
                                height = 14;
                            }};
                        }},
                    new Weapon("aquarion-gerb-concussion-rifle") {{
                        rotate = true;
                        x = 5f;
                        y = -6;
                        mirror = true;
                        reload = 90;
                        rotationLimit = 45;
                        targetSwitchInterval = 45f;
                        rotateSpeed = 1.1f;
                        shootStatus = StatusEffects.slow;
                        shootStatusDuration = 45;
                        shootSound = Sounds.shootAvert;
                        bullet = new BasicBulletType(4, 35) {{
                            lifetime = 60;
                            shootEffect = Fx.shootBigColor;
                            smokeEffect = Fx.shootBigSmoke;
                            frontColor = Color.white;
                            backColor = trailColor = Pal.gray;
                            homingPower = 0.01f;
                            splashDamage = 25;
                            splashDamageRadius = 24;
                            trailLength = 14;
                            trailWidth = 2;
                            width = 8;
                            height = 14;
                        }};
                    }}, new Weapon("aquarion-gerb-light-autocannon") {{
                        rotate = true;
                        x = 0;
                        y = -8;
                        mirror = false;
                        reload = 35;
                        recoil = 3;
                        recoilTime = 30;
                        rotationLimit = 110;
                        rotateSpeed = 1.1f;
                        shootStatus = StatusEffects.slow;
                        shootStatusDuration = 50;
                        shootSound = Sounds.shootTank;
                        bullet = new BasicBulletType(8, 55) {{
                            lifetime = 20;
                            shootEffect = Fx.shootBigColor;
                            smokeEffect = Fx.shootBigSmoke;
                            frontColor = Color.white;
                            backColor = trailColor = Pal.gray;
                            homingPower = 0.01f;
                            splashDamage = 25;
                            splashDamageRadius = 24;
                            trailLength = 14;
                            trailWidth = 2;
                            width = 8;
                            pierceCap = 2;
                            pierceBuilding = true;
                            hitEffect = Fx.hitBulletBig;
                            height = 14;
                        }};
                    }});
        }};
        lightTruck = new TankUnitType("gerb-light-truck") {{
            constructor = TankUnit::create;
            speed = 0.55f;
            rotateSpeed = 1.1f;
            outlineColor = Color.valueOf("1b241e");
            health = 700;
            armor = 5f;
            drawCell = false;
            deathExplosionEffect = new SeqEffect(AquaFx.ltruckDeath);
            //https://twcash.github.io/Tread-Slicer/
            treadRects = new Rect[]{
                    new Rect(14f, -30f, 18, 18),
                    new Rect(14f, 18f, 18, 17)
            };
            weapons.add(new Weapon("aquarion-gerb-light-autocannon") {{
                rotate = true;
                x = 0;
                y = 0;
                mirror = false;
                reload = 35;
                recoil = 3;
                recoilTime = 30;
                rotationLimit = 110;
                rotateSpeed = 1.1f;
                shootStatus = StatusEffects.slow;
                shootStatusDuration = 50;
                shootSound = Sounds.shootTank;
                bullet = new BasicBulletType(8, 55) {{
                    lifetime = 20;
                    shootEffect = Fx.shootBigColor;
                    smokeEffect = Fx.shootBigSmoke;
                    frontColor = Color.white;
                    backColor = trailColor = Pal.gray;
                    homingPower = 0.01f;
                    splashDamage = 25;
                    splashDamageRadius = 24;
                    trailLength = 14;
                    trailWidth = 2;
                    width = 8;
                    pierceCap = 2;
                    pierceBuilding = true;
                    hitEffect = Fx.hitBulletBig;
                    height = 14;
                }};
            }});
        }};
        mediumTruck = new TankUnitType("medium-truck") {{
            constructor = TankUnit::create;
            speed = 0.45f;
            rotateSpeed = 0.9f;
            outlineColor = Color.valueOf("1b241e");
            crushFragile = true;
            crushDamage = 1f;
            hitSize = 12;
            health = 1200;
            armor = 8f;
            drawCell = false;
            deathExplosionEffect = new SeqEffect(AquaFx.mtruckDeath);
            //https://twcash.github.io/Tread-Slicer/
            treadRects = new Rect[]{
                    new Rect(26f, -59.5f, 22, 36),
                    new Rect(24f, 31.5f, 24, 23)
            };
            weapons.add(new Weapon("aquarion-medium-truck-turret") {{
                rotate = true;
                x = 0;
                y = 0;
                mirror = false;
                reload = 20;
                shoot = new ShootAlternate(64 / 4f);
                shootY = 84f / 2f / 4f;
                recoil = 1;
                inaccuracy = 4;
                recoilTime = 30;
                recoils = 2;
                rotateSpeed = 0.8f;
                shadow = 4;
                shootSound = Sounds.shootTank;
                parts.addAll(new RegionPart("-barrel") {{
                    under = true;
                    recoilIndex = 0;
                    moveY = -4;
                    heatProgress = PartProgress.recoil;
                    progress = PartProgress.recoil.curve(Interp.pow2In);
                }}, new RegionPart("-barrel2") {{
                    under = true;
                    recoilIndex = 1;
                    moveY = -4;
                    heatProgress = PartProgress.recoil;
                    progress = PartProgress.recoil.curve(Interp.pow2In);
                }});
                bullet = new BasicBulletType(8, 70) {{
                    lifetime = 20;
                    shootEffect = Fx.shootBigColor;
                    smokeEffect = Fx.shootBigSmoke;
                    frontColor = Color.white;
                    backColor = trailColor = Pal.gray;
                    homingPower = 0.01f;
                    splashDamage = 30;
                    splashDamageRadius = 24;
                    trailLength = 14;
                    trailWidth = 2;
                    width = 8;
                    hitEffect = Fx.hitBulletBig;
                    height = 14;
                }};
            }});
        }};
        healCraft = new AquaUnitType("heal-craft") {{
            constructor = UnitEntity::create;
            flying = true;
            lowAltitude = true;
            health = 450;
            armor = 2;
            aiController = FlyingFollowAI::new;
            strafePenalty = 0.8f;
            omniMovement = true;
            canHeal = true;
            engineSize = 0;
            drawCell = false;
            outlineColor = Color.valueOf("1b241e");
            rotateSpeed = 1.3f;
            accel = 0.08f;
            drag = 0.04f;
            hitSize = 10;
            circleTarget = true;
            parts.addAll(
                    new EnginePart() {{
                        progress = frontVelocity;
                        color = Color.valueOf("e84a3d");
                        radius = 4.5f;
                        y = -51 / 4f + 2;
                        moveY = -2f;
                        mirror = true;
                        rotation = 180;
                        x = 38 / 4f / 2f;
                    }}, new EnginePart() {{
                        progress = frontVelocity;
                        color = Color.valueOf("e84a3d");
                        radius = 4;
                        y = -51 / 4f + 1.75f;
                        moveY = -2f;
                        mirror = true;
                        rotation = 180;
                        x = 6 / 4f;
                    }}, new EnginePart() {{
                        progress = leftVelocity;
                        color = Color.valueOf("e84a3d");
                        radius = 4;
                        moveX = -2f;
                        rotation = 90;
                        mirror = false;
                        x = -44 / 4f + 2;
                    }}, new EnginePart() {{
                        progress = rightVelocity;
                        color = Color.valueOf("e84a3d");
                        radius = 4;
                        rotation = -90;
                        moveX = 2f;
                        mirror = false;
                        x = 44 / 4f - 2;
                    }});
            abilities.addAll(new RepairFieldAbility(10, 90, 120) {{
                activeEffect = AquaFx.healWave;
                healEffect = AquaFx.healSquares;
            }});
        }};
        martyr = new AquaUnitType("martyr") {{
            flying = true;
            crashDamageMultiplier = 5;
            accel = 0.04f;
            drag = 0.065f;
            lowAltitude = false;
            drawCell = false;
            speed = 2.5f;
            circleTarget = true;
            targetFlags = new BlockFlag[]{BlockFlag.turret, null};
            outlineColor = Color.valueOf("1b241e");
            abilities.add(new MoveEffectAbility(0, -10, AquaPal.smoke, Fx.missileTrailSmokeSmall, 5));
            parts.addAll(new EnginePart() {{
                y = -15f;
                radius = 6;
                mirror = false;
                rotation = 180;
                progress = frontVelocity;
            }}, new EnginePart() {{
                y = -14f;
                radius = 4;
                x = 5;
                rotation = 180;
                mirror = true;
                progress = frontVelocity;
            }});
            weapons.add(new Weapon() {{
                rotate = false;
                x = 4;
                y = 6;
                mirror = true;
                reload = 35;
                recoil = 3;
                recoilTime = 4;
                shootCone = 5;
                inaccuracy = 5;
                range = 250;
                shootCone = 14;
                shootSound = Sounds.shootTank;
                bullet = new BasicBulletType(8, 25) {{
                    lifetime = 44;
                    drag = 0.03f;
                    shootEffect = Fx.shootBigColor;
                    smokeEffect = Fx.shootBigSmoke;
                    frontColor = Color.white;
                    backColor = trailColor = Pal.gray;
                    homingPower = 0.01f;
                    splashDamage = 25;
                    splashDamageRadius = 24;
                    trailLength = 14;
                    trailWidth = 2;
                    width = 8;
                    pierceCap = 2;
                    pierceBuilding = true;
                    hitEffect = Fx.hitBulletBig;
                    height = 14;
                }};
            }});
        }};
        revenant = new AquaUnitType("revenant") {{
            hitSize = 24;
            lowAltitude = true;
            drawCell = false;
            flying = true;
            speed = 0.3f;
            outlineColor = Color.valueOf("1b241e");
            strafePenalty = 0.2f;
            accel = 0.08f;
            drag = 0.06f;
            rotateSpeed = 0.8f;
            constructor = UnitEntity::create;
            health = 2000;
            weapons.add(new Weapon("aquarion-revenant-weapon") {{
                rotate = false;
                x = 0;
                y = 0;
                shootY = 12;
                reload = 250;
                recoil = 0;
                cooldownTime = 150;
                bullet = new BasicBulletType(3, 800) {{
                    drag = -0.02f;
                    lifetime = 120;
                    trailLength = 12;
                    trailWidth = 3.5f;
                    width = 16;
                    height = 24;
                    frontColor = Color.white;
                    backColor = trailColor = lightColor = Pal.techBlue;
                }};
            }}, new Weapon("aquarion-gerb-autocannon") {
                {
                    rotate = true;
                    x = 11;
                    y = -2;
                    mirror = true;
                    reload = 60;
                    recoil = 3;
                    recoilTime = 30;
                    rotationLimit = 90;
                    rotateSpeed = 0.9f;
                    shootStatus = StatusEffects.slow;
                    shootStatusDuration = 50;
                    shootSound = Sounds.shootTank;
                    bullet = new BasicBulletType(8, 80) {{
                        lifetime = 20;
                        shootEffect = Fx.shootBigColor;
                        smokeEffect = Fx.shootBigSmoke;
                        frontColor = Color.white;
                        backColor = trailColor = Pal.gray;
                        homingPower = 0.01f;
                        splashDamage = 25;
                        splashDamageRadius = 24;
                        trailLength = 14;
                        trailWidth = 2;
                        width = 8;
                        pierceCap = 2;
                        pierceBuilding = true;
                        hitEffect = Fx.hitBulletBig;
                        height = 14;
                    }};
                }
            });
        }};
        triumph = new AquaUnitType("triumph") {{
            hitSize = 30;
            lowAltitude = true;
            drawCell = false;
            flying = true;
            speed = 0.6f;
            armor = 10;
            outlineColor = Color.valueOf("1b241e");
            strafePenalty = 0.2f;
            accel = 0.09f;
            drag = 0.06f;
            rotateSpeed = 0.8f;
            constructor = UnitEntity::create;
            health = 12000;
            rotateMoveFirst = true;
            weapons.addAll(new Weapon("aquarion-gerb-autocannon") {
                {
                    rotate = true;
                    x = 75 / 4f;
                    y = -75 / 4f;
                    mirror = true;
                    reload = 60;
                    recoil = 3;
                    recoilTime = 30;
                    rotationLimit = 90;
                    rotateSpeed = 0.9f;
                    shootStatus = StatusEffects.slow;
                    shootStatusDuration = 50;
                    shootSound = Sounds.shootTank;
                    bullet = new BasicBulletType(8, 80) {{
                        lifetime = 20;
                        shootEffect = Fx.shootBigColor;
                        smokeEffect = Fx.shootBigSmoke;
                        frontColor = Color.white;
                        backColor = trailColor = Pal.gray;
                        homingPower = 0.01f;
                        splashDamage = 25;
                        splashDamageRadius = 24;
                        trailLength = 14;
                        trailWidth = 2;
                        width = 8;
                        pierceCap = 2;
                        pierceBuilding = true;
                        hitEffect = Fx.hitBulletBig;
                        height = 14;
                    }};
                }
            }, new Weapon("aquarion-gerb-autocannon") {
                {
                    rotate = true;
                    x = 41 / 4f;
                    mirror = true;
                    reload = 60;
                    recoil = 3;
                    recoilTime = 30;
                    rotationLimit = 90;
                    rotateSpeed = 0.9f;
                    shootStatus = StatusEffects.slow;
                    shootStatusDuration = 50;
                    shootSound = Sounds.shootTank;
                    bullet = new BasicBulletType(8, 80) {{
                        lifetime = 20;
                        shootEffect = Fx.shootBigColor;
                        smokeEffect = Fx.shootBigSmoke;
                        frontColor = Color.white;
                        backColor = trailColor = Pal.gray;
                        homingPower = 0.01f;
                        splashDamage = 25;
                        splashDamageRadius = 24;
                        trailLength = 14;
                        trailWidth = 2;
                        width = 8;
                        pierceCap = 2;
                        pierceBuilding = true;
                        hitEffect = Fx.hitBulletBig;
                        height = 14;
                    }};
                }
            }, new Weapon("aquarion-gerb-medium-autocannon") {
                {
                    rotate = true;
                    x = 0;
                    y = -90 / 4f;
                    mirror = false;
                    reload = 60;
                    recoil = 3;
                    recoilTime = 30;
                    rotationLimit = 90;
                    rotateSpeed = 0.7f;
                    shootStatus = StatusEffects.slow;
                    shootStatusDuration = 90;
                    shootSound = Sounds.shootTank;
                    bullet = new BasicBulletType(6, 120) {{
                        lifetime = 30;
                        shootEffect = Fx.shootBigColor;
                        smokeEffect = Fx.shootBigSmoke;
                        frontColor = Color.white;
                        backColor = trailColor = Pal.gray;
                        homingPower = 0.01f;
                        splashDamage = 50;
                        splashDamageRadius = 32;
                        trailLength = 14;
                        trailWidth = 3;
                        width = 12;
                        pierceCap = 2;
                        pierceBuilding = true;
                        hitEffect = Fx.hitBulletBig;
                        height = 20;
                    }};
                }
            });
        }};
        vanguard = new AquaUnitType("vanguard") {{
            rotateSpeed = 3.2f;
            hitSize = 44;
            lowAltitude = true;
            drawCell = false;
            flying = true;
            rotateMoveFirst = true;
            engineColor = Pal.techBlue;
            engineOffset = (float) 413 / 2 / 4f;
            setEnginesMirror(new UnitEngine() {{
                x = 202f / 2f / 4f;
                y = -380f / 2f / 4f;
                radius = 4;
                rotation = -90;
            }}, new UnitEngine() {{
                x = 202f / 2f / 4f;
                y = -220f / 2f / 4f;
                radius = 4;
                rotation = 90;
            }});
            engineSize = 6;
            payloadCapacity = (2 * 2) * tilePayload;
            aiController = DropshipAI::new;
            //dropCrew = new UnitType[]{infantry, infantry, infantry, infantry,infantry, infantry, infantry, infantry,infantry, infantry, infantry, infantry, concussor, concussor, lightTruck, lightTruck, breaker};
            landDamage = 700;
            landRange = 40;
            speed = 0.33f;
            outlineColor = Color.valueOf("1b241e");
            strafePenalty = 0.2f;
            accel = 0.08f;
            drag = 0.06f;
            rotateSpeed = 0.8f;
            constructor = UnitEntity::create;
            health = 7000;
            weapons.addAll(
                    new Weapon("aquarion-gerb-autocannon") {
                        {
                            rotate = true;
                            x = 102 / 4f;
                            y = 20 / 4f;
                            mirror = true;
                            reload = 60;
                            recoil = 3;
                            recoilTime = 30;
                            rotateSpeed = 0.9f;
                            shootStatus = StatusEffects.slow;
                            shootStatusDuration = 50;
                            shootSound = Sounds.shootTank;
                            bullet = new BasicBulletType(8, 80) {{
                                lifetime = 20;
                                shootEffect = Fx.shootBigColor;
                                smokeEffect = Fx.shootBigSmoke;
                                frontColor = Color.white;
                                backColor = trailColor = Pal.gray;
                                homingPower = 0.01f;
                                splashDamage = 25;
                                splashDamageRadius = 24;
                                trailLength = 14;
                                trailWidth = 2;
                                width = 8;
                                pierceCap = 2;
                                pierceBuilding = true;
                                hitEffect = Fx.hitBulletBig;
                                height = 14;
                            }};
                        }
                    });
        }};
        trawlBody = new BurrowUnitType("trawl-body", true){{
            bodySprite = "aquarion-trawl";
            hitSize = 7f;
            outlineColor = Color.valueOf("40244e");
            health = 400f;
            speed = 1.6f;
            hopCrushDamage = 60;
            segmentSpacing = 4;
        }};
        trawl = new BurrowUnitType("trawl", false){{
            bodyType = trawlBody;
            speed = 1.6f;
            hitSize = 8f;
            health = 400f;
            rotateSpeed = 4f;
            accel = 0.12f;
            drag = 0.08f;
            hopCrushDamage = 60;
            segmentSpacing = 4;
            outlineColor = Color.valueOf("40244e");
            targetAir = false;
            range = breachRange;
        }};
        krait = new BuggyUnitType("krait"){{
            speed = 3.4f;
            hitSize = 10f;
            health = 450f;
            armor = 3f;
            wheelBase = 12.5f;
            outlineColor = Pal.darkOutline;
            weapons.add(new Weapon("aquarion-krait-weapon"){{
                rotate = true;
                x = y = 0;
                rotateSpeed = 4;
                recoil = 1;
                mirror = false;
                reload = 30;
                inaccuracy = 3;
                bullet = new BasicBulletType(4, 20){{
                    width = 4;
                    height = 7;
                }};
            }});
        }};
        wort = new AmphibiousUnitType("wort"){{
            speed = 0.05f;
            swimSpeed = 1.1f;
            hopSpeed = 3f;
            hopDistance = 48f;
            hopHeight = 18f;
            hopCooldown = 18f;
            hopAirTargetThreshold = 0.8f;
            hopCrushDamage = 90f;
            hopCrushRadius = 24f;
            hopLandShake = 1.5f;
            hopOverEnvironment = true;
            engineSize = 0;
            hitSize = 10f;
            health = 600;
            drag = 0.12f;
            immunities.add(StatusEffects.melting);
            accel = 0.3f;
            outlineColor = Pal.darkOutline;
            rotateSpeed = 5f;
            trailLength = 12;
            waveTrailX = 3f;
            weapons.add(new Weapon("aquarion-wort-weapon"){{
                mirror = true;
                rotate = true;
                y = 0;
                alternate = false;
                x = 4;
                shootY = 3f;
                reload = 110f;
                rotateSpeed = 8f;
                shootCone = 8f;
                shootSound = Sounds.beamParallax;
                bullet = new HarpoonBulletType(){{
                    pullSpeed = 120;
                    initialPullSpeed = 60;
                }};
            }});
            weapons.add(new Weapon(){{
                mirror = false;
                x = y = shootY = 0f;
                reload = 24f;
                shootCone = 360f;

                controllable = false;
                autoTarget = true;
                targetInterval = targetSwitchInterval = 5f;
                shootOnDeath = true;
                targetUnderBlocks = false;
                ejectEffect = Fx.none;
                shootSound = Sounds.explosionCrawler;
                shootSoundVolume = 0.6f;
                bullet = new BulletType(){{
                    speed = 0f;
                    rangeOverride = 25f;
                    collides = collidesTiles = false;
                    instantDisappear = true;
                    killShooter = true;
                    hittable = false;
                    collidesAir = true;
                    splashDamage = 200f;
                    splashDamageRadius = 70f;
                    hitEffect = Fx.pulverize;
                }};
            }});
        }};
        maltose = new AmphibiousUnitType("maltose"){{
            speed = 0.05f;
            swimSpeed = 1f;
            hopSpeed = 2.5f;
            hopDistance = 70f;
            hopHeight = 26f;
            hopCooldown = 40f;
            hopAirTargetThreshold = 0.8f;
            hopCrushDamage = 120f;
            hopCrushRadius = 30f;
            hopLandShake = 1.8f;
            hopOverEnvironment = true;
            engineSize = 0;
            hitSize = 10f;
            health = 600;
            drag = 0.12f;
            immunities.add(StatusEffects.melting);
            accel = 0.3f;
            outlineColor = Pal.darkOutline;
            rotateSpeed = 5f;
            trailLength = 12;
            waveTrailX = 3f;
        }};
        kestose = new AmphibiousUnitType("kestose"){{
            speed = 0.05f;
            swimSpeed = 0.8f;
            hopSpeed = 2.5f;
            hopDistance = 70f;
            hopHeight = 26f;
            hopCooldown = 40f;
            hopAirTargetThreshold = 0.8f;
            hopCrushDamage = 120f;
            hopCrushRadius = 30f;
            hopLandShake = 1.8f;
            hopOverEnvironment = true;
            engineSize = 0;
            hitSize = 10f;
            health = 600;
            drag = 0.12f;
            immunities.add(StatusEffects.melting);
            accel = 0.3f;
            outlineColor = Pal.darkOutline;
            rotateSpeed = 5f;
            trailLength = 12;
            waveTrailX = 3f;
        }};
        trisacc = new AmphibiousUnitType("trisacc"){{
            speed = 0.01f;
            swimSpeed = 0.7f;
            hopSpeed = 2.5f;
            hopDistance = 70f;
            hopHeight = 26f;
            hopCooldown = 40f;
            hopAirTargetThreshold = 0.8f;
            hopCrushDamage = 120f;
            hopCrushRadius = 30f;
            hopLandShake = 1.8f;
            hopOverEnvironment = true;
            engineSize = 0;
            hitSize = 10f;
            health = 600;
            drag = 0.12f;
            immunities.add(StatusEffects.melting);
            accel = 0.3f;
            outlineColor = Pal.darkOutline;
            rotateSpeed = 5f;
            trailLength = 12;
            waveTrailX = 3f;
        }};
        ambrosia = new AmphibiousUnitType("ambrosia"){{
            speed = 0.01f;
            swimSpeed = 0.6f;
            hopSpeed = 2.4f;
            hopDistance = 300f;
            hopHeight = 50f;
            hopCooldown = 180f;
            hopAirTargetThreshold = 0.8f;
            hopCrushDamage = 300f;
            hopCrushRadius = 90f;
            stepSound = AquaSounds.mechStepKnight;
            hopLandShake = 9f;
            hopLandEffect = new MultiEffect(Fx.unitLand, AquaFx.ambrosiaLand);
            hopOverEnvironment = true;
            engineSize = 0;
            hitSize =  34f;
            health = 45000;
            drag = 0.12f;
            immunities.add(StatusEffects.melting);
            accel = 0.3f;
            outlineColor = Pal.darkOutline;
            rotateSpeed = 5f;
            trailLength = 12;
            waveTrailX = 3f;
        }};

        recoil = new ErekirUnitType("recoil") {{
            constructor = UnitEntity::create;
            hitSize = 14;
            speed = 1.4f;
            accel = 0.09f;
            health = 1700;
            armor = 12f;
            drag = 0.05f;
            rotateSpeed = 2f;
            circleTarget = true;
            flying = true;
            lowAltitude = true;
            weapons.addAll(new Weapon() {{
                x = 5f;
                mirror = true;
                y = 0;
                reload = 45f;
                minShootVelocity = 0.1f;
                bullet = new TentacleBulletType() {{
                    range = 110;
                    damage = 2;
                    sprite = "aquarion-medium-tentacle";
                    width = 40 / 8f;
                    segmentLength = 34 / 4f - 2;
                    segmentCount = 19;
                    layer = Layer.flyingUnitLow - 1f;
                }};
            }}, new Weapon() {{
                x = 9f;
                mirror = true;
                y = -4;
                minShootVelocity = 0.1f;
                reload = 45f;
                bullet = new TentacleBulletType() {{
                    range = 90;
                    damage = 2;
                    sprite = "aquarion-medium-tentacle";
                    width = 40 / 8f;
                    segmentLength = 34 / 4f - 2;
                    segmentCount = 19;
                    layer = Layer.flyingUnitLow - 1f;
                }};
            }});
        }};
        wretch = new UnitType("wretch") {{
            constructor = LegsUnit::create;
            hitSize = 9;
            speed = 1.3f;
            accel = 0.06f;
            drag = 0.05f;
            rotateMoveFirst = true;
            outlineColor = Color.valueOf("0f1711");
            legCount = 4;
            legLength = 9;
            baseLegStraightness = 0.15f;
            drawCell = false;
            legGroupSize = 3;
            legMinLength = 0.9f;
            legMaxLength = 1.1f;
            legExtension = 0.5f;
            health = 250;
            legMoveSpace = 1.1f;
            abilities.add(new DeathFxAbility(AquaFx.bonyDeathSmall));
            abilities.add(new LiquidExplodeAbility() {{
                liquid = AquaLiquids.bioPulp;
            }});
            weapons.add(new Weapon() {{
                shootOnDeath = true;
                mirror = false;
                shootCone = 180;
                targetAir = false;
                targetUnderBlocks = false;
                bullet = new ExplosionBulletType() {{
                    splashDamageRadius = 90;
                    killShooter = true;
                    splashDamage = 250;
                }};
            }});
        }};
        haint = new UnitType("haint") {{
            constructor = LegsUnit::create;
            hitSize = 8;
            speed = 0.8f;
            rotateMoveFirst = true;
            outlineColor = Color.valueOf("0f1711");
            legCount = 4;
            legLength = 8;
            health = 400;
            armor = -3;
            baseLegStraightness = 0.2f;
            drawCell = false;
            legGroupSize = 2;
            legMinLength = 0.9f;
            legMaxLength = 1.1f;
            legExtension = 0.5f;
            legMoveSpace = 1.1f;
            abilities.add(new DeathFxAbility(AquaFx.bonyDeathSmall));
            abilities.add(new LiquidExplodeAbility() {{
                liquid = AquaLiquids.bioPulp;
            }});
            weapons.add(new Weapon("aquarion-haint-weapon") {{
                reload = 15;
                rotate = true;
                mirror = false;
                y = -1f;
                x = 0;
                rotateSpeed = 1.1f;
                recoil = 1;
                recoilTime = 10;
                shoot.shots = 2;
                inaccuracy = 6;
                bullet = new BasicBulletType(5, 20) {{
                    homingPower = 0.02f;
                    trailLength = 8;
                    width = 6;
                    height = 9;
                    frontColor = Color.white;
                    backColor = trailColor = hitColor = lightColor = Color.valueOf("9eaaa6");
                }};
            }});
        }};
        ghoul = new UnitType("ghoul") {{
            constructor = LegsUnit::create;
            hitSize = 8;
            speed = 0.8f;
            rotateMoveFirst = true;
            outlineColor = Color.valueOf("0f1711");
            legCount = 4;
            legLength = 10;
            health = 300;
            armor = -2;
            baseLegStraightness = 0.1f;
            drawCell = false;
            legGroupSize = 2;
            legMinLength = 0.8f;
            legMaxLength = 1.2f;
            legExtension = 0.2f;
            legMoveSpace = 1.5f;
            abilities.add(new DeathFxAbility(AquaFx.bonyDeathSmall));
            abilities.add(new LiquidExplodeAbility() {{
                liquid = AquaLiquids.bioPulp;
            }});
            weapons.add(new Weapon() {{
                reload = 90;
                rotate = false;
                mirror = false;
                y = -1f;
                x = 0;
                bullet = new BasicBulletType(4, 80) {{
                    lifetime = 40;
                    shootEffect = Fx.shootBig;
                    pierceCap = 5;
                    width = 8;
                    height = 11;
                    despawnEffect = hitEffect = Fx.hitBulletBig;
                    frontColor = Color.white;
                    backColor = trailColor = hitColor = lightColor = Color.valueOf("9eaaa6");
                }};
            }});
        }};
        wraith = new UnitType("wraith") {{
            constructor = LegsUnit::create;
            hitSize = 12;
            speed = 0.55f;
            rotateMoveFirst = true;
            outlineColor = Color.valueOf("0f1711");
            legCount = 6;
            legLength = 14;
            legBaseOffset = 5f;
            health = 980;
            armor = 1;
            baseLegStraightness = 0.1f;
            drawCell = false;
            legGroupSize = 3;
            legMinLength = 0.9f;
            legMaxLength = 1.2f;
            legExtension = 0.2f;
            legMoveSpace = 1.8f;
            abilities.add(new DeathFxAbility(AquaFx.bonyDeathMedium));
            abilities.add(new LiquidExplodeAbility() {{
                liquid = AquaLiquids.bioPulp;
            }});
            weapons.add(new Weapon() {{
                reload = 200;
                rotate = false;
                mirror = false;
                y = -1f;
                x = 0;
                bullet = new BasicBulletType(8, 120) {{
                    recoil = 5;
                    shootEffect = AquaFx.shootLudicrous;
                    knockback = 10;
                    lifetime = 25;
                    width = 12;
                    height = 18;
                    trailLength = 16;
                    despawnEffect = hitEffect = Fx.explosion;
                    frontColor = Color.white;
                    backColor = trailColor = hitColor = lightColor = Color.valueOf("9eaaa6");
                }};
            }}, new Weapon("aquarion-wraith-weapon") {{
                x = -6;
                y = -4;
                reload = 18;
                shadow = 0.1f;
                rotate = true;
                inaccuracy = 5;
                mirror = true;
                bullet = new BasicBulletType(6, 15) {{
                    width = 5;
                    height = 8;
                    lifetime = 60;
                    knockback = 1.1f;
                    status = StatusEffects.shocked;
                    lightning = 3;
                    homingPower = 0.2f;
                    lightningDamage = 10;
                    lightningLength = 5;
                    lightningCone = 180;
                    pierce = true;
                    pierceBuilding = true;
                    pierceCap = 3;
                    shootEffect = AquaFx.shootGrace;
                    smokeEffect = AquaFx.shootSmoke1;
                    despawnEffect = hitEffect = Fx.hitBulletColor;
                    frontColor = Color.white;
                    backColor = trailColor = hitColor = lightColor = Color.valueOf("9eaaa6");
                    trailLength = 4;
                }};
            }});
        }};
        chimera = new UnitType("chimera") {{
            constructor = LegsUnit::create;
            hitSize = 20;
            speed = 0.45f;
            rotateMoveFirst = true;
            outlineColor = Color.valueOf("0f1711");
            legCount = 8;
            legLength = 28;
            legBaseOffset = 8f;
            health = 11000;
            armor = 18;
            baseLegStraightness = 0.4f;
            drawCell = false;
            legGroupSize = 4;
            legMinLength = 0.9f;
            legMaxLength = 1.2f;
            legExtension = 0.2f;
            legMoveSpace = 0.64f;
            abilities.add(new DeathFxAbility(AquaFx.bonyDeathMedium));
            abilities.add(new LiquidExplodeAbility() {{
                liquid = AquaLiquids.bioPulp;
            }});
            weapons.add(
                    new Weapon("aquarion-chimera-weapon") {{
                        x = -6;
                        y = 3;
                        reload = 18;
                        rotate = true;
                        mirror = true;
                        shoot.shots = 10;
                        shoot.shotDelay = 3;
                        reload = 120;
                        alternate = true;
                        rotateSpeed = 1.3f;
                        shadow = 0.2f;
                        bullet = new BasicBulletType(4, 25) {{
                            weaveScale = 5;
                            weaveMag = 4.5f;
                            homingPower = 0.01f;
                            lifetime = 110;
                            sprite = "missile-large";
                            width = 5;
                            height = 7;
                            shootEffect = AquaFx.shootHori;
                            smokeEffect = AquaFx.shootSmoke1;
                            despawnEffect = hitEffect = Fx.hitBulletColor;
                            frontColor = Color.white;
                            backColor = trailColor = hitColor = lightColor = Color.valueOf("9eaaa6");
                            trailLength = 4;
                            despawnSound = Sounds.explosionDull;
                        }};
                    }}, new Weapon("aquarion-chimera-weapon") {{
                        x = -14;
                        y = -8;
                        reload = 18;
                        rotate = true;
                        mirror = true;
                        shoot.shots = 10;
                        shoot.shotDelay = 3;
                        reload = 120;
                        alternate = false;
                        rotateSpeed = 1.3f;
                        shadow = 0.2f;
                        bullet = new BasicBulletType(4, 25) {{
                            weaveScale = 5;
                            weaveMag = 4.5f;
                            homingPower = 0.01f;
                            lifetime = 110;
                            sprite = "missile-large";
                            width = 5;
                            height = 7;
                            shootEffect = AquaFx.shootHori;
                            smokeEffect = AquaFx.shootSmoke1;
                            despawnEffect = hitEffect = Fx.hitBulletColor;
                            frontColor = Color.white;
                            backColor = trailColor = hitColor = lightColor = Color.valueOf("9eaaa6");
                            trailLength = 4;
                            despawnSound = Sounds.explosionDull;
                        }};
                    }}, new Weapon("aquarion-chimera-mount") {{
                        x = -9;
                        y = -8;
                        reload = 18;
                        rotate = true;
                        mirror = true;
                        reload = 200;
                        rotateSpeed = 1.3f;
                        bullet = new BasicBulletType(5, 90, "aquarion-flechette") {{
                            pierceCap = 5;
                            pierceBuilding = true;
                            splashDamage = 50;
                            splashDamageRadius = 15;
                            width = 8;
                            height = 14;
                            trailLength = 15;
                            shootEffect = Fx.shootBig;
                            smokeEffect = AquaFx.shootSmoke1;
                            despawnEffect = hitEffect = Fx.hitBulletColor;
                            frontColor = Color.white;
                            backColor = trailColor = hitColor = lightColor = Color.valueOf("9eaaa6");
                            trailLength = 4;
                            despawnSound = Sounds.explosion;
                        }};
                    }}, new Weapon("aquarion-chimera-mount") {{
                        x = -4;
                        y = -5;
                        reload = 18;
                        rotate = true;
                        mirror = true;
                        reload = 200;
                        rotateSpeed = 1.3f;
                        bullet = new BasicBulletType(5, 90, "aquarion-flechette") {{
                            pierceCap = 5;
                            pierceBuilding = true;
                            splashDamage = 50;
                            splashDamageRadius = 15;
                            width = 8;
                            height = 14;
                            trailLength = 15;
                            shootEffect = Fx.shootBig;
                            smokeEffect = AquaFx.shootSmoke1;
                            despawnEffect = hitEffect = Fx.hitBulletColor;
                            frontColor = Color.white;
                            backColor = trailColor = hitColor = lightColor = Color.valueOf("9eaaa6");
                            trailLength = 4;
                            despawnSound = Sounds.explosion;
                        }};
                    }});
        }};
        amalgam = new UnitType("amalgam") {{
            constructor = MechUnit::create;
            hitSize = 18;
            speed = 0.75f;
            mechLegColor = Color.valueOf("0f1711");
            rotateMoveFirst = true;
            outlineColor = Color.valueOf("0f1711");
            health = 9000;
            armor = 12;
            rotateSpeed = 0.8f;
            drawCell = false;
            abilities.add(new DeathFxAbility(AquaFx.bonyDeathMedium));
            abilities.add(new LiquidExplodeAbility() {{
                liquid = AquaLiquids.bioPulp;
            }});
            weapons.add(
                    new Weapon("aquarion-amalgam-weapon") {{
                        x = -12;
                        y = -7f;
                        rotate = true;
                        reload = 90;
                        alternate = false;
                        rotateSpeed = 0.9f;
                        recoil = 1.2f;
                        recoilTime = 25;
                        shadow = 0.2f;
                        cooldownTime = 70;
                        bullet = new BasicBulletType(3, 110, "aquarion-bolt") {{
                            lifetime = 45;
                            shootEffect = Fx.shootBig;
                            smokeEffect = AquaFx.shootSmoke1;
                            frontColor = Color.white;
                            backColor = trailColor = hitColor = lightColor = Color.valueOf("9eaaa6");
                            hitEffect = despawnEffect = AquaFx.hitBulletColor1;
                            width = 7f;
                            height = 12;
                            trailEffect = AquaFx.trailSmoke1;
                            trailInterval = 5;
                            intervalBullets = 1;
                            bulletInterval = 15;
                            intervalBullet = new LightningBulletType() {{
                                damage = 25;
                                lightning = 2;
                                lightningCone = 180;
                                lightningDamage = 25;
                                lightningLength = 6;
                                lightningColor = Color.white;
                            }};
                        }};
                    }}, new Weapon("aquarion-amalgam-mount") {{
                        x = -7;
                        y = 5f;
                        rotate = true;
                        reload = 20;
                        targetSwitchInterval = 25;
                        recoil = 0.8f;
                        recoilTime = 15;
                        cooldownTime = 15;
                        rotateSpeed = 1.2f;
                        shadow = 0.15f;
                        parts.add(new RegionPart("-back") {{
                            moveY = -3f;
                            progress = PartProgress.recoil;
                            under = true;
                        }});
                        bullet = new BasicBulletType(5, 90) {{
                            shootEffect = Fx.shootBig;
                            smokeEffect = AquaFx.shootSmoke1;
                            frontColor = Color.white;
                            backColor = trailColor = hitColor = lightColor = Color.valueOf("9eaaa6");
                            width = 6;
                            height = 13;
                            trailWidth = 2.5f;
                            trailLength = 12;
                            lifetime = 50;
                            hitEffect = AquaFx.hitBulletColor1;
                        }};
                    }});
        }};
        corpse = new UnitType("corpse") {{
            hitSize = 9;
            speed = 1.1f;
            omniMovement = false;
            rotateSpeed = 1.5f;
            health = 600;
            constructor = CrawlUnit::create;
            armor = -5;
            outlineColor = Color.valueOf("0d2214");
            segmentMag = 1.1f;
            segments = 3;
            segmentMaxRot = 30;
            segmentScl = 5;
            drawBody = false;
            drawCell = false;
            deathExplosionEffect = new MultiEffect(AquaFx.fleshyDeathSmall, AquaFx.bloodPoolLarge);
            abilities.add(new MoveEffectAbility(0, 0, Color.white, AquaFx.bloodtrail, 4f));
            weapons.add(new Weapon() {{
                shootOnDeath = true;
                mirror = false;
                shootCone = 180;
                targetAir = false;
                targetUnderBlocks = false;
                bullet = new ExplosionBulletType() {{
                    splashDamageRadius = 90;
                    killShooter = true;
                    splashDamage = 250;
                }};
            }});
        }};
        popper = new UnitType("popper") {{
            envEnabled = Env.any;
            envDisabled = Env.none;
            envRequired = Env.none;
            constructor = UnitEntity::create;
            flying = true;
            lowAltitude = true;
            isEnemy = false;
            playerControllable = false;
            useUnitCap = false;
            createWreck = false;
            createScorch = false;
            drawCell = false;
            engineSize = 0;
            targetPriority = -1;
            controller = u -> new PopperAI();
            parts.add(new RegionPart("-wing") {{
                progress = p -> Mathf.absin(1f, 0.9f);
                moveRot = -110;
                rotation = -30;
                x = -3;
                y = -2;
                mirror = true;
            }});
            hitSize = 9;
            speed = 1.1f;
            accel = 0.08f;
            drag = 0.05f;
            rotateSpeed = 3f;
            outlineColor = Color.valueOf("0f1711");
            health = 150;
            armor = 1;
            abilities.add(new DeathFxAbility(AquaFx.bonyDeathSmall));
            abilities.add(new LiquidExplodeAbility() {{
                liquid = Liquids.neoplasm;
            }});
        }};
        spewer = new UnitType("spewer") {{
            envEnabled = Env.any;
            envDisabled = Env.none;
            envRequired = Env.none;
            constructor = UnitEntity::create;
            flying = true;
            lowAltitude = true;
            isEnemy = false;
            playerControllable = false;
            useUnitCap = false;
            createWreck = false;
            createScorch = false;
            drawCell = false;
            engineSize = 0;
            targetPriority = -1;
            controller = u -> new SpewerAI();
            hitSize = 9;
            speed = 0.35f;
            accel = 0.08f;
            drag = 0.05f;
            rotateSpeed = 2f;
            outlineColor = Color.valueOf("0f1711");
            health = 350;
            armor = 1;
            abilities.add(new DeathFxAbility(AquaFx.bonyDeathSmall));
            abilities.add(new LiquidExplodeAbility() {{
                liquid = Liquids.neoplasm;
            }});
        }};
        knight = new AquaUnitType("knight") {{
            checkpointDuration = 10f * 60f;
            checkpointReturnFlag = "knight-attack-core";
            aiController = () -> {
                CheckpointAI ai = new CheckpointAI();
                ai.returnToBaseAfter = checkpointDuration;
                ai.returnToBaseFlag = checkpointReturnFlag;
                return ai;
            };
            controller = u -> aiController.get();
            hitSize = 450f / 2f / 4f;
            speed = 0.2f;
            mechFrontSway = 1.6f;
            shadowElevation = 1;
            mechSideSway = 2.5f;
            baseRotateSpeed = 0.9f;
            mechStepParticles = true;
            immunities.add(StatusEffects.wet);
            immunities.add(StatusEffects.burning);
            stepSound = AquaSounds.mechStepKnight;
            stepSoundVolume = 1;
            groundLayer = Layer.power + 1;
            forceMultiTarget = true;
            rotateSpeed = 0.8f;
            health = 150000;
            armor = 12;
            parts.addAll(new RegionPart("-fang") {{
                moveX = 63 / 4f;
                moveY = 67 / 4f;
                //6767
                rotation = -90;
                moveRot = 80;
                weaponIndex = 0;
                layerOffset = -.0001f;
                progress = PartProgress.recoil.clamp();
            }}, new RegionPart("-fang") {{
                moveX = -63 / 4f;
                xScl = -1;
                moveY = 67 / 4f;
                //6767
                rotation = 90;
                moveRot = -80;
                weaponIndex = 0;
                layerOffset = -.0001f;
                progress = PartProgress.recoil.clamp();
            }});
            mechLegColor = outlineColor = Color.valueOf("24252d");
            weapons.addAll(new Weapon() {
                {
                    shootStatus = StatusEffects.unmoving;
                    shootStatusDuration = 40;
                    recoil = 0;
                    shoot.shots = 100;
                    shoot.shotDelay = 1;
                    parentizeEffects = true;
                    shootY = 258f / 4f / 2f;
                    minWarmup = 0.9f;
                    shootWarmupSpeed = 0.01f;
                    x = 0;
                    y = 0;
                    mirror = false;
                    top = false;
                    cooldownTime = 200f;
                    reload = 600;
                    shake = 6f;
                    inaccuracy = 20;
                    bullet = new FireBulletType(15,20){{
                        hitEffect = Fx.fireHit;
                        smokeEffect = Fx.fireSmoke;
                        trailEffect = Fx.fireballsmoke;
                        trailInterval = 2f;
                        pierce = true;
                        makeFire = true;
                        lifetime = 200;
                        despawnHit = true;
                        puddleLiquid = AquaLiquids.petroleum;
                        pierce = true;
                        pierceBuilding = true;
                        pierceArmor = true;
                        pierceCap = 5;
                        puddleAmount = 10;
                    }};
                }
            }, new Weapon("aquarion-knight-weapon") {{
                layerOffset = -0.00001f;
                recoil = 5;
                rotateSpeed = 0.4f;
                rotationLimit = 45;
                shootCone = 4;
                inaccuracy = 30;
                shoot.shots = 20;
                shoot.shotDelay = 1;
                reload = 240;
                shootY = 290f / 2f / 4f;
                mirror = true;
                x = 395f / 4f / 2f;
                y = 80 / 4f / 2f;
                shootSound = Sounds.shootConquer;
                shootSoundVolume = 1.3f;
                bullet = new BasicBulletType(9, 110, "missile-large") {{
                    width = 12;
                    height = 20;
                    pierce = true;
                    pierceCap = 5;
                    pierceBuilding = true;
                    knockback = 6;
                    trailLength = 20;
                    lifetime = 30;
                    despawnEffect = Fx.hitScepterSecondary;
                    hitEffect = Fx.hitScepterSecondary;
                    despawnHit = true;
                    splashDamage = 90;
                    splashDamageRadius = 40;
                }};
            }}, new Weapon("aquarion-missiles-mount-large") {{
                rotate = true;
                rotateSpeed = 2.2f;
                shadow = 6;
                reload = 90;
                recoil = 2;
                x = 90 / 4f;
                shoot.shots = 5;
                shootSound = AquaSounds.shootMissileHuge;
                y = -25 / 4f;
                bullet = new MissileBulletType(3, 35, "missile-large") {{
                    width = 8;
                    height = 17;
                    weaveMag = 8;
                    weaveScale = 4;
                    splashDamage = 45;
                    splashDamageRadius = 60;
                    homingPower = 0.05f;
                    homingRange = 90;
                    lifetime = 140;
                    hitEffect = Fx.blastExplosion;
                    despawnHit = true;
                    trailLength = 9;
                }};
            }}, new Weapon("aquarion-knight-mount-large") {{
                rotate = true;
                rotateSpeed = 1.9f;
                reload = 90f;
                shoot.shots = 5;
                shadow = 8;
                shootSound = Sounds.shootScepter;
                shoot.shotDelay = 2;
                recoil = 3;
                x = 266f / 4f / 2f;
                y = -9 / 4f;
                bullet = new BasicBulletType(8, 40, "aquarion-bolt") {{
                    width = 18;
                    height = 22;
                    hitSize = 8;
                    inaccuracy = 4;
                    trailLength = 12;
                    lifetime = 60;
                    trailWidth = 9 / 2f;
                    pierce = true;
                    pierceCap = 3;
                    pierceBuilding = true;
                    shootEffect = AquaFx.shootGrace;
                    smokeEffect = AquaFx.shootSmoke2;
                    despawnHit = true;
                    hitEffect = AquaFx.hitBulletColor2;
                }};
            }});
        }};
        timmy = new AquaLegUnitType("lilTimmy"){{
            hidden = true;
            hideDatabase = true;
            hitSize = 2;
            health = 1;
            armor = -999;
            speed = 2;
            useUnitCap = false;
            drawCell = false;
            omniMovement = false;
            stepSound = Sounds.stepMud;
            deathSound = AquaSounds.death;
            faceTarget = true;
            loopSound = AquaSounds.breath;
            weapons.add(new Weapon(){{
                rotate = false;
                reload = 60;
                range = 10;
                shootSound = AquaSounds.atak;
                rotate = false;
                bullet = new EmptyBulletType(){{
                    shootEffect = smokeEffect = despawnEffect = hitEffect = Fx.none;
                    damage = 1;
                    splashDamage = 1;
                    splashDamageRadius = 18;
                    collidesAir = collidesGround = true;
                }};
            }});
            legBaseUnder = true;
            legMoveSpace = 2;
            legSequence.addAll(
                    new AquaLegConfig(30/2f/4f, 20/2f/4f, 12, 10){{suffix = "-arm";legExtension = 1;}},
                    new AquaLegConfig(-30/2f/4f, 20/2f/4f, -12, 10){{suffix = "-arm";legExtension =1;}},
                    new AquaLegConfig(-16/4f/2f, -66/4f/2f, 170, 12){{legExtension = 1;}},
                    new AquaLegConfig(16/4f/2f, -66/4f/2f, -170, 12){{legExtension = 1;}}
            );
        }};
        pawn = new ErekirUnitType("pawn"){{
            constructor = UnitWaterMove::create;
            speed = 1.15f;
            drag = 0.12f;
            hitSize = 10f;
            health = 620;
            armor = 5f;
            accel = 0.4f;
            rotateSpeed = 3.3f;
            faceTarget = false;
            trailLength = 20;
            waveTrailX = 4f;
            trailScl = 1.3f;
            moveSoundVolume = 0.4f;
            moveSound = Sounds.shipMove;
            immunities.add(StatusEffects.burning);
            immunities.add(StatusEffects.melting);
            weapons.add(new Weapon("aquarion-pawn-gun"){{
                reload = 30f;
                x = 0;
                y = 0;
                mirror = false;
                rotate = true;
                inaccuracy = 2f;
                rotateSpeed = 2f;
                rotationLimit = 90f;
                shake = 1.5f;
                outlines = true;
                ejectEffect = Fx.casing2;
                shootSound = Sounds.shootArtillerySmall;
                bullet = new ArtilleryBulletType(3f, 20, "aquarion-shell"){{
                    hitEffect = Fx.flakExplosion;
                    trailColor = Color.valueOf("d3ffe8");
                    knockback = 0.8f;
                    lifetime = 73.5f;
                    width = height = 11f;
                    collidesTiles = false;
                    splashDamageRadius = 30f * 0.75f;
                    splashDamage = 40f;
                }};
            }});
        }};
        bishop = new ErekirUnitType("bishop"){{
            constructor = UnitWaterMove::create;
            speed = 1.15f;
            drag = 0.12f;
            hitSize = 10f;
            health = 620;
            armor = 5f;
            accel = 0.4f;
            rotateSpeed = 3.3f;
            faceTarget = false;
            trailLength = 20;
            waveTrailX = 4f;
            trailScl = 1.9f;
            moveSoundVolume = 0.4f;
            moveSound = Sounds.shipMove;
            immunities.add(StatusEffects.burning);
            immunities.add(StatusEffects.melting);
            weapons.add(new Weapon("aquarion-bishop-gun"){{
                shootSound = Sounds.shootLocus;
                layerOffset = 0.0001f;
                reload = 60f;
                shootY = 10f;
                recoil = 1f;
                rotate = true;
                rotateSpeed = 1.4f;
                mirror = false;
                shootCone = 2f;
                x = 0f;
                y = 0f;
                heatColor = Color.valueOf("f9350f");
                cooldownTime = 90f;
                bullet = new RailBulletType(){{
                    length = 200f;
                    damage = 170f;
                    hitColor = Color.valueOf("d3ffe8");
                    hitEffect = endEffect = Fx.hitBulletColor;
                    pierceDamageFactor = 0.8f;

                    smokeEffect = Fx.colorSpark;

                    endEffect = new Effect(14f, e -> {
                        color(211,255,231);
                        Drawf.tri(e.x, e.y, e.fout() * 1.5f, 5f, e.rotation);
                    });

                    shootEffect = new Effect(10, e -> {
                        color(211,255,231);
                        float w = 1.2f + 7 * e.fout();

                        Drawf.tri(e.x, e.y, w, 30f * e.fout(), e.rotation);
                        color(211,255,231);

                        for(int i : Mathf.signs){
                            Drawf.tri(e.x, e.y, w * 0.9f, 18f * e.fout(), e.rotation + i * 90f);
                        }

                        Drawf.tri(e.x, e.y, w, 4f * e.fout(), e.rotation + 180f);
                    });

                    lineEffect = new Effect(20f, e -> {
                        if(!(e.data instanceof Vec2 v)) return;

                        color(211,255,231);
                        stroke(e.fout() * 0.9f + 0.6f);

                        Fx.rand.setSeed(e.id);
                        for(int i = 0; i < 7; i++){
                            Fx.v.trns(e.rotation, Fx.rand.random(8f, v.dst(e.x, e.y) - 8f));
                            Lines.lineAngleCenter(e.x + Fx.v.x, e.y + Fx.v.y, e.rotation + e.finpow(), e.foutpowdown() * 20f * Fx.rand.random(0.5f, 1f) + 0.3f);
                        }

                        e.scaled(14f, b -> {
                            stroke(b.fout() * 1.5f);
                            color(211,255,231);
                            Lines.line(e.x, e.y, v.x, v.y);
                        });
                    });
                }};
            }});
        }};
        rook = new ErekirUnitType("rook"){{
            constructor = UnitWaterMove::create;
            speed = 1f;
            drag = 0.12f;
            hitSize = 10f;
            health = 3200;
            armor = 8f;
            accel = 0.3f;
            rotateSpeed = 3f;
            faceTarget = false;
            trailLength = 20;
            waveTrailX = 4f;
            trailScl = 2.4f;
            moveSoundVolume = 0.4f;
            moveSound = Sounds.shipMove;
            immunities.add(StatusEffects.burning);
            immunities.add(StatusEffects.melting);
            immunities.remove(StatusEffects.wet);
            weapons.add(new Weapon("aquarion-rook-gun"){{
                layerOffset = 0.1f;
                reload = 5f;
                x = 0;
                y = -4f;
                mirror = false;
                rotate = true;
                inaccuracy = 2f;
                rotateSpeed = 3f;
                shake = 1.5f;
                outlines = true;
                shootSound = Sounds.shootFlamePlasma;
                shootSoundVolume = 0.8f;
                bullet = new BulletType(3.5f, 29f){{
                    ammoMultiplier = 3f;
                    hitSize = 7f;
                    lifetime = 24f;
                    range = 24*3.5f;
                    pierce = true;
                    collidesAir = true;
                    collidesGround = true;
                    statusDuration = 60f * 2;
                    hitEffect = Fx.hitFlamePlasma;
                    ejectEffect = Fx.none;
                    despawnEffect = Fx.none;
                    status = StatusEffects.electrified;
                    keepVelocity = false;
                    hittable = false;
                    shootEffect = new Effect(40f, 80f, e -> {
                        color(Color.white, Color.valueOf("d3ffe8"), Color.valueOf("5ec1bf"), e.fin());

                        randLenVectors(e.id, 8, e.finpow() * 90f, e.rotation, 10f, (x, y) -> {
                            Fill.circle(e.x + x, e.y + y, 0.65f + e.fout() * 1.5f);
                            Drawf.light(e.x + x, e.y + y, 16f * e.fout(), Pal.heal, 0.6f);
                        });
                    });
                }};
                parts.add(new RegionPart("-blade") {{
                    mirror = true;
                    x = 5-1/8f;
                    y = -5f;
                    progress = PartProgress.recoil.curve(Interp.pow2In).add(PartProgress.warmup.curve(Interp.pow2In));
                    outline = true;
                    outlineColor = Pal.darkOutline;
                    moveRot = -15f;
                    layerOffset = 0.1f;
                    top = true;
                }});
            }});
            /*weapons.add(new Weapon("aquarion-rook-gun-blade"){{
                layerOffset = 0.05f;
                rotate = true;
                top = true;
                rotateSpeed = 4;
                x = 65/8f;
                y = -60/8f;
                bullet = new BasicBulletType(3f, 18){{
                    width = 7f;
                    height = 9f;
                    lifetime = 60f;
                    reload = 15f;
                }};
            }});*/
            abilities.add(new ShieldArcAbility(){{
                radius = 35f;
                angle = 75f;
                regen = 30f / 60f;
                cooldown = 60f * 8f;
                max = 2100f;
                y = -12f;
                width = 4f;
                whenShooting = false;
                chanceDeflect = 0f;
            }});
        }};
        malisKnight = new ErekirUnitType("malis-knight"){{
            constructor = UnitWaterMove::create;
            speed = 1.1f;
            drag = 0.15f;
            hitSize = 32f;
            health = 12000;
            armor = 15f;
            accel = 0.35f;
            rotateSpeed = 3.3f;
            faceTarget = false;
            trailLength = 15;
            waveTrailX = 5f;
            trailScl = 1.6f;
            moveSoundVolume = 0.5f;
            moveSound = Sounds.shipMove;
            immunities.add(StatusEffects.burning);
            immunities.add(StatusEffects.melting);
            weapons.add(new Weapon("aquarion-malis-knight-side-gun"){{
                reload = 25f;
                x = 11;
                y = 8;
                mirror = true;
                alternate = false;
                rotate = true;
                inaccuracy = 2f;
                rotateSpeed = 2f;
                shake = 1.5f;
                outlines = true;
                ejectEffect = Fx.casing2;
                shootSound = Sounds.shootArtillerySmall;
                bullet = new ArtilleryBulletType(3f, 20, "aquarion-shell"){{
                    frontColor = Color.valueOf("d3ffe8");
                    backColor = Color.valueOf("5ec1bf");
                    hitEffect = Fx.flakExplosion;
                    trailColor = Color.valueOf("d3ffe8");
                    knockback = 0.8f;
                    lifetime = 73.5f;
                    width = height = 8f;
                    collidesTiles = false;
                    splashDamageRadius = 30f * 0.75f;
                    splashDamage = 60f;
                }};
            }});
            weapons.add(new Weapon("aquarion-malis-knight-gun"){{
                minWarmup = 0.5f;
                cooldownTime = 50f;
                reload = 150f;
                x = 0;
                y = -3;
                mirror = false;
                rotate = true;
                inaccuracy = 2f;
                rotateSpeed = 2f;
                shake = 1.5f;
                outlines = true;
                ejectEffect = Fx.casing3;
                shootSound = Sounds.shootArtillery;
                bullet = new ArtilleryBulletType(3f, 20, "aquarion-star-bullet"){{
                    hitEffect = despawnEffect = Fx.explosion;
                    frontColor = Color.valueOf("d3ffe8");
                    backColor = Color.valueOf("5ec1bf");
                    hitEffect = Fx.flakExplosion;
                    trailColor = Color.valueOf("d3ffe8");
                    knockback = 0.8f;
                    lifetime = 73.5f;
                    width = height = 18f;
                    collidesTiles = false;
                    splashDamageRadius = 48;
                    splashDamage = 160f;
                    fragRandomSpread = 0;
                    fragSpread = 90;
                    fragBullets = 4;
                    fragBullet = new BasicBulletType() {{
                        hitEffect = despawnEffect = Fx.explosion;
                        frontColor = Color.valueOf("d3ffe8");
                        backColor = Color.valueOf("5ec1bf");
                        splashDamage = 80f;
                        splashDamageRadius = 24f;
                        speed = 2f;
                        lifetime = 18f;
                        sprite = "aquarion-long-bullet";
                        fragRandomSpread = 0;
                        fragSpread = 120;
                        fragBullets = 3;
                        width = height = 14f;
                        fragBullet = new BasicBulletType() {{
                            frontColor = Color.valueOf("d3ffe8");
                            backColor = Color.valueOf("5ec1bf");
                            splashDamage = 15f;
                            splashDamageRadius = 12f;
                            speed = 2f;
                            lifetime = 12f;
                            sprite = "aquarion-shrapnel";
                            width = height = 10f;
                        }};
                    }};
                }};
                /*parts.add(new RegionPart("-blade-2") {{
                    rotation = -15f;
                    mirror = true;
                    x = 9.25f;
                    y = -12f;
                    progress = PartProgress.warmup.blend(PartProgress.reload, 0.3f);
                    outline = true;
                    outlineColor = Pal.darkOutline;
                    moveRot = -20f;
                    rotateSpeed = 0.5f;
                    layerOffset = 0.05f;
                }});*/
                parts.add(new RegionPart("-blade-1") {{
                    rotation = -10f;
                    mirror = true;
                    x = 8f;
                    y = -6f;
                    progress = PartProgress.warmup.blend(PartProgress.reload, 0.3f);
                    outline = true;
                    outlineColor = Pal.darkOutline;
                    moveRot = -15f;
                    rotateSpeed = 0.5f;
                    layerOffset = 0.1f;
                }});
            }});
        }};

        infantryCorpse = new GerbCorpseType(infantry, "infantry");
        engineerCorpse = new GerbCorpseType(engineer, "infantry");
        concussorCorpse = new GerbCorpseType(concussor, "concussor");
        breakerCorpse = new GerbCorpseType(breaker, "breaker");
        suppressorCorpse = new GerbCorpseType(suppressor, "breaker");
    }
}
