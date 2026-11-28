package com.wangzan101.mika.core.frontdesk;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: DeskLines.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t\u001a\u0012\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\t\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"DESK_LINE_MAX_CHARS", "", "DESK_RESULT_MAX_CHARS", "DESK_SEED_LATEST_MAX_CHARS", "COORDINATE_PATTERN", "Lkotlin/text/Regex;", "QUOTED_PATTERN", "WHITESPACE_RUN", "stripDetails", "", "text", "deskLine", "narration", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DeskLinesKt {
    public static final int DESK_LINE_MAX_CHARS = 40;
    public static final int DESK_RESULT_MAX_CHARS = 1800;
    public static final int DESK_SEED_LATEST_MAX_CHARS = 12000;
    private static final Regex COORDINATE_PATTERN = new Regex("[\\[\\(（【]\\s*\\d+\\s*[,，、]\\s*\\d+\\s*[\\]\\)）】]");
    private static final Regex QUOTED_PATTERN = new Regex("「[^」]*」|『[^』]*』|《[^》]*》|【[^】]*】|\"[^\"]*\"|“[^”]*”|‘[^’]*’|(?<![\\p{L}\\p{N}])'[^']*'(?![\\p{L}\\p{N}])");
    private static final Regex WHITESPACE_RUN = new Regex("\\s+");

    public static final String stripDetails(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return StringsKt.trim((CharSequence) WHITESPACE_RUN.replace(COORDINATE_PATTERN.replace(QUOTED_PATTERN.replace(text, ""), ""), StringUtils.SPACE)).toString();
    }

    public static final String deskLine(String str) {
        String strTake;
        if (str == null || (strTake = StringsKt.take(stripDetails(str), 40)) == null) {
            return null;
        }
        String str2 = strTake;
        return StringsKt.isBlank(str2) ? null : str2;
    }
}
