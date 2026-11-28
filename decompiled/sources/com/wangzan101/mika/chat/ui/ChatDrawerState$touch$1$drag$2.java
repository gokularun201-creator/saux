package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.gestures.AnchoredDragScope;
import androidx.compose.foundation.gestures.DragScope;
import androidx.compose.foundation.gestures.DraggableAnchors;
import androidx.compose.material3.DrawerValue;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ChatDrawerMotion.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/AnchoredDragScope;", "anchors", "Landroidx/compose/foundation/gestures/DraggableAnchors;", "Landroidx/compose/material3/DrawerValue;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatDrawerState$touch$1$drag$2", f = "ChatDrawerMotion.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
final class ChatDrawerState$touch$1$drag$2 extends SuspendLambda implements Function3<AnchoredDragScope, DraggableAnchors<DrawerValue>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<DragScope, Continuation<? super Unit>, Object> $block;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ ChatDrawerState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatDrawerState$touch$1$drag$2(ChatDrawerState chatDrawerState, Function2<? super DragScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super ChatDrawerState$touch$1$drag$2> continuation) {
        super(3, continuation);
        this.this$0 = chatDrawerState;
        this.$block = function2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(AnchoredDragScope anchoredDragScope, DraggableAnchors<DrawerValue> draggableAnchors, Continuation<? super Unit> continuation) {
        ChatDrawerState$touch$1$drag$2 chatDrawerState$touch$1$drag$2 = new ChatDrawerState$touch$1$drag$2(this.this$0, this.$block, continuation);
        chatDrawerState$touch$1$drag$2.L$0 = anchoredDragScope;
        chatDrawerState$touch$1$drag$2.L$1 = draggableAnchors;
        return chatDrawerState$touch$1$drag$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final AnchoredDragScope anchoredDragScope = (AnchoredDragScope) this.L$0;
            final DraggableAnchors draggableAnchors = (DraggableAnchors) this.L$1;
            ChatDrawerState chatDrawerState = this.this$0;
            chatDrawerState.gestureStartOffset = chatDrawerState.getCurrentOffset();
            Function2<DragScope, Continuation<? super Unit>, Object> function2 = this.$block;
            final ChatDrawerState chatDrawerState2 = this.this$0;
            DragScope dragScope = new DragScope() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerState$touch$1$drag$2.1
                @Override // androidx.compose.foundation.gestures.DragScope
                public void dragBy(float pixels) {
                    AnchoredDragScope.dragTo$default(anchoredDragScope, RangesKt.coerceIn(chatDrawerState2.getCurrentOffset() + pixels, draggableAnchors.minAnchor(), draggableAnchors.maxAnchor()), 0.0f, 2, null);
                }
            };
            this.L$0 = null;
            this.label = 1;
            if (function2.invoke(dragScope, this) == coroutine_suspended) {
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
