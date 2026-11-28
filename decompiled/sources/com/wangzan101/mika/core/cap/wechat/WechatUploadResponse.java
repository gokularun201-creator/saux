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
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: WechatImages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 *2\u00020\u0001:\u0002)*B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tBA\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J7\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001J%\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\b(R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0011R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0011¨\u0006+"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatUploadResponse;", "", "ret", "", "errmsg", "", "uploadParam", "uploadFullUrl", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRet", "()I", "getErrmsg", "()Ljava/lang/String;", "getUploadParam$annotations", "()V", "getUploadParam", "getUploadFullUrl$annotations", "getUploadFullUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class WechatUploadResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String errmsg;
    private final int ret;
    private final String uploadFullUrl;
    private final String uploadParam;

    public WechatUploadResponse() {
        this(0, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ WechatUploadResponse copy$default(WechatUploadResponse wechatUploadResponse, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = wechatUploadResponse.ret;
        }
        if ((i2 & 2) != 0) {
            str = wechatUploadResponse.errmsg;
        }
        if ((i2 & 4) != 0) {
            str2 = wechatUploadResponse.uploadParam;
        }
        if ((i2 & 8) != 0) {
            str3 = wechatUploadResponse.uploadFullUrl;
        }
        return wechatUploadResponse.copy(i, str, str2, str3);
    }

    @SerialName("upload_full_url")
    public static /* synthetic */ void getUploadFullUrl$annotations() {
    }

    @SerialName("upload_param")
    public static /* synthetic */ void getUploadParam$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRet() {
        return this.ret;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getErrmsg() {
        return this.errmsg;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUploadParam() {
        return this.uploadParam;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUploadFullUrl() {
        return this.uploadFullUrl;
    }

    public final WechatUploadResponse copy(int ret, String errmsg, String uploadParam, String uploadFullUrl) {
        return new WechatUploadResponse(ret, errmsg, uploadParam, uploadFullUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WechatUploadResponse)) {
            return false;
        }
        WechatUploadResponse wechatUploadResponse = (WechatUploadResponse) other;
        return this.ret == wechatUploadResponse.ret && Intrinsics.areEqual(this.errmsg, wechatUploadResponse.errmsg) && Intrinsics.areEqual(this.uploadParam, wechatUploadResponse.uploadParam) && Intrinsics.areEqual(this.uploadFullUrl, wechatUploadResponse.uploadFullUrl);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.ret) * 31;
        String str = this.errmsg;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.uploadParam;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.uploadFullUrl;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "WechatUploadResponse(ret=" + this.ret + ", errmsg=" + this.errmsg + ", uploadParam=" + this.uploadParam + ", uploadFullUrl=" + this.uploadFullUrl + ")";
    }

    /* JADX INFO: compiled from: WechatImages.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatUploadResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/cap/wechat/WechatUploadResponse;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<WechatUploadResponse> serializer() {
            return WechatUploadResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WechatUploadResponse(int i, int i2, String str, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        this.ret = (i & 1) == 0 ? 0 : i2;
        if ((i & 2) == 0) {
            this.errmsg = null;
        } else {
            this.errmsg = str;
        }
        if ((i & 4) == 0) {
            this.uploadParam = null;
        } else {
            this.uploadParam = str2;
        }
        if ((i & 8) == 0) {
            this.uploadFullUrl = null;
        } else {
            this.uploadFullUrl = str3;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(WechatUploadResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.ret != 0) {
            output.encodeIntElement(serialDesc, 0, self.ret);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.errmsg != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.errmsg);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.uploadParam != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.uploadParam);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.uploadFullUrl == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.uploadFullUrl);
    }

    public WechatUploadResponse(int i, String str, String str2, String str3) {
        this.ret = i;
        this.errmsg = str;
        this.uploadParam = str2;
        this.uploadFullUrl = str3;
    }

    public /* synthetic */ WechatUploadResponse(int i, String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3);
    }

    public final int getRet() {
        return this.ret;
    }

    public final String getErrmsg() {
        return this.errmsg;
    }

    public final String getUploadParam() {
        return this.uploadParam;
    }

    public final String getUploadFullUrl() {
        return this.uploadFullUrl;
    }
}
