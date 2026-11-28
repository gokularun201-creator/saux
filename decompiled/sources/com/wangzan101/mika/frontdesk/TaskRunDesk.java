package com.wangzan101.mika.frontdesk;

import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.task.TaskRun;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: DeskRegistry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\tH\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\tH\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/frontdesk/TaskRunDesk;", "Lcom/wangzan101/mika/frontdesk/DeskRun;", KnowledgeIndex.APP, "Lcom/wangzan101/mika/MikaApp;", "run", "Lcom/wangzan101/mika/task/TaskRun;", "<init>", "(Lcom/wangzan101/mika/MikaApp;Lcom/wangzan101/mika/task/TaskRun;)V", TerminalActivity.EXTRA_CONVERSATION, "", "getConversationId", "()Ljava/lang/String;", "key", "getKey", "state", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/wangzan101/mika/core/agent/TaskState;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "steer", "", "words", TaskService.EXTRA_ANSWER, "", "cancel", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class TaskRunDesk implements DeskRun {
    private final MikaApp app;
    private final TaskRun run;

    public TaskRunDesk(MikaApp app, TaskRun run) {
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(run, "run");
        this.app = app;
        this.run = run;
    }

    @Override // com.wangzan101.mika.frontdesk.DeskRun
    public String getConversationId() {
        return this.run.getConversationId();
    }

    @Override // com.wangzan101.mika.frontdesk.DeskRun
    public String getKey() {
        return this.run.getKey();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.frontdesk.TaskRunDesk$steer$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeskRegistry.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
        AnonymousClass1(Object obj) {
            super(2, obj, TaskRun.class, "steer", "steer(Ljava/lang/String;Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
            invoke2(str, str2);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p0, String p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            ((TaskRun) this.receiver).steer(p0, p1);
        }
    }

    @Override // com.wangzan101.mika.frontdesk.DeskRun
    public StateFlow<TaskState> getState() {
        return this.run.getState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List steer$lambda$0(TaskRunDesk taskRunDesk) {
        return taskRunDesk.run.getSteers().getValue();
    }

    @Override // com.wangzan101.mika.frontdesk.DeskRun
    public boolean steer(String words) {
        Intrinsics.checkNotNullParameter(words, "words");
        return DeskRegistryKt.steerLocally(words, new AnonymousClass1(this.run), new Function0() { // from class: com.wangzan101.mika.frontdesk.TaskRunDesk$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TaskRunDesk.steer$lambda$0(this.f$0);
            }
        });
    }

    @Override // com.wangzan101.mika.frontdesk.DeskRun
    public void answer(String words) {
        Intrinsics.checkNotNullParameter(words, "words");
        TaskService.INSTANCE.answer(this.app, words, this.run.getKey());
    }

    @Override // com.wangzan101.mika.frontdesk.DeskRun
    public void cancel() {
        TaskService.INSTANCE.cancel(this.app, this.run.getKey());
    }
}
