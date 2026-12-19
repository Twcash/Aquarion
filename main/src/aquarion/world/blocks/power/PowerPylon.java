package aquarion.world.blocks.power;

import arc.Core;
import arc.func.Boolf;
import arc.func.Cons;
import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Lines;
import arc.graphics.g2d.TextureRegion;
import arc.math.Angles;
import arc.math.Mathf;
import arc.math.geom.Point2;
import arc.math.geom.Vec2;
import arc.struct.IntSeq;
import arc.struct.ObjectSet;
import arc.util.Eachable;
import arc.util.Time;
import arc.util.Tmp;
import mindustry.entities.units.BuildPlan;
import mindustry.game.Team;
import mindustry.gen.Building;
import mindustry.graphics.Drawf;
import mindustry.graphics.Layer;
import mindustry.graphics.Pal;
import mindustry.ui.Bar;
import mindustry.world.Tile;
import mindustry.world.blocks.power.Battery;
import mindustry.world.blocks.power.PowerGenerator;
import mindustry.world.blocks.power.PowerGraph;
import mindustry.world.blocks.power.PowerNode;
import mindustry.world.meta.Env;
import mindustry.world.modules.PowerModule;

import static mindustry.Vars.*;
import static mindustry.core.Renderer.laserOpacity;

public class PowerPylon extends PowerNode {

    public static BuildPlan otherReq;
    public int returnInt = 0;
    public static ObjectSet<PowerGraph> graphs = new ObjectSet<>();
    public TextureRegion cable;
    public TextureRegion cableEnd;
    public TextureRegion glow;
    public TextureRegion glowBase;
    /** How far the beam is placed within other blocks. 0 is the block's edge, size/2 is the block's center.*/
    public float beamPenetrationOut = 1.5f;
    /** How far the beam is placed within this block. 0 is the edge, size/2 is the center. When connecting to other pylons, their copy of this value is used instead of beamPenetrationOut*/
    public float beamPenetrationIn = 1.5f;
    public float thickness = 5.5f;
    @Override
    public void load(){
        super.load();
        cableEnd = Core.atlas.find(this.name + "-cable-end");
        cable = Core.atlas.find(this.name + "-cable");
        glow = Core.atlas.find(this.name + "-cable-glow");
        glowBase = Core.atlas.find(this.name + "-glow");
    }
    @Override
    public void setBars(){
        super.setBars();
        removeBar("power");
        removeBar("batteries");
        removeBar("connections");
        addBar("power", makePowerBalance());
        addBar("batteries", makeBatteryBalance());

        addBar("connections", entity -> new Bar(() ->
                Core.bundle.format("bar.powerlines", entity.power.links.size, maxNodes),
                () -> Pal.items,
                () -> (float)entity.power.links.size / (float)maxNodes
        ));
    }
    public PowerPylon(String name){
        super(name);
        configurable = false;
        consumesPower = false;
        drawCached = false;
        drawDynamic = true;
        insulated = true;
        outputsPower = false;
        canOverdrive = false;
        swapDiagonalPlacement = true;
        schematicPriority = -10;
        drawDisabled = false;
        envEnabled |= Env.space;
        destructible = true;
        update = true;
        noUpdateDisabled = true;
        //power nodes should not reach out
        connectedPower = false;

        config(Integer.class, (entity, value) -> {
            PowerModule power = entity.power;
            Building other = world.build(value);
            boolean contains = power.links.contains(value), valid = other != null && other.power != null;
            if(contains){
                power.links.removeValue(value);
                if(valid) other.power.links.removeValue(entity.pos());
                PowerGraph newgraph = new PowerGraph();
                newgraph.reflow(entity);
                if(valid && other.power.graph != newgraph){
                    PowerGraph og = new PowerGraph();
                    og.reflow(other);
                }
            }else if(linkValid(entity, other) && valid && power.links.size < maxNodes){

                power.links.addUnique(other.pos());

                if(other.team == entity.team){
                    other.power.links.addUnique(entity.pos());
                }

                power.graph.addGraph(other.power.graph);
            }
        });
        config(Point2[].class, (tile, value) -> {
            IntSeq old = new IntSeq(tile.power.links);
            for(int i = 0; i < old.size; i++){
                configurations.get(Integer.class).get(tile, old.get(i));
            }
            for(Point2 p : value){
                configurations.get(Integer.class).get(tile, Point2.pack(p.x + tile.tileX(), p.y + tile.tileY()));
            }
        });
    }
    public static boolean isAllowedLinkTarget(Building build){
        return build instanceof PowerPylonBuild || build instanceof PowerGenerator.GeneratorBuild || build instanceof Battery.BatteryBuild && build.block.insulated || build instanceof PowerNodeBuild;
    }
    @Override
    public void drawPlace(int x, int y, int rotation, boolean valid){
        Tile tile = world.tile(x, y);

        if(tile == null || !autolink) return;
        Lines.stroke(thickness);
        Draw.color(Pal.placing);
        Drawf.circles(x * tilesize + offset, y * tilesize + offset, laserRange * tilesize);

        getPotentialLinks(tile, player.team(), other -> {
            drawLaser(x * tilesize + offset, y * tilesize + offset, other.x, other.y, size, other.block.size);

            Drawf.square(other.x, other.y, other.block.size * tilesize / 2f + 2f, Pal.place);
        });

        Draw.reset();
    }

    @Override
    public void drawLaser(float x1, float y1, float x2, float y2, int size1, int size2){
        Lines.stroke(thickness);
      float angle1 = Angles.angle(x1, y1, x2, y2),
            vx = Mathf.cosDeg(angle1), vy = Mathf.sinDeg(angle1),
            len1 = size1 * tilesize / 2f - 1.5f, len2 = size2 * tilesize / 2f - 1.5f;
        Lines.line(cable, x1+vx*len1,y1+vy*len1, x2-vx*len2, y2-vy*len2, false);
    }


    @Override
    protected void getPotentialLinks(Tile tile, Team team, Cons<Building> others){
        if(!autolink) return;

        Boolf<Building> valid = other -> other != null && other.tile != tile && (other.block.connectedPower || other.block instanceof PowerPylon) && other.power != null &&
                isAllowedLinkTarget(other) &&
                overlaps(tile.x * tilesize + offset, tile.y * tilesize + offset, other.tile, laserRange * tilesize) && other.team == team &&
                !graphs.contains(other.power.graph) &&
                !(other instanceof PowerPylonBuild obuild && obuild.power.links.size >= ((PowerPylon)obuild.block).maxNodes);

        tempBuilds.clear();
        graphs.clear();

        if(tile.build != null && tile.build.power != null){
            graphs.add(tile.build.power.graph);
        }

        var worldRange = laserRange * tilesize;
        var tree = team.data().buildingTree;
        if(tree != null){
            tree.intersect(tile.worldx() - worldRange, tile.worldy() - worldRange, worldRange * 2, worldRange * 2, build -> {
                if(valid.get(build) && !tempBuilds.contains(build)){
                    tempBuilds.add(build);
                }
            });
        }

        tempBuilds.sort((a, b) -> {
            int type = -Boolean.compare(a.block instanceof PowerPylon, b.block instanceof PowerPylon);
            if(type != 0) return type;
            return Float.compare(a.dst2(tile), b.dst2(tile));
        });

        returnInt = 0;

        tempBuilds.each(valid, t -> {
            if(returnInt ++ < maxNodes){
                graphs.add(t.power.graph);
                others.get(t);
            }
        });
    }
    @Override
    public void drawPlanConfigTop(BuildPlan plan, Eachable<BuildPlan> list){
        if(plan.config instanceof Point2[] ps){
            setupColor(1f);
            for(Point2 point : ps){
                int px = plan.x + point.x, py = plan.y + point.y;
                otherReq = null;
                list.each(other -> {
                    if(other.block != null
                            && (px >= other.x - ((other.block.size-1)/2) && py >= other.y - ((other.block.size-1)/2) && px <= other.x + other.block.size/2 && py <= other.y + other.block.size/2)
                            && other != plan && other.block.hasPower){
                        otherReq = other;
                    }
                });
                if(otherReq == null || otherReq.block == null) continue;

                drawLaser(plan.drawx(), plan.drawy(), otherReq.drawx(), otherReq.drawy(), size, otherReq.block.size);
            }
            Draw.color();
        }
    }

    @Override
    public boolean linkValid(Building tile, Building link, boolean checkMaxNodes){
        if(tile == link || link == null || !link.block.hasPower || !(link.block.connectedPower || link.block instanceof PowerPylon) || tile.team != link.team || (sameBlockConnection && tile.block != link.block)) return false;

        if(overlaps(tile, link, laserRange * tilesize) || (link.block instanceof PowerNode node && overlaps(link, tile, node.laserRange * tilesize))){
            if(checkMaxNodes && link.block instanceof PowerNode node){
                return link.power.links.size < node.maxNodes || link.power.links.contains(tile.pos());
            }
            return isAllowedLinkTarget(link);
        }
        return false;
    }

    public class PowerPylonBuild extends Building{
        public int lastChange = -2;
        @Override
        public void placed(){
            if(net.client() || power.links.size > 0) return;

            getPotentialLinks(tile, team, other -> {
                if(!power.links.contains(other.pos())){
                    configureAny(other.pos());
                }
            });

            super.placed();
        }

        @Override
        public void dropped(){
            power.links.clear();
            updatePowerGraph();
        }

        @Override
        public void drawSelect(){
        }

        @Override
        public void draw(){
            super.draw();
            Draw.color(Color.red);

            Draw.alpha(Mathf.absin(Time.time, 4, 1) * this.power.graph.getSatisfaction()*0.25f);
            Draw.rect(glowBase, x, y, 0);
            Draw.reset();

            if(Mathf.zero(laserOpacity) || isPayload() || team == Team.derelict) return;

            Draw.z(Layer.power);

            for(int i = 0; i < power.links.size; i++){
                Draw.alpha(laserOpacity);
                Building link = world.build(power.links.get(i));

                if(!linkValid(this, link)) continue;

                if(link.block instanceof PowerNode node && node.linkValid(link, this) && link.id >= id) continue;
                float startOffset = this.block.size * tilesize / 2f - beamPenetrationIn;
                float endOffset = link.block.size * tilesize / 2f - ((link.block instanceof PowerPylon pylon)? pylon.beamPenetrationIn : beamPenetrationOut);

                Vec2 dir = Tmp.v1.set(link.x, link.y).sub(x,y).nor();
                Vec2 revDir = Tmp.v4.set(dir).scl(-1);

                Vec2 beamStart = Tmp.v2.set(dir).scl(startOffset).add(x,y);
                Vec2 beamEnd = Tmp.v3.set(revDir).scl(endOffset).add(link.x, link.y);

                Lines.stroke(thickness);

                Lines.stroke(thickness);
                Lines.line(cable, beamStart.x, beamStart.y, beamEnd.x, beamEnd.y, false);
                Draw.rect(cableEnd, beamStart.x, beamStart.y, dir.angle());
                Draw.rect(cableEnd, beamEnd.x, beamEnd.y, revDir.angle());
                Draw.color(Color.red);
                Draw.alpha(Mathf.absin(Time.time, 4, 1) * this.power.graph.getSatisfaction()*0.25f);
                Lines.line(glow, beamStart.x, beamStart.y, beamEnd.x, beamEnd.y, false);
                Draw.reset();
                Draw.blend();
            }

            Draw.reset();
        }

        @Override
        public Point2[] config(){
            Point2[] out = new Point2[power.links.size];
            for(int i = 0; i < out.length; i++){
                out[i] = Point2.unpack(power.links.get(i)).sub(tile.x, tile.y);
            }
            return out;
        }

        @Override
        public void updateTile(){
            super.updateTile();

            //auto-linking is server-authoritative; running it on clients would send a
            //configure packet per candidate per tick and trip the server's packet-spam kick
            if(!net.client() && lastChange != world.tileChanges) {
                lastChange = world.tileChanges;

                if (this.power.links.size < maxNodes) {
                    getPotentialLinks(tile, team, other -> {
                        if (!power.links.contains(other.pos()) && other.power != null) {
                            if (other.power.graph != this.power.graph) {
                                configureAny(other.pos());
                            }
                        }
                    });
                }
            }
        }
    }
}
