package com.wangzan101.mika.task;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TaskRecovery.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\tH\u0016J\u001e\u0010\n\u001a\u00020\u000b2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\tH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/task/PrefsMarker;", "Lcom/wangzan101/mika/task/MarkerStore;", "prefs", "Landroid/content/SharedPreferences;", "name", "", "<init>", "(Landroid/content/SharedPreferences;Ljava/lang/String;)V", "load", "", "save", "", "values", "clear", "clearInto", "e", "Landroid/content/SharedPreferences$Editor;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PrefsMarker implements MarkerStore {
    public static final int $stable = 8;
    private final String name;
    private final SharedPreferences prefs;

    public PrefsMarker(SharedPreferences prefs, String name) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(name, "name");
        this.prefs = prefs;
        this.name = name;
    }

    @Override // com.wangzan101.mika.task.MarkerStore
    public Map<String, String> load() {
        Set<String> stringSet = this.prefs.getStringSet(this.name + ".keys", null);
        if (stringSet == null) {
            return null;
        }
        Set<String> set = stringSet;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set, 10)), 16));
        for (Object obj : set) {
            linkedHashMap.put(obj, this.prefs.getString(this.name + ".v." + ((String) obj), null));
        }
        return linkedHashMap;
    }

    @Override // com.wangzan101.mika.task.MarkerStore
    public void save(Map<String, String> values) {
        Intrinsics.checkNotNullParameter(values, "values");
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        Intrinsics.checkNotNull(editorEdit);
        clearInto(editorEdit);
        editorEdit.putStringSet(this.name + ".keys", CollectionsKt.toSet(values.keySet()));
        for (Map.Entry<String, String> entry : values.entrySet()) {
            editorEdit.putString(this.name + ".v." + entry.getKey(), entry.getValue());
        }
        editorEdit.commit();
    }

    @Override // com.wangzan101.mika.task.MarkerStore
    public void clear() {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        Intrinsics.checkNotNull(editorEdit);
        clearInto(editorEdit);
        editorEdit.commit();
    }

    private final void clearInto(SharedPreferences.Editor e) {
        Set<String> setKeySet = this.prefs.getAll().keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            String str = (String) obj;
            Intrinsics.checkNotNull(str);
            if (StringsKt.startsWith$default(str, this.name + ".", false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            e.remove((String) it.next());
        }
    }
}
