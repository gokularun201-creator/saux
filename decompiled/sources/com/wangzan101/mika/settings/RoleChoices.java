package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.agent.ModelCaller;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderTypes.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u0006\u0010\u001e\u001a\u00020\u000eJ\u001c\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\tJ\u0013\u0010%\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001e\u001a\u00020\u000eH\u0086\u0002J\u0010\u0010&\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001e\u001a\u00020\u000eJ\u0016\u0010'\u001a\u00020\"2\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u000eJ\u0010\u0010*\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001e\u001a\u00020\u000eJ\u0010\u0010/\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001e\u001a\u00020\u000eJ\u0018\u00100\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u0006J\u0010\u00102\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001e\u001a\u00020\u000eJ$\u00103\u001a\u00020\u00002\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00030,2\u000e\b\u0002\u00105\u001a\b\u0012\u0004\u0012\u00020\u00030,J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0006HÆ\u0003J\t\u00109\u001a\u00020\u0006HÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u0015\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\rHÆ\u0003J{\u0010>\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\rHÆ\u0001J\u0013\u0010?\u001a\u00020\"2\b\u0010@\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010A\u001a\u00020BHÖ\u0001J\t\u0010C\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010!\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030,8F¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u0006D"}, d2 = {"Lcom/wangzan101/mika/settings/RoleChoices;", "", "main", "", "mainGroup", "vision", "Lcom/wangzan101/mika/settings/RoleChoice;", ModelCaller.ROLE_LIGHT, "mainFallbacks", "", "visionFallbacks", "lightFallbacks", "reasoningEfforts", "", "Lcom/wangzan101/mika/core/model/ModelRole;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/settings/RoleChoice;Lcom/wangzan101/mika/settings/RoleChoice;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;)V", "getMain", "()Ljava/lang/String;", "getMainGroup", "getVision", "()Lcom/wangzan101/mika/settings/RoleChoice;", "getLight", "getMainFallbacks", "()Ljava/util/List;", "getVisionFallbacks", "getLightFallbacks", "getReasoningEfforts", "()Ljava/util/Map;", "fallbacks", InterfacesKt.DESCRIBED_ROLE, "withFallbacks", "list", "hasMain", "", "getHasMain", "()Z", "get", "resolveConfig", "sameModel", "first", "second", "resolveGroup", "referenced", "", "getReferenced", "()Ljava/util/Set;", "resolve", "with", "choice", "reasoningEffort", "keepOnly", "validConfigs", "validGroups", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RoleChoices {
    public static final int $stable = 8;
    private final RoleChoice light;
    private final List<String> lightFallbacks;
    private final String main;
    private final List<String> mainFallbacks;
    private final String mainGroup;
    private final Map<ModelRole, String> reasoningEfforts;
    private final RoleChoice vision;
    private final List<String> visionFallbacks;

    /* JADX INFO: compiled from: ProviderTypes.kt */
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

    public RoleChoices() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RoleChoices copy$default(RoleChoices roleChoices, String str, String str2, RoleChoice roleChoice, RoleChoice roleChoice2, List list, List list2, List list3, Map map, int i, Object obj) {
        return roleChoices.copy((i & 1) != 0 ? roleChoices.main : str, (i & 2) != 0 ? roleChoices.mainGroup : str2, (i & 4) != 0 ? roleChoices.vision : roleChoice, (i & 8) != 0 ? roleChoices.light : roleChoice2, (i & 16) != 0 ? roleChoices.mainFallbacks : list, (i & 32) != 0 ? roleChoices.visionFallbacks : list2, (i & 64) != 0 ? roleChoices.lightFallbacks : list3, (i & 128) != 0 ? roleChoices.reasoningEfforts : map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMain() {
        return this.main;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMainGroup() {
        return this.mainGroup;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RoleChoice getVision() {
        return this.vision;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RoleChoice getLight() {
        return this.light;
    }

    public final List<String> component5() {
        return this.mainFallbacks;
    }

    public final List<String> component6() {
        return this.visionFallbacks;
    }

    public final List<String> component7() {
        return this.lightFallbacks;
    }

    public final Map<ModelRole, String> component8() {
        return this.reasoningEfforts;
    }

    public final RoleChoices copy(String main, String mainGroup, RoleChoice vision, RoleChoice light, List<String> mainFallbacks, List<String> visionFallbacks, List<String> lightFallbacks, Map<ModelRole, String> reasoningEfforts) {
        Intrinsics.checkNotNullParameter(vision, "vision");
        Intrinsics.checkNotNullParameter(light, "light");
        Intrinsics.checkNotNullParameter(mainFallbacks, "mainFallbacks");
        Intrinsics.checkNotNullParameter(visionFallbacks, "visionFallbacks");
        Intrinsics.checkNotNullParameter(lightFallbacks, "lightFallbacks");
        Intrinsics.checkNotNullParameter(reasoningEfforts, "reasoningEfforts");
        return new RoleChoices(main, mainGroup, vision, light, mainFallbacks, visionFallbacks, lightFallbacks, reasoningEfforts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoleChoices)) {
            return false;
        }
        RoleChoices roleChoices = (RoleChoices) other;
        return Intrinsics.areEqual(this.main, roleChoices.main) && Intrinsics.areEqual(this.mainGroup, roleChoices.mainGroup) && Intrinsics.areEqual(this.vision, roleChoices.vision) && Intrinsics.areEqual(this.light, roleChoices.light) && Intrinsics.areEqual(this.mainFallbacks, roleChoices.mainFallbacks) && Intrinsics.areEqual(this.visionFallbacks, roleChoices.visionFallbacks) && Intrinsics.areEqual(this.lightFallbacks, roleChoices.lightFallbacks) && Intrinsics.areEqual(this.reasoningEfforts, roleChoices.reasoningEfforts);
    }

    public int hashCode() {
        String str = this.main;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mainGroup;
        return ((((((((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.vision.hashCode()) * 31) + this.light.hashCode()) * 31) + this.mainFallbacks.hashCode()) * 31) + this.visionFallbacks.hashCode()) * 31) + this.lightFallbacks.hashCode()) * 31) + this.reasoningEfforts.hashCode();
    }

    public String toString() {
        return "RoleChoices(main=" + this.main + ", mainGroup=" + this.mainGroup + ", vision=" + this.vision + ", light=" + this.light + ", mainFallbacks=" + this.mainFallbacks + ", visionFallbacks=" + this.visionFallbacks + ", lightFallbacks=" + this.lightFallbacks + ", reasoningEfforts=" + this.reasoningEfforts + ")";
    }

    public RoleChoices(String str, String str2, RoleChoice vision, RoleChoice light, List<String> mainFallbacks, List<String> visionFallbacks, List<String> lightFallbacks, Map<ModelRole, String> reasoningEfforts) {
        Intrinsics.checkNotNullParameter(vision, "vision");
        Intrinsics.checkNotNullParameter(light, "light");
        Intrinsics.checkNotNullParameter(mainFallbacks, "mainFallbacks");
        Intrinsics.checkNotNullParameter(visionFallbacks, "visionFallbacks");
        Intrinsics.checkNotNullParameter(lightFallbacks, "lightFallbacks");
        Intrinsics.checkNotNullParameter(reasoningEfforts, "reasoningEfforts");
        this.main = str;
        this.mainGroup = str2;
        this.vision = vision;
        this.light = light;
        this.mainFallbacks = mainFallbacks;
        this.visionFallbacks = visionFallbacks;
        this.lightFallbacks = lightFallbacks;
        this.reasoningEfforts = reasoningEfforts;
    }

    public final String getMain() {
        return this.main;
    }

    public final String getMainGroup() {
        return this.mainGroup;
    }

    public /* synthetic */ RoleChoices(String str, String str2, RoleChoice.Off off, RoleChoice.SameAsMain sameAsMain, List list, List list2, List list3, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? RoleChoice.Off.INSTANCE : off, (i & 8) != 0 ? RoleChoice.SameAsMain.INSTANCE : sameAsMain, (i & 16) != 0 ? CollectionsKt.emptyList() : list, (i & 32) != 0 ? CollectionsKt.emptyList() : list2, (i & 64) != 0 ? CollectionsKt.emptyList() : list3, (i & 128) != 0 ? MapsKt.emptyMap() : map);
    }

    public final RoleChoice getVision() {
        return this.vision;
    }

    public final RoleChoice getLight() {
        return this.light;
    }

    public final List<String> getMainFallbacks() {
        return this.mainFallbacks;
    }

    public final List<String> getVisionFallbacks() {
        return this.visionFallbacks;
    }

    public final List<String> getLightFallbacks() {
        return this.lightFallbacks;
    }

    public final Map<ModelRole, String> getReasoningEfforts() {
        return this.reasoningEfforts;
    }

    public final List<String> fallbacks(ModelRole role) {
        Intrinsics.checkNotNullParameter(role, "role");
        int i = WhenMappings.$EnumSwitchMapping$0[role.ordinal()];
        if (i == 1) {
            return this.mainFallbacks;
        }
        if (i == 2) {
            return this.visionFallbacks;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return this.lightFallbacks;
    }

    public final RoleChoices withFallbacks(ModelRole role, List<String> list) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(list, "list");
        int i = WhenMappings.$EnumSwitchMapping$0[role.ordinal()];
        if (i == 1) {
            return copy$default(this, null, null, null, null, list, null, null, null, 239, null);
        }
        if (i == 2) {
            return copy$default(this, null, null, null, null, null, list, null, null, 223, null);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return copy$default(this, null, null, null, null, null, null, list, null, 191, null);
    }

    public final boolean getHasMain() {
        return (this.main == null && this.mainGroup == null) ? false : true;
    }

    public final RoleChoice get(ModelRole role) {
        Intrinsics.checkNotNullParameter(role, "role");
        int i = WhenMappings.$EnumSwitchMapping$0[role.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return this.vision;
            }
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            return this.light;
        }
        String str = this.mainGroup;
        if (str != null) {
            return new RoleChoice.Group(str);
        }
        String str2 = this.main;
        if (str2 != null) {
            return new RoleChoice.Model(str2);
        }
        return null;
    }

    public final String resolveConfig(ModelRole role) {
        Intrinsics.checkNotNullParameter(role, "role");
        RoleChoice roleChoice = get(role);
        if (roleChoice instanceof RoleChoice.Model) {
            return ((RoleChoice.Model) roleChoice).getConfigId();
        }
        if (Intrinsics.areEqual(roleChoice, RoleChoice.SameAsMain.INSTANCE)) {
            return resolveConfig(ModelRole.Main);
        }
        if ((roleChoice instanceof RoleChoice.Group) || Intrinsics.areEqual(roleChoice, RoleChoice.Off.INSTANCE) || roleChoice == null) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean sameModel(ModelRole first, ModelRole second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        String strResolve = resolve(first);
        if (strResolve == null) {
            return false;
        }
        return Intrinsics.areEqual(strResolve, resolve(second));
    }

    public final String resolveGroup(ModelRole role) {
        Intrinsics.checkNotNullParameter(role, "role");
        RoleChoice roleChoice = get(role);
        if (roleChoice instanceof RoleChoice.Group) {
            return ((RoleChoice.Group) roleChoice).getGroupId();
        }
        if (Intrinsics.areEqual(roleChoice, RoleChoice.SameAsMain.INSTANCE)) {
            return resolveGroup(ModelRole.Main);
        }
        if ((roleChoice instanceof RoleChoice.Model) || Intrinsics.areEqual(roleChoice, RoleChoice.Off.INSTANCE) || roleChoice == null) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final Set<String> getReferenced() {
        EnumEntries<ModelRole> entries = ModelRole.getEntries();
        ArrayList arrayList = new ArrayList();
        Iterator<ModelRole> it = entries.iterator();
        while (it.hasNext()) {
            String strResolve = resolve(it.next());
            if (strResolve != null) {
                arrayList.add(strResolve);
            }
        }
        return SetsKt.plus(SetsKt.plus(SetsKt.plus(CollectionsKt.toSet(arrayList), (Iterable) this.mainFallbacks), (Iterable) this.visionFallbacks), (Iterable) this.lightFallbacks);
    }

    public final String resolve(ModelRole role) {
        Intrinsics.checkNotNullParameter(role, "role");
        return resolveConfig(role);
    }

    public final RoleChoices with(ModelRole role, RoleChoice choice) {
        RoleChoices roleChoicesCopy$default;
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(choice, "choice");
        int i = WhenMappings.$EnumSwitchMapping$0[role.ordinal()];
        if (i != 1) {
            if (i == 2) {
                roleChoicesCopy$default = copy$default(this, null, null, choice, null, null, null, null, null, 251, null);
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                roleChoicesCopy$default = Intrinsics.areEqual(choice, RoleChoice.Off.INSTANCE) ? null : copy$default(this, null, null, null, choice, null, null, null, null, 247, null);
            }
        } else if (choice instanceof RoleChoice.Model) {
            roleChoicesCopy$default = copy$default(this, ((RoleChoice.Model) choice).getConfigId(), null, null, null, null, null, null, null, 252, null);
        } else if (choice instanceof RoleChoice.Group) {
            roleChoicesCopy$default = copy$default(this, null, ((RoleChoice.Group) choice).getGroupId(), null, null, null, null, null, null, 252, null);
        } else {
            if (!Intrinsics.areEqual(choice, RoleChoice.SameAsMain.INSTANCE) && !Intrinsics.areEqual(choice, RoleChoice.Off.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
        }
        if (roleChoicesCopy$default != null) {
            return Intrinsics.areEqual(get(role), choice) ? roleChoicesCopy$default : copy$default(roleChoicesCopy$default, null, null, null, null, null, null, null, MapsKt.minus(this.reasoningEfforts, role), 127, null);
        }
        return null;
    }

    public final String reasoningEffort(ModelRole role) {
        Intrinsics.checkNotNullParameter(role, "role");
        RoleChoice roleChoice = get(role);
        if ((roleChoice instanceof RoleChoice.Model) || (roleChoice instanceof RoleChoice.Group)) {
            return this.reasoningEfforts.get(role);
        }
        if (Intrinsics.areEqual(roleChoice, RoleChoice.SameAsMain.INSTANCE)) {
            return this.reasoningEfforts.get(ModelRole.Main);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RoleChoices keepOnly$default(RoleChoices roleChoices, Set set, Set set2, int i, Object obj) {
        if ((i & 2) != 0) {
            set2 = SetsKt.emptySet();
        }
        return roleChoices.keepOnly(set, set2);
    }

    private static final boolean keepOnly$gone(RoleChoice roleChoice, Set<String> set, Set<String> set2) {
        if (roleChoice instanceof RoleChoice.Model) {
            if (!set.contains(((RoleChoice.Model) roleChoice).getConfigId())) {
                return true;
            }
        } else if ((roleChoice instanceof RoleChoice.Group) && !set2.contains(((RoleChoice.Group) roleChoice).getGroupId())) {
            return true;
        }
        return false;
    }

    public final RoleChoices keepOnly(Set<String> validConfigs, Set<String> validGroups) {
        boolean zContains;
        Intrinsics.checkNotNullParameter(validConfigs, "validConfigs");
        Intrinsics.checkNotNullParameter(validGroups, "validGroups");
        String str = this.main;
        String str2 = (str == null || !validConfigs.contains(str)) ? null : str;
        String str3 = this.mainGroup;
        if (str3 == null || !validGroups.contains(str3)) {
            str3 = null;
        }
        String str4 = str2 == null ? str3 : null;
        RoleChoice roleChoice = keepOnly$gone(this.vision, validConfigs, validGroups) ? RoleChoice.Off.INSTANCE : this.vision;
        RoleChoice roleChoice2 = keepOnly$gone(this.light, validConfigs, validGroups) ? RoleChoice.SameAsMain.INSTANCE : this.light;
        List<String> list = this.mainFallbacks;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (validConfigs.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        List<String> list2 = this.visionFallbacks;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list2) {
            if (validConfigs.contains((String) obj2)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = arrayList3;
        List<String> list3 = this.lightFallbacks;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : list3) {
            if (validConfigs.contains((String) obj3)) {
                arrayList5.add(obj3);
            }
        }
        ArrayList arrayList6 = arrayList5;
        Map<ModelRole, String> map = this.reasoningEfforts;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<ModelRole, String> entry : map.entrySet()) {
            RoleChoice roleChoice3 = get(entry.getKey());
            if (roleChoice3 instanceof RoleChoice.Model) {
                zContains = validConfigs.contains(((RoleChoice.Model) roleChoice3).getConfigId());
            } else {
                zContains = roleChoice3 instanceof RoleChoice.Group ? validGroups.contains(((RoleChoice.Group) roleChoice3).getGroupId()) : false;
            }
            if (zContains) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return new RoleChoices(str2, str4, roleChoice, roleChoice2, arrayList2, arrayList4, arrayList6, linkedHashMap);
    }
}
