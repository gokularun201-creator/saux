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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: WechatImages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002-.B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\rJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J>\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0006HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001J%\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00002\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0001¢\u0006\u0002\b,R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0017\u0012\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0019\u0010\u0011¨\u0006/"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatCdnMedia;", "", "encryptQueryParam", "", "aesKey", "encryptType", "", "fullUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEncryptQueryParam$annotations", "()V", "getEncryptQueryParam", "()Ljava/lang/String;", "getAesKey$annotations", "getAesKey", "getEncryptType$annotations", "getEncryptType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFullUrl$annotations", "getFullUrl", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/wangzan101/mika/core/cap/wechat/WechatCdnMedia;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class WechatCdnMedia {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String aesKey;
    private final String encryptQueryParam;
    private final Integer encryptType;
    private final String fullUrl;

    public WechatCdnMedia() {
        this((String) null, (String) null, (Integer) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ WechatCdnMedia copy$default(WechatCdnMedia wechatCdnMedia, String str, String str2, Integer num, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wechatCdnMedia.encryptQueryParam;
        }
        if ((i & 2) != 0) {
            str2 = wechatCdnMedia.aesKey;
        }
        if ((i & 4) != 0) {
            num = wechatCdnMedia.encryptType;
        }
        if ((i & 8) != 0) {
            str3 = wechatCdnMedia.fullUrl;
        }
        return wechatCdnMedia.copy(str, str2, num, str3);
    }

    @SerialName("aes_key")
    public static /* synthetic */ void getAesKey$annotations() {
    }

    @SerialName("encrypt_query_param")
    public static /* synthetic */ void getEncryptQueryParam$annotations() {
    }

    @SerialName("encrypt_type")
    public static /* synthetic */ void getEncryptType$annotations() {
    }

    @SerialName("full_url")
    public static /* synthetic */ void getFullUrl$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEncryptQueryParam() {
        return this.encryptQueryParam;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAesKey() {
        return this.aesKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getEncryptType() {
        return this.encryptType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFullUrl() {
        return this.fullUrl;
    }

    public final WechatCdnMedia copy(String encryptQueryParam, String aesKey, Integer encryptType, String fullUrl) {
        return new WechatCdnMedia(encryptQueryParam, aesKey, encryptType, fullUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WechatCdnMedia)) {
            return false;
        }
        WechatCdnMedia wechatCdnMedia = (WechatCdnMedia) other;
        return Intrinsics.areEqual(this.encryptQueryParam, wechatCdnMedia.encryptQueryParam) && Intrinsics.areEqual(this.aesKey, wechatCdnMedia.aesKey) && Intrinsics.areEqual(this.encryptType, wechatCdnMedia.encryptType) && Intrinsics.areEqual(this.fullUrl, wechatCdnMedia.fullUrl);
    }

    public int hashCode() {
        String str = this.encryptQueryParam;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aesKey;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.encryptType;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.fullUrl;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "WechatCdnMedia(encryptQueryParam=" + this.encryptQueryParam + ", aesKey=" + this.aesKey + ", encryptType=" + this.encryptType + ", fullUrl=" + this.fullUrl + ")";
    }

    /* JADX INFO: compiled from: WechatImages.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatCdnMedia$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/cap/wechat/WechatCdnMedia;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<WechatCdnMedia> serializer() {
            return WechatCdnMedia$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WechatCdnMedia(int i, String str, String str2, Integer num, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.encryptQueryParam = null;
        } else {
            this.encryptQueryParam = str;
        }
        if ((i & 2) == 0) {
            this.aesKey = null;
        } else {
            this.aesKey = str2;
        }
        if ((i & 4) == 0) {
            this.encryptType = null;
        } else {
            this.encryptType = num;
        }
        if ((i & 8) == 0) {
            this.fullUrl = null;
        } else {
            this.fullUrl = str3;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(WechatCdnMedia self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.encryptQueryParam != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.encryptQueryParam);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.aesKey != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.aesKey);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.encryptType != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, IntSerializer.INSTANCE, self.encryptType);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.fullUrl == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.fullUrl);
    }

    public WechatCdnMedia(String str, String str2, Integer num, String str3) {
        this.encryptQueryParam = str;
        this.aesKey = str2;
        this.encryptType = num;
        this.fullUrl = str3;
    }

    public /* synthetic */ WechatCdnMedia(String str, String str2, Integer num, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : str3);
    }

    public final String getEncryptQueryParam() {
        return this.encryptQueryParam;
    }

    public final String getAesKey() {
        return this.aesKey;
    }

    public final Integer getEncryptType() {
        return this.encryptType;
    }

    public final String getFullUrl() {
        return this.fullUrl;
    }
}
