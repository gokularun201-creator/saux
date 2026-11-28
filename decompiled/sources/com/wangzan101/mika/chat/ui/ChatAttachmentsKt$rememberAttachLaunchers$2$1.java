package com.wangzan101.mika.chat.ui;

import android.content.Context;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.runtime.MutableState;
import java.util.Map;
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
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatAttachmentsKt$rememberAttachLaunchers$2$1", f = "ChatAttachments.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatAttachmentsKt$rememberAttachLaunchers$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<PhotoAccess> $access$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ ManagedActivityResultLauncher<String[], Map<String, Boolean>> $permissions;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatAttachmentsKt$rememberAttachLaunchers$2$1(Context context, ManagedActivityResultLauncher<String[], Map<String, Boolean>> managedActivityResultLauncher, MutableState<PhotoAccess> mutableState, Continuation<? super ChatAttachmentsKt$rememberAttachLaunchers$2$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$permissions = managedActivityResultLauncher;
        this.$access$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatAttachmentsKt$rememberAttachLaunchers$2$1(this.$context, this.$permissions, this.$access$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatAttachmentsKt$rememberAttachLaunchers$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (ChatAttachmentsKt.rememberAttachLaunchers$lambda$1(this.$access$delegate) == PhotoAccess.None && !RecentPhotos.INSTANCE.asked(this.$context)) {
                RecentPhotos.INSTANCE.markAsked(this.$context);
                this.$permissions.launch(RecentPhotos.INSTANCE.permissions());
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
