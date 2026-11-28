package com.wangzan101.mika.capsule;

import android.graphics.Bitmap;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.a11y.OverlayArea;
import com.wangzan101.mika.cap.phone.a11y.OverlayHost;
import com.wangzan101.mika.cap.phone.a11y.OverlayWindow;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.chat.ui.ChatCopy;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.task.ConfirmationNotifier;
import com.wangzan101.mika.task.QueuedFollowUp;
import com.wangzan101.mika.task.QueuedSource;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.theme.ThemeKt;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: CapsuleOverlays.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\u001a\u0011\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0001¢\u0006\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0002H\u0001¢\u0006\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0002H\u0001¢\u0006\u0002\u0010\u0003\u001a\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u0007*\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0001¢\u0006\u0002\u0010\n\u001a\u0014\u0010\u000b\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\f\u001a\u00020\u0007H\u0000\u001a\u0016\u0010\r\u001a\u0004\u0018\u00010\u0007*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0007H\u0000¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\tX\u008a\u0084\u0002"}, d2 = {"CardOverlay", "", "Lcom/wangzan101/mika/capsule/CapsuleController;", "(Lcom/wangzan101/mika/capsule/CapsuleController;Landroidx/compose/runtime/Composer;I)V", "VoicePanelOverlay", "CapsuleOverlay", "elapsed", "", "startedAt", "", "(Lcom/wangzan101/mika/capsule/CapsuleController;Ljava/lang/Long;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "appLabel", "pkg", "reasonLabel", HelperHandoff.KEY_REASON, "app_release", MainScreenWatch.KEY_NOW}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CapsuleOverlaysKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CapsuleOverlay$lambda$4(CapsuleController capsuleController, int i, Composer composer, int i2) {
        CapsuleOverlay(capsuleController, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CapsuleOverlay$lambda$5(CapsuleController capsuleController, int i, Composer composer, int i2) {
        CapsuleOverlay(capsuleController, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CapsuleOverlay$lambda$6(CapsuleController capsuleController, int i, Composer composer, int i2) {
        CapsuleOverlay(capsuleController, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CapsuleOverlay$lambda$7(CapsuleController capsuleController, int i, Composer composer, int i2) {
        CapsuleOverlay(capsuleController, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardOverlay$lambda$0(CapsuleController capsuleController, int i, Composer composer, int i2) {
        CardOverlay(capsuleController, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardOverlay$lambda$1(CapsuleController capsuleController, int i, Composer composer, int i2) {
        CardOverlay(capsuleController, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoicePanelOverlay$lambda$2(CapsuleController capsuleController, int i, Composer composer, int i2) {
        VoicePanelOverlay(capsuleController, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoicePanelOverlay$lambda$3(CapsuleController capsuleController, int i, Composer composer, int i2) {
        VoicePanelOverlay(capsuleController, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CardOverlay(final CapsuleController capsuleController, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Composer composerStartRestartGroup = composer.startRestartGroup(2058682447);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(capsuleController) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2058682447, i2, -1, "com.wangzan101.mika.capsule.CardOverlay (CapsuleOverlays.kt:23)");
            }
            final CardView card$app_release = capsuleController.getCard$app_release();
            if (card$app_release == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleOverlaysKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CapsuleOverlaysKt.CardOverlay$lambda$0(capsuleController, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            ThemeKt.MikaTheme(false, null, ThemeKt.animationsOff(capsuleController.getContext()), ComposableLambdaKt.rememberComposableLambda(-351524168, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.CapsuleOverlaysKt.CardOverlay.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i3) {
                    CapsuleCardScale cardScale;
                    if ((i3 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-351524168, i3, -1, "com.wangzan101.mika.capsule.CardOverlay.<anonymous> (CapsuleOverlays.kt:26)");
                    }
                    CapsuleController.Snapshot last = capsuleController.getLast();
                    if (last == null || (cardScale = last.getCardScale()) == null) {
                        cardScale = CapsuleCardScale.INSTANCE.getDEFAULT();
                    }
                    ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                    ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume = composer2.consume(localDensity2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{localDensity.provides(CapsuleCardContentKt.zoomed((Density) objConsume, cardScale.getFactor())), CapsuleCardContentKt.getLocalCapsuleCardScale().provides(cardScale)}, ComposableLambdaKt.rememberComposableLambda(1288392184, true, new C01801(capsuleController, card$app_release), composer2, 54), composer2, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleOverlaysKt$CardOverlay$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: CapsuleOverlays.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C01801 implements Function2<Composer, Integer, Unit> {
                    final /* synthetic */ CardView $c;
                    final /* synthetic */ CapsuleController $this_CardOverlay;

                    C01801(CapsuleController capsuleController, CardView cardView) {
                        this.$this_CardOverlay = capsuleController;
                        this.$c = cardView;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer, int i) {
                        float fM6322getUnspecifiedD9Ej5fM;
                        if ((i & 3) == 2 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1288392184, i, -1, "com.wangzan101.mika.capsule.CardOverlay.<anonymous>.<anonymous> (CapsuleOverlays.kt:31)");
                        }
                        composer.startReplaceGroup(1194308528);
                        if (this.$this_CardOverlay.getCardHeight$app_release() > 0) {
                            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            Object objConsume = composer.consume(localDensity);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            fM6322getUnspecifiedD9Ej5fM = ((Density) objConsume).mo372toDpu2uoSUM(this.$this_CardOverlay.getCardHeight$app_release());
                        } else {
                            fM6322getUnspecifiedD9Ej5fM = Dp.INSTANCE.m6322getUnspecifiedD9Ej5fM();
                        }
                        composer.endReplaceGroup();
                        boolean z = !this.$this_CardOverlay.getClosing$app_release();
                        CapsuleController capsuleController = this.$this_CardOverlay;
                        composer.startReplaceGroup(5004770);
                        boolean zChangedInstance = composer.changedInstance(capsuleController);
                        CapsuleOverlaysKt$CardOverlay$1$1$1$1 capsuleOverlaysKt$CardOverlay$1$1$1$1RememberedValue = composer.rememberedValue();
                        if (zChangedInstance || capsuleOverlaysKt$CardOverlay$1$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            capsuleOverlaysKt$CardOverlay$1$1$1$1RememberedValue = new CapsuleOverlaysKt$CardOverlay$1$1$1$1(capsuleController);
                            composer.updateRememberedValue(capsuleOverlaysKt$CardOverlay$1$1$1$1RememberedValue);
                        }
                        composer.endReplaceGroup();
                        Function1 function1 = (Function1) ((KFunction) capsuleOverlaysKt$CardOverlay$1$1$1$1RememberedValue);
                        CapsuleController capsuleController2 = this.$this_CardOverlay;
                        composer.startReplaceGroup(5004770);
                        boolean zChangedInstance2 = composer.changedInstance(capsuleController2);
                        CapsuleOverlaysKt$CardOverlay$1$1$2$1 capsuleOverlaysKt$CardOverlay$1$1$2$1RememberedValue = composer.rememberedValue();
                        if (zChangedInstance2 || capsuleOverlaysKt$CardOverlay$1$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            capsuleOverlaysKt$CardOverlay$1$1$2$1RememberedValue = new CapsuleOverlaysKt$CardOverlay$1$1$2$1(capsuleController2);
                            composer.updateRememberedValue(capsuleOverlaysKt$CardOverlay$1$1$2$1RememberedValue);
                        }
                        composer.endReplaceGroup();
                        Function0 function0 = (Function0) ((KFunction) capsuleOverlaysKt$CardOverlay$1$1$2$1RememberedValue);
                        composer.startReplaceGroup(5004770);
                        boolean zChangedInstance3 = composer.changedInstance(this.$this_CardOverlay);
                        final CapsuleController capsuleController3 = this.$this_CardOverlay;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChangedInstance3 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleOverlaysKt$CardOverlay$1$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CapsuleOverlaysKt.AnonymousClass1.C01801.invoke$lambda$4$lambda$3(capsuleController3);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        CapsuleCardContentKt.OverlayMotion(z, function1, function0, (Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(-305948447, true, new AnonymousClass4(this.$this_CardOverlay, fM6322getUnspecifiedD9Ej5fM, this.$c), composer, 54), composer, CpioConstants.C_ISBLK, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$3(CapsuleController capsuleController) {
                        capsuleController.setCardOut$app_release(true);
                        CapsuleRenderKt.syncWindowVisibility(capsuleController);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleOverlaysKt$CardOverlay$1$1$4, reason: invalid class name */
                    /* JADX INFO: compiled from: CapsuleOverlays.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
                        final /* synthetic */ CardView $c;
                        final /* synthetic */ float $height;
                        final /* synthetic */ CapsuleController $this_CardOverlay;

                        AnonymousClass4(CapsuleController capsuleController, float f, CardView cardView) {
                            this.$this_CardOverlay = capsuleController;
                            this.$height = f;
                            this.$c = cardView;
                        }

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
                                ComposerKt.traceEventStart(-305948447, i, -1, "com.wangzan101.mika.capsule.CardOverlay.<anonymous>.<anonymous>.<anonymous> (CapsuleOverlays.kt:36)");
                            }
                            int i2 = 0;
                            if (this.$this_CardOverlay.getQuitConfirm$app_release()) {
                                composer.startReplaceGroup(-1958680294);
                                CapsuleCardFramesKt.m7132QuitCardrAjV9yQ(this.$this_CardOverlay.getActions(), this.$height, composer, 0, 0);
                                composer.endReplaceGroup();
                            } else {
                                composer.startReplaceGroup(-1958678313);
                                CardView cardView = this.$c;
                                Bitmap preview$app_release = this.$this_CardOverlay.getPreview$app_release();
                                boolean zoomed$app_release = this.$this_CardOverlay.getZoomed$app_release();
                                CardActions actions = this.$this_CardOverlay.getActions();
                                final CapsuleController capsuleController = this.$this_CardOverlay;
                                Function3<Long, Composer, Integer, String> function3 = new Function3<Long, Composer, Integer, String>() { // from class: com.wangzan101.mika.capsule.CapsuleOverlaysKt.CardOverlay.1.1.4.1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ String invoke(Long l, Composer composer2, Integer num) {
                                        return invoke(l, composer2, num.intValue());
                                    }

                                    public final String invoke(Long l, Composer composer2, int i3) {
                                        composer2.startReplaceGroup(-1242212958);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1242212958, i3, -1, "com.wangzan101.mika.capsule.CardOverlay.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CapsuleOverlays.kt:38)");
                                        }
                                        String strElapsed = CapsuleOverlaysKt.elapsed(capsuleController, l, composer2, (i3 << 3) & 112);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                        composer2.endReplaceGroup();
                                        return strElapsed;
                                    }
                                };
                                CardInputUi inputUi$app_release = this.$this_CardOverlay.getInputUi$app_release();
                                ChatThread thread$app_release = this.$this_CardOverlay.getThread$app_release();
                                float f = this.$height;
                                CapsuleController capsuleController2 = this.$this_CardOverlay;
                                composer.startReplaceGroup(5004770);
                                boolean zChangedInstance = composer.changedInstance(capsuleController2);
                                CapsuleOverlaysKt$CardOverlay$1$1$4$2$1 capsuleOverlaysKt$CardOverlay$1$1$4$2$1RememberedValue = composer.rememberedValue();
                                if (zChangedInstance || capsuleOverlaysKt$CardOverlay$1$1$4$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    capsuleOverlaysKt$CardOverlay$1$1$4$2$1RememberedValue = new CapsuleOverlaysKt$CardOverlay$1$1$4$2$1(capsuleController2);
                                    composer.updateRememberedValue(capsuleOverlaysKt$CardOverlay$1$1$4$2$1RememberedValue);
                                }
                                composer.endReplaceGroup();
                                Function1 function1 = (Function1) ((KFunction) capsuleOverlaysKt$CardOverlay$1$1$4$2$1RememberedValue);
                                String strConversationOf = CapsuleCards.INSTANCE.conversationOf(this.$c);
                                if (strConversationOf != null) {
                                    List<QueuedFollowUp> followUps$app_release = this.$this_CardOverlay.getFollowUps$app_release();
                                    if (!(followUps$app_release instanceof Collection) || !followUps$app_release.isEmpty()) {
                                        for (QueuedFollowUp queuedFollowUp : followUps$app_release) {
                                            if (Intrinsics.areEqual(queuedFollowUp.getConversationId(), strConversationOf) && !queuedFollowUp.getClaimed() && queuedFollowUp.getSource() == QueuedSource.Explicit && (i2 = i2 + 1) < 0) {
                                                CollectionsKt.throwCountOverflow();
                                            }
                                        }
                                    }
                                }
                                int i3 = i2;
                                composer.startReplaceGroup(-1633490746);
                                boolean zChangedInstance2 = composer.changedInstance(this.$c) | composer.changedInstance(this.$this_CardOverlay);
                                final CardView cardView2 = this.$c;
                                final CapsuleController capsuleController3 = this.$this_CardOverlay;
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChangedInstance2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleOverlaysKt$CardOverlay$1$1$4$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return CapsuleOverlaysKt.AnonymousClass1.C01801.AnonymousClass4.invoke$lambda$4$lambda$3(cardView2, capsuleController3);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                CapsuleCardContentKt.m7117CapsuleCardwn8IZOc(cardView, preview$app_release, zoomed$app_release, actions, function3, null, inputUi$app_release, thread$app_release, f, function1, i3, (Function0) objRememberedValue, composer, 0, 0, 32);
                                composer.endReplaceGroup();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$4$lambda$3(CardView cardView, CapsuleController capsuleController) {
                            String strConversationOf = CapsuleCards.INSTANCE.conversationOf(cardView);
                            if (strConversationOf != null) {
                                CapsuleGesturesKt.open(capsuleController, strConversationOf);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleOverlaysKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleOverlaysKt.CardOverlay$lambda$1(capsuleController, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void VoicePanelOverlay(final CapsuleController capsuleController, Composer composer, final int i) {
        int i2;
        OverlayHost overlayHostOverlays;
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Composer composerStartRestartGroup = composer.startRestartGroup(-995239187);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(capsuleController) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-995239187, i2, -1, "com.wangzan101.mika.capsule.VoicePanelOverlay (CapsuleOverlays.kt:51)");
            }
            if (!capsuleController.getTalk().getActive()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleOverlaysKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CapsuleOverlaysKt.VoicePanelOverlay$lambda$2(capsuleController, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            ScreenAccessibility windowOn = capsuleController.getWindowOn();
            final OverlayArea overlayAreaArea = (windowOn == null || (overlayHostOverlays = windowOn.overlays()) == null) ? null : overlayHostOverlays.area();
            final int placedY = capsuleController.getPlacedY() + CapsuleLayoutKt.room(capsuleController);
            int placedY2 = capsuleController.getPlacedY();
            OverlayWindow window = capsuleController.getWindow();
            final int height = (placedY2 + (window != null ? window.getHeight() : 0)) - CapsuleLayoutKt.room(capsuleController);
            ThemeKt.MikaTheme(false, null, ThemeKt.animationsOff(capsuleController.getContext()), ComposableLambdaKt.rememberComposableLambda(-806628714, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.CapsuleOverlaysKt.VoicePanelOverlay.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i3) {
                    if ((i3 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-806628714, i3, -1, "com.wangzan101.mika.capsule.VoicePanelOverlay.<anonymous> (CapsuleOverlays.kt:57)");
                    }
                    CapsuleTalk talk = capsuleController.getTalk();
                    int i4 = placedY;
                    int iCoerceAtLeast = RangesKt.coerceAtLeast(height, i4);
                    OverlayArea overlayArea = overlayAreaArea;
                    int insetTop = overlayArea != null ? overlayArea.getInsetTop() : 0;
                    OverlayArea overlayArea2 = overlayAreaArea;
                    CapsuleVoiceKt.CapsuleVoicePanel(talk, i4, iCoerceAtLeast, insetTop, overlayArea2 != null ? overlayArea2.getInsetBottom() : 0, composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleOverlaysKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleOverlaysKt.VoicePanelOverlay$lambda$3(capsuleController, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void CapsuleOverlay(final CapsuleController capsuleController, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1222739112);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(capsuleController) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1222739112, i2, -1, "com.wangzan101.mika.capsule.CapsuleOverlay (CapsuleOverlays.kt:63)");
            }
            CapsuleView.Shown view$app_release = capsuleController.getView$app_release();
            if (view$app_release == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleOverlaysKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CapsuleOverlaysKt.CapsuleOverlay$lambda$4(capsuleController, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            if (capsuleController.getCard$app_release() != null && capsuleController.getCardOut$app_release() && !capsuleController.getClosing$app_release()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleOverlaysKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CapsuleOverlaysKt.CapsuleOverlay$lambda$5(capsuleController, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            CapsuleNote note$app_release = capsuleController.getNote$app_release();
            if (note$app_release != null && view$app_release.getKind() != CapsuleKind.HandedOver) {
                view$app_release = view$app_release.copy((255 & 1) != 0 ? view$app_release.kind : note$app_release.getKind(), (255 & 2) != 0 ? view$app_release.text : note$app_release.getText(), (255 & 4) != 0 ? view$app_release.detail : null, (255 & 8) != 0 ? view$app_release.count : 0, (255 & 16) != 0 ? view$app_release.needCount : 0, (255 & 32) != 0 ? view$app_release.runKey : null, (255 & 64) != 0 ? view$app_release.conversationId : null, (255 & 128) != 0 ? view$app_release.pill : true, (255 & 256) != 0 ? view$app_release.widthEpoch : -note$app_release.getId());
            }
            composerStartRestartGroup.startReplaceGroup(1768764463);
            if (capsuleController.getEdgeHidden$app_release()) {
                ThemeKt.MikaTheme(false, null, ThemeKt.animationsOff(capsuleController.getContext()), ComposableLambdaKt.rememberComposableLambda(1248522557, true, new AnonymousClass2(capsuleController), composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 3);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup3 != null) {
                    scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleOverlaysKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CapsuleOverlaysKt.CapsuleOverlay$lambda$6(capsuleController, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.endReplaceGroup();
            ThemeKt.MikaTheme(false, null, ThemeKt.animationsOff(capsuleController.getContext()), ComposableLambdaKt.rememberComposableLambda(-424752049, true, new AnonymousClass4(capsuleController, note$app_release, view$app_release, capsuleController.getTalk().getActive() && !capsuleController.getTalk().getReleased()), composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup4 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup4 != null) {
            scopeUpdateScopeEndRestartGroup4.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleOverlaysKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleOverlaysKt.CapsuleOverlay$lambda$7(capsuleController, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleOverlaysKt$CapsuleOverlay$2, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleOverlays.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ CapsuleController $this_CapsuleOverlay;

        AnonymousClass2(CapsuleController capsuleController) {
            this.$this_CapsuleOverlay = capsuleController;
        }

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
                ComposerKt.traceEventStart(1248522557, i, -1, "com.wangzan101.mika.capsule.CapsuleOverlay.<anonymous> (CapsuleOverlays.kt:71)");
            }
            DockSide side = this.$this_CapsuleOverlay.getDock$app_release().getSide();
            float alpha$app_release = this.$this_CapsuleOverlay.getAlpha$app_release();
            composer.startReplaceGroup(5004770);
            boolean zChangedInstance = composer.changedInstance(this.$this_CapsuleOverlay);
            final CapsuleController capsuleController = this.$this_CapsuleOverlay;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleOverlaysKt$CapsuleOverlay$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CapsuleOverlaysKt.AnonymousClass2.invoke$lambda$1$lambda$0(capsuleController);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            CapsuleEdgeContentKt.CapsuleEdgeContent(side, alpha$app_release, (Function0) objRememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CapsuleController capsuleController) {
            capsuleController.resetTaps$app_release();
            CapsuleThreadOpsKt.wake(capsuleController);
            CapsuleLayoutKt.place(capsuleController);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleOverlaysKt$CapsuleOverlay$4, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleOverlays.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ CapsuleNote $n;
        final /* synthetic */ boolean $talking;
        final /* synthetic */ CapsuleController $this_CapsuleOverlay;
        final /* synthetic */ CapsuleView.Shown $v;

        AnonymousClass4(CapsuleController capsuleController, CapsuleNote capsuleNote, CapsuleView.Shown shown, boolean z) {
            this.$this_CapsuleOverlay = capsuleController;
            this.$n = capsuleNote;
            this.$v = shown;
            this.$talking = z;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleOverlaysKt$CapsuleOverlay$4$3, reason: invalid class name */
        /* JADX INFO: compiled from: CapsuleOverlays.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ CapsuleNote $n;
            final /* synthetic */ boolean $talking;
            final /* synthetic */ CapsuleController $this_CapsuleOverlay;
            final /* synthetic */ CapsuleView.Shown $v;

            AnonymousClass3(CapsuleController capsuleController, CapsuleNote capsuleNote, CapsuleView.Shown shown, boolean z) {
                this.$this_CapsuleOverlay = capsuleController;
                this.$n = capsuleNote;
                this.$v = shown;
                this.$talking = z;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                String strTr;
                KFunction kFunction;
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-860426362, i, -1, "com.wangzan101.mika.capsule.CapsuleOverlay.<anonymous>.<anonymous> (CapsuleOverlays.kt:82)");
                }
                CapsuleController capsuleController = this.$this_CapsuleOverlay;
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance = composer.changedInstance(capsuleController);
                CapsuleOverlaysKt$CapsuleOverlay$4$3$1$1 capsuleOverlaysKt$CapsuleOverlay$4$3$1$1RememberedValue = composer.rememberedValue();
                if (zChangedInstance || capsuleOverlaysKt$CapsuleOverlay$4$3$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    capsuleOverlaysKt$CapsuleOverlay$4$3$1$1RememberedValue = new CapsuleOverlaysKt$CapsuleOverlay$4$3$1$1(capsuleController);
                    composer.updateRememberedValue(capsuleOverlaysKt$CapsuleOverlay$4$3$1$1RememberedValue);
                }
                KFunction kFunction2 = (KFunction) capsuleOverlaysKt$CapsuleOverlay$4$3$1$1RememberedValue;
                composer.endReplaceGroup();
                CapsuleController capsuleController2 = this.$this_CapsuleOverlay;
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance2 = composer.changedInstance(capsuleController2);
                CapsuleOverlaysKt$CapsuleOverlay$4$3$2$1 capsuleOverlaysKt$CapsuleOverlay$4$3$2$1RememberedValue = composer.rememberedValue();
                if (zChangedInstance2 || capsuleOverlaysKt$CapsuleOverlay$4$3$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    capsuleOverlaysKt$CapsuleOverlay$4$3$2$1RememberedValue = new CapsuleOverlaysKt$CapsuleOverlay$4$3$2$1(capsuleController2);
                    composer.updateRememberedValue(capsuleOverlaysKt$CapsuleOverlay$4$3$2$1RememberedValue);
                }
                KFunction kFunction3 = (KFunction) capsuleOverlaysKt$CapsuleOverlay$4$3$2$1RememberedValue;
                composer.endReplaceGroup();
                int flash$app_release = this.$this_CapsuleOverlay.getFlash$app_release();
                DockSide side = this.$this_CapsuleOverlay.getDock$app_release().getSide();
                CapsuleNote capsuleNote = this.$n;
                if (capsuleNote != null && capsuleNote.getOpensMika()) {
                    strTr = UiTextKt.tr(R.string.capsule_voice_open, new Object[0]);
                } else if (this.$v.getKind() == CapsuleKind.Idle) {
                    strTr = CapsuleCopy.INSTANCE.getTALK();
                } else {
                    strTr = this.$v.getKind() == CapsuleKind.Notice ? UiTextKt.tr(R.string.notice_hint_open, new Object[0]) : CapsuleCopy.INSTANCE.getEXPAND();
                }
                String str = strTr;
                composer.startReplaceGroup(2058977632);
                KFunction kFunction4 = null;
                if (this.$v.getKind() == CapsuleKind.HandedOver) {
                    kFunction = null;
                } else {
                    CapsuleController capsuleController3 = this.$this_CapsuleOverlay;
                    composer.startReplaceGroup(5004770);
                    boolean zChangedInstance3 = composer.changedInstance(capsuleController3);
                    CapsuleOverlaysKt$CapsuleOverlay$4$3$3$1 capsuleOverlaysKt$CapsuleOverlay$4$3$3$1RememberedValue = composer.rememberedValue();
                    if (zChangedInstance3 || capsuleOverlaysKt$CapsuleOverlay$4$3$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        capsuleOverlaysKt$CapsuleOverlay$4$3$3$1RememberedValue = new CapsuleOverlaysKt$CapsuleOverlay$4$3$3$1(capsuleController3);
                        composer.updateRememberedValue(capsuleOverlaysKt$CapsuleOverlay$4$3$3$1RememberedValue);
                    }
                    kFunction = (KFunction) capsuleOverlaysKt$CapsuleOverlay$4$3$3$1RememberedValue;
                    composer.endReplaceGroup();
                }
                composer.endReplaceGroup();
                float alpha$app_release = this.$this_CapsuleOverlay.getAlpha$app_release();
                boolean z = this.$talking && this.$this_CapsuleOverlay.getTalk().getByTouch();
                composer.startReplaceGroup(2058982955);
                if (CapsuleTalkOpsKt.canTalk(this.$this_CapsuleOverlay)) {
                    CapsuleController capsuleController4 = this.$this_CapsuleOverlay;
                    composer.startReplaceGroup(5004770);
                    boolean zChangedInstance4 = composer.changedInstance(capsuleController4);
                    CapsuleOverlaysKt$CapsuleOverlay$4$3$4$1 capsuleOverlaysKt$CapsuleOverlay$4$3$4$1RememberedValue = composer.rememberedValue();
                    if (zChangedInstance4 || capsuleOverlaysKt$CapsuleOverlay$4$3$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        capsuleOverlaysKt$CapsuleOverlay$4$3$4$1RememberedValue = new CapsuleOverlaysKt$CapsuleOverlay$4$3$4$1(capsuleController4);
                        composer.updateRememberedValue(capsuleOverlaysKt$CapsuleOverlay$4$3$4$1RememberedValue);
                    }
                    kFunction4 = (KFunction) capsuleOverlaysKt$CapsuleOverlay$4$3$4$1RememberedValue;
                    composer.endReplaceGroup();
                }
                composer.endReplaceGroup();
                String strTr2 = UiTextKt.tr((!this.$talking || this.$this_CapsuleOverlay.getTalk().getByTouch()) ? R.string.capsule_voice_talk : R.string.capsule_voice_send, new Object[0]);
                CapsuleView.Shown shown = this.$v;
                Function0 function0 = (Function0) kFunction2;
                composer.startReplaceGroup(-1633490746);
                boolean zChanged = composer.changed(this.$v) | composer.changedInstance(this.$this_CapsuleOverlay);
                final CapsuleView.Shown shown2 = this.$v;
                final CapsuleController capsuleController5 = this.$this_CapsuleOverlay;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleOverlaysKt$CapsuleOverlay$4$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CapsuleOverlaysKt.AnonymousClass4.AnonymousClass3.invoke$lambda$6$lambda$5(shown2, capsuleController5);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function0 function1 = (Function0) objRememberedValue;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1633490746);
                boolean zChanged2 = composer.changed(this.$v) | composer.changedInstance(this.$this_CapsuleOverlay);
                final CapsuleView.Shown shown3 = this.$v;
                final CapsuleController capsuleController6 = this.$this_CapsuleOverlay;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleOverlaysKt$CapsuleOverlay$4$3$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CapsuleOverlaysKt.AnonymousClass4.AnonymousClass3.invoke$lambda$9$lambda$8(shown3, capsuleController6);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                CapsuleContentKt.CapsuleContent(shown, function0, function1, (Function0) objRememberedValue2, null, side, str, (Function0) kFunction, alpha$app_release, (Function0) kFunction3, flash$app_release, z, (Function0) kFunction4, strTr2, composer, 0, 0, 16);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$6$lambda$5(CapsuleView.Shown shown, CapsuleController capsuleController) {
                String runKey = shown.getRunKey();
                if (runKey != null) {
                    TaskService.INSTANCE.cancel(capsuleController.getContext(), runKey);
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$9$lambda$8(CapsuleView.Shown shown, CapsuleController capsuleController) {
                String runKey = shown.getRunKey();
                if (runKey != null) {
                    TaskService.Companion.handBack$default(TaskService.INSTANCE, capsuleController.getContext(), null, runKey, 2, null);
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final TransformOrigin invoke$lambda$1$lambda$0(CapsuleController capsuleController, Size size) {
            return TransformOrigin.m4220boximpl(TransformOriginKt.TransformOrigin(capsuleController.getDock$app_release().getSide() == DockSide.Right ? 1.0f : 0.0f, 0.5f));
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-424752049, i, -1, "com.wangzan101.mika.capsule.CapsuleOverlay.<anonymous> (CapsuleOverlays.kt:81)");
            }
            composer.startReplaceGroup(5004770);
            boolean zChangedInstance = composer.changedInstance(this.$this_CapsuleOverlay);
            final CapsuleController capsuleController = this.$this_CapsuleOverlay;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleOverlaysKt$CapsuleOverlay$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleOverlaysKt.AnonymousClass4.invoke$lambda$1$lambda$0(capsuleController, (Size) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            composer.endReplaceGroup();
            composer.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleOverlaysKt$CapsuleOverlay$4$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            CapsuleCardContentKt.OverlayMotion(true, function1, (Function0) objRememberedValue2, null, ComposableLambdaKt.rememberComposableLambda(-860426362, true, new AnonymousClass3(this.$this_CapsuleOverlay, this.$n, this.$v, this.$talking), composer, 54), composer, 24966, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    public static final String elapsed(CapsuleController capsuleController, Long l, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        composer.startReplaceGroup(-209323332);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-209323332, i, -1, "com.wangzan101.mika.capsule.elapsed (CapsuleOverlays.kt:108)");
        }
        if (l == null) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return null;
        }
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        composer.startReplaceGroup(1849434622);
        CapsuleOverlaysKt$elapsed$now$2$1 capsuleOverlaysKt$elapsed$now$2$1RememberedValue = composer.rememberedValue();
        if (capsuleOverlaysKt$elapsed$now$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
            capsuleOverlaysKt$elapsed$now$2$1RememberedValue = new CapsuleOverlaysKt$elapsed$now$2$1(null);
            composer.updateRememberedValue(capsuleOverlaysKt$elapsed$now$2$1RememberedValue);
        }
        composer.endReplaceGroup();
        String strClock = ChatCopy.INSTANCE.clock(elapsed$lambda$9(SnapshotStateKt.produceState(lValueOf, l, (Function2<? super ProduceStateScope<Long>, ? super Continuation<? super Unit>, ? extends Object>) capsuleOverlaysKt$elapsed$now$2$1RememberedValue, composer, i & 112)) - l.longValue());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strClock;
    }

    public static final String appLabel(CapsuleController capsuleController, String pkg) {
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        HashMap<String, String> appLabels$app_release = capsuleController.getAppLabels$app_release();
        String strAppLabel = appLabels$app_release.get(pkg);
        if (strAppLabel == null) {
            strAppLabel = ConfirmationNotifier.INSTANCE.appLabel(capsuleController.getContext(), pkg);
            appLabels$app_release.put(pkg, strAppLabel);
        }
        return strAppLabel;
    }

    public static final String reasonLabel(CapsuleController capsuleController, String reason) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(capsuleController, "<this>");
        Intrinsics.checkNotNullParameter(reason, "reason");
        switch (reason) {
            case "payment":
                numValueOf = Integer.valueOf(R.string.takeover_reason_payment);
                break;
            case "login":
                numValueOf = Integer.valueOf(R.string.takeover_reason_login);
                break;
            case "captcha":
                numValueOf = Integer.valueOf(R.string.takeover_reason_captcha);
                break;
            case "access_blocked":
                numValueOf = Integer.valueOf(R.string.takeover_reason_access_blocked);
                break;
            default:
                numValueOf = null;
                break;
        }
        if (numValueOf != null) {
            return capsuleController.getContext().getString(numValueOf.intValue());
        }
        return null;
    }

    private static final long elapsed$lambda$9(State<Long> state) {
        return state.getValue().longValue();
    }
}
