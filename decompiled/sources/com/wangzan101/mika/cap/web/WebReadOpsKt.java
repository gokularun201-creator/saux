package com.wangzan101.mika.cap.web;

import androidx.core.app.NotificationCompat;
import androidx.core.view.MotionEventCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.cap.web.cdp.DesktopProfile;
import com.wangzan101.mika.core.cap.web.PageDigest;
import com.wangzan101.mika.core.cap.web.PageRead;
import com.wangzan101.mika.core.cap.web.PageText;
import com.wangzan101.mika.core.cap.web.SettlePolicy;
import com.wangzan101.mika.core.cap.web.WebBarrier;
import com.wangzan101.mika.core.cap.web.WebDialogOpen;
import com.wangzan101.mika.core.cap.web.WebTabCrashed;
import com.wangzan101.mika.core.cap.web.WebUrlPolicy;
import com.wangzan101.mika.core.screen.uistate.ScreenCheck;
import com.wangzan101.mika.settings.SkinSpec;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: WebReadOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\"\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0080@¢\u0006\u0002\u0010\u0007\u001a\"\u0010\b\u001a\u00020\t*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH\u0080@¢\u0006\u0002\u0010\f\u001a\"\u0010\r\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0080@¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"digestTab", "Lcom/wangzan101/mika/core/cap/web/PageText;", "Lcom/wangzan101/mika/cap/web/WebScreen;", "tab", "Lcom/wangzan101/mika/cap/web/WebTab;", "req", "Lcom/wangzan101/mika/core/cap/web/PageRead;", "(Lcom/wangzan101/mika/cap/web/WebScreen;Lcom/wangzan101/mika/cap/web/WebTab;Lcom/wangzan101/mika/core/cap/web/PageRead;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "contentStable", "", "capMs", "", "(Lcom/wangzan101/mika/cap/web/WebScreen;Lcom/wangzan101/mika/cap/web/WebTab;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readInBackground", ImagesContract.URL, "", "(Lcom/wangzan101/mika/cap/web/WebScreen;Lcom/wangzan101/mika/core/cap/web/PageRead;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WebReadOpsKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebReadOpsKt$digestTab$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebReadOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebReadOpsKt", f = "WebReadOps.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 7, 7, 7, 7, 7, 7}, l = {MotionEventCompat.AXIS_GENERIC_12, 44, 45, MotionEventCompat.AXIS_GENERIC_16, 49, 49, 63, 53, 63, 63}, m = "digestTab", n = {"$this$digestTab", "tab", "req", "s", "$this$digestTab", "tab", "req", "s", "$this$digestTab", "tab", "req", "s", "lazy", "$this$digestTab", "tab", "req", "s", "lazy", "$this$digestTab", "tab", "s", "lazy", "s", "lazy", "req", "s", "lazy", "d", "r", NotificationCompat.CATEGORY_STATUS}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebReadOpsKt.digestTab(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebReadOpsKt$readInBackground$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebReadOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebReadOpsKt", f = "WebReadOps.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 6, 7}, l = {103, 80, 83, DesktopProfile.WINDOW_CHROME_PX, SkinSpec.MAX_SCRIM, 94, 98, 98}, m = "readInBackground", n = {"$this$readInBackground", "req", ImagesContract.URL, "pool", "task", "$this$withPermit$iv", "$this$readInBackground", "req", ImagesContract.URL, "pool", "$this$withPermit$iv", "$this$readInBackground", "req", ImagesContract.URL, "pool", "$this$withPermit$iv", "tab", "$this$readInBackground", "req", ImagesContract.URL, "pool", "$this$withPermit$iv", "tab", "$this$readInBackground", "req", ImagesContract.URL, "pool", "$this$withPermit$iv", "tab", ImagesContract.URL, "pool", "$this$withPermit$iv", "tab", "$this$withPermit$iv", "$this$withPermit$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$0", "L$0"})
    static final class C10901 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C10901(Continuation<? super C10901> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebReadOpsKt.readInBackground(null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:101:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:104:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:106:0x02d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:107:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:110:0x02dc A[Catch: all -> 0x00d5, TRY_ENTER, TryCatch #0 {all -> 0x00d5, blocks: (B:15:0x0061, B:89:0x0229, B:94:0x0232, B:98:0x0290, B:102:0x02aa, B:19:0x007d, B:77:0x01bd, B:22:0x0095, B:69:0x01a4, B:73:0x01aa, B:25:0x00b0, B:63:0x0186, B:66:0x0190, B:83:0x01ef, B:85:0x020f, B:110:0x02dc, B:111:0x02e5, B:28:0x00ce, B:59:0x016b, B:55:0x0152), top: B:117:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:113:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:115:0x02fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x014c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0152 A[Catch: all -> 0x00d5, TRY_ENTER, TryCatch #0 {all -> 0x00d5, blocks: (B:15:0x0061, B:89:0x0229, B:94:0x0232, B:98:0x0290, B:102:0x02aa, B:19:0x007d, B:77:0x01bd, B:22:0x0095, B:69:0x01a4, B:73:0x01aa, B:25:0x00b0, B:63:0x0186, B:66:0x0190, B:83:0x01ef, B:85:0x020f, B:110:0x02dc, B:111:0x02e5, B:28:0x00ce, B:59:0x016b, B:55:0x0152), top: B:117:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0167 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x017e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x017f  */
    /* JADX WARN: Code duplicated, block: B:65:0x018e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0190 A[Catch: all -> 0x00d5, TryCatch #0 {all -> 0x00d5, blocks: (B:15:0x0061, B:89:0x0229, B:94:0x0232, B:98:0x0290, B:102:0x02aa, B:19:0x007d, B:77:0x01bd, B:22:0x0095, B:69:0x01a4, B:73:0x01aa, B:25:0x00b0, B:63:0x0186, B:66:0x0190, B:83:0x01ef, B:85:0x020f, B:110:0x02dc, B:111:0x02e5, B:28:0x00ce, B:59:0x016b, B:55:0x0152), top: B:117:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:75:0x01bb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:79:0x01de  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:83:0x01ef A[Catch: all -> 0x00d5, TRY_ENTER, TryCatch #0 {all -> 0x00d5, blocks: (B:15:0x0061, B:89:0x0229, B:94:0x0232, B:98:0x0290, B:102:0x02aa, B:19:0x007d, B:77:0x01bd, B:22:0x0095, B:69:0x01a4, B:73:0x01aa, B:25:0x00b0, B:63:0x0186, B:66:0x0190, B:83:0x01ef, B:85:0x020f, B:110:0x02dc, B:111:0x02e5, B:28:0x00ce, B:59:0x016b, B:55:0x0152), top: B:117:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:85:0x020f A[Catch: all -> 0x00d5, TryCatch #0 {all -> 0x00d5, blocks: (B:15:0x0061, B:89:0x0229, B:94:0x0232, B:98:0x0290, B:102:0x02aa, B:19:0x007d, B:77:0x01bd, B:22:0x0095, B:69:0x01a4, B:73:0x01aa, B:25:0x00b0, B:63:0x0186, B:66:0x0190, B:83:0x01ef, B:85:0x020f, B:110:0x02dc, B:111:0x02e5, B:28:0x00ce, B:59:0x016b, B:55:0x0152), top: B:117:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0225 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x0226  */
    /* JADX WARN: Code duplicated, block: B:91:0x022d  */
    /* JADX WARN: Code duplicated, block: B:92:0x022e  */
    /* JADX WARN: Code duplicated, block: B:96:0x028b  */
    /* JADX WARN: Code duplicated, block: B:97:0x028e  */
    public static final Object digestTab(WebScreen webScreen, WebTab webTab, PageRead pageRead, Continuation<? super PageText> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        PageScript pageScriptScript$app_release;
        PageRead pageRead2;
        String str;
        Object objStartLazy;
        Object objDigest;
        PageRead pageRead3;
        WebScreen webScreen2;
        WebTab webTab2;
        JsonObject jsonObject;
        PageDigest.Digest digest;
        PageDigest.Rendered renderedRender;
        Integer httpErrorStatus;
        String url;
        Object objUrl$app_release;
        PageDigest.Rendered rendered;
        Integer num;
        String str2;
        String str3;
        PageText pageText;
        int iMin;
        boolean z;
        Integer numBoxInt;
        Integer num2;
        PageText pageText2;
        PageText pageText3;
        String str4;
        WebScreen webScreen3 = webScreen;
        WebTab webTab3 = webTab;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objUrl$app_release2 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String str5 = "";
        try {
            try {
                switch (anonymousClass1.label) {
                    case 0:
                        ResultKt.throwOnFailure(objUrl$app_release2);
                        pageScriptScript$app_release = webScreen.script$app_release(webTab);
                        if (pageRead.getLazy() && pageRead.getOffset() == 0) {
                            anonymousClass1.L$0 = webScreen3;
                            anonymousClass1.L$1 = webTab3;
                            pageRead2 = pageRead;
                            anonymousClass1.L$2 = pageRead2;
                            anonymousClass1.L$3 = pageScriptScript$app_release;
                            anonymousClass1.label = 1;
                            if (contentStable(webScreen3, webTab3, 4000L, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            anonymousClass1.L$0 = webScreen3;
                            anonymousClass1.L$1 = webTab3;
                            anonymousClass1.L$2 = pageRead2;
                            anonymousClass1.L$3 = pageScriptScript$app_release;
                            anonymousClass1.label = 2;
                            objStartLazy = pageScriptScript$app_release.startLazy(anonymousClass1);
                            if (objStartLazy == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str = (String) objStartLazy;
                            if (str != null) {
                                anonymousClass1.L$0 = webScreen3;
                                anonymousClass1.L$1 = webTab3;
                                anonymousClass1.L$2 = pageRead2;
                                anonymousClass1.L$3 = pageScriptScript$app_release;
                                anonymousClass1.L$4 = str;
                                anonymousClass1.label = 3;
                                if (contentStable(webScreen3, webTab3, 2500L, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        } else {
                            pageRead2 = pageRead;
                            str = null;
                        }
                        anonymousClass1.L$0 = webScreen3;
                        anonymousClass1.L$1 = webTab3;
                        anonymousClass1.L$2 = pageRead2;
                        anonymousClass1.L$3 = pageScriptScript$app_release;
                        anonymousClass1.L$4 = str;
                        anonymousClass1.label = 4;
                        objDigest = pageScriptScript$app_release.digest(anonymousClass1);
                        if (objDigest == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        pageRead3 = pageRead2;
                        objUrl$app_release2 = objDigest;
                        WebTab webTab4 = webTab3;
                        webScreen2 = webScreen3;
                        webTab2 = webTab4;
                        jsonObject = (JsonObject) objUrl$app_release2;
                        if (webTab2.getCrashed()) {
                            throw new WebTabCrashed(webTab2.getId());
                        }
                        if (jsonObject == null) {
                            anonymousClass1.L$0 = webScreen2;
                            anonymousClass1.L$1 = webTab2;
                            anonymousClass1.L$2 = pageScriptScript$app_release;
                            anonymousClass1.L$3 = str;
                            anonymousClass1.L$4 = null;
                            anonymousClass1.label = 5;
                            objUrl$app_release2 = webScreen2.url$app_release(webTab2, anonymousClass1);
                            if (objUrl$app_release2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str2 = (String) objUrl$app_release2;
                            if (str2 == null) {
                                str5 = str2;
                            }
                            anonymousClass1.L$0 = pageScriptScript$app_release;
                            anonymousClass1.L$1 = str;
                            anonymousClass1.L$2 = str5;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.label = 6;
                            objUrl$app_release2 = webScreen2.title$app_release(webTab2, anonymousClass1);
                            if (objUrl$app_release2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str3 = str5;
                            pageText = new PageText(str3, (String) objUrl$app_release2, "", CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, null, null, null, 384, null);
                            if (str == null) {
                                return pageText;
                            }
                            anonymousClass1.L$0 = pageText;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.label = 7;
                            if (pageScriptScript$app_release.endLazy(str, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return pageText;
                        }
                        digest = PageDigest.INSTANCE.parse(jsonObject);
                        renderedRender = PageDigest.INSTANCE.render(digest, pageRead3.getUnfold());
                        httpErrorStatus = webTab2.getHttpErrorStatus();
                        url = digest.getUrl();
                        if (url.length() == 0) {
                            anonymousClass1.L$0 = pageRead3;
                            anonymousClass1.L$1 = pageScriptScript$app_release;
                            anonymousClass1.L$2 = str;
                            anonymousClass1.L$3 = digest;
                            anonymousClass1.L$4 = renderedRender;
                            anonymousClass1.L$5 = httpErrorStatus;
                            anonymousClass1.label = 8;
                            objUrl$app_release = webScreen2.url$app_release(webTab2, anonymousClass1);
                            if (objUrl$app_release == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            rendered = renderedRender;
                            objUrl$app_release2 = objUrl$app_release;
                            num = httpErrorStatus;
                            str4 = (String) objUrl$app_release2;
                            if (str4 == null) {
                                str5 = str4;
                            }
                            httpErrorStatus = num;
                            renderedRender = rendered;
                            url = str5;
                        }
                        String str6 = url;
                        ScreenCheck screenCheckClassify = WebBarrier.INSTANCE.classify(PageDigest.INSTANCE.barrierFacts(digest, httpErrorStatus, WebUrlPolicy.INSTANCE.host(str6)));
                        int iCoerceIn = RangesKt.coerceIn(pageRead3.getOffset(), 0, renderedRender.getText().length());
                        iMin = Math.min(renderedRender.getText().length(), pageRead3.getMaxChars() + iCoerceIn);
                        String title = digest.getTitle();
                        String strSubstring = renderedRender.getText().substring(iCoerceIn, iMin);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        List<Pair<String, String>> links = renderedRender.getLinks();
                        List<Pair<String, String>> images = digest.getImages();
                        if (iMin < renderedRender.getText().length()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        numBoxInt = Boxing.boxInt(iMin);
                        if (numBoxInt.intValue() < renderedRender.getText().length()) {
                            num2 = numBoxInt;
                        } else {
                            num2 = null;
                        }
                        pageText2 = new PageText(str6, title, strSubstring, links, images, z, num2, PageDigest.INSTANCE.quality(digest, renderedRender, screenCheckClassify, httpErrorStatus), null, 256, null);
                        if (str != null) {
                            return pageText2;
                        }
                        anonymousClass1.L$0 = pageText2;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.L$4 = null;
                        anonymousClass1.L$5 = null;
                        anonymousClass1.label = 9;
                        if (pageScriptScript$app_release.endLazy(str, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        pageText3 = pageText2;
                        return pageText3;
                    case 1:
                        pageScriptScript$app_release = (PageScript) anonymousClass1.L$3;
                        PageRead pageRead4 = (PageRead) anonymousClass1.L$2;
                        webTab3 = (WebTab) anonymousClass1.L$1;
                        WebScreen webScreen4 = (WebScreen) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objUrl$app_release2);
                        pageRead2 = pageRead4;
                        webScreen3 = webScreen4;
                        anonymousClass1.L$0 = webScreen3;
                        anonymousClass1.L$1 = webTab3;
                        anonymousClass1.L$2 = pageRead2;
                        anonymousClass1.L$3 = pageScriptScript$app_release;
                        anonymousClass1.label = 2;
                        objStartLazy = pageScriptScript$app_release.startLazy(anonymousClass1);
                        if (objStartLazy == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str = (String) objStartLazy;
                        if (str != null) {
                            anonymousClass1.L$0 = webScreen3;
                            anonymousClass1.L$1 = webTab3;
                            anonymousClass1.L$2 = pageRead2;
                            anonymousClass1.L$3 = pageScriptScript$app_release;
                            anonymousClass1.L$4 = str;
                            anonymousClass1.label = 3;
                            if (contentStable(webScreen3, webTab3, 2500L, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        anonymousClass1.L$0 = webScreen3;
                        anonymousClass1.L$1 = webTab3;
                        anonymousClass1.L$2 = pageRead2;
                        anonymousClass1.L$3 = pageScriptScript$app_release;
                        anonymousClass1.L$4 = str;
                        anonymousClass1.label = 4;
                        objDigest = pageScriptScript$app_release.digest(anonymousClass1);
                        if (objDigest == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        pageRead3 = pageRead2;
                        objUrl$app_release2 = objDigest;
                        WebTab webTab5 = webTab3;
                        webScreen2 = webScreen3;
                        webTab2 = webTab5;
                        jsonObject = (JsonObject) objUrl$app_release2;
                        if (webTab2.getCrashed()) {
                            throw new WebTabCrashed(webTab2.getId());
                        }
                        if (jsonObject == null) {
                            anonymousClass1.L$0 = webScreen2;
                            anonymousClass1.L$1 = webTab2;
                            anonymousClass1.L$2 = pageScriptScript$app_release;
                            anonymousClass1.L$3 = str;
                            anonymousClass1.L$4 = null;
                            anonymousClass1.label = 5;
                            objUrl$app_release2 = webScreen2.url$app_release(webTab2, anonymousClass1);
                            if (objUrl$app_release2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str2 = (String) objUrl$app_release2;
                            if (str2 == null) {
                                str5 = str2;
                            }
                            anonymousClass1.L$0 = pageScriptScript$app_release;
                            anonymousClass1.L$1 = str;
                            anonymousClass1.L$2 = str5;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.label = 6;
                            objUrl$app_release2 = webScreen2.title$app_release(webTab2, anonymousClass1);
                            if (objUrl$app_release2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str3 = str5;
                            pageText = new PageText(str3, (String) objUrl$app_release2, "", CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, null, null, null, 384, null);
                            if (str == null) {
                                return pageText;
                            }
                            anonymousClass1.L$0 = pageText;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.label = 7;
                            if (pageScriptScript$app_release.endLazy(str, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return pageText;
                        }
                        digest = PageDigest.INSTANCE.parse(jsonObject);
                        renderedRender = PageDigest.INSTANCE.render(digest, pageRead3.getUnfold());
                        httpErrorStatus = webTab2.getHttpErrorStatus();
                        url = digest.getUrl();
                        if (url.length() == 0) {
                            anonymousClass1.L$0 = pageRead3;
                            anonymousClass1.L$1 = pageScriptScript$app_release;
                            anonymousClass1.L$2 = str;
                            anonymousClass1.L$3 = digest;
                            anonymousClass1.L$4 = renderedRender;
                            anonymousClass1.L$5 = httpErrorStatus;
                            anonymousClass1.label = 8;
                            objUrl$app_release = webScreen2.url$app_release(webTab2, anonymousClass1);
                            if (objUrl$app_release == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            rendered = renderedRender;
                            objUrl$app_release2 = objUrl$app_release;
                            num = httpErrorStatus;
                            str4 = (String) objUrl$app_release2;
                            if (str4 == null) {
                                str5 = str4;
                            }
                            httpErrorStatus = num;
                            renderedRender = rendered;
                            url = str5;
                        }
                        String str7 = url;
                        ScreenCheck screenCheckClassify2 = WebBarrier.INSTANCE.classify(PageDigest.INSTANCE.barrierFacts(digest, httpErrorStatus, WebUrlPolicy.INSTANCE.host(str7)));
                        int iCoerceIn2 = RangesKt.coerceIn(pageRead3.getOffset(), 0, renderedRender.getText().length());
                        iMin = Math.min(renderedRender.getText().length(), pageRead3.getMaxChars() + iCoerceIn2);
                        String title2 = digest.getTitle();
                        String strSubstring2 = renderedRender.getText().substring(iCoerceIn2, iMin);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        List<Pair<String, String>> links2 = renderedRender.getLinks();
                        List<Pair<String, String>> images2 = digest.getImages();
                        if (iMin < renderedRender.getText().length()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        numBoxInt = Boxing.boxInt(iMin);
                        if (numBoxInt.intValue() < renderedRender.getText().length()) {
                            num2 = numBoxInt;
                        } else {
                            num2 = null;
                        }
                        pageText2 = new PageText(str7, title2, strSubstring2, links2, images2, z, num2, PageDigest.INSTANCE.quality(digest, renderedRender, screenCheckClassify2, httpErrorStatus), null, 256, null);
                        if (str != null) {
                            return pageText2;
                        }
                        anonymousClass1.L$0 = pageText2;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.L$4 = null;
                        anonymousClass1.L$5 = null;
                        anonymousClass1.label = 9;
                        if (pageScriptScript$app_release.endLazy(str, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        pageText3 = pageText2;
                        return pageText3;
                    case 2:
                        pageScriptScript$app_release = (PageScript) anonymousClass1.L$3;
                        PageRead pageRead5 = (PageRead) anonymousClass1.L$2;
                        webTab3 = (WebTab) anonymousClass1.L$1;
                        WebScreen webScreen5 = (WebScreen) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objUrl$app_release2);
                        pageRead2 = pageRead5;
                        webScreen3 = webScreen5;
                        objStartLazy = objUrl$app_release2;
                        str = (String) objStartLazy;
                        if (str != null) {
                            anonymousClass1.L$0 = webScreen3;
                            anonymousClass1.L$1 = webTab3;
                            anonymousClass1.L$2 = pageRead2;
                            anonymousClass1.L$3 = pageScriptScript$app_release;
                            anonymousClass1.L$4 = str;
                            anonymousClass1.label = 3;
                            if (contentStable(webScreen3, webTab3, 2500L, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        anonymousClass1.L$0 = webScreen3;
                        anonymousClass1.L$1 = webTab3;
                        anonymousClass1.L$2 = pageRead2;
                        anonymousClass1.L$3 = pageScriptScript$app_release;
                        anonymousClass1.L$4 = str;
                        anonymousClass1.label = 4;
                        objDigest = pageScriptScript$app_release.digest(anonymousClass1);
                        if (objDigest == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        pageRead3 = pageRead2;
                        objUrl$app_release2 = objDigest;
                        WebTab webTab6 = webTab3;
                        webScreen2 = webScreen3;
                        webTab2 = webTab6;
                        jsonObject = (JsonObject) objUrl$app_release2;
                        if (webTab2.getCrashed()) {
                            throw new WebTabCrashed(webTab2.getId());
                        }
                        if (jsonObject == null) {
                            anonymousClass1.L$0 = webScreen2;
                            anonymousClass1.L$1 = webTab2;
                            anonymousClass1.L$2 = pageScriptScript$app_release;
                            anonymousClass1.L$3 = str;
                            anonymousClass1.L$4 = null;
                            anonymousClass1.label = 5;
                            objUrl$app_release2 = webScreen2.url$app_release(webTab2, anonymousClass1);
                            if (objUrl$app_release2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str2 = (String) objUrl$app_release2;
                            if (str2 == null) {
                                str5 = str2;
                            }
                            anonymousClass1.L$0 = pageScriptScript$app_release;
                            anonymousClass1.L$1 = str;
                            anonymousClass1.L$2 = str5;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.label = 6;
                            objUrl$app_release2 = webScreen2.title$app_release(webTab2, anonymousClass1);
                            if (objUrl$app_release2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str3 = str5;
                            pageText = new PageText(str3, (String) objUrl$app_release2, "", CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, null, null, null, 384, null);
                            if (str == null) {
                                return pageText;
                            }
                            anonymousClass1.L$0 = pageText;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.label = 7;
                            if (pageScriptScript$app_release.endLazy(str, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return pageText;
                        }
                        digest = PageDigest.INSTANCE.parse(jsonObject);
                        renderedRender = PageDigest.INSTANCE.render(digest, pageRead3.getUnfold());
                        httpErrorStatus = webTab2.getHttpErrorStatus();
                        url = digest.getUrl();
                        if (url.length() == 0) {
                            anonymousClass1.L$0 = pageRead3;
                            anonymousClass1.L$1 = pageScriptScript$app_release;
                            anonymousClass1.L$2 = str;
                            anonymousClass1.L$3 = digest;
                            anonymousClass1.L$4 = renderedRender;
                            anonymousClass1.L$5 = httpErrorStatus;
                            anonymousClass1.label = 8;
                            objUrl$app_release = webScreen2.url$app_release(webTab2, anonymousClass1);
                            if (objUrl$app_release == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            rendered = renderedRender;
                            objUrl$app_release2 = objUrl$app_release;
                            num = httpErrorStatus;
                            str4 = (String) objUrl$app_release2;
                            if (str4 == null) {
                                str5 = str4;
                            }
                            httpErrorStatus = num;
                            renderedRender = rendered;
                            url = str5;
                        }
                        String str8 = url;
                        ScreenCheck screenCheckClassify3 = WebBarrier.INSTANCE.classify(PageDigest.INSTANCE.barrierFacts(digest, httpErrorStatus, WebUrlPolicy.INSTANCE.host(str8)));
                        int iCoerceIn3 = RangesKt.coerceIn(pageRead3.getOffset(), 0, renderedRender.getText().length());
                        iMin = Math.min(renderedRender.getText().length(), pageRead3.getMaxChars() + iCoerceIn3);
                        String title3 = digest.getTitle();
                        String strSubstring3 = renderedRender.getText().substring(iCoerceIn3, iMin);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        List<Pair<String, String>> links3 = renderedRender.getLinks();
                        List<Pair<String, String>> images3 = digest.getImages();
                        if (iMin < renderedRender.getText().length()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        numBoxInt = Boxing.boxInt(iMin);
                        if (numBoxInt.intValue() < renderedRender.getText().length()) {
                            num2 = numBoxInt;
                        } else {
                            num2 = null;
                        }
                        pageText2 = new PageText(str8, title3, strSubstring3, links3, images3, z, num2, PageDigest.INSTANCE.quality(digest, renderedRender, screenCheckClassify3, httpErrorStatus), null, 256, null);
                        if (str != null) {
                            return pageText2;
                        }
                        anonymousClass1.L$0 = pageText2;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.L$4 = null;
                        anonymousClass1.L$5 = null;
                        anonymousClass1.label = 9;
                        if (pageScriptScript$app_release.endLazy(str, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        pageText3 = pageText2;
                        return pageText3;
                    case 3:
                        str = (String) anonymousClass1.L$4;
                        pageScriptScript$app_release = (PageScript) anonymousClass1.L$3;
                        PageRead pageRead6 = (PageRead) anonymousClass1.L$2;
                        webTab3 = (WebTab) anonymousClass1.L$1;
                        WebScreen webScreen6 = (WebScreen) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objUrl$app_release2);
                        pageRead2 = pageRead6;
                        webScreen3 = webScreen6;
                        anonymousClass1.L$0 = webScreen3;
                        anonymousClass1.L$1 = webTab3;
                        anonymousClass1.L$2 = pageRead2;
                        anonymousClass1.L$3 = pageScriptScript$app_release;
                        anonymousClass1.L$4 = str;
                        anonymousClass1.label = 4;
                        objDigest = pageScriptScript$app_release.digest(anonymousClass1);
                        if (objDigest == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        pageRead3 = pageRead2;
                        objUrl$app_release2 = objDigest;
                        WebTab webTab7 = webTab3;
                        webScreen2 = webScreen3;
                        webTab2 = webTab7;
                        jsonObject = (JsonObject) objUrl$app_release2;
                        if (webTab2.getCrashed()) {
                            throw new WebTabCrashed(webTab2.getId());
                        }
                        if (jsonObject == null) {
                            anonymousClass1.L$0 = webScreen2;
                            anonymousClass1.L$1 = webTab2;
                            anonymousClass1.L$2 = pageScriptScript$app_release;
                            anonymousClass1.L$3 = str;
                            anonymousClass1.L$4 = null;
                            anonymousClass1.label = 5;
                            objUrl$app_release2 = webScreen2.url$app_release(webTab2, anonymousClass1);
                            if (objUrl$app_release2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str2 = (String) objUrl$app_release2;
                            if (str2 == null) {
                                str5 = str2;
                            }
                            anonymousClass1.L$0 = pageScriptScript$app_release;
                            anonymousClass1.L$1 = str;
                            anonymousClass1.L$2 = str5;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.label = 6;
                            objUrl$app_release2 = webScreen2.title$app_release(webTab2, anonymousClass1);
                            if (objUrl$app_release2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str3 = str5;
                            pageText = new PageText(str3, (String) objUrl$app_release2, "", CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, null, null, null, 384, null);
                            if (str == null) {
                                return pageText;
                            }
                            anonymousClass1.L$0 = pageText;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.label = 7;
                            if (pageScriptScript$app_release.endLazy(str, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return pageText;
                        }
                        digest = PageDigest.INSTANCE.parse(jsonObject);
                        renderedRender = PageDigest.INSTANCE.render(digest, pageRead3.getUnfold());
                        httpErrorStatus = webTab2.getHttpErrorStatus();
                        url = digest.getUrl();
                        if (url.length() == 0) {
                            anonymousClass1.L$0 = pageRead3;
                            anonymousClass1.L$1 = pageScriptScript$app_release;
                            anonymousClass1.L$2 = str;
                            anonymousClass1.L$3 = digest;
                            anonymousClass1.L$4 = renderedRender;
                            anonymousClass1.L$5 = httpErrorStatus;
                            anonymousClass1.label = 8;
                            objUrl$app_release = webScreen2.url$app_release(webTab2, anonymousClass1);
                            if (objUrl$app_release == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            rendered = renderedRender;
                            objUrl$app_release2 = objUrl$app_release;
                            num = httpErrorStatus;
                            str4 = (String) objUrl$app_release2;
                            if (str4 == null) {
                                str5 = str4;
                            }
                            httpErrorStatus = num;
                            renderedRender = rendered;
                            url = str5;
                        }
                        String str9 = url;
                        ScreenCheck screenCheckClassify4 = WebBarrier.INSTANCE.classify(PageDigest.INSTANCE.barrierFacts(digest, httpErrorStatus, WebUrlPolicy.INSTANCE.host(str9)));
                        int iCoerceIn4 = RangesKt.coerceIn(pageRead3.getOffset(), 0, renderedRender.getText().length());
                        iMin = Math.min(renderedRender.getText().length(), pageRead3.getMaxChars() + iCoerceIn4);
                        String title4 = digest.getTitle();
                        String strSubstring4 = renderedRender.getText().substring(iCoerceIn4, iMin);
                        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                        List<Pair<String, String>> links4 = renderedRender.getLinks();
                        List<Pair<String, String>> images4 = digest.getImages();
                        if (iMin < renderedRender.getText().length()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        numBoxInt = Boxing.boxInt(iMin);
                        if (numBoxInt.intValue() < renderedRender.getText().length()) {
                            num2 = numBoxInt;
                        } else {
                            num2 = null;
                        }
                        pageText2 = new PageText(str9, title4, strSubstring4, links4, images4, z, num2, PageDigest.INSTANCE.quality(digest, renderedRender, screenCheckClassify4, httpErrorStatus), null, 256, null);
                        if (str != null) {
                            return pageText2;
                        }
                        anonymousClass1.L$0 = pageText2;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.L$4 = null;
                        anonymousClass1.L$5 = null;
                        anonymousClass1.label = 9;
                        if (pageScriptScript$app_release.endLazy(str, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        pageText3 = pageText2;
                        return pageText3;
                    case 4:
                        str = (String) anonymousClass1.L$4;
                        pageScriptScript$app_release = (PageScript) anonymousClass1.L$3;
                        PageRead pageRead7 = (PageRead) anonymousClass1.L$2;
                        WebTab webTab8 = (WebTab) anonymousClass1.L$1;
                        WebScreen webScreen7 = (WebScreen) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objUrl$app_release2);
                        pageRead3 = pageRead7;
                        webTab2 = webTab8;
                        webScreen2 = webScreen7;
                        jsonObject = (JsonObject) objUrl$app_release2;
                        if (webTab2.getCrashed()) {
                            throw new WebTabCrashed(webTab2.getId());
                        }
                        if (jsonObject == null) {
                            anonymousClass1.L$0 = webScreen2;
                            anonymousClass1.L$1 = webTab2;
                            anonymousClass1.L$2 = pageScriptScript$app_release;
                            anonymousClass1.L$3 = str;
                            anonymousClass1.L$4 = null;
                            anonymousClass1.label = 5;
                            objUrl$app_release2 = webScreen2.url$app_release(webTab2, anonymousClass1);
                            if (objUrl$app_release2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str2 = (String) objUrl$app_release2;
                            if (str2 == null) {
                                str5 = str2;
                            }
                            anonymousClass1.L$0 = pageScriptScript$app_release;
                            anonymousClass1.L$1 = str;
                            anonymousClass1.L$2 = str5;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.label = 6;
                            objUrl$app_release2 = webScreen2.title$app_release(webTab2, anonymousClass1);
                            if (objUrl$app_release2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str3 = str5;
                            pageText = new PageText(str3, (String) objUrl$app_release2, "", CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, null, null, null, 384, null);
                            if (str == null) {
                                return pageText;
                            }
                            anonymousClass1.L$0 = pageText;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.label = 7;
                            if (pageScriptScript$app_release.endLazy(str, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return pageText;
                        }
                        digest = PageDigest.INSTANCE.parse(jsonObject);
                        renderedRender = PageDigest.INSTANCE.render(digest, pageRead3.getUnfold());
                        httpErrorStatus = webTab2.getHttpErrorStatus();
                        url = digest.getUrl();
                        if (url.length() == 0) {
                            anonymousClass1.L$0 = pageRead3;
                            anonymousClass1.L$1 = pageScriptScript$app_release;
                            anonymousClass1.L$2 = str;
                            anonymousClass1.L$3 = digest;
                            anonymousClass1.L$4 = renderedRender;
                            anonymousClass1.L$5 = httpErrorStatus;
                            anonymousClass1.label = 8;
                            objUrl$app_release = webScreen2.url$app_release(webTab2, anonymousClass1);
                            if (objUrl$app_release == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            rendered = renderedRender;
                            objUrl$app_release2 = objUrl$app_release;
                            num = httpErrorStatus;
                            str4 = (String) objUrl$app_release2;
                            if (str4 == null) {
                                str5 = str4;
                            }
                            httpErrorStatus = num;
                            renderedRender = rendered;
                            url = str5;
                        }
                        String str10 = url;
                        ScreenCheck screenCheckClassify5 = WebBarrier.INSTANCE.classify(PageDigest.INSTANCE.barrierFacts(digest, httpErrorStatus, WebUrlPolicy.INSTANCE.host(str10)));
                        int iCoerceIn5 = RangesKt.coerceIn(pageRead3.getOffset(), 0, renderedRender.getText().length());
                        iMin = Math.min(renderedRender.getText().length(), pageRead3.getMaxChars() + iCoerceIn5);
                        String title5 = digest.getTitle();
                        String strSubstring5 = renderedRender.getText().substring(iCoerceIn5, iMin);
                        Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                        List<Pair<String, String>> links5 = renderedRender.getLinks();
                        List<Pair<String, String>> images5 = digest.getImages();
                        if (iMin < renderedRender.getText().length()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        numBoxInt = Boxing.boxInt(iMin);
                        if (numBoxInt.intValue() < renderedRender.getText().length()) {
                            num2 = numBoxInt;
                        } else {
                            num2 = null;
                        }
                        pageText2 = new PageText(str10, title5, strSubstring5, links5, images5, z, num2, PageDigest.INSTANCE.quality(digest, renderedRender, screenCheckClassify5, httpErrorStatus), null, 256, null);
                        if (str != null) {
                            return pageText2;
                        }
                        anonymousClass1.L$0 = pageText2;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.L$4 = null;
                        anonymousClass1.L$5 = null;
                        anonymousClass1.label = 9;
                        if (pageScriptScript$app_release.endLazy(str, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        pageText3 = pageText2;
                        return pageText3;
                    case 5:
                        str = (String) anonymousClass1.L$3;
                        pageScriptScript$app_release = (PageScript) anonymousClass1.L$2;
                        webTab2 = (WebTab) anonymousClass1.L$1;
                        webScreen2 = (WebScreen) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objUrl$app_release2);
                        str2 = (String) objUrl$app_release2;
                        if (str2 == null) {
                            str5 = str2;
                        }
                        anonymousClass1.L$0 = pageScriptScript$app_release;
                        anonymousClass1.L$1 = str;
                        anonymousClass1.L$2 = str5;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.label = 6;
                        objUrl$app_release2 = webScreen2.title$app_release(webTab2, anonymousClass1);
                        if (objUrl$app_release2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str3 = str5;
                        pageText = new PageText(str3, (String) objUrl$app_release2, "", CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, null, null, null, 384, null);
                        if (str == null) {
                            return pageText;
                        }
                        anonymousClass1.L$0 = pageText;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.label = 7;
                        if (pageScriptScript$app_release.endLazy(str, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return pageText;
                    case 6:
                        String str11 = (String) anonymousClass1.L$2;
                        str = (String) anonymousClass1.L$1;
                        pageScriptScript$app_release = (PageScript) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objUrl$app_release2);
                        str3 = str11;
                        pageText = new PageText(str3, (String) objUrl$app_release2, "", CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, null, null, null, 384, null);
                        if (str == null) {
                            return pageText;
                        }
                        anonymousClass1.L$0 = pageText;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.label = 7;
                        if (pageScriptScript$app_release.endLazy(str, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return pageText;
                    case 7:
                        PageText pageText4 = (PageText) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objUrl$app_release2);
                        return pageText4;
                    case 8:
                        num = (Integer) anonymousClass1.L$5;
                        rendered = (PageDigest.Rendered) anonymousClass1.L$4;
                        digest = (PageDigest.Digest) anonymousClass1.L$3;
                        str = (String) anonymousClass1.L$2;
                        pageScriptScript$app_release = (PageScript) anonymousClass1.L$1;
                        pageRead3 = (PageRead) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objUrl$app_release2);
                        str4 = (String) objUrl$app_release2;
                        if (str4 == null) {
                            str5 = str4;
                        }
                        httpErrorStatus = num;
                        renderedRender = rendered;
                        url = str5;
                        String str12 = url;
                        ScreenCheck screenCheckClassify6 = WebBarrier.INSTANCE.classify(PageDigest.INSTANCE.barrierFacts(digest, httpErrorStatus, WebUrlPolicy.INSTANCE.host(str12)));
                        int iCoerceIn6 = RangesKt.coerceIn(pageRead3.getOffset(), 0, renderedRender.getText().length());
                        iMin = Math.min(renderedRender.getText().length(), pageRead3.getMaxChars() + iCoerceIn6);
                        String title6 = digest.getTitle();
                        String strSubstring6 = renderedRender.getText().substring(iCoerceIn6, iMin);
                        Intrinsics.checkNotNullExpressionValue(strSubstring6, "substring(...)");
                        List<Pair<String, String>> links6 = renderedRender.getLinks();
                        List<Pair<String, String>> images6 = digest.getImages();
                        if (iMin < renderedRender.getText().length()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        numBoxInt = Boxing.boxInt(iMin);
                        if (numBoxInt.intValue() < renderedRender.getText().length()) {
                            num2 = numBoxInt;
                        } else {
                            num2 = null;
                        }
                        pageText2 = new PageText(str12, title6, strSubstring6, links6, images6, z, num2, PageDigest.INSTANCE.quality(digest, renderedRender, screenCheckClassify6, httpErrorStatus), null, 256, null);
                        if (str != null) {
                            return pageText2;
                        }
                        anonymousClass1.L$0 = pageText2;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.L$4 = null;
                        anonymousClass1.L$5 = null;
                        anonymousClass1.label = 9;
                        if (pageScriptScript$app_release.endLazy(str, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        pageText3 = pageText2;
                        return pageText3;
                    case 9:
                        pageText3 = (PageText) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objUrl$app_release2);
                        return pageText3;
                    case 10:
                        Throwable th = (Throwable) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objUrl$app_release2);
                        throw th;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                    throw th;
                }
                anonymousClass1.L$0 = th;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.label = 10;
                if (pageScriptScript$app_release.endLazy(null, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            if (0 != 0) {
                throw th;
            }
            anonymousClass1.L$0 = th;
            anonymousClass1.L$1 = null;
            anonymousClass1.L$2 = null;
            anonymousClass1.L$3 = null;
            anonymousClass1.L$4 = null;
            anonymousClass1.L$5 = null;
            anonymousClass1.label = 10;
            if (pageScriptScript$app_release.endLazy(null, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebReadOpsKt$contentStable$2, reason: invalid class name */
    /* JADX INFO: compiled from: WebReadOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebReadOpsKt$contentStable$2", f = "WebReadOps.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Pair<? extends Integer, ? extends Integer>>, Object> {
        final /* synthetic */ WebTab $tab;
        final /* synthetic */ WebScreen $this_contentStable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(WebTab webTab, WebScreen webScreen, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$tab = webTab;
            this.$this_contentStable = webScreen;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$tab, this.$this_contentStable, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Pair<? extends Integer, ? extends Integer>> continuation) {
            return invoke2((Continuation<? super Pair<Integer, Integer>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super Pair<Integer, Integer>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$tab.getCrashed()) {
                    return null;
                }
                this.label = 1;
                obj = this.$this_contentStable.script$app_release(this.$tab).contentSample(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (Pair) obj;
        }
    }

    public static final Object contentStable(WebScreen webScreen, WebTab webTab, long j, Continuation<? super Boolean> continuation) {
        return SettlePolicy.INSTANCE.contentStable(webScreen.getClock$app_release(), new AnonymousClass2(webTab, webScreen, null), 250L, 2, 6, j, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x029c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:102:0x029d  */
    /* JADX WARN: Code duplicated, block: B:113:0x02d9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:114:0x02da  */
    /* JADX WARN: Code duplicated, block: B:51:0x015e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x015f  */
    /* JADX WARN: Code duplicated, block: B:56:0x017b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x017c  */
    /* JADX WARN: Code duplicated, block: B:60:0x018b A[Catch: all -> 0x00c7, TryCatch #7 {all -> 0x00c7, blocks: (B:33:0x00c1, B:58:0x0185, B:60:0x018b, B:62:0x0191, B:64:0x019f, B:66:0x01a7), top: B:127:0x00c1 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01ec A[Catch: all -> 0x02a5, TryCatch #5 {all -> 0x02a5, blocks: (B:73:0x01e6, B:75:0x01ec, B:76:0x01f2, B:78:0x01f8, B:79:0x0200, B:81:0x0206, B:82:0x0213, B:84:0x0219), top: B:126:0x01e6 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01f2 A[Catch: all -> 0x02a5, TryCatch #5 {all -> 0x02a5, blocks: (B:73:0x01e6, B:75:0x01ec, B:76:0x01f2, B:78:0x01f8, B:79:0x0200, B:81:0x0206, B:82:0x0213, B:84:0x0219), top: B:126:0x01e6 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01f8 A[Catch: all -> 0x02a5, TryCatch #5 {all -> 0x02a5, blocks: (B:73:0x01e6, B:75:0x01ec, B:76:0x01f2, B:78:0x01f8, B:79:0x0200, B:81:0x0206, B:82:0x0213, B:84:0x0219), top: B:126:0x01e6 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0200 A[Catch: all -> 0x02a5, TryCatch #5 {all -> 0x02a5, blocks: (B:73:0x01e6, B:75:0x01ec, B:76:0x01f2, B:78:0x01f8, B:79:0x0200, B:81:0x0206, B:82:0x0213, B:84:0x0219), top: B:126:0x01e6 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x0206 A[Catch: all -> 0x02a5, TryCatch #5 {all -> 0x02a5, blocks: (B:73:0x01e6, B:75:0x01ec, B:76:0x01f2, B:78:0x01f8, B:79:0x0200, B:81:0x0206, B:82:0x0213, B:84:0x0219), top: B:126:0x01e6 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0213 A[Catch: all -> 0x02a5, TryCatch #5 {all -> 0x02a5, blocks: (B:73:0x01e6, B:75:0x01ec, B:76:0x01f2, B:78:0x01f8, B:79:0x0200, B:81:0x0206, B:82:0x0213, B:84:0x0219), top: B:126:0x01e6 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0219 A[Catch: all -> 0x02a5, TRY_LEAVE, TryCatch #5 {all -> 0x02a5, blocks: (B:73:0x01e6, B:75:0x01ec, B:76:0x01f2, B:78:0x01f8, B:79:0x0200, B:81:0x0206, B:82:0x0213, B:84:0x0219), top: B:126:0x01e6 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0237 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:87:0x0238  */
    /* JADX WARN: Code duplicated, block: B:89:0x0241  */
    /* JADX WARN: Code duplicated, block: B:92:0x025e A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Object, kotlinx.coroutines.sync.Semaphore] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.wangzan101.mika.cap.web.WebTabPool] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r17v0, types: [com.wangzan101.mika.cap.web.WebTab] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16, types: [com.wangzan101.mika.cap.web.WebTab, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20, types: [com.wangzan101.mika.cap.web.WebTab, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.wangzan101.mika.cap.web.WebReadOpsKt$readInBackground$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [kotlinx.coroutines.sync.Semaphore] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [kotlinx.coroutines.sync.Semaphore] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23, types: [com.wangzan101.mika.cap.web.WebTab, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v26, types: [com.wangzan101.mika.cap.web.WebTab] */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v42, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.wangzan101.mika.cap.web.WebTab] */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r3v62 */
    /* JADX WARN: Type inference failed for: r3v63 */
    /* JADX WARN: Type inference failed for: r3v64 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v19, types: [com.wangzan101.mika.cap.web.WebTab] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.wangzan101.mika.cap.web.WebTabPool] */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.wangzan101.mika.cap.web.WebTab, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v16, types: [kotlinx.coroutines.sync.Semaphore] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v14, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r9v15, types: [com.wangzan101.mika.cap.web.WebScreen] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    public static final Object readInBackground(WebScreen webScreen, PageRead pageRead, String str, Continuation<? super PageText> continuation) throws Throwable {
        ?? c10901;
        PageText inBackground$lambda$3$failed;
        ?? r8;
        ?? r3;
        ?? r9;
        ?? r4;
        ?? r5;
        Throwable th;
        CoroutineContext coroutineContextPlus;
        WebReadOpsKt$readInBackground$2$1 webReadOpsKt$readInBackground$2$1;
        ?? r6;
        ?? r14;
        ?? r11;
        ?? r1;
        PageText pageText;
        CoroutineContext coroutineContextPlus2;
        WebReadOpsKt$readInBackground$2$1 webReadOpsKt$readInBackground$2$2;
        ?? r2;
        ?? r7;
        ?? r10;
        ?? r12;
        WebTabPool pool;
        String taskId;
        WebScreen webScreen2;
        ?? r13;
        PageRead pageRead2;
        String str2;
        WebTabPool webTabPool;
        String str3;
        PageRead pageRead3;
        WebScreen webScreen3;
        ?? r15;
        PageRead pageRead4;
        ?? r16;
        ?? r17;
        WebScreen webScreen4;
        String str4;
        WebTabPool webTabPool2;
        ?? r18;
        ?? r19;
        String str5;
        WebTabPool webTabPool3;
        String mainFrameError;
        ?? r20;
        ?? r21;
        WebTabPool webTabPool4;
        String str6;
        PageRead pageRead5;
        WebScreen webScreen5;
        String str7;
        ?? r22;
        WebTabPool webTabPool5;
        String str8;
        ?? r23;
        WebTabPool webTabPool6;
        PageRead pageRead6;
        WebScreen webScreen6;
        ?? r24;
        ?? r25;
        ?? r26;
        ?? r27 = "https://";
        if (continuation instanceof C10901) {
            C10901 c10902 = (C10901) continuation;
            if ((c10902.label & Integer.MIN_VALUE) != 0) {
                c10902.label -= Integer.MIN_VALUE;
                c10901 = c10902;
            } else {
                c10901 = new C10901(continuation);
            }
        } else {
            c10901 = new C10901(continuation);
        }
        Object objWithContext = c10901.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r28 = c10901.label;
        ?? r29 = 2;
        r29 = 2;
        r29 = 2;
        ?? r30 = 20000;
        r30 = 20000;
        try {
            try {
                try {
                    try {
                        switch (r28) {
                            case 0:
                                ResultKt.throwOnFailure(objWithContext);
                                pool = webScreen.getPool();
                                if (pool == null) {
                                    throw new UnsupportedOperationException(WebScreen.NO_POOL);
                                }
                                taskId = webScreen.getTaskId();
                                Intrinsics.checkNotNull(taskId);
                                ?? backgroundReads = WebScreen.INSTANCE.getBackgroundReads();
                                c10901.L$0 = webScreen;
                                c10901.L$1 = pageRead;
                                c10901.L$2 = str;
                                c10901.L$3 = pool;
                                c10901.L$4 = taskId;
                                c10901.L$5 = backgroundReads;
                                c10901.label = 1;
                                if (backgroundReads.acquire(c10901) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                webScreen2 = webScreen;
                                r13 = backgroundReads;
                                pageRead2 = pageRead;
                                str2 = str;
                                MainCoroutineDispatcher main = Dispatchers.getMain();
                                WebReadOpsKt$readInBackground$2$tab$1 webReadOpsKt$readInBackground$2$tab$1 = new WebReadOpsKt$readInBackground$2$tab$1(pool, taskId, webScreen2, null);
                                c10901.L$0 = webScreen2;
                                c10901.L$1 = pageRead2;
                                c10901.L$2 = str2;
                                c10901.L$3 = pool;
                                c10901.L$4 = r13;
                                c10901.L$5 = null;
                                c10901.label = 2;
                                objWithContext = BuildersKt.withContext(main, webReadOpsKt$readInBackground$2$tab$1, c10901);
                                if (objWithContext == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                webTabPool = pool;
                                str3 = str2;
                                pageRead3 = pageRead2;
                                webScreen3 = webScreen2;
                                r28 = r13;
                                r15 = (WebTab) objWithContext;
                                try {
                                    c10901.L$0 = webScreen3;
                                    c10901.L$1 = pageRead3;
                                    c10901.L$2 = str3;
                                    c10901.L$3 = webTabPool;
                                    c10901.L$4 = r28;
                                    c10901.L$5 = r15;
                                    c10901.label = 3;
                                    if (r15.load(str3, 20000L, c10901) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    pageRead4 = pageRead3;
                                    WebTabPool webTabPool7 = webTabPool;
                                    r16 = r28;
                                    r17 = r15;
                                    webScreen4 = webScreen3;
                                    str4 = str3;
                                    webTabPool2 = webTabPool7;
                                    if (r17.getCrashed() && (mainFrameError = r17.getMainFrameError()) != null && StringsKt.contains$default((CharSequence) mainFrameError, (CharSequence) WebScreen.CLEARTEXT, false, 2, (Object) null) && StringsKt.startsWith(str4, "http://", true)) {
                                        String strSubstring = str4.substring(7);
                                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                        String str9 = "https://" + strSubstring;
                                        c10901.L$0 = webScreen4;
                                        c10901.L$1 = pageRead4;
                                        c10901.L$2 = str4;
                                        c10901.L$3 = webTabPool2;
                                        c10901.L$4 = r16;
                                        c10901.L$5 = r17;
                                        c10901.label = 4;
                                        if (r17.load(str9, 20000L, c10901) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        r20 = r17;
                                        r21 = r16;
                                        webTabPool4 = webTabPool2;
                                        str6 = str4;
                                        pageRead5 = pageRead4;
                                        r19 = r21;
                                        webTabPool3 = webTabPool4;
                                        str5 = str6;
                                        pageRead4 = pageRead5;
                                        r18 = r20;
                                    } else {
                                        r18 = r17;
                                        r19 = r16;
                                        str5 = str4;
                                        webTabPool3 = webTabPool2;
                                    }
                                    webScreen5 = webScreen4;
                                    try {
                                        if (r18.getCrashed()) {
                                            inBackground$lambda$3$failed = readInBackground$lambda$3$failed(str5, WebScreen.BACKGROUND_CRASHED);
                                            r1 = r18;
                                            r11 = r19;
                                            r14 = webTabPool3;
                                        } else if (r18.getLoadBecameDownload()) {
                                            inBackground$lambda$3$failed = readInBackground$lambda$3$failed(str5, WebScreen.BACKGROUND_DOWNLOAD);
                                            r1 = r18;
                                            r11 = r19;
                                            r14 = webTabPool3;
                                        } else if (r18.getMainFrameError() != null) {
                                            String mainFrameError2 = r18.getMainFrameError();
                                            Intrinsics.checkNotNull(mainFrameError2);
                                            inBackground$lambda$3$failed = readInBackground$lambda$3$failed(str5, mainFrameError2);
                                            r1 = r18;
                                            r11 = r19;
                                            r14 = webTabPool3;
                                        } else {
                                            if (r18.getLastLoadFinished()) {
                                                c10901.L$0 = webScreen5;
                                                c10901.L$1 = pageRead4;
                                                c10901.L$2 = str5;
                                                c10901.L$3 = webTabPool3;
                                                c10901.L$4 = r19;
                                                c10901.L$5 = r18;
                                                c10901.label = 5;
                                                if (WebDevtoolsOpsKt.awaitQuiet(webScreen5, r18, 500L, 3000L, c10901) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                str8 = str5;
                                                r23 = r19;
                                                webTabPool6 = webTabPool3;
                                                pageRead6 = pageRead4;
                                                webScreen6 = webScreen5;
                                                r26 = r18;
                                                pageRead4 = pageRead6;
                                                r24 = webScreen6;
                                                r25 = r26;
                                                r22 = r23;
                                                webTabPool5 = webTabPool6;
                                                str7 = str8;
                                            } else {
                                                str7 = str5;
                                                r22 = r19;
                                                webTabPool5 = webTabPool3;
                                                r25 = r18;
                                                r24 = webScreen5;
                                            }
                                            r24.dialogGuard$app_release(r25);
                                            c10901.L$0 = str7;
                                            c10901.L$1 = webTabPool5;
                                            c10901.L$2 = r22;
                                            c10901.L$3 = r25;
                                            c10901.L$4 = null;
                                            c10901.L$5 = null;
                                            c10901.label = 6;
                                            objWithContext = digestTab(r24, r25, pageRead4, c10901);
                                            r27 = r25;
                                            r28 = r22;
                                            r29 = webTabPool5;
                                            r30 = str7;
                                            if (objWithContext == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            inBackground$lambda$3$failed = (PageText) objWithContext;
                                            r12 = r27;
                                            r10 = r28;
                                            r7 = r29;
                                            r14 = r7;
                                            r11 = r10;
                                            r1 = r12;
                                        }
                                        ?? r110 = r1;
                                        pageText = inBackground$lambda$3$failed;
                                        try {
                                            coroutineContextPlus2 = NonCancellable.INSTANCE.plus(Dispatchers.getMain());
                                            webReadOpsKt$readInBackground$2$2 = new WebReadOpsKt$readInBackground$2$1(r14, r110, null);
                                            c10901.L$0 = r11;
                                            c10901.L$1 = pageText;
                                            c10901.L$2 = null;
                                            c10901.L$3 = null;
                                            c10901.L$4 = null;
                                            c10901.L$5 = null;
                                            c10901.label = 7;
                                            if (BuildersKt.withContext(coroutineContextPlus2, webReadOpsKt$readInBackground$2$2, c10901) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            r2 = r11;
                                            r2.release();
                                            return pageText;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            c10901 = r11;
                                            c10901.release();
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        r3 = r18;
                                        r8 = r19;
                                        r6 = webTabPool3;
                                        th = th;
                                        r5 = r3;
                                        r4 = r6;
                                        r9 = r8;
                                        try {
                                            coroutineContextPlus = NonCancellable.INSTANCE.plus(Dispatchers.getMain());
                                            webReadOpsKt$readInBackground$2$1 = new WebReadOpsKt$readInBackground$2$1(r4, r5, null);
                                            c10901.L$0 = r9;
                                            c10901.L$1 = th;
                                            c10901.L$2 = null;
                                            c10901.L$3 = null;
                                            c10901.L$4 = null;
                                            c10901.L$5 = null;
                                            c10901.label = 8;
                                            if (BuildersKt.withContext(coroutineContextPlus, webReadOpsKt$readInBackground$2$1, c10901) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            throw th;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            c10901 = r9;
                                            c10901.release();
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    r4 = webTabPool;
                                    r9 = r28;
                                    r5 = r15;
                                    coroutineContextPlus = NonCancellable.INSTANCE.plus(Dispatchers.getMain());
                                    webReadOpsKt$readInBackground$2$1 = new WebReadOpsKt$readInBackground$2$1(r4, r5, null);
                                    c10901.L$0 = r9;
                                    c10901.L$1 = th;
                                    c10901.L$2 = null;
                                    c10901.L$3 = null;
                                    c10901.L$4 = null;
                                    c10901.L$5 = null;
                                    c10901.label = 8;
                                    if (BuildersKt.withContext(coroutineContextPlus, webReadOpsKt$readInBackground$2$1, c10901) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    throw th;
                                }
                            case 1:
                                Semaphore semaphore = (Semaphore) c10901.L$5;
                                taskId = (String) c10901.L$4;
                                pool = (WebTabPool) c10901.L$3;
                                str2 = (String) c10901.L$2;
                                pageRead2 = (PageRead) c10901.L$1;
                                webScreen2 = (WebScreen) c10901.L$0;
                                ResultKt.throwOnFailure(objWithContext);
                                r13 = semaphore;
                                MainCoroutineDispatcher main2 = Dispatchers.getMain();
                                WebReadOpsKt$readInBackground$2$tab$1 webReadOpsKt$readInBackground$2$tab$2 = new WebReadOpsKt$readInBackground$2$tab$1(pool, taskId, webScreen2, null);
                                c10901.L$0 = webScreen2;
                                c10901.L$1 = pageRead2;
                                c10901.L$2 = str2;
                                c10901.L$3 = pool;
                                c10901.L$4 = r13;
                                c10901.L$5 = null;
                                c10901.label = 2;
                                objWithContext = BuildersKt.withContext(main2, webReadOpsKt$readInBackground$2$tab$2, c10901);
                                if (objWithContext == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                webTabPool = pool;
                                str3 = str2;
                                pageRead3 = pageRead2;
                                webScreen3 = webScreen2;
                                r28 = r13;
                                r15 = (WebTab) objWithContext;
                                c10901.L$0 = webScreen3;
                                c10901.L$1 = pageRead3;
                                c10901.L$2 = str3;
                                c10901.L$3 = webTabPool;
                                c10901.L$4 = r28;
                                c10901.L$5 = r15;
                                c10901.label = 3;
                                if (r15.load(str3, 20000L, c10901) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                pageRead4 = pageRead3;
                                WebTabPool webTabPool8 = webTabPool;
                                r16 = r28;
                                r17 = r15;
                                webScreen4 = webScreen3;
                                str4 = str3;
                                webTabPool2 = webTabPool8;
                                if (r17.getCrashed()) {
                                    break;
                                }
                                r18 = r17;
                                r19 = r16;
                                str5 = str4;
                                webTabPool3 = webTabPool2;
                                webScreen5 = webScreen4;
                                if (r18.getCrashed()) {
                                    inBackground$lambda$3$failed = readInBackground$lambda$3$failed(str5, WebScreen.BACKGROUND_CRASHED);
                                    r1 = r18;
                                    r11 = r19;
                                    r14 = webTabPool3;
                                } else if (r18.getLoadBecameDownload()) {
                                    inBackground$lambda$3$failed = readInBackground$lambda$3$failed(str5, WebScreen.BACKGROUND_DOWNLOAD);
                                    r1 = r18;
                                    r11 = r19;
                                    r14 = webTabPool3;
                                } else if (r18.getMainFrameError() != null) {
                                    String mainFrameError3 = r18.getMainFrameError();
                                    Intrinsics.checkNotNull(mainFrameError3);
                                    inBackground$lambda$3$failed = readInBackground$lambda$3$failed(str5, mainFrameError3);
                                    r1 = r18;
                                    r11 = r19;
                                    r14 = webTabPool3;
                                } else {
                                    if (r18.getLastLoadFinished()) {
                                        c10901.L$0 = webScreen5;
                                        c10901.L$1 = pageRead4;
                                        c10901.L$2 = str5;
                                        c10901.L$3 = webTabPool3;
                                        c10901.L$4 = r19;
                                        c10901.L$5 = r18;
                                        c10901.label = 5;
                                        if (WebDevtoolsOpsKt.awaitQuiet(webScreen5, r18, 500L, 3000L, c10901) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        str8 = str5;
                                        r23 = r19;
                                        webTabPool6 = webTabPool3;
                                        pageRead6 = pageRead4;
                                        webScreen6 = webScreen5;
                                        r26 = r18;
                                        pageRead4 = pageRead6;
                                        r24 = webScreen6;
                                        r25 = r26;
                                        r22 = r23;
                                        webTabPool5 = webTabPool6;
                                        str7 = str8;
                                    } else {
                                        str7 = str5;
                                        r22 = r19;
                                        webTabPool5 = webTabPool3;
                                        r25 = r18;
                                        r24 = webScreen5;
                                    }
                                    r24.dialogGuard$app_release(r25);
                                    c10901.L$0 = str7;
                                    c10901.L$1 = webTabPool5;
                                    c10901.L$2 = r22;
                                    c10901.L$3 = r25;
                                    c10901.L$4 = null;
                                    c10901.L$5 = null;
                                    c10901.label = 6;
                                    objWithContext = digestTab(r24, r25, pageRead4, c10901);
                                    r27 = r25;
                                    r28 = r22;
                                    r29 = webTabPool5;
                                    r30 = str7;
                                    if (objWithContext == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    inBackground$lambda$3$failed = (PageText) objWithContext;
                                    r12 = r27;
                                    r10 = r28;
                                    r7 = r29;
                                    r14 = r7;
                                    r11 = r10;
                                    r1 = r12;
                                }
                                ?? r111 = r1;
                                pageText = inBackground$lambda$3$failed;
                                coroutineContextPlus2 = NonCancellable.INSTANCE.plus(Dispatchers.getMain());
                                webReadOpsKt$readInBackground$2$2 = new WebReadOpsKt$readInBackground$2$1(r14, r111, null);
                                c10901.L$0 = r11;
                                c10901.L$1 = pageText;
                                c10901.L$2 = null;
                                c10901.L$3 = null;
                                c10901.L$4 = null;
                                c10901.L$5 = null;
                                c10901.label = 7;
                                if (BuildersKt.withContext(coroutineContextPlus2, webReadOpsKt$readInBackground$2$2, c10901) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                r2 = r11;
                                r2.release();
                                return pageText;
                            case 2:
                                Semaphore semaphore2 = (Semaphore) c10901.L$4;
                                webTabPool = (WebTabPool) c10901.L$3;
                                str3 = (String) c10901.L$2;
                                pageRead3 = (PageRead) c10901.L$1;
                                webScreen3 = (WebScreen) c10901.L$0;
                                ResultKt.throwOnFailure(objWithContext);
                                r28 = semaphore2;
                                r15 = (WebTab) objWithContext;
                                c10901.L$0 = webScreen3;
                                c10901.L$1 = pageRead3;
                                c10901.L$2 = str3;
                                c10901.L$3 = webTabPool;
                                c10901.L$4 = r28;
                                c10901.L$5 = r15;
                                c10901.label = 3;
                                if (r15.load(str3, 20000L, c10901) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                pageRead4 = pageRead3;
                                WebTabPool webTabPool9 = webTabPool;
                                r16 = r28;
                                r17 = r15;
                                webScreen4 = webScreen3;
                                str4 = str3;
                                webTabPool2 = webTabPool9;
                                if (r17.getCrashed()) {
                                    break;
                                }
                                r18 = r17;
                                r19 = r16;
                                str5 = str4;
                                webTabPool3 = webTabPool2;
                                webScreen5 = webScreen4;
                                if (r18.getCrashed()) {
                                    inBackground$lambda$3$failed = readInBackground$lambda$3$failed(str5, WebScreen.BACKGROUND_CRASHED);
                                    r1 = r18;
                                    r11 = r19;
                                    r14 = webTabPool3;
                                } else if (r18.getLoadBecameDownload()) {
                                    inBackground$lambda$3$failed = readInBackground$lambda$3$failed(str5, WebScreen.BACKGROUND_DOWNLOAD);
                                    r1 = r18;
                                    r11 = r19;
                                    r14 = webTabPool3;
                                } else if (r18.getMainFrameError() != null) {
                                    String mainFrameError4 = r18.getMainFrameError();
                                    Intrinsics.checkNotNull(mainFrameError4);
                                    inBackground$lambda$3$failed = readInBackground$lambda$3$failed(str5, mainFrameError4);
                                    r1 = r18;
                                    r11 = r19;
                                    r14 = webTabPool3;
                                } else {
                                    if (r18.getLastLoadFinished()) {
                                        c10901.L$0 = webScreen5;
                                        c10901.L$1 = pageRead4;
                                        c10901.L$2 = str5;
                                        c10901.L$3 = webTabPool3;
                                        c10901.L$4 = r19;
                                        c10901.L$5 = r18;
                                        c10901.label = 5;
                                        if (WebDevtoolsOpsKt.awaitQuiet(webScreen5, r18, 500L, 3000L, c10901) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        str8 = str5;
                                        r23 = r19;
                                        webTabPool6 = webTabPool3;
                                        pageRead6 = pageRead4;
                                        webScreen6 = webScreen5;
                                        r26 = r18;
                                        pageRead4 = pageRead6;
                                        r24 = webScreen6;
                                        r25 = r26;
                                        r22 = r23;
                                        webTabPool5 = webTabPool6;
                                        str7 = str8;
                                    } else {
                                        str7 = str5;
                                        r22 = r19;
                                        webTabPool5 = webTabPool3;
                                        r25 = r18;
                                        r24 = webScreen5;
                                    }
                                    r24.dialogGuard$app_release(r25);
                                    c10901.L$0 = str7;
                                    c10901.L$1 = webTabPool5;
                                    c10901.L$2 = r22;
                                    c10901.L$3 = r25;
                                    c10901.L$4 = null;
                                    c10901.L$5 = null;
                                    c10901.label = 6;
                                    objWithContext = digestTab(r24, r25, pageRead4, c10901);
                                    r27 = r25;
                                    r28 = r22;
                                    r29 = webTabPool5;
                                    r30 = str7;
                                    if (objWithContext == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    inBackground$lambda$3$failed = (PageText) objWithContext;
                                    r12 = r27;
                                    r10 = r28;
                                    r7 = r29;
                                    r14 = r7;
                                    r11 = r10;
                                    r1 = r12;
                                }
                                ?? r112 = r1;
                                pageText = inBackground$lambda$3$failed;
                                coroutineContextPlus2 = NonCancellable.INSTANCE.plus(Dispatchers.getMain());
                                webReadOpsKt$readInBackground$2$2 = new WebReadOpsKt$readInBackground$2$1(r14, r112, null);
                                c10901.L$0 = r11;
                                c10901.L$1 = pageText;
                                c10901.L$2 = null;
                                c10901.L$3 = null;
                                c10901.L$4 = null;
                                c10901.L$5 = null;
                                c10901.label = 7;
                                if (BuildersKt.withContext(coroutineContextPlus2, webReadOpsKt$readInBackground$2$2, c10901) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                r2 = r11;
                                r2.release();
                                return pageText;
                            case 3:
                                r17 = (WebTab) c10901.L$5;
                                r16 = (Semaphore) c10901.L$4;
                                webTabPool2 = (WebTabPool) c10901.L$3;
                                str4 = (String) c10901.L$2;
                                pageRead4 = (PageRead) c10901.L$1;
                                WebScreen webScreen7 = (WebScreen) c10901.L$0;
                                try {
                                    ResultKt.throwOnFailure(objWithContext);
                                    webScreen4 = webScreen7;
                                    r17 = r17;
                                    r16 = r16;
                                    if (r17.getCrashed()) {
                                        break;
                                    }
                                    r18 = r17;
                                    r19 = r16;
                                    str5 = str4;
                                    webTabPool3 = webTabPool2;
                                    webScreen5 = webScreen4;
                                    if (r18.getCrashed()) {
                                        inBackground$lambda$3$failed = readInBackground$lambda$3$failed(str5, WebScreen.BACKGROUND_CRASHED);
                                        r1 = r18;
                                        r11 = r19;
                                        r14 = webTabPool3;
                                    } else if (r18.getLoadBecameDownload()) {
                                        inBackground$lambda$3$failed = readInBackground$lambda$3$failed(str5, WebScreen.BACKGROUND_DOWNLOAD);
                                        r1 = r18;
                                        r11 = r19;
                                        r14 = webTabPool3;
                                    } else if (r18.getMainFrameError() != null) {
                                        String mainFrameError5 = r18.getMainFrameError();
                                        Intrinsics.checkNotNull(mainFrameError5);
                                        inBackground$lambda$3$failed = readInBackground$lambda$3$failed(str5, mainFrameError5);
                                        r1 = r18;
                                        r11 = r19;
                                        r14 = webTabPool3;
                                    } else {
                                        if (r18.getLastLoadFinished()) {
                                            c10901.L$0 = webScreen5;
                                            c10901.L$1 = pageRead4;
                                            c10901.L$2 = str5;
                                            c10901.L$3 = webTabPool3;
                                            c10901.L$4 = r19;
                                            c10901.L$5 = r18;
                                            c10901.label = 5;
                                            if (WebDevtoolsOpsKt.awaitQuiet(webScreen5, r18, 500L, 3000L, c10901) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            str8 = str5;
                                            r23 = r19;
                                            webTabPool6 = webTabPool3;
                                            pageRead6 = pageRead4;
                                            webScreen6 = webScreen5;
                                            r26 = r18;
                                            pageRead4 = pageRead6;
                                            r24 = webScreen6;
                                            r25 = r26;
                                            r22 = r23;
                                            webTabPool5 = webTabPool6;
                                            str7 = str8;
                                        } else {
                                            str7 = str5;
                                            r22 = r19;
                                            webTabPool5 = webTabPool3;
                                            r25 = r18;
                                            r24 = webScreen5;
                                        }
                                        r24.dialogGuard$app_release(r25);
                                        c10901.L$0 = str7;
                                        c10901.L$1 = webTabPool5;
                                        c10901.L$2 = r22;
                                        c10901.L$3 = r25;
                                        c10901.L$4 = null;
                                        c10901.L$5 = null;
                                        c10901.label = 6;
                                        objWithContext = digestTab(r24, r25, pageRead4, c10901);
                                        r27 = r25;
                                        r28 = r22;
                                        r29 = webTabPool5;
                                        r30 = str7;
                                        if (objWithContext == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        inBackground$lambda$3$failed = (PageText) objWithContext;
                                        r12 = r27;
                                        r10 = r28;
                                        r7 = r29;
                                        r14 = r7;
                                        r11 = r10;
                                        r1 = r12;
                                    }
                                    ?? r113 = r1;
                                    pageText = inBackground$lambda$3$failed;
                                    coroutineContextPlus2 = NonCancellable.INSTANCE.plus(Dispatchers.getMain());
                                    webReadOpsKt$readInBackground$2$2 = new WebReadOpsKt$readInBackground$2$1(r14, r113, null);
                                    c10901.L$0 = r11;
                                    c10901.L$1 = pageText;
                                    c10901.L$2 = null;
                                    c10901.L$3 = null;
                                    c10901.L$4 = null;
                                    c10901.L$5 = null;
                                    c10901.label = 7;
                                    if (BuildersKt.withContext(coroutineContextPlus2, webReadOpsKt$readInBackground$2$2, c10901) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    r2 = r11;
                                    r2.release();
                                    return pageText;
                                } catch (Throwable th6) {
                                    th = th6;
                                    r4 = webTabPool2;
                                    r5 = r17;
                                    r9 = r16;
                                    coroutineContextPlus = NonCancellable.INSTANCE.plus(Dispatchers.getMain());
                                    webReadOpsKt$readInBackground$2$1 = new WebReadOpsKt$readInBackground$2$1(r4, r5, null);
                                    c10901.L$0 = r9;
                                    c10901.L$1 = th;
                                    c10901.L$2 = null;
                                    c10901.L$3 = null;
                                    c10901.L$4 = null;
                                    c10901.L$5 = null;
                                    c10901.label = 8;
                                    if (BuildersKt.withContext(coroutineContextPlus, webReadOpsKt$readInBackground$2$1, c10901) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    throw th;
                                }
                            case 4:
                                WebTab webTab = (WebTab) c10901.L$5;
                                Semaphore semaphore3 = (Semaphore) c10901.L$4;
                                webTabPool4 = (WebTabPool) c10901.L$3;
                                str6 = (String) c10901.L$2;
                                pageRead5 = (PageRead) c10901.L$1;
                                webScreen4 = (WebScreen) c10901.L$0;
                                ResultKt.throwOnFailure(objWithContext);
                                r20 = webTab;
                                r21 = semaphore3;
                                r19 = r21;
                                webTabPool3 = webTabPool4;
                                str5 = str6;
                                pageRead4 = pageRead5;
                                r18 = r20;
                                webScreen5 = webScreen4;
                                if (r18.getCrashed()) {
                                    inBackground$lambda$3$failed = readInBackground$lambda$3$failed(str5, WebScreen.BACKGROUND_CRASHED);
                                    r1 = r18;
                                    r11 = r19;
                                    r14 = webTabPool3;
                                } else if (r18.getLoadBecameDownload()) {
                                    inBackground$lambda$3$failed = readInBackground$lambda$3$failed(str5, WebScreen.BACKGROUND_DOWNLOAD);
                                    r1 = r18;
                                    r11 = r19;
                                    r14 = webTabPool3;
                                } else if (r18.getMainFrameError() != null) {
                                    String mainFrameError6 = r18.getMainFrameError();
                                    Intrinsics.checkNotNull(mainFrameError6);
                                    inBackground$lambda$3$failed = readInBackground$lambda$3$failed(str5, mainFrameError6);
                                    r1 = r18;
                                    r11 = r19;
                                    r14 = webTabPool3;
                                } else {
                                    if (r18.getLastLoadFinished()) {
                                        c10901.L$0 = webScreen5;
                                        c10901.L$1 = pageRead4;
                                        c10901.L$2 = str5;
                                        c10901.L$3 = webTabPool3;
                                        c10901.L$4 = r19;
                                        c10901.L$5 = r18;
                                        c10901.label = 5;
                                        if (WebDevtoolsOpsKt.awaitQuiet(webScreen5, r18, 500L, 3000L, c10901) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        str8 = str5;
                                        r23 = r19;
                                        webTabPool6 = webTabPool3;
                                        pageRead6 = pageRead4;
                                        webScreen6 = webScreen5;
                                        r26 = r18;
                                        pageRead4 = pageRead6;
                                        r24 = webScreen6;
                                        r25 = r26;
                                        r22 = r23;
                                        webTabPool5 = webTabPool6;
                                        str7 = str8;
                                    } else {
                                        str7 = str5;
                                        r22 = r19;
                                        webTabPool5 = webTabPool3;
                                        r25 = r18;
                                        r24 = webScreen5;
                                    }
                                    r24.dialogGuard$app_release(r25);
                                    c10901.L$0 = str7;
                                    c10901.L$1 = webTabPool5;
                                    c10901.L$2 = r22;
                                    c10901.L$3 = r25;
                                    c10901.L$4 = null;
                                    c10901.L$5 = null;
                                    c10901.label = 6;
                                    objWithContext = digestTab(r24, r25, pageRead4, c10901);
                                    r27 = r25;
                                    r28 = r22;
                                    r29 = webTabPool5;
                                    r30 = str7;
                                    if (objWithContext == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    inBackground$lambda$3$failed = (PageText) objWithContext;
                                    r12 = r27;
                                    r10 = r28;
                                    r7 = r29;
                                    r14 = r7;
                                    r11 = r10;
                                    r1 = r12;
                                }
                                ?? r114 = r1;
                                pageText = inBackground$lambda$3$failed;
                                coroutineContextPlus2 = NonCancellable.INSTANCE.plus(Dispatchers.getMain());
                                webReadOpsKt$readInBackground$2$2 = new WebReadOpsKt$readInBackground$2$1(r14, r114, null);
                                c10901.L$0 = r11;
                                c10901.L$1 = pageText;
                                c10901.L$2 = null;
                                c10901.L$3 = null;
                                c10901.L$4 = null;
                                c10901.L$5 = null;
                                c10901.label = 7;
                                if (BuildersKt.withContext(coroutineContextPlus2, webReadOpsKt$readInBackground$2$2, c10901) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                r2 = r11;
                                r2.release();
                                return pageText;
                            case 5:
                                WebTab webTab2 = (WebTab) c10901.L$5;
                                Semaphore semaphore4 = (Semaphore) c10901.L$4;
                                WebTabPool webTabPool10 = (WebTabPool) c10901.L$3;
                                String str10 = (String) c10901.L$2;
                                pageRead6 = (PageRead) c10901.L$1;
                                WebScreen webScreen8 = (WebScreen) c10901.L$0;
                                ResultKt.throwOnFailure(objWithContext);
                                r26 = webTab2;
                                r23 = semaphore4;
                                webTabPool6 = webTabPool10;
                                str8 = str10;
                                webScreen6 = webScreen8;
                                pageRead4 = pageRead6;
                                r24 = webScreen6;
                                r25 = r26;
                                r22 = r23;
                                webTabPool5 = webTabPool6;
                                str7 = str8;
                                r24.dialogGuard$app_release(r25);
                                c10901.L$0 = str7;
                                c10901.L$1 = webTabPool5;
                                c10901.L$2 = r22;
                                c10901.L$3 = r25;
                                c10901.L$4 = null;
                                c10901.L$5 = null;
                                c10901.label = 6;
                                objWithContext = digestTab(r24, r25, pageRead4, c10901);
                                r27 = r25;
                                r28 = r22;
                                r29 = webTabPool5;
                                r30 = str7;
                                if (objWithContext == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                inBackground$lambda$3$failed = (PageText) objWithContext;
                                r12 = r27;
                                r10 = r28;
                                r7 = r29;
                                r14 = r7;
                                r11 = r10;
                                r1 = r12;
                                ?? r115 = r1;
                                pageText = inBackground$lambda$3$failed;
                                coroutineContextPlus2 = NonCancellable.INSTANCE.plus(Dispatchers.getMain());
                                webReadOpsKt$readInBackground$2$2 = new WebReadOpsKt$readInBackground$2$1(r14, r115, null);
                                c10901.L$0 = r11;
                                c10901.L$1 = pageText;
                                c10901.L$2 = null;
                                c10901.L$3 = null;
                                c10901.L$4 = null;
                                c10901.L$5 = null;
                                c10901.label = 7;
                                if (BuildersKt.withContext(coroutineContextPlus2, webReadOpsKt$readInBackground$2$2, c10901) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                r2 = r11;
                                r2.release();
                                return pageText;
                            case 6:
                                WebTab webTab3 = (WebTab) c10901.L$3;
                                Semaphore semaphore5 = (Semaphore) c10901.L$2;
                                WebTabPool webTabPool11 = (WebTabPool) c10901.L$1;
                                String str11 = (String) c10901.L$0;
                                ResultKt.throwOnFailure(objWithContext);
                                r27 = webTab3;
                                r28 = semaphore5;
                                r29 = webTabPool11;
                                r30 = str11;
                                inBackground$lambda$3$failed = (PageText) objWithContext;
                                r12 = r27;
                                r10 = r28;
                                r7 = r29;
                                r14 = r7;
                                r11 = r10;
                                r1 = r12;
                                ?? r116 = r1;
                                pageText = inBackground$lambda$3$failed;
                                coroutineContextPlus2 = NonCancellable.INSTANCE.plus(Dispatchers.getMain());
                                webReadOpsKt$readInBackground$2$2 = new WebReadOpsKt$readInBackground$2$1(r14, r116, null);
                                c10901.L$0 = r11;
                                c10901.L$1 = pageText;
                                c10901.L$2 = null;
                                c10901.L$3 = null;
                                c10901.L$4 = null;
                                c10901.L$5 = null;
                                c10901.label = 7;
                                if (BuildersKt.withContext(coroutineContextPlus2, webReadOpsKt$readInBackground$2$2, c10901) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                r2 = r11;
                                r2.release();
                                return pageText;
                            case 7:
                                pageText = (PageText) c10901.L$1;
                                Semaphore semaphore6 = (Semaphore) c10901.L$0;
                                ResultKt.throwOnFailure(objWithContext);
                                r2 = semaphore6;
                                r2.release();
                                return pageText;
                            case 8:
                                Throwable th7 = (Throwable) c10901.L$1;
                                ResultKt.throwOnFailure(objWithContext);
                                throw th7;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        c10901.release();
                        throw th;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    r8 = r28;
                    r3 = r27;
                    r6 = r29;
                }
            } catch (Throwable th10) {
                th = th10;
                c10901 = r28;
                c10901.release();
                throw th;
            }
        } catch (WebDialogOpen unused) {
            inBackground$lambda$3$failed = readInBackground$lambda$3$failed(r30, WebScreen.BACKGROUND_DIALOG);
            r12 = r27;
            r10 = r28;
            r7 = r29;
        } catch (WebTabCrashed unused2) {
            inBackground$lambda$3$failed = readInBackground$lambda$3$failed(r30, WebScreen.BACKGROUND_CRASHED);
            r12 = r27;
            r10 = r28;
            r7 = r29;
        }
    }

    private static final PageText readInBackground$lambda$3$failed(String str, String str2) {
        return new PageText(str, "", "", CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, null, null, str2, 128, null);
    }
}
