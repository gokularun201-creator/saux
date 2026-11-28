package com.wangzan101.mika.cap.phone.setup;

import android.content.ContentResolver;
import com.wangzan101.mika.core.device.shell.RecoveryInputs;
import com.wangzan101.mika.core.device.shell.RecoveryOutcome;
import com.wangzan101.mika.core.device.shell.RecoveryPolicy;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BuiltinShellRecovery.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/device/shell/RecoveryOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$restoreAfterBoot$outcome$1", f = "BuiltinShellRecovery.kt", i = {}, l = {209}, m = "invokeSuspend", n = {}, s = {})
final class BuiltinShellRecovery$restoreAfterBoot$outcome$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RecoveryOutcome>, Object> {
    final /* synthetic */ ContentResolver $cr;
    int label;
    final /* synthetic */ BuiltinShellRecovery this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BuiltinShellRecovery$restoreAfterBoot$outcome$1(BuiltinShellRecovery builtinShellRecovery, ContentResolver contentResolver, Continuation<? super BuiltinShellRecovery$restoreAfterBoot$outcome$1> continuation) {
        super(2, continuation);
        this.this$0 = builtinShellRecovery;
        this.$cr = contentResolver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BuiltinShellRecovery$restoreAfterBoot$outcome$1(this.this$0, this.$cr, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RecoveryOutcome> continuation) {
        return ((BuiltinShellRecovery$restoreAfterBoot$outcome$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = RecoveryPolicy.recover$default(RecoveryPolicy.INSTANCE, new AnonymousClass1(this.this$0, this.$cr, null), new AnonymousClass2(this.this$0, null), null, this, 4, null);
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

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$restoreAfterBoot$outcome$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: BuiltinShellRecovery.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/device/shell/RecoveryInputs;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$restoreAfterBoot$outcome$1$1", f = "BuiltinShellRecovery.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super RecoveryInputs>, Object> {
        final /* synthetic */ ContentResolver $cr;
        int label;
        final /* synthetic */ BuiltinShellRecovery this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(BuiltinShellRecovery builtinShellRecovery, ContentResolver contentResolver, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.this$0 = builtinShellRecovery;
            this.$cr = contentResolver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$cr, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super RecoveryInputs> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                boolean paired = this.this$0.control.getPaired();
                DeveloperSettings developerSettings = DeveloperSettings.INSTANCE;
                ContentResolver contentResolver = this.$cr;
                Intrinsics.checkNotNull(contentResolver);
                return new RecoveryInputs(paired, Boxing.boxBoolean(developerSettings.wirelessDebugging(contentResolver)), this.this$0.control.getStatus().getValue());
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$restoreAfterBoot$outcome$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: BuiltinShellRecovery.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$restoreAfterBoot$outcome$1$2", f = "BuiltinShellRecovery.kt", i = {}, l = {218}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ BuiltinShellRecovery this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(BuiltinShellRecovery builtinShellRecovery, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.this$0 = builtinShellRecovery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (this.this$0.control.retry(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }
}
