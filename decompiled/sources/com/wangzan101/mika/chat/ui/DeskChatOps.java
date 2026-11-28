package com.wangzan101.mika.chat.ui;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.BranchWorkspace;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.RetryAttachmentResult;
import com.wangzan101.mika.chat.RetryAttachmentStatus;
import com.wangzan101.mika.core.agent.DeskTurn;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.agent.UserWords;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.frontdesk.DeskBrain;
import com.wangzan101.mika.core.frontdesk.DeskEvent;
import com.wangzan101.mika.core.frontdesk.DeskLinesKt;
import com.wangzan101.mika.core.frontdesk.DeskReport;
import com.wangzan101.mika.core.frontdesk.DeskSurface;
import com.wangzan101.mika.core.frontdesk.DeskTaskView;
import com.wangzan101.mika.core.frontdesk.DeskToolExecutor;
import com.wangzan101.mika.core.frontdesk.DeskTools;
import com.wangzan101.mika.core.frontdesk.DeskWords;
import com.wangzan101.mika.core.frontdesk.ReplyContext;
import com.wangzan101.mika.frontdesk.DeskNotifier;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.Problem;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: compiled from: DeskChatOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0002\u001c9\b\u0001\u0018\u0000 X2\u00020\u0001:\u0001XB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u0003J8\u0010 \u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u00032\u0018\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020&0%0$2\u0006\u0010'\u001a\u00020\u0003JD\u0010(\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020&0%\u0018\u00010$2\u0006\u0010)\u001a\u00020\u00032\u0018\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020&0%0$H\u0082@¢\u0006\u0002\u0010*J\u0016\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020-H\u0096@¢\u0006\u0002\u0010.J\u001e\u0010/\u001a\u00020\u001a2\u0006\u00100\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003H\u0082@¢\u0006\u0002\u00101J.\u00102\u001a\u00020!2\u0006\u00103\u001a\u0002042\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u00032\u0006\u00106\u001a\u00020&H\u0082@¢\u0006\u0002\u00107J7\u00108\u001a\u0002092\u0006\u00105\u001a\u00020\u00032\n\u0010:\u001a\u00060;j\u0002`<2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00030>2\u0006\u0010?\u001a\u00020\u0014H\u0002¢\u0006\u0002\u0010@J\u0016\u0010A\u001a\u00020!2\u0006\u00103\u001a\u000204H\u0082@¢\u0006\u0002\u0010BJ\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010C\u001a\u00020DH\u0082@¢\u0006\u0002\u0010EJ\u0010\u0010F\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003H\u0002J\u0010\u0010G\u001a\u00020\u00032\u0006\u0010,\u001a\u00020-H\u0002J\u001c\u0010H\u001a\u0004\u0018\u00010\u00032\u0006\u0010I\u001a\u00020\u00032\b\u00100\u001a\u0004\u0018\u00010\u0003H\u0002J$\u0010J\u001a\u00020!2\u0006\u00105\u001a\u00020\u00032\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020M0LH\u0002J\u0010\u0010N\u001a\u00020!2\u0006\u00105\u001a\u00020\u0003H\u0002J\u0010\u0010I\u001a\u00020!2\u0006\u0010O\u001a\u00020\u0003H\u0002J\u0016\u0010P\u001a\u00020!2\u0006\u0010Q\u001a\u00020RH\u0082@¢\u0006\u0002\u0010SJ\b\u0010T\u001a\u00020\u0003H\u0002J\u0016\u0010U\u001a\u0004\u0018\u00010\u0003*\u00020V2\u0006\u0010W\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001d¨\u0006Y"}, d2 = {"Lcom/wangzan101/mika/chat/ui/DeskChatOps;", "Lcom/wangzan101/mika/core/frontdesk/DeskSurface;", TerminalActivity.EXTRA_CONVERSATION, "", "vm", "Lcom/wangzan101/mika/chat/ui/ChatViewModel;", "session", "Lcom/wangzan101/mika/chat/ui/ChatSession;", "deps", "Lcom/wangzan101/mika/chat/ui/DeskChatDeps;", "page", "Lcom/wangzan101/mika/chat/ui/ChatDesk;", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/chat/ui/ChatViewModel;Lcom/wangzan101/mika/chat/ui/ChatSession;Lcom/wangzan101/mika/chat/ui/DeskChatDeps;Lcom/wangzan101/mika/chat/ui/ChatDesk;)V", "_ui", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/chat/ui/ChatUi;", "turns", "Lkotlinx/coroutines/sync/Mutex;", "executor", "Lcom/wangzan101/mika/core/frontdesk/DeskToolExecutor;", "reportExecutor", "said", "Ljava/util/concurrent/CopyOnWriteArrayList;", "current", "named", "", "words", "com/wangzan101/mika/chat/ui/DeskChatOps$words$1", "Lcom/wangzan101/mika/chat/ui/DeskChatOps$words$1;", "send", "text", "sendFiles", "", TaskService.EXTRA_GOAL, "files", "", "Lkotlin/Pair;", "", TerminalActivity.EXTRA_TITLE, "copyFiles", "child", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deliver", "report", "Lcom/wangzan101/mika/core/frontdesk/DeskReport;", "(Lcom/wangzan101/mika/core/frontdesk/DeskReport;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", "taskId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", TaskService.EXTRA_ANSWER, "brain", "Lcom/wangzan101/mika/core/frontdesk/DeskBrain;", "runId", "startedAt", "(Lcom/wangzan101/mika/core/frontdesk/DeskBrain;Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "context", "com/wangzan101/mika/chat/ui/DeskChatOps$context$1", TaskService.KEY_REPLY, "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "tasks", "", "exec", "(Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/List;Lcom/wangzan101/mika/core/frontdesk/DeskToolExecutor;)Lcom/wangzan101/mika/chat/ui/DeskChatOps$context$1;", "prepare", "(Lcom/wangzan101/mika/core/frontdesk/DeskBrain;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "check", "Lcom/wangzan101/mika/core/frontdesk/DeskWords;", "(Lcom/wangzan101/mika/core/frontdesk/DeskWords;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "remember", "noticeText", "toolLabel", "name", "update", "change", "Lkotlin/Function1;", "Lcom/wangzan101/mika/chat/ui/Exchange;", "remove", "first", "persist", "turn", "Lcom/wangzan101/mika/core/agent/Turn;", "(Lcom/wangzan101/mika/core/agent/Turn;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newRunId", "string", "Lkotlinx/serialization/json/JsonObject;", "key", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeskChatOps implements DeskSurface {
    public static final String RUN_PREFIX = "desk:";
    private final MutableStateFlow<ChatUi> _ui;
    private final String conversationId;
    private volatile String current;
    private final DeskChatDeps deps;
    private DeskToolExecutor executor;
    private volatile boolean named;
    private final ChatDesk page;
    private DeskToolExecutor reportExecutor;
    private final CopyOnWriteArrayList<String> said;
    private final Mutex turns;
    private final ChatViewModel vm;
    private final DeskChatOps$words$1 words;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.DeskChatOps$answer$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeskChatOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.DeskChatOps", f = "DeskChatOps.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3}, l = {305, StatusLine.HTTP_TEMP_REDIRECT, StatusLine.HTTP_TEMP_REDIRECT, 311, 321}, m = TaskService.EXTRA_ANSWER, n = {"brain", "text", "runId", TaskService.KEY_REPLY, "tasks", "failure", "startedAt", "text", "runId", TaskService.KEY_REPLY, "tasks", "failure", "startedAt", "text", "runId", TaskService.KEY_REPLY, "tasks", "failure", "startedAt", "e"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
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
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeskChatOps.this.answer(null, null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.DeskChatOps$copyFiles$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeskChatOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.DeskChatOps", f = "DeskChatOps.kt", i = {0}, l = {237}, m = "copyFiles", n = {"files"}, s = {"L$0"})
    static final class C12121 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12121(Continuation<? super C12121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeskChatOps.this.copyFiles(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.DeskChatOps$deliver$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeskChatOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.DeskChatOps", f = "DeskChatOps.kt", i = {0, 0, 0, 1, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 6}, l = {432, 252, 443, 269, 270, 270, 281}, m = "deliver", n = {"report", NotificationCompat.CATEGORY_EVENT, "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "report", "brain", "$this$withLock_u24default$iv", "report", "brain", "$this$withLock_u24default$iv", "runId", TaskService.KEY_REPLY, "tasks", "startedAt", "$this$withLock_u24default$iv", "runId", TaskService.KEY_REPLY, "tasks", "startedAt", "$this$withLock_u24default$iv", "runId", TaskService.KEY_REPLY, "tasks", "startedAt", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0"})
    static final class C12131 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C12131(Continuation<? super C12131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeskChatOps.this.deliver(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.DeskChatOps$executor$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeskChatOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.DeskChatOps", f = "DeskChatOps.kt", i = {0}, l = {358}, m = "executor", n = {"report"}, s = {"I$0"})
    static final class C12141 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        C12141(Continuation<? super C12141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeskChatOps.this.executor(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.DeskChatOps$prepare$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeskChatOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.DeskChatOps", f = "DeskChatOps.kt", i = {0}, l = {349}, m = "prepare", n = {"brain"}, s = {"L$0"})
    static final class C12161 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12161(Continuation<? super C12161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeskChatOps.this.prepare(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.DeskChatOps$result$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeskChatOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.DeskChatOps", f = "DeskChatOps.kt", i = {}, l = {296}, m = "result", n = {}, s = {})
    static final class C12171 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C12171(Continuation<? super C12171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeskChatOps.this.result(null, null, this);
        }
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [com.wangzan101.mika.chat.ui.DeskChatOps$words$1] */
    public DeskChatOps(String conversationId, ChatViewModel vm, ChatSession session, DeskChatDeps deps, ChatDesk page) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(deps, "deps");
        Intrinsics.checkNotNullParameter(page, "page");
        this.conversationId = conversationId;
        this.vm = vm;
        this.deps = deps;
        this.page = page;
        this._ui = session.get_ui();
        this.turns = MutexKt.Mutex$default(false, 1, null);
        this.said = new CopyOnWriteArrayList<>();
        this.words = new DeskWords() { // from class: com.wangzan101.mika.chat.ui.DeskChatOps$words$1
            @Override // com.wangzan101.mika.core.frontdesk.DeskWords
            public String said(String fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                String string = StringsKt.trim((CharSequence) fragment).toString();
                Object obj = null;
                if (string.length() == 0) {
                    return null;
                }
                String str = string;
                String str2 = this.this$0.current;
                if (str2 != null) {
                    if (!StringsKt.contains$default((CharSequence) str2, (CharSequence) str, false, 2, (Object) null)) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        return str2;
                    }
                }
                CopyOnWriteArrayList copyOnWriteArrayList = this.this$0.said;
                ListIterator listIterator = copyOnWriteArrayList.listIterator(copyOnWriteArrayList.size());
                while (listIterator.hasPrevious()) {
                    Object objPrevious = listIterator.previous();
                    String str3 = (String) objPrevious;
                    Intrinsics.checkNotNull(str3);
                    if (StringsKt.contains$default((CharSequence) str3, (CharSequence) str, false, 2, (Object) null)) {
                        obj = objPrevious;
                        break;
                    }
                }
                return (String) obj;
            }

            @Override // com.wangzan101.mika.core.frontdesk.DeskWords
            public String saidNow(String fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                String string = StringsKt.trim((CharSequence) fragment).toString();
                if (string.length() == 0) {
                    return null;
                }
                String str = string;
                String str2 = this.this$0.current;
                if (str2 == null || !StringsKt.contains$default((CharSequence) str2, (CharSequence) str, false, 2, (Object) null)) {
                    return null;
                }
                return str2;
            }
        };
    }

    public final boolean send(String text) {
        ChatUi value;
        ChatUi chatUiCopy;
        ChatUi value2;
        ChatUi chatUi;
        Intrinsics.checkNotNullParameter(text, "text");
        DeskBrain deskBrainInvoke = this.deps.getBrain().invoke(this.conversationId);
        if (deskBrainInvoke == null) {
            MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
            do {
                value2 = mutableStateFlow.getValue();
                chatUi = value2;
            } while (!mutableStateFlow.compareAndSet(value2, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : CollectionsKt.listOf(Problem.NoModel.INSTANCE), (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
            return false;
        }
        remember(text);
        name(text);
        String strNewRunId = newRunId();
        long jLongValue = this.vm.getClock$app_release().invoke().longValue();
        Exchange exchange = new Exchange(text, CollectionsKt.emptyList(), ExchangeStatus.Working.INSTANCE, true, strNewRunId, false, null, null, null, null, null, null, null, jLongValue, null, null, null, null, null, null, null, null, null, "", null, null, null, null, 260038624, null);
        MutableStateFlow<ChatUi> mutableStateFlow2 = this._ui;
        do {
            value = mutableStateFlow2.getValue();
            chatUiCopy = value;
            if (chatUiCopy.getConversationId() == null || Intrinsics.areEqual(chatUiCopy.getConversationId(), this.conversationId)) {
                chatUiCopy = chatUiCopy.copy((512 & 1) != 0 ? chatUiCopy.conversationId : this.conversationId, (512 & 2) != 0 ? chatUiCopy.exchanges : CollectionsKt.plus((Collection<? extends Exchange>) chatUiCopy.getExchanges(), exchange), (512 & 4) != 0 ? chatUiCopy.projectId : null, (512 & 8) != 0 ? chatUiCopy.blocked : null, (512 & 16) != 0 ? chatUiCopy.pip : null, (512 & 32) != 0 ? chatUiCopy.composer : null, (512 & 64) != 0 ? chatUiCopy.queued : null, (512 & 128) != 0 ? chatUiCopy.deskTasks : null, (512 & 256) != 0 ? chatUiCopy.takeoverStage : null, (512 & 512) != 0 ? chatUiCopy.attachEnabled : false, (512 & 1024) != 0 ? chatUiCopy.input : null, (512 & 2048) != 0 ? chatUiCopy.attachments : null, (512 & 4096) != 0 ? chatUiCopy.importing : false, (512 & 8192) != 0 ? chatUiCopy.rejectedAttachments : null, (512 & 16384) != 0 ? chatUiCopy.overLimit : 0, (512 & 32768) != 0 ? chatUiCopy.sharedDraft : null, (512 & 65536) != 0 ? chatUiCopy.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUiCopy.quote : null);
            }
        } while (!mutableStateFlow2.compareAndSet(value, chatUiCopy));
        BuildersKt__Builders_commonKt.launch$default(this.vm.getScope(), null, null, new C12183(deskBrainInvoke, text, strNewRunId, jLongValue, null), 3, null);
        return true;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.DeskChatOps$send$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeskChatOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.DeskChatOps$send$3", f = "DeskChatOps.kt", i = {0, 1}, l = {432, 197}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    static final class C12183 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DeskBrain $brain;
        final /* synthetic */ String $runId;
        final /* synthetic */ long $startedAt;
        final /* synthetic */ String $text;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12183(DeskBrain deskBrain, String str, String str2, long j, Continuation<? super C12183> continuation) {
            super(2, continuation);
            this.$brain = deskBrain;
            this.$text = str;
            this.$runId = str2;
            this.$startedAt = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DeskChatOps.this.new C12183(this.$brain, this.$text, this.$runId, this.$startedAt, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12183) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Mutex mutex;
            long j;
            DeskBrain deskBrain;
            String str;
            String str2;
            DeskChatOps deskChatOps;
            Throwable th;
            Mutex mutex2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    mutex = DeskChatOps.this.turns;
                    DeskChatOps deskChatOps2 = DeskChatOps.this;
                    DeskBrain deskBrain2 = this.$brain;
                    String str3 = this.$text;
                    String str4 = this.$runId;
                    j = this.$startedAt;
                    this.L$0 = mutex;
                    this.L$1 = deskChatOps2;
                    this.L$2 = deskBrain2;
                    this.L$3 = str3;
                    this.L$4 = str4;
                    this.J$0 = j;
                    this.label = 1;
                    if (mutex.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    deskBrain = deskBrain2;
                    str = str3;
                    str2 = str4;
                    deskChatOps = deskChatOps2;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mutex2 = (Mutex) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            Unit unit = Unit.INSTANCE;
                            mutex2.unlock(null);
                            return Unit.INSTANCE;
                        } catch (Throwable th2) {
                            th = th2;
                            mutex2.unlock(null);
                            throw th;
                        }
                    }
                    long j2 = this.J$0;
                    String str5 = (String) this.L$4;
                    String str6 = (String) this.L$3;
                    DeskBrain deskBrain3 = (DeskBrain) this.L$2;
                    DeskChatOps deskChatOps3 = (DeskChatOps) this.L$1;
                    Mutex mutex3 = (Mutex) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    mutex = mutex3;
                    j = j2;
                    deskBrain = deskBrain3;
                    deskChatOps = deskChatOps3;
                    str2 = str5;
                    str = str6;
                }
                this.L$0 = mutex;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 2;
                if (deskChatOps.answer(deskBrain, str, str2, j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex2 = mutex;
                Unit unit2 = Unit.INSTANCE;
                mutex2.unlock(null);
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                Mutex mutex4 = mutex;
                th = th3;
                mutex2 = mutex4;
                mutex2.unlock(null);
                throw th;
            }
        }
    }

    public final void sendFiles(String text, String goal, List<Pair<String, Long>> files, String title) {
        ChatUi value;
        ChatUi chatUiCopy;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(title, "title");
        String strRemember = remember(text);
        name(text);
        String strNewRunId = newRunId();
        long jLongValue = this.vm.getClock$app_release().invoke().longValue();
        Exchange exchange = new Exchange(goal, CollectionsKt.emptyList(), ExchangeStatus.Working.INSTANCE, true, strNewRunId, false, null, null, null, null, null, null, null, jLongValue, null, null, null, null, null, null, null, null, null, "", null, null, null, null, 260038624, null);
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        do {
            value = mutableStateFlow.getValue();
            chatUiCopy = value;
            if (chatUiCopy.getConversationId() == null || Intrinsics.areEqual(chatUiCopy.getConversationId(), this.conversationId)) {
                chatUiCopy = chatUiCopy.copy((512 & 1) != 0 ? chatUiCopy.conversationId : this.conversationId, (512 & 2) != 0 ? chatUiCopy.exchanges : CollectionsKt.plus((Collection<? extends Exchange>) chatUiCopy.getExchanges(), exchange), (512 & 4) != 0 ? chatUiCopy.projectId : null, (512 & 8) != 0 ? chatUiCopy.blocked : null, (512 & 16) != 0 ? chatUiCopy.pip : null, (512 & 32) != 0 ? chatUiCopy.composer : null, (512 & 64) != 0 ? chatUiCopy.queued : null, (512 & 128) != 0 ? chatUiCopy.deskTasks : null, (512 & 256) != 0 ? chatUiCopy.takeoverStage : null, (512 & 512) != 0 ? chatUiCopy.attachEnabled : false, (512 & 1024) != 0 ? chatUiCopy.input : null, (512 & 2048) != 0 ? chatUiCopy.attachments : null, (512 & 4096) != 0 ? chatUiCopy.importing : false, (512 & 8192) != 0 ? chatUiCopy.rejectedAttachments : null, (512 & 16384) != 0 ? chatUiCopy.overLimit : 0, (512 & 32768) != 0 ? chatUiCopy.sharedDraft : null, (512 & 65536) != 0 ? chatUiCopy.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUiCopy.quote : null);
            }
        } while (!mutableStateFlow.compareAndSet(value, chatUiCopy));
        BuildersKt__Builders_commonKt.launch$default(this.vm.getScope(), null, null, new C12192(strRemember, title, strNewRunId, files, text, goal, jLongValue, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.DeskChatOps$sendFiles$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeskChatOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.DeskChatOps$sendFiles$2", f = "DeskChatOps.kt", i = {2, 2, 2, 3}, l = {218, 218, 433, 230}, m = "invokeSuspend", n = {"failure", "tasks", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$0"})
    static final class C12192 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Pair<String, Long>> $files;
        final /* synthetic */ String $goal;
        final /* synthetic */ String $runId;
        final /* synthetic */ long $startedAt;
        final /* synthetic */ String $text;
        final /* synthetic */ String $title;
        final /* synthetic */ String $typed;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12192(String str, String str2, String str3, List<Pair<String, Long>> list, String str4, String str5, long j, Continuation<? super C12192> continuation) {
            super(2, continuation);
            this.$typed = str;
            this.$title = str2;
            this.$runId = str3;
            this.$files = list;
            this.$text = str4;
            this.$goal = str5;
            this.$startedAt = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DeskChatOps.this.new C12192(this.$typed, this.$title, this.$runId, this.$files, this.$text, this.$goal, this.$startedAt, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12192) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x009d  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a6  */
        /* JADX WARN: Code duplicated, block: B:42:0x00c4  */
        /* JADX WARN: Code duplicated, block: B:44:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:48:0x00d4 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:49:0x00d6  */
        /* JADX WARN: Code duplicated, block: B:51:0x00da  */
        /* JADX WARN: Code duplicated, block: B:52:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:55:0x0114 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:56:0x0115  */
        /* JADX WARN: Code duplicated, block: B:59:0x016b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:60:0x016c  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            JsonObject jsonObject;
            String strString;
            String strString2;
            final String str;
            final List listListOfNotNull;
            Mutex mutex;
            DeskChatOps deskChatOps;
            String str2;
            String str3;
            long j;
            String str4;
            DeskChatOps deskChatOps2;
            List list;
            String str5;
            String str6;
            long j2;
            Mutex mutex2;
            Turn turn;
            Object objExecutor;
            Object objDispatchWithFiles;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DeskChatOps deskChatOps3 = DeskChatOps.this;
                    this.label = 1;
                    objExecutor = deskChatOps3.executor(deskChatOps3.words, this);
                    if (objExecutor == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                mutex2 = (Mutex) this.L$0;
                                try {
                                    ResultKt.throwOnFailure(obj);
                                    Unit unit = Unit.INSTANCE;
                                    mutex2.unlock(null);
                                    return Unit.INSTANCE;
                                } catch (Throwable th) {
                                    th = th;
                                    mutex2.unlock(null);
                                    throw th;
                                }
                            }
                            j2 = this.J$0;
                            String str7 = (String) this.L$5;
                            String str8 = (String) this.L$4;
                            DeskChatOps deskChatOps4 = (DeskChatOps) this.L$3;
                            Mutex mutex3 = (Mutex) this.L$2;
                            List list2 = (List) this.L$1;
                            String str9 = (String) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            str5 = str7;
                            mutex = mutex3;
                            list = list2;
                            str6 = str9;
                            str4 = str8;
                            deskChatOps2 = deskChatOps4;
                            try {
                                turn = new Turn(str4, "", DeskTurn.STATUS, str6, str5, null, null, null, null, null, null, null, null, null, null, null, null, null, Boxing.boxLong(j2), null, null, null, list, null, 12320736, null);
                                this.L$0 = mutex;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.L$5 = null;
                                this.label = 4;
                                if (deskChatOps2.persist(turn, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                mutex2 = mutex;
                                Unit unit2 = Unit.INSTANCE;
                                mutex2.unlock(null);
                                return Unit.INSTANCE;
                            } catch (Throwable th2) {
                                th = th2;
                                mutex2 = mutex;
                                mutex2.unlock(null);
                                throw th;
                            }
                        }
                        ResultKt.throwOnFailure(obj);
                        objDispatchWithFiles = obj;
                        jsonObject = (JsonObject) objDispatchWithFiles;
                        if (jsonObject != null) {
                            strString = DeskChatOps.this.string(jsonObject, NotificationCompat.CATEGORY_STATUS);
                        } else {
                            strString = null;
                        }
                        if (jsonObject != null || (strString2 = DeskChatOps.this.string(jsonObject, "task_id")) == null || (!Intrinsics.areEqual(strString, "started") && !Intrinsics.areEqual(strString, "queued"))) {
                            strString2 = null;
                        }
                        if (strString2 == null) {
                            str = null;
                        } else if (jsonObject == null && (strString = DeskChatOps.this.string(jsonObject, HelperHandoff.KEY_REASON)) != null) {
                            str = strString;
                        } else if (strString == null) {
                            String strString3 = "dispatch_error";
                            str = strString3;
                        } else {
                            str = strString;
                        }
                        listListOfNotNull = CollectionsKt.listOfNotNull(strString2);
                        DeskChatOps.this.update(this.$runId, new Function1() { // from class: com.wangzan101.mika.chat.ui.DeskChatOps$sendFiles$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return DeskChatOps.C12192.invokeSuspend$lambda$1(str, listListOfNotNull, (Exchange) obj2);
                            }
                        });
                        mutex = DeskChatOps.this.turns;
                        deskChatOps = DeskChatOps.this;
                        str2 = this.$goal;
                        str3 = this.$runId;
                        j = this.$startedAt;
                        this.L$0 = str;
                        this.L$1 = listListOfNotNull;
                        this.L$2 = mutex;
                        this.L$3 = deskChatOps;
                        this.L$4 = str2;
                        this.L$5 = str3;
                        this.J$0 = j;
                        this.label = 3;
                        if (mutex.lock(null, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str4 = str2;
                        deskChatOps2 = deskChatOps;
                        list = listListOfNotNull;
                        str5 = str3;
                        str6 = str;
                        j2 = j;
                        turn = new Turn(str4, "", DeskTurn.STATUS, str6, str5, null, null, null, null, null, null, null, null, null, null, null, null, null, Boxing.boxLong(j2), null, null, null, list, null, 12320736, null);
                        this.L$0 = mutex;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.label = 4;
                        if (deskChatOps2.persist(turn, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutex2 = mutex;
                        Unit unit3 = Unit.INSTANCE;
                        mutex2.unlock(null);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    objExecutor = obj;
                }
                this.label = 2;
                objDispatchWithFiles = ((DeskToolExecutor) objExecutor).dispatchWithFiles(this.$typed, this.$title, new DeskChatOps$sendFiles$2$result$1(DeskChatOps.this, this.$files, this.$text, null), this);
                if (objDispatchWithFiles == coroutine_suspended) {
                    return coroutine_suspended;
                }
                jsonObject = (JsonObject) objDispatchWithFiles;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
                jsonObject = null;
            }
            if (jsonObject != null) {
                strString = DeskChatOps.this.string(jsonObject, NotificationCompat.CATEGORY_STATUS);
            } else {
                strString = null;
            }
            if (jsonObject != null) {
                strString2 = null;
            } else {
                strString2 = null;
            }
            if (strString2 == null) {
                str = null;
            } else if (jsonObject == null) {
                if (strString == null) {
                    String strString4 = "dispatch_error";
                    str = strString4;
                } else {
                    str = strString;
                }
            } else if (strString == null) {
                String strString5 = "dispatch_error";
                str = strString5;
            } else {
                str = strString;
            }
            listListOfNotNull = CollectionsKt.listOfNotNull(strString2);
            DeskChatOps.this.update(this.$runId, new Function1() { // from class: com.wangzan101.mika.chat.ui.DeskChatOps$sendFiles$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return DeskChatOps.C12192.invokeSuspend$lambda$1(str, listListOfNotNull, (Exchange) obj2);
                }
            });
            mutex = DeskChatOps.this.turns;
            deskChatOps = DeskChatOps.this;
            str2 = this.$goal;
            str3 = this.$runId;
            j = this.$startedAt;
            this.L$0 = str;
            this.L$1 = listListOfNotNull;
            this.L$2 = mutex;
            this.L$3 = deskChatOps;
            this.L$4 = str2;
            this.L$5 = str3;
            this.J$0 = j;
            this.label = 3;
            if (mutex.lock(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            str4 = str2;
            deskChatOps2 = deskChatOps;
            list = listListOfNotNull;
            str5 = str3;
            str6 = str;
            j2 = j;
            turn = new Turn(str4, "", DeskTurn.STATUS, str6, str5, null, null, null, null, null, null, null, null, null, null, null, null, null, Boxing.boxLong(j2), null, null, null, list, null, 12320736, null);
            this.L$0 = mutex;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.L$5 = null;
            this.label = 4;
            if (deskChatOps2.persist(turn, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex2 = mutex;
            Unit unit4 = Unit.INSTANCE;
            mutex2.unlock(null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Exchange invokeSuspend$lambda$1(String str, List list, Exchange exchange) {
            return exchange.copy((268402687 & 1) != 0 ? exchange.goal : null, (268402687 & 2) != 0 ? exchange.steps : null, (268402687 & 4) != 0 ? exchange.status : str != null ? new ExchangeStatus.Failed(str) : new ExchangeStatus.Done("", null, false, null, null, false, 60, null), (268402687 & 8) != 0 ? exchange.live : false, (268402687 & 16) != 0 ? exchange.runId : null, (268402687 & 32) != 0 ? exchange.waitingForModel : false, (268402687 & 64) != 0 ? exchange.draft : null, (268402687 & 128) != 0 ? exchange.memoryNotes : null, (268402687 & 256) != 0 ? exchange.usedMemory : null, (268402687 & 512) != 0 ? exchange.skillNotes : null, (268402687 & 1024) != 0 ? exchange.files : null, (268402687 & 2048) != 0 ? exchange.audios : null, (268402687 & 4096) != 0 ? exchange.photos : null, (268402687 & 8192) != 0 ? exchange.startedAt : 0L, (268402687 & 16384) != 0 ? exchange.elapsedMs : null, (32768 & 268402687) != 0 ? exchange.activities : null, (268402687 & 65536) != 0 ? exchange.notes : null, (268402687 & 131072) != 0 ? exchange.line : null, (268402687 & 262144) != 0 ? exchange.steers : null, (268402687 & 524288) != 0 ? exchange.keptPage : null, (268402687 & 1048576) != 0 ? exchange.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchange.stepActions : null, (268402687 & 4194304) != 0 ? exchange.goals : null, (268402687 & 8388608) != 0 ? exchange.deskReply : null, (268402687 & 16777216) != 0 ? exchange.deskTasks : list, (268402687 & 33554432) != 0 ? exchange.deskTool : null, (268402687 & 67108864) != 0 ? exchange.callId : null, (268402687 & 134217728) != 0 ? exchange.atMs : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object copyFiles(String str, List<Pair<String, Long>> list, Continuation<? super List<Pair<String, Long>>> continuation) {
        C12121 c12121;
        if (continuation instanceof C12121) {
            c12121 = (C12121) continuation;
            if ((c12121.label & Integer.MIN_VALUE) != 0) {
                c12121.label -= Integer.MIN_VALUE;
            } else {
                c12121 = new C12121(continuation);
            }
        } else {
            c12121 = new C12121(continuation);
        }
        C12121 c12122 = c12121;
        Object objCopyInboxForRetry$default = c12122.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12122.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCopyInboxForRetry$default);
            BranchWorkspace branchWorkspace = this.vm.getBranchWorkspace();
            if (branchWorkspace == null) {
                return null;
            }
            String str2 = this.conversationId;
            List<Pair<String, Long>> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((Pair) it.next()).getFirst());
            }
            c12122.L$0 = list;
            c12122.label = 1;
            objCopyInboxForRetry$default = BranchWorkspace.DefaultImpls.copyInboxForRetry$default(branchWorkspace, str2, str, arrayList, 0L, c12122, 8, null);
            if (objCopyInboxForRetry$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) c12122.L$0;
            ResultKt.throwOnFailure(objCopyInboxForRetry$default);
        }
        List list3 = (List) objCopyInboxForRetry$default;
        if (list3.size() == list.size()) {
            List<RetryAttachmentResult> list4 = list3;
            if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                for (RetryAttachmentResult retryAttachmentResult : list4) {
                    if (retryAttachmentResult.getStatus() != RetryAttachmentStatus.COPIED || retryAttachmentResult.getSizeBytes() == null) {
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            for (RetryAttachmentResult retryAttachmentResult2 : list4) {
                String path = retryAttachmentResult2.getPath();
                Long sizeBytes = retryAttachmentResult2.getSizeBytes();
                Intrinsics.checkNotNull(sizeBytes);
                arrayList2.add(TuplesKt.to(path, sizeBytes));
            }
            return arrayList2;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02f6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:103:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:106:0x030d A[Catch: all -> 0x0384, TryCatch #2 {all -> 0x0384, blocks: (B:104:0x02fb, B:106:0x030d, B:108:0x0314, B:109:0x031a, B:121:0x0380, B:122:0x0383), top: B:135:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0370 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:112:0x0371  */
    /* JADX WARN: Code duplicated, block: B:61:0x0149  */
    /* JADX WARN: Code duplicated, block: B:64:0x015b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x015c  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ad A[Catch: all -> 0x0388, TryCatch #4 {all -> 0x0388, blocks: (B:80:0x019f, B:84:0x01ad, B:85:0x01cb, B:89:0x0263, B:91:0x0269, B:88:0x01e0), top: B:138:0x019f }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01de  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e0 A[Catch: all -> 0x0388, TryCatch #4 {all -> 0x0388, blocks: (B:80:0x019f, B:84:0x01ad, B:85:0x01cb, B:89:0x0263, B:91:0x0269, B:88:0x01e0), top: B:138:0x019f }] */
    /* JADX WARN: Code duplicated, block: B:94:0x028f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:95:0x0290  */
    /* JADX WARN: Code duplicated, block: B:98:0x02c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:99:0x02c3  */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0385: MOVE (r1 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]), block:B:124:0x0385 */
    @Override // com.wangzan101.mika.core.frontdesk.DeskSurface
    public Object deliver(DeskReport deskReport, Continuation<? super Boolean> continuation) throws Throwable {
        C12131 c12131;
        Mutex mutex;
        Mutex mutex2;
        DeskEvent event;
        DeskBrain deskBrainInvoke;
        Mutex mutex3;
        Mutex mutex4;
        Mutex mutex5;
        String strRowText;
        Object objResult;
        String taskId;
        String strNewRunId;
        long jLongValue;
        MutableStateFlow<ChatUi> mutableStateFlow;
        ChatUi value;
        ChatUi chatUiCopy;
        StringBuilder sb;
        List<String> listMutableListOf;
        List<String> list;
        StringBuilder sb2;
        DeskReport deskReport2;
        DeskBrain deskBrain;
        long j;
        Mutex mutex6;
        String strNoticeText;
        Object objExecutor;
        String str;
        StringBuilder sb3;
        List<String> list2;
        DeskChatOps deskChatOps;
        String str2;
        String str3;
        long j2;
        C12111 c12111Context;
        long j3;
        StringBuilder sb4;
        List<String> list3;
        boolean z;
        final String string;
        Turn turn;
        DeskReport deskReport3 = deskReport;
        if (continuation instanceof C12131) {
            c12131 = (C12131) continuation;
            if ((c12131.label & Integer.MIN_VALUE) != 0) {
                c12131.label -= Integer.MIN_VALUE;
            } else {
                c12131 = new C12131(continuation);
            }
        } else {
            c12131 = new C12131(continuation);
        }
        Object obj = c12131.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c12131.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (!this.page.showing(this.conversationId)) {
                        return Boxing.boxBoolean(false);
                    }
                    event = deskReport.getEvent();
                    if ((event instanceof DeskEvent.Started) || (event instanceof DeskEvent.Queued) || (event instanceof DeskEvent.Progress) || (event instanceof DeskEvent.NeedsAnswer) || (event instanceof DeskEvent.NeedsAction)) {
                        return Boxing.boxBoolean(true);
                    }
                    if (!(event instanceof DeskEvent.Succeeded)) {
                        deskBrainInvoke = this.deps.getBrain().invoke(this.conversationId);
                        if (deskBrainInvoke == null) {
                            return Boxing.boxBoolean(false);
                        }
                        mutex3 = this.turns;
                        c12131.L$0 = deskReport3;
                        c12131.L$1 = deskBrainInvoke;
                        c12131.L$2 = mutex3;
                        c12131.label = 3;
                        if (mutex3.lock(null, c12131) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        try {
                            if (!this.page.showing(this.conversationId)) {
                                taskId = deskReport3.getEvent().getTaskId();
                                strNewRunId = newRunId();
                                jLongValue = this.vm.getClock$app_release().invoke().longValue();
                                mutableStateFlow = this._ui;
                                do {
                                    value = mutableStateFlow.getValue();
                                    chatUiCopy = value;
                                    if (!Intrinsics.areEqual(chatUiCopy.getConversationId(), this.conversationId)) {
                                        chatUiCopy = chatUiCopy.copy((512 & 1) != 0 ? chatUiCopy.conversationId : null, (512 & 2) != 0 ? chatUiCopy.exchanges : CollectionsKt.plus((Collection<? extends Exchange>) chatUiCopy.getExchanges(), new Exchange("", CollectionsKt.emptyList(), ExchangeStatus.Working.INSTANCE, true, strNewRunId, false, null, null, null, null, null, null, null, jLongValue, null, null, null, null, null, null, null, null, null, "", CollectionsKt.listOf(taskId), null, null, null, 243261408, null)), (512 & 4) != 0 ? chatUiCopy.projectId : null, (512 & 8) != 0 ? chatUiCopy.blocked : null, (512 & 16) != 0 ? chatUiCopy.pip : null, (512 & 32) != 0 ? chatUiCopy.composer : null, (512 & 64) != 0 ? chatUiCopy.queued : null, (512 & 128) != 0 ? chatUiCopy.deskTasks : null, (512 & 256) != 0 ? chatUiCopy.takeoverStage : null, (512 & 512) != 0 ? chatUiCopy.attachEnabled : false, (512 & 1024) != 0 ? chatUiCopy.input : null, (512 & 2048) != 0 ? chatUiCopy.attachments : null, (512 & 4096) != 0 ? chatUiCopy.importing : false, (512 & 8192) != 0 ? chatUiCopy.rejectedAttachments : null, (512 & 16384) != 0 ? chatUiCopy.overLimit : 0, (512 & 32768) != 0 ? chatUiCopy.sharedDraft : null, (512 & 65536) != 0 ? chatUiCopy.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUiCopy.quote : null);
                                    }
                                } while (!mutableStateFlow.compareAndSet(value, chatUiCopy));
                                sb = new StringBuilder();
                                listMutableListOf = CollectionsKt.mutableListOf(taskId);
                                try {
                                    c12131.L$0 = deskReport3;
                                    c12131.L$1 = deskBrainInvoke;
                                    c12131.L$2 = mutex3;
                                    c12131.L$3 = strNewRunId;
                                    c12131.L$4 = sb;
                                    c12131.L$5 = listMutableListOf;
                                    c12131.J$0 = jLongValue;
                                    c12131.label = 4;
                                    if (prepare(deskBrainInvoke, c12131) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    list = listMutableListOf;
                                    sb2 = sb;
                                    Mutex mutex7 = mutex3;
                                    deskReport2 = deskReport3;
                                    deskBrain = deskBrainInvoke;
                                    j = jLongValue;
                                    mutex6 = mutex7;
                                    try {
                                        strNoticeText = noticeText(deskReport2);
                                        DeskWords none = DeskWords.INSTANCE.getNone();
                                        c12131.L$0 = mutex6;
                                        c12131.L$1 = strNewRunId;
                                        c12131.L$2 = sb2;
                                        c12131.L$3 = list;
                                        c12131.L$4 = list;
                                        c12131.L$5 = sb2;
                                        c12131.L$6 = strNewRunId;
                                        c12131.L$7 = this;
                                        c12131.L$8 = strNoticeText;
                                        c12131.L$9 = deskBrain;
                                        c12131.J$0 = j;
                                        c12131.label = 5;
                                        objExecutor = executor(none, c12131);
                                        if (objExecutor == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        str = strNewRunId;
                                        sb3 = sb2;
                                        list2 = list;
                                        deskChatOps = this;
                                        long j4 = j;
                                        str2 = strNoticeText;
                                        obj = objExecutor;
                                        str3 = str;
                                        j2 = j4;
                                        c12111Context = deskChatOps.context(str, sb3, list2, (DeskToolExecutor) obj);
                                        c12131.L$0 = mutex6;
                                        c12131.L$1 = str3;
                                        c12131.L$2 = sb2;
                                        c12131.L$3 = list;
                                        c12131.L$4 = null;
                                        c12131.L$5 = null;
                                        c12131.L$6 = null;
                                        c12131.L$7 = null;
                                        c12131.L$8 = null;
                                        c12131.L$9 = null;
                                        c12131.J$0 = j2;
                                        c12131.label = 6;
                                        if (deskBrain.notice(str2, c12111Context, c12131) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        j3 = j2;
                                        sb4 = sb2;
                                        list3 = list;
                                        string = sb4.toString();
                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                        if (!StringsKt.isBlank(string) && list3.size() == 1) {
                                            remove(str3);
                                            mutex2 = mutex6;
                                        } else {
                                            update(str3, new Function1() { // from class: com.wangzan101.mika.chat.ui.DeskChatOps$$ExternalSyntheticLambda1
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj2) {
                                                    return DeskChatOps.deliver$lambda$9$lambda$8(string, (Exchange) obj2);
                                                }
                                            });
                                            turn = new Turn("", string, "desk_report", null, str3, null, null, null, null, null, null, null, null, null, null, null, null, null, Boxing.boxLong(j3), null, null, null, list3, null, 12320744, null);
                                            c12131.L$0 = mutex6;
                                            c12131.L$1 = null;
                                            c12131.L$2 = null;
                                            c12131.L$3 = null;
                                            c12131.label = 7;
                                            if (persist(turn, c12131) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            mutex2 = mutex6;
                                            z = true;
                                            Boolean boolBoxBoolean = Boxing.boxBoolean(z);
                                            mutex2.unlock(null);
                                            return boolBoxBoolean;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        remove(strNewRunId);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    remove(strNewRunId);
                                    throw th;
                                }
                            } else {
                                mutex2 = mutex3;
                            }
                            z = false;
                            Boolean boolBoxBoolean2 = Boxing.boxBoolean(z);
                            mutex2.unlock(null);
                            return boolBoxBoolean2;
                        } catch (Throwable th3) {
                            th = th3;
                            mutex2 = mutex3;
                            mutex2.unlock(null);
                            throw th;
                        }
                    }
                    mutex4 = this.turns;
                    c12131.L$0 = deskReport3;
                    c12131.L$1 = event;
                    c12131.L$2 = mutex4;
                    c12131.label = 1;
                    if (mutex4.lock(null, c12131) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    try {
                        String taskId2 = ((DeskEvent.Succeeded) event).getTaskId();
                        strRowText = DeskNotifier.INSTANCE.rowText(deskReport3);
                        if (strRowText == null) {
                            strRowText = "";
                        }
                        c12131.L$0 = mutex4;
                        c12131.L$1 = null;
                        c12131.L$2 = null;
                        c12131.label = 2;
                        objResult = result(taskId2, strRowText, c12131);
                        if (objResult == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutex5 = mutex4;
                        obj = objResult;
                        Boolean boolBoxBoolean3 = Boxing.boxBoolean(((Boolean) obj).booleanValue());
                        mutex5.unlock(null);
                        return boolBoxBoolean3;
                    } catch (Throwable th4) {
                        th = th4;
                        mutex5 = mutex4;
                        mutex5.unlock(null);
                        throw th;
                    }
                case 1:
                    Mutex mutex8 = (Mutex) c12131.L$2;
                    event = (DeskEvent) c12131.L$1;
                    DeskReport deskReport4 = (DeskReport) c12131.L$0;
                    ResultKt.throwOnFailure(obj);
                    mutex4 = mutex8;
                    deskReport3 = deskReport4;
                    String taskId3 = ((DeskEvent.Succeeded) event).getTaskId();
                    strRowText = DeskNotifier.INSTANCE.rowText(deskReport3);
                    if (strRowText == null) {
                        strRowText = "";
                    }
                    c12131.L$0 = mutex4;
                    c12131.L$1 = null;
                    c12131.L$2 = null;
                    c12131.label = 2;
                    objResult = result(taskId3, strRowText, c12131);
                    if (objResult == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutex5 = mutex4;
                    obj = objResult;
                    Boolean boolBoxBoolean4 = Boxing.boxBoolean(((Boolean) obj).booleanValue());
                    mutex5.unlock(null);
                    return boolBoxBoolean4;
                case 2:
                    mutex5 = (Mutex) c12131.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        Boolean boolBoxBoolean5 = Boxing.boxBoolean(((Boolean) obj).booleanValue());
                        mutex5.unlock(null);
                        return boolBoxBoolean5;
                    } catch (Throwable th5) {
                        th = th5;
                        mutex5.unlock(null);
                        throw th;
                    }
                case 3:
                    Mutex mutex9 = (Mutex) c12131.L$2;
                    deskBrainInvoke = (DeskBrain) c12131.L$1;
                    DeskReport deskReport5 = (DeskReport) c12131.L$0;
                    ResultKt.throwOnFailure(obj);
                    mutex3 = mutex9;
                    deskReport3 = deskReport5;
                    if (!this.page.showing(this.conversationId)) {
                        taskId = deskReport3.getEvent().getTaskId();
                        strNewRunId = newRunId();
                        jLongValue = this.vm.getClock$app_release().invoke().longValue();
                        mutableStateFlow = this._ui;
                        do {
                            value = mutableStateFlow.getValue();
                            chatUiCopy = value;
                            if (!Intrinsics.areEqual(chatUiCopy.getConversationId(), this.conversationId)) {
                                chatUiCopy = chatUiCopy.copy((512 & 1) != 0 ? chatUiCopy.conversationId : null, (512 & 2) != 0 ? chatUiCopy.exchanges : CollectionsKt.plus((Collection<? extends Exchange>) chatUiCopy.getExchanges(), new Exchange("", CollectionsKt.emptyList(), ExchangeStatus.Working.INSTANCE, true, strNewRunId, false, null, null, null, null, null, null, null, jLongValue, null, null, null, null, null, null, null, null, null, "", CollectionsKt.listOf(taskId), null, null, null, 243261408, null)), (512 & 4) != 0 ? chatUiCopy.projectId : null, (512 & 8) != 0 ? chatUiCopy.blocked : null, (512 & 16) != 0 ? chatUiCopy.pip : null, (512 & 32) != 0 ? chatUiCopy.composer : null, (512 & 64) != 0 ? chatUiCopy.queued : null, (512 & 128) != 0 ? chatUiCopy.deskTasks : null, (512 & 256) != 0 ? chatUiCopy.takeoverStage : null, (512 & 512) != 0 ? chatUiCopy.attachEnabled : false, (512 & 1024) != 0 ? chatUiCopy.input : null, (512 & 2048) != 0 ? chatUiCopy.attachments : null, (512 & 4096) != 0 ? chatUiCopy.importing : false, (512 & 8192) != 0 ? chatUiCopy.rejectedAttachments : null, (512 & 16384) != 0 ? chatUiCopy.overLimit : 0, (512 & 32768) != 0 ? chatUiCopy.sharedDraft : null, (512 & 65536) != 0 ? chatUiCopy.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUiCopy.quote : null);
                            }
                        } while (!mutableStateFlow.compareAndSet(value, chatUiCopy));
                        sb = new StringBuilder();
                        listMutableListOf = CollectionsKt.mutableListOf(taskId);
                        c12131.L$0 = deskReport3;
                        c12131.L$1 = deskBrainInvoke;
                        c12131.L$2 = mutex3;
                        c12131.L$3 = strNewRunId;
                        c12131.L$4 = sb;
                        c12131.L$5 = listMutableListOf;
                        c12131.J$0 = jLongValue;
                        c12131.label = 4;
                        if (prepare(deskBrainInvoke, c12131) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        list = listMutableListOf;
                        sb2 = sb;
                        Mutex mutex10 = mutex3;
                        deskReport2 = deskReport3;
                        deskBrain = deskBrainInvoke;
                        j = jLongValue;
                        mutex6 = mutex10;
                        strNoticeText = noticeText(deskReport2);
                        DeskWords none2 = DeskWords.INSTANCE.getNone();
                        c12131.L$0 = mutex6;
                        c12131.L$1 = strNewRunId;
                        c12131.L$2 = sb2;
                        c12131.L$3 = list;
                        c12131.L$4 = list;
                        c12131.L$5 = sb2;
                        c12131.L$6 = strNewRunId;
                        c12131.L$7 = this;
                        c12131.L$8 = strNoticeText;
                        c12131.L$9 = deskBrain;
                        c12131.J$0 = j;
                        c12131.label = 5;
                        objExecutor = executor(none2, c12131);
                        if (objExecutor == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str = strNewRunId;
                        sb3 = sb2;
                        list2 = list;
                        deskChatOps = this;
                        long j5 = j;
                        str2 = strNoticeText;
                        obj = objExecutor;
                        str3 = str;
                        j2 = j5;
                        c12111Context = deskChatOps.context(str, sb3, list2, (DeskToolExecutor) obj);
                        c12131.L$0 = mutex6;
                        c12131.L$1 = str3;
                        c12131.L$2 = sb2;
                        c12131.L$3 = list;
                        c12131.L$4 = null;
                        c12131.L$5 = null;
                        c12131.L$6 = null;
                        c12131.L$7 = null;
                        c12131.L$8 = null;
                        c12131.L$9 = null;
                        c12131.J$0 = j2;
                        c12131.label = 6;
                        if (deskBrain.notice(str2, c12111Context, c12131) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        j3 = j2;
                        sb4 = sb2;
                        list3 = list;
                        string = sb4.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        if (!StringsKt.isBlank(string)) {
                            break;
                        }
                        update(str3, new Function1() { // from class: com.wangzan101.mika.chat.ui.DeskChatOps$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return DeskChatOps.deliver$lambda$9$lambda$8(string, (Exchange) obj2);
                            }
                        });
                        turn = new Turn("", string, "desk_report", null, str3, null, null, null, null, null, null, null, null, null, null, null, null, null, Boxing.boxLong(j3), null, null, null, list3, null, 12320744, null);
                        c12131.L$0 = mutex6;
                        c12131.L$1 = null;
                        c12131.L$2 = null;
                        c12131.L$3 = null;
                        c12131.label = 7;
                        if (persist(turn, c12131) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutex2 = mutex6;
                        z = true;
                        Boolean boolBoxBoolean6 = Boxing.boxBoolean(z);
                        mutex2.unlock(null);
                        return boolBoxBoolean6;
                    }
                    mutex2 = mutex3;
                    z = false;
                    Boolean boolBoxBoolean7 = Boxing.boxBoolean(z);
                    mutex2.unlock(null);
                    return boolBoxBoolean7;
                case 4:
                    j = c12131.J$0;
                    List<String> list4 = (List) c12131.L$5;
                    StringBuilder sb5 = (StringBuilder) c12131.L$4;
                    strNewRunId = (String) c12131.L$3;
                    Mutex mutex11 = (Mutex) c12131.L$2;
                    DeskBrain deskBrain2 = (DeskBrain) c12131.L$1;
                    DeskReport deskReport6 = (DeskReport) c12131.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        list = list4;
                        sb2 = sb5;
                        mutex6 = mutex11;
                        deskBrain = deskBrain2;
                        deskReport2 = deskReport6;
                        strNoticeText = noticeText(deskReport2);
                        DeskWords none3 = DeskWords.INSTANCE.getNone();
                        c12131.L$0 = mutex6;
                        c12131.L$1 = strNewRunId;
                        c12131.L$2 = sb2;
                        c12131.L$3 = list;
                        c12131.L$4 = list;
                        c12131.L$5 = sb2;
                        c12131.L$6 = strNewRunId;
                        c12131.L$7 = this;
                        c12131.L$8 = strNoticeText;
                        c12131.L$9 = deskBrain;
                        c12131.J$0 = j;
                        c12131.label = 5;
                        objExecutor = executor(none3, c12131);
                        if (objExecutor == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str = strNewRunId;
                        sb3 = sb2;
                        list2 = list;
                        deskChatOps = this;
                        long j6 = j;
                        str2 = strNoticeText;
                        obj = objExecutor;
                        str3 = str;
                        j2 = j6;
                        c12111Context = deskChatOps.context(str, sb3, list2, (DeskToolExecutor) obj);
                        c12131.L$0 = mutex6;
                        c12131.L$1 = str3;
                        c12131.L$2 = sb2;
                        c12131.L$3 = list;
                        c12131.L$4 = null;
                        c12131.L$5 = null;
                        c12131.L$6 = null;
                        c12131.L$7 = null;
                        c12131.L$8 = null;
                        c12131.L$9 = null;
                        c12131.J$0 = j2;
                        c12131.label = 6;
                        if (deskBrain.notice(str2, c12111Context, c12131) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        j3 = j2;
                        sb4 = sb2;
                        list3 = list;
                        string = sb4.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        if (!StringsKt.isBlank(string)) {
                            break;
                        }
                        update(str3, new Function1() { // from class: com.wangzan101.mika.chat.ui.DeskChatOps$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return DeskChatOps.deliver$lambda$9$lambda$8(string, (Exchange) obj2);
                            }
                        });
                        turn = new Turn("", string, "desk_report", null, str3, null, null, null, null, null, null, null, null, null, null, null, null, null, Boxing.boxLong(j3), null, null, null, list3, null, 12320744, null);
                        c12131.L$0 = mutex6;
                        c12131.L$1 = null;
                        c12131.L$2 = null;
                        c12131.L$3 = null;
                        c12131.label = 7;
                        if (persist(turn, c12131) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutex2 = mutex6;
                        z = true;
                        Boolean boolBoxBoolean8 = Boxing.boxBoolean(z);
                        mutex2.unlock(null);
                        return boolBoxBoolean8;
                    } catch (Throwable th6) {
                        th = th6;
                        remove(strNewRunId);
                        throw th;
                    }
                case 5:
                    long j7 = c12131.J$0;
                    deskBrain = (DeskBrain) c12131.L$9;
                    str2 = (String) c12131.L$8;
                    deskChatOps = (DeskChatOps) c12131.L$7;
                    str = (String) c12131.L$6;
                    StringBuilder sb6 = (StringBuilder) c12131.L$5;
                    List<String> list5 = (List) c12131.L$4;
                    List<String> list6 = (List) c12131.L$3;
                    StringBuilder sb7 = (StringBuilder) c12131.L$2;
                    str3 = (String) c12131.L$1;
                    mutex6 = (Mutex) c12131.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        sb2 = sb7;
                        j2 = j7;
                        list2 = list5;
                        list = list6;
                        sb3 = sb6;
                        c12111Context = deskChatOps.context(str, sb3, list2, (DeskToolExecutor) obj);
                        c12131.L$0 = mutex6;
                        c12131.L$1 = str3;
                        c12131.L$2 = sb2;
                        c12131.L$3 = list;
                        c12131.L$4 = null;
                        c12131.L$5 = null;
                        c12131.L$6 = null;
                        c12131.L$7 = null;
                        c12131.L$8 = null;
                        c12131.L$9 = null;
                        c12131.J$0 = j2;
                        c12131.label = 6;
                        if (deskBrain.notice(str2, c12111Context, c12131) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        j3 = j2;
                        sb4 = sb2;
                        list3 = list;
                        string = sb4.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        if (!StringsKt.isBlank(string)) {
                            break;
                        }
                        update(str3, new Function1() { // from class: com.wangzan101.mika.chat.ui.DeskChatOps$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return DeskChatOps.deliver$lambda$9$lambda$8(string, (Exchange) obj2);
                            }
                        });
                        turn = new Turn("", string, "desk_report", null, str3, null, null, null, null, null, null, null, null, null, null, null, null, null, Boxing.boxLong(j3), null, null, null, list3, null, 12320744, null);
                        c12131.L$0 = mutex6;
                        c12131.L$1 = null;
                        c12131.L$2 = null;
                        c12131.L$3 = null;
                        c12131.label = 7;
                        if (persist(turn, c12131) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutex2 = mutex6;
                        z = true;
                        Boolean boolBoxBoolean9 = Boxing.boxBoolean(z);
                        mutex2.unlock(null);
                        return boolBoxBoolean9;
                    } catch (Throwable th7) {
                        th = th7;
                        strNewRunId = str3;
                        remove(strNewRunId);
                        throw th;
                    }
                case 6:
                    j3 = c12131.J$0;
                    List<String> list7 = (List) c12131.L$3;
                    sb4 = (StringBuilder) c12131.L$2;
                    strNewRunId = (String) c12131.L$1;
                    Mutex mutex12 = (Mutex) c12131.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        list3 = list7;
                        str3 = strNewRunId;
                        mutex6 = mutex12;
                        string = sb4.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        if (!StringsKt.isBlank(string)) {
                            break;
                        }
                        update(str3, new Function1() { // from class: com.wangzan101.mika.chat.ui.DeskChatOps$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return DeskChatOps.deliver$lambda$9$lambda$8(string, (Exchange) obj2);
                            }
                        });
                        turn = new Turn("", string, "desk_report", null, str3, null, null, null, null, null, null, null, null, null, null, null, null, null, Boxing.boxLong(j3), null, null, null, list3, null, 12320744, null);
                        c12131.L$0 = mutex6;
                        c12131.L$1 = null;
                        c12131.L$2 = null;
                        c12131.L$3 = null;
                        c12131.label = 7;
                        if (persist(turn, c12131) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutex2 = mutex6;
                        z = true;
                        Boolean boolBoxBoolean10 = Boxing.boxBoolean(z);
                        mutex2.unlock(null);
                        return boolBoxBoolean10;
                    } catch (Throwable th8) {
                        th = th8;
                        remove(strNewRunId);
                        throw th;
                    }
                case 7:
                    mutex2 = (Mutex) c12131.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        z = true;
                        Boolean boolBoxBoolean11 = Boxing.boxBoolean(z);
                        mutex2.unlock(null);
                        return boolBoxBoolean11;
                    } catch (Throwable th9) {
                        th = th9;
                        mutex2.unlock(null);
                        throw th;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th10) {
            th = th10;
            mutex2 = mutex;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Exchange deliver$lambda$9$lambda$8(String str, Exchange it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((268402687 & 1) != 0 ? it.goal : null, (268402687 & 2) != 0 ? it.steps : null, (268402687 & 4) != 0 ? it.status : new ExchangeStatus.Done(str, null, false, null, null, false, 60, null), (268402687 & 8) != 0 ? it.live : false, (268402687 & 16) != 0 ? it.runId : null, (268402687 & 32) != 0 ? it.waitingForModel : false, (268402687 & 64) != 0 ? it.draft : null, (268402687 & 128) != 0 ? it.memoryNotes : null, (268402687 & 256) != 0 ? it.usedMemory : null, (268402687 & 512) != 0 ? it.skillNotes : null, (268402687 & 1024) != 0 ? it.files : null, (268402687 & 2048) != 0 ? it.audios : null, (268402687 & 4096) != 0 ? it.photos : null, (268402687 & 8192) != 0 ? it.startedAt : 0L, (268402687 & 16384) != 0 ? it.elapsedMs : null, (32768 & 268402687) != 0 ? it.activities : null, (268402687 & 65536) != 0 ? it.notes : null, (268402687 & 131072) != 0 ? it.line : null, (268402687 & 262144) != 0 ? it.steers : null, (268402687 & 524288) != 0 ? it.keptPage : null, (268402687 & 1048576) != 0 ? it.keptPageClosed : null, (268402687 & 2097152) != 0 ? it.stepActions : null, (268402687 & 4194304) != 0 ? it.goals : null, (268402687 & 8388608) != 0 ? it.deskReply : str, (268402687 & 16777216) != 0 ? it.deskTasks : null, (268402687 & 33554432) != 0 ? it.deskTool : null, (268402687 & 67108864) != 0 ? it.callId : null, (268402687 & 134217728) != 0 ? it.atMs : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object result(String str, String str2, Continuation<? super Boolean> continuation) {
        C12171 c12171;
        if (continuation instanceof C12171) {
            c12171 = (C12171) continuation;
            if ((c12171.label & Integer.MIN_VALUE) != 0) {
                c12171.label -= Integer.MIN_VALUE;
            } else {
                c12171 = new C12171(continuation);
            }
        } else {
            c12171 = new C12171(continuation);
        }
        Object obj = c12171.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12171.label;
        boolean z = true;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.page.showing(this.conversationId) || StringsKt.isBlank(str2)) {
                return Boxing.boxBoolean(false);
            }
            String strNewRunId = newRunId();
            long jLongValue = this.vm.getClock$app_release().invoke().longValue();
            MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
            while (true) {
                ChatUi value = mutableStateFlow.getValue();
                ChatUi chatUiCopy = value;
                if (Intrinsics.areEqual(chatUiCopy.getConversationId(), this.conversationId)) {
                    chatUiCopy = chatUiCopy.copy((512 & 1) != 0 ? chatUiCopy.conversationId : null, (512 & 2) != 0 ? chatUiCopy.exchanges : CollectionsKt.plus((Collection<? extends Exchange>) chatUiCopy.getExchanges(), new Exchange("", CollectionsKt.emptyList(), new ExchangeStatus.Done(str2, null, false, null, null, false, 60, null), true, strNewRunId, false, null, null, null, null, null, null, null, jLongValue, null, null, null, null, null, null, null, null, null, str2, CollectionsKt.listOf(str), null, null, null, 243261408, null)), (512 & 4) != 0 ? chatUiCopy.projectId : null, (512 & 8) != 0 ? chatUiCopy.blocked : null, (512 & 16) != 0 ? chatUiCopy.pip : null, (512 & 32) != 0 ? chatUiCopy.composer : null, (512 & 64) != 0 ? chatUiCopy.queued : null, (512 & 128) != 0 ? chatUiCopy.deskTasks : null, (512 & 256) != 0 ? chatUiCopy.takeoverStage : null, (512 & 512) != 0 ? chatUiCopy.attachEnabled : false, (512 & 1024) != 0 ? chatUiCopy.input : null, (512 & 2048) != 0 ? chatUiCopy.attachments : null, (512 & 4096) != 0 ? chatUiCopy.importing : false, (512 & 8192) != 0 ? chatUiCopy.rejectedAttachments : null, (512 & 16384) != 0 ? chatUiCopy.overLimit : 0, (512 & 32768) != 0 ? chatUiCopy.sharedDraft : null, (512 & 65536) != 0 ? chatUiCopy.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUiCopy.quote : null);
                }
                if (mutableStateFlow.compareAndSet(value, chatUiCopy)) {
                    break;
                }
                coroutine_suspended = coroutine_suspended;
            }
            Turn turn = new Turn("", str2, "desk_report", null, strNewRunId, null, null, null, null, null, null, null, null, null, null, null, null, null, Boxing.boxLong(jLongValue), null, null, null, CollectionsKt.listOf(str), null, 12320744, null);
            z = true;
            c12171.label = 1;
            Object objPersist = persist(turn, c12171);
            Object obj2 = coroutine_suspended;
            if (objPersist == obj2) {
                return obj2;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 7181. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object answer(com.wangzan101.mika.core.frontdesk.DeskBrain r47, java.lang.String r48, java.lang.String r49, long r50, kotlin.coroutines.Continuation<? super kotlin.Unit> r52) {
        /*
            Method dump skipped, instruction units count: 718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.chat.ui.DeskChatOps.answer(com.wangzan101.mika.core.frontdesk.DeskBrain, java.lang.String, java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.DeskChatOps$answer$3, reason: invalid class name */
    /* JADX INFO: compiled from: DeskChatOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.DeskChatOps$answer$3", f = "DeskChatOps.kt", i = {}, l = {311}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ StringBuilder $reply;
        final /* synthetic */ String $runId;
        final /* synthetic */ long $startedAt;
        final /* synthetic */ List<String> $tasks;
        final /* synthetic */ String $text;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(String str, StringBuilder sb, String str2, long j, List<String> list, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$text = str;
            this.$reply = sb;
            this.$runId = str2;
            this.$startedAt = j;
            this.$tasks = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DeskChatOps.this.new AnonymousClass3(this.$text, this.$reply, this.$runId, this.$startedAt, this.$tasks, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeskChatOps deskChatOps = DeskChatOps.this;
                String str = this.$text;
                String string = this.$reply.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                this.label = 1;
                if (deskChatOps.persist(new Turn(str, string, DeskTurn.STATUS, null, this.$runId, null, null, null, null, null, null, null, null, null, null, null, null, null, Boxing.boxLong(this.$startedAt), null, null, null, this.$tasks, null, 12320744, null), this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Exchange answer$lambda$12(Ref.ObjectRef objectRef, String str, Exchange it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str2 = (String) objectRef.element;
        return it.copy((268402687 & 1) != 0 ? it.goal : null, (268402687 & 2) != 0 ? it.steps : null, (268402687 & 4) != 0 ? it.status : str2 != null ? new ExchangeStatus.Failed(str2) : new ExchangeStatus.Done(str, null, false, null, null, false, 60, null), (268402687 & 8) != 0 ? it.live : false, (268402687 & 16) != 0 ? it.runId : null, (268402687 & 32) != 0 ? it.waitingForModel : false, (268402687 & 64) != 0 ? it.draft : null, (268402687 & 128) != 0 ? it.memoryNotes : null, (268402687 & 256) != 0 ? it.usedMemory : null, (268402687 & 512) != 0 ? it.skillNotes : null, (268402687 & 1024) != 0 ? it.files : null, (268402687 & 2048) != 0 ? it.audios : null, (268402687 & 4096) != 0 ? it.photos : null, (268402687 & 8192) != 0 ? it.startedAt : 0L, (268402687 & 16384) != 0 ? it.elapsedMs : null, (32768 & 268402687) != 0 ? it.activities : null, (268402687 & 65536) != 0 ? it.notes : null, (268402687 & 131072) != 0 ? it.line : null, (268402687 & 262144) != 0 ? it.steers : null, (268402687 & 524288) != 0 ? it.keptPage : null, (268402687 & 1048576) != 0 ? it.keptPageClosed : null, (268402687 & 2097152) != 0 ? it.stepActions : null, (268402687 & 4194304) != 0 ? it.goals : null, (268402687 & 8388608) != 0 ? it.deskReply : str, (268402687 & 16777216) != 0 ? it.deskTasks : null, (268402687 & 33554432) != 0 ? it.deskTool : null, (268402687 & 67108864) != 0 ? it.callId : null, (268402687 & 134217728) != 0 ? it.atMs : null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.DeskChatOps$context$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeskChatOps.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"com/wangzan101/mika/chat/ui/DeskChatOps$context$1", "Lcom/wangzan101/mika/core/frontdesk/ReplyContext;", "say", "", "delta", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "callTool", "Lkotlinx/serialization/json/JsonObject;", "name", "arguments", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C12111 implements ReplyContext {
        final /* synthetic */ DeskToolExecutor $exec;
        final /* synthetic */ StringBuilder $reply;
        final /* synthetic */ String $runId;
        final /* synthetic */ List<String> $tasks;
        final /* synthetic */ DeskChatOps this$0;

        C12111(StringBuilder sb, DeskChatOps deskChatOps, String str, DeskToolExecutor deskToolExecutor, List<String> list) {
            this.$reply = sb;
            this.this$0 = deskChatOps;
            this.$runId = str;
            this.$exec = deskToolExecutor;
            this.$tasks = list;
        }

        @Override // com.wangzan101.mika.core.frontdesk.ReplyContext
        public Object say(String str, Continuation<? super Unit> continuation) {
            this.$reply.append(str);
            final String string = this.$reply.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.this$0.update(this.$runId, new Function1() { // from class: com.wangzan101.mika.chat.ui.DeskChatOps$context$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DeskChatOps.C12111.say$lambda$0(string, (Exchange) obj);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Exchange say$lambda$0(String str, Exchange it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.copy((268402687 & 1) != 0 ? it.goal : null, (268402687 & 2) != 0 ? it.steps : null, (268402687 & 4) != 0 ? it.status : null, (268402687 & 8) != 0 ? it.live : false, (268402687 & 16) != 0 ? it.runId : null, (268402687 & 32) != 0 ? it.waitingForModel : false, (268402687 & 64) != 0 ? it.draft : null, (268402687 & 128) != 0 ? it.memoryNotes : null, (268402687 & 256) != 0 ? it.usedMemory : null, (268402687 & 512) != 0 ? it.skillNotes : null, (268402687 & 1024) != 0 ? it.files : null, (268402687 & 2048) != 0 ? it.audios : null, (268402687 & 4096) != 0 ? it.photos : null, (268402687 & 8192) != 0 ? it.startedAt : 0L, (268402687 & 16384) != 0 ? it.elapsedMs : null, (32768 & 268402687) != 0 ? it.activities : null, (268402687 & 65536) != 0 ? it.notes : null, (268402687 & 131072) != 0 ? it.line : null, (268402687 & 262144) != 0 ? it.steers : null, (268402687 & 524288) != 0 ? it.keptPage : null, (268402687 & 1048576) != 0 ? it.keptPageClosed : null, (268402687 & 2097152) != 0 ? it.stepActions : null, (268402687 & 4194304) != 0 ? it.goals : null, (268402687 & 8388608) != 0 ? it.deskReply : str, (268402687 & 16777216) != 0 ? it.deskTasks : null, (268402687 & 33554432) != 0 ? it.deskTool : null, (268402687 & 67108864) != 0 ? it.callId : null, (268402687 & 134217728) != 0 ? it.atMs : null);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.wangzan101.mika.core.frontdesk.ReplyContext
        public Object callTool(String str, JsonObject jsonObject, Continuation<? super JsonObject> continuation) {
            DeskChatOps$context$1$callTool$1 deskChatOps$context$1$callTool$1;
            if (continuation instanceof DeskChatOps$context$1$callTool$1) {
                deskChatOps$context$1$callTool$1 = (DeskChatOps$context$1$callTool$1) continuation;
                if ((deskChatOps$context$1$callTool$1.label & Integer.MIN_VALUE) != 0) {
                    deskChatOps$context$1$callTool$1.label -= Integer.MIN_VALUE;
                } else {
                    deskChatOps$context$1$callTool$1 = new DeskChatOps$context$1$callTool$1(this, continuation);
                }
            } else {
                deskChatOps$context$1$callTool$1 = new DeskChatOps$context$1$callTool$1(this, continuation);
            }
            Object objExecute = deskChatOps$context$1$callTool$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = deskChatOps$context$1$callTool$1.label;
            if (i == 0) {
                ResultKt.throwOnFailure(objExecute);
                DeskToolExecutor deskToolExecutor = this.$exec;
                deskChatOps$context$1$callTool$1.L$0 = str;
                deskChatOps$context$1$callTool$1.L$1 = jsonObject;
                deskChatOps$context$1$callTool$1.label = 1;
                objExecute = deskToolExecutor.execute(str, jsonObject, deskChatOps$context$1$callTool$1);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jsonObject = (JsonObject) deskChatOps$context$1$callTool$1.L$1;
                str = (String) deskChatOps$context$1$callTool$1.L$0;
                ResultKt.throwOnFailure(objExecute);
            }
            JsonObject jsonObject2 = (JsonObject) objExecute;
            String strString = this.this$0.string(jsonObject2, NotificationCompat.CATEGORY_STATUS);
            final String strString2 = this.this$0.string(jsonObject2, "task_id");
            if (Intrinsics.areEqual(str, DeskTools.DISPATCH) && strString2 != null && (Intrinsics.areEqual(strString, "started") || Intrinsics.areEqual(strString, "queued"))) {
                this.$tasks.add(strString2);
                this.this$0.update(this.$runId, new Function1() { // from class: com.wangzan101.mika.chat.ui.DeskChatOps$context$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeskChatOps.C12111.callTool$lambda$1(strString2, (Exchange) obj);
                    }
                });
            } else if (!Intrinsics.areEqual(str, DeskTools.DISPATCH) && Intrinsics.areEqual(strString, "ok")) {
                DeskChatOps deskChatOps = this.this$0;
                final String str2 = deskChatOps.toolLabel(str, deskChatOps.string(jsonObject, "task_id"));
                if (str2 != null) {
                    this.this$0.update(this.$runId, new Function1() { // from class: com.wangzan101.mika.chat.ui.DeskChatOps$context$1$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DeskChatOps.C12111.callTool$lambda$3$lambda$2(str2, (Exchange) obj);
                        }
                    });
                }
            }
            return jsonObject2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Exchange callTool$lambda$1(String str, Exchange it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.copy((268402687 & 1) != 0 ? it.goal : null, (268402687 & 2) != 0 ? it.steps : null, (268402687 & 4) != 0 ? it.status : null, (268402687 & 8) != 0 ? it.live : false, (268402687 & 16) != 0 ? it.runId : null, (268402687 & 32) != 0 ? it.waitingForModel : false, (268402687 & 64) != 0 ? it.draft : null, (268402687 & 128) != 0 ? it.memoryNotes : null, (268402687 & 256) != 0 ? it.usedMemory : null, (268402687 & 512) != 0 ? it.skillNotes : null, (268402687 & 1024) != 0 ? it.files : null, (268402687 & 2048) != 0 ? it.audios : null, (268402687 & 4096) != 0 ? it.photos : null, (268402687 & 8192) != 0 ? it.startedAt : 0L, (268402687 & 16384) != 0 ? it.elapsedMs : null, (32768 & 268402687) != 0 ? it.activities : null, (268402687 & 65536) != 0 ? it.notes : null, (268402687 & 131072) != 0 ? it.line : null, (268402687 & 262144) != 0 ? it.steers : null, (268402687 & 524288) != 0 ? it.keptPage : null, (268402687 & 1048576) != 0 ? it.keptPageClosed : null, (268402687 & 2097152) != 0 ? it.stepActions : null, (268402687 & 4194304) != 0 ? it.goals : null, (268402687 & 8388608) != 0 ? it.deskReply : null, (268402687 & 16777216) != 0 ? it.deskTasks : CollectionsKt.plus((Collection<? extends String>) it.getDeskTasks(), str), (268402687 & 33554432) != 0 ? it.deskTool : null, (268402687 & 67108864) != 0 ? it.callId : null, (268402687 & 134217728) != 0 ? it.atMs : null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Exchange callTool$lambda$3$lambda$2(String str, Exchange it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.copy((268402687 & 1) != 0 ? it.goal : null, (268402687 & 2) != 0 ? it.steps : null, (268402687 & 4) != 0 ? it.status : null, (268402687 & 8) != 0 ? it.live : false, (268402687 & 16) != 0 ? it.runId : null, (268402687 & 32) != 0 ? it.waitingForModel : false, (268402687 & 64) != 0 ? it.draft : null, (268402687 & 128) != 0 ? it.memoryNotes : null, (268402687 & 256) != 0 ? it.usedMemory : null, (268402687 & 512) != 0 ? it.skillNotes : null, (268402687 & 1024) != 0 ? it.files : null, (268402687 & 2048) != 0 ? it.audios : null, (268402687 & 4096) != 0 ? it.photos : null, (268402687 & 8192) != 0 ? it.startedAt : 0L, (268402687 & 16384) != 0 ? it.elapsedMs : null, (32768 & 268402687) != 0 ? it.activities : null, (268402687 & 65536) != 0 ? it.notes : null, (268402687 & 131072) != 0 ? it.line : null, (268402687 & 262144) != 0 ? it.steers : null, (268402687 & 524288) != 0 ? it.keptPage : null, (268402687 & 1048576) != 0 ? it.keptPageClosed : null, (268402687 & 2097152) != 0 ? it.stepActions : null, (268402687 & 4194304) != 0 ? it.goals : null, (268402687 & 8388608) != 0 ? it.deskReply : null, (268402687 & 16777216) != 0 ? it.deskTasks : null, (268402687 & 33554432) != 0 ? it.deskTool : str, (268402687 & 67108864) != 0 ? it.callId : null, (268402687 & 134217728) != 0 ? it.atMs : null);
        }
    }

    private final C12111 context(String runId, StringBuilder reply, List<String> tasks, DeskToolExecutor exec) {
        return new C12111(reply, this, runId, exec, tasks);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object prepare(DeskBrain deskBrain, Continuation<? super Unit> continuation) {
        C12161 c12161;
        if (continuation instanceof C12161) {
            c12161 = (C12161) continuation;
            if ((c12161.label & Integer.MIN_VALUE) != 0) {
                c12161.label -= Integer.MIN_VALUE;
            } else {
                c12161 = new C12161(continuation);
            }
        } else {
            c12161 = new C12161(continuation);
        }
        Object objWithContext = c12161.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12161.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineContext io2 = this.vm.getIo();
            DeskChatOps$prepare$prior$1 deskChatOps$prepare$prior$1 = new DeskChatOps$prepare$prior$1(this, null);
            c12161.L$0 = deskBrain;
            c12161.label = 1;
            objWithContext = BuildersKt.withContext(io2, deskChatOps$prepare$prior$1, c12161);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            deskBrain = (DeskBrain) c12161.L$0;
            ResultKt.throwOnFailure(objWithContext);
        }
        List<Turn> list = (List) objWithContext;
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.said;
        List<Turn> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(UserWords.INSTANCE.saidToDesk(((Turn) it.next()).getUserText()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList2.add(obj);
            }
        }
        copyOnWriteArrayList.addAllAbsent(arrayList2);
        deskBrain.seed(list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:39:0x007d A[PHI: r8
  0x007d: PHI (r8v7 com.wangzan101.mika.core.frontdesk.DeskToolExecutor) = (r8v6 com.wangzan101.mika.core.frontdesk.DeskToolExecutor), (r8v8 com.wangzan101.mika.core.frontdesk.DeskToolExecutor) binds: [B:36:0x0078, B:33:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object executor(DeskWords deskWords, Continuation<? super DeskToolExecutor> continuation) {
        C12141 c12141;
        DeskToolExecutor deskToolExecutor;
        int i;
        DeskToolExecutor deskToolExecutor2;
        if (continuation instanceof C12141) {
            c12141 = (C12141) continuation;
            if ((c12141.label & Integer.MIN_VALUE) != 0) {
                c12141.label -= Integer.MIN_VALUE;
            } else {
                c12141 = new C12141(continuation);
            }
        } else {
            c12141 = new C12141(continuation);
        }
        Object obj = c12141.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c12141.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            int i3 = deskWords == DeskWords.INSTANCE.getNone() ? 1 : 0;
            synchronized (this) {
                try {
                    deskToolExecutor = i3 != 0 ? this.reportExecutor : this.executor;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (deskToolExecutor != null) {
                return deskToolExecutor;
            }
            CoroutineContext io2 = this.vm.getIo();
            DeskChatOps$executor$made$1 deskChatOps$executor$made$1 = new DeskChatOps$executor$made$1(this, deskWords, null);
            c12141.I$0 = i3;
            c12141.label = 1;
            Object objWithContext = BuildersKt.withContext(io2, deskChatOps$executor$made$1, c12141);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            int i4 = i3;
            obj = objWithContext;
            i = i4;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = c12141.I$0;
            ResultKt.throwOnFailure(obj);
        }
        DeskToolExecutor deskToolExecutor3 = (DeskToolExecutor) obj;
        synchronized (this) {
            try {
                if (i != 0) {
                    deskToolExecutor2 = this.reportExecutor;
                    if (deskToolExecutor2 == null) {
                        this.reportExecutor = deskToolExecutor3;
                    } else {
                        deskToolExecutor3 = deskToolExecutor2;
                    }
                } else {
                    deskToolExecutor2 = this.executor;
                    if (deskToolExecutor2 == null) {
                        this.executor = deskToolExecutor3;
                    } else {
                        deskToolExecutor3 = deskToolExecutor2;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return deskToolExecutor3;
    }

    private final String remember(String text) {
        String strSaidToDesk = UserWords.INSTANCE.saidToDesk(text);
        if (!StringsKt.isBlank(strSaidToDesk)) {
            this.said.add(strSaidToDesk);
        }
        return strSaidToDesk;
    }

    private final String noticeText(DeskReport report) {
        return "task_id " + report.getEvent().getTaskId() + " · " + UiTextKt.tr(R.string.desk_report_line, report.getTitle(), StringsKt.take(DeskNotifier.INSTANCE.line(report.getEvent()), DeskLinesKt.DESK_RESULT_MAX_CHARS));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String toolLabel(String name, String taskId) {
        Object next;
        Iterator<T> it = this._ui.getValue().getDeskTasks().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((DeskTaskView) next).getTaskId(), taskId));
        DeskTaskView deskTaskView = (DeskTaskView) next;
        String title = deskTaskView != null ? deskTaskView.getTitle() : null;
        if (title == null) {
            title = "";
        }
        int iHashCode = name.hashCode();
        if (iHashCode == -1571636182) {
            if (name.equals(DeskTools.CANCEL)) {
                return UiTextKt.tr(R.string.desk_tool_cancelled, title);
            }
            return null;
        }
        if (iHashCode == -311503514) {
            if (name.equals(DeskTools.ANSWER)) {
                return UiTextKt.tr(R.string.desk_tool_answered, title);
            }
            return null;
        }
        if (iHashCode == 164668203 && name.equals(DeskTools.ADD)) {
            return UiTextKt.tr(R.string.desk_tool_added, title);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void update(String runId, Function1<? super Exchange, Exchange> change) {
        ChatUi value;
        ChatUi chatUiCopy;
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        do {
            value = mutableStateFlow.getValue();
            chatUiCopy = value;
            if (Intrinsics.areEqual(chatUiCopy.getConversationId(), this.conversationId)) {
                List<Exchange> exchanges = chatUiCopy.getExchanges();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(exchanges, 10));
                for (Exchange exchangeInvoke : exchanges) {
                    if (Intrinsics.areEqual(exchangeInvoke.getRunId(), runId)) {
                        exchangeInvoke = change.invoke(exchangeInvoke);
                    }
                    arrayList.add(exchangeInvoke);
                }
                chatUiCopy = chatUiCopy.copy((512 & 1) != 0 ? chatUiCopy.conversationId : null, (512 & 2) != 0 ? chatUiCopy.exchanges : arrayList, (512 & 4) != 0 ? chatUiCopy.projectId : null, (512 & 8) != 0 ? chatUiCopy.blocked : null, (512 & 16) != 0 ? chatUiCopy.pip : null, (512 & 32) != 0 ? chatUiCopy.composer : null, (512 & 64) != 0 ? chatUiCopy.queued : null, (512 & 128) != 0 ? chatUiCopy.deskTasks : null, (512 & 256) != 0 ? chatUiCopy.takeoverStage : null, (512 & 512) != 0 ? chatUiCopy.attachEnabled : false, (512 & 1024) != 0 ? chatUiCopy.input : null, (512 & 2048) != 0 ? chatUiCopy.attachments : null, (512 & 4096) != 0 ? chatUiCopy.importing : false, (512 & 8192) != 0 ? chatUiCopy.rejectedAttachments : null, (512 & 16384) != 0 ? chatUiCopy.overLimit : 0, (512 & 32768) != 0 ? chatUiCopy.sharedDraft : null, (512 & 65536) != 0 ? chatUiCopy.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUiCopy.quote : null);
            }
        } while (!mutableStateFlow.compareAndSet(value, chatUiCopy));
    }

    private final void remove(String runId) {
        ChatUi value;
        ChatUi chatUiCopy;
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        do {
            value = mutableStateFlow.getValue();
            chatUiCopy = value;
            if (Intrinsics.areEqual(chatUiCopy.getConversationId(), this.conversationId)) {
                List<Exchange> exchanges = chatUiCopy.getExchanges();
                ArrayList arrayList = new ArrayList();
                for (Object obj : exchanges) {
                    if (!Intrinsics.areEqual(((Exchange) obj).getRunId(), runId)) {
                        arrayList.add(obj);
                    }
                }
                chatUiCopy = chatUiCopy.copy((512 & 1) != 0 ? chatUiCopy.conversationId : null, (512 & 2) != 0 ? chatUiCopy.exchanges : arrayList, (512 & 4) != 0 ? chatUiCopy.projectId : null, (512 & 8) != 0 ? chatUiCopy.blocked : null, (512 & 16) != 0 ? chatUiCopy.pip : null, (512 & 32) != 0 ? chatUiCopy.composer : null, (512 & 64) != 0 ? chatUiCopy.queued : null, (512 & 128) != 0 ? chatUiCopy.deskTasks : null, (512 & 256) != 0 ? chatUiCopy.takeoverStage : null, (512 & 512) != 0 ? chatUiCopy.attachEnabled : false, (512 & 1024) != 0 ? chatUiCopy.input : null, (512 & 2048) != 0 ? chatUiCopy.attachments : null, (512 & 4096) != 0 ? chatUiCopy.importing : false, (512 & 8192) != 0 ? chatUiCopy.rejectedAttachments : null, (512 & 16384) != 0 ? chatUiCopy.overLimit : 0, (512 & 32768) != 0 ? chatUiCopy.sharedDraft : null, (512 & 65536) != 0 ? chatUiCopy.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUiCopy.quote : null);
            }
        } while (!mutableStateFlow.compareAndSet(value, chatUiCopy));
    }

    private final void name(String first) {
        if (this.named) {
            return;
        }
        this.named = true;
        BuildersKt__Builders_commonKt.launch$default(this.vm.getScope(), this.vm.getIo(), null, new C12151(first, null), 2, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.DeskChatOps$name$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeskChatOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.DeskChatOps$name$1", f = "DeskChatOps.kt", i = {}, l = {404}, m = "invokeSuspend", n = {}, s = {})
    static final class C12151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $first;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12151(String str, Continuation<? super C12151> continuation) {
            super(2, continuation);
            this.$first = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DeskChatOps.this.new C12151(this.$first, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12151) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function3<String, String, Continuation<? super Unit>, Object> title = DeskChatOps.this.deps.getTitle();
                    String str = DeskChatOps.this.conversationId;
                    String str2 = this.$first;
                    this.label = 1;
                    if (title.invoke(str, str2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.DeskChatOps$persist$2, reason: invalid class name */
    /* JADX INFO: compiled from: DeskChatOps.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.DeskChatOps$persist$2", f = "DeskChatOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
        final /* synthetic */ Turn $turn;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Turn turn, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$turn = turn;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = DeskChatOps.this.new AnonymousClass2(this.$turn, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DeskChatOps deskChatOps = DeskChatOps.this;
            Turn turn = this.$turn;
            try {
                Result.Companion companion = Result.INSTANCE;
                ConversationStore.append$default(deskChatOps.vm.getStore(), deskChatOps.conversationId, turn, null, 4, null);
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Result.m9748boximpl(objM9749constructorimpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object persist(Turn turn, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(this.vm.getIo(), new AnonymousClass2(turn, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    private final String newRunId() {
        return "desk:" + UUID.randomUUID();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String string(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }
}
