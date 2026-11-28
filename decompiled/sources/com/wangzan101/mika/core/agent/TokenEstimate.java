package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TokenEstimate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J\u0014\u0010\u000b\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ%\u0010\u000f\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005¢\u0006\u0002\u0010\u0013J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0018J \u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u0018J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0005H\u0002J\u0010\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\u0010\u0012\f\u0012\n !*\u0004\u0018\u00010 0 0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/core/agent/TokenEstimate;", "", "<init>", "()V", "IMAGE_TOKENS", "", "PIXELS_PER_TOKEN", "", "image", "width", "height", "of", "messages", "", "Lcom/wangzan101/mika/core/model/Message;", "calibrated", "previous", "estimated", "actual", "(Ljava/lang/Double;II)D", "MIN_SCALE", "MAX_SCALE", "SMOOTHING", "text", "", "clip", "maxTokens", "hint", "WIDE_SCRIPTS", "", "Ljava/lang/Character$UnicodeScript;", "WIDE_BLOCKS", "Ljava/lang/Character$UnicodeBlock;", "kotlin.jvm.PlatformType", "wide", "", "cp", "chars", "s", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TokenEstimate {
    private static final int IMAGE_TOKENS = 1000;
    public static final double MAX_SCALE = 3.0d;
    public static final double MIN_SCALE = 0.5d;
    public static final double PIXELS_PER_TOKEN = 750.0d;
    private static final double SMOOTHING = 0.3d;
    public static final TokenEstimate INSTANCE = new TokenEstimate();
    private static final Set<Character.UnicodeScript> WIDE_SCRIPTS = SetsKt.setOf((Object[]) new Character.UnicodeScript[]{Character.UnicodeScript.HAN, Character.UnicodeScript.HIRAGANA, Character.UnicodeScript.KATAKANA, Character.UnicodeScript.HANGUL});
    private static final Set<Character.UnicodeBlock> WIDE_BLOCKS = SetsKt.setOf((Object[]) new Character.UnicodeBlock[]{Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION, Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS});

    private TokenEstimate() {
    }

    public final int image(int width, int height) {
        if (width <= 0 || height <= 0) {
            return 1000;
        }
        return (int) Math.ceil((((long) width) * ((long) height)) / 750.0d);
    }

    public final int of(List<Message> messages) {
        double dChars;
        Intrinsics.checkNotNullParameter(messages, "messages");
        Iterator<Message> it = messages.iterator();
        int iImage = 0;
        double dChars2 = 0.0d;
        while (it.hasNext()) {
            for (Part part : it.next().getParts()) {
                if (part instanceof Part.Image) {
                    Part.Image image = (Part.Image) part;
                    iImage += image(image.getWidth(), image.getHeight());
                } else {
                    if (part instanceof Part.Text) {
                        dChars = chars(((Part.Text) part).getText());
                    } else if (part instanceof Part.Thinking) {
                        dChars = chars(((Part.Thinking) part).getText());
                    } else if (part instanceof Part.ToolCall) {
                        Part.ToolCall toolCall = (Part.ToolCall) part;
                        dChars2 += chars(toolCall.getName()) + chars(toolCall.getArgsJson());
                    } else {
                        if (!(part instanceof Part.ToolResult)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        dChars = chars(((Part.ToolResult) part).getContent());
                    }
                    dChars2 += dChars;
                }
            }
        }
        return iImage + ((int) Math.ceil(dChars2));
    }

    public final double calibrated(Double previous, int estimated, int actual) {
        if (estimated <= 0 || actual <= 0) {
            if (previous != null) {
                return previous.doubleValue();
            }
            return 1.0d;
        }
        double dDoubleValue = ((double) actual) / ((double) estimated);
        if (previous != null) {
            dDoubleValue = (dDoubleValue * 0.3d) + (previous.doubleValue() * 0.7d);
        }
        return RangesKt.coerceIn(dDoubleValue, 0.5d, 3.0d);
    }

    public final int of(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return (int) Math.ceil(chars(text));
    }

    public static /* synthetic */ String clip$default(TokenEstimate tokenEstimate, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = "…";
        }
        return tokenEstimate.clip(str, i, str2);
    }

    public final String clip(String text, int maxTokens, String hint) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(hint, "hint");
        if (maxTokens <= 0 || text.length() == 0) {
            return "";
        }
        if (of(text) <= maxTokens) {
            return text;
        }
        int iOf = maxTokens - of(hint);
        if (iOf <= 0) {
            return hint;
        }
        int length = text.length();
        int i = 0;
        while (i < length) {
            int i2 = ((i + length) + 1) / 2;
            String strSubstring = text.substring(0, i2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (of(strSubstring) <= iOf) {
                i = i2;
            } else {
                length = i2 - 1;
            }
        }
        if (1 <= i && i < text.length() && Character.isHighSurrogate(text.charAt(i - 1)) && Character.isLowSurrogate(text.charAt(i))) {
            i--;
        }
        String strSubstring2 = text.substring(0, i);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2 + hint;
    }

    private final boolean wide(int cp) {
        return WIDE_SCRIPTS.contains(Character.UnicodeScript.of(cp)) || WIDE_BLOCKS.contains(Character.UnicodeBlock.of(cp));
    }

    private final double chars(String s) {
        int iCharCount = 0;
        int i = 0;
        int i2 = 0;
        while (iCharCount < s.length()) {
            int iCodePointAt = s.codePointAt(iCharCount);
            if (wide(iCodePointAt)) {
                i++;
            } else {
                i2++;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return (((double) i) * 0.75d) + (((double) i2) / 4.0d);
    }
}
