package com.wangzan101.mika.core.remote;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RemoteTaskService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0004\u0018\u0000 62\u00020\u0001:\u00016B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ6\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00152\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0019J\u000e\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0015J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u00192\b\b\u0002\u0010\u001d\u001a\u00020\u001eJ\u001c\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0015J\u000e\u0010\"\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020\u0015J \u0010$\u001a\u00020%2\u0006\u0010\u001b\u001a\u00020\u00152\b\b\u0002\u0010&\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010'J\u0016\u0010(\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u0015J\u0016\u0010*\u001a\u00020+2\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u0015J\u000e\u0010,\u001a\u00020-2\u0006\u0010\u001b\u001a\u00020\u0015J \u0010.\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\u00152\u0006\u00100\u001a\u00020\u00152\u0006\u00101\u001a\u00020\u001eH\u0002J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u0015H\u0002J\u0010\u00105\u001a\u0002032\u0006\u00104\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u00067"}, d2 = {"Lcom/wangzan101/mika/core/remote/RemoteTaskService;", "", "tasks", "Lcom/wangzan101/mika/core/remote/RemoteTasks;", "pollMs", "", "records", "Lcom/wangzan101/mika/core/remote/RunExportSource;", "<init>", "(Lcom/wangzan101/mika/core/remote/RemoteTasks;JLcom/wangzan101/mika/core/remote/RunExportSource;)V", "fileAccess", "Lcom/wangzan101/mika/core/remote/RemoteTaskFiles;", "getFileAccess", "()Lcom/wangzan101/mika/core/remote/RemoteTaskFiles;", "exportEnabled", "", "getExportEnabled", "()Z", RootControl.KEY_START, "Lcom/wangzan101/mika/core/remote/RemoteTask;", TaskService.EXTRA_GOAL, "", TaskService.EXTRA_CONVERSATION, "requestId", "attachments", "", "get", "id", "list", "limit", "", "page", "Lcom/wangzan101/mika/core/remote/RemoteTaskPage;", "before", "export", "Lcom/wangzan101/mika/core/remote/RunRecordExport$Payload;", "wait", "Lcom/wangzan101/mika/core/remote/RemoteWait;", "timeoutS", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", TaskService.EXTRA_ANSWER, "text", "steer", "Lcom/wangzan101/mika/core/remote/RemoteSteerReceipt;", "cancel", "Lcom/wangzan101/mika/core/remote/RemoteCancellation;", "required", "value", "name", "max", "invalid", "", "message", "conflict", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RemoteTaskService {
    private static final String CONVERSATION_PREFIX = "mcp-";
    public static final int DEFAULT_LIST = 10;
    public static final int DEFAULT_WAIT_S = 30;
    public static final int MAX_ANSWER = 2000;
    public static final int MAX_GOAL = 4000;
    public static final int MAX_LIST = 50;
    public static final int MAX_STEER = 4000;
    public static final int MAX_WAIT_S = 50;
    private final long pollMs;
    private final RunExportSource records;
    private final RemoteTasks tasks;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex ID = new Regex("[A-Za-z0-9_-]+");

    /* JADX INFO: renamed from: com.wangzan101.mika.core.remote.RemoteTaskService$wait$1, reason: invalid class name */
    /* JADX INFO: compiled from: RemoteTaskService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.remote.RemoteTaskService", f = "RemoteTaskService.kt", i = {0, 0, 0, 0, 0, 0}, l = {81}, m = "wait", n = {"first", MainScreenWatch.KEY_FROM, MainScreenWatch.KEY_NOW, "timeoutS", "waited", "interval"}, s = {"L$0", "L$1", "L$2", "I$0", "J$0", "J$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemoteTaskService.this.wait(null, 0, this);
        }
    }

    public RemoteTaskService(RemoteTasks tasks, long j, RunExportSource runExportSource) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        this.tasks = tasks;
        this.pollMs = j;
        this.records = runExportSource;
        if (j <= 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public /* synthetic */ RemoteTaskService(RemoteTasks remoteTasks, long j, RunExportSource runExportSource, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(remoteTasks, (i & 2) != 0 ? 250L : j, (i & 4) != 0 ? null : runExportSource);
    }

    public final RemoteTaskFiles getFileAccess() {
        return this.tasks.getFileAccess();
    }

    public final boolean getExportEnabled() {
        return this.records != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RemoteTask start$default(RemoteTaskService remoteTaskService, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            list = CollectionsKt.emptyList();
        }
        return remoteTaskService.start(str, str2, str3, list);
    }

    public final RemoteTask start(String goal, String conversation, String requestId, List<String> attachments) throws RemoteTaskError.BadConversation, RemoteTaskError.General {
        String string;
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        List<String> list = attachments;
        String strRequired = (list.isEmpty() || !StringsKt.isBlank(goal)) ? required(goal, TaskService.EXTRA_GOAL, 4000) : "";
        if (!list.isEmpty() && getFileAccess() == null) {
            invalid("This phone does not support task attachments");
            throw new KotlinNothingValueException();
        }
        String str = null;
        if (conversation != null && (string = StringsKt.trim((CharSequence) conversation).toString()) != null && string.length() > 0) {
            str = string;
        }
        if (str != null && !INSTANCE.isConversation(str)) {
            throw new RemoteTaskError.BadConversation();
        }
        if (requestId != null && !INSTANCE.isUuid(requestId)) {
            invalid("request_id must be a canonical lowercase UUID");
            throw new KotlinNothingValueException();
        }
        List<String> list2 = attachments;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (!ID.matches((String) it.next())) {
                    invalid("Invalid attachment ID");
                    throw new KotlinNothingValueException();
                }
            }
        }
        StartOutcome startOutcomeStart = this.tasks.start(strRequired, str, requestId, attachments);
        if (startOutcomeStart instanceof StartOutcome.Started) {
            return ((StartOutcome.Started) startOutcomeStart).getTask();
        }
        if (startOutcomeStart instanceof StartOutcome.Refused) {
            throw new RemoteTaskError.General(RemoteTaskError.Code.UNAVAILABLE, ((StartOutcome.Refused) startOutcomeStart).getMessage());
        }
        throw new NoWhenBranchMatchedException();
    }

    public final RemoteTask get(String id) throws RemoteTaskError.NoSuchTask, RemoteTaskError.General {
        Intrinsics.checkNotNullParameter(id, "id");
        String string = StringsKt.trim((CharSequence) id).toString();
        if (string.length() == 0) {
            invalid("task_id is required and must be a string");
            throw new KotlinNothingValueException();
        }
        RemoteTask remoteTask = this.tasks.get(string);
        if (remoteTask != null) {
            return remoteTask;
        }
        throw new RemoteTaskError.NoSuchTask(string);
    }

    public static /* synthetic */ List list$default(RemoteTaskService remoteTaskService, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 10;
        }
        return remoteTaskService.list(i);
    }

    public final List<RemoteTask> list(int limit) throws RemoteTaskError.General {
        if (1 > limit || limit >= 51) {
            invalid("limit must be between 1 and 50");
            throw new KotlinNothingValueException();
        }
        return this.tasks.list(limit);
    }

    public static /* synthetic */ RemoteTaskPage page$default(RemoteTaskService remoteTaskService, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 10;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return remoteTaskService.page(i, str);
    }

    public final RemoteTaskPage page(int limit, String before) {
        if (1 > limit || limit >= 51) {
            invalid("limit must be between 1 and 50");
            throw new KotlinNothingValueException();
        }
        if (before == null || (before.length() != 0 && before.length() <= 256)) {
            return this.tasks.page(limit, before);
        }
        invalid("Invalid pagination cursor");
        throw new KotlinNothingValueException();
    }

    public final RunRecordExport.Payload export(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        RunExportSource runExportSource = this.records;
        if (runExportSource == null) {
            throw new RemoteTaskError.General(RemoteTaskError.Code.UNAVAILABLE, "Run export is unavailable");
        }
        RunExportLookup runExportLookupLoad = runExportSource.load(StringsKt.trim((CharSequence) id).toString());
        if (Intrinsics.areEqual(runExportLookupLoad, RunExportLookup.Missing.INSTANCE)) {
            throw new RemoteTaskError.NoSuchRecord(id);
        }
        if (runExportLookupLoad instanceof RunExportLookup.Gone) {
            RunExportLookup.Gone gone = (RunExportLookup.Gone) runExportLookupLoad;
            throw new RemoteTaskError.General(RemoteTaskError.Code.GONE, "Run record " + gone.getRunId() + " for task " + gone.getTaskId() + " is no longer available");
        }
        if (runExportLookupLoad instanceof RunExportLookup.Found) {
            return RunRecordExport.INSTANCE.of(((RunExportLookup.Found) runExportLookupLoad).getRecord());
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ Object wait$default(RemoteTaskService remoteTaskService, String str, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 30;
        }
        return remoteTaskService.wait(str, i, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0078  */
    /* JADX WARN: Code duplicated, block: B:25:0x0090  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00a9 -> B:28:0x00ac). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object wait(java.lang.String r16, int r17, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.remote.RemoteWait> r18) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.remote.RemoteTaskService.wait(java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String answer(String id, String text) throws RemoteTaskError.NoSuchTask, RemoteTaskError.QuestionClosed, RemoteTaskError.NeedsPhone, RemoteTaskError.General {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        RemoteTask remoteTask = get(id);
        String strRequired = required(text, "text", 2000);
        String strOf = RemoteStatus.INSTANCE.of(remoteTask.getState());
        if (!Intrinsics.areEqual(strOf, RemoteStatus.WAITING_FOR_ANSWER)) {
            if (Intrinsics.areEqual(strOf, RemoteStatus.WAITING_ON_PHONE)) {
                throw new RemoteTaskError.NeedsPhone();
            }
            conflict("Task " + remoteTask.getId() + " is not waiting for an answer (status " + RemoteStatus.INSTANCE.of(remoteTask.getState()) + ").");
            throw new KotlinNothingValueException();
        }
        if (!this.tasks.answer(remoteTask.getId(), strRequired)) {
            throw new RemoteTaskError.QuestionClosed();
        }
        return remoteTask.getId();
    }

    public final RemoteSteerReceipt steer(String id, String text) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        RemoteTask remoteTask = get(id);
        String strRequired = required(text, "text", 4000);
        String strOf = RemoteStatus.INSTANCE.of(remoteTask.getState());
        if (Intrinsics.areEqual(strOf, RemoteStatus.WAITING_ON_PHONE)) {
            throw new RemoteTaskError.NeedsPhone();
        }
        if (!Intrinsics.areEqual(strOf, "running")) {
            conflict("Task " + remoteTask.getId() + " is not running (status " + strOf + "). Answer an open question or wait for it to run; steering does not start or resume a task.");
            throw new KotlinNothingValueException();
        }
        String strSteer = this.tasks.steer(remoteTask.getId(), strRequired);
        if (strSteer == null) {
            conflict("The task no longer accepts instructions; check its status. No new task was started.");
            throw new KotlinNothingValueException();
        }
        return new RemoteSteerReceipt(remoteTask.getId(), strSteer);
    }

    public final RemoteCancellation cancel(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        RemoteTask remoteTask = get(id);
        String strOf = RemoteStatus.INSTANCE.of(remoteTask.getState());
        return RemoteStatus.INSTANCE.finished(strOf) ? new RemoteCancellation(remoteTask.getId(), false, strOf) : new RemoteCancellation(remoteTask.getId(), this.tasks.cancel(remoteTask.getId()), null, 4, null);
    }

    private final String required(String value, String name, int max) throws RemoteTaskError.General {
        String string = StringsKt.trim((CharSequence) value).toString();
        if (string.length() == 0) {
            invalid(name + " is required and must be a non-empty string");
            throw new KotlinNothingValueException();
        }
        if (string.length() <= max) {
            return string;
        }
        invalid(name + " is too long (at most " + max + " characters)");
        throw new KotlinNothingValueException();
    }

    private final Void invalid(String message) throws RemoteTaskError.General {
        throw new RemoteTaskError.General(RemoteTaskError.Code.INVALID_ARGUMENT, message);
    }

    private final Void conflict(String message) throws RemoteTaskError.General {
        throw new RemoteTaskError.General(RemoteTaskError.Code.CONFLICT, message);
    }

    /* JADX INFO: compiled from: RemoteTaskService.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0010\u001a\u00020\rJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\rH\u0002J\u000e\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/remote/RemoteTaskService$Companion;", "", "<init>", "()V", "DEFAULT_WAIT_S", "", "MAX_WAIT_S", "DEFAULT_LIST", "MAX_LIST", "MAX_GOAL", "MAX_ANSWER", "MAX_STEER", "CONVERSATION_PREFIX", "", "ID", "Lkotlin/text/Regex;", "newConversation", "isUuid", "", "id", "isConversation", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String newConversation() {
            return RemoteTaskService.CONVERSATION_PREFIX + UUID.randomUUID();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isUuid(String id) {
            Object objM9749constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(Intrinsics.areEqual(UUID.fromString(id).toString(), id)));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = false;
            }
            return ((Boolean) objM9749constructorimpl).booleanValue();
        }

        public final boolean isConversation(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return StringsKt.startsWith$default(id, RemoteTaskService.CONVERSATION_PREFIX, false, 2, (Object) null) && isUuid(StringsKt.removePrefix(id, (CharSequence) RemoteTaskService.CONVERSATION_PREFIX));
        }
    }
}
