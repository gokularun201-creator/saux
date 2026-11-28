package com.wangzan101.mika.cap.web;

import com.wangzan101.mika.core.cap.web.WebUrlPolicy;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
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

/* JADX INFO: compiled from: SiteRegistry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\n\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\fJ\u0016\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0016\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fJ\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0!J\u000e\u0010\"\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\fJ\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\u0013J\u000e\u0010$\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\fJ\u0006\u0010%\u001a\u00020\u0019J\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00020\r0\u0013H\u0002J\b\u0010'\u001a\u00020\u0019H\u0002J\b\u0010(\u001a\u00020\u0019H\u0002J\b\u0010)\u001a\u00020\u0019H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00130\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006+"}, d2 = {"Lcom/wangzan101/mika/cap/web/SiteRegistry;", "", "dir", "Ljava/io/File;", "clock", "Lkotlin/Function0;", "", "<init>", "(Ljava/io/File;Lkotlin/jvm/functions/Function0;)V", "file", "sites", "Ljava/util/LinkedHashMap;", "", "Lcom/wangzan101/mika/cap/web/SiteEntry;", "Lkotlin/collections/LinkedHashMap;", "corrupt", "", "_entries", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "entries", "Lkotlinx/coroutines/flow/StateFlow;", "getEntries", "()Lkotlinx/coroutines/flow/StateFlow;", "visited", "", "host", "loginObserved", "state", "Lcom/wangzan101/mika/cap/web/LoginState;", "challenged", "kind", "challengedSites", "", "markLoggedIn", "list", "remove", "clear", "sorted", "publish", "load", "save", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SiteRegistry {
    public static final long CHALLENGE_REFRESH_MS = 600000;
    public static final long CHALLENGE_TTL_MS = 604800000;
    private static final String FILE = "sites.json";
    private final MutableStateFlow<List<SiteEntry>> _entries;
    private final Function0<Long> clock;
    private boolean corrupt;
    private final File dir;
    private final StateFlow<List<SiteEntry>> entries;
    private final File file;
    private final LinkedHashMap<String, SiteEntry> sites;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Set<String> CHALLENGE_KINDS = SetsKt.setOf((Object[]) new String[]{"captcha", "access_blocked"});

    /* JADX INFO: compiled from: SiteRegistry.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoginState.values().length];
            try {
                iArr[LoginState.SignedIn.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoginState.SignedOut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LoginState.Unknown.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.SiteRegistry$1, reason: invalid class name */
    /* JADX INFO: compiled from: SiteRegistry.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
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

    public SiteRegistry(File dir, Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.dir = dir;
        this.clock = clock;
        this.file = new File(dir, FILE);
        this.sites = new LinkedHashMap<>();
        MutableStateFlow<List<SiteEntry>> MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._entries = MutableStateFlow;
        this.entries = FlowKt.asStateFlow(MutableStateFlow);
        load();
        publish();
    }

    public /* synthetic */ SiteRegistry(File file, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i & 2) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    public final StateFlow<List<SiteEntry>> getEntries() {
        return this.entries;
    }

    public final synchronized void visited(String host) {
        SiteEntry siteEntry;
        Intrinsics.checkNotNullParameter(host, "host");
        String strNormalize = INSTANCE.normalize(host);
        if (strNormalize == null) {
            return;
        }
        LinkedHashMap<String, SiteEntry> linkedHashMap = this.sites;
        LinkedHashMap<String, SiteEntry> linkedHashMap2 = linkedHashMap;
        SiteEntry siteEntry2 = linkedHashMap.get(strNormalize);
        if (siteEntry2 == null || (siteEntry = SiteEntry.copy$default(siteEntry2, null, this.clock.invoke().longValue(), false, null, null, 29, null)) == null) {
            siteEntry = new SiteEntry(strNormalize, this.clock.invoke().longValue(), false, null, null, 24, null);
        }
        linkedHashMap2.put(strNormalize, siteEntry);
        save();
    }

    public final synchronized boolean loginObserved(String host, LoginState state) {
        boolean z;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(state, "state");
        String strNormalize = INSTANCE.normalize(host);
        if (strNormalize == null) {
            return false;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            z = true;
        } else {
            if (i != 2) {
                if (i == 3) {
                    return false;
                }
                throw new NoWhenBranchMatchedException();
            }
            z = false;
        }
        SiteEntry siteEntry = this.sites.get(strNormalize);
        if ((siteEntry != null ? siteEntry.getLoggedInByUser() : false) == z) {
            return false;
        }
        this.sites.put(strNormalize, SiteEntry.copy$default(siteEntry == null ? new SiteEntry(strNormalize, this.clock.invoke().longValue(), false, null, null, 24, null) : siteEntry, null, 0L, z, null, null, 27, null));
        save();
        return true;
    }

    public final synchronized void challenged(String host, String kind) {
        Long challengedAtMs;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(kind, "kind");
        String strNormalize = INSTANCE.normalize(host);
        if (strNormalize == null) {
            return;
        }
        SiteEntry siteEntry = this.sites.get(strNormalize);
        if (Intrinsics.areEqual(siteEntry != null ? siteEntry.getChallenge() : null, kind) && (challengedAtMs = siteEntry.getChallengedAtMs()) != null) {
            if (this.clock.invoke().longValue() - challengedAtMs.longValue() < 600000) {
                return;
            }
        }
        LinkedHashMap<String, SiteEntry> linkedHashMap = this.sites;
        if (siteEntry == null) {
            siteEntry = new SiteEntry(strNormalize, this.clock.invoke().longValue(), false, null, null, 24, null);
        }
        linkedHashMap.put(strNormalize, SiteEntry.copy$default(siteEntry, null, 0L, false, this.clock.invoke(), kind, 7, null));
        save();
    }

    public final synchronized Set<String> challengedSites() {
        ArrayList arrayList;
        long jLongValue = this.clock.invoke().longValue();
        Collection<SiteEntry> collectionValues = this.sites.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionValues) {
            if (((SiteEntry) obj).challenged(jLongValue)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList.add(((SiteEntry) it.next()).getHost());
        }
        return CollectionsKt.toSet(arrayList);
    }

    public final synchronized void markLoggedIn(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        String strNormalize = INSTANCE.normalize(host);
        if (strNormalize == null) {
            return;
        }
        LinkedHashMap<String, SiteEntry> linkedHashMap = this.sites;
        LinkedHashMap<String, SiteEntry> linkedHashMap2 = linkedHashMap;
        SiteEntry siteEntry = linkedHashMap.get(strNormalize);
        if (siteEntry == null) {
            siteEntry = new SiteEntry(strNormalize, this.clock.invoke().longValue(), false, null, null, 24, null);
        }
        linkedHashMap2.put(strNormalize, SiteEntry.copy$default(siteEntry, null, 0L, true, null, null, 27, null));
        save();
    }

    public final synchronized List<SiteEntry> list() {
        return sorted();
    }

    public final synchronized void remove(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        String strNormalize = INSTANCE.normalize(host);
        if (strNormalize == null) {
            return;
        }
        if (this.sites.remove(strNormalize) != null) {
            save();
        }
    }

    public final synchronized void clear() {
        this.sites.clear();
        save();
    }

    private final List<SiteEntry> sorted() {
        Collection<SiteEntry> collectionValues = this.sites.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        final Comparator comparator = new Comparator() { // from class: com.wangzan101.mika.cap.web.SiteRegistry$sorted$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Boolean.valueOf(((SiteEntry) t2).getLoggedInByUser()), Boolean.valueOf(((SiteEntry) t).getLoggedInByUser()));
            }
        };
        return CollectionsKt.sortedWith(collectionValues, new Comparator() { // from class: com.wangzan101.mika.cap.web.SiteRegistry$sorted$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Long.valueOf(((SiteEntry) t2).getLastVisitMs()), Long.valueOf(((SiteEntry) t).getLastVisitMs()));
            }
        });
    }

    private final void publish() {
        this._entries.setValue(sorted());
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e4  */
    private final void load() {
        String content;
        String strNormalize;
        String content2;
        SiteEntry siteEntry;
        Long longOrNull;
        if (this.file.isFile()) {
            ArrayList<SiteEntry> arrayList = null;
            try {
                JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(FilesKt.readText$default(this.file, null, 1, null));
                JsonArray jsonArray = toJsonElement instanceof JsonArray ? (JsonArray) toJsonElement : null;
                if (jsonArray != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (JsonElement jsonElement : jsonArray) {
                        JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                        if (jsonObject == null) {
                            siteEntry = null;
                        } else {
                            Object obj = jsonObject.get((Object) "host");
                            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                            if (jsonPrimitive == null) {
                                siteEntry = null;
                            } else {
                                if (!jsonPrimitive.getIsString()) {
                                    jsonPrimitive = null;
                                }
                                if (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null || (strNormalize = INSTANCE.normalize(content)) == null) {
                                    siteEntry = null;
                                } else {
                                    Object obj2 = jsonObject.get((Object) "lastVisitMs");
                                    JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                                    long jLongValue = (jsonPrimitive2 == null || (longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive2)) == null) ? 0L : longOrNull.longValue();
                                    Object obj3 = jsonObject.get((Object) "loggedIn");
                                    JsonPrimitive jsonPrimitive3 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                                    boolean zAreEqual = jsonPrimitive3 != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive3), (Object) true) : false;
                                    Object obj4 = jsonObject.get((Object) "challengedAt");
                                    JsonPrimitive jsonPrimitive4 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                                    Long longOrNull2 = jsonPrimitive4 != null ? JsonElementKt.getLongOrNull(jsonPrimitive4) : null;
                                    Object obj5 = jsonObject.get((Object) "challenge");
                                    JsonPrimitive jsonPrimitive5 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
                                    if (jsonPrimitive5 == null) {
                                        content2 = null;
                                    } else {
                                        if (!jsonPrimitive5.getIsString()) {
                                            jsonPrimitive5 = null;
                                        }
                                        if (jsonPrimitive5 != null) {
                                            content2 = jsonPrimitive5.getContent();
                                        } else {
                                            content2 = null;
                                        }
                                    }
                                    siteEntry = new SiteEntry(strNormalize, jLongValue, zAreEqual, longOrNull2, content2);
                                }
                            }
                        }
                        if (siteEntry != null) {
                            arrayList2.add(siteEntry);
                        }
                    }
                    arrayList = arrayList2;
                }
            } catch (SerializationException unused) {
            }
            if (arrayList == null) {
                this.corrupt = true;
                return;
            }
            for (SiteEntry siteEntry2 : arrayList) {
                this.sites.put(siteEntry2.getHost(), siteEntry2);
            }
        }
    }

    private final void save() {
        this.dir.mkdirs();
        if (this.corrupt) {
            this.file.renameTo(new File(this.dir, "sites.json.corrupt-" + this.clock.invoke()));
            this.corrupt = false;
        }
        Collection<SiteEntry> collectionValues = this.sites.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Collection<SiteEntry> collection = collectionValues;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
        for (SiteEntry siteEntry : collection) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "host", siteEntry.getHost());
            JsonElementBuildersKt.put(jsonObjectBuilder, "lastVisitMs", Long.valueOf(siteEntry.getLastVisitMs()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "loggedIn", Boolean.valueOf(siteEntry.getLoggedInByUser()));
            Long challengedAtMs = siteEntry.getChallengedAtMs();
            if (challengedAtMs != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "challengedAt", Long.valueOf(challengedAtMs.longValue()));
            }
            String challenge = siteEntry.getChallenge();
            if (challenge != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "challenge", challenge);
            }
            arrayList.add(jsonObjectBuilder.build());
        }
        String string = new JsonArray(arrayList).toString();
        File file = new File(this.dir, "sites.json.tmp");
        FilesKt.writeText$default(file, string, null, 2, null);
        if (!file.renameTo(this.file)) {
            FilesKt.writeText$default(this.file, string, null, 2, null);
            file.delete();
        }
        publish();
    }

    /* JADX INFO: compiled from: SiteRegistry.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/cap/web/SiteRegistry$Companion;", "", "<init>", "()V", "CHALLENGE_TTL_MS", "", "CHALLENGE_REFRESH_MS", "CHALLENGE_KINDS", "", "", "getCHALLENGE_KINDS", "()Ljava/util/Set;", "FILE", "normalize", "raw", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<String> getCHALLENGE_KINDS() {
            return SiteRegistry.CHALLENGE_KINDS;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String normalize(String raw) {
            String string = StringsKt.trim((CharSequence) raw).toString();
            String str = string;
            if (str.length() == 0) {
                return null;
            }
            WebUrlPolicy webUrlPolicy = WebUrlPolicy.INSTANCE;
            if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "://", false, 2, (Object) null)) {
                string = "https://" + string;
            }
            String strHost = webUrlPolicy.host(string);
            if (strHost == null) {
                return null;
            }
            String str2 = strHost;
            for (int i = 0; i < str2.length(); i++) {
                if (CharsKt.isWhitespace(str2.charAt(i))) {
                    return null;
                }
            }
            return strHost;
        }
    }
}
