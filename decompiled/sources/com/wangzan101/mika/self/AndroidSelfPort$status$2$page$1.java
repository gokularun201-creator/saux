package com.wangzan101.mika.self;

import com.wangzan101.mika.browser.BrowserPage;
import com.wangzan101.mika.browser.UserBrowser;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: AndroidSelfPort.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/browser/BrowserPage;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.self.AndroidSelfPort$status$2$page$1", f = "AndroidSelfPort.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSelfPort$status$2$page$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BrowserPage>, Object> {
    int label;

    AndroidSelfPort$status$2$page$1(Continuation<? super AndroidSelfPort$status$2$page$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AndroidSelfPort$status$2$page$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BrowserPage> continuation) {
        return ((AndroidSelfPort$status$2$page$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        StateFlow<BrowserPage> page;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        UserBrowser userBrowserExisting = UserBrowser.INSTANCE.existing();
        if (userBrowserExisting == null || (page = userBrowserExisting.getPage()) == null) {
            return null;
        }
        return page.getValue();
    }
}
