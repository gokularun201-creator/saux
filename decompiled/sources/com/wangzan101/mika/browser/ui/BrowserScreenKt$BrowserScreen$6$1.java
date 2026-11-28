package com.wangzan101.mika.browser.ui;

import androidx.compose.runtime.State;
import com.wangzan101.mika.browser.UserBrowser;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BrowserScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$6$1", f = "BrowserScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class BrowserScreenKt$BrowserScreen$6$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ UserBrowser $browser;
    final /* synthetic */ State<String> $notice$delegate;
    final /* synthetic */ Function1<String, Unit> $toast;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    BrowserScreenKt$BrowserScreen$6$1(State<String> state, Function1<? super String, Unit> function1, UserBrowser userBrowser, Continuation<? super BrowserScreenKt$BrowserScreen$6$1> continuation) {
        super(2, continuation);
        this.$notice$delegate = state;
        this.$toast = function1;
        this.$browser = userBrowser;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BrowserScreenKt$BrowserScreen$6$1(this.$notice$delegate, this.$toast, this.$browser, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BrowserScreenKt$BrowserScreen$6$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String strBrowserScreen$lambda$25 = BrowserScreenKt.BrowserScreen$lambda$25(this.$notice$delegate);
            if (strBrowserScreen$lambda$25 != null) {
                Function1<String, Unit> function1 = this.$toast;
                UserBrowser userBrowser = this.$browser;
                function1.invoke(strBrowserScreen$lambda$25);
                userBrowser.noticeShown();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
