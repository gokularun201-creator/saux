package com.wangzan101.mika.capsule;

import android.view.View;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.ui.ChatCopy;
import com.wangzan101.mika.chat.ui.ChatTurnKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.voice.HoldToTalk;
import com.wangzan101.mika.voice.ui.VoiceHoldKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: CapsuleVoice.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a5\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0001¢\u0006\u0002\u0010\u0019\u001a7\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001c2\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00110\u001eH\u0003¢\u0006\u0002\u0010 \u001aA\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u001c2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00110(H\u0003¢\u0006\u0002\u0010)\u001a%\u0010*\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u001cH\u0003¢\u0006\u0002\u0010.\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000¨\u0006/²\u0006\n\u0010+\u001a\u00020,X\u008a\u0084\u0002²\u0006\n\u00100\u001a\u00020\u000fX\u008a\u0084\u0002²\u0006\n\u0010-\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\n\u00101\u001a\u00020\u000fX\u008a\u0084\u0002"}, d2 = {"PanelGap", "Landroidx/compose/ui/unit/Dp;", "F", "TargetsGap", "TargetSize", "PanelShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "HeadText", "Landroidx/compose/ui/text/TextStyle;", "TimeText", "ChipText", "SaidText", "FootText", "TargetText", "DIM", "", "CapsuleVoicePanel", "", "talk", "Lcom/wangzan101/mika/capsule/CapsuleTalk;", "anchorTop", "", "anchorBottom", "insetTop", "insetBottom", "(Lcom/wangzan101/mika/capsule/CapsuleTalk;IIIILandroidx/compose/runtime/Composer;I)V", "Targets", "show", "", "onPlaced", "Lkotlin/Function2;", "Landroidx/compose/ui/geometry/Rect;", "(Lcom/wangzan101/mika/capsule/CapsuleTalk;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Target", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "", "hot", "bad", "Lkotlin/Function1;", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Panel", "state", "Lcom/wangzan101/mika/voice/HoldToTalk$State;", "below", "(Lcom/wangzan101/mika/capsule/CapsuleTalk;Lcom/wangzan101/mika/voice/HoldToTalk$State;ZLandroidx/compose/runtime/Composer;I)V", "app_release", "dim", "scale"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CapsuleVoiceKt {
    private static final float DIM = 0.28f;
    private static final float PanelGap = Dp.m6302constructorimpl(16);
    private static final float TargetsGap = Dp.m6302constructorimpl(18);
    private static final float TargetSize = Dp.m6302constructorimpl(62);
    private static final RoundedCornerShape PanelShape = RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(Dp.m6302constructorimpl(24));
    private static final TextStyle HeadText = new TextStyle(0, TextUnitKt.getSp(12.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(17), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646141, (DefaultConstructorMarker) null);
    private static final TextStyle TimeText = new TextStyle(0, TextUnitKt.getSp(12.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, "tnum", 0, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(17), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646077, (DefaultConstructorMarker) null);
    private static final TextStyle ChipText = new TextStyle(0, TextUnitKt.getSp(11.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(15), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646141, (DefaultConstructorMarker) null);
    private static final TextStyle SaidText = new TextStyle(0, TextUnitKt.getSp(17.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(26), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646141, (DefaultConstructorMarker) null);
    private static final TextStyle FootText = new TextStyle(0, TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, TextAlign.INSTANCE.m6191getCentere0LSkKk(), 0, TextUnitKt.getSp(16), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16613373, (DefaultConstructorMarker) null);
    private static final TextStyle TargetText = new TextStyle(0, TextUnitKt.getSp(12.5d), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, new Shadow(Color.m3841copywmQWz5c$default(Color.INSTANCE.m3868getBlack0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), OffsetKt.Offset(0.0f, 1.0f), 3.0f, null), (DrawStyle) null, 0, 0, TextUnitKt.getSp(16), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16637945, (DefaultConstructorMarker) null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CapsuleVoicePanel$lambda$0(CapsuleTalk capsuleTalk, int i, int i2, int i3, int i4, int i5, Composer composer, int i6) {
        CapsuleVoicePanel(capsuleTalk, i, i2, i3, i4, composer, RecomposeScopeImplKt.updateChangedFlags(i5 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CapsuleVoicePanel$lambda$10(CapsuleTalk capsuleTalk, int i, int i2, int i3, int i4, int i5, Composer composer, int i6) {
        CapsuleVoicePanel(capsuleTalk, i, i2, i3, i4, composer, RecomposeScopeImplKt.updateChangedFlags(i5 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Panel$lambda$34(CapsuleTalk capsuleTalk, HoldToTalk.State state, boolean z, int i, Composer composer, int i2) {
        Panel(capsuleTalk, state, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Target$lambda$25(ImageVector imageVector, String str, boolean z, boolean z2, Function1 function1, int i, Composer composer, int i2) {
        Target(imageVector, str, z, z2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Targets$lambda$17(CapsuleTalk capsuleTalk, boolean z, Function2 function2, int i, Composer composer, int i2) {
        Targets(capsuleTalk, z, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CapsuleVoicePanel(final CapsuleTalk talk, final int i, final int i2, final int i3, final int i4, Composer composer, final int i5) {
        int i6;
        Intrinsics.checkNotNullParameter(talk, "talk");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1592911011);
        if ((i5 & 6) == 0) {
            i6 = (composerStartRestartGroup.changedInstance(talk) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= composerStartRestartGroup.changed(i2) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= composerStartRestartGroup.changed(i3) ? 2048 : 1024;
        }
        if ((i5 & CpioConstants.C_ISBLK) == 0) {
            i6 |= composerStartRestartGroup.changed(i4) ? 16384 : 8192;
        }
        if ((i6 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1592911011, i6, -1, "com.wangzan101.mika.capsule.CapsuleVoicePanel (CapsuleVoice.kt:339)");
            }
            if (!talk.getActive()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleVoiceKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CapsuleVoiceKt.CapsuleVoicePanel$lambda$0(talk, i, i2, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            boolean z = false;
            State stateCollectAsState = SnapshotStateKt.collectAsState(talk.getHold().getState(), null, composerStartRestartGroup, 0, 1);
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localView);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final View view = (View) objConsume;
            State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(DIM, MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6) ? AnimationSpecKt.snap$default(0, 1, null) : AnimationSpecKt.tween$default(200, 0, null, 6, null), 0.0f, "voice-dim", null, composerStartRestartGroup, 3078, 20);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierTestTag = TestTagKt.testTag(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.m3841copywmQWz5c$default(Color.INSTANCE.m3868getBlack0d7_KjU(), CapsuleVoicePanel$lambda$2(stateAnimateFloatAsState), 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), "capsule-voice");
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean z2 = ((i6 & 7168) == 2048) | ((57344 & i6) == 16384) | ((i6 & 112) == 32) | ((i6 & 896) == 256);
            CapsuleVoiceKt$CapsuleVoicePanel$3$1 capsuleVoiceKt$CapsuleVoicePanel$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || capsuleVoiceKt$CapsuleVoicePanel$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                capsuleVoiceKt$CapsuleVoicePanel$3$1RememberedValue = new CapsuleVoiceKt$CapsuleVoicePanel$3$1(i3, i4, i, i2, mutableState);
                composerStartRestartGroup.updateRememberedValue(capsuleVoiceKt$CapsuleVoicePanel$3$1RememberedValue);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) capsuleVoiceKt$CapsuleVoicePanel$3$1RememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            if (talk.getByTouch() && !talk.getReleased()) {
                z = true;
            }
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(talk) | composerStartRestartGroup.changedInstance(view);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleVoiceKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CapsuleVoiceKt.CapsuleVoicePanel$lambda$8$lambda$7$lambda$6(talk, view, (Rect) obj, (Rect) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            int i7 = i6 & 14;
            Targets(talk, z, (Function2) objRememberedValue2, composerStartRestartGroup, i7);
            Panel(talk, CapsuleVoicePanel$lambda$1(stateCollectAsState), CapsuleVoicePanel$lambda$4(mutableState), composerStartRestartGroup, i7);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleVoiceKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleVoiceKt.CapsuleVoicePanel$lambda$10(talk, i, i2, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CapsuleVoicePanel$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CapsuleVoicePanel$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final Rect CapsuleVoicePanel$onScreen(Rect rect, View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return rect.m3638translatek4lQ0M(OffsetKt.Offset(iArr[0], iArr[1]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CapsuleVoicePanel$lambda$8$lambda$7$lambda$6(CapsuleTalk capsuleTalk, View view, Rect cancel, Rect edit) {
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(edit, "edit");
        capsuleTalk.setCancelAt(CapsuleVoicePanel$onScreen(cancel, view));
        capsuleTalk.setEditAt(CapsuleVoicePanel$onScreen(edit, view));
        return Unit.INSTANCE;
    }

    private static final void Targets(final CapsuleTalk capsuleTalk, final boolean z, final Function2<? super Rect, ? super Rect, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1880021442);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(capsuleTalk) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1880021442, i2, -1, "com.wangzan101.mika.capsule.Targets (CapsuleVoice.kt:388)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Object obj = objRememberedValue;
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Rect[] rectArr = {Rect.INSTANCE.getZero(), Rect.INSTANCE.getZero()};
                composerStartRestartGroup.updateRememberedValue(rectArr);
                obj = rectArr;
            }
            final Rect[] rectArr2 = (Rect[]) obj;
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierAlpha = AlphaKt.alpha(Modifier.INSTANCE, z ? 1.0f : 0.0f);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(56));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierAlpha);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ImageVector close = MikaIcons.INSTANCE.getClose();
            String strStringResource = StringResources_androidKt.stringResource(R.string.capsule_voice_cancel, composerStartRestartGroup, 0);
            boolean z2 = z && capsuleTalk.getAim() == CapsuleVoice.Drop.Cancel;
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            int i3 = i2 & 896;
            boolean zChangedInstance = (i3 == 256) | composerStartRestartGroup.changedInstance(rectArr2);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleVoiceKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return CapsuleVoiceKt.Targets$lambda$16$lambda$13$lambda$12(rectArr2, function2, (Rect) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            Target(close, strStringResource, z2, true, (Function1) objRememberedValue2, composerStartRestartGroup, 3078);
            ImageVector edit = MikaIcons.INSTANCE.getEdit();
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.capsule_voice_edit, composerStartRestartGroup, 0);
            boolean z3 = z && capsuleTalk.getAim() == CapsuleVoice.Drop.Edit;
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(rectArr2) | (i3 == 256);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleVoiceKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return CapsuleVoiceKt.Targets$lambda$16$lambda$15$lambda$14(rectArr2, function2, (Rect) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            Target(edit, strStringResource2, z3, false, (Function1) objRememberedValue3, composerStartRestartGroup, 3078);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleVoiceKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return CapsuleVoiceKt.Targets$lambda$17(capsuleTalk, z, function2, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Targets$lambda$16$lambda$13$lambda$12(Rect[] rectArr, Function2 function2, Rect it) {
        Intrinsics.checkNotNullParameter(it, "it");
        rectArr[0] = it;
        if (!rectArr[1].isEmpty()) {
            function2.invoke(rectArr[0], rectArr[1]);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Targets$lambda$16$lambda$15$lambda$14(Rect[] rectArr, Function2 function2, Rect it) {
        Intrinsics.checkNotNullParameter(it, "it");
        rectArr[1] = it;
        if (!rectArr[0].isEmpty()) {
            function2.invoke(rectArr[0], rectArr[1]);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private static final void Target(final ImageVector imageVector, final String str, final boolean z, final boolean z2, final Function1<? super Rect, Unit> function1, Composer composer, final int i) {
        int i2;
        long accent;
        Composer composerStartRestartGroup = composer.startRestartGroup(726386396);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(imageVector) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 16384 : 8192;
        }
        int i3 = i2;
        if ((i3 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(726386396, i3, -1, "com.wangzan101.mika.capsule.Target (CapsuleVoice.kt:407)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            final State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(z ? 1.18f : 1.0f, MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6) ? AnimationSpecKt.snap$default(0, 1, null) : AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, "target", null, composerStartRestartGroup, 3072, 20);
            if (!z) {
                accent = Color.m3841copywmQWz5c$default(colors.getSurface(), 0.95f, 0.0f, 0.0f, 0.0f, 14, null);
            } else if (z2) {
                accent = colors.getBad();
            } else {
                accent = colors.getAccent();
            }
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerHorizontally, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Modifier modifierM728size3ABfNKs = SizeKt.m728size3ABfNKs(Modifier.INSTANCE, TargetSize);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z3 = (i3 & 57344) == 16384;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z3 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleVoiceKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleVoiceKt.Target$lambda$24$lambda$20$lambda$19(function1, (LayoutCoordinates) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifierM728size3ABfNKs, (Function1) objRememberedValue);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(stateAnimateFloatAsState);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleVoiceKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleVoiceKt.Target$lambda$24$lambda$22$lambda$21(stateAnimateFloatAsState, (GraphicsLayerScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierTestTag = TestTagKt.testTag(BackgroundKt.m237backgroundbw27NRU(CapsuleContentKt.glass(GraphicsLayerModifierKt.graphicsLayer(modifierOnGloballyPositioned, (Function1) objRememberedValue2), colors, RoundedCornerShapeKt.getCircleShape(), false), accent, RoundedCornerShapeKt.getCircleShape()), z2 ? "capsule-voice-cancel" : "capsule-voice-edit");
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            IconKt.m1832Iconww6aTOc(imageVector, (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(24)), z ? colors.getOnAccent() : colors.getInk(), composerStartRestartGroup, (i3 & 14) | 432, 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TextKt.m2375Text4IGK_g(str, (Modifier) null, Color.INSTANCE.m3879getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TargetText, composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 1575936, 57338);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleVoiceKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleVoiceKt.Target$lambda$25(imageVector, str, z, z2, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Target$lambda$24$lambda$20$lambda$19(Function1 function1, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(LayoutCoordinatesKt.boundsInWindow(it));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Target$lambda$24$lambda$22$lambda$21(State state, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setScaleX(Target$lambda$18(state));
        graphicsLayer.setScaleY(Target$lambda$18(state));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0453  */
    /* JADX WARN: Code duplicated, block: B:128:0x0464  */
    /* JADX WARN: Code duplicated, block: B:149:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:151:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:152:0x063f  */
    /* JADX WARN: Code duplicated, block: B:155:0x066c  */
    /* JADX WARN: Code duplicated, block: B:156:0x0670  */
    /* JADX WARN: Code duplicated, block: B:159:0x067e  */
    /* JADX WARN: Code duplicated, block: B:160:0x0680  */
    /* JADX WARN: Code duplicated, block: B:162:0x0683  */
    /* JADX WARN: Code duplicated, block: B:163:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:165:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:166:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:168:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:170:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:171:0x06de  */
    /* JADX WARN: Code duplicated, block: B:173:0x06e1  */
    /* JADX WARN: Multi-variable type inference failed */
    private static final void Panel(final CapsuleTalk capsuleTalk, final HoldToTalk.State state, final boolean z, Composer composer, final int i) {
        int i2;
        final long ink2;
        Composer composer2;
        Composer composer3;
        String str;
        Composer composer4;
        int i3;
        boolean z2;
        int i4;
        String strStringResource;
        String str2;
        String str3;
        Composer composer5;
        TextStyle textStyleM5813copyp1EtxEg;
        TextStyle textStyle;
        float f;
        Modifier modifierAlpha;
        boolean z3;
        String stable;
        String tail;
        int i5;
        Object obj;
        int i6;
        String strStringResource2;
        Composer composer6;
        Composer composerStartRestartGroup = composer.startRestartGroup(-523463753);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(capsuleTalk) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(state) : composerStartRestartGroup.changedInstance(state) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer6 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-523463753, i2, -1, "com.wangzan101.mika.capsule.Panel (CapsuleVoice.kt:433)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            HoldToTalk.State.Listening listening = state instanceof HoldToTalk.State.Listening ? (HoldToTalk.State.Listening) state : null;
            Object[] objArr = capsuleTalk.getReleased() || (state instanceof HoldToTalk.State.Converting);
            CapsuleVoice.Drop aim = objArr != false ? CapsuleVoice.Drop.Send : capsuleTalk.getAim();
            boolean z4 = aim == CapsuleVoice.Drop.Cancel;
            Object[] objArr2 = aim == CapsuleVoice.Drop.Edit;
            float f2 = 14;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.m735widthInVpY3zN4$default(PaddingKt.m685paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f2), 0.0f, 2, null), 0.0f, Dp.m6302constructorimpl(520), 1, null), 0.0f, 1, null);
            RoundedCornerShape roundedCornerShape = PanelShape;
            float f3 = 16;
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m686paddingqDBjuR0(CapsuleContentKt.glass(modifierFillMaxWidth$default, colors, roundedCornerShape, false).then(z4 ? BorderKt.m249borderxT4_qwU(Modifier.INSTANCE, Dp.m6302constructorimpl((float) 1.5d), colors.getBad(), roundedCornerShape) : Modifier.INSTANCE), Dp.m6302constructorimpl(f3), Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(f3), Dp.m6302constructorimpl(f2)), "capsule-voice-panel");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(102532212);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            float f4 = 8;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f4));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            if (z4) {
                ink2 = colors.getBad();
            } else {
                ink2 = (objArr2 == true || objArr == true) ? colors.getInk2() : colors.getAccent();
            }
            Modifier modifierM728size3ABfNKs = SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f4));
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(ink2);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleVoiceKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return CapsuleVoiceKt.Panel$lambda$33$lambda$29$lambda$27$lambda$26(ink2, (DrawScope) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            BoxKt.Box(DrawModifierKt.drawBehind(modifierM728size3ABfNKs, (Function1) objRememberedValue), composerStartRestartGroup, 0);
            TextKt.m2375Text4IGK_g(capsuleTalk.getTitle(), rowScopeInstance.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, HeadText, composerStartRestartGroup, 0, 1575984, 55288);
            composerStartRestartGroup.startReplaceGroup(154980110);
            if (capsuleTalk.getEngine().length() > 0) {
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(capsuleTalk.getEngine(), PaddingKt.m684paddingVpY3zN4(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, colors.getFill(), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(Dp.m6302constructorimpl(7))), Dp.m6302constructorimpl(f4), Dp.m6302constructorimpl(2)), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, ChipText, composer2, 0, 1575936, 57336);
            } else {
                composer2 = composerStartRestartGroup;
            }
            composer2.endReplaceGroup();
            Composer composer7 = composer2;
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer7, 0);
            composer7.startReplaceGroup(154991069);
            if (listening == null) {
                composer3 = composer7;
            } else {
                composer3 = composer7;
                TextKt.m2375Text4IGK_g(ChatCopy.INSTANCE.clock(listening.getElapsedMs()), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TimeText, composer3, 0, 1572864, 65530);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (listening != null) {
                str = listening.getStable() + listening.getTail();
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            if (objArr == true) {
                composer4 = composer3;
                composer4.startReplaceGroup(103461713);
                composer4.endReplaceGroup();
                strStringResource = "";
                i4 = 0;
                i3 = 1;
            } else {
                composer4 = composer3;
                if (listening != null) {
                    i3 = 1;
                    z2 = listening.getLive();
                    if (z2) {
                        composer4.startReplaceGroup(418980851);
                        i4 = 0;
                        strStringResource = StringResources_androidKt.stringResource(R.string.voice_say_now, composer4, 0);
                        composer4.endReplaceGroup();
                    } else {
                        i4 = 0;
                        composer4.startReplaceGroup(418982741);
                        strStringResource = StringResources_androidKt.stringResource(R.string.voice_recording, composer4, 0);
                        composer4.endReplaceGroup();
                    }
                } else {
                    i3 = 1;
                }
                if (z2) {
                    composer4.startReplaceGroup(418980851);
                    i4 = 0;
                    strStringResource = StringResources_androidKt.stringResource(R.string.voice_say_now, composer4, 0);
                    composer4.endReplaceGroup();
                } else {
                    i4 = 0;
                    composer4.startReplaceGroup(418982741);
                    strStringResource = StringResources_androidKt.stringResource(R.string.voice_recording, composer4, 0);
                    composer4.endReplaceGroup();
                }
            }
            if (objArr == true) {
                if ((str.length() == 0 ? i3 : i4) != 0) {
                    composer4.startReplaceGroup(103672360);
                    Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.m716heightInVpY3zN4$default(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i3, null), 0.0f, Dp.m6302constructorimpl(10), 0.0f, 0.0f, 13, null), Dp.m6302constructorimpl(52), 0.0f, 2, null), "capsule-voice-converting");
                    Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.Horizontal horizontalM564spacedByD5KLDUw = Arrangement.INSTANCE.m564spacedByD5KLDUw(Dp.m6302constructorimpl(f4), Alignment.INSTANCE.getCenterHorizontally());
                    ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalM564spacedByD5KLDUw, centerVertically2, composer4, 54);
                    ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer4, i4);
                    CompositionLocalMap currentCompositionLocalMap3 = composer4.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer4, modifierTestTag2);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer4.startReusableNode();
                    if (composer4.getInserting()) {
                        composer4.createNode(constructor3);
                    } else {
                        composer4.useNode();
                    }
                    Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer4);
                    Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer4, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    str2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                    ChatTurnKt.m7349Spinner9z6LAg8(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(15)), (MikaTheme.INSTANCE.getReduceMotion(composer4, 6) ? 1 : 0) ^ i3, colors.getAccentSoft(), colors.getAccent(), composer4, 6);
                    str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                    Composer composer8 = composer4;
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.voice_converting, composer4, 0), (Modifier) null, colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, SaidText, composer8, 0, 1575936, 57338);
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    composer8.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    composer8.endReplaceGroup();
                    composer5 = composer8;
                } else {
                    str2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                    str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                    composer5 = composer4;
                    composer5.startReplaceGroup(104231290);
                    if (z4) {
                        TextStyle textStyle2 = SaidText;
                        textStyleM5813copyp1EtxEg = textStyle2.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle2.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle2.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? textStyle2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle2.spanStyle.getTextDecoration() : TextDecoration.INSTANCE.getLineThrough(), (16777183 & 8192) != 0 ? textStyle2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? textStyle2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle2.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle2.paragraphStyle.getTextMotion() : null);
                    } else {
                        textStyleM5813copyp1EtxEg = SaidText;
                    }
                    textStyle = textStyleM5813copyp1EtxEg;
                    Modifier modifierM716heightInVpY3zN4$default = SizeKt.m716heightInVpY3zN4$default(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(10), 0.0f, 0.0f, 13, null), Dp.m6302constructorimpl(52), 0.0f, 2, null);
                    if (z4) {
                        f = 0.4f;
                    } else {
                        f = 1.0f;
                    }
                    modifierAlpha = AlphaKt.alpha(modifierM716heightInVpY3zN4$default, f);
                    if (str.length() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        composer5.startReplaceGroup(104484529);
                        TextKt.m2375Text4IGK_g(strStringResource, modifierAlpha, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 5, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composer5, 0, 3120, 55288);
                        composer5.endReplaceGroup();
                        composer5 = composer5;
                    } else {
                        composer5.startReplaceGroup(419018701);
                        if (listening != null) {
                            stable = listening.getStable();
                        } else {
                            stable = null;
                        }
                        if (stable == null) {
                            stable = "";
                        }
                        if (listening != null) {
                            tail = listening.getTail();
                        } else {
                            tail = null;
                        }
                        if (tail == null) {
                            tail = "";
                        }
                        VoiceHoldKt.HeardText(stable, tail, textStyle, 5, modifierAlpha, composer5, 3072, 0);
                        composer5.endReplaceGroup();
                    }
                    composer5.endReplaceGroup();
                }
            } else {
                str2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                composer5 = composer4;
                composer5.startReplaceGroup(104231290);
                if (z4) {
                    TextStyle textStyle3 = SaidText;
                    textStyleM5813copyp1EtxEg = textStyle3.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle3.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle3.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle3.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? textStyle3.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle3.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle3.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle3.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle3.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle3.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle3.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle3.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle3.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle3.spanStyle.getTextDecoration() : TextDecoration.INSTANCE.getLineThrough(), (16777183 & 8192) != 0 ? textStyle3.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle3.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle3.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? textStyle3.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle3.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle3.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle3.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle3.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle3.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle3.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle3.paragraphStyle.getTextMotion() : null);
                } else {
                    textStyleM5813copyp1EtxEg = SaidText;
                }
                textStyle = textStyleM5813copyp1EtxEg;
                Modifier modifierM716heightInVpY3zN4$default2 = SizeKt.m716heightInVpY3zN4$default(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(10), 0.0f, 0.0f, 13, null), Dp.m6302constructorimpl(52), 0.0f, 2, null);
                if (z4) {
                    f = 0.4f;
                } else {
                    f = 1.0f;
                }
                modifierAlpha = AlphaKt.alpha(modifierM716heightInVpY3zN4$default2, f);
                if (str.length() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    composer5.startReplaceGroup(104484529);
                    TextKt.m2375Text4IGK_g(strStringResource, modifierAlpha, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 5, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composer5, 0, 3120, 55288);
                    composer5.endReplaceGroup();
                    composer5 = composer5;
                } else {
                    composer5.startReplaceGroup(419018701);
                    if (listening != null) {
                        stable = listening.getStable();
                    } else {
                        stable = null;
                    }
                    if (stable == null) {
                        stable = "";
                    }
                    if (listening != null) {
                        tail = listening.getTail();
                    } else {
                        tail = null;
                    }
                    if (tail == null) {
                        tail = "";
                    }
                    VoiceHoldKt.HeardText(stable, tail, textStyle, 5, modifierAlpha, composer5, 3072, 0);
                    composer5.endReplaceGroup();
                }
                composer5.endReplaceGroup();
            }
            composer5.startReplaceGroup(419022581);
            if (objArr == true) {
                i5 = 0;
                obj = null;
                i6 = 1;
            } else {
                obj = null;
                i6 = 1;
                Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f4), 0.0f, 0.0f, 13, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer5, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer5, -1323940314, str2);
                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer5, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composer5.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer5, modifierM687paddingqDBjuR0$default);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer5, -692256719, str3);
                if (!(composer5.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer5.startReusableNode();
                if (composer5.getInserting()) {
                    composer5.createNode(constructor4);
                } else {
                    composer5.useNode();
                }
                Composer composerM3335constructorimpl4 = Updater.m3335constructorimpl(composer5);
                Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer5, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                i5 = 0;
                VoiceHoldKt.m9386VoiceWaveBx497Mc(listening != null ? listening.getLevel() : 0.0f, z4, MikaTheme.INSTANCE.getReduceMotion(composer5, 6), (z4 || objArr2 == true) ? colors.getInk3() : colors.getAccent(), composer5, 0);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
            }
            composer5.endReplaceGroup();
            if (objArr == true) {
                composer5.endReplaceGroup();
                composer6 = composer5;
            } else {
                if (!capsuleTalk.getByTouch()) {
                    composer5.startReplaceGroup(419035901);
                    strStringResource2 = StringResources_androidKt.stringResource(R.string.capsule_voice_foot_a11y, composer5, i5);
                    composer5.endReplaceGroup();
                } else if (z4) {
                    composer5.startReplaceGroup(419038175);
                    strStringResource2 = StringResources_androidKt.stringResource(R.string.capsule_voice_foot_cancel, composer5, i5);
                    composer5.endReplaceGroup();
                } else if (objArr2 == true) {
                    composer5.startReplaceGroup(419040445);
                    strStringResource2 = StringResources_androidKt.stringResource(R.string.capsule_voice_foot_edit, composer5, i5);
                    composer5.endReplaceGroup();
                } else {
                    if (((listening == null || listening.getLive() != i6) ? i5 : i6) != 0) {
                        composer5.startReplaceGroup(419043318);
                        strStringResource2 = StringResources_androidKt.stringResource(z ? R.string.capsule_voice_foot_send_down : R.string.capsule_voice_foot_send_up, composer5, i5);
                        composer5.endReplaceGroup();
                    } else {
                        composer5.startReplaceGroup(419047356);
                        strStringResource2 = StringResources_androidKt.stringResource(z ? R.string.capsule_voice_foot_convert_down : R.string.capsule_voice_foot_convert_up, composer5, i5);
                        composer5.endReplaceGroup();
                    }
                }
                Modifier modifierM687paddingqDBjuR0$default2 = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i6, obj), 0.0f, Dp.m6302constructorimpl(f4), 0.0f, 0.0f, 13, null);
                TextStyle textStyle4 = FootText;
                long ink3 = colors.getInk3();
                composer6 = composer5;
                TextKt.m2375Text4IGK_g(strStringResource2, modifierM687paddingqDBjuR0$default2, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle4, composer6, 48, 1575936, 57336);
                composer6.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer6);
            composer6.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer6.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleVoiceKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return CapsuleVoiceKt.Panel$lambda$34(capsuleTalk, state, z, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Panel$lambda$33$lambda$29$lambda$27$lambda$26(long j, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        DrawScope.m4379drawCircleVaOC9Bg$default(drawBehind, j, 0.0f, 0L, 0.0f, null, null, 0, WebSocketProtocol.PAYLOAD_SHORT, null);
        return Unit.INSTANCE;
    }

    private static final HoldToTalk.State CapsuleVoicePanel$lambda$1(State<? extends HoldToTalk.State> state) {
        return state.getValue();
    }

    private static final float CapsuleVoicePanel$lambda$2(State<Float> state) {
        return state.getValue().floatValue();
    }

    private static final float Target$lambda$18(State<Float> state) {
        return state.getValue().floatValue();
    }
}
