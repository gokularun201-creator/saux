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

/* JADX INFO: compiled from: WechatApi.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tBA\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J7\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0011¨\u0006*"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatQrStart;", "", "ret", "", "errmsg", "", "qrcode", "qrContent", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRet", "()I", "getErrmsg", "()Ljava/lang/String;", "getQrcode", "getQrContent$annotations", "()V", "getQrContent", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class WechatQrStart {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String errmsg;
    private final String qrContent;
    private final String qrcode;
    private final int ret;

    public WechatQrStart() {
        this(0, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ WechatQrStart copy$default(WechatQrStart wechatQrStart, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = wechatQrStart.ret;
        }
        if ((i2 & 2) != 0) {
            str = wechatQrStart.errmsg;
        }
        if ((i2 & 4) != 0) {
            str2 = wechatQrStart.qrcode;
        }
        if ((i2 & 8) != 0) {
            str3 = wechatQrStart.qrContent;
        }
        return wechatQrStart.copy(i, str, str2, str3);
    }

    @SerialName("qrcode_img_content")
    public static /* synthetic */ void getQrContent$annotations() {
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
    public final String getQrcode() {
        return this.qrcode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getQrContent() {
        return this.qrContent;
    }

    public final WechatQrStart copy(int ret, String errmsg, String qrcode, String qrContent) {
        return new WechatQrStart(ret, errmsg, qrcode, qrContent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WechatQrStart)) {
            return false;
        }
        WechatQrStart wechatQrStart = (WechatQrStart) other;
        return this.ret == wechatQrStart.ret && Intrinsics.areEqual(this.errmsg, wechatQrStart.errmsg) && Intrinsics.areEqual(this.qrcode, wechatQrStart.qrcode) && Intrinsics.areEqual(this.qrContent, wechatQrStart.qrContent);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.ret) * 31;
        String str = this.errmsg;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.qrcode;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.qrContent;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "WechatQrStart(ret=" + this.ret + ", errmsg=" + this.errmsg + ", qrcode=" + this.qrcode + ", qrContent=" + this.qrContent + ")";
    }

    /* JADX INFO: compiled from: WechatApi.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatQrStart$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/cap/wechat/WechatQrStart;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<WechatQrStart> serializer() {
            return WechatQrStart$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WechatQrStart(int i, int i2, String str, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        this.ret = (i & 1) == 0 ? 0 : i2;
        if ((i & 2) == 0) {
            this.errmsg = null;
        } else {
            this.errmsg = str;
        }
        if ((i & 4) == 0) {
            this.qrcode = null;
        } else {
            this.qrcode = str2;
        }
        if ((i & 8) == 0) {
            this.qrContent = null;
        } else {
            this.qrContent = str3;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(WechatQrStart self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.ret != 0) {
            output.encodeIntElement(serialDesc, 0, self.ret);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.errmsg != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.errmsg);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.qrcode != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.qrcode);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.qrContent == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.qrContent);
    }

    public WechatQrStart(int i, String str, String str2, String str3) {
        this.ret = i;
        this.errmsg = str;
        this.qrcode = str2;
        this.qrContent = str3;
    }

    public /* synthetic */ WechatQrStart(int i, String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3);
    }

    public final int getRet() {
        return this.ret;
    }

    public final String getErrmsg() {
        return this.errmsg;
    }

    public final String getQrcode() {
        return this.qrcode;
    }

    public final String getQrContent() {
        return this.qrContent;
    }
}
