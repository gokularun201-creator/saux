package com.wangzan101.mika.core.tool;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.plugin.PluginManifest;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AgentTool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u0086\u0002J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007J\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0007J\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007R\u001c\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/core/tool/ToolIndex;", "", "tools", "", "Lcom/wangzan101/mika/core/tool/ToolInfo;", "former", "Lkotlin/Function1;", "", "<init>", "(Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)V", "byName", "", "names", "", "getNames", "()Ljava/util/Set;", "get", "name", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "nameOf", PluginManifest.KIND_CAPABILITY, "counterpart", "to", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToolIndex {
    private final Map<String, ToolInfo> byName;
    private final Function1<String, String> former;

    /* JADX WARN: Multi-variable type inference failed */
    public ToolIndex(Collection<? extends ToolInfo> tools, Function1<? super String, String> former) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(former, "former");
        this.former = former;
        Collection<? extends ToolInfo> collection = tools;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(collection, 10)), 16));
        for (Object obj : collection) {
            linkedHashMap.put(((ToolInfo) obj).getName(), obj);
        }
        this.byName = linkedHashMap;
    }

    public /* synthetic */ ToolIndex(Collection collection, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(collection, (i & 2) != 0 ? new Function1() { // from class: com.wangzan101.mika.core.tool.ToolIndex.1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return null;
            }
        } : anonymousClass1);
    }

    public final Set<String> getNames() {
        return this.byName.keySet();
    }

    public final ToolInfo get(String name) {
        if (name == null) {
            return null;
        }
        ToolInfo toolInfo = this.byName.get(name);
        if (toolInfo != null) {
            return toolInfo;
        }
        String strInvoke = this.former.invoke(name);
        if (strInvoke != null) {
            return this.byName.get(strInvoke);
        }
        return null;
    }

    public final Verb verb(String name) {
        ToolInfo toolInfo = get(name);
        if (toolInfo != null) {
            return toolInfo.getVerb();
        }
        return null;
    }

    public static /* synthetic */ String nameOf$default(ToolIndex toolIndex, Verb verb, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return toolIndex.nameOf(verb, str);
    }

    public final String nameOf(Verb verb, String capability) {
        Object next;
        Intrinsics.checkNotNullParameter(verb, "verb");
        Iterator<T> it = this.byName.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ToolInfo toolInfo = (ToolInfo) next;
            if (toolInfo.getVerb() == verb && (capability == null || Intrinsics.areEqual(toolInfo.getCapability(), capability))) {
                break;
            }
        }
        ToolInfo toolInfo2 = (ToolInfo) next;
        if (toolInfo2 != null) {
            return toolInfo2.getName();
        }
        return null;
    }

    public final String counterpart(String name, String to) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(to, "to");
        ToolInfo toolInfo = get(name);
        if (toolInfo != null) {
            return nameOf(toolInfo.getVerb(), to);
        }
        return null;
    }
}
