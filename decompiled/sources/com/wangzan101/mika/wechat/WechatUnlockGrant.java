package com.wangzan101.mika.wechat;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: WechatStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0083\b\u0018\u0000 $2\u00020\u0001:\u0002#$B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB7\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\nHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J%\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\b\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/wechat/WechatUnlockGrant;", "", "ownerId", "", "botId", "allowed", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getOwnerId", "()Ljava/lang/String;", "getBotId", "getAllowed", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "$serializer", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
final /* data */ class WechatUnlockGrant {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean allowed;
    private final String botId;
    private final String ownerId;

    public WechatUnlockGrant() {
        this((String) null, (String) null, false, 7, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ WechatUnlockGrant copy$default(WechatUnlockGrant wechatUnlockGrant, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wechatUnlockGrant.ownerId;
        }
        if ((i & 2) != 0) {
            str2 = wechatUnlockGrant.botId;
        }
        if ((i & 4) != 0) {
            z = wechatUnlockGrant.allowed;
        }
        return wechatUnlockGrant.copy(str, str2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOwnerId() {
        return this.ownerId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBotId() {
        return this.botId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAllowed() {
        return this.allowed;
    }

    public final WechatUnlockGrant copy(String ownerId, String botId, boolean allowed) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(botId, "botId");
        return new WechatUnlockGrant(ownerId, botId, allowed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WechatUnlockGrant)) {
            return false;
        }
        WechatUnlockGrant wechatUnlockGrant = (WechatUnlockGrant) other;
        return Intrinsics.areEqual(this.ownerId, wechatUnlockGrant.ownerId) && Intrinsics.areEqual(this.botId, wechatUnlockGrant.botId) && this.allowed == wechatUnlockGrant.allowed;
    }

    public int hashCode() {
        return (((this.ownerId.hashCode() * 31) + this.botId.hashCode()) * 31) + Boolean.hashCode(this.allowed);
    }

    public String toString() {
        return "WechatUnlockGrant(ownerId=" + this.ownerId + ", botId=" + this.botId + ", allowed=" + this.allowed + ")";
    }

    /* JADX INFO: compiled from: WechatStore.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/wechat/WechatUnlockGrant$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/wechat/WechatUnlockGrant;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<WechatUnlockGrant> serializer() {
            return WechatUnlockGrant$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WechatUnlockGrant(int i, String str, String str2, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.ownerId = "";
        } else {
            this.ownerId = str;
        }
        if ((i & 2) == 0) {
            this.botId = "";
        } else {
            this.botId = str2;
        }
        if ((i & 4) == 0) {
            this.allowed = false;
        } else {
            this.allowed = z;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(WechatUnlockGrant self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.ownerId, "")) {
            output.encodeStringElement(serialDesc, 0, self.ownerId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.botId, "")) {
            output.encodeStringElement(serialDesc, 1, self.botId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.allowed) {
            output.encodeBooleanElement(serialDesc, 2, self.allowed);
        }
    }

    public WechatUnlockGrant(String ownerId, String botId, boolean z) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(botId, "botId");
        this.ownerId = ownerId;
        this.botId = botId;
        this.allowed = z;
    }

    public /* synthetic */ WechatUnlockGrant(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? false : z);
    }

    public final String getOwnerId() {
        return this.ownerId;
    }

    public final String getBotId() {
        return this.botId;
    }

    public final boolean getAllowed() {
        return this.allowed;
    }
}
