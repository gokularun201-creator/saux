package com.wangzan101.mika.calls.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.wangzan101.mika.calls.CallActionResult;
import com.wangzan101.mika.calls.CallConfig;
import com.wangzan101.mika.calls.CallRecord;
import com.wangzan101.mika.calls.CallRuntime;
import com.wangzan101.mika.calls.CallRuntimeState;
import com.wangzan101.mika.calls.CallTaskBrief;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CallSettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class CallSettingsScreenKt$CallSettingsWorkspace$16$1$12 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ boolean $canConfigure;
    final /* synthetic */ boolean $canStartStandby;
    final /* synthetic */ MutableState<Boolean> $checklistOpen$delegate;
    final /* synthetic */ State<CallConfig> $config$delegate;
    final /* synthetic */ MutableState<Boolean> $controlBusy$delegate;
    final /* synthetic */ CallDeviceControls $device;
    final /* synthetic */ MutableState<CallDialog> $dialog$delegate;
    final /* synthetic */ String $failureText;
    final /* synthetic */ MutableState<CallActionResult> $feedback$delegate;
    final /* synthetic */ MutableIntState $handledLiveNavigation$delegate;
    final /* synthetic */ MutableIntState $handledTaskNavigation$delegate;
    final /* synthetic */ State<List<CallRecord>> $history$delegate;
    final /* synthetic */ boolean $idle;
    final /* synthetic */ String $initialHistoryCallId;
    final /* synthetic */ MutableIntState $lastAction$delegate;
    final /* synthetic */ MutableState<Boolean> $lastActionWasLockedDial$delegate;
    final /* synthetic */ MutableIntState $liveNavigation$delegate;
    final /* synthetic */ List<CallSetupStep> $missing;
    final /* synthetic */ Function0<Unit> $onInstructions;
    final /* synthetic */ Function0<Unit> $onVoiceProfiles;
    final /* synthetic */ String $pendingLockedDial;
    final /* synthetic */ MutableState<Pair<String, CallTaskBrief>> $pendingReuse$delegate;
    final /* synthetic */ boolean $ready;
    final /* synthetic */ CallRuntime $runtime;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ MutableState<Boolean> $settingsBusy$delegate;
    final /* synthetic */ Function0<Unit> $startStandby;
    final /* synthetic */ State<CallRuntimeState> $state$delegate;
    final /* synthetic */ MutableState<CallWorkspaceTab> $tab$delegate;
    final /* synthetic */ CallTaskDraft $taskDraft;
    final /* synthetic */ MutableIntState $taskNavigation$delegate;
    final /* synthetic */ ColumnScope $this_Column;
    final /* synthetic */ String $voiceSummary;

    /* JADX INFO: compiled from: CallSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CallWorkspaceTab.values().length];
            try {
                iArr[CallWorkspaceTab.Receive.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CallWorkspaceTab.Task.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CallWorkspaceTab.History.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    CallSettingsScreenKt$CallSettingsWorkspace$16$1$12(MutableState<CallWorkspaceTab> mutableState, MutableIntState mutableIntState, MutableIntState mutableIntState2, ColumnScope columnScope, MutableIntState mutableIntState3, MutableIntState mutableIntState4, boolean z, String str, boolean z2, CallDeviceControls callDeviceControls, MutableState<CallDialog> mutableState2, List<? extends CallSetupStep> list, boolean z3, MutableState<Boolean> mutableState3, CoroutineScope coroutineScope, CallRuntime callRuntime, String str2, Function0<Unit> function0, Function0<Unit> function1, CallTaskDraft callTaskDraft, String str3, Function0<Unit> function2, String str4, MutableState<CallActionResult> mutableState4, MutableState<Boolean> mutableState5, State<CallRuntimeState> state, State<CallConfig> state2, MutableState<Boolean> mutableState6, MutableState<Boolean> mutableState7, MutableState<Boolean> mutableState8, boolean z4, MutableIntState mutableIntState5, State<? extends List<CallRecord>> state3, MutableState<Pair<String, CallTaskBrief>> mutableState9) {
        this.$tab$delegate = mutableState;
        this.$taskNavigation$delegate = mutableIntState;
        this.$handledTaskNavigation$delegate = mutableIntState2;
        this.$this_Column = columnScope;
        this.$liveNavigation$delegate = mutableIntState3;
        this.$handledLiveNavigation$delegate = mutableIntState4;
        this.$idle = z;
        this.$pendingLockedDial = str;
        this.$ready = z2;
        this.$device = callDeviceControls;
        this.$dialog$delegate = mutableState2;
        this.$missing = list;
        this.$canStartStandby = z3;
        this.$checklistOpen$delegate = mutableState3;
        this.$scope = coroutineScope;
        this.$runtime = callRuntime;
        this.$failureText = str2;
        this.$startStandby = function0;
        this.$onInstructions = function1;
        this.$taskDraft = callTaskDraft;
        this.$voiceSummary = str3;
        this.$onVoiceProfiles = function2;
        this.$initialHistoryCallId = str4;
        this.$feedback$delegate = mutableState4;
        this.$lastActionWasLockedDial$delegate = mutableState5;
        this.$state$delegate = state;
        this.$config$delegate = state2;
        this.$settingsBusy$delegate = mutableState6;
        this.$controlBusy$delegate = mutableState7;
        this.$busy$delegate = mutableState8;
        this.$canConfigure = z4;
        this.$lastAction$delegate = mutableIntState5;
        this.$history$delegate = state3;
        this.$pendingReuse$delegate = mutableState9;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) throws IOException {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$31$lambda$9$lambda$8(CoroutineScope coroutineScope, CallDeviceControls callDeviceControls, Function0 function0, String str, MutableState mutableState, CallRuntime callRuntime, MutableState mutableState2, boolean z) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$2$6$1$1(z, callDeviceControls, function0, str, mutableState, callRuntime, mutableState2, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$31$lambda$11$lambda$10(MutableState mutableState) {
        mutableState.setValue(CallDialog.Rules);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$31$lambda$13$lambda$12(MutableState mutableState) {
        mutableState.setValue(CallDialog.Bypass);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$31$lambda$5$lambda$4(MutableState mutableState) {
        mutableState.setValue(CallDialog.Profile);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$31$lambda$15$lambda$14(CallRuntime callRuntime, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableIntState mutableIntState, MutableState mutableState3, MutableState mutableState4, String str) {
        CallSettingsScreenKt.CallSettingsWorkspace$perform$default(coroutineScope, mutableState, mutableState2, mutableIntState, mutableState3, mutableState4, str, true, false, new CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$2$9$1$1(callRuntime, null), 256, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$31$lambda$18$lambda$17(CallRuntime callRuntime, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableIntState mutableIntState, MutableState mutableState3, MutableState mutableState4, String str, CallTaskSubmission submission) {
        Intrinsics.checkNotNullParameter(submission, "submission");
        CallSettingsScreenKt.CallSettingsWorkspace$perform$default(coroutineScope, mutableState, mutableState2, mutableIntState, mutableState3, mutableState4, str, false, false, new CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$2$11$1$1(callRuntime, submission, null), 384, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$31$lambda$21$lambda$20(CallRuntime callRuntime, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableIntState mutableIntState, MutableState mutableState3, MutableState mutableState4, String str, CallTaskSubmission submission) {
        Intrinsics.checkNotNullParameter(submission, "submission");
        CallSettingsScreenKt.CallSettingsWorkspace$perform$default(coroutineScope, mutableState, mutableState2, mutableIntState, mutableState3, mutableState4, str, false, false, new CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$2$13$1$1(callRuntime, submission, null), 384, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$31$lambda$23$lambda$22(CallRuntime callRuntime, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableIntState mutableIntState, MutableState mutableState3, MutableState mutableState4, String str, CallTaskSubmission submission) {
        Intrinsics.checkNotNullParameter(submission, "submission");
        CallSettingsScreenKt.CallSettingsWorkspace$perform$default(coroutineScope, mutableState, mutableState2, mutableIntState, mutableState3, mutableState4, str, false, true, new CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$2$14$1$1(callRuntime, submission, null), 128, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$31$lambda$30$lambda$29(CallTaskDraft callTaskDraft, MutableState mutableState, MutableState mutableState2, MutableIntState mutableIntState, String number, CallTaskBrief brief) {
        Intrinsics.checkNotNullParameter(number, "number");
        Intrinsics.checkNotNullParameter(brief, "brief");
        if (!callTaskDraft.getHasContent()) {
            CallSettingsScreenKt.CallSettingsWorkspace$reuse(callTaskDraft, mutableState2, mutableIntState, number, brief);
        } else {
            mutableState.setValue(TuplesKt.to(number, brief));
        }
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v24 ??, still in use, count: 1, list:
          (r2v24 ?? I:java.lang.Object) from 0x06dd: INVOKE (r48v0 ?? I:androidx.compose.runtime.Composer), (r2v24 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:927)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public final void invoke(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v24 ??, still in use, count: 1, list:
          (r2v24 ?? I:java.lang.Object) from 0x06dd: INVOKE (r48v0 ?? I:androidx.compose.runtime.Composer), (r2v24 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:927)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r48v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */
}
