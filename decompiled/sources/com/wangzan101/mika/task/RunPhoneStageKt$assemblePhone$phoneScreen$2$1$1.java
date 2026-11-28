package com.wangzan101.mika.task;

import android.content.pm.PackageManager;
import com.wangzan101.mika.cap.phone.a11y.AndroidScreenKt;
import com.wangzan101.mika.cap.phone.a11y.AppCopyReader;
import com.wangzan101.mika.core.screen.uistate.AppCopy;
import com.wangzan101.mika.shell.IMikaShell;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RunPhoneStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/screen/uistate/AppCopy;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunPhoneStageKt$assemblePhone$phoneScreen$2$1$1", f = "RunPhoneStage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RunPhoneStageKt$assemblePhone$phoneScreen$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends AppCopy>>, Object> {
    final /* synthetic */ IMikaShell $s;
    final /* synthetic */ TaskRun $this_assemblePhone;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunPhoneStageKt$assemblePhone$phoneScreen$2$1$1(IMikaShell iMikaShell, TaskRun taskRun, Continuation<? super RunPhoneStageKt$assemblePhone$phoneScreen$2$1$1> continuation) {
        super(2, continuation);
        this.$s = iMikaShell;
        this.$this_assemblePhone = taskRun;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RunPhoneStageKt$assemblePhone$phoneScreen$2$1$1 runPhoneStageKt$assemblePhone$phoneScreen$2$1$1 = new RunPhoneStageKt$assemblePhone$phoneScreen$2$1$1(this.$s, this.$this_assemblePhone, continuation);
        runPhoneStageKt$assemblePhone$phoneScreen$2$1$1.L$0 = obj;
        return runPhoneStageKt$assemblePhone$phoneScreen$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends AppCopy>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<AppCopy>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<AppCopy>> continuation) {
        return ((RunPhoneStageKt$assemblePhone$phoneScreen$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM9749constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        IMikaShell iMikaShell = this.$s;
        TaskRun taskRun = this.$this_assemblePhone;
        try {
            Result.Companion companion = Result.INSTANCE;
            AppCopyReader appCopyReader = AppCopyReader.INSTANCE;
            PackageManager packageManager = taskRun.getService().getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            String packageName = taskRun.getService().getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            objM9749constructorimpl = Result.m9749constructorimpl(appCopyReader.read(iMikaShell, AndroidScreenKt.launchableApps(packageManager, packageName)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            return null;
        }
        return objM9749constructorimpl;
    }
}
