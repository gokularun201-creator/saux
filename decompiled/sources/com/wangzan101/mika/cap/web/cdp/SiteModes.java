package com.wangzan101.mika.cap.web.cdp;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: SiteModes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\tJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\fJ\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u0011J\b\u0010\u0012\u001a\u00020\u000fH\u0002R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/cap/web/cdp/SiteModes;", "", "dir", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "file", "mobile", "Ljava/util/LinkedHashSet;", "", "Lkotlin/collections/LinkedHashSet;", "isMobile", "", "host", "set", "", "mobileSites", "", "save", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SiteModes {

    @Deprecated
    public static final String FILE = "site_modes.json";
    private final File file;
    private final LinkedHashSet<String> mobile;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public SiteModes(File dir) {
        String contentOrNull;
        String strKey;
        Intrinsics.checkNotNullParameter(dir, "dir");
        this.file = new File(dir, FILE);
        this.mobile = new LinkedHashSet<>();
        try {
            Result.Companion companion = Result.INSTANCE;
            SiteModes siteModes = this;
            if (this.file.isFile()) {
                JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(FilesKt.readText$default(this.file, null, 1, null));
                JsonArray jsonArray = toJsonElement instanceof JsonArray ? (JsonArray) toJsonElement : null;
                if (jsonArray != null) {
                    for (JsonElement jsonElement : jsonArray) {
                        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                        if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null && (strKey = Companion.key(contentOrNull)) != null) {
                            this.mobile.add(strKey);
                        }
                    }
                }
            }
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final synchronized boolean isMobile(String host) {
        if (host != null) {
            String strKey = Companion.key(host);
            if (strKey != null) {
                while (!this.mobile.contains(strKey)) {
                    int iIndexOf$default = StringsKt.indexOf$default((CharSequence) strKey, '.', 0, false, 6, (Object) null);
                    if (iIndexOf$default < 0) {
                        return false;
                    }
                    strKey = strKey.substring(iIndexOf$default + 1);
                    Intrinsics.checkNotNullExpressionValue(strKey, "substring(...)");
                }
                return true;
            }
        }
        return false;
    }

    public final synchronized void set(String host, boolean mobile) {
        Intrinsics.checkNotNullParameter(host, "host");
        final String strKey = Companion.key(host);
        if (strKey == null) {
            return;
        }
        if (mobile) {
            this.mobile.add(strKey);
        } else {
            CollectionsKt.removeAll(this.mobile, new Function1() { // from class: com.wangzan101.mika.cap.web.cdp.SiteModes$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SiteModes.set$lambda$4(strKey, (String) obj));
                }
            });
        }
        save();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean set$lambda$4(String str, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(str, it) || StringsKt.endsWith$default(str, new StringBuilder(".").append(it).toString(), false, 2, (Object) null);
    }

    public final synchronized List<String> mobileSites() {
        return CollectionsKt.toList(this.mobile);
    }

    private final void save() {
        try {
            Result.Companion companion = Result.INSTANCE;
            SiteModes siteModes = this;
            File parentFile = this.file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            File file = new File(this.file.getPath() + ".tmp");
            LinkedHashSet<String> linkedHashSet = this.mobile;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(linkedHashSet, 10));
            Iterator<T> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                arrayList.add(JsonElementKt.JsonPrimitive((String) it.next()));
            }
            FilesKt.writeText$default(file, new JsonArray(arrayList).toString(), null, 2, null);
            if (!file.renameTo(this.file)) {
                FilesKt.writeText$default(this.file, FilesKt.readText$default(file, null, 1, null), null, 2, null);
                file.delete();
            }
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: compiled from: SiteModes.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/web/cdp/SiteModes$Companion;", "", "<init>", "()V", "FILE", "", "key", "host", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String key(String host) {
            Intrinsics.checkNotNullParameter(host, "host");
            String lowerCase = StringsKt.trimEnd(StringsKt.trim((CharSequence) host).toString(), '.').toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String strRemovePrefix = StringsKt.removePrefix(lowerCase, (CharSequence) "www.");
            String str = strRemovePrefix;
            if (str.length() <= 0 || StringsKt.contains$default((CharSequence) str, ' ', false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, IOUtils.DIR_SEPARATOR_UNIX, false, 2, (Object) null)) {
                return null;
            }
            return strRemovePrefix;
        }
    }
}
