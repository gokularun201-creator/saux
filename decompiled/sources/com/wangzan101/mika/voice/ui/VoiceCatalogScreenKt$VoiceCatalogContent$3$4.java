package com.wangzan101.mika.voice.ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.voice.model.VoiceModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: VoiceCatalogScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class VoiceCatalogScreenKt$VoiceCatalogContent$3$4 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<VoiceModel> $deleting$delegate;

    VoiceCatalogScreenKt$VoiceCatalogContent$3$4(MutableState<VoiceModel> mutableState) {
        this.$deleting$delegate = mutableState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
        VoiceCatalogScreenKt.VoiceCatalogContent$lambda$12(mutableState, null);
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
            ComposerKt.traceEventStart(413425573, i, -1, "com.wangzan101.mika.voice.ui.VoiceCatalogContent.<anonymous>.<anonymous> (VoiceCatalogScreen.kt:181)");
        }
        composer.startReplaceGroup(5004770);
        final MutableState<VoiceModel> mutableState = this.$deleting$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$VoiceCatalogContent$3$4$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return VoiceCatalogScreenKt$VoiceCatalogContent$3$4.invoke$lambda$1$lambda$0(mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$VoiceCatalogScreenKt.INSTANCE.getLambda$2035601378$app_release(), composer, 805306374, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
