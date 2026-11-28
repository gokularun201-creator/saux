package com.wangzan101.mika.calls.ui;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextDirection;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallNumberRuleEditor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$6 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ CallNumberDraft $draft;
    final /* synthetic */ boolean $personal;
    final /* synthetic */ MutableState<Boolean> $saveFailed$delegate;
    final /* synthetic */ MutableState<String> $text$delegate;

    CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$6(boolean z, CallNumberDraft callNumberDraft, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3) {
        this.$personal = z;
        this.$draft = callNumberDraft;
        this.$text$delegate = mutableState;
        this.$busy$delegate = mutableState2;
        this.$saveFailed$delegate = mutableState3;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
        invoke(lazyItemScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$30(mutableState2, false);
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(790823163, i, -1, "com.wangzan101.mika.calls.ui.CallNumberRuleEditor.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallNumberRuleEditor.kt:159)");
        }
        String strCallNumberRuleEditor$lambda$2 = CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$2(this.$text$delegate);
        Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), this.$personal ? "call-bypass-numbers" : "call-allowlist");
        TextStyle bodyLarge = MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyLarge();
        TextStyle textStyleM5813copyp1EtxEg = bodyLarge.m5813copyp1EtxEg((16777183 & 1) != 0 ? bodyLarge.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? bodyLarge.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? bodyLarge.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? bodyLarge.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? bodyLarge.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? bodyLarge.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? bodyLarge.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? bodyLarge.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? bodyLarge.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? bodyLarge.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? bodyLarge.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? bodyLarge.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? bodyLarge.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? bodyLarge.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? bodyLarge.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? bodyLarge.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? bodyLarge.paragraphStyle.getTextDirection() : TextDirection.INSTANCE.m6208getLtrs_7Xco(), (16777183 & 131072) != 0 ? bodyLarge.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? bodyLarge.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? bodyLarge.platformStyle : null, (16777183 & 1048576) != 0 ? bodyLarge.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? bodyLarge.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? bodyLarge.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? bodyLarge.paragraphStyle.getTextMotion() : null);
        boolean z = !this.$draft.getValid();
        boolean zCallNumberRuleEditor$lambda$26 = true ^ CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$26(this.$busy$delegate);
        composer.startReplaceGroup(-1633490746);
        boolean zChanged = composer.changed(this.$text$delegate);
        final MutableState<String> mutableState = this.$text$delegate;
        final MutableState<Boolean> mutableState2 = this.$saveFailed$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$6$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$6.invoke$lambda$1$lambda$0(mutableState, mutableState2, (String) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        TextFieldsKt.MikaTextField(strCallNumberRuleEditor$lambda$2, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag, zCallNumberRuleEditor$lambda$26, false, textStyleM5813copyp1EtxEg, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$CallNumberRuleEditorKt.INSTANCE.m6979getLambda$619910351$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$CallNumberRuleEditorKt.INSTANCE.getLambda$366757508$app_release(), z, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 8, 3, composer, 1572864, 905970048, 249744);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
