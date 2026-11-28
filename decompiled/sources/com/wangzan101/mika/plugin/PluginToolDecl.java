package com.wangzan101.mika.plugin;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;

/* JADX INFO: compiled from: PluginManifest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u00029:Bk\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010Bu\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000f\u0010\u0014J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u0010*\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jr\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020\u000b2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0007HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001J%\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u00002\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H\u0001¢\u0006\u0002\b8R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u0006;"}, d2 = {"Lcom/wangzan101/mika/plugin/PluginToolDecl;", "", "name", "", "description", "script", "timeoutSec", "", "risk", "annotations", "", "", "maxCostUnits", "inputSchema", "Lkotlinx/serialization/json/JsonObject;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/Map;Ljava/lang/Integer;Lkotlinx/serialization/json/JsonObject;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/Map;Ljava/lang/Integer;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getName", "()Ljava/lang/String;", "getDescription", "getScript", "getTimeoutSec", "()I", "getRisk", "getAnnotations", "()Ljava/util/Map;", "getMaxCostUnits", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getInputSchema", "()Lkotlinx/serialization/json/JsonObject;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/Map;Ljava/lang/Integer;Lkotlinx/serialization/json/JsonObject;)Lcom/wangzan101/mika/plugin/PluginToolDecl;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "$serializer", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class PluginToolDecl {
    private final Map<String, Boolean> annotations;
    private final String description;
    private final JsonObject inputSchema;
    private final Integer maxCostUnits;
    private final String name;
    private final String risk;
    private final String script;
    private final int timeoutSec;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.plugin.PluginToolDecl$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PluginToolDecl._childSerializers$_anonymous_();
        }
    }), null, null};

    public PluginToolDecl() {
        this((String) null, (String) null, (String) null, 0, (String) null, (Map) null, (Integer) null, (JsonObject) null, 255, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new LinkedHashMapSerializer(StringSerializer.INSTANCE, BooleanSerializer.INSTANCE);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getScript() {
        return this.script;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTimeoutSec() {
        return this.timeoutSec;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRisk() {
        return this.risk;
    }

    public final Map<String, Boolean> component6() {
        return this.annotations;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getMaxCostUnits() {
        return this.maxCostUnits;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final JsonObject getInputSchema() {
        return this.inputSchema;
    }

    public final PluginToolDecl copy(String name, String description, String script, int timeoutSec, String risk, Map<String, Boolean> annotations, Integer maxCostUnits, JsonObject inputSchema) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        return new PluginToolDecl(name, description, script, timeoutSec, risk, annotations, maxCostUnits, inputSchema);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PluginToolDecl)) {
            return false;
        }
        PluginToolDecl pluginToolDecl = (PluginToolDecl) other;
        return Intrinsics.areEqual(this.name, pluginToolDecl.name) && Intrinsics.areEqual(this.description, pluginToolDecl.description) && Intrinsics.areEqual(this.script, pluginToolDecl.script) && this.timeoutSec == pluginToolDecl.timeoutSec && Intrinsics.areEqual(this.risk, pluginToolDecl.risk) && Intrinsics.areEqual(this.annotations, pluginToolDecl.annotations) && Intrinsics.areEqual(this.maxCostUnits, pluginToolDecl.maxCostUnits) && Intrinsics.areEqual(this.inputSchema, pluginToolDecl.inputSchema);
    }

    public int hashCode() {
        int iHashCode = ((this.name.hashCode() * 31) + this.description.hashCode()) * 31;
        String str = this.script;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.timeoutSec)) * 31;
        String str2 = this.risk;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.annotations.hashCode()) * 31;
        Integer num = this.maxCostUnits;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        JsonObject jsonObject = this.inputSchema;
        return iHashCode4 + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public String toString() {
        return "PluginToolDecl(name=" + this.name + ", description=" + this.description + ", script=" + this.script + ", timeoutSec=" + this.timeoutSec + ", risk=" + this.risk + ", annotations=" + this.annotations + ", maxCostUnits=" + this.maxCostUnits + ", inputSchema=" + this.inputSchema + ")";
    }

    /* JADX INFO: compiled from: PluginManifest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/plugin/PluginToolDecl$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/plugin/PluginToolDecl;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PluginToolDecl> serializer() {
            return PluginToolDecl$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PluginToolDecl(int i, String str, String str2, String str3, int i2, String str4, Map map, Integer num, JsonObject jsonObject, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.name = "";
        } else {
            this.name = str;
        }
        if ((i & 2) == 0) {
            this.description = "";
        } else {
            this.description = str2;
        }
        if ((i & 4) == 0) {
            this.script = null;
        } else {
            this.script = str3;
        }
        if ((i & 8) == 0) {
            this.timeoutSec = 60;
        } else {
            this.timeoutSec = i2;
        }
        if ((i & 16) == 0) {
            this.risk = null;
        } else {
            this.risk = str4;
        }
        if ((i & 32) == 0) {
            this.annotations = MapsKt.emptyMap();
        } else {
            this.annotations = map;
        }
        if ((i & 64) == 0) {
            this.maxCostUnits = null;
        } else {
            this.maxCostUnits = num;
        }
        if ((i & 128) == 0) {
            this.inputSchema = null;
        } else {
            this.inputSchema = jsonObject;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(PluginToolDecl self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.name, "")) {
            output.encodeStringElement(serialDesc, 0, self.name);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.description, "")) {
            output.encodeStringElement(serialDesc, 1, self.description);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.script != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.script);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.timeoutSec != 60) {
            output.encodeIntElement(serialDesc, 3, self.timeoutSec);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.risk != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.risk);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.annotations, MapsKt.emptyMap())) {
            output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.annotations);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.maxCostUnits != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, IntSerializer.INSTANCE, self.maxCostUnits);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 7) && self.inputSchema == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 7, JsonObjectSerializer.INSTANCE, self.inputSchema);
    }

    public PluginToolDecl(String name, String description, String str, int i, String str2, Map<String, Boolean> annotations, Integer num, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        this.name = name;
        this.description = description;
        this.script = str;
        this.timeoutSec = i;
        this.risk = str2;
        this.annotations = annotations;
        this.maxCostUnits = num;
        this.inputSchema = jsonObject;
    }

    public /* synthetic */ PluginToolDecl(String str, String str2, String str3, int i, String str4, Map map, Integer num, JsonObject jsonObject, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? 60 : i, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? MapsKt.emptyMap() : map, (i2 & 64) != 0 ? null : num, (i2 & 128) != 0 ? null : jsonObject);
    }

    public final String getName() {
        return this.name;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getScript() {
        return this.script;
    }

    public final int getTimeoutSec() {
        return this.timeoutSec;
    }

    public final String getRisk() {
        return this.risk;
    }

    public final Map<String, Boolean> getAnnotations() {
        return this.annotations;
    }

    public final Integer getMaxCostUnits() {
        return this.maxCostUnits;
    }

    public final JsonObject getInputSchema() {
        return this.inputSchema;
    }
}
