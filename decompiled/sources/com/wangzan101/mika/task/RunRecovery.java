package com.wangzan101.mika.task;

import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.core.agent.StopSummary;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.eval.RunFacts;
import com.wangzan101.mika.core.run.Channel;
import com.wangzan101.mika.core.run.ChannelPeer;
import com.wangzan101.mika.core.run.Delivery;
import com.wangzan101.mika.core.run.DeliveryRecord;
import com.wangzan101.mika.core.run.DeliveryState;
import com.wangzan101.mika.core.run.Outbox;
import com.wangzan101.mika.core.run.RunId;
import com.wangzan101.mika.core.run.RunPhase;
import com.wangzan101.mika.core.run.RunStore;
import com.wangzan101.mika.core.run.StoredRun;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.run.record.RunRecords;
import com.wangzan101.mika.i18n.UiTextKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: RunRecovery.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u0000 12\u00020\u0001:\u00011B\u009b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0017\u0010\u0018J\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!J\u0006\u0010#\u001a\u00020$J\u0012\u0010%\u001a\u0004\u0018\u00010\b2\u0006\u0010&\u001a\u00020\u001fH\u0002J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\b0\u001e2\u0006\u0010&\u001a\u00020\u001fH\u0002J\u0010\u0010(\u001a\u00020)2\u0006\u0010&\u001a\u00020\u001fH\u0002J\u0016\u0010*\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001fH\u0082@¢\u0006\u0002\u0010+J \u0010,\u001a\u0004\u0018\u00010\b2\u0006\u0010&\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010.J\u0018\u0010/\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001f2\u0006\u00100\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/wangzan101/mika/task/RunRecovery;", "", "store", "Lcom/wangzan101/mika/core/run/RunStore;", "outbox", "Lcom/wangzan101/mika/core/run/Outbox;", "channels", "Lkotlin/Function1;", "", "Lcom/wangzan101/mika/core/run/Channel;", "triggers", "Lcom/wangzan101/mika/task/TriggerOutcomes;", "conversations", "Lcom/wangzan101/mika/chat/ConversationStore;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "records", "Lcom/wangzan101/mika/core/run/record/RunRecords;", "label", "appLabel", "languageTag", "Lkotlin/Function0;", "scheduledLocalChannel", "<init>", "(Lcom/wangzan101/mika/core/run/RunStore;Lcom/wangzan101/mika/core/run/Outbox;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/task/TriggerOutcomes;Lcom/wangzan101/mika/chat/ConversationStore;Lkotlinx/coroutines/CoroutineScope;Lcom/wangzan101/mika/core/run/record/RunRecords;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/core/run/Channel;)V", "done", "Ljava/util/concurrent/atomic/AtomicBoolean;", "lock", "Lkotlinx/coroutines/sync/Mutex;", "recover", "", "Lcom/wangzan101/mika/core/run/StoredRun;", "live", "", "Lcom/wangzan101/mika/core/run/RunId;", "settleInterrupted", "", "resultId", "run", "noticeIds", "told", "", "settle", "(Lcom/wangzan101/mika/core/run/StoredRun;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "interruptedSummary", "said", "(Lcom/wangzan101/mika/core/run/StoredRun;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", RunFacts.LEGACY_FINISH, TaskService.KEY_REPLY, "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunRecovery {

    @Deprecated
    public static final int RECOVERY_SUMMARY_CHARS = 2400;
    private final Function1<String, String> appLabel;
    private final Function1<String, Channel> channels;
    private final ConversationStore conversations;
    private final AtomicBoolean done;
    private final Function1<String, String> label;
    private final Function0<String> languageTag;
    private final Mutex lock;
    private final Outbox outbox;
    private final RunRecords records;
    private final Channel scheduledLocalChannel;
    private final CoroutineScope scope;
    private final RunStore store;
    private final TriggerOutcomes triggers;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: RunRecovery.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeliveryState.values().length];
            try {
                iArr[DeliveryState.Delivered.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunRecovery$interruptedSummary$1, reason: invalid class name */
    /* JADX INFO: compiled from: RunRecovery.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunRecovery", f = "RunRecovery.kt", i = {0}, l = {122}, m = "interruptedSummary", n = {"said"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunRecovery.this.interruptedSummary(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunRecovery$settle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RunRecovery.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunRecovery", f = "RunRecovery.kt", i = {0, 0, 1, 1, 1, 1, 1, 1}, l = {100, 110, 113}, m = "settle", n = {"run", TaskService.KEY_REPLY, "run", "peer", "channel", "said", "turnId", HelperHandoff.KEY_REASON}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    static final class C17171 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C17171(Continuation<? super C17171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunRecovery.this.settle(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RunRecovery(RunStore store, Outbox outbox, Function1<? super String, ? extends Channel> channels, TriggerOutcomes triggers, ConversationStore conversations, CoroutineScope scope, RunRecords runRecords, Function1<? super String, String> label, Function1<? super String, String> appLabel, Function0<String> languageTag, Channel channel) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(outbox, "outbox");
        Intrinsics.checkNotNullParameter(channels, "channels");
        Intrinsics.checkNotNullParameter(triggers, "triggers");
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(appLabel, "appLabel");
        Intrinsics.checkNotNullParameter(languageTag, "languageTag");
        this.store = store;
        this.outbox = outbox;
        this.channels = channels;
        this.triggers = triggers;
        this.conversations = conversations;
        this.scope = scope;
        this.records = runRecords;
        this.label = label;
        this.appLabel = appLabel;
        this.languageTag = languageTag;
        this.scheduledLocalChannel = channel;
        this.done = new AtomicBoolean(false);
        this.lock = MutexKt.Mutex$default(false, 1, null);
    }

    public /* synthetic */ RunRecovery(RunStore runStore, Outbox outbox, Function1 function1, TriggerOutcomes triggerOutcomes, ConversationStore conversationStore, CoroutineScope coroutineScope, RunRecords runRecords, Function1 function2, Function1 function3, Function0 function0, Channel channel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(runStore, outbox, function1, triggerOutcomes, conversationStore, coroutineScope, (i & 64) != 0 ? null : runRecords, (i & 128) != 0 ? new Function1() { // from class: com.wangzan101.mika.task.RunRecovery$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RunRecovery._init_$lambda$0((String) obj);
            }
        } : function2, (i & 256) != 0 ? new Function1() { // from class: com.wangzan101.mika.task.RunRecovery$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RunRecovery._init_$lambda$1((String) obj);
            }
        } : function3, (i & 512) != 0 ? new Function0() { // from class: com.wangzan101.mika.task.RunRecovery.3
            @Override // kotlin.jvm.functions.Function0
            public final Void invoke() {
                return null;
            }
        } : function0, (i & 1024) != 0 ? null : channel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List recover$default(RunRecovery runRecovery, Set set, int i, Object obj) {
        if ((i & 1) != 0) {
            set = SetsKt.emptySet();
        }
        return runRecovery.recover(set);
    }

    public final List<StoredRun> recover(Set<RunId> live) {
        Intrinsics.checkNotNullParameter(live, "live");
        if (!this.done.compareAndSet(false, true)) {
            return CollectionsKt.emptyList();
        }
        List<StoredRun> listInterruptUnfinished = this.store.interruptUnfinished(live);
        settleInterrupted();
        return listInterruptUnfinished;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunRecovery$settleInterrupted$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RunRecovery.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunRecovery$settleInterrupted$1", f = "RunRecovery.kt", i = {0, 0, 1, 1}, l = {150, 73}, m = "invokeSuspend", n = {"$this$launch", "$this$withLock_u24default$iv", "$this$launch", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C17181 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        C17181(Continuation<? super C17181> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17181 c17181 = RunRecovery.this.new C17181(continuation);
            c17181.L$0 = obj;
            return c17181;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17181) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00ac A[Catch: all -> 0x00d5, TRY_LEAVE, TryCatch #2 {all -> 0x00d5, blocks: (B:28:0x00a6, B:30:0x00ac, B:39:0x00d8, B:36:0x00cb, B:7:0x001f, B:34:0x00c5, B:31:0x00b2), top: B:47:0x001f, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:33:0x00c4 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00c2 -> B:34:0x00c5). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 229
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.task.RunRecovery.C17181.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void settleInterrupted() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C17181(null), 3, null);
    }

    private final String resultId(StoredRun run) {
        String deliveryId = run.getDeliveryId();
        if (deliveryId != null) {
            return deliveryId;
        }
        String str = "result:" + run.m7869getIda2qh2mg();
        if (run.getChannelPeer() != null) {
            DeliveryRecord deliveryRecord = this.outbox.get(str);
            if ((deliveryRecord != null ? deliveryRecord.getDelivery() : null) instanceof Delivery.Result) {
                return str;
            }
        }
        return null;
    }

    private final List<String> noticeIds(StoredRun run) {
        return resultId(run) != null ? CollectionsKt.listOf((Object[]) new String[]{"uncertain:" + resultId(run), "failed:" + resultId(run)}) : CollectionsKt.listOf("interrupted:" + run.m7869getIda2qh2mg());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean told(StoredRun run) {
        List<String> listNoticeIds = noticeIds(run);
        if ((listNoticeIds instanceof Collection) && listNoticeIds.isEmpty()) {
            return false;
        }
        Iterator<T> it = listNoticeIds.iterator();
        while (it.hasNext()) {
            if (this.outbox.get((String) it.next()) != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:69:0x0134  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object settle(StoredRun storedRun, Continuation<? super Unit> continuation) {
        C17171 c17171;
        ChannelPeer channelPeer;
        Channel channel;
        String str;
        String userText;
        String str2;
        StoredRun storedRun2;
        String str3;
        ChannelPeer channelPeer2;
        String str4;
        String str5;
        Channel channel2;
        String str6;
        StoredRun storedRun3 = storedRun;
        if (continuation instanceof C17171) {
            c17171 = (C17171) continuation;
            if ((c17171.label & Integer.MIN_VALUE) != 0) {
                c17171.label -= Integer.MIN_VALUE;
            } else {
                c17171 = new C17171(continuation);
            }
        } else {
            c17171 = new C17171(continuation);
        }
        C17171 c17172 = c17171;
        Object objSend = c17172.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c17172.label;
        if (i != 0) {
            if (i == 1) {
                String str7 = (String) c17172.L$1;
                StoredRun storedRun4 = (StoredRun) c17172.L$0;
                ResultKt.throwOnFailure(objSend);
                str6 = str7;
                storedRun3 = storedRun4;
                if (WhenMappings.$EnumSwitchMapping$0[((DeliveryState) objSend).ordinal()] == 1) {
                    finish(storedRun3, str6);
                }
                return Unit.INSTANCE;
            }
            if (i == 2) {
                str3 = (String) c17172.L$5;
                str5 = (String) c17172.L$4;
                str4 = (String) c17172.L$3;
                channel2 = (Channel) c17172.L$2;
                channelPeer2 = (ChannelPeer) c17172.L$1;
                storedRun2 = (StoredRun) c17172.L$0;
                ResultKt.throwOnFailure(objSend);
                ConversationStore.append$default(this.conversations, storedRun2.getThreadId(), new Turn(str4, CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{str3, (String) objSend}), StringUtils.LF, null, null, 0, null, null, 62, null), "failed", null, str5, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16777192, null), null, 4, null);
                channelPeer = channelPeer2;
                Channel channel3 = channel2;
                str2 = str5;
                userText = str4;
                channel = channel3;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objSend);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objSend);
        String triggerWindowKey = storedRun.getTriggerWindowKey();
        if (triggerWindowKey != null) {
            this.triggers.interrupted(triggerWindowKey, "run interrupted before the result was confirmed");
        }
        channelPeer = storedRun.getChannelPeer();
        if (channelPeer == null) {
            channelPeer = new ChannelPeer("local", "phone-owner", storedRun.getThreadId());
        }
        channel = this.scheduledLocalChannel;
        if (!Intrinsics.areEqual(channelPeer.getChannelId(), "local") || storedRun.getTriggerWindowKey() == null) {
            channel = null;
        }
        if (channel == null) {
            Channel channelInvoke = this.channels.invoke(channelPeer.getChannelId());
            if (channelInvoke == null) {
                return Unit.INSTANCE;
            }
            channel = channelInvoke;
        }
        String strResultId = resultId(storedRun);
        DeliveryRecord deliveryRecord = strResultId != null ? this.outbox.get(strResultId) : null;
        String reply = storedRun.getReply();
        if (reply != null) {
            str = reply;
        } else {
            Delivery delivery = deliveryRecord != null ? deliveryRecord.getDelivery() : null;
            Delivery.Result result = delivery instanceof Delivery.Result ? (Delivery.Result) delivery : null;
            if (result != null) {
                reply = result.getText();
                str = reply;
            } else {
                str = null;
            }
        }
        if (str != null && strResultId != null) {
            Delivery delivery2 = deliveryRecord != null ? deliveryRecord.getDelivery() : null;
            Delivery.Result result2 = delivery2 instanceof Delivery.Result ? (Delivery.Result) delivery2 : null;
            if (result2 == null) {
                result2 = new Delivery.Result(strResultId, storedRun.getThreadId(), str, true, UiTextKt.tr(R.string.recovered_result, new Object[0]));
            }
            ResultDelivery resultDelivery = ResultDelivery.INSTANCE;
            Outbox outbox = this.outbox;
            c17172.L$0 = storedRun3;
            c17172.L$1 = str;
            c17172.label = 1;
            str6 = str;
            objSend = resultDelivery.send(outbox, channel, channelPeer, result2, c17172);
            if (objSend == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (WhenMappings.$EnumSwitchMapping$0[((DeliveryState) objSend).ordinal()] == 1) {
                finish(storedRun3, str6);
            }
            return Unit.INSTANCE;
        }
        userText = storedRun.getUserText();
        if (userText == null) {
            userText = storedRun.getGoal();
        }
        str2 = "interrupted:" + storedRun.m7869getIda2qh2mg();
        List<Turn> listTurns = this.conversations.turns(storedRun.getThreadId());
        if (!(listTurns instanceof Collection) || !listTurns.isEmpty()) {
            Iterator<T> it = listTurns.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(((Turn) it.next()).getRunId(), str2)) {
                        storedRun2 = storedRun3;
                    }
                }
            }
        }
        String strTr = UiTextKt.tr(R.string.recover_interrupted_turn, new Object[0]);
        c17172.L$0 = storedRun3;
        c17172.L$1 = channelPeer;
        c17172.L$2 = channel;
        c17172.L$3 = userText;
        c17172.L$4 = str2;
        c17172.L$5 = strTr;
        c17172.label = 2;
        Object objInterruptedSummary = interruptedSummary(storedRun3, userText, c17172);
        if (objInterruptedSummary == coroutine_suspended) {
            return coroutine_suspended;
        }
        storedRun2 = storedRun3;
        str3 = strTr;
        channelPeer2 = channelPeer;
        objSend = objInterruptedSummary;
        Channel channel4 = channel;
        str4 = userText;
        str5 = str2;
        channel2 = channel4;
        ConversationStore.append$default(this.conversations, storedRun2.getThreadId(), new Turn(str4, CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{str3, (String) objSend}), StringUtils.LF, null, null, 0, null, null, 62, null), "failed", null, str5, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16777192, null), null, 4, null);
        channelPeer = channelPeer2;
        Channel channel5 = channel2;
        str2 = str5;
        userText = str4;
        channel = channel5;
        Outbox outbox2 = this.outbox;
        Delivery.Notice notice = new Delivery.Notice(str2, storedRun2.getThreadId(), UiTextKt.tr(R.string.recover_interrupted, StringsKt.take(userText, 40)));
        c17172.L$0 = null;
        c17172.L$1 = null;
        c17172.L$2 = null;
        c17172.L$3 = null;
        c17172.L$4 = null;
        c17172.L$5 = null;
        c17172.label = 3;
        if (outbox2.deliver(channel, channelPeer, notice, c17172) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x005c A[Catch: CancellationException -> 0x0030, Exception -> 0x00a4, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0030, Exception -> 0x00a4, blocks: (B:12:0x002b, B:26:0x0054, B:29:0x005c, B:21:0x0045, B:23:0x0049), top: B:43:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    /* JADX WARN: Code duplicated, block: B:34:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x006c  */
    /* JADX WARN: Code duplicated, block: B:37:0x008c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0090  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object interruptedSummary(StoredRun storedRun, String str, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        String str2;
        List<? extends RunEvent> list;
        List<? extends RunEvent> listEmptyList;
        String strPlain;
        String str3;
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
        Object objEvents = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objEvents);
                String recordId = storedRun.getRecordId();
                if (recordId == null) {
                    return null;
                }
                RunRecords runRecords = this.records;
                if (runRecords != null) {
                    anonymousClass1.L$0 = str;
                    anonymousClass1.label = 1;
                    objEvents = runRecords.events(recordId, anonymousClass1);
                    if (objEvents == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    str2 = str;
                    list = null;
                }
                if (list == null) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list;
                }
                if (!StopSummary.INSTANCE.worthSaying(listEmptyList, null)) {
                    return null;
                }
                strPlain = StopSummary.INSTANCE.plain(str2, listEmptyList, null, this.label, this.appLabel, this.languageTag.invoke());
                String strTake = StringsKt.take(strPlain, 2400);
                if (strPlain.length() > 2400) {
                    str3 = "…";
                } else {
                    str3 = "";
                }
                return strTake + str3;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str4 = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objEvents);
            str = str4;
            list = (List) objEvents;
            str2 = str;
            if (list == null) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = list;
            }
            if (!StopSummary.INSTANCE.worthSaying(listEmptyList, null)) {
                return null;
            }
            strPlain = StopSummary.INSTANCE.plain(str2, listEmptyList, null, this.label, this.appLabel, this.languageTag.invoke());
            String strTake2 = StringsKt.take(strPlain, 2400);
            if (strPlain.length() > 2400) {
                str3 = "…";
            } else {
                str3 = "";
            }
            return strTake2 + str3;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }

    private final void finish(StoredRun run, String reply) {
        this.store.save(run.m7868copyulYrBcw((14207 & 1) != 0 ? run.id : null, (14207 & 2) != 0 ? run.threadId : null, (14207 & 4) != 0 ? run.goal : null, (14207 & 8) != 0 ? run.phase : RunPhase.Ended.INSTANCE, (14207 & 16) != 0 ? run.reply : null, (14207 & 32) != 0 ? run.deliveryId : null, (14207 & 64) != 0 ? run.roundInProgress : false, (14207 & 128) != 0 ? run.triggerWindowKey : null, (14207 & 256) != 0 ? run.runSucceeded : null, (14207 & 512) != 0 ? run.channelPeer : null, (14207 & 1024) != 0 ? run.channelMessageId : null, (14207 & 2048) != 0 ? run.userText : null, (14207 & 4096) != 0 ? run.followUpId : null, (14207 & 8192) != 0 ? run.recordId : null));
        String triggerWindowKey = run.getTriggerWindowKey();
        if (triggerWindowKey != null) {
            if (Intrinsics.areEqual((Object) run.getRunSucceeded(), (Object) false)) {
                this.triggers.actionFailed(triggerWindowKey, reply);
            } else {
                this.triggers.delivered(triggerWindowKey);
            }
        }
    }

    /* JADX INFO: compiled from: RunRecovery.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/task/RunRecovery$Companion;", "", "<init>", "()V", "RECOVERY_SUMMARY_CHARS", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
