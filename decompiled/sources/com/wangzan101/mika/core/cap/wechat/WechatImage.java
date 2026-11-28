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
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: WechatImages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002+,B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tB9\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0017J2\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u000bHÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001J%\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0001¢\u0006\u0002\b*R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0018\u0012\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0017¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatImage;", "", "media", "Lcom/wangzan101/mika/core/cap/wechat/WechatCdnMedia;", "aesKey", "", "midSize", "", "<init>", "(Lcom/wangzan101/mika/core/cap/wechat/WechatCdnMedia;Ljava/lang/String;Ljava/lang/Long;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/wangzan101/mika/core/cap/wechat/WechatCdnMedia;Ljava/lang/String;Ljava/lang/Long;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getMedia", "()Lcom/wangzan101/mika/core/cap/wechat/WechatCdnMedia;", "getAesKey$annotations", "()V", "getAesKey", "()Ljava/lang/String;", "getMidSize$annotations", "getMidSize", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(Lcom/wangzan101/mika/core/cap/wechat/WechatCdnMedia;Ljava/lang/String;Ljava/lang/Long;)Lcom/wangzan101/mika/core/cap/wechat/WechatImage;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class WechatImage {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String aesKey;
    private final WechatCdnMedia media;
    private final Long midSize;

    public WechatImage() {
        this((WechatCdnMedia) null, (String) null, (Long) null, 7, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ WechatImage copy$default(WechatImage wechatImage, WechatCdnMedia wechatCdnMedia, String str, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            wechatCdnMedia = wechatImage.media;
        }
        if ((i & 2) != 0) {
            str = wechatImage.aesKey;
        }
        if ((i & 4) != 0) {
            l = wechatImage.midSize;
        }
        return wechatImage.copy(wechatCdnMedia, str, l);
    }

    @SerialName("aeskey")
    public static /* synthetic */ void getAesKey$annotations() {
    }

    @SerialName("mid_size")
    public static /* synthetic */ void getMidSize$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WechatCdnMedia getMedia() {
        return this.media;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAesKey() {
        return this.aesKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getMidSize() {
        return this.midSize;
    }

    public final WechatImage copy(WechatCdnMedia media, String aesKey, Long midSize) {
        return new WechatImage(media, aesKey, midSize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WechatImage)) {
            return false;
        }
        WechatImage wechatImage = (WechatImage) other;
        return Intrinsics.areEqual(this.media, wechatImage.media) && Intrinsics.areEqual(this.aesKey, wechatImage.aesKey) && Intrinsics.areEqual(this.midSize, wechatImage.midSize);
    }

    public int hashCode() {
        WechatCdnMedia wechatCdnMedia = this.media;
        int iHashCode = (wechatCdnMedia == null ? 0 : wechatCdnMedia.hashCode()) * 31;
        String str = this.aesKey;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.midSize;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        return "WechatImage(media=" + this.media + ", aesKey=" + this.aesKey + ", midSize=" + this.midSize + ")";
    }

    /* JADX INFO: compiled from: WechatImages.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatImage$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/cap/wechat/WechatImage;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<WechatImage> serializer() {
            return WechatImage$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WechatImage(int i, WechatCdnMedia wechatCdnMedia, String str, Long l, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.media = null;
        } else {
            this.media = wechatCdnMedia;
        }
        if ((i & 2) == 0) {
            this.aesKey = null;
        } else {
            this.aesKey = str;
        }
        if ((i & 4) == 0) {
            this.midSize = null;
        } else {
            this.midSize = l;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(WechatImage self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.media != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, WechatCdnMedia$$serializer.INSTANCE, self.media);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.aesKey != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.aesKey);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.midSize == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 2, LongSerializer.INSTANCE, self.midSize);
    }

    public WechatImage(WechatCdnMedia wechatCdnMedia, String str, Long l) {
        this.media = wechatCdnMedia;
        this.aesKey = str;
        this.midSize = l;
    }

    public /* synthetic */ WechatImage(WechatCdnMedia wechatCdnMedia, String str, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : wechatCdnMedia, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : l);
    }

    public final WechatCdnMedia getMedia() {
        return this.media;
    }

    public final String getAesKey() {
        return this.aesKey;
    }

    public final Long getMidSize() {
        return this.midSize;
    }
}
