package com.wangzan101.mika.personal;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.learn.memory.Change;
import com.wangzan101.mika.core.learn.memory.MemoryKind;
import com.wangzan101.mika.core.learn.memory.MemorySource;
import com.wangzan101.mika.core.personal.PersonalActions;
import com.wangzan101.mika.core.personal.PersonalSystemException;
import com.wangzan101.mika.task.TaskRun;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PersonalRuntime.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016¨\u0006\u000e"}, d2 = {"com/wangzan101/mika/personal/PersonalRuntime$actions$1", "Lcom/wangzan101/mika/core/personal/PersonalActions;", RootControl.KEY_START, "", TerminalActivity.EXTRA_CONVERSATION, "", TaskService.EXTRA_GOAL, "revise", "instruction", "cancel", "remember", "text", "quote", "memory", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PersonalRuntime$actions$1 implements PersonalActions {
    final /* synthetic */ PersonalRuntime this$0;

    PersonalRuntime$actions$1(PersonalRuntime personalRuntime) {
        this.this$0 = personalRuntime;
    }

    @Override // com.wangzan101.mika.core.personal.PersonalActions
    public void start(String conversationId, String goal) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        this.this$0.app.getConversations().setTitle(conversationId, StringsKt.take(goal, 50));
        TaskService.INSTANCE.start(this.this$0.app, goal, (16 & 4) != 0 ? null : conversationId, (16 & 8) != 0 ? null : null, (16 & 16) != 0 ? null : null);
    }

    @Override // com.wangzan101.mika.core.personal.PersonalActions
    public String revise(String conversationId, String instruction) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(instruction, "instruction");
        TaskRun taskRunRun = this.this$0.app.getTaskState().run(conversationId);
        if (taskRunRun == null) {
            throw new IllegalStateException("任务还未就绪或已经结束，请先查看任务详情。".toString());
        }
        if (taskRunRun.getState().getValue() instanceof TaskState.Terminal) {
            throw new IllegalArgumentException("任务已结束，请明确交代新的任务。".toString());
        }
        TaskRun.steer$default(taskRunRun, instruction, null, 2, null);
        return "补充已交给原任务。";
    }

    @Override // com.wangzan101.mika.core.personal.PersonalActions
    public String cancel(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        TaskRun taskRunRun = this.this$0.app.getTaskState().run(conversationId);
        if (taskRunRun != null) {
            TaskService.INSTANCE.cancel(this.this$0.app, taskRunRun.getKey());
            return "已请求停止，等待执行服务交代当前进展。";
        }
        throw new PersonalSystemException("stop_not_ready", "任务还未就绪或已经结束，请查看任务详情。");
    }

    @Override // com.wangzan101.mika.core.personal.PersonalActions
    public String remember(String text, String quote) throws Throwable {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(quote, "quote");
        if (!this.this$0.app.getMemory().settings().getSwitches().getValue().getUseMemory()) {
            throw new IllegalArgumentException("记忆已关闭，可在记忆与技能里开启。".toString());
        }
        if (!new Regex("记住|记一下|记下来|别忘|remember", RegexOption.IGNORE_CASE).containsMatchIn(quote)) {
            throw new IllegalArgumentException("只有明确要求记住的内容才会存入长期记忆。".toString());
        }
        Object objM7691addBWLJW6A = this.this$0.app.getMemory().store().m7691addBWLJW6A(MemoryKind.preference, text, CollectionsKt.emptyList(), new MemorySource("user_said", StringsKt.take(quote, 4000), "personal-main", System.currentTimeMillis(), (String) null, 16, (DefaultConstructorMarker) null));
        ResultKt.throwOnFailure(objM7691addBWLJW6A);
        return "已保存：" + ((Change.Added) objM7691addBWLJW6A).getItem().getContent();
    }

    @Override // com.wangzan101.mika.core.personal.PersonalActions
    public String memory() {
        return !this.this$0.app.getMemory().settings().getSwitches().getValue().getUseMemory() ? "用户关闭了长期记忆。" : PersonalRuntimeKt.personalMemoryText$default(this.this$0.app.getMemory().store().getItems().getValue(), 0, 2, null);
    }
}
