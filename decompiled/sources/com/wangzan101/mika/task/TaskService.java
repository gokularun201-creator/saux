package com.wangzan101.mika.task;

import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.web.KeptPage;
import com.wangzan101.mika.cap.web.PageKeeper;
import com.wangzan101.mika.chat.WorkspaceResolver;
import com.wangzan101.mika.core.action.ConfirmChoice;
import com.wangzan101.mika.core.agent.FailKind;
import com.wangzan101.mika.core.agent.RunProgress;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.cap.web.KeptPageClose;
import com.wangzan101.mika.core.run.Attendance;
import com.wangzan101.mika.core.run.ChannelInteraction;
import com.wangzan101.mika.core.run.ChannelPeer;
import com.wangzan101.mika.core.run.Delivery;
import com.wangzan101.mika.core.run.Outbox;
import com.wangzan101.mika.core.run.RunId;
import com.wangzan101.mika.core.run.RunOrigin;
import com.wangzan101.mika.core.run.RunProvenance;
import com.wangzan101.mika.core.run.RunStore;
import com.wangzan101.mika.core.run.SendOutcome;
import com.wangzan101.mika.core.screen.uistate.AppWait;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.settings.ui.StatusCopy;
import com.wangzan101.mika.takeover.TakeoverQueue;
import com.wangzan101.mika.ui.MainActivity;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.workflow.WorkflowDispatch;
import com.wangzan101.mika.workflow.WorkflowRuntime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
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
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: TaskService.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u008c\u00012\u00020\u0001:\u0002\u008c\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020\u00142\u0006\u0010C\u001a\u00020DH\u0000¢\u0006\u0002\bEJ+\u0010K\u001a\u00020\r2\u0006\u0010L\u001a\u00020D2\u0006\u0010M\u001a\u00020D2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\r0OH\u0000¢\u0006\u0002\bPJ+\u0010Q\u001a\u00020\r2\u0006\u0010L\u001a\u00020D2\u0006\u0010M\u001a\u00020D2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\r0OH\u0000¢\u0006\u0002\bRJF\u0010S\u001a\u00020T2\u0006\u0010L\u001a\u00020D2\u0006\u0010M\u001a\u00020D2\u0006\u0010U\u001a\u00020V2\u001c\u0010W\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0Y\u0012\u0006\u0012\u0004\u0018\u00010+0XH\u0080@¢\u0006\u0004\bZ\u0010[J!\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020D2\n\b\u0002\u0010_\u001a\u0004\u0018\u00010`H\u0000¢\u0006\u0002\baJ\u0015\u0010f\u001a\u00020\r2\u0006\u0010B\u001a\u00020\u0014H\u0000¢\u0006\u0002\bgJ\r\u0010h\u001a\u00020\rH\u0000¢\u0006\u0002\biJ\r\u0010j\u001a\u00020\rH\u0000¢\u0006\u0002\bkJ\r\u0010y\u001a\u00020AH\u0000¢\u0006\u0002\bzJ\u001d\u0010{\u001a\u0002032\u0006\u0010|\u001a\u0002032\u0006\u0010B\u001a\u00020\u0014H\u0000¢\u0006\u0002\b}J\u0016\u0010~\u001a\u0004\u0018\u00010\u007f2\n\u0010\u0080\u0001\u001a\u0005\u0018\u00010\u0081\u0001H\u0016J\t\u0010\u0082\u0001\u001a\u00020AH\u0016J\u001e\u0010\u0083\u0001\u001a\u0004\u0018\u0001032\b\u0010\u0080\u0001\u001a\u00030\u0081\u0001H\u0000¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J'\u0010\u0086\u0001\u001a\u0002032\n\u0010\u0080\u0001\u001a\u0005\u0018\u00010\u0081\u00012\u0007\u0010\u0087\u0001\u001a\u0002032\u0007\u0010\u0088\u0001\u001a\u000203H\u0016J\u0017\u0010\u0089\u0001\u001a\u00020A2\u0006\u0010B\u001a\u00020\u0014H\u0000¢\u0006\u0003\b\u008a\u0001J\t\u0010\u008b\u0001\u001a\u00020AH\u0016R\u0014\u0010\u0004\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R!\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u001a8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001d\u001a\u00020\u001e8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\u001f\u0010 R\u001b\u0010\"\u001a\u00020\u001e8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0018\u001a\u0004\b#\u0010 R\u001c\u0010%\u001a\u0004\u0018\u00010\u0014X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020+X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020/X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u001a\u00102\u001a\u000203X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0014\u00108\u001a\u0002098@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0014\u0010<\u001a\u00020=8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u001b\u0010F\u001a\u00020G8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010\u0018\u001a\u0004\bH\u0010IR\u0014\u0010b\u001a\u00020c8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bd\u0010eR\u0014\u0010l\u001a\u00020mX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bn\u0010oR\u0014\u0010p\u001a\u00020qX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\br\u0010sR\u001b\u0010t\u001a\u00020u8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bx\u0010\u0018\u001a\u0004\bv\u0010w¨\u0006\u008d\u0001"}, d2 = {"Lcom/wangzan101/mika/task/TaskService;", "Landroid/app/Service;", "<init>", "()V", "taskState", "Lcom/wangzan101/mika/task/TaskCenterState;", "getTaskState$app_release", "()Lcom/wangzan101/mika/task/TaskCenterState;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getScope$app_release", "()Lkotlinx/coroutines/CoroutineScope;", "parallel", "", "getParallel$app_release", "()Z", "setParallel$app_release", "(Z)V", "center", "Lcom/wangzan101/mika/task/TaskCenter;", "Lcom/wangzan101/mika/task/TaskRun;", "getCenter$app_release", "()Lcom/wangzan101/mika/task/TaskCenter;", "center$delegate", "Lkotlin/Lazy;", "outbox", "Lcom/wangzan101/mika/core/run/Outbox;", "getOutbox$app_release", "()Lcom/wangzan101/mika/core/run/Outbox;", "localChannel", "Lcom/wangzan101/mika/task/LocalChannel;", "getLocalChannel$app_release", "()Lcom/wangzan101/mika/task/LocalChannel;", "localChannel$delegate", "scheduledLocalChannel", "getScheduledLocalChannel$app_release", "scheduledLocalChannel$delegate", "foreground", "getForeground$app_release", "()Lcom/wangzan101/mika/task/TaskRun;", "setForeground$app_release", "(Lcom/wangzan101/mika/task/TaskRun;)V", "notifyLock", "", "getNotifyLock$app_release", "()Ljava/lang/Object;", "workflowStarts", "Ljava/util/concurrent/atomic/AtomicInteger;", "getWorkflowStarts$app_release", "()Ljava/util/concurrent/atomic/AtomicInteger;", "lastStartId", "", "getLastStartId$app_release", "()I", "setLastStartId$app_release", "(I)V", "clipLock", "Ljava/util/concurrent/locks/ReentrantLock;", "getClipLock$app_release", "()Ljava/util/concurrent/locks/ReentrantLock;", "takeoverQueue", "Lcom/wangzan101/mika/takeover/TakeoverQueue;", "getTakeoverQueue$app_release", "()Lcom/wangzan101/mika/takeover/TakeoverQueue;", "rememberRecord", "", "run", "recordId", "", "rememberRecord$app_release", "wakeLock", "Lcom/wangzan101/mika/task/SharedWakeLock;", "getWakeLock$app_release", "()Lcom/wangzan101/mika/task/SharedWakeLock;", "wakeLock$delegate", "reservePackage", "pkg", "runKey", "stillUsed", "Lkotlin/Function0;", "reservePackage$app_release", "packageFree", "packageFree$app_release", "awaitPackage", "Lcom/wangzan101/mika/core/screen/uistate/AppWait;", "timeoutMs", "", "free", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "awaitPackage$app_release", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "interaction", "Lcom/wangzan101/mika/core/run/ChannelInteraction;", "threadId", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/core/run/ChannelPeer;", "interaction$app_release", "keeper", "Lcom/wangzan101/mika/cap/web/PageKeeper;", "getKeeper$app_release", "()Lcom/wangzan101/mika/cap/web/PageKeeper;", "otherRunHasDisplay", "otherRunHasDisplay$app_release", "hasActiveRuns", "hasActiveRuns$app_release", "hasQueuedRuns", "hasQueuedRuns$app_release", "taskRelock", "Lcom/wangzan101/mika/task/TaskRelock;", "getTaskRelock$app_release", "()Lcom/wangzan101/mika/task/TaskRelock;", "relockMutex", "Lkotlinx/coroutines/sync/Mutex;", "getRelockMutex$app_release", "()Lkotlinx/coroutines/sync/Mutex;", "pocketGuard", "Lcom/wangzan101/mika/pocket/PocketGuardManager;", "getPocketGuard$app_release", "()Lcom/wangzan101/mika/pocket/PocketGuardManager;", "pocketGuard$delegate", "publishRuns", "publishRuns$app_release", "id", "base", "id$app_release", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onCreate", "waitKeyOf", "waitKeyOf$app_release", "(Landroid/content/Intent;)Ljava/lang/Integer;", "onStartCommand", "flags", "startId", "refreshNotifications", "refreshNotifications$app_release", "onDestroy", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TaskService extends Service {
    public static final String ACTION_ANSWER = "com.wangzan101.mika.task.ANSWER";
    public static final String ACTION_APPROVE = "com.wangzan101.mika.task.APPROVE";
    public static final String ACTION_CANCEL = "com.wangzan101.mika.task.CANCEL";
    public static final String ACTION_CANCEL_MCP = "com.wangzan101.mika.task.CANCEL_MCP";
    public static final String ACTION_CLOSE_KEPT_PAGE = "com.wangzan101.mika.task.CLOSE_KEPT_PAGE";
    public static final String ACTION_DECLINE = "com.wangzan101.mika.task.DECLINE";
    public static final String ACTION_DRAIN_FOLLOWUPS = "com.wangzan101.mika.task.DRAIN_FOLLOWUPS";
    public static final String ACTION_ENQUEUE_FOLLOWUP = "com.wangzan101.mika.task.ENQUEUE_FOLLOWUP";
    public static final String ACTION_FINISHED_MYSELF = "com.wangzan101.mika.task.FINISHED_MYSELF";
    public static final String ACTION_HAND_BACK = "com.wangzan101.mika.task.HAND_BACK";
    public static final String ACTION_PUT_ASIDE = "com.wangzan101.mika.task.PUT_ASIDE";
    public static final String ACTION_RESUME = "com.wangzan101.mika.task.RESUME";
    public static final String ACTION_SKIP = "com.wangzan101.mika.task.SKIP";
    public static final String ACTION_START = "com.wangzan101.mika.task.START";
    public static final String ACTION_START_CHANNEL = "com.wangzan101.mika.task.START_CHANNEL";
    public static final String ACTION_START_MCP = "com.wangzan101.mika.task.START_MCP";
    public static final String ACTION_START_TRIGGER = "com.wangzan101.mika.task.START_TRIGGER";
    public static final String ACTION_START_WORKFLOW = "com.wangzan101.mika.task.START_WORKFLOW";
    public static final String ACTION_TAKE_OVER = "com.wangzan101.mika.task.TAKE_OVER";
    public static final long CONFIRM_TIMEOUT_MS = 900000;
    public static final String EXTRA_ANSWER = "answer";
    public static final String EXTRA_ATTENDANCE = "attendance";
    public static final String EXTRA_BRIEF = "brief";
    public static final String EXTRA_CHANNEL_ID = "channel_id";
    public static final String EXTRA_CHANNEL_MESSAGE_ID = "channel_message_id";
    public static final String EXTRA_CONVERSATION = "conversation";
    public static final String EXTRA_GOAL = "goal";
    public static final String EXTRA_MCP_ID = "mcp_id";
    public static final String EXTRA_MESSAGE_ID = "message_id";
    public static final String EXTRA_PEER_ID = "peer_id";
    public static final String EXTRA_RUN = "com.wangzan101.mika.task.RUN";
    public static final String EXTRA_SOURCE = "source";
    public static final String EXTRA_TRIGGER_ACTION = "trigger_action";
    public static final String EXTRA_TRIGGER_CONDITION = "trigger_condition";
    public static final String EXTRA_TRIGGER_KEY = "trigger_key";
    public static final String EXTRA_TRIGGER_THREAD = "trigger_thread";
    public static final String EXTRA_WAIT_KEY = "com.wangzan101.mika.task.WAIT_KEY";
    public static final String EXTRA_WORKFLOW_ATTEMPT = "workflow_attempt";
    public static final int FAILURE_STREAK_NOTICE = 3;
    public static final int ID_ATTENTION = 3;
    public static final int ID_KEPT = 4;
    public static final int ID_PROGRESS = 1;
    public static final int ID_RELOCK = 5;
    public static final int ID_RESULT = 2;
    public static final int ID_RESULT_FIRST = 10000;
    public static final long INPUT_TIMEOUT_MINUTES = 15;
    public static final long INPUT_TIMEOUT_MS = 900000;
    public static final String KEY_REPLY = "reply";
    public static final String OLD_CHANNEL_RESULT = "task_result";
    public static final long RELOCK_IDLE_GRACE_MS = 5000;
    public static final long RELOCK_POLL_MS = 100;
    public static final int RELOCK_POLL_TRIES = 20;
    public static final int REQUEST_CLOSE_KEPT = 99;
    public static final int RESULT_IDS = 1000;
    public static final int SLOT_STRIDE = 100;
    public static final String TAG = "MikaTask";
    private volatile TaskRun foreground;
    private volatile int lastStartId;
    private volatile boolean parallel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    public static final String CHANNEL_PROGRESS = "task_progress";
    public static final String CHANNEL_RESULT = "task_result_v2";
    public static final String CHANNEL_ATTENTION = "task_attention";
    private static final Map<String, Integer> CHANNEL_IMPORTANCE = MapsKt.mapOf(TuplesKt.to(CHANNEL_PROGRESS, 2), TuplesKt.to(CHANNEL_RESULT, 4), TuplesKt.to(CHANNEL_ATTENTION, 4));
    private static final AtomicInteger resultCount = new AtomicInteger();
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));

    /* JADX INFO: renamed from: center$delegate, reason: from kotlin metadata */
    private final Lazy center = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.task.TaskService$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TaskService.center_delegate$lambda$5(this.f$0);
        }
    });

    /* JADX INFO: renamed from: localChannel$delegate, reason: from kotlin metadata */
    private final Lazy localChannel = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.task.TaskService$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TaskService.localChannel_delegate$lambda$6(this.f$0);
        }
    });

    /* JADX INFO: renamed from: scheduledLocalChannel$delegate, reason: from kotlin metadata */
    private final Lazy scheduledLocalChannel = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.task.TaskService$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TaskService.scheduledLocalChannel_delegate$lambda$7(this.f$0);
        }
    });
    private final Object notifyLock = new Object();
    private final AtomicInteger workflowStarts = new AtomicInteger();

    /* JADX INFO: renamed from: wakeLock$delegate, reason: from kotlin metadata */
    private final Lazy wakeLock = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.task.TaskService$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TaskService.wakeLock_delegate$lambda$8(this.f$0);
        }
    });
    private final TaskRelock taskRelock = new TaskRelock();
    private final Mutex relockMutex = MutexKt.Mutex$default(false, 1, null);

    /* JADX INFO: renamed from: pocketGuard$delegate, reason: from kotlin metadata */
    private final Lazy pocketGuard = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.task.TaskService$$ExternalSyntheticLambda9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TaskService.pocketGuard_delegate$lambda$10(this.f$0);
        }
    });

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    public final TaskCenterState getTaskState$app_release() {
        Application application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        return ((MikaApp) application).getTaskState();
    }

    /* JADX INFO: renamed from: getScope$app_release, reason: from getter */
    public final CoroutineScope getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: getParallel$app_release, reason: from getter */
    public final boolean getParallel() {
        return this.parallel;
    }

    public final void setParallel$app_release(boolean z) {
        this.parallel = z;
    }

    public final TaskCenter<TaskRun> getCenter$app_release() {
        return (TaskCenter) this.center.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TaskCenter center_delegate$lambda$5(final TaskService taskService) {
        Application application = taskService.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        final MikaApp mikaApp = (MikaApp) application;
        final Function1 function1 = new Function1() { // from class: com.wangzan101.mika.task.TaskService$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskService.center_delegate$lambda$5$lambda$0(mikaApp, (String) obj);
            }
        };
        return new TaskCenter(new TaskService$center$2$1(taskService), new Function1() { // from class: com.wangzan101.mika.task.TaskService$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskService.center_delegate$lambda$5$lambda$1((TaskRun) obj);
            }
        }, new Function1() { // from class: com.wangzan101.mika.task.TaskService$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskService.center_delegate$lambda$5$lambda$2((TaskRun) obj);
            }
        }, mikaApp.getRunStore(), mikaApp.getResources(), mikaApp.getFollowUpQueue(), new Function1() { // from class: com.wangzan101.mika.task.TaskService$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskService.center_delegate$lambda$5$lambda$3(function1, (TaskRun) obj);
            }
        }, function1, new Function2() { // from class: com.wangzan101.mika.task.TaskService$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TaskService.center_delegate$lambda$5$lambda$4(this.f$0, (String) obj, (String) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String center_delegate$lambda$5$lambda$0(MikaApp mikaApp, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return WorkspaceResolver.INSTANCE.resolveFor(mikaApp, id).getWire();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String center_delegate$lambda$5$lambda$1(TaskRun it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getConversationId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String center_delegate$lambda$5$lambda$2(TaskRun it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String center_delegate$lambda$5$lambda$3(Function1 function1, TaskRun it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (String) function1.invoke(it.getConversationId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TaskRun center_delegate$lambda$5$lambda$4(TaskService taskService, String c, String g) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(g, "g");
        return new TaskRun(c, g, taskService, taskService.scope, TaskQueueOpsKt.freeSlot(taskService), taskService.parallel);
    }

    public final Outbox getOutbox$app_release() {
        Application application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        return ((MikaApp) application).getOutbox();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LocalChannel localChannel_delegate$lambda$6(TaskService taskService) {
        return TaskQueueOpsKt.localDeliveryChannel(taskService, false);
    }

    public final LocalChannel getLocalChannel$app_release() {
        return (LocalChannel) this.localChannel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LocalChannel scheduledLocalChannel_delegate$lambda$7(TaskService taskService) {
        return TaskQueueOpsKt.localDeliveryChannel(taskService, true);
    }

    public final LocalChannel getScheduledLocalChannel$app_release() {
        return (LocalChannel) this.scheduledLocalChannel.getValue();
    }

    /* JADX INFO: renamed from: getForeground$app_release, reason: from getter */
    public final TaskRun getForeground() {
        return this.foreground;
    }

    public final void setForeground$app_release(TaskRun taskRun) {
        this.foreground = taskRun;
    }

    /* JADX INFO: renamed from: getNotifyLock$app_release, reason: from getter */
    public final Object getNotifyLock() {
        return this.notifyLock;
    }

    /* JADX INFO: renamed from: getWorkflowStarts$app_release, reason: from getter */
    public final AtomicInteger getWorkflowStarts() {
        return this.workflowStarts;
    }

    /* JADX INFO: renamed from: getLastStartId$app_release, reason: from getter */
    public final int getLastStartId() {
        return this.lastStartId;
    }

    public final void setLastStartId$app_release(int i) {
        this.lastStartId = i;
    }

    public final ReentrantLock getClipLock$app_release() {
        return getCenter$app_release().getClipLock();
    }

    public final TakeoverQueue getTakeoverQueue$app_release() {
        return getCenter$app_release().getTakeoverQueue();
    }

    public final void rememberRecord$app_release(TaskRun run, String recordId) {
        Intrinsics.checkNotNullParameter(run, "run");
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        getCenter$app_release().markRecord(run, recordId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedWakeLock wakeLock_delegate$lambda$8(TaskService taskService) {
        return new SharedWakeLock(new ScreenWakeLock(taskService));
    }

    public final SharedWakeLock getWakeLock$app_release() {
        return (SharedWakeLock) this.wakeLock.getValue();
    }

    public final boolean reservePackage$app_release(String pkg, String runKey, Function0<Boolean> stillUsed) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(runKey, "runKey");
        Intrinsics.checkNotNullParameter(stillUsed, "stillUsed");
        return getCenter$app_release().reserve(pkg, runKey, stillUsed);
    }

    public final boolean packageFree$app_release(String pkg, String runKey, Function0<Boolean> stillUsed) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(runKey, "runKey");
        Intrinsics.checkNotNullParameter(stillUsed, "stillUsed");
        return getCenter$app_release().appFree(pkg, runKey, stillUsed);
    }

    public final Object awaitPackage$app_release(String str, String str2, long j, Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Continuation<? super AppWait> continuation) {
        return getCenter$app_release().awaitApp(str, str2, j, function1, continuation);
    }

    public static /* synthetic */ ChannelInteraction interaction$app_release$default(TaskService taskService, String str, ChannelPeer channelPeer, int i, Object obj) {
        if ((i & 2) != 0) {
            channelPeer = null;
        }
        return taskService.interaction$app_release(str, channelPeer);
    }

    public final ChannelInteraction interaction$app_release(String threadId, ChannelPeer source) {
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        if (source == null) {
            source = new ChannelPeer("local", "phone-owner", threadId);
        }
        return new ChannelInteraction(getOutbox$app_release(), TaskQueueOpsKt.channelFor$default(this, source, false, 2, null), source);
    }

    public final PageKeeper getKeeper$app_release() {
        Application application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        return ((MikaApp) application).getPageKeeper();
    }

    public final boolean otherRunHasDisplay$app_release(TaskRun run) {
        Intrinsics.checkNotNullParameter(run, "run");
        List<TaskRun> listRunning = getCenter$app_release().running();
        if ((listRunning instanceof Collection) && listRunning.isEmpty()) {
            return false;
        }
        for (TaskRun taskRun : listRunning) {
            if (taskRun != run && taskRun.getDisplayId().getValue().intValue() >= 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean hasActiveRuns$app_release() {
        return !getCenter$app_release().running().isEmpty();
    }

    public final boolean hasQueuedRuns$app_release() {
        return !getCenter$app_release().queued().isEmpty();
    }

    /* JADX INFO: renamed from: getTaskRelock$app_release, reason: from getter */
    public final TaskRelock getTaskRelock() {
        return this.taskRelock;
    }

    /* JADX INFO: renamed from: getRelockMutex$app_release, reason: from getter */
    public final Mutex getRelockMutex() {
        return this.relockMutex;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PocketGuardManager pocketGuard_delegate$lambda$10(TaskService taskService) {
        return new PocketGuardManager(taskService);
    }

    public final PocketGuardManager getPocketGuard$app_release() {
        return (PocketGuardManager) this.pocketGuard.getValue();
    }

    public final void publishRuns$app_release() {
        List<TaskRun> listRuns = getCenter$app_release().runs();
        getPocketGuard$app_release().setTasksActive(!getCenter$app_release().running().isEmpty());
        getTaskState$app_release().get_runs().setValue(listRuns);
        MutableStateFlow<List<String>> mutableStateFlow = getTaskState$app_release().get_activeConversations();
        List<TaskRun> list = listRuns;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((TaskRun) it.next()).getConversationId());
        }
        mutableStateFlow.setValue(arrayList);
    }

    public final int id$app_release(int base, TaskRun run) {
        Intrinsics.checkNotNullParameter(run, "run");
        return base + (run.getSlot() * 100);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        TaskService taskService = this;
        INSTANCE.ensureChannels$app_release(taskService);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3, null);
        if (FeatureFlags.INSTANCE.get(taskService).quitRequested()) {
            return;
        }
        Application application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        RunRecovery runRecovery = ((MikaApp) application).getRunRecovery();
        List<TaskRun> listRuns = getCenter$app_release().runs();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRuns, 10));
        Iterator<T> it = listRuns.iterator();
        while (it.hasNext()) {
            arrayList.add(RunId.m7853boximpl(RunId.m7854constructorimpl(((TaskRun) it.next()).getKey())));
        }
        runRecovery.recover(CollectionsKt.toSet(arrayList));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskService$onCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: TaskService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskService$onCreate$1", f = "TaskService.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TaskService.this.new AnonymousClass1(continuation);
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
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                StateFlow<KeptPage> page = TaskService.this.getKeeper$app_release().getPage();
                final TaskService taskService = TaskService.this;
                this.label = 1;
                if (page.collect(new FlowCollector() { // from class: com.wangzan101.mika.task.TaskService.onCreate.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((KeptPage) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(KeptPage keptPage, Continuation<? super Unit> continuation) {
                        if (keptPage == null && !booleanRef.element) {
                            return Unit.INSTANCE;
                        }
                        booleanRef.element = keptPage != null;
                        TaskRunEndOpsKt.onKeptPage(taskService, keptPage);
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

    public final Integer waitKeyOf$app_release(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Integer numValueOf = Integer.valueOf(intent.getIntExtra(EXTRA_WAIT_KEY, -1));
        if (numValueOf.intValue() >= 0) {
            return numValueOf;
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:124:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:126:0x02be  */
    /* JADX WARN: Code duplicated, block: B:128:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:130:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:131:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:145:0x0306  */
    /* JADX WARN: Code duplicated, block: B:161:0x0356  */
    /* JADX WARN: Code duplicated, block: B:196:0x03e3 A[PHI: r15
  0x03e3: PHI (r15v1 com.wangzan101.mika.task.TaskService) = 
  (r15v0 com.wangzan101.mika.task.TaskService)
  (r15v0 com.wangzan101.mika.task.TaskService)
  (r15v0 com.wangzan101.mika.task.TaskService)
  (r15v0 com.wangzan101.mika.task.TaskService)
  (r15v0 com.wangzan101.mika.task.TaskService)
  (r15v0 com.wangzan101.mika.task.TaskService)
  (r15v0 com.wangzan101.mika.task.TaskService)
  (r15v0 com.wangzan101.mika.task.TaskService)
  (r15v0 com.wangzan101.mika.task.TaskService)
  (r15v0 com.wangzan101.mika.task.TaskService)
  (r15v0 com.wangzan101.mika.task.TaskService)
  (r15v0 com.wangzan101.mika.task.TaskService)
  (r15v0 com.wangzan101.mika.task.TaskService)
  (r15v0 com.wangzan101.mika.task.TaskService)
  (r15v0 com.wangzan101.mika.task.TaskService)
  (r15v0 com.wangzan101.mika.task.TaskService)
  (r15v6 com.wangzan101.mika.task.TaskService)
  (r15v0 com.wangzan101.mika.task.TaskService)
 binds: [B:18:0x004c, B:20:0x005e, B:89:0x01fe, B:84:0x01e9, B:86:0x01ed, B:87:0x01ef, B:79:0x01d4, B:81:0x01d8, B:82:0x01da, B:62:0x0186, B:65:0x018e, B:73:0x01b8, B:77:0x01c9, B:76:0x01c4, B:37:0x00d7, B:34:0x00cd, B:32:0x00bc, B:23:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x012f  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c9  */
    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        TaskRun shownRun;
        TaskService taskService;
        String stringExtra;
        CharSequence charSequence;
        QueuedSource queuedSource;
        String stringExtra2;
        TaskRun taskRun;
        Attendance attendance;
        Integer numValueOf;
        ConfirmChoice confirmChoice;
        TaskService taskService2 = this;
        taskService2.lastStartId = startId;
        if (FeatureFlags.INSTANCE.get(taskService2).quitRequested()) {
            taskService2.stopSelf(startId);
            return 2;
        }
        QueuedSource queuedSource2 = null;
        Attendance attendance2 = null;
        Object obj = null;
        if (intent == null || !intent.hasExtra(EXTRA_RUN)) {
            shownRun = getTaskState$app_release().getShownRun();
        } else {
            String stringExtra3 = intent.getStringExtra(EXTRA_RUN);
            shownRun = stringExtra3 != null ? getCenter$app_release().byKey(stringExtra3) : null;
        }
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            switch (action.hashCode()) {
                case -2045866423:
                    taskService = taskService2;
                    if (action.equals(ACTION_CLOSE_KEPT_PAGE)) {
                        getKeeper$app_release().close(KeptPageClose.User);
                    }
                    break;
                case -1699615458:
                    taskService = taskService2;
                    if (action.equals(ACTION_ANSWER)) {
                        Bundle resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
                        if (resultsFromIntent == null || (charSequence = resultsFromIntent.getCharSequence(KEY_REPLY)) == null || (stringExtra = charSequence.toString()) == null) {
                            stringExtra = intent.getStringExtra(EXTRA_ANSWER);
                        }
                        String str = stringExtra;
                        if (str != null && !StringsKt.isBlank(str) && shownRun != null) {
                            shownRun.answer(StringsKt.trim((CharSequence) str).toString(), new AnonymousClass5(taskService));
                        }
                    }
                    break;
                case -1654531110:
                    taskService = taskService2;
                    if (action.equals(ACTION_CANCEL)) {
                        if (shownRun != null && getCenter$app_release().cancelIfQueued(shownRun)) {
                            TaskQueueOpsKt.cancelQueued(taskService, shownRun);
                        } else if (shownRun != null) {
                            shownRun.cancel();
                        }
                    }
                    break;
                case -1614655517:
                    if (action.equals(ACTION_ENQUEUE_FOLLOWUP)) {
                        String stringExtra4 = intent.getStringExtra(EXTRA_CONVERSATION);
                        String stringExtra5 = intent.getStringExtra(EXTRA_GOAL);
                        String str2 = stringExtra5 != null ? stringExtra5 : "";
                        String stringExtra6 = intent.getStringExtra(EXTRA_MESSAGE_ID);
                        if (stringExtra6 == null) {
                            stringExtra6 = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(stringExtra6, "toString(...)");
                        }
                        for (QueuedSource queuedSource3 : QueuedSource.getEntries()) {
                            if (Intrinsics.areEqual(queuedSource3.name(), intent.getStringExtra(EXTRA_SOURCE))) {
                                queuedSource2 = queuedSource3;
                                queuedSource = queuedSource2;
                                if (queuedSource == null) {
                                    queuedSource = QueuedSource.Explicit;
                                }
                                if (stringExtra4 == null && !StringsKt.isBlank(str2)) {
                                    taskService = this;
                                    TaskQueueOpsKt.queueFollowUp(taskService, stringExtra4, str2, stringExtra6, queuedSource);
                                } else {
                                    taskService = this;
                                }
                                break;
                            }
                        }
                        queuedSource = queuedSource2;
                        if (queuedSource == null) {
                            queuedSource = QueuedSource.Explicit;
                        }
                        if (stringExtra4 == null) {
                            taskService = this;
                        } else {
                            taskService = this;
                        }
                    } else {
                        taskService = this;
                    }
                    break;
                case -1486539433:
                    if (action.equals(ACTION_HAND_BACK) && shownRun != null) {
                        shownRun.handBack(waitKeyOf$app_release(intent));
                    }
                    taskService = this;
                    break;
                case -1221233267:
                    if (action.equals(ACTION_RESUME) && shownRun != null) {
                        shownRun.resume();
                    }
                    taskService = this;
                    break;
                case -1094123059:
                    if (action.equals(ACTION_APPROVE)) {
                        numValueOf = intent.hasExtra(ConfirmationNotifier.EXTRA_REQUEST) ? Integer.valueOf(intent.getIntExtra(ConfirmationNotifier.EXTRA_REQUEST, 0)) : null;
                        if (shownRun != null) {
                            if (Intrinsics.areEqual(intent.getAction(), ACTION_APPROVE)) {
                                confirmChoice = ConfirmChoice.Once;
                            } else {
                                confirmChoice = ConfirmChoice.Deny;
                            }
                            shownRun.confirm(confirmChoice, numValueOf);
                        }
                    }
                    taskService = this;
                    break;
                case -788954520:
                    if (action.equals(ACTION_PUT_ASIDE) && shownRun != null) {
                        shownRun.putAside(waitKeyOf$app_release(intent));
                    }
                    taskService = this;
                    break;
                case -767421306:
                    if (action.equals(ACTION_START_CHANNEL)) {
                        String stringExtra7 = intent.getStringExtra(EXTRA_CHANNEL_ID);
                        if (stringExtra7 == null) {
                            stringExtra7 = "";
                        }
                        String stringExtra8 = intent.getStringExtra(EXTRA_PEER_ID);
                        if (stringExtra8 == null) {
                            stringExtra8 = "";
                        }
                        String stringExtra9 = intent.getStringExtra(EXTRA_CONVERSATION);
                        if (stringExtra9 == null) {
                            stringExtra9 = "";
                        }
                        ChannelPeer channelPeer = new ChannelPeer(stringExtra7, stringExtra8, stringExtra9);
                        String stringExtra10 = intent.getStringExtra(EXTRA_GOAL);
                        if (stringExtra10 == null) {
                            stringExtra10 = "";
                        }
                        TaskLaunchOpsKt.begin(this, stringExtra10, channelPeer.getThreadId(), (6140 & 4) != 0 ? new RunProvenance(null, null, 3, null) : new RunProvenance(RunOrigin.Channel, Attendance.Reachable), (6140 & 8) != 0 ? null : null, (6140 & 16) != 0 ? null : null, (6140 & 32) != 0 ? null : null, (6140 & 64) != 0 ? null : null, (6140 & 128) != 0 ? null : null, (6140 & 256) != 0 ? null : channelPeer, (6140 & 512) != 0 ? null : intent.getStringExtra(EXTRA_CHANNEL_MESSAGE_ID), (6140 & 1024) != 0 ? null : null, (6140 & 2048) != 0 ? null : null, (6140 & 4096) != 0 ? null : null);
                    }
                    taskService = this;
                    break;
                case -702910753:
                    if (action.equals(ACTION_SKIP) && shownRun != null) {
                        shownRun.skip(waitKeyOf$app_release(intent));
                    }
                    taskService = this;
                    break;
                case -315136286:
                    if (action.equals(ACTION_START)) {
                        String stringExtra11 = intent.getStringExtra(EXTRA_GOAL);
                        if (stringExtra11 == null) {
                            stringExtra11 = "";
                        }
                        TaskLaunchOpsKt.begin(this, stringExtra11, intent.getStringExtra(EXTRA_CONVERSATION), (6140 & 4) != 0 ? new RunProvenance(null, null, 3, null) : null, (6140 & 8) != 0 ? null : null, (6140 & 16) != 0 ? null : null, (6140 & 32) != 0 ? null : null, (6140 & 64) != 0 ? null : null, (6140 & 128) != 0 ? null : intent.getStringExtra(EXTRA_MESSAGE_ID), (6140 & 256) != 0 ? null : null, (6140 & 512) != 0 ? null : null, (6140 & 1024) != 0 ? null : null, (6140 & 2048) != 0 ? null : null, (6140 & 4096) != 0 ? null : intent.getStringExtra(EXTRA_BRIEF));
                        taskService = this;
                    } else {
                        taskService = taskService2;
                    }
                    break;
                case -39663572:
                    if (action.equals(ACTION_TAKE_OVER) && shownRun != null) {
                        shownRun.takeOver(waitKeyOf$app_release(intent));
                    }
                    taskService = taskService2;
                    break;
                case 272184837:
                    if (action.equals(ACTION_FINISHED_MYSELF) && shownRun != null) {
                        shownRun.finishedMyself(waitKeyOf$app_release(intent));
                    }
                    taskService = taskService2;
                    break;
                case 522762133:
                    if (action.equals(ACTION_CANCEL_MCP) && (stringExtra2 = intent.getStringExtra(EXTRA_MCP_ID)) != null) {
                        for (Object obj2 : getCenter$app_release().runs()) {
                            if (Intrinsics.areEqual(((TaskRun) obj2).getMcpExternalId(), stringExtra2)) {
                                obj = obj2;
                                taskRun = (TaskRun) obj;
                                if (taskRun != null) {
                                    if (getCenter$app_release().cancelIfQueued(taskRun)) {
                                        TaskQueueOpsKt.cancelQueued(taskService2, taskRun);
                                    } else {
                                        taskRun.cancel();
                                    }
                                }
                            }
                        }
                        taskRun = (TaskRun) obj;
                        if (taskRun != null) {
                            if (getCenter$app_release().cancelIfQueued(taskRun)) {
                                TaskQueueOpsKt.cancelQueued(taskService2, taskRun);
                            } else {
                                taskRun.cancel();
                            }
                        }
                    }
                    taskService = taskService2;
                    break;
                case 582496380:
                    if (action.equals(ACTION_START_WORKFLOW)) {
                        this.workflowStarts.incrementAndGet();
                        TaskLaunchOpsKt.keepForeground(this);
                        BuildersKt__Builders_commonKt.launch$default(this.scope, null, CoroutineStart.UNDISPATCHED, new C17561(intent, null), 1, null);
                    }
                    taskService = this;
                    break;
                case 598834845:
                    if (action.equals(ACTION_START_MCP)) {
                        String stringExtra12 = intent.getStringExtra(EXTRA_MCP_ID);
                        if (stringExtra12 != null) {
                            Application application = getApplication();
                            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                            if (((MikaApp) application).getRemoteTasks().claimStart(stringExtra12)) {
                                String stringExtra13 = intent.getStringExtra(EXTRA_GOAL);
                                if (stringExtra13 == null) {
                                    stringExtra13 = "";
                                }
                                String stringExtra14 = intent.getStringExtra(EXTRA_CONVERSATION);
                                RunOrigin runOrigin = RunOrigin.Mcp;
                                for (Attendance attendance3 : Attendance.getEntries()) {
                                    if (Intrinsics.areEqual(attendance3.name(), intent.getStringExtra(EXTRA_ATTENDANCE))) {
                                        attendance2 = attendance3;
                                        attendance = attendance2;
                                        if (attendance == null) {
                                            attendance = Attendance.Unattended;
                                        }
                                        TaskLaunchOpsKt.begin(this, stringExtra13, stringExtra14, (6140 & 4) != 0 ? new RunProvenance(null, null, 3, null) : new RunProvenance(runOrigin, attendance), (6140 & 8) != 0 ? null : null, (6140 & 16) != 0 ? null : null, (6140 & 32) != 0 ? null : null, (6140 & 64) != 0 ? null : stringExtra12, (6140 & 128) != 0 ? null : null, (6140 & 256) != 0 ? null : null, (6140 & 512) != 0 ? null : null, (6140 & 1024) != 0 ? null : null, (6140 & 2048) != 0 ? null : null, (6140 & 4096) != 0 ? null : null);
                                    }
                                }
                                attendance = attendance2;
                                if (attendance == null) {
                                    attendance = Attendance.Unattended;
                                }
                                TaskLaunchOpsKt.begin(this, stringExtra13, stringExtra14, (6140 & 4) != 0 ? new RunProvenance(null, null, 3, null) : new RunProvenance(runOrigin, attendance), (6140 & 8) != 0 ? null : null, (6140 & 16) != 0 ? null : null, (6140 & 32) != 0 ? null : null, (6140 & 64) != 0 ? null : stringExtra12, (6140 & 128) != 0 ? null : null, (6140 & 256) != 0 ? null : null, (6140 & 512) != 0 ? null : null, (6140 & 1024) != 0 ? null : null, (6140 & 2048) != 0 ? null : null, (6140 & 4096) != 0 ? null : null);
                            }
                        }
                        taskService = this;
                    } else {
                        taskService = taskService2;
                    }
                    break;
                case 1241276790:
                    if (action.equals(ACTION_DECLINE)) {
                        if (intent.hasExtra(ConfirmationNotifier.EXTRA_REQUEST)) {
                        }
                        if (shownRun != null) {
                            if (Intrinsics.areEqual(intent.getAction(), ACTION_APPROVE)) {
                                confirmChoice = ConfirmChoice.Once;
                            } else {
                                confirmChoice = ConfirmChoice.Deny;
                            }
                            shownRun.confirm(confirmChoice, numValueOf);
                        }
                        taskService = this;
                    } else {
                        taskService = taskService2;
                    }
                    break;
                case 1449398464:
                    if (action.equals(ACTION_DRAIN_FOLLOWUPS)) {
                        taskService2 = this;
                        TaskQueueOpsKt.drainReady(taskService2, intent.getStringExtra(EXTRA_CONVERSATION));
                        taskService = taskService2;
                    } else {
                        taskService = this;
                    }
                    break;
                case 1728703803:
                    if (action.equals(ACTION_START_TRIGGER)) {
                        String stringExtra15 = intent.getStringExtra(EXTRA_GOAL);
                        if (stringExtra15 == null) {
                            stringExtra15 = "";
                        }
                        TaskLaunchOpsKt.begin(this, stringExtra15, intent.getStringExtra(EXTRA_CONVERSATION), (6140 & 4) != 0 ? new RunProvenance(null, null, 3, null) : new RunProvenance(RunOrigin.Trigger, Attendance.Unattended), (6140 & 8) != 0 ? null : intent.getStringExtra(EXTRA_TRIGGER_KEY), (6140 & 16) != 0 ? null : intent.getStringExtra(EXTRA_TRIGGER_ACTION), (6140 & 32) != 0 ? null : intent.getStringExtra(EXTRA_TRIGGER_THREAD), (6140 & 64) != 0 ? null : null, (6140 & 128) != 0 ? null : null, (6140 & 256) != 0 ? null : null, (6140 & 512) != 0 ? null : null, (6140 & 1024) != 0 ? null : intent.getStringExtra(EXTRA_TRIGGER_CONDITION), (6140 & 2048) != 0 ? null : null, (6140 & 4096) != 0 ? null : null);
                        taskService = this;
                    } else {
                        taskService = taskService2;
                    }
                    break;
                default:
                    taskService = taskService2;
                    break;
            }
            return 2;
        }
        taskService = taskService2;
        if (taskService.workflowStarts.get() == 0 && !getTaskState$app_release().get_busy().getValue().booleanValue() && getKeeper$app_release().getPage().getValue() == null) {
            taskService.stopSelf(startId);
        }
        return 2;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskService$onStartCommand$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskService$onStartCommand$1", f = "TaskService.kt", i = {0, 0, 1, 1, 2, 2}, l = {197, 203, 204, 213}, m = "invokeSuspend", n = {"workflows", "attemptId", "workflows", "attemptId", "workflows", "attemptId"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    static final class C17561 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Intent $intent;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17561(Intent intent, Continuation<? super C17561> continuation) {
            super(2, continuation);
            this.$intent = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TaskService.this.new C17561(this.$intent, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17561) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x0094 A[Catch: all -> 0x001c, Exception -> 0x0049, CancellationException -> 0x004c, TryCatch #0 {CancellationException -> 0x004c, blocks: (B:15:0x002f, B:19:0x0045, B:31:0x0090, B:33:0x0094, B:35:0x009c, B:38:0x00b9, B:27:0x006e), top: B:72:0x000d, outer: #4 }] */
        /* JADX WARN: Code duplicated, block: B:35:0x009c A[Catch: all -> 0x001c, Exception -> 0x0049, CancellationException -> 0x004c, TryCatch #0 {CancellationException -> 0x004c, blocks: (B:15:0x002f, B:19:0x0045, B:31:0x0090, B:33:0x0094, B:35:0x009c, B:38:0x00b9, B:27:0x006e), top: B:72:0x000d, outer: #4 }] */
        /* JADX WARN: Code duplicated, block: B:37:0x00b8 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:38:0x00b9 A[Catch: all -> 0x001c, Exception -> 0x0049, CancellationException -> 0x004c, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x004c, blocks: (B:15:0x002f, B:19:0x0045, B:31:0x0090, B:33:0x0094, B:35:0x009c, B:38:0x00b9, B:27:0x006e), top: B:72:0x000d, outer: #4 }] */
        /* JADX WARN: Code duplicated, block: B:40:0x00d7 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:43:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:47:0x010a  */
        /* JADX WARN: Code duplicated, block: B:51:0x0131 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:54:0x013e  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int, java.lang.String] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String stringExtra;
            WorkflowRuntime workflowRuntime;
            WorkflowRuntime workflowRuntime2;
            WorkflowDispatch workflowDispatch;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r1 = this.label;
            try {
                try {
                    if (r1 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Application application = TaskService.this.getApplication();
                        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                        WorkflowRuntime workflows = ((MikaApp) application).getWorkflows();
                        stringExtra = this.$intent.getStringExtra(TaskService.EXTRA_WORKFLOW_ATTEMPT);
                        if (stringExtra == null) {
                            stringExtra = "";
                        }
                        try {
                            this.L$0 = workflows;
                            this.L$1 = stringExtra;
                            this.label = 1;
                            Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new TaskService$onStartCommand$1$dispatch$1(workflows, stringExtra, TaskService.this, null), this);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            workflowRuntime2 = workflows;
                            obj = objWithContext;
                            workflowDispatch = (WorkflowDispatch) obj;
                            if (workflowDispatch != null) {
                                if (TaskLaunchOpsKt.teachingBlocks(TaskService.this)) {
                                    this.L$0 = workflowRuntime2;
                                    this.L$1 = stringExtra;
                                    this.label = 2;
                                    if (BuildersKt.withContext(Dispatchers.getIO(), new C02771(workflowRuntime2, stringExtra, null), this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                } else {
                                    this.L$0 = workflowRuntime2;
                                    this.L$1 = stringExtra;
                                    this.label = 3;
                                    if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(TaskService.this, workflowDispatch, null), this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            }
                            if (TaskService.this.getWorkflowStarts().decrementAndGet() == 0) {
                                TaskService taskService = TaskService.this;
                                taskService.stopSelf(taskService.getLastStartId());
                            }
                        } catch (Exception unused) {
                            workflowRuntime = workflows;
                            this.L$0 = null;
                            this.L$1 = null;
                            this.label = 4;
                            if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass3(workflowRuntime, stringExtra, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            if (TaskService.this.getWorkflowStarts().decrementAndGet() == 0) {
                            }
                            return Unit.INSTANCE;
                        }
                    } else {
                        if (r1 == 1) {
                            stringExtra = (String) this.L$1;
                            workflowRuntime2 = (WorkflowRuntime) this.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                workflowDispatch = (WorkflowDispatch) obj;
                                if (workflowDispatch != null) {
                                    if (TaskLaunchOpsKt.teachingBlocks(TaskService.this)) {
                                        this.L$0 = workflowRuntime2;
                                        this.L$1 = stringExtra;
                                        this.label = 2;
                                        if (BuildersKt.withContext(Dispatchers.getIO(), new C02771(workflowRuntime2, stringExtra, null), this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    } else {
                                        this.L$0 = workflowRuntime2;
                                        this.L$1 = stringExtra;
                                        this.label = 3;
                                        if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(TaskService.this, workflowDispatch, null), this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    }
                                }
                                if (TaskService.this.getWorkflowStarts().decrementAndGet() == 0) {
                                    TaskService taskService2 = TaskService.this;
                                    taskService2.stopSelf(taskService2.getLastStartId());
                                }
                            } catch (Exception unused2) {
                                workflowRuntime = workflowRuntime2;
                                this.L$0 = null;
                                this.L$1 = null;
                                this.label = 4;
                                if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass3(workflowRuntime, stringExtra, null), this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                if (TaskService.this.getWorkflowStarts().decrementAndGet() == 0) {
                                }
                                return Unit.INSTANCE;
                            }
                        } else if (r1 == 2 || r1 == 3) {
                            stringExtra = (String) this.L$1;
                            workflowRuntime = (WorkflowRuntime) this.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                if (TaskService.this.getWorkflowStarts().decrementAndGet() == 0 && !TaskService.this.getTaskState$app_release().get_busy().getValue().booleanValue() && TaskService.this.getKeeper$app_release().getPage().getValue() == null) {
                                    TaskService taskService3 = TaskService.this;
                                    taskService3.stopSelf(taskService3.getLastStartId());
                                }
                            } catch (Exception unused3) {
                                this.L$0 = null;
                                this.L$1 = null;
                                this.label = 4;
                                if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass3(workflowRuntime, stringExtra, null), this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                if (TaskService.this.getWorkflowStarts().decrementAndGet() == 0) {
                                }
                                return Unit.INSTANCE;
                            }
                        } else {
                            if (r1 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            if (TaskService.this.getWorkflowStarts().decrementAndGet() == 0 && !TaskService.this.getTaskState$app_release().get_busy().getValue().booleanValue() && TaskService.this.getKeeper$app_release().getPage().getValue() == null) {
                                TaskService taskService4 = TaskService.this;
                                taskService4.stopSelf(taskService4.getLastStartId());
                            }
                        }
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 4;
                        if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass3(workflowRuntime, stringExtra, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (TaskService.this.getWorkflowStarts().decrementAndGet() == 0) {
                            TaskService taskService5 = TaskService.this;
                            taskService5.stopSelf(taskService5.getLastStartId());
                        }
                    }
                    return Unit.INSTANCE;
                } catch (CancellationException e) {
                    Application application2 = TaskService.this.getApplication();
                    Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                    ((MikaApp) application2).workflowInterrupted$app_release(r1);
                    throw e;
                }
            } catch (Throwable th) {
                if (TaskService.this.getWorkflowStarts().decrementAndGet() == 0 && !TaskService.this.getTaskState$app_release().get_busy().getValue().booleanValue() && TaskService.this.getKeeper$app_release().getPage().getValue() == null) {
                    TaskService taskService6 = TaskService.this;
                    taskService6.stopSelf(taskService6.getLastStartId());
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskService$onStartCommand$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: TaskService.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.task.TaskService$onStartCommand$1$1", f = "TaskService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C02771 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $attemptId;
            final /* synthetic */ WorkflowRuntime $workflows;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02771(WorkflowRuntime workflowRuntime, String str, Continuation<? super C02771> continuation) {
                super(2, continuation);
                this.$workflows = workflowRuntime;
                this.$attemptId = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02771(this.$workflows, this.$attemptId, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C02771) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$workflows.complete(this.$attemptId, false, "", "start_failed");
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskService$onStartCommand$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: TaskService.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.task.TaskService$onStartCommand$1$2", f = "TaskService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ WorkflowDispatch $dispatch;
            int label;
            final /* synthetic */ TaskService this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(TaskService taskService, WorkflowDispatch workflowDispatch, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = taskService;
                this.$dispatch = workflowDispatch;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, this.$dispatch, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                TaskService taskService = this.this$0;
                String string = taskService.getString(R.string.workflow_step_prompt, new Object[]{this.$dispatch.getStep().getInstruction(), this.$dispatch.getInput(), this.$dispatch.getPrevious()});
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                TaskLaunchOpsKt.begin(taskService, string, this.$dispatch.getConversationId(), (6140 & 4) != 0 ? new RunProvenance(null, null, 3, null) : null, (6140 & 8) != 0 ? null : null, (6140 & 16) != 0 ? null : null, (6140 & 32) != 0 ? null : null, (6140 & 64) != 0 ? null : null, (6140 & 128) != 0 ? null : null, (6140 & 256) != 0 ? null : null, (6140 & 512) != 0 ? null : null, (6140 & 1024) != 0 ? null : null, (6140 & 2048) != 0 ? null : this.$dispatch.getAttemptId(), (6140 & 4096) != 0 ? null : null);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskService$onStartCommand$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: TaskService.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.task.TaskService$onStartCommand$1$3", f = "TaskService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $attemptId;
            final /* synthetic */ WorkflowRuntime $workflows;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(WorkflowRuntime workflowRuntime, String str, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$workflows = workflowRuntime;
                this.$attemptId = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.$workflows, this.$attemptId, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$workflows.complete(this.$attemptId, false, "", "start_failed");
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskService$onStartCommand$5, reason: invalid class name */
    /* JADX INFO: compiled from: TaskService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass5 extends AdaptedFunctionReference implements Function0<Unit> {
        AnonymousClass5(Object obj) {
            super(0, obj, TaskNotificationsKt.class, "answerTooLate", "answerTooLate(Lcom/wangzan101/mika/task/TaskService;)Z", 9);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TaskNotificationsKt.answerTooLate((TaskService) this.receiver);
        }
    }

    public final void refreshNotifications$app_release(TaskRun run) {
        Intrinsics.checkNotNullParameter(run, "run");
        synchronized (this.notifyLock) {
            TaskState taskStateShownState = run.shownState();
            if (taskStateShownState == null) {
                return;
            }
            if (INSTANCE.isActive$app_release(taskStateShownState) && !getCenter$app_release().isQueued(run)) {
                NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
                notificationManager.notify(id$app_release(1, run), TaskNotificationsKt.progressNotification(this, run, taskStateShownState));
                Notification notificationAttentionNotification = TaskNotificationsKt.attentionNotification(this, run, taskStateShownState);
                if (notificationAttentionNotification != null) {
                    notificationManager.notify(id$app_release(3, run), notificationAttentionNotification);
                } else {
                    notificationManager.cancel(id$app_release(3, run));
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        Object objM9749constructorimpl;
        getPocketGuard$app_release().close();
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        getKeeper$app_release().close(KeptPageClose.AppExit);
        ((NotificationManager) getSystemService(NotificationManager.class)).cancel(4);
        if (!getCenter$app_release().runs().isEmpty()) {
            RunStore.DefaultImpls.interruptUnfinished$default(getCenter$app_release().getStore(), null, 1, null);
            Application application = getApplication();
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
            MikaApp mikaApp = (MikaApp) application;
            Iterator<T> it = getCenter$app_release().runs().iterator();
            while (it.hasNext()) {
                String workflowAttemptId = ((TaskRun) it.next()).getWorkflowAttemptId();
                if (workflowAttemptId != null) {
                    mikaApp.workflowInterrupted$app_release(workflowAttemptId);
                }
            }
            for (TaskRun taskRun : getCenter$app_release().runs()) {
                String mcpExternalId = taskRun.getMcpExternalId();
                if (mcpExternalId != null) {
                    mikaApp.getRemoteTasks().ended(mcpExternalId, new TaskState.Failed(UiTextKt.tr(R.string.task_interrupted, new Object[0]), FailKind.Interrupted, null, 4, null), taskRun.getSteers().getValue(), taskRun.getRunId().getValue(), taskRun.getSharedFiles().getValue());
                }
            }
            Application application2 = getApplication();
            Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
            ((MikaApp) application2).getRunRecovery().settleInterrupted();
            getTaskState$app_release().get_state().setValue(new TaskState.Failed(UiTextKt.tr(R.string.task_interrupted, new Object[0]), FailKind.Interrupted, null, 4, null));
            getTaskState$app_release().get_runs().setValue(CollectionsKt.emptyList());
            getTaskState$app_release().get_activeConversations().setValue(CollectionsKt.emptyList());
            getTaskState$app_release().setShownRun(null);
        }
        getTaskState$app_release().get_busy().setValue(false);
        try {
            Result.Companion companion = Result.INSTANCE;
            TaskService taskService = this;
            TriggerRuntime.INSTANCE.recoverAfterServiceStop(this);
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            Log.w("MikaTask", "could not recover trigger windows after service stop", thM9752exceptionOrNullimpl);
        }
        super.onDestroy();
    }

    /* JADX INFO: compiled from: TaskService.kt */
    @Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b.\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\bJ!\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0002\b\rJ!\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0002\b\u0010J\r\u0010\u0011\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0013J9\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00122\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0002\b\u001cJ\u0015\u0010j\u001a\u00020\u001a2\u0006\u0010k\u001a\u00020lH\u0000¢\u0006\u0002\bmJ\u0016\u0010n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010o\u001a\u00020\fJ:\u0010p\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010q\u001a\u00020\f2\n\b\u0002\u0010r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010s\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010t\u001a\u0004\u0018\u00010\fJE\u0010u\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0w0v2\u0006\u0010q\u001a\u00020\f2\b\u0010r\u001a\u0004\u0018\u00010\f2\b\u0010s\u001a\u0004\u0018\u00010\f2\b\u0010t\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0002\bxJ:\u0010y\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010r\u001a\u00020\f2\u0006\u0010s\u001a\u00020\f2\u0006\u0010z\u001a\u00020\f2\b\b\u0002\u0010{\u001a\u00020|2\b\b\u0002\u0010}\u001a\u00020\u001aJ\u0016\u0010~\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010r\u001a\u00020\fJA\u0010\u007f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010q\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\u0007\u0010\u0080\u0001\u001a\u00020\f2\u000b\b\u0002\u0010\u0081\u0001\u001a\u0004\u0018\u00010\f2\u000b\b\u0002\u0010\u0082\u0001\u001a\u0004\u0018\u00010\fJ)\u0010\u0083\u0001\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0084\u0001\u001a\u00030\u0085\u00012\u0006\u0010s\u001a\u00020\f2\u0006\u0010q\u001a\u00020\fJ3\u0010\u0086\u0001\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010q\u001a\u00020\f2\u0007\u0010\u0087\u0001\u001a\u00020\f2\u0007\u0010\u0088\u0001\u001a\u00020\f2\b\u0010\u0089\u0001\u001a\u00030\u008a\u0001J\u0018\u0010\u008b\u0001\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0007\u0010\u0088\u0001\u001a\u00020\fJ\u001c\u0010\u008c\u0001\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000b\b\u0002\u0010\u008d\u0001\u001a\u0004\u0018\u00010\fJ\u001c\u0010\u008e\u0001\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000b\b\u0002\u0010\u008d\u0001\u001a\u0004\u0018\u00010\fJ/\u0010\u008f\u0001\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000b\b\u0002\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00122\u000b\b\u0002\u0010\u008d\u0001\u001a\u0004\u0018\u00010\f¢\u0006\u0003\u0010\u0091\u0001J/\u0010\u0092\u0001\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000b\b\u0002\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00122\u000b\b\u0002\u0010\u008d\u0001\u001a\u0004\u0018\u00010\f¢\u0006\u0003\u0010\u0091\u0001J/\u0010\u0093\u0001\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000b\b\u0002\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00122\u000b\b\u0002\u0010\u008d\u0001\u001a\u0004\u0018\u00010\f¢\u0006\u0003\u0010\u0091\u0001J/\u0010\u0094\u0001\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000b\b\u0002\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00122\u000b\b\u0002\u0010\u008d\u0001\u001a\u0004\u0018\u00010\f¢\u0006\u0003\u0010\u0091\u0001J/\u0010\u0095\u0001\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000b\b\u0002\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00122\u000b\b\u0002\u0010\u008d\u0001\u001a\u0004\u0018\u00010\f¢\u0006\u0003\u0010\u0091\u0001J$\u0010\u0096\u0001\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010z\u001a\u00020\f2\u000b\b\u0002\u0010\u008d\u0001\u001a\u0004\u0018\u00010\fJ%\u0010\u0097\u0001\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0007\u0010\u0098\u0001\u001a\u00020\u00122\u000b\b\u0002\u0010\u008d\u0001\u001a\u0004\u0018\u00010\fJ%\u0010\u0099\u0001\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0007\u0010\u0098\u0001\u001a\u00020\u00122\u000b\b\u0002\u0010\u008d\u0001\u001a\u0004\u0018\u00010\fJ4\u0010\u009a\u0001\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0007\u0010\u009b\u0001\u001a\u00020\f2\u0007\u0010\u0098\u0001\u001a\u00020\u00122\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0003\b\u009c\u0001J\"\u0010\u009d\u0001\u001a\u00020l2\u0006\u0010\u0006\u001a\u00020\u00072\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0003\b\u009e\u0001J=\u0010\u009f\u0001\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0007\u0010\u009b\u0001\u001a\u00020\f2\u000b\b\u0002\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00122\u000b\b\u0002\u0010\u008d\u0001\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0006\b \u0001\u0010¡\u0001J\u0013\u0010¢\u0001\u001a\u00020\u001a*\u00020lH\u0000¢\u0006\u0003\b£\u0001J8\u0010¤\u0001\u001a\u00030¥\u00012\u0007\u0010¦\u0001\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\u0007\u0010§\u0001\u001a\u00020l2\t\u0010¨\u0001\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0006\b©\u0001\u0010ª\u0001J;\u0010«\u0001\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0w2\u0006\u0010k\u001a\u00020l2\u0016\b\u0002\u0010¬\u0001\u001a\u000f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u00ad\u0001H\u0000¢\u0006\u0003\b®\u0001R\u000e\u0010\u001d\u001a\u00020\u001eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0012X\u0080T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u001eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000R \u0010L\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00120MX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u000e\u0010P\u001a\u00020\u0012X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0012X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0012X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0012X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0012X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u001eX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0012X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u001eX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0012X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0012X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0012X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0012X\u0080T¢\u0006\u0002\n\u0000R\u0014\u0010\\\u001a\u00020]X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b^\u0010_R\u0014\u0010`\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\ba\u0010bR\u000e\u0010c\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000R\u0011\u0010d\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\be\u0010bR\u0014\u0010f\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bg\u0010bR\u0011\u0010h\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bi\u0010b¨\u0006¯\u0001"}, d2 = {"Lcom/wangzan101/mika/task/TaskService$Companion;", "", "<init>", "()V", "ensureChannels", "", "context", "Landroid/content/Context;", "ensureChannels$app_release", "openApp", "Landroid/app/PendingIntent;", "threadId", "", "openApp$app_release", "openAppIntent", "Landroid/content/Intent;", "openAppIntent$app_release", "nextResultId", "", "nextResultId$app_release", "notifyDelivery", "Lcom/wangzan101/mika/core/run/SendOutcome;", "delivery", "Lcom/wangzan101/mika/core/run/Delivery;", "resultId", "scheduled", "", "ownResult", "notifyDelivery$app_release", "INPUT_TIMEOUT_MS", "", "INPUT_TIMEOUT_MINUTES", "ACTION_START", "ACTION_ENQUEUE_FOLLOWUP", "ACTION_DRAIN_FOLLOWUPS", "ACTION_START_TRIGGER", "ACTION_START_WORKFLOW", "EXTRA_WORKFLOW_ATTEMPT", "ACTION_START_MCP", "ACTION_START_CHANNEL", "ACTION_CANCEL_MCP", "ACTION_CANCEL", "ACTION_RESUME", "ACTION_TAKE_OVER", "ACTION_HAND_BACK", "ACTION_FINISHED_MYSELF", "ACTION_SKIP", "ACTION_PUT_ASIDE", "EXTRA_WAIT_KEY", "ACTION_ANSWER", "ACTION_APPROVE", "ACTION_CLOSE_KEPT_PAGE", "ACTION_DECLINE", "FAILURE_STREAK_NOTICE", "EXTRA_GOAL", "EXTRA_MESSAGE_ID", "EXTRA_BRIEF", "EXTRA_SOURCE", "EXTRA_CONVERSATION", "EXTRA_TRIGGER_KEY", "EXTRA_TRIGGER_ACTION", "EXTRA_TRIGGER_THREAD", "EXTRA_TRIGGER_CONDITION", "EXTRA_MCP_ID", "EXTRA_ATTENDANCE", "EXTRA_CHANNEL_ID", "EXTRA_PEER_ID", "EXTRA_CHANNEL_MESSAGE_ID", "EXTRA_ANSWER", "EXTRA_RUN", "CONFIRM_TIMEOUT_MS", "KEY_REPLY", "CHANNEL_ATTENTION", "CHANNEL_PROGRESS", "CHANNEL_RESULT", "OLD_CHANNEL_RESULT", "CHANNEL_IMPORTANCE", "", "getCHANNEL_IMPORTANCE$app_release", "()Ljava/util/Map;", "ID_PROGRESS", "ID_RESULT", "ID_ATTENTION", "ID_KEPT", "ID_RELOCK", "RELOCK_IDLE_GRACE_MS", "RELOCK_POLL_TRIES", "RELOCK_POLL_MS", "REQUEST_CLOSE_KEPT", "SLOT_STRIDE", "ID_RESULT_FIRST", "RESULT_IDS", "resultCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "getResultCount$app_release", "()Ljava/util/concurrent/atomic/AtomicInteger;", "TAKEOVER_QUEUED", "getTAKEOVER_QUEUED$app_release", "()Ljava/lang/String;", "TAG", "TOO_OLD", "getTOO_OLD", "PREPARING", "getPREPARING$app_release", "SHELL_DIED", "getSHELL_DIED", "loopMayPublish", "state", "Lcom/wangzan101/mika/core/agent/TaskState;", "loopMayPublish$app_release", "startWorkflow", "attemptId", RootControl.KEY_START, TaskService.EXTRA_GOAL, TerminalActivity.EXTRA_CONVERSATION, "messageId", TaskService.EXTRA_BRIEF, "startExtras", "", "Lkotlin/Pair;", "startExtras$app_release", "enqueueFollowUp", "text", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/task/QueuedSource;", "startIfIdle", "drainFollowUps", "startTrigger", "windowKey", "checkGoal", "condition", "startChannel", "peer", "Lcom/wangzan101/mika/core/run/ChannelPeer;", "startMcp", TaskService.EXTRA_CONVERSATION, "externalId", TaskService.EXTRA_ATTENDANCE, "Lcom/wangzan101/mika/core/run/Attendance;", "cancelMcp", "cancel", "runKey", "resume", "takeOver", "waitKey", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/String;)V", "handBack", "finishedMyself", "skip", "putAside", TaskService.EXTRA_ANSWER, "approve", "key", "decline", PageDialog.CONFIRM, "action", "confirm$app_release", "stateFor", "stateFor$app_release", "send", "send$app_release", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "isActive", "isActive$app_release", "resultDelivery", "Lcom/wangzan101/mika/core/run/Delivery$Result;", "deliveryId", "end", "failureStreak", "resultDelivery$app_release", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/agent/TaskState;Ljava/lang/Integer;)Lcom/wangzan101/mika/core/run/Delivery$Result;", "describe", "appLabel", "Lkotlin/Function1;", "describe$app_release", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String describe$lambda$17(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it;
        }

        private Companion() {
        }

        public final void ensureChannels$app_release(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to(TaskService.CHANNEL_PROGRESS, UiTextKt.tr(R.string.channel_progress, new Object[0])), TuplesKt.to(TaskService.CHANNEL_RESULT, UiTextKt.tr(R.string.channel_result, new Object[0])), TuplesKt.to(TaskService.CHANNEL_ATTENTION, UiTextKt.tr(R.string.channel_attention, new Object[0])));
            notificationManager.deleteNotificationChannel(TaskService.OLD_CHANNEL_RESULT);
            for (Map.Entry<String, Integer> entry : getCHANNEL_IMPORTANCE$app_release().entrySet()) {
                String key = entry.getKey();
                notificationManager.createNotificationChannel(new NotificationChannel(key, (CharSequence) MapsKt.getValue(mapMapOf, key), entry.getValue().intValue()));
            }
        }

        public static /* synthetic */ PendingIntent openApp$app_release$default(Companion companion, Context context, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            return companion.openApp$app_release(context, str);
        }

        public final PendingIntent openApp$app_release(Context context, String threadId) {
            Intrinsics.checkNotNullParameter(context, "context");
            PendingIntent activity = PendingIntent.getActivity(context, threadId != null ? threadId.hashCode() : 0, openAppIntent$app_release(context, threadId), 201326592);
            Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
            return activity;
        }

        public static /* synthetic */ Intent openAppIntent$app_release$default(Companion companion, Context context, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            return companion.openAppIntent$app_release(context, str);
        }

        public final Intent openAppIntent$app_release(Context context, String threadId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intentAddFlags = new Intent(context, (Class<?>) MainActivity.class).addFlags(872415232);
            Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
            if (threadId != null) {
                intentAddFlags.setIdentifier(threadId).putExtra(MainActivity.EXTRA_OPEN_CONVERSATION, threadId);
            }
            return intentAddFlags;
        }

        public final int nextResultId$app_release() {
            return (getResultCount$app_release().getAndIncrement() % 1000) + 10000;
        }

        public static /* synthetic */ SendOutcome notifyDelivery$app_release$default(Companion companion, Context context, Delivery delivery, int i, boolean z, boolean z2, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                z = false;
            }
            boolean z3 = z;
            if ((i2 & 16) != 0) {
                z2 = true;
            }
            return companion.notifyDelivery$app_release(context, delivery, i, z3, z2);
        }

        public final SendOutcome notifyDelivery$app_release(Context context, Delivery delivery, int resultId, boolean scheduled, boolean ownResult) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(delivery, "delivery");
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (delivery instanceof Delivery.Result) {
                if (!MainActivity.INSTANCE.getForeground() && ownResult) {
                    Delivery.Result result = (Delivery.Result) delivery;
                    Notification.Builder autoCancel = new Notification.Builder(context, TaskService.CHANNEL_RESULT).setSmallIcon(R.drawable.ic_notification).setContentTitle(result.getTitle()).setContentText(result.getText()).setStyle(new Notification.BigTextStyle().bigText(result.getText())).setContentIntent(openApp$app_release(context, result.getThreadId())).setAutoCancel(true);
                    if (scheduled) {
                        Intrinsics.checkNotNull(autoCancel);
                        TaskServiceKt.applyScheduledQuietHours(autoCancel, context);
                    }
                    Unit unit = Unit.INSTANCE;
                    notificationManager.notify(resultId, autoCancel.build());
                }
            } else if (delivery instanceof Delivery.Notice) {
                int iNextResultId$app_release = nextResultId$app_release();
                Delivery.Notice notice = (Delivery.Notice) delivery;
                Notification.Builder autoCancel2 = new Notification.Builder(context, TaskService.CHANNEL_RESULT).setSmallIcon(R.drawable.ic_notification).setContentTitle("Mika").setContentText(notice.getText()).setContentIntent(openApp$app_release(context, notice.getThreadId())).setAutoCancel(true);
                if (scheduled) {
                    Intrinsics.checkNotNull(autoCancel2);
                    TaskServiceKt.applyScheduledQuietHours(autoCancel2, context);
                }
                Unit unit2 = Unit.INSTANCE;
                notificationManager.notify(iNextResultId$app_release, autoCancel2.build());
            } else if (!(delivery instanceof Delivery.Ask) && !(delivery instanceof Delivery.Progress) && !(delivery instanceof Delivery.Image)) {
                throw new NoWhenBranchMatchedException();
            }
            return SendOutcome.Delivered;
        }

        public final Map<String, Integer> getCHANNEL_IMPORTANCE$app_release() {
            return TaskService.CHANNEL_IMPORTANCE;
        }

        public final AtomicInteger getResultCount$app_release() {
            return TaskService.resultCount;
        }

        public final String getTAKEOVER_QUEUED$app_release() {
            return UiTextKt.tr(R.string.task_takeover_queued, new Object[0]);
        }

        public final String getTOO_OLD() {
            return UiTextKt.tr(R.string.task_too_old, new Object[0]);
        }

        public final String getPREPARING$app_release() {
            return UiTextKt.tr(R.string.runtime_preparing, new Object[0]);
        }

        public final String getSHELL_DIED() {
            return UiTextKt.tr(R.string.task_shell_died, new Object[0]);
        }

        public final boolean loopMayPublish$app_release(TaskState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return isActive$app_release(state);
        }

        public final void startWorkflow(Context context, String attemptId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(attemptId, "attemptId");
            if (FeatureFlags.INSTANCE.get(context).quitRequested()) {
                throw new IllegalStateException("Check failed.");
            }
            context.startForegroundService(new Intent(context, (Class<?>) TaskService.class).setAction(TaskService.ACTION_START_WORKFLOW).putExtra(TaskService.EXTRA_WORKFLOW_ATTEMPT, attemptId));
        }

        public final void start(Context context, String goal, String conversationId, String messageId, String brief) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(goal, "goal");
            if (FeatureFlags.INSTANCE.get(context).quitRequested()) {
                return;
            }
            Intent action = new Intent(context, (Class<?>) TaskService.class).setAction(TaskService.ACTION_START);
            Iterator<T> it = TaskService.INSTANCE.startExtras$app_release(goal, conversationId, messageId, brief).iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                action.putExtra((String) pair.component1(), (String) pair.component2());
            }
            context.startForegroundService(action);
        }

        public final List<Pair<String, String>> startExtras$app_release(String goal, String conversationId, String messageId, String brief) {
            Intrinsics.checkNotNullParameter(goal, "goal");
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to(TaskService.EXTRA_GOAL, goal);
            pairArr[1] = conversationId != null ? TuplesKt.to(TaskService.EXTRA_CONVERSATION, conversationId) : null;
            pairArr[2] = messageId != null ? TuplesKt.to(TaskService.EXTRA_MESSAGE_ID, messageId) : null;
            pairArr[3] = brief != null ? TuplesKt.to(TaskService.EXTRA_BRIEF, brief) : null;
            return CollectionsKt.listOfNotNull((Object[]) pairArr);
        }

        public static /* synthetic */ boolean enqueueFollowUp$default(Companion companion, Context context, String str, String str2, String str3, QueuedSource queuedSource, boolean z, int i, Object obj) {
            if ((i & 16) != 0) {
                queuedSource = QueuedSource.Explicit;
            }
            QueuedSource queuedSource2 = queuedSource;
            if ((i & 32) != 0) {
                z = true;
            }
            return companion.enqueueFollowUp(context, str, str2, str3, queuedSource2, z);
        }

        public final boolean enqueueFollowUp(Context context, String conversationId, String messageId, String text, QueuedSource source, boolean startIfIdle) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(source, "source");
            if (StringsKt.isBlank(text) || FeatureFlags.INSTANCE.get(context).quitRequested()) {
                return false;
            }
            Context applicationContext = context.getApplicationContext();
            MikaApp mikaApp = applicationContext instanceof MikaApp ? (MikaApp) applicationContext : null;
            if (mikaApp == null) {
                return false;
            }
            if (!mikaApp.getFollowUpQueue().add(new QueuedFollowUp(messageId, conversationId, text, System.currentTimeMillis(), source, false, null, null, null, 480, null))) {
                return false;
            }
            if (!startIfIdle) {
                return true;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                Result.m9749constructorimpl(context.startService(new Intent(context, (Class<?>) TaskService.class).setAction(TaskService.ACTION_ENQUEUE_FOLLOWUP).putExtra(TaskService.EXTRA_GOAL, text).putExtra(TaskService.EXTRA_CONVERSATION, conversationId).putExtra(TaskService.EXTRA_MESSAGE_ID, messageId).putExtra(TaskService.EXTRA_SOURCE, source.name())));
                return true;
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
                return true;
            }
        }

        public final void drainFollowUps(Context context, String conversationId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            if (FeatureFlags.INSTANCE.get(context).quitRequested()) {
                return;
            }
            Context applicationContext = context.getApplicationContext();
            MikaApp mikaApp = applicationContext instanceof MikaApp ? (MikaApp) applicationContext : null;
            if (mikaApp != null && mikaApp.getFollowUpQueue().contains(conversationId)) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Companion companion2 = this;
                    Result.m9749constructorimpl(context.startService(new Intent(context, (Class<?>) TaskService.class).setAction(TaskService.ACTION_DRAIN_FOLLOWUPS).putExtra(TaskService.EXTRA_CONVERSATION, conversationId)));
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
            }
        }

        public final void startTrigger(Context context, String goal, String threadId, String windowKey, String checkGoal, String condition) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(goal, "goal");
            Intrinsics.checkNotNullParameter(threadId, "threadId");
            Intrinsics.checkNotNullParameter(windowKey, "windowKey");
            if (FeatureFlags.INSTANCE.get(context).quitRequested()) {
                return;
            }
            boolean z = checkGoal != null;
            Intent action = new Intent(context, (Class<?>) TaskService.class).setAction(TaskService.ACTION_START_TRIGGER);
            if (checkGoal == null) {
                checkGoal = goal;
            }
            Intent intentPutExtra = action.putExtra(TaskService.EXTRA_GOAL, checkGoal).putExtra(TaskService.EXTRA_CONVERSATION, threadId).putExtra(TaskService.EXTRA_TRIGGER_KEY, windowKey).putExtra(TaskService.EXTRA_TRIGGER_THREAD, threadId);
            if (z) {
                intentPutExtra.putExtra(TaskService.EXTRA_TRIGGER_ACTION, goal).putExtra(TaskService.EXTRA_TRIGGER_CONDITION, condition);
            }
            context.startForegroundService(intentPutExtra);
        }

        public final void startChannel(Context context, ChannelPeer peer, String messageId, String goal) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(peer, "peer");
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(goal, "goal");
            if (FeatureFlags.INSTANCE.get(context).quitRequested()) {
                return;
            }
            context.startForegroundService(new Intent(context, (Class<?>) TaskService.class).setAction(TaskService.ACTION_START_CHANNEL).putExtra(TaskService.EXTRA_GOAL, goal).putExtra(TaskService.EXTRA_CONVERSATION, peer.getThreadId()).putExtra(TaskService.EXTRA_CHANNEL_ID, peer.getChannelId()).putExtra(TaskService.EXTRA_PEER_ID, peer.getPeerId()).putExtra(TaskService.EXTRA_CHANNEL_MESSAGE_ID, messageId));
        }

        public final void startMcp(Context context, String goal, String conversation, String externalId, Attendance attendance) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(goal, "goal");
            Intrinsics.checkNotNullParameter(conversation, "conversation");
            Intrinsics.checkNotNullParameter(externalId, "externalId");
            Intrinsics.checkNotNullParameter(attendance, "attendance");
            if (FeatureFlags.INSTANCE.get(context).quitRequested()) {
                return;
            }
            context.startForegroundService(new Intent(context, (Class<?>) TaskService.class).setAction(TaskService.ACTION_START_MCP).putExtra(TaskService.EXTRA_GOAL, goal).putExtra(TaskService.EXTRA_CONVERSATION, conversation).putExtra(TaskService.EXTRA_MCP_ID, externalId).putExtra(TaskService.EXTRA_ATTENDANCE, attendance.name()));
        }

        public final void cancelMcp(Context context, String externalId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(externalId, "externalId");
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
            List<TaskRun> value = ((MikaApp) applicationContext).getTaskState().getRuns().getValue();
            if ((value instanceof Collection) && value.isEmpty()) {
                return;
            }
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((TaskRun) it.next()).getMcpExternalId(), externalId)) {
                    context.startService(new Intent(context, (Class<?>) TaskService.class).setAction(TaskService.ACTION_CANCEL_MCP).putExtra(TaskService.EXTRA_MCP_ID, externalId));
                    return;
                }
            }
        }

        public static /* synthetic */ void cancel$default(Companion companion, Context context, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            companion.cancel(context, str);
        }

        public final void cancel(Context context, String runKey) {
            Intrinsics.checkNotNullParameter(context, "context");
            send$app_release$default(this, context, TaskService.ACTION_CANCEL, null, runKey, 4, null);
        }

        public static /* synthetic */ void resume$default(Companion companion, Context context, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            companion.resume(context, str);
        }

        public final void resume(Context context, String runKey) {
            Intrinsics.checkNotNullParameter(context, "context");
            send$app_release$default(this, context, TaskService.ACTION_RESUME, null, runKey, 4, null);
        }

        public static /* synthetic */ void takeOver$default(Companion companion, Context context, Integer num, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                num = null;
            }
            if ((i & 4) != 0) {
                str = null;
            }
            companion.takeOver(context, num, str);
        }

        public final void takeOver(Context context, Integer waitKey, String runKey) {
            Intrinsics.checkNotNullParameter(context, "context");
            send$app_release(context, TaskService.ACTION_TAKE_OVER, waitKey, runKey);
        }

        public static /* synthetic */ void handBack$default(Companion companion, Context context, Integer num, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                num = null;
            }
            if ((i & 4) != 0) {
                str = null;
            }
            companion.handBack(context, num, str);
        }

        public final void handBack(Context context, Integer waitKey, String runKey) {
            Intrinsics.checkNotNullParameter(context, "context");
            send$app_release(context, TaskService.ACTION_HAND_BACK, waitKey, runKey);
        }

        public static /* synthetic */ void finishedMyself$default(Companion companion, Context context, Integer num, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                num = null;
            }
            if ((i & 4) != 0) {
                str = null;
            }
            companion.finishedMyself(context, num, str);
        }

        public final void finishedMyself(Context context, Integer waitKey, String runKey) {
            Intrinsics.checkNotNullParameter(context, "context");
            send$app_release(context, TaskService.ACTION_FINISHED_MYSELF, waitKey, runKey);
        }

        public static /* synthetic */ void skip$default(Companion companion, Context context, Integer num, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                num = null;
            }
            if ((i & 4) != 0) {
                str = null;
            }
            companion.skip(context, num, str);
        }

        public final void skip(Context context, Integer waitKey, String runKey) {
            Intrinsics.checkNotNullParameter(context, "context");
            send$app_release(context, TaskService.ACTION_SKIP, waitKey, runKey);
        }

        public static /* synthetic */ void putAside$default(Companion companion, Context context, Integer num, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                num = null;
            }
            if ((i & 4) != 0) {
                str = null;
            }
            companion.putAside(context, num, str);
        }

        public final void putAside(Context context, Integer waitKey, String runKey) {
            Intrinsics.checkNotNullParameter(context, "context");
            send$app_release(context, TaskService.ACTION_PUT_ASIDE, waitKey, runKey);
        }

        public static /* synthetic */ void answer$default(Companion companion, Context context, String str, String str2, int i, Object obj) {
            if ((i & 4) != 0) {
                str2 = null;
            }
            companion.answer(context, str, str2);
        }

        public final void answer(Context context, String text, String runKey) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(text, "text");
            if (isActive$app_release(stateFor$app_release(context, runKey))) {
                Intent intentPutExtra = new Intent(context, (Class<?>) TaskService.class).setAction(TaskService.ACTION_ANSWER).putExtra(TaskService.EXTRA_ANSWER, text);
                if (runKey != null) {
                    intentPutExtra.putExtra(TaskService.EXTRA_RUN, runKey);
                }
                context.startService(intentPutExtra);
            }
        }

        public static /* synthetic */ void approve$default(Companion companion, Context context, int i, String str, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                str = null;
            }
            companion.approve(context, i, str);
        }

        public final void approve(Context context, int key, String runKey) {
            Intrinsics.checkNotNullParameter(context, "context");
            confirm$app_release(context, TaskService.ACTION_APPROVE, key, runKey);
        }

        public static /* synthetic */ void decline$default(Companion companion, Context context, int i, String str, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                str = null;
            }
            companion.decline(context, i, str);
        }

        public final void decline(Context context, int key, String runKey) {
            Intrinsics.checkNotNullParameter(context, "context");
            confirm$app_release(context, TaskService.ACTION_DECLINE, key, runKey);
        }

        public final void confirm$app_release(Context context, String action, int key, String runKey) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(action, "action");
            if (isActive$app_release(stateFor$app_release(context, runKey))) {
                Intent intentPutExtra = new Intent(context, (Class<?>) TaskService.class).setAction(action).putExtra(ConfirmationNotifier.EXTRA_REQUEST, key);
                if (runKey != null) {
                    intentPutExtra.putExtra(TaskService.EXTRA_RUN, runKey);
                }
                context.startService(intentPutExtra);
            }
        }

        public final TaskState stateFor$app_release(Context context, String runKey) {
            Object next;
            TaskState value;
            StateFlow<TaskState> state;
            TaskState value2;
            Intrinsics.checkNotNullParameter(context, "context");
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
            TaskCenterState taskState = ((MikaApp) applicationContext).getTaskState();
            if (runKey == null) {
                value = taskState.getState().getValue();
            } else {
                Iterator<T> it = taskState.getRuns().getValue().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((TaskRun) next).getKey(), runKey));
                TaskRun taskRun = (TaskRun) next;
                if (taskRun != null && (state = taskRun.getState()) != null && (value2 = state.getValue()) != null) {
                    return value2;
                }
                value = TaskState.Idle.INSTANCE;
            }
            return value;
        }

        public static /* synthetic */ void send$app_release$default(Companion companion, Context context, String str, Integer num, String str2, int i, Object obj) {
            if ((i & 4) != 0) {
                num = null;
            }
            if ((i & 8) != 0) {
                str2 = null;
            }
            companion.send$app_release(context, str, num, str2);
        }

        public final void send$app_release(Context context, String action, Integer waitKey, String runKey) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(action, "action");
            if (isActive$app_release(stateFor$app_release(context, runKey))) {
                Intent action2 = new Intent(context, (Class<?>) TaskService.class).setAction(action);
                if (waitKey != null) {
                    action2.putExtra(TaskService.EXTRA_WAIT_KEY, waitKey.intValue());
                }
                if (runKey != null) {
                    action2.putExtra(TaskService.EXTRA_RUN, runKey);
                }
                context.startService(action2);
            }
        }

        public final boolean isActive$app_release(TaskState taskState) {
            Intrinsics.checkNotNullParameter(taskState, "<this>");
            return (Intrinsics.areEqual(taskState, TaskState.Idle.INSTANCE) || (taskState instanceof TaskState.Succeeded) || (taskState instanceof TaskState.Failed) || Intrinsics.areEqual(taskState, TaskState.Cancelled.INSTANCE)) ? false : true;
        }

        public final Delivery.Result resultDelivery$app_release(String deliveryId, String threadId, TaskState end, Integer failureStreak) {
            Intrinsics.checkNotNullParameter(deliveryId, "deliveryId");
            Intrinsics.checkNotNullParameter(threadId, "threadId");
            Intrinsics.checkNotNullParameter(end, "end");
            Pair pairDescribe$app_release$default = describe$app_release$default(this, end, null, 2, null);
            String str = (String) pairDescribe$app_release$default.component1();
            String str2 = (String) pairDescribe$app_release$default.component2();
            if (failureStreak == null) {
                return new Delivery.Result(deliveryId, threadId, str2, false, str, 8, null);
            }
            return new Delivery.Result(deliveryId, threadId, str2 + StringUtils.LF + UiTextKt.tr(R.string.trigger_failed_streak_hint, new Object[0]), false, UiTextKt.tr(R.string.trigger_failed_streak, failureStreak), 8, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Pair describe$app_release$default(Companion companion, TaskState taskState, Function1 function1, int i, Object obj) {
            if ((i & 2) != 0) {
                function1 = new Function1() { // from class: com.wangzan101.mika.task.TaskService$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return TaskService.Companion.describe$lambda$17((String) obj2);
                    }
                };
            }
            return companion.describe$app_release(taskState, function1);
        }

        public final Pair<String, String> describe$app_release(TaskState state, Function1<? super String, String> appLabel) {
            String note;
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(appLabel, "appLabel");
            if (Intrinsics.areEqual(state, TaskState.Idle.INSTANCE)) {
                return TuplesKt.to("Mika", "");
            }
            if (state instanceof TaskState.Running) {
                String strTr = UiTextKt.tr(R.string.task_running, new Object[0]);
                TaskState.Running running = (TaskState.Running) state;
                RunProgress progress = running.getProgress();
                if (progress == null || (note = StatusCopy.INSTANCE.progress(progress)) == null) {
                    note = running.getStep() == 0 ? running.getNote() : StringsKt.trimEnd(UiTextKt.tr(R.string.task_step_note, Integer.valueOf(running.getStep()), running.getNote()), AbstractJsonLexerKt.COLON, ' ');
                }
                return TuplesKt.to(strTr, note);
            }
            if (state instanceof TaskState.Held) {
                TaskState.Held held = (TaskState.Held) state;
                if (Intrinsics.areEqual(held.getReason(), TaskGate.INSTANCE.getLOCKED())) {
                    return TuplesKt.to(UiTextKt.tr(R.string.task_wait_unlock, new Object[0]), UiTextKt.tr(R.string.task_wait_unlock_body, new Object[0]));
                }
                if (held.getReason().getQueued()) {
                    return TuplesKt.to(UiTextKt.tr(R.string.chat_queued, new Object[0]), held.getReason().getWhy());
                }
                return held.getReason().getResumable() ? TuplesKt.to(UiTextKt.tr(R.string.chat_paused, new Object[0]), held.getReason().getWhy()) : TuplesKt.to(UiTextKt.tr(R.string.chat_waiting_for_you, new Object[0]), held.getReason().getWhy());
            }
            if (state instanceof TaskState.WaitingTakeover) {
                return TuplesKt.to(UiTextKt.tr(R.string.takeover_title, new Object[0]), ((TaskState.WaitingTakeover) state).getMessage());
            }
            if (state instanceof TaskState.WaitingInput) {
                return TuplesKt.to(UiTextKt.tr(R.string.input_title, new Object[0]), ((TaskState.WaitingInput) state).getPrompt());
            }
            if (state instanceof TaskState.WaitingConfirmation) {
                TaskState.WaitingConfirmation waitingConfirmation = (TaskState.WaitingConfirmation) state;
                return TuplesKt.to(ConfirmationCopy.INSTANCE.title(waitingConfirmation.getRequest()), ConfirmationCopy.INSTANCE.body(waitingConfirmation.getRequest(), appLabel.invoke(waitingConfirmation.getRequest().getApp())));
            }
            if (state instanceof TaskState.Succeeded) {
                TaskState.Succeeded succeeded = (TaskState.Succeeded) state;
                if (!succeeded.getDoubtful()) {
                    return TuplesKt.to(UiTextKt.tr(R.string.task_done, new Object[0]), succeeded.getAnswer());
                }
                String strTr2 = UiTextKt.tr(R.string.chat_unverified, new Object[0]);
                String note2 = succeeded.getNote();
                String str = note2 != null ? UiTextKt.tr(R.string.task_reason, note2) + StringUtils.LF : null;
                return TuplesKt.to(strTr2, (str != null ? str : "") + succeeded.getAnswer());
            }
            if (state instanceof TaskState.Failed) {
                return TuplesKt.to(UiTextKt.tr(R.string.task_not_done, new Object[0]), ((TaskState.Failed) state).getReason());
            }
            if (Intrinsics.areEqual(state, TaskState.Cancelled.INSTANCE)) {
                return TuplesKt.to(UiTextKt.tr(R.string.task_stopped, new Object[0]), UiTextKt.tr(R.string.task_stopped_body, new Object[0]));
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
