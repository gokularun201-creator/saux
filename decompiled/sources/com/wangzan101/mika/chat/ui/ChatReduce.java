package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.core.agent.AttachmentLines;
import com.wangzan101.mika.core.agent.Conversation;
import com.wangzan101.mika.core.agent.DeskTurn;
import com.wangzan101.mika.core.agent.GoalChecklist;
import com.wangzan101.mika.core.agent.RunProgress;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.chat.GeneratedAudio;
import com.wangzan101.mika.core.chat.GeneratedPhoto;
import com.wangzan101.mika.core.learn.memory.MemoryNote;
import com.wangzan101.mika.core.learn.skills.SkillNote;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.tool.ToolsKt;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.ui.StatusCopy;
import com.wangzan101.mika.task.ConfirmationCopy;
import com.wangzan101.mika.task.ConfirmationNotifier;
import com.wangzan101.mika.task.SteerNote;
import com.wangzan101.mika.task.SteerState;
import com.wangzan101.mika.task.TaskGate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatReduce.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u0005*\u00020\u0006H\u0000¢\u0006\u0002\b\u0007J\u0011\u0010\u0004\u001a\u00020\u0005*\u00020\bH\u0000¢\u0006\u0002\b\u0007J\u0011\u0010\t\u001a\u00020\u0005*\u00020\bH\u0000¢\u0006\u0002\b\nJI\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00062\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H\u0000¢\u0006\u0002\b\u0013JU\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00172\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H\u0000¢\u0006\u0002\b\u001bJ+\u0010\u001c\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u00062\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H\u0000¢\u0006\u0002\b\u001dJ1\u0010\u001e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00062\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H\u0000¢\u0006\u0002\b\u001fJ\u0015\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u001aH\u0000¢\u0006\u0002\b\"JC\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00172\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H\u0000¢\u0006\u0002\b%J+\u0010&\u001a\u0004\u0018\u00010\u00112\u0006\u0010'\u001a\u00020\u00112\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H\u0000¢\u0006\u0002\b(J\u0015\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020+H\u0000¢\u0006\u0002\b,J/\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u00112\u0018\u0010/\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u000201000\u0017H\u0000¢\u0006\u0002\b2J\u000e\u00103\u001a\u00020\u00112\u0006\u00104\u001a\u000201¨\u00065"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatReduce;", "", "<init>", "()V", "active", "", "Lcom/wangzan101/mika/core/agent/TaskState;", "active$app_release", "Lcom/wangzan101/mika/chat/ui/ExchangeStatus;", "needsUser", "needsUser$app_release", "reduce", "Lcom/wangzan101/mika/chat/ui/Exchange;", "ex", "s", "appLabel", "Lkotlin/Function1;", "", "toolLabel", "reduce$app_release", "actionsOf", "", "", "", "Lcom/wangzan101/mika/chat/ui/StepAction;", "activities", "Lcom/wangzan101/mika/core/run/record/RunEvent$Activity;", "actionsOf$app_release", "needStatus", "needStatus$app_release", "state", "state$app_release", "failedLabel", "a", "failedLabel$app_release", "rows", "Lcom/wangzan101/mika/chat/ui/StepRow;", "rows$app_release", "where", "target", "where$app_release", "fromTurn", "t", "Lcom/wangzan101/mika/core/agent/Turn;", "fromTurn$app_release", "withAttachments", "text", "files", "Lkotlin/Pair;", "", "withAttachments$app_release", "sizeLabel", "bytes", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatReduce {
    public static final int $stable = 0;
    public static final ChatReduce INSTANCE = new ChatReduce();

    /* JADX INFO: Access modifiers changed from: private */
    public static final String reduce$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String reduce$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    private ChatReduce() {
    }

    public final boolean active$app_release(TaskState taskState) {
        Intrinsics.checkNotNullParameter(taskState, "<this>");
        return (Intrinsics.areEqual(taskState, TaskState.Idle.INSTANCE) || (taskState instanceof TaskState.Succeeded) || (taskState instanceof TaskState.Failed) || Intrinsics.areEqual(taskState, TaskState.Cancelled.INSTANCE)) ? false : true;
    }

    public final boolean active$app_release(ExchangeStatus exchangeStatus) {
        Intrinsics.checkNotNullParameter(exchangeStatus, "<this>");
        return ((exchangeStatus instanceof ExchangeStatus.Done) || (exchangeStatus instanceof ExchangeStatus.Failed) || (exchangeStatus instanceof ExchangeStatus.Cancelled)) ? false : true;
    }

    public final boolean needsUser$app_release(ExchangeStatus exchangeStatus) {
        Intrinsics.checkNotNullParameter(exchangeStatus, "<this>");
        return (exchangeStatus instanceof ExchangeStatus.NeedsTakeover) || (exchangeStatus instanceof ExchangeStatus.NeedsInput) || (exchangeStatus instanceof ExchangeStatus.Paused) || (exchangeStatus instanceof ExchangeStatus.NeedsConfirmation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Exchange reduce$app_release$default(ChatReduce chatReduce, Exchange exchange, TaskState taskState, Function1 function1, Function1 function2, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatReduce$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ChatReduce.reduce$lambda$0((String) obj2);
                }
            };
        }
        if ((i & 8) != 0) {
            function2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatReduce$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ChatReduce.reduce$lambda$1((String) obj2);
                }
            };
        }
        return chatReduce.reduce$app_release(exchange, taskState, function1, function2);
    }

    public final Exchange reduce$app_release(Exchange ex, TaskState s, Function1<? super String, String> appLabel, Function1<? super String, String> toolLabel) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(appLabel, "appLabel");
        Intrinsics.checkNotNullParameter(toolLabel, "toolLabel");
        Exchange exchangeState$app_release = state$app_release(ex, s, appLabel);
        ChatReduce chatReduce = INSTANCE;
        return exchangeState$app_release.copy((268402687 & 1) != 0 ? exchangeState$app_release.goal : null, (268402687 & 2) != 0 ? exchangeState$app_release.steps : chatReduce.rows$app_release(exchangeState$app_release, toolLabel, appLabel), (268402687 & 4) != 0 ? exchangeState$app_release.status : null, (268402687 & 8) != 0 ? exchangeState$app_release.live : false, (268402687 & 16) != 0 ? exchangeState$app_release.runId : null, (268402687 & 32) != 0 ? exchangeState$app_release.waitingForModel : false, (268402687 & 64) != 0 ? exchangeState$app_release.draft : null, (268402687 & 128) != 0 ? exchangeState$app_release.memoryNotes : null, (268402687 & 256) != 0 ? exchangeState$app_release.usedMemory : null, (268402687 & 512) != 0 ? exchangeState$app_release.skillNotes : null, (268402687 & 1024) != 0 ? exchangeState$app_release.files : null, (268402687 & 2048) != 0 ? exchangeState$app_release.audios : null, (268402687 & 4096) != 0 ? exchangeState$app_release.photos : null, (268402687 & 8192) != 0 ? exchangeState$app_release.startedAt : 0L, (268402687 & 16384) != 0 ? exchangeState$app_release.elapsedMs : null, (32768 & 268402687) != 0 ? exchangeState$app_release.activities : null, (268402687 & 65536) != 0 ? exchangeState$app_release.notes : null, (268402687 & 131072) != 0 ? exchangeState$app_release.line : null, (268402687 & 262144) != 0 ? exchangeState$app_release.steers : null, (268402687 & 524288) != 0 ? exchangeState$app_release.keptPage : null, (268402687 & 1048576) != 0 ? exchangeState$app_release.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchangeState$app_release.stepActions : chatReduce.actionsOf$app_release(exchangeState$app_release.getActivities(), appLabel, toolLabel), (268402687 & 4194304) != 0 ? exchangeState$app_release.goals : null, (268402687 & 8388608) != 0 ? exchangeState$app_release.deskReply : null, (268402687 & 16777216) != 0 ? exchangeState$app_release.deskTasks : null, (268402687 & 33554432) != 0 ? exchangeState$app_release.deskTool : null, (268402687 & 67108864) != 0 ? exchangeState$app_release.callId : null, (268402687 & 134217728) != 0 ? exchangeState$app_release.atMs : null);
    }

    public final Map<Integer, List<StepAction>> actionsOf$app_release(List<RunEvent.Activity> activities, Function1<? super String, String> appLabel, Function1<? super String, String> toolLabel) {
        String strInvoke;
        Intrinsics.checkNotNullParameter(activities, "activities");
        Intrinsics.checkNotNullParameter(appLabel, "appLabel");
        Intrinsics.checkNotNullParameter(toolLabel, "toolLabel");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : activities) {
            Integer numValueOf = Integer.valueOf(((RunEvent.Activity) obj).getStep());
            Object obj2 = linkedHashMap.get(numValueOf);
            if (obj2 == null) {
                obj2 = (List) new ArrayList();
                linkedHashMap.put(numValueOf, obj2);
            }
            ((List) obj2).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            List<RunEvent.Activity> list = (List) entry.getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (RunEvent.Activity activity : list) {
                String mcpConnector = activity.getMcpConnector();
                if (mcpConnector == null || (strInvoke = StatusCopy.INSTANCE.calledMcp(mcpConnector)) == null) {
                    strInvoke = toolLabel.invoke(activity.getLabel());
                }
                String target = activity.getTarget();
                arrayList.add(new StepAction(strInvoke, target != null ? INSTANCE.where$app_release(target, appLabel) : null, activity.getEffect(), activity.getFailed()));
            }
            linkedHashMap2.put(key, arrayList);
        }
        return linkedHashMap2;
    }

    public final ExchangeStatus needStatus$app_release(TaskState s, Function1<? super String, String> appLabel) {
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(appLabel, "appLabel");
        if (s instanceof TaskState.WaitingTakeover) {
            TaskState.WaitingTakeover waitingTakeover = (TaskState.WaitingTakeover) s;
            return new ExchangeStatus.NeedsTakeover(waitingTakeover.getReason(), waitingTakeover.getMessage(), waitingTakeover.getItem(), waitingTakeover.getAmount(), waitingTakeover.getAddress());
        }
        if (s instanceof TaskState.WaitingConfirmation) {
            TaskState.WaitingConfirmation waitingConfirmation = (TaskState.WaitingConfirmation) s;
            return new ExchangeStatus.NeedsConfirmation(ConfirmationCopy.INSTANCE.title(waitingConfirmation.getRequest()), ConfirmationCopy.INSTANCE.detail(waitingConfirmation.getRequest(), appLabel.invoke(waitingConfirmation.getRequest().getApp())), ConfirmationNotifier.INSTANCE.requestKey(waitingConfirmation));
        }
        ExchangeStatus.Paused paused = null;
        if (!(s instanceof TaskState.Held)) {
            return null;
        }
        TaskState.Held held = (TaskState.Held) s;
        if (!Intrinsics.areEqual(held.getReason(), TaskGate.INSTANCE.getLOCKED()) && !held.getReason().getQueued()) {
            paused = new ExchangeStatus.Paused(held.getReason().getWhy(), held.getReason().getResumable());
        }
        return paused;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0092  */
    public final Exchange state$app_release(Exchange ex, TaskState s, Function1<? super String, String> appLabel) {
        ExchangeStatus queued;
        String strProgress;
        String str;
        Intrinsics.checkNotNullParameter(ex, "ex");
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(appLabel, "appLabel");
        if (Intrinsics.areEqual(s, TaskState.Idle.INSTANCE)) {
            return ex;
        }
        boolean z = false;
        String str2 = null;
        if (s instanceof TaskState.Running) {
            TaskState.Running running = (TaskState.Running) s;
            RunProgress progress = running.getProgress();
            RunProgress.Task task = progress instanceof RunProgress.Task ? (RunProgress.Task) progress : null;
            GoalChecklist goals = task != null ? task.getGoals() : null;
            String mcpConnector = running.getMcpConnector();
            if (mcpConnector == null || (strProgress = StatusCopy.INSTANCE.callingMcp(mcpConnector)) == null) {
                RunProgress progress2 = running.getProgress();
                if (progress2 == null) {
                    strProgress = null;
                } else {
                    if (goals != null) {
                        progress2 = null;
                    }
                    if (progress2 != null) {
                        strProgress = StatusCopy.INSTANCE.progress(progress2);
                    } else {
                        strProgress = null;
                    }
                }
            }
            String narration = running.getNarration();
            if (narration == null) {
                narration = running.getReason();
            }
            if (narration != null && !StringsKt.isBlank(narration)) {
                str2 = narration;
            }
            if (strProgress == null && running.getTool() == null && str2 == null) {
                z = true;
            }
            boolean z2 = z;
            ExchangeStatus.Working working = ExchangeStatus.Working.INSTANCE;
            String preview = running.getPreview();
            if (goals == null) {
                goals = ex.getGoals();
            }
            GoalChecklist goalChecklist = goals;
            if (z2) {
                str = "";
            } else if (strProgress != null) {
                str = strProgress;
            } else if (str2 == null) {
                str = "";
            } else {
                str = str2;
            }
            return ex.copy((268402687 & 1) != 0 ? ex.goal : null, (268402687 & 2) != 0 ? ex.steps : null, (268402687 & 4) != 0 ? ex.status : working, (268402687 & 8) != 0 ? ex.live : false, (268402687 & 16) != 0 ? ex.runId : null, (268402687 & 32) != 0 ? ex.waitingForModel : z2, (268402687 & 64) != 0 ? ex.draft : preview, (268402687 & 128) != 0 ? ex.memoryNotes : null, (268402687 & 256) != 0 ? ex.usedMemory : null, (268402687 & 512) != 0 ? ex.skillNotes : null, (268402687 & 1024) != 0 ? ex.files : null, (268402687 & 2048) != 0 ? ex.audios : null, (268402687 & 4096) != 0 ? ex.photos : null, (268402687 & 8192) != 0 ? ex.startedAt : 0L, (268402687 & 16384) != 0 ? ex.elapsedMs : null, (32768 & 268402687) != 0 ? ex.activities : null, (268402687 & 65536) != 0 ? ex.notes : (running.getStep() <= 0 || str2 == null) ? ex.getNotes() : MapsKt.plus(ex.getNotes(), TuplesKt.to(Integer.valueOf(running.getStep()), str2)), (268402687 & 131072) != 0 ? ex.line : str, (268402687 & 262144) != 0 ? ex.steers : null, (268402687 & 524288) != 0 ? ex.keptPage : null, (268402687 & 1048576) != 0 ? ex.keptPageClosed : null, (268402687 & 2097152) != 0 ? ex.stepActions : null, (268402687 & 4194304) != 0 ? ex.goals : goalChecklist, (268402687 & 8388608) != 0 ? ex.deskReply : null, (268402687 & 16777216) != 0 ? ex.deskTasks : null, (268402687 & 33554432) != 0 ? ex.deskTool : null, (268402687 & 67108864) != 0 ? ex.callId : null, (268402687 & 134217728) != 0 ? ex.atMs : null);
        }
        if (s instanceof TaskState.Held) {
            TaskState.Held held = (TaskState.Held) s;
            if (Intrinsics.areEqual(held.getReason(), TaskGate.INSTANCE.getLOCKED())) {
                queued = ExchangeStatus.WaitingUnlock.INSTANCE;
            } else {
                queued = held.getReason().getQueued() ? new ExchangeStatus.Queued(held.getReason().getWhy()) : new ExchangeStatus.Paused(held.getReason().getWhy(), held.getReason().getResumable());
            }
            return ex.copy((268402687 & 1) != 0 ? ex.goal : null, (268402687 & 2) != 0 ? ex.steps : null, (268402687 & 4) != 0 ? ex.status : queued, (268402687 & 8) != 0 ? ex.live : false, (268402687 & 16) != 0 ? ex.runId : null, (268402687 & 32) != 0 ? ex.waitingForModel : false, (268402687 & 64) != 0 ? ex.draft : null, (268402687 & 128) != 0 ? ex.memoryNotes : null, (268402687 & 256) != 0 ? ex.usedMemory : null, (268402687 & 512) != 0 ? ex.skillNotes : null, (268402687 & 1024) != 0 ? ex.files : null, (268402687 & 2048) != 0 ? ex.audios : null, (268402687 & 4096) != 0 ? ex.photos : null, (268402687 & 8192) != 0 ? ex.startedAt : 0L, (268402687 & 16384) != 0 ? ex.elapsedMs : null, (32768 & 268402687) != 0 ? ex.activities : null, (268402687 & 65536) != 0 ? ex.notes : null, (268402687 & 131072) != 0 ? ex.line : null, (268402687 & 262144) != 0 ? ex.steers : null, (268402687 & 524288) != 0 ? ex.keptPage : null, (268402687 & 1048576) != 0 ? ex.keptPageClosed : null, (268402687 & 2097152) != 0 ? ex.stepActions : null, (268402687 & 4194304) != 0 ? ex.goals : null, (268402687 & 8388608) != 0 ? ex.deskReply : null, (268402687 & 16777216) != 0 ? ex.deskTasks : null, (268402687 & 33554432) != 0 ? ex.deskTool : null, (268402687 & 67108864) != 0 ? ex.callId : null, (268402687 & 134217728) != 0 ? ex.atMs : null);
        }
        if (s instanceof TaskState.WaitingTakeover) {
            TaskState.WaitingTakeover waitingTakeover = (TaskState.WaitingTakeover) s;
            return ex.copy((268402687 & 1) != 0 ? ex.goal : null, (268402687 & 2) != 0 ? ex.steps : null, (268402687 & 4) != 0 ? ex.status : new ExchangeStatus.NeedsTakeover(waitingTakeover.getReason(), waitingTakeover.getMessage(), waitingTakeover.getItem(), waitingTakeover.getAmount(), waitingTakeover.getAddress()), (268402687 & 8) != 0 ? ex.live : false, (268402687 & 16) != 0 ? ex.runId : null, (268402687 & 32) != 0 ? ex.waitingForModel : false, (268402687 & 64) != 0 ? ex.draft : null, (268402687 & 128) != 0 ? ex.memoryNotes : null, (268402687 & 256) != 0 ? ex.usedMemory : null, (268402687 & 512) != 0 ? ex.skillNotes : null, (268402687 & 1024) != 0 ? ex.files : null, (268402687 & 2048) != 0 ? ex.audios : null, (268402687 & 4096) != 0 ? ex.photos : null, (268402687 & 8192) != 0 ? ex.startedAt : 0L, (268402687 & 16384) != 0 ? ex.elapsedMs : null, (32768 & 268402687) != 0 ? ex.activities : null, (268402687 & 65536) != 0 ? ex.notes : null, (268402687 & 131072) != 0 ? ex.line : null, (268402687 & 262144) != 0 ? ex.steers : null, (268402687 & 524288) != 0 ? ex.keptPage : null, (268402687 & 1048576) != 0 ? ex.keptPageClosed : null, (268402687 & 2097152) != 0 ? ex.stepActions : null, (268402687 & 4194304) != 0 ? ex.goals : null, (268402687 & 8388608) != 0 ? ex.deskReply : null, (268402687 & 16777216) != 0 ? ex.deskTasks : null, (268402687 & 33554432) != 0 ? ex.deskTool : null, (268402687 & 67108864) != 0 ? ex.callId : null, (268402687 & 134217728) != 0 ? ex.atMs : null);
        }
        if (s instanceof TaskState.WaitingInput) {
            TaskState.WaitingInput waitingInput = (TaskState.WaitingInput) s;
            return ex.copy((268402687 & 1) != 0 ? ex.goal : null, (268402687 & 2) != 0 ? ex.steps : null, (268402687 & 4) != 0 ? ex.status : new ExchangeStatus.NeedsInput(waitingInput.getPrompt(), waitingInput.getOptions()), (268402687 & 8) != 0 ? ex.live : false, (268402687 & 16) != 0 ? ex.runId : null, (268402687 & 32) != 0 ? ex.waitingForModel : false, (268402687 & 64) != 0 ? ex.draft : null, (268402687 & 128) != 0 ? ex.memoryNotes : null, (268402687 & 256) != 0 ? ex.usedMemory : null, (268402687 & 512) != 0 ? ex.skillNotes : null, (268402687 & 1024) != 0 ? ex.files : null, (268402687 & 2048) != 0 ? ex.audios : null, (268402687 & 4096) != 0 ? ex.photos : null, (268402687 & 8192) != 0 ? ex.startedAt : 0L, (268402687 & 16384) != 0 ? ex.elapsedMs : null, (32768 & 268402687) != 0 ? ex.activities : null, (268402687 & 65536) != 0 ? ex.notes : null, (268402687 & 131072) != 0 ? ex.line : null, (268402687 & 262144) != 0 ? ex.steers : null, (268402687 & 524288) != 0 ? ex.keptPage : null, (268402687 & 1048576) != 0 ? ex.keptPageClosed : null, (268402687 & 2097152) != 0 ? ex.stepActions : null, (268402687 & 4194304) != 0 ? ex.goals : null, (268402687 & 8388608) != 0 ? ex.deskReply : null, (268402687 & 16777216) != 0 ? ex.deskTasks : null, (268402687 & 33554432) != 0 ? ex.deskTool : null, (268402687 & 67108864) != 0 ? ex.callId : null, (268402687 & 134217728) != 0 ? ex.atMs : null);
        }
        if (s instanceof TaskState.WaitingConfirmation) {
            TaskState.WaitingConfirmation waitingConfirmation = (TaskState.WaitingConfirmation) s;
            return ex.copy((268402687 & 1) != 0 ? ex.goal : null, (268402687 & 2) != 0 ? ex.steps : null, (268402687 & 4) != 0 ? ex.status : new ExchangeStatus.NeedsConfirmation(ConfirmationCopy.INSTANCE.title(waitingConfirmation.getRequest()), ConfirmationCopy.INSTANCE.detail(waitingConfirmation.getRequest(), appLabel.invoke(waitingConfirmation.getRequest().getApp())), ConfirmationNotifier.INSTANCE.requestKey(waitingConfirmation)), (268402687 & 8) != 0 ? ex.live : false, (268402687 & 16) != 0 ? ex.runId : null, (268402687 & 32) != 0 ? ex.waitingForModel : false, (268402687 & 64) != 0 ? ex.draft : null, (268402687 & 128) != 0 ? ex.memoryNotes : null, (268402687 & 256) != 0 ? ex.usedMemory : null, (268402687 & 512) != 0 ? ex.skillNotes : null, (268402687 & 1024) != 0 ? ex.files : null, (268402687 & 2048) != 0 ? ex.audios : null, (268402687 & 4096) != 0 ? ex.photos : null, (268402687 & 8192) != 0 ? ex.startedAt : 0L, (268402687 & 16384) != 0 ? ex.elapsedMs : null, (32768 & 268402687) != 0 ? ex.activities : null, (268402687 & 65536) != 0 ? ex.notes : null, (268402687 & 131072) != 0 ? ex.line : null, (268402687 & 262144) != 0 ? ex.steers : null, (268402687 & 524288) != 0 ? ex.keptPage : null, (268402687 & 1048576) != 0 ? ex.keptPageClosed : null, (268402687 & 2097152) != 0 ? ex.stepActions : null, (268402687 & 4194304) != 0 ? ex.goals : null, (268402687 & 8388608) != 0 ? ex.deskReply : null, (268402687 & 16777216) != 0 ? ex.deskTasks : null, (268402687 & 33554432) != 0 ? ex.deskTool : null, (268402687 & 67108864) != 0 ? ex.callId : null, (268402687 & 134217728) != 0 ? ex.atMs : null);
        }
        if (s instanceof TaskState.Succeeded) {
            TaskState.Succeeded succeeded = (TaskState.Succeeded) s;
            return ex.copy((268402687 & 1) != 0 ? ex.goal : null, (268402687 & 2) != 0 ? ex.steps : null, (268402687 & 4) != 0 ? ex.status : new ExchangeStatus.Done(StringsKt.trim((CharSequence) succeeded.getAnswer()).toString(), null, succeeded.getVerified(), succeeded.getNote(), succeeded.getUnconfirmed(), succeeded.getReviewed()), (268402687 & 8) != 0 ? ex.live : false, (268402687 & 16) != 0 ? ex.runId : null, (268402687 & 32) != 0 ? ex.waitingForModel : false, (268402687 & 64) != 0 ? ex.draft : null, (268402687 & 128) != 0 ? ex.memoryNotes : null, (268402687 & 256) != 0 ? ex.usedMemory : null, (268402687 & 512) != 0 ? ex.skillNotes : null, (268402687 & 1024) != 0 ? ex.files : null, (268402687 & 2048) != 0 ? ex.audios : null, (268402687 & 4096) != 0 ? ex.photos : null, (268402687 & 8192) != 0 ? ex.startedAt : 0L, (268402687 & 16384) != 0 ? ex.elapsedMs : null, (32768 & 268402687) != 0 ? ex.activities : null, (268402687 & 65536) != 0 ? ex.notes : null, (268402687 & 131072) != 0 ? ex.line : "", (268402687 & 262144) != 0 ? ex.steers : null, (268402687 & 524288) != 0 ? ex.keptPage : null, (268402687 & 1048576) != 0 ? ex.keptPageClosed : null, (268402687 & 2097152) != 0 ? ex.stepActions : null, (268402687 & 4194304) != 0 ? ex.goals : null, (268402687 & 8388608) != 0 ? ex.deskReply : null, (268402687 & 16777216) != 0 ? ex.deskTasks : null, (268402687 & 33554432) != 0 ? ex.deskTool : null, (268402687 & 67108864) != 0 ? ex.callId : null, (268402687 & 134217728) != 0 ? ex.atMs : null);
        }
        if (s instanceof TaskState.Failed) {
            return ex.copy((268402687 & 1) != 0 ? ex.goal : null, (268402687 & 2) != 0 ? ex.steps : null, (268402687 & 4) != 0 ? ex.status : new ExchangeStatus.Failed(((TaskState.Failed) s).getReason()), (268402687 & 8) != 0 ? ex.live : false, (268402687 & 16) != 0 ? ex.runId : null, (268402687 & 32) != 0 ? ex.waitingForModel : false, (268402687 & 64) != 0 ? ex.draft : null, (268402687 & 128) != 0 ? ex.memoryNotes : null, (268402687 & 256) != 0 ? ex.usedMemory : null, (268402687 & 512) != 0 ? ex.skillNotes : null, (268402687 & 1024) != 0 ? ex.files : null, (268402687 & 2048) != 0 ? ex.audios : null, (268402687 & 4096) != 0 ? ex.photos : null, (268402687 & 8192) != 0 ? ex.startedAt : 0L, (268402687 & 16384) != 0 ? ex.elapsedMs : null, (32768 & 268402687) != 0 ? ex.activities : null, (268402687 & 65536) != 0 ? ex.notes : null, (268402687 & 131072) != 0 ? ex.line : "", (268402687 & 262144) != 0 ? ex.steers : null, (268402687 & 524288) != 0 ? ex.keptPage : null, (268402687 & 1048576) != 0 ? ex.keptPageClosed : null, (268402687 & 2097152) != 0 ? ex.stepActions : null, (268402687 & 4194304) != 0 ? ex.goals : null, (268402687 & 8388608) != 0 ? ex.deskReply : null, (268402687 & 16777216) != 0 ? ex.deskTasks : null, (268402687 & 33554432) != 0 ? ex.deskTool : null, (268402687 & 67108864) != 0 ? ex.callId : null, (268402687 & 134217728) != 0 ? ex.atMs : null);
        }
        if (Intrinsics.areEqual(s, TaskState.Cancelled.INSTANCE)) {
            return ex.copy((268402687 & 1) != 0 ? ex.goal : null, (268402687 & 2) != 0 ? ex.steps : null, (268402687 & 4) != 0 ? ex.status : new ExchangeStatus.Cancelled(null, false, 3, null), (268402687 & 8) != 0 ? ex.live : false, (268402687 & 16) != 0 ? ex.runId : null, (268402687 & 32) != 0 ? ex.waitingForModel : false, (268402687 & 64) != 0 ? ex.draft : null, (268402687 & 128) != 0 ? ex.memoryNotes : null, (268402687 & 256) != 0 ? ex.usedMemory : null, (268402687 & 512) != 0 ? ex.skillNotes : null, (268402687 & 1024) != 0 ? ex.files : null, (268402687 & 2048) != 0 ? ex.audios : null, (268402687 & 4096) != 0 ? ex.photos : null, (268402687 & 8192) != 0 ? ex.startedAt : 0L, (268402687 & 16384) != 0 ? ex.elapsedMs : null, (32768 & 268402687) != 0 ? ex.activities : null, (268402687 & 65536) != 0 ? ex.notes : null, (268402687 & 131072) != 0 ? ex.line : "", (268402687 & 262144) != 0 ? ex.steers : null, (268402687 & 524288) != 0 ? ex.keptPage : null, (268402687 & 1048576) != 0 ? ex.keptPageClosed : null, (268402687 & 2097152) != 0 ? ex.stepActions : null, (268402687 & 4194304) != 0 ? ex.goals : null, (268402687 & 8388608) != 0 ? ex.deskReply : null, (268402687 & 16777216) != 0 ? ex.deskTasks : null, (268402687 & 33554432) != 0 ? ex.deskTool : null, (268402687 & 67108864) != 0 ? ex.callId : null, (268402687 & 134217728) != 0 ? ex.atMs : null);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String failedLabel$app_release(RunEvent.Activity a) {
        Intrinsics.checkNotNullParameter(a, "a");
        String strDeclinedLabel = ChatCopy.INSTANCE.declinedLabel(a.getEffect());
        return strDeclinedLabel == null ? UiTextKt.tr(R.string.step_failed, new Object[0]) : strDeclinedLabel;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e3  */
    public final List<StepRow> rows$app_release(Exchange ex, Function1<? super String, String> toolLabel, Function1<? super String, String> appLabel) {
        StepState stepState;
        String strTr;
        String strTr2;
        String str;
        String strFailedLabel$app_release;
        StepRow stepRow;
        String str2;
        Intrinsics.checkNotNullParameter(ex, "ex");
        Intrinsics.checkNotNullParameter(toolLabel, "toolLabel");
        Intrinsics.checkNotNullParameter(appLabel, "appLabel");
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (RunEvent.Activity activity : ex.getActivities()) {
            String target = activity.getTarget();
            String strWhere$app_release = target != null ? INSTANCE.where$app_release(target, appLabel) : null;
            String mcpConnector = activity.getMcpConnector();
            String strCalledMcp = mcpConnector != null ? StatusCopy.INSTANCE.calledMcp(mcpConnector) : null;
            if (strCalledMcp != null) {
                arrayList.add(new StepRow(activity.getStep(), strCalledMcp, activity.getFailed() ? failedLabel$app_release(activity) : "", StepState.Ok, null, 16, null));
            } else if (Intrinsics.areEqual(activity.getKind(), "observe")) {
                if (strWhere$app_release != null || activity.getFailed()) {
                    if (strWhere$app_release == null) {
                        strTr = toolLabel.invoke(activity.getLabel());
                    } else {
                        String title = activity.getTitle();
                        if (title != null) {
                            if (StringsKt.isBlank(title)) {
                                title = null;
                            }
                            if (title != null && (strTr2 = UiTextKt.tr(R.string.step_viewed_part, strWhere$app_release, title)) != null) {
                                str = strTr2;
                            }
                            strFailedLabel$app_release = activity.getFailed() ? failedLabel$app_release(activity) : "";
                            stepRow = (StepRow) CollectionsKt.lastOrNull((List) arrayList);
                            if (Intrinsics.areEqual(stepRow != null ? stepRow.getTitle() : null, str) || !Intrinsics.areEqual(stepRow.getSubtitle(), strFailedLabel$app_release)) {
                                arrayList.add(new StepRow(activity.getStep(), str, strFailedLabel$app_release, StepState.Ok, null, 16, null));
                            }
                        }
                        strTr = UiTextKt.tr(R.string.step_viewed, strWhere$app_release);
                    }
                    str = strTr;
                    strFailedLabel$app_release = activity.getFailed() ? failedLabel$app_release(activity) : "";
                    stepRow = (StepRow) CollectionsKt.lastOrNull((List) arrayList);
                    if (Intrinsics.areEqual(stepRow != null ? stepRow.getTitle() : null, str)) {
                    }
                    arrayList.add(new StepRow(activity.getStep(), str, strFailedLabel$app_release, StepState.Ok, null, 16, null));
                }
            } else {
                arrayList.add(new StepRow(activity.getStep(), CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{toolLabel.invoke(activity.getLabel()), strWhere$app_release}), " · ", null, null, 0, null, null, 62, null), activity.getFailed() ? failedLabel$app_release(activity) : "", StepState.Ok, (!linkedHashSet.add(Integer.valueOf(activity.getStep())) || (str2 = ex.getNotes().get(Integer.valueOf(activity.getStep()))) == null) ? "" : str2));
            }
        }
        if (arrayList.isEmpty()) {
            return arrayList;
        }
        ExchangeStatus status = ex.getStatus();
        if (Intrinsics.areEqual(status, ExchangeStatus.Working.INSTANCE)) {
            stepState = StepState.Run;
        } else if (status instanceof ExchangeStatus.Done) {
            stepState = StepState.Ok;
        } else if ((status instanceof ExchangeStatus.Failed) || (status instanceof ExchangeStatus.Cancelled)) {
            stepState = StepState.Dim;
        } else {
            stepState = StepState.Wait;
        }
        arrayList.set(CollectionsKt.getLastIndex(arrayList), StepRow.copy$default((StepRow) CollectionsKt.last((List) arrayList), 0, null, null, stepState, null, 23, null));
        return arrayList;
    }

    public final String where$app_release(String target, Function1<? super String, String> appLabel) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(appLabel, "appLabel");
        String str = target;
        if (StringsKt.isBlank(str)) {
            return null;
        }
        if (StringsKt.startsWith$default(target, "网站 ", false, 2, (Object) null)) {
            return StringsKt.removePrefix(target, (CharSequence) "网站 ");
        }
        return ToolsKt.getPACKAGE_NAME_RE().matches(str) ? appLabel.invoke(target) : target;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0119  */
    public final Exchange fromTurn$app_release(Turn t) {
        ExchangeStatus.Done done;
        Intrinsics.checkNotNullParameter(t, "t");
        if (DeskTurn.INSTANCE.isDesk(t)) {
            String strFailure = DeskTurn.INSTANCE.failure(t);
            return new Exchange(t.getUserText(), CollectionsKt.emptyList(), strFailure != null ? new ExchangeStatus.Failed(strFailure) : new ExchangeStatus.Done(t.getOutcome(), null, false, null, null, false, 60, null), false, t.getRunId(), false, null, null, null, null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, t.getOutcome(), t.getDeskTasks(), null, t.getCallId(), t.getAtMs(), 41943008, null);
        }
        String status = t.getStatus();
        int iHashCode = status.hashCode();
        int i = 0;
        if (iHashCode != -468155295) {
            if (iHashCode != 476588369) {
                if (iHashCode == 945734241 && status.equals("succeeded")) {
                    Pair pairAnswerParts$default = ChatEvidenceKt.answerParts$default(t.getOutcome(), null, 2, null);
                    done = new ExchangeStatus.Done((String) pairAnswerParts$default.component1(), (String) pairAnswerParts$default.component2(), false, null, null, false, 60, null);
                } else {
                    done = new ExchangeStatus.Failed(t.getOutcome());
                }
            } else if (status.equals(RemoteStatus.CANCELLED)) {
                String strStopSummary = Conversation.INSTANCE.stopSummary(t);
                if (strStopSummary != null && !Intrinsics.areEqual(UiTextKt.uiLocale().getLanguage(), "zh")) {
                    strStopSummary = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(strStopSummary, "已经停下。停止前:", "Stopped. Before stopping:", false, 4, (Object) null), "已经停下,停止前做了这些:", "Stopped. Actions before stop:", false, 4, (Object) null), "已经停下,还没开始操作。", "Stopped before starting any actions.", false, 4, (Object) null);
                }
                done = new ExchangeStatus.Cancelled(strStopSummary, false, 2, null);
            } else {
                done = new ExchangeStatus.Failed(t.getOutcome());
            }
        } else if (status.equals("unverified")) {
            Pair pairAnswerParts$default2 = ChatEvidenceKt.answerParts$default(t.getOutcome(), null, 2, null);
            done = new ExchangeStatus.Done((String) pairAnswerParts$default2.component1(), (String) pairAnswerParts$default2.component2(), false, t.getNote(), t.getUnconfirmed(), false, 32, null);
        } else {
            done = new ExchangeStatus.Failed(t.getOutcome());
        }
        ExchangeStatus exchangeStatus = done;
        String userText = t.getUserText();
        List listEmptyList = CollectionsKt.emptyList();
        String runId = t.getRunId();
        List<MemoryNote> memoryNotes = t.getMemoryNotes();
        List<String> usedMemory = t.getUsedMemory();
        List<SkillNote> skillNotes = t.getSkillNotes();
        List<GeneratedAudio> audios = t.getAudios();
        List<GeneratedPhoto> photos = t.getPhotos();
        String keptPage = t.getKeptPage();
        String keptPageClosed = t.getKeptPageClosed();
        Long atMs = t.getAtMs();
        List<String> steers = t.getSteers();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(steers, 10));
        for (Object obj : steers) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            String str2 = "turn-" + i;
            SteerState steerState = SteerState.Joined;
            String str3 = (String) CollectionsKt.getOrNull(t.getInterruptedReplies(), i);
            String str4 = (str3 == null || str3.length() <= 0) ? null : str3;
            String str5 = (String) CollectionsKt.getOrNull(t.getFinishedReplies(), i);
            arrayList.add(new SteerNote(str2, str, steerState, str4, (str5 == null || str5.length() <= 0) ? null : str5, false, 32, null));
            i = i2;
        }
        return new Exchange(userText, listEmptyList, exchangeStatus, false, runId, false, null, memoryNotes, usedMemory, skillNotes, null, audios, photos, 0L, null, null, null, null, arrayList, keptPage, keptPageClosed, null, null, null, null, null, null, atMs, 132375648, null);
    }

    public final String withAttachments$app_release(String text, List<Pair<String, Long>> files) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(files, "files");
        return AttachmentLines.INSTANCE.composeBytes(text, files);
    }

    public final String sizeLabel(long bytes) {
        return AttachmentLines.INSTANCE.sizeLabel(bytes);
    }
}
