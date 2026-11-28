package com.wangzan101.mika.calls.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.calls.instructions.CallInstruction;
import com.wangzan101.mika.calls.instructions.CallInstructionStore;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: CallInstructionsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$CallInstructionsScreen$4$3$1$1", f = "CallInstructionsScreen.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
final class CallInstructionsScreenKt$CallInstructionsScreen$4$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<CallInstruction> $draft$delegate;
    final /* synthetic */ CallInstruction $edited;
    final /* synthetic */ String $failedLabel;
    final /* synthetic */ MutableState<String> $feedback$delegate;
    final /* synthetic */ String $savedLabel;
    final /* synthetic */ CallInstructionStore $store;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallInstructionsScreenKt$CallInstructionsScreen$4$3$1$1(String str, String str2, CallInstructionStore callInstructionStore, CallInstruction callInstruction, MutableState<CallInstruction> mutableState, MutableState<String> mutableState2, Continuation<? super CallInstructionsScreenKt$CallInstructionsScreen$4$3$1$1> continuation) {
        super(2, continuation);
        this.$savedLabel = str;
        this.$failedLabel = str2;
        this.$store = callInstructionStore;
        this.$edited = callInstruction;
        this.$draft$delegate = mutableState;
        this.$feedback$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallInstructionsScreenKt$CallInstructionsScreen$4$3$1$1(this.$savedLabel, this.$failedLabel, this.$store, this.$edited, this.$draft$delegate, this.$feedback$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CallInstructionsScreenKt$CallInstructionsScreen$4$3$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<String> mutableState;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new CallInstructionsScreenKt$CallInstructionsScreen$4$3$1$1$ok$1(this.$store, this.$edited, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            CallInstructionsScreenKt.CallInstructionsScreen$lambda$4(this.$draft$delegate, null);
            mutableState = this.$feedback$delegate;
            str = this.$savedLabel;
        } else {
            mutableState = this.$feedback$delegate;
            str = this.$failedLabel;
        }
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }
}
