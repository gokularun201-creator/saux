package com.wangzan101.mika.core.screen.uistate;

import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ScreenMap.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ$\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\tH\u0002J\u0016\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\tH\u0002J\u0018\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/ScreenMap;", "", "<init>", "()V", "json", "Lkotlinx/serialization/json/JsonObject;", "screen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", OptionalModuleUtils.OCR, "", "Lcom/wangzan101/mika/core/screen/uistate/VisibleTextLine;", "containsMost", "", "box", "", "line", "area", "", "bounds", "isAncestor", "parent", "", "child", "PositionedNode", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenMap {
    public static final ScreenMap INSTANCE = new ScreenMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ScreenMap.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/ScreenMap$PositionedNode;", "", "path", "", "node", "Lcom/wangzan101/mika/core/screen/uistate/UiTreeNode;", "layer", "", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/screen/uistate/UiTreeNode;I)V", "getPath", "()Ljava/lang/String;", "getNode", "()Lcom/wangzan101/mika/core/screen/uistate/UiTreeNode;", "getLayer", "()I", "area", "", "getArea", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class PositionedNode {
        private final int layer;
        private final UiTreeNode node;
        private final String path;

        public static /* synthetic */ PositionedNode copy$default(PositionedNode positionedNode, String str, UiTreeNode uiTreeNode, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = positionedNode.path;
            }
            if ((i2 & 2) != 0) {
                uiTreeNode = positionedNode.node;
            }
            if ((i2 & 4) != 0) {
                i = positionedNode.layer;
            }
            return positionedNode.copy(str, uiTreeNode, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final UiTreeNode getNode() {
            return this.node;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getLayer() {
            return this.layer;
        }

        public final PositionedNode copy(String path, UiTreeNode node, int layer) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(node, "node");
            return new PositionedNode(path, node, layer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PositionedNode)) {
                return false;
            }
            PositionedNode positionedNode = (PositionedNode) other;
            return Intrinsics.areEqual(this.path, positionedNode.path) && Intrinsics.areEqual(this.node, positionedNode.node) && this.layer == positionedNode.layer;
        }

        public int hashCode() {
            return (((this.path.hashCode() * 31) + this.node.hashCode()) * 31) + Integer.hashCode(this.layer);
        }

        public String toString() {
            return "PositionedNode(path=" + this.path + ", node=" + this.node + ", layer=" + this.layer + ")";
        }

        public PositionedNode(String path, UiTreeNode node, int i) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(node, "node");
            this.path = path;
            this.node = node;
            this.layer = i;
        }

        public final int getLayer() {
            return this.layer;
        }

        public final UiTreeNode getNode() {
            return this.node;
        }

        public final String getPath() {
            return this.path;
        }

        public final long getArea() {
            return ScreenMap.INSTANCE.area(this.node.getBounds());
        }
    }

    private ScreenMap() {
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0218  */
    /* JADX WARN: Code duplicated, block: B:84:0x0236  */
    public final JsonObject json(ScreenSnapshot screen, List<VisibleTextLine> ocr) {
        int i;
        Integer numValueOf;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        String path;
        Object obj;
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(ocr, "ocr");
        Integer num = null;
        if (screen.getWeb() != null || screen.getWindows().isEmpty() || ocr.isEmpty()) {
            return null;
        }
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        Iterator<T> it = screen.getWindows().iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            UiWindowTree uiWindowTree = (UiWindowTree) it.next();
            for (Object obj2 : uiWindowTree.getNodes()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                json$lambda$3$visit(listCreateListBuilder, "w" + uiWindowTree.getId() + "/" + i, (UiTreeNode) obj2, uiWindowTree.getLayer());
                i = i2;
            }
        }
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : listBuild) {
            PositionedNode positionedNode = (PositionedNode) obj3;
            if (!positionedNode.getNode().getSecret() && positionedNode.getNode().getEnabled() && (positionedNode.getNode().getClickable() || positionedNode.getNode().getEditable() || positionedNode.getNode().getCheckable())) {
                arrayList.add(obj3);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return null;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Object obj4 : ocr) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final VisibleTextLine visibleTextLine = (VisibleTextLine) obj4;
            Iterator it2 = SequencesKt.filter(CollectionsKt.asSequence(listBuild), new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.ScreenMap$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return Boolean.valueOf(ScreenMap.json$lambda$13$lambda$5(visibleTextLine, (ScreenMap.PositionedNode) obj5));
                }
            }).iterator();
            if (it2.hasNext()) {
                numValueOf = Integer.valueOf(((PositionedNode) it2.next()).getLayer());
                while (it2.hasNext()) {
                    Integer numValueOf2 = Integer.valueOf(((PositionedNode) it2.next()).getLayer());
                    if (numValueOf.compareTo(numValueOf2) < 0) {
                        numValueOf = numValueOf2;
                    }
                }
            } else {
                numValueOf = num;
            }
            Integer num2 = numValueOf;
            if (num2 != null) {
                int iIntValue = num2.intValue();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj5 : arrayList2) {
                    PositionedNode positionedNode2 = (PositionedNode) obj5;
                    if (positionedNode2.getLayer() == iIntValue && INSTANCE.containsMost(positionedNode2.getNode().getBounds(), visibleTextLine.getBounds())) {
                        arrayList3.add(obj5);
                    }
                }
                final Comparator comparator = new Comparator() { // from class: com.wangzan101.mika.core.screen.uistate.ScreenMap$json$lambda$13$$inlined$compareBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Long.valueOf(((ScreenMap.PositionedNode) t).getArea()), Long.valueOf(((ScreenMap.PositionedNode) t2).getArea()));
                    }
                };
                List listSortedWith = CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.wangzan101.mika.core.screen.uistate.ScreenMap$json$lambda$13$$inlined$thenByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        int iCompare = comparator.compare(t, t2);
                        if (iCompare != 0) {
                            return iCompare;
                        }
                        String path2 = ((ScreenMap.PositionedNode) t2).getPath();
                        int i4 = 0;
                        for (int i5 = 0; i5 < path2.length(); i5++) {
                            if (path2.charAt(i5) == '/') {
                                i4++;
                            }
                        }
                        Integer numValueOf3 = Integer.valueOf(i4);
                        String path3 = ((ScreenMap.PositionedNode) t).getPath();
                        int i6 = 0;
                        for (int i7 = 0; i7 < path3.length(); i7++) {
                            if (path3.charAt(i7) == '/') {
                                i6++;
                            }
                        }
                        return ComparisonsKt.compareValues(numValueOf3, Integer.valueOf(i6));
                    }
                });
                PositionedNode positionedNode3 = (PositionedNode) CollectionsKt.firstOrNull(listSortedWith);
                if (positionedNode3 == null) {
                    linkedHashMap = linkedHashMap3;
                } else {
                    List listDrop = CollectionsKt.drop(listSortedWith, 1);
                    if ((listDrop instanceof Collection) && listDrop.isEmpty()) {
                        linkedHashMap = linkedHashMap3;
                        linkedHashMap2 = linkedHashMap;
                        path = positionedNode3.getPath();
                        obj = linkedHashMap2.get(path);
                        if (obj == null) {
                            obj = TuplesKt.to(positionedNode3, new ArrayList());
                            linkedHashMap2.put(path, obj);
                        }
                        ((Collection) ((Pair) obj).getSecond()).add(Integer.valueOf(i));
                    } else {
                        Iterator it3 = listDrop.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                PositionedNode positionedNode4 = (PositionedNode) it3.next();
                                linkedHashMap = linkedHashMap3;
                                if (positionedNode4.getArea() <= (positionedNode3.getArea() * ((long) 12)) / ((long) 10)) {
                                    ScreenMap screenMap = INSTANCE;
                                    if (screenMap.isAncestor(positionedNode4.getPath(), positionedNode3.getPath()) || screenMap.isAncestor(positionedNode3.getPath(), positionedNode4.getPath())) {
                                    }
                                }
                                linkedHashMap3 = linkedHashMap;
                            } else {
                                linkedHashMap = linkedHashMap3;
                                linkedHashMap2 = linkedHashMap;
                                path = positionedNode3.getPath();
                                obj = linkedHashMap2.get(path);
                                if (obj == null) {
                                    obj = TuplesKt.to(positionedNode3, new ArrayList());
                                    linkedHashMap2.put(path, obj);
                                }
                                ((Collection) ((Pair) obj).getSecond()).add(Integer.valueOf(i));
                            }
                        }
                    }
                }
            } else {
                linkedHashMap = linkedHashMap3;
            }
            linkedHashMap3 = linkedHashMap;
            i = i3;
            num = null;
        }
        LinkedHashMap linkedHashMap4 = linkedHashMap3;
        if (linkedHashMap4.isEmpty()) {
            return null;
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        Collection<Pair> collectionValues = linkedHashMap4.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (Pair pair : collectionValues) {
            PositionedNode positionedNode5 = (PositionedNode) pair.component1();
            List list = (List) pair.component2();
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder2, "treePath", positionedNode5.getPath());
            String ref = positionedNode5.getNode().getRef();
            if (ref != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder2, "ref", ref);
            }
            List<Integer> bounds = positionedNode5.getNode().getBounds();
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(bounds, 10));
            Iterator<T> it4 = bounds.iterator();
            while (it4.hasNext()) {
                arrayList4.add(JsonElementKt.JsonPrimitive((Number) it4.next()));
            }
            jsonObjectBuilder2.put("bounds", new JsonArray(arrayList4));
            List list2 = list;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it5 = list2.iterator();
            while (it5.hasNext()) {
                arrayList5.add(JsonElementKt.JsonPrimitive((Number) it5.next()));
            }
            jsonObjectBuilder2.put("ocrIndexes", new JsonArray(arrayList5));
            jsonArrayBuilder.add(jsonObjectBuilder2.build());
        }
        Unit unit = Unit.INSTANCE;
        jsonObjectBuilder.put("ocrToControl", jsonArrayBuilder.build());
        return jsonObjectBuilder.build();
    }

    private static final void json$lambda$3$visit(List<PositionedNode> list, String str, UiTreeNode uiTreeNode, int i) {
        if (INSTANCE.area(uiTreeNode.getBounds()) > 0) {
            list.add(new PositionedNode(str, uiTreeNode, i));
        }
        int i2 = 0;
        for (Object obj : uiTreeNode.getChildren()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            json$lambda$3$visit(list, str + "/" + i2, (UiTreeNode) obj, i);
            i2 = i3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean json$lambda$13$lambda$5(VisibleTextLine visibleTextLine, PositionedNode it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.containsMost(it.getNode().getBounds(), visibleTextLine.getBounds());
    }

    private final boolean containsMost(List<Integer> box, List<Integer> line) {
        if (area(box) == 0 || area(line) == 0) {
            return false;
        }
        return (((long) RangesKt.coerceAtLeast(Math.min(box.get(2).intValue(), line.get(2).intValue()) - Math.max(box.get(0).intValue(), line.get(0).intValue()), 0)) * ((long) RangesKt.coerceAtLeast(Math.min(box.get(3).intValue(), line.get(3).intValue()) - Math.max(box.get(1).intValue(), line.get(1).intValue()), 0))) * ((long) 10) >= area(line) * ((long) 9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long area(List<Integer> bounds) {
        if (bounds.size() != 4) {
            return 0L;
        }
        return ((long) RangesKt.coerceAtLeast(bounds.get(3).intValue() - bounds.get(1).intValue(), 0)) * ((long) RangesKt.coerceAtLeast(bounds.get(2).intValue() - bounds.get(0).intValue(), 0));
    }

    private final boolean isAncestor(String parent, String child) {
        return StringsKt.startsWith$default(child, parent + "/", false, 2, (Object) null);
    }
}
