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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J:\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u0013H\u0016J \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/remote/ScopedRemoteTaskFiles;", "Lcom/wangzan101/mika/core/remote/RemoteTaskFiles;", "delegate", "owner", "", "<init>", "(Lcom/wangzan101/mika/core/remote/RemoteTaskFiles;Ljava/lang/String;)V", "uploads", "Lcom/wangzan101/mika/core/remote/RemoteUploads;", "getUploads", "()Lcom/wangzan101/mika/core/remote/RemoteUploads;", RootControl.KEY_START, "Lcom/wangzan101/mika/core/remote/RemoteTask;", TaskService.EXTRA_CONVERSATION, TaskService.EXTRA_GOAL, "files", "", "Lcom/wangzan101/mika/core/remote/Upload;", "launch", "Lkotlin/Function1;", "read", "", "taskId", "file", "Lcom/wangzan101/mika/core/remote/TaskFile;", "offset", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ScopedRemoteTaskFiles implements RemoteTaskFiles {
    private final RemoteTaskFiles delegate;
    private final RemoteUploads uploads;

    public ScopedRemoteTaskFiles(RemoteTaskFiles delegate, String owner) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.delegate = delegate;
        this.uploads = delegate.getUploads().scope(owner);
    }

    @Override // com.wangzan101.mika.core.remote.RemoteTaskFiles
    public RemoteTaskFiles scope(String str) {
        return RemoteTaskFiles.DefaultImpls.scope(this, str);
    }

    @Override // com.wangzan101.mika.core.remote.RemoteTaskFiles
    public RemoteUploads getUploads() {
        return this.uploads;
    }

    @Override // com.wangzan101.mika.core.remote.RemoteTaskFiles
    public RemoteTask start(String conversation, String goal, List<Upload> files, Function1<? super String, RemoteTask> launch) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(launch, "launch");
        return this.delegate.start(conversation, goal, files, launch);
    }

    @Override // com.wangzan101.mika.core.remote.RemoteTaskFiles
    public byte[] read(String taskId, TaskFile file, long offset) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(file, "file");
        return this.delegate.read(taskId, file, offset);
    }
}
