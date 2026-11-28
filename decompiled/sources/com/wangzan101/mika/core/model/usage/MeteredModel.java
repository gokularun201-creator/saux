package com.wangzan101.mika.core.model.usage;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.model.Capabilities;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.ModelReply;
import com.wangzan101.mika.core.model.ToolSpec;
import com.wangzan101.mika.core.model.Usage;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.time.Instant;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: MeteredModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0012\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b\u0012\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0004\b\r\u0010\u000eJ2\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00182\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001fH\u0096@¢\u0006\u0002\u0010#JP\u0010$\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00182\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001f2\u001c\u0010%\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0&\u0012\u0006\u0012\u0004\u0018\u00010'0\bH\u0084@¢\u0006\u0002\u0010(J.\u0010)\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u000100H\u0002R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\u00020\u0004X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u0006X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u00061"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/MeteredModel;", "Lcom/wangzan101/mika/core/model/ChatModel;", "inner", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/core/model/usage/UsageSource;", "sink", "Lcom/wangzan101/mika/core/model/usage/UsageSink;", "beforeCall", "Lkotlin/Function1;", "", "beforeRetry", "Lkotlin/Function2;", "", "<init>", "(Lcom/wangzan101/mika/core/model/ChatModel;Lcom/wangzan101/mika/core/model/usage/UsageSource;Lcom/wangzan101/mika/core/model/usage/UsageSink;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "getSource", "()Lcom/wangzan101/mika/core/model/usage/UsageSource;", "getSink", "()Lcom/wangzan101/mika/core/model/usage/UsageSink;", "capabilities", "Lcom/wangzan101/mika/core/model/Capabilities;", "getCapabilities", "()Lcom/wangzan101/mika/core/model/Capabilities;", "name", "", "getName", "()Ljava/lang/String;", "complete", "Lcom/wangzan101/mika/core/model/ModelReply;", "system", "messages", "", "Lcom/wangzan101/mika/core/model/Message;", "tools", "Lcom/wangzan101/mika/core/model/ToolSpec;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "counted", NotificationCompat.CATEGORY_CALL, "Lkotlin/coroutines/Continuation;", "", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AppsAfterTask.KEY_NOTE, "usage", "Lcom/wangzan101/mika/core/model/Usage;", "tally", "Lcom/wangzan101/mika/core/model/usage/RunUsageTally;", "httpAttempts", "startedAt", "Ljava/time/Instant;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
class MeteredModel implements ChatModel {
    private final Function1<UsageSource, Unit> beforeCall;
    private final Function2<UsageSource, Integer, Unit> beforeRetry;
    private final ChatModel inner;
    private final UsageSink sink;
    private final UsageSource source;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.usage.MeteredModel$counted$1, reason: invalid class name */
    /* JADX INFO: compiled from: MeteredModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.usage.MeteredModel", f = "MeteredModel.kt", i = {0, 0, 0, 0}, l = {91}, m = "counted", n = {"tally", TaskService.EXTRA_CONVERSATION, "attempts", "startedAt"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MeteredModel.this.counted(null, null, null, null, this);
        }
    }

    @Override // com.wangzan101.mika.core.model.ChatModel
    public Object complete(String str, List<Message> list, List<ToolSpec> list2, Continuation<? super ModelReply> continuation) {
        return complete$suspendImpl(this, str, list, list2, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MeteredModel(ChatModel inner, UsageSource source, UsageSink sink, Function1<? super UsageSource, Unit> beforeCall, Function2<? super UsageSource, ? super Integer, Unit> beforeRetry) {
        Intrinsics.checkNotNullParameter(inner, "inner");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(beforeCall, "beforeCall");
        Intrinsics.checkNotNullParameter(beforeRetry, "beforeRetry");
        this.inner = inner;
        this.source = source;
        this.sink = sink;
        this.beforeCall = beforeCall;
        this.beforeRetry = beforeRetry;
    }

    protected final UsageSource getSource() {
        return this.source;
    }

    protected final UsageSink getSink() {
        return this.sink;
    }

    @Override // com.wangzan101.mika.core.model.ChatModel
    public Capabilities getCapabilities() {
        return this.inner.getCapabilities();
    }

    @Override // com.wangzan101.mika.core.model.ChatModel
    public String getName() {
        return this.inner.getName();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.usage.MeteredModel$complete$2, reason: invalid class name */
    /* JADX INFO: compiled from: MeteredModel.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/ModelReply;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.usage.MeteredModel$complete$2", f = "MeteredModel.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super ModelReply>, Object> {
        final /* synthetic */ List<Message> $messages;
        final /* synthetic */ String $system;
        final /* synthetic */ List<ToolSpec> $tools;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, List<Message> list, List<ToolSpec> list2, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$system = str;
            this.$messages = list;
            this.$tools = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MeteredModel.this.new AnonymousClass2(this.$system, this.$messages, this.$tools, continuation);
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
                obj = MeteredModel.this.inner.complete(this.$system, this.$messages, this.$tools, this);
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

    static /* synthetic */ Object complete$suspendImpl(MeteredModel meteredModel, String str, List<Message> list, List<ToolSpec> list2, Continuation<? super ModelReply> continuation) {
        return meteredModel.counted(str, list, list2, meteredModel.new AnonymousClass2(str, list, list2, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0137 A[Catch: all -> 0x0146, TryCatch #1 {all -> 0x0146, blocks: (B:53:0x0133, B:55:0x0137, B:57:0x0142), top: B:65:0x0133 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0141  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    protected final Object counted(String str, List<Message> list, List<ToolSpec> list2, Function1<? super Continuation<? super ModelReply>, ? extends Object> function1, Continuation<? super ModelReply> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        RunUsageTally runUsageTally;
        ConversationMeter conversationMeter;
        ModelHttpAttempts modelHttpAttempts;
        Instant instant;
        Unit unit;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objWithContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        Unit unit2 = null;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineContext context = anonymousClass1.getContext();
            RunUsageTally runUsageTally2 = (RunUsageTally) context.get(RunUsageTally.INSTANCE);
            ConversationMeter conversationMeter2 = (ConversationMeter) context.get(ConversationMeter.INSTANCE);
            if (runUsageTally2 != null) {
                runUsageTally2.checkBudget();
            }
            this.beforeCall.invoke(this.source);
            ConversationMeter.MainRequest mainRequest = (ConversationMeter.MainRequest) context.get(ConversationMeter.MainRequest.INSTANCE);
            Integer numBoxInt = mainRequest != null ? Boxing.boxInt(mainRequest.getStep()) : null;
            if (numBoxInt != null && conversationMeter2 != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    MeteredModel meteredModel = this;
                    conversationMeter2.request(RequestComposition.INSTANCE.estimate(getName(), numBoxInt.intValue(), getCapabilities().getContextTokens(), str, list2, list));
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
            }
            ModelHttpAttempts modelHttpAttempts2 = new ModelHttpAttempts(new Function1() { // from class: com.wangzan101.mika.core.model.usage.MeteredModel$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MeteredModel.counted$lambda$1(this.f$0, ((Integer) obj).intValue());
                }
            });
            Instant instantNow = (runUsageTally2 == null || runUsageTally2.getDeepSeekCost() == null) ? null : Instant.now();
            try {
                MeteredModel$counted$reply$1 meteredModel$counted$reply$1 = new MeteredModel$counted$reply$1(function1, null);
                anonymousClass1.L$0 = runUsageTally2;
                anonymousClass1.L$1 = conversationMeter2;
                anonymousClass1.L$2 = modelHttpAttempts2;
                anonymousClass1.L$3 = instantNow;
                anonymousClass1.label = 1;
                objWithContext = BuildersKt.withContext(modelHttpAttempts2, meteredModel$counted$reply$1, anonymousClass1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                runUsageTally = runUsageTally2;
                conversationMeter = conversationMeter2;
                modelHttpAttempts = modelHttpAttempts2;
                instant = instantNow;
            } catch (Throwable th2) {
                th = th2;
                runUsageTally = runUsageTally2;
                conversationMeter = conversationMeter2;
                modelHttpAttempts = modelHttpAttempts2;
                instant = instantNow;
                Throwable th3 = th;
                Result.Companion companion3 = Result.INSTANCE;
                if (conversationMeter != null) {
                    conversationMeter.record(null, modelHttpAttempts.getStarted());
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m9749constructorimpl(unit);
                note(null, runUsageTally, modelHttpAttempts.getStarted(), instant);
                throw th3;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            instant = (Instant) anonymousClass1.L$3;
            modelHttpAttempts = (ModelHttpAttempts) anonymousClass1.L$2;
            conversationMeter = (ConversationMeter) anonymousClass1.L$1;
            runUsageTally = (RunUsageTally) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(objWithContext);
            } catch (Throwable th4) {
                th = th4;
                Throwable th5 = th;
                try {
                    Result.Companion companion4 = Result.INSTANCE;
                    if (conversationMeter != null) {
                        conversationMeter.record(null, modelHttpAttempts.getStarted());
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m9749constructorimpl(unit);
                } catch (Throwable th6) {
                    Result.Companion companion5 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th6));
                }
                note(null, runUsageTally, modelHttpAttempts.getStarted(), instant);
                throw th5;
            }
        }
        ModelReply modelReply = (ModelReply) objWithContext;
        try {
            Result.Companion companion6 = Result.INSTANCE;
            MeteredModel meteredModel2 = this;
            if (conversationMeter != null) {
                conversationMeter.record(modelReply.getUsage(), modelHttpAttempts.getStarted());
                unit2 = Unit.INSTANCE;
            }
            Result.m9749constructorimpl(unit2);
        } catch (Throwable th7) {
            Result.Companion companion7 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th7));
        }
        note(modelReply.getUsage(), runUsageTally, modelHttpAttempts.getStarted(), instant);
        return modelReply;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit counted$lambda$1(MeteredModel meteredModel, int i) {
        meteredModel.beforeRetry.invoke(meteredModel.source, Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    private final void note(Usage usage, RunUsageTally tally, int httpAttempts, Instant startedAt) {
        DeepSeekRunCost deepSeekCost;
        try {
            Result.Companion companion = Result.INSTANCE;
            MeteredModel meteredModel = this;
            this.sink.record(this.source, usage, httpAttempts);
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (tally != null) {
            tally.add(usage, httpAttempts);
        }
        if (startedAt == null || tally == null || (deepSeekCost = tally.getDeepSeekCost()) == null) {
            return;
        }
        String model = this.source.getModel();
        if (!this.source.getDeepSeekDirect()) {
            model = null;
        }
        deepSeekCost.add$core(model, startedAt, usage, httpAttempts);
    }
}
