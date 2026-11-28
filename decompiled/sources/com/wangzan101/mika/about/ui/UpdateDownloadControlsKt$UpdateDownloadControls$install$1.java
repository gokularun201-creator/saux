package com.wangzan101.mika.about.ui;

import android.content.Context;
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
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: UpdateDownloadControls.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.about.ui.UpdateDownloadControlsKt$UpdateDownloadControls$install$1", f = "UpdateDownloadControls.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
final class UpdateDownloadControlsKt$UpdateDownloadControls$install$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ ReleaseInfo $release;
    final /* synthetic */ ApkUpdater $updater;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UpdateDownloadControlsKt$UpdateDownloadControls$install$1(Context context, ApkUpdater apkUpdater, ReleaseInfo releaseInfo, Continuation<? super UpdateDownloadControlsKt$UpdateDownloadControls$install$1> continuation) {
        super(1, continuation);
        this.$context = context;
        this.$updater = apkUpdater;
        this.$release = releaseInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new UpdateDownloadControlsKt$UpdateDownloadControls$install$1(this.$context, this.$updater, this.$release, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((UpdateDownloadControlsKt$UpdateDownloadControls$install$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new UpdateDownloadControlsKt$UpdateDownloadControls$install$1$intent$1(this.$updater, this.$release, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$context.startActivity((Intent) obj);
        return Unit.INSTANCE;
    }
}
