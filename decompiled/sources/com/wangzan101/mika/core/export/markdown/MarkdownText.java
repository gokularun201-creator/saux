package com.wangzan101.mika.core.export.markdown;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.proactive.LearnRunner;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: MarkdownText.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u0010\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bJ\u000e\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ&\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0013H\u0002J(\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0013H\u0002J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/core/export/markdown/MarkdownText;", "", "<init>", "()V", "SPECIAL", "", "", "plain", "", "text", "codeSpan", "destination", ImagesContract.URL, "assetPath", "fileName", "codeFence", "safeHtml", "openingFence", "Lkotlin/Pair;", "", "trimmed", "indent", "closesFence", "", "ch", "length", "escapeInlineHtml", "line", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MarkdownText {
    public static final MarkdownText INSTANCE = new MarkdownText();
    private static final Set<Character> SPECIAL = SetsKt.setOf((Object[]) new Character[]{'\\', '`', '*', '_', Character.valueOf(AbstractJsonLexerKt.BEGIN_LIST), Character.valueOf(AbstractJsonLexerKt.END_LIST), Character.valueOf(Typography.less), Character.valueOf(Typography.greater), '|', '#', '!'});

    private MarkdownText() {
    }

    public final String plain(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        StringBuilder sb = new StringBuilder(text.length());
        int length = text.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = text.charAt(i);
            if (SPECIAL.contains(Character.valueOf(cCharAt))) {
                sb.append('\\');
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public final String codeSpan(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Integer num = null;
        Iterator it = Regex.findAll$default(new Regex("`+"), text, 0, 2, null).iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(((MatchResult) it.next()).getValue().length());
            loop0: while (true) {
                num = numValueOf;
                do {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    numValueOf = Integer.valueOf(((MatchResult) it.next()).getValue().length());
                } while (num.compareTo(numValueOf) >= 0);
            }
        }
        Integer num2 = num;
        String strRepeat = StringsKt.repeat("`", Math.max(1, (num2 != null ? num2.intValue() : 0) + 1));
        return strRepeat + text + strRepeat;
    }

    public final String destination(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String string = StringsKt.trim((CharSequence) url).toString();
        if (!StringsKt.startsWith(string, "http://", true) && !StringsKt.startsWith(string, "https://", true)) {
            return null;
        }
        return "<" + StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(string, "<", "%3C", false, 4, (Object) null), LearnRunner.MERGE_INTO, "%3E", false, 4, (Object) null), StringUtils.CR, "", false, 4, (Object) null), StringUtils.LF, "%0A", false, 4, (Object) null) + LearnRunner.MERGE_INTO;
    }

    public final String assetPath(String fileName) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        String strEncode = URLEncoder.encode(fileName, "UTF-8");
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return "assets/" + StringsKt.replace$default(strEncode, "+", "%20", false, 4, (Object) null);
    }

    public final String codeFence(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Integer num = null;
        Iterator it = Regex.findAll$default(new Regex("`+"), text, 0, 2, null).iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(((MatchResult) it.next()).getValue().length());
            loop0: while (true) {
                num = numValueOf;
                do {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    numValueOf = Integer.valueOf(((MatchResult) it.next()).getValue().length());
                } while (num.compareTo(numValueOf) >= 0);
            }
        }
        Integer num2 = num;
        return StringsKt.repeat("`", Math.max(3, (num2 != null ? num2.intValue() : 0) + 1));
    }

    public final String safeHtml(String text) {
        String next;
        String strSubstring;
        Intrinsics.checkNotNullParameter(text, "text");
        StringBuilder sb = new StringBuilder(text.length());
        Iterator<String> it = StringsKt.lineSequence(text).iterator();
        while (true) {
            Character first = null;
            int iIntValue = 0;
            while (true) {
                if (!it.hasNext()) {
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return StringsKt.trimEnd(string, '\n');
                }
                next = it.next();
                int length = next.length();
                int i = 0;
                while (true) {
                    if (i < length) {
                        if (next.charAt(i) != ' ') {
                            strSubstring = next.substring(i);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            break;
                        }
                        i++;
                    } else {
                        strSubstring = "";
                        break;
                    }
                }
                int length2 = next.length() - strSubstring.length();
                if (first == null) {
                    Pair<Character, Integer> pairOpeningFence = openingFence(strSubstring, length2);
                    if (pairOpeningFence != null) {
                        first = pairOpeningFence.getFirst();
                        iIntValue = pairOpeningFence.getSecond().intValue();
                        sb.append(next).append('\n');
                    } else {
                        sb.append(escapeInlineHtml(next)).append('\n');
                    }
                } else {
                    if (closesFence(strSubstring, length2, first.charValue(), iIntValue)) {
                        break;
                    }
                    sb.append(next).append('\n');
                }
            }
            sb.append(next).append('\n');
        }
    }

    private final Pair<Character, Integer> openingFence(String trimmed, int indent) {
        if (indent > 3 || trimmed.length() == 0) {
            return null;
        }
        char cCharAt = trimmed.charAt(0);
        if (cCharAt != '`' && cCharAt != '~') {
            return null;
        }
        int i = 0;
        while (i < trimmed.length() && trimmed.charAt(i) == cCharAt) {
            i++;
        }
        if (i < 3) {
            return null;
        }
        if (cCharAt == '`') {
            String strSubstring = trimmed.substring(i);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (StringsKt.contains$default((CharSequence) strSubstring, '`', false, 2, (Object) null)) {
                return null;
            }
        }
        return TuplesKt.to(Character.valueOf(cCharAt), Integer.valueOf(i));
    }

    private final boolean closesFence(String trimmed, int indent, char ch, int length) {
        if (indent > 3) {
            return false;
        }
        int i = 0;
        while (i < trimmed.length() && trimmed.charAt(i) == ch) {
            i++;
        }
        if (i < length) {
            return false;
        }
        String strSubstring = trimmed.substring(i);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return StringsKt.isBlank(strSubstring);
    }

    private final String escapeInlineHtml(String line) {
        int i;
        StringBuilder sb = new StringBuilder(line.length());
        int i2 = 0;
        while (i2 < line.length()) {
            if (line.charAt(i2) == '`') {
                int i3 = 1;
                while (true) {
                    i = i2 + i3;
                    if (i >= line.length() || line.charAt(i) != '`') {
                        break;
                    }
                    i3++;
                }
                String str = line;
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, StringsKt.repeat("`", i3), i, false, 4, (Object) null);
                if (iIndexOf$default >= 0) {
                    int i4 = i3 + iIndexOf$default;
                    sb.append((CharSequence) str, i2, i4);
                    i2 = i4;
                }
            }
            char cCharAt = line.charAt(i2);
            if (cCharAt == '<') {
                sb.append("&lt;");
            } else {
                sb.append(cCharAt);
            }
            i2++;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
