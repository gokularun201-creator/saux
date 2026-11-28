package com.wangzan101.mika.task;

import com.wangzan101.mika.core.run.record.RunSink;
import com.wangzan101.mika.core.run.trace.RunTrace;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunAssembly.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/task/RunRecord;", "", "sink", "Lcom/wangzan101/mika/core/run/record/RunSink;", "trace", "Lcom/wangzan101/mika/core/run/trace/RunTrace;", "<init>", "(Lcom/wangzan101/mika/core/run/record/RunSink;Lcom/wangzan101/mika/core/run/trace/RunTrace;)V", "getSink", "()Lcom/wangzan101/mika/core/run/record/RunSink;", "getTrace", "()Lcom/wangzan101/mika/core/run/trace/RunTrace;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunRecord {
    public static final int $stable = 8;
    private final RunSink sink;
    private final RunTrace trace;

    public RunRecord(RunSink sink, RunTrace runTrace) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.sink = sink;
        this.trace = runTrace;
    }

    public final RunSink getSink() {
        return this.sink;
    }

    public final RunTrace getTrace() {
        return this.trace;
    }
}
