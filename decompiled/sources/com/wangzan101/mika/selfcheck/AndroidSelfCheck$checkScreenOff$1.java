package com.wangzan101.mika.selfcheck;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AndroidSelfCheck.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck", f = "AndroidSelfCheck.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11}, l = {178, 204, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 191, 204, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 204, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 204, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 204, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR}, m = "checkScreenOff$app_release", n = {"taskBusy", "report", "displays", "keyguard", "armed", "invalidated", "receiver", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "lock", "stage", "completed", "firstProblem", "finalStage", "registeredReceiver", "registeredListener", "taskBusy", "report", "displays", "keyguard", "armed", "invalidated", "receiver", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "lock", "completed", "firstProblem", "finalStage", "registeredReceiver", "registeredListener", "displays", "receiver", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "lock", "registeredReceiver", "registeredListener", "taskBusy", "report", "displays", "keyguard", "armed", "invalidated", "receiver", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "lock", "stage", "completed", "firstProblem", "finalStage", "registeredReceiver", "registeredListener", "taskBusy", "report", "displays", "keyguard", "armed", "invalidated", "receiver", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "lock", "completed", "firstProblem", "finalStage", "registeredReceiver", "registeredListener", "displays", "receiver", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "lock", "registeredReceiver", "registeredListener", "taskBusy", "report", "displays", "keyguard", "armed", "invalidated", "receiver", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "lock", "completed", "firstProblem", "finalStage", "registeredReceiver", "registeredListener", "displays", "receiver", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "lock", "registeredReceiver", "registeredListener", "taskBusy", "report", "displays", "keyguard", "armed", "invalidated", "receiver", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "lock", "completed", "firstProblem", "finalStage", "registeredReceiver", "registeredListener", "displays", "receiver", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "lock", "registeredReceiver", "registeredListener", "taskBusy", "report", "displays", "keyguard", "armed", "invalidated", "receiver", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "lock", "completed", "firstProblem", "finalStage", "registeredReceiver", "registeredListener", "displays", "receiver", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "lock", "registeredReceiver", "registeredListener"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1"})
final class AndroidSelfCheck$checkScreenOff$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AndroidSelfCheck this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSelfCheck$checkScreenOff$1(AndroidSelfCheck androidSelfCheck, Continuation<? super AndroidSelfCheck$checkScreenOff$1> continuation) {
        super(continuation);
        this.this$0 = androidSelfCheck;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.checkScreenOff$app_release(null, null, this);
    }
}
