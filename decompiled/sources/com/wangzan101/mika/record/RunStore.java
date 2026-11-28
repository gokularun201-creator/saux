package com.wangzan101.mika.record;

import android.content.Context;
import android.util.Log;
import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.core.run.record.Redactor;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.run.record.RunMetrics;
import com.wangzan101.mika.core.run.record.RunMetricsStore;
import com.wangzan101.mika.core.run.record.RunRecords;
import com.wangzan101.mika.core.run.record.RunSummary;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.task.TaskService;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: RunStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000 32\u00020\u0001:\u00013BM\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b¢\u0006\u0004\b\r\u0010\u000eB\u001b\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u0011J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020\u001aJ\u0006\u0010 \u001a\u00020!J\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001c2\u0006\u0010\u001f\u001a\u00020\u001aJ\u000e\u0010$\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001aJ\u0016\u0010%\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020#J\u0018\u0010(\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u0007J\u000e\u0010*\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020\u001aJ\u0016\u0010+\u001a\u00020,2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020\u0003J\u0012\u0010.\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001f\u001a\u00020\u001aH\u0002J\u000e\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00030\u001cH\u0002J\u0016\u00100\u001a\b\u0012\u0004\u0012\u00020\u00030\u001c2\u0006\u00101\u001a\u00020\u0003H\u0002J\b\u00102\u001a\u00020&H\u0002R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u00064"}, d2 = {"Lcom/wangzan101/mika/record/RunStore;", "", "filesDir", "Ljava/io/File;", "externalDir", "Lkotlin/Function0;", "keep", "", "clock", "", "encode", "Lkotlin/Function1;", "", "<init>", "(Ljava/io/File;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;I)V", "root", "metrics", "Lcom/wangzan101/mika/core/run/record/RunMetricsStore;", "getMetrics", "()Lcom/wangzan101/mika/core/run/record/RunMetricsStore;", AbstractCircuitBreaker.PROPERTY_NAME, "Lcom/wangzan101/mika/record/RunHandle;", TaskService.EXTRA_GOAL, "", "list", "", "Lcom/wangzan101/mika/core/run/record/RunSummary;", ShellService.KEY_COPY_SUMMARY, "runId", "reader", "Lcom/wangzan101/mika/core/run/record/RunRecords;", "events", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "usageLog", "append", "", "e", "screen", "id", "mirrorToExternal", "copyTo", "", "dest", "dirOf", "runDirs", "dirsIn", "parent", "prune", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunStore {
    private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz0123456789";
    public static final String EVENTS = "events.jsonl";
    public static final String RUN_JSON = "run.json";
    private final Function0<Long> clock;
    private final Function1<byte[], byte[]> encode;
    private final Function0<File> externalDir;
    private final int keep;
    private final RunMetricsStore metrics;
    private final File root;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Map<String, Set<String>> USAGE_FIELDS = MapsKt.mapOf(TuplesKt.to("task_started", SetsKt.setOf(ProviderStore.USE_MODEL)), TuplesKt.to("model_reply", SetsKt.setOf((Object[]) new String[]{"step", ProviderStore.USE_MODEL, InterfacesKt.DESCRIBED_ROLE, "tool", "inputTokens", "cachedTokens", "outputTokens", "repliedAtMs", "latencyMs", "retryWaitMs"})), TuplesKt.to("compressed", SetsKt.setOf("foldedSteps")), TuplesKt.to("model_calls", SetsKt.setOf((Object[]) new String[]{"calls", "httpCalls", "unreported", "httpUnreported", "inputTokens", "cachedTokens", "outputTokens"})), TuplesKt.to("task_ended", SetsKt.setOf((Object[]) new String[]{"outcome", "kind"})));
    private static final Regex ID_RE = new Regex("\\d{8}-\\d{6}-[a-z0-9]{6}");

    /* JADX WARN: Multi-variable type inference failed */
    public RunStore(File filesDir, Function0<? extends File> externalDir, int i, Function0<Long> clock, Function1<? super byte[], byte[]> encode) {
        Intrinsics.checkNotNullParameter(filesDir, "filesDir");
        Intrinsics.checkNotNullParameter(externalDir, "externalDir");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(encode, "encode");
        this.externalDir = externalDir;
        this.keep = i;
        this.clock = clock;
        this.encode = encode;
        if (i <= 0) {
            throw new IllegalArgumentException("keep must be positive".toString());
        }
        this.root = new File(filesDir, "runs");
        this.metrics = new RunMetricsStore(new File(filesDir, RunMetricsStore.FILE_NAME), 0, 2, null);
    }

    public /* synthetic */ RunStore(Context context, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? 30 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RunStore(final Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        File filesDir = context.getApplicationContext().getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        this(filesDir, new Function0() { // from class: com.wangzan101.mika.record.RunStore$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RunStore._init_$lambda$0(context);
            }
        }, i, AnonymousClass2.INSTANCE, AnonymousClass3.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File _init_$lambda$0(Context context) {
        return context.getApplicationContext().getExternalFilesDir(null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.record.RunStore$2, reason: invalid class name */
    /* JADX INFO: compiled from: RunStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.record.RunStore$3, reason: invalid class name */
    /* JADX INFO: compiled from: RunStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<byte[], byte[]> {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        AnonymousClass3() {
            super(1, RunStoreKt.class, "toJpeg", "toJpeg([B)[B", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final byte[] invoke(byte[] p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return RunStoreKt.toJpeg(p0);
        }
    }

    public final RunMetricsStore getMetrics() {
        return this.metrics;
    }

    public final RunHandle open(String goal) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        long jLongValue = this.clock.invoke().longValue();
        String str = new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(new Date(jLongValue));
        IntRange intRange = new IntRange(1, 6);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            ((IntIterator) it).nextInt();
            arrayList.add(Character.valueOf(ALPHABET.charAt(Random.INSTANCE.nextInt(36))));
        }
        String str2 = str + "-" + CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
        File file = new File(this.root, str2);
        file.mkdirs();
        RunHandle runHandle = new RunHandle(str2, file, new RunSummary(str2, Redactor.INSTANCE.text(goal), (String) null, jLongValue, (Long) null, (String) null, (String) null, (List) null, (String) null, (String) null, 0, (Integer) null, 0, 0, 0, (String) null, 65524, (DefaultConstructorMarker) null), this.encode, new RunStore$open$handle$1(this.metrics));
        prune();
        return runHandle;
    }

    public final List<RunSummary> list() {
        Object objM9749constructorimpl;
        List<File> listReversed = CollectionsKt.reversed(runDirs());
        ArrayList arrayList = new ArrayList();
        for (File file : listReversed) {
            try {
                Result.Companion companion = Result.INSTANCE;
                RunStore runStore = this;
                objM9749constructorimpl = Result.m9749constructorimpl((RunSummary) RunEvent.INSTANCE.getJson().decodeFromString(RunSummary.INSTANCE.serializer(), FilesKt.readText$default(new File(file, RUN_JSON), null, 1, null)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            RunSummary runSummary = (RunSummary) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
            if (runSummary != null) {
                arrayList.add(runSummary);
            }
        }
        return arrayList;
    }

    public final RunSummary summary(String runId) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(runId, "runId");
        File fileDirOf = dirOf(runId);
        if (fileDirOf == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            RunStore runStore = this;
            objM9749constructorimpl = Result.m9749constructorimpl((RunSummary) RunEvent.INSTANCE.getJson().decodeFromString(RunSummary.INSTANCE.serializer(), FilesKt.readText$default(new File(fileDirOf, RUN_JSON), null, 1, null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (RunSummary) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    public final RunRecords reader() {
        return new RunRecords() { // from class: com.wangzan101.mika.record.RunStore.reader.1
            @Override // com.wangzan101.mika.core.run.record.RunRecords
            public Object summary(String str, Continuation<? super RunSummary> continuation) {
                return BuildersKt.withContext(Dispatchers.getIO(), new RunStore$reader$1$summary$2(RunStore.this, str, null), continuation);
            }

            @Override // com.wangzan101.mika.core.run.record.RunRecords
            public Object events(String str, Continuation<? super List<? extends RunEvent>> continuation) {
                return BuildersKt.withContext(Dispatchers.getIO(), new RunStore$reader$1$events$2(RunStore.this, str, null), continuation);
            }
        };
    }

    public final List<RunEvent> events(String runId) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(runId, "runId");
        File fileDirOf = dirOf(runId);
        if (fileDirOf == null) {
            return CollectionsKt.emptyList();
        }
        File file = new File(fileDirOf, EVENTS);
        if (!file.isFile()) {
            return CollectionsKt.emptyList();
        }
        List lines$default = FilesKt.readLines$default(file, null, 1, null);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : lines$default) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str : arrayList) {
            try {
                Result.Companion companion = Result.INSTANCE;
                RunStore runStore = this;
                objM9749constructorimpl = Result.m9749constructorimpl(RunEvent.INSTANCE.decode(str));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            RunEvent runEvent = (RunEvent) objM9749constructorimpl;
            if (runEvent != null) {
                arrayList2.add(runEvent);
            }
        }
        return arrayList2;
    }

    public final String usageLog(String runId) throws IOException {
        JsonObject jsonObject;
        Intrinsics.checkNotNullParameter(runId, "runId");
        File fileDirOf = dirOf(runId);
        if (fileDirOf == null) {
            throw new FileNotFoundException("Run is unavailable");
        }
        Reader inputStreamReader = new InputStreamReader(new FileInputStream(new File(fileDirOf, EVENTS)), Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            Sequence<String> sequenceLineSequence = TextStreamsKt.lineSequence(bufferedReader);
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = sequenceLineSequence.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                i++;
                String next = it.next();
                if (!StringsKt.isBlank(next)) {
                    try {
                        JsonElement toJsonElement = RunEvent.INSTANCE.getJson().parseToJsonElement(next);
                        jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
                    } catch (SerializationException unused) {
                    }
                    JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) "type") : null;
                    JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                    if (jsonObject == null || jsonPrimitive == null) {
                        sb.append("{\"type\":\"unreadable_event\",\"line\":" + i + "}").append('\n');
                    } else {
                        Set<String> set = USAGE_FIELDS.get(jsonPrimitive.getContent());
                        if (set != null) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                                String key = entry.getKey();
                                if ((entry.getValue() instanceof JsonPrimitive) && (Intrinsics.areEqual(key, "type") || Intrinsics.areEqual(key, "atMs") || set.contains(key))) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            sb.append(new JsonObject(linkedHashMap).toString()).append('\n');
                        }
                    }
                }
            }
            String string = sb.toString();
            if (string.length() == 0) {
                throw new IOException("No run usage events");
            }
            String str = string;
            CloseableKt.closeFinally(bufferedReader, null);
            return str;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    public final synchronized void append(String runId, final RunEvent e) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(e, "e");
        File fileDirOf = dirOf(runId);
        if (fileDirOf == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            RunStore runStore = this;
            FilesKt.appendText$default(new File(fileDirOf, EVENTS), RunEvent.INSTANCE.encode(e) + StringUtils.LF, null, 2, null);
            File file = new File(fileDirOf, RUN_JSON);
            RunSummary runSummaryWith = ((RunSummary) RunEvent.INSTANCE.getJson().decodeFromString(RunSummary.INSTANCE.serializer(), FilesKt.readText$default(file, null, 1, null))).with(e);
            File file2 = new File(fileDirOf, "run.json.tmp");
            FilesKt.writeText$default(file2, RunEvent.INSTANCE.getJson().encodeToString(RunSummary.INSTANCE.serializer(), runSummaryWith), null, 2, null);
            if (!file2.renameTo(file)) {
                throw new IllegalStateException("rename failed".toString());
            }
            if (e instanceof RunEvent.OutcomeJudged) {
                this.metrics.update(runId, new Function1() { // from class: com.wangzan101.mika.record.RunStore$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RunStore.append$lambda$15$lambda$14(e, (RunMetrics) obj);
                    }
                });
            }
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    RunStore runStore2 = this;
                    Result.m9749constructorimpl(Integer.valueOf(Log.w("RunStore", "could not append to run " + runId, thM9752exceptionOrNullimpl)));
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
            }
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RunMetrics append$lambda$15$lambda$14(RunEvent runEvent, RunMetrics it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((201326591 & 1) != 0 ? it.runId : null, (201326591 & 2) != 0 ? it.goal : null, (201326591 & 4) != 0 ? it.startedAtMs : 0L, (201326591 & 8) != 0 ? it.totalMs : 0L, (201326591 & 16) != 0 ? it.ended : false, (201326591 & 32) != 0 ? it.firstFeedbackMs : null, (201326591 & 64) != 0 ? it.modelCalls : 0, (201326591 & 128) != 0 ? it.lightCalls : 0, (201326591 & 256) != 0 ? it.callsWithoutUsage : 0, (201326591 & 512) != 0 ? it.inputTokens : 0L, (201326591 & 1024) != 0 ? it.outputTokens : 0L, (201326591 & 2048) != 0 ? it.cachedTokens : 0L, (201326591 & 4096) != 0 ? it.allCalls : null, (201326591 & 8192) != 0 ? it.allHttpCalls : null, (201326591 & 16384) != 0 ? it.allInputTokens : null, (201326591 & 32768) != 0 ? it.allOutputTokens : null, (201326591 & 65536) != 0 ? it.modelMs : 0L, (201326591 & 131072) != 0 ? it.retryWaitMs : 0L, (201326591 & 262144) != 0 ? it.observeMs : 0L, (201326591 & 524288) != 0 ? it.actMs : 0L, (201326591 & 1048576) != 0 ? it.uiWaitMs : 0L, (201326591 & 2097152) != 0 ? it.observeCalls : 0, (4194304 & 201326591) != 0 ? it.actCalls : 0, (201326591 & 8388608) != 0 ? it.steps : 0, (201326591 & 16777216) != 0 ? it.outcome : null, (201326591 & 33554432) != 0 ? it.failKind : null, (201326591 & 67108864) != 0 ? it.judged : ((RunEvent.OutcomeJudged) runEvent).getOutcome(), (201326591 & 134217728) != 0 ? it.deepSeekCost : null);
    }

    public final File screen(String runId, int id) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        File fileDirOf = dirOf(runId);
        if (fileDirOf == null) {
            return null;
        }
        File file = new File(fileDirOf, INSTANCE.screenPath$app_release(id));
        if (file.isFile()) {
            return file;
        }
        return null;
    }

    public final void mirrorToExternal(String runId) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        File fileInvoke = this.externalDir.invoke();
        if (fileInvoke == null) {
            return;
        }
        File file = new File(fileInvoke, "runs");
        if (copyTo(runId, new File(file, runId))) {
            try {
                Result.Companion companion = Result.INSTANCE;
                RunStore runStore = this;
                Iterator it = CollectionsKt.dropLast(dirsIn(file), this.keep).iterator();
                while (it.hasNext()) {
                    FilesKt.deleteRecursively((File) it.next());
                }
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final boolean copyTo(String runId, File dest) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(dest, "dest");
        File fileDirOf = dirOf(runId);
        if (fileDirOf == null) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            RunStore runStore = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(FilesKt.copyRecursively$default(fileDirOf, dest, true, null, 4, null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                RunStore runStore2 = this;
                Result.m9749constructorimpl(Integer.valueOf(Log.w("RunStore", "could not copy run " + runId, thM9752exceptionOrNullimpl)));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    private final File dirOf(String runId) {
        File file = new File(this.root, runId);
        if (ID_RE.matches(runId) && file.isDirectory()) {
            return file;
        }
        return null;
    }

    private final List<File> runDirs() {
        return dirsIn(this.root);
    }

    private final List<File> dirsIn(File parent) {
        File[] fileArrListFiles = parent.listFiles(new FileFilter() { // from class: com.wangzan101.mika.record.RunStore$$ExternalSyntheticLambda1
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return RunStore.dirsIn$lambda$26(file);
            }
        });
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        return ArraysKt.sortedWith(fileArrListFiles, new Comparator() { // from class: com.wangzan101.mika.record.RunStore$dirsIn$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean dirsIn$lambda$26(File file) {
        if (file.isDirectory()) {
            Regex regex = ID_RE;
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (regex.matches(name)) {
                return true;
            }
        }
        return false;
    }

    private final void prune() {
        Iterator it = CollectionsKt.dropLast(runDirs(), this.keep).iterator();
        while (it.hasNext()) {
            FilesKt.deleteRecursively((File) it.next());
        }
    }

    /* JADX INFO: compiled from: RunStore.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/record/RunStore$Companion;", "", "<init>", "()V", "RUN_JSON", "", "EVENTS", "USAGE_FIELDS", "", "", "ALPHABET", "ID_RE", "Lkotlin/text/Regex;", "screenPath", "id", "", "screenPath$app_release", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String screenPath$app_release(int id) {
            String str = String.format(Locale.US, "screens/%04d.jpg", Arrays.copyOf(new Object[]{Integer.valueOf(id)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }
}
