package com.wangzan101.mika.browser;

import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BrowserDownloads.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007J\u001c\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\rJ\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/browser/DownloadNames;", "", "<init>", "()V", "MAX", "", "BAD", "", "sanitize", "raw", "unique", "name", "taken", "", "truncate", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DownloadNames {
    public static final int $stable = 0;
    private static final String BAD = "/\\:*?\"<>|";
    public static final DownloadNames INSTANCE = new DownloadNames();
    private static final int MAX = 100;

    private DownloadNames() {
    }

    public final String sanitize(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String str = raw;
        ArrayList arrayList = new ArrayList(str.length());
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (Character.isISOControl(cCharAt) || StringsKt.contains$default((CharSequence) BAD, cCharAt, false, 2, (Object) null)) {
                cCharAt = '_';
            }
            arrayList.add(Character.valueOf(cCharAt));
        }
        String strTrimEnd = StringsKt.trimEnd(StringsKt.trim((CharSequence) CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null)).toString(), '.');
        if (strTrimEnd.length() == 0) {
            strTrimEnd = "download";
        }
        return truncate(strTrimEnd);
    }

    public final String unique(String name, Set<String> taken) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(taken, "taken");
        if (!taken.contains(name)) {
            return name;
        }
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) name, '.', 0, false, 6, (Object) null);
        if (iLastIndexOf$default > 0) {
            strSubstring = name.substring(iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = "";
        }
        if (strSubstring.length() != 0) {
            name = StringsKt.dropLast(name, strSubstring.length());
        }
        int i = 2;
        while (true) {
            String str = name + " (" + i + ")" + strSubstring;
            if (!taken.contains(str)) {
                return str;
            }
            i++;
        }
    }

    private final String truncate(String name) {
        String strSubstring;
        if (name.length() <= 100) {
            return name;
        }
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) name, '.', 0, false, 6, (Object) null);
        if (1 > iLastIndexOf$default || iLastIndexOf$default >= name.length() || name.length() - iLastIndexOf$default > 10) {
            strSubstring = "";
        } else {
            strSubstring = name.substring(iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        if (strSubstring.length() != 0) {
            name = StringsKt.dropLast(name, strSubstring.length());
        }
        return StringsKt.take(name, 100 - strSubstring.length()) + strSubstring;
    }
}
