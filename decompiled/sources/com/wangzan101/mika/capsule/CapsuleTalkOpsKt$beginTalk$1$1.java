package com.wangzan101.mika.capsule;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: CapsuleTalkOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleTalkOpsKt$beginTalk$1$1", f = "CapsuleTalkOps.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
final class CapsuleTalkOpsKt$beginTalk$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Deferred<CardView.Chat> $it;
    final /* synthetic */ CapsuleController $this_beginTalk;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CapsuleTalkOpsKt$beginTalk$1$1(Deferred<CardView.Chat> deferred, CapsuleController capsuleController, Continuation<? super CapsuleTalkOpsKt$beginTalk$1$1> continuation) {
        super(2, continuation);
        this.$it = deferred;
        this.$this_beginTalk = capsuleController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CapsuleTalkOpsKt$beginTalk$1$1(this.$it, this.$this_beginTalk, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CapsuleTalkOpsKt$beginTalk$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.$it.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        CardView.Chat chat = (CardView.Chat) obj;
        if (this.$this_beginTalk.getTalk().getActive() && this.$this_beginTalk.getTalkIdle$app_release() == this.$it) {
            this.$this_beginTalk.getTalk().setTitle(CapsuleVoice.INSTANCE.title(CapsuleCards.of$default(CapsuleCards.INSTANCE, this.$this_beginTalk.getModel().cardRuns(), this.$this_beginTalk.getFollow(), chat, null, 8, null)));
        }
        return Unit.INSTANCE;
    }
}
