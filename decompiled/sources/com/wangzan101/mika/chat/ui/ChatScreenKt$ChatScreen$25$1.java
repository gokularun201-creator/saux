package com.wangzan101.mika.chat.ui;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$25$1", f = "ChatScreen.kt", i = {}, l = {407}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$25$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $fillTaskPrompt$delegate;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $lift;
    final /* synthetic */ MutableState<MessageTarget> $menu$delegate;
    final /* synthetic */ MutableState<String> $pendingChecklistDraft$delegate;
    final /* synthetic */ MutableState<String> $pendingExample$delegate;
    final /* synthetic */ MutableState<Boolean> $showChecklists$delegate;
    final /* synthetic */ MutableState<Boolean> $showWorkflows$delegate;
    final /* synthetic */ State<ChatUi> $ui$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$25$1(Animatable<Float, AnimationVector1D> animatable, State<ChatUi> state, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5, MutableState<MessageTarget> mutableState6, Continuation<? super ChatScreenKt$ChatScreen$25$1> continuation) {
        super(2, continuation);
        this.$lift = animatable;
        this.$ui$delegate = state;
        this.$pendingExample$delegate = mutableState;
        this.$fillTaskPrompt$delegate = mutableState2;
        this.$pendingChecklistDraft$delegate = mutableState3;
        this.$showChecklists$delegate = mutableState4;
        this.$showWorkflows$delegate = mutableState5;
        this.$menu$delegate = mutableState6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$25$1(this.$lift, this.$ui$delegate, this.$pendingExample$delegate, this.$fillTaskPrompt$delegate, this.$pendingChecklistDraft$delegate, this.$showChecklists$delegate, this.$showWorkflows$delegate, this.$menu$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatScreenKt$ChatScreen$25$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (ChatScreenKt.ChatScreen$lambda$21(this.$ui$delegate).getPendingSharedDraft() != null || ChatScreenKt.ChatScreen$lambda$21(this.$ui$delegate).getSharedDraft() != null) {
                ChatScreenKt.ChatScreen$lambda$75(this.$pendingExample$delegate, null);
                this.$fillTaskPrompt$delegate.setValue(null);
                ChatScreenKt.ChatScreen$lambda$96(this.$pendingChecklistDraft$delegate, null);
                ChatScreenKt.ChatScreen$lambda$90(this.$showChecklists$delegate, false);
                ChatScreenKt.ChatScreen$lambda$100(this.$showWorkflows$delegate, false);
                if (ChatScreenKt.ChatScreen$lambda$188(this.$menu$delegate) != null) {
                    this.label = 1;
                    if (this.$lift.snapTo(Boxing.boxFloat(0.0f), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$menu$delegate.setValue(null);
        return Unit.INSTANCE;
    }
}
