package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelSetupScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\n\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\n\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/ModelSubPage;", "", "depth", "", "<init>", "(I)V", "getDepth", "()I", "Main", "Decision", "Providers", "Groups", "GroupEdit", "AddProvider", "Detail", "AllModels", "FallbackPick", "RolePick", "Lcom/wangzan101/mika/settings/ui/models/ModelSubPage$AddProvider;", "Lcom/wangzan101/mika/settings/ui/models/ModelSubPage$AllModels;", "Lcom/wangzan101/mika/settings/ui/models/ModelSubPage$Decision;", "Lcom/wangzan101/mika/settings/ui/models/ModelSubPage$Detail;", "Lcom/wangzan101/mika/settings/ui/models/ModelSubPage$FallbackPick;", "Lcom/wangzan101/mika/settings/ui/models/ModelSubPage$GroupEdit;", "Lcom/wangzan101/mika/settings/ui/models/ModelSubPage$Groups;", "Lcom/wangzan101/mika/settings/ui/models/ModelSubPage$Main;", "Lcom/wangzan101/mika/settings/ui/models/ModelSubPage$Providers;", "Lcom/wangzan101/mika/settings/ui/models/ModelSubPage$RolePick;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
abstract class ModelSubPage {
    private final int depth;

    public /* synthetic */ ModelSubPage(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    /* JADX INFO: compiled from: ModelSetupScreen.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/ModelSubPage$Main;", "Lcom/wangzan101/mika/settings/ui/models/ModelSubPage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Main extends ModelSubPage {
        public static final int $stable = 0;
        public static final Main INSTANCE = new Main();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Main)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -961006475;
        }

        public String toString() {
            return "Main";
        }

        private Main() {
            super(0, null);
        }
    }

    private ModelSubPage(int i) {
        this.depth = i;
    }

    public final int getDepth() {
        return this.depth;
    }

    /* JADX INFO: compiled from: ModelSetupScreen.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/ModelSubPage$Decision;", "Lcom/wangzan101/mika/settings/ui/models/ModelSubPage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Decision extends ModelSubPage {
        public static final int $stable = 0;
        public static final Decision INSTANCE = new Decision();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Decision)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1336958824;
        }

        public String toString() {
            return "Decision";
        }

        private Decision() {
            super(1, null);
        }
    }

    /* JADX INFO: compiled from: ModelSetupScreen.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/ModelSubPage$Providers;", "Lcom/wangzan101/mika/settings/ui/models/ModelSubPage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Providers extends ModelSubPage {
        public static final int $stable = 0;
        public static final Providers INSTANCE = new Providers();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Providers)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 598957926;
        }

        public String toString() {
            return "Providers";
        }

        private Providers() {
            super(1, null);
        }
    }

    /* JADX INFO: compiled from: ModelSetupScreen.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/ModelSubPage$Groups;", "Lcom/wangzan101/mika/settings/ui/models/ModelSubPage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Groups extends ModelSubPage {
        public static final int $stable = 0;
        public static final Groups INSTANCE = new Groups();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Groups)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -265139824;
        }

        public String toString() {
            return "Groups";
        }

        private Groups() {
            super(1, null);
        }
    }

    /* JADX INFO: compiled from: ModelSetupScreen.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/ModelSubPage$GroupEdit;", "Lcom/wangzan101/mika/settings/ui/models/ModelSubPage;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class GroupEdit extends ModelSubPage {
        public static final int $stable = 0;
        private final String id;

        public static /* synthetic */ GroupEdit copy$default(GroupEdit groupEdit, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = groupEdit.id;
            }
            return groupEdit.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final GroupEdit copy(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new GroupEdit(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GroupEdit) && Intrinsics.areEqual(this.id, ((GroupEdit) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return "GroupEdit(id=" + this.id + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GroupEdit(String id) {
            super(2, null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        public final String getId() {
            return this.id;
        }
    }

    /* JADX INFO: compiled from: ModelSetupScreen.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/ModelSubPage$AddProvider;", "Lcom/wangzan101/mika/settings/ui/models/ModelSubPage;", "level", "", "<init>", "(I)V", "getLevel", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AddProvider extends ModelSubPage {
        public static final int $stable = 0;
        private final int level;

        public static /* synthetic */ AddProvider copy$default(AddProvider addProvider, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = addProvider.level;
            }
            return addProvider.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getLevel() {
            return this.level;
        }

        public final AddProvider copy(int level) {
            return new AddProvider(level);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AddProvider) && this.level == ((AddProvider) other).level;
        }

        public int hashCode() {
            return Integer.hashCode(this.level);
        }

        public String toString() {
            return "AddProvider(level=" + this.level + ")";
        }

        public AddProvider(int i) {
            super(i, null);
            this.level = i;
        }

        public final int getLevel() {
            return this.level;
        }
    }

    /* JADX INFO: compiled from: ModelSetupScreen.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/ModelSubPage$Detail;", "Lcom/wangzan101/mika/settings/ui/models/ModelSubPage;", "id", "", "fromProviders", "", "<init>", "(Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getFromProviders", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Detail extends ModelSubPage {
        public static final int $stable = 0;
        private final boolean fromProviders;
        private final String id;

        public static /* synthetic */ Detail copy$default(Detail detail, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = detail.id;
            }
            if ((i & 2) != 0) {
                z = detail.fromProviders;
            }
            return detail.copy(str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getFromProviders() {
            return this.fromProviders;
        }

        public final Detail copy(String id, boolean fromProviders) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new Detail(id, fromProviders);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Detail)) {
                return false;
            }
            Detail detail = (Detail) other;
            return Intrinsics.areEqual(this.id, detail.id) && this.fromProviders == detail.fromProviders;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + Boolean.hashCode(this.fromProviders);
        }

        public String toString() {
            return "Detail(id=" + this.id + ", fromProviders=" + this.fromProviders + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Detail(String id, boolean z) {
            super(z ? 2 : 1, null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            this.fromProviders = z;
        }

        public final boolean getFromProviders() {
            return this.fromProviders;
        }

        public final String getId() {
            return this.id;
        }
    }

    /* JADX INFO: compiled from: ModelSetupScreen.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/ModelSubPage$AllModels;", "Lcom/wangzan101/mika/settings/ui/models/ModelSubPage;", "id", "", "fromProviders", "", "<init>", "(Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getFromProviders", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AllModels extends ModelSubPage {
        public static final int $stable = 0;
        private final boolean fromProviders;
        private final String id;

        public static /* synthetic */ AllModels copy$default(AllModels allModels, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = allModels.id;
            }
            if ((i & 2) != 0) {
                z = allModels.fromProviders;
            }
            return allModels.copy(str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getFromProviders() {
            return this.fromProviders;
        }

        public final AllModels copy(String id, boolean fromProviders) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new AllModels(id, fromProviders);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AllModels)) {
                return false;
            }
            AllModels allModels = (AllModels) other;
            return Intrinsics.areEqual(this.id, allModels.id) && this.fromProviders == allModels.fromProviders;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + Boolean.hashCode(this.fromProviders);
        }

        public String toString() {
            return "AllModels(id=" + this.id + ", fromProviders=" + this.fromProviders + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AllModels(String id, boolean z) {
            super(z ? 3 : 2, null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            this.fromProviders = z;
        }

        public final boolean getFromProviders() {
            return this.fromProviders;
        }

        public final String getId() {
            return this.id;
        }
    }

    /* JADX INFO: compiled from: ModelSetupScreen.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/ModelSubPage$FallbackPick;", "Lcom/wangzan101/mika/settings/ui/models/ModelSubPage;", InterfacesKt.DESCRIBED_ROLE, "Lcom/wangzan101/mika/core/model/ModelRole;", "slot", "", "<init>", "(Lcom/wangzan101/mika/core/model/ModelRole;I)V", "getRole", "()Lcom/wangzan101/mika/core/model/ModelRole;", "getSlot", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FallbackPick extends ModelSubPage {
        public static final int $stable = 0;
        private final ModelRole role;
        private final int slot;

        public static /* synthetic */ FallbackPick copy$default(FallbackPick fallbackPick, ModelRole modelRole, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                modelRole = fallbackPick.role;
            }
            if ((i2 & 2) != 0) {
                i = fallbackPick.slot;
            }
            return fallbackPick.copy(modelRole, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ModelRole getRole() {
            return this.role;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getSlot() {
            return this.slot;
        }

        public final FallbackPick copy(ModelRole role, int slot) {
            Intrinsics.checkNotNullParameter(role, "role");
            return new FallbackPick(role, slot);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FallbackPick)) {
                return false;
            }
            FallbackPick fallbackPick = (FallbackPick) other;
            return this.role == fallbackPick.role && this.slot == fallbackPick.slot;
        }

        public int hashCode() {
            return (this.role.hashCode() * 31) + Integer.hashCode(this.slot);
        }

        public String toString() {
            return "FallbackPick(role=" + this.role + ", slot=" + this.slot + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FallbackPick(ModelRole role, int i) {
            super(1, null);
            Intrinsics.checkNotNullParameter(role, "role");
            this.role = role;
            this.slot = i;
        }

        public final ModelRole getRole() {
            return this.role;
        }

        public final int getSlot() {
            return this.slot;
        }
    }

    /* JADX INFO: compiled from: ModelSetupScreen.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/ModelSubPage$RolePick;", "Lcom/wangzan101/mika/settings/ui/models/ModelSubPage;", InterfacesKt.DESCRIBED_ROLE, "Lcom/wangzan101/mika/core/model/ModelRole;", "<init>", "(Lcom/wangzan101/mika/core/model/ModelRole;)V", "getRole", "()Lcom/wangzan101/mika/core/model/ModelRole;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RolePick extends ModelSubPage {
        public static final int $stable = 0;
        private final ModelRole role;

        public static /* synthetic */ RolePick copy$default(RolePick rolePick, ModelRole modelRole, int i, Object obj) {
            if ((i & 1) != 0) {
                modelRole = rolePick.role;
            }
            return rolePick.copy(modelRole);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ModelRole getRole() {
            return this.role;
        }

        public final RolePick copy(ModelRole role) {
            Intrinsics.checkNotNullParameter(role, "role");
            return new RolePick(role);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RolePick) && this.role == ((RolePick) other).role;
        }

        public int hashCode() {
            return this.role.hashCode();
        }

        public String toString() {
            return "RolePick(role=" + this.role + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RolePick(ModelRole role) {
            super(1, null);
            Intrinsics.checkNotNullParameter(role, "role");
            this.role = role;
        }

        public final ModelRole getRole() {
            return this.role;
        }
    }
}
