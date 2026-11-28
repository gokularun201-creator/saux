package com.wangzan101.mika.core.screen.map;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: ScreenGraph.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002)*B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bB;\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012J\u001e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0000J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J)\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\nHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001J%\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\b(R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006+"}, d2 = {"Lcom/wangzan101/mika/core/screen/map/ScreenGraph;", "", KnowledgeIndex.APP, "", "nodes", "", "Lcom/wangzan101/mika/core/screen/map/ScreenNode;", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/util/Map;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getApp", "()Ljava/lang/String;", "getNodes", "()Ljava/util/Map;", "", "path", "Lcom/wangzan101/mika/core/screen/map/Transition;", MainScreenWatch.KEY_FROM, "to", "mergedWith", "fragment", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "Companion", "$serializer", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class ScreenGraph {
    private final String app;
    private final Map<String, ScreenNode> nodes;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.screen.map.ScreenGraph$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ScreenGraph._childSerializers$_anonymous_();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new LinkedHashMapSerializer(StringSerializer.INSTANCE, ScreenNode$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ScreenGraph copy$default(ScreenGraph screenGraph, String str, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = screenGraph.app;
        }
        if ((i & 2) != 0) {
            map = screenGraph.nodes;
        }
        return screenGraph.copy(str, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getApp() {
        return this.app;
    }

    public final Map<String, ScreenNode> component2() {
        return this.nodes;
    }

    public final ScreenGraph copy(String app, Map<String, ScreenNode> nodes) {
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        return new ScreenGraph(app, nodes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScreenGraph)) {
            return false;
        }
        ScreenGraph screenGraph = (ScreenGraph) other;
        return Intrinsics.areEqual(this.app, screenGraph.app) && Intrinsics.areEqual(this.nodes, screenGraph.nodes);
    }

    public int hashCode() {
        return (this.app.hashCode() * 31) + this.nodes.hashCode();
    }

    public String toString() {
        return "ScreenGraph(app=" + this.app + ", nodes=" + this.nodes + ")";
    }

    public /* synthetic */ ScreenGraph(int i, String str, Map map, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, ScreenGraph$$serializer.INSTANCE.getDescriptor());
        }
        this.app = str;
        this.nodes = map;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(ScreenGraph self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.app);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.nodes);
    }

    public ScreenGraph(String app, Map<String, ScreenNode> nodes) {
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        this.app = app;
        this.nodes = nodes;
    }

    public final String getApp() {
        return this.app;
    }

    public final Map<String, ScreenNode> getNodes() {
        return this.nodes;
    }

    public final List<ScreenNode> nodes() {
        return CollectionsKt.toList(this.nodes.values());
    }

    public final List<Transition> path(String from, String to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        if (Intrinsics.areEqual(from, to)) {
            return CollectionsKt.emptyList();
        }
        if (this.nodes.get(from) != null && this.nodes.get(to) != null) {
            Set setMutableSetOf = SetsKt.mutableSetOf(from);
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.addLast(new Step(from, CollectionsKt.emptyList()));
            while (!arrayDeque.isEmpty()) {
                Step step = (Step) arrayDeque.removeFirst();
                ScreenNode screenNode = this.nodes.get(step.getNode());
                if (screenNode != null) {
                    for (Transition transition : screenNode.getTransitions().values()) {
                        String to2 = transition.getTo();
                        if (to2 != null && !Intrinsics.areEqual(to2, step.getNode())) {
                            List<Transition> listPlus = CollectionsKt.plus((Collection<? extends Transition>) step.getPath(), transition);
                            if (Intrinsics.areEqual(to2, to)) {
                                return listPlus;
                            }
                            if (setMutableSetOf.add(to2)) {
                                arrayDeque.addLast(new Step(to2, listPlus));
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: compiled from: ScreenGraph.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J(\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"com/wangzan101/mika/core/screen/map/ScreenGraph$path$Step", "", "node", "", "path", "", "Lcom/wangzan101/mika/core/screen/map/Transition;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getNode", "()Ljava/lang/String;", "getPath", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/util/List;)Lcom/wangzan101/mika/core/screen/map/ScreenGraph$path$Step;", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Step {
        private final String node;
        private final List<Transition> path;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Step copy$default(Step step, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = step.node;
            }
            if ((i & 2) != 0) {
                list = step.path;
            }
            return step.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNode() {
            return this.node;
        }

        public final List<Transition> component2() {
            return this.path;
        }

        public final Step copy(String node, List<Transition> path) {
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(path, "path");
            return new Step(node, path);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Step)) {
                return false;
            }
            Step step = (Step) other;
            return Intrinsics.areEqual(this.node, step.node) && Intrinsics.areEqual(this.path, step.path);
        }

        public int hashCode() {
            return (this.node.hashCode() * 31) + this.path.hashCode();
        }

        public String toString() {
            return "Step(node=" + this.node + ", path=" + this.path + ")";
        }

        public Step(String node, List<Transition> path) {
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(path, "path");
            this.node = node;
            this.path = path;
        }

        public final String getNode() {
            return this.node;
        }

        public final List<Transition> getPath() {
            return this.path;
        }
    }

    public final ScreenGraph mergedWith(ScreenGraph fragment) {
        ScreenNode screenNodeMergeNode;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (!Intrinsics.areEqual(fragment.app, this.app)) {
            return this;
        }
        Map mutableMap = MapsKt.toMutableMap(this.nodes);
        for (Map.Entry<String, ScreenNode> entry : fragment.nodes.entrySet()) {
            String key = entry.getKey();
            ScreenNode value = entry.getValue();
            ScreenNode screenNode = (ScreenNode) mutableMap.get(key);
            if (screenNode != null && (screenNodeMergeNode = INSTANCE.mergeNode(screenNode, value)) != null) {
                value = screenNodeMergeNode;
            }
            mutableMap.put(key, value);
        }
        return copy$default(this, null, mutableMap, 1, null);
    }

    /* JADX INFO: compiled from: ScreenGraph.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u000bH\u0002J<\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\r2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\r2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\rH\u0002J<\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\r2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\r2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\rH\u0002J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/screen/map/ScreenGraph$Companion;", "", "<init>", "()V", "commonPrefix", "", "a", "", "Lcom/wangzan101/mika/core/screen/map/Transition;", "b", "mergeNode", "Lcom/wangzan101/mika/core/screen/map/ScreenNode;", "sumCounts", "", "", "mergeTransitions", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/screen/map/ScreenGraph;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ScreenGraph> serializer() {
            return ScreenGraph$$serializer.INSTANCE;
        }

        public final int commonPrefix(List<Transition> a, List<Transition> b) {
            Intrinsics.checkNotNullParameter(a, "a");
            Intrinsics.checkNotNullParameter(b, "b");
            int i = 0;
            while (i < a.size() && i < b.size() && Intrinsics.areEqual(a.get(i).key(), b.get(i).key())) {
                i++;
            }
            return i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ScreenNode mergeNode(ScreenNode a, ScreenNode b) {
            return a.copy((7 & 1) != 0 ? a.id : null, (7 & 2) != 0 ? a.app : null, (7 & 4) != 0 ? a.name : null, (7 & 8) != 0 ? a.anchors : sumCounts(a.getAnchors(), b.getAnchors()), (7 & 16) != 0 ? a.levels : sumCounts(a.getLevels(), b.getLevels()), (7 & 32) != 0 ? a.transitions : mergeTransitions(a.getTransitions(), b.getTransitions()), (7 & 64) != 0 ? a.visits : a.getVisits() + b.getVisits(), (7 & 128) != 0 ? a.status : "confirmed");
        }

        private final Map<String, Integer> sumCounts(Map<String, Integer> a, Map<String, Integer> b) {
            if (b.isEmpty()) {
                return a;
            }
            Map<String, Integer> mutableMap = MapsKt.toMutableMap(a);
            for (Map.Entry<String, Integer> entry : b.entrySet()) {
                String key = entry.getKey();
                int iIntValue = entry.getValue().intValue();
                Integer num = mutableMap.get(key);
                mutableMap.put(key, Integer.valueOf((num != null ? num.intValue() : 0) + iIntValue));
            }
            return mutableMap;
        }

        private final Map<String, Transition> mergeTransitions(Map<String, Transition> a, Map<String, Transition> b) {
            Transition transitionCopy$default;
            if (b.isEmpty()) {
                return a;
            }
            Map<String, Transition> mutableMap = MapsKt.toMutableMap(a);
            for (Map.Entry<String, Transition> entry : b.entrySet()) {
                String key = entry.getKey();
                Transition value = entry.getValue();
                Transition transition = mutableMap.get(key);
                if (transition != null && (transitionCopy$default = Transition.copy$default(transition, null, null, null, null, transition.getCount() + value.getCount(), transition.getOffTrack() + value.getOffTrack(), 15, null)) != null) {
                    value = transitionCopy$default;
                }
                mutableMap.put(key, value);
            }
            return mutableMap;
        }
    }
}
