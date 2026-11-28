package com.wangzan101.mika;

import com.wangzan101.mika.core.run.ChannelPeer;
import com.wangzan101.mika.core.run.Delivery;
import com.wangzan101.mika.core.run.SendOutcome;
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: MikaApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/run/SendOutcome;", "<unused var>", "Lcom/wangzan101/mika/core/run/ChannelPeer;", "delivery", "Lcom/wangzan101/mika/core/run/Delivery;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.MikaApp$runRecovery$2$localChannel$1", f = "MikaApp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MikaApp$runRecovery$2$localChannel$1 extends SuspendLambda implements Function3<ChannelPeer, Delivery, Continuation<? super SendOutcome>, Object> {
    final /* synthetic */ MikaApp $app;
    final /* synthetic */ boolean $scheduled;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MikaApp$runRecovery$2$localChannel$1(MikaApp mikaApp, boolean z, Continuation<? super MikaApp$runRecovery$2$localChannel$1> continuation) {
        super(3, continuation);
        this.$app = mikaApp;
        this.$scheduled = z;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(ChannelPeer channelPeer, Delivery delivery, Continuation<? super SendOutcome> continuation) {
        MikaApp$runRecovery$2$localChannel$1 mikaApp$runRecovery$2$localChannel$1 = new MikaApp$runRecovery$2$localChannel$1(this.$app, this.$scheduled, continuation);
        mikaApp$runRecovery$2$localChannel$1.L$0 = delivery;
        return mikaApp$runRecovery$2$localChannel$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Delivery delivery = (Delivery) this.L$0;
        TaskService.INSTANCE.ensureChannels$app_release(this.$app);
        return TaskService.Companion.notifyDelivery$app_release$default(TaskService.INSTANCE, this.$app, delivery, TaskService.INSTANCE.nextResultId$app_release(), this.$scheduled, false, 16, null);
    }
}
