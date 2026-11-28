package com.wangzan101.mika.core.cap.wechat;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WechatImages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatDownloadedImage;", "", "bytes", "", "mimeType", "", "extension", "<init>", "([BLjava/lang/String;Ljava/lang/String;)V", "getBytes", "()[B", "getMimeType", "()Ljava/lang/String;", "getExtension", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WechatDownloadedImage {
    private final byte[] bytes;
    private final String extension;
    private final String mimeType;

    public static /* synthetic */ WechatDownloadedImage copy$default(WechatDownloadedImage wechatDownloadedImage, byte[] bArr, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            bArr = wechatDownloadedImage.bytes;
        }
        if ((i & 2) != 0) {
            str = wechatDownloadedImage.mimeType;
        }
        if ((i & 4) != 0) {
            str2 = wechatDownloadedImage.extension;
        }
        return wechatDownloadedImage.copy(bArr, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final byte[] getBytes() {
        return this.bytes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExtension() {
        return this.extension;
    }

    public final WechatDownloadedImage copy(byte[] bytes, String mimeType, String extension) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(extension, "extension");
        return new WechatDownloadedImage(bytes, mimeType, extension);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WechatDownloadedImage)) {
            return false;
        }
        WechatDownloadedImage wechatDownloadedImage = (WechatDownloadedImage) other;
        return Intrinsics.areEqual(this.bytes, wechatDownloadedImage.bytes) && Intrinsics.areEqual(this.mimeType, wechatDownloadedImage.mimeType) && Intrinsics.areEqual(this.extension, wechatDownloadedImage.extension);
    }

    public int hashCode() {
        return (((Arrays.hashCode(this.bytes) * 31) + this.mimeType.hashCode()) * 31) + this.extension.hashCode();
    }

    public String toString() {
        return "WechatDownloadedImage(bytes=" + Arrays.toString(this.bytes) + ", mimeType=" + this.mimeType + ", extension=" + this.extension + ")";
    }

    public WechatDownloadedImage(byte[] bytes, String mimeType, String extension) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(extension, "extension");
        this.bytes = bytes;
        this.mimeType = mimeType;
        this.extension = extension;
    }

    public final byte[] getBytes() {
        return this.bytes;
    }

    public final String getExtension() {
        return this.extension;
    }

    public final String getMimeType() {
        return this.mimeType;
    }
}
