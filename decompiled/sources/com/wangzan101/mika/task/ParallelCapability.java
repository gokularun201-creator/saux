package com.wangzan101.mika.task;

import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ParallelCapability.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/task/ParallelCapability;", "", "<init>", "()V", "MIN_SDK", "", "DEFAULT_MAX", "MAX", "SECOND_DISPLAY_FAILED", "", "getSECOND_DISPLAY_FAILED", "()Ljava/lang/String;", "detect", "Lcom/wangzan101/mika/task/ParallelLimit;", "sdk", "lowRam", "", "userMax", "secondDisplayFailed", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ParallelCapability {
    public static final int $stable = 0;
    public static final int DEFAULT_MAX = 2;
    public static final ParallelCapability INSTANCE = new ParallelCapability();
    private static final int MAX = 3;
    public static final int MIN_SDK = 34;

    private ParallelCapability() {
    }

    public final String getSECOND_DISPLAY_FAILED() {
        return UiTextKt.tr(R.string.parallel_second_display_failed, new Object[0]);
    }

    public final ParallelLimit detect(int sdk, boolean lowRam, int userMax, boolean secondDisplayFailed) {
        if (sdk < 34) {
            return new ParallelLimit(1, UiTextKt.tr(R.string.parallel_needs_14, new Object[0]));
        }
        if (lowRam) {
            return new ParallelLimit(1, UiTextKt.tr(R.string.parallel_low_ram, new Object[0]));
        }
        if (secondDisplayFailed) {
            return new ParallelLimit(1, getSECOND_DISPLAY_FAILED());
        }
        return new ParallelLimit(RangesKt.coerceIn(userMax, 1, 3), null);
    }
}
