package com.wangzan101.mika.chat.ui;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: IdeaLibrary.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ!\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00102\u0006\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u0011JI\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00130\t0\t\"\u0004\b\u0000\u0010\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00130\t2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u0002H\u0013\u0012\u0004\u0012\u00020\u00050\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0000¢\u0006\u0002\b\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/chat/ui/IdeaLibrary;", "", "<init>", "()V", "ASSET_PATH", "", "cached", "Lorg/json/JSONObject;", "load", "", "Lcom/wangzan101/mika/chat/ui/IdeaLibrary$Entry;", "context", "Landroid/content/Context;", "locale", "Ljava/util/Locale;", "setFor", "Lkotlin/Pair;", "setFor$app_release", "arrange", ExifInterface.GPS_DIRECTION_TRUE, "items", "scene", "Lkotlin/Function1;", "random", "Lkotlin/random/Random;", "arrange$app_release", "Entry", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IdeaLibrary {
    private static final String ASSET_PATH = "chat/empty_ideas.json";
    private static volatile JSONObject cached;
    public static final IdeaLibrary INSTANCE = new IdeaLibrary();
    public static final int $stable = 8;

    private IdeaLibrary() {
    }

    /* JADX INFO: compiled from: IdeaLibrary.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/chat/ui/IdeaLibrary$Entry;", "", "scene", "", "packages", "", "text", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getScene", "()Ljava/lang/String;", "getPackages", "()Ljava/util/List;", "getText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Entry {
        public static final int $stable = 8;
        private final List<String> packages;
        private final String scene;
        private final String text;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Entry copy$default(Entry entry, String str, List list, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = entry.scene;
            }
            if ((i & 2) != 0) {
                list = entry.packages;
            }
            if ((i & 4) != 0) {
                str2 = entry.text;
            }
            return entry.copy(str, list, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getScene() {
            return this.scene;
        }

        public final List<String> component2() {
            return this.packages;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final Entry copy(String scene, List<String> packages, String text) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(packages, "packages");
            Intrinsics.checkNotNullParameter(text, "text");
            return new Entry(scene, packages, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(this.scene, entry.scene) && Intrinsics.areEqual(this.packages, entry.packages) && Intrinsics.areEqual(this.text, entry.text);
        }

        public int hashCode() {
            return (((this.scene.hashCode() * 31) + this.packages.hashCode()) * 31) + this.text.hashCode();
        }

        public String toString() {
            return "Entry(scene=" + this.scene + ", packages=" + this.packages + ", text=" + this.text + ")";
        }

        public Entry(String scene, List<String> packages, String text) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(packages, "packages");
            Intrinsics.checkNotNullParameter(text, "text");
            this.scene = scene;
            this.packages = packages;
            this.text = text;
        }

        public final List<String> getPackages() {
            return this.packages;
        }

        public final String getScene() {
            return this.scene;
        }

        public final String getText() {
            return this.text;
        }
    }

    public final List<Entry> load(Context context, Locale locale) {
        Object objM9749constructorimpl;
        Entry entry;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(locale, "locale");
        try {
            Result.Companion companion = Result.INSTANCE;
            IdeaLibrary ideaLibrary = this;
            JSONObject jSONObject = cached;
            if (jSONObject == null) {
                InputStream inputStreamOpen = context.getAssets().open(ASSET_PATH);
                try {
                    InputStream inputStream = inputStreamOpen;
                    Intrinsics.checkNotNull(inputStream);
                    String str = new String(ByteStreamsKt.readBytes(inputStream), Charsets.UTF_8);
                    CloseableKt.closeFinally(inputStreamOpen, null);
                    jSONObject = new JSONObject(str);
                    cached = jSONObject;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(inputStreamOpen, th);
                        throw th2;
                    }
                }
            }
            Pair<String, String> for$app_release = setFor$app_release(locale);
            String strComponent1 = for$app_release.component1();
            String strComponent2 = for$app_release.component2();
            JSONArray jSONArray = jSONObject.getJSONArray(strComponent1);
            IntRange intRangeUntil = RangesKt.until(0, jSONArray.length());
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(((IntIterator) it).nextInt());
                JSONObject jSONObject3 = jSONObject2.getJSONObject("text");
                String strOptString = jSONObject3.optString(strComponent2);
                if (strOptString.length() == 0) {
                    strOptString = jSONObject3.optString(Intrinsics.areEqual(strComponent1, "zh") ? "zh-Hans" : "en");
                }
                String str2 = strOptString;
                JSONArray jSONArray2 = jSONObject2.getJSONArray("packages");
                IntRange intRangeUntil2 = RangesKt.until(0, jSONArray2.length());
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil2, 10));
                Iterator<Integer> it2 = intRangeUntil2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(jSONArray2.getString(((IntIterator) it2).nextInt()));
                }
                ArrayList arrayList3 = arrayList2;
                Intrinsics.checkNotNull(str2);
                if (str2.length() <= 0) {
                    str2 = null;
                }
                if (str2 != null) {
                    String string = jSONObject2.getString("scene");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    entry = new Entry(string, arrayList3, str2);
                } else {
                    entry = null;
                }
                if (entry != null) {
                    arrayList.add(entry);
                }
            }
            objM9749constructorimpl = Result.m9749constructorimpl(arrayList);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th3));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = listEmptyList;
        }
        return (List) objM9749constructorimpl;
    }

    public final Pair<String, String> setFor$app_release(Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        String language = locale.getLanguage();
        if (Intrinsics.areEqual(language, "in")) {
            language = "id";
        }
        if (Intrinsics.areEqual(language, "zh")) {
            boolean z = true;
            if (!Intrinsics.areEqual(locale.getScript(), "Hant")) {
                String script = locale.getScript();
                Intrinsics.checkNotNullExpressionValue(script, "getScript(...)");
                if (script.length() != 0 || !SetsKt.setOf((Object[]) new String[]{"TW", "HK", "MO"}).contains(locale.getCountry())) {
                    z = false;
                }
            }
            return TuplesKt.to("zh", z ? "zh-Hant" : "zh-Hans");
        }
        return TuplesKt.to(VoiceVendors.REGION_INTL, language);
    }

    public final <T> List<List<T>> arrange$app_release(List<? extends T> items, Function1<? super T, String> scene, Random random) {
        int i;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(random, "random");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t : items) {
            String strInvoke = scene.invoke(t);
            Object obj = linkedHashMap.get(strInvoke);
            if (obj == null) {
                obj = (List) new ArrayList();
                linkedHashMap.put(strInvoke, obj);
            }
            ((List) obj).add(t);
        }
        Collection collectionValues = linkedHashMap.values();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collectionValues, 10));
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(CollectionsKt.toMutableList((Collection) CollectionsKt.shuffled((List) it.next(), random)));
        }
        List listShuffled = CollectionsKt.shuffled(arrayList, random);
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        loop2: while (true) {
            List<List> list = listShuffled;
            i = 0;
            if ((list instanceof Collection) && list.isEmpty()) {
                break;
            }
            Iterator<T> it2 = list.iterator();
            do {
                if (!it2.hasNext()) {
                    break loop2;
                }
            } while (((List) it2.next()).isEmpty());
            for (List list2 : list) {
                if (!list2.isEmpty()) {
                    listCreateListBuilder.add(list2.remove(0));
                }
            }
        }
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        List[] listArr = new List[2];
        List list3 = listBuild;
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        for (T t2 : list3) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (i2 % 2 == 0) {
                arrayList2.add(t2);
            }
            i2 = i3;
        }
        listArr[0] = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        for (T t3 : list3) {
            int i4 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (i % 2 == 1) {
                arrayList3.add(t3);
            }
            i = i4;
        }
        listArr[1] = arrayList3;
        List listListOf = CollectionsKt.listOf((Object[]) listArr);
        ArrayList arrayList4 = new ArrayList();
        for (T t4 : listListOf) {
            if (!((List) t4).isEmpty()) {
                arrayList4.add(t4);
            }
        }
        return arrayList4;
    }
}
