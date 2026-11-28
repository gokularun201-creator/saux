package com.wangzan101.mika.selfcheck;

import android.app.KeyguardManager;
import android.hardware.display.DisplayManager;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.selfcheck.Advice;
import com.wangzan101.mika.core.selfcheck.CheckOutcome;
import com.wangzan101.mika.i18n.UiTextKt;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AndroidSelfCheck.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$checkScreenOff$4", f = "AndroidSelfCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSelfCheck$checkScreenOff$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AtomicBoolean $armed;
    final /* synthetic */ Ref.BooleanRef $completed;
    final /* synthetic */ DisplayManager $displays;
    final /* synthetic */ int $finalStage;
    final /* synthetic */ Ref.ObjectRef<Pair<Integer, CheckOutcome>> $firstProblem;
    final /* synthetic */ AtomicBoolean $invalidated;
    final /* synthetic */ KeyguardManager $keyguard;
    final /* synthetic */ Function2<Integer, CheckOutcome, Unit> $report;
    final /* synthetic */ Function0<Boolean> $taskBusy;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AndroidSelfCheck$checkScreenOff$4(AtomicBoolean atomicBoolean, Function2<? super Integer, ? super CheckOutcome, Unit> function2, int i, Ref.ObjectRef<Pair<Integer, CheckOutcome>> objectRef, Ref.BooleanRef booleanRef, AtomicBoolean atomicBoolean2, Function0<Boolean> function0, KeyguardManager keyguardManager, DisplayManager displayManager, Continuation<? super AndroidSelfCheck$checkScreenOff$4> continuation) {
        super(2, continuation);
        this.$armed = atomicBoolean;
        this.$report = function2;
        this.$finalStage = i;
        this.$firstProblem = objectRef;
        this.$completed = booleanRef;
        this.$invalidated = atomicBoolean2;
        this.$taskBusy = function0;
        this.$keyguard = keyguardManager;
        this.$displays = displayManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AndroidSelfCheck$checkScreenOff$4(this.$armed, this.$report, this.$finalStage, this.$firstProblem, this.$completed, this.$invalidated, this.$taskBusy, this.$keyguard, this.$displays, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AndroidSelfCheck$checkScreenOff$4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$armed.get() && !AndroidSelfCheck.checkScreenOff$valid(this.$invalidated, this.$taskBusy, this.$keyguard, this.$displays)) {
            this.$report.invoke(Boxing.boxInt(this.$finalStage), CheckOutcome.INSTANCE.fail(UiTextKt.tr(R.string.selfcheck_screen_off_interrupted, new Object[0]), Advice.MainScreenChanged));
        } else {
            Pair<Integer, CheckOutcome> pair = this.$firstProblem.element;
            if (pair != null) {
                int iIntValue = pair.component1().intValue();
                this.$report.invoke(Boxing.boxInt(this.$finalStage), CheckOutcome.copy$default(pair.component2(), null, UiTextKt.tr(iIntValue, new Object[0]), null, 5, null));
            } else if (this.$completed.element) {
                this.$report.invoke(Boxing.boxInt(this.$finalStage), CheckOutcome.INSTANCE.pass(UiTextKt.tr(R.string.selfcheck_status_pass, new Object[0])));
            }
        }
        return Unit.INSTANCE;
    }
}
