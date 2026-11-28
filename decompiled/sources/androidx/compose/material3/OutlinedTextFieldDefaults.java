package androidx.compose.material3;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.material3.internal.TextFieldType;
import androidx.compose.material3.tokens.OutlinedTextFieldTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.ui.NavAnim;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference0Impl;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: TextFieldDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b)\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\\\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u00132\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010!\u001a\u00020\u00042\b\b\u0002\u0010\"\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b#\u0010$JR\u0010%\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u00132\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010!\u001a\u00020\u00042\b\b\u0002\u0010\"\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010'J\u009c\u0002\u0010(\u001a\u00020\u00182\u0006\u0010)\u001a\u00020*2\u0011\u0010+\u001a\r\u0012\u0004\u0012\u00020\u00180,¢\u0006\u0002\b-2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u001a2\u0006\u0010/\u001a\u0002002\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\u0015\b\u0002\u00101\u001a\u000f\u0012\u0004\u0012\u00020\u0018\u0018\u00010,¢\u0006\u0002\b-2\u0015\b\u0002\u00102\u001a\u000f\u0012\u0004\u0012\u00020\u0018\u0018\u00010,¢\u0006\u0002\b-2\u0015\b\u0002\u00103\u001a\u000f\u0012\u0004\u0012\u00020\u0018\u0018\u00010,¢\u0006\u0002\b-2\u0015\b\u0002\u00104\u001a\u000f\u0012\u0004\u0012\u00020\u0018\u0018\u00010,¢\u0006\u0002\b-2\u0015\b\u0002\u00105\u001a\u000f\u0012\u0004\u0012\u00020\u0018\u0018\u00010,¢\u0006\u0002\b-2\u0015\b\u0002\u00106\u001a\u000f\u0012\u0004\u0012\u00020\u0018\u0018\u00010,¢\u0006\u0002\b-2\u0015\b\u0002\u00107\u001a\u000f\u0012\u0004\u0012\u00020\u0018\u0018\u00010,¢\u0006\u0002\b-2\b\b\u0002\u0010 \u001a\u00020\u00132\b\b\u0002\u00108\u001a\u0002092\u0013\b\u0002\u0010:\u001a\r\u0012\u0004\u0012\u00020\u00180,¢\u0006\u0002\b-H\u0007¢\u0006\u0002\u0010;J\r\u0010 \u001a\u00020\u0013H\u0007¢\u0006\u0002\u0010<JÂ\u0003\u0010 \u001a\u00020\u00132\b\b\u0002\u0010=\u001a\u00020>2\b\b\u0002\u0010?\u001a\u00020>2\b\b\u0002\u0010@\u001a\u00020>2\b\b\u0002\u0010A\u001a\u00020>2\b\b\u0002\u0010B\u001a\u00020>2\b\b\u0002\u0010C\u001a\u00020>2\b\b\u0002\u0010D\u001a\u00020>2\b\b\u0002\u0010E\u001a\u00020>2\b\b\u0002\u0010F\u001a\u00020>2\b\b\u0002\u0010G\u001a\u00020>2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010I2\b\b\u0002\u0010J\u001a\u00020>2\b\b\u0002\u0010K\u001a\u00020>2\b\b\u0002\u0010L\u001a\u00020>2\b\b\u0002\u0010M\u001a\u00020>2\b\b\u0002\u0010N\u001a\u00020>2\b\b\u0002\u0010O\u001a\u00020>2\b\b\u0002\u0010P\u001a\u00020>2\b\b\u0002\u0010Q\u001a\u00020>2\b\b\u0002\u0010R\u001a\u00020>2\b\b\u0002\u0010S\u001a\u00020>2\b\b\u0002\u0010T\u001a\u00020>2\b\b\u0002\u0010U\u001a\u00020>2\b\b\u0002\u0010V\u001a\u00020>2\b\b\u0002\u0010W\u001a\u00020>2\b\b\u0002\u0010X\u001a\u00020>2\b\b\u0002\u0010Y\u001a\u00020>2\b\b\u0002\u0010Z\u001a\u00020>2\b\b\u0002\u0010[\u001a\u00020>2\b\b\u0002\u0010\\\u001a\u00020>2\b\b\u0002\u0010]\u001a\u00020>2\b\b\u0002\u0010^\u001a\u00020>2\b\b\u0002\u0010_\u001a\u00020>2\b\b\u0002\u0010`\u001a\u00020>2\b\b\u0002\u0010a\u001a\u00020>2\b\b\u0002\u0010b\u001a\u00020>2\b\b\u0002\u0010c\u001a\u00020>2\b\b\u0002\u0010d\u001a\u00020>2\b\b\u0002\u0010e\u001a\u00020>2\b\b\u0002\u0010f\u001a\u00020>2\b\b\u0002\u0010g\u001a\u00020>2\b\b\u0002\u0010h\u001a\u00020>2\b\b\u0002\u0010i\u001a\u00020>H\u0007ø\u0001\u0000¢\u0006\u0004\bj\u0010kJ8\u00108\u001a\u0002092\b\b\u0002\u0010l\u001a\u00020\u00042\b\b\u0002\u0010m\u001a\u00020\u00042\b\b\u0002\u0010n\u001a\u00020\u00042\b\b\u0002\u0010o\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\bp\u0010qR\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0019\u0010\f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006R\u0011\u0010\u000e\u001a\u00020\u000f8G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\u00020\u0013*\u00020\u00148AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006r"}, d2 = {"Landroidx/compose/material3/OutlinedTextFieldDefaults;", "", "()V", "FocusedBorderThickness", "Landroidx/compose/ui/unit/Dp;", "getFocusedBorderThickness-D9Ej5fM", "()F", "F", "MinHeight", "getMinHeight-D9Ej5fM", "MinWidth", "getMinWidth-D9Ej5fM", "UnfocusedBorderThickness", "getUnfocusedBorderThickness-D9Ej5fM", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "defaultOutlinedTextFieldColors", "Landroidx/compose/material3/TextFieldColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultOutlinedTextFieldColors", "(Landroidx/compose/material3/ColorScheme;Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TextFieldColors;", TextFieldImplKt.ContainerId, "", PocketGuardManager.ENABLED, "", "isError", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "modifier", "Landroidx/compose/ui/Modifier;", "colors", "focusedBorderThickness", "unfocusedBorderThickness", "Container-4EFweAY", "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/ui/graphics/Shape;FFLandroidx/compose/runtime/Composer;II)V", "ContainerBox", "ContainerBox-nbWgWpA", "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/ui/graphics/Shape;FFLandroidx/compose/runtime/Composer;II)V", "DecorationBox", "value", "", "innerTextField", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "singleLine", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "label", "placeholder", "leadingIcon", "trailingIcon", "prefix", "suffix", "supportingText", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "container", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/InteractionSource;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TextFieldColors;", "focusedTextColor", "Landroidx/compose/ui/graphics/Color;", "unfocusedTextColor", "disabledTextColor", "errorTextColor", "focusedContainerColor", "unfocusedContainerColor", "disabledContainerColor", "errorContainerColor", "cursorColor", "errorCursorColor", "selectionColors", "Landroidx/compose/foundation/text/selection/TextSelectionColors;", "focusedBorderColor", "unfocusedBorderColor", "disabledBorderColor", "errorBorderColor", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "disabledPlaceholderColor", "errorPlaceholderColor", "focusedSupportingTextColor", "unfocusedSupportingTextColor", "disabledSupportingTextColor", "errorSupportingTextColor", "focusedPrefixColor", "unfocusedPrefixColor", "disabledPrefixColor", "errorPrefixColor", "focusedSuffixColor", "unfocusedSuffixColor", "disabledSuffixColor", "errorSuffixColor", "colors-0hiis_0", "(JJJJJJJJJJLandroidx/compose/foundation/text/selection/TextSelectionColors;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/Composer;IIIIIII)Landroidx/compose/material3/TextFieldColors;", RootControl.KEY_START, "top", "end", "bottom", "contentPadding-a9UjIt4", "(FFFF)Landroidx/compose/foundation/layout/PaddingValues;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OutlinedTextFieldDefaults {
    public static final int $stable = 0;
    public static final OutlinedTextFieldDefaults INSTANCE = new OutlinedTextFieldDefaults();
    private static final float MinHeight = Dp.m6302constructorimpl(56);
    private static final float MinWidth = Dp.m6302constructorimpl(NavAnim.MS);
    private static final float UnfocusedBorderThickness = Dp.m6302constructorimpl(1);
    private static final float FocusedBorderThickness = Dp.m6302constructorimpl(2);

    private OutlinedTextFieldDefaults() {
    }

    public final Shape getShape(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, -1066756961, "C729@37132L5:TextFieldDefaults.kt#uh7d8r");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1066756961, i, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.<get-shape> (TextFieldDefaults.kt:729)");
        }
        Shape value = ShapesKt.getValue(OutlinedTextFieldTokens.INSTANCE.getContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return value;
    }

    /* JADX INFO: renamed from: getMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m2028getMinHeightD9Ej5fM() {
        return MinHeight;
    }

    /* JADX INFO: renamed from: getMinWidth-D9Ej5fM, reason: not valid java name */
    public final float m2029getMinWidthD9Ej5fM() {
        return MinWidth;
    }

    /* JADX INFO: renamed from: getUnfocusedBorderThickness-D9Ej5fM, reason: not valid java name */
    public final float m2030getUnfocusedBorderThicknessD9Ej5fM() {
        return UnfocusedBorderThickness;
    }

    /* JADX INFO: renamed from: getFocusedBorderThickness-D9Ej5fM, reason: not valid java name */
    public final float m2027getFocusedBorderThicknessD9Ej5fM() {
        return FocusedBorderThickness;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x011d  */
    /* JADX WARN: Code duplicated, block: B:106:0x012e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0153 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x0155  */
    /* JADX WARN: Code duplicated, block: B:125:0x015e  */
    /* JADX WARN: Code duplicated, block: B:128:0x016d  */
    /* JADX WARN: Code duplicated, block: B:131:0x017a  */
    /* JADX WARN: Code duplicated, block: B:134:0x0183  */
    /* JADX WARN: Code duplicated, block: B:135:0x0190 A[PHI: r2 r4 r5 r6 r7
  0x0190: PHI (r2v40 int) = (r2v25 int), (r2v43 int), (r2v44 int) binds: [B:133:0x0181, B:119:0x014c, B:120:0x014e] A[DONT_GENERATE, DONT_INLINE]
  0x0190: PHI (r4v18 androidx.compose.ui.Modifier) = (r4v3 androidx.compose.ui.Modifier), (r4v2 androidx.compose.ui.Modifier), (r4v2 androidx.compose.ui.Modifier) binds: [B:133:0x0181, B:119:0x014c, B:120:0x014e] A[DONT_GENERATE, DONT_INLINE]
  0x0190: PHI (r5v13 androidx.compose.material3.TextFieldColors) = 
  (r5v7 androidx.compose.material3.TextFieldColors)
  (r5v6 androidx.compose.material3.TextFieldColors)
  (r5v6 androidx.compose.material3.TextFieldColors)
 binds: [B:133:0x0181, B:119:0x014c, B:120:0x014e] A[DONT_GENERATE, DONT_INLINE]
  0x0190: PHI (r6v11 androidx.compose.ui.graphics.Shape) = 
  (r6v4 androidx.compose.ui.graphics.Shape)
  (r6v3 androidx.compose.ui.graphics.Shape)
  (r6v3 androidx.compose.ui.graphics.Shape)
 binds: [B:133:0x0181, B:119:0x014c, B:120:0x014e] A[DONT_GENERATE, DONT_INLINE]
  0x0190: PHI (r7v10 float) = (r7v4 float), (r7v3 float), (r7v3 float) binds: [B:133:0x0181, B:119:0x014c, B:120:0x014e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:138:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:141:0x0222  */
    /* JADX WARN: Code duplicated, block: B:145:0x0232  */
    /* JADX WARN: Code duplicated, block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x009f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:83:0x00df  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:95:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:96:0x0100  */
    /* JADX INFO: renamed from: Container-4EFweAY, reason: not valid java name */
    public final void m2023Container4EFweAY(final boolean z, final boolean z2, final InteractionSource interactionSource, Modifier modifier, TextFieldColors textFieldColors, Shape shape, float f, float f2, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        TextFieldColors textFieldColors2;
        Shape shape2;
        float f3;
        float f4;
        int i4;
        float f5;
        Modifier modifier3;
        TextFieldColors textFieldColors3;
        float f6;
        final Modifier modifier4;
        final Shape shape3;
        final TextFieldColors textFieldColors4;
        final float f7;
        final float f8;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1035477640);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Container)P(1,4,3,5!1,6,2:c#ui.unit.Dp,7:c#ui.unit.Dp)772@39024L8,773@39083L5,777@39264L25,779@39335L222,788@39599L198,792@39806L153:TextFieldDefaults.kt#uh7d8r");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(interactionSource) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            if ((i & CpioConstants.C_ISBLK) == 0) {
                if ((i2 & 16) == 0) {
                    textFieldColors2 = textFieldColors;
                    int i6 = composerStartRestartGroup.changed(textFieldColors2) ? 16384 : 8192;
                    i3 |= i6;
                } else {
                    textFieldColors2 = textFieldColors;
                }
                i3 |= i6;
            } else {
                textFieldColors2 = textFieldColors;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    shape2 = shape;
                    int i7 = composerStartRestartGroup.changed(shape2) ? 131072 : 65536;
                    i3 |= i7;
                } else {
                    shape2 = shape;
                }
                i3 |= i7;
            } else {
                shape2 = shape;
            }
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    f3 = f;
                    int i8 = composerStartRestartGroup.changed(f3) ? 1048576 : 524288;
                    i3 |= i8;
                } else {
                    f3 = f;
                }
                i3 |= i8;
            } else {
                f3 = f;
            }
            if ((12582912 & i) == 0) {
                if ((i2 & 128) == 0) {
                    f4 = f2;
                    int i9 = composerStartRestartGroup.changed(f4) ? 8388608 : 4194304;
                    i3 |= i9;
                } else {
                    f4 = f2;
                }
                i3 |= i9;
            } else {
                f4 = f2;
            }
            if ((i2 & 256) != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i4 = 67108864;
                } else {
                    i4 = 33554432;
                }
                i3 |= i4;
            }
            if ((38347923 & i3) == 38347922 || !composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        i3 &= -3670017;
                    }
                    if ((i2 & 128) != 0) {
                        i3 &= -29360129;
                    }
                } else {
                    if (i5 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i2 & 16) != 0) {
                        TextFieldColors textFieldColorsColors = colors(composerStartRestartGroup, (i3 >> 24) & 14);
                        i3 &= -57345;
                        textFieldColors2 = textFieldColorsColors;
                    }
                    if ((i2 & 32) != 0) {
                        i3 &= -458753;
                        shape2 = INSTANCE.getShape(composerStartRestartGroup, 6);
                    }
                    if ((i2 & 64) != 0) {
                        i3 &= -3670017;
                        f3 = FocusedBorderThickness;
                    }
                    if ((i2 & 128) != 0) {
                        i3 &= -29360129;
                        f5 = UnfocusedBorderThickness;
                        modifier3 = modifier2;
                        textFieldColors3 = textFieldColors2;
                        f6 = f3;
                    }
                    Shape shape4 = shape2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1035477640, i3, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.Container (TextFieldDefaults.kt:776)");
                    }
                    int i10 = i3 >> 6;
                    boolean zBooleanValue = FocusInteractionKt.collectIsFocusedAsState(interactionSource, composerStartRestartGroup, i10 & 14).getValue().booleanValue();
                    TextFieldColors textFieldColors5 = textFieldColors3;
                    State<BorderStroke> stateM2664animateBorderStrokeAsStateNuRrP5Q = TextFieldImplKt.m2664animateBorderStrokeAsStateNuRrP5Q(z, z2, zBooleanValue, textFieldColors3, f6, f5, composerStartRestartGroup, ((i3 >> 3) & 7168) | (i3 & WebSocketProtocol.PAYLOAD_SHORT) | (57344 & i10) | (i10 & 458752));
                    final State<Color> stateM116animateColorAsStateeuL9pac = SingleValueAnimationKt.m116animateColorAsStateeuL9pac(textFieldColors5.m2292containerColorXeAY9LY$material3_release(z, z2, zBooleanValue), AnimationSpecKt.tween$default(150, 0, null, 6, null), null, null, composerStartRestartGroup, 48, 12);
                    BoxKt.Box(TextFieldImplKt.textFieldBackground(BorderKt.border(modifier3, stateM2664animateBorderStrokeAsStateNuRrP5Q.getValue(), shape4), new TextFieldDefaults$sam$androidx_compose_ui_graphics_ColorProducer$0(new PropertyReference0Impl(stateM116animateColorAsStateeuL9pac) { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$Container$1
                        @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                        public Object get() {
                            return ((State) this.receiver).getValue();
                        }
                    }), shape4), composerStartRestartGroup, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier4 = modifier3;
                    shape3 = shape4;
                    textFieldColors4 = textFieldColors5;
                    f7 = f6;
                    f8 = f5;
                }
                modifier3 = modifier2;
                f6 = f3;
                f5 = f4;
                textFieldColors3 = textFieldColors2;
                Shape shape5 = shape2;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1035477640, i3, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.Container (TextFieldDefaults.kt:776)");
                }
                int i11 = i3 >> 6;
                boolean zBooleanValue2 = FocusInteractionKt.collectIsFocusedAsState(interactionSource, composerStartRestartGroup, i11 & 14).getValue().booleanValue();
                TextFieldColors textFieldColors6 = textFieldColors3;
                State<BorderStroke> stateM2664animateBorderStrokeAsStateNuRrP5Q2 = TextFieldImplKt.m2664animateBorderStrokeAsStateNuRrP5Q(z, z2, zBooleanValue2, textFieldColors3, f6, f5, composerStartRestartGroup, ((i3 >> 3) & 7168) | (i3 & WebSocketProtocol.PAYLOAD_SHORT) | (57344 & i11) | (i11 & 458752));
                final Object stateM116animateColorAsStateeuL9pac2 = SingleValueAnimationKt.m116animateColorAsStateeuL9pac(textFieldColors6.m2292containerColorXeAY9LY$material3_release(z, z2, zBooleanValue2), AnimationSpecKt.tween$default(150, 0, null, 6, null), null, null, composerStartRestartGroup, 48, 12);
                BoxKt.Box(TextFieldImplKt.textFieldBackground(BorderKt.border(modifier3, stateM2664animateBorderStrokeAsStateNuRrP5Q2.getValue(), shape5), new TextFieldDefaults$sam$androidx_compose_ui_graphics_ColorProducer$0(new PropertyReference0Impl(stateM116animateColorAsStateeuL9pac2) { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$Container$1
                    @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((State) this.receiver).getValue();
                    }
                }), shape5), composerStartRestartGroup, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier4 = modifier3;
                shape3 = shape5;
                textFieldColors4 = textFieldColors6;
                f7 = f6;
                f8 = f5;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                f8 = f4;
                f7 = f3;
                shape3 = shape2;
                textFieldColors4 = textFieldColors2;
                modifier4 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$Container$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i12) {
                        this.$tmp0_rcvr.m2023Container4EFweAY(z, z2, interactionSource, modifier4, textFieldColors4, shape3, f7, f8, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 3072;
        modifier2 = modifier;
        if ((i & CpioConstants.C_ISBLK) == 0) {
            if ((i2 & 16) == 0) {
                textFieldColors2 = textFieldColors;
                if (composerStartRestartGroup.changed(textFieldColors2)) {
                }
                i3 |= i6;
            } else {
                textFieldColors2 = textFieldColors;
            }
            i3 |= i6;
        } else {
            textFieldColors2 = textFieldColors;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                shape2 = shape;
                if (composerStartRestartGroup.changed(shape2)) {
                }
                i3 |= i7;
            } else {
                shape2 = shape;
            }
            i3 |= i7;
        } else {
            shape2 = shape;
        }
        if ((1572864 & i) == 0) {
            if ((i2 & 64) == 0) {
                f3 = f;
                if (composerStartRestartGroup.changed(f3)) {
                }
                i3 |= i8;
            } else {
                f3 = f;
            }
            i3 |= i8;
        } else {
            f3 = f;
        }
        if ((12582912 & i) == 0) {
            if ((i2 & 128) == 0) {
                f4 = f2;
                if (composerStartRestartGroup.changed(f4)) {
                }
                i3 |= i9;
            } else {
                f4 = f2;
            }
            i3 |= i9;
        } else {
            f4 = f2;
        }
        if ((i2 & 256) != 0) {
            i3 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerStartRestartGroup.changed(this)) {
                i4 = 67108864;
            } else {
                i4 = 33554432;
            }
            i3 |= i4;
        }
        if ((38347923 & i3) == 38347922) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0) {
                if (i5 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i2 & 16) != 0) {
                    TextFieldColors textFieldColorsColors2 = colors(composerStartRestartGroup, (i3 >> 24) & 14);
                    i3 &= -57345;
                    textFieldColors2 = textFieldColorsColors2;
                }
                if ((i2 & 32) != 0) {
                    i3 &= -458753;
                    shape2 = INSTANCE.getShape(composerStartRestartGroup, 6);
                }
                if ((i2 & 64) != 0) {
                    i3 &= -3670017;
                    f3 = FocusedBorderThickness;
                }
                if ((i2 & 128) != 0) {
                    i3 &= -29360129;
                    f5 = UnfocusedBorderThickness;
                    modifier3 = modifier2;
                    textFieldColors3 = textFieldColors2;
                    f6 = f3;
                } else {
                    modifier3 = modifier2;
                    f6 = f3;
                    f5 = f4;
                    textFieldColors3 = textFieldColors2;
                }
            } else {
                if (i5 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i2 & 16) != 0) {
                    TextFieldColors textFieldColorsColors3 = colors(composerStartRestartGroup, (i3 >> 24) & 14);
                    i3 &= -57345;
                    textFieldColors2 = textFieldColorsColors3;
                }
                if ((i2 & 32) != 0) {
                    i3 &= -458753;
                    shape2 = INSTANCE.getShape(composerStartRestartGroup, 6);
                }
                if ((i2 & 64) != 0) {
                    i3 &= -3670017;
                    f3 = FocusedBorderThickness;
                }
                if ((i2 & 128) != 0) {
                    i3 &= -29360129;
                    f5 = UnfocusedBorderThickness;
                    modifier3 = modifier2;
                    textFieldColors3 = textFieldColors2;
                    f6 = f3;
                } else {
                    modifier3 = modifier2;
                    f6 = f3;
                    f5 = f4;
                    textFieldColors3 = textFieldColors2;
                }
            }
            Shape shape6 = shape2;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1035477640, i3, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.Container (TextFieldDefaults.kt:776)");
            }
            int i12 = i3 >> 6;
            boolean zBooleanValue3 = FocusInteractionKt.collectIsFocusedAsState(interactionSource, composerStartRestartGroup, i12 & 14).getValue().booleanValue();
            TextFieldColors textFieldColors7 = textFieldColors3;
            State<BorderStroke> stateM2664animateBorderStrokeAsStateNuRrP5Q3 = TextFieldImplKt.m2664animateBorderStrokeAsStateNuRrP5Q(z, z2, zBooleanValue3, textFieldColors3, f6, f5, composerStartRestartGroup, ((i3 >> 3) & 7168) | (i3 & WebSocketProtocol.PAYLOAD_SHORT) | (57344 & i12) | (i12 & 458752));
            final Object stateM116animateColorAsStateeuL9pac3 = SingleValueAnimationKt.m116animateColorAsStateeuL9pac(textFieldColors7.m2292containerColorXeAY9LY$material3_release(z, z2, zBooleanValue3), AnimationSpecKt.tween$default(150, 0, null, 6, null), null, null, composerStartRestartGroup, 48, 12);
            BoxKt.Box(TextFieldImplKt.textFieldBackground(BorderKt.border(modifier3, stateM2664animateBorderStrokeAsStateNuRrP5Q3.getValue(), shape6), new TextFieldDefaults$sam$androidx_compose_ui_graphics_ColorProducer$0(new PropertyReference0Impl(stateM116animateColorAsStateeuL9pac3) { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$Container$1
                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((State) this.receiver).getValue();
                }
            }), shape6), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
            shape3 = shape6;
            textFieldColors4 = textFieldColors7;
            f7 = f6;
            f8 = f5;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0) {
                if (i5 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i2 & 16) != 0) {
                    TextFieldColors textFieldColorsColors4 = colors(composerStartRestartGroup, (i3 >> 24) & 14);
                    i3 &= -57345;
                    textFieldColors2 = textFieldColorsColors4;
                }
                if ((i2 & 32) != 0) {
                    i3 &= -458753;
                    shape2 = INSTANCE.getShape(composerStartRestartGroup, 6);
                }
                if ((i2 & 64) != 0) {
                    i3 &= -3670017;
                    f3 = FocusedBorderThickness;
                }
                if ((i2 & 128) != 0) {
                    i3 &= -29360129;
                    f5 = UnfocusedBorderThickness;
                    modifier3 = modifier2;
                    textFieldColors3 = textFieldColors2;
                    f6 = f3;
                } else {
                    modifier3 = modifier2;
                    f6 = f3;
                    f5 = f4;
                    textFieldColors3 = textFieldColors2;
                }
            } else {
                if (i5 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i2 & 16) != 0) {
                    TextFieldColors textFieldColorsColors5 = colors(composerStartRestartGroup, (i3 >> 24) & 14);
                    i3 &= -57345;
                    textFieldColors2 = textFieldColorsColors5;
                }
                if ((i2 & 32) != 0) {
                    i3 &= -458753;
                    shape2 = INSTANCE.getShape(composerStartRestartGroup, 6);
                }
                if ((i2 & 64) != 0) {
                    i3 &= -3670017;
                    f3 = FocusedBorderThickness;
                }
                if ((i2 & 128) != 0) {
                    i3 &= -29360129;
                    f5 = UnfocusedBorderThickness;
                    modifier3 = modifier2;
                    textFieldColors3 = textFieldColors2;
                    f6 = f3;
                } else {
                    modifier3 = modifier2;
                    f6 = f3;
                    f5 = f4;
                    textFieldColors3 = textFieldColors2;
                }
            }
            Shape shape7 = shape2;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1035477640, i3, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.Container (TextFieldDefaults.kt:776)");
            }
            int i13 = i3 >> 6;
            boolean zBooleanValue4 = FocusInteractionKt.collectIsFocusedAsState(interactionSource, composerStartRestartGroup, i13 & 14).getValue().booleanValue();
            TextFieldColors textFieldColors8 = textFieldColors3;
            State<BorderStroke> stateM2664animateBorderStrokeAsStateNuRrP5Q4 = TextFieldImplKt.m2664animateBorderStrokeAsStateNuRrP5Q(z, z2, zBooleanValue4, textFieldColors3, f6, f5, composerStartRestartGroup, ((i3 >> 3) & 7168) | (i3 & WebSocketProtocol.PAYLOAD_SHORT) | (57344 & i13) | (i13 & 458752));
            final Object stateM116animateColorAsStateeuL9pac4 = SingleValueAnimationKt.m116animateColorAsStateeuL9pac(textFieldColors8.m2292containerColorXeAY9LY$material3_release(z, z2, zBooleanValue4), AnimationSpecKt.tween$default(150, 0, null, 6, null), null, null, composerStartRestartGroup, 48, 12);
            BoxKt.Box(TextFieldImplKt.textFieldBackground(BorderKt.border(modifier3, stateM2664animateBorderStrokeAsStateNuRrP5Q4.getValue(), shape7), new TextFieldDefaults$sam$androidx_compose_ui_graphics_ColorProducer$0(new PropertyReference0Impl(stateM116animateColorAsStateeuL9pac4) { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$Container$1
                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((State) this.receiver).getValue();
                }
            }), shape7), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
            shape3 = shape7;
            textFieldColors4 = textFieldColors8;
            f7 = f6;
            f8 = f5;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$Container$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i14) {
                    this.$tmp0_rcvr.m2023Container4EFweAY(z, z2, interactionSource, modifier4, textFieldColors4, shape3, f7, f8, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0134  */
    /* JADX WARN: Code duplicated, block: B:102:0x013a  */
    /* JADX WARN: Code duplicated, block: B:103:0x013d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0145  */
    /* JADX WARN: Code duplicated, block: B:108:0x014a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0150  */
    /* JADX WARN: Code duplicated, block: B:112:0x0156  */
    /* JADX WARN: Code duplicated, block: B:113:0x0159  */
    /* JADX WARN: Code duplicated, block: B:115:0x015e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0164  */
    /* JADX WARN: Code duplicated, block: B:119:0x0167  */
    /* JADX WARN: Code duplicated, block: B:121:0x016d  */
    /* JADX WARN: Code duplicated, block: B:123:0x0173  */
    /* JADX WARN: Code duplicated, block: B:124:0x0176  */
    /* JADX WARN: Code duplicated, block: B:128:0x0180  */
    /* JADX WARN: Code duplicated, block: B:129:0x0183  */
    /* JADX WARN: Code duplicated, block: B:131:0x0187  */
    /* JADX WARN: Code duplicated, block: B:133:0x018f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0192  */
    /* JADX WARN: Code duplicated, block: B:139:0x019d  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:142:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:145:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:150:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:152:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:155:0x01c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:157:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:160:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:162:0x01db  */
    /* JADX WARN: Code duplicated, block: B:165:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:167:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:170:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:171:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:173:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:175:0x0200  */
    /* JADX WARN: Code duplicated, block: B:176:0x0203  */
    /* JADX WARN: Code duplicated, block: B:180:0x020b  */
    /* JADX WARN: Code duplicated, block: B:181:0x020e  */
    /* JADX WARN: Code duplicated, block: B:183:0x0212  */
    /* JADX WARN: Code duplicated, block: B:185:0x0218  */
    /* JADX WARN: Code duplicated, block: B:186:0x021b  */
    /* JADX WARN: Code duplicated, block: B:190:0x0229  */
    /* JADX WARN: Code duplicated, block: B:196:0x0256  */
    /* JADX WARN: Code duplicated, block: B:198:0x025d  */
    /* JADX WARN: Code duplicated, block: B:208:0x0293 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:209:0x0295  */
    /* JADX WARN: Code duplicated, block: B:210:0x0297  */
    /* JADX WARN: Code duplicated, block: B:213:0x029c  */
    /* JADX WARN: Code duplicated, block: B:214:0x029e  */
    /* JADX WARN: Code duplicated, block: B:216:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:217:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:219:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:220:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:222:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:223:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:225:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:226:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:228:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:229:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:232:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:235:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:236:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:239:0x02de  */
    /* JADX WARN: Code duplicated, block: B:240:0x0302  */
    /* JADX WARN: Code duplicated, block: B:242:0x0306  */
    /* JADX WARN: Code duplicated, block: B:243:0x0333  */
    /* JADX WARN: Code duplicated, block: B:247:0x0357  */
    /* JADX WARN: Code duplicated, block: B:250:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:254:0x0400  */
    /* JADX WARN: Code duplicated, block: B:256:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0092  */
    /* JADX WARN: Code duplicated, block: B:47:0x0095  */
    /* JADX WARN: Code duplicated, block: B:49:0x0099  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00da  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:83:0x0101  */
    /* JADX WARN: Code duplicated, block: B:87:0x010b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0110  */
    /* JADX WARN: Code duplicated, block: B:90:0x0116  */
    /* JADX WARN: Code duplicated, block: B:92:0x011c  */
    /* JADX WARN: Code duplicated, block: B:93:0x011f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0129  */
    /* JADX WARN: Code duplicated, block: B:98:0x012e  */
    public final void DecorationBox(final String str, final Function2<? super Composer, ? super Integer, Unit> function2, final boolean z, final boolean z2, final VisualTransformation visualTransformation, final InteractionSource interactionSource, boolean z3, Function2<? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function4, Function2<? super Composer, ? super Integer, Unit> function5, Function2<? super Composer, ? super Integer, Unit> function6, Function2<? super Composer, ? super Integer, Unit> function7, Function2<? super Composer, ? super Integer, Unit> function8, Function2<? super Composer, ? super Integer, Unit> function9, TextFieldColors textFieldColors, PaddingValues paddingValues, Function2<? super Composer, ? super Integer, Unit> function10, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        final boolean z4;
        Function2<? super Composer, ? super Integer, Unit> function11;
        Function2<? super Composer, ? super Integer, Unit> function12;
        Function2<? super Composer, ? super Integer, Unit> function13;
        Function2<? super Composer, ? super Integer, Unit> function14;
        Function2<? super Composer, ? super Integer, Unit> function15;
        Function2<? super Composer, ? super Integer, Unit> function16;
        Function2<? super Composer, ? super Integer, Unit> function17;
        final TextFieldColors textFieldColorsColors;
        PaddingValues paddingValuesM2022contentPaddinga9UjIt4$default;
        Function2<? super Composer, ? super Integer, Unit> function18;
        Function2<? super Composer, ? super Integer, Unit> function19;
        Function2<? super Composer, ? super Integer, Unit> function2RememberComposableLambda;
        PaddingValues paddingValues2;
        Composer composer2;
        final boolean z5;
        final Function2<? super Composer, ? super Integer, Unit> function20;
        final Function2<? super Composer, ? super Integer, Unit> function21;
        final Function2<? super Composer, ? super Integer, Unit> function22;
        final Function2<? super Composer, ? super Integer, Unit> function23;
        final Function2<? super Composer, ? super Integer, Unit> function24;
        final Function2<? super Composer, ? super Integer, Unit> function25;
        final Function2<? super Composer, ? super Integer, Unit> function26;
        final TextFieldColors textFieldColors2;
        final PaddingValues paddingValues3;
        final Function2<? super Composer, ? super Integer, Unit> function27;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i28;
        Composer composerStartRestartGroup = composer.startRestartGroup(-350442135);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DecorationBox)P(15,4,3,11,16,5,6,7,9,8,14,10,12,13!1,2)870@44562L8,872@44674L408,885@45099L709:TextFieldDefaults.kt#uh7d8r");
        if ((i3 & 1) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i3 & 8) == 0) {
            if ((i & 3072) == 0) {
                i4 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
            }
            i5 = 8192;
            if ((i3 & 16) != 0) {
                if ((i & CpioConstants.C_ISBLK) == 0) {
                    if (composerStartRestartGroup.changed(visualTransformation)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i4 |= i6;
                }
                if ((i3 & 32) != 0) {
                    i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(interactionSource)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i4 |= i7;
                }
                i8 = i3 & 64;
                if (i8 != 0) {
                    i4 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(z3)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i4 |= i9;
                }
                i10 = i3 & 128;
                if (i10 != 0) {
                    i4 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i4 |= i11;
                }
                i12 = i3 & 256;
                if (i12 != 0) {
                    i4 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i4 |= i13;
                }
                i14 = i3 & 512;
                if (i14 != 0) {
                    i4 |= LZMA2Options.DICT_SIZE_MAX;
                } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                    if (composerStartRestartGroup.changedInstance(function5)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i4 |= i15;
                }
                i16 = i3 & 1024;
                if (i16 != 0) {
                    i17 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i18 = 4;
                    } else {
                        i18 = 2;
                    }
                    i17 = i2 | i18;
                } else {
                    i17 = i2;
                }
                i19 = i3 & 2048;
                if (i19 != 0) {
                    i17 |= 48;
                } else if ((i2 & 48) == 0) {
                    if (composerStartRestartGroup.changedInstance(function7)) {
                        i20 = 32;
                    } else {
                        i20 = 16;
                    }
                    i17 |= i20;
                }
                i21 = i17;
                i22 = i3 & 4096;
                if (i22 != 0) {
                    if ((i2 & 384) == 0) {
                        if (composerStartRestartGroup.changedInstance(function8)) {
                            i23 = 256;
                        } else {
                            i23 = 128;
                        }
                        i21 |= i23;
                    }
                    i24 = i3 & 8192;
                    if (i24 != 0) {
                        if ((i2 & 3072) == 0) {
                            i21 |= composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024;
                        }
                        if ((i2 & CpioConstants.C_ISBLK) != 0) {
                            if ((i3 & 16384) == 0 && composerStartRestartGroup.changed(textFieldColors)) {
                                i5 = 16384;
                            }
                            i21 |= i5;
                        }
                        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                            if ((i3 & 32768) == 0 || !composerStartRestartGroup.changed(paddingValues)) {
                                i28 = 65536;
                            } else {
                                i28 = 131072;
                            }
                            i21 |= i28;
                        }
                        i25 = i3 & 65536;
                        if (i25 != 0) {
                            i21 |= 1572864;
                        } else if ((i2 & 1572864) == 0) {
                            if (composerStartRestartGroup.changedInstance(function10)) {
                                i26 = 1048576;
                            } else {
                                i26 = 524288;
                            }
                            i21 |= i26;
                        }
                        if ((i3 & 131072) != 0) {
                            i21 |= 12582912;
                        } else if ((i2 & 12582912) == 0) {
                            if (composerStartRestartGroup.changed(this)) {
                                i27 = 8388608;
                            } else {
                                i27 = 4194304;
                            }
                            i21 |= i27;
                        }
                        if ((i4 & 306783379) == 306783378 || (4793491 & i21) != 4793490 || !composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                if (i8 != 0) {
                                    z4 = false;
                                } else {
                                    z4 = z3;
                                }
                                if (i10 != 0) {
                                    function11 = null;
                                } else {
                                    function11 = function3;
                                }
                                if (i12 != 0) {
                                    function12 = null;
                                } else {
                                    function12 = function4;
                                }
                                if (i14 != 0) {
                                    function13 = null;
                                } else {
                                    function13 = function5;
                                }
                                if (i16 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function6;
                                }
                                if (i19 != 0) {
                                    function15 = null;
                                } else {
                                    function15 = function7;
                                }
                                if (i22 != 0) {
                                    function16 = null;
                                } else {
                                    function16 = function8;
                                }
                                function17 = i24 == 0 ? function9 : null;
                                if ((i3 & 16384) != 0) {
                                    textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                                    i21 &= -57345;
                                } else {
                                    textFieldColorsColors = textFieldColors;
                                }
                                if ((i3 & 32768) != 0) {
                                    paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i21 &= -458753;
                                } else {
                                    paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                                }
                                if (i25 != 0) {
                                    function18 = function13;
                                    function19 = function14;
                                    function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i29) {
                                            ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                            if ((i29 & 3) != 2 || !composer3.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-1448570018, i29, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                                }
                                                OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            composer3.skipToGroupEnd();
                                        }
                                    }, composerStartRestartGroup, 54);
                                    z4 = z4;
                                } else {
                                    function18 = function13;
                                    function19 = function14;
                                    function2RememberComposableLambda = function10;
                                }
                                paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i3 & 16384) != 0) {
                                    i21 &= -57345;
                                }
                                if ((32768 & i3) != 0) {
                                    i21 &= -458753;
                                }
                                z4 = z3;
                                function11 = function3;
                                function12 = function4;
                                function18 = function5;
                                function19 = function6;
                                function15 = function7;
                                function16 = function8;
                                function17 = function9;
                                textFieldColorsColors = textFieldColors;
                                paddingValues2 = paddingValues;
                                function2RememberComposableLambda = function10;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                            }
                            int i29 = i4;
                            int i30 = i29 << 3;
                            int i31 = i29 >> 3;
                            int i32 = i29 >> 9;
                            int i33 = i21 << 21;
                            composer2 = composerStartRestartGroup;
                            TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i30 & 896) | (i30 & 112) | 6 | (i31 & 7168) | (57344 & i32) | (458752 & i32) | (3670016 & i32) | (29360128 & i33) | (234881024 & i33) | (i33 & 1879048192), ((i21 >> 9) & 14) | ((i29 >> 6) & 112) | (i29 & 896) | (i32 & 7168) | (57344 & i31) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            z5 = z4;
                            function20 = function11;
                            function21 = function12;
                            function22 = function18;
                            function23 = function19;
                            function24 = function15;
                            function25 = function16;
                            function26 = function17;
                            textFieldColors2 = textFieldColorsColors;
                            paddingValues3 = paddingValues2;
                            function27 = function2RememberComposableLambda;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            z5 = z3;
                            function20 = function3;
                            function21 = function4;
                            function23 = function6;
                            function24 = function7;
                            function25 = function8;
                            function26 = function9;
                            textFieldColors2 = textFieldColors;
                            paddingValues3 = paddingValues;
                            function27 = function10;
                            composer2 = composerStartRestartGroup;
                            function22 = function5;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i34) {
                                    OutlinedTextFieldDefaults.this.DecorationBox(str, function2, z, z2, visualTransformation, interactionSource, z5, function20, function21, function22, function23, function24, function25, function26, textFieldColors2, paddingValues3, function27, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                                }
                            });
                        }
                    }
                    i21 |= 3072;
                    if ((i2 & CpioConstants.C_ISBLK) != 0) {
                        if ((i3 & 16384) == 0) {
                            i5 = 16384;
                        }
                        i21 |= i5;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i28 = 65536;
                        } else {
                            i28 = 65536;
                        }
                        i21 |= i28;
                    }
                    i25 = i3 & 65536;
                    if (i25 != 0) {
                        i21 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i26 = 1048576;
                        } else {
                            i26 = 524288;
                        }
                        i21 |= i26;
                    }
                    if ((i3 & 131072) != 0) {
                        i21 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(this)) {
                            i27 = 8388608;
                        } else {
                            i27 = 4194304;
                        }
                        i21 |= i27;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i8 != 0) {
                                z4 = false;
                            } else {
                                z4 = z3;
                            }
                            if (i10 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i12 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i14 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i16 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i19 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i22 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i24 == 0) {
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                                i21 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i21 &= -458753;
                            } else {
                                paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i25 != 0) {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i210) {
                                        ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                        if ((i210 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1448570018, i210, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composerStartRestartGroup, 54);
                                z4 = z4;
                            } else {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = function10;
                            }
                            paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                        } else {
                            if (i8 != 0) {
                                z4 = false;
                            } else {
                                z4 = z3;
                            }
                            if (i10 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i12 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i14 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i16 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i19 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i22 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i24 == 0) {
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                                i21 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i21 &= -458753;
                            } else {
                                paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i25 != 0) {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i210) {
                                        ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                        if ((i210 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1448570018, i210, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composerStartRestartGroup, 54);
                                z4 = z4;
                            } else {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = function10;
                            }
                            paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i210 = i4;
                        int i34 = i210 << 3;
                        int i35 = i210 >> 3;
                        int i36 = i210 >> 9;
                        int i37 = i21 << 21;
                        composer2 = composerStartRestartGroup;
                        TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i34 & 896) | (i34 & 112) | 6 | (i35 & 7168) | (57344 & i36) | (458752 & i36) | (3670016 & i36) | (29360128 & i37) | (234881024 & i37) | (i37 & 1879048192), ((i21 >> 9) & 14) | ((i210 >> 6) & 112) | (i210 & 896) | (i36 & 7168) | (57344 & i35) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z5 = z4;
                        function20 = function11;
                        function21 = function12;
                        function22 = function18;
                        function23 = function19;
                        function24 = function15;
                        function25 = function16;
                        function26 = function17;
                        textFieldColors2 = textFieldColorsColors;
                        paddingValues3 = paddingValues2;
                        function27 = function2RememberComposableLambda;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i8 != 0) {
                                z4 = false;
                            } else {
                                z4 = z3;
                            }
                            if (i10 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i12 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i14 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i16 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i19 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i22 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i24 == 0) {
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                                i21 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i21 &= -458753;
                            } else {
                                paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i25 != 0) {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i211) {
                                        ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                        if ((i211 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1448570018, i211, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composerStartRestartGroup, 54);
                                z4 = z4;
                            } else {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = function10;
                            }
                            paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                        } else {
                            if (i8 != 0) {
                                z4 = false;
                            } else {
                                z4 = z3;
                            }
                            if (i10 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i12 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i14 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i16 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i19 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i22 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i24 == 0) {
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                                i21 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i21 &= -458753;
                            } else {
                                paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i25 != 0) {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i211) {
                                        ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                        if ((i211 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1448570018, i211, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composerStartRestartGroup, 54);
                                z4 = z4;
                            } else {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = function10;
                            }
                            paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i211 = i4;
                        int i38 = i211 << 3;
                        int i39 = i211 >> 3;
                        int i310 = i211 >> 9;
                        int i311 = i21 << 21;
                        composer2 = composerStartRestartGroup;
                        TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i38 & 896) | (i38 & 112) | 6 | (i39 & 7168) | (57344 & i310) | (458752 & i310) | (3670016 & i310) | (29360128 & i311) | (234881024 & i311) | (i311 & 1879048192), ((i21 >> 9) & 14) | ((i211 >> 6) & 112) | (i211 & 896) | (i310 & 7168) | (57344 & i39) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z5 = z4;
                        function20 = function11;
                        function21 = function12;
                        function22 = function18;
                        function23 = function19;
                        function24 = function15;
                        function25 = function16;
                        function26 = function17;
                        textFieldColors2 = textFieldColorsColors;
                        paddingValues3 = paddingValues2;
                        function27 = function2RememberComposableLambda;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i312) {
                                OutlinedTextFieldDefaults.this.DecorationBox(str, function2, z, z2, visualTransformation, interactionSource, z5, function20, function21, function22, function23, function24, function25, function26, textFieldColors2, paddingValues3, function27, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                            }
                        });
                    }
                }
                i21 |= 384;
                i24 = i3 & 8192;
                if (i24 != 0) {
                    if ((i2 & 3072) == 0) {
                        i21 |= composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024;
                    }
                    if ((i2 & CpioConstants.C_ISBLK) != 0) {
                        if ((i3 & 16384) == 0) {
                            i5 = 16384;
                        }
                        i21 |= i5;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i28 = 65536;
                        } else {
                            i28 = 65536;
                        }
                        i21 |= i28;
                    }
                    i25 = i3 & 65536;
                    if (i25 != 0) {
                        i21 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i26 = 1048576;
                        } else {
                            i26 = 524288;
                        }
                        i21 |= i26;
                    }
                    if ((i3 & 131072) != 0) {
                        i21 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(this)) {
                            i27 = 8388608;
                        } else {
                            i27 = 4194304;
                        }
                        i21 |= i27;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i8 != 0) {
                                z4 = false;
                            } else {
                                z4 = z3;
                            }
                            if (i10 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i12 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i14 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i16 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i19 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i22 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i24 == 0) {
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                                i21 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i21 &= -458753;
                            } else {
                                paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i25 != 0) {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i212) {
                                        ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                        if ((i212 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1448570018, i212, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composerStartRestartGroup, 54);
                                z4 = z4;
                            } else {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = function10;
                            }
                            paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                        } else {
                            if (i8 != 0) {
                                z4 = false;
                            } else {
                                z4 = z3;
                            }
                            if (i10 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i12 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i14 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i16 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i19 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i22 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i24 == 0) {
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                                i21 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i21 &= -458753;
                            } else {
                                paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i25 != 0) {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i212) {
                                        ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                        if ((i212 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1448570018, i212, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composerStartRestartGroup, 54);
                                z4 = z4;
                            } else {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = function10;
                            }
                            paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i212 = i4;
                        int i312 = i212 << 3;
                        int i313 = i212 >> 3;
                        int i314 = i212 >> 9;
                        int i315 = i21 << 21;
                        composer2 = composerStartRestartGroup;
                        TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i312 & 896) | (i312 & 112) | 6 | (i313 & 7168) | (57344 & i314) | (458752 & i314) | (3670016 & i314) | (29360128 & i315) | (234881024 & i315) | (i315 & 1879048192), ((i21 >> 9) & 14) | ((i212 >> 6) & 112) | (i212 & 896) | (i314 & 7168) | (57344 & i313) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z5 = z4;
                        function20 = function11;
                        function21 = function12;
                        function22 = function18;
                        function23 = function19;
                        function24 = function15;
                        function25 = function16;
                        function26 = function17;
                        textFieldColors2 = textFieldColorsColors;
                        paddingValues3 = paddingValues2;
                        function27 = function2RememberComposableLambda;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i8 != 0) {
                                z4 = false;
                            } else {
                                z4 = z3;
                            }
                            if (i10 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i12 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i14 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i16 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i19 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i22 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i24 == 0) {
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                                i21 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i21 &= -458753;
                            } else {
                                paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i25 != 0) {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i213) {
                                        ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                        if ((i213 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1448570018, i213, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composerStartRestartGroup, 54);
                                z4 = z4;
                            } else {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = function10;
                            }
                            paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                        } else {
                            if (i8 != 0) {
                                z4 = false;
                            } else {
                                z4 = z3;
                            }
                            if (i10 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i12 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i14 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i16 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i19 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i22 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i24 == 0) {
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                                i21 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i21 &= -458753;
                            } else {
                                paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i25 != 0) {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i213) {
                                        ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                        if ((i213 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1448570018, i213, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composerStartRestartGroup, 54);
                                z4 = z4;
                            } else {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = function10;
                            }
                            paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i213 = i4;
                        int i316 = i213 << 3;
                        int i317 = i213 >> 3;
                        int i318 = i213 >> 9;
                        int i319 = i21 << 21;
                        composer2 = composerStartRestartGroup;
                        TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i316 & 896) | (i316 & 112) | 6 | (i317 & 7168) | (57344 & i318) | (458752 & i318) | (3670016 & i318) | (29360128 & i319) | (234881024 & i319) | (i319 & 1879048192), ((i21 >> 9) & 14) | ((i213 >> 6) & 112) | (i213 & 896) | (i318 & 7168) | (57344 & i317) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z5 = z4;
                        function20 = function11;
                        function21 = function12;
                        function22 = function18;
                        function23 = function19;
                        function24 = function15;
                        function25 = function16;
                        function26 = function17;
                        textFieldColors2 = textFieldColorsColors;
                        paddingValues3 = paddingValues2;
                        function27 = function2RememberComposableLambda;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i3110) {
                                OutlinedTextFieldDefaults.this.DecorationBox(str, function2, z, z2, visualTransformation, interactionSource, z5, function20, function21, function22, function23, function24, function25, function26, textFieldColors2, paddingValues3, function27, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                            }
                        });
                    }
                }
                i21 |= 3072;
                if ((i2 & CpioConstants.C_ISBLK) != 0) {
                    if ((i3 & 16384) == 0) {
                        i5 = 16384;
                    }
                    i21 |= i5;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i28 = 65536;
                    } else {
                        i28 = 65536;
                    }
                    i21 |= i28;
                }
                i25 = i3 & 65536;
                if (i25 != 0) {
                    i21 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i26 = 1048576;
                    } else {
                        i26 = 524288;
                    }
                    i21 |= i26;
                }
                if ((i3 & 131072) != 0) {
                    i21 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i27 = 8388608;
                    } else {
                        i27 = 4194304;
                    }
                    i21 |= i27;
                }
                if ((i4 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i12 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i14 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i16 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i19 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i22 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i24 == 0) {
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                            i21 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i21 &= -458753;
                        } else {
                            paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i25 != 0) {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i214) {
                                    ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                    if ((i214 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1448570018, i214, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54);
                            z4 = z4;
                        } else {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = function10;
                        }
                        paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                    } else {
                        if (i8 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i12 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i14 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i16 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i19 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i22 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i24 == 0) {
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                            i21 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i21 &= -458753;
                        } else {
                            paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i25 != 0) {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i214) {
                                    ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                    if ((i214 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1448570018, i214, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54);
                            z4 = z4;
                        } else {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = function10;
                        }
                        paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i214 = i4;
                    int i3110 = i214 << 3;
                    int i3111 = i214 >> 3;
                    int i3112 = i214 >> 9;
                    int i3113 = i21 << 21;
                    composer2 = composerStartRestartGroup;
                    TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i3110 & 896) | (i3110 & 112) | 6 | (i3111 & 7168) | (57344 & i3112) | (458752 & i3112) | (3670016 & i3112) | (29360128 & i3113) | (234881024 & i3113) | (i3113 & 1879048192), ((i21 >> 9) & 14) | ((i214 >> 6) & 112) | (i214 & 896) | (i3112 & 7168) | (57344 & i3111) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z5 = z4;
                    function20 = function11;
                    function21 = function12;
                    function22 = function18;
                    function23 = function19;
                    function24 = function15;
                    function25 = function16;
                    function26 = function17;
                    textFieldColors2 = textFieldColorsColors;
                    paddingValues3 = paddingValues2;
                    function27 = function2RememberComposableLambda;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i12 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i14 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i16 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i19 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i22 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i24 == 0) {
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                            i21 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i21 &= -458753;
                        } else {
                            paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i25 != 0) {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i215) {
                                    ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                    if ((i215 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1448570018, i215, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54);
                            z4 = z4;
                        } else {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = function10;
                        }
                        paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                    } else {
                        if (i8 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i12 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i14 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i16 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i19 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i22 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i24 == 0) {
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                            i21 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i21 &= -458753;
                        } else {
                            paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i25 != 0) {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i215) {
                                    ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                    if ((i215 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1448570018, i215, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54);
                            z4 = z4;
                        } else {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = function10;
                        }
                        paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i215 = i4;
                    int i3114 = i215 << 3;
                    int i3115 = i215 >> 3;
                    int i3116 = i215 >> 9;
                    int i3117 = i21 << 21;
                    composer2 = composerStartRestartGroup;
                    TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i3114 & 896) | (i3114 & 112) | 6 | (i3115 & 7168) | (57344 & i3116) | (458752 & i3116) | (3670016 & i3116) | (29360128 & i3117) | (234881024 & i3117) | (i3117 & 1879048192), ((i21 >> 9) & 14) | ((i215 >> 6) & 112) | (i215 & 896) | (i3116 & 7168) | (57344 & i3115) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z5 = z4;
                    function20 = function11;
                    function21 = function12;
                    function22 = function18;
                    function23 = function19;
                    function24 = function15;
                    function25 = function16;
                    function26 = function17;
                    textFieldColors2 = textFieldColorsColors;
                    paddingValues3 = paddingValues2;
                    function27 = function2RememberComposableLambda;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i3118) {
                            OutlinedTextFieldDefaults.this.DecorationBox(str, function2, z, z2, visualTransformation, interactionSource, z5, function20, function21, function22, function23, function24, function25, function26, textFieldColors2, paddingValues3, function27, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                        }
                    });
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            if ((i3 & 32) != 0) {
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(interactionSource)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i4 |= i7;
            }
            i8 = i3 & 64;
            if (i8 != 0) {
                i4 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changed(z3)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i4 |= i9;
            }
            i10 = i3 & 128;
            if (i10 != 0) {
                i4 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i4 |= i11;
            }
            i12 = i3 & 256;
            if (i12 != 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i4 |= i13;
            }
            i14 = i3 & 512;
            if (i14 != 0) {
                i4 |= LZMA2Options.DICT_SIZE_MAX;
            } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                if (composerStartRestartGroup.changedInstance(function5)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i4 |= i15;
            }
            i16 = i3 & 1024;
            if (i16 != 0) {
                i17 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(function6)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i17 = i2 | i18;
            } else {
                i17 = i2;
            }
            i19 = i3 & 2048;
            if (i19 != 0) {
                i17 |= 48;
            } else if ((i2 & 48) == 0) {
                if (composerStartRestartGroup.changedInstance(function7)) {
                    i20 = 32;
                } else {
                    i20 = 16;
                }
                i17 |= i20;
            }
            i21 = i17;
            i22 = i3 & 4096;
            if (i22 != 0) {
                if ((i2 & 384) == 0) {
                    if (composerStartRestartGroup.changedInstance(function8)) {
                        i23 = 256;
                    } else {
                        i23 = 128;
                    }
                    i21 |= i23;
                }
                i24 = i3 & 8192;
                if (i24 != 0) {
                    if ((i2 & 3072) == 0) {
                        i21 |= composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024;
                    }
                    if ((i2 & CpioConstants.C_ISBLK) != 0) {
                        if ((i3 & 16384) == 0) {
                            i5 = 16384;
                        }
                        i21 |= i5;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i28 = 65536;
                        } else {
                            i28 = 65536;
                        }
                        i21 |= i28;
                    }
                    i25 = i3 & 65536;
                    if (i25 != 0) {
                        i21 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i26 = 1048576;
                        } else {
                            i26 = 524288;
                        }
                        i21 |= i26;
                    }
                    if ((i3 & 131072) != 0) {
                        i21 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(this)) {
                            i27 = 8388608;
                        } else {
                            i27 = 4194304;
                        }
                        i21 |= i27;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i8 != 0) {
                                z4 = false;
                            } else {
                                z4 = z3;
                            }
                            if (i10 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i12 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i14 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i16 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i19 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i22 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i24 == 0) {
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                                i21 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i21 &= -458753;
                            } else {
                                paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i25 != 0) {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i216) {
                                        ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                        if ((i216 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1448570018, i216, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composerStartRestartGroup, 54);
                                z4 = z4;
                            } else {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = function10;
                            }
                            paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                        } else {
                            if (i8 != 0) {
                                z4 = false;
                            } else {
                                z4 = z3;
                            }
                            if (i10 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i12 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i14 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i16 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i19 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i22 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i24 == 0) {
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                                i21 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i21 &= -458753;
                            } else {
                                paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i25 != 0) {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i216) {
                                        ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                        if ((i216 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1448570018, i216, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composerStartRestartGroup, 54);
                                z4 = z4;
                            } else {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = function10;
                            }
                            paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i216 = i4;
                        int i3118 = i216 << 3;
                        int i3119 = i216 >> 3;
                        int i31110 = i216 >> 9;
                        int i31111 = i21 << 21;
                        composer2 = composerStartRestartGroup;
                        TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i3118 & 896) | (i3118 & 112) | 6 | (i3119 & 7168) | (57344 & i31110) | (458752 & i31110) | (3670016 & i31110) | (29360128 & i31111) | (234881024 & i31111) | (i31111 & 1879048192), ((i21 >> 9) & 14) | ((i216 >> 6) & 112) | (i216 & 896) | (i31110 & 7168) | (57344 & i3119) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z5 = z4;
                        function20 = function11;
                        function21 = function12;
                        function22 = function18;
                        function23 = function19;
                        function24 = function15;
                        function25 = function16;
                        function26 = function17;
                        textFieldColors2 = textFieldColorsColors;
                        paddingValues3 = paddingValues2;
                        function27 = function2RememberComposableLambda;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i8 != 0) {
                                z4 = false;
                            } else {
                                z4 = z3;
                            }
                            if (i10 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i12 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i14 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i16 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i19 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i22 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i24 == 0) {
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                                i21 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i21 &= -458753;
                            } else {
                                paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i25 != 0) {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i217) {
                                        ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                        if ((i217 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1448570018, i217, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composerStartRestartGroup, 54);
                                z4 = z4;
                            } else {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = function10;
                            }
                            paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                        } else {
                            if (i8 != 0) {
                                z4 = false;
                            } else {
                                z4 = z3;
                            }
                            if (i10 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i12 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i14 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i16 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i19 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i22 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i24 == 0) {
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                                i21 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i21 &= -458753;
                            } else {
                                paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i25 != 0) {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i217) {
                                        ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                        if ((i217 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1448570018, i217, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composerStartRestartGroup, 54);
                                z4 = z4;
                            } else {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = function10;
                            }
                            paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i217 = i4;
                        int i31112 = i217 << 3;
                        int i31113 = i217 >> 3;
                        int i31114 = i217 >> 9;
                        int i31115 = i21 << 21;
                        composer2 = composerStartRestartGroup;
                        TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i31112 & 896) | (i31112 & 112) | 6 | (i31113 & 7168) | (57344 & i31114) | (458752 & i31114) | (3670016 & i31114) | (29360128 & i31115) | (234881024 & i31115) | (i31115 & 1879048192), ((i21 >> 9) & 14) | ((i217 >> 6) & 112) | (i217 & 896) | (i31114 & 7168) | (57344 & i31113) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z5 = z4;
                        function20 = function11;
                        function21 = function12;
                        function22 = function18;
                        function23 = function19;
                        function24 = function15;
                        function25 = function16;
                        function26 = function17;
                        textFieldColors2 = textFieldColorsColors;
                        paddingValues3 = paddingValues2;
                        function27 = function2RememberComposableLambda;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i31116) {
                                OutlinedTextFieldDefaults.this.DecorationBox(str, function2, z, z2, visualTransformation, interactionSource, z5, function20, function21, function22, function23, function24, function25, function26, textFieldColors2, paddingValues3, function27, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                            }
                        });
                    }
                }
                i21 |= 3072;
                if ((i2 & CpioConstants.C_ISBLK) != 0) {
                    if ((i3 & 16384) == 0) {
                        i5 = 16384;
                    }
                    i21 |= i5;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i28 = 65536;
                    } else {
                        i28 = 65536;
                    }
                    i21 |= i28;
                }
                i25 = i3 & 65536;
                if (i25 != 0) {
                    i21 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i26 = 1048576;
                    } else {
                        i26 = 524288;
                    }
                    i21 |= i26;
                }
                if ((i3 & 131072) != 0) {
                    i21 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i27 = 8388608;
                    } else {
                        i27 = 4194304;
                    }
                    i21 |= i27;
                }
                if ((i4 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i12 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i14 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i16 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i19 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i22 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i24 == 0) {
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                            i21 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i21 &= -458753;
                        } else {
                            paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i25 != 0) {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i218) {
                                    ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                    if ((i218 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1448570018, i218, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54);
                            z4 = z4;
                        } else {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = function10;
                        }
                        paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                    } else {
                        if (i8 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i12 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i14 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i16 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i19 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i22 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i24 == 0) {
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                            i21 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i21 &= -458753;
                        } else {
                            paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i25 != 0) {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i218) {
                                    ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                    if ((i218 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1448570018, i218, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54);
                            z4 = z4;
                        } else {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = function10;
                        }
                        paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i218 = i4;
                    int i31116 = i218 << 3;
                    int i31117 = i218 >> 3;
                    int i31118 = i218 >> 9;
                    int i31119 = i21 << 21;
                    composer2 = composerStartRestartGroup;
                    TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i31116 & 896) | (i31116 & 112) | 6 | (i31117 & 7168) | (57344 & i31118) | (458752 & i31118) | (3670016 & i31118) | (29360128 & i31119) | (234881024 & i31119) | (i31119 & 1879048192), ((i21 >> 9) & 14) | ((i218 >> 6) & 112) | (i218 & 896) | (i31118 & 7168) | (57344 & i31117) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z5 = z4;
                    function20 = function11;
                    function21 = function12;
                    function22 = function18;
                    function23 = function19;
                    function24 = function15;
                    function25 = function16;
                    function26 = function17;
                    textFieldColors2 = textFieldColorsColors;
                    paddingValues3 = paddingValues2;
                    function27 = function2RememberComposableLambda;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i12 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i14 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i16 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i19 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i22 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i24 == 0) {
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                            i21 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i21 &= -458753;
                        } else {
                            paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i25 != 0) {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i219) {
                                    ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                    if ((i219 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1448570018, i219, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54);
                            z4 = z4;
                        } else {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = function10;
                        }
                        paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                    } else {
                        if (i8 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i12 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i14 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i16 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i19 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i22 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i24 == 0) {
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                            i21 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i21 &= -458753;
                        } else {
                            paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i25 != 0) {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i219) {
                                    ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                    if ((i219 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1448570018, i219, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54);
                            z4 = z4;
                        } else {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = function10;
                        }
                        paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i219 = i4;
                    int i311110 = i219 << 3;
                    int i311111 = i219 >> 3;
                    int i311112 = i219 >> 9;
                    int i311113 = i21 << 21;
                    composer2 = composerStartRestartGroup;
                    TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i311110 & 896) | (i311110 & 112) | 6 | (i311111 & 7168) | (57344 & i311112) | (458752 & i311112) | (3670016 & i311112) | (29360128 & i311113) | (234881024 & i311113) | (i311113 & 1879048192), ((i21 >> 9) & 14) | ((i219 >> 6) & 112) | (i219 & 896) | (i311112 & 7168) | (57344 & i311111) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z5 = z4;
                    function20 = function11;
                    function21 = function12;
                    function22 = function18;
                    function23 = function19;
                    function24 = function15;
                    function25 = function16;
                    function26 = function17;
                    textFieldColors2 = textFieldColorsColors;
                    paddingValues3 = paddingValues2;
                    function27 = function2RememberComposableLambda;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i311114) {
                            OutlinedTextFieldDefaults.this.DecorationBox(str, function2, z, z2, visualTransformation, interactionSource, z5, function20, function21, function22, function23, function24, function25, function26, textFieldColors2, paddingValues3, function27, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                        }
                    });
                }
            }
            i21 |= 384;
            i24 = i3 & 8192;
            if (i24 != 0) {
                if ((i2 & 3072) == 0) {
                    i21 |= composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024;
                }
                if ((i2 & CpioConstants.C_ISBLK) != 0) {
                    if ((i3 & 16384) == 0) {
                        i5 = 16384;
                    }
                    i21 |= i5;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i28 = 65536;
                    } else {
                        i28 = 65536;
                    }
                    i21 |= i28;
                }
                i25 = i3 & 65536;
                if (i25 != 0) {
                    i21 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i26 = 1048576;
                    } else {
                        i26 = 524288;
                    }
                    i21 |= i26;
                }
                if ((i3 & 131072) != 0) {
                    i21 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i27 = 8388608;
                    } else {
                        i27 = 4194304;
                    }
                    i21 |= i27;
                }
                if ((i4 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i12 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i14 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i16 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i19 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i22 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i24 == 0) {
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                            i21 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i21 &= -458753;
                        } else {
                            paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i25 != 0) {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i2110) {
                                    ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                    if ((i2110 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1448570018, i2110, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54);
                            z4 = z4;
                        } else {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = function10;
                        }
                        paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                    } else {
                        if (i8 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i12 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i14 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i16 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i19 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i22 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i24 == 0) {
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                            i21 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i21 &= -458753;
                        } else {
                            paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i25 != 0) {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i2110) {
                                    ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                    if ((i2110 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1448570018, i2110, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54);
                            z4 = z4;
                        } else {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = function10;
                        }
                        paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i2110 = i4;
                    int i311114 = i2110 << 3;
                    int i311115 = i2110 >> 3;
                    int i311116 = i2110 >> 9;
                    int i311117 = i21 << 21;
                    composer2 = composerStartRestartGroup;
                    TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i311114 & 896) | (i311114 & 112) | 6 | (i311115 & 7168) | (57344 & i311116) | (458752 & i311116) | (3670016 & i311116) | (29360128 & i311117) | (234881024 & i311117) | (i311117 & 1879048192), ((i21 >> 9) & 14) | ((i2110 >> 6) & 112) | (i2110 & 896) | (i311116 & 7168) | (57344 & i311115) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z5 = z4;
                    function20 = function11;
                    function21 = function12;
                    function22 = function18;
                    function23 = function19;
                    function24 = function15;
                    function25 = function16;
                    function26 = function17;
                    textFieldColors2 = textFieldColorsColors;
                    paddingValues3 = paddingValues2;
                    function27 = function2RememberComposableLambda;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i12 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i14 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i16 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i19 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i22 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i24 == 0) {
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                            i21 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i21 &= -458753;
                        } else {
                            paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i25 != 0) {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i2111) {
                                    ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                    if ((i2111 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1448570018, i2111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54);
                            z4 = z4;
                        } else {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = function10;
                        }
                        paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                    } else {
                        if (i8 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i12 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i14 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i16 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i19 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i22 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i24 == 0) {
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                            i21 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i21 &= -458753;
                        } else {
                            paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i25 != 0) {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i2111) {
                                    ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                    if ((i2111 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1448570018, i2111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54);
                            z4 = z4;
                        } else {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = function10;
                        }
                        paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i2111 = i4;
                    int i311118 = i2111 << 3;
                    int i311119 = i2111 >> 3;
                    int i3111110 = i2111 >> 9;
                    int i3111111 = i21 << 21;
                    composer2 = composerStartRestartGroup;
                    TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i311118 & 896) | (i311118 & 112) | 6 | (i311119 & 7168) | (57344 & i3111110) | (458752 & i3111110) | (3670016 & i3111110) | (29360128 & i3111111) | (234881024 & i3111111) | (i3111111 & 1879048192), ((i21 >> 9) & 14) | ((i2111 >> 6) & 112) | (i2111 & 896) | (i3111110 & 7168) | (57344 & i311119) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z5 = z4;
                    function20 = function11;
                    function21 = function12;
                    function22 = function18;
                    function23 = function19;
                    function24 = function15;
                    function25 = function16;
                    function26 = function17;
                    textFieldColors2 = textFieldColorsColors;
                    paddingValues3 = paddingValues2;
                    function27 = function2RememberComposableLambda;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i3111112) {
                            OutlinedTextFieldDefaults.this.DecorationBox(str, function2, z, z2, visualTransformation, interactionSource, z5, function20, function21, function22, function23, function24, function25, function26, textFieldColors2, paddingValues3, function27, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                        }
                    });
                }
            }
            i21 |= 3072;
            if ((i2 & CpioConstants.C_ISBLK) != 0) {
                if ((i3 & 16384) == 0) {
                    i5 = 16384;
                }
                i21 |= i5;
            }
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                if ((i3 & 32768) == 0) {
                    i28 = 65536;
                } else {
                    i28 = 65536;
                }
                i21 |= i28;
            }
            i25 = i3 & 65536;
            if (i25 != 0) {
                i21 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function10)) {
                    i26 = 1048576;
                } else {
                    i26 = 524288;
                }
                i21 |= i26;
            }
            if ((i3 & 131072) != 0) {
                i21 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i27 = 8388608;
                } else {
                    i27 = 4194304;
                }
                i21 |= i27;
            }
            if ((i4 & 306783379) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i12 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i14 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i16 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i19 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i22 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i24 == 0) {
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                        i21 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i21 &= -458753;
                    } else {
                        paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i25 != 0) {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i2112) {
                                ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                if ((i2112 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1448570018, i2112, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54);
                        z4 = z4;
                    } else {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = function10;
                    }
                    paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                } else {
                    if (i8 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i12 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i14 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i16 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i19 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i22 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i24 == 0) {
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                        i21 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i21 &= -458753;
                    } else {
                        paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i25 != 0) {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i2112) {
                                ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                if ((i2112 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1448570018, i2112, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54);
                        z4 = z4;
                    } else {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = function10;
                    }
                    paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                }
                int i2112 = i4;
                int i3111112 = i2112 << 3;
                int i3111113 = i2112 >> 3;
                int i3111114 = i2112 >> 9;
                int i3111115 = i21 << 21;
                composer2 = composerStartRestartGroup;
                TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i3111112 & 896) | (i3111112 & 112) | 6 | (i3111113 & 7168) | (57344 & i3111114) | (458752 & i3111114) | (3670016 & i3111114) | (29360128 & i3111115) | (234881024 & i3111115) | (i3111115 & 1879048192), ((i21 >> 9) & 14) | ((i2112 >> 6) & 112) | (i2112 & 896) | (i3111114 & 7168) | (57344 & i3111113) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z5 = z4;
                function20 = function11;
                function21 = function12;
                function22 = function18;
                function23 = function19;
                function24 = function15;
                function25 = function16;
                function26 = function17;
                textFieldColors2 = textFieldColorsColors;
                paddingValues3 = paddingValues2;
                function27 = function2RememberComposableLambda;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i12 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i14 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i16 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i19 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i22 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i24 == 0) {
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                        i21 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i21 &= -458753;
                    } else {
                        paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i25 != 0) {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i2113) {
                                ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                if ((i2113 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1448570018, i2113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54);
                        z4 = z4;
                    } else {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = function10;
                    }
                    paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                } else {
                    if (i8 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i12 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i14 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i16 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i19 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i22 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i24 == 0) {
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                        i21 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i21 &= -458753;
                    } else {
                        paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i25 != 0) {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i2113) {
                                ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                if ((i2113 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1448570018, i2113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54);
                        z4 = z4;
                    } else {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = function10;
                    }
                    paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                }
                int i2113 = i4;
                int i3111116 = i2113 << 3;
                int i3111117 = i2113 >> 3;
                int i3111118 = i2113 >> 9;
                int i3111119 = i21 << 21;
                composer2 = composerStartRestartGroup;
                TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i3111116 & 896) | (i3111116 & 112) | 6 | (i3111117 & 7168) | (57344 & i3111118) | (458752 & i3111118) | (3670016 & i3111118) | (29360128 & i3111119) | (234881024 & i3111119) | (i3111119 & 1879048192), ((i21 >> 9) & 14) | ((i2113 >> 6) & 112) | (i2113 & 896) | (i3111118 & 7168) | (57344 & i3111117) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z5 = z4;
                function20 = function11;
                function21 = function12;
                function22 = function18;
                function23 = function19;
                function24 = function15;
                function25 = function16;
                function26 = function17;
                textFieldColors2 = textFieldColorsColors;
                paddingValues3 = paddingValues2;
                function27 = function2RememberComposableLambda;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i31111110) {
                        OutlinedTextFieldDefaults.this.DecorationBox(str, function2, z, z2, visualTransformation, interactionSource, z5, function20, function21, function22, function23, function24, function25, function26, textFieldColors2, paddingValues3, function27, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                    }
                });
            }
        }
        i4 |= 3072;
        i5 = 8192;
        if ((i3 & 16) != 0) {
            if ((i & CpioConstants.C_ISBLK) == 0) {
                if (composerStartRestartGroup.changed(visualTransformation)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            if ((i3 & 32) != 0) {
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(interactionSource)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i4 |= i7;
            }
            i8 = i3 & 64;
            if (i8 != 0) {
                i4 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changed(z3)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i4 |= i9;
            }
            i10 = i3 & 128;
            if (i10 != 0) {
                i4 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i4 |= i11;
            }
            i12 = i3 & 256;
            if (i12 != 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i4 |= i13;
            }
            i14 = i3 & 512;
            if (i14 != 0) {
                i4 |= LZMA2Options.DICT_SIZE_MAX;
            } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                if (composerStartRestartGroup.changedInstance(function5)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i4 |= i15;
            }
            i16 = i3 & 1024;
            if (i16 != 0) {
                i17 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(function6)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i17 = i2 | i18;
            } else {
                i17 = i2;
            }
            i19 = i3 & 2048;
            if (i19 != 0) {
                i17 |= 48;
            } else if ((i2 & 48) == 0) {
                if (composerStartRestartGroup.changedInstance(function7)) {
                    i20 = 32;
                } else {
                    i20 = 16;
                }
                i17 |= i20;
            }
            i21 = i17;
            i22 = i3 & 4096;
            if (i22 != 0) {
                if ((i2 & 384) == 0) {
                    if (composerStartRestartGroup.changedInstance(function8)) {
                        i23 = 256;
                    } else {
                        i23 = 128;
                    }
                    i21 |= i23;
                }
                i24 = i3 & 8192;
                if (i24 != 0) {
                    if ((i2 & 3072) == 0) {
                        i21 |= composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024;
                    }
                    if ((i2 & CpioConstants.C_ISBLK) != 0) {
                        if ((i3 & 16384) == 0) {
                            i5 = 16384;
                        }
                        i21 |= i5;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i28 = 65536;
                        } else {
                            i28 = 65536;
                        }
                        i21 |= i28;
                    }
                    i25 = i3 & 65536;
                    if (i25 != 0) {
                        i21 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i26 = 1048576;
                        } else {
                            i26 = 524288;
                        }
                        i21 |= i26;
                    }
                    if ((i3 & 131072) != 0) {
                        i21 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(this)) {
                            i27 = 8388608;
                        } else {
                            i27 = 4194304;
                        }
                        i21 |= i27;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i8 != 0) {
                                z4 = false;
                            } else {
                                z4 = z3;
                            }
                            if (i10 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i12 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i14 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i16 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i19 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i22 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i24 == 0) {
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                                i21 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i21 &= -458753;
                            } else {
                                paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i25 != 0) {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i2114) {
                                        ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                        if ((i2114 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1448570018, i2114, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composerStartRestartGroup, 54);
                                z4 = z4;
                            } else {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = function10;
                            }
                            paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                        } else {
                            if (i8 != 0) {
                                z4 = false;
                            } else {
                                z4 = z3;
                            }
                            if (i10 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i12 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i14 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i16 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i19 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i22 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i24 == 0) {
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                                i21 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i21 &= -458753;
                            } else {
                                paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i25 != 0) {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i2114) {
                                        ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                        if ((i2114 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1448570018, i2114, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composerStartRestartGroup, 54);
                                z4 = z4;
                            } else {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = function10;
                            }
                            paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i2114 = i4;
                        int i31111110 = i2114 << 3;
                        int i31111111 = i2114 >> 3;
                        int i31111112 = i2114 >> 9;
                        int i31111113 = i21 << 21;
                        composer2 = composerStartRestartGroup;
                        TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i31111110 & 896) | (i31111110 & 112) | 6 | (i31111111 & 7168) | (57344 & i31111112) | (458752 & i31111112) | (3670016 & i31111112) | (29360128 & i31111113) | (234881024 & i31111113) | (i31111113 & 1879048192), ((i21 >> 9) & 14) | ((i2114 >> 6) & 112) | (i2114 & 896) | (i31111112 & 7168) | (57344 & i31111111) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z5 = z4;
                        function20 = function11;
                        function21 = function12;
                        function22 = function18;
                        function23 = function19;
                        function24 = function15;
                        function25 = function16;
                        function26 = function17;
                        textFieldColors2 = textFieldColorsColors;
                        paddingValues3 = paddingValues2;
                        function27 = function2RememberComposableLambda;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i8 != 0) {
                                z4 = false;
                            } else {
                                z4 = z3;
                            }
                            if (i10 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i12 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i14 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i16 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i19 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i22 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i24 == 0) {
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                                i21 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i21 &= -458753;
                            } else {
                                paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i25 != 0) {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i2115) {
                                        ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                        if ((i2115 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1448570018, i2115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composerStartRestartGroup, 54);
                                z4 = z4;
                            } else {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = function10;
                            }
                            paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                        } else {
                            if (i8 != 0) {
                                z4 = false;
                            } else {
                                z4 = z3;
                            }
                            if (i10 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i12 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i14 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i16 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i19 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i22 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i24 == 0) {
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                                i21 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i21 &= -458753;
                            } else {
                                paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i25 != 0) {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i2115) {
                                        ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                        if ((i2115 & 3) != 2 || !composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1448570018, i2115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composerStartRestartGroup, 54);
                                z4 = z4;
                            } else {
                                function18 = function13;
                                function19 = function14;
                                function2RememberComposableLambda = function10;
                            }
                            paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i2115 = i4;
                        int i31111114 = i2115 << 3;
                        int i31111115 = i2115 >> 3;
                        int i31111116 = i2115 >> 9;
                        int i31111117 = i21 << 21;
                        composer2 = composerStartRestartGroup;
                        TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i31111114 & 896) | (i31111114 & 112) | 6 | (i31111115 & 7168) | (57344 & i31111116) | (458752 & i31111116) | (3670016 & i31111116) | (29360128 & i31111117) | (234881024 & i31111117) | (i31111117 & 1879048192), ((i21 >> 9) & 14) | ((i2115 >> 6) & 112) | (i2115 & 896) | (i31111116 & 7168) | (57344 & i31111115) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z5 = z4;
                        function20 = function11;
                        function21 = function12;
                        function22 = function18;
                        function23 = function19;
                        function24 = function15;
                        function25 = function16;
                        function26 = function17;
                        textFieldColors2 = textFieldColorsColors;
                        paddingValues3 = paddingValues2;
                        function27 = function2RememberComposableLambda;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i31111118) {
                                OutlinedTextFieldDefaults.this.DecorationBox(str, function2, z, z2, visualTransformation, interactionSource, z5, function20, function21, function22, function23, function24, function25, function26, textFieldColors2, paddingValues3, function27, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                            }
                        });
                    }
                }
                i21 |= 3072;
                if ((i2 & CpioConstants.C_ISBLK) != 0) {
                    if ((i3 & 16384) == 0) {
                        i5 = 16384;
                    }
                    i21 |= i5;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i28 = 65536;
                    } else {
                        i28 = 65536;
                    }
                    i21 |= i28;
                }
                i25 = i3 & 65536;
                if (i25 != 0) {
                    i21 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i26 = 1048576;
                    } else {
                        i26 = 524288;
                    }
                    i21 |= i26;
                }
                if ((i3 & 131072) != 0) {
                    i21 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i27 = 8388608;
                    } else {
                        i27 = 4194304;
                    }
                    i21 |= i27;
                }
                if ((i4 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i12 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i14 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i16 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i19 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i22 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i24 == 0) {
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                            i21 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i21 &= -458753;
                        } else {
                            paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i25 != 0) {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i2116) {
                                    ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                    if ((i2116 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1448570018, i2116, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54);
                            z4 = z4;
                        } else {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = function10;
                        }
                        paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                    } else {
                        if (i8 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i12 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i14 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i16 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i19 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i22 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i24 == 0) {
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                            i21 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i21 &= -458753;
                        } else {
                            paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i25 != 0) {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i2116) {
                                    ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                    if ((i2116 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1448570018, i2116, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54);
                            z4 = z4;
                        } else {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = function10;
                        }
                        paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i2116 = i4;
                    int i31111118 = i2116 << 3;
                    int i31111119 = i2116 >> 3;
                    int i311111110 = i2116 >> 9;
                    int i311111111 = i21 << 21;
                    composer2 = composerStartRestartGroup;
                    TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i31111118 & 896) | (i31111118 & 112) | 6 | (i31111119 & 7168) | (57344 & i311111110) | (458752 & i311111110) | (3670016 & i311111110) | (29360128 & i311111111) | (234881024 & i311111111) | (i311111111 & 1879048192), ((i21 >> 9) & 14) | ((i2116 >> 6) & 112) | (i2116 & 896) | (i311111110 & 7168) | (57344 & i31111119) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z5 = z4;
                    function20 = function11;
                    function21 = function12;
                    function22 = function18;
                    function23 = function19;
                    function24 = function15;
                    function25 = function16;
                    function26 = function17;
                    textFieldColors2 = textFieldColorsColors;
                    paddingValues3 = paddingValues2;
                    function27 = function2RememberComposableLambda;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i12 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i14 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i16 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i19 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i22 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i24 == 0) {
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                            i21 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i21 &= -458753;
                        } else {
                            paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i25 != 0) {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i2117) {
                                    ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                    if ((i2117 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1448570018, i2117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54);
                            z4 = z4;
                        } else {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = function10;
                        }
                        paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                    } else {
                        if (i8 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i12 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i14 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i16 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i19 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i22 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i24 == 0) {
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                            i21 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i21 &= -458753;
                        } else {
                            paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i25 != 0) {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i2117) {
                                    ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                    if ((i2117 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1448570018, i2117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54);
                            z4 = z4;
                        } else {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = function10;
                        }
                        paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i2117 = i4;
                    int i311111112 = i2117 << 3;
                    int i311111113 = i2117 >> 3;
                    int i311111114 = i2117 >> 9;
                    int i311111115 = i21 << 21;
                    composer2 = composerStartRestartGroup;
                    TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i311111112 & 896) | (i311111112 & 112) | 6 | (i311111113 & 7168) | (57344 & i311111114) | (458752 & i311111114) | (3670016 & i311111114) | (29360128 & i311111115) | (234881024 & i311111115) | (i311111115 & 1879048192), ((i21 >> 9) & 14) | ((i2117 >> 6) & 112) | (i2117 & 896) | (i311111114 & 7168) | (57344 & i311111113) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z5 = z4;
                    function20 = function11;
                    function21 = function12;
                    function22 = function18;
                    function23 = function19;
                    function24 = function15;
                    function25 = function16;
                    function26 = function17;
                    textFieldColors2 = textFieldColorsColors;
                    paddingValues3 = paddingValues2;
                    function27 = function2RememberComposableLambda;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i311111116) {
                            OutlinedTextFieldDefaults.this.DecorationBox(str, function2, z, z2, visualTransformation, interactionSource, z5, function20, function21, function22, function23, function24, function25, function26, textFieldColors2, paddingValues3, function27, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                        }
                    });
                }
            }
            i21 |= 384;
            i24 = i3 & 8192;
            if (i24 != 0) {
                if ((i2 & 3072) == 0) {
                    i21 |= composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024;
                }
                if ((i2 & CpioConstants.C_ISBLK) != 0) {
                    if ((i3 & 16384) == 0) {
                        i5 = 16384;
                    }
                    i21 |= i5;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i28 = 65536;
                    } else {
                        i28 = 65536;
                    }
                    i21 |= i28;
                }
                i25 = i3 & 65536;
                if (i25 != 0) {
                    i21 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i26 = 1048576;
                    } else {
                        i26 = 524288;
                    }
                    i21 |= i26;
                }
                if ((i3 & 131072) != 0) {
                    i21 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i27 = 8388608;
                    } else {
                        i27 = 4194304;
                    }
                    i21 |= i27;
                }
                if ((i4 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i12 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i14 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i16 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i19 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i22 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i24 == 0) {
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                            i21 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i21 &= -458753;
                        } else {
                            paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i25 != 0) {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i2118) {
                                    ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                    if ((i2118 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1448570018, i2118, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54);
                            z4 = z4;
                        } else {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = function10;
                        }
                        paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                    } else {
                        if (i8 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i12 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i14 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i16 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i19 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i22 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i24 == 0) {
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                            i21 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i21 &= -458753;
                        } else {
                            paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i25 != 0) {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i2118) {
                                    ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                    if ((i2118 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1448570018, i2118, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54);
                            z4 = z4;
                        } else {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = function10;
                        }
                        paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i2118 = i4;
                    int i311111116 = i2118 << 3;
                    int i311111117 = i2118 >> 3;
                    int i311111118 = i2118 >> 9;
                    int i311111119 = i21 << 21;
                    composer2 = composerStartRestartGroup;
                    TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i311111116 & 896) | (i311111116 & 112) | 6 | (i311111117 & 7168) | (57344 & i311111118) | (458752 & i311111118) | (3670016 & i311111118) | (29360128 & i311111119) | (234881024 & i311111119) | (i311111119 & 1879048192), ((i21 >> 9) & 14) | ((i2118 >> 6) & 112) | (i2118 & 896) | (i311111118 & 7168) | (57344 & i311111117) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z5 = z4;
                    function20 = function11;
                    function21 = function12;
                    function22 = function18;
                    function23 = function19;
                    function24 = function15;
                    function25 = function16;
                    function26 = function17;
                    textFieldColors2 = textFieldColorsColors;
                    paddingValues3 = paddingValues2;
                    function27 = function2RememberComposableLambda;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i12 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i14 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i16 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i19 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i22 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i24 == 0) {
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                            i21 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i21 &= -458753;
                        } else {
                            paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i25 != 0) {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i2119) {
                                    ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                    if ((i2119 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1448570018, i2119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54);
                            z4 = z4;
                        } else {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = function10;
                        }
                        paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                    } else {
                        if (i8 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i12 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i14 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i16 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i19 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i22 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i24 == 0) {
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                            i21 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i21 &= -458753;
                        } else {
                            paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i25 != 0) {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i2119) {
                                    ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                    if ((i2119 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1448570018, i2119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54);
                            z4 = z4;
                        } else {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = function10;
                        }
                        paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i2119 = i4;
                    int i3111111110 = i2119 << 3;
                    int i3111111111 = i2119 >> 3;
                    int i3111111112 = i2119 >> 9;
                    int i3111111113 = i21 << 21;
                    composer2 = composerStartRestartGroup;
                    TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i3111111110 & 896) | (i3111111110 & 112) | 6 | (i3111111111 & 7168) | (57344 & i3111111112) | (458752 & i3111111112) | (3670016 & i3111111112) | (29360128 & i3111111113) | (234881024 & i3111111113) | (i3111111113 & 1879048192), ((i21 >> 9) & 14) | ((i2119 >> 6) & 112) | (i2119 & 896) | (i3111111112 & 7168) | (57344 & i3111111111) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z5 = z4;
                    function20 = function11;
                    function21 = function12;
                    function22 = function18;
                    function23 = function19;
                    function24 = function15;
                    function25 = function16;
                    function26 = function17;
                    textFieldColors2 = textFieldColorsColors;
                    paddingValues3 = paddingValues2;
                    function27 = function2RememberComposableLambda;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i3111111114) {
                            OutlinedTextFieldDefaults.this.DecorationBox(str, function2, z, z2, visualTransformation, interactionSource, z5, function20, function21, function22, function23, function24, function25, function26, textFieldColors2, paddingValues3, function27, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                        }
                    });
                }
            }
            i21 |= 3072;
            if ((i2 & CpioConstants.C_ISBLK) != 0) {
                if ((i3 & 16384) == 0) {
                    i5 = 16384;
                }
                i21 |= i5;
            }
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                if ((i3 & 32768) == 0) {
                    i28 = 65536;
                } else {
                    i28 = 65536;
                }
                i21 |= i28;
            }
            i25 = i3 & 65536;
            if (i25 != 0) {
                i21 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function10)) {
                    i26 = 1048576;
                } else {
                    i26 = 524288;
                }
                i21 |= i26;
            }
            if ((i3 & 131072) != 0) {
                i21 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i27 = 8388608;
                } else {
                    i27 = 4194304;
                }
                i21 |= i27;
            }
            if ((i4 & 306783379) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i12 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i14 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i16 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i19 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i22 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i24 == 0) {
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                        i21 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i21 &= -458753;
                    } else {
                        paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i25 != 0) {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i21110) {
                                ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                if ((i21110 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1448570018, i21110, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54);
                        z4 = z4;
                    } else {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = function10;
                    }
                    paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                } else {
                    if (i8 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i12 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i14 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i16 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i19 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i22 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i24 == 0) {
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                        i21 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i21 &= -458753;
                    } else {
                        paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i25 != 0) {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i21110) {
                                ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                if ((i21110 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1448570018, i21110, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54);
                        z4 = z4;
                    } else {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = function10;
                    }
                    paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                }
                int i21110 = i4;
                int i3111111114 = i21110 << 3;
                int i3111111115 = i21110 >> 3;
                int i3111111116 = i21110 >> 9;
                int i3111111117 = i21 << 21;
                composer2 = composerStartRestartGroup;
                TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i3111111114 & 896) | (i3111111114 & 112) | 6 | (i3111111115 & 7168) | (57344 & i3111111116) | (458752 & i3111111116) | (3670016 & i3111111116) | (29360128 & i3111111117) | (234881024 & i3111111117) | (i3111111117 & 1879048192), ((i21 >> 9) & 14) | ((i21110 >> 6) & 112) | (i21110 & 896) | (i3111111116 & 7168) | (57344 & i3111111115) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z5 = z4;
                function20 = function11;
                function21 = function12;
                function22 = function18;
                function23 = function19;
                function24 = function15;
                function25 = function16;
                function26 = function17;
                textFieldColors2 = textFieldColorsColors;
                paddingValues3 = paddingValues2;
                function27 = function2RememberComposableLambda;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i12 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i14 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i16 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i19 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i22 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i24 == 0) {
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                        i21 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i21 &= -458753;
                    } else {
                        paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i25 != 0) {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i21111) {
                                ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                if ((i21111 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1448570018, i21111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54);
                        z4 = z4;
                    } else {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = function10;
                    }
                    paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                } else {
                    if (i8 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i12 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i14 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i16 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i19 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i22 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i24 == 0) {
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                        i21 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i21 &= -458753;
                    } else {
                        paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i25 != 0) {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i21111) {
                                ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                if ((i21111 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1448570018, i21111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54);
                        z4 = z4;
                    } else {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = function10;
                    }
                    paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                }
                int i21111 = i4;
                int i3111111118 = i21111 << 3;
                int i3111111119 = i21111 >> 3;
                int i31111111110 = i21111 >> 9;
                int i31111111111 = i21 << 21;
                composer2 = composerStartRestartGroup;
                TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i3111111118 & 896) | (i3111111118 & 112) | 6 | (i3111111119 & 7168) | (57344 & i31111111110) | (458752 & i31111111110) | (3670016 & i31111111110) | (29360128 & i31111111111) | (234881024 & i31111111111) | (i31111111111 & 1879048192), ((i21 >> 9) & 14) | ((i21111 >> 6) & 112) | (i21111 & 896) | (i31111111110 & 7168) | (57344 & i3111111119) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z5 = z4;
                function20 = function11;
                function21 = function12;
                function22 = function18;
                function23 = function19;
                function24 = function15;
                function25 = function16;
                function26 = function17;
                textFieldColors2 = textFieldColorsColors;
                paddingValues3 = paddingValues2;
                function27 = function2RememberComposableLambda;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i31111111112) {
                        OutlinedTextFieldDefaults.this.DecorationBox(str, function2, z, z2, visualTransformation, interactionSource, z5, function20, function21, function22, function23, function24, function25, function26, textFieldColors2, paddingValues3, function27, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                    }
                });
            }
        }
        i4 |= CpioConstants.C_ISBLK;
        if ((i3 & 32) != 0) {
            i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            if (composerStartRestartGroup.changed(interactionSource)) {
                i7 = 131072;
            } else {
                i7 = 65536;
            }
            i4 |= i7;
        }
        i8 = i3 & 64;
        if (i8 != 0) {
            i4 |= 1572864;
        } else if ((i & 1572864) == 0) {
            if (composerStartRestartGroup.changed(z3)) {
                i9 = 1048576;
            } else {
                i9 = 524288;
            }
            i4 |= i9;
        }
        i10 = i3 & 128;
        if (i10 != 0) {
            i4 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerStartRestartGroup.changedInstance(function3)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i4 |= i11;
        }
        i12 = i3 & 256;
        if (i12 != 0) {
            i4 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerStartRestartGroup.changedInstance(function4)) {
                i13 = 67108864;
            } else {
                i13 = 33554432;
            }
            i4 |= i13;
        }
        i14 = i3 & 512;
        if (i14 != 0) {
            i4 |= LZMA2Options.DICT_SIZE_MAX;
        } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
            if (composerStartRestartGroup.changedInstance(function5)) {
                i15 = 536870912;
            } else {
                i15 = 268435456;
            }
            i4 |= i15;
        }
        i16 = i3 & 1024;
        if (i16 != 0) {
            i17 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (composerStartRestartGroup.changedInstance(function6)) {
                i18 = 4;
            } else {
                i18 = 2;
            }
            i17 = i2 | i18;
        } else {
            i17 = i2;
        }
        i19 = i3 & 2048;
        if (i19 != 0) {
            i17 |= 48;
        } else if ((i2 & 48) == 0) {
            if (composerStartRestartGroup.changedInstance(function7)) {
                i20 = 32;
            } else {
                i20 = 16;
            }
            i17 |= i20;
        }
        i21 = i17;
        i22 = i3 & 4096;
        if (i22 != 0) {
            if ((i2 & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(function8)) {
                    i23 = 256;
                } else {
                    i23 = 128;
                }
                i21 |= i23;
            }
            i24 = i3 & 8192;
            if (i24 != 0) {
                if ((i2 & 3072) == 0) {
                    i21 |= composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024;
                }
                if ((i2 & CpioConstants.C_ISBLK) != 0) {
                    if ((i3 & 16384) == 0) {
                        i5 = 16384;
                    }
                    i21 |= i5;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i28 = 65536;
                    } else {
                        i28 = 65536;
                    }
                    i21 |= i28;
                }
                i25 = i3 & 65536;
                if (i25 != 0) {
                    i21 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i26 = 1048576;
                    } else {
                        i26 = 524288;
                    }
                    i21 |= i26;
                }
                if ((i3 & 131072) != 0) {
                    i21 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i27 = 8388608;
                    } else {
                        i27 = 4194304;
                    }
                    i21 |= i27;
                }
                if ((i4 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i12 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i14 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i16 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i19 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i22 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i24 == 0) {
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                            i21 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i21 &= -458753;
                        } else {
                            paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i25 != 0) {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i21112) {
                                    ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                    if ((i21112 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1448570018, i21112, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54);
                            z4 = z4;
                        } else {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = function10;
                        }
                        paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                    } else {
                        if (i8 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i12 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i14 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i16 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i19 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i22 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i24 == 0) {
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                            i21 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i21 &= -458753;
                        } else {
                            paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i25 != 0) {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i21112) {
                                    ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                    if ((i21112 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1448570018, i21112, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54);
                            z4 = z4;
                        } else {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = function10;
                        }
                        paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i21112 = i4;
                    int i31111111112 = i21112 << 3;
                    int i31111111113 = i21112 >> 3;
                    int i31111111114 = i21112 >> 9;
                    int i31111111115 = i21 << 21;
                    composer2 = composerStartRestartGroup;
                    TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i31111111112 & 896) | (i31111111112 & 112) | 6 | (i31111111113 & 7168) | (57344 & i31111111114) | (458752 & i31111111114) | (3670016 & i31111111114) | (29360128 & i31111111115) | (234881024 & i31111111115) | (i31111111115 & 1879048192), ((i21 >> 9) & 14) | ((i21112 >> 6) & 112) | (i21112 & 896) | (i31111111114 & 7168) | (57344 & i31111111113) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z5 = z4;
                    function20 = function11;
                    function21 = function12;
                    function22 = function18;
                    function23 = function19;
                    function24 = function15;
                    function25 = function16;
                    function26 = function17;
                    textFieldColors2 = textFieldColorsColors;
                    paddingValues3 = paddingValues2;
                    function27 = function2RememberComposableLambda;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i12 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i14 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i16 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i19 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i22 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i24 == 0) {
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                            i21 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i21 &= -458753;
                        } else {
                            paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i25 != 0) {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i21113) {
                                    ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                    if ((i21113 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1448570018, i21113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54);
                            z4 = z4;
                        } else {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = function10;
                        }
                        paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                    } else {
                        if (i8 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i12 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i14 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i16 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i19 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i22 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i24 == 0) {
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                            i21 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i21 &= -458753;
                        } else {
                            paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i25 != 0) {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i21113) {
                                    ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                    if ((i21113 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1448570018, i21113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54);
                            z4 = z4;
                        } else {
                            function18 = function13;
                            function19 = function14;
                            function2RememberComposableLambda = function10;
                        }
                        paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i21113 = i4;
                    int i31111111116 = i21113 << 3;
                    int i31111111117 = i21113 >> 3;
                    int i31111111118 = i21113 >> 9;
                    int i31111111119 = i21 << 21;
                    composer2 = composerStartRestartGroup;
                    TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i31111111116 & 896) | (i31111111116 & 112) | 6 | (i31111111117 & 7168) | (57344 & i31111111118) | (458752 & i31111111118) | (3670016 & i31111111118) | (29360128 & i31111111119) | (234881024 & i31111111119) | (i31111111119 & 1879048192), ((i21 >> 9) & 14) | ((i21113 >> 6) & 112) | (i21113 & 896) | (i31111111118 & 7168) | (57344 & i31111111117) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z5 = z4;
                    function20 = function11;
                    function21 = function12;
                    function22 = function18;
                    function23 = function19;
                    function24 = function15;
                    function25 = function16;
                    function26 = function17;
                    textFieldColors2 = textFieldColorsColors;
                    paddingValues3 = paddingValues2;
                    function27 = function2RememberComposableLambda;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i311111111110) {
                            OutlinedTextFieldDefaults.this.DecorationBox(str, function2, z, z2, visualTransformation, interactionSource, z5, function20, function21, function22, function23, function24, function25, function26, textFieldColors2, paddingValues3, function27, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                        }
                    });
                }
            }
            i21 |= 3072;
            if ((i2 & CpioConstants.C_ISBLK) != 0) {
                if ((i3 & 16384) == 0) {
                    i5 = 16384;
                }
                i21 |= i5;
            }
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                if ((i3 & 32768) == 0) {
                    i28 = 65536;
                } else {
                    i28 = 65536;
                }
                i21 |= i28;
            }
            i25 = i3 & 65536;
            if (i25 != 0) {
                i21 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function10)) {
                    i26 = 1048576;
                } else {
                    i26 = 524288;
                }
                i21 |= i26;
            }
            if ((i3 & 131072) != 0) {
                i21 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i27 = 8388608;
                } else {
                    i27 = 4194304;
                }
                i21 |= i27;
            }
            if ((i4 & 306783379) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i12 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i14 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i16 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i19 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i22 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i24 == 0) {
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                        i21 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i21 &= -458753;
                    } else {
                        paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i25 != 0) {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i21114) {
                                ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                if ((i21114 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1448570018, i21114, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54);
                        z4 = z4;
                    } else {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = function10;
                    }
                    paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                } else {
                    if (i8 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i12 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i14 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i16 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i19 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i22 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i24 == 0) {
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                        i21 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i21 &= -458753;
                    } else {
                        paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i25 != 0) {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i21114) {
                                ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                if ((i21114 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1448570018, i21114, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54);
                        z4 = z4;
                    } else {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = function10;
                    }
                    paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                }
                int i21114 = i4;
                int i311111111110 = i21114 << 3;
                int i311111111111 = i21114 >> 3;
                int i311111111112 = i21114 >> 9;
                int i311111111113 = i21 << 21;
                composer2 = composerStartRestartGroup;
                TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i311111111110 & 896) | (i311111111110 & 112) | 6 | (i311111111111 & 7168) | (57344 & i311111111112) | (458752 & i311111111112) | (3670016 & i311111111112) | (29360128 & i311111111113) | (234881024 & i311111111113) | (i311111111113 & 1879048192), ((i21 >> 9) & 14) | ((i21114 >> 6) & 112) | (i21114 & 896) | (i311111111112 & 7168) | (57344 & i311111111111) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z5 = z4;
                function20 = function11;
                function21 = function12;
                function22 = function18;
                function23 = function19;
                function24 = function15;
                function25 = function16;
                function26 = function17;
                textFieldColors2 = textFieldColorsColors;
                paddingValues3 = paddingValues2;
                function27 = function2RememberComposableLambda;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i12 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i14 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i16 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i19 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i22 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i24 == 0) {
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                        i21 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i21 &= -458753;
                    } else {
                        paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i25 != 0) {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i21115) {
                                ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                if ((i21115 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1448570018, i21115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54);
                        z4 = z4;
                    } else {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = function10;
                    }
                    paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                } else {
                    if (i8 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i12 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i14 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i16 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i19 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i22 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i24 == 0) {
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                        i21 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i21 &= -458753;
                    } else {
                        paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i25 != 0) {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i21115) {
                                ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                if ((i21115 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1448570018, i21115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54);
                        z4 = z4;
                    } else {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = function10;
                    }
                    paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                }
                int i21115 = i4;
                int i311111111114 = i21115 << 3;
                int i311111111115 = i21115 >> 3;
                int i311111111116 = i21115 >> 9;
                int i311111111117 = i21 << 21;
                composer2 = composerStartRestartGroup;
                TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i311111111114 & 896) | (i311111111114 & 112) | 6 | (i311111111115 & 7168) | (57344 & i311111111116) | (458752 & i311111111116) | (3670016 & i311111111116) | (29360128 & i311111111117) | (234881024 & i311111111117) | (i311111111117 & 1879048192), ((i21 >> 9) & 14) | ((i21115 >> 6) & 112) | (i21115 & 896) | (i311111111116 & 7168) | (57344 & i311111111115) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z5 = z4;
                function20 = function11;
                function21 = function12;
                function22 = function18;
                function23 = function19;
                function24 = function15;
                function25 = function16;
                function26 = function17;
                textFieldColors2 = textFieldColorsColors;
                paddingValues3 = paddingValues2;
                function27 = function2RememberComposableLambda;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i311111111118) {
                        OutlinedTextFieldDefaults.this.DecorationBox(str, function2, z, z2, visualTransformation, interactionSource, z5, function20, function21, function22, function23, function24, function25, function26, textFieldColors2, paddingValues3, function27, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                    }
                });
            }
        }
        i21 |= 384;
        i24 = i3 & 8192;
        if (i24 != 0) {
            if ((i2 & 3072) == 0) {
                i21 |= composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024;
            }
            if ((i2 & CpioConstants.C_ISBLK) != 0) {
                if ((i3 & 16384) == 0) {
                    i5 = 16384;
                }
                i21 |= i5;
            }
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                if ((i3 & 32768) == 0) {
                    i28 = 65536;
                } else {
                    i28 = 65536;
                }
                i21 |= i28;
            }
            i25 = i3 & 65536;
            if (i25 != 0) {
                i21 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function10)) {
                    i26 = 1048576;
                } else {
                    i26 = 524288;
                }
                i21 |= i26;
            }
            if ((i3 & 131072) != 0) {
                i21 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i27 = 8388608;
                } else {
                    i27 = 4194304;
                }
                i21 |= i27;
            }
            if ((i4 & 306783379) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i12 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i14 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i16 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i19 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i22 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i24 == 0) {
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                        i21 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i21 &= -458753;
                    } else {
                        paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i25 != 0) {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i21116) {
                                ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                if ((i21116 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1448570018, i21116, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54);
                        z4 = z4;
                    } else {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = function10;
                    }
                    paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                } else {
                    if (i8 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i12 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i14 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i16 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i19 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i22 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i24 == 0) {
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                        i21 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i21 &= -458753;
                    } else {
                        paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i25 != 0) {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i21116) {
                                ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                if ((i21116 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1448570018, i21116, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54);
                        z4 = z4;
                    } else {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = function10;
                    }
                    paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                }
                int i21116 = i4;
                int i311111111118 = i21116 << 3;
                int i311111111119 = i21116 >> 3;
                int i3111111111110 = i21116 >> 9;
                int i3111111111111 = i21 << 21;
                composer2 = composerStartRestartGroup;
                TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i311111111118 & 896) | (i311111111118 & 112) | 6 | (i311111111119 & 7168) | (57344 & i3111111111110) | (458752 & i3111111111110) | (3670016 & i3111111111110) | (29360128 & i3111111111111) | (234881024 & i3111111111111) | (i3111111111111 & 1879048192), ((i21 >> 9) & 14) | ((i21116 >> 6) & 112) | (i21116 & 896) | (i3111111111110 & 7168) | (57344 & i311111111119) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z5 = z4;
                function20 = function11;
                function21 = function12;
                function22 = function18;
                function23 = function19;
                function24 = function15;
                function25 = function16;
                function26 = function17;
                textFieldColors2 = textFieldColorsColors;
                paddingValues3 = paddingValues2;
                function27 = function2RememberComposableLambda;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i12 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i14 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i16 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i19 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i22 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i24 == 0) {
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                        i21 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i21 &= -458753;
                    } else {
                        paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i25 != 0) {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i21117) {
                                ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                if ((i21117 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1448570018, i21117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54);
                        z4 = z4;
                    } else {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = function10;
                    }
                    paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                } else {
                    if (i8 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i12 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i14 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i16 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i19 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i22 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i24 == 0) {
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                        i21 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i21 &= -458753;
                    } else {
                        paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i25 != 0) {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i21117) {
                                ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                                if ((i21117 & 3) != 2 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1448570018, i21117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54);
                        z4 = z4;
                    } else {
                        function18 = function13;
                        function19 = function14;
                        function2RememberComposableLambda = function10;
                    }
                    paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                }
                int i21117 = i4;
                int i3111111111112 = i21117 << 3;
                int i3111111111113 = i21117 >> 3;
                int i3111111111114 = i21117 >> 9;
                int i3111111111115 = i21 << 21;
                composer2 = composerStartRestartGroup;
                TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i3111111111112 & 896) | (i3111111111112 & 112) | 6 | (i3111111111113 & 7168) | (57344 & i3111111111114) | (458752 & i3111111111114) | (3670016 & i3111111111114) | (29360128 & i3111111111115) | (234881024 & i3111111111115) | (i3111111111115 & 1879048192), ((i21 >> 9) & 14) | ((i21117 >> 6) & 112) | (i21117 & 896) | (i3111111111114 & 7168) | (57344 & i3111111111113) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z5 = z4;
                function20 = function11;
                function21 = function12;
                function22 = function18;
                function23 = function19;
                function24 = function15;
                function25 = function16;
                function26 = function17;
                textFieldColors2 = textFieldColorsColors;
                paddingValues3 = paddingValues2;
                function27 = function2RememberComposableLambda;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i3111111111116) {
                        OutlinedTextFieldDefaults.this.DecorationBox(str, function2, z, z2, visualTransformation, interactionSource, z5, function20, function21, function22, function23, function24, function25, function26, textFieldColors2, paddingValues3, function27, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                    }
                });
            }
        }
        i21 |= 3072;
        if ((i2 & CpioConstants.C_ISBLK) != 0) {
            if ((i3 & 16384) == 0) {
                i5 = 16384;
            }
            i21 |= i5;
        }
        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
            if ((i3 & 32768) == 0) {
                i28 = 65536;
            } else {
                i28 = 65536;
            }
            i21 |= i28;
        }
        i25 = i3 & 65536;
        if (i25 != 0) {
            i21 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            if (composerStartRestartGroup.changedInstance(function10)) {
                i26 = 1048576;
            } else {
                i26 = 524288;
            }
            i21 |= i26;
        }
        if ((i3 & 131072) != 0) {
            i21 |= 12582912;
        } else if ((i2 & 12582912) == 0) {
            if (composerStartRestartGroup.changed(this)) {
                i27 = 8388608;
            } else {
                i27 = 4194304;
            }
            i21 |= i27;
        }
        if ((i4 & 306783379) == 306783378) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    z4 = false;
                } else {
                    z4 = z3;
                }
                if (i10 != 0) {
                    function11 = null;
                } else {
                    function11 = function3;
                }
                if (i12 != 0) {
                    function12 = null;
                } else {
                    function12 = function4;
                }
                if (i14 != 0) {
                    function13 = null;
                } else {
                    function13 = function5;
                }
                if (i16 != 0) {
                    function14 = null;
                } else {
                    function14 = function6;
                }
                if (i19 != 0) {
                    function15 = null;
                } else {
                    function15 = function7;
                }
                if (i22 != 0) {
                    function16 = null;
                } else {
                    function16 = function8;
                }
                if (i24 == 0) {
                }
                if ((i3 & 16384) != 0) {
                    textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                    i21 &= -57345;
                } else {
                    textFieldColorsColors = textFieldColors;
                }
                if ((i3 & 32768) != 0) {
                    paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i21 &= -458753;
                } else {
                    paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                }
                if (i25 != 0) {
                    function18 = function13;
                    function19 = function14;
                    function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i21118) {
                            ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                            if ((i21118 & 3) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1448570018, i21118, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                }
                                OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54);
                    z4 = z4;
                } else {
                    function18 = function13;
                    function19 = function14;
                    function2RememberComposableLambda = function10;
                }
                paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
            } else {
                if (i8 != 0) {
                    z4 = false;
                } else {
                    z4 = z3;
                }
                if (i10 != 0) {
                    function11 = null;
                } else {
                    function11 = function3;
                }
                if (i12 != 0) {
                    function12 = null;
                } else {
                    function12 = function4;
                }
                if (i14 != 0) {
                    function13 = null;
                } else {
                    function13 = function5;
                }
                if (i16 != 0) {
                    function14 = null;
                } else {
                    function14 = function6;
                }
                if (i19 != 0) {
                    function15 = null;
                } else {
                    function15 = function7;
                }
                if (i22 != 0) {
                    function16 = null;
                } else {
                    function16 = function8;
                }
                if (i24 == 0) {
                }
                if ((i3 & 16384) != 0) {
                    textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                    i21 &= -57345;
                } else {
                    textFieldColorsColors = textFieldColors;
                }
                if ((i3 & 32768) != 0) {
                    paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i21 &= -458753;
                } else {
                    paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                }
                if (i25 != 0) {
                    function18 = function13;
                    function19 = function14;
                    function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i21118) {
                            ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                            if ((i21118 & 3) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1448570018, i21118, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                }
                                OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54);
                    z4 = z4;
                } else {
                    function18 = function13;
                    function19 = function14;
                    function2RememberComposableLambda = function10;
                }
                paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
            }
            int i21118 = i4;
            int i3111111111116 = i21118 << 3;
            int i3111111111117 = i21118 >> 3;
            int i3111111111118 = i21118 >> 9;
            int i3111111111119 = i21 << 21;
            composer2 = composerStartRestartGroup;
            TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i3111111111116 & 896) | (i3111111111116 & 112) | 6 | (i3111111111117 & 7168) | (57344 & i3111111111118) | (458752 & i3111111111118) | (3670016 & i3111111111118) | (29360128 & i3111111111119) | (234881024 & i3111111111119) | (i3111111111119 & 1879048192), ((i21 >> 9) & 14) | ((i21118 >> 6) & 112) | (i21118 & 896) | (i3111111111118 & 7168) | (57344 & i3111111111117) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z5 = z4;
            function20 = function11;
            function21 = function12;
            function22 = function18;
            function23 = function19;
            function24 = function15;
            function25 = function16;
            function26 = function17;
            textFieldColors2 = textFieldColorsColors;
            paddingValues3 = paddingValues2;
            function27 = function2RememberComposableLambda;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    z4 = false;
                } else {
                    z4 = z3;
                }
                if (i10 != 0) {
                    function11 = null;
                } else {
                    function11 = function3;
                }
                if (i12 != 0) {
                    function12 = null;
                } else {
                    function12 = function4;
                }
                if (i14 != 0) {
                    function13 = null;
                } else {
                    function13 = function5;
                }
                if (i16 != 0) {
                    function14 = null;
                } else {
                    function14 = function6;
                }
                if (i19 != 0) {
                    function15 = null;
                } else {
                    function15 = function7;
                }
                if (i22 != 0) {
                    function16 = null;
                } else {
                    function16 = function8;
                }
                if (i24 == 0) {
                }
                if ((i3 & 16384) != 0) {
                    textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                    i21 &= -57345;
                } else {
                    textFieldColorsColors = textFieldColors;
                }
                if ((i3 & 32768) != 0) {
                    paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i21 &= -458753;
                } else {
                    paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                }
                if (i25 != 0) {
                    function18 = function13;
                    function19 = function14;
                    function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i21119) {
                            ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                            if ((i21119 & 3) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1448570018, i21119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                }
                                OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54);
                    z4 = z4;
                } else {
                    function18 = function13;
                    function19 = function14;
                    function2RememberComposableLambda = function10;
                }
                paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
            } else {
                if (i8 != 0) {
                    z4 = false;
                } else {
                    z4 = z3;
                }
                if (i10 != 0) {
                    function11 = null;
                } else {
                    function11 = function3;
                }
                if (i12 != 0) {
                    function12 = null;
                } else {
                    function12 = function4;
                }
                if (i14 != 0) {
                    function13 = null;
                } else {
                    function13 = function5;
                }
                if (i16 != 0) {
                    function14 = null;
                } else {
                    function14 = function6;
                }
                if (i19 != 0) {
                    function15 = null;
                } else {
                    function15 = function7;
                }
                if (i22 != 0) {
                    function16 = null;
                } else {
                    function16 = function8;
                }
                if (i24 == 0) {
                }
                if ((i3 & 16384) != 0) {
                    textFieldColorsColors = colors(composerStartRestartGroup, (i21 >> 21) & 14);
                    i21 &= -57345;
                } else {
                    textFieldColorsColors = textFieldColors;
                }
                if ((i3 & 32768) != 0) {
                    paddingValuesM2022contentPaddinga9UjIt4$default = m2022contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i21 &= -458753;
                } else {
                    paddingValuesM2022contentPaddinga9UjIt4$default = paddingValues;
                }
                if (i25 != 0) {
                    function18 = function13;
                    function19 = function14;
                    function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i21119) {
                            ComposerKt.sourceInformation(composer3, "C879@44918L5,873@44688L384:TextFieldDefaults.kt#uh7d8r");
                            if ((i21119 & 3) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1448570018, i21119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                }
                                OutlinedTextFieldDefaults.INSTANCE.m2023Container4EFweAY(z, z4, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2027getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2030getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54);
                    z4 = z4;
                } else {
                    function18 = function13;
                    function19 = function14;
                    function2RememberComposableLambda = function10;
                }
                paddingValues2 = paddingValuesM2022contentPaddinga9UjIt4$default;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-350442135, i4, i21, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
            }
            int i21119 = i4;
            int i31111111111110 = i21119 << 3;
            int i31111111111111 = i21119 >> 3;
            int i31111111111112 = i21119 >> 9;
            int i31111111111113 = i21 << 21;
            composer2 = composerStartRestartGroup;
            TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z2, z, z4, interactionSource, paddingValues2, textFieldColorsColors, function2RememberComposableLambda, composer2, (i31111111111110 & 896) | (i31111111111110 & 112) | 6 | (i31111111111111 & 7168) | (57344 & i31111111111112) | (458752 & i31111111111112) | (3670016 & i31111111111112) | (29360128 & i31111111111113) | (234881024 & i31111111111113) | (i31111111111113 & 1879048192), ((i21 >> 9) & 14) | ((i21119 >> 6) & 112) | (i21119 & 896) | (i31111111111112 & 7168) | (57344 & i31111111111111) | (458752 & i21) | ((i21 << 6) & 3670016) | ((i21 << 3) & 29360128), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z5 = z4;
            function20 = function11;
            function21 = function12;
            function22 = function18;
            function23 = function19;
            function24 = function15;
            function25 = function16;
            function26 = function17;
            textFieldColors2 = textFieldColorsColors;
            paddingValues3 = paddingValues2;
            function27 = function2RememberComposableLambda;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i31111111111114) {
                    OutlinedTextFieldDefaults.this.DecorationBox(str, function2, z, z2, visualTransformation, interactionSource, z5, function20, function21, function22, function23, function24, function25, function26, textFieldColors2, paddingValues3, function27, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                }
            });
        }
    }

    /* JADX INFO: renamed from: contentPadding-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m2022contentPaddinga9UjIt4$default(OutlinedTextFieldDefaults outlinedTextFieldDefaults, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i & 2) != 0) {
            f2 = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i & 4) != 0) {
            f3 = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i & 8) != 0) {
            f4 = TextFieldImplKt.getTextFieldPadding();
        }
        return outlinedTextFieldDefaults.m2026contentPaddinga9UjIt4(f, f2, f3, f4);
    }

    /* JADX INFO: renamed from: contentPadding-a9UjIt4, reason: not valid java name */
    public final PaddingValues m2026contentPaddinga9UjIt4(float start, float top, float end, float bottom) {
        return PaddingKt.m679PaddingValuesa9UjIt4(start, top, end, bottom);
    }

    public final TextFieldColors colors(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, -471651810, "C(colors)921@46417L11,921@46429L30:TextFieldDefaults.kt#uh7d8r");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-471651810, i, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.colors (TextFieldDefaults.kt:921)");
        }
        TextFieldColors defaultOutlinedTextFieldColors = getDefaultOutlinedTextFieldColors(MaterialTheme.INSTANCE.getColorScheme(composer, 6), composer, (i << 3) & 112);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return defaultOutlinedTextFieldColors;
    }

    /* JADX INFO: renamed from: colors-0hiis_0, reason: not valid java name */
    public final TextFieldColors m2025colors0hiis_0(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, TextSelectionColors textSelectionColors, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, Composer composer, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        ComposerKt.sourceInformationMarkerStart(composer, 1767617725, "C(colors)P(30:c#ui.graphics.Color,41:c#ui.graphics.Color,9:c#ui.graphics.Color,20:c#ui.graphics.Color,23:c#ui.graphics.Color,34:c#ui.graphics.Color,2:c#ui.graphics.Color,12:c#ui.graphics.Color,0:c#ui.graphics.Color,13:c#ui.graphics.Color,32,22:c#ui.graphics.Color,33:c#ui.graphics.Color,1:c#ui.graphics.Color,11:c#ui.graphics.Color,25:c#ui.graphics.Color,36:c#ui.graphics.Color,4:c#ui.graphics.Color,15:c#ui.graphics.Color,31:c#ui.graphics.Color,42:c#ui.graphics.Color,10:c#ui.graphics.Color,21:c#ui.graphics.Color,24:c#ui.graphics.Color,35:c#ui.graphics.Color,3:c#ui.graphics.Color,14:c#ui.graphics.Color,26:c#ui.graphics.Color,37:c#ui.graphics.Color,5:c#ui.graphics.Color,16:c#ui.graphics.Color,29:c#ui.graphics.Color,40:c#ui.graphics.Color,8:c#ui.graphics.Color,19:c#ui.graphics.Color,27:c#ui.graphics.Color,38:c#ui.graphics.Color,6:c#ui.graphics.Color,17:c#ui.graphics.Color,28:c#ui.graphics.Color,39:c#ui.graphics.Color,7:c#ui.graphics.Color,18:c#ui.graphics.Color)1023@53240L11,1023@53252L30:TextFieldDefaults.kt#uh7d8r");
        long jM3878getUnspecified0d7_KjU = (i6 & 1) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j;
        long jM3878getUnspecified0d7_KjU2 = (i6 & 2) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j2;
        long jM3878getUnspecified0d7_KjU3 = (i6 & 4) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j3;
        long jM3878getUnspecified0d7_KjU4 = (i6 & 8) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j4;
        long jM3878getUnspecified0d7_KjU5 = (i6 & 16) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j5;
        long jM3878getUnspecified0d7_KjU6 = (i6 & 32) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j6;
        long jM3878getUnspecified0d7_KjU7 = (i6 & 64) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j7;
        long jM3878getUnspecified0d7_KjU8 = (i6 & 128) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j8;
        long jM3878getUnspecified0d7_KjU9 = (i6 & 256) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j9;
        long jM3878getUnspecified0d7_KjU10 = (i6 & 512) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j10;
        TextSelectionColors textSelectionColors2 = (i6 & 1024) != 0 ? null : textSelectionColors;
        long jM3878getUnspecified0d7_KjU11 = (i6 & 2048) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j11;
        long jM3878getUnspecified0d7_KjU12 = (i6 & 4096) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j12;
        long jM3878getUnspecified0d7_KjU13 = (i6 & 8192) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j13;
        long jM3878getUnspecified0d7_KjU14 = (i6 & 16384) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j14;
        long jM3878getUnspecified0d7_KjU15 = (32768 & i6) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j15;
        long jM3878getUnspecified0d7_KjU16 = (65536 & i6) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j16;
        long jM3878getUnspecified0d7_KjU17 = (131072 & i6) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j17;
        long jM3878getUnspecified0d7_KjU18 = (262144 & i6) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j18;
        long jM3878getUnspecified0d7_KjU19 = (524288 & i6) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j19;
        long jM3878getUnspecified0d7_KjU20 = (1048576 & i6) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j20;
        long jM3878getUnspecified0d7_KjU21 = (2097152 & i6) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j21;
        long jM3878getUnspecified0d7_KjU22 = (4194304 & i6) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j22;
        long jM3878getUnspecified0d7_KjU23 = (8388608 & i6) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j23;
        long jM3878getUnspecified0d7_KjU24 = (16777216 & i6) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j24;
        long jM3878getUnspecified0d7_KjU25 = (33554432 & i6) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j25;
        long jM3878getUnspecified0d7_KjU26 = (67108864 & i6) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j26;
        long jM3878getUnspecified0d7_KjU27 = (134217728 & i6) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j27;
        long jM3878getUnspecified0d7_KjU28 = (268435456 & i6) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j28;
        long jM3878getUnspecified0d7_KjU29 = (536870912 & i6) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j29;
        long jM3878getUnspecified0d7_KjU30 = (i6 & 1073741824) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j30;
        long jM3878getUnspecified0d7_KjU31 = (i7 & 1) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j31;
        long jM3878getUnspecified0d7_KjU32 = (i7 & 2) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j32;
        long jM3878getUnspecified0d7_KjU33 = (i7 & 4) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j33;
        long jM3878getUnspecified0d7_KjU34 = (i7 & 8) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j34;
        long jM3878getUnspecified0d7_KjU35 = (i7 & 16) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j35;
        long jM3878getUnspecified0d7_KjU36 = (i7 & 32) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j36;
        long jM3878getUnspecified0d7_KjU37 = (i7 & 64) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j37;
        long jM3878getUnspecified0d7_KjU38 = (i7 & 128) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j38;
        long jM3878getUnspecified0d7_KjU39 = (i7 & 256) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j39;
        long jM3878getUnspecified0d7_KjU40 = (i7 & 512) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j40;
        long jM3878getUnspecified0d7_KjU41 = (i7 & 1024) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j41;
        long jM3878getUnspecified0d7_KjU42 = (i7 & 2048) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j42;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1767617725, i, i2, "androidx.compose.material3.OutlinedTextFieldDefaults.colors (TextFieldDefaults.kt:1023)");
        }
        TextFieldColors textFieldColorsM2293copyejIjP34 = getDefaultOutlinedTextFieldColors(MaterialTheme.INSTANCE.getColorScheme(composer, 6), composer, (i5 >> 6) & 112).m2293copyejIjP34(jM3878getUnspecified0d7_KjU, jM3878getUnspecified0d7_KjU2, jM3878getUnspecified0d7_KjU3, jM3878getUnspecified0d7_KjU4, jM3878getUnspecified0d7_KjU5, jM3878getUnspecified0d7_KjU6, jM3878getUnspecified0d7_KjU7, jM3878getUnspecified0d7_KjU8, jM3878getUnspecified0d7_KjU9, jM3878getUnspecified0d7_KjU10, textSelectionColors2, jM3878getUnspecified0d7_KjU11, jM3878getUnspecified0d7_KjU12, jM3878getUnspecified0d7_KjU13, jM3878getUnspecified0d7_KjU14, jM3878getUnspecified0d7_KjU15, jM3878getUnspecified0d7_KjU16, jM3878getUnspecified0d7_KjU17, jM3878getUnspecified0d7_KjU18, jM3878getUnspecified0d7_KjU19, jM3878getUnspecified0d7_KjU20, jM3878getUnspecified0d7_KjU21, jM3878getUnspecified0d7_KjU22, jM3878getUnspecified0d7_KjU23, jM3878getUnspecified0d7_KjU24, jM3878getUnspecified0d7_KjU25, jM3878getUnspecified0d7_KjU26, jM3878getUnspecified0d7_KjU27, jM3878getUnspecified0d7_KjU28, jM3878getUnspecified0d7_KjU29, jM3878getUnspecified0d7_KjU30, jM3878getUnspecified0d7_KjU31, jM3878getUnspecified0d7_KjU32, jM3878getUnspecified0d7_KjU33, jM3878getUnspecified0d7_KjU34, jM3878getUnspecified0d7_KjU35, jM3878getUnspecified0d7_KjU36, jM3878getUnspecified0d7_KjU37, jM3878getUnspecified0d7_KjU38, jM3878getUnspecified0d7_KjU39, jM3878getUnspecified0d7_KjU40, jM3878getUnspecified0d7_KjU41, jM3878getUnspecified0d7_KjU42);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return textFieldColorsM2293copyejIjP34;
    }

    public final TextFieldColors getDefaultOutlinedTextFieldColors(ColorScheme colorScheme, Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, -292363577, "C:TextFieldDefaults.kt#uh7d8r");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-292363577, i, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.<get-defaultOutlinedTextFieldColors> (TextFieldDefaults.kt:1071)");
        }
        TextFieldColors defaultOutlinedTextFieldColorsCached = colorScheme.getDefaultOutlinedTextFieldColorsCached();
        composer.startReplaceGroup(1540400102);
        ComposerKt.sourceInformation(composer, "*1086@57012L7");
        if (defaultOutlinedTextFieldColorsCached == null) {
            long jFromToken = ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getFocusInputColor());
            long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getInputColor());
            long jM3841copywmQWz5c$default = Color.m3841copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getDisabledInputColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null);
            long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getErrorInputColor());
            long jM3877getTransparent0d7_KjU = Color.INSTANCE.m3877getTransparent0d7_KjU();
            long jM3877getTransparent0d7_KjU2 = Color.INSTANCE.m3877getTransparent0d7_KjU();
            long jM3877getTransparent0d7_KjU3 = Color.INSTANCE.m3877getTransparent0d7_KjU();
            long jM3877getTransparent0d7_KjU4 = Color.INSTANCE.m3877getTransparent0d7_KjU();
            long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getCaretColor());
            long jFromToken5 = ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getErrorFocusCaretColor());
            ProvidableCompositionLocal<TextSelectionColors> localTextSelectionColors = TextSelectionColorsKt.getLocalTextSelectionColors();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localTextSelectionColors);
            ComposerKt.sourceInformationMarkerEnd(composer);
            defaultOutlinedTextFieldColorsCached = new TextFieldColors(jFromToken, jFromToken2, jM3841copywmQWz5c$default, jFromToken3, jM3877getTransparent0d7_KjU, jM3877getTransparent0d7_KjU2, jM3877getTransparent0d7_KjU3, jM3877getTransparent0d7_KjU4, jFromToken4, jFromToken5, (TextSelectionColors) objConsume, ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getFocusOutlineColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getOutlineColor()), Color.m3841copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getDisabledOutlineColor()), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getErrorOutlineColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getFocusLeadingIconColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getLeadingIconColor()), Color.m3841copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getDisabledLeadingIconColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getErrorLeadingIconColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getFocusTrailingIconColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getTrailingIconColor()), Color.m3841copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getDisabledTrailingIconColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getErrorTrailingIconColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getFocusLabelColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getLabelColor()), Color.m3841copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getDisabledLabelColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getErrorLabelColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getInputPlaceholderColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getInputPlaceholderColor()), Color.m3841copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getDisabledInputColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getInputPlaceholderColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getFocusSupportingColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getSupportingColor()), Color.m3841copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getDisabledSupportingColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getErrorSupportingColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getInputPrefixColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getInputPrefixColor()), Color.m3841copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getInputPrefixColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getInputPrefixColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getInputSuffixColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getInputSuffixColor()), Color.m3841copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getInputSuffixColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getInputSuffixColor()), null);
            colorScheme.setDefaultOutlinedTextFieldColorsCached$material3_release(defaultOutlinedTextFieldColorsCached);
        }
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return defaultOutlinedTextFieldColorsCached;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Renamed to OutlinedTextFieldDefaults.Container", replaceWith = @ReplaceWith(expression = "Container(\n    enabled = enabled,\n    isError = isError,\n    interactionSource = interactionSource,\n    colors = colors,\n    shape = shape,\n    focusedBorderThickness = focusedBorderThickness,\n    unfocusedBorderThickness = unfocusedBorderThickness,\n)", imports = {}))
    /* JADX INFO: renamed from: ContainerBox-nbWgWpA, reason: not valid java name */
    public final void m2024ContainerBoxnbWgWpA(final boolean z, final boolean z2, final InteractionSource interactionSource, TextFieldColors textFieldColors, Shape shape, float f, float f2, Composer composer, final int i, final int i2) {
        int i3;
        TextFieldColors textFieldColorsColors;
        Shape shape2;
        float f3;
        float f4;
        final TextFieldColors textFieldColors2;
        final Shape shape3;
        final float f5;
        final float f6;
        Composer composerStartRestartGroup = composer.startRestartGroup(1461761386);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ContainerBox)P(1,4,3!1,5,2:c#ui.unit.Dp,6:c#ui.unit.Dp)1174@62656L8,1175@62715L5,1179@62864L348:TextFieldDefaults.kt#uh7d8r");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(interactionSource) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                textFieldColorsColors = textFieldColors;
                int i4 = composerStartRestartGroup.changed(textFieldColorsColors) ? 2048 : 1024;
                i3 |= i4;
            } else {
                textFieldColorsColors = textFieldColors;
            }
            i3 |= i4;
        } else {
            textFieldColorsColors = textFieldColors;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            if ((i2 & 16) == 0) {
                shape2 = shape;
                int i5 = composerStartRestartGroup.changed(shape2) ? 16384 : 8192;
                i3 |= i5;
            } else {
                shape2 = shape;
            }
            i3 |= i5;
        } else {
            shape2 = shape;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                f3 = f;
                int i6 = composerStartRestartGroup.changed(f3) ? 131072 : 65536;
                i3 |= i6;
            } else {
                f3 = f;
            }
            i3 |= i6;
        } else {
            f3 = f;
        }
        if ((1572864 & i) == 0) {
            if ((i2 & 64) == 0) {
                f4 = f2;
                int i7 = composerStartRestartGroup.changed(f4) ? 1048576 : 524288;
                i3 |= i7;
            } else {
                f4 = f2;
            }
            i3 |= i7;
        } else {
            f4 = f2;
        }
        if ((i2 & 128) != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            i3 |= composerStartRestartGroup.changed(this) ? 8388608 : 4194304;
        }
        if ((4793491 & i3) == 4793490 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            shape3 = shape2;
            f5 = f3;
            f6 = f4;
            textFieldColors2 = textFieldColorsColors;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 8) != 0) {
                    textFieldColorsColors = colors(composerStartRestartGroup, (i3 >> 21) & 14);
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    shape2 = INSTANCE.getShape(composerStartRestartGroup, 6);
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    f3 = FocusedBorderThickness;
                    i3 &= -458753;
                }
                if ((i2 & 64) != 0) {
                    f4 = UnfocusedBorderThickness;
                    i3 &= -3670017;
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    i3 &= -458753;
                }
                if ((i2 & 64) != 0) {
                    i3 &= -3670017;
                }
            }
            TextFieldColors textFieldColors3 = textFieldColorsColors;
            Shape shape4 = shape2;
            float f7 = f3;
            float f8 = f4;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1461761386, i3, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.ContainerBox (TextFieldDefaults.kt:1179)");
            }
            int i8 = (i3 & 14) | 3072 | (i3 & 112) | (i3 & 896);
            int i9 = i3 << 3;
            m2023Container4EFweAY(z, z2, interactionSource, Modifier.INSTANCE, textFieldColors3, shape4, f7, f8, composerStartRestartGroup, i8 | (57344 & i9) | (458752 & i9) | (3670016 & i9) | (29360128 & i9) | (i9 & 234881024), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            textFieldColors2 = textFieldColors3;
            shape3 = shape4;
            f5 = f7;
            f6 = f8;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$ContainerBox$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i10) {
                    this.$tmp0_rcvr.m2024ContainerBoxnbWgWpA(z, z2, interactionSource, textFieldColors2, shape3, f5, f6, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }
}
