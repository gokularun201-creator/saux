package com.wangzan101.mika.settings.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import com.wangzan101.mika.core.device.shell.RecoveryCapability;
import com.wangzan101.mika.ui.components.ControlsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecoverySection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class RecoverySectionKt$RecoverySection$1$1$1 implements Function3<RowScope, Composer, Integer, Unit> {
    final /* synthetic */ RecoveryCapability $busy;
    final /* synthetic */ RecoveryCapability $cap;
    final /* synthetic */ boolean $on;
    final /* synthetic */ Function2<RecoveryCapability, Boolean, Unit> $onToggle;

    /* JADX WARN: Multi-variable type inference failed */
    RecoverySectionKt$RecoverySection$1$1$1(boolean z, Function2<? super RecoveryCapability, ? super Boolean, Unit> function2, RecoveryCapability recoveryCapability, RecoveryCapability recoveryCapability2) {
        this.$on = z;
        this.$onToggle = function2;
        this.$cap = recoveryCapability;
        this.$busy = recoveryCapability2;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
        invoke(rowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function2 function2, RecoveryCapability recoveryCapability, boolean z) {
        function2.invoke(recoveryCapability, Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    public final void invoke(RowScope ListRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1700151970, i, -1, "com.wangzan101.mika.settings.ui.RecoverySection.<anonymous>.<anonymous>.<anonymous> (RecoverySection.kt:186)");
        }
        boolean z = this.$on;
        composer.startReplaceGroup(-1633490746);
        boolean zChanged = composer.changed(this.$onToggle) | composer.changed(this.$cap.ordinal());
        final Function2<RecoveryCapability, Boolean, Unit> function2 = this.$onToggle;
        final RecoveryCapability recoveryCapability = this.$cap;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.RecoverySectionKt$RecoverySection$1$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RecoverySectionKt$RecoverySection$1$1$1.invoke$lambda$1$lambda$0(function2, recoveryCapability, ((Boolean) obj).booleanValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        Function1 function1 = (Function1) objRememberedValue;
        composer.endReplaceGroup();
        ControlsKt.MikaSwitch(z, function1, TestTagKt.testTag(Modifier.INSTANCE, "recovery-" + this.$cap.name()), this.$busy == null, composer, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
