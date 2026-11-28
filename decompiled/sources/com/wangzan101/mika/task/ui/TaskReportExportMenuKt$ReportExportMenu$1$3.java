package com.wangzan101.mika.task.ui;

import android.content.Context;
import android.net.Uri;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: TaskReportExportMenu.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class TaskReportExportMenuKt$ReportExportMenu$1$3 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $choosingShare$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ ManagedActivityResultLauncher<String, Uri> $md;
    final /* synthetic */ MutableState<Boolean> $open$delegate;
    final /* synthetic */ TaskReport $report;
    final /* synthetic */ String $runId;
    final /* synthetic */ ManagedActivityResultLauncher<String, Uri> $txt;
    final /* synthetic */ ManagedActivityResultLauncher<String, Uri> $word;

    TaskReportExportMenuKt$ReportExportMenu$1$3(TaskReport taskReport, Context context, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, String str, ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher, ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher2, ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher3) {
        this.$report = taskReport;
        this.$context = context;
        this.$open$delegate = mutableState;
        this.$choosingShare$delegate = mutableState2;
        this.$runId = str;
        this.$md = managedActivityResultLauncher;
        this.$word = managedActivityResultLauncher2;
        this.$txt = managedActivityResultLauncher3;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(TaskReport taskReport, MutableState mutableState, Context context) {
        TaskReportExportMenuKt.ReportExportMenu$lambda$2(mutableState, false);
        if (taskReport != null) {
            TaskReportExportMenuKt.ReportExportMenu$copy(context, TaskReportExport.INSTANCE.markdown(taskReport));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(TaskReport taskReport, MutableState mutableState, Context context) {
        TaskReportExportMenuKt.ReportExportMenu$lambda$2(mutableState, false);
        if (taskReport != null) {
            TaskReportExportMenuKt.ReportExportMenu$copy(context, TaskReportExport.INSTANCE.text(taskReport));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(MutableState mutableState, MutableState mutableState2) {
        TaskReportExportMenuKt.ReportExportMenu$lambda$2(mutableState, false);
        TaskReportExportMenuKt.ReportExportMenu$lambda$11(mutableState2, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$10$lambda$9$lambda$8(int i, String str, ManagedActivityResultLauncher managedActivityResultLauncher, ManagedActivityResultLauncher managedActivityResultLauncher2, ManagedActivityResultLauncher managedActivityResultLauncher3, MutableState mutableState) {
        TaskReportExportMenuKt.ReportExportMenu$lambda$2(mutableState, false);
        String str2 = "Mika-" + str + "." + TaskReportExport.Format.getEntries().get(i).getExtension();
        if (i == 0) {
            managedActivityResultLauncher.launch(str2);
        } else if (i != 1) {
            managedActivityResultLauncher3.launch(str2);
        } else {
            managedActivityResultLauncher2.launch(str2);
        }
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v27 ??, still in use, count: 1, list:
          (r3v27 ?? I:java.lang.Object) from 0x01a1: INVOKE (r24v0 ?? I:androidx.compose.runtime.Composer), (r3v27 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:208)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public final void invoke(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v27 ??, still in use, count: 1, list:
          (r3v27 ?? I:java.lang.Object) from 0x01a1: INVOKE (r24v0 ?? I:androidx.compose.runtime.Composer), (r3v27 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:208)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r23v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */
}
