package com.wangzan101.mika.core.cap.wechat;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: WechatImages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 C2\u00020\u0001:\u0002BCBO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010Bm\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000f\u0010\u0014J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u000bHÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u000eHÆ\u0003Jc\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u00106\u001a\u00020\u000b2\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u00020\u0005HÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001J%\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u00002\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@H\u0001¢\u0006\u0002\bAR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u001c\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001f\u0010\u001bR\u001c\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\u0018R\u001c\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0016\u001a\u0004\b#\u0010\u001bR\u001c\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0016\u001a\u0004\b%\u0010&R\u001c\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010\u0016\u001a\u0004\b(\u0010\u0018R\u001c\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b)\u0010\u0016\u001a\u0004\b*\u0010+¨\u0006D"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatUploadRequest;", "", "fileKey", "", "mediaType", "", "toUserId", "rawSize", "rawFileMd5", "fileSize", "noNeedThumb", "", "aesKey", "baseInfo", "Lcom/wangzan101/mika/core/cap/wechat/WechatBaseInfo;", "<init>", "(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;IZLjava/lang/String;Lcom/wangzan101/mika/core/cap/wechat/WechatBaseInfo;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ILjava/lang/String;ILjava/lang/String;IZLjava/lang/String;Lcom/wangzan101/mika/core/cap/wechat/WechatBaseInfo;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFileKey$annotations", "()V", "getFileKey", "()Ljava/lang/String;", "getMediaType$annotations", "getMediaType", "()I", "getToUserId$annotations", "getToUserId", "getRawSize$annotations", "getRawSize", "getRawFileMd5$annotations", "getRawFileMd5", "getFileSize$annotations", "getFileSize", "getNoNeedThumb$annotations", "getNoNeedThumb", "()Z", "getAesKey$annotations", "getAesKey", "getBaseInfo$annotations", "getBaseInfo", "()Lcom/wangzan101/mika/core/cap/wechat/WechatBaseInfo;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class WechatUploadRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String aesKey;
    private final WechatBaseInfo baseInfo;
    private final String fileKey;
    private final int fileSize;
    private final int mediaType;
    private final boolean noNeedThumb;
    private final String rawFileMd5;
    private final int rawSize;
    private final String toUserId;

    @SerialName("aeskey")
    public static /* synthetic */ void getAesKey$annotations() {
    }

    @SerialName("base_info")
    public static /* synthetic */ void getBaseInfo$annotations() {
    }

    @SerialName("filekey")
    public static /* synthetic */ void getFileKey$annotations() {
    }

    @SerialName("filesize")
    public static /* synthetic */ void getFileSize$annotations() {
    }

    @SerialName("media_type")
    public static /* synthetic */ void getMediaType$annotations() {
    }

    @SerialName("no_need_thumb")
    public static /* synthetic */ void getNoNeedThumb$annotations() {
    }

    @SerialName("rawfilemd5")
    public static /* synthetic */ void getRawFileMd5$annotations() {
    }

    @SerialName("rawsize")
    public static /* synthetic */ void getRawSize$annotations() {
    }

    @SerialName("to_user_id")
    public static /* synthetic */ void getToUserId$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFileKey() {
        return this.fileKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMediaType() {
        return this.mediaType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getToUserId() {
        return this.toUserId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getRawSize() {
        return this.rawSize;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRawFileMd5() {
        return this.rawFileMd5;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getFileSize() {
        return this.fileSize;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getNoNeedThumb() {
        return this.noNeedThumb;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAesKey() {
        return this.aesKey;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final WechatBaseInfo getBaseInfo() {
        return this.baseInfo;
    }

    public final WechatUploadRequest copy(String fileKey, int mediaType, String toUserId, int rawSize, String rawFileMd5, int fileSize, boolean noNeedThumb, String aesKey, WechatBaseInfo baseInfo) {
        Intrinsics.checkNotNullParameter(fileKey, "fileKey");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(rawFileMd5, "rawFileMd5");
        Intrinsics.checkNotNullParameter(aesKey, "aesKey");
        Intrinsics.checkNotNullParameter(baseInfo, "baseInfo");
        return new WechatUploadRequest(fileKey, mediaType, toUserId, rawSize, rawFileMd5, fileSize, noNeedThumb, aesKey, baseInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WechatUploadRequest)) {
            return false;
        }
        WechatUploadRequest wechatUploadRequest = (WechatUploadRequest) other;
        return Intrinsics.areEqual(this.fileKey, wechatUploadRequest.fileKey) && this.mediaType == wechatUploadRequest.mediaType && Intrinsics.areEqual(this.toUserId, wechatUploadRequest.toUserId) && this.rawSize == wechatUploadRequest.rawSize && Intrinsics.areEqual(this.rawFileMd5, wechatUploadRequest.rawFileMd5) && this.fileSize == wechatUploadRequest.fileSize && this.noNeedThumb == wechatUploadRequest.noNeedThumb && Intrinsics.areEqual(this.aesKey, wechatUploadRequest.aesKey) && Intrinsics.areEqual(this.baseInfo, wechatUploadRequest.baseInfo);
    }

    public int hashCode() {
        return (((((((((((((((this.fileKey.hashCode() * 31) + Integer.hashCode(this.mediaType)) * 31) + this.toUserId.hashCode()) * 31) + Integer.hashCode(this.rawSize)) * 31) + this.rawFileMd5.hashCode()) * 31) + Integer.hashCode(this.fileSize)) * 31) + Boolean.hashCode(this.noNeedThumb)) * 31) + this.aesKey.hashCode()) * 31) + this.baseInfo.hashCode();
    }

    public String toString() {
        return "WechatUploadRequest(fileKey=" + this.fileKey + ", mediaType=" + this.mediaType + ", toUserId=" + this.toUserId + ", rawSize=" + this.rawSize + ", rawFileMd5=" + this.rawFileMd5 + ", fileSize=" + this.fileSize + ", noNeedThumb=" + this.noNeedThumb + ", aesKey=" + this.aesKey + ", baseInfo=" + this.baseInfo + ")";
    }

    /* JADX INFO: compiled from: WechatImages.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatUploadRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/cap/wechat/WechatUploadRequest;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<WechatUploadRequest> serializer() {
            return WechatUploadRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WechatUploadRequest(int i, String str, int i2, String str2, int i3, String str3, int i4, boolean z, String str4, WechatBaseInfo wechatBaseInfo, SerializationConstructorMarker serializationConstructorMarker) {
        if (511 != (i & 511)) {
            PluginExceptionsKt.throwMissingFieldException(i, 511, WechatUploadRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.fileKey = str;
        this.mediaType = i2;
        this.toUserId = str2;
        this.rawSize = i3;
        this.rawFileMd5 = str3;
        this.fileSize = i4;
        this.noNeedThumb = z;
        this.aesKey = str4;
        this.baseInfo = wechatBaseInfo;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(WechatUploadRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.fileKey);
        output.encodeIntElement(serialDesc, 1, self.mediaType);
        output.encodeStringElement(serialDesc, 2, self.toUserId);
        output.encodeIntElement(serialDesc, 3, self.rawSize);
        output.encodeStringElement(serialDesc, 4, self.rawFileMd5);
        output.encodeIntElement(serialDesc, 5, self.fileSize);
        output.encodeBooleanElement(serialDesc, 6, self.noNeedThumb);
        output.encodeStringElement(serialDesc, 7, self.aesKey);
        output.encodeSerializableElement(serialDesc, 8, WechatBaseInfo$$serializer.INSTANCE, self.baseInfo);
    }

    public WechatUploadRequest(String fileKey, int i, String toUserId, int i2, String rawFileMd5, int i3, boolean z, String aesKey, WechatBaseInfo baseInfo) {
        Intrinsics.checkNotNullParameter(fileKey, "fileKey");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(rawFileMd5, "rawFileMd5");
        Intrinsics.checkNotNullParameter(aesKey, "aesKey");
        Intrinsics.checkNotNullParameter(baseInfo, "baseInfo");
        this.fileKey = fileKey;
        this.mediaType = i;
        this.toUserId = toUserId;
        this.rawSize = i2;
        this.rawFileMd5 = rawFileMd5;
        this.fileSize = i3;
        this.noNeedThumb = z;
        this.aesKey = aesKey;
        this.baseInfo = baseInfo;
    }

    public final String getFileKey() {
        return this.fileKey;
    }

    public final int getMediaType() {
        return this.mediaType;
    }

    public final String getToUserId() {
        return this.toUserId;
    }

    public final int getRawSize() {
        return this.rawSize;
    }

    public final String getRawFileMd5() {
        return this.rawFileMd5;
    }

    public final int getFileSize() {
        return this.fileSize;
    }

    public final boolean getNoNeedThumb() {
        return this.noNeedThumb;
    }

    public final String getAesKey() {
        return this.aesKey;
    }

    public final WechatBaseInfo getBaseInfo() {
        return this.baseInfo;
    }
}
