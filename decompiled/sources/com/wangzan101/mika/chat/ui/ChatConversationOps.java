package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.ConversationSummary;
import com.wangzan101.mika.chat.CurrentChat;
import com.wangzan101.mika.chat.DeleteBatch;
import com.wangzan101.mika.chat.DeleteImpact;
import com.wangzan101.mika.chat.Project;
import com.wangzan101.mika.chat.ProjectDeleteImpact;
import com.wangzan101.mika.chat.ProjectStore;
import com.wangzan101.mika.chat.SharedDraftStore;
import com.wangzan101.mika.chat.WorkspaceResolver;
import com.wangzan101.mika.takeover.Takeover;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: ChatConversationOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u001e\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010_\u001a\u00020T2\u0006\u0010`\u001a\u00020\u0018J\u000e\u0010a\u001a\u00020T2\u0006\u0010`\u001a\u00020\u0018J\u000e\u0010b\u001a\u00020T2\u0006\u0010`\u001a\u00020\u0018J\u0016\u0010c\u001a\u00020T2\u0006\u0010d\u001a\u00020\u00182\u0006\u0010e\u001a\u00020fJ\u000e\u0010g\u001a\u00020T2\u0006\u0010h\u001a\u00020\fJ\u001b\u0010i\u001a\n\u0012\u0004\u0012\u00020k\u0018\u00010j2\u0006\u0010l\u001a\u00020\u0018¢\u0006\u0002\bmJ#\u0010n\u001a\n\u0012\u0004\u0012\u00020k\u0018\u00010j2\u0006\u0010o\u001a\u00020\u00182\u0006\u0010l\u001a\u00020\u0018¢\u0006\u0002\bpJ\u000e\u0010q\u001a\u00020[2\u0006\u0010o\u001a\u00020\u0018J\u000e\u0010r\u001a\u00020T2\u0006\u0010o\u001a\u00020\u0018J\u000e\u0010s\u001a\u00020T2\u0006\u0010t\u001a\u00020\u0018J\u0012\u0010u\u001a\u00020T2\n\b\u0002\u0010o\u001a\u0004\u0018\u00010\u0018J\u0006\u0010v\u001a\u00020\u001aJ\u000e\u0010w\u001a\u00020P2\u0006\u0010d\u001a\u00020\u0018J\u000e\u0010x\u001a\u00020T2\u0006\u0010d\u001a\u00020\u0018J\u0006\u0010y\u001a\u00020TJ\u0014\u0010z\u001a\u00020T2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00180|J\u001e\u0010z\u001a\u00020T2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00180|2\u0006\u0010}\u001a\u00020\u001aH\u0002J\u0016\u0010~\u001a\u00020T2\u0006\u0010d\u001a\u00020\u00182\u0006\u0010\u007f\u001a\u00020\u0018J\u0018\u0010\u0080\u0001\u001a\u00020T2\u0006\u0010d\u001a\u00020\u00182\u0007\u0010\u0081\u0001\u001a\u00020\u001aJ\u000f\u0010\u0082\u0001\u001a\u00020\u001a2\u0006\u0010d\u001a\u00020\u0018J\u000f\u0010\u0083\u0001\u001a\u00020T2\u0006\u0010d\u001a\u00020\u0018J\u0015\u0010\u0084\u0001\u001a\u00020T2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00180|J\u0015\u0010\u0085\u0001\u001a\u00020(2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00180|J\u0011\u0010\u0086\u0001\u001a\u00020T2\u0006\u0010d\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015*\u0004\b\u0010\u0010\u0011R \u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00170\tX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 *\u0004\b\u001c\u0010\u0011R\u001a\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020#0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180%0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00180'X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010)\u001a\u00020(2\u0006\u0010\r\u001a\u00020(8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.*\u0004\b*\u0010\u0011R/\u0010/\u001a\u0004\u0018\u00010#2\b\u0010\r\u001a\u0004\u0018\u00010#8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b1\u00102\"\u0004\b3\u00104*\u0004\b0\u0010\u0011R/\u00105\u001a\u0004\u0018\u00010#2\b\u0010\r\u001a\u0004\u0018\u00010#8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b7\u00102\"\u0004\b8\u00104*\u0004\b6\u0010\u0011R+\u00109\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b;\u0010\u001e\"\u0004\b<\u0010 *\u0004\b:\u0010\u0011R+\u0010=\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b?\u0010\u001e\"\u0004\b@\u0010 *\u0004\b>\u0010\u0011R\u0016\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010B0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020DX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020FX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020HX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010I\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180K0JX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010L\u001a\b\u0012\u0004\u0012\u00020\u000e0MX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020P0OX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010Q\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020T0S\u0012\u0006\u0012\u0004\u0018\u00010\u00010RX\u0082\u0004¢\u0006\u0004\n\u0002\u0010UR\u0010\u0010V\u001a\u0004\u0018\u00010WX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010X\u001a\u0004\u0018\u00010YX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020[0OX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\\\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020T0S\u0012\u0006\u0012\u0004\u0018\u00010\u00010RX\u0082\u0004¢\u0006\u0004\n\u0002\u0010UR\u0010\u0010]\u001a\u0004\u0018\u00010^X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0087\u0001"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatConversationOps;", "", "vm", "Lcom/wangzan101/mika/chat/ui/ChatViewModel;", "session", "Lcom/wangzan101/mika/chat/ui/ChatSession;", "<init>", "(Lcom/wangzan101/mika/chat/ui/ChatViewModel;Lcom/wangzan101/mika/chat/ui/ChatSession;)V", "_ui", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/chat/ui/ChatUi;", "_jump", "Lcom/wangzan101/mika/chat/ui/ChatJump;", "<set-?>", "", "jumpSerial", "getJumpSerial$delegate", "(Lcom/wangzan101/mika/chat/ui/ChatConversationOps;)Ljava/lang/Object;", "getJumpSerial", "()J", "setJumpSerial", "(J)V", "drafts", "", "", "Lcom/wangzan101/mika/chat/ui/ComposerDraft;", "", "draftStateChanged", "getDraftStateChanged$delegate", "getDraftStateChanged", "()Z", "setDraftStateChanged", "(Z)V", "deviceImports", "", "Lkotlinx/coroutines/Job;", "_deleted", "", "deleting", "", "", "liveIndex", "getLiveIndex$delegate", "getLiveIndex", "()I", "setLiveIndex", "(I)V", "lingerJob", "getLingerJob$delegate", "getLingerJob", "()Lkotlinx/coroutines/Job;", "setLingerJob", "(Lkotlinx/coroutines/Job;)V", "pendingStart", "getPendingStart$delegate", "getPendingStart", "setPendingStart", "screenSeen", "getScreenSeen$delegate", "getScreenSeen", "setScreenSeen", "pipClosed", "getPipClosed$delegate", "getPipClosed", "setPipClosed", "_deleteBatch", "Lcom/wangzan101/mika/chat/DeleteBatch;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "actions", "Lcom/wangzan101/mika/chat/ui/TaskActions;", "store", "Lcom/wangzan101/mika/chat/ConversationStore;", "activeConversations", "Lkotlinx/coroutines/flow/StateFlow;", "", "clock", "Lkotlin/Function0;", "deletionImpact", "Lkotlin/Function1;", "Lcom/wangzan101/mika/chat/DeleteImpact;", "removeConversation", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/jvm/functions/Function2;", "sharedDrafts", "Lcom/wangzan101/mika/chat/SharedDraftStore;", "projectStore", "Lcom/wangzan101/mika/chat/ProjectStore;", "projectDeletionImpact", "Lcom/wangzan101/mika/chat/ProjectDeleteImpact;", "removeProject", "workspaceResolver", "Lcom/wangzan101/mika/chat/WorkspaceResolver;", "switchTo", TerminalActivity.EXTRA_CONVERSATION, "openWorkflowConversation", "openPersonalTask", "openConversationAt", "id", "target", "Lcom/wangzan101/mika/chat/ui/ChatTarget;", "consumeJump", "jump", "createProject", "Lkotlin/Result;", "Lcom/wangzan101/mika/chat/Project;", "name", "createProject-CmtIpJM", "renameProject", "projectId", "renameProject-YNEx5aM", "projectDeleteImpact", "deleteProject", "openConversation", "requested", "newConversation", "currentRunning", "deleteImpact", "deleteConversation", "clearDeleteBatch", "deleteConversations", "ids", "", "report", "renameConversation", TerminalActivity.EXTRA_TITLE, "setPinned", "pinned", "archiveConversation", "unarchiveConversation", "unarchiveConversations", "archiveConversations", "startOver", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatConversationOps {
    public static final int $stable = 8;
    private final MutableStateFlow<DeleteBatch> _deleteBatch;
    private final MutableStateFlow<Set<String>> _deleted;
    private final MutableStateFlow<ChatJump> _jump;
    private final MutableStateFlow<ChatUi> _ui;
    private final TaskActions actions;
    private final StateFlow<List<String>> activeConversations;
    private final Function0<Long> clock;
    private final Set<String> deleting;
    private final Function1<String, DeleteImpact> deletionImpact;
    private final Map<String, Job> deviceImports;
    private final MutableStateFlow<Map<String, ComposerDraft>> drafts;
    private final Function1<String, ProjectDeleteImpact> projectDeletionImpact;
    private final ProjectStore projectStore;
    private final Function2<String, Continuation<? super Unit>, Object> removeConversation;
    private final Function2<String, Continuation<? super Unit>, Object> removeProject;
    private final CoroutineScope scope;
    private final ChatSession session;
    private final SharedDraftStore sharedDrafts;
    private final ConversationStore store;
    private final ChatViewModel vm;
    private final WorkspaceResolver workspaceResolver;

    public ChatConversationOps(ChatViewModel vm, ChatSession session) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(session, "session");
        this.vm = vm;
        this.session = session;
        this._ui = session.get_ui();
        this._jump = session.get_jump();
        this.drafts = session.getDrafts();
        this.deviceImports = session.getDeviceImports();
        this._deleted = session.get_deleted();
        this.deleting = session.getDeleting();
        this._deleteBatch = session.get_deleteBatch();
        this.scope = vm.getScope();
        this.actions = vm.getActions();
        this.store = vm.getStore();
        this.activeConversations = vm.getActiveConversations$app_release();
        this.clock = vm.getClock$app_release();
        this.deletionImpact = vm.getDeletionImpact$app_release();
        this.removeConversation = vm.getRemoveConversation$app_release();
        this.sharedDrafts = vm.getSharedDrafts();
        this.projectStore = vm.getProjectStore();
        this.projectDeletionImpact = vm.getProjectDeletionImpact$app_release();
        this.removeProject = vm.getRemoveProject$app_release();
        this.workspaceResolver = vm.getWorkspaceResolver();
    }

    private final long getJumpSerial() {
        return this.session.getJumpSerial();
    }

    private final void setJumpSerial(long j) {
        this.session.setJumpSerial(j);
    }

    private final boolean getDraftStateChanged() {
        return this.session.getDraftStateChanged();
    }

    private final void setDraftStateChanged(boolean z) {
        this.session.setDraftStateChanged(z);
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

    public final void switchTo(String conversationId) {
        ChatUi value;
        ChatSession chatSession;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.session.refreshParallel();
        if (!this.session.parallel()) {
            openConversation(conversationId);
            return;
        }
        if (Intrinsics.areEqual(conversationId, this._ui.getValue().getConversationId())) {
            return;
        }
        this.vm.getDrafting().cancelPendingSharedDraft();
        this.session.keepDraft();
        Job lingerJob = getLingerJob();
        if (lingerJob != null) {
            Job.DefaultImpls.cancel$default(lingerJob, (CancellationException) null, 1, (Object) null);
        }
        if (!Intrinsics.areEqual(conversationId, this._ui.getValue().getConversationId())) {
            this.vm.getLive().parkLive();
        }
        List<Exchange> listSaved = this.session.saved(conversationId);
        setLiveIndex(-1);
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        do {
            value = mutableStateFlow.getValue();
            chatSession = this.session;
        } while (!mutableStateFlow.compareAndSet(value, chatSession.restoreDraft(ChatUiStateKt.rebuildForConversation(value, conversationId, (124 & 2) != 0 ? CollectionsKt.emptyList() : listSaved, (124 & 4) != 0 ? Takeover.Stage.None : null, (124 & 8) != 0 ? "" : null, (124 & 16) != 0 ? null : null, (124 & 32) != 0 ? CollectionsKt.emptyList() : null, (124 & 64) == 0 ? chatSession.projectFor(conversationId) : null))));
        this.session.markCurrent(new CurrentChat.Open(conversationId));
        if (this.activeConversations.getValue().contains(conversationId)) {
            this.vm.getLive().follow(conversationId, this.vm.getLive().unpark(conversationId));
        } else {
            this.vm.getLive().unpark(conversationId);
            this.actions.drainFollowUps(conversationId);
        }
    }

    public final void openWorkflowConversation(String conversationId) {
        ChatUi value;
        ChatSession chatSession;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (Intrinsics.areEqual(conversationId, this._ui.getValue().getConversationId())) {
            this.vm.getLive().refresh();
            return;
        }
        this.session.refreshParallel();
        this.vm.getDrafting().cancelPendingSharedDraft();
        this.session.keepDraft();
        Job lingerJob = getLingerJob();
        if (lingerJob != null) {
            Job.DefaultImpls.cancel$default(lingerJob, (CancellationException) null, 1, (Object) null);
        }
        this.vm.getLive().parkLive();
        List<Exchange> listSaved = this.session.saved(conversationId);
        setLiveIndex(-1);
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        do {
            value = mutableStateFlow.getValue();
            chatSession = this.session;
        } while (!mutableStateFlow.compareAndSet(value, chatSession.restoreDraft(ChatUiStateKt.rebuildForConversation(value, conversationId, (124 & 2) != 0 ? CollectionsKt.emptyList() : listSaved, (124 & 4) != 0 ? Takeover.Stage.None : null, (124 & 8) != 0 ? "" : null, (124 & 16) != 0 ? null : null, (124 & 32) != 0 ? CollectionsKt.emptyList() : null, (124 & 64) == 0 ? chatSession.projectFor(conversationId) : null))));
        this.session.markCurrent(new CurrentChat.Open(conversationId));
        if (this.activeConversations.getValue().contains(conversationId)) {
            this.vm.getLive().follow(conversationId, this.vm.getLive().unpark(conversationId));
        } else {
            this.vm.getLive().unpark(conversationId);
        }
    }

    public final void openPersonalTask(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        openWorkflowConversation(conversationId);
    }

    public final void openConversationAt(String id, ChatTarget target) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(target, "target");
        if (!Intrinsics.areEqual(this._ui.getValue().getConversationId(), id)) {
            openConversation(id);
        }
        if (Intrinsics.areEqual(this._ui.getValue().getConversationId(), id)) {
            MutableStateFlow<ChatJump> mutableStateFlow = this._jump;
            setJumpSerial(getJumpSerial() + 1);
            mutableStateFlow.setValue(new ChatJump(id, target, getJumpSerial()));
        }
    }

    public final void consumeJump(ChatJump jump) {
        ChatJump value;
        ChatJump chatJump;
        Intrinsics.checkNotNullParameter(jump, "jump");
        MutableStateFlow<ChatJump> mutableStateFlow = this._jump;
        do {
            value = mutableStateFlow.getValue();
            chatJump = value;
            if (Intrinsics.areEqual(chatJump, jump)) {
                chatJump = null;
            }
        } while (!mutableStateFlow.compareAndSet(value, chatJump));
    }

    /* JADX INFO: renamed from: createProject-CmtIpJM, reason: not valid java name */
    public final Result<Project> m7256createProjectCmtIpJM(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ProjectStore projectStore = this.projectStore;
        if (projectStore != null) {
            return Result.m9748boximpl(projectStore.m7207createIoAF18A(name));
        }
        return null;
    }

    /* JADX INFO: renamed from: renameProject-YNEx5aM, reason: not valid java name */
    public final Result<Project> m7257renameProjectYNEx5aM(String projectId, String name) {
        Intrinsics.checkNotNullParameter(projectId, "projectId");
        Intrinsics.checkNotNullParameter(name, "name");
        ProjectStore projectStore = this.projectStore;
        if (projectStore != null) {
            return Result.m9748boximpl(projectStore.m7208renamegIAlus(projectId, name));
        }
        return null;
    }

    public final ProjectDeleteImpact projectDeleteImpact(String projectId) {
        Intrinsics.checkNotNullParameter(projectId, "projectId");
        return this.projectDeletionImpact.invoke(projectId);
    }

    public final void deleteProject(String projectId) {
        ChatUi value;
        ChatUi chatUi;
        Map<String, ComposerDraft> value2;
        Set<String> value3;
        Intrinsics.checkNotNullParameter(projectId, "projectId");
        List<ConversationSummary> list = this.store.list(true);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((ConversationSummary) obj).getProjectId(), projectId)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((ConversationSummary) it.next()).getId());
        }
        ArrayList arrayList4 = arrayList3;
        Map<String, ComposerDraft> value4 = this.drafts.getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ComposerDraft> entry : value4.entrySet()) {
            if (Intrinsics.areEqual(entry.getValue().getProjectId(), projectId)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        String conversationId = this._ui.getValue().getConversationId();
        if (conversationId == null || (!Intrinsics.areEqual(this._ui.getValue().getProjectId(), projectId) && !Intrinsics.areEqual(this.store.projectId(conversationId), projectId))) {
            conversationId = null;
        }
        List listDistinct = CollectionsKt.distinct(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) arrayList4, (Iterable) setKeySet), (Iterable) CollectionsKt.listOfNotNull(conversationId)));
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : listDistinct) {
            if (this.deleting.add((String) obj2)) {
                arrayList5.add(obj2);
            }
        }
        ArrayList<String> arrayList6 = arrayList5;
        for (String str : arrayList6) {
            MutableStateFlow<Map<String, ComposerDraft>> mutableStateFlow = this.drafts;
            do {
                value2 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value2, MapsKt.minus(value2, str)));
            SharedDraftStore sharedDraftStore = this.sharedDrafts;
            if (sharedDraftStore != null) {
                sharedDraftStore.clear(str);
            }
            WorkspaceResolver workspaceResolver = this.workspaceResolver;
            if (workspaceResolver != null) {
                workspaceResolver.setDraftProject(str, null);
            }
            MutableStateFlow<Set<String>> mutableStateFlow2 = this._deleted;
            do {
                value3 = mutableStateFlow2.getValue();
            } while (!mutableStateFlow2.compareAndSet(value3, SetsKt.plus(value3, str)));
            if (Intrinsics.areEqual(str, this._ui.getValue().getConversationId())) {
                startOver(str);
            } else {
                this.vm.getLive().unpark(str);
            }
        }
        if (this._ui.getValue().getConversationId() == null && Intrinsics.areEqual(this._ui.getValue().getProjectId(), projectId)) {
            MutableStateFlow<ChatUi> mutableStateFlow3 = this._ui;
            do {
                value = mutableStateFlow3.getValue();
                chatUi = value;
            } while (!mutableStateFlow3.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
        }
        this.session.releaseUnusedLibraryCopies();
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass3(projectId, arrayList6, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatConversationOps$deleteProject$3, reason: invalid class name */
    /* JADX INFO: compiled from: ChatConversationOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatConversationOps$deleteProject$3", f = "ChatConversationOps.kt", i = {}, l = {WebSocketProtocol.PAYLOAD_SHORT}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $projectId;
        final /* synthetic */ List<String> $targets;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(String str, List<String> list, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$projectId = str;
            this.$targets = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatConversationOps.this.new AnonymousClass3(this.$projectId, this.$targets, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function2 function2 = ChatConversationOps.this.removeProject;
                        String str = this.$projectId;
                        this.label = 1;
                        if (function2.invoke(str, this) == coroutine_suspended) {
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
                    MutableStateFlow mutableStateFlow = ChatConversationOps.this._deleted;
                    List<String> list = this.$targets;
                    do {
                        value = mutableStateFlow.getValue();
                    } while (!mutableStateFlow.compareAndSet(value, SetsKt.minus((Set) value, (Iterable) CollectionsKt.toSet(list))));
                }
                ChatConversationOps.this.deleting.removeAll(CollectionsKt.toSet(this.$targets));
                return Unit.INSTANCE;
            } catch (Throwable th) {
                ChatConversationOps.this.deleting.removeAll(CollectionsKt.toSet(this.$targets));
                throw th;
            }
        }
    }

    public final void openConversation(String requested) {
        ChatUi value;
        ChatUi chatUi;
        Intrinsics.checkNotNullParameter(requested, "requested");
        String strDeskParent = this.store.deskParent(requested);
        if (strDeskParent != null) {
            requested = strDeskParent;
        }
        if (Intrinsics.areEqual(this._ui.getValue().getConversationId(), requested)) {
            return;
        }
        this.session.refreshParallel();
        if (this.session.parallel()) {
            switchTo(requested);
            return;
        }
        if (this.session.busy()) {
            return;
        }
        this.vm.getDrafting().cancelPendingSharedDraft();
        this.session.keepDraft();
        List<Exchange> listSaved = this.session.saved(requested);
        setLiveIndex(-1);
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        do {
            value = mutableStateFlow.getValue();
            chatUi = value;
        } while (!mutableStateFlow.compareAndSet(value, this.session.restoreDraft(ChatUiStateKt.rebuildForConversation(chatUi, requested, (124 & 2) != 0 ? CollectionsKt.emptyList() : listSaved, (124 & 4) != 0 ? Takeover.Stage.None : chatUi.getTakeoverStage(), (124 & 8) != 0 ? "" : null, (124 & 16) != 0 ? null : null, (124 & 32) != 0 ? CollectionsKt.emptyList() : null, (124 & 64) == 0 ? this.session.projectFor(requested) : null))));
        this.session.markCurrent(new CurrentChat.Open(requested));
        if (this.activeConversations.getValue().contains(requested)) {
            ChatLiveFollow.follow$default(this.vm.getLive(), requested, null, 2, null);
        } else {
            this.vm.getLive().unpark(requested);
            this.actions.drainFollowUps(requested);
        }
    }

    public static /* synthetic */ void newConversation$default(ChatConversationOps chatConversationOps, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        chatConversationOps.newConversation(str);
    }

    public final void newConversation(String projectId) {
        ChatUi value;
        ChatUi chatUi;
        ChatUi value2;
        ProjectStore projectStore;
        if (projectId == null || ((projectStore = this.projectStore) != null && projectStore.get(projectId) == null)) {
            projectId = null;
        }
        this.session.refreshParallel();
        if (this.session.parallel()) {
            this.vm.getDrafting().cancelPendingSharedDraft();
            this.session.keepDraft();
            Job lingerJob = getLingerJob();
            if (lingerJob != null) {
                Job.DefaultImpls.cancel$default(lingerJob, (CancellationException) null, 1, (Object) null);
            }
            this.vm.getLive().parkLive();
            setLiveIndex(-1);
            String strNewConversation = this.store.newConversation();
            WorkspaceResolver workspaceResolver = this.workspaceResolver;
            if (workspaceResolver != null) {
                workspaceResolver.setDraftProject(strNewConversation, projectId);
            }
            MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
            do {
                value2 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value2, ChatUiStateKt.rebuildForConversation(value2, strNewConversation, (124 & 2) != 0 ? CollectionsKt.emptyList() : null, (124 & 4) != 0 ? Takeover.Stage.None : null, (124 & 8) != 0 ? "" : null, (124 & 16) != 0 ? null : null, (124 & 32) != 0 ? CollectionsKt.emptyList() : null, (124 & 64) == 0 ? projectId : null)));
            this.session.markCurrent(CurrentChat.Fresh.INSTANCE);
            return;
        }
        if (this.session.busy()) {
            return;
        }
        this.vm.getDrafting().cancelPendingSharedDraft();
        this.session.keepDraft();
        setLiveIndex(-1);
        MutableStateFlow<ChatUi> mutableStateFlow2 = this._ui;
        do {
            value = mutableStateFlow2.getValue();
            chatUi = value;
        } while (!mutableStateFlow2.compareAndSet(value, ChatUiStateKt.rebuildForConversation(chatUi, null, (124 & 2) != 0 ? CollectionsKt.emptyList() : null, (124 & 4) != 0 ? Takeover.Stage.None : chatUi.getTakeoverStage(), (124 & 8) != 0 ? "" : null, (124 & 16) != 0 ? null : null, (124 & 32) != 0 ? CollectionsKt.emptyList() : null, (124 & 64) == 0 ? projectId : null)));
        this.session.markCurrent(CurrentChat.Fresh.INSTANCE);
    }

    public final boolean currentRunning() {
        String conversationId = this._ui.getValue().getConversationId();
        return conversationId != null && this.activeConversations.getValue().contains(conversationId);
    }

    public final DeleteImpact deleteImpact(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.deletionImpact.invoke(id);
    }

    public final void deleteConversation(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        deleteConversations(CollectionsKt.listOf(id), false);
    }

    public final void clearDeleteBatch() {
        this._deleteBatch.setValue(null);
    }

    public final void deleteConversations(Collection<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        deleteConversations(ids, true);
    }

    private final void deleteConversations(Collection<String> ids, boolean report) {
        Map<String, ComposerDraft> value;
        Set<String> value2;
        ArrayList arrayList = new ArrayList();
        for (Object obj : ids) {
            if (this.deleting.add((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList<String> arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return;
        }
        for (String str : arrayList2) {
            MutableStateFlow<Map<String, ComposerDraft>> mutableStateFlow = this.drafts;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, MapsKt.minus(value, str)));
            SharedDraftStore sharedDraftStore = this.sharedDrafts;
            if (sharedDraftStore != null) {
                sharedDraftStore.clear(str);
            }
            MutableStateFlow<Set<String>> mutableStateFlow2 = this._deleted;
            do {
                value2 = mutableStateFlow2.getValue();
            } while (!mutableStateFlow2.compareAndSet(value2, SetsKt.plus(value2, str)));
            if (Intrinsics.areEqual(str, this._ui.getValue().getConversationId())) {
                startOver(str);
            } else {
                this.vm.getLive().unpark(str);
            }
        }
        this.session.releaseUnusedLibraryCopies();
        if (report) {
            this._deleteBatch.setValue(new DeleteBatch(arrayList2.size(), 0, 0));
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass2(arrayList2, this, report, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatConversationOps$deleteConversations$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChatConversationOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatConversationOps$deleteConversations$2", f = "ChatConversationOps.kt", i = {0, 0, 0, 1, 1, 1}, l = {228, 229}, m = "invokeSuspend", n = {"done", "failed", "id", "done", "failed", "id"}, s = {"L$0", "L$1", "L$5", "L$0", "L$1", "L$5"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $report;
        final /* synthetic */ List<String> $targets;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        final /* synthetic */ ChatConversationOps this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<String> list, ChatConversationOps chatConversationOps, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$targets = list;
            this.this$0 = chatConversationOps;
            this.$report = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$targets, this.this$0, this.$report, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0080  */
        /* JADX WARN: Code duplicated, block: B:23:0x0093 A[Catch: Exception -> 0x0053, CancellationException -> 0x0058, TryCatch #2 {CancellationException -> 0x0058, Exception -> 0x0053, blocks: (B:7:0x0028, B:21:0x0087, B:23:0x0093, B:26:0x00aa, B:12:0x004f), top: B:43:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:25:0x00a9 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:28:0x00c4 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:35:0x00f3  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r1v17 */
        /* JADX WARN: Type inference failed for: r1v18 */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r1v20 */
        /* JADX WARN: Type inference failed for: r1v6, types: [boolean] */
        /* JADX WARN: Type inference failed for: r1v7, types: [boolean] */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00c2 -> B:33:0x00e3). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00df -> B:33:0x00e3). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 318
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.chat.ui.ChatConversationOps.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void renameConversation(String id, String title) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        if (this._deleted.getValue().contains(id)) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ChatConversationOps chatConversationOps = this;
            Result.m9749constructorimpl(Boolean.valueOf(this.store.rename(id, title)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void setPinned(String id, boolean pinned) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (this._deleted.getValue().contains(id)) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ChatConversationOps chatConversationOps = this;
            Result.m9749constructorimpl(Boolean.valueOf(this.store.setPinned(id, pinned, this.clock.invoke().longValue())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final boolean archiveConversation(String id) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(id, "id");
        if (this._deleted.getValue().contains(id) || this.deleting.contains(id) || this.activeConversations.getValue().contains(id)) {
            return false;
        }
        boolean zAreEqual = Intrinsics.areEqual(this._ui.getValue().getConversationId(), id);
        if (zAreEqual) {
            this.session.refreshParallel();
            if (this.session.busy()) {
                return false;
            }
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ChatConversationOps chatConversationOps = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(this.store.setArchived(id, true, this.clock.invoke().longValue())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        boolean zBooleanValue = ((Boolean) objM9749constructorimpl).booleanValue();
        if (zBooleanValue && zAreEqual) {
            newConversation$default(this, null, 1, null);
        }
        return zBooleanValue;
    }

    public final void unarchiveConversation(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (this._deleted.getValue().contains(id)) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ChatConversationOps chatConversationOps = this;
            Result.m9749constructorimpl(Boolean.valueOf(ConversationStore.setArchived$default(this.store, id, false, 0L, 4, null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void unarchiveConversations(Collection<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : ids) {
            if (!this._deleted.getValue().contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        for (String str : arrayList) {
            try {
                Result.Companion companion = Result.INSTANCE;
                ChatConversationOps chatConversationOps = this;
                Result.m9749constructorimpl(Boolean.valueOf(ConversationStore.setArchived$default(this.store, str, false, 0L, 4, null)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final int archiveConversations(Collection<String> ids) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(ids, "ids");
        String conversationId = this._ui.getValue().getConversationId();
        List<ConversationSummary> list = this.store.list(true);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((ConversationSummary) it.next()).getId());
        }
        LinkedHashSet linkedHashSet2 = linkedHashSet;
        Collection<String> collection = ids;
        if (collection.isEmpty()) {
            return 0;
        }
        int i = 0;
        for (String str : collection) {
            if (linkedHashSet2.contains(str) && !Intrinsics.areEqual(str, conversationId) && !this._deleted.getValue().contains(str) && !this.deleting.contains(str) && !this.activeConversations.getValue().contains(str)) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    ChatConversationOps chatConversationOps = this;
                    objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(this.store.setArchived(str, true, this.clock.invoke().longValue())));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = false;
                }
                if (((Boolean) objM9749constructorimpl).booleanValue() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    private final void startOver(String id) {
        ChatUi value;
        setDraftStateChanged(true);
        this.vm.getDrafting().cancelPendingSharedDraft();
        ChatDraftOps.discardSharedDraft$default(this.vm.getDrafting(), null, 1, null);
        Job lingerJob = getLingerJob();
        if (lingerJob != null) {
            Job.DefaultImpls.cancel$default(lingerJob, (CancellationException) null, 1, (Object) null);
        }
        Job pendingStart = getPendingStart();
        if (pendingStart != null) {
            Job.DefaultImpls.cancel$default(pendingStart, (CancellationException) null, 1, (Object) null);
        }
        setPendingStart(null);
        this.vm.getLive().unpark(id);
        setLiveIndex(-1);
        setScreenSeen(false);
        setPipClosed(false);
        String strNewConversation = this.session.parallel() ? this.store.newConversation() : null;
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, ChatUiStateKt.rebuildForConversation(value, strNewConversation, (124 & 2) != 0 ? CollectionsKt.emptyList() : null, (124 & 4) != 0 ? Takeover.Stage.None : null, (124 & 8) != 0 ? "" : null, (124 & 16) != 0 ? null : null, (124 & 32) != 0 ? CollectionsKt.emptyList() : null, (124 & 64) == 0 ? null : null)));
        this.session.markCurrent(CurrentChat.Fresh.INSTANCE);
    }
}
