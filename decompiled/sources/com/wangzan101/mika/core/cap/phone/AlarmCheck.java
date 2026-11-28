package com.wangzan101.mika.core.cap.phone;

import androidx.core.os.EnvironmentCompat;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.SystemActionResult;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SystemActionTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0010H\u0002¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/AlarmCheck;", "", "<init>", "()V", "of", "Lcom/wangzan101/mika/core/cap/phone/AlarmCheck$Status;", "hour", "", "minute", "res", "Lcom/wangzan101/mika/core/screen/uistate/SystemActionResult;", "zone", "Ljava/time/ZoneId;", MainScreenWatch.KEY_NOW, "", "nextOccurrence", "Ljava/time/ZonedDateTime;", "Status", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AlarmCheck {
    public static final AlarmCheck INSTANCE = new AlarmCheck();

    /* JADX INFO: compiled from: SystemActionTools.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/AlarmCheck$Status;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", "VERIFIED", "EARLIER_FIRST", "NOT_SEEN", "UNKNOWN", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Status {
        VERIFIED("verified"),
        EARLIER_FIRST("earlier_alarm_first"),
        NOT_SEEN("not_seen"),
        UNKNOWN(EnvironmentCompat.MEDIA_UNKNOWN);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String wire;

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        Status(String str) {
            this.wire = str;
        }

        public final String getWire() {
            return this.wire;
        }
    }

    private AlarmCheck() {
    }

    public static /* synthetic */ Status of$default(AlarmCheck alarmCheck, int i, int i2, SystemActionResult systemActionResult, ZoneId zoneId, long j, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            zoneId = ZoneId.systemDefault();
        }
        ZoneId zoneId2 = zoneId;
        if ((i3 & 16) != 0) {
            j = System.currentTimeMillis();
        }
        return alarmCheck.of(i, i2, systemActionResult, zoneId2, j);
    }

    public final Status of(int hour, int minute, SystemActionResult res, ZoneId zone, long now) {
        Intrinsics.checkNotNullParameter(res, "res");
        Intrinsics.checkNotNullParameter(zone, "zone");
        if (!res.getAlarmReadable()) {
            return Status.UNKNOWN;
        }
        Long nextAlarmAfter = res.getNextAlarmAfter();
        if (nextAlarmAfter == null) {
            return Status.NOT_SEEN;
        }
        long jLongValue = nextAlarmAfter.longValue();
        ZonedDateTime zonedDateTimeAtZone = Instant.ofEpochMilli(jLongValue).atZone(zone);
        if (zonedDateTimeAtZone.getHour() == hour && zonedDateTimeAtZone.getMinute() == minute) {
            return Status.VERIFIED;
        }
        ZonedDateTime zonedDateTimeAtZone2 = Instant.ofEpochMilli(now).atZone(zone);
        Intrinsics.checkNotNullExpressionValue(zonedDateTimeAtZone2, "atZone(...)");
        return jLongValue < nextOccurrence(hour, minute, zonedDateTimeAtZone2) ? Status.EARLIER_FIRST : Status.NOT_SEEN;
    }

    private final long nextOccurrence(int hour, int minute, ZonedDateTime now) {
        ZonedDateTime zonedDateTimeWithNano = now.withHour(hour).withMinute(minute).withSecond(0).withNano(0);
        if (!zonedDateTimeWithNano.isAfter(now)) {
            zonedDateTimeWithNano = zonedDateTimeWithNano.plusDays(1L);
        }
        return zonedDateTimeWithNano.toInstant().toEpochMilli();
    }
}
