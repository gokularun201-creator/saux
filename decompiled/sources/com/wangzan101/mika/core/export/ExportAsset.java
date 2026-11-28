package com.wangzan101.mika.core.export;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExportContracts.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportAsset;", "", "id", "", "kind", "Lcom/wangzan101/mika/core/export/AssetKind;", "fileName", "mime", "sizeBytes", "", "request", "Lcom/wangzan101/mika/core/export/AssetRequest;", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/export/AssetKind;Ljava/lang/String;Ljava/lang/String;JLcom/wangzan101/mika/core/export/AssetRequest;)V", "getId", "()Ljava/lang/String;", "getKind", "()Lcom/wangzan101/mika/core/export/AssetKind;", "getFileName", "getMime", "getSizeBytes", "()J", "getRequest", "()Lcom/wangzan101/mika/core/export/AssetRequest;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExportAsset {
    private final String fileName;
    private final String id;
    private final AssetKind kind;
    private final String mime;
    private final AssetRequest request;
    private final long sizeBytes;

    public static /* synthetic */ ExportAsset copy$default(ExportAsset exportAsset, String str, AssetKind assetKind, String str2, String str3, long j, AssetRequest assetRequest, int i, Object obj) {
        if ((i & 1) != 0) {
            str = exportAsset.id;
        }
        if ((i & 2) != 0) {
            assetKind = exportAsset.kind;
        }
        AssetKind assetKind2 = assetKind;
        if ((i & 4) != 0) {
            str2 = exportAsset.fileName;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            str3 = exportAsset.mime;
        }
        String str5 = str3;
        if ((i & 16) != 0) {
            j = exportAsset.sizeBytes;
        }
        long j2 = j;
        if ((i & 32) != 0) {
            assetRequest = exportAsset.request;
        }
        return exportAsset.copy(str, assetKind2, str4, str5, j2, assetRequest);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AssetKind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMime() {
        return this.mime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getSizeBytes() {
        return this.sizeBytes;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AssetRequest getRequest() {
        return this.request;
    }

    public final ExportAsset copy(String id, AssetKind kind, String fileName, String mime, long sizeBytes, AssetRequest request) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(mime, "mime");
        Intrinsics.checkNotNullParameter(request, "request");
        return new ExportAsset(id, kind, fileName, mime, sizeBytes, request);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportAsset)) {
            return false;
        }
        ExportAsset exportAsset = (ExportAsset) other;
        return Intrinsics.areEqual(this.id, exportAsset.id) && this.kind == exportAsset.kind && Intrinsics.areEqual(this.fileName, exportAsset.fileName) && Intrinsics.areEqual(this.mime, exportAsset.mime) && this.sizeBytes == exportAsset.sizeBytes && Intrinsics.areEqual(this.request, exportAsset.request);
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.kind.hashCode()) * 31) + this.fileName.hashCode()) * 31) + this.mime.hashCode()) * 31) + Long.hashCode(this.sizeBytes)) * 31) + this.request.hashCode();
    }

    public String toString() {
        return "ExportAsset(id=" + this.id + ", kind=" + this.kind + ", fileName=" + this.fileName + ", mime=" + this.mime + ", sizeBytes=" + this.sizeBytes + ", request=" + this.request + ")";
    }

    public ExportAsset(String id, AssetKind kind, String fileName, String mime, long j, AssetRequest request) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(mime, "mime");
        Intrinsics.checkNotNullParameter(request, "request");
        this.id = id;
        this.kind = kind;
        this.fileName = fileName;
        this.mime = mime;
        this.sizeBytes = j;
        this.request = request;
    }

    public final String getId() {
        return this.id;
    }

    public final AssetKind getKind() {
        return this.kind;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final String getMime() {
        return this.mime;
    }

    public final long getSizeBytes() {
        return this.sizeBytes;
    }

    public final AssetRequest getRequest() {
        return this.request;
    }
}
