package com.wangzan101.mika.cap.sandbox;

import android.os.CancellationSignal;
import com.wangzan101.mika.core.workspace.DeviceFileSearchQuery;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: GrantedFolderFiles.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.GrantedFolderFiles$search$2$timer$1", f = "GrantedFolderFiles.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, s = {})
final class GrantedFolderFiles$search$2$timer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DeviceFileSearchQuery $query;
    final /* synthetic */ CancellationSignal $signal;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrantedFolderFiles$search$2$timer$1(DeviceFileSearchQuery deviceFileSearchQuery, CancellationSignal cancellationSignal, Continuation<? super GrantedFolderFiles$search$2$timer$1> continuation) {
        super(2, continuation);
        this.$query = deviceFileSearchQuery;
        this.$signal = cancellationSignal;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrantedFolderFiles$search$2$timer$1(this.$query, this.$signal, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GrantedFolderFiles$search$2$timer$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(this.$query.getTimeoutMs(), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$signal.cancel();
        return Unit.INSTANCE;
    }
}
