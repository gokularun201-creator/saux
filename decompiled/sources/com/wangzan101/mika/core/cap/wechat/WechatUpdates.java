package com.wangzan101.mika.core.cap.wechat;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: WechatApi.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002+,B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bBG\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u000fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J9\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001J%\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0001¢\u0006\u0002\b*R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0013¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatUpdates;", "", "ret", "", "errmsg", "", "msgs", "", "Lcom/wangzan101/mika/core/cap/wechat/WechatMessage;", "cursor", "<init>", "(ILjava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRet", "()I", "getErrmsg", "()Ljava/lang/String;", "getMsgs", "()Ljava/util/List;", "getCursor$annotations", "()V", "getCursor", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class WechatUpdates {
    private final String cursor;
    private final String errmsg;
    private final List<WechatMessage> msgs;
    private final int ret;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.cap.wechat.WechatUpdates$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WechatUpdates._childSerializers$_anonymous_();
        }
    }), null};

    public WechatUpdates() {
        this(0, (String) null, (List) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(WechatMessage$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WechatUpdates copy$default(WechatUpdates wechatUpdates, int i, String str, List list, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = wechatUpdates.ret;
        }
        if ((i2 & 2) != 0) {
            str = wechatUpdates.errmsg;
        }
        if ((i2 & 4) != 0) {
            list = wechatUpdates.msgs;
        }
        if ((i2 & 8) != 0) {
            str2 = wechatUpdates.cursor;
        }
        return wechatUpdates.copy(i, str, list, str2);
    }

    @SerialName("get_updates_buf")
    public static /* synthetic */ void getCursor$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRet() {
        return this.ret;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getErrmsg() {
        return this.errmsg;
    }

    public final List<WechatMessage> component3() {
        return this.msgs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCursor() {
        return this.cursor;
    }

    public final WechatUpdates copy(int ret, String errmsg, List<WechatMessage> msgs, String cursor) {
        Intrinsics.checkNotNullParameter(msgs, "msgs");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        return new WechatUpdates(ret, errmsg, msgs, cursor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WechatUpdates)) {
            return false;
        }
        WechatUpdates wechatUpdates = (WechatUpdates) other;
        return this.ret == wechatUpdates.ret && Intrinsics.areEqual(this.errmsg, wechatUpdates.errmsg) && Intrinsics.areEqual(this.msgs, wechatUpdates.msgs) && Intrinsics.areEqual(this.cursor, wechatUpdates.cursor);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.ret) * 31;
        String str = this.errmsg;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.msgs.hashCode()) * 31) + this.cursor.hashCode();
    }

    public String toString() {
        return "WechatUpdates(ret=" + this.ret + ", errmsg=" + this.errmsg + ", msgs=" + this.msgs + ", cursor=" + this.cursor + ")";
    }

    /* JADX INFO: compiled from: WechatApi.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatUpdates$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/cap/wechat/WechatUpdates;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<WechatUpdates> serializer() {
            return WechatUpdates$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WechatUpdates(int i, int i2, String str, List list, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        this.ret = (i & 1) == 0 ? 0 : i2;
        if ((i & 2) == 0) {
            this.errmsg = null;
        } else {
            this.errmsg = str;
        }
        if ((i & 4) == 0) {
            this.msgs = CollectionsKt.emptyList();
        } else {
            this.msgs = list;
        }
        if ((i & 8) == 0) {
            this.cursor = "";
        } else {
            this.cursor = str2;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(WechatUpdates self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.ret != 0) {
            output.encodeIntElement(serialDesc, 0, self.ret);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.errmsg != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.errmsg);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.msgs, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.msgs);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && Intrinsics.areEqual(self.cursor, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 3, self.cursor);
    }

    public WechatUpdates(int i, String str, List<WechatMessage> msgs, String cursor) {
        Intrinsics.checkNotNullParameter(msgs, "msgs");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        this.ret = i;
        this.errmsg = str;
        this.msgs = msgs;
        this.cursor = cursor;
    }

    public final int getRet() {
        return this.ret;
    }

    public final String getErrmsg() {
        return this.errmsg;
    }

    public /* synthetic */ WechatUpdates(int i, String str, List list, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? CollectionsKt.emptyList() : list, (i2 & 8) != 0 ? "" : str2);
    }

    public final List<WechatMessage> getMsgs() {
        return this.msgs;
    }

    public final String getCursor() {
        return this.cursor;
    }
}
