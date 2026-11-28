package com.wangzan101.mika.browser.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.ui.components.ControlsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrowserPowerSheets.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class BrowserPowerSheetsKt$ClearDataSheet$1$1$2 implements Function3<RowScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $siteData$delegate;

    BrowserPowerSheetsKt$ClearDataSheet$1$1$2(MutableState<Boolean> mutableState) {
        this.$siteData$delegate = mutableState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, boolean z) {
        BrowserPowerSheetsKt.ClearDataSheet$lambda$19(mutableState, z);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
        invoke(rowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(RowScope ListRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1721264038, i, -1, "com.wangzan101.mika.browser.ui.ClearDataSheet.<anonymous>.<anonymous>.<anonymous> (BrowserPowerSheets.kt:244)");
        }
        boolean zClearDataSheet$lambda$18 = BrowserPowerSheetsKt.ClearDataSheet$lambda$18(this.$siteData$delegate);
        composer.startReplaceGroup(5004770);
        boolean zChanged = composer.changed(this.$siteData$delegate);
        final MutableState<Boolean> mutableState = this.$siteData$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserPowerSheetsKt$ClearDataSheet$1$1$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BrowserPowerSheetsKt$ClearDataSheet$1$1$2.invoke$lambda$1$lambda$0(mutableState, ((Boolean) obj).booleanValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ControlsKt.MikaSwitch(zClearDataSheet$lambda$18, (Function1) objRememberedValue, null, false, composer, 0, 12);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
