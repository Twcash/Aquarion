package aquarion.content;

import aquarion.content.blocks.UnitBlocks;
import aquarion.world.blocks.AlternativeBuildCosts;
import aquarion.world.blocks.core.SpecializationCatalyst;
import arc.struct.ObjectFloatMap;
import arc.struct.ObjectSet;
import arc.struct.Seq;
import mindustry.Vars;
import mindustry.game.Objectives;
import mindustry.type.Item;
import mindustry.type.UnitType;

import static aquarion.content.AquaItems.*;
import static aquarion.content.AquaLiquids.*;
import static aquarion.content.AquaSectorPresets.*;
import static aquarion.content.AquaUnitTypes.*;
import static aquarion.content.blocks.CoreBlocks.*;
import static aquarion.content.blocks.CrafterBlocks.*;
import static aquarion.content.blocks.DefenseBlocks.*;
import static aquarion.content.blocks.DistributionBlocks.*;
import static aquarion.content.blocks.EffectBlocks.lantern;
import static aquarion.content.blocks.EffectBlocks.led;
import static aquarion.content.blocks.LiquidBlocks.*;
import static aquarion.content.blocks.PowerBlocks.*;
import static aquarion.content.blocks.RefineryBlocks.*;
import static aquarion.content.blocks.TurretBlocks.*;
import static aquarion.content.blocks.UnitBlocks.*;
import static aquarion.content.blocks.UnitBlocks.bulwark;
import static aquarion.content.blocks.UnitBlocks.mite;
import static mindustry.content.Items.*;
import static mindustry.content.Liquids.*;
import static mindustry.content.TechTree.*;

public class TantrosTechTree {
    public static void load() {
        ObjectFloatMap<Item> costMultipliers = new ObjectFloatMap<Item>();

        for(Item item : Vars.content.items()) costMultipliers.put(item, 0.08f);

        AquaPlanets.tantros2.techTree = AquaPlanets.fakeSerpulo.techTree = AquaPlanets.fakeErekir.techTree = nodeRoot("RECOMPILE", corePike, () -> {
            context().researchCostMultipliers = costMultipliers;
            node(researchVoider, AlternativeBuildCosts.researchRequirements(researchVoider),
                Seq.with(AlternativeBuildCosts.researchObjective(researchVoider)), () -> {});
            node(coreCuesta, () -> {});
            node(specializationCatalyst, () -> {
                ObjectSet<UnitType> added = new ObjectSet<>();
                for(var plan : ((SpecializationCatalyst)specializationCatalyst).plans){
                    if(added.add(plan.unit)){
                        node(plan.unit, plan.researchRequirements(), () -> {});
                    }
                }
            });
            node(infomatic, () -> {
                node(toggler, () -> {
                    node(channel, () -> {
                        node(splitter, () -> {});
                    });
                });
            });
            node(mendPyre, () -> {
                node(RecoveryProjector, ()->{
                    node(deliver);
                });
                node(mendPylon, () -> {
                    node(mendSubstation, () -> {});
                    node(overClockProjector, () -> {});
                });
                node(led, ()->{
                    node(lantern, () -> {});
                });

                node(buildCairn, () -> {
                    node(bomb, () -> {});
                    node(constructionTower, () -> {});
                    node(forceGenerator, Seq.with(
                            new Objectives.OnSector(stormyCoast)
                    ), () -> {
                        node(deflectorWell, () -> {});
                    });
                });
            });
            node(nickelWall, () -> {
                node(zincWall, Seq.with(
                        new Objectives.OnSector(Ingress)
                ), () -> {
                    node(bauxiteWall, () -> {
                        node(hugeBauxiteWall, () -> {
                            node(bauxiteBarricade, () -> {});
                        });
                    });
                    node(hugeZincWall, () -> {});
                    node(aluminumWall, () -> {
                        node(hugeAluminumWall, () -> {});
                    });
                });
                node(hugeNickelWall, () -> {
                    node(nickelBarricade, () -> {});
                });
                node(cupronickelWall, () -> {
                    node(polymerWall, () -> {
                        node(hugePolymerWall, () -> {});
                    });
                    node(hugeCupronickelWall, () -> {
                        node(cupronickelBarricade, () -> {});
                    });
                    node(ferrosilconWall, () -> {
                        node(hugeFerrosiliconWall, () -> {});
                        node(steelWall, () -> {
                            node(hugeSteelWall, () -> {});
                        });
                    });
                });
            });
            node(mite, ()->{
                node(railPoint, ()->{
                    node(trainyard, ()->{
                        node(path, ()->{
                            node(gorge, ()->{});
                            node(burden, ()->{});
                        });
                        node(pathCoupler, ()->{});
                    });
                    node(cargoDock, ()->{
                        node(liquidCargoDock, ()->{
                            node(liquidCargoDepot, ()->{});
                        });
                        node(cargoDepot, ()->{});
                    });
                    node(railJunction, ()->{});
                });
                node(UnitBlocks.bulwark, Seq.with(
                        new Objectives.OnSector(floodPlains),
                        new Objectives.Research(pelt)
                ), () -> {
                    node(armamentMounting, ()->{
                        node(reinforcedFraming);
                        node(UnitBlocks.voltaic);
                        node(UnitBlocks.regality);
                    });
                    node(UnitBlocks.crest, () -> {
                        node(unitByte, () -> {
                            node(UnitBlocks.index, () -> {});
                            node(UnitBlocks.apothecary, () -> {});
                        });
                        node(UnitBlocks.soar, () -> {
                        });
                    });
                    node(UnitBlocks.weld, Seq.with(
                            new Objectives.OnSector(diseasedCleft)
                    ), () -> {
                        node(UnitBlocks.solder, Seq.with(
                                new Objectives.OnSector(waterfrontFacility)
                        ), () -> {});
                    });
                    node(UnitBlocks.rampart, () -> {
                        node(UnitBlocks.pugnate, () -> {
                            node(UnitBlocks.raze, () -> {
                            });
                            node(UnitBlocks.reave, () -> {
                            });
                            node(UnitBlocks.shatter, () -> {
                            });
                        });
                        node(UnitBlocks.pillage, Seq.with(
                                new Objectives.SectorComplete(mountainsideComplex)
                        ), () -> {
                            node(meteor, () -> {
                                node(vesta, () -> {
                                });
                            });
                        });
                        node(payloadPad, () -> {
                            node(payloadDisplacer, () -> {
                            });
                            node(initializationBay, () -> {
                                node(statusApplier, () -> {
                                });
                            });
                            node(payloadDistributor, () -> {
                            });
                        });
                    });
                });
            });
            node(pylon, () -> {
                node(leadBurner, () -> {
                    node(miniumReactor, Seq.with(
                            new Objectives.OnSector(icyRiver)
                    ), () -> {
                        node(turbineDynamo, Seq.with(
                                new Objectives.Produce(haze),
                                new Objectives.SectorComplete(icyRiver)
                        ), () -> {
                            node(smallTurbine);
                            node(fumeEngine, Seq.with(
                                    new Objectives.Produce(fumes),
                                    new Objectives.SectorComplete(FeldsparRavine)
                            ), () -> {});
                            node(petroleumEngine, Seq.with(
                                    new Objectives.Produce(petroleum),
                                    new Objectives.OnSector(GalenaFringe)
                            ), () -> {});
                        });
                        node(hydroxideReactor, Seq.with(
                                new Objectives.Produce(hydroxide)
                        ), () -> {});
                    });
                    node(heatEngine, Seq.with(
                            new Objectives.OnSector(twinPass)
                    ), () -> {
                        node(heatExchanger, Seq.with(
                                new Objectives.Research(turbineDynamo),
                                new Objectives.Research(convectionHeater),
                                new Objectives.SectorComplete(bay)
                        ), () -> {});
                    });
                    node(solarGenerator, () -> {
                        /*node(lightningRod, () -> {});*/
                        node(advSolarGen, Seq.with(
                                new Objectives.OnSector(stormyCoast)
                        ), () -> {});
                    });
                });
                node(outlet, () -> {});
                node(energyBank, () -> {
                    node(capacitorBank, () -> {
                        node(ionBattery, () -> {});
                    });
                });
            });
            node(point, () -> {
                node(buzzSaw, Seq.with(
                        new Objectives.OnSector(icyRiver)
                ), () -> {});
                node(Foment, Seq.with(
                        new Objectives.OnSector(blastedDockyards)
                ), () -> {

                    node(redact, () -> {
                        node(maelstrom, () -> {});
                        node(dislocate, () -> {
                            node(perforate, () -> {
                                node(torrefy, () -> {});
                                node(flagellate, Seq.with(
                                        new Objectives.OnSector(dryRiver)
                                ), () -> {});
                            });
                        });
                        node(focus, () -> {});
                    });
                    node(confront, () -> {});
                });
                node(pelt, () -> {
                    node(douse, () -> {
                        node(suffocate, () -> {});
                        node(concuss, () -> {});
                        node(sentry, () -> {});
                    });
                    node(vector, Seq.with(
                            new Objectives.OnSector(twinPass)
                    ), () -> {
                        node(grace, () -> {
                            node(thrash, Seq.with(
                                    new Objectives.SectorComplete(bay)
                            ), () -> {
                                node(javelin, () -> {});
                                node(truncate, Seq.with(
                                        new Objectives.SectorComplete(erodedCanyon)
                                ), () -> {});
                                node(aftershock, () -> {});
                            });
                        });
                    });
                    node(refraction, () -> {});
                });
                node(volt, () -> {});
            });
            node(sealedConveyor, () -> {
                node(sealedRouter, () -> {
                    node(sealedUnloader, () -> {
                        node(cremator, () -> {});
                        node(pallet,()->{
                            node(crate, () -> {
                                node(cache, () -> {});
                            });
                        });
                    });
                    node(sealedDistributor, () -> {
                        node(massDistributor, () -> {});
                    });
                    node(sealedOverflow, () -> {
                        node(sealedUnderflow, () -> {});
                        node(itemYeeter, () -> {
                            node(itemHopper, () -> {});
                        });
                        node(sealedSorter, () -> {
                            node(sealedInvertedSorter, () -> {});
                        });
                    });
                });
                node(armoredSealedConveyor, () -> {
                    node(steelConveyor, () -> {
                        node(steelRouter, () -> {});
                    });
                });
                node(sealedJunction, () -> {});
            });
            node(lib, Seq.with(
                    new Objectives.OnSector(resurgence)
            ), () -> {
                node(ruinedRepository, Seq.with(
                        new Objectives.OnSector(icyRiver)
                ), () -> {
                    node(arcticArchive, Seq.with(
                            new Objectives.OnSector(bay)
                    ), () -> {});
                });
            });
            node(resurgence, () -> {
                node(twinPass, Seq.with(
                        new Objectives.Research(cupronickelAlloyer),

                        new Objectives.Research(point)
                ), () -> {
                            node(icyRiver, Seq.with(
                                    new Objectives.Research(SolidBoiler)
                            ), () -> {
                                node(floodPlains, Seq.with(
                                        new Objectives.Research(vector)
                                ), () -> {
                                    node(isolatedOutpost, Seq.with(
                                            new Objectives.Research(bulwark)
                                    ), () -> {
                                    node(bay, Seq.with(
                                            new Objectives.Research(vector),
                                            new Objectives.Research(CentrifugalPump)
                                    ), () -> {
                                        node(frigidShores, () -> {
                                            node(blastedDockyards, () -> {
                                                node(Ingress, Seq.with(
                                                        new Objectives.Research(magmaDiffuser),
                                                        new Objectives.SectorComplete(blastedDockyards)
                                                ), () -> {
                                                    node(Torrent, Seq.with(
                                                            new Objectives.Research(inlet),
                                                            new Objectives.Research(plasmaExtractor)
                                                    ), () -> {
                                                        node(FeldsparRavine, Seq.with(
                                                                new Objectives.SectorComplete(Torrent),
                                                                new Objectives.Research(biotiteLeachingVessel)
                                                        ), () -> {
                                                            node(CrystalCaverns, Seq.with(
                                                                    new Objectives.Research(fumeEngine),
                                                                    new Objectives.Research(armoredSealedConveyor),
                                                                    new Objectives.Research(DrillDerrick),
                                                                    new Objectives.Research(beamBore)
                                                            ), () -> {
                                                                node(Ecotone, Seq.with(
                                                                        new Objectives.SectorComplete(CrystalCaverns),
                                                                        new Objectives.Research(hydroxideReactor)
                                                                ), () -> {
                                                                    node(brinePlateau, Seq.with(
                                                                            new Objectives.SectorComplete(Ecotone),
                                                                            new Objectives.Research(truncate),
                                                                            new Objectives.Research(hazeCrackingUnit)
                                                                    ), () -> {
                                                                    });
                                                                });
                                                                node(ripHold, Seq.with(
                                                                        new Objectives.SectorComplete(Ecotone)
                                                                ), () -> {
                                                                });
                                                            });
                                                            node(Grove, Seq.with(
                                                                    new Objectives.Research(UnitBlocks.pugnate),
                                                                    new Objectives.Research(vacuumFreezer),
                                                                    new Objectives.Produce(aluminum)
                                                            ), () -> {
                                                                node(SubmergedCanyon, Seq.with(
                                                                ), () -> {
                                                                    node(GalenaFringe, Seq.with(
                                                                            new Objectives.Research(galena),
                                                                            new Objectives.Research(galenaCrucible),
                                                                            new Objectives.Research(petroleumEngine)
                                                                    ), () -> {
                                                                    });
                                                                    node(verdantShallows, Seq.with(
                                                                            new Objectives.Research(ultrafamicRefinery),
                                                                            new Objectives.Research(DrillDerrick)
                                                                    ), () -> {
                                                                    });
                                                                });
                                                            });
                                                        });
                                                    });
                                                });
                                                node(northGate, Seq.with(
                                                        new Objectives.Research(ferroSiliconFoundry)
                                                ), () -> {
                                                });
                                            });
                                        });
                                        node(erodedCanyon, Seq.with(
                                                new Objectives.Research(ferricGrinder),
                                                new Objectives.Research(thermalCrackingUnit),
                                                new Objectives.Research(combustionHeater)
                                        ), () -> {
                                            node(searedWastes, Seq.with(
                                                    new Objectives.SectorComplete(erodedCanyon),
                                                    new Objectives.Research(thrash)), () -> {
                                                node(basalticPassageways, Seq.with(
                                                        new Objectives.SectorComplete(searedWastes)
                                                ), () -> {
                                                    node(dryRiver, Seq.with(
                                                            new Objectives.SectorComplete(basalticPassageways),
                                                            new Objectives.SectorComplete(northGate),
                                                            new Objectives.Produce(steel)
                                                    ), () -> {});
                                                });
                                            });
                                            node(pipeyard, Seq.with(
                                                    new Objectives.Research(fumeMixer),
                                                    new Objectives.Research(aluminum)
                                            ), () -> {});
                                        });
                                        node(diseasedCleft, Seq.with(
                                                new Objectives.SectorComplete(bay)
                                        ), () -> {
                                            node(fungalTropics, Seq.with(
                                                    new Objectives.SectorComplete(diseasedCleft)
                                            ), () -> {
                                                node(violetValley, Seq.with(
                                                        new Objectives.SectorComplete(fungalTropics),
                                                        new Objectives.SectorComplete(northGate),
                                                        new Objectives.Research(sporeProcessor),
                                                        new Objectives.Research(ferrosilicon)
                                                ), () -> {});
                                                node(miasmicTrenches, () -> {});
                                            });
                                            node(waterfrontFacility, Seq.with(
                                                    new Objectives.Research(UnitBlocks.weld),
                                                    new Objectives.Research(aftershock)
                                            ), () -> {});
                                        });
                                    });
                                    node(mountainsideComplex, Seq.with(
                                            new Objectives.SectorComplete(floodPlains)
                                    ), () -> {
                                        node(lowlandStrait, Seq.with(
                                                new Objectives.SectorComplete(mountainsideComplex),
                                                new Objectives.Research(vector),
                                                new Objectives.Research(SolidBoiler)
                                        ), () -> {
                                        });
                                    });
                                    node(coupledBasin, Seq.with(
                                            new Objectives.SectorComplete(floodPlains)
                                    ), () -> {
                                    });
                                });
                                });
                                node(whitewoods, () -> {});
                            });
                        });
                node(frozenLake, Seq.with(
                ), () -> {
                    node(stormyCoast, Seq.with(
                            new Objectives.Research(pelt),
                            new Objectives.Research(refraction)
                    ), () -> {});
                });
            });

            nodeProduce(silicon, () -> {
                nodeProduce(zinc, () -> {
                    nodeProduce(biotite, () -> {
                        nodeProduce(ferricMatter, () -> {
                            nodeProduce(fumes, () -> {});
                            nodeProduce(ferrosilicon, () -> {});
                            nodeProduce(steel, () -> {
                                nodeProduce(compositeSteel, () -> {});
                                nodeProduce(pitchblende, () -> {
                                    nodeProduce(uranium, () -> {
                                        nodeProduce(thorium, () -> {
                                            nodeProduce(radium, () -> {});
                                        });
                                    });
                                });
                            });
                        });
                        nodeProduce(aluminum, () -> {});
                        nodeProduce(rareSludge, () -> {});
                    });
                    nodeProduce(azurite, () -> {
                        nodeProduce(bauxite, () -> {
                            nodeProduce(galena, () -> {});
                        });
                        nodeProduce(towanite, () -> {
                            nodeProduce(acuminite, () -> {
                                nodeProduce(halite, () -> {});
                            });
                        });
                        nodeProduce(cuprite, () -> {});
                    });
                    nodeProduce(magma, () -> {});
                });
                                nodeProduce(nickel, () -> {
                    nodeProduce(air, () -> {
                        nodeProduce(water, () -> {
                            nodeProduce(halideWater, () -> {
                                nodeProduce(muriaticAcid, () -> {
                                    nodeProduce(hydroxide, () -> {});
                                });
                                nodeProduce(salt, () -> {
                                    nodeProduce(brine, () -> {
                                        nodeProduce(chlorine, () -> {});
                                    });
                                });
                            });
                            nodeProduce(haze, () -> {
                            });
                            nodeProduce(oxygen, () -> {
                                nodeProduce(hydrogen, () -> {});
                            });
                        });
                        nodeProduce(cryogen, () -> {});
                        nodeProduce(nitrogen, () -> {
                            nodeProduce(argon, () -> {});
                        });
                    });
                    nodeProduce(cupronickel, () -> {});
                });
                nodeProduce(copper, () -> {
                    nodeProduce(graphite, () -> {
                        nodeProduce(coal, () -> {
                            nodeProduce(sporePod, () -> {
                                nodeProduce(bioPulp, () -> {});
                            });
                            nodeProduce(brimstone, () -> {});
                        });
                    });
                    nodeProduce(brass, () -> {});
                });
                nodeProduce(lead, () -> {
                    nodeProduce(minium, () -> {
                        nodeProduce(vitriol, () -> {
                            nodeProduce(serpentine, () -> {
                                nodeProduce(magnesiumPowder, () -> {
                                    nodeProduce(hexogen, () -> {});
                                });
                                nodeProduce(pentlandite, () -> {});
                            });
                        });
                    });
                    nodeProduce(metaglass, () -> {
                        nodeProduce(oil, () -> {
                            nodeProduce(petroleum, () -> {
                                nodeProduce(polymer, () -> {});
                            });
                            nodeProduce(methane, () -> {
                                nodeProduce(ammonia, () -> {});
                            });
                        });
                    });
                });
                nodeProduce(sand, () -> {
                    nodeProduce(calcium, () -> {
                        nodeProduce(concrete, () -> {});
                    });
                    nodeProduce(scrap, () -> {
                        nodeProduce(slag, () -> {});
                    });
                    nodeProduce(potassium, () -> {});
                });
            });
            node(siphon, () -> {
                node(siphonRouter, () -> {
                    node(siphonUnderflow, () -> {
                        node(siphonSorter, () -> {});
                    });
                    node(siphonVessel, () -> {
                        node(pipeTank, () -> {
                            node(siphonGullet, () -> {});
                            node(siphonReservoir, () -> {});
                        });
                    });
                    node(pulseSiphon, () -> {
                        node(pipe, () -> {});
                    });
                });
                node(siphonBridge, () -> {
                    node(pulseSiphonBridge, () -> {});
                });
                node(siphonJunction, () -> {});
            });
            node(CentrifugalPump, ()->{
                node(pumpAssembly);
            });
            node(harvester, () -> {
                node(plasmaExtractor, () -> {
                    node(wallExcavator, () -> {});
                    node(beamBore, () -> {});
                });
                node(DrillDerrick, () -> {
                    node(drillRig, () -> {});
                });
                node(ferricGrinder, Seq.with(
                        new Objectives.SectorComplete(bay)
                ), () -> {});
            });
            node(atmosphericIntake, () -> {
                node(magmaTap, Seq.with(
                ), () -> {
                    node(inlet, Seq.with(
                            new Objectives.SectorComplete(Ingress)
                    ), () -> {
                        node(inletArray, () -> {});
                        node(vacuumFreezer, Seq.with(
                                new Objectives.Research(halideWater)
                        ), () -> {});
                    });
                    node(magmaDiffuser, Seq.with(
                    ), () -> {
                        node(fumeFilter, () -> {
                            node(fumeSeparator, () -> {
                                node(fumeMixer, Seq.with(

                                ), () -> {
                                });
                            });
                            node(slagRefinementArray, Seq.with(
                                    new Objectives.Produce(slag)
                            ), () -> {
                                node(glassPulverizer, () -> {});
                            });
                        });
                        node(azuriteKiln, Seq.with(
                                new Objectives.SectorComplete(Ingress)
                        ), () -> {
                            node(biotiteLeachingVessel, Seq.with(
                                    new Objectives.SectorComplete(Torrent)
                            ), () -> {
                                node(galenaCrucible, () -> {});
                                node(towaniteReductionVat, () -> {
                                    node(sporeProcessor, Seq.with(
                                            new Objectives.SectorComplete(diseasedCleft)
                                    ), () -> {
                                        node(gasifier, Seq.with(
                                                new Objectives.Produce(bioPulp)
                                        ), () -> {
                                            node(coalLiquefactor, () -> {});
                                        });
                                        node(algalTerrace, Seq.with(
                                                new Objectives.SectorComplete(ripHold)
                                        ), () -> {});
                                    });
                                });
                                node(bauxiteCentrifuge, () -> {});
                            });
                            node(brassMixingPot, Seq.with(

                            ), () -> {});
                        });
                    });
                    node(thermalEvaporator, Seq.with(
                            new Objectives.SectorComplete(Ingress)
                    ), () -> {
                        node(nuetralizationChamber, Seq.with(
                                new Objectives.Produce(muriaticAcid),
                                new Objectives.Produce(hydroxide)
                        ), () -> {});
                    });
                });
                node(AnnealingOven, () -> {
                    node(scrapCentrifuge, Seq.with(
                            new Objectives.OnSector(frozenLake)
                    ), () -> {
                        node(pnuematicCentrifuge, ()->{
                            node(rotaryKiln);
                        });
                        node(ultrafamicRefinery, () -> {});
                        /*node(filter, Seq.with(
                                new Objectives.SectorComplete(bay)
                        ), () -> {});*/
                    });
                    node(cupronickelAlloyer, Seq.with(
                            new Objectives.SectorComplete(resurgence)
                    ), () -> {
                        node(arcFurnace, () -> {
                            node(SilicaOxidator, () -> {});
                            node(ferroSiliconFoundry, Seq.with(
                                    new Objectives.OnSector(basalticPassageways)
                            ), () -> {
                                node(steelFoundry, Seq.with(
                                    new Objectives.OnSector(northGate)
                            ), () -> {});
                            });
                        });
                        node(convectionHeater, () -> {
                            node(coalHeater, Seq.with(
                                    new Objectives.Produce(oxygen)
                            ), () -> {
                                node(combustionHeater, Seq.with(
                                        new Objectives.Produce(oxygen)
                                ), () -> {});
                            });
                            node(heatChannel, () -> {});
                        });
                    });
                    node(graphiteConcentrator, () -> {
                        node(SolidBoiler, Seq.with(
                                new Objectives.SectorComplete(twinPass)
                        ), () -> {
                            node(solarBoiler, () -> {
                                node(coolingTower, Seq.with(
                                        new Objectives.SectorComplete(searedWastes)
                                ), () -> {});
                            });
                        });
                        node(electrolysisVat, Seq.with(
                                new Objectives.Produce(water)
                        ), () -> {
                            node(haliteRefinery);
                            node(brineElectrolyzer, Seq.with(
                                    new Objectives.Produce(brine)
                            ), () -> {
                                node(brineMixer, () -> {});
                            });
                        });
                        node(thermalCrackingUnit, Seq.with(
                                new Objectives.Produce(oil),
                                new Objectives.SectorComplete(icyRiver)
                        ), () -> {
                            node(ammoniaCompressor, Seq.with(
                                    new Objectives.Produce(methane),
                                    new Objectives.Produce(nitrogen)
                            ), () -> {
                                node(cryogenConditioner);
                            });
                            node(polymerPress, Seq.with(
                                    new Objectives.Produce(petroleum),
                                    new Objectives.OnSector(bay)
                            ), () -> {
                                node(hazeCrackingUnit, () -> {});
                            });
                            node(desulferizationAssembly, () -> {});
                        });
                    });
                });
                node(atmosphericCentrifuge, AlternativeBuildCosts.researchRequirements(atmosphericCentrifuge),
                    Seq.with(AlternativeBuildCosts.researchObjective(atmosphericCentrifuge)), () -> {
                            node(intakeArray, () -> {});
                        });
            });
        });
    }
}
