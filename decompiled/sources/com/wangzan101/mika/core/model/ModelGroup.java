package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelGroup.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J$\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020!2\u0014\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010$0#J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\t\u0010+\u001a\u00020\u000eHÆ\u0003JU\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010-\u001a\u00020\u000b2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\b8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0017¨\u00062"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelGroup;", "", "id", "", "name", "strategy", "Lcom/wangzan101/mika/core/model/GroupStrategy;", "members", "", "Lcom/wangzan101/mika/core/model/GroupMember;", "sticky", "", "raceReadOnly", "limits", "Lcom/wangzan101/mika/core/model/GroupLimits;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/model/GroupStrategy;Ljava/util/List;ZZLcom/wangzan101/mika/core/model/GroupLimits;)V", "getId", "()Ljava/lang/String;", "getName", "getStrategy", "()Lcom/wangzan101/mika/core/model/GroupStrategy;", "getMembers", "()Ljava/util/List;", "getSticky", "()Z", "getRaceReadOnly", "getLimits", "()Lcom/wangzan101/mika/core/model/GroupLimits;", "enabledMembers", "getEnabledMembers", "usableFor", InterfacesKt.DESCRIBED_ROLE, "Lcom/wangzan101/mika/core/model/ModelRole;", "capsOf", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/model/Capabilities;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ModelGroup {
    private final String id;
    private final GroupLimits limits;
    private final List<GroupMember> members;
    private final String name;
    private final boolean raceReadOnly;
    private final boolean sticky;
    private final GroupStrategy strategy;

    /* JADX INFO: compiled from: ModelGroup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ModelRole.values().length];
            try {
                iArr[ModelRole.Main.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ModelRole.Vision.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ModelRole.Light.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModelGroup copy$default(ModelGroup modelGroup, String str, String str2, GroupStrategy groupStrategy, List list, boolean z, boolean z2, GroupLimits groupLimits, int i, Object obj) {
        if ((i & 1) != 0) {
            str = modelGroup.id;
        }
        if ((i & 2) != 0) {
            str2 = modelGroup.name;
        }
        String str3 = str2;
        if ((i & 4) != 0) {
            groupStrategy = modelGroup.strategy;
        }
        GroupStrategy groupStrategy2 = groupStrategy;
        if ((i & 8) != 0) {
            list = modelGroup.members;
        }
        List list2 = list;
        if ((i & 16) != 0) {
            z = modelGroup.sticky;
        }
        boolean z3 = z;
        if ((i & 32) != 0) {
            z2 = modelGroup.raceReadOnly;
        }
        boolean z4 = z2;
        if ((i & 64) != 0) {
            groupLimits = modelGroup.limits;
        }
        return modelGroup.copy(str, str3, groupStrategy2, list2, z3, z4, groupLimits);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GroupStrategy getStrategy() {
        return this.strategy;
    }

    public final List<GroupMember> component4() {
        return this.members;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getSticky() {
        return this.sticky;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getRaceReadOnly() {
        return this.raceReadOnly;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final GroupLimits getLimits() {
        return this.limits;
    }

    public final ModelGroup copy(String id, String name, GroupStrategy strategy, List<GroupMember> members, boolean sticky, boolean raceReadOnly, GroupLimits limits) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(members, "members");
        Intrinsics.checkNotNullParameter(limits, "limits");
        return new ModelGroup(id, name, strategy, members, sticky, raceReadOnly, limits);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelGroup)) {
            return false;
        }
        ModelGroup modelGroup = (ModelGroup) other;
        return Intrinsics.areEqual(this.id, modelGroup.id) && Intrinsics.areEqual(this.name, modelGroup.name) && this.strategy == modelGroup.strategy && Intrinsics.areEqual(this.members, modelGroup.members) && this.sticky == modelGroup.sticky && this.raceReadOnly == modelGroup.raceReadOnly && Intrinsics.areEqual(this.limits, modelGroup.limits);
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.strategy.hashCode()) * 31) + this.members.hashCode()) * 31) + Boolean.hashCode(this.sticky)) * 31) + Boolean.hashCode(this.raceReadOnly)) * 31) + this.limits.hashCode();
    }

    public String toString() {
        return "ModelGroup(id=" + this.id + ", name=" + this.name + ", strategy=" + this.strategy + ", members=" + this.members + ", sticky=" + this.sticky + ", raceReadOnly=" + this.raceReadOnly + ", limits=" + this.limits + ")";
    }

    public ModelGroup(String id, String name, GroupStrategy strategy, List<GroupMember> members, boolean z, boolean z2, GroupLimits limits) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(members, "members");
        Intrinsics.checkNotNullParameter(limits, "limits");
        this.id = id;
        this.name = name;
        this.strategy = strategy;
        this.members = members;
        this.sticky = z;
        this.raceReadOnly = z2;
        this.limits = limits;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public /* synthetic */ ModelGroup(String str, String str2, GroupStrategy groupStrategy, List list, boolean z, boolean z2, GroupLimits groupLimits, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? GroupStrategy.Failover : groupStrategy, (i & 8) != 0 ? CollectionsKt.emptyList() : list, (i & 16) != 0 ? true : z, (i & 32) != 0 ? false : z2, (i & 64) != 0 ? new GroupLimits(null, null, null, null, 15, null) : groupLimits);
    }

    public final GroupStrategy getStrategy() {
        return this.strategy;
    }

    public final List<GroupMember> getMembers() {
        return this.members;
    }

    public final boolean getSticky() {
        return this.sticky;
    }

    public final boolean getRaceReadOnly() {
        return this.raceReadOnly;
    }

    public final GroupLimits getLimits() {
        return this.limits;
    }

    public final List<GroupMember> getEnabledMembers() {
        List<GroupMember> list = this.members;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((GroupMember) obj).getEnabled()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean usableFor(ModelRole role, Function1<? super String, Capabilities> capsOf) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(capsOf, "capsOf");
        List<GroupMember> enabledMembers = getEnabledMembers();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = enabledMembers.iterator();
        while (it.hasNext()) {
            Capabilities capabilitiesInvoke = capsOf.invoke(((GroupMember) it.next()).getConfigId());
            if (capabilitiesInvoke != null) {
                arrayList.add(capabilitiesInvoke);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return false;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[role.ordinal()];
        if (i == 1) {
            ArrayList arrayList3 = arrayList2;
            if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    if (!((Capabilities) it2.next()).getToolCalls()) {
                        return false;
                    }
                }
            }
        } else {
            if (i == 2) {
                ArrayList arrayList4 = arrayList2;
                if ((arrayList4 instanceof Collection) && arrayList4.isEmpty()) {
                    return false;
                }
                Iterator it3 = arrayList4.iterator();
                while (it3.hasNext()) {
                    if (((Capabilities) it3.next()).getVision()) {
                    }
                }
                return false;
            }
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return true;
    }
}
