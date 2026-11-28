package com.wangzan101.mika.selfcheck;

import com.wangzan101.mika.cap.phone.display.AgentDisplay;
import com.wangzan101.mika.shell.IMikaShell;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AndroidSelfCheck.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$actions$gone$3", f = "AndroidSelfCheck.kt", i = {}, l = {525}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSelfCheck$actions$gone$3 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ AgentDisplay $d;
    final /* synthetic */ IMikaShell $sh;
    int label;
    final /* synthetic */ AndroidSelfCheck this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSelfCheck$actions$gone$3(AndroidSelfCheck androidSelfCheck, IMikaShell iMikaShell, AgentDisplay agentDisplay, Continuation<? super AndroidSelfCheck$actions$gone$3> continuation) {
        super(1, continuation);
        this.this$0 = androidSelfCheck;
        this.$sh = iMikaShell;
        this.$d = agentDisplay;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AndroidSelfCheck$actions$gone$3(this.this$0, this.$sh, this.$d, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((AndroidSelfCheck$actions$gone$3) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$actions$gone$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$actions$gone$3$1", f = "AndroidSelfCheck.kt", i = {}, l = {525}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ AgentDisplay $d;
        final /* synthetic */ IMikaShell $sh;
        int label;
        final /* synthetic */ AndroidSelfCheck this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AndroidSelfCheck androidSelfCheck, IMikaShell iMikaShell, AgentDisplay agentDisplay, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.this$0 = androidSelfCheck;
            this.$sh = iMikaShell;
            this.$d = agentDisplay;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$sh, this.$d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$actions$gone$3$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AndroidSelfCheck.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$actions$gone$3$1$1", f = "AndroidSelfCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C02261 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            final /* synthetic */ AgentDisplay $d;
            final /* synthetic */ IMikaShell $sh;
            int label;
            final /* synthetic */ AndroidSelfCheck this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02261(AndroidSelfCheck androidSelfCheck, IMikaShell iMikaShell, AgentDisplay agentDisplay, Continuation<? super C02261> continuation) {
                super(2, continuation);
                this.this$0 = androidSelfCheck;
                this.$sh = iMikaShell;
                this.$d = agentDisplay;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02261(this.this$0, this.$sh, this.$d, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                return ((C02261) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(!this.this$0.isTestPageOnTop(this.$sh, this.$d.getDisplayId()));
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new C02261(this.this$0, this.$sh, this.$d, null), this);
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

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = AndroidSelfCheck.poll$default(this.this$0, 0L, new AnonymousClass1(this.this$0, this.$sh, this.$d, null), this, 1, null);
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
