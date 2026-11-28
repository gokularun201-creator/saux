package com.wangzan101.mika.proactive;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.proactive.GrantResult;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ProactiveScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$15$1$1$1", f = "ProactiveScreen.kt", i = {}, l = {351}, m = "invokeSuspend", n = {}, s = {})
final class ProactiveScreenKt$ProactiveScreen$15$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $authorized$delegate;
    final /* synthetic */ MutableState<Integer> $grantMessage$delegate;
    final /* synthetic */ MutableState<Boolean> $granting$delegate;
    final /* synthetic */ ProactiveRuntime $runtime;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProactiveScreenKt$ProactiveScreen$15$1$1$1(ProactiveRuntime proactiveRuntime, MutableState<Boolean> mutableState, MutableState<Integer> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super ProactiveScreenKt$ProactiveScreen$15$1$1$1> continuation) {
        super(2, continuation);
        this.$runtime = proactiveRuntime;
        this.$authorized$delegate = mutableState;
        this.$grantMessage$delegate = mutableState2;
        this.$granting$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProactiveScreenKt$ProactiveScreen$15$1$1$1(this.$runtime, this.$authorized$delegate, this.$grantMessage$delegate, this.$granting$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProactiveScreenKt$ProactiveScreen$15$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer numBoxInt;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.$runtime.grantViaHelper(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        GrantResult grantResult = (GrantResult) obj;
        ProactiveScreenKt.ProactiveScreen$lambda$39(this.$authorized$delegate, this.$runtime.authorized());
        MutableState<Integer> mutableState = this.$grantMessage$delegate;
        if (Intrinsics.areEqual(grantResult, GrantResult.Granted.INSTANCE)) {
            numBoxInt = null;
        } else if (Intrinsics.areEqual(grantResult, GrantResult.HelperUnavailable.INSTANCE)) {
            numBoxInt = Boxing.boxInt(R.string.proactive_helper_unavailable);
        } else {
            if (!(grantResult instanceof GrantResult.Refused) && !Intrinsics.areEqual(grantResult, GrantResult.TimedOut.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            numBoxInt = Boxing.boxInt(R.string.proactive_helper_failed);
        }
        ProactiveScreenKt.ProactiveScreen$lambda$83(mutableState, numBoxInt);
        ProactiveScreenKt.ProactiveScreen$lambda$80(this.$granting$delegate, false);
        return Unit.INSTANCE;
    }
}
