package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.core.device.shell.AutoOnBlock;
import com.wangzan101.mika.core.device.shell.HelperRestart;
import com.wangzan101.mika.core.device.shell.PermissionResult;
import com.wangzan101.mika.core.device.shell.RecoveryCapability;
import com.wangzan101.mika.core.device.shell.RecoveryConsent;
import com.wangzan101.mika.core.device.shell.RepairOutcome;
import com.wangzan101.mika.core.device.shell.RestoreOutcome;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecoverySection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001,B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0014J8\u0010\u0017\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u00162\b\b\u0002\u0010\u001d\u001a\u00020\u001eJ\u001c\u0010\u001f\u001a\u0004\u0018\u00010\t2\b\u0010 \u001a\u0004\u0018\u00010!2\b\b\u0002\u0010\"\u001a\u00020#J\u0012\u0010'\u001a\u0004\u0018\u00010\t2\b\u0010(\u001a\u0004\u0018\u00010)J\u0012\u0010*\u001a\u0004\u0018\u00010\t2\b\u0010 \u001a\u0004\u0018\u00010+R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010$\u001a\n &*\u0004\u0018\u00010%0%X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/settings/ui/RecoveryCopy;", "", "<init>", "()V", "switch", "Lcom/wangzan101/mika/settings/ui/RecoveryCopy$SwitchCopy;", "c", "Lcom/wangzan101/mika/core/device/shell/RecoveryCapability;", "NEED_SETUP", "", "getNEED_SETUP", "()Ljava/lang/String;", "FAILED", "getFAILED", "WORKING", "getWORKING", "LEARN", "getLEARN", "result", "r", "Lcom/wangzan101/mika/core/device/shell/PermissionResult;", "NEEDS_PAIRING", "", "pending", "consent", "Lcom/wangzan101/mika/core/device/shell/RecoveryConsent;", "paired", "", "autoFailed", "restart", "Lcom/wangzan101/mika/core/device/shell/HelperRestart;", "restarted", "o", "Lcom/wangzan101/mika/core/device/shell/RepairOutcome;", "zone", "Ljava/time/ZoneId;", "HH_MM", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "autoOnBlocked", "b", "Lcom/wangzan101/mika/core/device/shell/AutoOnBlock;", "lastRestore", "Lcom/wangzan101/mika/core/device/shell/RestoreOutcome;", "SwitchCopy", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecoveryCopy {
    public static final RecoveryCopy INSTANCE = new RecoveryCopy();
    private static final Set<RecoveryCapability> NEEDS_PAIRING = SetsKt.setOf((Object[]) new RecoveryCapability[]{RecoveryCapability.RestoreAfterReboot, RecoveryCapability.AutoWirelessDebugging});
    private static final DateTimeFormatter HH_MM = DateTimeFormatter.ofPattern("HH:mm");
    public static final int $stable = 8;

    /* JADX INFO: compiled from: RecoverySection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[RecoveryCapability.values().length];
            try {
                iArr[RecoveryCapability.Accessibility.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecoveryCapability.BatteryWhitelist.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RecoveryCapability.RestoreAfterReboot.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RecoveryCapability.AutoWirelessDebugging.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AutoOnBlock.values().length];
            try {
                iArr2[AutoOnBlock.NotAllowedHere.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[AutoOnBlock.Refused.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[AutoOnBlock.GaveUp.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[RestoreOutcome.values().length];
            try {
                iArr3[RestoreOutcome.Restored.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[RestoreOutcome.PermissionMissing.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[RestoreOutcome.SettingUnavailable.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[RestoreOutcome.NotRecovered.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: compiled from: RecoverySection.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/settings/ui/RecoveryCopy$SwitchCopy;", "", TerminalActivity.EXTRA_TITLE, "", "subtitle", "explain", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getExplain", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SwitchCopy {
        public static final int $stable = 0;
        private final String explain;
        private final String subtitle;
        private final String title;

        public static /* synthetic */ SwitchCopy copy$default(SwitchCopy switchCopy, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = switchCopy.title;
            }
            if ((i & 2) != 0) {
                str2 = switchCopy.subtitle;
            }
            if ((i & 4) != 0) {
                str3 = switchCopy.explain;
            }
            return switchCopy.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getExplain() {
            return this.explain;
        }

        public final SwitchCopy copy(String title, String subtitle, String explain) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(explain, "explain");
            return new SwitchCopy(title, subtitle, explain);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SwitchCopy)) {
                return false;
            }
            SwitchCopy switchCopy = (SwitchCopy) other;
            return Intrinsics.areEqual(this.title, switchCopy.title) && Intrinsics.areEqual(this.subtitle, switchCopy.subtitle) && Intrinsics.areEqual(this.explain, switchCopy.explain);
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.explain.hashCode();
        }

        public String toString() {
            return "SwitchCopy(title=" + this.title + ", subtitle=" + this.subtitle + ", explain=" + this.explain + ")";
        }

        public SwitchCopy(String title, String subtitle, String explain) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(explain, "explain");
            this.title = title;
            this.subtitle = subtitle;
            this.explain = explain;
        }

        public final String getExplain() {
            return this.explain;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    private RecoveryCopy() {
    }

    /* JADX INFO: renamed from: switch, reason: not valid java name */
    public final SwitchCopy m8612switch(RecoveryCapability c) {
        Intrinsics.checkNotNullParameter(c, "c");
        int i = WhenMappings.$EnumSwitchMapping$0[c.ordinal()];
        if (i == 1) {
            return new SwitchCopy(UiTextKt.tr(R.string.rec_a11y, new Object[0]), UiTextKt.tr(R.string.rec_default_on, new Object[0]), UiTextKt.tr(R.string.rec_a11y_body, new Object[0]));
        }
        if (i == 2) {
            return new SwitchCopy(UiTextKt.tr(R.string.rec_battery, new Object[0]), UiTextKt.tr(R.string.rec_default_on, new Object[0]), UiTextKt.tr(R.string.rec_battery_body, new Object[0]));
        }
        if (i == 3) {
            return new SwitchCopy(UiTextKt.tr(R.string.rec_boot, new Object[0]), UiTextKt.tr(R.string.rec_default_on, new Object[0]), UiTextKt.tr(R.string.rec_boot_body, new Object[0]));
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return new SwitchCopy(UiTextKt.tr(R.string.rec_auto_wireless, new Object[0]), UiTextKt.tr(R.string.rec_default_on, new Object[0]), UiTextKt.tr(R.string.rec_auto_wireless_body, new Object[0]));
    }

    public final String getNEED_SETUP() {
        return UiTextKt.tr(R.string.rec_need_setup, new Object[0]);
    }

    public final String getFAILED() {
        return UiTextKt.tr(R.string.rec_failed, new Object[0]);
    }

    public final String getWORKING() {
        return UiTextKt.tr(R.string.rec_working, new Object[0]);
    }

    public final String getLEARN() {
        return UiTextKt.tr(R.string.rec_learn_what, new Object[0]);
    }

    public final String result(PermissionResult r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (Intrinsics.areEqual(r, PermissionResult.Done.INSTANCE)) {
            return null;
        }
        if (Intrinsics.areEqual(r, PermissionResult.NoRunner.INSTANCE)) {
            return getNEED_SETUP();
        }
        if (r instanceof PermissionResult.Failed) {
            return getFAILED();
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ String pending$default(RecoveryCopy recoveryCopy, RecoveryCapability recoveryCapability, RecoveryConsent recoveryConsent, boolean z, Set set, HelperRestart helperRestart, int i, Object obj) {
        if ((i & 16) != 0) {
            helperRestart = HelperRestart.None;
        }
        return recoveryCopy.pending(recoveryCapability, recoveryConsent, z, set, helperRestart);
    }

    public final String pending(RecoveryCapability c, RecoveryConsent consent, boolean paired, Set<? extends RecoveryCapability> autoFailed, HelperRestart restart) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(consent, "consent");
        Intrinsics.checkNotNullParameter(autoFailed, "autoFailed");
        Intrinsics.checkNotNullParameter(restart, "restart");
        if (!consent.wants(c)) {
            return null;
        }
        if (restart == HelperRestart.UsbCommand && NEEDS_PAIRING.contains(c)) {
            return UiTextKt.tr(R.string.rec_needs_pairing, new Object[0]);
        }
        if (restart == HelperRestart.Shizuku && NEEDS_PAIRING.contains(c)) {
            return UiTextKt.tr(R.string.rec_shizuku_no_wireless, new Object[0]);
        }
        if (consent.isApplied(c)) {
            return null;
        }
        if (!paired) {
            return getNEED_SETUP();
        }
        if (autoFailed.contains(c)) {
            return getFAILED();
        }
        return null;
    }

    public static /* synthetic */ String restarted$default(RecoveryCopy recoveryCopy, RepairOutcome repairOutcome, ZoneId zoneId, int i, Object obj) {
        if ((i & 2) != 0) {
            zoneId = ZoneId.systemDefault();
        }
        return recoveryCopy.restarted(repairOutcome, zoneId);
    }

    public final String restarted(RepairOutcome o, ZoneId zone) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        if (o == null) {
            return null;
        }
        if (!o.getRestarted()) {
            o = null;
        }
        if (o != null) {
            return UiTextKt.tr(R.string.rec_restarted_at, HH_MM.format(Instant.ofEpochMilli(o.getAtMillis()).atZone(zone)));
        }
        return null;
    }

    public final String autoOnBlocked(AutoOnBlock b) {
        int i = b == null ? -1 : WhenMappings.$EnumSwitchMapping$1[b.ordinal()];
        if (i == -1) {
            return null;
        }
        if (i == 1) {
            return UiTextKt.tr(R.string.rec_not_allowed_here, new Object[0]);
        }
        if (i == 2) {
            return UiTextKt.tr(R.string.rec_refused, new Object[0]);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(R.string.rec_gave_up, new Object[0]);
    }

    public final String lastRestore(RestoreOutcome o) {
        int i = o == null ? -1 : WhenMappings.$EnumSwitchMapping$2[o.ordinal()];
        if (i == -1 || i == 1) {
            return null;
        }
        if (i == 2) {
            return UiTextKt.tr(R.string.rec_permission_missing, new Object[0]);
        }
        if (i == 3) {
            return UiTextKt.tr(R.string.rec_setting_unavailable, new Object[0]);
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(R.string.rec_not_recovered, new Object[0]);
    }
}
