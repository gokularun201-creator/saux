package com.wangzan101.mika.browser;

import com.wangzan101.mika.cap.web.SiteEntry;
import com.wangzan101.mika.core.cap.web.WebUrlPolicy;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Favorites.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0013\u001a\u00020\tH\u0002J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\tH\u0002R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/browser/BrowserFavorites;", "", "dir", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "file", "_edits", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/browser/FavoriteEdits;", "edits", "Lkotlinx/coroutines/flow/StateFlow;", "getEdits", "()Lkotlinx/coroutines/flow/StateFlow;", "add", "", "host", "", "remove", "load", "save", "e", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BrowserFavorites {
    private static final String FILE = "browser_favorites.json";
    public static final int LIMIT = 11;
    private final MutableStateFlow<FavoriteEdits> _edits;
    private final StateFlow<FavoriteEdits> edits;
    private final File file;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public BrowserFavorites(File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        this.file = new File(dir, FILE);
        MutableStateFlow<FavoriteEdits> MutableStateFlow = StateFlowKt.MutableStateFlow(load());
        this._edits = MutableStateFlow;
        this.edits = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow<FavoriteEdits> getEdits() {
        return this.edits;
    }

    public final synchronized void add(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        Companion companion = INSTANCE;
        String strNorm = companion.norm(host);
        if (strNorm == null) {
            return;
        }
        String strSiteKey = companion.siteKey(strNorm);
        FavoriteEdits value = this._edits.getValue();
        List<String> pinned = value.getPinned();
        ArrayList arrayList = new ArrayList();
        for (Object obj : pinned) {
            if (!Intrinsics.areEqual(INSTANCE.siteKey((String) obj), strSiteKey)) {
                arrayList.add(obj);
            }
        }
        save(new FavoriteEdits(CollectionsKt.plus((Collection<? extends String>) arrayList, strNorm), SetsKt.minus(value.getHidden(), strSiteKey)));
    }

    public final synchronized void remove(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        Companion companion = INSTANCE;
        String strNorm = companion.norm(host);
        if (strNorm == null) {
            return;
        }
        String strSiteKey = companion.siteKey(strNorm);
        FavoriteEdits value = this._edits.getValue();
        List<String> pinned = value.getPinned();
        ArrayList arrayList = new ArrayList();
        for (Object obj : pinned) {
            if (!Intrinsics.areEqual(INSTANCE.siteKey((String) obj), strSiteKey)) {
                arrayList.add(obj);
            }
        }
        save(new FavoriteEdits(arrayList, SetsKt.plus(value.getHidden(), strSiteKey)));
    }

    private final FavoriteEdits load() {
        if (!this.file.isFile()) {
            return new FavoriteEdits(null, null, 3, null);
        }
        try {
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(FilesKt.readText$default(this.file, null, 1, null));
            JsonObject jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
            return jsonObject == null ? new FavoriteEdits(null, null, 3, null) : new FavoriteEdits(CollectionsKt.distinct(load$list(jsonObject, "pinned")), CollectionsKt.toSet(load$list(jsonObject, "hidden")));
        } catch (SerializationException unused) {
            return new FavoriteEdits(null, null, 3, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    private static final List<String> load$list(JsonObject jsonObject, String str) {
        String strNorm;
        String content;
        Object obj = jsonObject.get((Object) str);
        Iterable<JsonElement> iterableEmptyList = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (iterableEmptyList == null) {
            iterableEmptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : iterableEmptyList) {
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive == null) {
                strNorm = null;
            } else {
                if (!jsonPrimitive.getIsString()) {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null) {
                    strNorm = null;
                } else {
                    strNorm = INSTANCE.norm(content);
                }
            }
            if (strNorm != null) {
                arrayList.add(strNorm);
            }
        }
        return arrayList;
    }

    private final void save(FavoriteEdits e) {
        this._edits.setValue(e);
        File parentFile = this.file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        List<String> pinned = e.getPinned();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(pinned, 10));
        Iterator<T> it = pinned.iterator();
        while (it.hasNext()) {
            arrayList.add(JsonElementKt.JsonPrimitive((String) it.next()));
        }
        jsonObjectBuilder.put("pinned", new JsonArray(arrayList));
        List listSorted = CollectionsKt.sorted(e.getHidden());
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSorted, 10));
        Iterator it2 = listSorted.iterator();
        while (it2.hasNext()) {
            arrayList2.add(JsonElementKt.JsonPrimitive((String) it2.next()));
        }
        jsonObjectBuilder.put("hidden", new JsonArray(arrayList2));
        String string = jsonObjectBuilder.build().toString();
        File file = new File(this.file.getParentFile(), "browser_favorites.json.tmp");
        FilesKt.writeText$default(file, string, null, 2, null);
        if (file.renameTo(this.file)) {
            return;
        }
        FilesKt.writeText$default(this.file, string, null, 2, null);
        file.delete();
    }

    /* JADX INFO: compiled from: Favorites.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007J,\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\b\b\u0002\u0010\u0012\u001a\u00020\u0005J\u001c\u0010\u0013\u001a\u00020\u00142\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\u0006\u0010\t\u001a\u00020\u0007J\u001c\u0010\u0015\u001a\u00020\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\t\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/browser/BrowserFavorites$Companion;", "", "<init>", "()V", "LIMIT", "", "FILE", "", "norm", "host", "siteKey", "combine", "", "Lcom/wangzan101/mika/browser/FavoriteSite;", "edits", "Lcom/wangzan101/mika/browser/FavoriteEdits;", "registry", "Lcom/wangzan101/mika/cap/web/SiteEntry;", "limit", "loggedIn", "", "contains", "sites", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String norm(String host) {
            String string = StringsKt.trim((CharSequence) host).toString();
            String str = string;
            if (str.length() == 0) {
                return null;
            }
            WebUrlPolicy webUrlPolicy = WebUrlPolicy.INSTANCE;
            if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "://", false, 2, (Object) null)) {
                string = "https://" + string;
            }
            return webUrlPolicy.host(string);
        }

        public final String siteKey(String host) {
            Intrinsics.checkNotNullParameter(host, "host");
            String strRegistrable = WebUrlPolicy.INSTANCE.registrable(host);
            return strRegistrable == null ? host : strRegistrable;
        }

        public static /* synthetic */ List combine$default(Companion companion, FavoriteEdits favoriteEdits, List list, int i, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                i = 11;
            }
            return companion.combine(favoriteEdits, list, i);
        }

        public final List<FavoriteSite> combine(FavoriteEdits edits, List<SiteEntry> registry, int limit) {
            Intrinsics.checkNotNullParameter(edits, "edits");
            Intrinsics.checkNotNullParameter(registry, "registry");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : registry) {
                String strSiteKey = BrowserFavorites.INSTANCE.siteKey(((SiteEntry) obj).getHost());
                Object obj2 = linkedHashMap.get(strSiteKey);
                if (obj2 == null) {
                    obj2 = (List) new ArrayList();
                    linkedHashMap.put(strSiteKey, obj2);
                }
                ((List) obj2).add(obj);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (String str : edits.getPinned()) {
                String strSiteKey2 = siteKey(str);
                LinkedHashMap linkedHashMap3 = linkedHashMap2;
                if (!linkedHashMap3.containsKey(strSiteKey2)) {
                    linkedHashMap3.put(strSiteKey2, new FavoriteSite(str, combine$loggedIn(linkedHashMap, strSiteKey2)));
                }
            }
            Iterator<SiteEntry> it = registry.iterator();
            while (it.hasNext()) {
                String strSiteKey3 = siteKey(it.next().getHost());
                LinkedHashMap linkedHashMap4 = linkedHashMap2;
                if (!linkedHashMap4.containsKey(strSiteKey3) && !edits.getHidden().contains(strSiteKey3)) {
                    List listEmptyList = (List) linkedHashMap.get(strSiteKey3);
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    Iterator it2 = listEmptyList.iterator();
                    if (!it2.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    Object next = it2.next();
                    if (it2.hasNext()) {
                        int length = ((SiteEntry) next).getHost().length();
                        do {
                            Object next2 = it2.next();
                            int length2 = ((SiteEntry) next2).getHost().length();
                            if (length > length2) {
                                next = next2;
                                length = length2;
                            }
                        } while (it2.hasNext());
                    }
                    linkedHashMap4.put(strSiteKey3, new FavoriteSite(((SiteEntry) next).getHost(), combine$loggedIn(linkedHashMap, strSiteKey3)));
                }
            }
            Collection collectionValues = linkedHashMap2.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            return CollectionsKt.take(collectionValues, limit);
        }

        private static final boolean combine$loggedIn(Map<String, ? extends List<SiteEntry>> map, String str) {
            List<SiteEntry> listEmptyList = map.get(str);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<SiteEntry> list = listEmptyList;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((SiteEntry) it.next()).getLoggedInByUser()) {
                    return true;
                }
            }
            return false;
        }

        public final boolean loggedIn(List<SiteEntry> registry, String host) {
            Intrinsics.checkNotNullParameter(registry, "registry");
            Intrinsics.checkNotNullParameter(host, "host");
            String strSiteKey = siteKey(host);
            List<SiteEntry> list = registry;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            for (SiteEntry siteEntry : list) {
                if (siteEntry.getLoggedInByUser() && Intrinsics.areEqual(BrowserFavorites.INSTANCE.siteKey(siteEntry.getHost()), strSiteKey)) {
                    return true;
                }
            }
            return false;
        }

        public final boolean contains(List<FavoriteSite> sites, String host) {
            Intrinsics.checkNotNullParameter(sites, "sites");
            Intrinsics.checkNotNullParameter(host, "host");
            String strSiteKey = siteKey(host);
            List<FavoriteSite> list = sites;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(BrowserFavorites.INSTANCE.siteKey(((FavoriteSite) it.next()).getHost()), strSiteKey)) {
                    return true;
                }
            }
            return false;
        }
    }
}
