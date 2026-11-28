package com.wangzan101.mika.voicecall;

import java.io.IOException;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceCallRequest.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002\u001a\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003H\u0002\u001a\u0018\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"ECHO_WINDOW_CAPACITY_CHARS", "", "normalizeForMatch", "", "text", "ECHO_MIN_CHARS", "ECHO_COVER_RATIO", "", "isMostlyEcho", "", "turn", "echo", "longestCommonRun", "a", "b", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VoiceCallRequestKt {
    private static final double ECHO_COVER_RATIO = 0.8d;
    private static final int ECHO_MIN_CHARS = 4;
    public static final int ECHO_WINDOW_CAPACITY_CHARS = 500;

    /* JADX INFO: Access modifiers changed from: private */
    public static final String normalizeForMatch(String str) throws IOException {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str2 = lowerCase;
        StringBuilder sb = new StringBuilder();
        int length = str2.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str2.charAt(i);
            if (Character.isLetterOrDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isMostlyEcho(String str, String str2) {
        int iLongestCommonRun;
        return str.length() >= 4 && str2.length() != 0 && (iLongestCommonRun = longestCommonRun(str, str2)) >= 4 && ((double) iLongestCommonRun) >= ((double) str.length()) * ECHO_COVER_RATIO;
    }

    private static final int longestCommonRun(String str, String str2) {
        int[] iArr = new int[str2.length() + 1];
        int length = str.length();
        int i = 0;
        if (1 <= length) {
            int i2 = 1;
            while (true) {
                int[] iArr2 = new int[str2.length() + 1];
                int length2 = str2.length();
                if (1 <= length2) {
                    int i3 = 1;
                    while (true) {
                        int i4 = i3 - 1;
                        if (str.charAt(i2 - 1) == str2.charAt(i4)) {
                            int i5 = iArr[i4] + 1;
                            iArr2[i3] = i5;
                            if (i5 > i) {
                                i = i5;
                            }
                        }
                        if (i3 == length2) {
                            break;
                        }
                        i3++;
                    }
                }
                if (i2 == length) {
                    break;
                }
                i2++;
                iArr = iArr2;
            }
        }
        return i;
    }
}
