package com.wangzan101.mika.cap.web;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WebScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/cap/web/WebTab;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$navigate$tab$1", f = "WebScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class WebScreen$navigate$tab$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WebTab>, Object> {
    final /* synthetic */ boolean $newTab;
    final /* synthetic */ Ref.BooleanRef $opened;
    final /* synthetic */ WebTabPool $pool;
    final /* synthetic */ String $task;
    int label;
    final /* synthetic */ WebScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebScreen$navigate$tab$1(WebTabPool webTabPool, String str, boolean z, WebScreen webScreen, Ref.BooleanRef booleanRef, Continuation<? super WebScreen$navigate$tab$1> continuation) {
        super(2, continuation);
        this.$pool = webTabPool;
        this.$task = str;
        this.$newTab = z;
        this.this$0 = webScreen;
        this.$opened = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WebScreen$navigate$tab$1(this.$pool, this.$task, this.$newTab, this.this$0, this.$opened, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WebTab> continuation) {
        return ((WebScreen$navigate$tab$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        WebTab webTabCurrent = this.$pool.current(this.$task);
        if (webTabCurrent != null) {
            boolean z = this.$newTab;
            WebScreen webScreen = this.this$0;
            if (z || webTabCurrent.getCrashed() || WebSnapshotOpsKt.borrowed(webScreen, webTabCurrent)) {
                webTabCurrent = null;
            }
            if (webTabCurrent != null) {
                return webTabCurrent;
            }
        }
        WebTab webTabOpen = this.$pool.open(this.$task, null);
        this.$opened.element = true;
        return webTabOpen;
    }
}
