package com.wangzan101.mika.core.run.trace;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.cap.sandbox.ShareRules;
import com.wangzan101.mika.core.eval.RunFacts;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunTrace.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0007J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0014\u001a\u00020\fJ\u0010\u0010\u0015\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\rJ\u0006\u0010\u0017\u001a\u00020\u0011J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\fJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0014\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/run/trace/TraceStore;", "", "directory", "Ljava/io/File;", "byteLimit", "", "storageLimitBytes", "", "<init>", "(Ljava/io/File;IJ)V", "active", "", "", "Lcom/wangzan101/mika/core/run/trace/RunTrace;", "disk", "Lcom/wangzan101/mika/core/run/trace/TraceDisk;", "setStorageLimit", "", "bytes", RootControl.KEY_START, "id", RunFacts.LEGACY_FINISH, "trace", "stopAll", "recording", "", "archive", "Lcom/wangzan101/mika/core/run/trace/TraceArchive;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TraceStore {
    public static final int DEFAULT_LIMIT_MIB = 100;
    public static final long MIB = 1048576;
    private final Map<String, RunTrace> active;
    private final int byteLimit;
    private final File directory;
    private final TraceDisk disk;

    public TraceStore(File directory, int i, long j) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        this.directory = directory;
        this.byteLimit = i;
        this.active = new LinkedHashMap();
        this.disk = new TraceDisk(directory, j);
    }

    public /* synthetic */ TraceStore(File file, int i, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i2 & 2) != 0 ? 8388608 : i, (i2 & 4) != 0 ? ShareRules.MAX_BYTES : j);
    }

    public final void setStorageLimit(long bytes) {
        this.disk.setLimit(bytes);
    }

    public final synchronized RunTrace start(String id) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(id, "id");
        Object obj = null;
        if (TraceDisk.INSTANCE.getRUN_ID().matches(id) && !this.active.containsKey(id)) {
            File file = new File(this.directory, id);
            try {
                Result.Companion companion = Result.INSTANCE;
                TraceStore traceStore = this;
                if (!this.disk.open(file)) {
                    return null;
                }
                try {
                    TraceArchive traceArchive = new TraceArchive(file, this.disk);
                    traceArchive.initialize$core();
                    RunTrace runTrace = new RunTrace(traceArchive, this.byteLimit);
                    this.active.put(id, runTrace);
                    objM9749constructorimpl = Result.m9749constructorimpl(runTrace);
                } catch (Exception e) {
                    this.disk.close(file);
                    throw e;
                }
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (!Result.m9755isFailureimpl(objM9749constructorimpl)) {
                obj = objM9749constructorimpl;
            }
            return (RunTrace) obj;
        }
        return null;
    }

    public final synchronized void finish(RunTrace trace) {
        if (trace != null) {
            if (this.active.remove(trace.getArchive().getRunId(), trace)) {
                try {
                    RunTrace.finish$core$default(trace, null, null, null, 7, null);
                    this.disk.close(trace.getArchive().getDir());
                } catch (Throwable th) {
                    this.disk.close(trace.getArchive().getDir());
                    throw th;
                }
            }
        }
    }

    public final synchronized void stopAll() {
        for (RunTrace runTrace : this.active.values()) {
            try {
                RunTrace.finish$core$default(runTrace, "recording_disabled", null, null, 6, null);
                this.disk.close(runTrace.getArchive().getDir());
            } catch (Throwable th) {
                this.disk.close(runTrace.getArchive().getDir());
                throw th;
            }
        }
        this.active.clear();
    }

    public final synchronized boolean recording(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.active.containsKey(id);
    }

    public final TraceArchive archive(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (!TraceDisk.INSTANCE.getRUN_ID().matches(id)) {
            return null;
        }
        TraceArchive traceArchive = new TraceArchive(new File(this.directory, id), this.disk);
        if (traceArchive.getRoot().isFile()) {
            return traceArchive;
        }
        return null;
    }
}
