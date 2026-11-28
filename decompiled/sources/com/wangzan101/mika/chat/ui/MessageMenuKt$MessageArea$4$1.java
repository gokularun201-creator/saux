package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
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

/* JADX INFO: compiled from: MessageMenu.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.MessageMenuKt$MessageArea$4$1", f = "MessageMenu.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
final class MessageMenuKt$MessageArea$4$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ HapticFeedback $haptic;
    final /* synthetic */ State<Function0<Unit>> $open$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    MessageMenuKt$MessageArea$4$1(HapticFeedback hapticFeedback, State<? extends Function0<Unit>> state, Continuation<? super MessageMenuKt$MessageArea$4$1> continuation) {
        super(2, continuation);
        this.$haptic = hapticFeedback;
        this.$open$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MessageMenuKt$MessageArea$4$1 messageMenuKt$MessageArea$4$1 = new MessageMenuKt$MessageArea$4$1(this.$haptic, this.$open$delegate, continuation);
        messageMenuKt$MessageArea$4$1.L$0 = obj;
        return messageMenuKt$MessageArea$4$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((MessageMenuKt$MessageArea$4$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
            final HapticFeedback hapticFeedback = this.$haptic;
            final State<Function0<Unit>> state = this.$open$delegate;
            this.label = 1;
            if (TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, new Function1() { // from class: com.wangzan101.mika.chat.ui.MessageMenuKt$MessageArea$4$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return MessageMenuKt$MessageArea$4$1.invokeSuspend$lambda$0(hapticFeedback, state, (Offset) obj2);
                }
            }, null, null, this, 13, null) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(HapticFeedback hapticFeedback, State state, Offset offset) {
        hapticFeedback.mo4570performHapticFeedbackCdsT49E(HapticFeedbackType.INSTANCE.m4578getLongPress5zf0vsI());
        MessageMenuKt.MessageArea$lambda$5(state).invoke();
        return Unit.INSTANCE;
    }
}
