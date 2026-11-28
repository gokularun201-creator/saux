package com.wangzan101.mika.browser.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.browser.BrowserDownload;
import com.wangzan101.mika.browser.BrowserDownloads;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BrowserDownloadsSheet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.browser.ui.BrowserDownloadsSheetKt$DownloadsSheet$1$1", f = "BrowserDownloadsSheet.kt", i = {}, l = {76, 78}, m = "invokeSuspend", n = {}, s = {})
final class BrowserDownloadsSheetKt$DownloadsSheet$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BrowserDownloads $downloads;
    final /* synthetic */ MutableState<List<BrowserDownload>> $items$delegate;
    final /* synthetic */ MutableState<Boolean> $loaded$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrowserDownloadsSheetKt$DownloadsSheet$1$1(BrowserDownloads browserDownloads, MutableState<List<BrowserDownload>> mutableState, MutableState<Boolean> mutableState2, Continuation<? super BrowserDownloadsSheetKt$DownloadsSheet$1$1> continuation) {
        super(2, continuation);
        this.$downloads = browserDownloads;
        this.$items$delegate = mutableState;
        this.$loaded$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BrowserDownloadsSheetKt$DownloadsSheet$1$1(this.$downloads, this.$items$delegate, this.$loaded$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BrowserDownloadsSheetKt$DownloadsSheet$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0035 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x004f A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x004d -> B:11:0x0023). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:4:0x000b
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L20
            if (r1 == r4) goto L18
            if (r1 != r3) goto L10
            goto L20
        L10:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L18:
            java.lang.Object r1 = r7.L$0
            androidx.compose.runtime.MutableState r1 = (androidx.compose.runtime.MutableState) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L36
        L20:
            kotlin.ResultKt.throwOnFailure(r8)
        L23:
            androidx.compose.runtime.MutableState<java.util.List<com.wangzan101.mika.browser.BrowserDownload>> r1 = r7.$items$delegate
            com.wangzan101.mika.browser.BrowserDownloads r8 = r7.$downloads
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r7.L$0 = r1
            r7.label = r4
            r6 = 0
            java.lang.Object r8 = com.wangzan101.mika.browser.BrowserDownloads.list$default(r8, r6, r5, r4, r2)
            if (r8 != r0) goto L36
            return r0
        L36:
            java.util.List r8 = (java.util.List) r8
            com.wangzan101.mika.browser.ui.BrowserDownloadsSheetKt.access$DownloadsSheet$lambda$2(r1, r8)
            androidx.compose.runtime.MutableState<java.lang.Boolean> r8 = r7.$loaded$delegate
            com.wangzan101.mika.browser.ui.BrowserDownloadsSheetKt.access$DownloadsSheet$lambda$5(r8, r4)
            r8 = r7
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r7.L$0 = r2
            r7.label = r3
            r5 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r5, r8)
            if (r8 != r0) goto L23
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.browser.ui.BrowserDownloadsSheetKt$DownloadsSheet$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
