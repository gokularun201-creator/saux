package com.wangzan101.mika.core.assembly;

import com.wangzan101.mika.core.agent.CoreSections;
import com.wangzan101.mika.core.cap.sandbox.SandboxGroupKt;
import com.wangzan101.mika.core.capability.Capability;
import com.wangzan101.mika.core.general.GeneralGroup;
import com.wangzan101.mika.core.run.Attendance;
import com.wangzan101.mika.core.run.RunOrigin;
import com.wangzan101.mika.core.run.RunSpec;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.Interfaces;
import com.wangzan101.mika.core.screen.uistate.Surface;
import com.wangzan101.mika.core.tool.AgentTool;
import com.wangzan101.mika.core.tool.Risk;
import com.wangzan101.mika.core.tool.SurfaceLayer;
import com.wangzan101.mika.core.tool.ToolConfig;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import com.wangzan101.mika.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunAssembler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006Jt\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00030\u0010R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/assembly/RunAssembler;", "", "providers", "", "Lcom/wangzan101/mika/core/assembly/CapabilityProvider;", "<init>", "(Ljava/util/List;)V", "assemble", "Lcom/wangzan101/mika/core/tool/ToolDispatcher;", "spec", "Lcom/wangzan101/mika/core/run/RunSpec;", "config", "Lcom/wangzan101/mika/core/tool/ToolConfig;", "stableRefs", "", "formerPrefix", "", "", "renamed", "retired", "moved", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunAssembler {
    private final List<CapabilityProvider> providers;

    /* JADX WARN: Multi-variable type inference failed */
    public RunAssembler(List<? extends CapabilityProvider> providers) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        this.providers = providers;
    }

    public final ToolDispatcher assemble(RunSpec spec, ToolConfig config, final boolean stableRefs, Map<String, String> formerPrefix, Map<String, String> renamed, Map<String, String> retired, Map<String, ? extends List<String>> moved) {
        char c;
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(formerPrefix, "formerPrefix");
        Intrinsics.checkNotNullParameter(renamed, "renamed");
        Intrinsics.checkNotNullParameter(retired, "retired");
        Intrinsics.checkNotNullParameter(moved, "moved");
        List<CapabilityProvider> list = this.providers;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((CapabilityProvider) it.next()).getId());
        }
        if (CollectionsKt.distinct(arrayList).size() != this.providers.size()) {
            throw new IllegalStateException("duplicate capability provider ids".toString());
        }
        boolean z = spec.getProvenance().getOrigin() == RunOrigin.Child;
        boolean z2 = spec.getReadOnly() || z;
        List<CapabilityProvider> list2 = this.providers;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list2) {
            CapabilityProvider capabilityProvider = (CapabilityProvider) obj;
            if ((spec.getCapabilities() == null || spec.getCapabilities().contains(capabilityProvider.getId())) && (!z || SetsKt.setOf((Object[]) new String[]{"web", SandboxGroupKt.SANDBOX}).contains(capabilityProvider.getId()))) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Capability capabilityOpen = ((CapabilityProvider) it2.next()).open(spec);
            if (capabilityOpen != null) {
                arrayList3.add(capabilityOpen);
            }
        }
        final ArrayList arrayList4 = arrayList3;
        List<AgentTool> tools = GeneralGroup.INSTANCE.getTools();
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : tools) {
            AgentTool agentTool = (AgentTool) obj2;
            if ((!spec.getReadOnly() && !z) || agentTool.getVerb() != Verb.MemoryEdit) {
                arrayList5.add(obj2);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj3 : arrayList5) {
            AgentTool agentTool2 = (AgentTool) obj3;
            if (spec.getProvenance().getAttendance() != Attendance.Unattended || !SetsKt.setOf((Object[]) new Verb[]{Verb.AskUser, Verb.RequestConfirmation, Verb.HandToUser, Verb.ScheduleTask, Verb.ProfileEdit, Verb.SkillSave, Verb.MemoryEdit}).contains(agentTool2.getVerb())) {
                arrayList6.add(obj3);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj4 : arrayList6) {
            AgentTool agentTool3 = (AgentTool) obj4;
            if (spec.getProvenance().getOrigin() == RunOrigin.Child) {
                c = 7;
                if (SetsKt.setOf((Object[]) new Verb[]{Verb.SpawnAgent, Verb.MemorySave, Verb.MemoryEdit, Verb.ProfileEdit, Verb.ScheduleTask, Verb.SkillSave, Verb.AskUser, Verb.RequestConfirmation, Verb.HandToUser}).contains(agentTool3.getVerb())) {
                }
            } else {
                c = 7;
            }
            arrayList7.add(obj4);
        }
        ArrayList arrayList8 = new ArrayList();
        for (Object obj5 : arrayList7) {
            AgentTool agentTool4 = (AgentTool) obj5;
            if (!z2 || agentTool4.getRisk() == Risk.Read) {
                arrayList8.add(obj5);
            }
        }
        ArrayList arrayList9 = arrayList8;
        ArrayList arrayList10 = arrayList4;
        ArrayList arrayList11 = new ArrayList();
        Iterator it3 = arrayList10.iterator();
        while (it3.hasNext()) {
            CollectionsKt.addAll(arrayList11, ((Capability) it3.next()).tools());
        }
        ArrayList arrayList12 = new ArrayList();
        for (Object obj6 : arrayList11) {
            AgentTool agentTool5 = (AgentTool) obj6;
            if (!z2 || agentTool5.getRisk() == Risk.Read || (Intrinsics.areEqual(agentTool5.getCapability(), "web") && agentTool5.getVerb() == Verb.Navigate)) {
                arrayList12.add(obj6);
            }
        }
        List listPlus = CollectionsKt.plus((Collection) arrayList9, (Iterable) arrayList12);
        List listPlus2 = CollectionsKt.plus((Collection) CollectionsKt.listOf(CoreSections.INSTANCE), (Iterable) arrayList10);
        Function1 function1 = new Function1() { // from class: com.wangzan101.mika.core.assembly.RunAssembler$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj7) {
                return RunAssembler.assemble$lambda$11(arrayList4, stableRefs, (ToolContext) obj7);
            }
        };
        ArrayList arrayList13 = new ArrayList();
        for (Object obj7 : arrayList10) {
            if (((Capability) obj7).getDynamicAvailability()) {
                arrayList13.add(obj7);
            }
        }
        ArrayList arrayList14 = arrayList13;
        ArrayList arrayList15 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList14, 10));
        Iterator it4 = arrayList14.iterator();
        while (it4.hasNext()) {
            arrayList15.add(((Capability) it4.next()).getId());
        }
        return new ToolDispatcher(arrayList4, listPlus, listPlus2, config, function1, formerPrefix, renamed, retired, moved, CollectionsKt.toSet(arrayList15));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SurfaceLayer assemble$lambda$11(List list, boolean z, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Interfaces.Companion companion = Interfaces.INSTANCE;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Surface surface = ((Capability) it.next()).getSurface();
            if (surface != null) {
                arrayList.add(surface);
            }
        }
        return companion.attach(ctx, arrayList, z);
    }
}
