package com.wangzan101.mika.core.cap.mcp;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: McpPreset.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 22\u00020\u0001:\u000212BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rB]\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\f\u0010\u0012J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003JQ\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u000fHÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001J%\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0001¢\u0006\u0002\b0R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014¨\u00063"}, d2 = {"Lcom/wangzan101/mika/core/cap/mcp/McpPresetField;", "", "id", "", "label", "Lcom/wangzan101/mika/core/cap/mcp/McpCopy;", "secret", "", "required", "help", "target", "name", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/cap/mcp/McpCopy;ZZLcom/wangzan101/mika/core/cap/mcp/McpCopy;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/wangzan101/mika/core/cap/mcp/McpCopy;ZZLcom/wangzan101/mika/core/cap/mcp/McpCopy;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getLabel", "()Lcom/wangzan101/mika/core/cap/mcp/McpCopy;", "getSecret", "()Z", "getRequired", "getHelp", "getTarget", "getName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class McpPresetField {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final McpCopy help;
    private final String id;
    private final McpCopy label;
    private final String name;
    private final boolean required;
    private final boolean secret;
    private final String target;

    public static /* synthetic */ McpPresetField copy$default(McpPresetField mcpPresetField, String str, McpCopy mcpCopy, boolean z, boolean z2, McpCopy mcpCopy2, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mcpPresetField.id;
        }
        if ((i & 2) != 0) {
            mcpCopy = mcpPresetField.label;
        }
        McpCopy mcpCopy3 = mcpCopy;
        if ((i & 4) != 0) {
            z = mcpPresetField.secret;
        }
        boolean z3 = z;
        if ((i & 8) != 0) {
            z2 = mcpPresetField.required;
        }
        boolean z4 = z2;
        if ((i & 16) != 0) {
            mcpCopy2 = mcpPresetField.help;
        }
        McpCopy mcpCopy4 = mcpCopy2;
        if ((i & 32) != 0) {
            str2 = mcpPresetField.target;
        }
        String str4 = str2;
        if ((i & 64) != 0) {
            str3 = mcpPresetField.name;
        }
        return mcpPresetField.copy(str, mcpCopy3, z3, z4, mcpCopy4, str4, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final McpCopy getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSecret() {
        return this.secret;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getRequired() {
        return this.required;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final McpCopy getHelp() {
        return this.help;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTarget() {
        return this.target;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final McpPresetField copy(String id, McpCopy label, boolean secret, boolean required, McpCopy help, String target, String name) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(name, "name");
        return new McpPresetField(id, label, secret, required, help, target, name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof McpPresetField)) {
            return false;
        }
        McpPresetField mcpPresetField = (McpPresetField) other;
        return Intrinsics.areEqual(this.id, mcpPresetField.id) && Intrinsics.areEqual(this.label, mcpPresetField.label) && this.secret == mcpPresetField.secret && this.required == mcpPresetField.required && Intrinsics.areEqual(this.help, mcpPresetField.help) && Intrinsics.areEqual(this.target, mcpPresetField.target) && Intrinsics.areEqual(this.name, mcpPresetField.name);
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.label.hashCode()) * 31) + Boolean.hashCode(this.secret)) * 31) + Boolean.hashCode(this.required)) * 31;
        McpCopy mcpCopy = this.help;
        return ((((iHashCode + (mcpCopy == null ? 0 : mcpCopy.hashCode())) * 31) + this.target.hashCode()) * 31) + this.name.hashCode();
    }

    public String toString() {
        return "McpPresetField(id=" + this.id + ", label=" + this.label + ", secret=" + this.secret + ", required=" + this.required + ", help=" + this.help + ", target=" + this.target + ", name=" + this.name + ")";
    }

    /* JADX INFO: compiled from: McpPreset.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/cap/mcp/McpPresetField$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/cap/mcp/McpPresetField;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<McpPresetField> serializer() {
            return McpPresetField$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ McpPresetField(int i, String str, McpCopy mcpCopy, boolean z, boolean z2, McpCopy mcpCopy2, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if (47 != (i & 47)) {
            PluginExceptionsKt.throwMissingFieldException(i, 47, McpPresetField$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.label = mcpCopy;
        this.secret = z;
        this.required = z2;
        if ((i & 16) == 0) {
            this.help = null;
        } else {
            this.help = mcpCopy2;
        }
        this.target = str2;
        if ((i & 64) == 0) {
            this.name = "";
        } else {
            this.name = str3;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(McpPresetField self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeSerializableElement(serialDesc, 1, McpCopySerializer.INSTANCE, self.label);
        output.encodeBooleanElement(serialDesc, 2, self.secret);
        output.encodeBooleanElement(serialDesc, 3, self.required);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.help != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, McpCopySerializer.INSTANCE, self.help);
        }
        output.encodeStringElement(serialDesc, 5, self.target);
        if (!output.shouldEncodeElementDefault(serialDesc, 6) && Intrinsics.areEqual(self.name, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 6, self.name);
    }

    public McpPresetField(String id, McpCopy label, boolean z, boolean z2, McpCopy mcpCopy, String target, String name) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = id;
        this.label = label;
        this.secret = z;
        this.required = z2;
        this.help = mcpCopy;
        this.target = target;
        this.name = name;
    }

    public final String getId() {
        return this.id;
    }

    public final McpCopy getLabel() {
        return this.label;
    }

    public final boolean getSecret() {
        return this.secret;
    }

    public final boolean getRequired() {
        return this.required;
    }

    public final McpCopy getHelp() {
        return this.help;
    }

    public final String getTarget() {
        return this.target;
    }

    public /* synthetic */ McpPresetField(String str, McpCopy mcpCopy, boolean z, boolean z2, McpCopy mcpCopy2, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, mcpCopy, z, z2, (i & 16) != 0 ? null : mcpCopy2, str2, (i & 64) != 0 ? "" : str3);
    }

    public final String getName() {
        return this.name;
    }
}
