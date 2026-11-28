package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: KeyCombos.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u0006J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\rJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/CdpKeys;", "", "<init>", "()V", "NAMED", "", "", "Lcom/wangzan101/mika/core/screen/uistate/CdpKey;", "ALIASES", "MODIFIERS", "Lcom/wangzan101/mika/core/screen/uistate/KeyModifier;", "BY_LOWER", "ANDROID_NUMPAD_ENTER", "", "named", "name", "forAndroid", "keyCode", "parseCombo", "Lcom/wangzan101/mika/core/screen/uistate/KeyCombo;", "spec", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CdpKeys {
    private static final Map<String, String> ALIASES;
    private static final int ANDROID_NUMPAD_ENTER = 160;
    private static final Map<String, CdpKey> BY_LOWER;
    public static final CdpKeys INSTANCE = new CdpKeys();
    private static final Map<String, KeyModifier> MODIFIERS;
    private static final Map<String, CdpKey> NAMED;

    private CdpKeys() {
    }

    static {
        LinkedHashMap linkedHashMapLinkedMapOf = MapsKt.linkedMapOf(TuplesKt.to("Enter", new CdpKey("Enter", "Enter", 13, StringUtils.CR, 66)), TuplesKt.to("Tab", new CdpKey("Tab", "Tab", 9, null, 61)), TuplesKt.to("Backspace", new CdpKey("Backspace", "Backspace", 8, null, 67)), TuplesKt.to("Delete", new CdpKey("Delete", "Delete", 46, null, 112)), TuplesKt.to("Escape", new CdpKey("Escape", "Escape", 27, null, 111)), TuplesKt.to("Space", new CdpKey(StringUtils.SPACE, "Space", 32, StringUtils.SPACE, 62)), TuplesKt.to("ArrowUp", new CdpKey("ArrowUp", "ArrowUp", 38, null, 19)), TuplesKt.to("ArrowDown", new CdpKey("ArrowDown", "ArrowDown", 40, null, 20)), TuplesKt.to("ArrowLeft", new CdpKey("ArrowLeft", "ArrowLeft", 37, null, 21)), TuplesKt.to("ArrowRight", new CdpKey("ArrowRight", "ArrowRight", 39, null, 22)), TuplesKt.to("Home", new CdpKey("Home", "Home", 36, null, 122)), TuplesKt.to("End", new CdpKey("End", "End", 35, null, 123)), TuplesKt.to("PageUp", new CdpKey("PageUp", "PageUp", 33, null, 92)), TuplesKt.to("PageDown", new CdpKey("PageDown", "PageDown", 34, null, 93)));
        NAMED = linkedHashMapLinkedMapOf;
        ALIASES = MapsKt.mapOf(TuplesKt.to("return", "Enter"), TuplesKt.to("esc", "Escape"), TuplesKt.to("del", "Delete"), TuplesKt.to("up", "ArrowUp"), TuplesKt.to("down", "ArrowDown"), TuplesKt.to("left", "ArrowLeft"), TuplesKt.to("right", "ArrowRight"), TuplesKt.to(StringUtils.SPACE, "Space"));
        MODIFIERS = MapsKt.mapOf(TuplesKt.to("control", KeyModifier.Control), TuplesKt.to("ctrl", KeyModifier.Control), TuplesKt.to("shift", KeyModifier.Shift), TuplesKt.to("alt", KeyModifier.Alt), TuplesKt.to("option", KeyModifier.Alt), TuplesKt.to("meta", KeyModifier.Meta), TuplesKt.to("cmd", KeyModifier.Meta), TuplesKt.to("command", KeyModifier.Meta));
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMapLinkedMapOf.size()));
        for (Map.Entry entry : linkedHashMapLinkedMapOf.entrySet()) {
            String lowerCase = ((String) entry.getKey()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            linkedHashMap.put(lowerCase, entry.getValue());
        }
        BY_LOWER = linkedHashMap;
    }

    public final CdpKey named(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!Intrinsics.areEqual(name, StringUtils.SPACE)) {
            String string = StringsKt.trim((CharSequence) name).toString();
            name = string.length() > 0 ? string : null;
            if (name == null) {
                return null;
            }
        }
        String str = name;
        if (str.length() == 1) {
            char cCharAt = str.charAt(0);
            if (('a' <= cCharAt && cCharAt < '{') || ('A' <= cCharAt && cCharAt < '[')) {
                char upperCase = Character.toUpperCase(cCharAt);
                String strValueOf = String.valueOf(cCharAt);
                Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                String lowerCase = strValueOf.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String str2 = "Key" + upperCase;
                String strValueOf2 = String.valueOf(cCharAt);
                Intrinsics.checkNotNull(strValueOf2, "null cannot be cast to non-null type java.lang.String");
                String lowerCase2 = strValueOf2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return new CdpKey(lowerCase, str2, upperCase, lowerCase2, upperCase - '$');
            }
            if ('0' <= cCharAt && cCharAt < ':') {
                return new CdpKey(str, "Digit" + str, cCharAt, str, cCharAt - ')');
            }
        }
        Map<String, CdpKey> map = BY_LOWER;
        Map<String, String> map2 = ALIASES;
        String lowerCase3 = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        String str3 = map2.get(lowerCase3);
        if (str3 != null) {
            str = str3;
        }
        String lowerCase4 = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
        return map.get(lowerCase4);
    }

    public final CdpKey forAndroid(int keyCode) {
        Object next;
        if (keyCode == 160) {
            return CdpKey.copy$default((CdpKey) MapsKt.getValue(NAMED, "Enter"), null, "NumpadEnter", 0, null, 160, 13, null);
        }
        Iterator<T> it = NAMED.values().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((CdpKey) next).getAndroidKeyCode() == keyCode) {
                return (CdpKey) next;
            }
        }
        next = null;
        return (CdpKey) next;
    }

    public final KeyCombo parseCombo(String spec) {
        CdpKey cdpKeyNamed;
        Intrinsics.checkNotNullParameter(spec, "spec");
        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) spec).toString(), new char[]{'+'}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
        }
        ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            ArrayList arrayList3 = arrayList2;
            if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    if (((String) it2.next()).length() == 0) {
                    }
                }
            }
            List<String> listDropLast = CollectionsKt.dropLast(arrayList2, 1);
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDropLast, 10));
            for (String str : listDropLast) {
                Map<String, KeyModifier> map = MODIFIERS;
                String lowerCase = str.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                KeyModifier keyModifier = map.get(lowerCase);
                if (keyModifier == null) {
                    return null;
                }
                arrayList4.add(keyModifier);
            }
            ArrayList arrayList5 = arrayList4;
            if (CollectionsKt.toSet(arrayList5).size() == arrayList5.size() && (cdpKeyNamed = named((String) CollectionsKt.last((List) arrayList2))) != null) {
                return new KeyCombo(arrayList5, cdpKeyNamed);
            }
            return null;
        }
        return null;
    }
}
