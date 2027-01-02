package aquarion.content;

import aquarion.world.map.AquaSectorPreset;
import mindustry.type.SectorPreset;

import static aquarion.content.AquaPlanets.*;

public class AquaSectorPresets {
    public static SectorPreset  //tantros
    Ingress, diseasedCleft, brinePlateau, FeldsparRavine, Torrent, CrystalCaverns, Grove, Ecotone, SubmergedCanyon, GalenaFringe, ripHold, verdantShallows,
    //serpulo (fake)
    resurgence, twinPass, dryRiver, blastedDockyards, coupledBasin, frigidShores, floodPlains, bay, lowlandStrait, mountainsideComplex,  erodedCanyon, searedWastes, fungalTropics, violetValley, frozenLake, stormyCoast, icyRiver, whitewoods, pipeyard, waterfrontFacility, isolatedOutpost, basalticPassageways, northGate, miasmicTrenches,
    //Delubrum
    lib, ruinedRepository, arcticArchive;
    public static void load(){
        resurgence = new SectorPreset("resurgence", fakeSerpulo, 112){{
            allDatabaseTabs = true;
            alwaysUnlocked = true;
            addStartingItems = true;
            captureWave = 12;
            difficulty = 1;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            startWaveTimeMultiplier = 2f;
            outline = false;
        }};
        lib = new SectorPreset("lakeside-library", AquaPlanets.delubrum,1){{
            outline = false;
            allDatabaseTabs = true;
        }};
        ruinedRepository = new SectorPreset("ruined-repository", AquaPlanets.delubrum,0){{
            outline = false;
            allDatabaseTabs = true;
            addStartingItems = false;
        }};
        arcticArchive = new SectorPreset("arctic-archive", AquaPlanets.delubrum,6){{
            outline = false;
            allDatabaseTabs = true;
            addStartingItems = false;
        }};
        frigidShores = new SectorPreset("frigid-shores", fakeSerpulo, 467){{
            allDatabaseTabs = true;
            addStartingItems = true;
            captureWave = 38;
            difficulty = 4;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            startWaveTimeMultiplier = 2f;
            outline = false;
        }};
        stormyCoast = new SectorPreset("stormy-coast", fakeSerpulo, 276){{
            allDatabaseTabs = true;
            addStartingItems = true;
            captureWave = 20;
            difficulty = 5;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            outline = false;
        }};
        blastedDockyards = new SectorPreset("blasted-dockyard", fakeSerpulo, 459){{
            allDatabaseTabs = true;
            addStartingItems = true;
            captureWave = 33;
            difficulty = 12;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            startWaveTimeMultiplier = 2f;
            outline = false;
        }};
        twinPass = new SectorPreset("twin-pass", fakeSerpulo, 597){{
            allDatabaseTabs = true;
            addStartingItems = true;
            captureWave = 20;
            alwaysUnlocked = false;
            difficulty = 4;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            outline = false;
        }};
        icyRiver = new SectorPreset("icy-river", fakeSerpulo, 596){{
            allDatabaseTabs = true;
            addStartingItems = true;
            captureWave = 15;
            alwaysUnlocked = false;
            difficulty = 4;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            outline = false;
        }};
        floodPlains = new SectorPreset("flood-plains", fakeSerpulo, 349){{
            allDatabaseTabs = true;
            addStartingItems = true;
            captureWave = 17;
            difficulty = 4;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            alwaysUnlocked = false;
            startWaveTimeMultiplier = 4f;
            outline = false;
        }};
        bay = new SectorPreset("lagoon", fakeSerpulo, 14){{
            allDatabaseTabs = true;
            addStartingItems = true;
            captureWave = 21;
            difficulty = 5;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            startWaveTimeMultiplier = 2f;
            outline = false;
        }};
        erodedCanyon = new SectorPreset("eroded-canyon", fakeSerpulo, 346){{
            allDatabaseTabs = true;
            addStartingItems = true;
            captureWave = 37;
            difficulty = 7;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            startWaveTimeMultiplier = 2f;
            outline = false;
        }};
        lowlandStrait = new SectorPreset("lowland-strait", fakeSerpulo, 469){{
            allDatabaseTabs = true;
            addStartingItems = true;
            captureWave = 16;
            difficulty = 5;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            startWaveTimeMultiplier = 2f;
            outline = false;
        }};
        mountainsideComplex = new SectorPreset("mountainside-complex", fakeSerpulo, 159){{
            allDatabaseTabs = true;
            addStartingItems = true;
            difficulty = 5;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            startWaveTimeMultiplier = 2f;
            outline = false;
        }};
        diseasedCleft = new SectorPreset("diseased-cleft", fakeSerpulo, 493){{
            allDatabaseTabs = true;
            addStartingItems = true;
            difficulty = 8;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            outline = false;
        }};
        coupledBasin = new SectorPreset("coupled-basin", fakeSerpulo, 166){{
            allDatabaseTabs = true;
            addStartingItems = true;
            difficulty = 8;
            startWaveTimeMultiplier = 3.0f;
            captureWave = 11;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            outline = false;
        }};
        searedWastes = new SectorPreset("seared-wastes", fakeSerpulo, 165){{
            allDatabaseTabs = true;
            addStartingItems = true;
            difficulty = 8;
            captureWave = 23;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            outline = false;
        }};
        fungalTropics = new SectorPreset("fungal-tropics", fakeSerpulo, 38){{
            allDatabaseTabs = true;
            addStartingItems = true;
            difficulty = 10;
            captureWave = 10;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            outline = false;
        }};
        dryRiver = new SectorPreset("dried-riverbed", fakeSerpulo, 173){{
            allDatabaseTabs = true;
            addStartingItems = true;
            difficulty = 12;
            captureWave = 85;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            outline = false;
        }};
        violetValley = new SectorPreset("violet-valley", fakeSerpulo, 448){{
            allDatabaseTabs = true;
            addStartingItems = true;
            difficulty = 12;
            captureWave = 50;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            outline = false;
        }};
        miasmicTrenches = new SectorPreset("miasmic-trenches", fakeSerpulo, 488){{
            allDatabaseTabs = true;
            addStartingItems = true;
            difficulty = 8;
            captureWave = 30;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            outline = false;
        }};
        frozenLake = new SectorPreset("frozen-lake", fakeSerpulo, 468){{
            allDatabaseTabs = true;
            addStartingItems = true;
            difficulty = 3;
            captureWave = 20;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            outline = false;
        }};
        whitewoods = new SectorPreset("whitewoods", fakeSerpulo, 169){{
            allDatabaseTabs = true;
            addStartingItems = true;
            difficulty = 4;
            captureWave = 18;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            outline = false;
        }};
        pipeyard = new SectorPreset("pipeyard", fakeSerpulo, 474){{
            allDatabaseTabs = true;
            addStartingItems = true;
            difficulty = 8;
            captureWave = 16;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            outline = false;
        }};
        waterfrontFacility = new SectorPreset("waterfront-facility", fakeSerpulo, 267){{
            allDatabaseTabs = true;
            addStartingItems = true;
            difficulty = 9;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            outline = false;
        }};
        isolatedOutpost = new SectorPreset("isolated-outpost", fakeSerpulo, 344){{
            allDatabaseTabs = true;
            addStartingItems = true;
            difficulty = 3;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            outline = false;
        }};
        basalticPassageways = new SectorPreset("basaltic-passageways", fakeSerpulo, 487){{
            allDatabaseTabs = true;
            addStartingItems = true;
            difficulty = 3;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            outline = false;
            captureWave = 29;
        }};
        northGate = new SectorPreset("north-gate", fakeSerpulo, 156){{
            allDatabaseTabs = true;
            addStartingItems = true;
            difficulty = 12;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            outline = false;
            captureWave = 35;
        }};

        //TANTROS#

        Ingress = new SectorPreset("ingress", tantros2, 10){{
            allDatabaseTabs = true;
            addStartingItems = true;
            captureWave = 6;
            difficulty = 1;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            startWaveTimeMultiplier = 2f;
            outline = false;
        }};
        Torrent = new SectorPreset("ensuing-torrent", tantros2, 142){{
            allDatabaseTabs = true;
            addStartingItems = true;
            captureWave = 11;
            difficulty = 2;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            startWaveTimeMultiplier = 2f;
            outline = false;
        }};
        CrystalCaverns = new SectorPreset("crystal-cavern", tantros2, 144){{
            allDatabaseTabs = true;
            addStartingItems = true;
            captureWave = 7;
            difficulty = 4;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            startWaveTimeMultiplier = 3;
            outline = false;
        }};
        brinePlateau = new SectorPreset("brine-plateau", tantros2, 194){{
            allDatabaseTabs = true;
            addStartingItems = true;
            captureWave = 27;
            difficulty = 5;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            startWaveTimeMultiplier = 3;
            outline = false;
        }};
        Grove = new SectorPreset("grove", tantros2, 143){{
            allDatabaseTabs = true;
            addStartingItems = true;
            captureWave = 17;
            difficulty = 3;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            startWaveTimeMultiplier = 3;
            outline = false;

        }};
        ripHold = new SectorPreset("riparian-holt", tantros2, 1444){{
            allDatabaseTabs = true;
            addStartingItems = true;
            captureWave = 17;
            difficulty = 7;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            startWaveTimeMultiplier = 3;
            outline = false;
        }};
        FeldsparRavine = new SectorPreset("feldspar-ravine", tantros2, 145){{
            allDatabaseTabs = true;
            addStartingItems = true;
            captureWave = 11;
            difficulty = 3;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            startWaveTimeMultiplier = 3;
            outline = false;
        }};
        SubmergedCanyon = new SectorPreset("submerged-canyon", tantros2, 214){{
            allDatabaseTabs = true;
            addStartingItems = true;
            captureWave = 31;
            difficulty = 5;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            startWaveTimeMultiplier = 3;
            outline = false;
        }};
        GalenaFringe = new SectorPreset( "galena-fringe", tantros2, 82){{
            allDatabaseTabs = true;
            addStartingItems = true;
            captureWave = 14;
            difficulty = 8;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            startWaveTimeMultiplier = 5;
            outline = false;
        }};
        Ecotone = new SectorPreset("ecotone", tantros2, 146){{
            allDatabaseTabs = true;
            addStartingItems = true;
            captureWave = 26;
            difficulty = 8;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            startWaveTimeMultiplier = 3;
            outline = false;
        }};
        verdantShallows = new SectorPreset("verdant-shallows", tantros2, 22){{
            allDatabaseTabs = true;
            addStartingItems = true;
            captureWave = 26;
            difficulty = 8;
            showSectorLandInfo = false;
            overrideLaunchDefaults = true;
            outline = false;
        }};
    }
}
