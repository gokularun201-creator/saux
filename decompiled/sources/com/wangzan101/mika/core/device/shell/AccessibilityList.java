package com.wangzan101.mika.core.device.shell;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: RecoveryPermissions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0018\u0010\b\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0006J\u0018\u0010\u000b\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0006J\u0018\u0010\f\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0006J\u0018\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/device/shell/AccessibilityList;", "", "<init>", "()V", "entries", "", "", "raw", "contains", "", "component", "with", "without", "same", "a", "b", "expand", "c", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccessibilityList {
    public static final AccessibilityList INSTANCE = new AccessibilityList();

    private AccessibilityList() {
    }

    public final List<String> entries(String raw) {
        String string = raw != null ? StringsKt.trim((CharSequence) raw).toString() : null;
        if (string == null) {
            string = "";
        }
        if (Intrinsics.areEqual(string, AbstractJsonLexerKt.NULL)) {
            return CollectionsKt.emptyList();
        }
        List listSplit$default = StringsKt.split$default((CharSequence) string, new char[]{AbstractJsonLexerKt.COLON}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final boolean contains(String raw, String component) {
        Intrinsics.checkNotNullParameter(component, "component");
        List<String> listEntries = entries(raw);
        if ((listEntries instanceof Collection) && listEntries.isEmpty()) {
            return false;
        }
        Iterator<T> it = listEntries.iterator();
        while (it.hasNext()) {
            if (INSTANCE.same((String) it.next(), component)) {
                return true;
            }
        }
        return false;
    }

    public final String with(String raw, String component) {
        Intrinsics.checkNotNullParameter(component, "component");
        List<String> listEntries = entries(raw);
        List<String> list = listEntries;
        if ((list instanceof Collection) && list.isEmpty()) {
            listEntries = CollectionsKt.plus((Collection<? extends String>) listEntries, component);
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (INSTANCE.same((String) it.next(), component)) {
                }
            }
            listEntries = CollectionsKt.plus((Collection<? extends String>) listEntries, component);
        }
        return CollectionsKt.joinToString$default(listEntries, ":", null, null, 0, null, null, 62, null);
    }

    public final String without(String raw, String component) {
        Intrinsics.checkNotNullParameter(component, "component");
        List<String> listEntries = entries(raw);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listEntries) {
            if (!INSTANCE.same((String) obj, component)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, ":", null, null, 0, null, null, 62, null);
    }

    private final boolean same(String a, String b) {
        return Intrinsics.areEqual(expand(a), expand(b));
    }

    private final String expand(String c) {
        if (!StringsKt.contains$default((CharSequence) c, IOUtils.DIR_SEPARATOR_UNIX, false, 2, (Object) null)) {
            return c;
        }
        String strSubstringBefore$default = StringsKt.substringBefore$default(c, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        String strSubstringAfter$default = StringsKt.substringAfter$default(c, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        return StringsKt.startsWith$default((CharSequence) strSubstringAfter$default, '.', false, 2, (Object) null) ? strSubstringBefore$default + "/" + strSubstringBefore$default + strSubstringAfter$default : c;
    }
}
