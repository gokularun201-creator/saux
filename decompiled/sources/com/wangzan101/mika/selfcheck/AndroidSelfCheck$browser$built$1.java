package com.wangzan101.mika.selfcheck;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.webkit.WebViewAssetLoader;
import com.wangzan101.mika.cap.web.WebHost;
import com.wangzan101.mika.cap.web.WebScreen;
import com.wangzan101.mika.cap.web.WebTabPool;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AndroidSelfCheck.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/wangzan101/mika/selfcheck/AndroidSelfCheck$Web;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$browser$built$1", f = "AndroidSelfCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSelfCheck$browser$built$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends AndroidSelfCheck.Web>>, Object> {
    final /* synthetic */ DisplayMetrics $m;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AndroidSelfCheck this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSelfCheck$browser$built$1(AndroidSelfCheck androidSelfCheck, DisplayMetrics displayMetrics, Continuation<? super AndroidSelfCheck$browser$built$1> continuation) {
        super(2, continuation);
        this.this$0 = androidSelfCheck;
        this.$m = displayMetrics;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AndroidSelfCheck$browser$built$1 androidSelfCheck$browser$built$1 = new AndroidSelfCheck$browser$built$1(this.this$0, this.$m, continuation);
        androidSelfCheck$browser$built$1.L$0 = obj;
        return androidSelfCheck$browser$built$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends AndroidSelfCheck.Web>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<AndroidSelfCheck.Web>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<AndroidSelfCheck.Web>> continuation) {
        return ((AndroidSelfCheck$browser$built$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM9749constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        AndroidSelfCheck androidSelfCheck = this.this$0;
        DisplayMetrics displayMetrics = this.$m;
        try {
            Result.Companion companion = Result.INSTANCE;
            Context context = androidSelfCheck.app;
            Intrinsics.checkNotNullExpressionValue(context, "access$getApp$p(...)");
            WebHost webHost = new WebHost(context, displayMetrics.widthPixels, displayMetrics.heightPixels, displayMetrics.densityDpi);
            try {
                WebViewAssetLoader webViewAssetLoaderBuild = new WebViewAssetLoader.Builder().addPathHandler("/assets/", new WebViewAssetLoader.AssetsPathHandler(androidSelfCheck.app)).build();
                Intrinsics.checkNotNullExpressionValue(webViewAssetLoaderBuild, "build(...)");
                Context context2 = androidSelfCheck.app;
                Intrinsics.checkNotNullExpressionValue(context2, "access$getApp$p(...)");
                WebTabPool webTabPool = new WebTabPool(context2, webHost, 0, null, CollectionsKt.listOf(webViewAssetLoaderBuild), null, null, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                AndroidSelfCheck.Web web = new AndroidSelfCheck.Web(webHost, webTabPool, new WebScreen(webTabPool, "self-check", webHost, AndroidSelfCheck$browser$built$1$1$1.INSTANCE, null, null, 48, null));
                androidSelfCheck.web = web;
                objM9749constructorimpl = Result.m9749constructorimpl(web);
            } catch (Exception e) {
                webHost.close();
                throw e;
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m9748boximpl(objM9749constructorimpl);
    }
}
