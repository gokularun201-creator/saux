package com.wangzan101.mika.task.ui;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.FileOutputStream;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TaskReportExportMenu.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/net/Uri;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.ui.TaskReportExportMenuKt$ReportExportMenu$shareFile$1$uri$1", f = "TaskReportExportMenu.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class TaskReportExportMenuKt$ReportExportMenu$shareFile$1$uri$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Uri>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ TaskReportExport.Format $format;
    final /* synthetic */ TaskReport $r;
    final /* synthetic */ String $runId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskReportExportMenuKt$ReportExportMenu$shareFile$1$uri$1(Context context, String str, TaskReportExport.Format format, TaskReport taskReport, Continuation<? super TaskReportExportMenuKt$ReportExportMenu$shareFile$1$uri$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$runId = str;
        this.$format = format;
        this.$r = taskReport;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskReportExportMenuKt$ReportExportMenu$shareFile$1$uri$1(this.$context, this.$runId, this.$format, this.$r, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Uri> continuation) {
        return ((TaskReportExportMenuKt$ReportExportMenu$shareFile$1$uri$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            File file = new File(this.$context.getCacheDir(), "report-share");
            file.mkdirs();
            File file2 = new File(file, "Mika-" + this.$runId + "." + this.$format.getExtension());
            if (file2.exists()) {
                file2 = new File(file, "Mika-" + this.$runId + "-" + System.currentTimeMillis() + "." + this.$format.getExtension());
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                TaskReportExport.INSTANCE.write(this.$r, this.$format, fileOutputStream);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, null);
                Context context = this.$context;
                return FileProvider.getUriForFile(context, context.getPackageName() + ".reportfiles", file2);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }
}
