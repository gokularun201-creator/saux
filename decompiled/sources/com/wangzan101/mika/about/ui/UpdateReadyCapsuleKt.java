package com.wangzan101.mika.about.ui;

import androidx.activity.compose.BackHandlerKt;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteractionKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.about.ReleaseInfo;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.ui.components.GlassBackdrop;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: UpdateReadyCapsule.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\u001aW\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0001¢\u0006\u0002\u0010\r\u001a-\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0003¢\u0006\u0002\u0010\u0012\u001a5\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0003¢\u0006\u0002\u0010\u0016¨\u0006\u0017²\u0006\n\u0010\u0018\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\n\u0010\u0019\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\n\u0010\u001a\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\u0010\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006X\u008a\u0084\u0002"}, d2 = {"UpdateReadyCapsule", "", "Landroidx/compose/foundation/layout/BoxScope;", "release", "Lcom/wangzan101/mika/about/ReleaseInfo;", "onInstall", "Lkotlin/Function0;", "onTimeout", "onDisable", "backdrop", "Lcom/wangzan101/mika/ui/components/GlassBackdrop;", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/foundation/layout/BoxScope;Lcom/wangzan101/mika/about/ReleaseInfo;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/ui/components/GlassBackdrop;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "UpdateGlassClose", "label", "", "onClick", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "UpdateGlassAction", "primary", "", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_release", "hovered", UiStates.PRESSED, "focused", "resumed", "confirmDisable", "dismiss"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UpdateReadyCapsuleKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateGlassAction$lambda$32(String str, boolean z, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        UpdateGlassAction(str, z, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateGlassClose$lambda$30(String str, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        UpdateGlassClose(str, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateReadyCapsule$lambda$28(BoxScope boxScope, ReleaseInfo releaseInfo, Function0 function0, Function0 function1, Function0 function2, GlassBackdrop glassBackdrop, Modifier modifier, int i, int i2, Composer composer, int i3) {
        UpdateReadyCapsule(boxScope, releaseInfo, function0, function1, function2, glassBackdrop, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x017d  */
    /* JADX WARN: Code duplicated, block: B:103:0x019e  */
    /* JADX WARN: Code duplicated, block: B:106:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:110:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:113:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:116:0x022f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0244  */
    /* JADX WARN: Code duplicated, block: B:127:0x027a  */
    /* JADX WARN: Code duplicated, block: B:129:0x0282  */
    /* JADX WARN: Code duplicated, block: B:132:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:133:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:136:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:138:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:141:0x0322  */
    /* JADX WARN: Code duplicated, block: B:144:0x037a  */
    /* JADX WARN: Code duplicated, block: B:146:0x038c  */
    /* JADX WARN: Code duplicated, block: B:148:0x0394  */
    /* JADX WARN: Code duplicated, block: B:151:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:154:0x0403  */
    /* JADX WARN: Code duplicated, block: B:155:0x0407  */
    /* JADX WARN: Code duplicated, block: B:158:0x042c  */
    /* JADX WARN: Code duplicated, block: B:160:0x043a  */
    /* JADX WARN: Code duplicated, block: B:163:0x0497  */
    /* JADX WARN: Code duplicated, block: B:166:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:168:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:172:0x053f  */
    /* JADX WARN: Code duplicated, block: B:176:0x054a  */
    /* JADX WARN: Code duplicated, block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:85:0x0102  */
    /* JADX WARN: Code duplicated, block: B:88:0x0126  */
    /* JADX WARN: Code duplicated, block: B:90:0x012e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0131  */
    /* JADX WARN: Code duplicated, block: B:93:0x0134  */
    /* JADX WARN: Code duplicated, block: B:97:0x0153  */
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
    public static final void UpdateReadyCapsule(final BoxScope boxScope, final ReleaseInfo release, final Function0<Unit> onInstall, final Function0<Unit> onTimeout, final Function0<Unit> onDisable, final GlassBackdrop glassBackdrop, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Modifier modifier3;
        final boolean reduceMotion;
        boolean zChanged;
        Object objRememberedValue;
        float f;
        final Animatable animatable;
        Object objRememberedValue2;
        State<Boolean> stateCollectIsHoveredAsState;
        Object objRememberedValue3;
        final MutableState mutableState;
        Object objRememberedValue4;
        final MutableState mutableState2;
        boolean zChanged2;
        Object objRememberedValue5;
        final MutableState mutableState3;
        Object objRememberedValue6;
        State stateRememberUpdatedState;
        boolean z;
        boolean zChanged3;
        UpdateReadyCapsuleKt$UpdateReadyCapsule$2$1 updateReadyCapsuleKt$UpdateReadyCapsule$2$1RememberedValue;
        long j;
        boolean zChangedInstance;
        Object objRememberedValue7;
        Object objRememberedValue8;
        int i5;
        final Modifier modifier4;
        boolean zChanged4;
        Object objRememberedValue9;
        final String strStringResource;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Object objRememberedValue10;
        boolean zChanged5;
        Object objRememberedValue11;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(boxScope, "<this>");
        Intrinsics.checkNotNullParameter(release, "release");
        Intrinsics.checkNotNullParameter(onInstall, "onInstall");
        Intrinsics.checkNotNullParameter(onTimeout, "onTimeout");
        Intrinsics.checkNotNullParameter(onDisable, "onDisable");
        Composer composerStartRestartGroup = composer.startRestartGroup(362830111);
        if ((i2 & Integer.MIN_VALUE) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(boxScope) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 1) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(release) ? 32 : 16;
        }
        if ((i2 & 2) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onInstall) ? 256 : 128;
        }
        if ((i2 & 4) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onTimeout) ? 2048 : 1024;
        }
        if ((i2 & 8) != 0) {
            i3 |= CpioConstants.C_ISBLK;
        } else if ((i & CpioConstants.C_ISBLK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onDisable) ? 16384 : 8192;
        }
        if ((i2 & 16) != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i3 |= composerStartRestartGroup.changed(glassBackdrop) ? 131072 : 65536;
        }
        int i6 = i2 & 32;
        if (i6 == 0) {
            if ((1572864 & i) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 1048576 : 524288;
            }
            i4 = i3;
            if ((599187 & i4) == 599186 || !composerStartRestartGroup.getSkipping()) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(362830111, i4, -1, "com.wangzan101.mika.about.ui.UpdateReadyCapsule (UpdateReadyCapsule.kt:69)");
                }
                reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
                String apkUrl = release.getApkUrl();
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(apkUrl);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    if (reduceMotion) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    objRememberedValue = AnimatableKt.Animatable$default(f, 0.0f, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                animatable = (Animatable) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                MutableInteractionSource mutableInteractionSource2 = mutableInteractionSource;
                stateCollectIsHoveredAsState = HoverInteractionKt.collectIsHoveredAsState(mutableInteractionSource2, composerStartRestartGroup, 6);
                State<Boolean> stateCollectIsPressedAsState = PressInteractionKt.collectIsPressedAsState(mutableInteractionSource2, composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                    objRememberedValue4 = mutableStateMutableStateOf$default;
                }
                mutableState2 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                String apkUrl2 = release.getApkUrl();
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged2 = composerStartRestartGroup.changed(apkUrl2);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (zChanged2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                    objRememberedValue5 = mutableStateMutableStateOf$default2;
                }
                mutableState3 = (MutableState) objRememberedValue5;
                composerStartRestartGroup.endReplaceGroup();
                Unit unit = Unit.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$15$lambda$14(mutableState2, (LifecycleResumePauseEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifier5 = modifier3;
                LifecycleEffectKt.LifecycleResumeEffect(unit, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) objRememberedValue6, composerStartRestartGroup, 390, 2);
                stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(onTimeout, composerStartRestartGroup, (i4 >> 9) & 14);
                if (!UpdateReadyCapsule$lambda$2(stateCollectIsHoveredAsState) || UpdateReadyCapsule$lambda$3(stateCollectIsPressedAsState) || UpdateReadyCapsule$lambda$5(mutableState) || UpdateReadyCapsule$lambda$11(mutableState3)) {
                    z = true;
                } else {
                    z = false;
                }
                Object[] objArr = {animatable, Boolean.valueOf(z), Boolean.valueOf(UpdateReadyCapsule$lambda$8(mutableState2)), Boolean.valueOf(reduceMotion)};
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                zChanged3 = composerStartRestartGroup.changed(reduceMotion) | composerStartRestartGroup.changedInstance(animatable) | composerStartRestartGroup.changed(z) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                updateReadyCapsuleKt$UpdateReadyCapsule$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged3 || updateReadyCapsuleKt$UpdateReadyCapsule$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    updateReadyCapsuleKt$UpdateReadyCapsule$2$1RememberedValue = new UpdateReadyCapsuleKt$UpdateReadyCapsule$2$1(reduceMotion, animatable, z, mutableState2, stateRememberUpdatedState, null);
                    composerStartRestartGroup.updateRememberedValue(updateReadyCapsuleKt$UpdateReadyCapsule$2$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(objArr, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) updateReadyCapsuleKt$UpdateReadyCapsule$2$1RememberedValue, composerStartRestartGroup, 0);
                UpdateGlassMaterial updateGlassMaterial = UpdateGlassMaterial.Capsule;
                if (MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getIsDark()) {
                    j = 4286637473L;
                } else {
                    j = 4280515394L;
                }
                long jColor = ColorKt.Color(j);
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m730sizeVpY3zN4(modifier5, Dp.m6302constructorimpl(updateGlassMaterial.getWidth()), Dp.m6302constructorimpl(updateGlassMaterial.getHeight())), "update-ready-capsule");
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChangedInstance = composerStartRestartGroup.changedInstance(animatable) | composerStartRestartGroup.changed(reduceMotion);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$19$lambda$18(animatable, reduceMotion, (GraphicsLayerScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifierTestTag, (Function1) objRememberedValue7);
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$21$lambda$20(mutableState, (FocusState) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                composerStartRestartGroup.endReplaceGroup();
                i5 = ((i4 >> 12) & 112) | 3078;
                UpdateGlassSurfaceKt.UpdateGlassSurface(updateGlassMaterial, glassBackdrop, HoverableKt.hoverable$default(FocusableKt.focusGroup(FocusChangedModifierKt.onFocusChanged(modifierGraphicsLayer, (Function1) objRememberedValue8)), mutableInteractionSource, false, 2, null), ComposableLambdaKt.rememberComposableLambda(-2002487872, true, new AnonymousClass5(mutableInteractionSource, onInstall, mutableState3, jColor, release), composerStartRestartGroup, 54), composerStartRestartGroup, i5, 0);
                if (UpdateReadyCapsule$lambda$11(mutableState3)) {
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged4 = composerStartRestartGroup.changed(mutableState3);
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (zChanged4 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$23$lambda$22(mutableState3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    Function0 function0 = (Function0) objRememberedValue9;
                    composerStartRestartGroup.endReplaceGroup();
                    UpdateGlassMaterial updateGlassMaterial2 = UpdateGlassMaterial.Confirmation;
                    strStringResource = StringResources_androidKt.stringResource(R.string.about_auto_update_confirm_title, composerStartRestartGroup, 0);
                    BackHandlerKt.BackHandler(false, function0, composerStartRestartGroup, 0, 1);
                    Modifier modifierTestTag2 = TestTagKt.testTag(boxScope.matchParentSize(Modifier.INSTANCE), "update-glass-confirmation");
                    Alignment center = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag2);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                    composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    Modifier modifierM238backgroundbw27NRU$default = BackgroundKt.m238backgroundbw27NRU$default(BoxScopeInstance.INSTANCE.matchParentSize(Modifier.INSTANCE), Color.m3841copywmQWz5c$default(UpdateGlassSurfaceKt.getUpdateGlassScrim(), updateGlassMaterial2.getScrim(), 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    BoxKt.Box(ClickableKt.m269clickableO2vRcR0$default(modifierM238backgroundbw27NRU$default, (MutableInteractionSource) objRememberedValue10, null, false, StringResources_androidKt.stringResource(R.string.cancel, composerStartRestartGroup, 0), null, function0, 20, null), composerStartRestartGroup, 0);
                    Modifier modifierM730sizeVpY3zN4 = SizeKt.m730sizeVpY3zN4(Modifier.INSTANCE, Dp.m6302constructorimpl(updateGlassMaterial2.getWidth()), Dp.m6302constructorimpl(updateGlassMaterial2.getHeight()));
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged5 = composerStartRestartGroup.changed(strStringResource);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (zChanged5 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$27$lambda$26$lambda$25(strStringResource, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    UpdateGlassSurfaceKt.UpdateGlassSurface(updateGlassMaterial2, glassBackdrop, SemanticsModifierKt.semantics$default(modifierM730sizeVpY3zN4, false, (Function1) objRememberedValue11, 1, null), ComposableLambdaKt.rememberComposableLambda(-1367066079, true, new UpdateReadyCapsuleKt$UpdateReadyCapsule$6$3(function0, strStringResource, release, onInstall, onDisable), composerStartRestartGroup, 54), composerStartRestartGroup, i5, 0);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier4 = modifier5;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier4 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$28(boxScope, release, onInstall, onTimeout, onDisable, glassBackdrop, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 1572864;
        modifier2 = modifier;
        i4 = i3;
        if ((599187 & i4) == 599186) {
            if (i6 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(362830111, i4, -1, "com.wangzan101.mika.about.ui.UpdateReadyCapsule (UpdateReadyCapsule.kt:69)");
            }
            reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
            String apkUrl3 = release.getApkUrl();
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged = composerStartRestartGroup.changed(apkUrl3);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                if (reduceMotion) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                objRememberedValue = AnimatableKt.Animatable$default(f, 0.0f, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                if (reduceMotion) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                objRememberedValue = AnimatableKt.Animatable$default(f, 0.0f, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            animatable = (Animatable) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableInteractionSource mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource3;
            stateCollectIsHoveredAsState = HoverInteractionKt.collectIsHoveredAsState(mutableInteractionSource4, composerStartRestartGroup, 6);
            State<Boolean> stateCollectIsPressedAsState2 = PressInteractionKt.collectIsPressedAsState(mutableInteractionSource4, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableState = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default3);
                objRememberedValue4 = mutableStateMutableStateOf$default3;
            }
            mutableState2 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            String apkUrl4 = release.getApkUrl();
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged2 = composerStartRestartGroup.changed(apkUrl4);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged2) {
                MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default4);
                objRememberedValue5 = mutableStateMutableStateOf$default4;
            } else {
                MutableState mutableStateMutableStateOf$default5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default5);
                objRememberedValue5 = mutableStateMutableStateOf$default5;
            }
            mutableState3 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            Unit unit2 = Unit.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(5004770);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$15$lambda$14(mutableState2, (LifecycleResumePauseEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifier6 = modifier3;
            LifecycleEffectKt.LifecycleResumeEffect(unit2, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) objRememberedValue6, composerStartRestartGroup, 390, 2);
            stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(onTimeout, composerStartRestartGroup, (i4 >> 9) & 14);
            if (UpdateReadyCapsule$lambda$2(stateCollectIsHoveredAsState)) {
                z = true;
            } else {
                z = true;
            }
            Object[] objArr2 = {animatable, Boolean.valueOf(z), Boolean.valueOf(UpdateReadyCapsule$lambda$8(mutableState2)), Boolean.valueOf(reduceMotion)};
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            zChanged3 = composerStartRestartGroup.changed(reduceMotion) | composerStartRestartGroup.changedInstance(animatable) | composerStartRestartGroup.changed(z) | composerStartRestartGroup.changed(stateRememberUpdatedState);
            updateReadyCapsuleKt$UpdateReadyCapsule$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged3) {
                updateReadyCapsuleKt$UpdateReadyCapsule$2$1RememberedValue = new UpdateReadyCapsuleKt$UpdateReadyCapsule$2$1(reduceMotion, animatable, z, mutableState2, stateRememberUpdatedState, null);
                composerStartRestartGroup.updateRememberedValue(updateReadyCapsuleKt$UpdateReadyCapsule$2$1RememberedValue);
            } else {
                updateReadyCapsuleKt$UpdateReadyCapsule$2$1RememberedValue = new UpdateReadyCapsuleKt$UpdateReadyCapsule$2$1(reduceMotion, animatable, z, mutableState2, stateRememberUpdatedState, null);
                composerStartRestartGroup.updateRememberedValue(updateReadyCapsuleKt$UpdateReadyCapsule$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(objArr2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) updateReadyCapsuleKt$UpdateReadyCapsule$2$1RememberedValue, composerStartRestartGroup, 0);
            UpdateGlassMaterial updateGlassMaterial3 = UpdateGlassMaterial.Capsule;
            if (MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getIsDark()) {
                j = 4286637473L;
            } else {
                j = 4280515394L;
            }
            long jColor2 = ColorKt.Color(j);
            Modifier modifierTestTag3 = TestTagKt.testTag(SizeKt.m730sizeVpY3zN4(modifier6, Dp.m6302constructorimpl(updateGlassMaterial3.getWidth()), Dp.m6302constructorimpl(updateGlassMaterial3.getHeight())), "update-ready-capsule");
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChangedInstance = composerStartRestartGroup.changedInstance(animatable) | composerStartRestartGroup.changed(reduceMotion);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$19$lambda$18(animatable, reduceMotion, (GraphicsLayerScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            } else {
                objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$19$lambda$18(animatable, reduceMotion, (GraphicsLayerScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierGraphicsLayer2 = GraphicsLayerModifierKt.graphicsLayer(modifierTestTag3, (Function1) objRememberedValue7);
            composerStartRestartGroup.startReplaceGroup(5004770);
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$21$lambda$20(mutableState, (FocusState) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            composerStartRestartGroup.endReplaceGroup();
            i5 = ((i4 >> 12) & 112) | 3078;
            UpdateGlassSurfaceKt.UpdateGlassSurface(updateGlassMaterial3, glassBackdrop, HoverableKt.hoverable$default(FocusableKt.focusGroup(FocusChangedModifierKt.onFocusChanged(modifierGraphicsLayer2, (Function1) objRememberedValue8)), mutableInteractionSource3, false, 2, null), ComposableLambdaKt.rememberComposableLambda(-2002487872, true, new AnonymousClass5(mutableInteractionSource3, onInstall, mutableState3, jColor2, release), composerStartRestartGroup, 54), composerStartRestartGroup, i5, 0);
            if (UpdateReadyCapsule$lambda$11(mutableState3)) {
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged4 = composerStartRestartGroup.changed(mutableState3);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (zChanged4) {
                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$23$lambda$22(mutableState3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                } else {
                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$23$lambda$22(mutableState3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                Function0 function1 = (Function0) objRememberedValue9;
                composerStartRestartGroup.endReplaceGroup();
                UpdateGlassMaterial updateGlassMaterial4 = UpdateGlassMaterial.Confirmation;
                strStringResource = StringResources_androidKt.stringResource(R.string.about_auto_update_confirm_title, composerStartRestartGroup, 0);
                BackHandlerKt.BackHandler(false, function1, composerStartRestartGroup, 0, 1);
                Modifier modifierTestTag4 = TestTagKt.testTag(boxScope.matchParentSize(Modifier.INSTANCE), "update-glass-confirmation");
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag4);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                Modifier modifierM238backgroundbw27NRU$default2 = BackgroundKt.m238backgroundbw27NRU$default(BoxScopeInstance.INSTANCE.matchParentSize(Modifier.INSTANCE), Color.m3841copywmQWz5c$default(UpdateGlassSurfaceKt.getUpdateGlassScrim(), updateGlassMaterial4.getScrim(), 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                composerStartRestartGroup.endReplaceGroup();
                BoxKt.Box(ClickableKt.m269clickableO2vRcR0$default(modifierM238backgroundbw27NRU$default2, (MutableInteractionSource) objRememberedValue10, null, false, StringResources_androidKt.stringResource(R.string.cancel, composerStartRestartGroup, 0), null, function1, 20, null), composerStartRestartGroup, 0);
                Modifier modifierM730sizeVpY3zN5 = SizeKt.m730sizeVpY3zN4(Modifier.INSTANCE, Dp.m6302constructorimpl(updateGlassMaterial4.getWidth()), Dp.m6302constructorimpl(updateGlassMaterial4.getHeight()));
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged5 = composerStartRestartGroup.changed(strStringResource);
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (zChanged5) {
                    objRememberedValue11 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$27$lambda$26$lambda$25(strStringResource, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                } else {
                    objRememberedValue11 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$27$lambda$26$lambda$25(strStringResource, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                }
                composerStartRestartGroup.endReplaceGroup();
                UpdateGlassSurfaceKt.UpdateGlassSurface(updateGlassMaterial4, glassBackdrop, SemanticsModifierKt.semantics$default(modifierM730sizeVpY3zN5, false, (Function1) objRememberedValue11, 1, null), ComposableLambdaKt.rememberComposableLambda(-1367066079, true, new UpdateReadyCapsuleKt$UpdateReadyCapsule$6$3(function1, strStringResource, release, onInstall, onDisable), composerStartRestartGroup, 54), composerStartRestartGroup, i5, 0);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier6;
        } else {
            if (i6 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(362830111, i4, -1, "com.wangzan101.mika.about.ui.UpdateReadyCapsule (UpdateReadyCapsule.kt:69)");
            }
            reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composerStartRestartGroup, 6);
            String apkUrl5 = release.getApkUrl();
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged = composerStartRestartGroup.changed(apkUrl5);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                if (reduceMotion) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                objRememberedValue = AnimatableKt.Animatable$default(f, 0.0f, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                if (reduceMotion) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                objRememberedValue = AnimatableKt.Animatable$default(f, 0.0f, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            animatable = (Animatable) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableInteractionSource mutableInteractionSource5 = (MutableInteractionSource) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource5;
            stateCollectIsHoveredAsState = HoverInteractionKt.collectIsHoveredAsState(mutableInteractionSource6, composerStartRestartGroup, 6);
            State<Boolean> stateCollectIsPressedAsState3 = PressInteractionKt.collectIsPressedAsState(mutableInteractionSource6, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableState = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default6);
                objRememberedValue4 = mutableStateMutableStateOf$default6;
            }
            mutableState2 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            String apkUrl6 = release.getApkUrl();
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged2 = composerStartRestartGroup.changed(apkUrl6);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged2) {
                MutableState mutableStateMutableStateOf$default7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default7);
                objRememberedValue5 = mutableStateMutableStateOf$default7;
            } else {
                MutableState mutableStateMutableStateOf$default8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default8);
                objRememberedValue5 = mutableStateMutableStateOf$default8;
            }
            mutableState3 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            Unit unit3 = Unit.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(5004770);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$15$lambda$14(mutableState2, (LifecycleResumePauseEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifier7 = modifier3;
            LifecycleEffectKt.LifecycleResumeEffect(unit3, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) objRememberedValue6, composerStartRestartGroup, 390, 2);
            stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(onTimeout, composerStartRestartGroup, (i4 >> 9) & 14);
            if (UpdateReadyCapsule$lambda$2(stateCollectIsHoveredAsState)) {
                z = true;
            } else {
                z = true;
            }
            Object[] objArr3 = {animatable, Boolean.valueOf(z), Boolean.valueOf(UpdateReadyCapsule$lambda$8(mutableState2)), Boolean.valueOf(reduceMotion)};
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            zChanged3 = composerStartRestartGroup.changed(reduceMotion) | composerStartRestartGroup.changedInstance(animatable) | composerStartRestartGroup.changed(z) | composerStartRestartGroup.changed(stateRememberUpdatedState);
            updateReadyCapsuleKt$UpdateReadyCapsule$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged3) {
                updateReadyCapsuleKt$UpdateReadyCapsule$2$1RememberedValue = new UpdateReadyCapsuleKt$UpdateReadyCapsule$2$1(reduceMotion, animatable, z, mutableState2, stateRememberUpdatedState, null);
                composerStartRestartGroup.updateRememberedValue(updateReadyCapsuleKt$UpdateReadyCapsule$2$1RememberedValue);
            } else {
                updateReadyCapsuleKt$UpdateReadyCapsule$2$1RememberedValue = new UpdateReadyCapsuleKt$UpdateReadyCapsule$2$1(reduceMotion, animatable, z, mutableState2, stateRememberUpdatedState, null);
                composerStartRestartGroup.updateRememberedValue(updateReadyCapsuleKt$UpdateReadyCapsule$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(objArr3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) updateReadyCapsuleKt$UpdateReadyCapsule$2$1RememberedValue, composerStartRestartGroup, 0);
            UpdateGlassMaterial updateGlassMaterial5 = UpdateGlassMaterial.Capsule;
            if (MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getIsDark()) {
                j = 4286637473L;
            } else {
                j = 4280515394L;
            }
            long jColor3 = ColorKt.Color(j);
            Modifier modifierTestTag5 = TestTagKt.testTag(SizeKt.m730sizeVpY3zN4(modifier7, Dp.m6302constructorimpl(updateGlassMaterial5.getWidth()), Dp.m6302constructorimpl(updateGlassMaterial5.getHeight())), "update-ready-capsule");
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChangedInstance = composerStartRestartGroup.changedInstance(animatable) | composerStartRestartGroup.changed(reduceMotion);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$19$lambda$18(animatable, reduceMotion, (GraphicsLayerScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            } else {
                objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$19$lambda$18(animatable, reduceMotion, (GraphicsLayerScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierGraphicsLayer3 = GraphicsLayerModifierKt.graphicsLayer(modifierTestTag5, (Function1) objRememberedValue7);
            composerStartRestartGroup.startReplaceGroup(5004770);
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$21$lambda$20(mutableState, (FocusState) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            composerStartRestartGroup.endReplaceGroup();
            i5 = ((i4 >> 12) & 112) | 3078;
            UpdateGlassSurfaceKt.UpdateGlassSurface(updateGlassMaterial5, glassBackdrop, HoverableKt.hoverable$default(FocusableKt.focusGroup(FocusChangedModifierKt.onFocusChanged(modifierGraphicsLayer3, (Function1) objRememberedValue8)), mutableInteractionSource5, false, 2, null), ComposableLambdaKt.rememberComposableLambda(-2002487872, true, new AnonymousClass5(mutableInteractionSource5, onInstall, mutableState3, jColor3, release), composerStartRestartGroup, 54), composerStartRestartGroup, i5, 0);
            if (UpdateReadyCapsule$lambda$11(mutableState3)) {
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged4 = composerStartRestartGroup.changed(mutableState3);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (zChanged4) {
                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$23$lambda$22(mutableState3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                } else {
                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$23$lambda$22(mutableState3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                Function0 function2 = (Function0) objRememberedValue9;
                composerStartRestartGroup.endReplaceGroup();
                UpdateGlassMaterial updateGlassMaterial6 = UpdateGlassMaterial.Confirmation;
                strStringResource = StringResources_androidKt.stringResource(R.string.about_auto_update_confirm_title, composerStartRestartGroup, 0);
                BackHandlerKt.BackHandler(false, function2, composerStartRestartGroup, 0, 1);
                Modifier modifierTestTag6 = TestTagKt.testTag(boxScope.matchParentSize(Modifier.INSTANCE), "update-glass-confirmation");
                Alignment center3 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag6);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                Modifier modifierM238backgroundbw27NRU$default3 = BackgroundKt.m238backgroundbw27NRU$default(BoxScopeInstance.INSTANCE.matchParentSize(Modifier.INSTANCE), Color.m3841copywmQWz5c$default(UpdateGlassSurfaceKt.getUpdateGlassScrim(), updateGlassMaterial6.getScrim(), 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                composerStartRestartGroup.endReplaceGroup();
                BoxKt.Box(ClickableKt.m269clickableO2vRcR0$default(modifierM238backgroundbw27NRU$default3, (MutableInteractionSource) objRememberedValue10, null, false, StringResources_androidKt.stringResource(R.string.cancel, composerStartRestartGroup, 0), null, function2, 20, null), composerStartRestartGroup, 0);
                Modifier modifierM730sizeVpY3zN6 = SizeKt.m730sizeVpY3zN4(Modifier.INSTANCE, Dp.m6302constructorimpl(updateGlassMaterial6.getWidth()), Dp.m6302constructorimpl(updateGlassMaterial6.getHeight()));
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged5 = composerStartRestartGroup.changed(strStringResource);
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (zChanged5) {
                    objRememberedValue11 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$27$lambda$26$lambda$25(strStringResource, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                } else {
                    objRememberedValue11 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$27$lambda$26$lambda$25(strStringResource, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                }
                composerStartRestartGroup.endReplaceGroup();
                UpdateGlassSurfaceKt.UpdateGlassSurface(updateGlassMaterial6, glassBackdrop, SemanticsModifierKt.semantics$default(modifierM730sizeVpY3zN6, false, (Function1) objRememberedValue11, 1, null), ComposableLambdaKt.rememberComposableLambda(-1367066079, true, new UpdateReadyCapsuleKt$UpdateReadyCapsule$6$3(function2, strStringResource, release, onInstall, onDisable), composerStartRestartGroup, 54), composerStartRestartGroup, i5, 0);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier7;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$28(boxScope, release, onInstall, onTimeout, onDisable, glassBackdrop, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean UpdateReadyCapsule$lambda$5(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void UpdateReadyCapsule$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean UpdateReadyCapsule$lambda$8(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UpdateReadyCapsule$lambda$9(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean UpdateReadyCapsule$lambda$11(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UpdateReadyCapsule$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecyclePauseOrDisposeEffectResult UpdateReadyCapsule$lambda$15$lambda$14(final MutableState mutableState, final LifecycleResumePauseEffectScope LifecycleResumeEffect) {
        Intrinsics.checkNotNullParameter(LifecycleResumeEffect, "$this$LifecycleResumeEffect");
        UpdateReadyCapsule$lambda$9(mutableState, true);
        return new LifecyclePauseOrDisposeEffectResult() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$UpdateReadyCapsule$lambda$15$lambda$14$$inlined$onPauseOrDispose$1
            @Override // androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult
            public void runPauseOrOnDisposeEffect() {
                LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope = LifecycleResumeEffect;
                UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$9(mutableState, false);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateReadyCapsule$lambda$19$lambda$18(Animatable animatable, boolean z, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha(((Number) animatable.getValue()).floatValue());
        graphicsLayer.setTranslationY(z ? 0.0f : (-graphicsLayer.mo375toPx0680j_4(Dp.m6302constructorimpl(52))) * (1.0f - ((Number) animatable.getValue()).floatValue()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$UpdateReadyCapsule$5, reason: invalid class name */
    /* JADX INFO: compiled from: UpdateReadyCapsule.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function3<BoxScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmDisable$delegate;
        final /* synthetic */ MutableInteractionSource $interaction;
        final /* synthetic */ Function0<Unit> $onInstall;
        final /* synthetic */ ReleaseInfo $release;
        final /* synthetic */ long $success;

        AnonymousClass5(MutableInteractionSource mutableInteractionSource, Function0<Unit> function0, MutableState<Boolean> mutableState, long j, ReleaseInfo releaseInfo) {
            this.$interaction = mutableInteractionSource;
            this.$onInstall = function0;
            this.$confirmDisable$delegate = mutableState;
            this.$success = j;
            this.$release = releaseInfo;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer, Integer num) {
            invoke(boxScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4$lambda$3(MutableState mutableState) {
            UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$12(mutableState, true);
            return Unit.INSTANCE;
        }

        public final void invoke(BoxScope UpdateGlassSurface, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(UpdateGlassSurface, "$this$UpdateGlassSurface");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2002487872, i, -1, "com.wangzan101.mika.about.ui.UpdateReadyCapsule.<anonymous> (UpdateReadyCapsule.kt:108)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            MutableInteractionSource mutableInteractionSource = this.$interaction;
            Function0<Unit> function0 = this.$onInstall;
            final MutableState<Boolean> mutableState = this.$confirmDisable$delegate;
            long j = this.$success;
            ReleaseInfo releaseInfo = this.$release;
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxSize$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(ClickableKt.m269clickableO2vRcR0$default(SizeKt.fillMaxSize$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), mutableInteractionSource, null, false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 12, null), Dp.m6302constructorimpl(8), 0.0f, Dp.m6302constructorimpl(2), 0.0f, 10, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(7));
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically2, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM687paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            Modifier modifierM237backgroundbw27NRU = BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(31)), Color.m3841copywmQWz5c$default(j, 0.16f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape());
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierM237backgroundbw27NRU);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer);
            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getCheck(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), j, composer, 438, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor4);
            } else {
                composer.useNode();
            }
            Composer composerM3335constructorimpl4 = Updater.m3335constructorimpl(composer);
            Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            String strStringResource = StringResources_androidKt.stringResource(R.string.about_auto_update_ready, new Object[]{releaseInfo.getVersion()}, composer, 0);
            long updateGlassInk = UpdateGlassSurfaceKt.getUpdateGlassInk(composer, 0);
            TextStyle hint = MikaType.INSTANCE.getHint();
            TextKt.m2375Text4IGK_g(strStringResource, (Modifier) null, updateGlassInk, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, hint.m5813copyp1EtxEg((16777183 & 1) != 0 ? hint.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? hint.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? hint.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? hint.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? hint.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? hint.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? hint.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? hint.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? hint.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? hint.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? hint.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? hint.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? hint.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? hint.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? hint.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? hint.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? hint.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? hint.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? hint.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? hint.platformStyle : null, (16777183 & 1048576) != 0 ? hint.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? hint.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? hint.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? hint.paragraphStyle.getTextMotion() : null), composer, 0, 3120, 55290);
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.about_update_install, composer, 0), (Modifier) null, UpdateGlassSurfaceKt.getUpdateGlassSecondaryInk(composer, 0), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getMicro(), composer, 0, 1575984, 55290);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.about_auto_update_disable, composer, 0);
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(mutableState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$UpdateReadyCapsule$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UpdateReadyCapsuleKt.AnonymousClass5.invoke$lambda$5$lambda$4$lambda$3(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            UpdateReadyCapsuleKt.UpdateGlassClose(strStringResource2, (Function0) objRememberedValue, rowScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getTop()), composer, 0, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateReadyCapsule$lambda$21$lambda$20(MutableState mutableState, FocusState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        UpdateReadyCapsule$lambda$6(mutableState, it.getHasFocus());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateReadyCapsule$lambda$23$lambda$22(MutableState mutableState) {
        UpdateReadyCapsule$lambda$12(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateReadyCapsule$lambda$27$lambda$26$lambda$25(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setPaneTitle(semantics, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x010b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0117  */
    /* JADX WARN: Code duplicated, block: B:52:0x011b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0140  */
    /* JADX WARN: Code duplicated, block: B:57:0x014e  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    public static final void UpdateGlassClose(final String str, final Function0<Unit> function0, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Modifier modifier3;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1571132016);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            if ((i3 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                if (i4 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1571132016, i3, -1, "com.wangzan101.mika.about.ui.UpdateGlassClose (UpdateReadyCapsule.kt:165)");
                }
                float f = 36;
                Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.m730sizeVpY3zN4(modifier3, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f)), RoundedCornerShapeKt.getCircleShape()), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 3, null), 0.0f, Dp.m6302constructorimpl(8), Dp.m6302constructorimpl(3), 0.0f, 9, null);
                Alignment topCenter = Alignment.INSTANCE.getTopCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(topCenter, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getClose(), str, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(13)), UpdateGlassSurfaceKt.getUpdateGlassSecondaryInk(composerStartRestartGroup, 0), composerStartRestartGroup, ((i3 << 3) & 112) | 390, 0);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier4 = modifier3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier4 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return UpdateReadyCapsuleKt.UpdateGlassClose$lambda$30(str, function0, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        if ((i3 & 147) == 146) {
            if (i4 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1571132016, i3, -1, "com.wangzan101.mika.about.ui.UpdateGlassClose (UpdateReadyCapsule.kt:165)");
            }
            float f2 = 36;
            Modifier modifierM687paddingqDBjuR0$default2 = PaddingKt.m687paddingqDBjuR0$default(ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.m730sizeVpY3zN4(modifier3, Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(f2)), RoundedCornerShapeKt.getCircleShape()), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 3, null), 0.0f, Dp.m6302constructorimpl(8), Dp.m6302constructorimpl(3), 0.0f, 9, null);
            Alignment topCenter2 = Alignment.INSTANCE.getTopCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(topCenter2, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getClose(), str, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(13)), UpdateGlassSurfaceKt.getUpdateGlassSecondaryInk(composerStartRestartGroup, 0), composerStartRestartGroup, ((i3 << 3) & 112) | 390, 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
        } else {
            if (i4 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1571132016, i3, -1, "com.wangzan101.mika.about.ui.UpdateGlassClose (UpdateReadyCapsule.kt:165)");
            }
            float f3 = 36;
            Modifier modifierM687paddingqDBjuR0$default3 = PaddingKt.m687paddingqDBjuR0$default(ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.m730sizeVpY3zN4(modifier3, Dp.m6302constructorimpl(f3), Dp.m6302constructorimpl(f3)), RoundedCornerShapeKt.getCircleShape()), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 3, null), 0.0f, Dp.m6302constructorimpl(8), Dp.m6302constructorimpl(3), 0.0f, 9, null);
            Alignment topCenter3 = Alignment.INSTANCE.getTopCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(topCenter3, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getClose(), str, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(13)), UpdateGlassSurfaceKt.getUpdateGlassSecondaryInk(composerStartRestartGroup, 0), composerStartRestartGroup, ((i3 << 3) & 112) | 390, 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UpdateReadyCapsuleKt.UpdateGlassClose$lambda$30(str, function0, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:50:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x008f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ae A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:68:0x0178  */
    /* JADX WARN: Code duplicated, block: B:71:0x0184  */
    /* JADX WARN: Code duplicated, block: B:72:0x0188  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:77:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:86:0x0282  */
    /* JADX WARN: Code duplicated, block: B:89:0x028b  */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    public static final void UpdateGlassAction(final String str, final boolean z, final Function0<Unit> function0, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Modifier.Companion companion;
        boolean isDark;
        long jM3841copywmQWz5c$default;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        long updateGlassInk;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-709237596);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                if (i4 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-709237596, i3, -1, "com.wangzan101.mika.about.ui.UpdateGlassAction (UpdateReadyCapsule.kt:175)");
                }
                isDark = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getIsDark();
                if (!z && isDark) {
                    jM3841copywmQWz5c$default = ColorKt.Color(4290042803L);
                } else if (z) {
                    jM3841copywmQWz5c$default = ColorKt.Color(4280894258L);
                } else if (isDark) {
                    jM3841copywmQWz5c$default = Color.m3841copywmQWz5c$default(Color.INSTANCE.m3879getWhite0d7_KjU(), 0.13f, 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    jM3841copywmQWz5c$default = Color.m3841copywmQWz5c$default(Color.INSTANCE.m3879getWhite0d7_KjU(), 0.48f, 0.0f, 0.0f, 0.0f, 14, null);
                }
                Modifier modifierM685paddingVpY3zN4$default = PaddingKt.m685paddingVpY3zN4$default(ClickableKt.m271clickableXHw0xAI$default(BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m714height3ABfNKs(companion, Dp.m6302constructorimpl(36)), MikaShapes.INSTANCE.getChip()), jM3841copywmQWz5c$default, null, 2, null), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 3, null), Dp.m6302constructorimpl(5), 0.0f, 2, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1313404051);
                if (!z) {
                    updateGlassInk = UpdateGlassSurfaceKt.getUpdateGlassInk(composerStartRestartGroup, 0);
                } else if (isDark) {
                    updateGlassInk = ColorKt.Color(4279709217L);
                } else {
                    updateGlassInk = Color.INSTANCE.m3879getWhite0d7_KjU();
                }
                composerStartRestartGroup.endReplaceGroup();
                TextStyle micro = MikaType.INSTANCE.getMicro();
                modifier3 = companion;
                TextKt.m2375Text4IGK_g(str, (Modifier) null, updateGlassInk, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, micro.m5813copyp1EtxEg((16777183 & 1) != 0 ? micro.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? micro.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? micro.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? micro.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? micro.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? micro.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? micro.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? micro.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? micro.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? micro.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? micro.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? micro.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? micro.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? micro.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? micro.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? micro.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? micro.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? micro.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? micro.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? micro.platformStyle : null, (16777183 & 1048576) != 0 ? micro.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? micro.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? micro.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? micro.paragraphStyle.getTextMotion() : null), composerStartRestartGroup, i3 & 14, 3120, 55290);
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
                modifier3 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return UpdateReadyCapsuleKt.UpdateGlassAction$lambda$32(str, z, function0, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        modifier2 = modifier;
        if ((i3 & 1171) == 1170) {
            if (i4 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-709237596, i3, -1, "com.wangzan101.mika.about.ui.UpdateGlassAction (UpdateReadyCapsule.kt:175)");
            }
            isDark = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getIsDark();
            if (!z) {
                if (z) {
                    jM3841copywmQWz5c$default = ColorKt.Color(4280894258L);
                } else if (isDark) {
                    jM3841copywmQWz5c$default = Color.m3841copywmQWz5c$default(Color.INSTANCE.m3879getWhite0d7_KjU(), 0.13f, 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    jM3841copywmQWz5c$default = Color.m3841copywmQWz5c$default(Color.INSTANCE.m3879getWhite0d7_KjU(), 0.48f, 0.0f, 0.0f, 0.0f, 14, null);
                }
            } else if (z) {
                jM3841copywmQWz5c$default = ColorKt.Color(4280894258L);
            } else if (isDark) {
                jM3841copywmQWz5c$default = Color.m3841copywmQWz5c$default(Color.INSTANCE.m3879getWhite0d7_KjU(), 0.13f, 0.0f, 0.0f, 0.0f, 14, null);
            } else {
                jM3841copywmQWz5c$default = Color.m3841copywmQWz5c$default(Color.INSTANCE.m3879getWhite0d7_KjU(), 0.48f, 0.0f, 0.0f, 0.0f, 14, null);
            }
            Modifier modifierM685paddingVpY3zN4$default2 = PaddingKt.m685paddingVpY3zN4$default(ClickableKt.m271clickableXHw0xAI$default(BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m714height3ABfNKs(companion, Dp.m6302constructorimpl(36)), MikaShapes.INSTANCE.getChip()), jM3841copywmQWz5c$default, null, 2, null), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 3, null), Dp.m6302constructorimpl(5), 0.0f, 2, null);
            Alignment center2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-1313404051);
            if (!z) {
                updateGlassInk = UpdateGlassSurfaceKt.getUpdateGlassInk(composerStartRestartGroup, 0);
            } else if (isDark) {
                updateGlassInk = ColorKt.Color(4279709217L);
            } else {
                updateGlassInk = Color.INSTANCE.m3879getWhite0d7_KjU();
            }
            composerStartRestartGroup.endReplaceGroup();
            TextStyle micro2 = MikaType.INSTANCE.getMicro();
            modifier3 = companion;
            TextKt.m2375Text4IGK_g(str, (Modifier) null, updateGlassInk, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, micro2.m5813copyp1EtxEg((16777183 & 1) != 0 ? micro2.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? micro2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? micro2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? micro2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? micro2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? micro2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? micro2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? micro2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? micro2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? micro2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? micro2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? micro2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? micro2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? micro2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? micro2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? micro2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? micro2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? micro2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? micro2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? micro2.platformStyle : null, (16777183 & 1048576) != 0 ? micro2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? micro2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? micro2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? micro2.paragraphStyle.getTextMotion() : null), composerStartRestartGroup, i3 & 14, 3120, 55290);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            if (i4 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-709237596, i3, -1, "com.wangzan101.mika.about.ui.UpdateGlassAction (UpdateReadyCapsule.kt:175)");
            }
            isDark = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getIsDark();
            if (!z) {
                if (z) {
                    jM3841copywmQWz5c$default = ColorKt.Color(4280894258L);
                } else if (isDark) {
                    jM3841copywmQWz5c$default = Color.m3841copywmQWz5c$default(Color.INSTANCE.m3879getWhite0d7_KjU(), 0.13f, 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    jM3841copywmQWz5c$default = Color.m3841copywmQWz5c$default(Color.INSTANCE.m3879getWhite0d7_KjU(), 0.48f, 0.0f, 0.0f, 0.0f, 14, null);
                }
            } else if (z) {
                jM3841copywmQWz5c$default = ColorKt.Color(4280894258L);
            } else if (isDark) {
                jM3841copywmQWz5c$default = Color.m3841copywmQWz5c$default(Color.INSTANCE.m3879getWhite0d7_KjU(), 0.13f, 0.0f, 0.0f, 0.0f, 14, null);
            } else {
                jM3841copywmQWz5c$default = Color.m3841copywmQWz5c$default(Color.INSTANCE.m3879getWhite0d7_KjU(), 0.48f, 0.0f, 0.0f, 0.0f, 14, null);
            }
            Modifier modifierM685paddingVpY3zN4$default3 = PaddingKt.m685paddingVpY3zN4$default(ClickableKt.m271clickableXHw0xAI$default(BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m714height3ABfNKs(companion, Dp.m6302constructorimpl(36)), MikaShapes.INSTANCE.getChip()), jM3841copywmQWz5c$default, null, 2, null), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 3, null), Dp.m6302constructorimpl(5), 0.0f, 2, null);
            Alignment center3 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-1313404051);
            if (!z) {
                updateGlassInk = UpdateGlassSurfaceKt.getUpdateGlassInk(composerStartRestartGroup, 0);
            } else if (isDark) {
                updateGlassInk = ColorKt.Color(4279709217L);
            } else {
                updateGlassInk = Color.INSTANCE.m3879getWhite0d7_KjU();
            }
            composerStartRestartGroup.endReplaceGroup();
            TextStyle micro3 = MikaType.INSTANCE.getMicro();
            modifier3 = companion;
            TextKt.m2375Text4IGK_g(str, (Modifier) null, updateGlassInk, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, micro3.m5813copyp1EtxEg((16777183 & 1) != 0 ? micro3.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? micro3.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? micro3.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? micro3.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? micro3.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? micro3.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? micro3.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? micro3.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? micro3.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? micro3.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? micro3.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? micro3.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? micro3.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? micro3.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? micro3.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? micro3.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? micro3.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? micro3.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? micro3.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? micro3.platformStyle : null, (16777183 & 1048576) != 0 ? micro3.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? micro3.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? micro3.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? micro3.paragraphStyle.getTextMotion() : null), composerStartRestartGroup, i3 & 14, 3120, 55290);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UpdateReadyCapsuleKt.UpdateGlassAction$lambda$32(str, z, function0, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean UpdateReadyCapsule$lambda$2(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final boolean UpdateReadyCapsule$lambda$3(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> UpdateReadyCapsule$lambda$16(State<? extends Function0<Unit>> state) {
        return state.getValue();
    }
}
