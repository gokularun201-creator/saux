package com.wangzan101.mika.calls.instructions;

import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: CallInstructionStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000201B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fBU\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001aJL\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u000eHÖ\u0001J%\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0001¢\u0006\u0002\b/R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001a¨\u00062"}, d2 = {"Lcom/wangzan101/mika/calls/instructions/CallInstruction;", "", "id", "", TerminalActivity.EXTRA_TITLE, "situation", "response", PocketGuardManager.ENABLED, "", "expiresAtMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getTitle", "getSituation", "getResponse", "getEnabled", "()Z", "getExpiresAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;)Lcom/wangzan101/mika/calls/instructions/CallInstruction;", "equals", "other", "hashCode", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "$serializer", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class CallInstruction {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean enabled;
    private final Long expiresAtMs;
    private final String id;
    private final String response;
    private final String situation;
    private final String title;

    public static /* synthetic */ CallInstruction copy$default(CallInstruction callInstruction, String str, String str2, String str3, String str4, boolean z, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            str = callInstruction.id;
        }
        if ((i & 2) != 0) {
            str2 = callInstruction.title;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = callInstruction.situation;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = callInstruction.response;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            z = callInstruction.enabled;
        }
        boolean z2 = z;
        if ((i & 32) != 0) {
            l = callInstruction.expiresAtMs;
        }
        return callInstruction.copy(str, str5, str6, str7, z2, l);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSituation() {
        return this.situation;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getExpiresAtMs() {
        return this.expiresAtMs;
    }

    public final CallInstruction copy(String id, String title, String situation, String response, boolean enabled, Long expiresAtMs) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(situation, "situation");
        Intrinsics.checkNotNullParameter(response, "response");
        return new CallInstruction(id, title, situation, response, enabled, expiresAtMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallInstruction)) {
            return false;
        }
        CallInstruction callInstruction = (CallInstruction) other;
        return Intrinsics.areEqual(this.id, callInstruction.id) && Intrinsics.areEqual(this.title, callInstruction.title) && Intrinsics.areEqual(this.situation, callInstruction.situation) && Intrinsics.areEqual(this.response, callInstruction.response) && this.enabled == callInstruction.enabled && Intrinsics.areEqual(this.expiresAtMs, callInstruction.expiresAtMs);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.situation.hashCode()) * 31) + this.response.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31;
        Long l = this.expiresAtMs;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    /* JADX INFO: compiled from: CallInstructionStore.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/calls/instructions/CallInstruction$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/calls/instructions/CallInstruction;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<CallInstruction> serializer() {
            return CallInstruction$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ CallInstruction(int i, String str, String str2, String str3, String str4, boolean z, Long l, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, CallInstruction$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.title = str2;
        this.situation = str3;
        this.response = str4;
        if ((i & 16) == 0) {
            this.enabled = true;
        } else {
            this.enabled = z;
        }
        if ((i & 32) == 0) {
            this.expiresAtMs = null;
        } else {
            this.expiresAtMs = l;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(CallInstruction self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.title);
        output.encodeStringElement(serialDesc, 2, self.situation);
        output.encodeStringElement(serialDesc, 3, self.response);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !self.enabled) {
            output.encodeBooleanElement(serialDesc, 4, self.enabled);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 5) && self.expiresAtMs == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 5, LongSerializer.INSTANCE, self.expiresAtMs);
    }

    public CallInstruction(String id, String title, String situation, String response, boolean z, Long l) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(situation, "situation");
        Intrinsics.checkNotNullParameter(response, "response");
        this.id = id;
        this.title = title;
        this.situation = situation;
        this.response = response;
        this.enabled = z;
        this.expiresAtMs = l;
    }

    public /* synthetic */ CallInstruction(String str, String str2, String str3, String str4, boolean z, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i & 16) != 0 ? true : z, (i & 32) != 0 ? null : l);
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSituation() {
        return this.situation;
    }

    public final String getResponse() {
        return this.response;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final Long getExpiresAtMs() {
        return this.expiresAtMs;
    }

    public String toString() {
        return "CallInstruction(id=" + this.id + ", enabled=" + this.enabled + ")";
    }
}
