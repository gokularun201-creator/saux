package com.wangzan101.mika.calls;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.settings.KeyCipher;
import com.wangzan101.mika.settings.KeyCipherKt;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: CallHistory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 >2\u00020\u0001:\u0004;<=>B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u000e\u0010\u0018\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u001dJ\u001e\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\"J(\u0010#\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020 2\b\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020'H\u0086@¢\u0006\u0002\u0010(J\u001e\u0010)\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010*\u001a\u00020 H\u0086@¢\u0006\u0002\u0010+J:\u0010,\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 2\"\u0010-\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140/\u0012\u0006\u0012\u0004\u0018\u00010\u00010.H\u0086@¢\u0006\u0002\u00100J\u0016\u00101\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020 H\u0086@¢\u0006\u0002\u00102J\u000e\u00103\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\u0019J6\u00104\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020 2\u001e\u00105\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r06H\u0082@¢\u0006\u0002\u00107J\u0016\u00108\u001a\u00020\u001b2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\b\u0010:\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/wangzan101/mika/calls/CallHistory;", "", "storage", "Lcom/wangzan101/mika/calls/CallHistory$Storage;", "<init>", "(Lcom/wangzan101/mika/calls/CallHistory$Storage;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "lock", "Lkotlinx/coroutines/sync/Mutex;", "mutable", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/wangzan101/mika/calls/CallRecord;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "failed", "", "writeFailed", "getWriteFailed", "loaded", "load", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "append", "Lcom/wangzan101/mika/calls/CallHistory$Result;", "record", "(Lcom/wangzan101/mika/calls/CallRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setHandled", "id", "", "handled", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setSummary", ShellService.KEY_COPY_SUMMARY, "Lcom/wangzan101/mika/calls/CallSummary;", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/calls/SummaryStatus;", "(Ljava/lang/String;Lcom/wangzan101/mika/calls/CallSummary;Lcom/wangzan101/mika/calls/SummaryStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveFollowUpDraft", "text", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retryFailedSummary", "generate", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "edit", "change", "Lkotlin/Function1;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "persist", "records", "readOnce", "Storage", "Result", "EncryptedStorage", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CallHistory {
    private static final String KEY = "encrypted_calls_v1";
    public static final int MAX_CALLS = 50;
    public static final int MAX_DRAFT_LENGTH = 600;
    private static final long MAX_ENCODED_BYTES = 24000000;
    private static final int MAX_LEGACY_ENCODED_CHARS = 5000000;
    public static final int MAX_LINES = 128;
    public static final int MAX_LINE_LENGTH = 600;
    private final MutableStateFlow<Boolean> failed;
    private boolean loaded;
    private final Mutex lock;
    private final MutableStateFlow<List<CallRecord>> mutable;
    private final StateFlow<List<CallRecord>> state;
    private final Storage storage;
    private final StateFlow<Boolean> writeFailed;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: CallHistory.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/calls/CallHistory$Result;", "", "<init>", "(Ljava/lang/String;I)V", "SAVED", "NOT_FOUND", "WRITE_FAILED", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Result {
        SAVED,
        NOT_FOUND,
        WRITE_FAILED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Result> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: CallHistory.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0016\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/calls/CallHistory$Storage;", "", "read", "", "Lcom/wangzan101/mika/calls/CallRecord;", "write", "", "records", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Storage {
        List<CallRecord> read();

        boolean write(List<CallRecord> records);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallHistory$retryFailedSummary$1, reason: invalid class name */
    /* JADX INFO: compiled from: CallHistory.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallHistory", f = "CallHistory.kt", i = {0, 0, 0, 1, 1}, l = {TarConstants.CHKSUM_OFFSET, 158, 161, 161}, m = "retryFailedSummary", n = {"id", "generate", "started", "id", "started"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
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
            return CallHistory.this.retryFailedSummary(null, null, this);
        }
    }

    public CallHistory(Storage storage) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.storage = storage;
        this.lock = MutexKt.Mutex$default(false, 1, null);
        MutableStateFlow<List<CallRecord>> MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.mutable = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(false);
        this.failed = MutableStateFlow2;
        this.writeFailed = FlowKt.asStateFlow(MutableStateFlow2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CallHistory(Context context) {
        this(new EncryptedStorage(context));
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final StateFlow<List<CallRecord>> getState() {
        return this.state;
    }

    public final StateFlow<Boolean> getWriteFailed() {
        return this.writeFailed;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallHistory$load$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallHistory.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallHistory$load$2", f = "CallHistory.kt", i = {0}, l = {266}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class C08292 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        Object L$0;
        Object L$1;
        int label;

        C08292(Continuation<? super C08292> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CallHistory.this.new C08292(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C08292) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Mutex mutex;
            CallHistory callHistory;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex2 = CallHistory.this.lock;
                CallHistory callHistory2 = CallHistory.this;
                this.L$0 = mutex2;
                this.L$1 = callHistory2;
                this.label = 1;
                if (mutex2.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = mutex2;
                callHistory = callHistory2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                callHistory = (CallHistory) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                return Boxing.boxBoolean(callHistory.readOnce());
            } finally {
                mutex.unlock(null);
            }
        }
    }

    public final Object load(Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08292(null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallHistory$append$2, reason: invalid class name */
    /* JADX INFO: compiled from: CallHistory.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallHistory$Result;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallHistory$append$2", f = "CallHistory.kt", i = {0}, l = {266}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result>, Object> {
        final /* synthetic */ CallRecord $record;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CallRecord callRecord, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$record = callRecord;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CallHistory.this.new AnonymousClass2(this.$record, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CallHistory callHistory;
            Mutex mutex;
            CallRecord callRecord;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex2 = CallHistory.this.lock;
                callHistory = CallHistory.this;
                CallRecord callRecord2 = this.$record;
                this.L$0 = mutex2;
                this.L$1 = callHistory;
                this.L$2 = callRecord2;
                this.label = 1;
                if (mutex2.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = mutex2;
                callRecord = callRecord2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                callRecord = (CallRecord) this.L$2;
                callHistory = (CallHistory) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                boolean once = callHistory.readOnce();
                List listListOf = CollectionsKt.listOf(callRecord);
                Iterable iterable = (Iterable) callHistory.mutable.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : iterable) {
                    if (!Intrinsics.areEqual(((CallRecord) obj2).getId(), callRecord.getId())) {
                        arrayList.add(obj2);
                    }
                }
                List listTake = CollectionsKt.take(CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList), 50);
                callHistory.mutable.setValue(listTake);
                Result resultPersist = once ? callHistory.persist(listTake) : Result.WRITE_FAILED;
                mutex.unlock(null);
                return resultPersist;
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
    }

    public final Object append(CallRecord callRecord, Continuation<? super Result> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(callRecord, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List setHandled$lambda$1(String str, boolean z, List records) {
        Intrinsics.checkNotNullParameter(records, "records");
        List<CallRecord> list = records;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (CallRecord callRecordCopy : list) {
            if (Intrinsics.areEqual(callRecordCopy.getId(), str)) {
                callRecordCopy = callRecordCopy.copy((2047 & 1) != 0 ? callRecordCopy.id : null, (2047 & 2) != 0 ? callRecordCopy.number : null, (2047 & 4) != 0 ? callRecordCopy.direction : null, (2047 & 8) != 0 ? callRecordCopy.startedAtMs : 0L, (2047 & 16) != 0 ? callRecordCopy.endedAtMs : 0L, (2047 & 32) != 0 ? callRecordCopy.result : null, (2047 & 64) != 0 ? callRecordCopy.transcript : null, (2047 & 128) != 0 ? callRecordCopy.handled : z, (2047 & 256) != 0 ? callRecordCopy.task : null, (2047 & 512) != 0 ? callRecordCopy.audioReport : null, (2047 & 1024) != 0 ? callRecordCopy.summary : null, (2047 & 2048) != 0 ? callRecordCopy.summaryStatus : null);
            }
            arrayList.add(callRecordCopy);
        }
        return arrayList;
    }

    public final Object setHandled(final String str, final boolean z, Continuation<? super Result> continuation) {
        return edit(str, new Function1() { // from class: com.wangzan101.mika.calls.CallHistory$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallHistory.setHandled$lambda$1(str, z, (List) obj);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List setSummary$lambda$3(String str, CallSummary callSummary, SummaryStatus summaryStatus, List records) {
        Intrinsics.checkNotNullParameter(records, "records");
        List<CallRecord> list = records;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (CallRecord callRecordCopy : list) {
            if (Intrinsics.areEqual(callRecordCopy.getId(), str)) {
                callRecordCopy = callRecordCopy.copy((2047 & 1) != 0 ? callRecordCopy.id : null, (2047 & 2) != 0 ? callRecordCopy.number : null, (2047 & 4) != 0 ? callRecordCopy.direction : null, (2047 & 8) != 0 ? callRecordCopy.startedAtMs : 0L, (2047 & 16) != 0 ? callRecordCopy.endedAtMs : 0L, (2047 & 32) != 0 ? callRecordCopy.result : null, (2047 & 64) != 0 ? callRecordCopy.transcript : null, (2047 & 128) != 0 ? callRecordCopy.handled : false, (2047 & 256) != 0 ? callRecordCopy.task : null, (2047 & 512) != 0 ? callRecordCopy.audioReport : null, (2047 & 1024) != 0 ? callRecordCopy.summary : callSummary, (2047 & 2048) != 0 ? callRecordCopy.summaryStatus : summaryStatus);
            }
            arrayList.add(callRecordCopy);
        }
        return arrayList;
    }

    public final Object setSummary(final String str, final CallSummary callSummary, final SummaryStatus summaryStatus, Continuation<? super Result> continuation) {
        return edit(str, new Function1() { // from class: com.wangzan101.mika.calls.CallHistory$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallHistory.setSummary$lambda$3(str, callSummary, summaryStatus, (List) obj);
            }
        }, continuation);
    }

    public final Object saveFollowUpDraft(final String str, final String str2, Continuation<? super Result> continuation) {
        if (str2.length() > 600) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        return edit(str, new Function1() { // from class: com.wangzan101.mika.calls.CallHistory$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallHistory.saveFollowUpDraft$lambda$5(str, str2, (List) obj);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List saveFollowUpDraft$lambda$5(String str, String str2, List records) {
        Intrinsics.checkNotNullParameter(records, "records");
        List<CallRecord> list = records;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (CallRecord callRecordCopy : list) {
            if (Intrinsics.areEqual(callRecordCopy.getId(), str)) {
                CallSummary summary = callRecordCopy.getSummary();
                if (summary == null) {
                    summary = new CallSummary((String) null, (List) null, (String) null, (List) null, (List) null, (String) null, 63, (DefaultConstructorMarker) null);
                }
                CallSummary callSummary = summary;
                String string = StringsKt.trim((CharSequence) str2).toString();
                if (StringsKt.isBlank(string)) {
                    string = null;
                }
                callRecordCopy = callRecordCopy.copy((2047 & 1) != 0 ? callRecordCopy.id : null, (2047 & 2) != 0 ? callRecordCopy.number : null, (2047 & 4) != 0 ? callRecordCopy.direction : null, (2047 & 8) != 0 ? callRecordCopy.startedAtMs : 0L, (2047 & 16) != 0 ? callRecordCopy.endedAtMs : 0L, (2047 & 32) != 0 ? callRecordCopy.result : null, (2047 & 64) != 0 ? callRecordCopy.transcript : null, (2047 & 128) != 0 ? callRecordCopy.handled : false, (2047 & 256) != 0 ? callRecordCopy.task : null, (2047 & 512) != 0 ? callRecordCopy.audioReport : null, (2047 & 1024) != 0 ? callRecordCopy.summary : CallSummary.copy$default(callSummary, null, null, null, null, null, string, 31, null), (2047 & 2048) != 0 ? callRecordCopy.summaryStatus : null);
            }
            arrayList.add(callRecordCopy);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:46:0x00dc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:56:0x0108 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x0109  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object retryFailedSummary(String str, Function2<? super CallRecord, ? super Continuation<? super Boolean>, ? extends Object> function2, Continuation<? super Boolean> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        String str2;
        Ref.ObjectRef objectRef;
        boolean zBooleanValue;
        String str3;
        CoroutineContext coroutineContextPlus;
        AnonymousClass4 anonymousClass4;
        Throwable th;
        Boolean boolBoxBoolean;
        CoroutineContext coroutineContextPlus2;
        AnonymousClass4 anonymousClass5;
        Boolean bool;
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
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objInvoke);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            try {
                CoroutineDispatcher io2 = Dispatchers.getIO();
                C08302 c08302 = new C08302(objectRef2, str, null);
                anonymousClass1.L$0 = str;
                anonymousClass1.L$1 = function2;
                anonymousClass1.L$2 = objectRef2;
                anonymousClass1.label = 1;
                if (BuildersKt.withContext(io2, c08302, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = str;
                objectRef = objectRef2;
            } catch (Throwable th2) {
                th = th2;
                str2 = str;
                objectRef = objectRef2;
                if (objectRef.element == 0) {
                    throw th;
                }
                coroutineContextPlus = NonCancellable.INSTANCE.plus(Dispatchers.getIO());
                anonymousClass4 = new AnonymousClass4(str2, null);
                anonymousClass1.L$0 = th;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 4;
                if (BuildersKt.withContext(coroutineContextPlus, anonymousClass4, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                th = th;
                throw th;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    objectRef = (Ref.ObjectRef) anonymousClass1.L$1;
                    str3 = (String) anonymousClass1.L$0;
                    try {
                        ResultKt.throwOnFailure(objInvoke);
                        zBooleanValue = ((Boolean) objInvoke).booleanValue();
                        boolBoxBoolean = Boxing.boxBoolean(zBooleanValue);
                        if (objectRef.element != 0) {
                            return boolBoxBoolean;
                        }
                        coroutineContextPlus2 = NonCancellable.INSTANCE.plus(Dispatchers.getIO());
                        anonymousClass5 = new AnonymousClass4(str3, null);
                        anonymousClass1.L$0 = boolBoxBoolean;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.label = 3;
                        if (BuildersKt.withContext(coroutineContextPlus2, anonymousClass5, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        bool = boolBoxBoolean;
                    } catch (Throwable th3) {
                        str2 = str3;
                        th = th3;
                        if (objectRef.element == 0) {
                            throw th;
                        }
                        coroutineContextPlus = NonCancellable.INSTANCE.plus(Dispatchers.getIO());
                        anonymousClass4 = new AnonymousClass4(str2, null);
                        anonymousClass1.L$0 = th;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.label = 4;
                        if (BuildersKt.withContext(coroutineContextPlus, anonymousClass4, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        th = th;
                        throw th;
                    }
                } else {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = (Throwable) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objInvoke);
                        throw th;
                    }
                    bool = (Boolean) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(objInvoke);
                }
                return bool;
            }
            objectRef = (Ref.ObjectRef) anonymousClass1.L$2;
            function2 = (Function2) anonymousClass1.L$1;
            str2 = (String) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(objInvoke);
            } catch (Throwable th4) {
                th = th4;
                if (objectRef.element == 0) {
                    throw th;
                }
                coroutineContextPlus = NonCancellable.INSTANCE.plus(Dispatchers.getIO());
                anonymousClass4 = new AnonymousClass4(str2, null);
                anonymousClass1.L$0 = th;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 4;
                if (BuildersKt.withContext(coroutineContextPlus, anonymousClass4, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                th = th;
                throw th;
            }
        }
        CallRecord callRecord = (CallRecord) objectRef.element;
        if (callRecord != null) {
            anonymousClass1.L$0 = str2;
            anonymousClass1.L$1 = objectRef;
            anonymousClass1.L$2 = null;
            anonymousClass1.label = 2;
            objInvoke = function2.invoke(callRecord, anonymousClass1);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            str3 = str2;
            zBooleanValue = ((Boolean) objInvoke).booleanValue();
        } else {
            zBooleanValue = false;
            str3 = str2;
        }
        boolBoxBoolean = Boxing.boxBoolean(zBooleanValue);
        if (objectRef.element != 0) {
            return boolBoxBoolean;
        }
        coroutineContextPlus2 = NonCancellable.INSTANCE.plus(Dispatchers.getIO());
        anonymousClass5 = new AnonymousClass4(str3, null);
        anonymousClass1.L$0 = boolBoxBoolean;
        anonymousClass1.L$1 = null;
        anonymousClass1.L$2 = null;
        anonymousClass1.label = 3;
        if (BuildersKt.withContext(coroutineContextPlus2, anonymousClass5, anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        bool = boolBoxBoolean;
        return bool;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallHistory$retryFailedSummary$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallHistory.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallHistory$retryFailedSummary$2", f = "CallHistory.kt", i = {0}, l = {266}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class C08302 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ Ref.ObjectRef<CallRecord> $started;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08302(Ref.ObjectRef<CallRecord> objectRef, String str, Continuation<? super C08302> continuation) {
            super(2, continuation);
            this.$started = objectRef;
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CallHistory.this.new C08302(this.$started, this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08302) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [T, com.wangzan101.mika.calls.CallRecord] */
        /* JADX WARN: Type inference failed for: r8v7, types: [com.wangzan101.mika.calls.CallRecord] */
        /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r8v9 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Mutex mutex;
            Ref.ObjectRef<CallRecord> objectRef;
            CallHistory callHistory;
            String str;
            Object next;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = CallHistory.this.lock;
                CallHistory callHistory2 = CallHistory.this;
                objectRef = this.$started;
                String str2 = this.$id;
                this.L$0 = mutex;
                this.L$1 = callHistory2;
                this.L$2 = objectRef;
                this.L$3 = str2;
                this.label = 1;
                if (mutex.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                callHistory = callHistory2;
                str = str2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$3;
                Ref.ObjectRef<CallRecord> objectRef2 = (Ref.ObjectRef) this.L$2;
                callHistory = (CallHistory) this.L$1;
                Mutex mutex2 = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
                objectRef = objectRef2;
                mutex = mutex2;
            }
            try {
                if (callHistory.readOnce()) {
                    Iterator it = ((Iterable) callHistory.mutable.getValue()).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        CallRecord callRecord = (CallRecord) next;
                        if (Intrinsics.areEqual(callRecord.getId(), str) && callRecord.getSummaryStatus() == SummaryStatus.FAILED && !callRecord.getTranscript().isEmpty()) {
                            break;
                        }
                    }
                    CallRecord callRecord2 = (CallRecord) next;
                    if (callRecord2 != null) {
                        ?? Copy = callRecord2.copy((2047 & 1) != 0 ? callRecord2.id : null, (2047 & 2) != 0 ? callRecord2.number : null, (2047 & 4) != 0 ? callRecord2.direction : null, (2047 & 8) != 0 ? callRecord2.startedAtMs : 0L, (2047 & 16) != 0 ? callRecord2.endedAtMs : 0L, (2047 & 32) != 0 ? callRecord2.result : null, (2047 & 64) != 0 ? callRecord2.transcript : null, (2047 & 128) != 0 ? callRecord2.handled : false, (2047 & 256) != 0 ? callRecord2.task : null, (2047 & 512) != 0 ? callRecord2.audioReport : null, (2047 & 1024) != 0 ? callRecord2.summary : null, (2047 & 2048) != 0 ? callRecord2.summaryStatus : SummaryStatus.PENDING);
                        Iterable<??> iterable = (Iterable) callHistory.mutable.getValue();
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                        for (?? r8 : iterable) {
                            if (Intrinsics.areEqual(r8.getId(), str)) {
                                r8 = Copy;
                            }
                            arrayList.add(r8);
                        }
                        if (callHistory.persist(arrayList) == Result.SAVED) {
                            objectRef.element = Copy;
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            } finally {
                mutex.unlock(null);
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallHistory$retryFailedSummary$4, reason: invalid class name */
    /* JADX INFO: compiled from: CallHistory.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallHistory$retryFailedSummary$4", f = "CallHistory.kt", i = {0}, l = {266}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(String str, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CallHistory.this.new AnonymousClass4(this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Mutex mutex;
            CallHistory callHistory;
            String str;
            Object obj2;
            Object next;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = CallHistory.this.lock;
                callHistory = CallHistory.this;
                String str2 = this.$id;
                this.L$0 = mutex;
                this.L$1 = callHistory;
                this.L$2 = str2;
                this.label = 1;
                if (mutex.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = str2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$2;
                CallHistory callHistory2 = (CallHistory) this.L$1;
                Mutex mutex2 = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
                callHistory = callHistory2;
                mutex = mutex2;
            }
            try {
                Iterator it = ((Iterable) callHistory.mutable.getValue()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    try {
                        next = it.next();
                        CallRecord callRecord = (CallRecord) next;
                        if (Intrinsics.areEqual(callRecord.getId(), str) && callRecord.getSummaryStatus() == SummaryStatus.PENDING) {
                            break;
                        }
                    } catch (Throwable th) {
                        th = th;
                        obj2 = null;
                        mutex.unlock(obj2);
                        throw th;
                    }
                }
                CallRecord callRecord2 = (CallRecord) next;
                if (callRecord2 != null) {
                    Iterable<CallRecord> iterable = (Iterable) callHistory.mutable.getValue();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                    for (CallRecord callRecordCopy : iterable) {
                        if (Intrinsics.areEqual(callRecordCopy.getId(), str)) {
                            callRecordCopy = callRecord2.copy((2047 & 1) != 0 ? callRecord2.id : null, (2047 & 2) != 0 ? callRecord2.number : null, (2047 & 4) != 0 ? callRecord2.direction : null, (2047 & 8) != 0 ? callRecord2.startedAtMs : 0L, (2047 & 16) != 0 ? callRecord2.endedAtMs : 0L, (2047 & 32) != 0 ? callRecord2.result : null, (2047 & 64) != 0 ? callRecord2.transcript : null, (2047 & 128) != 0 ? callRecord2.handled : false, (2047 & 256) != 0 ? callRecord2.task : null, (2047 & 512) != 0 ? callRecord2.audioReport : null, (2047 & 1024) != 0 ? callRecord2.summary : null, (2047 & 2048) != 0 ? callRecord2.summaryStatus : SummaryStatus.FAILED);
                        }
                        arrayList.add(callRecordCopy);
                        arrayList = arrayList;
                    }
                    ArrayList arrayList2 = arrayList;
                    if (callHistory.persist(arrayList2) == Result.WRITE_FAILED) {
                        callHistory.mutable.setValue(arrayList2);
                    }
                }
                Unit unit = Unit.INSTANCE;
                mutex.unlock(null);
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
                obj2 = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List delete$lambda$8(String str, List records) {
        Intrinsics.checkNotNullParameter(records, "records");
        ArrayList arrayList = new ArrayList();
        for (Object obj : records) {
            if (!Intrinsics.areEqual(((CallRecord) obj).getId(), str)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final Object delete(final String str, Continuation<? super Result> continuation) {
        return edit(str, new Function1() { // from class: com.wangzan101.mika.calls.CallHistory$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallHistory.delete$lambda$8(str, (List) obj);
            }
        }, continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallHistory$clear$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallHistory.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallHistory$Result;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallHistory$clear$2", f = "CallHistory.kt", i = {0}, l = {266}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class C08272 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result>, Object> {
        Object L$0;
        Object L$1;
        int label;

        C08272(Continuation<? super C08272> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CallHistory.this.new C08272(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result> continuation) {
            return ((C08272) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Mutex mutex;
            CallHistory callHistory;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex2 = CallHistory.this.lock;
                CallHistory callHistory2 = CallHistory.this;
                this.L$0 = mutex2;
                this.L$1 = callHistory2;
                this.label = 1;
                if (mutex2.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = mutex2;
                callHistory = callHistory2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                callHistory = (CallHistory) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                return callHistory.persist(CollectionsKt.emptyList());
            } finally {
                mutex.unlock(null);
            }
        }
    }

    public final Object clear(Continuation<? super Result> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08272(null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallHistory$edit$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallHistory.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallHistory$Result;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallHistory$edit$2", f = "CallHistory.kt", i = {0}, l = {266}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class C08282 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result>, Object> {
        final /* synthetic */ Function1<List<CallRecord>, List<CallRecord>> $change;
        final /* synthetic */ String $id;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C08282(Function1<? super List<CallRecord>, ? extends List<CallRecord>> function1, String str, Continuation<? super C08282> continuation) {
            super(2, continuation);
            this.$change = function1;
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CallHistory.this.new C08282(this.$change, this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result> continuation) {
            return ((C08282) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Mutex mutex;
            CallHistory callHistory;
            Function1 function1;
            String str;
            Result resultPersist;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex2 = CallHistory.this.lock;
                CallHistory callHistory2 = CallHistory.this;
                Function1<List<CallRecord>, List<CallRecord>> function2 = this.$change;
                String str2 = this.$id;
                this.L$0 = mutex2;
                this.L$1 = callHistory2;
                this.L$2 = function2;
                this.L$3 = str2;
                this.label = 1;
                if (mutex2.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = mutex2;
                callHistory = callHistory2;
                function1 = function2;
                str = str2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$3;
                function1 = (Function1) this.L$2;
                callHistory = (CallHistory) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                if (callHistory.readOnce()) {
                    Iterable iterable = (Iterable) callHistory.mutable.getValue();
                    if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                        Iterator it = iterable.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.areEqual(((CallRecord) it.next()).getId(), str)) {
                                resultPersist = callHistory.persist((List) function1.invoke(callHistory.mutable.getValue()));
                            }
                        }
                    }
                    resultPersist = Result.NOT_FOUND;
                } else {
                    resultPersist = Result.WRITE_FAILED;
                }
                return resultPersist;
            } finally {
                mutex.unlock(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object edit(String str, Function1<? super List<CallRecord>, ? extends List<CallRecord>> function1, Continuation<? super Result> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08282(function1, str, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Result persist(List<CallRecord> records) {
        Object objM9749constructorimpl;
        try {
            kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
            CallHistory callHistory = this;
            objM9749constructorimpl = kotlin.Result.m9749constructorimpl(Boolean.valueOf(this.storage.write(records)));
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
            objM9749constructorimpl = kotlin.Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (kotlin.Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        boolean zBooleanValue = ((Boolean) objM9749constructorimpl).booleanValue();
        this.failed.setValue(Boolean.valueOf(!zBooleanValue));
        if (!zBooleanValue) {
            return Result.WRITE_FAILED;
        }
        this.mutable.setValue(records);
        this.loaded = true;
        return Result.SAVED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean readOnce() {
        Object objM9749constructorimpl;
        if (this.loaded) {
            return true;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
            CallHistory callHistory = this;
            objM9749constructorimpl = kotlin.Result.m9749constructorimpl(this.storage.read());
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
            objM9749constructorimpl = kotlin.Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (kotlin.Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
            this.failed.setValue(true);
            return false;
        }
        MutableStateFlow<List<CallRecord>> mutableStateFlow = this.mutable;
        List listPlus = CollectionsKt.plus((Collection) mutableStateFlow.getValue(), (Iterable) objM9749constructorimpl);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listPlus) {
            if (hashSet.add(((CallRecord) obj).getId())) {
                arrayList.add(obj);
            }
        }
        mutableStateFlow.setValue(CollectionsKt.take(arrayList, 50));
        this.loaded = true;
        return true;
    }

    /* JADX INFO: compiled from: CallHistory.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J\u0016\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/calls/CallHistory$EncryptedStorage;", "Lcom/wangzan101/mika/calls/CallHistory$Storage;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "cipher", "Lcom/wangzan101/mika/settings/KeyCipher;", "file", "Ljava/io/File;", "read", "", "Lcom/wangzan101/mika/calls/CallRecord;", "write", "", "records", "decode", "bytes", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class EncryptedStorage implements Storage {
        private final KeyCipher cipher;
        private final File file;
        private final SharedPreferences prefs;

        public EncryptedStorage(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.prefs = context.getSharedPreferences("mika_call_history", 0);
            this.cipher = KeyCipherKt.KeystoreKeyCipher("mika-call-history");
            this.file = new File(context.getFilesDir(), "call-history-v2.enc");
        }

        @Override // com.wangzan101.mika.calls.CallHistory.Storage
        public List<CallRecord> read() {
            if (this.file.exists()) {
                long length = this.file.length();
                if (1 > length || length >= 24000001) {
                    throw new IllegalStateException("Check failed.");
                }
                return decode(this.cipher.decrypt(FilesKt.readBytes(this.file)));
            }
            String string = this.prefs.getString(CallHistory.KEY, null);
            if (string == null) {
                return CollectionsKt.emptyList();
            }
            if (string.length() > 5000000) {
                throw new IllegalStateException("Check failed.");
            }
            KeyCipher keyCipher = this.cipher;
            byte[] bArrDecode = Base64.decode(string, 2);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            return decode(keyCipher.decrypt(bArrDecode));
        }

        @Override // com.wangzan101.mika.calls.CallHistory.Storage
        public boolean write(List<CallRecord> records) {
            Intrinsics.checkNotNullParameter(records, "records");
            if (records.isEmpty()) {
                return (this.file.delete() || (this.file.exists() ^ true)) && this.prefs.edit().remove(CallHistory.KEY).commit();
            }
            Json.Companion companion = Json.INSTANCE;
            companion.getSerializersModule();
            byte[] bytes = companion.encodeToString(new ArrayListSerializer(CallRecord.INSTANCE.serializer()), records).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            File file = new File(this.file.getParentFile(), this.file.getName() + ".tmp");
            try {
                byte[] bArrEncrypt = this.cipher.encrypt(bytes);
                if (bArrEncrypt.length > CallHistory.MAX_ENCODED_BYTES) {
                    ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                } else {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        FileOutputStream fileOutputStream2 = fileOutputStream;
                        fileOutputStream2.write(bArrEncrypt);
                        fileOutputStream2.getFD().sync();
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileOutputStream, null);
                        if (file.renameTo(this.file)) {
                            boolean zCommit = this.prefs.edit().remove(CallHistory.KEY).commit();
                            ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                            file.delete();
                            return zCommit;
                        }
                        ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(fileOutputStream, th);
                            throw th2;
                        }
                    }
                }
                file.delete();
                return false;
            } catch (Throwable th3) {
                ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                file.delete();
                throw th3;
            }
        }

        private final List<CallRecord> decode(byte[] bytes) {
            try {
                Json.Companion companion = Json.INSTANCE;
                String str = new String(bytes, Charsets.UTF_8);
                companion.getSerializersModule();
                return (List) companion.decodeFromString(new ArrayListSerializer(CallRecord.INSTANCE.serializer()), str);
            } finally {
                ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
            }
        }
    }
}
