package com.wangzan101.mika.cap.phone.a11y;

import androidx.exifinterface.media.ExifInterface;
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
import kotlinx.coroutines.Job;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: AndroidScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AndroidScreen$withEventClock$2", f = "AndroidScreen.kt", i = {0}, l = {1040}, m = "invokeSuspend", n = {"job"}, s = {"L$0"})
final class AndroidScreen$withEventClock$2<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
    final /* synthetic */ Function2<AndroidScreen.EventClock, Continuation<? super T>, Object> $block;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AndroidScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AndroidScreen$withEventClock$2(Function2<? super AndroidScreen.EventClock, ? super Continuation<? super T>, ? extends Object> function2, AndroidScreen androidScreen, Continuation<? super AndroidScreen$withEventClock$2> continuation) {
        super(2, continuation);
        this.$block = function2;
        this.this$0 = androidScreen;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AndroidScreen$withEventClock$2 androidScreen$withEventClock$2 = new AndroidScreen$withEventClock$2(this.$block, this.this$0, continuation);
        androidScreen$withEventClock$2.L$0 = obj;
        return androidScreen$withEventClock$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
        return ((AndroidScreen$withEventClock$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Job job;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            job = (Job) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                return obj;
            } catch (Throwable th) {
                th = th;
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        AndroidScreen.EventClock eventClock = new AndroidScreen.EventClock();
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, CoroutineStart.UNDISPATCHED, new AndroidScreen$withEventClock$2$job$1(this.this$0, eventClock, null), 1, null);
        try {
            Function2<AndroidScreen.EventClock, Continuation<? super T>, Object> function2 = this.$block;
            this.L$0 = jobLaunch$default;
            this.label = 1;
            obj = function2.invoke(eventClock, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            job = jobLaunch$default;
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            return obj;
        } catch (Throwable th2) {
            th = th2;
            job = jobLaunch$default;
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            throw th;
        }
    }
}
