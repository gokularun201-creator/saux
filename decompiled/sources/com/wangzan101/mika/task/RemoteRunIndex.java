package com.wangzan101.mika.task;

import com.wangzan101.mika.core.remote.RemoteTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteRunExport.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H\u0016J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0004H&J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0004H&J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\u0004H&¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/task/RemoteRunIndex;", "", "scopeIndex", "owner", "", "task", "Lcom/wangzan101/mika/core/remote/RemoteTask;", "id", "rememberedRunId", "taskId", "taskForRun", "runId", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RemoteRunIndex {

    /* JADX INFO: compiled from: RemoteRunExport.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static RemoteRunIndex scopeIndex(RemoteRunIndex remoteRunIndex, String owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            return remoteRunIndex;
        }
    }

    String rememberedRunId(String taskId);

    RemoteRunIndex scopeIndex(String owner);

    RemoteTask task(String id);

    RemoteTask taskForRun(String runId);
}
