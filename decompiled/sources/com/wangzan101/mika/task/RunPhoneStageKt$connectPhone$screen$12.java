package com.wangzan101.mika.task;

import com.wangzan101.mika.core.screen.uistate.AppWait;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: RunPhoneStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u001c\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\tH\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/AppWait;", "pkg", "", "user", "", "timeoutMs", "", "free", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunPhoneStageKt$connectPhone$screen$12", f = "RunPhoneStage.kt", i = {}, l = {182}, m = "invokeSuspend", n = {}, s = {})
final class RunPhoneStageKt$connectPhone$screen$12 extends SuspendLambda implements Function5<String, Integer, Long, Function1<? super Continuation<? super Boolean>, ? extends Object>, Continuation<? super AppWait>, Object> {
    final /* synthetic */ TaskRun $this_connectPhone;
    /* synthetic */ long J$0;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunPhoneStageKt$connectPhone$screen$12(TaskRun taskRun, Continuation<? super RunPhoneStageKt$connectPhone$screen$12> continuation) {
        super(5, continuation);
        this.$this_connectPhone = taskRun;
    }

    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Object invoke(String str, Integer num, Long l, Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Continuation<? super AppWait> continuation) {
        return invoke(str, num, l.longValue(), function1, continuation);
    }

    public final Object invoke(String str, Integer num, long j, Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Continuation<? super AppWait> continuation) {
        RunPhoneStageKt$connectPhone$screen$12 runPhoneStageKt$connectPhone$screen$12 = new RunPhoneStageKt$connectPhone$screen$12(this.$this_connectPhone, continuation);
        runPhoneStageKt$connectPhone$screen$12.L$0 = str;
        runPhoneStageKt$connectPhone$screen$12.L$1 = num;
        runPhoneStageKt$connectPhone$screen$12.J$0 = j;
        runPhoneStageKt$connectPhone$screen$12.L$2 = function1;
        return runPhoneStageKt$connectPhone$screen$12.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunPhoneStageKt$connectPhone$screen$12$1, reason: invalid class name */
    /* JADX INFO: compiled from: RunPhoneStage.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/AppWait;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunPhoneStageKt$connectPhone$screen$12$1", f = "RunPhoneStage.kt", i = {}, l = {182}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super AppWait>, Object> {
        final /* synthetic */ Function1<Continuation<? super Boolean>, Object> $free;
        final /* synthetic */ String $pkg;
        final /* synthetic */ TaskRun $this_connectPhone;
        final /* synthetic */ long $timeoutMs;
        final /* synthetic */ Integer $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(TaskRun taskRun, String str, Integer num, long j, Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$this_connectPhone = taskRun;
            this.$pkg = str;
            this.$user = num;
            this.$timeoutMs = j;
            this.$free = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_connectPhone, this.$pkg, this.$user, this.$timeoutMs, this.$free, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super AppWait> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = this.$this_connectPhone.getService().awaitPackage$app_release(RunPhoneStageKt.connectPhone$claimKey(this.$pkg, this.$user), this.$this_connectPhone.getKey(), this.$timeoutMs, this.$free, this);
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
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            Integer num = (Integer) this.L$1;
            long j = this.J$0;
            Function1 function1 = (Function1) this.L$2;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            obj = this.$this_connectPhone.getPhoneRuntime().waitingForApp(ConfirmationNotifier.INSTANCE.appLabel(this.$this_connectPhone.getService(), str), new AnonymousClass1(this.$this_connectPhone, str, num, j, function1, null), this);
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
