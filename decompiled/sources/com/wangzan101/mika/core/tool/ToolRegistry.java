package com.wangzan101.mika.core.tool;

import com.wangzan101.mika.core.model.ToolSpec;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ToolRegistry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001:\u0001(BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0006H\u0002J\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\tH\u0086\u0002J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\tJ\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0005H\u0002J\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0005J4\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00052\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00050\u000fJ\u000e\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\tJ\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\u0006\u0010$\u001a\u00020\tJ\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0\u0005J\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\t0\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019¨\u0006)"}, d2 = {"Lcom/wangzan101/mika/core/tool/ToolRegistry;", "", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", McpCategory.ALL, "", "Lcom/wangzan101/mika/core/tool/AgentTool;", "groupOf", "Lkotlin/Function1;", "", "dynamicCapabilities", "", "<init>", "(Lcom/wangzan101/mika/core/tool/ToolContext;Ljava/util/List;Lkotlin/jvm/functions/Function1;Ljava/util/Set;)V", "declared", "", "dynamic", "", "tool", "tools", "get", "name", "frozen", "Lcom/wangzan101/mika/core/tool/ToolRegistry$RegisteredSlot;", "getFrozen", "()Ljava/util/List;", "frozen$delegate", "Lkotlin/Lazy;", "currentSlots", "Lcom/wangzan101/mika/core/tool/ToolGroups$Slot;", "definitions", "Lcom/wangzan101/mika/core/model/ToolSpec;", "layered", UiStates.EXPANDED, "extra", "hasEntry", ProviderStore.USE_GROUP, "members", "batchable", "listedNames", "RegisteredSlot", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToolRegistry {
    private final List<AgentTool> all;
    private final ToolContext ctx;
    private final Map<String, AgentTool> declared;
    private final Set<String> dynamicCapabilities;

    /* JADX INFO: renamed from: frozen$delegate, reason: from kotlin metadata */
    private final Lazy frozen;
    private final Function1<AgentTool, String> groupOf;
    private final Map<String, AgentTool> tools;

    /* JADX WARN: Multi-variable type inference failed */
    public ToolRegistry(ToolContext ctx, List<? extends AgentTool> all, Function1<? super AgentTool, String> groupOf, Set<String> dynamicCapabilities) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(all, "all");
        Intrinsics.checkNotNullParameter(groupOf, "groupOf");
        Intrinsics.checkNotNullParameter(dynamicCapabilities, "dynamicCapabilities");
        this.ctx = ctx;
        this.all = all;
        this.groupOf = groupOf;
        this.dynamicCapabilities = dynamicCapabilities;
        List<? extends AgentTool> list = all;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(((AgentTool) obj).getName(), obj);
        }
        this.declared = linkedHashMap;
        List<AgentTool> list2 = this.all;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list2) {
            AgentTool agentTool = (AgentTool) obj2;
            if (!dynamic(agentTool) && agentTool.available(this.ctx)) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = arrayList;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList2, 10)), 16));
        for (Object obj3 : arrayList2) {
            linkedHashMap2.put(((AgentTool) obj3).getName(), obj3);
        }
        this.tools = linkedHashMap2;
        if (this.declared.size() != this.all.size()) {
            throw new IllegalStateException("duplicate tool names".toString());
        }
        this.frozen = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.tool.ToolRegistry$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ToolRegistry.frozen_delegate$lambda$10(this.f$0);
            }
        });
    }

    public /* synthetic */ ToolRegistry(ToolContext toolContext, List list, AnonymousClass1 anonymousClass1, Set set, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(toolContext, list, (i & 4) != 0 ? new Function1() { // from class: com.wangzan101.mika.core.tool.ToolRegistry.1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(AgentTool it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return null;
            }
        } : anonymousClass1, (i & 8) != 0 ? SetsKt.emptySet() : set);
    }

    private final boolean dynamic(AgentTool tool) {
        return CollectionsKt.contains(this.dynamicCapabilities, tool.getCapability());
    }

    public final AgentTool get(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        AgentTool agentTool = this.declared.get(name);
        if (agentTool == null) {
            return null;
        }
        if (!dynamic(agentTool)) {
            agentTool = this.tools.get(name);
        } else if (!agentTool.available(this.ctx)) {
            agentTool = null;
        }
        return agentTool;
    }

    public final AgentTool declared(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.declared.get(name);
    }

    /* JADX INFO: compiled from: ToolRegistry.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/tool/ToolRegistry$RegisteredSlot;", "", "tool", "Lcom/wangzan101/mika/core/tool/AgentTool;", "slot", "Lcom/wangzan101/mika/core/tool/ToolGroups$Slot;", "<init>", "(Lcom/wangzan101/mika/core/tool/AgentTool;Lcom/wangzan101/mika/core/tool/ToolGroups$Slot;)V", "getTool", "()Lcom/wangzan101/mika/core/tool/AgentTool;", "getSlot", "()Lcom/wangzan101/mika/core/tool/ToolGroups$Slot;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class RegisteredSlot {
        private final ToolGroups.Slot slot;
        private final AgentTool tool;

        public static /* synthetic */ RegisteredSlot copy$default(RegisteredSlot registeredSlot, AgentTool agentTool, ToolGroups.Slot slot, int i, Object obj) {
            if ((i & 1) != 0) {
                agentTool = registeredSlot.tool;
            }
            if ((i & 2) != 0) {
                slot = registeredSlot.slot;
            }
            return registeredSlot.copy(agentTool, slot);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AgentTool getTool() {
            return this.tool;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ToolGroups.Slot getSlot() {
            return this.slot;
        }

        public final RegisteredSlot copy(AgentTool tool, ToolGroups.Slot slot) {
            Intrinsics.checkNotNullParameter(tool, "tool");
            Intrinsics.checkNotNullParameter(slot, "slot");
            return new RegisteredSlot(tool, slot);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RegisteredSlot)) {
                return false;
            }
            RegisteredSlot registeredSlot = (RegisteredSlot) other;
            return Intrinsics.areEqual(this.tool, registeredSlot.tool) && Intrinsics.areEqual(this.slot, registeredSlot.slot);
        }

        public int hashCode() {
            return (this.tool.hashCode() * 31) + this.slot.hashCode();
        }

        public String toString() {
            return "RegisteredSlot(tool=" + this.tool + ", slot=" + this.slot + ")";
        }

        public RegisteredSlot(AgentTool tool, ToolGroups.Slot slot) {
            Intrinsics.checkNotNullParameter(tool, "tool");
            Intrinsics.checkNotNullParameter(slot, "slot");
            this.tool = tool;
            this.slot = slot;
        }

        public final ToolGroups.Slot getSlot() {
            return this.slot;
        }

        public final AgentTool getTool() {
            return this.tool;
        }
    }

    private final List<RegisteredSlot> getFrozen() {
        return (List) this.frozen.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List frozen_delegate$lambda$10(ToolRegistry toolRegistry) {
        List<AgentTool> list = toolRegistry.all;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            AgentTool agentTool = (AgentTool) obj;
            if (toolRegistry.dynamic(agentTool) || toolRegistry.tools.containsKey(agentTool.getName())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            AgentTool agentTool2 = (AgentTool) obj2;
            if (toolRegistry.dynamic(agentTool2) || agentTool2.offered(toolRegistry.ctx)) {
                arrayList2.add(obj2);
            }
        }
        ArrayList<AgentTool> arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        for (AgentTool agentTool3 : arrayList3) {
            ToolDef toolDefDef = agentTool3.def(toolRegistry.ctx);
            arrayList4.add(new RegisteredSlot(agentTool3, new ToolGroups.Slot(toolDefDef.spec(), agentTool3.getEntry() != null ? new ToolDef(toolDefDef.getName(), Prompts.INSTANCE.entry(toolDefDef.getName()), toolDefDef.getProps(), toolDefDef.getRequired()).spec() : null, toolRegistry.groupOf.invoke(agentTool3))));
        }
        return arrayList4;
    }

    private final List<ToolGroups.Slot> currentSlots() {
        List<RegisteredSlot> frozen = getFrozen();
        ArrayList arrayList = new ArrayList();
        for (Object obj : frozen) {
            RegisteredSlot registeredSlot = (RegisteredSlot) obj;
            if (!dynamic(registeredSlot.getTool()) || (registeredSlot.getTool().available(this.ctx) && registeredSlot.getTool().offered(this.ctx))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((RegisteredSlot) it.next()).getSlot());
        }
        return arrayList3;
    }

    public final List<ToolSpec> definitions() {
        List<ToolGroups.Slot> listCurrentSlots = currentSlots();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listCurrentSlots, 10));
        Iterator<T> it = listCurrentSlots.iterator();
        while (it.hasNext()) {
            arrayList.add(((ToolGroups.Slot) it.next()).getFull());
        }
        return arrayList;
    }

    public final List<ToolSpec> layered(Set<String> expanded, Map<String, ? extends List<ToolSpec>> extra) {
        Intrinsics.checkNotNullParameter(expanded, "expanded");
        Intrinsics.checkNotNullParameter(extra, "extra");
        return ToolGroups.INSTANCE.layout(currentSlots(), expanded, extra);
    }

    public final boolean hasEntry(String group) {
        Intrinsics.checkNotNullParameter(group, "group");
        List<ToolGroups.Slot> listCurrentSlots = currentSlots();
        if ((listCurrentSlots instanceof Collection) && listCurrentSlots.isEmpty()) {
            return false;
        }
        for (ToolGroups.Slot slot : listCurrentSlots) {
            if (Intrinsics.areEqual(slot.getGroup(), group) && slot.getEntry() != null) {
                return true;
            }
        }
        return false;
    }

    public final List<String> members(String group) {
        Intrinsics.checkNotNullParameter(group, "group");
        List<ToolGroups.Slot> listCurrentSlots = currentSlots();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listCurrentSlots) {
            if (Intrinsics.areEqual(((ToolGroups.Slot) obj).getGroup(), group)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((ToolGroups.Slot) it.next()).getFull().getName());
        }
        return arrayList3;
    }

    public final List<String> batchable() {
        Collection<AgentTool> collectionValues = this.declared.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((AgentTool) obj).getBatchable()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((AgentTool) it.next()).getName());
        }
        return arrayList3;
    }

    public final List<String> listedNames() {
        List<AgentTool> list = this.all;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            AgentTool agentTool = (AgentTool) obj;
            if (!agentTool.getOffScreen()) {
                if (dynamic(agentTool) ? agentTool.available(this.ctx) : this.tools.containsKey(agentTool.getName())) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((AgentTool) it.next()).getName());
        }
        return arrayList3;
    }
}
