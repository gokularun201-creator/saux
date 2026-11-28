package com.wangzan101.mika.core.frontdesk;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: DeskToolExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0082@¢\u0006\u0002\u0010\u001bJS\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f23\u0010\u001f\u001a/\b\u0001\u0012\u0013\u0012\u00110\f¢\u0006\f\b!\u0012\b\b\u0017\u0012\u0004\b\b(\"\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0#\u0012\u0006\u0012\u0004\u0018\u00010\u00010 H\u0086@¢\u0006\u0002\u0010$J\u001a\u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u000f2\b\b\u0002\u0010'\u001a\u00020\fH\u0002J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\fH\u0002J+\u0010+\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0018\u0010,\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00160 H\u0082\bJ\u0010\u0010-\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0002J\u0012\u0010.\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0018\u001a\u00020\u0016H\u0002J\u0012\u0010/\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0018\u001a\u00020\u0016H\u0002J\u0010\u00100\u001a\u00020\u00162\u0006\u00101\u001a\u00020)H\u0002J\b\u00102\u001a\u00020\u0016H\u0002J\u0010\u00103\u001a\u00020\u00162\u0006\u00104\u001a\u00020\fH\u0002J\u0016\u00105\u001a\u0004\u0018\u00010\f*\u00020\u00162\u0006\u00106\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/DeskToolExecutor;", "", "tasks", "Lcom/wangzan101/mika/core/frontdesk/DeskTaskPort;", "ledger", "Lcom/wangzan101/mika/core/frontdesk/DeskLedger;", "words", "Lcom/wangzan101/mika/core/frontdesk/DeskWords;", "clock", "Lkotlin/Function0;", "", TerminalActivity.EXTRA_CONVERSATION, "", "onDispatched", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/frontdesk/DeskTaskEntry;", "", "<init>", "(Lcom/wangzan101/mika/core/frontdesk/DeskTaskPort;Lcom/wangzan101/mika/core/frontdesk/DeskLedger;Lcom/wangzan101/mika/core/frontdesk/DeskWords;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "dispatching", "Lkotlinx/coroutines/sync/Mutex;", "execute", "Lkotlinx/serialization/json/JsonObject;", "name", "args", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatch", "(Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatchWithFiles", "typed", TerminalActivity.EXTRA_TITLE, "prepare", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "child", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "record", "entry", "asked", "isUnfinished", "", "taskId", "withVerifiedTask", "action", "cancel", "knownTask", "verifiedWords", HelperHandoff.KEY_ACCEPTED, "ok", "wordsRejected", NotificationCompat.CATEGORY_STATUS, "value", "string", "key", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeskToolExecutor {
    private final Function0<Long> clock;
    private final String conversationId;
    private final Mutex dispatching;
    private final DeskLedger ledger;
    private final Function1<DeskTaskEntry, Unit> onDispatched;
    private final DeskTaskPort tasks;
    private final DeskWords words;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.frontdesk.DeskToolExecutor$dispatch$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeskToolExecutor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.frontdesk.DeskToolExecutor", f = "DeskToolExecutor.kt", i = {0, 0, 0, 0, 0}, l = {143}, m = "dispatch", n = {"words", AppsAfterTask.KEY_NOTE, TerminalActivity.EXTRA_TITLE, "asked", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeskToolExecutor.this.dispatch(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.frontdesk.DeskToolExecutor$dispatchWithFiles$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeskToolExecutor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.frontdesk.DeskToolExecutor", f = "DeskToolExecutor.kt", i = {0, 0}, l = {83}, m = "dispatchWithFiles", n = {TerminalActivity.EXTRA_TITLE, "words"}, s = {"L$0", "L$1"})
    static final class C13621 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C13621(Continuation<? super C13621> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeskToolExecutor.this.dispatchWithFiles(null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DeskToolExecutor(DeskTaskPort tasks, DeskLedger ledger, DeskWords words, Function0<Long> clock, String conversationId, Function1<? super DeskTaskEntry, Unit> onDispatched) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Intrinsics.checkNotNullParameter(ledger, "ledger");
        Intrinsics.checkNotNullParameter(words, "words");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(onDispatched, "onDispatched");
        this.tasks = tasks;
        this.ledger = ledger;
        this.words = words;
        this.clock = clock;
        this.conversationId = conversationId;
        this.onDispatched = onDispatched;
        this.dispatching = MutexKt.Mutex$default(false, 1, null);
    }

    public /* synthetic */ DeskToolExecutor(DeskTaskPort deskTaskPort, DeskLedger deskLedger, DeskWords deskWords, Function0 function0, String str, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(deskTaskPort, deskLedger, deskWords, function0, str, (i & 32) != 0 ? new Function1() { // from class: com.wangzan101.mika.core.frontdesk.DeskToolExecutor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeskToolExecutor._init_$lambda$0((DeskTaskEntry) obj);
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(DeskTaskEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Object execute(String str, JsonObject jsonObject, Continuation<? super JsonObject> continuation) {
        switch (str.hashCode()) {
            case -2116983254:
                if (str.equals(DeskTools.DISPATCH)) {
                    return dispatch(jsonObject, continuation);
                }
                break;
            case -1571636182:
                if (str.equals(DeskTools.CANCEL)) {
                    return cancel(jsonObject);
                }
                break;
            case -311503514:
                if (str.equals(DeskTools.ANSWER)) {
                    String strKnownTask = knownTask(jsonObject);
                    if (strKnownTask == null) {
                        return status("unknown_task");
                    }
                    String strVerifiedWords = verifiedWords(jsonObject);
                    return strVerifiedWords == null ? wordsRejected() : accepted(this.tasks.answer(strKnownTask, strVerifiedWords));
                }
                break;
            case 164668203:
                if (str.equals(DeskTools.ADD)) {
                    String strKnownTask2 = knownTask(jsonObject);
                    if (strKnownTask2 == null) {
                        return status("unknown_task");
                    }
                    String strVerifiedWords2 = verifiedWords(jsonObject);
                    return strVerifiedWords2 == null ? wordsRejected() : accepted(this.tasks.steer(strKnownTask2, strVerifiedWords2));
                }
                break;
        }
        return status("unsupported");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x0089  */
    /* JADX WARN: Code duplicated, block: B:58:0x0159 A[Catch: all -> 0x01e8, TryCatch #0 {all -> 0x01e8, blocks: (B:37:0x00ec, B:40:0x0108, B:45:0x0116, B:47:0x012d, B:56:0x0155, B:58:0x0159, B:59:0x0181, B:61:0x0185, B:62:0x01bf, B:64:0x01c3, B:67:0x01e0, B:68:0x01e5, B:50:0x0137, B:52:0x013f, B:55:0x014f, B:70:0x01e7), top: B:74:0x00ec, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0181 A[Catch: all -> 0x01e8, TryCatch #0 {all -> 0x01e8, blocks: (B:37:0x00ec, B:40:0x0108, B:45:0x0116, B:47:0x012d, B:56:0x0155, B:58:0x0159, B:59:0x0181, B:61:0x0185, B:62:0x01bf, B:64:0x01c3, B:67:0x01e0, B:68:0x01e5, B:50:0x0137, B:52:0x013f, B:55:0x014f, B:70:0x01e7), top: B:74:0x00ec, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0185 A[Catch: all -> 0x01e8, TryCatch #0 {all -> 0x01e8, blocks: (B:37:0x00ec, B:40:0x0108, B:45:0x0116, B:47:0x012d, B:56:0x0155, B:58:0x0159, B:59:0x0181, B:61:0x0185, B:62:0x01bf, B:64:0x01c3, B:67:0x01e0, B:68:0x01e5, B:50:0x0137, B:52:0x013f, B:55:0x014f, B:70:0x01e7), top: B:74:0x00ec, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01bf A[Catch: all -> 0x01e8, TryCatch #0 {all -> 0x01e8, blocks: (B:37:0x00ec, B:40:0x0108, B:45:0x0116, B:47:0x012d, B:56:0x0155, B:58:0x0159, B:59:0x0181, B:61:0x0185, B:62:0x01bf, B:64:0x01c3, B:67:0x01e0, B:68:0x01e5, B:50:0x0137, B:52:0x013f, B:55:0x014f, B:70:0x01e7), top: B:74:0x00ec, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01c3 A[Catch: all -> 0x01e8, TRY_LEAVE, TryCatch #0 {all -> 0x01e8, blocks: (B:37:0x00ec, B:40:0x0108, B:45:0x0116, B:47:0x012d, B:56:0x0155, B:58:0x0159, B:59:0x0181, B:61:0x0185, B:62:0x01bf, B:64:0x01c3, B:67:0x01e0, B:68:0x01e5, B:50:0x0137, B:52:0x013f, B:55:0x014f, B:70:0x01e7), top: B:74:0x00ec, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01e0 A[Catch: all -> 0x01e8, TRY_ENTER, TryCatch #0 {all -> 0x01e8, blocks: (B:37:0x00ec, B:40:0x0108, B:45:0x0116, B:47:0x012d, B:56:0x0155, B:58:0x0159, B:59:0x0181, B:61:0x0185, B:62:0x01bf, B:64:0x01c3, B:67:0x01e0, B:68:0x01e5, B:50:0x0137, B:52:0x013f, B:55:0x014f, B:70:0x01e7), top: B:74:0x00ec, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x012d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object dispatch(JsonObject jsonObject, Continuation<? super JsonObject> continuation) {
        AnonymousClass1 anonymousClass1;
        String strTake;
        Mutex mutex;
        String str;
        String str2;
        String str3;
        String str4;
        DispatchOutcome.Failed failed;
        JsonObject jsonObjectBuild;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String strString = string(jsonObject, "words");
            if (strString == null) {
                strString = "";
            }
            String strVerifiedWords = verifiedWords(jsonObject);
            if (strVerifiedWords == null) {
                return wordsRejected();
            }
            String strString2 = string(jsonObject, AppsAfterTask.KEY_NOTE);
            String str5 = strString2 != null ? strString2 : "";
            String strString3 = string(jsonObject, TerminalActivity.EXTRA_TITLE);
            if (strString3 != null) {
                String str6 = strString3;
                if (StringsKt.isBlank(str6)) {
                    str6 = null;
                }
                strTake = str6;
                if (strTake == null) {
                    strTake = StringsKt.take(strString, 40);
                }
            } else {
                strTake = StringsKt.take(strString, 40);
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new String[]{StringsKt.trim((CharSequence) strString).toString(), StringsKt.trim((CharSequence) str5).toString(), StringsKt.trim((CharSequence) strTake).toString()}), StringUtils.LF, null, null, 0, null, null, 62, null);
            mutex = this.dispatching;
            anonymousClass1.L$0 = strVerifiedWords;
            anonymousClass1.L$1 = str5;
            anonymousClass1.L$2 = strTake;
            anonymousClass1.L$3 = strJoinToString$default;
            anonymousClass1.L$4 = mutex;
            anonymousClass1.label = 1;
            if (mutex.lock(null, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = strTake;
            str2 = strJoinToString$default;
            str3 = str5;
            str4 = strVerifiedWords;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = (Mutex) anonymousClass1.L$4;
            str2 = (String) anonymousClass1.L$3;
            String str7 = (String) anonymousClass1.L$2;
            str3 = (String) anonymousClass1.L$1;
            String str8 = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
            str4 = str8;
            str = str7;
        }
        try {
            long jLongValue = this.clock.invoke().longValue();
            DeskTaskEntry deskTaskEntryFind = this.ledger.find(str2, jLongValue - 30000);
            if (deskTaskEntryFind == null) {
                try {
                    try {
                        failed = this.tasks.dispatch(str4, str3, this.conversationId);
                    } catch (Exception e) {
                        String message = e.getMessage();
                        if (message == null && (message = Reflection.getOrCreateKotlinClass(e.getClass()).getSimpleName()) == null) {
                            message = "dispatch_error";
                        }
                        failed = new DispatchOutcome.Failed(message);
                    }
                    if (failed instanceof DispatchOutcome.Started) {
                        record(new DeskTaskEntry(((DispatchOutcome.Started) failed).getTaskId(), str, str4, jLongValue), str2);
                        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, "started");
                        JsonElementBuildersKt.put(jsonObjectBuilder, "task_id", ((DispatchOutcome.Started) failed).getTaskId());
                        jsonObjectBuild = jsonObjectBuilder.build();
                    } else if (failed instanceof DispatchOutcome.Queued) {
                        record(new DeskTaskEntry(((DispatchOutcome.Queued) failed).getTaskId(), str, str4, jLongValue), str2);
                        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder2, NotificationCompat.CATEGORY_STATUS, "queued");
                        JsonElementBuildersKt.put(jsonObjectBuilder2, "task_id", ((DispatchOutcome.Queued) failed).getTaskId());
                        JsonElementBuildersKt.put(jsonObjectBuilder2, "position", Boxing.boxInt(((DispatchOutcome.Queued) failed).getPosition()));
                        jsonObjectBuild = jsonObjectBuilder2.build();
                    } else {
                        if (failed instanceof DispatchOutcome.Failed) {
                            throw new NoWhenBranchMatchedException();
                        }
                        JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder3, NotificationCompat.CATEGORY_STATUS, "failed");
                        JsonElementBuildersKt.put(jsonObjectBuilder3, HelperHandoff.KEY_REASON, ((DispatchOutcome.Failed) failed).getReason());
                        jsonObjectBuild = jsonObjectBuilder3.build();
                    }
                } catch (CancellationException e2) {
                    throw e2;
                }
            } else {
                if (!isUnfinished(deskTaskEntryFind.getTaskId())) {
                    deskTaskEntryFind = null;
                }
                if (deskTaskEntryFind == null) {
                    failed = this.tasks.dispatch(str4, str3, this.conversationId);
                    if (failed instanceof DispatchOutcome.Started) {
                        record(new DeskTaskEntry(((DispatchOutcome.Started) failed).getTaskId(), str, str4, jLongValue), str2);
                        JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder4, NotificationCompat.CATEGORY_STATUS, "started");
                        JsonElementBuildersKt.put(jsonObjectBuilder4, "task_id", ((DispatchOutcome.Started) failed).getTaskId());
                        jsonObjectBuild = jsonObjectBuilder4.build();
                    } else if (failed instanceof DispatchOutcome.Queued) {
                        record(new DeskTaskEntry(((DispatchOutcome.Queued) failed).getTaskId(), str, str4, jLongValue), str2);
                        JsonObjectBuilder jsonObjectBuilder5 = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder5, NotificationCompat.CATEGORY_STATUS, "queued");
                        JsonElementBuildersKt.put(jsonObjectBuilder5, "task_id", ((DispatchOutcome.Queued) failed).getTaskId());
                        JsonElementBuildersKt.put(jsonObjectBuilder5, "position", Boxing.boxInt(((DispatchOutcome.Queued) failed).getPosition()));
                        jsonObjectBuild = jsonObjectBuilder5.build();
                    } else {
                        if (failed instanceof DispatchOutcome.Failed) {
                            throw new NoWhenBranchMatchedException();
                        }
                        JsonObjectBuilder jsonObjectBuilder6 = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder6, NotificationCompat.CATEGORY_STATUS, "failed");
                        JsonElementBuildersKt.put(jsonObjectBuilder6, HelperHandoff.KEY_REASON, ((DispatchOutcome.Failed) failed).getReason());
                        jsonObjectBuild = jsonObjectBuilder6.build();
                    }
                } else {
                    JsonObjectBuilder jsonObjectBuilder7 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder7, NotificationCompat.CATEGORY_STATUS, "already_dispatched");
                    JsonElementBuildersKt.put(jsonObjectBuilder7, "task_id", deskTaskEntryFind.getTaskId());
                    jsonObjectBuild = jsonObjectBuilder7.build();
                }
            }
            mutex.unlock(null);
            return jsonObjectBuild;
        } catch (Throwable th) {
            mutex.unlock(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object dispatchWithFiles(String str, String str2, Function2<? super String, ? super Continuation<? super String>, ? extends Object> function2, Continuation<? super JsonObject> continuation) {
        C13621 c13621;
        DispatchOutcome failed;
        if (continuation instanceof C13621) {
            c13621 = (C13621) continuation;
            if ((c13621.label & Integer.MIN_VALUE) != 0) {
                c13621.label -= Integer.MIN_VALUE;
            } else {
                c13621 = new C13621(continuation);
            }
        } else {
            c13621 = new C13621(continuation);
        }
        Object objDispatchWithFiles = c13621.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13621.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objDispatchWithFiles);
                if (!StringsKt.isBlank(str) && (str = this.words.said(str)) == null) {
                    return wordsRejected();
                }
                DeskTaskPort deskTaskPort = this.tasks;
                String str3 = this.conversationId;
                c13621.L$0 = str2;
                c13621.L$1 = str;
                c13621.label = 1;
                objDispatchWithFiles = deskTaskPort.dispatchWithFiles(str3, function2, c13621);
                if (objDispatchWithFiles == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) c13621.L$1;
                str2 = (String) c13621.L$0;
                ResultKt.throwOnFailure(objDispatchWithFiles);
            }
            failed = (DispatchOutcome) objDispatchWithFiles;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message == null && (message = Reflection.getOrCreateKotlinClass(e2.getClass()).getSimpleName()) == null) {
                message = "dispatch_error";
            }
            failed = new DispatchOutcome.Failed(message);
        }
        String str4 = str;
        String string = StringsKt.trim((CharSequence) str2).toString();
        if (StringsKt.isBlank(string)) {
            string = str4;
        }
        String strTake = StringsKt.take(string, 40);
        if (failed instanceof DispatchOutcome.Started) {
            DispatchOutcome.Started started = (DispatchOutcome.Started) failed;
            record$default(this, new DeskTaskEntry(started.getTaskId(), strTake, str4, this.clock.invoke().longValue()), null, 2, null);
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, "started");
            JsonElementBuildersKt.put(jsonObjectBuilder, "task_id", started.getTaskId());
            return jsonObjectBuilder.build();
        }
        if (failed instanceof DispatchOutcome.Queued) {
            DispatchOutcome.Queued queued = (DispatchOutcome.Queued) failed;
            record$default(this, new DeskTaskEntry(queued.getTaskId(), strTake, str4, this.clock.invoke().longValue()), null, 2, null);
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder2, NotificationCompat.CATEGORY_STATUS, "queued");
            JsonElementBuildersKt.put(jsonObjectBuilder2, "task_id", queued.getTaskId());
            JsonElementBuildersKt.put(jsonObjectBuilder2, "position", Boxing.boxInt(queued.getPosition()));
            return jsonObjectBuilder2.build();
        }
        if (!(failed instanceof DispatchOutcome.Failed)) {
            throw new NoWhenBranchMatchedException();
        }
        JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder3, NotificationCompat.CATEGORY_STATUS, "failed");
        JsonElementBuildersKt.put(jsonObjectBuilder3, HelperHandoff.KEY_REASON, ((DispatchOutcome.Failed) failed).getReason());
        return jsonObjectBuilder3.build();
    }

    static /* synthetic */ void record$default(DeskToolExecutor deskToolExecutor, DeskTaskEntry deskTaskEntry, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = deskTaskEntry.getWords();
        }
        deskToolExecutor.record(deskTaskEntry, str);
    }

    private final void record(DeskTaskEntry entry, String asked) {
        this.ledger.add(entry, asked);
        this.onDispatched.invoke(entry);
    }

    private final boolean isUnfinished(String taskId) {
        TaskState value;
        StateFlow<TaskState> stateFlowState = this.tasks.state(taskId);
        if (stateFlowState == null || (value = stateFlowState.getValue()) == null) {
            return false;
        }
        return !(value instanceof TaskState.Terminal);
    }

    private final JsonObject withVerifiedTask(JsonObject args, Function2<? super String, ? super String, JsonObject> action) {
        String strKnownTask = knownTask(args);
        if (strKnownTask == null) {
            return status("unknown_task");
        }
        String strVerifiedWords = verifiedWords(args);
        return strVerifiedWords == null ? wordsRejected() : action.invoke(strKnownTask, strVerifiedWords);
    }

    private final JsonObject cancel(JsonObject args) {
        String strKnownTask = knownTask(args);
        if (strKnownTask == null) {
            return status("unknown_task");
        }
        String strString = string(args, "words");
        if (strString != null) {
            if (StringsKt.isBlank(strString)) {
                strString = null;
            }
            if (strString != null && this.words.saidNow(strString) != null) {
                return accepted(this.tasks.cancel(strKnownTask));
            }
        }
        return wordsRejected();
    }

    private final String knownTask(JsonObject args) {
        String strString = string(args, "task_id");
        if (strString == null || this.ledger.get(strString) == null) {
            return null;
        }
        return strString;
    }

    private final String verifiedWords(JsonObject args) {
        String strString = string(args, "words");
        if (strString == null) {
            return null;
        }
        if (StringsKt.isBlank(strString)) {
            strString = null;
        }
        if (strString != null) {
            return this.words.said(strString);
        }
        return null;
    }

    private final JsonObject accepted(boolean ok) {
        return status(ok ? "ok" : "not_accepted");
    }

    private final String string(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    private final JsonObject wordsRejected() {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, "rejected");
        JsonElementBuildersKt.put(jsonObjectBuilder, HelperHandoff.KEY_REASON, "words_not_verified");
        return jsonObjectBuilder.build();
    }

    private final JsonObject status(String value) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, value);
        return jsonObjectBuilder.build();
    }
}
