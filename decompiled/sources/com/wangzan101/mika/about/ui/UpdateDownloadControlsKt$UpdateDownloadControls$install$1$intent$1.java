package com.wangzan101.mika.about.ui;

import android.content.Intent;
import com.wangzan101.mika.about.ApkUpdater;
import com.wangzan101.mika.about.ReleaseInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: UpdateDownloadControls.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/content/Intent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.about.ui.UpdateDownloadControlsKt$UpdateDownloadControls$install$1$intent$1", f = "UpdateDownloadControls.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class UpdateDownloadControlsKt$UpdateDownloadControls$install$1$intent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Intent>, Object> {
    final /* synthetic */ ReleaseInfo $release;
    final /* synthetic */ ApkUpdater $updater;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UpdateDownloadControlsKt$UpdateDownloadControls$install$1$intent$1(ApkUpdater apkUpdater, ReleaseInfo releaseInfo, Continuation<? super UpdateDownloadControlsKt$UpdateDownloadControls$install$1$intent$1> continuation) {
        super(2, continuation);
        this.$updater = apkUpdater;
        this.$release = releaseInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpdateDownloadControlsKt$UpdateDownloadControls$install$1$intent$1(this.$updater, this.$release, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Intent> continuation) {
        return ((UpdateDownloadControlsKt$UpdateDownloadControls$install$1$intent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.$updater.installIntent(this.$release);
    }
}
