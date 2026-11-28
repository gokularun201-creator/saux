package com.wangzan101.mika.core.cap.wechat;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WechatImages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/PreparedWechatImage;", "", "fileKey", "", "keyHex", "plainSize", "", "md5", "encrypted", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;[B)V", "getFileKey", "()Ljava/lang/String;", "getKeyHex", "getPlainSize", "()I", "getMd5", "getEncrypted", "()[B", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PreparedWechatImage {
    private final byte[] encrypted;
    private final String fileKey;
    private final String keyHex;
    private final String md5;
    private final int plainSize;

    public static /* synthetic */ PreparedWechatImage copy$default(PreparedWechatImage preparedWechatImage, String str, String str2, int i, String str3, byte[] bArr, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = preparedWechatImage.fileKey;
        }
        if ((i2 & 2) != 0) {
            str2 = preparedWechatImage.keyHex;
        }
        String str4 = str2;
        if ((i2 & 4) != 0) {
            i = preparedWechatImage.plainSize;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            str3 = preparedWechatImage.md5;
        }
        String str5 = str3;
        if ((i2 & 16) != 0) {
            bArr = preparedWechatImage.encrypted;
        }
        return preparedWechatImage.copy(str, str4, i3, str5, bArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFileKey() {
        return this.fileKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getKeyHex() {
        return this.keyHex;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPlainSize() {
        return this.plainSize;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMd5() {
        return this.md5;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final byte[] getEncrypted() {
        return this.encrypted;
    }

    public final PreparedWechatImage copy(String fileKey, String keyHex, int plainSize, String md5, byte[] encrypted) {
        Intrinsics.checkNotNullParameter(fileKey, "fileKey");
        Intrinsics.checkNotNullParameter(keyHex, "keyHex");
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(encrypted, "encrypted");
        return new PreparedWechatImage(fileKey, keyHex, plainSize, md5, encrypted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreparedWechatImage)) {
            return false;
        }
        PreparedWechatImage preparedWechatImage = (PreparedWechatImage) other;
        return Intrinsics.areEqual(this.fileKey, preparedWechatImage.fileKey) && Intrinsics.areEqual(this.keyHex, preparedWechatImage.keyHex) && this.plainSize == preparedWechatImage.plainSize && Intrinsics.areEqual(this.md5, preparedWechatImage.md5) && Intrinsics.areEqual(this.encrypted, preparedWechatImage.encrypted);
    }

    public int hashCode() {
        return (((((((this.fileKey.hashCode() * 31) + this.keyHex.hashCode()) * 31) + Integer.hashCode(this.plainSize)) * 31) + this.md5.hashCode()) * 31) + Arrays.hashCode(this.encrypted);
    }

    public String toString() {
        return "PreparedWechatImage(fileKey=" + this.fileKey + ", keyHex=" + this.keyHex + ", plainSize=" + this.plainSize + ", md5=" + this.md5 + ", encrypted=" + Arrays.toString(this.encrypted) + ")";
    }

    public PreparedWechatImage(String fileKey, String keyHex, int i, String md5, byte[] encrypted) {
        Intrinsics.checkNotNullParameter(fileKey, "fileKey");
        Intrinsics.checkNotNullParameter(keyHex, "keyHex");
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(encrypted, "encrypted");
        this.fileKey = fileKey;
        this.keyHex = keyHex;
        this.plainSize = i;
        this.md5 = md5;
        this.encrypted = encrypted;
    }

    public final byte[] getEncrypted() {
        return this.encrypted;
    }

    public final String getFileKey() {
        return this.fileKey;
    }

    public final String getKeyHex() {
        return this.keyHex;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final int getPlainSize() {
        return this.plainSize;
    }
}
