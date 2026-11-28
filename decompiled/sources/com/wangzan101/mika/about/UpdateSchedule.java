package com.wangzan101.mika.about;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;

/* JADX INFO: compiled from: UpdateChecker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/about/UpdateSchedule;", "", "<init>", "()V", "MIN_GAP_MS", "", "due", "", "lastAttempt", MainScreenWatch.KEY_NOW, "(Ljava/lang/Long;J)Z", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpdateSchedule {
    public static final int $stable = 0;
    public static final UpdateSchedule INSTANCE = new UpdateSchedule();
    public static final long MIN_GAP_MS = 120000;

    private UpdateSchedule() {
    }

    public final boolean due(Long lastAttempt, long now) {
        return lastAttempt == null || now - lastAttempt.longValue() >= 120000 || now < lastAttempt.longValue();
    }
}
