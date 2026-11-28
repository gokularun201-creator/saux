package com.wangzan101.mika.voicecall.ui;

import android.content.Context;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.chat.ui.ChatCallLinesKt;
import com.wangzan101.mika.voicecall.RouteDevice;
import com.wangzan101.mika.voicecall.VoiceCallCopyKt;
import com.wangzan101.mika.voicecall.VoiceCallFeedItem;
import com.wangzan101.mika.voicecall.VoiceCallSession;
import com.wangzan101.mika.voicecall.VoiceCallState;
import com.wangzan101.mika.voicecall.VoiceCallTurn;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: VoiceCallPage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class VoiceCallPageKt$VoiceCallPage$3$2 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ boolean $active;
    final /* synthetic */ Pair<Color, Color> $ballColors;
    final /* synthetic */ VoiceCallHolder $call;
    final /* synthetic */ String $clock;
    final /* synthetic */ Context $context;
    final /* synthetic */ State<RouteDevice> $device$delegate;
    final /* synthetic */ State<List<VoiceCallFeedItem>> $items$delegate;
    final /* synthetic */ ConversationCall $last;
    final /* synthetic */ float $level;
    final /* synthetic */ State<Boolean> $muted$delegate;
    final /* synthetic */ Function0<Unit> $onCollapse;
    final /* synthetic */ Function1<String, Unit> $onOpenRecord;
    final /* synthetic */ Function1<VoiceCallFeedItem.Task, Unit> $onOpenTask;
    final /* synthetic */ State<Set<String>> $screens$delegate;
    final /* synthetic */ VoiceCallSession $session;
    final /* synthetic */ VoiceCallShape $shape;
    final /* synthetic */ Long $startedAt;
    final /* synthetic */ State<VoiceCallState> $state$delegate;
    final /* synthetic */ State<VoiceCallTurn> $turn$delegate;

    /* JADX WARN: Multi-variable type inference failed */
    VoiceCallPageKt$VoiceCallPage$3$2(VoiceCallHolder voiceCallHolder, Function0<Unit> function0, boolean z, float f, String str, VoiceCallSession voiceCallSession, State<Boolean> state, State<? extends RouteDevice> state2, State<? extends List<? extends VoiceCallFeedItem>> state3, State<? extends Set<String>> state4, Long l, Function1<? super VoiceCallFeedItem.Task, Unit> function1, ConversationCall conversationCall, VoiceCallShape voiceCallShape, Pair<Color, Color> pair, State<? extends VoiceCallState> state5, Context context, Function1<? super String, Unit> function2, State<? extends VoiceCallTurn> state6) {
        this.$call = voiceCallHolder;
        this.$onCollapse = function0;
        this.$active = z;
        this.$level = f;
        this.$clock = str;
        this.$session = voiceCallSession;
        this.$muted$delegate = state;
        this.$device$delegate = state2;
        this.$items$delegate = state3;
        this.$screens$delegate = state4;
        this.$startedAt = l;
        this.$onOpenTask = function1;
        this.$last = conversationCall;
        this.$shape = voiceCallShape;
        this.$ballColors = pair;
        this.$state$delegate = state5;
        this.$context = context;
        this.$onOpenRecord = function2;
        this.$turn$delegate = state6;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8$lambda$4$lambda$3(VoiceCallHolder voiceCallHolder, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        voiceCallHolder.setWatching(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8$lambda$7$lambda$6$lambda$5(Function1 function1, ConversationCall conversationCall) {
        function1.invoke(conversationCall.getId());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope CallPage, Composer composer, int i) {
        int i2;
        Pair pair;
        Intrinsics.checkNotNullParameter(CallPage, "$this$CallPage");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(CallPage) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2137310909, i2, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallPage.<anonymous>.<anonymous> (VoiceCallPage.kt:172)");
        }
        VoiceCallPageKt.WatchedScreen(this.$call, VoiceCallPageKt.VoiceCallPage$lambda$14$lambda$11(this.$items$delegate), VoiceCallPageKt.VoiceCallPage$lambda$14$lambda$12(this.$screens$delegate), composer, 0);
        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(ColumnScope.weight$default(CallPage, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
        Long l = this.$startedAt;
        Object obj = this.$session;
        Function1<VoiceCallFeedItem.Task, Unit> function1 = this.$onOpenTask;
        final VoiceCallHolder voiceCallHolder = this.$call;
        final ConversationCall conversationCall = this.$last;
        VoiceCallShape voiceCallShape = this.$shape;
        float f = this.$level;
        Pair<Color, Color> pair2 = this.$ballColors;
        State<List<VoiceCallFeedItem>> state = this.$items$delegate;
        State<VoiceCallState> state2 = this.$state$delegate;
        String str = this.$clock;
        State<Set<String>> state3 = this.$screens$delegate;
        Context context = this.$context;
        final Function1<String, Unit> function2 = this.$onOpenRecord;
        ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
        }
        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        List listVoiceCallPage$lambda$14$lambda$11 = VoiceCallPageKt.VoiceCallPage$lambda$14$lambda$11(state);
        VoiceCallState voiceCallStateVoiceCallPage$lambda$14$lambda$5 = VoiceCallPageKt.VoiceCallPage$lambda$14$lambda$5(state2);
        VoiceCallState.Failed failed = voiceCallStateVoiceCallPage$lambda$14$lambda$5 instanceof VoiceCallState.Failed ? (VoiceCallState.Failed) voiceCallStateVoiceCallPage$lambda$14$lambda$5 : null;
        String strVoiceCallStatusText = failed != null ? VoiceCallCopyKt.voiceCallStatusText(failed) : null;
        VoiceCallState voiceCallStateVoiceCallPage$lambda$14$lambda$6 = VoiceCallPageKt.VoiceCallPage$lambda$14$lambda$5(state2);
        VoiceCallState.Ended ended = voiceCallStateVoiceCallPage$lambda$14$lambda$6 instanceof VoiceCallState.Ended ? (VoiceCallState.Ended) voiceCallStateVoiceCallPage$lambda$14$lambda$6 : null;
        composer.startReplaceGroup(1750007213);
        String strStringResource = ended == null ? null : StringResources_androidKt.stringResource(R.string.voicecall_ended_after, new Object[]{VoiceCallCopyKt.voiceCallStatusText(ended), str}, composer, 0);
        composer.endReplaceGroup();
        composer.startReplaceGroup(5004770);
        boolean zChangedInstance = composer.changedInstance(obj);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = (KFunction) new VoiceCallPageKt$VoiceCallPage$3$2$1$3$1(obj);
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        Function0 function0 = (Function0) ((KFunction) objRememberedValue);
        Set setVoiceCallPage$lambda$14$lambda$12 = VoiceCallPageKt.VoiceCallPage$lambda$14$lambda$12(state3);
        composer.startReplaceGroup(5004770);
        boolean zChanged = composer.changed(voiceCallHolder);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$VoiceCallPage$3$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return VoiceCallPageKt$VoiceCallPage$3$2.invoke$lambda$8$lambda$4$lambda$3(voiceCallHolder, (String) obj2);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        Function1 function3 = (Function1) objRememberedValue2;
        composer.endReplaceGroup();
        composer.startReplaceGroup(1750017125);
        if (conversationCall == null) {
            pair = null;
        } else {
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.voicecall_last_call, new Object[]{ChatCallLinesKt.callTime(context, conversationCall.getStartMs())}, composer, 0);
            composer.startReplaceGroup(-1633490746);
            boolean zChanged2 = composer.changed(function2) | composer.changed(conversationCall);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$VoiceCallPage$3$2$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceCallPageKt$VoiceCallPage$3$2.invoke$lambda$8$lambda$7$lambda$6$lambda$5(function2, conversationCall);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            composer.endReplaceGroup();
            pair = TuplesKt.to(strStringResource2, (Function0) objRememberedValue3);
        }
        composer.endReplaceGroup();
        VoiceCallPageKt.CallFeed(listVoiceCallPage$lambda$14$lambda$11, l, strVoiceCallStatusText, strStringResource, function0, setVoiceCallPage$lambda$14$lambda$12, function1, function3, pair, composer, 0, 0);
        composer.startReplaceGroup(1750023332);
        if (VoiceCallPageKt.VoiceCallPage$lambda$14$lambda$11(state).isEmpty() && !(VoiceCallPageKt.VoiceCallPage$lambda$14$lambda$5(state2) instanceof VoiceCallState.Failed) && !(VoiceCallPageKt.VoiceCallPage$lambda$14$lambda$5(state2) instanceof VoiceCallState.Ended)) {
            VoiceCallBallKt.m9433VoiceCallBallWMdw5o4(voiceCallShape, f, TestTagKt.testTag(SizeKt.m728size3ABfNKs(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), Dp.m6302constructorimpl(200)), "voicecall-ball-" + voiceCallShape.name()), 0, 0.0f, pair2.getFirst().m3852unboximpl(), pair2.getSecond().m3852unboximpl(), composer, 0, 24);
        }
        composer.endReplaceGroup();
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (VoiceCallPageKt.VoiceCallPage$lambda$14$lambda$5(this.$state$delegate) instanceof VoiceCallState.Ended) {
            composer.startReplaceGroup(-259581037);
            VoiceCallPageKt.PillButton(StringResources_androidKt.stringResource(R.string.voicecall_back_to_chat, composer, 0), TestTagKt.testTag(PaddingKt.m683padding3ABfNKs(WindowInsetsPadding_androidKt.navigationBarsPadding(Modifier.INSTANCE), Dp.m6302constructorimpl(16)), "voicecall-back"), this.$onCollapse, composer, 0, 0);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-259385613);
            boolean z = this.$active;
            boolean zVoiceCallPage$lambda$14$lambda$7 = VoiceCallPageKt.VoiceCallPage$lambda$14$lambda$7(this.$muted$delegate);
            boolean z2 = VoiceCallPageKt.VoiceCallPage$lambda$14$lambda$13(this.$device$delegate) == RouteDevice.Speaker;
            float f2 = this.$level;
            boolean z3 = VoiceCallPageKt.VoiceCallPage$lambda$14$lambda$6(this.$turn$delegate) == VoiceCallTurn.Speaking;
            String str2 = this.$clock;
            composer.startReplaceGroup(-1633490746);
            boolean zChangedInstance2 = composer.changedInstance(this.$session) | composer.changed(this.$muted$delegate);
            final VoiceCallSession voiceCallSession = this.$session;
            final State<Boolean> state4 = this.$muted$delegate;
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$VoiceCallPage$3$2$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceCallPageKt$VoiceCallPage$3$2.invoke$lambda$10$lambda$9(voiceCallSession, state4);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            Function0 function4 = (Function0) objRememberedValue4;
            composer.endReplaceGroup();
            composer.startReplaceGroup(-1633490746);
            boolean zChanged3 = composer.changed(this.$call) | composer.changed(this.$device$delegate);
            final VoiceCallHolder voiceCallHolder2 = this.$call;
            final State<RouteDevice> state5 = this.$device$delegate;
            Object objRememberedValue5 = composer.rememberedValue();
            if (zChanged3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$VoiceCallPage$3$2$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceCallPageKt$VoiceCallPage$3$2.invoke$lambda$12$lambda$11(voiceCallHolder2, state5);
                    }
                };
                composer.updateRememberedValue(objRememberedValue5);
            }
            Function0 function5 = (Function0) objRememberedValue5;
            composer.endReplaceGroup();
            Object obj2 = this.$session;
            composer.startReplaceGroup(5004770);
            boolean zChangedInstance3 = composer.changedInstance(obj2);
            Object objRememberedValue6 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = (KFunction) new VoiceCallPageKt$VoiceCallPage$3$2$4$1(obj2);
                composer.updateRememberedValue(objRememberedValue6);
            }
            composer.endReplaceGroup();
            Function1 function6 = (Function1) ((KFunction) objRememberedValue6);
            Object obj3 = this.$session;
            composer.startReplaceGroup(5004770);
            boolean zChangedInstance4 = composer.changedInstance(obj3);
            Object objRememberedValue7 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = (KFunction) new VoiceCallPageKt$VoiceCallPage$3$2$5$1(obj3);
                composer.updateRememberedValue(objRememberedValue7);
            }
            composer.endReplaceGroup();
            VoiceCallPageKt.CallDock(z, zVoiceCallPage$lambda$14$lambda$7, z2, f2, z3, str2, function4, function5, function6, (Function0) ((KFunction) objRememberedValue7), composer, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$10$lambda$9(VoiceCallSession voiceCallSession, State state) {
        voiceCallSession.setMuted(!VoiceCallPageKt.VoiceCallPage$lambda$14$lambda$7(state));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$12$lambda$11(VoiceCallHolder voiceCallHolder, State state) {
        voiceCallHolder.getAudioRoute().setSpeakerRequested(VoiceCallPageKt.VoiceCallPage$lambda$14$lambda$13(state) != RouteDevice.Speaker);
        return Unit.INSTANCE;
    }
}
