package com.wangzan101.mika.cap.web;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WebReadOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/cap/web/WebTab;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.web.WebReadOpsKt$readInBackground$2$tab$1", f = "WebReadOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class WebReadOpsKt$readInBackground$2$tab$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WebTab>, Object> {
    final /* synthetic */ WebTabPool $pool;
    final /* synthetic */ String $task;
    final /* synthetic */ WebScreen $this_readInBackground;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebReadOpsKt$readInBackground$2$tab$1(WebTabPool webTabPool, String str, WebScreen webScreen, Continuation<? super WebReadOpsKt$readInBackground$2$tab$1> continuation) {
        super(2, continuation);
        this.$pool = webTabPool;
        this.$task = str;
        this.$this_readInBackground = webScreen;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WebReadOpsKt$readInBackground$2$tab$1(this.$pool, this.$task, this.$this_readInBackground, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WebTab> continuation) {
        return ((WebReadOpsKt$readInBackground$2$tab$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.$pool.openBackground(this.$task, this.$this_readInBackground.getHost().getWidth(), this.$this_readInBackground.getHost().getHeight());
    }
}
