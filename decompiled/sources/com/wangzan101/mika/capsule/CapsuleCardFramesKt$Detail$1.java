package com.wangzan101.mika.capsule;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.chat.ui.ScreenCopy;
import com.wangzan101.mika.task.ConfirmationCopy;
import com.wangzan101.mika.ui.theme.MikaColors;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CapsuleCardFrames.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class CapsuleCardFramesKt$Detail$1 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ CardActions $actions;
    final /* synthetic */ MikaColors $c;
    final /* synthetic */ CardView.Detail $card;
    final /* synthetic */ Modifier $handle;
    final /* synthetic */ Function2<Composer, Integer, Unit> $input;
    final /* synthetic */ Function0<Unit> $onQueued;
    final /* synthetic */ Bitmap $preview;
    final /* synthetic */ int $queuedCount;
    final /* synthetic */ CardRun $r;
    final /* synthetic */ String $sub;

    /* JADX WARN: Multi-variable type inference failed */
    CapsuleCardFramesKt$Detail$1(CardRun cardRun, String str, CardActions cardActions, Modifier modifier, Bitmap bitmap, int i, Function0<Unit> function0, Function2<? super Composer, ? super Integer, Unit> function2, CardView.Detail detail, MikaColors mikaColors) {
        this.$r = cardRun;
        this.$sub = str;
        this.$actions = cardActions;
        this.$handle = modifier;
        this.$preview = bitmap;
        this.$queuedCount = i;
        this.$onQueued = function0;
        this.$input = function2;
        this.$card = detail;
        this.$c = mikaColors;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$3$lambda$2(CardActions cardActions) {
        cardActions.zoom(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9$lambda$8(CardActions cardActions, CardRun cardRun) {
        cardActions.openMika(cardRun.getRun().getConversationId());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    public final void invoke(ColumnScope CardFrame, Composer composer, int i) {
        int i2;
        CardRun cardRun;
        CardActions cardActions;
        CardContent cardContent;
        Composer composer2;
        int i3;
        Intrinsics.checkNotNullParameter(CardFrame, "$this$CardFrame");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(CardFrame) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2059274628, i2, -1, "com.wangzan101.mika.capsule.Detail.<anonymous> (CapsuleCardFrames.kt:162)");
        }
        String strPlain = ScreenCopy.INSTANCE.plain(this.$r.getRun().getGoal());
        if (StringsKt.isBlank(strPlain)) {
            strPlain = "Saux";
        }
        CapsuleCardFramesKt.Header(strPlain, this.$sub, this.$actions, this.$handle, composer, 0);
        Bitmap bitmap = this.$preview;
        if (bitmap != null) {
            if (!CapsuleCards.INSTANCE.showsScreen(this.$card.getContent())) {
                bitmap = null;
            }
        } else {
            bitmap = null;
        }
        ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localConfiguration);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Configuration configuration = (Configuration) objConsume;
        float fM6302constructorimpl = Dp.m6302constructorimpl(CapsuleCardContentKt.getScreenWidth() / (bitmap != null ? CapsuleCardPartsKt.ratio(bitmap) : CapsuleCardPartsKt.ratio(configuration.screenWidthDp, configuration.screenHeightDp)));
        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(CardFrame.weight(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(10), 0.0f, 0.0f, 13, null), 1.0f, false), 0.0f, 1, null);
        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(12));
        final CardActions cardActions2 = this.$actions;
        CardView.Detail detail = this.$card;
        CardRun cardRun2 = this.$r;
        MikaColors mikaColors = this.$c;
        ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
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
        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
        }
        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
        composer.startReplaceGroup(1886396309);
        if (bitmap != null) {
            composer.startReplaceGroup(5004770);
            boolean zChangedInstance = composer.changedInstance(cardActions2);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleCardFramesKt$Detail$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CapsuleCardFramesKt$Detail$1.invoke$lambda$7$lambda$3$lambda$2(cardActions2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            CapsuleCardPartsKt.MiniScreen(bitmap, (Function0) objRememberedValue, composer, 0);
        }
        composer.endReplaceGroup();
        Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
        ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default);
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
        Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
        }
        Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
        CardContent content = detail.getContent();
        boolean z = content instanceof CardContent.Working;
        if (z) {
            composer.startReplaceGroup(664833856);
            CapsuleCardPartsKt.m7136StepsuFdPcIQ(((CardContent.Working) content).getSteps(), fM6302constructorimpl, null, composer, 0, 4);
            composer.endReplaceGroup();
            composer2 = composer;
            i3 = 0;
        } else {
            composer.startReplaceGroup(-864902777);
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(columnScopeInstance.weight(TestTagKt.testTag(Modifier.INSTANCE, "capsule-scroll"), 1.0f, false), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierVerticalScroll$default);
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
            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            if (z) {
                composer.startReplaceGroup(-2134675892);
                composer.endReplaceGroup();
                Unit unit = Unit.INSTANCE;
                cardRun = cardRun2;
                cardActions = cardActions2;
                composer2 = composer;
                cardContent = content;
            } else if (content instanceof CardContent.Takeover) {
                composer.startReplaceGroup(-1750373801);
                CardContent.Takeover takeover = (CardContent.Takeover) content;
                cardRun = cardRun2;
                cardActions = cardActions2;
                TextKt.m2375Text4IGK_g(takeover.getNeed(), (Modifier) null, mikaColors.getWarn(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, CapsuleCardContentKt.getStrong(), composer, 0, 1572864, 65530);
                composer.startReplaceGroup(-2134670153);
                if (takeover.getBody().length() > 0) {
                    TextKt.m2375Text4IGK_g(takeover.getBody(), (Modifier) null, mikaColors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, CapsuleCardContentKt.getBody(), composer, 0, 1572864, 65530);
                }
                composer.endReplaceGroup();
                String queueLine = takeover.getQueueLine();
                if (queueLine != null) {
                    TextKt.m2375Text4IGK_g(queueLine, (Modifier) null, mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, CapsuleCardContentKt.getSub(), composer, 0, 1572864, 65530);
                    Unit unit2 = Unit.INSTANCE;
                    Unit unit3 = Unit.INSTANCE;
                }
                composer.endReplaceGroup();
                composer2 = composer;
                cardContent = content;
            } else {
                cardRun = cardRun2;
                cardActions = cardActions2;
                if (content instanceof CardContent.Confirm) {
                    composer.startReplaceGroup(-1750000003);
                    CardContent.Confirm confirm = (CardContent.Confirm) content;
                    TextKt.m2375Text4IGK_g(confirm.getTitle(), (Modifier) null, mikaColors.getWarn(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, CapsuleCardContentKt.getStrong(), composer, 0, 1572864, 65530);
                    TextKt.m2375Text4IGK_g(confirm.getBody(), (Modifier) null, mikaColors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, CapsuleCardContentKt.getBody(), composer, 0, 1572864, 65530);
                    TextKt.m2375Text4IGK_g(ConfirmationCopy.INSTANCE.getNOTE(), (Modifier) null, mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, CapsuleCardContentKt.getSub(), composer, 0, 1572864, 65530);
                    composer.endReplaceGroup();
                    Unit unit4 = Unit.INSTANCE;
                    composer2 = composer;
                    cardContent = content;
                } else if (content instanceof CardContent.Question) {
                    composer.startReplaceGroup(-1749669047);
                    TextKt.m2375Text4IGK_g(((CardContent.Question) content).getPrompt(), (Modifier) null, mikaColors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, CapsuleCardContentKt.getBody(), composer, 0, 1572864, 65530);
                    composer.endReplaceGroup();
                    Unit unit5 = Unit.INSTANCE;
                    composer2 = composer;
                    cardContent = content;
                } else if (content instanceof CardContent.Held) {
                    composer.startReplaceGroup(-1749568917);
                    TextKt.m2375Text4IGK_g(((CardContent.Held) content).getWhy(), (Modifier) null, mikaColors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, CapsuleCardContentKt.getBody(), composer, 0, 1572864, 65530);
                    composer.endReplaceGroup();
                    Unit unit6 = Unit.INSTANCE;
                    composer2 = composer;
                    cardContent = content;
                } else {
                    cardContent = content;
                    if (!(cardContent instanceof CardContent.Result)) {
                        composer.startReplaceGroup(-2134678311);
                        composer.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer2 = composer;
                    composer2.startReplaceGroup(-2134643028);
                    composer.endReplaceGroup();
                    Unit unit7 = Unit.INSTANCE;
                }
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            i3 = 0;
            CapsuleCardFramesKt.Pinned(cardContent, cardRun.getRun().getKey(), cardActions, composer2, 0);
            composer.endReplaceGroup();
        }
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
        CapsuleInputRowKt.QueuedLine(this.$queuedCount, this.$onQueued, composer2, i3);
        this.$input.invoke(composer2, Integer.valueOf(i3));
        CardActions cardActions3 = this.$actions;
        String see_process = CardCopy.INSTANCE.getSEE_PROCESS();
        composer2.startReplaceGroup(-1633490746);
        boolean zChangedInstance2 = composer2.changedInstance(this.$actions) | composer2.changedInstance(this.$r);
        final CardActions cardActions4 = this.$actions;
        final CardRun cardRun3 = this.$r;
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleCardFramesKt$Detail$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CapsuleCardFramesKt$Detail$1.invoke$lambda$9$lambda$8(cardActions4, cardRun3);
                }
            };
            composer2.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        CapsuleChatCardKt.FooterLinks(cardActions3, TuplesKt.to(see_process, (Function0) objRememberedValue2), composer2, i3);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
