package com.wangzan101.mika.browser;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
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
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: RecentPages.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017J\u0016\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u001c\u001a\u00020\u0015J\u0010\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J\u0016\u0010\u001f\u001a\u00020\u00152\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/browser/RecentPages;", "", "dir", "Ljava/io/File;", "limit", "", "clock", "Lkotlin/Function0;", "", "<init>", "(Ljava/io/File;ILkotlin/jvm/functions/Function0;)V", "file", "_entries", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/wangzan101/mika/browser/RecentPage;", "entries", "Lkotlinx/coroutines/flow/StateFlow;", "getEntries", "()Lkotlinx/coroutines/flow/StateFlow;", "add", "", ImagesContract.URL, "", TerminalActivity.EXTRA_TITLE, "retitle", "remove", "", "clear", "key", "load", "save", "list", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecentPages {
    private static final String FILE = "browser_recent.json";
    public static final int LIMIT = 500;
    public static final int START_LIMIT = 10;
    private final MutableStateFlow<List<RecentPage>> _entries;
    private final Function0<Long> clock;
    private final StateFlow<List<RecentPage>> entries;
    private final File file;
    private final int limit;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.browser.RecentPages$1, reason: invalid class name */
    /* JADX INFO: compiled from: RecentPages.kt */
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

    public RecentPages(File dir, int i, Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.limit = i;
        this.clock = clock;
        this.file = new File(dir, FILE);
        MutableStateFlow<List<RecentPage>> MutableStateFlow = StateFlowKt.MutableStateFlow(load());
        this._entries = MutableStateFlow;
        this.entries = FlowKt.asStateFlow(MutableStateFlow);
    }

    public /* synthetic */ RecentPages(File file, int i, AnonymousClass1 anonymousClass1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i2 & 2) != 0 ? 500 : i, (i2 & 4) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    public final StateFlow<List<RecentPage>> getEntries() {
        return this.entries;
    }

    public final synchronized void add(String url, String title) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strKey = key(url);
        if (strKey.length() == 0) {
            return;
        }
        String string = StringsKt.trim((CharSequence) url).toString();
        String string2 = title != null ? StringsKt.trim((CharSequence) title).toString() : null;
        if (string2 == null) {
            string2 = "";
        }
        RecentPage recentPage = new RecentPage(string, string2, this.clock.invoke().longValue());
        List<RecentPage> value = this._entries.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            if (!Intrinsics.areEqual(key(((RecentPage) obj).getUrl()), strKey)) {
                arrayList.add(obj);
            }
        }
        save(CollectionsKt.take(CollectionsKt.plus((Collection) CollectionsKt.listOf(recentPage), (Iterable) arrayList), this.limit));
    }

    public final synchronized void retitle(String url, String title) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        String strKey = key(url);
        String string = StringsKt.trim((CharSequence) title).toString();
        if (string.length() != 0) {
            List<RecentPage> value = this._entries.getValue();
            if (!(value instanceof Collection) || !value.isEmpty()) {
                for (RecentPage recentPage : value) {
                    if (Intrinsics.areEqual(key(recentPage.getUrl()), strKey) && !Intrinsics.areEqual(recentPage.getTitle(), string)) {
                        List<RecentPage> value2 = this._entries.getValue();
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value2, 10));
                        for (RecentPage recentPageCopy$default : value2) {
                            if (Intrinsics.areEqual(key(recentPageCopy$default.getUrl()), strKey)) {
                                recentPageCopy$default = RecentPage.copy$default(recentPageCopy$default, null, string, 0L, 5, null);
                            }
                            arrayList.add(recentPageCopy$default);
                        }
                        save(arrayList);
                        return;
                    }
                }
            }
        }
    }

    public final synchronized boolean remove(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strKey = key(url);
        List<RecentPage> value = this._entries.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            if (!Intrinsics.areEqual(key(((RecentPage) obj).getUrl()), strKey)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.size() == this._entries.getValue().size()) {
            return false;
        }
        save(arrayList2);
        return true;
    }

    public final synchronized void clear() {
        save(CollectionsKt.emptyList());
    }

    private final String key(String url) {
        return StringsKt.substringBefore$default(StringsKt.trim((CharSequence) url).toString(), '#', (String) null, 2, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    private final List<RecentPage> load() {
        String content;
        String content2;
        RecentPage recentPage;
        Long longOrNull;
        if (!this.file.isFile()) {
            return CollectionsKt.emptyList();
        }
        try {
            ArrayList arrayListEmptyList = null;
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(FilesKt.readText$default(this.file, null, 1, null));
            JsonArray jsonArray = toJsonElement instanceof JsonArray ? (JsonArray) toJsonElement : null;
            if (jsonArray != null) {
                ArrayList arrayList = new ArrayList();
                for (JsonElement jsonElement : jsonArray) {
                    JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                    if (jsonObject == null) {
                        recentPage = null;
                    } else {
                        Object obj = jsonObject.get((Object) ImagesContract.URL);
                        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                        if (jsonPrimitive == null) {
                            recentPage = null;
                        } else {
                            if (!jsonPrimitive.getIsString()) {
                                jsonPrimitive = null;
                            }
                            if (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null) {
                                recentPage = null;
                            } else {
                                Object obj2 = jsonObject.get((Object) TerminalActivity.EXTRA_TITLE);
                                JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                                if (jsonPrimitive2 == null) {
                                    content2 = null;
                                } else {
                                    if (!jsonPrimitive2.getIsString()) {
                                        jsonPrimitive2 = null;
                                    }
                                    if (jsonPrimitive2 != null) {
                                        content2 = jsonPrimitive2.getContent();
                                    } else {
                                        content2 = null;
                                    }
                                }
                                if (content2 == null) {
                                    content2 = "";
                                }
                                Object obj3 = jsonObject.get((Object) MainScreenWatch.KEY_AT);
                                JsonPrimitive jsonPrimitive3 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                                recentPage = new RecentPage(content, content2, (jsonPrimitive3 == null || (longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive3)) == null) ? 0L : longOrNull.longValue());
                            }
                        }
                    }
                    if (recentPage != null) {
                        arrayList.add(recentPage);
                    }
                }
                arrayListEmptyList = arrayList;
            }
            if (arrayListEmptyList == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            }
            return CollectionsKt.take(arrayListEmptyList, this.limit);
        } catch (SerializationException unused) {
            return CollectionsKt.emptyList();
        }
    }

    private final void save(List<RecentPage> list) {
        this._entries.setValue(list);
        File parentFile = this.file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        List<RecentPage> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (RecentPage recentPage : list2) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, ImagesContract.URL, recentPage.getUrl());
            JsonElementBuildersKt.put(jsonObjectBuilder, TerminalActivity.EXTRA_TITLE, recentPage.getTitle());
            JsonElementBuildersKt.put(jsonObjectBuilder, MainScreenWatch.KEY_AT, Long.valueOf(recentPage.getOpenedAtMs()));
            arrayList.add(jsonObjectBuilder.build());
        }
        String string = new JsonArray(arrayList).toString();
        File file = new File(this.file.getParentFile(), "browser_recent.json.tmp");
        FilesKt.writeText$default(file, string, null, 2, null);
        if (file.renameTo(this.file)) {
            return;
        }
        FilesKt.writeText$default(this.file, string, null, 2, null);
        file.delete();
    }
}
