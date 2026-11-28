package com.wangzan101.mika.wechat;

import com.wangzan101.mika.core.run.ChannelPeer;
import com.wangzan101.mika.core.run.ChannelPeer$$serializer;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: WechatStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 22\u00020\u0001:\u000212BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fBU\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001bJN\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u000eHÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001J%\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0001¢\u0006\u0002\b0R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001b¨\u00063"}, d2 = {"Lcom/wangzan101/mika/wechat/PendingWechatMessage;", "", "messageId", "", "peer", "Lcom/wangzan101/mika/core/run/ChannelPeer;", "text", "replyToAskId", "imageFailure", "", "requireMatchingAsk", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/run/ChannelPeer;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/wangzan101/mika/core/run/ChannelPeer;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getMessageId", "()Ljava/lang/String;", "getPeer", "()Lcom/wangzan101/mika/core/run/ChannelPeer;", "getText", "getReplyToAskId", "getImageFailure", "()Z", "getRequireMatchingAsk", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Lcom/wangzan101/mika/core/run/ChannelPeer;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;)Lcom/wangzan101/mika/wechat/PendingWechatMessage;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "$serializer", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class PendingWechatMessage {
    private final boolean imageFailure;
    private final String messageId;
    private final ChannelPeer peer;
    private final String replyToAskId;
    private final Boolean requireMatchingAsk;
    private final String text;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ PendingWechatMessage copy$default(PendingWechatMessage pendingWechatMessage, String str, ChannelPeer channelPeer, String str2, String str3, boolean z, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pendingWechatMessage.messageId;
        }
        if ((i & 2) != 0) {
            channelPeer = pendingWechatMessage.peer;
        }
        ChannelPeer channelPeer2 = channelPeer;
        if ((i & 4) != 0) {
            str2 = pendingWechatMessage.text;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            str3 = pendingWechatMessage.replyToAskId;
        }
        String str5 = str3;
        if ((i & 16) != 0) {
            z = pendingWechatMessage.imageFailure;
        }
        boolean z2 = z;
        if ((i & 32) != 0) {
            bool = pendingWechatMessage.requireMatchingAsk;
        }
        return pendingWechatMessage.copy(str, channelPeer2, str4, str5, z2, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessageId() {
        return this.messageId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ChannelPeer getPeer() {
        return this.peer;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReplyToAskId() {
        return this.replyToAskId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getImageFailure() {
        return this.imageFailure;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getRequireMatchingAsk() {
        return this.requireMatchingAsk;
    }

    public final PendingWechatMessage copy(String messageId, ChannelPeer peer, String text, String replyToAskId, boolean imageFailure, Boolean requireMatchingAsk) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(peer, "peer");
        Intrinsics.checkNotNullParameter(text, "text");
        return new PendingWechatMessage(messageId, peer, text, replyToAskId, imageFailure, requireMatchingAsk);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingWechatMessage)) {
            return false;
        }
        PendingWechatMessage pendingWechatMessage = (PendingWechatMessage) other;
        return Intrinsics.areEqual(this.messageId, pendingWechatMessage.messageId) && Intrinsics.areEqual(this.peer, pendingWechatMessage.peer) && Intrinsics.areEqual(this.text, pendingWechatMessage.text) && Intrinsics.areEqual(this.replyToAskId, pendingWechatMessage.replyToAskId) && this.imageFailure == pendingWechatMessage.imageFailure && Intrinsics.areEqual(this.requireMatchingAsk, pendingWechatMessage.requireMatchingAsk);
    }

    public int hashCode() {
        int iHashCode = ((((this.messageId.hashCode() * 31) + this.peer.hashCode()) * 31) + this.text.hashCode()) * 31;
        String str = this.replyToAskId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.imageFailure)) * 31;
        Boolean bool = this.requireMatchingAsk;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "PendingWechatMessage(messageId=" + this.messageId + ", peer=" + this.peer + ", text=" + this.text + ", replyToAskId=" + this.replyToAskId + ", imageFailure=" + this.imageFailure + ", requireMatchingAsk=" + this.requireMatchingAsk + ")";
    }

    /* JADX INFO: compiled from: WechatStore.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/wechat/PendingWechatMessage$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/wechat/PendingWechatMessage;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PendingWechatMessage> serializer() {
            return PendingWechatMessage$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PendingWechatMessage(int i, String str, ChannelPeer channelPeer, String str2, String str3, boolean z, Boolean bool, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, PendingWechatMessage$$serializer.INSTANCE.getDescriptor());
        }
        this.messageId = str;
        this.peer = channelPeer;
        this.text = str2;
        if ((i & 8) == 0) {
            this.replyToAskId = null;
        } else {
            this.replyToAskId = str3;
        }
        if ((i & 16) == 0) {
            this.imageFailure = false;
        } else {
            this.imageFailure = z;
        }
        if ((i & 32) == 0) {
            this.requireMatchingAsk = null;
        } else {
            this.requireMatchingAsk = bool;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(PendingWechatMessage self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.messageId);
        output.encodeSerializableElement(serialDesc, 1, ChannelPeer$$serializer.INSTANCE, self.peer);
        output.encodeStringElement(serialDesc, 2, self.text);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.replyToAskId != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.replyToAskId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.imageFailure) {
            output.encodeBooleanElement(serialDesc, 4, self.imageFailure);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 5) && self.requireMatchingAsk == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 5, BooleanSerializer.INSTANCE, self.requireMatchingAsk);
    }

    public PendingWechatMessage(String messageId, ChannelPeer peer, String text, String str, boolean z, Boolean bool) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(peer, "peer");
        Intrinsics.checkNotNullParameter(text, "text");
        this.messageId = messageId;
        this.peer = peer;
        this.text = text;
        this.replyToAskId = str;
        this.imageFailure = z;
        this.requireMatchingAsk = bool;
    }

    public /* synthetic */ PendingWechatMessage(String str, ChannelPeer channelPeer, String str2, String str3, boolean z, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, channelPeer, str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : bool);
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final ChannelPeer getPeer() {
        return this.peer;
    }

    public final String getText() {
        return this.text;
    }

    public final String getReplyToAskId() {
        return this.replyToAskId;
    }

    public final boolean getImageFailure() {
        return this.imageFailure;
    }

    public final Boolean getRequireMatchingAsk() {
        return this.requireMatchingAsk;
    }
}
