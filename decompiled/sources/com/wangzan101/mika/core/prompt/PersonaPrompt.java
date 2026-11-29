package com.wangzan101.mika.core.prompt;

import com.wangzan101.mika.core.agent.TokenEstimate;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.proactive.LearnRunner;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: PersonaPrompt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0005\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u0007J\u0018\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001d\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u0007J\u0015\u0010%\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001aH\u0000¢\u0006\u0002\b&J\u0015\u0010*\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0000¢\u0006\u0002\b+J\u0015\u0010,\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H\u0000¢\u0006\u0002\b-R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006."}, d2 = {"Lcom/wangzan101/mika/core/prompt/PersonaPrompt;", "", "<init>", "()V", "MAX_NAME", "", "DEFAULT_NICKNAME", "", "MAX_NICKNAME", "MAX_PROMPT_CHARS", "MAX_PROMPT_TOKENS", "NEWLINES", "Lkotlin/text/Regex;", "SPLIT_WORD", "TAG_LIKE", "BIDI", "styleText", "", "getStyleText", "()Ljava/util/Map;", "styleText$delegate", "Lkotlin/Lazy;", "layer", "name", "body", "style", "Lcom/wangzan101/mika/core/prompt/PersonaStyle;", "assistant", "content", "nickname", "raw", "nicknameAccepted", "", "NICKNAME_MARKS", "", "COMBINING", "", "styleLines", "styleLines$core", "styleKeys", "getStyleKeys$core", "()Ljava/util/Set;", "escapeName", "escapeName$core", "cleanBody", "cleanBody$core", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PersonaPrompt {
    public static final String DEFAULT_NICKNAME = "Saux";
    public static final int MAX_NAME = 40;
    public static final int MAX_NICKNAME = 16;
    public static final int MAX_PROMPT_CHARS = 4000;
    public static final int MAX_PROMPT_TOKENS = 3000;
    private static final String SPLIT_WORD = "p\\p{Cf}*e\\p{Cf}*r\\p{Cf}*s\\p{Cf}*o\\p{Cf}*n\\p{Cf}*a";
    public static final PersonaPrompt INSTANCE = new PersonaPrompt();
    private static final Regex NEWLINES = new Regex("[\\r\\n]+");
    private static final Regex TAG_LIKE = new Regex("(?i)[<\\uFF1C]\\s*/?[\\s\\p{Cf}]*p\\p{Cf}*e\\p{Cf}*r\\p{Cf}*s\\p{Cf}*o\\p{Cf}*n\\p{Cf}*a(?![\\p{L}\\p{N}_])[^>\\uFF1E]*[>\\uFF1E]");
    private static final Regex BIDI = new Regex("[\\u061C\\u200E\\u200F\\u202A-\\u202E\\u2066-\\u2069]");

    /* JADX INFO: renamed from: styleText$delegate, reason: from kotlin metadata */
    private static final Lazy styleText = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.prompt.PersonaPrompt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PersonaPrompt.styleText_delegate$lambda$0();
        }
    });
    private static final Set<Integer> NICKNAME_MARKS = SetsKt.setOf((Object[]) new Integer[]{45, 183, 12539, 8204});
    private static final Set<Byte> COMBINING = SetsKt.setOf((Object[]) new Byte[]{(byte) 6, (byte) 8});

    private PersonaPrompt() {
    }

    private final Map<String, String> getStyleText() {
        return (Map) styleText.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map styleText_delegate$lambda$0() {
        return MapsKt.toMap(Feedback.INSTANCE.parse(Prompts.INSTANCE.read("persona/style.md")));
    }

    public static /* synthetic */ String layer$default(PersonaPrompt personaPrompt, String str, String str2, PersonaStyle personaStyle, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            personaStyle = PersonaStyle.INSTANCE.getDEFAULT();
        }
        if ((i & 8) != 0) {
            str3 = "Saux";
        }
        return personaPrompt.layer(str, str2, personaStyle, str3);
    }

    public final String layer(String name, String body, PersonaStyle style, String assistant) throws IOException {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(assistant, "assistant");
        String strEscapeName$core = escapeName$core(name);
        String strContent = content(body, style);
        if (StringsKt.isBlank(strContent)) {
            return null;
        }
        return Prompts.INSTANCE.fill(Prompts.INSTANCE.read("persona/layer.md"), MapsKt.mapOf(TuplesKt.to("name", strEscapeName$core), TuplesKt.to("body", strContent), TuplesKt.to("assistant", nickname(assistant))));
    }

    public static /* synthetic */ String content$default(PersonaPrompt personaPrompt, String str, PersonaStyle personaStyle, int i, Object obj) {
        if ((i & 2) != 0) {
            personaStyle = PersonaStyle.INSTANCE.getDEFAULT();
        }
        return personaPrompt.content(str, personaStyle);
    }

    public final String content(String body, PersonaStyle style) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(style, "style");
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{styleLines$core(style), cleanBody$core(body)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, "\n\n", null, null, 0, null, null, 62, null);
    }

    public final String nickname(String raw) {
        StringBuilder sb = new StringBuilder();
        if (raw == null) {
            raw = "";
        }
        int iCharCount = 0;
        while (iCharCount < raw.length()) {
            int iCodePointAt = raw.codePointAt(iCharCount);
            iCharCount += Character.charCount(iCodePointAt);
            if (Character.isLetterOrDigit(iCodePointAt) || NICKNAME_MARKS.contains(Integer.valueOf(iCodePointAt))) {
                sb.appendCodePoint(iCodePointAt);
            } else if (COMBINING.contains(Byte.valueOf((byte) Character.getType(iCodePointAt)))) {
                sb.appendCodePoint(iCodePointAt);
            } else if (Character.isWhitespace(iCodePointAt)) {
                sb.append(' ');
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String string2 = StringsKt.trim((CharSequence) new Regex(" +").replace(string, StringUtils.SPACE)).toString();
        if (string2.codePointCount(0, string2.length()) > 16) {
            String strSubstring = string2.substring(0, string2.offsetByCodePoints(0, 16));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            string2 = StringsKt.trim((CharSequence) strSubstring).toString();
        }
        String str = string2;
        if (str.length() == 0) {
            str = "Saux";
        }
        return str;
    }

    public final boolean nicknameAccepted(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String str = raw;
        if (!StringsKt.isBlank(str)) {
            if (!Intrinsics.areEqual(nickname(raw), new Regex("\\s+").replace(StringsKt.trim((CharSequence) str).toString(), StringUtils.SPACE))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence styleLines$lambda$4(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = INSTANCE.getStyleText().get(key);
        if (str != null) {
            return "- " + ((Object) str);
        }
        throw new IllegalStateException(("missing persona style " + key).toString());
    }

    public final String styleLines$core(PersonaStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        return CollectionsKt.joinToString$default(style.keys$core(), StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.prompt.PersonaPrompt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PersonaPrompt.styleLines$lambda$4((String) obj);
            }
        }, 30, null);
    }

    public final Set<String> getStyleKeys$core() {
        return getStyleText().keySet();
    }

    public final String escapeName$core(String name) throws IOException {
        Intrinsics.checkNotNullParameter(name, "name");
        String strReplace = NEWLINES.replace(StringsKt.trim((CharSequence) name).toString(), StringUtils.SPACE);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strReplace.length(); i++) {
            char cCharAt = strReplace.charAt(i);
            if (!Character.isISOControl(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.take(BIDI.replace(sb.toString(), ""), 40), "&", "&amp;", false, 4, (Object) null), "<", "&lt;", false, 4, (Object) null), LearnRunner.MERGE_INTO, "&gt;", false, 4, (Object) null), "\"", "&quot;", false, 4, (Object) null);
    }

    public final String cleanBody$core(String body) throws IOException {
        Intrinsics.checkNotNullParameter(body, "body");
        String string = StringsKt.trim((CharSequence) body).toString();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < string.length(); i++) {
            char cCharAt = string.charAt(i);
            if (!Character.isISOControl(cCharAt) || cCharAt == '\n' || cCharAt == '\t') {
                sb.append(cCharAt);
            }
        }
        return TokenEstimate.clip$default(TokenEstimate.INSTANCE, TAG_LIKE.replace(BIDI.replace(sb.toString(), ""), new Function1() { // from class: com.wangzan101.mika.core.prompt.PersonaPrompt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PersonaPrompt.cleanBody$lambda$7((MatchResult) obj);
            }
        }), 3000, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence cleanBody$lambda$7(MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return new Regex("[>＞]").replace(new Regex("[<＜]").replace(m.getValue(), "&lt;"), "&gt;");
    }
}
