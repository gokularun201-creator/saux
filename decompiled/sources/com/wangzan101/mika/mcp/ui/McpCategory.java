package com.wangzan101.mika.mcp.ui;

import androidx.compose.ui.graphics.vector.ImageVector;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.web.LazyWebPort;
import com.wangzan101.mika.core.cap.mcp.McpPreset;
import com.wangzan101.mika.ui.theme.MikaIcons;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.codec.language.bm.Rule;

/* JADX INFO: compiled from: McpCatalogScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0005J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/mcp/ui/McpCategory;", "", "<init>", "()V", Rule.ALL, "", "AI", "DATA", "DEV", "COMM", "PROD", "DESIGN", "CLOUD", "WEB", "MAPS", "LOCAL", "order", "", "getOrder", "()Ljava/util/List;", "fineToCoarse", "", "of", "preset", "Lcom/wangzan101/mika/core/cap/mcp/McpPreset;", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "category", "labelRes", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpCategory {
    public static final String ALL = "all";
    public static final String LOCAL = "local";
    public static final String WEB = "web";
    public static final McpCategory INSTANCE = new McpCategory();
    public static final String AI = "ai";
    public static final String DATA = "data";
    public static final String DEV = "dev";
    public static final String COMM = "comm";
    public static final String PROD = "prod";
    public static final String DESIGN = "design";
    public static final String CLOUD = "cloud";
    public static final String MAPS = "maps";
    private static final List<String> order = CollectionsKt.listOf((Object[]) new String[]{AI, DATA, DEV, COMM, PROD, DESIGN, CLOUD, "web", MAPS, "local"});
    private static final Map<String, String> fineToCoarse = MapsKt.mapOf(TuplesKt.to("llm", AI), TuplesKt.to("vector", AI), TuplesKt.to("memory", AI), TuplesKt.to("database", DATA), TuplesKt.to("analytics", DATA), TuplesKt.to("files", DATA), TuplesKt.to("code", DEV), TuplesKt.to("git", DEV), TuplesKt.to("ci", DEV), TuplesKt.to("security", DEV), TuplesKt.to("chat", COMM), TuplesKt.to("email", COMM), TuplesKt.to("crm", COMM), TuplesKt.to("tasks", PROD), TuplesKt.to("docs", PROD), TuplesKt.to("calendar", PROD), TuplesKt.to("time", PROD), TuplesKt.to("payments", PROD), TuplesKt.to(DESIGN, DESIGN), TuplesKt.to("media", DESIGN), TuplesKt.to(CLOUD, CLOUD), TuplesKt.to("search", "web"), TuplesKt.to(LazyWebPort.UNAVAILABLE, "web"), TuplesKt.to("web", "web"), TuplesKt.to(MAPS, MAPS));
    public static final int $stable = 8;

    private McpCategory() {
    }

    public final List<String> getOrder() {
        return order;
    }

    public final String of(McpPreset preset) {
        Intrinsics.checkNotNullParameter(preset, "preset");
        if (Intrinsics.areEqual(preset.getTransport(), "stdio")) {
            return "local";
        }
        String str = fineToCoarse.get(preset.getCategory());
        return str == null ? PROD : str;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ImageVector icon(String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        switch (category.hashCode()) {
            case -1335246402:
                if (category.equals(DESIGN)) {
                    return MikaIcons.INSTANCE.getPhoto();
                }
                break;
            case 3112:
                if (category.equals(AI)) {
                    return MikaIcons.INSTANCE.getSpark();
                }
                break;
            case 99349:
                if (category.equals(DEV)) {
                    return MikaIcons.INSTANCE.getCode();
                }
                break;
            case 117588:
                if (category.equals("web")) {
                    return MikaIcons.INSTANCE.getSearch();
                }
                break;
            case 3059468:
                if (category.equals(COMM)) {
                    return MikaIcons.INSTANCE.getChats();
                }
                break;
            case 3076010:
                if (category.equals(DATA)) {
                    return MikaIcons.INSTANCE.getChart();
                }
                break;
            case 3344023:
                if (category.equals(MAPS)) {
                    return MikaIcons.INSTANCE.getRoute();
                }
                break;
            case 3449687:
                if (category.equals(PROD)) {
                    return MikaIcons.INSTANCE.getListChecks();
                }
                break;
            case 94756405:
                if (category.equals(CLOUD)) {
                    return MikaIcons.INSTANCE.getGlobe();
                }
                break;
            case 103145323:
                if (category.equals("local")) {
                    return MikaIcons.INSTANCE.getTerminal();
                }
                break;
        }
        return MikaIcons.INSTANCE.getLink();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final int labelRes(String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        switch (category.hashCode()) {
            case -1335246402:
                if (category.equals(DESIGN)) {
                    return R.string.mcp_category_design;
                }
                break;
            case 3112:
                if (category.equals(AI)) {
                    return R.string.mcp_category_ai;
                }
                break;
            case 99349:
                if (category.equals(DEV)) {
                    return R.string.mcp_category_dev;
                }
                break;
            case 117588:
                if (category.equals("web")) {
                    return R.string.mcp_category_web;
                }
                break;
            case 3059468:
                if (category.equals(COMM)) {
                    return R.string.mcp_category_comm;
                }
                break;
            case 3076010:
                if (category.equals(DATA)) {
                    return R.string.mcp_category_data;
                }
                break;
            case 3344023:
                if (category.equals(MAPS)) {
                    return R.string.mcp_category_maps;
                }
                break;
            case 3449687:
                if (category.equals(PROD)) {
                    return R.string.mcp_category_prod;
                }
                break;
            case 94756405:
                if (category.equals(CLOUD)) {
                    return R.string.mcp_category_cloud;
                }
                break;
            case 103145323:
                if (category.equals("local")) {
                    return R.string.mcp_category_local;
                }
                break;
        }
        return R.string.mcp_category_all;
    }
}
