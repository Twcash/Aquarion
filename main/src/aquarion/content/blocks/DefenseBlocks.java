package aquarion.content.blocks;

import aquarion.content.AquaStatuses;
import aquarion.world.AI.NewMissileAI;
import aquarion.world.MultiBlockLib.drawrr.DrawRegionRotated;
import aquarion.world.blocks.defense.*;
import aquarion.world.blocks.payload.ReagentMix;
import aquarion.world.blocks.radioloy.RadioactiveBlock;
import aquarion.world.graphics.AquaFx;
import aquarion.world.graphics.AquaPal;
import arc.graphics.Color;
import arc.graphics.g2d.Lines;
import arc.math.Mathf;
import mindustry.content.Fx;
import mindustry.content.Items;
import mindustry.content.Liquids;
import mindustry.content.Planets;
import mindustry.entities.Effect;
import mindustry.entities.abilities.MoveEffectAbility;
import mindustry.entities.bullet.BasicBulletType;
import mindustry.entities.bullet.EmptyBulletType;
import mindustry.entities.bullet.ExplosionBulletType;
import mindustry.entities.effect.ExplosionEffect;
import mindustry.entities.effect.MultiEffect;
import mindustry.entities.effect.WaveEffect;
import mindustry.gen.Sounds;
import mindustry.graphics.Layer;
import mindustry.graphics.Pal;
import mindustry.type.Category;
import mindustry.type.ItemStack;
import mindustry.type.Weapon;
import mindustry.type.unit.MissileUnitType;
import mindustry.world.Block;
import mindustry.world.blocks.defense.ForceProjector;
import mindustry.world.blocks.defense.Wall;
import mindustry.world.meta.BuildVisibility;
import mindustry.world.meta.Env;

import static aquarion.content.AquaItems.*;
import static aquarion.content.AquaLiquids.ammonia;
import static aquarion.content.AquaLiquids.petroleum;
import static aquarion.content.AquaPlanets.fakeSerpulo;
import static arc.graphics.g2d.Draw.color;
import static arc.graphics.g2d.Lines.stroke;
import static mindustry.content.Blocks.forceProjector;
import static mindustry.content.Items.*;
import static mindustry.type.ItemStack.with;

public class DefenseBlocks {
    public static Block forceGenerator, testblock, meteor, chalkalloyWall, chalkalloyWallLarge, zincWall, hugeZincWall, polymerWall, hugePolymerWall, steelWall, hugeSteelWall, nickelWall, hugeNickelWall, nickelBarricade, bauxiteWall, hugeBauxiteWall, aluminumWall, hugeAluminumWall,
            cupronickelWall, hugeCupronickelWall, cupronickelBarricade, vesta, ferrosilconWall, hugeFerrosiliconWall, bauxiteBarricade, ferricWall, ferricWallLarge, thoriumCube
    //I have no clue where to put these so I'll put them here
    ,dolomiteReagentMix, sandClump, largeForceProjector, diminutionProjector, RecoveryProjector,invarWall,invarWallLarge;


    public static void loadContent() {
        testblock = new NukeBlock("testblock"){{
            requirements(Category.units, BuildVisibility.sandboxOnly, with());
            alwaysUnlocked = true;
            health = 100;
        }};
        dolomiteReagentMix = new ReagentMix("dolomite-mixture"){{
            size = 2;
            containing.add(new ItemStack(sand, 15), new ItemStack(calcium, 5), new ItemStack(magnesiumPowder, 5));
        }};
        sandClump = new ReagentMix("sand-clump"){{
            size = 2;
            containing.add(new ItemStack(sand, 45));
        }};
        meteor = new MissileBlock("meteor"){{
            requirements(Category.units, with(graphite, 20, copper, 40));
            size = 1;
            canMirror = false;
            drawer = new DrawRegionRotated(){{
                suffix = "-rot";
                x = 4;
            }};
            consumeLiquid(Liquids.oil,0.1f);
            addLink(1,0,1);
            spawn = new MissileUnitType("meteor-unit"){{
                speed = 4.6f;
                maxRange = 6f;
                lifetime = 60f * 3f;
                omniMovement = false;
                hitSize = 10f;
                outlineColor = AquaPal.tantDarkestTone;
                engineColor = trailColor = Pal.redLight;
                engineLayer = Layer.effect;
                engineSize = 3.1f;
                engineOffset = 10f;
                controller = u -> new NewMissileAI();
                rotateSpeed = 1.1f;
                drawCell = false;
                trailLength = 18;
                missileAccelTime = 50f;
                lowAltitude = true;
                loopSound = Sounds.loopMissileTrail;
                loopSoundVolume = 0.6f;
                deathSound = Sounds.explosionMissile;
                range = 250;
                targetAir = true;
                targetUnderBlocks = false;
                fogRadius = 6f;
                health = 240;
                weapons.add(new Weapon(){{
                    shootCone = 360f;
                    mirror = false;
                    reload = 1f;
                    deathExplosionEffect = Fx.massiveExplosion;
                    shootOnDeath = true;
                    shake = 10f;
                    bullet = new ExplosionBulletType(500f, 35f){{
                        hitColor = Pal.redLight;
                        shootEffect = new MultiEffect(Fx.massiveExplosion, new WaveEffect(){{
                            lifetime = 20f;
                            strokeFrom = 2f;
                            sizeTo = 90f;;
                        }});
                        collidesAir = true;
                    }};
                }});

                abilities.add(new MoveEffectAbility(){{
                    effect = Fx.missileTrailSmoke;
                    rotation = 180f;
                    y = -9f;
                    color = Color.grays(0.6f).lerp(Pal.redLight, 0.5f).a(0.4f);
                    interval = 7f;
                }});
            }};
        }};
        vesta = new MissileBlock("vesta"){{
            requirements(Category.units, with(metaglass, 60, silicon, 50, cupronickel, 80, graphite, 60));
            size = 1;
            canMirror = false;
            drawer = new DrawRegionRotated(){{
                suffix = "-rot";
                x = 4;
            }};
            range = 400;
            liquidCapacity = 240;
            time = 360;
            consumeLiquid(petroleum, .5f);
            addLink(1,0,1, -1,0,1,2,0,1);
            spawn = new MissileUnitType("vesta-unit"){{
                speed = 2.6f;
                maxRange = 6f;
                lifetime = 60f * 3f;
                range = 450;
                omniMovement = false;
                hitSize = 10f;
                outlineColor = AquaPal.tantDarkestTone;
                engineColor = trailColor = Pal.redLight;
                engineLayer = Layer.effect;
                engineSize = 3.1f;
                engineOffset = 10f;
                controller = u -> new NewMissileAI();
                rotateSpeed = 0.25f;
                drawCell = false;
                circleTarget = true;
                trailLength = 18;
                missileAccelTime = 50f;
                lowAltitude = true;
                loopSound = Sounds.loopMissileTrail;
                loopSoundVolume = 0.6f;
                deathSound = Sounds.explosionMissile;

                targetAir = true;
                targetUnderBlocks = false;
                fogRadius = 6f;
                health = 500;
                weapons.add(new Weapon(){{
                    shootCone = 360f;
                    mirror = false;
                    reload = 1f;
                    deathExplosionEffect = Fx.massiveExplosion;
                    shootOnDeath = true;
                    shake = 10f;
                    bullet = new ExplosionBulletType(500f, 45f){{
                        hitColor = Pal.redLight;
                        shootEffect = new MultiEffect(Fx.massiveExplosion, Fx.scatheExplosionSmall, new WaveEffect(){{
                            lifetime = 20f;
                            strokeFrom = 2f;
                            sizeTo = 90f;;
                        }});
                        collidesAir = true;
                    }};
                }});

                abilities.add(new MoveEffectAbility(){{
                    effect = Fx.missileTrailSmoke;
                    rotation = 180f;
                    y = -9f;
                    color = Color.grays(0.6f).lerp(Pal.redLight, 0.5f).a(0.4f);
                    interval = 7f;
                }});
            }};
        }};
        bauxiteWall = new AquaWall("bauxite-wall") {{
            requirements(Category.defense, with(bauxite, 24));
            health = 1000;
            size = 2;
            envEnabled |= Env.terrestrial | Env.underwater;
            envDisabled = Env.none;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.bauxiteDestroy);

        }};
        hugeBauxiteWall = new AquaWall("huge-bauxite-wall") {{
            requirements(Category.defense, with(bauxite, 54));
            health = 2250;
            size = 3;
            envEnabled |= Env.terrestrial | Env.underwater;
            envDisabled = Env.none;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.bauxiteDestroy);

        }};
        zincWall = new AquaWall("zinc-wall") {{
            requirements(Category.defense, with(zinc, 24));
            health = 1200;
            size = 2;
            envEnabled |= Env.terrestrial | Env.underwater;
            envDisabled = Env.none;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.zincDestroy);
        }};
        hugeZincWall = new AquaWall("huge-zinc-wall") {{
            requirements(Category.defense, with(zinc, 54));
            health = 2450;
            size = 3;
            envEnabled |= Env.terrestrial | Env.underwater;
            envDisabled = Env.none;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.zincDestroy);
        }};
        bauxiteBarricade = new AquaWall("bauxite-barricade") {{
            requirements(Category.defense, with(bauxite, 500, metaglass, 200, silicon, 600, copper, 250));
            health = 8620;
            armor = 12;
            size = 5;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.bauxiteDestroy);
            destroyBulletSameTeam = true;
            destroyBullet = new EmptyBulletType() {{
                fragBullets = 24;
                fragBullet = new BasicBulletType(10, 90, "aquarion-bolt") {{
                    lifetime = 15;
                    pierce = true;
                    knockback = 15;
                    width = height = 12;
                    trailLength = 12;
                    despawnEffect = Fx.hitSquaresColor;
                    collidesGround = collidesAir = true;
                }};
            }};
            destroyEffect = new ExplosionEffect() {{
                waveColor = Pal.surge;
                smokeColor = AquaPal.bauxiteLightTone;
                sparkColor = Pal.sap;
                waveStroke = 4f;
                waveRad = 7 * 8f;
                waveLife = 20;
                smokeSize = 8;
            }};
            researchCostMultiplier = 0.3f;
        }};
        nickelWall = new AquaWall("nickel-wall") {{
            requirements(Category.defense, with(nickel, 24));
            alwaysUnlocked = true;
            health = 290 * 4;
            size = 2;
            envEnabled |= Env.terrestrial | Env.underwater;
            envDisabled = Env.none;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.nickelDestroy);
            researchCostMultiplier = 0.1f;
        }};
        hugeNickelWall = new AquaWall("huge-nickel-wall") {{
            requirements(Category.defense, with(nickel, 54));
            alwaysUnlocked = true;
            health = 290 * 9;
            size = 3;
            envEnabled |= Env.terrestrial | Env.underwater;
            envDisabled = Env.none;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.nickelDestroy);
            researchCostMultiplier = 0.25f;
        }};
        cupronickelWall = new AquaWall("cupronickel-wall") {{
            requirements(Category.defense, with(cupronickel, 24));
            health = 450 * 4;
            armor = 5;
            size = 2;
            envEnabled |= Env.terrestrial | Env.underwater;
            envDisabled = Env.none;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.cuproDestroy);
            researchCostMultiplier = 0.1f;
        }};
        hugeCupronickelWall = new AquaWall("huge-cupronickel-wall") {{
            requirements(Category.defense, with(cupronickel, 54));
            health = 450 * 9;
            armor = 5;
            size = 3;
            envEnabled |= Env.terrestrial | Env.underwater;
            envDisabled = Env.none;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.cuproDestroy);
            researchCostMultiplier = 0.25f;
        }};
        nickelBarricade = new AquaWall("nickel-barricade") {{
            requirements(Category.defense, with(nickel, 500, silicon, 750, graphite, 300, lead, 200));
            health = 500 * 25;
            armor = 10;
            size = 5;
            envEnabled |= Env.terrestrial | Env.underwater;
            envDisabled = Env.none;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.nickelDestroy);
            researchCostMultiplier = 0.5f;
        }};
        cupronickelBarricade = new AquaWall("cupronickel-barricade"){{
            requirements(Category.defense, with(cupronickel, 1000, metaglass, 500, silicon, 900));
            health = 425 * 25;//Less efficient but higher armor
            armor = 20;
            size = 6;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.cuproDestroy);
            researchCostMultiplier = 0.5f;
        }};
        aluminumWall = new AquaWall("aluminum-wall") {{
            requirements(Category.defense, with(aluminum, 24));
            health = 600 * 4;
            armor = 4;
            size = 2;
            envEnabled |= Env.terrestrial | Env.underwater;
            envDisabled = Env.none;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.aluminumDestroy);
            researchCostMultiplier = 0.25f;
        }};
        hugeAluminumWall = new AquaWall("huge-aluminum-wall") {{
            requirements(Category.defense, with(aluminum, 54));
            health = 600 * 9;
            armor = 4;
            size = 3;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.aluminumDestroy);
            envEnabled |= Env.terrestrial | Env.underwater;
            envDisabled = Env.none;
            researchCostMultiplier = 0.25f;
        }};
        polymerWall = new AquaWall("polymer-wall") {{
            requirements(Category.defense, with(polymer, 24));
            insulated = true;
            absorbLasers = true;
            health = 200 * 4;
            armor = 6;
            size = 2;
            flammabilityScale = 2;
            chanceDeflect = 0.1f;
            envEnabled |= Env.terrestrial | Env.underwater;
            envDisabled = Env.none;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.polymerDestroy);
            researchCostMultiplier = 0.1f;
        }};
        hugePolymerWall = new AquaWall("huge-polymer-wall") {{
            requirements(Category.defense, with(polymer, 54));
            insulated = true;
            absorbLasers = true;
            health = 200 * 9;
            armor = 6;
            size = 3;
            flammabilityScale = 2;
            chanceDeflect = 0.1f;
            envEnabled |= Env.terrestrial | Env.underwater;
            envDisabled = Env.none;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.polymerDestroy);
            researchCostMultiplier = 0.25f;
        }};
        steelWall = new AquaWall("steel-wall") {{
            requirements(Category.defense, with(steel, 24));
            health = 1000 * 4;
            armor = 12;
            size = 2;
            envEnabled |= Env.terrestrial | Env.underwater;
            envDisabled = Env.none;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.steelDestroy);
            researchCostMultiplier = 0.1f;
        }};
        hugeSteelWall = new AquaWall("huge-steel-wall") {{
            requirements(Category.defense, with(steel, 54));
            health = 1000 * 9;
            armor = 12;
            size = 3;
            envEnabled |= Env.terrestrial | Env.underwater;
            envDisabled = Env.none;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.steelDestroy);
            researchCostMultiplier = 0.25f;
        }};
        ferrosilconWall = new AquaWall("ferrosilicon-wall") {{
            requirements(Category.defense, with(ferrosilicon, 24));
            health = 800 * 4;
            armor = 8;
            size = 2;
            envEnabled |= Env.terrestrial | Env.underwater;
            envDisabled = Env.none;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.ferroDestroy);
            researchCostMultiplier = 0.25f;
        }};
        hugeFerrosiliconWall = new AquaWall("huge-ferrosilicon-wall") {{
            requirements(Category.defense, with(ferrosilicon, 54));
            health = 800 * 9;
            armor = 8;
            size = 3;
            envEnabled |= Env.terrestrial | Env.underwater;
            envDisabled = Env.none;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.ferroDestroy);
            researchCostMultiplier = 0.25f;
        }};
        chalkalloyWall = new Wall("chalkalloy-wall"){{
            shownPlanets.addAll(Planets.serpulo, fakeSerpulo);
            requirements(Category.defense, with(chalkalloy, 6));
            health = 110 * 4;
        }};
        chalkalloyWallLarge = new Wall("chalkalloy-wall-large"){{
            shownPlanets.addAll(Planets.serpulo, fakeSerpulo);
            requirements(Category.defense, ItemStack.mult(chalkalloyWall.requirements, 4));
            health = 110 * 4 * 4;
            size = 2;
        }};

        ferricWall = new Wall("ferric-wall"){{
            shownPlanets.addAll(Planets.serpulo, fakeSerpulo);
            requirements(Category.defense, with(ferricMatter, 6));
            health = 160 * 4;
            armor = 2;
        }};
        ferricWallLarge = new Wall("ferric-wall-large"){{
            shownPlanets.addAll(Planets.serpulo, fakeSerpulo);
            requirements(Category.defense, ItemStack.mult(ferricWall.requirements, 4));
            health = 160 * 4*4;
            size = 2;
            armor = 2;
        }};
        invarWall = new Wall("invar-wall"){{
            shownPlanets.addAll(Planets.serpulo, fakeSerpulo);
            requirements(Category.defense, with(invar, 6));
            health = 250 * 4;
            armor = 5;
        }};
        invarWallLarge = new Wall("invar-wall-large"){{
            shownPlanets.addAll(Planets.serpulo, fakeSerpulo);
            requirements(Category.defense, ItemStack.mult(invarWall.requirements, 4));
            health = 250 * 4*4;
            size = 2;
            armor = 5;
        }};
        largeForceProjector = new ForceProjector("large-force-projector"){{
            shownPlanets.addAll(Planets.serpulo, fakeSerpulo);
            requirements(Category.effect, ItemStack.mult(forceProjector.requirements, 4));
            size = 5;
            phaseRadiusBoost = 120f;
            radius = 240;
            shieldHealth = 2450f;
            cooldownNormal = 5.8f;
            sides = 12;
            cooldownLiquid = 6.0f;
            cooldownBrokenBase = 3.5f;
            phaseShieldBoost = 1500;
            coolantConsumption = 60;
            itemConsumer = consumeItem(Items.phaseFabric).boost();
            consumePower(25f);
        }};
        diminutionProjector = new StatusProjector("diminution-projector"){{
            requirements(Category.effect, ItemStack.with(silicon, 250, chalkalloy, 200, invar, 150));
            size = 3;
            effect = AquaStatuses.diminished;
            consumePower(7);
        }};
        RecoveryProjector = new StatusProjector("recovery-projector"){{
            requirements(Category.effect, ItemStack.with(ferricMatter, 250, silicon, 300, concrete , 200));
            size = 2;
            effect =  AquaStatuses.recovery;
            reload = 240;
            applyEnemy = false;
            applyEffect = AquaFx.recovery;
            shootEffect = AquaFx.recoveryRing;
            statusTime = 120;
            range = 120;
            consumeLiquid(ammonia, 1);
            consumePower(2);
        }};
        thoriumCube = new RadioactiveBlock("thorium-cube"){{
            requirements(Category.defense, ItemStack.with(thorium, 60));
            size = 1;
        }};
        forceGenerator = new ForceGenerator("force-generator"){{
            requirements(Category.effect, ItemStack.with(silicon, 250, copper, 1000, metaglass, 200));
            size = 3;
            squareSprite = false;
            consumeLiquid(Liquids.water, 5);
            consumePower(4);
            shieldHealth = 1500;
            cooldownBrokenBase = 2f;
            cooldownNormal = 0.5f;
            rotateBoostAmount = 45;
            itemCapacity = 20;
            phaseRadiusBoost = 80* Mathf.sqrt(2);
            itemConsumer = consumeItem(minium, 4).boost();
            phaseUseTime = 120;
            radius = 200;
            sides = 4;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.factoryDestroy);
            shieldBreakEffect = new MultiEffect(
                    new Effect(45, e -> {
                        color(e.color);
                        stroke(3f * e.fout());
                        Lines.poly(e.x, e.y, 4, 180-4*e.time, 0);
                    }),
                    new Effect(40, e -> {
                        color(e.color);
                        stroke(3f * e.fout());
                        Lines.poly(e.x, e.y, 4, 160-4*e.time, 0);
                    }),
                    new Effect(35, e -> {
                        color(e.color);
                        stroke(3f * e.fout());
                        Lines.poly(e.x, e.y, 4, 140-4*e.time, 0);
                    }));
            forceShrinkEffect = new Effect(50, e -> {
                            color(e.color);
                            stroke(3f * e.fout());
                            Lines.poly(e.x, e.y, 4, 150-3*e.time, 0);
                        });
        }};


    }
}
