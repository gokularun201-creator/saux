package com.wangzan101.mika.core.workspace;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceFileModels.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003J9\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001d\u001a\u00020\nHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/core/workspace/DeviceFileSearchResult;", "", "entries", "", "Lcom/wangzan101/mika/core/workspace/DeviceFileEntry;", "visited", "", "truncated", "", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/util/List;IZLjava/lang/String;)V", "getEntries", "()Ljava/util/List;", "getVisited", "()I", "getTruncated", "()Z", "getReason", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeviceFileSearchResult {
    private final List<DeviceFileEntry> entries;
    private final String reason;
    private final boolean truncated;
    private final int visited;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeviceFileSearchResult copy$default(DeviceFileSearchResult deviceFileSearchResult, List list, int i, boolean z, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = deviceFileSearchResult.entries;
        }
        if ((i2 & 2) != 0) {
            i = deviceFileSearchResult.visited;
        }
        if ((i2 & 4) != 0) {
            z = deviceFileSearchResult.truncated;
        }
        if ((i2 & 8) != 0) {
            str = deviceFileSearchResult.reason;
        }
        return deviceFileSearchResult.copy(list, i, z, str);
    }

    public final List<DeviceFileEntry> component1() {
        return this.entries;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getVisited() {
        return this.visited;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getTruncated() {
        return this.truncated;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    public final DeviceFileSearchResult copy(List<DeviceFileEntry> entries, int visited, boolean truncated, String reason) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        return new DeviceFileSearchResult(entries, visited, truncated, reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceFileSearchResult)) {
            return false;
        }
        DeviceFileSearchResult deviceFileSearchResult = (DeviceFileSearchResult) other;
        return Intrinsics.areEqual(this.entries, deviceFileSearchResult.entries) && this.visited == deviceFileSearchResult.visited && this.truncated == deviceFileSearchResult.truncated && Intrinsics.areEqual(this.reason, deviceFileSearchResult.reason);
    }

    public int hashCode() {
        int iHashCode = ((((this.entries.hashCode() * 31) + Integer.hashCode(this.visited)) * 31) + Boolean.hashCode(this.truncated)) * 31;
        String str = this.reason;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "DeviceFileSearchResult(entries=" + this.entries + ", visited=" + this.visited + ", truncated=" + this.truncated + ", reason=" + this.reason + ")";
    }

    public DeviceFileSearchResult(List<DeviceFileEntry> entries, int i, boolean z, String str) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.entries = entries;
        this.visited = i;
        this.truncated = z;
        this.reason = str;
    }

    public /* synthetic */ DeviceFileSearchResult(List list, int i, boolean z, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, i, z, (i2 & 8) != 0 ? null : str);
    }

    public final List<DeviceFileEntry> getEntries() {
        return this.entries;
    }

    public final String getReason() {
        return this.reason;
    }

    public final boolean getTruncated() {
        return this.truncated;
    }

    public final int getVisited() {
        return this.visited;
    }
}
