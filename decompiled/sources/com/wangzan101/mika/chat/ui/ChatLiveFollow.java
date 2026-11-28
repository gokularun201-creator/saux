package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.chat.SharedFile;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.chat.GeneratedAudio;
import com.wangzan101.mika.core.chat.GeneratedPhoto;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.memory.RunNotes;
import com.wangzan101.mika.takeover.Takeover;
import com.wangzan101.mika.task.QueuedFollowUp;
import com.wangzan101.mika.task.SteerNote;
import com.wangzan101.mika.task.SteerState;
import com.wangzan101.mika.task.TaskCenterStateKt;
import com.wangzan101.mika.ui.ToolLabels;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: compiled from: ChatLiveFollow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00020dH\u0002J\u0006\u0010e\u001a\u00020bJ\u0010\u0010f\u001a\u0004\u0018\u00010\u00182\u0006\u0010g\u001a\u00020\tJ\u0014\u0010h\u001a\u00020b2\f\u0010i\u001a\b\u0012\u0004\u0012\u00020Z0LJ\u0014\u0010j\u001a\u00020b2\f\u0010i\u001a\b\u0012\u0004\u0012\u00020\\0LJ\u0014\u0010k\u001a\u00020b2\f\u0010l\u001a\b\u0012\u0004\u0012\u00020T0LJ\u0014\u0010m\u001a\u00020b2\f\u0010n\u001a\b\u0012\u0004\u0012\u00020R0LJ\u0014\u0010o\u001a\u00020b2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020V0LJ\u0006\u0010q\u001a\u00020bJ\u0016\u0010r\u001a\u00020b2\u0006\u0010E\u001a\u00020\t2\u0006\u0010s\u001a\u00020JJ\u001a\u0010t\u001a\u00020b2\u0006\u0010E\u001a\u00020\t2\n\b\u0002\u0010u\u001a\u0004\u0018\u00010\u0018J\u0006\u0010v\u001a\u00020bJ\u000e\u0010w\u001a\u00020b2\u0006\u0010E\u001a\u00020\tJ\u000e\u0010x\u001a\u00020b2\u0006\u0010s\u001a\u00020JJ\u0006\u0010y\u001a\u00020bJ\u001a\u0010z\u001a\u00020d2\u0006\u0010c\u001a\u00020d2\b\u0010E\u001a\u0004\u0018\u00010\tH\u0002J\u0017\u0010{\u001a\u0004\u0018\u00010_2\u0006\u0010c\u001a\u00020dH\u0002¢\u0006\u0002\u0010|J\u0014\u0010}\u001a\u0004\u0018\u00010\t2\b\u0010E\u001a\u0004\u0018\u00010\tH\u0002J#\u0010~\u001a\u00020\u007f2\u0007\u0010\u0080\u0001\u001a\u00020\u007f2\b\u0010\u0081\u0001\u001a\u00030\u0082\u00012\u0006\u0010c\u001a\u00020dH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\t8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010*\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00150\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001a0\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\u001b8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!*\u0004\b\u001d\u0010\fR/\u0010\"\u001a\u0004\u0018\u00010\u001a2\b\u0010\b\u001a\u0004\u0018\u00010\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'*\u0004\b#\u0010\fR/\u0010(\u001a\u0004\u0018\u00010\u001a2\b\u0010\b\u001a\u0004\u0018\u00010\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b*\u0010%\"\u0004\b+\u0010'*\u0004\b)\u0010\fR+\u0010-\u001a\u00020,2\u0006\u0010\b\u001a\u00020,8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b/\u00100\"\u0004\b1\u00102*\u0004\b.\u0010\fR+\u00103\u001a\u00020,2\u0006\u0010\b\u001a\u00020,8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b5\u00100\"\u0004\b6\u00102*\u0004\b4\u0010\fR\u000e\u00107\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00109\u001a\b\u0012\u0004\u0012\u00020;0:X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0?X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010@\u001a\b\u0012\u0004\u0012\u00020,0:X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0:X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010B\u001a\u001f\u0012\u0013\u0012\u00110\t¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(E\u0012\u0006\u0012\u0004\u0018\u00010\t0?X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010F\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0G\u0018\u00010:X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010H\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020J\u0018\u00010I0:X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0L0:X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010M\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0?X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010N\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0004\u0012\u00020J\u0018\u00010:0?X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010O\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020P0G0:X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020R0L0:X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010S\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020T0L0:X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010U\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020V0L0:X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020XX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010Y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Z0L0:X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010[\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\\0L0:X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010]\u001a\b\u0012\u0004\u0012\u00020_0^X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010`\u001a\b\u0012\u0004\u0012\u00020,0:X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0083\u0001"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatLiveFollow;", "", "vm", "Lcom/wangzan101/mika/chat/ui/ChatViewModel;", "session", "Lcom/wangzan101/mika/chat/ui/ChatSession;", "<init>", "(Lcom/wangzan101/mika/chat/ui/ChatViewModel;Lcom/wangzan101/mika/chat/ui/ChatSession;)V", "<set-?>", "", "autoReadKey", "getAutoReadKey$delegate", "(Lcom/wangzan101/mika/chat/ui/ChatLiveFollow;)Ljava/lang/Object;", "getAutoReadKey", "()Ljava/lang/String;", "setAutoReadKey", "(Ljava/lang/String;)V", "_ui", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/chat/ui/ChatUi;", "_deleted", "", "parked", "", "Lcom/wangzan101/mika/chat/ui/Parked;", "parkedJobs", "Lkotlinx/coroutines/Job;", "", "liveIndex", "getLiveIndex$delegate", "getLiveIndex", "()I", "setLiveIndex", "(I)V", "lingerJob", "getLingerJob$delegate", "getLingerJob", "()Lkotlinx/coroutines/Job;", "setLingerJob", "(Lkotlinx/coroutines/Job;)V", "pendingStart", "getPendingStart$delegate", "getPendingStart", "setPendingStart", "", "screenSeen", "getScreenSeen$delegate", "getScreenSeen", "()Z", "setScreenSeen", "(Z)V", "pipClosed", "getPipClosed$delegate", "getPipClosed", "setPipClosed", "scope", "Lkotlinx/coroutines/CoroutineScope;", "takeoverStage", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/wangzan101/mika/takeover/Takeover$Stage;", "actions", "Lcom/wangzan101/mika/chat/ui/TaskActions;", "appLabel", "Lkotlin/Function1;", "screenOpen", "endedRunId", "liveRunId", "Lkotlin/ParameterName;", "name", TerminalActivity.EXTRA_CONVERSATION, "endedRunIds", "", "shownTask", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/agent/TaskState;", "activeConversations", "", "runGoal", "runState", "runNotes", "Lcom/wangzan101/mika/memory/RunNotes;", "sharedFiles", "Lcom/wangzan101/mika/chat/SharedFile;", "generatedAudios", "Lcom/wangzan101/mika/core/chat/GeneratedAudio;", "generatedPhotos", "Lcom/wangzan101/mika/core/chat/GeneratedPhoto;", "toolLabels", "Lcom/wangzan101/mika/ui/ToolLabels;", "activities", "Lcom/wangzan101/mika/core/run/record/RunEvent$Activity;", "steers", "Lcom/wangzan101/mika/task/SteerNote;", "clock", "Lkotlin/Function0;", "", "autoRead", "maybeAutoRead", "", "ex", "Lcom/wangzan101/mika/chat/ui/Exchange;", "parkLive", "unpark", "id", "onActivities", "list", "onSteers", "onAudios", "audios", "onSharedFiles", "files", "onPhotos", "photos", "onScreenOpened", "onShown", "s", "follow", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "refresh", "syncSaved", "onState", "fillGoal", "withGoal", "elapsedOf", "(Lcom/wangzan101/mika/chat/ui/Exchange;)Ljava/lang/Long;", "endedRunFor", "pipFor", "Lcom/wangzan101/mika/chat/ui/PipUi;", "old", "before", "Lcom/wangzan101/mika/chat/ui/ExchangeStatus;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatLiveFollow {
    public static final int $stable = 8;
    private final MutableStateFlow<Set<String>> _deleted;
    private final MutableStateFlow<ChatUi> _ui;
    private final TaskActions actions;
    private final StateFlow<List<String>> activeConversations;
    private final StateFlow<List<RunEvent.Activity>> activities;
    private final Function1<String, String> appLabel;
    private final StateFlow<Boolean> autoRead;
    private final Function0<Long> clock;
    private final StateFlow<String> endedRunId;
    private final StateFlow<Map<String, String>> endedRunIds;
    private final StateFlow<List<GeneratedAudio>> generatedAudios;
    private final StateFlow<List<GeneratedPhoto>> generatedPhotos;
    private final Function1<String, String> liveRunId;
    private final Map<String, Parked> parked;
    private final Map<String, Job> parkedJobs;
    private final Function1<String, String> runGoal;
    private final StateFlow<Map<String, RunNotes>> runNotes;
    private final Function1<String, StateFlow<TaskState>> runState;
    private final CoroutineScope scope;
    private final StateFlow<Boolean> screenOpen;
    private final ChatSession session;
    private final StateFlow<List<SharedFile>> sharedFiles;
    private final StateFlow<Pair<String, TaskState>> shownTask;
    private final StateFlow<List<SteerNote>> steers;
    private final StateFlow<Takeover.Stage> takeoverStage;
    private final ToolLabels toolLabels;
    private final ChatViewModel vm;

    public ChatLiveFollow(ChatViewModel vm, ChatSession session) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(session, "session");
        this.vm = vm;
        this.session = session;
        this._ui = session.get_ui();
        this._deleted = session.get_deleted();
        this.parked = session.getParked();
        this.parkedJobs = session.getParkedJobs();
        this.scope = vm.getScope();
        this.takeoverStage = vm.getTakeoverStage$app_release();
        this.actions = vm.getActions();
        this.appLabel = vm.getAppLabel$app_release();
        this.screenOpen = vm.getScreenOpen$app_release();
        this.endedRunId = vm.getEndedRunId$app_release();
        this.liveRunId = vm.getLiveRunId$app_release();
        this.endedRunIds = vm.getEndedRunIds$app_release();
        this.shownTask = vm.getShownTask$app_release();
        this.activeConversations = vm.getActiveConversations$app_release();
        this.runGoal = vm.getRunGoal$app_release();
        this.runState = vm.getRunState$app_release();
        this.runNotes = vm.getRunNotes$app_release();
        this.sharedFiles = vm.getSharedFiles$app_release();
        this.generatedAudios = vm.getGeneratedAudios$app_release();
        this.generatedPhotos = vm.getGeneratedPhotos$app_release();
        this.toolLabels = vm.getToolLabels();
        this.activities = vm.getActivities$app_release();
        this.steers = vm.getSteers$app_release();
        this.clock = vm.getClock$app_release();
        this.autoRead = vm.getAutoRead$app_release();
    }

    private final String getAutoReadKey() {
        return this.session.getAutoReadKey();
    }

    private final void setAutoReadKey(String str) {
        this.session.setAutoReadKey(str);
    }

    private final int getLiveIndex() {
        return this.session.getLiveIndex();
    }

    private final void setLiveIndex(int i) {
        this.session.setLiveIndex(i);
    }

    private final Job getLingerJob() {
        return this.session.getLingerJob();
    }

    private final void setLingerJob(Job job) {
        this.session.setLingerJob(job);
    }

    private final Job getPendingStart() {
        return this.session.getPendingStart();
    }

    private final void setPendingStart(Job job) {
        this.session.setPendingStart(job);
    }

    private final boolean getScreenSeen() {
        return this.session.getScreenSeen();
    }

    private final void setScreenSeen(boolean z) {
        this.session.setScreenSeen(z);
    }

    private final boolean getPipClosed() {
        return this.session.getPipClosed();
    }

    private final void setPipClosed(boolean z) {
        this.session.setPipClosed(z);
    }

    private final void maybeAutoRead(Exchange ex) {
        if (this.autoRead.getValue().booleanValue()) {
            ExchangeStatus status = ex.getStatus();
            ExchangeStatus.Done done = status instanceof ExchangeStatus.Done ? (ExchangeStatus.Done) status : null;
            if (done == null) {
                return;
            }
            String runId = ex.getRunId();
            if (runId == null) {
                runId = ex.getStartedAt() + "-" + done.getAnswer().hashCode();
            }
            if (Intrinsics.areEqual(runId, getAutoReadKey())) {
                return;
            }
            setAutoReadKey(runId);
            this.vm.speak(done.getAnswer());
        }
    }

    public final void parkLive() {
        Exchange exchange;
        Job pendingStart;
        ChatUi value = this._ui.getValue();
        String conversationId = value.getConversationId();
        if (conversationId == null || (exchange = (Exchange) CollectionsKt.getOrNull(value.getExchanges(), getLiveIndex())) == null || !ChatReduce.INSTANCE.active$app_release(exchange.getStatus())) {
            return;
        }
        if (this.activeConversations.getValue().contains(conversationId) || ((pendingStart = getPendingStart()) != null && pendingStart.isActive())) {
            this.parked.put(conversationId, new Parked(exchange, getScreenSeen(), getPipClosed()));
            Job jobRemove = this.parkedJobs.remove(conversationId);
            if (jobRemove != null) {
                Job.DefaultImpls.cancel$default(jobRemove, (CancellationException) null, 1, (Object) null);
            }
            StateFlow<TaskState> stateFlowInvoke = this.runState.invoke(conversationId);
            if (stateFlowInvoke == null) {
                return;
            }
            this.parkedJobs.put(conversationId, BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(stateFlowInvoke, this, conversationId, null), 3, null));
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatLiveFollow$parkLive$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatLiveFollow.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatLiveFollow$parkLive$1", f = "ChatLiveFollow.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ StateFlow<TaskState> $flow;
        final /* synthetic */ String $id;
        int label;
        final /* synthetic */ ChatLiveFollow this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(StateFlow<? extends TaskState> stateFlow, ChatLiveFollow chatLiveFollow, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$flow = stateFlow;
            this.this$0 = chatLiveFollow;
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$flow, this.this$0, this.$id, continuation);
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
                StateFlow<TaskState> stateFlow = this.$flow;
                final ChatLiveFollow chatLiveFollow = this.this$0;
                final String str = this.$id;
                this.label = 1;
                if (stateFlow.collect(new FlowCollector() { // from class: com.wangzan101.mika.chat.ui.ChatLiveFollow.parkLive.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((TaskState) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(TaskState taskState, Continuation<? super Unit> continuation) {
                        if (ChatReduce.INSTANCE.active$app_release(taskState)) {
                            Parked parked = (Parked) chatLiveFollow.parked.get(str);
                            if (parked != null) {
                                ChatLiveFollow chatLiveFollow2 = chatLiveFollow;
                                chatLiveFollow2.parked.put(str, new Parked(ChatReduce.INSTANCE.reduce$app_release(parked.getExchange(), taskState, chatLiveFollow2.appLabel, new ChatLiveFollow$parkLive$1$1$1$1(chatLiveFollow2.toolLabels)), parked.getScreenSeen(), parked.getPipClosed()));
                            }
                            return Unit.INSTANCE;
                        }
                        if (!Intrinsics.areEqual(taskState, TaskState.Idle.INSTANCE)) {
                            chatLiveFollow.parked.remove(str);
                            Job job = (Job) chatLiveFollow.parkedJobs.remove(str);
                            if (job != null) {
                                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                            }
                        }
                        return Unit.INSTANCE;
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
            throw new KotlinNothingValueException();
        }
    }

    public final Parked unpark(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Job jobRemove = this.parkedJobs.remove(id);
        if (jobRemove != null) {
            Job.DefaultImpls.cancel$default(jobRemove, (CancellationException) null, 1, (Object) null);
        }
        return this.parked.remove(id);
    }

    public final void onActivities(List<RunEvent.Activity> list) {
        List list2;
        List<RunEvent.Activity> list3;
        List<RunEvent.Activity> list4 = list;
        Intrinsics.checkNotNullParameter(list4, "list");
        if (getLiveIndex() < 0) {
            return;
        }
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        while (true) {
            ChatUi value = mutableStateFlow.getValue();
            ChatUi chatUi = value;
            List mutableList = CollectionsKt.toMutableList((Collection) chatUi.getExchanges());
            int size = mutableList.size();
            int liveIndex = getLiveIndex();
            if (liveIndex < 0 || liveIndex >= size) {
                list2 = mutableList;
                list3 = list4;
            } else {
                Exchange exchange = (Exchange) mutableList.get(getLiveIndex());
                Exchange exchangeCopy = exchange.copy((268402687 & 1) != 0 ? exchange.goal : null, (268402687 & 2) != 0 ? exchange.steps : null, (268402687 & 4) != 0 ? exchange.status : null, (268402687 & 8) != 0 ? exchange.live : false, (268402687 & 16) != 0 ? exchange.runId : null, (268402687 & 32) != 0 ? exchange.waitingForModel : false, (268402687 & 64) != 0 ? exchange.draft : null, (268402687 & 128) != 0 ? exchange.memoryNotes : null, (268402687 & 256) != 0 ? exchange.usedMemory : null, (268402687 & 512) != 0 ? exchange.skillNotes : null, (268402687 & 1024) != 0 ? exchange.files : null, (268402687 & 2048) != 0 ? exchange.audios : null, (268402687 & 4096) != 0 ? exchange.photos : null, (268402687 & 8192) != 0 ? exchange.startedAt : 0L, (268402687 & 16384) != 0 ? exchange.elapsedMs : null, (32768 & 268402687) != 0 ? exchange.activities : list, (268402687 & 65536) != 0 ? exchange.notes : null, (268402687 & 131072) != 0 ? exchange.line : null, (268402687 & 262144) != 0 ? exchange.steers : null, (268402687 & 524288) != 0 ? exchange.keptPage : null, (268402687 & 1048576) != 0 ? exchange.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchange.stepActions : null, (268402687 & 4194304) != 0 ? exchange.goals : null, (268402687 & 8388608) != 0 ? exchange.deskReply : null, (268402687 & 16777216) != 0 ? exchange.deskTasks : null, (268402687 & 33554432) != 0 ? exchange.deskTool : null, (268402687 & 67108864) != 0 ? exchange.callId : null, (268402687 & 134217728) != 0 ? exchange.atMs : null);
                int liveIndex2 = getLiveIndex();
                list3 = list;
                Exchange exchangeCopy2 = exchangeCopy.copy((268402687 & 1) != 0 ? exchangeCopy.goal : null, (268402687 & 2) != 0 ? exchangeCopy.steps : ChatReduce.INSTANCE.rows$app_release(exchangeCopy, new ChatLiveFollow$onActivities$1$1(this.toolLabels), this.appLabel), (268402687 & 4) != 0 ? exchangeCopy.status : null, (268402687 & 8) != 0 ? exchangeCopy.live : false, (268402687 & 16) != 0 ? exchangeCopy.runId : null, (268402687 & 32) != 0 ? exchangeCopy.waitingForModel : false, (268402687 & 64) != 0 ? exchangeCopy.draft : null, (268402687 & 128) != 0 ? exchangeCopy.memoryNotes : null, (268402687 & 256) != 0 ? exchangeCopy.usedMemory : null, (268402687 & 512) != 0 ? exchangeCopy.skillNotes : null, (268402687 & 1024) != 0 ? exchangeCopy.files : null, (268402687 & 2048) != 0 ? exchangeCopy.audios : null, (268402687 & 4096) != 0 ? exchangeCopy.photos : null, (268402687 & 8192) != 0 ? exchangeCopy.startedAt : 0L, (268402687 & 16384) != 0 ? exchangeCopy.elapsedMs : null, (32768 & 268402687) != 0 ? exchangeCopy.activities : null, (268402687 & 65536) != 0 ? exchangeCopy.notes : null, (268402687 & 131072) != 0 ? exchangeCopy.line : null, (268402687 & 262144) != 0 ? exchangeCopy.steers : null, (268402687 & 524288) != 0 ? exchangeCopy.keptPage : null, (268402687 & 1048576) != 0 ? exchangeCopy.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchangeCopy.stepActions : ChatReduce.INSTANCE.actionsOf$app_release(list3, this.appLabel, new ChatLiveFollow$onActivities$1$2(this.toolLabels)), (268402687 & 4194304) != 0 ? exchangeCopy.goals : null, (268402687 & 8388608) != 0 ? exchangeCopy.deskReply : null, (268402687 & 16777216) != 0 ? exchangeCopy.deskTasks : null, (268402687 & 33554432) != 0 ? exchangeCopy.deskTool : null, (268402687 & 67108864) != 0 ? exchangeCopy.callId : null, (268402687 & 134217728) != 0 ? exchangeCopy.atMs : null);
                list2 = mutableList;
                list2.set(liveIndex2, exchangeCopy2);
            }
            MutableStateFlow<ChatUi> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : list2, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null))) {
                return;
            }
            mutableStateFlow = mutableStateFlow2;
            list4 = list3;
        }
    }

    public final void onSteers(List<SteerNote> list) {
        Exchange exchangeCopy;
        Intrinsics.checkNotNullParameter(list, "list");
        List<SteerNote> list2 = list;
        int i = 10;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
        for (Object obj : list2) {
            linkedHashMap.put(((SteerNote) obj).getId(), obj);
        }
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        while (true) {
            ChatUi value = mutableStateFlow.getValue();
            ChatUi chatUi = value;
            List<Exchange> exchanges = chatUi.getExchanges();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = exchanges.iterator();
            while (it.hasNext()) {
                List<SteerNote> steers = ((Exchange) it.next()).getSteers();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(steers, i));
                Iterator<T> it2 = steers.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((SteerNote) it2.next()).getId());
                }
                CollectionsKt.addAll(arrayList, arrayList2);
            }
            Set set = CollectionsKt.toSet(arrayList);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list2) {
                if (!set.contains(((SteerNote) obj2).getId())) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = arrayList3;
            List<Exchange> exchanges2 = chatUi.getExchanges();
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(exchanges2, i));
            int i2 = 0;
            for (Object obj3 : exchanges2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Exchange exchange = (Exchange) obj3;
                List<SteerNote> steers2 = exchange.getSteers();
                if (!(steers2 instanceof Collection) || !steers2.isEmpty()) {
                    Iterator<T> it3 = steers2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            exchangeCopy = exchange;
                            break;
                        }
                        if (linkedHashMap.containsKey(((SteerNote) it3.next()).getId())) {
                            List<SteerNote> steers3 = exchange.getSteers();
                            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(steers3, i));
                            for (SteerNote steerNote : steers3) {
                                SteerNote steerNote2 = (SteerNote) linkedHashMap.get(steerNote.getId());
                                if (steerNote2 != null) {
                                    SteerState state = steerNote2.getState();
                                    String interrupted = steerNote2.getInterrupted();
                                    if (interrupted == null) {
                                        interrupted = steerNote.getInterrupted();
                                    }
                                    String str = interrupted;
                                    String finished = steerNote2.getFinished();
                                    if (finished == null) {
                                        finished = steerNote.getFinished();
                                    }
                                    SteerNote steerNoteCopy$default = SteerNote.copy$default(steerNote, null, null, state, str, finished, false, 35, null);
                                    if (steerNoteCopy$default != null) {
                                        steerNote = steerNoteCopy$default;
                                    }
                                }
                                arrayList6.add(steerNote);
                            }
                            exchangeCopy = exchange.copy((268402687 & 1) != 0 ? exchange.goal : null, (268402687 & 2) != 0 ? exchange.steps : null, (268402687 & 4) != 0 ? exchange.status : null, (268402687 & 8) != 0 ? exchange.live : false, (268402687 & 16) != 0 ? exchange.runId : null, (268402687 & 32) != 0 ? exchange.waitingForModel : false, (268402687 & 64) != 0 ? exchange.draft : null, (268402687 & 128) != 0 ? exchange.memoryNotes : null, (268402687 & 256) != 0 ? exchange.usedMemory : null, (268402687 & 512) != 0 ? exchange.skillNotes : null, (268402687 & 1024) != 0 ? exchange.files : null, (268402687 & 2048) != 0 ? exchange.audios : null, (268402687 & 4096) != 0 ? exchange.photos : null, (268402687 & 8192) != 0 ? exchange.startedAt : 0L, (268402687 & 16384) != 0 ? exchange.elapsedMs : null, (32768 & 268402687) != 0 ? exchange.activities : null, (268402687 & 65536) != 0 ? exchange.notes : null, (268402687 & 131072) != 0 ? exchange.line : null, (268402687 & 262144) != 0 ? exchange.steers : arrayList6, (268402687 & 524288) != 0 ? exchange.keptPage : null, (268402687 & 1048576) != 0 ? exchange.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchange.stepActions : null, (268402687 & 4194304) != 0 ? exchange.goals : null, (268402687 & 8388608) != 0 ? exchange.deskReply : null, (268402687 & 16777216) != 0 ? exchange.deskTasks : null, (268402687 & 33554432) != 0 ? exchange.deskTool : null, (268402687 & 67108864) != 0 ? exchange.callId : null, (268402687 & 134217728) != 0 ? exchange.atMs : null);
                            break;
                        }
                    }
                } else {
                    exchangeCopy = exchange;
                    break;
                }
                if (i2 == getLiveIndex() && !arrayList4.isEmpty() && ChatReduce.INSTANCE.active$app_release(exchange.getStatus())) {
                    exchangeCopy = exchangeCopy.copy((268402687 & 1) != 0 ? exchangeCopy.goal : null, (268402687 & 2) != 0 ? exchangeCopy.steps : null, (268402687 & 4) != 0 ? exchangeCopy.status : null, (268402687 & 8) != 0 ? exchangeCopy.live : false, (268402687 & 16) != 0 ? exchangeCopy.runId : null, (268402687 & 32) != 0 ? exchangeCopy.waitingForModel : false, (268402687 & 64) != 0 ? exchangeCopy.draft : null, (268402687 & 128) != 0 ? exchangeCopy.memoryNotes : null, (268402687 & 256) != 0 ? exchangeCopy.usedMemory : null, (268402687 & 512) != 0 ? exchangeCopy.skillNotes : null, (268402687 & 1024) != 0 ? exchangeCopy.files : null, (268402687 & 2048) != 0 ? exchangeCopy.audios : null, (268402687 & 4096) != 0 ? exchangeCopy.photos : null, (268402687 & 8192) != 0 ? exchangeCopy.startedAt : 0L, (268402687 & 16384) != 0 ? exchangeCopy.elapsedMs : null, (32768 & 268402687) != 0 ? exchangeCopy.activities : null, (268402687 & 65536) != 0 ? exchangeCopy.notes : null, (268402687 & 131072) != 0 ? exchangeCopy.line : null, (268402687 & 262144) != 0 ? exchangeCopy.steers : CollectionsKt.plus((Collection) exchangeCopy.getSteers(), (Iterable) arrayList4), (268402687 & 524288) != 0 ? exchangeCopy.keptPage : null, (268402687 & 1048576) != 0 ? exchangeCopy.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchangeCopy.stepActions : null, (268402687 & 4194304) != 0 ? exchangeCopy.goals : null, (268402687 & 8388608) != 0 ? exchangeCopy.deskReply : null, (268402687 & 16777216) != 0 ? exchangeCopy.deskTasks : null, (268402687 & 33554432) != 0 ? exchangeCopy.deskTool : null, (268402687 & 67108864) != 0 ? exchangeCopy.callId : null, (268402687 & 134217728) != 0 ? exchangeCopy.atMs : null);
                }
                arrayList5.add(exchangeCopy);
                i2 = i3;
                i = 10;
            }
            if (mutableStateFlow.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : arrayList5, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null))) {
                return;
            } else {
                i = 10;
            }
        }
    }

    public final void onAudios(List<GeneratedAudio> audios) {
        List list;
        Intrinsics.checkNotNullParameter(audios, "audios");
        if (getLiveIndex() < 0) {
            return;
        }
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        while (true) {
            ChatUi value = mutableStateFlow.getValue();
            ChatUi chatUi = value;
            List mutableList = CollectionsKt.toMutableList((Collection) chatUi.getExchanges());
            int size = mutableList.size();
            int liveIndex = getLiveIndex();
            if (liveIndex < 0 || liveIndex >= size) {
                list = mutableList;
            } else {
                int liveIndex2 = getLiveIndex();
                Exchange exchange = (Exchange) mutableList.get(getLiveIndex());
                list = mutableList;
                list.set(liveIndex2, exchange.copy((268402687 & 1) != 0 ? exchange.goal : null, (268402687 & 2) != 0 ? exchange.steps : null, (268402687 & 4) != 0 ? exchange.status : null, (268402687 & 8) != 0 ? exchange.live : false, (268402687 & 16) != 0 ? exchange.runId : null, (268402687 & 32) != 0 ? exchange.waitingForModel : false, (268402687 & 64) != 0 ? exchange.draft : null, (268402687 & 128) != 0 ? exchange.memoryNotes : null, (268402687 & 256) != 0 ? exchange.usedMemory : null, (268402687 & 512) != 0 ? exchange.skillNotes : null, (268402687 & 1024) != 0 ? exchange.files : null, (268402687 & 2048) != 0 ? exchange.audios : audios, (268402687 & 4096) != 0 ? exchange.photos : null, (268402687 & 8192) != 0 ? exchange.startedAt : 0L, (268402687 & 16384) != 0 ? exchange.elapsedMs : null, (32768 & 268402687) != 0 ? exchange.activities : null, (268402687 & 65536) != 0 ? exchange.notes : null, (268402687 & 131072) != 0 ? exchange.line : null, (268402687 & 262144) != 0 ? exchange.steers : null, (268402687 & 524288) != 0 ? exchange.keptPage : null, (268402687 & 1048576) != 0 ? exchange.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchange.stepActions : null, (268402687 & 4194304) != 0 ? exchange.goals : null, (268402687 & 8388608) != 0 ? exchange.deskReply : null, (268402687 & 16777216) != 0 ? exchange.deskTasks : null, (268402687 & 33554432) != 0 ? exchange.deskTool : null, (268402687 & 67108864) != 0 ? exchange.callId : null, (268402687 & 134217728) != 0 ? exchange.atMs : null));
            }
            ChatUi chatUiCopy = chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : list, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null);
            MutableStateFlow<ChatUi> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, chatUiCopy)) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void onSharedFiles(List<SharedFile> files) {
        List list;
        Intrinsics.checkNotNullParameter(files, "files");
        if (getLiveIndex() < 0) {
            return;
        }
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        while (true) {
            ChatUi value = mutableStateFlow.getValue();
            ChatUi chatUi = value;
            List mutableList = CollectionsKt.toMutableList((Collection) chatUi.getExchanges());
            int size = mutableList.size();
            int liveIndex = getLiveIndex();
            if (liveIndex < 0 || liveIndex >= size) {
                list = mutableList;
            } else {
                int liveIndex2 = getLiveIndex();
                Exchange exchange = (Exchange) mutableList.get(getLiveIndex());
                list = mutableList;
                list.set(liveIndex2, exchange.copy((268402687 & 1) != 0 ? exchange.goal : null, (268402687 & 2) != 0 ? exchange.steps : null, (268402687 & 4) != 0 ? exchange.status : null, (268402687 & 8) != 0 ? exchange.live : false, (268402687 & 16) != 0 ? exchange.runId : null, (268402687 & 32) != 0 ? exchange.waitingForModel : false, (268402687 & 64) != 0 ? exchange.draft : null, (268402687 & 128) != 0 ? exchange.memoryNotes : null, (268402687 & 256) != 0 ? exchange.usedMemory : null, (268402687 & 512) != 0 ? exchange.skillNotes : null, (268402687 & 1024) != 0 ? exchange.files : files, (268402687 & 2048) != 0 ? exchange.audios : null, (268402687 & 4096) != 0 ? exchange.photos : null, (268402687 & 8192) != 0 ? exchange.startedAt : 0L, (268402687 & 16384) != 0 ? exchange.elapsedMs : null, (32768 & 268402687) != 0 ? exchange.activities : null, (268402687 & 65536) != 0 ? exchange.notes : null, (268402687 & 131072) != 0 ? exchange.line : null, (268402687 & 262144) != 0 ? exchange.steers : null, (268402687 & 524288) != 0 ? exchange.keptPage : null, (268402687 & 1048576) != 0 ? exchange.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchange.stepActions : null, (268402687 & 4194304) != 0 ? exchange.goals : null, (268402687 & 8388608) != 0 ? exchange.deskReply : null, (268402687 & 16777216) != 0 ? exchange.deskTasks : null, (268402687 & 33554432) != 0 ? exchange.deskTool : null, (268402687 & 67108864) != 0 ? exchange.callId : null, (268402687 & 134217728) != 0 ? exchange.atMs : null));
            }
            ChatUi chatUiCopy = chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : list, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null);
            MutableStateFlow<ChatUi> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, chatUiCopy)) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void onPhotos(List<GeneratedPhoto> photos) {
        List list;
        Intrinsics.checkNotNullParameter(photos, "photos");
        if (getLiveIndex() < 0) {
            return;
        }
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        while (true) {
            ChatUi value = mutableStateFlow.getValue();
            ChatUi chatUi = value;
            List mutableList = CollectionsKt.toMutableList((Collection) chatUi.getExchanges());
            int size = mutableList.size();
            int liveIndex = getLiveIndex();
            if (liveIndex < 0 || liveIndex >= size) {
                list = mutableList;
            } else {
                int liveIndex2 = getLiveIndex();
                Exchange exchange = (Exchange) mutableList.get(getLiveIndex());
                list = mutableList;
                list.set(liveIndex2, exchange.copy((268402687 & 1) != 0 ? exchange.goal : null, (268402687 & 2) != 0 ? exchange.steps : null, (268402687 & 4) != 0 ? exchange.status : null, (268402687 & 8) != 0 ? exchange.live : false, (268402687 & 16) != 0 ? exchange.runId : null, (268402687 & 32) != 0 ? exchange.waitingForModel : false, (268402687 & 64) != 0 ? exchange.draft : null, (268402687 & 128) != 0 ? exchange.memoryNotes : null, (268402687 & 256) != 0 ? exchange.usedMemory : null, (268402687 & 512) != 0 ? exchange.skillNotes : null, (268402687 & 1024) != 0 ? exchange.files : null, (268402687 & 2048) != 0 ? exchange.audios : null, (268402687 & 4096) != 0 ? exchange.photos : photos, (268402687 & 8192) != 0 ? exchange.startedAt : 0L, (268402687 & 16384) != 0 ? exchange.elapsedMs : null, (32768 & 268402687) != 0 ? exchange.activities : null, (268402687 & 65536) != 0 ? exchange.notes : null, (268402687 & 131072) != 0 ? exchange.line : null, (268402687 & 262144) != 0 ? exchange.steers : null, (268402687 & 524288) != 0 ? exchange.keptPage : null, (268402687 & 1048576) != 0 ? exchange.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchange.stepActions : null, (268402687 & 4194304) != 0 ? exchange.goals : null, (268402687 & 8388608) != 0 ? exchange.deskReply : null, (268402687 & 16777216) != 0 ? exchange.deskTasks : null, (268402687 & 33554432) != 0 ? exchange.deskTool : null, (268402687 & 67108864) != 0 ? exchange.callId : null, (268402687 & 134217728) != 0 ? exchange.atMs : null));
            }
            ChatUi chatUiCopy = chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : list, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null);
            MutableStateFlow<ChatUi> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, chatUiCopy)) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void onScreenOpened() {
        ChatUi value;
        ChatUi chatUiCopy;
        if (getLiveIndex() < 0 || getScreenSeen()) {
            return;
        }
        setScreenSeen(true);
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        do {
            value = mutableStateFlow.getValue();
            chatUiCopy = value;
            Exchange exchange = (Exchange) CollectionsKt.getOrNull(chatUiCopy.getExchanges(), getLiveIndex());
            if (exchange != null && ChatReduce.INSTANCE.active$app_release(exchange.getStatus())) {
                chatUiCopy = chatUiCopy.copy((512 & 1) != 0 ? chatUiCopy.conversationId : null, (512 & 2) != 0 ? chatUiCopy.exchanges : null, (512 & 4) != 0 ? chatUiCopy.projectId : null, (512 & 8) != 0 ? chatUiCopy.blocked : null, (512 & 16) != 0 ? chatUiCopy.pip : this.session.gated(PipUi.copy$default(chatUiCopy.getPip(), true, null, false, false, 14, null)), (512 & 32) != 0 ? chatUiCopy.composer : null, (512 & 64) != 0 ? chatUiCopy.queued : null, (512 & 128) != 0 ? chatUiCopy.deskTasks : null, (512 & 256) != 0 ? chatUiCopy.takeoverStage : null, (512 & 512) != 0 ? chatUiCopy.attachEnabled : false, (512 & 1024) != 0 ? chatUiCopy.input : null, (512 & 2048) != 0 ? chatUiCopy.attachments : null, (512 & 4096) != 0 ? chatUiCopy.importing : false, (512 & 8192) != 0 ? chatUiCopy.rejectedAttachments : null, (512 & 16384) != 0 ? chatUiCopy.overLimit : 0, (512 & 32768) != 0 ? chatUiCopy.sharedDraft : null, (512 & 65536) != 0 ? chatUiCopy.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUiCopy.quote : null);
            }
        } while (!mutableStateFlow.compareAndSet(value, chatUiCopy));
    }

    public final void onShown(String conversationId, TaskState s) {
        ChatLiveFollow chatLiveFollow = this;
        String conversationId2 = conversationId;
        Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
        Intrinsics.checkNotNullParameter(s, "s");
        if (chatLiveFollow._deleted.getValue().contains(conversationId2)) {
            return;
        }
        String conversationId3 = chatLiveFollow._ui.getValue().getConversationId();
        if (conversationId3 == null) {
            if (!ChatReduce.INSTANCE.active$app_release(s)) {
                return;
            }
            MutableStateFlow<ChatUi> mutableStateFlow = chatLiveFollow._ui;
            while (true) {
                ChatUi value = mutableStateFlow.getValue();
                ChatUi chatUi = value;
                List<Exchange> listSaved = chatLiveFollow.session.saved(conversationId2);
                String strProjectFor = chatLiveFollow.session.projectFor(conversationId2);
                MutableStateFlow<ChatUi> mutableStateFlow2 = mutableStateFlow;
                String str = conversationId2;
                if (mutableStateFlow2.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : conversationId, (512 & 2) != 0 ? chatUi.exchanges : listSaved, (512 & 4) != 0 ? chatUi.projectId : strProjectFor, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null))) {
                    break;
                }
                mutableStateFlow = mutableStateFlow2;
                conversationId2 = str;
                chatLiveFollow = this;
            }
        } else if (!Intrinsics.areEqual(conversationId3, conversationId2)) {
            Exchange exchange = (Exchange) CollectionsKt.getOrNull(this._ui.getValue().getExchanges(), getLiveIndex());
            if (exchange != null && ChatReduce.INSTANCE.active$app_release(exchange.getStatus()) && this.activeConversations.getValue().contains(conversationId3)) {
                Job pendingStart = getPendingStart();
                if (pendingStart == null || !pendingStart.isActive()) {
                    this.actions.show(conversationId3);
                    return;
                }
                return;
            }
            return;
        }
        onState(s);
    }

    public static /* synthetic */ void follow$default(ChatLiveFollow chatLiveFollow, String str, Parked parked, int i, Object obj) {
        if ((i & 2) != 0) {
            parked = null;
        }
        chatLiveFollow.follow(str, parked);
    }

    public final void follow(String conversationId, Parked p) {
        ChatUi value;
        ChatUi chatUi;
        Exchange exchange;
        ChatUi value2;
        ChatUi chatUi2;
        List listPlus;
        ComposerMode composerMode;
        PipUi pipUiGated;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        boolean z = getLiveIndex() < 0;
        if (z) {
            if (p == null || (exchange = p.getExchange()) == null) {
                String strInvoke = this.runGoal.invoke(conversationId);
                if (strInvoke == null) {
                    strInvoke = "";
                }
                exchange = new Exchange(strInvoke, CollectionsKt.emptyList(), ExchangeStatus.Working.INSTANCE, true, null, false, null, null, null, null, null, null, null, this.clock.invoke().longValue(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 268427248, null);
            }
            setScreenSeen(p != null ? p.getScreenSeen() : false);
            setPipClosed(p != null ? p.getPipClosed() : false);
            MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
            do {
                value2 = mutableStateFlow.getValue();
                chatUi2 = value2;
                setLiveIndex(chatUi2.getExchanges().size());
                listPlus = CollectionsKt.plus((Collection<? extends Exchange>) chatUi2.getExchanges(), exchange);
                composerMode = ComposerMode.Busy;
                pipUiGated = this.session.gated(new PipUi(true, null, false, false, 14, null));
                List<QueuedFollowUp> queued = chatUi2.getQueued();
                arrayList = new ArrayList();
                for (Object obj : queued) {
                    if (!Intrinsics.areEqual(((QueuedFollowUp) obj).getText(), exchange.getGoal())) {
                        arrayList.add(obj);
                    }
                }
            } while (!mutableStateFlow.compareAndSet(value2, chatUi2.copy((512 & 1) != 0 ? chatUi2.conversationId : null, (512 & 2) != 0 ? chatUi2.exchanges : listPlus, (512 & 4) != 0 ? chatUi2.projectId : null, (512 & 8) != 0 ? chatUi2.blocked : null, (512 & 16) != 0 ? chatUi2.pip : pipUiGated, (512 & 32) != 0 ? chatUi2.composer : composerMode, (512 & 64) != 0 ? chatUi2.queued : arrayList, (512 & 128) != 0 ? chatUi2.deskTasks : null, (512 & 256) != 0 ? chatUi2.takeoverStage : null, (512 & 512) != 0 ? chatUi2.attachEnabled : false, (512 & 1024) != 0 ? chatUi2.input : null, (512 & 2048) != 0 ? chatUi2.attachments : null, (512 & 4096) != 0 ? chatUi2.importing : false, (512 & 8192) != 0 ? chatUi2.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi2.overLimit : 0, (512 & 32768) != 0 ? chatUi2.sharedDraft : null, (512 & 65536) != 0 ? chatUi2.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi2.quote : null)));
        }
        this.actions.show(conversationId);
        Pair<String, TaskState> value3 = this.shownTask.getValue();
        if (value3 != null) {
            if (!Intrinsics.areEqual(value3.getFirst(), conversationId)) {
                value3 = null;
            }
            if (value3 == null) {
                return;
            }
            if (z || ChatReduce.INSTANCE.active$app_release(value3.getSecond())) {
                if (!getScreenSeen() && this.screenOpen.getValue().booleanValue()) {
                    setScreenSeen(true);
                }
                MutableStateFlow<ChatUi> mutableStateFlow2 = this._ui;
                do {
                    value = mutableStateFlow2.getValue();
                    chatUi = value;
                } while (!mutableStateFlow2.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : this.takeoverStage.getValue(), (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
                onSharedFiles(this.sharedFiles.getValue());
                onAudios(this.generatedAudios.getValue());
                onPhotos(this.generatedPhotos.getValue());
                onActivities(this.activities.getValue());
                onSteers(this.steers.getValue());
                onState(value3.getSecond());
            }
        }
    }

    public final void refresh() {
        this.session.refreshParallel();
        String conversationId = this._ui.getValue().getConversationId();
        if (conversationId == null) {
            return;
        }
        syncSaved(conversationId);
        if (!this.activeConversations.getValue().contains(conversationId)) {
            this.actions.drainFollowUps(conversationId);
            return;
        }
        Job pendingStart = getPendingStart();
        if (pendingStart == null || !pendingStart.isActive()) {
            follow(conversationId, this.session.parallel() ? unpark(conversationId) : null);
        }
    }

    public final void syncSaved(String conversationId) {
        ChatUi value;
        ChatUi chatUiCopy;
        Object objPrevious;
        Exchange exchange;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        List<Exchange> listSaved = this.session.saved(conversationId);
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        do {
            value = mutableStateFlow.getValue();
            chatUiCopy = value;
            if (Intrinsics.areEqual(chatUiCopy.getConversationId(), conversationId)) {
                Exchange exchange2 = (Exchange) CollectionsKt.getOrNull(chatUiCopy.getExchanges(), getLiveIndex());
                List<Exchange> exchanges = chatUiCopy.getExchanges();
                ArrayList arrayList = new ArrayList();
                int i = 0;
                for (Object obj : exchanges) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    if (((Exchange) obj).getLive() && i != getLiveIndex()) {
                        arrayList.add(obj);
                    }
                    i = i2;
                }
                List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
                List<Exchange> listAsReversed = CollectionsKt.asReversed(listSaved);
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listAsReversed, 10));
                for (Exchange exchangeCopy : listAsReversed) {
                    ListIterator listIterator = mutableList.listIterator(mutableList.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            objPrevious = null;
                            break;
                        }
                        objPrevious = listIterator.previous();
                        exchange = (Exchange) objPrevious;
                    } while (!(exchangeCopy.getRunId() != null ? Intrinsics.areEqual(exchange.getRunId(), exchangeCopy.getRunId()) : exchange.getRunId() == null && Intrinsics.areEqual(exchange.getGoal(), exchangeCopy.getGoal())));
                    Exchange exchangeCopy2 = (Exchange) objPrevious;
                    if (exchangeCopy2 != null) {
                        mutableList.remove(exchangeCopy2);
                        if ((exchangeCopy2.getStatus() instanceof ExchangeStatus.Cancelled) && (exchangeCopy.getStatus() instanceof ExchangeStatus.Cancelled) && ((ExchangeStatus.Cancelled) exchangeCopy.getStatus()).getSummary() != null) {
                            exchangeCopy2 = exchangeCopy2.copy((268402687 & 1) != 0 ? exchangeCopy2.goal : null, (268402687 & 2) != 0 ? exchangeCopy2.steps : null, (268402687 & 4) != 0 ? exchangeCopy2.status : exchangeCopy.getStatus(), (268402687 & 8) != 0 ? exchangeCopy2.live : false, (268402687 & 16) != 0 ? exchangeCopy2.runId : null, (268402687 & 32) != 0 ? exchangeCopy2.waitingForModel : false, (268402687 & 64) != 0 ? exchangeCopy2.draft : null, (268402687 & 128) != 0 ? exchangeCopy2.memoryNotes : null, (268402687 & 256) != 0 ? exchangeCopy2.usedMemory : null, (268402687 & 512) != 0 ? exchangeCopy2.skillNotes : null, (268402687 & 1024) != 0 ? exchangeCopy2.files : null, (268402687 & 2048) != 0 ? exchangeCopy2.audios : null, (268402687 & 4096) != 0 ? exchangeCopy2.photos : null, (268402687 & 8192) != 0 ? exchangeCopy2.startedAt : 0L, (268402687 & 16384) != 0 ? exchangeCopy2.elapsedMs : null, (32768 & 268402687) != 0 ? exchangeCopy2.activities : null, (268402687 & 65536) != 0 ? exchangeCopy2.notes : null, (268402687 & 131072) != 0 ? exchangeCopy2.line : null, (268402687 & 262144) != 0 ? exchangeCopy2.steers : null, (268402687 & 524288) != 0 ? exchangeCopy2.keptPage : null, (268402687 & 1048576) != 0 ? exchangeCopy2.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchangeCopy2.stepActions : null, (268402687 & 4194304) != 0 ? exchangeCopy2.goals : null, (268402687 & 8388608) != 0 ? exchangeCopy2.deskReply : null, (268402687 & 16777216) != 0 ? exchangeCopy2.deskTasks : null, (268402687 & 33554432) != 0 ? exchangeCopy2.deskTool : null, (268402687 & 67108864) != 0 ? exchangeCopy2.callId : null, (268402687 & 134217728) != 0 ? exchangeCopy2.atMs : null);
                        }
                        Exchange exchangeCopy3 = exchangeCopy2;
                        if (exchangeCopy.getKeptPage() != null) {
                            exchangeCopy3 = exchangeCopy3.copy((268402687 & 1) != 0 ? exchangeCopy3.goal : null, (268402687 & 2) != 0 ? exchangeCopy3.steps : null, (268402687 & 4) != 0 ? exchangeCopy3.status : null, (268402687 & 8) != 0 ? exchangeCopy3.live : false, (268402687 & 16) != 0 ? exchangeCopy3.runId : null, (268402687 & 32) != 0 ? exchangeCopy3.waitingForModel : false, (268402687 & 64) != 0 ? exchangeCopy3.draft : null, (268402687 & 128) != 0 ? exchangeCopy3.memoryNotes : null, (268402687 & 256) != 0 ? exchangeCopy3.usedMemory : null, (268402687 & 512) != 0 ? exchangeCopy3.skillNotes : null, (268402687 & 1024) != 0 ? exchangeCopy3.files : null, (268402687 & 2048) != 0 ? exchangeCopy3.audios : null, (268402687 & 4096) != 0 ? exchangeCopy3.photos : null, (268402687 & 8192) != 0 ? exchangeCopy3.startedAt : 0L, (268402687 & 16384) != 0 ? exchangeCopy3.elapsedMs : null, (32768 & 268402687) != 0 ? exchangeCopy3.activities : null, (268402687 & 65536) != 0 ? exchangeCopy3.notes : null, (268402687 & 131072) != 0 ? exchangeCopy3.line : null, (268402687 & 262144) != 0 ? exchangeCopy3.steers : null, (268402687 & 524288) != 0 ? exchangeCopy3.keptPage : exchangeCopy.getKeptPage(), (268402687 & 1048576) != 0 ? exchangeCopy3.keptPageClosed : exchangeCopy.getKeptPageClosed(), (268402687 & 2097152) != 0 ? exchangeCopy3.stepActions : null, (268402687 & 4194304) != 0 ? exchangeCopy3.goals : null, (268402687 & 8388608) != 0 ? exchangeCopy3.deskReply : null, (268402687 & 16777216) != 0 ? exchangeCopy3.deskTasks : null, (268402687 & 33554432) != 0 ? exchangeCopy3.deskTool : null, (268402687 & 67108864) != 0 ? exchangeCopy3.callId : null, (268402687 & 134217728) != 0 ? exchangeCopy3.atMs : null);
                        }
                        Exchange exchange3 = exchangeCopy3;
                        exchangeCopy = exchange3.getGoal().length() == 0 ? exchange3.copy((268402687 & 1) != 0 ? exchange3.goal : exchangeCopy.getGoal(), (268402687 & 2) != 0 ? exchange3.steps : null, (268402687 & 4) != 0 ? exchange3.status : null, (268402687 & 8) != 0 ? exchange3.live : false, (268402687 & 16) != 0 ? exchange3.runId : null, (268402687 & 32) != 0 ? exchange3.waitingForModel : false, (268402687 & 64) != 0 ? exchange3.draft : null, (268402687 & 128) != 0 ? exchange3.memoryNotes : null, (268402687 & 256) != 0 ? exchange3.usedMemory : null, (268402687 & 512) != 0 ? exchange3.skillNotes : null, (268402687 & 1024) != 0 ? exchange3.files : null, (268402687 & 2048) != 0 ? exchange3.audios : null, (268402687 & 4096) != 0 ? exchange3.photos : null, (268402687 & 8192) != 0 ? exchange3.startedAt : 0L, (268402687 & 16384) != 0 ? exchange3.elapsedMs : null, (32768 & 268402687) != 0 ? exchange3.activities : null, (268402687 & 65536) != 0 ? exchange3.notes : null, (268402687 & 131072) != 0 ? exchange3.line : null, (268402687 & 262144) != 0 ? exchange3.steers : null, (268402687 & 524288) != 0 ? exchange3.keptPage : null, (268402687 & 1048576) != 0 ? exchange3.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchange3.stepActions : null, (268402687 & 4194304) != 0 ? exchange3.goals : null, (268402687 & 8388608) != 0 ? exchange3.deskReply : null, (268402687 & 16777216) != 0 ? exchange3.deskTasks : null, (268402687 & 33554432) != 0 ? exchange3.deskTool : null, (268402687 & 67108864) != 0 ? exchange3.callId : null, (268402687 & 134217728) != 0 ? exchange3.atMs : null) : exchange3;
                    }
                    arrayList2.add(exchangeCopy);
                }
                List listPlus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.asReversed(arrayList2), (Iterable) mutableList), (Iterable) CollectionsKt.listOfNotNull(exchange2));
                if (!Intrinsics.areEqual(listPlus, chatUiCopy.getExchanges())) {
                    setLiveIndex(exchange2 != null ? CollectionsKt.getLastIndex(listPlus) : -1);
                    chatUiCopy = chatUiCopy.copy((512 & 1) != 0 ? chatUiCopy.conversationId : null, (512 & 2) != 0 ? chatUiCopy.exchanges : listPlus, (512 & 4) != 0 ? chatUiCopy.projectId : null, (512 & 8) != 0 ? chatUiCopy.blocked : null, (512 & 16) != 0 ? chatUiCopy.pip : null, (512 & 32) != 0 ? chatUiCopy.composer : null, (512 & 64) != 0 ? chatUiCopy.queued : null, (512 & 128) != 0 ? chatUiCopy.deskTasks : null, (512 & 256) != 0 ? chatUiCopy.takeoverStage : null, (512 & 512) != 0 ? chatUiCopy.attachEnabled : false, (512 & 1024) != 0 ? chatUiCopy.input : null, (512 & 2048) != 0 ? chatUiCopy.attachments : null, (512 & 4096) != 0 ? chatUiCopy.importing : false, (512 & 8192) != 0 ? chatUiCopy.rejectedAttachments : null, (512 & 16384) != 0 ? chatUiCopy.overLimit : 0, (512 & 32768) != 0 ? chatUiCopy.sharedDraft : null, (512 & 65536) != 0 ? chatUiCopy.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUiCopy.quote : null);
                }
            }
        } while (!mutableStateFlow.compareAndSet(value, chatUiCopy));
    }

    public final void onState(TaskState s) {
        ChatUi value;
        ChatUi chatUi;
        String conversationId;
        List mutableList;
        PipUi pipUiGated;
        ComposerMode composerMode;
        ChatUi value2;
        ChatUi chatUi2;
        List listPlus;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(s, "s");
        if (getLiveIndex() < 0) {
            if (!ChatReduce.INSTANCE.active$app_release(s)) {
                return;
            }
            setScreenSeen(this.screenOpen.getValue().booleanValue());
            setPipClosed(false);
            MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
            do {
                value2 = mutableStateFlow.getValue();
                chatUi2 = value2;
                setLiveIndex(chatUi2.getExchanges().size());
                String conversationId2 = chatUi2.getConversationId();
                String strInvoke = conversationId2 != null ? this.runGoal.invoke(conversationId2) : null;
                if (strInvoke == null) {
                    strInvoke = "";
                }
                listPlus = CollectionsKt.plus((Collection<? extends Exchange>) chatUi2.getExchanges(), new Exchange(strInvoke, CollectionsKt.emptyList(), ExchangeStatus.Working.INSTANCE, true, null, false, null, null, null, null, this.session.ownTask() ? this.sharedFiles.getValue() : CollectionsKt.emptyList(), this.session.ownTask() ? this.generatedAudios.getValue() : CollectionsKt.emptyList(), this.session.ownTask() ? this.generatedPhotos.getValue() : CollectionsKt.emptyList(), this.clock.invoke().longValue(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 268420080, null));
                List<QueuedFollowUp> queued = chatUi2.getQueued();
                arrayList = new ArrayList();
                for (Object obj : queued) {
                    if (!Intrinsics.areEqual(((QueuedFollowUp) obj).getText(), strInvoke)) {
                        arrayList.add(obj);
                    }
                }
            } while (!mutableStateFlow.compareAndSet(value2, chatUi2.copy((512 & 1) != 0 ? chatUi2.conversationId : null, (512 & 2) != 0 ? chatUi2.exchanges : listPlus, (512 & 4) != 0 ? chatUi2.projectId : null, (512 & 8) != 0 ? chatUi2.blocked : null, (512 & 16) != 0 ? chatUi2.pip : null, (512 & 32) != 0 ? chatUi2.composer : null, (512 & 64) != 0 ? chatUi2.queued : arrayList, (512 & 128) != 0 ? chatUi2.deskTasks : null, (512 & 256) != 0 ? chatUi2.takeoverStage : null, (512 & 512) != 0 ? chatUi2.attachEnabled : false, (512 & 1024) != 0 ? chatUi2.input : null, (512 & 2048) != 0 ? chatUi2.attachments : null, (512 & 4096) != 0 ? chatUi2.importing : false, (512 & 8192) != 0 ? chatUi2.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi2.overLimit : 0, (512 & 32768) != 0 ? chatUi2.sharedDraft : null, (512 & 65536) != 0 ? chatUi2.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi2.quote : null)));
        }
        MutableStateFlow<ChatUi> mutableStateFlow2 = this._ui;
        do {
            value = mutableStateFlow2.getValue();
            chatUi = value;
            Exchange exchange = chatUi.getExchanges().get(getLiveIndex());
            Exchange exchangeReduce$app_release = ChatReduce.INSTANCE.reduce$app_release(withGoal(exchange, chatUi.getConversationId()), s, this.appLabel, new ChatLiveFollow$onState$2$ex$1(this.toolLabels));
            if (ChatReduce.INSTANCE.active$app_release(exchangeReduce$app_release.getStatus()) || !ChatReduce.INSTANCE.active$app_release(exchange.getStatus())) {
                String strInvoke2 = (ChatReduce.INSTANCE.active$app_release(exchangeReduce$app_release.getStatus()) && exchangeReduce$app_release.getRunId() == null && (conversationId = chatUi.getConversationId()) != null) ? this.liveRunId.invoke(conversationId) : null;
                if (strInvoke2 != null) {
                    exchangeReduce$app_release = exchangeReduce$app_release.copy((268402687 & 1) != 0 ? exchangeReduce$app_release.goal : null, (268402687 & 2) != 0 ? exchangeReduce$app_release.steps : null, (268402687 & 4) != 0 ? exchangeReduce$app_release.status : null, (268402687 & 8) != 0 ? exchangeReduce$app_release.live : false, (268402687 & 16) != 0 ? exchangeReduce$app_release.runId : strInvoke2, (268402687 & 32) != 0 ? exchangeReduce$app_release.waitingForModel : false, (268402687 & 64) != 0 ? exchangeReduce$app_release.draft : null, (268402687 & 128) != 0 ? exchangeReduce$app_release.memoryNotes : null, (268402687 & 256) != 0 ? exchangeReduce$app_release.usedMemory : null, (268402687 & 512) != 0 ? exchangeReduce$app_release.skillNotes : null, (268402687 & 1024) != 0 ? exchangeReduce$app_release.files : null, (268402687 & 2048) != 0 ? exchangeReduce$app_release.audios : null, (268402687 & 4096) != 0 ? exchangeReduce$app_release.photos : null, (268402687 & 8192) != 0 ? exchangeReduce$app_release.startedAt : 0L, (268402687 & 16384) != 0 ? exchangeReduce$app_release.elapsedMs : null, (32768 & 268402687) != 0 ? exchangeReduce$app_release.activities : null, (268402687 & 65536) != 0 ? exchangeReduce$app_release.notes : null, (268402687 & 131072) != 0 ? exchangeReduce$app_release.line : null, (268402687 & 262144) != 0 ? exchangeReduce$app_release.steers : null, (268402687 & 524288) != 0 ? exchangeReduce$app_release.keptPage : null, (268402687 & 1048576) != 0 ? exchangeReduce$app_release.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchangeReduce$app_release.stepActions : null, (268402687 & 4194304) != 0 ? exchangeReduce$app_release.goals : null, (268402687 & 8388608) != 0 ? exchangeReduce$app_release.deskReply : null, (268402687 & 16777216) != 0 ? exchangeReduce$app_release.deskTasks : null, (268402687 & 33554432) != 0 ? exchangeReduce$app_release.deskTool : null, (268402687 & 67108864) != 0 ? exchangeReduce$app_release.callId : null, (268402687 & 134217728) != 0 ? exchangeReduce$app_release.atMs : null);
                }
            } else {
                ChatSession chatSession = this.session;
                String strEndedRunFor = endedRunFor(chatUi.getConversationId());
                Long lElapsedOf = elapsedOf(exchange);
                List<SteerNote> steers = exchangeReduce$app_release.getSteers();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(steers, 10));
                for (SteerNote steerNoteCopy$default : steers) {
                    if (TaskCenterStateKt.getUnconsumed(steerNoteCopy$default.getState())) {
                        steerNoteCopy$default = SteerNote.copy$default(steerNoteCopy$default, null, null, SteerState.Next, null, null, false, 59, null);
                    }
                    arrayList2.add(steerNoteCopy$default);
                }
                exchangeReduce$app_release = ChatSession.withSummarizing$default(chatSession, chatSession.withNotes(exchangeReduce$app_release.copy((268402687 & 1) != 0 ? exchangeReduce$app_release.goal : null, (268402687 & 2) != 0 ? exchangeReduce$app_release.steps : null, (268402687 & 4) != 0 ? exchangeReduce$app_release.status : null, (268402687 & 8) != 0 ? exchangeReduce$app_release.live : false, (268402687 & 16) != 0 ? exchangeReduce$app_release.runId : strEndedRunFor, (268402687 & 32) != 0 ? exchangeReduce$app_release.waitingForModel : false, (268402687 & 64) != 0 ? exchangeReduce$app_release.draft : null, (268402687 & 128) != 0 ? exchangeReduce$app_release.memoryNotes : null, (268402687 & 256) != 0 ? exchangeReduce$app_release.usedMemory : null, (268402687 & 512) != 0 ? exchangeReduce$app_release.skillNotes : null, (268402687 & 1024) != 0 ? exchangeReduce$app_release.files : null, (268402687 & 2048) != 0 ? exchangeReduce$app_release.audios : null, (268402687 & 4096) != 0 ? exchangeReduce$app_release.photos : null, (268402687 & 8192) != 0 ? exchangeReduce$app_release.startedAt : 0L, (268402687 & 16384) != 0 ? exchangeReduce$app_release.elapsedMs : lElapsedOf, (32768 & 268402687) != 0 ? exchangeReduce$app_release.activities : null, (268402687 & 65536) != 0 ? exchangeReduce$app_release.notes : null, (268402687 & 131072) != 0 ? exchangeReduce$app_release.line : null, (268402687 & 262144) != 0 ? exchangeReduce$app_release.steers : arrayList2, (268402687 & 524288) != 0 ? exchangeReduce$app_release.keptPage : null, (268402687 & 1048576) != 0 ? exchangeReduce$app_release.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchangeReduce$app_release.stepActions : null, (268402687 & 4194304) != 0 ? exchangeReduce$app_release.goals : null, (268402687 & 8388608) != 0 ? exchangeReduce$app_release.deskReply : null, (268402687 & 16777216) != 0 ? exchangeReduce$app_release.deskTasks : null, (268402687 & 33554432) != 0 ? exchangeReduce$app_release.deskTool : null, (268402687 & 67108864) != 0 ? exchangeReduce$app_release.callId : null, (268402687 & 134217728) != 0 ? exchangeReduce$app_release.atMs : null), this.runNotes.getValue()), null, 2, null);
            }
            Exchange exchange2 = exchangeReduce$app_release;
            mutableList = CollectionsKt.toMutableList((Collection) chatUi.getExchanges());
            mutableList.set(getLiveIndex(), exchange2);
            pipUiGated = this.session.gated(pipFor(chatUi.getPip(), exchange.getStatus(), exchange2));
            if (exchange2.getStatus() instanceof ExchangeStatus.NeedsInput) {
                composerMode = ComposerMode.Answer;
            } else {
                composerMode = ChatReduce.INSTANCE.active$app_release(exchange2.getStatus()) ? ComposerMode.Busy : ComposerMode.Idle;
            }
        } while (!mutableStateFlow2.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : mutableList, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : pipUiGated, (512 & 32) != 0 ? chatUi.composer : composerMode, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
        Exchange exchange3 = (Exchange) CollectionsKt.getOrNull(this._ui.getValue().getExchanges(), getLiveIndex());
        if (exchange3 != null) {
            maybeAutoRead(exchange3);
        }
        if (ChatReduce.INSTANCE.active$app_release(s) || Intrinsics.areEqual(s, TaskState.Idle.INSTANCE)) {
            return;
        }
        setLiveIndex(-1);
        String conversationId3 = this._ui.getValue().getConversationId();
        if (conversationId3 != null) {
            syncSaved(conversationId3);
        }
        if (s instanceof TaskState.Succeeded) {
            setLingerJob(BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass5(null), 3, null));
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatLiveFollow$onState$5, reason: invalid class name */
    /* JADX INFO: compiled from: ChatLiveFollow.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatLiveFollow$onState$5", f = "ChatLiveFollow.kt", i = {}, l = {StatusLine.HTTP_PERM_REDIRECT}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatLiveFollow.this.new AnonymousClass5(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            ChatUi chatUi;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(3000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            MutableStateFlow mutableStateFlow = ChatLiveFollow.this._ui;
            do {
                value = mutableStateFlow.getValue();
                chatUi = (ChatUi) value;
            } while (!mutableStateFlow.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : PipUi.copy$default(chatUi.getPip(), false, null, false, false, 10, null), (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
            return Unit.INSTANCE;
        }
    }

    public final void fillGoal() {
        ChatUi value;
        ChatUi chatUiCopy;
        Exchange exchangeWithGoal;
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        do {
            value = mutableStateFlow.getValue();
            chatUiCopy = value;
            Exchange exchange = (Exchange) CollectionsKt.getOrNull(chatUiCopy.getExchanges(), getLiveIndex());
            if (exchange != null && (exchangeWithGoal = withGoal(exchange, chatUiCopy.getConversationId())) != exchange) {
                List mutableList = CollectionsKt.toMutableList((Collection) chatUiCopy.getExchanges());
                mutableList.set(getLiveIndex(), exchangeWithGoal);
                Unit unit = Unit.INSTANCE;
                chatUiCopy = chatUiCopy.copy((512 & 1) != 0 ? chatUiCopy.conversationId : null, (512 & 2) != 0 ? chatUiCopy.exchanges : mutableList, (512 & 4) != 0 ? chatUiCopy.projectId : null, (512 & 8) != 0 ? chatUiCopy.blocked : null, (512 & 16) != 0 ? chatUiCopy.pip : null, (512 & 32) != 0 ? chatUiCopy.composer : null, (512 & 64) != 0 ? chatUiCopy.queued : null, (512 & 128) != 0 ? chatUiCopy.deskTasks : null, (512 & 256) != 0 ? chatUiCopy.takeoverStage : null, (512 & 512) != 0 ? chatUiCopy.attachEnabled : false, (512 & 1024) != 0 ? chatUiCopy.input : null, (512 & 2048) != 0 ? chatUiCopy.attachments : null, (512 & 4096) != 0 ? chatUiCopy.importing : false, (512 & 8192) != 0 ? chatUiCopy.rejectedAttachments : null, (512 & 16384) != 0 ? chatUiCopy.overLimit : 0, (512 & 32768) != 0 ? chatUiCopy.sharedDraft : null, (512 & 65536) != 0 ? chatUiCopy.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUiCopy.quote : null);
            }
        } while (!mutableStateFlow.compareAndSet(value, chatUiCopy));
    }

    private final Exchange withGoal(Exchange ex, String conversationId) {
        String strInvoke;
        Exchange exchangeCopy;
        if (ex.getGoal().length() > 0 || !ChatReduce.INSTANCE.active$app_release(ex.getStatus())) {
            return ex;
        }
        if (conversationId != null && (strInvoke = this.runGoal.invoke(conversationId)) != null) {
            if (strInvoke.length() <= 0) {
                strInvoke = null;
            }
            String str = strInvoke;
            if (str != null && (exchangeCopy = ex.copy((268402687 & 1) != 0 ? ex.goal : str, (268402687 & 2) != 0 ? ex.steps : null, (268402687 & 4) != 0 ? ex.status : null, (268402687 & 8) != 0 ? ex.live : false, (268402687 & 16) != 0 ? ex.runId : null, (268402687 & 32) != 0 ? ex.waitingForModel : false, (268402687 & 64) != 0 ? ex.draft : null, (268402687 & 128) != 0 ? ex.memoryNotes : null, (268402687 & 256) != 0 ? ex.usedMemory : null, (268402687 & 512) != 0 ? ex.skillNotes : null, (268402687 & 1024) != 0 ? ex.files : null, (268402687 & 2048) != 0 ? ex.audios : null, (268402687 & 4096) != 0 ? ex.photos : null, (268402687 & 8192) != 0 ? ex.startedAt : 0L, (268402687 & 16384) != 0 ? ex.elapsedMs : null, (32768 & 268402687) != 0 ? ex.activities : null, (268402687 & 65536) != 0 ? ex.notes : null, (268402687 & 131072) != 0 ? ex.line : null, (268402687 & 262144) != 0 ? ex.steers : null, (268402687 & 524288) != 0 ? ex.keptPage : null, (268402687 & 1048576) != 0 ? ex.keptPageClosed : null, (268402687 & 2097152) != 0 ? ex.stepActions : null, (268402687 & 4194304) != 0 ? ex.goals : null, (268402687 & 8388608) != 0 ? ex.deskReply : null, (268402687 & 16777216) != 0 ? ex.deskTasks : null, (268402687 & 33554432) != 0 ? ex.deskTool : null, (268402687 & 67108864) != 0 ? ex.callId : null, (268402687 & 134217728) != 0 ? ex.atMs : null)) != null) {
                return exchangeCopy;
            }
        }
        return ex;
    }

    private final Long elapsedOf(Exchange ex) {
        Long lValueOf = Long.valueOf(ex.getStartedAt());
        if (lValueOf.longValue() <= 0) {
            lValueOf = null;
        }
        if (lValueOf == null) {
            return null;
        }
        return Long.valueOf(RangesKt.coerceAtLeast(this.clock.invoke().longValue() - lValueOf.longValue(), 0L));
    }

    private final String endedRunFor(String conversationId) {
        StateFlow<Map<String, String>> stateFlow = this.endedRunIds;
        if (stateFlow == null) {
            return this.endedRunId.getValue();
        }
        return conversationId == null ? this.endedRunId.getValue() : stateFlow.getValue().get(conversationId);
    }

    private final PipUi pipFor(PipUi old, ExchangeStatus before, Exchange ex) {
        boolean expanded;
        ExchangeStatus status = ex.getStatus();
        if (status instanceof ExchangeStatus.Done) {
            return new PipUi(true, PipMode.Done, false, false, 8, null);
        }
        if ((status instanceof ExchangeStatus.Failed) || (status instanceof ExchangeStatus.Cancelled)) {
            return new PipUi(false, null, false, false, 15, null);
        }
        boolean zNeedsUser$app_release = ChatReduce.INSTANCE.needsUser$app_release(status);
        boolean z = status instanceof ExchangeStatus.NeedsTakeover;
        boolean z2 = before instanceof ExchangeStatus.NeedsTakeover;
        if (!z || z2) {
            expanded = (z || !z2) ? old.getExpanded() : false;
        } else {
            expanded = true;
        }
        return new PipUi(true, zNeedsUser$app_release ? PipMode.NeedsYou : PipMode.Running, expanded, false, 8, null);
    }
}
