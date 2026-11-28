package com.wangzan101.mika.ui.viewer;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ViewerKind.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/ui/viewer/ViewerKinds;", "", "<init>", "()V", "images", "", "", "texts", "imageMimes", "textMimes", "of", "Lcom/wangzan101/mika/ui/viewer/ViewerKind;", "mime", "name", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ViewerKinds {
    public static final int $stable;
    public static final ViewerKinds INSTANCE = new ViewerKinds();
    private static final Set<String> imageMimes;
    private static final Set<String> images;
    private static final Set<String> textMimes;
    private static final Set<String> texts;

    private ViewerKinds() {
    }

    static {
        Set<String> of = SetsKt.setOf((Object[]) new String[]{"png", "jpg", "jpeg", "webp", "gif", "bmp", "heic", "heif"});
        images = of;
        texts = SetsKt.setOf((Object[]) new String[]{"txt", "text", "log", "csv", "tsv", "json", "jsonl", "ndjson", "xml", "yaml", "yml", "toml", "ini", "conf", "cfg", "properties", "env", "kt", "kts", "java", "py", "js", "mjs", "ts", "tsx", "jsx", "sh", "bash", "zsh", "c", "h", "cpp", "hpp", "cc", "go", "rs", "rb", "php", "swift", "sql", "css", "scss", "gradle", "diff", "patch", "srt", "vtt"});
        Set<String> set = of;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        for (String str : set) {
            arrayList.add(Intrinsics.areEqual(str, "jpg") ? "image/jpeg" : "image/" + str);
        }
        imageMimes = SetsKt.plus((Set<? extends String>) CollectionsKt.toSet(arrayList), "image/x-ms-bmp");
        textMimes = SetsKt.setOf((Object[]) new String[]{"application/json", "application/xml", "application/javascript", "application/x-javascript", "application/x-yaml", "application/yaml", "application/x-sh", "application/toml", "application/sql"});
        $stable = 8;
    }

    public final ViewerKind of(String mime, String name) {
        String lowerCase;
        String strSubstringBefore$default;
        String string;
        Intrinsics.checkNotNullParameter(name, "name");
        if (mime == null || (strSubstringBefore$default = StringsKt.substringBefore$default(mime, ';', (String) null, 2, (Object) null)) == null || (string = StringsKt.trim((CharSequence) strSubstringBefore$default).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (lowerCase == null) {
            lowerCase = "";
        }
        if (Intrinsics.areEqual(lowerCase, "text/html") || Intrinsics.areEqual(lowerCase, "application/xhtml+xml")) {
            return ViewerKind.Html;
        }
        if (Intrinsics.areEqual(lowerCase, "text/markdown") || Intrinsics.areEqual(lowerCase, "text/x-markdown")) {
            return ViewerKind.Markdown;
        }
        if (Intrinsics.areEqual(lowerCase, "application/pdf")) {
            return ViewerKind.Pdf;
        }
        if (imageMimes.contains(lowerCase)) {
            return ViewerKind.Image;
        }
        String lowerCase2 = StringsKt.substringAfterLast(name, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        if (Intrinsics.areEqual(lowerCase2, "html") || Intrinsics.areEqual(lowerCase2, "htm") || Intrinsics.areEqual(lowerCase2, "xhtml")) {
            return ViewerKind.Html;
        }
        if (Intrinsics.areEqual(lowerCase2, "md") || Intrinsics.areEqual(lowerCase2, "markdown")) {
            return ViewerKind.Markdown;
        }
        if (Intrinsics.areEqual(lowerCase2, "pdf")) {
            return ViewerKind.Pdf;
        }
        if (images.contains(lowerCase2)) {
            return ViewerKind.Image;
        }
        if (texts.contains(lowerCase2)) {
            return ViewerKind.Text;
        }
        if (StringsKt.startsWith$default(lowerCase, "image/", false, 2, (Object) null)) {
            return null;
        }
        if (StringsKt.startsWith$default(lowerCase, "text/", false, 2, (Object) null) || textMimes.contains(lowerCase) || StringsKt.endsWith$default(lowerCase, "+json", false, 2, (Object) null) || StringsKt.endsWith$default(lowerCase, "+xml", false, 2, (Object) null)) {
            return ViewerKind.Text;
        }
        return null;
    }
}
