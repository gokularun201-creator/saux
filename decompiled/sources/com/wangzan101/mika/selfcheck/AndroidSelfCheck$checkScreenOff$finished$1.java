package com.wangzan101.mika.selfcheck;

import android.app.KeyguardManager;
import android.hardware.display.DisplayManager;
import com.wangzan101.mika.core.selfcheck.CheckOutcome;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AndroidSelfCheck.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$checkScreenOff$finished$1", f = "AndroidSelfCheck.kt", i = {}, l = {192}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSelfCheck$checkScreenOff$finished$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Ref.BooleanRef $completed;
    final /* synthetic */ DisplayManager $displays;
    final /* synthetic */ Ref.ObjectRef<Pair<Integer, CheckOutcome>> $firstProblem;
    final /* synthetic */ AtomicBoolean $invalidated;
    final /* synthetic */ KeyguardManager $keyguard;
    final /* synthetic */ Function2<Integer, CheckOutcome, Unit> $report;
    final /* synthetic */ Ref.IntRef $stage;
    final /* synthetic */ Function0<Boolean> $taskBusy;
    Object L$0;
    int label;
    final /* synthetic */ AndroidSelfCheck this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AndroidSelfCheck$checkScreenOff$finished$1(Ref.BooleanRef booleanRef, AndroidSelfCheck androidSelfCheck, AtomicBoolean atomicBoolean, Function0<Boolean> function0, KeyguardManager keyguardManager, DisplayManager displayManager, Ref.IntRef intRef, Ref.ObjectRef<Pair<Integer, CheckOutcome>> objectRef, Function2<? super Integer, ? super CheckOutcome, Unit> function2, Continuation<? super AndroidSelfCheck$checkScreenOff$finished$1> continuation) {
        super(2, continuation);
        this.$completed = booleanRef;
        this.this$0 = androidSelfCheck;
        this.$invalidated = atomicBoolean;
        this.$taskBusy = function0;
        this.$keyguard = keyguardManager;
        this.$displays = displayManager;
        this.$stage = intRef;
        this.$firstProblem = objectRef;
        this.$report = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AndroidSelfCheck$checkScreenOff$finished$1(this.$completed, this.this$0, this.$invalidated, this.$taskBusy, this.$keyguard, this.$displays, this.$stage, this.$firstProblem, this.$report, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((AndroidSelfCheck$checkScreenOff$finished$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$checkScreenOff$finished$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Boolean> {
        final /* synthetic */ DisplayManager $displays;
        final /* synthetic */ AtomicBoolean $invalidated;
        final /* synthetic */ KeyguardManager $keyguard;
        final /* synthetic */ Function0<Boolean> $taskBusy;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AtomicBoolean atomicBoolean, Function0<Boolean> function0, KeyguardManager keyguardManager, DisplayManager displayManager) {
            super(0, Intrinsics.Kotlin.class, "valid", "checkScreenOff$valid(Ljava/util/concurrent/atomic/AtomicBoolean;Lkotlin/jvm/functions/Function0;Landroid/app/KeyguardManager;Landroid/hardware/display/DisplayManager;)Z", 0);
            this.$invalidated = atomicBoolean;
            this.$taskBusy = function0;
            this.$keyguard = keyguardManager;
            this.$displays = displayManager;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(AndroidSelfCheck.checkScreenOff$valid(this.$invalidated, this.$taskBusy, this.$keyguard, this.$displays));
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$checkScreenOff$finished$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function2<Integer, CheckOutcome, Unit> {
        final /* synthetic */ Ref.ObjectRef<Pair<Integer, CheckOutcome>> $firstProblem;
        final /* synthetic */ Function2<Integer, CheckOutcome, Unit> $report;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(Ref.ObjectRef<Pair<Integer, CheckOutcome>> objectRef, Function2<? super Integer, ? super CheckOutcome, Unit> function2) {
            super(2, Intrinsics.Kotlin.class, "reportStep", "checkScreenOff$reportStep(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/functions/Function2;ILcom/wangzan101/mika/core/selfcheck/CheckOutcome;)V", 0);
            this.$firstProblem = objectRef;
            this.$report = function2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, CheckOutcome checkOutcome) {
            invoke(num.intValue(), checkOutcome);
            return Unit.INSTANCE;
        }

        public final void invoke(int i, CheckOutcome p1) {
            Intrinsics.checkNotNullParameter(p1, "p1");
            AndroidSelfCheck.checkScreenOff$reportStep(this.$firstProblem, this.$report, i, p1);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws AndroidSelfCheck.ScreenOffInterrupted {
        Ref.BooleanRef booleanRef;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.BooleanRef booleanRef2 = this.$completed;
            AndroidSelfCheck androidSelfCheck = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$invalidated, this.$taskBusy, this.$keyguard, this.$displays);
            final Ref.IntRef intRef = this.$stage;
            this.L$0 = booleanRef2;
            this.label = 1;
            Object objRunScreenOffStages = androidSelfCheck.runScreenOffStages(anonymousClass1, new Function1() { // from class: com.wangzan101.mika.selfcheck.AndroidSelfCheck$checkScreenOff$finished$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return AndroidSelfCheck$checkScreenOff$finished$1.invokeSuspend$lambda$0(intRef, ((Integer) obj2).intValue());
                }
            }, new AnonymousClass3(this.$firstProblem, this.$report), this);
            if (objRunScreenOffStages == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objRunScreenOffStages;
            booleanRef = booleanRef2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            booleanRef = (Ref.BooleanRef) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        booleanRef.element = ((Boolean) obj).booleanValue();
        return Boxing.boxBoolean(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(Ref.IntRef intRef, int i) {
        intRef.element = i;
        return Unit.INSTANCE;
    }
}
