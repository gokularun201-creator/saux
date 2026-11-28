package com.wangzan101.mika.core.export;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExportContracts.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportFileRef;", "", "name", "", "sizeBytes", "", "request", "Lcom/wangzan101/mika/core/export/AssetRequest;", "<init>", "(Ljava/lang/String;JLcom/wangzan101/mika/core/export/AssetRequest;)V", "getName", "()Ljava/lang/String;", "getSizeBytes", "()J", "getRequest", "()Lcom/wangzan101/mika/core/export/AssetRequest;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExportFileRef {
    private final String name;
    private final AssetRequest request;
    private final long sizeBytes;

    public static /* synthetic */ ExportFileRef copy$default(ExportFileRef exportFileRef, String str, long j, AssetRequest assetRequest, int i, Object obj) {
        if ((i & 1) != 0) {
            str = exportFileRef.name;
        }
        if ((i & 2) != 0) {
            j = exportFileRef.sizeBytes;
        }
        if ((i & 4) != 0) {
            assetRequest = exportFileRef.request;
        }
        return exportFileRef.copy(str, j, assetRequest);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getSizeBytes() {
        return this.sizeBytes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AssetRequest getRequest() {
        return this.request;
    }

    public final ExportFileRef copy(String name, long sizeBytes, AssetRequest request) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(request, "request");
        return new ExportFileRef(name, sizeBytes, request);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportFileRef)) {
            return false;
        }
        ExportFileRef exportFileRef = (ExportFileRef) other;
        return Intrinsics.areEqual(this.name, exportFileRef.name) && this.sizeBytes == exportFileRef.sizeBytes && Intrinsics.areEqual(this.request, exportFileRef.request);
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + Long.hashCode(this.sizeBytes)) * 31) + this.request.hashCode();
    }

    public String toString() {
        return "ExportFileRef(name=" + this.name + ", sizeBytes=" + this.sizeBytes + ", request=" + this.request + ")";
    }

    public ExportFileRef(String name, long j, AssetRequest request) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(request, "request");
        this.name = name;
        this.sizeBytes = j;
        this.request = request;
    }

    public final String getName() {
        return this.name;
    }

    public final long getSizeBytes() {
        return this.sizeBytes;
    }

    public final AssetRequest getRequest() {
        return this.request;
    }
}
