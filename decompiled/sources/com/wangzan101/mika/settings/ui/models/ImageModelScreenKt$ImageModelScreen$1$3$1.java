package com.wangzan101.mika.settings.ui.models;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.ImageChoice;
import com.wangzan101.mika.settings.ImageModelSettings;
import com.wangzan101.mika.ui.components.RowsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageModelScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ImageModelScreenKt$ImageModelScreen$1$3$1 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ ImageChoice $choice;
    final /* synthetic */ MutableState<String> $model$delegate;
    final /* synthetic */ ImageModelSettings $settings;
    final /* synthetic */ MutableState<String> $test$delegate;

    ImageModelScreenKt$ImageModelScreen$1$3$1(ImageModelSettings imageModelSettings, ImageChoice imageChoice, MutableState<String> mutableState, MutableState<String> mutableState2) {
        this.$settings = imageModelSettings;
        this.$choice = imageChoice;
        this.$model$delegate = mutableState;
        this.$test$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1255124578, i, -1, "com.wangzan101.mika.settings.ui.models.ImageModelScreen.<anonymous>.<anonymous>.<anonymous> (ImageModelScreen.kt:85)");
        }
        String strTr = UiTextKt.tr(R.string.image_model_name, new Object[0]);
        String strImageModelScreen$lambda$4 = ImageModelScreenKt.ImageModelScreen$lambda$4(this.$model$delegate);
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance = composer.changedInstance(this.$settings) | composer.changed(this.$choice);
        final ImageModelSettings imageModelSettings = this.$settings;
        final ImageChoice imageChoice = this.$choice;
        final MutableState<String> mutableState = this.$model$delegate;
        final MutableState<String> mutableState2 = this.$test$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ImageModelScreenKt$ImageModelScreen$1$3$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ImageModelScreenKt$ImageModelScreen$1$3$1.invoke$lambda$1$lambda$0(imageModelSettings, imageChoice, mutableState, mutableState2, (String) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        RowsKt.m9160InputRowzpcZPOU(strTr, strImageModelScreen$lambda$4, (Function1) objRememberedValue, "gpt-image-1 / gemini-3-pro-image-preview", true, 0, false, 0.0f, null, null, null, null, null, composer, 27648, 0, 8160);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(ImageModelSettings imageModelSettings, ImageChoice imageChoice, MutableState mutableState, MutableState mutableState2, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        imageModelSettings.setChoice(ImageChoice.copy$default(imageChoice, null, it, null, 5, null));
        ImageModelScreenKt.ImageModelScreen$lambda$8(mutableState2, null);
        return Unit.INSTANCE;
    }
}
