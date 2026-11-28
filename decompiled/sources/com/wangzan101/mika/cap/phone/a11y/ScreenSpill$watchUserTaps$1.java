package com.wangzan101.mika.cap.phone.a11y;

import android.os.SystemClock;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: ScreenSpill.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenSpill$watchUserTaps$1", f = "ScreenSpill.kt", i = {0}, l = {112}, m = "invokeSuspend", n = {"collecting"}, s = {"L$0"})
final class ScreenSpill$watchUserTaps$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ScreenSpill this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScreenSpill$watchUserTaps$1(ScreenSpill screenSpill, Continuation<? super ScreenSpill$watchUserTaps$1> continuation) {
        super(2, continuation);
        this.this$0 = screenSpill;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ScreenSpill$watchUserTaps$1 screenSpill$watchUserTaps$1 = new ScreenSpill$watchUserTaps$1(this.this$0, continuation);
        screenSpill$watchUserTaps$1.L$0 = obj;
        return screenSpill$watchUserTaps$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ScreenSpill$watchUserTaps$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Job jobLaunch$default;
        long tapWatchUntil;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            jobLaunch$default = BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.L$0, null, CoroutineStart.UNDISPATCHED, new ScreenSpill$watchUserTaps$1$collecting$1(this.this$0, null), 1, null);
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jobLaunch$default = (Job) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        do {
            tapWatchUntil = this.this$0.getTapWatchUntil() - SystemClock.uptimeMillis();
            if (tapWatchUntil <= 0) {
                Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
                return Unit.INSTANCE;
            }
            this.L$0 = jobLaunch$default;
            this.label = 1;
        } while (DelayKt.delay(tapWatchUntil, this) != coroutine_suspended);
        return coroutine_suspended;
    }
}
