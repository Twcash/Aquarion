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
import mindustry.entities.Fires;
import mindustry.entities.Units;
import mindustry.gen.Fire;
import mindustry.gen.Unit;
import mindustry.graphics.Pal;
import mindustry.io.TypeIO;
import mindustry.type.LiquidStack;
import mindustry.ui.Bar;
import mindustry.world.Tile;
import mindustry.world.blocks.defense.turrets.LiquidTurret;
import mindustry.world.consumers.Consume;
import mindustry.world.consumers.ConsumeLiquid;
import mindustry.world.consumers.ConsumeLiquidFilter;
import mindustry.world.consumers.ConsumeLiquids;
import mindustry.world.meta.Stat;
import mindustry.world.meta.StatUnit;

import static mindustry.Vars.tilesize;
import static mindustry.Vars.world;

public class AquaLiquidTurret extends LiquidTurret implements AquaBarHelpers.CustomBarHolder {
    /** Base efficiency granted to heat-consuming turrets. */
    public float baseHeatEfficiency = 0f;
    /** If true, target allied units instead of enemies and buildings. */
    public boolean targetAllied = false;

    public AquaLiquidTurret(String name){
        super(name);
        extinguish = false;
        buildType = AquaLiquidTurretBuild::new;
    }

    @Override
    public void setStats(){
        super.setStats();
        stats.remove(Stat.ammo);
        stats.add(Stat.ammo, AquaStatValues.ammo(ammoTypes, name));
        stats.remove(Stat.maxEfficiency);
        if(baseHeatEfficiency > 0f) stats.add(Stat.maxEfficiency, (int)(baseHeatEfficiency * 100f), StatUnit.percent);
        if(heatRequirement > 0f && maxHeatEfficiency > 0f){
            stats.add(Stat.maxEfficiency, (int)(maxHeatEfficiency * 100f), StatUnit.percent);
        }
    }

    @Override
    public void setBars(){
        super.setBars();

        for(Consume consume : consumers){
            if(consume instanceof ConsumeLiquid liquid){
                removeBar("liquid-" + liquid.liquid.name);
                if(consume.booster){
                    addLiquidBoostBar(liquid.liquid);
                }else{
                    addLiquidBar(liquid.liquid);
                }
            }else if(consume instanceof ConsumeLiquids liquids){
                for(LiquidStack stack : liquids.liquids){
                    removeBar("liquid-" + stack.liquid.name);
                    if(consume.booster){
                        addLiquidBoostBar(stack.liquid);
                    }else{
                        addLiquidBar(stack.liquid);
                    }
                }
            }else if(consume instanceof ConsumeLiquidFilter filter){
                if(consume.booster){
                    addLiquidBoostBar(filter::getConsumed);
                }else{
                    addLiquidBar(filter::getConsumed);
                }
            }
        }

        if(heatRequirement > 0f){
            addBar("heat", (TurretBuild entity) -> new Bar(
                () -> Core.bundle.format("bar.heatpercent", (int)entity.heatReq,
                    (int)(Math.min(entity.heatReq / heatRequirement + baseHeatEfficiency, maxHeatEfficiency) * 100f)),
                () -> Pal.lightOrange,
                () -> entity.heatReq / heatRequirement
            ));
        }
    }

    public class AquaLiquidTurretBuild extends LiquidTurretBuild {
        private Vec2 commandPos;

        @Override
        public byte version(){
            return 2;
        }

        @Override
        public void write(Writes write){
            super.write(write);
            TypeIO.writeVecNullable(write, commandPos);
        }

        @Override
        public void read(Reads read, byte revision){
            super.read(read, revision);
            if(revision >= 2){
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

        @Override
        protected void findTarget(){
            if(commandPos != null){
                target = commandPos.within(x, y, range()) ? unit : null;
                return;
            }

            if(targetAllied){
                target = Units.closest(team, x, y, range(), unit ->
                    unit != null && !unit.dead && unit.checkTarget(targetAir, targetGround));
                return;
            }

            if(extinguish && peekAmmo() instanceof AquaBulletType bullet && bullet.extinguishFires){
                Fire fire = findFireTarget();
                if(fire != null){
                    target = fire;
                    return;
                }
            }

            super.findTarget();
        }

        @Override
        protected boolean validateTarget(){
            if(commandPos != null) return target != null && commandPos.within(x, y, range());
            if(!targetAllied) return super.validateTarget();
            return target instanceof Unit unit && unit.team == team && unit.isValid() && !unit.dead
                && unit.checkTarget(targetAir, targetGround)
                && unit.within(x, y, range() + unit.hitSize / 2f);
        }

        private Fire findFireTarget(){
            int tx = World.toTile(x), ty = World.toTile(y);
            Fire closest = null;
            float closestDistance = Float.MAX_VALUE;
            int tileRange = (int)(range / tilesize);

            for(int dx = -tileRange; dx <= tileRange; dx++){
                for(int dy = -tileRange; dy <= tileRange; dy++){
                    Tile tile = world.tile(tx + dx, ty + dy);
                    if(tile == null || tile.build == this || !Fires.has(tile.x, tile.y)) continue;
                    if(tile.build != null && tile.team() != team) continue;

                    Fire fire = Fires.get(tile.x, tile.y);
                    if(fire == null) continue;

                    float distance = dst2(fire);
                    if(distance <= range() * range() && distance < closestDistance){
                        closest = fire;
                        closestDistance = distance;
                    }
                }
            }
            return closest;
        }

        @Override
        public boolean canConsume(){
            if(baseHeatEfficiency <= 0f && heatRequirement > 0f && heatReq <= 0f) return false;
            return true;
        }

        @Override
        public void updateEfficiencyMultiplier(){
            if(heatRequirement > 0f){
                efficiency *= Math.min(Math.max(heatReq / heatRequirement + baseHeatEfficiency,
                    cheating() ? 1f : 0f), maxHeatEfficiency);
            }
        }
    }
}
