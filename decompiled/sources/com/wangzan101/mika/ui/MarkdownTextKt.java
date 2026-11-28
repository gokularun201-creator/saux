package com.wangzan101.mika.ui;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.text.selection.SelectionContainerKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.UriHandler;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextMeasurer;
import androidx.compose.ui.text.TextMeasurerHelperKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: MarkdownText.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000v\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a;\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u0002H\u0007¢\u0006\u0002\u0010\u0014\u001aH\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\u001d\u0010\u0016\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0004\u0012\u00020\u000b0\u0017¢\u0006\u0002\b\u001aH\u0001¢\u0006\u0002\u0010\u001b\u001aA\u0010\u001c\u001a\u00020\u000b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u001fH\u0001¢\u0006\u0002\u0010!\u001a\u001d\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u000fH\u0001¢\u0006\u0002\u0010$\u001a\u0016\u0010%\u001a\u00020&*\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0004H\u0002\u001a\u0010\u0010)\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u001fH\u0002\u001a&\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u00182\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\u001f2\u0006\u00102\u001a\u00020\u001fH\u0000\u001a'\u00103\u001a\u00020\u000b2\u0006\u00100\u001a\u00020&2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0003¢\u0006\u0002\u00104\u001a%\u00105\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0003¢\u0006\u0002\u00106\u001a\u001d\u00107\u001a\u00020\u000b2\u0006\u00108\u001a\u0002092\u0006\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010:\u001a\u001d\u0010;\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020<2\u0006\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010=\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001c\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0006\"\u0018\u0010+\u001a\u00020\u0002*\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006>²\u0006\u0010\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u008a\u0084\u0002²\u0006\n\u0010@\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010A\u001a\u00020\u001fX\u008a\u008e\u0002"}, d2 = {"LocalReportStyle", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "", "LocalFindHighlight", "Lcom/wangzan101/mika/ui/FindHighlight;", "getLocalFindHighlight", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalMarkdownLook", "Lcom/wangzan101/mika/ui/MarkdownLook;", "getLocalMarkdownLook", "MarkdownText", "", "markdown", "", "style", "Landroidx/compose/ui/text/TextStyle;", "modifier", "Landroidx/compose/ui/Modifier;", "streaming", "reportStyle", "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/runtime/Composer;II)V", "MarkdownDocument", "content", "Lkotlin/Function1;", "", "Lcom/wangzan101/mika/ui/MdBlock;", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;ZZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "MarkdownBlocks", "blocks", "depth", "", "gap", "(Ljava/util/List;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/Modifier;IILandroidx/compose/runtime/Composer;II)V", "MarkdownBlock", "b", "(Lcom/wangzan101/mika/ui/MdBlock;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;I)V", "withFind", "Landroidx/compose/ui/text/AnnotatedString;", "", "find", "isCjkLetter", "cp", "justified", "getJustified", "(Landroidx/compose/ui/text/TextStyle;)Z", "cjkGapRanges", "Lkotlin/ranges/IntRange;", "text", RootControl.KEY_START, "end", "JustifiedText", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Block", "(Lcom/wangzan101/mika/ui/MdBlock;Landroidx/compose/ui/text/TextStyle;ILandroidx/compose/runtime/Composer;I)V", "TableBlock", "t", "Lcom/wangzan101/mika/ui/MdBlock$Table;", "(Lcom/wangzan101/mika/ui/MdBlock$Table;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;I)V", "CodeBlock", "Lcom/wangzan101/mika/ui/MdBlock$Code;", "(Lcom/wangzan101/mika/ui/MdBlock$Code;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;I)V", "app_release", "parsed", "widthPx", "copyVersion"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MarkdownTextKt {
    private static final ProvidableCompositionLocal<Boolean> LocalReportStyle = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(MarkdownTextKt.LocalReportStyle$lambda$0());
        }
    });
    private static final ProvidableCompositionLocal<FindHighlight> LocalFindHighlight = CompositionLocalKt.compositionLocalOf$default(null, new Function0() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MarkdownTextKt.LocalFindHighlight$lambda$1();
        }
    }, 1, null);
    private static final ProvidableCompositionLocal<MarkdownLook> LocalMarkdownLook = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda10
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MarkdownTextKt.LocalMarkdownLook$lambda$2();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Block$lambda$34(MdBlock mdBlock, TextStyle textStyle, int i, int i2, Composer composer, int i3) {
        Block(mdBlock, textStyle, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CodeBlock$lambda$51(MdBlock.Code code, TextStyle textStyle, int i, Composer composer, int i2) {
        CodeBlock(code, textStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JustifiedText$lambda$25(AnnotatedString annotatedString, TextStyle textStyle, Modifier modifier, int i, int i2, Composer composer, int i3) {
        JustifiedText(annotatedString, textStyle, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FindHighlight LocalFindHighlight$lambda$1() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LocalReportStyle$lambda$0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarkdownBlock$lambda$14(MdBlock mdBlock, TextStyle textStyle, int i, Composer composer, int i2) {
        MarkdownBlock(mdBlock, textStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarkdownBlocks$lambda$13(List list, TextStyle textStyle, Modifier modifier, int i, int i2, int i3, int i4, Composer composer, int i5) {
        MarkdownBlocks(list, textStyle, modifier, i, i2, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarkdownDocument$lambda$10(String str, boolean z, boolean z2, Function3 function3, int i, int i2, Composer composer, int i3) {
        MarkdownDocument(str, z, z2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarkdownText$lambda$3(String str, TextStyle textStyle, Modifier modifier, boolean z, boolean z2, int i, int i2, Composer composer, int i3) {
        MarkdownText(str, textStyle, modifier, z, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TableBlock$lambda$35(MdBlock.Table table, TextStyle textStyle, int i, Composer composer, int i2) {
        TableBlock(table, textStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TableBlock$lambda$43(MdBlock.Table table, TextStyle textStyle, int i, Composer composer, int i2) {
        TableBlock(table, textStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final boolean isCjkLetter(int i) {
        return (12352 <= i && i < 12544) || (13312 <= i && i < 19904) || ((19968 <= i && i < 40960) || ((63744 <= i && i < 64256) || (131072 <= i && i < 262144)));
    }

    public static final ProvidableCompositionLocal<FindHighlight> getLocalFindHighlight() {
        return LocalFindHighlight;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MarkdownLook LocalMarkdownLook$lambda$2() {
        return new MarkdownLook(0, false, 0L, 0L, 0L, 0L, 0L, 127, null);
    }

    public static final ProvidableCompositionLocal<MarkdownLook> getLocalMarkdownLook() {
        return LocalMarkdownLook;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:79:0x0141  */
    /* JADX WARN: Code duplicated, block: B:82:0x0177  */
    /* JADX WARN: Code duplicated, block: B:86:0x0184  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    public static final void MarkdownText(final String markdown, final TextStyle style, Modifier modifier, boolean z, boolean z2, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        boolean z4;
        int i7;
        boolean z5;
        final MarkdownLook markdownLook;
        final TextStyle textStyleM5813copyp1EtxEg;
        final boolean z6;
        final boolean z7;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Intrinsics.checkNotNullParameter(style, "style");
        Composer composerStartRestartGroup = composer.startRestartGroup(879914373);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(markdown) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(style) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z3 = z;
                    if (composerStartRestartGroup.changed(z3)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & CpioConstants.C_ISBLK) == 0) {
                        z4 = z2;
                        if (composerStartRestartGroup.changed(z4)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    if ((i3 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                        if (i8 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z5 = false;
                        } else {
                            z5 = z3;
                        }
                        final boolean z8 = i6 == 0 ? z4 : false;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(879914373, i3, -1, "com.wangzan101.mika.ui.MarkdownText (MarkdownText.kt:124)");
                        }
                        ProvidableCompositionLocal<MarkdownLook> providableCompositionLocal = LocalMarkdownLook;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume = composerStartRestartGroup.consume(providableCompositionLocal);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        markdownLook = (MarkdownLook) objConsume;
                        MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                        if (markdownLook.m9102getBodyInk0d7_KjU() == 16 && Color.m3843equalsimpl0(style.m5817getColor0d7_KjU(), colors.getInk())) {
                            textStyleM5813copyp1EtxEg = style.m5813copyp1EtxEg((16777183 & 1) != 0 ? style.spanStyle.m5737getColor0d7_KjU() : markdownLook.m9102getBodyInk0d7_KjU(), (16777183 & 2) != 0 ? style.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? style.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? style.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? style.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? style.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? style.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? style.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? style.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? style.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? style.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? style.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? style.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? style.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? style.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? style.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? style.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? style.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? style.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? style.platformStyle : null, (16777183 & 1048576) != 0 ? style.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? style.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? style.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? style.paragraphStyle.getTextMotion() : null);
                        } else {
                            textStyleM5813copyp1EtxEg = style;
                        }
                        ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1617257601, true, new Function3<List<? extends MdBlock>, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MarkdownTextKt.MarkdownText.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(List<? extends MdBlock> list, Composer composer2, Integer num) {
                                invoke(list, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(List<? extends MdBlock> blocks, Composer composer2, int i9) {
                                Intrinsics.checkNotNullParameter(blocks, "blocks");
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1617257601, i9, -1, "com.wangzan101.mika.ui.MarkdownText.<anonymous> (MarkdownText.kt:129)");
                                }
                                MarkdownTextKt.MarkdownBlocks(blocks, textStyleM5813copyp1EtxEg, modifier2, 0, z8 ? 16 : markdownLook.getGap(), composer2, i9 & 14, 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        int i9 = (i3 & 14) | 3072;
                        int i10 = i3 >> 6;
                        boolean z9 = z8;
                        Modifier modifier3 = modifier2;
                        MarkdownDocument(markdown, z5, z8, composableLambdaRememberComposableLambda, composerStartRestartGroup, i9 | (i10 & 112) | (i10 & 896), 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z6 = z9;
                        modifier2 = modifier3;
                        z7 = z5;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        z7 = z3;
                        z6 = z4;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return MarkdownTextKt.MarkdownText$lambda$3(markdown, style, modifier2, z7, z6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= CpioConstants.C_ISBLK;
                z4 = z2;
                if ((i3 & 9363) == 9362) {
                    if (i8 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    if (i6 == 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(879914373, i3, -1, "com.wangzan101.mika.ui.MarkdownText (MarkdownText.kt:124)");
                    }
                    ProvidableCompositionLocal<MarkdownLook> providableCompositionLocal2 = LocalMarkdownLook;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composerStartRestartGroup.consume(providableCompositionLocal2);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    markdownLook = (MarkdownLook) objConsume2;
                    MikaColors colors2 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    if (markdownLook.m9102getBodyInk0d7_KjU() == 16) {
                        textStyleM5813copyp1EtxEg = style;
                    } else {
                        textStyleM5813copyp1EtxEg = style;
                    }
                    ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1617257601, true, new Function3<List<? extends MdBlock>, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MarkdownTextKt.MarkdownText.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends MdBlock> list, Composer composer2, Integer num) {
                            invoke(list, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(List<? extends MdBlock> blocks, Composer composer2, int i11) {
                            Intrinsics.checkNotNullParameter(blocks, "blocks");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1617257601, i11, -1, "com.wangzan101.mika.ui.MarkdownText.<anonymous> (MarkdownText.kt:129)");
                            }
                            MarkdownTextKt.MarkdownBlocks(blocks, textStyleM5813copyp1EtxEg, modifier2, 0, z8 ? 16 : markdownLook.getGap(), composer2, i11 & 14, 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    int i11 = (i3 & 14) | 3072;
                    int i12 = i3 >> 6;
                    boolean z10 = z8;
                    Modifier modifier4 = modifier2;
                    MarkdownDocument(markdown, z5, z8, composableLambdaRememberComposableLambda2, composerStartRestartGroup, i11 | (i12 & 112) | (i12 & 896), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z6 = z10;
                    modifier2 = modifier4;
                    z7 = z5;
                } else {
                    if (i8 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    if (i6 == 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(879914373, i3, -1, "com.wangzan101.mika.ui.MarkdownText (MarkdownText.kt:124)");
                    }
                    ProvidableCompositionLocal<MarkdownLook> providableCompositionLocal3 = LocalMarkdownLook;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume3 = composerStartRestartGroup.consume(providableCompositionLocal3);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    markdownLook = (MarkdownLook) objConsume3;
                    MikaColors colors3 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    if (markdownLook.m9102getBodyInk0d7_KjU() == 16) {
                        textStyleM5813copyp1EtxEg = style;
                    } else {
                        textStyleM5813copyp1EtxEg = style;
                    }
                    ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(1617257601, true, new Function3<List<? extends MdBlock>, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MarkdownTextKt.MarkdownText.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends MdBlock> list, Composer composer2, Integer num) {
                            invoke(list, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(List<? extends MdBlock> blocks, Composer composer2, int i13) {
                            Intrinsics.checkNotNullParameter(blocks, "blocks");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1617257601, i13, -1, "com.wangzan101.mika.ui.MarkdownText.<anonymous> (MarkdownText.kt:129)");
                            }
                            MarkdownTextKt.MarkdownBlocks(blocks, textStyleM5813copyp1EtxEg, modifier2, 0, z8 ? 16 : markdownLook.getGap(), composer2, i13 & 14, 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    int i13 = (i3 & 14) | 3072;
                    int i14 = i3 >> 6;
                    boolean z11 = z8;
                    Modifier modifier5 = modifier2;
                    MarkdownDocument(markdown, z5, z8, composableLambdaRememberComposableLambda3, composerStartRestartGroup, i13 | (i14 & 112) | (i14 & 896), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z6 = z11;
                    modifier2 = modifier5;
                    z7 = z5;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MarkdownTextKt.MarkdownText$lambda$3(markdown, style, modifier2, z7, z6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            z3 = z;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & CpioConstants.C_ISBLK) == 0) {
                    z4 = z2;
                    if (composerStartRestartGroup.changed(z4)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((i3 & 9363) == 9362) {
                    if (i8 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    if (i6 == 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(879914373, i3, -1, "com.wangzan101.mika.ui.MarkdownText (MarkdownText.kt:124)");
                    }
                    ProvidableCompositionLocal<MarkdownLook> providableCompositionLocal4 = LocalMarkdownLook;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume4 = composerStartRestartGroup.consume(providableCompositionLocal4);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    markdownLook = (MarkdownLook) objConsume4;
                    MikaColors colors4 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    if (markdownLook.m9102getBodyInk0d7_KjU() == 16) {
                        textStyleM5813copyp1EtxEg = style;
                    } else {
                        textStyleM5813copyp1EtxEg = style;
                    }
                    ComposableLambda composableLambdaRememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(1617257601, true, new Function3<List<? extends MdBlock>, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MarkdownTextKt.MarkdownText.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends MdBlock> list, Composer composer2, Integer num) {
                            invoke(list, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(List<? extends MdBlock> blocks, Composer composer2, int i15) {
                            Intrinsics.checkNotNullParameter(blocks, "blocks");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1617257601, i15, -1, "com.wangzan101.mika.ui.MarkdownText.<anonymous> (MarkdownText.kt:129)");
                            }
                            MarkdownTextKt.MarkdownBlocks(blocks, textStyleM5813copyp1EtxEg, modifier2, 0, z8 ? 16 : markdownLook.getGap(), composer2, i15 & 14, 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    int i15 = (i3 & 14) | 3072;
                    int i16 = i3 >> 6;
                    boolean z12 = z8;
                    Modifier modifier6 = modifier2;
                    MarkdownDocument(markdown, z5, z8, composableLambdaRememberComposableLambda4, composerStartRestartGroup, i15 | (i16 & 112) | (i16 & 896), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z6 = z12;
                    modifier2 = modifier6;
                    z7 = z5;
                } else {
                    if (i8 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    if (i6 == 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(879914373, i3, -1, "com.wangzan101.mika.ui.MarkdownText (MarkdownText.kt:124)");
                    }
                    ProvidableCompositionLocal<MarkdownLook> providableCompositionLocal5 = LocalMarkdownLook;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume5 = composerStartRestartGroup.consume(providableCompositionLocal5);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    markdownLook = (MarkdownLook) objConsume5;
                    MikaColors colors5 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    if (markdownLook.m9102getBodyInk0d7_KjU() == 16) {
                        textStyleM5813copyp1EtxEg = style;
                    } else {
                        textStyleM5813copyp1EtxEg = style;
                    }
                    ComposableLambda composableLambdaRememberComposableLambda5 = ComposableLambdaKt.rememberComposableLambda(1617257601, true, new Function3<List<? extends MdBlock>, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MarkdownTextKt.MarkdownText.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends MdBlock> list, Composer composer2, Integer num) {
                            invoke(list, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(List<? extends MdBlock> blocks, Composer composer2, int i17) {
                            Intrinsics.checkNotNullParameter(blocks, "blocks");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1617257601, i17, -1, "com.wangzan101.mika.ui.MarkdownText.<anonymous> (MarkdownText.kt:129)");
                            }
                            MarkdownTextKt.MarkdownBlocks(blocks, textStyleM5813copyp1EtxEg, modifier2, 0, z8 ? 16 : markdownLook.getGap(), composer2, i17 & 14, 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    int i17 = (i3 & 14) | 3072;
                    int i18 = i3 >> 6;
                    boolean z13 = z8;
                    Modifier modifier7 = modifier2;
                    MarkdownDocument(markdown, z5, z8, composableLambdaRememberComposableLambda5, composerStartRestartGroup, i17 | (i18 & 112) | (i18 & 896), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z6 = z13;
                    modifier2 = modifier7;
                    z7 = z5;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MarkdownTextKt.MarkdownText$lambda$3(markdown, style, modifier2, z7, z6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= CpioConstants.C_ISBLK;
            z4 = z2;
            if ((i3 & 9363) == 9362) {
                if (i8 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i6 == 0) {
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(879914373, i3, -1, "com.wangzan101.mika.ui.MarkdownText (MarkdownText.kt:124)");
                }
                ProvidableCompositionLocal<MarkdownLook> providableCompositionLocal6 = LocalMarkdownLook;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume6 = composerStartRestartGroup.consume(providableCompositionLocal6);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                markdownLook = (MarkdownLook) objConsume6;
                MikaColors colors6 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                if (markdownLook.m9102getBodyInk0d7_KjU() == 16) {
                    textStyleM5813copyp1EtxEg = style;
                } else {
                    textStyleM5813copyp1EtxEg = style;
                }
                ComposableLambda composableLambdaRememberComposableLambda6 = ComposableLambdaKt.rememberComposableLambda(1617257601, true, new Function3<List<? extends MdBlock>, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MarkdownTextKt.MarkdownText.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends MdBlock> list, Composer composer2, Integer num) {
                        invoke(list, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(List<? extends MdBlock> blocks, Composer composer2, int i19) {
                        Intrinsics.checkNotNullParameter(blocks, "blocks");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1617257601, i19, -1, "com.wangzan101.mika.ui.MarkdownText.<anonymous> (MarkdownText.kt:129)");
                        }
                        MarkdownTextKt.MarkdownBlocks(blocks, textStyleM5813copyp1EtxEg, modifier2, 0, z8 ? 16 : markdownLook.getGap(), composer2, i19 & 14, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                int i19 = (i3 & 14) | 3072;
                int i110 = i3 >> 6;
                boolean z14 = z8;
                Modifier modifier8 = modifier2;
                MarkdownDocument(markdown, z5, z8, composableLambdaRememberComposableLambda6, composerStartRestartGroup, i19 | (i110 & 112) | (i110 & 896), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z6 = z14;
                modifier2 = modifier8;
                z7 = z5;
            } else {
                if (i8 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i6 == 0) {
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(879914373, i3, -1, "com.wangzan101.mika.ui.MarkdownText (MarkdownText.kt:124)");
                }
                ProvidableCompositionLocal<MarkdownLook> providableCompositionLocal7 = LocalMarkdownLook;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume7 = composerStartRestartGroup.consume(providableCompositionLocal7);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                markdownLook = (MarkdownLook) objConsume7;
                MikaColors colors7 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                if (markdownLook.m9102getBodyInk0d7_KjU() == 16) {
                    textStyleM5813copyp1EtxEg = style;
                } else {
                    textStyleM5813copyp1EtxEg = style;
                }
                ComposableLambda composableLambdaRememberComposableLambda7 = ComposableLambdaKt.rememberComposableLambda(1617257601, true, new Function3<List<? extends MdBlock>, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MarkdownTextKt.MarkdownText.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends MdBlock> list, Composer composer2, Integer num) {
                        invoke(list, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(List<? extends MdBlock> blocks, Composer composer2, int i111) {
                        Intrinsics.checkNotNullParameter(blocks, "blocks");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1617257601, i111, -1, "com.wangzan101.mika.ui.MarkdownText.<anonymous> (MarkdownText.kt:129)");
                        }
                        MarkdownTextKt.MarkdownBlocks(blocks, textStyleM5813copyp1EtxEg, modifier2, 0, z8 ? 16 : markdownLook.getGap(), composer2, i111 & 14, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                int i111 = (i3 & 14) | 3072;
                int i112 = i3 >> 6;
                boolean z15 = z8;
                Modifier modifier9 = modifier2;
                MarkdownDocument(markdown, z5, z8, composableLambdaRememberComposableLambda7, composerStartRestartGroup, i111 | (i112 & 112) | (i112 & 896), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z6 = z15;
                modifier2 = modifier9;
                z7 = z5;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MarkdownTextKt.MarkdownText$lambda$3(markdown, style, modifier2, z7, z6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z3 = z;
                if (composerStartRestartGroup.changed(z3)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & CpioConstants.C_ISBLK) == 0) {
                    z4 = z2;
                    if (composerStartRestartGroup.changed(z4)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((i3 & 9363) == 9362) {
                    if (i8 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    if (i6 == 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(879914373, i3, -1, "com.wangzan101.mika.ui.MarkdownText (MarkdownText.kt:124)");
                    }
                    ProvidableCompositionLocal<MarkdownLook> providableCompositionLocal8 = LocalMarkdownLook;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume8 = composerStartRestartGroup.consume(providableCompositionLocal8);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    markdownLook = (MarkdownLook) objConsume8;
                    MikaColors colors8 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    if (markdownLook.m9102getBodyInk0d7_KjU() == 16) {
                        textStyleM5813copyp1EtxEg = style;
                    } else {
                        textStyleM5813copyp1EtxEg = style;
                    }
                    ComposableLambda composableLambdaRememberComposableLambda8 = ComposableLambdaKt.rememberComposableLambda(1617257601, true, new Function3<List<? extends MdBlock>, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MarkdownTextKt.MarkdownText.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends MdBlock> list, Composer composer2, Integer num) {
                            invoke(list, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(List<? extends MdBlock> blocks, Composer composer2, int i113) {
                            Intrinsics.checkNotNullParameter(blocks, "blocks");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1617257601, i113, -1, "com.wangzan101.mika.ui.MarkdownText.<anonymous> (MarkdownText.kt:129)");
                            }
                            MarkdownTextKt.MarkdownBlocks(blocks, textStyleM5813copyp1EtxEg, modifier2, 0, z8 ? 16 : markdownLook.getGap(), composer2, i113 & 14, 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    int i113 = (i3 & 14) | 3072;
                    int i114 = i3 >> 6;
                    boolean z16 = z8;
                    Modifier modifier10 = modifier2;
                    MarkdownDocument(markdown, z5, z8, composableLambdaRememberComposableLambda8, composerStartRestartGroup, i113 | (i114 & 112) | (i114 & 896), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z6 = z16;
                    modifier2 = modifier10;
                    z7 = z5;
                } else {
                    if (i8 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    if (i6 == 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(879914373, i3, -1, "com.wangzan101.mika.ui.MarkdownText (MarkdownText.kt:124)");
                    }
                    ProvidableCompositionLocal<MarkdownLook> providableCompositionLocal9 = LocalMarkdownLook;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume9 = composerStartRestartGroup.consume(providableCompositionLocal9);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    markdownLook = (MarkdownLook) objConsume9;
                    MikaColors colors9 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    if (markdownLook.m9102getBodyInk0d7_KjU() == 16) {
                        textStyleM5813copyp1EtxEg = style;
                    } else {
                        textStyleM5813copyp1EtxEg = style;
                    }
                    ComposableLambda composableLambdaRememberComposableLambda9 = ComposableLambdaKt.rememberComposableLambda(1617257601, true, new Function3<List<? extends MdBlock>, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MarkdownTextKt.MarkdownText.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends MdBlock> list, Composer composer2, Integer num) {
                            invoke(list, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(List<? extends MdBlock> blocks, Composer composer2, int i115) {
                            Intrinsics.checkNotNullParameter(blocks, "blocks");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1617257601, i115, -1, "com.wangzan101.mika.ui.MarkdownText.<anonymous> (MarkdownText.kt:129)");
                            }
                            MarkdownTextKt.MarkdownBlocks(blocks, textStyleM5813copyp1EtxEg, modifier2, 0, z8 ? 16 : markdownLook.getGap(), composer2, i115 & 14, 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    int i115 = (i3 & 14) | 3072;
                    int i116 = i3 >> 6;
                    boolean z17 = z8;
                    Modifier modifier11 = modifier2;
                    MarkdownDocument(markdown, z5, z8, composableLambdaRememberComposableLambda9, composerStartRestartGroup, i115 | (i116 & 112) | (i116 & 896), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z6 = z17;
                    modifier2 = modifier11;
                    z7 = z5;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MarkdownTextKt.MarkdownText$lambda$3(markdown, style, modifier2, z7, z6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= CpioConstants.C_ISBLK;
            z4 = z2;
            if ((i3 & 9363) == 9362) {
                if (i8 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i6 == 0) {
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(879914373, i3, -1, "com.wangzan101.mika.ui.MarkdownText (MarkdownText.kt:124)");
                }
                ProvidableCompositionLocal<MarkdownLook> providableCompositionLocal10 = LocalMarkdownLook;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume10 = composerStartRestartGroup.consume(providableCompositionLocal10);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                markdownLook = (MarkdownLook) objConsume10;
                MikaColors colors10 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                if (markdownLook.m9102getBodyInk0d7_KjU() == 16) {
                    textStyleM5813copyp1EtxEg = style;
                } else {
                    textStyleM5813copyp1EtxEg = style;
                }
                ComposableLambda composableLambdaRememberComposableLambda10 = ComposableLambdaKt.rememberComposableLambda(1617257601, true, new Function3<List<? extends MdBlock>, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MarkdownTextKt.MarkdownText.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends MdBlock> list, Composer composer2, Integer num) {
                        invoke(list, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(List<? extends MdBlock> blocks, Composer composer2, int i117) {
                        Intrinsics.checkNotNullParameter(blocks, "blocks");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1617257601, i117, -1, "com.wangzan101.mika.ui.MarkdownText.<anonymous> (MarkdownText.kt:129)");
                        }
                        MarkdownTextKt.MarkdownBlocks(blocks, textStyleM5813copyp1EtxEg, modifier2, 0, z8 ? 16 : markdownLook.getGap(), composer2, i117 & 14, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                int i117 = (i3 & 14) | 3072;
                int i118 = i3 >> 6;
                boolean z18 = z8;
                Modifier modifier12 = modifier2;
                MarkdownDocument(markdown, z5, z8, composableLambdaRememberComposableLambda10, composerStartRestartGroup, i117 | (i118 & 112) | (i118 & 896), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z6 = z18;
                modifier2 = modifier12;
                z7 = z5;
            } else {
                if (i8 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i6 == 0) {
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(879914373, i3, -1, "com.wangzan101.mika.ui.MarkdownText (MarkdownText.kt:124)");
                }
                ProvidableCompositionLocal<MarkdownLook> providableCompositionLocal11 = LocalMarkdownLook;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume11 = composerStartRestartGroup.consume(providableCompositionLocal11);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                markdownLook = (MarkdownLook) objConsume11;
                MikaColors colors11 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                if (markdownLook.m9102getBodyInk0d7_KjU() == 16) {
                    textStyleM5813copyp1EtxEg = style;
                } else {
                    textStyleM5813copyp1EtxEg = style;
                }
                ComposableLambda composableLambdaRememberComposableLambda11 = ComposableLambdaKt.rememberComposableLambda(1617257601, true, new Function3<List<? extends MdBlock>, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MarkdownTextKt.MarkdownText.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends MdBlock> list, Composer composer2, Integer num) {
                        invoke(list, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(List<? extends MdBlock> blocks, Composer composer2, int i119) {
                        Intrinsics.checkNotNullParameter(blocks, "blocks");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1617257601, i119, -1, "com.wangzan101.mika.ui.MarkdownText.<anonymous> (MarkdownText.kt:129)");
                        }
                        MarkdownTextKt.MarkdownBlocks(blocks, textStyleM5813copyp1EtxEg, modifier2, 0, z8 ? 16 : markdownLook.getGap(), composer2, i119 & 14, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                int i119 = (i3 & 14) | 3072;
                int i1110 = i3 >> 6;
                boolean z19 = z8;
                Modifier modifier13 = modifier2;
                MarkdownDocument(markdown, z5, z8, composableLambdaRememberComposableLambda11, composerStartRestartGroup, i119 | (i1110 & 112) | (i1110 & 896), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z6 = z19;
                modifier2 = modifier13;
                z7 = z5;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MarkdownTextKt.MarkdownText$lambda$3(markdown, style, modifier2, z7, z6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z3 = z;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & CpioConstants.C_ISBLK) == 0) {
                z4 = z2;
                if (composerStartRestartGroup.changed(z4)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            if ((i3 & 9363) == 9362) {
                if (i8 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i6 == 0) {
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(879914373, i3, -1, "com.wangzan101.mika.ui.MarkdownText (MarkdownText.kt:124)");
                }
                ProvidableCompositionLocal<MarkdownLook> providableCompositionLocal12 = LocalMarkdownLook;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume12 = composerStartRestartGroup.consume(providableCompositionLocal12);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                markdownLook = (MarkdownLook) objConsume12;
                MikaColors colors12 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                if (markdownLook.m9102getBodyInk0d7_KjU() == 16) {
                    textStyleM5813copyp1EtxEg = style;
                } else {
                    textStyleM5813copyp1EtxEg = style;
                }
                ComposableLambda composableLambdaRememberComposableLambda12 = ComposableLambdaKt.rememberComposableLambda(1617257601, true, new Function3<List<? extends MdBlock>, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MarkdownTextKt.MarkdownText.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends MdBlock> list, Composer composer2, Integer num) {
                        invoke(list, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(List<? extends MdBlock> blocks, Composer composer2, int i1111) {
                        Intrinsics.checkNotNullParameter(blocks, "blocks");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1617257601, i1111, -1, "com.wangzan101.mika.ui.MarkdownText.<anonymous> (MarkdownText.kt:129)");
                        }
                        MarkdownTextKt.MarkdownBlocks(blocks, textStyleM5813copyp1EtxEg, modifier2, 0, z8 ? 16 : markdownLook.getGap(), composer2, i1111 & 14, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                int i1111 = (i3 & 14) | 3072;
                int i1112 = i3 >> 6;
                boolean z110 = z8;
                Modifier modifier14 = modifier2;
                MarkdownDocument(markdown, z5, z8, composableLambdaRememberComposableLambda12, composerStartRestartGroup, i1111 | (i1112 & 112) | (i1112 & 896), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z6 = z110;
                modifier2 = modifier14;
                z7 = z5;
            } else {
                if (i8 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i6 == 0) {
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(879914373, i3, -1, "com.wangzan101.mika.ui.MarkdownText (MarkdownText.kt:124)");
                }
                ProvidableCompositionLocal<MarkdownLook> providableCompositionLocal13 = LocalMarkdownLook;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume13 = composerStartRestartGroup.consume(providableCompositionLocal13);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                markdownLook = (MarkdownLook) objConsume13;
                MikaColors colors13 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                if (markdownLook.m9102getBodyInk0d7_KjU() == 16) {
                    textStyleM5813copyp1EtxEg = style;
                } else {
                    textStyleM5813copyp1EtxEg = style;
                }
                ComposableLambda composableLambdaRememberComposableLambda13 = ComposableLambdaKt.rememberComposableLambda(1617257601, true, new Function3<List<? extends MdBlock>, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MarkdownTextKt.MarkdownText.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends MdBlock> list, Composer composer2, Integer num) {
                        invoke(list, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(List<? extends MdBlock> blocks, Composer composer2, int i1113) {
                        Intrinsics.checkNotNullParameter(blocks, "blocks");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1617257601, i1113, -1, "com.wangzan101.mika.ui.MarkdownText.<anonymous> (MarkdownText.kt:129)");
                        }
                        MarkdownTextKt.MarkdownBlocks(blocks, textStyleM5813copyp1EtxEg, modifier2, 0, z8 ? 16 : markdownLook.getGap(), composer2, i1113 & 14, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                int i1113 = (i3 & 14) | 3072;
                int i1114 = i3 >> 6;
                boolean z111 = z8;
                Modifier modifier15 = modifier2;
                MarkdownDocument(markdown, z5, z8, composableLambdaRememberComposableLambda13, composerStartRestartGroup, i1113 | (i1114 & 112) | (i1114 & 896), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z6 = z111;
                modifier2 = modifier15;
                z7 = z5;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MarkdownTextKt.MarkdownText$lambda$3(markdown, style, modifier2, z7, z6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= CpioConstants.C_ISBLK;
        z4 = z2;
        if ((i3 & 9363) == 9362) {
            if (i8 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i4 != 0) {
                z5 = false;
            } else {
                z5 = z3;
            }
            if (i6 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(879914373, i3, -1, "com.wangzan101.mika.ui.MarkdownText (MarkdownText.kt:124)");
            }
            ProvidableCompositionLocal<MarkdownLook> providableCompositionLocal14 = LocalMarkdownLook;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume14 = composerStartRestartGroup.consume(providableCompositionLocal14);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            markdownLook = (MarkdownLook) objConsume14;
            MikaColors colors14 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            if (markdownLook.m9102getBodyInk0d7_KjU() == 16) {
                textStyleM5813copyp1EtxEg = style;
            } else {
                textStyleM5813copyp1EtxEg = style;
            }
            ComposableLambda composableLambdaRememberComposableLambda14 = ComposableLambdaKt.rememberComposableLambda(1617257601, true, new Function3<List<? extends MdBlock>, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MarkdownTextKt.MarkdownText.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends MdBlock> list, Composer composer2, Integer num) {
                    invoke(list, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(List<? extends MdBlock> blocks, Composer composer2, int i1115) {
                    Intrinsics.checkNotNullParameter(blocks, "blocks");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1617257601, i1115, -1, "com.wangzan101.mika.ui.MarkdownText.<anonymous> (MarkdownText.kt:129)");
                    }
                    MarkdownTextKt.MarkdownBlocks(blocks, textStyleM5813copyp1EtxEg, modifier2, 0, z8 ? 16 : markdownLook.getGap(), composer2, i1115 & 14, 8);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54);
            int i1115 = (i3 & 14) | 3072;
            int i1116 = i3 >> 6;
            boolean z112 = z8;
            Modifier modifier16 = modifier2;
            MarkdownDocument(markdown, z5, z8, composableLambdaRememberComposableLambda14, composerStartRestartGroup, i1115 | (i1116 & 112) | (i1116 & 896), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z6 = z112;
            modifier2 = modifier16;
            z7 = z5;
        } else {
            if (i8 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i4 != 0) {
                z5 = false;
            } else {
                z5 = z3;
            }
            if (i6 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(879914373, i3, -1, "com.wangzan101.mika.ui.MarkdownText (MarkdownText.kt:124)");
            }
            ProvidableCompositionLocal<MarkdownLook> providableCompositionLocal15 = LocalMarkdownLook;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume15 = composerStartRestartGroup.consume(providableCompositionLocal15);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            markdownLook = (MarkdownLook) objConsume15;
            MikaColors colors15 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            if (markdownLook.m9102getBodyInk0d7_KjU() == 16) {
                textStyleM5813copyp1EtxEg = style;
            } else {
                textStyleM5813copyp1EtxEg = style;
            }
            ComposableLambda composableLambdaRememberComposableLambda15 = ComposableLambdaKt.rememberComposableLambda(1617257601, true, new Function3<List<? extends MdBlock>, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MarkdownTextKt.MarkdownText.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends MdBlock> list, Composer composer2, Integer num) {
                    invoke(list, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(List<? extends MdBlock> blocks, Composer composer2, int i1117) {
                    Intrinsics.checkNotNullParameter(blocks, "blocks");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1617257601, i1117, -1, "com.wangzan101.mika.ui.MarkdownText.<anonymous> (MarkdownText.kt:129)");
                    }
                    MarkdownTextKt.MarkdownBlocks(blocks, textStyleM5813copyp1EtxEg, modifier2, 0, z8 ? 16 : markdownLook.getGap(), composer2, i1117 & 14, 8);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54);
            int i1117 = (i3 & 14) | 3072;
            int i1118 = i3 >> 6;
            boolean z113 = z8;
            Modifier modifier17 = modifier2;
            MarkdownDocument(markdown, z5, z8, composableLambdaRememberComposableLambda15, composerStartRestartGroup, i1117 | (i1118 & 112) | (i1118 & 896), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z6 = z113;
            modifier2 = modifier17;
            z7 = z5;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MarkdownTextKt.MarkdownText$lambda$3(markdown, style, modifier2, z7, z6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:104:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:107:0x0224  */
    /* JADX WARN: Code duplicated, block: B:111:0x022f  */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x007e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0087  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0097  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:55:0x009c  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:76:0x010f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0129  */
    /* JADX WARN: Code duplicated, block: B:82:0x013a  */
    /* JADX WARN: Code duplicated, block: B:83:0x013c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0148  */
    /* JADX WARN: Code duplicated, block: B:88:0x0150  */
    /* JADX WARN: Code duplicated, block: B:90:0x017e  */
    /* JADX WARN: Code duplicated, block: B:92:0x018e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0190  */
    /* JADX WARN: Code duplicated, block: B:96:0x019c  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a4  */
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
    public static final void MarkdownDocument(final String markdown, boolean z, boolean z2, final Function3<? super List<? extends MdBlock>, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        int i6;
        boolean z5;
        MikaColors colors;
        MarkdownLook markdownLook;
        boolean z6;
        boolean zChanged;
        FontWeight.Companion companion;
        FontWeight semiBold;
        long jM9103getCodeFill0d7_KjU;
        Object objM9115of0YGnOg8;
        MarkdownModel.Styles styles;
        int i7;
        boolean z7;
        boolean zChanged2;
        Object objRememberedValue;
        final List<MdBlock> listMarkdownDocument$lambda$7;
        final Context context;
        boolean zChanged3;
        Object objRememberedValue2;
        final boolean z8;
        final boolean z9;
        boolean z10;
        boolean zChanged4;
        MarkdownTextKt$MarkdownDocument$blocks$parsed$2$1 markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1179300352);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(markdown) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 == 0) {
            if ((i & 48) == 0) {
                z3 = z;
                i3 |= composerStartRestartGroup.changed(z3) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z4 = z2;
                    if (composerStartRestartGroup.changed(z4)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i2 & 8) != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    if (composerStartRestartGroup.changedInstance(content)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i3 |= i6;
                }
                if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                    if (i8 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    if (i4 != 0) {
                        z4 = false;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1179300352, i3, -1, "com.wangzan101.mika.ui.MarkdownDocument (MarkdownText.kt:134)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    ProvidableCompositionLocal<MarkdownLook> providableCompositionLocal = LocalMarkdownLook;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume = composerStartRestartGroup.consume(providableCompositionLocal);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    markdownLook = (MarkdownLook) objConsume;
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    boolean zChanged5 = composerStartRestartGroup.changed(colors);
                    if ((i3 & 896) == 256) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    zChanged = zChanged5 | z6 | composerStartRestartGroup.changed(markdownLook);
                    Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        MarkdownModel.Styles.Companion companion2 = MarkdownModel.Styles.INSTANCE;
                        companion = FontWeight.INSTANCE;
                        if (z4) {
                            semiBold = companion.getBold();
                        } else {
                            semiBold = companion.getSemiBold();
                        }
                        FontWeight fontWeight = semiBold;
                        long jM9106getStrongInk0d7_KjU = markdownLook.m9106getStrongInk0d7_KjU();
                        jM9103getCodeFill0d7_KjU = markdownLook.m9103getCodeFill0d7_KjU();
                        if (jM9103getCodeFill0d7_KjU == 16) {
                            jM9103getCodeFill0d7_KjU = colors.getFill();
                        }
                        objM9115of0YGnOg8 = companion2.m9115of0YGnOg8(colors, fontWeight, jM9106getStrongInk0d7_KjU, jM9103getCodeFill0d7_KjU);
                        composerStartRestartGroup.updateRememberedValue(objM9115of0YGnOg8);
                    } else {
                        objM9115of0YGnOg8 = objRememberedValue3;
                    }
                    styles = (MarkdownModel.Styles) objM9115of0YGnOg8;
                    composerStartRestartGroup.endReplaceGroup();
                    if (z5) {
                        composerStartRestartGroup.startReplaceGroup(296296839);
                        List listEmptyList = CollectionsKt.emptyList();
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        if ((i3 & 14) == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        zChanged4 = z10 | composerStartRestartGroup.changed(styles);
                        markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged4 || markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue = new MarkdownTextKt$MarkdownDocument$blocks$parsed$2$1(markdown, styles, null);
                            composerStartRestartGroup.updateRememberedValue(markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        i7 = 2023513938;
                        listMarkdownDocument$lambda$7 = MarkdownDocument$lambda$7(SnapshotStateKt.produceState(listEmptyList, markdown, styles, (Function2) markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        i7 = 2023513938;
                        composerStartRestartGroup.startReplaceGroup(296515358);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        if ((i3 & 14) == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        zChanged2 = z7 | composerStartRestartGroup.changed(styles);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = MarkdownModel.INSTANCE.parse(markdown, styles);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        listMarkdownDocument$lambda$7 = (List) objRememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i7, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composerStartRestartGroup.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context = (Context) objConsume2;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged3 = composerStartRestartGroup.changed(context);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new UriHandler() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$MarkdownDocument$uriHandler$1$1
                            @Override // androidx.compose.ui.platform.UriHandler
                            public void openUri(String uri) {
                                Function1<String, Boolean> open;
                                Intrinsics.checkNotNullParameter(uri, "uri");
                                if ((StringsKt.startsWith(uri, "https://", true) || StringsKt.startsWith(uri, "http://", true)) && (open = InAppLinks.INSTANCE.getOpen()) != null && open.invoke(uri).booleanValue()) {
                                    return;
                                }
                                try {
                                    context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(uri)).addFlags(268435456));
                                } catch (ActivityNotFoundException unused) {
                                    Toast.makeText(context, UiTextKt.tr(R.string.no_app_for_link, new Object[0]), 0).show();
                                }
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{CompositionLocalsKt.getLocalUriHandler().provides((MarkdownTextKt$MarkdownDocument$uriHandler$1$1) objRememberedValue2), LocalReportStyle.provides(Boolean.valueOf(z4))}, ComposableLambdaKt.rememberComposableLambda(1634623808, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MarkdownTextKt.MarkdownDocument.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i9) {
                            if ((i9 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1634623808, i9, -1, "com.wangzan101.mika.ui.MarkdownDocument.<anonymous> (MarkdownText.kt:165)");
                            }
                            content.invoke(listMarkdownDocument$lambda$7, composer2, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z8 = z4;
                    z9 = z5;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    z9 = z3;
                    z8 = z4;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MarkdownTextKt.MarkdownDocument$lambda$10(markdown, z9, z8, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            z4 = z2;
            if ((i2 & 8) != 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changedInstance(content)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i3 |= i6;
            }
            if ((i3 & 1171) == 1170) {
                if (i8 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z4 = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1179300352, i3, -1, "com.wangzan101.mika.ui.MarkdownDocument (MarkdownText.kt:134)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                ProvidableCompositionLocal<MarkdownLook> providableCompositionLocal2 = LocalMarkdownLook;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(providableCompositionLocal2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                markdownLook = (MarkdownLook) objConsume3;
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                boolean zChanged6 = composerStartRestartGroup.changed(colors);
                if ((i3 & 896) == 256) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zChanged = zChanged6 | z6 | composerStartRestartGroup.changed(markdownLook);
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    MarkdownModel.Styles.Companion companion3 = MarkdownModel.Styles.INSTANCE;
                    companion = FontWeight.INSTANCE;
                    if (z4) {
                        semiBold = companion.getBold();
                    } else {
                        semiBold = companion.getSemiBold();
                    }
                    FontWeight fontWeight2 = semiBold;
                    long jM9106getStrongInk0d7_KjU2 = markdownLook.m9106getStrongInk0d7_KjU();
                    jM9103getCodeFill0d7_KjU = markdownLook.m9103getCodeFill0d7_KjU();
                    if (jM9103getCodeFill0d7_KjU == 16) {
                        jM9103getCodeFill0d7_KjU = colors.getFill();
                    }
                    objM9115of0YGnOg8 = companion3.m9115of0YGnOg8(colors, fontWeight2, jM9106getStrongInk0d7_KjU2, jM9103getCodeFill0d7_KjU);
                    composerStartRestartGroup.updateRememberedValue(objM9115of0YGnOg8);
                } else {
                    MarkdownModel.Styles.Companion companion4 = MarkdownModel.Styles.INSTANCE;
                    companion = FontWeight.INSTANCE;
                    if (z4) {
                        semiBold = companion.getBold();
                    } else {
                        semiBold = companion.getSemiBold();
                    }
                    FontWeight fontWeight3 = semiBold;
                    long jM9106getStrongInk0d7_KjU3 = markdownLook.m9106getStrongInk0d7_KjU();
                    jM9103getCodeFill0d7_KjU = markdownLook.m9103getCodeFill0d7_KjU();
                    if (jM9103getCodeFill0d7_KjU == 16) {
                        jM9103getCodeFill0d7_KjU = colors.getFill();
                    }
                    objM9115of0YGnOg8 = companion4.m9115of0YGnOg8(colors, fontWeight3, jM9106getStrongInk0d7_KjU3, jM9103getCodeFill0d7_KjU);
                    composerStartRestartGroup.updateRememberedValue(objM9115of0YGnOg8);
                }
                styles = (MarkdownModel.Styles) objM9115of0YGnOg8;
                composerStartRestartGroup.endReplaceGroup();
                if (z5) {
                    composerStartRestartGroup.startReplaceGroup(296296839);
                    List listEmptyList2 = CollectionsKt.emptyList();
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    if ((i3 & 14) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zChanged4 = z10 | composerStartRestartGroup.changed(styles);
                    markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged4) {
                        markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue = new MarkdownTextKt$MarkdownDocument$blocks$parsed$2$1(markdown, styles, null);
                        composerStartRestartGroup.updateRememberedValue(markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue);
                    } else {
                        markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue = new MarkdownTextKt$MarkdownDocument$blocks$parsed$2$1(markdown, styles, null);
                        composerStartRestartGroup.updateRememberedValue(markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    i7 = 2023513938;
                    listMarkdownDocument$lambda$7 = MarkdownDocument$lambda$7(SnapshotStateKt.produceState(listEmptyList2, markdown, styles, (Function2) markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    i7 = 2023513938;
                    composerStartRestartGroup.startReplaceGroup(296515358);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    if ((i3 & 14) == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zChanged2 = z7 | composerStartRestartGroup.changed(styles);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue = MarkdownModel.INSTANCE.parse(markdown, styles);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = MarkdownModel.INSTANCE.parse(markdown, styles);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    listMarkdownDocument$lambda$7 = (List) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endReplaceGroup();
                }
                ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i7, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume4 = composerStartRestartGroup.consume(localContext2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume4;
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged3 = composerStartRestartGroup.changed(context);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3) {
                    objRememberedValue2 = new UriHandler() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$MarkdownDocument$uriHandler$1$1
                        @Override // androidx.compose.ui.platform.UriHandler
                        public void openUri(String uri) {
                            Function1<String, Boolean> open;
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            if ((StringsKt.startsWith(uri, "https://", true) || StringsKt.startsWith(uri, "http://", true)) && (open = InAppLinks.INSTANCE.getOpen()) != null && open.invoke(uri).booleanValue()) {
                                return;
                            }
                            try {
                                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(uri)).addFlags(268435456));
                            } catch (ActivityNotFoundException unused) {
                                Toast.makeText(context, UiTextKt.tr(R.string.no_app_for_link, new Object[0]), 0).show();
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new UriHandler() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$MarkdownDocument$uriHandler$1$1
                        @Override // androidx.compose.ui.platform.UriHandler
                        public void openUri(String uri) {
                            Function1<String, Boolean> open;
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            if ((StringsKt.startsWith(uri, "https://", true) || StringsKt.startsWith(uri, "http://", true)) && (open = InAppLinks.INSTANCE.getOpen()) != null && open.invoke(uri).booleanValue()) {
                                return;
                            }
                            try {
                                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(uri)).addFlags(268435456));
                            } catch (ActivityNotFoundException unused) {
                                Toast.makeText(context, UiTextKt.tr(R.string.no_app_for_link, new Object[0]), 0).show();
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{CompositionLocalsKt.getLocalUriHandler().provides((MarkdownTextKt$MarkdownDocument$uriHandler$1$1) objRememberedValue2), LocalReportStyle.provides(Boolean.valueOf(z4))}, ComposableLambdaKt.rememberComposableLambda(1634623808, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MarkdownTextKt.MarkdownDocument.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i9) {
                        if ((i9 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1634623808, i9, -1, "com.wangzan101.mika.ui.MarkdownDocument.<anonymous> (MarkdownText.kt:165)");
                        }
                        content.invoke(listMarkdownDocument$lambda$7, composer2, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z8 = z4;
                z9 = z5;
            } else {
                if (i8 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z4 = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1179300352, i3, -1, "com.wangzan101.mika.ui.MarkdownDocument (MarkdownText.kt:134)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                ProvidableCompositionLocal<MarkdownLook> providableCompositionLocal3 = LocalMarkdownLook;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume5 = composerStartRestartGroup.consume(providableCompositionLocal3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                markdownLook = (MarkdownLook) objConsume5;
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                boolean zChanged7 = composerStartRestartGroup.changed(colors);
                if ((i3 & 896) == 256) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zChanged = zChanged7 | z6 | composerStartRestartGroup.changed(markdownLook);
                Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    MarkdownModel.Styles.Companion companion5 = MarkdownModel.Styles.INSTANCE;
                    companion = FontWeight.INSTANCE;
                    if (z4) {
                        semiBold = companion.getBold();
                    } else {
                        semiBold = companion.getSemiBold();
                    }
                    FontWeight fontWeight4 = semiBold;
                    long jM9106getStrongInk0d7_KjU4 = markdownLook.m9106getStrongInk0d7_KjU();
                    jM9103getCodeFill0d7_KjU = markdownLook.m9103getCodeFill0d7_KjU();
                    if (jM9103getCodeFill0d7_KjU == 16) {
                        jM9103getCodeFill0d7_KjU = colors.getFill();
                    }
                    objM9115of0YGnOg8 = companion5.m9115of0YGnOg8(colors, fontWeight4, jM9106getStrongInk0d7_KjU4, jM9103getCodeFill0d7_KjU);
                    composerStartRestartGroup.updateRememberedValue(objM9115of0YGnOg8);
                } else {
                    MarkdownModel.Styles.Companion companion6 = MarkdownModel.Styles.INSTANCE;
                    companion = FontWeight.INSTANCE;
                    if (z4) {
                        semiBold = companion.getBold();
                    } else {
                        semiBold = companion.getSemiBold();
                    }
                    FontWeight fontWeight5 = semiBold;
                    long jM9106getStrongInk0d7_KjU5 = markdownLook.m9106getStrongInk0d7_KjU();
                    jM9103getCodeFill0d7_KjU = markdownLook.m9103getCodeFill0d7_KjU();
                    if (jM9103getCodeFill0d7_KjU == 16) {
                        jM9103getCodeFill0d7_KjU = colors.getFill();
                    }
                    objM9115of0YGnOg8 = companion6.m9115of0YGnOg8(colors, fontWeight5, jM9106getStrongInk0d7_KjU5, jM9103getCodeFill0d7_KjU);
                    composerStartRestartGroup.updateRememberedValue(objM9115of0YGnOg8);
                }
                styles = (MarkdownModel.Styles) objM9115of0YGnOg8;
                composerStartRestartGroup.endReplaceGroup();
                if (z5) {
                    composerStartRestartGroup.startReplaceGroup(296296839);
                    List listEmptyList3 = CollectionsKt.emptyList();
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    if ((i3 & 14) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zChanged4 = z10 | composerStartRestartGroup.changed(styles);
                    markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged4) {
                        markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue = new MarkdownTextKt$MarkdownDocument$blocks$parsed$2$1(markdown, styles, null);
                        composerStartRestartGroup.updateRememberedValue(markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue);
                    } else {
                        markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue = new MarkdownTextKt$MarkdownDocument$blocks$parsed$2$1(markdown, styles, null);
                        composerStartRestartGroup.updateRememberedValue(markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    i7 = 2023513938;
                    listMarkdownDocument$lambda$7 = MarkdownDocument$lambda$7(SnapshotStateKt.produceState(listEmptyList3, markdown, styles, (Function2) markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    i7 = 2023513938;
                    composerStartRestartGroup.startReplaceGroup(296515358);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    if ((i3 & 14) == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zChanged2 = z7 | composerStartRestartGroup.changed(styles);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue = MarkdownModel.INSTANCE.parse(markdown, styles);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = MarkdownModel.INSTANCE.parse(markdown, styles);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    listMarkdownDocument$lambda$7 = (List) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endReplaceGroup();
                }
                ProvidableCompositionLocal<Context> localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i7, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume6 = composerStartRestartGroup.consume(localContext3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume6;
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged3 = composerStartRestartGroup.changed(context);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3) {
                    objRememberedValue2 = new UriHandler() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$MarkdownDocument$uriHandler$1$1
                        @Override // androidx.compose.ui.platform.UriHandler
                        public void openUri(String uri) {
                            Function1<String, Boolean> open;
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            if ((StringsKt.startsWith(uri, "https://", true) || StringsKt.startsWith(uri, "http://", true)) && (open = InAppLinks.INSTANCE.getOpen()) != null && open.invoke(uri).booleanValue()) {
                                return;
                            }
                            try {
                                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(uri)).addFlags(268435456));
                            } catch (ActivityNotFoundException unused) {
                                Toast.makeText(context, UiTextKt.tr(R.string.no_app_for_link, new Object[0]), 0).show();
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new UriHandler() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$MarkdownDocument$uriHandler$1$1
                        @Override // androidx.compose.ui.platform.UriHandler
                        public void openUri(String uri) {
                            Function1<String, Boolean> open;
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            if ((StringsKt.startsWith(uri, "https://", true) || StringsKt.startsWith(uri, "http://", true)) && (open = InAppLinks.INSTANCE.getOpen()) != null && open.invoke(uri).booleanValue()) {
                                return;
                            }
                            try {
                                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(uri)).addFlags(268435456));
                            } catch (ActivityNotFoundException unused) {
                                Toast.makeText(context, UiTextKt.tr(R.string.no_app_for_link, new Object[0]), 0).show();
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{CompositionLocalsKt.getLocalUriHandler().provides((MarkdownTextKt$MarkdownDocument$uriHandler$1$1) objRememberedValue2), LocalReportStyle.provides(Boolean.valueOf(z4))}, ComposableLambdaKt.rememberComposableLambda(1634623808, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MarkdownTextKt.MarkdownDocument.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i9) {
                        if ((i9 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1634623808, i9, -1, "com.wangzan101.mika.ui.MarkdownDocument.<anonymous> (MarkdownText.kt:165)");
                        }
                        content.invoke(listMarkdownDocument$lambda$7, composer2, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z8 = z4;
                z9 = z5;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MarkdownTextKt.MarkdownDocument$lambda$10(markdown, z9, z8, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        z3 = z;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                z4 = z2;
                if (composerStartRestartGroup.changed(z4)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i2 & 8) != 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changedInstance(content)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i3 |= i6;
            }
            if ((i3 & 1171) == 1170) {
                if (i8 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z4 = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1179300352, i3, -1, "com.wangzan101.mika.ui.MarkdownDocument (MarkdownText.kt:134)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                ProvidableCompositionLocal<MarkdownLook> providableCompositionLocal4 = LocalMarkdownLook;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume7 = composerStartRestartGroup.consume(providableCompositionLocal4);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                markdownLook = (MarkdownLook) objConsume7;
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                boolean zChanged8 = composerStartRestartGroup.changed(colors);
                if ((i3 & 896) == 256) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zChanged = zChanged8 | z6 | composerStartRestartGroup.changed(markdownLook);
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    MarkdownModel.Styles.Companion companion7 = MarkdownModel.Styles.INSTANCE;
                    companion = FontWeight.INSTANCE;
                    if (z4) {
                        semiBold = companion.getBold();
                    } else {
                        semiBold = companion.getSemiBold();
                    }
                    FontWeight fontWeight6 = semiBold;
                    long jM9106getStrongInk0d7_KjU6 = markdownLook.m9106getStrongInk0d7_KjU();
                    jM9103getCodeFill0d7_KjU = markdownLook.m9103getCodeFill0d7_KjU();
                    if (jM9103getCodeFill0d7_KjU == 16) {
                        jM9103getCodeFill0d7_KjU = colors.getFill();
                    }
                    objM9115of0YGnOg8 = companion7.m9115of0YGnOg8(colors, fontWeight6, jM9106getStrongInk0d7_KjU6, jM9103getCodeFill0d7_KjU);
                    composerStartRestartGroup.updateRememberedValue(objM9115of0YGnOg8);
                } else {
                    MarkdownModel.Styles.Companion companion8 = MarkdownModel.Styles.INSTANCE;
                    companion = FontWeight.INSTANCE;
                    if (z4) {
                        semiBold = companion.getBold();
                    } else {
                        semiBold = companion.getSemiBold();
                    }
                    FontWeight fontWeight7 = semiBold;
                    long jM9106getStrongInk0d7_KjU7 = markdownLook.m9106getStrongInk0d7_KjU();
                    jM9103getCodeFill0d7_KjU = markdownLook.m9103getCodeFill0d7_KjU();
                    if (jM9103getCodeFill0d7_KjU == 16) {
                        jM9103getCodeFill0d7_KjU = colors.getFill();
                    }
                    objM9115of0YGnOg8 = companion8.m9115of0YGnOg8(colors, fontWeight7, jM9106getStrongInk0d7_KjU7, jM9103getCodeFill0d7_KjU);
                    composerStartRestartGroup.updateRememberedValue(objM9115of0YGnOg8);
                }
                styles = (MarkdownModel.Styles) objM9115of0YGnOg8;
                composerStartRestartGroup.endReplaceGroup();
                if (z5) {
                    composerStartRestartGroup.startReplaceGroup(296296839);
                    List listEmptyList4 = CollectionsKt.emptyList();
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    if ((i3 & 14) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zChanged4 = z10 | composerStartRestartGroup.changed(styles);
                    markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged4) {
                        markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue = new MarkdownTextKt$MarkdownDocument$blocks$parsed$2$1(markdown, styles, null);
                        composerStartRestartGroup.updateRememberedValue(markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue);
                    } else {
                        markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue = new MarkdownTextKt$MarkdownDocument$blocks$parsed$2$1(markdown, styles, null);
                        composerStartRestartGroup.updateRememberedValue(markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    i7 = 2023513938;
                    listMarkdownDocument$lambda$7 = MarkdownDocument$lambda$7(SnapshotStateKt.produceState(listEmptyList4, markdown, styles, (Function2) markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    i7 = 2023513938;
                    composerStartRestartGroup.startReplaceGroup(296515358);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    if ((i3 & 14) == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zChanged2 = z7 | composerStartRestartGroup.changed(styles);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue = MarkdownModel.INSTANCE.parse(markdown, styles);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = MarkdownModel.INSTANCE.parse(markdown, styles);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    listMarkdownDocument$lambda$7 = (List) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endReplaceGroup();
                }
                ProvidableCompositionLocal<Context> localContext4 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i7, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume8 = composerStartRestartGroup.consume(localContext4);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume8;
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged3 = composerStartRestartGroup.changed(context);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3) {
                    objRememberedValue2 = new UriHandler() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$MarkdownDocument$uriHandler$1$1
                        @Override // androidx.compose.ui.platform.UriHandler
                        public void openUri(String uri) {
                            Function1<String, Boolean> open;
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            if ((StringsKt.startsWith(uri, "https://", true) || StringsKt.startsWith(uri, "http://", true)) && (open = InAppLinks.INSTANCE.getOpen()) != null && open.invoke(uri).booleanValue()) {
                                return;
                            }
                            try {
                                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(uri)).addFlags(268435456));
                            } catch (ActivityNotFoundException unused) {
                                Toast.makeText(context, UiTextKt.tr(R.string.no_app_for_link, new Object[0]), 0).show();
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new UriHandler() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$MarkdownDocument$uriHandler$1$1
                        @Override // androidx.compose.ui.platform.UriHandler
                        public void openUri(String uri) {
                            Function1<String, Boolean> open;
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            if ((StringsKt.startsWith(uri, "https://", true) || StringsKt.startsWith(uri, "http://", true)) && (open = InAppLinks.INSTANCE.getOpen()) != null && open.invoke(uri).booleanValue()) {
                                return;
                            }
                            try {
                                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(uri)).addFlags(268435456));
                            } catch (ActivityNotFoundException unused) {
                                Toast.makeText(context, UiTextKt.tr(R.string.no_app_for_link, new Object[0]), 0).show();
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{CompositionLocalsKt.getLocalUriHandler().provides((MarkdownTextKt$MarkdownDocument$uriHandler$1$1) objRememberedValue2), LocalReportStyle.provides(Boolean.valueOf(z4))}, ComposableLambdaKt.rememberComposableLambda(1634623808, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MarkdownTextKt.MarkdownDocument.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i9) {
                        if ((i9 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1634623808, i9, -1, "com.wangzan101.mika.ui.MarkdownDocument.<anonymous> (MarkdownText.kt:165)");
                        }
                        content.invoke(listMarkdownDocument$lambda$7, composer2, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z8 = z4;
                z9 = z5;
            } else {
                if (i8 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z4 = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1179300352, i3, -1, "com.wangzan101.mika.ui.MarkdownDocument (MarkdownText.kt:134)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                ProvidableCompositionLocal<MarkdownLook> providableCompositionLocal5 = LocalMarkdownLook;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume9 = composerStartRestartGroup.consume(providableCompositionLocal5);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                markdownLook = (MarkdownLook) objConsume9;
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                boolean zChanged9 = composerStartRestartGroup.changed(colors);
                if ((i3 & 896) == 256) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zChanged = zChanged9 | z6 | composerStartRestartGroup.changed(markdownLook);
                Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    MarkdownModel.Styles.Companion companion9 = MarkdownModel.Styles.INSTANCE;
                    companion = FontWeight.INSTANCE;
                    if (z4) {
                        semiBold = companion.getBold();
                    } else {
                        semiBold = companion.getSemiBold();
                    }
                    FontWeight fontWeight8 = semiBold;
                    long jM9106getStrongInk0d7_KjU8 = markdownLook.m9106getStrongInk0d7_KjU();
                    jM9103getCodeFill0d7_KjU = markdownLook.m9103getCodeFill0d7_KjU();
                    if (jM9103getCodeFill0d7_KjU == 16) {
                        jM9103getCodeFill0d7_KjU = colors.getFill();
                    }
                    objM9115of0YGnOg8 = companion9.m9115of0YGnOg8(colors, fontWeight8, jM9106getStrongInk0d7_KjU8, jM9103getCodeFill0d7_KjU);
                    composerStartRestartGroup.updateRememberedValue(objM9115of0YGnOg8);
                } else {
                    MarkdownModel.Styles.Companion companion10 = MarkdownModel.Styles.INSTANCE;
                    companion = FontWeight.INSTANCE;
                    if (z4) {
                        semiBold = companion.getBold();
                    } else {
                        semiBold = companion.getSemiBold();
                    }
                    FontWeight fontWeight9 = semiBold;
                    long jM9106getStrongInk0d7_KjU9 = markdownLook.m9106getStrongInk0d7_KjU();
                    jM9103getCodeFill0d7_KjU = markdownLook.m9103getCodeFill0d7_KjU();
                    if (jM9103getCodeFill0d7_KjU == 16) {
                        jM9103getCodeFill0d7_KjU = colors.getFill();
                    }
                    objM9115of0YGnOg8 = companion10.m9115of0YGnOg8(colors, fontWeight9, jM9106getStrongInk0d7_KjU9, jM9103getCodeFill0d7_KjU);
                    composerStartRestartGroup.updateRememberedValue(objM9115of0YGnOg8);
                }
                styles = (MarkdownModel.Styles) objM9115of0YGnOg8;
                composerStartRestartGroup.endReplaceGroup();
                if (z5) {
                    composerStartRestartGroup.startReplaceGroup(296296839);
                    List listEmptyList5 = CollectionsKt.emptyList();
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    if ((i3 & 14) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zChanged4 = z10 | composerStartRestartGroup.changed(styles);
                    markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged4) {
                        markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue = new MarkdownTextKt$MarkdownDocument$blocks$parsed$2$1(markdown, styles, null);
                        composerStartRestartGroup.updateRememberedValue(markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue);
                    } else {
                        markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue = new MarkdownTextKt$MarkdownDocument$blocks$parsed$2$1(markdown, styles, null);
                        composerStartRestartGroup.updateRememberedValue(markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    i7 = 2023513938;
                    listMarkdownDocument$lambda$7 = MarkdownDocument$lambda$7(SnapshotStateKt.produceState(listEmptyList5, markdown, styles, (Function2) markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    i7 = 2023513938;
                    composerStartRestartGroup.startReplaceGroup(296515358);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    if ((i3 & 14) == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zChanged2 = z7 | composerStartRestartGroup.changed(styles);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue = MarkdownModel.INSTANCE.parse(markdown, styles);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = MarkdownModel.INSTANCE.parse(markdown, styles);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    listMarkdownDocument$lambda$7 = (List) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endReplaceGroup();
                }
                ProvidableCompositionLocal<Context> localContext5 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i7, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume10 = composerStartRestartGroup.consume(localContext5);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume10;
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged3 = composerStartRestartGroup.changed(context);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3) {
                    objRememberedValue2 = new UriHandler() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$MarkdownDocument$uriHandler$1$1
                        @Override // androidx.compose.ui.platform.UriHandler
                        public void openUri(String uri) {
                            Function1<String, Boolean> open;
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            if ((StringsKt.startsWith(uri, "https://", true) || StringsKt.startsWith(uri, "http://", true)) && (open = InAppLinks.INSTANCE.getOpen()) != null && open.invoke(uri).booleanValue()) {
                                return;
                            }
                            try {
                                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(uri)).addFlags(268435456));
                            } catch (ActivityNotFoundException unused) {
                                Toast.makeText(context, UiTextKt.tr(R.string.no_app_for_link, new Object[0]), 0).show();
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new UriHandler() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$MarkdownDocument$uriHandler$1$1
                        @Override // androidx.compose.ui.platform.UriHandler
                        public void openUri(String uri) {
                            Function1<String, Boolean> open;
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            if ((StringsKt.startsWith(uri, "https://", true) || StringsKt.startsWith(uri, "http://", true)) && (open = InAppLinks.INSTANCE.getOpen()) != null && open.invoke(uri).booleanValue()) {
                                return;
                            }
                            try {
                                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(uri)).addFlags(268435456));
                            } catch (ActivityNotFoundException unused) {
                                Toast.makeText(context, UiTextKt.tr(R.string.no_app_for_link, new Object[0]), 0).show();
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{CompositionLocalsKt.getLocalUriHandler().provides((MarkdownTextKt$MarkdownDocument$uriHandler$1$1) objRememberedValue2), LocalReportStyle.provides(Boolean.valueOf(z4))}, ComposableLambdaKt.rememberComposableLambda(1634623808, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MarkdownTextKt.MarkdownDocument.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i9) {
                        if ((i9 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1634623808, i9, -1, "com.wangzan101.mika.ui.MarkdownDocument.<anonymous> (MarkdownText.kt:165)");
                        }
                        content.invoke(listMarkdownDocument$lambda$7, composer2, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z8 = z4;
                z9 = z5;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MarkdownTextKt.MarkdownDocument$lambda$10(markdown, z9, z8, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        z4 = z2;
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            if (composerStartRestartGroup.changedInstance(content)) {
                i6 = 2048;
            } else {
                i6 = 1024;
            }
            i3 |= i6;
        }
        if ((i3 & 1171) == 1170) {
            if (i8 != 0) {
                z5 = false;
            } else {
                z5 = z3;
            }
            if (i4 != 0) {
                z4 = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1179300352, i3, -1, "com.wangzan101.mika.ui.MarkdownDocument (MarkdownText.kt:134)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ProvidableCompositionLocal<MarkdownLook> providableCompositionLocal6 = LocalMarkdownLook;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume11 = composerStartRestartGroup.consume(providableCompositionLocal6);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            markdownLook = (MarkdownLook) objConsume11;
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChanged10 = composerStartRestartGroup.changed(colors);
            if ((i3 & 896) == 256) {
                z6 = true;
            } else {
                z6 = false;
            }
            zChanged = zChanged10 | z6 | composerStartRestartGroup.changed(markdownLook);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                MarkdownModel.Styles.Companion companion11 = MarkdownModel.Styles.INSTANCE;
                companion = FontWeight.INSTANCE;
                if (z4) {
                    semiBold = companion.getBold();
                } else {
                    semiBold = companion.getSemiBold();
                }
                FontWeight fontWeight10 = semiBold;
                long jM9106getStrongInk0d7_KjU10 = markdownLook.m9106getStrongInk0d7_KjU();
                jM9103getCodeFill0d7_KjU = markdownLook.m9103getCodeFill0d7_KjU();
                if (jM9103getCodeFill0d7_KjU == 16) {
                    jM9103getCodeFill0d7_KjU = colors.getFill();
                }
                objM9115of0YGnOg8 = companion11.m9115of0YGnOg8(colors, fontWeight10, jM9106getStrongInk0d7_KjU10, jM9103getCodeFill0d7_KjU);
                composerStartRestartGroup.updateRememberedValue(objM9115of0YGnOg8);
            } else {
                MarkdownModel.Styles.Companion companion12 = MarkdownModel.Styles.INSTANCE;
                companion = FontWeight.INSTANCE;
                if (z4) {
                    semiBold = companion.getBold();
                } else {
                    semiBold = companion.getSemiBold();
                }
                FontWeight fontWeight11 = semiBold;
                long jM9106getStrongInk0d7_KjU11 = markdownLook.m9106getStrongInk0d7_KjU();
                jM9103getCodeFill0d7_KjU = markdownLook.m9103getCodeFill0d7_KjU();
                if (jM9103getCodeFill0d7_KjU == 16) {
                    jM9103getCodeFill0d7_KjU = colors.getFill();
                }
                objM9115of0YGnOg8 = companion12.m9115of0YGnOg8(colors, fontWeight11, jM9106getStrongInk0d7_KjU11, jM9103getCodeFill0d7_KjU);
                composerStartRestartGroup.updateRememberedValue(objM9115of0YGnOg8);
            }
            styles = (MarkdownModel.Styles) objM9115of0YGnOg8;
            composerStartRestartGroup.endReplaceGroup();
            if (z5) {
                composerStartRestartGroup.startReplaceGroup(296296839);
                List listEmptyList6 = CollectionsKt.emptyList();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                if ((i3 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zChanged4 = z10 | composerStartRestartGroup.changed(styles);
                markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged4) {
                    markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue = new MarkdownTextKt$MarkdownDocument$blocks$parsed$2$1(markdown, styles, null);
                    composerStartRestartGroup.updateRememberedValue(markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue);
                } else {
                    markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue = new MarkdownTextKt$MarkdownDocument$blocks$parsed$2$1(markdown, styles, null);
                    composerStartRestartGroup.updateRememberedValue(markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                i7 = 2023513938;
                listMarkdownDocument$lambda$7 = MarkdownDocument$lambda$7(SnapshotStateKt.produceState(listEmptyList6, markdown, styles, (Function2) markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                composerStartRestartGroup.endReplaceGroup();
            } else {
                i7 = 2023513938;
                composerStartRestartGroup.startReplaceGroup(296515358);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                if ((i3 & 14) == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zChanged2 = z7 | composerStartRestartGroup.changed(styles);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue = MarkdownModel.INSTANCE.parse(markdown, styles);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = MarkdownModel.INSTANCE.parse(markdown, styles);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                listMarkdownDocument$lambda$7 = (List) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceGroup();
            }
            ProvidableCompositionLocal<Context> localContext6 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i7, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume12 = composerStartRestartGroup.consume(localContext6);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            context = (Context) objConsume12;
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged3 = composerStartRestartGroup.changed(context);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged3) {
                objRememberedValue2 = new UriHandler() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$MarkdownDocument$uriHandler$1$1
                    @Override // androidx.compose.ui.platform.UriHandler
                    public void openUri(String uri) {
                        Function1<String, Boolean> open;
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        if ((StringsKt.startsWith(uri, "https://", true) || StringsKt.startsWith(uri, "http://", true)) && (open = InAppLinks.INSTANCE.getOpen()) != null && open.invoke(uri).booleanValue()) {
                            return;
                        }
                        try {
                            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(uri)).addFlags(268435456));
                        } catch (ActivityNotFoundException unused) {
                            Toast.makeText(context, UiTextKt.tr(R.string.no_app_for_link, new Object[0]), 0).show();
                        }
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new UriHandler() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$MarkdownDocument$uriHandler$1$1
                    @Override // androidx.compose.ui.platform.UriHandler
                    public void openUri(String uri) {
                        Function1<String, Boolean> open;
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        if ((StringsKt.startsWith(uri, "https://", true) || StringsKt.startsWith(uri, "http://", true)) && (open = InAppLinks.INSTANCE.getOpen()) != null && open.invoke(uri).booleanValue()) {
                            return;
                        }
                        try {
                            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(uri)).addFlags(268435456));
                        } catch (ActivityNotFoundException unused) {
                            Toast.makeText(context, UiTextKt.tr(R.string.no_app_for_link, new Object[0]), 0).show();
                        }
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{CompositionLocalsKt.getLocalUriHandler().provides((MarkdownTextKt$MarkdownDocument$uriHandler$1$1) objRememberedValue2), LocalReportStyle.provides(Boolean.valueOf(z4))}, ComposableLambdaKt.rememberComposableLambda(1634623808, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MarkdownTextKt.MarkdownDocument.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i9) {
                    if ((i9 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1634623808, i9, -1, "com.wangzan101.mika.ui.MarkdownDocument.<anonymous> (MarkdownText.kt:165)");
                    }
                    content.invoke(listMarkdownDocument$lambda$7, composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z8 = z4;
            z9 = z5;
        } else {
            if (i8 != 0) {
                z5 = false;
            } else {
                z5 = z3;
            }
            if (i4 != 0) {
                z4 = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1179300352, i3, -1, "com.wangzan101.mika.ui.MarkdownDocument (MarkdownText.kt:134)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ProvidableCompositionLocal<MarkdownLook> providableCompositionLocal7 = LocalMarkdownLook;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume13 = composerStartRestartGroup.consume(providableCompositionLocal7);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            markdownLook = (MarkdownLook) objConsume13;
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChanged11 = composerStartRestartGroup.changed(colors);
            if ((i3 & 896) == 256) {
                z6 = true;
            } else {
                z6 = false;
            }
            zChanged = zChanged11 | z6 | composerStartRestartGroup.changed(markdownLook);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                MarkdownModel.Styles.Companion companion13 = MarkdownModel.Styles.INSTANCE;
                companion = FontWeight.INSTANCE;
                if (z4) {
                    semiBold = companion.getBold();
                } else {
                    semiBold = companion.getSemiBold();
                }
                FontWeight fontWeight12 = semiBold;
                long jM9106getStrongInk0d7_KjU12 = markdownLook.m9106getStrongInk0d7_KjU();
                jM9103getCodeFill0d7_KjU = markdownLook.m9103getCodeFill0d7_KjU();
                if (jM9103getCodeFill0d7_KjU == 16) {
                    jM9103getCodeFill0d7_KjU = colors.getFill();
                }
                objM9115of0YGnOg8 = companion13.m9115of0YGnOg8(colors, fontWeight12, jM9106getStrongInk0d7_KjU12, jM9103getCodeFill0d7_KjU);
                composerStartRestartGroup.updateRememberedValue(objM9115of0YGnOg8);
            } else {
                MarkdownModel.Styles.Companion companion14 = MarkdownModel.Styles.INSTANCE;
                companion = FontWeight.INSTANCE;
                if (z4) {
                    semiBold = companion.getBold();
                } else {
                    semiBold = companion.getSemiBold();
                }
                FontWeight fontWeight13 = semiBold;
                long jM9106getStrongInk0d7_KjU13 = markdownLook.m9106getStrongInk0d7_KjU();
                jM9103getCodeFill0d7_KjU = markdownLook.m9103getCodeFill0d7_KjU();
                if (jM9103getCodeFill0d7_KjU == 16) {
                    jM9103getCodeFill0d7_KjU = colors.getFill();
                }
                objM9115of0YGnOg8 = companion14.m9115of0YGnOg8(colors, fontWeight13, jM9106getStrongInk0d7_KjU13, jM9103getCodeFill0d7_KjU);
                composerStartRestartGroup.updateRememberedValue(objM9115of0YGnOg8);
            }
            styles = (MarkdownModel.Styles) objM9115of0YGnOg8;
            composerStartRestartGroup.endReplaceGroup();
            if (z5) {
                composerStartRestartGroup.startReplaceGroup(296296839);
                List listEmptyList7 = CollectionsKt.emptyList();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                if ((i3 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zChanged4 = z10 | composerStartRestartGroup.changed(styles);
                markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged4) {
                    markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue = new MarkdownTextKt$MarkdownDocument$blocks$parsed$2$1(markdown, styles, null);
                    composerStartRestartGroup.updateRememberedValue(markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue);
                } else {
                    markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue = new MarkdownTextKt$MarkdownDocument$blocks$parsed$2$1(markdown, styles, null);
                    composerStartRestartGroup.updateRememberedValue(markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                i7 = 2023513938;
                listMarkdownDocument$lambda$7 = MarkdownDocument$lambda$7(SnapshotStateKt.produceState(listEmptyList7, markdown, styles, (Function2) markdownTextKt$MarkdownDocument$blocks$parsed$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                composerStartRestartGroup.endReplaceGroup();
            } else {
                i7 = 2023513938;
                composerStartRestartGroup.startReplaceGroup(296515358);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                if ((i3 & 14) == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zChanged2 = z7 | composerStartRestartGroup.changed(styles);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue = MarkdownModel.INSTANCE.parse(markdown, styles);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = MarkdownModel.INSTANCE.parse(markdown, styles);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                listMarkdownDocument$lambda$7 = (List) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceGroup();
            }
            ProvidableCompositionLocal<Context> localContext7 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i7, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume14 = composerStartRestartGroup.consume(localContext7);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            context = (Context) objConsume14;
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged3 = composerStartRestartGroup.changed(context);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged3) {
                objRememberedValue2 = new UriHandler() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$MarkdownDocument$uriHandler$1$1
                    @Override // androidx.compose.ui.platform.UriHandler
                    public void openUri(String uri) {
                        Function1<String, Boolean> open;
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        if ((StringsKt.startsWith(uri, "https://", true) || StringsKt.startsWith(uri, "http://", true)) && (open = InAppLinks.INSTANCE.getOpen()) != null && open.invoke(uri).booleanValue()) {
                            return;
                        }
                        try {
                            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(uri)).addFlags(268435456));
                        } catch (ActivityNotFoundException unused) {
                            Toast.makeText(context, UiTextKt.tr(R.string.no_app_for_link, new Object[0]), 0).show();
                        }
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new UriHandler() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$MarkdownDocument$uriHandler$1$1
                    @Override // androidx.compose.ui.platform.UriHandler
                    public void openUri(String uri) {
                        Function1<String, Boolean> open;
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        if ((StringsKt.startsWith(uri, "https://", true) || StringsKt.startsWith(uri, "http://", true)) && (open = InAppLinks.INSTANCE.getOpen()) != null && open.invoke(uri).booleanValue()) {
                            return;
                        }
                        try {
                            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(uri)).addFlags(268435456));
                        } catch (ActivityNotFoundException unused) {
                            Toast.makeText(context, UiTextKt.tr(R.string.no_app_for_link, new Object[0]), 0).show();
                        }
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{CompositionLocalsKt.getLocalUriHandler().provides((MarkdownTextKt$MarkdownDocument$uriHandler$1$1) objRememberedValue2), LocalReportStyle.provides(Boolean.valueOf(z4))}, ComposableLambdaKt.rememberComposableLambda(1634623808, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MarkdownTextKt.MarkdownDocument.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i9) {
                    if ((i9 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1634623808, i9, -1, "com.wangzan101.mika.ui.MarkdownDocument.<anonymous> (MarkdownText.kt:165)");
                    }
                    content.invoke(listMarkdownDocument$lambda$7, composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z8 = z4;
            z9 = z5;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MarkdownTextKt.MarkdownDocument$lambda$10(markdown, z9, z8, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:76:0x0116  */
    /* JADX WARN: Code duplicated, block: B:79:0x0122  */
    /* JADX WARN: Code duplicated, block: B:80:0x0126  */
    /* JADX WARN: Code duplicated, block: B:83:0x014b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0159  */
    /* JADX WARN: Code duplicated, block: B:89:0x018f A[LOOP:0: B:87:0x0189->B:89:0x018f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:92:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:96:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    public static final void MarkdownBlocks(final List<? extends MdBlock> blocks, final TextStyle style, Modifier modifier, int i, int i2, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        Modifier.Companion companion;
        int i12;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Iterator<T> it;
        final int i13;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(blocks, "blocks");
        Intrinsics.checkNotNullParameter(style, "style");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2053106997);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerStartRestartGroup.changedInstance(blocks) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(style) ? 32 : 16;
        }
        int i14 = i4 & 4;
        if (i14 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    i7 = i;
                    if (composerStartRestartGroup.changed(i7)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i5 |= i8;
                }
                i9 = i4 & 16;
                if (i9 != 0) {
                    if ((i3 & CpioConstants.C_ISBLK) == 0) {
                        i10 = i2;
                        if (composerStartRestartGroup.changed(i10)) {
                            i11 = 16384;
                        } else {
                            i11 = 8192;
                        }
                        i5 |= i11;
                    }
                    if ((i5 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                        if (i14 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i6 != 0) {
                            i7 = 0;
                        }
                        if (i9 != 0) {
                            i12 = 8;
                        } else {
                            i12 = i10;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2053106997, i5, -1, "com.wangzan101.mika.ui.MarkdownBlocks (MarkdownText.kt:170)");
                        }
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(i12));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(-2131858492);
                        it = blocks.iterator();
                        while (it.hasNext()) {
                            Block((MdBlock) it.next(), style, i7, composerStartRestartGroup, (i5 & 112) | ((i5 >> 3) & 896));
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        i13 = i7;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        companion = modifier2;
                        i13 = i7;
                        i12 = i10;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final Modifier modifier3 = companion;
                        final int i15 = i12;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return MarkdownTextKt.MarkdownBlocks$lambda$13(blocks, style, modifier3, i13, i15, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= CpioConstants.C_ISBLK;
                i10 = i2;
                if ((i5 & 9363) == 9362) {
                    if (i14 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i6 != 0) {
                        i7 = 0;
                    }
                    if (i9 != 0) {
                        i12 = 8;
                    } else {
                        i12 = i10;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2053106997, i5, -1, "com.wangzan101.mika.ui.MarkdownBlocks (MarkdownText.kt:170)");
                    }
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(i12));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-2131858492);
                    it = blocks.iterator();
                    while (it.hasNext()) {
                        Block((MdBlock) it.next(), style, i7, composerStartRestartGroup, (i5 & 112) | ((i5 >> 3) & 896));
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i13 = i7;
                } else {
                    if (i14 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i6 != 0) {
                        i7 = 0;
                    }
                    if (i9 != 0) {
                        i12 = 8;
                    } else {
                        i12 = i10;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2053106997, i5, -1, "com.wangzan101.mika.ui.MarkdownBlocks (MarkdownText.kt:170)");
                    }
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_6 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(i12));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_6, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-2131858492);
                    it = blocks.iterator();
                    while (it.hasNext()) {
                        Block((MdBlock) it.next(), style, i7, composerStartRestartGroup, (i5 & 112) | ((i5 >> 3) & 896));
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i13 = i7;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier4 = companion;
                    final int i16 = i12;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MarkdownTextKt.MarkdownBlocks$lambda$13(blocks, style, modifier4, i13, i16, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 3072;
            i7 = i;
            i9 = i4 & 16;
            if (i9 != 0) {
                if ((i3 & CpioConstants.C_ISBLK) == 0) {
                    i10 = i2;
                    if (composerStartRestartGroup.changed(i10)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i5 |= i11;
                }
                if ((i5 & 9363) == 9362) {
                    if (i14 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i6 != 0) {
                        i7 = 0;
                    }
                    if (i9 != 0) {
                        i12 = 8;
                    } else {
                        i12 = i10;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2053106997, i5, -1, "com.wangzan101.mika.ui.MarkdownBlocks (MarkdownText.kt:170)");
                    }
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_7 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(i12));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_7, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-2131858492);
                    it = blocks.iterator();
                    while (it.hasNext()) {
                        Block((MdBlock) it.next(), style, i7, composerStartRestartGroup, (i5 & 112) | ((i5 >> 3) & 896));
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i13 = i7;
                } else {
                    if (i14 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i6 != 0) {
                        i7 = 0;
                    }
                    if (i9 != 0) {
                        i12 = 8;
                    } else {
                        i12 = i10;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2053106997, i5, -1, "com.wangzan101.mika.ui.MarkdownBlocks (MarkdownText.kt:170)");
                    }
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_8 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(i12));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_8, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-2131858492);
                    it = blocks.iterator();
                    while (it.hasNext()) {
                        Block((MdBlock) it.next(), style, i7, composerStartRestartGroup, (i5 & 112) | ((i5 >> 3) & 896));
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i13 = i7;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier5 = companion;
                    final int i17 = i12;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MarkdownTextKt.MarkdownBlocks$lambda$13(blocks, style, modifier5, i13, i17, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= CpioConstants.C_ISBLK;
            i10 = i2;
            if ((i5 & 9363) == 9362) {
                if (i14 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i6 != 0) {
                    i7 = 0;
                }
                if (i9 != 0) {
                    i12 = 8;
                } else {
                    i12 = i10;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2053106997, i5, -1, "com.wangzan101.mika.ui.MarkdownBlocks (MarkdownText.kt:170)");
                }
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_9 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(i12));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_9, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-2131858492);
                it = blocks.iterator();
                while (it.hasNext()) {
                    Block((MdBlock) it.next(), style, i7, composerStartRestartGroup, (i5 & 112) | ((i5 >> 3) & 896));
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i13 = i7;
            } else {
                if (i14 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i6 != 0) {
                    i7 = 0;
                }
                if (i9 != 0) {
                    i12 = 8;
                } else {
                    i12 = i10;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2053106997, i5, -1, "com.wangzan101.mika.ui.MarkdownBlocks (MarkdownText.kt:170)");
                }
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_10 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(i12));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_10, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-2131858492);
                it = blocks.iterator();
                while (it.hasNext()) {
                    Block((MdBlock) it.next(), style, i7, composerStartRestartGroup, (i5 & 112) | ((i5 >> 3) & 896));
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i13 = i7;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Modifier modifier6 = companion;
                final int i18 = i12;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MarkdownTextKt.MarkdownBlocks$lambda$13(blocks, style, modifier6, i13, i18, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                i7 = i;
                if (composerStartRestartGroup.changed(i7)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i5 |= i8;
            }
            i9 = i4 & 16;
            if (i9 != 0) {
                if ((i3 & CpioConstants.C_ISBLK) == 0) {
                    i10 = i2;
                    if (composerStartRestartGroup.changed(i10)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i5 |= i11;
                }
                if ((i5 & 9363) == 9362) {
                    if (i14 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i6 != 0) {
                        i7 = 0;
                    }
                    if (i9 != 0) {
                        i12 = 8;
                    } else {
                        i12 = i10;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2053106997, i5, -1, "com.wangzan101.mika.ui.MarkdownBlocks (MarkdownText.kt:170)");
                    }
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_11 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(i12));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy8 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_11, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-2131858492);
                    it = blocks.iterator();
                    while (it.hasNext()) {
                        Block((MdBlock) it.next(), style, i7, composerStartRestartGroup, (i5 & 112) | ((i5 >> 3) & 896));
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i13 = i7;
                } else {
                    if (i14 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i6 != 0) {
                        i7 = 0;
                    }
                    if (i9 != 0) {
                        i12 = 8;
                    } else {
                        i12 = i10;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2053106997, i5, -1, "com.wangzan101.mika.ui.MarkdownBlocks (MarkdownText.kt:170)");
                    }
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_12 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(i12));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy9 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_12, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance9 = ColumnScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-2131858492);
                    it = blocks.iterator();
                    while (it.hasNext()) {
                        Block((MdBlock) it.next(), style, i7, composerStartRestartGroup, (i5 & 112) | ((i5 >> 3) & 896));
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i13 = i7;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier7 = companion;
                    final int i19 = i12;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MarkdownTextKt.MarkdownBlocks$lambda$13(blocks, style, modifier7, i13, i19, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= CpioConstants.C_ISBLK;
            i10 = i2;
            if ((i5 & 9363) == 9362) {
                if (i14 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i6 != 0) {
                    i7 = 0;
                }
                if (i9 != 0) {
                    i12 = 8;
                } else {
                    i12 = i10;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2053106997, i5, -1, "com.wangzan101.mika.ui.MarkdownBlocks (MarkdownText.kt:170)");
                }
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_13 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(i12));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy10 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_13, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance10 = ColumnScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-2131858492);
                it = blocks.iterator();
                while (it.hasNext()) {
                    Block((MdBlock) it.next(), style, i7, composerStartRestartGroup, (i5 & 112) | ((i5 >> 3) & 896));
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i13 = i7;
            } else {
                if (i14 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i6 != 0) {
                    i7 = 0;
                }
                if (i9 != 0) {
                    i12 = 8;
                } else {
                    i12 = i10;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2053106997, i5, -1, "com.wangzan101.mika.ui.MarkdownBlocks (MarkdownText.kt:170)");
                }
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_14 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(i12));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy11 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_14, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance11 = ColumnScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-2131858492);
                it = blocks.iterator();
                while (it.hasNext()) {
                    Block((MdBlock) it.next(), style, i7, composerStartRestartGroup, (i5 & 112) | ((i5 >> 3) & 896));
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i13 = i7;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Modifier modifier8 = companion;
                final int i110 = i12;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MarkdownTextKt.MarkdownBlocks$lambda$13(blocks, style, modifier8, i13, i110, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 3072;
        i7 = i;
        i9 = i4 & 16;
        if (i9 != 0) {
            if ((i3 & CpioConstants.C_ISBLK) == 0) {
                i10 = i2;
                if (composerStartRestartGroup.changed(i10)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i5 |= i11;
            }
            if ((i5 & 9363) == 9362) {
                if (i14 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i6 != 0) {
                    i7 = 0;
                }
                if (i9 != 0) {
                    i12 = 8;
                } else {
                    i12 = i10;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2053106997, i5, -1, "com.wangzan101.mika.ui.MarkdownBlocks (MarkdownText.kt:170)");
                }
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_15 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(i12));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy12 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_15, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance12 = ColumnScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-2131858492);
                it = blocks.iterator();
                while (it.hasNext()) {
                    Block((MdBlock) it.next(), style, i7, composerStartRestartGroup, (i5 & 112) | ((i5 >> 3) & 896));
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i13 = i7;
            } else {
                if (i14 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i6 != 0) {
                    i7 = 0;
                }
                if (i9 != 0) {
                    i12 = 8;
                } else {
                    i12 = i10;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2053106997, i5, -1, "com.wangzan101.mika.ui.MarkdownBlocks (MarkdownText.kt:170)");
                }
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_16 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(i12));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy13 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_16, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance13 = ColumnScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-2131858492);
                it = blocks.iterator();
                while (it.hasNext()) {
                    Block((MdBlock) it.next(), style, i7, composerStartRestartGroup, (i5 & 112) | ((i5 >> 3) & 896));
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i13 = i7;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Modifier modifier9 = companion;
                final int i111 = i12;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MarkdownTextKt.MarkdownBlocks$lambda$13(blocks, style, modifier9, i13, i111, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= CpioConstants.C_ISBLK;
        i10 = i2;
        if ((i5 & 9363) == 9362) {
            if (i14 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (i6 != 0) {
                i7 = 0;
            }
            if (i9 != 0) {
                i12 = 8;
            } else {
                i12 = i10;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2053106997, i5, -1, "com.wangzan101.mika.ui.MarkdownBlocks (MarkdownText.kt:170)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_17 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(i12));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy14 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_17, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance14 = ColumnScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-2131858492);
            it = blocks.iterator();
            while (it.hasNext()) {
                Block((MdBlock) it.next(), style, i7, composerStartRestartGroup, (i5 & 112) | ((i5 >> 3) & 896));
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            i13 = i7;
        } else {
            if (i14 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (i6 != 0) {
                i7 = 0;
            }
            if (i9 != 0) {
                i12 = 8;
            } else {
                i12 = i10;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2053106997, i5, -1, "com.wangzan101.mika.ui.MarkdownBlocks (MarkdownText.kt:170)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_18 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(i12));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy15 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_18, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap15 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance15 = ColumnScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-2131858492);
            it = blocks.iterator();
            while (it.hasNext()) {
                Block((MdBlock) it.next(), style, i7, composerStartRestartGroup, (i5 & 112) | ((i5 >> 3) & 896));
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            i13 = i7;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier10 = companion;
            final int i112 = i12;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MarkdownTextKt.MarkdownBlocks$lambda$13(blocks, style, modifier10, i13, i112, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void MarkdownBlock(final MdBlock b, final TextStyle style, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(b, "b");
        Intrinsics.checkNotNullParameter(style, "style");
        Composer composerStartRestartGroup = composer.startRestartGroup(1611417539);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(b) : composerStartRestartGroup.changedInstance(b) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(style) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1611417539, i2, -1, "com.wangzan101.mika.ui.MarkdownBlock (MarkdownText.kt:178)");
            }
            Block(b, style, 0, composerStartRestartGroup, (i2 & 14) | 384 | (i2 & 112));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MarkdownTextKt.MarkdownBlock$lambda$14(b, style, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final AnnotatedString withFind(CharSequence charSequence, FindHighlight findHighlight) {
        AnnotatedString annotatedString = charSequence instanceof AnnotatedString ? (AnnotatedString) charSequence : null;
        if (annotatedString == null) {
            annotatedString = new AnnotatedString(charSequence.toString(), null, null, 6, null);
        }
        if (findHighlight == null || findHighlight.getQuery().length() == 0) {
            return annotatedString;
        }
        List<IntRange> listFindRanges = TextFindKt.findRanges(charSequence, findHighlight.getQuery(), 1000);
        if (listFindRanges.isEmpty()) {
            return annotatedString;
        }
        IntRange intRange = charSequence == findHighlight.getFocus() ? (IntRange) CollectionsKt.getOrNull(listFindRanges, findHighlight.getFocusIndex()) : null;
        AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
        builder.append(annotatedString);
        for (IntRange intRange2 : listFindRanges) {
            builder.addStyle(new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, Intrinsics.areEqual(intRange2, intRange) ? findHighlight.getStrong() : findHighlight.getSoft(), (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 63487, (DefaultConstructorMarker) null), intRange2.getFirst(), intRange2.getLast() + 1);
        }
        return builder.toAnnotatedString();
    }

    private static final boolean getJustified(TextStyle textStyle) {
        return TextAlign.m6187equalsimpl0(textStyle.m5828getTextAligne0LSkKk(), TextAlign.INSTANCE.m6193getJustifye0LSkKk());
    }

    public static final List<IntRange> cjkGapRanges(String text, int i, int i2) {
        Intrinsics.checkNotNullParameter(text, "text");
        ArrayList arrayList = new ArrayList();
        while (i < i2) {
            int iCodePointAt = text.codePointAt(i);
            int iCharCount = Character.charCount(iCodePointAt) + i;
            if (isCjkLetter(iCodePointAt) && iCharCount < i2 && isCjkLetter(text.codePointAt(iCharCount))) {
                arrayList.add(RangesKt.until(i, iCharCount));
            }
            i = iCharCount;
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0244 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:0x0244 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x0244 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00da  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:63:0x0100  */
    /* JADX WARN: Code duplicated, block: B:65:0x0106  */
    /* JADX WARN: Code duplicated, block: B:66:0x0110  */
    /* JADX WARN: Code duplicated, block: B:68:0x0193  */
    /* JADX WARN: Code duplicated, block: B:69:0x0195  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:75:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:77:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:84:0x0203 A[LOOP:1: B:82:0x01fd->B:84:0x0203, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:90:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:93:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:97:0x02fd  */
    private static final void JustifiedText(final AnnotatedString annotatedString, final TextStyle textStyle, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Modifier modifier3;
        TextMeasurer textMeasurerRememberTextMeasurer;
        Density density;
        Object objRememberedValue;
        MutableIntState mutableIntState;
        boolean z;
        boolean z2;
        boolean zChanged;
        MutableIntState mutableIntState2;
        Modifier modifier4;
        Composer composer2;
        TextLayoutResult textLayoutResultM5763measurexDpz5zY$default;
        int i4;
        float fMo374toPxR2X_6o;
        float f;
        String text;
        AnnotatedString.Builder builder;
        int lineCount;
        int i5;
        Object annotatedString2;
        int lineStart;
        int lineEnd;
        float fJustifiedText$lambda$18;
        List<IntRange> listCjkGapRanges;
        float fCoerceAtMost;
        Composer composer3;
        Object objRememberedValue2;
        final Modifier modifier5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(209139469);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(annotatedString) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(textStyle) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            if ((i3 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(209139469, i3, -1, "com.wangzan101.mika.ui.JustifiedText (MarkdownText.kt:231)");
                }
                textMeasurerRememberTextMeasurer = TextMeasurerHelperKt.rememberTextMeasurer(0, composerStartRestartGroup, 0, 1);
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (Density) objConsume;
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableIntState = (MutableIntState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                int iJustifiedText$lambda$18 = JustifiedText$lambda$18(mutableIntState);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                if ((i3 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                if ((i3 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zChanged = z2 | z | composerStartRestartGroup.changed(iJustifiedText$lambda$18) | composerStartRestartGroup.changed(textMeasurerRememberTextMeasurer);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    if (JustifiedText$lambda$18(mutableIntState) <= 0) {
                        f = 0.0f;
                        mutableIntState2 = mutableIntState;
                        i4 = 1;
                        modifier4 = modifier3;
                        composer2 = composerStartRestartGroup;
                    } else {
                        mutableIntState2 = mutableIntState;
                        modifier4 = modifier3;
                        composer2 = composerStartRestartGroup;
                        textLayoutResultM5763measurexDpz5zY$default = TextMeasurer.m5763measurexDpz5zY$default(textMeasurerRememberTextMeasurer, annotatedString, textStyle.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m6196getStarte0LSkKk(), (16777183 & 65536) != 0 ? textStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle.paragraphStyle.getTextMotion() : null), 0, true, Integer.MAX_VALUE, null, ConstraintsKt.Constraints$default(0, JustifiedText$lambda$18(mutableIntState), 0, 0, 13, null), null, null, null, false, 1956, null);
                        i4 = 1;
                        if (textLayoutResultM5763measurexDpz5zY$default.getLineCount() <= 1) {
                            f = 0.0f;
                        } else {
                            fMo374toPxR2X_6o = density.mo374toPxR2X_6o(textStyle.m5818getFontSizeXSAIIZE());
                            f = 0.0f;
                            if (fMo374toPxR2X_6o > 0.0f) {
                                text = annotatedString.getText();
                                builder = new AnnotatedString.Builder(annotatedString);
                                lineCount = textLayoutResultM5763measurexDpz5zY$default.getLineCount() - 1;
                                for (i5 = 0; i5 < lineCount; i5++) {
                                    lineStart = textLayoutResultM5763measurexDpz5zY$default.getLineStart(i5);
                                    lineEnd = textLayoutResultM5763measurexDpz5zY$default.getLineEnd(i5, true);
                                    fJustifiedText$lambda$18 = (JustifiedText$lambda$18(mutableIntState2) - (textLayoutResultM5763measurexDpz5zY$default.getLineRight(i5) - textLayoutResultM5763measurexDpz5zY$default.getLineLeft(i5))) * 0.9f;
                                    if (fJustifiedText$lambda$18 >= 0.5f) {
                                        listCjkGapRanges = cjkGapRanges(text, lineStart, lineEnd);
                                        if (!listCjkGapRanges.isEmpty()) {
                                            fCoerceAtMost = RangesKt.coerceAtMost((fJustifiedText$lambda$18 / listCjkGapRanges.size()) / fMo374toPxR2X_6o, 0.25f);
                                            if (fCoerceAtMost > 0.0f) {
                                                for (IntRange intRange : listCjkGapRanges) {
                                                    builder.addStyle(new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getEm(fCoerceAtMost), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65407, (DefaultConstructorMarker) null), intRange.getFirst(), intRange.getLast() + 1);
                                                }
                                            }
                                        }
                                    }
                                }
                                annotatedString2 = builder.toAnnotatedString();
                            }
                            composer3 = composer2;
                            composer3.updateRememberedValue(annotatedString2);
                        }
                    }
                    annotatedString2 = annotatedString;
                    composer3 = composer2;
                    composer3.updateRememberedValue(annotatedString2);
                } else {
                    annotatedString2 = objRememberedValue3;
                    f = 0.0f;
                    mutableIntState2 = mutableIntState;
                    i4 = 1;
                    modifier4 = modifier3;
                    composer3 = composerStartRestartGroup;
                }
                AnnotatedString annotatedString3 = (AnnotatedString) annotatedString2;
                composer3.endReplaceGroup();
                TextStyle textStyleM5813copyp1EtxEg = textStyle.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m6196getStarte0LSkKk(), (16777183 & 65536) != 0 ? textStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle.paragraphStyle.getTextMotion() : null);
                Modifier modifier6 = modifier4;
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier6, f, i4, null);
                composer3.startReplaceGroup(5004770);
                objRememberedValue2 = composer3.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    final MutableIntState mutableIntState3 = mutableIntState2;
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MarkdownTextKt.JustifiedText$lambda$24$lambda$23(mutableIntState3, (IntSize) obj);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue2);
                }
                composer3.endReplaceGroup();
                TextKt.m2376TextIbK3jfQ(annotatedString3, OnRemeasuredModifierKt.onSizeChanged(modifierFillMaxWidth$default, (Function1) objRememberedValue2), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, textStyleM5813copyp1EtxEg, composer3, 0, 0, 131068);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier5 = modifier6;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier5 = modifier2;
                composer3 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MarkdownTextKt.JustifiedText$lambda$25(annotatedString, textStyle, modifier5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        if ((i3 & 147) == 146) {
            if (i6 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(209139469, i3, -1, "com.wangzan101.mika.ui.JustifiedText (MarkdownText.kt:231)");
            }
            textMeasurerRememberTextMeasurer = TextMeasurerHelperKt.rememberTextMeasurer(0, composerStartRestartGroup, 0, 1);
            ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localDensity2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            density = (Density) objConsume2;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableIntState = (MutableIntState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            int iJustifiedText$lambda$19 = JustifiedText$lambda$18(mutableIntState);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            if ((i3 & 14) == 4) {
                z = true;
            } else {
                z = false;
            }
            if ((i3 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            zChanged = z2 | z | composerStartRestartGroup.changed(iJustifiedText$lambda$19) | composerStartRestartGroup.changed(textMeasurerRememberTextMeasurer);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                if (JustifiedText$lambda$18(mutableIntState) <= 0) {
                    f = 0.0f;
                    mutableIntState2 = mutableIntState;
                    i4 = 1;
                    modifier4 = modifier3;
                    composer2 = composerStartRestartGroup;
                } else {
                    mutableIntState2 = mutableIntState;
                    modifier4 = modifier3;
                    composer2 = composerStartRestartGroup;
                    textLayoutResultM5763measurexDpz5zY$default = TextMeasurer.m5763measurexDpz5zY$default(textMeasurerRememberTextMeasurer, annotatedString, textStyle.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m6196getStarte0LSkKk(), (16777183 & 65536) != 0 ? textStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle.paragraphStyle.getTextMotion() : null), 0, true, Integer.MAX_VALUE, null, ConstraintsKt.Constraints$default(0, JustifiedText$lambda$18(mutableIntState), 0, 0, 13, null), null, null, null, false, 1956, null);
                    i4 = 1;
                    if (textLayoutResultM5763measurexDpz5zY$default.getLineCount() <= 1) {
                        f = 0.0f;
                    } else {
                        fMo374toPxR2X_6o = density.mo374toPxR2X_6o(textStyle.m5818getFontSizeXSAIIZE());
                        f = 0.0f;
                        if (fMo374toPxR2X_6o > 0.0f) {
                            text = annotatedString.getText();
                            builder = new AnnotatedString.Builder(annotatedString);
                            lineCount = textLayoutResultM5763measurexDpz5zY$default.getLineCount() - 1;
                            while (i5 < lineCount) {
                                lineStart = textLayoutResultM5763measurexDpz5zY$default.getLineStart(i5);
                                lineEnd = textLayoutResultM5763measurexDpz5zY$default.getLineEnd(i5, true);
                                fJustifiedText$lambda$18 = (JustifiedText$lambda$18(mutableIntState2) - (textLayoutResultM5763measurexDpz5zY$default.getLineRight(i5) - textLayoutResultM5763measurexDpz5zY$default.getLineLeft(i5))) * 0.9f;
                                if (fJustifiedText$lambda$18 >= 0.5f) {
                                    listCjkGapRanges = cjkGapRanges(text, lineStart, lineEnd);
                                    if (!listCjkGapRanges.isEmpty()) {
                                        fCoerceAtMost = RangesKt.coerceAtMost((fJustifiedText$lambda$18 / listCjkGapRanges.size()) / fMo374toPxR2X_6o, 0.25f);
                                        if (fCoerceAtMost > 0.0f) {
                                            while (r7.hasNext()) {
                                                builder.addStyle(new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getEm(fCoerceAtMost), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65407, (DefaultConstructorMarker) null), intRange.getFirst(), intRange.getLast() + 1);
                                            }
                                        }
                                    }
                                }
                            }
                            annotatedString2 = builder.toAnnotatedString();
                        }
                        composer3 = composer2;
                        composer3.updateRememberedValue(annotatedString2);
                    }
                }
                annotatedString2 = annotatedString;
                composer3 = composer2;
                composer3.updateRememberedValue(annotatedString2);
            } else {
                if (JustifiedText$lambda$18(mutableIntState) <= 0) {
                    f = 0.0f;
                    mutableIntState2 = mutableIntState;
                    i4 = 1;
                    modifier4 = modifier3;
                    composer2 = composerStartRestartGroup;
                } else {
                    mutableIntState2 = mutableIntState;
                    modifier4 = modifier3;
                    composer2 = composerStartRestartGroup;
                    textLayoutResultM5763measurexDpz5zY$default = TextMeasurer.m5763measurexDpz5zY$default(textMeasurerRememberTextMeasurer, annotatedString, textStyle.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m6196getStarte0LSkKk(), (16777183 & 65536) != 0 ? textStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle.paragraphStyle.getTextMotion() : null), 0, true, Integer.MAX_VALUE, null, ConstraintsKt.Constraints$default(0, JustifiedText$lambda$18(mutableIntState), 0, 0, 13, null), null, null, null, false, 1956, null);
                    i4 = 1;
                    if (textLayoutResultM5763measurexDpz5zY$default.getLineCount() <= 1) {
                        f = 0.0f;
                    } else {
                        fMo374toPxR2X_6o = density.mo374toPxR2X_6o(textStyle.m5818getFontSizeXSAIIZE());
                        f = 0.0f;
                        if (fMo374toPxR2X_6o > 0.0f) {
                            text = annotatedString.getText();
                            builder = new AnnotatedString.Builder(annotatedString);
                            lineCount = textLayoutResultM5763measurexDpz5zY$default.getLineCount() - 1;
                            while (i5 < lineCount) {
                                lineStart = textLayoutResultM5763measurexDpz5zY$default.getLineStart(i5);
                                lineEnd = textLayoutResultM5763measurexDpz5zY$default.getLineEnd(i5, true);
                                fJustifiedText$lambda$18 = (JustifiedText$lambda$18(mutableIntState2) - (textLayoutResultM5763measurexDpz5zY$default.getLineRight(i5) - textLayoutResultM5763measurexDpz5zY$default.getLineLeft(i5))) * 0.9f;
                                if (fJustifiedText$lambda$18 >= 0.5f) {
                                    listCjkGapRanges = cjkGapRanges(text, lineStart, lineEnd);
                                    if (!listCjkGapRanges.isEmpty()) {
                                        fCoerceAtMost = RangesKt.coerceAtMost((fJustifiedText$lambda$18 / listCjkGapRanges.size()) / fMo374toPxR2X_6o, 0.25f);
                                        if (fCoerceAtMost > 0.0f) {
                                            while (r7.hasNext()) {
                                                builder.addStyle(new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getEm(fCoerceAtMost), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65407, (DefaultConstructorMarker) null), intRange.getFirst(), intRange.getLast() + 1);
                                            }
                                        }
                                    }
                                }
                            }
                            annotatedString2 = builder.toAnnotatedString();
                        }
                        composer3 = composer2;
                        composer3.updateRememberedValue(annotatedString2);
                    }
                }
                annotatedString2 = annotatedString;
                composer3 = composer2;
                composer3.updateRememberedValue(annotatedString2);
            }
            AnnotatedString annotatedString4 = (AnnotatedString) annotatedString2;
            composer3.endReplaceGroup();
            TextStyle textStyleM5813copyp1EtxEg2 = textStyle.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m6196getStarte0LSkKk(), (16777183 & 65536) != 0 ? textStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle.paragraphStyle.getTextMotion() : null);
            Modifier modifier7 = modifier4;
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(modifier7, f, i4, null);
            composer3.startReplaceGroup(5004770);
            objRememberedValue2 = composer3.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                final MutableIntState mutableIntState4 = mutableIntState2;
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MarkdownTextKt.JustifiedText$lambda$24$lambda$23(mutableIntState4, (IntSize) obj);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue2);
            }
            composer3.endReplaceGroup();
            TextKt.m2376TextIbK3jfQ(annotatedString4, OnRemeasuredModifierKt.onSizeChanged(modifierFillMaxWidth$default2, (Function1) objRememberedValue2), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, textStyleM5813copyp1EtxEg2, composer3, 0, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier5 = modifier7;
        } else {
            if (i6 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(209139469, i3, -1, "com.wangzan101.mika.ui.JustifiedText (MarkdownText.kt:231)");
            }
            textMeasurerRememberTextMeasurer = TextMeasurerHelperKt.rememberTextMeasurer(0, composerStartRestartGroup, 0, 1);
            ProvidableCompositionLocal<Density> localDensity3 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localDensity3);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            density = (Density) objConsume3;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableIntState = (MutableIntState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            int iJustifiedText$lambda$110 = JustifiedText$lambda$18(mutableIntState);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            if ((i3 & 14) == 4) {
                z = true;
            } else {
                z = false;
            }
            if ((i3 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            zChanged = z2 | z | composerStartRestartGroup.changed(iJustifiedText$lambda$110) | composerStartRestartGroup.changed(textMeasurerRememberTextMeasurer);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                if (JustifiedText$lambda$18(mutableIntState) <= 0) {
                    f = 0.0f;
                    mutableIntState2 = mutableIntState;
                    i4 = 1;
                    modifier4 = modifier3;
                    composer2 = composerStartRestartGroup;
                } else {
                    mutableIntState2 = mutableIntState;
                    modifier4 = modifier3;
                    composer2 = composerStartRestartGroup;
                    textLayoutResultM5763measurexDpz5zY$default = TextMeasurer.m5763measurexDpz5zY$default(textMeasurerRememberTextMeasurer, annotatedString, textStyle.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m6196getStarte0LSkKk(), (16777183 & 65536) != 0 ? textStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle.paragraphStyle.getTextMotion() : null), 0, true, Integer.MAX_VALUE, null, ConstraintsKt.Constraints$default(0, JustifiedText$lambda$18(mutableIntState), 0, 0, 13, null), null, null, null, false, 1956, null);
                    i4 = 1;
                    if (textLayoutResultM5763measurexDpz5zY$default.getLineCount() <= 1) {
                        f = 0.0f;
                    } else {
                        fMo374toPxR2X_6o = density.mo374toPxR2X_6o(textStyle.m5818getFontSizeXSAIIZE());
                        f = 0.0f;
                        if (fMo374toPxR2X_6o > 0.0f) {
                            text = annotatedString.getText();
                            builder = new AnnotatedString.Builder(annotatedString);
                            lineCount = textLayoutResultM5763measurexDpz5zY$default.getLineCount() - 1;
                            while (i5 < lineCount) {
                                lineStart = textLayoutResultM5763measurexDpz5zY$default.getLineStart(i5);
                                lineEnd = textLayoutResultM5763measurexDpz5zY$default.getLineEnd(i5, true);
                                fJustifiedText$lambda$18 = (JustifiedText$lambda$18(mutableIntState2) - (textLayoutResultM5763measurexDpz5zY$default.getLineRight(i5) - textLayoutResultM5763measurexDpz5zY$default.getLineLeft(i5))) * 0.9f;
                                if (fJustifiedText$lambda$18 >= 0.5f) {
                                    listCjkGapRanges = cjkGapRanges(text, lineStart, lineEnd);
                                    if (!listCjkGapRanges.isEmpty()) {
                                        fCoerceAtMost = RangesKt.coerceAtMost((fJustifiedText$lambda$18 / listCjkGapRanges.size()) / fMo374toPxR2X_6o, 0.25f);
                                        if (fCoerceAtMost > 0.0f) {
                                            while (r7.hasNext()) {
                                                builder.addStyle(new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getEm(fCoerceAtMost), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65407, (DefaultConstructorMarker) null), intRange.getFirst(), intRange.getLast() + 1);
                                            }
                                        }
                                    }
                                }
                            }
                            annotatedString2 = builder.toAnnotatedString();
                        }
                        composer3 = composer2;
                        composer3.updateRememberedValue(annotatedString2);
                    }
                }
                annotatedString2 = annotatedString;
                composer3 = composer2;
                composer3.updateRememberedValue(annotatedString2);
            } else {
                if (JustifiedText$lambda$18(mutableIntState) <= 0) {
                    f = 0.0f;
                    mutableIntState2 = mutableIntState;
                    i4 = 1;
                    modifier4 = modifier3;
                    composer2 = composerStartRestartGroup;
                } else {
                    mutableIntState2 = mutableIntState;
                    modifier4 = modifier3;
                    composer2 = composerStartRestartGroup;
                    textLayoutResultM5763measurexDpz5zY$default = TextMeasurer.m5763measurexDpz5zY$default(textMeasurerRememberTextMeasurer, annotatedString, textStyle.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m6196getStarte0LSkKk(), (16777183 & 65536) != 0 ? textStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle.paragraphStyle.getTextMotion() : null), 0, true, Integer.MAX_VALUE, null, ConstraintsKt.Constraints$default(0, JustifiedText$lambda$18(mutableIntState), 0, 0, 13, null), null, null, null, false, 1956, null);
                    i4 = 1;
                    if (textLayoutResultM5763measurexDpz5zY$default.getLineCount() <= 1) {
                        f = 0.0f;
                    } else {
                        fMo374toPxR2X_6o = density.mo374toPxR2X_6o(textStyle.m5818getFontSizeXSAIIZE());
                        f = 0.0f;
                        if (fMo374toPxR2X_6o > 0.0f) {
                            text = annotatedString.getText();
                            builder = new AnnotatedString.Builder(annotatedString);
                            lineCount = textLayoutResultM5763measurexDpz5zY$default.getLineCount() - 1;
                            while (i5 < lineCount) {
                                lineStart = textLayoutResultM5763measurexDpz5zY$default.getLineStart(i5);
                                lineEnd = textLayoutResultM5763measurexDpz5zY$default.getLineEnd(i5, true);
                                fJustifiedText$lambda$18 = (JustifiedText$lambda$18(mutableIntState2) - (textLayoutResultM5763measurexDpz5zY$default.getLineRight(i5) - textLayoutResultM5763measurexDpz5zY$default.getLineLeft(i5))) * 0.9f;
                                if (fJustifiedText$lambda$18 >= 0.5f) {
                                    listCjkGapRanges = cjkGapRanges(text, lineStart, lineEnd);
                                    if (!listCjkGapRanges.isEmpty()) {
                                        fCoerceAtMost = RangesKt.coerceAtMost((fJustifiedText$lambda$18 / listCjkGapRanges.size()) / fMo374toPxR2X_6o, 0.25f);
                                        if (fCoerceAtMost > 0.0f) {
                                            while (r7.hasNext()) {
                                                builder.addStyle(new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, TextUnitKt.getEm(fCoerceAtMost), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65407, (DefaultConstructorMarker) null), intRange.getFirst(), intRange.getLast() + 1);
                                            }
                                        }
                                    }
                                }
                            }
                            annotatedString2 = builder.toAnnotatedString();
                        }
                        composer3 = composer2;
                        composer3.updateRememberedValue(annotatedString2);
                    }
                }
                annotatedString2 = annotatedString;
                composer3 = composer2;
                composer3.updateRememberedValue(annotatedString2);
            }
            AnnotatedString annotatedString5 = (AnnotatedString) annotatedString2;
            composer3.endReplaceGroup();
            TextStyle textStyleM5813copyp1EtxEg3 = textStyle.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m6196getStarte0LSkKk(), (16777183 & 65536) != 0 ? textStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle.paragraphStyle.getTextMotion() : null);
            Modifier modifier8 = modifier4;
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(modifier8, f, i4, null);
            composer3.startReplaceGroup(5004770);
            objRememberedValue2 = composer3.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                final MutableIntState mutableIntState5 = mutableIntState2;
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MarkdownTextKt.JustifiedText$lambda$24$lambda$23(mutableIntState5, (IntSize) obj);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue2);
            }
            composer3.endReplaceGroup();
            TextKt.m2376TextIbK3jfQ(annotatedString5, OnRemeasuredModifierKt.onSizeChanged(modifierFillMaxWidth$default3, (Function1) objRememberedValue2), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, textStyleM5813copyp1EtxEg3, composer3, 0, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier5 = modifier8;
        }
        scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MarkdownTextKt.JustifiedText$lambda$25(annotatedString, textStyle, modifier5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int JustifiedText$lambda$18(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JustifiedText$lambda$24$lambda$23(MutableIntState mutableIntState, IntSize intSize) {
        mutableIntState.setIntValue(IntSize.m6472getWidthimpl(intSize.getPackedValue()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x025d  */
    /* JADX WARN: Code duplicated, block: B:139:0x0579  */
    /* JADX WARN: Code duplicated, block: B:142:0x0585  */
    /* JADX WARN: Code duplicated, block: B:143:0x0589  */
    /* JADX WARN: Code duplicated, block: B:148:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:152:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:154:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:159:0x061f  */
    /* JADX WARN: Code duplicated, block: B:162:0x062a  */
    /* JADX WARN: Code duplicated, block: B:163:0x0660  */
    /* JADX WARN: Code duplicated, block: B:166:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:169:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:170:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:175:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:178:0x0716  */
    /* JADX WARN: Code duplicated, block: B:180:0x0735  */
    /* JADX WARN: Code duplicated, block: B:182:0x0739  */
    /* JADX WARN: Code duplicated, block: B:183:0x073d  */
    /* JADX WARN: Code duplicated, block: B:186:0x0768  */
    /* JADX WARN: Code duplicated, block: B:187:0x0780  */
    /* JADX WARN: Code duplicated, block: B:189:0x078e  */
    /* JADX WARN: Code duplicated, block: B:190:0x0790  */
    /* JADX WARN: Code duplicated, block: B:192:0x0793  */
    /* JADX WARN: Code duplicated, block: B:193:0x0797  */
    /* JADX WARN: Code duplicated, block: B:197:0x0833  */
    /* JADX WARN: Code duplicated, block: B:198:0x0836  */
    /* JADX WARN: Code duplicated, block: B:209:0x08f2  */
    /* JADX WARN: Code duplicated, block: B:67:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:76:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:78:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:80:0x0200 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0202 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0204  */
    /* JADX WARN: Code duplicated, block: B:83:0x0209  */
    /* JADX WARN: Code duplicated, block: B:84:0x020e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0218  */
    /* JADX WARN: Code duplicated, block: B:88:0x0224  */
    /* JADX WARN: Code duplicated, block: B:90:0x022b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0231 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0233  */
    /* JADX WARN: Code duplicated, block: B:94:0x0238  */
    /* JADX WARN: Code duplicated, block: B:95:0x023b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0256  */
    private static final void Block(MdBlock mdBlock, TextStyle textStyle, int i, Composer composer, final int i2) {
        final int i3;
        final TextStyle textStyle2;
        Composer composer2;
        float f;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int i4;
        Object objConsume;
        int i5;
        Modifier.Companion companionM683padding3ABfNKs;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Composer composerM3335constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        String str;
        long jM9104getMarkerInk0d7_KjU;
        boolean z;
        char c;
        long ink2;
        long j;
        int i6;
        Composer composer3;
        int i7;
        float f2;
        long jM9106getStrongInk0d7_KjU;
        int level;
        long sp;
        int level2;
        int i8;
        long sp2;
        Object objConsume2;
        FontWeight semiBold;
        Composer composer4;
        float f3;
        final MdBlock mdBlock2 = mdBlock;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2019224207);
        int gap = 4;
        int i9 = (i2 & 6) == 0 ? ((i2 & 8) == 0 ? composerStartRestartGroup.changed(mdBlock2) : composerStartRestartGroup.changedInstance(mdBlock2) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i9 |= composerStartRestartGroup.changed(textStyle) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i9 |= composerStartRestartGroup.changed(i) ? 256 : 128;
        }
        if ((i9 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2019224207, i9, -1, "com.wangzan101.mika.ui.Block (MarkdownText.kt:275)");
            }
            ProvidableCompositionLocal<FindHighlight> providableCompositionLocal = LocalFindHighlight;
            int i10 = 2023513938;
            String str2 = "CC:CompositionLocal.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(providableCompositionLocal);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            FindHighlight findHighlight = (FindHighlight) objConsume3;
            ProvidableCompositionLocal<MarkdownLook> providableCompositionLocal2 = LocalMarkdownLook;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(providableCompositionLocal2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            MarkdownLook markdownLook = (MarkdownLook) objConsume4;
            if (mdBlock2 instanceof MdBlock.Para) {
                composerStartRestartGroup.startReplaceGroup(603800618);
                MdBlock.Para para = (MdBlock.Para) mdBlock2;
                AnnotatedString text = para.getText();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                boolean zChanged = composerStartRestartGroup.changed(text) | composerStartRestartGroup.changed(findHighlight);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = withFind(para.getText(), findHighlight);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                AnnotatedString annotatedString = (AnnotatedString) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                if (getJustified(textStyle)) {
                    composerStartRestartGroup.startReplaceGroup(850764708);
                    JustifiedText(annotatedString, textStyle, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), composerStartRestartGroup, (i9 & 112) | 384, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    composer4 = composerStartRestartGroup;
                } else {
                    composerStartRestartGroup.startReplaceGroup(850766506);
                    composer4 = composerStartRestartGroup;
                    TextKt.m2376TextIbK3jfQ(annotatedString, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, textStyle, composer4, 0, (i9 << 18) & 29360128, 131070);
                    composer4.endReplaceGroup();
                }
                composer4.endReplaceGroup();
            } else {
                if (mdBlock2 instanceof MdBlock.Heading) {
                    composerStartRestartGroup.startReplaceGroup(850769476);
                    MdBlock.Heading heading = (MdBlock.Heading) mdBlock2;
                    AnnotatedString text2 = heading.getText();
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    boolean zChanged2 = composerStartRestartGroup.changed(text2) | composerStartRestartGroup.changed(findHighlight);
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = withFind(heading.getText(), findHighlight);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    AnnotatedString annotatedString2 = (AnnotatedString) objRememberedValue2;
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier.Companion companion = Modifier.INSTANCE;
                    ProvidableCompositionLocal<Boolean> providableCompositionLocal3 = LocalReportStyle;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume5 = composerStartRestartGroup.consume(providableCompositionLocal3);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (((Boolean) objConsume5).booleanValue()) {
                        gap = 12;
                    } else {
                        if (!markdownLook.getFlatHeadings()) {
                            f2 = 2;
                        }
                        Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(companion, 0.0f, Dp.m6302constructorimpl(f2), 0.0f, 0.0f, 13, null);
                        jM9106getStrongInk0d7_KjU = markdownLook.m9106getStrongInk0d7_KjU();
                        if (!(jM9106getStrongInk0d7_KjU != 16)) {
                            jM9106getStrongInk0d7_KjU = textStyle.m5817getColor0d7_KjU();
                        }
                        long j2 = jM9106getStrongInk0d7_KjU;
                        if (markdownLook.getFlatHeadings()) {
                            float fM6495getValueimpl = TextUnit.m6495getValueimpl(textStyle.m5818getFontSizeXSAIIZE());
                            if (heading.getLevel() <= 2) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.5f;
                            }
                            sp = TextUnitKt.getSp(fM6495getValueimpl + f3);
                        } else {
                            level = heading.getLevel();
                            if (level != 1) {
                                sp = TextUnitKt.getSp(19);
                            } else if (level != 2) {
                                sp = TextUnitKt.getSp(17.5d);
                            } else if (level != 3) {
                                sp = textStyle.m5818getFontSizeXSAIIZE();
                            } else {
                                sp = TextUnitKt.getSp(16);
                            }
                        }
                        if (markdownLook.getFlatHeadings()) {
                            sp2 = textStyle.m5826getLineHeightXSAIIZE();
                        } else {
                            level2 = heading.getLevel();
                            if (level2 != 1) {
                                i8 = 25;
                            } else if (level2 != 2) {
                                sp2 = textStyle.m5826getLineHeightXSAIIZE();
                            } else {
                                i8 = 23;
                            }
                            sp2 = TextUnitKt.getSp(i8);
                        }
                        long j3 = sp2;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        objConsume2 = composerStartRestartGroup.consume(providableCompositionLocal3);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (((Boolean) objConsume2).booleanValue()) {
                            semiBold = FontWeight.INSTANCE.getBold();
                        } else {
                            semiBold = FontWeight.INSTANCE.getSemiBold();
                        }
                        composer4 = composerStartRestartGroup;
                        TextKt.m2376TextIbK3jfQ(annotatedString2, modifierM687paddingqDBjuR0$default, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, textStyle.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle.spanStyle.m5737getColor0d7_KjU() : j2, (16777183 & 2) != 0 ? textStyle.spanStyle.getFontSize() : sp, (16777183 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : semiBold, (16777183 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m6196getStarte0LSkKk(), (16777183 & 65536) != 0 ? textStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle.paragraphStyle.getLineHeight() : j3, (16777183 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle.paragraphStyle.getTextMotion() : null), composer4, 0, 0, 131068);
                        composer4.endReplaceGroup();
                    }
                    f2 = gap;
                    Modifier modifierM687paddingqDBjuR0$default2 = PaddingKt.m687paddingqDBjuR0$default(companion, 0.0f, Dp.m6302constructorimpl(f2), 0.0f, 0.0f, 13, null);
                    jM9106getStrongInk0d7_KjU = markdownLook.m9106getStrongInk0d7_KjU();
                    if (!(jM9106getStrongInk0d7_KjU != 16)) {
                        jM9106getStrongInk0d7_KjU = textStyle.m5817getColor0d7_KjU();
                    }
                    long j4 = jM9106getStrongInk0d7_KjU;
                    if (markdownLook.getFlatHeadings()) {
                        float fM6495getValueimpl2 = TextUnit.m6495getValueimpl(textStyle.m5818getFontSizeXSAIIZE());
                        if (heading.getLevel() <= 2) {
                            f3 = 1.0f;
                        } else {
                            f3 = 0.5f;
                        }
                        sp = TextUnitKt.getSp(fM6495getValueimpl2 + f3);
                    } else {
                        level = heading.getLevel();
                        if (level != 1) {
                            sp = TextUnitKt.getSp(19);
                        } else if (level != 2) {
                            sp = TextUnitKt.getSp(17.5d);
                        } else if (level != 3) {
                            sp = textStyle.m5818getFontSizeXSAIIZE();
                        } else {
                            sp = TextUnitKt.getSp(16);
                        }
                    }
                    if (markdownLook.getFlatHeadings()) {
                        sp2 = textStyle.m5826getLineHeightXSAIIZE();
                    } else {
                        level2 = heading.getLevel();
                        if (level2 != 1) {
                            i8 = 25;
                        } else if (level2 != 2) {
                            sp2 = textStyle.m5826getLineHeightXSAIIZE();
                        } else {
                            i8 = 23;
                        }
                        sp2 = TextUnitKt.getSp(i8);
                    }
                    long j5 = sp2;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    objConsume2 = composerStartRestartGroup.consume(providableCompositionLocal3);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (((Boolean) objConsume2).booleanValue()) {
                        semiBold = FontWeight.INSTANCE.getBold();
                    } else {
                        semiBold = FontWeight.INSTANCE.getSemiBold();
                    }
                    composer4 = composerStartRestartGroup;
                    TextKt.m2376TextIbK3jfQ(annotatedString2, modifierM687paddingqDBjuR0$default2, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, textStyle.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle.spanStyle.m5737getColor0d7_KjU() : j4, (16777183 & 2) != 0 ? textStyle.spanStyle.getFontSize() : sp, (16777183 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : semiBold, (16777183 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m6196getStarte0LSkKk(), (16777183 & 65536) != 0 ? textStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle.paragraphStyle.getLineHeight() : j5, (16777183 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle.paragraphStyle.getTextMotion() : null), composer4, 0, 0, 131068);
                    composer4.endReplaceGroup();
                } else if (mdBlock2 instanceof MdBlock.Code) {
                    composerStartRestartGroup.startReplaceGroup(850797764);
                    textStyle2 = textStyle;
                    CodeBlock((MdBlock.Code) mdBlock2, textStyle2, composerStartRestartGroup, i9 & 112);
                    composerStartRestartGroup.endReplaceGroup();
                    i3 = i;
                    composer2 = composerStartRestartGroup;
                } else {
                    String str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                    String str4 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                    if (mdBlock2 instanceof MdBlock.Quote) {
                        composerStartRestartGroup.startReplaceGroup(850799875);
                        if (markdownLook.m9105getQuoteFill0d7_KjU() != 16) {
                            composerStartRestartGroup.startReplaceGroup(605014206);
                            MarkdownBlocks(((MdBlock.Quote) mdBlock2).getBlocks(), textStyle.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle.spanStyle.m5737getColor0d7_KjU() : MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk2(), (16777183 & 2) != 0 ? textStyle.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? textStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle.paragraphStyle.getTextMotion() : null), PaddingKt.m684paddingVpY3zN4(BackgroundKt.m237backgroundbw27NRU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), markdownLook.m9105getQuoteFill0d7_KjU(), MikaShapes.INSTANCE.getButton()), Dp.m6302constructorimpl(11), Dp.m6302constructorimpl(7)), i + 1, markdownLook.getGap(), composerStartRestartGroup, 0, 0);
                            composerStartRestartGroup.endReplaceGroup();
                            i7 = i;
                            composer3 = composerStartRestartGroup;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(850809578);
                            Modifier modifierHeight = IntrinsicKt.height(Modifier.INSTANCE, IntrinsicSize.Min);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHeight);
                            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor3);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.fillMaxHeight$default(SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(3)), 0.0f, 1, null), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getHair(), MikaShapes.INSTANCE.getMicro()), composerStartRestartGroup, 0);
                            List<MdBlock> blocks = ((MdBlock.Quote) mdBlock2).getBlocks();
                            composer3 = composerStartRestartGroup;
                            i7 = i;
                            MarkdownBlocks(blocks, textStyle.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle.spanStyle.m5737getColor0d7_KjU() : MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk2(), (16777183 & 2) != 0 ? textStyle.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? textStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle.paragraphStyle.getTextMotion() : null), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(10), 0.0f, 0.0f, 0.0f, 14, null), i7 + 1, 0, composer3, 384, 16);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                        }
                        composer3.endReplaceGroup();
                        textStyle2 = textStyle;
                        composer2 = composer3;
                        i3 = i7;
                        mdBlock2 = mdBlock;
                    } else {
                        int i11 = i;
                        int i12 = 1;
                        float f4 = 0.0f;
                        if (mdBlock2 instanceof MdBlock.ListBlock) {
                            Composer composer5 = composerStartRestartGroup;
                            composer5.startReplaceGroup(850820230);
                            Arrangement arrangement = Arrangement.INSTANCE;
                            MdBlock.ListBlock listBlock = (MdBlock.ListBlock) mdBlock2;
                            if (listBlock.getTight()) {
                                if (!markdownLook.getFlatHeadings()) {
                                    f = 3;
                                }
                                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = arrangement.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                                ComposerKt.sourceInformationMarkerStart(composer5, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer5, 0);
                                ComposerKt.sourceInformationMarkerStart(composer5, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer5, 0);
                                CompositionLocalMap currentCompositionLocalMap2 = composer5.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer5, companion2);
                                constructor = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!(composer5.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer5.startReusableNode();
                                if (composer5.getInserting()) {
                                    composer5.createNode(constructor);
                                } else {
                                    composer5.useNode();
                                }
                                composerM3335constructorimpl = Updater.m3335constructorimpl(composer5);
                                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer5, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                composer5.startReplaceGroup(1178975960);
                                i4 = 0;
                                for (Object obj : listBlock.getItems()) {
                                    int i13 = i4 + 1;
                                    if (i4 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    List list = (List) obj;
                                    ProvidableCompositionLocal<Boolean> providableCompositionLocal4 = LocalReportStyle;
                                    ComposerKt.sourceInformationMarkerStart(composer5, i10, str2);
                                    objConsume = composer5.consume(providableCompositionLocal4);
                                    ComposerKt.sourceInformationMarkerEnd(composer5);
                                    if (((Boolean) objConsume).booleanValue() || i11 != 0) {
                                        i5 = 0;
                                    } else {
                                        i5 = i12;
                                    }
                                    Modifier.Companion companion3 = Modifier.INSTANCE;
                                    composer5.startReplaceGroup(1178979662);
                                    if (i5 != 0) {
                                        companionM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f4, i12, null), MikaShapes.INSTANCE.getButton()), MikaTheme.INSTANCE.getColors(composer5, 6).getBg(), null, 2, null), Dp.m6302constructorimpl(14));
                                    } else {
                                        companionM683padding3ABfNKs = Modifier.INSTANCE;
                                    }
                                    composer5.endReplaceGroup();
                                    Modifier modifierThen = companion3.then(companionM683padding3ABfNKs);
                                    ComposerKt.sourceInformationMarkerStart(composer5, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer5, 0);
                                    ComposerKt.sourceInformationMarkerStart(composer5, -1323940314, str4);
                                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer5, 0);
                                    CompositionLocalMap currentCompositionLocalMap3 = composer5.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer5, modifierThen);
                                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                    ComposerKt.sourceInformationMarkerStart(composer5, -692256719, str3);
                                    if (!(composer5.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer5.startReusableNode();
                                    if (composer5.getInserting()) {
                                        composer5.createNode(constructor2);
                                    } else {
                                        composer5.useNode();
                                    }
                                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer5);
                                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (!composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                    }
                                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(composer5, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                                    if (listBlock.getStart() != null) {
                                        str = (listBlock.getStart().intValue() + i4) + ".";
                                    } else if (i11 % 2 == 0) {
                                        str = "•";
                                    } else {
                                        str = "◦";
                                    }
                                    String str5 = str;
                                    Modifier modifierM687paddingqDBjuR0$default3 = PaddingKt.m687paddingqDBjuR0$default(SizeKt.m735widthInVpY3zN4$default(Modifier.INSTANCE, Dp.m6302constructorimpl(18), f4, 2, null), 0.0f, 0.0f, Dp.m6302constructorimpl(6), 0.0f, 11, null);
                                    if (i5 != 0) {
                                        composer5.startReplaceGroup(952616390);
                                        long accent = MikaTheme.INSTANCE.getColors(composer5, 6).getAccent();
                                        composer5.endReplaceGroup();
                                        j = accent;
                                        c = 6;
                                    } else {
                                        composer5.startReplaceGroup(-533635266);
                                        jM9104getMarkerInk0d7_KjU = markdownLook.m9104getMarkerInk0d7_KjU();
                                        if (jM9104getMarkerInk0d7_KjU != 16) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z) {
                                            ink2 = jM9104getMarkerInk0d7_KjU;
                                            c = 6;
                                        } else {
                                            c = 6;
                                            ink2 = MikaTheme.INSTANCE.getColors(composer5, 6).getInk2();
                                        }
                                        composer5.endReplaceGroup();
                                        j = ink2;
                                    }
                                    String str6 = str3;
                                    Composer composer6 = composer5;
                                    String str7 = str2;
                                    String str8 = str4;
                                    int i14 = i9;
                                    TextKt.m2375Text4IGK_g(str5, modifierM687paddingqDBjuR0$default3, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle.spanStyle.m5737getColor0d7_KjU() : j, (16777183 & 2) != 0 ? textStyle.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? textStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle.paragraphStyle.getTextMotion() : null), composer6, 48, 0, 65532);
                                    int i15 = i + 1;
                                    if (listBlock.getTight()) {
                                        i6 = 3;
                                    } else {
                                        i6 = 8;
                                    }
                                    composer5 = composer6;
                                    MarkdownBlocks(list, textStyle, null, i15, i6, composer5, i14 & 112, 4);
                                    ComposerKt.sourceInformationMarkerEnd(composer6);
                                    composer6.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer6);
                                    ComposerKt.sourceInformationMarkerEnd(composer6);
                                    ComposerKt.sourceInformationMarkerEnd(composer6);
                                    i11 = i;
                                    i4 = i13;
                                    str3 = str6;
                                    str2 = str7;
                                    i10 = 2023513938;
                                    str4 = str8;
                                    i9 = i14;
                                    i12 = 1;
                                    f4 = 0.0f;
                                }
                                i3 = i11;
                                Composer composer7 = composer5;
                                composer7.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd(composer7);
                                composer7.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer7);
                                ComposerKt.sourceInformationMarkerEnd(composer7);
                                ComposerKt.sourceInformationMarkerEnd(composer7);
                                composer7.endReplaceGroup();
                                textStyle2 = textStyle;
                                composer2 = composer7;
                            } else {
                                gap = markdownLook.getGap();
                            }
                            f = gap;
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = arrangement.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                            ComposerKt.sourceInformationMarkerStart(composer5, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Modifier.Companion companion4 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer5, 0);
                            ComposerKt.sourceInformationMarkerStart(composer5, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer5, 0);
                            CompositionLocalMap currentCompositionLocalMap4 = composer5.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer5, companion4);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer5.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer5.startReusableNode();
                            if (composer5.getInserting()) {
                                composer5.createNode(constructor);
                            } else {
                                composer5.useNode();
                            }
                            composerM3335constructorimpl = Updater.m3335constructorimpl(composer5);
                            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM3335constructorimpl.getInserting()) {
                                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            } else {
                                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer5, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                            composer5.startReplaceGroup(1178975960);
                            i4 = 0;
                            while (r37.hasNext()) {
                                int i16 = i4 + 1;
                                if (i4 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                List list2 = (List) obj;
                                ProvidableCompositionLocal<Boolean> providableCompositionLocal5 = LocalReportStyle;
                                ComposerKt.sourceInformationMarkerStart(composer5, i10, str2);
                                objConsume = composer5.consume(providableCompositionLocal5);
                                ComposerKt.sourceInformationMarkerEnd(composer5);
                                if (((Boolean) objConsume).booleanValue()) {
                                    i5 = 0;
                                } else {
                                    i5 = 0;
                                }
                                Modifier.Companion companion5 = Modifier.INSTANCE;
                                composer5.startReplaceGroup(1178979662);
                                if (i5 != 0) {
                                    companionM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f4, i12, null), MikaShapes.INSTANCE.getButton()), MikaTheme.INSTANCE.getColors(composer5, 6).getBg(), null, 2, null), Dp.m6302constructorimpl(14));
                                } else {
                                    companionM683padding3ABfNKs = Modifier.INSTANCE;
                                }
                                composer5.endReplaceGroup();
                                Modifier modifierThen2 = companion5.then(companionM683padding3ABfNKs);
                                ComposerKt.sourceInformationMarkerStart(composer5, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer5, 0);
                                ComposerKt.sourceInformationMarkerStart(composer5, -1323940314, str4);
                                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer5, 0);
                                CompositionLocalMap currentCompositionLocalMap5 = composer5.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer5, modifierThen2);
                                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(composer5, -692256719, str3);
                                if (!(composer5.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer5.startReusableNode();
                                if (composer5.getInserting()) {
                                    composer5.createNode(constructor2);
                                } else {
                                    composer5.useNode();
                                }
                                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer5);
                                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!composerM3335constructorimpl2.getInserting()) {
                                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                } else {
                                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer5, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                                if (listBlock.getStart() != null) {
                                    str = (listBlock.getStart().intValue() + i4) + ".";
                                } else if (i11 % 2 == 0) {
                                    str = "•";
                                } else {
                                    str = "◦";
                                }
                                String str9 = str;
                                Modifier modifierM687paddingqDBjuR0$default4 = PaddingKt.m687paddingqDBjuR0$default(SizeKt.m735widthInVpY3zN4$default(Modifier.INSTANCE, Dp.m6302constructorimpl(18), f4, 2, null), 0.0f, 0.0f, Dp.m6302constructorimpl(6), 0.0f, 11, null);
                                if (i5 != 0) {
                                    composer5.startReplaceGroup(952616390);
                                    long accent2 = MikaTheme.INSTANCE.getColors(composer5, 6).getAccent();
                                    composer5.endReplaceGroup();
                                    j = accent2;
                                    c = 6;
                                } else {
                                    composer5.startReplaceGroup(-533635266);
                                    jM9104getMarkerInk0d7_KjU = markdownLook.m9104getMarkerInk0d7_KjU();
                                    if (jM9104getMarkerInk0d7_KjU != 16) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        ink2 = jM9104getMarkerInk0d7_KjU;
                                        c = 6;
                                    } else {
                                        c = 6;
                                        ink2 = MikaTheme.INSTANCE.getColors(composer5, 6).getInk2();
                                    }
                                    composer5.endReplaceGroup();
                                    j = ink2;
                                }
                                String str10 = str3;
                                Composer composer8 = composer5;
                                String str11 = str2;
                                String str12 = str4;
                                int i17 = i9;
                                TextKt.m2375Text4IGK_g(str9, modifierM687paddingqDBjuR0$default4, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle.spanStyle.m5737getColor0d7_KjU() : j, (16777183 & 2) != 0 ? textStyle.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? textStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle.paragraphStyle.getTextMotion() : null), composer8, 48, 0, 65532);
                                int i18 = i + 1;
                                if (listBlock.getTight()) {
                                    i6 = 3;
                                } else {
                                    i6 = 8;
                                }
                                composer5 = composer8;
                                MarkdownBlocks(list2, textStyle, null, i18, i6, composer5, i17 & 112, 4);
                                ComposerKt.sourceInformationMarkerEnd(composer8);
                                composer8.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer8);
                                ComposerKt.sourceInformationMarkerEnd(composer8);
                                ComposerKt.sourceInformationMarkerEnd(composer8);
                                i11 = i;
                                i4 = i16;
                                str3 = str10;
                                str2 = str11;
                                i10 = 2023513938;
                                str4 = str12;
                                i9 = i17;
                                i12 = 1;
                                f4 = 0.0f;
                            }
                            i3 = i11;
                            Composer composer9 = composer5;
                            composer9.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer9);
                            composer9.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer9);
                            ComposerKt.sourceInformationMarkerEnd(composer9);
                            ComposerKt.sourceInformationMarkerEnd(composer9);
                            composer9.endReplaceGroup();
                            textStyle2 = textStyle;
                            composer2 = composer9;
                        } else {
                            i3 = i11;
                            int i19 = i9;
                            if (mdBlock2 instanceof MdBlock.Table) {
                                composer2 = composerStartRestartGroup;
                                composer2.startReplaceGroup(850848613);
                                textStyle2 = textStyle;
                                TableBlock((MdBlock.Table) mdBlock2, textStyle2, composer2, i19 & 112);
                                composer2.endReplaceGroup();
                            } else {
                                textStyle2 = textStyle;
                                composer2 = composerStartRestartGroup;
                                if (!Intrinsics.areEqual(mdBlock2, MdBlock.Rule.INSTANCE)) {
                                    composer2.startReplaceGroup(850762938);
                                    composer2.endReplaceGroup();
                                    throw new NoWhenBranchMatchedException();
                                }
                                composer2.startReplaceGroup(850850135);
                                BoxKt.Box(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.m714height3ABfNKs(PaddingKt.m685paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(4), 1, null), Dp.m6302constructorimpl((float) 0.5d)), MikaTheme.INSTANCE.getColors(composer2, 6).getHair(), null, 2, null), composer2, 0);
                                composer2.endReplaceGroup();
                            }
                        }
                    }
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            textStyle2 = textStyle;
            i3 = i;
            composer2 = composer4;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
            textStyle2 = textStyle;
            i3 = i;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return MarkdownTextKt.Block$lambda$34(mdBlock2, textStyle2, i3, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final void TableBlock(final MdBlock.Table table, final TextStyle textStyle, Composer composer, final int i) {
        Composer composer2;
        TextStyle textStyleM5813copyp1EtxEg;
        Composer composerStartRestartGroup = composer.startRestartGroup(-849483602);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(table) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(textStyle) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-849483602, i2, -1, "com.wangzan101.mika.ui.TableBlock (MarkdownText.kt:325)");
            }
            ProvidableCompositionLocal<Boolean> providableCompositionLocal = LocalReportStyle;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(providableCompositionLocal);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            boolean zBooleanValue = ((Boolean) objConsume).booleanValue();
            ProvidableCompositionLocal<FindHighlight> providableCompositionLocal2 = LocalFindHighlight;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(providableCompositionLocal2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            FindHighlight findHighlight = (FindHighlight) objConsume2;
            int size = table.getHeader().size();
            if (size == 0) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MarkdownTextKt.TableBlock$lambda$35(table, textStyle, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            FindHighlight findHighlight2 = findHighlight;
            TextStyle textStyleM5813copyp1EtxEg2 = textStyle.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle.spanStyle.getFontSize() : TextUnitKt.getSp(13), (16777183 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m6196getStarte0LSkKk(), (16777183 & 65536) != 0 ? textStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle.paragraphStyle.getLineHeight() : TextUnitKt.getSp(19), (16777183 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle.paragraphStyle.getTextMotion() : null);
            List listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOf(table.getHeader()), (Iterable) table.getRows());
            Modifier.Companion companion = Modifier.INSTANCE;
            Composer composer3 = composerStartRestartGroup;
            composer3.startReplaceGroup(-309942005);
            int i3 = 6;
            Modifier.Companion companionM238backgroundbw27NRU$default = Modifier.INSTANCE;
            if (zBooleanValue) {
                companionM238backgroundbw27NRU$default = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(companionM238backgroundbw27NRU$default, MikaShapes.INSTANCE.getCard()), MikaTheme.INSTANCE.getColors(composer3, 6).getSurface(), null, 2, null);
            }
            composer3.endReplaceGroup();
            Modifier modifierThen = companion.then(companionM238backgroundbw27NRU$default);
            boolean z = false;
            Modifier modifierHorizontalScroll$default = ScrollKt.horizontalScroll$default(modifierThen, ScrollKt.rememberScrollState(0, composer3, 0, 1), false, null, false, 14, null);
            String str = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            String str2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierHorizontalScroll$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            String str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor);
            } else {
                composer3.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer3);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            String str4 = "C73@3429L9:Box.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            composer3.startReplaceGroup(-1308043762);
            Modifier.Companion companionM249borderxT4_qwU = Modifier.INSTANCE;
            if (!zBooleanValue) {
                companionM249borderxT4_qwU = BorderKt.m249borderxT4_qwU(companionM249borderxT4_qwU, Dp.m6302constructorimpl((float) 0.5d), MikaTheme.INSTANCE.getColors(composer3, 6).getHair(), MikaShapes.INSTANCE.getMicro());
            }
            composer3.endReplaceGroup();
            composer3.startReplaceGroup(5004770);
            boolean zChanged = composer3.changed(size);
            MarkdownTextKt$TableBlock$2$2$1 markdownTextKt$TableBlock$2$2$1RememberedValue = composer3.rememberedValue();
            if (zChanged || markdownTextKt$TableBlock$2$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                markdownTextKt$TableBlock$2$2$1RememberedValue = new MarkdownTextKt$TableBlock$2$2$1(size);
                composer3.updateRememberedValue(markdownTextKt$TableBlock$2$2$1RememberedValue);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) markdownTextKt$TableBlock$2$2$1RememberedValue;
            composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer3, companionM249borderxT4_qwU);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor2);
            } else {
                composer3.useNode();
            }
            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer3);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            composer3.startReplaceGroup(-798362263);
            int i4 = 0;
            for (Object obj : listPlus) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                composer3.startReplaceGroup(-798360700);
                for (AnnotatedString annotatedString : (List) obj) {
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    composer3.startReplaceGroup(-798358509);
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    Modifier.Companion companionM250borderxT4_qwU$default = zBooleanValue ? companion3 : BorderKt.m250borderxT4_qwU$default(companion3, Dp.m6302constructorimpl((float) 0.5d), MikaTheme.INSTANCE.getColors(composer3, i3).getHair(), null, 4, null);
                    composer3.endReplaceGroup();
                    Modifier modifierThen2 = companion2.then(companionM250borderxT4_qwU$default);
                    composer3.startReplaceGroup(-798354929);
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    Modifier.Companion companionM238backgroundbw27NRU$default2 = i4 == 0 ? BackgroundKt.m238backgroundbw27NRU$default(companion4, MikaTheme.INSTANCE.getColors(composer3, i3).getFill(), null, 2, null) : companion4;
                    composer3.endReplaceGroup();
                    Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(modifierThen2.then(companionM238backgroundbw27NRU$default2), Dp.m6302constructorimpl(zBooleanValue ? 12 : 9), Dp.m6302constructorimpl(zBooleanValue ? 12 : i3));
                    ComposerKt.sourceInformationMarkerStart(composer3, 733328855, str);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), z);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, str2);
                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, z ? 1 : 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierM684paddingVpY3zN4);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -692256719, str3);
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor3);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer3);
                    Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, -2146769399, str4);
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    composer3.startReplaceGroup(-1633490746);
                    FindHighlight findHighlight3 = findHighlight2;
                    boolean zChanged2 = composer3.changed(annotatedString) | composer3.changed(findHighlight3);
                    Object objRememberedValue = composer3.rememberedValue();
                    if (zChanged2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = withFind(annotatedString, findHighlight3);
                        composer3.updateRememberedValue(objRememberedValue);
                    }
                    AnnotatedString annotatedString2 = (AnnotatedString) objRememberedValue;
                    composer3.endReplaceGroup();
                    if (i4 == 0) {
                        textStyleM5813copyp1EtxEg = textStyleM5813copyp1EtxEg2.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyleM5813copyp1EtxEg2.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyleM5813copyp1EtxEg2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyleM5813copyp1EtxEg2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? textStyleM5813copyp1EtxEg2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyleM5813copyp1EtxEg2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyleM5813copyp1EtxEg2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyleM5813copyp1EtxEg2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyleM5813copyp1EtxEg2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyleM5813copyp1EtxEg2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyleM5813copyp1EtxEg2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyleM5813copyp1EtxEg2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyleM5813copyp1EtxEg2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyleM5813copyp1EtxEg2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyleM5813copyp1EtxEg2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyleM5813copyp1EtxEg2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyleM5813copyp1EtxEg2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? textStyleM5813copyp1EtxEg2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyleM5813copyp1EtxEg2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyleM5813copyp1EtxEg2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyleM5813copyp1EtxEg2.platformStyle : null, (16777183 & 1048576) != 0 ? textStyleM5813copyp1EtxEg2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyleM5813copyp1EtxEg2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyleM5813copyp1EtxEg2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyleM5813copyp1EtxEg2.paragraphStyle.getTextMotion() : null);
                    } else {
                        textStyleM5813copyp1EtxEg = textStyleM5813copyp1EtxEg2;
                    }
                    Composer composer4 = composer3;
                    TextKt.m2376TextIbK3jfQ(annotatedString2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, textStyleM5813copyp1EtxEg, composer4, 0, 0, 131070);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    str4 = str4;
                    findHighlight2 = findHighlight3;
                    str2 = str2;
                    str = str;
                    str3 = str3;
                    i3 = i3;
                    composer3 = composer4;
                    z = false;
                }
                Object[] objArr = z ? 1 : 0;
                composer3.endReplaceGroup();
                i4 = i5;
                findHighlight2 = findHighlight2;
            }
            composer2 = composer3;
            composer2.endReplaceGroup();
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return MarkdownTextKt.TableBlock$lambda$43(table, textStyle, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final void CodeBlock(final MdBlock.Code code, TextStyle textStyle, Composer composer, int i) {
        int i2;
        Composer composer2;
        final int i3;
        final TextStyle textStyle2;
        Composer composerStartRestartGroup = composer.startRestartGroup(200036926);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(code) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(textStyle) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(200036926, i2, -1, "com.wangzan101.mika.ui.CodeBlock (MarkdownText.kt:381)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ProvidableCompositionLocal<FindHighlight> providableCompositionLocal = LocalFindHighlight;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(providableCompositionLocal);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            FindHighlight findHighlight = (FindHighlight) objConsume;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume2;
            String code2 = code.getCode();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(code2);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableIntState mutableIntState = (MutableIntState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            boolean z = CodeBlock$lambda$45(mutableIntState) > 0;
            Integer numValueOf = Integer.valueOf(CodeBlock$lambda$45(mutableIntState));
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged2 = composerStartRestartGroup.changed(mutableIntState);
            MarkdownTextKt$CodeBlock$1$1 markdownTextKt$CodeBlock$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || markdownTextKt$CodeBlock$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                markdownTextKt$CodeBlock$1$1RememberedValue = new MarkdownTextKt$CodeBlock$1$1(mutableIntState, null);
                composerStartRestartGroup.updateRememberedValue(markdownTextKt$CodeBlock$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) markdownTextKt$CodeBlock$1$1RememberedValue, composerStartRestartGroup, 0);
            RoundedCornerShape tile = MikaShapes.INSTANCE.getTile();
            String language = code.getLanguage();
            Modifier modifierM238backgroundbw27NRU$default = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), tile), colors.getFill(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM238backgroundbw27NRU$default);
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
            SelectionContainerKt.DisableSelection(ComposableLambdaKt.rememberComposableLambda(1460741125, true, new MarkdownTextKt$CodeBlock$2$1(language, colors, z, code, context, mutableIntState), composerStartRestartGroup, 54), composerStartRestartGroup, 6);
            BoxKt.Box(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.m714height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl((float) 0.5d)), colors.getHair(), null, 2, null), composerStartRestartGroup, 0);
            Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), Dp.m6302constructorimpl(11), Dp.m6302constructorimpl(9));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM684paddingVpY3zN4);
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
            String code3 = code.getCode();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged3 = composerStartRestartGroup.changed(code3) | composerStartRestartGroup.changed(findHighlight);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = withFind(code.getCode(), findHighlight);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            i3 = i;
            textStyle2 = textStyle;
            TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, textStyle.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle.spanStyle.getFontSize() : TextUnitKt.getSp(13), (16777183 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? textStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle.paragraphStyle.getLineHeight() : TextUnitKt.getSp(19), (16777183 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle.paragraphStyle.getTextMotion() : null), composer2, 0, 384, 126974);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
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
            textStyle2 = textStyle;
            composer2 = composerStartRestartGroup;
            i3 = i;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MarkdownTextKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MarkdownTextKt.CodeBlock$lambda$51(code, textStyle2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CodeBlock$lambda$45(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final List<MdBlock> MarkdownDocument$lambda$7(State<? extends List<? extends MdBlock>> state) {
        return (List) state.getValue();
    }
}
