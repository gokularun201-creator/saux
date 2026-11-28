package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.cap.sandbox.AttachmentFailure;
import com.wangzan101.mika.chat.BranchCopyResult;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.CurrentChat;
import com.wangzan101.mika.chat.DeleteBatch;
import com.wangzan101.mika.chat.ProjectStore;
import com.wangzan101.mika.chat.SharedDraft;
import com.wangzan101.mika.chat.SharedDraftAttachment;
import com.wangzan101.mika.chat.SharedDraftStore;
import com.wangzan101.mika.chat.WorkspaceResolver;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.files.ui.LibraryFileHandle;
import com.wangzan101.mika.memory.RunNotes;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: ChatSession.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010I\u001a\u00020=J\u0006\u0010X\u001a\u00020\u000eJ\u0006\u0010Y\u001a\u00020=J\u000e\u0010Z\u001a\u00020'2\u0006\u0010[\u001a\u00020'J\"\u0010\\\u001a\u00020=2\u0006\u0010]\u001a\u00020\u000e2\u0012\u0010^\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u0002040\u001aJ\u0006\u0010p\u001a\u00020\nJ\u0006\u0010q\u001a\u00020=J\u0012\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u000e2\u0007\u0010\u0084\u0001\u001a\u00020\u001bJ\u0018\u0010\u0085\u0001\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010\u00112\b\u0010\u0087\u0001\u001a\u00030\u0088\u0001J#\u0010\u0089\u0001\u001a\u00030\u008a\u00012\b\u0010\u008b\u0001\u001a\u00030\u008a\u00012\u000f\b\u0002\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016J\u0007\u0010\u008d\u0001\u001a\u00020\nJ'\u0010\u008e\u0001\u001a\u00030\u008a\u00012\b\u0010\u008b\u0001\u001a\u00030\u008a\u00012\u0013\u0010\u008f\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00140\u0013J\u000f\u0010\u0090\u0001\u001a\u00020\n2\u0006\u0010[\u001a\u00020'J\u0012\u0010\u0091\u0001\u001a\u00030\u0092\u00012\b\u0010\u0093\u0001\u001a\u00030\u0092\u0001J\u0017\u0010\u0094\u0001\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010\u00112\u0007\u0010\u0095\u0001\u001a\u00020\u000eJ\u0014\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u000e2\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u000eJ\u0011\u0010\u0097\u0001\u001a\u00020=2\b\u0010\u0098\u0001\u001a\u00030\u0099\u0001J\u0007\u0010\u009d\u0001\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u000b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00110\fX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00140\u00130\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00160\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000e0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010 \u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0019\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0&¢\u0006\b\n\u0000\u001a\u0004\b,\u0010)R\u001a\u0010-\u001a\u00020.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R#\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u0002040\u00130&¢\u0006\b\n\u0000\u001a\u0004\b5\u0010)R\u001a\u00106\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R#\u0010;\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0\t0<¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u001d\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020A0<¢\u0006\b\n\u0000\u001a\u0004\bB\u0010?R\u001d\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020D0<¢\u0006\b\n\u0000\u001a\u0004\bE\u0010?R\u001d\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020G0<¢\u0006\b\n\u0000\u001a\u0004\bH\u0010?R\u001a\u0010J\u001a\u00020.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u00100\"\u0004\bL\u00102R \u0010M\u001a\b\u0012\u0004\u0012\u00020N0\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u001a\u0010S\u001a\u00020DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u001d\u0010_\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00160&¢\u0006\b\n\u0000\u001a\u0004\b`\u0010)R\u0017\u0010a\u001a\b\u0012\u0004\u0012\u00020\u000e0b¢\u0006\b\n\u0000\u001a\u0004\bc\u0010dR\u0019\u0010e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010f0&¢\u0006\b\n\u0000\u001a\u0004\bg\u0010)R\u001d\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020i0<¢\u0006\b\n\u0000\u001a\u0004\bj\u0010?R\u001d\u0010k\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020G0<¢\u0006\b\n\u0000\u001a\u0004\bl\u0010?R\u001a\u0010m\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u00108\"\u0004\bo\u0010:R\u001a\u0010r\u001a\u00020DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bs\u0010U\"\u0004\bt\u0010WR\u001c\u0010u\u001a\u0004\u0018\u00010GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR\u001c\u0010z\u001a\u0004\u0018\u00010GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010w\"\u0004\b|\u0010yR\u001a\u0010}\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u00108\"\u0004\b\u007f\u0010:R\u001d\u0010\u0080\u0001\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0081\u0001\u00108\"\u0005\b\u0082\u0001\u0010:R\u001c\u0010\u009a\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u009b\u00010&¢\u0006\t\n\u0000\u001a\u0005\b\u009c\u0001\u0010)¨\u0006\u009e\u0001"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatSession;", "", "vm", "Lcom/wangzan101/mika/chat/ui/ChatViewModel;", "<init>", "(Lcom/wangzan101/mika/chat/ui/ChatViewModel;)V", "store", "Lcom/wangzan101/mika/chat/ConversationStore;", "parallelFlag", "Lkotlin/Function0;", "", "shownTask", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlin/Pair;", "", "Lcom/wangzan101/mika/core/agent/TaskState;", "activeConversations", "", "runNotes", "", "Lcom/wangzan101/mika/memory/RunNotes;", "summarizing", "", "sharedDrafts", "Lcom/wangzan101/mika/chat/SharedDraftStore;", "sharedDraftUri", "Lkotlin/Function1;", "Lcom/wangzan101/mika/chat/SharedDraftAttachment;", "projectStore", "Lcom/wangzan101/mika/chat/ProjectStore;", "workspaceResolver", "Lcom/wangzan101/mika/chat/WorkspaceResolver;", "autoReadKey", "getAutoReadKey", "()Ljava/lang/String;", "setAutoReadKey", "(Ljava/lang/String;)V", "_ui", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/chat/ui/ChatUi;", "get_ui", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "_jump", "Lcom/wangzan101/mika/chat/ui/ChatJump;", "get_jump", "jumpSerial", "", "getJumpSerial", "()J", "setJumpSerial", "(J)V", "drafts", "Lcom/wangzan101/mika/chat/ui/ComposerDraft;", "getDrafts", "draftStateChanged", "getDraftStateChanged", "()Z", "setDraftStateChanged", "(Z)V", "libraryCopies", "", "", "getLibraryCopies", "()Ljava/util/Map;", "librarySources", "Lcom/wangzan101/mika/files/ui/LibraryFileHandle;", "getLibrarySources", "libraryImports", "", "getLibraryImports", "deviceImports", "Lkotlinx/coroutines/Job;", "getDeviceImports", "releaseUnusedLibraryCopies", "sharedDraftSerial", "getSharedDraftSerial", "setSharedDraftSerial", "pendingSharedFailures", "Lcom/wangzan101/mika/cap/sandbox/AttachmentFailure;", "getPendingSharedFailures", "()Ljava/util/List;", "setPendingSharedFailures", "(Ljava/util/List;)V", "pendingSharedOverLimit", "getPendingSharedOverLimit", "()I", "setPendingSharedOverLimit", "(I)V", "draftConversation", "keepDraft", "restoreDraft", "ui", "updateDraft", "id", "change", "_deleted", "get_deleted", "deleting", "", "getDeleting", "()Ljava/util/Set;", "_branchCopy", "Lcom/wangzan101/mika/chat/BranchCopyResult;", "get_branchCopy", "parked", "Lcom/wangzan101/mika/chat/ui/Parked;", "getParked", "parkedJobs", "getParkedJobs", "parallelOn", "getParallelOn", "setParallelOn", "parallel", "refreshParallel", "liveIndex", "getLiveIndex", "setLiveIndex", "lingerJob", "getLingerJob", "()Lkotlinx/coroutines/Job;", "setLingerJob", "(Lkotlinx/coroutines/Job;)V", "pendingStart", "getPendingStart", "setPendingStart", "screenSeen", "getScreenSeen", "setScreenSeen", "pipClosed", "getPipClosed", "setPipClosed", "attachmentUri", "attachment", "sharedAttachments", "Lcom/wangzan101/mika/chat/ui/PendingAttachment;", "draft", "Lcom/wangzan101/mika/chat/SharedDraft;", "withSummarizing", "Lcom/wangzan101/mika/chat/ui/Exchange;", "ex", "set", "ownTask", "withNotes", "notes", "canAttach", "gated", "Lcom/wangzan101/mika/chat/ui/PipUi;", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "saved", TerminalActivity.EXTRA_CONVERSATION, "projectFor", "markCurrent", "current", "Lcom/wangzan101/mika/chat/CurrentChat;", "_deleteBatch", "Lcom/wangzan101/mika/chat/DeleteBatch;", "get_deleteBatch", "busy", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatSession {
    public static final int $stable = 8;
    private final MutableStateFlow<BranchCopyResult> _branchCopy;
    private final MutableStateFlow<DeleteBatch> _deleteBatch;
    private final MutableStateFlow<Set<String>> _deleted;
    private final MutableStateFlow<ChatJump> _jump;
    private final MutableStateFlow<ChatUi> _ui;
    private final StateFlow<List<String>> activeConversations;
    private String autoReadKey;
    private final Set<String> deleting;
    private final Map<String, Job> deviceImports;
    private boolean draftStateChanged;
    private final MutableStateFlow<Map<String, ComposerDraft>> drafts;
    private long jumpSerial;
    private final Map<String, Function0<Unit>> libraryCopies;
    private final Map<String, Integer> libraryImports;
    private final Map<String, LibraryFileHandle> librarySources;
    private Job lingerJob;
    private int liveIndex;
    private final Function0<Boolean> parallelFlag;
    private boolean parallelOn;
    private final Map<String, Parked> parked;
    private final Map<String, Job> parkedJobs;
    private List<AttachmentFailure> pendingSharedFailures;
    private int pendingSharedOverLimit;
    private Job pendingStart;
    private boolean pipClosed;
    private final ProjectStore projectStore;
    private final StateFlow<Map<String, RunNotes>> runNotes;
    private boolean screenSeen;
    private long sharedDraftSerial;
    private final Function1<SharedDraftAttachment, String> sharedDraftUri;
    private final SharedDraftStore sharedDrafts;
    private final StateFlow<Pair<String, TaskState>> shownTask;
    private final ConversationStore store;
    private final StateFlow<Set<String>> summarizing;
    private final ChatViewModel vm;
    private final WorkspaceResolver workspaceResolver;

    public ChatSession(ChatViewModel vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.vm = vm;
        this.store = vm.getStore();
        Function0<Boolean> parallelFlag$app_release = vm.getParallelFlag$app_release();
        this.parallelFlag = parallelFlag$app_release;
        this.shownTask = vm.getShownTask$app_release();
        this.activeConversations = vm.getActiveConversations$app_release();
        this.runNotes = vm.getRunNotes$app_release();
        this.summarizing = vm.getSummarizing$app_release();
        this.sharedDrafts = vm.getSharedDrafts();
        this.sharedDraftUri = vm.getSharedDraftUri$app_release();
        this.projectStore = vm.getProjectStore();
        this.workspaceResolver = vm.getWorkspaceResolver();
        this._ui = StateFlowKt.MutableStateFlow(new ChatUi(null, null, null, null, null, null, null, null, null, false, null, null, false, null, 0, null, null, null, 262143, null));
        this._jump = StateFlowKt.MutableStateFlow(null);
        this.drafts = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
        this.libraryCopies = new LinkedHashMap();
        this.librarySources = new LinkedHashMap();
        this.libraryImports = new LinkedHashMap();
        this.deviceImports = new LinkedHashMap();
        this.pendingSharedFailures = CollectionsKt.emptyList();
        this._deleted = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
        this.deleting = new LinkedHashSet();
        this._branchCopy = StateFlowKt.MutableStateFlow(null);
        this.parked = new LinkedHashMap();
        this.parkedJobs = new LinkedHashMap();
        this.parallelOn = parallelFlag$app_release.invoke().booleanValue();
        this.liveIndex = -1;
        this._deleteBatch = StateFlowKt.MutableStateFlow(null);
    }

    public final String getAutoReadKey() {
        return this.autoReadKey;
    }

    public final void setAutoReadKey(String str) {
        this.autoReadKey = str;
    }

    public final MutableStateFlow<ChatUi> get_ui() {
        return this._ui;
    }

    public final MutableStateFlow<ChatJump> get_jump() {
        return this._jump;
    }

    public final long getJumpSerial() {
        return this.jumpSerial;
    }

    public final void setJumpSerial(long j) {
        this.jumpSerial = j;
    }

    public final MutableStateFlow<Map<String, ComposerDraft>> getDrafts() {
        return this.drafts;
    }

    public final boolean getDraftStateChanged() {
        return this.draftStateChanged;
    }

    public final void setDraftStateChanged(boolean z) {
        this.draftStateChanged = z;
    }

    public final Map<String, Function0<Unit>> getLibraryCopies() {
        return this.libraryCopies;
    }

    public final Map<String, LibraryFileHandle> getLibrarySources() {
        return this.librarySources;
    }

    public final Map<String, Integer> getLibraryImports() {
        return this.libraryImports;
    }

    public final Map<String, Job> getDeviceImports() {
        return this.deviceImports;
    }

    public final void releaseUnusedLibraryCopies() {
        List<PendingAttachment> attachments = this._ui.getValue().getAttachments();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(attachments, 10));
        Iterator<T> it = attachments.iterator();
        while (it.hasNext()) {
            arrayList.add(((PendingAttachment) it.next()).getUri());
        }
        Set set = CollectionsKt.toSet(arrayList);
        Collection<ComposerDraft> collectionValues = this.drafts.getValue().values();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = collectionValues.iterator();
        while (it2.hasNext()) {
            List<PendingAttachment> attachments2 = ((ComposerDraft) it2.next()).getAttachments();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(attachments2, 10));
            Iterator<T> it3 = attachments2.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((PendingAttachment) it3.next()).getUri());
            }
            CollectionsKt.addAll(arrayList2, arrayList3);
        }
        Set setPlus = SetsKt.plus(SetsKt.plus(set, (Iterable) arrayList2), (Iterable) this.libraryImports.keySet());
        Set<String> setKeySet = this.libraryCopies.keySet();
        ArrayList<String> arrayList4 = new ArrayList();
        for (Object obj : setKeySet) {
            if (!setPlus.contains((String) obj)) {
                arrayList4.add(obj);
            }
        }
        for (String str : arrayList4) {
            this.librarySources.remove(str);
            Function0<Unit> function0Remove = this.libraryCopies.remove(str);
            if (function0Remove != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    ChatSession chatSession = this;
                    function0Remove.invoke();
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }

    public final long getSharedDraftSerial() {
        return this.sharedDraftSerial;
    }

    public final void setSharedDraftSerial(long j) {
        this.sharedDraftSerial = j;
    }

    public final List<AttachmentFailure> getPendingSharedFailures() {
        return this.pendingSharedFailures;
    }

    public final void setPendingSharedFailures(List<AttachmentFailure> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.pendingSharedFailures = list;
    }

    public final int getPendingSharedOverLimit() {
        return this.pendingSharedOverLimit;
    }

    public final void setPendingSharedOverLimit(int i) {
        this.pendingSharedOverLimit = i;
    }

    public final String draftConversation() {
        this.draftStateChanged = true;
        String conversationId = this._ui.getValue().getConversationId();
        if (conversationId == null) {
            conversationId = this.store.newConversation();
            WorkspaceResolver workspaceResolver = this.workspaceResolver;
            if (workspaceResolver != null) {
                workspaceResolver.setDraftProject(conversationId, this._ui.getValue().getProjectId());
            }
            MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
            while (true) {
                ChatUi value = mutableStateFlow.getValue();
                ChatUi chatUi = value;
                MutableStateFlow<ChatUi> mutableStateFlow2 = mutableStateFlow;
                if (mutableStateFlow2.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : conversationId, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null))) {
                    break;
                }
                mutableStateFlow = mutableStateFlow2;
            }
            markCurrent(new CurrentChat.Open(conversationId));
        }
        return conversationId;
    }

    public final void keepDraft() {
        Map<String, ComposerDraft> value;
        Map<String, ComposerDraft> map;
        SharedDraft sharedDraftCopy$default;
        this.draftStateChanged = true;
        ChatUi value2 = this._ui.getValue();
        String conversationId = value2.getConversationId();
        if (conversationId == null) {
            return;
        }
        SharedDraft sharedDraft = value2.getSharedDraft();
        SharedDraft sharedDraft2 = (sharedDraft == null || (sharedDraftCopy$default = SharedDraft.copy$default(sharedDraft, null, value2.getInput(), null, 5, null)) == null || (StringsKt.isBlank(sharedDraftCopy$default.getText()) && sharedDraftCopy$default.getAttachments().isEmpty())) ? null : sharedDraftCopy$default;
        if (value2.getSharedDraft() != null) {
            if (sharedDraft2 == null) {
                SharedDraftStore sharedDraftStore = this.sharedDrafts;
                if (sharedDraftStore != null) {
                    sharedDraftStore.clear(conversationId);
                }
            } else {
                SharedDraftStore sharedDraftStore2 = this.sharedDrafts;
                if (sharedDraftStore2 != null) {
                    sharedDraftStore2.save(sharedDraft2);
                }
            }
        }
        ComposerDraft composerDraftDraft = ChatUiStateKt.draft(value2);
        ComposerDraft composerDraftCopy = composerDraftDraft.copy((247 & 1) != 0 ? composerDraftDraft.input : null, (247 & 2) != 0 ? composerDraftDraft.attachments : null, (247 & 4) != 0 ? composerDraftDraft.quote : null, (247 & 8) != 0 ? composerDraftDraft.sharedDraft : sharedDraft2, (247 & 16) != 0 ? composerDraftDraft.importing : false, (247 & 32) != 0 ? composerDraftDraft.rejected : null, (247 & 64) != 0 ? composerDraftDraft.overLimit : 0, (247 & 128) != 0 ? composerDraftDraft.projectId : null);
        MutableStateFlow<Map<String, ComposerDraft>> mutableStateFlow = this.drafts;
        do {
            value = mutableStateFlow.getValue();
            map = value;
        } while (!mutableStateFlow.compareAndSet(value, composerDraftCopy.getHasContent() ? MapsKt.plus(map, TuplesKt.to(conversationId, composerDraftCopy)) : MapsKt.minus(map, conversationId)));
    }

    public final ChatUi restoreDraft(ChatUi ui) {
        ComposerDraft composerDraft;
        Map<String, ComposerDraft> value;
        Intrinsics.checkNotNullParameter(ui, "ui");
        String conversationId = ui.getConversationId();
        if (conversationId == null || (composerDraft = this.drafts.getValue().get(conversationId)) == null) {
            return ui;
        }
        MutableStateFlow<Map<String, ComposerDraft>> mutableStateFlow = this.drafts;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, MapsKt.minus(value, conversationId)));
        return composerDraft.applyTo(ui);
    }

    public final void updateDraft(String id, Function1<? super ComposerDraft, ComposerDraft> change) {
        Map<String, ComposerDraft> value;
        Map<String, ComposerDraft> map;
        ComposerDraft composerDraftInvoke;
        ChatUi value2;
        ChatUi chatUi;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(change, "change");
        if (this._deleted.getValue().contains(id)) {
            return;
        }
        if (!Intrinsics.areEqual(this._ui.getValue().getConversationId(), id)) {
            MutableStateFlow<Map<String, ComposerDraft>> mutableStateFlow = this.drafts;
            do {
                value = mutableStateFlow.getValue();
                map = value;
                ComposerDraft composerDraft = map.get(id);
                if (composerDraft == null) {
                    composerDraft = new ComposerDraft(null, null, null, null, false, null, 0, null, 255, null);
                }
                composerDraftInvoke = change.invoke(composerDraft);
            } while (!mutableStateFlow.compareAndSet(value, composerDraftInvoke.getHasContent() ? MapsKt.plus(map, TuplesKt.to(id, composerDraftInvoke)) : MapsKt.minus(map, id)));
            return;
        }
        MutableStateFlow<ChatUi> mutableStateFlow2 = this._ui;
        do {
            value2 = mutableStateFlow2.getValue();
            chatUi = value2;
        } while (!mutableStateFlow2.compareAndSet(value2, change.invoke(ChatUiStateKt.draft(chatUi)).applyTo(chatUi)));
    }

    public final MutableStateFlow<Set<String>> get_deleted() {
        return this._deleted;
    }

    public final Set<String> getDeleting() {
        return this.deleting;
    }

    public final MutableStateFlow<BranchCopyResult> get_branchCopy() {
        return this._branchCopy;
    }

    public final Map<String, Parked> getParked() {
        return this.parked;
    }

    public final Map<String, Job> getParkedJobs() {
        return this.parkedJobs;
    }

    public final boolean getParallelOn() {
        return this.parallelOn;
    }

    public final void setParallelOn(boolean z) {
        this.parallelOn = z;
    }

    public final boolean parallel() {
        if (this.liveIndex < 0 && this.activeConversations.getValue().isEmpty()) {
            this.parallelOn = this.parallelFlag.invoke().booleanValue();
        }
        return this.parallelOn;
    }

    public final void refreshParallel() {
        if (this.liveIndex < 0) {
            this.parallelOn = this.parallelFlag.invoke().booleanValue();
        }
    }

    public final int getLiveIndex() {
        return this.liveIndex;
    }

    public final void setLiveIndex(int i) {
        this.liveIndex = i;
    }

    public final Job getLingerJob() {
        return this.lingerJob;
    }

    public final void setLingerJob(Job job) {
        this.lingerJob = job;
    }

    public final Job getPendingStart() {
        return this.pendingStart;
    }

    public final void setPendingStart(Job job) {
        this.pendingStart = job;
    }

    public final boolean getScreenSeen() {
        return this.screenSeen;
    }

    public final void setScreenSeen(boolean z) {
        this.screenSeen = z;
    }

    public final boolean getPipClosed() {
        return this.pipClosed;
    }

    public final void setPipClosed(boolean z) {
        this.pipClosed = z;
    }

    public final String attachmentUri(SharedDraftAttachment attachment) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        try {
            Result.Companion companion = Result.INSTANCE;
            ChatSession chatSession = this;
            objM9749constructorimpl = Result.m9749constructorimpl(this.sharedDraftUri.invoke(attachment));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        String str = (String) objM9749constructorimpl;
        if (str == null || str.length() <= 0) {
            return null;
        }
        return str;
    }

    public final List<PendingAttachment> sharedAttachments(SharedDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        List<SharedDraftAttachment> attachments = draft.getAttachments();
        ArrayList arrayList = new ArrayList();
        for (SharedDraftAttachment sharedDraftAttachment : attachments) {
            String strAttachmentUri = attachmentUri(sharedDraftAttachment);
            PendingAttachment pendingAttachment = strAttachmentUri != null ? new PendingAttachment(strAttachmentUri, sharedDraftAttachment.getName(), sharedDraftAttachment.getSize(), sharedDraftAttachment.getPhoto(), null, null, 48, null) : null;
            if (pendingAttachment != null) {
                arrayList.add(pendingAttachment);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Exchange withSummarizing$default(ChatSession chatSession, Exchange exchange, Set set, int i, Object obj) {
        if ((i & 2) != 0) {
            set = (Set) chatSession.summarizing.getValue();
        }
        return chatSession.withSummarizing(exchange, set);
    }

    public final Exchange withSummarizing(Exchange ex, Set<String> set) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        Intrinsics.checkNotNullParameter(set, "set");
        ExchangeStatus status = ex.getStatus();
        ExchangeStatus.Cancelled cancelled = status instanceof ExchangeStatus.Cancelled ? (ExchangeStatus.Cancelled) status : null;
        if (cancelled == null) {
            return ex;
        }
        boolean z = cancelled.getSummary() == null && ex.getRunId() != null && set.contains(ex.getRunId());
        return cancelled.getSummarizing() == z ? ex : ex.copy((268402687 & 1) != 0 ? ex.goal : null, (268402687 & 2) != 0 ? ex.steps : null, (268402687 & 4) != 0 ? ex.status : ExchangeStatus.Cancelled.copy$default(cancelled, null, z, 1, null), (268402687 & 8) != 0 ? ex.live : false, (268402687 & 16) != 0 ? ex.runId : null, (268402687 & 32) != 0 ? ex.waitingForModel : false, (268402687 & 64) != 0 ? ex.draft : null, (268402687 & 128) != 0 ? ex.memoryNotes : null, (268402687 & 256) != 0 ? ex.usedMemory : null, (268402687 & 512) != 0 ? ex.skillNotes : null, (268402687 & 1024) != 0 ? ex.files : null, (268402687 & 2048) != 0 ? ex.audios : null, (268402687 & 4096) != 0 ? ex.photos : null, (268402687 & 8192) != 0 ? ex.startedAt : 0L, (268402687 & 16384) != 0 ? ex.elapsedMs : null, (32768 & 268402687) != 0 ? ex.activities : null, (268402687 & 65536) != 0 ? ex.notes : null, (268402687 & 131072) != 0 ? ex.line : null, (268402687 & 262144) != 0 ? ex.steers : null, (268402687 & 524288) != 0 ? ex.keptPage : null, (268402687 & 1048576) != 0 ? ex.keptPageClosed : null, (268402687 & 2097152) != 0 ? ex.stepActions : null, (268402687 & 4194304) != 0 ? ex.goals : null, (268402687 & 8388608) != 0 ? ex.deskReply : null, (268402687 & 16777216) != 0 ? ex.deskTasks : null, (268402687 & 33554432) != 0 ? ex.deskTool : null, (268402687 & 67108864) != 0 ? ex.callId : null, (268402687 & 134217728) != 0 ? ex.atMs : null);
    }

    public final boolean ownTask() {
        if (parallel()) {
            Pair<String, TaskState> value = this.shownTask.getValue();
            if (!Intrinsics.areEqual(value != null ? value.getFirst() : null, this._ui.getValue().getConversationId())) {
                return false;
            }
        }
        return true;
    }

    public final Exchange withNotes(Exchange ex, Map<String, RunNotes> notes) {
        RunNotes runNotes;
        Intrinsics.checkNotNullParameter(ex, "ex");
        Intrinsics.checkNotNullParameter(notes, "notes");
        String runId = ex.getRunId();
        return (runId == null || (runNotes = notes.get(runId)) == null) ? ex : ex.copy((268402687 & 1) != 0 ? ex.goal : null, (268402687 & 2) != 0 ? ex.steps : null, (268402687 & 4) != 0 ? ex.status : null, (268402687 & 8) != 0 ? ex.live : false, (268402687 & 16) != 0 ? ex.runId : null, (268402687 & 32) != 0 ? ex.waitingForModel : false, (268402687 & 64) != 0 ? ex.draft : null, (268402687 & 128) != 0 ? ex.memoryNotes : runNotes.getMemoryNotes(), (268402687 & 256) != 0 ? ex.usedMemory : runNotes.getUsedMemory(), (268402687 & 512) != 0 ? ex.skillNotes : runNotes.getSkillNotes(), (268402687 & 1024) != 0 ? ex.files : null, (268402687 & 2048) != 0 ? ex.audios : null, (268402687 & 4096) != 0 ? ex.photos : null, (268402687 & 8192) != 0 ? ex.startedAt : 0L, (268402687 & 16384) != 0 ? ex.elapsedMs : null, (32768 & 268402687) != 0 ? ex.activities : null, (268402687 & 65536) != 0 ? ex.notes : null, (268402687 & 131072) != 0 ? ex.line : null, (268402687 & 262144) != 0 ? ex.steers : null, (268402687 & 524288) != 0 ? ex.keptPage : null, (268402687 & 1048576) != 0 ? ex.keptPageClosed : null, (268402687 & 2097152) != 0 ? ex.stepActions : null, (268402687 & 4194304) != 0 ? ex.goals : null, (268402687 & 8388608) != 0 ? ex.deskReply : null, (268402687 & 16777216) != 0 ? ex.deskTasks : null, (268402687 & 33554432) != 0 ? ex.deskTool : null, (268402687 & 67108864) != 0 ? ex.callId : null, (268402687 & 134217728) != 0 ? ex.atMs : null);
    }

    public final boolean canAttach(ChatUi ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return ui.getAttachEnabled() && !ui.getImporting() && (this.vm.deskFor$app_release(ui.getConversationId()) != null || ui.getComposer() == ComposerMode.Idle);
    }

    public final PipUi gated(PipUi p) {
        Intrinsics.checkNotNullParameter(p, "p");
        if (this.screenSeen) {
            return this.pipClosed ? PipUi.copy$default(p, false, null, false, true, 3, null) : PipUi.copy$default(p, false, null, false, false, 7, null);
        }
        return PipUi.copy$default(p, false, null, false, false, 2, null);
    }

    public final List<Exchange> saved(String conversationId) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        try {
            Result.Companion companion = Result.INSTANCE;
            ChatSession chatSession = this;
            objM9749constructorimpl = Result.m9749constructorimpl(this.store.records(conversationId));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = listEmptyList;
        }
        Iterable<Pair> iterable = (Iterable) objM9749constructorimpl;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        for (Pair pair : iterable) {
            Turn turn = (Turn) pair.component1();
            List list = (List) pair.component2();
            Exchange exchangeFromTurn$app_release = ChatReduce.INSTANCE.fromTurn$app_release(turn);
            arrayList.add(withSummarizing$default(this, withNotes(exchangeFromTurn$app_release.copy((268402687 & 1) != 0 ? exchangeFromTurn$app_release.goal : null, (268402687 & 2) != 0 ? exchangeFromTurn$app_release.steps : null, (268402687 & 4) != 0 ? exchangeFromTurn$app_release.status : null, (268402687 & 8) != 0 ? exchangeFromTurn$app_release.live : false, (268402687 & 16) != 0 ? exchangeFromTurn$app_release.runId : null, (268402687 & 32) != 0 ? exchangeFromTurn$app_release.waitingForModel : false, (268402687 & 64) != 0 ? exchangeFromTurn$app_release.draft : null, (268402687 & 128) != 0 ? exchangeFromTurn$app_release.memoryNotes : null, (268402687 & 256) != 0 ? exchangeFromTurn$app_release.usedMemory : null, (268402687 & 512) != 0 ? exchangeFromTurn$app_release.skillNotes : null, (268402687 & 1024) != 0 ? exchangeFromTurn$app_release.files : list, (268402687 & 2048) != 0 ? exchangeFromTurn$app_release.audios : null, (268402687 & 4096) != 0 ? exchangeFromTurn$app_release.photos : null, (268402687 & 8192) != 0 ? exchangeFromTurn$app_release.startedAt : 0L, (268402687 & 16384) != 0 ? exchangeFromTurn$app_release.elapsedMs : null, (32768 & 268402687) != 0 ? exchangeFromTurn$app_release.activities : null, (268402687 & 65536) != 0 ? exchangeFromTurn$app_release.notes : null, (268402687 & 131072) != 0 ? exchangeFromTurn$app_release.line : null, (268402687 & 262144) != 0 ? exchangeFromTurn$app_release.steers : null, (268402687 & 524288) != 0 ? exchangeFromTurn$app_release.keptPage : null, (268402687 & 1048576) != 0 ? exchangeFromTurn$app_release.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchangeFromTurn$app_release.stepActions : null, (268402687 & 4194304) != 0 ? exchangeFromTurn$app_release.goals : null, (268402687 & 8388608) != 0 ? exchangeFromTurn$app_release.deskReply : null, (268402687 & 16777216) != 0 ? exchangeFromTurn$app_release.deskTasks : null, (268402687 & 33554432) != 0 ? exchangeFromTurn$app_release.deskTool : null, (268402687 & 67108864) != 0 ? exchangeFromTurn$app_release.callId : null, (268402687 & 134217728) != 0 ? exchangeFromTurn$app_release.atMs : null), this.runNotes.getValue()), null, 2, null));
        }
        return arrayList;
    }

    public final String projectFor(String conversationId) {
        String strProjectId;
        if (conversationId == null || (strProjectId = this.store.projectId(conversationId)) == null) {
            return null;
        }
        ProjectStore projectStore = this.projectStore;
        if (projectStore == null || projectStore.get(strProjectId) != null) {
            return strProjectId;
        }
        return null;
    }

    public final void markCurrent(CurrentChat current) {
        Intrinsics.checkNotNullParameter(current, "current");
        try {
            Result.Companion companion = Result.INSTANCE;
            ChatSession chatSession = this;
            this.store.setCurrent(current);
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final MutableStateFlow<DeleteBatch> get_deleteBatch() {
        return this._deleteBatch;
    }

    public final boolean busy() {
        return this._ui.getValue().getComposer() != ComposerMode.Idle;
    }
}
