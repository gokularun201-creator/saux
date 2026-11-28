package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.core.cap.web.KeptPageClose;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.i18n.UiTextKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: KeptPageCopy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/chat/ui/KeptPageCopy;", "", "<init>", "()V", "duration", "", "ms", "", "closesIn", HelperHandoff.KEY_REASON, "wire", "closedNote", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KeptPageCopy {
    public static final int $stable = 0;
    public static final KeptPageCopy INSTANCE = new KeptPageCopy();

    /* JADX INFO: compiled from: KeptPageCopy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KeptPageClose.values().length];
            try {
                iArr[KeptPageClose.Expired.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KeptPageClose.Memory.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KeptPageClose.Crashed.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[KeptPageClose.User.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[KeptPageClose.Replaced.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[KeptPageClose.AppExit.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private KeptPageCopy() {
    }

    public final String duration(long ms) {
        long jCoerceAtLeast = RangesKt.coerceAtLeast((RangesKt.coerceAtLeast(ms, 0L) + ((long) 59999)) / ((long) 60000), 1L);
        long j = 60;
        int i = (int) (jCoerceAtLeast / j);
        int i2 = (int) (jCoerceAtLeast % j);
        if (i == 0) {
            return UiTextKt.tr(R.string.kept_m, Integer.valueOf(i2));
        }
        if (i2 == 0) {
            return UiTextKt.tr(R.string.kept_h, Integer.valueOf(i));
        }
        return UiTextKt.tr(R.string.kept_hm, Integer.valueOf(i), Integer.valueOf(i2));
    }

    public final String closesIn(long ms) {
        return duration(ms);
    }

    public final String reason(String wire) {
        KeptPageClose keptPageCloseOf = KeptPageClose.INSTANCE.of(wire);
        switch (keptPageCloseOf == null ? -1 : WhenMappings.$EnumSwitchMapping$0[keptPageCloseOf.ordinal()]) {
            case -1:
            case 6:
                return UiTextKt.tr(R.string.kept_reason_app_exit, new Object[0]);
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return UiTextKt.tr(R.string.kept_reason_expired, new Object[0]);
            case 2:
                return UiTextKt.tr(R.string.kept_reason_memory, new Object[0]);
            case 3:
                return UiTextKt.tr(R.string.kept_reason_crashed, new Object[0]);
            case 4:
                return UiTextKt.tr(R.string.kept_reason_user, new Object[0]);
            case 5:
                return UiTextKt.tr(R.string.kept_reason_replaced, new Object[0]);
        }
    }

    public final String closedNote(String wire) {
        return KeptPageClose.INSTANCE.of(wire) == null ? UiTextKt.tr(R.string.kept_closed_plain, new Object[0]) : UiTextKt.tr(R.string.kept_closed_note, reason(wire));
    }
}
