package com.wangzan101.mika.core.run.record;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: RunMetricsStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000fJ\u001b\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nJ\"\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\r2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0019J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J\u0016\u0010\u001b\u001a\u00020\u00142\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/core/run/record/RunMetricsStore;", "", "file", "Ljava/io/File;", "keep", "", "<init>", "(Ljava/io/File;I)V", McpCategory.ALL, "", "Lcom/wangzan101/mika/core/run/record/RunMetrics;", "byIds", "", "", "runIds", "", "recent", "n", "(Ljava/lang/Integer;)Ljava/util/List;", "append", "", "m", "update", "runId", "change", "Lkotlin/Function1;", "read", "write", "list", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunMetricsStore {
    public static final int DEFAULT_KEEP = 500;
    public static final String FILE_NAME = "run-metrics.jsonl";
    private final File file;
    private final int keep;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Object LOCK = new Object();
    private static final Json JSON = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.run.record.RunMetricsStore$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return RunMetricsStore.JSON$lambda$23((JsonBuilder) obj);
        }
    }, 1, null);
    private static final Json EXPORT = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.run.record.RunMetricsStore$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return RunMetricsStore.EXPORT$lambda$24((JsonBuilder) obj);
        }
    }, 1, null);

    public RunMetricsStore(File file, int i) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
        this.keep = i;
        if (i <= 0) {
            throw new IllegalArgumentException("keep must be positive".toString());
        }
    }

    public /* synthetic */ RunMetricsStore(File file, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i2 & 2) != 0 ? 500 : i);
    }

    public final List<RunMetrics> all() {
        List<RunMetrics> list;
        synchronized (LOCK) {
            list = read();
        }
        return list;
    }

    public final Map<String, RunMetrics> byIds(final Set<String> runIds) {
        Map mapEmptyMap;
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(runIds, "runIds");
        synchronized (LOCK) {
            try {
                ArrayList arrayList = new ArrayList();
                for (Object obj : runIds) {
                    if (((String) obj).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                final ArrayList arrayList2 = arrayList;
                if (arrayList2.isEmpty() || !this.file.isFile()) {
                    mapEmptyMap = MapsKt.emptyMap();
                } else {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        RunMetricsStore runMetricsStore = this;
                        objM9749constructorimpl = Result.m9749constructorimpl(FilesKt.readLines$default(this.file, null, 1, null));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    List listEmptyList = CollectionsKt.emptyList();
                    if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                        objM9749constructorimpl = listEmptyList;
                    }
                    Sequence sequenceFilter = SequencesKt.filter(SequencesKt.mapNotNull(SequencesKt.filter(CollectionsKt.asSequence((List) objM9749constructorimpl), new Function1() { // from class: com.wangzan101.mika.core.run.record.RunMetricsStore$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Boolean.valueOf(RunMetricsStore.byIds$lambda$10$lambda$5(arrayList2, (String) obj2));
                        }
                    }), new Function1() { // from class: com.wangzan101.mika.core.run.record.RunMetricsStore$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return RunMetricsStore.byIds$lambda$10$lambda$7(this.f$0, (String) obj2);
                        }
                    }), new Function1() { // from class: com.wangzan101.mika.core.run.record.RunMetricsStore$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Boolean.valueOf(RunMetricsStore.byIds$lambda$10$lambda$8(runIds, (RunMetrics) obj2));
                        }
                    });
                    mapEmptyMap = new LinkedHashMap();
                    for (Object obj2 : sequenceFilter) {
                        mapEmptyMap.put(((RunMetrics) obj2).getRunId(), obj2);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mapEmptyMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean byIds$lambda$10$lambda$5(List list, String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (StringsKt.contains$default((CharSequence) line, (CharSequence) it.next(), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RunMetrics byIds$lambda$10$lambda$7(RunMetricsStore runMetricsStore, String it) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl((RunMetrics) JSON.decodeFromString(RunMetrics.INSTANCE.serializer(), it));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        return (RunMetrics) objM9749constructorimpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean byIds$lambda$10$lambda$8(Set set, RunMetrics it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return set.contains(it.getRunId());
    }

    public final List<RunMetrics> recent(Integer n) {
        List<RunMetrics> listAll = all();
        return n == null ? listAll : CollectionsKt.takeLast(listAll, n.intValue());
    }

    public final void append(RunMetrics m) {
        Intrinsics.checkNotNullParameter(m, "m");
        synchronized (LOCK) {
            List<RunMetrics> list = read();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                RunMetrics runMetrics = (RunMetrics) obj;
                if (m.getRunId().length() == 0 || !Intrinsics.areEqual(runMetrics.getRunId(), m.getRunId())) {
                    arrayList.add(obj);
                }
            }
            write(CollectionsKt.plus((Collection<? extends RunMetrics>) arrayList, m));
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void update(String runId, Function1<? super RunMetrics, RunMetrics> change) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(change, "change");
        synchronized (LOCK) {
            List<RunMetrics> list = read();
            List<RunMetrics> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((RunMetrics) it.next()).getRunId(), runId)) {
                        List<RunMetrics> list3 = list;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                        for (RunMetrics runMetricsInvoke : list3) {
                            if (Intrinsics.areEqual(runMetricsInvoke.getRunId(), runId)) {
                                runMetricsInvoke = change.invoke(runMetricsInvoke);
                            }
                            arrayList.add(runMetricsInvoke);
                        }
                        write(arrayList);
                        break;
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final List<RunMetrics> read() {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        if (!this.file.isFile()) {
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            RunMetricsStore runMetricsStore = this;
            objM9749constructorimpl = Result.m9749constructorimpl(FilesKt.readLines$default(this.file, null, 1, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = listEmptyList;
        }
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : (List) objM9749constructorimpl) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str : arrayList) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                RunMetricsStore runMetricsStore2 = this;
                objM9749constructorimpl2 = Result.m9749constructorimpl((RunMetrics) JSON.decodeFromString(RunMetrics.INSTANCE.serializer(), str));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                objM9749constructorimpl2 = null;
            }
            RunMetrics runMetrics = (RunMetrics) objM9749constructorimpl2;
            if (runMetrics != null) {
                arrayList2.add(runMetrics);
            }
        }
        return arrayList2;
    }

    private final void write(List<RunMetrics> list) {
        try {
            Result.Companion companion = Result.INSTANCE;
            RunMetricsStore runMetricsStore = this;
            File parentFile = this.file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            File file = new File(this.file.getPath() + ".tmp");
            FilesKt.writeText$default(file, CollectionsKt.joinToString$default(CollectionsKt.takeLast(list, this.keep), "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.run.record.RunMetricsStore$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RunMetricsStore.write$lambda$22$lambda$21((RunMetrics) obj);
                }
            }, 30, null), null, 2, null);
            Result.m9749constructorimpl(Files.move(file.toPath(), this.file.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence write$lambda$22$lambda$21(RunMetrics it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return JSON.encodeToString(RunMetrics.INSTANCE.serializer(), it) + StringUtils.LF;
    }

    /* JADX INFO: compiled from: RunMetricsStore.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\r\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0011\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/run/record/RunMetricsStore$Companion;", "", "<init>", "()V", "DEFAULT_KEEP", "", "FILE_NAME", "", "LOCK", "JSON", "Lkotlinx/serialization/json/Json;", "getJSON", "()Lkotlinx/serialization/json/Json;", "export", "list", "", "Lcom/wangzan101/mika/core/run/record/RunMetrics;", "EXPORT", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Json getJSON() {
            return RunMetricsStore.JSON;
        }

        public final String export(List<RunMetrics> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            return RunMetricsStore.EXPORT.encodeToString(BuiltinSerializersKt.ListSerializer(RunMetrics.INSTANCE.serializer()), list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JSON$lambda$23(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EXPORT$lambda$24(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }
}
