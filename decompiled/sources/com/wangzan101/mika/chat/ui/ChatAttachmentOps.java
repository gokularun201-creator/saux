package com.wangzan101.mika.chat.ui;

import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.chat.SharedDraft;
import com.wangzan101.mika.chat.SharedDraftAttachment;
import com.wangzan101.mika.chat.SharedDraftStore;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.workspace.DeviceFileImport;
import com.wangzan101.mika.files.ui.LibraryAddPlan;
import com.wangzan101.mika.files.ui.LibraryAttachmentResult;
import com.wangzan101.mika.files.ui.LibraryFileHandle;
import com.wangzan101.mika.files.ui.LibraryMergeResult;
import com.wangzan101.mika.files.ui.LibraryStaged;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: ChatAttachmentOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\"\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J \u0010=\u001a\u00020\u001b2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\r012\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\rJO\u0010?\u001a\u00020\u001b2\u0006\u0010>\u001a\u00020\r2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\r012(\u0010A\u001a$\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020C08\u0012\u0006\u0012\u0004\u0018\u00010\u00010BH\u0000¢\u0006\u0004\bD\u0010EJ\u0006\u0010F\u001a\u00020\rJ\u0012\u0010G\u001a\u0004\u0018\u00010\u000e2\u0006\u0010>\u001a\u00020\rH\u0002J\u001e\u0010H\u001a\u0004\u0018\u00010I2\u0006\u0010>\u001a\u00020\r2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u001d01J&\u0010K\u001a\u00020L2\u0006\u0010>\u001a\u00020\r2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020N012\b\b\u0002\u0010O\u001a\u00020\u001fJ2\u0010P\u001a\u00020Q2\u0006\u0010>\u001a\u00020\r2\u0006\u0010R\u001a\u0002092\n\b\u0002\u0010S\u001a\u0004\u0018\u00010\u001d2\u000e\b\u0002\u0010T\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aJ\u000e\u0010U\u001a\u00020\u00102\u0006\u0010R\u001a\u000209J\u000e\u0010V\u001a\u00020\u001b2\u0006\u0010W\u001a\u00020XJ\u0018\u0010Y\u001a\u00020\u001b2\u0006\u0010W\u001a\u00020X2\u0006\u0010Z\u001a\u00020[H\u0002J\u000e\u0010\\\u001a\u00020\u001b2\u0006\u0010]\u001a\u00020\rJ\u0006\u0010^\u001a\u00020\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00108B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017*\u0004\b\u0012\u0010\u0013R \u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001d0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001f0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020!0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010#\u001a\u00020\"2\u0006\u0010\u000f\u001a\u00020\"8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(*\u0004\b$\u0010\u0013R\u001a\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0*0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020\r0,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0100X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020\u001000X\u0082\u0004¢\u0006\u0002\n\u0000RG\u00103\u001a9\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\r01¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(7\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090108\u0012\u0006\u0012\u0004\u0018\u00010\u000104X\u0082\u0004¢\u0006\u0004\n\u0002\u0010:R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006_"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatAttachmentOps;", "", "vm", "Lcom/wangzan101/mika/chat/ui/ChatViewModel;", "session", "Lcom/wangzan101/mika/chat/ui/ChatSession;", "<init>", "(Lcom/wangzan101/mika/chat/ui/ChatViewModel;Lcom/wangzan101/mika/chat/ui/ChatSession;)V", "_ui", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/chat/ui/ChatUi;", "drafts", "", "", "Lcom/wangzan101/mika/chat/ui/ComposerDraft;", "<set-?>", "", "draftStateChanged", "getDraftStateChanged$delegate", "(Lcom/wangzan101/mika/chat/ui/ChatAttachmentOps;)Ljava/lang/Object;", "getDraftStateChanged", "()Z", "setDraftStateChanged", "(Z)V", "libraryCopies", "", "Lkotlin/Function0;", "", "librarySources", "Lcom/wangzan101/mika/files/ui/LibraryFileHandle;", "libraryImports", "", "deviceImports", "Lkotlinx/coroutines/Job;", "", "sharedDraftSerial", "getSharedDraftSerial$delegate", "getSharedDraftSerial", "()J", "setSharedDraftSerial", "(J)V", "_deleted", "", "deleting", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "activeConversations", "Lkotlinx/coroutines/flow/StateFlow;", "", "sandboxReady", "describeAttachments", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "uris", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/chat/ui/PendingAttachment;", "Lkotlin/jvm/functions/Function2;", "sharedDrafts", "Lcom/wangzan101/mika/chat/SharedDraftStore;", HelperHandoff.METHOD_ATTACH, TerminalActivity.EXTRA_CONVERSATION, "importDeviceAttachments", "paths", "copy", "Lkotlin/Function3;", "Lcom/wangzan101/mika/core/workspace/DeviceFileImport;", "importDeviceAttachments$app_release", "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function3;)V", "libraryTargetConversation", "libraryDraft", "planLibraryAttachments", "Lcom/wangzan101/mika/files/ui/LibraryAddPlan;", "sources", "addLibraryAttachments", "Lcom/wangzan101/mika/files/ui/LibraryMergeResult;", "items", "Lcom/wangzan101/mika/files/ui/LibraryStaged;", "overLimit", "addLibraryAttachment", "Lcom/wangzan101/mika/files/ui/LibraryAttachmentResult;", "item", TaskService.EXTRA_SOURCE, "release", "toggleAttachment", "clearSharedAttachments", "draft", "Lcom/wangzan101/mika/chat/SharedDraft;", "removeSharedAttachment", "target", "Lcom/wangzan101/mika/chat/SharedDraftAttachment;", "removeAttachment", "uri", "dismissRejected", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatAttachmentOps {
    public static final int $stable = 8;
    private final MutableStateFlow<Set<String>> _deleted;
    private final MutableStateFlow<ChatUi> _ui;
    private final StateFlow<List<String>> activeConversations;
    private final Set<String> deleting;
    private final Function2<List<String>, Continuation<? super List<PendingAttachment>>, Object> describeAttachments;
    private final Map<String, Job> deviceImports;
    private final MutableStateFlow<Map<String, ComposerDraft>> drafts;
    private final Map<String, Function0<Unit>> libraryCopies;
    private final Map<String, Integer> libraryImports;
    private final Map<String, LibraryFileHandle> librarySources;
    private final StateFlow<Boolean> sandboxReady;
    private final CoroutineScope scope;
    private final ChatSession session;
    private final SharedDraftStore sharedDrafts;
    private final ChatViewModel vm;

    public ChatAttachmentOps(ChatViewModel vm, ChatSession session) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(session, "session");
        this.vm = vm;
        this.session = session;
        this._ui = session.get_ui();
        this.drafts = session.getDrafts();
        this.libraryCopies = session.getLibraryCopies();
        this.librarySources = session.getLibrarySources();
        this.libraryImports = session.getLibraryImports();
        this.deviceImports = session.getDeviceImports();
        this._deleted = session.get_deleted();
        this.deleting = session.getDeleting();
        this.scope = vm.getScope();
        this.activeConversations = vm.getActiveConversations$app_release();
        this.sandboxReady = vm.getSandboxReady$app_release();
        this.describeAttachments = vm.getDescribeAttachments$app_release();
        this.sharedDrafts = vm.getSharedDrafts();
    }

    private final boolean getDraftStateChanged() {
        return this.session.getDraftStateChanged();
    }

    private final void setDraftStateChanged(boolean z) {
        this.session.setDraftStateChanged(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getSharedDraftSerial() {
        return this.session.getSharedDraftSerial();
    }

    private final void setSharedDraftSerial(long j) {
        this.session.setSharedDraftSerial(j);
    }

    public static /* synthetic */ void attach$default(ChatAttachmentOps chatAttachmentOps, List list, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = chatAttachmentOps._ui.getValue().getConversationId();
        }
        chatAttachmentOps.attach(list, str);
    }

    public final void attach(List<String> uris, String conversationId) {
        Intrinsics.checkNotNullParameter(uris, "uris");
        if (!uris.isEmpty() && Intrinsics.areEqual(conversationId, this._ui.getValue().getConversationId()) && this.session.canAttach(this._ui.getValue())) {
            String strDraftConversation = this.session.draftConversation();
            SharedDraft sharedDraft = this._ui.getValue().getSharedDraft();
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(uris, this.vm.deskFor$app_release(strDraftConversation) == null && this._ui.getValue().getComposer() == ComposerMode.Idle, strDraftConversation, getSharedDraftSerial(), sharedDraft, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatAttachmentOps$attach$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatAttachmentOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatAttachmentOps$attach$1", f = "ChatAttachmentOps.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_11}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ long $serialBefore;
        final /* synthetic */ SharedDraft $sharedBefore;
        final /* synthetic */ List<String> $uris;
        final /* synthetic */ boolean $wasIdle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(List<String> list, boolean z, String str, long j, SharedDraft sharedDraft, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$uris = list;
            this.$wasIdle = z;
            this.$id = str;
            this.$serialBefore = j;
            this.$sharedBefore = sharedDraft;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatAttachmentOps.this.new AnonymousClass1(this.$uris, this.$wasIdle, this.$id, this.$serialBefore, this.$sharedBefore, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final List listEmptyList;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function2 function2 = ChatAttachmentOps.this.describeAttachments;
                    List<String> list = this.$uris;
                    this.label = 1;
                    obj = function2.invoke(list, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                listEmptyList = (List) obj;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
                listEmptyList = CollectionsKt.emptyList();
            }
            if (this.$wasIdle && ((ChatUi) ChatAttachmentOps.this._ui.getValue()).getComposer() != ComposerMode.Idle) {
                return Unit.INSTANCE;
            }
            if (Intrinsics.areEqual(((ChatUi) ChatAttachmentOps.this._ui.getValue()).getConversationId(), this.$id) && (!ChatAttachmentOps.this.session.canAttach((ChatUi) ChatAttachmentOps.this._ui.getValue()) || ChatAttachmentOps.this.getSharedDraftSerial() != this.$serialBefore)) {
                return Unit.INSTANCE;
            }
            if (!Intrinsics.areEqual(((ChatUi) ChatAttachmentOps.this._ui.getValue()).getConversationId(), this.$id)) {
                ComposerDraft composerDraft = (ComposerDraft) ((Map) ChatAttachmentOps.this.drafts.getValue()).get(this.$id);
                if (!Intrinsics.areEqual(composerDraft != null ? composerDraft.getSharedDraft() : null, this.$sharedBefore)) {
                    return Unit.INSTANCE;
                }
            }
            ChatAttachmentOps.this.session.updateDraft(this.$id, new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentOps$attach$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ChatAttachmentOps.AnonymousClass1.invokeSuspend$lambda$0(listEmptyList, (ComposerDraft) obj2);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ComposerDraft invokeSuspend$lambda$0(List list, ComposerDraft composerDraft) {
            Pair<List<PendingAttachment>, Integer> pairAdd = AttachTray.INSTANCE.add(composerDraft.getAttachments(), list);
            return composerDraft.copy((247 & 1) != 0 ? composerDraft.input : null, (247 & 2) != 0 ? composerDraft.attachments : pairAdd.component1(), (247 & 4) != 0 ? composerDraft.quote : null, (247 & 8) != 0 ? composerDraft.sharedDraft : null, (247 & 16) != 0 ? composerDraft.importing : false, (247 & 32) != 0 ? composerDraft.rejected : CollectionsKt.emptyList(), (247 & 64) != 0 ? composerDraft.overLimit : pairAdd.component2().intValue(), (247 & 128) != 0 ? composerDraft.projectId : null);
        }
    }

    public final void importDeviceAttachments$app_release(final String conversationId, List<String> paths, Function3<? super String, ? super String, ? super Continuation<? super DeviceFileImport>, ? extends Object> copy) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(paths, "paths");
        Intrinsics.checkNotNullParameter(copy, "copy");
        if (Intrinsics.areEqual(this._ui.getValue().getConversationId(), conversationId) && this.session.canAttach(this._ui.getValue()) && !paths.isEmpty()) {
            List<String> list = paths;
            List listTake = CollectionsKt.take(CollectionsKt.distinct(list), RangesKt.coerceAtLeast(9 - this._ui.getValue().getAttachments().size(), 0));
            final int iCoerceAtLeast = RangesKt.coerceAtLeast(CollectionsKt.distinct(list).size() - listTake.size(), 0);
            if (listTake.isEmpty()) {
                this.session.updateDraft(conversationId, new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentOps$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatAttachmentOps.importDeviceAttachments$lambda$0(iCoerceAtLeast, (ComposerDraft) obj);
                    }
                });
                return;
            }
            this.session.updateDraft(conversationId, new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentOps$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChatAttachmentOps.importDeviceAttachments$lambda$1(iCoerceAtLeast, (ComposerDraft) obj);
                }
            });
            final Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ChatAttachmentOps$importDeviceAttachments$job$1(listTake, this, conversationId, copy, null), 3, null);
            this.deviceImports.put(conversationId, jobLaunch$default);
            jobLaunch$default.invokeOnCompletion(new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentOps$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChatAttachmentOps.importDeviceAttachments$lambda$2(this.f$0, conversationId, jobLaunch$default, (Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ComposerDraft importDeviceAttachments$lambda$0(int i, ComposerDraft it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((247 & 1) != 0 ? it.input : null, (247 & 2) != 0 ? it.attachments : null, (247 & 4) != 0 ? it.quote : null, (247 & 8) != 0 ? it.sharedDraft : null, (247 & 16) != 0 ? it.importing : false, (247 & 32) != 0 ? it.rejected : null, (247 & 64) != 0 ? it.overLimit : i, (247 & 128) != 0 ? it.projectId : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ComposerDraft importDeviceAttachments$lambda$1(int i, ComposerDraft it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((247 & 1) != 0 ? it.input : null, (247 & 2) != 0 ? it.attachments : null, (247 & 4) != 0 ? it.quote : null, (247 & 8) != 0 ? it.sharedDraft : null, (247 & 16) != 0 ? it.importing : true, (247 & 32) != 0 ? it.rejected : CollectionsKt.emptyList(), (247 & 64) != 0 ? it.overLimit : i, (247 & 128) != 0 ? it.projectId : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit importDeviceAttachments$lambda$2(ChatAttachmentOps chatAttachmentOps, String str, Job job, Throwable th) {
        chatAttachmentOps.deviceImports.remove(str, job);
        return Unit.INSTANCE;
    }

    public final String libraryTargetConversation() {
        return this.session.draftConversation();
    }

    private final ComposerDraft libraryDraft(String conversationId) {
        ComposerDraft composerDraft;
        if (!StringsKt.isBlank(conversationId) && !this._deleted.getValue().contains(conversationId) && !this.deleting.contains(conversationId) && this.sandboxReady.getValue().booleanValue()) {
            ChatUi value = this._ui.getValue();
            if (!Intrinsics.areEqual(value.getConversationId(), conversationId)) {
                value = null;
            }
            ChatUi chatUi = value;
            if (chatUi != null && !this.session.canAttach(chatUi)) {
                return null;
            }
            if ((chatUi == null || (composerDraft = ChatUiStateKt.draft(chatUi)) == null) && (composerDraft = this.drafts.getValue().get(conversationId)) == null) {
                composerDraft = new ComposerDraft(null, null, null, null, false, null, 0, null, 255, null);
            }
            if (!composerDraft.getImporting() && (chatUi != null || !this.activeConversations.getValue().contains(conversationId))) {
                return composerDraft;
            }
        }
        return null;
    }

    public final LibraryAddPlan planLibraryAttachments(String conversationId, List<? extends LibraryFileHandle> sources) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(sources, "sources");
        ComposerDraft composerDraftLibraryDraft = libraryDraft(conversationId);
        if (composerDraftLibraryDraft == null) {
            return null;
        }
        int i = 0;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(9 - composerDraftLibraryDraft.getAttachments().size(), 0);
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i2 = 0;
        for (LibraryFileHandle libraryFileHandle : sources) {
            if (linkedHashSet.add(libraryFileHandle)) {
                List<PendingAttachment> attachments = composerDraftLibraryDraft.getAttachments();
                if (!(attachments instanceof Collection) || !attachments.isEmpty()) {
                    Iterator<T> it = attachments.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (Intrinsics.areEqual(this.librarySources.get(((PendingAttachment) it.next()).getUri()), libraryFileHandle)) {
                            }
                        }
                    }
                }
                if (iCoerceAtLeast <= 0) {
                    i2++;
                } else {
                    arrayList.add(libraryFileHandle);
                    iCoerceAtLeast--;
                }
            }
            i++;
        }
        return new LibraryAddPlan(arrayList, i, i2);
    }

    public static /* synthetic */ LibraryMergeResult addLibraryAttachments$default(ChatAttachmentOps chatAttachmentOps, String str, List list, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return chatAttachmentOps.addLibraryAttachments(str, list, i);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v10, types: [T, java.util.List] */
    public final LibraryMergeResult addLibraryAttachments(String conversationId, List<LibraryStaged> items, final int overLimit) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(items, "items");
        ComposerDraft composerDraftLibraryDraft = libraryDraft(conversationId);
        if (composerDraftLibraryDraft != null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = composerDraftLibraryDraft.getAttachments();
            final Ref.IntRef intRef = new Ref.IntRef();
            ArrayList<LibraryStaged> arrayList = new ArrayList();
            int i = 0;
            int i2 = 0;
            for (LibraryStaged libraryStaged : items) {
                Iterable iterable = (Iterable) objectRef.element;
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (Intrinsics.areEqual(this.librarySources.get(((PendingAttachment) it.next()).getUri()), libraryStaged.getSource())) {
                                i2++;
                                try {
                                    Result.Companion companion = Result.INSTANCE;
                                    ChatAttachmentOps chatAttachmentOps = this;
                                    libraryStaged.getRelease().invoke();
                                    Result.m9749constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th) {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                                }
                            }
                        }
                    }
                }
                Pair<List<PendingAttachment>, Integer> pairAdd = AttachTray.INSTANCE.add((List) objectRef.element, CollectionsKt.listOf(libraryStaged.getAttachment()));
                ?? r9 = (List) pairAdd.component1();
                if (pairAdd.component2().intValue() != 0) {
                    intRef.element++;
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        ChatAttachmentOps chatAttachmentOps2 = this;
                        libraryStaged.getRelease().invoke();
                        Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th2));
                    }
                } else {
                    objectRef.element = r9;
                    i++;
                    arrayList.add(libraryStaged);
                }
            }
            if (i > 0) {
                setDraftStateChanged(true);
                for (LibraryStaged libraryStaged2 : arrayList) {
                    this.libraryCopies.putIfAbsent(libraryStaged2.getAttachment().getUri(), libraryStaged2.getRelease());
                    this.librarySources.putIfAbsent(libraryStaged2.getAttachment().getUri(), libraryStaged2.getSource());
                }
                this.session.updateDraft(conversationId, new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentOps$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatAttachmentOps.addLibraryAttachments$lambda$11(objectRef, overLimit, intRef, (ComposerDraft) obj);
                    }
                });
            }
            return new LibraryMergeResult(i, i2, intRef.element, false);
        }
        for (LibraryStaged libraryStaged3 : items) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                ChatAttachmentOps chatAttachmentOps3 = this;
                libraryStaged3.getRelease().invoke();
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th3));
            }
        }
        return new LibraryMergeResult(0, 0, 0, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ComposerDraft addLibraryAttachments$lambda$11(Ref.ObjectRef objectRef, int i, Ref.IntRef intRef, ComposerDraft it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((247 & 1) != 0 ? it.input : null, (247 & 2) != 0 ? it.attachments : (List) objectRef.element, (247 & 4) != 0 ? it.quote : null, (247 & 8) != 0 ? it.sharedDraft : null, (247 & 16) != 0 ? it.importing : false, (247 & 32) != 0 ? it.rejected : CollectionsKt.emptyList(), (247 & 64) != 0 ? it.overLimit : i + intRef.element, (247 & 128) != 0 ? it.projectId : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LibraryAttachmentResult addLibraryAttachment$default(ChatAttachmentOps chatAttachmentOps, String str, PendingAttachment pendingAttachment, LibraryFileHandle libraryFileHandle, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            libraryFileHandle = null;
        }
        if ((i & 8) != 0) {
            function0 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentOps$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        return chatAttachmentOps.addLibraryAttachment(str, pendingAttachment, libraryFileHandle, function0);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:? A[LOOP:2: B:46:0x00e7->B:77:?, LOOP_END, SYNTHETIC] */
    public final LibraryAttachmentResult addLibraryAttachment(String conversationId, PendingAttachment item, LibraryFileHandle source, Function0<Unit> release) {
        Collection<ComposerDraft> collectionValues;
        Iterator<T> it;
        List<PendingAttachment> attachments;
        Iterator<T> it2;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(release, "release");
        ComposerDraft composerDraftLibraryDraft = libraryDraft(conversationId);
        if (composerDraftLibraryDraft == null) {
            return LibraryAttachmentResult.Unavailable;
        }
        if (source != null) {
            List<PendingAttachment> attachments2 = composerDraftLibraryDraft.getAttachments();
            if (!(attachments2 instanceof Collection) || !attachments2.isEmpty()) {
                Iterator<T> it3 = attachments2.iterator();
                while (it3.hasNext()) {
                    if (Intrinsics.areEqual(this.librarySources.get(((PendingAttachment) it3.next()).getUri()), source)) {
                        if (!this.libraryImports.containsKey(item.getUri()) && !this.libraryCopies.containsKey(item.getUri())) {
                            List<PendingAttachment> attachments3 = this._ui.getValue().getAttachments();
                            if ((attachments3 instanceof Collection) && attachments3.isEmpty()) {
                                collectionValues = this.drafts.getValue().values();
                                if (!(collectionValues instanceof Collection)) {
                                    it = collectionValues.iterator();
                                    while (it.hasNext()) {
                                        attachments = ((ComposerDraft) it.next()).getAttachments();
                                        if (attachments instanceof Collection) {
                                        }
                                        it2 = attachments.iterator();
                                        while (it2.hasNext()) {
                                            if (Intrinsics.areEqual(((PendingAttachment) it2.next()).getUri(), item.getUri())) {
                                            }
                                        }
                                    }
                                    Result.Companion companion = Result.INSTANCE;
                                    ChatAttachmentOps chatAttachmentOps = this;
                                    release.invoke();
                                    Result.m9749constructorimpl(Unit.INSTANCE);
                                } else {
                                    it = collectionValues.iterator();
                                    while (it.hasNext()) {
                                        attachments = ((ComposerDraft) it.next()).getAttachments();
                                        if (attachments instanceof Collection) {
                                        }
                                        it2 = attachments.iterator();
                                        while (it2.hasNext()) {
                                            if (Intrinsics.areEqual(((PendingAttachment) it2.next()).getUri(), item.getUri())) {
                                            }
                                        }
                                    }
                                    Result.Companion companion2 = Result.INSTANCE;
                                    ChatAttachmentOps chatAttachmentOps2 = this;
                                    release.invoke();
                                    Result.m9749constructorimpl(Unit.INSTANCE);
                                }
                            } else {
                                Iterator<T> it4 = attachments3.iterator();
                                while (it4.hasNext()) {
                                    if (Intrinsics.areEqual(((PendingAttachment) it4.next()).getUri(), item.getUri())) {
                                    }
                                }
                                collectionValues = this.drafts.getValue().values();
                                if (!(collectionValues instanceof Collection) && collectionValues.isEmpty()) {
                                    Result.Companion companion3 = Result.INSTANCE;
                                    ChatAttachmentOps chatAttachmentOps3 = this;
                                    release.invoke();
                                    Result.m9749constructorimpl(Unit.INSTANCE);
                                } else {
                                    it = collectionValues.iterator();
                                    while (it.hasNext()) {
                                        attachments = ((ComposerDraft) it.next()).getAttachments();
                                        if ((attachments instanceof Collection) || !attachments.isEmpty()) {
                                            it2 = attachments.iterator();
                                            while (it2.hasNext()) {
                                                if (Intrinsics.areEqual(((PendingAttachment) it2.next()).getUri(), item.getUri())) {
                                                }
                                            }
                                        }
                                    }
                                    try {
                                        Result.Companion companion4 = Result.INSTANCE;
                                        ChatAttachmentOps chatAttachmentOps4 = this;
                                        release.invoke();
                                        Result.m9749constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th) {
                                        Result.Companion companion5 = Result.INSTANCE;
                                        Result.m9749constructorimpl(ResultKt.createFailure(th));
                                    }
                                }
                            }
                        }
                        return LibraryAttachmentResult.Added;
                    }
                }
            }
        }
        Pair<List<PendingAttachment>, Integer> pairAdd = AttachTray.INSTANCE.add(composerDraftLibraryDraft.getAttachments(), CollectionsKt.listOf(item));
        final List<PendingAttachment> listComponent1 = pairAdd.component1();
        if (pairAdd.component2().intValue() != 0) {
            return LibraryAttachmentResult.Full;
        }
        setDraftStateChanged(true);
        this.libraryCopies.putIfAbsent(item.getUri(), release);
        if (source != null) {
            this.librarySources.putIfAbsent(item.getUri(), source);
        }
        this.session.updateDraft(conversationId, new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentOps$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatAttachmentOps.addLibraryAttachment$lambda$18(listComponent1, (ComposerDraft) obj);
            }
        });
        return LibraryAttachmentResult.Added;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ComposerDraft addLibraryAttachment$lambda$18(List list, ComposerDraft it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((247 & 1) != 0 ? it.input : null, (247 & 2) != 0 ? it.attachments : list, (247 & 4) != 0 ? it.quote : null, (247 & 8) != 0 ? it.sharedDraft : null, (247 & 16) != 0 ? it.importing : false, (247 & 32) != 0 ? it.rejected : CollectionsKt.emptyList(), (247 & 64) != 0 ? it.overLimit : 0, (247 & 128) != 0 ? it.projectId : null);
    }

    public final boolean toggleAttachment(PendingAttachment item) {
        MutableStateFlow<ChatUi> mutableStateFlow;
        ChatUi value;
        ChatUi chatUi;
        Intrinsics.checkNotNullParameter(item, "item");
        ChatUi value2 = this._ui.getValue();
        if (!this.session.canAttach(value2)) {
            return true;
        }
        this.session.draftConversation();
        AttachTray.Toggle toggle = AttachTray.INSTANCE.toggle(value2.getAttachments(), item);
        List<PendingAttachment> attachments = value2.getAttachments();
        if ((attachments instanceof Collection) && attachments.isEmpty()) {
            mutableStateFlow = this._ui;
            do {
                value = mutableStateFlow.getValue();
                chatUi = value;
            } while (!mutableStateFlow.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : toggle.getItems(), (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
        } else {
            Iterator<T> it = attachments.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((PendingAttachment) it.next()).getUri(), item.getUri())) {
                    List<PendingAttachment> items = toggle.getItems();
                    if (!(items instanceof Collection) || !items.isEmpty()) {
                        Iterator<T> it2 = items.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (Intrinsics.areEqual(((PendingAttachment) it2.next()).getUri(), item.getUri())) {
                                    break;
                                }
                            }
                        }
                    }
                    removeAttachment(item.getUri());
                }
            }
            mutableStateFlow = this._ui;
            do {
                value = mutableStateFlow.getValue();
                chatUi = value;
            } while (!mutableStateFlow.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : toggle.getItems(), (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
        }
        return !toggle.getFull();
    }

    public final void clearSharedAttachments(SharedDraft draft) {
        SharedDraftStore sharedDraftStore;
        ChatUi value;
        ChatUi chatUiCopy;
        Intrinsics.checkNotNullParameter(draft, "draft");
        String input = this._ui.getValue().getInput();
        if (StringsKt.isBlank(input)) {
            SharedDraftStore sharedDraftStore2 = this.sharedDrafts;
            if (sharedDraftStore2 != null) {
                sharedDraftStore2.clear(draft.getConversationId());
            }
        } else {
            SharedDraft sharedDraftCopy$default = SharedDraft.copy$default(draft, null, input, CollectionsKt.emptyList(), 1, null);
            SharedDraftStore sharedDraftStore3 = this.sharedDrafts;
            if ((sharedDraftStore3 == null || !sharedDraftStore3.save(sharedDraftCopy$default)) && (sharedDraftStore = this.sharedDrafts) != null) {
                SharedDraftStore.removeAttachment$default(sharedDraftStore, draft.getConversationId(), null, 2, null);
            }
        }
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        do {
            value = mutableStateFlow.getValue();
            chatUiCopy = value;
            if (Intrinsics.areEqual(chatUiCopy.getSharedDraft(), draft)) {
                SharedDraft sharedDraftCopy$default2 = SharedDraft.copy$default(draft, null, chatUiCopy.getInput(), CollectionsKt.emptyList(), 1, null);
                chatUiCopy = chatUiCopy.copy((512 & 1) != 0 ? chatUiCopy.conversationId : null, (512 & 2) != 0 ? chatUiCopy.exchanges : null, (512 & 4) != 0 ? chatUiCopy.projectId : null, (512 & 8) != 0 ? chatUiCopy.blocked : null, (512 & 16) != 0 ? chatUiCopy.pip : null, (512 & 32) != 0 ? chatUiCopy.composer : null, (512 & 64) != 0 ? chatUiCopy.queued : null, (512 & 128) != 0 ? chatUiCopy.deskTasks : null, (512 & 256) != 0 ? chatUiCopy.takeoverStage : null, (512 & 512) != 0 ? chatUiCopy.attachEnabled : false, (512 & 1024) != 0 ? chatUiCopy.input : null, (512 & 2048) != 0 ? chatUiCopy.attachments : null, (512 & 4096) != 0 ? chatUiCopy.importing : false, (512 & 8192) != 0 ? chatUiCopy.rejectedAttachments : null, (512 & 16384) != 0 ? chatUiCopy.overLimit : 0, (512 & 32768) != 0 ? chatUiCopy.sharedDraft : !StringsKt.isBlank(sharedDraftCopy$default2.getText()) ? sharedDraftCopy$default2 : null, (512 & 65536) != 0 ? chatUiCopy.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUiCopy.quote : null);
            }
        } while (!mutableStateFlow.compareAndSet(value, chatUiCopy));
    }

    private final void removeSharedAttachment(SharedDraft draft, SharedDraftAttachment target) {
        SharedDraftStore sharedDraftStore;
        ChatUi value;
        ChatUi chatUiCopy;
        String input = this._ui.getValue().getInput();
        List<SharedDraftAttachment> attachments = draft.getAttachments();
        ArrayList arrayList = new ArrayList();
        for (Object obj : attachments) {
            if (!Intrinsics.areEqual(((SharedDraftAttachment) obj).getFileName(), target.getFileName())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        SharedDraft sharedDraftCopy$default = SharedDraft.copy$default(draft, null, input, arrayList2, 1, null);
        if (StringsKt.isBlank(sharedDraftCopy$default.getText()) && sharedDraftCopy$default.getAttachments().isEmpty()) {
            sharedDraftCopy$default = null;
        }
        if (sharedDraftCopy$default == null) {
            SharedDraftStore sharedDraftStore2 = this.sharedDrafts;
            if (sharedDraftStore2 != null) {
                sharedDraftStore2.clear(draft.getConversationId());
            }
        } else {
            SharedDraftStore sharedDraftStore3 = this.sharedDrafts;
            if ((sharedDraftStore3 == null || !sharedDraftStore3.save(sharedDraftCopy$default)) && (sharedDraftStore = this.sharedDrafts) != null) {
                sharedDraftStore.removeAttachment(draft.getConversationId(), target.getFileName());
            }
        }
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        do {
            value = mutableStateFlow.getValue();
            chatUiCopy = value;
            if (Intrinsics.areEqual(chatUiCopy.getSharedDraft(), draft)) {
                SharedDraft sharedDraftCopy$default2 = SharedDraft.copy$default(draft, null, chatUiCopy.getInput(), arrayList2, 1, null);
                chatUiCopy = chatUiCopy.copy((512 & 1) != 0 ? chatUiCopy.conversationId : null, (512 & 2) != 0 ? chatUiCopy.exchanges : null, (512 & 4) != 0 ? chatUiCopy.projectId : null, (512 & 8) != 0 ? chatUiCopy.blocked : null, (512 & 16) != 0 ? chatUiCopy.pip : null, (512 & 32) != 0 ? chatUiCopy.composer : null, (512 & 64) != 0 ? chatUiCopy.queued : null, (512 & 128) != 0 ? chatUiCopy.deskTasks : null, (512 & 256) != 0 ? chatUiCopy.takeoverStage : null, (512 & 512) != 0 ? chatUiCopy.attachEnabled : false, (512 & 1024) != 0 ? chatUiCopy.input : null, (512 & 2048) != 0 ? chatUiCopy.attachments : null, (512 & 4096) != 0 ? chatUiCopy.importing : false, (512 & 8192) != 0 ? chatUiCopy.rejectedAttachments : null, (512 & 16384) != 0 ? chatUiCopy.overLimit : 0, (512 & 32768) != 0 ? chatUiCopy.sharedDraft : (StringsKt.isBlank(sharedDraftCopy$default2.getText()) && sharedDraftCopy$default2.getAttachments().isEmpty()) ? null : sharedDraftCopy$default2, (512 & 65536) != 0 ? chatUiCopy.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUiCopy.quote : null);
            }
        } while (!mutableStateFlow.compareAndSet(value, chatUiCopy));
    }

    public final void removeAttachment(String uri) {
        ChatUi value;
        ChatUi chatUi;
        ArrayList arrayList;
        List<SharedDraftAttachment> attachments;
        Intrinsics.checkNotNullParameter(uri, "uri");
        SharedDraft sharedDraft = this._ui.getValue().getSharedDraft();
        SharedDraftAttachment sharedDraftAttachment = null;
        Object obj = null;
        sharedDraftAttachment = null;
        if (sharedDraft != null && (attachments = sharedDraft.getAttachments()) != null) {
            for (Object obj2 : attachments) {
                if (Intrinsics.areEqual(this.session.attachmentUri((SharedDraftAttachment) obj2), uri)) {
                    obj = obj2;
                    break;
                }
            }
            sharedDraftAttachment = (SharedDraftAttachment) obj;
        }
        if (sharedDraft != null && sharedDraftAttachment != null) {
            removeSharedAttachment(sharedDraft, sharedDraftAttachment);
        }
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        do {
            value = mutableStateFlow.getValue();
            chatUi = value;
            List<PendingAttachment> attachments2 = chatUi.getAttachments();
            arrayList = new ArrayList();
            for (Object obj3 : attachments2) {
                if (!Intrinsics.areEqual(((PendingAttachment) obj3).getUri(), uri)) {
                    arrayList.add(obj3);
                }
            }
        } while (!mutableStateFlow.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : arrayList, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
        this.session.releaseUnusedLibraryCopies();
    }

    public final void dismissRejected() {
        ChatUi value;
        ChatUi chatUi;
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        do {
            value = mutableStateFlow.getValue();
            chatUi = value;
        } while (!mutableStateFlow.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : CollectionsKt.emptyList(), (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
    }
}
