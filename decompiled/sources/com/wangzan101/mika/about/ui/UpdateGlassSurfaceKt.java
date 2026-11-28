package com.wangzan101.mika.about.ui;

import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidRenderEffect_androidKt;
import androidx.compose.ui.graphics.BlurEffect;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.RenderEffect;
import androidx.compose.ui.graphics.RenderEffectKt;
import androidx.compose.ui.graphics.TileMode;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.ui.components.GlassBackdrop;
import com.wangzan101.mika.ui.theme.MikaTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: UpdateGlassSurface.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\u001aG\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\f0\u0014¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u0017H\u0001¢\u0006\u0002\u0010\u0018\u001a?\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u00012\u0006\u0010 \u001a\u00020!H\u0003¢\u0006\u0004\b\"\u0010#\"\u0014\u0010\u0000\u001a\u00020\u00018AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u00018AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003\"\u0016\u0010\u0006\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b\"\u0010\u0010\n\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t\"\u000e\u0010$\u001a\u00020%X\u0082T¢\u0006\u0002\n\u0000¨\u0006&²\u0006\n\u0010'\u001a\u00020(X\u008a\u008e\u0002"}, d2 = {"UpdateGlassInk", "Landroidx/compose/ui/graphics/Color;", "getUpdateGlassInk", "(Landroidx/compose/runtime/Composer;I)J", "UpdateGlassSecondaryInk", "getUpdateGlassSecondaryInk", "UpdateGlassScrim", "getUpdateGlassScrim", "()J", "J", "NightTint", "UpdateGlassSurface", "", "material", "Lcom/wangzan101/mika/about/ui/UpdateGlassMaterial;", "backdrop", "Lcom/wangzan101/mika/ui/components/GlassBackdrop;", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/BoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Lcom/wangzan101/mika/about/ui/UpdateGlassMaterial;Lcom/wangzan101/mika/ui/components/GlassBackdrop;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "refractedEffect", "Landroidx/compose/ui/graphics/RenderEffect;", "width", "", "height", "density", "base", "dark", "", "refractedEffect-jzV_Hc0", "(Lcom/wangzan101/mika/about/ui/UpdateGlassMaterial;FFFJZ)Landroidx/compose/ui/graphics/RenderEffect;", "GLASS_SHADER", "", "app_release", "origin", "Landroidx/compose/ui/geometry/Offset;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UpdateGlassSurfaceKt {
    private static final String GLASS_SHADER = "\n    uniform shader image;\n    uniform float2 extent;\n    uniform float4 lens;\n    uniform float2 filter;\n    uniform float4 backdropTone;\n\n    half3 sampleAt(float2 p) {\n        return image.eval(clamp(p, float2(0.5), extent - 0.5)).rgb;\n    }\n\n    half4 main(float2 p) {\n        float2 halfSize = extent * 0.5;\n        float radius = min(lens.x, min(halfSize.x, halfSize.y));\n        float2 center = p - halfSize;\n        float2 q = abs(center) - (halfSize - radius);\n        float2 corner = max(q, float2(0));\n        float cornerLength = length(corner);\n        float distance = radius - cornerLength - min(max(q.x, q.y), 0.0);\n        float2 normal = cornerLength > 0.001\n            ? sign(center) * corner / cornerLength\n            : (q.x > q.y ? float2(sign(center.x), 0) : float2(0, sign(center.y)));\n        float rim = min(lens.y, min(halfSize.x, halfSize.y));\n        float strength = pow(clamp(1.0 - distance / rim, 0.0, 1.0), 2.6);\n        float2 shift = normal * (rim * lens.z * strength);\n        float2 base = p - center * 0.05;\n        half3 rgb = half3(\n            sampleAt(base - shift * (1.0 + lens.w)).r,\n            sampleAt(base - shift).g,\n            sampleAt(base - shift * (1.0 - lens.w)).b\n        );\n        half gray = dot(rgb, half3(0.2126, 0.7152, 0.0722));\n        half3 filtered = clamp(mix(half3(gray), rgb, half(filter.x)) * half(filter.y), 0.0, 1.0);\n        // 用对应主题的底色保持可读性，并保留真实聊天纹理和边缘折射。\n        return half4(mix(half3(backdropTone.rgb), filtered, half(backdropTone.a)), 1.0);\n    }\n";
    private static final long UpdateGlassScrim = ColorKt.Color(4279640603L);
    private static final long NightTint = ColorKt.Color(4278980648L);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateGlassSurface$lambda$13(UpdateGlassMaterial updateGlassMaterial, GlassBackdrop glassBackdrop, Modifier modifier, Function3 function3, int i, int i2, Composer composer, int i3) {
        UpdateGlassSurface(updateGlassMaterial, glassBackdrop, modifier, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final long getUpdateGlassInk(Composer composer, int i) {
        composer.startReplaceGroup(-1097736714);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1097736714, i, -1, "com.wangzan101.mika.about.ui.<get-UpdateGlassInk> (UpdateGlassSurface.kt:56)");
        }
        long jM3841copywmQWz5c$default = MikaTheme.INSTANCE.getColors(composer, 6).getIsDark() ? Color.m3841copywmQWz5c$default(Color.INSTANCE.m3879getWhite0d7_KjU(), 0.94f, 0.0f, 0.0f, 0.0f, 14, null) : MikaTheme.INSTANCE.getColors(composer, 6).getInk();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return jM3841copywmQWz5c$default;
    }

    public static final long getUpdateGlassSecondaryInk(Composer composer, int i) {
        composer.startReplaceGroup(1347195508);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1347195508, i, -1, "com.wangzan101.mika.about.ui.<get-UpdateGlassSecondaryInk> (UpdateGlassSurface.kt:58)");
        }
        long jM3841copywmQWz5c$default = MikaTheme.INSTANCE.getColors(composer, 6).getIsDark() ? Color.m3841copywmQWz5c$default(ColorKt.Color(4293651445L), 0.62f, 0.0f, 0.0f, 0.0f, 14, null) : MikaTheme.INSTANCE.getColors(composer, 6).getInk2();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return jM3841copywmQWz5c$default;
    }

    public static final long getUpdateGlassScrim() {
        return UpdateGlassScrim;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:103:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:106:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:107:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:110:0x0310  */
    /* JADX WARN: Code duplicated, block: B:114:0x031e  */
    /* JADX WARN: Code duplicated, block: B:116:0x033f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0350  */
    /* JADX WARN: Code duplicated, block: B:120:0x0363  */
    /* JADX WARN: Code duplicated, block: B:123:0x0388  */
    /* JADX WARN: Code duplicated, block: B:126:0x03be  */
    /* JADX WARN: Code duplicated, block: B:130:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:41:0x007e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x009a  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:68:0x0165  */
    /* JADX WARN: Code duplicated, block: B:71:0x0189  */
    /* JADX WARN: Code duplicated, block: B:72:0x018d  */
    /* JADX WARN: Code duplicated, block: B:75:0x01be  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:79:0x0239  */
    /* JADX WARN: Code duplicated, block: B:82:0x0245  */
    /* JADX WARN: Code duplicated, block: B:83:0x0249  */
    /* JADX WARN: Code duplicated, block: B:86:0x026e  */
    /* JADX WARN: Code duplicated, block: B:88:0x027c  */
    /* JADX WARN: Code duplicated, block: B:91:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:93:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:94:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:97:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:99:0x02d6  */
    public static final void UpdateGlassSurface(final UpdateGlassMaterial material, final GlassBackdrop glassBackdrop, Modifier modifier, final Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        int i5;
        Modifier modifier3;
        final boolean isDark;
        final long jColor;
        long jM3879getWhite0d7_KjU;
        long j;
        Object objRememberedValue;
        final MutableState mutableState;
        Object objRememberedValue2;
        float f;
        Color.Companion companion;
        long jM3868getBlack0d7_KjU;
        int i6;
        Object obj;
        float f2;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        BoxScopeInstance boxScopeInstance;
        final long j2;
        int i7;
        int i8;
        long jM3841copywmQWz5c$default;
        Object objRememberedValue3;
        final Modifier modifier4;
        int i9;
        boolean z;
        boolean zChanged;
        Object objRememberedValue4;
        boolean z2;
        boolean z3;
        boolean zChanged2;
        Object objRememberedValue5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(material, "material");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1760055625);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(material.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(glassBackdrop) ? 32 : 16;
        }
        int i10 = i2 & 4;
        if (i10 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            if ((i2 & 8) != 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changedInstance(content)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i3 |= i4;
            }
            i5 = i3;
            if ((i5 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1760055625, i5, -1, "com.wangzan101.mika.about.ui.UpdateGlassSurface (UpdateGlassSurface.kt:68)");
                }
                isDark = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getIsDark();
                if (isDark) {
                    jColor = material.getDarkBackdrop();
                } else {
                    jColor = ColorKt.Color(4293521894L);
                }
                if (isDark) {
                    jM3879getWhite0d7_KjU = NightTint;
                } else {
                    jM3879getWhite0d7_KjU = Color.INSTANCE.m3879getWhite0d7_KjU();
                }
                j = jM3879getWhite0d7_KjU;
                RoundedCornerShape roundedCornerShapeM966RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(Dp.m6302constructorimpl(material.getRadius()));
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m3590boximpl(Offset.INSTANCE.m3617getZeroF1C5BW0()), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                RoundedCornerShape roundedCornerShape = roundedCornerShapeM966RoundedCornerShape0680j_4;
                Modifier modifierClip = ClipKt.clip(ShadowKt.m3505shadows4CzXII(modifier3, Dp.m6302constructorimpl(20), roundedCornerShape, false, Color.m3841copywmQWz5c$default(Color.INSTANCE.m3868getBlack0d7_KjU(), material.getShadow(), 0.0f, 0.0f, 0.0f, 14, null), Color.m3841copywmQWz5c$default(Color.INSTANCE.m3868getBlack0d7_KjU(), material.getShadow() * 2.0f, 0.0f, 0.0f, 0.0f, 14, null)), roundedCornerShape);
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateGlassSurfaceKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return UpdateGlassSurfaceKt.UpdateGlassSurface$lambda$4$lambda$3(mutableState, (LayoutCoordinates) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifierClip, (Function1) objRememberedValue2);
                float fM6302constructorimpl = Dp.m6302constructorimpl(1);
                Brush.Companion companion2 = Brush.INSTANCE;
                Color[] colorArr = new Color[3];
                long jM3879getWhite0d7_KjU2 = Color.INSTANCE.m3879getWhite0d7_KjU();
                if (isDark) {
                    f = 0.52f;
                } else {
                    f = 0.96f;
                }
                colorArr[0] = Color.m3832boximpl(Color.m3841copywmQWz5c$default(jM3879getWhite0d7_KjU2, f, 0.0f, 0.0f, 0.0f, 14, null));
                colorArr[1] = Color.m3832boximpl(Color.m3841copywmQWz5c$default(Color.INSTANCE.m3879getWhite0d7_KjU(), 0.09f, 0.0f, 0.0f, 0.0f, 14, null));
                companion = Color.INSTANCE;
                if (isDark) {
                    jM3868getBlack0d7_KjU = companion.m3879getWhite0d7_KjU();
                    i6 = 14;
                    obj = null;
                    f2 = 0.21f;
                } else {
                    jM3868getBlack0d7_KjU = companion.m3868getBlack0d7_KjU();
                    i6 = 14;
                    obj = null;
                    f2 = 0.11f;
                }
                colorArr[2] = Color.m3832boximpl(Color.m3841copywmQWz5c$default(jM3868getBlack0d7_KjU, f2, 0.0f, 0.0f, 0.0f, i6, obj));
                Modifier modifierM251borderziNgDLE = BorderKt.m251borderziNgDLE(modifierOnGloballyPositioned, fM6302constructorimpl, Brush.Companion.m3793linearGradientmHitzGk$default(companion2, CollectionsKt.listOf((Object[]) colorArr), 0L, 0L, 0, 14, (Object) null), roundedCornerShape);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM251borderziNgDLE);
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
                boxScopeInstance = BoxScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-554509193);
                if (glassBackdrop != null) {
                    Modifier modifierMatchParentSize = boxScopeInstance.matchParentSize(Modifier.INSTANCE);
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    i9 = i5 & 14;
                    if (i9 == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zChanged = z | composerStartRestartGroup.changed(jColor) | composerStartRestartGroup.changed(isDark);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateGlassSurfaceKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return UpdateGlassSurfaceKt.UpdateGlassSurface$lambda$12$lambda$6$lambda$5(material, jColor, isDark, (GraphicsLayerScope) obj2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifierMatchParentSize, (Function1) objRememberedValue4);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    if ((i5 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i9 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zChanged2 = z2 | z3 | composerStartRestartGroup.changed(jColor) | composerStartRestartGroup.changed(isDark);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        j2 = jColor;
                        i7 = 0;
                        i8 = 6;
                        Function1 function1 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateGlassSurfaceKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return UpdateGlassSurfaceKt.UpdateGlassSurface$lambda$12$lambda$9$lambda$8(glassBackdrop, material, j2, isDark, mutableState, (DrawScope) obj2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function1);
                        objRememberedValue5 = function1;
                    } else {
                        j2 = jColor;
                        i7 = 0;
                        i8 = 6;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    BoxKt.Box(DrawModifierKt.drawBehind(modifierGraphicsLayer, (Function1) objRememberedValue5), composerStartRestartGroup, i7);
                } else {
                    j2 = jColor;
                    i7 = 0;
                    i8 = 6;
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierMatchParentSize2 = boxScopeInstance.matchParentSize(Modifier.INSTANCE);
                if (glassBackdrop != null) {
                    jM3841copywmQWz5c$default = Color.m3841copywmQWz5c$default(j, material.getTint(), 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    jM3841copywmQWz5c$default = j2;
                }
                BoxKt.Box(BackgroundKt.m238backgroundbw27NRU$default(modifierMatchParentSize2, jM3841copywmQWz5c$default, null, 2, null), composerStartRestartGroup, i7);
                Modifier modifierMatchParentSize3 = boxScopeInstance.matchParentSize(Modifier.INSTANCE);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateGlassSurfaceKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return UpdateGlassSurfaceKt.UpdateGlassSurface$lambda$12$lambda$11$lambda$10((DrawScope) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                BoxKt.Box(DrawModifierKt.drawBehind(modifierMatchParentSize3, (Function1) objRememberedValue3), composerStartRestartGroup, i7);
                content.invoke(boxScopeInstance, composerStartRestartGroup, Integer.valueOf(i8 | ((i5 >> 6) & 112)));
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
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.about.ui.UpdateGlassSurfaceKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return UpdateGlassSurfaceKt.UpdateGlassSurface$lambda$13(material, glassBackdrop, modifier4, content, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            if (composerStartRestartGroup.changedInstance(content)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            i3 |= i4;
        }
        i5 = i3;
        if ((i5 & 1171) == 1170) {
            if (i10 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1760055625, i5, -1, "com.wangzan101.mika.about.ui.UpdateGlassSurface (UpdateGlassSurface.kt:68)");
            }
            isDark = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getIsDark();
            if (isDark) {
                jColor = material.getDarkBackdrop();
            } else {
                jColor = ColorKt.Color(4293521894L);
            }
            if (isDark) {
                jM3879getWhite0d7_KjU = NightTint;
            } else {
                jM3879getWhite0d7_KjU = Color.INSTANCE.m3879getWhite0d7_KjU();
            }
            j = jM3879getWhite0d7_KjU;
            RoundedCornerShape roundedCornerShapeM966RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(Dp.m6302constructorimpl(material.getRadius()));
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m3590boximpl(Offset.INSTANCE.m3617getZeroF1C5BW0()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            RoundedCornerShape roundedCornerShape2 = roundedCornerShapeM966RoundedCornerShape0680j_5;
            Modifier modifierClip2 = ClipKt.clip(ShadowKt.m3505shadows4CzXII(modifier3, Dp.m6302constructorimpl(20), roundedCornerShape2, false, Color.m3841copywmQWz5c$default(Color.INSTANCE.m3868getBlack0d7_KjU(), material.getShadow(), 0.0f, 0.0f, 0.0f, 14, null), Color.m3841copywmQWz5c$default(Color.INSTANCE.m3868getBlack0d7_KjU(), material.getShadow() * 2.0f, 0.0f, 0.0f, 0.0f, 14, null)), roundedCornerShape2);
            composerStartRestartGroup.startReplaceGroup(5004770);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateGlassSurfaceKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return UpdateGlassSurfaceKt.UpdateGlassSurface$lambda$4$lambda$3(mutableState, (LayoutCoordinates) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierOnGloballyPositioned2 = OnGloballyPositionedModifierKt.onGloballyPositioned(modifierClip2, (Function1) objRememberedValue2);
            float fM6302constructorimpl2 = Dp.m6302constructorimpl(1);
            Brush.Companion companion3 = Brush.INSTANCE;
            Color[] colorArr2 = new Color[3];
            long jM3879getWhite0d7_KjU3 = Color.INSTANCE.m3879getWhite0d7_KjU();
            if (isDark) {
                f = 0.52f;
            } else {
                f = 0.96f;
            }
            colorArr2[0] = Color.m3832boximpl(Color.m3841copywmQWz5c$default(jM3879getWhite0d7_KjU3, f, 0.0f, 0.0f, 0.0f, 14, null));
            colorArr2[1] = Color.m3832boximpl(Color.m3841copywmQWz5c$default(Color.INSTANCE.m3879getWhite0d7_KjU(), 0.09f, 0.0f, 0.0f, 0.0f, 14, null));
            companion = Color.INSTANCE;
            if (isDark) {
                jM3868getBlack0d7_KjU = companion.m3879getWhite0d7_KjU();
                i6 = 14;
                obj = null;
                f2 = 0.21f;
            } else {
                jM3868getBlack0d7_KjU = companion.m3868getBlack0d7_KjU();
                i6 = 14;
                obj = null;
                f2 = 0.11f;
            }
            colorArr2[2] = Color.m3832boximpl(Color.m3841copywmQWz5c$default(jM3868getBlack0d7_KjU, f2, 0.0f, 0.0f, 0.0f, i6, obj));
            Modifier modifierM251borderziNgDLE2 = BorderKt.m251borderziNgDLE(modifierOnGloballyPositioned2, fM6302constructorimpl2, Brush.Companion.m3793linearGradientmHitzGk$default(companion3, CollectionsKt.listOf((Object[]) colorArr2), 0L, 0L, 0, 14, (Object) null), roundedCornerShape2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM251borderziNgDLE2);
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
            boxScopeInstance = BoxScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-554509193);
            if (glassBackdrop != null) {
                Modifier modifierMatchParentSize4 = boxScopeInstance.matchParentSize(Modifier.INSTANCE);
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                i9 = i5 & 14;
                if (i9 == 4) {
                    z = true;
                } else {
                    z = false;
                }
                zChanged = z | composerStartRestartGroup.changed(jColor) | composerStartRestartGroup.changed(isDark);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateGlassSurfaceKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return UpdateGlassSurfaceKt.UpdateGlassSurface$lambda$12$lambda$6$lambda$5(material, jColor, isDark, (GraphicsLayerScope) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateGlassSurfaceKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return UpdateGlassSurfaceKt.UpdateGlassSurface$lambda$12$lambda$6$lambda$5(material, jColor, isDark, (GraphicsLayerScope) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierGraphicsLayer2 = GraphicsLayerModifierKt.graphicsLayer(modifierMatchParentSize4, (Function1) objRememberedValue4);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                if ((i5 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i9 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zChanged2 = z2 | z3 | composerStartRestartGroup.changed(jColor) | composerStartRestartGroup.changed(isDark);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    j2 = jColor;
                    i7 = 0;
                    i8 = 6;
                    Function1 function2 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateGlassSurfaceKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return UpdateGlassSurfaceKt.UpdateGlassSurface$lambda$12$lambda$9$lambda$8(glassBackdrop, material, j2, isDark, mutableState, (DrawScope) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function2);
                    objRememberedValue5 = function2;
                } else {
                    j2 = jColor;
                    i7 = 0;
                    i8 = 6;
                    Function1 function3 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateGlassSurfaceKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return UpdateGlassSurfaceKt.UpdateGlassSurface$lambda$12$lambda$9$lambda$8(glassBackdrop, material, j2, isDark, mutableState, (DrawScope) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function3);
                    objRememberedValue5 = function3;
                }
                composerStartRestartGroup.endReplaceGroup();
                BoxKt.Box(DrawModifierKt.drawBehind(modifierGraphicsLayer2, (Function1) objRememberedValue5), composerStartRestartGroup, i7);
            } else {
                j2 = jColor;
                i7 = 0;
                i8 = 6;
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierMatchParentSize5 = boxScopeInstance.matchParentSize(Modifier.INSTANCE);
            if (glassBackdrop != null) {
                jM3841copywmQWz5c$default = Color.m3841copywmQWz5c$default(j, material.getTint(), 0.0f, 0.0f, 0.0f, 14, null);
            } else {
                jM3841copywmQWz5c$default = j2;
            }
            BoxKt.Box(BackgroundKt.m238backgroundbw27NRU$default(modifierMatchParentSize5, jM3841copywmQWz5c$default, null, 2, null), composerStartRestartGroup, i7);
            Modifier modifierMatchParentSize6 = boxScopeInstance.matchParentSize(Modifier.INSTANCE);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateGlassSurfaceKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return UpdateGlassSurfaceKt.UpdateGlassSurface$lambda$12$lambda$11$lambda$10((DrawScope) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            BoxKt.Box(DrawModifierKt.drawBehind(modifierMatchParentSize6, (Function1) objRememberedValue3), composerStartRestartGroup, i7);
            content.invoke(boxScopeInstance, composerStartRestartGroup, Integer.valueOf(i8 | ((i5 >> 6) & 112)));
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
            if (i10 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1760055625, i5, -1, "com.wangzan101.mika.about.ui.UpdateGlassSurface (UpdateGlassSurface.kt:68)");
            }
            isDark = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getIsDark();
            if (isDark) {
                jColor = material.getDarkBackdrop();
            } else {
                jColor = ColorKt.Color(4293521894L);
            }
            if (isDark) {
                jM3879getWhite0d7_KjU = NightTint;
            } else {
                jM3879getWhite0d7_KjU = Color.INSTANCE.m3879getWhite0d7_KjU();
            }
            j = jM3879getWhite0d7_KjU;
            RoundedCornerShape roundedCornerShapeM966RoundedCornerShape0680j_6 = RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(Dp.m6302constructorimpl(material.getRadius()));
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m3590boximpl(Offset.INSTANCE.m3617getZeroF1C5BW0()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            RoundedCornerShape roundedCornerShape3 = roundedCornerShapeM966RoundedCornerShape0680j_6;
            Modifier modifierClip3 = ClipKt.clip(ShadowKt.m3505shadows4CzXII(modifier3, Dp.m6302constructorimpl(20), roundedCornerShape3, false, Color.m3841copywmQWz5c$default(Color.INSTANCE.m3868getBlack0d7_KjU(), material.getShadow(), 0.0f, 0.0f, 0.0f, 14, null), Color.m3841copywmQWz5c$default(Color.INSTANCE.m3868getBlack0d7_KjU(), material.getShadow() * 2.0f, 0.0f, 0.0f, 0.0f, 14, null)), roundedCornerShape3);
            composerStartRestartGroup.startReplaceGroup(5004770);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateGlassSurfaceKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return UpdateGlassSurfaceKt.UpdateGlassSurface$lambda$4$lambda$3(mutableState, (LayoutCoordinates) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierOnGloballyPositioned3 = OnGloballyPositionedModifierKt.onGloballyPositioned(modifierClip3, (Function1) objRememberedValue2);
            float fM6302constructorimpl3 = Dp.m6302constructorimpl(1);
            Brush.Companion companion4 = Brush.INSTANCE;
            Color[] colorArr3 = new Color[3];
            long jM3879getWhite0d7_KjU4 = Color.INSTANCE.m3879getWhite0d7_KjU();
            if (isDark) {
                f = 0.52f;
            } else {
                f = 0.96f;
            }
            colorArr3[0] = Color.m3832boximpl(Color.m3841copywmQWz5c$default(jM3879getWhite0d7_KjU4, f, 0.0f, 0.0f, 0.0f, 14, null));
            colorArr3[1] = Color.m3832boximpl(Color.m3841copywmQWz5c$default(Color.INSTANCE.m3879getWhite0d7_KjU(), 0.09f, 0.0f, 0.0f, 0.0f, 14, null));
            companion = Color.INSTANCE;
            if (isDark) {
                jM3868getBlack0d7_KjU = companion.m3879getWhite0d7_KjU();
                i6 = 14;
                obj = null;
                f2 = 0.21f;
            } else {
                jM3868getBlack0d7_KjU = companion.m3868getBlack0d7_KjU();
                i6 = 14;
                obj = null;
                f2 = 0.11f;
            }
            colorArr3[2] = Color.m3832boximpl(Color.m3841copywmQWz5c$default(jM3868getBlack0d7_KjU, f2, 0.0f, 0.0f, 0.0f, i6, obj));
            Modifier modifierM251borderziNgDLE3 = BorderKt.m251borderziNgDLE(modifierOnGloballyPositioned3, fM6302constructorimpl3, Brush.Companion.m3793linearGradientmHitzGk$default(companion4, CollectionsKt.listOf((Object[]) colorArr3), 0L, 0L, 0, 14, (Object) null), roundedCornerShape3);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM251borderziNgDLE3);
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
            boxScopeInstance = BoxScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-554509193);
            if (glassBackdrop != null) {
                Modifier modifierMatchParentSize7 = boxScopeInstance.matchParentSize(Modifier.INSTANCE);
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                i9 = i5 & 14;
                if (i9 == 4) {
                    z = true;
                } else {
                    z = false;
                }
                zChanged = z | composerStartRestartGroup.changed(jColor) | composerStartRestartGroup.changed(isDark);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateGlassSurfaceKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return UpdateGlassSurfaceKt.UpdateGlassSurface$lambda$12$lambda$6$lambda$5(material, jColor, isDark, (GraphicsLayerScope) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateGlassSurfaceKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return UpdateGlassSurfaceKt.UpdateGlassSurface$lambda$12$lambda$6$lambda$5(material, jColor, isDark, (GraphicsLayerScope) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierGraphicsLayer3 = GraphicsLayerModifierKt.graphicsLayer(modifierMatchParentSize7, (Function1) objRememberedValue4);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                if ((i5 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i9 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zChanged2 = z2 | z3 | composerStartRestartGroup.changed(jColor) | composerStartRestartGroup.changed(isDark);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    j2 = jColor;
                    i7 = 0;
                    i8 = 6;
                    Function1 function4 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateGlassSurfaceKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return UpdateGlassSurfaceKt.UpdateGlassSurface$lambda$12$lambda$9$lambda$8(glassBackdrop, material, j2, isDark, mutableState, (DrawScope) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function4);
                    objRememberedValue5 = function4;
                } else {
                    j2 = jColor;
                    i7 = 0;
                    i8 = 6;
                    Function1 function5 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateGlassSurfaceKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return UpdateGlassSurfaceKt.UpdateGlassSurface$lambda$12$lambda$9$lambda$8(glassBackdrop, material, j2, isDark, mutableState, (DrawScope) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function5);
                    objRememberedValue5 = function5;
                }
                composerStartRestartGroup.endReplaceGroup();
                BoxKt.Box(DrawModifierKt.drawBehind(modifierGraphicsLayer3, (Function1) objRememberedValue5), composerStartRestartGroup, i7);
            } else {
                j2 = jColor;
                i7 = 0;
                i8 = 6;
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierMatchParentSize8 = boxScopeInstance.matchParentSize(Modifier.INSTANCE);
            if (glassBackdrop != null) {
                jM3841copywmQWz5c$default = Color.m3841copywmQWz5c$default(j, material.getTint(), 0.0f, 0.0f, 0.0f, 14, null);
            } else {
                jM3841copywmQWz5c$default = j2;
            }
            BoxKt.Box(BackgroundKt.m238backgroundbw27NRU$default(modifierMatchParentSize8, jM3841copywmQWz5c$default, null, 2, null), composerStartRestartGroup, i7);
            Modifier modifierMatchParentSize9 = boxScopeInstance.matchParentSize(Modifier.INSTANCE);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateGlassSurfaceKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return UpdateGlassSurfaceKt.UpdateGlassSurface$lambda$12$lambda$11$lambda$10((DrawScope) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            BoxKt.Box(DrawModifierKt.drawBehind(modifierMatchParentSize9, (Function1) objRememberedValue3), composerStartRestartGroup, i7);
            content.invoke(boxScopeInstance, composerStartRestartGroup, Integer.valueOf(i8 | ((i5 >> 6) & 112)));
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.about.ui.UpdateGlassSurfaceKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return UpdateGlassSurfaceKt.UpdateGlassSurface$lambda$13(material, glassBackdrop, modifier4, content, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final long UpdateGlassSurface$lambda$1(MutableState<Offset> mutableState) {
        return mutableState.getValue().getPackedValue();
    }

    private static final void UpdateGlassSurface$lambda$2(MutableState<Offset> mutableState, long j) {
        mutableState.setValue(Offset.m3590boximpl(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateGlassSurface$lambda$4$lambda$3(MutableState mutableState, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        UpdateGlassSurface$lambda$2(mutableState, LayoutCoordinatesKt.positionInRoot(it));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateGlassSurface$lambda$12$lambda$6$lambda$5(UpdateGlassMaterial updateGlassMaterial, long j, boolean z, GraphicsLayerScope graphicsLayer) {
        BlurEffect blurEffectM4150BlurEffect3YTHUZs;
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        if (Build.VERSION.SDK_INT >= 33 && Size.m3670getWidthimpl(graphicsLayer.getSize()) > 0.0f && Size.m3667getHeightimpl(graphicsLayer.getSize()) > 0.0f) {
            blurEffectM4150BlurEffect3YTHUZs = m6675refractedEffectjzV_Hc0(updateGlassMaterial, Size.m3670getWidthimpl(graphicsLayer.getSize()), Size.m3667getHeightimpl(graphicsLayer.getSize()), graphicsLayer.getDensity(), j, z);
        } else {
            float f = graphicsLayer.mo375toPx0680j_4(Dp.m6302constructorimpl(updateGlassMaterial.getBlur()));
            blurEffectM4150BlurEffect3YTHUZs = RenderEffectKt.m4150BlurEffect3YTHUZs(f, f, TileMode.INSTANCE.m4215getClamp3opZhB0());
        }
        graphicsLayer.setRenderEffect(blurEffectM4150BlurEffect3YTHUZs);
        graphicsLayer.setClip(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateGlassSurface$lambda$12$lambda$9$lambda$8(GlassBackdrop glassBackdrop, UpdateGlassMaterial updateGlassMaterial, long j, boolean z, MutableState mutableState, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        long jM3605minusMKHz9U = Offset.m3605minusMKHz9U(glassBackdrop.m9142getOriginF1C5BW0$app_release(), UpdateGlassSurface$lambda$1(mutableState));
        float fM3601getXimpl = Offset.m3601getXimpl(jM3605minusMKHz9U);
        float fM3602getYimpl = Offset.m3602getYimpl(jM3605minusMKHz9U);
        drawBehind.getDrawContext().getTransform().translate(fM3601getXimpl, fM3602getYimpl);
        try {
            GraphicsLayerKt.drawLayer(drawBehind, glassBackdrop.getLayer());
            drawBehind.getDrawContext().getTransform().translate(-fM3601getXimpl, -fM3602getYimpl);
            if (updateGlassMaterial.getScrim() > 0.0f) {
                DrawScope.m4392drawRectnJ9OG0$default(drawBehind, Color.m3841copywmQWz5c$default(UpdateGlassScrim, updateGlassMaterial.getScrim(), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, 0.0f, null, null, 0, WebSocketProtocol.PAYLOAD_SHORT, null);
            }
            if (Build.VERSION.SDK_INT < 33) {
                DrawScope.m4392drawRectnJ9OG0$default(drawBehind, Color.m3841copywmQWz5c$default(j, z ? 0.9f : 0.67f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, 0.0f, null, null, 0, WebSocketProtocol.PAYLOAD_SHORT, null);
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            drawBehind.getDrawContext().getTransform().translate(-fM3601getXimpl, -fM3602getYimpl);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateGlassSurface$lambda$12$lambda$11$lambda$10(DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        DrawScope.m4391drawRectAsUm42w$default(drawBehind, Brush.Companion.m3795radialGradientP_VxKs$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m3832boximpl(Color.m3841copywmQWz5c$default(Color.INSTANCE.m3879getWhite0d7_KjU(), 0.23f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m3832boximpl(Color.INSTANCE.m3877getTransparent0d7_KjU())}), Offset.INSTANCE.m3617getZeroF1C5BW0(), 0.82f * Size.m3670getWidthimpl(drawBehind.mo4398getSizeNHjbRc()), 0, 8, (Object) null), 0L, 0L, 0.0f, null, null, 0, WebSocketProtocol.PAYLOAD_SHORT, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: refractedEffect-jzV_Hc0, reason: not valid java name */
    private static final RenderEffect m6675refractedEffectjzV_Hc0(UpdateGlassMaterial updateGlassMaterial, float f, float f2, float f3, long j, boolean z) {
        RuntimeShader runtimeShader = new RuntimeShader(GLASS_SHADER);
        runtimeShader.setFloatUniform("extent", f, f2);
        runtimeShader.setFloatUniform("lens", updateGlassMaterial.getRadius() * f3, updateGlassMaterial.getRim() * f3, updateGlassMaterial.getRefraction(), updateGlassMaterial.getDispersion());
        runtimeShader.setFloatUniform("filter", updateGlassMaterial.getSaturation(), updateGlassMaterial.getBrightness());
        runtimeShader.setFloatUniform("backdropTone", Color.m3848getRedimpl(j), Color.m3847getGreenimpl(j), Color.m3845getBlueimpl(j), z ? 0.095f : 0.33f);
        android.graphics.RenderEffect renderEffectCreateRuntimeShaderEffect = android.graphics.RenderEffect.createRuntimeShaderEffect(runtimeShader, "image");
        Intrinsics.checkNotNullExpressionValue(renderEffectCreateRuntimeShaderEffect, "createRuntimeShaderEffect(...)");
        float blur = updateGlassMaterial.getBlur() * f3;
        android.graphics.RenderEffect renderEffectCreateChainEffect = android.graphics.RenderEffect.createChainEffect(renderEffectCreateRuntimeShaderEffect, android.graphics.RenderEffect.createBlurEffect(blur, blur, Shader.TileMode.CLAMP));
        Intrinsics.checkNotNullExpressionValue(renderEffectCreateChainEffect, "createChainEffect(...)");
        return AndroidRenderEffect_androidKt.asComposeRenderEffect(renderEffectCreateChainEffect);
    }
}
