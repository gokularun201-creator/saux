package com.wangzan101.mika.task;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.agent.AgentLoop;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.run.InputReceipt;
import com.wangzan101.mika.core.run.RunInbox;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: SteerCoordinator.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u0005J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u0005J\u000e\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0005J\u0010\u0010\u001a\u001a\u00020\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u000eJ\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u001dJ\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u001dJ\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u001dJ\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u001dH\u0002J\u0010\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u0005H\u0002J*\u0010$\u001a\u00020\u00152\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050&2\u0006\u0010'\u001a\u00020(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(H\u0002J\u000e\u0010*\u001a\u00020\u00152\u0006\u0010+\u001a\u00020\u0005J\u000e\u0010,\u001a\u00020\u00152\u0006\u0010+\u001a\u00020\u0005J\u000e\u0010-\u001a\u00020\u00152\u0006\u0010+\u001a\u00020\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/wangzan101/mika/task/SteerCoordinator;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/task/TaskService;", TerminalActivity.EXTRA_CONVERSATION, "", "state", "Lcom/wangzan101/mika/task/TaskRunState;", "inbox", "Lcom/wangzan101/mika/core/run/RunInbox;", "loop", "Lkotlin/Function0;", "Lcom/wangzan101/mika/core/agent/AgentLoop;", "stopPressed", "", "mcpExternalId", "<init>", "(Lcom/wangzan101/mika/task/TaskService;Ljava/lang/String;Lcom/wangzan101/mika/task/TaskRunState;Lcom/wangzan101/mika/core/run/RunInbox;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "steerJoin", "Lcom/wangzan101/mika/task/SteerJoin;", "steer", "", "text", "messageId", "steerRemote", "withdrawSteer", "handoffUnconsumed", RemoteStatus.CANCELLED, "joinedSteers", "", "joinedInterrupted", "joinedFinished", "joined", "Lcom/wangzan101/mika/task/SteerNote;", "joinSteer", "id", "markSteers", "ids", "", "to", "Lcom/wangzan101/mika/task/SteerState;", MainScreenWatch.KEY_FROM, "onInterrupted", "detail", "onFinished", "onSteerReceived", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SteerCoordinator {
    public static final int $stable = 8;
    private final String conversationId;
    private final RunInbox inbox;
    private final Function0<AgentLoop> loop;
    private final Function0<String> mcpExternalId;
    private final TaskService service;
    private final TaskRunState state;
    private final SteerJoin steerJoin;
    private final Function0<Boolean> stopPressed;

    public SteerCoordinator(TaskService service, String conversationId, TaskRunState state, RunInbox inbox, Function0<AgentLoop> loop, Function0<Boolean> stopPressed, Function0<String> mcpExternalId) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(inbox, "inbox");
        Intrinsics.checkNotNullParameter(loop, "loop");
        Intrinsics.checkNotNullParameter(stopPressed, "stopPressed");
        Intrinsics.checkNotNullParameter(mcpExternalId, "mcpExternalId");
        this.service = service;
        this.conversationId = conversationId;
        this.state = state;
        this.inbox = inbox;
        this.loop = loop;
        this.stopPressed = stopPressed;
        this.mcpExternalId = mcpExternalId;
        this.steerJoin = new SteerJoin();
    }

    public static /* synthetic */ void steer$default(SteerCoordinator steerCoordinator, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = UUID.randomUUID().toString();
        }
        steerCoordinator.steer(str, str2);
    }

    public final void steer(String text, String messageId) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        synchronized (this.service.getTaskState$app_release().getShownLock()) {
            this.state.get_steers$app_release().setValue(CollectionsKt.plus((Collection<? extends SteerNote>) this.state.get_steers$app_release().getValue(), new SteerNote(messageId, text, SteerState.Pending, null, null, false, 56, null)));
            if (this.inbox.steer(messageId, text) == InputReceipt.Accepted) {
                markSteers(SetsKt.setOf(messageId), SteerState.Received, SteerState.Pending);
            } else if (this.stopPressed.invoke().booleanValue()) {
                markSteers$default(this, SetsKt.setOf(messageId), SteerState.Cancelled, null, 4, null);
            } else {
                markSteers$default(this, SetsKt.setOf(messageId), SteerState.Next, null, 4, null);
                TaskQueueOpsKt.deferMessage(this.service, this.conversationId, text, messageId);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final String steerRemote(String text) {
        String str;
        AgentLoop agentLoopInvoke;
        StateFlow<TaskState> state;
        TaskState value;
        Intrinsics.checkNotNullParameter(text, "text");
        synchronized (this.state.getPublishLock()) {
            if (this.state.getEnded() || this.stopPressed.invoke().booleanValue() || this.mcpExternalId.invoke() == null || !(this.state.get_state$app_release().getValue() instanceof TaskState.Running) || !((agentLoopInvoke = this.loop.invoke()) == null || (state = agentLoopInvoke.getState()) == null || (value = state.getValue()) == null || !(!(value instanceof TaskState.Running)))) {
                str = null;
            } else {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                synchronized (this.service.getTaskState$app_release().getShownLock()) {
                    this.state.get_steers$app_release().setValue(CollectionsKt.plus((Collection<? extends SteerNote>) this.state.get_steers$app_release().getValue(), new SteerNote(string, text, SteerState.Received, null, null, true, 24, null)));
                    if (this.inbox.steerCurrent(string, text) != InputReceipt.Accepted) {
                        TaskRunState.Mirrored<List<SteerNote>> mirrored = this.state.get_steers$app_release();
                        List<SteerNote> value2 = this.state.get_steers$app_release().getValue();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : value2) {
                            if (!Intrinsics.areEqual(((SteerNote) obj).getId(), string)) {
                                arrayList.add(obj);
                            }
                        }
                        mirrored.setValue(arrayList);
                        str = null;
                    } else {
                        str = string;
                    }
                }
            }
        }
        return str;
    }

    public final boolean withdrawSteer(String messageId) {
        boolean z;
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        synchronized (this.service.getTaskState$app_release().getShownLock()) {
            if (this.inbox.withdrawSteer(messageId)) {
                markSteers$default(this, SetsKt.setOf(messageId), SteerState.Withdrawn, null, 4, null);
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public static /* synthetic */ void handoffUnconsumed$default(SteerCoordinator steerCoordinator, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = steerCoordinator.stopPressed.invoke().booleanValue();
        }
        steerCoordinator.handoffUnconsumed(z);
    }

    public final void handoffUnconsumed(boolean cancelled) {
        List<RunInbox.UserSteer> listHandoffUnconsumed = this.inbox.handoffUnconsumed();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listHandoffUnconsumed) {
            RunInbox.UserSteer userSteer = (RunInbox.UserSteer) obj;
            if (cancelled || userSteer.getCurrentTaskOnly()) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list = (List) pair.component1();
        List list2 = (List) pair.component2();
        List list3 = list;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList3.add(((RunInbox.UserSteer) it.next()).getMessageId());
        }
        markSteers$default(this, CollectionsKt.toSet(arrayList3), SteerState.Cancelled, null, 4, null);
        List<RunInbox.UserSteer> list4 = list2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
        Iterator it2 = list4.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((RunInbox.UserSteer) it2.next()).getMessageId());
        }
        markSteers$default(this, CollectionsKt.toSet(arrayList4), SteerState.Next, null, 4, null);
        for (RunInbox.UserSteer userSteer2 : list4) {
            TaskQueueOpsKt.deferMessage(this.service, this.conversationId, userSteer2.getText(), userSteer2.getMessageId());
        }
    }

    public final List<String> joinedSteers() {
        List<SteerNote> listJoined = joined();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listJoined, 10));
        Iterator<T> it = listJoined.iterator();
        while (it.hasNext()) {
            arrayList.add(((SteerNote) it.next()).getText());
        }
        return arrayList;
    }

    public final List<String> joinedInterrupted() {
        List<SteerNote> listJoined = joined();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listJoined, 10));
        Iterator<T> it = listJoined.iterator();
        while (it.hasNext()) {
            String interrupted = ((SteerNote) it.next()).getInterrupted();
            if (interrupted == null) {
                interrupted = "";
            }
            arrayList.add(interrupted);
        }
        return arrayList;
    }

    public final List<String> joinedFinished() {
        List<SteerNote> listJoined = joined();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listJoined, 10));
        Iterator<T> it = listJoined.iterator();
        while (it.hasNext()) {
            String finished = ((SteerNote) it.next()).getFinished();
            if (finished == null) {
                finished = "";
            }
            arrayList.add(finished);
        }
        return arrayList;
    }

    private final List<SteerNote> joined() {
        List<SteerNote> value = this.state.get_steers$app_release().getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            if (((SteerNote) obj).getState() == SteerState.Joined) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final void joinSteer(String id) {
        synchronized (this.service.getTaskState$app_release().getShownLock()) {
            this.state.get_steers$app_release().setValue(this.steerJoin.joined(this.state.get_steers$app_release().getValue(), id));
            Unit unit = Unit.INSTANCE;
        }
    }

    static /* synthetic */ void markSteers$default(SteerCoordinator steerCoordinator, Set set, SteerState steerState, SteerState steerState2, int i, Object obj) {
        if ((i & 4) != 0) {
            steerState2 = null;
        }
        steerCoordinator.markSteers(set, steerState, steerState2);
    }

    private final void markSteers(Set<String> ids, SteerState to, SteerState from) {
        if (ids.isEmpty()) {
            return;
        }
        synchronized (this.service.getTaskState$app_release().getShownLock()) {
            TaskRunState.Mirrored<List<SteerNote>> mirrored = this.state.get_steers$app_release();
            List<SteerNote> value = this.state.get_steers$app_release().getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
            for (SteerNote steerNoteCopy$default : value) {
                if (ids.contains(steerNoteCopy$default.getId()) && (from == null || steerNoteCopy$default.getState() == from)) {
                    steerNoteCopy$default = SteerNote.copy$default(steerNoteCopy$default, null, null, to, null, null, false, 59, null);
                }
                arrayList.add(steerNoteCopy$default);
            }
            mirrored.setValue(arrayList);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void onInterrupted(String detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.steerJoin.interrupted(detail);
    }

    public final void onFinished(String detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.steerJoin.finished(detail);
    }

    public final void onSteerReceived(String detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        joinSteer(detail);
    }
}
