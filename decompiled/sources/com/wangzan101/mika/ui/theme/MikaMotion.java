package com.wangzan101.mika.ui.theme;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.Easing;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\r0\f\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\r0\f\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/ui/theme/MikaMotion;", "", "<init>", "()V", "PAGE_MS", "", "SWITCH_MS", "Decelerate", "Landroidx/compose/animation/core/Easing;", "getDecelerate", "()Landroidx/compose/animation/core/Easing;", "page", "Landroidx/compose/animation/core/AnimationSpec;", ExifInterface.GPS_DIRECTION_TRUE, "reduceMotion", "", "switch", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MikaMotion {
    public static final int $stable = 0;
    public static final int PAGE_MS = 220;
    public static final int SWITCH_MS = 200;
    public static final MikaMotion INSTANCE = new MikaMotion();
    private static final Easing Decelerate = new CubicBezierEasing(0.0f, 0.0f, 0.2f, 1.0f);

    private MikaMotion() {
    }

    public final Easing getDecelerate() {
        return Decelerate;
    }

    public final <T> AnimationSpec<T> page(boolean reduceMotion) {
        return reduceMotion ? AnimationSpecKt.snap$default(0, 1, null) : AnimationSpecKt.tween$default(PAGE_MS, 0, Decelerate, 2, null);
    }

    /* JADX INFO: renamed from: switch, reason: not valid java name */
    public final <T> AnimationSpec<T> m9227switch(boolean reduceMotion) {
        return reduceMotion ? AnimationSpecKt.snap$default(0, 1, null) : AnimationSpecKt.tween$default(200, 0, Decelerate, 2, null);
    }
}
