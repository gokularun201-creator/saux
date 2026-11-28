package com.wangzan101.mika.task.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.R;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: TaskReportExportMenu.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.ui.TaskReportExportMenuKt$ReportExportMenu$save$1", f = "TaskReportExportMenu.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
final class TaskReportExportMenuKt$ReportExportMenu$save$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ TaskReportExport.Format $format;
    final /* synthetic */ TaskReport $report;
    final /* synthetic */ MutableState<Boolean> $saving$delegate;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskReportExportMenuKt$ReportExportMenu$save$1(Context context, Uri uri, TaskReport taskReport, TaskReportExport.Format format, MutableState<Boolean> mutableState, Continuation<? super TaskReportExportMenuKt$ReportExportMenu$save$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
        this.$report = taskReport;
        this.$format = format;
        this.$saving$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskReportExportMenuKt$ReportExportMenu$save$1(this.$context, this.$uri, this.$report, this.$format, this.$saving$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TaskReportExportMenuKt$ReportExportMenu$save$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new TaskReportExportMenuKt$ReportExportMenu$save$1$ok$1(this.$context, this.$uri, this.$report, this.$format, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        TaskReportExportMenuKt.ReportExportMenu$lambda$5(this.$saving$delegate, false);
        Toast.makeText(this.$context, zBooleanValue ? R.string.report_saved : R.string.report_save_failed, 1).show();
        return Unit.INSTANCE;
    }
}
