package com.wangzan101.mika.capsule;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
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
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.StepLineKt;
import com.wangzan101.mika.ui.components.StepState;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CapsuleCardParts.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\u001a7\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u0001¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u0011H\u0001¢\u0006\u0002\u0010\u0012\u001a/\u0010\u0013\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u00152\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u0011H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a#\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0011H\u0001¢\u0006\u0002\u0010\u001c\u001a\u001d\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001fH\u0001¢\u0006\u0002\u0010 \u001a\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001aH\u0000\u001a\u0018\u0010!\u001a\u00020\"2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0000\"\u0010\u0010\n\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b¨\u0006'²\u0006\n\u0010(\u001a\u00020)X\u008a\u008e\u0002"}, d2 = {"Steps", "", "steps", "", "", "max", "Landroidx/compose/ui/unit/Dp;", "tags", "Steps-uFdPcIQ", "(Ljava/util/List;FLjava/util/List;Landroidx/compose/runtime/Composer;II)V", "FadeEdge", "F", "Action", "text", "kind", "Lcom/wangzan101/mika/ui/components/ButtonKind;", "onClick", "Lkotlin/Function0;", "(Ljava/lang/String;Lcom/wangzan101/mika/ui/components/ButtonKind;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TextLink", "color", "Landroidx/compose/ui/graphics/Color;", "TextLink-3IgeMak", "(Ljava/lang/String;JLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "MiniScreen", "frame", "Landroid/graphics/Bitmap;", "onZoom", "(Landroid/graphics/Bitmap;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Zoomed", "actions", "Lcom/wangzan101/mika/capsule/CardActions;", "(Landroid/graphics/Bitmap;Lcom/wangzan101/mika/capsule/CardActions;Landroidx/compose/runtime/Composer;I)V", "ratio", "", "b", "width", "", "height", "app_release", "following", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CapsuleCardPartsKt {
    private static final float FadeEdge = Dp.m6302constructorimpl(28);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Action$lambda$12(String str, ButtonKind buttonKind, Function0 function0, int i, Composer composer, int i2) {
        Action(str, buttonKind, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MiniScreen$lambda$18(Bitmap bitmap, Function0 function0, int i, Composer composer, int i2) {
        MiniScreen(bitmap, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Steps_uFdPcIQ$lambda$11(List list, float f, List list2, int i, int i2, Composer composer, int i3) {
        m7136StepsuFdPcIQ(list, f, list2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TextLink_3IgeMak$lambda$13(String str, long j, Function0 function0, int i, int i2, Composer composer, int i3) {
        m7137TextLink3IgeMak(str, j, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Zoomed$lambda$25(Bitmap bitmap, CardActions cardActions, int i, Composer composer, int i2) {
        Zoomed(bitmap, cardActions, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:58:0x0101  */
    /* JADX WARN: Code duplicated, block: B:61:0x0185  */
    /* JADX WARN: Code duplicated, block: B:63:0x018d  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:71:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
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
    /* JADX INFO: renamed from: Steps-uFdPcIQ, reason: not valid java name */
    public static final void m7136StepsuFdPcIQ(final List<String> steps, final float f, List<String> list, Composer composer, final int i, final int i2) {
        int i3;
        List<String> list2;
        final List<String> listEmptyList;
        final MikaColors colors;
        final LazyListState lazyListStateRememberLazyListState;
        Object objRememberedValue;
        MutableState mutableState;
        boolean zChanged;
        CapsuleCardPartsKt$Steps$1$1 capsuleCardPartsKt$Steps$1$1RememberedValue;
        boolean zChanged2;
        CapsuleCardPartsKt$Steps$2$1 capsuleCardPartsKt$Steps$2$1RememberedValue;
        final float fMo375toPx0680j_4;
        boolean zChanged3;
        Object objRememberedValue2;
        boolean zChangedInstance;
        Object objRememberedValue3;
        List<String> list3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(steps, "steps");
        Composer composerStartRestartGroup = composer.startRestartGroup(1488325232);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(steps) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(f) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                list2 = list;
                i3 |= composerStartRestartGroup.changedInstance(list2) ? 256 : 128;
            }
            if ((i3 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                if (i4 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1488325232, i3, -1, "com.wangzan101.mika.capsule.Steps (CapsuleCardParts.kt:70)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
                capsuleCardPartsKt$Steps$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged || capsuleCardPartsKt$Steps$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    capsuleCardPartsKt$Steps$1$1RememberedValue = new CapsuleCardPartsKt$Steps$1$1(lazyListStateRememberLazyListState, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(capsuleCardPartsKt$Steps$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(lazyListStateRememberLazyListState, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) capsuleCardPartsKt$Steps$1$1RememberedValue, composerStartRestartGroup, 0);
                Integer numValueOf = Integer.valueOf(steps.size());
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged2 = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
                capsuleCardPartsKt$Steps$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged2 || capsuleCardPartsKt$Steps$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    capsuleCardPartsKt$Steps$2$1RememberedValue = new CapsuleCardPartsKt$Steps$2$1(lazyListStateRememberLazyListState, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(capsuleCardPartsKt$Steps$2$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) capsuleCardPartsKt$Steps$2$1RememberedValue, composerStartRestartGroup, 0);
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                fMo375toPx0680j_4 = ((Density) objConsume).mo375toPx0680j_4(FadeEdge);
                Modifier modifierM4003graphicsLayerAp8cVGQ$default = GraphicsLayerModifierKt.m4003graphicsLayerAp8cVGQ$default(SizeKt.m716heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(TestTagKt.testTag(Modifier.INSTANCE, "capsule-steps"), 0.0f, 1, null), 0.0f, f, 1, null), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, CompositingStrategy.INSTANCE.m3933getOffscreenNrFUSI(), 65535, null);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged3 = composerStartRestartGroup.changed(lazyListStateRememberLazyListState) | composerStartRestartGroup.changed(fMo375toPx0680j_4);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardPartsKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CapsuleCardPartsKt.Steps_uFdPcIQ$lambda$7$lambda$6(lazyListStateRememberLazyListState, fMo375toPx0680j_4, (ContentDrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierDrawWithContent = DrawModifierKt.drawWithContent(modifierM4003graphicsLayerAp8cVGQ$default, (Function1) objRememberedValue2);
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                zChangedInstance = composerStartRestartGroup.changedInstance(steps) | composerStartRestartGroup.changedInstance(listEmptyList) | composerStartRestartGroup.changed(colors);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardPartsKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CapsuleCardPartsKt.Steps_uFdPcIQ$lambda$10$lambda$9(steps, listEmptyList, colors, (LazyListScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                list3 = listEmptyList;
                LazyDslKt.LazyColumn(modifierDrawWithContent, lazyListStateRememberLazyListState, null, true, null, null, null, false, (Function1) objRememberedValue3, composerStartRestartGroup, 3072, 244);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                list3 = list2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final List<String> list4 = list3;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleCardPartsKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CapsuleCardPartsKt.Steps_uFdPcIQ$lambda$11(steps, f, list4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        list2 = list;
        if ((i3 & 147) == 146) {
            if (i4 != 0) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = list2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1488325232, i3, -1, "com.wangzan101.mika.capsule.Steps (CapsuleCardParts.kt:70)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChanged = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
            capsuleCardPartsKt$Steps$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                capsuleCardPartsKt$Steps$1$1RememberedValue = new CapsuleCardPartsKt$Steps$1$1(lazyListStateRememberLazyListState, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(capsuleCardPartsKt$Steps$1$1RememberedValue);
            } else {
                capsuleCardPartsKt$Steps$1$1RememberedValue = new CapsuleCardPartsKt$Steps$1$1(lazyListStateRememberLazyListState, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(capsuleCardPartsKt$Steps$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(lazyListStateRememberLazyListState, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) capsuleCardPartsKt$Steps$1$1RememberedValue, composerStartRestartGroup, 0);
            Integer numValueOf2 = Integer.valueOf(steps.size());
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChanged2 = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
            capsuleCardPartsKt$Steps$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                capsuleCardPartsKt$Steps$2$1RememberedValue = new CapsuleCardPartsKt$Steps$2$1(lazyListStateRememberLazyListState, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(capsuleCardPartsKt$Steps$2$1RememberedValue);
            } else {
                capsuleCardPartsKt$Steps$2$1RememberedValue = new CapsuleCardPartsKt$Steps$2$1(lazyListStateRememberLazyListState, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(capsuleCardPartsKt$Steps$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) capsuleCardPartsKt$Steps$2$1RememberedValue, composerStartRestartGroup, 0);
            ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localDensity2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            fMo375toPx0680j_4 = ((Density) objConsume2).mo375toPx0680j_4(FadeEdge);
            Modifier modifierM4003graphicsLayerAp8cVGQ$default2 = GraphicsLayerModifierKt.m4003graphicsLayerAp8cVGQ$default(SizeKt.m716heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(TestTagKt.testTag(Modifier.INSTANCE, "capsule-steps"), 0.0f, 1, null), 0.0f, f, 1, null), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, CompositingStrategy.INSTANCE.m3933getOffscreenNrFUSI(), 65535, null);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChanged3 = composerStartRestartGroup.changed(lazyListStateRememberLazyListState) | composerStartRestartGroup.changed(fMo375toPx0680j_4);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged3) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardPartsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleCardPartsKt.Steps_uFdPcIQ$lambda$7$lambda$6(lazyListStateRememberLazyListState, fMo375toPx0680j_4, (ContentDrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardPartsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleCardPartsKt.Steps_uFdPcIQ$lambda$7$lambda$6(lazyListStateRememberLazyListState, fMo375toPx0680j_4, (ContentDrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierDrawWithContent2 = DrawModifierKt.drawWithContent(modifierM4003graphicsLayerAp8cVGQ$default2, (Function1) objRememberedValue2);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            zChangedInstance = composerStartRestartGroup.changedInstance(steps) | composerStartRestartGroup.changedInstance(listEmptyList) | composerStartRestartGroup.changed(colors);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardPartsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleCardPartsKt.Steps_uFdPcIQ$lambda$10$lambda$9(steps, listEmptyList, colors, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardPartsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleCardPartsKt.Steps_uFdPcIQ$lambda$10$lambda$9(steps, listEmptyList, colors, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            list3 = listEmptyList;
            LazyDslKt.LazyColumn(modifierDrawWithContent2, lazyListStateRememberLazyListState, null, true, null, null, null, false, (Function1) objRememberedValue3, composerStartRestartGroup, 3072, 244);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            if (i4 != 0) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = list2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1488325232, i3, -1, "com.wangzan101.mika.capsule.Steps (CapsuleCardParts.kt:70)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChanged = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
            capsuleCardPartsKt$Steps$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                capsuleCardPartsKt$Steps$1$1RememberedValue = new CapsuleCardPartsKt$Steps$1$1(lazyListStateRememberLazyListState, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(capsuleCardPartsKt$Steps$1$1RememberedValue);
            } else {
                capsuleCardPartsKt$Steps$1$1RememberedValue = new CapsuleCardPartsKt$Steps$1$1(lazyListStateRememberLazyListState, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(capsuleCardPartsKt$Steps$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(lazyListStateRememberLazyListState, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) capsuleCardPartsKt$Steps$1$1RememberedValue, composerStartRestartGroup, 0);
            Integer numValueOf3 = Integer.valueOf(steps.size());
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChanged2 = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
            capsuleCardPartsKt$Steps$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                capsuleCardPartsKt$Steps$2$1RememberedValue = new CapsuleCardPartsKt$Steps$2$1(lazyListStateRememberLazyListState, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(capsuleCardPartsKt$Steps$2$1RememberedValue);
            } else {
                capsuleCardPartsKt$Steps$2$1RememberedValue = new CapsuleCardPartsKt$Steps$2$1(lazyListStateRememberLazyListState, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(capsuleCardPartsKt$Steps$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) capsuleCardPartsKt$Steps$2$1RememberedValue, composerStartRestartGroup, 0);
            ProvidableCompositionLocal<Density> localDensity3 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localDensity3);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            fMo375toPx0680j_4 = ((Density) objConsume3).mo375toPx0680j_4(FadeEdge);
            Modifier modifierM4003graphicsLayerAp8cVGQ$default3 = GraphicsLayerModifierKt.m4003graphicsLayerAp8cVGQ$default(SizeKt.m716heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(TestTagKt.testTag(Modifier.INSTANCE, "capsule-steps"), 0.0f, 1, null), 0.0f, f, 1, null), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, CompositingStrategy.INSTANCE.m3933getOffscreenNrFUSI(), 65535, null);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChanged3 = composerStartRestartGroup.changed(lazyListStateRememberLazyListState) | composerStartRestartGroup.changed(fMo375toPx0680j_4);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged3) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardPartsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleCardPartsKt.Steps_uFdPcIQ$lambda$7$lambda$6(lazyListStateRememberLazyListState, fMo375toPx0680j_4, (ContentDrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardPartsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleCardPartsKt.Steps_uFdPcIQ$lambda$7$lambda$6(lazyListStateRememberLazyListState, fMo375toPx0680j_4, (ContentDrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierDrawWithContent3 = DrawModifierKt.drawWithContent(modifierM4003graphicsLayerAp8cVGQ$default3, (Function1) objRememberedValue2);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            zChangedInstance = composerStartRestartGroup.changedInstance(steps) | composerStartRestartGroup.changedInstance(listEmptyList) | composerStartRestartGroup.changed(colors);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardPartsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleCardPartsKt.Steps_uFdPcIQ$lambda$10$lambda$9(steps, listEmptyList, colors, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardPartsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleCardPartsKt.Steps_uFdPcIQ$lambda$10$lambda$9(steps, listEmptyList, colors, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            list3 = listEmptyList;
            LazyDslKt.LazyColumn(modifierDrawWithContent3, lazyListStateRememberLazyListState, null, true, null, null, null, false, (Function1) objRememberedValue3, composerStartRestartGroup, 3072, 244);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final List list5 = list3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleCardPartsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleCardPartsKt.Steps_uFdPcIQ$lambda$11(steps, f, list5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Steps_uFdPcIQ$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Steps_uFdPcIQ$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Steps_uFdPcIQ$lambda$7$lambda$6(LazyListState lazyListState, float f, ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        drawWithContent.drawContent();
        if (lazyListState.getCanScrollForward()) {
            DrawScope.m4391drawRectAsUm42w$default(drawWithContent, Brush.Companion.m3800verticalGradient8A3gB4$default(Brush.INSTANCE, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.m3832boximpl(Color.INSTANCE.m3877getTransparent0d7_KjU())), TuplesKt.to(Float.valueOf(1.0f), Color.m3832boximpl(Color.INSTANCE.m3868getBlack0d7_KjU()))}, 0.0f, f, 0, 10, (Object) null), 0L, 0L, 0.0f, null, null, BlendMode.INSTANCE.m3765getDstIn0nO6VwU(), 62, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Steps_uFdPcIQ$lambda$10$lambda$9(final List list, final List list2, final MikaColors mikaColors, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.items$default(LazyColumn, list.size(), new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardPartsKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CapsuleCardPartsKt.Steps_uFdPcIQ$lambda$10$lambda$9$lambda$8(list, ((Integer) obj).intValue());
            }
        }, null, ComposableLambdaKt.composableLambdaInstance(-1755445773, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.CapsuleCardPartsKt$Steps$4$1$2
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope items, int i, Composer composer, int i2) {
                int i3;
                Intrinsics.checkNotNullParameter(items, "$this$items");
                if ((i2 & 48) == 0) {
                    i3 = i2 | (composer.changed(i) ? 32 : 16);
                } else {
                    i3 = i2;
                }
                if ((i3 & 145) == 144 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1755445773, i3, -1, "com.wangzan101.mika.capsule.Steps.<anonymous>.<anonymous>.<anonymous> (CapsuleCardParts.kt:99)");
                }
                final int lastIndex = CollectionsKt.getLastIndex(list) - i;
                boolean z = i == 0;
                StepState stepState = z ? StepState.Current : StepState.Done;
                boolean z2 = lastIndex == 0;
                float fM6302constructorimpl = Dp.m6302constructorimpl(11);
                final List<String> list3 = list2;
                final List<String> list4 = list;
                final MikaColors mikaColors2 = mikaColors;
                final boolean z3 = z;
                StepLineKt.m9166StepItemWHejsw(stepState, z2, z, null, fM6302constructorimpl, ComposableLambdaKt.rememberComposableLambda(1324465266, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.CapsuleCardPartsKt$Steps$4$1$2.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope StepItem, Composer composer2, int i4) {
                        TextStyle step;
                        Intrinsics.checkNotNullParameter(StepItem, "$this$StepItem");
                        if ((i4 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1324465266, i4, -1, "com.wangzan101.mika.capsule.Steps.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CapsuleCardParts.kt:102)");
                        }
                        Alignment.Vertical top = Alignment.INSTANCE.getTop();
                        List<String> list5 = list3;
                        int i5 = lastIndex;
                        List<String> list6 = list4;
                        boolean z4 = z3;
                        MikaColors mikaColors3 = mikaColors2;
                        ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), top, composer2, 48);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, companion);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer2);
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        String str = (String) CollectionsKt.getOrNull(list5, i5);
                        composer2.startReplaceGroup(604427444);
                        if (str != null) {
                            float f = 5;
                            TextKt.m2375Text4IGK_g(str, PaddingKt.m685paddingVpY3zN4$default(BackgroundKt.m237backgroundbw27NRU(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(3), Dp.m6302constructorimpl(f), 0.0f, 9, null), mikaColors3.getAccentSoft(), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(Dp.m6302constructorimpl(6))), Dp.m6302constructorimpl(f), 0.0f, 2, null), mikaColors3.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(10.5d), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(15), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646137, (DefaultConstructorMarker) null), composer2, 0, 3072, 57336);
                        }
                        composer2.endReplaceGroup();
                        String str2 = list6.get(i5);
                        Modifier modifierM685paddingVpY3zN4$default = PaddingKt.m685paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 1, null);
                        if (z4 != 0) {
                            TextStyle step2 = CapsuleCardContentKt.getStep();
                            step = step2.m5813copyp1EtxEg((16777183 & 1) != 0 ? step2.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? step2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? step2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getMedium(), (16777183 & 8) != 0 ? step2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? step2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? step2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? step2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? step2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? step2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? step2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? step2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? step2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? step2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? step2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? step2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? step2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? step2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? step2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? step2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? step2.platformStyle : null, (16777183 & 1048576) != 0 ? step2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? step2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? step2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? step2.paragraphStyle.getTextMotion() : null);
                        } else {
                            step = CapsuleCardContentKt.getStep();
                        }
                        TextKt.m2375Text4IGK_g(str2, modifierM685paddingVpY3zN4$default, z4 ? mikaColors3.getInk() : mikaColors3.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, step, composer2, 48, 3120, 55288);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 221184, 8);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object Steps_uFdPcIQ$lambda$10$lambda$9$lambda$8(List list, int i) {
        return Integer.valueOf(CollectionsKt.getLastIndex(list) - i);
    }

    public static final void Action(final String text, final ButtonKind kind, final Function0<Unit> onClick, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(1278479226);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(text) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(kind.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onClick) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1278479226, i2, -1, "com.wangzan101.mika.capsule.Action (CapsuleCardParts.kt:122)");
            }
            ControlsKt.MikaButton(text, onClick, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), kind, ButtonSize.Medium, false, composerStartRestartGroup, (i2 & 14) | 24960 | ((i2 >> 3) & 112) | ((i2 << 6) & 7168), 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleCardPartsKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleCardPartsKt.Action$lambda$12(text, kind, onClick, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: TextLink-3IgeMak, reason: not valid java name */
    public static final void m7137TextLink3IgeMak(final String text, long j, final Function0<Unit> onClick, Composer composer, final int i, final int i2) {
        int i3;
        long accent;
        Composer composer2;
        final long j2;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(1284748728);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(text) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                accent = j;
                int i4 = composerStartRestartGroup.changed(accent) ? 32 : 16;
                i3 |= i4;
            } else {
                accent = j;
            }
            i3 |= i4;
        } else {
            accent = j;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onClick) ? 256 : 128;
        }
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
            } else if ((i2 & 2) != 0) {
                accent = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getAccent();
                i3 &= -113;
            }
            int i5 = i3;
            long j3 = accent;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1284748728, i5, -1, "com.wangzan101.mika.capsule.TextLink (CapsuleCardParts.kt:127)");
            }
            Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(Modifier.INSTANCE, MikaShapes.INSTANCE.getPill()), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), onClick, 3, null), Dp.m6302constructorimpl(6), Dp.m6302constructorimpl(8));
            TextStyle sub = CapsuleCardContentKt.getSub();
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(text, modifierM684paddingVpY3zN4, j3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, sub.m5813copyp1EtxEg((16777183 & 1) != 0 ? sub.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? sub.spanStyle.getFontSize() : TextUnitKt.getSp(13), (16777183 & 4) != 0 ? sub.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? sub.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? sub.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? sub.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? sub.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? sub.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? sub.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? sub.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? sub.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? sub.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? sub.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? sub.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? sub.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? sub.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? sub.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? sub.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? sub.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? sub.platformStyle : null, (16777183 & 1048576) != 0 ? sub.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? sub.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? sub.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? sub.paragraphStyle.getTextMotion() : null), composer2, (i5 & 14) | ((i5 << 3) & 896), 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            j2 = j3;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            j2 = accent;
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleCardPartsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleCardPartsKt.TextLink_3IgeMak$lambda$13(text, j2, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void MiniScreen(final Bitmap frame, final Function0<Unit> onZoom, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(onZoom, "onZoom");
        Composer composerStartRestartGroup = composer.startRestartGroup(1148069731);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(frame) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onZoom) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1148069731, i2, -1, "com.wangzan101.mika.capsule.MiniScreen (CapsuleCardParts.kt:136)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(frame);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = AndroidImageBitmap_androidKt.asImageBitmap(frame);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ImageBitmap imageBitmap = (ImageBitmap) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            float f = 1;
            Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(BackgroundKt.m238backgroundbw27NRU$default(BorderKt.m249borderxT4_qwU(ClipKt.clip(AspectRatioKt.aspectRatio$default(SizeKt.m733width3ABfNKs(TestTagKt.testTag(Modifier.INSTANCE, "capsule-screen"), CapsuleCardContentKt.getScreenWidth()), ratio(frame), false, 2, null), CapsuleCardContentKt.getScreenShape()), Dp.m6302constructorimpl(f), colors.getGlassEdge(), CapsuleCardContentKt.getScreenShape()), colors.getSurface(), null, 2, null), false, CardCopy.INSTANCE.getSCREEN(), Role.m5590boximpl(Role.INSTANCE.m5600getImageo7Vup1c()), onZoom, 1, null);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardPartsKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleCardPartsKt.MiniScreen$lambda$16$lambda$15((SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierM271clickableXHw0xAI$default, false, (Function1) objRememberedValue2, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics$default);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            composer2 = composerStartRestartGroup;
            ImageKt.m294Image5hnEew(imageBitmap, null, boxScopeInstance.matchParentSize(Modifier.INSTANCE), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, composer2, 24624, 232);
            float f2 = 6;
            TextKt.m2375Text4IGK_g(CardCopy.INSTANCE.getSCREEN_LABEL(), PaddingKt.m684paddingVpY3zN4(BackgroundKt.m237backgroundbw27NRU(PaddingKt.m683padding3ABfNKs(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomStart()), Dp.m6302constructorimpl(f2)), Color.m3841copywmQWz5c$default(Color.INSTANCE.m3868getBlack0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(Dp.m6302constructorimpl(f2))), Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(f)), Color.INSTANCE.m3879getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(10), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(14), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646141, (DefaultConstructorMarker) null), composer2, 384, 1572864, 65528);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleCardPartsKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleCardPartsKt.MiniScreen$lambda$18(frame, onZoom, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MiniScreen$lambda$16$lambda$15(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, CardCopy.INSTANCE.getSCREEN());
        return Unit.INSTANCE;
    }

    public static final void Zoomed(final Bitmap frame, final CardActions actions, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Composer composerStartRestartGroup = composer.startRestartGroup(-873522327);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(frame) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(actions) : composerStartRestartGroup.changedInstance(actions) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-873522327, i2, -1, "com.wangzan101.mika.capsule.Zoomed (CapsuleCardParts.kt:156)");
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(frame);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = AndroidImageBitmap_androidKt.asImageBitmap(frame);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ImageBitmap imageBitmap = (ImageBitmap) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            Dp dpM6300boximpl = Dp.m6300boximpl(CapsuleCardContentKt.getZoomWidth());
            ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localConfiguration);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierGlass = CapsuleContentKt.glass(AspectRatioKt.aspectRatio$default(SizeKt.m733width3ABfNKs(TestTagKt.testTag(Modifier.INSTANCE, "capsule-zoom"), ((Dp) ComparisonsKt.minOf(dpM6300boximpl, Dp.m6300boximpl(Dp.m6302constructorimpl(((Configuration) objConsume).screenWidthDp * 0.72f)))).m6316unboximpl()), ratio(frame), false, 2, null), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6), CapsuleCardContentKt.getCardShape(), false);
            int iM5600getImageo7Vup1c = Role.INSTANCE.m5600getImageo7Vup1c();
            String zoomed = CardCopy.INSTANCE.getZOOMED();
            Role roleM5590boximpl = Role.m5590boximpl(iM5600getImageo7Vup1c);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z = (i2 & 112) == 32 || ((i2 & 64) != 0 && composerStartRestartGroup.changedInstance(actions));
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleCardPartsKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CapsuleCardPartsKt.Zoomed$lambda$21$lambda$20(actions);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(modifierGlass, false, zoomed, roleM5590boximpl, (Function0) objRememberedValue2, 1, null);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardPartsKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleCardPartsKt.Zoomed$lambda$23$lambda$22((SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierM271clickableXHw0xAI$default, false, (Function1) objRememberedValue3, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics$default);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ImageKt.m294Image5hnEew(imageBitmap, null, boxScopeInstance.matchParentSize(Modifier.INSTANCE), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, composerStartRestartGroup, 24624, 232);
            float f = 10;
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(CardCopy.INSTANCE.getZOOM_HINT(), PaddingKt.m684paddingVpY3zN4(BackgroundKt.m237backgroundbw27NRU(PaddingKt.m683padding3ABfNKs(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), Dp.m6302constructorimpl(f)), Color.m3841copywmQWz5c$default(Color.INSTANCE.m3868getBlack0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(Dp.m6302constructorimpl(f))), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(4)), Color.INSTANCE.m3879getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, CapsuleCardContentKt.getSub(), composer2, 384, 1572864, 65528);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleCardPartsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleCardPartsKt.Zoomed$lambda$25(frame, actions, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Zoomed$lambda$21$lambda$20(CardActions cardActions) {
        cardActions.zoom(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Zoomed$lambda$23$lambda$22(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, CardCopy.INSTANCE.getZOOMED());
        return Unit.INSTANCE;
    }

    public static final float ratio(Bitmap b) {
        Intrinsics.checkNotNullParameter(b, "b");
        return ratio(b.getWidth(), b.getHeight());
    }

    public static final float ratio(int i, int i2) {
        if (i2 <= 0) {
            return 0.45f;
        }
        return RangesKt.coerceIn(i / i2, 0.3f, 1.8f);
    }
}
