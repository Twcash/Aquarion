package aquarion.content;

import aquarion.world.blocks.turrets.AquaItemTurret;
import aquarion.world.blocks.turrets.AquaLiquidTurret;
import aquarion.world.graphics.AquaFx;
import mindustry.content.Fx;
import mindustry.content.Planets;
import mindustry.entities.effect.MultiEffect;

import static aquarion.content.AquaPlanets.*;
import static aquarion.world.graphics.AquaPal.tantDarkestTone;

public class AquaTemplates {
    public static class AquaItemTurretTemplate extends AquaItemTurret {
        public AquaItemTurretTemplate(String name) {
            super(name);
            shownPlanets.addAll(fakeSerpulo, fakeErekir ,tantros2, qeraltar);
            squareSprite = false;
            outlineColor = tantDarkestTone;
            destroyEffect = new MultiEffect(AquaFx.factoryDestroy, Fx.dynamicExplosion);
        }
    }

    public static class AquaLiquidTurretTemplate extends AquaLiquidTurret {
        public AquaLiquidTurretTemplate(String name){
            super(name);
            shownPlanets.addAll(fakeSerpulo, fakeErekir, tantros2, qeraltar);
            squareSprite = false;
            outlineColor = tantDarkestTone;
            destroyEffect = new MultiEffect(AquaFx.factoryDestroy, Fx.dynamicExplosion);
        }
    }
}
