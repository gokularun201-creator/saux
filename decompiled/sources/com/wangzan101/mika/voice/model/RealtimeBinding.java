package com.wangzan101.mika.voice.model;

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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: VoiceCatalog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\nHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/voice/model/RealtimeBinding;", "", "protocol", "Lcom/wangzan101/mika/voice/model/RealtimeProtocol;", "endpoint", "", "speaker", "<init>", "(Lcom/wangzan101/mika/voice/model/RealtimeProtocol;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/wangzan101/mika/voice/model/RealtimeProtocol;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getProtocol", "()Lcom/wangzan101/mika/voice/model/RealtimeProtocol;", "getEndpoint", "()Ljava/lang/String;", "getSpeaker", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "$serializer", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class RealtimeBinding {
    public static final int $stable = 0;
    private final String endpoint;
    private final RealtimeProtocol protocol;
    private final String speaker;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.voice.model.RealtimeBinding$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RealtimeBinding._childSerializers$_anonymous_();
        }
    }), null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return RealtimeProtocol.INSTANCE.serializer();
    }

    public static /* synthetic */ RealtimeBinding copy$default(RealtimeBinding realtimeBinding, RealtimeProtocol realtimeProtocol, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            realtimeProtocol = realtimeBinding.protocol;
        }
        if ((i & 2) != 0) {
            str = realtimeBinding.endpoint;
        }
        if ((i & 4) != 0) {
            str2 = realtimeBinding.speaker;
        }
        return realtimeBinding.copy(realtimeProtocol, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RealtimeProtocol getProtocol() {
        return this.protocol;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEndpoint() {
        return this.endpoint;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSpeaker() {
        return this.speaker;
    }

    public final RealtimeBinding copy(RealtimeProtocol protocol, String endpoint, String speaker) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(speaker, "speaker");
        return new RealtimeBinding(protocol, endpoint, speaker);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RealtimeBinding)) {
            return false;
        }
        RealtimeBinding realtimeBinding = (RealtimeBinding) other;
        return this.protocol == realtimeBinding.protocol && Intrinsics.areEqual(this.endpoint, realtimeBinding.endpoint) && Intrinsics.areEqual(this.speaker, realtimeBinding.speaker);
    }

    public int hashCode() {
        return (((this.protocol.hashCode() * 31) + this.endpoint.hashCode()) * 31) + this.speaker.hashCode();
    }

    public String toString() {
        return "RealtimeBinding(protocol=" + this.protocol + ", endpoint=" + this.endpoint + ", speaker=" + this.speaker + ")";
    }

    /* JADX INFO: compiled from: VoiceCatalog.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/voice/model/RealtimeBinding$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/voice/model/RealtimeBinding;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<RealtimeBinding> serializer() {
            return RealtimeBinding$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ RealtimeBinding(int i, RealtimeProtocol realtimeProtocol, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, RealtimeBinding$$serializer.INSTANCE.getDescriptor());
        }
        this.protocol = realtimeProtocol;
        if ((i & 2) == 0) {
            this.endpoint = "";
        } else {
            this.endpoint = str;
        }
        if ((i & 4) == 0) {
            this.speaker = "";
        } else {
            this.speaker = str2;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(RealtimeBinding self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeSerializableElement(serialDesc, 0, $childSerializers[0].getValue(), self.protocol);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.endpoint, "")) {
            output.encodeStringElement(serialDesc, 1, self.endpoint);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && Intrinsics.areEqual(self.speaker, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 2, self.speaker);
    }

    public RealtimeBinding(RealtimeProtocol protocol, String endpoint, String speaker) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(speaker, "speaker");
        this.protocol = protocol;
        this.endpoint = endpoint;
        this.speaker = speaker;
    }

    public /* synthetic */ RealtimeBinding(RealtimeProtocol realtimeProtocol, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(realtimeProtocol, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2);
    }

    public final RealtimeProtocol getProtocol() {
        return this.protocol;
    }

    public final String getEndpoint() {
        return this.endpoint;
    }

    public final String getSpeaker() {
        return this.speaker;
    }
}
