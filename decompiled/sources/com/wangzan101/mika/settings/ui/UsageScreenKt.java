package com.wangzan101.mika.settings.ui;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DatePickerDialog_androidKt;
import androidx.compose.material3.DateRangePickerKt;
import androidx.compose.material3.DateRangePickerState;
import androidx.compose.material3.SelectableDates;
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
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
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
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.model.usage.ProviderUsage;
import com.wangzan101.mika.core.model.usage.UsageBucket;
import com.wangzan101.mika.core.model.usage.UsageLedger;
import com.wangzan101.mika.core.model.usage.UsageRange;
import com.wangzan101.mika.core.model.usage.UsageReport;
import com.wangzan101.mika.core.model.usage.UsageTotals;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.chrono.ChronoLocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: UsageScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a+\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\b\u001aw\u0010\t\u001a\u00020\u00012\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0014\u0010\u0015\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00010\u00132\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\u0016\u001a\u001d\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002¢\u0006\u0002\u0010\u001d\u001a\u0015\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020 H\u0003¢\u0006\u0002\u0010!\u001a%\u0010$\u001a\u00020\u00012\u0006\u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020(H\u0003¢\u0006\u0002\u0010)\u001a0\u0010*\u001a\u00020\u00012\u0006\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00112\u0011\u0010-\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b.H\u0003¢\u0006\u0002\u0010/\u001a\r\u00101\u001a\u00020\u0001H\u0003¢\u0006\u0002\u00102\u001au\u00103\u001a\u00020\u00012\u0006\u00104\u001a\u00020\u00112\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u00020\u00182\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\b\b\u0002\u0010?\u001a\u0002062\b\b\u0002\u0010@\u001a\u0002062\u0010\b\u0002\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u0006\u0010B\u001a\u00020\u0011H\u0003¢\u0006\u0004\bC\u0010D\u001a=\u0010K\u001a\u00020\u00012\u0006\u0010L\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u0002062\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010M\u001a\u0002062\u0006\u0010B\u001a\u00020\u0011H\u0003¢\u0006\u0002\u0010N\u001a'\u0010P\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010Q\u001a\u001f\u0010R\u001a\u00020\u00012\u0006\u00108\u001a\u00020\u00182\u0006\u00104\u001a\u00020\u0011H\u0003¢\u0006\u0004\bS\u0010T\u001a\u001d\u0010V\u001a\u00020\u00012\u0006\u0010L\u001a\u00020\u00112\u0006\u0010'\u001a\u00020(H\u0003¢\u0006\u0002\u0010W\u001a7\u0010Y\u001a\u00020\u00012\u0006\u0010Z\u001a\u00020[2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020_2\u0006\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0004\b`\u0010a\u001aQ\u0010d\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010e\u001a\u0004\u0018\u00010\u000f2\b\u0010f\u001a\u0004\u0018\u00010\u000f2\u0018\u0010g\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010h2\f\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010j\"\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u00100\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010E\u001a\u00020FX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010G\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010H\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010I\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010J\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010O\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010U\u001a\u00020FX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010X\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010b\u001a\u00020FX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010c\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006k²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u008e\u0002²\u0006\f\u0010l\u001a\u0004\u0018\u00010<X\u008a\u008e\u0002²\u0006\f\u0010m\u001a\u0004\u0018\u00010<X\u008a\u008e\u0002²\u0006\n\u0010n\u001a\u000206X\u008a\u008e\u0002²\u0006\f\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u008a\u008e\u0002²\u0006\n\u0010o\u001a\u00020<X\u008a\u0084\u0002²\u0006\u0010\u0010p\u001a\b\u0012\u0004\u0012\u00020r0qX\u008a\u0084\u0002²\u0006\f\u0010\n\u001a\u0004\u0018\u00010\u000bX\u008a\u0084\u0002²\u0006\f\u0010s\u001a\u0004\u0018\u00010]X\u008a\u008e\u0002"}, d2 = {"UsageScreen", "", "ledger", "Lcom/wangzan101/mika/core/model/usage/UsageLedger;", "store", "Lcom/wangzan101/mika/settings/ProviderStore;", "onBack", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/core/model/usage/UsageLedger;Lcom/wangzan101/mika/settings/ProviderStore;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "UsageContent", "report", "Lcom/wangzan101/mika/core/model/usage/UsageReport;", "preset", "Lcom/wangzan101/mika/settings/ui/UsagePreset;", "today", "Ljava/time/LocalDate;", UiStates.SELECTED, "", "onPreset", "Lkotlin/Function1;", "onPickCustom", "onSelect", "(Lcom/wangzan101/mika/core/model/usage/UsageReport;Lcom/wangzan101/mika/settings/ui/UsagePreset;Ljava/time/LocalDate;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "seriesColor", "Landroidx/compose/ui/graphics/Color;", "c", "Lcom/wangzan101/mika/ui/theme/MikaColors;", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/core/model/usage/ProviderUsage;", "(Lcom/wangzan101/mika/ui/theme/MikaColors;Lcom/wangzan101/mika/core/model/usage/ProviderUsage;)J", "TotalsCard", "t", "Lcom/wangzan101/mika/core/model/usage/UsageTotals;", "(Lcom/wangzan101/mika/core/model/usage/UsageTotals;Landroidx/compose/runtime/Composer;I)V", "TotalStyle", "Landroidx/compose/ui/text/TextStyle;", "Stat", "label", "value", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "ChartCard", TerminalActivity.EXTRA_TITLE, "hint", "content", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "CardTitle", "EmptyCard", "(Landroidx/compose/runtime/Composer;I)V", "RankRow", "name", "mono", "", "muted", "color", "fraction", "", "tokens", "", "share", "", "dim", "bold", "onClick", "tag", "RankRow-lUalfw8", "(Ljava/lang/String;ZZJFJDZZLkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/Composer;III)V", "RowShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "RankText", "RankMono", "RankValue", "RankShare", "UsageChip", "text", "deleted", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;ZLjava/lang/String;Landroidx/compose/runtime/Composer;II)V", "ChipText", "TrendChart", "(Lcom/wangzan101/mika/core/model/usage/UsageReport;Ljava/lang/String;Ljava/time/LocalDate;Landroidx/compose/runtime/Composer;I)V", "LegendItem", "LegendItem-Iv8Zu3U", "(JLjava/lang/String;Landroidx/compose/runtime/Composer;I)V", "LegendShape", "GridLabel", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "GridText", "TrendTip", "b", "Lcom/wangzan101/mika/core/model/usage/UsageBucket;", "index", "", "gutter", "Landroidx/compose/ui/unit/Dp;", "TrendTip--jt2gSs", "(Lcom/wangzan101/mika/core/model/usage/UsageBucket;Lcom/wangzan101/mika/core/model/usage/UsageReport;IFLjava/time/LocalDate;Landroidx/compose/runtime/Composer;I)V", "TipShape", "TipText", "UsageRangePicker", MainScreenWatch.KEY_FROM, "to", "onPicked", "Lkotlin/Function2;", "onDismiss", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_release", "customFrom", "customTo", "picking", "version", "live", "", "Lcom/wangzan101/mika/settings/Provider;", "tapped"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UsageScreenKt {
    private static final TextStyle CardTitle;
    private static final TextStyle ChipText;
    private static final TextStyle GridText;
    private static final RoundedCornerShape LegendShape;
    private static final TextStyle RankMono;
    private static final TextStyle RankShare;
    private static final TextStyle RankText;
    private static final TextStyle RankValue;
    private static final RoundedCornerShape RowShape;
    private static final RoundedCornerShape TipShape;
    private static final TextStyle TipText;
    private static final TextStyle TotalStyle = MikaType.INSTANCE.getDisplay();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChartCard$lambda$43(String str, String str2, Function2 function2, int i, Composer composer, int i2) {
        ChartCard(str, str2, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyCard$lambda$44(int i, Composer composer, int i2) {
        EmptyCard(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GridLabel$lambda$88(String str, Modifier modifier, int i, Composer composer, int i2) {
        GridLabel(str, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LegendItem_Iv8Zu3U$lambda$87(long j, String str, int i, Composer composer, int i2) {
        m8685LegendItemIv8Zu3U(j, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RankRow_lUalfw8$lambda$52(String str, boolean z, boolean z2, long j, float f, long j2, double d, boolean z3, boolean z4, Function0 function0, String str2, int i, int i2, int i3, Composer composer, int i4) {
        m8686RankRowlUalfw8(str, z, z2, j, f, j2, d, z3, z4, function0, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Stat$lambda$42(String str, String str2, Modifier modifier, int i, Composer composer, int i2) {
        Stat(str, str2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TotalsCard$lambda$40(UsageTotals usageTotals, int i, Composer composer, int i2) {
        TotalsCard(usageTotals, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TrendChart$lambda$55(UsageReport usageReport, String str, LocalDate localDate, int i, Composer composer, int i2) {
        TrendChart(usageReport, str, localDate, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TrendChart$lambda$85(UsageReport usageReport, String str, LocalDate localDate, int i, Composer composer, int i2) {
        TrendChart(usageReport, str, localDate, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TrendTip__jt2gSs$lambda$96(UsageBucket usageBucket, UsageReport usageReport, int i, float f, LocalDate localDate, int i2, Composer composer, int i3) {
        m8687TrendTipjt2gSs(usageBucket, usageReport, i, f, localDate, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UsageChip$lambda$54(String str, boolean z, Function0 function0, boolean z2, String str2, int i, int i2, Composer composer, int i3) {
        UsageChip(str, z, function0, z2, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UsageContent$lambda$38(UsageReport usageReport, UsagePreset usagePreset, LocalDate localDate, String str, Function1 function1, Function0 function0, Function1 function2, Function0 function3, int i, Composer composer, int i2) {
        UsageContent(usageReport, usagePreset, localDate, str, function1, function0, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UsageRangePicker$lambda$99(LocalDate localDate, LocalDate localDate2, LocalDate localDate3, Function2 function2, Function0 function0, int i, Composer composer, int i2) {
        UsageRangePicker(localDate, localDate2, localDate3, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UsageScreen$lambda$37(UsageLedger usageLedger, ProviderStore providerStore, Function0 function0, int i, Composer composer, int i2) {
        UsageScreen(usageLedger, providerStore, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void UsageScreen(final UsageLedger ledger, final ProviderStore store, Function0<Unit> onBack, Composer composer, int i) {
        int i2;
        Continuation continuation;
        Composer composer2;
        final int i3;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(ledger, "ledger");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1199104210);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(ledger) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(store) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 256 : 128;
        }
        int i4 = i2;
        if ((i4 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1199104210, i4, -1, "com.wangzan101.mika.settings.ui.UsageScreen (UsageScreen.kt:269)");
            }
            Object[] objArr = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UsageScreenKt.UsageScreen$lambda$1$lambda$0();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            Object[] objArr2 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UsageScreenKt.UsageScreen$lambda$5$lambda$4();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
            Object[] objArr3 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UsageScreenKt.UsageScreen$lambda$9$lambda$8();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState3 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr3, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            Object[] objArr4 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UsageScreenKt.UsageScreen$lambda$16$lambda$15();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState5 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr4, (Saver) null, (String) null, (Function0) objRememberedValue5, composerStartRestartGroup, 3072, 6);
            State stateCollectAsState = SnapshotStateKt.collectAsState(ledger.getVersion(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(store.getProviders(), null, composerStartRestartGroup, 0, 1);
            UsagePreset usagePresetUsageScreen$lambda$2 = UsageScreen$lambda$2(mutableState);
            Long lUsageScreen$lambda$6 = UsageScreen$lambda$6(mutableState2);
            LocalDate localDateOfEpochDay = lUsageScreen$lambda$6 != null ? LocalDate.ofEpochDay(lUsageScreen$lambda$6.longValue()) : null;
            Long lUsageScreen$lambda$10 = UsageScreen$lambda$10(mutableState3);
            UsageRange usageRangeRange = usagePresetUsageScreen$lambda$2.range(localDateOfEpochDay, lUsageScreen$lambda$10 != null ? LocalDate.ofEpochDay(lUsageScreen$lambda$10.longValue()) : null);
            ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
            Long lValueOf = Long.valueOf(UsageScreen$lambda$19(stateCollectAsState));
            List<Provider> listUsageScreen$lambda$20 = UsageScreen$lambda$20(stateCollectAsState2);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(ledger) | composerStartRestartGroup.changedInstance(usageRangeRange) | composerStartRestartGroup.changedInstance(zoneIdSystemDefault) | composerStartRestartGroup.changed(stateCollectAsState2);
            UsageScreenKt$UsageScreen$report$2$1 usageScreenKt$UsageScreen$report$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || usageScreenKt$UsageScreen$report$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                continuation = null;
                usageScreenKt$UsageScreen$report$2$1RememberedValue = new UsageScreenKt$UsageScreen$report$2$1(ledger, usageRangeRange, zoneIdSystemDefault, stateCollectAsState2, null);
                composerStartRestartGroup.updateRememberedValue(usageScreenKt$UsageScreen$report$2$1RememberedValue);
            } else {
                continuation = null;
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateProduceState = SnapshotStateKt.produceState(null, lValueOf, usageRangeRange, listUsageScreen$lambda$20, (Function2) usageScreenKt$UsageScreen$report$2$1RememberedValue, composerStartRestartGroup, 6);
            UsageReport usageReportUsageScreen$lambda$23 = UsageScreen$lambda$23(stateProduceState);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged = composerStartRestartGroup.changed(stateProduceState) | composerStartRestartGroup.changed(mutableState5);
            UsageScreenKt$UsageScreen$1$1 usageScreenKt$UsageScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || usageScreenKt$UsageScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                usageScreenKt$UsageScreen$1$1RememberedValue = new UsageScreenKt$UsageScreen$1$1(stateProduceState, mutableState5, continuation);
                composerStartRestartGroup.updateRememberedValue(usageScreenKt$UsageScreen$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(usageReportUsageScreen$lambda$23, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) usageScreenKt$UsageScreen$1$1RememberedValue, composerStartRestartGroup, 0);
            UsageReport usageReportUsageScreen$lambda$24 = UsageScreen$lambda$23(stateProduceState);
            UsagePreset usagePresetUsageScreen$lambda$3 = UsageScreen$lambda$2(mutableState);
            LocalDate localDateNow = LocalDate.now(zoneIdSystemDefault);
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            String strUsageScreen$lambda$17 = UsageScreen$lambda$17(mutableState5);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged2 = composerStartRestartGroup.changed(mutableState);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UsageScreenKt.UsageScreen$lambda$26$lambda$25(mutableState4, mutableState, (UsagePreset) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            Function1 function1 = (Function1) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UsageScreenKt.UsageScreen$lambda$28$lambda$27(mutableState4);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            Function0 function2 = (Function0) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged3 = composerStartRestartGroup.changed(mutableState5);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function1() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UsageScreenKt.UsageScreen$lambda$30$lambda$29(mutableState5, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            i3 = i;
            function0 = onBack;
            UsageContent(usageReportUsageScreen$lambda$24, usagePresetUsageScreen$lambda$3, localDateNow, strUsageScreen$lambda$17, function1, function2, (Function1) objRememberedValue8, onBack, composer2, ((i4 << 15) & 29360128) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE);
            if (UsageScreen$lambda$13(mutableState4)) {
                LocalDate localDateNow2 = LocalDate.now(zoneIdSystemDefault);
                Intrinsics.checkNotNullExpressionValue(localDateNow2, "now(...)");
                Long lUsageScreen$lambda$7 = UsageScreen$lambda$6(mutableState2);
                LocalDate localDateOfEpochDay2 = lUsageScreen$lambda$7 != null ? LocalDate.ofEpochDay(lUsageScreen$lambda$7.longValue()) : null;
                Long lUsageScreen$lambda$11 = UsageScreen$lambda$10(mutableState3);
                LocalDate localDateOfEpochDay3 = lUsageScreen$lambda$11 != null ? LocalDate.ofEpochDay(lUsageScreen$lambda$11.longValue()) : null;
                composer2.startReplaceGroup(-1224400529);
                boolean zChanged4 = composer2.changed(mutableState2) | composer2.changed(mutableState3) | composer2.changed(mutableState);
                Object objRememberedValue9 = composer2.rememberedValue();
                if (zChanged4 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function2() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return UsageScreenKt.UsageScreen$lambda$34$lambda$33(mutableState2, mutableState3, mutableState, mutableState4, (LocalDate) obj, (LocalDate) obj2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue9);
                }
                Function2 function3 = (Function2) objRememberedValue9;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(5004770);
                Object objRememberedValue10 = composer2.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UsageScreenKt.UsageScreen$lambda$36$lambda$35(mutableState4);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue10);
                }
                composer2.endReplaceGroup();
                UsageRangePicker(localDateNow2, localDateOfEpochDay2, localDateOfEpochDay3, function3, (Function0) objRememberedValue10, composer2, CpioConstants.C_ISBLK);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
            i3 = i;
            function0 = onBack;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UsageScreenKt.UsageScreen$lambda$37(ledger, store, function0, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState UsageScreen$lambda$1$lambda$0() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(UsagePreset.Week, null, 2, null);
    }

    private static final UsagePreset UsageScreen$lambda$2(MutableState<UsagePreset> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState UsageScreen$lambda$5$lambda$4() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    private static final Long UsageScreen$lambda$6(MutableState<Long> mutableState) {
        return mutableState.getValue();
    }

    private static final Long UsageScreen$lambda$10(MutableState<Long> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState UsageScreen$lambda$9$lambda$8() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    private static final boolean UsageScreen$lambda$13(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void UsageScreen$lambda$14(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState UsageScreen$lambda$16$lambda$15() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String UsageScreen$lambda$17(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UsageScreen$lambda$26$lambda$25(MutableState mutableState, MutableState mutableState2, UsagePreset p) {
        Intrinsics.checkNotNullParameter(p, "p");
        if (p == UsagePreset.Custom) {
            UsageScreen$lambda$14(mutableState, true);
        } else {
            mutableState2.setValue(p);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UsageScreen$lambda$28$lambda$27(MutableState mutableState) {
        UsageScreen$lambda$14(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UsageScreen$lambda$30$lambda$29(MutableState mutableState, String str) {
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UsageScreen$lambda$34$lambda$33(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, LocalDate from, LocalDate to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        mutableState.setValue(Long.valueOf(from.toEpochDay()));
        mutableState2.setValue(Long.valueOf(to.toEpochDay()));
        mutableState3.setValue(UsagePreset.Custom);
        UsageScreen$lambda$14(mutableState4, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UsageScreen$lambda$36$lambda$35(MutableState mutableState) {
        UsageScreen$lambda$14(mutableState, false);
        return Unit.INSTANCE;
    }

    public static final void UsageContent(final UsageReport usageReport, final UsagePreset preset, final LocalDate today, final String str, final Function1<? super UsagePreset, Unit> onPreset, final Function0<Unit> onPickCustom, final Function1<? super String, Unit> onSelect, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(preset, "preset");
        Intrinsics.checkNotNullParameter(today, "today");
        Intrinsics.checkNotNullParameter(onPreset, "onPreset");
        Intrinsics.checkNotNullParameter(onPickCustom, "onPickCustom");
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-336193244);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(usageReport) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(preset.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(today) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onPreset) ? 16384 : 8192;
        }
        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onPickCustom) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onSelect) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 8388608 : 4194304;
        }
        int i3 = i2;
        if ((4793491 & i3) != 4793490 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-336193244, i3, -1, "com.wangzan101.mika.settings.ui.UsageContent (UsageScreen.kt:329)");
            }
            composer2 = composerStartRestartGroup;
            PageKt.PageScaffold(UsageCopy.INSTANCE.getTITLE(), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-634491203, true, new C16551(preset, onPreset, usageReport, str, today, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6), onPickCustom, onSelect), composer2, 54), composer2, ((i3 >> 18) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UsageScreenKt.UsageContent$lambda$38(usageReport, preset, today, str, onPreset, onPickCustom, onSelect, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.UsageScreenKt$UsageContent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UsageScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C16551 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ Function0<Unit> $onPickCustom;
        final /* synthetic */ Function1<UsagePreset, Unit> $onPreset;
        final /* synthetic */ Function1<String, Unit> $onSelect;
        final /* synthetic */ UsagePreset $preset;
        final /* synthetic */ UsageReport $report;
        final /* synthetic */ String $selected;
        final /* synthetic */ LocalDate $today;

        /* JADX WARN: Multi-variable type inference failed */
        C16551(UsagePreset usagePreset, Function1<? super UsagePreset, Unit> function1, UsageReport usageReport, String str, LocalDate localDate, MikaColors mikaColors, Function0<Unit> function0, Function1<? super String, Unit> function2) {
            this.$preset = usagePreset;
            this.$onPreset = function1;
            this.$report = usageReport;
            this.$selected = str;
            this.$today = localDate;
            this.$c = mikaColors;
            this.$onPickCustom = function0;
            this.$onSelect = function2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(Function1 function1, int i) {
            function1.invoke(UsagePreset.getEntries().get(i));
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.UsageScreenKt$UsageContent$1$6, reason: invalid class name */
        /* JADX INFO: compiled from: UsageScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ MikaColors $c;
            final /* synthetic */ Function1<String, Unit> $onSelect;
            final /* synthetic */ String $pick;
            final /* synthetic */ UsageReport $report;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass6(UsageReport usageReport, MikaColors mikaColors, String str, Function1<? super String, Unit> function1) {
                this.$report = usageReport;
                this.$c = mikaColors;
                this.$pick = str;
                this.$onSelect = function1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$4$lambda$3$lambda$2$lambda$1(Function1 function1, String str, ProviderUsage providerUsage) {
                function1.invoke(Intrinsics.areEqual(str, providerUsage.getId()) ? null : providerUsage.getId());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                Composer composer2 = composer;
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-146858267, i, -1, "com.wangzan101.mika.settings.ui.UsageContent.<anonymous>.<anonymous> (UsageScreen.kt:359)");
                }
                Iterator<T> it = this.$report.getProviders().iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                long tokens = ((ProviderUsage) it.next()).getTotals().getTokens();
                while (it.hasNext()) {
                    long tokens2 = ((ProviderUsage) it.next()).getTotals().getTokens();
                    if (tokens < tokens2) {
                        tokens = tokens2;
                    }
                }
                long jCoerceAtLeast = RangesKt.coerceAtLeast(tokens, 1L);
                Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 13, null);
                UsageReport usageReport = this.$report;
                MikaColors mikaColors = this.$c;
                final String str = this.$pick;
                final Function1<String, Unit> function1 = this.$onSelect;
                ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                boolean z = false;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM687paddingqDBjuR0$default);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer2.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                composer2.startReplaceGroup(-1849619724);
                for (final ProviderUsage providerUsage : usageReport.getProviders()) {
                    String strProviderName = UsageCopy.INSTANCE.providerName(providerUsage);
                    boolean deleted = providerUsage.getDeleted();
                    long jSeriesColor = UsageScreenKt.seriesColor(mikaColors, providerUsage);
                    float tokens3 = providerUsage.getTotals().getTokens() / jCoerceAtLeast;
                    long tokens4 = providerUsage.getTotals().getTokens();
                    double share = providerUsage.getShare();
                    boolean z2 = (str == null || Intrinsics.areEqual(str, providerUsage.getId())) ? z : true;
                    boolean zAreEqual = Intrinsics.areEqual(str, providerUsage.getId());
                    composer2.startReplaceGroup(-1746271574);
                    boolean zChanged = composer2.changed(function1) | composer2.changed(str) | composer2.changedInstance(providerUsage);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$UsageContent$1$6$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return UsageScreenKt.C16551.AnonymousClass6.invoke$lambda$4$lambda$3$lambda$2$lambda$1(function1, str, providerUsage);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    composer2 = composer;
                    UsageScreenKt.m8686RankRowlUalfw8(strProviderName, false, deleted, jSeriesColor, tokens3, tokens4, share, z2, zAreEqual, (Function0) objRememberedValue, "usage-rank-provider-" + providerUsage.getId(), composer2, 48, 0, 0);
                    function1 = function1;
                    mikaColors = mikaColors;
                    str = str;
                    jCoerceAtLeast = jCoerceAtLeast;
                    z = z;
                }
                composer.endReplaceGroup();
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

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.UsageScreenKt$UsageContent$1$9, reason: invalid class name */
        /* JADX INFO: compiled from: UsageScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass9 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ MikaColors $c;
            final /* synthetic */ Function1<String, Unit> $onSelect;
            final /* synthetic */ String $pick;
            final /* synthetic */ UsageReport $report;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass9(UsageReport usageReport, String str, Function1<? super String, Unit> function1, MikaColors mikaColors) {
                this.$report = usageReport;
                this.$pick = str;
                this.$onSelect = function1;
                this.$c = mikaColors;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$6$lambda$1$lambda$0(Function1 function1) {
                function1.invoke(null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$6$lambda$5$lambda$4$lambda$3(Function1 function1, ProviderUsage providerUsage) {
                function1.invoke(providerUsage.getId());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(446630404, i, -1, "com.wangzan101.mika.settings.ui.UsageContent.<anonymous>.<anonymous> (UsageScreen.kt:373)");
                }
                Long l = null;
                Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null), 0.0f, Dp.m6302constructorimpl(10), 0.0f, Dp.m6302constructorimpl(4), 5, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8));
                String str = this.$pick;
                final Function1<String, Unit> function1 = this.$onSelect;
                UsageReport usageReport = this.$report;
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM687paddingqDBjuR0$default);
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
                String all = UsageCopy.INSTANCE.getALL();
                boolean z = str == null;
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(function1);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$UsageContent$1$9$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UsageScreenKt.C16551.AnonymousClass9.invoke$lambda$6$lambda$1$lambda$0(function1);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                UsageScreenKt.UsageChip(all, z, (Function0) objRememberedValue, false, "usage-chip-all", composer, CpioConstants.C_ISBLK, 8);
                composer.startReplaceGroup(-473078143);
                for (final ProviderUsage providerUsage : CollectionsKt.sortedWith(usageReport.getProviders(), new Comparator() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$UsageContent$1$9$invoke$lambda$6$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Integer.valueOf(((ProviderUsage) t).getOrder()), Integer.valueOf(((ProviderUsage) t2).getOrder()));
                    }
                })) {
                    String name = providerUsage.getName();
                    boolean zAreEqual = Intrinsics.areEqual(str, providerUsage.getId());
                    composer.startReplaceGroup(-1633490746);
                    boolean zChanged2 = composer.changed(function1) | composer.changedInstance(providerUsage);
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$UsageContent$1$9$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return UsageScreenKt.C16551.AnonymousClass9.invoke$lambda$6$lambda$5$lambda$4$lambda$3(function1, providerUsage);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    }
                    composer.endReplaceGroup();
                    UsageScreenKt.UsageChip(name, zAreEqual, (Function0) objRememberedValue2, providerUsage.getDeleted(), "usage-chip-" + providerUsage.getId(), composer, 0, 0);
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                List<ModelRank> listModelRanking = UsageCopy.INSTANCE.modelRanking(this.$report, this.$pick);
                Iterator<T> it = listModelRanking.iterator();
                if (it.hasNext()) {
                    Long lValueOf = Long.valueOf(((ModelRank) it.next()).getModel().getTotals().getTokens());
                    loop1: while (true) {
                        l = lValueOf;
                        do {
                            if (!it.hasNext()) {
                                break loop1;
                            } else {
                                lValueOf = Long.valueOf(((ModelRank) it.next()).getModel().getTotals().getTokens());
                            }
                        } while (l.compareTo(lValueOf) >= 0);
                    }
                }
                Long l2 = l;
                long jCoerceAtLeast = l2 != null ? RangesKt.coerceAtLeast(l2.longValue(), 1L) : 1L;
                MikaColors mikaColors = this.$c;
                for (ModelRank modelRank : listModelRanking) {
                    UsageScreenKt.m8686RankRowlUalfw8(modelRank.getModel().getModel(), true, false, UsageScreenKt.seriesColor(mikaColors, modelRank.getProvider()), modelRank.getModel().getTotals().getTokens() / jCoerceAtLeast, modelRank.getModel().getTotals().getTokens(), modelRank.getShare(), false, false, null, "usage-rank-model-" + modelRank.getProvider().getId() + "-" + modelRank.getModel().getModel(), composer, 432, 0, 896);
                    jCoerceAtLeast = jCoerceAtLeast;
                    mikaColors = mikaColors;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        public final void invoke(ColumnScope PageScaffold, Composer composer, int i) {
            String all_providers;
            ProviderUsage providerUsageProvider;
            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-634491203, i, -1, "com.wangzan101.mika.settings.ui.UsageContent.<anonymous> (UsageScreen.kt:332)");
            }
            EnumEntries<UsagePreset> entries = UsagePreset.getEntries();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
            Iterator<UsagePreset> it = entries.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getLabel());
            }
            ArrayList arrayList2 = arrayList;
            int iOrdinal = this.$preset.ordinal();
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(this.$onPreset);
            final Function1<UsagePreset, Unit> function1 = this.$onPreset;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$UsageContent$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UsageScreenKt.C16551.invoke$lambda$2$lambda$1(function1, ((Integer) obj).intValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function1 function2 = (Function1) objRememberedValue;
            composer.endReplaceGroup();
            EnumEntries<UsagePreset> entries2 = UsagePreset.getEntries();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries2, 10));
            Iterator<UsagePreset> it2 = entries2.iterator();
            while (it2.hasNext()) {
                arrayList3.add("usage-range-" + it2.next().name());
            }
            ControlsKt.SegmentedControl(arrayList2, iOrdinal, function2, null, arrayList3, composer, 0, 8);
            if (this.$report == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(8), 0.0f, Dp.m6302constructorimpl(12), 5, null);
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            UsageReport usageReport = this.$report;
            LocalDate localDate = this.$today;
            MikaColors mikaColors = this.$c;
            UsagePreset usagePreset = this.$preset;
            Function0<Unit> function0 = this.$onPickCustom;
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM687paddingqDBjuR0$default);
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
            TextKt.m2375Text4IGK_g(UsageCopy.INSTANCE.rangeText(usageReport.getRange(), localDate), (Modifier) null, mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 0, 1572864, 65530);
            composer.startReplaceGroup(-388561124);
            if (usagePreset == UsagePreset.Custom) {
                TextKt.m2375Text4IGK_g(" · ", (Modifier) null, mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 6, 1572864, 65530);
                TextKt.m2375Text4IGK_g(UsageCopy.INSTANCE.getCHANGE_DATES(), TestTagKt.testTag(ClickableKt.m271clickableXHw0xAI$default(Modifier.INSTANCE, false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 3, null), "usage-change-dates"), mikaColors.getAccent(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 1572864, 65496);
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.startReplaceGroup(139338816);
            if (this.$report.getProviders().isEmpty()) {
                UsageScreenKt.EmptyCard(composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return;
            }
            composer.endReplaceGroup();
            final String str = this.$selected;
            if (str == null || this.$report.provider(str) == null) {
                str = null;
            }
            UsageScreenKt.TotalsCard(this.$report.getTotals(), composer, 0);
            String trend = UsageCopy.INSTANCE.getTREND();
            String strStepLabel = UsageCopy.INSTANCE.stepLabel(this.$report.getStep());
            final UsageReport usageReport2 = this.$report;
            final LocalDate localDate2 = this.$today;
            UsageScreenKt.ChartCard(trend, strStepLabel, ComposableLambdaKt.rememberComposableLambda(1744803388, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt.UsageContent.1.5
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i2) {
                    if ((i2 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1744803388, i2, -1, "com.wangzan101.mika.settings.ui.UsageContent.<anonymous>.<anonymous> (UsageScreen.kt:355)");
                    }
                    UsageScreenKt.TrendChart(usageReport2, str, localDate2, composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 384);
            UsageScreenKt.ChartCard(UsageCopy.INSTANCE.getBY_PROVIDER(), UsageCopy.INSTANCE.getBY_PROVIDER_HINT(), ComposableLambdaKt.rememberComposableLambda(-146858267, true, new AnonymousClass6(this.$report, this.$c, str, this.$onSelect), composer, 54), composer, 384);
            String by_model = UsageCopy.INSTANCE.getBY_MODEL();
            if (str == null || (providerUsageProvider = this.$report.provider(str)) == null || (all_providers = UsageCopy.INSTANCE.providerName(providerUsageProvider)) == null) {
                all_providers = UsageCopy.INSTANCE.getALL_PROVIDERS();
            }
            UsageScreenKt.ChartCard(by_model, all_providers, ComposableLambdaKt.rememberComposableLambda(446630404, true, new AnonymousClass9(this.$report, str, this.$onSelect, this.$c), composer, 54), composer, 384);
            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), composer, 6);
            composer.startReplaceGroup(139414527);
            if (this.$report.getTotals().getCallsWithoutUsage() > 0) {
                RowsKt.m9157FooterNoteFNF3uiM(UsageCopy.INSTANCE.missing(this.$report.getTotals().getCallsWithoutUsage()), TestTagKt.testTag(Modifier.INSTANCE, "usage-missing"), 0L, composer, 48, 4);
            }
            composer.endReplaceGroup();
            RowsKt.m9157FooterNoteFNF3uiM(UsageCopy.INSTANCE.getNOTE(), null, 0L, composer, 0, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long seriesColor(MikaColors mikaColors, ProviderUsage providerUsage) {
        Integer numColorSlot = UsageCopy.INSTANCE.colorSlot(providerUsage);
        if (numColorSlot != null) {
            Color color = (Color) CollectionsKt.getOrNull(mikaColors.getSeries(), numColorSlot.intValue());
            if (color != null) {
                return color.m3852unboximpl();
            }
        }
        return mikaColors.getSeriesOther();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TotalsCard(final UsageTotals usageTotals, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-388017398);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(usageTotals) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-388017398, i2, -1, "com.wangzan101.mika.settings.ui.TotalsCard (UsageScreen.kt:405)");
            }
            final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            SurfacesKt.MikaCard(null, null, ComposableLambdaKt.rememberComposableLambda(-872524341, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt.TotalsCard.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope MikaCard, Composer composer2, int i3) {
                    Intrinsics.checkNotNullParameter(MikaCard, "$this$MikaCard");
                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-872524341, i3, -1, "com.wangzan101.mika.settings.ui.TotalsCard.<anonymous> (UsageScreen.kt:408)");
                    }
                    float f = 18;
                    Modifier modifierM686paddingqDBjuR0 = PaddingKt.m686paddingqDBjuR0(Modifier.INSTANCE, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(16));
                    MikaColors mikaColors = colors;
                    UsageTotals usageTotals2 = usageTotals;
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM686paddingqDBjuR0);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    TextKt.m2375Text4IGK_g(UsageCopy.INSTANCE.getTOTAL(), (Modifier) null, mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 0, 1572864, 65530);
                    Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                    Alignment.Vertical bottom = Alignment.INSTANCE.getBottom();
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), bottom, composer2, 48);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM687paddingqDBjuR0$default);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor2);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer2);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    TextKt.m2375Text4IGK_g(UsageCopy.INSTANCE.tokens(usageTotals2.getTokens()), TestTagKt.testTag(Modifier.INSTANCE, "usage-total"), mikaColors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, UsageScreenKt.TotalStyle, composer2, 48, 1572864, 65528);
                    float f2 = 6;
                    TextKt.m2375Text4IGK_g(UsageCopy.UNIT, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(4), 0.0f, 0.0f, Dp.m6302constructorimpl(f2), 6, null), mikaColors.getInk2(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getValue(), composer2, 196662, 1572864, 65496);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierM687paddingqDBjuR0$default2 = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(14), 0.0f, 0.0f, 13, null);
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f2));
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, 6);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierM687paddingqDBjuR0$default2);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                    Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer2);
                    Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    UsageScreenKt.Stat(UiTextKt.tr(R.string.usage_input, new Object[0]), UsageCopy.INSTANCE.tokens(usageTotals2.getInput()), RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, 0);
                    UsageScreenKt.Stat(UiTextKt.tr(R.string.usage_output, new Object[0]), UsageCopy.INSTANCE.tokens(usageTotals2.getOutput()), RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, 0);
                    UsageScreenKt.Stat(UiTextKt.tr(R.string.usage_cached, new Object[0]), UsageCopy.INSTANCE.tokens(usageTotals2.getCached()), RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, 0);
                    UsageScreenKt.Stat(UiTextKt.tr(R.string.usage_calls, new Object[0]), UsageCopy.INSTANCE.calls(usageTotals2.getCalls()), RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, 0);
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
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UsageScreenKt.TotalsCard$lambda$40(usageTotals, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static {
        TextStyle value = MikaType.INSTANCE.getValue();
        CardTitle = value.m5813copyp1EtxEg((16777183 & 1) != 0 ? value.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? value.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? value.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? value.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? value.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? value.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? value.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? value.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? value.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? value.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? value.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? value.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? value.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? value.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? value.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? value.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? value.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? value.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? value.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? value.platformStyle : null, (16777183 & 1048576) != 0 ? value.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? value.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? value.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? value.paragraphStyle.getTextMotion() : null);
        RowShape = MikaShapes.INSTANCE.getTile();
        RankText = MikaType.INSTANCE.getCaption();
        TextStyle hint = MikaType.INSTANCE.getHint();
        RankMono = hint.m5813copyp1EtxEg((16777183 & 1) != 0 ? hint.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? hint.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? hint.spanStyle.getFontWeight() : FontWeight.INSTANCE.getMedium(), (16777183 & 8) != 0 ? hint.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? hint.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? hint.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? hint.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? hint.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? hint.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? hint.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? hint.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? hint.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? hint.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? hint.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? hint.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? hint.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? hint.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? hint.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? hint.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? hint.platformStyle : null, (16777183 & 1048576) != 0 ? hint.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? hint.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? hint.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? hint.paragraphStyle.getTextMotion() : null);
        RankValue = MikaType.INSTANCE.getCaption();
        RankShare = MikaType.INSTANCE.getMicro();
        TextStyle body = MikaType.INSTANCE.getBody();
        ChipText = body.m5813copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : FontWeight.INSTANCE.getMedium(), (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null);
        LegendShape = MikaShapes.INSTANCE.getMicro();
        GridText = MikaType.INSTANCE.getMicro();
        TipShape = MikaShapes.INSTANCE.getTile();
        TipText = MikaType.INSTANCE.getMicro();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Stat(final String str, final String str2, final Modifier modifier, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(725197826);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(725197826, i3, -1, "com.wangzan101.mika.settings.ui.Stat (UsageScreen.kt:430)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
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
            TextKt.m2375Text4IGK_g(str, (Modifier) null, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composerStartRestartGroup, i3 & 14, 1575936, 57338);
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(str2, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk(), 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getValue(), composer2, ((i3 >> 3) & 14) | 196656, 1575984, 55256);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UsageScreenKt.Stat$lambda$42(str, str2, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChartCard(final String str, final String str2, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(727107388);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(727107388, i2, -1, "com.wangzan101.mika.settings.ui.ChartCard (UsageScreen.kt:442)");
            }
            final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            SurfacesKt.MikaCard(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(12), 0.0f, 0.0f, 13, null), null, ComposableLambdaKt.rememberComposableLambda(937342747, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt.ChartCard.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope MikaCard, Composer composer2, int i3) {
                    Intrinsics.checkNotNullParameter(MikaCard, "$this$MikaCard");
                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(937342747, i3, -1, "com.wangzan101.mika.settings.ui.ChartCard.<anonymous> (UsageScreen.kt:445)");
                    }
                    float f = 16;
                    Modifier modifierM686paddingqDBjuR0 = PaddingKt.m686paddingqDBjuR0(Modifier.INSTANCE, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(14));
                    Function2<Composer, Integer, Unit> function3 = function2;
                    MikaColors mikaColors = colors;
                    String str3 = str;
                    String str4 = str2;
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM686paddingqDBjuR0);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Modifier.Companion companion = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor2);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer2);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    TextKt.m2375Text4IGK_g(str3, RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), mikaColors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, UsageScreenKt.CardTitle, composer2, 0, 1572864, 65528);
                    TextKt.m2375Text4IGK_g(str4, (Modifier) null, mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 0, 1575984, 55290);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    function3.invoke(composer2, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 390, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UsageScreenKt.ChartCard$lambda$43(str, str2, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EmptyCard(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-728333562);
        if (i != 0 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-728333562, i, -1, "com.wangzan101.mika.settings.ui.EmptyCard (UsageScreen.kt:459)");
            }
            final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            SurfacesKt.MikaCard(TestTagKt.testTag(Modifier.INSTANCE, "usage-empty"), null, ComposableLambdaKt.rememberComposableLambda(941285191, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt.EmptyCard.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope MikaCard, Composer composer2, int i2) {
                    Intrinsics.checkNotNullParameter(MikaCard, "$this$MikaCard");
                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(941285191, i2, -1, "com.wangzan101.mika.settings.ui.EmptyCard.<anonymous> (UsageScreen.kt:462)");
                    }
                    Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(18), Dp.m6302constructorimpl(40));
                    Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                    MikaColors mikaColors = colors;
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer2, 48);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM684paddingVpY3zN4);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    RowsKt.m9159IconTilegKt5lHk(MikaIcons.INSTANCE.getChart(), null, null, composer2, 6, 6);
                    TextKt.m2375Text4IGK_g(UsageCopy.INSTANCE.getEMPTY_TITLE(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(12), 0.0f, 0.0f, 13, null), mikaColors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBodyStrong(), composer2, 48, 1572864, 65528);
                    TextKt.m2375Text4IGK_g(UsageCopy.INSTANCE.getEMPTY_BODY(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 13, null), mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6184boximpl(TextAlign.INSTANCE.m6191getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 48, 1572864, 65016);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 390, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UsageScreenKt.EmptyCard$lambda$44(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x0121  */
    /* JADX WARN: Code duplicated, block: B:101:0x0124  */
    /* JADX WARN: Code duplicated, block: B:105:0x012c  */
    /* JADX WARN: Code duplicated, block: B:106:0x012f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0133  */
    /* JADX WARN: Code duplicated, block: B:110:0x0139  */
    /* JADX WARN: Code duplicated, block: B:111:0x013b  */
    /* JADX WARN: Code duplicated, block: B:113:0x013f  */
    /* JADX WARN: Code duplicated, block: B:116:0x014b  */
    /* JADX WARN: Code duplicated, block: B:122:0x0164 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x0166  */
    /* JADX WARN: Code duplicated, block: B:124:0x0168  */
    /* JADX WARN: Code duplicated, block: B:126:0x016c  */
    /* JADX WARN: Code duplicated, block: B:127:0x016e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0172  */
    /* JADX WARN: Code duplicated, block: B:130:0x0174  */
    /* JADX WARN: Code duplicated, block: B:133:0x017c  */
    /* JADX WARN: Code duplicated, block: B:136:0x0198  */
    /* JADX WARN: Code duplicated, block: B:137:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:140:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:141:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:144:0x0236  */
    /* JADX WARN: Code duplicated, block: B:147:0x0242  */
    /* JADX WARN: Code duplicated, block: B:148:0x0246  */
    /* JADX WARN: Code duplicated, block: B:151:0x026b  */
    /* JADX WARN: Code duplicated, block: B:153:0x0279  */
    /* JADX WARN: Code duplicated, block: B:156:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:157:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:160:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:161:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:163:0x0301  */
    /* JADX WARN: Code duplicated, block: B:164:0x0306  */
    /* JADX WARN: Code duplicated, block: B:167:0x038c  */
    /* JADX WARN: Code duplicated, block: B:170:0x0398  */
    /* JADX WARN: Code duplicated, block: B:171:0x039c  */
    /* JADX WARN: Code duplicated, block: B:174:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:176:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:179:0x040f  */
    /* JADX WARN: Code duplicated, block: B:180:0x0411  */
    /* JADX WARN: Code duplicated, block: B:184:0x0419  */
    /* JADX WARN: Code duplicated, block: B:187:0x0422  */
    /* JADX WARN: Code duplicated, block: B:189:0x042a  */
    /* JADX WARN: Code duplicated, block: B:192:0x049a  */
    /* JADX WARN: Code duplicated, block: B:195:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:196:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:199:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:201:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:204:0x056c  */
    /* JADX WARN: Code duplicated, block: B:208:0x0578  */
    /* JADX WARN: Code duplicated, block: B:210:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:67:0x00be  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00da  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:90:0x0104  */
    /* JADX WARN: Code duplicated, block: B:91:0x0107  */
    /* JADX WARN: Code duplicated, block: B:95:0x0110  */
    /* JADX WARN: Code duplicated, block: B:96:0x0115  */
    /* JADX WARN: Code duplicated, block: B:98:0x011b  */
    /* JADX INFO: renamed from: RankRow-lUalfw8, reason: not valid java name */
    public static final void m8686RankRowlUalfw8(final String str, final boolean z, final boolean z2, final long j, final float f, final long j2, final double d, boolean z3, boolean z4, Function0<Unit> function0, final String str2, Composer composer, final int i, final int i2, final int i3) {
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
        boolean z5;
        boolean z6;
        Function0<Unit> function1;
        MikaColors colors;
        Modifier.Companion companionM271clickableXHw0xAI$default;
        float f2;
        Function0<Unit> function2;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        TextStyle textStyle;
        TextStyle textStyle2;
        TextStyle textStyleM5813copyp1EtxEg;
        long ink;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Composer composerM3335constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        boolean z7;
        boolean z8;
        Object objRememberedValue;
        int currentCompositeKeyHash3;
        Function0<ComposeUiNode> constructor3;
        Composer composerM3335constructorimpl3;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3;
        boolean z9;
        final boolean z10;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(317775315);
        if ((i3 & 1) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = i | (composerStartRestartGroup.changed(str) ? 4 : 2);
        } else {
            i4 = i;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        int i15 = i4;
        if ((i3 & 4) != 0) {
            i15 |= 384;
        } else if ((i & 384) == 0) {
            i15 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        }
        if ((i3 & 8) != 0) {
            i15 |= 3072;
        } else if ((i & 3072) == 0) {
            i15 |= composerStartRestartGroup.changed(j) ? 2048 : 1024;
        }
        if ((i3 & 16) != 0) {
            i15 |= CpioConstants.C_ISBLK;
        } else if ((i & CpioConstants.C_ISBLK) == 0) {
            i15 |= composerStartRestartGroup.changed(f) ? 16384 : 8192;
        }
        if ((i3 & 32) == 0) {
            if ((196608 & i) == 0) {
                i5 = composerStartRestartGroup.changed(j2) ? 131072 : 65536;
            }
            if ((i3 & 64) != 0) {
                if ((1572864 & i) == 0) {
                    if (composerStartRestartGroup.changed(d)) {
                        i6 = 1048576;
                    } else {
                        i6 = 524288;
                    }
                }
                i7 = i3 & 128;
                if (i7 != 0) {
                    i15 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(z3)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i15 |= i8;
                }
                i9 = i3 & 256;
                if (i9 != 0) {
                    i15 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(z4)) {
                        i10 = 67108864;
                    } else {
                        i10 = 33554432;
                    }
                    i15 |= i10;
                }
                i11 = i3 & 512;
                if (i11 != 0) {
                    i15 |= LZMA2Options.DICT_SIZE_MAX;
                } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i12 = 536870912;
                    } else {
                        i12 = 268435456;
                    }
                    i15 |= i12;
                }
                if ((i3 & 1024) != 0) {
                    i13 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changed(str2)) {
                        i14 = 4;
                    } else {
                        i14 = 2;
                    }
                    i13 = i2 | i14;
                } else {
                    i13 = i2;
                }
                if ((i15 & 306783379) == 306783378 || (i13 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    if (i9 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                    if (i11 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(317775315, i15, i13, "com.wangzan101.mika.settings.ui.RankRow (UsageScreen.kt:481)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    if (function1 != null) {
                        companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(Modifier.INSTANCE, RowShape), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function1, 3, null);
                    } else {
                        companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                    }
                    Modifier modifierThen = modifierFillMaxWidth$default.then(companionM271clickableXHw0xAI$default);
                    if (z5) {
                        f2 = 0.4f;
                    } else {
                        f2 = 1.0f;
                    }
                    function2 = function1;
                    Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(AlphaKt.alpha(modifierThen, f2), 0.0f, Dp.m6302constructorimpl(8), 1, null), str2);
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(10));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    boolean z11 = z5;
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
                    Modifier modifierM733width3ABfNKs = SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(118));
                    int iM6241getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8();
                    if (z) {
                        textStyle = RankMono;
                    } else {
                        textStyle = RankText;
                    }
                    textStyle2 = textStyle;
                    if (z6) {
                        textStyleM5813copyp1EtxEg = textStyle2.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle2.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? textStyle2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? textStyle2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle2.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle2.paragraphStyle.getTextMotion() : null);
                    } else {
                        textStyleM5813copyp1EtxEg = textStyle2;
                    }
                    if (z2) {
                        ink = colors.getInk3();
                    } else {
                        ink = colors.getInk();
                    }
                    TextKt.m2375Text4IGK_g(str, modifierM733width3ABfNKs, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM6241getEllipsisgIe3tQ8, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM5813copyp1EtxEg, composerStartRestartGroup, (i15 & 14) | 48, 3120, 55288);
                    Modifier modifierM714height3ABfNKs = SizeKt.m714height3ABfNKs(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6302constructorimpl(14));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM714height3ABfNKs);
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
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    if ((57344 & i15) == 16384) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z7 | ((i15 & 7168) == 2048);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z8 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return UsageScreenKt.RankRow_lUalfw8$lambda$51$lambda$49$lambda$48$lambda$47(f, j, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    CanvasKt.Canvas(modifierFillMaxHeight$default, (Function1) objRememberedValue, composerStartRestartGroup, 6);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierM733width3ABfNKs2 = SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(74));
                    Alignment.Horizontal end = Alignment.INSTANCE.getEnd();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), end, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM733width3ABfNKs2);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                    composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    TextKt.m2375Text4IGK_g(UsageCopy.INSTANCE.tokens(j2), (Modifier) null, colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, RankValue, composerStartRestartGroup, 0, 1575936, 57338);
                    TextKt.m2375Text4IGK_g(UsageCopy.INSTANCE.percent(d), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, RankShare, composerStartRestartGroup, 0, 1575936, 57338);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z9 = z6;
                    z10 = z11;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    z10 = z3;
                    z9 = z4;
                    function2 = function0;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final boolean z12 = z9;
                    final Function0<Unit> function3 = function2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return UsageScreenKt.RankRow_lUalfw8$lambda$52(str, z, z2, j, f, j2, d, z10, z12, function3, str2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i6 = 1572864;
            i15 |= i6;
            i7 = i3 & 128;
            if (i7 != 0) {
                i15 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(z3)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i15 |= i8;
            }
            i9 = i3 & 256;
            if (i9 != 0) {
                i15 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(z4)) {
                    i10 = 67108864;
                } else {
                    i10 = 33554432;
                }
                i15 |= i10;
            }
            i11 = i3 & 512;
            if (i11 != 0) {
                i15 |= LZMA2Options.DICT_SIZE_MAX;
            } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i15 |= i12;
            }
            if ((i3 & 1024) != 0) {
                i13 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changed(str2)) {
                    i14 = 4;
                } else {
                    i14 = 2;
                }
                i13 = i2 | i14;
            } else {
                i13 = i2;
            }
            if ((i15 & 306783379) == 306783378) {
                if (i7 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i9 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (i11 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(317775315, i15, i13, "com.wangzan101.mika.settings.ui.RankRow (UsageScreen.kt:481)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                if (function1 != null) {
                    companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(Modifier.INSTANCE, RowShape), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function1, 3, null);
                } else {
                    companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                }
                Modifier modifierThen2 = modifierFillMaxWidth$default2.then(companionM271clickableXHw0xAI$default);
                if (z5) {
                    f2 = 0.4f;
                } else {
                    f2 = 1.0f;
                }
                function2 = function1;
                Modifier modifierTestTag2 = TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(AlphaKt.alpha(modifierThen2, f2), 0.0f, Dp.m6302constructorimpl(8), 1, null), str2);
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(10));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, centerVertically2, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                boolean z13 = z5;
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
                Modifier modifierM733width3ABfNKs3 = SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(118));
                int iM6241getEllipsisgIe3tQ9 = TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8();
                if (z) {
                    textStyle = RankMono;
                } else {
                    textStyle = RankText;
                }
                textStyle2 = textStyle;
                if (z6) {
                    textStyleM5813copyp1EtxEg = textStyle2.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle2.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? textStyle2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? textStyle2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle2.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle2.paragraphStyle.getTextMotion() : null);
                } else {
                    textStyleM5813copyp1EtxEg = textStyle2;
                }
                if (z2) {
                    ink = colors.getInk3();
                } else {
                    ink = colors.getInk();
                }
                TextKt.m2375Text4IGK_g(str, modifierM733width3ABfNKs3, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM6241getEllipsisgIe3tQ9, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM5813copyp1EtxEg, composerStartRestartGroup, (i15 & 14) | 48, 3120, 55288);
                Modifier modifierM714height3ABfNKs2 = SizeKt.m714height3ABfNKs(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6302constructorimpl(14));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM714height3ABfNKs2);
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
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                Modifier modifierFillMaxHeight$default2 = SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                if ((57344 & i15) == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z7 | ((i15 & 7168) == 2048);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z8) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return UsageScreenKt.RankRow_lUalfw8$lambda$51$lambda$49$lambda$48$lambda$47(f, j, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return UsageScreenKt.RankRow_lUalfw8$lambda$51$lambda$49$lambda$48$lambda$47(f, j, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                CanvasKt.Canvas(modifierFillMaxHeight$default2, (Function1) objRememberedValue, composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierM733width3ABfNKs4 = SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(74));
                Alignment.Horizontal end2 = Alignment.INSTANCE.getEnd();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), end2, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM733width3ABfNKs4);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                TextKt.m2375Text4IGK_g(UsageCopy.INSTANCE.tokens(j2), (Modifier) null, colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, RankValue, composerStartRestartGroup, 0, 1575936, 57338);
                TextKt.m2375Text4IGK_g(UsageCopy.INSTANCE.percent(d), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, RankShare, composerStartRestartGroup, 0, 1575936, 57338);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z9 = z6;
                z10 = z13;
            } else {
                if (i7 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i9 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (i11 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(317775315, i15, i13, "com.wangzan101.mika.settings.ui.RankRow (UsageScreen.kt:481)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                if (function1 != null) {
                    companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(Modifier.INSTANCE, RowShape), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function1, 3, null);
                } else {
                    companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                }
                Modifier modifierThen3 = modifierFillMaxWidth$default3.then(companionM271clickableXHw0xAI$default);
                if (z5) {
                    f2 = 0.4f;
                } else {
                    f2 = 1.0f;
                }
                function2 = function1;
                Modifier modifierTestTag3 = TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(AlphaKt.alpha(modifierThen3, f2), 0.0f, Dp.m6302constructorimpl(8), 1, null), str2);
                Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_6 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(10));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_6, centerVertically3, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag3);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                boolean z14 = z5;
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
                Modifier modifierM733width3ABfNKs5 = SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(118));
                int iM6241getEllipsisgIe3tQ10 = TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8();
                if (z) {
                    textStyle = RankMono;
                } else {
                    textStyle = RankText;
                }
                textStyle2 = textStyle;
                if (z6) {
                    textStyleM5813copyp1EtxEg = textStyle2.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle2.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? textStyle2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? textStyle2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle2.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle2.paragraphStyle.getTextMotion() : null);
                } else {
                    textStyleM5813copyp1EtxEg = textStyle2;
                }
                if (z2) {
                    ink = colors.getInk3();
                } else {
                    ink = colors.getInk();
                }
                TextKt.m2375Text4IGK_g(str, modifierM733width3ABfNKs5, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM6241getEllipsisgIe3tQ10, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM5813copyp1EtxEg, composerStartRestartGroup, (i15 & 14) | 48, 3120, 55288);
                Modifier modifierM714height3ABfNKs3 = SizeKt.m714height3ABfNKs(RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6302constructorimpl(14));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM714height3ABfNKs3);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                Modifier modifierFillMaxHeight$default3 = SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                if ((57344 & i15) == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z7 | ((i15 & 7168) == 2048);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z8) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return UsageScreenKt.RankRow_lUalfw8$lambda$51$lambda$49$lambda$48$lambda$47(f, j, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return UsageScreenKt.RankRow_lUalfw8$lambda$51$lambda$49$lambda$48$lambda$47(f, j, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                CanvasKt.Canvas(modifierFillMaxHeight$default3, (Function1) objRememberedValue, composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierM733width3ABfNKs6 = SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(74));
                Alignment.Horizontal end3 = Alignment.INSTANCE.getEnd();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), end3, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM733width3ABfNKs6);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                TextKt.m2375Text4IGK_g(UsageCopy.INSTANCE.tokens(j2), (Modifier) null, colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, RankValue, composerStartRestartGroup, 0, 1575936, 57338);
                TextKt.m2375Text4IGK_g(UsageCopy.INSTANCE.percent(d), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, RankShare, composerStartRestartGroup, 0, 1575936, 57338);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z9 = z6;
                z10 = z14;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final boolean z15 = z9;
                final Function0 function4 = function2;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return UsageScreenKt.RankRow_lUalfw8$lambda$52(str, z, z2, j, f, j2, d, z10, z15, function4, str2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        i15 |= i5;
        if ((i3 & 64) != 0) {
            if ((1572864 & i) == 0) {
                if (composerStartRestartGroup.changed(d)) {
                    i6 = 1048576;
                } else {
                    i6 = 524288;
                }
            }
            i7 = i3 & 128;
            if (i7 != 0) {
                i15 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(z3)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i15 |= i8;
            }
            i9 = i3 & 256;
            if (i9 != 0) {
                i15 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(z4)) {
                    i10 = 67108864;
                } else {
                    i10 = 33554432;
                }
                i15 |= i10;
            }
            i11 = i3 & 512;
            if (i11 != 0) {
                i15 |= LZMA2Options.DICT_SIZE_MAX;
            } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i15 |= i12;
            }
            if ((i3 & 1024) != 0) {
                i13 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changed(str2)) {
                    i14 = 4;
                } else {
                    i14 = 2;
                }
                i13 = i2 | i14;
            } else {
                i13 = i2;
            }
            if ((i15 & 306783379) == 306783378) {
                if (i7 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i9 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (i11 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(317775315, i15, i13, "com.wangzan101.mika.settings.ui.RankRow (UsageScreen.kt:481)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                if (function1 != null) {
                    companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(Modifier.INSTANCE, RowShape), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function1, 3, null);
                } else {
                    companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                }
                Modifier modifierThen4 = modifierFillMaxWidth$default4.then(companionM271clickableXHw0xAI$default);
                if (z5) {
                    f2 = 0.4f;
                } else {
                    f2 = 1.0f;
                }
                function2 = function1;
                Modifier modifierTestTag4 = TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(AlphaKt.alpha(modifierThen4, f2), 0.0f, Dp.m6302constructorimpl(8), 1, null), str2);
                Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_7 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(10));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_7, centerVertically4, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag4);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                boolean z16 = z5;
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
                Modifier modifierM733width3ABfNKs7 = SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(118));
                int iM6241getEllipsisgIe3tQ11 = TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8();
                if (z) {
                    textStyle = RankMono;
                } else {
                    textStyle = RankText;
                }
                textStyle2 = textStyle;
                if (z6) {
                    textStyleM5813copyp1EtxEg = textStyle2.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle2.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? textStyle2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? textStyle2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle2.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle2.paragraphStyle.getTextMotion() : null);
                } else {
                    textStyleM5813copyp1EtxEg = textStyle2;
                }
                if (z2) {
                    ink = colors.getInk3();
                } else {
                    ink = colors.getInk();
                }
                TextKt.m2375Text4IGK_g(str, modifierM733width3ABfNKs7, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM6241getEllipsisgIe3tQ11, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM5813copyp1EtxEg, composerStartRestartGroup, (i15 & 14) | 48, 3120, 55288);
                Modifier modifierM714height3ABfNKs4 = SizeKt.m714height3ABfNKs(RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6302constructorimpl(14));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM714height3ABfNKs4);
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
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                Modifier modifierFillMaxHeight$default4 = SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                if ((57344 & i15) == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z7 | ((i15 & 7168) == 2048);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z8) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return UsageScreenKt.RankRow_lUalfw8$lambda$51$lambda$49$lambda$48$lambda$47(f, j, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return UsageScreenKt.RankRow_lUalfw8$lambda$51$lambda$49$lambda$48$lambda$47(f, j, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                CanvasKt.Canvas(modifierFillMaxHeight$default4, (Function1) objRememberedValue, composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierM733width3ABfNKs8 = SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(74));
                Alignment.Horizontal end4 = Alignment.INSTANCE.getEnd();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), end4, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM733width3ABfNKs8);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                TextKt.m2375Text4IGK_g(UsageCopy.INSTANCE.tokens(j2), (Modifier) null, colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, RankValue, composerStartRestartGroup, 0, 1575936, 57338);
                TextKt.m2375Text4IGK_g(UsageCopy.INSTANCE.percent(d), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, RankShare, composerStartRestartGroup, 0, 1575936, 57338);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z9 = z6;
                z10 = z16;
            } else {
                if (i7 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i9 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (i11 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(317775315, i15, i13, "com.wangzan101.mika.settings.ui.RankRow (UsageScreen.kt:481)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                if (function1 != null) {
                    companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(Modifier.INSTANCE, RowShape), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function1, 3, null);
                } else {
                    companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
                }
                Modifier modifierThen5 = modifierFillMaxWidth$default5.then(companionM271clickableXHw0xAI$default);
                if (z5) {
                    f2 = 0.4f;
                } else {
                    f2 = 1.0f;
                }
                function2 = function1;
                Modifier modifierTestTag5 = TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(AlphaKt.alpha(modifierThen5, f2), 0.0f, Dp.m6302constructorimpl(8), 1, null), str2);
                Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_8 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(10));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_8, centerVertically5, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag5);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                boolean z17 = z5;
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
                Modifier modifierM733width3ABfNKs9 = SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(118));
                int iM6241getEllipsisgIe3tQ12 = TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8();
                if (z) {
                    textStyle = RankMono;
                } else {
                    textStyle = RankText;
                }
                textStyle2 = textStyle;
                if (z6) {
                    textStyleM5813copyp1EtxEg = textStyle2.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle2.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? textStyle2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? textStyle2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle2.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle2.paragraphStyle.getTextMotion() : null);
                } else {
                    textStyleM5813copyp1EtxEg = textStyle2;
                }
                if (z2) {
                    ink = colors.getInk3();
                } else {
                    ink = colors.getInk();
                }
                TextKt.m2375Text4IGK_g(str, modifierM733width3ABfNKs9, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM6241getEllipsisgIe3tQ12, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM5813copyp1EtxEg, composerStartRestartGroup, (i15 & 14) | 48, 3120, 55288);
                Modifier modifierM714height3ABfNKs5 = SizeKt.m714height3ABfNKs(RowScope.weight$default(rowScopeInstance5, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6302constructorimpl(14));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM714height3ABfNKs5);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                Modifier modifierFillMaxHeight$default5 = SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                if ((57344 & i15) == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z7 | ((i15 & 7168) == 2048);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z8) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return UsageScreenKt.RankRow_lUalfw8$lambda$51$lambda$49$lambda$48$lambda$47(f, j, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return UsageScreenKt.RankRow_lUalfw8$lambda$51$lambda$49$lambda$48$lambda$47(f, j, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                CanvasKt.Canvas(modifierFillMaxHeight$default5, (Function1) objRememberedValue, composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierM733width3ABfNKs10 = SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(74));
                Alignment.Horizontal end5 = Alignment.INSTANCE.getEnd();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), end5, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap15 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM733width3ABfNKs10);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                TextKt.m2375Text4IGK_g(UsageCopy.INSTANCE.tokens(j2), (Modifier) null, colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, RankValue, composerStartRestartGroup, 0, 1575936, 57338);
                TextKt.m2375Text4IGK_g(UsageCopy.INSTANCE.percent(d), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, RankShare, composerStartRestartGroup, 0, 1575936, 57338);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z9 = z6;
                z10 = z17;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final boolean z18 = z9;
                final Function0 function5 = function2;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return UsageScreenKt.RankRow_lUalfw8$lambda$52(str, z, z2, j, f, j2, d, z10, z18, function5, str2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i6 = 1572864;
        i15 |= i6;
        i7 = i3 & 128;
        if (i7 != 0) {
            i15 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerStartRestartGroup.changed(z3)) {
                i8 = 8388608;
            } else {
                i8 = 4194304;
            }
            i15 |= i8;
        }
        i9 = i3 & 256;
        if (i9 != 0) {
            i15 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerStartRestartGroup.changed(z4)) {
                i10 = 67108864;
            } else {
                i10 = 33554432;
            }
            i15 |= i10;
        }
        i11 = i3 & 512;
        if (i11 != 0) {
            i15 |= LZMA2Options.DICT_SIZE_MAX;
        } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
            if (composerStartRestartGroup.changedInstance(function0)) {
                i12 = 536870912;
            } else {
                i12 = 268435456;
            }
            i15 |= i12;
        }
        if ((i3 & 1024) != 0) {
            i13 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (composerStartRestartGroup.changed(str2)) {
                i14 = 4;
            } else {
                i14 = 2;
            }
            i13 = i2 | i14;
        } else {
            i13 = i2;
        }
        if ((i15 & 306783379) == 306783378) {
            if (i7 != 0) {
                z5 = false;
            } else {
                z5 = z3;
            }
            if (i9 != 0) {
                z6 = false;
            } else {
                z6 = z4;
            }
            if (i11 != 0) {
                function1 = null;
            } else {
                function1 = function0;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(317775315, i15, i13, "com.wangzan101.mika.settings.ui.RankRow (UsageScreen.kt:481)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierFillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            if (function1 != null) {
                companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(Modifier.INSTANCE, RowShape), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function1, 3, null);
            } else {
                companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
            }
            Modifier modifierThen6 = modifierFillMaxWidth$default6.then(companionM271clickableXHw0xAI$default);
            if (z5) {
                f2 = 0.4f;
            } else {
                f2 = 1.0f;
            }
            function2 = function1;
            Modifier modifierTestTag6 = TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(AlphaKt.alpha(modifierThen6, f2), 0.0f, Dp.m6302constructorimpl(8), 1, null), str2);
            Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_9 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_9, centerVertically6, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap16 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag6);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            boolean z19 = z5;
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
            Modifier modifierM733width3ABfNKs11 = SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(118));
            int iM6241getEllipsisgIe3tQ13 = TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8();
            if (z) {
                textStyle = RankMono;
            } else {
                textStyle = RankText;
            }
            textStyle2 = textStyle;
            if (z6) {
                textStyleM5813copyp1EtxEg = textStyle2.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle2.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? textStyle2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? textStyle2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle2.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle2.paragraphStyle.getTextMotion() : null);
            } else {
                textStyleM5813copyp1EtxEg = textStyle2;
            }
            if (z2) {
                ink = colors.getInk3();
            } else {
                ink = colors.getInk();
            }
            TextKt.m2375Text4IGK_g(str, modifierM733width3ABfNKs11, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM6241getEllipsisgIe3tQ13, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM5813copyp1EtxEg, composerStartRestartGroup, (i15 & 14) | 48, 3120, 55288);
            Modifier modifierM714height3ABfNKs6 = SizeKt.m714height3ABfNKs(RowScope.weight$default(rowScopeInstance6, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6302constructorimpl(14));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap17 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier17 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM714height3ABfNKs6);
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
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
            Modifier modifierFillMaxHeight$default6 = SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            if ((57344 & i15) == 16384) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = z7 | ((i15 & 7168) == 2048);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z8) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UsageScreenKt.RankRow_lUalfw8$lambda$51$lambda$49$lambda$48$lambda$47(f, j, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UsageScreenKt.RankRow_lUalfw8$lambda$51$lambda$49$lambda$48$lambda$47(f, j, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            CanvasKt.Canvas(modifierFillMaxHeight$default6, (Function1) objRememberedValue, composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM733width3ABfNKs12 = SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(74));
            Alignment.Horizontal end6 = Alignment.INSTANCE.getEnd();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), end6, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap18 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier18 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM733width3ABfNKs12);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
            composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyColumnMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
            TextKt.m2375Text4IGK_g(UsageCopy.INSTANCE.tokens(j2), (Modifier) null, colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, RankValue, composerStartRestartGroup, 0, 1575936, 57338);
            TextKt.m2375Text4IGK_g(UsageCopy.INSTANCE.percent(d), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, RankShare, composerStartRestartGroup, 0, 1575936, 57338);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z9 = z6;
            z10 = z19;
        } else {
            if (i7 != 0) {
                z5 = false;
            } else {
                z5 = z3;
            }
            if (i9 != 0) {
                z6 = false;
            } else {
                z6 = z4;
            }
            if (i11 != 0) {
                function1 = null;
            } else {
                function1 = function0;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(317775315, i15, i13, "com.wangzan101.mika.settings.ui.RankRow (UsageScreen.kt:481)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierFillMaxWidth$default7 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            if (function1 != null) {
                companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(Modifier.INSTANCE, RowShape), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function1, 3, null);
            } else {
                companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
            }
            Modifier modifierThen7 = modifierFillMaxWidth$default7.then(companionM271clickableXHw0xAI$default);
            if (z5) {
                f2 = 0.4f;
            } else {
                f2 = 1.0f;
            }
            function2 = function1;
            Modifier modifierTestTag7 = TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(AlphaKt.alpha(modifierThen7, f2), 0.0f, Dp.m6302constructorimpl(8), 1, null), str2);
            Alignment.Vertical centerVertically7 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_10 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_10, centerVertically7, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap19 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier19 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag7);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            boolean z110 = z5;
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
            Modifier modifierM733width3ABfNKs13 = SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(118));
            int iM6241getEllipsisgIe3tQ14 = TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8();
            if (z) {
                textStyle = RankMono;
            } else {
                textStyle = RankText;
            }
            textStyle2 = textStyle;
            if (z6) {
                textStyleM5813copyp1EtxEg = textStyle2.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle2.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? textStyle2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? textStyle2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle2.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle2.paragraphStyle.getTextMotion() : null);
            } else {
                textStyleM5813copyp1EtxEg = textStyle2;
            }
            if (z2) {
                ink = colors.getInk3();
            } else {
                ink = colors.getInk();
            }
            TextKt.m2375Text4IGK_g(str, modifierM733width3ABfNKs13, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM6241getEllipsisgIe3tQ14, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM5813copyp1EtxEg, composerStartRestartGroup, (i15 & 14) | 48, 3120, 55288);
            Modifier modifierM714height3ABfNKs7 = SizeKt.m714height3ABfNKs(RowScope.weight$default(rowScopeInstance7, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6302constructorimpl(14));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM714height3ABfNKs7);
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
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
            Modifier modifierFillMaxHeight$default7 = SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            if ((57344 & i15) == 16384) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = z7 | ((i15 & 7168) == 2048);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z8) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UsageScreenKt.RankRow_lUalfw8$lambda$51$lambda$49$lambda$48$lambda$47(f, j, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UsageScreenKt.RankRow_lUalfw8$lambda$51$lambda$49$lambda$48$lambda$47(f, j, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            CanvasKt.Canvas(modifierFillMaxHeight$default7, (Function1) objRememberedValue, composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM733width3ABfNKs14 = SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(74));
            Alignment.Horizontal end7 = Alignment.INSTANCE.getEnd();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), end7, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM733width3ABfNKs14);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
            composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyColumnMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
            TextKt.m2375Text4IGK_g(UsageCopy.INSTANCE.tokens(j2), (Modifier) null, colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, RankValue, composerStartRestartGroup, 0, 1575936, 57338);
            TextKt.m2375Text4IGK_g(UsageCopy.INSTANCE.percent(d), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, RankShare, composerStartRestartGroup, 0, 1575936, 57338);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z9 = z6;
            z10 = z110;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z111 = z9;
            final Function0 function6 = function2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UsageScreenKt.RankRow_lUalfw8$lambda$52(str, z, z2, j, f, j2, d, z10, z111, function6, str2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RankRow_lUalfw8$lambda$51$lambda$49$lambda$48$lambda$47(float f, long j, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f2 = 2;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(Size.m3670getWidthimpl(Canvas.mo4398getSizeNHjbRc()) * RangesKt.coerceIn(f, 0.0f, 1.0f), Canvas.mo375toPx0680j_4(Dp.m6302constructorimpl(f2)));
        float fCoerceAtMost = RangesKt.coerceAtMost(Canvas.mo375toPx0680j_4(Dp.m6302constructorimpl(4)), fCoerceAtLeast / f2);
        Path Path = AndroidPath_androidKt.Path();
        Path.addRoundRect$default(Path, new RoundRect(0.0f, 0.0f, fCoerceAtLeast, Size.m3667getHeightimpl(Canvas.mo4398getSizeNHjbRc()), 0L, CornerRadiusKt.CornerRadius$default(fCoerceAtMost, 0.0f, 2, null), CornerRadiusKt.CornerRadius$default(fCoerceAtMost, 0.0f, 2, null), 0L, 144, null), null, 2, null);
        DrawScope.m4388drawPathLG529CI$default(Canvas, Path, j, 0.0f, null, null, 0, 60, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x0244  */
    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00af  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:80:0x0175  */
    /* JADX WARN: Code duplicated, block: B:83:0x0181  */
    /* JADX WARN: Code duplicated, block: B:84:0x0185  */
    /* JADX WARN: Code duplicated, block: B:87:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:92:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:93:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:96:0x0239  */
    public static final void UsageChip(final String str, final boolean z, final Function0<Unit> function0, boolean z2, final String str2, Composer composer, final int i, final int i2) {
        int i3;
        final boolean z3;
        int i4;
        boolean z4;
        MikaColors colors;
        long ink;
        Modifier.Companion companion;
        Modifier modifierCardSurface;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        String str3;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(857250496);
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
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                z3 = z2;
                i3 |= composerStartRestartGroup.changed(z3) ? 2048 : 1024;
            }
            if ((i2 & 16) != 0) {
                i3 |= CpioConstants.C_ISBLK;
            } else if ((i & CpioConstants.C_ISBLK) == 0) {
                if (composerStartRestartGroup.changed(str2)) {
                    i4 = 16384;
                } else {
                    i4 = 8192;
                }
                i3 |= i4;
            }
            if ((i3 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                if (i5 != 0) {
                    z4 = false;
                } else {
                    z4 = z3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(857250496, i3, -1, "com.wangzan101.mika.settings.ui.UsageChip (UsageScreen.kt:522)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                if (z) {
                    ink = colors.getOnAccent();
                } else if (z4) {
                    ink = colors.getInk3();
                } else {
                    ink = colors.getInk();
                }
                long j = ink;
                Modifier modifierM714height3ABfNKs = SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(34));
                companion = Modifier.INSTANCE;
                if (z) {
                    modifierCardSurface = BackgroundKt.m237backgroundbw27NRU(companion, colors.getAccent(), MikaShapes.INSTANCE.getPill());
                } else {
                    modifierCardSurface = SurfacesKt.cardSurface(companion, colors, MikaShapes.INSTANCE.getPill());
                }
                Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(SelectableKt.m937selectableXHw0xAI$default(ClipKt.clip(modifierM714height3ABfNKs.then(modifierCardSurface), MikaShapes.INSTANCE.getPill()), z, false, Role.m5590boximpl(Role.INSTANCE.m5603getTabo7Vup1c()), function0, 2, null), Dp.m6302constructorimpl(14), 0.0f, 2, null), str2);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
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
                if (z4) {
                    str3 = str + UsageCopy.INSTANCE.getDELETED();
                } else {
                    str3 = str;
                }
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(str3, (Modifier) null, j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, ChipText, composer2, 0, 1575936, 57338);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z3 = z4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return UsageScreenKt.UsageChip$lambda$54(str, z, function0, z3, str2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z3 = z2;
        if ((i2 & 16) != 0) {
            i3 |= CpioConstants.C_ISBLK;
        } else if ((i & CpioConstants.C_ISBLK) == 0) {
            if (composerStartRestartGroup.changed(str2)) {
                i4 = 16384;
            } else {
                i4 = 8192;
            }
            i3 |= i4;
        }
        if ((i3 & 9363) == 9362) {
            if (i5 != 0) {
                z4 = false;
            } else {
                z4 = z3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(857250496, i3, -1, "com.wangzan101.mika.settings.ui.UsageChip (UsageScreen.kt:522)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            if (z) {
                ink = colors.getOnAccent();
            } else if (z4) {
                ink = colors.getInk3();
            } else {
                ink = colors.getInk();
            }
            long j2 = ink;
            Modifier modifierM714height3ABfNKs2 = SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(34));
            companion = Modifier.INSTANCE;
            if (z) {
                modifierCardSurface = BackgroundKt.m237backgroundbw27NRU(companion, colors.getAccent(), MikaShapes.INSTANCE.getPill());
            } else {
                modifierCardSurface = SurfacesKt.cardSurface(companion, colors, MikaShapes.INSTANCE.getPill());
            }
            Modifier modifierTestTag2 = TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(SelectableKt.m937selectableXHw0xAI$default(ClipKt.clip(modifierM714height3ABfNKs2.then(modifierCardSurface), MikaShapes.INSTANCE.getPill()), z, false, Role.m5590boximpl(Role.INSTANCE.m5603getTabo7Vup1c()), function0, 2, null), Dp.m6302constructorimpl(14), 0.0f, 2, null), str2);
            Alignment center2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag2);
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
            if (z4) {
                str3 = str + UsageCopy.INSTANCE.getDELETED();
            } else {
                str3 = str;
            }
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(str3, (Modifier) null, j2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, ChipText, composer2, 0, 1575936, 57338);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z3 = z4;
        } else {
            if (i5 != 0) {
                z4 = false;
            } else {
                z4 = z3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(857250496, i3, -1, "com.wangzan101.mika.settings.ui.UsageChip (UsageScreen.kt:522)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            if (z) {
                ink = colors.getOnAccent();
            } else if (z4) {
                ink = colors.getInk3();
            } else {
                ink = colors.getInk();
            }
            long j3 = ink;
            Modifier modifierM714height3ABfNKs3 = SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(34));
            companion = Modifier.INSTANCE;
            if (z) {
                modifierCardSurface = BackgroundKt.m237backgroundbw27NRU(companion, colors.getAccent(), MikaShapes.INSTANCE.getPill());
            } else {
                modifierCardSurface = SurfacesKt.cardSurface(companion, colors, MikaShapes.INSTANCE.getPill());
            }
            Modifier modifierTestTag3 = TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(SelectableKt.m937selectableXHw0xAI$default(ClipKt.clip(modifierM714height3ABfNKs3.then(modifierCardSurface), MikaShapes.INSTANCE.getPill()), z, false, Role.m5590boximpl(Role.INSTANCE.m5603getTabo7Vup1c()), function0, 2, null), Dp.m6302constructorimpl(14), 0.0f, 2, null), str2);
            Alignment center3 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag3);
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
            if (z4) {
                str3 = str + UsageCopy.INSTANCE.getDELETED();
            } else {
                str3 = str;
            }
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(str3, (Modifier) null, j3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, ChipText, composer2, 0, 1575936, 57338);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z3 = z4;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UsageScreenKt.UsageChip$lambda$54(str, z, function0, z3, str2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:161:0x0530  */
    /* JADX WARN: Code duplicated, block: B:164:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:165:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:168:0x0660  */
    /* JADX WARN: Code duplicated, block: B:171:0x066c  */
    /* JADX WARN: Code duplicated, block: B:172:0x0670  */
    /* JADX WARN: Code duplicated, block: B:177:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:180:0x0728  */
    /* JADX WARN: Code duplicated, block: B:183:0x078c  */
    /* JADX WARN: Code duplicated, block: B:184:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:187:0x07f3  */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v36, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v40 */
    public static final void TrendChart(final UsageReport usageReport, final String str, final LocalDate localDate, Composer composer, final int i) {
        final boolean z;
        Integer numValueOf;
        BoxScopeInstance boxScopeInstance;
        boolean zChanged;
        Object objRememberedValue;
        ?? r11;
        Integer numTrendChart$lambda$71;
        int i2;
        int i3;
        Composer composer2;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        BoxScopeInstance boxScopeInstance2;
        TextStyle hint;
        final LocalDate localDate2;
        ProviderUsage providerUsage;
        Composer composerStartRestartGroup = composer.startRestartGroup(557293681);
        int i4 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(usageReport) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(localDate) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
            localDate2 = localDate;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(557293681, i4, -1, "com.wangzan101.mika.settings.ui.TrendChart (UsageScreen.kt:554)");
            }
            final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localLayoutDirection);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            boolean z2 = objConsume == LayoutDirection.Rtl;
            final List<UsageBucket> series = usageReport.getSeries();
            if (series.isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return UsageScreenKt.TrendChart$lambda$55(usageReport, str, localDate, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            List<ProviderUsage> providers = usageReport.getProviders();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(providers, 10)), 16));
            for (Object obj : providers) {
                linkedHashMap.put(((ProviderUsage) obj).getId(), obj);
            }
            List<ProviderUsage> providers2 = usageReport.getProviders();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : providers2) {
                if (UsageCopy.INSTANCE.colorSlot((ProviderUsage) obj2) != null) {
                    arrayList.add(obj2);
                }
            }
            final List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$TrendChart$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((ProviderUsage) t).getOrder()), Integer.valueOf(((ProviderUsage) t2).getOrder()));
                }
            });
            List<ProviderUsage> providers3 = usageReport.getProviders();
            if (!(providers3 instanceof Collection) || !providers3.isEmpty()) {
                Iterator<T> it = providers3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    ProviderUsage providerUsage2 = (ProviderUsage) it.next();
                    if (UsageCopy.INSTANCE.colorSlot(providerUsage2) == null && providerUsage2.getTotals().getTokens() > 0) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            if (str == null || (providerUsage = (ProviderUsage) linkedHashMap.get(str)) == null) {
                numValueOf = null;
            } else {
                Integer numColorSlot = UsageCopy.INSTANCE.colorSlot(providerUsage);
                numValueOf = Integer.valueOf(numColorSlot != null ? numColorSlot.intValue() : -1);
            }
            List list = listSortedWith;
            UsageCopy usageCopy = UsageCopy.INSTANCE;
            final boolean z3 = z2;
            final Integer num = numValueOf;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(usageCopy.colorSlot((ProviderUsage) it2.next()));
            }
            List listPlus = CollectionsKt.plus((Collection) arrayList2, (Iterable) (z ? CollectionsKt.listOf((Object) null) : CollectionsKt.emptyList()));
            List<UsageBucket> list2 = series;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                Set<Map.Entry<String, Long>> setEntrySet = ((UsageBucket) it3.next()).getByProvider().entrySet();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Object obj3 : setEntrySet) {
                    Iterator it4 = it3;
                    ProviderUsage providerUsage3 = (ProviderUsage) linkedHashMap.get(((Map.Entry) obj3).getKey());
                    LinkedHashMap linkedHashMap3 = linkedHashMap;
                    Integer numColorSlot2 = providerUsage3 != null ? UsageCopy.INSTANCE.colorSlot(providerUsage3) : null;
                    Object obj4 = linkedHashMap2.get(numColorSlot2);
                    if (obj4 == null) {
                        obj4 = (List) new ArrayList();
                        linkedHashMap2.put(numColorSlot2, obj4);
                    }
                    ((List) obj4).add(obj3);
                    it3 = it4;
                    linkedHashMap = linkedHashMap3;
                }
                LinkedHashMap linkedHashMap4 = linkedHashMap;
                Iterator it5 = it3;
                List list3 = listPlus;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPlus, 10));
                for (Iterator it6 = r4.iterator(); it6.hasNext(); it6 = it6) {
                    Integer num2 = (Integer) it6.next();
                    List listEmptyList = (List) linkedHashMap2.get(num2);
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    Iterator it7 = listEmptyList.iterator();
                    LinkedHashMap linkedHashMap5 = linkedHashMap2;
                    long jLongValue = 0;
                    while (it7.hasNext()) {
                        jLongValue += ((Number) ((Map.Entry) it7.next()).getValue()).longValue();
                    }
                    arrayList4.add(new StackPart(num2, jLongValue));
                    linkedHashMap2 = linkedHashMap5;
                }
                ArrayList arrayList5 = new ArrayList();
                for (Object obj5 : arrayList4) {
                    if (((StackPart) obj5).getTokens() > 0) {
                        arrayList5.add(obj5);
                    }
                }
                arrayList3.add(arrayList5);
                listPlus = list3;
                it3 = it5;
                linkedHashMap = linkedHashMap4;
            }
            final ArrayList arrayList6 = arrayList3;
            UsageCopy usageCopy2 = UsageCopy.INSTANCE;
            Iterator<T> it8 = list2.iterator();
            if (!it8.hasNext()) {
                throw new NoSuchElementException();
            }
            long tokens = ((UsageBucket) it8.next()).getTokens();
            while (it8.hasNext()) {
                long tokens2 = ((UsageBucket) it8.next()).getTokens();
                if (tokens < tokens2) {
                    tokens = tokens2;
                }
            }
            final long jNiceMax = usageCopy2.niceMax(tokens);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged2 = composerStartRestartGroup.changed(series);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                objRememberedValue2 = mutableStateMutableStateOf$default;
            }
            MutableState mutableState = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            final float fM6302constructorimpl = Dp.m6302constructorimpl(38);
            float f = 12;
            FlowLayoutKt.FlowRow(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-1009666068, true, new Function3<FlowRowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt.TrendChart.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer3, Integer num3) {
                    invoke(flowRowScope, composer3, num3.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(FlowRowScope FlowRow, Composer composer3, int i5) {
                    Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
                    if ((i5 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1009666068, i5, -1, "com.wangzan101.mika.settings.ui.TrendChart.<anonymous> (UsageScreen.kt:574)");
                    }
                    composer3.startReplaceGroup(373518214);
                    List<ProviderUsage> list4 = listSortedWith;
                    MikaColors mikaColors = colors;
                    for (ProviderUsage providerUsage4 : list4) {
                        List<Color> series2 = mikaColors.getSeries();
                        Integer numColorSlot3 = UsageCopy.INSTANCE.colorSlot(providerUsage4);
                        Intrinsics.checkNotNull(numColorSlot3);
                        UsageScreenKt.m8685LegendItemIv8Zu3U(series2.get(numColorSlot3.intValue()).m3852unboximpl(), UsageCopy.INSTANCE.providerName(providerUsage4), composer3, 0);
                    }
                    composer3.endReplaceGroup();
                    if (z) {
                        UsageScreenKt.m8685LegendItemIv8Zu3U(colors.getSeriesOther(), UsageCopy.INSTANCE.getOTHERS(), composer3, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 1573302, 56);
            Modifier modifierM714height3ABfNKs = SizeKt.m714height3ABfNKs(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), Dp.m6302constructorimpl(132));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM714height3ABfNKs);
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
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), "usage-chart");
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(usageReport);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        return UsageScreenKt.TrendChart$lambda$83$lambda$74$lambda$73(usageReport, (SemanticsPropertyReceiver) obj6);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierTestTag, false, (Function1) objRememberedValue3, 1, null);
            Boolean boolValueOf = Boolean.valueOf(z3);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChanged3 = composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changedInstance(series) | composerStartRestartGroup.changed(mutableState);
            UsageScreenKt$TrendChart$3$2$1 usageScreenKt$TrendChart$3$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged3) {
                boxScopeInstance = boxScopeInstance3;
            } else {
                boxScopeInstance = boxScopeInstance3;
                if (usageScreenKt$TrendChart$3$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierSemantics$default, series, boolValueOf, (Function2) usageScreenKt$TrendChart$3$2$1RememberedValue);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                zChanged = composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changedInstance(series) | composerStartRestartGroup.changed(colors) | composerStartRestartGroup.changedInstance(arrayList6) | composerStartRestartGroup.changed(jNiceMax) | composerStartRestartGroup.changed(num);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    r11 = 0;
                    Function1 function1 = new Function1() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            return UsageScreenKt.TrendChart$lambda$83$lambda$81$lambda$80(fM6302constructorimpl, z3, series, colors, arrayList6, jNiceMax, num, (DrawScope) obj6);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function1);
                    objRememberedValue = function1;
                } else {
                    r11 = 0;
                }
                composerStartRestartGroup.endReplaceGroup();
                CanvasKt.Canvas(modifierPointerInput, (Function1) objRememberedValue, composerStartRestartGroup, r11);
                float f2 = -7;
                GridLabel(UsageCopy.INSTANCE.tokens(jNiceMax), OffsetKt.m644offsetVpY3zN4$default(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), 0.0f, Dp.m6302constructorimpl(f2), 1, null), composerStartRestartGroup, r11);
                GridLabel(UsageCopy.INSTANCE.tokens(jNiceMax / ((long) 2)), OffsetKt.m644offsetVpY3zN4$default(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m6302constructorimpl(f2), 1, null), composerStartRestartGroup, r11);
                numTrendChart$lambda$71 = TrendChart$lambda$71(mutableState);
                composerStartRestartGroup.startReplaceGroup(-32954619);
                if (numTrendChart$lambda$71 == null) {
                    i2 = 6;
                    i3 = 733328855;
                } else {
                    int iIntValue = numTrendChart$lambda$71.intValue();
                    i2 = 6;
                    i3 = 733328855;
                    m8687TrendTipjt2gSs(series.get(iIntValue), usageReport, iIntValue, fM6302constructorimpl, localDate, composerStartRestartGroup, ((i4 << 3) & 112) | 3072 | ((i4 << 6) & 57344));
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, 0), 0.0f, Dp.m6302constructorimpl(i2), fM6302constructorimpl, 0.0f, 9, null);
                composer2 = composerStartRestartGroup;
                ComposerKt.sourceInformationMarkerStart(composer2, i3, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), r11);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, r11);
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM687paddingqDBjuR0$default);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                composerM3335constructorimpl = Updater.m3335constructorimpl(composer2);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                hint = MikaType.INSTANCE.getHint();
                TextKt.m2375Text4IGK_g(UsageCopy.axis$default(UsageCopy.INSTANCE, (UsageBucket) CollectionsKt.first((List) r5), usageReport.getStep(), localDate, false, 8, null), boxScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterStart()), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint, composer2, 0, 1572864, 65528);
                composer2.startReplaceGroup(-64955229);
                if (r5.size() > 2) {
                    TextKt.m2375Text4IGK_g(UsageCopy.axis$default(UsageCopy.INSTANCE, series.get(r5.size() / 2), usageReport.getStep(), localDate, false, 8, null), boxScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint, composer2, 0, 1572864, 65528);
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-64949335);
                if (r5.size() > 1) {
                    localDate2 = localDate;
                    TextKt.m2375Text4IGK_g(UsageCopy.INSTANCE.axis((UsageBucket) CollectionsKt.last((List) r5), usageReport.getStep(), localDate2, true), boxScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint, composer2, 0, 1572864, 65528);
                } else {
                    localDate2 = localDate;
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
            }
            usageScreenKt$TrendChart$3$2$1RememberedValue = new UsageScreenKt$TrendChart$3$2$1(fM6302constructorimpl, z3, series, mutableState, null);
            composerStartRestartGroup.updateRememberedValue(usageScreenKt$TrendChart$3$2$1RememberedValue);
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierPointerInput2 = SuspendingPointerInputFilterKt.pointerInput(modifierSemantics$default, series, boolValueOf, (Function2) usageScreenKt$TrendChart$3$2$1RememberedValue);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            zChanged = composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changedInstance(series) | composerStartRestartGroup.changed(colors) | composerStartRestartGroup.changedInstance(arrayList6) | composerStartRestartGroup.changed(jNiceMax) | composerStartRestartGroup.changed(num);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                r11 = 0;
                Function1 function2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        return UsageScreenKt.TrendChart$lambda$83$lambda$81$lambda$80(fM6302constructorimpl, z3, series, colors, arrayList6, jNiceMax, num, (DrawScope) obj6);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function2);
                objRememberedValue = function2;
            } else {
                r11 = 0;
                Function1 function3 = new Function1() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        return UsageScreenKt.TrendChart$lambda$83$lambda$81$lambda$80(fM6302constructorimpl, z3, series, colors, arrayList6, jNiceMax, num, (DrawScope) obj6);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function3);
                objRememberedValue = function3;
            }
            composerStartRestartGroup.endReplaceGroup();
            CanvasKt.Canvas(modifierPointerInput2, (Function1) objRememberedValue, composerStartRestartGroup, r11);
            float f3 = -7;
            GridLabel(UsageCopy.INSTANCE.tokens(jNiceMax), OffsetKt.m644offsetVpY3zN4$default(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), 0.0f, Dp.m6302constructorimpl(f3), 1, null), composerStartRestartGroup, r11);
            GridLabel(UsageCopy.INSTANCE.tokens(jNiceMax / ((long) 2)), OffsetKt.m644offsetVpY3zN4$default(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m6302constructorimpl(f3), 1, null), composerStartRestartGroup, r11);
            numTrendChart$lambda$71 = TrendChart$lambda$71(mutableState);
            composerStartRestartGroup.startReplaceGroup(-32954619);
            if (numTrendChart$lambda$71 == null) {
                i2 = 6;
                i3 = 733328855;
            } else {
                int iIntValue2 = numTrendChart$lambda$71.intValue();
                i2 = 6;
                i3 = 733328855;
                m8687TrendTipjt2gSs(series.get(iIntValue2), usageReport, iIntValue2, fM6302constructorimpl, localDate, composerStartRestartGroup, ((i4 << 3) & 112) | 3072 | ((i4 << 6) & 57344));
                Unit unit3 = Unit.INSTANCE;
                Unit unit4 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM687paddingqDBjuR0$default2 = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, 0), 0.0f, Dp.m6302constructorimpl(i2), fM6302constructorimpl, 0.0f, 9, null);
            composer2 = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerStart(composer2, i3, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), r11);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, r11);
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierM687paddingqDBjuR0$default2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            composerM3335constructorimpl = Updater.m3335constructorimpl(composer2);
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
            ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            hint = MikaType.INSTANCE.getHint();
            TextKt.m2375Text4IGK_g(UsageCopy.axis$default(UsageCopy.INSTANCE, (UsageBucket) CollectionsKt.first((List) r5), usageReport.getStep(), localDate, false, 8, null), boxScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterStart()), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint, composer2, 0, 1572864, 65528);
            composer2.startReplaceGroup(-64955229);
            if (r5.size() > 2) {
                TextKt.m2375Text4IGK_g(UsageCopy.axis$default(UsageCopy.INSTANCE, series.get(r5.size() / 2), usageReport.getStep(), localDate, false, 8, null), boxScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint, composer2, 0, 1572864, 65528);
            }
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(-64949335);
            if (r5.size() > 1) {
                localDate2 = localDate;
                TextKt.m2375Text4IGK_g(UsageCopy.INSTANCE.axis((UsageBucket) CollectionsKt.last((List) r5), usageReport.getStep(), localDate2, true), boxScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint, composer2, 0, 1572864, 65528);
            } else {
                localDate2 = localDate;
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj6, Object obj7) {
                    return UsageScreenKt.TrendChart$lambda$85(usageReport, str, localDate2, i, (Composer) obj6, ((Integer) obj7).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer TrendChart$lambda$71(MutableState<Integer> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TrendChart$lambda$83$lambda$74$lambda$73(UsageReport usageReport, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, UsageCopy.INSTANCE.getTREND() + "，" + UsageCopy.INSTANCE.stepLabel(usageReport.getStep()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:52:0x01ef  */
    public static final Unit TrendChart$lambda$83$lambda$81$lambda$80(float f, boolean z, List list, MikaColors mikaColors, List list2, long j, Integer num, DrawScope drawScope) {
        char c;
        float fCoerceAtLeast;
        long jM3841copywmQWz5c$default;
        Color color;
        DrawScope Canvas = drawScope;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float fM3670getWidthimpl = Size.m3670getWidthimpl(drawScope.mo4398getSizeNHjbRc()) - Canvas.mo375toPx0680j_4(f);
        float f2 = z ? Canvas.mo375toPx0680j_4(f) : 0.0f;
        float fM3667getHeightimpl = Size.m3667getHeightimpl(drawScope.mo4398getSizeNHjbRc());
        float f3 = 2;
        float f4 = Canvas.mo375toPx0680j_4(Dp.m6302constructorimpl(f3));
        int size = list.size();
        float f5 = size - 1;
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast((fM3670getWidthimpl - (f4 * f5)) / size, 1.0f);
        int i = 1;
        float f6 = size > 1 ? (fM3670getWidthimpl - fCoerceAtLeast2) / f5 : 0.0f;
        float f7 = 3;
        PathEffect pathEffectDashPathEffect$default = PathEffect.Companion.dashPathEffect$default(PathEffect.INSTANCE, new float[]{Canvas.mo375toPx0680j_4(Dp.m6302constructorimpl(f7)), Canvas.mo375toPx0680j_4(Dp.m6302constructorimpl(f7))}, 0.0f, 2, null);
        Iterator it = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.0f), Float.valueOf(0.5f)}).iterator();
        while (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue() * fM3667getHeightimpl;
            DrawScope.m4384drawLineNGM6Ib0$default(drawScope, mikaColors.getGrid(), androidx.compose.ui.geometry.OffsetKt.Offset(f2, fFloatValue), androidx.compose.ui.geometry.OffsetKt.Offset(f2 + fM3670getWidthimpl, fFloatValue), Canvas.mo375toPx0680j_4(Dp.m6302constructorimpl(i)), 0, pathEffectDashPathEffect$default, 0.0f, null, 0, TarConstants.XSTAR_MULTIVOLUME_OFFSET, null);
            Canvas = drawScope;
            f3 = f3;
            fCoerceAtLeast2 = fCoerceAtLeast2;
            fM3667getHeightimpl = fM3667getHeightimpl;
            i = 1;
        }
        float f8 = fCoerceAtLeast2;
        float f9 = f3;
        float f10 = fM3667getHeightimpl;
        DrawScope.m4384drawLineNGM6Ib0$default(drawScope, mikaColors.getGrid(), androidx.compose.ui.geometry.OffsetKt.Offset(f2, f10), androidx.compose.ui.geometry.OffsetKt.Offset(f2 + fM3670getWidthimpl, f10), drawScope.mo375toPx0680j_4(Dp.m6302constructorimpl(1)), 0, null, 0.0f, null, 0, 496, null);
        int i2 = 0;
        for (Object obj : list2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            List list3 = (List) obj;
            float f11 = f8;
            float f12 = f2 + (z ? (fM3670getWidthimpl - f11) - (i2 * f6) : i2 * f6);
            int i4 = 0;
            float f13 = f10;
            for (Object obj2 : list3) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                StackPart stackPart = (StackPart) obj2;
                boolean z2 = i4 == CollectionsKt.getLastIndex(list3);
                float tokens = (stackPart.getTokens() * f10) / j;
                if (z2) {
                    fCoerceAtLeast = tokens;
                    c = 0;
                } else {
                    c = 0;
                    fCoerceAtLeast = RangesKt.coerceAtLeast(tokens - f4, 0.5f);
                }
                long seriesOther = (stackPart.getSlot() == null || (color = (Color) CollectionsKt.getOrNull(mikaColors.getSeries(), stackPart.getSlot().intValue())) == null) ? mikaColors.getSeriesOther() : color.m3852unboximpl();
                if (num == null) {
                    jM3841copywmQWz5c$default = seriesOther;
                } else {
                    int slot = stackPart.getSlot();
                    if (slot == null) {
                        slot = -1;
                    }
                    if (Intrinsics.areEqual(num, slot)) {
                        jM3841copywmQWz5c$default = seriesOther;
                    } else {
                        jM3841copywmQWz5c$default = Color.m3841copywmQWz5c$default(seriesOther, Color.m3844getAlphaimpl(seriesOther) * 0.25f, 0.0f, 0.0f, 0.0f, 14, null);
                    }
                }
                if (z2) {
                    float fCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtMost(drawScope.mo375toPx0680j_4(Dp.m6302constructorimpl(4)), f11 / f9), fCoerceAtLeast);
                    Path Path = AndroidPath_androidKt.Path();
                    Path.addRoundRect$default(Path, new RoundRect(f12, f13 - fCoerceAtLeast, f12 + f11, f13, CornerRadiusKt.CornerRadius$default(fCoerceAtMost, 0.0f, 2, null), CornerRadiusKt.CornerRadius$default(fCoerceAtMost, 0.0f, 2, null), 0L, 0L, 192, null), null, 2, null);
                    DrawScope.m4388drawPathLG529CI$default(drawScope, Path, jM3841copywmQWz5c$default, 0.0f, null, null, 0, 60, null);
                } else {
                    DrawScope.m4392drawRectnJ9OG0$default(drawScope, jM3841copywmQWz5c$default, androidx.compose.ui.geometry.OffsetKt.Offset(f12, f13 - fCoerceAtLeast), androidx.compose.ui.geometry.SizeKt.Size(f11, fCoerceAtLeast), 0.0f, null, null, 0, 120, null);
                }
                f13 -= tokens;
                i4 = i5;
                f11 = f11;
                f12 = f12;
            }
            f8 = f11;
            i2 = i3;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: LegendItem-Iv8Zu3U, reason: not valid java name */
    public static final void m8685LegendItemIv8Zu3U(final long j, final String str, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1289225259);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1289225259, i3, -1, "com.wangzan101.mika.settings.ui.LegendItem (UsageScreen.kt:643)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(5));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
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
            BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(9)), j, LegendShape), composerStartRestartGroup, 0);
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(str, (Modifier) null, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, (i3 >> 3) & 14, 1575936, 57338);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UsageScreenKt.LegendItem_Iv8Zu3U$lambda$87(j, str, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void GridLabel(final String str, final Modifier modifier, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1274975829);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1274975829, i3, -1, "com.wangzan101.mika.settings.ui.GridLabel (UsageScreen.kt:653)");
            }
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(str, SizeKt.m733width3ABfNKs(modifier, Dp.m6302constructorimpl(34)), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6184boximpl(TextAlign.INSTANCE.m6192getEnde0LSkKk()), 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, GridText, composer2, i3 & 14, 1575936, 56824);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UsageScreenKt.GridLabel$lambda$88(str, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: TrendTip--jt2gSs, reason: not valid java name */
    private static final void m8687TrendTipjt2gSs(final UsageBucket usageBucket, final UsageReport usageReport, final int i, final float f, final LocalDate localDate, Composer composer, final int i2) {
        Composer composer2;
        String strProviderName;
        Composer composerStartRestartGroup = composer.startRestartGroup(-915570923);
        int i3 = (i2 & 6) == 0 ? (composerStartRestartGroup.changedInstance(usageBucket) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(usageReport) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(f) ? 2048 : 1024;
        }
        if ((i2 & CpioConstants.C_ISBLK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(localDate) ? 16384 : 8192;
        }
        if ((i3 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-915570923, i3, -1, "com.wangzan101.mika.settings.ui.TrendTip (UsageScreen.kt:661)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localLayoutDirection);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final boolean z = objConsume == LayoutDirection.Rtl;
            List<Map.Entry> listSortedWith = CollectionsKt.sortedWith(usageBucket.getByProvider().entrySet(), new Comparator() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$TrendTip--jt2gSs$$inlined$sortedByDescending$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues((Long) ((Map.Entry) t2).getValue(), (Long) ((Map.Entry) t).getValue());
                }
            });
            Modifier.Companion companion = Modifier.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance = ((i3 & 7168) == 2048) | composerStartRestartGroup.changedInstance(usageReport) | ((i3 & 896) == 256) | composerStartRestartGroup.changed(z);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function3() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return UsageScreenKt.TrendTip__jt2gSs$lambda$92$lambda$91(f, usageReport, i, z, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m684paddingVpY3zN4(BackgroundKt.m237backgroundbw27NRU(LayoutModifierKt.layout(companion, (Function3) objRememberedValue), colors.getInk(), TipShape), Dp.m6302constructorimpl(9), Dp.m6302constructorimpl(6)), "usage-chart-tip");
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
            TextKt.m2375Text4IGK_g(UsageCopy.INSTANCE.period(usageBucket, usageReport.getStep(), localDate) + " · " + UsageCopy.INSTANCE.tokens(usageBucket.getTokens()), (Modifier) null, colors.getBg(), 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TipText, composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 1575936, 57306);
            Composer composer3 = composerStartRestartGroup;
            composer3.startReplaceGroup(-834115862);
            for (Map.Entry entry : listSortedWith) {
                String str = (String) entry.getKey();
                long jLongValue = ((Number) entry.getValue()).longValue();
                ProviderUsage providerUsageProvider = usageReport.provider(str);
                if (providerUsageProvider != null && (strProviderName = UsageCopy.INSTANCE.providerName(providerUsageProvider)) != null) {
                    str = strProviderName;
                }
                Composer composer4 = composer3;
                TextKt.m2375Text4IGK_g(str + "\u3000" + UsageCopy.INSTANCE.tokens(jLongValue), (Modifier) null, colors.getBg(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TipText, composer4, 0, 1575936, 57338);
                composer3 = composer4;
            }
            composer2 = composer3;
            composer2.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UsageScreenKt.TrendTip__jt2gSs$lambda$96(usageBucket, usageReport, i, f, localDate, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeasureResult TrendTip__jt2gSs$lambda$92$lambda$91(final float f, final UsageReport usageReport, final int i, final boolean z, final MeasureScope layout, Measurable m, final Constraints constraints) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Intrinsics.checkNotNullParameter(m, "m");
        final Placeable placeableMo5178measureBRTryo0 = m.mo5178measureBRTryo0(Constraints.m6246copyZbe2FdA$default(constraints.getValue(), 0, 0, 0, 0, 10, null));
        return MeasureScope.layout$default(layout, Constraints.m6255getMaxWidthimpl(constraints.getValue()), placeableMo5178measureBRTryo0.getHeight(), null, new Function1() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UsageScreenKt.TrendTip__jt2gSs$lambda$92$lambda$91$lambda$90(constraints, layout, f, usageReport, i, z, placeableMo5178measureBRTryo0, (Placeable.PlacementScope) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TrendTip__jt2gSs$lambda$92$lambda$91$lambda$90(Constraints constraints, MeasureScope measureScope, float f, UsageReport usageReport, int i, boolean z, Placeable placeable, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        float fM6255getMaxWidthimpl = ((Constraints.m6255getMaxWidthimpl(constraints.getValue()) - measureScope.mo369roundToPx0680j_4(f)) / usageReport.getSeries().size()) * (i + 0.5f);
        if (z) {
            fM6255getMaxWidthimpl = Constraints.m6255getMaxWidthimpl(constraints.getValue()) - fM6255getMaxWidthimpl;
        }
        Placeable.PlacementScope.place$default(layout, placeable, RangesKt.coerceIn((int) (fM6255getMaxWidthimpl - (placeable.getWidth() / 2.0f)), 0, RangesKt.coerceAtLeast(Constraints.m6255getMaxWidthimpl(constraints.getValue()) - placeable.getWidth(), 0)), 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    private static final void UsageRangePicker(final LocalDate localDate, final LocalDate localDate2, final LocalDate localDate3, final Function2<? super LocalDate, ? super LocalDate, Unit> function2, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2126492258);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(localDate) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(localDate2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(localDate3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 16384 : 8192;
        }
        int i3 = i2;
        if ((i3 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2126492258, i3, -1, "com.wangzan101.mika.settings.ui.UsageRangePicker (UsageScreen.kt:693)");
            }
            final LocalDate localDateMinusDays = localDate.minusDays(400L);
            final DateRangePickerState dateRangePickerStateM1729rememberDateRangePickerStateIlFM19s = DateRangePickerKt.m1729rememberDateRangePickerStateIlFM19s(Long.valueOf(UsageRangePicker$millis(localDate2 == null ? localDate.minusDays(6L) : localDate2)), Long.valueOf(UsageRangePicker$millis(localDate3 == null ? localDate : localDate3)), null, new IntRange(localDateMinusDays.getYear(), localDate.getYear()), 0, new SelectableDates() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$UsageRangePicker$state$3
                @Override // androidx.compose.material3.SelectableDates
                public boolean isSelectableDate(long utcTimeMillis) {
                    LocalDate localDateUsageRangePicker$date = UsageScreenKt.UsageRangePicker$date(utcTimeMillis);
                    return localDateUsageRangePicker$date.compareTo((ChronoLocalDate) localDateMinusDays) >= 0 && localDateUsageRangePicker$date.compareTo((ChronoLocalDate) localDate) <= 0;
                }

                @Override // androidx.compose.material3.SelectableDates
                public boolean isSelectableYear(int year) {
                    return year <= localDate.getYear() && localDateMinusDays.getYear() <= year;
                }
            }, composerStartRestartGroup, 0, 20);
            composer2 = composerStartRestartGroup;
            DatePickerDialog_androidKt.m1706DatePickerDialogGmEhDVc(function0, ComposableLambdaKt.rememberComposableLambda(-479334284, true, new C16561(dateRangePickerStateM1729rememberDateRangePickerStateIlFM19s.getSelectedStartDateMillis(), dateRangePickerStateM1729rememberDateRangePickerStateIlFM19s.getSelectedEndDateMillis(), function2), composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(2046161398, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt.UsageRangePicker.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i4) {
                    if ((i4 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2046161398, i4, -1, "com.wangzan101.mika.settings.ui.UsageRangePicker.<anonymous> (UsageScreen.kt:716)");
                    }
                    ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$UsageScreenKt.INSTANCE.getLambda$390144819$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, 0.0f, null, null, ComposableLambdaKt.rememberComposableLambda(1790312779, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt.UsageRangePicker.3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                    invoke(columnScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope DatePickerDialog, Composer composer3, int i4) {
                    int i5;
                    Intrinsics.checkNotNullParameter(DatePickerDialog, "$this$DatePickerDialog");
                    if ((i4 & 6) == 0) {
                        i5 = (composer3.changed(DatePickerDialog) ? 4 : 2) | i4;
                    } else {
                        i5 = i4;
                    }
                    if ((i5 & 19) == 18 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1790312779, i5, -1, "com.wangzan101.mika.settings.ui.UsageRangePicker.<anonymous> (UsageScreen.kt:718)");
                    }
                    DateRangePickerKt.DateRangePicker(dateRangePickerStateM1729rememberDateRangePickerStateIlFM19s, ColumnScope.weight$default(DatePickerDialog, Modifier.INSTANCE, 1.0f, false, 2, null), null, null, null, false, null, composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 92);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composer2, ((i3 >> 12) & 14) | 100666416, 244);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UsageScreenKt.UsageRangePicker$lambda$99(localDate, localDate2, localDate3, function2, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long UsageRangePicker$millis(LocalDate localDate) {
        return localDate.atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LocalDate UsageRangePicker$date(long j) {
        return Instant.ofEpochMilli(j).atZone(ZoneOffset.UTC).toLocalDate();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.UsageScreenKt$UsageRangePicker$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UsageScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C16561 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Long $end;
        final /* synthetic */ Function2<LocalDate, LocalDate, Unit> $onPicked;
        final /* synthetic */ Long $start;

        /* JADX WARN: Multi-variable type inference failed */
        C16561(Long l, Long l2, Function2<? super LocalDate, ? super LocalDate, Unit> function2) {
            this.$start = l;
            this.$end = l2;
            this.$onPicked = function2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Long l, Long l2, Function2 function2) {
            if (l != null && l2 != null) {
                LocalDate localDateUsageRangePicker$date = UsageScreenKt.UsageRangePicker$date(l.longValue());
                Intrinsics.checkNotNullExpressionValue(localDateUsageRangePicker$date, "access$UsageRangePicker$date(...)");
                LocalDate localDateUsageRangePicker$date2 = UsageScreenKt.UsageRangePicker$date(l2.longValue());
                Intrinsics.checkNotNullExpressionValue(localDateUsageRangePicker$date2, "access$UsageRangePicker$date(...)");
                function2.invoke(localDateUsageRangePicker$date, localDateUsageRangePicker$date2);
            }
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-479334284, i, -1, "com.wangzan101.mika.settings.ui.UsageRangePicker.<anonymous> (UsageScreen.kt:712)");
            }
            composer.startReplaceGroup(-1746271574);
            boolean zChanged = composer.changed(this.$start) | composer.changed(this.$end) | composer.changed(this.$onPicked);
            final Long l = this.$start;
            final Long l2 = this.$end;
            final Function2<LocalDate, LocalDate, Unit> function2 = this.$onPicked;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$UsageRangePicker$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UsageScreenKt.C16561.invoke$lambda$1$lambda$0(l, l2, function2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            composer.endReplaceGroup();
            ButtonKt.TextButton(function0, null, (this.$start == null || this.$end == null) ? false : true, null, null, null, null, null, null, ComposableSingletons$UsageScreenKt.INSTANCE.m8517getLambda$2135350863$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    private static final long UsageScreen$lambda$19(State<Long> state) {
        return state.getValue().longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Provider> UsageScreen$lambda$20(State<? extends List<Provider>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UsageReport UsageScreen$lambda$23(State<UsageReport> state) {
        return state.getValue();
    }
}
