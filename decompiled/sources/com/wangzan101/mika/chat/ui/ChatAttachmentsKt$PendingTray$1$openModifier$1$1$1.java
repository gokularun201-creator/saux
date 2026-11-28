package com.wangzan101.mika.chat.ui;

import android.content.Context;
import android.widget.Toast;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: ChatAttachments.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatAttachmentsKt$PendingTray$1$openModifier$1$1$1", f = "ChatAttachments.kt", i = {}, l = {261, TarConstants.VERSION_OFFSET}, m = "invokeSuspend", n = {}, s = {})
final class ChatAttachmentsKt$PendingTray$1$openModifier$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PendingAttachment $a;
    final /* synthetic */ Context $context;
    final /* synthetic */ AttachImage.Sent $workspaceImage;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatAttachmentsKt$PendingTray$1$openModifier$1$1$1(AttachImage.Sent sent, Context context, PendingAttachment pendingAttachment, Continuation<? super ChatAttachmentsKt$PendingTray$1$openModifier$1$1$1> continuation) {
        super(2, continuation);
        this.$workspaceImage = sent;
        this.$context = context;
        this.$a = pendingAttachment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatAttachmentsKt$PendingTray$1$openModifier$1$1$1(this.$workspaceImage, this.$context, this.$a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatAttachmentsKt$PendingTray$1$openModifier$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$workspaceImage != null) {
                this.label = 1;
                obj = AttachFiles.INSTANCE.openSent(this.$context, this.$workspaceImage.getConversationId(), this.$workspaceImage.getPath(), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zBooleanValue = ((Boolean) obj).booleanValue();
            } else {
                this.label = 2;
                obj = AttachFiles.INSTANCE.openPending(this.$context, this.$a.getUri(), this.$a.getName(), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zBooleanValue = ((Boolean) obj).booleanValue();
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
            zBooleanValue = ((Boolean) obj).booleanValue();
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            zBooleanValue = ((Boolean) obj).booleanValue();
        }
        if (!zBooleanValue) {
            Toast.makeText(this.$context, AttachCopy.INSTANCE.getGONE(), 0).show();
        }
        return Unit.INSTANCE;
    }
}
