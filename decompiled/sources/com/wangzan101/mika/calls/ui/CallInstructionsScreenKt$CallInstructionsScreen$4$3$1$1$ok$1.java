package com.wangzan101.mika.calls.ui;

import com.wangzan101.mika.calls.instructions.CallInstruction;
import com.wangzan101.mika.calls.instructions.CallInstructionStore;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CallInstructionsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$CallInstructionsScreen$4$3$1$1$ok$1", f = "CallInstructionsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CallInstructionsScreenKt$CallInstructionsScreen$4$3$1$1$ok$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ CallInstruction $edited;
    final /* synthetic */ CallInstructionStore $store;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallInstructionsScreenKt$CallInstructionsScreen$4$3$1$1$ok$1(CallInstructionStore callInstructionStore, CallInstruction callInstruction, Continuation<? super CallInstructionsScreenKt$CallInstructionsScreen$4$3$1$1$ok$1> continuation) {
        super(2, continuation);
        this.$store = callInstructionStore;
        this.$edited = callInstruction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CallInstructionsScreenKt$CallInstructionsScreen$4$3$1$1$ok$1 callInstructionsScreenKt$CallInstructionsScreen$4$3$1$1$ok$1 = new CallInstructionsScreenKt$CallInstructionsScreen$4$3$1$1$ok$1(this.$store, this.$edited, continuation);
        callInstructionsScreenKt$CallInstructionsScreen$4$3$1$1$ok$1.L$0 = obj;
        return callInstructionsScreenKt$CallInstructionsScreen$4$3$1$1$ok$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((CallInstructionsScreenKt$CallInstructionsScreen$4$3$1$1$ok$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM9749constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CallInstructionStore callInstructionStore = this.$store;
        CallInstruction callInstruction = this.$edited;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(callInstructionStore.save(callInstruction));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return Boxing.boxBoolean(Result.m9756isSuccessimpl(objM9749constructorimpl));
    }
}
