package com.wangzan101.mika.task;

import android.util.DisplayMetrics;
import com.wangzan101.mika.cap.sandbox.SandboxDirs;
import com.wangzan101.mika.cap.web.WebOwner;
import com.wangzan101.mika.cap.web.WebStack;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: RunPrepStages.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/cap/web/WebStack;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunPrepStagesKt$assembleWeb$web$1$stack$2", f = "RunPrepStages.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RunPrepStagesKt$assembleWeb$web$1$stack$2 extends SuspendLambda implements Function1<Continuation<? super WebStack>, Object> {
    final /* synthetic */ DisplayMetrics $metrics;
    final /* synthetic */ TaskRun $this_assembleWeb;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunPrepStagesKt$assembleWeb$web$1$stack$2(TaskRun taskRun, DisplayMetrics displayMetrics, Continuation<? super RunPrepStagesKt$assembleWeb$web$1$stack$2> continuation) {
        super(1, continuation);
        this.$this_assembleWeb = taskRun;
        this.$metrics = displayMetrics;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RunPrepStagesKt$assembleWeb$web$1$stack$2(this.$this_assembleWeb, this.$metrics, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super WebStack> continuation) {
        return ((RunPrepStagesKt$assembleWeb$web$1$stack$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        WebStack.Companion companion = WebStack.INSTANCE;
        TaskService service = this.$this_assembleWeb.getService();
        String key = this.$this_assembleWeb.getKey();
        int i = this.$metrics.widthPixels;
        int i2 = this.$metrics.heightPixels;
        int i3 = this.$metrics.densityDpi;
        SandboxDirs sandboxDirs = new SandboxDirs(this.$this_assembleWeb.getService());
        return companion.create(service, key, i, i2, i3, (64 & 32) != 0 ? CollectionsKt.emptyList() : null, (64 & 64) != 0 ? null : new WebStack.Workspace(sandboxDirs.workspace(this.$this_assembleWeb.getWorkspaceKey$app_release()), sandboxDirs.getGate(), sandboxDirs.getTree()), (64 & 128) != 0 ? WebOwner.INSTANCE.of(service).getPageKeeper() : null);
    }
}
