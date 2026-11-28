package com.wangzan101.mika.core.remote;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteTaskFiles.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J:\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\u0011H&J \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/remote/RemoteTaskFiles;", "", "uploads", "Lcom/wangzan101/mika/core/remote/RemoteUploads;", "getUploads", "()Lcom/wangzan101/mika/core/remote/RemoteUploads;", "scope", "owner", "", RootControl.KEY_START, "Lcom/wangzan101/mika/core/remote/RemoteTask;", TaskService.EXTRA_CONVERSATION, TaskService.EXTRA_GOAL, "files", "", "Lcom/wangzan101/mika/core/remote/Upload;", "launch", "Lkotlin/Function1;", "read", "", "taskId", "file", "Lcom/wangzan101/mika/core/remote/TaskFile;", "offset", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RemoteTaskFiles {
    RemoteUploads getUploads();

    byte[] read(String taskId, TaskFile file, long offset);

    RemoteTaskFiles scope(String owner);

    RemoteTask start(String conversation, String goal, List<Upload> files, Function1<? super String, RemoteTask> launch);

    /* JADX INFO: compiled from: RemoteTaskFiles.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static RemoteTaskFiles scope(RemoteTaskFiles remoteTaskFiles, String owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            return new ScopedRemoteTaskFiles(remoteTaskFiles, owner);
        }
    }
}
