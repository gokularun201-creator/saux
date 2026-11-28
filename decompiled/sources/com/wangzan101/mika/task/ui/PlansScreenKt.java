package com.wangzan101.mika.task.ui;

import android.content.Context;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.core.trigger.ConditionCheckKt;
import com.wangzan101.mika.core.trigger.ConditionNotify;
import com.wangzan101.mika.core.trigger.PlanDraft;
import com.wangzan101.mika.core.trigger.PlanEditorKt;
import com.wangzan101.mika.core.trigger.TriggerDefinition;
import com.wangzan101.mika.core.trigger.TriggerSnapshot;
import com.wangzan101.mika.core.trigger.TriggerSource;
import com.wangzan101.mika.core.trigger.TriggerWindow;
import com.wangzan101.mika.core.trigger.TriggerWindowState;
import com.wangzan101.mika.core.trigger.TriggersKt;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.task.ExactAlarmGuide;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.task.TriggerRuntime;
import com.wangzan101.mika.ui.components.ActionSheetKt;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.PagePartsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SheetAction;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TileTone;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.lang3.StringUtils;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: PlansScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\u001a7\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\t\u001a+\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u000f\u001aQ\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u001a\u001a\u0010\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002\u001a\u0010\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\"H\u0002\u001a\u0018\u0010#\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u0014H\u0002\u001a\u0010\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u0014H\u0002\"\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u008e\u0002²\u0006\f\u0010'\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002²\u0006\f\u0010(\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\f\u0010)\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\f\u0010*\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\f\u0010+\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\f\u0010,\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002²\u0006\f\u0010-\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020/X\u008a\u008e\u0002²\u0006\n\u00100\u001a\u00020\u0016X\u008a\u008e\u0002"}, d2 = {"PlansScreen", "", "context", "Landroid/content/Context;", "onBack", "Lkotlin/Function0;", "onOpenConversation", "Lkotlin/Function1;", "", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "PlanRunHistoryDialog", "snapshot", "Lcom/wangzan101/mika/core/trigger/TriggerSnapshot;", "planId", "onDismiss", "(Lcom/wangzan101/mika/core/trigger/TriggerSnapshot;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PlanRow", "plan", "Lcom/wangzan101/mika/core/trigger/TriggerDefinition;", "last", "Lcom/wangzan101/mika/core/trigger/TriggerWindow;", "first", "", "canToggle", "onClick", "onToggle", "(Lcom/wangzan101/mika/core/trigger/TriggerDefinition;Lcom/wangzan101/mika/core/trigger/TriggerWindow;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "PLAN_TIME", "Ljava/time/format/DateTimeFormatter;", "formatPlanTime", "ms", "", "planSourceLabel", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/core/trigger/TriggerSource;", "lastResult", "w", "windowLabel", "app_release", "creating", "editing", "copying", "deleting", "acting", "viewingHistory", "error", "segment", "", "exact"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PlansScreenKt {
    private static final DateTimeFormatter PLAN_TIME;

    /* JADX INFO: compiled from: PlansScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TriggerSource.values().length];
            try {
                iArr[TriggerSource.User.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TriggerSource.Model.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TriggerSource.External.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TriggerWindowState.values().length];
            try {
                iArr2[TriggerWindowState.Delivered.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[TriggerWindowState.Skipped.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[TriggerWindowState.Failed.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[TriggerWindowState.Unknown.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[TriggerWindowState.Claimed.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[TriggerWindowState.Dispatched.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[TriggerWindowState.ActionDispatched.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanRow$lambda$87(TriggerDefinition triggerDefinition, TriggerWindow triggerWindow, boolean z, boolean z2, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        PlanRow(triggerDefinition, triggerWindow, z, z2, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlanRunHistoryDialog$lambda$82(TriggerSnapshot triggerSnapshot, String str, Function0 function0, int i, Composer composer, int i2) {
        PlanRunHistoryDialog(triggerSnapshot, str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlansScreen$lambda$80(Context context, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        PlansScreen(context, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to calculate best type for var: r15v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v0 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v0 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v115 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v115 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v115 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v115 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v115 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v115 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v115 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v115 ??, new type: androidx.compose.runtime.Composer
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
    /* JADX WARN: Failed to calculate best type for var: r1v116 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v116 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v116 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v116 ??, new type: androidx.compose.runtime.Composer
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
    /* JADX WARN: Failed to calculate best type for var: r1v117 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v117 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v117 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v117 ??, new type: androidx.compose.runtime.Composer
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
    /* JADX WARN: Failed to calculate best type for var: r1v136 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v136 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v136 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v136 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v136 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v136 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v136 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v136 ??, new type: androidx.compose.runtime.Composer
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
    /* JADX WARN: Failed to calculate best type for var: r1v139 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v139 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v139 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v139 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v139 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v139 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v139 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v139 ??, new type: androidx.compose.runtime.Composer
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
    /* JADX WARN: Failed to calculate best type for var: r1v147 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v147 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v147 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v147 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v148 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v148 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v148 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v148 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r1v115, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r1v116 */
    /* JADX WARN: Type inference failed for: r1v117 */
    /* JADX WARN: Type inference failed for: r1v136, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r1v139 */
    /* JADX WARN: Type inference failed for: r1v147 */
    /* JADX WARN: Type inference failed for: r1v148 */
    /* JADX WARN: Type inference failed for: r1v149 */
    public static final void PlansScreen(final Context context, final Function0<Unit> onBack, final Function1<? super String, Unit> onOpenConversation, Composer composer, final int i) {
        char c;
        final Context context2;
        final MutableState mutableState;
        final MutableState mutableState2;
        final MutableState mutableState3;
        final MutableState mutableState4;
        final MutableState mutableState5;
        final MutableState mutableState6;
        MutableState mutableState7;
        MutableState mutableState8;
        final MutableState mutableState9;
        final MutableState mutableState10;
        final MutableState mutableState11;
        final MutableState mutableState12;
        ?? r1;
        ?? r2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onOpenConversation, "onOpenConversation");
        ?? StartRestartGroup = composer.startRestartGroup(-117873908);
        int i2 = (i & 6) == 0 ? (StartRestartGroup.changedInstance(context) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= StartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= StartRestartGroup.changedInstance(onOpenConversation) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) != 146 || !StartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-117873908, i3, -1, "com.wangzan101.mika.task.ui.PlansScreen (PlansScreen.kt:69)");
            }
            int i4 = i3 & 112;
            BackHandlerKt.BackHandler(false, onBack, StartRestartGroup, i4, 1);
            StartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = StartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(TriggerRuntime.INSTANCE.snapshot(context), null, 2, null);
                StartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState13 = (MutableState) objRememberedValue;
            StartRestartGroup.endReplaceGroup();
            StartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = StartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                StartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState14 = (MutableState) objRememberedValue2;
            StartRestartGroup.endReplaceGroup();
            StartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = StartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                StartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState15 = (MutableState) objRememberedValue3;
            StartRestartGroup.endReplaceGroup();
            StartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = StartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                StartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState16 = (MutableState) objRememberedValue4;
            StartRestartGroup.endReplaceGroup();
            StartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = StartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                StartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState17 = (MutableState) objRememberedValue5;
            StartRestartGroup.endReplaceGroup();
            StartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue6 = StartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                StartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            final MutableState mutableState18 = (MutableState) objRememberedValue6;
            StartRestartGroup.endReplaceGroup();
            StartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue7 = StartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                StartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            final MutableState mutableState19 = (MutableState) objRememberedValue7;
            StartRestartGroup.endReplaceGroup();
            StartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue8 = StartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                StartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            final MutableState mutableState20 = (MutableState) objRememberedValue8;
            StartRestartGroup.endReplaceGroup();
            Object[] objArr = new Object[0];
            StartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue9 = StartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PlansScreenKt.PlansScreen$lambda$25$lambda$24();
                    }
                };
                StartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            StartRestartGroup.endReplaceGroup();
            final MutableIntState mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue9, (Composer) StartRestartGroup, 3072, 6);
            StartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue10 = StartRestartGroup.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                c = 2;
                objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(TriggerRuntime.INSTANCE.canScheduleExactly(context)), null, 2, null);
                StartRestartGroup.updateRememberedValue(objRememberedValue10);
            } else {
                c = 2;
            }
            final MutableState mutableState21 = (MutableState) objRememberedValue10;
            StartRestartGroup.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            StartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance = StartRestartGroup.changedInstance(context);
            Object objRememberedValue11 = StartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue11 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PlansScreenKt.PlansScreen$lambda$33$lambda$32(context, mutableState21, (LifecycleResumePauseEffectScope) obj);
                    }
                };
                StartRestartGroup.updateRememberedValue(objRememberedValue11);
            }
            StartRestartGroup.endReplaceGroup();
            char c2 = c;
            LifecycleEffectKt.LifecycleResumeEffect(unit, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) objRememberedValue11, (Composer) StartRestartGroup, 6, 2);
            List listSortedWith = CollectionsKt.sortedWith(PlansScreen$lambda$1(mutableState13).getTriggers(), new Comparator() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$PlansScreen$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Long.valueOf(((TriggerDefinition) t).getNextAtMs()), Long.valueOf(((TriggerDefinition) t2).getNextAtMs()));
                }
            });
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listSortedWith) {
                if (((TriggerDefinition) obj).getEnabled()) {
                    arrayList.add(obj);
                } else {
                    arrayList2.add(obj);
                }
            }
            Pair pair = new Pair(arrayList, arrayList2);
            List list = (List) pair.component1();
            List list2 = (List) pair.component2();
            PagePartsKt.SubPage(UiTextKt.tr(R.string.drawer_plans, new Object[0]), onBack, null, ComposableLambdaKt.rememberComposableLambda(1001373363, true, new AnonymousClass4(context, mutableState14), StartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-330207652, true, new AnonymousClass5(list, list2, mutableIntState, PlansScreen$lambda$26(mutableIntState) == 0 ? list : list2, mutableState21, context, mutableState13, mutableState20, mutableState18), StartRestartGroup, 54), StartRestartGroup, i4 | 27648, 4);
            final TriggerDefinition triggerDefinitionPlansScreen$lambda$16 = PlansScreen$lambda$16(mutableState18);
            StartRestartGroup.startReplaceGroup(-1607569080);
            if (triggerDefinitionPlansScreen$lambda$16 == null) {
                context2 = context;
                mutableState4 = mutableState16;
                mutableState = mutableState20;
                mutableState2 = mutableState13;
                mutableState5 = mutableState17;
                mutableState3 = mutableState15;
            } else {
                String reminderText = triggerDefinitionPlansScreen$lambda$16.getReminderText();
                if (reminderText == null) {
                    reminderText = triggerDefinitionPlansScreen$lambda$16.getGoal();
                }
                String str = reminderText;
                SheetAction[] sheetActionArr = new SheetAction[6];
                String strTr = UiTextKt.tr(R.string.plans_open_chat, new Object[0]);
                StartRestartGroup.startReplaceGroup(-1633490746);
                boolean zChangedInstance2 = ((i3 & 896) == 256) | StartRestartGroup.changedInstance(triggerDefinitionPlansScreen$lambda$16);
                Object objRememberedValue12 = StartRestartGroup.rememberedValue();
                if (zChangedInstance2 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlansScreenKt.PlansScreen$lambda$54$lambda$40$lambda$39(onOpenConversation, triggerDefinitionPlansScreen$lambda$16);
                        }
                    };
                    StartRestartGroup.updateRememberedValue(objRememberedValue12);
                }
                StartRestartGroup.endReplaceGroup();
                sheetActionArr[0] = new SheetAction(strTr, null, false, (Function0) objRememberedValue12, 6, null);
                String strTr2 = UiTextKt.tr(R.string.plans_run_history, new Object[0]);
                StartRestartGroup.startReplaceGroup(-1224400529);
                context2 = context;
                boolean zChangedInstance3 = StartRestartGroup.changedInstance(context2) | StartRestartGroup.changedInstance(triggerDefinitionPlansScreen$lambda$16);
                Object objRememberedValue13 = StartRestartGroup.rememberedValue();
                if (zChangedInstance3 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    Function0 function0 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlansScreenKt.PlansScreen$lambda$54$lambda$42$lambda$41(triggerDefinitionPlansScreen$lambda$16, context, mutableState13, mutableState20, mutableState19);
                        }
                    };
                    StartRestartGroup.updateRememberedValue(function0);
                    objRememberedValue13 = function0;
                }
                StartRestartGroup.endReplaceGroup();
                sheetActionArr[1] = new SheetAction(strTr2, null, false, (Function0) objRememberedValue13, 6, null);
                String strTr3 = UiTextKt.tr(R.string.plans_run_now, new Object[r4]);
                StartRestartGroup.startReplaceGroup(-1224400529);
                boolean zChangedInstance4 = StartRestartGroup.changedInstance(context2) | StartRestartGroup.changedInstance(triggerDefinitionPlansScreen$lambda$16);
                Object objRememberedValue14 = StartRestartGroup.rememberedValue();
                if (zChangedInstance4 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState20;
                    mutableState2 = mutableState13;
                    objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlansScreenKt.PlansScreen$lambda$54$lambda$45$lambda$44(context2, triggerDefinitionPlansScreen$lambda$16, mutableState2, mutableState);
                        }
                    };
                    StartRestartGroup.updateRememberedValue(objRememberedValue14);
                } else {
                    mutableState = mutableState20;
                    mutableState2 = mutableState13;
                }
                StartRestartGroup.endReplaceGroup();
                sheetActionArr[c2] = new SheetAction(strTr3, null, false, (Function0) objRememberedValue14, 6, null);
                String strTr4 = UiTextKt.tr(R.string.plans_edit_time, new Object[r4]);
                StartRestartGroup.startReplaceGroup(r3);
                boolean zChangedInstance5 = StartRestartGroup.changedInstance(triggerDefinitionPlansScreen$lambda$16);
                Object objRememberedValue15 = StartRestartGroup.rememberedValue();
                if (zChangedInstance5 || objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                    mutableState3 = mutableState15;
                    objRememberedValue15 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlansScreenKt.PlansScreen$lambda$54$lambda$47$lambda$46(triggerDefinitionPlansScreen$lambda$16, mutableState3);
                        }
                    };
                    StartRestartGroup.updateRememberedValue(objRememberedValue15);
                } else {
                    mutableState3 = mutableState15;
                }
                StartRestartGroup.endReplaceGroup();
                sheetActionArr[3] = new SheetAction(strTr4, null, false, (Function0) objRememberedValue15, 6, null);
                String strTr5 = UiTextKt.tr(R.string.plans_copy, new Object[r4]);
                StartRestartGroup.startReplaceGroup(r3);
                boolean zChangedInstance6 = StartRestartGroup.changedInstance(triggerDefinitionPlansScreen$lambda$16);
                Object objRememberedValue16 = StartRestartGroup.rememberedValue();
                if (zChangedInstance6 || objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                    mutableState4 = mutableState16;
                    objRememberedValue16 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlansScreenKt.PlansScreen$lambda$54$lambda$49$lambda$48(triggerDefinitionPlansScreen$lambda$16, mutableState4);
                        }
                    };
                    StartRestartGroup.updateRememberedValue(objRememberedValue16);
                } else {
                    mutableState4 = mutableState16;
                }
                StartRestartGroup.endReplaceGroup();
                sheetActionArr[4] = new SheetAction(strTr5, null, false, (Function0) objRememberedValue16, 6, null);
                String strTr6 = UiTextKt.tr(R.string.confirm_delete, new Object[0]);
                StartRestartGroup.startReplaceGroup(-1633490746);
                boolean zChangedInstance7 = StartRestartGroup.changedInstance(triggerDefinitionPlansScreen$lambda$16);
                Object objRememberedValue17 = StartRestartGroup.rememberedValue();
                if (zChangedInstance7 || objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                    mutableState5 = mutableState17;
                    objRememberedValue17 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlansScreenKt.PlansScreen$lambda$54$lambda$51$lambda$50(triggerDefinitionPlansScreen$lambda$16, mutableState5);
                        }
                    };
                    StartRestartGroup.updateRememberedValue(objRememberedValue17);
                } else {
                    mutableState5 = mutableState17;
                }
                StartRestartGroup.endReplaceGroup();
                sheetActionArr[5] = new SheetAction(strTr6, null, true, (Function0) objRememberedValue17, 2, null);
                List listListOf = CollectionsKt.listOf((Object[]) sheetActionArr);
                StartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue18 = StartRestartGroup.rememberedValue();
                if (objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue18 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlansScreenKt.PlansScreen$lambda$54$lambda$53$lambda$52(mutableState18);
                        }
                    };
                    StartRestartGroup.updateRememberedValue(objRememberedValue18);
                }
                StartRestartGroup.endReplaceGroup();
                ActionSheetKt.ActionSheet(str, listListOf, (Function0) objRememberedValue18, StartRestartGroup, 384);
                Unit unit2 = Unit.INSTANCE;
                Unit unit3 = Unit.INSTANCE;
            }
            StartRestartGroup.endReplaceGroup();
            String strPlansScreen$lambda$19 = PlansScreen$lambda$19(mutableState19);
            StartRestartGroup.startReplaceGroup(-1607544593);
            if (strPlansScreen$lambda$19 != null) {
                TriggerSnapshot triggerSnapshotPlansScreen$lambda$1 = PlansScreen$lambda$1(mutableState2);
                StartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue19 = StartRestartGroup.rememberedValue();
                if (objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue19 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlansScreenKt.PlansScreen$lambda$57$lambda$56$lambda$55(mutableState19);
                        }
                    };
                    StartRestartGroup.updateRememberedValue(objRememberedValue19);
                }
                StartRestartGroup.endReplaceGroup();
                PlanRunHistoryDialog(triggerSnapshotPlansScreen$lambda$1, strPlansScreen$lambda$19, (Function0) objRememberedValue19, StartRestartGroup, 384);
                Unit unit4 = Unit.INSTANCE;
                Unit unit5 = Unit.INSTANCE;
            }
            StartRestartGroup.endReplaceGroup();
            String strPlansScreen$lambda$4 = PlansScreen$lambda$4(mutableState14);
            StartRestartGroup.startReplaceGroup(-1607540713);
            if (strPlansScreen$lambda$4 == null) {
                mutableState7 = mutableState4;
                mutableState8 = mutableState3;
            } else {
                StartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue20 = StartRestartGroup.rememberedValue();
                if (objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                    mutableState6 = mutableState14;
                    objRememberedValue20 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlansScreenKt.PlansScreen$lambda$63$lambda$59$lambda$58(mutableState6);
                        }
                    };
                    StartRestartGroup.updateRememberedValue(objRememberedValue20);
                } else {
                    mutableState6 = mutableState14;
                }
                Function0 function1 = (Function0) objRememberedValue20;
                StartRestartGroup.endReplaceGroup();
                StartRestartGroup.startReplaceGroup(-1224400529);
                boolean zChangedInstance8 = StartRestartGroup.changedInstance(context2);
                Object objRememberedValue21 = StartRestartGroup.rememberedValue();
                if (zChangedInstance8 || objRememberedValue21 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue21 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return PlansScreenKt.PlansScreen$lambda$63$lambda$62$lambda$61(context2, mutableState2, mutableState, mutableState6, (TriggerDefinition) obj2);
                        }
                    };
                    StartRestartGroup.updateRememberedValue(objRememberedValue21);
                }
                StartRestartGroup.endReplaceGroup();
                mutableState7 = mutableState4;
                mutableState8 = mutableState3;
                PlanEditorDialogKt.PlanEditorDialog(null, strPlansScreen$lambda$4, function1, (Function1) objRememberedValue21, null, StartRestartGroup, 390, 16);
                Unit unit6 = Unit.INSTANCE;
                Unit unit7 = Unit.INSTANCE;
            }
            StartRestartGroup.endReplaceGroup();
            TriggerDefinition triggerDefinitionPlansScreen$lambda$10 = PlansScreen$lambda$10(mutableState7);
            StartRestartGroup.startReplaceGroup(-1607530444);
            if (triggerDefinitionPlansScreen$lambda$10 == null) {
                mutableState10 = mutableState;
            } else {
                String id = triggerDefinitionPlansScreen$lambda$10.getId();
                StartRestartGroup.startReplaceGroup(5004770);
                boolean zChanged = StartRestartGroup.changed(id);
                Object objRememberedValue22 = StartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue22 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue22 = PlanEditorKt.toCopyPlanDraft(triggerDefinitionPlansScreen$lambda$10, System.currentTimeMillis());
                    StartRestartGroup.updateRememberedValue(objRememberedValue22);
                }
                PlanDraft planDraft = (PlanDraft) objRememberedValue22;
                StartRestartGroup.endReplaceGroup();
                String threadId = triggerDefinitionPlansScreen$lambda$10.getThreadId();
                StartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue23 = StartRestartGroup.rememberedValue();
                if (objRememberedValue23 == Composer.INSTANCE.getEmpty()) {
                    mutableState9 = mutableState7;
                    objRememberedValue23 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlansScreenKt.PlansScreen$lambda$70$lambda$66$lambda$65(mutableState9);
                        }
                    };
                    StartRestartGroup.updateRememberedValue(objRememberedValue23);
                } else {
                    mutableState9 = mutableState7;
                }
                Function0 function2 = (Function0) objRememberedValue23;
                StartRestartGroup.endReplaceGroup();
                StartRestartGroup.startReplaceGroup(-1224400529);
                boolean zChangedInstance9 = StartRestartGroup.changedInstance(context2) | StartRestartGroup.changed(mutableIntState);
                Object objRememberedValue24 = StartRestartGroup.rememberedValue();
                if (zChangedInstance9 || objRememberedValue24 == Composer.INSTANCE.getEmpty()) {
                    mutableState10 = mutableState;
                    final MutableState mutableState22 = mutableState2;
                    Function1 function3 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return PlansScreenKt.PlansScreen$lambda$70$lambda$69$lambda$68(context, mutableState22, mutableState10, mutableIntState, mutableState9, (TriggerDefinition) obj2);
                        }
                    };
                    StartRestartGroup.updateRememberedValue(function3);
                    objRememberedValue24 = function3;
                } else {
                    mutableState10 = mutableState;
                }
                StartRestartGroup.endReplaceGroup();
                PlanEditorDialogKt.PlanEditorDialog(null, threadId, function2, (Function1) objRememberedValue24, planDraft, StartRestartGroup, 390, 0);
                Unit unit8 = Unit.INSTANCE;
                Unit unit9 = Unit.INSTANCE;
            }
            StartRestartGroup.endReplaceGroup();
            TriggerDefinition triggerDefinitionPlansScreen$lambda$7 = PlansScreen$lambda$7(mutableState8);
            StartRestartGroup.startReplaceGroup(-1607513516);
            if (triggerDefinitionPlansScreen$lambda$7 == null) {
                mutableState12 = mutableState10;
            } else {
                String threadId2 = triggerDefinitionPlansScreen$lambda$7.getThreadId();
                StartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue25 = StartRestartGroup.rememberedValue();
                if (objRememberedValue25 == Composer.INSTANCE.getEmpty()) {
                    mutableState11 = mutableState8;
                    objRememberedValue25 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda23
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlansScreenKt.PlansScreen$lambda$76$lambda$72$lambda$71(mutableState11);
                        }
                    };
                    StartRestartGroup.updateRememberedValue(objRememberedValue25);
                } else {
                    mutableState11 = mutableState8;
                }
                Function0 function4 = (Function0) objRememberedValue25;
                StartRestartGroup.endReplaceGroup();
                StartRestartGroup.startReplaceGroup(-1224400529);
                boolean zChangedInstance10 = StartRestartGroup.changedInstance(context2);
                Object objRememberedValue26 = StartRestartGroup.rememberedValue();
                if (zChangedInstance10 || objRememberedValue26 == Composer.INSTANCE.getEmpty()) {
                    mutableState12 = mutableState10;
                    objRememberedValue26 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return PlansScreenKt.PlansScreen$lambda$76$lambda$75$lambda$74(context2, mutableState2, mutableState12, mutableState11, (TriggerDefinition) obj2);
                        }
                    };
                    StartRestartGroup.updateRememberedValue(objRememberedValue26);
                } else {
                    mutableState12 = mutableState10;
                }
                StartRestartGroup.endReplaceGroup();
                PlanEditorDialogKt.PlanEditorDialog(triggerDefinitionPlansScreen$lambda$7, threadId2, function4, (Function1) objRememberedValue26, null, StartRestartGroup, 384, 16);
                Unit unit10 = Unit.INSTANCE;
                Unit unit11 = Unit.INSTANCE;
            }
            StartRestartGroup.endReplaceGroup();
            final TriggerDefinition triggerDefinitionPlansScreen$lambda$13 = PlansScreen$lambda$13(mutableState5);
            if (triggerDefinitionPlansScreen$lambda$13 == null) {
                r1 = StartRestartGroup;
            } else {
                StartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue27 = StartRestartGroup.rememberedValue();
                if (objRememberedValue27 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue27 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlansScreenKt.PlansScreen$lambda$79$lambda$78$lambda$77(mutableState5);
                        }
                    };
                    StartRestartGroup.updateRememberedValue(objRememberedValue27);
                }
                StartRestartGroup.endReplaceGroup();
                ?? r3 = StartRestartGroup;
                DialogKt.MikaDialog((Function0) objRememberedValue27, null, ComposableSingletons$PlansScreenKt.INSTANCE.getLambda$891627874$app_release(), ComposableLambdaKt.rememberComposableLambda(1653509185, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$PlansScreen$11$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i5) {
                        if ((i5 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1653509185, i5, -1, "com.wangzan101.mika.task.ui.PlansScreen.<anonymous>.<anonymous> (PlansScreen.kt:193)");
                        }
                        TextKt.m2375Text4IGK_g(triggerDefinitionPlansScreen$lambda$13.getGoal(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, StartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1879576800, true, new PlansScreenKt$PlansScreen$11$3(context, triggerDefinitionPlansScreen$lambda$13, mutableState2, mutableState12, mutableState5), StartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1117695489, true, new PlansScreenKt$PlansScreen$11$4(mutableState5), StartRestartGroup, 54), null, r3, 224646, 66);
                Unit unit12 = Unit.INSTANCE;
                Unit unit13 = Unit.INSTANCE;
                r1 = r3;
            }
            r2 = r1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                r2 = r1;
            }
        } else {
            StartRestartGroup.skipToGroupEnd();
            context2 = context;
            r2 = StartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = r2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return PlansScreenKt.PlansScreen$lambda$80(context2, onBack, onOpenConversation, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TriggerSnapshot PlansScreen$lambda$1(MutableState<TriggerSnapshot> mutableState) {
        return mutableState.getValue();
    }

    private static final String PlansScreen$lambda$4(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final TriggerDefinition PlansScreen$lambda$7(MutableState<TriggerDefinition> mutableState) {
        return mutableState.getValue();
    }

    private static final TriggerDefinition PlansScreen$lambda$10(MutableState<TriggerDefinition> mutableState) {
        return mutableState.getValue();
    }

    private static final TriggerDefinition PlansScreen$lambda$13(MutableState<TriggerDefinition> mutableState) {
        return mutableState.getValue();
    }

    private static final TriggerDefinition PlansScreen$lambda$16(MutableState<TriggerDefinition> mutableState) {
        return mutableState.getValue();
    }

    private static final String PlansScreen$lambda$19(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PlansScreen$lambda$22(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableIntState PlansScreen$lambda$25$lambda$24() {
        return SnapshotIntStateKt.mutableIntStateOf(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int PlansScreen$lambda$26(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PlansScreen$lambda$29(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void PlansScreen$lambda$30(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecyclePauseOrDisposeEffectResult PlansScreen$lambda$33$lambda$32(Context context, MutableState mutableState, final LifecycleResumePauseEffectScope LifecycleResumeEffect) {
        Intrinsics.checkNotNullParameter(LifecycleResumeEffect, "$this$LifecycleResumeEffect");
        PlansScreen$lambda$30(mutableState, TriggerRuntime.INSTANCE.canScheduleExactly(context));
        return new LifecyclePauseOrDisposeEffectResult() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$PlansScreen$lambda$33$lambda$32$$inlined$onPauseOrDispose$1
            @Override // androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult
            public void runPauseOrOnDisposeEffect() {
                LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope = LifecycleResumeEffect;
            }
        };
    }

    private static final void PlansScreen$refresh(Context context, MutableState<TriggerSnapshot> mutableState) {
        mutableState.setValue(TriggerRuntime.INSTANCE.snapshot(context));
    }

    static /* synthetic */ boolean PlansScreen$act$default(Context context, MutableState mutableState, MutableState mutableState2, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            function0 = new Function0() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        return PlansScreen$act(context, mutableState, mutableState2, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PlansScreen$act(Context context, MutableState<TriggerSnapshot> mutableState, MutableState<String> mutableState2, Function0<Unit> function0) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            function0.invoke();
            PlansScreen$refresh(context, mutableState);
            mutableState2.setValue(null);
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            String message = thM9752exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = UiTextKt.tr(R.string.op_failed, new Object[0]);
            }
            mutableState2.setValue(message);
        }
        return Result.m9756isSuccessimpl(objM9749constructorimpl);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.PlansScreenKt$PlansScreen$4, reason: invalid class name */
    /* JADX INFO: compiled from: PlansScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function3<RowScope, Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<String> $creating$delegate;

        AnonymousClass4(Context context, MutableState<String> mutableState) {
            this.$context = context;
            this.$creating$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope SubPage, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(SubPage, "$this$SubPage");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1001373363, i, -1, "com.wangzan101.mika.task.ui.PlansScreen.<anonymous> (PlansScreen.kt:98)");
            }
            ImageVector plus = MikaIcons.INSTANCE.getPlus();
            String strTr = UiTextKt.tr(R.string.plans_add, new Object[0]);
            composer.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composer.changedInstance(this.$context);
            final Context context = this.$context;
            final MutableState<String> mutableState = this.$creating$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$PlansScreen$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PlansScreenKt.AnonymousClass4.invoke$lambda$1$lambda$0(context, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ControlsKt.BarIconButton(plus, strTr, (Function0) objRememberedValue, false, false, false, composer, 6, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Context context, MutableState mutableState) {
            PlansScreenKt.PlansScreen$lambda$5(mutableState, ConversationStore.INSTANCE.shared(context).newConversation());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.PlansScreenKt$PlansScreen$5, reason: invalid class name */
    /* JADX INFO: compiled from: PlansScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<TriggerDefinition> $acting$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<String> $error$delegate;
        final /* synthetic */ MutableState<Boolean> $exact$delegate;
        final /* synthetic */ List<TriggerDefinition> $running;
        final /* synthetic */ MutableIntState $segment$delegate;
        final /* synthetic */ List<TriggerDefinition> $shown;
        final /* synthetic */ MutableState<TriggerSnapshot> $snapshot$delegate;
        final /* synthetic */ List<TriggerDefinition> $stopped;

        AnonymousClass5(List<TriggerDefinition> list, List<TriggerDefinition> list2, MutableIntState mutableIntState, List<TriggerDefinition> list3, MutableState<Boolean> mutableState, Context context, MutableState<TriggerSnapshot> mutableState2, MutableState<String> mutableState3, MutableState<TriggerDefinition> mutableState4) {
            this.$running = list;
            this.$stopped = list2;
            this.$segment$delegate = mutableIntState;
            this.$shown = list3;
            this.$exact$delegate = mutableState;
            this.$context = context;
            this.$snapshot$delegate = mutableState2;
            this.$error$delegate = mutableState3;
            this.$acting$delegate = mutableState4;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.PlansScreenKt$PlansScreen$5$1, reason: invalid class name */
        /* JADX INFO: compiled from: PlansScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass1 implements Function3<RowScope, Composer, Integer, Unit> {
            final /* synthetic */ Context $context;
            final /* synthetic */ MutableState<String> $error$delegate;
            final /* synthetic */ MutableState<TriggerSnapshot> $snapshot$delegate;

            AnonymousClass1(Context context, MutableState<TriggerSnapshot> mutableState, MutableState<String> mutableState2) {
                this.$context = context;
                this.$snapshot$delegate = mutableState;
                this.$error$delegate = mutableState2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1(final Context context, MutableState mutableState, MutableState mutableState2) {
                PlansScreenKt.PlansScreen$act(context, mutableState, mutableState2, new Function0() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$PlansScreen$5$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PlansScreenKt.AnonymousClass5.AnonymousClass1.invoke$lambda$2$lambda$1$lambda$0(context);
                    }
                });
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(Context context) {
                context.startActivity(TriggerRuntime.INSTANCE.exactAlarmSettings(context));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                invoke(rowScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(RowScope StateCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(StateCard, "$this$StateCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1464678272, i, -1, "com.wangzan101.mika.task.ui.PlansScreen.<anonymous>.<anonymous> (PlansScreen.kt:107)");
                }
                String strTr = UiTextKt.tr(R.string.turn_on_go, new Object[0]);
                composer.startReplaceGroup(-1746271574);
                boolean zChangedInstance = composer.changedInstance(this.$context);
                final Context context = this.$context;
                final MutableState<TriggerSnapshot> mutableState = this.$snapshot$delegate;
                final MutableState<String> mutableState2 = this.$error$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$PlansScreen$5$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlansScreenKt.AnonymousClass5.AnonymousClass1.invoke$lambda$2$lambda$1(context, mutableState, mutableState2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                ControlsKt.MikaButton(strTr, (Function0) objRememberedValue, null, ButtonKind.Primary, ButtonSize.Small, false, composer, 27648, 36);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableIntState mutableIntState, int i) {
            PlansScreenKt.PlansScreen$lambda$27(mutableIntState, i);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.PlansScreenKt$PlansScreen$5$4, reason: invalid class name */
        /* JADX INFO: compiled from: PlansScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<TriggerDefinition> $acting$delegate;
            final /* synthetic */ Context $context;
            final /* synthetic */ MutableState<String> $error$delegate;
            final /* synthetic */ List<TriggerDefinition> $shown;
            final /* synthetic */ MutableState<TriggerSnapshot> $snapshot$delegate;

            AnonymousClass4(List<TriggerDefinition> list, Context context, MutableState<TriggerSnapshot> mutableState, MutableState<TriggerDefinition> mutableState2, MutableState<String> mutableState3) {
                this.$shown = list;
                this.$context = context;
                this.$snapshot$delegate = mutableState;
                this.$acting$delegate = mutableState2;
                this.$error$delegate = mutableState3;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$7$lambda$3$lambda$2(TriggerDefinition triggerDefinition, MutableState mutableState) {
                PlansScreenKt.PlansScreen$lambda$17(mutableState, triggerDefinition);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$7$lambda$6$lambda$5(final Context context, final TriggerDefinition triggerDefinition, MutableState mutableState, MutableState mutableState2, final boolean z) {
                PlansScreenKt.PlansScreen$act(context, mutableState, mutableState2, new Function0() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$PlansScreen$5$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PlansScreenKt.AnonymousClass5.AnonymousClass4.invoke$lambda$7$lambda$6$lambda$5$lambda$4(context, triggerDefinition, z);
                    }
                });
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$7$lambda$6$lambda$5$lambda$4(Context context, TriggerDefinition triggerDefinition, boolean z) {
                TriggerRuntime.INSTANCE.setEnabled(context, triggerDefinition.getId(), z);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Object obj;
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-92556918, i, -1, "com.wangzan101.mika.task.ui.PlansScreen.<anonymous>.<anonymous> (PlansScreen.kt:123)");
                }
                List<TriggerDefinition> list = this.$shown;
                final Context context = this.$context;
                final MutableState<TriggerSnapshot> mutableState = this.$snapshot$delegate;
                final MutableState<TriggerDefinition> mutableState2 = this.$acting$delegate;
                final MutableState<String> mutableState3 = this.$error$delegate;
                int i2 = 0;
                for (Object obj2 : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final TriggerDefinition triggerDefinition = (TriggerDefinition) obj2;
                    List<TriggerWindow> windows = PlansScreenKt.PlansScreen$lambda$1(mutableState).getWindows();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : windows) {
                        if (Intrinsics.areEqual(((TriggerWindow) obj3).getTriggerId(), triggerDefinition.getId())) {
                            arrayList.add(obj3);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (it.hasNext()) {
                            long dueAtMs = ((TriggerWindow) next).getDueAtMs();
                            do {
                                Object next2 = it.next();
                                long dueAtMs2 = ((TriggerWindow) next2).getDueAtMs();
                                if (dueAtMs < dueAtMs2) {
                                    next = next2;
                                    dueAtMs = dueAtMs2;
                                }
                            } while (it.hasNext());
                        }
                        obj = next;
                    } else {
                        obj = null;
                    }
                    TriggerWindow triggerWindow = (TriggerWindow) obj;
                    boolean z = i2 == 0;
                    boolean zCanToggle = TriggersKt.canToggle(triggerDefinition, PlansScreenKt.PlansScreen$lambda$1(mutableState).getWindows());
                    composer.startReplaceGroup(-1633490746);
                    boolean zChangedInstance = composer.changedInstance(triggerDefinition);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$PlansScreen$5$4$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PlansScreenKt.AnonymousClass5.AnonymousClass4.invoke$lambda$7$lambda$3$lambda$2(triggerDefinition, mutableState2);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    Function0 function0 = (Function0) objRememberedValue;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(-1224400529);
                    boolean zChangedInstance2 = composer.changedInstance(context) | composer.changedInstance(triggerDefinition);
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$PlansScreen$5$4$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                return PlansScreenKt.AnonymousClass5.AnonymousClass4.invoke$lambda$7$lambda$6$lambda$5(context, triggerDefinition, mutableState, mutableState3, ((Boolean) obj4).booleanValue());
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    }
                    composer.endReplaceGroup();
                    PlansScreenKt.PlanRow(triggerDefinition, triggerWindow, z, zCanToggle, function0, (Function1) objRememberedValue2, composer, 0);
                    i2 = i3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        public final void invoke(ColumnScope SubPage, Composer composer, int i) {
            int i2;
            String strTr;
            Intrinsics.checkNotNullParameter(SubPage, "$this$SubPage");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-330207652, i, -1, "com.wangzan101.mika.task.ui.PlansScreen.<anonymous> (PlansScreen.kt:103)");
            }
            composer.startReplaceGroup(498027008);
            if (!PlansScreenKt.PlansScreen$lambda$29(this.$exact$delegate)) {
                SurfacesKt.StateCard(MikaIcons.INSTANCE.getAlarm(), ExactAlarmGuide.INSTANCE.getTITLE(), UiTextKt.tr(R.string.plans_alarm_body, new Object[0]), TileTone.Warn, null, ComposableLambdaKt.rememberComposableLambda(-1464678272, true, new AnonymousClass1(this.$context, this.$snapshot$delegate, this.$error$delegate), composer, 54), composer, 199686, 16);
            }
            composer.endReplaceGroup();
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{UiTextKt.tr(R.string.plans_running_n, Integer.valueOf(this.$running.size())), UiTextKt.tr(R.string.plans_stopped_n, Integer.valueOf(this.$stopped.size()))});
            int iPlansScreen$lambda$26 = PlansScreenKt.PlansScreen$lambda$26(this.$segment$delegate);
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(this.$segment$delegate);
            final MutableIntState mutableIntState = this.$segment$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$PlansScreen$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PlansScreenKt.AnonymousClass5.invoke$lambda$1$lambda$0(mutableIntState, ((Integer) obj).intValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ControlsKt.SegmentedControl(listListOf, iPlansScreen$lambda$26, (Function1) objRememberedValue, null, CollectionsKt.listOf((Object[]) new String[]{"plans-segment-running", "plans-segment-stopped"}), composer, CpioConstants.C_ISBLK, 8);
            String strPlansScreen$lambda$22 = PlansScreenKt.PlansScreen$lambda$22(this.$error$delegate);
            composer.startReplaceGroup(498046594);
            if (strPlansScreen$lambda$22 != null) {
                TextKt.m2375Text4IGK_g(strPlansScreen$lambda$22, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), MikaTheme.INSTANCE.getColors(composer, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 48, 1572864, 65528);
                Unit unit = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            if (this.$shown.isEmpty()) {
                composer.startReplaceGroup(-1740288988);
                RowsKt.GroupLabel("", null, composer, 6, 2);
                if (PlansScreenKt.PlansScreen$lambda$1(this.$snapshot$delegate).getTriggers().isEmpty()) {
                    i2 = 0;
                    strTr = UiTextKt.tr(R.string.plans_empty, new Object[0]);
                } else {
                    i2 = 0;
                    strTr = PlansScreenKt.PlansScreen$lambda$26(this.$segment$delegate) == 0 ? UiTextKt.tr(R.string.plans_none_running, new Object[0]) : UiTextKt.tr(R.string.plans_none_stopped, new Object[0]);
                }
                PagePartsKt.EmptyNote(strTr, null, composer, i2, 2);
                composer.endReplaceGroup();
            } else {
                i2 = 0;
                composer.startReplaceGroup(-1740018451);
                RowsKt.GroupLabel(UiTextKt.trPlural(R.plurals.settings_count_tasks, this.$shown.size(), new Object[0]), null, composer, 0, 2);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-92556918, true, new AnonymousClass4(this.$shown, this.$context, this.$snapshot$delegate, this.$acting$delegate, this.$error$delegate), composer, 54), composer, 48, 1);
                composer.endReplaceGroup();
            }
            RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.plans_footer, new Object[i2]), null, 0L, composer, 0, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlansScreen$lambda$54$lambda$40$lambda$39(Function1 function1, TriggerDefinition triggerDefinition) {
        function1.invoke(triggerDefinition.getThreadId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlansScreen$lambda$54$lambda$42$lambda$41(TriggerDefinition triggerDefinition, Context context, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        if (PlansScreen$act$default(context, mutableState, mutableState2, null, 8, null)) {
            mutableState3.setValue(triggerDefinition.getId());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlansScreen$lambda$54$lambda$45$lambda$44(final Context context, final TriggerDefinition triggerDefinition, MutableState mutableState, MutableState mutableState2) {
        PlansScreen$act(context, mutableState, mutableState2, new Function0() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PlansScreenKt.PlansScreen$lambda$54$lambda$45$lambda$44$lambda$43(context, triggerDefinition);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlansScreen$lambda$54$lambda$45$lambda$44$lambda$43(Context context, TriggerDefinition triggerDefinition) {
        TriggerRuntime.INSTANCE.runNow(context, triggerDefinition.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlansScreen$lambda$54$lambda$47$lambda$46(TriggerDefinition triggerDefinition, MutableState mutableState) {
        mutableState.setValue(triggerDefinition);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlansScreen$lambda$54$lambda$49$lambda$48(TriggerDefinition triggerDefinition, MutableState mutableState) {
        mutableState.setValue(triggerDefinition);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlansScreen$lambda$54$lambda$51$lambda$50(TriggerDefinition triggerDefinition, MutableState mutableState) {
        mutableState.setValue(triggerDefinition);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlansScreen$lambda$54$lambda$53$lambda$52(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlansScreen$lambda$57$lambda$56$lambda$55(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlansScreen$lambda$63$lambda$59$lambda$58(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlansScreen$lambda$63$lambda$62$lambda$61(final Context context, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, final TriggerDefinition plan) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        if (PlansScreen$act(context, mutableState, mutableState2, new Function0() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PlansScreenKt.PlansScreen$lambda$63$lambda$62$lambda$61$lambda$60(context, plan);
            }
        })) {
            mutableState3.setValue(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlansScreen$lambda$63$lambda$62$lambda$61$lambda$60(Context context, TriggerDefinition triggerDefinition) {
        TriggerRuntime.schedule$default(TriggerRuntime.INSTANCE, context, triggerDefinition, false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlansScreen$lambda$70$lambda$66$lambda$65(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlansScreen$lambda$70$lambda$69$lambda$68(final Context context, MutableState mutableState, MutableState mutableState2, MutableIntState mutableIntState, MutableState mutableState3, final TriggerDefinition copy) {
        Intrinsics.checkNotNullParameter(copy, "copy");
        if (PlansScreen$act(context, mutableState, mutableState2, new Function0() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PlansScreenKt.PlansScreen$lambda$70$lambda$69$lambda$68$lambda$67(context, copy);
            }
        })) {
            mutableIntState.setIntValue(!copy.getEnabled() ? 1 : 0);
            mutableState3.setValue(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlansScreen$lambda$70$lambda$69$lambda$68$lambda$67(Context context, TriggerDefinition triggerDefinition) {
        TriggerRuntime.schedule$default(TriggerRuntime.INSTANCE, context, triggerDefinition, false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlansScreen$lambda$76$lambda$72$lambda$71(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlansScreen$lambda$76$lambda$75$lambda$74(final Context context, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, final TriggerDefinition updated) {
        Intrinsics.checkNotNullParameter(updated, "updated");
        if (PlansScreen$act(context, mutableState, mutableState2, new Function0() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PlansScreenKt.PlansScreen$lambda$76$lambda$75$lambda$74$lambda$73(context, updated);
            }
        })) {
            mutableState3.setValue(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlansScreen$lambda$76$lambda$75$lambda$74$lambda$73(Context context, TriggerDefinition triggerDefinition) {
        TriggerRuntime.INSTANCE.schedule(context, triggerDefinition, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlansScreen$lambda$79$lambda$78$lambda$77(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    private static final void PlanRunHistoryDialog(final TriggerSnapshot triggerSnapshot, final String str, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-172710393);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(triggerSnapshot) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-172710393, i2, -1, "com.wangzan101.mika.task.ui.PlanRunHistoryDialog (PlansScreen.kt:201)");
            }
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged = composerStartRestartGroup.changed(triggerSnapshot) | ((i2 & 112) == 32);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = triggerSnapshot.recentWindows(str, 10);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final List list = (List) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            DialogKt.MikaDialog(function0, null, ComposableSingletons$PlansScreenKt.INSTANCE.m8928getLambda$1225642242$app_release(), ComposableLambdaKt.rememberComposableLambda(-1081232547, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt.PlanRunHistoryDialog.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i3) {
                    if ((i3 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1081232547, i3, -1, "com.wangzan101.mika.task.ui.PlanRunHistoryDialog.<anonymous> (PlansScreen.kt:207)");
                    }
                    boolean z = false;
                    if (list.isEmpty()) {
                        composer2.startReplaceGroup(1255951075);
                        TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.plans_never_run, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(1256035023);
                        boolean z2 = true;
                        Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null);
                        List<TriggerWindow> list2 = list;
                        ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierVerticalScroll$default);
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
                        composer2.startReplaceGroup(1807592914);
                        int i4 = 0;
                        for (Object obj : list2) {
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            TriggerWindow triggerWindow = (TriggerWindow) obj;
                            RowsKt.m9161ListRowkE2Emc(null, PlansScreenKt.formatPlanTime(triggerWindow.getClaimedAtMs()), PlansScreenKt.windowLabel(triggerWindow), i4 == 0 ? z2 : z, 0L, null, null, null, 0L, null, null, 0, null, null, composer2, 6, 0, 16368);
                            i4 = i5;
                            z = z;
                            z2 = z2;
                        }
                        composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-936822852, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt.PlanRunHistoryDialog.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i3) {
                    if ((i3 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-936822852, i3, -1, "com.wangzan101.mika.task.ui.PlanRunHistoryDialog.<anonymous> (PlansScreen.kt:222)");
                    }
                    ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$PlansScreenKt.INSTANCE.m8929getLambda$1787599073$app_release(), composer2, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, null, composerStartRestartGroup, ((i2 >> 6) & 14) | 28032, 98);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PlansScreenKt.PlanRunHistoryDialog$lambda$82(triggerSnapshot, str, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PlanRow(final TriggerDefinition triggerDefinition, final TriggerWindow triggerWindow, final boolean z, final boolean z2, final Function0<Unit> function0, final Function1<? super Boolean, Unit> function1, Composer composer, final int i) {
        int i2;
        String strTr;
        String strTr2;
        String strTr3;
        String strJoinToString$default;
        Composer composerStartRestartGroup = composer.startRestartGroup(982984065);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(triggerDefinition) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(triggerWindow) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 131072 : 65536;
        }
        if ((74899 & i2) != 74898 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(982984065, i2, -1, "com.wangzan101.mika.task.ui.PlanRow (PlansScreen.kt:228)");
            }
            if (triggerDefinition.getEnabled()) {
                strTr = UiTextKt.tr(R.string.drawer_running, new Object[0]);
            } else {
                if ((triggerWindow != null ? triggerWindow.getState() : null) == TriggerWindowState.Delivered) {
                    strTr = UiTextKt.tr(R.string.plans_done, new Object[0]);
                } else {
                    if ((triggerWindow != null ? triggerWindow.getState() : null) == TriggerWindowState.Skipped) {
                        strTr = UiTextKt.tr(R.string.plans_checked, new Object[0]);
                    } else {
                        if ((triggerWindow != null ? triggerWindow.getState() : null) == TriggerWindowState.Failed) {
                            strTr = UiTextKt.tr(R.string.step_failed, new Object[0]);
                        } else {
                            strTr = (triggerWindow != null ? triggerWindow.getState() : null) == TriggerWindowState.Unknown ? UiTextKt.tr(R.string.plans_result_pending, new Object[0]) : UiTextKt.tr(R.string.chat_paused, new Object[0]);
                        }
                    }
                }
            }
            composerStartRestartGroup.startReplaceGroup(-245097760);
            if (triggerDefinition.getCalendarTime() != null) {
                if (triggerDefinition.getCalendarDays().isEmpty()) {
                    strJoinToString$default = UiTextKt.tr(R.string.plans_every_day, new Object[0]);
                } else {
                    List<Integer> calendarDays = triggerDefinition.getCalendarDays();
                    String strTr4 = UiTextKt.tr(R.string.list_sep, new Object[0]);
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PlansScreenKt.PlanRow$lambda$84$lambda$83(((Integer) obj).intValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    strJoinToString$default = CollectionsKt.joinToString$default(calendarDays, strTr4, null, null, 0, null, (Function1) objRememberedValue, 30, null);
                }
                strTr2 = strJoinToString$default + StringUtils.SPACE + CollectionsKt.joinToString$default(triggerDefinition.calendarClocks(), UiTextKt.tr(R.string.list_sep, new Object[0]), null, null, 0, null, null, 62, null) + " (" + triggerDefinition.getCalendarZone() + ")";
            } else if (triggerDefinition.getIntervalMs() != null) {
                int i3 = R.plurals.plans_every_minutes;
                Long intervalMs = triggerDefinition.getIntervalMs();
                Intrinsics.checkNotNull(intervalMs);
                strTr2 = UiTextKt.trPlural(i3, (int) (intervalMs.longValue() / ((long) 60000)), new Object[0]);
            } else {
                strTr2 = UiTextKt.tr(R.string.plans_once, new Object[0]);
            }
            composerStartRestartGroup.endReplaceGroup();
            String strTr5 = triggerDefinition.getEnabled() ? UiTextKt.tr(R.string.plans_next, strTr2, formatPlanTime(triggerDefinition.getNextAtMs())) : strTr2 + " · " + strTr;
            String conditionGoal = triggerDefinition.getConditionGoal();
            if (conditionGoal != null) {
                String strTr6 = UiTextKt.tr(triggerDefinition.getNotifyWhen() == ConditionNotify.EachTimeMet ? R.string.plans_condition_each : R.string.plans_condition, conditionGoal, strTr5);
                if (strTr6 != null) {
                    strTr5 = strTr6;
                }
            }
            String str = planSourceLabel(triggerDefinition.getSource()) + " · " + strTr5;
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            boolean z3 = (triggerWindow != null ? triggerWindow.getState() : null) == TriggerWindowState.Delivered;
            String reminderText = triggerDefinition.getReminderText();
            if (reminderText == null) {
                reminderText = triggerDefinition.getGoal();
            }
            String str2 = reminderText;
            if (triggerWindow == null || (strTr3 = lastResult(triggerDefinition, triggerWindow)) == null) {
                strTr3 = UiTextKt.tr(R.string.plans_never_run, new Object[0]);
            }
            RowsKt.m9161ListRowkE2Emc(null, str2, str, z, 0L, null, null, strTr3, z3 ? colors.getOk() : colors.getInk3(), function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1480711262, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt.PlanRow.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                    invoke(rowScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope ListRow, Composer composer2, int i4) {
                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                    if ((i4 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1480711262, i4, -1, "com.wangzan101.mika.task.ui.PlanRow.<anonymous> (PlansScreen.kt:259)");
                    }
                    ControlsKt.MikaSwitch(triggerDefinition.getEnabled(), function1, null, z2, composer2, 0, 4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 << 3) & 7168) | 6 | ((i2 << 15) & 1879048192), 3072, 7280);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PlansScreenKt.PlanRow$lambda$87(triggerDefinition, triggerWindow, z, z2, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence PlanRow$lambda$84$lambda$83(int i) {
        String displayName;
        if (1 > i || i >= 8) {
            displayName = "?";
        } else {
            displayName = DayOfWeek.of(i).getDisplayName(java.time.format.TextStyle.SHORT, UiTextKt.uiLocale());
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
        }
        return displayName;
    }

    static {
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        Intrinsics.checkNotNullExpressionValue(dateTimeFormatterOfPattern, "ofPattern(...)");
        PLAN_TIME = dateTimeFormatterOfPattern;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String formatPlanTime(long j) {
        String str = PLAN_TIME.format(Instant.ofEpochMilli(j).atZone(ZoneId.systemDefault()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private static final String planSourceLabel(TriggerSource triggerSource) {
        int i = WhenMappings.$EnumSwitchMapping$0[triggerSource.ordinal()];
        if (i == 1) {
            return UiTextKt.tr(R.string.plans_source_user, new Object[0]);
        }
        if (i == 2) {
            return UiTextKt.tr(R.string.plans_source_model, new Object[0]);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(R.string.plans_source_external, new Object[0]);
    }

    private static final String lastResult(TriggerDefinition triggerDefinition, TriggerWindow triggerWindow) {
        String lastValue = triggerDefinition.getLastValue();
        if (lastValue == null || !SetsKt.setOf((Object[]) new TriggerWindowState[]{TriggerWindowState.Skipped, TriggerWindowState.ActionDispatched, TriggerWindowState.Delivered}).contains(triggerWindow.getState())) {
            lastValue = null;
        }
        if (lastValue != null) {
            return UiTextKt.tr(R.string.plans_last_value, formatPlanTime(triggerWindow.getDueAtMs()), windowLabel(triggerWindow), lastValue);
        }
        return UiTextKt.tr(R.string.plans_last, formatPlanTime(triggerWindow.getDueAtMs()), windowLabel(triggerWindow));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String windowLabel(TriggerWindow triggerWindow) {
        switch (WhenMappings.$EnumSwitchMapping$1[triggerWindow.getState().ordinal()]) {
            case 1:
                return UiTextKt.tr(R.string.plans_delivered, new Object[0]);
            case 2:
                String reason = triggerWindow.getReason();
                if (reason != null) {
                    int iHashCode = reason.hashCode();
                    if (iHashCode != -546109589) {
                        if (iHashCode != -442849460) {
                            if (iHashCode == 1463116287 && reason.equals(ConditionCheckKt.CONDITION_PLAN_EDITED)) {
                                return UiTextKt.tr(R.string.trace_cancelled, new Object[0]);
                            }
                        } else if (reason.equals(ConditionCheckKt.CONDITION_NOT_MET)) {
                            return UiTextKt.tr(R.string.plans_not_met, new Object[0]);
                        }
                    } else if (reason.equals(ConditionCheckKt.CONDITION_COOLDOWN)) {
                        return UiTextKt.tr(R.string.plans_cooldown, new Object[0]);
                    }
                }
                return UiTextKt.tr(R.string.plans_unchanged, new Object[0]);
            case 3:
                return UiTextKt.tr(R.string.step_failed, new Object[0]);
            case 4:
                return UiTextKt.tr(R.string.plans_result_pending, new Object[0]);
            case 5:
            case 6:
            case 7:
                return UiTextKt.tr(R.string.plans_running_now, new Object[0]);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PlansScreen$lambda$5(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PlansScreen$lambda$17(MutableState<TriggerDefinition> mutableState, TriggerDefinition triggerDefinition) {
        mutableState.setValue(triggerDefinition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PlansScreen$lambda$27(MutableIntState mutableIntState, int i) {
        mutableIntState.setIntValue(i);
    }
}
