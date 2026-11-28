package com.wangzan101.mika.core.tool;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: PluginTool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003JO\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u000bHÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/wangzan101/mika/core/tool/PluginToolSpec;", "", "name", "", "description", "scriptPath", "scriptDir", "Ljava/io/File;", "inputSchema", "Lkotlinx/serialization/json/JsonObject;", "timeoutSec", "", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/io/File;Lkotlinx/serialization/json/JsonObject;ILcom/wangzan101/mika/core/tool/Risk;)V", "getName", "()Ljava/lang/String;", "getDescription", "getScriptPath", "getScriptDir", "()Ljava/io/File;", "getInputSchema", "()Lkotlinx/serialization/json/JsonObject;", "getTimeoutSec", "()I", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PluginToolSpec {
    private final String description;
    private final JsonObject inputSchema;
    private final String name;
    private final Risk risk;
    private final File scriptDir;
    private final String scriptPath;
    private final int timeoutSec;

    public static /* synthetic */ PluginToolSpec copy$default(PluginToolSpec pluginToolSpec, String str, String str2, String str3, File file, JsonObject jsonObject, int i, Risk risk, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = pluginToolSpec.name;
        }
        if ((i2 & 2) != 0) {
            str2 = pluginToolSpec.description;
        }
        String str4 = str2;
        if ((i2 & 4) != 0) {
            str3 = pluginToolSpec.scriptPath;
        }
        String str5 = str3;
        if ((i2 & 8) != 0) {
            file = pluginToolSpec.scriptDir;
        }
        File file2 = file;
        if ((i2 & 16) != 0) {
            jsonObject = pluginToolSpec.inputSchema;
        }
        JsonObject jsonObject2 = jsonObject;
        if ((i2 & 32) != 0) {
            i = pluginToolSpec.timeoutSec;
        }
        int i3 = i;
        if ((i2 & 64) != 0) {
            risk = pluginToolSpec.risk;
        }
        return pluginToolSpec.copy(str, str4, str5, file2, jsonObject2, i3, risk);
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
    public final String getScriptPath() {
        return this.scriptPath;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final File getScriptDir() {
        return this.scriptDir;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final JsonObject getInputSchema() {
        return this.inputSchema;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTimeoutSec() {
        return this.timeoutSec;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Risk getRisk() {
        return this.risk;
    }

    public final PluginToolSpec copy(String name, String description, String scriptPath, File scriptDir, JsonObject inputSchema, int timeoutSec, Risk risk) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(scriptPath, "scriptPath");
        Intrinsics.checkNotNullParameter(scriptDir, "scriptDir");
        Intrinsics.checkNotNullParameter(inputSchema, "inputSchema");
        Intrinsics.checkNotNullParameter(risk, "risk");
        return new PluginToolSpec(name, description, scriptPath, scriptDir, inputSchema, timeoutSec, risk);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PluginToolSpec)) {
            return false;
        }
        PluginToolSpec pluginToolSpec = (PluginToolSpec) other;
        return Intrinsics.areEqual(this.name, pluginToolSpec.name) && Intrinsics.areEqual(this.description, pluginToolSpec.description) && Intrinsics.areEqual(this.scriptPath, pluginToolSpec.scriptPath) && Intrinsics.areEqual(this.scriptDir, pluginToolSpec.scriptDir) && Intrinsics.areEqual(this.inputSchema, pluginToolSpec.inputSchema) && this.timeoutSec == pluginToolSpec.timeoutSec && this.risk == pluginToolSpec.risk;
    }

    public int hashCode() {
        return (((((((((((this.name.hashCode() * 31) + this.description.hashCode()) * 31) + this.scriptPath.hashCode()) * 31) + this.scriptDir.hashCode()) * 31) + this.inputSchema.hashCode()) * 31) + Integer.hashCode(this.timeoutSec)) * 31) + this.risk.hashCode();
    }

    public String toString() {
        return "PluginToolSpec(name=" + this.name + ", description=" + this.description + ", scriptPath=" + this.scriptPath + ", scriptDir=" + this.scriptDir + ", inputSchema=" + this.inputSchema + ", timeoutSec=" + this.timeoutSec + ", risk=" + this.risk + ")";
    }

    public PluginToolSpec(String name, String description, String scriptPath, File scriptDir, JsonObject inputSchema, int i, Risk risk) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(scriptPath, "scriptPath");
        Intrinsics.checkNotNullParameter(scriptDir, "scriptDir");
        Intrinsics.checkNotNullParameter(inputSchema, "inputSchema");
        Intrinsics.checkNotNullParameter(risk, "risk");
        this.name = name;
        this.description = description;
        this.scriptPath = scriptPath;
        this.scriptDir = scriptDir;
        this.inputSchema = inputSchema;
        this.timeoutSec = i;
        this.risk = risk;
    }

    public final String getName() {
        return this.name;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getScriptPath() {
        return this.scriptPath;
    }

    public final File getScriptDir() {
        return this.scriptDir;
    }

    public final JsonObject getInputSchema() {
        return this.inputSchema;
    }

    public final int getTimeoutSec() {
        return this.timeoutSec;
    }

    public final Risk getRisk() {
        return this.risk;
    }
}
