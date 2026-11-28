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
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 52\u00020\u0001:\u000245BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rBK\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003JC\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\t\u0010+\u001a\u00020\u000bHÖ\u0001J%\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00002\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0001¢\u0006\u0002\b3R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u001aR\u001e\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u001dR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001f\u0010 ¨\u00066"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatItem;", "", "type", "", "textItem", "Lcom/wangzan101/mika/core/cap/wechat/WechatText;", "imageItem", "Lcom/wangzan101/mika/core/cap/wechat/WechatImage;", "reference", "Lcom/wangzan101/mika/core/cap/wechat/WechatReference;", "msgId", "", "<init>", "(ILcom/wangzan101/mika/core/cap/wechat/WechatText;Lcom/wangzan101/mika/core/cap/wechat/WechatImage;Lcom/wangzan101/mika/core/cap/wechat/WechatReference;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILcom/wangzan101/mika/core/cap/wechat/WechatText;Lcom/wangzan101/mika/core/cap/wechat/WechatImage;Lcom/wangzan101/mika/core/cap/wechat/WechatReference;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType", "()I", "getTextItem$annotations", "()V", "getTextItem", "()Lcom/wangzan101/mika/core/cap/wechat/WechatText;", "getImageItem$annotations", "getImageItem", "()Lcom/wangzan101/mika/core/cap/wechat/WechatImage;", "getReference$annotations", "getReference", "()Lcom/wangzan101/mika/core/cap/wechat/WechatReference;", "getMsgId$annotations", "getMsgId", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class WechatItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final WechatImage imageItem;
    private final String msgId;
    private final WechatReference reference;
    private final WechatText textItem;
    private final int type;

    public WechatItem() {
        this(0, (WechatText) null, (WechatImage) null, (WechatReference) null, (String) null, 31, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ WechatItem copy$default(WechatItem wechatItem, int i, WechatText wechatText, WechatImage wechatImage, WechatReference wechatReference, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = wechatItem.type;
        }
        if ((i2 & 2) != 0) {
            wechatText = wechatItem.textItem;
        }
        WechatText wechatText2 = wechatText;
        if ((i2 & 4) != 0) {
            wechatImage = wechatItem.imageItem;
        }
        WechatImage wechatImage2 = wechatImage;
        if ((i2 & 8) != 0) {
            wechatReference = wechatItem.reference;
        }
        WechatReference wechatReference2 = wechatReference;
        if ((i2 & 16) != 0) {
            str = wechatItem.msgId;
        }
        return wechatItem.copy(i, wechatText2, wechatImage2, wechatReference2, str);
    }

    @SerialName("image_item")
    public static /* synthetic */ void getImageItem$annotations() {
    }

    @SerialName("msg_id")
    @Serializable(with = FlexibleStringSerializer.class)
    public static /* synthetic */ void getMsgId$annotations() {
    }

    @SerialName("ref_msg")
    public static /* synthetic */ void getReference$annotations() {
    }

    @SerialName("text_item")
    public static /* synthetic */ void getTextItem$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WechatText getTextItem() {
        return this.textItem;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final WechatImage getImageItem() {
        return this.imageItem;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final WechatReference getReference() {
        return this.reference;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMsgId() {
        return this.msgId;
    }

    public final WechatItem copy(int type, WechatText textItem, WechatImage imageItem, WechatReference reference, String msgId) {
        return new WechatItem(type, textItem, imageItem, reference, msgId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WechatItem)) {
            return false;
        }
        WechatItem wechatItem = (WechatItem) other;
        return this.type == wechatItem.type && Intrinsics.areEqual(this.textItem, wechatItem.textItem) && Intrinsics.areEqual(this.imageItem, wechatItem.imageItem) && Intrinsics.areEqual(this.reference, wechatItem.reference) && Intrinsics.areEqual(this.msgId, wechatItem.msgId);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.type) * 31;
        WechatText wechatText = this.textItem;
        int iHashCode2 = (iHashCode + (wechatText == null ? 0 : wechatText.hashCode())) * 31;
        WechatImage wechatImage = this.imageItem;
        int iHashCode3 = (iHashCode2 + (wechatImage == null ? 0 : wechatImage.hashCode())) * 31;
        WechatReference wechatReference = this.reference;
        int iHashCode4 = (iHashCode3 + (wechatReference == null ? 0 : wechatReference.hashCode())) * 31;
        String str = this.msgId;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "WechatItem(type=" + this.type + ", textItem=" + this.textItem + ", imageItem=" + this.imageItem + ", reference=" + this.reference + ", msgId=" + this.msgId + ")";
    }

    /* JADX INFO: compiled from: WechatApi.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/cap/wechat/WechatItem;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<WechatItem> serializer() {
            return WechatItem$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WechatItem(int i, int i2, WechatText wechatText, WechatImage wechatImage, WechatReference wechatReference, String str, SerializationConstructorMarker serializationConstructorMarker) {
        this.type = (i & 1) == 0 ? 0 : i2;
        if ((i & 2) == 0) {
            this.textItem = null;
        } else {
            this.textItem = wechatText;
        }
        if ((i & 4) == 0) {
            this.imageItem = null;
        } else {
            this.imageItem = wechatImage;
        }
        if ((i & 8) == 0) {
            this.reference = null;
        } else {
            this.reference = wechatReference;
        }
        if ((i & 16) == 0) {
            this.msgId = null;
        } else {
            this.msgId = str;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(WechatItem self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.type != 0) {
            output.encodeIntElement(serialDesc, 0, self.type);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.textItem != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, WechatText$$serializer.INSTANCE, self.textItem);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.imageItem != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, WechatImage$$serializer.INSTANCE, self.imageItem);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.reference != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, WechatReference$$serializer.INSTANCE, self.reference);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 4) && self.msgId == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 4, FlexibleStringSerializer.INSTANCE, self.msgId);
    }

    public WechatItem(int i, WechatText wechatText, WechatImage wechatImage, WechatReference wechatReference, String str) {
        this.type = i;
        this.textItem = wechatText;
        this.imageItem = wechatImage;
        this.reference = wechatReference;
        this.msgId = str;
    }

    public /* synthetic */ WechatItem(int i, WechatText wechatText, WechatImage wechatImage, WechatReference wechatReference, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : wechatText, (i2 & 4) != 0 ? null : wechatImage, (i2 & 8) != 0 ? null : wechatReference, (i2 & 16) == 0 ? str : null);
    }

    public final int getType() {
        return this.type;
    }

    public final WechatText getTextItem() {
        return this.textItem;
    }

    public final WechatImage getImageItem() {
        return this.imageItem;
    }

    public final WechatReference getReference() {
        return this.reference;
    }

    public final String getMsgId() {
        return this.msgId;
    }
}
