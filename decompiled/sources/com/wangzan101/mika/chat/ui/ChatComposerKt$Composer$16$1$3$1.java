package com.wangzan101.mika.chat.ui;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaSize;
import com.wangzan101.mika.ui.theme.MikaType;
import com.wangzan101.mika.voice.HoldToTalk;
import com.wangzan101.mika.voice.ui.VoiceHold;
import com.wangzan101.mika.voice.ui.VoiceHoldKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ChatComposer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ChatComposerKt$Composer$16$1$3$1 implements Function3<RowScope, Composer, Integer, Unit> {
    final /* synthetic */ boolean $attachBlocked;
    final /* synthetic */ List<PendingAttachment> $attachments;
    final /* synthetic */ boolean $busy;
    final /* synthetic */ MikaColors $c;
    final /* synthetic */ Context $context;
    final /* synthetic */ FocusRequester $field;
    final /* synthetic */ MutableState<Boolean> $fieldFocused$delegate;
    final /* synthetic */ MutableState<TextFieldValue> $fieldValue$delegate;
    final /* synthetic */ boolean $hasHistory;
    final /* synthetic */ boolean $importing;
    final /* synthetic */ SoftwareKeyboardController $keyboard;
    final /* synthetic */ ComposerMode $mode;
    final /* synthetic */ Function0<Unit> $onPlus;
    final /* synthetic */ Function0<Unit> $onSend;
    final /* synthetic */ Function0<Unit> $onStop;
    final /* synthetic */ Function1<String, Unit> $onText;
    final /* synthetic */ boolean $sendFromIme;
    final /* synthetic */ boolean $showAttach;
    final /* synthetic */ TextFieldValue $shownValue;
    final /* synthetic */ String $text;
    final /* synthetic */ HoldToTalk.State $vState;
    final /* synthetic */ VoiceHold $vh;
    final /* synthetic */ boolean $voiceGesture;

    /* JADX WARN: Multi-variable type inference failed */
    ChatComposerKt$Composer$16$1$3$1(String str, List<PendingAttachment> list, boolean z, HoldToTalk.State state, VoiceHold voiceHold, ComposerMode composerMode, boolean z2, MikaColors mikaColors, FocusRequester focusRequester, boolean z3, Function0<Unit> function0, TextFieldValue textFieldValue, Function1<? super String, Unit> function1, boolean z4, SoftwareKeyboardController softwareKeyboardController, MutableState<Boolean> mutableState, MutableState<TextFieldValue> mutableState2, boolean z5, boolean z6, Context context, Function0<Unit> function2, boolean z7, Function0<Unit> function3) {
        this.$text = str;
        this.$attachments = list;
        this.$importing = z;
        this.$vState = state;
        this.$vh = voiceHold;
        this.$mode = composerMode;
        this.$hasHistory = z2;
        this.$c = mikaColors;
        this.$field = focusRequester;
        this.$sendFromIme = z3;
        this.$onSend = function0;
        this.$shownValue = textFieldValue;
        this.$onText = function1;
        this.$voiceGesture = z4;
        this.$keyboard = softwareKeyboardController;
        this.$fieldFocused$delegate = mutableState;
        this.$fieldValue$delegate = mutableState2;
        this.$showAttach = z5;
        this.$attachBlocked = z6;
        this.$context = context;
        this.$onPlus = function2;
        this.$busy = z7;
        this.$onStop = function3;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
        invoke(rowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$20$lambda$8$lambda$5$lambda$4(String str, Function1 function1, MutableState mutableState, TextFieldValue v) {
        Intrinsics.checkNotNullParameter(v, "v");
        mutableState.setValue(v);
        if (!Intrinsics.areEqual(v.getText(), str)) {
            function1.invoke(v.getText());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$20$lambda$8$lambda$1$lambda$0(MutableState mutableState, FocusState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ChatComposerKt.Composer$lambda$26(mutableState, it.isFocused());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$20$lambda$8$lambda$3$lambda$2(String str, List list, boolean z, Function0 function0, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        if (AttachTray.INSTANCE.canSend(str, list, z)) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$20$lambda$8$lambda$7$lambda$6(FocusRequester focusRequester, SoftwareKeyboardController softwareKeyboardController) {
        focusRequester.requestFocus();
        if (softwareKeyboardController != null) {
            softwareKeyboardController.show();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$20$lambda$19$lambda$10$lambda$9(boolean z, Context context, String str, Function0 function0) {
        if (z) {
            Toast.makeText(context, str, 0).show();
        } else if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$20$lambda$19$lambda$13$lambda$12(VoiceHold voiceHold, String str) {
        if (voiceHold.getEngineUsable$app_release()) {
            voiceHold.setToast(str);
        } else {
            voiceHold.explainUnavailable();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$20$lambda$19$lambda$17$lambda$16(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v6 */
    public final void invoke(RowScope GlassBar, Composer composer, int i) {
        int i2;
        final Function0<Unit> function0;
        final boolean z;
        final String str;
        KeyboardActions keyboardActions;
        BoxScopeInstance boxScopeInstance;
        ?? r15;
        String str2;
        String str3;
        int i3;
        String str4;
        int i4;
        int i5;
        byte b;
        Intrinsics.checkNotNullParameter(GlassBar, "$this$GlassBar");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(GlassBar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-442610790, i2, -1, "com.wangzan101.mika.chat.ui.Composer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatComposer.kt:222)");
        }
        boolean zCanSend = AttachTray.INSTANCE.canSend(this.$text, this.$attachments, this.$importing);
        Modifier modifierWeight$default = RowScope.weight$default(GlassBar, Modifier.INSTANCE, 1.0f, false, 2, null);
        HoldToTalk.State state = this.$vState;
        String str5 = this.$text;
        final VoiceHold voiceHold = this.$vh;
        ComposerMode composerMode = this.$mode;
        boolean z2 = this.$hasHistory;
        MikaColors mikaColors = this.$c;
        final FocusRequester focusRequester = this.$field;
        boolean z3 = this.$sendFromIme;
        final List<PendingAttachment> list = this.$attachments;
        boolean z4 = this.$importing;
        Function0<Unit> function1 = this.$onSend;
        TextFieldValue textFieldValue = this.$shownValue;
        final Function1<String, Unit> function2 = this.$onText;
        boolean z5 = this.$voiceGesture;
        final SoftwareKeyboardController softwareKeyboardController = this.$keyboard;
        final MutableState<Boolean> mutableState = this.$fieldFocused$delegate;
        final MutableState<TextFieldValue> mutableState2 = this.$fieldValue$delegate;
        boolean z6 = this.$showAttach;
        final boolean z7 = this.$attachBlocked;
        final Context context = this.$context;
        final Function0<Unit> function3 = this.$onPlus;
        boolean z8 = this.$busy;
        Function0<Unit> function4 = this.$onStop;
        ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierWeight$default);
        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
        if (!(composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer.startReusableNode();
        if (composer.getInserting()) {
            composer.createNode(constructor);
        } else {
            composer.useNode();
        }
        Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer);
        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
        }
        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
        Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(14), Dp.m6302constructorimpl(4), Dp.m6302constructorimpl(8), 0.0f, 8, null);
        ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM687paddingqDBjuR0$default);
        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
        if (!(composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer.startReusableNode();
        if (composer.getInserting()) {
            composer.createNode(constructor2);
        } else {
            composer.useNode();
        }
        Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer);
        Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
        }
        Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
        boolean z9 = state instanceof HoldToTalk.State.Converting;
        composer.startReplaceGroup(932640322);
        if (str5.length() == 0 && !z9) {
            if (voiceHold != null) {
                composer.startReplaceGroup(932642676);
                VoiceHoldKt.VoicePlaceholder(composerMode, null, composer, 0, 2);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1152790237);
                TextKt.m2375Text4IGK_g(ChatCopy.INSTANCE.placeholder(composerMode, z2), (Modifier) null, mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer, 0, 1575936, 57338);
                composer.endReplaceGroup();
            }
        }
        composer.endReplaceGroup();
        Modifier modifierAlpha = AlphaKt.alpha(FocusRequesterModifierKt.focusRequester(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "composer-field"), focusRequester), z9 != 0 ? 0.0f : 1.0f);
        composer.startReplaceGroup(5004770);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatComposerKt$Composer$16$1$3$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChatComposerKt$Composer$16$1$3$1.invoke$lambda$20$lambda$8$lambda$1$lambda$0(mutableState, (FocusState) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierAlpha, (Function1) objRememberedValue);
        TextStyle body = MikaType.INSTANCE.getBody();
        TextStyle textStyleM5813copyp1EtxEg = body.m5813copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m5737getColor0d7_KjU() : mikaColors.getInk(), (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : TextDirection.INSTANCE.m6205getContents_7Xco(), (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null);
        SolidColor solidColor = new SolidColor(mikaColors.getAccent(), null);
        KeyboardOptions keyboardOptions = z3 ? new KeyboardOptions(0, (Boolean) null, 0, ImeAction.INSTANCE.m5972getSendeUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 119, (DefaultConstructorMarker) null) : KeyboardOptions.INSTANCE.getDefault();
        composer.startReplaceGroup(932674852);
        if (z3) {
            composer.startReplaceGroup(-1224400529);
            str = str5;
            z = z4;
            boolean zChanged = composer.changed(str) | composer.changedInstance(list) | composer.changed(z);
            function0 = function1;
            boolean zChanged2 = zChanged | composer.changed(function0);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatComposerKt$Composer$16$1$3$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatComposerKt$Composer$16$1$3$1.invoke$lambda$20$lambda$8$lambda$3$lambda$2(str, list, z, function0, (KeyboardActionScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            keyboardActions = new KeyboardActions(null, null, null, null, null, (Function1) objRememberedValue2, 31, null);
        } else {
            function0 = r38;
            z = r33;
            str = str5;
            keyboardActions = KeyboardActions.INSTANCE.getDefault();
        }
        KeyboardActions keyboardActions2 = keyboardActions;
        composer.endReplaceGroup();
        composer.startReplaceGroup(-1746271574);
        boolean zChanged3 = composer.changed(str) | composer.changed(function2);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatComposerKt$Composer$16$1$3$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChatComposerKt$Composer$16$1$3$1.invoke$lambda$20$lambda$8$lambda$5$lambda$4(str, function2, mutableState2, (TextFieldValue) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        composer.endReplaceGroup();
        final Function0<Unit> function5 = function0;
        boolean z10 = z;
        BasicTextFieldKt.BasicTextField(textFieldValue, (Function1<? super TextFieldValue, Unit>) objRememberedValue3, modifierOnFocusChanged, false, false, textStyleM5813copyp1EtxEg, keyboardOptions, keyboardActions2, false, 5, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) solidColor, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, composer, LZMA2Options.DICT_SIZE_MAX, 0, 48408);
        composer.startReplaceGroup(932684356);
        if (z9) {
            boxScopeInstance = boxScopeInstance2;
            r15 = 0;
            VoiceHoldKt.VoiceConverting(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterStart()), composer, 0, 0);
        } else {
            boxScopeInstance = boxScopeInstance2;
            r15 = 0;
        }
        composer.endReplaceGroup();
        composer.startReplaceGroup(932687503);
        if (z5 && voiceHold != null) {
            Modifier modifierMatchParentSize = boxScopeInstance.matchParentSize(Modifier.INSTANCE);
            composer.startReplaceGroup(-1633490746);
            boolean zChanged4 = composer.changed(softwareKeyboardController);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatComposerKt$Composer$16$1$3$1$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatComposerKt$Composer$16$1$3$1.invoke$lambda$20$lambda$8$lambda$7$lambda$6(focusRequester, softwareKeyboardController);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            composer.endReplaceGroup();
            BoxKt.Box(VoiceHoldKt.holdToTalk(modifierMatchParentSize, voiceHold, (Function0) objRememberedValue4, composer, r15), composer, r15);
        }
        composer.endReplaceGroup();
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
        ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, r15);
        CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
        if (!(composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer.startReusableNode();
        if (composer.getInserting()) {
            composer.createNode(constructor3);
        } else {
            composer.useNode();
        }
        Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer);
        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
        }
        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
        composer.startReplaceGroup(601946065);
        if (z6) {
            String add = AttachCopy.INSTANCE.getADD();
            final String strStringResource = StringResources_androidKt.stringResource(R.string.attach_blocked_running, composer, r15);
            Modifier modifierClip = ClipKt.clip(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM()), RoundedCornerShapeKt.getCircleShape());
            boolean z11 = !z10;
            composer.startReplaceGroup(-1224400529);
            boolean zChanged5 = composer.changed(z7) | composer.changedInstance(context) | composer.changed(strStringResource) | composer.changed(function3);
            Object objRememberedValue5 = composer.rememberedValue();
            if (zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatComposerKt$Composer$16$1$3$1$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatComposerKt$Composer$16$1$3$1.invoke$lambda$20$lambda$19$lambda$10$lambda$9(z7, context, strStringResource, function3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue5);
            }
            composer.endReplaceGroup();
            Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(modifierClip, z11, add, null, (Function0) objRememberedValue5, 4, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, r15);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, r15);
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifierM271clickableXHw0xAI$default);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor4);
            } else {
                composer.useNode();
            }
            Composer composerM3335constructorimpl4 = Updater.m3335constructorimpl(composer);
            Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            str2 = "C73@3429L9:Box.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer, -2146769399, str2);
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            i3 = 733328855;
            str3 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo";
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getPlus(), add, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(20)), mikaColors.getInk(), composer, 390, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
        } else {
            str2 = r8;
            str3 = r11;
            i3 = 733328855;
        }
        composer.endReplaceGroup();
        SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, r15);
        composer.startReplaceGroup(601979865);
        if (voiceHold != null) {
            final String strStringResource2 = StringResources_androidKt.stringResource(R.string.voice_hold_to_talk, composer, r15);
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM()), "composer-mic");
            composer.startReplaceGroup(-1633490746);
            boolean zChanged6 = composer.changed(voiceHold) | composer.changed(strStringResource2);
            Object objRememberedValue6 = composer.rememberedValue();
            if (zChanged6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatComposerKt$Composer$16$1$3$1$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatComposerKt$Composer$16$1$3$1.invoke$lambda$20$lambda$19$lambda$13$lambda$12(voiceHold, strStringResource2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue6);
            }
            composer.endReplaceGroup();
            Modifier modifierHoldToTalk = VoiceHoldKt.holdToTalk(modifierTestTag, voiceHold, (Function0) objRememberedValue6, composer, 6);
            Alignment center2 = Alignment.INSTANCE.getCenter();
            str4 = str3;
            ComposerKt.sourceInformationMarkerStart(composer, i3, str4);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center2, r15);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer, r15);
            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer, modifierHoldToTalk);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor5);
            } else {
                composer.useNode();
            }
            Composer composerM3335constructorimpl5 = Updater.m3335constructorimpl(composer);
            Updater.m3342setimpl(composerM3335constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                composerM3335constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composerM3335constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
            }
            Updater.m3342setimpl(composerM3335constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            i4 = -2146769399;
            ComposerKt.sourceInformationMarkerStart(composer, -2146769399, str2);
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getMic(), strStringResource2, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9239getIconD9Ej5fM()), mikaColors.getInk(), composer, 390, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
        } else {
            str4 = str3;
            i4 = -2146769399;
        }
        composer.endReplaceGroup();
        composer.startReplaceGroup(602000796);
        if (r29 == 0 || zCanSend) {
            i5 = -1323940314;
            b = TarConstants.LF_LINK;
        } else {
            Modifier modifierM271clickableXHw0xAI$default2 = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM()), RoundedCornerShapeKt.getCircleShape()), false, StringResources_androidKt.stringResource(R.string.chat_stop, composer, r15), null, function4, 5, null);
            Alignment center3 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, i3, str4);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(center3, r15);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer, r15);
            CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer, modifierM271clickableXHw0xAI$default2);
            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor6);
            } else {
                composer.useNode();
            }
            Composer composerM3335constructorimpl6 = Updater.m3335constructorimpl(composer);
            Updater.m3342setimpl(composerM3335constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                composerM3335constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                composerM3335constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
            }
            Updater.m3342setimpl(composerM3335constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, i4, str2);
            BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
            b = -692256719;
            i5 = -1323940314;
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getStop(), StringResources_androidKt.stringResource(R.string.chat_stop, composer, r15), SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(26)), mikaColors.getInk(), composer, 390, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
        }
        composer.endReplaceGroup();
        composer.startReplaceGroup(602019143);
        if (!z8 || zCanSend) {
            Modifier modifierM238backgroundbw27NRU$default = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM()), RoundedCornerShapeKt.getCircleShape()), zCanSend ? mikaColors.getInk() : mikaColors.getNeutralSoft(), null, 2, null);
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.chat_send, composer, r15);
            composer.startReplaceGroup(5004770);
            boolean zChanged7 = composer.changed(function5);
            Object objRememberedValue7 = composer.rememberedValue();
            if (zChanged7 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatComposerKt$Composer$16$1$3$1$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatComposerKt$Composer$16$1$3$1.invoke$lambda$20$lambda$19$lambda$17$lambda$16(function5);
                    }
                };
                composer.updateRememberedValue(objRememberedValue7);
            }
            composer.endReplaceGroup();
            String str6 = str2;
            boolean z12 = r15;
            Modifier modifierM271clickableXHw0xAI$default3 = ClickableKt.m271clickableXHw0xAI$default(modifierM238backgroundbw27NRU$default, zCanSend, strStringResource3, null, (Function0) objRememberedValue7, 4, null);
            Alignment center4 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, i3, str4);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(center4, z12);
            ComposerKt.sourceInformationMarkerStart(composer, i5, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer, z12 ? 1 : 0);
            CompositionLocalMap currentCompositionLocalMap7 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer, modifierM271clickableXHw0xAI$default3);
            Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor7);
            } else {
                composer.useNode();
            }
            Composer composerM3335constructorimpl7 = Updater.m3335constructorimpl(composer);
            Updater.m3342setimpl(composerM3335constructorimpl7, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl7.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                composerM3335constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                composerM3335constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash7);
            }
            Updater.m3342setimpl(composerM3335constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -2146769399, str6);
            BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getUp(), StringResources_androidKt.stringResource(R.string.chat_send, composer, z12 ? 1 : 0), SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(20)), zCanSend ? mikaColors.getBg() : mikaColors.getInk3(), composer, 390, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
        }
        composer.endReplaceGroup();
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
