package com.wangzan101.mika.chat.ui;

import android.content.Context;
import android.text.format.DateUtils;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatCallLines.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u001a,\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0000\u001a%\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\r\u001a\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0000¨\u0006\u0013"}, d2 = {"callMarkRows", "", "Landroidx/compose/foundation/lazy/LazyListScope;", "marks", "", "Lcom/wangzan101/mika/chat/ui/CallMark;", "highlightKey", "", "reduceMotion", "", "CallMarkLine", "mark", "highlighted", "(Lcom/wangzan101/mika/chat/ui/CallMark;ZZLandroidx/compose/runtime/Composer;I)V", "callTime", "context", "Landroid/content/Context;", "ms", "", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatCallLinesKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallMarkLine$lambda$1(CallMark callMark, boolean z, boolean z2, int i, Composer composer, int i2) {
        CallMarkLine(callMark, z, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void callMarkRows(LazyListScope lazyListScope, List<? extends CallMark> marks, final String str, final boolean z) {
        Intrinsics.checkNotNullParameter(lazyListScope, "<this>");
        Intrinsics.checkNotNullParameter(marks, "marks");
        for (final CallMark callMark : marks) {
            LazyListScope.item$default(lazyListScope, ChatCallMarksKt.getKey(callMark), null, ComposableLambdaKt.composableLambdaInstance(956677990, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ChatCallLinesKt$callMarkRows$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer composer, int i) {
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(956677990, i, -1, "com.wangzan101.mika.chat.ui.callMarkRows.<anonymous>.<anonymous> (ChatCallLines.kt:28)");
                    }
                    CallMark callMark2 = callMark;
                    ChatCallLinesKt.CallMarkLine(callMark2, Intrinsics.areEqual(str, ChatCallMarksKt.getKey(callMark2)), z, composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallMarkLine(final CallMark callMark, final boolean z, final boolean z2, Composer composer, final int i) {
        int i2;
        final String strStringResource;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1117747824);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(callMark) : composerStartRestartGroup.changedInstance(callMark) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1117747824, i2, -1, "com.wangzan101.mika.chat.ui.CallMarkLine (ChatCallLines.kt:34)");
            }
            final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            ConversationCall call = callMark.getCall();
            ChatCopy chatCopy = ChatCopy.INSTANCE;
            Long durationMs = call.getDurationMs();
            String strClock = chatCopy.clock(durationMs != null ? durationMs.longValue() : 0L);
            if (callMark instanceof CallMark.Start) {
                composerStartRestartGroup.startReplaceGroup(-413824931);
                strStringResource = StringResources_androidKt.stringResource(R.string.voicecall_log_start, new Object[]{callTime(context, call.getStartMs())}, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (callMark instanceof CallMark.End) {
                composerStartRestartGroup.startReplaceGroup(-413821088);
                if (Intrinsics.areEqual(call.getEndReason(), ConversationCall.END_IDLE)) {
                    composerStartRestartGroup.startReplaceGroup(-413819639);
                    strStringResource = StringResources_androidKt.stringResource(R.string.voicecall_log_end_idle, new Object[]{strClock}, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-413817244);
                    strStringResource = StringResources_androidKt.stringResource(R.string.voicecall_log_end, new Object[]{strClock}, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
            } else {
                if (!(callMark instanceof CallMark.Silent)) {
                    composerStartRestartGroup.startReplaceGroup(-413825956);
                    composerStartRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composerStartRestartGroup.startReplaceGroup(-413814585);
                strStringResource = StringResources_androidKt.stringResource(R.string.voicecall_log_silent, new Object[]{strClock}, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            int i3 = i2 >> 3;
            ChatTurnKt.JumpHighlight(z, z2, ComposableLambdaKt.rememberComposableLambda(-18128265, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ChatCallLinesKt.CallMarkLine.1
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
                        ComposerKt.traceEventStart(-18128265, i4, -1, "com.wangzan101.mika.chat.ui.CallMarkLine.<anonymous> (ChatCallLines.kt:47)");
                    }
                    Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(10), 1, null), ChatCallMarksKt.getKey(callMark));
                    Arrangement.Horizontal horizontalM564spacedByD5KLDUw = Arrangement.INSTANCE.m564spacedByD5KLDUw(Dp.m6302constructorimpl(6), Alignment.INSTANCE.getCenterHorizontally());
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    MikaColors mikaColors = colors;
                    String str = strStringResource;
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalM564spacedByD5KLDUw, centerVertically, composer2, 54);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierTestTag);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer2);
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getHandset(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(13)), mikaColors.getInk3(), composer2, 438, 0);
                    TextKt.m2375Text4IGK_g(str, (Modifier) null, mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 0, 1575936, 57338);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | (i3 & 14) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ChatCallLinesKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatCallLinesKt.CallMarkLine$lambda$1(callMark, z, z2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final String callTime(Context context, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        String dateTime = DateUtils.formatDateTime(context, j, (DateUtils.isToday(j) ? 0 : 65552) | 1);
        Intrinsics.checkNotNullExpressionValue(dateTime, "formatDateTime(...)");
        return dateTime;
    }
}
