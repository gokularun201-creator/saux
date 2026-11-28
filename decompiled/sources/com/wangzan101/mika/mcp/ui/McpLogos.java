package com.wangzan101.mika.mcp.ui;

import android.content.Context;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.PathFillType;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathParser;
import androidx.compose.ui.unit.Dp;
import java.io.InputStream;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: McpLogos.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u001d\b\u0002\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0002\b\u000eJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\u0004J\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0005H\u0002R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/mcp/ui/McpLogos;", "", "logos", "", "", "Lcom/wangzan101/mika/mcp/ui/McpLogoData;", "<init>", "(Ljava/util/Map;)V", "cache", "", "Landroidx/compose/ui/graphics/vector/ImageVector;", "tile", "Landroidx/compose/ui/graphics/Color;", "id", "tile-ijrfgN4", "logo", "vector", McpCategory.DATA, "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpLogos {
    public static final String ASSET_PATH = "mcp/mcp-logos.json";
    private final Map<String, ImageVector> cache;
    private final Map<String, McpLogoData> logos;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpLogos$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return McpLogos.json$lambda$4((JsonBuilder) obj);
        }
    }, 1, null);
    private static final Regex hex = new Regex("^#?[0-9A-Fa-f]{6}$");
    private static final long DefaultTile = ColorKt.Color(4294243573L);

    public /* synthetic */ McpLogos(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }

    private McpLogos(Map<String, McpLogoData> map) {
        this.logos = map;
        this.cache = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: tile-ijrfgN4, reason: not valid java name */
    public final Color m8085tileijrfgN4(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        McpLogoData mcpLogoData = this.logos.get(id);
        if (mcpLogoData == null) {
            return null;
        }
        String tile = mcpLogoData.getTile();
        return Color.m3832boximpl(tile != null ? INSTANCE.m8087parseColorvNxB06k(tile) : DefaultTile);
    }

    public final ImageVector logo(String id) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(id, "id");
        McpLogoData mcpLogoData = this.logos.get(id);
        if (mcpLogoData == null) {
            return null;
        }
        Map<String, ImageVector> map = this.cache;
        ImageVector imageVector = map.get(id);
        if (imageVector == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                McpLogos mcpLogos = this;
                objM9749constructorimpl = Result.m9749constructorimpl(vector(mcpLogoData));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            imageVector = (ImageVector) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
            map.put(id, imageVector);
        }
        return imageVector;
    }

    private final ImageVector vector(McpLogoData data) {
        float f = 24;
        ImageVector.Builder builder = new ImageVector.Builder(null, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f), 24.0f, 24.0f, 0L, 0, false, 225, null);
        SolidColor solidColor = new SolidColor(INSTANCE.m8087parseColorvNxB06k(data.getColor()), null);
        int iM4124getEvenOddRgk1Os = data.getEvenOdd() ? PathFillType.INSTANCE.m4124getEvenOddRgk1Os() : PathFillType.INSTANCE.m4125getNonZeroRgk1Os();
        Iterator<T> it = data.getAllPaths().iterator();
        while (it.hasNext()) {
            ImageVector.Builder.m4533addPathoIyEayM$default(builder, new PathParser().parsePathString((String) it.next()).toNodes(), iM4124getEvenOddRgk1Os, null, solidColor, 0.0f, null, 0.0f, 0.0f, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, 16372, null);
            solidColor = solidColor;
        }
        return builder.build();
    }

    /* JADX INFO: compiled from: McpLogos.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\n\u001a\u00020\u000b¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/mcp/ui/McpLogos$Companion;", "", "<init>", "()V", "ASSET_PATH", "", "json", "Lkotlinx/serialization/json/Json;", "hex", "Lkotlin/text/Regex;", "DefaultTile", "Landroidx/compose/ui/graphics/Color;", "getDefaultTile-0d7_KjU", "()J", "J", "parse", "Lcom/wangzan101/mika/mcp/ui/McpLogos;", "text", "load", "context", "Landroid/content/Context;", "parseColor", "c", "parseColor-vNxB06k", "(Ljava/lang/String;)J", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: getDefaultTile-0d7_KjU, reason: not valid java name */
        public final long m8088getDefaultTile0d7_KjU() {
            return McpLogos.DefaultTile;
        }

        public final McpLogos parse(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            DefaultConstructorMarker defaultConstructorMarker = null;
            try {
                Json json = McpLogos.json;
                json.getSerializersModule();
                Map<String, McpLogoData> logos = ((McpLogosDto) json.decodeFromString(McpLogosDto.INSTANCE.serializer(), text)).getLogos();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, McpLogoData> entry : logos.entrySet()) {
                    McpLogoData value = entry.getValue();
                    if (!value.getAllPaths().isEmpty() && McpLogos.hex.matches(value.getColor()) && (value.getTile() == null || McpLogos.hex.matches(value.getTile()))) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                return new McpLogos(linkedHashMap, defaultConstructorMarker);
            } catch (Exception unused) {
                return new McpLogos(MapsKt.emptyMap(), defaultConstructorMarker);
            }
        }

        public final McpLogos load(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            DefaultConstructorMarker defaultConstructorMarker = null;
            try {
                InputStream inputStreamOpen = context.getAssets().open(McpLogos.ASSET_PATH);
                try {
                    InputStream inputStream = inputStreamOpen;
                    Intrinsics.checkNotNull(inputStream);
                    String str = new String(ByteStreamsKt.readBytes(inputStream), Charsets.UTF_8);
                    CloseableKt.closeFinally(inputStreamOpen, null);
                    return parse(str);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(inputStreamOpen, th);
                        throw th2;
                    }
                }
            } catch (Exception unused) {
                return new McpLogos(MapsKt.emptyMap(), defaultConstructorMarker);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: parseColor-vNxB06k, reason: not valid java name */
        public final long m8087parseColorvNxB06k(String c) {
            return ColorKt.Color(Long.parseLong(StringsKt.removePrefix(c, (CharSequence) "#"), CharsKt.checkRadix(16)) | 4278190080L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$4(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }
}
