package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.sandbox.AttachmentFailure;
import com.wangzan101.mika.cap.sandbox.AttachmentFailureReason;
import com.wangzan101.mika.chat.BranchCopyResult;
import com.wangzan101.mika.chat.BranchOrigin;
import com.wangzan101.mika.chat.BranchWorkspace;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.RetryAttachmentResult;
import com.wangzan101.mika.chat.RetryAttachmentStatus;
import com.wangzan101.mika.core.agent.AttachedPage;
import com.wangzan101.mika.core.agent.AttachmentLines;
import com.wangzan101.mika.core.agent.QuoteMessage;
import com.wangzan101.mika.core.screen.user.UserScreenMessage;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.plugin.PluginErrors;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: ChatBranchOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\"\u001a\u00020#H\u0002J\u0015\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020\u000e¢\u0006\u0002\u0010'J\u0015\u0010(\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020\u000e¢\u0006\u0002\u0010'J\u0006\u0010)\u001a\u00020*J\u0018\u0010+\u001a\u0004\u0018\u00010\u000e2\u0006\u0010,\u001a\u00020%H\u0086@¢\u0006\u0002\u0010-J\u0018\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u00020%H\u0086@¢\u0006\u0002\u0010-Jt\u00101\u001a\u0004\u0018\u00010\u000e2\u0006\u00100\u001a\u00020%2\u0006\u00102\u001a\u00020#2$\u00103\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u0002050\u0018\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#042\u0010\b\u0002\u00106\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00182\u001a\b\u0002\u00107\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002080\u0018\u0012\u0004\u0012\u00020*0\u001fH\u0082@¢\u0006\u0002\u00109R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00180\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatBranchOps;", "", "vm", "Lcom/wangzan101/mika/chat/ui/ChatViewModel;", "session", "Lcom/wangzan101/mika/chat/ui/ChatSession;", "<init>", "(Lcom/wangzan101/mika/chat/ui/ChatViewModel;Lcom/wangzan101/mika/chat/ui/ChatSession;)V", "_ui", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/chat/ui/ChatUi;", "deleted", "Lkotlinx/coroutines/flow/StateFlow;", "", "", "getDeleted", "()Lkotlinx/coroutines/flow/StateFlow;", "deleting", "", "_branchCopy", "Lcom/wangzan101/mika/chat/BranchCopyResult;", "store", "Lcom/wangzan101/mika/chat/ConversationStore;", "activeConversations", "", "clock", "Lkotlin/Function0;", "", "branchWorkspace", "Lcom/wangzan101/mika/chat/BranchWorkspace;", "branchTitle", "Lkotlin/Function1;", PluginErrors.IO, "Lkotlin/coroutines/CoroutineContext;", "branchBlocked", "", "branchTurn", "", "key", "(Ljava/lang/String;)Ljava/lang/Integer;", "retryTurn", "clearBranchCopy", "", "branchFrom", "throughTurn", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "branchBefore", "Lcom/wangzan101/mika/chat/ui/BranchRetry;", "turn", "branchInto", "afterTurn", "allowed", "Lkotlin/Function3;", "Lcom/wangzan101/mika/chat/ui/Exchange;", "retryPaths", "onRetryCopied", "Lcom/wangzan101/mika/chat/RetryAttachmentResult;", "(IZLkotlin/jvm/functions/Function3;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatBranchOps {
    public static final int $stable = 8;
    private final MutableStateFlow<BranchCopyResult> _branchCopy;
    private final MutableStateFlow<ChatUi> _ui;
    private final StateFlow<List<String>> activeConversations;
    private final Function1<String, String> branchTitle;
    private final BranchWorkspace branchWorkspace;
    private final Function0<Long> clock;
    private final Set<String> deleting;
    private final CoroutineContext io;
    private final ChatSession session;
    private final ConversationStore store;
    private final ChatViewModel vm;

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatBranchOps$branchBefore$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatBranchOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatBranchOps", f = "ChatBranchOps.kt", i = {0, 0, 0}, l = {68}, m = "branchBefore", n = {"raw", "paths", "copied"}, s = {"L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return ChatBranchOps.this.branchBefore(0, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatBranchOps$branchInto$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatBranchOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatBranchOps", f = "ChatBranchOps.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3}, l = {102, 105, 113, 117}, m = "branchInto", n = {"retryPaths", "onRetryCopied", "ui", "sourceId", "targetId", "turn", "afterTurn", "retryPaths", "onRetryCopied", "sourceId", "targetId", "retryPaths", "onRetryCopied", "sourceId", "targetId", "failed", "sourceId", "targetId"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1"})
    static final class C11931 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C11931(Continuation<? super C11931> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatBranchOps.this.branchInto(0, false, null, null, null, this);
        }
    }

    public ChatBranchOps(ChatViewModel vm, ChatSession session) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(session, "session");
        this.vm = vm;
        this.session = session;
        this._ui = session.get_ui();
        this.deleting = session.getDeleting();
        this._branchCopy = session.get_branchCopy();
        this.store = vm.getStore();
        this.activeConversations = vm.getActiveConversations$app_release();
        this.clock = vm.getClock$app_release();
        this.branchWorkspace = vm.getBranchWorkspace();
        this.branchTitle = vm.getBranchTitle$app_release();
        this.io = vm.getIo();
    }

    private final StateFlow<Set<String>> getDeleted() {
        return this.vm.getDeleted();
    }

    private final boolean branchBlocked() {
        String conversationId = this._ui.getValue().getConversationId();
        return conversationId == null || this.activeConversations.getValue().contains(conversationId) || getDeleted().getValue().contains(conversationId) || this.deleting.contains(conversationId) || this.session.busy();
    }

    public final Integer branchTurn(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ChatBranchKt.branchableTurn(this._ui.getValue().getExchanges(), key, branchBlocked());
    }

    public final Integer retryTurn(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ChatBranchKt.retryableTurn(this._ui.getValue().getExchanges(), key, branchBlocked());
    }

    public final void clearBranchCopy() {
        this._branchCopy.setValue(null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatBranchOps$branchFrom$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChatBranchOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function3<List<? extends Exchange>, Integer, Boolean, Boolean> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(3, ChatBranchKt.class, "canBranchAt", "canBranchAt(Ljava/util/List;IZ)Z", 1);
        }

        public final Boolean invoke(List<Exchange> p0, int i, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return Boolean.valueOf(ChatBranchKt.canBranchAt(p0, i, z));
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Boolean invoke(List<? extends Exchange> list, Integer num, Boolean bool) {
            return invoke((List<Exchange>) list, num.intValue(), bool.booleanValue());
        }
    }

    public final Object branchFrom(int i, Continuation<? super String> continuation) {
        return branchInto$default(this, i, true, AnonymousClass2.INSTANCE, null, null, continuation, 24, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Type inference failed for: r2v17, types: [T, java.util.List] */
    public final Object branchBefore(int i, Continuation<? super BranchRetry> continuation) {
        AnonymousClass1 anonymousClass1;
        String str;
        List list;
        Ref.ObjectRef objectRef;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objBranchInto = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        boolean z = true;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objBranchInto);
            List<Exchange> exchanges = this._ui.getValue().getExchanges();
            Exchange exchange = (Exchange) CollectionsKt.getOrNull(exchanges, i);
            String goal = exchange != null ? exchange.getGoal() : null;
            if (goal == null) {
                goal = "";
            }
            str = goal;
            List listDistinct = CollectionsKt.distinct(branchBefore$attachmentPaths(str));
            List listTake = CollectionsKt.take(exchanges, RangesKt.coerceAtLeast(i, 0));
            ArrayList arrayList = new ArrayList();
            Iterator it = listTake.iterator();
            while (it.hasNext()) {
                CollectionsKt.addAll(arrayList, branchBefore$attachmentPaths(((Exchange) it.next()).getGoal()));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!listDistinct.contains((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            List listDistinct2 = CollectionsKt.distinct(arrayList2);
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = CollectionsKt.emptyList();
            Function3<? super List<Exchange>, ? super Integer, ? super Boolean, Boolean> function3 = ChatBranchOps$branchBefore$targetId$1.INSTANCE;
            List<String> listPlus = CollectionsKt.plus((Collection) listDistinct, (Iterable) listDistinct2);
            Function1<? super List<RetryAttachmentResult>, Unit> function1 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatBranchOps$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ChatBranchOps.branchBefore$lambda$3(objectRef2, (List) obj2);
                }
            };
            anonymousClass2.L$0 = str;
            anonymousClass2.L$1 = listDistinct;
            anonymousClass2.L$2 = objectRef2;
            anonymousClass2.label = 1;
            objBranchInto = branchInto(i, false, function3, listPlus, function1, anonymousClass2);
            if (objBranchInto == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = listDistinct;
            objectRef = objectRef2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) anonymousClass2.L$2;
            list = (List) anonymousClass2.L$1;
            String str2 = (String) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objBranchInto);
            str = str2;
        }
        final String str3 = (String) objBranchInto;
        if (str3 == null) {
            return null;
        }
        List listTake2 = CollectionsKt.take((Iterable) objectRef.element, list.size());
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listTake2) {
            RetryAttachmentResult retryAttachmentResult = (RetryAttachmentResult) obj2;
            if (retryAttachmentResult.getStatus() == RetryAttachmentStatus.COPIED && retryAttachmentResult.getSizeBytes() != null) {
                arrayList3.add(obj2);
            }
        }
        ArrayList<RetryAttachmentResult> arrayList4 = arrayList3;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
        for (RetryAttachmentResult retryAttachmentResult2 : arrayList4) {
            String str4 = "workspace:" + str3 + ":" + retryAttachmentResult2.getPath();
            String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(retryAttachmentResult2.getPath(), IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
            Long sizeBytes = retryAttachmentResult2.getSizeBytes();
            Intrinsics.checkNotNull(sizeBytes);
            arrayList5.add(new PendingAttachment(str4, strSubstringAfterLast$default, sizeBytes.longValue(), false, str3, retryAttachmentResult2.getPath(), 8, null));
        }
        final List<PendingAttachment> listComponent1 = AttachTray.INSTANCE.add(CollectionsKt.emptyList(), arrayList5).component1();
        Iterable iterable = (Iterable) objectRef.element;
        ArrayList arrayList6 = new ArrayList();
        for (Object obj3 : iterable) {
            RetryAttachmentResult retryAttachmentResult3 = (RetryAttachmentResult) obj3;
            if (retryAttachmentResult3.getStatus() != RetryAttachmentStatus.COPIED || retryAttachmentResult3.getSizeBytes() == null) {
                arrayList6.add(obj3);
            }
        }
        ArrayList arrayList7 = arrayList6;
        List listDrop = CollectionsKt.drop(arrayList4, listComponent1.size());
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDrop, 10));
        Iterator it2 = listDrop.iterator();
        while (it2.hasNext()) {
            arrayList8.add(RetryAttachmentResult.copy$default((RetryAttachmentResult) it2.next(), null, RetryAttachmentStatus.OVER_LIMIT, null, 5, null));
        }
        final List listPlus2 = CollectionsKt.plus((Collection) arrayList7, (Iterable) arrayList8);
        final String strRetryText = ChatBranchKt.retryText(str);
        this.session.updateDraft(str3, new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatBranchOps$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj4) {
                return ChatBranchOps.branchBefore$lambda$9(strRetryText, listComponent1, this, str3, listPlus2, (ComposerDraft) obj4);
            }
        });
        boolean hasScreen = UserScreenMessage.INSTANCE.parse(AttachmentMessage.INSTANCE.parse(QuoteMessage.INSTANCE.words(AttachedPage.INSTANCE.words(str))).getWords()).getHasScreen();
        if (!hasScreen && listPlus2.isEmpty()) {
            z = false;
        }
        return new BranchRetry(str3, strRetryText, z, listPlus2, hasScreen);
    }

    private static final List<String> branchBefore$attachmentPaths(String str) {
        List<Pair<String, String>> files = AttachmentLines.INSTANCE.parse(QuoteMessage.INSTANCE.words(AttachedPage.INSTANCE.words(str))).getFiles();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(files, 10));
        Iterator<T> it = files.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Pair) it.next()).getFirst());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit branchBefore$lambda$3(Ref.ObjectRef objectRef, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        objectRef.element = it;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ComposerDraft branchBefore$lambda$9(String str, List list, ChatBranchOps chatBranchOps, String str2, List list2, ComposerDraft it) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(chatBranchOps._ui.getValue().getConversationId(), str2)) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            List list3 = list2;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList.add(new AttachmentFailure(StringsKt.substringAfterLast$default(((RetryAttachmentResult) it2.next()).getPath(), IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null), AttachmentFailureReason.IO_ERROR));
            }
            listEmptyList = arrayList;
        }
        return it.copy((247 & 1) != 0 ? it.input : str, (247 & 2) != 0 ? it.attachments : list, (247 & 4) != 0 ? it.quote : null, (247 & 8) != 0 ? it.sharedDraft : null, (247 & 16) != 0 ? it.importing : false, (247 & 32) != 0 ? it.rejected : listEmptyList, (247 & 64) != 0 ? it.overLimit : 0, (247 & 128) != 0 ? it.projectId : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:103:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:110:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:46:0x013a  */
    /* JADX WARN: Code duplicated, block: B:48:0x014c  */
    /* JADX WARN: Code duplicated, block: B:56:0x01b8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:77:0x0231  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:86:0x025d A[LOOP:0: B:84:0x0257->B:86:0x025d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:90:0x0274  */
    /* JADX WARN: Code duplicated, block: B:96:0x0280 A[Catch: CancellationException -> 0x0051, Exception -> 0x02ab, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x0051, blocks: (B:15:0x0045, B:100:0x029e, B:94:0x027c, B:96:0x0280), top: B:119:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0299 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:99:0x029a  */
    public final Object branchInto(int i, boolean z, Function3<? super List<Exchange>, ? super Integer, ? super Boolean, Boolean> function3, List<String> list, Function1<? super List<RetryAttachmentResult>, Unit> function1, Continuation<? super String> continuation) {
        C11931 c11931;
        ChatUi chatUi;
        int i2;
        String str;
        Function1<? super List<RetryAttachmentResult>, Unit> function2;
        boolean z2;
        List<String> list2;
        String str2;
        String strTitle;
        Function1<? super List<RetryAttachmentResult>, Unit> function4;
        BranchCopyResult branchCopyResult;
        String str3;
        String str4;
        List<String> list3;
        MutableStateFlow<BranchCopyResult> mutableStateFlow;
        MutableStateFlow<BranchCopyResult> mutableStateFlow2;
        String str5;
        String str6;
        BranchWorkspace branchWorkspace;
        BranchCopyResult branchCopyResult2;
        Object objCopyInbox$default;
        MutableStateFlow<BranchCopyResult> mutableStateFlow3;
        MutableStateFlow<BranchCopyResult> mutableStateFlow4;
        ArrayList arrayList;
        List<String> list4;
        List<String> list5;
        String str7;
        String str8;
        Function1<? super List<RetryAttachmentResult>, Unit> function5;
        List list6;
        ArrayList arrayList2;
        Iterator it;
        if (continuation instanceof C11931) {
            c11931 = (C11931) continuation;
            if ((c11931.label & Integer.MIN_VALUE) != 0) {
                c11931.label -= Integer.MIN_VALUE;
            } else {
                c11931 = new C11931(continuation);
            }
        } else {
            c11931 = new C11931(continuation);
        }
        C11931 c11932 = c11931;
        Object objWithContext = c11932.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c11932.label;
        try {
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(objWithContext);
                    this.session.refreshParallel();
                    this._branchCopy.setValue(null);
                    ChatUi value = this._ui.getValue();
                    String conversationId = value.getConversationId();
                    if (conversationId == null || !function3.invoke(value.getExchanges(), Boxing.boxInt(i), Boxing.boxBoolean(branchBlocked())).booleanValue()) {
                        return null;
                    }
                    String strNewConversation = this.store.newConversation();
                    CoroutineContext coroutineContext = this.io;
                    ChatBranchOps$branchInto$base$1 chatBranchOps$branchInto$base$1 = new ChatBranchOps$branchInto$base$1(this, conversationId, null);
                    c11932.L$0 = list;
                    c11932.L$1 = function1;
                    c11932.L$2 = value;
                    c11932.L$3 = conversationId;
                    c11932.L$4 = strNewConversation;
                    c11932.I$0 = i;
                    c11932.Z$0 = z;
                    c11932.label = 1;
                    objWithContext = BuildersKt.withContext(coroutineContext, chatBranchOps$branchInto$base$1, c11932);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    chatUi = value;
                    i2 = i;
                    str = strNewConversation;
                    function2 = function1;
                    z2 = z;
                    list2 = list;
                    str2 = conversationId;
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 == 3) {
                                arrayList = (List) c11932.L$4;
                                str7 = (String) c11932.L$3;
                                str8 = (String) c11932.L$2;
                                function5 = (Function1) c11932.L$1;
                                list5 = (List) c11932.L$0;
                                try {
                                    ResultKt.throwOnFailure(objWithContext);
                                    list6 = (List) objWithContext;
                                    if (list6 == null) {
                                        str4 = str7;
                                        str3 = str8;
                                        function4 = function5;
                                        list2 = list5;
                                        list6 = arrayList;
                                        list5 = list2;
                                        str7 = str4;
                                        str8 = str3;
                                        function5 = function4;
                                    }
                                } catch (Exception unused) {
                                    list6 = arrayList;
                                }
                                List list7 = list6;
                                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list7, 10));
                                it = list7.iterator();
                                while (it.hasNext()) {
                                    arrayList2.add(((RetryAttachmentResult) it.next()).getPath());
                                }
                                if (!Intrinsics.areEqual(arrayList2, list5)) {
                                    list6 = arrayList;
                                }
                                function5.invoke(list6);
                                if (Intrinsics.areEqual(this._ui.getValue().getConversationId(), str8)) {
                                    this.vm.getChats().openConversation(str7);
                                }
                                return str7;
                            }
                            if (i3 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            MutableStateFlow<BranchCopyResult> mutableStateFlow5 = (MutableStateFlow) c11932.L$3;
                            mutableStateFlow2 = (MutableStateFlow) c11932.L$2;
                            str5 = (String) c11932.L$1;
                            str6 = (String) c11932.L$0;
                            try {
                                ResultKt.throwOnFailure(objWithContext);
                                str4 = str5;
                                mutableStateFlow3 = mutableStateFlow2;
                                mutableStateFlow4 = mutableStateFlow5;
                                branchCopyResult = null;
                                try {
                                    branchCopyResult2 = (BranchCopyResult) objWithContext;
                                    mutableStateFlow = mutableStateFlow4;
                                    str3 = str6;
                                    str7 = str4;
                                    str8 = str3;
                                } catch (Exception unused2) {
                                    mutableStateFlow2 = mutableStateFlow3;
                                    str5 = str4;
                                    branchCopyResult2 = branchCopyResult;
                                    mutableStateFlow = mutableStateFlow2;
                                    str7 = str5;
                                    str8 = str6;
                                }
                            } catch (Exception unused3) {
                                branchCopyResult = null;
                                branchCopyResult2 = branchCopyResult;
                                mutableStateFlow = mutableStateFlow2;
                                str7 = str5;
                                str8 = str6;
                                mutableStateFlow.setValue(branchCopyResult2);
                                if (Intrinsics.areEqual(this._ui.getValue().getConversationId(), str8)) {
                                    this.vm.getChats().openConversation(str7);
                                }
                                return str7;
                            }
                            mutableStateFlow.setValue(branchCopyResult2);
                            if (Intrinsics.areEqual(this._ui.getValue().getConversationId(), str8) && !branchBlocked()) {
                                this.vm.getChats().openConversation(str7);
                            }
                            return str7;
                        }
                        String str9 = (String) c11932.L$3;
                        String str10 = (String) c11932.L$2;
                        Function1<? super List<RetryAttachmentResult>, Unit> function6 = (Function1) c11932.L$1;
                        List<String> list8 = (List) c11932.L$0;
                        ResultKt.throwOnFailure(objWithContext);
                        str4 = str9;
                        str3 = str10;
                        function4 = function6;
                        list2 = list8;
                        branchCopyResult = null;
                        if (!((Boolean) objWithContext).booleanValue()) {
                            return branchCopyResult;
                        }
                        list3 = list2;
                        if (list3 == null && !list3.isEmpty()) {
                            List<String> list9 = list2;
                            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list9, 10));
                            Iterator<T> it2 = list9.iterator();
                            while (it2.hasNext()) {
                                arrayList3.add(new RetryAttachmentResult((String) it2.next(), RetryAttachmentStatus.FAILED, null, 4, null));
                            }
                            arrayList = arrayList3;
                            try {
                                BranchWorkspace branchWorkspace2 = this.branchWorkspace;
                                if (branchWorkspace2 != null) {
                                    c11932.L$0 = list2;
                                    c11932.L$1 = function4;
                                    c11932.L$2 = str3;
                                    c11932.L$3 = str4;
                                    c11932.L$4 = arrayList;
                                    c11932.label = 3;
                                    list4 = list2;
                                    try {
                                        Object objCopyInboxForRetry$default = BranchWorkspace.DefaultImpls.copyInboxForRetry$default(branchWorkspace2, str3, str4, list2, 0L, c11932, 8, null);
                                        if (objCopyInboxForRetry$default == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        list5 = list4;
                                        objWithContext = objCopyInboxForRetry$default;
                                        str7 = str4;
                                        str8 = str3;
                                        function5 = function4;
                                        list6 = (List) objWithContext;
                                        if (list6 == null) {
                                            str4 = str7;
                                            str3 = str8;
                                            function4 = function5;
                                            list2 = list5;
                                        }
                                        List list10 = list6;
                                        arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list10, 10));
                                        it = list10.iterator();
                                        while (it.hasNext()) {
                                            arrayList2.add(((RetryAttachmentResult) it.next()).getPath());
                                        }
                                        if (!Intrinsics.areEqual(arrayList2, list5)) {
                                            list6 = arrayList;
                                        }
                                        function5.invoke(list6);
                                        if (Intrinsics.areEqual(this._ui.getValue().getConversationId(), str8)) {
                                            this.vm.getChats().openConversation(str7);
                                        }
                                        return str7;
                                    } catch (Exception unused4) {
                                        list5 = list4;
                                        str7 = str4;
                                        str8 = str3;
                                        function5 = function4;
                                        list6 = arrayList;
                                    }
                                }
                                list6 = arrayList;
                                list5 = list2;
                                str7 = str4;
                                str8 = str3;
                                function5 = function4;
                            } catch (Exception unused5) {
                                list4 = list2;
                            }
                            List list11 = list6;
                            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list11, 10));
                            it = list11.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(((RetryAttachmentResult) it.next()).getPath());
                            }
                            if (!Intrinsics.areEqual(arrayList2, list5)) {
                                list6 = arrayList;
                            }
                            function5.invoke(list6);
                            if (Intrinsics.areEqual(this._ui.getValue().getConversationId(), str8)) {
                                this.vm.getChats().openConversation(str7);
                            }
                            return str7;
                        }
                        mutableStateFlow = this._branchCopy;
                        try {
                            branchWorkspace = this.branchWorkspace;
                            if (branchWorkspace != null) {
                                c11932.L$0 = str3;
                                c11932.L$1 = str4;
                                c11932.L$2 = mutableStateFlow;
                                c11932.L$3 = mutableStateFlow;
                                c11932.label = 4;
                                objCopyInbox$default = BranchWorkspace.DefaultImpls.copyInbox$default(branchWorkspace, str3, str4, 0L, c11932, 4, null);
                                if (objCopyInbox$default == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                mutableStateFlow3 = mutableStateFlow;
                                str6 = str3;
                                objWithContext = objCopyInbox$default;
                                mutableStateFlow4 = mutableStateFlow3;
                                branchCopyResult2 = (BranchCopyResult) objWithContext;
                                mutableStateFlow = mutableStateFlow4;
                                str3 = str6;
                            } else {
                                branchCopyResult2 = branchCopyResult;
                            }
                            str7 = str4;
                            str8 = str3;
                        } catch (Exception unused6) {
                            mutableStateFlow2 = mutableStateFlow;
                            str5 = str4;
                            str6 = str3;
                            branchCopyResult2 = branchCopyResult;
                            mutableStateFlow = mutableStateFlow2;
                            str7 = str5;
                            str8 = str6;
                            mutableStateFlow.setValue(branchCopyResult2);
                            if (Intrinsics.areEqual(this._ui.getValue().getConversationId(), str8)) {
                                this.vm.getChats().openConversation(str7);
                            }
                            return str7;
                        }
                        mutableStateFlow.setValue(branchCopyResult2);
                        if (Intrinsics.areEqual(this._ui.getValue().getConversationId(), str8)) {
                            this.vm.getChats().openConversation(str7);
                        }
                        return str7;
                    }
                    boolean z3 = c11932.Z$0;
                    int i4 = c11932.I$0;
                    String str11 = (String) c11932.L$4;
                    String str12 = (String) c11932.L$3;
                    ChatUi chatUi2 = (ChatUi) c11932.L$2;
                    Function1<? super List<RetryAttachmentResult>, Unit> function7 = (Function1) c11932.L$1;
                    List<String> list12 = (List) c11932.L$0;
                    ResultKt.throwOnFailure(objWithContext);
                    i2 = i4;
                    function2 = function7;
                    list2 = list12;
                    z2 = z3;
                    str2 = str12;
                    chatUi = chatUi2;
                    str = str11;
                }
                String str13 = (String) objWithContext;
                if (str13 == null) {
                    strTitle = ChatCopy.INSTANCE.title(chatUi.getExchanges());
                    if (StringsKt.isBlank(strTitle)) {
                        strTitle = UiTextKt.tr(R.string.chat_new, new Object[0]);
                    }
                    str13 = strTitle;
                } else {
                    if (StringsKt.isBlank(str13)) {
                        str13 = null;
                    }
                    if (str13 == null) {
                        strTitle = ChatCopy.INSTANCE.title(chatUi.getExchanges());
                        if (StringsKt.isBlank(strTitle)) {
                            strTitle = UiTextKt.tr(R.string.chat_new, new Object[0]);
                        }
                        str13 = strTitle;
                    }
                }
                String str14 = str13;
                String str15 = str;
                String str16 = str2;
                BranchOrigin branchOrigin = new BranchOrigin(str2, i2, z2, this.clock.invoke().longValue());
                CoroutineContext coroutineContext2 = this.io;
                function4 = function2;
                ChatBranchOps$branchInto$created$1 chatBranchOps$branchInto$created$1 = new ChatBranchOps$branchInto$created$1(z2, this, str16, str15, i2, str14, branchOrigin, null);
                c11932.L$0 = list2;
                c11932.L$1 = function4;
                c11932.L$2 = str16;
                c11932.L$3 = str15;
                branchCopyResult = null;
                c11932.L$4 = null;
                c11932.label = 2;
                objWithContext = BuildersKt.withContext(coroutineContext2, chatBranchOps$branchInto$created$1, c11932);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str3 = str16;
                str4 = str15;
                if (!((Boolean) objWithContext).booleanValue()) {
                    return branchCopyResult;
                }
                list3 = list2;
                if (list3 == null) {
                }
                mutableStateFlow = this._branchCopy;
                branchWorkspace = this.branchWorkspace;
                if (branchWorkspace != null) {
                    c11932.L$0 = str3;
                    c11932.L$1 = str4;
                    c11932.L$2 = mutableStateFlow;
                    c11932.L$3 = mutableStateFlow;
                    c11932.label = 4;
                    objCopyInbox$default = BranchWorkspace.DefaultImpls.copyInbox$default(branchWorkspace, str3, str4, 0L, c11932, 4, null);
                    if (objCopyInbox$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutableStateFlow3 = mutableStateFlow;
                    str6 = str3;
                    objWithContext = objCopyInbox$default;
                    mutableStateFlow4 = mutableStateFlow3;
                    branchCopyResult2 = (BranchCopyResult) objWithContext;
                    mutableStateFlow = mutableStateFlow4;
                    str3 = str6;
                } else {
                    branchCopyResult2 = branchCopyResult;
                }
                str7 = str4;
                str8 = str3;
                mutableStateFlow.setValue(branchCopyResult2);
                if (Intrinsics.areEqual(this._ui.getValue().getConversationId(), str8)) {
                    this.vm.getChats().openConversation(str7);
                }
                return str7;
            } catch (CancellationException e) {
                throw e;
            }
        } catch (CancellationException e2) {
            throw e2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object branchInto$default(ChatBranchOps chatBranchOps, int i, boolean z, Function3 function3, List list, Function1 function1, Continuation continuation, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            list = null;
        }
        List list2 = list;
        if ((i2 & 16) != 0) {
            function1 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatBranchOps$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ChatBranchOps.branchInto$lambda$10((List) obj2);
                }
            };
        }
        return chatBranchOps.branchInto(i, z, function3, list2, function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit branchInto$lambda$10(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
