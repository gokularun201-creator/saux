package com.wangzan101.mika.chat.ui;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.R;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: InteractiveOperationScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.InteractiveOperationScreenKt$InteractiveOperationScreen$perform$1", f = "InteractiveOperationScreen.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
final class InteractiveOperationScreenKt$InteractiveOperationScreen$perform$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Continuation<? super Boolean>, Object> $action;
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ Context $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    InteractiveOperationScreenKt$InteractiveOperationScreen$perform$1(Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Context context, MutableState<Boolean> mutableState, Continuation<? super InteractiveOperationScreenKt$InteractiveOperationScreen$perform$1> continuation) {
        super(2, continuation);
        this.$action = function1;
        this.$context = context;
        this.$busy$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InteractiveOperationScreenKt$InteractiveOperationScreen$perform$1(this.$action, this.$context, this.$busy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InteractiveOperationScreenKt$InteractiveOperationScreen$perform$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function1<Continuation<? super Boolean>, Object> function1 = this.$action;
                        this.label = 1;
                        obj = function1.invoke(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    if (!((Boolean) obj).booleanValue()) {
                        Toast.makeText(this.$context, R.string.screen_control_failed, 0).show();
                    }
                } catch (CancellationException e) {
                    throw e;
                }
            } catch (Exception unused) {
                Toast.makeText(this.$context, R.string.screen_control_failed, 0).show();
            }
            InteractiveOperationScreenKt.InteractiveOperationScreen$lambda$3(this.$busy$delegate, false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            InteractiveOperationScreenKt.InteractiveOperationScreen$lambda$3(this.$busy$delegate, false);
            throw th;
        }
    }
}
