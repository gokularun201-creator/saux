package com.wangzan101.mika.mcp.ui;

import com.wangzan101.mika.core.cap.mcp.McpPreset;
import com.wangzan101.mika.settings.McpServerConfig;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpConnectorState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/mcp/ui/McpConnectStage;", "", "Browsing", "Form", "Connected", "Lcom/wangzan101/mika/mcp/ui/McpConnectStage$Browsing;", "Lcom/wangzan101/mika/mcp/ui/McpConnectStage$Connected;", "Lcom/wangzan101/mika/mcp/ui/McpConnectStage$Form;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface McpConnectStage {

    /* JADX INFO: compiled from: McpConnectorState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/mcp/ui/McpConnectStage$Browsing;", "Lcom/wangzan101/mika/mcp/ui/McpConnectStage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Browsing implements McpConnectStage {
        public static final int $stable = 0;
        public static final Browsing INSTANCE = new Browsing();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Browsing)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1633696548;
        }

        public String toString() {
            return "Browsing";
        }

        private Browsing() {
        }
    }

    /* JADX INFO: compiled from: McpConnectorState.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0015\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J_\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u001f\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/mcp/ui/McpConnectStage$Form;", "Lcom/wangzan101/mika/mcp/ui/McpConnectStage;", "preset", "Lcom/wangzan101/mika/core/cap/mcp/McpPreset;", "values", "", "", "secretValues", "connecting", "", "needsPackageConsent", "error", "<init>", "(Lcom/wangzan101/mika/core/cap/mcp/McpPreset;Ljava/util/Map;Ljava/util/Map;ZZLjava/lang/String;)V", "getPreset", "()Lcom/wangzan101/mika/core/cap/mcp/McpPreset;", "getValues", "()Ljava/util/Map;", "getSecretValues", "getConnecting", "()Z", "getNeedsPackageConsent", "getError", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Form implements McpConnectStage {
        public static final int $stable = 8;
        private final boolean connecting;
        private final String error;
        private final boolean needsPackageConsent;
        private final McpPreset preset;
        private final Map<String, String> secretValues;
        private final Map<String, String> values;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Form copy$default(Form form, McpPreset mcpPreset, Map map, Map map2, boolean z, boolean z2, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                mcpPreset = form.preset;
            }
            if ((i & 2) != 0) {
                map = form.values;
            }
            Map map3 = map;
            if ((i & 4) != 0) {
                map2 = form.secretValues;
            }
            Map map4 = map2;
            if ((i & 8) != 0) {
                z = form.connecting;
            }
            boolean z3 = z;
            if ((i & 16) != 0) {
                z2 = form.needsPackageConsent;
            }
            boolean z4 = z2;
            if ((i & 32) != 0) {
                str = form.error;
            }
            return form.copy(mcpPreset, map3, map4, z3, z4, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final McpPreset getPreset() {
            return this.preset;
        }

        public final Map<String, String> component2() {
            return this.values;
        }

        public final Map<String, String> component3() {
            return this.secretValues;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getConnecting() {
            return this.connecting;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getNeedsPackageConsent() {
            return this.needsPackageConsent;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getError() {
            return this.error;
        }

        public final Form copy(McpPreset preset, Map<String, String> values, Map<String, String> secretValues, boolean connecting, boolean needsPackageConsent, String error) {
            Intrinsics.checkNotNullParameter(preset, "preset");
            Intrinsics.checkNotNullParameter(values, "values");
            Intrinsics.checkNotNullParameter(secretValues, "secretValues");
            return new Form(preset, values, secretValues, connecting, needsPackageConsent, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Form)) {
                return false;
            }
            Form form = (Form) other;
            return Intrinsics.areEqual(this.preset, form.preset) && Intrinsics.areEqual(this.values, form.values) && Intrinsics.areEqual(this.secretValues, form.secretValues) && this.connecting == form.connecting && this.needsPackageConsent == form.needsPackageConsent && Intrinsics.areEqual(this.error, form.error);
        }

        public int hashCode() {
            int iHashCode = ((((((((this.preset.hashCode() * 31) + this.values.hashCode()) * 31) + this.secretValues.hashCode()) * 31) + Boolean.hashCode(this.connecting)) * 31) + Boolean.hashCode(this.needsPackageConsent)) * 31;
            String str = this.error;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Form(preset=" + this.preset + ", values=" + this.values + ", secretValues=" + this.secretValues + ", connecting=" + this.connecting + ", needsPackageConsent=" + this.needsPackageConsent + ", error=" + this.error + ")";
        }

        public Form(McpPreset preset, Map<String, String> values, Map<String, String> secretValues, boolean z, boolean z2, String str) {
            Intrinsics.checkNotNullParameter(preset, "preset");
            Intrinsics.checkNotNullParameter(values, "values");
            Intrinsics.checkNotNullParameter(secretValues, "secretValues");
            this.preset = preset;
            this.values = values;
            this.secretValues = secretValues;
            this.connecting = z;
            this.needsPackageConsent = z2;
            this.error = str;
        }

        public final McpPreset getPreset() {
            return this.preset;
        }

        public final Map<String, String> getValues() {
            return this.values;
        }

        public final Map<String, String> getSecretValues() {
            return this.secretValues;
        }

        public final boolean getConnecting() {
            return this.connecting;
        }

        public final boolean getNeedsPackageConsent() {
            return this.needsPackageConsent;
        }

        public final String getError() {
            return this.error;
        }
    }

    /* JADX INFO: compiled from: McpConnectorState.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/mcp/ui/McpConnectStage$Connected;", "Lcom/wangzan101/mika/mcp/ui/McpConnectStage;", "config", "Lcom/wangzan101/mika/settings/McpServerConfig;", "tools", "", "", "<init>", "(Lcom/wangzan101/mika/settings/McpServerConfig;Ljava/util/List;)V", "getConfig", "()Lcom/wangzan101/mika/settings/McpServerConfig;", "getTools", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Connected implements McpConnectStage {
        public static final int $stable = 8;
        private final McpServerConfig config;
        private final List<String> tools;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Connected copy$default(Connected connected, McpServerConfig mcpServerConfig, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                mcpServerConfig = connected.config;
            }
            if ((i & 2) != 0) {
                list = connected.tools;
            }
            return connected.copy(mcpServerConfig, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final McpServerConfig getConfig() {
            return this.config;
        }

        public final List<String> component2() {
            return this.tools;
        }

        public final Connected copy(McpServerConfig config, List<String> tools) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(tools, "tools");
            return new Connected(config, tools);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Connected)) {
                return false;
            }
            Connected connected = (Connected) other;
            return Intrinsics.areEqual(this.config, connected.config) && Intrinsics.areEqual(this.tools, connected.tools);
        }

        public int hashCode() {
            return (this.config.hashCode() * 31) + this.tools.hashCode();
        }

        public String toString() {
            return "Connected(config=" + this.config + ", tools=" + this.tools + ")";
        }

        public Connected(McpServerConfig config, List<String> tools) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(tools, "tools");
            this.config = config;
            this.tools = tools;
        }

        public final McpServerConfig getConfig() {
            return this.config;
        }

        public final List<String> getTools() {
            return this.tools;
        }
    }
}
