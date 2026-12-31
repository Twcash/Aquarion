package aquarion.content.blocks;

import aquarion.content.AquaAttributes;
import aquarion.content.AquaItems;
import aquarion.content.AquaLiquids;
import aquarion.content.AquaStatuses;
import aquarion.world.blocks.environment.*;
import aquarion.world.graphics.AquaFx;
import aquarion.world.graphics.AquaShaders;
import arc.func.Cons;
import arc.graphics.Color;
import mindustry.content.*;
import mindustry.ctype.UnlockableContent;
import mindustry.game.Team;
import mindustry.gen.Sounds;
import mindustry.graphics.CacheLayer;
import mindustry.graphics.Layer;
import mindustry.graphics.Pal;
import mindustry.type.Category;
import mindustry.world.Block;
import mindustry.world.blocks.environment.*;
import mindustry.world.meta.Attribute;
import mindustry.world.meta.BuildVisibility;

import static aquarion.content.AquaAttributes.*;
import static aquarion.content.AquaItems.*;
import static aquarion.content.AquaItems.salt;
import static mindustry.content.Blocks.*;
import static mindustry.content.Items.*;
import static mindustry.type.ItemStack.with;
import static mindustry.world.meta.BuildVisibility.sandboxOnly;


public class EnvironmentBlocks {
    public static <T extends UnlockableContent> void overwrite(UnlockableContent target, Cons<T> setter) {
        setter.get((T) target);
    }
    //metal floors
    public static Block metalFloor1, metalFloor2, blueMetalFloor1, metal1, metal2, metal3, metal4, metal5, metal6, metal7, metal8, metal9, metal10, metal11, metal12, metal13, metal14, metal15, metal16, defunctFlooring, floorLight, brokenFloorLight, metalPlates1,
            glassFloor, metalBankFloor, damagedPlates1, damagedPlates2, damagedPlates3, damagedPlated4, plates1, metalPlates, plates2,plates3,plates4, metalGrating,crux1,crux2,crux3,crux4,crux5,crux6,crux7,cruxVent, cruxLight, metalTriangle;
    //metal walls
    public static Block metalWall3, metalWall4, metalWall5, metalWall6, metalWall7, metalWall1, metalWalltwo;
    //malis floors
    public static Block templeFloorOne, templeFloorTwo, templeFloorThree, templeFloorFour, tileableTempleFloorOne, tileableTempleFloorTwo;
    //malis walls
    public static Block tileableTempleWallOne, tileableTempleWallTwo;
    //defunct stuff
    public static Block scrapWall, crasindFloor, loam, siltyLoam, sandyClayLoam, loamySand, clayLoam, silt, sandyLoam, sandyClay, siltyClayLoam, siltyClay,
            CrasseCoral;
    //deconstructible plants and rocks and stuff (except defunct stuff)
    public static Block relBlossom, bramble, brulrFern, largeTranticaBush, tyrqPod, bigTyrqPod, scrap1,scrap2,scrap3, varcaudStalk, eseLillypad, deadVarcaudStalk, stoneRock, largeStoneRock, hugeStoneRock, massiveStoneRock, basaltRock, largeBasaltRock,
            hugeBasaltRock, massiveBasaltRock, shaleChunk, largeShaleChunk, crasindtree, parzilPine, elderParzil;
    //boulders and other such stuff
    public static Block calciteBoulder, azuriteProp, ksaRoot, okelBush, cupriteChunks, herylBush, parzilSprig, crasindSprout, kolFern, pinkSaltBoulder,cupriteBoulder, adreSprig, blueSandBoulder, brecciaBoulder, chertBoulder, arsenideBoulder,
            feldsparBoulder, gabbroBoulder, ultrafamicBoulder, fluoriteBoulder;
    //the large wall ore thingys and other tall blocks
    public static Block andesiteExtrusions, CrystalGalena, basaltBluff, towaniteCluster, azuriteLarge, pinkSaltCrystals, bewCoral, yulrCoral, tranticaBush, regoubloom, pillarCoral, loteasCoral, songCoral;
    //overlays
    public static Block scrapChunks, scorche, crasindLitter, sparseSnow;
    public static Block checkpoint;
    //floors
    public static Block  tranticaOvergrownFloor, smoothBrecciaFloor, arsenideFloor, arsenideLayers, chertFloor, algal_carpet, coral_floor, cupriteFloor, feldspar, ferric_extrusions,
            gabbro_extrusions, gabbro, petroleumFloor, petroleumSeep, rubble, roughFeldspar, feldsparPebbles, feldsparRubble, smoothFeldspar, phylite_floor, slate, ultrafamicFloor, brimstoneFloor,
            boricFloor, pinkSaltFloor, pinkSaltFlats, smoothPinkSaltFloor, boricFloorDense, andesite, basaltPlates, ultrafamicPlates, chertPlates, greenCoralFloor, BlueCoralFloor, redCoralFloor, fluoriteFloor,
            andesiteLayers, basaltSpikes, basaltHolePlates, blueSandFLoor, redSandFloor, brecciaFloor, soil, fertileSoil, nickelFloor,calciteFloor, scrapFloor, andesiteRubble, qusGrass, clay, leafLitter, leafLitterDense, denseStone, stonePores, packedSnow;
    //liquids
    public static Block clearWaterFloor, blueSandWater, iceWater, brine_liquid, shallowBrine, wetRocks, shallowSlag, shallowYellowstoneSlag, shallowSlagPlates, shallowLava, deepHalidicWater;
    // ores
    public static Block oreNickelWall, oreCalcite, oreRadium, oreUranium, orePitchblende, oreNickel, oreBauxite, oreAluminum, oreSilicon, acuminiteOre, ferricOre, serpentineOre, miniumOre, pentlanditeOre, fluoriteOre, haliteOre;
    //walls
    public static Block blueSandWall,brimstoneWall,calciteWall,redSandWall, brecciaWall, ultrafamicWall, exposedSerpentine,crasindWall, fluoriteWall, fluoriteChunk, cupriteWall, pinkSaltWall, boricWall, arsenideWall, chertWall, chertOutcrop, feldsparOutcrop, algalBloom, algalWall, bloom,
            blueCoralWall, redCoralWall, greenCoralWall, feldsparWall, gabbroWall, tranticaOvergrownWall, basaltOutcrop;
    //vents and such
    public static Block brimstoneVent, geothermal_vent, feldspar_vent, shaleVent, gabbro_vent, andesiteVent, metalVent, brimstoneGeyser;

    public static void loadContent() {
        //TODO fix the blend group
        qusGrass = new Floor("qus-grass", 6){{
            attributes.set(fertility, 1);
            itemDrop = sporePod;
        }};
        algal_carpet = new Floor("algal-carpet", 5) {{
            attributes.set(fertility, 1.5f);
        }};
        rubble = new Floor("rubble"){{
            variants = 3;
        }};
        shallowBrine = new Floor("shallow-brine") {{
            speedMultiplier = 0.5f;
            variants = 0;
            shallow = true;
            liquidDrop = AquaLiquids.brine;
            liquidMultiplier = 1f;
            isLiquid = true;
            drownTime = 6000;
            cacheLayer = AquaShaders.brineLayer;;
            albedo = 1f;
            supportsOverlay = true;
        }};
        brine_liquid = new Floor("brine-liquid") {{
            speedMultiplier = 0.4f;
            variants = 0;
            liquidDrop = AquaLiquids.brine;
            liquidMultiplier = 1.1f;
            isLiquid = true;
            drownTime = 6000;
            cacheLayer = AquaShaders.brineLayer;;
            albedo = 1f;
            supportsOverlay = true;
        }};
        shallowSlag = new Floor("shallow-slag") {{
            speedMultiplier = 0.25f;
            liquidDrop = Liquids.slag;
            liquidMultiplier = 0.5f;
            isLiquid = true;
            status = StatusEffects.burning;
            attributes.set(Attribute.heat, 0.8f);
            cacheLayer =  AquaShaders.sslagLayer2;
            variants = 5;
            drawEdgeOut = false;
            drawEdgeIn = true;
            emitLight = true;
            lightRadius = 40f;
            lightColor = Color.orange.cpy().a(0.38f);
            obstructsLight = true;
            forceDrawLight = true;
            attributes.set(fertility, -5f);
        }};
        shallowYellowstoneSlag = new Floor("shallow-yellowstone-slag") {{
            speedMultiplier = 0.25f;
            liquidDrop = Liquids.slag;
            liquidMultiplier = 0.5f;
            isLiquid = true;
            status = StatusEffects.burning;
            attributes.set(Attribute.heat, 0.8f);
            cacheLayer =  AquaShaders.sslagLayer2;
            emitLight = true;
            lightRadius = 40f;
            lightColor = Color.orange.cpy().a(0.38f);
            obstructsLight = true;
            forceDrawLight = true;
            variants = 3;
            drawEdgeIn = true;
            attributes.set(fertility, -5f);
        }};
        shallowSlagPlates = new AquaTiledFloor("shallow-slag-plates") {{
            speedMultiplier = 0.1f;
            tilingVariants = 2;
            tilingSize = 4;
            liquidDrop = Liquids.slag;
            liquidMultiplier = 0.5f;
            isLiquid = true;
            status = StatusEffects.burning;
            attributes.set(Attribute.heat, 0.8f);
            supportsOverlay = true;
            overlayAlpha = 1;
            cacheLayer =  AquaShaders.sslagLayer2;
            emitLight = true;
            lightRadius = 40f;
            lightColor = Color.orange.cpy().a(0.38f);
            obstructsLight = true;
            forceDrawLight = true;
            drawEdgeIn = true;
            attributes.set(fertility, -5f);
        }};
        /*aquaslag = new Floor("aquaslag"){{
            drownTime = 230f;
            status = StatusEffects.melting;
            statusDuration = 240f;
            speedMultiplier = 0.19f;
            variants = 0;
            liquidDrop = Liquids.slag;
            isLiquid = true;
            cacheLayer = CacheLayer.slag;
            attributes.set(Attribute.heat, 0.85f);
            emitLight = true;
            lightRadius = 40f;
            lightColor = Color.orange.cpy().a(0.38f);
            forceDrawLight = true;
            drawEdgeOut = drawEdgeIn = true;
            supportsOverlay = true;
            overlayAlpha = 1;
        }};*/
        wetRocks = new Floor("wet-rocks") {{
            speedMultiplier = 0.1f;
            variants = 0;
            liquidDrop = Liquids.water;
            liquidMultiplier = 0.5f;
            isLiquid = true;
            status = StatusEffects.wet;
            attributes.set(Attribute.water, 1.1f);
            cacheLayer = AquaShaders.wetUnderLayer;
            drawEdgeIn = true;
            drawEdgeOut = false;
        }};
        deepHalidicWater = new Floor("deep-halidic-water") {{
            isLiquid = true;
            isDeep();
            speedMultiplier = 0.5f;
            variants = 0;
            liquidDrop = AquaLiquids.halideWater;
            liquidMultiplier = 1f;
            drownTime = 600;
            cacheLayer = CacheLayer.water;
            albedo = 0.5f;
            supportsOverlay = true;

        }};
        ultrafamicFloor = new Floor("ultrafamic-floor", 3) {{
            wall = ultrafamicWall;
        }};
        ultrafamicPlates = new Floor("ultrafamic-plates", 6) {{
            wall = ultrafamicWall;
            blendGroup = ultrafamicFloor;
        }};
        boricFloor = new Floor("boric-floor", 4) {{
            wall = boricWall;
            attributes.set(fertility, -5f);
        }};
        boricFloorDense = new Floor("boric-floor-dense", 4) {{
            wall = boricWall;
            attributes.set(fertility, -5f);
        }};
        petroleumSeep = new Floor("petroleum-seep", 3){{
            liquidDrop = AquaLiquids.petroleum;
            liquidMultiplier = 0.25f;
            speedMultiplier = 0.75f;
            attributes.set(fertility, -5f);
        }};
        petroleumFloor = new Floor("liquid-petroleum", 0){{
            liquidDrop = AquaLiquids.petroleum;
            cacheLayer = CacheLayer.tar;
            isLiquid = true;
            drownTime = 600f;
            speedMultiplier = 0.1f;
        }};
        denseStone = new Floor("dense-stone", 8);
        stonePores = new Floor("stone-pores", 6);
        clay = new Floor("clay", 4);
        clayLoam = new Floor("clay-loam", 3);
        siltyClay = new Floor("silty-clay", 3);
        sandyClay = new Floor("sandy-clay", 3);
        sandyLoam = new Floor("sandy-loam", 3);
        siltyClayLoam = new Floor("silty-clay-loam", 3);
        sandyClayLoam = new Floor("sandy-clay-loam", 3);
        loamySand = new Floor("loamy-sand", 3);
        siltyLoam = new Floor("silty-loam", 3);
        silt = new Floor("silt", 3);
        loam = new Floor("loam", 3);

        nickelFloor = new AquaFloor("nickel-floor", 3) {{
          itemDrop = AquaItems.nickel;
          itemDropMultiplier = 1.5f;
        }};
        ferricStone.attributes.set(iron, 0.8f);
        ferric_extrusions = new Floor("ferric-extrusions", 2) {{
            attributes.set(iron, 1.5f);
        }};
        feldsparRubble = new AquaTiledFloor("feldspar-rubble") {{
            tilingVariants = 2;
            tilingSize = 4;
            attributes.set(iron, 2f);
        }};
        feldsparPebbles = new OverlayFloor("feldspar-pebbles") {{
            variants = 4;
        }};
        roughFeldspar = new Floor("rough-feldspar", 4) {{
            wall = feldsparWall;
            attributes.set(iron, 0.75f);
        }};
        feldspar = new Floor("feldspar-floor", 5) {{
            wall = feldsparWall;
            attributes.set(iron, 1f);

        }};
        smoothFeldspar = new Floor("smooth-feldspar", 6) {{
            wall = feldsparWall;
            attributes.set(iron, 1.3f);
        }};
        overwrite(arkyicVent, (SteamVent s) -> s.effect = AquaFx.vent1);
        overwrite(basaltVent, (SteamVent s) -> s.effect = AquaFx.vent1);
        overwrite(basaltVent, (SteamVent s) -> s.attributes.set(metamorphic, 0.4f));
        overwrite(carbonVent, (SteamVent s) -> s.effect = AquaFx.vent1);
        overwrite(stoneVent, (SteamVent s) -> s.effect = AquaFx.vent1);
        overwrite(rhyoliteVent, (SteamVent s) -> s.effect = AquaFx.vent1);
        overwrite(crystallineVent, (SteamVent s) -> s.effect = AquaFx.vent1);
        overwrite(yellowStoneVent, (SteamVent s) -> s.effect = AquaFx.vent1);
        overwrite(redStoneVent, (SteamVent s) -> s.effect = AquaFx.vent1);
        overwrite(shale, (Floor s) -> s.attributes.set(metamorphic, 1f));
        overwrite(Blocks.salt, (Floor s) -> s.attributes.set(fertility, -5f));
        overwrite(stoneWall, (StaticWall s) -> s.attributes.set(dolomite, 1f));
        overwrite(hotrock, (Floor s) -> s.attributes.set(fertility, -5f));
        overwrite(magmarock, (Floor s) -> s.attributes.set(fertility, -5f));
        overwrite(carbonStone, (Floor s) -> s.attributes.set(metamorphic, 1.5f));
        overwrite(Blocks.sand, (Floor s) -> s.attributes.set(fertility, -0.25f));

        feldspar_vent = new SteamVent("feldspar-vent") {{
            attributes.set(Attribute.steam, 1f);
            variants = 2;
            parent = blendGroup = EnvironmentBlocks.feldspar;
            effectSpacing = 15f;
            effect = AquaFx.vent1;
            attributes.set(iron, 0.8f);
        }};
        Blocks.salt.itemDrop = salt;
        saltWall.itemDrop = salt;
        pinkSaltFlats = new  AquaTiledFloor("pink-salt-flats"){{
            itemDrop = salt;
            tilingVariants = 1;
            tilingSize = 5;
            attributes.set(fertility, -5f);
        }};
        pinkSaltFloor = new Floor("pink-salt", 3){{
            itemDrop = salt;
            attributes.set(fertility, -5f);
        }};
        smoothPinkSaltFloor = new Floor("smooth-pink-salt", 8){{
            itemDrop = salt;
            attributes.set(fertility, -5f);
        }};
        
        andesiteLayers = new Floor("andesite-layers", 4) {{
            wall = daciteWall;
        }};

        andesiteRubble = new Floor("andesite-rubble", 4) {{
            wall = daciteWall;
        }};
        andesite = new Floor("andesite", 4) {{
            wall = daciteWall;
        }};
        andesiteVent = new SteamVent("andesite-vent") {{
            attributes.set(Attribute.steam, 1f);
            variants = 2;
            parent = blendGroup = EnvironmentBlocks.andesiteRubble;
            effectSpacing = 15f;
            effect = AquaFx.vent1;
        }};
        coral_floor = new Floor("coral-floor", 4);
        redCoralFloor = new Floor("redCoral-floor") {{
            variants = 6;
        }};
        BlueCoralFloor = new Floor("blue-coral-floor") {{
            variants = 4;
        }};
        greenCoralFloor = new Floor("green-coral-floor") {{
            variants = 6;
        }};


        gabbro = new Floor("gabbro", 3){{
            attributes.set(metamorphic, 0.5f);
        }};

        gabbro_extrusions = new Floor("gabbro-extrusions", 10){{
            attributes.set(metamorphic, 0.75f);
        }};
        gabbro_vent = new SteamVent("gabbro-vent") {{
            attributes.set(Attribute.steam, 1f);
            parent = blendGroup = EnvironmentBlocks.gabbro_extrusions;
            effectSpacing = 15f;
            variants = 3;
            attributes.set(metamorphic, 2f);
            effect = AquaFx.vent1;
        }};
        brimstoneFloor = new Floor("brimstone-floor", 3) {{
            itemDrop = brimstone;
        }};
        brimstoneGeyser = new EffectTiledFloor("brimstone-geyser",2,5){{
            parent =blendGroup = brimstoneFloor;
            maxEffectSpacing = 60*60f;
            splashDamage = 2;
        }};
        brimstoneVent = new SteamVent("brimstone-vent") {{
            attributes.set(Attribute.steam, 1f);
            parent = blendGroup = brimstoneFloor;
            effectSpacing = 15f;
            variants = 2;
            effect = AquaFx.vent1;
            itemDrop = brimstone;
        }};

        shaleVent = new SteamVent("shale-vent") {{
            attributes.set(Attribute.steam, 1f);
            parent = blendGroup = Blocks.shale;
            effectSpacing = 15f;
            variants = 3;
            effect = AquaFx.vent1;
            attributes.set(metamorphic, 0.8f);
        }};
        fluoriteFloor = new Floor("fluorite-floor", 3){{
            itemDrop = fluorite;
            playerUnmineable = true;
        }};
        cupriteFloor = new Floor("cuprite-floor", 3) {{
            emitLight = true;
            lightRadius = 4;
            lightColor = Color.valueOf("680b5310");
            itemDrop = cuprite;
        }};
        phylite_floor = new Floor("phylite-floor", 2) {{
            wall = shaleWall;
            attributes.set(metamorphic, 1f);

        }};
        slate = new Floor("slate", 3) {{
            wall = shaleWall;
            attributes.set(metamorphic, 1f);
        }};

        exposedSerpentine = new StaticWall("exposed-serpentine") {{
            itemDrop = serpentine;
            variants = 3;
            playerUnmineable = true;
        }};


        sporeMoss.itemDrop = Items.sporePod;
        sporeWall.itemDrop = Items.sporePod;
        sporePine.itemDrop = Items.sporePod;
        moss.itemDrop = Items.sporePod;


        geothermal_vent = new SteamVent("geothermal-vent") {{
                attributes.set(Attribute.steam, 1f);
                parent = blendGroup = Blocks.basalt;
                effectSpacing = 15f;
                variants = 2;
                effect = AquaFx.vent1;
                attributes.set(metamorphic, 0.4f);
            }};
        basaltSpikes = new Floor("basalt-spikes", 4) {{
            wall = duneWall;
            attributes.set(metamorphic, 0.7f);
        }};
        basaltPlates = new AquaTiledFloor("basalt-plates") {{
            tilingVariants = 2;
            tilingSize = 4;
            attributes.set(metamorphic, 0.7f);
        }};
        basaltHolePlates = new AquaTiledFloor("basalt-hole-plates") {{
            tilingVariants = 3;
            tilingSize = 4;
            attributes.set(metamorphic, 0.7f);
        }};
        calciteFloor = new Floor("calcite-floor", 3) {{
            itemDrop = calcium;
            playerUnmineable = true;
        }};
        blueSandFLoor = new Floor("blue-sand-floor", 3) {{
            itemDrop = Items.sand;
            playerUnmineable = true;
        }};
        redSandFloor = new Floor("red-sand-floor", 3) {{
            itemDrop = Items.sand;
            playerUnmineable = true;
            attributes.set(iron, 0.5f);
        }};
        blueSandWater = new Floor("blue-sand-floor-water", 3) {{
            liquidDrop = Liquids.water;
            liquidMultiplier = 0.75f;
            speedMultiplier = 0.8f;
            cacheLayer = CacheLayer.water;
            shallow = true;
            isLiquid = true;
        }};
        iceWater = new Floor("ice-water", 0) {{
            liquidDrop = Liquids.water;
            liquidMultiplier = 0.75f;
            speedMultiplier = 0.7f;
            cacheLayer = CacheLayer.water;
            isLiquid = true;
            shallow = true;
        }};
        clearWaterFloor = new Floor("clear-water-floor", 0) {{
            liquidDrop = Liquids.water;
            liquidMultiplier = 0.5f;
            speedMultiplier = 0.7f;
            cacheLayer = CacheLayer.water;
            isLiquid = true;
            supportsOverlay = true;
            shallow = true;
        }};
        packedSnow = new Floor("packed-snow", 4){{
            speedMultiplier = 0.85f;
            status = AquaStatuses.cold;
            statusDuration = 20;
        }};
        sparseSnow = new OverlayFloor("sparse-snow"){{
            variants = 3;
        }};
        checkpoint = new CheckpointBlock("checkpoint"){{
            buildVisibility = BuildVisibility.editorOnly;
        }};

        arsenideFloor = new Floor("arsenide-floor", 4) {{
            attributes.set(fertility, -5f);
        }};
        arsenideLayers = new Floor("arsenide-layers", 4) {{
            attributes.set(fertility, -5f);
        }};
        chertFloor = new Floor("chert-floor", 4) {{
            attributes.set(metamorphic, 0.2f);
        }};
        chertPlates = new Floor("chert-plates", 4) {{
            attributes.set(metamorphic, 0.2f);
        }};
        brecciaFloor = new Floor("breccia-floor", 4) {{
            attributes.set(iron, 0.25f);
            attributes.set(metamorphic, 0.1f);
        }};
        smoothBrecciaFloor = new Floor("smooth-breccia-floor", 4) {{
            attributes.set(iron, 0.5f);
            attributes.set(metamorphic, 0.2f);
        }};
        soil = new Floor("soil", 3) {{
            attributes.set(AquaAttributes.fertility, 1f);
        }};
        fertileSoil = new Floor("fertile-soil", 3) {{
            attributes.set(AquaAttributes.fertility, 1.25f);
        }};
        overwrite(dirt, (Floor s) -> s.attributes.set(fertility, 0.25f));
        overwrite(mud, (Floor s) -> s.attributes.set(fertility, 0.75f));
        overwrite(grass, (Floor s) -> s.attributes.set(fertility, 1f));
        plates1 = new Floor("plates"){{
            autotile = true;
            drawEdgeIn = drawEdgeOut = false;
            emitLight = true;
            lightRadius = 30f;
            lightColor = Team.crux.color.cpy().a(0.1f);
        }};
        plates2 = new Floor("metal-plates2"){{
            autotile = true;
            drawEdgeIn = drawEdgeOut = false;
        }};
        plates3 = new Floor("metal-plates3"){{
            autotile = true;
            variants = 0;
            drawEdgeIn = drawEdgeOut = false;
        }};
        plates4 = new Floor("plates4"){{
            autotile = true;
            drawEdgeIn = drawEdgeOut = false;
        }};
        damagedPlates1 = new Floor("damaged-metal1"){{
            autotile = true;
            drawEdgeIn = drawEdgeOut = false;
            autotileVariants = 3;
            autotileMidVariants = 6;
        }};
        metalPlates = new TiledFloor("metal-plates", 3, 4){{
            drawEdgeOut = false;
            drawEdgeIn = false;
            clipSize = 600;
        }};
        metalPlates1 = new TiledFloor("metal-plates1", 2, 8){{
            drawEdgeOut = false;
            drawEdgeIn = false;
            clipSize = 3000;

        }};
        metal2 = new TiledFloor("metal-plates5", 2, 3){{
            drawEdgeOut = false;
            drawEdgeIn = false;
            clipSize = 3000;
        }};
        defunctFlooring = new Floor("defunct-flooring"){{
            variants = 0;
            supportsOverlay = true;
            overlayAlpha = 0;
            isLiquid = true;
            walkEffect = AquaFx.none;
        }};
        metalTriangle = new AquaTiledFloor("metal-triangle-tiles"){{
            tilingVariants = 1;
            tilingSize = 2;
        }};
        metal3 = new EffectTiledFloor("metal-heat-sink", 1, 2){{
            drawEdgeOut = false;
            drawEdgeIn = false;
            clipSize = 3000;
            lightRadius = 110;
            emitLight = true;
            lightColor = Pal.turretHeat.cpy().a(0.9f);
            attributes.set(Attribute.heat, 1.25f);
            attributes.set(fertility, -5f);
            status = StatusEffects.melting;
            statusDuration = 10;
            effect = AquaFx.heatEngineGenerate;
            effectSpacing = 120;
        }};
        crux1 = new Floor("crux-floor1", 0);
        crux2 = new Floor("crux-floor2", 0);
        crux3 = new Floor("crux-floor3", 0){{
            drawEdgeOut = false;
        }};
        crux4 = new Floor("crux-floor4", 0);
        crux5 = new Floor("crux-floor5", 0);
        crux6 = new Floor("crux-floor6", 0);
        crux7 = new Floor("crux-floor7", 0){{
            drawEdgeOut = false;
        }};
        cruxLight = new Floor("crux-light", 0){{
            lightRadius = 70;
            emitLight = true;
            drawEdgeIn = drawEdgeOut = false;
            lightColor = Pal.techBlue.cpy().a(0.7f);
        }};
        cruxVent = new SteamVent("crux-vent"){{
            attributes.set(Attribute.steam, 1f);
            variants = 0;
            parent = blendGroup = metalFloor;
            effectSpacing = 15f;
            effect = AquaFx.vent1;
        }};
        metal3 = new TiledFloor("metal-heat-sink-off", 1, 2){{
            drawEdgeOut = false;
            drawEdgeIn = false;
            clipSize = 3000;
        }};
        metal4 = new TiledFloor("metal-light-large", 1, 2){{
            drawEdgeOut = false;
            drawEdgeIn = false;
            clipSize = 3000;
            lightRadius = 150;
            emitLight = true;
            lightColor = Pal.techBlue.cpy().a(0.9f);
        }};
        metal5 = new TiledFloor("metal-light-large-broken", 4, 2){{
            drawEdgeOut = false;
            drawEdgeIn = false;
            clipSize = 3000;
            lightRadius = 10;
            emitLight = true;
            lightColor = Color.gray.cpy().a(0.05f);
        }};
        metal3 = new TiledFloor("metal-padding", 5, 5){{
            drawEdgeOut = false;
            drawEdgeIn = false;
            clipSize = 3000;
        }};
        metal6 = new TiledFloor("metal-bump", 1, 3){{
            drawEdgeOut = false;
            drawEdgeIn = false;
            clipSize = 3000;
        }};
        floorLight = new Floor("floor-light", 0){{
            lightRadius = 70;
            emitLight = true;
            drawEdgeIn = drawEdgeOut = false;
            lightColor = Pal.techBlue.cpy().a(0.7f);
        }};
        metal1 = new Floor("metal-pole", 0);
        brokenFloorLight = new Floor("broken-floor-light", 4){{
            lightRadius = 5;
            emitLight = true;
            drawEdgeIn = drawEdgeOut = false;
            lightColor = Color.gray.cpy().a(0.05f);
        }};
        metalBankFloor = new Floor("metal-bank-floor"){{
            autotile = true;
            drawEdgeIn = drawEdgeOut = false;
            emitLight = true;
            lightRadius = 20f;
            lightColor = Pal.reactorPurple.cpy().a(0.1f);
        }};
        metal8 = new Floor("metal-floor8"){{
            autotile = true;
            drawEdgeIn = drawEdgeOut = false;
        }};
        metal9 = new Floor("metal-floor9"){{
            autotile = true;
            drawEdgeIn = drawEdgeOut = false;
        }};
        metal10 = new Floor("metal-floor10"){{
            autotile = true;
            drawEdgeIn = drawEdgeOut = false;
        }};
        metal11 = new Floor("metal-floor11"){{
            autotile = true;
            drawEdgeIn = drawEdgeOut = false;
        }};
        metal12 = new Floor("metal-floor12"){{
            autotile = true;
            drawEdgeIn = drawEdgeOut = false;
        }};
        metalFloor1 = new StaticWall("metal-floor-1-tiled"){
            {
                autotile = true;
            }};
        metalFloor2 = new StaticWall("metal-floor-2-tiled"){{
                autotile = true;
        }};
        blueMetalFloor1 = new Floor("blue-metal-floor-1-tiled"){{
            autotile = true;
            drawEdgeIn = drawEdgeOut = false;
        }};
        metal13 = new Floor("metal-frame", 0);
        metal14 = new Floor("metal-bumpe", 0);
        metal15 = new Floor("metal-plating", 0);
        metal16 = new Floor("metal-flooring", 2);
        metalVent = new EffectTiledFloor("metal-vent", 1, 3){{
            drawEdgeOut = false;
            drawEdgeIn = false;
            effect = AquaFx.vent1;
            effectSpacing = 10;
            attributes.set(Attribute.steam, 1f);
        }};
        glassFloor = new Floor("glass-floor", 3) {{
            itemDrop = Items.metaglass;
        }};
        brimstoneWall = new StaticWall("brimstone-wall"){{
            variants = 10;
            itemDrop = brimstone;
        }};
        metalWall1 = new StaticWall("metal-wall"){{
            variants = 6;
        }};
        metalWalltwo = new StaticWall("metal-wall1"){{
            variants = 4;
        }};
        metalWall3 = new StaticWall("metal-wall3"){{
            variants = 3;
        }};
        metalWall4 = new StaticWall("metal-wall4"){{
            variants = 2;
        }};
        metalWall5 = new StaticWall("metal-walle5"){{
            variants = 0;
        }};
        metalWall6 = new StaticWall("metal-wall6"){{
            variants = 4;
        }};
        metalWall7 = new StaticTree("metal-wall7"){{
            variants = 0;
        }};
        templeFloorOne = new Floor("temple-floor-one"){{
            variants = 0;
        }};
        templeFloorTwo = new Floor("temple-floor-two"){{
            variants = 0;
        }};
        templeFloorThree = new Floor("temple-floor-three"){{
            variants = 0;
        }};
        templeFloorFour = new Floor("temple-floor-four"){{
            variants = 0;
        }};
        tileableTempleFloorOne = new Floor("temple-floor-one-tiled"){{
            autotile = true;
        }};
        tileableTempleFloorTwo = new Floor("temple-floor-two-tiled"){{
            autotile = true;
        }};
        tileableTempleWallOne = new StaticWall("temple-wall-one-tiled"){{
                autotile = true;
        }};
        tileableTempleWallTwo = new StaticWall("temple-wall-two-tiled"){{
            autotile = true;
        }};
        scorche = new OverlayFloor("scorche"){{
            variants = 4;
        }};



        sporeMoss.attributes.set(fertility, 0.75f);
        moss.attributes.set(fertility, 0.5f);
        basalt.attributes.set(metamorphic, 0.5f);
        darksand.attributes.set(metamorphic, 0.5f);
        sandWall.attributes.set(Attribute.sand, 2f);
        duneWall.attributes.set(Attribute.sand, 2f);

        leafLitter = new Floor("leaf-litter", 3) {{
            attributes.set(fertility,0.75f);
        }};
        leafLitterDense = new Floor("leaf-litter-dense", 3) {{
            attributes.set(fertility,0.5f);
        }};
        oreBauxite = new OreBlock("ore-bauxite", AquaItems.bauxite);
        oreNickel = new OreBlock("ore-nickel", nickel);
        acuminiteOre = new OreBlock("acuminite-ore", acuminite) {{
            variants = 5;
        }};
        oreCalcite = new OreBlock("ore-calcite", calcium){{
            variants = 3;
        }};
        fluoriteOre = new OreBlock("ore-fluorite", fluorite){{
            variants = 3;
        }};
        haliteOre = new OreBlock("halite-ore", halite){{
            variants = 3;
        }};
        ferricOre = new OreBlock("ferric-ore", ferricMatter) {{
            variants = 8;
        }};
        serpentineOre = new OreBlock("ore-serpentine", serpentine) {{
            variants = 3;
        }};
        oreNickelWall = new OreBlock("ore-nickel-wall", nickel) {{
            wallOre = true;
            variants = 3;
        }};
        oreAluminum = new OreBlock("ore-aluminum", aluminum) {{
            variants = 3;
        }};
        oreSilicon = new OreBlock("ore-silicon", silicon) {{
            variants = 3;
        }};
        oreUranium = new OreBlock("uranium-ore", uranium) {{
            variants = 3;
        }};
        oreRadium = new OreBlock("radium-ore", radium) {{
            variants = 3;
        }};
        orePitchblende = new OreBlock("pitchblende-ore", pitchblende) {{
            variants = 3;
        }};
        miniumOre = new OreBlock("minium-ore", minium) {{
            variants = 3;
        }};
        pentlanditeOre = new OreBlock("pentlandite-ore", pentlandite) {{
            variants = 3;
        }};

        ultrafamicWall = new StaticWall("ultrafamic-wall") {{
            variants = 3;
        }};

        algalBloom = new StaticWall("algal-bloom") {{
            variants = 1;
        }};

        feldsparWall = new StaticWall("feldspar-wall") {{
            variants = 3;
            attributes.set(iron, 1);
        }};
        feldsparOutcrop = new TallBlock("feldspar-outcrop") {{
            variants = 2;
            attributes.set(iron, 1.1f);
            hasShadow = false;
            shadowAlpha = 0.2f;
        }};
        andesiteExtrusions = new TallBlock("andesite-extrusions") {{
            variants = 2;
            attributes.set(metamorphic, 0.2f);
            shadowAlpha = 0.6f;
            shadowOffset = -2.5f;
        }};
        pinkSaltWall = new StaticWall("pink-salt-wall"){{
            variants = 2;
            itemDrop = salt;
        }};
        pinkSaltCrystals = new TallBlock("pink-salt-crystals") {{
            variants = 2;
            itemDrop = salt;
        }};
        redCoralWall = new StaticWall("red-coral-wall") {{
            variants = 3;
        }};
        fluoriteWall = new StaticWall("fluorite-wall"){{
            variants = 3;
            itemDrop = fluorite;
        }};
        fluoriteChunk = new TallBlock("fluorite-chunk") {{
            variants = 2;
            emitLight = true;
            lightRadius = 12;
            lightColor = Color.valueOf("9de0ba90");
            itemDrop = fluorite;
        }};
        cupriteWall = new StaticWall("cuprite-wall") {{
            variants = 2;
            emitLight = true;
            lightRadius = 12;
            lightColor = Color.valueOf("97114d50");
            itemDrop = cuprite;
        }};
        cupriteChunks = new TallBlock("cuprite-chunks") {{
            variants = 4;
            emitLight = true;
            lightRadius = 12;
            lightColor = Color.valueOf("ff838390");
            itemDrop = cuprite;
        }};
        greenCoralWall = new StaticWall("green-coral-wall") {{
            variants = 3;
        }};
        blueCoralWall = new StaticWall("blue-coral-wall") {{
            variants = 3;
        }};

        gabbroWall = new StaticWall("gabbro-wall") {{
            variants = 4;
        }};
        arsenideWall = new StaticWall("arsenide-wall") {{
            variants = 3;
        }};
        boricWall = new StaticWall("boric-wall") {{
            variants = 3;
        }};
        chertWall = new StaticWall("chert-wall") {{
            variants = 2;
        }};
        chertOutcrop = new StaticTree("chert-outcrop") {{
            variants = 3;
        }};
        brecciaWall = new StaticWall("breccia-wall") {{
            variants = 2;
        }};
        blueSandWall = new StaticWall("blue-sand-wall") {{
            variants = 2;
            attributes.set(Attribute.sand, 2f);
        }};
        calciteWall = new StaticWall("calcite-wall") {{
            variants = 3;
            itemDrop = calcium;
        }};
        redSandWall = new StaticWall("red-sand-wall") {{
            variants = 2;
            attributes.set(Attribute.sand, 2f);
        }};
        CrystalGalena = new TallBlock("galena-crystal") {{
            variants = 3;
            itemDrop = galena;
            clipSize = 128f;
            shadowAlpha = 0.6f;
            shadowOffset = -2.5f;
        }};
        azuriteLarge = new TallBlock("azurite-large") {{
            variants = 3;
            itemDrop = AquaItems.azurite;
            clipSize = 128f;
            shadowAlpha = 0.5f;
            shadowOffset = -2.5f;
            layer = Layer.blockOver + 1;
            shadowLayer = Layer.blockOver;
        }};
        towaniteCluster = new TallBlock("towanite-cluster") {{
            variants = 3;
            itemDrop = towanite;
            clipSize = 128f;
            shadowAlpha = 0.5f;
            shadowOffset = -2.5f;
            layer = Layer.blockOver + 1;
            shadowLayer = Layer.blockOver;
        }};

        basaltBluff = new TallBlock("basalt-bluff") {{
            variants = 0;
            clipSize = 200f;
            shadowAlpha = 0.7f;
            layer = Layer.blockOver + 2;
            shadowLayer = Layer.blockOver;
        }};
        basaltOutcrop = new StaticTree("basalt-outcrop"){{
           variants = 2;
        }};
        okelBush = new WobbleProp("okel-bush"){{
            variants = 2;
            destroySound = Sounds.plantBreak;
        }};
        crasindWall = new StaticTree("crasind-wall"){{
            variants = 0;
        }};
        crasindtree = new FloraBlock("crasind-tree"){{
            shadowAlpha = 0.6f;
            buildVisibility = sandboxOnly;
            variants = 2;
            drawTeamOverlay = false;
            rotationRand = 30;
            size = 2;
            breakable = false;
            health = 2500;
            updateEffectChance = 0.01f;
            clipSize = 120;
            underBullets = true;
            targetable = false;
            createRubble = false;
            layer = Layer.power - 3;
            shadowLayer = Layer.blockOver;
            buildTime = 15 * 60f;
        }};
        crasindSprout = new WobbleProp("crasind-sprout"){{
            variants = 3;
            destroySound = Sounds.plantBreak;
        }};
        crasindLitter = new OverlayFloor("crasind-litter") {{
            variants = 3;
        }};
        crasindFloor = new Floor("crasind-floor") {{
            variants = 4;
            attributes.set(fertility, 0.25f);
        }};
        tyrqPod = new FloraBlock("tyrq-pod") {{
            shadowAlpha = 0.7f;
            buildVisibility = sandboxOnly;
            variants = 2;
            rotationRand = 50;
            size = 2;
            breakable = false;
            health = 6000;
            buildTime = 30*60f;
            baseExplosiveness = 5;
            emitLight = true;
            lightColor = Color.valueOf("dcf270");
            lightRadius = 75;
            explosionShake = 2;
            explodeEffect =AquaFx.tyrqExplode;
            clipSize = 120;
            underBullets = true;
            targetable = false;
            explosionRadius = 6*8/2;
            destroyEffect = AquaFx.parzilDebrisSmall;
            createRubble = false;
            layer = Layer.power - 5;
            shadowLayer = Layer.blockOver;
        }};
        bigTyrqPod = new FloraBlock("big-tyrq-pod") {{
            shadowAlpha = 0.7f;
            buildVisibility = sandboxOnly;
            variants = 2;
            buildTime = 30*60f;
            rotationRand = 50;
            size = 3;
            breakable = false;
            health = 9000;
            baseExplosiveness = 12;
            explosionDamage = 2500;
            explosionRadius = 10*8/2;
            emitLight = true;
            lightColor = Color.valueOf("dcf270");
            lightRadius = 110;
            explosionShake = 5;
            explodeEffect =AquaFx.tyrqExplode;
            clipSize = 120;
            underBullets = true;
            targetable = false;
            destroyEffect = AquaFx.parzilDebrisSmall;
            createRubble = false;
            layer = Layer.power - 3;
            shadowLayer = Layer.power - 4;
            shadowOffset = -8;
        }};
        largeTranticaBush = new FloraBlock("large-trantica-bush") {{
            shadowAlpha = 0.7f;
            buildVisibility = sandboxOnly;
            buildTime = 30*60f;
            rotationRand = 50;
            size = 3;
            breakable = false;
            health = 7500;
            emitLight = true;
            lightColor = Color.valueOf("d39372");
            lightRadius = 15*8f;
            clipSize = 120;
            underBullets = true;
            targetable = false;
            destroyEffect = AquaFx.parzilDebrisSmall;
            createRubble = false;
            layer = Layer.power - 3;
            shadowLayer = Layer.power - 4;
            shadowOffset = -6;
        }};
        varcaudStalk = new FloraBlock("varcaud-stalk") {{
            shadowAlpha = 0.6f;
            buildVisibility = sandboxOnly;
            variants = 2;
            rotationRand = 45;
            size = 3;
            breakable = false;
            health = 3000;
            clipSize = 120;
            underBullets = true;
            targetable = false;
            createRubble = false;
            layer = Layer.power - 3;
            shadowLayer = Layer.blockOver;
            buildTime = 20 * 60f;
            shadowOffset = -8;
        }};
        eseLillypad = new FloraBlock("ese-lillypad") {{
            hasShadow = false;
            shadowAlpha = 0.6f;
            buildVisibility = sandboxOnly;
            variants = 5;
            rotationRand = 45;
            size = 2;
            breakable = false;
            health = 1000;
            clipSize = 120;
            underBullets = true;
            targetable = false;
            createRubble = false;
            layer = Layer.floor+2;
            shadowLayer = Layer.floor+1f;
            buildTime = 4 * 60f;
            solid = false;
            requiresWater = true;
            shadowOffset = 0f;
        }};
        deadVarcaudStalk = new FloraBlock("dead-varcaud-stalk") {{
            shadowAlpha = 0.6f;
            buildVisibility = sandboxOnly;
            variants = 2;
            rotationRand = 45;
            size = 1;
            breakable = false;
            health = 3000;
            clipSize = 120;
            underBullets = true;
            targetable = false;
            createRubble = false;
            layer = Layer.power - 3;
            shadowLayer = Layer.blockOver;
            buildTime = 20 * 60f;
            shadowOffset = -8;
            forceDark = false;
        }};
        bramble = new FloraBlock("bramble") {{
            shadowAlpha = 0.6f;
            shadowOffset = -2.5f;
            buildVisibility = sandboxOnly;
            variants = 2;
            rotationRand = 45;
            size = 1;
            breakable = false;
            health = 600;
            clipSize = 120;
            underBullets = true;
            targetable = false;
            createRubble = false;
            layer = Layer.blockOver - 6;
            shadowLayer = Layer.blockOver - 7;
            buildTime = 5 * 60f;
        }};
        brulrFern = new FloraBlock("brulr-fern") {{
            shadowAlpha = 0.6f;
            shadowOffset = -2.5f;
            buildVisibility = sandboxOnly;
            variants = 2;
            rotationRand = 45;
            size = 2;
            breakable = false;
            health = 900;
            clipSize = 120;
            underBullets = true;
            targetable = false;
            createRubble = false;
            layer = Layer.blockOver - 5;
            shadowLayer = Layer.blockOver - 6;
            buildTime = 10 * 60f;
        }};
        relBlossom = new FloraBlock("rel-blossom") {{
            shadowAlpha = 0.6f;
            buildVisibility = sandboxOnly;
            variants = 2;
            rotationRand = 45;
            size = 1;
            breakable = false;
            health = 400;
            clipSize = 120;
            underBullets = true;
            targetable = false;
            createRubble = false;
            layer = Layer.blockOver - 5f;
            shadowLayer =Layer.blockOver - 8;
            buildTime = 2 * 60f;
        }};
        parzilPine = new FloraBlock("parzil-pine") {{
            shadowAlpha = 0.6f;
            shadowOffset = -4;
            buildVisibility = sandboxOnly;
            variants = 2;
            rotationRand = 30;
            effect = AquaFx.parzilLeaf;
            size = 3;
            breakable = false;
            health = 2500;
            updateEffectChance = 0.01f;
            clipSize = 120;
            underBullets = true;
            targetable = false;
            destroyEffect = AquaFx.parzilDebrisSmall;
            createRubble = false;
            layer = Layer.power - 3;
            shadowLayer = Layer.blockOver;
            buildTime = 15 * 60f;
        }};
        elderParzil = new FloraBlock("elder-parzil") {{
            buildTime = 30 * 60f;
            buildVisibility = sandboxOnly;
            underBullets = false;
            effect = AquaFx.parzilLeaf;
            destroyEffect = AquaFx.parzilDebrisLarge;
            createRubble = false;
            targetable = false;
            size = 5;
            updateEffectChance = 0.02f;
            variants = 1;
            health = 7500;
            breakable = false;
            rotationRand = 30;
            clipSize = 300;
            shadowLayer = Layer.power - 2;
            layer = Layer.power - 1;
            shadowAlpha = 0.8f;
            shadowOffset = -8;
        }};
        scrap1 = new rokBlock("small-scrap") {{
            requirements(Category.effect, with(copper, 100, nickel, 50));
            buildVisibility = sandboxOnly;
            size = 1;
            health = 1200;
            clipSize = 120;
            underBullets = true;
            variants = 5;
            targetable = false;
            layer = Layer.groundUnit + 1;
            destroyEffect = Fx.breakProp;
            createRubble = false;
            buildTime = 10 * 60f;
        }};
        scrap2 = new rokBlock("medium-scrap") {{
            requirements(Category.effect, with(copper, 400, nickel, 200));
            buildVisibility = sandboxOnly;
            size = 2;
            health = 5000;
            clipSize = 120;
            underBullets = true;
            variants = 5;
            targetable = false;
            layer = Layer.groundUnit + 1;
            destroyEffect = Fx.breakProp;
            createRubble = false;
            buildTime = 22 * 60f;
        }};
        scrap3 = new rokBlock("large-scrap") {{
            requirements(Category.effect, with(copper, 1200, nickel, 800));
            buildVisibility = sandboxOnly;
            size = 3;
            health = 10000;
            clipSize = 120;
            underBullets = true;
            variants = 5;
            targetable = false;
            layer = Layer.groundUnit + 1;
            destroyEffect = Fx.breakProp;
            createRubble = false;
            buildTime = 35 * 60f;
        }};
        scrapChunks = new OverlayFloor("scrap-chunks") {{
            variants = 3;
        }};
        scrapFloor = new AquaFloor("scrap-floor", 3) {{
            itemDrop = scrap;
            itemDropMultiplier = 2f;
            playerUnmineable = true;
        }};
        scrapWall = new StaticWall("scrap-wall") {{
            itemDrop = scrap;
            variants = 2;
            playerUnmineable = true;
        }};
        basaltRock = new rokBlock("basalt-rock") {{
            requirements(Category.effect, with(zinc, 100, silicon, 150));
            buildVisibility = sandboxOnly;
            size = 1;
            health = 1200;
            clipSize = 120;
            underBullets = true;
            variants = 2;
            targetable = false;
            layer = Layer.groundUnit + 1;
            destroyEffect = Fx.breakProp;
            createRubble = false;
            buildTime = 20 * 60f;
        }};
        largeBasaltRock = new rokBlock("large-basalt-rock") {{
            requirements(Category.effect, with(zinc, 900, silicon, 1200));
            buildVisibility = sandboxOnly;
            size = 2;
            health = 3500;
            layer = Layer.groundUnit + 2;
            clipSize = 120;
            underBullets = true;
            variants = 2;
            targetable = false;
            destroyEffect = Fx.breakProp;
            createRubble = false;
            buildTime = 45 * 60f;
        }};
        hugeBasaltRock = new rokBlock("huge-basalt-rock") {{
            requirements(Category.effect, with(zinc, 2100, silicon, 3000));
            buildVisibility = sandboxOnly;
            size = 3;
            health = 8000;
            layer = Layer.groundUnit + 3;
            clipSize = 120;
            underBullets = true;
            variants = 2;
            targetable = false;
            destroyEffect = Fx.breakProp;
            createRubble = false;
            buildTime = 90 * 60f;
        }};
        massiveBasaltRock = new rokBlock("massive-basalt-rock") {{
            requirements(Category.effect, with(zinc, 4000, silicon, 6000));
            buildVisibility = sandboxOnly;
            size = 4;
            health = 12000;
            layer = Layer.groundUnit + 4;
            clipSize = 120;
            underBullets = true;
            targetable = false;
            destroyEffect = Fx.breakProp;
            createRubble = false;
            buildTime = 280 * 60f;
        }};
        stoneRock = new rokBlock("stone-rock") {{
            requirements(Category.effect, with( silicon, 150, nickel, 50));
            buildVisibility = sandboxOnly;
            size = 1;
            health = 1200;
            clipSize = 120;
            underBullets = true;
            targetable = false;
            layer = Layer.groundUnit + 1;
            destroyEffect = Fx.breakProp;
            createRubble = false;
            buildTime = 20 * 60f;
        }};
        largeStoneRock = new rokBlock("large-stone-rock") {{
            requirements(Category.effect, with( silicon, 1200, nickel, 500));
            buildVisibility = sandboxOnly;
            size = 2;
            health = 3500;
            layer = Layer.groundUnit + 2;
            clipSize = 120;
            underBullets = true;
            targetable = false;
            destroyEffect = Fx.breakProp;
            createRubble = false;
            buildTime = 45 * 60f;
        }};
        hugeStoneRock = new rokBlock("huge-stone-rock") {{
            requirements(Category.effect, with( silicon, 3000, nickel, 1100));
            buildVisibility = sandboxOnly;
            size = 3;
            health = 8000;
            layer = Layer.groundUnit + 3;
            clipSize = 120;
            underBullets = true;
            targetable = false;
            destroyEffect = Fx.breakProp;
            createRubble = false;
            buildTime = 90 * 60f;
        }};
        massiveStoneRock = new rokBlock("massive-stone-rock") {{
            requirements(Category.effect, with( silicon, 6000, nickel, 2500));
            buildVisibility = sandboxOnly;
            size = 4;
            health = 12000;
            layer = Layer.groundUnit + 4;
            clipSize = 120;
            underBullets = true;
            targetable = false;
            destroyEffect = Fx.breakProp;
            createRubble = false;
            buildTime = 280 * 60f;
        }};
        shaleChunk = new rokBlock("shale-chunk") {{
            requirements(Category.effect, with( silicon, 100, graphite, 200));
            buildVisibility = sandboxOnly;
            size = 1;
            health = 1000;
            layer = Layer.groundUnit + 1;
            clipSize = 120;
            underBullets = true;
            targetable = false;
            destroyEffect = Fx.breakProp;
            createRubble = false;
            buildTime = 15 * 60f;
            variants = 2;
        }};
        largeShaleChunk = new rokBlock("large-shale-chunk") {{
            requirements(Category.effect, with( silicon, 200, graphite, 600));
            buildVisibility = sandboxOnly;
            size = 2;
            health = 1000;
            layer = Layer.groundUnit + 2;
            clipSize = 120;
            underBullets = true;
            targetable = false;
            destroyEffect = Fx.breakProp;
            createRubble = false;
            buildTime = 30 * 60f;
            variants = 2;
        }};
        bloom = new TreeBlock("bloom");
        algalWall = new TreeBlock("algal-wall") {{
            variants = 2;
            shadowOffset = -1;
        }};
        songCoral = new TreeBlock("song-coral") {{
            variants = 3;
        }};
        loteasCoral = new TreeBlock("loteas-coral") {{
            variants = 3;
        }};
        pillarCoral = new NonRandomTreeBlock("pillar-coral") {{
            variants = 3;
        }};
        azuriteProp = new Prop("azuriteProp") {{
            variants = 3;
        }};
        fluoriteBoulder = new Prop("fluorite-boulder"){{
            variants = 2;
            fluoriteFloor.asFloor().decoration = this;
        }};
        ultrafamicBoulder = new Prop("ultrafamic-boulder") {{
            variants = 2;
            ultrafamicFloor.asFloor().decoration = this;
            ultrafamicPlates.asFloor().decoration = this;
        }};
        pinkSaltBoulder = new Prop("pink-salt-boulder") {{
            variants = 2;
            pinkSaltFloor.asFloor().decoration = this;
            smoothPinkSaltFloor.asFloor().decoration = this;
            pinkSaltFlats.asFloor().decoration = this;
        }};
        cupriteBoulder = new Prop("cuprite-boulder") {{
            variants = 2;
            cupriteFloor.asFloor().decoration = this;
            cupriteFloor.asFloor().decoration = this;
        }};
        gabbroBoulder = new Prop("gabbro-boulder") {{
            variants = 3;
            gabbro.asFloor().decoration = this;
            gabbro_extrusions.asFloor().decoration = this;
        }};
        feldsparBoulder = new Prop("feldspar-boulder") {{
            variants = 3;
            feldspar.asFloor().decoration = this;
            roughFeldspar.asFloor().decoration = this;
            smoothFeldspar.asFloor().decoration = this;
            feldsparRubble.asFloor().decoration = this;
        }};
        chertBoulder = new Prop("chert-boulder") {{
            variants = 3;
            chertFloor.asFloor().decoration = this;
            chertPlates.asFloor().decoration = this;
        }};
        brecciaBoulder = new Prop("breccia-boulder") {{
            variants = 2;
            brecciaFloor.asFloor().decoration = this;
            smoothBrecciaFloor.asFloor().decoration = this;
        }};
        adreSprig = new Prop("adre-sprig") {{
            variants = 2;
            breakSound = Sounds.plantBreak;
            sporeMoss.asFloor().decoration = this;
            qusGrass.asFloor().decoration = this;
        }};
        kolFern = new WobbleProp("kol-fern") {{
            variants = 2;
            breakSound = Sounds.plantBreak;
            sporeMoss.asFloor().decoration = this;
            qusGrass.asFloor().decoration = this;
        }};
        parzilSprig = new Prop("parzil-sprig") {{
            variants = 3;
            breakSound = Sounds.plantBreak;
            leafLitter.asFloor().decoration = this;
            leafLitterDense.asFloor().decoration = this;
        }};
        arsenideBoulder = new Prop("arsenide-boulder") {{
            variants = 3;
            arsenideFloor.asFloor().decoration = this;
            arsenideLayers.asFloor().decoration = this;
        }};
        calciteBoulder = new Prop("calcite-boulder"){{
            variants = 2;
            calciteFloor.asFloor().decoration = this;
        }};
        blueSandBoulder = new Prop("blue-sand-boulder") {{
            variants = 2;
            blueSandFLoor.asFloor().decoration = this;
        }};
        yulrCoral = new TallBlock("yulr-coral"){{
            variants = 2;
        }};
        bewCoral = new TallBlock("bew-coral"){{
            variants = 2;
        }};
        tranticaBush = new TallBlock("trantica-bush"){{
            variants = 2;
            lightColor = Color.valueOf("f1563c45");
            lightRadius = 40;
            emitLight = true;
            attributes.set(fertility, 0.5f);
        }};
        tranticaOvergrownFloor = new Floor("trantica-overgrowth-floor") {{
                variants = 4;
            lightColor = Color.valueOf("f1563c45");
            lightRadius = 16;
            emitLight = true;
            attributes.set(fertility, 0.5f);
            }};
        tranticaOvergrownWall = new StaticWall("trantica-overgrowth-wall") {{
            variants = 3;
            lightColor = Color.valueOf("f1563c45");
            lightRadius = 16;
            emitLight = true;
        }};
        herylBush = new WobbleProp("heryl-bush"){{
            buildTime = 120;
            variants = 2;
            instantDeconstruct = false;
        }};
        ksaRoot = new TallBlock("ksa-root"){{
            variants = 2;
        }};
        regoubloom = new TallBlock("regou-bloom"){{
            variants = 3;
            lightColor = Color.valueOf("f2f2c1");
            lightRadius = 35;
            emitLight = true;
        }};
        CrasseCoral = new SeaBush("crasse-coral") {{
            solid = true;
            lobesMax = 10;
            lobesMin = 7;
            breakable = alwaysReplace = false;
            destructible = false;
            timeRange = 150f;
            botAngle = 80;
            magMax = 4;
            magMin = 3;
            sclMin = 60;
            clipSize = 100;
            sclMax = 90;
            layer = Layer.power + 0.1f;
            placeableLiquid = true;
        }};

    }
}
