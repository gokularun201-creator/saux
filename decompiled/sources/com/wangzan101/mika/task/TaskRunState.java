package com.wangzan101.mika.task;

import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.cap.phone.display.PipInput;
import com.wangzan101.mika.chat.SharedFile;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.cap.image.SavedImage;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.chat.GeneratedAudio;
import com.wangzan101.mika.core.chat.GeneratedPhoto;
import com.wangzan101.mika.core.model.SavedAudio;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.takeover.Takeover;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.AbstractList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: TaskRunState.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0002\u0082\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010i\u001a\u00020j2\u0006\u0010k\u001a\u00020\u001cH\u0000¢\u0006\u0002\blJ\r\u0010m\u001a\u00020jH\u0000¢\u0006\u0002\bnJ\u000f\u0010o\u001a\u0004\u0018\u00010\u001cH\u0000¢\u0006\u0002\bpJ\u001b\u0010q\u001a\b\u0012\u0004\u0012\u00020,0\u00122\u0006\u0010r\u001a\u000207H\u0000¢\u0006\u0002\bsJ\u000e\u0010t\u001a\u00020j2\u0006\u0010u\u001a\u00020\u0013J\u000e\u0010v\u001a\u00020j2\u0006\u0010w\u001a\u00020\u0016J\u000e\u0010x\u001a\u00020j2\u0006\u0010k\u001a\u00020yJ\u000e\u0010z\u001a\u00020j2\u0006\u0010{\u001a\u00020\u0019J\u000e\u0010|\u001a\u00020j2\u0006\u0010k\u001a\u00020}J\u0006\u0010~\u001a\u00020jJ\b\u0010\u007f\u001a\u0004\u0018\u00010\u0005J\u0012\u0010\u0080\u0001\u001a\u00020\n2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\r\u001a\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000eR\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R$\u0010\u0011\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u000eR\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R$\u0010\u0015\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00120\u000eR\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R$\u0010\u0018\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00120\u000eR\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010R\u001e\u0010\u001b\u001a\f\u0012\u0004\u0012\u00020\u001c0\u000eR\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0010R,\u0010\u001e\u001a\u001a\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001f0\u000eR\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0010R\u001e\u0010!\u001a\f\u0012\u0004\u0012\u00020\"0\u000eR\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0010R \u0010$\u001a\u000e\u0012\u0006\u0012\u0004\u0018\u00010%0\u000eR\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0010R\u001c\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0(X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R$\u0010+\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0\u00120\u000eR\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0010R$\u0010.\u001a\u0012\u0012\u0004\u0012\u00020,0/j\b\u0012\u0004\u0012\u00020,`0X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R$\u00103\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u0002040\u00120\u000eR\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0010R\u001e\u00106\u001a\f\u0012\u0004\u0012\u0002070\u000eR\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u0010R \u00109\u001a\u000e\u0012\u0006\u0012\u0004\u0018\u00010:0\u000eR\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0010R\u001e\u0010<\u001a\f\u0012\u0004\u0012\u00020\n0\u000eR\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u0010R\u001e\u0010>\u001a\f\u0012\u0004\u0012\u00020\n0\u000eR\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u0010R\u001e\u0010@\u001a\f\u0012\u0004\u0012\u00020\n0\u000eR\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u0010R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020\u001c0C¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0019\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050C¢\u0006\b\n\u0000\u001a\u0004\bG\u0010ER\u001d\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120C¢\u0006\b\n\u0000\u001a\u0004\bI\u0010ER\u001d\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00120C¢\u0006\b\n\u0000\u001a\u0004\bK\u0010ER\u001d\u0010L\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00120C¢\u0006\b\n\u0000\u001a\u0004\bM\u0010ER\u0017\u0010N\u001a\b\u0012\u0004\u0012\u00020\"0C¢\u0006\b\n\u0000\u001a\u0004\bO\u0010ER\u0019\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0C¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010ER\u0019\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0C¢\u0006\b\n\u0000\u001a\u0004\bS\u0010ER\u001d\u0010T\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0\u00120C¢\u0006\b\n\u0000\u001a\u0004\bU\u0010ER\u0017\u0010V\u001a\b\u0012\u0004\u0012\u0002070C¢\u0006\b\n\u0000\u001a\u0004\bW\u0010ER\u0019\u0010X\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:0C¢\u0006\b\n\u0000\u001a\u0004\bY\u0010ER\u0017\u0010Z\u001a\b\u0012\u0004\u0012\u00020\n0C¢\u0006\b\n\u0000\u001a\u0004\b[\u0010ER\u0017\u0010\\\u001a\b\u0012\u0004\u0012\u00020\n0C¢\u0006\b\n\u0000\u001a\u0004\b]\u0010ER\u001d\u0010^\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040\u00120C¢\u0006\b\n\u0000\u001a\u0004\b_\u0010ER\"\u0010`\u001a\u0016\u0012\u0012\u0012\u0010\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000eR\u00020\u00000\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010a\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bb\u0010cR\u001a\u0010d\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010f\"\u0004\bg\u0010h¨\u0006\u0083\u0001"}, d2 = {"Lcom/wangzan101/mika/task/TaskRunState;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/task/TaskService;", TerminalActivity.EXTRA_CONVERSATION, "", "env", "Lcom/wangzan101/mika/task/TaskEnvironment;", "shownRef", "Lkotlin/Function0;", "", "<init>", "(Lcom/wangzan101/mika/task/TaskService;Ljava/lang/String;Lcom/wangzan101/mika/task/TaskEnvironment;Lkotlin/jvm/functions/Function0;)V", "_runId", "Lcom/wangzan101/mika/task/TaskRunState$Mirrored;", "get_runId$app_release", "()Lcom/wangzan101/mika/task/TaskRunState$Mirrored;", "_sharedFiles", "", "Lcom/wangzan101/mika/chat/SharedFile;", "get_sharedFiles$app_release", "_audios", "Lcom/wangzan101/mika/core/chat/GeneratedAudio;", "get_audios$app_release", "_photos", "Lcom/wangzan101/mika/core/chat/GeneratedPhoto;", "get_photos$app_release", "_state", "Lcom/wangzan101/mika/core/agent/TaskState;", "get_state$app_release", "_tagged", "Lkotlin/Pair;", "get_tagged$app_release", "_takeoverStage", "Lcom/wangzan101/mika/takeover/Takeover$Stage;", "get_takeoverStage$app_release", "_frames", "Landroid/graphics/Bitmap;", "get_frames$app_release", "_phoneFrames", "Lkotlinx/coroutines/flow/MutableStateFlow;", "get_phoneFrames$app_release", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "_activities", "Lcom/wangzan101/mika/core/run/record/RunEvent$Activity;", "get_activities$app_release", "activityLog", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getActivityLog$app_release", "()Ljava/util/ArrayList;", "_steers", "Lcom/wangzan101/mika/task/SteerNote;", "get_steers$app_release", "_displayId", "", "get_displayId$app_release", "_pipInput", "Lcom/wangzan101/mika/cap/phone/display/PipInput;", "get_pipInput$app_release", "_pipSoundOn", "get_pipSoundOn$app_release", "_appShown", "get_appShown$app_release", "_webOpen", "get_webOpen$app_release", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "runId", "getRunId", "sharedFiles", "getSharedFiles", "audios", "getAudios", "photos", "getPhotos", "takeoverStage", "getTakeoverStage", "frames", "getFrames", "phoneFrames", "getPhoneFrames", "activities", "getActivities", "displayId", "getDisplayId", "pipInput", "getPipInput", "pipSoundOn", "getPipSoundOn", "webOpen", "getWebOpen", "steers", "getSteers", "mirrored", "publishLock", "getPublishLock$app_release", "()Ljava/lang/Object;", "ended", "getEnded$app_release", "()Z", "setEnded$app_release", "(Z)V", "setState", "", "s", "setState$app_release", "copyOut", "copyOut$app_release", "shownState", "shownState$app_release", "logView", "n", "logView$app_release", "addShared", "f", "addAudio", "a", "addSavedAudio", "Lcom/wangzan101/mika/core/model/SavedAudio;", "addPhoto", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "addSaved", "Lcom/wangzan101/mika/core/cap/image/SavedImage;", "clearTakeoverStage", "draftText", "hasStopMaterial", "draft", "Mirrored", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TaskRunState {
    public static final int $stable = 8;
    private final Mirrored<List<RunEvent.Activity>> _activities;
    private final Mirrored<Boolean> _appShown;
    private final Mirrored<List<GeneratedAudio>> _audios;
    private final Mirrored<Integer> _displayId;
    private final Mirrored<Bitmap> _frames;
    private final MutableStateFlow<Bitmap> _phoneFrames;
    private final Mirrored<List<GeneratedPhoto>> _photos;
    private final Mirrored<PipInput> _pipInput;
    private final Mirrored<Boolean> _pipSoundOn;
    private final Mirrored<String> _runId;
    private final Mirrored<List<SharedFile>> _sharedFiles;
    private final Mirrored<TaskState> _state;
    private final Mirrored<List<SteerNote>> _steers;
    private final Mirrored<Pair<String, TaskState>> _tagged;
    private final Mirrored<Takeover.Stage> _takeoverStage;
    private final Mirrored<Boolean> _webOpen;
    private final StateFlow<List<RunEvent.Activity>> activities;
    private final ArrayList<RunEvent.Activity> activityLog;
    private final StateFlow<List<GeneratedAudio>> audios;
    private final String conversationId;
    private final StateFlow<Integer> displayId;
    private boolean ended;
    private final TaskEnvironment env;
    private final StateFlow<Bitmap> frames;
    private final List<Mirrored<? extends Object>> mirrored;
    private final StateFlow<Bitmap> phoneFrames;
    private final StateFlow<List<GeneratedPhoto>> photos;
    private final StateFlow<PipInput> pipInput;
    private final StateFlow<Boolean> pipSoundOn;
    private final Object publishLock;
    private final StateFlow<String> runId;
    private final TaskService service;
    private final StateFlow<List<SharedFile>> sharedFiles;
    private final Function0<Boolean> shownRef;
    private final StateFlow<TaskState> state;
    private final StateFlow<List<SteerNote>> steers;
    private final StateFlow<Takeover.Stage> takeoverStage;
    private final StateFlow<Boolean> webOpen;

    public TaskRunState(TaskService service, String conversationId, TaskEnvironment env, Function0<Boolean> shownRef) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(shownRef, "shownRef");
        this.service = service;
        this.conversationId = conversationId;
        this.env = env;
        this.shownRef = shownRef;
        Mirrored<String> mirrored = new Mirrored<>(this, null, service.getTaskState$app_release().get_runId());
        this._runId = mirrored;
        Mirrored<List<SharedFile>> mirrored2 = new Mirrored<>(this, CollectionsKt.emptyList(), service.getTaskState$app_release().get_sharedFiles());
        this._sharedFiles = mirrored2;
        Mirrored<List<GeneratedAudio>> mirrored3 = new Mirrored<>(this, CollectionsKt.emptyList(), service.getTaskState$app_release().get_audios());
        this._audios = mirrored3;
        Mirrored<List<GeneratedPhoto>> mirrored4 = new Mirrored<>(this, CollectionsKt.emptyList(), service.getTaskState$app_release().get_photos());
        this._photos = mirrored4;
        Mirrored<TaskState> mirrored5 = new Mirrored<>(this, new TaskState.Running(0, TaskService.INSTANCE.getPREPARING$app_release(), null, null, null, null, null, null, 252, null), service.getTaskState$app_release().get_state());
        this._state = mirrored5;
        Mirrored<Pair<String, TaskState>> mirrored6 = new Mirrored<>(this, TuplesKt.to(conversationId, mirrored5.getValue()), service.getTaskState$app_release().get_shownTask());
        this._tagged = mirrored6;
        Mirrored<Takeover.Stage> mirrored7 = new Mirrored<>(this, Takeover.Stage.None, service.getTaskState$app_release().get_takeoverStage());
        this._takeoverStage = mirrored7;
        Mirrored<Bitmap> mirrored8 = new Mirrored<>(this, null, service.getTaskState$app_release().get_frames());
        this._frames = mirrored8;
        MutableStateFlow<Bitmap> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._phoneFrames = MutableStateFlow;
        Mirrored<List<RunEvent.Activity>> mirrored9 = new Mirrored<>(this, CollectionsKt.emptyList(), service.getTaskState$app_release().get_activities());
        this._activities = mirrored9;
        this.activityLog = new ArrayList<>();
        Mirrored<List<SteerNote>> mirrored10 = new Mirrored<>(this, CollectionsKt.emptyList(), service.getTaskState$app_release().get_steers());
        this._steers = mirrored10;
        Mirrored<Integer> mirrored11 = new Mirrored<>(this, -1, env.getAgentDisplayId());
        this._displayId = mirrored11;
        Mirrored<PipInput> mirrored12 = new Mirrored<>(this, null, service.getTaskState$app_release().get_pipInput());
        this._pipInput = mirrored12;
        Mirrored<Boolean> mirrored13 = new Mirrored<>(this, false, service.getTaskState$app_release().get_pipSoundOn());
        this._pipSoundOn = mirrored13;
        Mirrored<Boolean> mirrored14 = new Mirrored<>(this, false, env.getAgentAppShown());
        this._appShown = mirrored14;
        Mirrored<Boolean> mirrored15 = new Mirrored<>(this, false, env.getWebScreenOpen());
        this._webOpen = mirrored15;
        this.state = mirrored5.getFlow();
        this.runId = mirrored.getFlow();
        this.sharedFiles = mirrored2.getFlow();
        this.audios = mirrored3.getFlow();
        this.photos = mirrored4.getFlow();
        this.takeoverStage = mirrored7.getFlow();
        this.frames = mirrored8.getFlow();
        this.phoneFrames = FlowKt.asStateFlow(MutableStateFlow);
        this.activities = mirrored9.getFlow();
        this.displayId = mirrored11.getFlow();
        this.pipInput = mirrored12.getFlow();
        this.pipSoundOn = mirrored13.getFlow();
        this.webOpen = mirrored15.getFlow();
        this.steers = mirrored10.getFlow();
        this.mirrored = CollectionsKt.listOf((Object[]) new Mirrored[]{mirrored, mirrored2, mirrored3, mirrored4, mirrored6, mirrored5, mirrored7, mirrored8, mirrored11, mirrored12, mirrored13, mirrored14, mirrored15, mirrored9, mirrored10});
        this.publishLock = new Object();
    }

    /* JADX INFO: compiled from: TaskRunState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\b\u0080\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0013\u001a\u00020\u0014R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR$\u0010\u000e\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u00008F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/task/TaskRunState$Mirrored;", ExifInterface.GPS_DIRECTION_TRUE, "", "initial", "shown", "Lkotlinx/coroutines/flow/MutableStateFlow;", "<init>", "(Lcom/wangzan101/mika/task/TaskRunState;Ljava/lang/Object;Lkotlinx/coroutines/flow/MutableStateFlow;)V", "own", "flow", "Lkotlinx/coroutines/flow/StateFlow;", "getFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "v", "value", "getValue", "()Ljava/lang/Object;", "setValue", "(Ljava/lang/Object;)V", "copyOut", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class Mirrored<T> {
        private final StateFlow<T> flow;
        private final MutableStateFlow<T> own;
        private final MutableStateFlow<T> shown;
        final /* synthetic */ TaskRunState this$0;

        public Mirrored(TaskRunState taskRunState, T t, MutableStateFlow<T> shown) {
            Intrinsics.checkNotNullParameter(shown, "shown");
            this.this$0 = taskRunState;
            this.shown = shown;
            MutableStateFlow<T> MutableStateFlow = StateFlowKt.MutableStateFlow(t);
            this.own = MutableStateFlow;
            this.flow = FlowKt.asStateFlow(MutableStateFlow);
        }

        public final StateFlow<T> getFlow() {
            return this.flow;
        }

        public final T getValue() {
            return this.own.getValue();
        }

        public final void setValue(T t) {
            Object shownLock = this.this$0.service.getTaskState$app_release().getShownLock();
            TaskRunState taskRunState = this.this$0;
            synchronized (shownLock) {
                this.own.setValue(t);
                if (((Boolean) taskRunState.shownRef.invoke()).booleanValue()) {
                    this.shown.setValue(t);
                }
                Unit unit = Unit.INSTANCE;
            }
        }

        public final void copyOut() {
            this.shown.setValue(this.own.getValue());
        }
    }

    public final Mirrored<String> get_runId$app_release() {
        return this._runId;
    }

    public final Mirrored<List<SharedFile>> get_sharedFiles$app_release() {
        return this._sharedFiles;
    }

    public final Mirrored<List<GeneratedAudio>> get_audios$app_release() {
        return this._audios;
    }

    public final Mirrored<List<GeneratedPhoto>> get_photos$app_release() {
        return this._photos;
    }

    public final Mirrored<TaskState> get_state$app_release() {
        return this._state;
    }

    public final Mirrored<Pair<String, TaskState>> get_tagged$app_release() {
        return this._tagged;
    }

    public final Mirrored<Takeover.Stage> get_takeoverStage$app_release() {
        return this._takeoverStage;
    }

    public final Mirrored<Bitmap> get_frames$app_release() {
        return this._frames;
    }

    public final MutableStateFlow<Bitmap> get_phoneFrames$app_release() {
        return this._phoneFrames;
    }

    public final Mirrored<List<RunEvent.Activity>> get_activities$app_release() {
        return this._activities;
    }

    public final ArrayList<RunEvent.Activity> getActivityLog$app_release() {
        return this.activityLog;
    }

    public final Mirrored<List<SteerNote>> get_steers$app_release() {
        return this._steers;
    }

    public final Mirrored<Integer> get_displayId$app_release() {
        return this._displayId;
    }

    public final Mirrored<PipInput> get_pipInput$app_release() {
        return this._pipInput;
    }

    public final Mirrored<Boolean> get_pipSoundOn$app_release() {
        return this._pipSoundOn;
    }

    public final Mirrored<Boolean> get_appShown$app_release() {
        return this._appShown;
    }

    public final Mirrored<Boolean> get_webOpen$app_release() {
        return this._webOpen;
    }

    public final StateFlow<TaskState> getState() {
        return this.state;
    }

    public final StateFlow<String> getRunId() {
        return this.runId;
    }

    public final StateFlow<List<SharedFile>> getSharedFiles() {
        return this.sharedFiles;
    }

    public final StateFlow<List<GeneratedAudio>> getAudios() {
        return this.audios;
    }

    public final StateFlow<List<GeneratedPhoto>> getPhotos() {
        return this.photos;
    }

    public final StateFlow<Takeover.Stage> getTakeoverStage() {
        return this.takeoverStage;
    }

    public final StateFlow<Bitmap> getFrames() {
        return this.frames;
    }

    public final StateFlow<Bitmap> getPhoneFrames() {
        return this.phoneFrames;
    }

    public final StateFlow<List<RunEvent.Activity>> getActivities() {
        return this.activities;
    }

    public final StateFlow<Integer> getDisplayId() {
        return this.displayId;
    }

    public final StateFlow<PipInput> getPipInput() {
        return this.pipInput;
    }

    public final StateFlow<Boolean> getPipSoundOn() {
        return this.pipSoundOn;
    }

    public final StateFlow<Boolean> getWebOpen() {
        return this.webOpen;
    }

    public final StateFlow<List<SteerNote>> getSteers() {
        return this.steers;
    }

    /* JADX INFO: renamed from: getPublishLock$app_release, reason: from getter */
    public final Object getPublishLock() {
        return this.publishLock;
    }

    /* JADX INFO: renamed from: getEnded$app_release, reason: from getter */
    public final boolean getEnded() {
        return this.ended;
    }

    public final void setEnded$app_release(boolean z) {
        this.ended = z;
    }

    public final void setState$app_release(TaskState s) {
        Intrinsics.checkNotNullParameter(s, "s");
        synchronized (this.service.getTaskState$app_release().getShownLock()) {
            this._tagged.setValue(TuplesKt.to(this.conversationId, s));
            this._state.setValue(s);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void copyOut$app_release() {
        synchronized (this.service.getTaskState$app_release().getShownLock()) {
            Iterator<T> it = this.mirrored.iterator();
            while (it.hasNext()) {
                ((Mirrored) it.next()).copyOut();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final TaskState shownState$app_release() {
        TaskState value;
        synchronized (this.publishLock) {
            value = this.ended ? null : this._state.getValue();
        }
        return value;
    }

    public final List<RunEvent.Activity> logView$app_release(final int n) {
        return new AbstractList<RunEvent.Activity>(n, this) { // from class: com.wangzan101.mika.task.TaskRunState$logView$1
            private final int size;
            final /* synthetic */ TaskRunState this$0;

            {
                this.this$0 = this;
                this.size = n;
            }

            public /* bridge */ boolean contains(RunEvent.Activity activity) {
                return super.contains((Object) activity);
            }

            @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
            public final /* bridge */ boolean contains(Object obj) {
                if (obj instanceof RunEvent.Activity) {
                    return contains((RunEvent.Activity) obj);
                }
                return false;
            }

            public /* bridge */ int indexOf(RunEvent.Activity activity) {
                return super.indexOf((Object) activity);
            }

            @Override // kotlin.collections.AbstractList, java.util.List
            public final /* bridge */ int indexOf(Object obj) {
                if (obj instanceof RunEvent.Activity) {
                    return indexOf((RunEvent.Activity) obj);
                }
                return -1;
            }

            public /* bridge */ int lastIndexOf(RunEvent.Activity activity) {
                return super.lastIndexOf((Object) activity);
            }

            @Override // kotlin.collections.AbstractList, java.util.List
            public final /* bridge */ int lastIndexOf(Object obj) {
                if (obj instanceof RunEvent.Activity) {
                    return lastIndexOf((RunEvent.Activity) obj);
                }
                return -1;
            }

            @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
            public int getSize() {
                return this.size;
            }

            @Override // kotlin.collections.AbstractList, java.util.List
            public RunEvent.Activity get(int index) {
                RunEvent.Activity activity;
                ArrayList<RunEvent.Activity> activityLog$app_release = this.this$0.getActivityLog$app_release();
                TaskRunState taskRunState = this.this$0;
                synchronized (activityLog$app_release) {
                    activity = taskRunState.getActivityLog$app_release().get(index);
                }
                Intrinsics.checkNotNullExpressionValue(activity, "synchronized(...)");
                return activity;
            }
        };
    }

    public final void addShared(SharedFile f) {
        Intrinsics.checkNotNullParameter(f, "f");
        synchronized (this.service.getTaskState$app_release().getShownLock()) {
            Mirrored<List<SharedFile>> mirrored = this._sharedFiles;
            mirrored.setValue(CollectionsKt.plus((Collection<? extends SharedFile>) mirrored.getValue(), f));
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void addAudio(GeneratedAudio a) {
        Intrinsics.checkNotNullParameter(a, "a");
        synchronized (this.service.getTaskState$app_release().getShownLock()) {
            Mirrored<List<GeneratedAudio>> mirrored = this._audios;
            mirrored.setValue(CollectionsKt.plus((Collection<? extends GeneratedAudio>) mirrored.getValue(), a));
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void addSavedAudio(SavedAudio s) {
        Intrinsics.checkNotNullParameter(s, "s");
        addShared(new SharedFile(StringsKt.substringAfterLast$default(s.getSavedAs(), IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null), s.getBytes(), s.getSavedAs(), s.getUri(), (String) null, 16, (DefaultConstructorMarker) null));
    }

    public final void addPhoto(GeneratedPhoto p) {
        Intrinsics.checkNotNullParameter(p, "p");
        synchronized (this.service.getTaskState$app_release().getShownLock()) {
            Mirrored<List<GeneratedPhoto>> mirrored = this._photos;
            mirrored.setValue(CollectionsKt.plus((Collection<? extends GeneratedPhoto>) mirrored.getValue(), p));
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void addSaved(SavedImage s) {
        Intrinsics.checkNotNullParameter(s, "s");
        addShared(new SharedFile(StringsKt.substringAfterLast$default(s.getSavedAs(), IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null), s.getBytes(), s.getSavedAs(), s.getUri(), (String) null, 16, (DefaultConstructorMarker) null));
    }

    public final void clearTakeoverStage() {
        this._takeoverStage.setValue(Takeover.Stage.None);
    }

    public final String draftText() {
        String preview;
        TaskState value = this._state.getValue();
        TaskState.Running running = value instanceof TaskState.Running ? (TaskState.Running) value : null;
        if (running == null || (preview = running.getPreview()) == null || StringsKt.isBlank(preview)) {
            return null;
        }
        return preview;
    }

    public final boolean hasStopMaterial(String draft) {
        boolean zIsEmpty;
        String str;
        synchronized (this.activityLog) {
            zIsEmpty = this.activityLog.isEmpty();
        }
        return (zIsEmpty && ((str = draft) == null || StringsKt.isBlank(str))) ? false : true;
    }
}
