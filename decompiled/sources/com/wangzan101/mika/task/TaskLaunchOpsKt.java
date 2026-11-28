package com.wangzan101.mika.task;

import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import android.widget.Toast;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.ConversationTitler;
import com.wangzan101.mika.core.agent.FailKind;
import com.wangzan101.mika.core.agent.JudgedOutcome;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.device.access.AppAccessDenied;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.ModelSession;
import com.wangzan101.mika.core.model.usage.ConversationMeter;
import com.wangzan101.mika.core.run.ChannelPeer;
import com.wangzan101.mika.core.run.Delivery;
import com.wangzan101.mika.core.run.DeliveryState;
import com.wangzan101.mika.core.run.RunId;
import com.wangzan101.mika.core.run.RunOrigin;
import com.wangzan101.mika.core.run.RunProvenance;
import com.wangzan101.mika.core.run.StoredRun;
import com.wangzan101.mika.core.trigger.ConditionOutcome;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.memory.MemoryRuntime;
import com.wangzan101.mika.pocket.LockTriggerPolicy;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.settings.FeatureFlags;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: TaskLaunchOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a \u0010\u0003\u001a\u00020\u0004*\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000\u001a \u0001\u0010\b\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006H\u0000\u001a \u0001\u0010\u0016\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006H\u0000\u001a,\u0010\u0019\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0000\u001a\f\u0010\u001e\u001a\u00020\u0004*\u00020\u0002H\u0000\u001a\u001c\u0010\u001f\u001a\u00020\u0004*\u00020\u00022\u0006\u0010 \u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\u001bH\u0000¨\u0006\""}, d2 = {"teachingBlocks", "", "Lcom/wangzan101/mika/task/TaskService;", "finishRejectedStart", "", "triggerKey", "", "mcpExternalId", "begin", "newGoal", "requestedConversation", "provenance", "Lcom/wangzan101/mika/core/run/RunProvenance;", "triggerActionGoal", "triggerThreadId", "messageId", "channelPeer", "Lcom/wangzan101/mika/core/run/ChannelPeer;", "channelMessageId", "triggerCondition", "workflowAttemptId", TaskService.EXTRA_BRIEF, "startNew", "followUp", "Lcom/wangzan101/mika/task/QueuedFollowUp;", "nameConversation", "store", "Lcom/wangzan101/mika/chat/ConversationStore;", "id", "first", "keepForeground", "launch", "run", "Lcom/wangzan101/mika/task/TaskRun;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TaskLaunchOpsKt {
    public static final boolean teachingBlocks(TaskService taskService) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Application application = taskService.getApplication();
        MikaApp mikaApp = application instanceof MikaApp ? (MikaApp) application : null;
        return mikaApp != null && mikaApp.getTeachReady() && mikaApp.getTeach().blocksTasks();
    }

    public static final void finishRejectedStart(TaskService taskService, String str, String str2) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        String strTr = UiTextKt.tr(R.string.teach_blocked_task, new Object[0]);
        if (str != null) {
            TriggerRuntime.INSTANCE.actionFailed(taskService, str, strTr);
        }
        if (str2 != null) {
            Application application = taskService.getApplication();
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
            RemoteTaskHub.ended$default(((MikaApp) application).getRemoteTasks(), str2, new TaskState.Failed(strTr, FailKind.Environment, null, 4, null), CollectionsKt.emptyList(), null, null, 24, null);
        }
    }

    public static final void begin(TaskService taskService, String newGoal, String str, RunProvenance provenance, String str2, String str3, String str4, String str5, String str6, ChannelPeer channelPeer, String str7, String str8, String str9, String str10) {
        TaskRun taskRunByConversation;
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(newGoal, "newGoal");
        Intrinsics.checkNotNullParameter(provenance, "provenance");
        if (teachingBlocks(taskService)) {
            finishRejectedStart(taskService, str2, str5);
            if (provenance.getOrigin() == RunOrigin.Ui) {
                Toast.makeText(taskService, UiTextKt.tr(R.string.teach_blocked_task, new Object[0]), 1).show();
                return;
            }
            return;
        }
        taskService.setParallel$app_release(FeatureFlags.INSTANCE.get(taskService).speedFlags().getParallelTasks());
        if (str != null && (taskRunByConversation = taskService.getCenter$app_release().byConversation(str)) != null && provenance.getOrigin() == RunOrigin.Ui) {
            if (str6 != null) {
                taskRunByConversation.steer(newGoal, str6);
            } else {
                TaskRun.steer$default(taskRunByConversation, newGoal, null, 2, null);
            }
            keepForeground(taskService);
            return;
        }
        if (str6 != null && str != null) {
            TaskQueueOpsKt.startFollowUp(taskService, new QueuedFollowUp(str6, str, newGoal, System.currentTimeMillis(), QueuedSource.Fallback, false, provenance, channelPeer, str7, 32, null));
            keepForeground(taskService);
            return;
        }
        if (str2 != null) {
            List<TaskRun> listRuns = taskService.getCenter$app_release().runs();
            if (!(listRuns instanceof Collection) || !listRuns.isEmpty()) {
                for (TaskRun taskRun : listRuns) {
                    if (Intrinsics.areEqual(taskRun.getTriggerWindowKey(), str2)) {
                        if (taskRun.getConditionCheck$app_release() == (str3 != null)) {
                            keepForeground(taskService);
                            return;
                        }
                    }
                }
            }
        }
        startNew$default(taskService, newGoal, str, provenance, str2, str3, str4, str5, null, str8, channelPeer, str7, str9, str10, 128, null);
    }

    public static /* synthetic */ void startNew$default(TaskService taskService, String str, String str2, RunProvenance runProvenance, String str3, String str4, String str5, String str6, QueuedFollowUp queuedFollowUp, String str7, ChannelPeer channelPeer, String str8, String str9, String str10, int i, Object obj) {
        startNew(taskService, str, str2, (i & 4) != 0 ? new RunProvenance(null, null, 3, null) : runProvenance, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : queuedFollowUp, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? null : channelPeer, (i & 1024) != 0 ? null : str8, (i & 2048) != 0 ? null : str9, (i & 4096) != 0 ? null : str10);
    }

    public static final void startNew(TaskService taskService, String newGoal, String str, RunProvenance provenance, String str2, String str3, String str4, String str5, QueuedFollowUp queuedFollowUp, String str6, ChannelPeer channelPeer, String str7, String str8, String str9) {
        TaskRun taskRun;
        StoredRun storedRunMo7850getYFe6Kiw;
        String str10;
        StoredRun storedRunMo7850getYFe6Kiw2;
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(newGoal, "newGoal");
        Intrinsics.checkNotNullParameter(provenance, "provenance");
        if (teachingBlocks(taskService)) {
            finishRejectedStart(taskService, str2, str5);
            if (queuedFollowUp != null) {
                taskService.getCenter$app_release().getFollowUps().add(queuedFollowUp);
                return;
            } else {
                if (provenance.getOrigin() == RunOrigin.Ui) {
                    Toast.makeText(taskService, UiTextKt.tr(R.string.teach_blocked_task, new Object[0]), 1).show();
                    return;
                }
                return;
            }
        }
        TaskService taskService2 = taskService;
        taskService.setParallel$app_release(FeatureFlags.INSTANCE.get(taskService2).speedFlags().getParallelTasks());
        ConversationStore conversationStoreShared = ConversationStore.INSTANCE.shared(taskService2);
        if (str == null) {
            str = conversationStoreShared.newConversation();
        }
        String str11 = str;
        StartResult<TaskRun> startResultTryStart = taskService.getCenter$app_release().tryStart(str11, newGoal, provenance.getOrigin() == RunOrigin.Trigger || provenance.getOrigin() == RunOrigin.Mcp || provenance.getOrigin() == RunOrigin.Channel, channelPeer, str7, queuedFollowUp);
        if (Intrinsics.areEqual(startResultTryStart, StartResult.DuplicateChannelMessage.INSTANCE)) {
            TaskQueueOpsKt.acknowledgeChannel(taskService, channelPeer, str7);
            return;
        }
        if (Intrinsics.areEqual(startResultTryStart, StartResult.DuplicateFollowUp.INSTANCE)) {
            keepForeground(taskService);
            return;
        }
        if (Intrinsics.areEqual(startResultTryStart, StartResult.AlreadyRunningInConversation.INSTANCE)) {
            keepForeground(taskService);
            return;
        }
        if (startResultTryStart instanceof StartResult.Queued) {
            nameConversation(taskService, conversationStoreShared, str11, newGoal, provenance);
            StartResult.Queued queued = (StartResult.Queued) startResultTryStart;
            ((TaskRun) queued.getRun()).setProvenance$app_release(provenance);
            ((TaskRun) queued.getRun()).setTriggerWindowKey$app_release(str2);
            ((TaskRun) queued.getRun()).setTriggerActionGoal$app_release(str3);
            ((TaskRun) queued.getRun()).setTriggerCondition$app_release(str6);
            ((TaskRun) queued.getRun()).setTriggerThreadId$app_release(str4);
            if (str2 == null || (storedRunMo7850getYFe6Kiw2 = taskService.getCenter$app_release().getStore().mo7850getYFe6Kiw(RunId.m7854constructorimpl(((TaskRun) queued.getRun()).getKey()))) == null) {
                str10 = str11;
            } else {
                str10 = str11;
                taskService.getCenter$app_release().getStore().save(storedRunMo7850getYFe6Kiw2.m7868copyulYrBcw((14207 & 1) != 0 ? storedRunMo7850getYFe6Kiw2.id : null, (14207 & 2) != 0 ? storedRunMo7850getYFe6Kiw2.threadId : null, (14207 & 4) != 0 ? storedRunMo7850getYFe6Kiw2.goal : null, (14207 & 8) != 0 ? storedRunMo7850getYFe6Kiw2.phase : null, (14207 & 16) != 0 ? storedRunMo7850getYFe6Kiw2.reply : null, (14207 & 32) != 0 ? storedRunMo7850getYFe6Kiw2.deliveryId : null, (14207 & 64) != 0 ? storedRunMo7850getYFe6Kiw2.roundInProgress : false, (14207 & 128) != 0 ? storedRunMo7850getYFe6Kiw2.triggerWindowKey : str2, (14207 & 256) != 0 ? storedRunMo7850getYFe6Kiw2.runSucceeded : null, (14207 & 512) != 0 ? storedRunMo7850getYFe6Kiw2.channelPeer : null, (14207 & 1024) != 0 ? storedRunMo7850getYFe6Kiw2.channelMessageId : null, (14207 & 2048) != 0 ? storedRunMo7850getYFe6Kiw2.userText : str6, (14207 & 4096) != 0 ? storedRunMo7850getYFe6Kiw2.followUpId : null, (14207 & 8192) != 0 ? storedRunMo7850getYFe6Kiw2.recordId : null));
            }
            ((TaskRun) queued.getRun()).setMcpExternalId$app_release(str5);
            ((TaskRun) queued.getRun()).setWorkflowAttemptId$app_release(str8);
            ((TaskRun) queued.getRun()).setBrief$app_release(str9);
            ((TaskRun) queued.getRun()).setChannelPeer$app_release(channelPeer);
            ((TaskRun) queued.getRun()).setChannelMessageId$app_release(str7);
            TaskQueueOpsKt.acceptChannel(taskService, (TaskRun) queued.getRun());
            TaskQueueOpsKt.acknowledgeChannel(taskService, channelPeer, str7);
            taskService.getTaskState$app_release().get_busy().setValue(true);
            String str12 = str10;
            taskService.getTaskState$app_release().get_conversationId().setValue(str12);
            taskService.publishRuns$app_release();
            List<TaskRun> listRunning = taskService.getCenter$app_release().running();
            if ((listRunning instanceof Collection) && listRunning.isEmpty()) {
                ((TaskRun) queued.getRun()).show();
            } else {
                Iterator<T> it = listRunning.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((TaskRun) it.next()).getConversationId(), str12)) {
                    }
                }
                ((TaskRun) queued.getRun()).show();
            }
            ((TaskRun) queued.getRun()).queue(queued.getPosition());
            keepForeground(taskService);
            return;
        }
        if (!(startResultTryStart instanceof StartResult.Started)) {
            throw new NoWhenBranchMatchedException();
        }
        nameConversation(taskService, conversationStoreShared, str11, newGoal, provenance);
        taskService.getTaskState$app_release().get_busy().setValue(true);
        taskService.getTaskState$app_release().get_conversationId().setValue(str11);
        TaskRun taskRun2 = (TaskRun) ((StartResult.Started) startResultTryStart).getRun();
        taskRun2.setProvenance$app_release(provenance);
        taskRun2.setTriggerWindowKey$app_release(str2);
        taskRun2.setTriggerActionGoal$app_release(str3);
        taskRun2.setTriggerCondition$app_release(str6);
        taskRun2.setTriggerThreadId$app_release(str4);
        if (str2 == null || (storedRunMo7850getYFe6Kiw = taskService.getCenter$app_release().getStore().mo7850getYFe6Kiw(RunId.m7854constructorimpl(taskRun2.getKey()))) == null) {
            taskRun = taskRun2;
        } else {
            taskService.getCenter$app_release().getStore().save(storedRunMo7850getYFe6Kiw.m7868copyulYrBcw((14207 & 1) != 0 ? storedRunMo7850getYFe6Kiw.id : null, (14207 & 2) != 0 ? storedRunMo7850getYFe6Kiw.threadId : null, (14207 & 4) != 0 ? storedRunMo7850getYFe6Kiw.goal : null, (14207 & 8) != 0 ? storedRunMo7850getYFe6Kiw.phase : null, (14207 & 16) != 0 ? storedRunMo7850getYFe6Kiw.reply : null, (14207 & 32) != 0 ? storedRunMo7850getYFe6Kiw.deliveryId : null, (14207 & 64) != 0 ? storedRunMo7850getYFe6Kiw.roundInProgress : false, (14207 & 128) != 0 ? storedRunMo7850getYFe6Kiw.triggerWindowKey : str2, (14207 & 256) != 0 ? storedRunMo7850getYFe6Kiw.runSucceeded : null, (14207 & 512) != 0 ? storedRunMo7850getYFe6Kiw.channelPeer : null, (14207 & 1024) != 0 ? storedRunMo7850getYFe6Kiw.channelMessageId : null, (14207 & 2048) != 0 ? storedRunMo7850getYFe6Kiw.userText : str6, (14207 & 4096) != 0 ? storedRunMo7850getYFe6Kiw.followUpId : null, (14207 & 8192) != 0 ? storedRunMo7850getYFe6Kiw.recordId : null));
            taskRun = taskRun2;
        }
        taskRun.setMcpExternalId$app_release(str5);
        taskRun.setWorkflowAttemptId$app_release(str8);
        taskRun.setBrief$app_release(str9);
        taskRun.setChannelPeer$app_release(channelPeer);
        taskRun.setChannelMessageId$app_release(str7);
        TaskQueueOpsKt.acceptChannel(taskService, taskRun);
        TaskQueueOpsKt.acknowledgeChannel(taskService, channelPeer, str7);
        taskService.publishRuns$app_release();
        taskRun.show();
        TaskRun foreground = taskService.getForeground();
        if (foreground == null || foreground == taskRun || !taskService.getCenter$app_release().running().contains(foreground)) {
            taskService.setForeground$app_release(taskRun);
            TaskNotificationsKt.startInForeground(taskService, taskRun, TaskNotificationsKt.progressNotification(taskService, taskRun, taskRun.getState().getValue()));
        } else {
            keepForeground(taskService);
        }
        launch(taskService, taskRun, conversationStoreShared);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskLaunchOpsKt$nameConversation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskLaunchOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskLaunchOpsKt$nameConversation$1", f = "TaskLaunchOps.kt", i = {}, l = {201}, m = "invokeSuspend", n = {}, s = {})
    static final class C17281 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $first;
        final /* synthetic */ String $id;
        final /* synthetic */ ConversationStore $store;
        final /* synthetic */ TaskService $this_nameConversation;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17281(TaskService taskService, String str, ConversationStore conversationStore, String str2, Continuation<? super C17281> continuation) {
            super(2, continuation);
            this.$this_nameConversation = taskService;
            this.$id = str;
            this.$store = conversationStore;
            this.$first = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17281 c17281 = new C17281(this.$this_nameConversation, this.$id, this.$store, this.$first, continuation);
            c17281.L$0 = obj;
            return c17281;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17281) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM9749constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    final TaskService taskService = this.$this_nameConversation;
                    String str = this.$id;
                    ConversationStore conversationStore = this.$store;
                    String str2 = this.$first;
                    Result.Companion companion = Result.INSTANCE;
                    final TaskEnvironment taskEnvironmentOf = TaskEnvironment.INSTANCE.of(taskService);
                    final String strM7757ofL69QZhE = ModelSession.INSTANCE.m7757ofL69QZhE(str);
                    ConversationTitler conversationTitler = ConversationTitler.INSTANCE;
                    Function0<? extends List<? extends ChatModel>> function0 = new Function0() { // from class: com.wangzan101.mika.task.TaskLaunchOpsKt$nameConversation$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TaskLaunchOpsKt.C17281.invokeSuspend$lambda$1$lambda$0(taskEnvironmentOf, taskService, strM7757ofL69QZhE);
                        }
                    };
                    this.label = 1;
                    if (conversationTitler.ensure(conversationStore, str, str2, function0, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl == null || !(thM9752exceptionOrNullimpl instanceof CancellationException)) {
                return Unit.INSTANCE;
            }
            throw thM9752exceptionOrNullimpl;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List invokeSuspend$lambda$1$lambda$0(TaskEnvironment taskEnvironment, TaskService taskService, String str) {
            return CollectionsKt.listOfNotNull((Object[]) new ChatModel[]{taskEnvironment.getLightModelFactory().invoke(taskService, ModelSession.m7749boximpl(str)), taskEnvironment.getModelFactory().invoke(taskService, ModelSession.m7749boximpl(str))});
        }
    }

    public static final void nameConversation(TaskService taskService, ConversationStore store, String id, String first, RunProvenance provenance) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(provenance, "provenance");
        if (provenance.getOrigin() == RunOrigin.Ui || provenance.getOrigin() == RunOrigin.Mcp || provenance.getOrigin() == RunOrigin.Channel) {
            BuildersKt__Builders_commonKt.launch$default(taskService.getScope(), Dispatchers.getIO().plus(store.meter(id)), null, new C17281(taskService, id, store, first, null), 2, null);
        }
    }

    public static final void keepForeground(TaskService taskService) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        TaskRun foreground = taskService.getForeground();
        if (foreground != null) {
            TaskNotificationsKt.startInForeground(taskService, foreground, TaskNotificationsKt.progressNotification(taskService, foreground, foreground.getState().getValue()));
        } else {
            TaskNotificationsKt.startInForeground(taskService, null, TaskNotificationsKt.preparingNotification(taskService));
        }
    }

    public static final void launch(TaskService taskService, final TaskRun run, ConversationStore store) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(run, "run");
        Intrinsics.checkNotNullParameter(store, "store");
        final Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(taskService.getScope(), null, null, new TaskLaunchOpsKt$launch$waitingLockWatcher$1(run, taskService, null), 3, null);
        ConversationMeter conversationMeterMeter = store.meter(run.getConversationId());
        run.setJob$app_release(BuildersKt__Builders_commonKt.launch$default(taskService.getScope(), conversationMeterMeter, null, new AnonymousClass1(taskService, run, taskService, store, conversationMeterMeter, null), 2, null));
        Job job = run.getJob();
        if (job != null) {
            job.invokeOnCompletion(new Function1() { // from class: com.wangzan101.mika.task.TaskLaunchOpsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TaskLaunchOpsKt.launch$lambda$7(jobLaunch$default, run, (Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskLaunchOpsKt$launch$1, reason: invalid class name */
    /* JADX INFO: compiled from: TaskLaunchOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskLaunchOpsKt$launch$1", f = "TaskLaunchOps.kt", i = {0, 0, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 5, 7, 7, 7, 7, 7, 7, 8, 8}, l = {236, 236, 269, 271, 288, 288, 292, 309, 311, 337}, m = "invokeSuspend", n = {"$this$launch", "limitMinutes", "$this$launch", "limitMinutes", "$this$launch", "end", "draft", "stopRunId", "$this$launch", "end", "draft", "stopRunId", "workflowJudged", "outcome", "outcome", "end", "workflowJudged", "deliveryId", "delivered", KnowledgeIndex.APP, "$this$invokeSuspend_u24lambda_u2412", "end", "delivered"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$10", "L$0", "L$1"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ConversationMeter $meter;
        final /* synthetic */ TaskRun $run;
        final /* synthetic */ TaskService $service;
        final /* synthetic */ ConversationStore $store;
        final /* synthetic */ TaskService $this_launch;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(TaskService taskService, TaskRun taskRun, TaskService taskService2, ConversationStore conversationStore, ConversationMeter conversationMeter, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_launch = taskService;
            this.$run = taskRun;
            this.$service = taskService2;
            this.$store = conversationStore;
            this.$meter = conversationMeter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_launch, this.$run, this.$service, this.$store, this.$meter, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:112:0x02bb  */
        /* JADX WARN: Code duplicated, block: B:117:0x02dd  */
        /* JADX WARN: Code duplicated, block: B:118:0x02e5  */
        /* JADX WARN: Code duplicated, block: B:121:0x02f4  */
        /* JADX WARN: Code duplicated, block: B:123:0x02fe  */
        /* JADX WARN: Code duplicated, block: B:128:0x030c  */
        /* JADX WARN: Code duplicated, block: B:130:0x030f  */
        /* JADX WARN: Code duplicated, block: B:136:0x0334  */
        /* JADX WARN: Code duplicated, block: B:139:0x037e  */
        /* JADX WARN: Code duplicated, block: B:142:0x03de  */
        /* JADX WARN: Code duplicated, block: B:145:0x03f4 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:151:0x040c  */
        /* JADX WARN: Code duplicated, block: B:153:0x0410  */
        /* JADX WARN: Code duplicated, block: B:156:0x0419  */
        /* JADX WARN: Code duplicated, block: B:158:0x0446 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:162:0x044d  */
        /* JADX WARN: Code duplicated, block: B:165:0x045c  */
        /* JADX WARN: Code duplicated, block: B:172:0x048c  */
        /* JADX WARN: Code duplicated, block: B:174:0x0490  */
        /* JADX WARN: Code duplicated, block: B:176:0x049e  */
        /* JADX WARN: Code duplicated, block: B:178:0x04a2  */
        /* JADX WARN: Code duplicated, block: B:179:0x04a5  */
        /* JADX WARN: Code duplicated, block: B:181:0x04a8  */
        /* JADX WARN: Code duplicated, block: B:183:0x04ae  */
        /* JADX WARN: Code duplicated, block: B:187:0x04cb  */
        /* JADX WARN: Code duplicated, block: B:190:0x04d6  */
        /* JADX WARN: Code duplicated, block: B:193:0x04e1  */
        /* JADX WARN: Code duplicated, block: B:196:0x04ec  */
        /* JADX WARN: Code duplicated, block: B:199:0x0575 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:200:0x0576  */
        /* JADX WARN: Code duplicated, block: B:203:0x058c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:204:0x058d  */
        /* JADX WARN: Code duplicated, block: B:212:0x05a7  */
        /* JADX WARN: Code duplicated, block: B:213:0x05ae A[PHI: r3
  0x05ae: PHI (r3v16 ??) = (r3v44 ??), (r3v45 ??), (r3v46 ??) binds: [B:195:0x04ea, B:211:0x05a5, B:212:0x05a7] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:215:0x05bd  */
        /* JADX WARN: Code duplicated, block: B:217:0x05e2 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:220:0x05ef  */
        /* JADX WARN: Code duplicated, block: B:227:0x065d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:228:0x065e  */
        /* JADX WARN: Code duplicated, block: B:231:0x06df A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:232:0x06e0  */
        /* JADX WARN: Code duplicated, block: B:240:0x06fa  */
        /* JADX WARN: Code duplicated, block: B:243:0x0705  */
        /* JADX WARN: Code duplicated, block: B:246:0x0718  */
        /* JADX WARN: Code duplicated, block: B:248:0x074a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:270:0x0614 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:96:0x0241  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [int] */
        /* JADX WARN: Type inference failed for: r0v100 */
        /* JADX WARN: Type inference failed for: r0v133 */
        /* JADX WARN: Type inference failed for: r0v145 */
        /* JADX WARN: Type inference failed for: r0v168 */
        /* JADX WARN: Type inference failed for: r0v189, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v191, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v201 */
        /* JADX WARN: Type inference failed for: r0v202 */
        /* JADX WARN: Type inference failed for: r0v212 */
        /* JADX WARN: Type inference failed for: r0v218 */
        /* JADX WARN: Type inference failed for: r0v220 */
        /* JADX WARN: Type inference failed for: r0v226 */
        /* JADX WARN: Type inference failed for: r0v228 */
        /* JADX WARN: Type inference failed for: r0v229 */
        /* JADX WARN: Type inference failed for: r0v230 */
        /* JADX WARN: Type inference failed for: r0v231 */
        /* JADX WARN: Type inference failed for: r0v43 */
        /* JADX WARN: Type inference failed for: r0v45, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r15v16 */
        /* JADX WARN: Type inference failed for: r15v23 */
        /* JADX WARN: Type inference failed for: r15v24 */
        /* JADX WARN: Type inference failed for: r24v1 */
        /* JADX WARN: Type inference failed for: r31v0, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v1 */
        /* JADX WARN: Type inference failed for: r3v12 */
        /* JADX WARN: Type inference failed for: r3v14 */
        /* JADX WARN: Type inference failed for: r3v15 */
        /* JADX WARN: Type inference failed for: r3v16 */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v20 */
        /* JADX WARN: Type inference failed for: r3v32 */
        /* JADX WARN: Type inference failed for: r3v41 */
        /* JADX WARN: Type inference failed for: r3v42 */
        /* JADX WARN: Type inference failed for: r3v43 */
        /* JADX WARN: Type inference failed for: r3v44 */
        /* JADX WARN: Type inference failed for: r3v45 */
        /* JADX WARN: Type inference failed for: r3v46 */
        /* JADX WARN: Type inference failed for: r6v0 */
        /* JADX WARN: Type inference failed for: r6v10 */
        /* JADX WARN: Type inference failed for: r6v25, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v26 */
        /* JADX WARN: Type inference failed for: r6v27 */
        /* JADX WARN: Type inference failed for: r6v28, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r6v50 */
        /* JADX WARN: Type inference failed for: r6v63 */
        /* JADX WARN: Type inference failed for: r6v64 */
        /* JADX WARN: Type inference failed for: r6v65 */
        /* JADX WARN: Type inference failed for: r6v66 */
        /* JADX WARN: Type inference failed for: r6v67 */
        /* JADX WARN: Type inference failed for: r6v68 */
        /* JADX WARN: Type inference failed for: r6v69 */
        /* JADX WARN: Type inference failed for: r6v70 */
        /* JADX WARN: Type inference failed for: r6v71 */
        /* JADX WARN: Type inference failed for: r6v72 */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            TaskState.Failed failed;
            String strTr;
            Object objM9749constructorimpl;
            CoroutineScope coroutineScope;
            TaskState.Cancelled failed2;
            CoroutineScope coroutineScope2;
            TaskState taskState;
            String strDraftText;
            String value;
            String str;
            String mcpExternalId;
            JudgedOutcome judgedOutcome;
            Object obj2;
            MutableStateFlow<Set<String>> mutableStateFlow;
            Set<String> value2;
            ?? r6;
            String workflowAttemptId;
            CoroutineDispatcher io2;
            TaskLaunchOpsKt$launch$1$3$1 taskLaunchOpsKt$launch$1$3$1;
            ?? r7;
            ?? r0;
            ?? r8;
            JudgedOutcome judgedOutcome2;
            CoroutineScope coroutineScope3;
            boolean z;
            String str2;
            Object notifyLock;
            TaskService taskService;
            TaskRun taskRun;
            Ref.BooleanRef booleanRef;
            Context applicationContext;
            TaskService taskService2;
            TaskRun taskRun2;
            TaskService taskService3;
            ConversationMeter conversationMeter;
            ConversationStore conversationStore;
            Object objPrepareResult;
            TaskService taskService4;
            TaskState.Failed failed3;
            String strTr2;
            ConditionOutcome.Error error;
            ConditionOutcome conditionOutcome;
            String triggerWindowKey;
            String triggerActionGoal;
            String triggerThreadId;
            boolean z2;
            TaskService taskService5;
            TaskRun taskRun3;
            Object objPrepareResult2;
            ConditionOutcome conditionOutcome2;
            TaskRun taskRun4;
            String value3;
            ?? r9;
            Object objM9749constructorimpl2;
            ?? r1;
            Object objNotifyResult;
            ?? r3;
            ?? r4;
            Throwable thM9752exceptionOrNullimpl;
            ?? r2;
            TaskState taskState2;
            ?? r15;
            Object objLaunchAfter;
            Object objM9749constructorimpl3;
            Throwable thM9752exceptionOrNullimpl2;
            ?? r5;
            Integer numTriggerRunMinutes;
            Object objM9749constructorimpl4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            obj = this.label;
            ?? r10 = 3;
            ?? r11 = 1;
            try {
                try {
                    try {
                        try {
                            switch (obj) {
                                case 0:
                                    ResultKt.throwOnFailure(obj);
                                    coroutineScope = (CoroutineScope) this.L$0;
                                    this.$this_launch.getCenter$app_release().markRunning(this.$run);
                                    numTriggerRunMinutes = this.$run.getTriggerWindowKey() != null ? FeatureFlags.INSTANCE.get(this.$service).triggerRunMinutes() : null;
                                    try {
                                        ConversationStore conversationStore2 = this.$store;
                                        TaskRun taskRun5 = this.$run;
                                        try {
                                            Result.Companion companion = Result.INSTANCE;
                                            objM9749constructorimpl4 = Result.m9749constructorimpl(conversationStore2.turns(taskRun5.getConversationId()));
                                        } catch (Throwable th) {
                                            Result.Companion companion2 = Result.INSTANCE;
                                            objM9749constructorimpl4 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                                        }
                                        List listEmptyList = CollectionsKt.emptyList();
                                        if (Result.m9755isFailureimpl(objM9749constructorimpl4)) {
                                            objM9749constructorimpl4 = listEmptyList;
                                        }
                                        Iterable iterable = (Iterable) objM9749constructorimpl4;
                                        TaskService taskService6 = this.$this_launch;
                                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                                        Iterator it = iterable.iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(TaskRunEndOpsKt.withKeptState(taskService6, (Turn) it.next()));
                                        }
                                        ArrayList arrayList2 = arrayList;
                                        if (numTriggerRunMinutes == null) {
                                            this.L$0 = coroutineScope;
                                            this.L$1 = numTriggerRunMinutes;
                                            this.label = 1;
                                            obj = this.$run.execute(arrayList2, this);
                                            if (obj == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        } else {
                                            this.L$0 = coroutineScope;
                                            this.L$1 = numTriggerRunMinutes;
                                            this.label = 2;
                                            obj = TimeoutKt.withTimeout(((long) numTriggerRunMinutes.intValue()) * 60000, new TaskLaunchOpsKt$launch$1$result$1(this.$run, arrayList2, null), this);
                                            if (obj == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                        failed = (TaskState) obj;
                                    } catch (TimeoutCancellationException unused) {
                                        obj = numTriggerRunMinutes;
                                        if (obj != 0) {
                                            failed2 = new TaskState.Failed(UiTextKt.tr(R.string.task_trigger_time_limit, obj), FailKind.TimeLimit, null, 4, null);
                                        } else {
                                            failed2 = TaskState.Cancelled.INSTANCE;
                                        }
                                        failed = failed2;
                                    }
                                    coroutineScope2 = coroutineScope;
                                    if (this.$run.getShellDied() && !(failed instanceof TaskState.Succeeded)) {
                                        failed = new TaskState.Failed(TaskService.INSTANCE.getSHELL_DIED(), FailKind.Environment, null, 4, null);
                                    }
                                    taskState = failed;
                                    if (Intrinsics.areEqual(taskState, TaskState.Cancelled.INSTANCE)) {
                                        strDraftText = this.$run.draftText();
                                    } else {
                                        strDraftText = null;
                                    }
                                    value = this.$run.getRunId().getValue();
                                    if (value != null) {
                                        TaskRun taskRun6 = this.$run;
                                        if (Intrinsics.areEqual(taskState, TaskState.Cancelled.INSTANCE) || taskRun6.getConditionCheck$app_release() || !taskRun6.hasStopMaterial(strDraftText)) {
                                            str = null;
                                        } else {
                                            str = value;
                                        }
                                    } else {
                                        str = null;
                                    }
                                    if (str != null) {
                                        mutableStateFlow = this.$this_launch.getTaskState$app_release().get_summarizing();
                                        do {
                                            value2 = mutableStateFlow.getValue();
                                        } while (!mutableStateFlow.compareAndSet(value2, SetsKt.plus(value2, str)));
                                        Unit unit = Unit.INSTANCE;
                                    }
                                    mcpExternalId = this.$run.getMcpExternalId();
                                    if (mcpExternalId != null) {
                                        TaskService taskService7 = this.$this_launch;
                                        TaskRun taskRun7 = this.$run;
                                        Application application = taskService7.getApplication();
                                        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                                        ((MikaApp) application).getRemoteTasks().ended(mcpExternalId, taskState, taskRun7.getSteers().getValue(), taskRun7.getRunId().getValue(), taskRun7.getSharedFiles().getValue());
                                        Unit unit2 = Unit.INSTANCE;
                                    }
                                    this.$run.end(taskState);
                                    if (!this.$run.getConditionCheck$app_release()) {
                                        TaskService taskService8 = this.$this_launch;
                                        ConversationStore conversationStore3 = this.$store;
                                        TaskRun taskRun8 = this.$run;
                                        TaskRunEndOpsKt.recordTurn(taskService8, conversationStore3, taskRun8, taskState, taskRun8.getRunId().getValue(), this.$run.getSharedFiles().getValue(), this.$run.getAudios().getValue(), this.$run.getPhotos().getValue(), this.$run.joinedSteers(), this.$run.getUsedGroups(), this.$run.joinedInterrupted(), this.$run.joinedFinished());
                                    }
                                    if (this.$run.getWorkflowAttemptId() != null) {
                                        TaskRun taskRun9 = this.$run;
                                        ConversationStore conversationStore4 = this.$store;
                                        Result.Companion companion3 = Result.INSTANCE;
                                        this.L$0 = coroutineScope2;
                                        this.L$1 = taskState;
                                        this.L$2 = strDraftText;
                                        this.L$3 = str;
                                        this.label = 3;
                                        obj2 = taskRun9.settleOutcome(taskState, conversationStore4, this);
                                        r0 = obj2;
                                        r11 = str;
                                        if (obj2 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        objM9749constructorimpl = Result.m9749constructorimpl((JudgedOutcome) r0);
                                        r7 = r11;
                                        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                                            objM9749constructorimpl = null;
                                        }
                                        judgedOutcome = (JudgedOutcome) objM9749constructorimpl;
                                        r6 = r7;
                                    } else {
                                        judgedOutcome = null;
                                        r6 = str;
                                    }
                                    workflowAttemptId = this.$run.getWorkflowAttemptId();
                                    r8 = r6;
                                    if (workflowAttemptId != null) {
                                        TaskService taskService9 = this.$this_launch;
                                        io2 = Dispatchers.getIO();
                                        taskLaunchOpsKt$launch$1$3$1 = new TaskLaunchOpsKt$launch$1$3$1(taskService9, workflowAttemptId, taskState, judgedOutcome, null);
                                        this.L$0 = coroutineScope2;
                                        this.L$1 = taskState;
                                        this.L$2 = strDraftText;
                                        this.L$3 = r6;
                                        this.L$4 = judgedOutcome;
                                        this.label = 4;
                                        r9 = r6;
                                        if (BuildersKt.withContext(io2, taskLaunchOpsKt$launch$1$3$1, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        Unit unit3 = Unit.INSTANCE;
                                        r8 = r9;
                                    }
                                    judgedOutcome2 = judgedOutcome;
                                    coroutineScope3 = coroutineScope2;
                                    if (r8 != 0) {
                                        TaskRunEndOpsKt.summarizeStop(this.$this_launch, this.$run, r8, strDraftText, this.$store);
                                        Unit unit4 = Unit.INSTANCE;
                                    }
                                    z = taskState instanceof TaskState.Failed;
                                    if (z && !this.$run.getConditionCheck$app_release() && (value3 = this.$run.getRunId().getValue()) != null) {
                                        TaskRunEndOpsKt.summarizeFailure(this.$this_launch, this.$run, value3, ((TaskState.Failed) taskState).getReason(), this.$store);
                                        Unit unit5 = Unit.INSTANCE;
                                    }
                                    if (this.$run.getConditionCheck$app_release()) {
                                        if (taskState instanceof TaskState.Succeeded) {
                                            error = ConditionOutcome.INSTANCE.parse(((TaskState.Succeeded) taskState).getAnswer());
                                        } else {
                                            if (z) {
                                                failed3 = (TaskState.Failed) taskState;
                                            } else {
                                                failed3 = null;
                                            }
                                            if (failed3 != null || (strTr2 = failed3.getReason()) == null) {
                                                strTr2 = UiTextKt.tr(R.string.task_condition_interrupted, new Object[0]);
                                            }
                                            error = new ConditionOutcome.Error(strTr2);
                                        }
                                        conditionOutcome = error;
                                        TriggerRuntime triggerRuntime = TriggerRuntime.INSTANCE;
                                        TaskService taskService10 = this.$service;
                                        triggerWindowKey = this.$run.getTriggerWindowKey();
                                        if (triggerWindowKey == null) {
                                            triggerWindowKey = "";
                                        }
                                        String str3 = triggerWindowKey;
                                        triggerActionGoal = this.$run.getTriggerActionGoal();
                                        if (triggerActionGoal == null) {
                                            triggerActionGoal = "";
                                        }
                                        String str4 = triggerActionGoal;
                                        triggerThreadId = this.$run.getTriggerThreadId();
                                        if (triggerThreadId == null) {
                                            triggerThreadId = "";
                                        }
                                        triggerRuntime.checked(taskService10, str3, str4, triggerThreadId, conditionOutcome);
                                        z2 = conditionOutcome instanceof ConditionOutcome.Error;
                                        r3 = conditionOutcome;
                                        if (z2) {
                                            TaskState.Failed failed4 = new TaskState.Failed(UiTextKt.tr(R.string.task_check_unfinished, ((ConditionOutcome.Error) conditionOutcome).getReason()), FailKind.Environment, null, 4, null);
                                            TaskService taskService11 = this.$this_launch;
                                            ConversationStore conversationStore5 = this.$store;
                                            TaskRun taskRun10 = this.$run;
                                            TaskRunEndOpsKt.recordTurn(taskService11, conversationStore5, taskRun10, failed4, taskRun10.getRunId().getValue(), (2000 & 16) != 0 ? CollectionsKt.emptyList() : null, (2000 & 32) != 0 ? CollectionsKt.emptyList() : this.$run.getAudios().getValue(), (2000 & 64) != 0 ? CollectionsKt.emptyList() : null, (2000 & 128) != 0 ? CollectionsKt.emptyList() : null, (2000 & 256) != 0 ? CollectionsKt.emptyList() : null, (2000 & 512) != 0 ? CollectionsKt.emptyList() : null, (2000 & 1024) != 0 ? CollectionsKt.emptyList() : null);
                                            taskService5 = this.$this_launch;
                                            taskRun3 = this.$run;
                                            Result.Companion companion4 = Result.INSTANCE;
                                            String str5 = "condition:" + taskRun3.getKey();
                                            this.L$0 = conditionOutcome;
                                            this.L$1 = taskRun3;
                                            this.L$2 = taskService5;
                                            this.L$3 = null;
                                            this.L$4 = null;
                                            this.label = 5;
                                            objPrepareResult2 = TaskNotificationsKt.prepareResult(taskService5, taskRun3, failed4, str5, this);
                                            if (objPrepareResult2 == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            conditionOutcome2 = conditionOutcome;
                                            taskRun4 = taskRun3;
                                            r1 = objPrepareResult2;
                                            try {
                                                this.L$0 = conditionOutcome2;
                                                this.L$1 = null;
                                                this.L$2 = null;
                                                this.label = 6;
                                                objNotifyResult = TaskNotificationsKt.notifyResult(taskService5, taskRun4, (Delivery.Result) r1, this);
                                                if (objNotifyResult == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                r10 = conditionOutcome2;
                                                r2 = objNotifyResult;
                                                objM9749constructorimpl2 = Result.m9749constructorimpl((DeliveryState) r2);
                                                r4 = r10;
                                                thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl2);
                                                r3 = r4;
                                                if (thM9752exceptionOrNullimpl != null) {
                                                    Log.w("MikaTask", "condition failure notification failed", thM9752exceptionOrNullimpl);
                                                    r3 = r4;
                                                }
                                                this.$this_launch.getCenter$app_release().markDelivered(this.$run);
                                                if (r3 instanceof ConditionOutcome.Error) {
                                                    this.L$0 = null;
                                                    this.L$1 = null;
                                                    this.L$2 = null;
                                                    this.L$3 = null;
                                                    this.L$4 = null;
                                                    this.label = 7;
                                                    if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass8(this.$this_launch, this.$run, null), this) == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                r10 = conditionOutcome2;
                                                Result.Companion companion5 = Result.INSTANCE;
                                                objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                                                r4 = r10;
                                            }
                                        } else {
                                            this.$this_launch.getCenter$app_release().markDelivered(this.$run);
                                            if (r3 instanceof ConditionOutcome.Error) {
                                                this.L$0 = null;
                                                this.L$1 = null;
                                                this.L$2 = null;
                                                this.L$3 = null;
                                                this.L$4 = null;
                                                this.label = 7;
                                                if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass8(this.$this_launch, this.$run, null), this) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                            }
                                        }
                                        TaskRunEndOpsKt.onRunEnded(this.$this_launch, this.$run, this.$store);
                                        return Unit.INSTANCE;
                                    }
                                    str2 = "result:" + this.$run.getKey();
                                    this.$run.clearTakeoverStage();
                                    notifyLock = this.$this_launch.getNotifyLock();
                                    taskService = this.$this_launch;
                                    taskRun = this.$run;
                                    synchronized (notifyLock) {
                                        ((NotificationManager) taskService.getSystemService(NotificationManager.class)).cancel(taskService.id$app_release(3, taskRun));
                                        Unit unit6 = Unit.INSTANCE;
                                    }
                                    booleanRef = new Ref.BooleanRef();
                                    applicationContext = this.$this_launch.getApplicationContext();
                                    taskService2 = this.$this_launch;
                                    taskRun2 = this.$run;
                                    taskService3 = this.$service;
                                    conversationMeter = this.$meter;
                                    conversationStore = this.$store;
                                    try {
                                        Result.Companion companion6 = Result.INSTANCE;
                                        this.L$0 = taskState;
                                        this.L$1 = judgedOutcome2;
                                        this.L$2 = str2;
                                        this.L$3 = booleanRef;
                                        this.L$4 = applicationContext;
                                        this.L$5 = taskService2;
                                        this.L$6 = taskRun2;
                                        this.L$7 = taskService3;
                                        this.L$8 = conversationMeter;
                                        this.L$9 = conversationStore;
                                        this.L$10 = coroutineScope3;
                                        this.label = 8;
                                        objPrepareResult = TaskNotificationsKt.prepareResult(taskService2, taskRun2, taskState, str2, this);
                                        if (objPrepareResult == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        taskService4 = taskService2;
                                        r15 = objPrepareResult;
                                        taskService4.getCenter$app_release().markResult(taskRun2, (String) TaskService.Companion.describe$app_release$default(TaskService.INSTANCE, taskState, null, 2, null).getSecond(), str2, Boxing.boxBoolean(taskState instanceof TaskState.Succeeded));
                                        RunLearning.Companion companion7 = RunLearning.INSTANCE;
                                        CoroutineScope coroutineScopePlus = CoroutineScopeKt.plus(MemoryRuntime.INSTANCE.of(taskService3).getScope(), conversationMeter);
                                        TaskLaunchOpsKt$launch$1$10$1 taskLaunchOpsKt$launch$1$10$1 = new TaskLaunchOpsKt$launch$1$10$1(booleanRef, taskService4, taskRun2, (Delivery.Result) r15, taskState, coroutineScope3, applicationContext, null);
                                        TaskLaunchOpsKt$launch$1$10$2 taskLaunchOpsKt$launch$1$10$2 = new TaskLaunchOpsKt$launch$1$10$2(taskRun2, judgedOutcome2, coroutineScope3, booleanRef, taskState, conversationStore, applicationContext, null);
                                        this.L$0 = taskState;
                                        this.L$1 = booleanRef;
                                        this.L$2 = null;
                                        this.L$3 = null;
                                        this.L$4 = null;
                                        this.L$5 = null;
                                        this.L$6 = null;
                                        this.L$7 = null;
                                        this.L$8 = null;
                                        this.L$9 = null;
                                        this.L$10 = null;
                                        this.label = 9;
                                        objLaunchAfter = companion7.launchAfter(coroutineScopePlus, taskLaunchOpsKt$launch$1$10$1, taskLaunchOpsKt$launch$1$10$2, this);
                                        if (objLaunchAfter == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        taskState2 = taskState;
                                        r5 = objLaunchAfter;
                                        objM9749constructorimpl3 = Result.m9749constructorimpl((Job) r5);
                                        thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl3);
                                        if (thM9752exceptionOrNullimpl2 != null) {
                                            Log.w("MikaTask", "result notification failed", thM9752exceptionOrNullimpl2);
                                        }
                                        if (booleanRef.element) {
                                            this.$this_launch.getCenter$app_release().markDelivered(this.$run);
                                        }
                                        if (LockTriggerPolicy.INSTANCE.shouldCheck(taskState2)) {
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.L$3 = null;
                                            this.L$4 = null;
                                            this.L$5 = null;
                                            this.L$6 = null;
                                            this.L$7 = null;
                                            this.L$8 = null;
                                            this.L$9 = null;
                                            this.L$10 = null;
                                            this.label = 10;
                                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass12(this.$this_launch, this.$run, null), this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                        TaskRunEndOpsKt.onRunEnded(this.$this_launch, this.$run, this.$store);
                                        return Unit.INSTANCE;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        taskState2 = taskState;
                                        Result.Companion companion8 = Result.INSTANCE;
                                        objM9749constructorimpl3 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                                    }
                                    break;
                                case 1:
                                    Integer num = (Integer) this.L$1;
                                    coroutineScope = (CoroutineScope) this.L$0;
                                    ResultKt.throwOnFailure(obj);
                                    numTriggerRunMinutes = num;
                                    failed = (TaskState) obj;
                                    coroutineScope2 = coroutineScope;
                                    if (this.$run.getShellDied()) {
                                        failed = new TaskState.Failed(TaskService.INSTANCE.getSHELL_DIED(), FailKind.Environment, null, 4, null);
                                    }
                                    taskState = failed;
                                    if (Intrinsics.areEqual(taskState, TaskState.Cancelled.INSTANCE)) {
                                        strDraftText = this.$run.draftText();
                                    } else {
                                        strDraftText = null;
                                    }
                                    value = this.$run.getRunId().getValue();
                                    if (value != null) {
                                        TaskRun taskRun11 = this.$run;
                                        if (Intrinsics.areEqual(taskState, TaskState.Cancelled.INSTANCE)) {
                                            str = null;
                                        } else {
                                            str = null;
                                        }
                                    } else {
                                        str = null;
                                    }
                                    if (str != null) {
                                        mutableStateFlow = this.$this_launch.getTaskState$app_release().get_summarizing();
                                        do {
                                            value2 = mutableStateFlow.getValue();
                                        } while (!mutableStateFlow.compareAndSet(value2, SetsKt.plus(value2, str)));
                                        Unit unit7 = Unit.INSTANCE;
                                    }
                                    mcpExternalId = this.$run.getMcpExternalId();
                                    if (mcpExternalId != null) {
                                        TaskService taskService12 = this.$this_launch;
                                        TaskRun taskRun12 = this.$run;
                                        Application application2 = taskService12.getApplication();
                                        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                                        ((MikaApp) application2).getRemoteTasks().ended(mcpExternalId, taskState, taskRun12.getSteers().getValue(), taskRun12.getRunId().getValue(), taskRun12.getSharedFiles().getValue());
                                        Unit unit8 = Unit.INSTANCE;
                                    }
                                    this.$run.end(taskState);
                                    if (!this.$run.getConditionCheck$app_release()) {
                                        TaskService taskService13 = this.$this_launch;
                                        ConversationStore conversationStore6 = this.$store;
                                        TaskRun taskRun13 = this.$run;
                                        TaskRunEndOpsKt.recordTurn(taskService13, conversationStore6, taskRun13, taskState, taskRun13.getRunId().getValue(), this.$run.getSharedFiles().getValue(), this.$run.getAudios().getValue(), this.$run.getPhotos().getValue(), this.$run.joinedSteers(), this.$run.getUsedGroups(), this.$run.joinedInterrupted(), this.$run.joinedFinished());
                                    }
                                    if (this.$run.getWorkflowAttemptId() != null) {
                                        TaskRun taskRun14 = this.$run;
                                        ConversationStore conversationStore7 = this.$store;
                                        Result.Companion companion9 = Result.INSTANCE;
                                        this.L$0 = coroutineScope2;
                                        this.L$1 = taskState;
                                        this.L$2 = strDraftText;
                                        this.L$3 = str;
                                        this.label = 3;
                                        obj2 = taskRun14.settleOutcome(taskState, conversationStore7, this);
                                        r0 = obj2;
                                        r11 = str;
                                        if (obj2 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        objM9749constructorimpl = Result.m9749constructorimpl((JudgedOutcome) r0);
                                        r7 = r11;
                                        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                                            objM9749constructorimpl = null;
                                        }
                                        judgedOutcome = (JudgedOutcome) objM9749constructorimpl;
                                        r6 = r7;
                                    } else {
                                        judgedOutcome = null;
                                        r6 = str;
                                    }
                                    workflowAttemptId = this.$run.getWorkflowAttemptId();
                                    r8 = r6;
                                    if (workflowAttemptId != null) {
                                        TaskService taskService14 = this.$this_launch;
                                        io2 = Dispatchers.getIO();
                                        taskLaunchOpsKt$launch$1$3$1 = new TaskLaunchOpsKt$launch$1$3$1(taskService14, workflowAttemptId, taskState, judgedOutcome, null);
                                        this.L$0 = coroutineScope2;
                                        this.L$1 = taskState;
                                        this.L$2 = strDraftText;
                                        this.L$3 = r6;
                                        this.L$4 = judgedOutcome;
                                        this.label = 4;
                                        r9 = r6;
                                        if (BuildersKt.withContext(io2, taskLaunchOpsKt$launch$1$3$1, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        Unit unit9 = Unit.INSTANCE;
                                        r8 = r9;
                                    }
                                    judgedOutcome2 = judgedOutcome;
                                    coroutineScope3 = coroutineScope2;
                                    if (r8 != 0) {
                                        TaskRunEndOpsKt.summarizeStop(this.$this_launch, this.$run, r8, strDraftText, this.$store);
                                        Unit unit10 = Unit.INSTANCE;
                                    }
                                    z = taskState instanceof TaskState.Failed;
                                    if (z) {
                                        TaskRunEndOpsKt.summarizeFailure(this.$this_launch, this.$run, value3, ((TaskState.Failed) taskState).getReason(), this.$store);
                                        Unit unit11 = Unit.INSTANCE;
                                    }
                                    if (this.$run.getConditionCheck$app_release()) {
                                        if (taskState instanceof TaskState.Succeeded) {
                                            error = ConditionOutcome.INSTANCE.parse(((TaskState.Succeeded) taskState).getAnswer());
                                        } else {
                                            if (z) {
                                                failed3 = (TaskState.Failed) taskState;
                                            } else {
                                                failed3 = null;
                                            }
                                            if (failed3 != null) {
                                                strTr2 = UiTextKt.tr(R.string.task_condition_interrupted, new Object[0]);
                                            } else {
                                                strTr2 = UiTextKt.tr(R.string.task_condition_interrupted, new Object[0]);
                                            }
                                            error = new ConditionOutcome.Error(strTr2);
                                        }
                                        conditionOutcome = error;
                                        TriggerRuntime triggerRuntime2 = TriggerRuntime.INSTANCE;
                                        TaskService taskService15 = this.$service;
                                        triggerWindowKey = this.$run.getTriggerWindowKey();
                                        if (triggerWindowKey == null) {
                                            triggerWindowKey = "";
                                        }
                                        String str6 = triggerWindowKey;
                                        triggerActionGoal = this.$run.getTriggerActionGoal();
                                        if (triggerActionGoal == null) {
                                            triggerActionGoal = "";
                                        }
                                        String str7 = triggerActionGoal;
                                        triggerThreadId = this.$run.getTriggerThreadId();
                                        if (triggerThreadId == null) {
                                            triggerThreadId = "";
                                        }
                                        triggerRuntime2.checked(taskService15, str6, str7, triggerThreadId, conditionOutcome);
                                        z2 = conditionOutcome instanceof ConditionOutcome.Error;
                                        r3 = conditionOutcome;
                                        if (z2) {
                                            TaskState.Failed failed5 = new TaskState.Failed(UiTextKt.tr(R.string.task_check_unfinished, ((ConditionOutcome.Error) conditionOutcome).getReason()), FailKind.Environment, null, 4, null);
                                            TaskService taskService16 = this.$this_launch;
                                            ConversationStore conversationStore8 = this.$store;
                                            TaskRun taskRun15 = this.$run;
                                            TaskRunEndOpsKt.recordTurn(taskService16, conversationStore8, taskRun15, failed5, taskRun15.getRunId().getValue(), (2000 & 16) != 0 ? CollectionsKt.emptyList() : null, (2000 & 32) != 0 ? CollectionsKt.emptyList() : this.$run.getAudios().getValue(), (2000 & 64) != 0 ? CollectionsKt.emptyList() : null, (2000 & 128) != 0 ? CollectionsKt.emptyList() : null, (2000 & 256) != 0 ? CollectionsKt.emptyList() : null, (2000 & 512) != 0 ? CollectionsKt.emptyList() : null, (2000 & 1024) != 0 ? CollectionsKt.emptyList() : null);
                                            taskService5 = this.$this_launch;
                                            taskRun3 = this.$run;
                                            Result.Companion companion10 = Result.INSTANCE;
                                            String str8 = "condition:" + taskRun3.getKey();
                                            this.L$0 = conditionOutcome;
                                            this.L$1 = taskRun3;
                                            this.L$2 = taskService5;
                                            this.L$3 = null;
                                            this.L$4 = null;
                                            this.label = 5;
                                            objPrepareResult2 = TaskNotificationsKt.prepareResult(taskService5, taskRun3, failed5, str8, this);
                                            if (objPrepareResult2 == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            conditionOutcome2 = conditionOutcome;
                                            taskRun4 = taskRun3;
                                            r1 = objPrepareResult2;
                                            this.L$0 = conditionOutcome2;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 6;
                                            objNotifyResult = TaskNotificationsKt.notifyResult(taskService5, taskRun4, (Delivery.Result) r1, this);
                                            if (objNotifyResult == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            r10 = conditionOutcome2;
                                            r2 = objNotifyResult;
                                            objM9749constructorimpl2 = Result.m9749constructorimpl((DeliveryState) r2);
                                            r4 = r10;
                                            thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl2);
                                            r3 = r4;
                                            if (thM9752exceptionOrNullimpl != null) {
                                                Log.w("MikaTask", "condition failure notification failed", thM9752exceptionOrNullimpl);
                                                r3 = r4;
                                            }
                                            this.$this_launch.getCenter$app_release().markDelivered(this.$run);
                                            if (r3 instanceof ConditionOutcome.Error) {
                                                this.L$0 = null;
                                                this.L$1 = null;
                                                this.L$2 = null;
                                                this.L$3 = null;
                                                this.L$4 = null;
                                                this.label = 7;
                                                if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass8(this.$this_launch, this.$run, null), this) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                            }
                                        } else {
                                            this.$this_launch.getCenter$app_release().markDelivered(this.$run);
                                            if (r3 instanceof ConditionOutcome.Error) {
                                                this.L$0 = null;
                                                this.L$1 = null;
                                                this.L$2 = null;
                                                this.L$3 = null;
                                                this.L$4 = null;
                                                this.label = 7;
                                                if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass8(this.$this_launch, this.$run, null), this) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                            }
                                        }
                                        TaskRunEndOpsKt.onRunEnded(this.$this_launch, this.$run, this.$store);
                                        return Unit.INSTANCE;
                                    }
                                    str2 = "result:" + this.$run.getKey();
                                    this.$run.clearTakeoverStage();
                                    notifyLock = this.$this_launch.getNotifyLock();
                                    taskService = this.$this_launch;
                                    taskRun = this.$run;
                                    synchronized (notifyLock) {
                                        ((NotificationManager) taskService.getSystemService(NotificationManager.class)).cancel(taskService.id$app_release(3, taskRun));
                                        Unit unit12 = Unit.INSTANCE;
                                        booleanRef = new Ref.BooleanRef();
                                        applicationContext = this.$this_launch.getApplicationContext();
                                        taskService2 = this.$this_launch;
                                        taskRun2 = this.$run;
                                        taskService3 = this.$service;
                                        conversationMeter = this.$meter;
                                        conversationStore = this.$store;
                                        Result.Companion companion11 = Result.INSTANCE;
                                        this.L$0 = taskState;
                                        this.L$1 = judgedOutcome2;
                                        this.L$2 = str2;
                                        this.L$3 = booleanRef;
                                        this.L$4 = applicationContext;
                                        this.L$5 = taskService2;
                                        this.L$6 = taskRun2;
                                        this.L$7 = taskService3;
                                        this.L$8 = conversationMeter;
                                        this.L$9 = conversationStore;
                                        this.L$10 = coroutineScope3;
                                        this.label = 8;
                                        objPrepareResult = TaskNotificationsKt.prepareResult(taskService2, taskRun2, taskState, str2, this);
                                        if (objPrepareResult == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        taskService4 = taskService2;
                                        r15 = objPrepareResult;
                                        taskService4.getCenter$app_release().markResult(taskRun2, (String) TaskService.Companion.describe$app_release$default(TaskService.INSTANCE, taskState, null, 2, null).getSecond(), str2, Boxing.boxBoolean(taskState instanceof TaskState.Succeeded));
                                        RunLearning.Companion companion12 = RunLearning.INSTANCE;
                                        CoroutineScope coroutineScopePlus2 = CoroutineScopeKt.plus(MemoryRuntime.INSTANCE.of(taskService3).getScope(), conversationMeter);
                                        TaskLaunchOpsKt$launch$1$10$1 taskLaunchOpsKt$launch$1$10$3 = new TaskLaunchOpsKt$launch$1$10$1(booleanRef, taskService4, taskRun2, (Delivery.Result) r15, taskState, coroutineScope3, applicationContext, null);
                                        TaskLaunchOpsKt$launch$1$10$2 taskLaunchOpsKt$launch$1$10$4 = new TaskLaunchOpsKt$launch$1$10$2(taskRun2, judgedOutcome2, coroutineScope3, booleanRef, taskState, conversationStore, applicationContext, null);
                                        this.L$0 = taskState;
                                        this.L$1 = booleanRef;
                                        this.L$2 = null;
                                        this.L$3 = null;
                                        this.L$4 = null;
                                        this.L$5 = null;
                                        this.L$6 = null;
                                        this.L$7 = null;
                                        this.L$8 = null;
                                        this.L$9 = null;
                                        this.L$10 = null;
                                        this.label = 9;
                                        objLaunchAfter = companion12.launchAfter(coroutineScopePlus2, taskLaunchOpsKt$launch$1$10$3, taskLaunchOpsKt$launch$1$10$4, this);
                                        if (objLaunchAfter == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        taskState2 = taskState;
                                        r5 = objLaunchAfter;
                                        objM9749constructorimpl3 = Result.m9749constructorimpl((Job) r5);
                                        thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl3);
                                        if (thM9752exceptionOrNullimpl2 != null) {
                                            Log.w("MikaTask", "result notification failed", thM9752exceptionOrNullimpl2);
                                        }
                                        if (booleanRef.element) {
                                            this.$this_launch.getCenter$app_release().markDelivered(this.$run);
                                        }
                                        if (LockTriggerPolicy.INSTANCE.shouldCheck(taskState2)) {
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.L$3 = null;
                                            this.L$4 = null;
                                            this.L$5 = null;
                                            this.L$6 = null;
                                            this.L$7 = null;
                                            this.L$8 = null;
                                            this.L$9 = null;
                                            this.L$10 = null;
                                            this.label = 10;
                                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass12(this.$this_launch, this.$run, null), this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                        TaskRunEndOpsKt.onRunEnded(this.$this_launch, this.$run, this.$store);
                                        return Unit.INSTANCE;
                                    }
                                case 2:
                                    Integer num2 = (Integer) this.L$1;
                                    coroutineScope = (CoroutineScope) this.L$0;
                                    ResultKt.throwOnFailure(obj);
                                    numTriggerRunMinutes = num2;
                                    failed = (TaskState) obj;
                                    coroutineScope2 = coroutineScope;
                                    if (this.$run.getShellDied()) {
                                        failed = new TaskState.Failed(TaskService.INSTANCE.getSHELL_DIED(), FailKind.Environment, null, 4, null);
                                    }
                                    taskState = failed;
                                    if (Intrinsics.areEqual(taskState, TaskState.Cancelled.INSTANCE)) {
                                        strDraftText = this.$run.draftText();
                                    } else {
                                        strDraftText = null;
                                    }
                                    value = this.$run.getRunId().getValue();
                                    if (value != null) {
                                        TaskRun taskRun16 = this.$run;
                                        if (Intrinsics.areEqual(taskState, TaskState.Cancelled.INSTANCE)) {
                                            str = null;
                                        } else {
                                            str = null;
                                        }
                                    } else {
                                        str = null;
                                    }
                                    if (str != null) {
                                        mutableStateFlow = this.$this_launch.getTaskState$app_release().get_summarizing();
                                        do {
                                            value2 = mutableStateFlow.getValue();
                                        } while (!mutableStateFlow.compareAndSet(value2, SetsKt.plus(value2, str)));
                                        Unit unit13 = Unit.INSTANCE;
                                    }
                                    mcpExternalId = this.$run.getMcpExternalId();
                                    if (mcpExternalId != null) {
                                        TaskService taskService17 = this.$this_launch;
                                        TaskRun taskRun17 = this.$run;
                                        Application application3 = taskService17.getApplication();
                                        Intrinsics.checkNotNull(application3, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                                        ((MikaApp) application3).getRemoteTasks().ended(mcpExternalId, taskState, taskRun17.getSteers().getValue(), taskRun17.getRunId().getValue(), taskRun17.getSharedFiles().getValue());
                                        Unit unit14 = Unit.INSTANCE;
                                    }
                                    this.$run.end(taskState);
                                    if (!this.$run.getConditionCheck$app_release()) {
                                        TaskService taskService18 = this.$this_launch;
                                        ConversationStore conversationStore9 = this.$store;
                                        TaskRun taskRun18 = this.$run;
                                        TaskRunEndOpsKt.recordTurn(taskService18, conversationStore9, taskRun18, taskState, taskRun18.getRunId().getValue(), this.$run.getSharedFiles().getValue(), this.$run.getAudios().getValue(), this.$run.getPhotos().getValue(), this.$run.joinedSteers(), this.$run.getUsedGroups(), this.$run.joinedInterrupted(), this.$run.joinedFinished());
                                    }
                                    if (this.$run.getWorkflowAttemptId() != null) {
                                        TaskRun taskRun19 = this.$run;
                                        ConversationStore conversationStore10 = this.$store;
                                        Result.Companion companion13 = Result.INSTANCE;
                                        this.L$0 = coroutineScope2;
                                        this.L$1 = taskState;
                                        this.L$2 = strDraftText;
                                        this.L$3 = str;
                                        this.label = 3;
                                        obj2 = taskRun19.settleOutcome(taskState, conversationStore10, this);
                                        r0 = obj2;
                                        r11 = str;
                                        if (obj2 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        objM9749constructorimpl = Result.m9749constructorimpl((JudgedOutcome) r0);
                                        r7 = r11;
                                        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                                            objM9749constructorimpl = null;
                                        }
                                        judgedOutcome = (JudgedOutcome) objM9749constructorimpl;
                                        r6 = r7;
                                    } else {
                                        judgedOutcome = null;
                                        r6 = str;
                                    }
                                    workflowAttemptId = this.$run.getWorkflowAttemptId();
                                    r8 = r6;
                                    if (workflowAttemptId != null) {
                                        TaskService taskService19 = this.$this_launch;
                                        io2 = Dispatchers.getIO();
                                        taskLaunchOpsKt$launch$1$3$1 = new TaskLaunchOpsKt$launch$1$3$1(taskService19, workflowAttemptId, taskState, judgedOutcome, null);
                                        this.L$0 = coroutineScope2;
                                        this.L$1 = taskState;
                                        this.L$2 = strDraftText;
                                        this.L$3 = r6;
                                        this.L$4 = judgedOutcome;
                                        this.label = 4;
                                        r9 = r6;
                                        if (BuildersKt.withContext(io2, taskLaunchOpsKt$launch$1$3$1, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        Unit unit15 = Unit.INSTANCE;
                                        r8 = r9;
                                    }
                                    judgedOutcome2 = judgedOutcome;
                                    coroutineScope3 = coroutineScope2;
                                    if (r8 != 0) {
                                        TaskRunEndOpsKt.summarizeStop(this.$this_launch, this.$run, r8, strDraftText, this.$store);
                                        Unit unit16 = Unit.INSTANCE;
                                    }
                                    z = taskState instanceof TaskState.Failed;
                                    if (z) {
                                        TaskRunEndOpsKt.summarizeFailure(this.$this_launch, this.$run, value3, ((TaskState.Failed) taskState).getReason(), this.$store);
                                        Unit unit17 = Unit.INSTANCE;
                                    }
                                    if (this.$run.getConditionCheck$app_release()) {
                                        if (taskState instanceof TaskState.Succeeded) {
                                            error = ConditionOutcome.INSTANCE.parse(((TaskState.Succeeded) taskState).getAnswer());
                                        } else {
                                            if (z) {
                                                failed3 = (TaskState.Failed) taskState;
                                            } else {
                                                failed3 = null;
                                            }
                                            if (failed3 != null) {
                                                strTr2 = UiTextKt.tr(R.string.task_condition_interrupted, new Object[0]);
                                            } else {
                                                strTr2 = UiTextKt.tr(R.string.task_condition_interrupted, new Object[0]);
                                            }
                                            error = new ConditionOutcome.Error(strTr2);
                                        }
                                        conditionOutcome = error;
                                        TriggerRuntime triggerRuntime3 = TriggerRuntime.INSTANCE;
                                        TaskService taskService110 = this.$service;
                                        triggerWindowKey = this.$run.getTriggerWindowKey();
                                        if (triggerWindowKey == null) {
                                            triggerWindowKey = "";
                                        }
                                        String str9 = triggerWindowKey;
                                        triggerActionGoal = this.$run.getTriggerActionGoal();
                                        if (triggerActionGoal == null) {
                                            triggerActionGoal = "";
                                        }
                                        String str10 = triggerActionGoal;
                                        triggerThreadId = this.$run.getTriggerThreadId();
                                        if (triggerThreadId == null) {
                                            triggerThreadId = "";
                                        }
                                        triggerRuntime3.checked(taskService110, str9, str10, triggerThreadId, conditionOutcome);
                                        z2 = conditionOutcome instanceof ConditionOutcome.Error;
                                        r3 = conditionOutcome;
                                        if (z2) {
                                            TaskState.Failed failed6 = new TaskState.Failed(UiTextKt.tr(R.string.task_check_unfinished, ((ConditionOutcome.Error) conditionOutcome).getReason()), FailKind.Environment, null, 4, null);
                                            TaskService taskService111 = this.$this_launch;
                                            ConversationStore conversationStore11 = this.$store;
                                            TaskRun taskRun110 = this.$run;
                                            TaskRunEndOpsKt.recordTurn(taskService111, conversationStore11, taskRun110, failed6, taskRun110.getRunId().getValue(), (2000 & 16) != 0 ? CollectionsKt.emptyList() : null, (2000 & 32) != 0 ? CollectionsKt.emptyList() : this.$run.getAudios().getValue(), (2000 & 64) != 0 ? CollectionsKt.emptyList() : null, (2000 & 128) != 0 ? CollectionsKt.emptyList() : null, (2000 & 256) != 0 ? CollectionsKt.emptyList() : null, (2000 & 512) != 0 ? CollectionsKt.emptyList() : null, (2000 & 1024) != 0 ? CollectionsKt.emptyList() : null);
                                            taskService5 = this.$this_launch;
                                            taskRun3 = this.$run;
                                            Result.Companion companion14 = Result.INSTANCE;
                                            String str11 = "condition:" + taskRun3.getKey();
                                            this.L$0 = conditionOutcome;
                                            this.L$1 = taskRun3;
                                            this.L$2 = taskService5;
                                            this.L$3 = null;
                                            this.L$4 = null;
                                            this.label = 5;
                                            objPrepareResult2 = TaskNotificationsKt.prepareResult(taskService5, taskRun3, failed6, str11, this);
                                            if (objPrepareResult2 == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            conditionOutcome2 = conditionOutcome;
                                            taskRun4 = taskRun3;
                                            r1 = objPrepareResult2;
                                            this.L$0 = conditionOutcome2;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 6;
                                            objNotifyResult = TaskNotificationsKt.notifyResult(taskService5, taskRun4, (Delivery.Result) r1, this);
                                            if (objNotifyResult == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            r10 = conditionOutcome2;
                                            r2 = objNotifyResult;
                                            objM9749constructorimpl2 = Result.m9749constructorimpl((DeliveryState) r2);
                                            r4 = r10;
                                            thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl2);
                                            r3 = r4;
                                            if (thM9752exceptionOrNullimpl != null) {
                                                Log.w("MikaTask", "condition failure notification failed", thM9752exceptionOrNullimpl);
                                                r3 = r4;
                                            }
                                            this.$this_launch.getCenter$app_release().markDelivered(this.$run);
                                            if (r3 instanceof ConditionOutcome.Error) {
                                                this.L$0 = null;
                                                this.L$1 = null;
                                                this.L$2 = null;
                                                this.L$3 = null;
                                                this.L$4 = null;
                                                this.label = 7;
                                                if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass8(this.$this_launch, this.$run, null), this) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                            }
                                        } else {
                                            this.$this_launch.getCenter$app_release().markDelivered(this.$run);
                                            if (r3 instanceof ConditionOutcome.Error) {
                                                this.L$0 = null;
                                                this.L$1 = null;
                                                this.L$2 = null;
                                                this.L$3 = null;
                                                this.L$4 = null;
                                                this.label = 7;
                                                if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass8(this.$this_launch, this.$run, null), this) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                            }
                                        }
                                        TaskRunEndOpsKt.onRunEnded(this.$this_launch, this.$run, this.$store);
                                        return Unit.INSTANCE;
                                    }
                                    str2 = "result:" + this.$run.getKey();
                                    this.$run.clearTakeoverStage();
                                    notifyLock = this.$this_launch.getNotifyLock();
                                    taskService = this.$this_launch;
                                    taskRun = this.$run;
                                    synchronized (notifyLock) {
                                        ((NotificationManager) taskService.getSystemService(NotificationManager.class)).cancel(taskService.id$app_release(3, taskRun));
                                        Unit unit18 = Unit.INSTANCE;
                                        booleanRef = new Ref.BooleanRef();
                                        applicationContext = this.$this_launch.getApplicationContext();
                                        taskService2 = this.$this_launch;
                                        taskRun2 = this.$run;
                                        taskService3 = this.$service;
                                        conversationMeter = this.$meter;
                                        conversationStore = this.$store;
                                        Result.Companion companion15 = Result.INSTANCE;
                                        this.L$0 = taskState;
                                        this.L$1 = judgedOutcome2;
                                        this.L$2 = str2;
                                        this.L$3 = booleanRef;
                                        this.L$4 = applicationContext;
                                        this.L$5 = taskService2;
                                        this.L$6 = taskRun2;
                                        this.L$7 = taskService3;
                                        this.L$8 = conversationMeter;
                                        this.L$9 = conversationStore;
                                        this.L$10 = coroutineScope3;
                                        this.label = 8;
                                        objPrepareResult = TaskNotificationsKt.prepareResult(taskService2, taskRun2, taskState, str2, this);
                                        if (objPrepareResult == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        taskService4 = taskService2;
                                        r15 = objPrepareResult;
                                        taskService4.getCenter$app_release().markResult(taskRun2, (String) TaskService.Companion.describe$app_release$default(TaskService.INSTANCE, taskState, null, 2, null).getSecond(), str2, Boxing.boxBoolean(taskState instanceof TaskState.Succeeded));
                                        RunLearning.Companion companion16 = RunLearning.INSTANCE;
                                        CoroutineScope coroutineScopePlus3 = CoroutineScopeKt.plus(MemoryRuntime.INSTANCE.of(taskService3).getScope(), conversationMeter);
                                        TaskLaunchOpsKt$launch$1$10$1 taskLaunchOpsKt$launch$1$10$5 = new TaskLaunchOpsKt$launch$1$10$1(booleanRef, taskService4, taskRun2, (Delivery.Result) r15, taskState, coroutineScope3, applicationContext, null);
                                        TaskLaunchOpsKt$launch$1$10$2 taskLaunchOpsKt$launch$1$10$6 = new TaskLaunchOpsKt$launch$1$10$2(taskRun2, judgedOutcome2, coroutineScope3, booleanRef, taskState, conversationStore, applicationContext, null);
                                        this.L$0 = taskState;
                                        this.L$1 = booleanRef;
                                        this.L$2 = null;
                                        this.L$3 = null;
                                        this.L$4 = null;
                                        this.L$5 = null;
                                        this.L$6 = null;
                                        this.L$7 = null;
                                        this.L$8 = null;
                                        this.L$9 = null;
                                        this.L$10 = null;
                                        this.label = 9;
                                        objLaunchAfter = companion16.launchAfter(coroutineScopePlus3, taskLaunchOpsKt$launch$1$10$5, taskLaunchOpsKt$launch$1$10$6, this);
                                        if (objLaunchAfter == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        taskState2 = taskState;
                                        r5 = objLaunchAfter;
                                        objM9749constructorimpl3 = Result.m9749constructorimpl((Job) r5);
                                        thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl3);
                                        if (thM9752exceptionOrNullimpl2 != null) {
                                            Log.w("MikaTask", "result notification failed", thM9752exceptionOrNullimpl2);
                                        }
                                        if (booleanRef.element) {
                                            this.$this_launch.getCenter$app_release().markDelivered(this.$run);
                                        }
                                        if (LockTriggerPolicy.INSTANCE.shouldCheck(taskState2)) {
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.L$3 = null;
                                            this.L$4 = null;
                                            this.L$5 = null;
                                            this.L$6 = null;
                                            this.L$7 = null;
                                            this.L$8 = null;
                                            this.L$9 = null;
                                            this.L$10 = null;
                                            this.label = 10;
                                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass12(this.$this_launch, this.$run, null), this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                        TaskRunEndOpsKt.onRunEnded(this.$this_launch, this.$run, this.$store);
                                        return Unit.INSTANCE;
                                    }
                                case 3:
                                    String str12 = (String) this.L$3;
                                    strDraftText = (String) this.L$2;
                                    taskState = (TaskState) this.L$1;
                                    coroutineScope2 = (CoroutineScope) this.L$0;
                                    ResultKt.throwOnFailure(obj);
                                    r0 = obj;
                                    r11 = str12;
                                    objM9749constructorimpl = Result.m9749constructorimpl((JudgedOutcome) r0);
                                    r7 = r11;
                                    if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                                        objM9749constructorimpl = null;
                                    }
                                    judgedOutcome = (JudgedOutcome) objM9749constructorimpl;
                                    r6 = r7;
                                    workflowAttemptId = this.$run.getWorkflowAttemptId();
                                    r8 = r6;
                                    if (workflowAttemptId != null) {
                                        TaskService taskService112 = this.$this_launch;
                                        io2 = Dispatchers.getIO();
                                        taskLaunchOpsKt$launch$1$3$1 = new TaskLaunchOpsKt$launch$1$3$1(taskService112, workflowAttemptId, taskState, judgedOutcome, null);
                                        this.L$0 = coroutineScope2;
                                        this.L$1 = taskState;
                                        this.L$2 = strDraftText;
                                        this.L$3 = r6;
                                        this.L$4 = judgedOutcome;
                                        this.label = 4;
                                        r9 = r6;
                                        if (BuildersKt.withContext(io2, taskLaunchOpsKt$launch$1$3$1, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        Unit unit19 = Unit.INSTANCE;
                                        r8 = r9;
                                    }
                                    judgedOutcome2 = judgedOutcome;
                                    coroutineScope3 = coroutineScope2;
                                    if (r8 != 0) {
                                        TaskRunEndOpsKt.summarizeStop(this.$this_launch, this.$run, r8, strDraftText, this.$store);
                                        Unit unit110 = Unit.INSTANCE;
                                    }
                                    z = taskState instanceof TaskState.Failed;
                                    if (z) {
                                        TaskRunEndOpsKt.summarizeFailure(this.$this_launch, this.$run, value3, ((TaskState.Failed) taskState).getReason(), this.$store);
                                        Unit unit111 = Unit.INSTANCE;
                                    }
                                    if (this.$run.getConditionCheck$app_release()) {
                                        if (taskState instanceof TaskState.Succeeded) {
                                            error = ConditionOutcome.INSTANCE.parse(((TaskState.Succeeded) taskState).getAnswer());
                                        } else {
                                            if (z) {
                                                failed3 = (TaskState.Failed) taskState;
                                            } else {
                                                failed3 = null;
                                            }
                                            if (failed3 != null) {
                                                strTr2 = UiTextKt.tr(R.string.task_condition_interrupted, new Object[0]);
                                            } else {
                                                strTr2 = UiTextKt.tr(R.string.task_condition_interrupted, new Object[0]);
                                            }
                                            error = new ConditionOutcome.Error(strTr2);
                                        }
                                        conditionOutcome = error;
                                        TriggerRuntime triggerRuntime4 = TriggerRuntime.INSTANCE;
                                        TaskService taskService113 = this.$service;
                                        triggerWindowKey = this.$run.getTriggerWindowKey();
                                        if (triggerWindowKey == null) {
                                            triggerWindowKey = "";
                                        }
                                        String str13 = triggerWindowKey;
                                        triggerActionGoal = this.$run.getTriggerActionGoal();
                                        if (triggerActionGoal == null) {
                                            triggerActionGoal = "";
                                        }
                                        String str14 = triggerActionGoal;
                                        triggerThreadId = this.$run.getTriggerThreadId();
                                        if (triggerThreadId == null) {
                                            triggerThreadId = "";
                                        }
                                        triggerRuntime4.checked(taskService113, str13, str14, triggerThreadId, conditionOutcome);
                                        z2 = conditionOutcome instanceof ConditionOutcome.Error;
                                        r3 = conditionOutcome;
                                        if (z2) {
                                            TaskState.Failed failed7 = new TaskState.Failed(UiTextKt.tr(R.string.task_check_unfinished, ((ConditionOutcome.Error) conditionOutcome).getReason()), FailKind.Environment, null, 4, null);
                                            TaskService taskService114 = this.$this_launch;
                                            ConversationStore conversationStore12 = this.$store;
                                            TaskRun taskRun111 = this.$run;
                                            TaskRunEndOpsKt.recordTurn(taskService114, conversationStore12, taskRun111, failed7, taskRun111.getRunId().getValue(), (2000 & 16) != 0 ? CollectionsKt.emptyList() : null, (2000 & 32) != 0 ? CollectionsKt.emptyList() : this.$run.getAudios().getValue(), (2000 & 64) != 0 ? CollectionsKt.emptyList() : null, (2000 & 128) != 0 ? CollectionsKt.emptyList() : null, (2000 & 256) != 0 ? CollectionsKt.emptyList() : null, (2000 & 512) != 0 ? CollectionsKt.emptyList() : null, (2000 & 1024) != 0 ? CollectionsKt.emptyList() : null);
                                            taskService5 = this.$this_launch;
                                            taskRun3 = this.$run;
                                            Result.Companion companion17 = Result.INSTANCE;
                                            String str15 = "condition:" + taskRun3.getKey();
                                            this.L$0 = conditionOutcome;
                                            this.L$1 = taskRun3;
                                            this.L$2 = taskService5;
                                            this.L$3 = null;
                                            this.L$4 = null;
                                            this.label = 5;
                                            objPrepareResult2 = TaskNotificationsKt.prepareResult(taskService5, taskRun3, failed7, str15, this);
                                            if (objPrepareResult2 == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            conditionOutcome2 = conditionOutcome;
                                            taskRun4 = taskRun3;
                                            r1 = objPrepareResult2;
                                            this.L$0 = conditionOutcome2;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 6;
                                            objNotifyResult = TaskNotificationsKt.notifyResult(taskService5, taskRun4, (Delivery.Result) r1, this);
                                            if (objNotifyResult == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            r10 = conditionOutcome2;
                                            r2 = objNotifyResult;
                                            objM9749constructorimpl2 = Result.m9749constructorimpl((DeliveryState) r2);
                                            r4 = r10;
                                            thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl2);
                                            r3 = r4;
                                            if (thM9752exceptionOrNullimpl != null) {
                                                Log.w("MikaTask", "condition failure notification failed", thM9752exceptionOrNullimpl);
                                                r3 = r4;
                                            }
                                            this.$this_launch.getCenter$app_release().markDelivered(this.$run);
                                            if (r3 instanceof ConditionOutcome.Error) {
                                                this.L$0 = null;
                                                this.L$1 = null;
                                                this.L$2 = null;
                                                this.L$3 = null;
                                                this.L$4 = null;
                                                this.label = 7;
                                                if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass8(this.$this_launch, this.$run, null), this) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                            }
                                        } else {
                                            this.$this_launch.getCenter$app_release().markDelivered(this.$run);
                                            if (r3 instanceof ConditionOutcome.Error) {
                                                this.L$0 = null;
                                                this.L$1 = null;
                                                this.L$2 = null;
                                                this.L$3 = null;
                                                this.L$4 = null;
                                                this.label = 7;
                                                if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass8(this.$this_launch, this.$run, null), this) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                            }
                                        }
                                        TaskRunEndOpsKt.onRunEnded(this.$this_launch, this.$run, this.$store);
                                        return Unit.INSTANCE;
                                    }
                                    str2 = "result:" + this.$run.getKey();
                                    this.$run.clearTakeoverStage();
                                    notifyLock = this.$this_launch.getNotifyLock();
                                    taskService = this.$this_launch;
                                    taskRun = this.$run;
                                    synchronized (notifyLock) {
                                        ((NotificationManager) taskService.getSystemService(NotificationManager.class)).cancel(taskService.id$app_release(3, taskRun));
                                        Unit unit112 = Unit.INSTANCE;
                                        booleanRef = new Ref.BooleanRef();
                                        applicationContext = this.$this_launch.getApplicationContext();
                                        taskService2 = this.$this_launch;
                                        taskRun2 = this.$run;
                                        taskService3 = this.$service;
                                        conversationMeter = this.$meter;
                                        conversationStore = this.$store;
                                        Result.Companion companion18 = Result.INSTANCE;
                                        this.L$0 = taskState;
                                        this.L$1 = judgedOutcome2;
                                        this.L$2 = str2;
                                        this.L$3 = booleanRef;
                                        this.L$4 = applicationContext;
                                        this.L$5 = taskService2;
                                        this.L$6 = taskRun2;
                                        this.L$7 = taskService3;
                                        this.L$8 = conversationMeter;
                                        this.L$9 = conversationStore;
                                        this.L$10 = coroutineScope3;
                                        this.label = 8;
                                        objPrepareResult = TaskNotificationsKt.prepareResult(taskService2, taskRun2, taskState, str2, this);
                                        if (objPrepareResult == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        taskService4 = taskService2;
                                        r15 = objPrepareResult;
                                        taskService4.getCenter$app_release().markResult(taskRun2, (String) TaskService.Companion.describe$app_release$default(TaskService.INSTANCE, taskState, null, 2, null).getSecond(), str2, Boxing.boxBoolean(taskState instanceof TaskState.Succeeded));
                                        RunLearning.Companion companion19 = RunLearning.INSTANCE;
                                        CoroutineScope coroutineScopePlus4 = CoroutineScopeKt.plus(MemoryRuntime.INSTANCE.of(taskService3).getScope(), conversationMeter);
                                        TaskLaunchOpsKt$launch$1$10$1 taskLaunchOpsKt$launch$1$10$7 = new TaskLaunchOpsKt$launch$1$10$1(booleanRef, taskService4, taskRun2, (Delivery.Result) r15, taskState, coroutineScope3, applicationContext, null);
                                        TaskLaunchOpsKt$launch$1$10$2 taskLaunchOpsKt$launch$1$10$8 = new TaskLaunchOpsKt$launch$1$10$2(taskRun2, judgedOutcome2, coroutineScope3, booleanRef, taskState, conversationStore, applicationContext, null);
                                        this.L$0 = taskState;
                                        this.L$1 = booleanRef;
                                        this.L$2 = null;
                                        this.L$3 = null;
                                        this.L$4 = null;
                                        this.L$5 = null;
                                        this.L$6 = null;
                                        this.L$7 = null;
                                        this.L$8 = null;
                                        this.L$9 = null;
                                        this.L$10 = null;
                                        this.label = 9;
                                        objLaunchAfter = companion19.launchAfter(coroutineScopePlus4, taskLaunchOpsKt$launch$1$10$7, taskLaunchOpsKt$launch$1$10$8, this);
                                        if (objLaunchAfter == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        taskState2 = taskState;
                                        r5 = objLaunchAfter;
                                        objM9749constructorimpl3 = Result.m9749constructorimpl((Job) r5);
                                        thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl3);
                                        if (thM9752exceptionOrNullimpl2 != null) {
                                            Log.w("MikaTask", "result notification failed", thM9752exceptionOrNullimpl2);
                                        }
                                        if (booleanRef.element) {
                                            this.$this_launch.getCenter$app_release().markDelivered(this.$run);
                                        }
                                        if (LockTriggerPolicy.INSTANCE.shouldCheck(taskState2)) {
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.L$3 = null;
                                            this.L$4 = null;
                                            this.L$5 = null;
                                            this.L$6 = null;
                                            this.L$7 = null;
                                            this.L$8 = null;
                                            this.L$9 = null;
                                            this.L$10 = null;
                                            this.label = 10;
                                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass12(this.$this_launch, this.$run, null), this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                        TaskRunEndOpsKt.onRunEnded(this.$this_launch, this.$run, this.$store);
                                        return Unit.INSTANCE;
                                    }
                                case 4:
                                    judgedOutcome = (JudgedOutcome) this.L$4;
                                    String str16 = (String) this.L$3;
                                    strDraftText = (String) this.L$2;
                                    taskState = (TaskState) this.L$1;
                                    coroutineScope2 = (CoroutineScope) this.L$0;
                                    ResultKt.throwOnFailure(obj);
                                    r9 = str16;
                                    Unit unit113 = Unit.INSTANCE;
                                    r8 = r9;
                                    judgedOutcome2 = judgedOutcome;
                                    coroutineScope3 = coroutineScope2;
                                    if (r8 != 0) {
                                        TaskRunEndOpsKt.summarizeStop(this.$this_launch, this.$run, r8, strDraftText, this.$store);
                                        Unit unit114 = Unit.INSTANCE;
                                    }
                                    z = taskState instanceof TaskState.Failed;
                                    if (z) {
                                        TaskRunEndOpsKt.summarizeFailure(this.$this_launch, this.$run, value3, ((TaskState.Failed) taskState).getReason(), this.$store);
                                        Unit unit115 = Unit.INSTANCE;
                                    }
                                    if (this.$run.getConditionCheck$app_release()) {
                                        if (taskState instanceof TaskState.Succeeded) {
                                            error = ConditionOutcome.INSTANCE.parse(((TaskState.Succeeded) taskState).getAnswer());
                                        } else {
                                            if (z) {
                                                failed3 = (TaskState.Failed) taskState;
                                            } else {
                                                failed3 = null;
                                            }
                                            if (failed3 != null) {
                                                strTr2 = UiTextKt.tr(R.string.task_condition_interrupted, new Object[0]);
                                            } else {
                                                strTr2 = UiTextKt.tr(R.string.task_condition_interrupted, new Object[0]);
                                            }
                                            error = new ConditionOutcome.Error(strTr2);
                                        }
                                        conditionOutcome = error;
                                        TriggerRuntime triggerRuntime5 = TriggerRuntime.INSTANCE;
                                        TaskService taskService115 = this.$service;
                                        triggerWindowKey = this.$run.getTriggerWindowKey();
                                        if (triggerWindowKey == null) {
                                            triggerWindowKey = "";
                                        }
                                        String str17 = triggerWindowKey;
                                        triggerActionGoal = this.$run.getTriggerActionGoal();
                                        if (triggerActionGoal == null) {
                                            triggerActionGoal = "";
                                        }
                                        String str18 = triggerActionGoal;
                                        triggerThreadId = this.$run.getTriggerThreadId();
                                        if (triggerThreadId == null) {
                                            triggerThreadId = "";
                                        }
                                        triggerRuntime5.checked(taskService115, str17, str18, triggerThreadId, conditionOutcome);
                                        z2 = conditionOutcome instanceof ConditionOutcome.Error;
                                        r3 = conditionOutcome;
                                        if (z2) {
                                            TaskState.Failed failed8 = new TaskState.Failed(UiTextKt.tr(R.string.task_check_unfinished, ((ConditionOutcome.Error) conditionOutcome).getReason()), FailKind.Environment, null, 4, null);
                                            TaskService taskService116 = this.$this_launch;
                                            ConversationStore conversationStore13 = this.$store;
                                            TaskRun taskRun112 = this.$run;
                                            TaskRunEndOpsKt.recordTurn(taskService116, conversationStore13, taskRun112, failed8, taskRun112.getRunId().getValue(), (2000 & 16) != 0 ? CollectionsKt.emptyList() : null, (2000 & 32) != 0 ? CollectionsKt.emptyList() : this.$run.getAudios().getValue(), (2000 & 64) != 0 ? CollectionsKt.emptyList() : null, (2000 & 128) != 0 ? CollectionsKt.emptyList() : null, (2000 & 256) != 0 ? CollectionsKt.emptyList() : null, (2000 & 512) != 0 ? CollectionsKt.emptyList() : null, (2000 & 1024) != 0 ? CollectionsKt.emptyList() : null);
                                            taskService5 = this.$this_launch;
                                            taskRun3 = this.$run;
                                            Result.Companion companion110 = Result.INSTANCE;
                                            String str19 = "condition:" + taskRun3.getKey();
                                            this.L$0 = conditionOutcome;
                                            this.L$1 = taskRun3;
                                            this.L$2 = taskService5;
                                            this.L$3 = null;
                                            this.L$4 = null;
                                            this.label = 5;
                                            objPrepareResult2 = TaskNotificationsKt.prepareResult(taskService5, taskRun3, failed8, str19, this);
                                            if (objPrepareResult2 == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            conditionOutcome2 = conditionOutcome;
                                            taskRun4 = taskRun3;
                                            r1 = objPrepareResult2;
                                            this.L$0 = conditionOutcome2;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 6;
                                            objNotifyResult = TaskNotificationsKt.notifyResult(taskService5, taskRun4, (Delivery.Result) r1, this);
                                            if (objNotifyResult == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            r10 = conditionOutcome2;
                                            r2 = objNotifyResult;
                                            objM9749constructorimpl2 = Result.m9749constructorimpl((DeliveryState) r2);
                                            r4 = r10;
                                            thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl2);
                                            r3 = r4;
                                            if (thM9752exceptionOrNullimpl != null) {
                                                Log.w("MikaTask", "condition failure notification failed", thM9752exceptionOrNullimpl);
                                                r3 = r4;
                                            }
                                            this.$this_launch.getCenter$app_release().markDelivered(this.$run);
                                            if (r3 instanceof ConditionOutcome.Error) {
                                                this.L$0 = null;
                                                this.L$1 = null;
                                                this.L$2 = null;
                                                this.L$3 = null;
                                                this.L$4 = null;
                                                this.label = 7;
                                                if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass8(this.$this_launch, this.$run, null), this) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                            }
                                        } else {
                                            this.$this_launch.getCenter$app_release().markDelivered(this.$run);
                                            if (r3 instanceof ConditionOutcome.Error) {
                                                this.L$0 = null;
                                                this.L$1 = null;
                                                this.L$2 = null;
                                                this.L$3 = null;
                                                this.L$4 = null;
                                                this.label = 7;
                                                if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass8(this.$this_launch, this.$run, null), this) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                            }
                                        }
                                        TaskRunEndOpsKt.onRunEnded(this.$this_launch, this.$run, this.$store);
                                        return Unit.INSTANCE;
                                    }
                                    str2 = "result:" + this.$run.getKey();
                                    this.$run.clearTakeoverStage();
                                    notifyLock = this.$this_launch.getNotifyLock();
                                    taskService = this.$this_launch;
                                    taskRun = this.$run;
                                    synchronized (notifyLock) {
                                        ((NotificationManager) taskService.getSystemService(NotificationManager.class)).cancel(taskService.id$app_release(3, taskRun));
                                        Unit unit116 = Unit.INSTANCE;
                                        booleanRef = new Ref.BooleanRef();
                                        applicationContext = this.$this_launch.getApplicationContext();
                                        taskService2 = this.$this_launch;
                                        taskRun2 = this.$run;
                                        taskService3 = this.$service;
                                        conversationMeter = this.$meter;
                                        conversationStore = this.$store;
                                        Result.Companion companion111 = Result.INSTANCE;
                                        this.L$0 = taskState;
                                        this.L$1 = judgedOutcome2;
                                        this.L$2 = str2;
                                        this.L$3 = booleanRef;
                                        this.L$4 = applicationContext;
                                        this.L$5 = taskService2;
                                        this.L$6 = taskRun2;
                                        this.L$7 = taskService3;
                                        this.L$8 = conversationMeter;
                                        this.L$9 = conversationStore;
                                        this.L$10 = coroutineScope3;
                                        this.label = 8;
                                        objPrepareResult = TaskNotificationsKt.prepareResult(taskService2, taskRun2, taskState, str2, this);
                                        if (objPrepareResult == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        taskService4 = taskService2;
                                        r15 = objPrepareResult;
                                        taskService4.getCenter$app_release().markResult(taskRun2, (String) TaskService.Companion.describe$app_release$default(TaskService.INSTANCE, taskState, null, 2, null).getSecond(), str2, Boxing.boxBoolean(taskState instanceof TaskState.Succeeded));
                                        RunLearning.Companion companion112 = RunLearning.INSTANCE;
                                        CoroutineScope coroutineScopePlus5 = CoroutineScopeKt.plus(MemoryRuntime.INSTANCE.of(taskService3).getScope(), conversationMeter);
                                        TaskLaunchOpsKt$launch$1$10$1 taskLaunchOpsKt$launch$1$10$9 = new TaskLaunchOpsKt$launch$1$10$1(booleanRef, taskService4, taskRun2, (Delivery.Result) r15, taskState, coroutineScope3, applicationContext, null);
                                        TaskLaunchOpsKt$launch$1$10$2 taskLaunchOpsKt$launch$1$10$10 = new TaskLaunchOpsKt$launch$1$10$2(taskRun2, judgedOutcome2, coroutineScope3, booleanRef, taskState, conversationStore, applicationContext, null);
                                        this.L$0 = taskState;
                                        this.L$1 = booleanRef;
                                        this.L$2 = null;
                                        this.L$3 = null;
                                        this.L$4 = null;
                                        this.L$5 = null;
                                        this.L$6 = null;
                                        this.L$7 = null;
                                        this.L$8 = null;
                                        this.L$9 = null;
                                        this.L$10 = null;
                                        this.label = 9;
                                        objLaunchAfter = companion112.launchAfter(coroutineScopePlus5, taskLaunchOpsKt$launch$1$10$9, taskLaunchOpsKt$launch$1$10$10, this);
                                        if (objLaunchAfter == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        taskState2 = taskState;
                                        r5 = objLaunchAfter;
                                        objM9749constructorimpl3 = Result.m9749constructorimpl((Job) r5);
                                        thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl3);
                                        if (thM9752exceptionOrNullimpl2 != null) {
                                            Log.w("MikaTask", "result notification failed", thM9752exceptionOrNullimpl2);
                                        }
                                        if (booleanRef.element) {
                                            this.$this_launch.getCenter$app_release().markDelivered(this.$run);
                                        }
                                        if (LockTriggerPolicy.INSTANCE.shouldCheck(taskState2)) {
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.L$3 = null;
                                            this.L$4 = null;
                                            this.L$5 = null;
                                            this.L$6 = null;
                                            this.L$7 = null;
                                            this.L$8 = null;
                                            this.L$9 = null;
                                            this.L$10 = null;
                                            this.label = 10;
                                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass12(this.$this_launch, this.$run, null), this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                        TaskRunEndOpsKt.onRunEnded(this.$this_launch, this.$run, this.$store);
                                        return Unit.INSTANCE;
                                    }
                                case 5:
                                    TaskService taskService20 = (TaskService) this.L$2;
                                    taskRun4 = (TaskRun) this.L$1;
                                    ConditionOutcome conditionOutcome3 = (ConditionOutcome) this.L$0;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        conditionOutcome2 = conditionOutcome3;
                                        taskService5 = taskService20;
                                        r1 = obj;
                                        this.L$0 = conditionOutcome2;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 6;
                                        objNotifyResult = TaskNotificationsKt.notifyResult(taskService5, taskRun4, (Delivery.Result) r1, this);
                                        if (objNotifyResult == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        r10 = conditionOutcome2;
                                        r2 = objNotifyResult;
                                        objM9749constructorimpl2 = Result.m9749constructorimpl((DeliveryState) r2);
                                        r4 = r10;
                                        thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl2);
                                        r3 = r4;
                                        if (thM9752exceptionOrNullimpl != null) {
                                            Log.w("MikaTask", "condition failure notification failed", thM9752exceptionOrNullimpl);
                                            r3 = r4;
                                        }
                                        this.$this_launch.getCenter$app_release().markDelivered(this.$run);
                                        if (r3 instanceof ConditionOutcome.Error) {
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.L$3 = null;
                                            this.L$4 = null;
                                            this.label = 7;
                                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass8(this.$this_launch, this.$run, null), this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                        TaskRunEndOpsKt.onRunEnded(this.$this_launch, this.$run, this.$store);
                                        return Unit.INSTANCE;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        r10 = conditionOutcome3;
                                        Result.Companion companion20 = Result.INSTANCE;
                                        objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                                        r4 = r10;
                                        thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl2);
                                        r3 = r4;
                                        if (thM9752exceptionOrNullimpl != null) {
                                            Log.w("MikaTask", "condition failure notification failed", thM9752exceptionOrNullimpl);
                                            r3 = r4;
                                        }
                                        this.$this_launch.getCenter$app_release().markDelivered(this.$run);
                                        if (r3 instanceof ConditionOutcome.Error) {
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.L$3 = null;
                                            this.L$4 = null;
                                            this.label = 7;
                                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass8(this.$this_launch, this.$run, null), this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                        TaskRunEndOpsKt.onRunEnded(this.$this_launch, this.$run, this.$store);
                                        return Unit.INSTANCE;
                                    }
                                case 6:
                                    ConditionOutcome conditionOutcome4 = (ConditionOutcome) this.L$0;
                                    ResultKt.throwOnFailure(obj);
                                    r2 = obj;
                                    r10 = conditionOutcome4;
                                    objM9749constructorimpl2 = Result.m9749constructorimpl((DeliveryState) r2);
                                    r4 = r10;
                                    thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl2);
                                    r3 = r4;
                                    if (thM9752exceptionOrNullimpl != null) {
                                        Log.w("MikaTask", "condition failure notification failed", thM9752exceptionOrNullimpl);
                                        r3 = r4;
                                    }
                                    this.$this_launch.getCenter$app_release().markDelivered(this.$run);
                                    if (r3 instanceof ConditionOutcome.Error) {
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.L$3 = null;
                                        this.L$4 = null;
                                        this.label = 7;
                                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass8(this.$this_launch, this.$run, null), this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    }
                                    TaskRunEndOpsKt.onRunEnded(this.$this_launch, this.$run, this.$store);
                                    return Unit.INSTANCE;
                                case 7:
                                    ResultKt.throwOnFailure(obj);
                                    TaskRunEndOpsKt.onRunEnded(this.$this_launch, this.$run, this.$store);
                                    return Unit.INSTANCE;
                                case 8:
                                    coroutineScope3 = (CoroutineScope) this.L$10;
                                    ConversationStore conversationStore14 = (ConversationStore) this.L$9;
                                    conversationMeter = (ConversationMeter) this.L$8;
                                    taskService3 = (TaskService) this.L$7;
                                    taskRun2 = (TaskRun) this.L$6;
                                    TaskService taskService21 = (TaskService) this.L$5;
                                    applicationContext = (Context) this.L$4;
                                    Ref.BooleanRef booleanRef2 = (Ref.BooleanRef) this.L$3;
                                    str2 = (String) this.L$2;
                                    judgedOutcome2 = (JudgedOutcome) this.L$1;
                                    TaskState taskState3 = (TaskState) this.L$0;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        taskService4 = taskService21;
                                        taskState = taskState3;
                                        r15 = obj;
                                        conversationStore = conversationStore14;
                                        booleanRef = booleanRef2;
                                        taskService4.getCenter$app_release().markResult(taskRun2, (String) TaskService.Companion.describe$app_release$default(TaskService.INSTANCE, taskState, null, 2, null).getSecond(), str2, Boxing.boxBoolean(taskState instanceof TaskState.Succeeded));
                                        RunLearning.Companion companion113 = RunLearning.INSTANCE;
                                        CoroutineScope coroutineScopePlus6 = CoroutineScopeKt.plus(MemoryRuntime.INSTANCE.of(taskService3).getScope(), conversationMeter);
                                        TaskLaunchOpsKt$launch$1$10$1 taskLaunchOpsKt$launch$1$10$11 = new TaskLaunchOpsKt$launch$1$10$1(booleanRef, taskService4, taskRun2, (Delivery.Result) r15, taskState, coroutineScope3, applicationContext, null);
                                        TaskLaunchOpsKt$launch$1$10$2 taskLaunchOpsKt$launch$1$10$12 = new TaskLaunchOpsKt$launch$1$10$2(taskRun2, judgedOutcome2, coroutineScope3, booleanRef, taskState, conversationStore, applicationContext, null);
                                        this.L$0 = taskState;
                                        this.L$1 = booleanRef;
                                        this.L$2 = null;
                                        this.L$3 = null;
                                        this.L$4 = null;
                                        this.L$5 = null;
                                        this.L$6 = null;
                                        this.L$7 = null;
                                        this.L$8 = null;
                                        this.L$9 = null;
                                        this.L$10 = null;
                                        this.label = 9;
                                        objLaunchAfter = companion113.launchAfter(coroutineScopePlus6, taskLaunchOpsKt$launch$1$10$11, taskLaunchOpsKt$launch$1$10$12, this);
                                        if (objLaunchAfter == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        taskState2 = taskState;
                                        r5 = objLaunchAfter;
                                        objM9749constructorimpl3 = Result.m9749constructorimpl((Job) r5);
                                        thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl3);
                                        if (thM9752exceptionOrNullimpl2 != null) {
                                            Log.w("MikaTask", "result notification failed", thM9752exceptionOrNullimpl2);
                                        }
                                        if (booleanRef.element) {
                                            this.$this_launch.getCenter$app_release().markDelivered(this.$run);
                                        }
                                        if (LockTriggerPolicy.INSTANCE.shouldCheck(taskState2)) {
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.L$3 = null;
                                            this.L$4 = null;
                                            this.L$5 = null;
                                            this.L$6 = null;
                                            this.L$7 = null;
                                            this.L$8 = null;
                                            this.L$9 = null;
                                            this.L$10 = null;
                                            this.label = 10;
                                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass12(this.$this_launch, this.$run, null), this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                        TaskRunEndOpsKt.onRunEnded(this.$this_launch, this.$run, this.$store);
                                        return Unit.INSTANCE;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        booleanRef = booleanRef2;
                                        taskState2 = taskState3;
                                        Result.Companion companion21 = Result.INSTANCE;
                                        objM9749constructorimpl3 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                                    }
                                    break;
                                case 9:
                                    booleanRef = (Ref.BooleanRef) this.L$1;
                                    taskState2 = (TaskState) this.L$0;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        r5 = obj;
                                        objM9749constructorimpl3 = Result.m9749constructorimpl((Job) r5);
                                        break;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        Result.Companion companion22 = Result.INSTANCE;
                                        objM9749constructorimpl3 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                                    }
                                    thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl3);
                                    if (thM9752exceptionOrNullimpl2 != null) {
                                        Log.w("MikaTask", "result notification failed", thM9752exceptionOrNullimpl2);
                                    }
                                    if (booleanRef.element) {
                                        this.$this_launch.getCenter$app_release().markDelivered(this.$run);
                                    }
                                    if (LockTriggerPolicy.INSTANCE.shouldCheck(taskState2)) {
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.L$3 = null;
                                        this.L$4 = null;
                                        this.L$5 = null;
                                        this.L$6 = null;
                                        this.L$7 = null;
                                        this.L$8 = null;
                                        this.L$9 = null;
                                        this.L$10 = null;
                                        this.label = 10;
                                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass12(this.$this_launch, this.$run, null), this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    }
                                    TaskRunEndOpsKt.onRunEnded(this.$this_launch, this.$run, this.$store);
                                    return Unit.INSTANCE;
                                case 10:
                                    ResultKt.throwOnFailure(obj);
                                    TaskRunEndOpsKt.onRunEnded(this.$this_launch, this.$run, this.$store);
                                    return Unit.INSTANCE;
                                default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } catch (Throwable th7) {
                            th = th7;
                        }
                    } catch (TimeoutCancellationException unused2) {
                    }
                } catch (Throwable th8) {
                    Result.Companion companion23 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th8));
                    r7 = r11;
                }
            } catch (RemoteException unused3) {
                this.$run.setShellDied$app_release(true);
                failed = new TaskState.Failed(TaskService.INSTANCE.getSHELL_DIED(), FailKind.Environment, null, 4, null);
            } catch (AppAccessDenied e) {
                String code = e.getCode();
                int iHashCode = code.hashCode();
                if (iHashCode != -1274916402) {
                    if (iHashCode != -816831277) {
                        if (iHashCode == 852753649 && code.equals("app_access_protected")) {
                            strTr = UiTextKt.tr(R.string.task_app_protected, new Object[0]);
                        } else {
                            strTr = UiTextKt.tr(R.string.task_app_unverified, new Object[0]);
                        }
                    } else if (code.equals("app_access_unavailable")) {
                        strTr = UiTextKt.tr(R.string.task_app_access_unavailable, new Object[0]);
                    } else {
                        strTr = UiTextKt.tr(R.string.task_app_unverified, new Object[0]);
                    }
                } else if (code.equals("app_blocked")) {
                    int i = R.string.task_app_blocked;
                    String packageName = e.getPackageName();
                    if (packageName == null) {
                        packageName = UiTextKt.tr(R.string.task_app_this_app, new Object[0]);
                    }
                    strTr = UiTextKt.tr(i, packageName);
                } else {
                    strTr = UiTextKt.tr(R.string.task_app_unverified, new Object[0]);
                }
                failed = new TaskState.Failed(strTr, FailKind.Environment, null, 4, null);
            } catch (UnattendedLockException e2) {
                String message = e2.getMessage();
                if (message == null) {
                    message = "";
                }
                failed = new TaskState.Failed(message, FailKind.Environment, null, 4, null);
            } catch (CancellationException unused4) {
                failed = TaskState.Cancelled.INSTANCE;
            } catch (Exception e3) {
                int i2 = R.string.task_error;
                String message2 = e3.getMessage();
                if (message2 == null) {
                    message2 = Reflection.getOrCreateKotlinClass(e3.getClass()).getSimpleName();
                }
                failed = new TaskState.Failed(UiTextKt.tr(i2, message2), FailKind.Environment, null, 4, null);
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskLaunchOpsKt$launch$1$8, reason: invalid class name */
        /* JADX INFO: compiled from: TaskLaunchOps.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.task.TaskLaunchOpsKt$launch$1$8", f = "TaskLaunchOps.kt", i = {}, l = {293}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ TaskRun $run;
            final /* synthetic */ TaskService $this_launch;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass8(TaskService taskService, TaskRun taskRun, Continuation<? super AnonymousClass8> continuation) {
                super(2, continuation);
                this.$this_launch = taskService;
                this.$run = taskRun;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass8(this.$this_launch, this.$run, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    PocketGuardManager pocketGuard$app_release = this.$this_launch.getPocketGuard$app_release();
                    final TaskService taskService = this.$this_launch;
                    final TaskRun taskRun = this.$run;
                    this.label = 1;
                    if (pocketGuard$app_release.lockAfterStopIfCovered(new Function0() { // from class: com.wangzan101.mika.task.TaskLaunchOpsKt$launch$1$8$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(TaskLaunchOpsKt.AnonymousClass1.AnonymousClass8.invokeSuspend$lambda$1(taskService, taskRun));
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Code duplicated, block: B:15:0x0039 A[RETURN, SYNTHETIC] */
            public static final boolean invokeSuspend$lambda$1(TaskService taskService, TaskRun taskRun) {
                List<TaskRun> listRunning = taskService.getCenter$app_release().running();
                if ((listRunning instanceof Collection) && listRunning.isEmpty()) {
                    if (taskService.getCenter$app_release().queued().isEmpty()) {
                        return true;
                    }
                } else {
                    Iterator<T> it = listRunning.iterator();
                    while (it.hasNext()) {
                        if (((TaskRun) it.next()) != taskRun) {
                        }
                    }
                    if (taskService.getCenter$app_release().queued().isEmpty()) {
                        return true;
                    }
                }
                return false;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskLaunchOpsKt$launch$1$12, reason: invalid class name */
        /* JADX INFO: compiled from: TaskLaunchOps.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.task.TaskLaunchOpsKt$launch$1$12", f = "TaskLaunchOps.kt", i = {}, l = {338}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass12 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ TaskRun $run;
            final /* synthetic */ TaskService $this_launch;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass12(TaskService taskService, TaskRun taskRun, Continuation<? super AnonymousClass12> continuation) {
                super(2, continuation);
                this.$this_launch = taskService;
                this.$run = taskRun;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass12(this.$this_launch, this.$run, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass12) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    PocketGuardManager pocketGuard$app_release = this.$this_launch.getPocketGuard$app_release();
                    final TaskService taskService = this.$this_launch;
                    final TaskRun taskRun = this.$run;
                    this.label = 1;
                    if (pocketGuard$app_release.lockAfterStopIfCovered(new Function0() { // from class: com.wangzan101.mika.task.TaskLaunchOpsKt$launch$1$12$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(TaskLaunchOpsKt.AnonymousClass1.AnonymousClass12.invokeSuspend$lambda$1(taskService, taskRun));
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Code duplicated, block: B:15:0x0039 A[RETURN, SYNTHETIC] */
            public static final boolean invokeSuspend$lambda$1(TaskService taskService, TaskRun taskRun) {
                List<TaskRun> listRunning = taskService.getCenter$app_release().running();
                if ((listRunning instanceof Collection) && listRunning.isEmpty()) {
                    if (taskService.getCenter$app_release().queued().isEmpty()) {
                        return true;
                    }
                } else {
                    Iterator<T> it = listRunning.iterator();
                    while (it.hasNext()) {
                        if (((TaskRun) it.next()) != taskRun) {
                        }
                    }
                    if (taskService.getCenter$app_release().queued().isEmpty()) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit launch$lambda$7(Job job, TaskRun taskRun, Throwable th) {
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        WakeLockPort wakeHandoff = taskRun.getWakeHandoff();
        if (wakeHandoff != null) {
            wakeHandoff.release();
        }
        taskRun.setWakeHandoff$app_release(null);
        return Unit.INSTANCE;
    }
}
