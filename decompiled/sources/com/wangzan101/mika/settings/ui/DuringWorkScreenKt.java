package com.wangzan101.mika.settings.ui;

import android.content.Context;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.cap.phone.OperatingPace;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.model.usage.TokenBudgetLimits;
import com.wangzan101.mika.device.ui.DeviceAccessSectionKt;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.settings.DeviceAccessSettings;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: DuringWorkScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000f\u001aù\u0004\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00032\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00032\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00010\u00052\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0002\u0010\u0018\u001a\u00020\u00032\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u00032\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u00032\u0014\b\u0002\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u00032\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u000b2\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00010\u00052\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u000b2\u0016\b\u0002\u0010#\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010$\u001a\u00020\u000b2\u0014\b\u0002\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010&\u001a\u00020\u000b2\u0014\b\u0002\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010(\u001a\u00020\u000b2\u0014\b\u0002\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\u00052\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2\u0016\b\u0002\u0010,\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010+\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010-\u001a\u00020\u00032\u0014\b\u0002\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\n\b\u0002\u0010/\u001a\u0004\u0018\u000100H\u0007¢\u0006\u0002\u00101\u001a;\u00104\u001a\u00020\u00012\b\u00105\u001a\u0004\u0018\u00010\u000b2\u0014\u00106\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00010\u00052\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0003¢\u0006\u0002\u00108\u001aW\u00109\u001a\u00020\u00012\b\u00105\u001a\u0004\u0018\u00010\u000b2\u0006\u0010:\u001a\u00020;2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u00010\u00052\u0014\u00106\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00010\u00052\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0003¢\u0006\u0002\u0010=\u001a\u0015\u0010>\u001a\u00020;2\u0006\u0010?\u001a\u00020\u0015H\u0003¢\u0006\u0002\u0010@\u001a\u0015\u0010A\u001a\u00020;2\u0006\u0010?\u001a\u00020\u0015H\u0003¢\u0006\u0002\u0010@\u001a)\u0010B\u001a\u00020\u00012\u0006\u0010?\u001a\u00020\t2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010D\"\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020\u000b03X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006E²\u0006\n\u0010F\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010G\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010H\u001a\u00020;X\u008a\u008e\u0002²\u0006\n\u0010I\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010J\u001a\u00020;X\u008a\u008e\u0002"}, d2 = {"DuringWorkScreen", "", "keepScreenOn", "", "onKeepScreenOn", "Lkotlin/Function1;", "muteTarget", "onMuteTarget", "parallel", "Lcom/wangzan101/mika/settings/ui/ParallelSetting;", "onParallelMax", "", "onBack", "Lkotlin/Function0;", "pocketGuard", "onPocketGuard", "pocketCompletionLock", "onPocketCompletionLock", "autonomous", "onAutonomous", "operatingPace", "Lcom/wangzan101/mika/core/cap/phone/OperatingPace;", "onOperatingPace", "onOpenAppPace", "selfConfig", "onSelfConfig", "selfOperate", "onSelfOperate", "pipOperate", "onPipOperate", "externalSchedule", "onExternalSchedule", "stepLimit", "onStepLimit", "triggerRunMinutes", "onTriggerRunMinutes", "sandboxBudgetMinutes", "onSandboxBudgetMinutes", "attachmentMaxMb", "onAttachmentMaxMb", "workspaceMaxGb", "onWorkspaceMaxGb", "tokenBudget", "", "onTokenBudget", "showTaskCost", "onShowTaskCost", "deviceAccess", "Lcom/wangzan101/mika/settings/DeviceAccessSettings;", "(ZLkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/settings/ui/ParallelSetting;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/cap/phone/OperatingPace;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/functions/Function1;ILkotlin/jvm/functions/Function1;ILkotlin/jvm/functions/Function1;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/settings/DeviceAccessSettings;Landroidx/compose/runtime/Composer;IIIIII)V", "STEP_LIMIT_PRESETS", "", "TriggerRunLimitDialog", "current", "onPick", "onDismiss", "(Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "StepLimitDialog", "custom", "", "onCustom", "(Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "paceLabel", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "(Lcom/wangzan101/mika/core/cap/phone/OperatingPace;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "paceDetail", "ParallelRow", "onMax", "(Lcom/wangzan101/mika/settings/ui/ParallelSetting;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_release", "editingLimit", "editingTriggerLimit", "customLimit", "editingTokenBudget", "customTokenBudget"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DuringWorkScreenKt {
    private static final List<Integer> STEP_LIMIT_PRESETS = CollectionsKt.listOf((Object[]) new Integer[]{30, 60, 120, 240});

    /* JADX INFO: compiled from: DuringWorkScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OperatingPace.values().length];
            try {
                iArr[OperatingPace.FAST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OperatingPace.STANDARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OperatingPace.HUMAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DuringWorkScreen$lambda$47(boolean z, Function1 function1, boolean z2, Function1 function2, ParallelSetting parallelSetting, Function1 function3, Function0 function0, boolean z3, Function1 function4, boolean z4, Function1 function5, boolean z5, Function1 function6, OperatingPace operatingPace, Function1 function7, Function0 function8, boolean z6, Function1 function9, boolean z7, Function1 function10, boolean z8, Function1 function11, boolean z9, Function1 function12, Integer num, Function1 function13, Integer num2, Function1 function14, int i, Function1 function15, int i2, Function1 function16, int i3, Function1 function17, Long l, Function1 function18, boolean z10, Function1 function19, DeviceAccessSettings deviceAccessSettings, int i4, int i5, int i6, int i7, int i8, int i9, Composer composer, int i10) {
        DuringWorkScreen(z, function1, z2, function2, parallelSetting, function3, function0, z3, function4, z4, function5, z5, function6, operatingPace, function7, function8, z6, function9, z7, function10, z8, function11, z9, function12, num, function13, num2, function14, i, function15, i2, function16, i3, function17, l, function18, z10, function19, deviceAccessSettings, composer, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), RecomposeScopeImplKt.updateChangedFlags(i6), RecomposeScopeImplKt.updateChangedFlags(i7), i8, i9);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ParallelRow$lambda$51(ParallelSetting parallelSetting, Function1 function1, int i, Composer composer, int i2) {
        ParallelRow(parallelSetting, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepLimitDialog$lambda$50(Integer num, String str, Function1 function1, Function1 function2, Function0 function0, int i, Composer composer, int i2) {
        StepLimitDialog(num, str, function1, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TriggerRunLimitDialog$lambda$48(Integer num, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        TriggerRunLimitDialog(num, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DuringWorkScreen$lambda$1$lambda$0(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DuringWorkScreen$lambda$3$lambda$2(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DuringWorkScreen$lambda$5$lambda$4(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DuringWorkScreen$lambda$7$lambda$6(OperatingPace it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DuringWorkScreen$lambda$11$lambda$10(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DuringWorkScreen$lambda$13$lambda$12(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DuringWorkScreen$lambda$15$lambda$14(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DuringWorkScreen$lambda$17$lambda$16(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DuringWorkScreen$lambda$19$lambda$18(Integer num) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DuringWorkScreen$lambda$21$lambda$20(Integer num) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DuringWorkScreen$lambda$23$lambda$22(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DuringWorkScreen$lambda$25$lambda$24(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DuringWorkScreen$lambda$27$lambda$26(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DuringWorkScreen$lambda$29$lambda$28(Long l) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DuringWorkScreen$lambda$31$lambda$30(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0143  */
    /* JADX WARN: Code duplicated, block: B:102:0x0149  */
    /* JADX WARN: Code duplicated, block: B:103:0x014c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0154  */
    /* JADX WARN: Code duplicated, block: B:108:0x0159  */
    /* JADX WARN: Code duplicated, block: B:110:0x015f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0165  */
    /* JADX WARN: Code duplicated, block: B:113:0x0168  */
    /* JADX WARN: Code duplicated, block: B:115:0x016d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0173  */
    /* JADX WARN: Code duplicated, block: B:119:0x0176  */
    /* JADX WARN: Code duplicated, block: B:121:0x017c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0182  */
    /* JADX WARN: Code duplicated, block: B:124:0x0185  */
    /* JADX WARN: Code duplicated, block: B:128:0x018f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0192  */
    /* JADX WARN: Code duplicated, block: B:131:0x0196  */
    /* JADX WARN: Code duplicated, block: B:133:0x019e  */
    /* JADX WARN: Code duplicated, block: B:134:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:151:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:152:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:154:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:156:0x01df  */
    /* JADX WARN: Code duplicated, block: B:157:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:162:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:163:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:165:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:167:0x0201  */
    /* JADX WARN: Code duplicated, block: B:168:0x0204  */
    /* JADX WARN: Code duplicated, block: B:172:0x020e  */
    /* JADX WARN: Code duplicated, block: B:173:0x0213  */
    /* JADX WARN: Code duplicated, block: B:175:0x0219  */
    /* JADX WARN: Code duplicated, block: B:177:0x021f  */
    /* JADX WARN: Code duplicated, block: B:178:0x0222  */
    /* JADX WARN: Code duplicated, block: B:182:0x022c  */
    /* JADX WARN: Code duplicated, block: B:183:0x0231  */
    /* JADX WARN: Code duplicated, block: B:185:0x0237  */
    /* JADX WARN: Code duplicated, block: B:187:0x023d  */
    /* JADX WARN: Code duplicated, block: B:188:0x0240  */
    /* JADX WARN: Code duplicated, block: B:192:0x024a  */
    /* JADX WARN: Code duplicated, block: B:193:0x024f  */
    /* JADX WARN: Code duplicated, block: B:195:0x0255  */
    /* JADX WARN: Code duplicated, block: B:197:0x025b  */
    /* JADX WARN: Code duplicated, block: B:198:0x025e  */
    /* JADX WARN: Code duplicated, block: B:202:0x0268  */
    /* JADX WARN: Code duplicated, block: B:203:0x026d  */
    /* JADX WARN: Code duplicated, block: B:205:0x0273  */
    /* JADX WARN: Code duplicated, block: B:207:0x0279  */
    /* JADX WARN: Code duplicated, block: B:208:0x027c  */
    /* JADX WARN: Code duplicated, block: B:212:0x0286  */
    /* JADX WARN: Code duplicated, block: B:213:0x028b  */
    /* JADX WARN: Code duplicated, block: B:215:0x0291  */
    /* JADX WARN: Code duplicated, block: B:217:0x0297  */
    /* JADX WARN: Code duplicated, block: B:218:0x029a  */
    /* JADX WARN: Code duplicated, block: B:220:0x029f  */
    /* JADX WARN: Code duplicated, block: B:223:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:224:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:226:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:228:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:229:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:233:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:234:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:236:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:238:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:239:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:244:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:245:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:247:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:249:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:250:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:255:0x0303  */
    /* JADX WARN: Code duplicated, block: B:256:0x0306  */
    /* JADX WARN: Code duplicated, block: B:258:0x030a  */
    /* JADX WARN: Code duplicated, block: B:260:0x0312  */
    /* JADX WARN: Code duplicated, block: B:261:0x0315  */
    /* JADX WARN: Code duplicated, block: B:266:0x0322  */
    /* JADX WARN: Code duplicated, block: B:267:0x0327  */
    /* JADX WARN: Code duplicated, block: B:269:0x032d  */
    /* JADX WARN: Code duplicated, block: B:271:0x0333  */
    /* JADX WARN: Code duplicated, block: B:272:0x0336  */
    /* JADX WARN: Code duplicated, block: B:276:0x0340  */
    /* JADX WARN: Code duplicated, block: B:277:0x0345  */
    /* JADX WARN: Code duplicated, block: B:279:0x034b  */
    /* JADX WARN: Code duplicated, block: B:281:0x0351  */
    /* JADX WARN: Code duplicated, block: B:282:0x0354  */
    /* JADX WARN: Code duplicated, block: B:286:0x035e  */
    /* JADX WARN: Code duplicated, block: B:287:0x0363  */
    /* JADX WARN: Code duplicated, block: B:289:0x0369  */
    /* JADX WARN: Code duplicated, block: B:291:0x036f  */
    /* JADX WARN: Code duplicated, block: B:292:0x0372  */
    /* JADX WARN: Code duplicated, block: B:296:0x037c  */
    /* JADX WARN: Code duplicated, block: B:297:0x0381  */
    /* JADX WARN: Code duplicated, block: B:299:0x0387  */
    /* JADX WARN: Code duplicated, block: B:301:0x038d  */
    /* JADX WARN: Code duplicated, block: B:302:0x0390  */
    /* JADX WARN: Code duplicated, block: B:306:0x039a  */
    /* JADX WARN: Code duplicated, block: B:307:0x039f  */
    /* JADX WARN: Code duplicated, block: B:309:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:311:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:312:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:316:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:317:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:319:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:321:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:322:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:324:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:327:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:328:0x03da  */
    /* JADX WARN: Code duplicated, block: B:330:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:333:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:337:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:338:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:340:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:343:0x0401  */
    /* JADX WARN: Code duplicated, block: B:348:0x040c  */
    /* JADX WARN: Code duplicated, block: B:349:0x040f  */
    /* JADX WARN: Code duplicated, block: B:351:0x0413  */
    /* JADX WARN: Code duplicated, block: B:354:0x041c  */
    /* JADX WARN: Code duplicated, block: B:359:0x0427  */
    /* JADX WARN: Code duplicated, block: B:360:0x042a  */
    /* JADX WARN: Code duplicated, block: B:362:0x042e  */
    /* JADX WARN: Code duplicated, block: B:364:0x0436  */
    /* JADX WARN: Code duplicated, block: B:369:0x0441  */
    /* JADX WARN: Code duplicated, block: B:370:0x0446  */
    /* JADX WARN: Code duplicated, block: B:372:0x044c  */
    /* JADX WARN: Code duplicated, block: B:374:0x0452  */
    /* JADX WARN: Code duplicated, block: B:375:0x0455  */
    /* JADX WARN: Code duplicated, block: B:379:0x045d  */
    /* JADX WARN: Code duplicated, block: B:380:0x0462  */
    /* JADX WARN: Code duplicated, block: B:382:0x0468  */
    /* JADX WARN: Code duplicated, block: B:384:0x046e  */
    /* JADX WARN: Code duplicated, block: B:385:0x0471  */
    /* JADX WARN: Code duplicated, block: B:389:0x0479  */
    /* JADX WARN: Code duplicated, block: B:390:0x047e  */
    /* JADX WARN: Code duplicated, block: B:392:0x0484  */
    /* JADX WARN: Code duplicated, block: B:394:0x048a  */
    /* JADX WARN: Code duplicated, block: B:395:0x048d  */
    /* JADX WARN: Code duplicated, block: B:399:0x0495  */
    /* JADX WARN: Code duplicated, block: B:400:0x049a  */
    /* JADX WARN: Code duplicated, block: B:402:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:404:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:405:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:409:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:419:0x051f  */
    /* JADX WARN: Code duplicated, block: B:421:0x0529  */
    /* JADX WARN: Code duplicated, block: B:428:0x057b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:429:0x057d  */
    /* JADX WARN: Code duplicated, block: B:430:0x057f  */
    /* JADX WARN: Code duplicated, block: B:432:0x0583  */
    /* JADX WARN: Code duplicated, block: B:434:0x0592  */
    /* JADX WARN: Code duplicated, block: B:436:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:438:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:439:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:441:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:443:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:445:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:447:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:448:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:450:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:452:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:454:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:457:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:458:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:460:0x0601  */
    /* JADX WARN: Code duplicated, block: B:462:0x0610  */
    /* JADX WARN: Code duplicated, block: B:464:0x061f  */
    /* JADX WARN: Code duplicated, block: B:466:0x0623  */
    /* JADX WARN: Code duplicated, block: B:468:0x0632  */
    /* JADX WARN: Code duplicated, block: B:470:0x0640  */
    /* JADX WARN: Code duplicated, block: B:472:0x0644  */
    /* JADX WARN: Code duplicated, block: B:473:0x0646  */
    /* JADX WARN: Code duplicated, block: B:476:0x064c  */
    /* JADX WARN: Code duplicated, block: B:478:0x0660  */
    /* JADX WARN: Code duplicated, block: B:480:0x066e  */
    /* JADX WARN: Code duplicated, block: B:482:0x0674  */
    /* JADX WARN: Code duplicated, block: B:483:0x0676  */
    /* JADX WARN: Code duplicated, block: B:486:0x067c  */
    /* JADX WARN: Code duplicated, block: B:488:0x0690  */
    /* JADX WARN: Code duplicated, block: B:490:0x069e  */
    /* JADX WARN: Code duplicated, block: B:492:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:493:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:496:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:498:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:500:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:502:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:503:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:506:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:508:0x06f0  */
    /* JADX WARN: Code duplicated, block: B:510:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:512:0x0704  */
    /* JADX WARN: Code duplicated, block: B:513:0x0706  */
    /* JADX WARN: Code duplicated, block: B:516:0x070c  */
    /* JADX WARN: Code duplicated, block: B:518:0x0720  */
    /* JADX WARN: Code duplicated, block: B:520:0x072e  */
    /* JADX WARN: Code duplicated, block: B:522:0x0734  */
    /* JADX WARN: Code duplicated, block: B:523:0x0736  */
    /* JADX WARN: Code duplicated, block: B:526:0x073c  */
    /* JADX WARN: Code duplicated, block: B:528:0x0750  */
    /* JADX WARN: Code duplicated, block: B:530:0x075e  */
    /* JADX WARN: Code duplicated, block: B:532:0x0764  */
    /* JADX WARN: Code duplicated, block: B:533:0x0767  */
    /* JADX WARN: Code duplicated, block: B:536:0x076d  */
    /* JADX WARN: Code duplicated, block: B:538:0x0781  */
    /* JADX WARN: Code duplicated, block: B:540:0x078f  */
    /* JADX WARN: Code duplicated, block: B:542:0x0795  */
    /* JADX WARN: Code duplicated, block: B:543:0x0798  */
    /* JADX WARN: Code duplicated, block: B:546:0x079e  */
    /* JADX WARN: Code duplicated, block: B:548:0x07b2  */
    /* JADX WARN: Code duplicated, block: B:550:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:552:0x07c6  */
    /* JADX WARN: Code duplicated, block: B:553:0x07c8  */
    /* JADX WARN: Code duplicated, block: B:556:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:558:0x07e2  */
    /* JADX WARN: Code duplicated, block: B:560:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:562:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:563:0x07f8  */
    /* JADX WARN: Code duplicated, block: B:566:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:568:0x0812  */
    /* JADX WARN: Code duplicated, block: B:570:0x0820  */
    /* JADX WARN: Code duplicated, block: B:572:0x0826  */
    /* JADX WARN: Code duplicated, block: B:573:0x0828  */
    /* JADX WARN: Code duplicated, block: B:576:0x082e  */
    /* JADX WARN: Code duplicated, block: B:578:0x0842  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:580:0x0850  */
    /* JADX WARN: Code duplicated, block: B:583:0x0880  */
    /* JADX WARN: Code duplicated, block: B:584:0x0897  */
    /* JADX WARN: Code duplicated, block: B:587:0x08b6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:590:0x08e9  */
    /* JADX WARN: Code duplicated, block: B:593:0x0910  */
    /* JADX WARN: Code duplicated, block: B:596:0x0937  */
    /* JADX WARN: Code duplicated, block: B:599:0x095b  */
    /* JADX WARN: Code duplicated, block: B:602:0x0982  */
    /* JADX WARN: Code duplicated, block: B:605:0x0a2a  */
    /* JADX WARN: Code duplicated, block: B:609:0x0a73  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:611:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:78:0x0101  */
    /* JADX WARN: Code duplicated, block: B:80:0x0107  */
    /* JADX WARN: Code duplicated, block: B:82:0x010d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0110  */
    /* JADX WARN: Code duplicated, block: B:87:0x011a  */
    /* JADX WARN: Code duplicated, block: B:88:0x011f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0125  */
    /* JADX WARN: Code duplicated, block: B:92:0x012b  */
    /* JADX WARN: Code duplicated, block: B:93:0x012e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0138  */
    /* JADX WARN: Code duplicated, block: B:98:0x013d  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:578:0x0842
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final void DuringWorkScreen(final boolean r84, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r85, final boolean r86, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r87, final com.wangzan101.mika.settings.ui.ParallelSetting r88, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r89, final kotlin.jvm.functions.Function0<kotlin.Unit> r90, boolean r91, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r92, boolean r93, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r94, boolean r95, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r96, com.wangzan101.mika.core.cap.phone.OperatingPace r97, kotlin.jvm.functions.Function1<? super com.wangzan101.mika.core.cap.phone.OperatingPace, kotlin.Unit> r98, kotlin.jvm.functions.Function0<kotlin.Unit> r99, boolean r100, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r101, boolean r102, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r103, boolean r104, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r105, boolean r106, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r107, java.lang.Integer r108, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r109, java.lang.Integer r110, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r111, int r112, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r113, int r114, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r115, int r116, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r117, java.lang.Long r118, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r119, boolean r120, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r121, com.wangzan101.mika.settings.DeviceAccessSettings r122, androidx.compose.runtime.Composer r123, final int r124, final int r125, final int r126, final int r127, final int r128, final int r129) {
        /*
            Method dump skipped, instruction units count: 2719
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.settings.ui.DuringWorkScreenKt.DuringWorkScreen(boolean, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function1, com.wangzan101.mika.settings.ui.ParallelSetting, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function1, com.wangzan101.mika.core.cap.phone.OperatingPace, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function1, java.lang.Integer, kotlin.jvm.functions.Function1, java.lang.Integer, kotlin.jvm.functions.Function1, int, kotlin.jvm.functions.Function1, int, kotlin.jvm.functions.Function1, int, kotlin.jvm.functions.Function1, java.lang.Long, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function1, com.wangzan101.mika.settings.DeviceAccessSettings, androidx.compose.runtime.Composer, int, int, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DuringWorkScreen$lambda$33(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DuringWorkScreen$lambda$34(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DuringWorkScreen$lambda$36(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DuringWorkScreen$lambda$37(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DuringWorkScreen$lambda$39(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DuringWorkScreen$lambda$42(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DuringWorkScreen$lambda$43(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17, reason: invalid class name */
    /* JADX INFO: compiled from: DuringWorkScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass17 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ int $attachmentMaxMb;
        final /* synthetic */ boolean $autonomous;
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<String> $customLimit$delegate;
        final /* synthetic */ MutableState<String> $customTokenBudget$delegate;
        final /* synthetic */ DeviceAccessSettings $deviceAccess;
        final /* synthetic */ MutableState<Boolean> $editingLimit$delegate;
        final /* synthetic */ MutableState<Boolean> $editingTokenBudget$delegate;
        final /* synthetic */ MutableState<Boolean> $editingTriggerLimit$delegate;
        final /* synthetic */ boolean $externalSchedule;
        final /* synthetic */ boolean $keepScreenOn;
        final /* synthetic */ boolean $muteTarget;
        final /* synthetic */ Function1<Integer, Unit> $onAttachmentMaxMb;
        final /* synthetic */ Function1<Boolean, Unit> $onAutonomous;
        final /* synthetic */ Function1<Boolean, Unit> $onExternalSchedule;
        final /* synthetic */ Function1<Boolean, Unit> $onKeepScreenOn;
        final /* synthetic */ Function1<Boolean, Unit> $onMuteTarget;
        final /* synthetic */ Function0<Unit> $onOpenAppPace;
        final /* synthetic */ Function1<OperatingPace, Unit> $onOperatingPace;
        final /* synthetic */ Function1<Integer, Unit> $onParallelMax;
        final /* synthetic */ Function1<Boolean, Unit> $onPipOperate;
        final /* synthetic */ Function1<Boolean, Unit> $onPocketCompletionLock;
        final /* synthetic */ Function1<Boolean, Unit> $onPocketGuard;
        final /* synthetic */ Function1<Integer, Unit> $onSandboxBudgetMinutes;
        final /* synthetic */ Function1<Boolean, Unit> $onSelfConfig;
        final /* synthetic */ Function1<Boolean, Unit> $onSelfOperate;
        final /* synthetic */ Function1<Boolean, Unit> $onShowTaskCost;
        final /* synthetic */ Function1<Integer, Unit> $onStepLimit;
        final /* synthetic */ Function1<Long, Unit> $onTokenBudget;
        final /* synthetic */ Function1<Integer, Unit> $onTriggerRunMinutes;
        final /* synthetic */ Function1<Integer, Unit> $onWorkspaceMaxGb;
        final /* synthetic */ OperatingPace $operatingPace;
        final /* synthetic */ ParallelSetting $parallel;
        final /* synthetic */ boolean $pipOperate;
        final /* synthetic */ boolean $pocketCompletionLock;
        final /* synthetic */ boolean $pocketGuard;
        final /* synthetic */ int $sandboxBudgetMinutes;
        final /* synthetic */ boolean $selfConfig;
        final /* synthetic */ boolean $selfOperate;
        final /* synthetic */ boolean $showTaskCost;
        final /* synthetic */ Integer $stepLimit;
        final /* synthetic */ Long $tokenBudget;
        final /* synthetic */ Integer $triggerRunMinutes;
        final /* synthetic */ int $workspaceMaxGb;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass17(DeviceAccessSettings deviceAccessSettings, Integer num, Function1<? super Integer, Unit> function1, Integer num2, Function1<? super Integer, Unit> function2, Long l, Function1<? super Long, Unit> function3, Function1<? super Boolean, Unit> function4, boolean z, Function1<? super Boolean, Unit> function5, boolean z2, boolean z3, Function1<? super Boolean, Unit> function6, boolean z4, Function1<? super Boolean, Unit> function7, Function1<? super Boolean, Unit> function8, boolean z5, int i, Function1<? super Integer, Unit> function9, int i2, Function1<? super Integer, Unit> function10, int i3, Function1<? super Integer, Unit> function11, Function1<? super Boolean, Unit> function12, boolean z6, ParallelSetting parallelSetting, Context context, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, Function1<? super Integer, Unit> function13, Function1<? super Boolean, Unit> function14, boolean z7, Function1<? super Boolean, Unit> function15, boolean z8, Function1<? super Boolean, Unit> function16, boolean z9, Function1<? super Boolean, Unit> function17, boolean z10, Function0<Unit> function0, OperatingPace operatingPace, Function1<? super OperatingPace, Unit> function18) {
            this.$deviceAccess = deviceAccessSettings;
            this.$stepLimit = num;
            this.$onStepLimit = function1;
            this.$triggerRunMinutes = num2;
            this.$onTriggerRunMinutes = function2;
            this.$tokenBudget = l;
            this.$onTokenBudget = function3;
            this.$onAutonomous = function4;
            this.$autonomous = z;
            this.$onKeepScreenOn = function5;
            this.$keepScreenOn = z2;
            this.$pocketGuard = z3;
            this.$onPocketGuard = function6;
            this.$pocketCompletionLock = z4;
            this.$onPocketCompletionLock = function7;
            this.$onMuteTarget = function8;
            this.$muteTarget = z5;
            this.$sandboxBudgetMinutes = i;
            this.$onSandboxBudgetMinutes = function9;
            this.$attachmentMaxMb = i2;
            this.$onAttachmentMaxMb = function10;
            this.$workspaceMaxGb = i3;
            this.$onWorkspaceMaxGb = function11;
            this.$onShowTaskCost = function12;
            this.$showTaskCost = z6;
            this.$parallel = parallelSetting;
            this.$context = context;
            this.$customLimit$delegate = mutableState;
            this.$editingLimit$delegate = mutableState2;
            this.$editingTriggerLimit$delegate = mutableState3;
            this.$customTokenBudget$delegate = mutableState4;
            this.$editingTokenBudget$delegate = mutableState5;
            this.$onParallelMax = function13;
            this.$onSelfConfig = function14;
            this.$selfConfig = z7;
            this.$onSelfOperate = function15;
            this.$selfOperate = z8;
            this.$onPipOperate = function16;
            this.$pipOperate = z9;
            this.$onExternalSchedule = function17;
            this.$externalSchedule = z10;
            this.$onOpenAppPace = function0;
            this.$operatingPace = operatingPace;
            this.$onOperatingPace = function18;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$1, reason: invalid class name */
        /* JADX INFO: compiled from: DuringWorkScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ boolean $autonomous;
            final /* synthetic */ Function1<Boolean, Unit> $onAutonomous;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(Function1<? super Boolean, Unit> function1, boolean z) {
                this.$onAutonomous = function1;
                this.$autonomous = z;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(Function1 function1, boolean z) {
                function1.invoke(Boolean.valueOf(!z));
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(341860573, i, -1, "com.wangzan101.mika.settings.ui.DuringWorkScreen.<anonymous>.<anonymous> (DuringWorkScreen.kt:77)");
                }
                String title = AutonomyCopy.INSTANCE.getTITLE();
                String subtitle = AutonomyCopy.INSTANCE.getSUBTITLE();
                composer.startReplaceGroup(-1633490746);
                boolean zChanged = composer.changed(this.$onAutonomous) | composer.changed(this.$autonomous);
                final Function1<Boolean, Unit> function1 = this.$onAutonomous;
                final boolean z = this.$autonomous;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DuringWorkScreenKt.AnonymousClass17.AnonymousClass1.invoke$lambda$1$lambda$0(function1, z);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                final boolean z2 = this.$autonomous;
                final Function1<Boolean, Unit> function2 = this.$onAutonomous;
                RowsKt.m9161ListRowkE2Emc(null, title, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, subtitle, ComposableLambdaKt.rememberComposableLambda(1365645084, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt.DuringWorkScreen.17.1.2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1365645084, i2, -1, "com.wangzan101.mika.settings.ui.DuringWorkScreen.<anonymous>.<anonymous>.<anonymous> (DuringWorkScreen.kt:78)");
                        }
                        ControlsKt.MikaSwitch(z2, function2, TestTagKt.testTag(Modifier.INSTANCE, "work-autonomous"), false, composer2, 384, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 3078, 3072, 3572);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$2, reason: invalid class name */
        /* JADX INFO: compiled from: DuringWorkScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ int $attachmentMaxMb;
            final /* synthetic */ Context $context;
            final /* synthetic */ MutableState<String> $customLimit$delegate;
            final /* synthetic */ MutableState<String> $customTokenBudget$delegate;
            final /* synthetic */ MutableState<Boolean> $editingLimit$delegate;
            final /* synthetic */ MutableState<Boolean> $editingTokenBudget$delegate;
            final /* synthetic */ MutableState<Boolean> $editingTriggerLimit$delegate;
            final /* synthetic */ boolean $keepScreenOn;
            final /* synthetic */ boolean $muteTarget;
            final /* synthetic */ Function1<Integer, Unit> $onAttachmentMaxMb;
            final /* synthetic */ Function1<Boolean, Unit> $onKeepScreenOn;
            final /* synthetic */ Function1<Boolean, Unit> $onMuteTarget;
            final /* synthetic */ Function1<Integer, Unit> $onParallelMax;
            final /* synthetic */ Function1<Boolean, Unit> $onPocketCompletionLock;
            final /* synthetic */ Function1<Boolean, Unit> $onPocketGuard;
            final /* synthetic */ Function1<Integer, Unit> $onSandboxBudgetMinutes;
            final /* synthetic */ Function1<Boolean, Unit> $onShowTaskCost;
            final /* synthetic */ Function1<Integer, Unit> $onWorkspaceMaxGb;
            final /* synthetic */ ParallelSetting $parallel;
            final /* synthetic */ boolean $pocketCompletionLock;
            final /* synthetic */ boolean $pocketGuard;
            final /* synthetic */ int $sandboxBudgetMinutes;
            final /* synthetic */ boolean $showTaskCost;
            final /* synthetic */ Integer $stepLimit;
            final /* synthetic */ Long $tokenBudget;
            final /* synthetic */ Integer $triggerRunMinutes;
            final /* synthetic */ int $workspaceMaxGb;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass2(Function1<? super Boolean, Unit> function1, boolean z, boolean z2, Function1<? super Boolean, Unit> function2, boolean z3, Function1<? super Boolean, Unit> function3, Function1<? super Boolean, Unit> function4, boolean z4, Integer num, int i, Function1<? super Integer, Unit> function5, int i2, Function1<? super Integer, Unit> function6, int i3, Function1<? super Integer, Unit> function7, Long l, Function1<? super Boolean, Unit> function8, boolean z5, ParallelSetting parallelSetting, Context context, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, Integer num2, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, Function1<? super Integer, Unit> function9) {
                this.$onKeepScreenOn = function1;
                this.$keepScreenOn = z;
                this.$pocketGuard = z2;
                this.$onPocketGuard = function2;
                this.$pocketCompletionLock = z3;
                this.$onPocketCompletionLock = function3;
                this.$onMuteTarget = function4;
                this.$muteTarget = z4;
                this.$stepLimit = num;
                this.$sandboxBudgetMinutes = i;
                this.$onSandboxBudgetMinutes = function5;
                this.$attachmentMaxMb = i2;
                this.$onAttachmentMaxMb = function6;
                this.$workspaceMaxGb = i3;
                this.$onWorkspaceMaxGb = function7;
                this.$tokenBudget = l;
                this.$onShowTaskCost = function8;
                this.$showTaskCost = z5;
                this.$parallel = parallelSetting;
                this.$context = context;
                this.$customLimit$delegate = mutableState;
                this.$editingLimit$delegate = mutableState2;
                this.$editingTriggerLimit$delegate = mutableState3;
                this.$triggerRunMinutes = num2;
                this.$customTokenBudget$delegate = mutableState4;
                this.$editingTokenBudget$delegate = mutableState5;
                this.$onParallelMax = function9;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(Function1 function1, boolean z) {
                function1.invoke(Boolean.valueOf(!z));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$4$lambda$3(boolean z, boolean z2, Function1 function1) {
                if (z || z2) {
                    function1.invoke(Boolean.valueOf(!z2));
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$6$lambda$5(boolean z, boolean z2, Function1 function1) {
                if (z || z2) {
                    function1.invoke(Boolean.valueOf(!z2));
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$8$lambda$7(Function1 function1, boolean z) {
                function1.invoke(Boolean.valueOf(!z));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$11$lambda$10(Integer num, MutableState mutableState, MutableState mutableState2) {
                String string = null;
                if (num != null) {
                    if (DuringWorkScreenKt.STEP_LIMIT_PRESETS.contains(Integer.valueOf(num.intValue()))) {
                        num = null;
                    }
                    if (num != null) {
                        string = num.toString();
                    }
                }
                if (string == null) {
                    string = "";
                }
                DuringWorkScreenKt.DuringWorkScreen$lambda$40(mutableState, string);
                DuringWorkScreenKt.DuringWorkScreen$lambda$34(mutableState2, true);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$13$lambda$12(MutableState mutableState) {
                DuringWorkScreenKt.DuringWorkScreen$lambda$37(mutableState, true);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$16$lambda$15(Long l, MutableState mutableState, MutableState mutableState2) {
                String string = null;
                if (l != null) {
                    if (TokenBudgetLimits.INSTANCE.getPRESETS().contains(Long.valueOf(l.longValue()))) {
                        l = null;
                    }
                    if (l != null) {
                        string = l.toString();
                    }
                }
                if (string == null) {
                    string = "";
                }
                DuringWorkScreenKt.DuringWorkScreen$lambda$46(mutableState, string);
                DuringWorkScreenKt.DuringWorkScreen$lambda$43(mutableState2, true);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$18$lambda$17(Function1 function1, boolean z) {
                function1.invoke(Boolean.valueOf(!z));
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-422332794, i, -1, "com.wangzan101.mika.settings.ui.DuringWorkScreen.<anonymous>.<anonymous> (DuringWorkScreen.kt:82)");
                }
                ImageVector sun = MikaIcons.INSTANCE.getSun();
                String strStringResource = StringResources_androidKt.stringResource(R.string.settings_keep_on, composer, 0);
                composer.startReplaceGroup(-1633490746);
                boolean zChanged = composer.changed(this.$onKeepScreenOn) | composer.changed(this.$keepScreenOn);
                final Function1<Boolean, Unit> function1 = this.$onKeepScreenOn;
                final boolean z = this.$keepScreenOn;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DuringWorkScreenKt.AnonymousClass17.AnonymousClass2.invoke$lambda$1$lambda$0(function1, z);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                final boolean z2 = this.$keepScreenOn;
                final Function1<Boolean, Unit> function2 = this.$onKeepScreenOn;
                RowsKt.m9161ListRowkE2Emc(sun, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-112928507, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt.DuringWorkScreen.17.2.2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-112928507, i2, -1, "com.wangzan101.mika.settings.ui.DuringWorkScreen.<anonymous>.<anonymous>.<anonymous> (DuringWorkScreen.kt:83)");
                        }
                        ControlsKt.MikaSwitch(z2, function2, TestTagKt.testTag(Modifier.INSTANCE, "work-keep-screen-on"), false, composer2, 384, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 3078, 3072, 7668);
                composer.startReplaceGroup(1849434622);
                Context context = this.$context;
                Object objRememberedValue2 = composer.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = Boolean.valueOf(PocketGuardManager.INSTANCE.sensorsAvailable(context));
                    composer.updateRememberedValue(objRememberedValue2);
                }
                final boolean zBooleanValue = ((Boolean) objRememberedValue2).booleanValue();
                composer.endReplaceGroup();
                ImageVector shield = MikaIcons.INSTANCE.getShield();
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.pocket_guard_title, composer, 0);
                String strStringResource3 = StringResources_androidKt.stringResource(zBooleanValue ? R.string.pocket_guard_summary : R.string.pocket_guard_unavailable, composer, 0);
                composer.startReplaceGroup(-1746271574);
                boolean zChanged2 = composer.changed(this.$pocketGuard) | composer.changed(this.$onPocketGuard);
                final boolean z3 = this.$pocketGuard;
                final Function1<Boolean, Unit> function3 = this.$onPocketGuard;
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$2$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DuringWorkScreenKt.AnonymousClass17.AnonymousClass2.invoke$lambda$4$lambda$3(zBooleanValue, z3, function3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                composer.endReplaceGroup();
                final boolean z4 = this.$pocketGuard;
                final Function1<Boolean, Unit> function4 = this.$onPocketGuard;
                RowsKt.m9161ListRowkE2Emc(shield, strStringResource2, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue3, null, 0, strStringResource3, ComposableLambdaKt.rememberComposableLambda(-85607300, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt.DuringWorkScreen.17.2.4
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-85607300, i2, -1, "com.wangzan101.mika.settings.ui.DuringWorkScreen.<anonymous>.<anonymous>.<anonymous> (DuringWorkScreen.kt:87)");
                        }
                        ControlsKt.MikaSwitch(z4, function4, TestTagKt.testTag(Modifier.INSTANCE, "work-pocket-guard"), zBooleanValue || z4, composer2, 384, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 6, 3072, 3580);
                ImageVector lock = MikaIcons.INSTANCE.getLock();
                String strStringResource4 = StringResources_androidKt.stringResource(R.string.pocket_completion_lock_title, composer, 0);
                String strStringResource5 = StringResources_androidKt.stringResource(zBooleanValue ? R.string.pocket_completion_lock_summary : R.string.pocket_guard_unavailable, composer, 0);
                composer.startReplaceGroup(-1746271574);
                boolean zChanged3 = composer.changed(this.$pocketCompletionLock) | composer.changed(this.$onPocketCompletionLock);
                final boolean z5 = this.$pocketCompletionLock;
                final Function1<Boolean, Unit> function5 = this.$onPocketCompletionLock;
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$2$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DuringWorkScreenKt.AnonymousClass17.AnonymousClass2.invoke$lambda$6$lambda$5(zBooleanValue, z5, function5);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                composer.endReplaceGroup();
                final boolean z6 = this.$pocketCompletionLock;
                final Function1<Boolean, Unit> function6 = this.$onPocketCompletionLock;
                RowsKt.m9161ListRowkE2Emc(lock, strStringResource4, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue4, null, 0, strStringResource5, ComposableLambdaKt.rememberComposableLambda(-489971011, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt.DuringWorkScreen.17.2.6
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-489971011, i2, -1, "com.wangzan101.mika.settings.ui.DuringWorkScreen.<anonymous>.<anonymous>.<anonymous> (DuringWorkScreen.kt:90)");
                        }
                        ControlsKt.MikaSwitch(z6, function6, TestTagKt.testTag(Modifier.INSTANCE, "work-pocket-completion-lock"), zBooleanValue || z6, composer2, 384, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 6, 3072, 3580);
                ImageVector mute = MikaIcons.INSTANCE.getMute();
                String strStringResource6 = StringResources_androidKt.stringResource(R.string.settings_mute, composer, 0);
                composer.startReplaceGroup(-1633490746);
                boolean zChanged4 = composer.changed(this.$onMuteTarget) | composer.changed(this.$muteTarget);
                final Function1<Boolean, Unit> function7 = this.$onMuteTarget;
                final boolean z7 = this.$muteTarget;
                Object objRememberedValue5 = composer.rememberedValue();
                if (zChanged4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$2$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DuringWorkScreenKt.AnonymousClass17.AnonymousClass2.invoke$lambda$8$lambda$7(function7, z7);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue5);
                }
                composer.endReplaceGroup();
                final boolean z8 = this.$muteTarget;
                final Function1<Boolean, Unit> function8 = this.$onMuteTarget;
                RowsKt.m9161ListRowkE2Emc(mute, strStringResource6, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue5, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-894334722, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt.DuringWorkScreen.17.2.8
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-894334722, i2, -1, "com.wangzan101.mika.settings.ui.DuringWorkScreen.<anonymous>.<anonymous>.<anonymous> (DuringWorkScreen.kt:93)");
                        }
                        ControlsKt.MikaSwitch(z8, function8, TestTagKt.testTag(Modifier.INSTANCE, "work-mute-target"), false, composer2, 384, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 6, 3072, 7676);
                ImageVector clock = MikaIcons.INSTANCE.getClock();
                String strStringResource7 = StringResources_androidKt.stringResource(R.string.settings_step_limit, composer, 0);
                composer.startReplaceGroup(-1746271574);
                boolean zChanged5 = composer.changed(this.$stepLimit);
                final Integer num = this.$stepLimit;
                final MutableState<String> mutableState = this.$customLimit$delegate;
                final MutableState<Boolean> mutableState2 = this.$editingLimit$delegate;
                Object objRememberedValue6 = composer.rememberedValue();
                if (zChanged5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$2$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DuringWorkScreenKt.AnonymousClass17.AnonymousClass2.invoke$lambda$11$lambda$10(num, mutableState, mutableState2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue6);
                }
                composer.endReplaceGroup();
                final Integer num2 = this.$stepLimit;
                RowsKt.m9161ListRowkE2Emc(clock, strStringResource7, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue6, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1298698433, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt.DuringWorkScreen.17.2.10
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num3) {
                        invoke(rowScope, composer2, num3.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                        String strStringResource8;
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1298698433, i2, -1, "com.wangzan101.mika.settings.ui.DuringWorkScreen.<anonymous>.<anonymous>.<anonymous> (DuringWorkScreen.kt:99)");
                        }
                        Integer num3 = num2;
                        if (num3 != null) {
                            strStringResource8 = UiTextKt.trPlural(R.plurals.chat_steps_n, num3.intValue(), new Object[0]);
                        } else {
                            strStringResource8 = null;
                        }
                        composer2.startReplaceGroup(1786289994);
                        if (strStringResource8 == null) {
                            strStringResource8 = StringResources_androidKt.stringResource(R.string.settings_step_limit_off, composer2, 0);
                        }
                        composer2.endReplaceGroup();
                        RowsKt.RowValue(strStringResource8, null, composer2, 0, 2);
                        RowsKt.RowChevron(composer2, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 6, 3072, 7676);
                ImageVector clock2 = MikaIcons.INSTANCE.getClock();
                String strStringResource8 = StringResources_androidKt.stringResource(R.string.settings_trigger_run_limit, composer, 0);
                composer.startReplaceGroup(5004770);
                final MutableState<Boolean> mutableState3 = this.$editingTriggerLimit$delegate;
                Object objRememberedValue7 = composer.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$2$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DuringWorkScreenKt.AnonymousClass17.AnonymousClass2.invoke$lambda$13$lambda$12(mutableState3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue7);
                }
                Function0 function0 = (Function0) objRememberedValue7;
                composer.endReplaceGroup();
                final Integer num3 = this.$triggerRunMinutes;
                RowsKt.m9161ListRowkE2Emc(clock2, strStringResource8, null, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1703062144, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt.DuringWorkScreen.17.2.12
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num4) {
                        invoke(rowScope, composer2, num4.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                        String strStringResource9;
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1703062144, i2, -1, "com.wangzan101.mika.settings.ui.DuringWorkScreen.<anonymous>.<anonymous>.<anonymous> (DuringWorkScreen.kt:106)");
                        }
                        Integer num4 = num3;
                        if (num4 != null) {
                            strStringResource9 = UiTextKt.trPlural(R.plurals.settings_trigger_run_minutes_n, num4.intValue(), new Object[0]);
                        } else {
                            strStringResource9 = null;
                        }
                        composer2.startReplaceGroup(-260179611);
                        if (strStringResource9 == null) {
                            strStringResource9 = StringResources_androidKt.stringResource(R.string.settings_step_limit_off, composer2, 0);
                        }
                        composer2.endReplaceGroup();
                        RowsKt.RowValue(strStringResource9, null, composer2, 0, 2);
                        RowsKt.RowChevron(composer2, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 805306374, 3072, 7676);
                TierSettingRowKt.TierSettingRow(R.string.settings_sandbox_budget, R.string.settings_sandbox_budget_sub, FeatureFlags.INSTANCE.getSANDBOX_BUDGET_MINUTES(), R.plurals.settings_sandbox_budget_minutes_n, this.$sandboxBudgetMinutes, this.$onSandboxBudgetMinutes, composer, 0);
                TierSettingRowKt.TierSettingRow(R.string.settings_attachment_file_limit, R.string.settings_attachment_file_limit_sub, FeatureFlags.INSTANCE.getATTACHMENT_FILE_LIMIT_MB(), R.plurals.settings_attachment_file_limit_mb_n, this.$attachmentMaxMb, this.$onAttachmentMaxMb, composer, 0);
                TierSettingRowKt.TierSettingRow(R.string.settings_workspace_size_limit, R.string.settings_workspace_size_limit_sub, FeatureFlags.INSTANCE.getWORKSPACE_LIMIT_GB(), R.plurals.settings_workspace_size_limit_gb_n, this.$workspaceMaxGb, this.$onWorkspaceMaxGb, composer, 0);
                ImageVector clock3 = MikaIcons.INSTANCE.getClock();
                String strStringResource9 = StringResources_androidKt.stringResource(R.string.settings_task_token_budget, composer, 0);
                composer.startReplaceGroup(-1746271574);
                boolean zChanged6 = composer.changed(this.$tokenBudget);
                final Long l = this.$tokenBudget;
                final MutableState<String> mutableState4 = this.$customTokenBudget$delegate;
                final MutableState<Boolean> mutableState5 = this.$editingTokenBudget$delegate;
                Object objRememberedValue8 = composer.rememberedValue();
                if (zChanged6 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$2$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DuringWorkScreenKt.AnonymousClass17.AnonymousClass2.invoke$lambda$16$lambda$15(l, mutableState4, mutableState5);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue8);
                }
                composer.endReplaceGroup();
                final Long l2 = this.$tokenBudget;
                RowsKt.m9161ListRowkE2Emc(clock3, strStringResource9, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue8, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-2107425855, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt.DuringWorkScreen.17.2.14
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num4) {
                        invoke(rowScope, composer2, num4.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2107425855, i2, -1, "com.wangzan101.mika.settings.ui.DuringWorkScreen.<anonymous>.<anonymous>.<anonymous> (DuringWorkScreen.kt:122)");
                        }
                        Long l3 = l2;
                        String strStringResource10 = l3 != null ? TokenBudgetDialogKt.tokenBudgetNumber(l3.longValue()) : null;
                        composer2.startReplaceGroup(1988318018);
                        if (strStringResource10 == null) {
                            strStringResource10 = StringResources_androidKt.stringResource(R.string.settings_token_budget_unlimited, composer2, 0);
                        }
                        composer2.endReplaceGroup();
                        RowsKt.RowValue(strStringResource10, null, composer2, 0, 2);
                        RowsKt.RowChevron(composer2, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 6, 3072, 7676);
                String strStringResource10 = StringResources_androidKt.stringResource(R.string.settings_show_task_cost, composer, 0);
                composer.startReplaceGroup(-1633490746);
                boolean zChanged7 = composer.changed(this.$onShowTaskCost) | composer.changed(this.$showTaskCost);
                final Function1<Boolean, Unit> function9 = this.$onShowTaskCost;
                final boolean z9 = this.$showTaskCost;
                Object objRememberedValue9 = composer.rememberedValue();
                if (zChanged7 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$2$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DuringWorkScreenKt.AnonymousClass17.AnonymousClass2.invoke$lambda$18$lambda$17(function9, z9);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue9);
                }
                composer.endReplaceGroup();
                final boolean z10 = this.$showTaskCost;
                final Function1<Boolean, Unit> function10 = this.$onShowTaskCost;
                RowsKt.m9161ListRowkE2Emc(null, strStringResource10, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue9, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1783177730, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt.DuringWorkScreen.17.2.16
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num4) {
                        invoke(rowScope, composer2, num4.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1783177730, i2, -1, "com.wangzan101.mika.settings.ui.DuringWorkScreen.<anonymous>.<anonymous>.<anonymous> (DuringWorkScreen.kt:129)");
                        }
                        ControlsKt.MikaSwitch(z10, function10, TestTagKt.testTag(Modifier.INSTANCE, "work-show-task-cost"), false, composer2, 384, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 6, 3072, 7676);
                ParallelSetting parallelSetting = this.$parallel;
                if (parallelSetting != null) {
                    DuringWorkScreenKt.ParallelRow(parallelSetting, this.$onParallelMax, composer, 0);
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(Function1 function1, MutableState mutableState, Integer num) {
            function1.invoke(num);
            DuringWorkScreenKt.DuringWorkScreen$lambda$34(mutableState, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5(MutableState mutableState) {
            DuringWorkScreenKt.DuringWorkScreen$lambda$34(mutableState, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7(Function1 function1, MutableState mutableState, Integer num) {
            function1.invoke(num);
            DuringWorkScreenKt.DuringWorkScreen$lambda$37(mutableState, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$9(MutableState mutableState) {
            DuringWorkScreenKt.DuringWorkScreen$lambda$37(mutableState, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$15$lambda$14(Function1 function1, MutableState mutableState, Long l) {
            function1.invoke(l);
            DuringWorkScreenKt.DuringWorkScreen$lambda$43(mutableState, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$17$lambda$16(MutableState mutableState) {
            DuringWorkScreenKt.DuringWorkScreen$lambda$43(mutableState, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$12, reason: invalid class name */
        /* JADX INFO: compiled from: DuringWorkScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass12 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ Function1<Boolean, Unit> $onSelfConfig;
            final /* synthetic */ boolean $selfConfig;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass12(Function1<? super Boolean, Unit> function1, boolean z) {
                this.$onSelfConfig = function1;
                this.$selfConfig = z;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(613412133, i, -1, "com.wangzan101.mika.settings.ui.DuringWorkScreen.<anonymous>.<anonymous> (DuringWorkScreen.kt:158)");
                }
                ImageVector spark = MikaIcons.INSTANCE.getSpark();
                String strStringResource = StringResources_androidKt.stringResource(R.string.settings_self_config, composer, 0);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.settings_self_config_sub, composer, 0);
                composer.startReplaceGroup(-1633490746);
                boolean zChanged = composer.changed(this.$onSelfConfig) | composer.changed(this.$selfConfig);
                final Function1<Boolean, Unit> function1 = this.$onSelfConfig;
                final boolean z = this.$selfConfig;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$12$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DuringWorkScreenKt.AnonymousClass17.AnonymousClass12.invoke$lambda$1$lambda$0(function1, z);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                final boolean z2 = this.$selfConfig;
                final Function1<Boolean, Unit> function2 = this.$onSelfConfig;
                RowsKt.m9161ListRowkE2Emc(spark, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, strStringResource2, ComposableLambdaKt.rememberComposableLambda(922816420, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt.DuringWorkScreen.17.12.2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(922816420, i2, -1, "com.wangzan101.mika.settings.ui.DuringWorkScreen.<anonymous>.<anonymous>.<anonymous> (DuringWorkScreen.kt:164)");
                        }
                        ControlsKt.MikaSwitch(z2, function2, TestTagKt.testTag(Modifier.INSTANCE, "work-self-config"), false, composer2, 384, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 3078, 3072, 3572);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(Function1 function1, boolean z) {
                function1.invoke(Boolean.valueOf(!z));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$13, reason: invalid class name */
        /* JADX INFO: compiled from: DuringWorkScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass13 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ Function1<Boolean, Unit> $onSelfOperate;
            final /* synthetic */ boolean $selfOperate;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass13(Function1<? super Boolean, Unit> function1, boolean z) {
                this.$onSelfOperate = function1;
                this.$selfOperate = z;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1649157060, i, -1, "com.wangzan101.mika.settings.ui.DuringWorkScreen.<anonymous>.<anonymous> (DuringWorkScreen.kt:169)");
                }
                ImageVector screens = MikaIcons.INSTANCE.getScreens();
                String strStringResource = StringResources_androidKt.stringResource(R.string.settings_self_operate, composer, 0);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.settings_self_operate_sub, composer, 0);
                composer.startReplaceGroup(-1633490746);
                boolean zChanged = composer.changed(this.$onSelfOperate) | composer.changed(this.$selfOperate);
                final Function1<Boolean, Unit> function1 = this.$onSelfOperate;
                final boolean z = this.$selfOperate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$13$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DuringWorkScreenKt.AnonymousClass17.AnonymousClass13.invoke$lambda$1$lambda$0(function1, z);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                final boolean z2 = this.$selfOperate;
                final Function1<Boolean, Unit> function2 = this.$onSelfOperate;
                RowsKt.m9161ListRowkE2Emc(screens, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, strStringResource2, ComposableLambdaKt.rememberComposableLambda(1958561347, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt.DuringWorkScreen.17.13.2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1958561347, i2, -1, "com.wangzan101.mika.settings.ui.DuringWorkScreen.<anonymous>.<anonymous>.<anonymous> (DuringWorkScreen.kt:175)");
                        }
                        ControlsKt.MikaSwitch(z2, function2, TestTagKt.testTag(Modifier.INSTANCE, "work-self-operate"), false, composer2, 384, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 3078, 3072, 3572);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(Function1 function1, boolean z) {
                function1.invoke(Boolean.valueOf(!z));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$14, reason: invalid class name */
        /* JADX INFO: compiled from: DuringWorkScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass14 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ Function1<Boolean, Unit> $onPipOperate;
            final /* synthetic */ boolean $pipOperate;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass14(Function1<? super Boolean, Unit> function1, boolean z) {
                this.$onPipOperate = function1;
                this.$pipOperate = z;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1610065309, i, -1, "com.wangzan101.mika.settings.ui.DuringWorkScreen.<anonymous>.<anonymous> (DuringWorkScreen.kt:180)");
                }
                ImageVector back = MikaIcons.INSTANCE.getBack();
                String strStringResource = StringResources_androidKt.stringResource(R.string.settings_pip_operate, composer, 0);
                composer.startReplaceGroup(-1633490746);
                boolean zChanged = composer.changed(this.$onPipOperate) | composer.changed(this.$pipOperate);
                final Function1<Boolean, Unit> function1 = this.$onPipOperate;
                final boolean z = this.$pipOperate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$14$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DuringWorkScreenKt.AnonymousClass17.AnonymousClass14.invoke$lambda$1$lambda$0(function1, z);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                final boolean z2 = this.$pipOperate;
                final Function1<Boolean, Unit> function2 = this.$onPipOperate;
                RowsKt.m9161ListRowkE2Emc(back, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1300661022, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt.DuringWorkScreen.17.14.2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1300661022, i2, -1, "com.wangzan101.mika.settings.ui.DuringWorkScreen.<anonymous>.<anonymous>.<anonymous> (DuringWorkScreen.kt:185)");
                        }
                        ControlsKt.MikaSwitch(z2, function2, TestTagKt.testTag(Modifier.INSTANCE, "work-pip-operate"), false, composer2, 384, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 3078, 3072, 7668);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(Function1 function1, boolean z) {
                function1.invoke(Boolean.valueOf(!z));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$15, reason: invalid class name */
        /* JADX INFO: compiled from: DuringWorkScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass15 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ boolean $externalSchedule;
            final /* synthetic */ Function1<Boolean, Unit> $onExternalSchedule;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass15(Function1<? super Boolean, Unit> function1, boolean z) {
                this.$onExternalSchedule = function1;
                this.$externalSchedule = z;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-574320382, i, -1, "com.wangzan101.mika.settings.ui.DuringWorkScreen.<anonymous>.<anonymous> (DuringWorkScreen.kt:190)");
                }
                ImageVector code = MikaIcons.INSTANCE.getCode();
                String strStringResource = StringResources_androidKt.stringResource(R.string.settings_external_schedule, composer, 0);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.settings_external_schedule_sub, composer, 0);
                composer.startReplaceGroup(-1633490746);
                boolean zChanged = composer.changed(this.$onExternalSchedule) | composer.changed(this.$externalSchedule);
                final Function1<Boolean, Unit> function1 = this.$onExternalSchedule;
                final boolean z = this.$externalSchedule;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$15$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DuringWorkScreenKt.AnonymousClass17.AnonymousClass15.invoke$lambda$1$lambda$0(function1, z);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                final boolean z2 = this.$externalSchedule;
                final Function1<Boolean, Unit> function2 = this.$onExternalSchedule;
                RowsKt.m9161ListRowkE2Emc(code, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, strStringResource2, ComposableLambdaKt.rememberComposableLambda(-264916095, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt.DuringWorkScreen.17.15.2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-264916095, i2, -1, "com.wangzan101.mika.settings.ui.DuringWorkScreen.<anonymous>.<anonymous>.<anonymous> (DuringWorkScreen.kt:196)");
                        }
                        ControlsKt.MikaSwitch(z2, function2, TestTagKt.testTag(Modifier.INSTANCE, "work-external-schedule"), false, composer2, 384, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 3078, 3072, 3572);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(Function1 function1, boolean z) {
                function1.invoke(Boolean.valueOf(!z));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$16, reason: invalid class name */
        /* JADX INFO: compiled from: DuringWorkScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass16 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ Function0<Unit> $onOpenAppPace;
            final /* synthetic */ Function1<OperatingPace, Unit> $onOperatingPace;
            final /* synthetic */ OperatingPace $operatingPace;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass16(Function0<Unit> function0, OperatingPace operatingPace, Function1<? super OperatingPace, Unit> function1) {
                this.$onOpenAppPace = function0;
                this.$operatingPace = operatingPace;
                this.$onOperatingPace = function1;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, OperatingPace operatingPace) {
                function1.invoke(operatingPace);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Composer composer2 = composer;
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(461424545, i, -1, "com.wangzan101.mika.settings.ui.DuringWorkScreen.<anonymous>.<anonymous> (DuringWorkScreen.kt:201)");
                }
                composer2.startReplaceGroup(1047357589);
                EnumEntries<OperatingPace> entries = OperatingPace.getEntries();
                OperatingPace operatingPace = this.$operatingPace;
                final Function1<OperatingPace, Unit> function1 = this.$onOperatingPace;
                int i2 = 0;
                int i3 = 0;
                for (OperatingPace operatingPace2 : entries) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final OperatingPace operatingPace3 = operatingPace2;
                    String strPaceLabel = DuringWorkScreenKt.paceLabel(operatingPace3, composer2, i2);
                    int i5 = operatingPace3 == operatingPace ? 1 : i2;
                    String strPaceDetail = DuringWorkScreenKt.paceDetail(operatingPace3, composer2, i2);
                    int i6 = i3 == 0 ? 1 : i2;
                    composer2.startReplaceGroup(-1633490746);
                    boolean zChanged = composer2.changed(function1) | composer2.changed(operatingPace3.ordinal());
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$16$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return DuringWorkScreenKt.AnonymousClass17.AnonymousClass16.invoke$lambda$2$lambda$1$lambda$0(function1, operatingPace3);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    RowsKt.RadioRow(strPaceLabel, i5, (Function0) objRememberedValue, null, i6, false, null, null, null, strPaceDetail, null, composer, 0, 0, 1512);
                    composer2 = composer2;
                    i3 = i4;
                    function1 = function1;
                    operatingPace = operatingPace;
                    i2 = 0;
                }
                Composer composer3 = composer2;
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.settings_pace_per_app, composer3, 0), null, false, 0L, null, null, null, 0L, this.$onOpenAppPace, null, 0, StringResources_androidKt.stringResource(R.string.settings_pace_per_app_sub, composer3, 0), null, composer, 6, 0, 11772);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX WARN: Failed to calculate best type for var: r46v0 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r46v0 ??, new type: androidx.compose.runtime.Composer
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to set immutable type for var: r46v0 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r46v0 ??, new type: androidx.compose.runtime.Composer
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 6 more
         */
        /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r46v0 androidx.compose.runtime.Composer, new type: androidx.compose.runtime.Composer
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
        	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
        	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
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
        public final void invoke(ColumnScope PageScaffold, Composer composer, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1627186864, i, -1, "com.wangzan101.mika.settings.ui.DuringWorkScreen.<anonymous> (DuringWorkScreen.kt:75)");
            }
            RowsKt.GroupLabel(AutonomyCopy.INSTANCE.getGROUP(), null, composer, 0, 2);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(341860573, true, new AnonymousClass1(this.$onAutonomous, this.$autonomous), composer, 54), composer, 48, 1);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-422332794, true, new AnonymousClass2(this.$onKeepScreenOn, this.$keepScreenOn, this.$pocketGuard, this.$onPocketGuard, this.$pocketCompletionLock, this.$onPocketCompletionLock, this.$onMuteTarget, this.$muteTarget, this.$stepLimit, this.$sandboxBudgetMinutes, this.$onSandboxBudgetMinutes, this.$attachmentMaxMb, this.$onAttachmentMaxMb, this.$workspaceMaxGb, this.$onWorkspaceMaxGb, this.$tokenBudget, this.$onShowTaskCost, this.$showTaskCost, this.$parallel, this.$context, this.$customLimit$delegate, this.$editingLimit$delegate, this.$editingTriggerLimit$delegate, this.$triggerRunMinutes, this.$customTokenBudget$delegate, this.$editingTokenBudget$delegate, this.$onParallelMax), composer, 54), composer, 48, 1);
            DeviceAccessSettings deviceAccessSettings = this.$deviceAccess;
            composer.startReplaceGroup(-358341598);
            if (deviceAccessSettings != null) {
                DeviceAccessSectionKt.DeviceAccessSection(deviceAccessSettings, true, composer, 48, 0);
                Unit unit = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(-358339460);
            if (DuringWorkScreenKt.DuringWorkScreen$lambda$33(this.$editingLimit$delegate)) {
                Integer num = this.$stepLimit;
                String strDuringWorkScreen$lambda$39 = DuringWorkScreenKt.DuringWorkScreen$lambda$39(this.$customLimit$delegate);
                composer.startReplaceGroup(5004770);
                final MutableState<String> mutableState = this.$customLimit$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DuringWorkScreenKt.AnonymousClass17.invoke$lambda$2$lambda$1(mutableState, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function1 function1 = (Function1) objRememberedValue;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1633490746);
                boolean zChanged = composer.changed(this.$onStepLimit);
                final Function1<Integer, Unit> function2 = this.$onStepLimit;
                final MutableState<Boolean> mutableState2 = this.$editingLimit$delegate;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DuringWorkScreenKt.AnonymousClass17.invoke$lambda$4$lambda$3(function2, mutableState2, (Integer) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                Function1 function3 = (Function1) objRememberedValue2;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                final MutableState<Boolean> mutableState3 = this.$editingLimit$delegate;
                Object objRememberedValue3 = composer.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DuringWorkScreenKt.AnonymousClass17.invoke$lambda$6$lambda$5(mutableState3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                composer.endReplaceGroup();
                DuringWorkScreenKt.StepLimitDialog(num, strDuringWorkScreen$lambda$39, function1, function3, (Function0) objRememberedValue3, composer, 24960);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(-358329638);
            if (DuringWorkScreenKt.DuringWorkScreen$lambda$36(this.$editingTriggerLimit$delegate)) {
                Integer num2 = this.$triggerRunMinutes;
                composer.startReplaceGroup(-1633490746);
                boolean zChanged2 = composer.changed(this.$onTriggerRunMinutes);
                final Function1<Integer, Unit> function4 = this.$onTriggerRunMinutes;
                final MutableState<Boolean> mutableState4 = this.$editingTriggerLimit$delegate;
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DuringWorkScreenKt.AnonymousClass17.invoke$lambda$8$lambda$7(function4, mutableState4, (Integer) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                Function1 function5 = (Function1) objRememberedValue4;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                final MutableState<Boolean> mutableState5 = this.$editingTriggerLimit$delegate;
                Object objRememberedValue5 = composer.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DuringWorkScreenKt.AnonymousClass17.invoke$lambda$10$lambda$9(mutableState5);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue5);
                }
                composer.endReplaceGroup();
                DuringWorkScreenKt.TriggerRunLimitDialog(num2, function5, (Function0) objRememberedValue5, composer, 384);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(-358321604);
            if (DuringWorkScreenKt.DuringWorkScreen$lambda$42(this.$editingTokenBudget$delegate)) {
                String strStringResource = StringResources_androidKt.stringResource(R.string.settings_task_token_budget, composer, 0);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.settings_task_token_budget_sub, composer, 0);
                Long l = this.$tokenBudget;
                String strDuringWorkScreen$lambda$45 = DuringWorkScreenKt.DuringWorkScreen$lambda$45(this.$customTokenBudget$delegate);
                composer.startReplaceGroup(r7);
                final MutableState<String> mutableState6 = this.$customTokenBudget$delegate;
                Object objRememberedValue6 = composer.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DuringWorkScreenKt.AnonymousClass17.invoke$lambda$13$lambda$12(mutableState6, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue6);
                }
                Function1 function6 = (Function1) objRememberedValue6;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1633490746);
                boolean zChanged3 = composer.changed(this.$onTokenBudget);
                final Function1<Long, Unit> function7 = this.$onTokenBudget;
                final MutableState<Boolean> mutableState7 = this.$editingTokenBudget$delegate;
                Object objRememberedValue7 = composer.rememberedValue();
                if (zChanged3 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DuringWorkScreenKt.AnonymousClass17.invoke$lambda$15$lambda$14(function7, mutableState7, (Long) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue7);
                }
                Function1 function8 = (Function1) objRememberedValue7;
                composer.endReplaceGroup();
                composer.startReplaceGroup(r7);
                final MutableState<Boolean> mutableState8 = this.$editingTokenBudget$delegate;
                Object objRememberedValue8 = composer.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$DuringWorkScreen$17$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DuringWorkScreenKt.AnonymousClass17.invoke$lambda$17$lambda$16(mutableState8);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue8);
                }
                composer.endReplaceGroup();
                i2 = 54;
                TokenBudgetDialogKt.TokenBudgetDialog(strStringResource, strStringResource2, l, strDuringWorkScreen$lambda$45, function6, function8, (Function0) objRememberedValue8, null, null, false, composer, 1597440, 896);
            } else {
                i2 = 54;
            }
            composer.endReplaceGroup();
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(613412133, true, new AnonymousClass12(this.$onSelfConfig, this.$selfConfig), composer, i2), composer, 48, 1);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1649157060, true, new AnonymousClass13(this.$onSelfOperate, this.$selfOperate), composer, i2), composer, 48, 1);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1610065309, true, new AnonymousClass14(this.$onPipOperate, this.$pipOperate), composer, i2), composer, 48, 1);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-574320382, true, new AnonymousClass15(this.$onExternalSchedule, this.$externalSchedule), composer, i2), composer, 48, 1);
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.settings_pace, composer, 0), null, composer, 0, 2);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(461424545, true, new AnonymousClass16(this.$onOpenAppPace, this.$operatingPace, this.$onOperatingPace), composer, i2), composer, 48, 1);
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.settings_pace_foot, composer, 0), null, 0L, composer, 0, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(MutableState mutableState, String it) throws IOException {
            Intrinsics.checkNotNullParameter(it, "it");
            String str = it;
            StringBuilder sb = new StringBuilder();
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            DuringWorkScreenKt.DuringWorkScreen$lambda$40(mutableState, StringsKt.take(sb.toString(), 3));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$12(MutableState mutableState, String it) throws IOException {
            Intrinsics.checkNotNullParameter(it, "it");
            String str = it;
            StringBuilder sb = new StringBuilder();
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            DuringWorkScreenKt.DuringWorkScreen$lambda$46(mutableState, StringsKt.take(sb.toString(), 9));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DuringWorkScreen$lambda$45(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TriggerRunLimitDialog(final Integer num, final Function1<? super Integer, Unit> function1, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1103695002);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(num) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1103695002, i2, -1, "com.wangzan101.mika.settings.ui.TriggerRunLimitDialog (DuringWorkScreen.kt:219)");
            }
            DialogKt.MikaDialog(function0, null, ComposableSingletons$DuringWorkScreenKt.INSTANCE.getLambda$615156047$app_release(), ComposableLambdaKt.rememberComposableLambda(796889296, true, new C16431(num, function1), composerStartRestartGroup, 54), ComposableSingletons$DuringWorkScreenKt.INSTANCE.getLambda$978622545$app_release(), ComposableLambdaKt.rememberComposableLambda(1160355794, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt.TriggerRunLimitDialog.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num2) {
                    invoke(composer2, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i3) {
                    if ((i3 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1160355794, i3, -1, "com.wangzan101.mika.settings.ui.TriggerRunLimitDialog.<anonymous> (DuringWorkScreen.kt:233)");
                    }
                    ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$DuringWorkScreenKt.INSTANCE.getLambda$556096719$app_release(), composer2, LZMA2Options.DICT_SIZE_MAX, 510);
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DuringWorkScreenKt.TriggerRunLimitDialog$lambda$48(num, function1, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$TriggerRunLimitDialog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DuringWorkScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C16431 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Integer $current;
        final /* synthetic */ Function1<Integer, Unit> $onPick;

        /* JADX WARN: Multi-variable type inference failed */
        C16431(Integer num, Function1<? super Integer, Unit> function1) {
            this.$current = num;
            this.$onPick = function1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$1$lambda$0(Function1 function1) {
            function1.invoke(null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2(Function1 function1, int i) {
            function1.invoke(Integer.valueOf(i));
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(796889296, i, -1, "com.wangzan101.mika.settings.ui.TriggerRunLimitDialog.<anonymous> (DuringWorkScreen.kt:224)");
            }
            Integer num = this.$current;
            final Function1<Integer, Unit> function1 = this.$onPick;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.settings_trigger_run_limit_sub, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(8), 7, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 48, 0, 131068);
            String strStringResource = StringResources_androidKt.stringResource(R.string.settings_step_limit_off, composer, 0);
            boolean z = num == null;
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(function1);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$TriggerRunLimitDialog$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DuringWorkScreenKt.C16431.invoke$lambda$5$lambda$1$lambda$0(function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            Function1<Integer, Unit> function2 = function1;
            RowsKt.RadioRow(strStringResource, z, (Function0) objRememberedValue, null, true, false, null, null, null, null, null, composer, CpioConstants.C_ISBLK, 0, 2024);
            composer.startReplaceGroup(-1914190004);
            Iterator<T> it = FeatureFlags.INSTANCE.getTRIGGER_RUN_MINUTES().iterator();
            while (it.hasNext()) {
                final int iIntValue = ((Number) it.next()).intValue();
                String strTrPlural = UiTextKt.trPlural(R.plurals.settings_trigger_run_minutes_n, iIntValue, new Object[0]);
                boolean z2 = num != null && num.intValue() == iIntValue;
                composer.startReplaceGroup(-1633490746);
                final Function1<Integer, Unit> function3 = function2;
                boolean zChanged2 = composer.changed(function3) | composer.changed(iIntValue);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$TriggerRunLimitDialog$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DuringWorkScreenKt.C16431.invoke$lambda$5$lambda$4$lambda$3$lambda$2(function3, iIntValue);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                RowsKt.RadioRow(strTrPlural, z2, (Function0) objRememberedValue2, null, false, false, null, null, null, null, null, composer, 0, 0, 2040);
                function2 = function3;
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void StepLimitDialog(final Integer num, final String str, final Function1<? super String, Unit> function1, final Function1<? super Integer, Unit> function2, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composer2;
        int iIntValue;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2055164617);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(num) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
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
                ComposerKt.traceEventStart(-2055164617, i3, -1, "com.wangzan101.mika.settings.ui.StepLimitDialog (DuringWorkScreen.kt:244)");
            }
            Integer intOrNull = StringsKt.toIntOrNull(str);
            Integer num2 = (intOrNull == null || 1 > (iIntValue = intOrNull.intValue()) || iIntValue >= 501) ? null : intOrNull;
            composer2 = composerStartRestartGroup;
            DialogKt.MikaDialog(function0, null, ComposableSingletons$DuringWorkScreenKt.INSTANCE.getLambda$253590446$app_release(), ComposableLambdaKt.rememberComposableLambda(422734221, true, new C16421(num, function2, str, num2, function1), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(591877996, true, new AnonymousClass2(num2, function2), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(761021771, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt.StepLimitDialog.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num3) {
                    invoke(composer3, num3.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i4) {
                    if ((i4 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(761021771, i4, -1, "com.wangzan101.mika.settings.ui.StepLimitDialog.<anonymous> (DuringWorkScreen.kt:272)");
                    }
                    ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$DuringWorkScreenKt.INSTANCE.m8459getLambda$1501333458$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, composer2, ((i3 >> 12) & 14) | 224640, 66);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DuringWorkScreenKt.StepLimitDialog$lambda$50(num, str, function1, function2, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$StepLimitDialog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DuringWorkScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C16421 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Integer $current;
        final /* synthetic */ String $custom;
        final /* synthetic */ Integer $customValue;
        final /* synthetic */ Function1<String, Unit> $onCustom;
        final /* synthetic */ Function1<Integer, Unit> $onPick;

        /* JADX WARN: Multi-variable type inference failed */
        C16421(Integer num, Function1<? super Integer, Unit> function1, String str, Integer num2, Function1<? super String, Unit> function2) {
            this.$current = num;
            this.$onPick = function1;
            this.$custom = str;
            this.$customValue = num2;
            this.$onCustom = function2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$1$lambda$0(Function1 function1) {
            function1.invoke(null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2(Function1 function1, int i) {
            function1.invoke(Integer.valueOf(i));
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(422734221, i, -1, "com.wangzan101.mika.settings.ui.StepLimitDialog.<anonymous> (DuringWorkScreen.kt:250)");
            }
            Integer num = this.$current;
            final Function1<Integer, Unit> function1 = this.$onPick;
            String str = this.$custom;
            Integer num2 = this.$customValue;
            Function1<String, Unit> function2 = this.$onCustom;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            float f = 8;
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.settings_step_limit_sub, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(f), 7, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 48, 0, 131068);
            String strStringResource = StringResources_androidKt.stringResource(R.string.settings_step_limit_off, composer, 0);
            boolean z = num == null;
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(function1);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$StepLimitDialog$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DuringWorkScreenKt.C16421.invoke$lambda$5$lambda$1$lambda$0(function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            Function1<Integer, Unit> function3 = function1;
            RowsKt.RadioRow(strStringResource, z, (Function0) objRememberedValue, null, true, false, null, null, null, null, null, composer, CpioConstants.C_ISBLK, 0, 2024);
            composer.startReplaceGroup(-949504661);
            Iterator it = DuringWorkScreenKt.STEP_LIMIT_PRESETS.iterator();
            while (it.hasNext()) {
                final int iIntValue = ((Number) it.next()).intValue();
                String strTrPlural = UiTextKt.trPlural(R.plurals.chat_steps_n, iIntValue, new Object[0]);
                boolean z2 = num != null && num.intValue() == iIntValue;
                composer.startReplaceGroup(-1633490746);
                final Function1<Integer, Unit> function4 = function3;
                boolean zChanged2 = composer.changed(function4) | composer.changed(iIntValue);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$StepLimitDialog$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DuringWorkScreenKt.C16421.invoke$lambda$5$lambda$4$lambda$3$lambda$2(function4, iIntValue);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                RowsKt.RadioRow(strTrPlural, z2, (Function0) objRememberedValue2, null, false, false, null, null, null, null, null, composer, 0, 0, 2040);
                function3 = function4;
            }
            composer.endReplaceGroup();
            String str2 = str;
            TextFieldsKt.MikaTextField(str, (Function1<? super String, Unit>) function2, PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$DuringWorkScreenKt.INSTANCE.getLambda$1499743629$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, str2.length() > 0 && num2 == null, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1573248, 12582912, 909240);
            composer.startReplaceGroup(-949487481);
            if (str2.length() > 0 && num2 == null) {
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.settings_step_limit_invalid, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 48, 0, 131068);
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

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$StepLimitDialog$2, reason: invalid class name */
    /* JADX INFO: compiled from: DuringWorkScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Integer $customValue;
        final /* synthetic */ Function1<Integer, Unit> $onPick;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Integer num, Function1<? super Integer, Unit> function1) {
            this.$customValue = num;
            this.$onPick = function1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Integer num, Function1 function1) {
            if (num != null) {
                function1.invoke(num);
            }
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(591877996, i, -1, "com.wangzan101.mika.settings.ui.StepLimitDialog.<anonymous> (DuringWorkScreen.kt:268)");
            }
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$customValue) | composer.changed(this.$onPick);
            final Integer num = this.$customValue;
            final Function1<Integer, Unit> function1 = this.$onPick;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$StepLimitDialog$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DuringWorkScreenKt.AnonymousClass2.invoke$lambda$1$lambda$0(num, function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            composer.endReplaceGroup();
            ButtonKt.TextButton(function0, null, this.$customValue != null, null, null, null, null, null, null, ComposableSingletons$DuringWorkScreenKt.INSTANCE.m8460getLambda$1670477233$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String paceLabel(OperatingPace operatingPace, Composer composer, int i) {
        int i2;
        composer.startReplaceGroup(380346422);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(380346422, i, -1, "com.wangzan101.mika.settings.ui.paceLabel (DuringWorkScreen.kt:277)");
        }
        int i3 = WhenMappings.$EnumSwitchMapping$0[operatingPace.ordinal()];
        if (i3 == 1) {
            i2 = R.string.settings_pace_fast;
        } else if (i3 == 2) {
            i2 = R.string.settings_pace_standard;
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = R.string.settings_pace_human;
        }
        String strStringResource = StringResources_androidKt.stringResource(i2, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String paceDetail(OperatingPace operatingPace, Composer composer, int i) {
        int i2;
        composer.startReplaceGroup(79797749);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(79797749, i, -1, "com.wangzan101.mika.settings.ui.paceDetail (DuringWorkScreen.kt:286)");
        }
        int i3 = WhenMappings.$EnumSwitchMapping$0[operatingPace.ordinal()];
        if (i3 == 1) {
            i2 = R.string.settings_pace_fast_detail;
        } else if (i3 == 2) {
            i2 = R.string.settings_pace_standard_detail;
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = R.string.settings_pace_human_detail;
        }
        String strStringResource = StringResources_androidKt.stringResource(i2, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ParallelRow(final ParallelSetting parallelSetting, final Function1<? super Integer, Unit> function1, Composer composer, final int i) {
        int i2;
        long ink3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1861732055);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(parallelSetting) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1861732055, i2, -1, "com.wangzan101.mika.settings.ui.ParallelRow (DuringWorkScreen.kt:296)");
            }
            boolean z = parallelSetting.getLimit().getReason() == null;
            ImageVector phone = MikaIcons.INSTANCE.getPhone();
            String strStringResource = StringResources_androidKt.stringResource(R.string.settings_parallel, composerStartRestartGroup, 0);
            String reason = parallelSetting.getLimit().getReason();
            composerStartRestartGroup.startReplaceGroup(-1876850473);
            String strStringResource2 = reason == null ? StringResources_androidKt.stringResource(R.string.settings_parallel_sub, composerStartRestartGroup, 0) : reason;
            composerStartRestartGroup.endReplaceGroup();
            if (z) {
                composerStartRestartGroup.startReplaceGroup(-1876846726);
                ink3 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1876845893);
                ink3 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3();
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1391969558, true, new AnonymousClass1(z, parallelSetting, function1), composerStartRestartGroup, 54);
            composer2 = composerStartRestartGroup;
            RowsKt.m9161ListRowkE2Emc(phone, strStringResource, null, false, ink3, null, null, null, 0L, null, null, 0, strStringResource2, composableLambdaRememberComposableLambda, composer2, 6, 3072, 4076);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DuringWorkScreenKt.ParallelRow$lambda$51(parallelSetting, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$ParallelRow$1, reason: invalid class name */
    /* JADX INFO: compiled from: DuringWorkScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<RowScope, Composer, Integer, Unit> {
        final /* synthetic */ Function1<Integer, Unit> $onMax;
        final /* synthetic */ ParallelSetting $p;
        final /* synthetic */ boolean $supported;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(boolean z, ParallelSetting parallelSetting, Function1<? super Integer, Unit> function1) {
            this.$supported = z;
            this.$p = parallelSetting;
            this.$onMax = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, ParallelSetting parallelSetting) {
            function1.invoke(Integer.valueOf(parallelSetting.getMax() - 1));
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ListRow, Composer composer, int i) {
            long ink3;
            long ink4;
            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1391969558, i, -1, "com.wangzan101.mika.settings.ui.ParallelRow.<anonymous> (DuringWorkScreen.kt:303)");
            }
            composer.startReplaceGroup(1947916622);
            if (!this.$supported) {
                RowsKt.RowValue(UiTextKt.trPlural(R.plurals.settings_count_tasks, 1, new Object[0]), null, composer, 0, 2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return;
            }
            composer.endReplaceGroup();
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean z = this.$p.getMax() > 1;
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$onMax) | composer.changed(this.$p);
            final Function1<Integer, Unit> function1 = this.$onMax;
            final ParallelSetting parallelSetting = this.$p;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$ParallelRow$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DuringWorkScreenKt.AnonymousClass1.invoke$lambda$1$lambda$0(function1, parallelSetting);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            float f = 10;
            float f2 = 4;
            Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(ClickableKt.m271clickableXHw0xAI$default(companion, z, null, null, (Function0) objRememberedValue, 6, null), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f2));
            TextStyle title = MikaType.INSTANCE.getTitle();
            if (this.$p.getMax() > 1) {
                composer.startReplaceGroup(1947927228);
                ink3 = MikaTheme.INSTANCE.getColors(composer, 6).getAccent();
            } else {
                composer.startReplaceGroup(1947928154);
                ink3 = MikaTheme.INSTANCE.getColors(composer, 6).getInk3();
            }
            composer.endReplaceGroup();
            TextKt.m2375Text4IGK_g("−", modifierM684paddingVpY3zN4, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, title, composer, 6, 1572864, 65528);
            RowsKt.RowValue(UiTextKt.trPlural(R.plurals.settings_count_tasks, this.$p.getMax(), new Object[0]), null, composer, 0, 2);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            boolean z2 = this.$p.getMax() < 3;
            composer.startReplaceGroup(-1633490746);
            boolean zChanged2 = composer.changed(this.$onMax) | composer.changed(this.$p);
            final Function1<Integer, Unit> function2 = this.$onMax;
            final ParallelSetting parallelSetting2 = this.$p;
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.DuringWorkScreenKt$ParallelRow$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DuringWorkScreenKt.AnonymousClass1.invoke$lambda$3$lambda$2(function2, parallelSetting2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            Modifier modifierM684paddingVpY3zN5 = PaddingKt.m684paddingVpY3zN4(ClickableKt.m271clickableXHw0xAI$default(companion2, z2, null, null, (Function0) objRememberedValue2, 6, null), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f2));
            TextStyle title2 = MikaType.INSTANCE.getTitle();
            if (this.$p.getMax() < 3) {
                composer.startReplaceGroup(1947937628);
                ink4 = MikaTheme.INSTANCE.getColors(composer, 6).getAccent();
            } else {
                composer.startReplaceGroup(1947938554);
                ink4 = MikaTheme.INSTANCE.getColors(composer, 6).getInk3();
            }
            composer.endReplaceGroup();
            TextKt.m2375Text4IGK_g("+", modifierM684paddingVpY3zN5, ink4, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, title2, composer, 6, 1572864, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(Function1 function1, ParallelSetting parallelSetting) {
            function1.invoke(Integer.valueOf(parallelSetting.getMax() + 1));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DuringWorkScreen$lambda$40(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DuringWorkScreen$lambda$46(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}
