package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.agent.AttachedPage;
import com.wangzan101.mika.core.agent.QuoteMessage;
import com.wangzan101.mika.core.screen.user.UserScreen;
import com.wangzan101.mika.core.screen.user.UserScreenMessage;
import com.wangzan101.mika.i18n.UiTextKt;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenMessage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0016\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ScreenCopy;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "BLOCKED", "getBLOCKED", "CAMERA", "getCAMERA", "REMOVE", "getREMOVE", "SEND_SCREEN", "getSEND_SCREEN", "CLOCK", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "clock", MainScreenWatch.KEY_AT, "", "zone", "Ljava/time/ZoneId;", "tag", "screen", "Lcom/wangzan101/mika/core/screen/user/UserScreen;", "detail", "plain", "raw", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenCopy {
    public static final ScreenCopy INSTANCE = new ScreenCopy();
    private static final DateTimeFormatter CLOCK = DateTimeFormatter.ofPattern("HH:mm");
    public static final int $stable = 8;

    private ScreenCopy() {
    }

    public final String getTAG() {
        return UiTextKt.tr(R.string.screen_tag, new Object[0]);
    }

    public final String getBLOCKED() {
        return UiTextKt.tr(R.string.screen_blocked, new Object[0]);
    }

    public final String getCAMERA() {
        return UiTextKt.tr(R.string.screen_camera, new Object[0]);
    }

    public final String getREMOVE() {
        return UiTextKt.tr(R.string.screen_remove, new Object[0]);
    }

    public final String getSEND_SCREEN() {
        return UiTextKt.tr(R.string.screen_send, new Object[0]);
    }

    public static /* synthetic */ String clock$default(ScreenCopy screenCopy, long j, ZoneId zoneId, int i, Object obj) {
        if ((i & 2) != 0) {
            zoneId = ZoneId.systemDefault();
        }
        return screenCopy.clock(j, zoneId);
    }

    public final String clock(long at, ZoneId zone) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        String str = CLOCK.format(Instant.ofEpochMilli(at).atZone(zone));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String tag(UserScreen screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        return getTAG() + " · " + screen.getApp() + " · " + clock$default(this, screen.getTakenAt(), null, 2, null);
    }

    public final String detail(UserScreen screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        return screen.getApp() + " · " + clock$default(this, screen.getTakenAt(), null, 2, null);
    }

    public final String plain(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String strWords = QuoteMessage.INSTANCE.words(AttachedPage.INSTANCE.words(raw));
        UserScreenMessage.Parsed parsed = UserScreenMessage.INSTANCE.parse(strWords);
        if (!parsed.getHasScreen()) {
            return strWords;
        }
        String words = parsed.getWords();
        if (words.length() == 0) {
            words = INSTANCE.getTAG();
        }
        return words;
    }
}
