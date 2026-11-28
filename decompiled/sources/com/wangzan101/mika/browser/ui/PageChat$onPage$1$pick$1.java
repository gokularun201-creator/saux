package com.wangzan101.mika.browser.ui;

import com.wangzan101.mika.browser.PageConversations;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.ConversationSummary;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BrowserPageAsk.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/chat/ConversationSummary;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.browser.ui.PageChat$onPage$1$pick$1", f = "BrowserPageAsk.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class PageChat$onPage$1$pick$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ConversationSummary>, Object> {
    final /* synthetic */ String $url;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PageChat this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PageChat$onPage$1$pick$1(PageChat pageChat, String str, Continuation<? super PageChat$onPage$1$pick$1> continuation) {
        super(2, continuation);
        this.this$0 = pageChat;
        this.$url = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PageChat$onPage$1$pick$1 pageChat$onPage$1$pick$1 = new PageChat$onPage$1$pick$1(this.this$0, this.$url, continuation);
        pageChat$onPage$1$pick$1.L$0 = obj;
        return pageChat$onPage$1$pick$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ConversationSummary> continuation) {
        return ((PageChat$onPage$1$pick$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM9749constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        PageChat pageChat = this.this$0;
        String str = this.$url;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(PageConversations.INSTANCE.pick(ConversationStore.list$default(pageChat.store, false, 1, null), str, System.currentTimeMillis()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            return null;
        }
        return objM9749constructorimpl;
    }
}
