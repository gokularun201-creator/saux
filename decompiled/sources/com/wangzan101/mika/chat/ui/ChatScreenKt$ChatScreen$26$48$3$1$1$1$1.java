package com.wangzan101.mika.chat.ui;

import android.content.Context;
import android.widget.Toast;
import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.BranchCopyResult;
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
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$48$3$1$1$1$1", f = "ChatScreen.kt", i = {}, l = {759}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$26$48$3$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ int $turn;
    final /* synthetic */ ChatViewModel $vm;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$26$48$3$1$1$1$1(ChatViewModel chatViewModel, int i, Context context, Continuation<? super ChatScreenKt$ChatScreen$26$48$3$1$1$1$1> continuation) {
        super(2, continuation);
        this.$vm = chatViewModel;
        this.$turn = i;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$26$48$3$1$1$1$1(this.$vm, this.$turn, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatScreenKt$ChatScreen$26$48$3$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.$vm.branchFrom(this.$turn, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String str = (String) obj;
        BranchCopyResult value = this.$vm.getBranchCopy().getValue();
        if (str == null) {
            i = R.string.chat_branch_failed;
        } else {
            i = (value == null || !value.getTruncated()) ? R.string.chat_branch_done : R.string.chat_branch_attachments_skipped;
        }
        Context context = this.$context;
        Toast.makeText(context, context.getString(i), 0).show();
        this.$vm.clearBranchCopy();
        return Unit.INSTANCE;
    }
}
