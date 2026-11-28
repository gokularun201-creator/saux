package com.wangzan101.mika.ui.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.selection.SelectableKt;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.PointerIconCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaSize;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: Rows.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a+\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u000f\u001a-\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a+\u0010\u0018\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a¿\u0001\u0010\"\u001a\u00020\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010#\u001a\u00020\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010%\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010&\u001a\u00020\t2\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010(2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010)\u001a\u00020*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00032\u001e\b\u0002\u0010,\u001a\u0018\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00010-¢\u0006\u0002\b/¢\u0006\u0002\b0H\u0007¢\u0006\u0004\b1\u00102\u001a\u001f\u00103\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u000204H\u0007¢\u0006\u0002\u00105\u001a\r\u00106\u001a\u00020\u0001H\u0007¢\u0006\u0002\u00107\u001a¢\u0001\u00108\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u00032\u0006\u00109\u001a\u00020\u001a2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010(2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010:\u001a\u00020\u001a2\b\b\u0002\u0010;\u001a\u00020<2\u0015\b\u0002\u0010=\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010(¢\u0006\u0002\b/2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00032\u001e\b\u0002\u0010,\u001a\u0018\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00010-¢\u0006\u0002\b/¢\u0006\u0002\b0H\u0007¢\u0006\u0002\u0010>\u001a\u001f\u0010?\u001a\u00020\u00012\u0006\u00109\u001a\u00020\u001a2\b\b\u0002\u0010:\u001a\u00020\u001aH\u0003¢\u0006\u0002\u0010@\u001aª\u0001\u0010A\u001a\u00020\u00012\u0006\u0010B\u001a\u00020\u00032\u0006\u0010C\u001a\u00020\u00032\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010-2\u0006\u0010E\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010F\u001a\u00020G2\b\b\u0002\u0010H\u001a\u00020\u001a2\b\b\u0002\u0010I\u001a\u00020\u001c2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010J\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010(2\b\b\u0002\u0010K\u001a\u00020\u00032\b\b\u0002\u0010L\u001a\u00020\u00052\u0015\b\u0002\u0010,\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010(¢\u0006\u0002\b/H\u0007¢\u0006\u0004\bM\u0010N\u001a-\u0010O\u001a\u00020\u00012\u0006\u0010P\u001a\u00020\u00032\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010(2\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010Q\u001a\u0019\u0010R\u001a\u00020\u00012\b\b\u0002\u0010\u001b\u001a\u00020\u001cH\u0007¢\u0006\u0004\bS\u0010T\"\u0010\u0010\u001f\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0004\n\u0002\u0010 \"\u0010\u0010!\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0004\n\u0002\u0010 ¨\u0006U²\u0006\n\u0010V\u001a\u00020\u001aX\u008a\u008e\u0002"}, d2 = {"GroupLabel", "", "text", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "FooterNote", "color", "Landroidx/compose/ui/graphics/Color;", "FooterNote-FNF3uiM", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V", "DetailNote", ShellService.KEY_COPY_SUMMARY, "detail", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "IconTile", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "tone", "Lcom/wangzan101/mika/ui/components/TileTone;", "brandTile", "IconTile-gKt5lHk", "(Landroidx/compose/ui/graphics/vector/ImageVector;Lcom/wangzan101/mika/ui/components/TileTone;Landroidx/compose/ui/graphics/Color;Landroidx/compose/runtime/Composer;II)V", "topHairline", "first", "", RootControl.KEY_START, "Landroidx/compose/ui/unit/Dp;", "topHairline-EnRY0Kc", "(Landroidx/compose/ui/Modifier;ZFJ)Landroidx/compose/ui/Modifier;", "TextStartWithIcon", "F", "TextStartPlain", "ListRow", TerminalActivity.EXTRA_TITLE, "subtitle", "titleColor", "detailColor", "onClick", "Lkotlin/Function0;", "titleMaxLines", "", AppsAfterTask.KEY_NOTE, "trailing", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "ListRow-kE-2Emc", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;ZJLcom/wangzan101/mika/ui/components/TileTone;Landroidx/compose/ui/graphics/Color;Ljava/lang/String;JLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ILjava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "RowValue", "Lcom/wangzan101/mika/ui/components/ValueTone;", "(Ljava/lang/String;Lcom/wangzan101/mika/ui/components/ValueTone;Landroidx/compose/runtime/Composer;II)V", "RowChevron", "(Landroidx/compose/runtime/Composer;I)V", "RadioRow", UiStates.SELECTED, PocketGuardManager.ENABLED, "titleStyle", "Landroidx/compose/ui/text/TextStyle;", "below", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "RadioMark", "(ZZLandroidx/compose/runtime/Composer;II)V", "InputRow", "label", "value", "onChange", "placeholder", "keyboard", "Landroidx/compose/ui/text/input/KeyboardType;", "secret", "labelWidth", "onClear", "clearDescription", "clearModifier", "InputRow-zpcZPOU", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;ZIZFLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "FieldClearButton", "description", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Hairline", "Hairline-kHDZbjc", "(FLandroidx/compose/runtime/Composer;II)V", "app_release", AbstractCircuitBreaker.PROPERTY_NAME}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RowsKt {
    private static final float TextStartWithIcon = Dp.m6302constructorimpl(60);
    private static final float TextStartPlain = Dp.m6302constructorimpl(16);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailNote$lambda$11(String str, String str2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        DetailNote(str, str2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FieldClearButton$lambda$43(String str, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        FieldClearButton(str, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FooterNote_FNF3uiM$lambda$2(String str, Modifier modifier, long j, int i, int i2, Composer composer, int i3) {
        m9157FooterNoteFNF3uiM(str, modifier, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupLabel$lambda$0(String str, Modifier modifier, int i, int i2, Composer composer, int i3) {
        GroupLabel(str, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Hairline_kHDZbjc$lambda$44(float f, int i, int i2, Composer composer, int i3) {
        m9158HairlinekHDZbjc(f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconTile_gKt5lHk$lambda$13(ImageVector imageVector, TileTone tileTone, Color color, int i, int i2, Composer composer, int i3) {
        m9159IconTilegKt5lHk(imageVector, tileTone, color, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconTile_gKt5lHk$lambda$15(ImageVector imageVector, TileTone tileTone, Color color, int i, int i2, Composer composer, int i3) {
        m9159IconTilegKt5lHk(imageVector, tileTone, color, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputRow_zpcZPOU$lambda$39(String str, String str2, Function1 function1, String str3, boolean z, int i, boolean z2, float f, Modifier modifier, Function0 function0, String str4, Modifier modifier2, Function2 function2, int i2, int i3, int i4, Composer composer, int i5) {
        m9160InputRowzpcZPOU(str, str2, function1, str3, z, i, z2, f, modifier, function0, str4, modifier2, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListRow_kE_2Emc$lambda$24(ImageVector imageVector, String str, String str2, boolean z, long j, TileTone tileTone, Color color, String str3, long j2, Function0 function0, Modifier modifier, int i, String str4, Function3 function3, int i2, int i3, int i4, Composer composer, int i5) {
        m9161ListRowkE2Emc(imageVector, str, str2, z, j, tileTone, color, str3, j2, function0, modifier, i, str4, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadioMark$lambda$35(boolean z, boolean z2, int i, int i2, Composer composer, int i3) {
        RadioMark(z, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadioRow$lambda$33(String str, boolean z, Function0 function0, String str2, boolean z2, boolean z3, TextStyle textStyle, Function2 function2, Modifier modifier, String str3, Function3 function3, int i, int i2, int i3, Composer composer, int i4) {
        RadioRow(str, z, function0, str2, z2, z3, textStyle, function2, modifier, str3, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RowChevron$lambda$26(int i, Composer composer, int i2) {
        RowChevron(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RowValue$lambda$25(String str, ValueTone valueTone, int i, int i2, Composer composer, int i3) {
        RowValue(str, valueTone, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    public static final void GroupLabel(final String text, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        int i4;
        Modifier modifier3;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1144000411);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(text) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i4 = i3;
            if ((i4 & 19) == 18 || !composerStartRestartGroup.getSkipping()) {
                if (i5 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1144000411, i4, -1, "com.wangzan101.mika.ui.components.GroupLabel (Rows.kt:56)");
                }
                float f = 8;
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(text, PaddingKt.m687paddingqDBjuR0$default(modifier3, 0.0f, Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), 5, null), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getLabel(), composer2, i4 & 14, 1572864, 65528);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RowsKt.GroupLabel$lambda$0(text, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        i4 = i3;
        if ((i4 & 19) == 18) {
            if (i5 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1144000411, i4, -1, "com.wangzan101.mika.ui.components.GroupLabel (Rows.kt:56)");
            }
            float f2 = 8;
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(text, PaddingKt.m687paddingqDBjuR0$default(modifier3, 0.0f, Dp.m6302constructorimpl(f2), 0.0f, Dp.m6302constructorimpl(f2), 5, null), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getLabel(), composer2, i4 & 14, 1572864, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        } else {
            if (i5 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1144000411, i4, -1, "com.wangzan101.mika.ui.components.GroupLabel (Rows.kt:56)");
            }
            float f3 = 8;
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(text, PaddingKt.m687paddingqDBjuR0$default(modifier3, 0.0f, Dp.m6302constructorimpl(f3), 0.0f, Dp.m6302constructorimpl(f3), 5, null), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getLabel(), composer2, i4 & 14, 1572864, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RowsKt.GroupLabel$lambda$0(text, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0080  */
    /* JADX WARN: Code duplicated, block: B:45:0x0083  */
    /* JADX WARN: Code duplicated, block: B:46:0x008c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:56:0x0110  */
    /* JADX WARN: Code duplicated, block: B:60:0x011d  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: FooterNote-FNF3uiM, reason: not valid java name */
    public static final void m9157FooterNoteFNF3uiM(final String text, Modifier modifier, long j, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        long j2;
        int i5;
        Modifier modifier3;
        long jM3878getUnspecified0d7_KjU;
        long ink3;
        Composer composer2;
        final long j3;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer composerStartRestartGroup = composer.startRestartGroup(-71369036);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(text) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    j2 = j;
                    if (composerStartRestartGroup.changed(j2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i3 & 147) != 146 && composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    composer2 = composerStartRestartGroup;
                    modifier4 = modifier2;
                    j3 = j2;
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                    } else {
                        jM3878getUnspecified0d7_KjU = j2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-71369036, i3, -1, "com.wangzan101.mika.ui.components.FooterNote (Rows.kt:62)");
                    }
                    float f = 16;
                    Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(12), 2, null);
                    TextStyle hint = MikaType.INSTANCE.getHint();
                    composerStartRestartGroup.startReplaceGroup(133841304);
                    if (jM3878getUnspecified0d7_KjU != 16) {
                        ink3 = jM3878getUnspecified0d7_KjU;
                    } else {
                        ink3 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifier5 = modifier3;
                    composer2 = composerStartRestartGroup;
                    TextKt.m2375Text4IGK_g(text, modifierM687paddingqDBjuR0$default, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint, composer2, i3 & 14, 1572864, 65528);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    j3 = jM3878getUnspecified0d7_KjU;
                    modifier4 = modifier5;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RowsKt.FooterNote_FNF3uiM$lambda$2(text, modifier4, j3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            j2 = j;
            if ((i3 & 147) != 146) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                } else {
                    jM3878getUnspecified0d7_KjU = j2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-71369036, i3, -1, "com.wangzan101.mika.ui.components.FooterNote (Rows.kt:62)");
                }
                float f2 = 16;
                Modifier modifierM687paddingqDBjuR0$default2 = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), Dp.m6302constructorimpl(f2), 0.0f, Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(12), 2, null);
                TextStyle hint2 = MikaType.INSTANCE.getHint();
                composerStartRestartGroup.startReplaceGroup(133841304);
                if (jM3878getUnspecified0d7_KjU != 16) {
                    ink3 = jM3878getUnspecified0d7_KjU;
                } else {
                    ink3 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3();
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifier6 = modifier3;
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(text, modifierM687paddingqDBjuR0$default2, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint2, composer2, i3 & 14, 1572864, 65528);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j3 = jM3878getUnspecified0d7_KjU;
                modifier4 = modifier6;
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                } else {
                    jM3878getUnspecified0d7_KjU = j2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-71369036, i3, -1, "com.wangzan101.mika.ui.components.FooterNote (Rows.kt:62)");
                }
                float f3 = 16;
                Modifier modifierM687paddingqDBjuR0$default3 = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), Dp.m6302constructorimpl(f3), 0.0f, Dp.m6302constructorimpl(f3), Dp.m6302constructorimpl(12), 2, null);
                TextStyle hint3 = MikaType.INSTANCE.getHint();
                composerStartRestartGroup.startReplaceGroup(133841304);
                if (jM3878getUnspecified0d7_KjU != 16) {
                    ink3 = jM3878getUnspecified0d7_KjU;
                } else {
                    ink3 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3();
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifier7 = modifier3;
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(text, modifierM687paddingqDBjuR0$default3, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint3, composer2, i3 & 14, 1572864, 65528);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j3 = jM3878getUnspecified0d7_KjU;
                modifier4 = modifier7;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RowsKt.FooterNote_FNF3uiM$lambda$2(text, modifier4, j3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                j2 = j;
                if (composerStartRestartGroup.changed(j2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i3 & 147) != 146) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                } else {
                    jM3878getUnspecified0d7_KjU = j2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-71369036, i3, -1, "com.wangzan101.mika.ui.components.FooterNote (Rows.kt:62)");
                }
                float f4 = 16;
                Modifier modifierM687paddingqDBjuR0$default4 = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), Dp.m6302constructorimpl(f4), 0.0f, Dp.m6302constructorimpl(f4), Dp.m6302constructorimpl(12), 2, null);
                TextStyle hint4 = MikaType.INSTANCE.getHint();
                composerStartRestartGroup.startReplaceGroup(133841304);
                if (jM3878getUnspecified0d7_KjU != 16) {
                    ink3 = jM3878getUnspecified0d7_KjU;
                } else {
                    ink3 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3();
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifier8 = modifier3;
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(text, modifierM687paddingqDBjuR0$default4, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint4, composer2, i3 & 14, 1572864, 65528);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j3 = jM3878getUnspecified0d7_KjU;
                modifier4 = modifier8;
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                } else {
                    jM3878getUnspecified0d7_KjU = j2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-71369036, i3, -1, "com.wangzan101.mika.ui.components.FooterNote (Rows.kt:62)");
                }
                float f5 = 16;
                Modifier modifierM687paddingqDBjuR0$default5 = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), Dp.m6302constructorimpl(f5), 0.0f, Dp.m6302constructorimpl(f5), Dp.m6302constructorimpl(12), 2, null);
                TextStyle hint5 = MikaType.INSTANCE.getHint();
                composerStartRestartGroup.startReplaceGroup(133841304);
                if (jM3878getUnspecified0d7_KjU != 16) {
                    ink3 = jM3878getUnspecified0d7_KjU;
                } else {
                    ink3 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3();
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifier9 = modifier3;
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(text, modifierM687paddingqDBjuR0$default5, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint5, composer2, i3 & 14, 1572864, 65528);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j3 = jM3878getUnspecified0d7_KjU;
                modifier4 = modifier9;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RowsKt.FooterNote_FNF3uiM$lambda$2(text, modifier4, j3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        j2 = j;
        if ((i3 & 147) != 146) {
            if (i6 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i4 != 0) {
                jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
            } else {
                jM3878getUnspecified0d7_KjU = j2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-71369036, i3, -1, "com.wangzan101.mika.ui.components.FooterNote (Rows.kt:62)");
            }
            float f6 = 16;
            Modifier modifierM687paddingqDBjuR0$default6 = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), Dp.m6302constructorimpl(f6), 0.0f, Dp.m6302constructorimpl(f6), Dp.m6302constructorimpl(12), 2, null);
            TextStyle hint6 = MikaType.INSTANCE.getHint();
            composerStartRestartGroup.startReplaceGroup(133841304);
            if (jM3878getUnspecified0d7_KjU != 16) {
                ink3 = jM3878getUnspecified0d7_KjU;
            } else {
                ink3 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3();
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifier10 = modifier3;
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(text, modifierM687paddingqDBjuR0$default6, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint6, composer2, i3 & 14, 1572864, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            j3 = jM3878getUnspecified0d7_KjU;
            modifier4 = modifier10;
        } else {
            if (i6 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i4 != 0) {
                jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
            } else {
                jM3878getUnspecified0d7_KjU = j2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-71369036, i3, -1, "com.wangzan101.mika.ui.components.FooterNote (Rows.kt:62)");
            }
            float f7 = 16;
            Modifier modifierM687paddingqDBjuR0$default7 = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), Dp.m6302constructorimpl(f7), 0.0f, Dp.m6302constructorimpl(f7), Dp.m6302constructorimpl(12), 2, null);
            TextStyle hint7 = MikaType.INSTANCE.getHint();
            composerStartRestartGroup.startReplaceGroup(133841304);
            if (jM3878getUnspecified0d7_KjU != 16) {
                ink3 = jM3878getUnspecified0d7_KjU;
            } else {
                ink3 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3();
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifier11 = modifier3;
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(text, modifierM687paddingqDBjuR0$default7, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint7, composer2, i3 & 14, 1572864, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            j3 = jM3878getUnspecified0d7_KjU;
            modifier4 = modifier11;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RowsKt.FooterNote_FNF3uiM$lambda$2(text, modifier4, j3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x007d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x008a  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:51:0x0102  */
    /* JADX WARN: Code duplicated, block: B:54:0x010e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0112  */
    /* JADX WARN: Code duplicated, block: B:58:0x0137  */
    /* JADX WARN: Code duplicated, block: B:60:0x0145  */
    /* JADX WARN: Code duplicated, block: B:63:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:65:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:70:0x0256  */
    /* JADX WARN: Code duplicated, block: B:73:0x0262  */
    /* JADX WARN: Code duplicated, block: B:74:0x0266  */
    /* JADX WARN: Code duplicated, block: B:77:0x028b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0299  */
    /* JADX WARN: Code duplicated, block: B:82:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:83:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:86:0x0397  */
    /* JADX WARN: Code duplicated, block: B:87:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:90:0x0401  */
    /* JADX WARN: Code duplicated, block: B:94:0x040c  */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    public static final void DetailNote(final String summary, final String detail, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Modifier modifier3;
        Object objRememberedValue;
        final MutableState mutableState;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Composer composer2;
        final Modifier modifier4;
        boolean zChanged;
        Object objRememberedValue2;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Composer composerM3335constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        float f;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Composer composerStartRestartGroup = composer.startRestartGroup(292858406);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(summary) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(detail) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            i4 = i3;
            if ((i4 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                if (i5 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(292858406, i4, -1, "com.wangzan101.mika.ui.components.DetailNote (Rows.kt:71)");
                }
                Object[] objArr = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RowsKt.DetailNote$lambda$4$lambda$3();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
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
                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                Modifier modifier5 = modifier3;
                TextKt.m2375Text4IGK_g(summary, (Modifier) null, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composerStartRestartGroup, i4 & 14, 1572864, 65530);
                composerStartRestartGroup.startReplaceGroup(-1074471011);
                if (StringsKt.isBlank(detail)) {
                    composer2 = composerStartRestartGroup;
                } else {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(mutableState);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RowsKt.DetailNote$lambda$10$lambda$8$lambda$7(mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(ClickableKt.m271clickableXHw0xAI$default(companion, false, null, null, (Function0) objRememberedValue2, 7, null), 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null);
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ImageVector chevron = MikaIcons.INSTANCE.getChevron();
                    Modifier modifierM728size3ABfNKs = SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9242getSmallIconD9Ej5fM());
                    if (DetailNote$lambda$5(mutableState)) {
                        f = 90.0f;
                    } else {
                        f = 0.0f;
                    }
                    ControlsKt.m9137DirectionalIconww6aTOc(chevron, null, RotateKt.rotate(modifierM728size3ABfNKs, f), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getAccent(), composerStartRestartGroup, 54, 0);
                    String strTr = UiTextKt.tr(R.string.details, new Object[0]);
                    Modifier modifierM687paddingqDBjuR0$default2 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 0.0f, 14, null);
                    TextStyle hint = MikaType.INSTANCE.getHint();
                    TextKt.m2375Text4IGK_g(strTr, modifierM687paddingqDBjuR0$default2, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint.m5813copyp1EtxEg((16777183 & 1) != 0 ? hint.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? hint.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? hint.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? hint.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? hint.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? hint.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? hint.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? hint.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? hint.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? hint.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? hint.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? hint.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? hint.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? hint.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? hint.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? hint.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? hint.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? hint.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? hint.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? hint.platformStyle : null, (16777183 & 1048576) != 0 ? hint.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? hint.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? hint.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? hint.paragraphStyle.getTextMotion() : null), composerStartRestartGroup, 48, 0, 65528);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (DetailNote$lambda$5(mutableState)) {
                        composer2 = composerStartRestartGroup;
                        TextKt.m2375Text4IGK_g(detail, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 13, null), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, ((i4 >> 3) & 14) | 48, 1572864, 65528);
                    } else {
                        composer2 = composerStartRestartGroup;
                    }
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier4 = modifier5;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier4 = modifier2;
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RowsKt.DetailNote$lambda$11(summary, detail, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        i4 = i3;
        if ((i4 & 147) == 146) {
            if (i5 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(292858406, i4, -1, "com.wangzan101.mika.ui.components.DetailNote (Rows.kt:71)");
            }
            Object[] objArr2 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RowsKt.DetailNote$lambda$4$lambda$3();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            Modifier modifier6 = modifier3;
            TextKt.m2375Text4IGK_g(summary, (Modifier) null, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composerStartRestartGroup, i4 & 14, 1572864, 65530);
            composerStartRestartGroup.startReplaceGroup(-1074471011);
            if (StringsKt.isBlank(detail)) {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(mutableState);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RowsKt.DetailNote$lambda$10$lambda$8$lambda$7(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RowsKt.DetailNote$lambda$10$lambda$8$lambda$7(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM687paddingqDBjuR0$default3 = PaddingKt.m687paddingqDBjuR0$default(ClickableKt.m271clickableXHw0xAI$default(companion2, false, null, null, (Function0) objRememberedValue2, 7, null), 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null);
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default3);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ImageVector chevron2 = MikaIcons.INSTANCE.getChevron();
                Modifier modifierM728size3ABfNKs2 = SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9242getSmallIconD9Ej5fM());
                if (DetailNote$lambda$5(mutableState)) {
                    f = 90.0f;
                } else {
                    f = 0.0f;
                }
                ControlsKt.m9137DirectionalIconww6aTOc(chevron2, null, RotateKt.rotate(modifierM728size3ABfNKs2, f), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getAccent(), composerStartRestartGroup, 54, 0);
                String strTr2 = UiTextKt.tr(R.string.details, new Object[0]);
                Modifier modifierM687paddingqDBjuR0$default4 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 0.0f, 14, null);
                TextStyle hint2 = MikaType.INSTANCE.getHint();
                TextKt.m2375Text4IGK_g(strTr2, modifierM687paddingqDBjuR0$default4, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint2.m5813copyp1EtxEg((16777183 & 1) != 0 ? hint2.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? hint2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? hint2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? hint2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? hint2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? hint2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? hint2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? hint2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? hint2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? hint2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? hint2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? hint2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? hint2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? hint2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? hint2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? hint2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? hint2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? hint2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? hint2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? hint2.platformStyle : null, (16777183 & 1048576) != 0 ? hint2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? hint2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? hint2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? hint2.paragraphStyle.getTextMotion() : null), composerStartRestartGroup, 48, 0, 65528);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (DetailNote$lambda$5(mutableState)) {
                    composer2 = composerStartRestartGroup;
                    TextKt.m2375Text4IGK_g(detail, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 13, null), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, ((i4 >> 3) & 14) | 48, 1572864, 65528);
                } else {
                    composer2 = composerStartRestartGroup;
                }
            } else {
                composer2 = composerStartRestartGroup;
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier6;
        } else {
            if (i5 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(292858406, i4, -1, "com.wangzan101.mika.ui.components.DetailNote (Rows.kt:71)");
            }
            Object[] objArr3 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RowsKt.DetailNote$lambda$4$lambda$3();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr3, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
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
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            Modifier modifier7 = modifier3;
            TextKt.m2375Text4IGK_g(summary, (Modifier) null, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composerStartRestartGroup, i4 & 14, 1572864, 65530);
            composerStartRestartGroup.startReplaceGroup(-1074471011);
            if (StringsKt.isBlank(detail)) {
                Modifier.Companion companion3 = Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(mutableState);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RowsKt.DetailNote$lambda$10$lambda$8$lambda$7(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RowsKt.DetailNote$lambda$10$lambda$8$lambda$7(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM687paddingqDBjuR0$default5 = PaddingKt.m687paddingqDBjuR0$default(ClickableKt.m271clickableXHw0xAI$default(companion3, false, null, null, (Function0) objRememberedValue2, 7, null), 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null);
                Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default5);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ImageVector chevron3 = MikaIcons.INSTANCE.getChevron();
                Modifier modifierM728size3ABfNKs3 = SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9242getSmallIconD9Ej5fM());
                if (DetailNote$lambda$5(mutableState)) {
                    f = 90.0f;
                } else {
                    f = 0.0f;
                }
                ControlsKt.m9137DirectionalIconww6aTOc(chevron3, null, RotateKt.rotate(modifierM728size3ABfNKs3, f), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getAccent(), composerStartRestartGroup, 54, 0);
                String strTr3 = UiTextKt.tr(R.string.details, new Object[0]);
                Modifier modifierM687paddingqDBjuR0$default6 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 0.0f, 14, null);
                TextStyle hint3 = MikaType.INSTANCE.getHint();
                TextKt.m2375Text4IGK_g(strTr3, modifierM687paddingqDBjuR0$default6, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint3.m5813copyp1EtxEg((16777183 & 1) != 0 ? hint3.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? hint3.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? hint3.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? hint3.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? hint3.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? hint3.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? hint3.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? hint3.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? hint3.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? hint3.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? hint3.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? hint3.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? hint3.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? hint3.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? hint3.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? hint3.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? hint3.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? hint3.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? hint3.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? hint3.platformStyle : null, (16777183 & 1048576) != 0 ? hint3.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? hint3.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? hint3.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? hint3.paragraphStyle.getTextMotion() : null), composerStartRestartGroup, 48, 0, 65528);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (DetailNote$lambda$5(mutableState)) {
                    composer2 = composerStartRestartGroup;
                    TextKt.m2375Text4IGK_g(detail, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 13, null), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, ((i4 >> 3) & 14) | 48, 1572864, 65528);
                } else {
                    composer2 = composerStartRestartGroup;
                }
            } else {
                composer2 = composerStartRestartGroup;
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier7;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RowsKt.DetailNote$lambda$11(summary, detail, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState DetailNote$lambda$4$lambda$3() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean DetailNote$lambda$5(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void DetailNote$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailNote$lambda$10$lambda$8$lambda$7(MutableState mutableState) {
        DetailNote$lambda$6(mutableState, !DetailNote$lambda$5(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:104:0x030b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0316  */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:45:0x0084  */
    /* JADX WARN: Code duplicated, block: B:47:0x0088  */
    /* JADX WARN: Code duplicated, block: B:48:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00af  */
    /* JADX WARN: Code duplicated, block: B:58:0x00de  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:64:0x010e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0150  */
    /* JADX WARN: Code duplicated, block: B:69:0x015c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0160  */
    /* JADX WARN: Code duplicated, block: B:73:0x0185  */
    /* JADX WARN: Code duplicated, block: B:75:0x0193  */
    /* JADX WARN: Code duplicated, block: B:78:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:85:0x0206  */
    /* JADX WARN: Code duplicated, block: B:88:0x020f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0221  */
    /* JADX WARN: Code duplicated, block: B:92:0x0275  */
    /* JADX WARN: Code duplicated, block: B:95:0x0281  */
    /* JADX WARN: Code duplicated, block: B:96:0x0285  */
    /* JADX WARN: Code duplicated, block: B:99:0x02aa  */
    /* JADX INFO: renamed from: IconTile-gKt5lHk, reason: not valid java name */
    public static final void m9159IconTilegKt5lHk(final ImageVector icon, TileTone tileTone, Color color, Composer composer, final int i, final int i2) {
        int i3;
        Color color2;
        TileTone tileTone2;
        Color color3;
        Pair<Color, Color> pairColors;
        long jM3852unboximpl;
        long jM3852unboximpl2;
        boolean z;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        final TileTone tileTone3;
        final Color color4;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Composer composerM3335constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        long ink;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object objConsume;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1425787344);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(icon) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(tileTone == null ? -1 : tileTone.ordinal()) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                color2 = color;
                i3 |= composerStartRestartGroup.changed(color2) ? 256 : 128;
            }
            if ((i3 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                if (i4 != 0) {
                    tileTone2 = TileTone.Neutral;
                } else {
                    tileTone2 = tileTone;
                }
                if (i5 != 0) {
                    color3 = null;
                } else {
                    color3 = color2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1425787344, i3, -1, "com.wangzan101.mika.ui.components.IconTile (Rows.kt:115)");
                }
                composerStartRestartGroup.startReplaceGroup(-87066038);
                if (color3 != null) {
                    pairColors = TuplesKt.to(color3, Color.m3832boximpl(Color.INSTANCE.m3878getUnspecified0d7_KjU()));
                } else {
                    pairColors = tileTone2.colors(MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6));
                }
                composerStartRestartGroup.endReplaceGroup();
                jM3852unboximpl = pairColors.component1().m3852unboximpl();
                jM3852unboximpl2 = pairColors.component2().m3852unboximpl();
                composerStartRestartGroup.startReplaceGroup(-87061505);
                composerStartRestartGroup.startReplaceGroup(-87061637);
                if (color3 == null) {
                    ProvidableCompositionLocal<Boolean> localPlainList = SurfacesKt.getLocalPlainList();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    objConsume = composerStartRestartGroup.consume(localPlainList);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (((Boolean) objConsume).booleanValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                composerStartRestartGroup.endReplaceGroup();
                if (z) {
                    Modifier modifierM728size3ABfNKs = SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9243getTileD9Ej5fM());
                    Alignment center = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM728size3ABfNKs);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    Modifier modifierM728size3ABfNKs2 = SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(22));
                    composerStartRestartGroup.startReplaceGroup(-224062110);
                    if (tileTone2 != TileTone.Neutral || tileTone2 == TileTone.Ok) {
                        ink = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk();
                    } else {
                        ink = jM3852unboximpl2;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    IconKt.m1832Iconww6aTOc(icon, (String) null, modifierM728size3ABfNKs2, ink, composerStartRestartGroup, (i3 & 14) | 432, 0);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final TileTone tileTone4 = tileTone2;
                        final Color color5 = color3;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RowsKt.IconTile_gKt5lHk$lambda$13(icon, tileTone4, color5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM237backgroundbw27NRU = BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9243getTileD9Ej5fM()), jM3852unboximpl, MikaShapes.INSTANCE.getTile());
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM237backgroundbw27NRU);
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
                if (!composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                IconKt.m1832Iconww6aTOc(icon, (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9244getTileIconD9Ej5fM()), jM3852unboximpl2, composerStartRestartGroup, (i3 & 14) | 432, 0);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                tileTone3 = tileTone2;
                color4 = color3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                tileTone3 = tileTone;
                color4 = color2;
            }
            scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup2 != null) {
                scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RowsKt.IconTile_gKt5lHk$lambda$15(icon, tileTone3, color4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        color2 = color;
        if ((i3 & 147) == 146) {
            if (i4 != 0) {
                tileTone2 = TileTone.Neutral;
            } else {
                tileTone2 = tileTone;
            }
            if (i5 != 0) {
                color3 = null;
            } else {
                color3 = color2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1425787344, i3, -1, "com.wangzan101.mika.ui.components.IconTile (Rows.kt:115)");
            }
            composerStartRestartGroup.startReplaceGroup(-87066038);
            if (color3 != null) {
                pairColors = TuplesKt.to(color3, Color.m3832boximpl(Color.INSTANCE.m3878getUnspecified0d7_KjU()));
            } else {
                pairColors = tileTone2.colors(MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6));
            }
            composerStartRestartGroup.endReplaceGroup();
            jM3852unboximpl = pairColors.component1().m3852unboximpl();
            jM3852unboximpl2 = pairColors.component2().m3852unboximpl();
            composerStartRestartGroup.startReplaceGroup(-87061505);
            composerStartRestartGroup.startReplaceGroup(-87061637);
            if (color3 == null) {
                ProvidableCompositionLocal<Boolean> localPlainList2 = SurfacesKt.getLocalPlainList();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                objConsume = composerStartRestartGroup.consume(localPlainList2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (((Boolean) objConsume).booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            composerStartRestartGroup.endReplaceGroup();
            if (z) {
                Modifier modifierM728size3ABfNKs3 = SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9243getTileD9Ej5fM());
                Alignment center3 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM728size3ABfNKs3);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                Modifier modifierM728size3ABfNKs4 = SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(22));
                composerStartRestartGroup.startReplaceGroup(-224062110);
                if (tileTone2 != TileTone.Neutral) {
                    ink = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk();
                } else {
                    ink = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk();
                }
                composerStartRestartGroup.endReplaceGroup();
                IconKt.m1832Iconww6aTOc(icon, (String) null, modifierM728size3ABfNKs4, ink, composerStartRestartGroup, (i3 & 14) | 432, 0);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final TileTone tileTone5 = tileTone2;
                    final Color color6 = color3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RowsKt.IconTile_gKt5lHk$lambda$13(icon, tileTone5, color6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierM237backgroundbw27NRU2 = BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9243getTileD9Ej5fM()), jM3852unboximpl, MikaShapes.INSTANCE.getTile());
            Alignment center4 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(center4, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM237backgroundbw27NRU2);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
            IconKt.m1832Iconww6aTOc(icon, (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9244getTileIconD9Ej5fM()), jM3852unboximpl2, composerStartRestartGroup, (i3 & 14) | 432, 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            tileTone3 = tileTone2;
            color4 = color3;
        } else {
            if (i4 != 0) {
                tileTone2 = TileTone.Neutral;
            } else {
                tileTone2 = tileTone;
            }
            if (i5 != 0) {
                color3 = null;
            } else {
                color3 = color2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1425787344, i3, -1, "com.wangzan101.mika.ui.components.IconTile (Rows.kt:115)");
            }
            composerStartRestartGroup.startReplaceGroup(-87066038);
            if (color3 != null) {
                pairColors = TuplesKt.to(color3, Color.m3832boximpl(Color.INSTANCE.m3878getUnspecified0d7_KjU()));
            } else {
                pairColors = tileTone2.colors(MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6));
            }
            composerStartRestartGroup.endReplaceGroup();
            jM3852unboximpl = pairColors.component1().m3852unboximpl();
            jM3852unboximpl2 = pairColors.component2().m3852unboximpl();
            composerStartRestartGroup.startReplaceGroup(-87061505);
            composerStartRestartGroup.startReplaceGroup(-87061637);
            if (color3 == null) {
                ProvidableCompositionLocal<Boolean> localPlainList3 = SurfacesKt.getLocalPlainList();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                objConsume = composerStartRestartGroup.consume(localPlainList3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (((Boolean) objConsume).booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            composerStartRestartGroup.endReplaceGroup();
            if (z) {
                Modifier modifierM728size3ABfNKs5 = SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9243getTileD9Ej5fM());
                Alignment center5 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(center5, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM728size3ABfNKs5);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                Modifier modifierM728size3ABfNKs6 = SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(22));
                composerStartRestartGroup.startReplaceGroup(-224062110);
                if (tileTone2 != TileTone.Neutral) {
                    ink = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk();
                } else {
                    ink = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk();
                }
                composerStartRestartGroup.endReplaceGroup();
                IconKt.m1832Iconww6aTOc(icon, (String) null, modifierM728size3ABfNKs6, ink, composerStartRestartGroup, (i3 & 14) | 432, 0);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final TileTone tileTone6 = tileTone2;
                    final Color color7 = color3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RowsKt.IconTile_gKt5lHk$lambda$13(icon, tileTone6, color7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierM237backgroundbw27NRU3 = BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9243getTileD9Ej5fM()), jM3852unboximpl, MikaShapes.INSTANCE.getTile());
            Alignment center6 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(center6, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM237backgroundbw27NRU3);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
            IconKt.m1832Iconww6aTOc(icon, (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9244getTileIconD9Ej5fM()), jM3852unboximpl2, composerStartRestartGroup, (i3 & 14) | 432, 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            tileTone3 = tileTone2;
            color4 = color3;
        }
        scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RowsKt.IconTile_gKt5lHk$lambda$15(icon, tileTone3, color4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: topHairline-EnRY0Kc, reason: not valid java name */
    private static final Modifier m9162topHairlineEnRY0Kc(Modifier modifier, boolean z, final float f, final long j) {
        return z ? modifier : DrawModifierKt.drawBehind(modifier, new Function1() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RowsKt.topHairline_EnRY0Kc$lambda$16(j, f, (DrawScope) obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0127  */
    /* JADX WARN: Code duplicated, block: B:101:0x012c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0132  */
    /* JADX WARN: Code duplicated, block: B:105:0x0138  */
    /* JADX WARN: Code duplicated, block: B:106:0x013b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0143  */
    /* JADX WARN: Code duplicated, block: B:111:0x0148  */
    /* JADX WARN: Code duplicated, block: B:113:0x014e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0154  */
    /* JADX WARN: Code duplicated, block: B:116:0x0157  */
    /* JADX WARN: Code duplicated, block: B:118:0x015c  */
    /* JADX WARN: Code duplicated, block: B:121:0x0162  */
    /* JADX WARN: Code duplicated, block: B:122:0x0165  */
    /* JADX WARN: Code duplicated, block: B:124:0x016b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0171  */
    /* JADX WARN: Code duplicated, block: B:127:0x0174  */
    /* JADX WARN: Code duplicated, block: B:131:0x017e  */
    /* JADX WARN: Code duplicated, block: B:132:0x0181  */
    /* JADX WARN: Code duplicated, block: B:134:0x0185  */
    /* JADX WARN: Code duplicated, block: B:136:0x018d  */
    /* JADX WARN: Code duplicated, block: B:137:0x0190  */
    /* JADX WARN: Code duplicated, block: B:142:0x019b  */
    /* JADX WARN: Code duplicated, block: B:143:0x019e  */
    /* JADX WARN: Code duplicated, block: B:145:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:148:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:153:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:159:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:161:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:162:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:165:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:166:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:168:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:169:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:171:0x0203  */
    /* JADX WARN: Code duplicated, block: B:172:0x0208  */
    /* JADX WARN: Code duplicated, block: B:174:0x020c  */
    /* JADX WARN: Code duplicated, block: B:175:0x020f  */
    /* JADX WARN: Code duplicated, block: B:177:0x0213  */
    /* JADX WARN: Code duplicated, block: B:178:0x0216  */
    /* JADX WARN: Code duplicated, block: B:180:0x021a  */
    /* JADX WARN: Code duplicated, block: B:181:0x0223  */
    /* JADX WARN: Code duplicated, block: B:183:0x0227  */
    /* JADX WARN: Code duplicated, block: B:184:0x0229  */
    /* JADX WARN: Code duplicated, block: B:186:0x022d  */
    /* JADX WARN: Code duplicated, block: B:187:0x0233  */
    /* JADX WARN: Code duplicated, block: B:189:0x0237  */
    /* JADX WARN: Code duplicated, block: B:190:0x023d  */
    /* JADX WARN: Code duplicated, block: B:192:0x0241  */
    /* JADX WARN: Code duplicated, block: B:193:0x0244  */
    /* JADX WARN: Code duplicated, block: B:195:0x0248  */
    /* JADX WARN: Code duplicated, block: B:196:0x0250  */
    /* JADX WARN: Code duplicated, block: B:199:0x0258  */
    /* JADX WARN: Code duplicated, block: B:202:0x028d  */
    /* JADX WARN: Code duplicated, block: B:203:0x028f  */
    /* JADX WARN: Code duplicated, block: B:206:0x029d  */
    /* JADX WARN: Code duplicated, block: B:209:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:212:0x02af A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:216:0x02be  */
    /* JADX WARN: Code duplicated, block: B:219:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:222:0x0304  */
    /* JADX WARN: Code duplicated, block: B:223:0x0307  */
    /* JADX WARN: Code duplicated, block: B:226:0x031b  */
    /* JADX WARN: Code duplicated, block: B:229:0x039b  */
    /* JADX WARN: Code duplicated, block: B:232:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:233:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:236:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:238:0x03de  */
    /* JADX WARN: Code duplicated, block: B:241:0x040a  */
    /* JADX WARN: Code duplicated, block: B:244:0x048a  */
    /* JADX WARN: Code duplicated, block: B:247:0x0496  */
    /* JADX WARN: Code duplicated, block: B:248:0x049a  */
    /* JADX WARN: Code duplicated, block: B:251:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:253:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:256:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:257:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:260:0x055c  */
    /* JADX WARN: Code duplicated, block: B:264:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:267:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:272:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:273:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:277:0x0660  */
    /* JADX WARN: Code duplicated, block: B:281:0x067e  */
    /* JADX WARN: Code duplicated, block: B:283:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072  */
    /* JADX WARN: Code duplicated, block: B:41:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0088  */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0093  */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    /* JADX WARN: Code duplicated, block: B:53:0x009c  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00af  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00df  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:86:0x0100  */
    /* JADX WARN: Code duplicated, block: B:90:0x010a  */
    /* JADX WARN: Code duplicated, block: B:91:0x010f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0115  */
    /* JADX WARN: Code duplicated, block: B:95:0x011b  */
    /* JADX WARN: Code duplicated, block: B:96:0x011e  */
    /* JADX INFO: renamed from: ListRow-kE-2Emc, reason: not valid java name */
    public static final void m9161ListRowkE2Emc(final ImageVector imageVector, final String title, String str, boolean z, long j, TileTone tileTone, Color color, String str2, long j2, Function0<Unit> function0, Modifier modifier, int i, String str3, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        String str4;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int iOrdinal;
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
        int i28;
        String str5;
        boolean z2;
        long jM3878getUnspecified0d7_KjU;
        TileTone tileTone2;
        Color color2;
        String str6;
        long jM3878getUnspecified0d7_KjU2;
        Function0<Unit> function1;
        Modifier modifier2;
        int i29;
        String str7;
        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3M9127getLambda$666364251$app_release;
        MikaColors colors;
        ImageVector imageVectorRememberCardIcon;
        String str8;
        String str9;
        String strJoinToString$default;
        float f;
        int i30;
        Modifier.Companion companionM271clickableXHw0xAI$default;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Composer composerM3335constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        long ink;
        Modifier modifier3;
        Composer composer2;
        String str10;
        int i31;
        String str11;
        final Function0<Unit> function2;
        final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4;
        final long j3;
        final TileTone tileTone3;
        final Color color3;
        final String str12;
        final long j4;
        final int i32;
        final String str13;
        final boolean z3;
        long ink3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(title, "title");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1758539165);
        if ((i4 & 1) != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i5 = (composerStartRestartGroup.changed(imageVector) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i2 & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(title) ? 32 : 16;
        }
        int i33 = i4 & 4;
        if (i33 == 0) {
            if ((i2 & 384) == 0) {
                str4 = str;
                i5 |= composerStartRestartGroup.changed(str4) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i2 & 3072) == 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 16;
                if (i8 != 0) {
                    i5 |= CpioConstants.C_ISBLK;
                } else if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    if (composerStartRestartGroup.changed(j)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 32;
                if (i10 != 0) {
                    i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (tileTone == null) {
                        iOrdinal = -1;
                    } else {
                        iOrdinal = tileTone.ordinal();
                    }
                    if (composerStartRestartGroup.changed(iOrdinal)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 64;
                if (i12 != 0) {
                    i5 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(color)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i5 |= i13;
                }
                i14 = i4 & 128;
                if (i14 != 0) {
                    i5 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(str2)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 256;
                if (i16 != 0) {
                    i5 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(j2)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i5 |= i17;
                }
                i18 = i4 & 512;
                if (i18 != 0) {
                    i5 |= LZMA2Options.DICT_SIZE_MAX;
                } else if ((i2 & LZMA2Options.DICT_SIZE_MAX) == 0) {
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i19 = 536870912;
                    } else {
                        i19 = 268435456;
                    }
                    i5 |= i19;
                }
                i20 = i4 & 1024;
                if (i20 != 0) {
                    i21 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if (composerStartRestartGroup.changed(modifier)) {
                        i22 = 4;
                    } else {
                        i22 = 2;
                    }
                    i21 = i3 | i22;
                } else {
                    i21 = i3;
                }
                i23 = i4 & 2048;
                if (i23 != 0) {
                    i21 |= 48;
                } else if ((i3 & 48) == 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i24 = 32;
                    } else {
                        i24 = 16;
                    }
                    i21 |= i24;
                }
                i25 = i21;
                i26 = i4 & 4096;
                if (i26 != 0) {
                    if ((i3 & 384) == 0) {
                        if (composerStartRestartGroup.changed(str3)) {
                            i27 = 256;
                        } else {
                            i27 = 128;
                        }
                        i25 |= i27;
                    }
                    i28 = i4 & 8192;
                    if (i28 != 0) {
                        if ((i3 & 3072) == 0) {
                            i25 |= composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024;
                        }
                        if ((i5 & 306783379) == 306783378 || (i25 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
                            if (i33 != 0) {
                                str5 = null;
                            } else {
                                str5 = str4;
                            }
                            if (i6 != 0) {
                                z2 = false;
                            } else {
                                z2 = z;
                            }
                            if (i8 != 0) {
                                jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                            } else {
                                jM3878getUnspecified0d7_KjU = j;
                            }
                            if (i10 != 0) {
                                tileTone2 = TileTone.Neutral;
                            } else {
                                tileTone2 = tileTone;
                            }
                            if (i12 != 0) {
                                color2 = null;
                            } else {
                                color2 = color;
                            }
                            if (i14 != 0) {
                                str6 = null;
                            } else {
                                str6 = str2;
                            }
                            if (i16 != 0) {
                                jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                            } else {
                                jM3878getUnspecified0d7_KjU2 = j2;
                            }
                            if (i18 != 0) {
                                function1 = null;
                            } else {
                                function1 = function0;
                            }
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i23 != 0) {
                                i29 = Integer.MAX_VALUE;
                            } else {
                                i29 = i;
                            }
                            if (i26 != 0) {
                                str7 = null;
                            } else {
                                str7 = str3;
                            }
                            if (i28 != 0) {
                                function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                            } else {
                                function3M9127getLambda$666364251$app_release = function3;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                            }
                            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                            int i34 = (i5 >> 3) & 14;
                            boolean zRememberCardNote = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i34 | ((i25 >> 3) & 112), 4);
                            composerStartRestartGroup.startReplaceGroup(-2033968326);
                            if (color2 != null) {
                                imageVectorRememberCardIcon = imageVector;
                            } else {
                                imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            String[] strArr = new String[2];
                            if (str5 != null || str5.length() <= 0) {
                                str8 = null;
                            } else {
                                str8 = str5;
                            }
                            strArr[0] = str8;
                            if (str7 != null || zRememberCardNote || str7.length() <= 0) {
                                str9 = null;
                            } else {
                                str9 = str7;
                            }
                            strArr[1] = str9;
                            strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.LF, null, null, 0, null, null, 62, null);
                            if (strJoinToString$default.length() == 0) {
                                strJoinToString$default = null;
                            }
                            String str14 = strJoinToString$default;
                            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                            if (imageVectorRememberCardIcon != null) {
                                f = TextStartWithIcon;
                            } else {
                                f = TextStartPlain;
                            }
                            i30 = i5;
                            Modifier modifierM9162topHairlineEnRY0Kc = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default, z2, f, colors.getHair());
                            companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                            if (function1 != null) {
                                companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                            }
                            Modifier modifierM685paddingVpY3zN4$default = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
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
                            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            composerStartRestartGroup.startReplaceGroup(-1306945928);
                            if (imageVectorRememberCardIcon != null) {
                                m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            Modifier modifierM685paddingVpY3zN4$default2 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default2);
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                            composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            TextStyle body = MikaType.INSTANCE.getBody();
                            if (jM3878getUnspecified0d7_KjU != 16) {
                                ink = jM3878getUnspecified0d7_KjU;
                            } else {
                                ink = colors.getInk();
                            }
                            int i35 = i25;
                            boolean z4 = z2;
                            modifier3 = modifier2;
                            Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function5 = function3M9127getLambda$666364251$app_release;
                            TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body, composerStartRestartGroup, i34, ((i25 << 6) & 7168) | 1572912, 55290);
                            composer2 = composerStartRestartGroup;
                            composer2.startReplaceGroup(-195810040);
                            str10 = str14;
                            if (str10 != null || str10.length() == 0) {
                                i31 = 2;
                            } else {
                                i31 = 2;
                                TextKt.m2375Text4IGK_g(str14, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 48, 1572864, 65528);
                            }
                            composer2.endReplaceGroup();
                            composer2.startReplaceGroup(-195806170);
                            str11 = str6;
                            if (str11 != null && str11.length() != 0) {
                                Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                                TextStyle hint = MikaType.INSTANCE.getHint();
                                if (jM3878getUnspecified0d7_KjU2 != 16) {
                                    ink3 = jM3878getUnspecified0d7_KjU2;
                                } else {
                                    ink3 = colors.getInk3();
                                }
                                TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                            }
                            composer2.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            function5.invoke(rowScopeInstance, composer2, Integer.valueOf(6 | ((i35 >> 6) & 112)));
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function2 = function1;
                            function4 = function5;
                            str4 = str5;
                            j3 = jM3878getUnspecified0d7_KjU;
                            tileTone3 = tileTone2;
                            color3 = color2;
                            str12 = str6;
                            j4 = jM3878getUnspecified0d7_KjU2;
                            i32 = i29;
                            str13 = str7;
                            z3 = z4;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            z3 = z;
                            j3 = j;
                            tileTone3 = tileTone;
                            color3 = color;
                            str12 = str2;
                            j4 = j2;
                            function2 = function0;
                            modifier3 = modifier;
                            i32 = i;
                            function4 = function3;
                            composer2 = composerStartRestartGroup;
                            str13 = str3;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            final String str15 = str4;
                            final Modifier modifier4 = modifier3;
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return RowsKt.ListRow_kE_2Emc$lambda$24(imageVector, title, str15, z3, j3, tileTone3, color3, str12, j4, function2, modifier4, i32, str13, function4, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i25 |= 3072;
                    if ((i5 & 306783379) == 306783378) {
                        if (i33 != 0) {
                            str5 = null;
                        } else {
                            str5 = str4;
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                        } else {
                            jM3878getUnspecified0d7_KjU = j;
                        }
                        if (i10 != 0) {
                            tileTone2 = TileTone.Neutral;
                        } else {
                            tileTone2 = tileTone;
                        }
                        if (i12 != 0) {
                            color2 = null;
                        } else {
                            color2 = color;
                        }
                        if (i14 != 0) {
                            str6 = null;
                        } else {
                            str6 = str2;
                        }
                        if (i16 != 0) {
                            jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                        } else {
                            jM3878getUnspecified0d7_KjU2 = j2;
                        }
                        if (i18 != 0) {
                            function1 = null;
                        } else {
                            function1 = function0;
                        }
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i23 != 0) {
                            i29 = Integer.MAX_VALUE;
                        } else {
                            i29 = i;
                        }
                        if (i26 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i28 != 0) {
                            function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                        } else {
                            function3M9127getLambda$666364251$app_release = function3;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                        }
                        colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                        int i36 = (i5 >> 3) & 14;
                        boolean zRememberCardNote2 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i36 | ((i25 >> 3) & 112), 4);
                        composerStartRestartGroup.startReplaceGroup(-2033968326);
                        if (color2 != null) {
                            imageVectorRememberCardIcon = imageVector;
                        } else {
                            imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        String[] strArr2 = new String[2];
                        if (str5 != null) {
                            str8 = null;
                        } else {
                            str8 = null;
                        }
                        strArr2[0] = str8;
                        if (str7 != null) {
                            str9 = null;
                        } else {
                            str9 = null;
                        }
                        strArr2[1] = str9;
                        strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr2), StringUtils.LF, null, null, 0, null, null, 62, null);
                        if (strJoinToString$default.length() == 0) {
                            strJoinToString$default = null;
                        }
                        String str16 = strJoinToString$default;
                        Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                        if (imageVectorRememberCardIcon != null) {
                            f = TextStartWithIcon;
                        } else {
                            f = TextStartPlain;
                        }
                        i30 = i5;
                        Modifier modifierM9162topHairlineEnRY0Kc2 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default2, z2, f, colors.getHair());
                        companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                        if (function1 != null) {
                            companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                        }
                        Modifier modifierM685paddingVpY3zN4$default3 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc2.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                        Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, centerVertically2, composerStartRestartGroup, 54);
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
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(-1306945928);
                        if (imageVectorRememberCardIcon != null) {
                            m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        Modifier modifierM685paddingVpY3zN4$default4 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default4);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                        composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl2.getInserting()) {
                            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        } else {
                            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        TextStyle body2 = MikaType.INSTANCE.getBody();
                        if (jM3878getUnspecified0d7_KjU != 16) {
                            ink = jM3878getUnspecified0d7_KjU;
                        } else {
                            ink = colors.getInk();
                        }
                        int i37 = i25;
                        boolean z5 = z2;
                        modifier3 = modifier2;
                        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function6 = function3M9127getLambda$666364251$app_release;
                        TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body2, composerStartRestartGroup, i36, ((i25 << 6) & 7168) | 1572912, 55290);
                        composer2 = composerStartRestartGroup;
                        composer2.startReplaceGroup(-195810040);
                        str10 = str16;
                        if (str10 != null) {
                            i31 = 2;
                        } else {
                            i31 = 2;
                        }
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(-195806170);
                        str11 = str6;
                        if (str11 != null) {
                            Modifier modifierM687paddingqDBjuR0$default2 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                            TextStyle hint2 = MikaType.INSTANCE.getHint();
                            if (jM3878getUnspecified0d7_KjU2 != 16) {
                                ink3 = jM3878getUnspecified0d7_KjU2;
                            } else {
                                ink3 = colors.getInk3();
                            }
                            TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default2, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint2, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                        }
                        composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        function6.invoke(rowScopeInstance2, composer2, Integer.valueOf(6 | ((i37 >> 6) & 112)));
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function2 = function1;
                        function4 = function6;
                        str4 = str5;
                        j3 = jM3878getUnspecified0d7_KjU;
                        tileTone3 = tileTone2;
                        color3 = color2;
                        str12 = str6;
                        j4 = jM3878getUnspecified0d7_KjU2;
                        i32 = i29;
                        str13 = str7;
                        z3 = z5;
                    } else {
                        if (i33 != 0) {
                            str5 = null;
                        } else {
                            str5 = str4;
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                        } else {
                            jM3878getUnspecified0d7_KjU = j;
                        }
                        if (i10 != 0) {
                            tileTone2 = TileTone.Neutral;
                        } else {
                            tileTone2 = tileTone;
                        }
                        if (i12 != 0) {
                            color2 = null;
                        } else {
                            color2 = color;
                        }
                        if (i14 != 0) {
                            str6 = null;
                        } else {
                            str6 = str2;
                        }
                        if (i16 != 0) {
                            jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                        } else {
                            jM3878getUnspecified0d7_KjU2 = j2;
                        }
                        if (i18 != 0) {
                            function1 = null;
                        } else {
                            function1 = function0;
                        }
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i23 != 0) {
                            i29 = Integer.MAX_VALUE;
                        } else {
                            i29 = i;
                        }
                        if (i26 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i28 != 0) {
                            function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                        } else {
                            function3M9127getLambda$666364251$app_release = function3;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                        }
                        colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                        int i38 = (i5 >> 3) & 14;
                        boolean zRememberCardNote3 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i38 | ((i25 >> 3) & 112), 4);
                        composerStartRestartGroup.startReplaceGroup(-2033968326);
                        if (color2 != null) {
                            imageVectorRememberCardIcon = imageVector;
                        } else {
                            imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        String[] strArr3 = new String[2];
                        if (str5 != null) {
                            str8 = null;
                        } else {
                            str8 = null;
                        }
                        strArr3[0] = str8;
                        if (str7 != null) {
                            str9 = null;
                        } else {
                            str9 = null;
                        }
                        strArr3[1] = str9;
                        strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr3), StringUtils.LF, null, null, 0, null, null, 62, null);
                        if (strJoinToString$default.length() == 0) {
                            strJoinToString$default = null;
                        }
                        String str17 = strJoinToString$default;
                        Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                        if (imageVectorRememberCardIcon != null) {
                            f = TextStartWithIcon;
                        } else {
                            f = TextStartPlain;
                        }
                        i30 = i5;
                        Modifier modifierM9162topHairlineEnRY0Kc3 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default3, z2, f, colors.getHair());
                        companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                        if (function1 != null) {
                            companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                        }
                        Modifier modifierM685paddingVpY3zN4$default5 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc3.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                        Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_6 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_6, centerVertically3, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default5);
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
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(-1306945928);
                        if (imageVectorRememberCardIcon != null) {
                            m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        Modifier modifierM685paddingVpY3zN4$default6 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default6);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                        composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl2.getInserting()) {
                            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        } else {
                            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                        TextStyle body3 = MikaType.INSTANCE.getBody();
                        if (jM3878getUnspecified0d7_KjU != 16) {
                            ink = jM3878getUnspecified0d7_KjU;
                        } else {
                            ink = colors.getInk();
                        }
                        int i39 = i25;
                        boolean z6 = z2;
                        modifier3 = modifier2;
                        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function7 = function3M9127getLambda$666364251$app_release;
                        TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body3, composerStartRestartGroup, i38, ((i25 << 6) & 7168) | 1572912, 55290);
                        composer2 = composerStartRestartGroup;
                        composer2.startReplaceGroup(-195810040);
                        str10 = str17;
                        if (str10 != null) {
                            i31 = 2;
                        } else {
                            i31 = 2;
                        }
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(-195806170);
                        str11 = str6;
                        if (str11 != null) {
                            Modifier modifierM687paddingqDBjuR0$default3 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                            TextStyle hint3 = MikaType.INSTANCE.getHint();
                            if (jM3878getUnspecified0d7_KjU2 != 16) {
                                ink3 = jM3878getUnspecified0d7_KjU2;
                            } else {
                                ink3 = colors.getInk3();
                            }
                            TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default3, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint3, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                        }
                        composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        function7.invoke(rowScopeInstance3, composer2, Integer.valueOf(6 | ((i39 >> 6) & 112)));
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function2 = function1;
                        function4 = function7;
                        str4 = str5;
                        j3 = jM3878getUnspecified0d7_KjU;
                        tileTone3 = tileTone2;
                        color3 = color2;
                        str12 = str6;
                        j4 = jM3878getUnspecified0d7_KjU2;
                        i32 = i29;
                        str13 = str7;
                        z3 = z6;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final String str18 = str4;
                        final Modifier modifier5 = modifier3;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RowsKt.ListRow_kE_2Emc$lambda$24(imageVector, title, str18, z3, j3, tileTone3, color3, str12, j4, function2, modifier5, i32, str13, function4, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i25 |= 384;
                i28 = i4 & 8192;
                if (i28 != 0) {
                    if ((i3 & 3072) == 0) {
                        i25 |= composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        if (i33 != 0) {
                            str5 = null;
                        } else {
                            str5 = str4;
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                        } else {
                            jM3878getUnspecified0d7_KjU = j;
                        }
                        if (i10 != 0) {
                            tileTone2 = TileTone.Neutral;
                        } else {
                            tileTone2 = tileTone;
                        }
                        if (i12 != 0) {
                            color2 = null;
                        } else {
                            color2 = color;
                        }
                        if (i14 != 0) {
                            str6 = null;
                        } else {
                            str6 = str2;
                        }
                        if (i16 != 0) {
                            jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                        } else {
                            jM3878getUnspecified0d7_KjU2 = j2;
                        }
                        if (i18 != 0) {
                            function1 = null;
                        } else {
                            function1 = function0;
                        }
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i23 != 0) {
                            i29 = Integer.MAX_VALUE;
                        } else {
                            i29 = i;
                        }
                        if (i26 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i28 != 0) {
                            function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                        } else {
                            function3M9127getLambda$666364251$app_release = function3;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                        }
                        colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                        int i310 = (i5 >> 3) & 14;
                        boolean zRememberCardNote4 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i310 | ((i25 >> 3) & 112), 4);
                        composerStartRestartGroup.startReplaceGroup(-2033968326);
                        if (color2 != null) {
                            imageVectorRememberCardIcon = imageVector;
                        } else {
                            imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        String[] strArr4 = new String[2];
                        if (str5 != null) {
                            str8 = null;
                        } else {
                            str8 = null;
                        }
                        strArr4[0] = str8;
                        if (str7 != null) {
                            str9 = null;
                        } else {
                            str9 = null;
                        }
                        strArr4[1] = str9;
                        strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr4), StringUtils.LF, null, null, 0, null, null, 62, null);
                        if (strJoinToString$default.length() == 0) {
                            strJoinToString$default = null;
                        }
                        String str19 = strJoinToString$default;
                        Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                        if (imageVectorRememberCardIcon != null) {
                            f = TextStartWithIcon;
                        } else {
                            f = TextStartPlain;
                        }
                        i30 = i5;
                        Modifier modifierM9162topHairlineEnRY0Kc4 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default4, z2, f, colors.getHair());
                        companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                        if (function1 != null) {
                            companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                        }
                        Modifier modifierM685paddingVpY3zN4$default7 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc4.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                        Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_7 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_7, centerVertically4, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default7);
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
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(-1306945928);
                        if (imageVectorRememberCardIcon != null) {
                            m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        Modifier modifierM685paddingVpY3zN4$default8 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default8);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                        composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl2.getInserting()) {
                            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        } else {
                            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                        TextStyle body4 = MikaType.INSTANCE.getBody();
                        if (jM3878getUnspecified0d7_KjU != 16) {
                            ink = jM3878getUnspecified0d7_KjU;
                        } else {
                            ink = colors.getInk();
                        }
                        int i311 = i25;
                        boolean z7 = z2;
                        modifier3 = modifier2;
                        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function8 = function3M9127getLambda$666364251$app_release;
                        TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body4, composerStartRestartGroup, i310, ((i25 << 6) & 7168) | 1572912, 55290);
                        composer2 = composerStartRestartGroup;
                        composer2.startReplaceGroup(-195810040);
                        str10 = str19;
                        if (str10 != null) {
                            i31 = 2;
                        } else {
                            i31 = 2;
                        }
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(-195806170);
                        str11 = str6;
                        if (str11 != null) {
                            Modifier modifierM687paddingqDBjuR0$default4 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                            TextStyle hint4 = MikaType.INSTANCE.getHint();
                            if (jM3878getUnspecified0d7_KjU2 != 16) {
                                ink3 = jM3878getUnspecified0d7_KjU2;
                            } else {
                                ink3 = colors.getInk3();
                            }
                            TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default4, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint4, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                        }
                        composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        function8.invoke(rowScopeInstance4, composer2, Integer.valueOf(6 | ((i311 >> 6) & 112)));
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function2 = function1;
                        function4 = function8;
                        str4 = str5;
                        j3 = jM3878getUnspecified0d7_KjU;
                        tileTone3 = tileTone2;
                        color3 = color2;
                        str12 = str6;
                        j4 = jM3878getUnspecified0d7_KjU2;
                        i32 = i29;
                        str13 = str7;
                        z3 = z7;
                    } else {
                        if (i33 != 0) {
                            str5 = null;
                        } else {
                            str5 = str4;
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                        } else {
                            jM3878getUnspecified0d7_KjU = j;
                        }
                        if (i10 != 0) {
                            tileTone2 = TileTone.Neutral;
                        } else {
                            tileTone2 = tileTone;
                        }
                        if (i12 != 0) {
                            color2 = null;
                        } else {
                            color2 = color;
                        }
                        if (i14 != 0) {
                            str6 = null;
                        } else {
                            str6 = str2;
                        }
                        if (i16 != 0) {
                            jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                        } else {
                            jM3878getUnspecified0d7_KjU2 = j2;
                        }
                        if (i18 != 0) {
                            function1 = null;
                        } else {
                            function1 = function0;
                        }
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i23 != 0) {
                            i29 = Integer.MAX_VALUE;
                        } else {
                            i29 = i;
                        }
                        if (i26 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i28 != 0) {
                            function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                        } else {
                            function3M9127getLambda$666364251$app_release = function3;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                        }
                        colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                        int i312 = (i5 >> 3) & 14;
                        boolean zRememberCardNote5 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i312 | ((i25 >> 3) & 112), 4);
                        composerStartRestartGroup.startReplaceGroup(-2033968326);
                        if (color2 != null) {
                            imageVectorRememberCardIcon = imageVector;
                        } else {
                            imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        String[] strArr5 = new String[2];
                        if (str5 != null) {
                            str8 = null;
                        } else {
                            str8 = null;
                        }
                        strArr5[0] = str8;
                        if (str7 != null) {
                            str9 = null;
                        } else {
                            str9 = null;
                        }
                        strArr5[1] = str9;
                        strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr5), StringUtils.LF, null, null, 0, null, null, 62, null);
                        if (strJoinToString$default.length() == 0) {
                            strJoinToString$default = null;
                        }
                        String str110 = strJoinToString$default;
                        Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                        if (imageVectorRememberCardIcon != null) {
                            f = TextStartWithIcon;
                        } else {
                            f = TextStartPlain;
                        }
                        i30 = i5;
                        Modifier modifierM9162topHairlineEnRY0Kc5 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default5, z2, f, colors.getHair());
                        companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                        if (function1 != null) {
                            companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                        }
                        Modifier modifierM685paddingVpY3zN4$default9 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc5.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                        Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_8 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_8, centerVertically5, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default9);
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
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(-1306945928);
                        if (imageVectorRememberCardIcon != null) {
                            m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        Modifier modifierM685paddingVpY3zN4$default10 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance5, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default10);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                        composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl2.getInserting()) {
                            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        } else {
                            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                        TextStyle body5 = MikaType.INSTANCE.getBody();
                        if (jM3878getUnspecified0d7_KjU != 16) {
                            ink = jM3878getUnspecified0d7_KjU;
                        } else {
                            ink = colors.getInk();
                        }
                        int i313 = i25;
                        boolean z8 = z2;
                        modifier3 = modifier2;
                        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function9 = function3M9127getLambda$666364251$app_release;
                        TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body5, composerStartRestartGroup, i312, ((i25 << 6) & 7168) | 1572912, 55290);
                        composer2 = composerStartRestartGroup;
                        composer2.startReplaceGroup(-195810040);
                        str10 = str110;
                        if (str10 != null) {
                            i31 = 2;
                        } else {
                            i31 = 2;
                        }
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(-195806170);
                        str11 = str6;
                        if (str11 != null) {
                            Modifier modifierM687paddingqDBjuR0$default5 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                            TextStyle hint5 = MikaType.INSTANCE.getHint();
                            if (jM3878getUnspecified0d7_KjU2 != 16) {
                                ink3 = jM3878getUnspecified0d7_KjU2;
                            } else {
                                ink3 = colors.getInk3();
                            }
                            TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default5, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint5, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                        }
                        composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        function9.invoke(rowScopeInstance5, composer2, Integer.valueOf(6 | ((i313 >> 6) & 112)));
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function2 = function1;
                        function4 = function9;
                        str4 = str5;
                        j3 = jM3878getUnspecified0d7_KjU;
                        tileTone3 = tileTone2;
                        color3 = color2;
                        str12 = str6;
                        j4 = jM3878getUnspecified0d7_KjU2;
                        i32 = i29;
                        str13 = str7;
                        z3 = z8;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final String str111 = str4;
                        final Modifier modifier6 = modifier3;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RowsKt.ListRow_kE_2Emc$lambda$24(imageVector, title, str111, z3, j3, tileTone3, color3, str12, j4, function2, modifier6, i32, str13, function4, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i25 |= 3072;
                if ((i5 & 306783379) == 306783378) {
                    if (i33 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                    } else {
                        jM3878getUnspecified0d7_KjU = j;
                    }
                    if (i10 != 0) {
                        tileTone2 = TileTone.Neutral;
                    } else {
                        tileTone2 = tileTone;
                    }
                    if (i12 != 0) {
                        color2 = null;
                    } else {
                        color2 = color;
                    }
                    if (i14 != 0) {
                        str6 = null;
                    } else {
                        str6 = str2;
                    }
                    if (i16 != 0) {
                        jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                    } else {
                        jM3878getUnspecified0d7_KjU2 = j2;
                    }
                    if (i18 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i23 != 0) {
                        i29 = Integer.MAX_VALUE;
                    } else {
                        i29 = i;
                    }
                    if (i26 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i28 != 0) {
                        function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                    } else {
                        function3M9127getLambda$666364251$app_release = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    int i314 = (i5 >> 3) & 14;
                    boolean zRememberCardNote6 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i314 | ((i25 >> 3) & 112), 4);
                    composerStartRestartGroup.startReplaceGroup(-2033968326);
                    if (color2 != null) {
                        imageVectorRememberCardIcon = imageVector;
                    } else {
                        imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    String[] strArr6 = new String[2];
                    if (str5 != null) {
                        str8 = null;
                    } else {
                        str8 = null;
                    }
                    strArr6[0] = str8;
                    if (str7 != null) {
                        str9 = null;
                    } else {
                        str9 = null;
                    }
                    strArr6[1] = str9;
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr6), StringUtils.LF, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default.length() == 0) {
                        strJoinToString$default = null;
                    }
                    String str112 = strJoinToString$default;
                    Modifier modifierFillMaxWidth$default6 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                    if (imageVectorRememberCardIcon != null) {
                        f = TextStartWithIcon;
                    } else {
                        f = TextStartPlain;
                    }
                    i30 = i5;
                    Modifier modifierM9162topHairlineEnRY0Kc6 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default6, z2, f, colors.getHair());
                    companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                    if (function1 != null) {
                        companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                    }
                    Modifier modifierM685paddingVpY3zN4$default11 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc6.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                    Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_9 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_9, centerVertically6, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default11);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1306945928);
                    if (imageVectorRememberCardIcon != null) {
                        m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierM685paddingVpY3zN4$default12 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance6, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default12);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                    TextStyle body6 = MikaType.INSTANCE.getBody();
                    if (jM3878getUnspecified0d7_KjU != 16) {
                        ink = jM3878getUnspecified0d7_KjU;
                    } else {
                        ink = colors.getInk();
                    }
                    int i315 = i25;
                    boolean z9 = z2;
                    modifier3 = modifier2;
                    Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function10 = function3M9127getLambda$666364251$app_release;
                    TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body6, composerStartRestartGroup, i314, ((i25 << 6) & 7168) | 1572912, 55290);
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(-195810040);
                    str10 = str112;
                    if (str10 != null) {
                        i31 = 2;
                    } else {
                        i31 = 2;
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-195806170);
                    str11 = str6;
                    if (str11 != null) {
                        Modifier modifierM687paddingqDBjuR0$default6 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                        TextStyle hint6 = MikaType.INSTANCE.getHint();
                        if (jM3878getUnspecified0d7_KjU2 != 16) {
                            ink3 = jM3878getUnspecified0d7_KjU2;
                        } else {
                            ink3 = colors.getInk3();
                        }
                        TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default6, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint6, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    function10.invoke(rowScopeInstance6, composer2, Integer.valueOf(6 | ((i315 >> 6) & 112)));
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function2 = function1;
                    function4 = function10;
                    str4 = str5;
                    j3 = jM3878getUnspecified0d7_KjU;
                    tileTone3 = tileTone2;
                    color3 = color2;
                    str12 = str6;
                    j4 = jM3878getUnspecified0d7_KjU2;
                    i32 = i29;
                    str13 = str7;
                    z3 = z9;
                } else {
                    if (i33 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                    } else {
                        jM3878getUnspecified0d7_KjU = j;
                    }
                    if (i10 != 0) {
                        tileTone2 = TileTone.Neutral;
                    } else {
                        tileTone2 = tileTone;
                    }
                    if (i12 != 0) {
                        color2 = null;
                    } else {
                        color2 = color;
                    }
                    if (i14 != 0) {
                        str6 = null;
                    } else {
                        str6 = str2;
                    }
                    if (i16 != 0) {
                        jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                    } else {
                        jM3878getUnspecified0d7_KjU2 = j2;
                    }
                    if (i18 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i23 != 0) {
                        i29 = Integer.MAX_VALUE;
                    } else {
                        i29 = i;
                    }
                    if (i26 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i28 != 0) {
                        function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                    } else {
                        function3M9127getLambda$666364251$app_release = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    int i316 = (i5 >> 3) & 14;
                    boolean zRememberCardNote7 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i316 | ((i25 >> 3) & 112), 4);
                    composerStartRestartGroup.startReplaceGroup(-2033968326);
                    if (color2 != null) {
                        imageVectorRememberCardIcon = imageVector;
                    } else {
                        imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    String[] strArr7 = new String[2];
                    if (str5 != null) {
                        str8 = null;
                    } else {
                        str8 = null;
                    }
                    strArr7[0] = str8;
                    if (str7 != null) {
                        str9 = null;
                    } else {
                        str9 = null;
                    }
                    strArr7[1] = str9;
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr7), StringUtils.LF, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default.length() == 0) {
                        strJoinToString$default = null;
                    }
                    String str113 = strJoinToString$default;
                    Modifier modifierFillMaxWidth$default7 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                    if (imageVectorRememberCardIcon != null) {
                        f = TextStartWithIcon;
                    } else {
                        f = TextStartPlain;
                    }
                    i30 = i5;
                    Modifier modifierM9162topHairlineEnRY0Kc7 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default7, z2, f, colors.getHair());
                    companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                    if (function1 != null) {
                        companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                    }
                    Modifier modifierM685paddingVpY3zN4$default13 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc7.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                    Alignment.Vertical centerVertically7 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_10 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_10, centerVertically7, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default13);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1306945928);
                    if (imageVectorRememberCardIcon != null) {
                        m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierM685paddingVpY3zN4$default14 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance7, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default14);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                    TextStyle body7 = MikaType.INSTANCE.getBody();
                    if (jM3878getUnspecified0d7_KjU != 16) {
                        ink = jM3878getUnspecified0d7_KjU;
                    } else {
                        ink = colors.getInk();
                    }
                    int i317 = i25;
                    boolean z10 = z2;
                    modifier3 = modifier2;
                    Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function11 = function3M9127getLambda$666364251$app_release;
                    TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body7, composerStartRestartGroup, i316, ((i25 << 6) & 7168) | 1572912, 55290);
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(-195810040);
                    str10 = str113;
                    if (str10 != null) {
                        i31 = 2;
                    } else {
                        i31 = 2;
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-195806170);
                    str11 = str6;
                    if (str11 != null) {
                        Modifier modifierM687paddingqDBjuR0$default7 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                        TextStyle hint7 = MikaType.INSTANCE.getHint();
                        if (jM3878getUnspecified0d7_KjU2 != 16) {
                            ink3 = jM3878getUnspecified0d7_KjU2;
                        } else {
                            ink3 = colors.getInk3();
                        }
                        TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default7, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint7, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    function11.invoke(rowScopeInstance7, composer2, Integer.valueOf(6 | ((i317 >> 6) & 112)));
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function2 = function1;
                    function4 = function11;
                    str4 = str5;
                    j3 = jM3878getUnspecified0d7_KjU;
                    tileTone3 = tileTone2;
                    color3 = color2;
                    str12 = str6;
                    j4 = jM3878getUnspecified0d7_KjU2;
                    i32 = i29;
                    str13 = str7;
                    z3 = z10;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final String str114 = str4;
                    final Modifier modifier7 = modifier3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RowsKt.ListRow_kE_2Emc$lambda$24(imageVector, title, str114, z3, j3, tileTone3, color3, str12, j4, function2, modifier7, i32, str13, function4, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 3072;
            i8 = i4 & 16;
            if (i8 != 0) {
                i5 |= CpioConstants.C_ISBLK;
            } else if ((i2 & CpioConstants.C_ISBLK) == 0) {
                if (composerStartRestartGroup.changed(j)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i5 |= i9;
            }
            i10 = i4 & 32;
            if (i10 != 0) {
                i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (tileTone == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = tileTone.ordinal();
                }
                if (composerStartRestartGroup.changed(iOrdinal)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i5 |= i11;
            }
            i12 = i4 & 64;
            if (i12 != 0) {
                i5 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changed(color)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i5 |= i13;
            }
            i14 = i4 & 128;
            if (i14 != 0) {
                i5 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changed(str2)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i5 |= i15;
            }
            i16 = i4 & 256;
            if (i16 != 0) {
                i5 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (composerStartRestartGroup.changed(j2)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i5 |= i17;
            }
            i18 = i4 & 512;
            if (i18 != 0) {
                i5 |= LZMA2Options.DICT_SIZE_MAX;
            } else if ((i2 & LZMA2Options.DICT_SIZE_MAX) == 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i19 = 536870912;
                } else {
                    i19 = 268435456;
                }
                i5 |= i19;
            }
            i20 = i4 & 1024;
            if (i20 != 0) {
                i21 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (composerStartRestartGroup.changed(modifier)) {
                    i22 = 4;
                } else {
                    i22 = 2;
                }
                i21 = i3 | i22;
            } else {
                i21 = i3;
            }
            i23 = i4 & 2048;
            if (i23 != 0) {
                i21 |= 48;
            } else if ((i3 & 48) == 0) {
                if (composerStartRestartGroup.changed(i)) {
                    i24 = 32;
                } else {
                    i24 = 16;
                }
                i21 |= i24;
            }
            i25 = i21;
            i26 = i4 & 4096;
            if (i26 != 0) {
                if ((i3 & 384) == 0) {
                    if (composerStartRestartGroup.changed(str3)) {
                        i27 = 256;
                    } else {
                        i27 = 128;
                    }
                    i25 |= i27;
                }
                i28 = i4 & 8192;
                if (i28 != 0) {
                    if ((i3 & 3072) == 0) {
                        i25 |= composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        if (i33 != 0) {
                            str5 = null;
                        } else {
                            str5 = str4;
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                        } else {
                            jM3878getUnspecified0d7_KjU = j;
                        }
                        if (i10 != 0) {
                            tileTone2 = TileTone.Neutral;
                        } else {
                            tileTone2 = tileTone;
                        }
                        if (i12 != 0) {
                            color2 = null;
                        } else {
                            color2 = color;
                        }
                        if (i14 != 0) {
                            str6 = null;
                        } else {
                            str6 = str2;
                        }
                        if (i16 != 0) {
                            jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                        } else {
                            jM3878getUnspecified0d7_KjU2 = j2;
                        }
                        if (i18 != 0) {
                            function1 = null;
                        } else {
                            function1 = function0;
                        }
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i23 != 0) {
                            i29 = Integer.MAX_VALUE;
                        } else {
                            i29 = i;
                        }
                        if (i26 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i28 != 0) {
                            function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                        } else {
                            function3M9127getLambda$666364251$app_release = function3;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                        }
                        colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                        int i318 = (i5 >> 3) & 14;
                        boolean zRememberCardNote8 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i318 | ((i25 >> 3) & 112), 4);
                        composerStartRestartGroup.startReplaceGroup(-2033968326);
                        if (color2 != null) {
                            imageVectorRememberCardIcon = imageVector;
                        } else {
                            imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        String[] strArr8 = new String[2];
                        if (str5 != null) {
                            str8 = null;
                        } else {
                            str8 = null;
                        }
                        strArr8[0] = str8;
                        if (str7 != null) {
                            str9 = null;
                        } else {
                            str9 = null;
                        }
                        strArr8[1] = str9;
                        strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr8), StringUtils.LF, null, null, 0, null, null, 62, null);
                        if (strJoinToString$default.length() == 0) {
                            strJoinToString$default = null;
                        }
                        String str115 = strJoinToString$default;
                        Modifier modifierFillMaxWidth$default8 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                        if (imageVectorRememberCardIcon != null) {
                            f = TextStartWithIcon;
                        } else {
                            f = TextStartPlain;
                        }
                        i30 = i5;
                        Modifier modifierM9162topHairlineEnRY0Kc8 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default8, z2, f, colors.getHair());
                        companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                        if (function1 != null) {
                            companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                        }
                        Modifier modifierM685paddingVpY3zN4$default15 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc8.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                        Alignment.Vertical centerVertically8 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_11 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy8 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_11, centerVertically8, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap15 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default15);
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
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance8 = RowScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(-1306945928);
                        if (imageVectorRememberCardIcon != null) {
                            m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        Modifier modifierM685paddingVpY3zN4$default16 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance8, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy8 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap16 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default16);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                        composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl2.getInserting()) {
                            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        } else {
                            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
                        TextStyle body8 = MikaType.INSTANCE.getBody();
                        if (jM3878getUnspecified0d7_KjU != 16) {
                            ink = jM3878getUnspecified0d7_KjU;
                        } else {
                            ink = colors.getInk();
                        }
                        int i319 = i25;
                        boolean z11 = z2;
                        modifier3 = modifier2;
                        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function12 = function3M9127getLambda$666364251$app_release;
                        TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body8, composerStartRestartGroup, i318, ((i25 << 6) & 7168) | 1572912, 55290);
                        composer2 = composerStartRestartGroup;
                        composer2.startReplaceGroup(-195810040);
                        str10 = str115;
                        if (str10 != null) {
                            i31 = 2;
                        } else {
                            i31 = 2;
                        }
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(-195806170);
                        str11 = str6;
                        if (str11 != null) {
                            Modifier modifierM687paddingqDBjuR0$default8 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                            TextStyle hint8 = MikaType.INSTANCE.getHint();
                            if (jM3878getUnspecified0d7_KjU2 != 16) {
                                ink3 = jM3878getUnspecified0d7_KjU2;
                            } else {
                                ink3 = colors.getInk3();
                            }
                            TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default8, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint8, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                        }
                        composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        function12.invoke(rowScopeInstance8, composer2, Integer.valueOf(6 | ((i319 >> 6) & 112)));
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function2 = function1;
                        function4 = function12;
                        str4 = str5;
                        j3 = jM3878getUnspecified0d7_KjU;
                        tileTone3 = tileTone2;
                        color3 = color2;
                        str12 = str6;
                        j4 = jM3878getUnspecified0d7_KjU2;
                        i32 = i29;
                        str13 = str7;
                        z3 = z11;
                    } else {
                        if (i33 != 0) {
                            str5 = null;
                        } else {
                            str5 = str4;
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                        } else {
                            jM3878getUnspecified0d7_KjU = j;
                        }
                        if (i10 != 0) {
                            tileTone2 = TileTone.Neutral;
                        } else {
                            tileTone2 = tileTone;
                        }
                        if (i12 != 0) {
                            color2 = null;
                        } else {
                            color2 = color;
                        }
                        if (i14 != 0) {
                            str6 = null;
                        } else {
                            str6 = str2;
                        }
                        if (i16 != 0) {
                            jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                        } else {
                            jM3878getUnspecified0d7_KjU2 = j2;
                        }
                        if (i18 != 0) {
                            function1 = null;
                        } else {
                            function1 = function0;
                        }
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i23 != 0) {
                            i29 = Integer.MAX_VALUE;
                        } else {
                            i29 = i;
                        }
                        if (i26 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i28 != 0) {
                            function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                        } else {
                            function3M9127getLambda$666364251$app_release = function3;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                        }
                        colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                        int i3110 = (i5 >> 3) & 14;
                        boolean zRememberCardNote9 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i3110 | ((i25 >> 3) & 112), 4);
                        composerStartRestartGroup.startReplaceGroup(-2033968326);
                        if (color2 != null) {
                            imageVectorRememberCardIcon = imageVector;
                        } else {
                            imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        String[] strArr9 = new String[2];
                        if (str5 != null) {
                            str8 = null;
                        } else {
                            str8 = null;
                        }
                        strArr9[0] = str8;
                        if (str7 != null) {
                            str9 = null;
                        } else {
                            str9 = null;
                        }
                        strArr9[1] = str9;
                        strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr9), StringUtils.LF, null, null, 0, null, null, 62, null);
                        if (strJoinToString$default.length() == 0) {
                            strJoinToString$default = null;
                        }
                        String str116 = strJoinToString$default;
                        Modifier modifierFillMaxWidth$default9 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                        if (imageVectorRememberCardIcon != null) {
                            f = TextStartWithIcon;
                        } else {
                            f = TextStartPlain;
                        }
                        i30 = i5;
                        Modifier modifierM9162topHairlineEnRY0Kc9 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default9, z2, f, colors.getHair());
                        companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                        if (function1 != null) {
                            companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                        }
                        Modifier modifierM685paddingVpY3zN4$default17 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc9.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                        Alignment.Vertical centerVertically9 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_12 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy9 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_12, centerVertically9, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap17 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier17 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default17);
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
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl.getInserting()) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier17, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance9 = RowScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(-1306945928);
                        if (imageVectorRememberCardIcon != null) {
                            m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        Modifier modifierM685paddingVpY3zN4$default18 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance9, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy9 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap18 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier18 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default18);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                        composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl2.getInserting()) {
                            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        } else {
                            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier18, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance9 = ColumnScopeInstance.INSTANCE;
                        TextStyle body9 = MikaType.INSTANCE.getBody();
                        if (jM3878getUnspecified0d7_KjU != 16) {
                            ink = jM3878getUnspecified0d7_KjU;
                        } else {
                            ink = colors.getInk();
                        }
                        int i3111 = i25;
                        boolean z12 = z2;
                        modifier3 = modifier2;
                        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function13 = function3M9127getLambda$666364251$app_release;
                        TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body9, composerStartRestartGroup, i3110, ((i25 << 6) & 7168) | 1572912, 55290);
                        composer2 = composerStartRestartGroup;
                        composer2.startReplaceGroup(-195810040);
                        str10 = str116;
                        if (str10 != null) {
                            i31 = 2;
                        } else {
                            i31 = 2;
                        }
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(-195806170);
                        str11 = str6;
                        if (str11 != null) {
                            Modifier modifierM687paddingqDBjuR0$default9 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                            TextStyle hint9 = MikaType.INSTANCE.getHint();
                            if (jM3878getUnspecified0d7_KjU2 != 16) {
                                ink3 = jM3878getUnspecified0d7_KjU2;
                            } else {
                                ink3 = colors.getInk3();
                            }
                            TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default9, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint9, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                        }
                        composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        function13.invoke(rowScopeInstance9, composer2, Integer.valueOf(6 | ((i3111 >> 6) & 112)));
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function2 = function1;
                        function4 = function13;
                        str4 = str5;
                        j3 = jM3878getUnspecified0d7_KjU;
                        tileTone3 = tileTone2;
                        color3 = color2;
                        str12 = str6;
                        j4 = jM3878getUnspecified0d7_KjU2;
                        i32 = i29;
                        str13 = str7;
                        z3 = z12;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final String str117 = str4;
                        final Modifier modifier8 = modifier3;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RowsKt.ListRow_kE_2Emc$lambda$24(imageVector, title, str117, z3, j3, tileTone3, color3, str12, j4, function2, modifier8, i32, str13, function4, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i25 |= 3072;
                if ((i5 & 306783379) == 306783378) {
                    if (i33 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                    } else {
                        jM3878getUnspecified0d7_KjU = j;
                    }
                    if (i10 != 0) {
                        tileTone2 = TileTone.Neutral;
                    } else {
                        tileTone2 = tileTone;
                    }
                    if (i12 != 0) {
                        color2 = null;
                    } else {
                        color2 = color;
                    }
                    if (i14 != 0) {
                        str6 = null;
                    } else {
                        str6 = str2;
                    }
                    if (i16 != 0) {
                        jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                    } else {
                        jM3878getUnspecified0d7_KjU2 = j2;
                    }
                    if (i18 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i23 != 0) {
                        i29 = Integer.MAX_VALUE;
                    } else {
                        i29 = i;
                    }
                    if (i26 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i28 != 0) {
                        function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                    } else {
                        function3M9127getLambda$666364251$app_release = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    int i3112 = (i5 >> 3) & 14;
                    boolean zRememberCardNote10 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i3112 | ((i25 >> 3) & 112), 4);
                    composerStartRestartGroup.startReplaceGroup(-2033968326);
                    if (color2 != null) {
                        imageVectorRememberCardIcon = imageVector;
                    } else {
                        imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    String[] strArr10 = new String[2];
                    if (str5 != null) {
                        str8 = null;
                    } else {
                        str8 = null;
                    }
                    strArr10[0] = str8;
                    if (str7 != null) {
                        str9 = null;
                    } else {
                        str9 = null;
                    }
                    strArr10[1] = str9;
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr10), StringUtils.LF, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default.length() == 0) {
                        strJoinToString$default = null;
                    }
                    String str118 = strJoinToString$default;
                    Modifier modifierFillMaxWidth$default10 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                    if (imageVectorRememberCardIcon != null) {
                        f = TextStartWithIcon;
                    } else {
                        f = TextStartPlain;
                    }
                    i30 = i5;
                    Modifier modifierM9162topHairlineEnRY0Kc10 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default10, z2, f, colors.getHair());
                    companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                    if (function1 != null) {
                        companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                    }
                    Modifier modifierM685paddingVpY3zN4$default19 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc10.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                    Alignment.Vertical centerVertically10 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_13 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy10 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_13, centerVertically10, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap19 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier19 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default19);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier19, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance10 = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1306945928);
                    if (imageVectorRememberCardIcon != null) {
                        m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierM685paddingVpY3zN4$default110 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance10, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy10 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default110);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier110, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance10 = ColumnScopeInstance.INSTANCE;
                    TextStyle body10 = MikaType.INSTANCE.getBody();
                    if (jM3878getUnspecified0d7_KjU != 16) {
                        ink = jM3878getUnspecified0d7_KjU;
                    } else {
                        ink = colors.getInk();
                    }
                    int i3113 = i25;
                    boolean z13 = z2;
                    modifier3 = modifier2;
                    Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function14 = function3M9127getLambda$666364251$app_release;
                    TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body10, composerStartRestartGroup, i3112, ((i25 << 6) & 7168) | 1572912, 55290);
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(-195810040);
                    str10 = str118;
                    if (str10 != null) {
                        i31 = 2;
                    } else {
                        i31 = 2;
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-195806170);
                    str11 = str6;
                    if (str11 != null) {
                        Modifier modifierM687paddingqDBjuR0$default10 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                        TextStyle hint10 = MikaType.INSTANCE.getHint();
                        if (jM3878getUnspecified0d7_KjU2 != 16) {
                            ink3 = jM3878getUnspecified0d7_KjU2;
                        } else {
                            ink3 = colors.getInk3();
                        }
                        TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default10, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint10, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    function14.invoke(rowScopeInstance10, composer2, Integer.valueOf(6 | ((i3113 >> 6) & 112)));
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function2 = function1;
                    function4 = function14;
                    str4 = str5;
                    j3 = jM3878getUnspecified0d7_KjU;
                    tileTone3 = tileTone2;
                    color3 = color2;
                    str12 = str6;
                    j4 = jM3878getUnspecified0d7_KjU2;
                    i32 = i29;
                    str13 = str7;
                    z3 = z13;
                } else {
                    if (i33 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                    } else {
                        jM3878getUnspecified0d7_KjU = j;
                    }
                    if (i10 != 0) {
                        tileTone2 = TileTone.Neutral;
                    } else {
                        tileTone2 = tileTone;
                    }
                    if (i12 != 0) {
                        color2 = null;
                    } else {
                        color2 = color;
                    }
                    if (i14 != 0) {
                        str6 = null;
                    } else {
                        str6 = str2;
                    }
                    if (i16 != 0) {
                        jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                    } else {
                        jM3878getUnspecified0d7_KjU2 = j2;
                    }
                    if (i18 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i23 != 0) {
                        i29 = Integer.MAX_VALUE;
                    } else {
                        i29 = i;
                    }
                    if (i26 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i28 != 0) {
                        function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                    } else {
                        function3M9127getLambda$666364251$app_release = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    int i3114 = (i5 >> 3) & 14;
                    boolean zRememberCardNote11 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i3114 | ((i25 >> 3) & 112), 4);
                    composerStartRestartGroup.startReplaceGroup(-2033968326);
                    if (color2 != null) {
                        imageVectorRememberCardIcon = imageVector;
                    } else {
                        imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    String[] strArr11 = new String[2];
                    if (str5 != null) {
                        str8 = null;
                    } else {
                        str8 = null;
                    }
                    strArr11[0] = str8;
                    if (str7 != null) {
                        str9 = null;
                    } else {
                        str9 = null;
                    }
                    strArr11[1] = str9;
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr11), StringUtils.LF, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default.length() == 0) {
                        strJoinToString$default = null;
                    }
                    String str119 = strJoinToString$default;
                    Modifier modifierFillMaxWidth$default11 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                    if (imageVectorRememberCardIcon != null) {
                        f = TextStartWithIcon;
                    } else {
                        f = TextStartPlain;
                    }
                    i30 = i5;
                    Modifier modifierM9162topHairlineEnRY0Kc11 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default11, z2, f, colors.getHair());
                    companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                    if (function1 != null) {
                        companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                    }
                    Modifier modifierM685paddingVpY3zN4$default111 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc11.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                    Alignment.Vertical centerVertically11 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_14 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy11 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_14, centerVertically11, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default111);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier111, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance11 = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1306945928);
                    if (imageVectorRememberCardIcon != null) {
                        m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierM685paddingVpY3zN4$default112 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance11, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy11 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default112);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier112, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance11 = ColumnScopeInstance.INSTANCE;
                    TextStyle body11 = MikaType.INSTANCE.getBody();
                    if (jM3878getUnspecified0d7_KjU != 16) {
                        ink = jM3878getUnspecified0d7_KjU;
                    } else {
                        ink = colors.getInk();
                    }
                    int i3115 = i25;
                    boolean z14 = z2;
                    modifier3 = modifier2;
                    Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function15 = function3M9127getLambda$666364251$app_release;
                    TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body11, composerStartRestartGroup, i3114, ((i25 << 6) & 7168) | 1572912, 55290);
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(-195810040);
                    str10 = str119;
                    if (str10 != null) {
                        i31 = 2;
                    } else {
                        i31 = 2;
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-195806170);
                    str11 = str6;
                    if (str11 != null) {
                        Modifier modifierM687paddingqDBjuR0$default11 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                        TextStyle hint11 = MikaType.INSTANCE.getHint();
                        if (jM3878getUnspecified0d7_KjU2 != 16) {
                            ink3 = jM3878getUnspecified0d7_KjU2;
                        } else {
                            ink3 = colors.getInk3();
                        }
                        TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default11, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint11, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    function15.invoke(rowScopeInstance11, composer2, Integer.valueOf(6 | ((i3115 >> 6) & 112)));
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function2 = function1;
                    function4 = function15;
                    str4 = str5;
                    j3 = jM3878getUnspecified0d7_KjU;
                    tileTone3 = tileTone2;
                    color3 = color2;
                    str12 = str6;
                    j4 = jM3878getUnspecified0d7_KjU2;
                    i32 = i29;
                    str13 = str7;
                    z3 = z14;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final String str1110 = str4;
                    final Modifier modifier9 = modifier3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RowsKt.ListRow_kE_2Emc$lambda$24(imageVector, title, str1110, z3, j3, tileTone3, color3, str12, j4, function2, modifier9, i32, str13, function4, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i25 |= 384;
            i28 = i4 & 8192;
            if (i28 != 0) {
                if ((i3 & 3072) == 0) {
                    i25 |= composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024;
                }
                if ((i5 & 306783379) == 306783378) {
                    if (i33 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                    } else {
                        jM3878getUnspecified0d7_KjU = j;
                    }
                    if (i10 != 0) {
                        tileTone2 = TileTone.Neutral;
                    } else {
                        tileTone2 = tileTone;
                    }
                    if (i12 != 0) {
                        color2 = null;
                    } else {
                        color2 = color;
                    }
                    if (i14 != 0) {
                        str6 = null;
                    } else {
                        str6 = str2;
                    }
                    if (i16 != 0) {
                        jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                    } else {
                        jM3878getUnspecified0d7_KjU2 = j2;
                    }
                    if (i18 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i23 != 0) {
                        i29 = Integer.MAX_VALUE;
                    } else {
                        i29 = i;
                    }
                    if (i26 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i28 != 0) {
                        function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                    } else {
                        function3M9127getLambda$666364251$app_release = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    int i3116 = (i5 >> 3) & 14;
                    boolean zRememberCardNote12 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i3116 | ((i25 >> 3) & 112), 4);
                    composerStartRestartGroup.startReplaceGroup(-2033968326);
                    if (color2 != null) {
                        imageVectorRememberCardIcon = imageVector;
                    } else {
                        imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    String[] strArr12 = new String[2];
                    if (str5 != null) {
                        str8 = null;
                    } else {
                        str8 = null;
                    }
                    strArr12[0] = str8;
                    if (str7 != null) {
                        str9 = null;
                    } else {
                        str9 = null;
                    }
                    strArr12[1] = str9;
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr12), StringUtils.LF, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default.length() == 0) {
                        strJoinToString$default = null;
                    }
                    String str1111 = strJoinToString$default;
                    Modifier modifierFillMaxWidth$default12 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                    if (imageVectorRememberCardIcon != null) {
                        f = TextStartWithIcon;
                    } else {
                        f = TextStartPlain;
                    }
                    i30 = i5;
                    Modifier modifierM9162topHairlineEnRY0Kc12 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default12, z2, f, colors.getHair());
                    companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                    if (function1 != null) {
                        companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                    }
                    Modifier modifierM685paddingVpY3zN4$default113 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc12.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                    Alignment.Vertical centerVertically12 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_15 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy12 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_15, centerVertically12, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default113);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier113, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance12 = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1306945928);
                    if (imageVectorRememberCardIcon != null) {
                        m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierM685paddingVpY3zN4$default114 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance12, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy12 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default114);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier114, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance12 = ColumnScopeInstance.INSTANCE;
                    TextStyle body12 = MikaType.INSTANCE.getBody();
                    if (jM3878getUnspecified0d7_KjU != 16) {
                        ink = jM3878getUnspecified0d7_KjU;
                    } else {
                        ink = colors.getInk();
                    }
                    int i3117 = i25;
                    boolean z15 = z2;
                    modifier3 = modifier2;
                    Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function16 = function3M9127getLambda$666364251$app_release;
                    TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body12, composerStartRestartGroup, i3116, ((i25 << 6) & 7168) | 1572912, 55290);
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(-195810040);
                    str10 = str1111;
                    if (str10 != null) {
                        i31 = 2;
                    } else {
                        i31 = 2;
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-195806170);
                    str11 = str6;
                    if (str11 != null) {
                        Modifier modifierM687paddingqDBjuR0$default12 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                        TextStyle hint12 = MikaType.INSTANCE.getHint();
                        if (jM3878getUnspecified0d7_KjU2 != 16) {
                            ink3 = jM3878getUnspecified0d7_KjU2;
                        } else {
                            ink3 = colors.getInk3();
                        }
                        TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default12, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint12, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    function16.invoke(rowScopeInstance12, composer2, Integer.valueOf(6 | ((i3117 >> 6) & 112)));
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function2 = function1;
                    function4 = function16;
                    str4 = str5;
                    j3 = jM3878getUnspecified0d7_KjU;
                    tileTone3 = tileTone2;
                    color3 = color2;
                    str12 = str6;
                    j4 = jM3878getUnspecified0d7_KjU2;
                    i32 = i29;
                    str13 = str7;
                    z3 = z15;
                } else {
                    if (i33 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                    } else {
                        jM3878getUnspecified0d7_KjU = j;
                    }
                    if (i10 != 0) {
                        tileTone2 = TileTone.Neutral;
                    } else {
                        tileTone2 = tileTone;
                    }
                    if (i12 != 0) {
                        color2 = null;
                    } else {
                        color2 = color;
                    }
                    if (i14 != 0) {
                        str6 = null;
                    } else {
                        str6 = str2;
                    }
                    if (i16 != 0) {
                        jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                    } else {
                        jM3878getUnspecified0d7_KjU2 = j2;
                    }
                    if (i18 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i23 != 0) {
                        i29 = Integer.MAX_VALUE;
                    } else {
                        i29 = i;
                    }
                    if (i26 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i28 != 0) {
                        function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                    } else {
                        function3M9127getLambda$666364251$app_release = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    int i3118 = (i5 >> 3) & 14;
                    boolean zRememberCardNote13 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i3118 | ((i25 >> 3) & 112), 4);
                    composerStartRestartGroup.startReplaceGroup(-2033968326);
                    if (color2 != null) {
                        imageVectorRememberCardIcon = imageVector;
                    } else {
                        imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    String[] strArr13 = new String[2];
                    if (str5 != null) {
                        str8 = null;
                    } else {
                        str8 = null;
                    }
                    strArr13[0] = str8;
                    if (str7 != null) {
                        str9 = null;
                    } else {
                        str9 = null;
                    }
                    strArr13[1] = str9;
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr13), StringUtils.LF, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default.length() == 0) {
                        strJoinToString$default = null;
                    }
                    String str1112 = strJoinToString$default;
                    Modifier modifierFillMaxWidth$default13 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                    if (imageVectorRememberCardIcon != null) {
                        f = TextStartWithIcon;
                    } else {
                        f = TextStartPlain;
                    }
                    i30 = i5;
                    Modifier modifierM9162topHairlineEnRY0Kc13 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default13, z2, f, colors.getHair());
                    companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                    if (function1 != null) {
                        companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                    }
                    Modifier modifierM685paddingVpY3zN4$default115 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc13.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                    Alignment.Vertical centerVertically13 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_16 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy13 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_16, centerVertically13, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default115);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier115, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance13 = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1306945928);
                    if (imageVectorRememberCardIcon != null) {
                        m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierM685paddingVpY3zN4$default116 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance13, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy13 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default116);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier116, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance13 = ColumnScopeInstance.INSTANCE;
                    TextStyle body13 = MikaType.INSTANCE.getBody();
                    if (jM3878getUnspecified0d7_KjU != 16) {
                        ink = jM3878getUnspecified0d7_KjU;
                    } else {
                        ink = colors.getInk();
                    }
                    int i3119 = i25;
                    boolean z16 = z2;
                    modifier3 = modifier2;
                    Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function17 = function3M9127getLambda$666364251$app_release;
                    TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body13, composerStartRestartGroup, i3118, ((i25 << 6) & 7168) | 1572912, 55290);
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(-195810040);
                    str10 = str1112;
                    if (str10 != null) {
                        i31 = 2;
                    } else {
                        i31 = 2;
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-195806170);
                    str11 = str6;
                    if (str11 != null) {
                        Modifier modifierM687paddingqDBjuR0$default13 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                        TextStyle hint13 = MikaType.INSTANCE.getHint();
                        if (jM3878getUnspecified0d7_KjU2 != 16) {
                            ink3 = jM3878getUnspecified0d7_KjU2;
                        } else {
                            ink3 = colors.getInk3();
                        }
                        TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default13, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint13, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    function17.invoke(rowScopeInstance13, composer2, Integer.valueOf(6 | ((i3119 >> 6) & 112)));
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function2 = function1;
                    function4 = function17;
                    str4 = str5;
                    j3 = jM3878getUnspecified0d7_KjU;
                    tileTone3 = tileTone2;
                    color3 = color2;
                    str12 = str6;
                    j4 = jM3878getUnspecified0d7_KjU2;
                    i32 = i29;
                    str13 = str7;
                    z3 = z16;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final String str1113 = str4;
                    final Modifier modifier10 = modifier3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RowsKt.ListRow_kE_2Emc$lambda$24(imageVector, title, str1113, z3, j3, tileTone3, color3, str12, j4, function2, modifier10, i32, str13, function4, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i25 |= 3072;
            if ((i5 & 306783379) == 306783378) {
                if (i33 != 0) {
                    str5 = null;
                } else {
                    str5 = str4;
                }
                if (i6 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (i8 != 0) {
                    jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                } else {
                    jM3878getUnspecified0d7_KjU = j;
                }
                if (i10 != 0) {
                    tileTone2 = TileTone.Neutral;
                } else {
                    tileTone2 = tileTone;
                }
                if (i12 != 0) {
                    color2 = null;
                } else {
                    color2 = color;
                }
                if (i14 != 0) {
                    str6 = null;
                } else {
                    str6 = str2;
                }
                if (i16 != 0) {
                    jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                } else {
                    jM3878getUnspecified0d7_KjU2 = j2;
                }
                if (i18 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (i20 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i23 != 0) {
                    i29 = Integer.MAX_VALUE;
                } else {
                    i29 = i;
                }
                if (i26 != 0) {
                    str7 = null;
                } else {
                    str7 = str3;
                }
                if (i28 != 0) {
                    function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                } else {
                    function3M9127getLambda$666364251$app_release = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                int i31110 = (i5 >> 3) & 14;
                boolean zRememberCardNote14 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i31110 | ((i25 >> 3) & 112), 4);
                composerStartRestartGroup.startReplaceGroup(-2033968326);
                if (color2 != null) {
                    imageVectorRememberCardIcon = imageVector;
                } else {
                    imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                }
                composerStartRestartGroup.endReplaceGroup();
                String[] strArr14 = new String[2];
                if (str5 != null) {
                    str8 = null;
                } else {
                    str8 = null;
                }
                strArr14[0] = str8;
                if (str7 != null) {
                    str9 = null;
                } else {
                    str9 = null;
                }
                strArr14[1] = str9;
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr14), StringUtils.LF, null, null, 0, null, null, 62, null);
                if (strJoinToString$default.length() == 0) {
                    strJoinToString$default = null;
                }
                String str1114 = strJoinToString$default;
                Modifier modifierFillMaxWidth$default14 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                if (imageVectorRememberCardIcon != null) {
                    f = TextStartWithIcon;
                } else {
                    f = TextStartPlain;
                }
                i30 = i5;
                Modifier modifierM9162topHairlineEnRY0Kc14 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default14, z2, f, colors.getHair());
                companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                if (function1 != null) {
                    companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                }
                Modifier modifierM685paddingVpY3zN4$default117 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc14.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                Alignment.Vertical centerVertically14 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_17 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy14 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_17, centerVertically14, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default117);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier117, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance14 = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1306945928);
                if (imageVectorRememberCardIcon != null) {
                    m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM685paddingVpY3zN4$default118 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance14, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy14 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default118);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier118, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance14 = ColumnScopeInstance.INSTANCE;
                TextStyle body14 = MikaType.INSTANCE.getBody();
                if (jM3878getUnspecified0d7_KjU != 16) {
                    ink = jM3878getUnspecified0d7_KjU;
                } else {
                    ink = colors.getInk();
                }
                int i31111 = i25;
                boolean z17 = z2;
                modifier3 = modifier2;
                Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function18 = function3M9127getLambda$666364251$app_release;
                TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body14, composerStartRestartGroup, i31110, ((i25 << 6) & 7168) | 1572912, 55290);
                composer2 = composerStartRestartGroup;
                composer2.startReplaceGroup(-195810040);
                str10 = str1114;
                if (str10 != null) {
                    i31 = 2;
                } else {
                    i31 = 2;
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-195806170);
                str11 = str6;
                if (str11 != null) {
                    Modifier modifierM687paddingqDBjuR0$default14 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                    TextStyle hint14 = MikaType.INSTANCE.getHint();
                    if (jM3878getUnspecified0d7_KjU2 != 16) {
                        ink3 = jM3878getUnspecified0d7_KjU2;
                    } else {
                        ink3 = colors.getInk3();
                    }
                    TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default14, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint14, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                function18.invoke(rowScopeInstance14, composer2, Integer.valueOf(6 | ((i31111 >> 6) & 112)));
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function2 = function1;
                function4 = function18;
                str4 = str5;
                j3 = jM3878getUnspecified0d7_KjU;
                tileTone3 = tileTone2;
                color3 = color2;
                str12 = str6;
                j4 = jM3878getUnspecified0d7_KjU2;
                i32 = i29;
                str13 = str7;
                z3 = z17;
            } else {
                if (i33 != 0) {
                    str5 = null;
                } else {
                    str5 = str4;
                }
                if (i6 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (i8 != 0) {
                    jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                } else {
                    jM3878getUnspecified0d7_KjU = j;
                }
                if (i10 != 0) {
                    tileTone2 = TileTone.Neutral;
                } else {
                    tileTone2 = tileTone;
                }
                if (i12 != 0) {
                    color2 = null;
                } else {
                    color2 = color;
                }
                if (i14 != 0) {
                    str6 = null;
                } else {
                    str6 = str2;
                }
                if (i16 != 0) {
                    jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                } else {
                    jM3878getUnspecified0d7_KjU2 = j2;
                }
                if (i18 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (i20 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i23 != 0) {
                    i29 = Integer.MAX_VALUE;
                } else {
                    i29 = i;
                }
                if (i26 != 0) {
                    str7 = null;
                } else {
                    str7 = str3;
                }
                if (i28 != 0) {
                    function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                } else {
                    function3M9127getLambda$666364251$app_release = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                int i31112 = (i5 >> 3) & 14;
                boolean zRememberCardNote15 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i31112 | ((i25 >> 3) & 112), 4);
                composerStartRestartGroup.startReplaceGroup(-2033968326);
                if (color2 != null) {
                    imageVectorRememberCardIcon = imageVector;
                } else {
                    imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                }
                composerStartRestartGroup.endReplaceGroup();
                String[] strArr15 = new String[2];
                if (str5 != null) {
                    str8 = null;
                } else {
                    str8 = null;
                }
                strArr15[0] = str8;
                if (str7 != null) {
                    str9 = null;
                } else {
                    str9 = null;
                }
                strArr15[1] = str9;
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr15), StringUtils.LF, null, null, 0, null, null, 62, null);
                if (strJoinToString$default.length() == 0) {
                    strJoinToString$default = null;
                }
                String str1115 = strJoinToString$default;
                Modifier modifierFillMaxWidth$default15 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                if (imageVectorRememberCardIcon != null) {
                    f = TextStartWithIcon;
                } else {
                    f = TextStartPlain;
                }
                i30 = i5;
                Modifier modifierM9162topHairlineEnRY0Kc15 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default15, z2, f, colors.getHair());
                companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                if (function1 != null) {
                    companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                }
                Modifier modifierM685paddingVpY3zN4$default119 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc15.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                Alignment.Vertical centerVertically15 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_18 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy15 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_18, centerVertically15, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default119);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier119, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance15 = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1306945928);
                if (imageVectorRememberCardIcon != null) {
                    m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM685paddingVpY3zN4$default1110 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance15, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy15 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap1110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default1110);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap1110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier1110, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance15 = ColumnScopeInstance.INSTANCE;
                TextStyle body15 = MikaType.INSTANCE.getBody();
                if (jM3878getUnspecified0d7_KjU != 16) {
                    ink = jM3878getUnspecified0d7_KjU;
                } else {
                    ink = colors.getInk();
                }
                int i31113 = i25;
                boolean z18 = z2;
                modifier3 = modifier2;
                Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function19 = function3M9127getLambda$666364251$app_release;
                TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body15, composerStartRestartGroup, i31112, ((i25 << 6) & 7168) | 1572912, 55290);
                composer2 = composerStartRestartGroup;
                composer2.startReplaceGroup(-195810040);
                str10 = str1115;
                if (str10 != null) {
                    i31 = 2;
                } else {
                    i31 = 2;
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-195806170);
                str11 = str6;
                if (str11 != null) {
                    Modifier modifierM687paddingqDBjuR0$default15 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                    TextStyle hint15 = MikaType.INSTANCE.getHint();
                    if (jM3878getUnspecified0d7_KjU2 != 16) {
                        ink3 = jM3878getUnspecified0d7_KjU2;
                    } else {
                        ink3 = colors.getInk3();
                    }
                    TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default15, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint15, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                function19.invoke(rowScopeInstance15, composer2, Integer.valueOf(6 | ((i31113 >> 6) & 112)));
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function2 = function1;
                function4 = function19;
                str4 = str5;
                j3 = jM3878getUnspecified0d7_KjU;
                tileTone3 = tileTone2;
                color3 = color2;
                str12 = str6;
                j4 = jM3878getUnspecified0d7_KjU2;
                i32 = i29;
                str13 = str7;
                z3 = z18;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final String str1116 = str4;
                final Modifier modifier11 = modifier3;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RowsKt.ListRow_kE_2Emc$lambda$24(imageVector, title, str1116, z3, j3, tileTone3, color3, str12, j4, function2, modifier11, i32, str13, function4, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 384;
        str4 = str;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i2 & 3072) == 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            i8 = i4 & 16;
            if (i8 != 0) {
                i5 |= CpioConstants.C_ISBLK;
            } else if ((i2 & CpioConstants.C_ISBLK) == 0) {
                if (composerStartRestartGroup.changed(j)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i5 |= i9;
            }
            i10 = i4 & 32;
            if (i10 != 0) {
                i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (tileTone == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = tileTone.ordinal();
                }
                if (composerStartRestartGroup.changed(iOrdinal)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i5 |= i11;
            }
            i12 = i4 & 64;
            if (i12 != 0) {
                i5 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changed(color)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i5 |= i13;
            }
            i14 = i4 & 128;
            if (i14 != 0) {
                i5 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changed(str2)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i5 |= i15;
            }
            i16 = i4 & 256;
            if (i16 != 0) {
                i5 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (composerStartRestartGroup.changed(j2)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i5 |= i17;
            }
            i18 = i4 & 512;
            if (i18 != 0) {
                i5 |= LZMA2Options.DICT_SIZE_MAX;
            } else if ((i2 & LZMA2Options.DICT_SIZE_MAX) == 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i19 = 536870912;
                } else {
                    i19 = 268435456;
                }
                i5 |= i19;
            }
            i20 = i4 & 1024;
            if (i20 != 0) {
                i21 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (composerStartRestartGroup.changed(modifier)) {
                    i22 = 4;
                } else {
                    i22 = 2;
                }
                i21 = i3 | i22;
            } else {
                i21 = i3;
            }
            i23 = i4 & 2048;
            if (i23 != 0) {
                i21 |= 48;
            } else if ((i3 & 48) == 0) {
                if (composerStartRestartGroup.changed(i)) {
                    i24 = 32;
                } else {
                    i24 = 16;
                }
                i21 |= i24;
            }
            i25 = i21;
            i26 = i4 & 4096;
            if (i26 != 0) {
                if ((i3 & 384) == 0) {
                    if (composerStartRestartGroup.changed(str3)) {
                        i27 = 256;
                    } else {
                        i27 = 128;
                    }
                    i25 |= i27;
                }
                i28 = i4 & 8192;
                if (i28 != 0) {
                    if ((i3 & 3072) == 0) {
                        i25 |= composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        if (i33 != 0) {
                            str5 = null;
                        } else {
                            str5 = str4;
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                        } else {
                            jM3878getUnspecified0d7_KjU = j;
                        }
                        if (i10 != 0) {
                            tileTone2 = TileTone.Neutral;
                        } else {
                            tileTone2 = tileTone;
                        }
                        if (i12 != 0) {
                            color2 = null;
                        } else {
                            color2 = color;
                        }
                        if (i14 != 0) {
                            str6 = null;
                        } else {
                            str6 = str2;
                        }
                        if (i16 != 0) {
                            jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                        } else {
                            jM3878getUnspecified0d7_KjU2 = j2;
                        }
                        if (i18 != 0) {
                            function1 = null;
                        } else {
                            function1 = function0;
                        }
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i23 != 0) {
                            i29 = Integer.MAX_VALUE;
                        } else {
                            i29 = i;
                        }
                        if (i26 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i28 != 0) {
                            function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                        } else {
                            function3M9127getLambda$666364251$app_release = function3;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                        }
                        colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                        int i31114 = (i5 >> 3) & 14;
                        boolean zRememberCardNote16 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i31114 | ((i25 >> 3) & 112), 4);
                        composerStartRestartGroup.startReplaceGroup(-2033968326);
                        if (color2 != null) {
                            imageVectorRememberCardIcon = imageVector;
                        } else {
                            imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        String[] strArr16 = new String[2];
                        if (str5 != null) {
                            str8 = null;
                        } else {
                            str8 = null;
                        }
                        strArr16[0] = str8;
                        if (str7 != null) {
                            str9 = null;
                        } else {
                            str9 = null;
                        }
                        strArr16[1] = str9;
                        strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr16), StringUtils.LF, null, null, 0, null, null, 62, null);
                        if (strJoinToString$default.length() == 0) {
                            strJoinToString$default = null;
                        }
                        String str1117 = strJoinToString$default;
                        Modifier modifierFillMaxWidth$default16 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                        if (imageVectorRememberCardIcon != null) {
                            f = TextStartWithIcon;
                        } else {
                            f = TextStartPlain;
                        }
                        i30 = i5;
                        Modifier modifierM9162topHairlineEnRY0Kc16 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default16, z2, f, colors.getHair());
                        companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                        if (function1 != null) {
                            companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                        }
                        Modifier modifierM685paddingVpY3zN4$default1111 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc16.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                        Alignment.Vertical centerVertically16 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_19 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy16 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_19, centerVertically16, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap1111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default1111);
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
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap1111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl.getInserting()) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier1111, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance16 = RowScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(-1306945928);
                        if (imageVectorRememberCardIcon != null) {
                            m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        Modifier modifierM685paddingVpY3zN4$default1112 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance16, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy16 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap1112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default1112);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                        composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap1112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl2.getInserting()) {
                            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        } else {
                            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier1112, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance16 = ColumnScopeInstance.INSTANCE;
                        TextStyle body16 = MikaType.INSTANCE.getBody();
                        if (jM3878getUnspecified0d7_KjU != 16) {
                            ink = jM3878getUnspecified0d7_KjU;
                        } else {
                            ink = colors.getInk();
                        }
                        int i31115 = i25;
                        boolean z19 = z2;
                        modifier3 = modifier2;
                        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function110 = function3M9127getLambda$666364251$app_release;
                        TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body16, composerStartRestartGroup, i31114, ((i25 << 6) & 7168) | 1572912, 55290);
                        composer2 = composerStartRestartGroup;
                        composer2.startReplaceGroup(-195810040);
                        str10 = str1117;
                        if (str10 != null) {
                            i31 = 2;
                        } else {
                            i31 = 2;
                        }
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(-195806170);
                        str11 = str6;
                        if (str11 != null) {
                            Modifier modifierM687paddingqDBjuR0$default16 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                            TextStyle hint16 = MikaType.INSTANCE.getHint();
                            if (jM3878getUnspecified0d7_KjU2 != 16) {
                                ink3 = jM3878getUnspecified0d7_KjU2;
                            } else {
                                ink3 = colors.getInk3();
                            }
                            TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default16, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint16, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                        }
                        composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        function110.invoke(rowScopeInstance16, composer2, Integer.valueOf(6 | ((i31115 >> 6) & 112)));
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function2 = function1;
                        function4 = function110;
                        str4 = str5;
                        j3 = jM3878getUnspecified0d7_KjU;
                        tileTone3 = tileTone2;
                        color3 = color2;
                        str12 = str6;
                        j4 = jM3878getUnspecified0d7_KjU2;
                        i32 = i29;
                        str13 = str7;
                        z3 = z19;
                    } else {
                        if (i33 != 0) {
                            str5 = null;
                        } else {
                            str5 = str4;
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                        } else {
                            jM3878getUnspecified0d7_KjU = j;
                        }
                        if (i10 != 0) {
                            tileTone2 = TileTone.Neutral;
                        } else {
                            tileTone2 = tileTone;
                        }
                        if (i12 != 0) {
                            color2 = null;
                        } else {
                            color2 = color;
                        }
                        if (i14 != 0) {
                            str6 = null;
                        } else {
                            str6 = str2;
                        }
                        if (i16 != 0) {
                            jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                        } else {
                            jM3878getUnspecified0d7_KjU2 = j2;
                        }
                        if (i18 != 0) {
                            function1 = null;
                        } else {
                            function1 = function0;
                        }
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i23 != 0) {
                            i29 = Integer.MAX_VALUE;
                        } else {
                            i29 = i;
                        }
                        if (i26 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i28 != 0) {
                            function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                        } else {
                            function3M9127getLambda$666364251$app_release = function3;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                        }
                        colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                        int i31116 = (i5 >> 3) & 14;
                        boolean zRememberCardNote17 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i31116 | ((i25 >> 3) & 112), 4);
                        composerStartRestartGroup.startReplaceGroup(-2033968326);
                        if (color2 != null) {
                            imageVectorRememberCardIcon = imageVector;
                        } else {
                            imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        String[] strArr17 = new String[2];
                        if (str5 != null) {
                            str8 = null;
                        } else {
                            str8 = null;
                        }
                        strArr17[0] = str8;
                        if (str7 != null) {
                            str9 = null;
                        } else {
                            str9 = null;
                        }
                        strArr17[1] = str9;
                        strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr17), StringUtils.LF, null, null, 0, null, null, 62, null);
                        if (strJoinToString$default.length() == 0) {
                            strJoinToString$default = null;
                        }
                        String str1118 = strJoinToString$default;
                        Modifier modifierFillMaxWidth$default17 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                        if (imageVectorRememberCardIcon != null) {
                            f = TextStartWithIcon;
                        } else {
                            f = TextStartPlain;
                        }
                        i30 = i5;
                        Modifier modifierM9162topHairlineEnRY0Kc17 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default17, z2, f, colors.getHair());
                        companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                        if (function1 != null) {
                            companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                        }
                        Modifier modifierM685paddingVpY3zN4$default1113 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc17.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                        Alignment.Vertical centerVertically17 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_110 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy17 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_110, centerVertically17, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap1113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default1113);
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
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap1113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl.getInserting()) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier1113, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance17 = RowScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(-1306945928);
                        if (imageVectorRememberCardIcon != null) {
                            m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        Modifier modifierM685paddingVpY3zN4$default1114 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance17, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy17 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap1114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default1114);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                        composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap1114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl2.getInserting()) {
                            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        } else {
                            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier1114, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance17 = ColumnScopeInstance.INSTANCE;
                        TextStyle body17 = MikaType.INSTANCE.getBody();
                        if (jM3878getUnspecified0d7_KjU != 16) {
                            ink = jM3878getUnspecified0d7_KjU;
                        } else {
                            ink = colors.getInk();
                        }
                        int i31117 = i25;
                        boolean z110 = z2;
                        modifier3 = modifier2;
                        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function111 = function3M9127getLambda$666364251$app_release;
                        TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body17, composerStartRestartGroup, i31116, ((i25 << 6) & 7168) | 1572912, 55290);
                        composer2 = composerStartRestartGroup;
                        composer2.startReplaceGroup(-195810040);
                        str10 = str1118;
                        if (str10 != null) {
                            i31 = 2;
                        } else {
                            i31 = 2;
                        }
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(-195806170);
                        str11 = str6;
                        if (str11 != null) {
                            Modifier modifierM687paddingqDBjuR0$default17 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                            TextStyle hint17 = MikaType.INSTANCE.getHint();
                            if (jM3878getUnspecified0d7_KjU2 != 16) {
                                ink3 = jM3878getUnspecified0d7_KjU2;
                            } else {
                                ink3 = colors.getInk3();
                            }
                            TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default17, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint17, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                        }
                        composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        function111.invoke(rowScopeInstance17, composer2, Integer.valueOf(6 | ((i31117 >> 6) & 112)));
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function2 = function1;
                        function4 = function111;
                        str4 = str5;
                        j3 = jM3878getUnspecified0d7_KjU;
                        tileTone3 = tileTone2;
                        color3 = color2;
                        str12 = str6;
                        j4 = jM3878getUnspecified0d7_KjU2;
                        i32 = i29;
                        str13 = str7;
                        z3 = z110;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final String str1119 = str4;
                        final Modifier modifier12 = modifier3;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RowsKt.ListRow_kE_2Emc$lambda$24(imageVector, title, str1119, z3, j3, tileTone3, color3, str12, j4, function2, modifier12, i32, str13, function4, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i25 |= 3072;
                if ((i5 & 306783379) == 306783378) {
                    if (i33 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                    } else {
                        jM3878getUnspecified0d7_KjU = j;
                    }
                    if (i10 != 0) {
                        tileTone2 = TileTone.Neutral;
                    } else {
                        tileTone2 = tileTone;
                    }
                    if (i12 != 0) {
                        color2 = null;
                    } else {
                        color2 = color;
                    }
                    if (i14 != 0) {
                        str6 = null;
                    } else {
                        str6 = str2;
                    }
                    if (i16 != 0) {
                        jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                    } else {
                        jM3878getUnspecified0d7_KjU2 = j2;
                    }
                    if (i18 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i23 != 0) {
                        i29 = Integer.MAX_VALUE;
                    } else {
                        i29 = i;
                    }
                    if (i26 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i28 != 0) {
                        function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                    } else {
                        function3M9127getLambda$666364251$app_release = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    int i31118 = (i5 >> 3) & 14;
                    boolean zRememberCardNote18 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i31118 | ((i25 >> 3) & 112), 4);
                    composerStartRestartGroup.startReplaceGroup(-2033968326);
                    if (color2 != null) {
                        imageVectorRememberCardIcon = imageVector;
                    } else {
                        imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    String[] strArr18 = new String[2];
                    if (str5 != null) {
                        str8 = null;
                    } else {
                        str8 = null;
                    }
                    strArr18[0] = str8;
                    if (str7 != null) {
                        str9 = null;
                    } else {
                        str9 = null;
                    }
                    strArr18[1] = str9;
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr18), StringUtils.LF, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default.length() == 0) {
                        strJoinToString$default = null;
                    }
                    String str11110 = strJoinToString$default;
                    Modifier modifierFillMaxWidth$default18 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                    if (imageVectorRememberCardIcon != null) {
                        f = TextStartWithIcon;
                    } else {
                        f = TextStartPlain;
                    }
                    i30 = i5;
                    Modifier modifierM9162topHairlineEnRY0Kc18 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default18, z2, f, colors.getHair());
                    companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                    if (function1 != null) {
                        companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                    }
                    Modifier modifierM685paddingVpY3zN4$default1115 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc18.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                    Alignment.Vertical centerVertically18 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_111 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy18 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_111, centerVertically18, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap1115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default1115);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy18, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap1115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier1115, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance18 = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1306945928);
                    if (imageVectorRememberCardIcon != null) {
                        m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierM685paddingVpY3zN4$default1116 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance18, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy18 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap1116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default1116);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy18, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap1116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier1116, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance18 = ColumnScopeInstance.INSTANCE;
                    TextStyle body18 = MikaType.INSTANCE.getBody();
                    if (jM3878getUnspecified0d7_KjU != 16) {
                        ink = jM3878getUnspecified0d7_KjU;
                    } else {
                        ink = colors.getInk();
                    }
                    int i31119 = i25;
                    boolean z111 = z2;
                    modifier3 = modifier2;
                    Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function112 = function3M9127getLambda$666364251$app_release;
                    TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body18, composerStartRestartGroup, i31118, ((i25 << 6) & 7168) | 1572912, 55290);
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(-195810040);
                    str10 = str11110;
                    if (str10 != null) {
                        i31 = 2;
                    } else {
                        i31 = 2;
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-195806170);
                    str11 = str6;
                    if (str11 != null) {
                        Modifier modifierM687paddingqDBjuR0$default18 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                        TextStyle hint18 = MikaType.INSTANCE.getHint();
                        if (jM3878getUnspecified0d7_KjU2 != 16) {
                            ink3 = jM3878getUnspecified0d7_KjU2;
                        } else {
                            ink3 = colors.getInk3();
                        }
                        TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default18, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint18, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    function112.invoke(rowScopeInstance18, composer2, Integer.valueOf(6 | ((i31119 >> 6) & 112)));
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function2 = function1;
                    function4 = function112;
                    str4 = str5;
                    j3 = jM3878getUnspecified0d7_KjU;
                    tileTone3 = tileTone2;
                    color3 = color2;
                    str12 = str6;
                    j4 = jM3878getUnspecified0d7_KjU2;
                    i32 = i29;
                    str13 = str7;
                    z3 = z111;
                } else {
                    if (i33 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                    } else {
                        jM3878getUnspecified0d7_KjU = j;
                    }
                    if (i10 != 0) {
                        tileTone2 = TileTone.Neutral;
                    } else {
                        tileTone2 = tileTone;
                    }
                    if (i12 != 0) {
                        color2 = null;
                    } else {
                        color2 = color;
                    }
                    if (i14 != 0) {
                        str6 = null;
                    } else {
                        str6 = str2;
                    }
                    if (i16 != 0) {
                        jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                    } else {
                        jM3878getUnspecified0d7_KjU2 = j2;
                    }
                    if (i18 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i23 != 0) {
                        i29 = Integer.MAX_VALUE;
                    } else {
                        i29 = i;
                    }
                    if (i26 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i28 != 0) {
                        function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                    } else {
                        function3M9127getLambda$666364251$app_release = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    int i311110 = (i5 >> 3) & 14;
                    boolean zRememberCardNote19 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i311110 | ((i25 >> 3) & 112), 4);
                    composerStartRestartGroup.startReplaceGroup(-2033968326);
                    if (color2 != null) {
                        imageVectorRememberCardIcon = imageVector;
                    } else {
                        imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    String[] strArr19 = new String[2];
                    if (str5 != null) {
                        str8 = null;
                    } else {
                        str8 = null;
                    }
                    strArr19[0] = str8;
                    if (str7 != null) {
                        str9 = null;
                    } else {
                        str9 = null;
                    }
                    strArr19[1] = str9;
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr19), StringUtils.LF, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default.length() == 0) {
                        strJoinToString$default = null;
                    }
                    String str11111 = strJoinToString$default;
                    Modifier modifierFillMaxWidth$default19 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                    if (imageVectorRememberCardIcon != null) {
                        f = TextStartWithIcon;
                    } else {
                        f = TextStartPlain;
                    }
                    i30 = i5;
                    Modifier modifierM9162topHairlineEnRY0Kc19 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default19, z2, f, colors.getHair());
                    companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                    if (function1 != null) {
                        companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                    }
                    Modifier modifierM685paddingVpY3zN4$default1117 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc19.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                    Alignment.Vertical centerVertically19 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_112 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy19 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_112, centerVertically19, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap1117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default1117);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy19, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap1117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier1117, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance19 = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1306945928);
                    if (imageVectorRememberCardIcon != null) {
                        m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierM685paddingVpY3zN4$default1118 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance19, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy19 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap1118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default1118);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy19, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap1118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier1118, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance19 = ColumnScopeInstance.INSTANCE;
                    TextStyle body19 = MikaType.INSTANCE.getBody();
                    if (jM3878getUnspecified0d7_KjU != 16) {
                        ink = jM3878getUnspecified0d7_KjU;
                    } else {
                        ink = colors.getInk();
                    }
                    int i311111 = i25;
                    boolean z112 = z2;
                    modifier3 = modifier2;
                    Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function113 = function3M9127getLambda$666364251$app_release;
                    TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body19, composerStartRestartGroup, i311110, ((i25 << 6) & 7168) | 1572912, 55290);
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(-195810040);
                    str10 = str11111;
                    if (str10 != null) {
                        i31 = 2;
                    } else {
                        i31 = 2;
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-195806170);
                    str11 = str6;
                    if (str11 != null) {
                        Modifier modifierM687paddingqDBjuR0$default19 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                        TextStyle hint19 = MikaType.INSTANCE.getHint();
                        if (jM3878getUnspecified0d7_KjU2 != 16) {
                            ink3 = jM3878getUnspecified0d7_KjU2;
                        } else {
                            ink3 = colors.getInk3();
                        }
                        TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default19, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint19, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    function113.invoke(rowScopeInstance19, composer2, Integer.valueOf(6 | ((i311111 >> 6) & 112)));
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function2 = function1;
                    function4 = function113;
                    str4 = str5;
                    j3 = jM3878getUnspecified0d7_KjU;
                    tileTone3 = tileTone2;
                    color3 = color2;
                    str12 = str6;
                    j4 = jM3878getUnspecified0d7_KjU2;
                    i32 = i29;
                    str13 = str7;
                    z3 = z112;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final String str11112 = str4;
                    final Modifier modifier13 = modifier3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RowsKt.ListRow_kE_2Emc$lambda$24(imageVector, title, str11112, z3, j3, tileTone3, color3, str12, j4, function2, modifier13, i32, str13, function4, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i25 |= 384;
            i28 = i4 & 8192;
            if (i28 != 0) {
                if ((i3 & 3072) == 0) {
                    i25 |= composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024;
                }
                if ((i5 & 306783379) == 306783378) {
                    if (i33 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                    } else {
                        jM3878getUnspecified0d7_KjU = j;
                    }
                    if (i10 != 0) {
                        tileTone2 = TileTone.Neutral;
                    } else {
                        tileTone2 = tileTone;
                    }
                    if (i12 != 0) {
                        color2 = null;
                    } else {
                        color2 = color;
                    }
                    if (i14 != 0) {
                        str6 = null;
                    } else {
                        str6 = str2;
                    }
                    if (i16 != 0) {
                        jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                    } else {
                        jM3878getUnspecified0d7_KjU2 = j2;
                    }
                    if (i18 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i23 != 0) {
                        i29 = Integer.MAX_VALUE;
                    } else {
                        i29 = i;
                    }
                    if (i26 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i28 != 0) {
                        function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                    } else {
                        function3M9127getLambda$666364251$app_release = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    int i311112 = (i5 >> 3) & 14;
                    boolean zRememberCardNote110 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i311112 | ((i25 >> 3) & 112), 4);
                    composerStartRestartGroup.startReplaceGroup(-2033968326);
                    if (color2 != null) {
                        imageVectorRememberCardIcon = imageVector;
                    } else {
                        imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    String[] strArr110 = new String[2];
                    if (str5 != null) {
                        str8 = null;
                    } else {
                        str8 = null;
                    }
                    strArr110[0] = str8;
                    if (str7 != null) {
                        str9 = null;
                    } else {
                        str9 = null;
                    }
                    strArr110[1] = str9;
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr110), StringUtils.LF, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default.length() == 0) {
                        strJoinToString$default = null;
                    }
                    String str11113 = strJoinToString$default;
                    Modifier modifierFillMaxWidth$default110 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                    if (imageVectorRememberCardIcon != null) {
                        f = TextStartWithIcon;
                    } else {
                        f = TextStartPlain;
                    }
                    i30 = i5;
                    Modifier modifierM9162topHairlineEnRY0Kc110 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default110, z2, f, colors.getHair());
                    companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                    if (function1 != null) {
                        companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                    }
                    Modifier modifierM685paddingVpY3zN4$default1119 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc110.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                    Alignment.Vertical centerVertically110 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_113 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy110 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_113, centerVertically110, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap1119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default1119);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap1119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier1119, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance110 = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1306945928);
                    if (imageVectorRememberCardIcon != null) {
                        m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierM685paddingVpY3zN4$default11110 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance110, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy110 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap11110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default11110);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap11110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier11110, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance110 = ColumnScopeInstance.INSTANCE;
                    TextStyle body110 = MikaType.INSTANCE.getBody();
                    if (jM3878getUnspecified0d7_KjU != 16) {
                        ink = jM3878getUnspecified0d7_KjU;
                    } else {
                        ink = colors.getInk();
                    }
                    int i311113 = i25;
                    boolean z113 = z2;
                    modifier3 = modifier2;
                    Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function114 = function3M9127getLambda$666364251$app_release;
                    TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body110, composerStartRestartGroup, i311112, ((i25 << 6) & 7168) | 1572912, 55290);
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(-195810040);
                    str10 = str11113;
                    if (str10 != null) {
                        i31 = 2;
                    } else {
                        i31 = 2;
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-195806170);
                    str11 = str6;
                    if (str11 != null) {
                        Modifier modifierM687paddingqDBjuR0$default110 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                        TextStyle hint110 = MikaType.INSTANCE.getHint();
                        if (jM3878getUnspecified0d7_KjU2 != 16) {
                            ink3 = jM3878getUnspecified0d7_KjU2;
                        } else {
                            ink3 = colors.getInk3();
                        }
                        TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default110, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint110, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    function114.invoke(rowScopeInstance110, composer2, Integer.valueOf(6 | ((i311113 >> 6) & 112)));
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function2 = function1;
                    function4 = function114;
                    str4 = str5;
                    j3 = jM3878getUnspecified0d7_KjU;
                    tileTone3 = tileTone2;
                    color3 = color2;
                    str12 = str6;
                    j4 = jM3878getUnspecified0d7_KjU2;
                    i32 = i29;
                    str13 = str7;
                    z3 = z113;
                } else {
                    if (i33 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                    } else {
                        jM3878getUnspecified0d7_KjU = j;
                    }
                    if (i10 != 0) {
                        tileTone2 = TileTone.Neutral;
                    } else {
                        tileTone2 = tileTone;
                    }
                    if (i12 != 0) {
                        color2 = null;
                    } else {
                        color2 = color;
                    }
                    if (i14 != 0) {
                        str6 = null;
                    } else {
                        str6 = str2;
                    }
                    if (i16 != 0) {
                        jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                    } else {
                        jM3878getUnspecified0d7_KjU2 = j2;
                    }
                    if (i18 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i23 != 0) {
                        i29 = Integer.MAX_VALUE;
                    } else {
                        i29 = i;
                    }
                    if (i26 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i28 != 0) {
                        function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                    } else {
                        function3M9127getLambda$666364251$app_release = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    int i311114 = (i5 >> 3) & 14;
                    boolean zRememberCardNote111 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i311114 | ((i25 >> 3) & 112), 4);
                    composerStartRestartGroup.startReplaceGroup(-2033968326);
                    if (color2 != null) {
                        imageVectorRememberCardIcon = imageVector;
                    } else {
                        imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    String[] strArr111 = new String[2];
                    if (str5 != null) {
                        str8 = null;
                    } else {
                        str8 = null;
                    }
                    strArr111[0] = str8;
                    if (str7 != null) {
                        str9 = null;
                    } else {
                        str9 = null;
                    }
                    strArr111[1] = str9;
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr111), StringUtils.LF, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default.length() == 0) {
                        strJoinToString$default = null;
                    }
                    String str11114 = strJoinToString$default;
                    Modifier modifierFillMaxWidth$default111 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                    if (imageVectorRememberCardIcon != null) {
                        f = TextStartWithIcon;
                    } else {
                        f = TextStartPlain;
                    }
                    i30 = i5;
                    Modifier modifierM9162topHairlineEnRY0Kc111 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default111, z2, f, colors.getHair());
                    companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                    if (function1 != null) {
                        companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                    }
                    Modifier modifierM685paddingVpY3zN4$default11111 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc111.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                    Alignment.Vertical centerVertically111 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_114 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy111 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_114, centerVertically111, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap11111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default11111);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap11111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier11111, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance111 = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1306945928);
                    if (imageVectorRememberCardIcon != null) {
                        m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierM685paddingVpY3zN4$default11112 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance111, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy111 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap11112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default11112);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap11112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier11112, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance111 = ColumnScopeInstance.INSTANCE;
                    TextStyle body111 = MikaType.INSTANCE.getBody();
                    if (jM3878getUnspecified0d7_KjU != 16) {
                        ink = jM3878getUnspecified0d7_KjU;
                    } else {
                        ink = colors.getInk();
                    }
                    int i311115 = i25;
                    boolean z114 = z2;
                    modifier3 = modifier2;
                    Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function115 = function3M9127getLambda$666364251$app_release;
                    TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body111, composerStartRestartGroup, i311114, ((i25 << 6) & 7168) | 1572912, 55290);
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(-195810040);
                    str10 = str11114;
                    if (str10 != null) {
                        i31 = 2;
                    } else {
                        i31 = 2;
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-195806170);
                    str11 = str6;
                    if (str11 != null) {
                        Modifier modifierM687paddingqDBjuR0$default111 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                        TextStyle hint111 = MikaType.INSTANCE.getHint();
                        if (jM3878getUnspecified0d7_KjU2 != 16) {
                            ink3 = jM3878getUnspecified0d7_KjU2;
                        } else {
                            ink3 = colors.getInk3();
                        }
                        TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default111, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint111, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    function115.invoke(rowScopeInstance111, composer2, Integer.valueOf(6 | ((i311115 >> 6) & 112)));
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function2 = function1;
                    function4 = function115;
                    str4 = str5;
                    j3 = jM3878getUnspecified0d7_KjU;
                    tileTone3 = tileTone2;
                    color3 = color2;
                    str12 = str6;
                    j4 = jM3878getUnspecified0d7_KjU2;
                    i32 = i29;
                    str13 = str7;
                    z3 = z114;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final String str11115 = str4;
                    final Modifier modifier14 = modifier3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RowsKt.ListRow_kE_2Emc$lambda$24(imageVector, title, str11115, z3, j3, tileTone3, color3, str12, j4, function2, modifier14, i32, str13, function4, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i25 |= 3072;
            if ((i5 & 306783379) == 306783378) {
                if (i33 != 0) {
                    str5 = null;
                } else {
                    str5 = str4;
                }
                if (i6 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (i8 != 0) {
                    jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                } else {
                    jM3878getUnspecified0d7_KjU = j;
                }
                if (i10 != 0) {
                    tileTone2 = TileTone.Neutral;
                } else {
                    tileTone2 = tileTone;
                }
                if (i12 != 0) {
                    color2 = null;
                } else {
                    color2 = color;
                }
                if (i14 != 0) {
                    str6 = null;
                } else {
                    str6 = str2;
                }
                if (i16 != 0) {
                    jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                } else {
                    jM3878getUnspecified0d7_KjU2 = j2;
                }
                if (i18 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (i20 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i23 != 0) {
                    i29 = Integer.MAX_VALUE;
                } else {
                    i29 = i;
                }
                if (i26 != 0) {
                    str7 = null;
                } else {
                    str7 = str3;
                }
                if (i28 != 0) {
                    function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                } else {
                    function3M9127getLambda$666364251$app_release = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                int i311116 = (i5 >> 3) & 14;
                boolean zRememberCardNote112 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i311116 | ((i25 >> 3) & 112), 4);
                composerStartRestartGroup.startReplaceGroup(-2033968326);
                if (color2 != null) {
                    imageVectorRememberCardIcon = imageVector;
                } else {
                    imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                }
                composerStartRestartGroup.endReplaceGroup();
                String[] strArr112 = new String[2];
                if (str5 != null) {
                    str8 = null;
                } else {
                    str8 = null;
                }
                strArr112[0] = str8;
                if (str7 != null) {
                    str9 = null;
                } else {
                    str9 = null;
                }
                strArr112[1] = str9;
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr112), StringUtils.LF, null, null, 0, null, null, 62, null);
                if (strJoinToString$default.length() == 0) {
                    strJoinToString$default = null;
                }
                String str11116 = strJoinToString$default;
                Modifier modifierFillMaxWidth$default112 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                if (imageVectorRememberCardIcon != null) {
                    f = TextStartWithIcon;
                } else {
                    f = TextStartPlain;
                }
                i30 = i5;
                Modifier modifierM9162topHairlineEnRY0Kc112 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default112, z2, f, colors.getHair());
                companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                if (function1 != null) {
                    companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                }
                Modifier modifierM685paddingVpY3zN4$default11113 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc112.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                Alignment.Vertical centerVertically112 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_115 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy112 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_115, centerVertically112, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap11113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default11113);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap11113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier11113, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance112 = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1306945928);
                if (imageVectorRememberCardIcon != null) {
                    m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM685paddingVpY3zN4$default11114 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance112, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy112 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap11114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default11114);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap11114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier11114, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance112 = ColumnScopeInstance.INSTANCE;
                TextStyle body112 = MikaType.INSTANCE.getBody();
                if (jM3878getUnspecified0d7_KjU != 16) {
                    ink = jM3878getUnspecified0d7_KjU;
                } else {
                    ink = colors.getInk();
                }
                int i311117 = i25;
                boolean z115 = z2;
                modifier3 = modifier2;
                Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function116 = function3M9127getLambda$666364251$app_release;
                TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body112, composerStartRestartGroup, i311116, ((i25 << 6) & 7168) | 1572912, 55290);
                composer2 = composerStartRestartGroup;
                composer2.startReplaceGroup(-195810040);
                str10 = str11116;
                if (str10 != null) {
                    i31 = 2;
                } else {
                    i31 = 2;
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-195806170);
                str11 = str6;
                if (str11 != null) {
                    Modifier modifierM687paddingqDBjuR0$default112 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                    TextStyle hint112 = MikaType.INSTANCE.getHint();
                    if (jM3878getUnspecified0d7_KjU2 != 16) {
                        ink3 = jM3878getUnspecified0d7_KjU2;
                    } else {
                        ink3 = colors.getInk3();
                    }
                    TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default112, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint112, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                function116.invoke(rowScopeInstance112, composer2, Integer.valueOf(6 | ((i311117 >> 6) & 112)));
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function2 = function1;
                function4 = function116;
                str4 = str5;
                j3 = jM3878getUnspecified0d7_KjU;
                tileTone3 = tileTone2;
                color3 = color2;
                str12 = str6;
                j4 = jM3878getUnspecified0d7_KjU2;
                i32 = i29;
                str13 = str7;
                z3 = z115;
            } else {
                if (i33 != 0) {
                    str5 = null;
                } else {
                    str5 = str4;
                }
                if (i6 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (i8 != 0) {
                    jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                } else {
                    jM3878getUnspecified0d7_KjU = j;
                }
                if (i10 != 0) {
                    tileTone2 = TileTone.Neutral;
                } else {
                    tileTone2 = tileTone;
                }
                if (i12 != 0) {
                    color2 = null;
                } else {
                    color2 = color;
                }
                if (i14 != 0) {
                    str6 = null;
                } else {
                    str6 = str2;
                }
                if (i16 != 0) {
                    jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                } else {
                    jM3878getUnspecified0d7_KjU2 = j2;
                }
                if (i18 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (i20 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i23 != 0) {
                    i29 = Integer.MAX_VALUE;
                } else {
                    i29 = i;
                }
                if (i26 != 0) {
                    str7 = null;
                } else {
                    str7 = str3;
                }
                if (i28 != 0) {
                    function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                } else {
                    function3M9127getLambda$666364251$app_release = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                int i311118 = (i5 >> 3) & 14;
                boolean zRememberCardNote113 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i311118 | ((i25 >> 3) & 112), 4);
                composerStartRestartGroup.startReplaceGroup(-2033968326);
                if (color2 != null) {
                    imageVectorRememberCardIcon = imageVector;
                } else {
                    imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                }
                composerStartRestartGroup.endReplaceGroup();
                String[] strArr113 = new String[2];
                if (str5 != null) {
                    str8 = null;
                } else {
                    str8 = null;
                }
                strArr113[0] = str8;
                if (str7 != null) {
                    str9 = null;
                } else {
                    str9 = null;
                }
                strArr113[1] = str9;
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr113), StringUtils.LF, null, null, 0, null, null, 62, null);
                if (strJoinToString$default.length() == 0) {
                    strJoinToString$default = null;
                }
                String str11117 = strJoinToString$default;
                Modifier modifierFillMaxWidth$default113 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                if (imageVectorRememberCardIcon != null) {
                    f = TextStartWithIcon;
                } else {
                    f = TextStartPlain;
                }
                i30 = i5;
                Modifier modifierM9162topHairlineEnRY0Kc113 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default113, z2, f, colors.getHair());
                companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                if (function1 != null) {
                    companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                }
                Modifier modifierM685paddingVpY3zN4$default11115 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc113.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                Alignment.Vertical centerVertically113 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_116 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy113 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_116, centerVertically113, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap11115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default11115);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap11115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier11115, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance113 = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1306945928);
                if (imageVectorRememberCardIcon != null) {
                    m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM685paddingVpY3zN4$default11116 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance113, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy113 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap11116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default11116);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap11116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier11116, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance113 = ColumnScopeInstance.INSTANCE;
                TextStyle body113 = MikaType.INSTANCE.getBody();
                if (jM3878getUnspecified0d7_KjU != 16) {
                    ink = jM3878getUnspecified0d7_KjU;
                } else {
                    ink = colors.getInk();
                }
                int i311119 = i25;
                boolean z116 = z2;
                modifier3 = modifier2;
                Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function117 = function3M9127getLambda$666364251$app_release;
                TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body113, composerStartRestartGroup, i311118, ((i25 << 6) & 7168) | 1572912, 55290);
                composer2 = composerStartRestartGroup;
                composer2.startReplaceGroup(-195810040);
                str10 = str11117;
                if (str10 != null) {
                    i31 = 2;
                } else {
                    i31 = 2;
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-195806170);
                str11 = str6;
                if (str11 != null) {
                    Modifier modifierM687paddingqDBjuR0$default113 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                    TextStyle hint113 = MikaType.INSTANCE.getHint();
                    if (jM3878getUnspecified0d7_KjU2 != 16) {
                        ink3 = jM3878getUnspecified0d7_KjU2;
                    } else {
                        ink3 = colors.getInk3();
                    }
                    TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default113, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint113, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                function117.invoke(rowScopeInstance113, composer2, Integer.valueOf(6 | ((i311119 >> 6) & 112)));
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function2 = function1;
                function4 = function117;
                str4 = str5;
                j3 = jM3878getUnspecified0d7_KjU;
                tileTone3 = tileTone2;
                color3 = color2;
                str12 = str6;
                j4 = jM3878getUnspecified0d7_KjU2;
                i32 = i29;
                str13 = str7;
                z3 = z116;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final String str11118 = str4;
                final Modifier modifier15 = modifier3;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RowsKt.ListRow_kE_2Emc$lambda$24(imageVector, title, str11118, z3, j3, tileTone3, color3, str12, j4, function2, modifier15, i32, str13, function4, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 3072;
        i8 = i4 & 16;
        if (i8 != 0) {
            i5 |= CpioConstants.C_ISBLK;
        } else if ((i2 & CpioConstants.C_ISBLK) == 0) {
            if (composerStartRestartGroup.changed(j)) {
                i9 = 16384;
            } else {
                i9 = 8192;
            }
            i5 |= i9;
        }
        i10 = i4 & 32;
        if (i10 != 0) {
            i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            if (tileTone == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = tileTone.ordinal();
            }
            if (composerStartRestartGroup.changed(iOrdinal)) {
                i11 = 131072;
            } else {
                i11 = 65536;
            }
            i5 |= i11;
        }
        i12 = i4 & 64;
        if (i12 != 0) {
            i5 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            if (composerStartRestartGroup.changed(color)) {
                i13 = 1048576;
            } else {
                i13 = 524288;
            }
            i5 |= i13;
        }
        i14 = i4 & 128;
        if (i14 != 0) {
            i5 |= 12582912;
        } else if ((i2 & 12582912) == 0) {
            if (composerStartRestartGroup.changed(str2)) {
                i15 = 8388608;
            } else {
                i15 = 4194304;
            }
            i5 |= i15;
        }
        i16 = i4 & 256;
        if (i16 != 0) {
            i5 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            if (composerStartRestartGroup.changed(j2)) {
                i17 = 67108864;
            } else {
                i17 = 33554432;
            }
            i5 |= i17;
        }
        i18 = i4 & 512;
        if (i18 != 0) {
            i5 |= LZMA2Options.DICT_SIZE_MAX;
        } else if ((i2 & LZMA2Options.DICT_SIZE_MAX) == 0) {
            if (composerStartRestartGroup.changedInstance(function0)) {
                i19 = 536870912;
            } else {
                i19 = 268435456;
            }
            i5 |= i19;
        }
        i20 = i4 & 1024;
        if (i20 != 0) {
            i21 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            if (composerStartRestartGroup.changed(modifier)) {
                i22 = 4;
            } else {
                i22 = 2;
            }
            i21 = i3 | i22;
        } else {
            i21 = i3;
        }
        i23 = i4 & 2048;
        if (i23 != 0) {
            i21 |= 48;
        } else if ((i3 & 48) == 0) {
            if (composerStartRestartGroup.changed(i)) {
                i24 = 32;
            } else {
                i24 = 16;
            }
            i21 |= i24;
        }
        i25 = i21;
        i26 = i4 & 4096;
        if (i26 != 0) {
            if ((i3 & 384) == 0) {
                if (composerStartRestartGroup.changed(str3)) {
                    i27 = 256;
                } else {
                    i27 = 128;
                }
                i25 |= i27;
            }
            i28 = i4 & 8192;
            if (i28 != 0) {
                if ((i3 & 3072) == 0) {
                    i25 |= composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024;
                }
                if ((i5 & 306783379) == 306783378) {
                    if (i33 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                    } else {
                        jM3878getUnspecified0d7_KjU = j;
                    }
                    if (i10 != 0) {
                        tileTone2 = TileTone.Neutral;
                    } else {
                        tileTone2 = tileTone;
                    }
                    if (i12 != 0) {
                        color2 = null;
                    } else {
                        color2 = color;
                    }
                    if (i14 != 0) {
                        str6 = null;
                    } else {
                        str6 = str2;
                    }
                    if (i16 != 0) {
                        jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                    } else {
                        jM3878getUnspecified0d7_KjU2 = j2;
                    }
                    if (i18 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i23 != 0) {
                        i29 = Integer.MAX_VALUE;
                    } else {
                        i29 = i;
                    }
                    if (i26 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i28 != 0) {
                        function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                    } else {
                        function3M9127getLambda$666364251$app_release = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    int i3111110 = (i5 >> 3) & 14;
                    boolean zRememberCardNote114 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i3111110 | ((i25 >> 3) & 112), 4);
                    composerStartRestartGroup.startReplaceGroup(-2033968326);
                    if (color2 != null) {
                        imageVectorRememberCardIcon = imageVector;
                    } else {
                        imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    String[] strArr114 = new String[2];
                    if (str5 != null) {
                        str8 = null;
                    } else {
                        str8 = null;
                    }
                    strArr114[0] = str8;
                    if (str7 != null) {
                        str9 = null;
                    } else {
                        str9 = null;
                    }
                    strArr114[1] = str9;
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr114), StringUtils.LF, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default.length() == 0) {
                        strJoinToString$default = null;
                    }
                    String str11119 = strJoinToString$default;
                    Modifier modifierFillMaxWidth$default114 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                    if (imageVectorRememberCardIcon != null) {
                        f = TextStartWithIcon;
                    } else {
                        f = TextStartPlain;
                    }
                    i30 = i5;
                    Modifier modifierM9162topHairlineEnRY0Kc114 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default114, z2, f, colors.getHair());
                    companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                    if (function1 != null) {
                        companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                    }
                    Modifier modifierM685paddingVpY3zN4$default11117 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc114.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                    Alignment.Vertical centerVertically114 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_117 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy114 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_117, centerVertically114, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap11117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default11117);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap11117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier11117, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance114 = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1306945928);
                    if (imageVectorRememberCardIcon != null) {
                        m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierM685paddingVpY3zN4$default11118 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance114, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy114 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap11118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default11118);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap11118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier11118, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance114 = ColumnScopeInstance.INSTANCE;
                    TextStyle body114 = MikaType.INSTANCE.getBody();
                    if (jM3878getUnspecified0d7_KjU != 16) {
                        ink = jM3878getUnspecified0d7_KjU;
                    } else {
                        ink = colors.getInk();
                    }
                    int i3111111 = i25;
                    boolean z117 = z2;
                    modifier3 = modifier2;
                    Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function118 = function3M9127getLambda$666364251$app_release;
                    TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body114, composerStartRestartGroup, i3111110, ((i25 << 6) & 7168) | 1572912, 55290);
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(-195810040);
                    str10 = str11119;
                    if (str10 != null) {
                        i31 = 2;
                    } else {
                        i31 = 2;
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-195806170);
                    str11 = str6;
                    if (str11 != null) {
                        Modifier modifierM687paddingqDBjuR0$default114 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                        TextStyle hint114 = MikaType.INSTANCE.getHint();
                        if (jM3878getUnspecified0d7_KjU2 != 16) {
                            ink3 = jM3878getUnspecified0d7_KjU2;
                        } else {
                            ink3 = colors.getInk3();
                        }
                        TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default114, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint114, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    function118.invoke(rowScopeInstance114, composer2, Integer.valueOf(6 | ((i3111111 >> 6) & 112)));
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function2 = function1;
                    function4 = function118;
                    str4 = str5;
                    j3 = jM3878getUnspecified0d7_KjU;
                    tileTone3 = tileTone2;
                    color3 = color2;
                    str12 = str6;
                    j4 = jM3878getUnspecified0d7_KjU2;
                    i32 = i29;
                    str13 = str7;
                    z3 = z117;
                } else {
                    if (i33 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                    } else {
                        jM3878getUnspecified0d7_KjU = j;
                    }
                    if (i10 != 0) {
                        tileTone2 = TileTone.Neutral;
                    } else {
                        tileTone2 = tileTone;
                    }
                    if (i12 != 0) {
                        color2 = null;
                    } else {
                        color2 = color;
                    }
                    if (i14 != 0) {
                        str6 = null;
                    } else {
                        str6 = str2;
                    }
                    if (i16 != 0) {
                        jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                    } else {
                        jM3878getUnspecified0d7_KjU2 = j2;
                    }
                    if (i18 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i23 != 0) {
                        i29 = Integer.MAX_VALUE;
                    } else {
                        i29 = i;
                    }
                    if (i26 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i28 != 0) {
                        function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                    } else {
                        function3M9127getLambda$666364251$app_release = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    int i3111112 = (i5 >> 3) & 14;
                    boolean zRememberCardNote115 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i3111112 | ((i25 >> 3) & 112), 4);
                    composerStartRestartGroup.startReplaceGroup(-2033968326);
                    if (color2 != null) {
                        imageVectorRememberCardIcon = imageVector;
                    } else {
                        imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    String[] strArr115 = new String[2];
                    if (str5 != null) {
                        str8 = null;
                    } else {
                        str8 = null;
                    }
                    strArr115[0] = str8;
                    if (str7 != null) {
                        str9 = null;
                    } else {
                        str9 = null;
                    }
                    strArr115[1] = str9;
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr115), StringUtils.LF, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default.length() == 0) {
                        strJoinToString$default = null;
                    }
                    String str111110 = strJoinToString$default;
                    Modifier modifierFillMaxWidth$default115 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                    if (imageVectorRememberCardIcon != null) {
                        f = TextStartWithIcon;
                    } else {
                        f = TextStartPlain;
                    }
                    i30 = i5;
                    Modifier modifierM9162topHairlineEnRY0Kc115 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default115, z2, f, colors.getHair());
                    companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                    if (function1 != null) {
                        companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                    }
                    Modifier modifierM685paddingVpY3zN4$default11119 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc115.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                    Alignment.Vertical centerVertically115 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_118 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy115 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_118, centerVertically115, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap11119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default11119);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap11119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier11119, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance115 = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1306945928);
                    if (imageVectorRememberCardIcon != null) {
                        m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierM685paddingVpY3zN4$default111110 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance115, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy115 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap111110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default111110);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap111110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier111110, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance115 = ColumnScopeInstance.INSTANCE;
                    TextStyle body115 = MikaType.INSTANCE.getBody();
                    if (jM3878getUnspecified0d7_KjU != 16) {
                        ink = jM3878getUnspecified0d7_KjU;
                    } else {
                        ink = colors.getInk();
                    }
                    int i3111113 = i25;
                    boolean z118 = z2;
                    modifier3 = modifier2;
                    Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function119 = function3M9127getLambda$666364251$app_release;
                    TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body115, composerStartRestartGroup, i3111112, ((i25 << 6) & 7168) | 1572912, 55290);
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(-195810040);
                    str10 = str111110;
                    if (str10 != null) {
                        i31 = 2;
                    } else {
                        i31 = 2;
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-195806170);
                    str11 = str6;
                    if (str11 != null) {
                        Modifier modifierM687paddingqDBjuR0$default115 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                        TextStyle hint115 = MikaType.INSTANCE.getHint();
                        if (jM3878getUnspecified0d7_KjU2 != 16) {
                            ink3 = jM3878getUnspecified0d7_KjU2;
                        } else {
                            ink3 = colors.getInk3();
                        }
                        TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default115, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint115, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    function119.invoke(rowScopeInstance115, composer2, Integer.valueOf(6 | ((i3111113 >> 6) & 112)));
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function2 = function1;
                    function4 = function119;
                    str4 = str5;
                    j3 = jM3878getUnspecified0d7_KjU;
                    tileTone3 = tileTone2;
                    color3 = color2;
                    str12 = str6;
                    j4 = jM3878getUnspecified0d7_KjU2;
                    i32 = i29;
                    str13 = str7;
                    z3 = z118;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final String str111111 = str4;
                    final Modifier modifier16 = modifier3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RowsKt.ListRow_kE_2Emc$lambda$24(imageVector, title, str111111, z3, j3, tileTone3, color3, str12, j4, function2, modifier16, i32, str13, function4, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i25 |= 3072;
            if ((i5 & 306783379) == 306783378) {
                if (i33 != 0) {
                    str5 = null;
                } else {
                    str5 = str4;
                }
                if (i6 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (i8 != 0) {
                    jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                } else {
                    jM3878getUnspecified0d7_KjU = j;
                }
                if (i10 != 0) {
                    tileTone2 = TileTone.Neutral;
                } else {
                    tileTone2 = tileTone;
                }
                if (i12 != 0) {
                    color2 = null;
                } else {
                    color2 = color;
                }
                if (i14 != 0) {
                    str6 = null;
                } else {
                    str6 = str2;
                }
                if (i16 != 0) {
                    jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                } else {
                    jM3878getUnspecified0d7_KjU2 = j2;
                }
                if (i18 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (i20 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i23 != 0) {
                    i29 = Integer.MAX_VALUE;
                } else {
                    i29 = i;
                }
                if (i26 != 0) {
                    str7 = null;
                } else {
                    str7 = str3;
                }
                if (i28 != 0) {
                    function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                } else {
                    function3M9127getLambda$666364251$app_release = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                int i3111114 = (i5 >> 3) & 14;
                boolean zRememberCardNote116 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i3111114 | ((i25 >> 3) & 112), 4);
                composerStartRestartGroup.startReplaceGroup(-2033968326);
                if (color2 != null) {
                    imageVectorRememberCardIcon = imageVector;
                } else {
                    imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                }
                composerStartRestartGroup.endReplaceGroup();
                String[] strArr116 = new String[2];
                if (str5 != null) {
                    str8 = null;
                } else {
                    str8 = null;
                }
                strArr116[0] = str8;
                if (str7 != null) {
                    str9 = null;
                } else {
                    str9 = null;
                }
                strArr116[1] = str9;
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr116), StringUtils.LF, null, null, 0, null, null, 62, null);
                if (strJoinToString$default.length() == 0) {
                    strJoinToString$default = null;
                }
                String str111112 = strJoinToString$default;
                Modifier modifierFillMaxWidth$default116 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                if (imageVectorRememberCardIcon != null) {
                    f = TextStartWithIcon;
                } else {
                    f = TextStartPlain;
                }
                i30 = i5;
                Modifier modifierM9162topHairlineEnRY0Kc116 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default116, z2, f, colors.getHair());
                companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                if (function1 != null) {
                    companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                }
                Modifier modifierM685paddingVpY3zN4$default111111 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc116.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                Alignment.Vertical centerVertically116 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_119 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy116 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_119, centerVertically116, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap111111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default111111);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap111111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier111111, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance116 = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1306945928);
                if (imageVectorRememberCardIcon != null) {
                    m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM685paddingVpY3zN4$default111112 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance116, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy116 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap111112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default111112);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap111112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier111112, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance116 = ColumnScopeInstance.INSTANCE;
                TextStyle body116 = MikaType.INSTANCE.getBody();
                if (jM3878getUnspecified0d7_KjU != 16) {
                    ink = jM3878getUnspecified0d7_KjU;
                } else {
                    ink = colors.getInk();
                }
                int i3111115 = i25;
                boolean z119 = z2;
                modifier3 = modifier2;
                Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function1110 = function3M9127getLambda$666364251$app_release;
                TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body116, composerStartRestartGroup, i3111114, ((i25 << 6) & 7168) | 1572912, 55290);
                composer2 = composerStartRestartGroup;
                composer2.startReplaceGroup(-195810040);
                str10 = str111112;
                if (str10 != null) {
                    i31 = 2;
                } else {
                    i31 = 2;
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-195806170);
                str11 = str6;
                if (str11 != null) {
                    Modifier modifierM687paddingqDBjuR0$default116 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                    TextStyle hint116 = MikaType.INSTANCE.getHint();
                    if (jM3878getUnspecified0d7_KjU2 != 16) {
                        ink3 = jM3878getUnspecified0d7_KjU2;
                    } else {
                        ink3 = colors.getInk3();
                    }
                    TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default116, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint116, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                function1110.invoke(rowScopeInstance116, composer2, Integer.valueOf(6 | ((i3111115 >> 6) & 112)));
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function2 = function1;
                function4 = function1110;
                str4 = str5;
                j3 = jM3878getUnspecified0d7_KjU;
                tileTone3 = tileTone2;
                color3 = color2;
                str12 = str6;
                j4 = jM3878getUnspecified0d7_KjU2;
                i32 = i29;
                str13 = str7;
                z3 = z119;
            } else {
                if (i33 != 0) {
                    str5 = null;
                } else {
                    str5 = str4;
                }
                if (i6 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (i8 != 0) {
                    jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                } else {
                    jM3878getUnspecified0d7_KjU = j;
                }
                if (i10 != 0) {
                    tileTone2 = TileTone.Neutral;
                } else {
                    tileTone2 = tileTone;
                }
                if (i12 != 0) {
                    color2 = null;
                } else {
                    color2 = color;
                }
                if (i14 != 0) {
                    str6 = null;
                } else {
                    str6 = str2;
                }
                if (i16 != 0) {
                    jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                } else {
                    jM3878getUnspecified0d7_KjU2 = j2;
                }
                if (i18 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (i20 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i23 != 0) {
                    i29 = Integer.MAX_VALUE;
                } else {
                    i29 = i;
                }
                if (i26 != 0) {
                    str7 = null;
                } else {
                    str7 = str3;
                }
                if (i28 != 0) {
                    function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                } else {
                    function3M9127getLambda$666364251$app_release = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                int i3111116 = (i5 >> 3) & 14;
                boolean zRememberCardNote117 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i3111116 | ((i25 >> 3) & 112), 4);
                composerStartRestartGroup.startReplaceGroup(-2033968326);
                if (color2 != null) {
                    imageVectorRememberCardIcon = imageVector;
                } else {
                    imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                }
                composerStartRestartGroup.endReplaceGroup();
                String[] strArr117 = new String[2];
                if (str5 != null) {
                    str8 = null;
                } else {
                    str8 = null;
                }
                strArr117[0] = str8;
                if (str7 != null) {
                    str9 = null;
                } else {
                    str9 = null;
                }
                strArr117[1] = str9;
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr117), StringUtils.LF, null, null, 0, null, null, 62, null);
                if (strJoinToString$default.length() == 0) {
                    strJoinToString$default = null;
                }
                String str111113 = strJoinToString$default;
                Modifier modifierFillMaxWidth$default117 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                if (imageVectorRememberCardIcon != null) {
                    f = TextStartWithIcon;
                } else {
                    f = TextStartPlain;
                }
                i30 = i5;
                Modifier modifierM9162topHairlineEnRY0Kc117 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default117, z2, f, colors.getHair());
                companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                if (function1 != null) {
                    companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                }
                Modifier modifierM685paddingVpY3zN4$default111113 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc117.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                Alignment.Vertical centerVertically117 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_1110 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy117 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_1110, centerVertically117, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap111113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default111113);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap111113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier111113, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance117 = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1306945928);
                if (imageVectorRememberCardIcon != null) {
                    m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM685paddingVpY3zN4$default111114 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance117, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy117 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap111114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default111114);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap111114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier111114, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance117 = ColumnScopeInstance.INSTANCE;
                TextStyle body117 = MikaType.INSTANCE.getBody();
                if (jM3878getUnspecified0d7_KjU != 16) {
                    ink = jM3878getUnspecified0d7_KjU;
                } else {
                    ink = colors.getInk();
                }
                int i3111117 = i25;
                boolean z1110 = z2;
                modifier3 = modifier2;
                Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function1111 = function3M9127getLambda$666364251$app_release;
                TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body117, composerStartRestartGroup, i3111116, ((i25 << 6) & 7168) | 1572912, 55290);
                composer2 = composerStartRestartGroup;
                composer2.startReplaceGroup(-195810040);
                str10 = str111113;
                if (str10 != null) {
                    i31 = 2;
                } else {
                    i31 = 2;
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-195806170);
                str11 = str6;
                if (str11 != null) {
                    Modifier modifierM687paddingqDBjuR0$default117 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                    TextStyle hint117 = MikaType.INSTANCE.getHint();
                    if (jM3878getUnspecified0d7_KjU2 != 16) {
                        ink3 = jM3878getUnspecified0d7_KjU2;
                    } else {
                        ink3 = colors.getInk3();
                    }
                    TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default117, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint117, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                function1111.invoke(rowScopeInstance117, composer2, Integer.valueOf(6 | ((i3111117 >> 6) & 112)));
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function2 = function1;
                function4 = function1111;
                str4 = str5;
                j3 = jM3878getUnspecified0d7_KjU;
                tileTone3 = tileTone2;
                color3 = color2;
                str12 = str6;
                j4 = jM3878getUnspecified0d7_KjU2;
                i32 = i29;
                str13 = str7;
                z3 = z1110;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final String str111114 = str4;
                final Modifier modifier17 = modifier3;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RowsKt.ListRow_kE_2Emc$lambda$24(imageVector, title, str111114, z3, j3, tileTone3, color3, str12, j4, function2, modifier17, i32, str13, function4, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i25 |= 384;
        i28 = i4 & 8192;
        if (i28 != 0) {
            if ((i3 & 3072) == 0) {
                i25 |= composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024;
            }
            if ((i5 & 306783379) == 306783378) {
                if (i33 != 0) {
                    str5 = null;
                } else {
                    str5 = str4;
                }
                if (i6 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (i8 != 0) {
                    jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                } else {
                    jM3878getUnspecified0d7_KjU = j;
                }
                if (i10 != 0) {
                    tileTone2 = TileTone.Neutral;
                } else {
                    tileTone2 = tileTone;
                }
                if (i12 != 0) {
                    color2 = null;
                } else {
                    color2 = color;
                }
                if (i14 != 0) {
                    str6 = null;
                } else {
                    str6 = str2;
                }
                if (i16 != 0) {
                    jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                } else {
                    jM3878getUnspecified0d7_KjU2 = j2;
                }
                if (i18 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (i20 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i23 != 0) {
                    i29 = Integer.MAX_VALUE;
                } else {
                    i29 = i;
                }
                if (i26 != 0) {
                    str7 = null;
                } else {
                    str7 = str3;
                }
                if (i28 != 0) {
                    function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                } else {
                    function3M9127getLambda$666364251$app_release = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                int i3111118 = (i5 >> 3) & 14;
                boolean zRememberCardNote118 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i3111118 | ((i25 >> 3) & 112), 4);
                composerStartRestartGroup.startReplaceGroup(-2033968326);
                if (color2 != null) {
                    imageVectorRememberCardIcon = imageVector;
                } else {
                    imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                }
                composerStartRestartGroup.endReplaceGroup();
                String[] strArr118 = new String[2];
                if (str5 != null) {
                    str8 = null;
                } else {
                    str8 = null;
                }
                strArr118[0] = str8;
                if (str7 != null) {
                    str9 = null;
                } else {
                    str9 = null;
                }
                strArr118[1] = str9;
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr118), StringUtils.LF, null, null, 0, null, null, 62, null);
                if (strJoinToString$default.length() == 0) {
                    strJoinToString$default = null;
                }
                String str111115 = strJoinToString$default;
                Modifier modifierFillMaxWidth$default118 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                if (imageVectorRememberCardIcon != null) {
                    f = TextStartWithIcon;
                } else {
                    f = TextStartPlain;
                }
                i30 = i5;
                Modifier modifierM9162topHairlineEnRY0Kc118 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default118, z2, f, colors.getHair());
                companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                if (function1 != null) {
                    companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                }
                Modifier modifierM685paddingVpY3zN4$default111115 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc118.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                Alignment.Vertical centerVertically118 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_1111 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy118 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_1111, centerVertically118, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap111115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default111115);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap111115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier111115, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance118 = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1306945928);
                if (imageVectorRememberCardIcon != null) {
                    m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM685paddingVpY3zN4$default111116 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance118, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy118 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap111116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default111116);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap111116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier111116, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance118 = ColumnScopeInstance.INSTANCE;
                TextStyle body118 = MikaType.INSTANCE.getBody();
                if (jM3878getUnspecified0d7_KjU != 16) {
                    ink = jM3878getUnspecified0d7_KjU;
                } else {
                    ink = colors.getInk();
                }
                int i3111119 = i25;
                boolean z1111 = z2;
                modifier3 = modifier2;
                Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function1112 = function3M9127getLambda$666364251$app_release;
                TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body118, composerStartRestartGroup, i3111118, ((i25 << 6) & 7168) | 1572912, 55290);
                composer2 = composerStartRestartGroup;
                composer2.startReplaceGroup(-195810040);
                str10 = str111115;
                if (str10 != null) {
                    i31 = 2;
                } else {
                    i31 = 2;
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-195806170);
                str11 = str6;
                if (str11 != null) {
                    Modifier modifierM687paddingqDBjuR0$default118 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                    TextStyle hint118 = MikaType.INSTANCE.getHint();
                    if (jM3878getUnspecified0d7_KjU2 != 16) {
                        ink3 = jM3878getUnspecified0d7_KjU2;
                    } else {
                        ink3 = colors.getInk3();
                    }
                    TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default118, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint118, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                function1112.invoke(rowScopeInstance118, composer2, Integer.valueOf(6 | ((i3111119 >> 6) & 112)));
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function2 = function1;
                function4 = function1112;
                str4 = str5;
                j3 = jM3878getUnspecified0d7_KjU;
                tileTone3 = tileTone2;
                color3 = color2;
                str12 = str6;
                j4 = jM3878getUnspecified0d7_KjU2;
                i32 = i29;
                str13 = str7;
                z3 = z1111;
            } else {
                if (i33 != 0) {
                    str5 = null;
                } else {
                    str5 = str4;
                }
                if (i6 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (i8 != 0) {
                    jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                } else {
                    jM3878getUnspecified0d7_KjU = j;
                }
                if (i10 != 0) {
                    tileTone2 = TileTone.Neutral;
                } else {
                    tileTone2 = tileTone;
                }
                if (i12 != 0) {
                    color2 = null;
                } else {
                    color2 = color;
                }
                if (i14 != 0) {
                    str6 = null;
                } else {
                    str6 = str2;
                }
                if (i16 != 0) {
                    jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                } else {
                    jM3878getUnspecified0d7_KjU2 = j2;
                }
                if (i18 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (i20 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i23 != 0) {
                    i29 = Integer.MAX_VALUE;
                } else {
                    i29 = i;
                }
                if (i26 != 0) {
                    str7 = null;
                } else {
                    str7 = str3;
                }
                if (i28 != 0) {
                    function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
                } else {
                    function3M9127getLambda$666364251$app_release = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                int i31111110 = (i5 >> 3) & 14;
                boolean zRememberCardNote119 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i31111110 | ((i25 >> 3) & 112), 4);
                composerStartRestartGroup.startReplaceGroup(-2033968326);
                if (color2 != null) {
                    imageVectorRememberCardIcon = imageVector;
                } else {
                    imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
                }
                composerStartRestartGroup.endReplaceGroup();
                String[] strArr119 = new String[2];
                if (str5 != null) {
                    str8 = null;
                } else {
                    str8 = null;
                }
                strArr119[0] = str8;
                if (str7 != null) {
                    str9 = null;
                } else {
                    str9 = null;
                }
                strArr119[1] = str9;
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr119), StringUtils.LF, null, null, 0, null, null, 62, null);
                if (strJoinToString$default.length() == 0) {
                    strJoinToString$default = null;
                }
                String str111116 = strJoinToString$default;
                Modifier modifierFillMaxWidth$default119 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
                if (imageVectorRememberCardIcon != null) {
                    f = TextStartWithIcon;
                } else {
                    f = TextStartPlain;
                }
                i30 = i5;
                Modifier modifierM9162topHairlineEnRY0Kc119 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default119, z2, f, colors.getHair());
                companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                if (function1 != null) {
                    companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
                }
                Modifier modifierM685paddingVpY3zN4$default111117 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc119.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                Alignment.Vertical centerVertically119 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_1112 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy119 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_1112, centerVertically119, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap111117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default111117);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap111117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier111117, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance119 = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1306945928);
                if (imageVectorRememberCardIcon != null) {
                    m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM685paddingVpY3zN4$default111118 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance119, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy119 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap111118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default111118);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap111118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier111118, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance119 = ColumnScopeInstance.INSTANCE;
                TextStyle body119 = MikaType.INSTANCE.getBody();
                if (jM3878getUnspecified0d7_KjU != 16) {
                    ink = jM3878getUnspecified0d7_KjU;
                } else {
                    ink = colors.getInk();
                }
                int i31111111 = i25;
                boolean z1112 = z2;
                modifier3 = modifier2;
                Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function1113 = function3M9127getLambda$666364251$app_release;
                TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body119, composerStartRestartGroup, i31111110, ((i25 << 6) & 7168) | 1572912, 55290);
                composer2 = composerStartRestartGroup;
                composer2.startReplaceGroup(-195810040);
                str10 = str111116;
                if (str10 != null) {
                    i31 = 2;
                } else {
                    i31 = 2;
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-195806170);
                str11 = str6;
                if (str11 != null) {
                    Modifier modifierM687paddingqDBjuR0$default119 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                    TextStyle hint119 = MikaType.INSTANCE.getHint();
                    if (jM3878getUnspecified0d7_KjU2 != 16) {
                        ink3 = jM3878getUnspecified0d7_KjU2;
                    } else {
                        ink3 = colors.getInk3();
                    }
                    TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default119, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint119, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                function1113.invoke(rowScopeInstance119, composer2, Integer.valueOf(6 | ((i31111111 >> 6) & 112)));
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function2 = function1;
                function4 = function1113;
                str4 = str5;
                j3 = jM3878getUnspecified0d7_KjU;
                tileTone3 = tileTone2;
                color3 = color2;
                str12 = str6;
                j4 = jM3878getUnspecified0d7_KjU2;
                i32 = i29;
                str13 = str7;
                z3 = z1112;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final String str111117 = str4;
                final Modifier modifier18 = modifier3;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RowsKt.ListRow_kE_2Emc$lambda$24(imageVector, title, str111117, z3, j3, tileTone3, color3, str12, j4, function2, modifier18, i32, str13, function4, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i25 |= 3072;
        if ((i5 & 306783379) == 306783378) {
            if (i33 != 0) {
                str5 = null;
            } else {
                str5 = str4;
            }
            if (i6 != 0) {
                z2 = false;
            } else {
                z2 = z;
            }
            if (i8 != 0) {
                jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
            } else {
                jM3878getUnspecified0d7_KjU = j;
            }
            if (i10 != 0) {
                tileTone2 = TileTone.Neutral;
            } else {
                tileTone2 = tileTone;
            }
            if (i12 != 0) {
                color2 = null;
            } else {
                color2 = color;
            }
            if (i14 != 0) {
                str6 = null;
            } else {
                str6 = str2;
            }
            if (i16 != 0) {
                jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
            } else {
                jM3878getUnspecified0d7_KjU2 = j2;
            }
            if (i18 != 0) {
                function1 = null;
            } else {
                function1 = function0;
            }
            if (i20 != 0) {
                modifier2 = Modifier.INSTANCE;
            } else {
                modifier2 = modifier;
            }
            if (i23 != 0) {
                i29 = Integer.MAX_VALUE;
            } else {
                i29 = i;
            }
            if (i26 != 0) {
                str7 = null;
            } else {
                str7 = str3;
            }
            if (i28 != 0) {
                function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
            } else {
                function3M9127getLambda$666364251$app_release = function3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            int i31111112 = (i5 >> 3) & 14;
            boolean zRememberCardNote1110 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i31111112 | ((i25 >> 3) & 112), 4);
            composerStartRestartGroup.startReplaceGroup(-2033968326);
            if (color2 != null) {
                imageVectorRememberCardIcon = imageVector;
            } else {
                imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
            }
            composerStartRestartGroup.endReplaceGroup();
            String[] strArr1110 = new String[2];
            if (str5 != null) {
                str8 = null;
            } else {
                str8 = null;
            }
            strArr1110[0] = str8;
            if (str7 != null) {
                str9 = null;
            } else {
                str9 = null;
            }
            strArr1110[1] = str9;
            strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr1110), StringUtils.LF, null, null, 0, null, null, 62, null);
            if (strJoinToString$default.length() == 0) {
                strJoinToString$default = null;
            }
            String str111118 = strJoinToString$default;
            Modifier modifierFillMaxWidth$default1110 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
            if (imageVectorRememberCardIcon != null) {
                f = TextStartWithIcon;
            } else {
                f = TextStartPlain;
            }
            i30 = i5;
            Modifier modifierM9162topHairlineEnRY0Kc1110 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default1110, z2, f, colors.getHair());
            companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
            if (function1 != null) {
                companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
            }
            Modifier modifierM685paddingVpY3zN4$default111119 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc1110.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
            Alignment.Vertical centerVertically1110 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_1113 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy1110 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_1113, centerVertically1110, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap111119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier111119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default111119);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy1110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap111119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier111119, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance1110 = RowScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-1306945928);
            if (imageVectorRememberCardIcon != null) {
                m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierM685paddingVpY3zN4$default1111110 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance1110, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy1110 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap1111110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier1111110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default1111110);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
            composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy1110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap1111110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl2.getInserting()) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            } else {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier1111110, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance1110 = ColumnScopeInstance.INSTANCE;
            TextStyle body1110 = MikaType.INSTANCE.getBody();
            if (jM3878getUnspecified0d7_KjU != 16) {
                ink = jM3878getUnspecified0d7_KjU;
            } else {
                ink = colors.getInk();
            }
            int i31111113 = i25;
            boolean z1113 = z2;
            modifier3 = modifier2;
            Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function1114 = function3M9127getLambda$666364251$app_release;
            TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body1110, composerStartRestartGroup, i31111112, ((i25 << 6) & 7168) | 1572912, 55290);
            composer2 = composerStartRestartGroup;
            composer2.startReplaceGroup(-195810040);
            str10 = str111118;
            if (str10 != null) {
                i31 = 2;
            } else {
                i31 = 2;
            }
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(-195806170);
            str11 = str6;
            if (str11 != null) {
                Modifier modifierM687paddingqDBjuR0$default1110 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                TextStyle hint1110 = MikaType.INSTANCE.getHint();
                if (jM3878getUnspecified0d7_KjU2 != 16) {
                    ink3 = jM3878getUnspecified0d7_KjU2;
                } else {
                    ink3 = colors.getInk3();
                }
                TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default1110, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint1110, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            function1114.invoke(rowScopeInstance1110, composer2, Integer.valueOf(6 | ((i31111113 >> 6) & 112)));
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function2 = function1;
            function4 = function1114;
            str4 = str5;
            j3 = jM3878getUnspecified0d7_KjU;
            tileTone3 = tileTone2;
            color3 = color2;
            str12 = str6;
            j4 = jM3878getUnspecified0d7_KjU2;
            i32 = i29;
            str13 = str7;
            z3 = z1113;
        } else {
            if (i33 != 0) {
                str5 = null;
            } else {
                str5 = str4;
            }
            if (i6 != 0) {
                z2 = false;
            } else {
                z2 = z;
            }
            if (i8 != 0) {
                jM3878getUnspecified0d7_KjU = Color.INSTANCE.m3878getUnspecified0d7_KjU();
            } else {
                jM3878getUnspecified0d7_KjU = j;
            }
            if (i10 != 0) {
                tileTone2 = TileTone.Neutral;
            } else {
                tileTone2 = tileTone;
            }
            if (i12 != 0) {
                color2 = null;
            } else {
                color2 = color;
            }
            if (i14 != 0) {
                str6 = null;
            } else {
                str6 = str2;
            }
            if (i16 != 0) {
                jM3878getUnspecified0d7_KjU2 = Color.INSTANCE.m3878getUnspecified0d7_KjU();
            } else {
                jM3878getUnspecified0d7_KjU2 = j2;
            }
            if (i18 != 0) {
                function1 = null;
            } else {
                function1 = function0;
            }
            if (i20 != 0) {
                modifier2 = Modifier.INSTANCE;
            } else {
                modifier2 = modifier;
            }
            if (i23 != 0) {
                i29 = Integer.MAX_VALUE;
            } else {
                i29 = i;
            }
            if (i26 != 0) {
                str7 = null;
            } else {
                str7 = str3;
            }
            if (i28 != 0) {
                function3M9127getLambda$666364251$app_release = ComposableSingletons$RowsKt.INSTANCE.m9127getLambda$666364251$app_release();
            } else {
                function3M9127getLambda$666364251$app_release = function3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1758539165, i5, i25, "com.wangzan101.mika.ui.components.ListRow (Rows.kt:164)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            int i31111114 = (i5 >> 3) & 14;
            boolean zRememberCardNote1111 = SurfacesKt.rememberCardNote(title, str7, null, composerStartRestartGroup, i31111114 | ((i25 >> 3) & 112), 4);
            composerStartRestartGroup.startReplaceGroup(-2033968326);
            if (color2 != null) {
                imageVectorRememberCardIcon = imageVector;
            } else {
                imageVectorRememberCardIcon = SurfacesKt.rememberCardIcon(imageVector, composerStartRestartGroup, i5 & 14);
            }
            composerStartRestartGroup.endReplaceGroup();
            String[] strArr1111 = new String[2];
            if (str5 != null) {
                str8 = null;
            } else {
                str8 = null;
            }
            strArr1111[0] = str8;
            if (str7 != null) {
                str9 = null;
            } else {
                str9 = null;
            }
            strArr1111[1] = str9;
            strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr1111), StringUtils.LF, null, null, 0, null, null, 62, null);
            if (strJoinToString$default.length() == 0) {
                strJoinToString$default = null;
            }
            String str111119 = strJoinToString$default;
            Modifier modifierFillMaxWidth$default1111 = SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null);
            if (imageVectorRememberCardIcon != null) {
                f = TextStartWithIcon;
            } else {
                f = TextStartPlain;
            }
            i30 = i5;
            Modifier modifierM9162topHairlineEnRY0Kc1111 = m9162topHairlineEnRY0Kc(modifierFillMaxWidth$default1111, z2, f, colors.getHair());
            companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
            if (function1 != null) {
                companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companionM271clickableXHw0xAI$default, false, null, null, function1, 7, null);
            }
            Modifier modifierM685paddingVpY3zN4$default1111111 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(modifierM9162topHairlineEnRY0Kc1111.then(companionM271clickableXHw0xAI$default), MikaSize.INSTANCE.m9241getRowMinD9Ej5fM(), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
            Alignment.Vertical centerVertically1111 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_1114 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(14));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy1111 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_1114, centerVertically1111, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap1111111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier1111111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default1111111);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy1111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap1111111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier1111111, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance1111 = RowScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-1306945928);
            if (imageVectorRememberCardIcon != null) {
                m9159IconTilegKt5lHk(imageVectorRememberCardIcon, tileTone2, color2, composerStartRestartGroup, (i30 >> 12) & PointerIconCompat.TYPE_TEXT, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierM685paddingVpY3zN4$default1111112 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance1111, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(11), 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy1111 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap1111112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier1111112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default1111112);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
            composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy1111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap1111112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl2.getInserting()) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            } else {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier1111112, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance1111 = ColumnScopeInstance.INSTANCE;
            TextStyle body1111 = MikaType.INSTANCE.getBody();
            if (jM3878getUnspecified0d7_KjU != 16) {
                ink = jM3878getUnspecified0d7_KjU;
            } else {
                ink = colors.getInk();
            }
            int i31111115 = i25;
            boolean z1114 = z2;
            modifier3 = modifier2;
            Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function1115 = function3M9127getLambda$666364251$app_release;
            TextKt.m2375Text4IGK_g(title, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, i29, 0, (Function1<? super TextLayoutResult, Unit>) null, body1111, composerStartRestartGroup, i31111114, ((i25 << 6) & 7168) | 1572912, 55290);
            composer2 = composerStartRestartGroup;
            composer2.startReplaceGroup(-195810040);
            str10 = str111119;
            if (str10 != null) {
                i31 = 2;
            } else {
                i31 = 2;
            }
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(-195806170);
            str11 = str6;
            if (str11 != null) {
                Modifier modifierM687paddingqDBjuR0$default1111 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i31), 0.0f, 0.0f, 13, null);
                TextStyle hint1111 = MikaType.INSTANCE.getHint();
                if (jM3878getUnspecified0d7_KjU2 != 16) {
                    ink3 = jM3878getUnspecified0d7_KjU2;
                } else {
                    ink3 = colors.getInk3();
                }
                TextKt.m2375Text4IGK_g(str6, modifierM687paddingqDBjuR0$default1111, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint1111, composer2, ((i30 >> 21) & 14) | 48, 1572864, 65528);
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            function1115.invoke(rowScopeInstance1111, composer2, Integer.valueOf(6 | ((i31111115 >> 6) & 112)));
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function2 = function1;
            function4 = function1115;
            str4 = str5;
            j3 = jM3878getUnspecified0d7_KjU;
            tileTone3 = tileTone2;
            color3 = color2;
            str12 = str6;
            j4 = jM3878getUnspecified0d7_KjU2;
            i32 = i29;
            str13 = str7;
            z3 = z1114;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str1111110 = str4;
            final Modifier modifier19 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RowsKt.ListRow_kE_2Emc$lambda$24(imageVector, title, str1111110, z3, j3, tileTone3, color3, str12, j4, function2, modifier19, i32, str13, function4, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void RowValue(final String text, ValueTone valueTone, Composer composer, final int i, final int i2) {
        int i3;
        long accent;
        Composer composer2;
        final ValueTone valueTone2;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer composerStartRestartGroup = composer.startRestartGroup(-742719581);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(text) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(valueTone == null ? -1 : valueTone.ordinal()) ? 32 : 16;
        }
        if ((i3 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            ValueTone valueTone3 = i4 != 0 ? ValueTone.Plain : valueTone;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-742719581, i3, -1, "com.wangzan101.mika.ui.components.RowValue (Rows.kt:193)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            TextStyle value = MikaType.INSTANCE.getValue();
            FontWeight medium = valueTone3 == ValueTone.Link ? FontWeight.INSTANCE.getMedium() : FontWeight.INSTANCE.getNormal();
            composerStartRestartGroup.startReplaceGroup(-788937600);
            if (valueTone3 == ValueTone.Plain) {
                accent = colors.getInk3();
            } else if (valueTone3 != ValueTone.Ok) {
                if (valueTone3 == ValueTone.Warn) {
                    accent = colors.getWarn();
                } else if (valueTone3 == ValueTone.Bad) {
                    accent = colors.getBad();
                } else {
                    if (valueTone3 != ValueTone.Link) {
                        throw new NoWhenBranchMatchedException();
                    }
                    accent = colors.getAccent();
                }
            } else {
                ProvidableCompositionLocal<Boolean> localPlainList = SurfacesKt.getLocalPlainList();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localPlainList);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                accent = ((Boolean) objConsume).booleanValue() ? colors.getInk3() : colors.getOk();
            }
            long j = accent;
            composerStartRestartGroup.endReplaceGroup();
            ValueTone valueTone4 = valueTone3;
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(text, (Modifier) null, j, 0L, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, value, composer2, i3 & 14, 1575936, 57306);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            valueTone2 = valueTone4;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            valueTone2 = valueTone;
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RowsKt.RowValue$lambda$25(text, valueTone2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void RowChevron(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1256909425);
        if (i != 0 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1256909425, i, -1, "com.wangzan101.mika.ui.components.RowChevron (Rows.kt:212)");
            }
            ControlsKt.m9137DirectionalIconww6aTOc(MikaIcons.INSTANCE.getChevron(), null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9242getSmallIconD9Ej5fM()), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), composerStartRestartGroup, 438, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RowsKt.RowChevron$lambda$26(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0123  */
    /* JADX WARN: Code duplicated, block: B:102:0x0129  */
    /* JADX WARN: Code duplicated, block: B:103:0x012c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0134  */
    /* JADX WARN: Code duplicated, block: B:109:0x013b  */
    /* JADX WARN: Code duplicated, block: B:111:0x0141  */
    /* JADX WARN: Code duplicated, block: B:113:0x0147  */
    /* JADX WARN: Code duplicated, block: B:114:0x014a  */
    /* JADX WARN: Code duplicated, block: B:116:0x014f  */
    /* JADX WARN: Code duplicated, block: B:119:0x015b  */
    /* JADX WARN: Code duplicated, block: B:125:0x017c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x017e  */
    /* JADX WARN: Code duplicated, block: B:127:0x0181  */
    /* JADX WARN: Code duplicated, block: B:130:0x0186  */
    /* JADX WARN: Code duplicated, block: B:131:0x0188  */
    /* JADX WARN: Code duplicated, block: B:134:0x018d  */
    /* JADX WARN: Code duplicated, block: B:136:0x0190  */
    /* JADX WARN: Code duplicated, block: B:137:0x0199  */
    /* JADX WARN: Code duplicated, block: B:139:0x019d  */
    /* JADX WARN: Code duplicated, block: B:140:0x019f  */
    /* JADX WARN: Code duplicated, block: B:142:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:143:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:145:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:146:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:148:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:149:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:152:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:155:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:158:0x0209  */
    /* JADX WARN: Code duplicated, block: B:161:0x020e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:165:0x021d  */
    /* JADX WARN: Code duplicated, block: B:168:0x0248  */
    /* JADX WARN: Code duplicated, block: B:171:0x02da  */
    /* JADX WARN: Code duplicated, block: B:174:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:175:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:178:0x030f  */
    /* JADX WARN: Code duplicated, block: B:180:0x031d  */
    /* JADX WARN: Code duplicated, block: B:183:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:186:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:187:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:190:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:192:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:195:0x0419  */
    /* JADX WARN: Code duplicated, block: B:196:0x041e  */
    /* JADX WARN: Code duplicated, block: B:199:0x0483  */
    /* JADX WARN: Code duplicated, block: B:205:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:207:0x0545  */
    /* JADX WARN: Code duplicated, block: B:210:0x0551  */
    /* JADX WARN: Code duplicated, block: B:211:0x0555  */
    /* JADX WARN: Code duplicated, block: B:214:0x057a  */
    /* JADX WARN: Code duplicated, block: B:216:0x0588  */
    /* JADX WARN: Code duplicated, block: B:220:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:224:0x0614  */
    /* JADX WARN: Code duplicated, block: B:226:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:49:0x0089  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00be  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:90:0x0105  */
    /* JADX WARN: Code duplicated, block: B:92:0x010b  */
    /* JADX WARN: Code duplicated, block: B:93:0x010e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0118  */
    /* JADX WARN: Code duplicated, block: B:98:0x011d  */
    public static final void RadioRow(final String title, final boolean z, final Function0<Unit> onClick, String str, boolean z2, boolean z3, TextStyle textStyle, Function2<? super Composer, ? super Integer, Unit> function2, Modifier modifier, String str2, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z4;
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
        String str3;
        boolean z5;
        TextStyle body;
        Function2<? super Composer, ? super Integer, Unit> function4;
        Modifier modifier2;
        String str4;
        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> lambda$122641384$app_release;
        MikaColors colors;
        String str5;
        String str6;
        String strJoinToString$default;
        String str7;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Function2<? super Composer, ? super Integer, Unit> function5;
        Composer composerM3335constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        long ink3;
        int i21;
        Composer composer2;
        String str8;
        final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function6;
        final Function2<? super Composer, ? super Integer, Unit> function7;
        final String str9;
        final TextStyle textStyle2;
        final String str10;
        final boolean z6;
        final boolean z7;
        final Modifier modifier3;
        int currentCompositeKeyHash3;
        Function0<ComposeUiNode> constructor3;
        Composer composerM3335constructorimpl3;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(930244842);
        if ((i3 & 1) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(title) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i & 384) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onClick) ? 256 : 128;
        }
        int i22 = i3 & 8;
        if (i22 == 0) {
            if ((i & 3072) == 0) {
                i4 |= composerStartRestartGroup.changed(str) ? 2048 : 1024;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((i & CpioConstants.C_ISBLK) == 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 32;
                if (i7 != 0) {
                    i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    z4 = z3;
                } else {
                    z4 = z3;
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changed(z4)) {
                            i8 = 131072;
                        } else {
                            i8 = 65536;
                        }
                        i4 |= i8;
                    }
                }
                i9 = i3 & 64;
                if (i9 != 0) {
                    i4 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(textStyle)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 128;
                if (i11 != 0) {
                    i4 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i4 |= i12;
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    i4 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(modifier)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i4 |= i14;
                }
                i15 = i3 & 512;
                if (i15 != 0) {
                    i4 |= LZMA2Options.DICT_SIZE_MAX;
                } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                    if (composerStartRestartGroup.changed(str2)) {
                        i16 = 536870912;
                    } else {
                        i16 = 268435456;
                    }
                    i4 |= i16;
                }
                i17 = i3 & 1024;
                if (i17 != 0) {
                    if ((i2 & 6) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i20 = i2 | i19;
                    } else {
                        i18 = i2;
                    }
                    if ((i4 & 306783379) == 306783378 || (i18 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
                        if (i22 != 0) {
                            str3 = null;
                        } else {
                            str3 = str;
                        }
                        if (i5 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        }
                        if (i9 != 0) {
                            body = MikaType.INSTANCE.getBody();
                        } else {
                            body = textStyle;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            str4 = null;
                        } else {
                            str4 = str2;
                        }
                        if (i17 != 0) {
                            lambda$122641384$app_release = ComposableSingletons$RowsKt.INSTANCE.getLambda$122641384$app_release();
                        } else {
                            lambda$122641384$app_release = function3;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(930244842, i4, i18, "com.wangzan101.mika.ui.components.RadioRow (Rows.kt:232)");
                        }
                        colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                        int i23 = i4 & 14;
                        boolean zRememberCardNote = SurfacesKt.rememberCardNote(title, str4, Boolean.valueOf(z), composerStartRestartGroup, i23 | ((i4 >> 24) & 112) | ((i4 << 3) & 896), 0);
                        String[] strArr = new String[2];
                        if (str3 != null || str3.length() <= 0) {
                            str5 = null;
                        } else {
                            str5 = str3;
                        }
                        strArr[0] = str5;
                        if (str4 != null || zRememberCardNote || str4.length() <= 0) {
                            str6 = null;
                        } else {
                            str6 = str4;
                        }
                        strArr[1] = str6;
                        strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.LF, null, null, 0, null, null, 62, null);
                        if (strJoinToString$default.length() == 0) {
                            strJoinToString$default = null;
                        }
                        str7 = strJoinToString$default;
                        Modifier modifier4 = modifier2;
                        Modifier modifierM685paddingVpY3zN4$default = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(SelectableKt.m936selectableXHw0xAI(m9162topHairlineEnRY0Kc(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), z5, Dp.m6302constructorimpl(50), colors.getHair()), z, z4, Role.m5590boximpl(Role.INSTANCE.m5601getRadioButtono7Vup1c()), onClick), Dp.m6302constructorimpl(56), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(12));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int i24 = i18;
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
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        RadioMark(z, z4, composerStartRestartGroup, ((i4 >> 3) & 14) | ((i4 >> 12) & 112), 0);
                        Modifier modifierM685paddingVpY3zN4$default2 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(9), 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default2);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        function5 = function4;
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
                        composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        if (z4) {
                            ink3 = colors.getInk();
                        } else {
                            ink3 = colors.getInk3();
                        }
                        i21 = i4;
                        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function8 = lambda$122641384$app_release;
                        boolean z8 = z5;
                        boolean z9 = z4;
                        TextKt.m2375Text4IGK_g(title, (Modifier) null, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body, composerStartRestartGroup, i23, i4 & 3670016, 65530);
                        composer2 = composerStartRestartGroup;
                        composer2.startReplaceGroup(-923249541);
                        str8 = str7;
                        if (str8 != null && str8.length() != 0) {
                            TextKt.m2375Text4IGK_g(str7, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 48, 1572864, 65528);
                        }
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(-923245744);
                        if (function5 != null) {
                            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null);
                            ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierM687paddingqDBjuR0$default);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor3);
                            } else {
                                composer2.useNode();
                            }
                            composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer2);
                            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            function5.invoke(composer2, Integer.valueOf((i21 >> 21) & 14));
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                        }
                        composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        function8.invoke(rowScopeInstance, composer2, Integer.valueOf(6 | ((i24 << 3) & 112)));
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function6 = function8;
                        function7 = function5;
                        str9 = str3;
                        textStyle2 = body;
                        str10 = str4;
                        z6 = z8;
                        z7 = z9;
                        modifier3 = modifier4;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        str9 = str;
                        z6 = z2;
                        textStyle2 = textStyle;
                        function7 = function2;
                        modifier3 = modifier;
                        str10 = str2;
                        function6 = function3;
                        z7 = z4;
                        composer2 = composerStartRestartGroup;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RowsKt.RadioRow$lambda$33(title, z, onClick, str9, z6, z7, textStyle2, function7, modifier3, str10, function6, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 = i2 | 6;
                i18 = i20;
                if ((i4 & 306783379) == 306783378) {
                    if (i22 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    if (i5 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (i9 != 0) {
                        body = MikaType.INSTANCE.getBody();
                    } else {
                        body = textStyle;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    if (i17 != 0) {
                        lambda$122641384$app_release = ComposableSingletons$RowsKt.INSTANCE.getLambda$122641384$app_release();
                    } else {
                        lambda$122641384$app_release = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(930244842, i4, i18, "com.wangzan101.mika.ui.components.RadioRow (Rows.kt:232)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    int i25 = i4 & 14;
                    boolean zRememberCardNote2 = SurfacesKt.rememberCardNote(title, str4, Boolean.valueOf(z), composerStartRestartGroup, i25 | ((i4 >> 24) & 112) | ((i4 << 3) & 896), 0);
                    String[] strArr2 = new String[2];
                    if (str3 != null) {
                        str5 = null;
                    } else {
                        str5 = null;
                    }
                    strArr2[0] = str5;
                    if (str4 != null) {
                        str6 = null;
                    } else {
                        str6 = null;
                    }
                    strArr2[1] = str6;
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr2), StringUtils.LF, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default.length() == 0) {
                        strJoinToString$default = null;
                    }
                    str7 = strJoinToString$default;
                    Modifier modifier5 = modifier2;
                    Modifier modifierM685paddingVpY3zN4$default3 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(SelectableKt.m936selectableXHw0xAI(m9162topHairlineEnRY0Kc(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), z5, Dp.m6302constructorimpl(50), colors.getHair()), z, z4, Role.m5590boximpl(Role.INSTANCE.m5601getRadioButtono7Vup1c()), onClick), Dp.m6302constructorimpl(56), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                    Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, centerVertically2, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default3);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int i26 = i18;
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    RadioMark(z, z4, composerStartRestartGroup, ((i4 >> 3) & 14) | ((i4 >> 12) & 112), 0);
                    Modifier modifierM685paddingVpY3zN4$default4 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(9), 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default4);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    function5 = function4;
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
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    if (z4) {
                        ink3 = colors.getInk();
                    } else {
                        ink3 = colors.getInk3();
                    }
                    i21 = i4;
                    Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function9 = lambda$122641384$app_release;
                    boolean z10 = z5;
                    boolean z11 = z4;
                    TextKt.m2375Text4IGK_g(title, (Modifier) null, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body, composerStartRestartGroup, i25, i4 & 3670016, 65530);
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(-923249541);
                    str8 = str7;
                    if (str8 != null) {
                        TextKt.m2375Text4IGK_g(str7, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 48, 1572864, 65528);
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-923245744);
                    if (function5 != null) {
                        Modifier modifierM687paddingqDBjuR0$default2 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null);
                        ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap6 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer2, modifierM687paddingqDBjuR0$default2);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor3);
                        } else {
                            composer2.useNode();
                        }
                        composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer2);
                        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl3.getInserting()) {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        } else {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        function5.invoke(composer2, Integer.valueOf((i21 >> 21) & 14));
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    function9.invoke(rowScopeInstance2, composer2, Integer.valueOf(6 | ((i26 << 3) & 112)));
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function6 = function9;
                    function7 = function5;
                    str9 = str3;
                    textStyle2 = body;
                    str10 = str4;
                    z6 = z10;
                    z7 = z11;
                    modifier3 = modifier5;
                } else {
                    if (i22 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    if (i5 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (i9 != 0) {
                        body = MikaType.INSTANCE.getBody();
                    } else {
                        body = textStyle;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    if (i17 != 0) {
                        lambda$122641384$app_release = ComposableSingletons$RowsKt.INSTANCE.getLambda$122641384$app_release();
                    } else {
                        lambda$122641384$app_release = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(930244842, i4, i18, "com.wangzan101.mika.ui.components.RadioRow (Rows.kt:232)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    int i27 = i4 & 14;
                    boolean zRememberCardNote3 = SurfacesKt.rememberCardNote(title, str4, Boolean.valueOf(z), composerStartRestartGroup, i27 | ((i4 >> 24) & 112) | ((i4 << 3) & 896), 0);
                    String[] strArr3 = new String[2];
                    if (str3 != null) {
                        str5 = null;
                    } else {
                        str5 = null;
                    }
                    strArr3[0] = str5;
                    if (str4 != null) {
                        str6 = null;
                    } else {
                        str6 = null;
                    }
                    strArr3[1] = str6;
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr3), StringUtils.LF, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default.length() == 0) {
                        strJoinToString$default = null;
                    }
                    str7 = strJoinToString$default;
                    Modifier modifier6 = modifier2;
                    Modifier modifierM685paddingVpY3zN4$default5 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(SelectableKt.m936selectableXHw0xAI(m9162topHairlineEnRY0Kc(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), z5, Dp.m6302constructorimpl(50), colors.getHair()), z, z4, Role.m5590boximpl(Role.INSTANCE.m5601getRadioButtono7Vup1c()), onClick), Dp.m6302constructorimpl(56), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                    Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_6 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_6, centerVertically3, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default5);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int i28 = i18;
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                    RadioMark(z, z4, composerStartRestartGroup, ((i4 >> 3) & 14) | ((i4 >> 12) & 112), 0);
                    Modifier modifierM685paddingVpY3zN4$default6 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(9), 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default6);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    function5 = function4;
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
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    if (z4) {
                        ink3 = colors.getInk();
                    } else {
                        ink3 = colors.getInk3();
                    }
                    i21 = i4;
                    Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function10 = lambda$122641384$app_release;
                    boolean z12 = z5;
                    boolean z13 = z4;
                    TextKt.m2375Text4IGK_g(title, (Modifier) null, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body, composerStartRestartGroup, i27, i4 & 3670016, 65530);
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(-923249541);
                    str8 = str7;
                    if (str8 != null) {
                        TextKt.m2375Text4IGK_g(str7, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 48, 1572864, 65528);
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-923245744);
                    if (function5 != null) {
                        Modifier modifierM687paddingqDBjuR0$default3 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null);
                        ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap9 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composer2, modifierM687paddingqDBjuR0$default3);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor3);
                        } else {
                            composer2.useNode();
                        }
                        composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer2);
                        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl3.getInserting()) {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        } else {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                        function5.invoke(composer2, Integer.valueOf((i21 >> 21) & 14));
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    function10.invoke(rowScopeInstance3, composer2, Integer.valueOf(6 | ((i28 << 3) & 112)));
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function6 = function10;
                    function7 = function5;
                    str9 = str3;
                    textStyle2 = body;
                    str10 = str4;
                    z6 = z12;
                    z7 = z13;
                    modifier3 = modifier6;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RowsKt.RadioRow$lambda$33(title, z, onClick, str9, z6, z7, textStyle2, function7, modifier3, str10, function6, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            i7 = i3 & 32;
            if (i7 != 0) {
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                z4 = z3;
            } else {
                z4 = z3;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(z4)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
            }
            i9 = i3 & 64;
            if (i9 != 0) {
                i4 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changed(textStyle)) {
                    i10 = 1048576;
                } else {
                    i10 = 524288;
                }
                i4 |= i10;
            }
            i11 = i3 & 128;
            if (i11 != 0) {
                i4 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i4 |= i12;
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(modifier)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i4 |= i14;
            }
            i15 = i3 & 512;
            if (i15 != 0) {
                i4 |= LZMA2Options.DICT_SIZE_MAX;
            } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                if (composerStartRestartGroup.changed(str2)) {
                    i16 = 536870912;
                } else {
                    i16 = 268435456;
                }
                i4 |= i16;
            }
            i17 = i3 & 1024;
            if (i17 != 0) {
                if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i20 = i2 | i19;
                } else {
                    i18 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    if (i22 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    if (i5 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (i9 != 0) {
                        body = MikaType.INSTANCE.getBody();
                    } else {
                        body = textStyle;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    if (i17 != 0) {
                        lambda$122641384$app_release = ComposableSingletons$RowsKt.INSTANCE.getLambda$122641384$app_release();
                    } else {
                        lambda$122641384$app_release = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(930244842, i4, i18, "com.wangzan101.mika.ui.components.RadioRow (Rows.kt:232)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    int i29 = i4 & 14;
                    boolean zRememberCardNote4 = SurfacesKt.rememberCardNote(title, str4, Boolean.valueOf(z), composerStartRestartGroup, i29 | ((i4 >> 24) & 112) | ((i4 << 3) & 896), 0);
                    String[] strArr4 = new String[2];
                    if (str3 != null) {
                        str5 = null;
                    } else {
                        str5 = null;
                    }
                    strArr4[0] = str5;
                    if (str4 != null) {
                        str6 = null;
                    } else {
                        str6 = null;
                    }
                    strArr4[1] = str6;
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr4), StringUtils.LF, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default.length() == 0) {
                        strJoinToString$default = null;
                    }
                    str7 = strJoinToString$default;
                    Modifier modifier7 = modifier2;
                    Modifier modifierM685paddingVpY3zN4$default7 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(SelectableKt.m936selectableXHw0xAI(m9162topHairlineEnRY0Kc(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), z5, Dp.m6302constructorimpl(50), colors.getHair()), z, z4, Role.m5590boximpl(Role.INSTANCE.m5601getRadioButtono7Vup1c()), onClick), Dp.m6302constructorimpl(56), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                    Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_7 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_7, centerVertically4, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default7);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int i210 = i18;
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                    RadioMark(z, z4, composerStartRestartGroup, ((i4 >> 3) & 14) | ((i4 >> 12) & 112), 0);
                    Modifier modifierM685paddingVpY3zN4$default8 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(9), 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default8);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    function5 = function4;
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
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                    if (z4) {
                        ink3 = colors.getInk();
                    } else {
                        ink3 = colors.getInk3();
                    }
                    i21 = i4;
                    Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function11 = lambda$122641384$app_release;
                    boolean z14 = z5;
                    boolean z15 = z4;
                    TextKt.m2375Text4IGK_g(title, (Modifier) null, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body, composerStartRestartGroup, i29, i4 & 3670016, 65530);
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(-923249541);
                    str8 = str7;
                    if (str8 != null) {
                        TextKt.m2375Text4IGK_g(str7, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 48, 1572864, 65528);
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-923245744);
                    if (function5 != null) {
                        Modifier modifierM687paddingqDBjuR0$default4 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null);
                        ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap12 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composer2, modifierM687paddingqDBjuR0$default4);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor3);
                        } else {
                            composer2.useNode();
                        }
                        composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer2);
                        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl3.getInserting()) {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        } else {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                        function5.invoke(composer2, Integer.valueOf((i21 >> 21) & 14));
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    function11.invoke(rowScopeInstance4, composer2, Integer.valueOf(6 | ((i210 << 3) & 112)));
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function6 = function11;
                    function7 = function5;
                    str9 = str3;
                    textStyle2 = body;
                    str10 = str4;
                    z6 = z14;
                    z7 = z15;
                    modifier3 = modifier7;
                } else {
                    if (i22 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    if (i5 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (i9 != 0) {
                        body = MikaType.INSTANCE.getBody();
                    } else {
                        body = textStyle;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    if (i17 != 0) {
                        lambda$122641384$app_release = ComposableSingletons$RowsKt.INSTANCE.getLambda$122641384$app_release();
                    } else {
                        lambda$122641384$app_release = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(930244842, i4, i18, "com.wangzan101.mika.ui.components.RadioRow (Rows.kt:232)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    int i211 = i4 & 14;
                    boolean zRememberCardNote5 = SurfacesKt.rememberCardNote(title, str4, Boolean.valueOf(z), composerStartRestartGroup, i211 | ((i4 >> 24) & 112) | ((i4 << 3) & 896), 0);
                    String[] strArr5 = new String[2];
                    if (str3 != null) {
                        str5 = null;
                    } else {
                        str5 = null;
                    }
                    strArr5[0] = str5;
                    if (str4 != null) {
                        str6 = null;
                    } else {
                        str6 = null;
                    }
                    strArr5[1] = str6;
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr5), StringUtils.LF, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default.length() == 0) {
                        strJoinToString$default = null;
                    }
                    str7 = strJoinToString$default;
                    Modifier modifier8 = modifier2;
                    Modifier modifierM685paddingVpY3zN4$default9 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(SelectableKt.m936selectableXHw0xAI(m9162topHairlineEnRY0Kc(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), z5, Dp.m6302constructorimpl(50), colors.getHair()), z, z4, Role.m5590boximpl(Role.INSTANCE.m5601getRadioButtono7Vup1c()), onClick), Dp.m6302constructorimpl(56), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                    Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_8 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_8, centerVertically5, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default9);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int i212 = i18;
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                    RadioMark(z, z4, composerStartRestartGroup, ((i4 >> 3) & 14) | ((i4 >> 12) & 112), 0);
                    Modifier modifierM685paddingVpY3zN4$default10 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance5, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(9), 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default10);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    function5 = function4;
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
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                    if (z4) {
                        ink3 = colors.getInk();
                    } else {
                        ink3 = colors.getInk3();
                    }
                    i21 = i4;
                    Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function12 = lambda$122641384$app_release;
                    boolean z16 = z5;
                    boolean z17 = z4;
                    TextKt.m2375Text4IGK_g(title, (Modifier) null, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body, composerStartRestartGroup, i211, i4 & 3670016, 65530);
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(-923249541);
                    str8 = str7;
                    if (str8 != null) {
                        TextKt.m2375Text4IGK_g(str7, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 48, 1572864, 65528);
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-923245744);
                    if (function5 != null) {
                        Modifier modifierM687paddingqDBjuR0$default5 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null);
                        ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap15 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composer2, modifierM687paddingqDBjuR0$default5);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor3);
                        } else {
                            composer2.useNode();
                        }
                        composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer2);
                        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl3.getInserting()) {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        } else {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                        function5.invoke(composer2, Integer.valueOf((i21 >> 21) & 14));
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    function12.invoke(rowScopeInstance5, composer2, Integer.valueOf(6 | ((i212 << 3) & 112)));
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function6 = function12;
                    function7 = function5;
                    str9 = str3;
                    textStyle2 = body;
                    str10 = str4;
                    z6 = z16;
                    z7 = z17;
                    modifier3 = modifier8;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RowsKt.RadioRow$lambda$33(title, z, onClick, str9, z6, z7, textStyle2, function7, modifier3, str10, function6, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i20 = i2 | 6;
            i18 = i20;
            if ((i4 & 306783379) == 306783378) {
                if (i22 != 0) {
                    str3 = null;
                } else {
                    str3 = str;
                }
                if (i5 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if (i9 != 0) {
                    body = MikaType.INSTANCE.getBody();
                } else {
                    body = textStyle;
                }
                if (i11 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i15 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i17 != 0) {
                    lambda$122641384$app_release = ComposableSingletons$RowsKt.INSTANCE.getLambda$122641384$app_release();
                } else {
                    lambda$122641384$app_release = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(930244842, i4, i18, "com.wangzan101.mika.ui.components.RadioRow (Rows.kt:232)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                int i213 = i4 & 14;
                boolean zRememberCardNote6 = SurfacesKt.rememberCardNote(title, str4, Boolean.valueOf(z), composerStartRestartGroup, i213 | ((i4 >> 24) & 112) | ((i4 << 3) & 896), 0);
                String[] strArr6 = new String[2];
                if (str3 != null) {
                    str5 = null;
                } else {
                    str5 = null;
                }
                strArr6[0] = str5;
                if (str4 != null) {
                    str6 = null;
                } else {
                    str6 = null;
                }
                strArr6[1] = str6;
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr6), StringUtils.LF, null, null, 0, null, null, 62, null);
                if (strJoinToString$default.length() == 0) {
                    strJoinToString$default = null;
                }
                str7 = strJoinToString$default;
                Modifier modifier9 = modifier2;
                Modifier modifierM685paddingVpY3zN4$default11 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(SelectableKt.m936selectableXHw0xAI(m9162topHairlineEnRY0Kc(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), z5, Dp.m6302constructorimpl(50), colors.getHair()), z, z4, Role.m5590boximpl(Role.INSTANCE.m5601getRadioButtono7Vup1c()), onClick), Dp.m6302constructorimpl(56), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_9 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_9, centerVertically6, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap16 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default11);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i214 = i18;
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                RadioMark(z, z4, composerStartRestartGroup, ((i4 >> 3) & 14) | ((i4 >> 12) & 112), 0);
                Modifier modifierM685paddingVpY3zN4$default12 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance6, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(9), 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap17 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier17 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default12);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                function5 = function4;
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
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier17, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                if (z4) {
                    ink3 = colors.getInk();
                } else {
                    ink3 = colors.getInk3();
                }
                i21 = i4;
                Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function13 = lambda$122641384$app_release;
                boolean z18 = z5;
                boolean z19 = z4;
                TextKt.m2375Text4IGK_g(title, (Modifier) null, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body, composerStartRestartGroup, i213, i4 & 3670016, 65530);
                composer2 = composerStartRestartGroup;
                composer2.startReplaceGroup(-923249541);
                str8 = str7;
                if (str8 != null) {
                    TextKt.m2375Text4IGK_g(str7, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 48, 1572864, 65528);
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-923245744);
                if (function5 != null) {
                    Modifier modifierM687paddingqDBjuR0$default6 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null);
                    ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap18 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier18 = ComposedModifierKt.materializeModifier(composer2, modifierM687paddingqDBjuR0$default6);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor3);
                    } else {
                        composer2.useNode();
                    }
                    composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer2);
                    Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl3.getInserting()) {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    } else {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier18, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                    function5.invoke(composer2, Integer.valueOf((i21 >> 21) & 14));
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                function13.invoke(rowScopeInstance6, composer2, Integer.valueOf(6 | ((i214 << 3) & 112)));
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function6 = function13;
                function7 = function5;
                str9 = str3;
                textStyle2 = body;
                str10 = str4;
                z6 = z18;
                z7 = z19;
                modifier3 = modifier9;
            } else {
                if (i22 != 0) {
                    str3 = null;
                } else {
                    str3 = str;
                }
                if (i5 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if (i9 != 0) {
                    body = MikaType.INSTANCE.getBody();
                } else {
                    body = textStyle;
                }
                if (i11 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i15 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i17 != 0) {
                    lambda$122641384$app_release = ComposableSingletons$RowsKt.INSTANCE.getLambda$122641384$app_release();
                } else {
                    lambda$122641384$app_release = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(930244842, i4, i18, "com.wangzan101.mika.ui.components.RadioRow (Rows.kt:232)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                int i215 = i4 & 14;
                boolean zRememberCardNote7 = SurfacesKt.rememberCardNote(title, str4, Boolean.valueOf(z), composerStartRestartGroup, i215 | ((i4 >> 24) & 112) | ((i4 << 3) & 896), 0);
                String[] strArr7 = new String[2];
                if (str3 != null) {
                    str5 = null;
                } else {
                    str5 = null;
                }
                strArr7[0] = str5;
                if (str4 != null) {
                    str6 = null;
                } else {
                    str6 = null;
                }
                strArr7[1] = str6;
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr7), StringUtils.LF, null, null, 0, null, null, 62, null);
                if (strJoinToString$default.length() == 0) {
                    strJoinToString$default = null;
                }
                str7 = strJoinToString$default;
                Modifier modifier10 = modifier2;
                Modifier modifierM685paddingVpY3zN4$default13 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(SelectableKt.m936selectableXHw0xAI(m9162topHairlineEnRY0Kc(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), z5, Dp.m6302constructorimpl(50), colors.getHair()), z, z4, Role.m5590boximpl(Role.INSTANCE.m5601getRadioButtono7Vup1c()), onClick), Dp.m6302constructorimpl(56), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                Alignment.Vertical centerVertically7 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_10 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_10, centerVertically7, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap19 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier19 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default13);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i216 = i18;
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier19, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
                RadioMark(z, z4, composerStartRestartGroup, ((i4 >> 3) & 14) | ((i4 >> 12) & 112), 0);
                Modifier modifierM685paddingVpY3zN4$default14 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance7, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(9), 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default14);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                function5 = function4;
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
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier110, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                if (z4) {
                    ink3 = colors.getInk();
                } else {
                    ink3 = colors.getInk3();
                }
                i21 = i4;
                Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function14 = lambda$122641384$app_release;
                boolean z110 = z5;
                boolean z111 = z4;
                TextKt.m2375Text4IGK_g(title, (Modifier) null, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body, composerStartRestartGroup, i215, i4 & 3670016, 65530);
                composer2 = composerStartRestartGroup;
                composer2.startReplaceGroup(-923249541);
                str8 = str7;
                if (str8 != null) {
                    TextKt.m2375Text4IGK_g(str7, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 48, 1572864, 65528);
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-923245744);
                if (function5 != null) {
                    Modifier modifierM687paddingqDBjuR0$default7 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null);
                    ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap111 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111 = ComposedModifierKt.materializeModifier(composer2, modifierM687paddingqDBjuR0$default7);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor3);
                    } else {
                        composer2.useNode();
                    }
                    composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer2);
                    Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl3.getInserting()) {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    } else {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier111, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                    function5.invoke(composer2, Integer.valueOf((i21 >> 21) & 14));
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                function14.invoke(rowScopeInstance7, composer2, Integer.valueOf(6 | ((i216 << 3) & 112)));
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function6 = function14;
                function7 = function5;
                str9 = str3;
                textStyle2 = body;
                str10 = str4;
                z6 = z110;
                z7 = z111;
                modifier3 = modifier10;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RowsKt.RadioRow$lambda$33(title, z, onClick, str9, z6, z7, textStyle2, function7, modifier3, str10, function6, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        i5 = i3 & 16;
        if (i5 != 0) {
            if ((i & CpioConstants.C_ISBLK) == 0) {
                if (composerStartRestartGroup.changed(z2)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                z4 = z3;
            } else {
                z4 = z3;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(z4)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
            }
            i9 = i3 & 64;
            if (i9 != 0) {
                i4 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changed(textStyle)) {
                    i10 = 1048576;
                } else {
                    i10 = 524288;
                }
                i4 |= i10;
            }
            i11 = i3 & 128;
            if (i11 != 0) {
                i4 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i4 |= i12;
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(modifier)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i4 |= i14;
            }
            i15 = i3 & 512;
            if (i15 != 0) {
                i4 |= LZMA2Options.DICT_SIZE_MAX;
            } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                if (composerStartRestartGroup.changed(str2)) {
                    i16 = 536870912;
                } else {
                    i16 = 268435456;
                }
                i4 |= i16;
            }
            i17 = i3 & 1024;
            if (i17 != 0) {
                if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i20 = i2 | i19;
                } else {
                    i18 = i2;
                }
                if ((i4 & 306783379) == 306783378) {
                    if (i22 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    if (i5 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (i9 != 0) {
                        body = MikaType.INSTANCE.getBody();
                    } else {
                        body = textStyle;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    if (i17 != 0) {
                        lambda$122641384$app_release = ComposableSingletons$RowsKt.INSTANCE.getLambda$122641384$app_release();
                    } else {
                        lambda$122641384$app_release = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(930244842, i4, i18, "com.wangzan101.mika.ui.components.RadioRow (Rows.kt:232)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    int i217 = i4 & 14;
                    boolean zRememberCardNote8 = SurfacesKt.rememberCardNote(title, str4, Boolean.valueOf(z), composerStartRestartGroup, i217 | ((i4 >> 24) & 112) | ((i4 << 3) & 896), 0);
                    String[] strArr8 = new String[2];
                    if (str3 != null) {
                        str5 = null;
                    } else {
                        str5 = null;
                    }
                    strArr8[0] = str5;
                    if (str4 != null) {
                        str6 = null;
                    } else {
                        str6 = null;
                    }
                    strArr8[1] = str6;
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr8), StringUtils.LF, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default.length() == 0) {
                        strJoinToString$default = null;
                    }
                    str7 = strJoinToString$default;
                    Modifier modifier11 = modifier2;
                    Modifier modifierM685paddingVpY3zN4$default15 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(SelectableKt.m936selectableXHw0xAI(m9162topHairlineEnRY0Kc(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), z5, Dp.m6302constructorimpl(50), colors.getHair()), z, z4, Role.m5590boximpl(Role.INSTANCE.m5601getRadioButtono7Vup1c()), onClick), Dp.m6302constructorimpl(56), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                    Alignment.Vertical centerVertically8 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_11 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy8 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_11, centerVertically8, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default15);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int i218 = i18;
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier112, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance8 = RowScopeInstance.INSTANCE;
                    RadioMark(z, z4, composerStartRestartGroup, ((i4 >> 3) & 14) | ((i4 >> 12) & 112), 0);
                    Modifier modifierM685paddingVpY3zN4$default16 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance8, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(9), 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy8 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default16);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    function5 = function4;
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
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier113, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
                    if (z4) {
                        ink3 = colors.getInk();
                    } else {
                        ink3 = colors.getInk3();
                    }
                    i21 = i4;
                    Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function15 = lambda$122641384$app_release;
                    boolean z112 = z5;
                    boolean z113 = z4;
                    TextKt.m2375Text4IGK_g(title, (Modifier) null, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body, composerStartRestartGroup, i217, i4 & 3670016, 65530);
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(-923249541);
                    str8 = str7;
                    if (str8 != null) {
                        TextKt.m2375Text4IGK_g(str7, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 48, 1572864, 65528);
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-923245744);
                    if (function5 != null) {
                        Modifier modifierM687paddingqDBjuR0$default8 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null);
                        ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy8 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap114 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier114 = ComposedModifierKt.materializeModifier(composer2, modifierM687paddingqDBjuR0$default8);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor3);
                        } else {
                            composer2.useNode();
                        }
                        composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer2);
                        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl3.getInserting()) {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        } else {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier114, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                        function5.invoke(composer2, Integer.valueOf((i21 >> 21) & 14));
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    function15.invoke(rowScopeInstance8, composer2, Integer.valueOf(6 | ((i218 << 3) & 112)));
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function6 = function15;
                    function7 = function5;
                    str9 = str3;
                    textStyle2 = body;
                    str10 = str4;
                    z6 = z112;
                    z7 = z113;
                    modifier3 = modifier11;
                } else {
                    if (i22 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    if (i5 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (i9 != 0) {
                        body = MikaType.INSTANCE.getBody();
                    } else {
                        body = textStyle;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    if (i17 != 0) {
                        lambda$122641384$app_release = ComposableSingletons$RowsKt.INSTANCE.getLambda$122641384$app_release();
                    } else {
                        lambda$122641384$app_release = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(930244842, i4, i18, "com.wangzan101.mika.ui.components.RadioRow (Rows.kt:232)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    int i219 = i4 & 14;
                    boolean zRememberCardNote9 = SurfacesKt.rememberCardNote(title, str4, Boolean.valueOf(z), composerStartRestartGroup, i219 | ((i4 >> 24) & 112) | ((i4 << 3) & 896), 0);
                    String[] strArr9 = new String[2];
                    if (str3 != null) {
                        str5 = null;
                    } else {
                        str5 = null;
                    }
                    strArr9[0] = str5;
                    if (str4 != null) {
                        str6 = null;
                    } else {
                        str6 = null;
                    }
                    strArr9[1] = str6;
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr9), StringUtils.LF, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default.length() == 0) {
                        strJoinToString$default = null;
                    }
                    str7 = strJoinToString$default;
                    Modifier modifier12 = modifier2;
                    Modifier modifierM685paddingVpY3zN4$default17 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(SelectableKt.m936selectableXHw0xAI(m9162topHairlineEnRY0Kc(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), z5, Dp.m6302constructorimpl(50), colors.getHair()), z, z4, Role.m5590boximpl(Role.INSTANCE.m5601getRadioButtono7Vup1c()), onClick), Dp.m6302constructorimpl(56), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                    Alignment.Vertical centerVertically9 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_12 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy9 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_12, centerVertically9, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default17);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int i2110 = i18;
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier115, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance9 = RowScopeInstance.INSTANCE;
                    RadioMark(z, z4, composerStartRestartGroup, ((i4 >> 3) & 14) | ((i4 >> 12) & 112), 0);
                    Modifier modifierM685paddingVpY3zN4$default18 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance9, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(9), 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy9 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default18);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    function5 = function4;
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
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier116, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance9 = ColumnScopeInstance.INSTANCE;
                    if (z4) {
                        ink3 = colors.getInk();
                    } else {
                        ink3 = colors.getInk3();
                    }
                    i21 = i4;
                    Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function16 = lambda$122641384$app_release;
                    boolean z114 = z5;
                    boolean z115 = z4;
                    TextKt.m2375Text4IGK_g(title, (Modifier) null, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body, composerStartRestartGroup, i219, i4 & 3670016, 65530);
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(-923249541);
                    str8 = str7;
                    if (str8 != null) {
                        TextKt.m2375Text4IGK_g(str7, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 48, 1572864, 65528);
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-923245744);
                    if (function5 != null) {
                        Modifier modifierM687paddingqDBjuR0$default9 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null);
                        ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy9 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap117 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier117 = ComposedModifierKt.materializeModifier(composer2, modifierM687paddingqDBjuR0$default9);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor3);
                        } else {
                            composer2.useNode();
                        }
                        composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer2);
                        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl3.getInserting()) {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        } else {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier117, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                        function5.invoke(composer2, Integer.valueOf((i21 >> 21) & 14));
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    function16.invoke(rowScopeInstance9, composer2, Integer.valueOf(6 | ((i2110 << 3) & 112)));
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function6 = function16;
                    function7 = function5;
                    str9 = str3;
                    textStyle2 = body;
                    str10 = str4;
                    z6 = z114;
                    z7 = z115;
                    modifier3 = modifier12;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RowsKt.RadioRow$lambda$33(title, z, onClick, str9, z6, z7, textStyle2, function7, modifier3, str10, function6, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i20 = i2 | 6;
            i18 = i20;
            if ((i4 & 306783379) == 306783378) {
                if (i22 != 0) {
                    str3 = null;
                } else {
                    str3 = str;
                }
                if (i5 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if (i9 != 0) {
                    body = MikaType.INSTANCE.getBody();
                } else {
                    body = textStyle;
                }
                if (i11 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i15 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i17 != 0) {
                    lambda$122641384$app_release = ComposableSingletons$RowsKt.INSTANCE.getLambda$122641384$app_release();
                } else {
                    lambda$122641384$app_release = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(930244842, i4, i18, "com.wangzan101.mika.ui.components.RadioRow (Rows.kt:232)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                int i2111 = i4 & 14;
                boolean zRememberCardNote10 = SurfacesKt.rememberCardNote(title, str4, Boolean.valueOf(z), composerStartRestartGroup, i2111 | ((i4 >> 24) & 112) | ((i4 << 3) & 896), 0);
                String[] strArr10 = new String[2];
                if (str3 != null) {
                    str5 = null;
                } else {
                    str5 = null;
                }
                strArr10[0] = str5;
                if (str4 != null) {
                    str6 = null;
                } else {
                    str6 = null;
                }
                strArr10[1] = str6;
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr10), StringUtils.LF, null, null, 0, null, null, 62, null);
                if (strJoinToString$default.length() == 0) {
                    strJoinToString$default = null;
                }
                str7 = strJoinToString$default;
                Modifier modifier13 = modifier2;
                Modifier modifierM685paddingVpY3zN4$default19 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(SelectableKt.m936selectableXHw0xAI(m9162topHairlineEnRY0Kc(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), z5, Dp.m6302constructorimpl(50), colors.getHair()), z, z4, Role.m5590boximpl(Role.INSTANCE.m5601getRadioButtono7Vup1c()), onClick), Dp.m6302constructorimpl(56), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                Alignment.Vertical centerVertically10 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_13 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy10 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_13, centerVertically10, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default19);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i2112 = i18;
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier118, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance10 = RowScopeInstance.INSTANCE;
                RadioMark(z, z4, composerStartRestartGroup, ((i4 >> 3) & 14) | ((i4 >> 12) & 112), 0);
                Modifier modifierM685paddingVpY3zN4$default110 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance10, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(9), 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy10 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default110);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                function5 = function4;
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
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier119, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance10 = ColumnScopeInstance.INSTANCE;
                if (z4) {
                    ink3 = colors.getInk();
                } else {
                    ink3 = colors.getInk3();
                }
                i21 = i4;
                Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function17 = lambda$122641384$app_release;
                boolean z116 = z5;
                boolean z117 = z4;
                TextKt.m2375Text4IGK_g(title, (Modifier) null, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body, composerStartRestartGroup, i2111, i4 & 3670016, 65530);
                composer2 = composerStartRestartGroup;
                composer2.startReplaceGroup(-923249541);
                str8 = str7;
                if (str8 != null) {
                    TextKt.m2375Text4IGK_g(str7, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 48, 1572864, 65528);
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-923245744);
                if (function5 != null) {
                    Modifier modifierM687paddingqDBjuR0$default10 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null);
                    ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy10 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap1110 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1110 = ComposedModifierKt.materializeModifier(composer2, modifierM687paddingqDBjuR0$default10);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor3);
                    } else {
                        composer2.useNode();
                    }
                    composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer2);
                    Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap1110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl3.getInserting()) {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    } else {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier1110, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
                    function5.invoke(composer2, Integer.valueOf((i21 >> 21) & 14));
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                function17.invoke(rowScopeInstance10, composer2, Integer.valueOf(6 | ((i2112 << 3) & 112)));
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function6 = function17;
                function7 = function5;
                str9 = str3;
                textStyle2 = body;
                str10 = str4;
                z6 = z116;
                z7 = z117;
                modifier3 = modifier13;
            } else {
                if (i22 != 0) {
                    str3 = null;
                } else {
                    str3 = str;
                }
                if (i5 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if (i9 != 0) {
                    body = MikaType.INSTANCE.getBody();
                } else {
                    body = textStyle;
                }
                if (i11 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i15 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i17 != 0) {
                    lambda$122641384$app_release = ComposableSingletons$RowsKt.INSTANCE.getLambda$122641384$app_release();
                } else {
                    lambda$122641384$app_release = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(930244842, i4, i18, "com.wangzan101.mika.ui.components.RadioRow (Rows.kt:232)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                int i2113 = i4 & 14;
                boolean zRememberCardNote11 = SurfacesKt.rememberCardNote(title, str4, Boolean.valueOf(z), composerStartRestartGroup, i2113 | ((i4 >> 24) & 112) | ((i4 << 3) & 896), 0);
                String[] strArr11 = new String[2];
                if (str3 != null) {
                    str5 = null;
                } else {
                    str5 = null;
                }
                strArr11[0] = str5;
                if (str4 != null) {
                    str6 = null;
                } else {
                    str6 = null;
                }
                strArr11[1] = str6;
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr11), StringUtils.LF, null, null, 0, null, null, 62, null);
                if (strJoinToString$default.length() == 0) {
                    strJoinToString$default = null;
                }
                str7 = strJoinToString$default;
                Modifier modifier14 = modifier2;
                Modifier modifierM685paddingVpY3zN4$default111 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(SelectableKt.m936selectableXHw0xAI(m9162topHairlineEnRY0Kc(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), z5, Dp.m6302constructorimpl(50), colors.getHair()), z, z4, Role.m5590boximpl(Role.INSTANCE.m5601getRadioButtono7Vup1c()), onClick), Dp.m6302constructorimpl(56), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                Alignment.Vertical centerVertically11 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_14 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy11 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_14, centerVertically11, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap1111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default111);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i2114 = i18;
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap1111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier1111, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance11 = RowScopeInstance.INSTANCE;
                RadioMark(z, z4, composerStartRestartGroup, ((i4 >> 3) & 14) | ((i4 >> 12) & 112), 0);
                Modifier modifierM685paddingVpY3zN4$default112 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance11, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(9), 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy11 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap1112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default112);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                function5 = function4;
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
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap1112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier1112, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance11 = ColumnScopeInstance.INSTANCE;
                if (z4) {
                    ink3 = colors.getInk();
                } else {
                    ink3 = colors.getInk3();
                }
                i21 = i4;
                Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function18 = lambda$122641384$app_release;
                boolean z118 = z5;
                boolean z119 = z4;
                TextKt.m2375Text4IGK_g(title, (Modifier) null, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body, composerStartRestartGroup, i2113, i4 & 3670016, 65530);
                composer2 = composerStartRestartGroup;
                composer2.startReplaceGroup(-923249541);
                str8 = str7;
                if (str8 != null) {
                    TextKt.m2375Text4IGK_g(str7, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 48, 1572864, 65528);
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-923245744);
                if (function5 != null) {
                    Modifier modifierM687paddingqDBjuR0$default11 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null);
                    ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap1113 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1113 = ComposedModifierKt.materializeModifier(composer2, modifierM687paddingqDBjuR0$default11);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor3);
                    } else {
                        composer2.useNode();
                    }
                    composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer2);
                    Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap1113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl3.getInserting()) {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    } else {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier1113, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.INSTANCE;
                    function5.invoke(composer2, Integer.valueOf((i21 >> 21) & 14));
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                function18.invoke(rowScopeInstance11, composer2, Integer.valueOf(6 | ((i2114 << 3) & 112)));
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function6 = function18;
                function7 = function5;
                str9 = str3;
                textStyle2 = body;
                str10 = str4;
                z6 = z118;
                z7 = z119;
                modifier3 = modifier14;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RowsKt.RadioRow$lambda$33(title, z, onClick, str9, z6, z7, textStyle2, function7, modifier3, str10, function6, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= CpioConstants.C_ISBLK;
        i7 = i3 & 32;
        if (i7 != 0) {
            i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            z4 = z3;
        } else {
            z4 = z3;
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(z4)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i4 |= i8;
            }
        }
        i9 = i3 & 64;
        if (i9 != 0) {
            i4 |= 1572864;
        } else if ((i & 1572864) == 0) {
            if (composerStartRestartGroup.changed(textStyle)) {
                i10 = 1048576;
            } else {
                i10 = 524288;
            }
            i4 |= i10;
        }
        i11 = i3 & 128;
        if (i11 != 0) {
            i4 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerStartRestartGroup.changedInstance(function2)) {
                i12 = 8388608;
            } else {
                i12 = 4194304;
            }
            i4 |= i12;
        }
        i13 = i3 & 256;
        if (i13 != 0) {
            i4 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerStartRestartGroup.changed(modifier)) {
                i14 = 67108864;
            } else {
                i14 = 33554432;
            }
            i4 |= i14;
        }
        i15 = i3 & 512;
        if (i15 != 0) {
            i4 |= LZMA2Options.DICT_SIZE_MAX;
        } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
            if (composerStartRestartGroup.changed(str2)) {
                i16 = 536870912;
            } else {
                i16 = 268435456;
            }
            i4 |= i16;
        }
        i17 = i3 & 1024;
        if (i17 != 0) {
            if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i20 = i2 | i19;
            } else {
                i18 = i2;
            }
            if ((i4 & 306783379) == 306783378) {
                if (i22 != 0) {
                    str3 = null;
                } else {
                    str3 = str;
                }
                if (i5 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if (i9 != 0) {
                    body = MikaType.INSTANCE.getBody();
                } else {
                    body = textStyle;
                }
                if (i11 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i15 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i17 != 0) {
                    lambda$122641384$app_release = ComposableSingletons$RowsKt.INSTANCE.getLambda$122641384$app_release();
                } else {
                    lambda$122641384$app_release = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(930244842, i4, i18, "com.wangzan101.mika.ui.components.RadioRow (Rows.kt:232)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                int i2115 = i4 & 14;
                boolean zRememberCardNote12 = SurfacesKt.rememberCardNote(title, str4, Boolean.valueOf(z), composerStartRestartGroup, i2115 | ((i4 >> 24) & 112) | ((i4 << 3) & 896), 0);
                String[] strArr12 = new String[2];
                if (str3 != null) {
                    str5 = null;
                } else {
                    str5 = null;
                }
                strArr12[0] = str5;
                if (str4 != null) {
                    str6 = null;
                } else {
                    str6 = null;
                }
                strArr12[1] = str6;
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr12), StringUtils.LF, null, null, 0, null, null, 62, null);
                if (strJoinToString$default.length() == 0) {
                    strJoinToString$default = null;
                }
                str7 = strJoinToString$default;
                Modifier modifier15 = modifier2;
                Modifier modifierM685paddingVpY3zN4$default113 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(SelectableKt.m936selectableXHw0xAI(m9162topHairlineEnRY0Kc(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), z5, Dp.m6302constructorimpl(50), colors.getHair()), z, z4, Role.m5590boximpl(Role.INSTANCE.m5601getRadioButtono7Vup1c()), onClick), Dp.m6302constructorimpl(56), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                Alignment.Vertical centerVertically12 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_15 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy12 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_15, centerVertically12, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap1114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default113);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i2116 = i18;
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap1114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier1114, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance12 = RowScopeInstance.INSTANCE;
                RadioMark(z, z4, composerStartRestartGroup, ((i4 >> 3) & 14) | ((i4 >> 12) & 112), 0);
                Modifier modifierM685paddingVpY3zN4$default114 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance12, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(9), 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy12 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap1115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default114);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                function5 = function4;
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
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap1115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier1115, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance12 = ColumnScopeInstance.INSTANCE;
                if (z4) {
                    ink3 = colors.getInk();
                } else {
                    ink3 = colors.getInk3();
                }
                i21 = i4;
                Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function19 = lambda$122641384$app_release;
                boolean z1110 = z5;
                boolean z1111 = z4;
                TextKt.m2375Text4IGK_g(title, (Modifier) null, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body, composerStartRestartGroup, i2115, i4 & 3670016, 65530);
                composer2 = composerStartRestartGroup;
                composer2.startReplaceGroup(-923249541);
                str8 = str7;
                if (str8 != null) {
                    TextKt.m2375Text4IGK_g(str7, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 48, 1572864, 65528);
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-923245744);
                if (function5 != null) {
                    Modifier modifierM687paddingqDBjuR0$default12 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null);
                    ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy12 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap1116 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1116 = ComposedModifierKt.materializeModifier(composer2, modifierM687paddingqDBjuR0$default12);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor3);
                    } else {
                        composer2.useNode();
                    }
                    composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer2);
                    Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap1116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl3.getInserting()) {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    } else {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier1116, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.INSTANCE;
                    function5.invoke(composer2, Integer.valueOf((i21 >> 21) & 14));
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                function19.invoke(rowScopeInstance12, composer2, Integer.valueOf(6 | ((i2116 << 3) & 112)));
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function6 = function19;
                function7 = function5;
                str9 = str3;
                textStyle2 = body;
                str10 = str4;
                z6 = z1110;
                z7 = z1111;
                modifier3 = modifier15;
            } else {
                if (i22 != 0) {
                    str3 = null;
                } else {
                    str3 = str;
                }
                if (i5 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if (i9 != 0) {
                    body = MikaType.INSTANCE.getBody();
                } else {
                    body = textStyle;
                }
                if (i11 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i15 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i17 != 0) {
                    lambda$122641384$app_release = ComposableSingletons$RowsKt.INSTANCE.getLambda$122641384$app_release();
                } else {
                    lambda$122641384$app_release = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(930244842, i4, i18, "com.wangzan101.mika.ui.components.RadioRow (Rows.kt:232)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                int i2117 = i4 & 14;
                boolean zRememberCardNote13 = SurfacesKt.rememberCardNote(title, str4, Boolean.valueOf(z), composerStartRestartGroup, i2117 | ((i4 >> 24) & 112) | ((i4 << 3) & 896), 0);
                String[] strArr13 = new String[2];
                if (str3 != null) {
                    str5 = null;
                } else {
                    str5 = null;
                }
                strArr13[0] = str5;
                if (str4 != null) {
                    str6 = null;
                } else {
                    str6 = null;
                }
                strArr13[1] = str6;
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr13), StringUtils.LF, null, null, 0, null, null, 62, null);
                if (strJoinToString$default.length() == 0) {
                    strJoinToString$default = null;
                }
                str7 = strJoinToString$default;
                Modifier modifier16 = modifier2;
                Modifier modifierM685paddingVpY3zN4$default115 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(SelectableKt.m936selectableXHw0xAI(m9162topHairlineEnRY0Kc(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), z5, Dp.m6302constructorimpl(50), colors.getHair()), z, z4, Role.m5590boximpl(Role.INSTANCE.m5601getRadioButtono7Vup1c()), onClick), Dp.m6302constructorimpl(56), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                Alignment.Vertical centerVertically13 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_16 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy13 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_16, centerVertically13, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap1117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default115);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i2118 = i18;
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap1117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier1117, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance13 = RowScopeInstance.INSTANCE;
                RadioMark(z, z4, composerStartRestartGroup, ((i4 >> 3) & 14) | ((i4 >> 12) & 112), 0);
                Modifier modifierM685paddingVpY3zN4$default116 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance13, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(9), 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy13 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap1118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default116);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                function5 = function4;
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
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap1118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier1118, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance13 = ColumnScopeInstance.INSTANCE;
                if (z4) {
                    ink3 = colors.getInk();
                } else {
                    ink3 = colors.getInk3();
                }
                i21 = i4;
                Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function110 = lambda$122641384$app_release;
                boolean z1112 = z5;
                boolean z1113 = z4;
                TextKt.m2375Text4IGK_g(title, (Modifier) null, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body, composerStartRestartGroup, i2117, i4 & 3670016, 65530);
                composer2 = composerStartRestartGroup;
                composer2.startReplaceGroup(-923249541);
                str8 = str7;
                if (str8 != null) {
                    TextKt.m2375Text4IGK_g(str7, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 48, 1572864, 65528);
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-923245744);
                if (function5 != null) {
                    Modifier modifierM687paddingqDBjuR0$default13 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null);
                    ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy13 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap1119 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1119 = ComposedModifierKt.materializeModifier(composer2, modifierM687paddingqDBjuR0$default13);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor3);
                    } else {
                        composer2.useNode();
                    }
                    composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer2);
                    Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap1119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl3.getInserting()) {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    } else {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier1119, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.INSTANCE;
                    function5.invoke(composer2, Integer.valueOf((i21 >> 21) & 14));
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                function110.invoke(rowScopeInstance13, composer2, Integer.valueOf(6 | ((i2118 << 3) & 112)));
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function6 = function110;
                function7 = function5;
                str9 = str3;
                textStyle2 = body;
                str10 = str4;
                z6 = z1112;
                z7 = z1113;
                modifier3 = modifier16;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RowsKt.RadioRow$lambda$33(title, z, onClick, str9, z6, z7, textStyle2, function7, modifier3, str10, function6, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i20 = i2 | 6;
        i18 = i20;
        if ((i4 & 306783379) == 306783378) {
            if (i22 != 0) {
                str3 = null;
            } else {
                str3 = str;
            }
            if (i5 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            if (i7 != 0) {
                z4 = true;
            }
            if (i9 != 0) {
                body = MikaType.INSTANCE.getBody();
            } else {
                body = textStyle;
            }
            if (i11 != 0) {
                function4 = null;
            } else {
                function4 = function2;
            }
            if (i13 != 0) {
                modifier2 = Modifier.INSTANCE;
            } else {
                modifier2 = modifier;
            }
            if (i15 != 0) {
                str4 = null;
            } else {
                str4 = str2;
            }
            if (i17 != 0) {
                lambda$122641384$app_release = ComposableSingletons$RowsKt.INSTANCE.getLambda$122641384$app_release();
            } else {
                lambda$122641384$app_release = function3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(930244842, i4, i18, "com.wangzan101.mika.ui.components.RadioRow (Rows.kt:232)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            int i2119 = i4 & 14;
            boolean zRememberCardNote14 = SurfacesKt.rememberCardNote(title, str4, Boolean.valueOf(z), composerStartRestartGroup, i2119 | ((i4 >> 24) & 112) | ((i4 << 3) & 896), 0);
            String[] strArr14 = new String[2];
            if (str3 != null) {
                str5 = null;
            } else {
                str5 = null;
            }
            strArr14[0] = str5;
            if (str4 != null) {
                str6 = null;
            } else {
                str6 = null;
            }
            strArr14[1] = str6;
            strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr14), StringUtils.LF, null, null, 0, null, null, 62, null);
            if (strJoinToString$default.length() == 0) {
                strJoinToString$default = null;
            }
            str7 = strJoinToString$default;
            Modifier modifier17 = modifier2;
            Modifier modifierM685paddingVpY3zN4$default117 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(SelectableKt.m936selectableXHw0xAI(m9162topHairlineEnRY0Kc(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), z5, Dp.m6302constructorimpl(50), colors.getHair()), z, z4, Role.m5590boximpl(Role.INSTANCE.m5601getRadioButtono7Vup1c()), onClick), Dp.m6302constructorimpl(56), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
            Alignment.Vertical centerVertically14 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_17 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy14 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_17, centerVertically14, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap11110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier11110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default117);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i21110 = i18;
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap11110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier11110, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance14 = RowScopeInstance.INSTANCE;
            RadioMark(z, z4, composerStartRestartGroup, ((i4 >> 3) & 14) | ((i4 >> 12) & 112), 0);
            Modifier modifierM685paddingVpY3zN4$default118 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance14, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(9), 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy14 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap11111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier11111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default118);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            function5 = function4;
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
            composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap11111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl2.getInserting()) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            } else {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier11111, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance14 = ColumnScopeInstance.INSTANCE;
            if (z4) {
                ink3 = colors.getInk();
            } else {
                ink3 = colors.getInk3();
            }
            i21 = i4;
            Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function111 = lambda$122641384$app_release;
            boolean z1114 = z5;
            boolean z1115 = z4;
            TextKt.m2375Text4IGK_g(title, (Modifier) null, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body, composerStartRestartGroup, i2119, i4 & 3670016, 65530);
            composer2 = composerStartRestartGroup;
            composer2.startReplaceGroup(-923249541);
            str8 = str7;
            if (str8 != null) {
                TextKt.m2375Text4IGK_g(str7, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 48, 1572864, 65528);
            }
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(-923245744);
            if (function5 != null) {
                Modifier modifierM687paddingqDBjuR0$default14 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null);
                ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy14 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap11112 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11112 = ComposedModifierKt.materializeModifier(composer2, modifierM687paddingqDBjuR0$default14);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor3);
                } else {
                    composer2.useNode();
                }
                composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer2);
                Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap11112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl3.getInserting()) {
                    composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                } else {
                    composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier11112, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.INSTANCE;
                function5.invoke(composer2, Integer.valueOf((i21 >> 21) & 14));
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            function111.invoke(rowScopeInstance14, composer2, Integer.valueOf(6 | ((i21110 << 3) & 112)));
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function6 = function111;
            function7 = function5;
            str9 = str3;
            textStyle2 = body;
            str10 = str4;
            z6 = z1114;
            z7 = z1115;
            modifier3 = modifier17;
        } else {
            if (i22 != 0) {
                str3 = null;
            } else {
                str3 = str;
            }
            if (i5 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            if (i7 != 0) {
                z4 = true;
            }
            if (i9 != 0) {
                body = MikaType.INSTANCE.getBody();
            } else {
                body = textStyle;
            }
            if (i11 != 0) {
                function4 = null;
            } else {
                function4 = function2;
            }
            if (i13 != 0) {
                modifier2 = Modifier.INSTANCE;
            } else {
                modifier2 = modifier;
            }
            if (i15 != 0) {
                str4 = null;
            } else {
                str4 = str2;
            }
            if (i17 != 0) {
                lambda$122641384$app_release = ComposableSingletons$RowsKt.INSTANCE.getLambda$122641384$app_release();
            } else {
                lambda$122641384$app_release = function3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(930244842, i4, i18, "com.wangzan101.mika.ui.components.RadioRow (Rows.kt:232)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            int i21111 = i4 & 14;
            boolean zRememberCardNote15 = SurfacesKt.rememberCardNote(title, str4, Boolean.valueOf(z), composerStartRestartGroup, i21111 | ((i4 >> 24) & 112) | ((i4 << 3) & 896), 0);
            String[] strArr15 = new String[2];
            if (str3 != null) {
                str5 = null;
            } else {
                str5 = null;
            }
            strArr15[0] = str5;
            if (str4 != null) {
                str6 = null;
            } else {
                str6 = null;
            }
            strArr15[1] = str6;
            strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr15), StringUtils.LF, null, null, 0, null, null, 62, null);
            if (strJoinToString$default.length() == 0) {
                strJoinToString$default = null;
            }
            str7 = strJoinToString$default;
            Modifier modifier18 = modifier2;
            Modifier modifierM685paddingVpY3zN4$default119 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.m716heightInVpY3zN4$default(SelectableKt.m936selectableXHw0xAI(m9162topHairlineEnRY0Kc(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), z5, Dp.m6302constructorimpl(50), colors.getHair()), z, z4, Role.m5590boximpl(Role.INSTANCE.m5601getRadioButtono7Vup1c()), onClick), Dp.m6302constructorimpl(56), 0.0f, 2, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
            Alignment.Vertical centerVertically15 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_18 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy15 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_18, centerVertically15, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap11113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier11113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default119);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i21112 = i18;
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap11113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier11113, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance15 = RowScopeInstance.INSTANCE;
            RadioMark(z, z4, composerStartRestartGroup, ((i4 >> 3) & 14) | ((i4 >> 12) & 112), 0);
            Modifier modifierM685paddingVpY3zN4$default1110 = PaddingKt.m685paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance15, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(9), 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy15 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap11114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier11114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default1110);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            function5 = function4;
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
            composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap11114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl2.getInserting()) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            } else {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier11114, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance15 = ColumnScopeInstance.INSTANCE;
            if (z4) {
                ink3 = colors.getInk();
            } else {
                ink3 = colors.getInk3();
            }
            i21 = i4;
            Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function112 = lambda$122641384$app_release;
            boolean z1116 = z5;
            boolean z1117 = z4;
            TextKt.m2375Text4IGK_g(title, (Modifier) null, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body, composerStartRestartGroup, i21111, i4 & 3670016, 65530);
            composer2 = composerStartRestartGroup;
            composer2.startReplaceGroup(-923249541);
            str8 = str7;
            if (str8 != null) {
                TextKt.m2375Text4IGK_g(str7, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 48, 1572864, 65528);
            }
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(-923245744);
            if (function5 != null) {
                Modifier modifierM687paddingqDBjuR0$default15 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null);
                ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy15 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap11115 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11115 = ComposedModifierKt.materializeModifier(composer2, modifierM687paddingqDBjuR0$default15);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor3);
                } else {
                    composer2.useNode();
                }
                composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer2);
                Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap11115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl3.getInserting()) {
                    composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                } else {
                    composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier11115, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.INSTANCE;
                function5.invoke(composer2, Integer.valueOf((i21 >> 21) & 14));
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            function112.invoke(rowScopeInstance15, composer2, Integer.valueOf(6 | ((i21112 << 3) & 112)));
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function6 = function112;
            function7 = function5;
            str9 = str3;
            textStyle2 = body;
            str10 = str4;
            z6 = z1116;
            z7 = z1117;
            modifier3 = modifier18;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RowsKt.RadioRow$lambda$33(title, z, onClick, str9, z6, z7, textStyle2, function7, modifier3, str10, function6, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void RadioMark(final boolean z, final boolean z2, Composer composer, final int i, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(1220580686);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
        }
        if ((i3 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (i4 != 0) {
                z2 = true;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1220580686, i3, -1, "com.wangzan101.mika.ui.components.RadioMark (Rows.kt:256)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            if (z && z2) {
                composerStartRestartGroup.startReplaceGroup(1126236221);
                ProvidableCompositionLocal<Boolean> localPlainList = SurfacesKt.getLocalPlainList();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localPlainList);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierM237backgroundbw27NRU = BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(22)), ((Boolean) objConsume).booleanValue() ? colors.getInk() : colors.getAccent(), RoundedCornerShapeKt.getCircleShape());
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM237backgroundbw27NRU);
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
                Modifier modifierM728size3ABfNKs = SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(10));
                ProvidableCompositionLocal<Boolean> localPlainList2 = SurfacesKt.getLocalPlainList();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localPlainList2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(modifierM728size3ABfNKs, ((Boolean) objConsume2).booleanValue() ? colors.getSurface() : colors.getOnAccent(), RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1126574183);
                BoxKt.Box(BorderKt.m249borderxT4_qwU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(22)), Dp.m6302constructorimpl((float) 1.6d), colors.getHair(), RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RowsKt.RadioMark$lambda$35(z, z2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v5 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    /* JADX INFO: renamed from: InputRow-zpcZPOU, reason: not valid java name */
    public static final void m9160InputRowzpcZPOU(java.lang.String r85, java.lang.String r86, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r87, java.lang.String r88, boolean r89, int r90, boolean r91, float r92, androidx.compose.ui.Modifier r93, kotlin.jvm.functions.Function0<kotlin.Unit> r94, java.lang.String r95, androidx.compose.ui.Modifier r96, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r97, androidx.compose.runtime.Composer r98, int r99, int r100, int r101) {
        /*
            Method dump skipped, instruction units count: 1744
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.ui.components.RowsKt.m9160InputRowzpcZPOU(java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, java.lang.String, boolean, int, boolean, float, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0079  */
    /* JADX WARN: Code duplicated, block: B:42:0x007f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0086  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:57:0x011d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0129  */
    /* JADX WARN: Code duplicated, block: B:61:0x012d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0152  */
    /* JADX WARN: Code duplicated, block: B:66:0x0160  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    public static final void FieldClearButton(final String description, final Function0<Unit> onClick, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Modifier modifier3;
        boolean z;
        Object objRememberedValue;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(-594755287);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(description) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onClick) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            i4 = i3;
            if ((i4 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                if (i5 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-594755287, i4, -1, "com.wangzan101.mika.ui.components.FieldClearButton (Rows.kt:316)");
                }
                Modifier modifierClip = ClipKt.clip(SizeKt.m728size3ABfNKs(modifier3, Dp.m6302constructorimpl(30)), RoundedCornerShapeKt.getCircleShape());
                Role roleM5590boximpl = Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c());
                composerStartRestartGroup.startReplaceGroup(5004770);
                if ((i4 & 112) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RowsKt.FieldClearButton$lambda$41$lambda$40(onClick);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(modifierClip, false, description, roleM5590boximpl, (Function0) objRememberedValue, 1, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM271clickableXHw0xAI$default);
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
                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getClose(), description, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), composerStartRestartGroup, ((i4 << 3) & 112) | 390, 0);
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
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RowsKt.FieldClearButton$lambda$43(description, onClick, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        i4 = i3;
        if ((i4 & 147) == 146) {
            if (i5 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-594755287, i4, -1, "com.wangzan101.mika.ui.components.FieldClearButton (Rows.kt:316)");
            }
            Modifier modifierClip2 = ClipKt.clip(SizeKt.m728size3ABfNKs(modifier3, Dp.m6302constructorimpl(30)), RoundedCornerShapeKt.getCircleShape());
            Role roleM5590boximpl2 = Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c());
            composerStartRestartGroup.startReplaceGroup(5004770);
            if ((i4 & 112) == 32) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RowsKt.FieldClearButton$lambda$41$lambda$40(onClick);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RowsKt.FieldClearButton$lambda$41$lambda$40(onClick);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierM271clickableXHw0xAI$default2 = ClickableKt.m271clickableXHw0xAI$default(modifierClip2, false, description, roleM5590boximpl2, (Function0) objRememberedValue, 1, null);
            Alignment center2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM271clickableXHw0xAI$default2);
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
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getClose(), description, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), composerStartRestartGroup, ((i4 << 3) & 112) | 390, 0);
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
            if (i5 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-594755287, i4, -1, "com.wangzan101.mika.ui.components.FieldClearButton (Rows.kt:316)");
            }
            Modifier modifierClip3 = ClipKt.clip(SizeKt.m728size3ABfNKs(modifier3, Dp.m6302constructorimpl(30)), RoundedCornerShapeKt.getCircleShape());
            Role roleM5590boximpl3 = Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c());
            composerStartRestartGroup.startReplaceGroup(5004770);
            if ((i4 & 112) == 32) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RowsKt.FieldClearButton$lambda$41$lambda$40(onClick);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RowsKt.FieldClearButton$lambda$41$lambda$40(onClick);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierM271clickableXHw0xAI$default3 = ClickableKt.m271clickableXHw0xAI$default(modifierClip3, false, description, roleM5590boximpl3, (Function0) objRememberedValue, 1, null);
            Alignment center3 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM271clickableXHw0xAI$default3);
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
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getClose(), description, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), composerStartRestartGroup, ((i4 << 3) & 112) | 390, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RowsKt.FieldClearButton$lambda$43(description, onClick, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FieldClearButton$lambda$41$lambda$40(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: Hairline-kHDZbjc, reason: not valid java name */
    public static final void m9158HairlinekHDZbjc(final float f, Composer composer, final int i, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1480313752);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i3 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (i4 != 0) {
                f = TextStartWithIcon;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1480313752, i3, -1, "com.wangzan101.mika.ui.components.Hairline (Rows.kt:328)");
            }
            BoxKt.Box(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.m714height3ABfNKs(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f, 0.0f, 0.0f, 0.0f, 14, null), Dp.m6302constructorimpl((float) 0.5d)), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getHair(), null, 2, null), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.RowsKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RowsKt.Hairline_kHDZbjc$lambda$44(f, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit topHairline_EnRY0Kc$lambda$16(long j, float f, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        float f2 = drawBehind.mo375toPx0680j_4(Dp.m6302constructorimpl((float) 0.25d));
        DrawScope.m4384drawLineNGM6Ib0$default(drawBehind, j, OffsetKt.Offset(drawBehind.mo375toPx0680j_4(f), f2), OffsetKt.Offset(Size.m3670getWidthimpl(drawBehind.mo4398getSizeNHjbRc()), f2), drawBehind.mo375toPx0680j_4(Dp.m6302constructorimpl((float) 0.5d)), 0, null, 0.0f, null, 0, 496, null);
        return Unit.INSTANCE;
    }
}
