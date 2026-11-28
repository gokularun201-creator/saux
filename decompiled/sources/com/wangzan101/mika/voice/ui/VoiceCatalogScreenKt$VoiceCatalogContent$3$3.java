package com.wangzan101.mika.voice.ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import com.wangzan101.mika.voice.model.VoiceCapability;
import com.wangzan101.mika.voice.model.VoiceModel;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: VoiceCatalogScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class VoiceCatalogScreenKt$VoiceCatalogContent$3$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<VoiceModel> $deleting$delegate;
    final /* synthetic */ VoiceModel $model;
    final /* synthetic */ VoiceCatalogViewModel $viewModel;

    VoiceCatalogScreenKt$VoiceCatalogContent$3$3(VoiceCatalogViewModel voiceCatalogViewModel, VoiceModel voiceModel, MutableState<VoiceModel> mutableState) {
        this.$viewModel = voiceCatalogViewModel;
        this.$model = voiceModel;
        this.$deleting$delegate = mutableState;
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
            ComposerKt.traceEventStart(-593497116, i, -1, "com.wangzan101.mika.voice.ui.VoiceCatalogContent.<anonymous>.<anonymous> (VoiceCatalogScreen.kt:183)");
        }
        composer.startReplaceGroup(-1746271574);
        boolean zChangedInstance = composer.changedInstance(this.$viewModel) | composer.changedInstance(this.$model);
        final VoiceCatalogViewModel voiceCatalogViewModel = this.$viewModel;
        final VoiceModel voiceModel = this.$model;
        final MutableState<VoiceModel> mutableState = this.$deleting$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$VoiceCatalogContent$3$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return VoiceCatalogScreenKt$VoiceCatalogContent$3$3.invoke$lambda$1$lambda$0(voiceCatalogViewModel, voiceModel, mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "voice-catalog-delete-confirm"), false, null, null, null, null, null, null, ComposableSingletons$VoiceCatalogScreenKt.INSTANCE.getLambda$1028678689$app_release(), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(VoiceCatalogViewModel voiceCatalogViewModel, VoiceModel voiceModel, MutableState mutableState) {
        voiceCatalogViewModel.deleteModel(new VoiceModelRef(voiceModel.getServiceId(), voiceModel.getId(), VoiceCapability.STT));
        VoiceCatalogScreenKt.VoiceCatalogContent$lambda$12(mutableState, null);
        return Unit.INSTANCE;
    }
}
