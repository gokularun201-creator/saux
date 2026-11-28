package com.wangzan101.mika.settings;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.cap.mcp.McpPreset;
import com.wangzan101.mika.core.cap.mcp.McpPreset$$serializer;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.pocket.PocketGuardManager;
import java.util.List;
import java.util.Map;
import java.util.UUID;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: McpServerStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 Y2\u00020\u0001:\u0002XYBÓ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013\u0012\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0015¢\u0006\u0004\b\u001a\u0010\u001bBÛ\u0001\b\u0010\u0012\u0006\u0010\u001c\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013\u0012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0015\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001a\u0010\u001fJ\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0007HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\nHÆ\u0003J\t\u0010?\u001a\u00020\nHÆ\u0003J\u0010\u0010@\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010+J\t\u0010A\u001a\u00020\u0007HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\u0011\u0010E\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013HÆ\u0003J\u0015\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0015HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u0015\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0015HÆ\u0003JÞ\u0001\u0010J\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00132\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0015HÆ\u0001¢\u0006\u0002\u0010KJ\u0013\u0010L\u001a\u00020\u00072\b\u0010M\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010N\u001a\u00020\nHÖ\u0001J\t\u0010O\u001a\u00020\u0003HÖ\u0001J%\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020\u00002\u0006\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020VH\u0001¢\u0006\u0002\bWR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b-\u0010%R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010!R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010!R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010!R\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0015¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010!R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u001d\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0015¢\u0006\b\n\u0000\u001a\u0004\b8\u00104¨\u0006Z"}, d2 = {"Lcom/wangzan101/mika/settings/McpServerConfig;", "", "id", "", "name", ImagesContract.URL, PocketGuardManager.ENABLED, "", "trust", "timeoutSec", "", "previewChars", "maxCostUnits", "", "allowLocalHttp", NotificationCompat.CATEGORY_TRANSPORT, "command", "auth", "allowedTools", "", "headers", "", "presetId", "presetSnapshot", "Lcom/wangzan101/mika/core/cap/mcp/McpPreset;", "fieldValues", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IILjava/lang/Long;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Lcom/wangzan101/mika/core/cap/mcp/McpPreset;Ljava/util/Map;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IILjava/lang/Long;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Lcom/wangzan101/mika/core/cap/mcp/McpPreset;Ljava/util/Map;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getName", "getUrl", "getEnabled", "()Z", "getTrust", "getTimeoutSec", "()I", "getPreviewChars", "getMaxCostUnits", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAllowLocalHttp", "getTransport", "getCommand", "getAuth", "getAllowedTools", "()Ljava/util/List;", "getHeaders", "()Ljava/util/Map;", "getPresetId", "getPresetSnapshot", "()Lcom/wangzan101/mika/core/cap/mcp/McpPreset;", "getFieldValues", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IILjava/lang/Long;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Lcom/wangzan101/mika/core/cap/mcp/McpPreset;Ljava/util/Map;)Lcom/wangzan101/mika/settings/McpServerConfig;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "$serializer", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class McpServerConfig {
    private final boolean allowLocalHttp;
    private final List<String> allowedTools;
    private final String auth;
    private final String command;
    private final boolean enabled;
    private final Map<String, String> fieldValues;
    private final Map<String, String> headers;
    private final String id;
    private final Long maxCostUnits;
    private final String name;
    private final String presetId;
    private final McpPreset presetSnapshot;
    private final int previewChars;
    private final int timeoutSec;
    private final String transport;
    private final String trust;
    private final String url;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.settings.McpServerConfig$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return McpServerConfig._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.settings.McpServerConfig$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return McpServerConfig._childSerializers$_anonymous_$0();
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.settings.McpServerConfig$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return McpServerConfig._childSerializers$_anonymous_$1();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new LinkedHashMapSerializer(StringSerializer.INSTANCE, StringSerializer.INSTANCE);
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
    public final String getTransport() {
        return this.transport;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCommand() {
        return this.command;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getAuth() {
        return this.auth;
    }

    public final List<String> component13() {
        return this.allowedTools;
    }

    public final Map<String, String> component14() {
        return this.headers;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getPresetId() {
        return this.presetId;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final McpPreset getPresetSnapshot() {
        return this.presetSnapshot;
    }

    public final Map<String, String> component17() {
        return this.fieldValues;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTrust() {
        return this.trust;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTimeoutSec() {
        return this.timeoutSec;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getPreviewChars() {
        return this.previewChars;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getMaxCostUnits() {
        return this.maxCostUnits;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getAllowLocalHttp() {
        return this.allowLocalHttp;
    }

    public final McpServerConfig copy(String id, String name, String url, boolean enabled, String trust, int timeoutSec, int previewChars, Long maxCostUnits, boolean allowLocalHttp, String transport, String command, String auth, List<String> allowedTools, Map<String, String> headers, String presetId, McpPreset presetSnapshot, Map<String, String> fieldValues) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(trust, "trust");
        Intrinsics.checkNotNullParameter(transport, "transport");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(auth, "auth");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(fieldValues, "fieldValues");
        return new McpServerConfig(id, name, url, enabled, trust, timeoutSec, previewChars, maxCostUnits, allowLocalHttp, transport, command, auth, allowedTools, headers, presetId, presetSnapshot, fieldValues);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof McpServerConfig)) {
            return false;
        }
        McpServerConfig mcpServerConfig = (McpServerConfig) other;
        return Intrinsics.areEqual(this.id, mcpServerConfig.id) && Intrinsics.areEqual(this.name, mcpServerConfig.name) && Intrinsics.areEqual(this.url, mcpServerConfig.url) && this.enabled == mcpServerConfig.enabled && Intrinsics.areEqual(this.trust, mcpServerConfig.trust) && this.timeoutSec == mcpServerConfig.timeoutSec && this.previewChars == mcpServerConfig.previewChars && Intrinsics.areEqual(this.maxCostUnits, mcpServerConfig.maxCostUnits) && this.allowLocalHttp == mcpServerConfig.allowLocalHttp && Intrinsics.areEqual(this.transport, mcpServerConfig.transport) && Intrinsics.areEqual(this.command, mcpServerConfig.command) && Intrinsics.areEqual(this.auth, mcpServerConfig.auth) && Intrinsics.areEqual(this.allowedTools, mcpServerConfig.allowedTools) && Intrinsics.areEqual(this.headers, mcpServerConfig.headers) && Intrinsics.areEqual(this.presetId, mcpServerConfig.presetId) && Intrinsics.areEqual(this.presetSnapshot, mcpServerConfig.presetSnapshot) && Intrinsics.areEqual(this.fieldValues, mcpServerConfig.fieldValues);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.url.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + this.trust.hashCode()) * 31) + Integer.hashCode(this.timeoutSec)) * 31) + Integer.hashCode(this.previewChars)) * 31;
        Long l = this.maxCostUnits;
        int iHashCode2 = (((((((((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + Boolean.hashCode(this.allowLocalHttp)) * 31) + this.transport.hashCode()) * 31) + this.command.hashCode()) * 31) + this.auth.hashCode()) * 31;
        List<String> list = this.allowedTools;
        int iHashCode3 = (((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.headers.hashCode()) * 31;
        String str = this.presetId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        McpPreset mcpPreset = this.presetSnapshot;
        return ((iHashCode4 + (mcpPreset != null ? mcpPreset.hashCode() : 0)) * 31) + this.fieldValues.hashCode();
    }

    public String toString() {
        return "McpServerConfig(id=" + this.id + ", name=" + this.name + ", url=" + this.url + ", enabled=" + this.enabled + ", trust=" + this.trust + ", timeoutSec=" + this.timeoutSec + ", previewChars=" + this.previewChars + ", maxCostUnits=" + this.maxCostUnits + ", allowLocalHttp=" + this.allowLocalHttp + ", transport=" + this.transport + ", command=" + this.command + ", auth=" + this.auth + ", allowedTools=" + this.allowedTools + ", headers=" + this.headers + ", presetId=" + this.presetId + ", presetSnapshot=" + this.presetSnapshot + ", fieldValues=" + this.fieldValues + ")";
    }

    /* JADX INFO: compiled from: McpServerStore.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/settings/McpServerConfig$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/settings/McpServerConfig;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<McpServerConfig> serializer() {
            return McpServerConfig$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ McpServerConfig(int i, String str, String str2, String str3, boolean z, String str4, int i2, int i3, Long l, boolean z2, String str5, String str6, String str7, List list, Map map, String str8, McpPreset mcpPreset, Map map2, SerializationConstructorMarker serializationConstructorMarker) {
        if (6 != (i & 6)) {
            PluginExceptionsKt.throwMissingFieldException(i, 6, McpServerConfig$$serializer.INSTANCE.getDescriptor());
        }
        this.id = (i & 1) == 0 ? UUID.randomUUID().toString() : str;
        this.name = str2;
        this.url = str3;
        this.enabled = (i & 8) == 0 ? true : z;
        this.trust = (i & 16) == 0 ? "restricted" : str4;
        this.timeoutSec = (i & 32) == 0 ? 60 : i2;
        this.previewChars = (i & 64) == 0 ? 4000 : i3;
        if ((i & 128) == 0) {
            this.maxCostUnits = null;
        } else {
            this.maxCostUnits = l;
        }
        this.allowLocalHttp = (i & 256) == 0 ? false : z2;
        this.transport = (i & 512) == 0 ? "streamable-http" : str5;
        this.command = (i & 1024) == 0 ? "" : str6;
        this.auth = (i & 2048) == 0 ? HelperHandoff.KEY_TOKEN : str7;
        if ((i & 4096) == 0) {
            this.allowedTools = null;
        } else {
            this.allowedTools = list;
        }
        this.headers = (i & 8192) == 0 ? MapsKt.emptyMap() : map;
        if ((i & 16384) == 0) {
            this.presetId = null;
        } else {
            this.presetId = str8;
        }
        if ((32768 & i) == 0) {
            this.presetSnapshot = null;
        } else {
            this.presetSnapshot = mcpPreset;
        }
        this.fieldValues = (i & 65536) == 0 ? MapsKt.emptyMap() : map2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(McpServerConfig self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.id, UUID.randomUUID().toString())) {
            output.encodeStringElement(serialDesc, 0, self.id);
        }
        output.encodeStringElement(serialDesc, 1, self.name);
        output.encodeStringElement(serialDesc, 2, self.url);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !self.enabled) {
            output.encodeBooleanElement(serialDesc, 3, self.enabled);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.trust, "restricted")) {
            output.encodeStringElement(serialDesc, 4, self.trust);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.timeoutSec != 60) {
            output.encodeIntElement(serialDesc, 5, self.timeoutSec);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.previewChars != 4000) {
            output.encodeIntElement(serialDesc, 6, self.previewChars);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.maxCostUnits != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, LongSerializer.INSTANCE, self.maxCostUnits);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.allowLocalHttp) {
            output.encodeBooleanElement(serialDesc, 8, self.allowLocalHttp);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || !Intrinsics.areEqual(self.transport, "streamable-http")) {
            output.encodeStringElement(serialDesc, 9, self.transport);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || !Intrinsics.areEqual(self.command, "")) {
            output.encodeStringElement(serialDesc, 10, self.command);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || !Intrinsics.areEqual(self.auth, HelperHandoff.KEY_TOKEN)) {
            output.encodeStringElement(serialDesc, 11, self.auth);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.allowedTools != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, lazyArr[12].getValue(), self.allowedTools);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || !Intrinsics.areEqual(self.headers, MapsKt.emptyMap())) {
            output.encodeSerializableElement(serialDesc, 13, lazyArr[13].getValue(), self.headers);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.presetId != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, StringSerializer.INSTANCE, self.presetId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.presetSnapshot != null) {
            output.encodeNullableSerializableElement(serialDesc, 15, McpPreset$$serializer.INSTANCE, self.presetSnapshot);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 16) && Intrinsics.areEqual(self.fieldValues, MapsKt.emptyMap())) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 16, lazyArr[16].getValue(), self.fieldValues);
    }

    public McpServerConfig(String id, String name, String url, boolean z, String trust, int i, int i2, Long l, boolean z2, String transport, String command, String auth, List<String> list, Map<String, String> headers, String str, McpPreset mcpPreset, Map<String, String> fieldValues) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(trust, "trust");
        Intrinsics.checkNotNullParameter(transport, "transport");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(auth, "auth");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(fieldValues, "fieldValues");
        this.id = id;
        this.name = name;
        this.url = url;
        this.enabled = z;
        this.trust = trust;
        this.timeoutSec = i;
        this.previewChars = i2;
        this.maxCostUnits = l;
        this.allowLocalHttp = z2;
        this.transport = transport;
        this.command = command;
        this.auth = auth;
        this.allowedTools = list;
        this.headers = headers;
        this.presetId = str;
        this.presetSnapshot = mcpPreset;
        this.fieldValues = fieldValues;
    }

    public /* synthetic */ McpServerConfig(String str, String str2, String str3, boolean z, String str4, int i, int i2, Long l, boolean z2, String str5, String str6, String str7, List list, Map map, String str8, McpPreset mcpPreset, Map map2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? UUID.randomUUID().toString() : str, str2, str3, (i3 & 8) != 0 ? true : z, (i3 & 16) != 0 ? "restricted" : str4, (i3 & 32) != 0 ? 60 : i, (i3 & 64) != 0 ? 4000 : i2, (i3 & 128) != 0 ? null : l, (i3 & 256) != 0 ? false : z2, (i3 & 512) != 0 ? "streamable-http" : str5, (i3 & 1024) != 0 ? "" : str6, (i3 & 2048) != 0 ? HelperHandoff.KEY_TOKEN : str7, (i3 & 4096) != 0 ? null : list, (i3 & 8192) != 0 ? MapsKt.emptyMap() : map, (i3 & 16384) != 0 ? null : str8, (32768 & i3) != 0 ? null : mcpPreset, (i3 & 65536) != 0 ? MapsKt.emptyMap() : map2);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getTrust() {
        return this.trust;
    }

    public final int getTimeoutSec() {
        return this.timeoutSec;
    }

    public final int getPreviewChars() {
        return this.previewChars;
    }

    public final Long getMaxCostUnits() {
        return this.maxCostUnits;
    }

    public final boolean getAllowLocalHttp() {
        return this.allowLocalHttp;
    }

    public final String getTransport() {
        return this.transport;
    }

    public final String getCommand() {
        return this.command;
    }

    public final String getAuth() {
        return this.auth;
    }

    public final List<String> getAllowedTools() {
        return this.allowedTools;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final String getPresetId() {
        return this.presetId;
    }

    public final McpPreset getPresetSnapshot() {
        return this.presetSnapshot;
    }

    public final Map<String, String> getFieldValues() {
        return this.fieldValues;
    }
}
