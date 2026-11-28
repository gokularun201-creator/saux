package com.wangzan101.mika.task.ui;

import android.content.Context;
import android.net.Uri;
import java.io.IOException;
import java.io.OutputStream;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TaskReportExportMenu.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.ui.TaskReportExportMenuKt$ReportExportMenu$save$1$ok$1", f = "TaskReportExportMenu.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class TaskReportExportMenuKt$ReportExportMenu$save$1$ok$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ TaskReportExport.Format $format;
    final /* synthetic */ TaskReport $report;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskReportExportMenuKt$ReportExportMenu$save$1$ok$1(Context context, Uri uri, TaskReport taskReport, TaskReportExport.Format format, Continuation<? super TaskReportExportMenuKt$ReportExportMenu$save$1$ok$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
        this.$report = taskReport;
        this.$format = format;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskReportExportMenuKt$ReportExportMenu$save$1$ok$1(this.$context, this.$uri, this.$report, this.$format, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((TaskReportExportMenuKt$ReportExportMenu$save$1$ok$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            OutputStream outputStreamOpenOutputStream = this.$context.getContentResolver().openOutputStream(this.$uri, "wt");
            if (outputStreamOpenOutputStream == null) {
                throw new IOException("No destination");
            }
            OutputStream outputStream = outputStreamOpenOutputStream;
            TaskReport taskReport = this.$report;
            TaskReportExport.Format format = this.$format;
            try {
                TaskReportExport.INSTANCE.write(taskReport, format, outputStream);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(outputStream, null);
                z = true;
                return Boxing.boxBoolean(z);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(outputStream, th);
                    throw th2;
                }
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            z = false;
        }
    }
}
