package com.wangzan101.mika.task.ui;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.ImageBitmap;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TaskPlaybackScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroidx/compose/ui/graphics/ImageBitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$AnimatedPlaybackImage$1$1$bitmap$1", f = "TaskPlaybackScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class TaskPlaybackScreenKt$AnimatedPlaybackImage$1$1$bitmap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ImageBitmap>, Object> {
    final /* synthetic */ ReplayFrame $frame;
    final /* synthetic */ TaskReportViewModel $vm;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskPlaybackScreenKt$AnimatedPlaybackImage$1$1$bitmap$1(TaskReportViewModel taskReportViewModel, ReplayFrame replayFrame, Continuation<? super TaskPlaybackScreenKt$AnimatedPlaybackImage$1$1$bitmap$1> continuation) {
        super(2, continuation);
        this.$vm = taskReportViewModel;
        this.$frame = replayFrame;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TaskPlaybackScreenKt$AnimatedPlaybackImage$1$1$bitmap$1 taskPlaybackScreenKt$AnimatedPlaybackImage$1$1$bitmap$1 = new TaskPlaybackScreenKt$AnimatedPlaybackImage$1$1$bitmap$1(this.$vm, this.$frame, continuation);
        taskPlaybackScreenKt$AnimatedPlaybackImage$1$1$bitmap$1.L$0 = obj;
        return taskPlaybackScreenKt$AnimatedPlaybackImage$1$1$bitmap$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ImageBitmap> continuation) {
        return ((TaskPlaybackScreenKt$AnimatedPlaybackImage$1$1$bitmap$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM9749constructorimpl;
        Bitmap bitmapDecodeFile;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        TaskReportViewModel taskReportViewModel = this.$vm;
        ReplayFrame replayFrame = this.$frame;
        try {
            Result.Companion companion = Result.INSTANCE;
            File fileScreen = taskReportViewModel.screen(replayFrame.getFrame().getScreenshotId());
            objM9749constructorimpl = Result.m9749constructorimpl((fileScreen == null || (bitmapDecodeFile = BitmapFactory.decodeFile(fileScreen.getPath())) == null) ? null : AndroidImageBitmap_androidKt.asImageBitmap(bitmapDecodeFile));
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
