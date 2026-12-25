package aquarion.dialogs;

import aquarion.ModEventHandler;
import aquarion.content.AquaPlanets;
import aquarion.ui.ModSettings;
import aquarion.world.blocks.effect.ResearchServer;
import aquarion.world.graphics.AquaFill;
import arc.Core;
import arc.Events;
import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Lines;
import arc.input.KeyCode;
import arc.math.Angles;
import arc.math.Interp;
import arc.math.Mathf;
import arc.math.geom.Rect;
import arc.math.geom.Vec2;
import arc.scene.Element;
import arc.scene.Group;
import arc.scene.actions.Actions;
import arc.scene.actions.RelativeTemporalAction;
import arc.scene.event.ElementGestureListener;
import arc.scene.event.InputEvent;
import arc.scene.event.InputListener;
import arc.scene.event.Touchable;
import arc.scene.style.TextureRegionDrawable;
import arc.scene.ui.ImageButton;
import arc.scene.ui.Label;
import arc.scene.ui.TextButton.TextButtonStyle;
import arc.scene.ui.layout.Scl;
import arc.scene.ui.layout.Table;
import arc.struct.IntFloatMap;
import arc.struct.ObjectMap;
import arc.struct.ObjectSet;
import arc.struct.Seq;
import arc.util.Align;
import arc.util.Nullable;
import arc.util.Scaling;
import arc.util.Structs;
import mindustry.Vars;
import mindustry.content.TechTree;
import mindustry.content.TechTree.TechNode;
import mindustry.core.UI;
import mindustry.game.EventType.ResearchEvent;
import mindustry.game.EventType.ResetEvent;
import mindustry.game.EventType.UnlockEvent;
import mindustry.game.Objectives.Objective;
import mindustry.gen.Icon;
import mindustry.gen.Sounds;
import mindustry.gen.Tex;
import mindustry.graphics.Drawf;
import mindustry.graphics.Pal;
import mindustry.type.*;
import mindustry.ui.Fonts;
import mindustry.ui.ItemsDisplay;
import mindustry.ui.Styles;
import mindustry.ui.dialogs.BaseDialog;
import mindustry.ui.layout.TreeLayout.TreeNode;

import static mindustry.Vars.*;
import static mindustry.gen.Tex.buttonDown;
import static mindustry.gen.Tex.buttonOver;

public class AquaResearchDialog extends BaseDialog {
    public static boolean debugShowRequirements = false;
    public static boolean autoResearch = false;

    public final float nodeSize = Scl.scl(60f);
    public ObjectSet<TechTreeNode> nodes = new ObjectSet<>();
    public TechTreeNode root = new TechTreeNode(TechTree.roots.first(), null);
    public TechNode lastNode = root.node;
    public Rect bounds = new Rect();
    public ItemsDisplay itemDisplay;
    public View view;

    /**Period of the arrow in seconds; i.e. the amount of time it takes for the arrow to go from the start of the line to the end*/
    public double arrowPeriod = 60 * 4;

    //temporary points
    public static Vec2 v1 = new Vec2(), v2 = new Vec2(), v3 = new Vec2(), v4 = new Vec2(), offset = new Vec2(),
            v5 = new Vec2();

    /**The spacings between depth layers. Used to align layers.*/
    public IntFloatMap spacings = new IntFloatMap();

    /**The radii of each depth layer. Used to align layers.*/
    public IntFloatMap radii = new IntFloatMap();

    public void autoSpend() {
        if (!Vars.state.isCampaign() || Vars.state.getSector() == null) return;
        Sector sector = Vars.state.getSector();
        ObjectMap<Item, Integer> sectorResearch = ResearchServer.getSectorResearch(sector);
        if (sectorResearch == null || sectorResearch.isEmpty()) return;

        TechNode planetTree = sector.planet.techTree;
        if(planetTree != null) spendRecursive(planetTree, sector, sectorResearch);
    }

    private void spendRecursive(TechNode node, Sector sector, ObjectMap<Item, Integer> research) {
        if (node == null) return;

        // only recurse into children if this node is unlocked
        if (!node.content.locked()) {
            for (TechNode child : node.children) {
                spendRecursive(child, sector, research);
            }
            return;
        }

        // check objectives — must be complete before we can research
        if (node.objectives.contains(o -> !o.complete())) {
            return;
        }

        if (node.requirements.length == 0) {
            node.content.unlock();
            node.save();
            for (TechNode child : node.children) {
                spendRecursive(child, sector, research);
            }
            return;
        }

        boolean allComplete = true;
        for (int i = 0; i < node.requirements.length; i++) {
            int remaining = node.requirements[i].amount - node.finishedRequirements[i].amount;
            if (remaining <= 0) continue;
            allComplete = false;

            Item item = node.requirements[i].item;
            int available = research.get(item, 0);
            int used = Math.min(remaining, available);
            if (used > 0) {
                node.finishedRequirements[i].amount += used;
                ResearchServer.removeResearch(sector, item, used);
                research.put(item, available - used);
            }
        }

        if (allComplete) {
            node.content.unlock();
            node.save();
        }

        for (TechNode child : node.children) {
            spendRecursive(child, sector, research);
        }
    }

    public Seq<TechTreeNode> tmp1 = new Seq<>(), tmp2 = new Seq<>();

    public ItemSeq items;

    private boolean showTechSelect;
    private boolean needsRebuild;

    public AquaResearchDialog() {
        super("");
        Vars.ui.research.fill(t -> t.update(() -> {
            if (Vars.ui.research.root.node == AquaPlanets.tantros2.techTree && Vars.ui.research.root.node == AquaPlanets.fakeSerpulo.techTree) {
                Vars.ui.research.hide(Actions.fadeOut(0f));
                ModEventHandler.techDialog.show();
            }
        }));
        Events.on(ResetEvent.class, e -> hide());

        Events.on(UnlockEvent.class, e -> {
            if (net.client() && !needsRebuild) {
                needsRebuild = true;
                Core.app.post(() -> {
                    needsRebuild = false;

                    checkNodes(root);
                    view.hoverNode = null;
                    treeLayout();
                    view.rebuild();
                    Core.scene.act();
                });
            }
        });

        titleTable.remove();
        titleTable.clear();
        titleTable.top();
        titleTable.button(b -> {
            //TODO custom icon here.
            b.imageDraw(() -> root.node.icon()).padRight(8).size(iconMed);
            b.add().growX();
            b.label(() -> root.node.localizedName()).color(Pal.heal);
            b.add().growX();
            b.add().size(iconMed);
        }, () -> new BaseDialog("@techtree.select") {{
            cont.pane(t -> t.table(Tex.button, in -> {
                in.defaults().width(300f).height(60f);
                for (TechNode node : TechTree.roots) {
                    if (node.requiresUnlock && !node.content.unlockedHost() && node != getPrefRoot()) continue;

                    //TODO toggle
                    in.button(node.localizedName(), node.icon(), Styles.flatTogglet, iconMed, () -> {
                        if (node == lastNode) {
                            return;
                        }

                        rebuildTree(node);
                        hide();
                    }).marginLeft(12f).checked(node == lastNode).row();
                }
            }));

            addCloseButton();
        }}.show()).visible(() -> showTechSelect = TechTree.roots.count(node -> !(node.requiresUnlock && !node.content.unlockedHost())) > 1).minWidth(300f);

        margin(0f).marginBottom(8);
        cont.stack(titleTable, view = new View(), itemDisplay = new ItemsDisplay()).grow();
        itemDisplay.visible(() -> !net.client());

        titleTable.toFront();

        shouldPause = true;

        onResize(this::checkMargin);

        shown(() -> {
            checkMargin();
            Core.app.post(this::checkMargin);

            Planet currPlanet = ui.planet.isShown() ?
                    ui.planet.state.planet :
                    state.isCampaign() ? state.rules.sector.planet : null;

            if (currPlanet != null && currPlanet.techTree != null) {
                switchTree(currPlanet.techTree);
            }
            rebuildItems();

            checkNodes(root);
            treeLayout();

            view.hoverNode = null;
            view.infoTable.remove();
            view.infoTable.clear();
        });


        addCloseButton();


        buttons.button("@database", Icon.book, () -> {
            hide();
            ui.database.show();
        }).size(210f, 64f).name("database");

        buttons.button(Icon.wrench, Styles.clearNoneTogglei, iconMed, () -> autoResearch = !autoResearch).checked(b -> autoResearch).size(64f).name("autoResearch").tooltip("Auto-research");

        //scaling/drag input
        addListener(new InputListener() {
            @Override
            public boolean scrolled(InputEvent event, float x, float y, float amountX, float amountY) {
                view.setScale(Mathf.clamp(view.scaleX - amountY / 10f * view.scaleX, 0.25f, 1f));
                view.setOrigin(Align.center);
                view.setTransform(true);
                return true;
            }

            @Override
            public boolean mouseMoved(InputEvent event, float x, float y) {
                view.requestScroll();
                return super.mouseMoved(event, x, y);
            }
        });

        touchable = Touchable.enabled;

        addCaptureListener(new ElementGestureListener() {
            @Override
            public void zoom(InputEvent event, float initialDistance, float distance) {
                if (view.lastZoom < 0) {
                    view.lastZoom = view.scaleX;
                }

                view.setScale(Mathf.clamp(distance / initialDistance * view.lastZoom, 0.25f, 1f));
                view.setOrigin(Align.center);
                view.setTransform(true);
            }

            @Override
            public void touchUp(InputEvent event, float x, float y, int pointer, KeyCode button) {
                view.lastZoom = view.scaleX;
            }

            @Override
            public void pan(InputEvent event, float x, float y, float deltaX, float deltaY) {
                view.panX += deltaX / view.scaleX;
                view.panY += deltaY / view.scaleY;
                view.moved = true;
                view.clamp();
            }
        });
    }

    void checkMargin() {
        if (Core.graphics.isPortrait() && showTechSelect) {
            itemDisplay.marginTop(60f);
        } else {
            itemDisplay.marginTop(0f);
        }
        itemDisplay.invalidate();
        itemDisplay.layout();
    }

    public void rebuildItems() {
        items = new ItemSeq() {
            {
                ObjectMap<Item, Integer> allResearch = ResearchServer.getAllResearch();
                for (ObjectMap.Entry<Item, Integer> entry : allResearch) {
                    values[entry.key.id] += Math.max(entry.value, 0);
                    total += Math.max(entry.value, 0);
                }
            }

            @Override
            public void add(Item item, int amount) {
                if (amount < 0) {
                    ResearchServer.removeResearch(item, -amount);
                }

                super.add(item, amount);
            }
        };

        itemDisplay.rebuild(items);
    }

    public @Nullable TechNode getPrefRoot() {
        Planet currPlanet = ui.planet.isShown() ?
                ui.planet.state.planet :
                state.isCampaign() ? state.rules.sector.planet : null;
        return currPlanet == null ? null : currPlanet.techTree;
    }

    public void switchTree(TechNode node) {
        if (lastNode == node || node == null) return;
        nodes.clear();
        root = new TechTreeNode(node, null);
        lastNode = node;
        view.rebuildAll();

        rebuildItems();
    }

    public void rebuildTree(TechNode node) {
        switchTree(node);
        view.panX = 0f;
        view.panY = -200f;
        view.setScale(1f);

        view.hoverNode = null;
        view.infoTable.remove();
        view.infoTable.clear();

        checkNodes(root);
        treeLayout();
    }

    /**First pass, gather the leaf counts from the tree.*/
    int precomputeLeaves(TechTreeNode node){
        int sum = 0;
        for(TechTreeNode child : node.children){
            sum += precomputeLeaves(child);
        }
        if(node.children.length == 0) sum = 1;
        node.leaves = sum;
        return node.leaves;
    }

    /**First pass, gather the weights and depths of the nodes.*/
    void precomputeWeights(TechTreeNode node, int depth){
        node.depth = depth - 1;

        node.totalWeight = 1;
        for(int i = 0; i < node.children.length; i++){
            TechTreeNode child = node.children[i];
            precomputeWeights(child, depth + 1);
            child.weight = child.leaves + 2;
            node.totalWeight += child.weight;
        }
        if(node.totalWeight < 1) node.totalWeight = 1;
    }

    /**Second pass, find the slices and border angles of the nodes in each layer*/
    void precomputeNodeSlices(TechTreeNode node){
        node.leftBorderPos.set(1,0).rotate(node.startAngle).nor();
        node.rightBorderPos.set(1,0).rotate(node.endAngle).nor();

        float angleCursor = node.startAngle;

        //compute node placement angles
        for(int i = 0; i < node.children.length; i++){
            TechTreeNode child = node.children[i];
            float weightRatio = (float) child.weight / (node.totalWeight-1);
            child.angleWidth = (node.endAngle - node.startAngle) * weightRatio;
            float angle = angleCursor + child.angleWidth / 2f;
            child.radAngle = angle * Mathf.degreesToRadians;
            child.startAngle = angleCursor;
            child.endAngle = child.startAngle + child.angleWidth;

            precomputeNodeSlices(child);

            angleCursor += child.angleWidth;
        }

    }

    /**Third pass, find the radius and spacings of the nodes in each layer*/
    void precomputeSpacings(TechTreeNode root){
        int maxDepth = getMaxDepth(root);
        Seq<TechTreeNode> parents = tmp1;
        Seq<TechTreeNode> children = tmp2;
        Seq<TechTreeNode> temp = tmp2;
        parents.clear();
        parents.add(root);
        children.clear();
        for(int depth = 1; depth <= maxDepth; depth++){
            precomputeSpacings(parents, depth);
            for(int i = 0; i < parents.size; i++){
                children.addAll(parents.get(i).children);
            }

            //swap lists
            temp = parents;
            parents = children;
            children = temp;
            children.clear();
        }
    }

    void precomputeSpacings(Seq<TechTreeNode> parents, int depth){

        final float minimumNodeRadius = Mathf.dst(nodeSize,nodeSize) * 2;

        //find the smallest gap between members in this layer of nodes. That angle will determine the radius.
        float smallest = 360;
        for(int parentIndex = 0; parentIndex < parents.size; parentIndex++) {
            TechTreeNode[] children = parents.get(parentIndex).children;
            for (int i = 0; i < children.length; i++) {
                int j = Mathf.mod(i - 1, children.length);
                float angleWidth = (children[i].angleWidth / 2) + (children[j].angleWidth / 2);
                if (smallest > angleWidth) {
                    smallest = angleWidth;
                }
            }
        }

        //compute the radius for this layer
        float lastRadius = computeRadiusAt(depth - 1);
        float fitRadius = Math.max(minimumNodeRadius / (2 * Mathf.sinDeg(smallest)), lastRadius + minimumNodeRadius);
        float spacing = fitRadius - lastRadius;
        spacings.put(depth, spacing);
        radii.put(depth, fitRadius);
    }

    /**Final pass, place nodes in the circle of their chosen radii.*/
    void positionNodes(TechTreeNode node){

        for(int i = 0; i < node.children.length; i++){
            TechTreeNode child = node.children[i];
            float radius = computeRadiusAt(child.depth);

            child.x = Mathf.cos(child.radAngle) * radius;
            child.y = Mathf.sin(child.radAngle) * radius;
            positionNodes(child);
        }
    }

    int getMaxDepth(TechTreeNode node){
        return getMaxDepth(node, 0);
    }

    int getMaxDepth(TechTreeNode node, int depth){
        int max = depth;
        for(TechTreeNode child : node.children){
            max = Math.max(max, getMaxDepth(child, depth + 1));
        }
        return max;
    }
    void treeLayout(){

        // Big brain moment here folks
        layoutTreeRadial(root);

        // Recalculate bounds
        float minx = 0f, miny = 0f, maxx = 0f, maxy = 0f;
        for(TechTreeNode n : nodes){
            if(!n.visible) continue;
            minx = Math.min(n.x - n.width / 2f, minx);
            maxx = Math.max(n.x + n.width / 2f, maxx);
            miny = Math.min(n.y - n.height / 2f, miny);
            maxy = Math.max(n.y + n.height / 2f, maxy);
        }
        bounds = new Rect(minx, miny, maxx - minx, maxy - miny);
    }

    void layoutTreeRadial(TechTreeNode root){

        spacings.clear();
        radii.clear();

        // Center root
        root.x = 0f;
        root.y = 0f;
        root.startAngle = 0;
        root.endAngle = 360;

        //Prepare leaf counts
        precomputeLeaves(root);

        //Prepare weights
        precomputeWeights(root, 1);

        //Prepare borders and slices
        precomputeNodeSlices(root);

        //Get spacings given tree and slices
        precomputeSpacings(root);

        //Given spacings, position nodes
        positionNodes(root);
    }

    void checkNodes(TechTreeNode node) {
        boolean locked = locked(node.node);
        if (!locked && (node.parent == null || node.parent.visible)) node.visible = true;
        node.selectable = selectable(node.node);
        for (TechTreeNode l : node.children) {
            l.visible = !locked && l.parent.visible;
            checkNodes(l);
        }

        itemDisplay.rebuild(items);
    }

    boolean selectable(TechNode node) {
        //there's a desync here as far as sectors go, since the client doesn't know about that, but I'm not too concerned
        return node.content.unlockedHost() || !node.objectives.contains(i -> !i.complete());
    }

    boolean locked(TechNode node) {
        return !node.content.unlockedHost();
    }

    public class TechTreeNode extends TreeNode<TechTreeNode> {
        public final TechNode node;
        public boolean visible = true, selectable = true;

        /**The angle of the leftmost border.*/
        public Vec2 leftBorderPos;

        /**The angle of the rightmost border*/
        public Vec2 rightBorderPos;

        /**The depth of this node in the tree. This is also the number of parents above this node.*/
        public int depth = 0;

        /**The weight of this node and its subtree.*/
        public int weight = 1;

        /**The total weight of this node's children.*/
        public int totalWeight = 1;

        /**The number of leaves this node has.*/
        public int leaves = 1;

        /**The angle of this node from the center of the tree in radians*/
        float radAngle = 0;

        /**The angle of one border of this node to the other*/
        float angleWidth = 360;

        /**The angle of the first border of this node from the center of the tree*/
        float startAngle = 0;

        /**The angle of second border of this node from the center of the tree*/
        float endAngle = 360;

        public TechTreeNode(TechNode node, TechTreeNode parent) {
            this.node = node;
            this.parent = parent;
            this.width = this.height = nodeSize;
            nodes.add(this);
            children = new TechTreeNode[node.children.size];
            for (int i = 0; i < children.length; i++) {
                children[i] = new TechTreeNode(node.children.get(i), this);
            }
            leftBorderPos = new Vec2();
            rightBorderPos = new Vec2();
        }
    }


    public class View extends Group {
        public float panX = 0, panY = -200, lastZoom = -1;
        public boolean moved = false;
        public ImageButton hoverNode;
        public Table infoTable = new Table();

        {
            rebuildAll();
        }

        public void rebuildAll() {
            clear();
            hoverNode = null;
            infoTable.clear();
            infoTable.touchable = Touchable.enabled;

            for (TechTreeNode node : nodes) {
                ImageButton button = new ImageButton(node.node.content.uiIcon, Styles.nodei);
                button.resizeImage(32);
                button.getImage().setScaling(Scaling.fit);
                button.visible(() -> node.visible);
                if (!net.client()) {
                    button.clicked(() -> {
                        if (moved) return;

                        if (mobile) {
                            hoverNode = button;
                            rebuild();
                            float right = infoTable.getRight();
                            if (right > Core.graphics.getWidth()) {
                                float moveBy = right - Core.graphics.getWidth();
                                addAction(new RelativeTemporalAction() {
                                    {
                                        setDuration(0.1f);
                                        setInterpolation(Interp.fade);
                                    }

                                    @Override
                                    protected void updateRelative(float percentDelta) {
                                        panX -= moveBy * percentDelta;
                                    }
                                });
                            }
                        } else if (canSpend(node.node) && locked(node.node)) {
                            spend(node.node);
                        }
                    });
                }

                button.hovered(() -> {
                    if (!mobile && hoverNode != button && node.visible) {
                        hoverNode = button;
                        rebuild();
                    }
                });
                button.exited(() -> {
                    if (!mobile && hoverNode == button && !infoTable.hasMouse() && !hoverNode.hasMouse()) {
                        hoverNode = null;
                        rebuild();
                    }
                });
                button.touchable(() -> !node.visible ? Touchable.disabled : Touchable.enabled);
                button.userObject = node.node;
                button.setSize(nodeSize);
                button.update(() -> {
                    button.setDisabled(net.client() && !mobile);
                    float offset = (Core.graphics.getHeight() % 2) / 2f;
                    button.setPosition(node.x + panX + width / 2f, node.y + panY + height / 2f + offset, Align.center);
                    button.getStyle().up = !locked(node.node) ? Tex.buttonOver : !selectable(node.node) || (!canSpend(node.node) && !net.client()) ? Tex.buttonRed : Tex.button;

                    ((TextureRegionDrawable) button.getStyle().imageUp).setRegion(node.selectable ? node.node.content.uiIcon : Icon.lock.getRegion());
                    button.getImage().setColor(!locked(node.node) ? Color.white : node.selectable ? Color.gray : Pal.gray);
                    button.getImage().layout();
                });
                addChild(button);
            }

            if (mobile) {
                addListener(new InputListener(){
                    @Override
                    public boolean touchDown(InputEvent event, float x, float y, int pointer, KeyCode button){
                        if(pointer == -1) return false;
                        Element e = Core.scene.hit(Core.input.mouseX(pointer), Core.input.mouseY(pointer), true);
                        if(e == View.this){
                            hoverNode = null;
                            rebuild();
                        }

                        return false;
                    }
                });
            }

            setOrigin(Align.center);
            setTransform(true);
            released(() -> moved = false);
        }

        void clamp() {
            float pad = nodeSize;

            float ox = width / 2f, oy = height / 2f;
            float rx = bounds.x + panX + ox, ry = panY + oy + bounds.y;
            float rw = bounds.width, rh = bounds.height;
            rx = Mathf.clamp(rx, -rw + pad, Core.graphics.getWidth() - pad);
            ry = Mathf.clamp(ry, -rh + pad, Core.graphics.getHeight() - pad);
            panX = rx - bounds.x - ox;
            panY = ry - bounds.y - oy;
        }

        boolean canSpend(TechNode node) {
            if (!selectable(node) || net.client()) return false;

            if (node.requirements.length == 0) return true;

            //can spend when there's at least 1 item that can be spent (non complete)
            for (int i = 0; i < node.requirements.length; i++) {
                if (node.finishedRequirements[i].amount < node.requirements[i].amount && items.has(node.requirements[i].item)) {
                    return true;
                }
            }

            //can always spend when locked
            return node.content.locked();
        }

        void spend(TechNode node) {
            if (net.client()) return;

            boolean complete = true;

            boolean[] shine = new boolean[node.requirements.length];
            boolean[] usedShine = new boolean[content.items().size];

            for (int i = 0; i < node.requirements.length; i++) {
                ItemStack req = node.requirements[i];
                ItemStack completed = node.finishedRequirements[i];

                //amount actually taken from inventory
                int used = Math.max(Math.min(req.amount - completed.amount, items.get(req.item)), 0);
                items.remove(req.item, used);
                completed.amount += used;

                if (used > 0) {
                    shine[i] = true;
                    usedShine[req.item.id] = true;
                }

                //disable completion if the completed amount has not reached requirements
                if (completed.amount < req.amount) {
                    complete = false;
                }
            }

            if (complete) {
                unlock(node);
            }

            node.save();

            //??????
            Core.scene.act();
            rebuild(shine);
            itemDisplay.rebuild(items, usedShine);
            checkMargin();
        }

        void unlock(TechNode node) {
            node.content.unlock();

            //unlock parent nodes in multiplayer.
            TechNode parent = node.parent;
            while (parent != null) {
                parent.content.unlock();
                parent = parent.parent;
            }

            checkNodes(root);
            hoverNode = null;
            treeLayout();
            rebuild();
            Core.scene.act();
            Sounds.uiUnlock.play();
            Events.fire(new ResearchEvent(node.content));
        }

        void rebuild() {
            rebuild(null);
        }

        //pass an array of stack indexes that should shine here
        void rebuild(@Nullable boolean[] shine) {
            ImageButton button = hoverNode;

            infoTable.remove();
            infoTable.clear();
            infoTable.update(null);
            infoTable.touchable = Touchable.enabled;

            if (button == null) return;

            TechNode node = (TechNode) button.userObject;

            infoTable.addListener(new InputListener() {
                @Override
                public void exit(InputEvent event, float x, float y, int pointer, Element fromActor) {
                    Element e = Core.scene.hit(Core.input.mouseX(pointer == -1 ? 0 : pointer), Core.input.mouseY(pointer == -1 ? 0 : pointer), true);

                    if (hoverNode == button && !(e != null && (e == infoTable || e.isDescendantOf(infoTable) || e == hoverNode || e.isDescendantOf(hoverNode))) && (Core.app.isDesktop() || pointer == 0)) {
                        hoverNode = null;
                        rebuild();
                    }
                }
            });

            infoTable.update(() -> infoTable.setPosition(button.x + button.getWidth(), button.y + button.getHeight(), Align.topLeft));

            infoTable.left();
            infoTable.background(Tex.button).margin(8f);

            boolean selectable = selectable(node);

            infoTable.table(b -> {
                b.left();
                b.margin(0).left().defaults().left();
                if (selectable) {
                    b.button(Icon.info, Styles.nodei, () -> ui.content.show(node.content)).width(0).left().top();
                }
                b.add().grow();
                b.table(desc -> {
                    desc.left().defaults().left();
                    desc.add(selectable ? node.content.localizedName : "[accent]???[]");
                    desc.row();
                    if (locked(node) || (debugShowRequirements && !net.client())) {

                        if (net.client()) {
                            desc.add("@locked").color(Pal.remove);
                        } else {
                            desc.table(t -> {
                                t.left();
                                if (selectable) {

                                    //check if there is any progress, add research progress text
                                    if (Structs.contains(node.finishedRequirements, s -> s.amount > 0)) {
                                        float sum = 0f, used = 0f;
                                        boolean shiny = false;

                                        for (int i = 0; i < node.requirements.length; i++) {
                                            sum += node.requirements[i].item.cost * node.requirements[i].amount;
                                            used += node.finishedRequirements[i].item.cost * node.finishedRequirements[i].amount;
                                            if (shine != null) shiny |= shine[i];
                                        }

                                        Label label = t.add(Core.bundle.format("research.progress", Math.min((int) (used / sum * 100), 99))).left().get();

                                        if (shiny) {
                                            label.setColor(Pal.accentBack);
                                            label.actions(Actions.color(Pal.accent, 0.75f, Interp.fade));
                                        } else {
                                            label.setColor(Pal.darkerGray);
                                        }

                                        t.row();
                                    }

                                    for (int i = 0; i < node.requirements.length; i++) {
                                        ItemStack req = node.requirements[i];
                                        ItemStack completed = node.finishedRequirements[i];

                                        //skip finished stacks
                                        if (req.amount <= completed.amount && !debugShowRequirements) continue;
                                        boolean shiny = shine != null && shine[i];

                                        t.table(list -> {
                                            int reqAmount = debugShowRequirements ? req.amount : req.amount - completed.amount;

                                            list.left();
                                            list.image(req.item.uiIcon).size(8 * 3).padRight(3);
                                            list.add(req.item.localizedName).color(Color.lightGray);
                                            Label label = list.label(() -> " " +
                                                    UI.formatAmount(Math.min(items.get(req.item), reqAmount)) + " / "
                                                    + UI.formatAmount(reqAmount)).get();

                                            Color targetColor = items.has(req.item) ? Pal.lightishGray : Pal.darkerGray;

                                            if (shiny) {
                                                label.setColor(Color.white);
                                                label.actions(Actions.color(targetColor, 0.75f, Interp.fade));
                                            } else {
                                                label.setColor(targetColor);
                                            }

                                        }).fillX().left();
                                        t.row();
                                    }
                                }
                            });
                            if(node.objectives.size > 0){
                                desc.row();
                                desc.add("@complete").colspan(2).left();
                                desc.row();
                                desc.table(r -> {
                                    for(Objective objective : node.objectives){
                                        r.add("> " + objective.display()).color(Color.lightGray).left();
                                        r.image(objective.complete() ? Icon.ok : Icon.cancel,
                                            objective.complete() ? Pal.heal : Pal.health).padLeft(3);
                                        r.row();
                                    }
                                });
                            }
                        }
                    } else {
                        desc.add("@completed").colspan(2).left();
                        desc.row();
                        if (node.objectives.size > 0) {
                            desc.table(r -> {
                                for (Objective o : node.objectives) {
                                    r.add("> " + o.display()).color(Color.darkGray).left();
                                    r.image(o.complete() ? Icon.ok : Icon.cancel, Color.darkGray).padLeft(3);
                                    r.row();
                                }
                            });
                        }
                    }
                    desc.row();
                    desc.add().padTop(5); //adjust this too for spacing between research req and the thingy above
                    desc.row().left();

                }).pad(9);

                if (mobile && locked(node) && !net.client()) {
                    b.row();
                    b.button("@research", Icon.ok, new TextButtonStyle() {{
                        disabled = Tex.button;
                        font = Fonts.def;
                        fontColor = Color.white;
                        disabledFontColor = Color.gray;
                        up = buttonOver;
                        over = buttonDown;
                    }}, () -> spend(node)).disabled(i -> !canSpend(node)).growX().height(44f).colspan(3);
                }
            });
            if (node.content.description != null && node.content.inlineDescription && selectable) {
                infoTable.row();
                infoTable.table(t -> t.margin(3f).left().labelWrap(node.content.displayDescription()).color(Color.lightGray).maxWidth(infoTable.getMinWidth())).left();
            }

            addChild(infoTable);

            checkMargin();
            Core.app.post(AquaResearchDialog.this::checkMargin);

            infoTable.pack();
            infoTable.act(Core.graphics.getDeltaTime());
        }

        @Override
        public void drawChildren() {
            clamp();
            Draw.sort(true);
            float offsetX = panX + width / 2f, offsetY = panY + height / 2f;
            offset.set(offsetX, offsetY);
            int maxDepth = getMaxDepth(root);

            Draw.z(0f);



            for(int i = 1; i <= maxDepth; i++){
                float radius = computeRadiusAt(i);
                float cx = panX + width / 2f;
                float cy = panY + height / 2f;

                Draw.color(Pal.darkerGray);
                Lines.stroke(12f);
                Lines.circle(cx, cy, radius);

                // Dashed echo rings — apply parallax scaling
                for(int e = 1; e <= 3; e++){
                    float parallax = 1f / (e + 1f);
                    float px = panX * parallax + width / 2f;
                    float py = panY * parallax + height / 2f;

                    Draw.color(Pal.darkestGray.a(1f / (e * 1.5f)));
                    Lines.stroke(10f / e);

                    Lines.dashCircle(px, py, radius);
                }
            }
            Draw.color();
            for (TechTreeNode node : nodes) {
                if (!node.visible) continue;
                //float radius = spacing * 4;
                float cx = panX/3f + width / 2f;
                float cy = panY/3f + height / 2f;
                Draw.color(Pal.darkestGray.a(1f / (3 * 1.5f)));
                Lines.stroke(12f);
                Lines.dashLine(node.x+offsetX, node.y+offsetY, node.x+cx, node.y+cy, 10);
                if(ModSettings.getDebugResearchRendering()) {
                    float nodeRadius = computeRadiusAt(node.depth);
                    float nodeSpacing = spacings.get(node.depth + 1, 0);
                    float measure = Angles.angleDist(node.leftBorderPos.angle(),node.rightBorderPos.angle());

                    v1.set(node.leftBorderPos).scl(nodeRadius).add(offsetX, offsetY);
                    v2.set(node.leftBorderPos).scl(nodeSpacing).add(v1);

                    v3.set(node.rightBorderPos).scl(nodeRadius).add(offsetX, offsetY);
                    v4.set(node.rightBorderPos).scl(nodeSpacing).add(v3);

                    if(!locked(node.node)){
                        Draw.color(Pal.accentBack);
                        AquaFill.arcSlice(
                                offset,
                                measure,
                                v5.set(node.x, node.y).angle(),
                                nodeRadius,
                                nodeRadius + nodeSpacing,
                                Mathf.ceil(Mathf.PI * (nodeRadius + nodeSpacing) / 500)
                        );
                    }

                    Draw.color(Color.red);
                    Lines.line(v1.x, v1.y, v2.x, v2.y);
                    Lines.line(v3.x, v3.y, v4.x, v4.y);
                }

                for (TechTreeNode child : node.children) {
                    if (!child.visible) continue;
                    boolean lock = locked(node.node) || locked(child.node);
                    Draw.z(lock ? 1f : 2f);

                    Lines.stroke(Scl.scl(4f), lock ? Pal.darkerGray : Pal.accent);
                    Draw.alpha(parentAlpha);
                    float dist = Mathf.dst(node.x + offsetX, node.y + offsetY, child.x + offsetX, child.y + offsetY);
                    int divisions = Math.max(1, (int) (dist / 20f));
                    if (lock) {
                        Lines.dashLine(node.x + offsetX, node.y + offsetY, child.x + offsetX, child.y + offsetY, divisions);
                    } else {
                        Lines.line(node.x + offsetX, node.y + offsetY, child.x + offsetX, child.y + offsetY);
                        float progress = (float)(((System.nanoTime() / (1e9/60)) % arrowPeriod) / arrowPeriod);
                        float arrowX = Mathf.lerp(node.x + offsetX, child.x + offsetX, progress);
                        float arrowY = Mathf.lerp(node.y + offsetY, child.y + offsetY, progress);
                        float angle = Angles.angle(node.x + offsetX, node.y + offsetY, child.x + offsetX, child.y + offsetY);
                        float size = 18f;
                        float base = size * 0.5f;
                        Drawf.tri(arrowX, arrowY, size, base, angle);
                    }
                }

            }

            Draw.sort(false);
            Draw.reset();
            super.drawChildren();
            Draw.color(Pal.accent);

        }
    }

    public float computeRadiusAt(int depth){
        return radii.get(depth, 0);
    }
}
