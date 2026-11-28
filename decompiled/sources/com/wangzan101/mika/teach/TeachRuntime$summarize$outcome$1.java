package com.wangzan101.mika.teach;

import com.wangzan101.mika.core.learn.teach.TeachDraft;
import com.wangzan101.mika.core.learn.teach.TeachRoute;
import com.wangzan101.mika.core.learn.teach.TeachSession;
import com.wangzan101.mika.core.learn.teach.TeachSummary;
import com.wangzan101.mika.ui.NavAnim;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TeachRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/learn/teach/TeachSummary$Outcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.teach.TeachRuntime$summarize$outcome$1", f = "TeachRuntime.kt", i = {}, l = {NavAnim.MS}, m = "invokeSuspend", n = {}, s = {})
final class TeachRuntime$summarize$outcome$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TeachSummary.Outcome>, Object> {
    final /* synthetic */ TeachRoute $route;
    final /* synthetic */ TeachSession $snapshot;
    int label;
    final /* synthetic */ TeachRuntime this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TeachRuntime$summarize$outcome$1(TeachRuntime teachRuntime, TeachSession teachSession, TeachRoute teachRoute, Continuation<? super TeachRuntime$summarize$outcome$1> continuation) {
        super(2, continuation);
        this.this$0 = teachRuntime;
        this.$snapshot = teachSession;
        this.$route = teachRoute;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TeachRuntime$summarize$outcome$1(this.this$0, this.$snapshot, this.$route, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TeachSummary.Outcome> continuation) {
        return ((TeachRuntime$summarize$outcome$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TeachSummary teachSummary = TeachSummary.INSTANCE;
            final TeachRuntime teachRuntime = this.this$0;
            final TeachSession teachSession = this.$snapshot;
            Function0<Boolean> function0 = new Function0() { // from class: com.wangzan101.mika.teach.TeachRuntime$summarize$outcome$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(TeachRuntime.access$isCurrent(teachRuntime, teachSession));
                }
            };
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$snapshot, this.$route, null);
            final TeachRuntime teachRuntime2 = this.this$0;
            final TeachSession teachSession2 = this.$snapshot;
            final TeachRoute teachRoute = this.$route;
            this.label = 1;
            obj = teachSummary.run(function0, anonymousClass2, new Function2() { // from class: com.wangzan101.mika.teach.TeachRuntime$summarize$outcome$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return Boolean.valueOf(TeachRuntime.access$commitDraft(teachRuntime2, teachSession2, teachRoute, (String) obj2, (TeachDraft.Result) obj3));
                }
            }, new AnonymousClass4(this.this$0), this);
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

    /* JADX INFO: renamed from: com.wangzan101.mika.teach.TeachRuntime$summarize$outcome$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: TeachRuntime.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/learn/teach/TeachDraft$Result;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.teach.TeachRuntime$summarize$outcome$1$2", f = "TeachRuntime.kt", i = {}, l = {282}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super TeachDraft.Result>, Object> {
        final /* synthetic */ TeachRoute $route;
        final /* synthetic */ TeachSession $snapshot;
        int label;
        final /* synthetic */ TeachRuntime this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(TeachRuntime teachRuntime, TeachSession teachSession, TeachRoute teachRoute, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.this$0 = teachRuntime;
            this.$snapshot = teachSession;
            this.$route = teachRoute;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$snapshot, this.$route, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super TeachDraft.Result> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TeachRuntime teachRuntime = this.this$0;
                this.label = 1;
                obj = teachRuntime.build(this.$snapshot, this.$route, teachRuntime.model(), this);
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

    /* JADX INFO: renamed from: com.wangzan101.mika.teach.TeachRuntime$summarize$outcome$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: TeachRuntime.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function0<String> {
        AnonymousClass4(Object obj) {
            super(0, obj, TeachRuntime.class, "newId", "newId()Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return ((TeachRuntime) this.receiver).newId();
        }
    }
}
