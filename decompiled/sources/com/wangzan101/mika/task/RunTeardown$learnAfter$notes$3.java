package com.wangzan101.mika.task;

import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.record.RunStore;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: RunTeardown.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/run/record/RunEvent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunTeardown$learnAfter$notes$3", f = "RunTeardown.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, s = {})
final class RunTeardown$learnAfter$notes$3 extends SuspendLambda implements Function1<Continuation<? super List<? extends RunEvent>>, Object> {
    final /* synthetic */ LearnKit $k;
    final /* synthetic */ String $runId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunTeardown$learnAfter$notes$3(String str, LearnKit learnKit, Continuation<? super RunTeardown$learnAfter$notes$3> continuation) {
        super(1, continuation);
        this.$runId = str;
        this.$k = learnKit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RunTeardown$learnAfter$notes$3(this.$runId, this.$k, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super List<? extends RunEvent>> continuation) {
        return ((RunTeardown$learnAfter$notes$3) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunTeardown$learnAfter$notes$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: RunTeardown.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunTeardown$learnAfter$notes$3$1", f = "RunTeardown.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends RunEvent>>, Object> {
        final /* synthetic */ LearnKit $k;
        final /* synthetic */ String $runId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, LearnKit learnKit, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$runId = str;
            this.$k = learnKit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$runId, this.$k, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends RunEvent>> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            RunStore runStore;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$runId;
            List<RunEvent> listEvents = null;
            if (str != null && (runStore = this.$k.getRunStore()) != null) {
                listEvents = runStore.events(str);
            }
            return listEvents == null ? CollectionsKt.emptyList() : listEvents;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$runId, this.$k, null), this);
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
