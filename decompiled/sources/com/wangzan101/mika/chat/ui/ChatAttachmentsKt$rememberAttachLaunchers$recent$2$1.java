package com.wangzan101.mika.chat.ui;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProduceStateScope;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ChatAttachments.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "", "Lcom/wangzan101/mika/chat/ui/PendingAttachment;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatAttachmentsKt$rememberAttachLaunchers$recent$2$1", f = "ChatAttachments.kt", i = {}, l = {133}, m = "invokeSuspend", n = {}, s = {})
final class ChatAttachmentsKt$rememberAttachLaunchers$recent$2$1 extends SuspendLambda implements Function2<ProduceStateScope<List<? extends PendingAttachment>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<PhotoAccess> $access$delegate;
    final /* synthetic */ Context $context;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatAttachmentsKt$rememberAttachLaunchers$recent$2$1(Context context, MutableState<PhotoAccess> mutableState, Continuation<? super ChatAttachmentsKt$rememberAttachLaunchers$recent$2$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$access$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChatAttachmentsKt$rememberAttachLaunchers$recent$2$1 chatAttachmentsKt$rememberAttachLaunchers$recent$2$1 = new ChatAttachmentsKt$rememberAttachLaunchers$recent$2$1(this.$context, this.$access$delegate, continuation);
        chatAttachmentsKt$rememberAttachLaunchers$recent$2$1.L$0 = obj;
        return chatAttachmentsKt$rememberAttachLaunchers$recent$2$1;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(ProduceStateScope<List<PendingAttachment>> produceStateScope, Continuation<? super Unit> continuation) {
        return ((ChatAttachmentsKt$rememberAttachLaunchers$recent$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(ProduceStateScope<List<? extends PendingAttachment>> produceStateScope, Continuation<? super Unit> continuation) {
        return invoke2((ProduceStateScope<List<PendingAttachment>>) produceStateScope, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope;
        ProduceStateScope produceStateScope2;
        List listEmptyList;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            produceStateScope = (ProduceStateScope) this.L$0;
            if (ChatAttachmentsKt.rememberAttachLaunchers$lambda$1(this.$access$delegate) == PhotoAccess.None) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                this.L$0 = produceStateScope;
                this.label = 1;
                Object objQuery$default = RecentPhotos.query$default(RecentPhotos.INSTANCE, this.$context, 0, this, 2, null);
                if (objQuery$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objQuery$default;
                produceStateScope2 = produceStateScope;
            }
            produceStateScope.setValue(listEmptyList);
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        produceStateScope2 = (ProduceStateScope) this.L$0;
        ResultKt.throwOnFailure(obj);
        List list = (List) obj;
        produceStateScope = produceStateScope2;
        listEmptyList = list;
        produceStateScope.setValue(listEmptyList);
        return Unit.INSTANCE;
    }
}
