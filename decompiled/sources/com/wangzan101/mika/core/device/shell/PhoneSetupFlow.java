package com.wangzan101.mika.core.device.shell;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PhoneSetupFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J&\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001d\u001a\u00020\u0011J\u0018\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010 \u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010!\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u001d\u0010$\u001a\u0004\u0018\u00010\u00152\u0006\u0010#\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010(\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u001a\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010#\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J:\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020.0-2\u0006\u0010/\u001a\u0002002\u0006\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u00101\u001a\u0004\u0018\u00010\b2\b\b\u0002\u00102\u001a\u00020.H\u0002J\u0016\u00103\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u00104\u001a\u00020\u0015R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/wangzan101/mika/core/device/shell/PhoneSetupFlow;", "", "<init>", "()V", "SWITCH_RELATED", "", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellFailure;", "REVISITABLE", "Lcom/wangzan101/mika/core/device/shell/SetupStep;", "getREVISITABLE", "()Ljava/util/Set;", "CONFIRMABLE", "getCONFIRMABLE", "STALL_MS", "", "USB_FAILURES", "view", "Lcom/wangzan101/mika/core/device/shell/SetupView;", "i", "Lcom/wangzan101/mika/core/device/shell/SetupInputs;", "unavailable", "", "developerSettingsMissing", "wirelessMissing", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/core/device/shell/BuiltinShellStatus;", "restart", "Lcom/wangzan101/mika/core/device/shell/HelperRestart;", "stallPoint", "v", "usbFallback", "steps", "natural", "working", "blocks", "step", "detected", "(Lcom/wangzan101/mika/core/device/shell/SetupStep;Lcom/wangzan101/mika/core/device/shell/SetupInputs;)Ljava/lang/Boolean;", "suspect", "Lcom/wangzan101/mika/core/device/shell/SetupSuspect;", "guide", "notifyIssue", "Lcom/wangzan101/mika/core/device/shell/PairingNotifyIssue;", "WIRELESS_STEPS", "marks", "", "Lcom/wangzan101/mika/core/device/shell/StepMark;", "done", "", "current", "mark", "effectiveStatus", "repair", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoneSetupFlow {
    public static final long STALL_MS = 45000;
    public static final PhoneSetupFlow INSTANCE = new PhoneSetupFlow();
    private static final Set<BuiltinShellFailure> SWITCH_RELATED = SetsKt.setOf((Object[]) new BuiltinShellFailure[]{BuiltinShellFailure.PairingWindowClosed, BuiltinShellFailure.ConnectFailed, BuiltinShellFailure.Unknown});
    private static final Set<SetupStep> REVISITABLE = SetsKt.minus((Set<? extends SetupStep>) CollectionsKt.toSet(SetupStep.getEntries()), SetupStep.Connect);
    private static final Set<SetupStep> CONFIRMABLE = SetsKt.setOf((Object[]) new SetupStep[]{SetupStep.DeveloperOptions, SetupStep.UsbDebugging, SetupStep.WirelessDebugging});
    private static final Set<BuiltinShellFailure> USB_FAILURES = SetsKt.setOf((Object[]) new BuiltinShellFailure[]{BuiltinShellFailure.PairingWindowClosed, BuiltinShellFailure.ConnectFailed, BuiltinShellFailure.UsbHelperStopped});
    private static final Set<SetupStep> WIRELESS_STEPS = SetsKt.setOf((Object[]) new SetupStep[]{SetupStep.WirelessDebugging, SetupStep.PairingCode});

    /* JADX INFO: compiled from: PhoneSetupFlow.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SetupStep.values().length];
            try {
                iArr[SetupStep.DeveloperOptions.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SetupStep.UsbDebugging.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SetupStep.Accessibility.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SetupStep.WirelessDebugging.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SetupStep.PairingCode.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SetupStep.Connect.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private PhoneSetupFlow() {
    }

    public final Set<SetupStep> getREVISITABLE() {
        return REVISITABLE;
    }

    public final Set<SetupStep> getCONFIRMABLE() {
        return CONFIRMABLE;
    }

    public final SetupView view(SetupInputs i) {
        Intrinsics.checkNotNullParameter(i, "i");
        if (!unavailable(i)) {
            SetupView setupViewSteps = steps(i);
            return setupViewSteps.copy((3581 & 1) != 0 ? setupViewSteps.phase : null, (3581 & 2) != 0 ? setupViewSteps.marks : null, (3581 & 4) != 0 ? setupViewSteps.current : null, (3581 & 8) != 0 ? setupViewSteps.failure : null, (3581 & 16) != 0 ? setupViewSteps.portFound : false, (3581 & 32) != 0 ? setupViewSteps.notifyIssue : null, (3581 & 64) != 0 ? setupViewSteps.autoRead : false, (3581 & 128) != 0 ? setupViewSteps.showAppInfo : false, (3581 & 256) != 0 ? setupViewSteps.suspect : null, (3581 & 512) != 0 ? setupViewSteps.revisiting : false, (3581 & 1024) != 0 ? setupViewSteps.usbFallback : INSTANCE.usbFallback(setupViewSteps, i), (3581 & 2048) != 0 ? setupViewSteps.restart : i.getRestart());
        }
        SetupPhase setupPhase = SetupPhase.Unavailable;
        EnumEntries<SetupStep> entries = SetupStep.getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(entries, 10)), 16));
        Iterator<SetupStep> it = entries.iterator();
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), StepMark.Todo);
        }
        return new SetupView(setupPhase, linkedHashMap, null, null, false, null, false, false, null, false, false, i.getRestart(), 2040, null);
    }

    public final boolean unavailable(boolean developerSettingsMissing, boolean wirelessMissing, BuiltinShellStatus status, HelperRestart restart) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(restart, "restart");
        return developerSettingsMissing && wirelessMissing && restart == HelperRestart.None && !Intrinsics.areEqual(status, BuiltinShellStatus.Running.INSTANCE) && !Intrinsics.areEqual(status, BuiltinShellStatus.Connecting.INSTANCE);
    }

    public final boolean unavailable(SetupInputs i) {
        Intrinsics.checkNotNullParameter(i, "i");
        return unavailable(i.getDeveloperSettingsMissing(), i.getWirelessMissing(), i.getStatus(), i.getRestart());
    }

    public final SetupStep stallPoint(SetupView v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (v.getPhase() == SetupPhase.Working) {
            return SetupStep.Connect;
        }
        if (v.getPhase() == SetupPhase.Guide) {
            if (v.getCurrent() == SetupStep.WirelessDebugging) {
                return SetupStep.WirelessDebugging;
            }
            if (v.getCurrent() == SetupStep.PairingCode && !v.getPortFound()) {
                return SetupStep.PairingCode;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005f  */
    private final boolean usbFallback(SetupView v, SetupInputs i) {
        if (v.getPhase() == SetupPhase.Success) {
            return false;
        }
        if ((v.getPhase() != SetupPhase.Working && (v.getCurrent() == null || v.getCurrent().compareTo(SetupStep.WirelessDebugging) < 0)) || (!i.getWirelessMissing() && !i.getUsbAsked())) {
            Set<BuiltinShellFailure> set = USB_FAILURES;
            BuiltinShellStatus.Failed failure = v.getFailure();
            if (!CollectionsKt.contains(set, failure != null ? failure.getReason() : null)) {
                if (v.getPhase() == SetupPhase.Failed) {
                    SetupSuspect suspect = v.getSuspect();
                    if ((suspect != null ? suspect.getStep() : null) != SetupStep.WirelessDebugging) {
                        return stallPoint(v) != null ? false : false;
                    }
                } else if (stallPoint(v) != null || i.getStalledMs() < 45000) {
                }
            }
        }
        return true;
    }

    private final SetupView steps(SetupInputs i) {
        BuiltinShellStatus builtinShellStatusEffectiveStatus = effectiveStatus(i.getStatus(), i.getRepair());
        if (Intrinsics.areEqual(builtinShellStatusEffectiveStatus, BuiltinShellStatus.Running.INSTANCE)) {
            return new SetupView(SetupPhase.Success, marks$default(this, SetupStep.getEntries().size(), i, null, null, 12, null), null, null, false, null, false, false, null, false, false, null, 4088, null);
        }
        SetupView setupViewNatural = natural(i, builtinShellStatusEffectiveStatus);
        SetupStep revisit = i.getRevisit();
        if (revisit != null) {
            if (!REVISITABLE.contains(revisit) || Intrinsics.areEqual(builtinShellStatusEffectiveStatus, BuiltinShellStatus.Connecting.INSTANCE)) {
                revisit = null;
            }
            if (revisit != null) {
                if (setupViewNatural.getPhase() == SetupPhase.Guide && setupViewNatural.getCurrent() != null && setupViewNatural.getCurrent().compareTo(revisit) < 0) {
                    return setupViewNatural;
                }
                Map<SetupStep, StepMark> marks = setupViewNatural.getMarks();
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(marks.size()));
                Iterator<T> it = marks.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    StepMark stepMark = (StepMark) entry.getValue();
                    if (stepMark == StepMark.Current) {
                        stepMark = StepMark.Todo;
                    }
                    linkedHashMap.put(key, stepMark);
                }
                Map mapPlus = MapsKt.plus(linkedHashMap, TuplesKt.to(revisit, StepMark.Current));
                SetupView setupViewGuide = guide(revisit, i);
                return setupViewGuide.copy((3581 & 1) != 0 ? setupViewGuide.phase : null, (3581 & 2) != 0 ? setupViewGuide.marks : mapPlus, (3581 & 4) != 0 ? setupViewGuide.current : null, (3581 & 8) != 0 ? setupViewGuide.failure : null, (3581 & 16) != 0 ? setupViewGuide.portFound : false, (3581 & 32) != 0 ? setupViewGuide.notifyIssue : null, (3581 & 64) != 0 ? setupViewGuide.autoRead : false, (3581 & 128) != 0 ? setupViewGuide.showAppInfo : false, (3581 & 256) != 0 ? setupViewGuide.suspect : null, (3581 & 512) != 0 ? setupViewGuide.revisiting : true, (3581 & 1024) != 0 ? setupViewGuide.usbFallback : false, (3581 & 2048) != 0 ? setupViewGuide.restart : null);
            }
        }
        return setupViewNatural;
    }

    private final SetupView natural(SetupInputs i, BuiltinShellStatus status) {
        if (blocks(SetupStep.DeveloperOptions, i)) {
            return guide(SetupStep.DeveloperOptions, i);
        }
        if (blocks(SetupStep.UsbDebugging, i)) {
            return guide(SetupStep.UsbDebugging, i);
        }
        if (blocks(SetupStep.Accessibility, i)) {
            return guide(SetupStep.Accessibility, i);
        }
        if (Intrinsics.areEqual(status, BuiltinShellStatus.Connecting.INSTANCE)) {
            return working(i);
        }
        boolean z = status instanceof BuiltinShellStatus.Failed;
        if (z) {
            BuiltinShellStatus.Failed failed = (BuiltinShellStatus.Failed) status;
            if (failed.getReason() == BuiltinShellFailure.UsbHelperStopped) {
                return new SetupView(SetupPhase.Failed, marks(SetupStep.Connect.ordinal(), i, SetupStep.Connect, StepMark.Failed), SetupStep.Connect, failed, false, null, false, false, null, false, false, null, 4080, null);
            }
        }
        boolean zContains = i.getConfirmed().contains(SetupStep.WirelessDebugging);
        if (!zContains && (Intrinsics.areEqual((Object) i.getWirelessDebugging(), (Object) false) || (i.getWirelessDebugging() == null && Intrinsics.areEqual(status, BuiltinShellStatus.WirelessDebuggingOff.INSTANCE)))) {
            return guide(SetupStep.WirelessDebugging, i);
        }
        if (Intrinsics.areEqual(status, BuiltinShellStatus.WirelessDebuggingOff.INSTANCE) && zContains && !Intrinsics.areEqual((Object) i.getWirelessDebugging(), (Object) true)) {
            return new SetupView(SetupPhase.Failed, marks(SetupStep.Connect.ordinal(), i, SetupStep.Connect, StepMark.Failed), SetupStep.Connect, null, false, null, false, false, new SetupSuspect(SetupStep.WirelessDebugging, i.getWirelessDebugging() == null), false, false, null, 3832, null);
        }
        if (Intrinsics.areEqual(status, BuiltinShellStatus.Running.INSTANCE)) {
            throw new IllegalStateException("handled above".toString());
        }
        if (Intrinsics.areEqual(status, BuiltinShellStatus.Connecting.INSTANCE)) {
            throw new IllegalStateException("handled above".toString());
        }
        if (Intrinsics.areEqual(status, BuiltinShellStatus.WirelessDebuggingOff.INSTANCE)) {
            return working(i);
        }
        if (Intrinsics.areEqual(status, BuiltinShellStatus.NotPaired.INSTANCE)) {
            return guide(SetupStep.PairingCode, i);
        }
        if (!z) {
            throw new NoWhenBranchMatchedException();
        }
        BuiltinShellStatus.Failed failed2 = (BuiltinShellStatus.Failed) status;
        SetupStep setupStep = (failed2.getReason().getDuringPairing() || failed2.getFix() == BuiltinShellFix.RePair) ? SetupStep.PairingCode : SetupStep.Connect;
        return new SetupView(SetupPhase.Failed, marks(setupStep.ordinal(), i, setupStep, StepMark.Failed), setupStep, failed2, setupStep == SetupStep.PairingCode && (i.getDiscovery() instanceof PairingDiscovery.Found), notifyIssue(setupStep, i), setupStep == SetupStep.PairingCode && i.getAccessibility(), false, SWITCH_RELATED.contains(failed2.getReason()) ? suspect(i) : null, false, false, null, 3712, null);
    }

    private final SetupView working(SetupInputs i) {
        return new SetupView(SetupPhase.Working, marks$default(this, SetupStep.Connect.ordinal(), i, SetupStep.Connect, null, 8, null), null, null, false, null, false, false, null, false, false, null, 4088, null);
    }

    private final boolean blocks(SetupStep step, SetupInputs i) {
        if (!Intrinsics.areEqual((Object) detected(step, i), (Object) false) || i.getConfirmed().contains(step)) {
            return false;
        }
        return (step == SetupStep.Accessibility && i.getAccessibilitySkipped()) ? false : true;
    }

    public final Boolean detected(SetupStep step, SetupInputs i) {
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(i, "i");
        switch (WhenMappings.$EnumSwitchMapping$0[step.ordinal()]) {
            case 1:
                return Boolean.valueOf(i.getDeveloperOptions());
            case 2:
                return Boolean.valueOf(i.getUsbDebugging());
            case 3:
                return Boolean.valueOf(i.getAccessibility());
            case 4:
                return i.getWirelessDebugging();
            case 5:
            case 6:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final SetupSuspect suspect(SetupInputs i) {
        if (!i.getDeveloperOptions()) {
            return new SetupSuspect(SetupStep.DeveloperOptions, false);
        }
        if (Intrinsics.areEqual((Object) i.getWirelessDebugging(), (Object) true)) {
            return null;
        }
        return new SetupSuspect(SetupStep.WirelessDebugging, i.getWirelessDebugging() == null);
    }

    private final SetupView guide(SetupStep step, SetupInputs i) {
        return new SetupView(SetupPhase.Guide, marks$default(this, step.ordinal(), i, step, null, 8, null), step, null, step == SetupStep.PairingCode && (i.getDiscovery() instanceof PairingDiscovery.Found), notifyIssue(step, i), step == SetupStep.PairingCode && i.getAccessibility(), step == SetupStep.Accessibility && i.getRestrictedSettings(), null, false, false, null, 3848, null);
    }

    private final PairingNotifyIssue notifyIssue(SetupStep step, SetupInputs i) {
        if (step != SetupStep.PairingCode) {
            return null;
        }
        if (!i.getNotificationsAllowed()) {
            return PairingNotifyIssue.NotificationsOff;
        }
        if (i.getPairingChannel() == PairingChannelHealth.Off) {
            return PairingNotifyIssue.ChannelOff;
        }
        if (i.getPairingChannel() == PairingChannelHealth.Lowered) {
            return PairingNotifyIssue.NotHeadsUp;
        }
        return null;
    }

    static /* synthetic */ Map marks$default(PhoneSetupFlow phoneSetupFlow, int i, SetupInputs setupInputs, SetupStep setupStep, StepMark stepMark, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            setupStep = null;
        }
        if ((i2 & 8) != 0) {
            stepMark = StepMark.Current;
        }
        return phoneSetupFlow.marks(i, setupInputs, setupStep, stepMark);
    }

    private final Map<SetupStep, StepMark> marks(int done, SetupInputs i, SetupStep current, StepMark mark) {
        StepMark stepMark;
        EnumEntries<SetupStep> entries = SetupStep.getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(entries, 10)), 16));
        for (SetupStep setupStep : entries) {
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            SetupStep setupStep2 = setupStep;
            if (setupStep2.ordinal() < done && setupStep2 == SetupStep.Accessibility && !i.getAccessibility() && !i.getConfirmed().contains(setupStep2)) {
                stepMark = StepMark.Skipped;
            } else if (setupStep2.ordinal() < done && WIRELESS_STEPS.contains(setupStep2) && i.getRestart() == HelperRestart.UsbCommand) {
                stepMark = StepMark.Skipped;
            } else if (setupStep2.ordinal() < done) {
                stepMark = StepMark.Done;
            } else {
                stepMark = setupStep2 == current ? mark : StepMark.Todo;
            }
            linkedHashMap2.put(setupStep, stepMark);
        }
        return linkedHashMap;
    }

    public final BuiltinShellStatus effectiveStatus(BuiltinShellStatus status, boolean repair) {
        Intrinsics.checkNotNullParameter(status, "status");
        return (!repair || (status instanceof BuiltinShellStatus.Connecting)) ? status : BuiltinShellStatus.NotPaired.INSTANCE;
    }
}
