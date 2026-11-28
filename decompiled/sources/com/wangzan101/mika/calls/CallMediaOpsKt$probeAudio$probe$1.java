package com.wangzan101.mika.calls;

import android.os.Bundle;
import com.wangzan101.mika.shell.IMikaShell;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CallMediaOps.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/os/Bundle;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.CallMediaOpsKt$probeAudio$probe$1", f = "CallMediaOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CallMediaOpsKt$probeAudio$probe$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bundle>, Object> {
    final /* synthetic */ IMikaShell $helper;
    final /* synthetic */ CallAudioMode $mode;
    final /* synthetic */ CallRuntime $this_probeAudio;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallMediaOpsKt$probeAudio$probe$1(IMikaShell iMikaShell, CallRuntime callRuntime, CallAudioMode callAudioMode, Continuation<? super CallMediaOpsKt$probeAudio$probe$1> continuation) {
        super(2, continuation);
        this.$helper = iMikaShell;
        this.$this_probeAudio = callRuntime;
        this.$mode = callAudioMode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CallMediaOpsKt$probeAudio$probe$1 callMediaOpsKt$probeAudio$probe$1 = new CallMediaOpsKt$probeAudio$probe$1(this.$helper, this.$this_probeAudio, this.$mode, continuation);
        callMediaOpsKt$probeAudio$probe$1.L$0 = obj;
        return callMediaOpsKt$probeAudio$probe$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bundle> continuation) {
        return ((CallMediaOpsKt$probeAudio$probe$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM9749constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        IMikaShell iMikaShell = this.$helper;
        CallRuntime callRuntime = this.$this_probeAudio;
        CallAudioMode callAudioMode = this.$mode;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(iMikaShell.probeCallAudio(callRuntime.getWire$app_release(callAudioMode)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            return null;
        }
        return objM9749constructorimpl;
    }
}
