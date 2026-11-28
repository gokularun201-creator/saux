package com.wangzan101.mika.voice;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: Segments.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/voice/Segments;", "", "<init>", "()V", "done", "", "pending", "partial", "text", "segmentDone", "", "full", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Segments {
    private static final String ATTACHED = ",.!?;:)";
    private static final int TAIL = 4;
    private String done = "";
    private String pending = "";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public final String partial(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.pending = StringsKt.trim((CharSequence) text).toString();
        return full();
    }

    public final void segmentDone(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.done = INSTANCE.join(this.done, StringsKt.trim((CharSequence) text).toString());
        this.pending = "";
    }

    public final String full() {
        return StringsKt.trim((CharSequence) INSTANCE.join(this.done, this.pending)).toString();
    }

    /* JADX INFO: compiled from: Segments.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/voice/Segments$Companion;", "", "<init>", "()V", "TAIL", "", "split", "Lcom/wangzan101/mika/voice/SpeechEvent$Partial;", "full", "", "join", "a", "b", "ATTACHED", "noSpace", "", "cp", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: Segments.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Character.UnicodeScript.values().length];
                try {
                    iArr[Character.UnicodeScript.HAN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Character.UnicodeScript.HIRAGANA.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Character.UnicodeScript.KATAKANA.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SpeechEvent.Partial split(String full) {
            Intrinsics.checkNotNullParameter(full, "full");
            int iCodePointCount = full.codePointCount(0, full.length());
            if (iCodePointCount <= 4) {
                return new SpeechEvent.Partial("", full);
            }
            int iOffsetByCodePoints = full.offsetByCodePoints(0, iCodePointCount - 4);
            String strSubstring = full.substring(0, iOffsetByCodePoints);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = full.substring(iOffsetByCodePoints);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            return new SpeechEvent.Partial(strSubstring, strSubstring2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String join(String a, String b) {
            if (a.length() == 0) {
                return b;
            }
            if (b.length() == 0) {
                return a;
            }
            if (noSpace(a.codePointBefore(a.length())) || noSpace(b.codePointAt(0)) || StringsKt.contains$default((CharSequence) Segments.ATTACHED, (char) b.codePointAt(0), false, 2, (Object) null)) {
                return a + b;
            }
            return a + StringUtils.SPACE + b;
        }

        private final boolean noSpace(int cp) {
            if (Character.isWhitespace(cp)) {
                return true;
            }
            Character.UnicodeScript unicodeScriptOf = Character.UnicodeScript.of(cp);
            int i = unicodeScriptOf == null ? -1 : WhenMappings.$EnumSwitchMapping$0[unicodeScriptOf.ordinal()];
            if (i == 1 || i == 2 || i == 3) {
                return true;
            }
            Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(cp);
            return Intrinsics.areEqual(unicodeBlockOf, Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION) || Intrinsics.areEqual(unicodeBlockOf, Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS);
        }
    }
}
