package com.wangzan101.mika.capsule;

import android.animation.ValueAnimator;
import android.util.Log;
import android.view.MotionEvent;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.a11y.OverlayHost;
import com.wangzan101.mika.cap.phone.a11y.OverlayPlacement;
import com.wangzan101.mika.cap.phone.a11y.OverlayWindow;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: CapsuleRender.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0000\u001a\f\u0010\t\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0014\u0010\n\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0000\u001a\f\u0010\r\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u000e\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u000f\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0010\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0011"}, d2 = {"render", "", "Lcom/wangzan101/mika/capsule/CapsuleController;", "s", "Lcom/wangzan101/mika/capsule/CapsuleController$Snapshot;", "openWindows", "Lcom/wangzan101/mika/cap/phone/a11y/OverlayWindow;", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;", "refresh", "forget", "id", "", "hide", "resetCard", "syncWindowVisibility", "syncPanelWindow", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CapsuleRenderKt {
    /* JADX WARN: Code duplicated, block: B:66:0x014c  */
    public static final void render(CapsuleController capsuleController, CapsuleController.Snapshot s) {
        String key;
        CardRun run;
        CapsuleRun run2;
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Intrinsics.checkNotNullParameter(s, "s");
        capsuleController.setLast$app_release(s);
        ScreenAccessibility service = s.getService();
        if (capsuleController.getWindowOn() != null && capsuleController.getWindowOn() != service) {
            capsuleController.getTalk().abort();
            capsuleController.setWindow$app_release(null);
            capsuleController.setCardWindow$app_release(null);
            capsuleController.setPanelWindow$app_release(null);
            capsuleController.setWindowOn$app_release(null);
        }
        CapsuleView capsuleViewUpdate = capsuleController.getModel().update(new CapsuleInputs(s.getRuns(), s.getMode(), s.getMikaInForeground(), !s.getLocked(), (service == null || service == capsuleController.getFailedOn()) ? false : true, capsuleController.getExpanded(), s.getKept(), s.getFullscreen(), s.getNotices()), System.currentTimeMillis());
        CapsuleView.Shown shown = capsuleViewUpdate instanceof CapsuleView.Shown ? (CapsuleView.Shown) capsuleViewUpdate : null;
        CapsuleThreadOpsKt.schedule(capsuleController, capsuleController.getModel().getNextChangeAt());
        if (shown == null || service == null) {
            hide(capsuleController);
            return;
        }
        if (shown.getKind() == CapsuleKind.HandedOver) {
            resetCard(capsuleController);
        }
        capsuleController.setView$app_release(shown);
        capsuleController.setCard$app_release(capsuleController.getExpanded() ? CapsuleCards.INSTANCE.of(capsuleController.getModel().cardRuns(), capsuleController.getFollow(), capsuleController.getIdle(), s.getKept()) : null);
        if (capsuleController.getExpanded() && capsuleController.getCard$app_release() == null) {
            resetCard(capsuleController);
        }
        CardView card$app_release = capsuleController.getCard$app_release();
        CapsuleThreadOpsKt.updateThread(capsuleController, card$app_release instanceof CardView.Chat ? (CardView.Chat) card$app_release : null, s.getRuns());
        if (capsuleController.getInputUi$app_release().getOpen()) {
            CardView card$app_release2 = capsuleController.getCard$app_release();
            if ((card$app_release2 != null ? CapsuleCards.INSTANCE.input(card$app_release2) : null) == null) {
                CapsuleInputOpsKt.closeInput(capsuleController);
            }
        }
        CardView card$app_release3 = capsuleController.getCard$app_release();
        CardView.Detail detail = card$app_release3 instanceof CardView.Detail ? (CardView.Detail) card$app_release3 : null;
        CardView card$app_release4 = capsuleController.getCard$app_release();
        CardView.Kept kept = card$app_release4 instanceof CardView.Kept ? (CardView.Kept) card$app_release4 : null;
        if (kept != null) {
            CapsuleThreadOpsKt.watchKept(capsuleController, kept.getPage().getId());
        } else {
            if (detail == null) {
                key = null;
            } else {
                if (!CapsuleCards.INSTANCE.showsScreen(detail.getContent())) {
                    detail = null;
                }
                if (detail == null || (run = detail.getRun()) == null || (run2 = run.getRun()) == null) {
                    key = null;
                } else {
                    key = run2.getKey();
                }
            }
            CapsuleThreadOpsKt.watchPreview(capsuleController, key);
        }
        OverlayWindow window = capsuleController.getWindow();
        if (window == null) {
            window = openWindows(capsuleController, service);
        }
        if (window == null) {
            capsuleController.setView$app_release(null);
            capsuleController.setCard$app_release(null);
            capsuleController.get_showing$app_release().setValue(false);
            return;
        }
        CapsuleLayoutKt.applyDrag(capsuleController);
        CapsuleLayoutKt.place(capsuleController);
        List listListOf = CollectionsKt.listOf(shown.getKind(), Boolean.valueOf(shown.getPill()), Integer.valueOf(shown.getCount()), Integer.valueOf(shown.getNeedCount()));
        if (!Intrinsics.areEqual(listListOf, capsuleController.getLook())) {
            capsuleController.setLook$app_release(listListOf);
            capsuleController.resetTaps$app_release();
            CapsuleThreadOpsKt.wake(capsuleController);
        } else {
            CapsuleThreadOpsKt.fade(capsuleController);
        }
        capsuleController.get_showing$app_release().setValue(true);
    }

    public static final OverlayWindow openWindows(final CapsuleController capsuleController, ScreenAccessibility service) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Intrinsics.checkNotNullParameter(service, "service");
        OverlayHost overlayHostOverlays = service.overlays();
        OverlayWindow overlayWindowOpen$default = OverlayHost.open$default(overlayHostOverlays, new OverlayPlacement(51, 0, 0, 6, null), null, false, false, ComposableLambdaKt.composableLambdaInstance(-833194139, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.CapsuleRenderKt$openWindows$panel$1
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
                    ComposerKt.traceEventStart(-833194139, i, -1, "com.wangzan101.mika.capsule.openWindows.<anonymous> (CapsuleRender.kt:70)");
                }
                CapsuleOverlaysKt.VoicePanelOverlay(capsuleController, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), 10, null);
        OverlayWindow overlayWindowOpen$default2 = OverlayHost.open$default(overlayHostOverlays, new OverlayPlacement(53, 0, 0, 6, null), null, false, false, ComposableLambdaKt.composableLambdaInstance(-1797607262, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.CapsuleRenderKt$openWindows$ball$1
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
                    ComposerKt.traceEventStart(-1797607262, i, -1, "com.wangzan101.mika.capsule.openWindows.<anonymous> (CapsuleRender.kt:71)");
                }
                CapsuleOverlaysKt.CapsuleOverlay(capsuleController, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), 14, null);
        OverlayWindow overlayWindowOpen$default3 = overlayWindowOpen$default2 != null ? OverlayHost.open$default(overlayHostOverlays, new OverlayPlacement(49, 0, 0, 6, null), new CapsuleRenderKt$openWindows$cardW$1$1(capsuleController), false, false, ComposableLambdaKt.composableLambdaInstance(-1191454087, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.CapsuleRenderKt$openWindows$cardW$1$2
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
                    ComposerKt.traceEventStart(-1191454087, i, -1, "com.wangzan101.mika.capsule.openWindows.<anonymous>.<anonymous> (CapsuleRender.kt:72)");
                }
                CapsuleOverlaysKt.CardOverlay(capsuleController, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), 12, null) : null;
        if (overlayWindowOpen$default2 == null || overlayWindowOpen$default3 == null) {
            if (overlayWindowOpen$default2 != null) {
                overlayWindowOpen$default2.close();
            }
            if (overlayWindowOpen$default != null) {
                overlayWindowOpen$default.close();
            }
            capsuleController.setFailedOn$app_release(service);
            Log.w(CapsuleController.TAG, "capsule overlay unavailable, falling back to notifications");
            return null;
        }
        capsuleController.setWindow$app_release(overlayWindowOpen$default2);
        capsuleController.setCardWindow$app_release(overlayWindowOpen$default3);
        capsuleController.setPanelWindow$app_release(overlayWindowOpen$default);
        capsuleController.setWindowOn$app_release(service);
        syncWindowVisibility(capsuleController);
        syncPanelWindow(capsuleController);
        Iterator it = CollectionsKt.listOf((Object[]) new OverlayWindow[]{overlayWindowOpen$default2, overlayWindowOpen$default3}).iterator();
        while (it.hasNext()) {
            ((OverlayWindow) it.next()).onResize(new AnonymousClass1(capsuleController));
        }
        overlayWindowOpen$default2.onTouch(new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleRenderKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CapsuleRenderKt.openWindows$lambda$2(capsuleController, (MotionEvent) obj);
            }
        });
        overlayWindowOpen$default3.onTouch(new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleRenderKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CapsuleRenderKt.openWindows$lambda$3(capsuleController, (MotionEvent) obj);
            }
        });
        overlayWindowOpen$default3.onBack(new AnonymousClass4(capsuleController));
        CapsuleThreadOpsKt.watchIme(capsuleController, service);
        return overlayWindowOpen$default2;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleRenderKt$openWindows$1, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleRender.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass1(Object obj) {
            super(0, obj, CapsuleLayoutKt.class, "place", "place(Lcom/wangzan101/mika/capsule/CapsuleController;)V", 1);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            CapsuleLayoutKt.place((CapsuleController) this.receiver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openWindows$lambda$2(CapsuleController capsuleController, MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!capsuleController.getEdgeHidden$app_release()) {
            CapsuleThreadOpsKt.wake(capsuleController);
        }
        capsuleController.setCapsuleTouch$app_release(new CapsuleController.Touch(e.getEventTime(), e.getRawX(), e.getRawY(), e.getSource()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleRenderKt$openWindows$4, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleRender.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass4(Object obj) {
            super(0, obj, CapsuleInputOpsKt.class, "back", "back(Lcom/wangzan101/mika/capsule/CapsuleController;)V", 1);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            CapsuleInputOpsKt.back((CapsuleController) this.receiver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openWindows$lambda$3(CapsuleController capsuleController, MotionEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        CapsuleThreadOpsKt.wake(capsuleController);
        return Unit.INSTANCE;
    }

    public static final void refresh(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        CapsuleController.Snapshot last = capsuleController.getLast();
        if (last != null) {
            render(capsuleController, last);
        }
    }

    public static final void forget(CapsuleController capsuleController, String id) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Intrinsics.checkNotNullParameter(id, "id");
        capsuleController.getModel().forget(id);
        if (Intrinsics.areEqual(capsuleController.getFollow(), id)) {
            capsuleController.setFollow$app_release(null);
        }
        CardView.Chat idle = capsuleController.getIdle();
        if (Intrinsics.areEqual(idle != null ? idle.getConversationId() : null, id)) {
            capsuleController.setIdle$app_release(capsuleController.getExpanded() ? new CardView.Chat(null, null, null, null, false, false, 62, null) : null);
        }
        refresh(capsuleController);
    }

    public static final void hide(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        capsuleController.resetTaps$app_release();
        ValueAnimator snap = capsuleController.getSnap();
        if (snap != null) {
            snap.cancel();
        }
        Job fadeJob = capsuleController.getFadeJob();
        if (fadeJob != null) {
            Job.DefaultImpls.cancel$default(fadeJob, (CancellationException) null, 1, (Object) null);
        }
        capsuleController.setLook$app_release(null);
        Job imeJob = capsuleController.getImeJob();
        if (imeJob != null) {
            Job.DefaultImpls.cancel$default(imeJob, (CancellationException) null, 1, (Object) null);
        }
        capsuleController.setImeJob$app_release(null);
        capsuleController.setImeTop$app_release(null);
        capsuleController.setCardImeTop$app_release(null);
        capsuleController.setDragging$app_release(false);
        capsuleController.setEdgeHidden$app_release(false);
        capsuleController.getTalk().abort();
        capsuleController.setTalkIdle$app_release(null);
        Job noteJob = capsuleController.getNoteJob();
        if (noteJob != null) {
            Job.DefaultImpls.cancel$default(noteJob, (CancellationException) null, 1, (Object) null);
        }
        capsuleController.setNote$app_release(null);
        OverlayWindow window = capsuleController.getWindow();
        if (window != null) {
            window.close();
        }
        capsuleController.setWindow$app_release(null);
        OverlayWindow cardWindow = capsuleController.getCardWindow();
        if (cardWindow != null) {
            cardWindow.close();
        }
        capsuleController.setCardWindow$app_release(null);
        OverlayWindow panelWindow = capsuleController.getPanelWindow();
        if (panelWindow != null) {
            panelWindow.close();
        }
        capsuleController.setPanelWindow$app_release(null);
        capsuleController.setWindowOn$app_release(null);
        capsuleController.setView$app_release(null);
        resetCard(capsuleController);
        capsuleController.setCard$app_release(null);
        capsuleController.get_showing$app_release().setValue(false);
    }

    public static final void resetCard(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        capsuleController.setExpanded$app_release(false);
        capsuleController.setClosing$app_release(false);
        capsuleController.setCardOut$app_release(false);
        syncWindowVisibility(capsuleController);
        capsuleController.setFollow$app_release(null);
        capsuleController.setZoomed$app_release(false);
        capsuleController.setQuitConfirm$app_release(false);
        capsuleController.setCardHandle$app_release(null);
        CapsuleInputOpsKt.closeInput(capsuleController);
        capsuleController.setInputUi$app_release(capsuleController.getInputUi$app_release().collapsed());
        CapsuleThreadOpsKt.watchPreview(capsuleController, null);
        CapsuleThreadOpsKt.updateThread(capsuleController, null, CollectionsKt.emptyList());
    }

    public static final void syncWindowVisibility(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        CapsuleWindowVisibility capsuleWindowVisibility = CapsuleControllerKt.capsuleWindowVisibility(capsuleController.getExpanded(), capsuleController.getCardOut$app_release(), capsuleController.getClosing$app_release());
        OverlayWindow window = capsuleController.getWindow();
        if (window != null) {
            window.setVisible(capsuleWindowVisibility.getCapsule());
        }
        OverlayWindow cardWindow = capsuleController.getCardWindow();
        if (cardWindow != null) {
            cardWindow.setVisible(capsuleWindowVisibility.getCard());
        }
    }

    public static final void syncPanelWindow(CapsuleController capsuleController) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        OverlayWindow panelWindow = capsuleController.getPanelWindow();
        if (panelWindow == null) {
            return;
        }
        if (capsuleController.getTalk().getActive()) {
            panelWindow.setFullScreen(true);
            panelWindow.setVisible(true);
        } else {
            panelWindow.setVisible(false);
            panelWindow.setFullScreen(false);
        }
    }
}
