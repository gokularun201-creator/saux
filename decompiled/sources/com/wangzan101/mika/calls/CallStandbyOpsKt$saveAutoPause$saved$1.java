package com.wangzan101.mika.calls;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CallStandbyOps.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.CallStandbyOpsKt$saveAutoPause$saved$1", f = "CallStandbyOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CallStandbyOpsKt$saveAutoPause$saved$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ CallRuntime $this_saveAutoPause;
    final /* synthetic */ Long $until;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallStandbyOpsKt$saveAutoPause$saved$1(CallRuntime callRuntime, Long l, Continuation<? super CallStandbyOpsKt$saveAutoPause$saved$1> continuation) {
        super(2, continuation);
        this.$this_saveAutoPause = callRuntime;
        this.$until = l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CallStandbyOpsKt$saveAutoPause$saved$1 callStandbyOpsKt$saveAutoPause$saved$1 = new CallStandbyOpsKt$saveAutoPause$saved$1(this.$this_saveAutoPause, this.$until, continuation);
        callStandbyOpsKt$saveAutoPause$saved$1.L$0 = obj;
        return callStandbyOpsKt$saveAutoPause$saved$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((CallStandbyOpsKt$saveAutoPause$saved$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM9749constructorimpl;
        CallConfig callConfigSave;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CallRuntime callRuntime = this.$this_saveAutoPause;
        Long l = this.$until;
        try {
            Result.Companion companion = Result.INSTANCE;
            synchronized (callRuntime.getSettings()) {
                CallSettings settings = callRuntime.getSettings();
                CallConfig value = callRuntime.getSettings().getState().getValue();
                callConfigSave = settings.save(value.copy((393215 & 1) != 0 ? value.enabled : false, (393215 & 2) != 0 ? value.autoAnswer : false, (393215 & 4) != 0 ? value.incomingScope : null, (393215 & 8) != 0 ? value.allowedIncomingNumbers : null, (393215 & 16) != 0 ? value.maxCallSeconds : 0, (393215 & 32) != 0 ? value.audioMode : null, (393215 & 64) != 0 ? value.audioVerified : false, (393215 & 128) != 0 ? value.credentialsConfigured : false, (393215 & 256) != 0 ? value.summaryEnabled : false, (393215 & 512) != 0 ? value.greeting : null, (393215 & 1024) != 0 ? value.systemPrompt : null, (393215 & 2048) != 0 ? value.speaker : null, (393215 & 4096) != 0 ? value.autoAnswerDelaySeconds : 0, (393215 & 8192) != 0 ? value.defaultOutgoingSimId : null, (393215 & 16384) != 0 ? value.bypassIncomingNumbers : null, (393215 & 32768) != 0 ? value.autoAnswerPausedUntilMs : l, (393215 & 65536) != 0 ? value.activeVoiceProfileId : null, (393215 & 131072) != 0 ? value.backgroundStandbyAuthorized : false, (393215 & 262144) != 0 ? value.allowedCallTypes : null));
            }
            objM9749constructorimpl = Result.m9749constructorimpl(callConfigSave);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return Boxing.boxBoolean(Result.m9756isSuccessimpl(objM9749constructorimpl));
    }
}
