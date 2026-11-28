package com.wangzan101.mika.core.model.usage;

import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.ModelReply;
import com.wangzan101.mika.core.model.StreamingChatModel;
import com.wangzan101.mika.core.model.ToolSpec;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeteredModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\f¢\u0006\u0004\b\u000e\u0010\u000fJF\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00152\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n0\tH\u0096@¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0003\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/MeteredStreamingModel;", "Lcom/wangzan101/mika/core/model/usage/MeteredModel;", "Lcom/wangzan101/mika/core/model/StreamingChatModel;", "inner", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/core/model/usage/UsageSource;", "sink", "Lcom/wangzan101/mika/core/model/usage/UsageSink;", "beforeCall", "Lkotlin/Function1;", "", "beforeRetry", "Lkotlin/Function2;", "", "<init>", "(Lcom/wangzan101/mika/core/model/StreamingChatModel;Lcom/wangzan101/mika/core/model/usage/UsageSource;Lcom/wangzan101/mika/core/model/usage/UsageSink;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "completeStreaming", "Lcom/wangzan101/mika/core/model/ModelReply;", "system", "", "messages", "", "Lcom/wangzan101/mika/core/model/Message;", "tools", "Lcom/wangzan101/mika/core/model/ToolSpec;", "onText", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
final class MeteredStreamingModel extends MeteredModel implements StreamingChatModel {
    private final StreamingChatModel inner;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MeteredStreamingModel(StreamingChatModel inner, UsageSource source, UsageSink sink, Function1<? super UsageSource, Unit> beforeCall, Function2<? super UsageSource, ? super Integer, Unit> beforeRetry) {
        super(inner, source, sink, beforeCall, beforeRetry);
        Intrinsics.checkNotNullParameter(inner, "inner");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(beforeCall, "beforeCall");
        Intrinsics.checkNotNullParameter(beforeRetry, "beforeRetry");
        this.inner = inner;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.usage.MeteredStreamingModel$completeStreaming$2, reason: invalid class name */
    /* JADX INFO: compiled from: MeteredModel.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/ModelReply;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.usage.MeteredStreamingModel$completeStreaming$2", f = "MeteredModel.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super ModelReply>, Object> {
        final /* synthetic */ List<Message> $messages;
        final /* synthetic */ Function1<String, Unit> $onText;
        final /* synthetic */ String $system;
        final /* synthetic */ List<ToolSpec> $tools;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(String str, List<Message> list, List<ToolSpec> list2, Function1<? super String, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$system = str;
            this.$messages = list;
            this.$tools = list2;
            this.$onText = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MeteredStreamingModel.this.new AnonymousClass2(this.$system, this.$messages, this.$tools, this.$onText, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ModelReply> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = MeteredStreamingModel.this.inner.completeStreaming(this.$system, this.$messages, this.$tools, this.$onText, this);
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

    @Override // com.wangzan101.mika.core.model.StreamingChatModel
    public Object completeStreaming(String str, List<Message> list, List<ToolSpec> list2, Function1<? super String, Unit> function1, Continuation<? super ModelReply> continuation) {
        return counted(str, list, list2, new AnonymousClass2(str, list, list2, function1, null), continuation);
    }
}
