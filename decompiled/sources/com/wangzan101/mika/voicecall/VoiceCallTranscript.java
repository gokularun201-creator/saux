package com.wangzan101.mika.voicecall;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.core.agent.DeskTurn;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.SendChannel;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: VoiceCallTranscript.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001;BÏ\u0001\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012F\u0010\u0005\u001aB\b\u0001\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0002\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0004\u0012H\b\u0002\u0010\u0012\u001aB\b\u0001\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0002\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u000e\u0010+\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u000eJ\u000e\u0010-\u001a\u00020\f2\u0006\u0010.\u001a\u00020\u0004J\u000e\u0010/\u001a\u00020\f2\u0006\u0010.\u001a\u00020\u0004J\u000e\u00100\u001a\u00020\f2\u0006\u00101\u001a\u00020\u0004J\u0010\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020$H\u0002J\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001d05J\u0018\u00106\u001a\u00020\f2\b\b\u0002\u00107\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u00108J\u0010\u00109\u001a\u00020 2\u0006\u0010\n\u001a\u00020\u001dH\u0002J\u0010\u0010:\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u001dH\u0002R\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000RP\u0010\u0005\u001aB\b\u0001\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0002\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019RP\u0010\u0012\u001aB\b\u0001\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0002\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u000e\u0010\u001a\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020$0#0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010(\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010)R\u0010\u0010*\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceCallTranscript;", "", TerminalActivity.EXTRA_CONVERSATION, "Lkotlin/Function0;", "", "appendTurn", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "Lcom/wangzan101/mika/core/agent/Turn;", "turn", "Lkotlin/coroutines/Continuation;", "", "nowMillis", "", "writeScope", "Lkotlinx/coroutines/CoroutineScope;", "callId", "recordCall", "Lcom/wangzan101/mika/chat/ConversationCall;", NotificationCompat.CATEGORY_CALL, "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;Lkotlin/jvm/functions/Function3;)V", "Lkotlin/jvm/functions/Function3;", "getCallId", "()Ljava/lang/String;", "lock", "done", "", "Lcom/wangzan101/mika/voicecall/VoiceCallTranscript$Turn;", AbstractCircuitBreaker.PROPERTY_NAME, AppsAfterTask.KEY_CLOSED, "", "queue", "Lkotlinx/coroutines/channels/Channel;", "Lkotlin/Pair;", "", "writer", "Lkotlinx/coroutines/Job;", "written", "connectedAt", "Ljava/lang/Long;", "startWrite", "onConnected", MainScreenWatch.KEY_AT, "onUser", "text", "onAssistant", "onTask", "taskId", "handOver", "index", "turns", "", AppAfterTask.CLOSE, "endReason", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "worthWriting", "chatTurn", "Turn", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceCallTranscript {
    public static final int $stable = 8;
    private final Function3<String, com.wangzan101.mika.core.agent.Turn, Continuation<? super Unit>, Object> appendTurn;
    private final String callId;
    private boolean closed;
    private Long connectedAt;
    private final Function0<String> conversationId;
    private final List<Turn> done;
    private final Object lock;
    private final Function0<Long> nowMillis;
    private Turn open;
    private final Channel<Pair<String, Integer>> queue;
    private final Function3<String, ConversationCall, Continuation<? super Unit>, Object> recordCall;
    private Job startWrite;
    private final CoroutineScope writeScope;
    private Job writer;
    private volatile int written;

    /* JADX WARN: Multi-variable type inference failed */
    public VoiceCallTranscript(Function0<String> conversationId, Function3<? super String, ? super com.wangzan101.mika.core.agent.Turn, ? super Continuation<? super Unit>, ? extends Object> appendTurn, Function0<Long> nowMillis, CoroutineScope coroutineScope, String callId, Function3<? super String, ? super ConversationCall, ? super Continuation<? super Unit>, ? extends Object> recordCall) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(appendTurn, "appendTurn");
        Intrinsics.checkNotNullParameter(nowMillis, "nowMillis");
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(recordCall, "recordCall");
        this.conversationId = conversationId;
        this.appendTurn = appendTurn;
        this.nowMillis = nowMillis;
        this.writeScope = coroutineScope;
        this.callId = callId;
        this.recordCall = recordCall;
        this.lock = new Object();
        this.done = new ArrayList();
        this.queue = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallTranscript$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceCallTranscript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public /* synthetic */ VoiceCallTranscript(Function0 function0, Function3 function3, AnonymousClass1 anonymousClass1, CoroutineScope coroutineScope, String str, AnonymousClass2 anonymousClass2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, function3, (i & 4) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1, (i & 8) != 0 ? null : coroutineScope, (i & 16) != 0 ? UUID.randomUUID().toString() : str, (i & 32) != 0 ? new AnonymousClass2(null) : anonymousClass2);
    }

    public final String getCallId() {
        return this.callId;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallTranscript$2, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceCallTranscript.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "<unused var>", "", "Lcom/wangzan101/mika/chat/ConversationCall;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallTranscript$2", f = "VoiceCallTranscript.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<String, ConversationCall, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(String str, ConversationCall conversationCall, Continuation<? super Unit> continuation) {
            return new AnonymousClass2(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: VoiceCallTranscript.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceCallTranscript$Turn;", "", "question", "", TaskService.EXTRA_ANSWER, MainScreenWatch.KEY_AT, "", "tasks", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/util/List;)V", "getQuestion", "()Ljava/lang/String;", "getAnswer", "getAt", "()J", "getTasks", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Turn {
        public static final int $stable = 8;
        private final String answer;
        private final long at;
        private final String question;
        private final List<String> tasks;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Turn copy$default(Turn turn, String str, String str2, long j, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = turn.question;
            }
            if ((i & 2) != 0) {
                str2 = turn.answer;
            }
            String str3 = str2;
            if ((i & 4) != 0) {
                j = turn.at;
            }
            long j2 = j;
            if ((i & 8) != 0) {
                list = turn.tasks;
            }
            return turn.copy(str, str3, j2, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getQuestion() {
            return this.question;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAnswer() {
            return this.answer;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getAt() {
            return this.at;
        }

        public final List<String> component4() {
            return this.tasks;
        }

        public final Turn copy(String question, String answer, long at, List<String> tasks) {
            Intrinsics.checkNotNullParameter(question, "question");
            Intrinsics.checkNotNullParameter(answer, "answer");
            Intrinsics.checkNotNullParameter(tasks, "tasks");
            return new Turn(question, answer, at, tasks);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Turn)) {
                return false;
            }
            Turn turn = (Turn) other;
            return Intrinsics.areEqual(this.question, turn.question) && Intrinsics.areEqual(this.answer, turn.answer) && this.at == turn.at && Intrinsics.areEqual(this.tasks, turn.tasks);
        }

        public int hashCode() {
            return (((((this.question.hashCode() * 31) + this.answer.hashCode()) * 31) + Long.hashCode(this.at)) * 31) + this.tasks.hashCode();
        }

        public String toString() {
            return "Turn(question=" + this.question + ", answer=" + this.answer + ", at=" + this.at + ", tasks=" + this.tasks + ")";
        }

        public Turn(String question, String answer, long j, List<String> tasks) {
            Intrinsics.checkNotNullParameter(question, "question");
            Intrinsics.checkNotNullParameter(answer, "answer");
            Intrinsics.checkNotNullParameter(tasks, "tasks");
            this.question = question;
            this.answer = answer;
            this.at = j;
            this.tasks = tasks;
        }

        public /* synthetic */ Turn(String str, String str2, long j, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, j, (i & 8) != 0 ? CollectionsKt.emptyList() : list);
        }

        public final String getAnswer() {
            return this.answer;
        }

        public final long getAt() {
            return this.at;
        }

        public final String getQuestion() {
            return this.question;
        }

        public final List<String> getTasks() {
            return this.tasks;
        }
    }

    public final void onConnected(long at) {
        CoroutineScope coroutineScope;
        synchronized (this.lock) {
            if (!this.closed && this.connectedAt == null) {
                this.connectedAt = Long.valueOf(at);
                ConversationCall conversationCall = new ConversationCall(this.callId, at, (Long) null, (String) null, false, 28, (DefaultConstructorMarker) null);
                String strInvoke = this.conversationId.invoke();
                if (strInvoke == null || (coroutineScope = this.writeScope) == null) {
                    return;
                }
                this.startWrite = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C18721(strInvoke, conversationCall, null), 3, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallTranscript$onConnected$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCallTranscript.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallTranscript$onConnected$1", f = "VoiceCallTranscript.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
    static final class C18721 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ ConversationCall $record;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18721(String str, ConversationCall conversationCall, Continuation<? super C18721> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$record = conversationCall;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoiceCallTranscript.this.new C18721(this.$id, this.$record, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C18721) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallTranscript$onConnected$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: VoiceCallTranscript.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallTranscript$onConnected$1$1", f = "VoiceCallTranscript.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
        static final class C03211 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $id;
            final /* synthetic */ ConversationCall $record;
            int label;
            final /* synthetic */ VoiceCallTranscript this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C03211(VoiceCallTranscript voiceCallTranscript, String str, ConversationCall conversationCall, Continuation<? super C03211> continuation) {
                super(2, continuation);
                this.this$0 = voiceCallTranscript;
                this.$id = str;
                this.$record = conversationCall;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03211(this.this$0, this.$id, this.$record, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C03211) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function3 function3 = this.this$0.recordCall;
                    String str = this.$id;
                    ConversationCall conversationCall = this.$record;
                    this.label = 1;
                    if (function3.invoke(str, conversationCall, this) == coroutine_suspended) {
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (BuildersKt.withContext(NonCancellable.INSTANCE, new C03211(VoiceCallTranscript.this, this.$id, this.$record, null), this) == coroutine_suspended) {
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

    public final void onUser(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (StringsKt.isBlank(text)) {
            return;
        }
        synchronized (this.lock) {
            if (this.closed) {
                return;
            }
            Turn turn = this.open;
            if (turn != null) {
                this.done.add(turn);
                handOver(CollectionsKt.getLastIndex(this.done));
            }
            this.open = new Turn(StringsKt.trim((CharSequence) text).toString(), "", this.nowMillis.invoke().longValue(), null, 8, null);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void onAssistant(String text) {
        String string;
        Turn turnCopy$default;
        Intrinsics.checkNotNullParameter(text, "text");
        if (StringsKt.isBlank(text)) {
            return;
        }
        synchronized (this.lock) {
            if (this.closed) {
                return;
            }
            Turn turn = this.open;
            if (turn == null) {
                turnCopy$default = new Turn("", StringsKt.trim((CharSequence) text).toString(), this.nowMillis.invoke().longValue(), null, 8, null);
            } else {
                if (turn.getAnswer().length() == 0) {
                    string = StringsKt.trim((CharSequence) text).toString();
                } else {
                    string = turn.getAnswer() + StringUtils.LF + StringsKt.trim((CharSequence) text).toString();
                }
                turnCopy$default = Turn.copy$default(turn, null, string, 0L, null, 13, null);
            }
            this.open = turnCopy$default;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void onTask(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        synchronized (this.lock) {
            if (this.closed) {
                return;
            }
            Turn turn = this.open;
            if (turn == null) {
                return;
            }
            if (!turn.getTasks().contains(taskId)) {
                this.open = Turn.copy$default(turn, null, null, 0L, CollectionsKt.plus((Collection<? extends String>) turn.getTasks(), taskId), 7, null);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void handOver(int index) {
        String strInvoke;
        CoroutineScope coroutineScope = this.writeScope;
        if (coroutineScope == null || (strInvoke = this.conversationId.invoke()) == null) {
            return;
        }
        if (this.writer == null) {
            this.writer = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C18711(null), 3, null);
        }
        this.queue.mo11252trySendJP2dKIU(TuplesKt.to(strInvoke, Integer.valueOf(index)));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallTranscript$handOver$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCallTranscript.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallTranscript$handOver$1", f = "VoiceCallTranscript.kt", i = {1}, l = {106, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR}, m = "invokeSuspend", n = {"i"}, s = {"I$0"})
    static final class C18711 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        int label;

        C18711(Continuation<? super C18711> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoiceCallTranscript.this.new C18711(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C18711) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0044 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x0045  */
        /* JADX WARN: Code duplicated, block: B:17:0x004f  */
        /* JADX WARN: Code duplicated, block: B:23:0x0081  */
        /* JADX WARN: Code duplicated, block: B:25:0x009e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:26:0x009f  */
        /* JADX WARN: Code duplicated, block: B:34:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007f -> B:28:0x00a1). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009f -> B:27:0x00a0). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2a
                if (r1 == r3) goto L21
                if (r1 != r2) goto L19
                int r1 = r10.I$0
                java.lang.Object r4 = r10.L$0
                kotlinx.coroutines.channels.ChannelIterator r4 = (kotlinx.coroutines.channels.ChannelIterator) r4
                kotlin.ResultKt.throwOnFailure(r11)
                goto La0
            L19:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L21:
                java.lang.Object r1 = r10.L$0
                kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
                kotlin.ResultKt.throwOnFailure(r11)
                r4 = r1
                goto L47
            L2a:
                kotlin.ResultKt.throwOnFailure(r11)
                com.wangzan101.mika.voicecall.VoiceCallTranscript r11 = com.wangzan101.mika.voicecall.VoiceCallTranscript.this
                kotlinx.coroutines.channels.Channel r11 = com.wangzan101.mika.voicecall.VoiceCallTranscript.access$getQueue$p(r11)
                kotlinx.coroutines.channels.ChannelIterator r11 = r11.iterator()
            L37:
                r1 = r10
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r10.L$0 = r11
                r10.label = r3
                java.lang.Object r1 = r11.hasNext(r1)
                if (r1 != r0) goto L45
                return r0
            L45:
                r4 = r11
                r11 = r1
            L47:
                java.lang.Boolean r11 = (java.lang.Boolean) r11
                boolean r11 = r11.booleanValue()
                if (r11 == 0) goto Lac
                java.lang.Object r11 = r4.next()
                kotlin.Pair r11 = (kotlin.Pair) r11
                java.lang.Object r1 = r11.component1()
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object r11 = r11.component2()
                java.lang.Number r11 = (java.lang.Number) r11
                int r11 = r11.intValue()
                com.wangzan101.mika.voicecall.VoiceCallTranscript r5 = com.wangzan101.mika.voicecall.VoiceCallTranscript.this
                java.lang.Object r5 = com.wangzan101.mika.voicecall.VoiceCallTranscript.access$getLock$p(r5)
                com.wangzan101.mika.voicecall.VoiceCallTranscript r6 = com.wangzan101.mika.voicecall.VoiceCallTranscript.this
                monitor-enter(r5)
                java.util.List r6 = com.wangzan101.mika.voicecall.VoiceCallTranscript.access$getDone$p(r6)     // Catch: java.lang.Throwable -> La9
                java.lang.Object r6 = r6.get(r11)     // Catch: java.lang.Throwable -> La9
                com.wangzan101.mika.voicecall.VoiceCallTranscript$Turn r6 = (com.wangzan101.mika.voicecall.VoiceCallTranscript.Turn) r6     // Catch: java.lang.Throwable -> La9
                monitor-exit(r5)
                com.wangzan101.mika.voicecall.VoiceCallTranscript r5 = com.wangzan101.mika.voicecall.VoiceCallTranscript.this
                boolean r5 = com.wangzan101.mika.voicecall.VoiceCallTranscript.access$worthWriting(r5, r6)
                if (r5 == 0) goto La1
                kotlinx.coroutines.NonCancellable r5 = kotlinx.coroutines.NonCancellable.INSTANCE
                kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
                com.wangzan101.mika.voicecall.VoiceCallTranscript$handOver$1$1 r7 = new com.wangzan101.mika.voicecall.VoiceCallTranscript$handOver$1$1
                com.wangzan101.mika.voicecall.VoiceCallTranscript r8 = com.wangzan101.mika.voicecall.VoiceCallTranscript.this
                r9 = 0
                r7.<init>(r8, r1, r6, r9)
                kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
                r1 = r10
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r10.L$0 = r4
                r10.I$0 = r11
                r10.label = r2
                java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r5, r7, r1)
                if (r1 != r0) goto L9f
                return r0
            L9f:
                r1 = r11
            La0:
                r11 = r1
            La1:
                com.wangzan101.mika.voicecall.VoiceCallTranscript r1 = com.wangzan101.mika.voicecall.VoiceCallTranscript.this
                int r11 = r11 + r3
                com.wangzan101.mika.voicecall.VoiceCallTranscript.access$setWritten$p(r1, r11)
                r11 = r4
                goto L37
            La9:
                r10 = move-exception
                monitor-exit(r5)
                throw r10
            Lac:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voicecall.VoiceCallTranscript.C18711.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallTranscript$handOver$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: VoiceCallTranscript.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallTranscript$handOver$1$1", f = "VoiceCallTranscript.kt", i = {}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR}, m = "invokeSuspend", n = {}, s = {})
        static final class C03201 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $conversation;
            final /* synthetic */ Turn $turn;
            int label;
            final /* synthetic */ VoiceCallTranscript this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C03201(VoiceCallTranscript voiceCallTranscript, String str, Turn turn, Continuation<? super C03201> continuation) {
                super(2, continuation);
                this.this$0 = voiceCallTranscript;
                this.$conversation = str;
                this.$turn = turn;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03201(this.this$0, this.$conversation, this.$turn, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C03201) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function3 function3 = this.this$0.appendTurn;
                    String str = this.$conversation;
                    com.wangzan101.mika.core.agent.Turn turnChatTurn = this.this$0.chatTurn(this.$turn);
                    this.label = 1;
                    if (function3.invoke(str, turnChatTurn, this) == coroutine_suspended) {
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

    public final List<Turn> turns() {
        List<Turn> listPlus;
        synchronized (this.lock) {
            listPlus = CollectionsKt.plus((Collection) this.done, (Iterable) CollectionsKt.listOfNotNull(this.open));
        }
        return listPlus;
    }

    public static /* synthetic */ Object close$default(VoiceCallTranscript voiceCallTranscript, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ConversationCall.END_HANGUP;
        }
        return voiceCallTranscript.close(str, continuation);
    }

    public final Object close(String str, Continuation<? super Unit> continuation) {
        synchronized (this.lock) {
            if (this.closed) {
                return Unit.INSTANCE;
            }
            this.closed = true;
            SendChannel.DefaultImpls.close$default(this.queue, null, 1, null);
            Pair pair = TuplesKt.to(this.writer, this.conversationId.invoke());
            Object objWithContext = BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass3((Job) pair.component1(), (String) pair.component2(), this, this.nowMillis.invoke().longValue(), str, null), continuation);
            return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallTranscript$close$3, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceCallTranscript.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallTranscript$close$3", f = "VoiceCallTranscript.kt", i = {2}, l = {136, 138, 141, 142}, m = "invokeSuspend", n = {RootControl.KEY_START}, s = {"J$0"})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $endReason;
        final /* synthetic */ long $endedAt;
        final /* synthetic */ String $id;
        final /* synthetic */ Job $writing;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ VoiceCallTranscript this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Job job, String str, VoiceCallTranscript voiceCallTranscript, long j, String str2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$writing = job;
            this.$id = str;
            this.this$0 = voiceCallTranscript;
            this.$endedAt = j;
            this.$endReason = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$writing, this.$id, this.this$0, this.$endedAt, this.$endReason, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:37:0x00cd  */
        /* JADX WARN: Code duplicated, block: B:39:0x00d9  */
        /* JADX WARN: Code duplicated, block: B:41:0x00ec A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:42:0x00ed  */
        /* JADX WARN: Code duplicated, block: B:44:0x00f0  */
        /* JADX WARN: Code duplicated, block: B:47:0x0116  */
        /* JADX WARN: Code duplicated, block: B:50:0x0121  */
        /* JADX WARN: Code duplicated, block: B:53:0x012b  */
        /* JADX WARN: Code duplicated, block: B:58:0x014c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:61:0x0150  */
        /* JADX WARN: Code duplicated, block: B:63:0x011f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:64:0x0137 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:65:? A[LOOP:0: B:51:0x0125->B:65:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:66:0x00c4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:69:? A[LOOP:1: B:30:0x00a2->B:69:?, LOOP_END, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            VoiceCallTranscript voiceCallTranscript;
            Iterator it;
            Long l;
            long jLongValue;
            Job job;
            long j;
            long j2;
            Function3 function3;
            com.wangzan101.mika.core.agent.Turn turnChatTurn;
            Function3 function4;
            String str2;
            List<Turn> listTurns;
            VoiceCallTranscript voiceCallTranscript2;
            Iterator<T> it2;
            boolean z;
            ConversationCall conversationCall;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    it = (Iterator) this.L$2;
                    str = (String) this.L$1;
                    voiceCallTranscript = (VoiceCallTranscript) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    while (it.hasNext()) {
                        Turn turn = (Turn) it.next();
                        function3 = voiceCallTranscript.appendTurn;
                        turnChatTurn = voiceCallTranscript.chatTurn(turn);
                        this.L$0 = voiceCallTranscript;
                        this.L$1 = str;
                        this.L$2 = it;
                        this.label = 2;
                        if (function3.invoke(str, turnChatTurn, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    l = this.this$0.connectedAt;
                    if (l != null) {
                        return Unit.INSTANCE;
                    }
                    jLongValue = l.longValue();
                    job = this.this$0.startWrite;
                    if (job != null) {
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.J$0 = jLongValue;
                        this.label = 3;
                        if (job.join(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        j2 = jLongValue;
                        j = j2;
                    } else {
                        j = jLongValue;
                    }
                    function4 = this.this$0.recordCall;
                    str2 = this.$id;
                    String callId = this.this$0.getCallId();
                    Long lBoxLong = Boxing.boxLong(this.$endedAt);
                    String str3 = this.$endReason;
                    listTurns = this.this$0.turns();
                    voiceCallTranscript2 = this.this$0;
                    if (listTurns instanceof Collection) {
                        it2 = listTurns.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z = false;
                                break;
                            }
                            if (voiceCallTranscript2.worthWriting((Turn) it2.next())) {
                                z = true;
                                break;
                            }
                        }
                    } else {
                        it2 = listTurns.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z = false;
                                break;
                            }
                            if (voiceCallTranscript2.worthWriting((Turn) it2.next())) {
                                z = true;
                                break;
                            }
                        }
                    }
                    conversationCall = new ConversationCall(callId, j, lBoxLong, str3, z);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 4;
                    if (function4.invoke(str2, conversationCall, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 3) {
                    j2 = this.J$0;
                    ResultKt.throwOnFailure(obj);
                    j = j2;
                    function4 = this.this$0.recordCall;
                    str2 = this.$id;
                    String callId2 = this.this$0.getCallId();
                    Long lBoxLong2 = Boxing.boxLong(this.$endedAt);
                    String str4 = this.$endReason;
                    listTurns = this.this$0.turns();
                    voiceCallTranscript2 = this.this$0;
                    if ((listTurns instanceof Collection) || !listTurns.isEmpty()) {
                        it2 = listTurns.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z = false;
                                break;
                            }
                            if (voiceCallTranscript2.worthWriting((Turn) it2.next())) {
                                z = true;
                                break;
                            }
                        }
                    } else {
                        z = false;
                        break;
                    }
                    conversationCall = new ConversationCall(callId2, j, lBoxLong2, str4, z);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 4;
                    if (function4.invoke(str2, conversationCall, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            Job job2 = this.$writing;
            if (job2 != null) {
                this.label = 1;
                if (job2.join(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (this.$id == null) {
                return Unit.INSTANCE;
            }
            List listDrop = CollectionsKt.drop(this.this$0.turns(), this.this$0.written);
            VoiceCallTranscript voiceCallTranscript3 = this.this$0;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listDrop) {
                if (voiceCallTranscript3.worthWriting((Turn) obj2)) {
                    arrayList.add(obj2);
                }
            }
            VoiceCallTranscript voiceCallTranscript4 = this.this$0;
            str = this.$id;
            Iterator it3 = arrayList.iterator();
            voiceCallTranscript = voiceCallTranscript4;
            it = it3;
            while (it.hasNext()) {
                Turn turn2 = (Turn) it.next();
                function3 = voiceCallTranscript.appendTurn;
                turnChatTurn = voiceCallTranscript.chatTurn(turn2);
                this.L$0 = voiceCallTranscript;
                this.L$1 = str;
                this.L$2 = it;
                this.label = 2;
                if (function3.invoke(str, turnChatTurn, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            l = this.this$0.connectedAt;
            if (l != null) {
                return Unit.INSTANCE;
            }
            jLongValue = l.longValue();
            job = this.this$0.startWrite;
            if (job != null) {
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.J$0 = jLongValue;
                this.label = 3;
                if (job.join(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                j2 = jLongValue;
                j = j2;
            } else {
                j = jLongValue;
            }
            function4 = this.this$0.recordCall;
            str2 = this.$id;
            String callId3 = this.this$0.getCallId();
            Long lBoxLong3 = Boxing.boxLong(this.$endedAt);
            String str5 = this.$endReason;
            listTurns = this.this$0.turns();
            voiceCallTranscript2 = this.this$0;
            if (listTurns instanceof Collection) {
                it2 = listTurns.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    if (voiceCallTranscript2.worthWriting((Turn) it2.next())) {
                        z = true;
                        break;
                    }
                }
            } else {
                it2 = listTurns.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    if (voiceCallTranscript2.worthWriting((Turn) it2.next())) {
                        z = true;
                        break;
                    }
                }
            }
            conversationCall = new ConversationCall(callId3, j, lBoxLong3, str5, z);
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 4;
            if (function4.invoke(str2, conversationCall, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean worthWriting(Turn turn) {
        return (StringsKt.isBlank(turn.getQuestion()) || (StringsKt.isBlank(turn.getAnswer()) && turn.getTasks().isEmpty())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.wangzan101.mika.core.agent.Turn chatTurn(Turn turn) {
        return new com.wangzan101.mika.core.agent.Turn(turn.getQuestion(), turn.getAnswer(), DeskTurn.STATUS, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(turn.getAt()), null, null, null, turn.getTasks(), this.callId, 3932152, null);
    }
}
