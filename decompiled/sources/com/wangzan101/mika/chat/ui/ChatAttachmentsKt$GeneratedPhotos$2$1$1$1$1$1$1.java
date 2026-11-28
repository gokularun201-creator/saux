package com.wangzan101.mika.chat.ui;

import android.content.Context;
import android.widget.Toast;
import com.wangzan101.mika.core.chat.GeneratedPhoto;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatAttachments.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatAttachmentsKt$GeneratedPhotos$2$1$1$1$1$1$1", f = "ChatAttachments.kt", i = {}, l = {389}, m = "invokeSuspend", n = {}, s = {})
final class ChatAttachmentsKt$GeneratedPhotos$2$1$1$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $conversationId;
    final /* synthetic */ GeneratedPhoto $p;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatAttachmentsKt$GeneratedPhotos$2$1$1$1$1$1$1(Context context, String str, GeneratedPhoto generatedPhoto, Continuation<? super ChatAttachmentsKt$GeneratedPhotos$2$1$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$conversationId = str;
        this.$p = generatedPhoto;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatAttachmentsKt$GeneratedPhotos$2$1$1$1$1$1$1(this.$context, this.$conversationId, this.$p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatAttachmentsKt$GeneratedPhotos$2$1$1$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = AttachFiles.INSTANCE.openSent(this.$context, this.$conversationId, this.$p.getPath(), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            Toast.makeText(this.$context, AttachCopy.INSTANCE.getGONE(), 0).show();
        }
        return Unit.INSTANCE;
    }
}
