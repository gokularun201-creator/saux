package com.wangzan101.mika.self;

import com.wangzan101.mika.browser.AddressInput;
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

/* JADX INFO: compiled from: AndroidSelfPort.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.self.AndroidSelfPort$searchInBrowser$url$1", f = "AndroidSelfPort.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSelfPort$searchInBrowser$url$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ String $query;
    int label;
    final /* synthetic */ AndroidSelfPort this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSelfPort$searchInBrowser$url$1(AndroidSelfPort androidSelfPort, String str, Continuation<? super AndroidSelfPort$searchInBrowser$url$1> continuation) {
        super(2, continuation);
        this.this$0 = androidSelfPort;
        this.$query = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AndroidSelfPort$searchInBrowser$url$1(this.this$0, this.$query, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((AndroidSelfPort$searchInBrowser$url$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return AddressInput.INSTANCE.search(this.$query, UserBrowser.INSTANCE.of(this.this$0.app).getSearchEngine().getChoices().getValue().getSelected());
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
