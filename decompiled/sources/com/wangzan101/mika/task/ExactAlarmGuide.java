package com.wangzan101.mika.task;

import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: TriggerRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bR\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/task/ExactAlarmGuide;", "", "<init>", "()V", "TITLE", "", "getTITLE", "()Ljava/lang/String;", "BODY", "getBODY", "shouldPrompt", "", "granted", "prompted", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExactAlarmGuide {
    public static final int $stable = 0;
    public static final ExactAlarmGuide INSTANCE = new ExactAlarmGuide();

    public final boolean shouldPrompt(boolean granted, boolean prompted) {
        return (granted || prompted) ? false : true;
    }

    private ExactAlarmGuide() {
    }

    public final String getTITLE() {
        return UiTextKt.tr(R.string.trigger_alarm_title, new Object[0]);
    }

    public final String getBODY() {
        return UiTextKt.tr(R.string.trigger_alarm_body, new Object[0]);
    }
}
