package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.cap.sandbox.ImportResult;
import com.wangzan101.mika.chat.BranchWorkspace;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.CurrentChat;
import com.wangzan101.mika.chat.ProjectStore;
import com.wangzan101.mika.chat.SharedDraft;
import com.wangzan101.mika.chat.SharedDraftAttachment;
import com.wangzan101.mika.chat.SharedDraftStore;
import com.wangzan101.mika.chat.WorkspaceResolver;
import com.wangzan101.mika.core.agent.QuoteMessage;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.Prerequisites;
import com.wangzan101.mika.task.QueuedFollowUp;
import com.wangzan101.mika.task.SteerNote;
import com.wangzan101.mika.task.SteerState;
import com.wangzan101.mika.task.TaskCenterStateKt;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: ChatSendOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001:\u0002\u0089\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010V\u001a\u00020Q2\u0006\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020\rJ\u0006\u0010Z\u001a\u00020QJ\u0016\u0010[\u001a\u00020+2\u0006\u0010Y\u001a\u00020\r2\u0006\u0010\\\u001a\u00020]J \u0010^\u001a\u00020_2\u0006\u0010`\u001a\u00020\r2\u0006\u0010a\u001a\u00020\n2\u0006\u0010\\\u001a\u00020]H\u0002J\u0018\u0010b\u001a\u00020+2\u0006\u0010c\u001a\u00020\r2\u0006\u0010Y\u001a\u00020\rH\u0002J\u0018\u0010d\u001a\u00020Q2\u0006\u0010a\u001a\u00020\n2\u0006\u0010Y\u001a\u00020\rH\u0002J\u0010\u0010e\u001a\u00020Q2\u0006\u0010c\u001a\u00020\rH\u0002J&\u0010f\u001a\u00020+2\u0006\u0010Y\u001a\u00020\r2\f\u0010g\u001a\b\u0012\u0004\u0012\u00020h0?2\u0006\u0010\\\u001a\u00020]H\u0002J\u001e\u0010i\u001a\u00020\r2\u0006\u0010Y\u001a\u00020\r2\f\u0010g\u001a\b\u0012\u0004\u0012\u00020h0?H\u0002J\"\u0010j\u001a\u00020Q2\u0006\u0010k\u001a\u00020\r2\u0006\u0010c\u001a\u00020\r2\b\b\u0002\u0010l\u001a\u00020+H\u0002J\u0006\u0010m\u001a\u00020QJ\u000e\u0010n\u001a\u00020+2\u0006\u0010c\u001a\u00020\rJ\u0010\u0010o\u001a\u0004\u0018\u00010\r2\u0006\u0010c\u001a\u00020\rJ\u000e\u0010p\u001a\u00020+2\u0006\u0010q\u001a\u00020\rJ\u0010\u0010r\u001a\u0004\u0018\u00010\r2\u0006\u0010q\u001a\u00020\rJ\u0006\u0010s\u001a\u00020QJ\u0006\u0010t\u001a\u00020QJ\u0006\u0010u\u001a\u00020QJ\u0006\u0010v\u001a\u00020QJ\u0006\u0010w\u001a\u00020QJ\u0006\u0010x\u001a\u00020QJ\u0006\u0010y\u001a\u00020QJ\u000e\u0010z\u001a\u00020Q2\u0006\u0010Y\u001a\u00020\rJ\u000e\u0010{\u001a\u00020Q2\u0006\u0010|\u001a\u00020\u000eJ\u000e\u0010}\u001a\u00020Q2\u0006\u0010|\u001a\u00020\u000eJ-\u0010~\u001a\u00020Q2\f\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020Q0J2\u0014\u0010\u0080\u0001\u001a\u000f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020Q0\u0081\u0001H\u0082\bJ\u0007\u0010\u0082\u0001\u001a\u00020QJ\u0007\u0010\u0083\u0001\u001a\u00020QJ\u0007\u0010\u0084\u0001\u001a\u00020QJ\u0007\u0010\u0085\u0001\u001a\u00020QJ\u0007\u0010\u0086\u0001\u001a\u00020QJ\u0007\u0010\u0087\u0001\u001a\u00020QJ\u0007\u0010\u0088\u0001\u001a\u00020QR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00108B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017*\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00190\tX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f*\u0004\b\u001b\u0010\u0013R/\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u000f\u001a\u0004\u0018\u00010 8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&*\u0004\b\"\u0010\u0013R/\u0010'\u001a\u0004\u0018\u00010 2\b\u0010\u000f\u001a\u0004\u0018\u00010 8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b)\u0010$\"\u0004\b*\u0010&*\u0004\b(\u0010\u0013R+\u0010,\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020+8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b.\u0010/\"\u0004\b0\u00101*\u0004\b-\u0010\u0013R+\u00102\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020+8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b4\u0010/\"\u0004\b5\u00101*\u0004\b3\u0010\u0013R\u000e\u00106\u001a\u000207X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010<\u001a\b\u0012\u0004\u0012\u00020+0=X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0?0=X\u0082\u0004¢\u0006\u0002\n\u0000RV\u0010@\u001aH\b\u0001\u0012\u0013\u0012\u00110\r¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(D\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\r0?¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(E\u0012\n\u0012\b\u0012\u0004\u0012\u00020G0F\u0012\u0006\u0012\u0004\u0018\u00010\u00010AX\u0082\u0004¢\u0006\u0004\n\u0002\u0010HR\u0014\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00100JX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010K\u001a\u0004\u0018\u00010LX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010M\u001a\u0004\u0018\u00010NX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010O\u001a\b\u0012\u0004\u0012\u00020+0JX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010P\u001a\b\u0012\u0004\u0012\u00020Q0JX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010R\u001a\u0004\u0018\u00010SX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010T\u001a\u0004\u0018\u00010UX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u008a\u0001"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatSendOps;", "", "vm", "Lcom/wangzan101/mika/chat/ui/ChatViewModel;", "session", "Lcom/wangzan101/mika/chat/ui/ChatSession;", "<init>", "(Lcom/wangzan101/mika/chat/ui/ChatViewModel;Lcom/wangzan101/mika/chat/ui/ChatSession;)V", "_ui", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/chat/ui/ChatUi;", "libraryImports", "", "", "", "<set-?>", "", "sharedDraftSerial", "getSharedDraftSerial$delegate", "(Lcom/wangzan101/mika/chat/ui/ChatSendOps;)Ljava/lang/Object;", "getSharedDraftSerial", "()J", "setSharedDraftSerial", "(J)V", "_deleted", "", "liveIndex", "getLiveIndex$delegate", "getLiveIndex", "()I", "setLiveIndex", "(I)V", "Lkotlinx/coroutines/Job;", "lingerJob", "getLingerJob$delegate", "getLingerJob", "()Lkotlinx/coroutines/Job;", "setLingerJob", "(Lkotlinx/coroutines/Job;)V", "pendingStart", "getPendingStart$delegate", "getPendingStart", "setPendingStart", "", "screenSeen", "getScreenSeen$delegate", "getScreenSeen", "()Z", "setScreenSeen", "(Z)V", "pipClosed", "getPipClosed$delegate", "getPipClosed", "setPipClosed", "scope", "Lkotlinx/coroutines/CoroutineScope;", "actions", "Lcom/wangzan101/mika/chat/ui/TaskActions;", "store", "Lcom/wangzan101/mika/chat/ConversationStore;", "serviceBusy", "Lkotlinx/coroutines/flow/StateFlow;", "activeConversations", "", "importAttachments", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", TerminalActivity.EXTRA_CONVERSATION, "uris", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/cap/sandbox/ImportResult;", "Lkotlin/jvm/functions/Function3;", "clock", "Lkotlin/Function0;", "branchWorkspace", "Lcom/wangzan101/mika/chat/BranchWorkspace;", "sharedDrafts", "Lcom/wangzan101/mika/chat/SharedDraftStore;", "teaching", "onTeachingBlocked", "", "projectStore", "Lcom/wangzan101/mika/chat/ProjectStore;", "workspaceResolver", "Lcom/wangzan101/mika/chat/WorkspaceResolver;", "quote", MainScreenWatch.KEY_FROM, "Lcom/wangzan101/mika/core/agent/QuoteMessage$From;", "text", "clearQuote", "send", "check", "Lcom/wangzan101/mika/settings/Prerequisites$Check;", "route", "Lcom/wangzan101/mika/chat/ui/ChatSendOps$Routed;", "words", "ui", "steer", "id", "clearSent", "claim", "sendWithAttachments", "items", "Lcom/wangzan101/mika/chat/ui/PendingAttachment;", "deskTitle", "begin", TaskService.EXTRA_GOAL, "clearDraftAttachments", "startQueued", "cancelQueued", "editQueued", "withdrawSteer", "messageId", "editSteer", "dismissBlocked", "cancel", "resume", "takeOver", "handBack", "finishedMyself", "skip", TaskService.EXTRA_ANSWER, "approve", "key", "decline", "act", "serial", "scoped", "Lkotlin/Function1;", "expandPip", "attendPip", "collapsePip", "closePip", "reopenPip", "togglePipSound", "handOffPendingStart", "Routed", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatSendOps {
    public static final int $stable = 8;
    private final MutableStateFlow<Set<String>> _deleted;
    private final MutableStateFlow<ChatUi> _ui;
    private final TaskActions actions;
    private final StateFlow<List<String>> activeConversations;
    private final BranchWorkspace branchWorkspace;
    private final Function0<Long> clock;
    private final Function3<String, List<String>, Continuation<? super ImportResult>, Object> importAttachments;
    private final Map<String, Integer> libraryImports;
    private final Function0<Unit> onTeachingBlocked;
    private final ProjectStore projectStore;
    private final CoroutineScope scope;
    private final StateFlow<Boolean> serviceBusy;
    private final ChatSession session;
    private final SharedDraftStore sharedDrafts;
    private final ConversationStore store;
    private final Function0<Boolean> teaching;
    private final ChatViewModel vm;
    private final WorkspaceResolver workspaceResolver;

    /* JADX INFO: compiled from: ChatSendOps.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatSendOps$Routed;", "", "<init>", "(Ljava/lang/String;I)V", "NotSent", "Sent", "Importing", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private enum Routed {
        NotSent,
        Sent,
        Importing;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Routed> getEntries() {
            return $ENTRIES;
        }
    }

    public ChatSendOps(ChatViewModel vm, ChatSession session) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(session, "session");
        this.vm = vm;
        this.session = session;
        this._ui = session.get_ui();
        this.libraryImports = session.getLibraryImports();
        this._deleted = session.get_deleted();
        this.scope = vm.getScope();
        this.actions = vm.getActions();
        this.store = vm.getStore();
        this.serviceBusy = vm.getServiceBusy$app_release();
        this.activeConversations = vm.getActiveConversations$app_release();
        this.importAttachments = vm.getImportAttachments$app_release();
        this.clock = vm.getClock$app_release();
        this.branchWorkspace = vm.getBranchWorkspace();
        this.sharedDrafts = vm.getSharedDrafts();
        this.teaching = vm.getTeaching$app_release();
        this.onTeachingBlocked = vm.getOnTeachingBlocked$app_release();
        this.projectStore = vm.getProjectStore();
        this.workspaceResolver = vm.getWorkspaceResolver();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getSharedDraftSerial() {
        return this.session.getSharedDraftSerial();
    }

    private final void setSharedDraftSerial(long j) {
        this.session.setSharedDraftSerial(j);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPendingStart(Job job) {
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

    public final void quote(QuoteMessage.From from, String text) {
        ChatUi value;
        ChatUi chatUi;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(text, "text");
        String string = StringsKt.trim((CharSequence) text).toString();
        if (string.length() > 0) {
            this.session.draftConversation();
            MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
            do {
                value = mutableStateFlow.getValue();
                chatUi = value;
            } while (!mutableStateFlow.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : new QuoteMessage.Quote(from, string))));
        }
    }

    public final void clearQuote() {
        ChatUi value;
        ChatUi chatUi;
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        do {
            value = mutableStateFlow.getValue();
            chatUi = value;
        } while (!mutableStateFlow.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
    }

    public final boolean send(String text, Prerequisites.Check check) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(check, "check");
        if (this.teaching.invoke().booleanValue()) {
            this.onTeachingBlocked.invoke();
            return false;
        }
        this.session.refreshParallel();
        ChatUi value = this._ui.getValue();
        if (value.getImporting()) {
            return false;
        }
        Routed routedRoute = route(StringsKt.trim((CharSequence) text).toString(), value, check);
        if (routedRoute == Routed.Sent) {
            clearSent(value, text);
        }
        return routedRoute != Routed.NotSent;
    }

    private final Routed route(String words, ChatUi ui, Prerequisites.Check check) {
        ChatUi value;
        ChatUi chatUi;
        String conversationId;
        String strCompose = QuoteMessage.INSTANCE.compose(ui.getQuote(), words);
        ChatDesk chatDeskDeskFor$app_release = this.vm.deskFor$app_release(ui.getConversationId());
        String str = words;
        if (str.length() > 0 && (conversationId = ui.getConversationId()) != null && this.vm.getOwnerAnswer$app_release().invoke(conversationId, strCompose).booleanValue()) {
            return Routed.Sent;
        }
        if (str.length() <= 0 || ui.getComposer() != ComposerMode.Answer) {
            if (!ui.getAttachments().isEmpty()) {
                if ((chatDeskDeskFor$app_release != null || ui.getComposer() == ComposerMode.Idle) && sendWithAttachments(strCompose, ui.getAttachments(), check)) {
                    return Routed.Importing;
                }
                return Routed.NotSent;
            }
            if (str.length() == 0) {
                return Routed.NotSent;
            }
            if (!check.getCanStartTask()) {
                MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
                do {
                    value = mutableStateFlow.getValue();
                    chatUi = value;
                } while (!mutableStateFlow.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : check.getBlockers(), (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
                return Routed.NotSent;
            }
            String conversationId2 = ui.getConversationId();
            if (conversationId2 == null) {
                conversationId2 = this.store.newConversation();
            }
            String str2 = conversationId2;
            if (chatDeskDeskFor$app_release != null) {
                claim(str2);
                return chatDeskDeskFor$app_release.line(str2).send(strCompose) ? Routed.Sent : Routed.NotSent;
            }
            if (ui.getComposer() == ComposerMode.Busy) {
                return steer(str2, strCompose) ? Routed.Sent : Routed.NotSent;
            }
            if (ui.getComposer() != ComposerMode.Idle) {
                return Routed.NotSent;
            }
            begin$default(this, strCompose, str2, false, 4, null);
            return Routed.Sent;
        }
        if (!this.session.parallel()) {
            this.actions.answer(strCompose);
        } else {
            String conversationId3 = this._ui.getValue().getConversationId();
            if (conversationId3 != null && this.activeConversations.getValue().contains(conversationId3)) {
                this.actions.answerIn(conversationId3, strCompose);
            }
        }
        return Routed.Sent;
    }

    private final boolean steer(String id, String text) {
        ChatUi value;
        ChatUi chatUiCopy;
        int size = this._ui.getValue().getExchanges().size();
        int liveIndex = getLiveIndex();
        if (liveIndex < 0 || liveIndex >= size) {
            return false;
        }
        Job pendingStart = getPendingStart();
        if (pendingStart != null && pendingStart.isActive()) {
            return false;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        SteerNote steerNote = new SteerNote(string, text, SteerState.Pending, null, null, false, 56, null);
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        do {
            value = mutableStateFlow.getValue();
            chatUiCopy = value;
            int size2 = chatUiCopy.getExchanges().size();
            int liveIndex2 = getLiveIndex();
            if (liveIndex2 >= 0 && liveIndex2 < size2) {
                List mutableList = CollectionsKt.toMutableList((Collection) chatUiCopy.getExchanges());
                int liveIndex3 = getLiveIndex();
                Exchange exchange = (Exchange) mutableList.get(getLiveIndex());
                mutableList.set(liveIndex3, exchange.copy((268402687 & 1) != 0 ? exchange.goal : null, (268402687 & 2) != 0 ? exchange.steps : null, (268402687 & 4) != 0 ? exchange.status : null, (268402687 & 8) != 0 ? exchange.live : false, (268402687 & 16) != 0 ? exchange.runId : null, (268402687 & 32) != 0 ? exchange.waitingForModel : false, (268402687 & 64) != 0 ? exchange.draft : null, (268402687 & 128) != 0 ? exchange.memoryNotes : null, (268402687 & 256) != 0 ? exchange.usedMemory : null, (268402687 & 512) != 0 ? exchange.skillNotes : null, (268402687 & 1024) != 0 ? exchange.files : null, (268402687 & 2048) != 0 ? exchange.audios : null, (268402687 & 4096) != 0 ? exchange.photos : null, (268402687 & 8192) != 0 ? exchange.startedAt : 0L, (268402687 & 16384) != 0 ? exchange.elapsedMs : null, (32768 & 268402687) != 0 ? exchange.activities : null, (268402687 & 65536) != 0 ? exchange.notes : null, (268402687 & 131072) != 0 ? exchange.line : null, (268402687 & 262144) != 0 ? exchange.steers : CollectionsKt.plus((Collection<? extends SteerNote>) exchange.getSteers(), steerNote), (268402687 & 524288) != 0 ? exchange.keptPage : null, (268402687 & 1048576) != 0 ? exchange.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchange.stepActions : null, (268402687 & 4194304) != 0 ? exchange.goals : null, (268402687 & 8388608) != 0 ? exchange.deskReply : null, (268402687 & 16777216) != 0 ? exchange.deskTasks : null, (268402687 & 33554432) != 0 ? exchange.deskTool : null, (268402687 & 67108864) != 0 ? exchange.callId : null, (268402687 & 134217728) != 0 ? exchange.atMs : null));
                chatUiCopy = chatUiCopy.copy((512 & 1) != 0 ? chatUiCopy.conversationId : null, (512 & 2) != 0 ? chatUiCopy.exchanges : mutableList, (512 & 4) != 0 ? chatUiCopy.projectId : null, (512 & 8) != 0 ? chatUiCopy.blocked : null, (512 & 16) != 0 ? chatUiCopy.pip : null, (512 & 32) != 0 ? chatUiCopy.composer : null, (512 & 64) != 0 ? chatUiCopy.queued : null, (512 & 128) != 0 ? chatUiCopy.deskTasks : null, (512 & 256) != 0 ? chatUiCopy.takeoverStage : null, (512 & 512) != 0 ? chatUiCopy.attachEnabled : false, (512 & 1024) != 0 ? chatUiCopy.input : null, (512 & 2048) != 0 ? chatUiCopy.attachments : null, (512 & 4096) != 0 ? chatUiCopy.importing : false, (512 & 8192) != 0 ? chatUiCopy.rejectedAttachments : null, (512 & 16384) != 0 ? chatUiCopy.overLimit : 0, (512 & 32768) != 0 ? chatUiCopy.sharedDraft : null, (512 & 65536) != 0 ? chatUiCopy.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUiCopy.quote : null);
            }
        } while (!mutableStateFlow.compareAndSet(value, chatUiCopy));
        this.actions.steer(id, steerNote.getId(), text);
        return true;
    }

    private final void clearSent(ChatUi ui, String text) {
        ChatUi value;
        ChatUi chatUi;
        ChatUi value2;
        ChatUi chatUiCopy;
        SharedDraft sharedDraft = ui.getSharedDraft();
        if (sharedDraft != null) {
            if (sharedDraft.getAttachments().isEmpty()) {
                this.vm.getDrafting().discardSharedDraft(sharedDraft);
            } else {
                SharedDraft sharedDraftCopy$default = SharedDraft.copy$default(sharedDraft, null, "", null, 5, null);
                SharedDraftStore sharedDraftStore = this.sharedDrafts;
                if (sharedDraftStore != null) {
                    sharedDraftStore.save(sharedDraftCopy$default);
                }
                MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
                do {
                    value2 = mutableStateFlow.getValue();
                    chatUiCopy = value2;
                    if (Intrinsics.areEqual(chatUiCopy.getSharedDraft(), sharedDraft)) {
                        chatUiCopy = chatUiCopy.copy((512 & 1) != 0 ? chatUiCopy.conversationId : null, (512 & 2) != 0 ? chatUiCopy.exchanges : null, (512 & 4) != 0 ? chatUiCopy.projectId : null, (512 & 8) != 0 ? chatUiCopy.blocked : null, (512 & 16) != 0 ? chatUiCopy.pip : null, (512 & 32) != 0 ? chatUiCopy.composer : null, (512 & 64) != 0 ? chatUiCopy.queued : null, (512 & 128) != 0 ? chatUiCopy.deskTasks : null, (512 & 256) != 0 ? chatUiCopy.takeoverStage : null, (512 & 512) != 0 ? chatUiCopy.attachEnabled : false, (512 & 1024) != 0 ? chatUiCopy.input : null, (512 & 2048) != 0 ? chatUiCopy.attachments : null, (512 & 4096) != 0 ? chatUiCopy.importing : false, (512 & 8192) != 0 ? chatUiCopy.rejectedAttachments : null, (512 & 16384) != 0 ? chatUiCopy.overLimit : 0, (512 & 32768) != 0 ? chatUiCopy.sharedDraft : sharedDraftCopy$default, (512 & 65536) != 0 ? chatUiCopy.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUiCopy.quote : null);
                    }
                } while (!mutableStateFlow.compareAndSet(value2, chatUiCopy));
            }
        }
        MutableStateFlow<ChatUi> mutableStateFlow2 = this._ui;
        do {
            value = mutableStateFlow2.getValue();
            chatUi = value;
        } while (!mutableStateFlow2.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : Intrinsics.areEqual(chatUi.getInput(), text) ? "" : chatUi.getInput(), (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void claim(String id) {
        ProjectStore projectStore;
        String projectId = this._ui.getValue().getProjectId();
        if (projectId == null) {
            projectId = this.store.projectId(id);
        }
        if (projectId == null || ((projectStore = this.projectStore) != null && projectStore.get(projectId) == null)) {
            projectId = null;
        }
        if (projectId != null && !Intrinsics.areEqual(this.store.projectId(id), projectId)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                ChatSendOps chatSendOps = this;
                Result.m9749constructorimpl(Boolean.valueOf(this.store.setProject(id, projectId)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
        }
        WorkspaceResolver workspaceResolver = this.workspaceResolver;
        if (workspaceResolver != null) {
            workspaceResolver.setDraftProject(id, null);
        }
        this.session.markCurrent(new CurrentChat.Open(id));
    }

    private final boolean sendWithAttachments(String text, List<PendingAttachment> items, Prerequisites.Check check) {
        ArrayList arrayListEmptyList;
        ChatUi value;
        ChatUi chatUi;
        List<SharedDraftAttachment> attachments;
        ChatUi value2;
        ChatUi chatUi2;
        if (!check.getCanStartTask()) {
            MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
            do {
                value2 = mutableStateFlow.getValue();
                chatUi2 = value2;
            } while (!mutableStateFlow.compareAndSet(value2, chatUi2.copy((512 & 1) != 0 ? chatUi2.conversationId : null, (512 & 2) != 0 ? chatUi2.exchanges : null, (512 & 4) != 0 ? chatUi2.projectId : null, (512 & 8) != 0 ? chatUi2.blocked : check.getBlockers(), (512 & 16) != 0 ? chatUi2.pip : null, (512 & 32) != 0 ? chatUi2.composer : null, (512 & 64) != 0 ? chatUi2.queued : null, (512 & 128) != 0 ? chatUi2.deskTasks : null, (512 & 256) != 0 ? chatUi2.takeoverStage : null, (512 & 512) != 0 ? chatUi2.attachEnabled : false, (512 & 1024) != 0 ? chatUi2.input : null, (512 & 2048) != 0 ? chatUi2.attachments : null, (512 & 4096) != 0 ? chatUi2.importing : false, (512 & 8192) != 0 ? chatUi2.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi2.overLimit : 0, (512 & 32768) != 0 ? chatUi2.sharedDraft : null, (512 & 65536) != 0 ? chatUi2.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi2.quote : null)));
            return false;
        }
        String strDraftConversation = this.session.draftConversation();
        ComposerDraft composerDraftDraft = ChatUiStateKt.draft(this._ui.getValue());
        long sharedDraftSerial = getSharedDraftSerial();
        SharedDraft sharedDraft = composerDraftDraft.getSharedDraft();
        if (sharedDraft == null || (attachments = sharedDraft.getAttachments()) == null) {
            arrayListEmptyList = null;
        } else {
            List<SharedDraftAttachment> list = attachments;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((SharedDraftAttachment) it.next()).getFileName());
            }
            arrayListEmptyList = arrayList;
        }
        if (arrayListEmptyList == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        SharedDraftStore sharedDraftStore = this.sharedDrafts;
        if (sharedDraftStore != null) {
            sharedDraftStore.setImporting((Collection<String>) arrayListEmptyList, true);
        }
        List<PendingAttachment> list2 = items;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((PendingAttachment) it2.next()).getUri());
        }
        List<String> listDistinct = CollectionsKt.distinct(arrayList2);
        for (String str : listDistinct) {
            Map<String, Integer> map = this.libraryImports;
            Integer num = map.get(str);
            map.put(str, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        }
        MutableStateFlow<ChatUi> mutableStateFlow2 = this._ui;
        do {
            value = mutableStateFlow2.getValue();
            chatUi = value;
        } while (!mutableStateFlow2.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : true, (512 & 8192) != 0 ? chatUi.rejectedAttachments : CollectionsKt.emptyList(), (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass4(items, this, strDraftConversation, arrayListEmptyList, listDistinct, text, sharedDraftSerial, composerDraftDraft, null), 3, null);
        return true;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatSendOps$sendWithAttachments$4, reason: invalid class name */
    /* JADX INFO: compiled from: ChatSendOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatSendOps$sendWithAttachments$4", f = "ChatSendOps.kt", i = {0, 2, 2, 2, 2, 2}, l = {180, 183, 196}, m = "invokeSuspend", n = {"workspaceItems", "checks", "added", "rejected", "failures", UiStates.CHECKED}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "I$0"})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ List<String> $importedUris;
        final /* synthetic */ List<String> $importingFileNames;
        final /* synthetic */ List<PendingAttachment> $items;
        final /* synthetic */ long $serialBefore;
        final /* synthetic */ ComposerDraft $submitted;
        final /* synthetic */ String $text;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ ChatSendOps this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(List<PendingAttachment> list, ChatSendOps chatSendOps, String str, List<String> list2, List<String> list3, String str2, long j, ComposerDraft composerDraft, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$items = list;
            this.this$0 = chatSendOps;
            this.$id = str;
            this.$importingFileNames = list2;
            this.$importedUris = list3;
            this.$text = str2;
            this.$serialBefore = j;
            this.$submitted = composerDraft;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$items, this.this$0, this.$id, this.$importingFileNames, this.$importedUris, this.$text, this.$serialBefore, this.$submitted, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:205:0x01d2 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:80:0x01a7 A[Catch: all -> 0x0043, CancellationException -> 0x0046, Exception -> 0x02b8, TryCatch #1 {Exception -> 0x02b8, blocks: (B:8:0x002d, B:86:0x01f7, B:78:0x01a1, B:80:0x01a7, B:82:0x01b3, B:83:0x01d2, B:87:0x021e, B:12:0x003c, B:61:0x0141, B:19:0x004d, B:48:0x00f5, B:51:0x00fb, B:52:0x00ff, B:54:0x0105, B:55:0x0120, B:57:0x0126, B:58:0x0134, B:62:0x0145, B:64:0x014f, B:66:0x0156, B:77:0x0180, B:69:0x0160, B:70:0x0164, B:72:0x016a, B:74:0x0178, B:88:0x0224, B:89:0x0239, B:91:0x023f, B:92:0x024d, B:22:0x0057, B:23:0x0066, B:25:0x006c, B:27:0x0079, B:28:0x007d, B:30:0x0089, B:39:0x00b2, B:41:0x00ba, B:42:0x00ce, B:44:0x00d4, B:45:0x00e5, B:33:0x0093, B:34:0x0097, B:36:0x009d, B:38:0x00ad), top: B:204:0x000f, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:82:0x01b3 A[Catch: all -> 0x0043, CancellationException -> 0x0046, Exception -> 0x02b8, LOOP:0: B:78:0x01a1->B:82:0x01b3, LOOP_END, TryCatch #1 {Exception -> 0x02b8, blocks: (B:8:0x002d, B:86:0x01f7, B:78:0x01a1, B:80:0x01a7, B:82:0x01b3, B:83:0x01d2, B:87:0x021e, B:12:0x003c, B:61:0x0141, B:19:0x004d, B:48:0x00f5, B:51:0x00fb, B:52:0x00ff, B:54:0x0105, B:55:0x0120, B:57:0x0126, B:58:0x0134, B:62:0x0145, B:64:0x014f, B:66:0x0156, B:77:0x0180, B:69:0x0160, B:70:0x0164, B:72:0x016a, B:74:0x0178, B:88:0x0224, B:89:0x0239, B:91:0x023f, B:92:0x024d, B:22:0x0057, B:23:0x0066, B:25:0x006c, B:27:0x0079, B:28:0x007d, B:30:0x0089, B:39:0x00b2, B:41:0x00ba, B:42:0x00ce, B:44:0x00d4, B:45:0x00e5, B:33:0x0093, B:34:0x0097, B:36:0x009d, B:38:0x00ad), top: B:204:0x000f, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:85:0x01f6 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x01f4 -> B:86:0x01f7). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r32) {
            /*
                Method dump skipped, instruction units count: 1297
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.chat.ui.ChatSendOps.AnonymousClass4.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ComposerDraft invokeSuspend$lambda$8(ImportResult importResult, ComposerDraft composerDraft) {
            return composerDraft.copy((247 & 1) != 0 ? composerDraft.input : null, (247 & 2) != 0 ? composerDraft.attachments : null, (247 & 4) != 0 ? composerDraft.quote : null, (247 & 8) != 0 ? composerDraft.sharedDraft : null, (247 & 16) != 0 ? composerDraft.importing : false, (247 & 32) != 0 ? composerDraft.rejected : importResult.getFailures(), (247 & 64) != 0 ? composerDraft.overLimit : 0, (247 & 128) != 0 ? composerDraft.projectId : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String deskTitle(String text, List<PendingAttachment> items) {
        String string = StringsKt.trim((CharSequence) QuoteMessage.INSTANCE.words(text)).toString();
        if (StringsKt.isBlank(string)) {
            string = CollectionsKt.joinToString$default(items, "、", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatSendOps$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChatSendOps.deskTitle$lambda$18$lambda$17((PendingAttachment) obj);
                }
            }, 30, null);
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence deskTitle$lambda$18$lambda$17(PendingAttachment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName();
    }

    static /* synthetic */ void begin$default(ChatSendOps chatSendOps, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        chatSendOps.begin(str, str2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void begin(String goal, String id, boolean clearDraftAttachments) {
        ChatUi value;
        ChatUi chatUi;
        List mutableList;
        Job lingerJob = getLingerJob();
        if (lingerJob != null) {
            Job.DefaultImpls.cancel$default(lingerJob, (CancellationException) null, 1, (Object) null);
        }
        if (clearDraftAttachments) {
            ChatDraftOps.discardSharedDraft$default(this.vm.getDrafting(), null, 1, null);
        }
        claim(id);
        setScreenSeen(false);
        setPipClosed(false);
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        while (true) {
            ChatUi value2 = mutableStateFlow.getValue();
            ChatUi chatUi2 = value2;
            setLiveIndex(chatUi2.getExchanges().size());
            List<PendingAttachment> listEmptyList = clearDraftAttachments ? CollectionsKt.emptyList() : chatUi2.getAttachments();
            MutableStateFlow<ChatUi> mutableStateFlow2 = mutableStateFlow;
            List listPlus = CollectionsKt.plus((Collection<? extends Exchange>) chatUi2.getExchanges(), new Exchange(goal, CollectionsKt.emptyList(), ExchangeStatus.Working.INSTANCE, true, null, false, null, null, null, null, null, null, null, this.clock.invoke().longValue(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 268427248, null));
            PipUi pipUiGated = this.session.gated(new PipUi(true, null, false, false, 14, null));
            ComposerMode composerMode = ComposerMode.Busy;
            List<QueuedFollowUp> queued = chatUi2.getQueued();
            ArrayList arrayList = new ArrayList();
            for (Object obj : queued) {
                if (!Intrinsics.areEqual(((QueuedFollowUp) obj).getText(), goal)) {
                    arrayList.add(obj);
                }
            }
            if (mutableStateFlow2.compareAndSet(value2, chatUi2.copy((512 & 1) != 0 ? chatUi2.conversationId : id, (512 & 2) != 0 ? chatUi2.exchanges : listPlus, (512 & 4) != 0 ? chatUi2.projectId : null, (512 & 8) != 0 ? chatUi2.blocked : null, (512 & 16) != 0 ? chatUi2.pip : pipUiGated, (512 & 32) != 0 ? chatUi2.composer : composerMode, (512 & 64) != 0 ? chatUi2.queued : arrayList, (512 & 128) != 0 ? chatUi2.deskTasks : null, (512 & 256) != 0 ? chatUi2.takeoverStage : null, (512 & 512) != 0 ? chatUi2.attachEnabled : false, (512 & 1024) != 0 ? chatUi2.input : null, (512 & 2048) != 0 ? chatUi2.attachments : listEmptyList, (512 & 4096) != 0 ? chatUi2.importing : false, (512 & 8192) != 0 ? chatUi2.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi2.overLimit : 0, (512 & 32768) != 0 ? chatUi2.sharedDraft : null, (512 & 65536) != 0 ? chatUi2.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi2.quote : null))) {
                break;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
        if (this.serviceBusy.getValue().booleanValue() && !this.session.parallel()) {
            MutableStateFlow<ChatUi> mutableStateFlow3 = this._ui;
            do {
                value = mutableStateFlow3.getValue();
                chatUi = value;
                mutableList = CollectionsKt.toMutableList((Collection) chatUi.getExchanges());
                int liveIndex = getLiveIndex();
                Exchange exchange = (Exchange) mutableList.get(getLiveIndex());
                mutableList.set(liveIndex, exchange.copy((268402687 & 1) != 0 ? exchange.goal : null, (268402687 & 2) != 0 ? exchange.steps : null, (268402687 & 4) != 0 ? exchange.status : null, (268402687 & 8) != 0 ? exchange.live : false, (268402687 & 16) != 0 ? exchange.runId : null, (268402687 & 32) != 0 ? exchange.waitingForModel : false, (268402687 & 64) != 0 ? exchange.draft : null, (268402687 & 128) != 0 ? exchange.memoryNotes : null, (268402687 & 256) != 0 ? exchange.usedMemory : null, (268402687 & 512) != 0 ? exchange.skillNotes : null, (268402687 & 1024) != 0 ? exchange.files : null, (268402687 & 2048) != 0 ? exchange.audios : null, (268402687 & 4096) != 0 ? exchange.photos : null, (268402687 & 8192) != 0 ? exchange.startedAt : 0L, (268402687 & 16384) != 0 ? exchange.elapsedMs : null, (32768 & 268402687) != 0 ? exchange.activities : null, (268402687 & 65536) != 0 ? exchange.notes : null, (268402687 & 131072) != 0 ? exchange.line : UiTextKt.tr(R.string.chat_wait_previous_task, new Object[0]), (268402687 & 262144) != 0 ? exchange.steers : null, (268402687 & 524288) != 0 ? exchange.keptPage : null, (268402687 & 1048576) != 0 ? exchange.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchange.stepActions : null, (268402687 & 4194304) != 0 ? exchange.goals : null, (268402687 & 8388608) != 0 ? exchange.deskReply : null, (268402687 & 16777216) != 0 ? exchange.deskTasks : null, (268402687 & 33554432) != 0 ? exchange.deskTool : null, (268402687 & 67108864) != 0 ? exchange.callId : null, (268402687 & 134217728) != 0 ? exchange.atMs : null));
            } while (!mutableStateFlow3.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : mutableList, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
            setPendingStart(BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass3(goal, id, null), 3, null));
            return;
        }
        this.actions.start(goal, id);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatSendOps$begin$3, reason: invalid class name */
    /* JADX INFO: compiled from: ChatSendOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatSendOps$begin$3", f = "ChatSendOps.kt", i = {}, l = {288}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $goal;
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(String str, String str2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$goal = str;
            this.$id = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatSendOps.this.new AnonymousClass3(this.$goal, this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatSendOps$begin$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: ChatSendOps.kt */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatSendOps$begin$3$1", f = "ChatSendOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
            /* synthetic */ boolean Z$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(!this.Z$0);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FlowKt.first(ChatSendOps.this.serviceBusy, new AnonymousClass1(null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ChatSendOps.this.setPendingStart(null);
            ChatSendOps.this.actions.start(this.$goal, this.$id);
            return Unit.INSTANCE;
        }
    }

    public final void startQueued() {
        String conversationId = this._ui.getValue().getConversationId();
        if (conversationId == null) {
            return;
        }
        this.actions.drainFollowUps(conversationId);
    }

    public final boolean cancelQueued(String id) {
        ChatUi value;
        ChatUi chatUi;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(id, "id");
        String conversationId = this._ui.getValue().getConversationId();
        if (conversationId == null || !this.actions.cancelFollowUp(conversationId, id)) {
            return false;
        }
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        do {
            value = mutableStateFlow.getValue();
            chatUi = value;
            List<QueuedFollowUp> queued = chatUi.getQueued();
            arrayList = new ArrayList();
            for (Object obj : queued) {
                if (!Intrinsics.areEqual(((QueuedFollowUp) obj).getId(), id)) {
                    arrayList.add(obj);
                }
            }
        } while (!mutableStateFlow.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : arrayList, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
        return true;
    }

    public final String editQueued(String id) {
        Object next;
        ChatUi value;
        ChatUi chatUi;
        Intrinsics.checkNotNullParameter(id, "id");
        ChatUi value2 = this._ui.getValue();
        if (!StringsKt.isBlank(value2.getInput()) || value2.getQuote() != null || !value2.getAttachments().isEmpty() || value2.getImporting()) {
            return null;
        }
        Iterator<T> it = value2.getQueued().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((QueuedFollowUp) next).getId(), id));
        QueuedFollowUp queuedFollowUp = (QueuedFollowUp) next;
        if (queuedFollowUp == null || !ChatUiStateKt.editableSteer(queuedFollowUp.getText()) || !cancelQueued(id)) {
            return null;
        }
        QuoteMessage.Parsed parsed = QuoteMessage.INSTANCE.parse(queuedFollowUp.getText());
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        do {
            value = mutableStateFlow.getValue();
            chatUi = value;
        } while (!mutableStateFlow.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : parsed.getWords(), (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : parsed.getQuote())));
        return parsed.getWords();
    }

    public final boolean withdrawSteer(String messageId) {
        Exchange exchange;
        List<SteerNote> steers;
        Object next;
        ChatUi value;
        ChatUi chatUi;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        ChatUi value2 = this._ui.getValue();
        String conversationId = value2.getConversationId();
        if (conversationId != null && (exchange = (Exchange) CollectionsKt.getOrNull(value2.getExchanges(), getLiveIndex())) != null && (steers = exchange.getSteers()) != null) {
            Iterator<T> it = steers.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((SteerNote) next).getId(), messageId));
            SteerNote steerNote = (SteerNote) next;
            if (steerNote == null || !TaskCenterStateKt.getUnconsumed(steerNote.getState()) || steerNote.getRemote() || !this.actions.withdrawSteer(conversationId, messageId)) {
                return false;
            }
            MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
            do {
                value = mutableStateFlow.getValue();
                chatUi = value;
                List<Exchange> exchanges = chatUi.getExchanges();
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(exchanges, 10));
                for (Exchange exchange2 : exchanges) {
                    List<SteerNote> steers2 = exchange2.getSteers();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(steers2, 10));
                    for (SteerNote steerNoteCopy$default : steers2) {
                        if (Intrinsics.areEqual(steerNoteCopy$default.getId(), messageId)) {
                            steerNoteCopy$default = SteerNote.copy$default(steerNoteCopy$default, null, null, SteerState.Withdrawn, null, null, false, 59, null);
                        }
                        arrayList2.add(steerNoteCopy$default);
                    }
                    arrayList.add(exchange2.copy((268402687 & 1) != 0 ? exchange2.goal : null, (268402687 & 2) != 0 ? exchange2.steps : null, (268402687 & 4) != 0 ? exchange2.status : null, (268402687 & 8) != 0 ? exchange2.live : false, (268402687 & 16) != 0 ? exchange2.runId : null, (268402687 & 32) != 0 ? exchange2.waitingForModel : false, (268402687 & 64) != 0 ? exchange2.draft : null, (268402687 & 128) != 0 ? exchange2.memoryNotes : null, (268402687 & 256) != 0 ? exchange2.usedMemory : null, (268402687 & 512) != 0 ? exchange2.skillNotes : null, (268402687 & 1024) != 0 ? exchange2.files : null, (268402687 & 2048) != 0 ? exchange2.audios : null, (268402687 & 4096) != 0 ? exchange2.photos : null, (268402687 & 8192) != 0 ? exchange2.startedAt : 0L, (268402687 & 16384) != 0 ? exchange2.elapsedMs : null, (32768 & 268402687) != 0 ? exchange2.activities : null, (268402687 & 65536) != 0 ? exchange2.notes : null, (268402687 & 131072) != 0 ? exchange2.line : null, (268402687 & 262144) != 0 ? exchange2.steers : arrayList2, (268402687 & 524288) != 0 ? exchange2.keptPage : null, (268402687 & 1048576) != 0 ? exchange2.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchange2.stepActions : null, (268402687 & 4194304) != 0 ? exchange2.goals : null, (268402687 & 8388608) != 0 ? exchange2.deskReply : null, (268402687 & 16777216) != 0 ? exchange2.deskTasks : null, (268402687 & 33554432) != 0 ? exchange2.deskTool : null, (268402687 & 67108864) != 0 ? exchange2.callId : null, (268402687 & 134217728) != 0 ? exchange2.atMs : null));
                }
            } while (!mutableStateFlow.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : arrayList, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
            return true;
        }
        return false;
    }

    public final String editSteer(String messageId) {
        Exchange exchange;
        List<SteerNote> steers;
        Object next;
        ChatUi value;
        ChatUi chatUi;
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        ChatUi value2 = this._ui.getValue();
        if (StringsKt.isBlank(value2.getInput()) && value2.getQuote() == null && value2.getAttachments().isEmpty() && !value2.getImporting() && (exchange = (Exchange) CollectionsKt.getOrNull(value2.getExchanges(), getLiveIndex())) != null && (steers = exchange.getSteers()) != null) {
            Iterator<T> it = steers.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((SteerNote) next).getId(), messageId));
            SteerNote steerNote = (SteerNote) next;
            if (steerNote != null && ChatUiStateKt.editableSteer(steerNote.getText()) && withdrawSteer(messageId)) {
                QuoteMessage.Parsed parsed = QuoteMessage.INSTANCE.parse(steerNote.getText());
                MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
                do {
                    value = mutableStateFlow.getValue();
                    chatUi = value;
                } while (!mutableStateFlow.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : parsed.getWords(), (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : parsed.getQuote())));
                return parsed.getWords();
            }
        }
        return null;
    }

    public final void dismissBlocked() {
        ChatUi value;
        ChatUi chatUi;
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        do {
            value = mutableStateFlow.getValue();
            chatUi = value;
        } while (!mutableStateFlow.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
    }

    public final void cancel() {
        ChatUi value;
        ChatUi chatUi;
        List mutableList;
        ChatUi value2;
        ChatUi chatUi2;
        List mutableList2;
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        do {
            value = mutableStateFlow.getValue();
            chatUi = value;
            mutableList = CollectionsKt.toMutableList((Collection) chatUi.getExchanges());
            int size = mutableList.size();
            int liveIndex = getLiveIndex();
            if (liveIndex >= 0 && liveIndex < size) {
                int liveIndex2 = getLiveIndex();
                Exchange exchange = (Exchange) mutableList.get(getLiveIndex());
                List<SteerNote> steers = exchange.getSteers();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(steers, 10));
                for (SteerNote steerNoteCopy$default : steers) {
                    if (TaskCenterStateKt.getUnconsumed(steerNoteCopy$default.getState())) {
                        steerNoteCopy$default = SteerNote.copy$default(steerNoteCopy$default, null, null, SteerState.Cancelled, null, null, false, 59, null);
                    }
                    arrayList.add(steerNoteCopy$default);
                }
                mutableList.set(liveIndex2, exchange.copy((268402687 & 1) != 0 ? exchange.goal : null, (268402687 & 2) != 0 ? exchange.steps : null, (268402687 & 4) != 0 ? exchange.status : null, (268402687 & 8) != 0 ? exchange.live : false, (268402687 & 16) != 0 ? exchange.runId : null, (268402687 & 32) != 0 ? exchange.waitingForModel : false, (268402687 & 64) != 0 ? exchange.draft : null, (268402687 & 128) != 0 ? exchange.memoryNotes : null, (268402687 & 256) != 0 ? exchange.usedMemory : null, (268402687 & 512) != 0 ? exchange.skillNotes : null, (268402687 & 1024) != 0 ? exchange.files : null, (268402687 & 2048) != 0 ? exchange.audios : null, (268402687 & 4096) != 0 ? exchange.photos : null, (268402687 & 8192) != 0 ? exchange.startedAt : 0L, (268402687 & 16384) != 0 ? exchange.elapsedMs : null, (32768 & 268402687) != 0 ? exchange.activities : null, (268402687 & 65536) != 0 ? exchange.notes : null, (268402687 & 131072) != 0 ? exchange.line : null, (268402687 & 262144) != 0 ? exchange.steers : arrayList, (268402687 & 524288) != 0 ? exchange.keptPage : null, (268402687 & 1048576) != 0 ? exchange.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchange.stepActions : null, (268402687 & 4194304) != 0 ? exchange.goals : null, (268402687 & 8388608) != 0 ? exchange.deskReply : null, (268402687 & 16777216) != 0 ? exchange.deskTasks : null, (268402687 & 33554432) != 0 ? exchange.deskTool : null, (268402687 & 67108864) != 0 ? exchange.callId : null, (268402687 & 134217728) != 0 ? exchange.atMs : null));
            }
        } while (!mutableStateFlow.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : mutableList, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
        Job pendingStart = getPendingStart();
        if (pendingStart == null || !pendingStart.isActive()) {
            String conversationId = this._ui.getValue().getConversationId();
            if (conversationId == null || !this.activeConversations.getValue().contains(conversationId)) {
                if (!this.session.parallel()) {
                    this.actions.cancel();
                    return;
                }
                conversationId = this._ui.getValue().getConversationId();
                if (conversationId == null || !this.activeConversations.getValue().contains(conversationId)) {
                    return;
                }
            }
            this.actions.cancelIn(conversationId);
            return;
        }
        Job.DefaultImpls.cancel$default(pendingStart, (CancellationException) null, 1, (Object) null);
        setPendingStart(null);
        MutableStateFlow<ChatUi> mutableStateFlow2 = this._ui;
        do {
            value2 = mutableStateFlow2.getValue();
            chatUi2 = value2;
            mutableList2 = CollectionsKt.toMutableList((Collection) chatUi2.getExchanges());
            int size2 = mutableList2.size();
            int liveIndex3 = getLiveIndex();
            if (liveIndex3 >= 0 && liveIndex3 < size2) {
                int liveIndex4 = getLiveIndex();
                Exchange exchange2 = (Exchange) mutableList2.get(getLiveIndex());
                mutableList2.set(liveIndex4, exchange2.copy((268402687 & 1) != 0 ? exchange2.goal : null, (268402687 & 2) != 0 ? exchange2.steps : null, (268402687 & 4) != 0 ? exchange2.status : new ExchangeStatus.Cancelled(null, false, 3, null), (268402687 & 8) != 0 ? exchange2.live : false, (268402687 & 16) != 0 ? exchange2.runId : null, (268402687 & 32) != 0 ? exchange2.waitingForModel : false, (268402687 & 64) != 0 ? exchange2.draft : null, (268402687 & 128) != 0 ? exchange2.memoryNotes : null, (268402687 & 256) != 0 ? exchange2.usedMemory : null, (268402687 & 512) != 0 ? exchange2.skillNotes : null, (268402687 & 1024) != 0 ? exchange2.files : null, (268402687 & 2048) != 0 ? exchange2.audios : null, (268402687 & 4096) != 0 ? exchange2.photos : null, (268402687 & 8192) != 0 ? exchange2.startedAt : 0L, (268402687 & 16384) != 0 ? exchange2.elapsedMs : null, (32768 & 268402687) != 0 ? exchange2.activities : null, (268402687 & 65536) != 0 ? exchange2.notes : null, (268402687 & 131072) != 0 ? exchange2.line : null, (268402687 & 262144) != 0 ? exchange2.steers : null, (268402687 & 524288) != 0 ? exchange2.keptPage : null, (268402687 & 1048576) != 0 ? exchange2.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchange2.stepActions : null, (268402687 & 4194304) != 0 ? exchange2.goals : null, (268402687 & 8388608) != 0 ? exchange2.deskReply : null, (268402687 & 16777216) != 0 ? exchange2.deskTasks : null, (268402687 & 33554432) != 0 ? exchange2.deskTool : null, (268402687 & 67108864) != 0 ? exchange2.callId : null, (268402687 & 134217728) != 0 ? exchange2.atMs : null));
            }
        } while (!mutableStateFlow2.compareAndSet(value2, chatUi2.copy((512 & 1) != 0 ? chatUi2.conversationId : null, (512 & 2) != 0 ? chatUi2.exchanges : mutableList2, (512 & 4) != 0 ? chatUi2.projectId : null, (512 & 8) != 0 ? chatUi2.blocked : null, (512 & 16) != 0 ? chatUi2.pip : new PipUi(false, null, false, false, 15, null), (512 & 32) != 0 ? chatUi2.composer : ComposerMode.Idle, (512 & 64) != 0 ? chatUi2.queued : null, (512 & 128) != 0 ? chatUi2.deskTasks : null, (512 & 256) != 0 ? chatUi2.takeoverStage : null, (512 & 512) != 0 ? chatUi2.attachEnabled : false, (512 & 1024) != 0 ? chatUi2.input : null, (512 & 2048) != 0 ? chatUi2.attachments : null, (512 & 4096) != 0 ? chatUi2.importing : false, (512 & 8192) != 0 ? chatUi2.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi2.overLimit : 0, (512 & 32768) != 0 ? chatUi2.sharedDraft : null, (512 & 65536) != 0 ? chatUi2.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi2.quote : null)));
        setLiveIndex(-1);
    }

    private final void act(Function0<Unit> serial, Function1<? super String, Unit> scoped) {
        if (!this.session.parallel()) {
            serial.invoke();
            return;
        }
        String conversationId = this._ui.getValue().getConversationId();
        if (conversationId != null && this.activeConversations.getValue().contains(conversationId)) {
            scoped.invoke(conversationId);
        }
    }

    public final void expandPip() {
        ChatUi value;
        ChatUi chatUiCopy;
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        do {
            value = mutableStateFlow.getValue();
            chatUiCopy = value;
            if (chatUiCopy.getPip().getVisible()) {
                chatUiCopy = chatUiCopy.copy((512 & 1) != 0 ? chatUiCopy.conversationId : null, (512 & 2) != 0 ? chatUiCopy.exchanges : null, (512 & 4) != 0 ? chatUiCopy.projectId : null, (512 & 8) != 0 ? chatUiCopy.blocked : null, (512 & 16) != 0 ? chatUiCopy.pip : PipUi.copy$default(chatUiCopy.getPip(), false, null, true, false, 11, null), (512 & 32) != 0 ? chatUiCopy.composer : null, (512 & 64) != 0 ? chatUiCopy.queued : null, (512 & 128) != 0 ? chatUiCopy.deskTasks : null, (512 & 256) != 0 ? chatUiCopy.takeoverStage : null, (512 & 512) != 0 ? chatUiCopy.attachEnabled : false, (512 & 1024) != 0 ? chatUiCopy.input : null, (512 & 2048) != 0 ? chatUiCopy.attachments : null, (512 & 4096) != 0 ? chatUiCopy.importing : false, (512 & 8192) != 0 ? chatUiCopy.rejectedAttachments : null, (512 & 16384) != 0 ? chatUiCopy.overLimit : 0, (512 & 32768) != 0 ? chatUiCopy.sharedDraft : null, (512 & 65536) != 0 ? chatUiCopy.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUiCopy.quote : null);
            }
        } while (!mutableStateFlow.compareAndSet(value, chatUiCopy));
    }

    public final void attendPip() {
        collapsePip();
    }

    public final void collapsePip() {
        ChatUi value;
        ChatUi chatUi;
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        do {
            value = mutableStateFlow.getValue();
            chatUi = value;
        } while (!mutableStateFlow.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : PipUi.copy$default(chatUi.getPip(), false, null, false, false, 11, null), (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
    }

    public final void closePip() {
        ChatUi value;
        ChatUi chatUi;
        if (getLiveIndex() < 0) {
            return;
        }
        setPipClosed(true);
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        do {
            value = mutableStateFlow.getValue();
            chatUi = value;
        } while (!mutableStateFlow.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : this.session.gated(chatUi.getPip()), (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
    }

    public final void reopenPip() {
        ChatUi value;
        ChatUi chatUi;
        setPipClosed(false);
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        do {
            value = mutableStateFlow.getValue();
            chatUi = value;
        } while (!mutableStateFlow.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : this.session.gated(chatUi.getPip()), (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
    }

    public final void togglePipSound() {
        String conversationId = this._ui.getValue().getConversationId();
        if (conversationId == null) {
            return;
        }
        this.actions.togglePipSoundIn(conversationId);
    }

    public final void handOffPendingStart() {
        Job pendingStart = getPendingStart();
        if (pendingStart != null) {
            if (!pendingStart.isActive()) {
                pendingStart = null;
            }
            if (pendingStart == null) {
                return;
            }
            String conversationId = this._ui.getValue().getConversationId();
            Exchange exchange = (Exchange) CollectionsKt.getOrNull(this._ui.getValue().getExchanges(), getLiveIndex());
            setPendingStart(null);
            Job.DefaultImpls.cancel$default(pendingStart, (CancellationException) null, 1, (Object) null);
            if (conversationId == null || exchange == null) {
                return;
            }
            this.actions.start(exchange.getGoal(), conversationId);
        }
    }

    public final void resume() {
        if (!this.session.parallel()) {
            this.actions.resume();
            return;
        }
        String conversationId = this._ui.getValue().getConversationId();
        if (conversationId != null && this.activeConversations.getValue().contains(conversationId)) {
            this.actions.resumeIn(conversationId);
        }
    }

    public final void takeOver() {
        if (!this.session.parallel()) {
            this.actions.takeOver();
            return;
        }
        String conversationId = this._ui.getValue().getConversationId();
        if (conversationId != null && this.activeConversations.getValue().contains(conversationId)) {
            this.actions.takeOverIn(conversationId);
        }
    }

    public final void handBack() {
        if (!this.session.parallel()) {
            this.actions.handBack();
            return;
        }
        String conversationId = this._ui.getValue().getConversationId();
        if (conversationId != null && this.activeConversations.getValue().contains(conversationId)) {
            this.actions.handBackIn(conversationId);
        }
    }

    public final void finishedMyself() {
        if (!this.session.parallel()) {
            this.actions.finishedMyself();
            return;
        }
        String conversationId = this._ui.getValue().getConversationId();
        if (conversationId != null && this.activeConversations.getValue().contains(conversationId)) {
            this.actions.finishedMyselfIn(conversationId);
        }
    }

    public final void skip() {
        if (!this.session.parallel()) {
            this.actions.skip();
            return;
        }
        String conversationId = this._ui.getValue().getConversationId();
        if (conversationId != null && this.activeConversations.getValue().contains(conversationId)) {
            this.actions.skipIn(conversationId);
        }
    }

    public final void answer(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (!this.session.parallel()) {
            this.actions.answer(text);
            return;
        }
        String conversationId = this._ui.getValue().getConversationId();
        if (conversationId != null && this.activeConversations.getValue().contains(conversationId)) {
            this.actions.answerIn(conversationId, text);
        }
    }

    public final void approve(int key) {
        if (!this.session.parallel()) {
            this.actions.approve(key);
            return;
        }
        String conversationId = this._ui.getValue().getConversationId();
        if (conversationId != null && this.activeConversations.getValue().contains(conversationId)) {
            this.actions.approveIn(conversationId, key);
        }
    }

    public final void decline(int key) {
        if (!this.session.parallel()) {
            this.actions.decline(key);
            return;
        }
        String conversationId = this._ui.getValue().getConversationId();
        if (conversationId != null && this.activeConversations.getValue().contains(conversationId)) {
            this.actions.declineIn(conversationId, key);
        }
    }
}
