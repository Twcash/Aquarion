package aquarion.world.blocks.turrets;

import aquarion.world.Uti.AquaStatValues;
import arc.math.geom.Vec2;
import arc.struct.ObjectMap;
import arc.util.io.Reads;
import arc.util.io.Writes;
import mindustry.gen.Posc;
import mindustry.io.TypeIO;
import mindustry.world.blocks.defense.turrets.PowerTurret;
import mindustry.world.meta.Stat;

public class AquaPowerTurret extends PowerTurret {
    public AquaPowerTurret(String name) {
        super(name);
        buildType = AquaPowerTurretBuild::new;
    }
    @Override
    public void setStats(){
        super.setStats();
        stats.remove(Stat.ammo);
        stats.add(Stat.ammo, AquaStatValues.ammo(ObjectMap.of(this, shootType)));
    }

    public class AquaPowerTurretBuild extends TurretBuild{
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
        protected void findTarget(){
            if(commandPos != null){
                target = commandPos.within(x, y, range()) ? unit : null;
                return;
            }
            super.findTarget();
        }

        @Override
        protected boolean validateTarget(){
            if(commandPos != null) return target != null && commandPos.within(x, y, range());
            return super.validateTarget();
        }

        @Override
        public void targetPosition(Posc pos){
            if(commandPos != null){
                targetPos.set(commandPos);
            }else{
                super.targetPosition(pos);
            }
        }
    }
}
