package com.wangzan101.mika.core.cap.mcp;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: McpPreset.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004J\u0015\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/cap/mcp/McpCopy;", "", "values", "", "", "<init>", "(Ljava/util/Map;)V", "getValues", "()Ljava/util/Map;", "resolve", "languageTag", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable(with = McpCopySerializer.class)
public final /* data */ class McpCopy {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Map<String, String> values;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ McpCopy copy$default(McpCopy mcpCopy, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = mcpCopy.values;
        }
        return mcpCopy.copy(map);
    }

    public final Map<String, String> component1() {
        return this.values;
    }

    public final McpCopy copy(Map<String, String> values) {
        Intrinsics.checkNotNullParameter(values, "values");
        return new McpCopy(values);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof McpCopy) && Intrinsics.areEqual(this.values, ((McpCopy) other).values);
    }

    public int hashCode() {
        return this.values.hashCode();
    }

    public String toString() {
        return "McpCopy(values=" + this.values + ")";
    }

    /* JADX INFO: compiled from: McpPreset.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/cap/mcp/McpCopy$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/cap/mcp/McpCopy;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<McpCopy> serializer() {
            return McpCopySerializer.INSTANCE;
        }
    }

    public McpCopy(Map<String, String> values) {
        Intrinsics.checkNotNullParameter(values, "values");
        this.values = values;
    }

    public final Map<String, String> getValues() {
        return this.values;
    }

    public final String resolve(String languageTag) {
        Intrinsics.checkNotNullParameter(languageTag, "languageTag");
        String strReplace$default = StringsKt.replace$default(languageTag, '_', Soundex.SILENT_MARKER, false, 4, (Object) null);
        String str = this.values.get(strReplace$default);
        if (str != null) {
            return str;
        }
        String str2 = this.values.get(StringsKt.substringBefore$default(strReplace$default, Soundex.SILENT_MARKER, (String) null, 2, (Object) null));
        if (str2 != null) {
            return str2;
        }
        String str3 = this.values.get("en");
        if (str3 != null) {
            return str3;
        }
        String str4 = this.values.get("default");
        if (str4 != null) {
            return str4;
        }
        String str5 = (String) CollectionsKt.firstOrNull(this.values.values());
        return str5 == null ? "" : str5;
    }
}
