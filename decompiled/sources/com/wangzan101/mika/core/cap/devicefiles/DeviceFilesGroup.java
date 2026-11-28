package com.wangzan101.mika.core.cap.devicefiles;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.AgentTool;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceFilesCapability.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/cap/devicefiles/DeviceFilesGroup;", "", "<init>", "()V", "withSearchAndCopy", "", "Lcom/wangzan101/mika/core/tool/AgentTool;", "shared", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceFilesGroup {
    public static final DeviceFilesGroup INSTANCE = new DeviceFilesGroup();

    private DeviceFilesGroup() {
    }

    public final List<AgentTool> withSearchAndCopy(List<? extends AgentTool> shared) {
        Intrinsics.checkNotNullParameter(shared, "shared");
        return CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOf(ListDeviceFiles.INSTANCE), (Iterable) shared), (Iterable) CollectionsKt.listOf((Object[]) new DeviceFileTool[]{ListDirectoryHints.INSTANCE, UpdateDirectoryDescription.INSTANCE}));
    }
}
