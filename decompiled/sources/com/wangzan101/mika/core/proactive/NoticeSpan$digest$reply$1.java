package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.ModelReply;
import com.wangzan101.mika.core.prompt.Prompts;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: NoticeSpan.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/ModelReply;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.proactive.NoticeSpan$digest$reply$1", f = "NoticeSpan.kt", i = {}, l = {34}, m = "invokeSuspend", n = {}, s = {})
final class NoticeSpan$digest$reply$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ModelReply>, Object> {
    final /* synthetic */ SpanKind $kind;
    final /* synthetic */ List<Message> $messages;
    int label;
    final /* synthetic */ NoticeSpan this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NoticeSpan$digest$reply$1(NoticeSpan noticeSpan, SpanKind spanKind, List<Message> list, Continuation<? super NoticeSpan$digest$reply$1> continuation) {
        super(2, continuation);
        this.this$0 = noticeSpan;
        this.$kind = spanKind;
        this.$messages = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NoticeSpan$digest$reply$1(this.this$0, this.$kind, this.$messages, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ModelReply> continuation) {
        return ((NoticeSpan$digest$reply$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.model.complete(Prompts.INSTANCE.role(NoticeSpan.INSTANCE.prompt(this.$kind)), this.$messages, CollectionsKt.emptyList(), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
