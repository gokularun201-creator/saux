package com.wangzan101.mika.task;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.chat.SharedFile;
import com.wangzan101.mika.core.agent.FailKind;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.mcp.McpTaskHost;
import com.wangzan101.mika.core.mcp.McpTaskLink;
import com.wangzan101.mika.core.remote.RemoteSteer;
import com.wangzan101.mika.core.remote.RemoteTask;
import com.wangzan101.mika.core.remote.RemoteTaskError;
import com.wangzan101.mika.core.remote.RemoteTaskFiles;
import com.wangzan101.mika.core.remote.RemoteTaskPage;
import com.wangzan101.mika.core.remote.RemoteTaskService;
import com.wangzan101.mika.core.remote.RemoteTasks;
import com.wangzan101.mika.core.remote.RunRecordExport;
import com.wangzan101.mika.core.remote.StartOutcome;
import com.wangzan101.mika.core.remote.TaskFile;
import com.wangzan101.mika.core.run.Attendance;
import com.wangzan101.mika.core.run.RunEventBus;
import com.wangzan101.mika.core.run.RunId;
import com.wangzan101.mika.core.run.RunOrigin;
import com.wangzan101.mika.core.run.RunSpec;
import com.wangzan101.mika.core.run.record.RunEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.StateFlow;
import org.json.JSONArray;

/* JADX INFO: compiled from: RemoteTaskHub.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 f2\u00020\u00012\u00020\u00022\u00020\u0003:\u0003defB5\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u0018J\u0010\u0010(\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u0017H\u0016J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u0017H\u0016J\u0010\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0016J2\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00172\b\u00102\u001a\u0004\u0018\u00010\u00172\b\u00103\u001a\u0004\u0018\u00010\u00172\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00170\bH\u0016J<\u00105\u001a\u0002002\b\u0010)\u001a\u0004\u0018\u00010\u00172\u0006\u00101\u001a\u00020\u00172\b\u00102\u001a\u0004\u0018\u00010\u00172\b\u00103\u001a\u0004\u0018\u00010\u00172\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00170\bH\u0002J:\u00106\u001a\u0002072\b\u0010)\u001a\u0004\u0018\u00010\u00172\u0006\u00108\u001a\u00020\u00172\u0006\u00101\u001a\u00020\u00172\b\u00102\u001a\u0004\u0018\u00010\u00172\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00170\bH\u0002JL\u00109\u001a\u0002072\b\u0010)\u001a\u0004\u0018\u00010\u00172\u0006\u00108\u001a\u00020\u00172\u0006\u00101\u001a\u00020\u00172\b\u00102\u001a\u0004\u0018\u00010\u00172\u0006\u0010:\u001a\u00020;2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u0017H\u0002J\u000e\u0010>\u001a\u00020?2\u0006\u00108\u001a\u00020\u0017J\u000e\u0010@\u001a\u00020\u00152\u0006\u00102\u001a\u00020\u0017J\u0012\u0010A\u001a\u0004\u0018\u0001072\u0006\u00108\u001a\u00020\u0017H\u0016J\u001a\u0010B\u001a\u0004\u0018\u0001072\u0006\u0010)\u001a\u00020\u00172\u0006\u00108\u001a\u00020\u0017H\u0002J\u0016\u0010C\u001a\b\u0012\u0004\u0012\u0002070\b2\u0006\u0010D\u001a\u00020EH\u0016J\u001e\u0010F\u001a\b\u0012\u0004\u0012\u0002070\b2\u0006\u0010)\u001a\u00020\u00172\u0006\u0010D\u001a\u00020EH\u0002J\u001a\u0010G\u001a\u00020H2\u0006\u0010D\u001a\u00020E2\b\u0010I\u001a\u0004\u0018\u00010\u0017H\u0016J\"\u0010J\u001a\u00020H2\u0006\u0010)\u001a\u00020\u00172\u0006\u0010D\u001a\u00020E2\b\u0010I\u001a\u0004\u0018\u00010\u0017H\u0002J\u0018\u0010K\u001a\u00020?2\u0006\u00108\u001a\u00020\u00172\u0006\u0010L\u001a\u00020\u0017H\u0016J\u0010\u0010M\u001a\u00020?2\u0006\u00108\u001a\u00020\u0017H\u0016J\u001a\u0010N\u001a\u0004\u0018\u00010\u00172\u0006\u00108\u001a\u00020\u00172\u0006\u0010L\u001a\u00020\u0017H\u0016J\u0012\u0010O\u001a\u0004\u0018\u00010\t2\u0006\u00108\u001a\u00020\u0017H\u0002J\u0012\u0010P\u001a\u0004\u0018\u0001072\u0006\u00108\u001a\u00020\u0017H\u0016J\u0012\u0010Q\u001a\u0004\u0018\u00010\u00172\u0006\u0010R\u001a\u00020\u0017H\u0016J\u001a\u0010S\u001a\u0004\u0018\u00010\u00172\u0006\u0010)\u001a\u00020\u00172\u0006\u0010R\u001a\u00020\u0017H\u0002J\u0012\u0010T\u001a\u0004\u0018\u0001072\u0006\u0010U\u001a\u00020\u0017H\u0016J\u001c\u0010V\u001a\u0004\u0018\u0001072\b\u0010)\u001a\u0004\u0018\u00010\u00172\u0006\u0010U\u001a\u00020\u0017H\u0002J\u0016\u0010W\u001a\u00020\u00152\u0006\u0010R\u001a\u00020\u00172\u0006\u0010U\u001a\u00020\u0017J\u0010\u0010X\u001a\u0002072\u0006\u0010P\u001a\u000207H\u0002J\u001e\u0010Y\u001a\n\u0018\u00010Zj\u0004\u0018\u0001`[2\u0006\u00108\u001a\u00020\u00172\u0006\u0010\\\u001a\u00020\u001cJ@\u0010]\u001a\u00020\u00152\u0006\u00108\u001a\u00020\u00172\u0006\u0010^\u001a\u00020_2\f\u0010`\u001a\b\u0012\u0004\u0012\u00020a0\b2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010\u00172\u000e\b\u0002\u0010b\u001a\b\u0012\u0004\u0012\u00020c0\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R*\u0010\u0019\u001a\u001e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001aj\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c`\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\"0!X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010#\u001a\u00020$8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0013\u001a\u0004\b%\u0010&¨\u0006g"}, d2 = {"Lcom/wangzan101/mika/task/RemoteTaskHub;", "Lcom/wangzan101/mika/core/mcp/McpTaskHost;", "Lcom/wangzan101/mika/core/remote/RemoteTasks;", "Lcom/wangzan101/mika/task/RemoteRunIndex;", "context", "Landroid/content/Context;", "runs", "Lkotlin/Function0;", "", "Lcom/wangzan101/mika/task/TaskRun;", "clock", "", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "receipts", "Lcom/wangzan101/mika/task/RemoteTaskReceipts;", "getReceipts", "()Lcom/wangzan101/mika/task/RemoteTaskReceipts;", "receipts$delegate", "Lkotlin/Lazy;", "migrateUsbOwner", "", "previousOwner", "", "migrateUsbOwner$app_release", "buses", "Ljava/util/HashMap;", "Lcom/wangzan101/mika/core/run/RunId;", "Lcom/wangzan101/mika/core/run/RunEventBus;", "Lkotlin/collections/HashMap;", "fileStartLock", "", "unsaved", "", "Lcom/wangzan101/mika/task/RemoteTaskHub$PendingEnd;", "fileAccess", "Lcom/wangzan101/mika/core/remote/RemoteTaskFiles;", "getFileAccess", "()Lcom/wangzan101/mika/core/remote/RemoteTaskFiles;", "fileAccess$delegate", "scope", "owner", "scopeIndex", "submit", "Lcom/wangzan101/mika/core/mcp/McpTaskLink;", "spec", "Lcom/wangzan101/mika/core/run/RunSpec;", RootControl.KEY_START, "Lcom/wangzan101/mika/core/remote/StartOutcome;", TaskService.EXTRA_GOAL, TaskService.EXTRA_CONVERSATION, "requestId", "attachments", "startOwned", "startWithFiles", "Lcom/wangzan101/mika/core/remote/RemoteTask;", "id", "launch", TaskService.EXTRA_ATTENDANCE, "Lcom/wangzan101/mika/core/run/Attendance;", "fileRequest", "target", "claimStart", "", "forget", "get", "getOwned", "list", "limit", "", "listOwned", "page", "Lcom/wangzan101/mika/core/remote/RemoteTaskPage;", "before", "pageOwned", TaskService.EXTRA_ANSWER, "text", "cancel", "steer", "live", "task", "rememberedRunId", "taskId", "rememberedRunOwned", "taskForRun", "runId", "taskForRunOwned", "rememberRun", "current", HelperHandoff.METHOD_ATTACH, "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", TaskService.EXTRA_SOURCE, "ended", "end", "Lcom/wangzan101/mika/core/agent/TaskState;", "steers", "Lcom/wangzan101/mika/task/SteerNote;", "files", "Lcom/wangzan101/mika/chat/SharedFile;", "PendingEnd", "OwnedHub", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RemoteTaskHub implements McpTaskHost, RemoteTasks, RemoteRunIndex {

    @Deprecated
    public static final long LOST_MS = 120000;

    @Deprecated
    public static final String TAG = "MikaMcp";
    private final HashMap<RunId, RunEventBus> buses;
    private final Function0<Long> clock;
    private final Context context;

    /* JADX INFO: renamed from: fileAccess$delegate, reason: from kotlin metadata */
    private final Lazy fileAccess;
    private final Object fileStartLock;

    /* JADX INFO: renamed from: receipts$delegate, reason: from kotlin metadata */
    private final Lazy receipts;
    private final Function0<List<TaskRun>> runs;
    private final Map<String, PendingEnd> unsaved;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public RemoteTaskHub(Context context, Function0<? extends List<TaskRun>> runs, Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(runs, "runs");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.context = context;
        this.runs = runs;
        this.clock = clock;
        this.receipts = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.task.RemoteTaskHub$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RemoteTaskHub.receipts_delegate$lambda$1(this.f$0);
            }
        });
        this.buses = new HashMap<>();
        this.fileStartLock = new Object();
        this.unsaved = new LinkedHashMap();
        this.fileAccess = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.task.RemoteTaskHub$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RemoteTaskHub.fileAccess_delegate$lambda$3(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.task.RemoteTaskHub$2, reason: invalid class name */
    /* JADX INFO: compiled from: RemoteTaskHub.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public /* synthetic */ RemoteTaskHub(final Context context, Function0 function0, AnonymousClass2 anonymousClass2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? new Function0() { // from class: com.wangzan101.mika.task.RemoteTaskHub$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RemoteTaskHub._init_$lambda$0(context);
            }
        } : function0, (i & 4) != 0 ? AnonymousClass2.INSTANCE : anonymousClass2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List _init_$lambda$0(Context context) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        return ((MikaApp) applicationContext).getTaskState().getRuns().getValue();
    }

    private final RemoteTaskReceipts getReceipts() {
        return (RemoteTaskReceipts) this.receipts.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RemoteTaskReceipts receipts_delegate$lambda$1(RemoteTaskHub remoteTaskHub) {
        return new RemoteTaskReceipts(remoteTaskHub.context, null, null, 0, 14, null);
    }

    public final void migrateUsbOwner$app_release(String previousOwner) {
        Intrinsics.checkNotNullParameter(previousOwner, "previousOwner");
        getReceipts().migrateUsbOwner(previousOwner);
    }

    /* JADX INFO: compiled from: RemoteTaskHub.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0003J?\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/task/RemoteTaskHub$PendingEnd;", "", "state", "Lcom/wangzan101/mika/core/agent/TaskState$Terminal;", "steers", "", "Lcom/wangzan101/mika/core/remote/RemoteSteer;", "runId", "", "files", "Lcom/wangzan101/mika/chat/SharedFile;", "<init>", "(Lcom/wangzan101/mika/core/agent/TaskState$Terminal;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getState", "()Lcom/wangzan101/mika/core/agent/TaskState$Terminal;", "getSteers", "()Ljava/util/List;", "getRunId", "()Ljava/lang/String;", "getFiles", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class PendingEnd {
        private final List<SharedFile> files;
        private final String runId;
        private final TaskState.Terminal state;
        private final List<RemoteSteer> steers;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PendingEnd copy$default(PendingEnd pendingEnd, TaskState.Terminal terminal, List list, String str, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                terminal = pendingEnd.state;
            }
            if ((i & 2) != 0) {
                list = pendingEnd.steers;
            }
            if ((i & 4) != 0) {
                str = pendingEnd.runId;
            }
            if ((i & 8) != 0) {
                list2 = pendingEnd.files;
            }
            return pendingEnd.copy(terminal, list, str, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TaskState.Terminal getState() {
            return this.state;
        }

        public final List<RemoteSteer> component2() {
            return this.steers;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getRunId() {
            return this.runId;
        }

        public final List<SharedFile> component4() {
            return this.files;
        }

        public final PendingEnd copy(TaskState.Terminal state, List<RemoteSteer> steers, String runId, List<SharedFile> files) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(steers, "steers");
            Intrinsics.checkNotNullParameter(files, "files");
            return new PendingEnd(state, steers, runId, files);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingEnd)) {
                return false;
            }
            PendingEnd pendingEnd = (PendingEnd) other;
            return Intrinsics.areEqual(this.state, pendingEnd.state) && Intrinsics.areEqual(this.steers, pendingEnd.steers) && Intrinsics.areEqual(this.runId, pendingEnd.runId) && Intrinsics.areEqual(this.files, pendingEnd.files);
        }

        public int hashCode() {
            int iHashCode = ((this.state.hashCode() * 31) + this.steers.hashCode()) * 31;
            String str = this.runId;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.files.hashCode();
        }

        public String toString() {
            return "PendingEnd(state=" + this.state + ", steers=" + this.steers + ", runId=" + this.runId + ", files=" + this.files + ")";
        }

        public PendingEnd(TaskState.Terminal state, List<RemoteSteer> steers, String str, List<SharedFile> files) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(steers, "steers");
            Intrinsics.checkNotNullParameter(files, "files");
            this.state = state;
            this.steers = steers;
            this.runId = str;
            this.files = files;
        }

        public final List<SharedFile> getFiles() {
            return this.files;
        }

        public final String getRunId() {
            return this.runId;
        }

        public final TaskState.Terminal getState() {
            return this.state;
        }

        public final List<RemoteSteer> getSteers() {
            return this.steers;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhoneTaskFiles fileAccess_delegate$lambda$3(final RemoteTaskHub remoteTaskHub) {
        return new PhoneTaskFiles(remoteTaskHub.context, new Function1() { // from class: com.wangzan101.mika.task.RemoteTaskHub$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RemoteTaskHub.fileAccess_delegate$lambda$3$lambda$2(this.f$0, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List fileAccess_delegate$lambda$3$lambda$2(RemoteTaskHub remoteTaskHub, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return remoteTaskHub.getReceipts().files(it);
    }

    @Override // com.wangzan101.mika.core.remote.RemoteTasks
    public RemoteTaskFiles getFileAccess() {
        return (RemoteTaskFiles) this.fileAccess.getValue();
    }

    @Override // com.wangzan101.mika.core.remote.RemoteTasks
    public RemoteTasks scope(String owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        return new OwnedHub(this, owner);
    }

    @Override // com.wangzan101.mika.task.RemoteRunIndex
    public RemoteRunIndex scopeIndex(String owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        return new OwnedHub(this, owner);
    }

    /* JADX INFO: compiled from: RemoteTaskHub.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J2\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H\u0016J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0004H\u0016J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004H\u0016J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0016J\u0010\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u0004H\u0016J\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0016J\u0012\u0010 \u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0004H\u0016J\u0012\u0010!\u001a\u0004\u0018\u00010\u00042\u0006\u0010\"\u001a\u00020\u0004H\u0016J\u0012\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010$\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/task/RemoteTaskHub$OwnedHub;", "Lcom/wangzan101/mika/core/remote/RemoteTasks;", "Lcom/wangzan101/mika/task/RemoteRunIndex;", "owner", "", "<init>", "(Lcom/wangzan101/mika/task/RemoteTaskHub;Ljava/lang/String;)V", "fileAccess", "Lcom/wangzan101/mika/core/remote/RemoteTaskFiles;", "getFileAccess", "()Lcom/wangzan101/mika/core/remote/RemoteTaskFiles;", RootControl.KEY_START, "Lcom/wangzan101/mika/core/remote/StartOutcome;", TaskService.EXTRA_GOAL, TaskService.EXTRA_CONVERSATION, "requestId", "attachments", "", "get", "Lcom/wangzan101/mika/core/remote/RemoteTask;", "id", "list", "limit", "", "page", "Lcom/wangzan101/mika/core/remote/RemoteTaskPage;", "before", TaskService.EXTRA_ANSWER, "", "text", "cancel", "steer", "task", "rememberedRunId", "taskId", "taskForRun", "runId", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class OwnedHub implements RemoteTasks, RemoteRunIndex {
        private final String owner;
        final /* synthetic */ RemoteTaskHub this$0;

        public OwnedHub(RemoteTaskHub remoteTaskHub, String owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            this.this$0 = remoteTaskHub;
            this.owner = owner;
        }

        @Override // com.wangzan101.mika.core.remote.RemoteTasks
        public RemoteTasks scope(String str) {
            return RemoteTasks.DefaultImpls.scope(this, str);
        }

        @Override // com.wangzan101.mika.task.RemoteRunIndex
        public RemoteRunIndex scopeIndex(String str) {
            return RemoteRunIndex.DefaultImpls.scopeIndex(this, str);
        }

        @Override // com.wangzan101.mika.core.remote.RemoteTasks
        public RemoteTaskFiles getFileAccess() {
            return this.this$0.getFileAccess().scope(this.owner);
        }

        @Override // com.wangzan101.mika.core.remote.RemoteTasks
        public StartOutcome start(String goal, String conversation, String requestId, List<String> attachments) {
            Intrinsics.checkNotNullParameter(goal, "goal");
            Intrinsics.checkNotNullParameter(attachments, "attachments");
            return this.this$0.startOwned(this.owner, goal, conversation, requestId, attachments);
        }

        @Override // com.wangzan101.mika.core.remote.RemoteTasks
        public RemoteTask get(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return this.this$0.getOwned(this.owner, id);
        }

        @Override // com.wangzan101.mika.core.remote.RemoteTasks
        public List<RemoteTask> list(int limit) {
            return this.this$0.listOwned(this.owner, limit);
        }

        @Override // com.wangzan101.mika.core.remote.RemoteTasks
        public RemoteTaskPage page(int limit, String before) {
            return this.this$0.pageOwned(this.owner, limit, before);
        }

        @Override // com.wangzan101.mika.core.remote.RemoteTasks
        public boolean answer(String id, String text) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(text, "text");
            return this.this$0.getOwned(this.owner, id) != null && this.this$0.answer(id, text);
        }

        @Override // com.wangzan101.mika.core.remote.RemoteTasks
        public boolean cancel(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return this.this$0.getOwned(this.owner, id) != null && this.this$0.cancel(id);
        }

        @Override // com.wangzan101.mika.core.remote.RemoteTasks
        public String steer(String id, String text) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(text, "text");
            if (this.this$0.getOwned(this.owner, id) == null) {
                return null;
            }
            return this.this$0.steer(id, text);
        }

        @Override // com.wangzan101.mika.task.RemoteRunIndex
        public RemoteTask task(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return this.this$0.getOwned(this.owner, id);
        }

        @Override // com.wangzan101.mika.task.RemoteRunIndex
        public String rememberedRunId(String taskId) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            return this.this$0.rememberedRunOwned(this.owner, taskId);
        }

        @Override // com.wangzan101.mika.task.RemoteRunIndex
        public RemoteTask taskForRun(String runId) {
            Intrinsics.checkNotNullParameter(runId, "runId");
            return this.this$0.taskForRunOwned(this.owner, runId);
        }
    }

    @Override // com.wangzan101.mika.core.mcp.McpTaskHost
    public synchronized McpTaskLink submit(final RunSpec spec) {
        RunEventBus runEventBus;
        Intrinsics.checkNotNullParameter(spec, "spec");
        if (spec.getProvenance().getOrigin() != RunOrigin.Mcp) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        String threadId = spec.getThreadId();
        String str = RemoteTaskService.INSTANCE.isConversation(threadId) ? threadId : null;
        HashMap<RunId, RunEventBus> map = this.buses;
        RunId runIdM7853boximpl = RunId.m7853boximpl(spec.m7864getIda2qh2mg());
        RunEventBus runEventBus2 = map.get(runIdM7853boximpl);
        if (runEventBus2 == null) {
            runEventBus2 = new RunEventBus();
            map.put(runIdM7853boximpl, runEventBus2);
        }
        runEventBus = runEventBus2;
        try {
            launch$default(this, null, spec.m7864getIda2qh2mg(), spec.getGoal(), str, spec.getProvenance().getAttendance(), null, null, 96, null);
        } catch (Exception e) {
            this.buses.remove(RunId.m7853boximpl(spec.m7864getIda2qh2mg()));
            throw e;
        }
        return new McpTaskLink(spec.m7864getIda2qh2mg(), runEventBus, new Function0() { // from class: com.wangzan101.mika.task.RemoteTaskHub$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RemoteTaskHub.submit$lambda$5(this.f$0, spec);
            }
        }, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit submit$lambda$5(RemoteTaskHub remoteTaskHub, RunSpec runSpec) {
        remoteTaskHub.cancel(runSpec.m7864getIda2qh2mg());
        return Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.remote.RemoteTasks
    public StartOutcome start(String goal, String conversation, String requestId, List<String> attachments) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        return startOwned(null, goal, conversation, requestId, attachments);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StartOutcome startOwned(String owner, String goal, String conversation, String requestId, List<String> attachments) throws RemoteTaskError, IOException {
        if (requestId == null) {
            try {
                requestId = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(requestId, "toString(...)");
            } catch (RemoteTaskError e) {
                throw e;
            } catch (IOException e2) {
                throw e2;
            } catch (Exception e3) {
                Log.w(TAG, "could not start remote task", e3);
                return new StartOutcome.Refused("Mika could not start the task on the phone. Check its status before trying again.");
            }
        }
        String str = requestId;
        return new StartOutcome.Started(attachments.isEmpty() ? launch$default(this, owner, str, goal, conversation, Attendance.Reachable, null, null, 96, null) : startWithFiles(owner, str, goal, conversation, attachments));
    }

    private final RemoteTask startWithFiles(final String owner, final String id, final String goal, final String conversation, List<String> attachments) {
        RemoteTask remoteTaskCurrent;
        RemoteTaskFiles fileAccess = getFileAccess();
        if (owner != null) {
            fileAccess = fileAccess.scope(owner);
        }
        final RemoteTaskFiles remoteTaskFiles = fileAccess;
        if (remoteTaskFiles == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        final String string = new JSONArray((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOf(goal), (Iterable) attachments)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        synchronized (this.fileStartLock) {
            RemoteTask remoteTaskFindFileRequest = getReceipts().findFileRequest(id, conversation, string, owner);
            if (remoteTaskFindFileRequest == null) {
                final String strNewConversation = conversation == null ? RemoteTaskService.INSTANCE.newConversation() : conversation;
                return (RemoteTask) remoteTaskFiles.getUploads().consume(attachments, new Function1() { // from class: com.wangzan101.mika.task.RemoteTaskHub$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RemoteTaskHub.startWithFiles$lambda$10$lambda$9(remoteTaskFiles, strNewConversation, goal, this, owner, id, conversation, string, (List) obj);
                    }
                });
            }
            synchronized (this) {
                remoteTaskCurrent = current(remoteTaskFindFileRequest);
            }
            return remoteTaskCurrent;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RemoteTask startWithFiles$lambda$10$lambda$9(RemoteTaskFiles remoteTaskFiles, final String str, String str2, final RemoteTaskHub remoteTaskHub, final String str3, final String str4, final String str5, final String str6, List uploads) {
        Intrinsics.checkNotNullParameter(uploads, "uploads");
        return remoteTaskFiles.start(str, str2, uploads, new Function1() { // from class: com.wangzan101.mika.task.RemoteTaskHub$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RemoteTaskHub.startWithFiles$lambda$10$lambda$9$lambda$8(this.f$0, str3, str4, str5, str6, str, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RemoteTask startWithFiles$lambda$10$lambda$9$lambda$8(RemoteTaskHub remoteTaskHub, String str, String str2, String str3, String str4, String str5, String withPaths) {
        Intrinsics.checkNotNullParameter(withPaths, "withPaths");
        return remoteTaskHub.launch(str, str2, withPaths, str3, Attendance.Reachable, str4, str5);
    }

    static /* synthetic */ RemoteTask launch$default(RemoteTaskHub remoteTaskHub, String str, String str2, String str3, String str4, Attendance attendance, String str5, String str6, int i, Object obj) {
        return remoteTaskHub.launch(str, str2, str3, str4, attendance, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? str4 : str6);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0034 A[Catch: all -> 0x00ae, TRY_LEAVE, TryCatch #1 {, blocks: (B:6:0x000b, B:9:0x0016, B:10:0x001f, B:11:0x0020, B:13:0x0034, B:16:0x003a, B:18:0x003e, B:20:0x0048, B:24:0x0072, B:25:0x0077, B:29:0x008b, B:30:0x00ad), top: B:36:0x000b, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x003a A[Catch: all -> 0x00ae, TRY_ENTER, TryCatch #1 {, blocks: (B:6:0x000b, B:9:0x0016, B:10:0x001f, B:11:0x0020, B:13:0x0034, B:16:0x003a, B:18:0x003e, B:20:0x0048, B:24:0x0072, B:25:0x0077, B:29:0x008b, B:30:0x00ad), top: B:36:0x000b, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x003e A[Catch: all -> 0x00ae, TryCatch #1 {, blocks: (B:6:0x000b, B:9:0x0016, B:10:0x001f, B:11:0x0020, B:13:0x0034, B:16:0x003a, B:18:0x003e, B:20:0x0048, B:24:0x0072, B:25:0x0077, B:29:0x008b, B:30:0x00ad), top: B:36:0x000b, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0071  */
    private final synchronized RemoteTask launch(String owner, String id, String goal, String conversation, Attendance attendance, String fileRequest, String target) {
        RemoteTask remoteTaskFind;
        String strNewConversation;
        boolean z;
        if (owner != null && conversation != null) {
            if (!getReceipts().conversationAvailable(conversation, owner)) {
                throw new RemoteTaskError.General(RemoteTaskError.Code.NOT_FOUND, "Conversation not found");
            }
            remoteTaskFind = getReceipts().find(id, goal, conversation, fileRequest, owner);
            if (remoteTaskFind != null) {
                return current(remoteTaskFind);
            }
            if (target == null) {
                strNewConversation = RemoteTaskService.INSTANCE.newConversation();
            } else {
                strNewConversation = target;
            }
            RemoteTask remoteTask = new RemoteTask(id, strNewConversation, goal, this.clock.invoke().longValue(), null, null, null, null, owner, 224, null);
            RemoteTaskReceipts receipts = getReceipts();
            if (conversation == null) {
                z = true;
            } else {
                z = false;
            }
            receipts.insert(remoteTask, z, fileRequest);
            TaskService.INSTANCE.startMcp(this.context, goal, remoteTask.getConversation(), id, attendance);
            return remoteTask;
        }
        remoteTaskFind = getReceipts().find(id, goal, conversation, fileRequest, owner);
        if (remoteTaskFind != null) {
            return current(remoteTaskFind);
        }
        if (target == null) {
            strNewConversation = RemoteTaskService.INSTANCE.newConversation();
        } else {
            strNewConversation = target;
        }
        RemoteTask remoteTask2 = new RemoteTask(id, strNewConversation, goal, this.clock.invoke().longValue(), null, null, null, null, owner, 224, null);
        RemoteTaskReceipts receipts2 = getReceipts();
        if (conversation == null) {
            z = true;
        } else {
            z = false;
        }
        receipts2.insert(remoteTask2, z, fileRequest);
        try {
            TaskService.INSTANCE.startMcp(this.context, goal, remoteTask2.getConversation(), id, attendance);
            return remoteTask2;
        } catch (Exception e) {
            RemoteTaskReceipts.finish$default(getReceipts(), id, new TaskState.Failed("Mika could not start the task on the phone.", FailKind.Environment, null, 4, null), CollectionsKt.emptyList(), false, null, 24, null);
            throw e;
        }
        throw th;
    }

    public final boolean claimStart(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        try {
            return getReceipts().claimStart(id);
        } catch (SQLiteException e) {
            Log.e(TAG, "Could not claim remote task", e);
            ended$default(this, id, new TaskState.Failed("Mika could not record this task's start. Check phone storage.", FailKind.Environment, null, 4, null), CollectionsKt.emptyList(), null, null, 24, null);
            return false;
        }
    }

    public final synchronized void forget(String conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Set<String> setKeySet = this.unsaved.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            RemoteTask remoteTaskFind = getReceipts().find((String) obj, (30 & 2) != 0 ? null : null, (30 & 4) != 0 ? null : null, (30 & 8) != 0 ? null : null, (30 & 16) != 0 ? null : null);
            if (Intrinsics.areEqual(remoteTaskFind != null ? remoteTaskFind.getConversation() : null, conversation)) {
                arrayList.add(obj);
            }
        }
        getReceipts().forget(conversation);
        Map<String, PendingEnd> map = this.unsaved;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            map.remove((String) it.next());
        }
    }

    @Override // com.wangzan101.mika.core.remote.RemoteTasks
    public synchronized RemoteTask get(String id) {
        RemoteTask remoteTaskFind;
        Intrinsics.checkNotNullParameter(id, "id");
        remoteTaskFind = getReceipts().find(id, (30 & 2) != 0 ? null : null, (30 & 4) != 0 ? null : null, (30 & 8) != 0 ? null : null, (30 & 16) != 0 ? null : null);
        return remoteTaskFind != null ? current(remoteTaskFind) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RemoteTask getOwned(String owner, String id) {
        RemoteTask remoteTaskCurrent;
        synchronized (this) {
            RemoteTask remoteTaskFind = getReceipts().find(id, (30 & 2) != 0 ? null : null, (30 & 4) != 0 ? null : null, (30 & 8) != 0 ? null : null, (30 & 16) != 0 ? null : owner);
            remoteTaskCurrent = remoteTaskFind != null ? current(remoteTaskFind) : null;
        }
        return remoteTaskCurrent;
    }

    @Override // com.wangzan101.mika.core.remote.RemoteTasks
    public List<RemoteTask> list(int limit) {
        ArrayList arrayList;
        synchronized (this) {
            List listRecent$default = RemoteTaskReceipts.recent$default(getReceipts(), limit, null, 2, null);
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRecent$default, 10));
            Iterator it = listRecent$default.iterator();
            while (it.hasNext()) {
                arrayList2.add(current((RemoteTask) it.next()));
            }
            arrayList = arrayList2;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<RemoteTask> listOwned(String owner, int limit) {
        ArrayList arrayList;
        synchronized (this) {
            List<RemoteTask> listRecent = getReceipts().recent(limit, owner);
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRecent, 10));
            Iterator<T> it = listRecent.iterator();
            while (it.hasNext()) {
                arrayList2.add(current((RemoteTask) it.next()));
            }
            arrayList = arrayList2;
        }
        return arrayList;
    }

    @Override // com.wangzan101.mika.core.remote.RemoteTasks
    public RemoteTaskPage page(int limit, String before) {
        return new RemoteTaskPage(list(limit), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RemoteTaskPage pageOwned(String owner, int limit, String before) {
        RemoteTaskPage remoteTaskPage;
        synchronized (this) {
            RemoteTaskPage remoteTaskPagePage = getReceipts().page(limit, before, owner);
            List<RemoteTask> tasks = remoteTaskPagePage.getTasks();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(tasks, 10));
            Iterator<T> it = tasks.iterator();
            while (it.hasNext()) {
                arrayList.add(current((RemoteTask) it.next()));
            }
            remoteTaskPage = new RemoteTaskPage(arrayList, remoteTaskPagePage.getNextBefore());
        }
        return remoteTaskPage;
    }

    @Override // com.wangzan101.mika.core.remote.RemoteTasks
    public boolean answer(String id, String text) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        TaskRun taskRunLive = live(id);
        if (taskRunLive == null || !(taskRunLive.getState().getValue() instanceof TaskState.WaitingInput)) {
            return false;
        }
        taskRunLive.answer(text, new Function0() { // from class: com.wangzan101.mika.task.RemoteTaskHub$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
        return true;
    }

    @Override // com.wangzan101.mika.core.remote.RemoteTasks
    public boolean cancel(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        RemoteTask remoteTask = get(id);
        if (remoteTask == null || (remoteTask.getState() instanceof TaskState.Terminal) || live(id) == null) {
            return false;
        }
        TaskService.INSTANCE.cancelMcp(this.context, id);
        return true;
    }

    @Override // com.wangzan101.mika.core.remote.RemoteTasks
    public String steer(String id, String text) {
        TaskRun taskRunLive;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        RemoteTask remoteTask = get(id);
        if (((remoteTask != null ? remoteTask.getState() : null) instanceof TaskState.Running) && (taskRunLive = live(id)) != null) {
            return taskRunLive.steerRemote(text);
        }
        return null;
    }

    private final TaskRun live(String id) {
        Object next;
        Iterator<T> it = this.runs.invoke().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((TaskRun) next).getMcpExternalId(), id)) {
                return (TaskRun) next;
            }
        }
        next = null;
        return (TaskRun) next;
    }

    @Override // com.wangzan101.mika.task.RemoteRunIndex
    public RemoteTask task(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return get(id);
    }

    @Override // com.wangzan101.mika.task.RemoteRunIndex
    public String rememberedRunId(String taskId) {
        StateFlow<String> runId;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        String strRunId$default = RemoteTaskReceipts.runId$default(getReceipts(), taskId, null, 2, null);
        if (strRunId$default != null) {
            return strRunId$default;
        }
        TaskRun taskRunLive = live(taskId);
        if (taskRunLive == null || (runId = taskRunLive.getRunId()) == null) {
            return null;
        }
        return runId.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String rememberedRunOwned(String owner, String taskId) throws IOException {
        StateFlow<String> runId;
        String strRunId = getReceipts().runId(taskId, owner);
        if (strRunId != null) {
            return strRunId;
        }
        TaskRun taskRunLive = live(taskId);
        if (taskRunLive == null || (runId = taskRunLive.getRunId()) == null) {
            return null;
        }
        return runId.getValue();
    }

    @Override // com.wangzan101.mika.task.RemoteRunIndex
    public RemoteTask taskForRun(String runId) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        return taskForRunOwned(null, runId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RemoteTask taskForRunOwned(String owner, String runId) throws RemoteTaskError, IOException {
        Object next;
        String strTaskIdForRun = getReceipts().taskIdForRun(runId, owner);
        RemoteTask owned = null;
        if (strTaskIdForRun == null) {
            Iterator<T> it = this.runs.invoke().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((TaskRun) next).getRunId().getValue(), runId));
            TaskRun taskRun = (TaskRun) next;
            strTaskIdForRun = taskRun != null ? taskRun.getMcpExternalId() : null;
            if (strTaskIdForRun == null) {
                return null;
            }
        }
        try {
            owned = owner == null ? get(strTaskIdForRun) : getOwned(owner, strTaskIdForRun);
            return owned;
        } catch (RemoteTaskError e) {
            if (e.getCode() == RemoteTaskError.Code.GONE) {
                return owned;
            }
            throw e;
        }
    }

    public final void rememberRun(String taskId, String runId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(runId, "runId");
        if (RunRecordExport.INSTANCE.getRUN_ID().matches(runId)) {
            try {
                getReceipts().rememberRun(taskId, runId);
            } catch (SQLiteException e) {
                Log.w(TAG, "could not remember run id", e);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00be  */
    private final RemoteTask current(RemoteTask task) throws IOException, RemoteTaskError.General {
        ArrayList files;
        String str;
        StateFlow<TaskState> state;
        StateFlow<String> runId;
        StateFlow<List<SharedFile>> sharedFiles;
        List<SharedFile> value;
        PendingEnd pendingEnd = this.unsaved.get(task.getId());
        if (pendingEnd != null) {
            try {
                RemoteTaskReceipts.finish$default(getReceipts(), task.getId(), pendingEnd.getState(), pendingEnd.getSteers(), false, pendingEnd.getRunId(), 8, null);
                getReceipts().saveFiles(task.getId(), pendingEnd.getFiles());
                this.unsaved.remove(task.getId());
                RemoteTask remoteTaskFind = getReceipts().find(task.getId(), (30 & 2) != 0 ? null : null, (30 & 4) != 0 ? null : null, (30 & 8) != 0 ? null : null, (30 & 16) != 0 ? null : null);
                if (remoteTaskFind != null) {
                    return remoteTaskFind;
                }
                throw new IllegalStateException("Required value was null.".toString());
            } catch (SQLiteException unused) {
                throw new RemoteTaskError.General(RemoteTaskError.Code.UNAVAILABLE, "The task result could not be saved. Check phone storage and query this ID again.");
            }
        }
        TaskRun taskRunLive = live(task.getId());
        if (taskRunLive == null || (sharedFiles = taskRunLive.getSharedFiles()) == null || (value = sharedFiles.getValue()) == null) {
            files = task.getFiles();
        } else {
            List<SharedFile> list = value;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(PhoneTaskFilesKt.remoteFile((SharedFile) it.next()));
            }
            files = arrayList;
            if (files.isEmpty()) {
                files = null;
            }
            if (files == null) {
                files = task.getFiles();
            }
        }
        List<TaskFile> list2 = files;
        String runId2 = task.getRunId();
        if (runId2 != null) {
            str = runId2;
        } else if (taskRunLive == null || (runId = taskRunLive.getRunId()) == null) {
            str = null;
        } else {
            runId2 = runId.getValue();
            str = runId2;
        }
        RemoteTask remoteTaskCopy = task.copy((319 & 1) != 0 ? task.id : null, (319 & 2) != 0 ? task.conversation : null, (319 & 4) != 0 ? task.goal : null, (319 & 8) != 0 ? task.createdAtMs : 0L, (319 & 16) != 0 ? task.state : null, (319 & 32) != 0 ? task.steers : null, (319 & 64) != 0 ? task.runId : str, (319 & 128) != 0 ? task.files : list2, (319 & 256) != 0 ? task.owner : null);
        if (task.getState() != null) {
            return remoteTaskCopy;
        }
        if (taskRunLive == null && this.clock.invoke().longValue() - task.getCreatedAtMs() > 120000) {
            TaskState.Failed failed = new TaskState.Failed("The task never started on the phone.", FailKind.Environment, null, 4, null);
            if (RemoteTaskReceipts.finish$default(getReceipts(), task.getId(), failed, CollectionsKt.emptyList(), true, null, 16, null)) {
                return remoteTaskCopy.copy((319 & 1) != 0 ? remoteTaskCopy.id : null, (319 & 2) != 0 ? remoteTaskCopy.conversation : null, (319 & 4) != 0 ? remoteTaskCopy.goal : null, (319 & 8) != 0 ? remoteTaskCopy.createdAtMs : 0L, (319 & 16) != 0 ? remoteTaskCopy.state : failed, (319 & 32) != 0 ? remoteTaskCopy.steers : null, (319 & 64) != 0 ? remoteTaskCopy.runId : null, (319 & 128) != 0 ? remoteTaskCopy.files : null, (319 & 256) != 0 ? remoteTaskCopy.owner : null);
            }
        }
        TaskState.Running value2 = (taskRunLive == null || (state = taskRunLive.getState()) == null) ? null : state.getValue();
        if (value2 instanceof TaskState.Terminal) {
            value2 = new TaskState.Running(0, "Finishing the task.", null, null, null, null, null, null, 252, null);
        }
        TaskState taskState = value2;
        List listRemoteSteers$default = taskRunLive != null ? TaskCenterStateKt.remoteSteers$default(taskRunLive.getSteers().getValue(), false, 2, null) : null;
        return remoteTaskCopy.copy((319 & 1) != 0 ? remoteTaskCopy.id : null, (319 & 2) != 0 ? remoteTaskCopy.conversation : null, (319 & 4) != 0 ? remoteTaskCopy.goal : null, (319 & 8) != 0 ? remoteTaskCopy.createdAtMs : 0L, (319 & 16) != 0 ? remoteTaskCopy.state : taskState, (319 & 32) != 0 ? remoteTaskCopy.steers : listRemoteSteers$default == null ? CollectionsKt.emptyList() : listRemoteSteers$default, (319 & 64) != 0 ? remoteTaskCopy.runId : null, (319 & 128) != 0 ? remoteTaskCopy.files : null, (319 & 256) != 0 ? remoteTaskCopy.owner : null);
    }

    public final synchronized AutoCloseable attach(String id, RunEventBus source) {
        RunEventBus runEventBus;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(source, "source");
        runEventBus = this.buses.get(RunId.m7853boximpl(RunId.m7854constructorimpl(id)));
        return runEventBus != null ? source.subscribe(runEventBus) : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ended$default(RemoteTaskHub remoteTaskHub, String str, TaskState taskState, List list, String str2, List list2, int i, Object obj) {
        if ((i & 8) != 0) {
            str2 = null;
        }
        String str3 = str2;
        if ((i & 16) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        remoteTaskHub.ended(str, taskState, list, str3, list2);
    }

    public final synchronized void ended(String id, TaskState end, List<SteerNote> steers, String runId, List<SharedFile> files) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(steers, "steers");
        Intrinsics.checkNotNullParameter(files, "files");
        if (!(end instanceof TaskState.Terminal)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        PendingEnd pendingEnd = this.unsaved.get(id);
        if (pendingEnd == null) {
            pendingEnd = new PendingEnd((TaskState.Terminal) end, TaskCenterStateKt.remoteSteers(steers, true), runId, files);
        }
        try {
            RemoteTaskReceipts.finish$default(getReceipts(), id, pendingEnd.getState(), pendingEnd.getSteers(), false, pendingEnd.getRunId(), 8, null);
            getReceipts().saveFiles(id, pendingEnd.getFiles());
            this.unsaved.remove(id);
        } catch (SQLiteException e) {
            this.unsaved.put(id, pendingEnd);
            Log.e(TAG, "Could not commit remote task result", e);
        }
        RunEventBus runEventBusRemove = this.buses.remove(RunId.m7853boximpl(RunId.m7854constructorimpl(id)));
        if (runEventBusRemove != null) {
            long jLongValue = this.clock.invoke().longValue();
            String simpleName = Reflection.getOrCreateKotlinClass(end.getClass()).getSimpleName();
            if (simpleName == null) {
                simpleName = "";
            }
            runEventBusRemove.event(new RunEvent.State(jLongValue, "mcp_task_ended", simpleName));
        }
    }

    /* JADX INFO: compiled from: RemoteTaskHub.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/task/RemoteTaskHub$Companion;", "", "<init>", "()V", "TAG", "", "LOST_MS", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
