package com.wangzan101.mika.core.learn.memory;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: ProfileStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 02\u00020\u0001:\u0002/0B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bBK\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0019JB\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\rHÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001J%\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0001¢\u0006\u0002\b.R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019¨\u00061"}, d2 = {"Lcom/wangzan101/mika/core/learn/memory/ProfileEntry;", "", "id", "", "text", "atMs", "", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/core/learn/memory/ProfileStatus;", "supersededAtMs", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLcom/wangzan101/mika/core/learn/memory/ProfileStatus;Ljava/lang/Long;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;JLcom/wangzan101/mika/core/learn/memory/ProfileStatus;Ljava/lang/Long;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getText", "getAtMs", "()J", "getStatus", "()Lcom/wangzan101/mika/core/learn/memory/ProfileStatus;", "getSupersededAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;JLcom/wangzan101/mika/core/learn/memory/ProfileStatus;Ljava/lang/Long;)Lcom/wangzan101/mika/core/learn/memory/ProfileEntry;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class ProfileEntry {
    private final long atMs;
    private final String id;
    private final ProfileStatus status;
    private final Long supersededAtMs;
    private final String text;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.learn.memory.ProfileEntry$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ProfileEntry._childSerializers$_anonymous_();
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return ProfileStatus.INSTANCE.serializer();
    }

    public static /* synthetic */ ProfileEntry copy$default(ProfileEntry profileEntry, String str, String str2, long j, ProfileStatus profileStatus, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            str = profileEntry.id;
        }
        if ((i & 2) != 0) {
            str2 = profileEntry.text;
        }
        String str3 = str2;
        if ((i & 4) != 0) {
            j = profileEntry.atMs;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            profileStatus = profileEntry.status;
        }
        ProfileStatus profileStatus2 = profileStatus;
        if ((i & 16) != 0) {
            l = profileEntry.supersededAtMs;
        }
        return profileEntry.copy(str, str3, j2, profileStatus2, l);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getAtMs() {
        return this.atMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ProfileStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getSupersededAtMs() {
        return this.supersededAtMs;
    }

    public final ProfileEntry copy(String id, String text, long atMs, ProfileStatus status, Long supersededAtMs) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(status, "status");
        return new ProfileEntry(id, text, atMs, status, supersededAtMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileEntry)) {
            return false;
        }
        ProfileEntry profileEntry = (ProfileEntry) other;
        return Intrinsics.areEqual(this.id, profileEntry.id) && Intrinsics.areEqual(this.text, profileEntry.text) && this.atMs == profileEntry.atMs && this.status == profileEntry.status && Intrinsics.areEqual(this.supersededAtMs, profileEntry.supersededAtMs);
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.text.hashCode()) * 31) + Long.hashCode(this.atMs)) * 31) + this.status.hashCode()) * 31;
        Long l = this.supersededAtMs;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public String toString() {
        return "ProfileEntry(id=" + this.id + ", text=" + this.text + ", atMs=" + this.atMs + ", status=" + this.status + ", supersededAtMs=" + this.supersededAtMs + ")";
    }

    /* JADX INFO: compiled from: ProfileStore.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/learn/memory/ProfileEntry$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/learn/memory/ProfileEntry;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ProfileEntry> serializer() {
            return ProfileEntry$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ProfileEntry(int i, String str, String str2, long j, ProfileStatus profileStatus, Long l, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, ProfileEntry$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.text = str2;
        this.atMs = j;
        this.status = profileStatus;
        if ((i & 16) == 0) {
            this.supersededAtMs = null;
        } else {
            this.supersededAtMs = l;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(ProfileEntry self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.text);
        output.encodeLongElement(serialDesc, 2, self.atMs);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.status);
        if (!output.shouldEncodeElementDefault(serialDesc, 4) && self.supersededAtMs == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 4, LongSerializer.INSTANCE, self.supersededAtMs);
    }

    public ProfileEntry(String id, String text, long j, ProfileStatus status, Long l) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(status, "status");
        this.id = id;
        this.text = text;
        this.atMs = j;
        this.status = status;
        this.supersededAtMs = l;
    }

    public /* synthetic */ ProfileEntry(String str, String str2, long j, ProfileStatus profileStatus, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, profileStatus, (i & 16) != 0 ? null : l);
    }

    public final long getAtMs() {
        return this.atMs;
    }

    public final String getId() {
        return this.id;
    }

    public final ProfileStatus getStatus() {
        return this.status;
    }

    public final String getText() {
        return this.text;
    }

    public final Long getSupersededAtMs() {
        return this.supersededAtMs;
    }
}
