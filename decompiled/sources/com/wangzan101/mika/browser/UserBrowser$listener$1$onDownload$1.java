package com.wangzan101.mika.browser;

import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: UserBrowser.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.browser.UserBrowser$listener$1$onDownload$1", f = "UserBrowser.kt", i = {}, l = {731}, m = "invokeSuspend", n = {}, s = {})
final class UserBrowser$listener$1$onDownload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $contentDisposition;
    final /* synthetic */ String $mime;
    final /* synthetic */ String $url;
    final /* synthetic */ String $userAgent;
    int label;
    final /* synthetic */ UserBrowser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserBrowser$listener$1$onDownload$1(UserBrowser userBrowser, String str, String str2, String str3, String str4, Continuation<? super UserBrowser$listener$1$onDownload$1> continuation) {
        super(2, continuation);
        this.this$0 = userBrowser;
        this.$url = str;
        this.$userAgent = str2;
        this.$contentDisposition = str3;
        this.$mime = str4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserBrowser$listener$1$onDownload$1(this.this$0, this.$url, this.$userAgent, this.$contentDisposition, this.$mime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UserBrowser$listener$1$onDownload$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new UserBrowser$listener$1$onDownload$1$name$1(this.this$0, this.$url, this.$userAgent, this.$contentDisposition, this.$mime, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String str = (String) obj;
        this.this$0._notice.setValue(str != null ? UiTextKt.tr(R.string.browser_download_started, str) : UiTextKt.tr(R.string.browser_download_failed_start, new Object[0]));
        return Unit.INSTANCE;
    }
}
