package com.wangzan101.mika.record;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.run.record.RunMetrics;
import com.wangzan101.mika.core.run.record.RunSink;
import com.wangzan101.mika.core.run.record.RunSummary;
import java.io.Closeable;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: RunStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 32\u00020\u00012\u00020\u0002:\u00013BM\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u0017H\u0016J\u0018\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u000bH\u0016J\b\u0010'\u001a\u00020\u000eH\u0016J\b\u0010(\u001a\u00020\u000eH\u0002J\u0010\u0010)\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u0017H\u0002J\u0018\u0010*\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u000bH\u0002J\b\u0010,\u001a\u00020\u000eH\u0002J,\u0010-\u001a\u0004\u0018\u0001H.\"\u0004\b\u0000\u0010.2\u0006\u0010/\u001a\u00020\u00042\f\u00100\u001a\b\u0012\u0004\u0012\u0002H.01H\u0082\b¢\u0006\u0002\u00102R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000b0\u00190\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/wangzan101/mika/record/RunHandle;", "Lcom/wangzan101/mika/core/run/record/RunSink;", "Ljava/io/Closeable;", "runId", "", "dir", "Ljava/io/File;", ShellService.KEY_COPY_SUMMARY, "Lcom/wangzan101/mika/core/run/record/RunSummary;", "encode", "Lkotlin/Function1;", "", "finished", "Lcom/wangzan101/mika/core/run/record/RunMetrics;", "", "<init>", "(Ljava/lang/String;Ljava/io/File;Lcom/wangzan101/mika/core/run/record/RunSummary;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getRunId", "()Ljava/lang/String;", "lock", "Ljava/lang/Object;", "events", "Lkotlin/collections/ArrayDeque;", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "frames", "Lkotlin/Pair;", "", "closing", "", "sinceSummary", "metrics", "Lcom/wangzan101/mika/core/run/record/RunMetrics$Builder;", "writer", "Ljava/lang/Thread;", NotificationCompat.CATEGORY_EVENT, "e", "media", "mediaId", "png", AppAfterTask.CLOSE, "drain", "write", "writeFrame", "id", "writeSummary", "safely", ExifInterface.GPS_DIRECTION_TRUE, "what", "block", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunHandle implements RunSink, Closeable {
    public static final long CLOSE_WAIT_MS = 10000;
    public static final int MAX_PENDING_FRAMES = 4;
    public static final int SUMMARY_EVERY = 10;
    private boolean closing;
    private final File dir;
    private final Function1<byte[], byte[]> encode;
    private final ArrayDeque<RunEvent> events;
    private final Function1<RunMetrics, Unit> finished;
    private final ArrayDeque<Pair<Integer, byte[]>> frames;
    private final Object lock;
    private final RunMetrics.Builder metrics;
    private final String runId;
    private int sinceSummary;
    private RunSummary summary;
    private final Thread writer;
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public RunHandle(String runId, File dir, RunSummary summary, Function1<? super byte[], byte[]> encode, Function1<? super RunMetrics, Unit> finished) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(encode, "encode");
        Intrinsics.checkNotNullParameter(finished, "finished");
        this.runId = runId;
        this.dir = dir;
        this.summary = summary;
        this.encode = encode;
        this.finished = finished;
        this.lock = new Object();
        this.events = new ArrayDeque<>();
        this.frames = new ArrayDeque<>();
        this.metrics = new RunMetrics.Builder(runId);
        Thread thread = new Thread(new Runnable() { // from class: com.wangzan101.mika.record.RunHandle$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.drain();
            }
        }, "mika-run-" + runId);
        thread.setDaemon(true);
        this.writer = thread;
        writeSummary();
        thread.start();
    }

    public final String getRunId() {
        return this.runId;
    }

    public /* synthetic */ RunHandle(String str, File file, RunSummary runSummary, Function1 function1, Function1 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, file, runSummary, function1, (i & 16) != 0 ? new Function1() { // from class: com.wangzan101.mika.record.RunHandle$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RunHandle._init_$lambda$0((RunMetrics) obj);
            }
        } : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(RunMetrics it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.run.record.RunSink
    public void event(RunEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        synchronized (this.lock) {
            if (this.closing) {
                return;
            }
            this.events.addLast(e);
            this.lock.notifyAll();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.wangzan101.mika.core.run.record.RunSink
    public void media(int mediaId, byte[] png) {
        Intrinsics.checkNotNullParameter(png, "png");
        synchronized (this.lock) {
            if (this.closing) {
                return;
            }
            if (this.frames.size() >= 4) {
                this.frames.removeFirst();
            }
            this.frames.addLast(TuplesKt.to(Integer.valueOf(mediaId), png));
            this.lock.notifyAll();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        synchronized (this.lock) {
            if (this.closing) {
                return;
            }
            this.closing = true;
            this.lock.notifyAll();
            Unit unit = Unit.INSTANCE;
            this.writer.join(10000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v6, types: [T, java.util.List] */
    public final void drain() {
        Pair<Integer, byte[]> pairRemoveFirstOrNull;
        boolean z;
        while (true) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = CollectionsKt.emptyList();
            synchronized (this.lock) {
                while (this.events.isEmpty() && this.frames.isEmpty() && !this.closing) {
                    this.lock.wait();
                }
                pairRemoveFirstOrNull = null;
                if (this.events.isEmpty() && this.frames.isEmpty()) {
                    writeSummary();
                    z = true;
                } else {
                    ?? list = CollectionsKt.toList(this.events);
                    this.events.clear();
                    objectRef.element = list;
                    pairRemoveFirstOrNull = ((List) objectRef.element).isEmpty() ? this.frames.removeFirstOrNull() : null;
                    z = false;
                }
                Unit unit = Unit.INSTANCE;
            }
            if (z) {
                break;
            }
            Iterator it = ((Iterable) objectRef.element).iterator();
            while (it.hasNext()) {
                write((RunEvent) it.next());
            }
            if (pairRemoveFirstOrNull != null) {
                writeFrame(pairRemoveFirstOrNull.component1().intValue(), pairRemoveFirstOrNull.component2());
            }
        }
        RunMetrics runMetricsBuild = this.metrics.build();
        if (runMetricsBuild != null) {
            try {
                this.finished.invoke(runMetricsBuild);
                Unit unit2 = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Result.m9749constructorimpl(Integer.valueOf(Log.w("RunStore", "could not write run metrics", th)));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th2));
                }
            }
        }
    }

    private final void write(RunEvent e) {
        this.summary = this.summary.with(e);
        this.metrics.add(e);
        try {
            FilesKt.appendText$default(new File(this.dir, RunStore.EVENTS), RunEvent.INSTANCE.encode(e) + StringUtils.LF, null, 2, null);
            Unit unit = Unit.INSTANCE;
        } catch (Throwable th) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m9749constructorimpl(Integer.valueOf(Log.w("RunStore", "could not write run event", th)));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
        }
        int i = this.sinceSummary + 1;
        this.sinceSummary = i;
        if ((e instanceof RunEvent.TaskEnded) || i >= 10) {
            writeSummary();
        }
    }

    private final void writeFrame(int id, byte[] png) {
        byte[] bArrInvoke;
        try {
            bArrInvoke = this.encode.invoke(png);
        } catch (Throwable th) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m9749constructorimpl(Integer.valueOf(Log.w("RunStore", "could not write run screen", th)));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            bArrInvoke = null;
        }
        if (bArrInvoke == null) {
            return;
        }
        try {
            File file = new File(this.dir, RunStore.INSTANCE.screenPath$app_release(id));
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FilesKt.writeBytes(file, bArrInvoke);
            Unit unit = Unit.INSTANCE;
        } catch (Throwable th3) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Result.m9749constructorimpl(Integer.valueOf(Log.w("RunStore", "could not write run screen", th3)));
            } catch (Throwable th4) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th4));
            }
        }
    }

    private final void writeSummary() {
        this.sinceSummary = 0;
        try {
            File file = new File(this.dir, "run.json.tmp");
            FilesKt.writeText$default(file, RunEvent.INSTANCE.getJson().encodeToString(RunSummary.INSTANCE.serializer(), this.summary), null, 2, null);
            if (!file.renameTo(new File(this.dir, RunStore.RUN_JSON))) {
                throw new IllegalStateException("rename failed".toString());
            }
            Unit unit = Unit.INSTANCE;
        } catch (Throwable th) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m9749constructorimpl(Integer.valueOf(Log.w("RunStore", "could not write run summary", th)));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    private final <T> T safely(String what, Function0<? extends T> block) {
        try {
            return block.invoke();
        } catch (Throwable th) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m9749constructorimpl(Integer.valueOf(Log.w("RunStore", "could not write run " + what, th)));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            return null;
        }
    }
}
