package com.wangzan101.mika.settings.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.core.device.shell.BuiltinShellFix;
import com.wangzan101.mika.core.device.shell.SetupPhase;
import com.wangzan101.mika.core.device.shell.SetupStep;
import com.wangzan101.mika.core.device.shell.SetupView;
import com.wangzan101.mika.core.device.shell.StepMark;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhoneSetupScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class PhoneSetupScreenKt$PhoneSetupContent$8$1$1$2 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ boolean $canRevisit;
    final /* synthetic */ boolean $headsUpLowered;
    final /* synthetic */ Function0<Unit> $onAllowNotifications;
    final /* synthetic */ Function0<Unit> $onAppInfo;
    final /* synthetic */ Function0<Unit> $onAskUsb;
    final /* synthetic */ Function1<SetupStep, Unit> $onConfirmStep;
    final /* synthetic */ Function1<Integer, Unit> $onConnectPort;
    final /* synthetic */ Function0<Unit> $onCopyUsbCommand;
    final /* synthetic */ Function0<Unit> $onDiagnostics;
    final /* synthetic */ Function1<BuiltinShellFix, Unit> $onFailureFix;
    final /* synthetic */ Function0<Unit> $onOpenHeadsUp;
    final /* synthetic */ Function0<Unit> $onOpenPairingChannel;
    final /* synthetic */ Function1<SetupStep, Unit> $onRevisit;
    final /* synthetic */ Function0<Unit> $onSkipAccessibility;
    final /* synthetic */ Function1<SetupStep, Unit> $onStepAction;
    final /* synthetic */ Function2<String, Integer, Unit> $onSubmit;
    final /* synthetic */ boolean $scanning;
    final /* synthetic */ String $usbCommand;
    final /* synthetic */ SetupView $view;

    /* JADX WARN: Multi-variable type inference failed */
    PhoneSetupScreenKt$PhoneSetupContent$8$1$1$2(SetupView setupView, Function1<? super SetupStep, Unit> function1, boolean z, Function1<? super SetupStep, Unit> function2, Function1<? super BuiltinShellFix, Unit> function3, Function0<Unit> function0, Function0<Unit> function4, boolean z2, Function0<Unit> function5, Function1<? super SetupStep, Unit> function6, Function2<? super String, ? super Integer, Unit> function7, Function0<Unit> function8, Function0<Unit> function9, Function0<Unit> function10, Function1<? super Integer, Unit> function11, boolean z3, String str, Function0<Unit> function12, Function0<Unit> function13) {
        this.$view = setupView;
        this.$onRevisit = function1;
        this.$canRevisit = z;
        this.$onStepAction = function2;
        this.$onFailureFix = function3;
        this.$onAllowNotifications = function0;
        this.$onOpenPairingChannel = function4;
        this.$headsUpLowered = z2;
        this.$onOpenHeadsUp = function5;
        this.$onConfirmStep = function6;
        this.$onSubmit = function7;
        this.$onAppInfo = function8;
        this.$onSkipAccessibility = function9;
        this.$onDiagnostics = function10;
        this.$onConnectPort = function11;
        this.$scanning = z3;
        this.$usbCommand = str;
        this.$onCopyUsbCommand = function12;
        this.$onAskUsb = function13;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, SetupStep setupStep) {
        function1.invoke(setupStep);
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
        Function0 function0;
        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(484484784, i, -1, "com.wangzan101.mika.settings.ui.PhoneSetupContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PhoneSetupScreen.kt:311)");
        }
        EnumEntries<SetupStep> entries = SetupStep.getEntries();
        SetupView setupView = this.$view;
        final Function1<SetupStep, Unit> function1 = this.$onRevisit;
        boolean z = this.$canRevisit;
        Function1<SetupStep, Unit> function2 = this.$onStepAction;
        Function1<BuiltinShellFix, Unit> function3 = this.$onFailureFix;
        Function0<Unit> function4 = this.$onAllowNotifications;
        Function0<Unit> function5 = this.$onOpenPairingChannel;
        boolean z2 = this.$headsUpLowered;
        Function0<Unit> function6 = this.$onOpenHeadsUp;
        Function1<SetupStep, Unit> function7 = this.$onConfirmStep;
        Function2<String, Integer, Unit> function8 = this.$onSubmit;
        Function0<Unit> function9 = this.$onAppInfo;
        Function0<Unit> function10 = this.$onSkipAccessibility;
        Function0<Unit> function11 = function5;
        Function0<Unit> function12 = this.$onDiagnostics;
        Function1<Integer, Unit> function13 = this.$onConnectPort;
        boolean z3 = this.$scanning;
        String str = this.$usbCommand;
        Function0<Unit> function14 = this.$onCopyUsbCommand;
        Function0<Unit> function15 = this.$onAskUsb;
        Iterator<SetupStep> it = entries.iterator();
        while (it.hasNext()) {
            final SetupStep next = it.next();
            final Function0<Unit> function16 = function10;
            StepMark stepMark = (StepMark) MapsKt.getValue(setupView.getMarks(), next);
            final Function0<Unit> function17 = function15;
            boolean z4 = next == setupView.getCurrent();
            boolean z5 = next.ordinal() == 0;
            composer.startReplaceGroup(1733417990);
            if (PhoneSetupScreenKt.PhoneSetupContent$revisitable(z, setupView, next)) {
                composer.startReplaceGroup(-1633490746);
                boolean zChanged = composer.changed(next.ordinal()) | composer.changed(function1);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneSetupScreenKt$PhoneSetupContent$8$1$1$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PhoneSetupScreenKt$PhoneSetupContent$8$1$1$2.invoke$lambda$2$lambda$1$lambda$0(function1, next);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                function0 = (Function0) objRememberedValue;
            } else {
                function0 = null;
            }
            composer.endReplaceGroup();
            final Function0<Unit> function18 = function9;
            final Function2<String, Integer, Unit> function19 = function8;
            final SetupView setupView2 = setupView;
            final Function1<SetupStep, Unit> function20 = function7;
            final Function1<SetupStep, Unit> function21 = function2;
            final Function0<Unit> function22 = function6;
            final Function1<BuiltinShellFix, Unit> function23 = function3;
            final boolean z6 = z2;
            final Function0<Unit> function24 = function4;
            final Function0<Unit> function25 = function14;
            final Function0<Unit> function26 = function11;
            final Function0<Unit> function27 = function12;
            final Function1<Integer, Unit> function28 = function13;
            final boolean z7 = z3;
            final String str2 = str;
            final Function1<SetupStep, Unit> function29 = function1;
            PhoneSetupScreenKt.StepRow(next, stepMark, z4, z5, function0, ComposableLambdaKt.rememberComposableLambda(-1703018112, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneSetupScreenKt$PhoneSetupContent$8$1$1$2$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i2) {
                    if ((i2 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1703018112, i2, -1, "com.wangzan101.mika.settings.ui.PhoneSetupContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PhoneSetupScreen.kt:316)");
                    }
                    composer2.startReplaceGroup(-217864407);
                    if (next == setupView2.getCurrent()) {
                        PhoneSetupScreenKt.CurrentStepBody(next, setupView2, function21, function23, function24, function26, z6, function22, function20, function19, function18, function16, function29, function27, function28, composer2, 0, 0);
                    }
                    composer2.endReplaceGroup();
                    boolean z8 = next == SetupStep.Connect && setupView2.getPhase() == SetupPhase.Working;
                    composer2.startReplaceGroup(-217848670);
                    if (z8) {
                        PhoneSetupScreenKt.WorkingLine(z7, composer2, 0);
                    }
                    composer2.endReplaceGroup();
                    if (str2 != null && (next == setupView2.getCurrent() || z8)) {
                        if (setupView2.getUsbFallback()) {
                            composer2.startReplaceGroup(-217842632);
                            PhoneSetupScreenKt.UsbStartCard(setupView2.getRestart(), str2, function25, composer2, 0);
                            composer2.endReplaceGroup();
                        } else {
                            if (next == SetupStep.WirelessDebugging) {
                                composer2.startReplaceGroup(-217838181);
                                PhoneSetupScreenKt.LinkText(PhoneSetupCopy.INSTANCE.getUSB_ASK(), "setup-usb-ask", function17, composer2, 48);
                            } else {
                                composer2.startReplaceGroup(1837007682);
                            }
                            composer2.endReplaceGroup();
                        }
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE);
            function1 = function1;
            function15 = function17;
            function4 = function4;
            function3 = function23;
            function2 = function2;
            z = z;
            setupView = setupView;
            function10 = function16;
            function9 = function18;
            function8 = function19;
            function7 = function20;
            function6 = function22;
            z2 = z6;
            function11 = function26;
            function12 = function27;
            function13 = function28;
            z3 = z7;
            str = str2;
            function14 = function25;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
