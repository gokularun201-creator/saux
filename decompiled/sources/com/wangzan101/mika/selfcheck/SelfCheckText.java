package com.wangzan101.mika.selfcheck;

import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SelfCheckText.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007J\u0016\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/selfcheck/SelfCheckText;", "", "<init>", "()V", "SPACES", "Lkotlin/text/Regex;", "digitsToAscii", "", "s", "normalize", "same", "", "a", "b", "contains", "text", "part", "Numbered", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SelfCheckText {
    public static final SelfCheckText INSTANCE = new SelfCheckText();
    private static final Regex SPACES = new Regex("[\\s\\p{Z}]+");
    public static final int $stable = 8;

    private SelfCheckText() {
    }

    public final String digitsToAscii(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        StringBuilder sb = new StringBuilder(s.length());
        int length = s.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = s.charAt(i);
            int iDigit = Character.digit(cCharAt, 10);
            if (iDigit >= 0) {
                cCharAt = (char) (iDigit + 48);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public final String normalize(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        String string = StringsKt.trim((CharSequence) SPACES.replace(digitsToAscii(s), StringUtils.SPACE)).toString();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String upperCase = string.toUpperCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        Locale ROOT2 = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
        String lowerCase = upperCase.toLowerCase(ROOT2);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public final boolean same(String a, String b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return Intrinsics.areEqual(normalize(a), normalize(b));
    }

    public final boolean contains(String text, String part) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(part, "part");
        return StringsKt.contains$default((CharSequence) normalize(text), (CharSequence) normalize(part), false, 2, (Object) null);
    }

    /* JADX INFO: compiled from: SelfCheckText.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0003R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/selfcheck/SelfCheckText$Numbered;", "", "template", "", "sentinel", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "parts", "", "matches", "", "s", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Numbered {
        public static final int $stable = 8;
        private final List<String> parts;

        public Numbered(String template, String sentinel) {
            Intrinsics.checkNotNullParameter(template, "template");
            Intrinsics.checkNotNullParameter(sentinel, "sentinel");
            this.parts = StringsKt.split$default((CharSequence) SelfCheckText.INSTANCE.normalize(template), new String[]{SelfCheckText.INSTANCE.normalize(sentinel)}, false, 0, 6, (Object) null);
        }

        public final boolean matches(String s) {
            Intrinsics.checkNotNullParameter(s, "s");
            if (this.parts.size() != 2) {
                return false;
            }
            List<String> list = this.parts;
            String str = list.get(0);
            String str2 = list.get(1);
            String strNormalize = SelfCheckText.INSTANCE.normalize(s);
            if (strNormalize.length() <= str.length() + str2.length() || !StringsKt.startsWith$default(strNormalize, str, false, 2, (Object) null) || !StringsKt.endsWith$default(strNormalize, str2, false, 2, (Object) null)) {
                return false;
            }
            String strSubstring = strNormalize.substring(str.length(), strNormalize.length() - str2.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String str3 = strSubstring;
            for (int i = 0; i < str3.length(); i++) {
                if (!Character.isDigit(str3.charAt(i))) {
                    return false;
                }
            }
            return true;
        }
    }
}
