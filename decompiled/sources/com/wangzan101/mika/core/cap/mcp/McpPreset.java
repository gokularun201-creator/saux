package com.wangzan101.mika.core.cap.mcp;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: McpPreset.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 G2\u00020\u0001:\u0002FGB\u008b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013¢\u0006\u0004\b\u0014\u0010\u0015B«\u0001\b\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0014\u0010\u001aJ\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0006HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000e0\fHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\u0015\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013HÆ\u0003J\u009b\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00032\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013HÆ\u0001J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020\u0017HÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001J%\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u00002\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0001¢\u0006\u0002\bER\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006H"}, d2 = {"Lcom/wangzan101/mika/core/cap/mcp/McpPreset;", "", "id", "", "name", ShellService.KEY_COPY_SUMMARY, "Lcom/wangzan101/mika/core/cap/mcp/McpCopy;", "category", NotificationCompat.CATEGORY_TRANSPORT, "auth", "endpoint", "command", "", "fields", "Lcom/wangzan101/mika/core/cap/mcp/McpPresetField;", "packageSpec", "Lcom/wangzan101/mika/core/cap/mcp/McpPackageSpec;", "officialSource", "headers", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/cap/mcp/McpCopy;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/wangzan101/mika/core/cap/mcp/McpPackageSpec;Ljava/lang/String;Ljava/util/Map;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/cap/mcp/McpCopy;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/wangzan101/mika/core/cap/mcp/McpPackageSpec;Ljava/lang/String;Ljava/util/Map;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getName", "getSummary", "()Lcom/wangzan101/mika/core/cap/mcp/McpCopy;", "getCategory", "getTransport", "getAuth", "getEndpoint", "getCommand", "()Ljava/util/List;", "getFields", "getPackageSpec", "()Lcom/wangzan101/mika/core/cap/mcp/McpPackageSpec;", "getOfficialSource", "getHeaders", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class McpPreset {
    private final String auth;
    private final String category;
    private final List<String> command;
    private final String endpoint;
    private final List<McpPresetField> fields;
    private final Map<String, String> headers;
    private final String id;
    private final String name;
    private final String officialSource;
    private final McpPackageSpec packageSpec;
    private final McpCopy summary;
    private final String transport;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.cap.mcp.McpPreset$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return McpPreset._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.cap.mcp.McpPreset$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return McpPreset._childSerializers$_anonymous_$0();
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.cap.mcp.McpPreset$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return McpPreset._childSerializers$_anonymous_$1();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(McpPresetField$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new LinkedHashMapSerializer(StringSerializer.INSTANCE, StringSerializer.INSTANCE);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final McpPackageSpec getPackageSpec() {
        return this.packageSpec;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getOfficialSource() {
        return this.officialSource;
    }

    public final Map<String, String> component12() {
        return this.headers;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final McpCopy getSummary() {
        return this.summary;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTransport() {
        return this.transport;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAuth() {
        return this.auth;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getEndpoint() {
        return this.endpoint;
    }

    public final List<String> component8() {
        return this.command;
    }

    public final List<McpPresetField> component9() {
        return this.fields;
    }

    public final McpPreset copy(String id, String name, McpCopy summary, String category, String transport, String auth, String endpoint, List<String> command, List<McpPresetField> fields, McpPackageSpec packageSpec, String officialSource, Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(transport, "transport");
        Intrinsics.checkNotNullParameter(auth, "auth");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(officialSource, "officialSource");
        Intrinsics.checkNotNullParameter(headers, "headers");
        return new McpPreset(id, name, summary, category, transport, auth, endpoint, command, fields, packageSpec, officialSource, headers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof McpPreset)) {
            return false;
        }
        McpPreset mcpPreset = (McpPreset) other;
        return Intrinsics.areEqual(this.id, mcpPreset.id) && Intrinsics.areEqual(this.name, mcpPreset.name) && Intrinsics.areEqual(this.summary, mcpPreset.summary) && Intrinsics.areEqual(this.category, mcpPreset.category) && Intrinsics.areEqual(this.transport, mcpPreset.transport) && Intrinsics.areEqual(this.auth, mcpPreset.auth) && Intrinsics.areEqual(this.endpoint, mcpPreset.endpoint) && Intrinsics.areEqual(this.command, mcpPreset.command) && Intrinsics.areEqual(this.fields, mcpPreset.fields) && Intrinsics.areEqual(this.packageSpec, mcpPreset.packageSpec) && Intrinsics.areEqual(this.officialSource, mcpPreset.officialSource) && Intrinsics.areEqual(this.headers, mcpPreset.headers);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.summary.hashCode()) * 31) + this.category.hashCode()) * 31) + this.transport.hashCode()) * 31) + this.auth.hashCode()) * 31) + this.endpoint.hashCode()) * 31) + this.command.hashCode()) * 31) + this.fields.hashCode()) * 31;
        McpPackageSpec mcpPackageSpec = this.packageSpec;
        return ((((iHashCode + (mcpPackageSpec == null ? 0 : mcpPackageSpec.hashCode())) * 31) + this.officialSource.hashCode()) * 31) + this.headers.hashCode();
    }

    public String toString() {
        return "McpPreset(id=" + this.id + ", name=" + this.name + ", summary=" + this.summary + ", category=" + this.category + ", transport=" + this.transport + ", auth=" + this.auth + ", endpoint=" + this.endpoint + ", command=" + this.command + ", fields=" + this.fields + ", packageSpec=" + this.packageSpec + ", officialSource=" + this.officialSource + ", headers=" + this.headers + ")";
    }

    /* JADX INFO: compiled from: McpPreset.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/cap/mcp/McpPreset$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/cap/mcp/McpPreset;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<McpPreset> serializer() {
            return McpPreset$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ McpPreset(int i, String str, String str2, McpCopy mcpCopy, String str3, String str4, String str5, String str6, List list, List list2, McpPackageSpec mcpPackageSpec, String str7, Map map, SerializationConstructorMarker serializationConstructorMarker) {
        if (1087 != (i & 1087)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1087, McpPreset$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.name = str2;
        this.summary = mcpCopy;
        this.category = str3;
        this.transport = str4;
        this.auth = str5;
        if ((i & 64) == 0) {
            this.endpoint = "";
        } else {
            this.endpoint = str6;
        }
        if ((i & 128) == 0) {
            this.command = CollectionsKt.emptyList();
        } else {
            this.command = list;
        }
        if ((i & 256) == 0) {
            this.fields = CollectionsKt.emptyList();
        } else {
            this.fields = list2;
        }
        if ((i & 512) == 0) {
            this.packageSpec = null;
        } else {
            this.packageSpec = mcpPackageSpec;
        }
        this.officialSource = str7;
        if ((i & 2048) == 0) {
            this.headers = MapsKt.emptyMap();
        } else {
            this.headers = map;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(McpPreset self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.name);
        output.encodeSerializableElement(serialDesc, 2, McpCopySerializer.INSTANCE, self.summary);
        output.encodeStringElement(serialDesc, 3, self.category);
        output.encodeStringElement(serialDesc, 4, self.transport);
        output.encodeStringElement(serialDesc, 5, self.auth);
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.endpoint, "")) {
            output.encodeStringElement(serialDesc, 6, self.endpoint);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.command, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.command);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || !Intrinsics.areEqual(self.fields, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.fields);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.packageSpec != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, McpPackageSpec$$serializer.INSTANCE, self.packageSpec);
        }
        output.encodeStringElement(serialDesc, 10, self.officialSource);
        if (!output.shouldEncodeElementDefault(serialDesc, 11) && Intrinsics.areEqual(self.headers, MapsKt.emptyMap())) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 11, lazyArr[11].getValue(), self.headers);
    }

    public McpPreset(String id, String name, McpCopy summary, String category, String transport, String auth, String endpoint, List<String> command, List<McpPresetField> fields, McpPackageSpec mcpPackageSpec, String officialSource, Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(transport, "transport");
        Intrinsics.checkNotNullParameter(auth, "auth");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(officialSource, "officialSource");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.id = id;
        this.name = name;
        this.summary = summary;
        this.category = category;
        this.transport = transport;
        this.auth = auth;
        this.endpoint = endpoint;
        this.command = command;
        this.fields = fields;
        this.packageSpec = mcpPackageSpec;
        this.officialSource = officialSource;
        this.headers = headers;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final McpCopy getSummary() {
        return this.summary;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getTransport() {
        return this.transport;
    }

    public final String getAuth() {
        return this.auth;
    }

    public /* synthetic */ McpPreset(String str, String str2, McpCopy mcpCopy, String str3, String str4, String str5, String str6, List list, List list2, McpPackageSpec mcpPackageSpec, String str7, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, mcpCopy, str3, str4, str5, (i & 64) != 0 ? "" : str6, (i & 128) != 0 ? CollectionsKt.emptyList() : list, (i & 256) != 0 ? CollectionsKt.emptyList() : list2, (i & 512) != 0 ? null : mcpPackageSpec, str7, (i & 2048) != 0 ? MapsKt.emptyMap() : map);
    }

    public final String getEndpoint() {
        return this.endpoint;
    }

    public final List<String> getCommand() {
        return this.command;
    }

    public final List<McpPresetField> getFields() {
        return this.fields;
    }

    public final McpPackageSpec getPackageSpec() {
        return this.packageSpec;
    }

    public final String getOfficialSource() {
        return this.officialSource;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }
}
