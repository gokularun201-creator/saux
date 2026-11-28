package com.wangzan101.mika.browser.ui;

import android.net.Uri;
import android.webkit.WebChromeClient;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.wangzan101.mika.browser.FilePickRequest;
import com.wangzan101.mika.browser.UserBrowser;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BrowserScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$2$1", f = "BrowserScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class BrowserScreenKt$BrowserScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ UserBrowser $browser;
    final /* synthetic */ State<FilePickRequest> $filePick$delegate;
    final /* synthetic */ MutableState<String> $filePickerId$delegate;
    final /* synthetic */ ManagedActivityResultLauncher<String[], Uri> $pickFile;
    final /* synthetic */ ManagedActivityResultLauncher<String[], List<Uri>> $pickFiles;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrowserScreenKt$BrowserScreen$2$1(UserBrowser userBrowser, ManagedActivityResultLauncher<String[], List<Uri>> managedActivityResultLauncher, ManagedActivityResultLauncher<String[], Uri> managedActivityResultLauncher2, State<FilePickRequest> state, MutableState<String> mutableState, Continuation<? super BrowserScreenKt$BrowserScreen$2$1> continuation) {
        super(2, continuation);
        this.$browser = userBrowser;
        this.$pickFiles = managedActivityResultLauncher;
        this.$pickFile = managedActivityResultLauncher2;
        this.$filePick$delegate = state;
        this.$filePickerId$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BrowserScreenKt$BrowserScreen$2$1(this.$browser, this.$pickFiles, this.$pickFile, this.$filePick$delegate, this.$filePickerId$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BrowserScreenKt$BrowserScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            FilePickRequest filePickRequestBrowserScreen$lambda$26 = BrowserScreenKt.BrowserScreen$lambda$26(this.$filePick$delegate);
            if (filePickRequestBrowserScreen$lambda$26 == null) {
                return Unit.INSTANCE;
            }
            if (BrowserScreenKt.BrowserScreen$lambda$2(this.$filePickerId$delegate) == null && !filePickRequestBrowserScreen$lambda$26.getStarted()) {
                FilePickRequest value = this.$browser.getFilePick().getValue();
                if (Intrinsics.areEqual(value != null ? value.getId() : null, filePickRequestBrowserScreen$lambda$26.getId())) {
                    filePickRequestBrowserScreen$lambda$26.setStarted(true);
                    this.$filePickerId$delegate.setValue(filePickRequestBrowserScreen$lambda$26.getId());
                    WebChromeClient.FileChooserParams params = filePickRequestBrowserScreen$lambda$26.getParams();
                    (params.getMode() == 1 ? this.$pickFiles : this.$pickFile).launch(BrowserScreenKt.chooserMimeTypes(params));
                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
