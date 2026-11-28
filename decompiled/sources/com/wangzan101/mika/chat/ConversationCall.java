package com.wangzan101.mika.chat;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: ConversationCall.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000201B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bBI\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003JD\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\rHÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001J%\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0001¢\u0006\u0002\b/R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0016¨\u00062"}, d2 = {"Lcom/wangzan101/mika/chat/ConversationCall;", "", "id", "", "startMs", "", "endMs", "endReason", "spoke", "", "<init>", "(Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;JLjava/lang/Long;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getStartMs", "()J", "getEndMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getEndReason", "getSpoke", "()Z", "durationMs", "getDurationMs", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;Z)Lcom/wangzan101/mika/chat/ConversationCall;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "Companion", "$serializer", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class ConversationCall {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String END_HANGUP = "hangup";
    public static final String END_IDLE = "idle";
    private final Long endMs;
    private final String endReason;
    private final String id;
    private final boolean spoke;
    private final long startMs;

    public static /* synthetic */ ConversationCall copy$default(ConversationCall conversationCall, String str, long j, Long l, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = conversationCall.id;
        }
        if ((i & 2) != 0) {
            j = conversationCall.startMs;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            l = conversationCall.endMs;
        }
        Long l2 = l;
        if ((i & 8) != 0) {
            str2 = conversationCall.endReason;
        }
        String str3 = str2;
        if ((i & 16) != 0) {
            z = conversationCall.spoke;
        }
        return conversationCall.copy(str, j2, l2, str3, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getStartMs() {
        return this.startMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getEndMs() {
        return this.endMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEndReason() {
        return this.endReason;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getSpoke() {
        return this.spoke;
    }

    public final ConversationCall copy(String id, long startMs, Long endMs, String endReason, boolean spoke) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new ConversationCall(id, startMs, endMs, endReason, spoke);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationCall)) {
            return false;
        }
        ConversationCall conversationCall = (ConversationCall) other;
        return Intrinsics.areEqual(this.id, conversationCall.id) && this.startMs == conversationCall.startMs && Intrinsics.areEqual(this.endMs, conversationCall.endMs) && Intrinsics.areEqual(this.endReason, conversationCall.endReason) && this.spoke == conversationCall.spoke;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + Long.hashCode(this.startMs)) * 31;
        Long l = this.endMs;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.endReason;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.spoke);
    }

    public String toString() {
        return "ConversationCall(id=" + this.id + ", startMs=" + this.startMs + ", endMs=" + this.endMs + ", endReason=" + this.endReason + ", spoke=" + this.spoke + ")";
    }

    public /* synthetic */ ConversationCall(int i, String str, long j, Long l, String str2, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, ConversationCall$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.startMs = j;
        if ((i & 4) == 0) {
            this.endMs = null;
        } else {
            this.endMs = l;
        }
        if ((i & 8) == 0) {
            this.endReason = null;
        } else {
            this.endReason = str2;
        }
        if ((i & 16) == 0) {
            this.spoke = false;
        } else {
            this.spoke = z;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(ConversationCall self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeLongElement(serialDesc, 1, self.startMs);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.endMs != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, LongSerializer.INSTANCE, self.endMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.endReason != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.endReason);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.spoke) {
            output.encodeBooleanElement(serialDesc, 4, self.spoke);
        }
    }

    public ConversationCall(String id, long j, Long l, String str, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.startMs = j;
        this.endMs = l;
        this.endReason = str;
        this.spoke = z;
    }

    public /* synthetic */ ConversationCall(String str, long j, Long l, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? false : z);
    }

    public final String getId() {
        return this.id;
    }

    public final long getStartMs() {
        return this.startMs;
    }

    public final Long getEndMs() {
        return this.endMs;
    }

    public final String getEndReason() {
        return this.endReason;
    }

    public final boolean getSpoke() {
        return this.spoke;
    }

    public final Long getDurationMs() {
        Long l = this.endMs;
        if (l != null) {
            return Long.valueOf(RangesKt.coerceAtLeast(l.longValue() - this.startMs, 0L));
        }
        return null;
    }

    /* JADX INFO: compiled from: ConversationCall.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/chat/ConversationCall$Companion;", "", "<init>", "()V", "END_HANGUP", "", "END_IDLE", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/chat/ConversationCall;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ConversationCall> serializer() {
            return ConversationCall$$serializer.INSTANCE;
        }
    }
}
