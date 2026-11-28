package com.wangzan101.mika.chat.ui;

import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.learn.memory.MemoryItem;
import com.wangzan101.mika.core.learn.memory.MemoryNote;
import com.wangzan101.mika.core.learn.skills.SkillNote;
import com.wangzan101.mika.memory.RunNotes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: ChatNoteOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00170\u00142\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\u0014J\u000e\u0010!\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\"J\u0016\u0010#\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\"J\u0016\u0010$\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\"J*\u0010%\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00172\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0'H\u0082@¢\u0006\u0002\u0010)R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatNoteOps;", "", "vm", "Lcom/wangzan101/mika/chat/ui/ChatViewModel;", "session", "Lcom/wangzan101/mika/chat/ui/ChatSession;", "<init>", "(Lcom/wangzan101/mika/chat/ui/ChatViewModel;Lcom/wangzan101/mika/chat/ui/ChatSession;)V", "_ui", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/chat/ui/ChatUi;", "ui", "Lkotlinx/coroutines/flow/StateFlow;", "getUi", "()Lkotlinx/coroutines/flow/StateFlow;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "learning", "Lcom/wangzan101/mika/chat/ui/LearningActions;", "memoryItems", "", "Lcom/wangzan101/mika/core/learn/memory/MemoryItem;", "noteText", "", AppsAfterTask.KEY_NOTE, "Lcom/wangzan101/mika/core/learn/memory/MemoryNote;", "undoNote", "", "runId", "approveNote", "rejectNote", "usedMemoryTexts", "ids", "viewSkill", "Lcom/wangzan101/mika/core/learn/skills/SkillNote;", "restoreSkill", "deleteSkill", "editNotes", "change", "Lkotlin/Function1;", "Lcom/wangzan101/mika/chat/ui/Exchange;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatNoteOps {
    public static final int $stable = 8;
    private final MutableStateFlow<ChatUi> _ui;
    private final LearningActions learning;
    private final StateFlow<List<MemoryItem>> memoryItems;
    private final CoroutineScope scope;
    private final ChatSession session;
    private final ChatViewModel vm;

    public ChatNoteOps(ChatViewModel vm, ChatSession session) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(session, "session");
        this.vm = vm;
        this.session = session;
        this._ui = session.get_ui();
        this.scope = vm.getScope();
        this.learning = vm.getLearning();
        this.memoryItems = vm.getMemoryItems$app_release();
    }

    private final StateFlow<ChatUi> getUi() {
        return this.vm.getUi();
    }

    public final String noteText(MemoryNote note) {
        Object next;
        Intrinsics.checkNotNullParameter(note, "note");
        Iterator<T> it = this.memoryItems.getValue().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((MemoryItem) next).getId(), note.getMemoryId())) {
                return note.text((MemoryItem) next);
            }
        }
        next = null;
        return note.text((MemoryItem) next);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatNoteOps$undoNote$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatNoteOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatNoteOps$undoNote$1", f = "ChatNoteOps.kt", i = {}, l = {24, 25}, m = "invokeSuspend", n = {}, s = {})
    static final class C12051 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MemoryNote $note;
        final /* synthetic */ String $runId;
        final /* synthetic */ String $token;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12051(String str, String str2, MemoryNote memoryNote, Continuation<? super C12051> continuation) {
            super(2, continuation);
            this.$token = str;
            this.$runId = str2;
            this.$note = memoryNote;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatNoteOps.this.new C12051(this.$token, this.$runId, this.$note, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12051) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0055 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final boolean zBooleanValue;
            ChatNoteOps chatNoteOps;
            String str;
            final MemoryNote memoryNote;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LearningActions learningActions = ChatNoteOps.this.learning;
                if (learningActions != null) {
                    this.label = 1;
                    obj = learningActions.undo(this.$token, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    zBooleanValue = false;
                }
                chatNoteOps = ChatNoteOps.this;
                str = this.$runId;
                memoryNote = this.$note;
                this.label = 2;
                if (chatNoteOps.editNotes(str, new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatNoteOps$undoNote$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ChatNoteOps.C12051.invokeSuspend$lambda$1(zBooleanValue, memoryNote, (Exchange) obj2);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            zBooleanValue = ((Boolean) obj).booleanValue();
            chatNoteOps = ChatNoteOps.this;
            str = this.$runId;
            memoryNote = this.$note;
            this.label = 2;
            if (chatNoteOps.editNotes(str, new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatNoteOps$undoNote$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ChatNoteOps.C12051.invokeSuspend$lambda$1(zBooleanValue, memoryNote, (Exchange) obj2);
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Exchange invokeSuspend$lambda$1(boolean z, MemoryNote memoryNote, Exchange exchange) {
            ArrayList arrayListMinus;
            List<MemoryNote> memoryNotes = exchange.getMemoryNotes();
            if (z) {
                arrayListMinus = CollectionsKt.minus(memoryNotes, memoryNote);
            } else {
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(memoryNotes, 10));
                for (MemoryNote memoryNoteCopy$default : memoryNotes) {
                    if (Intrinsics.areEqual(memoryNoteCopy$default, memoryNote)) {
                        memoryNoteCopy$default = MemoryNote.copy$default(memoryNoteCopy$default, null, null, null, null, 11, null);
                    }
                    arrayList.add(memoryNoteCopy$default);
                }
                arrayListMinus = arrayList;
            }
            return exchange.copy((268402687 & 1) != 0 ? exchange.goal : null, (268402687 & 2) != 0 ? exchange.steps : null, (268402687 & 4) != 0 ? exchange.status : null, (268402687 & 8) != 0 ? exchange.live : false, (268402687 & 16) != 0 ? exchange.runId : null, (268402687 & 32) != 0 ? exchange.waitingForModel : false, (268402687 & 64) != 0 ? exchange.draft : null, (268402687 & 128) != 0 ? exchange.memoryNotes : arrayListMinus, (268402687 & 256) != 0 ? exchange.usedMemory : null, (268402687 & 512) != 0 ? exchange.skillNotes : null, (268402687 & 1024) != 0 ? exchange.files : null, (268402687 & 2048) != 0 ? exchange.audios : null, (268402687 & 4096) != 0 ? exchange.photos : null, (268402687 & 8192) != 0 ? exchange.startedAt : 0L, (268402687 & 16384) != 0 ? exchange.elapsedMs : null, (32768 & 268402687) != 0 ? exchange.activities : null, (268402687 & 65536) != 0 ? exchange.notes : null, (268402687 & 131072) != 0 ? exchange.line : null, (268402687 & 262144) != 0 ? exchange.steers : null, (268402687 & 524288) != 0 ? exchange.keptPage : null, (268402687 & 1048576) != 0 ? exchange.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchange.stepActions : null, (268402687 & 4194304) != 0 ? exchange.goals : null, (268402687 & 8388608) != 0 ? exchange.deskReply : null, (268402687 & 16777216) != 0 ? exchange.deskTasks : null, (268402687 & 33554432) != 0 ? exchange.deskTool : null, (268402687 & 67108864) != 0 ? exchange.callId : null, (268402687 & 134217728) != 0 ? exchange.atMs : null);
        }
    }

    public final void undoNote(String runId, MemoryNote note) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(note, "note");
        String undoToken = note.getUndoToken();
        if (undoToken == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C12051(undoToken, runId, note, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatNoteOps$approveNote$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatNoteOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatNoteOps$approveNote$1", f = "ChatNoteOps.kt", i = {}, l = {33, 34}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ MemoryNote $note;
        final /* synthetic */ String $runId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, String str2, MemoryNote memoryNote, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$runId = str2;
            this.$note = memoryNote;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatNoteOps.this.new AnonymousClass1(this.$id, this.$runId, this.$note, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x004f A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ChatNoteOps chatNoteOps;
            String str;
            final MemoryNote memoryNote;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LearningActions learningActions = ChatNoteOps.this.learning;
                if (learningActions != null) {
                    this.label = 1;
                    obj = learningActions.approve(this.$id, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                chatNoteOps = ChatNoteOps.this;
                str = this.$runId;
                memoryNote = this.$note;
                this.label = 2;
                if (chatNoteOps.editNotes(str, new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatNoteOps$approveNote$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ChatNoteOps.AnonymousClass1.invokeSuspend$lambda$0(memoryNote, (Exchange) obj2);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            chatNoteOps = ChatNoteOps.this;
            str = this.$runId;
            memoryNote = this.$note;
            this.label = 2;
            if (chatNoteOps.editNotes(str, new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatNoteOps$approveNote$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ChatNoteOps.AnonymousClass1.invokeSuspend$lambda$0(memoryNote, (Exchange) obj2);
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Exchange invokeSuspend$lambda$0(MemoryNote memoryNote, Exchange exchange) {
            return exchange.copy((268402687 & 1) != 0 ? exchange.goal : null, (268402687 & 2) != 0 ? exchange.steps : null, (268402687 & 4) != 0 ? exchange.status : null, (268402687 & 8) != 0 ? exchange.live : false, (268402687 & 16) != 0 ? exchange.runId : null, (268402687 & 32) != 0 ? exchange.waitingForModel : false, (268402687 & 64) != 0 ? exchange.draft : null, (268402687 & 128) != 0 ? exchange.memoryNotes : CollectionsKt.minus(exchange.getMemoryNotes(), memoryNote), (268402687 & 256) != 0 ? exchange.usedMemory : null, (268402687 & 512) != 0 ? exchange.skillNotes : null, (268402687 & 1024) != 0 ? exchange.files : null, (268402687 & 2048) != 0 ? exchange.audios : null, (268402687 & 4096) != 0 ? exchange.photos : null, (268402687 & 8192) != 0 ? exchange.startedAt : 0L, (268402687 & 16384) != 0 ? exchange.elapsedMs : null, (32768 & 268402687) != 0 ? exchange.activities : null, (268402687 & 65536) != 0 ? exchange.notes : null, (268402687 & 131072) != 0 ? exchange.line : null, (268402687 & 262144) != 0 ? exchange.steers : null, (268402687 & 524288) != 0 ? exchange.keptPage : null, (268402687 & 1048576) != 0 ? exchange.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchange.stepActions : null, (268402687 & 4194304) != 0 ? exchange.goals : null, (268402687 & 8388608) != 0 ? exchange.deskReply : null, (268402687 & 16777216) != 0 ? exchange.deskTasks : null, (268402687 & 33554432) != 0 ? exchange.deskTool : null, (268402687 & 67108864) != 0 ? exchange.callId : null, (268402687 & 134217728) != 0 ? exchange.atMs : null);
        }
    }

    public final void approveNote(String runId, MemoryNote note) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(note, "note");
        String pendingId = note.getPendingId();
        if (pendingId == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(pendingId, runId, note, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatNoteOps$rejectNote$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatNoteOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatNoteOps$rejectNote$1", f = "ChatNoteOps.kt", i = {}, l = {41, MotionEventCompat.AXIS_GENERIC_11, MotionEventCompat.AXIS_GENERIC_12}, m = "invokeSuspend", n = {}, s = {})
    static final class C12031 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MemoryNote $note;
        final /* synthetic */ String $runId;
        int label;
        final /* synthetic */ ChatNoteOps this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12031(MemoryNote memoryNote, ChatNoteOps chatNoteOps, String str, Continuation<? super C12031> continuation) {
            super(2, continuation);
            this.$note = memoryNote;
            this.this$0 = chatNoteOps;
            this.$runId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12031(this.$note, this.this$0, this.$runId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12031) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0048  */
        /* JADX WARN: Code duplicated, block: B:23:0x004d  */
        /* JADX WARN: Code duplicated, block: B:31:0x0068 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:35:0x0081 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Boolean bool;
            boolean zBooleanValue;
            String pendingId;
            LearningActions learningActions;
            ChatNoteOps chatNoteOps;
            String str;
            final MemoryNote memoryNote;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String undoToken = this.$note.getUndoToken();
                if (undoToken == null) {
                    zBooleanValue = false;
                } else {
                    LearningActions learningActions2 = this.this$0.learning;
                    if (learningActions2 != null) {
                        this.label = 1;
                        obj = learningActions2.undo(undoToken, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        bool = null;
                    }
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                }
                if (!zBooleanValue && (pendingId = this.$note.getPendingId()) != null && (learningActions = this.this$0.learning) != null) {
                    this.label = 2;
                    obj = learningActions.forget(pendingId, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                chatNoteOps = this.this$0;
                str = this.$runId;
                memoryNote = this.$note;
                this.label = 3;
                if (chatNoteOps.editNotes(str, new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatNoteOps$rejectNote$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ChatNoteOps.C12031.invokeSuspend$lambda$2(memoryNote, (Exchange) obj2);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                ResultKt.throwOnFailure(obj);
                chatNoteOps = this.this$0;
                str = this.$runId;
                memoryNote = this.$note;
                this.label = 3;
                if (chatNoteOps.editNotes(str, new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatNoteOps$rejectNote$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ChatNoteOps.C12031.invokeSuspend$lambda$2(memoryNote, (Exchange) obj2);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            bool = (Boolean) obj;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (!zBooleanValue) {
                this.label = 2;
                obj = learningActions.forget(pendingId, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            chatNoteOps = this.this$0;
            str = this.$runId;
            memoryNote = this.$note;
            this.label = 3;
            if (chatNoteOps.editNotes(str, new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatNoteOps$rejectNote$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ChatNoteOps.C12031.invokeSuspend$lambda$2(memoryNote, (Exchange) obj2);
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Exchange invokeSuspend$lambda$2(MemoryNote memoryNote, Exchange exchange) {
            return exchange.copy((268402687 & 1) != 0 ? exchange.goal : null, (268402687 & 2) != 0 ? exchange.steps : null, (268402687 & 4) != 0 ? exchange.status : null, (268402687 & 8) != 0 ? exchange.live : false, (268402687 & 16) != 0 ? exchange.runId : null, (268402687 & 32) != 0 ? exchange.waitingForModel : false, (268402687 & 64) != 0 ? exchange.draft : null, (268402687 & 128) != 0 ? exchange.memoryNotes : CollectionsKt.minus(exchange.getMemoryNotes(), memoryNote), (268402687 & 256) != 0 ? exchange.usedMemory : null, (268402687 & 512) != 0 ? exchange.skillNotes : null, (268402687 & 1024) != 0 ? exchange.files : null, (268402687 & 2048) != 0 ? exchange.audios : null, (268402687 & 4096) != 0 ? exchange.photos : null, (268402687 & 8192) != 0 ? exchange.startedAt : 0L, (268402687 & 16384) != 0 ? exchange.elapsedMs : null, (32768 & 268402687) != 0 ? exchange.activities : null, (268402687 & 65536) != 0 ? exchange.notes : null, (268402687 & 131072) != 0 ? exchange.line : null, (268402687 & 262144) != 0 ? exchange.steers : null, (268402687 & 524288) != 0 ? exchange.keptPage : null, (268402687 & 1048576) != 0 ? exchange.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchange.stepActions : null, (268402687 & 4194304) != 0 ? exchange.goals : null, (268402687 & 8388608) != 0 ? exchange.deskReply : null, (268402687 & 16777216) != 0 ? exchange.deskTasks : null, (268402687 & 33554432) != 0 ? exchange.deskTool : null, (268402687 & 67108864) != 0 ? exchange.callId : null, (268402687 & 134217728) != 0 ? exchange.atMs : null);
        }
    }

    public final void rejectNote(String runId, MemoryNote note) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(note, "note");
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C12031(note, this, runId, null), 3, null);
    }

    public final List<String> usedMemoryTexts(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        List<MemoryItem> value = this.memoryItems.getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(value, 10)), 16));
        for (Object obj : value) {
            linkedHashMap.put(((MemoryItem) obj).getId(), obj);
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = ids.iterator();
        while (it.hasNext()) {
            MemoryItem memoryItem = (MemoryItem) linkedHashMap.get((String) it.next());
            String content = memoryItem != null ? memoryItem.getContent() : null;
            if (content != null) {
                arrayList.add(content);
            }
        }
        return arrayList;
    }

    public final void viewSkill(SkillNote note) {
        LearningActions learningActions;
        Intrinsics.checkNotNullParameter(note, "note");
        String draftId = note.getDraftId();
        if (draftId == null || (learningActions = this.learning) == null) {
            return;
        }
        learningActions.viewSkill(draftId);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatNoteOps$restoreSkill$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatNoteOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatNoteOps$restoreSkill$1", f = "ChatNoteOps.kt", i = {}, l = {58, 59}, m = "invokeSuspend", n = {}, s = {})
    static final class C12041 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $name;
        final /* synthetic */ SkillNote $note;
        final /* synthetic */ String $runId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12041(String str, String str2, SkillNote skillNote, Continuation<? super C12041> continuation) {
            super(2, continuation);
            this.$name = str;
            this.$runId = str2;
            this.$note = skillNote;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatNoteOps.this.new C12041(this.$name, this.$runId, this.$note, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12041) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LearningActions learningActions = ChatNoteOps.this.learning;
                if (learningActions != null) {
                    this.label = 1;
                    if (learningActions.restoreSkill(this.$name, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ChatNoteOps chatNoteOps = ChatNoteOps.this;
            String str = this.$runId;
            final SkillNote skillNote = this.$note;
            this.label = 2;
            if (chatNoteOps.editNotes(str, new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatNoteOps$restoreSkill$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ChatNoteOps.C12041.invokeSuspend$lambda$0(skillNote, (Exchange) obj2);
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Exchange invokeSuspend$lambda$0(SkillNote skillNote, Exchange exchange) {
            return exchange.copy((268402687 & 1) != 0 ? exchange.goal : null, (268402687 & 2) != 0 ? exchange.steps : null, (268402687 & 4) != 0 ? exchange.status : null, (268402687 & 8) != 0 ? exchange.live : false, (268402687 & 16) != 0 ? exchange.runId : null, (268402687 & 32) != 0 ? exchange.waitingForModel : false, (268402687 & 64) != 0 ? exchange.draft : null, (268402687 & 128) != 0 ? exchange.memoryNotes : null, (268402687 & 256) != 0 ? exchange.usedMemory : null, (268402687 & 512) != 0 ? exchange.skillNotes : CollectionsKt.minus(exchange.getSkillNotes(), skillNote), (268402687 & 1024) != 0 ? exchange.files : null, (268402687 & 2048) != 0 ? exchange.audios : null, (268402687 & 4096) != 0 ? exchange.photos : null, (268402687 & 8192) != 0 ? exchange.startedAt : 0L, (268402687 & 16384) != 0 ? exchange.elapsedMs : null, (32768 & 268402687) != 0 ? exchange.activities : null, (268402687 & 65536) != 0 ? exchange.notes : null, (268402687 & 131072) != 0 ? exchange.line : null, (268402687 & 262144) != 0 ? exchange.steers : null, (268402687 & 524288) != 0 ? exchange.keptPage : null, (268402687 & 1048576) != 0 ? exchange.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchange.stepActions : null, (268402687 & 4194304) != 0 ? exchange.goals : null, (268402687 & 8388608) != 0 ? exchange.deskReply : null, (268402687 & 16777216) != 0 ? exchange.deskTasks : null, (268402687 & 33554432) != 0 ? exchange.deskTool : null, (268402687 & 67108864) != 0 ? exchange.callId : null, (268402687 & 134217728) != 0 ? exchange.atMs : null);
        }
    }

    public final void restoreSkill(String runId, SkillNote note) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(note, "note");
        String suspended = note.getSuspended();
        if (suspended == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C12041(suspended, runId, note, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatNoteOps$deleteSkill$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatNoteOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatNoteOps$deleteSkill$1", f = "ChatNoteOps.kt", i = {}, l = {66, 67}, m = "invokeSuspend", n = {}, s = {})
    static final class C12021 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $name;
        final /* synthetic */ SkillNote $note;
        final /* synthetic */ String $runId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12021(String str, String str2, SkillNote skillNote, Continuation<? super C12021> continuation) {
            super(2, continuation);
            this.$name = str;
            this.$runId = str2;
            this.$note = skillNote;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatNoteOps.this.new C12021(this.$name, this.$runId, this.$note, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12021) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LearningActions learningActions = ChatNoteOps.this.learning;
                if (learningActions != null) {
                    this.label = 1;
                    if (learningActions.deleteSkill(this.$name, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ChatNoteOps chatNoteOps = ChatNoteOps.this;
            String str = this.$runId;
            final SkillNote skillNote = this.$note;
            this.label = 2;
            if (chatNoteOps.editNotes(str, new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatNoteOps$deleteSkill$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ChatNoteOps.C12021.invokeSuspend$lambda$0(skillNote, (Exchange) obj2);
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Exchange invokeSuspend$lambda$0(SkillNote skillNote, Exchange exchange) {
            return exchange.copy((268402687 & 1) != 0 ? exchange.goal : null, (268402687 & 2) != 0 ? exchange.steps : null, (268402687 & 4) != 0 ? exchange.status : null, (268402687 & 8) != 0 ? exchange.live : false, (268402687 & 16) != 0 ? exchange.runId : null, (268402687 & 32) != 0 ? exchange.waitingForModel : false, (268402687 & 64) != 0 ? exchange.draft : null, (268402687 & 128) != 0 ? exchange.memoryNotes : null, (268402687 & 256) != 0 ? exchange.usedMemory : null, (268402687 & 512) != 0 ? exchange.skillNotes : CollectionsKt.minus(exchange.getSkillNotes(), skillNote), (268402687 & 1024) != 0 ? exchange.files : null, (268402687 & 2048) != 0 ? exchange.audios : null, (268402687 & 4096) != 0 ? exchange.photos : null, (268402687 & 8192) != 0 ? exchange.startedAt : 0L, (268402687 & 16384) != 0 ? exchange.elapsedMs : null, (32768 & 268402687) != 0 ? exchange.activities : null, (268402687 & 65536) != 0 ? exchange.notes : null, (268402687 & 131072) != 0 ? exchange.line : null, (268402687 & 262144) != 0 ? exchange.steers : null, (268402687 & 524288) != 0 ? exchange.keptPage : null, (268402687 & 1048576) != 0 ? exchange.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchange.stepActions : null, (268402687 & 4194304) != 0 ? exchange.goals : null, (268402687 & 8388608) != 0 ? exchange.deskReply : null, (268402687 & 16777216) != 0 ? exchange.deskTasks : null, (268402687 & 33554432) != 0 ? exchange.deskTool : null, (268402687 & 67108864) != 0 ? exchange.callId : null, (268402687 & 134217728) != 0 ? exchange.atMs : null);
        }
    }

    public final void deleteSkill(String runId, SkillNote note) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(note, "note");
        String suspended = note.getSuspended();
        if (suspended == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C12021(suspended, runId, note, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object editNotes(String str, Function1<? super Exchange, Exchange> function1, Continuation<? super Unit> continuation) {
        ChatUi value;
        ChatUi chatUi;
        ArrayList arrayList;
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        Exchange exchangeInvoke = null;
        do {
            value = mutableStateFlow.getValue();
            chatUi = value;
            List<Exchange> exchanges = chatUi.getExchanges();
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(exchanges, 10));
            for (Exchange exchange : exchanges) {
                if (Intrinsics.areEqual(exchange.getRunId(), str)) {
                    exchangeInvoke = function1.invoke(exchange);
                    exchange = exchangeInvoke;
                }
                arrayList.add(exchange);
            }
        } while (!mutableStateFlow.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : arrayList, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
        if (exchangeInvoke == null) {
            return Unit.INSTANCE;
        }
        String conversationId = this._ui.getValue().getConversationId();
        if (conversationId == null) {
            return Unit.INSTANCE;
        }
        LearningActions learningActions = this.learning;
        if (learningActions == null) {
            return Unit.INSTANCE;
        }
        Object objSave = learningActions.save(new RunNotes(conversationId, str, exchangeInvoke.getMemoryNotes(), exchangeInvoke.getUsedMemory(), exchangeInvoke.getSkillNotes()), continuation);
        return objSave == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSave : Unit.INSTANCE;
    }
}
