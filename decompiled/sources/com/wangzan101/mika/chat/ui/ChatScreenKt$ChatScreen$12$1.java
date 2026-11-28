package com.wangzan101.mika.chat.ui;

import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$12$1", f = "ChatScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$12$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Bitmap> $lastFrame$delegate;
    final /* synthetic */ MutableState<Boolean> $lastFrameWasWeb$delegate;
    final /* synthetic */ State<Bitmap> $live$delegate;
    final /* synthetic */ State<ChatUi> $ui$delegate;
    final /* synthetic */ State<Boolean> $webLive$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$12$1(State<Bitmap> state, MutableState<Bitmap> mutableState, State<Boolean> state2, MutableState<Boolean> mutableState2, State<ChatUi> state3, Continuation<? super ChatScreenKt$ChatScreen$12$1> continuation) {
        super(2, continuation);
        this.$live$delegate = state;
        this.$lastFrame$delegate = mutableState;
        this.$webLive$delegate = state2;
        this.$lastFrameWasWeb$delegate = mutableState2;
        this.$ui$delegate = state3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$12$1(this.$live$delegate, this.$lastFrame$delegate, this.$webLive$delegate, this.$lastFrameWasWeb$delegate, this.$ui$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatScreenKt$ChatScreen$12$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Bitmap bitmapChatScreen$lambda$41 = ChatScreenKt.ChatScreen$lambda$41(this.$live$delegate);
            if (bitmapChatScreen$lambda$41 != null) {
                MutableState<Bitmap> mutableState = this.$lastFrame$delegate;
                State<Boolean> state = this.$webLive$delegate;
                MutableState<Boolean> mutableState2 = this.$lastFrameWasWeb$delegate;
                State<ChatUi> state2 = this.$ui$delegate;
                mutableState.setValue(bitmapChatScreen$lambda$41);
                if (ChatScreenKt.ChatScreen$lambda$42(state)) {
                    ChatScreenKt.ChatScreen$lambda$49(mutableState2, true);
                } else if (ChatScreenKt.ChatScreen$lambda$21(state2).getPip().getMode() != PipMode.Done) {
                    ChatScreenKt.ChatScreen$lambda$49(mutableState2, false);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
