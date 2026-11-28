package com.wangzan101.mika.settings;

import com.wangzan101.mika.mcp.ui.McpCategory;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: McpFieldSecrets.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001BA\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u001e\u0010\u0006\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0002J\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J \u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0005R \u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0006\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/settings/McpFieldSecrets;", "", "load", "Lkotlin/Function0;", "", "", "save", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "key", "configId", "fieldId", "get", "set", "value", McpCategory.ALL, "clear", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpFieldSecrets {
    public static final int $stable = 0;
    private final Function0<Map<String, String>> load;
    private final Function1<Map<String, String>, Unit> save;

    /* JADX WARN: Multi-variable type inference failed */
    public McpFieldSecrets(Function0<? extends Map<String, String>> load, Function1<? super Map<String, String>, Unit> save) {
        Intrinsics.checkNotNullParameter(load, "load");
        Intrinsics.checkNotNullParameter(save, "save");
        this.load = load;
        this.save = save;
    }

    private final String key(String configId, String fieldId) {
        return "field:" + configId + ":" + fieldId;
    }

    public final String get(String configId, String fieldId) {
        Intrinsics.checkNotNullParameter(configId, "configId");
        Intrinsics.checkNotNullParameter(fieldId, "fieldId");
        return this.load.invoke().get(key(configId, fieldId));
    }

    public final void set(String configId, String fieldId, String value) {
        Intrinsics.checkNotNullParameter(configId, "configId");
        Intrinsics.checkNotNullParameter(fieldId, "fieldId");
        Map<String, String> mutableMap = MapsKt.toMutableMap(this.load.invoke());
        String strKey = key(configId, fieldId);
        String str = value;
        if (str == null || StringsKt.isBlank(str)) {
            mutableMap.remove(strKey);
        } else {
            mutableMap.put(strKey, value);
        }
        this.save.invoke(mutableMap);
    }

    public final Map<String, String> all(String configId) {
        Intrinsics.checkNotNullParameter(configId, "configId");
        String str = "field:" + configId + ":";
        Map<String, String> mapInvoke = this.load.invoke();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : mapInvoke.entrySet()) {
            if (StringsKt.startsWith$default(entry.getKey(), str, false, 2, (Object) null)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = linkedHashMap;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap2.size()));
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            linkedHashMap3.put(StringsKt.removePrefix((String) entry2.getKey(), (CharSequence) str), entry2.getValue());
        }
        return linkedHashMap3;
    }

    public final void clear(String configId) {
        Intrinsics.checkNotNullParameter(configId, "configId");
        String str = "field:" + configId + ":";
        Map<String, String> mapInvoke = this.load.invoke();
        Set<String> setKeySet = mapInvoke.keySet();
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            return;
        }
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            if (StringsKt.startsWith$default((String) it.next(), str, false, 2, (Object) null)) {
                Function1<Map<String, String>, Unit> function1 = this.save;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, String> entry : mapInvoke.entrySet()) {
                    if (!StringsKt.startsWith$default(entry.getKey(), str, false, 2, (Object) null)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                function1.invoke(linkedHashMap);
                return;
            }
        }
    }
}
