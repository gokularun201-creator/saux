package com.wangzan101.mika.core.cap.wechat;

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

/* JADX INFO: compiled from: WechatApi.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002%&B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\tHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatReference;", "", "item", "Lcom/wangzan101/mika/core/cap/wechat/WechatQuotedItem;", "serverId", "", "<init>", "(Lcom/wangzan101/mika/core/cap/wechat/WechatQuotedItem;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/wangzan101/mika/core/cap/wechat/WechatQuotedItem;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getItem$annotations", "()V", "getItem", "()Lcom/wangzan101/mika/core/cap/wechat/WechatQuotedItem;", "getServerId$annotations", "getServerId", "()Ljava/lang/String;", "targetId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class WechatReference {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final WechatQuotedItem item;
    private final String serverId;

    /* JADX WARN: Multi-variable type inference failed */
    public WechatReference() {
        this((WechatQuotedItem) null, (String) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ WechatReference copy$default(WechatReference wechatReference, WechatQuotedItem wechatQuotedItem, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            wechatQuotedItem = wechatReference.item;
        }
        if ((i & 2) != 0) {
            str = wechatReference.serverId;
        }
        return wechatReference.copy(wechatQuotedItem, str);
    }

    @SerialName("message_item")
    public static /* synthetic */ void getItem$annotations() {
    }

    @SerialName("svr_id")
    @Serializable(with = FlexibleStringSerializer.class)
    public static /* synthetic */ void getServerId$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WechatQuotedItem getItem() {
        return this.item;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getServerId() {
        return this.serverId;
    }

    public final WechatReference copy(WechatQuotedItem item, String serverId) {
        return new WechatReference(item, serverId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WechatReference)) {
            return false;
        }
        WechatReference wechatReference = (WechatReference) other;
        return Intrinsics.areEqual(this.item, wechatReference.item) && Intrinsics.areEqual(this.serverId, wechatReference.serverId);
    }

    public int hashCode() {
        WechatQuotedItem wechatQuotedItem = this.item;
        int iHashCode = (wechatQuotedItem == null ? 0 : wechatQuotedItem.hashCode()) * 31;
        String str = this.serverId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "WechatReference(item=" + this.item + ", serverId=" + this.serverId + ")";
    }

    /* JADX INFO: compiled from: WechatApi.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatReference$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/cap/wechat/WechatReference;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<WechatReference> serializer() {
            return WechatReference$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WechatReference(int i, WechatQuotedItem wechatQuotedItem, String str, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.item = null;
        } else {
            this.item = wechatQuotedItem;
        }
        if ((i & 2) == 0) {
            this.serverId = null;
        } else {
            this.serverId = str;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(WechatReference self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.item != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, WechatQuotedItem$$serializer.INSTANCE, self.item);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 1) && self.serverId == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 1, FlexibleStringSerializer.INSTANCE, self.serverId);
    }

    public WechatReference(WechatQuotedItem wechatQuotedItem, String str) {
        this.item = wechatQuotedItem;
        this.serverId = str;
    }

    public /* synthetic */ WechatReference(WechatQuotedItem wechatQuotedItem, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : wechatQuotedItem, (i & 2) != 0 ? null : str);
    }

    public final WechatQuotedItem getItem() {
        return this.item;
    }

    public final String getServerId() {
        return this.serverId;
    }

    public final String targetId() {
        String msgId;
        String str = this.serverId;
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        WechatQuotedItem wechatQuotedItem = this.item;
        if (wechatQuotedItem == null || (msgId = wechatQuotedItem.getMsgId()) == null || StringsKt.isBlank(msgId)) {
            return null;
        }
        return msgId;
    }
}
