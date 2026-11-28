package com.wangzan101.mika.cap.web;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: WebStack.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "", "max", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.web.WebStack$onDownload$2$1", f = "WebStack.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
final class WebStack$onDownload$2$1 extends SuspendLambda implements Function2<Long, Continuation<? super Pair<? extends byte[], ? extends String>>, Object> {
    final /* synthetic */ WebTab $tab;
    final /* synthetic */ String $url;
    /* synthetic */ long J$0;
    int label;
    final /* synthetic */ WebStack this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebStack$onDownload$2$1(WebStack webStack, WebTab webTab, String str, Continuation<? super WebStack$onDownload$2$1> continuation) {
        super(2, continuation);
        this.this$0 = webStack;
        this.$tab = webTab;
        this.$url = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WebStack$onDownload$2$1 webStack$onDownload$2$1 = new WebStack$onDownload$2$1(this.this$0, this.$tab, this.$url, continuation);
        webStack$onDownload$2$1.J$0 = ((Number) obj).longValue();
        return webStack$onDownload$2$1;
    }

    public final Object invoke(long j, Continuation<? super Pair<byte[], String>> continuation) {
        return ((WebStack$onDownload$2$1) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super Pair<? extends byte[], ? extends String>> continuation) {
        return invoke(l.longValue(), (Continuation<? super Pair<byte[], String>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws WebDownloads.BlobRefused {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long j = this.J$0;
            this.label = 1;
            obj = this.this$0.getScreen().readBlob$app_release(this.$tab, this.$url, j, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        PageScript.Blob blob = (PageScript.Blob) obj;
        if (blob instanceof PageScript.Blob.Ok) {
            PageScript.Blob.Ok ok = (PageScript.Blob.Ok) blob;
            return TuplesKt.to(ok.getBytes(), ok.getMime());
        }
        if (blob instanceof PageScript.Blob.Failed) {
            throw new WebDownloads.BlobRefused(((PageScript.Blob.Failed) blob).getError());
        }
        throw new NoWhenBranchMatchedException();
    }
}
