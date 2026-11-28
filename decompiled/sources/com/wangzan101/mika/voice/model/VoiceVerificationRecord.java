package com.wangzan101.mika.voice.model;

import androidx.core.app.NotificationCompat;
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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002&'B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB9\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001J%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001¢\u0006\u0002\b%R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006("}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceVerificationRecord;", "", "ref", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/voice/model/VoiceVerification;", "scope", "", "<init>", "(Lcom/wangzan101/mika/voice/model/VoiceModelRef;Lcom/wangzan101/mika/voice/model/VoiceVerification;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/wangzan101/mika/voice/model/VoiceModelRef;Lcom/wangzan101/mika/voice/model/VoiceVerification;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRef", "()Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "getStatus", "()Lcom/wangzan101/mika/voice/model/VoiceVerification;", "getScope", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "$serializer", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class VoiceVerificationRecord {
    public static final int $stable = 0;
    private final VoiceModelRef ref;
    private final String scope;
    private final VoiceVerification status;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.voice.model.VoiceVerificationRecord$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VoiceVerificationRecord._childSerializers$_anonymous_();
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return VoiceVerification.INSTANCE.serializer();
    }

    public static /* synthetic */ VoiceVerificationRecord copy$default(VoiceVerificationRecord voiceVerificationRecord, VoiceModelRef voiceModelRef, VoiceVerification voiceVerification, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            voiceModelRef = voiceVerificationRecord.ref;
        }
        if ((i & 2) != 0) {
            voiceVerification = voiceVerificationRecord.status;
        }
        if ((i & 4) != 0) {
            str = voiceVerificationRecord.scope;
        }
        return voiceVerificationRecord.copy(voiceModelRef, voiceVerification, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VoiceModelRef getRef() {
        return this.ref;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VoiceVerification getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    public final VoiceVerificationRecord copy(VoiceModelRef ref, VoiceVerification status, String scope) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return new VoiceVerificationRecord(ref, status, scope);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoiceVerificationRecord)) {
            return false;
        }
        VoiceVerificationRecord voiceVerificationRecord = (VoiceVerificationRecord) other;
        return Intrinsics.areEqual(this.ref, voiceVerificationRecord.ref) && this.status == voiceVerificationRecord.status && Intrinsics.areEqual(this.scope, voiceVerificationRecord.scope);
    }

    public int hashCode() {
        return (((this.ref.hashCode() * 31) + this.status.hashCode()) * 31) + this.scope.hashCode();
    }

    public String toString() {
        return "VoiceVerificationRecord(ref=" + this.ref + ", status=" + this.status + ", scope=" + this.scope + ")";
    }

    /* JADX INFO: compiled from: VoiceCatalog.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceVerificationRecord$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/voice/model/VoiceVerificationRecord;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<VoiceVerificationRecord> serializer() {
            return VoiceVerificationRecord$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ VoiceVerificationRecord(int i, VoiceModelRef voiceModelRef, VoiceVerification voiceVerification, String str, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, VoiceVerificationRecord$$serializer.INSTANCE.getDescriptor());
        }
        this.ref = voiceModelRef;
        this.status = voiceVerification;
        if ((i & 4) == 0) {
            this.scope = "";
        } else {
            this.scope = str;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(VoiceVerificationRecord self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, VoiceModelRef$$serializer.INSTANCE, self.ref);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.status);
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && Intrinsics.areEqual(self.scope, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 2, self.scope);
    }

    public VoiceVerificationRecord(VoiceModelRef ref, VoiceVerification status, String scope) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.ref = ref;
        this.status = status;
        this.scope = scope;
    }

    public final VoiceModelRef getRef() {
        return this.ref;
    }

    public final VoiceVerification getStatus() {
        return this.status;
    }

    public /* synthetic */ VoiceVerificationRecord(VoiceModelRef voiceModelRef, VoiceVerification voiceVerification, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(voiceModelRef, voiceVerification, (i & 4) != 0 ? "" : str);
    }

    public final String getScope() {
        return this.scope;
    }
}
