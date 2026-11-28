package com.wangzan101.mika.task.ui;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.wangzan101.mika.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunTimelineScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class RunTimelineScreenKt$RunTimelineScreen$1$1$1$1$1 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ ManagedActivityResultLauncher<String, Uri> $saveLog;
    final /* synthetic */ TimelineUi $u;
    final /* synthetic */ RunTimelineViewModel $vm;

    RunTimelineScreenKt$RunTimelineScreen$1$1$1$1$1(TimelineUi timelineUi, ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher, RunTimelineViewModel runTimelineViewModel, Context context) {
        this.$u = timelineUi;
        this.$saveLog = managedActivityResultLauncher;
        this.$vm = runTimelineViewModel;
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
        invoke(lazyItemScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-402649016, i, -1, "com.wangzan101.mika.task.ui.RunTimelineScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RunTimelineScreen.kt:128)");
        }
        TimelineHeader header = ((TimelineUi.Ready) this.$u).getHeader();
        int size = ((TimelineUi.Ready) this.$u).getSteps().size();
        composer.startReplaceGroup(-1746271574);
        boolean zChangedInstance = composer.changedInstance(this.$saveLog) | composer.changedInstance(this.$vm) | composer.changedInstance(this.$context);
        final ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher = this.$saveLog;
        final RunTimelineViewModel runTimelineViewModel = this.$vm;
        final Context context = this.$context;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RunTimelineScreenKt$RunTimelineScreen$1$1$1$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RunTimelineScreenKt$RunTimelineScreen$1$1$1$1$1.invoke$lambda$1$lambda$0(managedActivityResultLauncher, runTimelineViewModel, context);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        RunTimelineScreenKt.HeaderGroup(header, size, (Function0) objRememberedValue, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(ManagedActivityResultLauncher managedActivityResultLauncher, RunTimelineViewModel runTimelineViewModel, Context context) {
        try {
            managedActivityResultLauncher.launch("mika-usage-" + runTimelineViewModel.getRunId() + ".jsonl");
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(context, R.string.timeline_export_failed, 0).show();
        }
        return Unit.INSTANCE;
    }
}
