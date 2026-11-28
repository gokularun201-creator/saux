package com.wangzan101.mika.calls.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.theme.MikaIcons;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallSettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class CallSettingsScreenKt$CallSettingsWorkspace$16$1$3 implements Function3<RowScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $settingsOpen$delegate;

    CallSettingsScreenKt$CallSettingsWorkspace$16$1$3(MutableState<Boolean> mutableState) {
        this.$settingsOpen$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
        invoke(rowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
        CallSettingsScreenKt.CallSettingsWorkspace$lambda$82(mutableState, true);
        return Unit.INSTANCE;
    }

    public final void invoke(RowScope TopBar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TopBar, "$this$TopBar");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1963641181, i, -1, "com.wangzan101.mika.calls.ui.CallSettingsWorkspace.<anonymous>.<anonymous>.<anonymous> (CallSettingsScreen.kt:241)");
        }
        ImageVector gear = MikaIcons.INSTANCE.getGear();
        String strStringResource = StringResources_androidKt.stringResource(R.string.calls_settings_title, composer, 0);
        composer.startReplaceGroup(5004770);
        boolean zChanged = composer.changed(this.$settingsOpen$delegate);
        final MutableState<Boolean> mutableState = this.$settingsOpen$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallSettingsWorkspace$16$1$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CallSettingsScreenKt$CallSettingsWorkspace$16$1$3.invoke$lambda$1$lambda$0(mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ControlsKt.BarIconButton(gear, strStringResource, (Function0) objRememberedValue, false, false, false, composer, 6, 56);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
