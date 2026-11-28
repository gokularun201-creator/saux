package com.wangzan101.mika.capsule;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import com.wangzan101.mika.cap.phone.a11y.OverlayArea;
import com.wangzan101.mika.cap.phone.a11y.OverlayDrag;
import com.wangzan101.mika.cap.phone.a11y.OverlayHold;
import com.wangzan101.mika.cap.phone.a11y.OverlayHost;
import com.wangzan101.mika.cap.phone.a11y.OverlayPlacement;
import com.wangzan101.mika.cap.phone.a11y.OverlayWindow;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.ui.theme.ThemeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CapsuleLayout.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a)\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0002\u0010\u0007\u001a\u000e\u0010\b\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000\u001a\f\u0010\t\u001a\u00020\u0006*\u00020\u0002H\u0000\u001a\f\u0010\n\u001a\u00020\u0004*\u00020\u0002H\u0000\u001a\f\u0010\u000b\u001a\u00020\f*\u00020\u0002H\u0000\u001a\f\u0010\r\u001a\u00020\f*\u00020\u0002H\u0000\u001a\u0014\u0010\u000e\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0001H\u0000\u001a\f\u0010\u0010\u001a\u00020\f*\u00020\u0002H\u0000\u001a\u0014\u0010\u0011\u001a\u00020\f*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0000\u001a$\u0010\u0014\u001a\u00020\f*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0000\u001a\f\u0010\u0018\u001a\u00020\f*\u00020\u0002H\u0000¨\u0006\u0019"}, d2 = {"area", "Lcom/wangzan101/mika/capsule/DockArea;", "Lcom/wangzan101/mika/capsule/CapsuleController;", "ime", "", MainScreenWatch.KEY_AT, "", "(Lcom/wangzan101/mika/capsule/CapsuleController;ZLjava/lang/Integer;)Lcom/wangzan101/mika/capsule/DockArea;", "cardArea", "room", "isBar", "place", "", "placeCard", "cardFull", "base", "applyDrag", "onHandle", "r", "Landroid/graphics/Rect;", "snapTo", "fromX", "y", "toX", "swapSide", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CapsuleLayoutKt {
    public static final DockArea area(CapsuleController capsuleController, boolean z, Integer num) {
        OverlayHost overlayHostOverlays;
        OverlayArea overlayAreaArea;
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        ScreenAccessibility windowOn = capsuleController.getWindowOn();
        if (windowOn == null || (overlayHostOverlays = windowOn.overlays()) == null || (overlayAreaArea = overlayHostOverlays.area()) == null) {
            return null;
        }
        int iRoom = room(capsuleController);
        DockArea dockAreaOf = DockArea.INSTANCE.of(overlayAreaArea, capsuleController.dp$app_release(12), capsuleController.dp$app_release(8), iRoom);
        return z ? dockAreaOf.above(num, capsuleController.dp$app_release(8), iRoom) : dockAreaOf;
    }

    public static /* synthetic */ DockArea area$default(CapsuleController capsuleController, boolean z, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            num = capsuleController.getImeTop();
        }
        return area(capsuleController, z, num);
    }

    public static final DockArea cardArea(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        return area$default(capsuleController, false, capsuleController.getCardImeTop(), 1, null);
    }

    public static final int room(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        return capsuleController.dp$app_release((int) CapsuleContentKt.getCapsuleShadowRoom());
    }

    public static final boolean isBar(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        CapsuleView.Shown view$app_release = capsuleController.getView$app_release();
        return (view$app_release != null ? view$app_release.getKind() : null) == CapsuleKind.HandedOver;
    }

    public static final void place(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        OverlayWindow window = capsuleController.getWindow();
        if (window == null || capsuleController.getDragging()) {
            return;
        }
        ValueAnimator snap = capsuleController.getSnap();
        if (snap == null || !snap.isRunning()) {
            DockArea dockAreaArea$default = area$default(capsuleController, false, null, 3, null);
            if (dockAreaArea$default == null) {
                return;
            }
            placeCard(capsuleController);
            int iCoerceAtLeast = RangesKt.coerceAtLeast(window.getHeight(), capsuleController.dp$app_release(56));
            if (isBar(capsuleController)) {
                capsuleController.setPlacedY$app_release(CapsuleDocking.INSTANCE.fitY(CapsuleDocking.INSTANCE.y(capsuleController.getBarFraction(), dockAreaArea$default, capsuleController.dp$app_release(64)), dockAreaArea$default, iCoerceAtLeast));
                window.place(new OverlayPlacement(49, 0, capsuleController.getPlacedY()));
                return;
            }
            CapsuleDock dock$app_release = capsuleController.getDock$app_release();
            DockArea dockAreaArea$default2 = area$default(capsuleController, false, null, 2, null);
            if (dockAreaArea$default2 == null) {
                dockAreaArea$default2 = dockAreaArea$default;
            }
            capsuleController.setPlacedY$app_release(CapsuleDocking.INSTANCE.fitY(CapsuleDocking.INSTANCE.fitY(CapsuleDocking.INSTANCE.y(dock$app_release.getFraction(), dockAreaArea$default2, capsuleController.dp$app_release(56)), dockAreaArea$default2, iCoerceAtLeast), dockAreaArea$default, iCoerceAtLeast));
            window.place(new OverlayPlacement((dock$app_release.getSide() != DockSide.Left ? 5 : 3) | 48, capsuleController.getEdgeHidden$app_release() ? CapsuleEdge.INSTANCE.offset(dock$app_release.getSide(), dockAreaArea$default, room(capsuleController)) : CapsuleDocking.INSTANCE.edgeOffset(dock$app_release.getSide(), dockAreaArea$default), capsuleController.getPlacedY()));
        }
    }

    public static final void placeCard(CapsuleController capsuleController) {
        CardView card$app_release;
        DockArea dockAreaCardArea;
        OverlayHost overlayHostOverlays;
        OverlayArea overlayAreaArea;
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        OverlayWindow cardWindow = capsuleController.getCardWindow();
        if (cardWindow == null || (card$app_release = capsuleController.getCard$app_release()) == null || (dockAreaCardArea = cardArea(capsuleController)) == null) {
            return;
        }
        ScreenAccessibility windowOn = capsuleController.getWindowOn();
        if (windowOn != null && (overlayHostOverlays = windowOn.overlays()) != null && (overlayAreaArea = overlayHostOverlays.area()) != null) {
            capsuleController.setCardHeight$app_release(CardDocking.INSTANCE.maxHeight(overlayAreaArea.getHeight(), dockAreaCardArea, room(capsuleController)));
        }
        DockArea dockAreaArea$default = area$default(capsuleController, false, null, 2, null);
        DockArea dockArea = dockAreaArea$default == null ? dockAreaCardArea : dockAreaArea$default;
        capsuleController.setCardY$app_release(CardDocking.INSTANCE.y(capsuleController.getCardFraction(), dockArea, dockAreaCardArea, cardFull(capsuleController, dockArea), Math.max(cardWindow.getHeight(), card$app_release instanceof CardView.Chat ? capsuleController.getCardHeight$app_release() + (room(capsuleController) * 2) : capsuleController.dp$app_release(56))));
        capsuleController.setCardTop$app_release(capsuleController.getCardY());
        cardWindow.place(new OverlayPlacement(49, 0, capsuleController.getCardY()));
    }

    public static final int cardFull(CapsuleController capsuleController, DockArea base) {
        OverlayHost overlayHostOverlays;
        OverlayArea overlayAreaArea;
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Intrinsics.checkNotNullParameter(base, "base");
        CardDocking cardDocking = CardDocking.INSTANCE;
        ScreenAccessibility windowOn = capsuleController.getWindowOn();
        return cardDocking.maxHeight((windowOn == null || (overlayHostOverlays = windowOn.overlays()) == null || (overlayAreaArea = overlayHostOverlays.area()) == null) ? 0 : overlayAreaArea.getHeight(), base, room(capsuleController)) + (room(capsuleController) * 2);
    }

    public static final void applyDrag(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        OverlayWindow window = capsuleController.getWindow();
        if (window != null) {
            OverlayWindow.draggable$default(window, capsuleController.getDrag(), null, 2, null);
        }
        boolean zCanTalk = CapsuleTalkOpsKt.canTalk(capsuleController);
        if (!zCanTalk && capsuleController.getTalk().getActive()) {
            capsuleController.getTalk().abort();
        }
        OverlayWindow window2 = capsuleController.getWindow();
        if (window2 != null) {
            OverlayHold talkHold = capsuleController.getTalkHold();
            if (!zCanTalk) {
                talkHold = null;
            }
            window2.holdable(talkHold, 400L);
        }
        OverlayWindow cardWindow = capsuleController.getCardWindow();
        if (cardWindow != null) {
            OverlayDrag cardDrag = capsuleController.getCardDrag();
            Rect cardHandle = capsuleController.getZoomed$app_release() ? null : capsuleController.getCardHandle();
            if (cardHandle == null) {
                cardHandle = new Rect();
            }
            cardWindow.draggable(cardDrag, cardHandle);
        }
    }

    public static final void onHandle(CapsuleController capsuleController, Rect r) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Intrinsics.checkNotNullParameter(r, "r");
        if (Intrinsics.areEqual(r, capsuleController.getCardHandle())) {
            return;
        }
        capsuleController.setCardHandle$app_release(r);
        applyDrag(capsuleController);
    }

    public static final void snapTo(final CapsuleController capsuleController, int i, final int i2, int i3) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        final OverlayWindow window = capsuleController.getWindow();
        if (window == null) {
            return;
        }
        capsuleController.setPlacedY$app_release(i2);
        if (ThemeKt.animationsOff(capsuleController.getContext()) || i == i3) {
            place(capsuleController);
            return;
        }
        ValueAnimator duration = ValueAnimator.ofInt(i, i3).setDuration(220L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.wangzan101.mika.capsule.CapsuleLayoutKt$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                CapsuleLayoutKt.snapTo$lambda$6$lambda$5(window, i2, valueAnimator);
            }
        });
        duration.addListener(new AnimatorListenerAdapter() { // from class: com.wangzan101.mika.capsule.CapsuleLayoutKt$snapTo$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                capsuleController.setSnap$app_release(null);
                CapsuleLayoutKt.place(capsuleController);
            }
        });
        duration.start();
        capsuleController.setSnap$app_release(duration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void snapTo$lambda$6$lambda$5(OverlayWindow overlayWindow, int i, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        overlayWindow.place(new OverlayPlacement(51, ((Integer) animatedValue).intValue(), i));
    }

    public static final void swapSide(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        capsuleController.resetTaps$app_release();
        capsuleController.setDock$app_release(CapsuleDock.copy$default(capsuleController.getDock$app_release(), capsuleController.getDock$app_release().getSide() == DockSide.Left ? DockSide.Right : DockSide.Left, 0.0f, 2, null));
        capsuleController.getFlags().setCapsuleDock(capsuleController.getDock$app_release());
        place(capsuleController);
    }
}
