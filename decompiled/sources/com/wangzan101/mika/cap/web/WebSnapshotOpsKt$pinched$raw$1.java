package com.wangzan101.mika.cap.web;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WebSnapshotOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.web.WebSnapshotOpsKt$pinched$raw$1", f = "WebSnapshotOps.kt", i = {}, l = {159}, m = "invokeSuspend", n = {}, s = {})
final class WebSnapshotOpsKt$pinched$raw$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ WebTab $tab;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebSnapshotOpsKt$pinched$raw$1(WebTab webTab, Continuation<? super WebSnapshotOpsKt$pinched$raw$1> continuation) {
        super(2, continuation);
        this.$tab = webTab;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WebSnapshotOpsKt$pinched$raw$1(this.$tab, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((WebSnapshotOpsKt$pinched$raw$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final WebTab webTab = this.$tab;
            this.L$0 = webTab;
            this.label = 1;
            WebSnapshotOpsKt$pinched$raw$1 webSnapshotOpsKt$pinched$raw$1 = this;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(webSnapshotOpsKt$pinched$raw$1), 1);
            cancellableContinuationImpl.initCancellability();
            final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
            webTab.getView().post(new Runnable() { // from class: com.wangzan101.mika.cap.web.WebSnapshotOpsKt$pinched$raw$1$1$1
                @Override // java.lang.Runnable
                public final void run() {
                    if (webTab.getDestroyed()) {
                        CancellableContinuation<String> cancellableContinuation = cancellableContinuationImpl2;
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m9749constructorimpl(null));
                    } else {
                        WebView view = webTab.getView();
                        final CancellableContinuation<String> cancellableContinuation2 = cancellableContinuationImpl2;
                        view.evaluateJavascript(WebScreen.PINCH_PROBE, new ValueCallback() { // from class: com.wangzan101.mika.cap.web.WebSnapshotOpsKt$pinched$raw$1$1$1.1
                            @Override // android.webkit.ValueCallback
                            public final void onReceiveValue(String str) {
                                CancellableContinuation<String> cancellableContinuation3 = cancellableContinuation2;
                                Result.Companion companion2 = Result.INSTANCE;
                                cancellableContinuation3.resumeWith(Result.m9749constructorimpl(str));
                            }
                        });
                    }
                }
            });
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(webSnapshotOpsKt$pinched$raw$1);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
