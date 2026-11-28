package com.wangzan101.mika.core.cap.wechat;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: WechatApi.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 72\u00020\u0001:\u000267BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fB_\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0010J\b\u0010\u001f\u001a\u0004\u0018\u00010 J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003JY\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\t\u0010-\u001a\u00020\u0005HÖ\u0001J%\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0001¢\u0006\u0002\b5R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0014R\u001e\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u0014R\u001e\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0014R\u001e\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0014¨\u00068"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatQrStatus;", "", "ret", "", "errmsg", "", NotificationCompat.CATEGORY_STATUS, HelperHandoff.KEY_TOKEN, "botId", "baseUrl", "ownerId", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRet", "()I", "getErrmsg", "()Ljava/lang/String;", "getStatus", "getToken$annotations", "()V", "getToken", "getBotId$annotations", "getBotId", "getBaseUrl$annotations", "getBaseUrl", "getOwnerId$annotations", "getOwnerId", "account", "Lcom/wangzan101/mika/core/cap/wechat/WechatAccount;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class WechatQrStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String baseUrl;
    private final String botId;
    private final String errmsg;
    private final String ownerId;
    private final int ret;
    private final String status;
    private final String token;

    public WechatQrStatus() {
        this(0, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 127, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ WechatQrStatus copy$default(WechatQrStatus wechatQrStatus, int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = wechatQrStatus.ret;
        }
        if ((i2 & 2) != 0) {
            str = wechatQrStatus.errmsg;
        }
        String str7 = str;
        if ((i2 & 4) != 0) {
            str2 = wechatQrStatus.status;
        }
        String str8 = str2;
        if ((i2 & 8) != 0) {
            str3 = wechatQrStatus.token;
        }
        String str9 = str3;
        if ((i2 & 16) != 0) {
            str4 = wechatQrStatus.botId;
        }
        String str10 = str4;
        if ((i2 & 32) != 0) {
            str5 = wechatQrStatus.baseUrl;
        }
        String str11 = str5;
        if ((i2 & 64) != 0) {
            str6 = wechatQrStatus.ownerId;
        }
        return wechatQrStatus.copy(i, str7, str8, str9, str10, str11, str6);
    }

    @SerialName("baseurl")
    public static /* synthetic */ void getBaseUrl$annotations() {
    }

    @SerialName("ilink_bot_id")
    public static /* synthetic */ void getBotId$annotations() {
    }

    @SerialName("ilink_user_id")
    public static /* synthetic */ void getOwnerId$annotations() {
    }

    @SerialName("bot_token")
    public static /* synthetic */ void getToken$annotations() {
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
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBotId() {
        return this.botId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBaseUrl() {
        return this.baseUrl;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOwnerId() {
        return this.ownerId;
    }

    public final WechatQrStatus copy(int ret, String errmsg, String status, String token, String botId, String baseUrl, String ownerId) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new WechatQrStatus(ret, errmsg, status, token, botId, baseUrl, ownerId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WechatQrStatus)) {
            return false;
        }
        WechatQrStatus wechatQrStatus = (WechatQrStatus) other;
        return this.ret == wechatQrStatus.ret && Intrinsics.areEqual(this.errmsg, wechatQrStatus.errmsg) && Intrinsics.areEqual(this.status, wechatQrStatus.status) && Intrinsics.areEqual(this.token, wechatQrStatus.token) && Intrinsics.areEqual(this.botId, wechatQrStatus.botId) && Intrinsics.areEqual(this.baseUrl, wechatQrStatus.baseUrl) && Intrinsics.areEqual(this.ownerId, wechatQrStatus.ownerId);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.ret) * 31;
        String str = this.errmsg;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.status.hashCode()) * 31;
        String str2 = this.token;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.botId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.baseUrl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ownerId;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "WechatQrStatus(ret=" + this.ret + ", errmsg=" + this.errmsg + ", status=" + this.status + ", token=" + this.token + ", botId=" + this.botId + ", baseUrl=" + this.baseUrl + ", ownerId=" + this.ownerId + ")";
    }

    /* JADX INFO: compiled from: WechatApi.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatQrStatus$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/cap/wechat/WechatQrStatus;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<WechatQrStatus> serializer() {
            return WechatQrStatus$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WechatQrStatus(int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, SerializationConstructorMarker serializationConstructorMarker) {
        this.ret = (i & 1) == 0 ? 0 : i2;
        if ((i & 2) == 0) {
            this.errmsg = null;
        } else {
            this.errmsg = str;
        }
        if ((i & 4) == 0) {
            this.status = "wait";
        } else {
            this.status = str2;
        }
        if ((i & 8) == 0) {
            this.token = null;
        } else {
            this.token = str3;
        }
        if ((i & 16) == 0) {
            this.botId = null;
        } else {
            this.botId = str4;
        }
        if ((i & 32) == 0) {
            this.baseUrl = null;
        } else {
            this.baseUrl = str5;
        }
        if ((i & 64) == 0) {
            this.ownerId = null;
        } else {
            this.ownerId = str6;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(WechatQrStatus self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.ret != 0) {
            output.encodeIntElement(serialDesc, 0, self.ret);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.errmsg != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.errmsg);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.status, "wait")) {
            output.encodeStringElement(serialDesc, 2, self.status);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.token != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.token);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.botId != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.botId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.baseUrl != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.baseUrl);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 6) && self.ownerId == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.ownerId);
    }

    public WechatQrStatus(int i, String str, String status, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.ret = i;
        this.errmsg = str;
        this.status = status;
        this.token = str2;
        this.botId = str3;
        this.baseUrl = str4;
        this.ownerId = str5;
    }

    public final int getRet() {
        return this.ret;
    }

    public final String getErrmsg() {
        return this.errmsg;
    }

    public /* synthetic */ WechatQrStatus(int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? "wait" : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : str5, (i2 & 64) == 0 ? str6 : null);
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getBotId() {
        return this.botId;
    }

    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final String getOwnerId() {
        return this.ownerId;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0039  */
    public final WechatAccount account() {
        String str;
        String str2;
        String str3;
        if (!Intrinsics.areEqual(this.status, "confirmed") || (str = this.token) == null || StringsKt.isBlank(str) || (str2 = this.ownerId) == null || StringsKt.isBlank(str2)) {
            return null;
        }
        String str4 = this.token;
        String str5 = this.baseUrl;
        if (str5 != null) {
            String str6 = str5;
            str3 = StringsKt.isBlank(str6) ? null : str6;
            if (str3 == null) {
                str3 = "https://ilinkai.weixin.qq.com";
            }
        } else {
            str3 = "https://ilinkai.weixin.qq.com";
        }
        String str7 = this.botId;
        if (str7 == null) {
            str7 = "";
        }
        return new WechatAccount(str4, str3, str7, this.ownerId);
    }
}
