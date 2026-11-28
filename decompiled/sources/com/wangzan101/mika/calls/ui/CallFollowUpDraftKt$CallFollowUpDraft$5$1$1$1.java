package com.wangzan101.mika.calls.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.calls.CallActionResult;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CallFollowUpDraft.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallFollowUpDraftKt$CallFollowUpDraft$5$1$1$1", f = "CallFollowUpDraft.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
final class CallFollowUpDraftKt$CallFollowUpDraft$5$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $editing$delegate;
    final /* synthetic */ MutableState<Boolean> $error$delegate;
    final /* synthetic */ Function2<String, Continuation<? super CallActionResult>, Object> $onSave;
    final /* synthetic */ MutableState<Boolean> $saving$delegate;
    final /* synthetic */ MutableState<String> $text$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CallFollowUpDraftKt$CallFollowUpDraft$5$1$1$1(Function2<? super String, ? super Continuation<? super CallActionResult>, ? extends Object> function2, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, Continuation<? super CallFollowUpDraftKt$CallFollowUpDraft$5$1$1$1> continuation) {
        super(2, continuation);
        this.$onSave = function2;
        this.$text$delegate = mutableState;
        this.$error$delegate = mutableState2;
        this.$editing$delegate = mutableState3;
        this.$saving$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallFollowUpDraftKt$CallFollowUpDraft$5$1$1$1(this.$onSave, this.$text$delegate, this.$error$delegate, this.$editing$delegate, this.$saving$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CallFollowUpDraftKt$CallFollowUpDraft$5$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                        Function2<String, Continuation<? super CallActionResult>, Object> function2 = this.$onSave;
                        String string = StringsKt.trim((CharSequence) CallFollowUpDraftKt.CallFollowUpDraft$lambda$6(this.$text$delegate)).toString();
                        this.label = 1;
                        obj = function2.invoke(string, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    CallActionResult callActionResult = (CallActionResult) obj;
                    CallFollowUpDraftKt.CallFollowUpDraft$lambda$13(this.$error$delegate, !callActionResult.getOk());
                    if (callActionResult.getOk()) {
                        CallFollowUpDraftKt.CallFollowUpDraft$lambda$3(this.$editing$delegate, false);
                    }
                } catch (CancellationException e) {
                    throw e;
                }
            } catch (Exception unused) {
                CallFollowUpDraftKt.CallFollowUpDraft$lambda$13(this.$error$delegate, true);
            }
            CallFollowUpDraftKt.CallFollowUpDraft$lambda$10(this.$saving$delegate, false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            CallFollowUpDraftKt.CallFollowUpDraft$lambda$10(this.$saving$delegate, false);
            throw th;
        }
    }
}
