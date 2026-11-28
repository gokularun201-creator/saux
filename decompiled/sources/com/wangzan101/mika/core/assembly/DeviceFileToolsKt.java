package com.wangzan101.mika.core.assembly;

import com.wangzan101.mika.core.cap.devicefiles.DeviceFileTool;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.AgentTool;
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.task.TaskService;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceFileTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¨\u0006\b"}, d2 = {"searchAndCopyTools", "", "Lcom/wangzan101/mika/core/tool/AgentTool;", "owner", "", "unavailable", "", TaskService.EXTRA_SOURCE, ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DeviceFileToolsKt {
    public static final List<AgentTool> searchAndCopyTools(String owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        return CollectionsKt.listOf((Object[]) new DeviceFileTool[]{new SearchDeviceFiles(owner), new CopyDeviceFile(owner)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void unavailable(String str) throws SandboxError {
        throw new SandboxError("device_access_denied", str + " access is unavailable for this task.", true);
    }
}
