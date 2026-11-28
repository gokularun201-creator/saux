package com.wangzan101.mika.settings;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderTypes.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/settings/RoleChoice;", "", ExifInterface.TAG_MODEL, "Group", "SameAsMain", "Off", "Lcom/wangzan101/mika/settings/RoleChoice$Group;", "Lcom/wangzan101/mika/settings/RoleChoice$Model;", "Lcom/wangzan101/mika/settings/RoleChoice$Off;", "Lcom/wangzan101/mika/settings/RoleChoice$SameAsMain;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RoleChoice {

    /* JADX INFO: compiled from: ProviderTypes.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/settings/RoleChoice$Model;", "Lcom/wangzan101/mika/settings/RoleChoice;", "configId", "", "<init>", "(Ljava/lang/String;)V", "getConfigId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Model implements RoleChoice {
        public static final int $stable = 0;
        private final String configId;

        public static /* synthetic */ Model copy$default(Model model, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = model.configId;
            }
            return model.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getConfigId() {
            return this.configId;
        }

        public final Model copy(String configId) {
            Intrinsics.checkNotNullParameter(configId, "configId");
            return new Model(configId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Model) && Intrinsics.areEqual(this.configId, ((Model) other).configId);
        }

        public int hashCode() {
            return this.configId.hashCode();
        }

        public String toString() {
            return "Model(configId=" + this.configId + ")";
        }

        public Model(String configId) {
            Intrinsics.checkNotNullParameter(configId, "configId");
            this.configId = configId;
        }

        public final String getConfigId() {
            return this.configId;
        }
    }

    /* JADX INFO: compiled from: ProviderTypes.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/settings/RoleChoice$Group;", "Lcom/wangzan101/mika/settings/RoleChoice;", "groupId", "", "<init>", "(Ljava/lang/String;)V", "getGroupId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Group implements RoleChoice {
        public static final int $stable = 0;
        private final String groupId;

        public static /* synthetic */ Group copy$default(Group group, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = group.groupId;
            }
            return group.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGroupId() {
            return this.groupId;
        }

        public final Group copy(String groupId) {
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            return new Group(groupId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Group) && Intrinsics.areEqual(this.groupId, ((Group) other).groupId);
        }

        public int hashCode() {
            return this.groupId.hashCode();
        }

        public String toString() {
            return "Group(groupId=" + this.groupId + ")";
        }

        public Group(String groupId) {
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            this.groupId = groupId;
        }

        public final String getGroupId() {
            return this.groupId;
        }
    }

    /* JADX INFO: compiled from: ProviderTypes.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/settings/RoleChoice$SameAsMain;", "Lcom/wangzan101/mika/settings/RoleChoice;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SameAsMain implements RoleChoice {
        public static final int $stable = 0;
        public static final SameAsMain INSTANCE = new SameAsMain();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SameAsMain)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1944639462;
        }

        public String toString() {
            return "SameAsMain";
        }

        private SameAsMain() {
        }
    }

    /* JADX INFO: compiled from: ProviderTypes.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/settings/RoleChoice$Off;", "Lcom/wangzan101/mika/settings/RoleChoice;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Off implements RoleChoice {
        public static final int $stable = 0;
        public static final Off INSTANCE = new Off();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Off)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 239767610;
        }

        public String toString() {
            return "Off";
        }

        private Off() {
        }
    }
}
