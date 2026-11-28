package com.wangzan101.mika.chat.ui;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.StartOffset;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.MarkdownTextKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: DeskExchange.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u001aL\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\nH\u0000\u001a5\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0003¢\u0006\u0002\u0010\u0010\u001a\u0015\u0010\u0011\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\nH\u0003¢\u0006\u0002\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\nH\u0003¢\u0006\u0002\u0010\u0012¨\u0006\u0014"}, d2 = {"deskExchange", "", "Landroidx/compose/foundation/lazy/LazyListScope;", "index", "", "ex", "Lcom/wangzan101/mika/chat/ui/Exchange;", TerminalActivity.EXTRA_CONVERSATION, "", "reduceMotion", "", "highlightKey", "joinedAbove", "joinedBelow", "DeskReply", "key", "(Lcom/wangzan101/mika/chat/ui/Exchange;Ljava/lang/String;ZZZLandroidx/compose/runtime/Composer;I)V", "Thinking", "(ZLandroidx/compose/runtime/Composer;I)V", "ThinkingDots", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DeskExchangeKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeskReply$lambda$0(Exchange exchange, String str, boolean z, boolean z2, boolean z3, int i, Composer composer, int i2) {
        DeskReply(exchange, str, z, z2, z3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeskReply$lambda$3(Exchange exchange, String str, boolean z, boolean z2, boolean z3, int i, Composer composer, int i2) {
        DeskReply(exchange, str, z, z2, z3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Thinking$lambda$5(boolean z, int i, Composer composer, int i2) {
        Thinking(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThinkingDots$lambda$12(boolean z, int i, Composer composer, int i2) {
        ThinkingDots(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void deskExchange(LazyListScope lazyListScope, final int i, final Exchange ex, final String str, final boolean z, final String str2, final boolean z2, final boolean z3) {
        Intrinsics.checkNotNullParameter(lazyListScope, "<this>");
        Intrinsics.checkNotNullParameter(ex, "ex");
        if (ex.getGoal().length() > 0) {
            LazyListScope.item$default(lazyListScope, "u" + i, null, ComposableLambdaKt.composableLambdaInstance(889115429, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.DeskExchangeKt.deskExchange.1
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
                        ComposerKt.traceEventStart(889115429, i2, -1, "com.wangzan101.mika.chat.ui.deskExchange.<anonymous> (DeskExchange.kt:43)");
                    }
                    boolean zAreEqual = Intrinsics.areEqual(str2, "u" + i);
                    boolean z4 = z;
                    final Exchange exchange = ex;
                    final String str3 = str;
                    final int i3 = i;
                    ChatTurnKt.JumpHighlight(zAreEqual, z4, ComposableLambdaKt.rememberComposableLambda(102793886, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.DeskExchangeKt.deskExchange.1.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i4) {
                            if ((i4 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(102793886, i4, -1, "com.wangzan101.mika.chat.ui.deskExchange.<anonymous>.<anonymous> (DeskExchange.kt:43)");
                            }
                            ChatTurnKt.UserBubble(exchange.getGoal(), str3, null, "u" + i3, composer2, 0, 4);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 384);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 2, null);
        }
        LazyListScope.item$default(lazyListScope, "r" + i, null, ComposableLambdaKt.composableLambdaInstance(318369354, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.DeskExchangeKt.deskExchange.2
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
                    ComposerKt.traceEventStart(318369354, i2, -1, "com.wangzan101.mika.chat.ui.deskExchange.<anonymous> (DeskExchange.kt:46)");
                }
                boolean zAreEqual = Intrinsics.areEqual(str2, "r" + i);
                boolean z4 = z;
                final Exchange exchange = ex;
                final int i3 = i;
                final boolean z5 = z;
                final boolean z6 = z2;
                final boolean z7 = z3;
                ChatTurnKt.JumpHighlight(zAreEqual, z4, ComposableLambdaKt.rememberComposableLambda(-634326781, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.DeskExchangeKt.deskExchange.2.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        if ((i4 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-634326781, i4, -1, "com.wangzan101.mika.chat.ui.deskExchange.<anonymous>.<anonymous> (DeskExchange.kt:46)");
                        }
                        DeskExchangeKt.DeskReply(exchange, "r" + i3, z5, z6, z7, composer2, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 384);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeskReply(final Exchange exchange, final String str, final boolean z, final boolean z2, final boolean z3, Composer composer, final int i) {
        int i2;
        String str2;
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-837526524);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(exchange) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changed(z3) ? 16384 : 8192;
        }
        int i4 = i2;
        if ((i4 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-837526524, i4, -1, "com.wangzan101.mika.chat.ui.DeskReply (DeskExchange.kt:55)");
            }
            if (!ChatUiStateKt.deskReplyShown(exchange)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DeskExchangeKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return DeskExchangeKt.DeskReply$lambda$0(exchange, str, z, z2, z3, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            String deskReply = exchange.getDeskReply();
            if (deskReply == null) {
                deskReply = "";
            }
            String str3 = deskReply;
            boolean zAreEqual = Intrinsics.areEqual(exchange.getStatus(), ExchangeStatus.Working.INSTANCE);
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, z3 ? ChatTurnKt.getJoinedReplyGap() : ChatTurnKt.getReplyGap(), 7, null), "desk-reply");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            String deskTool = exchange.getDeskTool();
            composerStartRestartGroup.startReplaceGroup(-237799842);
            if (deskTool == null) {
                str2 = str3;
            } else {
                str2 = str3;
                TextKt.m2375Text4IGK_g(deskTool, PaddingKt.m684paddingVpY3zN4(BackgroundKt.m237backgroundbw27NRU(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(4), 7, null), colors.getFill(), MikaShapes.INSTANCE.getChip()), Dp.m6302constructorimpl(8), Dp.m6302constructorimpl(1)), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getMicro(), composerStartRestartGroup, 0, 1575936, 57336);
            }
            composerStartRestartGroup.endReplaceGroup();
            final String str4 = str2;
            String str5 = str4;
            if (StringsKt.isBlank(str5) || !zAreEqual) {
                i3 = 0;
                if (!StringsKt.isBlank(str5)) {
                    composerStartRestartGroup.startReplaceGroup(-237785301);
                    ChatTurnKt.AnswerArea(str, str4, ChatTurnKt.answerSurface(Modifier.INSTANCE, z2, composerStartRestartGroup, ((i4 >> 6) & 112) | 6, 0), ComposableLambdaKt.rememberComposableLambda(-1378737715, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.DeskExchangeKt$DeskReply$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i5) {
                            if ((i5 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1378737715, i5, -1, "com.wangzan101.mika.chat.ui.DeskReply.<anonymous>.<anonymous> (DeskExchange.kt:69)");
                            }
                            String str6 = str4;
                            TextStyle answerText = ChatScreenStylesKt.getAnswerText();
                            MarkdownTextKt.MarkdownText(str6, answerText.m5813copyp1EtxEg((16777183 & 1) != 0 ? answerText.spanStyle.m5737getColor0d7_KjU() : colors.getInk(), (16777183 & 2) != 0 ? answerText.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? answerText.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? answerText.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? answerText.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? answerText.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? answerText.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? answerText.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? answerText.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? answerText.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? answerText.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? answerText.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? answerText.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? answerText.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? answerText.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? answerText.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? answerText.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? answerText.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? answerText.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? answerText.platformStyle : null, (16777183 & 1048576) != 0 ? answerText.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? answerText.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? answerText.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? answerText.paragraphStyle.getTextMotion() : null), null, false, false, composer2, 0, 28);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i4 >> 3) & 14) | 3072);
                    composerStartRestartGroup.endReplaceGroup();
                } else if (zAreEqual) {
                    composerStartRestartGroup.startReplaceGroup(-237781008);
                    Thinking(z, composerStartRestartGroup, (i4 >> 6) & 14);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1218754408);
                    composerStartRestartGroup.endReplaceGroup();
                }
            } else {
                composerStartRestartGroup.startReplaceGroup(-237789757);
                TextStyle answerText = ChatScreenStylesKt.getAnswerText();
                i3 = 0;
                MarkdownTextKt.MarkdownText(str4, answerText.m5813copyp1EtxEg((16777183 & 1) != 0 ? answerText.spanStyle.m5737getColor0d7_KjU() : colors.getInk(), (16777183 & 2) != 0 ? answerText.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? answerText.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? answerText.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? answerText.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? answerText.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? answerText.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? answerText.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? answerText.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? answerText.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? answerText.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? answerText.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? answerText.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? answerText.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? answerText.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? answerText.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? answerText.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? answerText.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? answerText.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? answerText.platformStyle : null, (16777183 & 1048576) != 0 ? answerText.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? answerText.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? answerText.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? answerText.paragraphStyle.getTextMotion() : null), ChatTurnKt.answerSurface(Modifier.INSTANCE, z2, composerStartRestartGroup, ((i4 >> 6) & 112) | 6, 0), true, false, composerStartRestartGroup, 3072, 16);
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.startReplaceGroup(-237779534);
            if (exchange.getStatus() instanceof ExchangeStatus.Failed) {
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.desk_reply_failed, composerStartRestartGroup, i3), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composerStartRestartGroup, 48, 1572864, 65528);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DeskExchangeKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeskExchangeKt.DeskReply$lambda$3(exchange, str, z, z2, z3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void Thinking(final boolean z, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(101934457);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(101934457, i2, -1, "com.wangzan101.mika.chat.ui.Thinking (DeskExchange.kt:80)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierAnswerSurface = ChatTurnKt.answerSurface(Modifier.INSTANCE, false, composerStartRestartGroup, 6, 1);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierAnswerSurface);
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
            ThinkingDots(z, composerStartRestartGroup, i2 & 14);
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.desk_thinking, composerStartRestartGroup, 0), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 0, 1575936, 57338);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DeskExchangeKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeskExchangeKt.Thinking$lambda$5(z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void ThinkingDots(final boolean z, Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1392811107);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changed(z) ? 4 : 2) | i : i;
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1392811107, i2, -1, "com.wangzan101.mika.chat.ui.ThinkingDots (DeskExchange.kt:90)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            float f = 6;
            Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(Modifier.INSTANCE, Dp.m6302constructorimpl(2), Dp.m6302constructorimpl(f));
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.DeskExchangeKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeskExchangeKt.ThinkingDots$lambda$7$lambda$6((SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierClearAndSetSemantics = SemanticsModifierKt.clearAndSetSemantics(modifierM684paddingVpY3zN4, (Function1) objRememberedValue);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierClearAndSetSemantics);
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
            composerStartRestartGroup.startReplaceGroup(-1167958969);
            for (int i3 = 0; i3 < 3; i3++) {
                composerStartRestartGroup.startReplaceGroup(-1167957948);
                final float fFloatValue = z ? 1.0f : InfiniteTransitionKt.animateFloat(InfiniteTransitionKt.rememberInfiniteTransition("desk-think", composerStartRestartGroup, 6, 0), 0.0f, 1.0f, AnimationSpecKt.m140infiniteRepeatable9IiC70o(AnimationSpecKt.tween$default(600, 0, EasingKt.getFastOutSlowInEasing(), 2, null), RepeatMode.Reverse, StartOffset.m176constructorimpl$default(i3 * 150, 0, 2, null)), "desk-think-" + i3, composerStartRestartGroup, InfiniteTransition.$stable | 432 | (InfiniteRepeatableSpec.$stable << 9), 0).getValue().floatValue();
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM728size3ABfNKs = SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f));
                composerStartRestartGroup.startReplaceGroup(5004770);
                boolean zChanged = composerStartRestartGroup.changed(fFloatValue);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.DeskExchangeKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DeskExchangeKt.ThinkingDots$lambda$11$lambda$10$lambda$9$lambda$8(fFloatValue, (GraphicsLayerScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(GraphicsLayerModifierKt.graphicsLayer(modifierM728size3ABfNKs, (Function1) objRememberedValue2), colors.getInk3(), RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DeskExchangeKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeskExchangeKt.ThinkingDots$lambda$12(z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThinkingDots$lambda$7$lambda$6(SemanticsPropertyReceiver clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThinkingDots$lambda$11$lambda$10$lambda$9$lambda$8(float f, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha((0.75f * f) + 0.25f);
        graphicsLayer.setTranslationY((-graphicsLayer.mo375toPx0680j_4(Dp.m6302constructorimpl(3))) * f);
        return Unit.INSTANCE;
    }
}
