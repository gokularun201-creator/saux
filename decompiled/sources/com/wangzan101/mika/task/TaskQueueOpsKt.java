package com.wangzan101.mika.task;

import android.app.ActivityManager;
import android.app.Application;
import android.os.Build;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.core.agent.Conversation;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.run.Channel;
import com.wangzan101.mika.core.run.ChannelPeer;
import com.wangzan101.mika.core.run.Delivery;
import com.wangzan101.mika.core.run.Outbox;
import com.wangzan101.mika.core.run.SendOutcome;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.wechat.WechatChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: TaskQueueOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001aZ\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b26\u0010\f\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00040\rH\u0000\u001a\f\u0010\u0010\u001a\u00020\u0011*\u00020\u0002H\u0000\u001a\f\u0010\u0012\u001a\u00020\u0013*\u00020\u0002H\u0000\u001a$\u0010\u0014\u001a\u00020\u0015*\u00020\u00022\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH\u0000\u001a,\u0010\u0019\u001a\u00020\u0015*\u00020\u00022\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u001bH\u0000\u001a\u0016\u0010\u001c\u001a\u00020\u0015*\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\tH\u0000\u001a\u0014\u0010\u001e\u001a\u00020\u0015*\u00020\u00022\u0006\u0010\u001f\u001a\u00020 H\u0000\u001a\u001e\u0010!\u001a\u00020\"*\u00020\u00022\u0006\u0010#\u001a\u00020$2\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0000\u001a \u0010%\u001a\u00020\u0015*\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010$2\b\u0010\u0018\u001a\u0004\u0018\u00010\tH\u0000\u001a\u0014\u0010&\u001a\u00020\u0015*\u00020\u00022\u0006\u0010'\u001a\u00020(H\u0000\u001a\u0014\u0010)\u001a\u00020\u0015*\u00020\u00022\u0006\u0010'\u001a\u00020(H\u0000¨\u0006*"}, d2 = {"localDeliveryChannel", "Lcom/wangzan101/mika/task/LocalChannel;", "Lcom/wangzan101/mika/task/TaskService;", "scheduled", "", "ownResultNotice", "delivery", "Lcom/wangzan101/mika/core/run/Delivery$Result;", "runKey", "", "end", "Lcom/wangzan101/mika/core/agent/TaskState;", "deskReportsEnding", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "limit", "Lcom/wangzan101/mika/task/ParallelLimit;", "freeSlot", "", "deferMessage", "", "threadId", "text", "messageId", "queueFollowUp", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/task/QueuedSource;", "drainReady", TerminalActivity.EXTRA_CONVERSATION, "startFollowUp", "item", "Lcom/wangzan101/mika/task/QueuedFollowUp;", "channelFor", "Lcom/wangzan101/mika/core/run/Channel;", "peer", "Lcom/wangzan101/mika/core/run/ChannelPeer;", "acknowledgeChannel", "acceptChannel", "run", "Lcom/wangzan101/mika/task/TaskRun;", "cancelQueued", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TaskQueueOpsKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskQueueOpsKt$localDeliveryChannel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskQueueOps.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/run/SendOutcome;", "<unused var>", "Lcom/wangzan101/mika/core/run/ChannelPeer;", "delivery", "Lcom/wangzan101/mika/core/run/Delivery;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskQueueOpsKt$localDeliveryChannel$1", f = "TaskQueueOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C17301 extends SuspendLambda implements Function3<ChannelPeer, Delivery, Continuation<? super SendOutcome>, Object> {
        final /* synthetic */ boolean $scheduled;
        final /* synthetic */ TaskService $this_localDeliveryChannel;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17301(TaskService taskService, boolean z, Continuation<? super C17301> continuation) {
            super(3, continuation);
            this.$this_localDeliveryChannel = taskService;
            this.$scheduled = z;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(ChannelPeer channelPeer, Delivery delivery, Continuation<? super SendOutcome> continuation) {
            C17301 c17301 = new C17301(this.$this_localDeliveryChannel, this.$scheduled, continuation);
            c17301.L$0 = delivery;
            return c17301.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x0090  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            TaskState.Idle value;
            StateFlow<TaskState> state;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Delivery delivery = (Delivery) this.L$0;
            if (delivery instanceof Delivery.Ask) {
                TaskRun taskRunByConversation = this.$this_localDeliveryChannel.getCenter$app_release().byConversation(((Delivery.Ask) delivery).getThreadId());
                if (taskRunByConversation != null) {
                    this.$this_localDeliveryChannel.refreshNotifications$app_release(taskRunByConversation);
                }
                return SendOutcome.Delivered;
            }
            TaskRun taskRunByConversation2 = this.$this_localDeliveryChannel.getCenter$app_release().byConversation(delivery.getThreadId());
            boolean z2 = delivery instanceof Delivery.Result;
            int iNextResultId$app_release = (!z2 || taskRunByConversation2 == null || taskRunByConversation2.getParallel()) ? TaskService.INSTANCE.nextResultId$app_release() : 2;
            if (z2) {
                Delivery.Result result = (Delivery.Result) delivery;
                String key = taskRunByConversation2 != null ? taskRunByConversation2.getKey() : null;
                if (taskRunByConversation2 == null || (state = taskRunByConversation2.getState()) == null || (value = state.getValue()) == null) {
                    value = TaskState.Idle.INSTANCE;
                }
                Application application = this.$this_localDeliveryChannel.getApplication();
                Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                if (TaskQueueOpsKt.ownResultNotice(result, key, value, ((MikaApp) application).getDeskReportsEnding())) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = true;
            }
            return TaskService.INSTANCE.notifyDelivery$app_release(this.$this_localDeliveryChannel, delivery, iNextResultId$app_release, this.$scheduled, z);
        }
    }

    public static final LocalChannel localDeliveryChannel(TaskService taskService, boolean z) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        return new LocalChannel(new C17301(taskService, z, null));
    }

    public static final boolean ownResultNotice(Delivery.Result delivery, String str, TaskState end, Function2<? super String, ? super TaskState, Boolean> deskReportsEnding) {
        Intrinsics.checkNotNullParameter(delivery, "delivery");
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(deskReportsEnding, "deskReportsEnding");
        return delivery.getRestored() || str == null || !deskReportsEnding.invoke(str, end).booleanValue();
    }

    public static final ParallelLimit limit(TaskService taskService) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        if (!taskService.getParallel()) {
            return new ParallelLimit(1, null);
        }
        ParallelLimit parallelLimitDetect = ParallelCapability.INSTANCE.detect(Build.VERSION.SDK_INT, ((ActivityManager) taskService.getSystemService(ActivityManager.class)).isLowRamDevice(), FeatureFlags.INSTANCE.get(taskService).parallelMax(), taskService.getTaskState$app_release().getSecondDisplayFailed());
        taskService.getTaskState$app_release().get_parallelLimit().setValue(parallelLimitDetect);
        return parallelLimitDetect;
    }

    public static final int freeSlot(TaskService taskService) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        List<TaskRun> listRuns = taskService.getCenter$app_release().runs();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRuns, 10));
        Iterator<T> it = listRuns.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((TaskRun) it.next()).getSlot()));
        }
        Set set = CollectionsKt.toSet(arrayList);
        for (Number number : SequencesKt.generateSequence(0, (Function1<? super int, ? extends int>) new Function1() { // from class: com.wangzan101.mika.task.TaskQueueOpsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskQueueOpsKt.freeSlot$lambda$2(((Integer) obj).intValue());
            }
        })) {
            if (!set.contains(Integer.valueOf(number.intValue()))) {
                return number.intValue();
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer freeSlot$lambda$2(int i) {
        return Integer.valueOf(i + 1);
    }

    public static final void deferMessage(TaskService taskService, String threadId, String text, String messageId) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        QueuedFollowUp queuedFollowUp = new QueuedFollowUp(messageId, threadId, text, System.currentTimeMillis(), QueuedSource.Fallback, false, null, null, null, 480, null);
        if (taskService.getCenter$app_release().deferOrStart(threadId, text, messageId, QueuedSource.Fallback)) {
            startFollowUp(taskService, queuedFollowUp);
        } else {
            TaskLaunchOpsKt.keepForeground(taskService);
        }
    }

    public static final void queueFollowUp(TaskService taskService, String threadId, String text, String messageId, QueuedSource source) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(source, "source");
        QueuedFollowUp queuedFollowUp = new QueuedFollowUp(messageId, threadId, text, System.currentTimeMillis(), source, false, null, null, null, 480, null);
        if (taskService.getCenter$app_release().deferOrStart(threadId, text, messageId, source)) {
            startFollowUp(taskService, queuedFollowUp);
        } else {
            TaskLaunchOpsKt.keepForeground(taskService);
        }
    }

    public static final void drainReady(TaskService taskService, String str) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        if (TaskLaunchOpsKt.teachingBlocks(taskService)) {
            return;
        }
        Iterator<T> it = taskService.getCenter$app_release().takeReady(str).iterator();
        while (it.hasNext()) {
            startFollowUp(taskService, (QueuedFollowUp) it.next());
        }
    }

    public static final void startFollowUp(TaskService taskService, QueuedFollowUp item) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(item, "item");
        if (taskService.getCenter$app_release().persistFollowUp(item)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                TaskLaunchOpsKt.startNew$default(taskService, item.getText(), item.getConversationId(), item.getProvenance(), null, null, null, null, item, null, item.getChannelPeer(), item.getChannelMessageId(), null, null, 6520, null);
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
                taskService.getCenter$app_release().getFollowUps().add(item);
            }
        }
    }

    public static final Channel channelFor(TaskService taskService, ChannelPeer peer, boolean z) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(peer, "peer");
        if (Intrinsics.areEqual(peer.getChannelId(), "local")) {
            return z ? taskService.getScheduledLocalChannel$app_release() : taskService.getLocalChannel$app_release();
        }
        Application application = taskService.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        WechatChannel wechatChannelChannelFor = ((MikaApp) application).getWechat().channelFor(peer.getChannelId());
        if (wechatChannelChannelFor != null) {
            return wechatChannelChannelFor;
        }
        throw new IllegalStateException(("unknown channel " + peer.getChannelId()).toString());
    }

    public static /* synthetic */ Channel channelFor$default(TaskService taskService, ChannelPeer channelPeer, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return channelFor(taskService, channelPeer, z);
    }

    public static final void acknowledgeChannel(TaskService taskService, ChannelPeer channelPeer, String str) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        if (channelPeer == null || str == null) {
            return;
        }
        channelFor$default(taskService, channelPeer, false, 2, null).acknowledge(str);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskQueueOpsKt$acceptChannel$1, reason: invalid class name */
    /* JADX INFO: compiled from: TaskQueueOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskQueueOpsKt$acceptChannel$1", f = "TaskQueueOps.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ChannelPeer $peer;
        final /* synthetic */ TaskRun $run;
        final /* synthetic */ TaskService $this_acceptChannel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(TaskService taskService, ChannelPeer channelPeer, TaskRun taskRun, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_acceptChannel = taskService;
            this.$peer = channelPeer;
            this.$run = taskRun;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_acceptChannel, this.$peer, this.$run, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Outbox outbox$app_release = this.$this_acceptChannel.getOutbox$app_release();
                Channel channelChannelFor$default = TaskQueueOpsKt.channelFor$default(this.$this_acceptChannel, this.$peer, false, 2, null);
                ChannelPeer channelPeer = this.$peer;
                String key = this.$run.getKey();
                this.label = 1;
                if (outbox$app_release.deliver(channelChannelFor$default, channelPeer, new Delivery.Notice("accepted:" + key, this.$peer.getThreadId(), UiTextKt.tr(R.string.channel_task_accepted, new Object[0])), this) == coroutine_suspended) {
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
    }

    public static final void acceptChannel(TaskService taskService, TaskRun run) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(run, "run");
        ChannelPeer channelPeer = run.getChannelPeer();
        if (channelPeer == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(taskService.getScope(), null, CoroutineStart.UNDISPATCHED, new AnonymousClass1(taskService, channelPeer, run, null), 1, null);
    }

    public static final void cancelQueued(TaskService taskService, TaskRun run) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(run, "run");
        run.handoffUnconsumed(true);
        String mcpExternalId = run.getMcpExternalId();
        if (mcpExternalId != null) {
            Application application = taskService.getApplication();
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
            ((MikaApp) application).getRemoteTasks().ended(mcpExternalId, TaskState.Cancelled.INSTANCE, run.getSteers().getValue(), run.getRunId().getValue(), run.getSharedFiles().getValue());
        }
        String workflowAttemptId = run.getWorkflowAttemptId();
        if (workflowAttemptId != null) {
            Application application2 = taskService.getApplication();
            Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
            ((MikaApp) application2).workflowInterrupted$app_release(workflowAttemptId);
        }
        String triggerWindowKey = run.getTriggerWindowKey();
        if (triggerWindowKey != null) {
            TriggerRuntime.INSTANCE.actionFailed(taskService, triggerWindowKey, Conversation.CANCELLED_OUTCOME);
        }
        run.end(TaskState.Cancelled.INSTANCE);
        TaskRunEndOpsKt.recordTurn(taskService, ConversationStore.INSTANCE.shared(taskService), run, TaskState.Cancelled.INSTANCE, null, (2000 & 16) != 0 ? CollectionsKt.emptyList() : null, (2000 & 32) != 0 ? CollectionsKt.emptyList() : run.getAudios().getValue(), (2000 & 64) != 0 ? CollectionsKt.emptyList() : null, (2000 & 128) != 0 ? CollectionsKt.emptyList() : null, (2000 & 256) != 0 ? CollectionsKt.emptyList() : null, (2000 & 512) != 0 ? CollectionsKt.emptyList() : null, (2000 & 1024) != 0 ? CollectionsKt.emptyList() : null);
        run.setMcpExternalId$app_release(null);
        taskService.publishRuns$app_release();
        int i = 0;
        for (Object obj : taskService.getCenter$app_release().queued()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((TaskRun) obj).queue(i2);
            i = i2;
        }
        drainReady(taskService, run.getConversationId());
    }
}
