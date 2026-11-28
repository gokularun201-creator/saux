package com.wangzan101.mika.voice.model.adapters;

import com.wangzan101.mika.calls.VolcRealtimeEvent;
import com.wangzan101.mika.voice.model.VoiceModelError;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: RealtimeAdapters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "error", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.model.adapters.CategorizedRealtimeSession$events$2", f = "RealtimeAdapters.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CategorizedRealtimeSession$events$2 extends SuspendLambda implements Function3<FlowCollector<? super VolcRealtimeEvent>, Throwable, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;

    CategorizedRealtimeSession$events$2(Continuation<? super CategorizedRealtimeSession$events$2> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super VolcRealtimeEvent> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        CategorizedRealtimeSession$events$2 categorizedRealtimeSession$events$2 = new CategorizedRealtimeSession$events$2(continuation);
        categorizedRealtimeSession$events$2.L$0 = th;
        return categorizedRealtimeSession$events$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Throwable th = (Throwable) this.L$0;
        if (th instanceof CancellationException) {
            throw th;
        }
        throw VoiceModelError.INSTANCE.from(th);
    }
}
