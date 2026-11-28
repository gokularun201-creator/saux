package com.wangzan101.mika.settings.ui.models;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ModelsProviderDetail.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ModelsProviderDetailKt$ProviderDetailContent$2$4 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<String> $confirmRetest$delegate;

    ModelsProviderDetailKt$ProviderDetailContent$2$4(MutableState<String> mutableState) {
        this.$confirmRetest$delegate = mutableState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
        ModelsProviderDetailKt.ProviderDetailContent$lambda$14(mutableState, null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(890840189, i, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous>.<anonymous> (ModelsProviderDetail.kt:268)");
        }
        composer.startReplaceGroup(5004770);
        boolean zChanged = composer.changed(this.$confirmRetest$delegate);
        final MutableState<String> mutableState = this.$confirmRetest$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$2$4$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ModelsProviderDetailKt$ProviderDetailContent$2$4.invoke$lambda$1$lambda$0(mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$ModelsProviderDetailKt.INSTANCE.getLambda$879845562$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
