package com.wangzan101.mika.core.export;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: ExportNames.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bJ\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0002J\u001c\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000fJ \u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\u000e\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportNames;", "", "<init>", "()V", "MAX_NAME", "", "MAX_NAME_BYTES", "safeFileName", "", "name", "fallback", "fit", "suffix", "unique", "used", "", "basePrefix", "text", "maxChars", "maxBytes", "entryPath", "path", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExportNames {
    public static final ExportNames INSTANCE = new ExportNames();
    public static final int MAX_NAME = 120;
    public static final int MAX_NAME_BYTES = 240;

    private ExportNames() {
    }

    public static /* synthetic */ String safeFileName$default(ExportNames exportNames, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "attachment";
        }
        return exportNames.safeFileName(str, str2);
    }

    public final String safeFileName(String name, String fallback) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        StringBuilder sb = new StringBuilder();
        int iCharCount = 0;
        while (iCharCount < name.length()) {
            int iCodePointAt = name.codePointAt(iCharCount);
            iCharCount += Character.charCount(iCodePointAt);
            if (iCodePointAt != 47 && iCodePointAt != 92 && !Character.isISOControl(iCodePointAt) && Character.getType(iCodePointAt) != 16) {
                sb.appendCodePoint(iCodePointAt);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strTrimStart = StringsKt.trimStart(StringsKt.trim((CharSequence) string).toString(), '.');
        if (strTrimStart.length() != 0) {
            fallback = strTrimStart;
        }
        return fit(fallback);
    }

    public final String fit(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return fit(name, "");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0085  */
    private final String fit(String name, String suffix) {
        String strSubstring;
        byte[] bytes = suffix.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        int length = bytes.length;
        int iCodePointCount = suffix.codePointCount(0, suffix.length());
        if (suffix.length() == 0 && name.codePointCount(0, name.length()) <= 120) {
            byte[] bytes2 = name.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            if (bytes2.length <= 240) {
                return name;
            }
        }
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) name, '.', 0, false, 6, (Object) null);
        if (iLastIndexOf$default <= 0 || name.length() - iLastIndexOf$default > 16) {
            strSubstring = "";
        } else {
            strSubstring = name.substring(iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        byte[] bytes3 = strSubstring.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
        if (bytes3.length > 32 || strSubstring.codePointCount(0, strSubstring.length()) + iCodePointCount >= 120) {
            strSubstring = null;
        } else {
            byte[] bytes4 = strSubstring.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
            if (bytes4.length + length >= 240) {
                strSubstring = null;
            }
        }
        String str = strSubstring != null ? strSubstring : "";
        if (str.length() != 0) {
            name = name.substring(0, iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(name, "substring(...)");
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast((120 - iCodePointCount) - str.codePointCount(0, str.length()), 0);
        int i = 240 - length;
        byte[] bytes5 = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes5, "getBytes(...)");
        return StringsKt.trimEnd((CharSequence) basePrefix(name, iCoerceAtLeast, RangesKt.coerceAtLeast(i - bytes5.length, 0))).toString() + suffix + str;
    }

    public final String unique(String name, Set<String> used) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(used, "used");
        String strFit = fit(name);
        if (used.add(strFit)) {
            return strFit;
        }
        int i = 2;
        while (true) {
            String strFit2 = fit(strFit, " (" + i + ")");
            if (used.add(strFit2)) {
                return strFit2;
            }
            i++;
        }
    }

    private final String basePrefix(String text, int maxChars, int maxBytes) {
        int i;
        StringBuilder sb = new StringBuilder();
        int iCharCount = 0;
        int i2 = 0;
        int i3 = 0;
        while (iCharCount < text.length() && i2 < maxChars) {
            int iCodePointAt = text.codePointAt(iCharCount);
            if (iCodePointAt <= 127) {
                i = 1;
            } else if (iCodePointAt <= 2047) {
                i = 2;
            } else {
                i = iCodePointAt <= 65535 ? 3 : 4;
            }
            i3 += i;
            if (i3 > maxBytes) {
                break;
            }
            sb.appendCodePoint(iCodePointAt);
            i2++;
            iCharCount += Character.charCount(iCodePointAt);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String entryPath(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String str = path;
        if (StringsKt.isBlank(str)) {
            throw new IllegalArgumentException("empty entry path".toString());
        }
        if (StringsKt.startsWith$default(path, "/", false, 2, (Object) null) || StringsKt.startsWith$default(path, "\\", false, 2, (Object) null)) {
            throw new IllegalArgumentException(("absolute entry path: " + path).toString());
        }
        if (StringsKt.contains$default((CharSequence) str, '\\', false, 2, (Object) null)) {
            throw new IllegalArgumentException(("backslash in entry path: " + path).toString());
        }
        if (StringsKt.contains$default((CharSequence) StringsKt.substringBefore$default(path, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null), AbstractJsonLexerKt.COLON, false, 2, (Object) null)) {
            throw new IllegalArgumentException(("drive or scheme in entry path: " + path).toString());
        }
        for (String str2 : StringsKt.split$default((CharSequence) str, new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null)) {
            if (str2.length() <= 0 || Intrinsics.areEqual(str2, ".") || Intrinsics.areEqual(str2, "..")) {
                throw new IllegalArgumentException(("bad entry path: " + path).toString());
            }
        }
        return path;
    }
}
