package com.wangzan101.mika.browser;

import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.wangzan101.mika.core.cap.web.WebUrlPolicy;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: SiteLooks.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0019J\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b2\u0006\u0010\u0016\u001a\u00020\u000eJ\u000e\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u000eJ\u000e\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000eJ\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u000eJ\u0006\u0010 \u001a\u00020\u0015J\u0014\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0002J\u001c\u0010\"\u001a\u00020\u00152\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/browser/SiteLooks;", "", "dir", "Ljava/io/File;", "clock", "Lkotlin/Function0;", "", "<init>", "(Ljava/io/File;Lkotlin/jvm/functions/Function0;)V", "file", "iconDir", "_entries", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "", "Lcom/wangzan101/mika/browser/SiteLook;", "entries", "Lkotlinx/coroutines/flow/StateFlow;", "getEntries", "()Lkotlinx/coroutines/flow/StateFlow;", "named", "", "host", "name", "rank", "", "iconTargets", "", "iconFile", "iconSaved", OptionalModuleUtils.FACE, "Lcom/wangzan101/mika/browser/SiteFace;", "clear", "load", "save", "map", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SiteLooks {
    private static final String FILE = "browser_sites.json";
    private static final String ICONS = "browser_icons";
    public static final long ICON_REFRESH_MS = 86400000;
    private final MutableStateFlow<Map<String, SiteLook>> _entries;
    private final Function0<Long> clock;
    private final StateFlow<Map<String, SiteLook>> entries;
    private final File file;
    private final File iconDir;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.browser.SiteLooks$1, reason: invalid class name */
    /* JADX INFO: compiled from: SiteLooks.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public SiteLooks(File dir, Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.clock = clock;
        this.file = new File(dir, FILE);
        this.iconDir = new File(dir, ICONS);
        MutableStateFlow<Map<String, SiteLook>> MutableStateFlow = StateFlowKt.MutableStateFlow(load());
        this._entries = MutableStateFlow;
        this.entries = FlowKt.asStateFlow(MutableStateFlow);
    }

    public /* synthetic */ SiteLooks(File file, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i & 2) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    public final StateFlow<Map<String, SiteLook>> getEntries() {
        return this.entries;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x006f A[Catch: all -> 0x00a7, TryCatch #0 {, blocks: (B:3:0x0001, B:11:0x0025, B:12:0x0038, B:14:0x003e, B:16:0x0046, B:17:0x0049, B:19:0x0056, B:23:0x0060, B:26:0x0067, B:29:0x006f, B:31:0x0075, B:33:0x007b, B:35:0x0081, B:37:0x0087, B:39:0x0094, B:41:0x00a0), top: B:47:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:33:0x007b A[Catch: all -> 0x00a7, TryCatch #0 {, blocks: (B:3:0x0001, B:11:0x0025, B:12:0x0038, B:14:0x003e, B:16:0x0046, B:17:0x0049, B:19:0x0056, B:23:0x0060, B:26:0x0067, B:29:0x006f, B:31:0x0075, B:33:0x007b, B:35:0x0081, B:37:0x0087, B:39:0x0094, B:41:0x00a0), top: B:47:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0081 A[Catch: all -> 0x00a7, TryCatch #0 {, blocks: (B:3:0x0001, B:11:0x0025, B:12:0x0038, B:14:0x003e, B:16:0x0046, B:17:0x0049, B:19:0x0056, B:23:0x0060, B:26:0x0067, B:29:0x006f, B:31:0x0075, B:33:0x007b, B:35:0x0081, B:37:0x0087, B:39:0x0094, B:41:0x00a0), top: B:47:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092 A[SYNTHETIC] */
    public final synchronized void named(String host, String name, int rank) {
        String name2;
        Long iconAtMs;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(name, "name");
        String string = StringsKt.trim((CharSequence) name).toString();
        if (string.length() <= 0) {
            string = null;
        }
        if (string == null) {
            return;
        }
        Map<String, SiteLook> value = this._entries.getValue();
        int i = 0;
        for (Object obj : INSTANCE.keys(host)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            SiteLook siteLook = value.get(str);
            if ((siteLook != null ? siteLook.getName() : null) == null) {
                if (siteLook != null) {
                    name2 = siteLook.getName();
                } else {
                    name2 = null;
                }
                if (!Intrinsics.areEqual(name2, string)) {
                    Map<String, SiteLook> map = value;
                    if (siteLook != null) {
                        iconAtMs = siteLook.getIconAtMs();
                    } else {
                        iconAtMs = null;
                    }
                    value = MapsKt.plus(map, TuplesKt.to(str, new SiteLook(string, rank, iconAtMs)));
                }
            } else if (i == 0) {
                if (rank >= siteLook.getRank()) {
                    if (siteLook != null) {
                        name2 = siteLook.getName();
                    } else {
                        name2 = null;
                    }
                    if (!Intrinsics.areEqual(name2, string)) {
                        Map<String, SiteLook> map2 = value;
                        if (siteLook != null) {
                            iconAtMs = siteLook.getIconAtMs();
                        } else {
                            iconAtMs = null;
                        }
                        value = MapsKt.plus(map2, TuplesKt.to(str, new SiteLook(string, rank, iconAtMs)));
                    }
                }
            } else if (rank > siteLook.getRank()) {
                if (siteLook != null) {
                    name2 = siteLook.getName();
                } else {
                    name2 = null;
                }
                if (!Intrinsics.areEqual(name2, string)) {
                    Map<String, SiteLook> map3 = value;
                    if (siteLook != null) {
                        iconAtMs = siteLook.getIconAtMs();
                    } else {
                        iconAtMs = null;
                    }
                    value = MapsKt.plus(map3, TuplesKt.to(str, new SiteLook(string, rank, iconAtMs)));
                }
            }
            i = i2;
        }
        if (!Intrinsics.areEqual(value, this._entries.getValue())) {
            save(value);
        }
    }

    public final synchronized List<String> iconTargets(String host) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(host, "host");
        List<String> listKeys = INSTANCE.keys(host);
        arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listKeys) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SiteLook siteLook = this._entries.getValue().get((String) obj);
            Long iconAtMs = siteLook != null ? siteLook.getIconAtMs() : null;
            if (iconAtMs == null || (i == 0 && this.clock.invoke().longValue() - iconAtMs.longValue() >= 86400000)) {
                arrayList.add(obj);
            }
            i = i2;
        }
        return arrayList;
    }

    public final File iconFile(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        File file = this.iconDir;
        String lowerCase = host.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return new File(file, lowerCase + ".png");
    }

    public final synchronized void iconSaved(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        String lowerCase = host.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        SiteLook siteLook = this._entries.getValue().get(lowerCase);
        save(MapsKt.plus(this._entries.getValue(), TuplesKt.to(lowerCase, new SiteLook(siteLook != null ? siteLook.getName() : null, siteLook != null ? siteLook.getRank() : 0, this.clock.invoke()))));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.browser.SiteLooks$face$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SiteLooks.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class C08021 extends FunctionReferenceImpl implements Function1<String, File> {
        C08021(Object obj) {
            super(1, obj, SiteLooks.class, "iconFile", "iconFile(Ljava/lang/String;)Ljava/io/File;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final File invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((SiteLooks) this.receiver).iconFile(p0);
        }
    }

    public final SiteFace face(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return INSTANCE.faceOf(host, this._entries.getValue(), new C08021(this));
    }

    public final synchronized void clear() {
        File[] fileArrListFiles = this.iconDir.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                file.delete();
            }
        }
        save(MapsKt.emptyMap());
    }

    /* JADX WARN: Code duplicated, block: B:45:0x009c  */
    private final Map<String, SiteLook> load() {
        String content;
        Pair pair;
        Integer intOrNull;
        if (!this.file.isFile()) {
            return MapsKt.emptyMap();
        }
        try {
            Map<String, SiteLook> map = null;
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(FilesKt.readText$default(this.file, null, 1, null));
            JsonObject jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
            if (jsonObject != null) {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                    String key = entry.getKey();
                    JsonElement value = entry.getValue();
                    JsonObject jsonObject2 = value instanceof JsonObject ? (JsonObject) value : null;
                    if (jsonObject2 == null) {
                        pair = null;
                    } else {
                        Object obj = jsonObject2.get((Object) "rank");
                        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                        int i = 0;
                        int iIntValue = (jsonPrimitive == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive)) == null) ? 0 : intOrNull.intValue();
                        Object obj2 = jsonObject2.get((Object) "name");
                        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                        if (jsonPrimitive2 == null) {
                            content = null;
                        } else {
                            if (!jsonPrimitive2.getIsString()) {
                                jsonPrimitive2 = null;
                            }
                            if (jsonPrimitive2 == null || (content = jsonPrimitive2.getContent()) == null || iIntValue < 2) {
                                content = null;
                            }
                        }
                        if (content != null) {
                            i = iIntValue;
                        }
                        Object obj3 = jsonObject2.get((Object) "iconAt");
                        JsonPrimitive jsonPrimitive3 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                        pair = TuplesKt.to(key, new SiteLook(content, i, jsonPrimitive3 != null ? JsonElementKt.getLongOrNull(jsonPrimitive3) : null));
                    }
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                map = MapsKt.toMap(arrayList);
            }
            return map == null ? MapsKt.emptyMap() : map;
        } catch (SerializationException unused) {
            return MapsKt.emptyMap();
        }
    }

    private final void save(Map<String, SiteLook> map) {
        this._entries.setValue(map);
        File parentFile = this.file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            SiteLook siteLook = (SiteLook) entry.getValue();
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            String name = siteLook.getName();
            if (name != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "name", name);
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "rank", Integer.valueOf(siteLook.getRank()));
            Long iconAtMs = siteLook.getIconAtMs();
            if (iconAtMs != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "iconAt", Long.valueOf(iconAtMs.longValue()));
            }
            linkedHashMap.put(key, jsonObjectBuilder.build());
        }
        String string = new JsonObject(linkedHashMap).toString();
        File file = new File(this.file.getParentFile(), "browser_sites.json.tmp");
        FilesKt.writeText$default(file, string, null, 2, null);
        if (file.renameTo(this.file)) {
            return;
        }
        FilesKt.writeText$default(this.file, string, null, 2, null);
        file.delete();
    }

    /* JADX INFO: compiled from: SiteLooks.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\u000b\u001a\u00020\u0005J8\u0010\f\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00052\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u000f2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/browser/SiteLooks$Companion;", "", "<init>", "()V", "FILE", "", "ICONS", "ICON_REFRESH_MS", "", "keys", "", "host", "faceOf", "Lcom/wangzan101/mika/browser/SiteFace;", "looks", "", "Lcom/wangzan101/mika/browser/SiteLook;", "iconFile", "Lkotlin/Function1;", "Ljava/io/File;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> keys(String host) {
            Intrinsics.checkNotNullParameter(host, "host");
            String lowerCase = StringsKt.trim((CharSequence) host).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String strRemovePrefix = StringsKt.removePrefix(lowerCase, (CharSequence) "www.");
            if (strRemovePrefix.length() == 0) {
                return CollectionsKt.emptyList();
            }
            String strRegistrable = WebUrlPolicy.INSTANCE.registrable(strRemovePrefix);
            return (strRegistrable == null || Intrinsics.areEqual(strRegistrable, strRemovePrefix)) ? CollectionsKt.listOf(strRemovePrefix) : CollectionsKt.listOf((Object[]) new String[]{strRemovePrefix, strRegistrable});
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00b5  */
        public final SiteFace faceOf(String host, Map<String, SiteLook> looks, Function1<? super String, ? extends File> iconFile) {
            String strFallback;
            Object next;
            long jLongValue;
            SiteLook siteLook;
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(looks, "looks");
            Intrinsics.checkNotNullParameter(iconFile, "iconFile");
            List<String> listKeys = keys(host);
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listKeys.iterator();
            while (it.hasNext()) {
                SiteLook siteLook2 = looks.get((String) it.next());
                if (siteLook2 != null) {
                    arrayList.add(siteLook2);
                }
            }
            Iterator it2 = arrayList.iterator();
            do {
                if (!it2.hasNext()) {
                    strFallback = null;
                    break;
                }
                strFallback = ((SiteLook) it2.next()).getName();
            } while (strFallback == null);
            if (strFallback == null) {
                strFallback = SiteNames.INSTANCE.fallback(host);
            }
            String str = strFallback;
            Iterator<T> it3 = keys(host).iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
                siteLook = looks.get((String) next);
            } while ((siteLook != null ? siteLook.getIconAtMs() : null) == null);
            String str2 = (String) next;
            String strInitial = SiteNames.INSTANCE.initial(str);
            long jColor = SiteTiles.INSTANCE.color(host);
            File fileInvoke = str2 != null ? iconFile.invoke(str2) : null;
            if (str2 == null) {
                jLongValue = 0;
            } else {
                SiteLook siteLook3 = looks.get(str2);
                Long iconAtMs = siteLook3 != null ? siteLook3.getIconAtMs() : null;
                if (iconAtMs != null) {
                    jLongValue = iconAtMs.longValue();
                } else {
                    jLongValue = 0;
                }
            }
            return new SiteFace(host, str, strInitial, jColor, fileInvoke, jLongValue);
        }
    }
}
