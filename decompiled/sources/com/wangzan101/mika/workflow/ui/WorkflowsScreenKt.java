package com.wangzan101.mika.workflow.ui;

import android.content.Context;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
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
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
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
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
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
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.ui.MessageMenuKt;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.workflow.AttemptPhase;
import com.wangzan101.mika.workflow.StepAttempt;
import com.wangzan101.mika.workflow.WorkflowData;
import com.wangzan101.mika.workflow.WorkflowPhase;
import com.wangzan101.mika.workflow.WorkflowProblem;
import com.wangzan101.mika.workflow.WorkflowRun;
import com.wangzan101.mika.workflow.WorkflowRuntime;
import com.wangzan101.mika.workflow.WorkflowStep;
import com.wangzan101.mika.workflow.WorkflowStore;
import com.wangzan101.mika.workflow.WorkflowTemplate;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: WorkflowsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aS\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0001¢\u0006\u0002\u0010\n\u001a?\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u0011\u001ai\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\"\u0010\u0019\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001aH\u0003¢\u0006\u0002\u0010\u001d\u001a\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002\u001a\u0015\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020$H\u0003¢\u0006\u0002\u0010%¨\u0006&²\u0006\n\u0010'\u001a\u00020(X\u008a\u0084\u0002²\u0006\n\u0010)\u001a\u00020\u0017X\u008a\u0084\u0002²\u0006\n\u0010*\u001a\u00020\u0017X\u008a\u0084\u0002²\u0006\f\u0010+\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002²\u0006\f\u0010,\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002²\u0006\f\u0010-\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002²\u0006\f\u0010.\u001a\u0004\u0018\u00010$X\u008a\u008e\u0002²\u0006\f\u0010/\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002²\u0006\u0018\u00100\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0017\u0018\u000101X\u008a\u008e\u0002²\u0006\f\u00102\u001a\u0004\u0018\u000103X\u008a\u008e\u0002²\u0006\f\u00104\u001a\u0004\u0018\u000103X\u008a\u008e\u0002²\u0006\f\u00105\u001a\u0004\u0018\u000106X\u008a\u008e\u0002²\u0006\n\u00107\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u00108\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u00107\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\f\u0010.\u001a\u0004\u0018\u00010$X\u008a\u008e\u0002²\u0006\n\u00109\u001a\u00020\bX\u008a\u008e\u0002²\u0006\f\u0010.\u001a\u0004\u0018\u00010$X\u008a\u008e\u0002²\u0006\n\u00107\u001a\u00020\u0017X\u008a\u008e\u0002"}, d2 = {"WorkflowsScreen", "", "runtime", "Lcom/wangzan101/mika/workflow/WorkflowRuntime;", "onBack", "Lkotlin/Function0;", "onOpenConversation", "Lkotlin/Function1;", "", "onUseResult", "(Lcom/wangzan101/mika/workflow/WorkflowRuntime;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "WorkflowEditor", "store", "Lcom/wangzan101/mika/workflow/WorkflowStore;", "initial", "Lcom/wangzan101/mika/workflow/WorkflowTemplate;", "onSaved", "(Lcom/wangzan101/mika/workflow/WorkflowStore;Lcom/wangzan101/mika/workflow/WorkflowTemplate;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "WorkflowTextDialog", TerminalActivity.EXTRA_TITLE, "label", "action", "allowEmpty", "", "onDismiss", "onSave", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "phaseLabel", "", "phase", "Lcom/wangzan101/mika/workflow/WorkflowPhase;", "workflowError", "problem", "Lcom/wangzan101/mika/workflow/WorkflowProblem;", "(Lcom/wangzan101/mika/workflow/WorkflowProblem;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "app_release", McpCategory.DATA, "Lcom/wangzan101/mika/workflow/WorkflowData;", "loaded", "saveError", "selectedTemplate", "selectedRun", "editor", "error", RemoteStatus.STARTING, "deleting", "Lkotlin/Pair;", "resolving", "Lcom/wangzan101/mika/workflow/WorkflowRun;", "retrying", "viewing", "Lcom/wangzan101/mika/workflow/StepAttempt;", "busy", "encoded", "value"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WorkflowsScreenKt {

    /* JADX INFO: compiled from: WorkflowsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[WorkflowPhase.values().length];
            try {
                iArr[WorkflowPhase.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkflowPhase.Pausing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WorkflowPhase.Paused.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WorkflowPhase.Review.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WorkflowPhase.Completed.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[WorkflowProblem.values().length];
            try {
                iArr2[WorkflowProblem.Invalid.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[WorkflowProblem.Full.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[WorkflowProblem.Changed.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[WorkflowProblem.Busy.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[WorkflowProblem.Read.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[WorkflowProblem.Write.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[WorkflowProblem.ResultTooLong.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkflowEditor$lambda$85(WorkflowStore workflowStore, WorkflowTemplate workflowTemplate, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        WorkflowEditor(workflowStore, workflowTemplate, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkflowTextDialog$lambda$98(String str, String str2, String str3, String str4, boolean z, Function0 function0, Function2 function2, int i, int i2, Composer composer, int i3) {
        WorkflowTextDialog(str, str2, str3, str4, z, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkflowsScreen$lambda$47$lambda$46(WorkflowRuntime workflowRuntime, Function0 function0, Function1 function1, Function1 function2, int i, int i2, Composer composer, int i3) {
        WorkflowsScreen(workflowRuntime, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkflowsScreen$lambda$65(WorkflowRuntime workflowRuntime, Function0 function0, Function1 function1, Function1 function2, int i, int i2, Composer composer, int i3) {
        WorkflowsScreen(workflowRuntime, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ WorkflowData access$WorkflowsScreen$lambda$0(State state) {
        return WorkflowsScreen$lambda$0(state);
    }

    public static final /* synthetic */ boolean access$WorkflowsScreen$lambda$1(State state) {
        return WorkflowsScreen$lambda$1(state);
    }

    public static final /* synthetic */ WorkflowProblem access$WorkflowsScreen$lambda$16(MutableState mutableState) {
        return WorkflowsScreen$lambda$16(mutableState);
    }

    public static final /* synthetic */ boolean access$WorkflowsScreen$lambda$2(State state) {
        return WorkflowsScreen$lambda$2(state);
    }

    public static final /* synthetic */ boolean access$WorkflowsScreen$lambda$34(MutableState mutableState) {
        return WorkflowsScreen$lambda$34(mutableState);
    }

    public static final /* synthetic */ int access$phaseLabel(WorkflowPhase workflowPhase) {
        return phaseLabel(workflowPhase);
    }

    public static final /* synthetic */ String access$workflowError(WorkflowProblem workflowProblem, Composer composer, int i) {
        return workflowError(workflowProblem, composer, i);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:110:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:116:0x032e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0330  */
    /* JADX WARN: Code duplicated, block: B:120:0x0338  */
    /* JADX WARN: Code duplicated, block: B:122:0x0340  */
    /* JADX WARN: Code duplicated, block: B:125:0x035f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0364  */
    /* JADX WARN: Code duplicated, block: B:131:0x0370 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x0372  */
    /* JADX WARN: Code duplicated, block: B:133:0x0377  */
    /* JADX WARN: Code duplicated, block: B:136:0x0380  */
    /* JADX WARN: Code duplicated, block: B:137:0x0388  */
    /* JADX WARN: Code duplicated, block: B:140:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:141:0x0403  */
    /* JADX WARN: Code duplicated, block: B:143:0x0428  */
    /* JADX WARN: Code duplicated, block: B:144:0x0433  */
    /* JADX WARN: Code duplicated, block: B:147:0x0459  */
    /* JADX WARN: Code duplicated, block: B:149:0x0461  */
    /* JADX WARN: Code duplicated, block: B:154:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:156:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:157:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:159:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:162:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:163:0x04df  */
    /* JADX WARN: Code duplicated, block: B:166:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:168:0x0503  */
    /* JADX WARN: Code duplicated, block: B:173:0x0538  */
    /* JADX WARN: Code duplicated, block: B:175:0x0547  */
    /* JADX WARN: Code duplicated, block: B:176:0x0552  */
    /* JADX WARN: Code duplicated, block: B:180:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:181:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:183:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:184:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:188:0x0613  */
    /* JADX WARN: Code duplicated, block: B:189:0x0617  */
    /* JADX WARN: Code duplicated, block: B:191:0x0637  */
    /* JADX WARN: Code duplicated, block: B:192:0x0642  */
    /* JADX WARN: Code duplicated, block: B:196:0x069f  */
    /* JADX WARN: Code duplicated, block: B:200:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:202:0x06be  */
    /* JADX WARN: Code duplicated, block: B:204:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:206:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:209:0x0707  */
    /* JADX WARN: Code duplicated, block: B:211:0x070f  */
    /* JADX WARN: Code duplicated, block: B:214:0x0733  */
    /* JADX WARN: Code duplicated, block: B:216:0x073b  */
    /* JADX WARN: Code duplicated, block: B:219:0x0757  */
    /* JADX WARN: Code duplicated, block: B:222:0x0760  */
    /* JADX WARN: Code duplicated, block: B:224:0x02e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x0310 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0087  */
    /* JADX WARN: Code duplicated, block: B:51:0x0094  */
    /* JADX WARN: Code duplicated, block: B:53:0x0097  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    /* JADX WARN: Code duplicated, block: B:56:0x009c  */
    /* JADX WARN: Code duplicated, block: B:57:0x009f  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:66:0x0117  */
    /* JADX WARN: Code duplicated, block: B:69:0x0148  */
    /* JADX WARN: Code duplicated, block: B:72:0x0177  */
    /* JADX WARN: Code duplicated, block: B:75:0x0193  */
    /* JADX WARN: Code duplicated, block: B:78:0x01af  */
    /* JADX WARN: Code duplicated, block: B:81:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:87:0x0203  */
    /* JADX WARN: Code duplicated, block: B:90:0x021f  */
    /* JADX WARN: Code duplicated, block: B:93:0x024e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0294  */
    /* JADX WARN: Code duplicated, block: B:98:0x029c  */
    public static final void WorkflowsScreen(final WorkflowRuntime runtime, final Function0<Unit> onBack, Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        final Function1<? super String, Unit> function3;
        int i4;
        Function1<? super String, Unit> function4;
        int i5;
        int i6;
        Function1<? super String, Unit> function5;
        Function1<? super String, Unit> function6;
        State stateCollectAsState;
        State stateCollectAsState2;
        State stateCollectAsState3;
        Object objRememberedValue;
        final Function1<? super String, Unit> function7;
        final MutableState mutableState;
        Object objRememberedValue2;
        final MutableState mutableState2;
        Object objRememberedValue3;
        final MutableState mutableState3;
        Object objRememberedValue4;
        MutableState mutableState4;
        Object objRememberedValue5;
        MutableState mutableState5;
        Object objRememberedValue6;
        MutableState mutableState6;
        Object objRememberedValue7;
        MutableState mutableState7;
        Object objRememberedValue8;
        MutableState mutableState8;
        Object objRememberedValue9;
        MutableState mutableState9;
        Object objRememberedValue10;
        MutableState mutableState10;
        Object objRememberedValue11;
        CoroutineScope coroutineScope;
        Context context;
        boolean zChangedInstance;
        WorkflowsScreenKt$WorkflowsScreen$1$1 workflowsScreenKt$WorkflowsScreen$1$1RememberedValue;
        Iterator<T> it;
        Object next;
        WorkflowTemplate workflowTemplate;
        Iterator<T> it2;
        Object next2;
        WorkflowRun workflowRun;
        boolean z;
        boolean z2;
        Object objRememberedValue12;
        Function0 function0;
        String strWorkflowsScreen$lambda$13;
        boolean zChanged;
        Object objRememberedValue13;
        boolean zChanged2;
        Object objRememberedValue14;
        boolean zChanged3;
        Object objRememberedValue15;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        String title;
        WorkflowTemplate workflowTemplateWorkflowsScreen$lambda$19;
        int i7;
        int i8;
        Object objRememberedValue16;
        final MutableState mutableState11;
        boolean zChangedInstance2;
        WorkflowsScreenKt$WorkflowsScreen$4$2$1 workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue;
        WorkflowRuntime workflowRuntime;
        WorkflowRun workflowRunWorkflowsScreen$lambda$25;
        WorkflowRun workflowRunWorkflowsScreen$lambda$28;
        StepAttempt stepAttemptWorkflowsScreen$lambda$31;
        Object objRememberedValue17;
        final MutableState mutableState12;
        Function1<? super String, Unit> function8;
        Pair<String, Boolean> pairWorkflowsScreen$lambda$22;
        Object objRememberedValue18;
        final MutableState mutableState13;
        final Function1<? super String, Unit> function9;
        Object objRememberedValue19;
        final MutableState mutableState14;
        StepAttempt current;
        String result;
        Object objRememberedValue20;
        final MutableState mutableState15;
        boolean zChangedInstance3;
        WorkflowsScreenKt$WorkflowsScreen$5$2$1 workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue;
        WorkflowTemplate template;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2;
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(1701430183);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(runtime) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        int i9 = i2 & 4;
        if (i9 == 0) {
            if ((i & 384) == 0) {
                function3 = function1;
                i3 |= composerStartRestartGroup.changedInstance(function3) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    function4 = function2;
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i3;
                if ((i6 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                    if (i9 != 0) {
                        function5 = null;
                    } else {
                        function5 = function3;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    } else {
                        function6 = function4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1701430183, i6, -1, "com.wangzan101.mika.workflow.ui.WorkflowsScreen (WorkflowsScreen.kt:35)");
                    }
                    stateCollectAsState = SnapshotStateKt.collectAsState(runtime.getStore().getData(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState2 = SnapshotStateKt.collectAsState(runtime.getStore().getLoaded(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState3 = SnapshotStateKt.collectAsState(runtime.getSaveError(), null, composerStartRestartGroup, 0, 1);
                    Object[] objArr = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$4$lambda$3();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function7 = function5;
                    mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                    Object[] objArr2 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$8$lambda$7();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                    Object[] objArr3 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$12$lambda$11();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState3 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr3, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    mutableState4 = (MutableState) objRememberedValue4;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    mutableState5 = (MutableState) objRememberedValue5;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    mutableState6 = (MutableState) objRememberedValue6;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    mutableState7 = (MutableState) objRememberedValue7;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    mutableState8 = (MutableState) objRememberedValue8;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    mutableState9 = (MutableState) objRememberedValue9;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    mutableState10 = (MutableState) objRememberedValue10;
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                        objRememberedValue11 = compositionScopedCoroutineScopeCanceller;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue11).getCoroutineScope();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume = composerStartRestartGroup.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context = (Context) objConsume;
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChangedInstance = composerStartRestartGroup.changedInstance(runtime);
                    workflowsScreenKt$WorkflowsScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance || workflowsScreenKt$WorkflowsScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        workflowsScreenKt$WorkflowsScreen$1$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$1$1(runtime, mutableState4, null);
                        composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$1$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(runtime, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workflowsScreenKt$WorkflowsScreen$1$1RememberedValue, composerStartRestartGroup, i6 & 14);
                    it = WorkflowsScreen$lambda$0(stateCollectAsState).getTemplates().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((WorkflowTemplate) next).getId(), WorkflowsScreen$lambda$5(mutableState)));
                    workflowTemplate = (WorkflowTemplate) next;
                    it2 = WorkflowsScreen$lambda$0(stateCollectAsState).getRuns().iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                    } while (!Intrinsics.areEqual(((WorkflowRun) next2).getId(), WorkflowsScreen$lambda$9(mutableState2)));
                    workflowRun = (WorkflowRun) next2;
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    boolean zChanged4 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                    if ((i6 & 112) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = zChanged4 | z;
                    objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                    if (z2 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$40$lambda$39(onBack, mutableState2, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                    }
                    function0 = (Function0) objRememberedValue12;
                    composerStartRestartGroup.endReplaceGroup();
                    BackHandlerKt.BackHandler(false, function0, composerStartRestartGroup, 0, 1);
                    strWorkflowsScreen$lambda$13 = WorkflowsScreen$lambda$13(mutableState3);
                    composerStartRestartGroup.startReplaceGroup(-1308073496);
                    if (strWorkflowsScreen$lambda$13 != null) {
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        zChanged = composerStartRestartGroup.changed(strWorkflowsScreen$lambda$13);
                        objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                        if (zChanged || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                            Json.Companion companion = Json.INSTANCE;
                            companion.getSerializersModule();
                            objRememberedValue13 = (WorkflowTemplate) companion.decodeFromString(WorkflowTemplate.INSTANCE.serializer(), strWorkflowsScreen$lambda$13);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                        }
                        WorkflowTemplate workflowTemplate2 = (WorkflowTemplate) objRememberedValue13;
                        composerStartRestartGroup.endReplaceGroup();
                        WorkflowStore store = runtime.getStore();
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        zChanged2 = composerStartRestartGroup.changed(mutableState3);
                        objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                        if (zChanged2 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$43$lambda$42(mutableState3);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                        }
                        Function0 function10 = (Function0) objRememberedValue14;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        zChanged3 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState3);
                        objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                        if (zChanged3 || objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue15 = new Function1() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda19
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$45$lambda$44(mutableState, mutableState3, (String) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        WorkflowEditor(store, workflowTemplate2, function10, (Function1) objRememberedValue15, composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            final Function1<? super String, Unit> function11 = function6;
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda20
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$46(runtime, onBack, function7, function11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    if (workflowRun != null || (template = workflowRun.getTemplate()) == null || (title = template.getTitle()) == null) {
                        if (workflowTemplate != null) {
                            title = workflowTemplate.getTitle();
                        } else {
                            title = null;
                        }
                    }
                    composerStartRestartGroup.startReplaceGroup(-1308064870);
                    if (title == null) {
                        title = StringResources_androidKt.stringResource(R.string.workflows_title, composerStartRestartGroup, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup = composerStartRestartGroup;
                    PageKt.PageScaffold(title, function0, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1625405248, true, new C18833(coroutineScope, runtime, workflowRun, workflowTemplate, mutableState3, mutableState4, stateCollectAsState2, mutableState10, stateCollectAsState3, function7, mutableState7, mutableState8, context, function6, stateCollectAsState, mutableState5, mutableState9, mutableState6, mutableState, mutableState2), composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    workflowTemplateWorkflowsScreen$lambda$19 = WorkflowsScreen$lambda$19(mutableState5);
                    composerStartRestartGroup.startReplaceGroup(-1307842081);
                    if (workflowTemplateWorkflowsScreen$lambda$19 == null) {
                        i7 = 0;
                        i8 = 5004770;
                        workflowRuntime = runtime;
                    } else {
                        i7 = 0;
                        String strStringResource = StringResources_androidKt.stringResource(R.string.workflow_start, composerStartRestartGroup, 0);
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.workflow_run_input, composerStartRestartGroup, 0);
                        String strStringResource3 = StringResources_androidKt.stringResource(R.string.workflow_start, composerStartRestartGroup, 0);
                        i8 = 5004770;
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                            mutableState11 = mutableState5;
                            objRememberedValue16 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return WorkflowsScreenKt.WorkflowsScreen$lambda$51$lambda$49$lambda$48(mutableState11);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
                        } else {
                            mutableState11 = mutableState5;
                        }
                        Function0 function12 = (Function0) objRememberedValue16;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(-1224400529);
                        zChangedInstance2 = composerStartRestartGroup.changedInstance(runtime) | composerStartRestartGroup.changedInstance(workflowTemplateWorkflowsScreen$lambda$19) | composerStartRestartGroup.changed(mutableState2);
                        workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance2 || workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$4$2$1(runtime, workflowTemplateWorkflowsScreen$lambda$19, mutableState2, mutableState11, null);
                            composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        workflowRuntime = runtime;
                        WorkflowTextDialog(strStringResource, strStringResource2, "", strStringResource3, true, function12, (Function2) workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue, composerStartRestartGroup, 221568, 0);
                        Unit unit = Unit.INSTANCE;
                        Unit unit2 = Unit.INSTANCE;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    workflowRunWorkflowsScreen$lambda$25 = WorkflowsScreen$lambda$25(mutableState7);
                    composerStartRestartGroup.startReplaceGroup(-1307828510);
                    if (workflowRunWorkflowsScreen$lambda$25 != null) {
                        String strStringResource4 = StringResources_androidKt.stringResource(R.string.workflow_mark_done, composerStartRestartGroup, i7);
                        String strStringResource5 = StringResources_androidKt.stringResource(R.string.workflow_result_label, composerStartRestartGroup, i7);
                        current = workflowRunWorkflowsScreen$lambda$25.getCurrent();
                        if (current != null) {
                            result = current.getResult();
                        } else {
                            result = null;
                        }
                        if (result == null) {
                            result = "";
                        }
                        String strStringResource6 = StringResources_androidKt.stringResource(R.string.workflow_continue, composerStartRestartGroup, i7);
                        composerStartRestartGroup.startReplaceGroup(i8);
                        objRememberedValue20 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                            mutableState15 = mutableState7;
                            objRememberedValue20 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return WorkflowsScreenKt.WorkflowsScreen$lambda$55$lambda$53$lambda$52(mutableState15);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue20);
                        } else {
                            mutableState15 = mutableState7;
                        }
                        Function0 function13 = (Function0) objRememberedValue20;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(-1746271574);
                        zChangedInstance3 = composerStartRestartGroup.changedInstance(workflowRuntime) | composerStartRestartGroup.changedInstance(workflowRunWorkflowsScreen$lambda$25);
                        workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance3 || workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$5$2$1(workflowRuntime, workflowRunWorkflowsScreen$lambda$25, mutableState15, null);
                            composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        WorkflowTextDialog(strStringResource4, strStringResource5, result, strStringResource6, false, function13, (Function2) workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue, composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 16);
                        Unit unit3 = Unit.INSTANCE;
                        Unit unit4 = Unit.INSTANCE;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    workflowRunWorkflowsScreen$lambda$28 = WorkflowsScreen$lambda$28(mutableState8);
                    composerStartRestartGroup.startReplaceGroup(-1307814727);
                    if (workflowRunWorkflowsScreen$lambda$28 != null) {
                        composerStartRestartGroup.startReplaceGroup(i8);
                        objRememberedValue19 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                            mutableState14 = mutableState8;
                            objRememberedValue19 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return WorkflowsScreenKt.WorkflowsScreen$lambda$58$lambda$57$lambda$56(mutableState14);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue19);
                        } else {
                            mutableState14 = mutableState8;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        DialogKt.MikaDialog((Function0) objRememberedValue19, null, ComposableSingletons$WorkflowsScreenKt.INSTANCE.getLambda$381516670$app_release(), ComposableSingletons$WorkflowsScreenKt.INSTANCE.getLambda$2092167517$app_release(), ComposableLambdaKt.rememberComposableLambda(-492148932, true, new WorkflowsScreenKt$WorkflowsScreen$6$2(coroutineScope, runtime, workflowRunWorkflowsScreen$lambda$28, mutableState10, mutableState4, mutableState14), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1218501915, true, new WorkflowsScreenKt$WorkflowsScreen$6$3(mutableState14), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                        Unit unit5 = Unit.INSTANCE;
                        Unit unit6 = Unit.INSTANCE;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    stepAttemptWorkflowsScreen$lambda$31 = WorkflowsScreen$lambda$31(mutableState9);
                    composerStartRestartGroup.startReplaceGroup(-1307796168);
                    if (stepAttemptWorkflowsScreen$lambda$31 == null) {
                        function8 = function7;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(i8);
                        objRememberedValue17 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                            mutableState12 = mutableState9;
                            objRememberedValue17 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return WorkflowsScreenKt.WorkflowsScreen$lambda$61$lambda$60$lambda$59(mutableState12);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue17);
                        } else {
                            mutableState12 = mutableState9;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function8 = function7;
                        DialogKt.MikaDialog((Function0) objRememberedValue17, null, ComposableSingletons$WorkflowsScreenKt.INSTANCE.getLambda$1655465896$app_release(), ComposableLambdaKt.rememberComposableLambda(-928850553, true, new WorkflowsScreenKt$WorkflowsScreen$7$2(stepAttemptWorkflowsScreen$lambda$31, function8, mutableState12), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(781800294, true, new WorkflowsScreenKt$WorkflowsScreen$7$3(mutableState12), composerStartRestartGroup, 54), null, null, composerStartRestartGroup, 28038, 98);
                        Unit unit7 = Unit.INSTANCE;
                        Unit unit8 = Unit.INSTANCE;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    pairWorkflowsScreen$lambda$22 = WorkflowsScreen$lambda$22(mutableState6);
                    if (pairWorkflowsScreen$lambda$22 != null) {
                        String strComponent1 = pairWorkflowsScreen$lambda$22.component1();
                        final boolean zBooleanValue = pairWorkflowsScreen$lambda$22.component2().booleanValue();
                        composerStartRestartGroup.startReplaceGroup(i8);
                        objRememberedValue18 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                            mutableState13 = mutableState6;
                            objRememberedValue18 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return WorkflowsScreenKt.WorkflowsScreen$lambda$64$lambda$63$lambda$62(mutableState13);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
                        } else {
                            mutableState13 = mutableState6;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        DialogKt.MikaDialog((Function0) objRememberedValue18, null, ComposableLambdaKt.rememberComposableLambda(1877965130, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$8$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                invoke(composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i10) {
                                if ((i10 & 3) == 2 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1877965130, i10, -1, "com.wangzan101.mika.workflow.ui.WorkflowsScreen.<anonymous>.<anonymous> (WorkflowsScreen.kt:189)");
                                }
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(zBooleanValue ? R.string.workflow_delete_record : R.string.workflow_delete_template, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-89839796, true, new WorkflowsScreenKt$WorkflowsScreen$8$3(workflowTemplate, coroutineScope, zBooleanValue, runtime, strComponent1, mutableState10, mutableState4, mutableState13), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1073741389, true, new WorkflowsScreenKt$WorkflowsScreen$8$4(mutableState13), composerStartRestartGroup, 54), null, composerStartRestartGroup, 221574, 74);
                        Unit unit9 = Unit.INSTANCE;
                        Unit unit10 = Unit.INSTANCE;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function3 = function8;
                    function9 = function6;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    function9 = function4;
                }
                scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$65(runtime, onBack, function3, function9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function4 = function2;
            i6 = i3;
            if ((i6 & 1171) == 1170) {
                if (i9 != 0) {
                    function5 = null;
                } else {
                    function5 = function3;
                }
                if (i4 != 0) {
                    function6 = null;
                } else {
                    function6 = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1701430183, i6, -1, "com.wangzan101.mika.workflow.ui.WorkflowsScreen (WorkflowsScreen.kt:35)");
                }
                stateCollectAsState = SnapshotStateKt.collectAsState(runtime.getStore().getData(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState2 = SnapshotStateKt.collectAsState(runtime.getStore().getLoaded(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState3 = SnapshotStateKt.collectAsState(runtime.getSaveError(), null, composerStartRestartGroup, 0, 1);
                Object[] objArr4 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$4$lambda$3();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                function7 = function5;
                mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr4, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                Object[] objArr5 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$8$lambda$7();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr5, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                Object[] objArr6 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$12$lambda$11();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState3 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr6, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState4 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState5 = (MutableState) objRememberedValue5;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState6 = (MutableState) objRememberedValue6;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                mutableState7 = (MutableState) objRememberedValue7;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                mutableState8 = (MutableState) objRememberedValue8;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                mutableState9 = (MutableState) objRememberedValue9;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                mutableState10 = (MutableState) objRememberedValue10;
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller2);
                    objRememberedValue11 = compositionScopedCoroutineScopeCanceller2;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue11).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localContext2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume2;
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChangedInstance = composerStartRestartGroup.changedInstance(runtime);
                workflowsScreenKt$WorkflowsScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    workflowsScreenKt$WorkflowsScreen$1$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$1$1(runtime, mutableState4, null);
                    composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$1$1RememberedValue);
                } else {
                    workflowsScreenKt$WorkflowsScreen$1$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$1$1(runtime, mutableState4, null);
                    composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(runtime, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workflowsScreenKt$WorkflowsScreen$1$1RememberedValue, composerStartRestartGroup, i6 & 14);
                it = WorkflowsScreen$lambda$0(stateCollectAsState).getTemplates().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((WorkflowTemplate) next).getId(), WorkflowsScreen$lambda$5(mutableState)));
                workflowTemplate = (WorkflowTemplate) next;
                it2 = WorkflowsScreen$lambda$0(stateCollectAsState).getRuns().iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!Intrinsics.areEqual(((WorkflowRun) next2).getId(), WorkflowsScreen$lambda$9(mutableState2)));
                workflowRun = (WorkflowRun) next2;
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                boolean zChanged5 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                if ((i6 & 112) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = zChanged5 | z;
                objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                if (z2) {
                    objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$40$lambda$39(onBack, mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                } else {
                    objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$40$lambda$39(onBack, mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                }
                function0 = (Function0) objRememberedValue12;
                composerStartRestartGroup.endReplaceGroup();
                BackHandlerKt.BackHandler(false, function0, composerStartRestartGroup, 0, 1);
                strWorkflowsScreen$lambda$13 = WorkflowsScreen$lambda$13(mutableState3);
                composerStartRestartGroup.startReplaceGroup(-1308073496);
                if (strWorkflowsScreen$lambda$13 != null) {
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(strWorkflowsScreen$lambda$13);
                    objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        Json.Companion companion2 = Json.INSTANCE;
                        companion2.getSerializersModule();
                        objRememberedValue13 = (WorkflowTemplate) companion2.decodeFromString(WorkflowTemplate.INSTANCE.serializer(), strWorkflowsScreen$lambda$13);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                    } else {
                        Json.Companion companion3 = Json.INSTANCE;
                        companion3.getSerializersModule();
                        objRememberedValue13 = (WorkflowTemplate) companion3.decodeFromString(WorkflowTemplate.INSTANCE.serializer(), strWorkflowsScreen$lambda$13);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                    }
                    WorkflowTemplate workflowTemplate3 = (WorkflowTemplate) objRememberedValue13;
                    composerStartRestartGroup.endReplaceGroup();
                    WorkflowStore store2 = runtime.getStore();
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged2 = composerStartRestartGroup.changed(mutableState3);
                    objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2) {
                        objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$43$lambda$42(mutableState3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                    } else {
                        objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$43$lambda$42(mutableState3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                    }
                    Function0 function14 = (Function0) objRememberedValue14;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChanged3 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState3);
                    objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                    if (zChanged3) {
                        objRememberedValue15 = new Function1() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$45$lambda$44(mutableState, mutableState3, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                    } else {
                        objRememberedValue15 = new Function1() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$45$lambda$44(mutableState, mutableState3, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    WorkflowEditor(store2, workflowTemplate3, function14, (Function1) objRememberedValue15, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final Function1 function15 = function6;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$46(runtime, onBack, function7, function15, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                composerStartRestartGroup.endReplaceGroup();
                if (workflowRun != null) {
                    if (workflowTemplate != null) {
                        title = workflowTemplate.getTitle();
                    } else {
                        title = null;
                    }
                } else if (workflowTemplate != null) {
                    title = workflowTemplate.getTitle();
                } else {
                    title = null;
                }
                composerStartRestartGroup.startReplaceGroup(-1308064870);
                if (title == null) {
                    title = StringResources_androidKt.stringResource(R.string.workflows_title, composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup = composerStartRestartGroup;
                PageKt.PageScaffold(title, function0, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1625405248, true, new C18833(coroutineScope, runtime, workflowRun, workflowTemplate, mutableState3, mutableState4, stateCollectAsState2, mutableState10, stateCollectAsState3, function7, mutableState7, mutableState8, context, function6, stateCollectAsState, mutableState5, mutableState9, mutableState6, mutableState, mutableState2), composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                workflowTemplateWorkflowsScreen$lambda$19 = WorkflowsScreen$lambda$19(mutableState5);
                composerStartRestartGroup.startReplaceGroup(-1307842081);
                if (workflowTemplateWorkflowsScreen$lambda$19 == null) {
                    i7 = 0;
                    i8 = 5004770;
                    workflowRuntime = runtime;
                } else {
                    i7 = 0;
                    String strStringResource7 = StringResources_androidKt.stringResource(R.string.workflow_start, composerStartRestartGroup, 0);
                    String strStringResource8 = StringResources_androidKt.stringResource(R.string.workflow_run_input, composerStartRestartGroup, 0);
                    String strStringResource9 = StringResources_androidKt.stringResource(R.string.workflow_start, composerStartRestartGroup, 0);
                    i8 = 5004770;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                        mutableState11 = mutableState5;
                        objRememberedValue16 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$51$lambda$49$lambda$48(mutableState11);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
                    } else {
                        mutableState11 = mutableState5;
                    }
                    Function0 function16 = (Function0) objRememberedValue16;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(runtime) | composerStartRestartGroup.changedInstance(workflowTemplateWorkflowsScreen$lambda$19) | composerStartRestartGroup.changed(mutableState2);
                    workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$4$2$1(runtime, workflowTemplateWorkflowsScreen$lambda$19, mutableState2, mutableState11, null);
                        composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue);
                    } else {
                        workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$4$2$1(runtime, workflowTemplateWorkflowsScreen$lambda$19, mutableState2, mutableState11, null);
                        composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    workflowRuntime = runtime;
                    WorkflowTextDialog(strStringResource7, strStringResource8, "", strStringResource9, true, function16, (Function2) workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue, composerStartRestartGroup, 221568, 0);
                    Unit unit11 = Unit.INSTANCE;
                    Unit unit12 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                workflowRunWorkflowsScreen$lambda$25 = WorkflowsScreen$lambda$25(mutableState7);
                composerStartRestartGroup.startReplaceGroup(-1307828510);
                if (workflowRunWorkflowsScreen$lambda$25 != null) {
                    String strStringResource10 = StringResources_androidKt.stringResource(R.string.workflow_mark_done, composerStartRestartGroup, i7);
                    String strStringResource11 = StringResources_androidKt.stringResource(R.string.workflow_result_label, composerStartRestartGroup, i7);
                    current = workflowRunWorkflowsScreen$lambda$25.getCurrent();
                    if (current != null) {
                        result = current.getResult();
                    } else {
                        result = null;
                    }
                    if (result == null) {
                        result = "";
                    }
                    String strStringResource12 = StringResources_androidKt.stringResource(R.string.workflow_continue, composerStartRestartGroup, i7);
                    composerStartRestartGroup.startReplaceGroup(i8);
                    objRememberedValue20 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                        mutableState15 = mutableState7;
                        objRememberedValue20 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$55$lambda$53$lambda$52(mutableState15);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue20);
                    } else {
                        mutableState15 = mutableState7;
                    }
                    Function0 function17 = (Function0) objRememberedValue20;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    zChangedInstance3 = composerStartRestartGroup.changedInstance(workflowRuntime) | composerStartRestartGroup.changedInstance(workflowRunWorkflowsScreen$lambda$25);
                    workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance3) {
                        workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$5$2$1(workflowRuntime, workflowRunWorkflowsScreen$lambda$25, mutableState15, null);
                        composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue);
                    } else {
                        workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$5$2$1(workflowRuntime, workflowRunWorkflowsScreen$lambda$25, mutableState15, null);
                        composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    WorkflowTextDialog(strStringResource10, strStringResource11, result, strStringResource12, false, function17, (Function2) workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue, composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 16);
                    Unit unit13 = Unit.INSTANCE;
                    Unit unit14 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                workflowRunWorkflowsScreen$lambda$28 = WorkflowsScreen$lambda$28(mutableState8);
                composerStartRestartGroup.startReplaceGroup(-1307814727);
                if (workflowRunWorkflowsScreen$lambda$28 != null) {
                    composerStartRestartGroup.startReplaceGroup(i8);
                    objRememberedValue19 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                        mutableState14 = mutableState8;
                        objRememberedValue19 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$58$lambda$57$lambda$56(mutableState14);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue19);
                    } else {
                        mutableState14 = mutableState8;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue19, null, ComposableSingletons$WorkflowsScreenKt.INSTANCE.getLambda$381516670$app_release(), ComposableSingletons$WorkflowsScreenKt.INSTANCE.getLambda$2092167517$app_release(), ComposableLambdaKt.rememberComposableLambda(-492148932, true, new WorkflowsScreenKt$WorkflowsScreen$6$2(coroutineScope, runtime, workflowRunWorkflowsScreen$lambda$28, mutableState10, mutableState4, mutableState14), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1218501915, true, new WorkflowsScreenKt$WorkflowsScreen$6$3(mutableState14), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                    Unit unit15 = Unit.INSTANCE;
                    Unit unit16 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                stepAttemptWorkflowsScreen$lambda$31 = WorkflowsScreen$lambda$31(mutableState9);
                composerStartRestartGroup.startReplaceGroup(-1307796168);
                if (stepAttemptWorkflowsScreen$lambda$31 == null) {
                    function8 = function7;
                } else {
                    composerStartRestartGroup.startReplaceGroup(i8);
                    objRememberedValue17 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                        mutableState12 = mutableState9;
                        objRememberedValue17 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$61$lambda$60$lambda$59(mutableState12);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue17);
                    } else {
                        mutableState12 = mutableState9;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function8 = function7;
                    DialogKt.MikaDialog((Function0) objRememberedValue17, null, ComposableSingletons$WorkflowsScreenKt.INSTANCE.getLambda$1655465896$app_release(), ComposableLambdaKt.rememberComposableLambda(-928850553, true, new WorkflowsScreenKt$WorkflowsScreen$7$2(stepAttemptWorkflowsScreen$lambda$31, function8, mutableState12), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(781800294, true, new WorkflowsScreenKt$WorkflowsScreen$7$3(mutableState12), composerStartRestartGroup, 54), null, null, composerStartRestartGroup, 28038, 98);
                    Unit unit17 = Unit.INSTANCE;
                    Unit unit18 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                pairWorkflowsScreen$lambda$22 = WorkflowsScreen$lambda$22(mutableState6);
                if (pairWorkflowsScreen$lambda$22 != null) {
                    String strComponent2 = pairWorkflowsScreen$lambda$22.component1();
                    final boolean zBooleanValue2 = pairWorkflowsScreen$lambda$22.component2().booleanValue();
                    composerStartRestartGroup.startReplaceGroup(i8);
                    objRememberedValue18 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                        mutableState13 = mutableState6;
                        objRememberedValue18 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$64$lambda$63$lambda$62(mutableState13);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
                    } else {
                        mutableState13 = mutableState6;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue18, null, ComposableLambdaKt.rememberComposableLambda(1877965130, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$8$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i10) {
                            if ((i10 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1877965130, i10, -1, "com.wangzan101.mika.workflow.ui.WorkflowsScreen.<anonymous>.<anonymous> (WorkflowsScreen.kt:189)");
                            }
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(zBooleanValue2 ? R.string.workflow_delete_record : R.string.workflow_delete_template, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-89839796, true, new WorkflowsScreenKt$WorkflowsScreen$8$3(workflowTemplate, coroutineScope, zBooleanValue2, runtime, strComponent2, mutableState10, mutableState4, mutableState13), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1073741389, true, new WorkflowsScreenKt$WorkflowsScreen$8$4(mutableState13), composerStartRestartGroup, 54), null, composerStartRestartGroup, 221574, 74);
                    Unit unit19 = Unit.INSTANCE;
                    Unit unit110 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function3 = function8;
                function9 = function6;
            } else {
                if (i9 != 0) {
                    function5 = null;
                } else {
                    function5 = function3;
                }
                if (i4 != 0) {
                    function6 = null;
                } else {
                    function6 = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1701430183, i6, -1, "com.wangzan101.mika.workflow.ui.WorkflowsScreen (WorkflowsScreen.kt:35)");
                }
                stateCollectAsState = SnapshotStateKt.collectAsState(runtime.getStore().getData(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState2 = SnapshotStateKt.collectAsState(runtime.getStore().getLoaded(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState3 = SnapshotStateKt.collectAsState(runtime.getSaveError(), null, composerStartRestartGroup, 0, 1);
                Object[] objArr7 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$4$lambda$3();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                function7 = function5;
                mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr7, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                Object[] objArr8 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$8$lambda$7();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr8, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                Object[] objArr9 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$12$lambda$11();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState3 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr9, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState4 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState5 = (MutableState) objRememberedValue5;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState6 = (MutableState) objRememberedValue6;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                mutableState7 = (MutableState) objRememberedValue7;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                mutableState8 = (MutableState) objRememberedValue8;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                mutableState9 = (MutableState) objRememberedValue9;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                mutableState10 = (MutableState) objRememberedValue10;
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller3);
                    objRememberedValue11 = compositionScopedCoroutineScopeCanceller3;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue11).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ProvidableCompositionLocal<Context> localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localContext3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume3;
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChangedInstance = composerStartRestartGroup.changedInstance(runtime);
                workflowsScreenKt$WorkflowsScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    workflowsScreenKt$WorkflowsScreen$1$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$1$1(runtime, mutableState4, null);
                    composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$1$1RememberedValue);
                } else {
                    workflowsScreenKt$WorkflowsScreen$1$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$1$1(runtime, mutableState4, null);
                    composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(runtime, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workflowsScreenKt$WorkflowsScreen$1$1RememberedValue, composerStartRestartGroup, i6 & 14);
                it = WorkflowsScreen$lambda$0(stateCollectAsState).getTemplates().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((WorkflowTemplate) next).getId(), WorkflowsScreen$lambda$5(mutableState)));
                workflowTemplate = (WorkflowTemplate) next;
                it2 = WorkflowsScreen$lambda$0(stateCollectAsState).getRuns().iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!Intrinsics.areEqual(((WorkflowRun) next2).getId(), WorkflowsScreen$lambda$9(mutableState2)));
                workflowRun = (WorkflowRun) next2;
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                boolean zChanged6 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                if ((i6 & 112) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = zChanged6 | z;
                objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                if (z2) {
                    objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$40$lambda$39(onBack, mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                } else {
                    objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$40$lambda$39(onBack, mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                }
                function0 = (Function0) objRememberedValue12;
                composerStartRestartGroup.endReplaceGroup();
                BackHandlerKt.BackHandler(false, function0, composerStartRestartGroup, 0, 1);
                strWorkflowsScreen$lambda$13 = WorkflowsScreen$lambda$13(mutableState3);
                composerStartRestartGroup.startReplaceGroup(-1308073496);
                if (strWorkflowsScreen$lambda$13 != null) {
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(strWorkflowsScreen$lambda$13);
                    objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        Json.Companion companion4 = Json.INSTANCE;
                        companion4.getSerializersModule();
                        objRememberedValue13 = (WorkflowTemplate) companion4.decodeFromString(WorkflowTemplate.INSTANCE.serializer(), strWorkflowsScreen$lambda$13);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                    } else {
                        Json.Companion companion5 = Json.INSTANCE;
                        companion5.getSerializersModule();
                        objRememberedValue13 = (WorkflowTemplate) companion5.decodeFromString(WorkflowTemplate.INSTANCE.serializer(), strWorkflowsScreen$lambda$13);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                    }
                    WorkflowTemplate workflowTemplate4 = (WorkflowTemplate) objRememberedValue13;
                    composerStartRestartGroup.endReplaceGroup();
                    WorkflowStore store3 = runtime.getStore();
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged2 = composerStartRestartGroup.changed(mutableState3);
                    objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2) {
                        objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$43$lambda$42(mutableState3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                    } else {
                        objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$43$lambda$42(mutableState3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                    }
                    Function0 function18 = (Function0) objRememberedValue14;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChanged3 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState3);
                    objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                    if (zChanged3) {
                        objRememberedValue15 = new Function1() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$45$lambda$44(mutableState, mutableState3, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                    } else {
                        objRememberedValue15 = new Function1() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$45$lambda$44(mutableState, mutableState3, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    WorkflowEditor(store3, workflowTemplate4, function18, (Function1) objRememberedValue15, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final Function1 function19 = function6;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$46(runtime, onBack, function7, function19, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                composerStartRestartGroup.endReplaceGroup();
                if (workflowRun != null) {
                    if (workflowTemplate != null) {
                        title = workflowTemplate.getTitle();
                    } else {
                        title = null;
                    }
                } else if (workflowTemplate != null) {
                    title = workflowTemplate.getTitle();
                } else {
                    title = null;
                }
                composerStartRestartGroup.startReplaceGroup(-1308064870);
                if (title == null) {
                    title = StringResources_androidKt.stringResource(R.string.workflows_title, composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup = composerStartRestartGroup;
                PageKt.PageScaffold(title, function0, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1625405248, true, new C18833(coroutineScope, runtime, workflowRun, workflowTemplate, mutableState3, mutableState4, stateCollectAsState2, mutableState10, stateCollectAsState3, function7, mutableState7, mutableState8, context, function6, stateCollectAsState, mutableState5, mutableState9, mutableState6, mutableState, mutableState2), composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                workflowTemplateWorkflowsScreen$lambda$19 = WorkflowsScreen$lambda$19(mutableState5);
                composerStartRestartGroup.startReplaceGroup(-1307842081);
                if (workflowTemplateWorkflowsScreen$lambda$19 == null) {
                    i7 = 0;
                    i8 = 5004770;
                    workflowRuntime = runtime;
                } else {
                    i7 = 0;
                    String strStringResource13 = StringResources_androidKt.stringResource(R.string.workflow_start, composerStartRestartGroup, 0);
                    String strStringResource14 = StringResources_androidKt.stringResource(R.string.workflow_run_input, composerStartRestartGroup, 0);
                    String strStringResource15 = StringResources_androidKt.stringResource(R.string.workflow_start, composerStartRestartGroup, 0);
                    i8 = 5004770;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                        mutableState11 = mutableState5;
                        objRememberedValue16 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$51$lambda$49$lambda$48(mutableState11);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
                    } else {
                        mutableState11 = mutableState5;
                    }
                    Function0 function110 = (Function0) objRememberedValue16;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(runtime) | composerStartRestartGroup.changedInstance(workflowTemplateWorkflowsScreen$lambda$19) | composerStartRestartGroup.changed(mutableState2);
                    workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$4$2$1(runtime, workflowTemplateWorkflowsScreen$lambda$19, mutableState2, mutableState11, null);
                        composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue);
                    } else {
                        workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$4$2$1(runtime, workflowTemplateWorkflowsScreen$lambda$19, mutableState2, mutableState11, null);
                        composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    workflowRuntime = runtime;
                    WorkflowTextDialog(strStringResource13, strStringResource14, "", strStringResource15, true, function110, (Function2) workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue, composerStartRestartGroup, 221568, 0);
                    Unit unit111 = Unit.INSTANCE;
                    Unit unit112 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                workflowRunWorkflowsScreen$lambda$25 = WorkflowsScreen$lambda$25(mutableState7);
                composerStartRestartGroup.startReplaceGroup(-1307828510);
                if (workflowRunWorkflowsScreen$lambda$25 != null) {
                    String strStringResource16 = StringResources_androidKt.stringResource(R.string.workflow_mark_done, composerStartRestartGroup, i7);
                    String strStringResource17 = StringResources_androidKt.stringResource(R.string.workflow_result_label, composerStartRestartGroup, i7);
                    current = workflowRunWorkflowsScreen$lambda$25.getCurrent();
                    if (current != null) {
                        result = current.getResult();
                    } else {
                        result = null;
                    }
                    if (result == null) {
                        result = "";
                    }
                    String strStringResource18 = StringResources_androidKt.stringResource(R.string.workflow_continue, composerStartRestartGroup, i7);
                    composerStartRestartGroup.startReplaceGroup(i8);
                    objRememberedValue20 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                        mutableState15 = mutableState7;
                        objRememberedValue20 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$55$lambda$53$lambda$52(mutableState15);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue20);
                    } else {
                        mutableState15 = mutableState7;
                    }
                    Function0 function111 = (Function0) objRememberedValue20;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    zChangedInstance3 = composerStartRestartGroup.changedInstance(workflowRuntime) | composerStartRestartGroup.changedInstance(workflowRunWorkflowsScreen$lambda$25);
                    workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance3) {
                        workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$5$2$1(workflowRuntime, workflowRunWorkflowsScreen$lambda$25, mutableState15, null);
                        composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue);
                    } else {
                        workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$5$2$1(workflowRuntime, workflowRunWorkflowsScreen$lambda$25, mutableState15, null);
                        composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    WorkflowTextDialog(strStringResource16, strStringResource17, result, strStringResource18, false, function111, (Function2) workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue, composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 16);
                    Unit unit113 = Unit.INSTANCE;
                    Unit unit114 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                workflowRunWorkflowsScreen$lambda$28 = WorkflowsScreen$lambda$28(mutableState8);
                composerStartRestartGroup.startReplaceGroup(-1307814727);
                if (workflowRunWorkflowsScreen$lambda$28 != null) {
                    composerStartRestartGroup.startReplaceGroup(i8);
                    objRememberedValue19 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                        mutableState14 = mutableState8;
                        objRememberedValue19 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$58$lambda$57$lambda$56(mutableState14);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue19);
                    } else {
                        mutableState14 = mutableState8;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue19, null, ComposableSingletons$WorkflowsScreenKt.INSTANCE.getLambda$381516670$app_release(), ComposableSingletons$WorkflowsScreenKt.INSTANCE.getLambda$2092167517$app_release(), ComposableLambdaKt.rememberComposableLambda(-492148932, true, new WorkflowsScreenKt$WorkflowsScreen$6$2(coroutineScope, runtime, workflowRunWorkflowsScreen$lambda$28, mutableState10, mutableState4, mutableState14), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1218501915, true, new WorkflowsScreenKt$WorkflowsScreen$6$3(mutableState14), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                    Unit unit115 = Unit.INSTANCE;
                    Unit unit116 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                stepAttemptWorkflowsScreen$lambda$31 = WorkflowsScreen$lambda$31(mutableState9);
                composerStartRestartGroup.startReplaceGroup(-1307796168);
                if (stepAttemptWorkflowsScreen$lambda$31 == null) {
                    function8 = function7;
                } else {
                    composerStartRestartGroup.startReplaceGroup(i8);
                    objRememberedValue17 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                        mutableState12 = mutableState9;
                        objRememberedValue17 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$61$lambda$60$lambda$59(mutableState12);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue17);
                    } else {
                        mutableState12 = mutableState9;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function8 = function7;
                    DialogKt.MikaDialog((Function0) objRememberedValue17, null, ComposableSingletons$WorkflowsScreenKt.INSTANCE.getLambda$1655465896$app_release(), ComposableLambdaKt.rememberComposableLambda(-928850553, true, new WorkflowsScreenKt$WorkflowsScreen$7$2(stepAttemptWorkflowsScreen$lambda$31, function8, mutableState12), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(781800294, true, new WorkflowsScreenKt$WorkflowsScreen$7$3(mutableState12), composerStartRestartGroup, 54), null, null, composerStartRestartGroup, 28038, 98);
                    Unit unit117 = Unit.INSTANCE;
                    Unit unit118 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                pairWorkflowsScreen$lambda$22 = WorkflowsScreen$lambda$22(mutableState6);
                if (pairWorkflowsScreen$lambda$22 != null) {
                    String strComponent3 = pairWorkflowsScreen$lambda$22.component1();
                    final boolean zBooleanValue3 = pairWorkflowsScreen$lambda$22.component2().booleanValue();
                    composerStartRestartGroup.startReplaceGroup(i8);
                    objRememberedValue18 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                        mutableState13 = mutableState6;
                        objRememberedValue18 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$64$lambda$63$lambda$62(mutableState13);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
                    } else {
                        mutableState13 = mutableState6;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue18, null, ComposableLambdaKt.rememberComposableLambda(1877965130, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$8$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i10) {
                            if ((i10 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1877965130, i10, -1, "com.wangzan101.mika.workflow.ui.WorkflowsScreen.<anonymous>.<anonymous> (WorkflowsScreen.kt:189)");
                            }
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(zBooleanValue3 ? R.string.workflow_delete_record : R.string.workflow_delete_template, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-89839796, true, new WorkflowsScreenKt$WorkflowsScreen$8$3(workflowTemplate, coroutineScope, zBooleanValue3, runtime, strComponent3, mutableState10, mutableState4, mutableState13), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1073741389, true, new WorkflowsScreenKt$WorkflowsScreen$8$4(mutableState13), composerStartRestartGroup, 54), null, composerStartRestartGroup, 221574, 74);
                    Unit unit119 = Unit.INSTANCE;
                    Unit unit1110 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function3 = function8;
                function9 = function6;
            }
            scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup2 != null) {
                scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkflowsScreenKt.WorkflowsScreen$lambda$65(runtime, onBack, function3, function9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function3 = function1;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                function4 = function2;
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i3;
            if ((i6 & 1171) == 1170) {
                if (i9 != 0) {
                    function5 = null;
                } else {
                    function5 = function3;
                }
                if (i4 != 0) {
                    function6 = null;
                } else {
                    function6 = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1701430183, i6, -1, "com.wangzan101.mika.workflow.ui.WorkflowsScreen (WorkflowsScreen.kt:35)");
                }
                stateCollectAsState = SnapshotStateKt.collectAsState(runtime.getStore().getData(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState2 = SnapshotStateKt.collectAsState(runtime.getStore().getLoaded(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState3 = SnapshotStateKt.collectAsState(runtime.getSaveError(), null, composerStartRestartGroup, 0, 1);
                Object[] objArr10 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$4$lambda$3();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                function7 = function5;
                mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr10, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                Object[] objArr11 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$8$lambda$7();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr11, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                Object[] objArr12 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$12$lambda$11();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState3 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr12, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState4 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState5 = (MutableState) objRememberedValue5;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState6 = (MutableState) objRememberedValue6;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                mutableState7 = (MutableState) objRememberedValue7;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                mutableState8 = (MutableState) objRememberedValue8;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                mutableState9 = (MutableState) objRememberedValue9;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                mutableState10 = (MutableState) objRememberedValue10;
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller4 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller4);
                    objRememberedValue11 = compositionScopedCoroutineScopeCanceller4;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue11).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ProvidableCompositionLocal<Context> localContext4 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume4 = composerStartRestartGroup.consume(localContext4);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume4;
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChangedInstance = composerStartRestartGroup.changedInstance(runtime);
                workflowsScreenKt$WorkflowsScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    workflowsScreenKt$WorkflowsScreen$1$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$1$1(runtime, mutableState4, null);
                    composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$1$1RememberedValue);
                } else {
                    workflowsScreenKt$WorkflowsScreen$1$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$1$1(runtime, mutableState4, null);
                    composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(runtime, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workflowsScreenKt$WorkflowsScreen$1$1RememberedValue, composerStartRestartGroup, i6 & 14);
                it = WorkflowsScreen$lambda$0(stateCollectAsState).getTemplates().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((WorkflowTemplate) next).getId(), WorkflowsScreen$lambda$5(mutableState)));
                workflowTemplate = (WorkflowTemplate) next;
                it2 = WorkflowsScreen$lambda$0(stateCollectAsState).getRuns().iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!Intrinsics.areEqual(((WorkflowRun) next2).getId(), WorkflowsScreen$lambda$9(mutableState2)));
                workflowRun = (WorkflowRun) next2;
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                boolean zChanged7 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                if ((i6 & 112) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = zChanged7 | z;
                objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                if (z2) {
                    objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$40$lambda$39(onBack, mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                } else {
                    objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$40$lambda$39(onBack, mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                }
                function0 = (Function0) objRememberedValue12;
                composerStartRestartGroup.endReplaceGroup();
                BackHandlerKt.BackHandler(false, function0, composerStartRestartGroup, 0, 1);
                strWorkflowsScreen$lambda$13 = WorkflowsScreen$lambda$13(mutableState3);
                composerStartRestartGroup.startReplaceGroup(-1308073496);
                if (strWorkflowsScreen$lambda$13 != null) {
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(strWorkflowsScreen$lambda$13);
                    objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        Json.Companion companion6 = Json.INSTANCE;
                        companion6.getSerializersModule();
                        objRememberedValue13 = (WorkflowTemplate) companion6.decodeFromString(WorkflowTemplate.INSTANCE.serializer(), strWorkflowsScreen$lambda$13);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                    } else {
                        Json.Companion companion7 = Json.INSTANCE;
                        companion7.getSerializersModule();
                        objRememberedValue13 = (WorkflowTemplate) companion7.decodeFromString(WorkflowTemplate.INSTANCE.serializer(), strWorkflowsScreen$lambda$13);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                    }
                    WorkflowTemplate workflowTemplate5 = (WorkflowTemplate) objRememberedValue13;
                    composerStartRestartGroup.endReplaceGroup();
                    WorkflowStore store4 = runtime.getStore();
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged2 = composerStartRestartGroup.changed(mutableState3);
                    objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2) {
                        objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$43$lambda$42(mutableState3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                    } else {
                        objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$43$lambda$42(mutableState3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                    }
                    Function0 function112 = (Function0) objRememberedValue14;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChanged3 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState3);
                    objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                    if (zChanged3) {
                        objRememberedValue15 = new Function1() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$45$lambda$44(mutableState, mutableState3, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                    } else {
                        objRememberedValue15 = new Function1() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$45$lambda$44(mutableState, mutableState3, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    WorkflowEditor(store4, workflowTemplate5, function112, (Function1) objRememberedValue15, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final Function1 function113 = function6;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$46(runtime, onBack, function7, function113, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                composerStartRestartGroup.endReplaceGroup();
                if (workflowRun != null) {
                    if (workflowTemplate != null) {
                        title = workflowTemplate.getTitle();
                    } else {
                        title = null;
                    }
                } else if (workflowTemplate != null) {
                    title = workflowTemplate.getTitle();
                } else {
                    title = null;
                }
                composerStartRestartGroup.startReplaceGroup(-1308064870);
                if (title == null) {
                    title = StringResources_androidKt.stringResource(R.string.workflows_title, composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup = composerStartRestartGroup;
                PageKt.PageScaffold(title, function0, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1625405248, true, new C18833(coroutineScope, runtime, workflowRun, workflowTemplate, mutableState3, mutableState4, stateCollectAsState2, mutableState10, stateCollectAsState3, function7, mutableState7, mutableState8, context, function6, stateCollectAsState, mutableState5, mutableState9, mutableState6, mutableState, mutableState2), composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                workflowTemplateWorkflowsScreen$lambda$19 = WorkflowsScreen$lambda$19(mutableState5);
                composerStartRestartGroup.startReplaceGroup(-1307842081);
                if (workflowTemplateWorkflowsScreen$lambda$19 == null) {
                    i7 = 0;
                    i8 = 5004770;
                    workflowRuntime = runtime;
                } else {
                    i7 = 0;
                    String strStringResource19 = StringResources_androidKt.stringResource(R.string.workflow_start, composerStartRestartGroup, 0);
                    String strStringResource110 = StringResources_androidKt.stringResource(R.string.workflow_run_input, composerStartRestartGroup, 0);
                    String strStringResource111 = StringResources_androidKt.stringResource(R.string.workflow_start, composerStartRestartGroup, 0);
                    i8 = 5004770;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                        mutableState11 = mutableState5;
                        objRememberedValue16 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$51$lambda$49$lambda$48(mutableState11);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
                    } else {
                        mutableState11 = mutableState5;
                    }
                    Function0 function114 = (Function0) objRememberedValue16;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(runtime) | composerStartRestartGroup.changedInstance(workflowTemplateWorkflowsScreen$lambda$19) | composerStartRestartGroup.changed(mutableState2);
                    workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$4$2$1(runtime, workflowTemplateWorkflowsScreen$lambda$19, mutableState2, mutableState11, null);
                        composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue);
                    } else {
                        workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$4$2$1(runtime, workflowTemplateWorkflowsScreen$lambda$19, mutableState2, mutableState11, null);
                        composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    workflowRuntime = runtime;
                    WorkflowTextDialog(strStringResource19, strStringResource110, "", strStringResource111, true, function114, (Function2) workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue, composerStartRestartGroup, 221568, 0);
                    Unit unit1111 = Unit.INSTANCE;
                    Unit unit1112 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                workflowRunWorkflowsScreen$lambda$25 = WorkflowsScreen$lambda$25(mutableState7);
                composerStartRestartGroup.startReplaceGroup(-1307828510);
                if (workflowRunWorkflowsScreen$lambda$25 != null) {
                    String strStringResource112 = StringResources_androidKt.stringResource(R.string.workflow_mark_done, composerStartRestartGroup, i7);
                    String strStringResource113 = StringResources_androidKt.stringResource(R.string.workflow_result_label, composerStartRestartGroup, i7);
                    current = workflowRunWorkflowsScreen$lambda$25.getCurrent();
                    if (current != null) {
                        result = current.getResult();
                    } else {
                        result = null;
                    }
                    if (result == null) {
                        result = "";
                    }
                    String strStringResource114 = StringResources_androidKt.stringResource(R.string.workflow_continue, composerStartRestartGroup, i7);
                    composerStartRestartGroup.startReplaceGroup(i8);
                    objRememberedValue20 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                        mutableState15 = mutableState7;
                        objRememberedValue20 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$55$lambda$53$lambda$52(mutableState15);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue20);
                    } else {
                        mutableState15 = mutableState7;
                    }
                    Function0 function115 = (Function0) objRememberedValue20;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    zChangedInstance3 = composerStartRestartGroup.changedInstance(workflowRuntime) | composerStartRestartGroup.changedInstance(workflowRunWorkflowsScreen$lambda$25);
                    workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance3) {
                        workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$5$2$1(workflowRuntime, workflowRunWorkflowsScreen$lambda$25, mutableState15, null);
                        composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue);
                    } else {
                        workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$5$2$1(workflowRuntime, workflowRunWorkflowsScreen$lambda$25, mutableState15, null);
                        composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    WorkflowTextDialog(strStringResource112, strStringResource113, result, strStringResource114, false, function115, (Function2) workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue, composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 16);
                    Unit unit1113 = Unit.INSTANCE;
                    Unit unit1114 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                workflowRunWorkflowsScreen$lambda$28 = WorkflowsScreen$lambda$28(mutableState8);
                composerStartRestartGroup.startReplaceGroup(-1307814727);
                if (workflowRunWorkflowsScreen$lambda$28 != null) {
                    composerStartRestartGroup.startReplaceGroup(i8);
                    objRememberedValue19 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                        mutableState14 = mutableState8;
                        objRememberedValue19 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$58$lambda$57$lambda$56(mutableState14);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue19);
                    } else {
                        mutableState14 = mutableState8;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue19, null, ComposableSingletons$WorkflowsScreenKt.INSTANCE.getLambda$381516670$app_release(), ComposableSingletons$WorkflowsScreenKt.INSTANCE.getLambda$2092167517$app_release(), ComposableLambdaKt.rememberComposableLambda(-492148932, true, new WorkflowsScreenKt$WorkflowsScreen$6$2(coroutineScope, runtime, workflowRunWorkflowsScreen$lambda$28, mutableState10, mutableState4, mutableState14), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1218501915, true, new WorkflowsScreenKt$WorkflowsScreen$6$3(mutableState14), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                    Unit unit1115 = Unit.INSTANCE;
                    Unit unit1116 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                stepAttemptWorkflowsScreen$lambda$31 = WorkflowsScreen$lambda$31(mutableState9);
                composerStartRestartGroup.startReplaceGroup(-1307796168);
                if (stepAttemptWorkflowsScreen$lambda$31 == null) {
                    function8 = function7;
                } else {
                    composerStartRestartGroup.startReplaceGroup(i8);
                    objRememberedValue17 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                        mutableState12 = mutableState9;
                        objRememberedValue17 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$61$lambda$60$lambda$59(mutableState12);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue17);
                    } else {
                        mutableState12 = mutableState9;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function8 = function7;
                    DialogKt.MikaDialog((Function0) objRememberedValue17, null, ComposableSingletons$WorkflowsScreenKt.INSTANCE.getLambda$1655465896$app_release(), ComposableLambdaKt.rememberComposableLambda(-928850553, true, new WorkflowsScreenKt$WorkflowsScreen$7$2(stepAttemptWorkflowsScreen$lambda$31, function8, mutableState12), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(781800294, true, new WorkflowsScreenKt$WorkflowsScreen$7$3(mutableState12), composerStartRestartGroup, 54), null, null, composerStartRestartGroup, 28038, 98);
                    Unit unit1117 = Unit.INSTANCE;
                    Unit unit1118 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                pairWorkflowsScreen$lambda$22 = WorkflowsScreen$lambda$22(mutableState6);
                if (pairWorkflowsScreen$lambda$22 != null) {
                    String strComponent4 = pairWorkflowsScreen$lambda$22.component1();
                    final boolean zBooleanValue4 = pairWorkflowsScreen$lambda$22.component2().booleanValue();
                    composerStartRestartGroup.startReplaceGroup(i8);
                    objRememberedValue18 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                        mutableState13 = mutableState6;
                        objRememberedValue18 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$64$lambda$63$lambda$62(mutableState13);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
                    } else {
                        mutableState13 = mutableState6;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue18, null, ComposableLambdaKt.rememberComposableLambda(1877965130, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$8$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i10) {
                            if ((i10 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1877965130, i10, -1, "com.wangzan101.mika.workflow.ui.WorkflowsScreen.<anonymous>.<anonymous> (WorkflowsScreen.kt:189)");
                            }
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(zBooleanValue4 ? R.string.workflow_delete_record : R.string.workflow_delete_template, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-89839796, true, new WorkflowsScreenKt$WorkflowsScreen$8$3(workflowTemplate, coroutineScope, zBooleanValue4, runtime, strComponent4, mutableState10, mutableState4, mutableState13), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1073741389, true, new WorkflowsScreenKt$WorkflowsScreen$8$4(mutableState13), composerStartRestartGroup, 54), null, composerStartRestartGroup, 221574, 74);
                    Unit unit1119 = Unit.INSTANCE;
                    Unit unit11110 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function3 = function8;
                function9 = function6;
            } else {
                if (i9 != 0) {
                    function5 = null;
                } else {
                    function5 = function3;
                }
                if (i4 != 0) {
                    function6 = null;
                } else {
                    function6 = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1701430183, i6, -1, "com.wangzan101.mika.workflow.ui.WorkflowsScreen (WorkflowsScreen.kt:35)");
                }
                stateCollectAsState = SnapshotStateKt.collectAsState(runtime.getStore().getData(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState2 = SnapshotStateKt.collectAsState(runtime.getStore().getLoaded(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState3 = SnapshotStateKt.collectAsState(runtime.getSaveError(), null, composerStartRestartGroup, 0, 1);
                Object[] objArr13 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$4$lambda$3();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                function7 = function5;
                mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr13, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                Object[] objArr14 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$8$lambda$7();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr14, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                Object[] objArr15 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$12$lambda$11();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState3 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr15, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState4 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState5 = (MutableState) objRememberedValue5;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState6 = (MutableState) objRememberedValue6;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                mutableState7 = (MutableState) objRememberedValue7;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                mutableState8 = (MutableState) objRememberedValue8;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                mutableState9 = (MutableState) objRememberedValue9;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                mutableState10 = (MutableState) objRememberedValue10;
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller5 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller5);
                    objRememberedValue11 = compositionScopedCoroutineScopeCanceller5;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue11).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ProvidableCompositionLocal<Context> localContext5 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume5 = composerStartRestartGroup.consume(localContext5);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume5;
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChangedInstance = composerStartRestartGroup.changedInstance(runtime);
                workflowsScreenKt$WorkflowsScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    workflowsScreenKt$WorkflowsScreen$1$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$1$1(runtime, mutableState4, null);
                    composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$1$1RememberedValue);
                } else {
                    workflowsScreenKt$WorkflowsScreen$1$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$1$1(runtime, mutableState4, null);
                    composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(runtime, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workflowsScreenKt$WorkflowsScreen$1$1RememberedValue, composerStartRestartGroup, i6 & 14);
                it = WorkflowsScreen$lambda$0(stateCollectAsState).getTemplates().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((WorkflowTemplate) next).getId(), WorkflowsScreen$lambda$5(mutableState)));
                workflowTemplate = (WorkflowTemplate) next;
                it2 = WorkflowsScreen$lambda$0(stateCollectAsState).getRuns().iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!Intrinsics.areEqual(((WorkflowRun) next2).getId(), WorkflowsScreen$lambda$9(mutableState2)));
                workflowRun = (WorkflowRun) next2;
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                boolean zChanged8 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                if ((i6 & 112) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = zChanged8 | z;
                objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                if (z2) {
                    objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$40$lambda$39(onBack, mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                } else {
                    objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$40$lambda$39(onBack, mutableState2, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                }
                function0 = (Function0) objRememberedValue12;
                composerStartRestartGroup.endReplaceGroup();
                BackHandlerKt.BackHandler(false, function0, composerStartRestartGroup, 0, 1);
                strWorkflowsScreen$lambda$13 = WorkflowsScreen$lambda$13(mutableState3);
                composerStartRestartGroup.startReplaceGroup(-1308073496);
                if (strWorkflowsScreen$lambda$13 != null) {
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(strWorkflowsScreen$lambda$13);
                    objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        Json.Companion companion8 = Json.INSTANCE;
                        companion8.getSerializersModule();
                        objRememberedValue13 = (WorkflowTemplate) companion8.decodeFromString(WorkflowTemplate.INSTANCE.serializer(), strWorkflowsScreen$lambda$13);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                    } else {
                        Json.Companion companion9 = Json.INSTANCE;
                        companion9.getSerializersModule();
                        objRememberedValue13 = (WorkflowTemplate) companion9.decodeFromString(WorkflowTemplate.INSTANCE.serializer(), strWorkflowsScreen$lambda$13);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                    }
                    WorkflowTemplate workflowTemplate6 = (WorkflowTemplate) objRememberedValue13;
                    composerStartRestartGroup.endReplaceGroup();
                    WorkflowStore store5 = runtime.getStore();
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged2 = composerStartRestartGroup.changed(mutableState3);
                    objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2) {
                        objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$43$lambda$42(mutableState3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                    } else {
                        objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$43$lambda$42(mutableState3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                    }
                    Function0 function116 = (Function0) objRememberedValue14;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChanged3 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState3);
                    objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                    if (zChanged3) {
                        objRememberedValue15 = new Function1() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$45$lambda$44(mutableState, mutableState3, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                    } else {
                        objRememberedValue15 = new Function1() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$45$lambda$44(mutableState, mutableState3, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    WorkflowEditor(store5, workflowTemplate6, function116, (Function1) objRememberedValue15, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final Function1 function117 = function6;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$46(runtime, onBack, function7, function117, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                composerStartRestartGroup.endReplaceGroup();
                if (workflowRun != null) {
                    if (workflowTemplate != null) {
                        title = workflowTemplate.getTitle();
                    } else {
                        title = null;
                    }
                } else if (workflowTemplate != null) {
                    title = workflowTemplate.getTitle();
                } else {
                    title = null;
                }
                composerStartRestartGroup.startReplaceGroup(-1308064870);
                if (title == null) {
                    title = StringResources_androidKt.stringResource(R.string.workflows_title, composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup = composerStartRestartGroup;
                PageKt.PageScaffold(title, function0, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1625405248, true, new C18833(coroutineScope, runtime, workflowRun, workflowTemplate, mutableState3, mutableState4, stateCollectAsState2, mutableState10, stateCollectAsState3, function7, mutableState7, mutableState8, context, function6, stateCollectAsState, mutableState5, mutableState9, mutableState6, mutableState, mutableState2), composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                workflowTemplateWorkflowsScreen$lambda$19 = WorkflowsScreen$lambda$19(mutableState5);
                composerStartRestartGroup.startReplaceGroup(-1307842081);
                if (workflowTemplateWorkflowsScreen$lambda$19 == null) {
                    i7 = 0;
                    i8 = 5004770;
                    workflowRuntime = runtime;
                } else {
                    i7 = 0;
                    String strStringResource115 = StringResources_androidKt.stringResource(R.string.workflow_start, composerStartRestartGroup, 0);
                    String strStringResource116 = StringResources_androidKt.stringResource(R.string.workflow_run_input, composerStartRestartGroup, 0);
                    String strStringResource117 = StringResources_androidKt.stringResource(R.string.workflow_start, composerStartRestartGroup, 0);
                    i8 = 5004770;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                        mutableState11 = mutableState5;
                        objRememberedValue16 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$51$lambda$49$lambda$48(mutableState11);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
                    } else {
                        mutableState11 = mutableState5;
                    }
                    Function0 function118 = (Function0) objRememberedValue16;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(runtime) | composerStartRestartGroup.changedInstance(workflowTemplateWorkflowsScreen$lambda$19) | composerStartRestartGroup.changed(mutableState2);
                    workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$4$2$1(runtime, workflowTemplateWorkflowsScreen$lambda$19, mutableState2, mutableState11, null);
                        composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue);
                    } else {
                        workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$4$2$1(runtime, workflowTemplateWorkflowsScreen$lambda$19, mutableState2, mutableState11, null);
                        composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    workflowRuntime = runtime;
                    WorkflowTextDialog(strStringResource115, strStringResource116, "", strStringResource117, true, function118, (Function2) workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue, composerStartRestartGroup, 221568, 0);
                    Unit unit11111 = Unit.INSTANCE;
                    Unit unit11112 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                workflowRunWorkflowsScreen$lambda$25 = WorkflowsScreen$lambda$25(mutableState7);
                composerStartRestartGroup.startReplaceGroup(-1307828510);
                if (workflowRunWorkflowsScreen$lambda$25 != null) {
                    String strStringResource118 = StringResources_androidKt.stringResource(R.string.workflow_mark_done, composerStartRestartGroup, i7);
                    String strStringResource119 = StringResources_androidKt.stringResource(R.string.workflow_result_label, composerStartRestartGroup, i7);
                    current = workflowRunWorkflowsScreen$lambda$25.getCurrent();
                    if (current != null) {
                        result = current.getResult();
                    } else {
                        result = null;
                    }
                    if (result == null) {
                        result = "";
                    }
                    String strStringResource1110 = StringResources_androidKt.stringResource(R.string.workflow_continue, composerStartRestartGroup, i7);
                    composerStartRestartGroup.startReplaceGroup(i8);
                    objRememberedValue20 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                        mutableState15 = mutableState7;
                        objRememberedValue20 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$55$lambda$53$lambda$52(mutableState15);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue20);
                    } else {
                        mutableState15 = mutableState7;
                    }
                    Function0 function119 = (Function0) objRememberedValue20;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    zChangedInstance3 = composerStartRestartGroup.changedInstance(workflowRuntime) | composerStartRestartGroup.changedInstance(workflowRunWorkflowsScreen$lambda$25);
                    workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance3) {
                        workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$5$2$1(workflowRuntime, workflowRunWorkflowsScreen$lambda$25, mutableState15, null);
                        composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue);
                    } else {
                        workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$5$2$1(workflowRuntime, workflowRunWorkflowsScreen$lambda$25, mutableState15, null);
                        composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    WorkflowTextDialog(strStringResource118, strStringResource119, result, strStringResource1110, false, function119, (Function2) workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue, composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 16);
                    Unit unit11113 = Unit.INSTANCE;
                    Unit unit11114 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                workflowRunWorkflowsScreen$lambda$28 = WorkflowsScreen$lambda$28(mutableState8);
                composerStartRestartGroup.startReplaceGroup(-1307814727);
                if (workflowRunWorkflowsScreen$lambda$28 != null) {
                    composerStartRestartGroup.startReplaceGroup(i8);
                    objRememberedValue19 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                        mutableState14 = mutableState8;
                        objRememberedValue19 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$58$lambda$57$lambda$56(mutableState14);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue19);
                    } else {
                        mutableState14 = mutableState8;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue19, null, ComposableSingletons$WorkflowsScreenKt.INSTANCE.getLambda$381516670$app_release(), ComposableSingletons$WorkflowsScreenKt.INSTANCE.getLambda$2092167517$app_release(), ComposableLambdaKt.rememberComposableLambda(-492148932, true, new WorkflowsScreenKt$WorkflowsScreen$6$2(coroutineScope, runtime, workflowRunWorkflowsScreen$lambda$28, mutableState10, mutableState4, mutableState14), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1218501915, true, new WorkflowsScreenKt$WorkflowsScreen$6$3(mutableState14), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                    Unit unit11115 = Unit.INSTANCE;
                    Unit unit11116 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                stepAttemptWorkflowsScreen$lambda$31 = WorkflowsScreen$lambda$31(mutableState9);
                composerStartRestartGroup.startReplaceGroup(-1307796168);
                if (stepAttemptWorkflowsScreen$lambda$31 == null) {
                    function8 = function7;
                } else {
                    composerStartRestartGroup.startReplaceGroup(i8);
                    objRememberedValue17 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                        mutableState12 = mutableState9;
                        objRememberedValue17 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$61$lambda$60$lambda$59(mutableState12);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue17);
                    } else {
                        mutableState12 = mutableState9;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function8 = function7;
                    DialogKt.MikaDialog((Function0) objRememberedValue17, null, ComposableSingletons$WorkflowsScreenKt.INSTANCE.getLambda$1655465896$app_release(), ComposableLambdaKt.rememberComposableLambda(-928850553, true, new WorkflowsScreenKt$WorkflowsScreen$7$2(stepAttemptWorkflowsScreen$lambda$31, function8, mutableState12), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(781800294, true, new WorkflowsScreenKt$WorkflowsScreen$7$3(mutableState12), composerStartRestartGroup, 54), null, null, composerStartRestartGroup, 28038, 98);
                    Unit unit11117 = Unit.INSTANCE;
                    Unit unit11118 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                pairWorkflowsScreen$lambda$22 = WorkflowsScreen$lambda$22(mutableState6);
                if (pairWorkflowsScreen$lambda$22 != null) {
                    String strComponent5 = pairWorkflowsScreen$lambda$22.component1();
                    final boolean zBooleanValue5 = pairWorkflowsScreen$lambda$22.component2().booleanValue();
                    composerStartRestartGroup.startReplaceGroup(i8);
                    objRememberedValue18 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                        mutableState13 = mutableState6;
                        objRememberedValue18 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.WorkflowsScreen$lambda$64$lambda$63$lambda$62(mutableState13);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
                    } else {
                        mutableState13 = mutableState6;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue18, null, ComposableLambdaKt.rememberComposableLambda(1877965130, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$8$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i10) {
                            if ((i10 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1877965130, i10, -1, "com.wangzan101.mika.workflow.ui.WorkflowsScreen.<anonymous>.<anonymous> (WorkflowsScreen.kt:189)");
                            }
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(zBooleanValue5 ? R.string.workflow_delete_record : R.string.workflow_delete_template, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-89839796, true, new WorkflowsScreenKt$WorkflowsScreen$8$3(workflowTemplate, coroutineScope, zBooleanValue5, runtime, strComponent5, mutableState10, mutableState4, mutableState13), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1073741389, true, new WorkflowsScreenKt$WorkflowsScreen$8$4(mutableState13), composerStartRestartGroup, 54), null, composerStartRestartGroup, 221574, 74);
                    Unit unit11119 = Unit.INSTANCE;
                    Unit unit111110 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function3 = function8;
                function9 = function6;
            }
            scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup2 != null) {
                scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkflowsScreenKt.WorkflowsScreen$lambda$65(runtime, onBack, function3, function9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function4 = function2;
        i6 = i3;
        if ((i6 & 1171) == 1170) {
            if (i9 != 0) {
                function5 = null;
            } else {
                function5 = function3;
            }
            if (i4 != 0) {
                function6 = null;
            } else {
                function6 = function4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1701430183, i6, -1, "com.wangzan101.mika.workflow.ui.WorkflowsScreen (WorkflowsScreen.kt:35)");
            }
            stateCollectAsState = SnapshotStateKt.collectAsState(runtime.getStore().getData(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState2 = SnapshotStateKt.collectAsState(runtime.getStore().getLoaded(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState3 = SnapshotStateKt.collectAsState(runtime.getSaveError(), null, composerStartRestartGroup, 0, 1);
            Object[] objArr16 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkflowsScreenKt.WorkflowsScreen$lambda$4$lambda$3();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            function7 = function5;
            mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr16, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            Object[] objArr17 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkflowsScreenKt.WorkflowsScreen$lambda$8$lambda$7();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr17, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
            Object[] objArr18 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkflowsScreenKt.WorkflowsScreen$lambda$12$lambda$11();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState3 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr18, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            mutableState4 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            mutableState5 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            mutableState6 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            mutableState7 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            mutableState8 = (MutableState) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            mutableState9 = (MutableState) objRememberedValue9;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            mutableState10 = (MutableState) objRememberedValue10;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller6 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller6);
                objRememberedValue11 = compositionScopedCoroutineScopeCanceller6;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue11).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<Context> localContext6 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume6 = composerStartRestartGroup.consume(localContext6);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            context = (Context) objConsume6;
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChangedInstance = composerStartRestartGroup.changedInstance(runtime);
            workflowsScreenKt$WorkflowsScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                workflowsScreenKt$WorkflowsScreen$1$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$1$1(runtime, mutableState4, null);
                composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$1$1RememberedValue);
            } else {
                workflowsScreenKt$WorkflowsScreen$1$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$1$1(runtime, mutableState4, null);
                composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(runtime, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workflowsScreenKt$WorkflowsScreen$1$1RememberedValue, composerStartRestartGroup, i6 & 14);
            it = WorkflowsScreen$lambda$0(stateCollectAsState).getTemplates().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((WorkflowTemplate) next).getId(), WorkflowsScreen$lambda$5(mutableState)));
            workflowTemplate = (WorkflowTemplate) next;
            it2 = WorkflowsScreen$lambda$0(stateCollectAsState).getRuns().iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!Intrinsics.areEqual(((WorkflowRun) next2).getId(), WorkflowsScreen$lambda$9(mutableState2)));
            workflowRun = (WorkflowRun) next2;
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChanged9 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
            if ((i6 & 112) == 32) {
                z = true;
            } else {
                z = false;
            }
            z2 = zChanged9 | z;
            objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (z2) {
                objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkflowsScreenKt.WorkflowsScreen$lambda$40$lambda$39(onBack, mutableState2, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
            } else {
                objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkflowsScreenKt.WorkflowsScreen$lambda$40$lambda$39(onBack, mutableState2, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
            }
            function0 = (Function0) objRememberedValue12;
            composerStartRestartGroup.endReplaceGroup();
            BackHandlerKt.BackHandler(false, function0, composerStartRestartGroup, 0, 1);
            strWorkflowsScreen$lambda$13 = WorkflowsScreen$lambda$13(mutableState3);
            composerStartRestartGroup.startReplaceGroup(-1308073496);
            if (strWorkflowsScreen$lambda$13 != null) {
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(strWorkflowsScreen$lambda$13);
                objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    Json.Companion companion10 = Json.INSTANCE;
                    companion10.getSerializersModule();
                    objRememberedValue13 = (WorkflowTemplate) companion10.decodeFromString(WorkflowTemplate.INSTANCE.serializer(), strWorkflowsScreen$lambda$13);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                } else {
                    Json.Companion companion11 = Json.INSTANCE;
                    companion11.getSerializersModule();
                    objRememberedValue13 = (WorkflowTemplate) companion11.decodeFromString(WorkflowTemplate.INSTANCE.serializer(), strWorkflowsScreen$lambda$13);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                }
                WorkflowTemplate workflowTemplate7 = (WorkflowTemplate) objRememberedValue13;
                composerStartRestartGroup.endReplaceGroup();
                WorkflowStore store6 = runtime.getStore();
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged2 = composerStartRestartGroup.changed(mutableState3);
                objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$43$lambda$42(mutableState3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                } else {
                    objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$43$lambda$42(mutableState3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                }
                Function0 function1110 = (Function0) objRememberedValue14;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged3 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState3);
                objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                if (zChanged3) {
                    objRememberedValue15 = new Function1() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$45$lambda$44(mutableState, mutableState3, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                } else {
                    objRememberedValue15 = new Function1() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$45$lambda$44(mutableState, mutableState3, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                }
                composerStartRestartGroup.endReplaceGroup();
                WorkflowEditor(store6, workflowTemplate7, function1110, (Function1) objRememberedValue15, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Function1 function1111 = function6;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$46(runtime, onBack, function7, function1111, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.endReplaceGroup();
            if (workflowRun != null) {
                if (workflowTemplate != null) {
                    title = workflowTemplate.getTitle();
                } else {
                    title = null;
                }
            } else if (workflowTemplate != null) {
                title = workflowTemplate.getTitle();
            } else {
                title = null;
            }
            composerStartRestartGroup.startReplaceGroup(-1308064870);
            if (title == null) {
                title = StringResources_androidKt.stringResource(R.string.workflows_title, composerStartRestartGroup, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup = composerStartRestartGroup;
            PageKt.PageScaffold(title, function0, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1625405248, true, new C18833(coroutineScope, runtime, workflowRun, workflowTemplate, mutableState3, mutableState4, stateCollectAsState2, mutableState10, stateCollectAsState3, function7, mutableState7, mutableState8, context, function6, stateCollectAsState, mutableState5, mutableState9, mutableState6, mutableState, mutableState2), composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            workflowTemplateWorkflowsScreen$lambda$19 = WorkflowsScreen$lambda$19(mutableState5);
            composerStartRestartGroup.startReplaceGroup(-1307842081);
            if (workflowTemplateWorkflowsScreen$lambda$19 == null) {
                i7 = 0;
                i8 = 5004770;
                workflowRuntime = runtime;
            } else {
                i7 = 0;
                String strStringResource1111 = StringResources_androidKt.stringResource(R.string.workflow_start, composerStartRestartGroup, 0);
                String strStringResource1112 = StringResources_androidKt.stringResource(R.string.workflow_run_input, composerStartRestartGroup, 0);
                String strStringResource1113 = StringResources_androidKt.stringResource(R.string.workflow_start, composerStartRestartGroup, 0);
                i8 = 5004770;
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                    mutableState11 = mutableState5;
                    objRememberedValue16 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$51$lambda$49$lambda$48(mutableState11);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
                } else {
                    mutableState11 = mutableState5;
                }
                Function0 function1112 = (Function0) objRememberedValue16;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                zChangedInstance2 = composerStartRestartGroup.changedInstance(runtime) | composerStartRestartGroup.changedInstance(workflowTemplateWorkflowsScreen$lambda$19) | composerStartRestartGroup.changed(mutableState2);
                workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$4$2$1(runtime, workflowTemplateWorkflowsScreen$lambda$19, mutableState2, mutableState11, null);
                    composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue);
                } else {
                    workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$4$2$1(runtime, workflowTemplateWorkflowsScreen$lambda$19, mutableState2, mutableState11, null);
                    composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                workflowRuntime = runtime;
                WorkflowTextDialog(strStringResource1111, strStringResource1112, "", strStringResource1113, true, function1112, (Function2) workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue, composerStartRestartGroup, 221568, 0);
                Unit unit111111 = Unit.INSTANCE;
                Unit unit111112 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            workflowRunWorkflowsScreen$lambda$25 = WorkflowsScreen$lambda$25(mutableState7);
            composerStartRestartGroup.startReplaceGroup(-1307828510);
            if (workflowRunWorkflowsScreen$lambda$25 != null) {
                String strStringResource1114 = StringResources_androidKt.stringResource(R.string.workflow_mark_done, composerStartRestartGroup, i7);
                String strStringResource1115 = StringResources_androidKt.stringResource(R.string.workflow_result_label, composerStartRestartGroup, i7);
                current = workflowRunWorkflowsScreen$lambda$25.getCurrent();
                if (current != null) {
                    result = current.getResult();
                } else {
                    result = null;
                }
                if (result == null) {
                    result = "";
                }
                String strStringResource1116 = StringResources_androidKt.stringResource(R.string.workflow_continue, composerStartRestartGroup, i7);
                composerStartRestartGroup.startReplaceGroup(i8);
                objRememberedValue20 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                    mutableState15 = mutableState7;
                    objRememberedValue20 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$55$lambda$53$lambda$52(mutableState15);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue20);
                } else {
                    mutableState15 = mutableState7;
                }
                Function0 function1113 = (Function0) objRememberedValue20;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                zChangedInstance3 = composerStartRestartGroup.changedInstance(workflowRuntime) | composerStartRestartGroup.changedInstance(workflowRunWorkflowsScreen$lambda$25);
                workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance3) {
                    workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$5$2$1(workflowRuntime, workflowRunWorkflowsScreen$lambda$25, mutableState15, null);
                    composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue);
                } else {
                    workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$5$2$1(workflowRuntime, workflowRunWorkflowsScreen$lambda$25, mutableState15, null);
                    composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                WorkflowTextDialog(strStringResource1114, strStringResource1115, result, strStringResource1116, false, function1113, (Function2) workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue, composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 16);
                Unit unit111113 = Unit.INSTANCE;
                Unit unit111114 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            workflowRunWorkflowsScreen$lambda$28 = WorkflowsScreen$lambda$28(mutableState8);
            composerStartRestartGroup.startReplaceGroup(-1307814727);
            if (workflowRunWorkflowsScreen$lambda$28 != null) {
                composerStartRestartGroup.startReplaceGroup(i8);
                objRememberedValue19 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                    mutableState14 = mutableState8;
                    objRememberedValue19 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$58$lambda$57$lambda$56(mutableState14);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue19);
                } else {
                    mutableState14 = mutableState8;
                }
                composerStartRestartGroup.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue19, null, ComposableSingletons$WorkflowsScreenKt.INSTANCE.getLambda$381516670$app_release(), ComposableSingletons$WorkflowsScreenKt.INSTANCE.getLambda$2092167517$app_release(), ComposableLambdaKt.rememberComposableLambda(-492148932, true, new WorkflowsScreenKt$WorkflowsScreen$6$2(coroutineScope, runtime, workflowRunWorkflowsScreen$lambda$28, mutableState10, mutableState4, mutableState14), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1218501915, true, new WorkflowsScreenKt$WorkflowsScreen$6$3(mutableState14), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                Unit unit111115 = Unit.INSTANCE;
                Unit unit111116 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            stepAttemptWorkflowsScreen$lambda$31 = WorkflowsScreen$lambda$31(mutableState9);
            composerStartRestartGroup.startReplaceGroup(-1307796168);
            if (stepAttemptWorkflowsScreen$lambda$31 == null) {
                function8 = function7;
            } else {
                composerStartRestartGroup.startReplaceGroup(i8);
                objRememberedValue17 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                    mutableState12 = mutableState9;
                    objRememberedValue17 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$61$lambda$60$lambda$59(mutableState12);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue17);
                } else {
                    mutableState12 = mutableState9;
                }
                composerStartRestartGroup.endReplaceGroup();
                function8 = function7;
                DialogKt.MikaDialog((Function0) objRememberedValue17, null, ComposableSingletons$WorkflowsScreenKt.INSTANCE.getLambda$1655465896$app_release(), ComposableLambdaKt.rememberComposableLambda(-928850553, true, new WorkflowsScreenKt$WorkflowsScreen$7$2(stepAttemptWorkflowsScreen$lambda$31, function8, mutableState12), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(781800294, true, new WorkflowsScreenKt$WorkflowsScreen$7$3(mutableState12), composerStartRestartGroup, 54), null, null, composerStartRestartGroup, 28038, 98);
                Unit unit111117 = Unit.INSTANCE;
                Unit unit111118 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            pairWorkflowsScreen$lambda$22 = WorkflowsScreen$lambda$22(mutableState6);
            if (pairWorkflowsScreen$lambda$22 != null) {
                String strComponent6 = pairWorkflowsScreen$lambda$22.component1();
                final boolean zBooleanValue6 = pairWorkflowsScreen$lambda$22.component2().booleanValue();
                composerStartRestartGroup.startReplaceGroup(i8);
                objRememberedValue18 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                    mutableState13 = mutableState6;
                    objRememberedValue18 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$64$lambda$63$lambda$62(mutableState13);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
                } else {
                    mutableState13 = mutableState6;
                }
                composerStartRestartGroup.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue18, null, ComposableLambdaKt.rememberComposableLambda(1877965130, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$8$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i10) {
                        if ((i10 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1877965130, i10, -1, "com.wangzan101.mika.workflow.ui.WorkflowsScreen.<anonymous>.<anonymous> (WorkflowsScreen.kt:189)");
                        }
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(zBooleanValue6 ? R.string.workflow_delete_record : R.string.workflow_delete_template, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-89839796, true, new WorkflowsScreenKt$WorkflowsScreen$8$3(workflowTemplate, coroutineScope, zBooleanValue6, runtime, strComponent6, mutableState10, mutableState4, mutableState13), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1073741389, true, new WorkflowsScreenKt$WorkflowsScreen$8$4(mutableState13), composerStartRestartGroup, 54), null, composerStartRestartGroup, 221574, 74);
                Unit unit111119 = Unit.INSTANCE;
                Unit unit1111110 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function3 = function8;
            function9 = function6;
        } else {
            if (i9 != 0) {
                function5 = null;
            } else {
                function5 = function3;
            }
            if (i4 != 0) {
                function6 = null;
            } else {
                function6 = function4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1701430183, i6, -1, "com.wangzan101.mika.workflow.ui.WorkflowsScreen (WorkflowsScreen.kt:35)");
            }
            stateCollectAsState = SnapshotStateKt.collectAsState(runtime.getStore().getData(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState2 = SnapshotStateKt.collectAsState(runtime.getStore().getLoaded(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState3 = SnapshotStateKt.collectAsState(runtime.getSaveError(), null, composerStartRestartGroup, 0, 1);
            Object[] objArr19 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkflowsScreenKt.WorkflowsScreen$lambda$4$lambda$3();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            function7 = function5;
            mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr19, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            Object[] objArr110 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkflowsScreenKt.WorkflowsScreen$lambda$8$lambda$7();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr110, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
            Object[] objArr111 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkflowsScreenKt.WorkflowsScreen$lambda$12$lambda$11();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState3 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr111, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            mutableState4 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            mutableState5 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            mutableState6 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            mutableState7 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            mutableState8 = (MutableState) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            mutableState9 = (MutableState) objRememberedValue9;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            mutableState10 = (MutableState) objRememberedValue10;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller7 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller7);
                objRememberedValue11 = compositionScopedCoroutineScopeCanceller7;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue11).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<Context> localContext7 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume7 = composerStartRestartGroup.consume(localContext7);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            context = (Context) objConsume7;
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChangedInstance = composerStartRestartGroup.changedInstance(runtime);
            workflowsScreenKt$WorkflowsScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                workflowsScreenKt$WorkflowsScreen$1$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$1$1(runtime, mutableState4, null);
                composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$1$1RememberedValue);
            } else {
                workflowsScreenKt$WorkflowsScreen$1$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$1$1(runtime, mutableState4, null);
                composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(runtime, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workflowsScreenKt$WorkflowsScreen$1$1RememberedValue, composerStartRestartGroup, i6 & 14);
            it = WorkflowsScreen$lambda$0(stateCollectAsState).getTemplates().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((WorkflowTemplate) next).getId(), WorkflowsScreen$lambda$5(mutableState)));
            workflowTemplate = (WorkflowTemplate) next;
            it2 = WorkflowsScreen$lambda$0(stateCollectAsState).getRuns().iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!Intrinsics.areEqual(((WorkflowRun) next2).getId(), WorkflowsScreen$lambda$9(mutableState2)));
            workflowRun = (WorkflowRun) next2;
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChanged10 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
            if ((i6 & 112) == 32) {
                z = true;
            } else {
                z = false;
            }
            z2 = zChanged10 | z;
            objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (z2) {
                objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkflowsScreenKt.WorkflowsScreen$lambda$40$lambda$39(onBack, mutableState2, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
            } else {
                objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkflowsScreenKt.WorkflowsScreen$lambda$40$lambda$39(onBack, mutableState2, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
            }
            function0 = (Function0) objRememberedValue12;
            composerStartRestartGroup.endReplaceGroup();
            BackHandlerKt.BackHandler(false, function0, composerStartRestartGroup, 0, 1);
            strWorkflowsScreen$lambda$13 = WorkflowsScreen$lambda$13(mutableState3);
            composerStartRestartGroup.startReplaceGroup(-1308073496);
            if (strWorkflowsScreen$lambda$13 != null) {
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(strWorkflowsScreen$lambda$13);
                objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    Json.Companion companion12 = Json.INSTANCE;
                    companion12.getSerializersModule();
                    objRememberedValue13 = (WorkflowTemplate) companion12.decodeFromString(WorkflowTemplate.INSTANCE.serializer(), strWorkflowsScreen$lambda$13);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                } else {
                    Json.Companion companion13 = Json.INSTANCE;
                    companion13.getSerializersModule();
                    objRememberedValue13 = (WorkflowTemplate) companion13.decodeFromString(WorkflowTemplate.INSTANCE.serializer(), strWorkflowsScreen$lambda$13);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                }
                WorkflowTemplate workflowTemplate8 = (WorkflowTemplate) objRememberedValue13;
                composerStartRestartGroup.endReplaceGroup();
                WorkflowStore store7 = runtime.getStore();
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged2 = composerStartRestartGroup.changed(mutableState3);
                objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$43$lambda$42(mutableState3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                } else {
                    objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$43$lambda$42(mutableState3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                }
                Function0 function1114 = (Function0) objRememberedValue14;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged3 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState3);
                objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                if (zChanged3) {
                    objRememberedValue15 = new Function1() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$45$lambda$44(mutableState, mutableState3, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                } else {
                    objRememberedValue15 = new Function1() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$45$lambda$44(mutableState, mutableState3, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                }
                composerStartRestartGroup.endReplaceGroup();
                WorkflowEditor(store7, workflowTemplate8, function1114, (Function1) objRememberedValue15, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Function1 function1115 = function6;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$47$lambda$46(runtime, onBack, function7, function1115, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.endReplaceGroup();
            if (workflowRun != null) {
                if (workflowTemplate != null) {
                    title = workflowTemplate.getTitle();
                } else {
                    title = null;
                }
            } else if (workflowTemplate != null) {
                title = workflowTemplate.getTitle();
            } else {
                title = null;
            }
            composerStartRestartGroup.startReplaceGroup(-1308064870);
            if (title == null) {
                title = StringResources_androidKt.stringResource(R.string.workflows_title, composerStartRestartGroup, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup = composerStartRestartGroup;
            PageKt.PageScaffold(title, function0, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1625405248, true, new C18833(coroutineScope, runtime, workflowRun, workflowTemplate, mutableState3, mutableState4, stateCollectAsState2, mutableState10, stateCollectAsState3, function7, mutableState7, mutableState8, context, function6, stateCollectAsState, mutableState5, mutableState9, mutableState6, mutableState, mutableState2), composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            workflowTemplateWorkflowsScreen$lambda$19 = WorkflowsScreen$lambda$19(mutableState5);
            composerStartRestartGroup.startReplaceGroup(-1307842081);
            if (workflowTemplateWorkflowsScreen$lambda$19 == null) {
                i7 = 0;
                i8 = 5004770;
                workflowRuntime = runtime;
            } else {
                i7 = 0;
                String strStringResource1117 = StringResources_androidKt.stringResource(R.string.workflow_start, composerStartRestartGroup, 0);
                String strStringResource1118 = StringResources_androidKt.stringResource(R.string.workflow_run_input, composerStartRestartGroup, 0);
                String strStringResource1119 = StringResources_androidKt.stringResource(R.string.workflow_start, composerStartRestartGroup, 0);
                i8 = 5004770;
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                    mutableState11 = mutableState5;
                    objRememberedValue16 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$51$lambda$49$lambda$48(mutableState11);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
                } else {
                    mutableState11 = mutableState5;
                }
                Function0 function1116 = (Function0) objRememberedValue16;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                zChangedInstance2 = composerStartRestartGroup.changedInstance(runtime) | composerStartRestartGroup.changedInstance(workflowTemplateWorkflowsScreen$lambda$19) | composerStartRestartGroup.changed(mutableState2);
                workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$4$2$1(runtime, workflowTemplateWorkflowsScreen$lambda$19, mutableState2, mutableState11, null);
                    composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue);
                } else {
                    workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$4$2$1(runtime, workflowTemplateWorkflowsScreen$lambda$19, mutableState2, mutableState11, null);
                    composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                workflowRuntime = runtime;
                WorkflowTextDialog(strStringResource1117, strStringResource1118, "", strStringResource1119, true, function1116, (Function2) workflowsScreenKt$WorkflowsScreen$4$2$1RememberedValue, composerStartRestartGroup, 221568, 0);
                Unit unit1111111 = Unit.INSTANCE;
                Unit unit1111112 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            workflowRunWorkflowsScreen$lambda$25 = WorkflowsScreen$lambda$25(mutableState7);
            composerStartRestartGroup.startReplaceGroup(-1307828510);
            if (workflowRunWorkflowsScreen$lambda$25 != null) {
                String strStringResource11110 = StringResources_androidKt.stringResource(R.string.workflow_mark_done, composerStartRestartGroup, i7);
                String strStringResource11111 = StringResources_androidKt.stringResource(R.string.workflow_result_label, composerStartRestartGroup, i7);
                current = workflowRunWorkflowsScreen$lambda$25.getCurrent();
                if (current != null) {
                    result = current.getResult();
                } else {
                    result = null;
                }
                if (result == null) {
                    result = "";
                }
                String strStringResource11112 = StringResources_androidKt.stringResource(R.string.workflow_continue, composerStartRestartGroup, i7);
                composerStartRestartGroup.startReplaceGroup(i8);
                objRememberedValue20 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                    mutableState15 = mutableState7;
                    objRememberedValue20 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$55$lambda$53$lambda$52(mutableState15);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue20);
                } else {
                    mutableState15 = mutableState7;
                }
                Function0 function1117 = (Function0) objRememberedValue20;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                zChangedInstance3 = composerStartRestartGroup.changedInstance(workflowRuntime) | composerStartRestartGroup.changedInstance(workflowRunWorkflowsScreen$lambda$25);
                workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance3) {
                    workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$5$2$1(workflowRuntime, workflowRunWorkflowsScreen$lambda$25, mutableState15, null);
                    composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue);
                } else {
                    workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue = new WorkflowsScreenKt$WorkflowsScreen$5$2$1(workflowRuntime, workflowRunWorkflowsScreen$lambda$25, mutableState15, null);
                    composerStartRestartGroup.updateRememberedValue(workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                WorkflowTextDialog(strStringResource11110, strStringResource11111, result, strStringResource11112, false, function1117, (Function2) workflowsScreenKt$WorkflowsScreen$5$2$1RememberedValue, composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 16);
                Unit unit1111113 = Unit.INSTANCE;
                Unit unit1111114 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            workflowRunWorkflowsScreen$lambda$28 = WorkflowsScreen$lambda$28(mutableState8);
            composerStartRestartGroup.startReplaceGroup(-1307814727);
            if (workflowRunWorkflowsScreen$lambda$28 != null) {
                composerStartRestartGroup.startReplaceGroup(i8);
                objRememberedValue19 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                    mutableState14 = mutableState8;
                    objRememberedValue19 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$58$lambda$57$lambda$56(mutableState14);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue19);
                } else {
                    mutableState14 = mutableState8;
                }
                composerStartRestartGroup.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue19, null, ComposableSingletons$WorkflowsScreenKt.INSTANCE.getLambda$381516670$app_release(), ComposableSingletons$WorkflowsScreenKt.INSTANCE.getLambda$2092167517$app_release(), ComposableLambdaKt.rememberComposableLambda(-492148932, true, new WorkflowsScreenKt$WorkflowsScreen$6$2(coroutineScope, runtime, workflowRunWorkflowsScreen$lambda$28, mutableState10, mutableState4, mutableState14), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1218501915, true, new WorkflowsScreenKt$WorkflowsScreen$6$3(mutableState14), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                Unit unit1111115 = Unit.INSTANCE;
                Unit unit1111116 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            stepAttemptWorkflowsScreen$lambda$31 = WorkflowsScreen$lambda$31(mutableState9);
            composerStartRestartGroup.startReplaceGroup(-1307796168);
            if (stepAttemptWorkflowsScreen$lambda$31 == null) {
                function8 = function7;
            } else {
                composerStartRestartGroup.startReplaceGroup(i8);
                objRememberedValue17 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                    mutableState12 = mutableState9;
                    objRememberedValue17 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$61$lambda$60$lambda$59(mutableState12);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue17);
                } else {
                    mutableState12 = mutableState9;
                }
                composerStartRestartGroup.endReplaceGroup();
                function8 = function7;
                DialogKt.MikaDialog((Function0) objRememberedValue17, null, ComposableSingletons$WorkflowsScreenKt.INSTANCE.getLambda$1655465896$app_release(), ComposableLambdaKt.rememberComposableLambda(-928850553, true, new WorkflowsScreenKt$WorkflowsScreen$7$2(stepAttemptWorkflowsScreen$lambda$31, function8, mutableState12), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(781800294, true, new WorkflowsScreenKt$WorkflowsScreen$7$3(mutableState12), composerStartRestartGroup, 54), null, null, composerStartRestartGroup, 28038, 98);
                Unit unit1111117 = Unit.INSTANCE;
                Unit unit1111118 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            pairWorkflowsScreen$lambda$22 = WorkflowsScreen$lambda$22(mutableState6);
            if (pairWorkflowsScreen$lambda$22 != null) {
                String strComponent7 = pairWorkflowsScreen$lambda$22.component1();
                final boolean zBooleanValue7 = pairWorkflowsScreen$lambda$22.component2().booleanValue();
                composerStartRestartGroup.startReplaceGroup(i8);
                objRememberedValue18 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                    mutableState13 = mutableState6;
                    objRememberedValue18 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowsScreen$lambda$64$lambda$63$lambda$62(mutableState13);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
                } else {
                    mutableState13 = mutableState6;
                }
                composerStartRestartGroup.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue18, null, ComposableLambdaKt.rememberComposableLambda(1877965130, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$8$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i10) {
                        if ((i10 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1877965130, i10, -1, "com.wangzan101.mika.workflow.ui.WorkflowsScreen.<anonymous>.<anonymous> (WorkflowsScreen.kt:189)");
                        }
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(zBooleanValue7 ? R.string.workflow_delete_record : R.string.workflow_delete_template, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-89839796, true, new WorkflowsScreenKt$WorkflowsScreen$8$3(workflowTemplate, coroutineScope, zBooleanValue7, runtime, strComponent7, mutableState10, mutableState4, mutableState13), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1073741389, true, new WorkflowsScreenKt$WorkflowsScreen$8$4(mutableState13), composerStartRestartGroup, 54), null, composerStartRestartGroup, 221574, 74);
                Unit unit1111119 = Unit.INSTANCE;
                Unit unit11111110 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function3 = function8;
            function9 = function6;
        }
        scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkflowsScreenKt.WorkflowsScreen$lambda$65(runtime, onBack, function3, function9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState WorkflowsScreen$lambda$4$lambda$3() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    private static final String WorkflowsScreen$lambda$5(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState WorkflowsScreen$lambda$8$lambda$7() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    private static final String WorkflowsScreen$lambda$9(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState WorkflowsScreen$lambda$12$lambda$11() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    private static final String WorkflowsScreen$lambda$13(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WorkflowProblem WorkflowsScreen$lambda$16(MutableState<WorkflowProblem> mutableState) {
        return mutableState.getValue();
    }

    private static final WorkflowTemplate WorkflowsScreen$lambda$19(MutableState<WorkflowTemplate> mutableState) {
        return mutableState.getValue();
    }

    private static final Pair<String, Boolean> WorkflowsScreen$lambda$22(MutableState<Pair<String, Boolean>> mutableState) {
        return mutableState.getValue();
    }

    private static final WorkflowRun WorkflowsScreen$lambda$25(MutableState<WorkflowRun> mutableState) {
        return mutableState.getValue();
    }

    private static final WorkflowRun WorkflowsScreen$lambda$28(MutableState<WorkflowRun> mutableState) {
        return mutableState.getValue();
    }

    private static final StepAttempt WorkflowsScreen$lambda$31(MutableState<StepAttempt> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean WorkflowsScreen$lambda$34(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WorkflowsScreen$lambda$35(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WorkflowsScreen$perform(CoroutineScope coroutineScope, MutableState<Boolean> mutableState, MutableState<WorkflowProblem> mutableState2, Function0<Unit> function0) {
        if (WorkflowsScreen$lambda$34(mutableState)) {
            return;
        }
        WorkflowsScreen$lambda$35(mutableState, true);
        mutableState2.setValue(null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new WorkflowsScreenKt$WorkflowsScreen$perform$1(function0, mutableState2, mutableState, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkflowsScreen$lambda$40$lambda$39(Function0 function0, MutableState mutableState, MutableState mutableState2) {
        if (WorkflowsScreen$lambda$9(mutableState) != null) {
            mutableState.setValue(null);
        } else if (WorkflowsScreen$lambda$5(mutableState2) != null) {
            mutableState2.setValue(null);
        } else {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkflowsScreen$lambda$47$lambda$43$lambda$42(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkflowsScreen$lambda$47$lambda$45$lambda$44(MutableState mutableState, MutableState mutableState2, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        mutableState2.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkflowsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18833 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $busy$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ State<WorkflowData> $data$delegate;
        final /* synthetic */ MutableState<Pair<String, Boolean>> $deleting$delegate;
        final /* synthetic */ MutableState<String> $editor$delegate;
        final /* synthetic */ MutableState<WorkflowProblem> $error$delegate;
        final /* synthetic */ State<Boolean> $loaded$delegate;
        final /* synthetic */ Function1<String, Unit> $onOpenConversation;
        final /* synthetic */ Function1<String, Unit> $onUseResult;
        final /* synthetic */ MutableState<WorkflowRun> $resolving$delegate;
        final /* synthetic */ MutableState<WorkflowRun> $retrying$delegate;
        final /* synthetic */ WorkflowRun $run;
        final /* synthetic */ WorkflowRuntime $runtime;
        final /* synthetic */ State<Boolean> $saveError$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<String> $selectedRun$delegate;
        final /* synthetic */ MutableState<String> $selectedTemplate$delegate;
        final /* synthetic */ MutableState<WorkflowTemplate> $starting$delegate;
        final /* synthetic */ WorkflowTemplate $template;
        final /* synthetic */ MutableState<StepAttempt> $viewing$delegate;

        /* JADX INFO: renamed from: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$3$WhenMappings */
        /* JADX INFO: compiled from: WorkflowsScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[WorkflowPhase.values().length];
                try {
                    iArr[WorkflowPhase.Active.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[WorkflowPhase.Paused.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[WorkflowPhase.Review.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[WorkflowPhase.Completed.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[WorkflowPhase.Pausing.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        C18833(CoroutineScope coroutineScope, WorkflowRuntime workflowRuntime, WorkflowRun workflowRun, WorkflowTemplate workflowTemplate, MutableState<String> mutableState, MutableState<WorkflowProblem> mutableState2, State<Boolean> state, MutableState<Boolean> mutableState3, State<Boolean> state2, Function1<? super String, Unit> function1, MutableState<WorkflowRun> mutableState4, MutableState<WorkflowRun> mutableState5, Context context, Function1<? super String, Unit> function2, State<WorkflowData> state3, MutableState<WorkflowTemplate> mutableState6, MutableState<StepAttempt> mutableState7, MutableState<Pair<String, Boolean>> mutableState8, MutableState<String> mutableState9, MutableState<String> mutableState10) {
            this.$scope = coroutineScope;
            this.$runtime = workflowRuntime;
            this.$run = workflowRun;
            this.$template = workflowTemplate;
            this.$editor$delegate = mutableState;
            this.$error$delegate = mutableState2;
            this.$loaded$delegate = state;
            this.$busy$delegate = mutableState3;
            this.$saveError$delegate = state2;
            this.$onOpenConversation = function1;
            this.$resolving$delegate = mutableState4;
            this.$retrying$delegate = mutableState5;
            this.$context = context;
            this.$onUseResult = function2;
            this.$data$delegate = state3;
            this.$starting$delegate = mutableState6;
            this.$viewing$delegate = mutableState7;
            this.$deleting$delegate = mutableState8;
            this.$selectedTemplate$delegate = mutableState9;
            this.$selectedRun$delegate = mutableState10;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(final WorkflowRuntime workflowRuntime, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2) {
            WorkflowsScreenKt.WorkflowsScreen$perform(coroutineScope, mutableState, mutableState2, new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$3$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WorkflowsScreenKt.C18833.invoke$lambda$2$lambda$1$lambda$0(workflowRuntime);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(WorkflowRuntime workflowRuntime) {
            workflowRuntime.getStore().load();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(final WorkflowRuntime workflowRuntime, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2) {
            WorkflowsScreenKt.WorkflowsScreen$perform(coroutineScope, mutableState, mutableState2, new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$3$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WorkflowsScreenKt.C18833.invoke$lambda$5$lambda$4$lambda$3(workflowRuntime);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4$lambda$3(WorkflowRuntime workflowRuntime) {
            workflowRuntime.retrySave();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7(final WorkflowRuntime workflowRuntime, final WorkflowRun workflowRun, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2) {
            WorkflowsScreenKt.WorkflowsScreen$perform(coroutineScope, mutableState, mutableState2, new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$3$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WorkflowsScreenKt.C18833.invoke$lambda$8$lambda$7$lambda$6(workflowRuntime, workflowRun);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7$lambda$6(WorkflowRuntime workflowRuntime, WorkflowRun workflowRun) {
            workflowRuntime.getStore().pause(workflowRun.getId());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$10(final WorkflowRuntime workflowRuntime, final WorkflowRun workflowRun, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2) {
            WorkflowsScreenKt.WorkflowsScreen$perform(coroutineScope, mutableState, mutableState2, new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$3$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WorkflowsScreenKt.C18833.invoke$lambda$11$lambda$10$lambda$9(workflowRuntime, workflowRun);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$10$lambda$9(WorkflowRuntime workflowRuntime, WorkflowRun workflowRun) {
            workflowRuntime.resume(workflowRun.getId());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$13$lambda$12(Function1 function1, StepAttempt stepAttempt) {
            function1.invoke(stepAttempt.getConversationId());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$16$lambda$15(WorkflowRun workflowRun, MutableState mutableState) {
            WorkflowsScreenKt.WorkflowsScreen$lambda$26(mutableState, workflowRun);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$17(WorkflowRun workflowRun, MutableState mutableState) {
            WorkflowsScreenKt.WorkflowsScreen$lambda$29(mutableState, workflowRun);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$20$lambda$19(Context context, WorkflowRun workflowRun) {
            MessageMenuKt.copyMessage(context, workflowRun.getResult());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$22$lambda$21(Function1 function1, WorkflowRun workflowRun) {
            function1.invoke(workflowRun.getResult());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$27$lambda$26$lambda$25(WorkflowTemplate workflowTemplate, MutableState mutableState) {
            WorkflowsScreenKt.WorkflowsScreen$lambda$20(mutableState, workflowTemplate);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$3$12, reason: invalid class name */
        /* JADX INFO: compiled from: WorkflowsScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass12 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ WorkflowRun $run;
            final /* synthetic */ MutableState<StepAttempt> $viewing$delegate;

            /* JADX INFO: renamed from: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$3$12$WhenMappings */
            /* JADX INFO: compiled from: WorkflowsScreen.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[AttemptPhase.values().length];
                    try {
                        iArr[AttemptPhase.Done.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[AttemptPhase.Dispatching.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[AttemptPhase.Running.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[AttemptPhase.Review.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            AnonymousClass12(WorkflowRun workflowRun, MutableState<StepAttempt> mutableState) {
                this.$run = workflowRun;
                this.$viewing$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$6$lambda$2$lambda$1$lambda$0(StepAttempt stepAttempt, MutableState mutableState) {
                WorkflowsScreenKt.WorkflowsScreen$lambda$32(mutableState, stepAttempt);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$6$lambda$5$lambda$4$lambda$3(StepAttempt stepAttempt, MutableState mutableState) {
                WorkflowsScreenKt.WorkflowsScreen$lambda$32(mutableState, stepAttempt);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                int i2;
                final MutableState<StepAttempt> mutableState;
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                int i3 = -1;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-420884622, i, -1, "com.wangzan101.mika.workflow.ui.WorkflowsScreen.<anonymous>.<anonymous> (WorkflowsScreen.kt:117)");
                }
                List<WorkflowStep> steps = this.$run.getTemplate().getSteps();
                WorkflowRun workflowRun = this.$run;
                final MutableState<StepAttempt> mutableState2 = this.$viewing$delegate;
                int i4 = 0;
                int i5 = 0;
                for (Object obj : steps) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    List<StepAttempt> list = workflowRun.getAttempts().get(i5);
                    final StepAttempt stepAttempt = (StepAttempt) CollectionsKt.lastOrNull((List) list);
                    ImageVector route = MikaIcons.INSTANCE.getRoute();
                    String str = i6 + ". " + ((WorkflowStep) obj).getTitle();
                    Function0 function0 = null;
                    AttemptPhase phase = stepAttempt != null ? stepAttempt.getPhase() : null;
                    int i7 = phase == null ? i3 : WhenMappings.$EnumSwitchMapping$0[phase.ordinal()];
                    if (i7 == i3) {
                        i2 = R.string.workflow_pending;
                    } else if (i7 == 1) {
                        i2 = R.string.workflow_done;
                    } else if (i7 == 2 || i7 == 3) {
                        i2 = R.string.workflow_running;
                    } else {
                        if (i7 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i2 = R.string.workflow_review;
                    }
                    String strStringResource = StringResources_androidKt.stringResource(i2, composer, i4);
                    int i8 = i5 == 0 ? 1 : i4;
                    composer.startReplaceGroup(-743174998);
                    if (stepAttempt != null) {
                        composer.startReplaceGroup(-1633490746);
                        boolean zChanged = composer.changed(stepAttempt);
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$3$12$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return WorkflowsScreenKt.C18833.AnonymousClass12.invoke$lambda$6$lambda$2$lambda$1$lambda$0(stepAttempt, mutableState2);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        function0 = (Function0) objRememberedValue;
                        composer.endReplaceGroup();
                    }
                    Function0 function1 = function0;
                    composer.endReplaceGroup();
                    MutableState<StepAttempt> mutableState3 = mutableState2;
                    WorkflowRun workflowRun2 = workflowRun;
                    int i9 = i3;
                    RowsKt.m9161ListRowkE2Emc(route, str, strStringResource, i8, 0L, null, null, null, 0L, function1, null, 0, null, null, composer, 6, 0, 15856);
                    Composer composer2 = composer;
                    composer2.startReplaceGroup(-743173322);
                    if (list.size() > 1) {
                        int i10 = 0;
                        for (Object obj2 : CollectionsKt.dropLast(list, 1)) {
                            int i11 = i10 + 1;
                            if (i10 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            final StepAttempt stepAttempt2 = (StepAttempt) obj2;
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.workflow_previous_attempt, new Object[]{Integer.valueOf(i11)}, composer2, 0);
                            composer2.startReplaceGroup(-1633490746);
                            boolean zChanged2 = composer2.changed(stepAttempt2);
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                mutableState = mutableState3;
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$3$12$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return WorkflowsScreenKt.C18833.AnonymousClass12.invoke$lambda$6$lambda$5$lambda$4$lambda$3(stepAttempt2, mutableState);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue2);
                            } else {
                                mutableState = mutableState3;
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(null, strStringResource2, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue2, null, 0, null, null, composer, 6, 0, 15868);
                            composer2 = composer;
                            i10 = i11;
                            mutableState3 = mutableState;
                        }
                    }
                    composer.endReplaceGroup();
                    workflowRun = workflowRun2;
                    i3 = i9;
                    mutableState2 = mutableState3;
                    i5 = i6;
                    i4 = 0;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$29$lambda$28(WorkflowRun workflowRun, MutableState mutableState) {
            WorkflowsScreenKt.WorkflowsScreen$lambda$23(mutableState, TuplesKt.to(workflowRun.getId(), true));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$31$lambda$30(WorkflowTemplate workflowTemplate, MutableState mutableState) {
            WorkflowsScreenKt.WorkflowsScreen$lambda$20(mutableState, workflowTemplate);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$38$lambda$33$lambda$32(WorkflowTemplate workflowTemplate, MutableState mutableState) {
            Json.Companion companion = Json.INSTANCE;
            companion.getSerializersModule();
            WorkflowsScreenKt.WorkflowsScreen$lambda$14(mutableState, companion.encodeToString(WorkflowTemplate.INSTANCE.serializer(), workflowTemplate));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$38$lambda$35$lambda$34(WorkflowTemplate workflowTemplate, MutableState mutableState) {
            Json.Companion companion = Json.INSTANCE;
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            WorkflowTemplate workflowTemplateCopy$default = WorkflowTemplate.copy$default(workflowTemplate, string, 0, null, null, 12, null);
            companion.getSerializersModule();
            WorkflowsScreenKt.WorkflowsScreen$lambda$14(mutableState, companion.encodeToString(WorkflowTemplate.INSTANCE.serializer(), workflowTemplateCopy$default));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$38$lambda$37$lambda$36(WorkflowTemplate workflowTemplate, MutableState mutableState) {
            WorkflowsScreenKt.WorkflowsScreen$lambda$23(mutableState, TuplesKt.to(workflowTemplate.getId(), false));
            return Unit.INSTANCE;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v54 ??, still in use, count: 1, list:
              (r2v54 ?? I:java.lang.Object) from 0x0746: INVOKE (r38v0 ?? I:androidx.compose.runtime.Composer), (r2v54 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:295)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
            */
        public final void invoke(
        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v54 ??, still in use, count: 1, list:
              (r2v54 ?? I:java.lang.Object) from 0x0746: INVOKE (r38v0 ?? I:androidx.compose.runtime.Composer), (r2v54 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:295)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            */
        /*  JADX ERROR: Method generation error
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r37v0 ??
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
            	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$40$lambda$39(MutableState mutableState) {
            Json.Companion companion = Json.INSTANCE;
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            WorkflowTemplate workflowTemplate = new WorkflowTemplate(string, 0, "", CollectionsKt.listOf((Object[]) new WorkflowStep[]{new WorkflowStep((String) null, "", "", 1, (DefaultConstructorMarker) null), new WorkflowStep((String) null, "", "", 1, (DefaultConstructorMarker) null)}));
            companion.getSerializersModule();
            WorkflowsScreenKt.WorkflowsScreen$lambda$14(mutableState, companion.encodeToString(WorkflowTemplate.INSTANCE.serializer(), workflowTemplate));
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$3$18, reason: invalid class name */
        /* JADX INFO: compiled from: WorkflowsScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass18 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ State<WorkflowData> $data$delegate;
            final /* synthetic */ MutableState<String> $selectedTemplate$delegate;

            AnonymousClass18(State<WorkflowData> state, MutableState<String> mutableState) {
                this.$data$delegate = state;
                this.$selectedTemplate$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(WorkflowTemplate workflowTemplate, MutableState mutableState) {
                WorkflowsScreenKt.WorkflowsScreen$lambda$6(mutableState, workflowTemplate.getId());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1931762793, i, -1, "com.wangzan101.mika.workflow.ui.WorkflowsScreen.<anonymous>.<anonymous> (WorkflowsScreen.kt:148)");
                }
                List<WorkflowTemplate> templates = WorkflowsScreenKt.WorkflowsScreen$lambda$0(this.$data$delegate).getTemplates();
                final MutableState<String> mutableState = this.$selectedTemplate$delegate;
                int i2 = 0;
                int i3 = 0;
                for (Object obj : templates) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final WorkflowTemplate workflowTemplate = (WorkflowTemplate) obj;
                    ImageVector route = MikaIcons.INSTANCE.getRoute();
                    String title = workflowTemplate.getTitle();
                    String strStringResource = StringResources_androidKt.stringResource(R.string.workflow_step_count, new Object[]{Integer.valueOf(workflowTemplate.getSteps().size())}, composer, i2);
                    int i5 = i3 == 0 ? 1 : i2;
                    composer.startReplaceGroup(-1633490746);
                    boolean zChanged = composer.changed(mutableState) | composer.changedInstance(workflowTemplate);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$3$18$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.C18833.AnonymousClass18.invoke$lambda$2$lambda$1$lambda$0(workflowTemplate, mutableState);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    RowsKt.m9161ListRowkE2Emc(route, title, strStringResource, i5, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, null, composer, 6, 0, 15856);
                    i3 = i4;
                    mutableState = mutableState;
                    i2 = i2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$3$19, reason: invalid class name */
        /* JADX INFO: compiled from: WorkflowsScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass19 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ State<WorkflowData> $data$delegate;
            final /* synthetic */ MutableState<String> $selectedRun$delegate;

            AnonymousClass19(State<WorkflowData> state, MutableState<String> mutableState) {
                this.$data$delegate = state;
                this.$selectedRun$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(WorkflowRun workflowRun, MutableState mutableState) {
                WorkflowsScreenKt.WorkflowsScreen$lambda$10(mutableState, workflowRun.getId());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(142150592, i, -1, "com.wangzan101.mika.workflow.ui.WorkflowsScreen.<anonymous>.<anonymous> (WorkflowsScreen.kt:154)");
                }
                List<WorkflowRun> runs = WorkflowsScreenKt.WorkflowsScreen$lambda$0(this.$data$delegate).getRuns();
                final MutableState<String> mutableState = this.$selectedRun$delegate;
                int i2 = 0;
                int i3 = 0;
                for (Object obj : runs) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final WorkflowRun workflowRun = (WorkflowRun) obj;
                    ImageVector route = MikaIcons.INSTANCE.getRoute();
                    String title = workflowRun.getTemplate().getTitle();
                    String str = StringResources_androidKt.stringResource(WorkflowsScreenKt.phaseLabel(workflowRun.getPhase()), composer, i2) + " · " + DateFormat.getDateTimeInstance(3, 3).format(new Date(workflowRun.getCreatedAt()));
                    int i5 = i3 == 0 ? 1 : i2;
                    composer.startReplaceGroup(-1633490746);
                    boolean zChanged = composer.changed(mutableState) | composer.changedInstance(workflowRun);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowsScreen$3$19$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkflowsScreenKt.C18833.AnonymousClass19.invoke$lambda$2$lambda$1$lambda$0(workflowRun, mutableState);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    RowsKt.m9161ListRowkE2Emc(route, title, str, i5, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, null, composer, 6, 0, 15856);
                    i3 = i4;
                    mutableState = mutableState;
                    i2 = i2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkflowsScreen$lambda$51$lambda$49$lambda$48(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkflowsScreen$lambda$55$lambda$53$lambda$52(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkflowsScreen$lambda$58$lambda$57$lambda$56(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkflowsScreen$lambda$61$lambda$60$lambda$59(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkflowsScreen$lambda$64$lambda$63$lambda$62(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    private static final void WorkflowEditor(final WorkflowStore workflowStore, final WorkflowTemplate workflowTemplate, final Function0<Unit> function0, final Function1<? super String, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1698197626);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(workflowStore) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(workflowTemplate) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1698197626, i3, -1, "com.wangzan101.mika.workflow.ui.WorkflowEditor (WorkflowsScreen.kt:199)");
            }
            Object[] objArr = {workflowTemplate.getId()};
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(workflowTemplate);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkflowsScreenKt.WorkflowEditor$lambda$67$lambda$66(workflowTemplate);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 0, 6);
            Object[] objArr2 = {workflowTemplate.getId()};
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(workflowTemplate);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkflowsScreenKt.WorkflowEditor$lambda$71$lambda$70(workflowTemplate);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 6);
            String strWorkflowEditor$lambda$72 = WorkflowEditor$lambda$72(mutableState2);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(strWorkflowEditor$lambda$72);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Json.Companion companion = Json.INSTANCE;
                String strWorkflowEditor$lambda$73 = WorkflowEditor$lambda$72(mutableState2);
                companion.getSerializersModule();
                objRememberedValue3 = (List) companion.decodeFromString(new ArrayListSerializer(WorkflowStep.INSTANCE.serializer()), strWorkflowEditor$lambda$73);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            List list = (List) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue6 = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue6).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            int i4 = i3 & 896;
            boolean z = i4 == 256;
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkflowsScreenKt.WorkflowEditor$lambda$82$lambda$81(function0, mutableState3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            composerStartRestartGroup.endReplaceGroup();
            BackHandlerKt.BackHandler(false, (Function0) objRememberedValue7, composerStartRestartGroup, 0, 1);
            String strStringResource = StringResources_androidKt.stringResource(R.string.workflow_edit, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean z2 = i4 == 256;
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkflowsScreenKt.WorkflowEditor$lambda$84$lambda$83(function0, mutableState3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            composerStartRestartGroup.endReplaceGroup();
            PageKt.PageScaffold(strStringResource, (Function0) objRememberedValue8, null, null, null, ComposableLambdaKt.rememberComposableLambda(772923423, true, new AnonymousClass3(mutableState, list, mutableState2, coroutineScope, workflowStore, workflowTemplate, function1, mutableState3, mutableState4), composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkflowsScreenKt.WorkflowEditor$lambda$85(workflowStore, workflowTemplate, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState WorkflowEditor$lambda$67$lambda$66(WorkflowTemplate workflowTemplate) {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(workflowTemplate.getTitle(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String WorkflowEditor$lambda$68(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState WorkflowEditor$lambda$71$lambda$70(WorkflowTemplate workflowTemplate) {
        Json.Companion companion = Json.INSTANCE;
        List<WorkflowStep> steps = workflowTemplate.getSteps();
        companion.getSerializersModule();
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(companion.encodeToString(new ArrayListSerializer(WorkflowStep.INSTANCE.serializer()), steps), null, 2, null);
    }

    private static final String WorkflowEditor$lambda$72(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean WorkflowEditor$lambda$76(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WorkflowEditor$lambda$77(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WorkflowProblem WorkflowEditor$lambda$79(MutableState<WorkflowProblem> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WorkflowEditor$change(MutableState<String> mutableState, MutableState<WorkflowProblem> mutableState2, List<WorkflowStep> list) {
        Json.Companion companion = Json.INSTANCE;
        companion.getSerializersModule();
        mutableState.setValue(companion.encodeToString(new ArrayListSerializer(WorkflowStep.INSTANCE.serializer()), list));
        mutableState2.setValue(null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowEditor$3, reason: invalid class name */
    /* JADX INFO: compiled from: WorkflowsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $busy$delegate;
        final /* synthetic */ MutableState<String> $encoded$delegate;
        final /* synthetic */ MutableState<WorkflowProblem> $error$delegate;
        final /* synthetic */ WorkflowTemplate $initial;
        final /* synthetic */ Function1<String, Unit> $onSaved;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ List<WorkflowStep> $steps;
        final /* synthetic */ WorkflowStore $store;
        final /* synthetic */ MutableState<String> $title$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(MutableState<String> mutableState, List<WorkflowStep> list, MutableState<String> mutableState2, CoroutineScope coroutineScope, WorkflowStore workflowStore, WorkflowTemplate workflowTemplate, Function1<? super String, Unit> function1, MutableState<Boolean> mutableState3, MutableState<WorkflowProblem> mutableState4) {
            this.$title$delegate = mutableState;
            this.$steps = list;
            this.$encoded$delegate = mutableState2;
            this.$scope = coroutineScope;
            this.$store = workflowStore;
            this.$initial = workflowTemplate;
            this.$onSaved = function1;
            this.$busy$delegate = mutableState3;
            this.$error$delegate = mutableState4;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            WorkflowsScreenKt.WorkflowEditor$lambda$69(mutableState, it);
            WorkflowsScreenKt.WorkflowEditor$lambda$80(mutableState2, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$4$lambda$3(List list, WorkflowStep workflowStep, MutableState mutableState, MutableState mutableState2, String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            List<WorkflowStep> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (WorkflowStep workflowStepCopy$default : list2) {
                if (Intrinsics.areEqual(workflowStepCopy$default.getId(), workflowStep.getId())) {
                    workflowStepCopy$default = WorkflowStep.copy$default(workflowStepCopy$default, null, value, null, 5, null);
                }
                arrayList.add(workflowStepCopy$default);
            }
            WorkflowsScreenKt.WorkflowEditor$change(mutableState, mutableState2, arrayList);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$7$lambda$6(List list, WorkflowStep workflowStep, MutableState mutableState, MutableState mutableState2, String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            List<WorkflowStep> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (WorkflowStep workflowStepCopy$default : list2) {
                if (Intrinsics.areEqual(workflowStepCopy$default.getId(), workflowStep.getId())) {
                    workflowStepCopy$default = WorkflowStep.copy$default(workflowStepCopy$default, null, null, value, 3, null);
                }
                arrayList.add(workflowStepCopy$default);
            }
            WorkflowsScreenKt.WorkflowEditor$change(mutableState, mutableState2, arrayList);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$17$lambda$10$lambda$9(List list, int i, MutableState mutableState, MutableState mutableState2) {
            List mutableList = CollectionsKt.toMutableList((Collection) list);
            mutableList.add(i - 1, mutableList.remove(i));
            Unit unit = Unit.INSTANCE;
            WorkflowsScreenKt.WorkflowEditor$change(mutableState, mutableState2, mutableList);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$17$lambda$13$lambda$12(List list, int i, MutableState mutableState, MutableState mutableState2) {
            List mutableList = CollectionsKt.toMutableList((Collection) list);
            mutableList.add(i + 1, mutableList.remove(i));
            Unit unit = Unit.INSTANCE;
            WorkflowsScreenKt.WorkflowEditor$change(mutableState, mutableState2, mutableList);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$17$lambda$16$lambda$15(List list, WorkflowStep workflowStep, MutableState mutableState, MutableState mutableState2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!Intrinsics.areEqual(((WorkflowStep) obj).getId(), workflowStep.getId())) {
                    arrayList.add(obj);
                }
            }
            WorkflowsScreenKt.WorkflowEditor$change(mutableState, mutableState2, arrayList);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$20$lambda$19(List list, MutableState mutableState, MutableState mutableState2) {
            WorkflowsScreenKt.WorkflowEditor$change(mutableState, mutableState2, CollectionsKt.plus((Collection<? extends WorkflowStep>) list, new WorkflowStep((String) null, "", "", 1, (DefaultConstructorMarker) null)));
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope PageScaffold, Composer composer, int i) {
            final MutableState<WorkflowProblem> mutableState;
            final MutableState<WorkflowProblem> mutableState2;
            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(772923423, i, -1, "com.wangzan101.mika.workflow.ui.WorkflowEditor.<anonymous> (WorkflowsScreen.kt:209)");
            }
            String strWorkflowEditor$lambda$68 = WorkflowsScreenKt.WorkflowEditor$lambda$68(this.$title$delegate);
            boolean z = !WorkflowsScreenKt.WorkflowEditor$lambda$76(this.$busy$delegate);
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "workflow-title");
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$title$delegate);
            final MutableState<String> mutableState3 = this.$title$delegate;
            final MutableState<WorkflowProblem> mutableState4 = this.$error$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowEditor$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WorkflowsScreenKt.AnonymousClass3.invoke$lambda$1$lambda$0(mutableState3, mutableState4, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strWorkflowEditor$lambda$68, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag, z, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$WorkflowsScreenKt.INSTANCE.m9490getLambda$1153057451$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1573248, 12582912, 917424);
            Composer composer2 = composer;
            composer2.startReplaceGroup(-249922967);
            final List<WorkflowStep> list = this.$steps;
            final MutableState<String> mutableState5 = this.$encoded$delegate;
            MutableState<Boolean> mutableState6 = this.$busy$delegate;
            final MutableState<WorkflowProblem> mutableState7 = this.$error$delegate;
            int i2 = 0;
            int i3 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final WorkflowStep workflowStep = (WorkflowStep) obj;
                composer2.startMovableGroup(2061056423, workflowStep.getId());
                RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.workflow_step_number, new Object[]{Integer.valueOf(i4)}, composer2, i2), null, composer2, i2, 2);
                String title = workflowStep.getTitle();
                boolean z2 = !WorkflowsScreenKt.WorkflowEditor$lambda$76(mutableState6);
                Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "workflow-step-title-" + i3);
                composer2.startReplaceGroup(-1224400529);
                boolean zChanged2 = composer2.changed(mutableState5) | composer2.changedInstance(list) | composer2.changed(workflowStep);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowEditor$3$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return WorkflowsScreenKt.AnonymousClass3.invoke$lambda$18$lambda$4$lambda$3(list, workflowStep, mutableState5, mutableState7, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                final int i5 = i3;
                MutableState<WorkflowProblem> mutableState8 = mutableState7;
                MutableState<Boolean> mutableState9 = mutableState6;
                final MutableState<String> mutableState10 = mutableState5;
                final List<WorkflowStep> list2 = list;
                TextFieldsKt.MikaTextField(title, (Function1<? super String, Unit>) objRememberedValue2, modifierTestTag2, z2, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$WorkflowsScreenKt.INSTANCE.m9497getLambda$632005238$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1572864, 12582912, 917424);
                String instruction = workflowStep.getInstruction();
                boolean z3 = !WorkflowsScreenKt.WorkflowEditor$lambda$76(mutableState9);
                Modifier modifierTestTag3 = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), "workflow-step-instruction-" + i5);
                composer.startReplaceGroup(-1224400529);
                boolean zChanged3 = composer.changed(mutableState10) | composer.changedInstance(list2) | composer.changed(workflowStep);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState8;
                    objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowEditor$3$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return WorkflowsScreenKt.AnonymousClass3.invoke$lambda$18$lambda$7$lambda$6(list2, workflowStep, mutableState10, mutableState, (String) obj2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                } else {
                    mutableState = mutableState8;
                }
                composer.endReplaceGroup();
                MutableState<WorkflowProblem> mutableState11 = mutableState;
                TextFieldsKt.MikaTextField(instruction, (Function1<? super String, Unit>) objRememberedValue3, modifierTestTag3, z3, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$WorkflowsScreenKt.INSTANCE.getLambda$666235201$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 5, 2, composer, 1572864, 905969664, 262064);
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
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
                composer.startReplaceGroup(-1224400529);
                boolean zChanged4 = composer.changed(mutableState10) | composer.changedInstance(list2) | composer.changed(i5);
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    mutableState2 = mutableState11;
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowEditor$3$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.AnonymousClass3.invoke$lambda$18$lambda$17$lambda$10$lambda$9(list2, i5, mutableState10, mutableState2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                } else {
                    mutableState2 = mutableState11;
                }
                Function0 function0 = (Function0) objRememberedValue4;
                composer.endReplaceGroup();
                final MutableState<WorkflowProblem> mutableState12 = mutableState2;
                ButtonKt.TextButton(function0, null, !WorkflowsScreenKt.WorkflowEditor$lambda$76(mutableState9) && i5 > 0, null, null, null, null, null, null, ComposableSingletons$WorkflowsScreenKt.INSTANCE.m9496getLambda$399643679$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 506);
                composer.startReplaceGroup(-1224400529);
                boolean zChanged5 = composer.changed(mutableState10) | composer.changedInstance(list2) | composer.changed(i5);
                Object objRememberedValue5 = composer.rememberedValue();
                if (zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowEditor$3$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.AnonymousClass3.invoke$lambda$18$lambda$17$lambda$13$lambda$12(list2, i5, mutableState10, mutableState12);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue5);
                }
                Function0 function1 = (Function0) objRememberedValue5;
                composer.endReplaceGroup();
                ButtonKt.TextButton(function1, null, !WorkflowsScreenKt.WorkflowEditor$lambda$76(mutableState9) && i5 < CollectionsKt.getLastIndex(list2), null, null, null, null, null, null, ComposableSingletons$WorkflowsScreenKt.INSTANCE.getLambda$433981080$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 506);
                composer.startReplaceGroup(-1224400529);
                boolean zChanged6 = composer.changed(mutableState10) | composer.changedInstance(list2) | composer.changed(workflowStep);
                Object objRememberedValue6 = composer.rememberedValue();
                if (zChanged6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowEditor$3$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.AnonymousClass3.invoke$lambda$18$lambda$17$lambda$16$lambda$15(list2, workflowStep, mutableState10, mutableState12);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue6);
                }
                Function0 function2 = (Function0) objRememberedValue6;
                composer.endReplaceGroup();
                ButtonKt.TextButton(function2, null, !WorkflowsScreenKt.WorkflowEditor$lambda$76(mutableState9) && list2.size() > 2, null, null, null, null, null, null, ComposableSingletons$WorkflowsScreenKt.INSTANCE.getLambda$295195673$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 506);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endMovableGroup();
                composer2 = composer;
                mutableState7 = mutableState12;
                list = list2;
                mutableState6 = mutableState9;
                i3 = i4;
                i2 = 0;
                mutableState5 = mutableState10;
            }
            Composer composer3 = composer2;
            composer.endReplaceGroup();
            boolean z4 = !WorkflowsScreenKt.WorkflowEditor$lambda$76(this.$busy$delegate) && this.$steps.size() < 8;
            Modifier modifierTestTag4 = TestTagKt.testTag(Modifier.INSTANCE, "workflow-add-step");
            composer3.startReplaceGroup(-1746271574);
            boolean zChanged7 = composer3.changed(this.$encoded$delegate) | composer3.changedInstance(this.$steps);
            final List<WorkflowStep> list3 = this.$steps;
            final MutableState<String> mutableState13 = this.$encoded$delegate;
            final MutableState<WorkflowProblem> mutableState14 = this.$error$delegate;
            Object objRememberedValue7 = composer.rememberedValue();
            if (zChanged7 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowEditor$3$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkflowsScreenKt.AnonymousClass3.invoke$lambda$20$lambda$19(list3, mutableState13, mutableState14);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue7);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue7, modifierTestTag4, z4, null, null, null, null, null, null, ComposableSingletons$WorkflowsScreenKt.INSTANCE.m9491getLambda$1176340798$app_release(), composer, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
            WorkflowProblem workflowProblemWorkflowEditor$lambda$79 = WorkflowsScreenKt.WorkflowEditor$lambda$79(this.$error$delegate);
            composer3.startReplaceGroup(-249867294);
            if (workflowProblemWorkflowEditor$lambda$79 != null) {
                RowsKt.m9157FooterNoteFNF3uiM(WorkflowsScreenKt.workflowError(workflowProblemWorkflowEditor$lambda$79, composer3, 0), null, MikaTheme.INSTANCE.getColors(composer3, 6).getBad(), composer, 0, 2);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            String strStringResource = StringResources_androidKt.stringResource(R.string.save, composer3, 0);
            boolean z5 = !WorkflowsScreenKt.WorkflowEditor$lambda$76(this.$busy$delegate);
            Modifier modifierTestTag5 = TestTagKt.testTag(Modifier.INSTANCE, "workflow-save");
            composer3.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer3.changedInstance(this.$scope) | composer3.changedInstance(this.$store) | composer3.changedInstance(this.$initial) | composer3.changed(this.$title$delegate) | composer3.changedInstance(this.$steps) | composer3.changed(this.$onSaved);
            final CoroutineScope coroutineScope = this.$scope;
            final MutableState<Boolean> mutableState15 = this.$busy$delegate;
            final Function1<String, Unit> function3 = this.$onSaved;
            final WorkflowTemplate workflowTemplate = this.$initial;
            final WorkflowStore workflowStore = this.$store;
            final List<WorkflowStep> list4 = this.$steps;
            final MutableState<String> mutableState16 = this.$title$delegate;
            final MutableState<WorkflowProblem> mutableState17 = this.$error$delegate;
            Object objRememberedValue8 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowEditor$3$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkflowsScreenKt.AnonymousClass3.invoke$lambda$23$lambda$22(coroutineScope, mutableState15, function3, workflowTemplate, workflowStore, list4, mutableState16, mutableState17);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue8);
            }
            composer.endReplaceGroup();
            ControlsKt.MikaButton(strStringResource, (Function0) objRememberedValue8, modifierTestTag5, null, null, z5, composer, 384, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$23$lambda$22(CoroutineScope coroutineScope, MutableState mutableState, Function1 function1, WorkflowTemplate workflowTemplate, WorkflowStore workflowStore, List list, MutableState mutableState2, MutableState mutableState3) {
            WorkflowsScreenKt.WorkflowEditor$lambda$77(mutableState, true);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new WorkflowsScreenKt$WorkflowEditor$3$5$1$1(function1, workflowTemplate, workflowStore, list, mutableState2, mutableState3, mutableState, null), 3, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkflowEditor$lambda$82$lambda$81(Function0 function0, MutableState mutableState) {
        if (!WorkflowEditor$lambda$76(mutableState)) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkflowEditor$lambda$84$lambda$83(Function0 function0, MutableState mutableState) {
        if (!WorkflowEditor$lambda$76(mutableState)) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x015d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0189  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:108:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:111:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:113:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:116:0x0231  */
    /* JADX WARN: Code duplicated, block: B:120:0x023c  */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0097  */
    /* JADX WARN: Code duplicated, block: B:57:0x0099  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00af  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:80:0x00db  */
    /* JADX WARN: Code duplicated, block: B:82:0x00de  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:93:0x0105  */
    /* JADX WARN: Code duplicated, block: B:95:0x010d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0142  */
    private static final void WorkflowTextDialog(final String str, final String str2, final String str3, final String str4, boolean z, final Function0<Unit> function0, final Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function2, Composer composer, final int i, final int i2) {
        int i3;
        boolean z2;
        int i4;
        int i5;
        boolean z3;
        boolean z4;
        Object objRememberedValue;
        Object objRememberedValue2;
        Object objRememberedValue3;
        final MutableState mutableState;
        Object objRememberedValue4;
        boolean z5;
        Object objRememberedValue5;
        final boolean z6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1810894123);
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
            i3 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(str3) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(str4) ? 2048 : 1024;
        }
        int i6 = i2 & 16;
        if (i6 == 0) {
            if ((i & CpioConstants.C_ISBLK) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 16384 : 8192;
            }
            if ((i2 & 32) != 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i4 = 131072;
                } else {
                    i4 = 65536;
                }
                i3 |= i4;
            }
            if ((i2 & 64) != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i5 = 1048576;
                } else {
                    i5 = 524288;
                }
                i3 |= i5;
            }
            if ((599187 & i3) == 599186 || !composerStartRestartGroup.getSkipping()) {
                if (i6 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1810894123, i3, -1, "com.wangzan101.mika.workflow.ui.WorkflowTextDialog (WorkflowsScreen.kt:242)");
                }
                Object[] objArr = new Object[0];
                composerStartRestartGroup.startReplaceGroup(5004770);
                if ((i3 & 896) == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z4 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowTextDialog$lambda$87$lambda$86(str3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                MutableState mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 0, 6);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                MutableState mutableState3 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                    objRememberedValue4 = compositionScopedCoroutineScopeCanceller;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue4).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                if ((i3 & 458752) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (z5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkflowsScreenKt.WorkflowTextDialog$lambda$97$lambda$96(function0, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue5, null, ComposableLambdaKt.rememberComposableLambda(1511427148, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt.WorkflowTextDialog.2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i7) {
                        if ((i7 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1511427148, i7, -1, "com.wangzan101.mika.workflow.ui.WorkflowTextDialog.<anonymous> (WorkflowsScreen.kt:247)");
                        }
                        TextKt.m2375Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1166511403, true, new C18823(mutableState2, mutableState, mutableState3, str2), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(821595658, true, new AnonymousClass4(z3, coroutineScope, function2, mutableState2, mutableState, mutableState3, str4), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(476679913, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt.WorkflowTextDialog.5
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i7) {
                        if ((i7 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(476679913, i7, -1, "com.wangzan101.mika.workflow.ui.WorkflowTextDialog.<anonymous> (WorkflowsScreen.kt:257)");
                        }
                        ButtonKt.TextButton(function0, null, !WorkflowsScreenKt.WorkflowTextDialog$lambda$94(mutableState), null, null, null, null, null, null, ComposableSingletons$WorkflowsScreenKt.INSTANCE.m9494getLambda$160495412$app_release(), composer2, LZMA2Options.DICT_SIZE_MAX, 506);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), null, composerStartRestartGroup, 224640, 66);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z6 = z3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                z6 = z2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkflowsScreenKt.WorkflowTextDialog$lambda$98(str, str2, str3, str4, z6, function0, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= CpioConstants.C_ISBLK;
        z2 = z;
        if ((i2 & 32) != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            if (composerStartRestartGroup.changedInstance(function0)) {
                i4 = 131072;
            } else {
                i4 = 65536;
            }
            i3 |= i4;
        }
        if ((i2 & 64) != 0) {
            i3 |= 1572864;
        } else if ((i & 1572864) == 0) {
            if (composerStartRestartGroup.changedInstance(function2)) {
                i5 = 1048576;
            } else {
                i5 = 524288;
            }
            i3 |= i5;
        }
        if ((599187 & i3) == 599186) {
            if (i6 != 0) {
                z3 = false;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1810894123, i3, -1, "com.wangzan101.mika.workflow.ui.WorkflowTextDialog (WorkflowsScreen.kt:242)");
            }
            Object[] objArr2 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(5004770);
            if ((i3 & 896) == 256) {
                z4 = true;
            } else {
                z4 = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z4) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkflowsScreenKt.WorkflowTextDialog$lambda$87$lambda$86(str3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkflowsScreenKt.WorkflowTextDialog$lambda$87$lambda$86(str3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState4 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 0, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState5 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableState = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller2);
                objRememberedValue4 = compositionScopedCoroutineScopeCanceller2;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope2 = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue4).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            if ((i3 & 458752) == 131072) {
                z5 = true;
            } else {
                z5 = false;
            }
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (z5) {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkflowsScreenKt.WorkflowTextDialog$lambda$97$lambda$96(function0, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            } else {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkflowsScreenKt.WorkflowTextDialog$lambda$97$lambda$96(function0, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composerStartRestartGroup.endReplaceGroup();
            DialogKt.MikaDialog((Function0) objRememberedValue5, null, ComposableLambdaKt.rememberComposableLambda(1511427148, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt.WorkflowTextDialog.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i7) {
                    if ((i7 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1511427148, i7, -1, "com.wangzan101.mika.workflow.ui.WorkflowTextDialog.<anonymous> (WorkflowsScreen.kt:247)");
                    }
                    TextKt.m2375Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1166511403, true, new C18823(mutableState4, mutableState, mutableState5, str2), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(821595658, true, new AnonymousClass4(z3, coroutineScope2, function2, mutableState4, mutableState, mutableState5, str4), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(476679913, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt.WorkflowTextDialog.5
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i7) {
                    if ((i7 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(476679913, i7, -1, "com.wangzan101.mika.workflow.ui.WorkflowTextDialog.<anonymous> (WorkflowsScreen.kt:257)");
                    }
                    ButtonKt.TextButton(function0, null, !WorkflowsScreenKt.WorkflowTextDialog$lambda$94(mutableState), null, null, null, null, null, null, ComposableSingletons$WorkflowsScreenKt.INSTANCE.m9494getLambda$160495412$app_release(), composer2, LZMA2Options.DICT_SIZE_MAX, 506);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, composerStartRestartGroup, 224640, 66);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z6 = z3;
        } else {
            if (i6 != 0) {
                z3 = false;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1810894123, i3, -1, "com.wangzan101.mika.workflow.ui.WorkflowTextDialog (WorkflowsScreen.kt:242)");
            }
            Object[] objArr3 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(5004770);
            if ((i3 & 896) == 256) {
                z4 = true;
            } else {
                z4 = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z4) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkflowsScreenKt.WorkflowTextDialog$lambda$87$lambda$86(str3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkflowsScreenKt.WorkflowTextDialog$lambda$87$lambda$86(str3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState6 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr3, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 0, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState7 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableState = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller3);
                objRememberedValue4 = compositionScopedCoroutineScopeCanceller3;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope3 = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue4).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            if ((i3 & 458752) == 131072) {
                z5 = true;
            } else {
                z5 = false;
            }
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (z5) {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkflowsScreenKt.WorkflowTextDialog$lambda$97$lambda$96(function0, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            } else {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkflowsScreenKt.WorkflowTextDialog$lambda$97$lambda$96(function0, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composerStartRestartGroup.endReplaceGroup();
            DialogKt.MikaDialog((Function0) objRememberedValue5, null, ComposableLambdaKt.rememberComposableLambda(1511427148, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt.WorkflowTextDialog.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i7) {
                    if ((i7 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1511427148, i7, -1, "com.wangzan101.mika.workflow.ui.WorkflowTextDialog.<anonymous> (WorkflowsScreen.kt:247)");
                    }
                    TextKt.m2375Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1166511403, true, new C18823(mutableState6, mutableState, mutableState7, str2), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(821595658, true, new AnonymousClass4(z3, coroutineScope3, function2, mutableState6, mutableState, mutableState7, str4), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(476679913, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt.WorkflowTextDialog.5
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i7) {
                    if ((i7 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(476679913, i7, -1, "com.wangzan101.mika.workflow.ui.WorkflowTextDialog.<anonymous> (WorkflowsScreen.kt:257)");
                    }
                    ButtonKt.TextButton(function0, null, !WorkflowsScreenKt.WorkflowTextDialog$lambda$94(mutableState), null, null, null, null, null, null, ComposableSingletons$WorkflowsScreenKt.INSTANCE.m9494getLambda$160495412$app_release(), composer2, LZMA2Options.DICT_SIZE_MAX, 506);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, composerStartRestartGroup, 224640, 66);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z6 = z3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkflowsScreenKt.WorkflowTextDialog$lambda$98(str, str2, str3, str4, z6, function0, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState WorkflowTextDialog$lambda$87$lambda$86(String str) {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String WorkflowTextDialog$lambda$88(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WorkflowProblem WorkflowTextDialog$lambda$91(MutableState<WorkflowProblem> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean WorkflowTextDialog$lambda$94(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WorkflowTextDialog$lambda$95(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowTextDialog$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkflowsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18823 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $busy$delegate;
        final /* synthetic */ MutableState<WorkflowProblem> $error$delegate;
        final /* synthetic */ String $label;
        final /* synthetic */ MutableState<String> $value$delegate;

        C18823(MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<WorkflowProblem> mutableState3, String str) {
            this.$value$delegate = mutableState;
            this.$busy$delegate = mutableState2;
            this.$error$delegate = mutableState3;
            this.$label = str;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            WorkflowsScreenKt.WorkflowTextDialog$lambda$89(mutableState, it);
            WorkflowsScreenKt.WorkflowTextDialog$lambda$92(mutableState2, null);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1166511403, i, -1, "com.wangzan101.mika.workflow.ui.WorkflowTextDialog.<anonymous> (WorkflowsScreen.kt:248)");
            }
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            final MutableState<String> mutableState = this.$value$delegate;
            MutableState<Boolean> mutableState2 = this.$busy$delegate;
            final MutableState<WorkflowProblem> mutableState3 = this.$error$delegate;
            final String str = this.$label;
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
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            String strWorkflowTextDialog$lambda$88 = WorkflowsScreenKt.WorkflowTextDialog$lambda$88(mutableState);
            boolean z = !WorkflowsScreenKt.WorkflowTextDialog$lambda$94(mutableState2);
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "workflow-dialog-input");
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(mutableState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowTextDialog$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WorkflowsScreenKt.C18823.invoke$lambda$3$lambda$1$lambda$0(mutableState, mutableState3, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strWorkflowTextDialog$lambda$88, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag, z, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-991598293, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowTextDialog$3$1$2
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
                        ComposerKt.traceEventStart(-991598293, i2, -1, "com.wangzan101.mika.workflow.ui.WorkflowTextDialog.<anonymous>.<anonymous>.<anonymous> (WorkflowsScreen.kt:249)");
                    }
                    TextKt.m2375Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 8, 3, composer, 1573248, 905969664, 262064);
            WorkflowProblem workflowProblemWorkflowTextDialog$lambda$91 = WorkflowsScreenKt.WorkflowTextDialog$lambda$91(mutableState3);
            composer.startReplaceGroup(268248408);
            if (workflowProblemWorkflowTextDialog$lambda$91 != null) {
                RowsKt.m9157FooterNoteFNF3uiM(WorkflowsScreenKt.workflowError(workflowProblemWorkflowTextDialog$lambda$91, composer, 0), null, MikaTheme.INSTANCE.getColors(composer, 6).getBad(), composer, 0, 2);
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
    public static final Unit WorkflowTextDialog$lambda$97$lambda$96(Function0 function0, MutableState mutableState) {
        if (!WorkflowTextDialog$lambda$94(mutableState)) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowTextDialog$4, reason: invalid class name */
    /* JADX INFO: compiled from: WorkflowsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ String $action;
        final /* synthetic */ boolean $allowEmpty;
        final /* synthetic */ MutableState<Boolean> $busy$delegate;
        final /* synthetic */ MutableState<WorkflowProblem> $error$delegate;
        final /* synthetic */ Function2<String, Continuation<? super Unit>, Object> $onSave;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<String> $value$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(boolean z, CoroutineScope coroutineScope, Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function2, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<WorkflowProblem> mutableState3, String str) {
            this.$allowEmpty = z;
            this.$scope = coroutineScope;
            this.$onSave = function2;
            this.$value$delegate = mutableState;
            this.$busy$delegate = mutableState2;
            this.$error$delegate = mutableState3;
            this.$action = str;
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
                ComposerKt.traceEventStart(821595658, i, -1, "com.wangzan101.mika.workflow.ui.WorkflowTextDialog.<anonymous> (WorkflowsScreen.kt:253)");
            }
            boolean z = !WorkflowsScreenKt.WorkflowTextDialog$lambda$94(this.$busy$delegate) && (this.$allowEmpty || !StringsKt.isBlank(WorkflowsScreenKt.WorkflowTextDialog$lambda$88(this.$value$delegate)));
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "workflow-dialog-apply");
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$onSave) | composer.changed(this.$value$delegate);
            final CoroutineScope coroutineScope = this.$scope;
            final MutableState<Boolean> mutableState = this.$busy$delegate;
            final Function2<String, Continuation<? super Unit>, Object> function2 = this.$onSave;
            final MutableState<String> mutableState2 = this.$value$delegate;
            final MutableState<WorkflowProblem> mutableState3 = this.$error$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt$WorkflowTextDialog$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkflowsScreenKt.AnonymousClass4.invoke$lambda$1$lambda$0(coroutineScope, mutableState, function2, mutableState2, mutableState3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            final String str = this.$action;
            ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag, z, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(184420333, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.WorkflowsScreenKt.WorkflowTextDialog.4.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                    invoke(rowScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope TextButton, Composer composer2, int i2) {
                    Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(184420333, i2, -1, "com.wangzan101.mika.workflow.ui.WorkflowTextDialog.<anonymous>.<anonymous> (WorkflowsScreen.kt:256)");
                    }
                    TextKt.m2375Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CoroutineScope coroutineScope, MutableState mutableState, Function2 function2, MutableState mutableState2, MutableState mutableState3) {
            WorkflowsScreenKt.WorkflowTextDialog$lambda$95(mutableState, true);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new WorkflowsScreenKt$WorkflowTextDialog$4$1$1$1(function2, mutableState2, mutableState3, mutableState, null), 3, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int phaseLabel(WorkflowPhase workflowPhase) {
        int i = WhenMappings.$EnumSwitchMapping$0[workflowPhase.ordinal()];
        if (i == 1) {
            return R.string.workflow_running;
        }
        if (i == 2) {
            return R.string.workflow_pausing;
        }
        if (i == 3) {
            return R.string.workflow_paused;
        }
        if (i == 4) {
            return R.string.workflow_review;
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return R.string.workflow_done;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String workflowError(WorkflowProblem workflowProblem, Composer composer, int i) {
        int i2;
        composer.startReplaceGroup(338839498);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(338839498, i, -1, "com.wangzan101.mika.workflow.ui.workflowError (WorkflowsScreen.kt:267)");
        }
        switch (WhenMappings.$EnumSwitchMapping$1[workflowProblem.ordinal()]) {
            case 1:
                i2 = R.string.workflow_invalid;
                break;
            case 2:
                i2 = R.string.workflow_full;
                break;
            case 3:
                i2 = R.string.workflow_changed;
                break;
            case 4:
                i2 = R.string.workflow_busy;
                break;
            case 5:
                i2 = R.string.workflow_read_failed;
                break;
            case 6:
                i2 = R.string.recommendations_save_failed;
                break;
            case 7:
                i2 = R.string.workflow_result_too_long;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String strStringResource = StringResources_androidKt.stringResource(i2, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WorkflowData WorkflowsScreen$lambda$0(State<WorkflowData> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean WorkflowsScreen$lambda$1(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean WorkflowsScreen$lambda$2(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WorkflowsScreen$lambda$6(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WorkflowsScreen$lambda$10(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WorkflowsScreen$lambda$14(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WorkflowsScreen$lambda$20(MutableState<WorkflowTemplate> mutableState, WorkflowTemplate workflowTemplate) {
        mutableState.setValue(workflowTemplate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WorkflowsScreen$lambda$23(MutableState<Pair<String, Boolean>> mutableState, Pair<String, Boolean> pair) {
        mutableState.setValue(pair);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WorkflowsScreen$lambda$26(MutableState<WorkflowRun> mutableState, WorkflowRun workflowRun) {
        mutableState.setValue(workflowRun);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WorkflowsScreen$lambda$29(MutableState<WorkflowRun> mutableState, WorkflowRun workflowRun) {
        mutableState.setValue(workflowRun);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WorkflowsScreen$lambda$32(MutableState<StepAttempt> mutableState, StepAttempt stepAttempt) {
        mutableState.setValue(stepAttempt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WorkflowEditor$lambda$69(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WorkflowEditor$lambda$80(MutableState<WorkflowProblem> mutableState, WorkflowProblem workflowProblem) {
        mutableState.setValue(workflowProblem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WorkflowTextDialog$lambda$89(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WorkflowTextDialog$lambda$92(MutableState<WorkflowProblem> mutableState, WorkflowProblem workflowProblem) {
        mutableState.setValue(workflowProblem);
    }
}
