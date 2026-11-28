package com.wangzan101.mika.teach;

import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.wangzan101.mika.cap.phone.a11y.OverlayHost;
import com.wangzan101.mika.cap.phone.a11y.OverlayPlacement;
import com.wangzan101.mika.cap.phone.a11y.OverlayWindow;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.core.learn.teach.TeachPhase;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: TeachChip.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\rJ\u0006\u0010\u0014\u001a\u00020\u0004J\b\u0010\u0015\u001a\u00020\u0004H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/teach/TeachChip;", "", "onPause", "Lkotlin/Function0;", "", "onResume", "onEnd", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "main", "Landroid/os/Handler;", "phase", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/core/learn/teach/TeachPhase;", "window", "Lcom/wangzan101/mika/cap/phone/a11y/OverlayWindow;", "visible", "", "show", "target", "hide", "hideOnMain", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TeachChip {
    public static final int $stable = 8;
    private final Handler main;
    private final Function0<Unit> onEnd;
    private final Function0<Unit> onPause;
    private final Function0<Unit> onResume;
    private final MutableStateFlow<TeachPhase> phase;
    private OverlayWindow window;

    public TeachChip(Function0<Unit> onPause, Function0<Unit> onResume, Function0<Unit> onEnd) {
        Intrinsics.checkNotNullParameter(onPause, "onPause");
        Intrinsics.checkNotNullParameter(onResume, "onResume");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        this.onPause = onPause;
        this.onResume = onResume;
        this.onEnd = onEnd;
        this.main = new Handler(Looper.getMainLooper());
        this.phase = StateFlowKt.MutableStateFlow(TeachPhase.Paused);
    }

    public final boolean visible() {
        OverlayWindow overlayWindow = this.window;
        return overlayWindow != null && overlayWindow.getIsOpen();
    }

    public final boolean show(TeachPhase target) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            return false;
        }
        if (target != TeachPhase.Recording && target != TeachPhase.Paused) {
            hideOnMain();
            return false;
        }
        this.phase.setValue(target);
        OverlayWindow overlayWindow = this.window;
        if (overlayWindow != null && overlayWindow.getIsOpen()) {
            return true;
        }
        ScreenAccessibility value = ScreenAccessibility.INSTANCE.getInstance().getValue();
        if (value == null) {
            return false;
        }
        OverlayWindow overlayWindowOpen$default = OverlayHost.open$default(value.overlays(), new OverlayPlacement(49, 0, value.overlays().area().getInsetTop() + ((int) (8 * value.getResources().getDisplayMetrics().density)), 2, null), null, false, false, ComposableLambdaKt.composableLambdaInstance(1217895018, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.teach.TeachChip$show$opened$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1217895018, i, -1, "com.wangzan101.mika.teach.TeachChip.show.<anonymous> (TeachChip.kt:59)");
                }
                TeachChipKt.TeachChipBar(this.this$0.phase, this.this$0.onPause, this.this$0.onResume, this.this$0.onEnd, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), 14, null);
        if (overlayWindowOpen$default == null) {
            return false;
        }
        this.window = overlayWindowOpen$default;
        return overlayWindowOpen$default.getIsOpen();
    }

    public final void hide() {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            hideOnMain();
        } else {
            this.main.post(new Runnable() { // from class: com.wangzan101.mika.teach.TeachChip$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.hideOnMain();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideOnMain() {
        OverlayWindow overlayWindow = this.window;
        if (overlayWindow != null) {
            overlayWindow.close();
        }
        this.window = null;
    }
}
