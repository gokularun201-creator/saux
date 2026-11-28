package com.wangzan101.mika.settings.ui.models;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.ImageChoice;
import com.wangzan101.mika.settings.ImageModelSettings;
import com.wangzan101.mika.settings.ImageProtocol;
import com.wangzan101.mika.ui.components.RowsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: ImageModelScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ImageModelScreenKt$ImageModelScreen$1$3$2 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ ImageChoice $choice;
    final /* synthetic */ ImageModelSettings $settings;
    final /* synthetic */ MutableState<String> $test$delegate;

    ImageModelScreenKt$ImageModelScreen$1$3$2(ImageChoice imageChoice, ImageModelSettings imageModelSettings, MutableState<String> mutableState) {
        this.$choice = imageChoice;
        this.$settings = imageModelSettings;
        this.$test$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(ImageModelSettings imageModelSettings, ImageChoice imageChoice, MutableState mutableState) {
        imageModelSettings.setChoice(ImageChoice.copy$default(imageChoice, null, null, ImageProtocol.OpenAiImages, 3, null));
        ImageModelScreenKt.ImageModelScreen$lambda$8(mutableState, null);
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-922252839, i, -1, "com.wangzan101.mika.settings.ui.models.ImageModelScreen.<anonymous>.<anonymous>.<anonymous> (ImageModelScreen.kt:97)");
        }
        String strTr = UiTextKt.tr(R.string.image_protocol_openai, new Object[0]);
        boolean z = this.$choice.getProtocol() == ImageProtocol.OpenAiImages;
        composer.startReplaceGroup(-1746271574);
        boolean zChangedInstance = composer.changedInstance(this.$settings) | composer.changed(this.$choice);
        final ImageModelSettings imageModelSettings = this.$settings;
        final ImageChoice imageChoice = this.$choice;
        final MutableState<String> mutableState = this.$test$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ImageModelScreenKt$ImageModelScreen$1$3$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ImageModelScreenKt$ImageModelScreen$1$3$2.invoke$lambda$1$lambda$0(imageModelSettings, imageChoice, mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        RowsKt.RadioRow(strTr, z, (Function0) objRememberedValue, null, true, false, null, null, null, null, null, composer, CpioConstants.C_ISBLK, 0, 2024);
        String strTr2 = UiTextKt.tr(R.string.image_protocol_gemini, new Object[0]);
        boolean z2 = this.$choice.getProtocol() == ImageProtocol.GeminiImage;
        composer.startReplaceGroup(-1746271574);
        boolean zChangedInstance2 = composer.changedInstance(this.$settings) | composer.changed(this.$choice);
        final ImageModelSettings imageModelSettings2 = this.$settings;
        final ImageChoice imageChoice2 = this.$choice;
        final MutableState<String> mutableState2 = this.$test$delegate;
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ImageModelScreenKt$ImageModelScreen$1$3$2$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ImageModelScreenKt$ImageModelScreen$1$3$2.invoke$lambda$3$lambda$2(imageModelSettings2, imageChoice2, mutableState2);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        RowsKt.RadioRow(strTr2, z2, (Function0) objRememberedValue2, null, false, false, null, null, null, null, null, composer, 0, 0, 2040);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(ImageModelSettings imageModelSettings, ImageChoice imageChoice, MutableState mutableState) {
        imageModelSettings.setChoice(ImageChoice.copy$default(imageChoice, null, null, ImageProtocol.GeminiImage, 3, null));
        ImageModelScreenKt.ImageModelScreen$lambda$8(mutableState, null);
        return Unit.INSTANCE;
    }
}
