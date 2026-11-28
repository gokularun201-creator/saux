package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: AgentPip.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.AgentPipKt$PipWindow$3$2$1", f = "AgentPip.kt", i = {}, l = {386}, m = "invokeSuspend", n = {}, s = {})
final class AgentPipKt$PipWindow$3$2$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Function0<Unit>> $attend$delegate;
    final /* synthetic */ State<Function0<Unit>> $expand$delegate;
    final /* synthetic */ State<Boolean> $expanded$delegate;
    final /* synthetic */ State<Boolean> $needsYou$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AgentPipKt$PipWindow$3$2$1(State<Boolean> state, State<? extends Function0<Unit>> state2, State<Boolean> state3, State<? extends Function0<Unit>> state4, Continuation<? super AgentPipKt$PipWindow$3$2$1> continuation) {
        super(2, continuation);
        this.$needsYou$delegate = state;
        this.$attend$delegate = state2;
        this.$expanded$delegate = state3;
        this.$expand$delegate = state4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AgentPipKt$PipWindow$3$2$1 agentPipKt$PipWindow$3$2$1 = new AgentPipKt$PipWindow$3$2$1(this.$needsYou$delegate, this.$attend$delegate, this.$expanded$delegate, this.$expand$delegate, continuation);
        agentPipKt$PipWindow$3$2$1.L$0 = obj;
        return agentPipKt$PipWindow$3$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((AgentPipKt$PipWindow$3$2$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(State state, State state2, State state3, State state4, Offset offset) {
        Function0 function0PipWindow$lambda$35;
        if (AgentPipKt.PipWindow$lambda$36(state)) {
            function0PipWindow$lambda$35 = AgentPipKt.PipWindow$lambda$37(state2);
        } else {
            if (!AgentPipKt.PipWindow$lambda$34(state3)) {
                function0PipWindow$lambda$35 = AgentPipKt.PipWindow$lambda$35(state4);
            }
            return Unit.INSTANCE;
        }
        function0PipWindow$lambda$35.invoke();
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
            final State<Boolean> state = this.$needsYou$delegate;
            final State<Function0<Unit>> state2 = this.$attend$delegate;
            final State<Boolean> state3 = this.$expanded$delegate;
            final State<Function0<Unit>> state4 = this.$expand$delegate;
            this.label = 1;
            if (TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, new Function1() { // from class: com.wangzan101.mika.chat.ui.AgentPipKt$PipWindow$3$2$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return AgentPipKt$PipWindow$3$2$1.invokeSuspend$lambda$0(state, state2, state3, state4, (Offset) obj2);
                }
            }, this, 7, null) == coroutine_suspended) {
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
