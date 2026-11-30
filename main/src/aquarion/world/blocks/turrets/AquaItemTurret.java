package aquarion.world.blocks.turrets;

import aquarion.ui.AquaBarHelpers;
import aquarion.world.Uti.AquaStatValues;
import aquarion.world.blocks.heatBlocks.SharedHeat;
import aquarion.world.entities.bullet.AquaBulletType;
import arc.Core;
import arc.math.geom.Vec2;
import arc.struct.IntSet;
import arc.util.io.Reads;
import arc.util.io.Writes;
import mindustry.core.World;
import mindustry.ctype.UnlockableContent;
import mindustry.entities.Fires;
import mindustry.entities.Units;
import mindustry.gen.Fire;
import mindustry.gen.Unit;
import mindustry.graphics.Pal;
import mindustry.io.TypeIO;
import mindustry.type.LiquidStack;
import mindustry.ui.Bar;
import mindustry.world.Tile;
import mindustry.world.blocks.defense.turrets.ItemTurret;
import mindustry.world.consumers.Consume;
import mindustry.world.consumers.ConsumeLiquid;
import mindustry.world.consumers.ConsumeLiquidFilter;
import mindustry.world.consumers.ConsumeLiquids;
import mindustry.world.meta.Stat;
import mindustry.world.meta.StatUnit;

import static mindustry.Vars.tilesize;
import static mindustry.Vars.world;

public class AquaItemTurret extends ItemTurret implements AquaBarHelpers.CustomBarHolder {
    /* If true this turret will be able to extinguish fires if the bullet is applicable*/
    public boolean extinguish = false;
    /* Base Efficiency for heat based turrets.*/
    public float baseHeatEfficiency = 0;
    /* If true this turret will not target enemies and will instead target allied UNITS only, not Buildings. */
     public boolean targetAllied = false;

    public AquaItemTurret(String name) {
        super(name);
        buildType = AquaItemTurretBuild::new;
    }
    @Override
    public void setStats(){
        super.setStats();
        stats.remove(Stat.ammo);
        stats.add(Stat.ammo, AquaStatValues.ammo(ammoTypes, name));
        stats.remove(Stat.maxEfficiency);
        if(baseHeatEfficiency > 0) stats.add(Stat.maxEfficiency, (int)(baseHeatEfficiency*100f), StatUnit.percent);
        if(heatRequirement > 0 && maxHeatEfficiency > 0) stats.add(Stat.maxEfficiency, (int)((maxHeatEfficiency) * 100f), StatUnit.percent);
    }

    @Override
    public void setBars(){
        super.setBars();

        for(Consume consl : consumers){
            if(consl instanceof ConsumeLiquid liq){
                removeBar("liquid-" + liq.liquid.name);
                if(consl.booster){
                    addLiquidBoostBar(liq.liquid);
                } else {
                    addLiquidBar(liq.liquid);
                }
            }else if(consl instanceof ConsumeLiquids multi){
                for(LiquidStack stack : multi.liquids){
                    removeBar("liquid-" + stack.liquid.name);
                    if(consl.booster){
                        addLiquidBoostBar(stack.liquid);
                    }else {
                        addLiquidBar(stack.liquid);
                    }
                }
            }else if(consl instanceof ConsumeLiquidFilter filt){
                if(consl.booster){
                    addLiquidBoostBar(filt::getConsumed);
                }else {
                    addLiquidBar(filt::getConsumed);
                }
            }
        }
        if(heatRequirement > 0){
            addBar("heat", (TurretBuild entity) ->
                    new Bar(() ->
                            Core.bundle.format("bar.heatpercent", (int)entity.heatReq, (int)(Math.min(entity.heatReq / heatRequirement + baseHeatEfficiency, maxHeatEfficiency) * 100)),
                            () -> Pal.lightOrange,
                            () -> entity.heatReq / heatRequirement));
        }
    }
    public class AquaItemTurretBuild extends ItemTurretBuild{
        private Vec2 commandPos;

        @Override
        public byte version(){
            return 3;
        }

        @Override
        public void write(Writes write){
            super.write(write);
            TypeIO.writeVecNullable(write, commandPos);
        }

        @Override
        public void read(Reads read, byte revision){
            super.read(read, revision);
            if(revision >= 3){
                commandPos = TypeIO.readVecNullable(read);
            }
        }

        @Override
        public void onCommand(Vec2 target){
            commandPos = target.cpy();
            this.target = unit;
        }

        @Override
        public Vec2 getCommandPosition(){
            return commandPos;
        }

        @Override
        protected void findTarget(){
            if(commandPos != null){
                target = commandPos.within(x, y, range()) ? unit : null;
                return;
            }
            if(targetAllied){
                target = Units.closest(team, x, y, range(), unit ->
                    unit != null && unit.isValid() && !unit.dead && unit.checkTarget(targetAir, targetGround));
                return;
            }
            if(extinguish && peekAmmo() instanceof AquaBulletType bul && bul.extinguishFires){
                int tx = World.toTile(x), ty = World.toTile(y);
                Fire result = null;
                float mindst = 0f;
                int tr = (int)(range / tilesize);
                for(int x = -tr; x <= tr; x++){
                    for(int y = -tr; y <= tr; y++){
                        Tile other = world.tile(x + tx, y + ty);
                        var fire = Fires.get(x + tx, y + ty);
                        float dst = fire == null ? 0 : dst2(fire);
                        if(other != null && fire != null && other.build != this && Fires.has(other.x, other.y) && dst <= range * range && (result == null || dst < mindst) && (other.build == null || other.team() == team)){
                            result = fire;
                            mindst = dst;
                        }
                    }
                }
                if(result != null){
                    target = result;
                    return;
                }
            }
            super.findTarget();
        }

        @Override
        protected boolean validateTarget(){
            if(commandPos != null) return target != null && commandPos.within(x, y, range());
            if(!targetAllied) return super.validateTarget();
            return target instanceof Unit allied && allied.team == team && allied.isValid() && !allied.dead
                && allied.checkTarget(targetAir, targetGround)
                && allied.within(x, y, range() + allied.hitSize / 2f);
        }

        @Override
        public void targetPosition(mindustry.gen.Posc pos){
            if(commandPos != null){
                targetPos.set(commandPos);
            }else{
                super.targetPosition(pos);
            }
        }

        @Override
        public float calculateHeat(float[] sides, IntSet cameFrom){
            return SharedHeat.adjust(this, sides, super.calculateHeat(sides, cameFrom));
        }

        //Will crash when the new release of Mindustry is made!!!!
        public UnlockableContent getAmmoContent(){
            return ammo.size > 0 ? ((ItemEntry)ammo.peek()).item : null;
        }

        @Override
        public boolean canConsume(){
            //if baseHeatEfficiency is smaller or equal to one, do normal check for heat
            if(baseHeatEfficiency <= 0) {
                if (heatRequirement > 0 && heatReq <= 0f) {
                    return false;
                }
            }
            return true;
        }


        public void updateEfficiencyMultiplier(){
            if(heatRequirement > 0){
                efficiency *= Math.min(Math.max(heatReq / heatRequirement  + baseHeatEfficiency, cheating() ? 1f : 0f), maxHeatEfficiency);
            }

        }
    }

}
