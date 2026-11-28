package com.wangzan101.mika.browser;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChooserMimeTypes.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/browser/ChooserMimeTypes;", "", "<init>", "()V", "of", "", "", "acceptTypes", "mimeOf", "Lkotlin/Function1;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChooserMimeTypes {
    public static final int $stable = 0;
    public static final ChooserMimeTypes INSTANCE = new ChooserMimeTypes();

    private ChooserMimeTypes() {
    }

    public final List<String> of(List<String> acceptTypes, Function1<? super String, String> mimeOf) {
        Intrinsics.checkNotNullParameter(acceptTypes, "acceptTypes");
        Intrinsics.checkNotNullParameter(mimeOf, "mimeOf");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = acceptTypes.iterator();
        while (it.hasNext()) {
            String string = StringsKt.trim((CharSequence) it.next()).toString();
            if (string.length() == 0) {
                string = null;
            } else if (StringsKt.startsWith$default(string, ".", false, 2, (Object) null)) {
                String lowerCase = StringsKt.removePrefix(string, (CharSequence) ".").toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                string = mimeOf.invoke(lowerCase);
            }
            if (string != null) {
                arrayList.add(string);
            }
        }
        List<String> listDistinct = CollectionsKt.distinct(arrayList);
        if (listDistinct.isEmpty()) {
            listDistinct = CollectionsKt.listOf("*/*");
        }
        return listDistinct;
    }
}
