package com.wangzan101.mika.personal;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PersonalRuntime.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/personal/PersonalReplayFrame;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.personal.PersonalRuntime$replayFrames$2", f = "PersonalRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class PersonalRuntime$replayFrames$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends PersonalReplayFrame>>, Object> {
    final /* synthetic */ String $conversationId;
    int label;
    final /* synthetic */ PersonalRuntime this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PersonalRuntime$replayFrames$2(PersonalRuntime personalRuntime, String str, Continuation<? super PersonalRuntime$replayFrames$2> continuation) {
        super(2, continuation);
        this.this$0 = personalRuntime;
        this.$conversationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PersonalRuntime$replayFrames$2(this.this$0, this.$conversationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends PersonalReplayFrame>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<PersonalReplayFrame>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<PersonalReplayFrame>> continuation) {
        return ((PersonalRuntime$replayFrames$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return this.this$0.getReplays().frames(this.$conversationId);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
