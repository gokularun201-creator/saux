package com.wangzan101.mika.task;

import android.graphics.Bitmap;
import com.wangzan101.mika.cap.phone.display.PipInput;
import com.wangzan101.mika.chat.SharedFile;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.chat.GeneratedAudio;
import com.wangzan101.mika.core.chat.GeneratedPhoto;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.takeover.Takeover;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: TaskCenterState.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\b2\u0006\u0010\"\u001a\u00020\u0017J\u000e\u0010#\u001a\u00020$2\u0006\u0010\"\u001a\u00020\u0017J\u0006\u00100\u001a\u00020$R\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000f0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u001d\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u000f0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R%\u0010\u001b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0011R%\u0010\u001f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c0\u0013¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u001a\u0010%\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u000e¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0011R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020,0\u0013¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0015R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000e¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0011R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0013¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0015R\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020&0\u000e¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u0011R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020&0\u0013¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u0015R\u0017\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u000e¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0011R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020:0\u0013¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u0015R\u0019\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u000e¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u0011R\u0019\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0013¢\u0006\b\n\u0000\u001a\u0004\b@\u0010\u0015R\u0019\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u000e¢\u0006\b\n\u0000\u001a\u0004\bB\u0010\u0011R\u001d\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u0011R\u001d\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0\u000f0\u0013¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\u0015R\u001d\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020I0\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010\u0011R\u001d\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020I0\u000f0\u0013¢\u0006\b\n\u0000\u001a\u0004\bL\u0010\u0015R\u001d\u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\u0011R\u001d\u0010P\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0\u000f0\u0013¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010\u0015R\u0019\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u000e¢\u0006\b\n\u0000\u001a\u0004\bS\u0010\u0011R\u0019\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0013¢\u0006\b\n\u0000\u001a\u0004\bU\u0010\u0015R%\u0010V\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00170W0\u000e¢\u0006\b\n\u0000\u001a\u0004\bX\u0010\u0011R%\u0010Y\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00170W0\u0013¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010\u0015R\u001d\u0010[\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\\0\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b]\u0010\u0011R\u001d\u0010^\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\\0\u000f0\u0013¢\u0006\b\n\u0000\u001a\u0004\b_\u0010\u0015R\u001d\u0010`\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020a0\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\bb\u0010\u0011R\u001d\u0010c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020a0\u000f0\u0013¢\u0006\b\n\u0000\u001a\u0004\bd\u0010\u0015R\u001d\u0010e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170f0\u000e¢\u0006\b\n\u0000\u001a\u0004\bg\u0010\u0011R\u001d\u0010h\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170f0\u0013¢\u0006\b\n\u0000\u001a\u0004\bi\u0010\u0015R\u0019\u0010j\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010k0\u000e¢\u0006\b\n\u0000\u001a\u0004\bl\u0010\u0011R\u0019\u0010m\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010k0\u0013¢\u0006\b\n\u0000\u001a\u0004\bn\u0010\u0015R\u0019\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010p0\u000e¢\u0006\b\n\u0000\u001a\u0004\bq\u0010\u0011R\u0019\u0010r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010p0\u0013¢\u0006\b\n\u0000\u001a\u0004\bs\u0010\u0015R\u0017\u0010t\u001a\b\u0012\u0004\u0012\u00020&0\u000e¢\u0006\b\n\u0000\u001a\u0004\bu\u0010\u0011R\u0017\u0010v\u001a\b\u0012\u0004\u0012\u00020&0\u0013¢\u0006\b\n\u0000\u001a\u0004\bw\u0010\u0015¨\u0006x"}, d2 = {"Lcom/wangzan101/mika/task/TaskCenterState;", "", "<init>", "()V", "shownLock", "getShownLock", "()Ljava/lang/Object;", "shownRun", "Lcom/wangzan101/mika/task/TaskRun;", "getShownRun", "()Lcom/wangzan101/mika/task/TaskRun;", "setShownRun", "(Lcom/wangzan101/mika/task/TaskRun;)V", "_runs", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "get_runs", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "runs", "Lkotlinx/coroutines/flow/StateFlow;", "getRuns", "()Lkotlinx/coroutines/flow/StateFlow;", "_activeConversations", "", "get_activeConversations", "activeConversations", "getActiveConversations", "_shownTask", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/agent/TaskState;", "get_shownTask", "shownTask", "getShownTask", "run", TerminalActivity.EXTRA_CONVERSATION, "show", "", "secondDisplayFailed", "", "getSecondDisplayFailed", "()Z", "setSecondDisplayFailed", "(Z)V", "_parallelLimit", "Lcom/wangzan101/mika/task/ParallelLimit;", "get_parallelLimit", "parallelLimit", "getParallelLimit", "markSecondDisplayFailed", "_state", "get_state", "state", "getState", "_busy", "get_busy", "busy", "getBusy", "_takeoverStage", "Lcom/wangzan101/mika/takeover/Takeover$Stage;", "get_takeoverStage", "takeoverStage", "getTakeoverStage", "_conversationId", "get_conversationId", "getConversationId", "_runId", "get_runId", "_sharedFiles", "Lcom/wangzan101/mika/chat/SharedFile;", "get_sharedFiles", "sharedFiles", "getSharedFiles", "_audios", "Lcom/wangzan101/mika/core/chat/GeneratedAudio;", "get_audios", "audios", "getAudios", "_photos", "Lcom/wangzan101/mika/core/chat/GeneratedPhoto;", "get_photos", "photos", "getPhotos", "_endedRunId", "get_endedRunId", "endedRunId", "getEndedRunId", "_endedRunIds", "", "get_endedRunIds", "endedRunIds", "getEndedRunIds", "_activities", "Lcom/wangzan101/mika/core/run/record/RunEvent$Activity;", "get_activities", "activities", "getActivities", "_steers", "Lcom/wangzan101/mika/task/SteerNote;", "get_steers", "steers", "getSteers", "_summarizing", "", "get_summarizing", "summarizing", "getSummarizing", "_frames", "Landroid/graphics/Bitmap;", "get_frames", "frames", "getFrames", "_pipInput", "Lcom/wangzan101/mika/cap/phone/display/PipInput;", "get_pipInput", "pipInput", "getPipInput", "_pipSoundOn", "get_pipSoundOn", "pipSoundOn", "getPipSoundOn", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TaskCenterState {
    public static final int $stable = 8;
    private final MutableStateFlow<List<String>> _activeConversations;
    private final MutableStateFlow<List<RunEvent.Activity>> _activities;
    private final MutableStateFlow<List<GeneratedAudio>> _audios;
    private final MutableStateFlow<Boolean> _busy;
    private final MutableStateFlow<String> _conversationId;
    private final MutableStateFlow<String> _endedRunId;
    private final MutableStateFlow<Map<String, String>> _endedRunIds;
    private final MutableStateFlow<Bitmap> _frames;
    private final MutableStateFlow<ParallelLimit> _parallelLimit;
    private final MutableStateFlow<List<GeneratedPhoto>> _photos;
    private final MutableStateFlow<PipInput> _pipInput;
    private final MutableStateFlow<Boolean> _pipSoundOn;
    private final MutableStateFlow<String> _runId;
    private final MutableStateFlow<List<TaskRun>> _runs;
    private final MutableStateFlow<List<SharedFile>> _sharedFiles;
    private final MutableStateFlow<Pair<String, TaskState>> _shownTask;
    private final MutableStateFlow<TaskState> _state;
    private final MutableStateFlow<List<SteerNote>> _steers;
    private final MutableStateFlow<Set<String>> _summarizing;
    private final MutableStateFlow<Takeover.Stage> _takeoverStage;
    private final StateFlow<List<String>> activeConversations;
    private final StateFlow<List<RunEvent.Activity>> activities;
    private final StateFlow<List<GeneratedAudio>> audios;
    private final StateFlow<Boolean> busy;
    private final StateFlow<String> conversationId;
    private final StateFlow<String> endedRunId;
    private final StateFlow<Map<String, String>> endedRunIds;
    private final StateFlow<Bitmap> frames;
    private final StateFlow<ParallelLimit> parallelLimit;
    private final StateFlow<List<GeneratedPhoto>> photos;
    private final StateFlow<PipInput> pipInput;
    private final StateFlow<Boolean> pipSoundOn;
    private final StateFlow<List<TaskRun>> runs;
    private volatile boolean secondDisplayFailed;
    private final StateFlow<List<SharedFile>> sharedFiles;
    private final Object shownLock = new Object();
    private volatile TaskRun shownRun;
    private final StateFlow<Pair<String, TaskState>> shownTask;
    private final StateFlow<TaskState> state;
    private final StateFlow<List<SteerNote>> steers;
    private final StateFlow<Set<String>> summarizing;
    private final StateFlow<Takeover.Stage> takeoverStage;

    public TaskCenterState() {
        MutableStateFlow<List<TaskRun>> MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._runs = MutableStateFlow;
        this.runs = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<List<String>> MutableStateFlow2 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._activeConversations = MutableStateFlow2;
        this.activeConversations = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow<Pair<String, TaskState>> MutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this._shownTask = MutableStateFlow3;
        this.shownTask = FlowKt.asStateFlow(MutableStateFlow3);
        MutableStateFlow<ParallelLimit> MutableStateFlow4 = StateFlowKt.MutableStateFlow(new ParallelLimit(1, null));
        this._parallelLimit = MutableStateFlow4;
        this.parallelLimit = FlowKt.asStateFlow(MutableStateFlow4);
        MutableStateFlow<TaskState> MutableStateFlow5 = StateFlowKt.MutableStateFlow(TaskState.Idle.INSTANCE);
        this._state = MutableStateFlow5;
        this.state = FlowKt.asStateFlow(MutableStateFlow5);
        MutableStateFlow<Boolean> MutableStateFlow6 = StateFlowKt.MutableStateFlow(false);
        this._busy = MutableStateFlow6;
        this.busy = FlowKt.asStateFlow(MutableStateFlow6);
        MutableStateFlow<Takeover.Stage> MutableStateFlow7 = StateFlowKt.MutableStateFlow(Takeover.Stage.None);
        this._takeoverStage = MutableStateFlow7;
        this.takeoverStage = FlowKt.asStateFlow(MutableStateFlow7);
        MutableStateFlow<String> MutableStateFlow8 = StateFlowKt.MutableStateFlow(null);
        this._conversationId = MutableStateFlow8;
        this.conversationId = FlowKt.asStateFlow(MutableStateFlow8);
        this._runId = StateFlowKt.MutableStateFlow(null);
        MutableStateFlow<List<SharedFile>> MutableStateFlow9 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._sharedFiles = MutableStateFlow9;
        this.sharedFiles = FlowKt.asStateFlow(MutableStateFlow9);
        MutableStateFlow<List<GeneratedAudio>> MutableStateFlow10 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._audios = MutableStateFlow10;
        this.audios = FlowKt.asStateFlow(MutableStateFlow10);
        MutableStateFlow<List<GeneratedPhoto>> MutableStateFlow11 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._photos = MutableStateFlow11;
        this.photos = FlowKt.asStateFlow(MutableStateFlow11);
        MutableStateFlow<String> MutableStateFlow12 = StateFlowKt.MutableStateFlow(null);
        this._endedRunId = MutableStateFlow12;
        this.endedRunId = FlowKt.asStateFlow(MutableStateFlow12);
        MutableStateFlow<Map<String, String>> MutableStateFlow13 = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
        this._endedRunIds = MutableStateFlow13;
        this.endedRunIds = FlowKt.asStateFlow(MutableStateFlow13);
        MutableStateFlow<List<RunEvent.Activity>> MutableStateFlow14 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._activities = MutableStateFlow14;
        this.activities = FlowKt.asStateFlow(MutableStateFlow14);
        MutableStateFlow<List<SteerNote>> MutableStateFlow15 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._steers = MutableStateFlow15;
        this.steers = FlowKt.asStateFlow(MutableStateFlow15);
        MutableStateFlow<Set<String>> MutableStateFlow16 = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
        this._summarizing = MutableStateFlow16;
        this.summarizing = FlowKt.asStateFlow(MutableStateFlow16);
        MutableStateFlow<Bitmap> MutableStateFlow17 = StateFlowKt.MutableStateFlow(null);
        this._frames = MutableStateFlow17;
        this.frames = FlowKt.asStateFlow(MutableStateFlow17);
        MutableStateFlow<PipInput> MutableStateFlow18 = StateFlowKt.MutableStateFlow(null);
        this._pipInput = MutableStateFlow18;
        this.pipInput = FlowKt.asStateFlow(MutableStateFlow18);
        MutableStateFlow<Boolean> MutableStateFlow19 = StateFlowKt.MutableStateFlow(false);
        this._pipSoundOn = MutableStateFlow19;
        this.pipSoundOn = FlowKt.asStateFlow(MutableStateFlow19);
    }

    public final Object getShownLock() {
        return this.shownLock;
    }

    public final TaskRun getShownRun() {
        return this.shownRun;
    }

    public final void setShownRun(TaskRun taskRun) {
        this.shownRun = taskRun;
    }

    public final MutableStateFlow<List<TaskRun>> get_runs() {
        return this._runs;
    }

    public final StateFlow<List<TaskRun>> getRuns() {
        return this.runs;
    }

    public final MutableStateFlow<List<String>> get_activeConversations() {
        return this._activeConversations;
    }

    public final StateFlow<List<String>> getActiveConversations() {
        return this.activeConversations;
    }

    public final MutableStateFlow<Pair<String, TaskState>> get_shownTask() {
        return this._shownTask;
    }

    public final StateFlow<Pair<String, TaskState>> getShownTask() {
        return this.shownTask;
    }

    public final TaskRun run(String conversationId) {
        Object next;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Iterator<T> it = this._runs.getValue().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((TaskRun) next).getConversationId(), conversationId)) {
                return (TaskRun) next;
            }
        }
        next = null;
        return (TaskRun) next;
    }

    public final void show(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        TaskRun taskRunRun = run(conversationId);
        if (taskRunRun != null) {
            taskRunRun.show();
        }
    }

    public final boolean getSecondDisplayFailed() {
        return this.secondDisplayFailed;
    }

    public final void setSecondDisplayFailed(boolean z) {
        this.secondDisplayFailed = z;
    }

    public final MutableStateFlow<ParallelLimit> get_parallelLimit() {
        return this._parallelLimit;
    }

    public final StateFlow<ParallelLimit> getParallelLimit() {
        return this.parallelLimit;
    }

    public final void markSecondDisplayFailed() {
        this.secondDisplayFailed = true;
        this._parallelLimit.setValue(new ParallelLimit(1, ParallelCapability.INSTANCE.getSECOND_DISPLAY_FAILED()));
    }

    public final MutableStateFlow<TaskState> get_state() {
        return this._state;
    }

    public final StateFlow<TaskState> getState() {
        return this.state;
    }

    public final MutableStateFlow<Boolean> get_busy() {
        return this._busy;
    }

    public final StateFlow<Boolean> getBusy() {
        return this.busy;
    }

    public final MutableStateFlow<Takeover.Stage> get_takeoverStage() {
        return this._takeoverStage;
    }

    public final StateFlow<Takeover.Stage> getTakeoverStage() {
        return this.takeoverStage;
    }

    public final MutableStateFlow<String> get_conversationId() {
        return this._conversationId;
    }

    public final StateFlow<String> getConversationId() {
        return this.conversationId;
    }

    public final MutableStateFlow<String> get_runId() {
        return this._runId;
    }

    public final MutableStateFlow<List<SharedFile>> get_sharedFiles() {
        return this._sharedFiles;
    }

    public final StateFlow<List<SharedFile>> getSharedFiles() {
        return this.sharedFiles;
    }

    public final MutableStateFlow<List<GeneratedAudio>> get_audios() {
        return this._audios;
    }

    public final StateFlow<List<GeneratedAudio>> getAudios() {
        return this.audios;
    }

    public final MutableStateFlow<List<GeneratedPhoto>> get_photos() {
        return this._photos;
    }

    public final StateFlow<List<GeneratedPhoto>> getPhotos() {
        return this.photos;
    }

    public final MutableStateFlow<String> get_endedRunId() {
        return this._endedRunId;
    }

    public final StateFlow<String> getEndedRunId() {
        return this.endedRunId;
    }

    public final MutableStateFlow<Map<String, String>> get_endedRunIds() {
        return this._endedRunIds;
    }

    public final StateFlow<Map<String, String>> getEndedRunIds() {
        return this.endedRunIds;
    }

    public final MutableStateFlow<List<RunEvent.Activity>> get_activities() {
        return this._activities;
    }

    public final StateFlow<List<RunEvent.Activity>> getActivities() {
        return this.activities;
    }

    public final MutableStateFlow<List<SteerNote>> get_steers() {
        return this._steers;
    }

    public final StateFlow<List<SteerNote>> getSteers() {
        return this.steers;
    }

    public final MutableStateFlow<Set<String>> get_summarizing() {
        return this._summarizing;
    }

    public final StateFlow<Set<String>> getSummarizing() {
        return this.summarizing;
    }

    public final MutableStateFlow<Bitmap> get_frames() {
        return this._frames;
    }

    public final StateFlow<Bitmap> getFrames() {
        return this.frames;
    }

    public final MutableStateFlow<PipInput> get_pipInput() {
        return this._pipInput;
    }

    public final StateFlow<PipInput> getPipInput() {
        return this.pipInput;
    }

    public final MutableStateFlow<Boolean> get_pipSoundOn() {
        return this._pipSoundOn;
    }

    public final StateFlow<Boolean> getPipSoundOn() {
        return this.pipSoundOn;
    }
}
