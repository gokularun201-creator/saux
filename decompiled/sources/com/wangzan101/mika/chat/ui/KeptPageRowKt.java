package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.cap.web.KeptPage;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeptPageRow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\u001a4\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u0000\u001a#\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u0007¢\u0006\u0002\u0010\u000f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012²\u0006\n\u0010\u0013\u001a\u00020\u0011X\u008a\u0084\u0002"}, d2 = {"RowShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "keptPageRow", "", "Landroidx/compose/foundation/lazy/LazyListScope;", "index", "", "ex", "Lcom/wangzan101/mika/chat/ui/Exchange;", "live", "Lcom/wangzan101/mika/cap/web/KeptPage;", "onClose", "Lkotlin/Function0;", "KeptLine", "page", "(Lcom/wangzan101/mika/cap/web/KeptPage;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TICK_MS", "", "app_release", MainScreenWatch.KEY_NOW}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class KeptPageRowKt {
    private static final RoundedCornerShape RowShape = MikaShapes.INSTANCE.getButton();
    private static final long TICK_MS = 30000;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit KeptLine$lambda$5(KeptPage keptPage, Function0 function0, int i, Composer composer, int i2) {
        KeptLine(keptPage, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void keptPageRow(LazyListScope lazyListScope, int i, Exchange ex, KeptPage keptPage, final Function0<Unit> onClose) {
        Intrinsics.checkNotNullParameter(lazyListScope, "<this>");
        Intrinsics.checkNotNullParameter(ex, "ex");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        final KeptRow keptRowOf = KeptRow.INSTANCE.of(ex, keptPage);
        if (keptRowOf == null) {
            return;
        }
        LazyListScope.item$default(lazyListScope, "k" + i, null, ComposableLambdaKt.composableLambdaInstance(553110585, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.KeptPageRowKt.keptPageRow.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                invoke(lazyItemScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope item, Composer composer, int i2) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((i2 & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(553110585, i2, -1, "com.wangzan101.mika.chat.ui.keptPageRow.<anonymous> (KeptPageRow.kt:61)");
                }
                KeptRow keptRow = keptRowOf;
                if (keptRow instanceof KeptRow.Live) {
                    composer.startReplaceGroup(-1036670764);
                    KeptPageRowKt.KeptLine(((KeptRow.Live) keptRowOf).getPage(), onClose, composer, 0);
                    composer.endReplaceGroup();
                } else {
                    if (!(keptRow instanceof KeptRow.Closed)) {
                        composer.startReplaceGroup(-1036671844);
                        composer.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer.startReplaceGroup(-2071955495);
                    float f = 4;
                    TextKt.m2375Text4IGK_g(KeptPageCopy.INSTANCE.closedNote(((KeptRow.Closed) keptRowOf).getReason()), TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(10), 2, null), "kept-closed"), MikaTheme.INSTANCE.getColors(composer, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 48, 1572864, 65528);
                    composer.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), 2, null);
    }

    public static final void KeptLine(final KeptPage page, final Function0<Unit> onClose, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Composer composerStartRestartGroup = composer.startRestartGroup(1237830793);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(page) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onClose) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1237830793, i2, -1, "com.wangzan101.mika.chat.ui.KeptLine (KeptPageRow.kt:73)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            Long lValueOf2 = Long.valueOf(page.getId());
            composerStartRestartGroup.startReplaceGroup(1849434622);
            KeptPageRowKt$KeptLine$now$2$1 keptPageRowKt$KeptLine$now$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (keptPageRowKt$KeptLine$now$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                keptPageRowKt$KeptLine$now$2$1RememberedValue = new KeptPageRowKt$KeptLine$now$2$1(null);
                composerStartRestartGroup.updateRememberedValue(keptPageRowKt$KeptLine$now$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateProduceState = SnapshotStateKt.produceState(lValueOf, lValueOf2, (Function2<? super ProduceStateScope<Long>, ? super Continuation<? super Unit>, ? extends Object>) keptPageRowKt$KeptLine$now$2$1RememberedValue, composerStartRestartGroup, 0);
            float f = 10;
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(f), 7, null), "kept-row");
            RoundedCornerShape roundedCornerShape = RowShape;
            Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(BorderKt.m249borderxT4_qwU(BackgroundKt.m237backgroundbw27NRU(ClipKt.clip(modifierTestTag, roundedCornerShape), colors.getOkSoft(), roundedCornerShape), Dp.m6302constructorimpl(1), Color.m3841copywmQWz5c$default(colors.getOk(), 0.25f, 0.0f, 0.0f, 0.0f, 14, null), roundedCornerShape), Dp.m6302constructorimpl(12), Dp.m6302constructorimpl(f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM684paddingVpY3zN4);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getGlobe(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(18)), colors.getOk(), composerStartRestartGroup, 438, 0);
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            String strStringResource = StringResources_androidKt.stringResource(R.string.kept_row_title, composerStartRestartGroup, 0);
            TextStyle label = MikaType.INSTANCE.getLabel();
            TextKt.m2375Text4IGK_g(strStringResource, (Modifier) null, colors.getOk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, label.m5813copyp1EtxEg((16777183 & 1) != 0 ? label.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? label.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? label.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? label.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? label.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? label.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? label.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? label.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? label.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? label.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? label.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? label.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? label.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? label.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? label.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? label.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? label.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? label.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? label.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? label.platformStyle : null, (16777183 & 1048576) != 0 ? label.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? label.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? label.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? label.paragraphStyle.getTextMotion() : null), composerStartRestartGroup, 0, 0, 65530);
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.kept_row_detail, new Object[]{page.getHost(), KeptPageCopy.INSTANCE.closesIn(page.getClosesAt() - KeptLine$lambda$1(stateProduceState))}, composerStartRestartGroup, 0), (Modifier) null, colors.getOk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composerStartRestartGroup, 0, 1575984, 55290);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM684paddingVpY3zN5 = PaddingKt.m684paddingVpY3zN4(ClickableKt.m271clickableXHw0xAI$default(BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(TestTagKt.testTag(Modifier.INSTANCE, "kept-close"), MikaShapes.INSTANCE.getTile()), colors.getSurface(), null, 2, null), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), onClose, 3, null), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(5));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM684paddingVpY3zN5);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.kept_row_close, composerStartRestartGroup, 0);
            TextStyle label2 = MikaType.INSTANCE.getLabel();
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(strStringResource2, (Modifier) null, colors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, label2.m5813copyp1EtxEg((16777183 & 1) != 0 ? label2.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? label2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? label2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? label2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? label2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? label2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? label2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? label2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? label2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? label2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? label2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? label2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? label2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? label2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? label2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? label2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? label2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? label2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? label2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? label2.platformStyle : null, (16777183 & 1048576) != 0 ? label2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? label2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? label2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? label2.paragraphStyle.getTextMotion() : null), composer2, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.KeptPageRowKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return KeptPageRowKt.KeptLine$lambda$5(page, onClose, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long KeptLine$lambda$1(State<Long> state) {
        return state.getValue().longValue();
    }
}
