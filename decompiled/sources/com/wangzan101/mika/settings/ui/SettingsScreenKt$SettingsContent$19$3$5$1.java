package com.wangzan101.mika.settings.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.wangzan101.mika.ui.components.ControlsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SettingsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class SettingsScreenKt$SettingsContent$19$3$5$1 implements Function3<RowScope, Composer, Integer, Unit> {
    final /* synthetic */ Function1<Boolean, Unit> $change;
    final /* synthetic */ String $label;
    final /* synthetic */ boolean $personalStart;

    /* JADX WARN: Multi-variable type inference failed */
    SettingsScreenKt$SettingsContent$19$3$5$1(boolean z, Function1<? super Boolean, Unit> function1, String str) {
        this.$personalStart = z;
        this.$change = function1;
        this.$label = str;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
        invoke(rowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        return Unit.INSTANCE;
    }

    public final void invoke(RowScope ListRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1828816185, i, -1, "com.wangzan101.mika.settings.ui.SettingsContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:562)");
        }
        boolean z = this.$personalStart;
        Function1<Boolean, Unit> function1 = this.$change;
        Modifier.Companion companion = Modifier.INSTANCE;
        composer.startReplaceGroup(5004770);
        boolean zChanged = composer.changed(this.$label);
        final String str = this.$label;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.SettingsScreenKt$SettingsContent$19$3$5$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SettingsScreenKt$SettingsContent$19$3$5$1.invoke$lambda$1$lambda$0(str, (SemanticsPropertyReceiver) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ControlsKt.MikaSwitch(z, function1, SemanticsModifierKt.semantics$default(companion, false, (Function1) objRememberedValue, 1, null), false, composer, 0, 8);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
