package com.wangzan101.mika.voicecall.ui;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import com.wangzan101.mika.voicecall.VoiceCallState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceCallBar.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u001a\u0013\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0007¢\u0006\u0002\u0010\u0003\u001a#\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u0007¢\u0006\u0002\u0010\t¨\u0006\n²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u0084\u0002"}, d2 = {"liveCall", "Lcom/wangzan101/mika/voicecall/ui/VoiceCallHolder;", "Lcom/wangzan101/mika/voicecall/ui/VoiceCallController;", "(Lcom/wangzan101/mika/voicecall/ui/VoiceCallController;Landroidx/compose/runtime/Composer;I)Lcom/wangzan101/mika/voicecall/ui/VoiceCallHolder;", "VoiceCallBar", "", NotificationCompat.CATEGORY_CALL, "onClick", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/voicecall/ui/VoiceCallHolder;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_release", "state", "Lcom/wangzan101/mika/voicecall/VoiceCallState;", "clock", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VoiceCallBarKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCallBar$lambda$6(VoiceCallHolder voiceCallHolder, Function0 function0, int i, Composer composer, int i2) {
        VoiceCallBar(voiceCallHolder, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final VoiceCallHolder liveCall(VoiceCallController voiceCallController, Composer composer, int i) {
        VoiceCallHolder call;
        Intrinsics.checkNotNullParameter(voiceCallController, "<this>");
        composer.startReplaceGroup(281705640);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(281705640, i, -1, "com.wangzan101.mika.voicecall.ui.liveCall (VoiceCallBar.kt:35)");
        }
        VoiceCallStage stage = voiceCallController.getStage();
        VoiceCallStage.InCall inCall = stage instanceof VoiceCallStage.InCall ? (VoiceCallStage.InCall) stage : null;
        if (inCall == null || (call = inCall.getCall()) == null) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return null;
        }
        VoiceCallHolder voiceCallHolder = liveCall$lambda$0(SnapshotStateKt.collectAsState(call.getSession().getState(), null, composer, 0, 1)) instanceof VoiceCallState.Ended ? null : call;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return voiceCallHolder;
    }

    public static final void VoiceCallBar(final VoiceCallHolder call, final Function0<Unit> onClick, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1815843773);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(call) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onClick) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1815843773, i2, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallBar (VoiceCallBar.kt:46)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            VoiceCallState voiceCallStateVoiceCallBar$lambda$2 = VoiceCallBar$lambda$2(SnapshotStateKt.collectAsState(call.getSession().getState(), null, composerStartRestartGroup, 0, 1));
            VoiceCallState.Active active = voiceCallStateVoiceCallBar$lambda$2 instanceof VoiceCallState.Active ? (VoiceCallState.Active) voiceCallStateVoiceCallBar$lambda$2 : null;
            Long lValueOf = active != null ? Long.valueOf(active.getStartedAt()) : null;
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(lValueOf);
            VoiceCallBarKt$VoiceCallBar$clock$2$1 voiceCallBarKt$VoiceCallBar$clock$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || voiceCallBarKt$VoiceCallBar$clock$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                voiceCallBarKt$VoiceCallBar$clock$2$1RememberedValue = new VoiceCallBarKt$VoiceCallBar$clock$2$1(lValueOf, null);
                composerStartRestartGroup.updateRememberedValue(voiceCallBarKt$VoiceCallBar$clock$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateProduceState = SnapshotStateKt.produceState("", lValueOf, (Function2<? super ProduceStateScope<String>, ? super Continuation<? super Unit>, ? extends Object>) voiceCallBarKt$VoiceCallBar$clock$2$1RememberedValue, composerStartRestartGroup, 6);
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(SizeKt.m714height3ABfNKs(WindowInsetsPadding_androidKt.statusBarsPadding(ClickableKt.m271clickableXHw0xAI$default(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), colors.getOk(), null, 2, null), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), onClick, 3, null)), Dp.m6302constructorimpl(36)), Dp.m6302constructorimpl(16), 0.0f, 2, null), "voicecall-bar");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composerStartRestartGroup, 54);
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
            composer2 = composerStartRestartGroup;
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getHandset(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(15)), Color.INSTANCE.m3879getWhite0d7_KjU(), composerStartRestartGroup, 3510, 0);
            float f = 8;
            SpacerKt.Spacer(SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer2, 6);
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.voicecall_bar, composer2, 0), (Modifier) null, Color.INSTANCE.m3879getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getLabel(), composer2, 384, 1575936, 57338);
            composer2.startReplaceGroup(2060500346);
            if (VoiceCallBar$lambda$4(stateProduceState).length() > 0) {
                SpacerKt.Spacer(SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer2, 6);
                TextKt.m2375Text4IGK_g(VoiceCallBar$lambda$4(stateProduceState), (Modifier) null, Color.m3841copywmQWz5c$default(Color.INSTANCE.m3879getWhite0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getLabel(), composer2, 384, 1575936, 57338);
            }
            composer2.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallBarKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceCallBarKt.VoiceCallBar$lambda$6(call, onClick, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final VoiceCallState liveCall$lambda$0(State<? extends VoiceCallState> state) {
        return state.getValue();
    }

    private static final VoiceCallState VoiceCallBar$lambda$2(State<? extends VoiceCallState> state) {
        return state.getValue();
    }

    private static final String VoiceCallBar$lambda$4(State<String> state) {
        return state.getValue();
    }
}
