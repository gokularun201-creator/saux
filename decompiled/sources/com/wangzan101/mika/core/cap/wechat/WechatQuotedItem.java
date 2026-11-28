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

/* JADX INFO: compiled from: WechatApi.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tB7\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0016¨\u0006*"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatQuotedItem;", "", "type", "", "imageItem", "Lcom/wangzan101/mika/core/cap/wechat/WechatImage;", "msgId", "", "<init>", "(ILcom/wangzan101/mika/core/cap/wechat/WechatImage;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILcom/wangzan101/mika/core/cap/wechat/WechatImage;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType", "()I", "getImageItem$annotations", "()V", "getImageItem", "()Lcom/wangzan101/mika/core/cap/wechat/WechatImage;", "getMsgId$annotations", "getMsgId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class WechatQuotedItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final WechatImage imageItem;
    private final String msgId;
    private final int type;

    public WechatQuotedItem() {
        this(0, (WechatImage) null, (String) null, 7, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ WechatQuotedItem copy$default(WechatQuotedItem wechatQuotedItem, int i, WechatImage wechatImage, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = wechatQuotedItem.type;
        }
        if ((i2 & 2) != 0) {
            wechatImage = wechatQuotedItem.imageItem;
        }
        if ((i2 & 4) != 0) {
            str = wechatQuotedItem.msgId;
        }
        return wechatQuotedItem.copy(i, wechatImage, str);
    }

    @SerialName("image_item")
    public static /* synthetic */ void getImageItem$annotations() {
    }

    @SerialName("msg_id")
    @Serializable(with = FlexibleStringSerializer.class)
    public static /* synthetic */ void getMsgId$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WechatImage getImageItem() {
        return this.imageItem;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMsgId() {
        return this.msgId;
    }

    public final WechatQuotedItem copy(int type, WechatImage imageItem, String msgId) {
        return new WechatQuotedItem(type, imageItem, msgId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WechatQuotedItem)) {
            return false;
        }
        WechatQuotedItem wechatQuotedItem = (WechatQuotedItem) other;
        return this.type == wechatQuotedItem.type && Intrinsics.areEqual(this.imageItem, wechatQuotedItem.imageItem) && Intrinsics.areEqual(this.msgId, wechatQuotedItem.msgId);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.type) * 31;
        WechatImage wechatImage = this.imageItem;
        int iHashCode2 = (iHashCode + (wechatImage == null ? 0 : wechatImage.hashCode())) * 31;
        String str = this.msgId;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "WechatQuotedItem(type=" + this.type + ", imageItem=" + this.imageItem + ", msgId=" + this.msgId + ")";
    }

    /* JADX INFO: compiled from: WechatApi.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatQuotedItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/cap/wechat/WechatQuotedItem;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<WechatQuotedItem> serializer() {
            return WechatQuotedItem$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WechatQuotedItem(int i, int i2, WechatImage wechatImage, String str, SerializationConstructorMarker serializationConstructorMarker) {
        this.type = (i & 1) == 0 ? 0 : i2;
        if ((i & 2) == 0) {
            this.imageItem = null;
        } else {
            this.imageItem = wechatImage;
        }
        if ((i & 4) == 0) {
            this.msgId = null;
        } else {
            this.msgId = str;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(WechatQuotedItem self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.type != 0) {
            output.encodeIntElement(serialDesc, 0, self.type);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.imageItem != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, WechatImage$$serializer.INSTANCE, self.imageItem);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.msgId == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 2, FlexibleStringSerializer.INSTANCE, self.msgId);
    }

    public WechatQuotedItem(int i, WechatImage wechatImage, String str) {
        this.type = i;
        this.imageItem = wechatImage;
        this.msgId = str;
    }

    public /* synthetic */ WechatQuotedItem(int i, WechatImage wechatImage, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : wechatImage, (i2 & 4) != 0 ? null : str);
    }

    public final int getType() {
        return this.type;
    }

    public final WechatImage getImageItem() {
        return this.imageItem;
    }

    public final String getMsgId() {
        return this.msgId;
    }
}
