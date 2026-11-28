package com.wangzan101.mika.task.ui;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DatePickerDialog_androidKt;
import androidx.compose.material3.DatePickerKt;
import androidx.compose.material3.DatePickerState;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.core.trigger.ConditionNotify;
import com.wangzan101.mika.core.trigger.PlanDraft;
import com.wangzan101.mika.core.trigger.PlanEditorKt;
import com.wangzan101.mika.core.trigger.PlanRepeat;
import com.wangzan101.mika.core.trigger.PlanValidation;
import com.wangzan101.mika.core.trigger.PlanValidationException;
import com.wangzan101.mika.core.trigger.TriggerDefinition;
import com.wangzan101.mika.core.trigger.TriggersKt;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.KeyboardDismissKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: PlanEditorDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aM\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0002\u0010\f\u001ar\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00052\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007¢\u0006\u0002\b\u0018H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a3\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010 \u001aQ\u0010!\u001a\u00020\u00012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00010\t2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00010\t2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010)\u001a7\u0010*\u001a\u00020\u00012\u0006\u0010+\u001a\u00020,2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00010\tH\u0003¢\u0006\u0002\u0010.\u001a?\u0010/\u001a\u00020\u00012\u0006\u0010+\u001a\u00020$2\u0006\u00100\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00010\tH\u0003¢\u0006\u0002\u00101\u001aC\u00105\u001a\u00020\u00012\u0006\u00106\u001a\u00020&2\u0006\u0010+\u001a\u00020&2\u0006\u0010\u0011\u001a\u00020\u00052\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u00107\u001a\u000208H\u0003¢\u0006\u0002\u00109\u001a9\u0010:\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010;\u001a\u00020\u00152\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\u0011\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010=\u001a\u0015\u0010>\u001a\u00020\u00052\u0006\u0010?\u001a\u00020@H\u0003¢\u0006\u0002\u0010A\"\u0010\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0004\n\u0002\u00104¨\u0006B²\u0006\n\u0010C\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010D\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010E\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\f\u0010F\u001a\u0004\u0018\u00010GX\u008a\u008e\u0002²\u0006\n\u0010H\u001a\u00020&X\u008a\u008e\u0002²\u0006\n\u0010I\u001a\u00020&X\u008a\u008e\u0002²\u0006\n\u0010J\u001a\u00020&X\u008a\u0084\u0002"}, d2 = {"PlanEditorDialog", "", "original", "Lcom/wangzan101/mika/core/trigger/TriggerDefinition;", "newThreadId", "", "onDismiss", "Lkotlin/Function0;", "onSave", "Lkotlin/Function1;", "initialDraft", "Lcom/wangzan101/mika/core/trigger/PlanDraft;", "(Lcom/wangzan101/mika/core/trigger/TriggerDefinition;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/trigger/PlanDraft;Landroidx/compose/runtime/Composer;II)V", "PlanField", "value", "onValueChange", "label", "tag", "keyboardType", "Landroidx/compose/ui/text/input/KeyboardType;", "singleLine", "", "placeholder", "trailing", "Landroidx/compose/runtime/Composable;", "PlanField-Dp13Hfc", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "FieldIconButton", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "description", "onClick", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ClockChips", "entries", "", "Ljava/time/LocalTime;", "onEdit", "", "onRemove", "onAdd", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PlanDatePickerDialog", "initial", "Ljava/time/LocalDate;", "onPicked", "(Ljava/time/LocalDate;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "PlanTimePickerDialog", TerminalActivity.EXTRA_TITLE, "(Ljava/time/LocalTime;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "WheelItem", "Landroidx/compose/ui/unit/Dp;", "F", "NumberWheel", "count", "modifier", "Landroidx/compose/ui/Modifier;", "(IILjava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "PlanSwitch", UiStates.CHECKED, "onChange", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "planValidationText", HelperHandoff.KEY_REASON, "Lcom/wangzan101/mika/core/trigger/PlanValidation;", "(Lcom/wangzan101/mika/core/trigger/PlanValidation;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "app_release", "draft", "attempted", "pickingDate", "pickingTime", "Lcom/wangzan101/mika/task/ui/TimeTarget;", "hour", "minute", UiStates.SELECTED}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PlanEditorDialogKt {
    private static final float WheelItem = Dp.m6302constructorimpl(40);

    /* JADX INFO: compiled from: PlanEditorDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlanValidation.values().length];
            try {
                iArr[PlanValidation.MissingContent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlanValidation.ContentTooLong.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlanValidation.ConditionTooLong.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PlanValidation.ReminderWithCondition.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PlanValidation.InvalidFirstTime.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PlanValidation.TimeNotFuture.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PlanValidation.InvalidInterval.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PlanValidation.InvalidClock.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[PlanValidation.InvalidZone.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[PlanValidation.InvalidWeekdays.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[PlanValidation.InvalidCooldown.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ClockChips$lambda$31(List list, Function1 function1, Function1 function2, Function0 function0, int i, Composer composer, int i2) {
        ClockChips(list, function1, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FieldIconButton$lambda$30(ImageVector imageVector, String str, String str2, Function0 function0, int i, Composer composer, int i2) {
        FieldIconButton(imageVector, str, str2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NumberWheel$lambda$52(int i, int i2, String str, Function1 function1, Modifier modifier, int i3, int i4, Composer composer, int i5) {
        NumberWheel(i, i2, str, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanDatePickerDialog$lambda$32(LocalDate localDate, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        PlanDatePickerDialog(localDate, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanEditorDialog$lambda$26(TriggerDefinition triggerDefinition, String str, Function0 function0, Function1 function1, PlanDraft planDraft, int i, int i2, Composer composer, int i3) {
        PlanEditorDialog(triggerDefinition, str, function0, function1, planDraft, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanField_Dp13Hfc$lambda$28(String str, Function1 function1, String str2, String str3, int i, boolean z, String str4, Function2 function2, int i2, int i3, Composer composer, int i4) {
        m8956PlanFieldDp13Hfc(str, function1, str2, str3, i, z, str4, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanSwitch$lambda$54(String str, boolean z, Function1 function1, String str2, int i, Composer composer, int i2) {
        PlanSwitch(str, z, function1, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanTimePickerDialog$lambda$39(LocalTime localTime, String str, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        PlanTimePickerDialog(localTime, str, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0157  */
    /* JADX WARN: Code duplicated, block: B:102:0x015f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0173  */
    /* JADX WARN: Code duplicated, block: B:106:0x0178  */
    /* JADX WARN: Code duplicated, block: B:109:0x0186  */
    /* JADX WARN: Code duplicated, block: B:111:0x018e  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:115:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:118:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:120:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:129:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:132:0x020d  */
    /* JADX WARN: Code duplicated, block: B:145:0x026a  */
    /* JADX WARN: Code duplicated, block: B:146:0x026d  */
    /* JADX WARN: Code duplicated, block: B:149:0x0281  */
    /* JADX WARN: Code duplicated, block: B:151:0x0296  */
    /* JADX WARN: Code duplicated, block: B:155:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:158:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:160:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:163:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:165:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:167:0x0309  */
    /* JADX WARN: Code duplicated, block: B:170:0x0322  */
    /* JADX WARN: Code duplicated, block: B:171:0x0328  */
    /* JADX WARN: Code duplicated, block: B:173:0x032e  */
    /* JADX WARN: Code duplicated, block: B:175:0x0343  */
    /* JADX WARN: Code duplicated, block: B:177:0x0349  */
    /* JADX WARN: Code duplicated, block: B:179:0x0353  */
    /* JADX WARN: Code duplicated, block: B:181:0x0357  */
    /* JADX WARN: Code duplicated, block: B:183:0x0360  */
    /* JADX WARN: Code duplicated, block: B:186:0x0371  */
    /* JADX WARN: Code duplicated, block: B:187:0x0375  */
    /* JADX WARN: Code duplicated, block: B:190:0x037f  */
    /* JADX WARN: Code duplicated, block: B:193:0x038a  */
    /* JADX WARN: Code duplicated, block: B:196:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:198:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:201:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:203:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:207:0x047e  */
    /* JADX WARN: Code duplicated, block: B:211:0x0488  */
    /* JADX WARN: Code duplicated, block: B:213:0x049e  */
    /* JADX WARN: Code duplicated, block: B:221:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00da  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:81:0x0105  */
    /* JADX WARN: Code duplicated, block: B:82:0x010a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0118  */
    /* JADX WARN: Code duplicated, block: B:87:0x0120 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0122  */
    /* JADX WARN: Code duplicated, block: B:90:0x0128 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x012a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0133  */
    /* JADX WARN: Code duplicated, block: B:96:0x0143  */
    /* JADX WARN: Code duplicated, block: B:97:0x0148  */
    public static final void PlanEditorDialog(final TriggerDefinition triggerDefinition, final String newThreadId, final Function0<Unit> onDismiss, final Function1<? super TriggerDefinition, Unit> onSave, PlanDraft planDraft, Composer composer, final int i, final int i2) {
        int i3;
        PlanDraft planDraft2;
        int i4;
        PlanDraft planDraft3;
        String id;
        boolean zChanged;
        Object objRememberedValue;
        String string;
        String id2;
        boolean zChanged2;
        Object objRememberedValue2;
        PlanDraft planDraftNewPlanDraft$default;
        MutableState mutableState;
        String id3;
        boolean zChanged3;
        Object objRememberedValue3;
        String id4;
        boolean zChanged4;
        Object objRememberedValue4;
        MutableState mutableState2;
        String id5;
        boolean zChanged5;
        Object objRememberedValue5;
        MutableState mutableState3;
        Object objM9749constructorimpl;
        ZoneId zoneId;
        List<LocalTime> listPlanClockEntries;
        List<LocalTime> list;
        ZoneId zoneId2;
        MutableState mutableState4;
        MutableState mutableState5;
        MutableState mutableState6;
        final PlanDraft planDraft4;
        LocalTime localTimeOf;
        int i5;
        Object objM9749constructorimpl2;
        final Object obj;
        Object obj2;
        ZoneId zoneId3;
        final MutableState mutableState7;
        final MutableState mutableState8;
        int i6;
        final TimeTarget timeTargetPlanEditorDialog$lambda$11;
        Integer index;
        List<LocalTime> list2;
        LocalTime localTime;
        int i7;
        LocalTime localTime2;
        boolean zChanged6;
        Object objRememberedValue6;
        final MutableState mutableState9;
        boolean zChangedInstance;
        Object objRememberedValue7;
        MutableState mutableState10;
        LocalDateTime planEditorTime;
        LocalTime localTimeOf2;
        Composer composer2;
        final PlanDraft planDraft5;
        LocalDateTime planEditorTime2;
        LocalDate localDate;
        boolean zChanged7;
        Object objRememberedValue8;
        boolean zChanged8;
        Object objRememberedValue9;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(newThreadId, "newThreadId");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onSave, "onSave");
        Composer composerStartRestartGroup = composer.startRestartGroup(-210338183);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(triggerDefinition) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(newThreadId) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onDismiss) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onSave) ? 2048 : 1024;
        }
        int i8 = i2 & 16;
        if (i8 == 0) {
            if ((i & CpioConstants.C_ISBLK) == 0) {
                planDraft2 = planDraft;
                i3 |= composerStartRestartGroup.changedInstance(planDraft2) ? 16384 : 8192;
            }
            i4 = i3;
            if ((i4 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                if (i8 != 0) {
                    planDraft3 = null;
                } else {
                    planDraft3 = planDraft2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-210338183, i4, -1, "com.wangzan101.mika.task.ui.PlanEditorDialog (PlanEditorDialog.kt:109)");
                }
                if (triggerDefinition != null) {
                    id = triggerDefinition.getId();
                } else {
                    id = null;
                }
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(id);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    if (triggerDefinition != null || (string = triggerDefinition.getId()) == null) {
                        string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    }
                    objRememberedValue = string;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                String str = (String) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                if (triggerDefinition != null) {
                    id2 = triggerDefinition.getId();
                } else {
                    id2 = null;
                }
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged2 = composerStartRestartGroup.changed(id2);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    if (triggerDefinition != null || (planDraftNewPlanDraft$default = PlanEditorKt.toPlanDraft(triggerDefinition)) == null) {
                        if (planDraft3 == null) {
                            planDraftNewPlanDraft$default = PlanEditorKt.newPlanDraft$default(System.currentTimeMillis(), null, 2, null);
                        } else {
                            planDraftNewPlanDraft$default = planDraft3;
                        }
                    }
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(planDraftNewPlanDraft$default, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                if (triggerDefinition != null) {
                    id3 = triggerDefinition.getId();
                } else {
                    id3 = null;
                }
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged3 = composerStartRestartGroup.changed(id3);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                final MutableState mutableState11 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                if (triggerDefinition != null) {
                    id4 = triggerDefinition.getId();
                } else {
                    id4 = null;
                }
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged4 = composerStartRestartGroup.changed(id4);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState2 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                if (triggerDefinition != null) {
                    id5 = triggerDefinition.getId();
                } else {
                    id5 = null;
                }
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged5 = composerStartRestartGroup.changed(id5);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState3 = (MutableState) objRememberedValue5;
                composerStartRestartGroup.endReplaceGroup();
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ZoneId.of(StringsKt.trim((CharSequence) PlanEditorDialog$lambda$2(mutableState).getZone()).toString()));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
                    objM9749constructorimpl = ZoneId.systemDefault();
                }
                zoneId = (ZoneId) objM9749constructorimpl;
                listPlanClockEntries = PlanEditorKt.planClockEntries(PlanEditorDialog$lambda$2(mutableState).getClock());
                if (listPlanClockEntries == null) {
                    listPlanClockEntries = CollectionsKt.emptyList();
                }
                list = listPlanClockEntries;
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    zoneId2 = zoneId;
                    mutableState4 = mutableState3;
                    mutableState5 = mutableState2;
                    mutableState6 = mutableState;
                    planDraft4 = planDraft3;
                    localTimeOf = null;
                    i5 = i4;
                    try {
                        objM9749constructorimpl2 = Result.m9749constructorimpl(PlanEditorKt.editedTrigger$default(PlanEditorDialog$lambda$2(mutableState), triggerDefinition, str, newThreadId, System.currentTimeMillis(), null, 32, null));
                    } catch (Throwable th2) {
                        th = th2;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th3) {
                    th = th3;
                    zoneId2 = zoneId;
                    mutableState4 = mutableState3;
                    mutableState5 = mutableState2;
                    mutableState6 = mutableState;
                    planDraft4 = planDraft3;
                    localTimeOf = null;
                    i5 = i4;
                }
                obj = objM9749constructorimpl2;
                if (Result.m9755isFailureimpl(obj)) {
                    obj2 = localTimeOf;
                } else {
                    obj2 = obj;
                }
                final TriggerDefinition triggerDefinition2 = (TriggerDefinition) obj2;
                composerStartRestartGroup.startReplaceGroup(-271495632);
                if (PlanEditorDialog$lambda$8(mutableState5)) {
                    String firstAt = PlanEditorDialog$lambda$2(mutableState6).getFirstAt();
                    String id6 = zoneId2.getId();
                    Intrinsics.checkNotNullExpressionValue(id6, "getId(...)");
                    planEditorTime2 = PlanEditorKt.parsePlanEditorTime(firstAt, id6);
                    if (planEditorTime2 != null || (localDate = planEditorTime2.toLocalDate()) == null) {
                        zoneId3 = zoneId2;
                        localDate = Instant.now().atZone(zoneId3).toLocalDate();
                    } else {
                        zoneId3 = zoneId2;
                    }
                    Intrinsics.checkNotNull(localDate);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    mutableState7 = mutableState5;
                    zChanged7 = composerStartRestartGroup.changed(mutableState7);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged7 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PlanEditorDialogKt.PlanEditorDialog$lambda$17$lambda$16(mutableState7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    Function0 function0 = (Function0) objRememberedValue8;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    mutableState8 = mutableState4;
                    zChanged8 = composerStartRestartGroup.changed(mutableState7) | composerStartRestartGroup.changed(mutableState8);
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged8 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return PlanEditorDialogKt.PlanEditorDialog$lambda$19$lambda$18(mutableState7, mutableState8, (LocalDate) obj3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    i6 = 0;
                    PlanDatePickerDialog(localDate, function0, (Function1) objRememberedValue9, composerStartRestartGroup, 0);
                } else {
                    zoneId3 = zoneId2;
                    mutableState7 = mutableState5;
                    mutableState8 = mutableState4;
                    i6 = 0;
                }
                composerStartRestartGroup.endReplaceGroup();
                timeTargetPlanEditorDialog$lambda$11 = PlanEditorDialog$lambda$11(mutableState8);
                composerStartRestartGroup.startReplaceGroup(-271480847);
                if (timeTargetPlanEditorDialog$lambda$11 == null) {
                    list2 = list;
                    mutableState10 = mutableState6;
                } else {
                    if (timeTargetPlanEditorDialog$lambda$11 instanceof TimeTarget.FirstRun) {
                        String firstAt2 = PlanEditorDialog$lambda$2(mutableState6).getFirstAt();
                        String id7 = zoneId3.getId();
                        Intrinsics.checkNotNullExpressionValue(id7, "getId(...)");
                        planEditorTime = PlanEditorKt.parsePlanEditorTime(firstAt2, id7);
                        if (planEditorTime != null || (localTimeOf2 = planEditorTime.toLocalTime()) == null) {
                            localTimeOf2 = LocalTime.of(9, i6);
                        }
                        localTimeOf = localTimeOf2;
                        i7 = i6;
                        list2 = list;
                    } else {
                        if (!(timeTargetPlanEditorDialog$lambda$11 instanceof TimeTarget.Clock)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        index = ((TimeTarget.Clock) timeTargetPlanEditorDialog$lambda$11).getIndex();
                        if (index != null) {
                            list2 = list;
                            localTime2 = (LocalTime) CollectionsKt.getOrNull(list2, index.intValue());
                            if (localTime2 != null) {
                                localTimeOf = localTime2;
                                i7 = i6;
                            }
                        } else {
                            list2 = list;
                        }
                        localTime = (LocalTime) CollectionsKt.lastOrNull((List) list2);
                        if (localTime != null) {
                            localTimeOf = localTime.plusHours(1L);
                        }
                        i7 = 0;
                        if (localTimeOf == null) {
                            localTimeOf = LocalTime.of(9, 0);
                        }
                    }
                    Intrinsics.checkNotNull(localTimeOf);
                    String strTr = UiTextKt.tr(R.string.plans_pick_time, new Object[i7]);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged6 = composerStartRestartGroup.changed(mutableState8);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PlanEditorDialogKt.PlanEditorDialog$lambda$25$lambda$22$lambda$21(mutableState8);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    Function0 function1 = (Function0) objRememberedValue6;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    mutableState9 = mutableState6;
                    zChangedInstance = composerStartRestartGroup.changedInstance(timeTargetPlanEditorDialog$lambda$11) | composerStartRestartGroup.changed(mutableState9) | composerStartRestartGroup.changed(mutableState8);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return PlanEditorDialogKt.PlanEditorDialog$lambda$25$lambda$24$lambda$23(timeTargetPlanEditorDialog$lambda$11, mutableState9, mutableState8, (LocalTime) obj3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState10 = mutableState9;
                    PlanTimePickerDialog(localTimeOf, strTr, function1, (Function1) objRememberedValue7, composerStartRestartGroup, 0);
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                final MutableState mutableState12 = mutableState10;
                final List<LocalTime> list3 = list2;
                final MutableState mutableState13 = mutableState8;
                final MutableState mutableState14 = mutableState7;
                composer2 = composerStartRestartGroup;
                PlanDraft planDraft6 = planDraft4;
                DialogKt.MikaDialog(onDismiss, null, ComposableLambdaKt.rememberComposableLambda(385929122, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt.PlanEditorDialog.4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i9) {
                        int i10;
                        if ((i9 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(385929122, i9, -1, "com.wangzan101.mika.task.ui.PlanEditorDialog.<anonymous> (PlanEditorDialog.kt:173)");
                        }
                        if (triggerDefinition != null) {
                            i10 = R.string.plans_edit_title;
                        } else {
                            i10 = planDraft4 != null ? R.string.plans_copy : R.string.plans_create_title;
                        }
                        TextKt.m2375Text4IGK_g(UiTextKt.tr(i10, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-498806685, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt.PlanEditorDialog.5

                    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1, reason: invalid class name */
                    /* JADX INFO: compiled from: PlanEditorDialog.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                        final /* synthetic */ MutableState<Boolean> $attempted$delegate;
                        final /* synthetic */ Object $candidate;
                        final /* synthetic */ List<LocalTime> $clockEntries;
                        final /* synthetic */ MutableState<PlanDraft> $draft$delegate;
                        final /* synthetic */ MutableState<Boolean> $pickingDate$delegate;
                        final /* synthetic */ MutableState<TimeTarget> $pickingTime$delegate;
                        final /* synthetic */ TriggerDefinition $preview;

                        AnonymousClass1(MutableState<PlanDraft> mutableState, List<LocalTime> list, MutableState<TimeTarget> mutableState2, TriggerDefinition triggerDefinition, Object obj, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4) {
                            this.$draft$delegate = mutableState;
                            this.$clockEntries = list;
                            this.$pickingTime$delegate = mutableState2;
                            this.$preview = triggerDefinition;
                            this.$candidate = obj;
                            this.$pickingDate$delegate = mutableState3;
                            this.$attempted$delegate = mutableState4;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$37$lambda$1$lambda$0(MutableState mutableState, int i) {
                            String condition;
                            String cooldownMinutes;
                            PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                            boolean z = i == 1;
                            if (i != 1) {
                                condition = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getCondition();
                            } else {
                                condition = "";
                            }
                            if (i != 1) {
                                cooldownMinutes = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getCooldownMinutes();
                            } else {
                                cooldownMinutes = "";
                            }
                            PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : z, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : condition, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : cooldownMinutes));
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$37$lambda$3$lambda$2(MutableState mutableState, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                            PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : it, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$37$lambda$8$lambda$7(ColumnScope columnScope, MutableState mutableState, int i) {
                            Object objM9749constructorimpl;
                            PlanRepeat planRepeat = PlanRepeat.getEntries().get(i);
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                objM9749constructorimpl = Result.m9749constructorimpl(ZoneId.of(PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getZone()));
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                            }
                            if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
                                objM9749constructorimpl = ZoneId.systemDefault();
                            }
                            int value = Instant.now().atZone((ZoneId) objM9749constructorimpl).getDayOfWeek().getValue();
                            PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                            PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : planRepeat, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : (planRepeat == PlanRepeat.Weekly && PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getWeekdays().isEmpty()) ? SetsKt.setOf(Integer.valueOf(value)) : PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getWeekdays(), (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$37$lambda$10$lambda$9(MutableState mutableState, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                            PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : it, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$37$lambda$12$lambda$11(MutableState mutableState, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                            PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : it, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$37$lambda$14$lambda$13(MutableState mutableState, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                            PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : it, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$37$lambda$16$lambda$15(MutableState mutableState, int i) {
                            PlanEditorDialogKt.PlanEditorDialog$lambda$12(mutableState, new TimeTarget.Clock(Integer.valueOf(i)));
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$37$lambda$19$lambda$18(List list, MutableState mutableState, int i) {
                            List mutableList = CollectionsKt.toMutableList((Collection) list);
                            mutableList.remove(i);
                            PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                            PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : PlanEditorKt.normalizedClockText(mutableList), (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$37$lambda$21$lambda$20(MutableState mutableState) {
                            PlanEditorDialogKt.PlanEditorDialog$lambda$12(mutableState, new TimeTarget.Clock(null));
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$37$lambda$23$lambda$22(MutableState mutableState, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                            PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : it, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$37$lambda$25$lambda$24(MutableState mutableState, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                            PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : it, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$37$lambda$27$lambda$26(MutableState mutableState, int i) {
                            PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                            PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : i == 0 ? ConditionNotify.BecomesMet : ConditionNotify.EachTimeMet, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$37$lambda$29$lambda$28(MutableState mutableState, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                            PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : it));
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$37$lambda$31$lambda$30(MutableState mutableState, boolean z) {
                            PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                            PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : z, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$37$lambda$33$lambda$32(MutableState mutableState, boolean z) {
                            PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                            PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : z, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer, int i) {
                            int i2;
                            TriggerDefinition triggerDefinition;
                            if ((i & 3) == 2 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1802977497, i, -1, "com.wangzan101.mika.task.ui.PlanEditorDialog.<anonymous>.<anonymous> (PlanEditorDialog.kt:182)");
                            }
                            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
                            final MutableState<PlanDraft> mutableState = this.$draft$delegate;
                            final List<LocalTime> list = this.$clockEntries;
                            final MutableState<TimeTarget> mutableState2 = this.$pickingTime$delegate;
                            TriggerDefinition triggerDefinition2 = this.$preview;
                            Object obj = this.$candidate;
                            MutableState<Boolean> mutableState3 = this.$pickingDate$delegate;
                            MutableState<Boolean> mutableState4 = this.$attempted$delegate;
                            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierVerticalScroll$default);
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
                            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            final ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            List listListOf = CollectionsKt.listOf((Object[]) new String[]{UiTextKt.tr(R.string.plans_task_mode, new Object[0]), UiTextKt.tr(R.string.plans_reminder_mode, new Object[0])});
                            boolean reminder = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getReminder();
                            composer.startReplaceGroup(5004770);
                            boolean zChanged = composer.changed(mutableState);
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$1$lambda$0(mutableState, ((Integer) obj2).intValue());
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            ControlsKt.SegmentedControl(listListOf, reminder ? 1 : 0, (Function1) objRememberedValue, null, CollectionsKt.listOf((Object[]) new String[]{"plan-editor-task", "plan-editor-reminder"}), composer, CpioConstants.C_ISBLK, 8);
                            float f = 10;
                            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                            String content = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getContent();
                            composer.startReplaceGroup(5004770);
                            boolean zChanged2 = composer.changed(mutableState);
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda11
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$3$lambda$2(mutableState, (String) obj2);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            Function1 function1 = (Function1) objRememberedValue2;
                            composer.endReplaceGroup();
                            PlanEditorDialogKt.m8956PlanFieldDp13Hfc(content, function1, UiTextKt.tr(PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getReminder() ? R.string.plans_content_reminder : R.string.plans_content_task, new Object[0]), "plan-editor-content", 0, false, null, null, composer, 199680, 208);
                            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                            List listListOf2 = CollectionsKt.listOf((Object[]) new String[]{UiTextKt.tr(R.string.plans_once, new Object[0]), UiTextKt.tr(R.string.plans_repeat_interval, new Object[0]), UiTextKt.tr(R.string.plans_every_day, new Object[0]), UiTextKt.tr(R.string.plans_repeat_weekly, new Object[0])});
                            int iOrdinal = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getRepeat().ordinal();
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged3 = composer.changed(mutableState);
                            Object objRememberedValue3 = composer.rememberedValue();
                            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$8$lambda$7(columnScopeInstance, mutableState, ((Integer) obj2).intValue());
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue3);
                            }
                            composer.endReplaceGroup();
                            ControlsKt.SegmentedControl(listListOf2, iOrdinal, (Function1) objRememberedValue3, null, CollectionsKt.listOf((Object[]) new String[]{"plan-editor-once", "plan-editor-interval", "plan-editor-daily", "plan-editor-weekly"}), composer, CpioConstants.C_ISBLK, 8);
                            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                            composer.startReplaceGroup(-1444626650);
                            if (SetsKt.setOf((Object[]) new PlanRepeat[]{PlanRepeat.Once, PlanRepeat.Interval}).contains(PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getRepeat())) {
                                String firstAt = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getFirstAt();
                                composer.startReplaceGroup(5004770);
                                boolean zChanged4 = composer.changed(mutableState);
                                Object objRememberedValue4 = composer.rememberedValue();
                                if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda13
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$10$lambda$9(mutableState, (String) obj2);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue4);
                                }
                                composer.endReplaceGroup();
                                PlanEditorDialogKt.m8956PlanFieldDp13Hfc(firstAt, (Function1) objRememberedValue4, UiTextKt.tr(R.string.plans_edit_label, new Object[0]), "plan-editor-first-at", 0, false, null, ComposableLambdaKt.rememberComposableLambda(1969772823, true, new PlanEditorDialogKt$PlanEditorDialog$5$1$1$5(mutableState3), composer, 54), composer, 12585984, 112);
                                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                            }
                            composer.endReplaceGroup();
                            composer.startReplaceGroup(-1444605092);
                            if (PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getRepeat() == PlanRepeat.Interval) {
                                String intervalMinutes = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getIntervalMinutes();
                                composer.startReplaceGroup(5004770);
                                boolean zChanged5 = composer.changed(mutableState);
                                Object objRememberedValue5 = composer.rememberedValue();
                                if (zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda14
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$12$lambda$11(mutableState, (String) obj2);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue5);
                                }
                                composer.endReplaceGroup();
                                PlanEditorDialogKt.m8956PlanFieldDp13Hfc(intervalMinutes, (Function1) objRememberedValue5, UiTextKt.tr(R.string.plans_interval_minutes, new Object[0]), "plan-editor-interval-minutes", KeyboardType.INSTANCE.m6022getNumberPjHm6EE(), false, null, null, composer, 27648, 224);
                                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                            }
                            composer.endReplaceGroup();
                            composer.startReplaceGroup(-1444590864);
                            if (SetsKt.setOf((Object[]) new PlanRepeat[]{PlanRepeat.Daily, PlanRepeat.Weekly}).contains(PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getRepeat())) {
                                String clock = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getClock();
                                composer.startReplaceGroup(5004770);
                                boolean zChanged6 = composer.changed(mutableState);
                                Object objRememberedValue6 = composer.rememberedValue();
                                if (zChanged6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$14$lambda$13(mutableState, (String) obj2);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue6);
                                }
                                composer.endReplaceGroup();
                                i2 = 8;
                                PlanEditorDialogKt.m8956PlanFieldDp13Hfc(clock, (Function1) objRememberedValue6, UiTextKt.tr(R.string.plans_clock, new Object[0]), "plan-editor-clock", 0, false, "08:00, 12:30, 20:00", ComposableLambdaKt.rememberComposableLambda(463345951, true, new PlanEditorDialogKt$PlanEditorDialog$5$1$1$8(mutableState2), composer, 54), composer, 14158848, 48);
                                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(8)), composer, 6);
                                composer.startReplaceGroup(5004770);
                                boolean zChanged7 = composer.changed(mutableState2);
                                Object objRememberedValue7 = composer.rememberedValue();
                                if (zChanged7 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$16$lambda$15(mutableState2, ((Integer) obj2).intValue());
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue7);
                                }
                                Function1 function2 = (Function1) objRememberedValue7;
                                composer.endReplaceGroup();
                                composer.startReplaceGroup(-1633490746);
                                boolean zChangedInstance = composer.changedInstance(list) | composer.changed(mutableState);
                                Object objRememberedValue8 = composer.rememberedValue();
                                if (zChangedInstance || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue8 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda3
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$19$lambda$18(list, mutableState, ((Integer) obj2).intValue());
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue8);
                                }
                                Function1 function3 = (Function1) objRememberedValue8;
                                composer.endReplaceGroup();
                                composer.startReplaceGroup(5004770);
                                boolean zChanged8 = composer.changed(mutableState2);
                                Object objRememberedValue9 = composer.rememberedValue();
                                if (zChanged8 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda4
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$21$lambda$20(mutableState2);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue9);
                                }
                                composer.endReplaceGroup();
                                PlanEditorDialogKt.ClockChips(list, function2, function3, (Function0) objRememberedValue9, composer, 0);
                                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                            } else {
                                i2 = 8;
                            }
                            composer.endReplaceGroup();
                            composer.startReplaceGroup(-1444548488);
                            if (PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getRepeat() == PlanRepeat.Weekly) {
                                FlowLayoutKt.FlowRow(null, Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(6)), null, 0, 0, null, ComposableLambdaKt.rememberComposableLambda(213992280, true, new PlanEditorDialogKt$PlanEditorDialog$5$1$1$12(mutableState), composer, 54), composer, 1572912, 61);
                                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                            }
                            composer.endReplaceGroup();
                            String zone = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getZone();
                            composer.startReplaceGroup(5004770);
                            boolean zChanged9 = composer.changed(mutableState);
                            Object objRememberedValue10 = composer.rememberedValue();
                            if (zChanged9 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$23$lambda$22(mutableState, (String) obj2);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue10);
                            }
                            composer.endReplaceGroup();
                            PlanEditorDialogKt.m8956PlanFieldDp13Hfc(zone, (Function1) objRememberedValue10, UiTextKt.tr(R.string.plans_zone, new Object[0]), "plan-editor-zone", 0, false, null, null, composer, 3072, 240);
                            composer.startReplaceGroup(-1444507241);
                            if (!PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getReminder()) {
                                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                                String condition = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getCondition();
                                composer.startReplaceGroup(5004770);
                                boolean zChanged10 = composer.changed(mutableState);
                                Object objRememberedValue11 = composer.rememberedValue();
                                if (zChanged10 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue11 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda6
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$25$lambda$24(mutableState, (String) obj2);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue11);
                                }
                                composer.endReplaceGroup();
                                PlanEditorDialogKt.m8956PlanFieldDp13Hfc(condition, (Function1) objRememberedValue11, UiTextKt.tr(R.string.plans_condition_optional, new Object[0]), "plan-editor-condition", 0, false, null, null, composer, 199680, 208);
                                if (!StringsKt.isBlank(PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getCondition())) {
                                    SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                                    List listListOf3 = CollectionsKt.listOf((Object[]) new String[]{UiTextKt.tr(R.string.plans_notify_change, new Object[0]), UiTextKt.tr(R.string.plans_notify_each, new Object[0])});
                                    int i3 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getNotifyWhen() == ConditionNotify.BecomesMet ? 0 : 1;
                                    composer.startReplaceGroup(5004770);
                                    boolean zChanged11 = composer.changed(mutableState);
                                    Object objRememberedValue12 = composer.rememberedValue();
                                    if (zChanged11 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue12 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda7
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj2) {
                                                return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$27$lambda$26(mutableState, ((Integer) obj2).intValue());
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue12);
                                    }
                                    composer.endReplaceGroup();
                                    ControlsKt.SegmentedControl(listListOf3, i3, (Function1) objRememberedValue12, null, CollectionsKt.listOf((Object[]) new String[]{"plan-editor-notify-change", "plan-editor-notify-each"}), composer, CpioConstants.C_ISBLK, 8);
                                    SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                                    String cooldownMinutes = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getCooldownMinutes();
                                    composer.startReplaceGroup(5004770);
                                    boolean zChanged12 = composer.changed(mutableState);
                                    Object objRememberedValue13 = composer.rememberedValue();
                                    if (zChanged12 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue13 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda8
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj2) {
                                                return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$29$lambda$28(mutableState, (String) obj2);
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue13);
                                    }
                                    composer.endReplaceGroup();
                                    PlanEditorDialogKt.m8956PlanFieldDp13Hfc(cooldownMinutes, (Function1) objRememberedValue13, UiTextKt.tr(R.string.plans_cooldown_minutes, new Object[0]), "plan-editor-cooldown", KeyboardType.INSTANCE.m6022getNumberPjHm6EE(), false, null, null, composer, 27648, 224);
                                }
                            }
                            composer.endReplaceGroup();
                            String strTr = UiTextKt.tr(R.string.plans_when_idle, new Object[0]);
                            boolean whenIdle = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getWhenIdle();
                            composer.startReplaceGroup(5004770);
                            boolean zChanged13 = composer.changed(mutableState);
                            Object objRememberedValue14 = composer.rememberedValue();
                            if (zChanged13 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue14 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda9
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$31$lambda$30(mutableState, ((Boolean) obj2).booleanValue());
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue14);
                            }
                            composer.endReplaceGroup();
                            PlanEditorDialogKt.PlanSwitch(strTr, whenIdle, (Function1) objRememberedValue14, "plan-editor-idle", composer, 3072);
                            String strTr2 = UiTextKt.tr(R.string.plans_enabled, new Object[0]);
                            boolean enabled = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getEnabled();
                            composer.startReplaceGroup(5004770);
                            boolean zChanged14 = composer.changed(mutableState);
                            Object objRememberedValue15 = composer.rememberedValue();
                            if (zChanged14 || objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue15 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda10
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$33$lambda$32(mutableState, ((Boolean) obj2).booleanValue());
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue15);
                            }
                            composer.endReplaceGroup();
                            PlanEditorDialogKt.PlanSwitch(strTr2, enabled, (Function1) objRememberedValue15, "plan-editor-enabled", composer, 3072);
                            composer.startReplaceGroup(-1444451999);
                            if (triggerDefinition2 == null) {
                                triggerDefinition = triggerDefinition2;
                            } else {
                                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(i2)), composer, 6);
                                TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.plans_preview, new Object[0]), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 0, 1572864, 65530);
                                String calendarZone = triggerDefinition2.getCalendarZone();
                                if (calendarZone == null) {
                                    calendarZone = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getZone();
                                }
                                String str = calendarZone;
                                Composer composer2 = composer;
                                composer2.startReplaceGroup(-1444442132);
                                TriggerDefinition triggerDefinition3 = triggerDefinition2;
                                int i4 = 0;
                                for (Object obj2 : TriggersKt.upcoming(triggerDefinition3, System.currentTimeMillis(), 3)) {
                                    int i5 = i4 + 1;
                                    if (i4 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    TextKt.m2375Text4IGK_g(i5 + "  " + PlanEditorKt.formatPlanEditorTime(((Number) obj2).longValue(), str) + " (" + str + ")", TestTagKt.testTag(Modifier.INSTANCE, "plan-editor-preview-" + i4), MikaTheme.INSTANCE.getColors(composer2, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 0, 1572864, 65528);
                                    composer2 = composer;
                                    i4 = i5;
                                    triggerDefinition3 = triggerDefinition3;
                                    str = str;
                                }
                                triggerDefinition = triggerDefinition3;
                                composer.endReplaceGroup();
                                Unit unit = Unit.INSTANCE;
                                Unit unit2 = Unit.INSTANCE;
                            }
                            composer.endReplaceGroup();
                            composer.startReplaceGroup(-1444427472);
                            if (PlanEditorDialogKt.PlanEditorDialog$lambda$5(mutableState4) && triggerDefinition == null) {
                                Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(obj);
                                PlanValidationException planValidationException = thM9752exceptionOrNullimpl instanceof PlanValidationException ? (PlanValidationException) thM9752exceptionOrNullimpl : null;
                                PlanValidation reason = planValidationException != null ? planValidationException.getReason() : null;
                                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(8)), composer, 6);
                                composer.startReplaceGroup(-1444419697);
                                String strPlanValidationText = reason != null ? PlanEditorDialogKt.planValidationText(reason, composer, 0) : null;
                                composer.endReplaceGroup();
                                TextKt.m2375Text4IGK_g(strPlanValidationText == null ? UiTextKt.tr(R.string.op_failed, new Object[0]) : strPlanValidationText, TestTagKt.testTag(Modifier.INSTANCE, "plan-editor-error"), MikaTheme.INSTANCE.getColors(composer, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 48, 1572864, 65528);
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

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i9) {
                        if ((i9 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-498806685, i9, -1, "com.wangzan101.mika.task.ui.PlanEditorDialog.<anonymous> (PlanEditorDialog.kt:181)");
                        }
                        KeyboardDismissKt.KeyboardDismissArea(null, ComposableLambdaKt.rememberComposableLambda(-1802977497, true, new AnonymousClass1(mutableState12, list3, mutableState13, triggerDefinition2, obj, mutableState14, mutableState11), composer3, 54), composer3, 48, 1);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1383542492, true, new AnonymousClass6(mutableState10, triggerDefinition, str, newThreadId, mutableState11, onSave), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(2026688997, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt.PlanEditorDialog.7
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i9) {
                        if ((i9 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2026688997, i9, -1, "com.wangzan101.mika.task.ui.PlanEditorDialog.<anonymous> (PlanEditorDialog.kt:351)");
                        }
                        ButtonKt.TextButton(onDismiss, null, false, null, null, null, null, null, null, ComposableSingletons$PlanEditorDialogKt.INSTANCE.getLambda$370672418$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), null, composer2, ((i5 >> 6) & 14) | 224640, 66);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                planDraft5 = planDraft6;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                planDraft5 = planDraft2;
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return PlanEditorDialogKt.PlanEditorDialog$lambda$26(triggerDefinition, newThreadId, onDismiss, onSave, planDraft5, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                });
            }
        }
        i3 |= CpioConstants.C_ISBLK;
        planDraft2 = planDraft;
        i4 = i3;
        if ((i4 & 9363) == 9362) {
            if (i8 != 0) {
                planDraft3 = null;
            } else {
                planDraft3 = planDraft2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-210338183, i4, -1, "com.wangzan101.mika.task.ui.PlanEditorDialog (PlanEditorDialog.kt:109)");
            }
            if (triggerDefinition != null) {
                id = triggerDefinition.getId();
            } else {
                id = null;
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged = composerStartRestartGroup.changed(id);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                if (triggerDefinition != null) {
                    string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                } else {
                    string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                }
                objRememberedValue = string;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                if (triggerDefinition != null) {
                    string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                } else {
                    string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                }
                objRememberedValue = string;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            String str2 = (String) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            if (triggerDefinition != null) {
                id2 = triggerDefinition.getId();
            } else {
                id2 = null;
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged2 = composerStartRestartGroup.changed(id2);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                if (triggerDefinition != null) {
                    if (planDraft3 == null) {
                        planDraftNewPlanDraft$default = PlanEditorKt.newPlanDraft$default(System.currentTimeMillis(), null, 2, null);
                    } else {
                        planDraftNewPlanDraft$default = planDraft3;
                    }
                } else if (planDraft3 == null) {
                    planDraftNewPlanDraft$default = PlanEditorKt.newPlanDraft$default(System.currentTimeMillis(), null, 2, null);
                } else {
                    planDraftNewPlanDraft$default = planDraft3;
                }
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(planDraftNewPlanDraft$default, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                if (triggerDefinition != null) {
                    if (planDraft3 == null) {
                        planDraftNewPlanDraft$default = PlanEditorKt.newPlanDraft$default(System.currentTimeMillis(), null, 2, null);
                    } else {
                        planDraftNewPlanDraft$default = planDraft3;
                    }
                } else if (planDraft3 == null) {
                    planDraftNewPlanDraft$default = PlanEditorKt.newPlanDraft$default(System.currentTimeMillis(), null, 2, null);
                } else {
                    planDraftNewPlanDraft$default = planDraft3;
                }
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(planDraftNewPlanDraft$default, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            if (triggerDefinition != null) {
                id3 = triggerDefinition.getId();
            } else {
                id3 = null;
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged3 = composerStartRestartGroup.changed(id3);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (!zChanged3) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState<Boolean> mutableState15 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            if (triggerDefinition != null) {
                id4 = triggerDefinition.getId();
            } else {
                id4 = null;
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged4 = composerStartRestartGroup.changed(id4);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (!zChanged4) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            mutableState2 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            if (triggerDefinition != null) {
                id5 = triggerDefinition.getId();
            } else {
                id5 = null;
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged5 = composerStartRestartGroup.changed(id5);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (!zChanged5) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            } else {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            mutableState3 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            Result.Companion companion5 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ZoneId.of(StringsKt.trim((CharSequence) PlanEditorDialog$lambda$2(mutableState).getZone()).toString()));
            if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
                objM9749constructorimpl = ZoneId.systemDefault();
            }
            zoneId = (ZoneId) objM9749constructorimpl;
            listPlanClockEntries = PlanEditorKt.planClockEntries(PlanEditorDialog$lambda$2(mutableState).getClock());
            if (listPlanClockEntries == null) {
                listPlanClockEntries = CollectionsKt.emptyList();
            }
            list = listPlanClockEntries;
            Result.Companion companion6 = Result.INSTANCE;
            zoneId2 = zoneId;
            mutableState4 = mutableState3;
            mutableState5 = mutableState2;
            mutableState6 = mutableState;
            planDraft4 = planDraft3;
            localTimeOf = null;
            i5 = i4;
            objM9749constructorimpl2 = Result.m9749constructorimpl(PlanEditorKt.editedTrigger$default(PlanEditorDialog$lambda$2(mutableState), triggerDefinition, str2, newThreadId, System.currentTimeMillis(), null, 32, null));
            obj = objM9749constructorimpl2;
            if (Result.m9755isFailureimpl(obj)) {
                obj2 = localTimeOf;
            } else {
                obj2 = obj;
            }
            final TriggerDefinition triggerDefinition3 = (TriggerDefinition) obj2;
            composerStartRestartGroup.startReplaceGroup(-271495632);
            if (PlanEditorDialog$lambda$8(mutableState5)) {
                String firstAt3 = PlanEditorDialog$lambda$2(mutableState6).getFirstAt();
                String id8 = zoneId2.getId();
                Intrinsics.checkNotNullExpressionValue(id8, "getId(...)");
                planEditorTime2 = PlanEditorKt.parsePlanEditorTime(firstAt3, id8);
                if (planEditorTime2 != null) {
                    zoneId3 = zoneId2;
                    localDate = Instant.now().atZone(zoneId3).toLocalDate();
                } else {
                    zoneId3 = zoneId2;
                    localDate = Instant.now().atZone(zoneId3).toLocalDate();
                }
                Intrinsics.checkNotNull(localDate);
                composerStartRestartGroup.startReplaceGroup(5004770);
                mutableState7 = mutableState5;
                zChanged7 = composerStartRestartGroup.changed(mutableState7);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (!zChanged7) {
                    objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlanEditorDialogKt.PlanEditorDialog$lambda$17$lambda$16(mutableState7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                } else {
                    objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlanEditorDialogKt.PlanEditorDialog$lambda$17$lambda$16(mutableState7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                Function0 function2 = (Function0) objRememberedValue8;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                mutableState8 = mutableState4;
                zChanged8 = composerStartRestartGroup.changed(mutableState7) | composerStartRestartGroup.changed(mutableState8);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (!zChanged8) {
                    objRememberedValue9 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return PlanEditorDialogKt.PlanEditorDialog$lambda$19$lambda$18(mutableState7, mutableState8, (LocalDate) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                } else {
                    objRememberedValue9 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return PlanEditorDialogKt.PlanEditorDialog$lambda$19$lambda$18(mutableState7, mutableState8, (LocalDate) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                composerStartRestartGroup.endReplaceGroup();
                i6 = 0;
                PlanDatePickerDialog(localDate, function2, (Function1) objRememberedValue9, composerStartRestartGroup, 0);
            } else {
                zoneId3 = zoneId2;
                mutableState7 = mutableState5;
                mutableState8 = mutableState4;
                i6 = 0;
            }
            composerStartRestartGroup.endReplaceGroup();
            timeTargetPlanEditorDialog$lambda$11 = PlanEditorDialog$lambda$11(mutableState8);
            composerStartRestartGroup.startReplaceGroup(-271480847);
            if (timeTargetPlanEditorDialog$lambda$11 == null) {
                list2 = list;
                mutableState10 = mutableState6;
            } else {
                if (timeTargetPlanEditorDialog$lambda$11 instanceof TimeTarget.FirstRun) {
                    String firstAt4 = PlanEditorDialog$lambda$2(mutableState6).getFirstAt();
                    String id9 = zoneId3.getId();
                    Intrinsics.checkNotNullExpressionValue(id9, "getId(...)");
                    planEditorTime = PlanEditorKt.parsePlanEditorTime(firstAt4, id9);
                    if (planEditorTime != null) {
                        localTimeOf2 = LocalTime.of(9, i6);
                    } else {
                        localTimeOf2 = LocalTime.of(9, i6);
                    }
                    localTimeOf = localTimeOf2;
                    i7 = i6;
                    list2 = list;
                } else {
                    if (!(timeTargetPlanEditorDialog$lambda$11 instanceof TimeTarget.Clock)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    index = ((TimeTarget.Clock) timeTargetPlanEditorDialog$lambda$11).getIndex();
                    if (index != null) {
                        list2 = list;
                        localTime2 = (LocalTime) CollectionsKt.getOrNull(list2, index.intValue());
                        if (localTime2 != null) {
                            localTimeOf = localTime2;
                            i7 = i6;
                        }
                    } else {
                        list2 = list;
                    }
                    localTime = (LocalTime) CollectionsKt.lastOrNull((List) list2);
                    if (localTime != null) {
                        localTimeOf = localTime.plusHours(1L);
                    }
                    i7 = 0;
                    if (localTimeOf == null) {
                        localTimeOf = LocalTime.of(9, 0);
                    }
                }
                Intrinsics.checkNotNull(localTimeOf);
                String strTr2 = UiTextKt.tr(R.string.plans_pick_time, new Object[i7]);
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged6 = composerStartRestartGroup.changed(mutableState8);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (!zChanged6) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlanEditorDialogKt.PlanEditorDialog$lambda$25$lambda$22$lambda$21(mutableState8);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                } else {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlanEditorDialogKt.PlanEditorDialog$lambda$25$lambda$22$lambda$21(mutableState8);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                Function0 function3 = (Function0) objRememberedValue6;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                mutableState9 = mutableState6;
                zChangedInstance = composerStartRestartGroup.changedInstance(timeTargetPlanEditorDialog$lambda$11) | composerStartRestartGroup.changed(mutableState9) | composerStartRestartGroup.changed(mutableState8);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return PlanEditorDialogKt.PlanEditorDialog$lambda$25$lambda$24$lambda$23(timeTargetPlanEditorDialog$lambda$11, mutableState9, mutableState8, (LocalTime) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return PlanEditorDialogKt.PlanEditorDialog$lambda$25$lambda$24$lambda$23(timeTargetPlanEditorDialog$lambda$11, mutableState9, mutableState8, (LocalTime) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState10 = mutableState9;
                PlanTimePickerDialog(localTimeOf, strTr2, function3, (Function1) objRememberedValue7, composerStartRestartGroup, 0);
                Unit unit3 = Unit.INSTANCE;
                Unit unit4 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState<PlanDraft> mutableState16 = mutableState10;
            final List<LocalTime> list4 = list2;
            final MutableState<TimeTarget> mutableState17 = mutableState8;
            final MutableState<Boolean> mutableState18 = mutableState7;
            composer2 = composerStartRestartGroup;
            PlanDraft planDraft7 = planDraft4;
            DialogKt.MikaDialog(onDismiss, null, ComposableLambdaKt.rememberComposableLambda(385929122, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt.PlanEditorDialog.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i9) {
                    int i10;
                    if ((i9 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(385929122, i9, -1, "com.wangzan101.mika.task.ui.PlanEditorDialog.<anonymous> (PlanEditorDialog.kt:173)");
                    }
                    if (triggerDefinition != null) {
                        i10 = R.string.plans_edit_title;
                    } else {
                        i10 = planDraft4 != null ? R.string.plans_copy : R.string.plans_create_title;
                    }
                    TextKt.m2375Text4IGK_g(UiTextKt.tr(i10, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-498806685, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt.PlanEditorDialog.5

                /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1, reason: invalid class name */
                /* JADX INFO: compiled from: PlanEditorDialog.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $attempted$delegate;
                    final /* synthetic */ Object $candidate;
                    final /* synthetic */ List<LocalTime> $clockEntries;
                    final /* synthetic */ MutableState<PlanDraft> $draft$delegate;
                    final /* synthetic */ MutableState<Boolean> $pickingDate$delegate;
                    final /* synthetic */ MutableState<TimeTarget> $pickingTime$delegate;
                    final /* synthetic */ TriggerDefinition $preview;

                    AnonymousClass1(MutableState<PlanDraft> mutableState, List<LocalTime> list, MutableState<TimeTarget> mutableState2, TriggerDefinition triggerDefinition, Object obj, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4) {
                        this.$draft$delegate = mutableState;
                        this.$clockEntries = list;
                        this.$pickingTime$delegate = mutableState2;
                        this.$preview = triggerDefinition;
                        this.$candidate = obj;
                        this.$pickingDate$delegate = mutableState3;
                        this.$attempted$delegate = mutableState4;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$1$lambda$0(MutableState mutableState, int i) {
                        String condition;
                        String cooldownMinutes;
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        boolean z = i == 1;
                        if (i != 1) {
                            condition = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getCondition();
                        } else {
                            condition = "";
                        }
                        if (i != 1) {
                            cooldownMinutes = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getCooldownMinutes();
                        } else {
                            cooldownMinutes = "";
                        }
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : z, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : condition, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : cooldownMinutes));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$3$lambda$2(MutableState mutableState, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : it, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$8$lambda$7(ColumnScope columnScope, MutableState mutableState, int i) {
                        Object objM9749constructorimpl;
                        PlanRepeat planRepeat = PlanRepeat.getEntries().get(i);
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            objM9749constructorimpl = Result.m9749constructorimpl(ZoneId.of(PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getZone()));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                        }
                        if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
                            objM9749constructorimpl = ZoneId.systemDefault();
                        }
                        int value = Instant.now().atZone((ZoneId) objM9749constructorimpl).getDayOfWeek().getValue();
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : planRepeat, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : (planRepeat == PlanRepeat.Weekly && PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getWeekdays().isEmpty()) ? SetsKt.setOf(Integer.valueOf(value)) : PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getWeekdays(), (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$10$lambda$9(MutableState mutableState, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : it, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$12$lambda$11(MutableState mutableState, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : it, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$14$lambda$13(MutableState mutableState, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : it, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$16$lambda$15(MutableState mutableState, int i) {
                        PlanEditorDialogKt.PlanEditorDialog$lambda$12(mutableState, new TimeTarget.Clock(Integer.valueOf(i)));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$19$lambda$18(List list, MutableState mutableState, int i) {
                        List mutableList = CollectionsKt.toMutableList((Collection) list);
                        mutableList.remove(i);
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : PlanEditorKt.normalizedClockText(mutableList), (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$21$lambda$20(MutableState mutableState) {
                        PlanEditorDialogKt.PlanEditorDialog$lambda$12(mutableState, new TimeTarget.Clock(null));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$23$lambda$22(MutableState mutableState, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : it, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$25$lambda$24(MutableState mutableState, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : it, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$27$lambda$26(MutableState mutableState, int i) {
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : i == 0 ? ConditionNotify.BecomesMet : ConditionNotify.EachTimeMet, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$29$lambda$28(MutableState mutableState, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : it));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$31$lambda$30(MutableState mutableState, boolean z) {
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : z, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$33$lambda$32(MutableState mutableState, boolean z) {
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : z, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer, int i) {
                        int i2;
                        TriggerDefinition triggerDefinition;
                        if ((i & 3) == 2 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1802977497, i, -1, "com.wangzan101.mika.task.ui.PlanEditorDialog.<anonymous>.<anonymous> (PlanEditorDialog.kt:182)");
                        }
                        Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
                        final MutableState mutableState = this.$draft$delegate;
                        final List list = this.$clockEntries;
                        final MutableState mutableState2 = this.$pickingTime$delegate;
                        TriggerDefinition triggerDefinition2 = this.$preview;
                        Object obj = this.$candidate;
                        MutableState<Boolean> mutableState3 = this.$pickingDate$delegate;
                        MutableState<Boolean> mutableState4 = this.$attempted$delegate;
                        ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierVerticalScroll$default);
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
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        final ColumnScope columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        List listListOf = CollectionsKt.listOf((Object[]) new String[]{UiTextKt.tr(R.string.plans_task_mode, new Object[0]), UiTextKt.tr(R.string.plans_reminder_mode, new Object[0])});
                        boolean reminder = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getReminder();
                        composer.startReplaceGroup(5004770);
                        boolean zChanged = composer.changed(mutableState);
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$1$lambda$0(mutableState, ((Integer) obj2).intValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        ControlsKt.SegmentedControl(listListOf, reminder ? 1 : 0, (Function1) objRememberedValue, null, CollectionsKt.listOf((Object[]) new String[]{"plan-editor-task", "plan-editor-reminder"}), composer, CpioConstants.C_ISBLK, 8);
                        float f = 10;
                        SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                        String content = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getContent();
                        composer.startReplaceGroup(5004770);
                        boolean zChanged2 = composer.changed(mutableState);
                        Object objRememberedValue2 = composer.rememberedValue();
                        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$3$lambda$2(mutableState, (String) obj2);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        Function1 function1 = (Function1) objRememberedValue2;
                        composer.endReplaceGroup();
                        PlanEditorDialogKt.m8956PlanFieldDp13Hfc(content, function1, UiTextKt.tr(PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getReminder() ? R.string.plans_content_reminder : R.string.plans_content_task, new Object[0]), "plan-editor-content", 0, false, null, null, composer, 199680, 208);
                        SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                        List listListOf2 = CollectionsKt.listOf((Object[]) new String[]{UiTextKt.tr(R.string.plans_once, new Object[0]), UiTextKt.tr(R.string.plans_repeat_interval, new Object[0]), UiTextKt.tr(R.string.plans_every_day, new Object[0]), UiTextKt.tr(R.string.plans_repeat_weekly, new Object[0])});
                        int iOrdinal = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getRepeat().ordinal();
                        composer.startReplaceGroup(-1633490746);
                        boolean zChanged3 = composer.changed(mutableState);
                        Object objRememberedValue3 = composer.rememberedValue();
                        if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$8$lambda$7(columnScopeInstance, mutableState, ((Integer) obj2).intValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue3);
                        }
                        composer.endReplaceGroup();
                        ControlsKt.SegmentedControl(listListOf2, iOrdinal, (Function1) objRememberedValue3, null, CollectionsKt.listOf((Object[]) new String[]{"plan-editor-once", "plan-editor-interval", "plan-editor-daily", "plan-editor-weekly"}), composer, CpioConstants.C_ISBLK, 8);
                        SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                        composer.startReplaceGroup(-1444626650);
                        if (SetsKt.setOf((Object[]) new PlanRepeat[]{PlanRepeat.Once, PlanRepeat.Interval}).contains(PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getRepeat())) {
                            String firstAt = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getFirstAt();
                            composer.startReplaceGroup(5004770);
                            boolean zChanged4 = composer.changed(mutableState);
                            Object objRememberedValue4 = composer.rememberedValue();
                            if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda13
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$10$lambda$9(mutableState, (String) obj2);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue4);
                            }
                            composer.endReplaceGroup();
                            PlanEditorDialogKt.m8956PlanFieldDp13Hfc(firstAt, (Function1) objRememberedValue4, UiTextKt.tr(R.string.plans_edit_label, new Object[0]), "plan-editor-first-at", 0, false, null, ComposableLambdaKt.rememberComposableLambda(1969772823, true, new PlanEditorDialogKt$PlanEditorDialog$5$1$1$5(mutableState3), composer, 54), composer, 12585984, 112);
                            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                        }
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(-1444605092);
                        if (PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getRepeat() == PlanRepeat.Interval) {
                            String intervalMinutes = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getIntervalMinutes();
                            composer.startReplaceGroup(5004770);
                            boolean zChanged5 = composer.changed(mutableState);
                            Object objRememberedValue5 = composer.rememberedValue();
                            if (zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda14
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$12$lambda$11(mutableState, (String) obj2);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue5);
                            }
                            composer.endReplaceGroup();
                            PlanEditorDialogKt.m8956PlanFieldDp13Hfc(intervalMinutes, (Function1) objRememberedValue5, UiTextKt.tr(R.string.plans_interval_minutes, new Object[0]), "plan-editor-interval-minutes", KeyboardType.INSTANCE.m6022getNumberPjHm6EE(), false, null, null, composer, 27648, 224);
                            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                        }
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(-1444590864);
                        if (SetsKt.setOf((Object[]) new PlanRepeat[]{PlanRepeat.Daily, PlanRepeat.Weekly}).contains(PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getRepeat())) {
                            String clock = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getClock();
                            composer.startReplaceGroup(5004770);
                            boolean zChanged6 = composer.changed(mutableState);
                            Object objRememberedValue6 = composer.rememberedValue();
                            if (zChanged6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$14$lambda$13(mutableState, (String) obj2);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue6);
                            }
                            composer.endReplaceGroup();
                            i2 = 8;
                            PlanEditorDialogKt.m8956PlanFieldDp13Hfc(clock, (Function1) objRememberedValue6, UiTextKt.tr(R.string.plans_clock, new Object[0]), "plan-editor-clock", 0, false, "08:00, 12:30, 20:00", ComposableLambdaKt.rememberComposableLambda(463345951, true, new PlanEditorDialogKt$PlanEditorDialog$5$1$1$8(mutableState2), composer, 54), composer, 14158848, 48);
                            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(8)), composer, 6);
                            composer.startReplaceGroup(5004770);
                            boolean zChanged7 = composer.changed(mutableState2);
                            Object objRememberedValue7 = composer.rememberedValue();
                            if (zChanged7 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$16$lambda$15(mutableState2, ((Integer) obj2).intValue());
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue7);
                            }
                            Function1 function2 = (Function1) objRememberedValue7;
                            composer.endReplaceGroup();
                            composer.startReplaceGroup(-1633490746);
                            boolean zChangedInstance = composer.changedInstance(list) | composer.changed(mutableState);
                            Object objRememberedValue8 = composer.rememberedValue();
                            if (zChangedInstance || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue8 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$19$lambda$18(list, mutableState, ((Integer) obj2).intValue());
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue8);
                            }
                            Function1 function3 = (Function1) objRememberedValue8;
                            composer.endReplaceGroup();
                            composer.startReplaceGroup(5004770);
                            boolean zChanged8 = composer.changed(mutableState2);
                            Object objRememberedValue9 = composer.rememberedValue();
                            if (zChanged8 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$21$lambda$20(mutableState2);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue9);
                            }
                            composer.endReplaceGroup();
                            PlanEditorDialogKt.ClockChips(list, function2, function3, (Function0) objRememberedValue9, composer, 0);
                            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                        } else {
                            i2 = 8;
                        }
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(-1444548488);
                        if (PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getRepeat() == PlanRepeat.Weekly) {
                            FlowLayoutKt.FlowRow(null, Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(6)), null, 0, 0, null, ComposableLambdaKt.rememberComposableLambda(213992280, true, new PlanEditorDialogKt$PlanEditorDialog$5$1$1$12(mutableState), composer, 54), composer, 1572912, 61);
                            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                        }
                        composer.endReplaceGroup();
                        String zone = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getZone();
                        composer.startReplaceGroup(5004770);
                        boolean zChanged9 = composer.changed(mutableState);
                        Object objRememberedValue10 = composer.rememberedValue();
                        if (zChanged9 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$23$lambda$22(mutableState, (String) obj2);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue10);
                        }
                        composer.endReplaceGroup();
                        PlanEditorDialogKt.m8956PlanFieldDp13Hfc(zone, (Function1) objRememberedValue10, UiTextKt.tr(R.string.plans_zone, new Object[0]), "plan-editor-zone", 0, false, null, null, composer, 3072, 240);
                        composer.startReplaceGroup(-1444507241);
                        if (!PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getReminder()) {
                            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                            String condition = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getCondition();
                            composer.startReplaceGroup(5004770);
                            boolean zChanged10 = composer.changed(mutableState);
                            Object objRememberedValue11 = composer.rememberedValue();
                            if (zChanged10 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue11 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda6
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$25$lambda$24(mutableState, (String) obj2);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue11);
                            }
                            composer.endReplaceGroup();
                            PlanEditorDialogKt.m8956PlanFieldDp13Hfc(condition, (Function1) objRememberedValue11, UiTextKt.tr(R.string.plans_condition_optional, new Object[0]), "plan-editor-condition", 0, false, null, null, composer, 199680, 208);
                            if (!StringsKt.isBlank(PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getCondition())) {
                                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                                List listListOf3 = CollectionsKt.listOf((Object[]) new String[]{UiTextKt.tr(R.string.plans_notify_change, new Object[0]), UiTextKt.tr(R.string.plans_notify_each, new Object[0])});
                                int i3 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getNotifyWhen() == ConditionNotify.BecomesMet ? 0 : 1;
                                composer.startReplaceGroup(5004770);
                                boolean zChanged11 = composer.changed(mutableState);
                                Object objRememberedValue12 = composer.rememberedValue();
                                if (zChanged11 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue12 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda7
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$27$lambda$26(mutableState, ((Integer) obj2).intValue());
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue12);
                                }
                                composer.endReplaceGroup();
                                ControlsKt.SegmentedControl(listListOf3, i3, (Function1) objRememberedValue12, null, CollectionsKt.listOf((Object[]) new String[]{"plan-editor-notify-change", "plan-editor-notify-each"}), composer, CpioConstants.C_ISBLK, 8);
                                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                                String cooldownMinutes = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getCooldownMinutes();
                                composer.startReplaceGroup(5004770);
                                boolean zChanged12 = composer.changed(mutableState);
                                Object objRememberedValue13 = composer.rememberedValue();
                                if (zChanged12 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue13 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda8
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$29$lambda$28(mutableState, (String) obj2);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue13);
                                }
                                composer.endReplaceGroup();
                                PlanEditorDialogKt.m8956PlanFieldDp13Hfc(cooldownMinutes, (Function1) objRememberedValue13, UiTextKt.tr(R.string.plans_cooldown_minutes, new Object[0]), "plan-editor-cooldown", KeyboardType.INSTANCE.m6022getNumberPjHm6EE(), false, null, null, composer, 27648, 224);
                            }
                        }
                        composer.endReplaceGroup();
                        String strTr = UiTextKt.tr(R.string.plans_when_idle, new Object[0]);
                        boolean whenIdle = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getWhenIdle();
                        composer.startReplaceGroup(5004770);
                        boolean zChanged13 = composer.changed(mutableState);
                        Object objRememberedValue14 = composer.rememberedValue();
                        if (zChanged13 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue14 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$31$lambda$30(mutableState, ((Boolean) obj2).booleanValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue14);
                        }
                        composer.endReplaceGroup();
                        PlanEditorDialogKt.PlanSwitch(strTr, whenIdle, (Function1) objRememberedValue14, "plan-editor-idle", composer, 3072);
                        String strTr2 = UiTextKt.tr(R.string.plans_enabled, new Object[0]);
                        boolean enabled = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getEnabled();
                        composer.startReplaceGroup(5004770);
                        boolean zChanged14 = composer.changed(mutableState);
                        Object objRememberedValue15 = composer.rememberedValue();
                        if (zChanged14 || objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue15 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$33$lambda$32(mutableState, ((Boolean) obj2).booleanValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue15);
                        }
                        composer.endReplaceGroup();
                        PlanEditorDialogKt.PlanSwitch(strTr2, enabled, (Function1) objRememberedValue15, "plan-editor-enabled", composer, 3072);
                        composer.startReplaceGroup(-1444451999);
                        if (triggerDefinition2 == null) {
                            triggerDefinition = triggerDefinition2;
                        } else {
                            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(i2)), composer, 6);
                            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.plans_preview, new Object[0]), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 0, 1572864, 65530);
                            String calendarZone = triggerDefinition2.getCalendarZone();
                            if (calendarZone == null) {
                                calendarZone = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getZone();
                            }
                            String str = calendarZone;
                            Composer composer2 = composer;
                            composer2.startReplaceGroup(-1444442132);
                            TriggerDefinition triggerDefinition3 = triggerDefinition2;
                            int i4 = 0;
                            for (Object obj2 : TriggersKt.upcoming(triggerDefinition3, System.currentTimeMillis(), 3)) {
                                int i5 = i4 + 1;
                                if (i4 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                TextKt.m2375Text4IGK_g(i5 + "  " + PlanEditorKt.formatPlanEditorTime(((Number) obj2).longValue(), str) + " (" + str + ")", TestTagKt.testTag(Modifier.INSTANCE, "plan-editor-preview-" + i4), MikaTheme.INSTANCE.getColors(composer2, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 0, 1572864, 65528);
                                composer2 = composer;
                                i4 = i5;
                                triggerDefinition3 = triggerDefinition3;
                                str = str;
                            }
                            triggerDefinition = triggerDefinition3;
                            composer.endReplaceGroup();
                            Unit unit = Unit.INSTANCE;
                            Unit unit2 = Unit.INSTANCE;
                        }
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(-1444427472);
                        if (PlanEditorDialogKt.PlanEditorDialog$lambda$5(mutableState4) && triggerDefinition == null) {
                            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(obj);
                            PlanValidationException planValidationException = thM9752exceptionOrNullimpl instanceof PlanValidationException ? (PlanValidationException) thM9752exceptionOrNullimpl : null;
                            PlanValidation reason = planValidationException != null ? planValidationException.getReason() : null;
                            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(8)), composer, 6);
                            composer.startReplaceGroup(-1444419697);
                            String strPlanValidationText = reason != null ? PlanEditorDialogKt.planValidationText(reason, composer, 0) : null;
                            composer.endReplaceGroup();
                            TextKt.m2375Text4IGK_g(strPlanValidationText == null ? UiTextKt.tr(R.string.op_failed, new Object[0]) : strPlanValidationText, TestTagKt.testTag(Modifier.INSTANCE, "plan-editor-error"), MikaTheme.INSTANCE.getColors(composer, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 48, 1572864, 65528);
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

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i9) {
                    if ((i9 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-498806685, i9, -1, "com.wangzan101.mika.task.ui.PlanEditorDialog.<anonymous> (PlanEditorDialog.kt:181)");
                    }
                    KeyboardDismissKt.KeyboardDismissArea(null, ComposableLambdaKt.rememberComposableLambda(-1802977497, true, new AnonymousClass1(mutableState16, list4, mutableState17, triggerDefinition3, obj, mutableState18, mutableState15), composer3, 54), composer3, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1383542492, true, new AnonymousClass6(mutableState10, triggerDefinition, str2, newThreadId, mutableState15, onSave), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(2026688997, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt.PlanEditorDialog.7
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i9) {
                    if ((i9 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2026688997, i9, -1, "com.wangzan101.mika.task.ui.PlanEditorDialog.<anonymous> (PlanEditorDialog.kt:351)");
                    }
                    ButtonKt.TextButton(onDismiss, null, false, null, null, null, null, null, null, ComposableSingletons$PlanEditorDialogKt.INSTANCE.getLambda$370672418$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, composer2, ((i5 >> 6) & 14) | 224640, 66);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            planDraft5 = planDraft7;
        } else {
            if (i8 != 0) {
                planDraft3 = null;
            } else {
                planDraft3 = planDraft2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-210338183, i4, -1, "com.wangzan101.mika.task.ui.PlanEditorDialog (PlanEditorDialog.kt:109)");
            }
            if (triggerDefinition != null) {
                id = triggerDefinition.getId();
            } else {
                id = null;
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged = composerStartRestartGroup.changed(id);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                if (triggerDefinition != null) {
                    string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                } else {
                    string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                }
                objRememberedValue = string;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                if (triggerDefinition != null) {
                    string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                } else {
                    string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                }
                objRememberedValue = string;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            String str3 = (String) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            if (triggerDefinition != null) {
                id2 = triggerDefinition.getId();
            } else {
                id2 = null;
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged2 = composerStartRestartGroup.changed(id2);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                if (triggerDefinition != null) {
                    if (planDraft3 == null) {
                        planDraftNewPlanDraft$default = PlanEditorKt.newPlanDraft$default(System.currentTimeMillis(), null, 2, null);
                    } else {
                        planDraftNewPlanDraft$default = planDraft3;
                    }
                } else if (planDraft3 == null) {
                    planDraftNewPlanDraft$default = PlanEditorKt.newPlanDraft$default(System.currentTimeMillis(), null, 2, null);
                } else {
                    planDraftNewPlanDraft$default = planDraft3;
                }
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(planDraftNewPlanDraft$default, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                if (triggerDefinition != null) {
                    if (planDraft3 == null) {
                        planDraftNewPlanDraft$default = PlanEditorKt.newPlanDraft$default(System.currentTimeMillis(), null, 2, null);
                    } else {
                        planDraftNewPlanDraft$default = planDraft3;
                    }
                } else if (planDraft3 == null) {
                    planDraftNewPlanDraft$default = PlanEditorKt.newPlanDraft$default(System.currentTimeMillis(), null, 2, null);
                } else {
                    planDraftNewPlanDraft$default = planDraft3;
                }
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(planDraftNewPlanDraft$default, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            if (triggerDefinition != null) {
                id3 = triggerDefinition.getId();
            } else {
                id3 = null;
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged3 = composerStartRestartGroup.changed(id3);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (!zChanged3) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState<Boolean> mutableState19 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            if (triggerDefinition != null) {
                id4 = triggerDefinition.getId();
            } else {
                id4 = null;
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged4 = composerStartRestartGroup.changed(id4);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (!zChanged4) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            mutableState2 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            if (triggerDefinition != null) {
                id5 = triggerDefinition.getId();
            } else {
                id5 = null;
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged5 = composerStartRestartGroup.changed(id5);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (!zChanged5) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            } else {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            mutableState3 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            Result.Companion companion7 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ZoneId.of(StringsKt.trim((CharSequence) PlanEditorDialog$lambda$2(mutableState).getZone()).toString()));
            if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
                objM9749constructorimpl = ZoneId.systemDefault();
            }
            zoneId = (ZoneId) objM9749constructorimpl;
            listPlanClockEntries = PlanEditorKt.planClockEntries(PlanEditorDialog$lambda$2(mutableState).getClock());
            if (listPlanClockEntries == null) {
                listPlanClockEntries = CollectionsKt.emptyList();
            }
            list = listPlanClockEntries;
            Result.Companion companion8 = Result.INSTANCE;
            zoneId2 = zoneId;
            mutableState4 = mutableState3;
            mutableState5 = mutableState2;
            mutableState6 = mutableState;
            planDraft4 = planDraft3;
            localTimeOf = null;
            i5 = i4;
            objM9749constructorimpl2 = Result.m9749constructorimpl(PlanEditorKt.editedTrigger$default(PlanEditorDialog$lambda$2(mutableState), triggerDefinition, str3, newThreadId, System.currentTimeMillis(), null, 32, null));
            obj = objM9749constructorimpl2;
            if (Result.m9755isFailureimpl(obj)) {
                obj2 = localTimeOf;
            } else {
                obj2 = obj;
            }
            final TriggerDefinition triggerDefinition4 = (TriggerDefinition) obj2;
            composerStartRestartGroup.startReplaceGroup(-271495632);
            if (PlanEditorDialog$lambda$8(mutableState5)) {
                String firstAt5 = PlanEditorDialog$lambda$2(mutableState6).getFirstAt();
                String id10 = zoneId2.getId();
                Intrinsics.checkNotNullExpressionValue(id10, "getId(...)");
                planEditorTime2 = PlanEditorKt.parsePlanEditorTime(firstAt5, id10);
                if (planEditorTime2 != null) {
                    zoneId3 = zoneId2;
                    localDate = Instant.now().atZone(zoneId3).toLocalDate();
                } else {
                    zoneId3 = zoneId2;
                    localDate = Instant.now().atZone(zoneId3).toLocalDate();
                }
                Intrinsics.checkNotNull(localDate);
                composerStartRestartGroup.startReplaceGroup(5004770);
                mutableState7 = mutableState5;
                zChanged7 = composerStartRestartGroup.changed(mutableState7);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (!zChanged7) {
                    objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlanEditorDialogKt.PlanEditorDialog$lambda$17$lambda$16(mutableState7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                } else {
                    objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlanEditorDialogKt.PlanEditorDialog$lambda$17$lambda$16(mutableState7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                Function0 function4 = (Function0) objRememberedValue8;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                mutableState8 = mutableState4;
                zChanged8 = composerStartRestartGroup.changed(mutableState7) | composerStartRestartGroup.changed(mutableState8);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (!zChanged8) {
                    objRememberedValue9 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return PlanEditorDialogKt.PlanEditorDialog$lambda$19$lambda$18(mutableState7, mutableState8, (LocalDate) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                } else {
                    objRememberedValue9 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return PlanEditorDialogKt.PlanEditorDialog$lambda$19$lambda$18(mutableState7, mutableState8, (LocalDate) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                composerStartRestartGroup.endReplaceGroup();
                i6 = 0;
                PlanDatePickerDialog(localDate, function4, (Function1) objRememberedValue9, composerStartRestartGroup, 0);
            } else {
                zoneId3 = zoneId2;
                mutableState7 = mutableState5;
                mutableState8 = mutableState4;
                i6 = 0;
            }
            composerStartRestartGroup.endReplaceGroup();
            timeTargetPlanEditorDialog$lambda$11 = PlanEditorDialog$lambda$11(mutableState8);
            composerStartRestartGroup.startReplaceGroup(-271480847);
            if (timeTargetPlanEditorDialog$lambda$11 == null) {
                list2 = list;
                mutableState10 = mutableState6;
            } else {
                if (timeTargetPlanEditorDialog$lambda$11 instanceof TimeTarget.FirstRun) {
                    String firstAt6 = PlanEditorDialog$lambda$2(mutableState6).getFirstAt();
                    String id11 = zoneId3.getId();
                    Intrinsics.checkNotNullExpressionValue(id11, "getId(...)");
                    planEditorTime = PlanEditorKt.parsePlanEditorTime(firstAt6, id11);
                    if (planEditorTime != null) {
                        localTimeOf2 = LocalTime.of(9, i6);
                    } else {
                        localTimeOf2 = LocalTime.of(9, i6);
                    }
                    localTimeOf = localTimeOf2;
                    i7 = i6;
                    list2 = list;
                } else {
                    if (!(timeTargetPlanEditorDialog$lambda$11 instanceof TimeTarget.Clock)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    index = ((TimeTarget.Clock) timeTargetPlanEditorDialog$lambda$11).getIndex();
                    if (index != null) {
                        list2 = list;
                        localTime2 = (LocalTime) CollectionsKt.getOrNull(list2, index.intValue());
                        if (localTime2 != null) {
                            localTimeOf = localTime2;
                            i7 = i6;
                        }
                    } else {
                        list2 = list;
                    }
                    localTime = (LocalTime) CollectionsKt.lastOrNull((List) list2);
                    if (localTime != null) {
                        localTimeOf = localTime.plusHours(1L);
                    }
                    i7 = 0;
                    if (localTimeOf == null) {
                        localTimeOf = LocalTime.of(9, 0);
                    }
                }
                Intrinsics.checkNotNull(localTimeOf);
                String strTr3 = UiTextKt.tr(R.string.plans_pick_time, new Object[i7]);
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged6 = composerStartRestartGroup.changed(mutableState8);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (!zChanged6) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlanEditorDialogKt.PlanEditorDialog$lambda$25$lambda$22$lambda$21(mutableState8);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                } else {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlanEditorDialogKt.PlanEditorDialog$lambda$25$lambda$22$lambda$21(mutableState8);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                Function0 function5 = (Function0) objRememberedValue6;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                mutableState9 = mutableState6;
                zChangedInstance = composerStartRestartGroup.changedInstance(timeTargetPlanEditorDialog$lambda$11) | composerStartRestartGroup.changed(mutableState9) | composerStartRestartGroup.changed(mutableState8);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return PlanEditorDialogKt.PlanEditorDialog$lambda$25$lambda$24$lambda$23(timeTargetPlanEditorDialog$lambda$11, mutableState9, mutableState8, (LocalTime) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return PlanEditorDialogKt.PlanEditorDialog$lambda$25$lambda$24$lambda$23(timeTargetPlanEditorDialog$lambda$11, mutableState9, mutableState8, (LocalTime) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState10 = mutableState9;
                PlanTimePickerDialog(localTimeOf, strTr3, function5, (Function1) objRememberedValue7, composerStartRestartGroup, 0);
                Unit unit5 = Unit.INSTANCE;
                Unit unit6 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState<PlanDraft> mutableState110 = mutableState10;
            final List<LocalTime> list5 = list2;
            final MutableState<TimeTarget> mutableState111 = mutableState8;
            final MutableState<Boolean> mutableState112 = mutableState7;
            composer2 = composerStartRestartGroup;
            PlanDraft planDraft8 = planDraft4;
            DialogKt.MikaDialog(onDismiss, null, ComposableLambdaKt.rememberComposableLambda(385929122, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt.PlanEditorDialog.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i9) {
                    int i10;
                    if ((i9 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(385929122, i9, -1, "com.wangzan101.mika.task.ui.PlanEditorDialog.<anonymous> (PlanEditorDialog.kt:173)");
                    }
                    if (triggerDefinition != null) {
                        i10 = R.string.plans_edit_title;
                    } else {
                        i10 = planDraft4 != null ? R.string.plans_copy : R.string.plans_create_title;
                    }
                    TextKt.m2375Text4IGK_g(UiTextKt.tr(i10, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-498806685, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt.PlanEditorDialog.5

                /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1, reason: invalid class name */
                /* JADX INFO: compiled from: PlanEditorDialog.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $attempted$delegate;
                    final /* synthetic */ Object $candidate;
                    final /* synthetic */ List<LocalTime> $clockEntries;
                    final /* synthetic */ MutableState<PlanDraft> $draft$delegate;
                    final /* synthetic */ MutableState<Boolean> $pickingDate$delegate;
                    final /* synthetic */ MutableState<TimeTarget> $pickingTime$delegate;
                    final /* synthetic */ TriggerDefinition $preview;

                    AnonymousClass1(MutableState<PlanDraft> mutableState, List<LocalTime> list, MutableState<TimeTarget> mutableState2, TriggerDefinition triggerDefinition, Object obj, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4) {
                        this.$draft$delegate = mutableState;
                        this.$clockEntries = list;
                        this.$pickingTime$delegate = mutableState2;
                        this.$preview = triggerDefinition;
                        this.$candidate = obj;
                        this.$pickingDate$delegate = mutableState3;
                        this.$attempted$delegate = mutableState4;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$1$lambda$0(MutableState mutableState, int i) {
                        String condition;
                        String cooldownMinutes;
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        boolean z = i == 1;
                        if (i != 1) {
                            condition = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getCondition();
                        } else {
                            condition = "";
                        }
                        if (i != 1) {
                            cooldownMinutes = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getCooldownMinutes();
                        } else {
                            cooldownMinutes = "";
                        }
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : z, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : condition, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : cooldownMinutes));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$3$lambda$2(MutableState mutableState, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : it, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$8$lambda$7(ColumnScope columnScope, MutableState mutableState, int i) {
                        Object objM9749constructorimpl;
                        PlanRepeat planRepeat = PlanRepeat.getEntries().get(i);
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            objM9749constructorimpl = Result.m9749constructorimpl(ZoneId.of(PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getZone()));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                        }
                        if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
                            objM9749constructorimpl = ZoneId.systemDefault();
                        }
                        int value = Instant.now().atZone((ZoneId) objM9749constructorimpl).getDayOfWeek().getValue();
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : planRepeat, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : (planRepeat == PlanRepeat.Weekly && PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getWeekdays().isEmpty()) ? SetsKt.setOf(Integer.valueOf(value)) : PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getWeekdays(), (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$10$lambda$9(MutableState mutableState, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : it, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$12$lambda$11(MutableState mutableState, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : it, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$14$lambda$13(MutableState mutableState, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : it, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$16$lambda$15(MutableState mutableState, int i) {
                        PlanEditorDialogKt.PlanEditorDialog$lambda$12(mutableState, new TimeTarget.Clock(Integer.valueOf(i)));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$19$lambda$18(List list, MutableState mutableState, int i) {
                        List mutableList = CollectionsKt.toMutableList((Collection) list);
                        mutableList.remove(i);
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : PlanEditorKt.normalizedClockText(mutableList), (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$21$lambda$20(MutableState mutableState) {
                        PlanEditorDialogKt.PlanEditorDialog$lambda$12(mutableState, new TimeTarget.Clock(null));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$23$lambda$22(MutableState mutableState, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : it, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$25$lambda$24(MutableState mutableState, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : it, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$27$lambda$26(MutableState mutableState, int i) {
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : i == 0 ? ConditionNotify.BecomesMet : ConditionNotify.EachTimeMet, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$29$lambda$28(MutableState mutableState, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : it));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$31$lambda$30(MutableState mutableState, boolean z) {
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : z, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$37$lambda$33$lambda$32(MutableState mutableState, boolean z) {
                        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
                        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : z, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer, int i) {
                        int i2;
                        TriggerDefinition triggerDefinition;
                        if ((i & 3) == 2 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1802977497, i, -1, "com.wangzan101.mika.task.ui.PlanEditorDialog.<anonymous>.<anonymous> (PlanEditorDialog.kt:182)");
                        }
                        Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
                        final MutableState mutableState = this.$draft$delegate;
                        final List list = this.$clockEntries;
                        final MutableState mutableState2 = this.$pickingTime$delegate;
                        TriggerDefinition triggerDefinition2 = this.$preview;
                        Object obj = this.$candidate;
                        MutableState<Boolean> mutableState3 = this.$pickingDate$delegate;
                        MutableState<Boolean> mutableState4 = this.$attempted$delegate;
                        ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierVerticalScroll$default);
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
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        final ColumnScope columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        List listListOf = CollectionsKt.listOf((Object[]) new String[]{UiTextKt.tr(R.string.plans_task_mode, new Object[0]), UiTextKt.tr(R.string.plans_reminder_mode, new Object[0])});
                        boolean reminder = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getReminder();
                        composer.startReplaceGroup(5004770);
                        boolean zChanged = composer.changed(mutableState);
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$1$lambda$0(mutableState, ((Integer) obj2).intValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        ControlsKt.SegmentedControl(listListOf, reminder ? 1 : 0, (Function1) objRememberedValue, null, CollectionsKt.listOf((Object[]) new String[]{"plan-editor-task", "plan-editor-reminder"}), composer, CpioConstants.C_ISBLK, 8);
                        float f = 10;
                        SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                        String content = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getContent();
                        composer.startReplaceGroup(5004770);
                        boolean zChanged2 = composer.changed(mutableState);
                        Object objRememberedValue2 = composer.rememberedValue();
                        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$3$lambda$2(mutableState, (String) obj2);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        Function1 function1 = (Function1) objRememberedValue2;
                        composer.endReplaceGroup();
                        PlanEditorDialogKt.m8956PlanFieldDp13Hfc(content, function1, UiTextKt.tr(PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getReminder() ? R.string.plans_content_reminder : R.string.plans_content_task, new Object[0]), "plan-editor-content", 0, false, null, null, composer, 199680, 208);
                        SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                        List listListOf2 = CollectionsKt.listOf((Object[]) new String[]{UiTextKt.tr(R.string.plans_once, new Object[0]), UiTextKt.tr(R.string.plans_repeat_interval, new Object[0]), UiTextKt.tr(R.string.plans_every_day, new Object[0]), UiTextKt.tr(R.string.plans_repeat_weekly, new Object[0])});
                        int iOrdinal = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getRepeat().ordinal();
                        composer.startReplaceGroup(-1633490746);
                        boolean zChanged3 = composer.changed(mutableState);
                        Object objRememberedValue3 = composer.rememberedValue();
                        if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$8$lambda$7(columnScopeInstance, mutableState, ((Integer) obj2).intValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue3);
                        }
                        composer.endReplaceGroup();
                        ControlsKt.SegmentedControl(listListOf2, iOrdinal, (Function1) objRememberedValue3, null, CollectionsKt.listOf((Object[]) new String[]{"plan-editor-once", "plan-editor-interval", "plan-editor-daily", "plan-editor-weekly"}), composer, CpioConstants.C_ISBLK, 8);
                        SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                        composer.startReplaceGroup(-1444626650);
                        if (SetsKt.setOf((Object[]) new PlanRepeat[]{PlanRepeat.Once, PlanRepeat.Interval}).contains(PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getRepeat())) {
                            String firstAt = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getFirstAt();
                            composer.startReplaceGroup(5004770);
                            boolean zChanged4 = composer.changed(mutableState);
                            Object objRememberedValue4 = composer.rememberedValue();
                            if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda13
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$10$lambda$9(mutableState, (String) obj2);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue4);
                            }
                            composer.endReplaceGroup();
                            PlanEditorDialogKt.m8956PlanFieldDp13Hfc(firstAt, (Function1) objRememberedValue4, UiTextKt.tr(R.string.plans_edit_label, new Object[0]), "plan-editor-first-at", 0, false, null, ComposableLambdaKt.rememberComposableLambda(1969772823, true, new PlanEditorDialogKt$PlanEditorDialog$5$1$1$5(mutableState3), composer, 54), composer, 12585984, 112);
                            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                        }
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(-1444605092);
                        if (PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getRepeat() == PlanRepeat.Interval) {
                            String intervalMinutes = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getIntervalMinutes();
                            composer.startReplaceGroup(5004770);
                            boolean zChanged5 = composer.changed(mutableState);
                            Object objRememberedValue5 = composer.rememberedValue();
                            if (zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda14
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$12$lambda$11(mutableState, (String) obj2);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue5);
                            }
                            composer.endReplaceGroup();
                            PlanEditorDialogKt.m8956PlanFieldDp13Hfc(intervalMinutes, (Function1) objRememberedValue5, UiTextKt.tr(R.string.plans_interval_minutes, new Object[0]), "plan-editor-interval-minutes", KeyboardType.INSTANCE.m6022getNumberPjHm6EE(), false, null, null, composer, 27648, 224);
                            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                        }
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(-1444590864);
                        if (SetsKt.setOf((Object[]) new PlanRepeat[]{PlanRepeat.Daily, PlanRepeat.Weekly}).contains(PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getRepeat())) {
                            String clock = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getClock();
                            composer.startReplaceGroup(5004770);
                            boolean zChanged6 = composer.changed(mutableState);
                            Object objRememberedValue6 = composer.rememberedValue();
                            if (zChanged6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$14$lambda$13(mutableState, (String) obj2);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue6);
                            }
                            composer.endReplaceGroup();
                            i2 = 8;
                            PlanEditorDialogKt.m8956PlanFieldDp13Hfc(clock, (Function1) objRememberedValue6, UiTextKt.tr(R.string.plans_clock, new Object[0]), "plan-editor-clock", 0, false, "08:00, 12:30, 20:00", ComposableLambdaKt.rememberComposableLambda(463345951, true, new PlanEditorDialogKt$PlanEditorDialog$5$1$1$8(mutableState2), composer, 54), composer, 14158848, 48);
                            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(8)), composer, 6);
                            composer.startReplaceGroup(5004770);
                            boolean zChanged7 = composer.changed(mutableState2);
                            Object objRememberedValue7 = composer.rememberedValue();
                            if (zChanged7 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$16$lambda$15(mutableState2, ((Integer) obj2).intValue());
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue7);
                            }
                            Function1 function2 = (Function1) objRememberedValue7;
                            composer.endReplaceGroup();
                            composer.startReplaceGroup(-1633490746);
                            boolean zChangedInstance = composer.changedInstance(list) | composer.changed(mutableState);
                            Object objRememberedValue8 = composer.rememberedValue();
                            if (zChangedInstance || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue8 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$19$lambda$18(list, mutableState, ((Integer) obj2).intValue());
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue8);
                            }
                            Function1 function3 = (Function1) objRememberedValue8;
                            composer.endReplaceGroup();
                            composer.startReplaceGroup(5004770);
                            boolean zChanged8 = composer.changed(mutableState2);
                            Object objRememberedValue9 = composer.rememberedValue();
                            if (zChanged8 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$21$lambda$20(mutableState2);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue9);
                            }
                            composer.endReplaceGroup();
                            PlanEditorDialogKt.ClockChips(list, function2, function3, (Function0) objRememberedValue9, composer, 0);
                            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                        } else {
                            i2 = 8;
                        }
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(-1444548488);
                        if (PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getRepeat() == PlanRepeat.Weekly) {
                            FlowLayoutKt.FlowRow(null, Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(6)), null, 0, 0, null, ComposableLambdaKt.rememberComposableLambda(213992280, true, new PlanEditorDialogKt$PlanEditorDialog$5$1$1$12(mutableState), composer, 54), composer, 1572912, 61);
                            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                        }
                        composer.endReplaceGroup();
                        String zone = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getZone();
                        composer.startReplaceGroup(5004770);
                        boolean zChanged9 = composer.changed(mutableState);
                        Object objRememberedValue10 = composer.rememberedValue();
                        if (zChanged9 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$23$lambda$22(mutableState, (String) obj2);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue10);
                        }
                        composer.endReplaceGroup();
                        PlanEditorDialogKt.m8956PlanFieldDp13Hfc(zone, (Function1) objRememberedValue10, UiTextKt.tr(R.string.plans_zone, new Object[0]), "plan-editor-zone", 0, false, null, null, composer, 3072, 240);
                        composer.startReplaceGroup(-1444507241);
                        if (!PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getReminder()) {
                            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                            String condition = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getCondition();
                            composer.startReplaceGroup(5004770);
                            boolean zChanged10 = composer.changed(mutableState);
                            Object objRememberedValue11 = composer.rememberedValue();
                            if (zChanged10 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue11 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda6
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$25$lambda$24(mutableState, (String) obj2);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue11);
                            }
                            composer.endReplaceGroup();
                            PlanEditorDialogKt.m8956PlanFieldDp13Hfc(condition, (Function1) objRememberedValue11, UiTextKt.tr(R.string.plans_condition_optional, new Object[0]), "plan-editor-condition", 0, false, null, null, composer, 199680, 208);
                            if (!StringsKt.isBlank(PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getCondition())) {
                                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                                List listListOf3 = CollectionsKt.listOf((Object[]) new String[]{UiTextKt.tr(R.string.plans_notify_change, new Object[0]), UiTextKt.tr(R.string.plans_notify_each, new Object[0])});
                                int i3 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getNotifyWhen() == ConditionNotify.BecomesMet ? 0 : 1;
                                composer.startReplaceGroup(5004770);
                                boolean zChanged11 = composer.changed(mutableState);
                                Object objRememberedValue12 = composer.rememberedValue();
                                if (zChanged11 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue12 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda7
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$27$lambda$26(mutableState, ((Integer) obj2).intValue());
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue12);
                                }
                                composer.endReplaceGroup();
                                ControlsKt.SegmentedControl(listListOf3, i3, (Function1) objRememberedValue12, null, CollectionsKt.listOf((Object[]) new String[]{"plan-editor-notify-change", "plan-editor-notify-each"}), composer, CpioConstants.C_ISBLK, 8);
                                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                                String cooldownMinutes = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getCooldownMinutes();
                                composer.startReplaceGroup(5004770);
                                boolean zChanged12 = composer.changed(mutableState);
                                Object objRememberedValue13 = composer.rememberedValue();
                                if (zChanged12 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue13 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda8
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$29$lambda$28(mutableState, (String) obj2);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue13);
                                }
                                composer.endReplaceGroup();
                                PlanEditorDialogKt.m8956PlanFieldDp13Hfc(cooldownMinutes, (Function1) objRememberedValue13, UiTextKt.tr(R.string.plans_cooldown_minutes, new Object[0]), "plan-editor-cooldown", KeyboardType.INSTANCE.m6022getNumberPjHm6EE(), false, null, null, composer, 27648, 224);
                            }
                        }
                        composer.endReplaceGroup();
                        String strTr = UiTextKt.tr(R.string.plans_when_idle, new Object[0]);
                        boolean whenIdle = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getWhenIdle();
                        composer.startReplaceGroup(5004770);
                        boolean zChanged13 = composer.changed(mutableState);
                        Object objRememberedValue14 = composer.rememberedValue();
                        if (zChanged13 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue14 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$31$lambda$30(mutableState, ((Boolean) obj2).booleanValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue14);
                        }
                        composer.endReplaceGroup();
                        PlanEditorDialogKt.PlanSwitch(strTr, whenIdle, (Function1) objRememberedValue14, "plan-editor-idle", composer, 3072);
                        String strTr2 = UiTextKt.tr(R.string.plans_enabled, new Object[0]);
                        boolean enabled = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getEnabled();
                        composer.startReplaceGroup(5004770);
                        boolean zChanged14 = composer.changed(mutableState);
                        Object objRememberedValue15 = composer.rememberedValue();
                        if (zChanged14 || objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue15 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return PlanEditorDialogKt.AnonymousClass5.AnonymousClass1.invoke$lambda$37$lambda$33$lambda$32(mutableState, ((Boolean) obj2).booleanValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue15);
                        }
                        composer.endReplaceGroup();
                        PlanEditorDialogKt.PlanSwitch(strTr2, enabled, (Function1) objRememberedValue15, "plan-editor-enabled", composer, 3072);
                        composer.startReplaceGroup(-1444451999);
                        if (triggerDefinition2 == null) {
                            triggerDefinition = triggerDefinition2;
                        } else {
                            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(i2)), composer, 6);
                            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.plans_preview, new Object[0]), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 0, 1572864, 65530);
                            String calendarZone = triggerDefinition2.getCalendarZone();
                            if (calendarZone == null) {
                                calendarZone = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getZone();
                            }
                            String str = calendarZone;
                            Composer composer2 = composer;
                            composer2.startReplaceGroup(-1444442132);
                            TriggerDefinition triggerDefinition3 = triggerDefinition2;
                            int i4 = 0;
                            for (Object obj2 : TriggersKt.upcoming(triggerDefinition3, System.currentTimeMillis(), 3)) {
                                int i5 = i4 + 1;
                                if (i4 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                TextKt.m2375Text4IGK_g(i5 + "  " + PlanEditorKt.formatPlanEditorTime(((Number) obj2).longValue(), str) + " (" + str + ")", TestTagKt.testTag(Modifier.INSTANCE, "plan-editor-preview-" + i4), MikaTheme.INSTANCE.getColors(composer2, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 0, 1572864, 65528);
                                composer2 = composer;
                                i4 = i5;
                                triggerDefinition3 = triggerDefinition3;
                                str = str;
                            }
                            triggerDefinition = triggerDefinition3;
                            composer.endReplaceGroup();
                            Unit unit = Unit.INSTANCE;
                            Unit unit2 = Unit.INSTANCE;
                        }
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(-1444427472);
                        if (PlanEditorDialogKt.PlanEditorDialog$lambda$5(mutableState4) && triggerDefinition == null) {
                            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(obj);
                            PlanValidationException planValidationException = thM9752exceptionOrNullimpl instanceof PlanValidationException ? (PlanValidationException) thM9752exceptionOrNullimpl : null;
                            PlanValidation reason = planValidationException != null ? planValidationException.getReason() : null;
                            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(8)), composer, 6);
                            composer.startReplaceGroup(-1444419697);
                            String strPlanValidationText = reason != null ? PlanEditorDialogKt.planValidationText(reason, composer, 0) : null;
                            composer.endReplaceGroup();
                            TextKt.m2375Text4IGK_g(strPlanValidationText == null ? UiTextKt.tr(R.string.op_failed, new Object[0]) : strPlanValidationText, TestTagKt.testTag(Modifier.INSTANCE, "plan-editor-error"), MikaTheme.INSTANCE.getColors(composer, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 48, 1572864, 65528);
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

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i9) {
                    if ((i9 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-498806685, i9, -1, "com.wangzan101.mika.task.ui.PlanEditorDialog.<anonymous> (PlanEditorDialog.kt:181)");
                    }
                    KeyboardDismissKt.KeyboardDismissArea(null, ComposableLambdaKt.rememberComposableLambda(-1802977497, true, new AnonymousClass1(mutableState110, list5, mutableState111, triggerDefinition4, obj, mutableState112, mutableState19), composer3, 54), composer3, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1383542492, true, new AnonymousClass6(mutableState10, triggerDefinition, str3, newThreadId, mutableState19, onSave), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(2026688997, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt.PlanEditorDialog.7
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i9) {
                    if ((i9 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2026688997, i9, -1, "com.wangzan101.mika.task.ui.PlanEditorDialog.<anonymous> (PlanEditorDialog.kt:351)");
                    }
                    ButtonKt.TextButton(onDismiss, null, false, null, null, null, null, null, null, ComposableSingletons$PlanEditorDialogKt.INSTANCE.getLambda$370672418$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, composer2, ((i5 >> 6) & 14) | 224640, 66);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            planDraft5 = planDraft8;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return PlanEditorDialogKt.PlanEditorDialog$lambda$26(triggerDefinition, newThreadId, onDismiss, onSave, planDraft5, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlanDraft PlanEditorDialog$lambda$2(MutableState<PlanDraft> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PlanEditorDialog$lambda$5(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PlanEditorDialog$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean PlanEditorDialog$lambda$8(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PlanEditorDialog$lambda$9(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final TimeTarget PlanEditorDialog$lambda$11(MutableState<TimeTarget> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanEditorDialog$lambda$17$lambda$16(MutableState mutableState) {
        PlanEditorDialog$lambda$9(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanEditorDialog$lambda$19$lambda$18(MutableState mutableState, MutableState mutableState2, LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        PlanEditorDialog$lambda$9(mutableState, false);
        mutableState2.setValue(new TimeTarget.FirstRun(date));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanEditorDialog$lambda$25$lambda$22$lambda$21(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanEditorDialog$lambda$25$lambda$24$lambda$23(TimeTarget timeTarget, MutableState mutableState, MutableState mutableState2, LocalTime time) {
        String strNormalizedClockText;
        Intrinsics.checkNotNullParameter(time, "time");
        if (timeTarget instanceof TimeTarget.FirstRun) {
            PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialog$lambda$2(mutableState);
            LocalDateTime localDateTimeOf = LocalDateTime.of(((TimeTarget.FirstRun) timeTarget).getDate(), time);
            Intrinsics.checkNotNullExpressionValue(localDateTimeOf, "of(...)");
            mutableState.setValue(planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : PlanEditorKt.formatPlanEditorTime(localDateTimeOf), (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
        } else {
            if (!(timeTarget instanceof TimeTarget.Clock)) {
                throw new NoWhenBranchMatchedException();
            }
            List<LocalTime> listPlanClockEntries = PlanEditorKt.planClockEntries(PlanEditorDialog$lambda$2(mutableState).getClock());
            Integer index = ((TimeTarget.Clock) timeTarget).getIndex();
            if (listPlanClockEntries == null && !StringsKt.isBlank(PlanEditorDialog$lambda$2(mutableState).getClock())) {
                strNormalizedClockText = StringsKt.trimEnd((CharSequence) PlanEditorDialog$lambda$2(mutableState).getClock()).toString() + ", " + PlanEditorKt.formatPlanClock(time);
            } else {
                if (listPlanClockEntries == null) {
                    listPlanClockEntries = CollectionsKt.emptyList();
                }
                List mutableList = CollectionsKt.toMutableList((Collection) listPlanClockEntries);
                if (index == null || !CollectionsKt.getIndices(mutableList).contains(index.intValue())) {
                    mutableList.add(time);
                } else {
                    mutableList.set(index.intValue(), time);
                }
                strNormalizedClockText = PlanEditorKt.normalizedClockText(mutableList);
            }
            PlanDraft planDraftPlanEditorDialog$lambda$3 = PlanEditorDialog$lambda$2(mutableState);
            mutableState.setValue(planDraftPlanEditorDialog$lambda$3.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$3.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$3.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$3.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$3.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$3.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$3.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$3.clock : strNormalizedClockText, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$3.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$3.weekdays : null, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$3.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$3.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$3.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$3.cooldownMinutes : null));
        }
        mutableState2.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$6, reason: invalid class name */
    /* JADX INFO: compiled from: PlanEditorDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $attempted$delegate;
        final /* synthetic */ MutableState<PlanDraft> $draft$delegate;
        final /* synthetic */ String $newId;
        final /* synthetic */ String $newThreadId;
        final /* synthetic */ Function1<TriggerDefinition, Unit> $onSave;
        final /* synthetic */ TriggerDefinition $original;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass6(MutableState<PlanDraft> mutableState, TriggerDefinition triggerDefinition, String str, String str2, MutableState<Boolean> mutableState2, Function1<? super TriggerDefinition, Unit> function1) {
            this.$draft$delegate = mutableState;
            this.$original = triggerDefinition;
            this.$newId = str;
            this.$newThreadId = str2;
            this.$attempted$delegate = mutableState2;
            this.$onSave = function1;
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
                ComposerKt.traceEventStart(-1383542492, i, -1, "com.wangzan101.mika.task.ui.PlanEditorDialog.<anonymous> (PlanEditorDialog.kt:340)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "plan-editor-save");
            composer.startReplaceGroup(-1224400529);
            boolean zChanged = composer.changed(this.$draft$delegate) | composer.changedInstance(this.$original) | composer.changed(this.$newId) | composer.changed(this.$newThreadId) | composer.changed(this.$attempted$delegate) | composer.changed(this.$onSave);
            final Function1<TriggerDefinition, Unit> function1 = this.$onSave;
            final TriggerDefinition triggerDefinition = this.$original;
            final String str = this.$newId;
            final String str2 = this.$newThreadId;
            final MutableState<PlanDraft> mutableState = this.$draft$delegate;
            final MutableState<Boolean> mutableState2 = this.$attempted$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$6$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PlanEditorDialogKt.AnonymousClass6.invoke$lambda$2$lambda$1(function1, triggerDefinition, str, str2, mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag, false, null, null, null, null, null, null, ComposableSingletons$PlanEditorDialogKt.INSTANCE.getLambda$1255408225$app_release(), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(Function1 function1, TriggerDefinition triggerDefinition, String str, String str2, MutableState mutableState, MutableState mutableState2) {
            Object objM9749constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(PlanEditorKt.editedTrigger$default(PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState), triggerDefinition, str, str2, System.currentTimeMillis(), null, 32, null));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                PlanEditorDialogKt.PlanEditorDialog$lambda$6(mutableState2, true);
            } else {
                ResultKt.throwOnFailure(objM9749constructorimpl);
                function1.invoke(objM9749constructorimpl);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x011a  */
    /* JADX WARN: Code duplicated, block: B:103:0x011d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0120  */
    /* JADX WARN: Code duplicated, block: B:107:0x0128  */
    /* JADX WARN: Code duplicated, block: B:111:0x014e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0163  */
    /* JADX WARN: Code duplicated, block: B:115:0x0166  */
    /* JADX WARN: Code duplicated, block: B:117:0x016a  */
    /* JADX WARN: Code duplicated, block: B:118:0x016d  */
    /* JADX WARN: Code duplicated, block: B:121:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:125:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:46:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x0084  */
    /* JADX WARN: Code duplicated, block: B:51:0x008c  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00df  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:92:0x0107 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0109  */
    /* JADX WARN: Code duplicated, block: B:94:0x0110  */
    /* JADX WARN: Code duplicated, block: B:97:0x0114  */
    /* JADX WARN: Code duplicated, block: B:98:0x0116  */
    /* JADX INFO: renamed from: PlanField-Dp13Hfc, reason: not valid java name */
    public static final void m8956PlanFieldDp13Hfc(final String str, final Function1<? super String, Unit> function1, final String str2, final String str3, int i, boolean z, String str4, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z2;
        int i11;
        int i12;
        final String str5;
        int i13;
        int i14;
        int i15;
        int iM6026getTextPjHm6EE;
        boolean z3;
        Function2<? super Composer, ? super Integer, Unit> function3;
        int i16;
        int i17;
        final boolean z4;
        String str6;
        final int i18;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1869443644);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) == 0) {
            if ((i2 & 48) == 0) {
                i4 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
            }
            if ((i3 & 4) != 0) {
                i4 |= 384;
            } else if ((i2 & 384) == 0) {
                if (composerStartRestartGroup.changed(str2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i4 |= i5;
            }
            if ((i3 & 8) != 0) {
                i4 |= 3072;
            } else if ((i2 & 3072) == 0) {
                if (composerStartRestartGroup.changed(str3)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    i8 = i;
                    if (composerStartRestartGroup.changed(i8)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i4 |= i9;
                }
                i10 = i3 & 32;
                if (i10 != 0) {
                    if ((196608 & i2) == 0) {
                        z2 = z;
                        if (composerStartRestartGroup.changed(z2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i4 |= i11;
                    }
                    i12 = i3 & 64;
                    if (i12 != 0) {
                        i4 |= 1572864;
                        str5 = str4;
                    } else {
                        str5 = str4;
                        if ((i2 & 1572864) == 0) {
                            if (composerStartRestartGroup.changed(str5)) {
                                i13 = 1048576;
                            } else {
                                i13 = 524288;
                            }
                            i4 |= i13;
                        }
                    }
                    i14 = i3 & 128;
                    if (i14 != 0) {
                        i4 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i4 |= i15;
                    }
                    if ((i4 & 4793491) == 4793490 || !composerStartRestartGroup.getSkipping()) {
                        if (i7 != 0) {
                            iM6026getTextPjHm6EE = KeyboardType.INSTANCE.m6026getTextPjHm6EE();
                        } else {
                            iM6026getTextPjHm6EE = i8;
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i12 != 0) {
                            str5 = null;
                        }
                        if (i14 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1869443644, i4, -1, "com.wangzan101.mika.task.ui.PlanField (PlanEditorDialog.kt:365)");
                        }
                        Modifier modifierKeepsKeyboard = KeyboardDismissKt.keepsKeyboard(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), str3), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceGroup(1239027632);
                        ComposableLambda composableLambdaRememberComposableLambda = str5 != null ? ComposableLambdaKt.rememberComposableLambda(-825987480, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$1$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                invoke(composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i19) {
                                if ((i19 & 3) == 2 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-825987480, i19, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous>.<anonymous> (PlanEditorDialog.kt:371)");
                                }
                                TextKt.m2375Text4IGK_g(str5, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54) : null;
                        composerStartRestartGroup.endReplaceGroup();
                        if (z3) {
                            i16 = 1;
                        } else {
                            i16 = 2;
                        }
                        if (z3) {
                            i17 = 1;
                        } else {
                            i17 = 5;
                        }
                        int i19 = (i4 & 14) | 1572864 | (i4 & 112);
                        int i20 = i4 << 6;
                        TextFieldsKt.MikaTextField(str, function1, modifierKeepsKeyboard, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1752778738, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                invoke(composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i21) {
                                if ((i21 & 3) == 2 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1752778738, i21, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous> (PlanEditorDialog.kt:370)");
                                }
                                TextKt.m2375Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) composableLambdaRememberComposableLambda, (Function2<? super Composer, ? super Integer, Unit>) null, function3, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, new KeyboardOptions(0, (Boolean) null, iM6026getTextPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, z3, i17, i16, composerStartRestartGroup, i19 | (1879048192 & i20), i20 & 29360128, 97592);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z4 = z3;
                        str6 = str5;
                        i18 = iM6026getTextPjHm6EE;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        function3 = function2;
                        str6 = str5;
                        i18 = i8;
                        z4 = z2;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final String str7 = str6;
                        final Function2<? super Composer, ? super Integer, Unit> function4 = function3;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return PlanEditorDialogKt.PlanField_Dp13Hfc$lambda$28(str, function1, str2, str3, i18, z4, str7, function4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                z2 = z;
                i12 = i3 & 64;
                if (i12 != 0) {
                    i4 |= 1572864;
                    str5 = str4;
                } else {
                    str5 = str4;
                    if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(str5)) {
                            i13 = 1048576;
                        } else {
                            i13 = 524288;
                        }
                        i4 |= i13;
                    }
                }
                i14 = i3 & 128;
                if (i14 != 0) {
                    i4 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i4 |= i15;
                }
                if ((i4 & 4793491) == 4793490) {
                    if (i7 != 0) {
                        iM6026getTextPjHm6EE = KeyboardType.INSTANCE.m6026getTextPjHm6EE();
                    } else {
                        iM6026getTextPjHm6EE = i8;
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i12 != 0) {
                        str5 = null;
                    }
                    if (i14 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1869443644, i4, -1, "com.wangzan101.mika.task.ui.PlanField (PlanEditorDialog.kt:365)");
                    }
                    Modifier modifierKeepsKeyboard2 = KeyboardDismissKt.keepsKeyboard(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), str3), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(1239027632);
                    ComposableLambda composableLambdaRememberComposableLambda2 = str5 != null ? ComposableLambdaKt.rememberComposableLambda(-825987480, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i110) {
                            if ((i110 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-825987480, i110, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous>.<anonymous> (PlanEditorDialog.kt:371)");
                            }
                            TextKt.m2375Text4IGK_g(str5, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54) : null;
                    composerStartRestartGroup.endReplaceGroup();
                    if (z3) {
                        i16 = 1;
                    } else {
                        i16 = 2;
                    }
                    if (z3) {
                        i17 = 1;
                    } else {
                        i17 = 5;
                    }
                    int i110 = (i4 & 14) | 1572864 | (i4 & 112);
                    int i21 = i4 << 6;
                    TextFieldsKt.MikaTextField(str, function1, modifierKeepsKeyboard2, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1752778738, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i22) {
                            if ((i22 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1752778738, i22, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous> (PlanEditorDialog.kt:370)");
                            }
                            TextKt.m2375Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) composableLambdaRememberComposableLambda2, (Function2<? super Composer, ? super Integer, Unit>) null, function3, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, new KeyboardOptions(0, (Boolean) null, iM6026getTextPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, z3, i17, i16, composerStartRestartGroup, i110 | (1879048192 & i21), i21 & 29360128, 97592);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z4 = z3;
                    str6 = str5;
                    i18 = iM6026getTextPjHm6EE;
                } else {
                    if (i7 != 0) {
                        iM6026getTextPjHm6EE = KeyboardType.INSTANCE.m6026getTextPjHm6EE();
                    } else {
                        iM6026getTextPjHm6EE = i8;
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i12 != 0) {
                        str5 = null;
                    }
                    if (i14 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1869443644, i4, -1, "com.wangzan101.mika.task.ui.PlanField (PlanEditorDialog.kt:365)");
                    }
                    Modifier modifierKeepsKeyboard3 = KeyboardDismissKt.keepsKeyboard(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), str3), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(1239027632);
                    ComposableLambda composableLambdaRememberComposableLambda3 = str5 != null ? ComposableLambdaKt.rememberComposableLambda(-825987480, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i111) {
                            if ((i111 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-825987480, i111, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous>.<anonymous> (PlanEditorDialog.kt:371)");
                            }
                            TextKt.m2375Text4IGK_g(str5, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54) : null;
                    composerStartRestartGroup.endReplaceGroup();
                    if (z3) {
                        i16 = 1;
                    } else {
                        i16 = 2;
                    }
                    if (z3) {
                        i17 = 1;
                    } else {
                        i17 = 5;
                    }
                    int i111 = (i4 & 14) | 1572864 | (i4 & 112);
                    int i22 = i4 << 6;
                    TextFieldsKt.MikaTextField(str, function1, modifierKeepsKeyboard3, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1752778738, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i23) {
                            if ((i23 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1752778738, i23, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous> (PlanEditorDialog.kt:370)");
                            }
                            TextKt.m2375Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) composableLambdaRememberComposableLambda3, (Function2<? super Composer, ? super Integer, Unit>) null, function3, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, new KeyboardOptions(0, (Boolean) null, iM6026getTextPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, z3, i17, i16, composerStartRestartGroup, i111 | (1879048192 & i22), i22 & 29360128, 97592);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z4 = z3;
                    str6 = str5;
                    i18 = iM6026getTextPjHm6EE;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final String str8 = str6;
                    final Function2 function5 = function3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PlanEditorDialogKt.PlanField_Dp13Hfc$lambda$28(str, function1, str2, str3, i18, z4, str8, function5, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            i8 = i;
            i10 = i3 & 32;
            if (i10 != 0) {
                if ((196608 & i2) == 0) {
                    z2 = z;
                    if (composerStartRestartGroup.changed(z2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                i12 = i3 & 64;
                if (i12 != 0) {
                    i4 |= 1572864;
                    str5 = str4;
                } else {
                    str5 = str4;
                    if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(str5)) {
                            i13 = 1048576;
                        } else {
                            i13 = 524288;
                        }
                        i4 |= i13;
                    }
                }
                i14 = i3 & 128;
                if (i14 != 0) {
                    i4 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i4 |= i15;
                }
                if ((i4 & 4793491) == 4793490) {
                    if (i7 != 0) {
                        iM6026getTextPjHm6EE = KeyboardType.INSTANCE.m6026getTextPjHm6EE();
                    } else {
                        iM6026getTextPjHm6EE = i8;
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i12 != 0) {
                        str5 = null;
                    }
                    if (i14 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1869443644, i4, -1, "com.wangzan101.mika.task.ui.PlanField (PlanEditorDialog.kt:365)");
                    }
                    Modifier modifierKeepsKeyboard4 = KeyboardDismissKt.keepsKeyboard(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), str3), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(1239027632);
                    ComposableLambda composableLambdaRememberComposableLambda4 = str5 != null ? ComposableLambdaKt.rememberComposableLambda(-825987480, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i112) {
                            if ((i112 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-825987480, i112, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous>.<anonymous> (PlanEditorDialog.kt:371)");
                            }
                            TextKt.m2375Text4IGK_g(str5, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54) : null;
                    composerStartRestartGroup.endReplaceGroup();
                    if (z3) {
                        i16 = 1;
                    } else {
                        i16 = 2;
                    }
                    if (z3) {
                        i17 = 1;
                    } else {
                        i17 = 5;
                    }
                    int i112 = (i4 & 14) | 1572864 | (i4 & 112);
                    int i23 = i4 << 6;
                    TextFieldsKt.MikaTextField(str, function1, modifierKeepsKeyboard4, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1752778738, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i24) {
                            if ((i24 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1752778738, i24, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous> (PlanEditorDialog.kt:370)");
                            }
                            TextKt.m2375Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) composableLambdaRememberComposableLambda4, (Function2<? super Composer, ? super Integer, Unit>) null, function3, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, new KeyboardOptions(0, (Boolean) null, iM6026getTextPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, z3, i17, i16, composerStartRestartGroup, i112 | (1879048192 & i23), i23 & 29360128, 97592);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z4 = z3;
                    str6 = str5;
                    i18 = iM6026getTextPjHm6EE;
                } else {
                    if (i7 != 0) {
                        iM6026getTextPjHm6EE = KeyboardType.INSTANCE.m6026getTextPjHm6EE();
                    } else {
                        iM6026getTextPjHm6EE = i8;
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i12 != 0) {
                        str5 = null;
                    }
                    if (i14 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1869443644, i4, -1, "com.wangzan101.mika.task.ui.PlanField (PlanEditorDialog.kt:365)");
                    }
                    Modifier modifierKeepsKeyboard5 = KeyboardDismissKt.keepsKeyboard(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), str3), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(1239027632);
                    ComposableLambda composableLambdaRememberComposableLambda5 = str5 != null ? ComposableLambdaKt.rememberComposableLambda(-825987480, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i113) {
                            if ((i113 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-825987480, i113, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous>.<anonymous> (PlanEditorDialog.kt:371)");
                            }
                            TextKt.m2375Text4IGK_g(str5, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54) : null;
                    composerStartRestartGroup.endReplaceGroup();
                    if (z3) {
                        i16 = 1;
                    } else {
                        i16 = 2;
                    }
                    if (z3) {
                        i17 = 1;
                    } else {
                        i17 = 5;
                    }
                    int i113 = (i4 & 14) | 1572864 | (i4 & 112);
                    int i24 = i4 << 6;
                    TextFieldsKt.MikaTextField(str, function1, modifierKeepsKeyboard5, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1752778738, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i25) {
                            if ((i25 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1752778738, i25, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous> (PlanEditorDialog.kt:370)");
                            }
                            TextKt.m2375Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) composableLambdaRememberComposableLambda5, (Function2<? super Composer, ? super Integer, Unit>) null, function3, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, new KeyboardOptions(0, (Boolean) null, iM6026getTextPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, z3, i17, i16, composerStartRestartGroup, i113 | (1879048192 & i24), i24 & 29360128, 97592);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z4 = z3;
                    str6 = str5;
                    i18 = iM6026getTextPjHm6EE;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final String str9 = str6;
                    final Function2 function6 = function3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PlanEditorDialogKt.PlanField_Dp13Hfc$lambda$28(str, function1, str2, str3, i18, z4, str9, function6, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            z2 = z;
            i12 = i3 & 64;
            if (i12 != 0) {
                i4 |= 1572864;
                str5 = str4;
            } else {
                str5 = str4;
                if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(str5)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i4 |= i13;
                }
            }
            i14 = i3 & 128;
            if (i14 != 0) {
                i4 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i4 |= i15;
            }
            if ((i4 & 4793491) == 4793490) {
                if (i7 != 0) {
                    iM6026getTextPjHm6EE = KeyboardType.INSTANCE.m6026getTextPjHm6EE();
                } else {
                    iM6026getTextPjHm6EE = i8;
                }
                if (i10 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i12 != 0) {
                    str5 = null;
                }
                if (i14 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1869443644, i4, -1, "com.wangzan101.mika.task.ui.PlanField (PlanEditorDialog.kt:365)");
                }
                Modifier modifierKeepsKeyboard6 = KeyboardDismissKt.keepsKeyboard(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), str3), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(1239027632);
                ComposableLambda composableLambdaRememberComposableLambda6 = str5 != null ? ComposableLambdaKt.rememberComposableLambda(-825987480, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i114) {
                        if ((i114 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-825987480, i114, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous>.<anonymous> (PlanEditorDialog.kt:371)");
                        }
                        TextKt.m2375Text4IGK_g(str5, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54) : null;
                composerStartRestartGroup.endReplaceGroup();
                if (z3) {
                    i16 = 1;
                } else {
                    i16 = 2;
                }
                if (z3) {
                    i17 = 1;
                } else {
                    i17 = 5;
                }
                int i114 = (i4 & 14) | 1572864 | (i4 & 112);
                int i25 = i4 << 6;
                TextFieldsKt.MikaTextField(str, function1, modifierKeepsKeyboard6, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1752778738, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i26) {
                        if ((i26 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1752778738, i26, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous> (PlanEditorDialog.kt:370)");
                        }
                        TextKt.m2375Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) composableLambdaRememberComposableLambda6, (Function2<? super Composer, ? super Integer, Unit>) null, function3, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, new KeyboardOptions(0, (Boolean) null, iM6026getTextPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, z3, i17, i16, composerStartRestartGroup, i114 | (1879048192 & i25), i25 & 29360128, 97592);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z3;
                str6 = str5;
                i18 = iM6026getTextPjHm6EE;
            } else {
                if (i7 != 0) {
                    iM6026getTextPjHm6EE = KeyboardType.INSTANCE.m6026getTextPjHm6EE();
                } else {
                    iM6026getTextPjHm6EE = i8;
                }
                if (i10 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i12 != 0) {
                    str5 = null;
                }
                if (i14 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1869443644, i4, -1, "com.wangzan101.mika.task.ui.PlanField (PlanEditorDialog.kt:365)");
                }
                Modifier modifierKeepsKeyboard7 = KeyboardDismissKt.keepsKeyboard(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), str3), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(1239027632);
                ComposableLambda composableLambdaRememberComposableLambda7 = str5 != null ? ComposableLambdaKt.rememberComposableLambda(-825987480, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i115) {
                        if ((i115 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-825987480, i115, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous>.<anonymous> (PlanEditorDialog.kt:371)");
                        }
                        TextKt.m2375Text4IGK_g(str5, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54) : null;
                composerStartRestartGroup.endReplaceGroup();
                if (z3) {
                    i16 = 1;
                } else {
                    i16 = 2;
                }
                if (z3) {
                    i17 = 1;
                } else {
                    i17 = 5;
                }
                int i115 = (i4 & 14) | 1572864 | (i4 & 112);
                int i26 = i4 << 6;
                TextFieldsKt.MikaTextField(str, function1, modifierKeepsKeyboard7, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1752778738, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i27) {
                        if ((i27 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1752778738, i27, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous> (PlanEditorDialog.kt:370)");
                        }
                        TextKt.m2375Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) composableLambdaRememberComposableLambda7, (Function2<? super Composer, ? super Integer, Unit>) null, function3, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, new KeyboardOptions(0, (Boolean) null, iM6026getTextPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, z3, i17, i16, composerStartRestartGroup, i115 | (1879048192 & i26), i26 & 29360128, 97592);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z3;
                str6 = str5;
                i18 = iM6026getTextPjHm6EE;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final String str10 = str6;
                final Function2 function7 = function3;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PlanEditorDialogKt.PlanField_Dp13Hfc$lambda$28(str, function1, str2, str3, i18, z4, str10, function7, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 48;
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            if (composerStartRestartGroup.changed(str2)) {
                i5 = 256;
            } else {
                i5 = 128;
            }
            i4 |= i5;
        }
        if ((i3 & 8) != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            if (composerStartRestartGroup.changed(str3)) {
                i6 = 2048;
            } else {
                i6 = 1024;
            }
            i4 |= i6;
        }
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                i8 = i;
                if (composerStartRestartGroup.changed(i8)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i4 |= i9;
            }
            i10 = i3 & 32;
            if (i10 != 0) {
                if ((196608 & i2) == 0) {
                    z2 = z;
                    if (composerStartRestartGroup.changed(z2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                i12 = i3 & 64;
                if (i12 != 0) {
                    i4 |= 1572864;
                    str5 = str4;
                } else {
                    str5 = str4;
                    if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(str5)) {
                            i13 = 1048576;
                        } else {
                            i13 = 524288;
                        }
                        i4 |= i13;
                    }
                }
                i14 = i3 & 128;
                if (i14 != 0) {
                    i4 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i4 |= i15;
                }
                if ((i4 & 4793491) == 4793490) {
                    if (i7 != 0) {
                        iM6026getTextPjHm6EE = KeyboardType.INSTANCE.m6026getTextPjHm6EE();
                    } else {
                        iM6026getTextPjHm6EE = i8;
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i12 != 0) {
                        str5 = null;
                    }
                    if (i14 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1869443644, i4, -1, "com.wangzan101.mika.task.ui.PlanField (PlanEditorDialog.kt:365)");
                    }
                    Modifier modifierKeepsKeyboard8 = KeyboardDismissKt.keepsKeyboard(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), str3), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(1239027632);
                    ComposableLambda composableLambdaRememberComposableLambda8 = str5 != null ? ComposableLambdaKt.rememberComposableLambda(-825987480, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i116) {
                            if ((i116 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-825987480, i116, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous>.<anonymous> (PlanEditorDialog.kt:371)");
                            }
                            TextKt.m2375Text4IGK_g(str5, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54) : null;
                    composerStartRestartGroup.endReplaceGroup();
                    if (z3) {
                        i16 = 1;
                    } else {
                        i16 = 2;
                    }
                    if (z3) {
                        i17 = 1;
                    } else {
                        i17 = 5;
                    }
                    int i116 = (i4 & 14) | 1572864 | (i4 & 112);
                    int i27 = i4 << 6;
                    TextFieldsKt.MikaTextField(str, function1, modifierKeepsKeyboard8, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1752778738, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i28) {
                            if ((i28 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1752778738, i28, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous> (PlanEditorDialog.kt:370)");
                            }
                            TextKt.m2375Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) composableLambdaRememberComposableLambda8, (Function2<? super Composer, ? super Integer, Unit>) null, function3, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, new KeyboardOptions(0, (Boolean) null, iM6026getTextPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, z3, i17, i16, composerStartRestartGroup, i116 | (1879048192 & i27), i27 & 29360128, 97592);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z4 = z3;
                    str6 = str5;
                    i18 = iM6026getTextPjHm6EE;
                } else {
                    if (i7 != 0) {
                        iM6026getTextPjHm6EE = KeyboardType.INSTANCE.m6026getTextPjHm6EE();
                    } else {
                        iM6026getTextPjHm6EE = i8;
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i12 != 0) {
                        str5 = null;
                    }
                    if (i14 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1869443644, i4, -1, "com.wangzan101.mika.task.ui.PlanField (PlanEditorDialog.kt:365)");
                    }
                    Modifier modifierKeepsKeyboard9 = KeyboardDismissKt.keepsKeyboard(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), str3), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(1239027632);
                    ComposableLambda composableLambdaRememberComposableLambda9 = str5 != null ? ComposableLambdaKt.rememberComposableLambda(-825987480, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i117) {
                            if ((i117 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-825987480, i117, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous>.<anonymous> (PlanEditorDialog.kt:371)");
                            }
                            TextKt.m2375Text4IGK_g(str5, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54) : null;
                    composerStartRestartGroup.endReplaceGroup();
                    if (z3) {
                        i16 = 1;
                    } else {
                        i16 = 2;
                    }
                    if (z3) {
                        i17 = 1;
                    } else {
                        i17 = 5;
                    }
                    int i117 = (i4 & 14) | 1572864 | (i4 & 112);
                    int i28 = i4 << 6;
                    TextFieldsKt.MikaTextField(str, function1, modifierKeepsKeyboard9, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1752778738, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i29) {
                            if ((i29 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1752778738, i29, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous> (PlanEditorDialog.kt:370)");
                            }
                            TextKt.m2375Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) composableLambdaRememberComposableLambda9, (Function2<? super Composer, ? super Integer, Unit>) null, function3, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, new KeyboardOptions(0, (Boolean) null, iM6026getTextPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, z3, i17, i16, composerStartRestartGroup, i117 | (1879048192 & i28), i28 & 29360128, 97592);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z4 = z3;
                    str6 = str5;
                    i18 = iM6026getTextPjHm6EE;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final String str11 = str6;
                    final Function2 function8 = function3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PlanEditorDialogKt.PlanField_Dp13Hfc$lambda$28(str, function1, str2, str3, i18, z4, str11, function8, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            z2 = z;
            i12 = i3 & 64;
            if (i12 != 0) {
                i4 |= 1572864;
                str5 = str4;
            } else {
                str5 = str4;
                if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(str5)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i4 |= i13;
                }
            }
            i14 = i3 & 128;
            if (i14 != 0) {
                i4 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i4 |= i15;
            }
            if ((i4 & 4793491) == 4793490) {
                if (i7 != 0) {
                    iM6026getTextPjHm6EE = KeyboardType.INSTANCE.m6026getTextPjHm6EE();
                } else {
                    iM6026getTextPjHm6EE = i8;
                }
                if (i10 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i12 != 0) {
                    str5 = null;
                }
                if (i14 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1869443644, i4, -1, "com.wangzan101.mika.task.ui.PlanField (PlanEditorDialog.kt:365)");
                }
                Modifier modifierKeepsKeyboard10 = KeyboardDismissKt.keepsKeyboard(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), str3), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(1239027632);
                ComposableLambda composableLambdaRememberComposableLambda10 = str5 != null ? ComposableLambdaKt.rememberComposableLambda(-825987480, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i118) {
                        if ((i118 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-825987480, i118, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous>.<anonymous> (PlanEditorDialog.kt:371)");
                        }
                        TextKt.m2375Text4IGK_g(str5, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54) : null;
                composerStartRestartGroup.endReplaceGroup();
                if (z3) {
                    i16 = 1;
                } else {
                    i16 = 2;
                }
                if (z3) {
                    i17 = 1;
                } else {
                    i17 = 5;
                }
                int i118 = (i4 & 14) | 1572864 | (i4 & 112);
                int i29 = i4 << 6;
                TextFieldsKt.MikaTextField(str, function1, modifierKeepsKeyboard10, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1752778738, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i210) {
                        if ((i210 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1752778738, i210, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous> (PlanEditorDialog.kt:370)");
                        }
                        TextKt.m2375Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) composableLambdaRememberComposableLambda10, (Function2<? super Composer, ? super Integer, Unit>) null, function3, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, new KeyboardOptions(0, (Boolean) null, iM6026getTextPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, z3, i17, i16, composerStartRestartGroup, i118 | (1879048192 & i29), i29 & 29360128, 97592);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z3;
                str6 = str5;
                i18 = iM6026getTextPjHm6EE;
            } else {
                if (i7 != 0) {
                    iM6026getTextPjHm6EE = KeyboardType.INSTANCE.m6026getTextPjHm6EE();
                } else {
                    iM6026getTextPjHm6EE = i8;
                }
                if (i10 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i12 != 0) {
                    str5 = null;
                }
                if (i14 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1869443644, i4, -1, "com.wangzan101.mika.task.ui.PlanField (PlanEditorDialog.kt:365)");
                }
                Modifier modifierKeepsKeyboard11 = KeyboardDismissKt.keepsKeyboard(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), str3), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(1239027632);
                ComposableLambda composableLambdaRememberComposableLambda11 = str5 != null ? ComposableLambdaKt.rememberComposableLambda(-825987480, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i119) {
                        if ((i119 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-825987480, i119, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous>.<anonymous> (PlanEditorDialog.kt:371)");
                        }
                        TextKt.m2375Text4IGK_g(str5, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54) : null;
                composerStartRestartGroup.endReplaceGroup();
                if (z3) {
                    i16 = 1;
                } else {
                    i16 = 2;
                }
                if (z3) {
                    i17 = 1;
                } else {
                    i17 = 5;
                }
                int i119 = (i4 & 14) | 1572864 | (i4 & 112);
                int i210 = i4 << 6;
                TextFieldsKt.MikaTextField(str, function1, modifierKeepsKeyboard11, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1752778738, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i211) {
                        if ((i211 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1752778738, i211, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous> (PlanEditorDialog.kt:370)");
                        }
                        TextKt.m2375Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) composableLambdaRememberComposableLambda11, (Function2<? super Composer, ? super Integer, Unit>) null, function3, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, new KeyboardOptions(0, (Boolean) null, iM6026getTextPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, z3, i17, i16, composerStartRestartGroup, i119 | (1879048192 & i210), i210 & 29360128, 97592);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z3;
                str6 = str5;
                i18 = iM6026getTextPjHm6EE;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final String str12 = str6;
                final Function2 function9 = function3;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PlanEditorDialogKt.PlanField_Dp13Hfc$lambda$28(str, function1, str2, str3, i18, z4, str12, function9, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= CpioConstants.C_ISBLK;
        i8 = i;
        i10 = i3 & 32;
        if (i10 != 0) {
            if ((196608 & i2) == 0) {
                z2 = z;
                if (composerStartRestartGroup.changed(z2)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i4 |= i11;
            }
            i12 = i3 & 64;
            if (i12 != 0) {
                i4 |= 1572864;
                str5 = str4;
            } else {
                str5 = str4;
                if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(str5)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i4 |= i13;
                }
            }
            i14 = i3 & 128;
            if (i14 != 0) {
                i4 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i4 |= i15;
            }
            if ((i4 & 4793491) == 4793490) {
                if (i7 != 0) {
                    iM6026getTextPjHm6EE = KeyboardType.INSTANCE.m6026getTextPjHm6EE();
                } else {
                    iM6026getTextPjHm6EE = i8;
                }
                if (i10 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i12 != 0) {
                    str5 = null;
                }
                if (i14 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1869443644, i4, -1, "com.wangzan101.mika.task.ui.PlanField (PlanEditorDialog.kt:365)");
                }
                Modifier modifierKeepsKeyboard12 = KeyboardDismissKt.keepsKeyboard(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), str3), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(1239027632);
                ComposableLambda composableLambdaRememberComposableLambda12 = str5 != null ? ComposableLambdaKt.rememberComposableLambda(-825987480, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i1110) {
                        if ((i1110 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-825987480, i1110, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous>.<anonymous> (PlanEditorDialog.kt:371)");
                        }
                        TextKt.m2375Text4IGK_g(str5, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54) : null;
                composerStartRestartGroup.endReplaceGroup();
                if (z3) {
                    i16 = 1;
                } else {
                    i16 = 2;
                }
                if (z3) {
                    i17 = 1;
                } else {
                    i17 = 5;
                }
                int i1110 = (i4 & 14) | 1572864 | (i4 & 112);
                int i211 = i4 << 6;
                TextFieldsKt.MikaTextField(str, function1, modifierKeepsKeyboard12, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1752778738, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i212) {
                        if ((i212 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1752778738, i212, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous> (PlanEditorDialog.kt:370)");
                        }
                        TextKt.m2375Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) composableLambdaRememberComposableLambda12, (Function2<? super Composer, ? super Integer, Unit>) null, function3, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, new KeyboardOptions(0, (Boolean) null, iM6026getTextPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, z3, i17, i16, composerStartRestartGroup, i1110 | (1879048192 & i211), i211 & 29360128, 97592);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z3;
                str6 = str5;
                i18 = iM6026getTextPjHm6EE;
            } else {
                if (i7 != 0) {
                    iM6026getTextPjHm6EE = KeyboardType.INSTANCE.m6026getTextPjHm6EE();
                } else {
                    iM6026getTextPjHm6EE = i8;
                }
                if (i10 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i12 != 0) {
                    str5 = null;
                }
                if (i14 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1869443644, i4, -1, "com.wangzan101.mika.task.ui.PlanField (PlanEditorDialog.kt:365)");
                }
                Modifier modifierKeepsKeyboard13 = KeyboardDismissKt.keepsKeyboard(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), str3), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(1239027632);
                ComposableLambda composableLambdaRememberComposableLambda13 = str5 != null ? ComposableLambdaKt.rememberComposableLambda(-825987480, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i1111) {
                        if ((i1111 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-825987480, i1111, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous>.<anonymous> (PlanEditorDialog.kt:371)");
                        }
                        TextKt.m2375Text4IGK_g(str5, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54) : null;
                composerStartRestartGroup.endReplaceGroup();
                if (z3) {
                    i16 = 1;
                } else {
                    i16 = 2;
                }
                if (z3) {
                    i17 = 1;
                } else {
                    i17 = 5;
                }
                int i1111 = (i4 & 14) | 1572864 | (i4 & 112);
                int i212 = i4 << 6;
                TextFieldsKt.MikaTextField(str, function1, modifierKeepsKeyboard13, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1752778738, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i213) {
                        if ((i213 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1752778738, i213, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous> (PlanEditorDialog.kt:370)");
                        }
                        TextKt.m2375Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) composableLambdaRememberComposableLambda13, (Function2<? super Composer, ? super Integer, Unit>) null, function3, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, new KeyboardOptions(0, (Boolean) null, iM6026getTextPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, z3, i17, i16, composerStartRestartGroup, i1111 | (1879048192 & i212), i212 & 29360128, 97592);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z3;
                str6 = str5;
                i18 = iM6026getTextPjHm6EE;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final String str13 = str6;
                final Function2 function10 = function3;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PlanEditorDialogKt.PlanField_Dp13Hfc$lambda$28(str, function1, str2, str3, i18, z4, str13, function10, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        z2 = z;
        i12 = i3 & 64;
        if (i12 != 0) {
            i4 |= 1572864;
            str5 = str4;
        } else {
            str5 = str4;
            if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changed(str5)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i4 |= i13;
            }
        }
        i14 = i3 & 128;
        if (i14 != 0) {
            i4 |= 12582912;
        } else if ((i2 & 12582912) == 0) {
            if (composerStartRestartGroup.changedInstance(function2)) {
                i15 = 8388608;
            } else {
                i15 = 4194304;
            }
            i4 |= i15;
        }
        if ((i4 & 4793491) == 4793490) {
            if (i7 != 0) {
                iM6026getTextPjHm6EE = KeyboardType.INSTANCE.m6026getTextPjHm6EE();
            } else {
                iM6026getTextPjHm6EE = i8;
            }
            if (i10 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (i12 != 0) {
                str5 = null;
            }
            if (i14 != 0) {
                function3 = null;
            } else {
                function3 = function2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1869443644, i4, -1, "com.wangzan101.mika.task.ui.PlanField (PlanEditorDialog.kt:365)");
            }
            Modifier modifierKeepsKeyboard14 = KeyboardDismissKt.keepsKeyboard(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), str3), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(1239027632);
            ComposableLambda composableLambdaRememberComposableLambda14 = str5 != null ? ComposableLambdaKt.rememberComposableLambda(-825987480, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$1$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i1112) {
                    if ((i1112 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-825987480, i1112, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous>.<anonymous> (PlanEditorDialog.kt:371)");
                    }
                    TextKt.m2375Text4IGK_g(str5, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54) : null;
            composerStartRestartGroup.endReplaceGroup();
            if (z3) {
                i16 = 1;
            } else {
                i16 = 2;
            }
            if (z3) {
                i17 = 1;
            } else {
                i17 = 5;
            }
            int i1112 = (i4 & 14) | 1572864 | (i4 & 112);
            int i213 = i4 << 6;
            TextFieldsKt.MikaTextField(str, function1, modifierKeepsKeyboard14, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1752778738, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i214) {
                    if ((i214 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1752778738, i214, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous> (PlanEditorDialog.kt:370)");
                    }
                    TextKt.m2375Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) composableLambdaRememberComposableLambda14, (Function2<? super Composer, ? super Integer, Unit>) null, function3, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, new KeyboardOptions(0, (Boolean) null, iM6026getTextPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, z3, i17, i16, composerStartRestartGroup, i1112 | (1879048192 & i213), i213 & 29360128, 97592);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z4 = z3;
            str6 = str5;
            i18 = iM6026getTextPjHm6EE;
        } else {
            if (i7 != 0) {
                iM6026getTextPjHm6EE = KeyboardType.INSTANCE.m6026getTextPjHm6EE();
            } else {
                iM6026getTextPjHm6EE = i8;
            }
            if (i10 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (i12 != 0) {
                str5 = null;
            }
            if (i14 != 0) {
                function3 = null;
            } else {
                function3 = function2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1869443644, i4, -1, "com.wangzan101.mika.task.ui.PlanField (PlanEditorDialog.kt:365)");
            }
            Modifier modifierKeepsKeyboard15 = KeyboardDismissKt.keepsKeyboard(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), str3), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(1239027632);
            ComposableLambda composableLambdaRememberComposableLambda15 = str5 != null ? ComposableLambdaKt.rememberComposableLambda(-825987480, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$1$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i1113) {
                    if ((i1113 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-825987480, i1113, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous>.<anonymous> (PlanEditorDialog.kt:371)");
                    }
                    TextKt.m2375Text4IGK_g(str5, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54) : null;
            composerStartRestartGroup.endReplaceGroup();
            if (z3) {
                i16 = 1;
            } else {
                i16 = 2;
            }
            if (z3) {
                i17 = 1;
            } else {
                i17 = 5;
            }
            int i1113 = (i4 & 14) | 1572864 | (i4 & 112);
            int i214 = i4 << 6;
            TextFieldsKt.MikaTextField(str, function1, modifierKeepsKeyboard15, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1752778738, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanField$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i215) {
                    if ((i215 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1752778738, i215, -1, "com.wangzan101.mika.task.ui.PlanField.<anonymous> (PlanEditorDialog.kt:370)");
                    }
                    TextKt.m2375Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) composableLambdaRememberComposableLambda15, (Function2<? super Composer, ? super Integer, Unit>) null, function3, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, new KeyboardOptions(0, (Boolean) null, iM6026getTextPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, z3, i17, i16, composerStartRestartGroup, i1113 | (1879048192 & i214), i214 & 29360128, 97592);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z4 = z3;
            str6 = str5;
            i18 = iM6026getTextPjHm6EE;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str14 = str6;
            final Function2 function11 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PlanEditorDialogKt.PlanField_Dp13Hfc$lambda$28(str, function1, str2, str3, i18, z4, str14, function11, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FieldIconButton(final ImageVector imageVector, final String str, final String str2, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-22780097);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(imageVector) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i2 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-22780097, i2, -1, "com.wangzan101.mika.task.ui.FieldIconButton (PlanEditorDialog.kt:382)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(44)), RoundedCornerShapeKt.getCircleShape()), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 3, null), str2);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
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
            IconKt.m1832Iconww6aTOc(imageVector, str, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(20)), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), composerStartRestartGroup, (i2 & 14) | 384 | (i2 & 112), 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PlanEditorDialogKt.FieldIconButton$lambda$30(imageVector, str, str2, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ClockChips(final List<LocalTime> list, final Function1<? super Integer, Unit> function1, final Function1<? super Integer, Unit> function2, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1627050475);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i2 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1627050475, i2, -1, "com.wangzan101.mika.task.ui.ClockChips (PlanEditorDialog.kt:399)");
            }
            float f = 6;
            FlowLayoutKt.FlowRow(null, Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-1587975664, true, new AnonymousClass1(list, function0, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6), function1, function2), composerStartRestartGroup, 54), composerStartRestartGroup, 1573296, 57);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PlanEditorDialogKt.ClockChips$lambda$31(list, function1, function2, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.PlanEditorDialogKt$ClockChips$1, reason: invalid class name */
    /* JADX INFO: compiled from: PlanEditorDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<FlowRowScope, Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ List<LocalTime> $entries;
        final /* synthetic */ Function0<Unit> $onAdd;
        final /* synthetic */ Function1<Integer, Unit> $onEdit;
        final /* synthetic */ Function1<Integer, Unit> $onRemove;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(List<LocalTime> list, Function0<Unit> function0, MikaColors mikaColors, Function1<? super Integer, Unit> function1, Function1<? super Integer, Unit> function2) {
            this.$entries = list;
            this.$onAdd = function0;
            this.$c = mikaColors;
            this.$onEdit = function1;
            this.$onRemove = function2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer, Integer num) {
            invoke(flowRowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6$lambda$1$lambda$0(Function1 function1, int i) {
            function1.invoke(Integer.valueOf(i));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6$lambda$4$lambda$3(Function1 function1, int i) {
            function1.invoke(Integer.valueOf(i));
            return Unit.INSTANCE;
        }

        public final void invoke(FlowRowScope FlowRow, Composer composer, int i) {
            Composer composer2 = composer;
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1587975664, i, -1, "com.wangzan101.mika.task.ui.ClockChips.<anonymous> (PlanEditorDialog.kt:405)");
            }
            composer2.startReplaceGroup(-1331221214);
            List<LocalTime> list = this.$entries;
            MikaColors mikaColors = this.$c;
            final Function1<Integer, Unit> function1 = this.$onEdit;
            Function1<Integer, Unit> function2 = this.$onRemove;
            int i2 = 0;
            final int i3 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                LocalTime localTime = (LocalTime) obj;
                float f = 32;
                Modifier modifierClip = ClipKt.clip(BackgroundKt.m237backgroundbw27NRU(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), mikaColors.getFill(), MikaShapes.INSTANCE.getCard()), MikaShapes.INSTANCE.getCard());
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, i2);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierClip);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                final Function1<Integer, Unit> function3 = function2;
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
                Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null);
                composer2.startReplaceGroup(-1633490746);
                boolean zChanged = composer2.changed(function1) | composer2.changed(i3);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$ClockChips$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlanEditorDialogKt.AnonymousClass1.invoke$lambda$7$lambda$6$lambda$1$lambda$0(function1, i3);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(ClickableKt.m271clickableXHw0xAI$default(modifierFillMaxHeight$default, false, null, null, (Function0) objRememberedValue, 7, null), Dp.m6302constructorimpl(12), 0.0f, Dp.m6302constructorimpl(4), 0.0f, 10, null), "plan-editor-clock-" + i3);
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer2, 48);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierTestTag);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer2.createNode(constructor2);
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
                ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getClock(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), mikaColors.getInk3(), composer, 438, 0);
                SpacerKt.Spacer(SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(5)), composer2, 6);
                final int i5 = i3;
                Function1<Integer, Unit> function4 = function1;
                MikaColors mikaColors2 = mikaColors;
                TextKt.m2375Text4IGK_g(PlanEditorKt.formatPlanClock(localTime), (Modifier) null, mikaColors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 0, 1572864, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier modifierM733width3ABfNKs = SizeKt.m733width3ABfNKs(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(f));
                Role roleM5590boximpl = Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c());
                composer.startReplaceGroup(-1633490746);
                boolean zChanged2 = composer.changed(function3) | composer.changed(i5);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$ClockChips$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlanEditorDialogKt.AnonymousClass1.invoke$lambda$7$lambda$6$lambda$4$lambda$3(function3, i5);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                Modifier modifierTestTag2 = TestTagKt.testTag(ClickableKt.m271clickableXHw0xAI$default(modifierM733width3ABfNKs, false, null, roleM5590boximpl, (Function0) objRememberedValue2, 3, null), "plan-editor-clock-remove-" + i5);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierTestTag2);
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
                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getClose(), UiTextKt.tr(R.string.plans_remove_time, new Object[0]), SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(13)), mikaColors2.getInk3(), composer, 390, 0);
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
                composer2 = composer;
                function2 = function3;
                i3 = i4;
                function1 = function4;
                mikaColors = mikaColors2;
                i2 = 0;
            }
            composer.endReplaceGroup();
            ControlsKt.MikaButton("＋ " + UiTextKt.tr(R.string.plans_add_time, new Object[i2]), this.$onAdd, TestTagKt.testTag(Modifier.INSTANCE, "plan-editor-clock-add"), ButtonKind.Tonal, ButtonSize.Small, false, composer, 28032, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    private static final void PlanDatePickerDialog(final LocalDate localDate, final Function0<Unit> function0, final Function1<? super LocalDate, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1495159659);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(localDate) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1495159659, i3, -1, "com.wangzan101.mika.task.ui.PlanDatePickerDialog (PlanEditorDialog.kt:448)");
            }
            final DatePickerState datePickerStateM1714rememberDatePickerStateEU0dCGE = DatePickerKt.m1714rememberDatePickerStateEU0dCGE(Long.valueOf(localDate.atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()), null, null, 0, null, composerStartRestartGroup, 0, 30);
            composer2 = composerStartRestartGroup;
            DatePickerDialog_androidKt.m1706DatePickerDialogGmEhDVc(function0, ComposableLambdaKt.rememberComposableLambda(-420351079, true, new C17571(datePickerStateM1714rememberDatePickerStateEU0dCGE, function1), composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-9740713, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt.PlanDatePickerDialog.2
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
                        ComposerKt.traceEventStart(-9740713, i4, -1, "com.wangzan101.mika.task.ui.PlanDatePickerDialog.<anonymous> (PlanEditorDialog.kt:465)");
                    }
                    ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$PlanEditorDialogKt.INSTANCE.m8926getLambda$913474886$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, 0.0f, null, null, ComposableLambdaKt.rememberComposableLambda(883634082, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt.PlanDatePickerDialog.3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                    invoke(columnScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope DatePickerDialog, Composer composer3, int i4) {
                    Intrinsics.checkNotNullParameter(DatePickerDialog, "$this$DatePickerDialog");
                    if ((i4 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(883634082, i4, -1, "com.wangzan101.mika.task.ui.PlanDatePickerDialog.<anonymous> (PlanEditorDialog.kt:467)");
                    }
                    DatePickerKt.DatePicker(datePickerStateM1714rememberDatePickerStateEU0dCGE, TestTagKt.testTag(Modifier.INSTANCE, "plan-date-picker"), null, null, null, false, null, composer3, 196656, 92);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 14) | 100666416, 244);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PlanEditorDialogKt.PlanDatePickerDialog$lambda$32(localDate, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanDatePickerDialog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlanEditorDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C17571 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function1<LocalDate, Unit> $onPicked;
        final /* synthetic */ DatePickerState $state;

        /* JADX WARN: Multi-variable type inference failed */
        C17571(DatePickerState datePickerState, Function1<? super LocalDate, Unit> function1) {
            this.$state = datePickerState;
            this.$onPicked = function1;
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
                ComposerKt.traceEventStart(-420351079, i, -1, "com.wangzan101.mika.task.ui.PlanDatePickerDialog.<anonymous> (PlanEditorDialog.kt:456)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "plan-date-ok");
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$state) | composer.changed(this.$onPicked);
            final DatePickerState datePickerState = this.$state;
            final Function1<LocalDate, Unit> function1 = this.$onPicked;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanDatePickerDialog$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PlanEditorDialogKt.C17571.invoke$lambda$2$lambda$1(datePickerState, function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag, false, null, null, null, null, null, null, ComposableSingletons$PlanEditorDialogKt.INSTANCE.m8925getLambda$1324085252$app_release(), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(DatePickerState datePickerState, Function1 function1) {
            Long selectedDateMillis = datePickerState.getSelectedDateMillis();
            if (selectedDateMillis != null) {
                LocalDate localDate = Instant.ofEpochMilli(selectedDateMillis.longValue()).atZone(ZoneOffset.UTC).toLocalDate();
                Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
                function1.invoke(localDate);
            }
            return Unit.INSTANCE;
        }
    }

    private static final void PlanTimePickerDialog(final LocalTime localTime, final String str, final Function0<Unit> function0, final Function1<? super LocalTime, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1869350158);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(localTime) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i2 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1869350158, i2, -1, "com.wangzan101.mika.task.ui.PlanTimePickerDialog (PlanEditorDialog.kt:473)");
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(localTime);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(localTime.getHour());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableIntState mutableIntState = (MutableIntState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged2 = composerStartRestartGroup.changed(localTime);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotIntStateKt.mutableIntStateOf(localTime.getMinute());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableIntState mutableIntState2 = (MutableIntState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            DialogKt.MikaDialog(function0, null, ComposableLambdaKt.rememberComposableLambda(-1695836197, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt.PlanTimePickerDialog.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i3) {
                    if ((i3 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1695836197, i3, -1, "com.wangzan101.mika.task.ui.PlanTimePickerDialog.<anonymous> (PlanEditorDialog.kt:478)");
                    }
                    TextKt.m2375Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1773826468, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt.PlanTimePickerDialog.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanTimePickerDialog$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: PlanEditorDialog.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                    final /* synthetic */ MutableIntState $hour$delegate;
                    final /* synthetic */ MutableIntState $minute$delegate;

                    AnonymousClass1(MutableIntState mutableIntState, MutableIntState mutableIntState2) {
                        this.$hour$delegate = mutableIntState;
                        this.$minute$delegate = mutableIntState2;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$1$lambda$0(MutableIntState mutableIntState, int i) {
                        PlanEditorDialogKt.PlanTimePickerDialog$lambda$35(mutableIntState, i);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$3$lambda$2(MutableIntState mutableIntState, int i) {
                        PlanEditorDialogKt.PlanTimePickerDialog$lambda$38(mutableIntState, i);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer, int i) {
                        if ((i & 3) == 2 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1484246244, i, -1, "com.wangzan101.mika.task.ui.PlanTimePickerDialog.<anonymous>.<anonymous> (PlanEditorDialog.kt:482)");
                        }
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        final MutableIntState mutableIntState = this.$hour$delegate;
                        final MutableIntState mutableIntState2 = this.$minute$delegate;
                        ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer, 54);
                        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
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
                        int iPlanTimePickerDialog$lambda$34 = PlanEditorDialogKt.PlanTimePickerDialog$lambda$34(mutableIntState);
                        composer.startReplaceGroup(5004770);
                        boolean zChanged = composer.changed(mutableIntState);
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanTimePickerDialog$2$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return PlanEditorDialogKt.C17592.AnonymousClass1.invoke$lambda$4$lambda$1$lambda$0(mutableIntState, ((Integer) obj).intValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        PlanEditorDialogKt.NumberWheel(24, iPlanTimePickerDialog$lambda$34, "plan-time-hour", (Function1) objRememberedValue, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 390, 0);
                        TextKt.m2375Text4IGK_g(":", PaddingKt.m685paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m6302constructorimpl(6), 0.0f, 2, null), MikaTheme.INSTANCE.getColors(composer, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getTitle(), composer, 54, 1572864, 65528);
                        int iPlanTimePickerDialog$lambda$37 = PlanEditorDialogKt.PlanTimePickerDialog$lambda$37(mutableIntState2);
                        composer.startReplaceGroup(5004770);
                        boolean zChanged2 = composer.changed(mutableIntState2);
                        Object objRememberedValue2 = composer.rememberedValue();
                        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanTimePickerDialog$2$1$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return PlanEditorDialogKt.C17592.AnonymousClass1.invoke$lambda$4$lambda$3$lambda$2(mutableIntState2, ((Integer) obj).intValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        composer.endReplaceGroup();
                        PlanEditorDialogKt.NumberWheel(60, iPlanTimePickerDialog$lambda$37, "plan-time-minute", (Function1) objRememberedValue2, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 390, 0);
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

                public final void invoke(Composer composer3, int i3) {
                    if ((i3 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1773826468, i3, -1, "com.wangzan101.mika.task.ui.PlanTimePickerDialog.<anonymous> (PlanEditorDialog.kt:481)");
                    }
                    CompositionLocalKt.CompositionLocalProvider(CompositionLocalsKt.getLocalLayoutDirection().provides(LayoutDirection.Ltr), ComposableLambdaKt.rememberComposableLambda(-1484246244, true, new AnonymousClass1(mutableIntState, mutableIntState2), composer3, 54), composer3, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1851816739, true, new C17603(function1, mutableIntState, mutableIntState2), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1929807010, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt.PlanTimePickerDialog.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i3) {
                    if ((i3 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1929807010, i3, -1, "com.wangzan101.mika.task.ui.PlanTimePickerDialog.<anonymous> (PlanEditorDialog.kt:499)");
                    }
                    ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$PlanEditorDialogKt.INSTANCE.getLambda$119204699$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, composerStartRestartGroup, ((i2 >> 6) & 14) | 224640, 66);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PlanEditorDialogKt.PlanTimePickerDialog$lambda$39(localTime, str, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int PlanTimePickerDialog$lambda$34(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int PlanTimePickerDialog$lambda$37(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanTimePickerDialog$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlanEditorDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C17603 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableIntState $hour$delegate;
        final /* synthetic */ MutableIntState $minute$delegate;
        final /* synthetic */ Function1<LocalTime, Unit> $onPicked;

        /* JADX WARN: Multi-variable type inference failed */
        C17603(Function1<? super LocalTime, Unit> function1, MutableIntState mutableIntState, MutableIntState mutableIntState2) {
            this.$onPicked = function1;
            this.$hour$delegate = mutableIntState;
            this.$minute$delegate = mutableIntState2;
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
                ComposerKt.traceEventStart(-1851816739, i, -1, "com.wangzan101.mika.task.ui.PlanTimePickerDialog.<anonymous> (PlanEditorDialog.kt:494)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "plan-time-ok");
            composer.startReplaceGroup(-1746271574);
            boolean zChanged = composer.changed(this.$onPicked) | composer.changed(this.$hour$delegate) | composer.changed(this.$minute$delegate);
            final Function1<LocalTime, Unit> function1 = this.$onPicked;
            final MutableIntState mutableIntState = this.$hour$delegate;
            final MutableIntState mutableIntState2 = this.$minute$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanTimePickerDialog$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PlanEditorDialogKt.C17603.invoke$lambda$1$lambda$0(function1, mutableIntState, mutableIntState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag, false, null, null, null, null, null, null, ComposableSingletons$PlanEditorDialogKt.INSTANCE.getLambda$197194970$app_release(), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, MutableIntState mutableIntState, MutableIntState mutableIntState2) {
            LocalTime localTimeOf = LocalTime.of(PlanEditorDialogKt.PlanTimePickerDialog$lambda$34(mutableIntState), PlanEditorDialogKt.PlanTimePickerDialog$lambda$37(mutableIntState2));
            Intrinsics.checkNotNullExpressionValue(localTimeOf, "of(...)");
            function1.invoke(localTimeOf);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:103:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:104:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:107:0x0319  */
    /* JADX WARN: Code duplicated, block: B:109:0x0327  */
    /* JADX WARN: Code duplicated, block: B:112:0x0366  */
    /* JADX WARN: Code duplicated, block: B:114:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:116:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:119:0x041b  */
    /* JADX WARN: Code duplicated, block: B:122:0x0427  */
    /* JADX WARN: Code duplicated, block: B:123:0x042b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0450  */
    /* JADX WARN: Code duplicated, block: B:128:0x045e  */
    /* JADX WARN: Code duplicated, block: B:131:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:132:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:135:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:136:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:140:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:144:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:71:0x0128  */
    /* JADX WARN: Code duplicated, block: B:74:0x0155  */
    /* JADX WARN: Code duplicated, block: B:76:0x015d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0184  */
    /* JADX WARN: Code duplicated, block: B:80:0x0186  */
    /* JADX WARN: Code duplicated, block: B:83:0x018d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0195  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:91:0x0200  */
    /* JADX WARN: Code duplicated, block: B:92:0x0204  */
    /* JADX WARN: Code duplicated, block: B:95:0x0229  */
    /* JADX WARN: Code duplicated, block: B:97:0x0237  */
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
    public static final void NumberWheel(final int i, final int i2, final String str, final Function1<? super Integer, Unit> function1, Modifier modifier, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        Modifier modifier3;
        MikaColors colors;
        final int iMo369roundToPx0680j_4;
        final ScrollState scrollStateRememberScrollState;
        Object objRememberedValue;
        final CoroutineScope coroutineScope;
        Object objRememberedValue2;
        State state;
        boolean zChanged;
        PlanEditorDialogKt$NumberWheel$1$1 planEditorDialogKt$NumberWheel$1$1RememberedValue;
        boolean z;
        PlanEditorDialogKt$NumberWheel$2$1 planEditorDialogKt$NumberWheel$2$1RememberedValue;
        String str2;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Modifier modifier4;
        State state2;
        String str3;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        String str4;
        Composer composerM3335constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        final int i6;
        boolean zChangedInstance;
        Object objRememberedValue3;
        int currentCompositeKeyHash3;
        Function0<ComposeUiNode> constructor3;
        Composer composerM3335constructorimpl3;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3;
        FontWeight normal;
        long ink3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1121823373);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(i2) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerStartRestartGroup.changed(str) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        int i7 = i4 & 16;
        if (i7 == 0) {
            if ((i3 & CpioConstants.C_ISBLK) == 0) {
                modifier2 = modifier;
                i5 |= composerStartRestartGroup.changed(modifier2) ? 16384 : 8192;
            }
            if ((i5 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1121823373, i5, -1, "com.wangzan101.mika.task.ui.NumberWheel (PlanEditorDialog.kt:506)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                float f = WheelItem;
                iMo369roundToPx0680j_4 = ((Density) objConsume).mo369roundToPx0680j_4(f);
                scrollStateRememberScrollState = ScrollKt.rememberScrollState(i2 * iMo369roundToPx0680j_4, composerStartRestartGroup, 0, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                    objRememberedValue = compositionScopedCoroutineScopeCanceller;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(PlanEditorDialogKt.NumberWheel$lambda$42$lambda$41(scrollStateRememberScrollState, iMo369roundToPx0680j_4, i));
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                state = (State) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                Integer numValueOf = Integer.valueOf(iMo369roundToPx0680j_4);
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                zChanged = composerStartRestartGroup.changed(scrollStateRememberScrollState) | composerStartRestartGroup.changed(iMo369roundToPx0680j_4);
                planEditorDialogKt$NumberWheel$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged || planEditorDialogKt$NumberWheel$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    planEditorDialogKt$NumberWheel$1$1RememberedValue = new PlanEditorDialogKt$NumberWheel$1$1(scrollStateRememberScrollState, iMo369roundToPx0680j_4, state, null);
                    composerStartRestartGroup.updateRememberedValue(planEditorDialogKt$NumberWheel$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(scrollStateRememberScrollState, numValueOf, (Function2) planEditorDialogKt$NumberWheel$1$1RememberedValue, composerStartRestartGroup, 0);
                Integer numValueOf2 = Integer.valueOf(NumberWheel$lambda$43(state));
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                if ((i5 & 7168) == 2048) {
                    z = true;
                } else {
                    z = false;
                }
                planEditorDialogKt$NumberWheel$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z || planEditorDialogKt$NumberWheel$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    planEditorDialogKt$NumberWheel$2$1RememberedValue = new PlanEditorDialogKt$NumberWheel$2$1(function1, state, null);
                    composerStartRestartGroup.updateRememberedValue(planEditorDialogKt$NumberWheel$2$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(numValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) planEditorDialogKt$NumberWheel$2$1RememberedValue, composerStartRestartGroup, 0);
                Modifier modifierM714height3ABfNKs = SizeKt.m714height3ABfNKs(modifier3, Dp.m6302constructorimpl(5.0f * f));
                Alignment center = Alignment.INSTANCE.getCenter();
                str2 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM714height3ABfNKs);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                modifier4 = modifier3;
                state2 = state;
                str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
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
                BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m714height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f), colors.getFill(), MikaShapes.INSTANCE.getTile()), composerStartRestartGroup, 0);
                Modifier modifierTestTag = TestTagKt.testTag(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollStateRememberScrollState, false, null, false, 14, null), str);
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                str4 = "C73@3429L9:Box.kt#2w3rfo";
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
                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f * 2.0f)), composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceGroup(-1686766950);
                i6 = 0;
                while (i6 < i) {
                    Modifier modifierClip = ClipKt.clip(SizeKt.m714height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), WheelItem), MikaShapes.INSTANCE.getTile());
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changed(scrollStateRememberScrollState) | composerStartRestartGroup.changed(i6) | composerStartRestartGroup.changed(iMo369roundToPx0680j_4);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PlanEditorDialogKt.NumberWheel$lambda$51$lambda$50$lambda$49$lambda$47$lambda$46(coroutineScope, scrollStateRememberScrollState, i6, iMo369roundToPx0680j_4);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierTestTag2 = TestTagKt.testTag(ClickableKt.m271clickableXHw0xAI$default(modifierClip, false, null, null, (Function0) objRememberedValue3, 7, null), str + "-" + i6);
                    Alignment center2 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, str2);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                    int i8 = iMo369roundToPx0680j_4;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag2);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str3);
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
                    Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    String str5 = str4;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, str5);
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    String str6 = String.format(Locale.ROOT, "%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i6)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                    TextStyle title = MikaType.INSTANCE.getTitle();
                    TextStyle textStyleM5813copyp1EtxEg = title.m5813copyp1EtxEg((16777183 & 1) != 0 ? title.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? title.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? title.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? title.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? title.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? title.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? title.spanStyle.getFontFeatureSettings() : "tnum", (16777183 & 128) != 0 ? title.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? title.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? title.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? title.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? title.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? title.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? title.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? title.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? title.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? title.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? title.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? title.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? title.platformStyle : null, (16777183 & 1048576) != 0 ? title.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? title.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? title.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? title.paragraphStyle.getTextMotion() : null);
                    if (i6 == NumberWheel$lambda$43(state2)) {
                        normal = FontWeight.INSTANCE.getSemiBold();
                    } else {
                        normal = FontWeight.INSTANCE.getNormal();
                    }
                    FontWeight fontWeight = normal;
                    if (i6 == NumberWheel$lambda$43(state2)) {
                        ink3 = colors.getInk();
                    } else {
                        ink3 = colors.getInk3();
                    }
                    TextKt.m2375Text4IGK_g(str6, (Modifier) null, ink3, 0L, (FontStyle) null, fontWeight, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM5813copyp1EtxEg, composerStartRestartGroup, 0, 0, 65498);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    i6++;
                    str4 = str5;
                    scrollStateRememberScrollState = scrollStateRememberScrollState;
                    modifier4 = modifier4;
                    str2 = str2;
                    iMo369roundToPx0680j_4 = i8;
                    coroutineScope = coroutineScope;
                    state2 = state2;
                    str3 = str3;
                }
                Modifier modifier5 = modifier4;
                composerStartRestartGroup.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(WheelItem * 2.0f)), composerStartRestartGroup, 6);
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
                modifier2 = modifier5;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Modifier modifier6 = modifier2;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PlanEditorDialogKt.NumberWheel$lambda$52(i, i2, str, function1, modifier6, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= CpioConstants.C_ISBLK;
        modifier2 = modifier;
        if ((i5 & 9363) == 9362) {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1121823373, i5, -1, "com.wangzan101.mika.task.ui.NumberWheel (PlanEditorDialog.kt:506)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localDensity2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            float f2 = WheelItem;
            iMo369roundToPx0680j_4 = ((Density) objConsume2).mo369roundToPx0680j_4(f2);
            scrollStateRememberScrollState = ScrollKt.rememberScrollState(i2 * iMo369roundToPx0680j_4, composerStartRestartGroup, 0, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller2);
                objRememberedValue = compositionScopedCoroutineScopeCanceller2;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(PlanEditorDialogKt.NumberWheel$lambda$42$lambda$41(scrollStateRememberScrollState, iMo369roundToPx0680j_4, i));
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            state = (State) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            Integer numValueOf3 = Integer.valueOf(iMo369roundToPx0680j_4);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            zChanged = composerStartRestartGroup.changed(scrollStateRememberScrollState) | composerStartRestartGroup.changed(iMo369roundToPx0680j_4);
            planEditorDialogKt$NumberWheel$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                planEditorDialogKt$NumberWheel$1$1RememberedValue = new PlanEditorDialogKt$NumberWheel$1$1(scrollStateRememberScrollState, iMo369roundToPx0680j_4, state, null);
                composerStartRestartGroup.updateRememberedValue(planEditorDialogKt$NumberWheel$1$1RememberedValue);
            } else {
                planEditorDialogKt$NumberWheel$1$1RememberedValue = new PlanEditorDialogKt$NumberWheel$1$1(scrollStateRememberScrollState, iMo369roundToPx0680j_4, state, null);
                composerStartRestartGroup.updateRememberedValue(planEditorDialogKt$NumberWheel$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(scrollStateRememberScrollState, numValueOf3, (Function2) planEditorDialogKt$NumberWheel$1$1RememberedValue, composerStartRestartGroup, 0);
            Integer numValueOf4 = Integer.valueOf(NumberWheel$lambda$43(state));
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            if ((i5 & 7168) == 2048) {
                z = true;
            } else {
                z = false;
            }
            planEditorDialogKt$NumberWheel$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z) {
                planEditorDialogKt$NumberWheel$2$1RememberedValue = new PlanEditorDialogKt$NumberWheel$2$1(function1, state, null);
                composerStartRestartGroup.updateRememberedValue(planEditorDialogKt$NumberWheel$2$1RememberedValue);
            } else {
                planEditorDialogKt$NumberWheel$2$1RememberedValue = new PlanEditorDialogKt$NumberWheel$2$1(function1, state, null);
                composerStartRestartGroup.updateRememberedValue(planEditorDialogKt$NumberWheel$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) planEditorDialogKt$NumberWheel$2$1RememberedValue, composerStartRestartGroup, 0);
            Modifier modifierM714height3ABfNKs2 = SizeKt.m714height3ABfNKs(modifier3, Dp.m6302constructorimpl(5.0f * f2));
            Alignment center3 = Alignment.INSTANCE.getCenter();
            str2 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM714height3ABfNKs2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            modifier4 = modifier3;
            state2 = state;
            str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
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
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m714height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), colors.getFill(), MikaShapes.INSTANCE.getTile()), composerStartRestartGroup, 0);
            Modifier modifierTestTag3 = TestTagKt.testTag(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollStateRememberScrollState, false, null, false, 14, null), str);
            Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally2, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag3);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            str4 = "C73@3429L9:Box.kt#2w3rfo";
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
            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f2 * 2.0f)), composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(-1686766950);
            i6 = 0;
            while (i6 < i) {
                Modifier modifierClip2 = ClipKt.clip(SizeKt.m714height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), WheelItem), MikaShapes.INSTANCE.getTile());
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changed(scrollStateRememberScrollState) | composerStartRestartGroup.changed(i6) | composerStartRestartGroup.changed(iMo369roundToPx0680j_4);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlanEditorDialogKt.NumberWheel$lambda$51$lambda$50$lambda$49$lambda$47$lambda$46(coroutineScope, scrollStateRememberScrollState, i6, iMo369roundToPx0680j_4);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlanEditorDialogKt.NumberWheel$lambda$51$lambda$50$lambda$49$lambda$47$lambda$46(coroutineScope, scrollStateRememberScrollState, i6, iMo369roundToPx0680j_4);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierTestTag4 = TestTagKt.testTag(ClickableKt.m271clickableXHw0xAI$default(modifierClip2, false, null, null, (Function0) objRememberedValue3, 7, null), str + "-" + i6);
                Alignment center4 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, str2);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(center4, false);
                int i9 = iMo369roundToPx0680j_4;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag4);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str3);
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
                Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                String str7 = str4;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, str7);
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                String str8 = String.format(Locale.ROOT, "%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i6)}, 1));
                Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                TextStyle title2 = MikaType.INSTANCE.getTitle();
                TextStyle textStyleM5813copyp1EtxEg2 = title2.m5813copyp1EtxEg((16777183 & 1) != 0 ? title2.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? title2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? title2.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? title2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? title2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? title2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? title2.spanStyle.getFontFeatureSettings() : "tnum", (16777183 & 128) != 0 ? title2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? title2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? title2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? title2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? title2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? title2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? title2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? title2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? title2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? title2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? title2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? title2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? title2.platformStyle : null, (16777183 & 1048576) != 0 ? title2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? title2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? title2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? title2.paragraphStyle.getTextMotion() : null);
                if (i6 == NumberWheel$lambda$43(state2)) {
                    normal = FontWeight.INSTANCE.getSemiBold();
                } else {
                    normal = FontWeight.INSTANCE.getNormal();
                }
                FontWeight fontWeight2 = normal;
                if (i6 == NumberWheel$lambda$43(state2)) {
                    ink3 = colors.getInk();
                } else {
                    ink3 = colors.getInk3();
                }
                TextKt.m2375Text4IGK_g(str8, (Modifier) null, ink3, 0L, (FontStyle) null, fontWeight2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM5813copyp1EtxEg2, composerStartRestartGroup, 0, 0, 65498);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                i6++;
                str4 = str7;
                scrollStateRememberScrollState = scrollStateRememberScrollState;
                modifier4 = modifier4;
                str2 = str2;
                iMo369roundToPx0680j_4 = i9;
                coroutineScope = coroutineScope;
                state2 = state2;
                str3 = str3;
            }
            Modifier modifier7 = modifier4;
            composerStartRestartGroup.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(WheelItem * 2.0f)), composerStartRestartGroup, 6);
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
            modifier2 = modifier7;
        } else {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1121823373, i5, -1, "com.wangzan101.mika.task.ui.NumberWheel (PlanEditorDialog.kt:506)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ProvidableCompositionLocal<Density> localDensity3 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localDensity3);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            float f3 = WheelItem;
            iMo369roundToPx0680j_4 = ((Density) objConsume3).mo369roundToPx0680j_4(f3);
            scrollStateRememberScrollState = ScrollKt.rememberScrollState(i2 * iMo369roundToPx0680j_4, composerStartRestartGroup, 0, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller3);
                objRememberedValue = compositionScopedCoroutineScopeCanceller3;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(PlanEditorDialogKt.NumberWheel$lambda$42$lambda$41(scrollStateRememberScrollState, iMo369roundToPx0680j_4, i));
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            state = (State) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            Integer numValueOf5 = Integer.valueOf(iMo369roundToPx0680j_4);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            zChanged = composerStartRestartGroup.changed(scrollStateRememberScrollState) | composerStartRestartGroup.changed(iMo369roundToPx0680j_4);
            planEditorDialogKt$NumberWheel$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                planEditorDialogKt$NumberWheel$1$1RememberedValue = new PlanEditorDialogKt$NumberWheel$1$1(scrollStateRememberScrollState, iMo369roundToPx0680j_4, state, null);
                composerStartRestartGroup.updateRememberedValue(planEditorDialogKt$NumberWheel$1$1RememberedValue);
            } else {
                planEditorDialogKt$NumberWheel$1$1RememberedValue = new PlanEditorDialogKt$NumberWheel$1$1(scrollStateRememberScrollState, iMo369roundToPx0680j_4, state, null);
                composerStartRestartGroup.updateRememberedValue(planEditorDialogKt$NumberWheel$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(scrollStateRememberScrollState, numValueOf5, (Function2) planEditorDialogKt$NumberWheel$1$1RememberedValue, composerStartRestartGroup, 0);
            Integer numValueOf6 = Integer.valueOf(NumberWheel$lambda$43(state));
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            if ((i5 & 7168) == 2048) {
                z = true;
            } else {
                z = false;
            }
            planEditorDialogKt$NumberWheel$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z) {
                planEditorDialogKt$NumberWheel$2$1RememberedValue = new PlanEditorDialogKt$NumberWheel$2$1(function1, state, null);
                composerStartRestartGroup.updateRememberedValue(planEditorDialogKt$NumberWheel$2$1RememberedValue);
            } else {
                planEditorDialogKt$NumberWheel$2$1RememberedValue = new PlanEditorDialogKt$NumberWheel$2$1(function1, state, null);
                composerStartRestartGroup.updateRememberedValue(planEditorDialogKt$NumberWheel$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf6, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) planEditorDialogKt$NumberWheel$2$1RememberedValue, composerStartRestartGroup, 0);
            Modifier modifierM714height3ABfNKs3 = SizeKt.m714height3ABfNKs(modifier3, Dp.m6302constructorimpl(5.0f * f3));
            Alignment center5 = Alignment.INSTANCE.getCenter();
            str2 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(center5, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM714height3ABfNKs3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            modifier4 = modifier3;
            state2 = state;
            str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
            BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m714height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f3), colors.getFill(), MikaShapes.INSTANCE.getTile()), composerStartRestartGroup, 0);
            Modifier modifierTestTag5 = TestTagKt.testTag(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollStateRememberScrollState, false, null, false, 14, null), str);
            Alignment.Horizontal centerHorizontally3 = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally3, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag5);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            str4 = "C73@3429L9:Box.kt#2w3rfo";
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
            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f3 * 2.0f)), composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(-1686766950);
            i6 = 0;
            while (i6 < i) {
                Modifier modifierClip3 = ClipKt.clip(SizeKt.m714height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), WheelItem), MikaShapes.INSTANCE.getTile());
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changed(scrollStateRememberScrollState) | composerStartRestartGroup.changed(i6) | composerStartRestartGroup.changed(iMo369roundToPx0680j_4);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlanEditorDialogKt.NumberWheel$lambda$51$lambda$50$lambda$49$lambda$47$lambda$46(coroutineScope, scrollStateRememberScrollState, i6, iMo369roundToPx0680j_4);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlanEditorDialogKt.NumberWheel$lambda$51$lambda$50$lambda$49$lambda$47$lambda$46(coroutineScope, scrollStateRememberScrollState, i6, iMo369roundToPx0680j_4);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierTestTag6 = TestTagKt.testTag(ClickableKt.m271clickableXHw0xAI$default(modifierClip3, false, null, null, (Function0) objRememberedValue3, 7, null), str + "-" + i6);
                Alignment center6 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, str2);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(center6, false);
                int i10 = iMo369roundToPx0680j_4;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag6);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str3);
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
                Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                String str9 = str4;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, str9);
                BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                String str10 = String.format(Locale.ROOT, "%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i6)}, 1));
                Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
                TextStyle title3 = MikaType.INSTANCE.getTitle();
                TextStyle textStyleM5813copyp1EtxEg3 = title3.m5813copyp1EtxEg((16777183 & 1) != 0 ? title3.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? title3.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? title3.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? title3.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? title3.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? title3.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? title3.spanStyle.getFontFeatureSettings() : "tnum", (16777183 & 128) != 0 ? title3.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? title3.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? title3.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? title3.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? title3.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? title3.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? title3.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? title3.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? title3.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? title3.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? title3.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? title3.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? title3.platformStyle : null, (16777183 & 1048576) != 0 ? title3.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? title3.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? title3.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? title3.paragraphStyle.getTextMotion() : null);
                if (i6 == NumberWheel$lambda$43(state2)) {
                    normal = FontWeight.INSTANCE.getSemiBold();
                } else {
                    normal = FontWeight.INSTANCE.getNormal();
                }
                FontWeight fontWeight3 = normal;
                if (i6 == NumberWheel$lambda$43(state2)) {
                    ink3 = colors.getInk();
                } else {
                    ink3 = colors.getInk3();
                }
                TextKt.m2375Text4IGK_g(str10, (Modifier) null, ink3, 0L, (FontStyle) null, fontWeight3, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM5813copyp1EtxEg3, composerStartRestartGroup, 0, 0, 65498);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                i6++;
                str4 = str9;
                scrollStateRememberScrollState = scrollStateRememberScrollState;
                modifier4 = modifier4;
                str2 = str2;
                iMo369roundToPx0680j_4 = i10;
                coroutineScope = coroutineScope;
                state2 = state2;
                str3 = str3;
            }
            Modifier modifier8 = modifier4;
            composerStartRestartGroup.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(WheelItem * 2.0f)), composerStartRestartGroup, 6);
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
            modifier2 = modifier8;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier9 = modifier2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PlanEditorDialogKt.NumberWheel$lambda$52(i, i2, str, function1, modifier9, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int NumberWheel$lambda$42$lambda$41(ScrollState scrollState, int i, int i2) {
        return RangesKt.coerceIn(MathKt.roundToInt(scrollState.getValue() / i), 0, i2 - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NumberWheel$lambda$51$lambda$50$lambda$49$lambda$47$lambda$46(CoroutineScope coroutineScope, ScrollState scrollState, int i, int i2) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PlanEditorDialogKt$NumberWheel$3$1$1$1$1$1(scrollState, i, i2, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PlanSwitch(final String str, final boolean z, final Function1<? super Boolean, Unit> function1, final String str2, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-711688276);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 2048 : 1024;
        }
        if ((i2 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-711688276, i2, -1, "com.wangzan101.mika.task.ui.PlanSwitch (PlanEditorDialog.kt:554)");
            }
            Modifier modifierM714height3ABfNKs = SizeKt.m714height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(48));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM714height3ABfNKs);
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
            TextKt.m2375Text4IGK_g(str, (Modifier) null, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composerStartRestartGroup, i2 & 14, 1572864, 65530);
            ControlsKt.MikaSwitch(z, function1, TestTagKt.testTag(Modifier.INSTANCE, str2), false, composerStartRestartGroup, (i2 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 8);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PlanEditorDialogKt.PlanSwitch$lambda$54(str, z, function1, str2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String planValidationText(PlanValidation planValidation, Composer composer, int i) {
        int i2;
        composer.startReplaceGroup(-754341946);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-754341946, i, -1, "com.wangzan101.mika.task.ui.planValidationText (PlanEditorDialog.kt:566)");
        }
        switch (WhenMappings.$EnumSwitchMapping$0[planValidation.ordinal()]) {
            case 1:
                i2 = R.string.plans_error_content;
                break;
            case 2:
                i2 = R.string.plans_error_content_long;
                break;
            case 3:
                i2 = R.string.plans_error_condition_long;
                break;
            case 4:
                i2 = R.string.plans_error_reminder_condition;
                break;
            case 5:
                i2 = R.string.plans_error_time;
                break;
            case 6:
                i2 = R.string.plans_need_future;
                break;
            case 7:
                i2 = R.string.plans_error_interval;
                break;
            case 8:
                i2 = R.string.plans_error_clock;
                break;
            case 9:
                i2 = R.string.plans_error_zone;
                break;
            case 10:
                i2 = R.string.plans_error_weekdays;
                break;
            case 11:
                i2 = R.string.plans_error_cooldown;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String strTr = UiTextKt.tr(i2, new Object[0]);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strTr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PlanEditorDialog$lambda$3(MutableState<PlanDraft> mutableState, PlanDraft planDraft) {
        mutableState.setValue(planDraft);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PlanEditorDialog$lambda$12(MutableState<TimeTarget> mutableState, TimeTarget timeTarget) {
        mutableState.setValue(timeTarget);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PlanTimePickerDialog$lambda$35(MutableIntState mutableIntState, int i) {
        mutableIntState.setIntValue(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PlanTimePickerDialog$lambda$38(MutableIntState mutableIntState, int i) {
        mutableIntState.setIntValue(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int NumberWheel$lambda$43(State<Integer> state) {
        return state.getValue().intValue();
    }
}
