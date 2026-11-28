package com.wangzan101.mika.capsule.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.capsule.CapsuleCardScale;
import com.wangzan101.mika.capsule.CapsuleMode;
import com.wangzan101.mika.i18n.UiTextKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001bR\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/capsule/ui/CapsuleSettingsCopy;", "", "<init>", "()V", "TITLE", "", "getTITLE", "()Ljava/lang/String;", "SUBTITLE", "getSUBTITLE", "FOOTNOTE", "getFOOTNOTE", "BACKGROUND", "getBACKGROUND", "IDLE_OPACITY", "getIDLE_OPACITY", "IDLE_OPACITY_DETAIL", "getIDLE_OPACITY_DETAIL", "CARD_SIZE", "getCARD_SIZE", "CARD_SIZE_DETAIL", "getCARD_SIZE_DETAIL", "scaleLabel", "scale", "Lcom/wangzan101/mika/capsule/CapsuleCardScale;", "label", "mode", "Lcom/wangzan101/mika/capsule/CapsuleMode;", "detail", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CapsuleSettingsCopy {
    public static final int $stable = 0;
    public static final CapsuleSettingsCopy INSTANCE = new CapsuleSettingsCopy();

    /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[CapsuleCardScale.values().length];
            try {
                iArr[CapsuleCardScale.Small.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CapsuleCardScale.Normal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CapsuleCardScale.Large.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CapsuleCardScale.XLarge.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CapsuleMode.values().length];
            try {
                iArr2[CapsuleMode.Off.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[CapsuleMode.DuringTasks.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[CapsuleMode.Always.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private CapsuleSettingsCopy() {
    }

    public final String getTITLE() {
        return UiTextKt.tr(R.string.capsule_settings_title, new Object[0]);
    }

    public final String getSUBTITLE() {
        return UiTextKt.tr(R.string.capsule_settings_sub, new Object[0]);
    }

    public final String getFOOTNOTE() {
        return UiTextKt.tr(R.string.capsule_settings_foot, new Object[0]);
    }

    public final String getBACKGROUND() {
        return UiTextKt.tr(R.string.capsule_settings_background, new Object[0]);
    }

    public final String getIDLE_OPACITY() {
        return UiTextKt.tr(R.string.capsule_idle_opacity, new Object[0]);
    }

    public final String getIDLE_OPACITY_DETAIL() {
        return UiTextKt.tr(R.string.capsule_idle_opacity_detail, new Object[0]);
    }

    public final String getCARD_SIZE() {
        return UiTextKt.tr(R.string.capsule_card_size, new Object[0]);
    }

    public final String getCARD_SIZE_DETAIL() {
        return UiTextKt.tr(R.string.capsule_card_size_detail, new Object[0]);
    }

    public final String scaleLabel(CapsuleCardScale scale) {
        Intrinsics.checkNotNullParameter(scale, "scale");
        int i = WhenMappings.$EnumSwitchMapping$0[scale.ordinal()];
        if (i == 1) {
            return UiTextKt.tr(R.string.capsule_card_size_small, new Object[0]);
        }
        if (i == 2) {
            return UiTextKt.tr(R.string.capsule_card_size_normal, new Object[0]);
        }
        if (i == 3) {
            return UiTextKt.tr(R.string.capsule_card_size_large, new Object[0]);
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(R.string.capsule_card_size_xlarge, new Object[0]);
    }

    public final String label(CapsuleMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        int i = WhenMappings.$EnumSwitchMapping$1[mode.ordinal()];
        if (i == 1) {
            return UiTextKt.tr(R.string.capsule_mode_off, new Object[0]);
        }
        if (i == 2) {
            return UiTextKt.tr(R.string.capsule_mode_tasks, new Object[0]);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(R.string.capsule_mode_always, new Object[0]);
    }

    public final String detail(CapsuleMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        int i = WhenMappings.$EnumSwitchMapping$1[mode.ordinal()];
        if (i == 1) {
            return UiTextKt.tr(R.string.capsule_mode_off_detail, new Object[0]);
        }
        if (i == 2) {
            return UiTextKt.tr(R.string.capsule_mode_tasks_detail, new Object[0]);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(R.string.capsule_mode_always_detail, new Object[0]);
    }
}
