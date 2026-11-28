package com.wangzan101.mika.voice.cascade;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SentenceSplitter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\fJ\b\u0010\u000e\u001a\u0004\u0018\u00010\fJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0002\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00060\bj\u0002`\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/voice/cascade/SentenceSplitter;", "", "minClause", "", "maxPiece", "<init>", "(II)V", "buffer", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "push", "", "", "delta", "flush", "cutIndex", "()Ljava/lang/Integer;", "emit", "text", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SentenceSplitter {
    private static final String STRONG = "。！？!?；;\n…";
    private static final String WEAK = "，,、：:";
    private final StringBuilder buffer;
    private final int maxPiece;
    private final int minClause;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Regex DECORATION = new Regex("[*#`_~>|]+|\\[(\\d+)]");
    private static final Regex SPACES = new Regex("\\s+");

    /* JADX WARN: Illegal instructions before constructor call */
    public SentenceSplitter() {
        int i = 0;
        this(i, i, 3, null);
    }

    public SentenceSplitter(int i, int i2) {
        this.minClause = i;
        this.maxPiece = i2;
        this.buffer = new StringBuilder();
    }

    public /* synthetic */ SentenceSplitter(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 8 : i, (i3 & 2) != 0 ? 120 : i2);
    }

    public final List<String> push(String delta) {
        Intrinsics.checkNotNullParameter(delta, "delta");
        this.buffer.append(delta);
        ArrayList arrayList = new ArrayList();
        while (true) {
            Integer numCutIndex = cutIndex();
            if (numCutIndex == null) {
                return arrayList;
            }
            int iIntValue = numCutIndex.intValue() + 1;
            String strSubstring = this.buffer.substring(0, iIntValue);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strEmit = emit(strSubstring);
            if (strEmit != null) {
                arrayList.add(strEmit);
            }
            this.buffer.delete(0, iIntValue);
        }
    }

    public final String flush() {
        String string = this.buffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strEmit = emit(string);
        StringsKt.clear(this.buffer);
        return strEmit;
    }

    private final Integer cutIndex() {
        int i;
        int length = this.buffer.length();
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                char cCharAt = this.buffer.charAt(i2);
                if (StringsKt.contains$default((CharSequence) STRONG, cCharAt, false, 2, (Object) null) || (cCharAt == '.' && (i = i2 + 1) < this.buffer.length() && CharsKt.isWhitespace(this.buffer.charAt(i)))) {
                    Companion companion = INSTANCE;
                    String strSubstring = this.buffer.substring(0, i2 + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    if (companion.clean(strSubstring).length() > 0) {
                        return Integer.valueOf(i2);
                    }
                }
                if (StringsKt.contains$default((CharSequence) WEAK, cCharAt, false, 2, (Object) null)) {
                    Companion companion2 = INSTANCE;
                    String strSubstring2 = this.buffer.substring(0, i2 + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    if (companion2.clean(strSubstring2).length() >= this.minClause) {
                        return Integer.valueOf(i2);
                    }
                }
                i2++;
            } else {
                int length2 = this.buffer.length();
                int i3 = this.maxPiece;
                if (length2 <= i3) {
                    return null;
                }
                Integer numValueOf = Integer.valueOf(this.buffer.lastIndexOf(StringUtils.SPACE, i3));
                int iIntValue = numValueOf.intValue();
                int i4 = this.maxPiece;
                Integer num = iIntValue > i4 / 2 ? numValueOf : null;
                return Integer.valueOf(num != null ? num.intValue() : i4 - 1);
            }
        }
    }

    private final String emit(String text) {
        String strClean = INSTANCE.clean(text);
        if (strClean.length() > 0) {
            return strClean;
        }
        return null;
    }

    /* JADX INFO: compiled from: SentenceSplitter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/cascade/SentenceSplitter$Companion;", "", "<init>", "()V", "STRONG", "", "WEAK", "DECORATION", "Lkotlin/text/Regex;", "SPACES", "clean", "text", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0040 A[ORIG_RETURN, RETURN] */
        /* JADX WARN: Code duplicated, block: B:15:? A[RETURN, SYNTHETIC] */
        public final String clean(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            String string = StringsKt.trim((CharSequence) SentenceSplitter.SPACES.replace(SentenceSplitter.DECORATION.replace(text, StringUtils.SPACE), StringUtils.SPACE)).toString();
            String str = string;
            for (int i = 0; i < str.length(); i++) {
                if (Character.isLetterOrDigit(str.charAt(i))) {
                    if (string == null) {
                        return "";
                    }
                    return string;
                }
            }
            string = null;
            if (string == null) {
                return "";
            }
            return string;
        }
    }
}
