package com.wangzan101.mika.proactive;

import com.wangzan101.mika.core.proactive.DigestNote;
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

/* JADX INFO: compiled from: ProactiveRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/proactive/RawNotices;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$learnRaw$2", f = "ProactiveRuntime.kt", i = {}, l = {386}, m = "invokeSuspend", n = {}, s = {})
final class ProactiveRuntime$learnRaw$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RawNotices>, Object> {
    final /* synthetic */ DigestNote $note;
    int label;
    final /* synthetic */ ProactiveRuntime this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProactiveRuntime$learnRaw$2(ProactiveRuntime proactiveRuntime, DigestNote digestNote, Continuation<? super ProactiveRuntime$learnRaw$2> continuation) {
        super(2, continuation);
        this.this$0 = proactiveRuntime;
        this.$note = digestNote;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProactiveRuntime$learnRaw$2(this.this$0, this.$note, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RawNotices> continuation) {
        return ((ProactiveRuntime$learnRaw$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$learnRaw$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProactiveRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/proactive/RawNotices;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$learnRaw$2$1", f = "ProactiveRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RawNotices>, Object> {
        final /* synthetic */ DigestNote $note;
        int label;
        final /* synthetic */ ProactiveRuntime this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ProactiveRuntime proactiveRuntime, DigestNote digestNote, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = proactiveRuntime;
            this.$note = digestNote;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$note, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RawNotices> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return LearnJournalOpsKt.rawFor(this.this$0.learn, this.$note);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt__Builders_commonKt.async$default(this.this$0.scope, null, null, new AnonymousClass1(this.this$0, this.$note, null), 3, null).await(this);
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
