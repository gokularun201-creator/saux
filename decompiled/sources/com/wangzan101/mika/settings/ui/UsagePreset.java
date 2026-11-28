package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.model.usage.UsageRange;
import com.wangzan101.mika.i18n.UiTextKt;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: UsageScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000ej\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/settings/ui/UsagePreset;", "", "labelRes", "", "<init>", "(Ljava/lang/String;II)V", "Day", "Week", "Month", "Quarter", "Custom", "label", "", "getLabel", "()Ljava/lang/String;", "range", "Lcom/wangzan101/mika/core/model/usage/UsageRange;", MainScreenWatch.KEY_FROM, "Ljava/time/LocalDate;", "to", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum UsagePreset {
    Day(R.string.usage_24h),
    Week(R.string.usage_7d),
    Month(R.string.usage_30d),
    Quarter(R.string.usage_90d),
    Custom(R.string.usage_custom);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int labelRes;

    /* JADX INFO: compiled from: UsageScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UsagePreset.values().length];
            try {
                iArr[UsagePreset.Day.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UsagePreset.Week.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UsagePreset.Month.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[UsagePreset.Quarter.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[UsagePreset.Custom.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<UsagePreset> getEntries() {
        return $ENTRIES;
    }

    UsagePreset(int i) {
        this.labelRes = i;
    }

    public final String getLabel() {
        return UiTextKt.tr(this.labelRes, new Object[0]);
    }

    public final UsageRange range(LocalDate from, LocalDate to) {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return UsageRange.Last24Hours.INSTANCE;
        }
        if (i == 2) {
            return new UsageRange.LastDays(7);
        }
        if (i == 3) {
            return new UsageRange.LastDays(30);
        }
        if (i == 4) {
            return new UsageRange.LastDays(90);
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return (from == null || to == null) ? new UsageRange.LastDays(7) : new UsageRange.Custom(from, to);
    }
}
