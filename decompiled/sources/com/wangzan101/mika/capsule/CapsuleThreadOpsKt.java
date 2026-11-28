package com.wangzan101.mika.capsule;

import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.ConversationSummary;
import com.wangzan101.mika.chat.ui.Exchange;
import com.wangzan101.mika.chat.ui.ScreenCopy;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.task.ConfirmationNotifier;
import com.wangzan101.mika.task.TaskRun;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: CapsuleThreadOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0012\u0010\u0003\u001a\u00020\u0004*\u00020\u0002H\u0080@¢\u0006\u0002\u0010\u0005\u001a$\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0000\u001a\f\u0010\u000b\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0014\u0010\f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eH\u0000\u001a\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\t*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000eH\u0000\u001a\f\u0010\u0011\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0014\u0010\u0012\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0000\u001a\u001b\u0010\u0015\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0000¢\u0006\u0002\u0010\u0018\u001a\f\u0010\u0019\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u001a\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0016\u0010\u001b\u001a\u00020\u0001*\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u000eH\u0000\u001a\u0014\u0010\u001d\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\r\u001a\u00020\u0017H\u0000¨\u0006\u001e"}, d2 = {"openIdle", "", "Lcom/wangzan101/mika/capsule/CapsuleController;", "loadIdle", "Lcom/wangzan101/mika/capsule/CardView$Chat;", "(Lcom/wangzan101/mika/capsule/CapsuleController;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateThread", "chat", "runs", "", "Lcom/wangzan101/mika/capsule/CapsuleRun;", "rebuildThread", "loadPast", "id", "", "placesIn", "runId", "loadEarlier", "watchIme", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;", "schedule", MainScreenWatch.KEY_AT, "", "(Lcom/wangzan101/mika/capsule/CapsuleController;Ljava/lang/Long;)V", "wake", "fade", "watchPreview", "key", "watchKept", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CapsuleThreadOpsKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleThreadOpsKt$openIdle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CapsuleThreadOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleThreadOpsKt$openIdle$1", f = "CapsuleThreadOps.kt", i = {}, l = {23}, m = "invokeSuspend", n = {}, s = {})
    static final class C11781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CapsuleController $this_openIdle;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11781(CapsuleController capsuleController, Continuation<? super C11781> continuation) {
            super(2, continuation);
            this.$this_openIdle = capsuleController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11781(this.$this_openIdle, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11781) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CapsuleController capsuleController;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CapsuleController capsuleController2 = this.$this_openIdle;
                this.L$0 = capsuleController2;
                this.label = 1;
                Object objLoadIdle = CapsuleThreadOpsKt.loadIdle(capsuleController2, this);
                if (objLoadIdle == coroutine_suspended) {
                    return coroutine_suspended;
                }
                capsuleController = capsuleController2;
                obj = objLoadIdle;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                capsuleController = (CapsuleController) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            capsuleController.setIdle$app_release((CardView.Chat) obj);
            CapsuleGesturesKt.open(this.$this_openIdle);
            CapsuleRenderKt.refresh(this.$this_openIdle);
            return Unit.INSTANCE;
        }
    }

    public static final void openIdle(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        BuildersKt__Builders_commonKt.launch$default(capsuleController.getScope(), null, null, new C11781(capsuleController, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleThreadOpsKt$loadIdle$2, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleThreadOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/capsule/CardView$Chat;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleThreadOpsKt$loadIdle$2", f = "CapsuleThreadOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CardView.Chat>, Object> {
        final /* synthetic */ CapsuleController $this_loadIdle;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CapsuleController capsuleController, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_loadIdle = capsuleController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_loadIdle, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CardView.Chat> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CapsuleController capsuleController = this.$this_loadIdle;
            try {
                Result.Companion companion = Result.INSTANCE;
                final ConversationStore conversationStoreShared = ConversationStore.INSTANCE.shared(capsuleController.getContext());
                CardView.Chat chat = null;
                ConversationSummary conversationSummary = (ConversationSummary) CollectionsKt.firstOrNull(ConversationStore.list$default(conversationStoreShared, false, 1, null));
                if (conversationSummary != null) {
                    String id = conversationSummary.getId();
                    String title = conversationSummary.getTitle();
                    chat = new CardView.Chat(id, null, null, title != null ? ScreenCopy.INSTANCE.plain(title) : null, false, false, 54, null);
                }
                objM9749constructorimpl = Result.m9749constructorimpl(CapsuleIdle.INSTANCE.chat(conversationStoreShared.currentChat(), chat, new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleThreadOpsKt$loadIdle$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return CapsuleThreadOpsKt.AnonymousClass2.invokeSuspend$lambda$3$lambda$2(conversationStoreShared, (String) obj2);
                    }
                }));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Result.m9752exceptionOrNullimpl(objM9749constructorimpl) == null ? objM9749constructorimpl : new CardView.Chat(null, null, null, null, false, false, 62, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String invokeSuspend$lambda$3$lambda$2(ConversationStore conversationStore, String str) {
            String strTitle = conversationStore.title(str);
            if (strTitle == null) {
                Turn turn = (Turn) CollectionsKt.firstOrNull((List) conversationStore.turns(str));
                strTitle = turn != null ? turn.getUserText() : null;
            }
            if (strTitle != null) {
                return ScreenCopy.INSTANCE.plain(strTitle);
            }
            return null;
        }
    }

    public static final Object loadIdle(CapsuleController capsuleController, Continuation<? super CardView.Chat> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(capsuleController, null), continuation);
    }

    public static final void updateThread(CapsuleController capsuleController, CardView.Chat chat, List<CapsuleRun> runs) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Intrinsics.checkNotNullParameter(runs, "runs");
        String target = chat != null ? chat.getTarget() : null;
        if (target == null) {
            Job threadJob = capsuleController.getThreadJob();
            if (threadJob != null) {
                Job.DefaultImpls.cancel$default(threadJob, (CancellationException) null, 1, (Object) null);
            }
            capsuleController.setThreadOf$app_release(null);
            capsuleController.setPast$app_release(null);
            capsuleController.setThreadMark$app_release(null);
            capsuleController.setShownTurns$app_release(10);
            capsuleController.setThread$app_release(chat != null ? new ChatThread(CollectionsKt.emptyList(), false, null, 6, null) : null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : runs) {
            if (Intrinsics.areEqual(((CapsuleRun) obj).getConversationId(), target)) {
                arrayList.add(obj);
            }
        }
        ArrayList<CapsuleRun> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (CapsuleRun capsuleRun : arrayList2) {
            arrayList3.add(TuplesKt.to(capsuleRun.getKey(), Boolean.valueOf(TaskService.INSTANCE.isActive$app_release(capsuleRun.getState()))));
        }
        ArrayList arrayList4 = arrayList3;
        if (!Intrinsics.areEqual(target, capsuleController.getThreadOf())) {
            capsuleController.setThreadOf$app_release(target);
            capsuleController.setPast$app_release(null);
            capsuleController.setShownTurns$app_release(10);
            capsuleController.setThread$app_release(null);
        }
        if (!Intrinsics.areEqual(arrayList4, capsuleController.getThreadMark())) {
            capsuleController.setThreadMark$app_release(arrayList4);
            loadPast(capsuleController, target);
        }
        rebuildThread(capsuleController);
    }

    public static final void rebuildThread(final CapsuleController capsuleController) {
        List<PastTurn> past$app_release;
        ChatThread chatThreadCopy$default;
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        String threadOf = capsuleController.getThreadOf();
        if (threadOf == null || (past$app_release = capsuleController.getPast$app_release()) == null) {
            return;
        }
        CapsuleThreads capsuleThreads = CapsuleThreads.INSTANCE;
        List<CardRun> listCardRuns = capsuleController.getModel().cardRuns();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = past$app_release.iterator();
        while (it.hasNext()) {
            String runId = ((PastTurn) it.next()).getTurn().getRunId();
            if (runId != null) {
                arrayList.add(runId);
            }
        }
        ChatThread chatThreadBuild = CapsuleThreads.INSTANCE.build(past$app_release, capsuleController.getShownTurns(), capsuleThreads.liveTail(listCardRuns, threadOf, CollectionsKt.toSet(arrayList)), capsuleController.getTasks().getSummarizing().getValue(), new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleThreadOpsKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CapsuleThreadOpsKt.rebuildThread$lambda$3(capsuleController, (CardRun) obj);
            }
        });
        String pastTitle = capsuleController.getPastTitle();
        if (pastTitle != null && (chatThreadCopy$default = ChatThread.copy$default(chatThreadBuild, null, false, pastTitle, 3, null)) != null) {
            chatThreadBuild = chatThreadCopy$default;
        }
        capsuleController.setThread$app_release(chatThreadBuild);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List rebuildThread$lambda$3(CapsuleController capsuleController, CardRun it) {
        Intrinsics.checkNotNullParameter(it, "it");
        CapsuleThreads capsuleThreads = CapsuleThreads.INSTANCE;
        Exchange exchange = it.getRun().getExchange();
        List<RunEvent.Activity> activities = exchange != null ? exchange.getActivities() : null;
        if (activities == null) {
            activities = CollectionsKt.emptyList();
        }
        return capsuleThreads.places(activities, new CapsuleThreadOpsKt$rebuildThread$built$1$1(capsuleController));
    }

    public static final void loadPast(CapsuleController capsuleController, String id) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Intrinsics.checkNotNullParameter(id, "id");
        Job threadJob = capsuleController.getThreadJob();
        if (threadJob != null) {
            Job.DefaultImpls.cancel$default(threadJob, (CancellationException) null, 1, (Object) null);
        }
        HashMap map = new HashMap(capsuleController.getPlacesOf$app_release());
        capsuleController.setThreadJob$app_release(BuildersKt__Builders_commonKt.launch$default(capsuleController.getScope(), null, null, new C11771(capsuleController, id, capsuleController.getShownTurns(), map, null), 3, null));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleThreadOpsKt$loadPast$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CapsuleThreadOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleThreadOpsKt$loadPast$1", f = "CapsuleThreadOps.kt", i = {1, 1}, l = {89, 93}, m = "invokeSuspend", n = {"turns", "found"}, s = {"L$0", "L$1"})
    static final class C11771 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ HashMap<String, List<String>> $known;
        final /* synthetic */ int $n;
        final /* synthetic */ CapsuleController $this_loadPast;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11771(CapsuleController capsuleController, String str, int i, HashMap<String, List<String>> map, Continuation<? super C11771> continuation) {
            super(2, continuation);
            this.$this_loadPast = capsuleController;
            this.$id = str;
            this.$n = i;
            this.$known = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11771(this.$this_loadPast, this.$id, this.$n, this.$known, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11771) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleThreadOpsKt$loadPast$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: CapsuleThreadOps.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00020\u00040\u0001*\u00020\u0006H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lcom/wangzan101/mika/core/agent/Turn;", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleThreadOpsKt$loadPast$1$1", f = "CapsuleThreadOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends List<? extends Turn>, ? extends Map<String, ? extends List<? extends String>>>>, Object> {
            final /* synthetic */ String $id;
            final /* synthetic */ HashMap<String, List<String>> $known;
            final /* synthetic */ int $n;
            final /* synthetic */ CapsuleController $this_loadPast;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01831(int i, CapsuleController capsuleController, String str, HashMap<String, List<String>> map, Continuation<? super C01831> continuation) {
                super(2, continuation);
                this.$n = i;
                this.$this_loadPast = capsuleController;
                this.$id = str;
                this.$known = map;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01831 c01831 = new C01831(this.$n, this.$this_loadPast, this.$id, this.$known, continuation);
                c01831.L$0 = obj;
                return c01831;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends List<? extends Turn>, ? extends Map<String, ? extends List<? extends String>>>> continuation) {
                return invoke2(coroutineScope, (Continuation<? super Pair<? extends List<Turn>, ? extends Map<String, ? extends List<String>>>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<? extends List<Turn>, ? extends Map<String, ? extends List<String>>>> continuation) {
                return ((C01831) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM9749constructorimpl;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                CapsuleController capsuleController = this.$this_loadPast;
                String str = this.$id;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ConversationStore.INSTANCE.shared(capsuleController.getContext()).turns(str));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                List listEmptyList = CollectionsKt.emptyList();
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = listEmptyList;
                }
                List list = (List) objM9749constructorimpl;
                List listTakeLast = CollectionsKt.takeLast(list, this.$n);
                ArrayList arrayList = new ArrayList();
                Iterator it = listTakeLast.iterator();
                while (it.hasNext()) {
                    String runId = ((Turn) it.next()).getRunId();
                    if (runId != null) {
                        arrayList.add(runId);
                    }
                }
                HashMap<String, List<String>> map = this.$known;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (!map.containsKey((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = arrayList2;
                CapsuleController capsuleController2 = this.$this_loadPast;
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList3, 10)), 16));
                for (Object obj3 : arrayList3) {
                    linkedHashMap.put(obj3, CapsuleThreadOpsKt.placesIn(capsuleController2, (String) obj3));
                }
                return TuplesKt.to(list, linkedHashMap);
            }
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0099  */
        /* JADX WARN: Code duplicated, block: B:21:0x009c  */
        /* JADX WARN: Code duplicated, block: B:24:0x00bc  */
        /* JADX WARN: Code duplicated, block: B:26:0x00c8  */
        /* JADX WARN: Code duplicated, block: B:27:0x00d3  */
        /* JADX WARN: Code duplicated, block: B:29:0x00d6  */
        /* JADX WARN: Code duplicated, block: B:35:0x00da A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List list;
            Map<? extends String, ? extends List<String>> map;
            String str;
            CapsuleController capsuleController;
            ArrayList arrayList;
            String runId;
            List<String> listEmptyList;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    map = (Map) this.L$1;
                    list = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                str = (String) obj;
                this.$this_loadPast.getPlacesOf$app_release().putAll(map);
                if (!Intrinsics.areEqual(this.$this_loadPast.getThreadOf(), this.$id)) {
                    return Unit.INSTANCE;
                }
                this.$this_loadPast.setPastTitle$app_release(str);
                capsuleController = this.$this_loadPast;
                List<Turn> list2 = list;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (Turn turn : list2) {
                    runId = turn.getRunId();
                    if (runId != null) {
                        listEmptyList = capsuleController.getPlacesOf$app_release().get(runId);
                    } else {
                        listEmptyList = null;
                    }
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    arrayList.add(new PastTurn(turn, listEmptyList));
                }
                capsuleController.setPast$app_release(arrayList);
                CapsuleThreadOpsKt.rebuildThread(this.$this_loadPast);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new C01831(this.$n, this.$this_loadPast, this.$id, this.$known, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            Pair pair = (Pair) obj;
            list = (List) pair.component1();
            Map<? extends String, ? extends List<String>> map2 = (Map) pair.component2();
            this.L$0 = list;
            this.L$1 = map2;
            this.label = 2;
            Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new CapsuleThreadOpsKt$loadPast$1$title$1(this.$this_loadPast, this.$id, null), this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            map = map2;
            obj = objWithContext;
            str = (String) obj;
            this.$this_loadPast.getPlacesOf$app_release().putAll(map);
            if (!Intrinsics.areEqual(this.$this_loadPast.getThreadOf(), this.$id)) {
                return Unit.INSTANCE;
            }
            this.$this_loadPast.setPastTitle$app_release(str);
            capsuleController = this.$this_loadPast;
            List<Turn> list3 = list;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            while (r1.hasNext()) {
                runId = turn.getRunId();
                if (runId != null) {
                    listEmptyList = capsuleController.getPlacesOf$app_release().get(runId);
                } else {
                    listEmptyList = null;
                }
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                arrayList.add(new PastTurn(turn, listEmptyList));
            }
            capsuleController.setPast$app_release(arrayList);
            CapsuleThreadOpsKt.rebuildThread(this.$this_loadPast);
            return Unit.INSTANCE;
        }
    }

    public static final List<String> placesIn(final CapsuleController capsuleController, String runId) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Intrinsics.checkNotNullParameter(runId, "runId");
        try {
            Result.Companion companion = Result.INSTANCE;
            CapsuleThreads capsuleThreads = CapsuleThreads.INSTANCE;
            List<RunEvent> listEvents = capsuleController.getRunStore$app_release().events(runId);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listEvents) {
                if (obj instanceof RunEvent.Activity) {
                    arrayList.add(obj);
                }
            }
            objM9749constructorimpl = Result.m9749constructorimpl(capsuleThreads.places(arrayList, new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleThreadOpsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return CapsuleThreadOpsKt.placesIn$lambda$6$lambda$5(capsuleController, (String) obj2);
                }
            }));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = listEmptyList;
        }
        return (List) objM9749constructorimpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String placesIn$lambda$6$lambda$5(CapsuleController capsuleController, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ConfirmationNotifier.INSTANCE.appLabel(capsuleController.getContext(), it);
    }

    public static final void loadEarlier(CapsuleController capsuleController) {
        List<PastTurn> past$app_release;
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        String threadOf = capsuleController.getThreadOf();
        if (threadOf == null || (past$app_release = capsuleController.getPast$app_release()) == null || past$app_release.size() <= capsuleController.getShownTurns()) {
            return;
        }
        capsuleController.setShownTurns$app_release(capsuleController.getShownTurns() + 10);
        loadPast(capsuleController, threadOf);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleThreadOpsKt$watchIme$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CapsuleThreadOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleThreadOpsKt$watchIme$1", f = "CapsuleThreadOps.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {})
    static final class C11791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ScreenAccessibility $service;
        final /* synthetic */ CapsuleController $this_watchIme;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11791(ScreenAccessibility screenAccessibility, CapsuleController capsuleController, Continuation<? super C11791> continuation) {
            super(2, continuation);
            this.$service = screenAccessibility;
            this.$this_watchIme = capsuleController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11791(this.$service, this.$this_watchIme, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11791) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<Integer> flowImeTop = this.$service.overlays().imeTop();
                final CapsuleController capsuleController = this.$this_watchIme;
                this.label = 1;
                if (flowImeTop.collect(new FlowCollector() { // from class: com.wangzan101.mika.capsule.CapsuleThreadOpsKt.watchIme.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Integer) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Integer num, Continuation<? super Unit> continuation) {
                        capsuleController.setImeTop$app_release(num);
                        capsuleController.setCardImeTop$app_release(CapsuleDocking.INSTANCE.tallestImeTop(capsuleController.getCardImeTop(), num, capsuleController.dp$app_release(120)));
                        CapsuleLayoutKt.place(capsuleController);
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
            return Unit.INSTANCE;
        }
    }

    public static final void watchIme(CapsuleController capsuleController, ScreenAccessibility service) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Intrinsics.checkNotNullParameter(service, "service");
        Job imeJob = capsuleController.getImeJob();
        if (imeJob != null) {
            Job.DefaultImpls.cancel$default(imeJob, (CancellationException) null, 1, (Object) null);
        }
        capsuleController.setImeJob$app_release(BuildersKt__Builders_commonKt.launch$default(capsuleController.getScope(), null, null, new C11791(service, capsuleController, null), 3, null));
    }

    public static final void schedule(CapsuleController capsuleController, Long l) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Job tick = capsuleController.getTick();
        Job jobLaunch$default = null;
        if (tick != null) {
            Job.DefaultImpls.cancel$default(tick, (CancellationException) null, 1, (Object) null);
        }
        if (l != null) {
            jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(capsuleController.getScope(), null, null, new CapsuleThreadOpsKt$schedule$1$1(l.longValue(), capsuleController, null), 3, null);
        }
        capsuleController.setTick$app_release(jobLaunch$default);
    }

    public static final void wake(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        capsuleController.setLastActive$app_release(System.currentTimeMillis());
        fade(capsuleController);
    }

    public static final void fade(CapsuleController capsuleController) {
        float fAlpha;
        CapsuleIdleOpacity opacity;
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Job fadeJob = capsuleController.getFadeJob();
        if (fadeJob != null) {
            Job.DefaultImpls.cancel$default(fadeJob, (CancellationException) null, 1, (Object) null);
        }
        CapsuleView.Shown view$app_release = capsuleController.getView$app_release();
        if (view$app_release == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - capsuleController.getLastActive();
        boolean edgeHidden$app_release = capsuleController.getEdgeHidden$app_release();
        CapsuleEdge capsuleEdge = CapsuleEdge.INSTANCE;
        CapsuleController.Snapshot last = capsuleController.getLast();
        capsuleController.setEdgeHidden$app_release(capsuleEdge.hidden(last != null && last.getHideAtEdge(), view$app_release.getKind(), view$app_release.getPill(), view$app_release.getNeedCount(), capsuleController.getExpanded() || capsuleController.getCapturing(), capsuleController.getDragging(), capsuleController.getTalk().getActive(), capsuleController.getNote$app_release() != null, jCurrentTimeMillis));
        if (capsuleController.getExpanded() || capsuleController.getDragging()) {
            fAlpha = 1.0f;
        } else {
            CapsuleFade capsuleFade = CapsuleFade.INSTANCE;
            CapsuleKind kind = view$app_release.getKind();
            int needCount = view$app_release.getNeedCount();
            boolean pill = view$app_release.getPill();
            CapsuleController.Snapshot last2 = capsuleController.getLast();
            if (last2 == null || (opacity = last2.getOpacity()) == null) {
                opacity = CapsuleIdleOpacity.INSTANCE.getDEFAULT();
            }
            fAlpha = capsuleFade.alpha(kind, needCount, pill, jCurrentTimeMillis, opacity.getAlpha());
        }
        capsuleController.setAlpha$app_release(fAlpha);
        if (edgeHidden$app_release != capsuleController.getEdgeHidden$app_release()) {
            CapsuleLayoutKt.applyDrag(capsuleController);
            CapsuleLayoutKt.place(capsuleController);
        }
        if (capsuleController.getExpanded() || jCurrentTimeMillis >= 3000) {
            return;
        }
        capsuleController.setFadeJob$app_release(BuildersKt__Builders_commonKt.launch$default(capsuleController.getScope(), null, null, new AnonymousClass1(jCurrentTimeMillis, capsuleController, null), 3, null));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleThreadOpsKt$fade$1, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleThreadOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleThreadOpsKt$fade$1", f = "CapsuleThreadOps.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $idleFor;
        final /* synthetic */ CapsuleController $this_fade;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(long j, CapsuleController capsuleController, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$idleFor = j;
            this.$this_fade = capsuleController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$idleFor, this.$this_fade, continuation);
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
                this.label = 1;
                if (DelayKt.delay(3000 - this.$idleFor, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CapsuleThreadOpsKt.fade(this.$this_fade);
            return Unit.INSTANCE;
        }
    }

    public static final void watchPreview(CapsuleController capsuleController, String str) {
        TaskRun taskRunRunFor;
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        if (Intrinsics.areEqual(str, capsuleController.getPreviewKey())) {
            return;
        }
        capsuleController.setPreviewKey$app_release(str);
        Job previewJob = capsuleController.getPreviewJob();
        if (previewJob != null) {
            Job.DefaultImpls.cancel$default(previewJob, (CancellationException) null, 1, (Object) null);
        }
        capsuleController.setPreviewJob$app_release(null);
        capsuleController.setPreview$app_release(null);
        capsuleController.setZoomed$app_release(false);
        if (str == null || (taskRunRunFor = CapsuleGesturesKt.runFor(capsuleController, str)) == null) {
            return;
        }
        capsuleController.setPreviewJob$app_release(BuildersKt__Builders_commonKt.launch$default(capsuleController.getScope(), null, null, new C11811(taskRunRunFor, capsuleController, null), 3, null));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleThreadOpsKt$watchPreview$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CapsuleThreadOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleThreadOpsKt$watchPreview$1", f = "CapsuleThreadOps.kt", i = {}, l = {174}, m = "invokeSuspend", n = {}, s = {})
    static final class C11811 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TaskRun $run;
        final /* synthetic */ CapsuleController $this_watchPreview;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11811(TaskRun taskRun, CapsuleController capsuleController, Continuation<? super C11811> continuation) {
            super(2, continuation);
            this.$run = taskRun;
            this.$this_watchPreview = capsuleController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11811 c11811 = new C11811(this.$run, this.$this_watchPreview, continuation);
            c11811.L$0 = obj;
            return c11811;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11811) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleThreadOpsKt$watchPreview$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: CapsuleThreadOps.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleThreadOpsKt$watchPreview$1$1", f = "CapsuleThreadOps.kt", i = {}, l = {173}, m = "invokeSuspend", n = {}, s = {})
        static final class C01861 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ TaskRun $run;
            final /* synthetic */ CapsuleController $this_watchPreview;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01861(TaskRun taskRun, CapsuleController capsuleController, Continuation<? super C01861> continuation) {
                super(2, continuation);
                this.$run = taskRun;
                this.$this_watchPreview = capsuleController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01861(this.$run, this.$this_watchPreview, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01861) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<Bitmap> frames = this.$run.getFrames();
                    final CapsuleController capsuleController = this.$this_watchPreview;
                    this.label = 1;
                    if (frames.collect(new FlowCollector() { // from class: com.wangzan101.mika.capsule.CapsuleThreadOpsKt.watchPreview.1.1.1
                        public final Object emit(Bitmap bitmap, Continuation<? super Unit> continuation) {
                            if (bitmap == null) {
                                capsuleController.setPreview$app_release(null);
                            }
                            return Unit.INSTANCE;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((Bitmap) obj2, (Continuation<? super Unit>) continuation);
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.L$0, null, null, new C01861(this.$run, this.$this_watchPreview, null), 3, null);
                Flow flowFlowOn = FlowKt.flowOn(CapsulePreviewKt.previewFrames$default(FlowKt.filterNotNull(this.$run.getFrames()), 0L, AnonymousClass2.INSTANCE, 1, null), Dispatchers.getDefault());
                final CapsuleController capsuleController = this.$this_watchPreview;
                final TaskRun taskRun = this.$run;
                this.label = 1;
                if (flowFlowOn.collect(new FlowCollector() { // from class: com.wangzan101.mika.capsule.CapsuleThreadOpsKt.watchPreview.1.3
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Bitmap) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Bitmap bitmap, Continuation<? super Unit> continuation) {
                        CapsuleController capsuleController2 = capsuleController;
                        if (taskRun.getFrames().getValue() == null) {
                            bitmap = null;
                        }
                        capsuleController2.setPreview$app_release(bitmap);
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
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleThreadOpsKt$watchPreview$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: CapsuleThreadOps.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2<Bitmap, Bitmap, Boolean> {
            public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

            AnonymousClass2() {
                super(2, CapsulePreviewKt.class, "sameFrame", "sameFrame(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Z", 1);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Boolean invoke(Bitmap p0, Bitmap p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                return Boolean.valueOf(CapsulePreviewKt.sameFrame(p0, p1));
            }
        }
    }

    public static final void watchKept(CapsuleController capsuleController, long j) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        String str = "kept:" + j;
        if (Intrinsics.areEqual(str, capsuleController.getPreviewKey())) {
            return;
        }
        capsuleController.setPreviewKey$app_release(str);
        Job previewJob = capsuleController.getPreviewJob();
        if (previewJob != null) {
            Job.DefaultImpls.cancel$default(previewJob, (CancellationException) null, 1, (Object) null);
        }
        capsuleController.setPreview$app_release(null);
        capsuleController.setZoomed$app_release(false);
        capsuleController.setPreviewJob$app_release(BuildersKt__Builders_commonKt.launch$default(capsuleController.getScope(), null, null, new C11801(capsuleController, null), 3, null));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleThreadOpsKt$watchKept$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CapsuleThreadOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleThreadOpsKt$watchKept$1", f = "CapsuleThreadOps.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
    static final class C11801 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CapsuleController $this_watchKept;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11801(CapsuleController capsuleController, Continuation<? super C11801> continuation) {
            super(2, continuation);
            this.$this_watchKept = capsuleController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11801(this.$this_watchKept, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11801) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleThreadOpsKt$watchKept$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: CapsuleThreadOps.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        /* synthetic */ class C01851 extends FunctionReferenceImpl implements Function2<Bitmap, Bitmap, Boolean> {
            public static final C01851 INSTANCE = new C01851();

            C01851() {
                super(2, CapsulePreviewKt.class, "sameFrame", "sameFrame(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Z", 1);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Boolean invoke(Bitmap p0, Bitmap p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                return Boolean.valueOf(CapsulePreviewKt.sameFrame(p0, p1));
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowFlowOn = FlowKt.flowOn(CapsulePreviewKt.previewFrames$default(FlowKt.filterNotNull(this.$this_watchKept.getKeeper$app_release().frames()), 0L, C01851.INSTANCE, 1, null), Dispatchers.getDefault());
                final CapsuleController capsuleController = this.$this_watchKept;
                this.label = 1;
                if (flowFlowOn.collect(new FlowCollector() { // from class: com.wangzan101.mika.capsule.CapsuleThreadOpsKt.watchKept.1.2
                    public final Object emit(Bitmap bitmap, Continuation<? super Unit> continuation) {
                        capsuleController.setPreview$app_release(bitmap);
                        return Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Bitmap) obj2, (Continuation<? super Unit>) continuation);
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
            return Unit.INSTANCE;
        }
    }
}
