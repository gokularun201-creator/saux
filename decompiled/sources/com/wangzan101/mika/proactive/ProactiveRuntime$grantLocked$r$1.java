package com.wangzan101.mika.proactive;

import com.wangzan101.mika.core.device.shell.ShellCommandRunner;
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
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "cmd"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$grantLocked$r$1", f = "ProactiveRuntime.kt", i = {}, l = {257}, m = "invokeSuspend", n = {}, s = {})
final class ProactiveRuntime$grantLocked$r$1 extends SuspendLambda implements Function2<String, Continuation<? super String>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ProactiveRuntime this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProactiveRuntime$grantLocked$r$1(ProactiveRuntime proactiveRuntime, Continuation<? super ProactiveRuntime$grantLocked$r$1> continuation) {
        super(2, continuation);
        this.this$0 = proactiveRuntime;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ProactiveRuntime$grantLocked$r$1 proactiveRuntime$grantLocked$r$1 = new ProactiveRuntime$grantLocked$r$1(this.this$0, continuation);
        proactiveRuntime$grantLocked$r$1.L$0 = obj;
        return proactiveRuntime$grantLocked$r$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super String> continuation) {
        return ((ProactiveRuntime$grantLocked$r$1) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$grantLocked$r$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProactiveRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$grantLocked$r$1$1", f = "ProactiveRuntime.kt", i = {}, l = {257}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $cmd;
        int label;
        final /* synthetic */ ProactiveRuntime this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ProactiveRuntime proactiveRuntime, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = proactiveRuntime;
            this.$cmd = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$cmd, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = ((ShellCommandRunner) this.this$0.shellRunner.invoke()).exec(this.$cmd, this);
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
            String str = (String) this.L$0;
            this.label = 1;
            obj = BuildersKt__Builders_commonKt.async$default(this.this$0.execScope, null, null, new AnonymousClass1(this.this$0, str, null), 3, null).await(this);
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
