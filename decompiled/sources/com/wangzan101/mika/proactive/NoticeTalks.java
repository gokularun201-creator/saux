package com.wangzan101.mika.proactive;

import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.CurrentChat;
import com.wangzan101.mika.core.agent.NoticeTurn;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.proactive.NoticeHint;
import com.wangzan101.mika.core.proactive.NoticeHints;
import com.wangzan101.mika.plugin.PluginErrors;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: NoticeTalks.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001\"BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ<\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u001a\u0010\u0016\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0017H\u0086@¢\u0006\u0002\u0010\u001bJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\u0015J\u001e\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/proactive/NoticeTalks;", "", "store", "Lcom/wangzan101/mika/chat/ConversationStore;", "prefs", "Lcom/wangzan101/mika/proactive/ProactivePrefs;", "zone", "Lkotlin/Function0;", "Ljava/time/ZoneId;", "newId", "", PluginErrors.IO, "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lcom/wangzan101/mika/chat/ConversationStore;Lcom/wangzan101/mika/proactive/ProactivePrefs;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/CoroutineDispatcher;)V", "lock", "Lkotlinx/coroutines/sync/Mutex;", AbstractCircuitBreaker.PROPERTY_NAME, "board", "Lcom/wangzan101/mika/core/proactive/NoticeHints;", "nowMs", "", "draft", "Lkotlin/Function1;", "", "Lcom/wangzan101/mika/core/proactive/NoticeHint;", "Lcom/wangzan101/mika/proactive/NoticeTalks$Draft;", "(Lcom/wangzan101/mika/core/proactive/NoticeHints;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "today", "post", "message", TerminalActivity.EXTRA_TITLE, "dayOf", "ms", "Draft", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoticeTalks {
    public static final int $stable = 8;
    private final CoroutineDispatcher io;
    private final Mutex lock;
    private final Function0<String> newId;
    private final ProactivePrefs prefs;
    private final ConversationStore store;
    private final Function0<ZoneId> zone;

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.NoticeTalks$open$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NoticeTalks.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.NoticeTalks", f = "NoticeTalks.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {89, 54}, m = AbstractCircuitBreaker.PROPERTY_NAME, n = {"board", "draft", "$this$withLock_u24default$iv", "nowMs", "board", "$this$withLock_u24default$iv", "shown", "fresh"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$3"})
    static final class C15691 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C15691(Continuation<? super C15691> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NoticeTalks.this.open(null, 0L, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NoticeTalks(ConversationStore store, ProactivePrefs prefs, Function0<? extends ZoneId> zone, Function0<String> newId, CoroutineDispatcher io2) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(newId, "newId");
        Intrinsics.checkNotNullParameter(io2, "io");
        this.store = store;
        this.prefs = prefs;
        this.zone = zone;
        this.newId = newId;
        this.io = io2;
        this.lock = MutexKt.Mutex$default(false, 1, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.NoticeTalks$1, reason: invalid class name */
    /* JADX INFO: compiled from: NoticeTalks.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<ZoneId> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, ZoneId.class, "systemDefault", "systemDefault()Ljava/time/ZoneId;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ZoneId invoke() {
            return ZoneId.systemDefault();
        }
    }

    public /* synthetic */ NoticeTalks(ConversationStore conversationStore, ProactivePrefs proactivePrefs, AnonymousClass1 anonymousClass1, Function0 function0, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(conversationStore, proactivePrefs, (i & 4) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1, (i & 8) != 0 ? new Function0() { // from class: com.wangzan101.mika.proactive.NoticeTalks$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NoticeTalks._init_$lambda$0();
            }
        } : function0, (i & 16) != 0 ? Dispatchers.getIO() : coroutineDispatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$0() {
        return UUID.randomUUID().toString();
    }

    /* JADX INFO: compiled from: NoticeTalks.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/proactive/NoticeTalks$Draft;", "", "message", "", TerminalActivity.EXTRA_TITLE, "shown", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getMessage", "()Ljava/lang/String;", "getTitle", "getShown", "()I", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Draft {
        public static final int $stable = 0;
        private final String message;
        private final int shown;
        private final String title;

        public Draft(String message, String title, int i) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(title, "title");
            this.message = message;
            this.title = title;
            this.shown = i;
        }

        public final String getMessage() {
            return this.message;
        }

        public final int getShown() {
            return this.shown;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object open(NoticeHints noticeHints, long j, Function1<? super List<NoticeHint>, Draft> function1, Continuation<? super String> continuation) throws Throwable {
        C15691 c15691;
        long j2;
        Mutex mutex;
        NoticeHints noticeHints2;
        Function1<? super List<NoticeHint>, Draft> function2;
        Mutex mutex2;
        Ref.IntRef intRef;
        NoticeHints noticeHints3;
        List list;
        Object obj;
        if (continuation instanceof C15691) {
            c15691 = (C15691) continuation;
            if ((c15691.label & Integer.MIN_VALUE) != 0) {
                c15691.label -= Integer.MIN_VALUE;
            } else {
                c15691 = new C15691(continuation);
            }
        } else {
            c15691 = new C15691(continuation);
        }
        C15691 c15692 = c15691;
        Object objWithContext = c15692.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15692.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objWithContext);
                Mutex mutex3 = this.lock;
                c15692.L$0 = noticeHints;
                c15692.L$1 = function1;
                c15692.L$2 = mutex3;
                j2 = j;
                c15692.J$0 = j2;
                c15692.label = 1;
                if (mutex3.lock(null, c15692) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = mutex3;
                noticeHints2 = noticeHints;
                function2 = function1;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list = (List) c15692.L$3;
                    intRef = (Ref.IntRef) c15692.L$2;
                    mutex2 = (Mutex) c15692.L$1;
                    noticeHints3 = (NoticeHints) c15692.L$0;
                    try {
                        ResultKt.throwOnFailure(objWithContext);
                        try {
                            noticeHints3.markSeen(CollectionsKt.take(list, intRef.element));
                            String str = (String) objWithContext;
                            mutex2.unlock(null);
                            return str;
                        } catch (Throwable th) {
                            th = th;
                            obj = null;
                            mutex2.unlock(obj);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        obj = null;
                        mutex2.unlock(obj);
                        throw th;
                    }
                }
                long j3 = c15692.J$0;
                Mutex mutex4 = (Mutex) c15692.L$2;
                Function1<? super List<NoticeHint>, Draft> function3 = (Function1) c15692.L$1;
                NoticeHints noticeHints4 = (NoticeHints) c15692.L$0;
                ResultKt.throwOnFailure(objWithContext);
                mutex = mutex4;
                noticeHints2 = noticeHints4;
                function2 = function3;
                j2 = j3;
            }
            List<NoticeHint> list2 = noticeHints2.getState().getValue().getList();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list2) {
                try {
                    if (!((NoticeHint) obj2).getSeen()) {
                        arrayList.add(obj2);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    obj = null;
                    mutex2 = mutex;
                    mutex2.unlock(obj);
                    throw th;
                }
            }
            ArrayList arrayList2 = arrayList;
            Ref.IntRef intRef2 = new Ref.IntRef();
            CoroutineDispatcher coroutineDispatcher = this.io;
            NoticeTalks$open$2$1 noticeTalks$open$2$1 = new NoticeTalks$open$2$1(function2, arrayList2, this, j2, intRef2, null);
            c15692.L$0 = noticeHints2;
            c15692.L$1 = mutex;
            c15692.L$2 = intRef2;
            c15692.L$3 = arrayList2;
            c15692.label = 2;
            objWithContext = BuildersKt.withContext(coroutineDispatcher, noticeTalks$open$2$1, c15692);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            intRef = intRef2;
            noticeHints3 = noticeHints2;
            mutex2 = mutex;
            list = arrayList2;
            noticeHints3.markSeen(CollectionsKt.take(list, intRef.element));
            String str2 = (String) objWithContext;
            mutex2.unlock(null);
            return str2;
        } catch (Throwable th4) {
            th = th4;
            mutex2 = mutex;
            obj = null;
            mutex2.unlock(obj);
            throw th;
        }
    }

    public final synchronized String today(long nowMs) {
        String first;
        Pair<String, Long> hintTalk = this.prefs.getHintTalk();
        first = null;
        if (hintTalk != null) {
            String strComponent1 = hintTalk.component1();
            if (hintTalk.component2().longValue() != dayOf(nowMs) || this.store.turns(strComponent1).isEmpty()) {
                hintTalk = null;
            }
            if (hintTalk != null) {
                first = hintTalk.getFirst();
            }
        }
        return first;
    }

    public final synchronized String post(String message, String title, long nowMs) {
        String str;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(title, "title");
        String str2 = today(nowMs);
        String strNewConversation = str2 == null ? this.store.newConversation() : str2;
        ConversationStore.append$default(this.store, strNewConversation, new Turn("", message, "succeeded", null, NoticeTurn.RUN_PREFIX + ((Object) this.newId.invoke()), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16777192, null), null, 4, null);
        if (str2 == null) {
            str = strNewConversation;
            this.store.setTitle(str, title);
            this.prefs.setHintTalk(TuplesKt.to(str, Long.valueOf(dayOf(nowMs))));
        } else {
            str = strNewConversation;
        }
        this.store.setCurrent(new CurrentChat.Open(str));
        return str;
    }

    private final long dayOf(long ms) {
        return Instant.ofEpochMilli(ms).atZone(this.zone.invoke()).toLocalDate().toEpochDay();
    }
}
