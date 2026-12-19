package aquarion.content.blocks;

import aquarion.content.AquaCategories;
import aquarion.content.AquaSounds;
import aquarion.world.blocks.power.*;
import aquarion.world.drawers.*;
import aquarion.world.graphics.AquaFx;
import arc.func.Cons;
import arc.graphics.Color;
import arc.struct.Seq;
import mindustry.content.Fx;
import mindustry.ctype.UnlockableContent;
import mindustry.entities.effect.MultiEffect;
import mindustry.gen.Sounds;
import mindustry.type.Category;
import mindustry.type.ItemStack;
import mindustry.type.LiquidStack;
import mindustry.world.Block;
import mindustry.world.blocks.power.*;
import mindustry.world.draw.*;
import mindustry.world.meta.BuildVisibility;
import mindustry.world.meta.Env;

import static aquarion.content.AquaItems.*;
import static aquarion.content.AquaLiquids.*;
import static aquarion.content.AquaPlanets.*;
import static aquarion.world.graphics.Renderer.Layer.heat;
import static mindustry.content.Items.*;
import static mindustry.content.Liquids.*;
import static mindustry.type.ItemStack.with;

public class PowerBlocks {
    public static Block ejector;
    public static Block lightningRod;
    public static Block miniumReactor, singularityReactor, advSolarGen, leadBurner, petroleumEngine, heatExchanger,transpositionTower, energyBank, transformer,smallTurbine, turbineDynamo, solarGenerator, hydroxideReactor, heatEngine, pylon, outlet, capacitorBank, ionBattery, radiator, compressor, fumeEngine;

    public static <T extends UnlockableContent> void overwrite(UnlockableContent target, Cons<T> setter) {
        setter.get((T) target);
    }

    public static void loadContent() {
        lightningRod = new LightningRod("lightning-rod"){{
            requirements(Category.power, with(copper, 120, lead, 100, silicon, 80));
            size = 2;
            health = 2000;
            insulated = true;
            envDisabled |= Env.underwater;
        }};
        solarGenerator = new SolarGenerator("solar-generator") {{
            requirements(Category.power, with(lead, 150, nickel, 150, silicon, 200));
            size = 4;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.factoryDestroy);
            insulated = true;
            explosionDamage = 640;
            explosionRadius = 5;
            powerProduction = 2.75f;
            baseExplosiveness = 1;//funny
            envDisabled |= Env.underwater;
            drawer = new DrawMulti(new DrawBlockShadow(), new DrawDefault(), new DrawGlowRegion() {{
                glowIntensity = 0.7f;
                glowScale = 12;
                alpha = 0.4f;
                color = Color.valueOf("f5c5aa");
            }});
        }};
        advSolarGen = new StormGenerator("advanced-solar-generator") {{
            requirements(Category.power, with(cupronickel, 250, lead, 400, silicon, 200, metaglass, 200, graphite, 125));
            size = 6;
            insulated = true;
            explosionDamage = 640;
            explosionRadius = 5;
            powerProduction = 5f;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.factoryDestroy);
            baseExplosiveness = 2;//funnier
            envDisabled |= Env.underwater;
        }};




        leadBurner = new GenericGenerator("lead-burner"){{
            requirements(Category.power, with(lead, 70, copper, 80));
            consumeLiquid(air, 1/3f);
            consumeItem(lead, 1);
            itemDuration = 60;
            liquidCapacity = 20;
            powerProduction = 1.5f;
            conductivePower = false;
            ambientSound = AquaSounds.machine5;
            ambientSoundVolume = 0.02f;
            insulated = true;
            size = 2;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.factoryDestroy);
            squareSprite = false;

            outputItem = new ItemStack(minium, 1);
            drawer = new DrawMulti(new DrawBlockShadow(), new DrawDefault(), new DrawLiquidTile(air, 2), new DrawBlurFadeRegion("-rotator", 2), new DrawRegion("-top"));
        }};
        hydroxideReactor = new HeaterGenerator("hydroxide-reactor") {{
            requirements(Category.power, with(ferricMatter, 500, silicon, 1200, copper, 900, graphite, 500));
            size = 7;
            squareSprite = false;
            outputLiquid = new LiquidStack(hydrogen, 2);
            heatOutput = 35;
            researchCostMultiplier = 0.1f;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.factoryDestroy);
            liquidCapacity = 1200;
            ambientSound = AquaSounds.derrick;
            ambientSoundVolume = 0.06f;
            insulated = true;
            conductivePower = false;
            powerProduction = 25;
            consumeLiquids(LiquidStack.with(hydroxide, 8.5, water, 4.25));
            insulated = true;
            generateEffectRange = 7 * 8 / 2f;
            generateEffect = new MultiEffect(
                    Fx.steam,
                    Fx.mineSmall,
                    AquaFx.hydroxideReactorGenerate
            );
            drawer = new DrawMulti(new DrawBlockShadow(), new DrawRegion("-bottom"), new DrawLiquidTile(hydroxide) {{
                alpha = 0.8f;
                padTop = 6;
                padLeft = padBottom = padRight = 4;
            }}, new DrawLiquidTile(water) {{
                alpha = 0.8f;
                padBottom = 6;
                padLeft = padTop = padRight = 4;
            }}, new DrawDefault(), new DrawHeatOutput(), new DrawGlowRegion() {{
                layer = heat;
                glowIntensity = 0.7f;
                glowScale = 9;
                alpha = 0.4f;
                color = Color.valueOf("f5c5aa");
            }}, new DrawGlowRegion("-glow1") {{
                layer = heat;
                glowIntensity = 0.9f;
                glowScale = 8;
                alpha = 0.3f;
                color = Color.valueOf("f5c5aa");
            }}, new DrawGlowRegion("-glow2") {{
                layer = heat;
                glowIntensity = 0.6f;
                glowScale = 10;
                alpha = 0.5f;
                color = Color.valueOf("f5c5aa");
            }});
        }};
        miniumReactor = new GenericGenerator("minium-reactor") {{
            requirements(Category.power, with(graphite, 400, metaglass, 500, silicon, 700, copper, 500));
            size = 4;
            squareSprite = false;
            insulated = true;
            conductivePower = false;
            generateEffect = AquaFx.hydroxideReactorGenerate;
            itemCapacity = 25;
            generateEffectRange = 12 / 4f;
            powerProduction = 25;
            liquidCapacity = 1200;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.factoryDestroy);
            itemDuration = 120;
            effectChance = 0.09f;
            consumeItems(ItemStack.with(minium, 10, brimstone, 10));
            outputLiquid = new LiquidStack(vitriol, 1);
            outputItem = new ItemStack(lead, 10);
            consumeLiquids(LiquidStack.with(haze, 8.5f ,water, 10));
            drawer = new DrawMulti(new DrawDefault(), new DrawRegion("-top"));
        }};
        smallTurbine = new ConsumeGenerator("small-turbine") {{
            requirements(Category.power, with(copper, 800, graphite, 250, silicon, 600));
            consumeLiquid(haze, 4f);
            powerProduction = 8.5f;
            insulated = true;
            liquidCapacity = 1500;
            generateEffectRange = 4.5f / 4f;
            effectChance = 0.09f;
            generateEffect = Fx.steam;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.factoryDestroy);
            ambientSound = AquaSounds.machine7;
            ambientSoundVolume = 0.05f;
            size = 4;
            squareSprite = false;
            drawer = new DrawMulti(new DrawBlockShadow(), new DrawRegion("-bottom"), new DrawRegion("-fan"){{
                spinSprite = true;
                rotateSpeed = 6;
            }}, new DrawRegion("-fan"){{
                spinSprite = true;
                rotateSpeed = -6;
                rotation = 22.5f;
            }}, new DrawParticles() {{
                color = Color.gray;
                alpha = 0.2f;
                particleRad = 3.5f * 4f;
                particleSize = 4;
            }}, new DrawBlurSpin("-fan", 12), new DrawParticles() {{
                color = Color.white;
                alpha = 0.5f;
                particleRad = 3f * 4f;
                particleSize = 3.5f;
            }}, new DrawDefault());
        }};
        turbineDynamo = new ConsumeGenerator("turbine-dynamo") {{
            requirements(Category.power, with(lead, 1500, metaglass, 1200, cupronickel, 1200, graphite, 400));
            size = 10;
            squareSprite = false;
            effectChance = 0.09f;
            generateEffect = AquaFx.turbineGenerate;
            generateEffectRange = 12 / 4f;
            ambientSound = AquaSounds.machine7;
            ambientSoundVolume = 0.12f;
            liquidCapacity = 2000;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.factoryDestroy);
            insulated = true;
            powerProduction = 155;
            consumeLiquid(haze, 34);
            drawer = new DrawMulti(new DrawBlockShadow(), new DrawRegion("-bottom"), new DrawOffsetBlurSpin("-fan", 6), new DrawOffsetBlurSpin("-fan", 4), new DrawOffsetBlurSpin("-fan", 2), new DrawLiquidTile(haze, 7) {{
                alpha = 0.6f;
            }}, new DrawRegion("-mid"), new DrawRadialEngine() {{
                radius = 7;
                rodLength = 20;
                pistonCount = 6;
                speed = 0.08f;
            }}, new DrawRegion("-coggers") {{
                rotateSpeed = 1.2f;
                spinSprite = true;
                x = -70 / 4f;
                y = -60 / 4f;
            }}, new DrawRegion("-coggers") {{
                rotateSpeed = 1.2f;
                spinSprite = true;
                x = -20 / 4f;
                y = 60 / 4f;
                rotation = 45;
            }}, new DrawParticles() {{
                color = Color.gray;
                alpha = 0.2f;
                particleRad = 5 * 7f;
                particleSize = 8;
                poly = true;
                sides = 8;
            }}, new DrawWheel() {{
                width = 63 / 4f;
                height = 74 / 4f;
                rotation = -45;
                rotationSpeed = 1.2f;
                suffix = "-tick";
                x = -110 / 4f;
                y = 110 / 4f;
                wheelColors = new Color[]{
                        //I should set this as a Pallete or smth
                        Color.valueOf("8da6ab"),
                        Color.valueOf("333f4b"),
                        Color.valueOf("0f151b")
                };
            }}, new DrawWheel() {{
                width = 70 / 4f;
                height = 60 / 4f;
                rotation = -45;
                rotationSpeed = -1.2f;
                suffix = "-tick";
                x = -110 / 4f;
                y = 110 / 4f;
                wheelColors = new Color[]{
                        //I should set this as a Pallete or smth
                        Color.valueOf("8da6ab"),
                        Color.valueOf("333f4b"),
                        Color.valueOf("0f151b")
                };
            }}, new DrawWheel() {{
                width = 160 / 4f;
                height = 30 / 4f;
                rotation = -45;
                rotationSpeed = 1.3f;
                suffix = "-tick";
                x = -60 / 4f;
                y = 60 / 4f;
                wheelColors = new Color[]{
                        //I should set this as a Pallete or smth
                        Color.valueOf("8da6ab"),
                        Color.valueOf("333f4b"),
                        Color.valueOf("0f151b")
                };
            }}, new DrawWheel() {{
                width = 90 / 4f;
                height = 48 / 4f;
                rotation = -45;
                rotationSpeed = 1.2f;
                suffix = "-tick";
                x = -80 / 4f;
                y = 80 / 4f;
                wheelColors = new Color[]{
                        //I should set this as a Pallete or smth
                        Color.valueOf("8da6ab"),
                        Color.valueOf("333f4b"),
                        Color.valueOf("0f151b")
                };
            }}, new DrawDefault(), new DrawLiquidTile(haze) {{
                padTop = 135 / 4f;
                padBottom = 130 / 4f;
                padLeft = 130 / 4f;
                padRight = 135 / 4f;
            }}, new DrawRegion("-top"));
        }};
        petroleumEngine = new ConsumeGenerator("petroleum-engine") {
            {
                requirements(Category.power, with(polymer, 1500, aluminum, 2000, ferrosilicon, 400, metaglass, 2000, silicon, 2500));
                size = 8;
                squareSprite = false;
                insulated = true;
                liquidCapacity = 3000;
                warmupSpeed = 0.002f;
                ambientSound = AquaSounds.engine1;
                ambientSoundVolume = 0.1f;
                destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.factoryDestroy);
                consumeLiquids(LiquidStack.with(petroleum, 24, oxygen, 12));
                outputLiquid = new LiquidStack(water, 12);
                powerProduction = 360;
                baseExplosiveness = 20;
                explosionShake = 100;
                explosionPuddles = 70;
                explosionPuddleLiquid = petroleum;
                explosionPuddleRange = 350;
                explosionShakeDuration = 240;
                explosionRadius = 190;
                explosionDamage = 7000;
                generateEffect = new MultiEffect(
                        Fx.steam,
                        Fx.mineSmall
                );
                float[][] spots = new float[][]{
                        {-160f/2f/4f, 96/2f/4f},{-160f/2f/4f, -96/2f/4f},
                        {160f/2f/4f, 96/2f/4f},{160f/2f/4f, -96/2f/4f},
                        {-60f/2f/4f, 96/2f/4f},{-60f/2f/4f, -96/2f/4f},
                        {60f/2f/4f, 96/2f/4f},{60f/2f/4f, -96/2f/4f}
                };
                Seq<DrawBlock> draws = new Seq<DrawBlock>();
                draws.add(new DrawDefault());
                for(int i = 0; i < 8; i++){{
                    int f = i;
                    draws.add(new DrawSoftParticles(){{
                        x = spots[f][0];
                        y = spots[f][1];
                        alpha = 0.35f;
                        particleRad = 7f;
                        particleSize = 9f;
                        particleLife = 40f;
                        particles = 27;
                    }});
                }};
                for (int i = 0; i < 4; i++) {
                    int f = i;
                    draws.add(new DrawPistonsNew() {{
                        sides = 2;
                        suffix = "-piston" + (f+1);
                        drawIcon = f == 0;
                        sinOffset = (f*10f);
                        angleOffset=90;
                        sinMag = 4.5f;
                        sinScl = 1f;
                        sideOffset = 1;
                    }});
                }
                draws.add(new DrawWheel() {{
                width = 23 / 4f;
                height = 256 / 4f;
                rotationSpeed = 3f;
                suffix = "-tick";
                x = 210/2f / 4f;
                wheelColors = new Color[]{
                        //I should set this as a Pallete or smth
                        Color.valueOf("8da6ab"),
                        Color.valueOf("333f4b"),
                        Color.valueOf("0f151b")
                 };
                }});
                draws.add(new DrawRegion("-top"));
                draws.add(new DrawLiquidTile(petroleum){{
                    padTop = 32/4f;
                    padBottom = 196f/4f;
                    padRight = 102/4f;
                    padLeft = 56/4f;
                }});
                draws.add(new DrawLiquidTile(water){{
                    padTop = 93/4f;
                    padBottom = 97/4f;
                    padRight = 18/4f;
                    padLeft = 216/4f;
                }});
                draws.add(new DrawRegion("-topper"));
                draws.add(new DrawGlowRegion() {{
                    glowIntensity = 0.7f;
                    glowScale = 9;
                    alpha = 0.7f;
                    color = Color.valueOf("f5c5aa");
                }});
                drawer = new DrawMulti(){{
                    drawers = draws.toArray(DrawBlock.class);
                }};
            }};
        fumeEngine = new ConsumeGenerator("fume-engine") {{

            requirements(Category.power, with(ferricMatter, 500, aluminum, 800, silicon, 800, copper, 900));
            size = 9;
            researchCostMultiplier = 0.05f;
            insulated = true;
            consumeLiquids(LiquidStack.with(fumes, 30));
            powerProduction = 200;
            liquidCapacity = 5000;
            baseExplosiveness = 10;
            explosionDamage = 2500;
            explosionShake = 5;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.factoryDestroy);
            explosionRadius = 120 / 2;
            squareSprite = false;
            generateEffectRange = 9 * 8 / 2f;
            effectChance = 0.05f;
            generateEffect = new MultiEffect(
                    Fx.steam,
                    Fx.mineSmall
            );
            drawer = new DrawMulti(new DrawBlockShadow(), new DrawRegion("-bottom"), new DrawLiquidTile(fumes, 2), new DrawRegion("-cookie"),
                    //sigh
                    new DrawBetterRegion("-coil") {{
                        spinSprite = true;
                        rotateSpeed = 4;
                        rotation = 11.25f;
                    }}, new DrawBetterRegion("-coil") {{
                spinSprite = true;
                rotateSpeed = 4;
                rotation = 22.25f;
            }}, new DrawBetterRegion("-coil") {{
                spinSprite = true;
                rotateSpeed = 4;
                rotation = 0;
            }}, new DrawBetterRegion("-coil") {{
                spinSprite = true;
                rotateSpeed = 4;
                rotation = 45;
            }}, new DrawBetterRegion("-coil") {{
                spinSprite = true;
                rotateSpeed = 4;
                rotation = 33.75f;
            }}, new DrawBetterRegion("-coil") {{
                spinSprite = true;
                rotateSpeed = 4;
                rotation = 67.5f;
            }}, new DrawBetterRegion("-coil") {{
                spinSprite = true;
                rotateSpeed = 4;
                rotation = 56.25f;
            }}, new DrawBetterRegion("-coil") {{
                spinSprite = true;
                rotateSpeed = 4;
                rotation = 90f;
            }}, new DrawBetterRegion("-coil") {{
                spinSprite = true;
                rotateSpeed = 4;
                rotation = 78.75f;
            }}, new DrawParticles() {{
                reverse = true;
                alpha = 0.4f;
                particleRad = 8 * 2;
                particleSize = 12;
                rotateScl = 1;
                particles = 40;
                color = Color.valueOf("b4a576");
            }}, new DrawParticles() {{
                alpha = 0.4f;
                reverse = true;
                particleRad = 8 * 3;
                particleSize = 8;
                particles = 55;
                rotateScl = 1.5f;
                color = Color.valueOf("98936c");
            }}, new DrawParticles() {{
                reverse = true;
                alpha = 0.4f;
                particleRad = 8 * 4;
                particleSize = 6;
                rotateScl = 2;
                particles = 20;
                color = Color.valueOf("838362");
            }}, new DrawSoftParticles() {{
                particles = 60;
                particleLife = 30;
                particleSize = 8;
                particleRad = 12;
                rotateScl = 3;
            }}, new DrawDefault(), new DrawGlowRegion() {{
                glowIntensity = 0.7f;
                glowScale = 9;
                alpha = 0.7f;
                color = Color.valueOf("f5c5aa");
            }}, new DrawGlowRegion("-glow1") {{
                glowIntensity = 0.9f;
                glowScale = 8;
                alpha = 0.6f;
                color = Color.valueOf("f5c5aa");
            }});
        }};
        pylon = new PowerPylon("pylon") {{
            requirements(Category.power, with(silicon, 15));
            shownPlanets.addAll(fakeErekir, fakeSerpulo, tantros2, qeraltar);
            laserRange = 12;
            maxNodes = 9;
            alwaysUnlocked = true;
            schematicPriority = 8;
        }};
        transpositionTower = new PowerPylon("transposition-tower"){{
            requirements(Category.power, with(silicon, 90, polymer, 40, steel, 5));
            shownPlanets.addAll(fakeErekir, fakeSerpulo, tantros2, qeraltar);
            laserRange = 25;
            maxNodes = 6;
            size = 2;
            alwaysUnlocked = true;
            schematicPriority = 8;
            beamPenetrationIn = 5.5f;
        }};
        outlet = new PowerOutlet("outlet") {{
            requirements(Category.power, with(silicon, 10));
            shownPlanets.addAll(fakeErekir, fakeSerpulo, tantros2, qeraltar);
            rotate = true;
            health = 150;
            rotateDraw = false;
            powerProduction = 1;
            alwaysUnlocked = true;
            regionRotated1 = 1;
            schematicPriority = 9;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.factoryDestroy);
            drawer = new DrawMulti(new DrawDefault(), new DrawSideRegionNew());
        }};
        transformer = new PowerOutlet("transformer") {{
            requirements(Category.power, with(steel, 10, copper, 60, metaglass, 10));
            shownPlanets.addAll(fakeErekir, fakeSerpulo, tantros2, qeraltar);
            rotate = true;
            health = 300;
            rotateDraw = false;
            powerProduction = 3;
            alwaysUnlocked = true;
            regionRotated1 = 1;
            schematicPriority = 9;
            consumeLiquid(ammonia, 1/6f);
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.factoryDestroy);
            drawer = new DrawMulti(new DrawDefault(), new mindustry.world.draw.DrawLiquidTile(ammonia){{alpha = 0.6f;}}, new mindustry.world.draw.DrawRegion("-top"), new DrawSideRegion(), new DrawGlowRegion() {{
                glowIntensity = 0.7f;
                glowScale = 3;
                alpha = 0.4f;
                color = Color.valueOf("f5c5aa");
            }});
        }};

        energyBank = new Battery("energy-bank") {{
            requirements(Category.power, with(copper, 30));
            size = 1;
            insulated = true;
            researchCostMultiplier = 0;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.factoryDestroy);
            consumePowerBuffered(1000);
            drawer = new DrawMulti(new DrawBlockShadow(), new DrawDefault(), new DrawGlowRegion() {{
                glowIntensity = 0.7f;
                glowScale = 3;
                alpha = 0.4f;
                color = Color.valueOf("f5c5aa");
            }});
        }};
        capacitorBank = new Battery("capacitor-bank") {{
            requirements(Category.power, with(copper, 50, silicon, 120, lead, 200));
            size = 4;
            insulated = true;
            consumePowerBuffered(20000);
            drawer = new DrawMulti(new DrawBlockShadow(), new DrawDefault());
        }};
        ionBattery = new Battery("ion-battery") {{
            requirements(Category.power, with(aluminum, 120, silicon, 200, copper, 100));
            size = 3;
            insulated = true;
            researchCostMultiplier = 0;
            consumePowerBuffered(60000);
            drawer = new DrawMulti(new DrawBlockShadow(), new DrawDefault(), new DrawGlowRegion() {{
                glowIntensity = 0.7f;
                glowScale = 9;
                alpha = 0.4f;
                color = Color.valueOf("f5c5aa");
            }});
        }};

        heatEngine = new ThermalGenerator("heat-engine") {{
            requirements(Category.power, with(silicon, 220, lead, 200));
            displayEfficiency = false;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.factoryDestroy);
            insulated = true;
            researchCostMultiplier = 0.05f;
            size = 3;
            squareSprite = false;
            displayEfficiencyScale = 1f / 9f;
            powerProduction = 4 / 9f;
            displayEfficiency = true;
            generateEffect = AquaFx.heatEngineGenerate;
            effectChance = 0.02f;
            floating = true;
            ambientSound = Sounds.loopCircuit;
            ambientSoundVolume = 0.06f;
            outputLiquid = new LiquidStack(slag, 0.125f);
            drawer = new DrawMulti(new DrawBlockShadow(), new DrawDefault(), new DrawGlowRegion() {{
                glowIntensity = 0.7f;
                glowScale = 9;
                alpha = 0.4f;
                color = Color.valueOf("f5c5aa");
            }}, new DrawGlowRegion("-glow1") {{
                glowIntensity = 0.9f;
                glowScale = 8;
                alpha = 0.3f;
                color = Color.valueOf("f5c5aa");
            }});
        }};
        heatExchanger = new HeatGenerator("basic-heat-exchanger") {{
            requirements(AquaCategories.heat, with(silicon, 1500, metaglass, 950, cupronickel, 500));
            powerProduction = 1f;
            maxHeat = 150;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.factoryDestroy);
            size = 8;
            liquidCapacity = 12000;
            consumeLiquid(water, 17f);
            outputLiquid = new LiquidStack(haze, 17f);
            explodeOnFull = true;
            squareSprite = false;
            insulated = true;
            unstableSpeed = 0.0001f;
            flashSpeed = 10;
            effect = AquaFx.heatEngineGenerate;
            generateEffectRange = this.size * 8/2f;
            warmupSpeed = 0.0001f;
            drawer = new DrawMulti(new DrawBlockShadow(),new DrawRegion("-bottom"), new DrawLiquidTile(water, 4), new DrawOrbitRegions("-weeeeee", 24, 24f, 3f){{
                spinSprite = true;
                rotateSpeed = -1.5f;
            }}, new DrawRadialEngine(){{
                pistonCount = 3;
                radius = 5;
                speed = 0.25f;
                rodLength = 15;
            }}, new DrawLiquidTile(water, 4){{alpha = 0.4f;}}, new DrawRegion("-mid"), new DrawLiquidTile(haze, 4), new DrawAdvancedPistons(){{
                    angleOffset = 0;
                suffix = "-pistone";
                    sinMag = 2.5f;
                    sides = 1;
            }}, new DrawDefault(), new DrawHeatInputBitmask("-heats"));
        }};
        ejector = new SingularityEjector("core-ejector"){{
            requirements(Category.effect, with(silicon, 300, lead, 200));
            size = 3;
        }};
        singularityReactor = new VoidGenerator("singularity-reactor"){{
            requirements(Category.power, with(silicon, 1200, lead, 500));
            size = 9;
            buildVisibility = BuildVisibility.sandboxOnly;
            category = Category.power;
            destroyEffect = new MultiEffect(Fx.dynamicExplosion, AquaFx.factoryDestroy);
            maxHeat = 700f;
            overloadInput = 600;
            baseExplosiveness = 2;
            heatPerItem = 75f;
            drawer = new DrawMulti(new DrawDefault(), new DrawParticles() {{
                color = Color.white;
                alpha = 0.7f;
                particles = 60;
                reverse = false;
                particleRad = 7 * 8f;
                particleSize = 10;
                poly = false;
            }}, new DrawParticles() {{
                color = Color.white;
                alpha = 0.8f;
                particles = 30;
                particleLife = 120;
                reverse = false;
                particleRad = 5 * 8f;
                particleSize = 11;
                poly = false;
            }});
        }};
    }
}
