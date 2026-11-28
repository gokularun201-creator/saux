package com.wangzan101.mika.ui;

import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: Navigation.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/ui/NavAnim;", "", "<init>", "()V", "MS", "", "PARALLAX", "EASE", "Landroidx/compose/animation/core/Easing;", "getEASE", "()Landroidx/compose/animation/core/Easing;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class NavAnim {
    public static final int MS = 280;
    public static final int PARALLAX = 4;
    public static final NavAnim INSTANCE = new NavAnim();
    private static final Easing EASE = EasingKt.getFastOutSlowInEasing();

    private NavAnim() {
    }

    public final Easing getEASE() {
        return EASE;
    }
}
