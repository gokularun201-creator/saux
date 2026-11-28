package com.wangzan101.mika.core.workspace;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceFileModels.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010$\u001a\u00020\nHÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\t\u0010&\u001a\u00020\nHÆ\u0003J\t\u0010'\u001a\u00020\u000eHÆ\u0003Jp\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\u000e2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\nHÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006."}, d2 = {"Lcom/wangzan101/mika/core/workspace/DeviceFileSearchQuery;", "", "path", "", "name", "extension", "modifiedAfter", "", "modifiedBefore", "maxDepth", "", "maxEntries", "timeoutMs", "includeDirectories", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;IIIZ)V", "getPath", "()Ljava/lang/String;", "getName", "getExtension", "getModifiedAfter", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getModifiedBefore", "getMaxDepth", "()I", "getMaxEntries", "getTimeoutMs", "getIncludeDirectories", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;IIIZ)Lcom/wangzan101/mika/core/workspace/DeviceFileSearchQuery;", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeviceFileSearchQuery {
    private final String extension;
    private final boolean includeDirectories;
    private final int maxDepth;
    private final int maxEntries;
    private final Long modifiedAfter;
    private final Long modifiedBefore;
    private final String name;
    private final String path;
    private final int timeoutMs;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExtension() {
        return this.extension;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getModifiedAfter() {
        return this.modifiedAfter;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getModifiedBefore() {
        return this.modifiedBefore;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMaxDepth() {
        return this.maxDepth;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getMaxEntries() {
        return this.maxEntries;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getTimeoutMs() {
        return this.timeoutMs;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIncludeDirectories() {
        return this.includeDirectories;
    }

    public final DeviceFileSearchQuery copy(String path, String name, String extension, Long modifiedAfter, Long modifiedBefore, int maxDepth, int maxEntries, int timeoutMs, boolean includeDirectories) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new DeviceFileSearchQuery(path, name, extension, modifiedAfter, modifiedBefore, maxDepth, maxEntries, timeoutMs, includeDirectories);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceFileSearchQuery)) {
            return false;
        }
        DeviceFileSearchQuery deviceFileSearchQuery = (DeviceFileSearchQuery) other;
        return Intrinsics.areEqual(this.path, deviceFileSearchQuery.path) && Intrinsics.areEqual(this.name, deviceFileSearchQuery.name) && Intrinsics.areEqual(this.extension, deviceFileSearchQuery.extension) && Intrinsics.areEqual(this.modifiedAfter, deviceFileSearchQuery.modifiedAfter) && Intrinsics.areEqual(this.modifiedBefore, deviceFileSearchQuery.modifiedBefore) && this.maxDepth == deviceFileSearchQuery.maxDepth && this.maxEntries == deviceFileSearchQuery.maxEntries && this.timeoutMs == deviceFileSearchQuery.timeoutMs && this.includeDirectories == deviceFileSearchQuery.includeDirectories;
    }

    public int hashCode() {
        int iHashCode = this.path.hashCode() * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.extension;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.modifiedAfter;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.modifiedBefore;
        return ((((((((iHashCode4 + (l2 != null ? l2.hashCode() : 0)) * 31) + Integer.hashCode(this.maxDepth)) * 31) + Integer.hashCode(this.maxEntries)) * 31) + Integer.hashCode(this.timeoutMs)) * 31) + Boolean.hashCode(this.includeDirectories);
    }

    public String toString() {
        return "DeviceFileSearchQuery(path=" + this.path + ", name=" + this.name + ", extension=" + this.extension + ", modifiedAfter=" + this.modifiedAfter + ", modifiedBefore=" + this.modifiedBefore + ", maxDepth=" + this.maxDepth + ", maxEntries=" + this.maxEntries + ", timeoutMs=" + this.timeoutMs + ", includeDirectories=" + this.includeDirectories + ")";
    }

    public DeviceFileSearchQuery(String path, String str, String str2, Long l, Long l2, int i, int i2, int i3, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
        this.name = str;
        this.extension = str2;
        this.modifiedAfter = l;
        this.modifiedBefore = l2;
        this.maxDepth = i;
        this.maxEntries = i2;
        this.timeoutMs = i3;
        this.includeDirectories = z;
    }

    public /* synthetic */ DeviceFileSearchQuery(String str, String str2, String str3, Long l, Long l2, int i, int i2, int i3, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, l, l2, i, i2, i3, (i4 & 256) != 0 ? false : z);
    }

    public final String getPath() {
        return this.path;
    }

    public final String getName() {
        return this.name;
    }

    public final String getExtension() {
        return this.extension;
    }

    public final Long getModifiedAfter() {
        return this.modifiedAfter;
    }

    public final Long getModifiedBefore() {
        return this.modifiedBefore;
    }

    public final int getMaxDepth() {
        return this.maxDepth;
    }

    public final int getMaxEntries() {
        return this.maxEntries;
    }

    public final int getTimeoutMs() {
        return this.timeoutMs;
    }

    public final boolean getIncludeDirectories() {
        return this.includeDirectories;
    }
}
