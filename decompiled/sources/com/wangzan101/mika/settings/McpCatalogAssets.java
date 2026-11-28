package com.wangzan101.mika.settings;

import android.content.Context;
import com.wangzan101.mika.core.cap.mcp.McpCatalog;
import com.wangzan101.mika.core.cap.mcp.McpCatalogParser;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;

/* JADX INFO: compiled from: McpCatalogAssets.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/settings/McpCatalogAssets;", "", "<init>", "()V", "ASSET_PATH", "", "REQUIRED_LOCALES", "", "getREQUIRED_LOCALES", "()Ljava/util/List;", "load", "Lcom/wangzan101/mika/core/cap/mcp/McpCatalog;", "context", "Landroid/content/Context;", "parse", "text", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpCatalogAssets {
    public static final String ASSET_PATH = "mcp/catalog.json";
    public static final McpCatalogAssets INSTANCE = new McpCatalogAssets();
    private static final List<String> REQUIRED_LOCALES = CollectionsKt.listOf((Object[]) new String[]{"en", "zh", "zh-Hant", ArchiveStreamFactory.AR, "fa", "ja", "ko", "es", "pt", "ru", "id", "tr"});
    public static final int $stable = 8;

    private McpCatalogAssets() {
    }

    public final List<String> getREQUIRED_LOCALES() {
        return REQUIRED_LOCALES;
    }

    public final McpCatalog load(Context context) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        InputStream inputStreamOpen = context.getAssets().open(ASSET_PATH);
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
    }

    public final McpCatalog parse(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return McpCatalogParser.INSTANCE.parseLenient(text);
    }
}
