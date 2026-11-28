package com.wangzan101.mika.calls.ui;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.calls.IncomingCallType;
import com.wangzan101.mika.calls.IncomingScope;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CallNumberRuleEditor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$1$1$1$1", f = "CallNumberRuleEditor.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
final class CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ CallNumberDraft $draft;
    final /* synthetic */ MutableState<IncomingScope> $mode$delegate;
    final /* synthetic */ Function0<Unit> $onDismiss;
    final /* synthetic */ Function5<IncomingScope, Set<String>, Set<? extends IncomingCallType>, Integer, Continuation<? super Boolean>, Object> $onSave;
    final /* synthetic */ MutableState<Boolean> $saveFailed$delegate;
    final /* synthetic */ MutableIntState $seconds$delegate;
    final /* synthetic */ MutableState<Set<IncomingCallType>> $types$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$1$1$1$1(Function5<? super IncomingScope, ? super Set<String>, ? super Set<? extends IncomingCallType>, ? super Integer, ? super Continuation<? super Boolean>, ? extends Object> function5, CallNumberDraft callNumberDraft, Function0<Unit> function0, MutableState<IncomingScope> mutableState, MutableState<Set<IncomingCallType>> mutableState2, MutableIntState mutableIntState, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, Continuation<? super CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.$onSave = function5;
        this.$draft = callNumberDraft;
        this.$onDismiss = function0;
        this.$mode$delegate = mutableState;
        this.$types$delegate = mutableState2;
        this.$seconds$delegate = mutableIntState;
        this.$saveFailed$delegate = mutableState3;
        this.$busy$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$1$1$1$1(this.$onSave, this.$draft, this.$onDismiss, this.$mode$delegate, this.$types$delegate, this.$seconds$delegate, this.$saveFailed$delegate, this.$busy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function5<IncomingScope, Set<String>, Set<? extends IncomingCallType>, Integer, Continuation<? super Boolean>, Object> function5 = this.$onSave;
                IncomingScope incomingScopeCallNumberRuleEditor$lambda$7 = CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$7(this.$mode$delegate);
                Set<String> selectedNumbers = this.$draft.getSelectedNumbers();
                Set<? extends IncomingCallType> setCallNumberRuleEditor$lambda$11 = CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$11(this.$types$delegate);
                Integer numBoxInt = Boxing.boxInt(CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$15(this.$seconds$delegate));
                this.label = 1;
                obj = function5.invoke(incomingScopeCallNumberRuleEditor$lambda$7, selectedNumbers, setCallNumberRuleEditor$lambda$11, numBoxInt, this);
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
                this.$onDismiss.invoke();
            } else {
                CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$30(this.$saveFailed$delegate, true);
            }
            CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$27(this.$busy$delegate, false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$27(this.$busy$delegate, false);
            throw th;
        }
    }
}
