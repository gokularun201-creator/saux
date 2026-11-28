package com.wangzan101.mika.settings;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.device.shell.BuiltinShellStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Prerequisites.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b\u0082\u0001\u0007\t\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/settings/Problem;", "", "SystemTooOld", "PhoneHelper", "Accessibility", "NoModel", "NotificationsOff", "AttentionLowered", "FocusMayLeak", "Lcom/wangzan101/mika/settings/Problem$Accessibility;", "Lcom/wangzan101/mika/settings/Problem$AttentionLowered;", "Lcom/wangzan101/mika/settings/Problem$FocusMayLeak;", "Lcom/wangzan101/mika/settings/Problem$NoModel;", "Lcom/wangzan101/mika/settings/Problem$NotificationsOff;", "Lcom/wangzan101/mika/settings/Problem$PhoneHelper;", "Lcom/wangzan101/mika/settings/Problem$SystemTooOld;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface Problem {

    /* JADX INFO: compiled from: Prerequisites.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/settings/Problem$SystemTooOld;", "Lcom/wangzan101/mika/settings/Problem;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SystemTooOld implements Problem {
        public static final int $stable = 0;
        public static final SystemTooOld INSTANCE = new SystemTooOld();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SystemTooOld)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -2061745037;
        }

        public String toString() {
            return "SystemTooOld";
        }

        private SystemTooOld() {
        }
    }

    /* JADX INFO: compiled from: Prerequisites.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/settings/Problem$PhoneHelper;", "Lcom/wangzan101/mika/settings/Problem;", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/core/device/shell/BuiltinShellStatus;", "<init>", "(Lcom/wangzan101/mika/core/device/shell/BuiltinShellStatus;)V", "getStatus", "()Lcom/wangzan101/mika/core/device/shell/BuiltinShellStatus;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PhoneHelper implements Problem {
        public static final int $stable = 8;
        private final BuiltinShellStatus status;

        public static /* synthetic */ PhoneHelper copy$default(PhoneHelper phoneHelper, BuiltinShellStatus builtinShellStatus, int i, Object obj) {
            if ((i & 1) != 0) {
                builtinShellStatus = phoneHelper.status;
            }
            return phoneHelper.copy(builtinShellStatus);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final BuiltinShellStatus getStatus() {
            return this.status;
        }

        public final PhoneHelper copy(BuiltinShellStatus status) {
            Intrinsics.checkNotNullParameter(status, "status");
            return new PhoneHelper(status);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PhoneHelper) && Intrinsics.areEqual(this.status, ((PhoneHelper) other).status);
        }

        public int hashCode() {
            return this.status.hashCode();
        }

        public String toString() {
            return "PhoneHelper(status=" + this.status + ")";
        }

        public PhoneHelper(BuiltinShellStatus status) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
        }

        public final BuiltinShellStatus getStatus() {
            return this.status;
        }
    }

    /* JADX INFO: compiled from: Prerequisites.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/settings/Problem$Accessibility;", "Lcom/wangzan101/mika/settings/Problem;", "state", "Lcom/wangzan101/mika/settings/AccessibilityState;", "userLocked", "", "restrictedSettings", "<init>", "(Lcom/wangzan101/mika/settings/AccessibilityState;ZZ)V", "getState", "()Lcom/wangzan101/mika/settings/AccessibilityState;", "getUserLocked", "()Z", "getRestrictedSettings", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Accessibility implements Problem {
        public static final int $stable = 0;
        private final boolean restrictedSettings;
        private final AccessibilityState state;
        private final boolean userLocked;

        public static /* synthetic */ Accessibility copy$default(Accessibility accessibility, AccessibilityState accessibilityState, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                accessibilityState = accessibility.state;
            }
            if ((i & 2) != 0) {
                z = accessibility.userLocked;
            }
            if ((i & 4) != 0) {
                z2 = accessibility.restrictedSettings;
            }
            return accessibility.copy(accessibilityState, z, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AccessibilityState getState() {
            return this.state;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getUserLocked() {
            return this.userLocked;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getRestrictedSettings() {
            return this.restrictedSettings;
        }

        public final Accessibility copy(AccessibilityState state, boolean userLocked, boolean restrictedSettings) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new Accessibility(state, userLocked, restrictedSettings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Accessibility)) {
                return false;
            }
            Accessibility accessibility = (Accessibility) other;
            return this.state == accessibility.state && this.userLocked == accessibility.userLocked && this.restrictedSettings == accessibility.restrictedSettings;
        }

        public int hashCode() {
            return (((this.state.hashCode() * 31) + Boolean.hashCode(this.userLocked)) * 31) + Boolean.hashCode(this.restrictedSettings);
        }

        public String toString() {
            return "Accessibility(state=" + this.state + ", userLocked=" + this.userLocked + ", restrictedSettings=" + this.restrictedSettings + ")";
        }

        public Accessibility(AccessibilityState state, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(state, "state");
            this.state = state;
            this.userLocked = z;
            this.restrictedSettings = z2;
        }

        public /* synthetic */ Accessibility(AccessibilityState accessibilityState, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(accessibilityState, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2);
        }

        public final boolean getRestrictedSettings() {
            return this.restrictedSettings;
        }

        public final AccessibilityState getState() {
            return this.state;
        }

        public final boolean getUserLocked() {
            return this.userLocked;
        }
    }

    /* JADX INFO: compiled from: Prerequisites.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/settings/Problem$NoModel;", "Lcom/wangzan101/mika/settings/Problem;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NoModel implements Problem {
        public static final int $stable = 0;
        public static final NoModel INSTANCE = new NoModel();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NoModel)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -5950953;
        }

        public String toString() {
            return "NoModel";
        }

        private NoModel() {
        }
    }

    /* JADX INFO: compiled from: Prerequisites.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/settings/Problem$NotificationsOff;", "Lcom/wangzan101/mika/settings/Problem;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NotificationsOff implements Problem {
        public static final int $stable = 0;
        public static final NotificationsOff INSTANCE = new NotificationsOff();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotificationsOff)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1758926872;
        }

        public String toString() {
            return "NotificationsOff";
        }

        private NotificationsOff() {
        }
    }

    /* JADX INFO: compiled from: Prerequisites.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/settings/Problem$AttentionLowered;", "Lcom/wangzan101/mika/settings/Problem;", "attention", "", "result", "<init>", "(ZZ)V", "getAttention", "()Z", "getResult", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AttentionLowered implements Problem {
        public static final int $stable = 0;
        private final boolean attention;
        private final boolean result;

        public static /* synthetic */ AttentionLowered copy$default(AttentionLowered attentionLowered, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = attentionLowered.attention;
            }
            if ((i & 2) != 0) {
                z2 = attentionLowered.result;
            }
            return attentionLowered.copy(z, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getAttention() {
            return this.attention;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getResult() {
            return this.result;
        }

        public final AttentionLowered copy(boolean attention, boolean result) {
            return new AttentionLowered(attention, result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AttentionLowered)) {
                return false;
            }
            AttentionLowered attentionLowered = (AttentionLowered) other;
            return this.attention == attentionLowered.attention && this.result == attentionLowered.result;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.attention) * 31) + Boolean.hashCode(this.result);
        }

        public String toString() {
            return "AttentionLowered(attention=" + this.attention + ", result=" + this.result + ")";
        }

        public AttentionLowered(boolean z, boolean z2) {
            this.attention = z;
            this.result = z2;
        }

        public final boolean getAttention() {
            return this.attention;
        }

        public final boolean getResult() {
            return this.result;
        }
    }

    /* JADX INFO: compiled from: Prerequisites.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/settings/Problem$FocusMayLeak;", "Lcom/wangzan101/mika/settings/Problem;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FocusMayLeak implements Problem {
        public static final int $stable = 0;
        public static final FocusMayLeak INSTANCE = new FocusMayLeak();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FocusMayLeak)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -938827871;
        }

        public String toString() {
            return "FocusMayLeak";
        }

        private FocusMayLeak() {
        }
    }
}
