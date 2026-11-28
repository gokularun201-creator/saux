package com.wangzan101.mika.task.ui;

import android.content.Context;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.web.BlobChunks;
import com.wangzan101.mika.chat.ui.ChatCopy;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.settings.RecommendedTask;
import com.wangzan101.mika.settings.RecommendedTaskError;
import com.wangzan101.mika.settings.RecommendedTaskStore;
import com.wangzan101.mika.settings.TaskTemplate;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.ReorderableRowsKt;
import com.wangzan101.mika.ui.components.ReorderableRowsState;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaSize;
import com.wangzan101.mika.ui.theme.MikaTheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: RecommendedTasksScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a_\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005H\u0007¢\u0006\u0002\u0010\u000b\u001a7\u0010\f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0001¢\u0006\u0002\u0010\u0011\u001a\u001b\u0010\u0012\u001a\u00020\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0014\u001a\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017H\u0003¢\u0006\u0002\u0010\u0018\u001a\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0010H\u0002¨\u0006\u001b²\u0006\u0010\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u001dX\u008a\u0084\u0002²\u0006\n\u0010\u001e\u001a\u00020\u001fX\u008a\u0084\u0002²\u0006\f\u0010 \u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002²\u0006\f\u0010!\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002²\u0006\f\u0010\"\u001a\u0004\u0018\u00010\u0017X\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\f\u0010&\u001a\u0004\u0018\u00010\u0017X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020(X\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\f\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\u001fX\u008a\u008e\u0002"}, d2 = {"RecommendedTasksScreen", "", "store", "Lcom/wangzan101/mika/settings/RecommendedTaskStore;", "onBack", "Lkotlin/Function0;", "onPick", "Lkotlin/Function1;", "Lcom/wangzan101/mika/settings/RecommendedTask;", "onOpenChecklists", "onOpenWorkflows", "(Lcom/wangzan101/mika/settings/RecommendedTaskStore;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "RecommendedTaskDialog", "initial", "onDismiss", "seedPrompt", "", "(Lcom/wangzan101/mika/settings/RecommendedTaskStore;Lcom/wangzan101/mika/settings/RecommendedTask;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "DeleteTaskButton", "onClick", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "recommendationError", "error", "Lcom/wangzan101/mika/settings/RecommendedTaskError;", "(Lcom/wangzan101/mika/settings/RecommendedTaskError;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "promptPreview", PageDialog.PROMPT, "app_release", "tasks", "", BlobChunks.UNREADABLE, "", "editing", "deleting", "deleteError", "adding", "resetting", "resetError", "reorderError", TerminalActivity.EXTRA_TITLE, "Landroidx/compose/ui/text/input/TextFieldValue;", "fillIn", "addingField", "fieldName", "saving"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RecommendedTasksScreenKt {

    /* JADX INFO: compiled from: RecommendedTasksScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecommendedTaskError.values().length];
            try {
                iArr[RecommendedTaskError.BlankTitle.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecommendedTaskError.BlankPrompt.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RecommendedTaskError.TooLong.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RecommendedTaskError.TooManyFields.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RecommendedTaskError.TooMany.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RecommendedTaskError.SaveFailed.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[RecommendedTaskError.Unreadable.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeleteTaskButton$lambda$72(Function0 function0, int i, Composer composer, int i2) {
        DeleteTaskButton(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedTaskDialog$lambda$70(RecommendedTaskStore recommendedTaskStore, RecommendedTask recommendedTask, Function0 function0, String str, int i, int i2, Composer composer, int i3) {
        RecommendedTaskDialog(recommendedTaskStore, recommendedTask, function0, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedTasksScreen$lambda$39(RecommendedTaskStore recommendedTaskStore, Function0 function0, Function1 function1, Function0 function2, Function0 function3, int i, int i2, Composer composer, int i3) {
        RecommendedTasksScreen(recommendedTaskStore, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0201  */
    /* JADX WARN: Code duplicated, block: B:103:0x0234  */
    /* JADX WARN: Code duplicated, block: B:107:0x025f A[LOOP:0: B:105:0x0259->B:107:0x025f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:110:0x0282  */
    /* JADX WARN: Code duplicated, block: B:113:0x029f  */
    /* JADX WARN: Code duplicated, block: B:116:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:120:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:122:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:125:0x0365  */
    /* JADX WARN: Code duplicated, block: B:129:0x0375  */
    /* JADX WARN: Code duplicated, block: B:131:0x0388  */
    /* JADX WARN: Code duplicated, block: B:135:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:136:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:138:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:139:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:143:0x0458  */
    /* JADX WARN: Code duplicated, block: B:145:0x0467  */
    /* JADX WARN: Code duplicated, block: B:146:0x0472  */
    /* JADX WARN: Code duplicated, block: B:150:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:154:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0084  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x008b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:79:0x0107  */
    /* JADX WARN: Code duplicated, block: B:82:0x0140  */
    /* JADX WARN: Code duplicated, block: B:85:0x015c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0178  */
    /* JADX WARN: Code duplicated, block: B:91:0x0194  */
    /* JADX WARN: Code duplicated, block: B:94:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:97:0x01d4  */
    public static final void RecommendedTasksScreen(final RecommendedTaskStore store, final Function0<Unit> onBack, Function1<? super RecommendedTask, Unit> function1, Function0<Unit> function0, Function0<Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        Function1<? super RecommendedTask, Unit> function3;
        int i4;
        Function0<Unit> function4;
        int i5;
        int i6;
        Function0<Unit> function5;
        int i7;
        Function1<? super RecommendedTask, Unit> function6;
        Function0<Unit> function7;
        Function0<Unit> function8;
        final Context applicationContext;
        boolean zChanged;
        Object objRememberedValue;
        final MutableState mutableState;
        Object objRememberedValue2;
        MutableState mutableState2;
        Object objRememberedValue3;
        final MutableState mutableState3;
        Object objRememberedValue4;
        final MutableState mutableState4;
        Object objRememberedValue5;
        MutableState mutableState5;
        Object objRememberedValue6;
        MutableState mutableState6;
        Object objRememberedValue7;
        CoroutineScope coroutineScope;
        Object objRememberedValue8;
        final MutableState mutableState7;
        ArrayList arrayList;
        Iterator<T> it;
        Object objRememberedValue9;
        boolean zChangedInstance;
        RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1 recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue;
        CoroutineScope coroutineScope2;
        final ReorderableRowsState reorderableRowsStateRememberReorderableRowsState;
        final MikaColors colors;
        boolean zChangedInstance2;
        Object objRememberedValue10;
        Object objRememberedValue11;
        boolean z;
        RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$9;
        Object objRememberedValue12;
        final MutableState mutableState8;
        int i8;
        Composer composer2;
        int i9;
        final Function1<? super RecommendedTask, Unit> function9;
        final Function0<Unit> function10;
        final Function0<Unit> function11;
        Object objRememberedValue13;
        final MutableState mutableState9;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1357381934);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(store) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        int i10 = i2 & 4;
        if (i10 == 0) {
            if ((i & 384) == 0) {
                function3 = function1;
                i3 |= composerStartRestartGroup.changedInstance(function3) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    function4 = function0;
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & CpioConstants.C_ISBLK) == 0) {
                        function5 = function2;
                        if (composerStartRestartGroup.changedInstance(function5)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    if ((i3 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                        if (i10 != 0) {
                            function6 = null;
                        } else {
                            function6 = function3;
                        }
                        if (i4 != 0) {
                            function7 = null;
                        } else {
                            function7 = function4;
                        }
                        if (i6 != 0) {
                            function8 = null;
                        } else {
                            function8 = function5;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1357381934, i3, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen (RecommendedTasksScreen.kt:62)");
                        }
                        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume = composerStartRestartGroup.consume(localContext);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        applicationContext = ((Context) objConsume).getApplicationContext();
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        zChanged = composerStartRestartGroup.changed(store);
                        Object objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                            store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                                }
                            }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                                }
                            });
                            composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        State stateCollectAsState = SnapshotStateKt.collectAsState(store.getTasks(), null, composerStartRestartGroup, 0, 1);
                        State stateCollectAsState2 = SnapshotStateKt.collectAsState(store.getUnreadable(), null, composerStartRestartGroup, 0, 1);
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableState = (MutableState) objRememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        mutableState2 = (MutableState) objRememberedValue2;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        mutableState3 = (MutableState) objRememberedValue3;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        mutableState4 = (MutableState) objRememberedValue4;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        mutableState5 = (MutableState) objRememberedValue5;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        mutableState6 = (MutableState) objRememberedValue6;
                        composerStartRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                        objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                            composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                            objRememberedValue7 = compositionScopedCoroutineScopeCanceller;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue7).getCoroutineScope();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ScrollState scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                        }
                        mutableState7 = (MutableState) objRememberedValue8;
                        composerStartRestartGroup.endReplaceGroup();
                        List<RecommendedTask> listRecommendedTasksScreen$lambda$3 = RecommendedTasksScreen$lambda$3(stateCollectAsState);
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRecommendedTasksScreen$lambda$3, 10));
                        it = listRecommendedTasksScreen$lambda$3.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((RecommendedTask) it.next()).getId());
                        }
                        ArrayList arrayList2 = arrayList;
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$28$lambda$27(mutableState7);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                        }
                        Function0 function12 = (Function0) objRememberedValue9;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        zChangedInstance = composerStartRestartGroup.changedInstance(store);
                        recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance) {
                            coroutineScope2 = coroutineScope;
                        } else {
                            coroutineScope2 = coroutineScope;
                            if (recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList2, scrollStateRememberScrollState, function12, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                            String strStringResource = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                            Modifier.Companion companion = Modifier.INSTANCE;
                            composerStartRestartGroup.startReplaceGroup(5004770);
                            zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                            objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                            if (!zChangedInstance2 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            PageKt.PageScaffold(strStringResource, onBack, null, scrollStateRememberScrollState, OnGloballyPositionedModifierKt.onGloballyPositioned(companion, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState2, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                            composerStartRestartGroup.startReplaceGroup(1226181815);
                            if (RecommendedTasksScreen$lambda$15(mutableState4) && RecommendedTasksScreen$lambda$6(mutableState) == null) {
                                z = true;
                            } else {
                                RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$6 = RecommendedTasksScreen$lambda$6(mutableState);
                                composerStartRestartGroup.startReplaceGroup(-1633490746);
                                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                z = true;
                                RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$6, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                            composerStartRestartGroup.startReplaceGroup(1226189398);
                            if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                                composer2 = composerStartRestartGroup;
                                i9 = 5004770;
                                i8 = 54;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(r18);
                                objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                                    mutableState8 = mutableState2;
                                    objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                                } else {
                                    mutableState8 = mutableState2;
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                i8 = 54;
                                composer2 = composerStartRestartGroup;
                                i9 = 5004770;
                                DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i11) {
                                        if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                                        }
                                        MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                                        MikaColors mikaColors = colors;
                                        ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                        Modifier.Companion companion2 = Modifier.INSTANCE;
                                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                        ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion2);
                                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                        }
                                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                        ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                                        RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                                        composer3.startReplaceGroup(1732355487);
                                        if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                            TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                                        }
                                        composer3.endReplaceGroup();
                                        ComposerKt.sourceInformationMarkerEnd(composer3);
                                        composer3.endNode();
                                        ComposerKt.sourceInformationMarkerEnd(composer3);
                                        ComposerKt.sourceInformationMarkerEnd(composer3);
                                        ComposerKt.sourceInformationMarkerEnd(composer3);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                                Unit unit = Unit.INSTANCE;
                                Unit unit2 = Unit.INSTANCE;
                            }
                            composer2.endReplaceGroup();
                            if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                                composer2.startReplaceGroup(i9);
                                objRememberedValue13 = composer2.rememberedValue();
                                if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                                    mutableState9 = mutableState5;
                                    objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue13);
                                } else {
                                    mutableState9 = mutableState5;
                                }
                                composer2.endReplaceGroup();
                                DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function9 = function6;
                            function10 = function7;
                            function11 = function8;
                        }
                        recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = new RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1(store, mutableState7, null);
                        composerStartRestartGroup.updateRememberedValue(recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue);
                        composerStartRestartGroup.endReplaceGroup();
                        reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList2, scrollStateRememberScrollState, function12, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                        colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                        objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance2) {
                            objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        } else {
                            objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        PageKt.PageScaffold(strStringResource2, onBack, null, scrollStateRememberScrollState, OnGloballyPositionedModifierKt.onGloballyPositioned(companion2, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState2, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                        composerStartRestartGroup.startReplaceGroup(1226181815);
                        if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                            RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$7 = RecommendedTasksScreen$lambda$6(mutableState);
                            composerStartRestartGroup.startReplaceGroup(-1633490746);
                            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            z = true;
                            RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$7, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                        } else {
                            RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$8 = RecommendedTasksScreen$lambda$6(mutableState);
                            composerStartRestartGroup.startReplaceGroup(-1633490746);
                            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            z = true;
                            RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$8, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                        composerStartRestartGroup.startReplaceGroup(1226189398);
                        if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                            composer2 = composerStartRestartGroup;
                            i9 = 5004770;
                            i8 = 54;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(r18);
                            objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                                mutableState8 = mutableState2;
                                objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                            } else {
                                mutableState8 = mutableState2;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            i8 = 54;
                            composer2 = composerStartRestartGroup;
                            i9 = 5004770;
                            DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i11) {
                                    if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                                    }
                                    MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                                    MikaColors mikaColors = colors;
                                    ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                    Modifier.Companion companion3 = Modifier.INSTANCE;
                                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion3);
                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                                    RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                                    composer3.startReplaceGroup(1732355487);
                                    if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                        TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                                    }
                                    composer3.endReplaceGroup();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                            Unit unit3 = Unit.INSTANCE;
                            Unit unit4 = Unit.INSTANCE;
                        }
                        composer2.endReplaceGroup();
                        if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                            composer2.startReplaceGroup(i9);
                            objRememberedValue13 = composer2.rememberedValue();
                            if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                                mutableState9 = mutableState5;
                                objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue13);
                            } else {
                                mutableState9 = mutableState5;
                            }
                            composer2.endReplaceGroup();
                            DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function9 = function6;
                        function10 = function7;
                        function11 = function8;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        composer2 = composerStartRestartGroup;
                        function9 = function3;
                        function10 = function4;
                        function11 = function5;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$39(store, onBack, function9, function10, function11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= CpioConstants.C_ISBLK;
                function5 = function2;
                if ((i3 & 9363) == 9362) {
                    if (i10 != 0) {
                        function6 = null;
                    } else {
                        function6 = function3;
                    }
                    if (i4 != 0) {
                        function7 = null;
                    } else {
                        function7 = function4;
                    }
                    if (i6 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1357381934, i3, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen (RecommendedTasksScreen.kt:62)");
                    }
                    ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composerStartRestartGroup.consume(localContext2);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    applicationContext = ((Context) objConsume2).getApplicationContext();
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(store);
                    Object objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                            }
                        }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                            }
                        });
                        composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
                    } else {
                        store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                            }
                        }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                            }
                        });
                        composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    State stateCollectAsState3 = SnapshotStateKt.collectAsState(store.getTasks(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState4 = SnapshotStateKt.collectAsState(store.getUnreadable(), null, composerStartRestartGroup, 0, 1);
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableState = (MutableState) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState2 = (MutableState) objRememberedValue2;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    mutableState3 = (MutableState) objRememberedValue3;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    mutableState4 = (MutableState) objRememberedValue4;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    mutableState5 = (MutableState) objRememberedValue5;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    mutableState6 = (MutableState) objRememberedValue6;
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller2);
                        objRememberedValue7 = compositionScopedCoroutineScopeCanceller2;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue7).getCoroutineScope();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ScrollState scrollStateRememberScrollState2 = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    mutableState7 = (MutableState) objRememberedValue8;
                    composerStartRestartGroup.endReplaceGroup();
                    List<RecommendedTask> listRecommendedTasksScreen$lambda$4 = RecommendedTasksScreen$lambda$3(stateCollectAsState3);
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRecommendedTasksScreen$lambda$4, 10));
                    it = listRecommendedTasksScreen$lambda$4.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((RecommendedTask) it.next()).getId());
                    }
                    ArrayList arrayList3 = arrayList;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$28$lambda$27(mutableState7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    Function0 function13 = (Function0) objRememberedValue9;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChangedInstance = composerStartRestartGroup.changedInstance(store);
                    recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        coroutineScope2 = coroutineScope;
                        if (recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList3, scrollStateRememberScrollState2, function13, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                        colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                        String strStringResource3 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                        objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance2) {
                            objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        } else {
                            objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        PageKt.PageScaffold(strStringResource3, onBack, null, scrollStateRememberScrollState2, OnGloballyPositionedModifierKt.onGloballyPositioned(companion3, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState4, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState3, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                        composerStartRestartGroup.startReplaceGroup(1226181815);
                        if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                            RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$10 = RecommendedTasksScreen$lambda$6(mutableState);
                            composerStartRestartGroup.startReplaceGroup(-1633490746);
                            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            z = true;
                            RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$10, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                        } else {
                            RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$11 = RecommendedTasksScreen$lambda$6(mutableState);
                            composerStartRestartGroup.startReplaceGroup(-1633490746);
                            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            z = true;
                            RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$11, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                        composerStartRestartGroup.startReplaceGroup(1226189398);
                        if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                            composer2 = composerStartRestartGroup;
                            i9 = 5004770;
                            i8 = 54;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(r18);
                            objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                                mutableState8 = mutableState2;
                                objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                            } else {
                                mutableState8 = mutableState2;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            i8 = 54;
                            composer2 = composerStartRestartGroup;
                            i9 = 5004770;
                            DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i11) {
                                    if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                                    }
                                    MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                                    MikaColors mikaColors = colors;
                                    ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                    Modifier.Companion companion4 = Modifier.INSTANCE;
                                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion4);
                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                                    RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                                    composer3.startReplaceGroup(1732355487);
                                    if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                        TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                                    }
                                    composer3.endReplaceGroup();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                            Unit unit5 = Unit.INSTANCE;
                            Unit unit6 = Unit.INSTANCE;
                        }
                        composer2.endReplaceGroup();
                        if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                            composer2.startReplaceGroup(i9);
                            objRememberedValue13 = composer2.rememberedValue();
                            if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                                mutableState9 = mutableState5;
                                objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue13);
                            } else {
                                mutableState9 = mutableState5;
                            }
                            composer2.endReplaceGroup();
                            DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function9 = function6;
                        function10 = function7;
                        function11 = function8;
                    } else {
                        coroutineScope2 = coroutineScope;
                    }
                    recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = new RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1(store, mutableState7, null);
                    composerStartRestartGroup.updateRememberedValue(recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue);
                    composerStartRestartGroup.endReplaceGroup();
                    reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList3, scrollStateRememberScrollState2, function13, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    String strStringResource4 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance2) {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    } else {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    PageKt.PageScaffold(strStringResource4, onBack, null, scrollStateRememberScrollState2, OnGloballyPositionedModifierKt.onGloballyPositioned(companion4, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState4, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState3, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                    composerStartRestartGroup.startReplaceGroup(1226181815);
                    if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                        RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$12 = RecommendedTasksScreen$lambda$6(mutableState);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        z = true;
                        RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$12, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                    } else {
                        RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$13 = RecommendedTasksScreen$lambda$6(mutableState);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        z = true;
                        RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$13, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                    composerStartRestartGroup.startReplaceGroup(1226189398);
                    if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                        composer2 = composerStartRestartGroup;
                        i9 = 5004770;
                        i8 = 54;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(r18);
                        objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            mutableState8 = mutableState2;
                            objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                        } else {
                            mutableState8 = mutableState2;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        i8 = 54;
                        composer2 = composerStartRestartGroup;
                        i9 = 5004770;
                        DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i11) {
                                if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                                }
                                MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                                MikaColors mikaColors = colors;
                                ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                Modifier.Companion companion5 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion5);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                                RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                                composer3.startReplaceGroup(1732355487);
                                if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                    TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                                }
                                composer3.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                        Unit unit7 = Unit.INSTANCE;
                        Unit unit8 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                        composer2.startReplaceGroup(i9);
                        objRememberedValue13 = composer2.rememberedValue();
                        if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                            mutableState9 = mutableState5;
                            objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue13);
                        } else {
                            mutableState9 = mutableState5;
                        }
                        composer2.endReplaceGroup();
                        DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function9 = function6;
                    function10 = function7;
                    function11 = function8;
                } else {
                    if (i10 != 0) {
                        function6 = null;
                    } else {
                        function6 = function3;
                    }
                    if (i4 != 0) {
                        function7 = null;
                    } else {
                        function7 = function4;
                    }
                    if (i6 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1357381934, i3, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen (RecommendedTasksScreen.kt:62)");
                    }
                    ProvidableCompositionLocal<Context> localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume3 = composerStartRestartGroup.consume(localContext3);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    applicationContext = ((Context) objConsume3).getApplicationContext();
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(store);
                    Object objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                            }
                        }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                            }
                        });
                        composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
                    } else {
                        store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                            }
                        }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                            }
                        });
                        composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    State stateCollectAsState5 = SnapshotStateKt.collectAsState(store.getTasks(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState6 = SnapshotStateKt.collectAsState(store.getUnreadable(), null, composerStartRestartGroup, 0, 1);
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableState = (MutableState) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState2 = (MutableState) objRememberedValue2;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    mutableState3 = (MutableState) objRememberedValue3;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    mutableState4 = (MutableState) objRememberedValue4;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    mutableState5 = (MutableState) objRememberedValue5;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    mutableState6 = (MutableState) objRememberedValue6;
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller3);
                        objRememberedValue7 = compositionScopedCoroutineScopeCanceller3;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue7).getCoroutineScope();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ScrollState scrollStateRememberScrollState3 = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    mutableState7 = (MutableState) objRememberedValue8;
                    composerStartRestartGroup.endReplaceGroup();
                    List<RecommendedTask> listRecommendedTasksScreen$lambda$5 = RecommendedTasksScreen$lambda$3(stateCollectAsState5);
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRecommendedTasksScreen$lambda$5, 10));
                    it = listRecommendedTasksScreen$lambda$5.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((RecommendedTask) it.next()).getId());
                    }
                    ArrayList arrayList4 = arrayList;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$28$lambda$27(mutableState7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    Function0 function14 = (Function0) objRememberedValue9;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChangedInstance = composerStartRestartGroup.changedInstance(store);
                    recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        coroutineScope2 = coroutineScope;
                        if (recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList4, scrollStateRememberScrollState3, function14, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                        colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                        String strStringResource5 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                        objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance2) {
                            objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        } else {
                            objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        PageKt.PageScaffold(strStringResource5, onBack, null, scrollStateRememberScrollState3, OnGloballyPositionedModifierKt.onGloballyPositioned(companion5, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState6, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState5, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                        composerStartRestartGroup.startReplaceGroup(1226181815);
                        if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                            RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$14 = RecommendedTasksScreen$lambda$6(mutableState);
                            composerStartRestartGroup.startReplaceGroup(-1633490746);
                            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            z = true;
                            RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$14, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                        } else {
                            RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$15 = RecommendedTasksScreen$lambda$6(mutableState);
                            composerStartRestartGroup.startReplaceGroup(-1633490746);
                            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            z = true;
                            RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$15, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                        composerStartRestartGroup.startReplaceGroup(1226189398);
                        if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                            composer2 = composerStartRestartGroup;
                            i9 = 5004770;
                            i8 = 54;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(r18);
                            objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                                mutableState8 = mutableState2;
                                objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                            } else {
                                mutableState8 = mutableState2;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            i8 = 54;
                            composer2 = composerStartRestartGroup;
                            i9 = 5004770;
                            DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i11) {
                                    if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                                    }
                                    MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                                    MikaColors mikaColors = colors;
                                    ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                    Modifier.Companion companion6 = Modifier.INSTANCE;
                                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion6);
                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                                    RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                                    composer3.startReplaceGroup(1732355487);
                                    if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                        TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                                    }
                                    composer3.endReplaceGroup();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                            Unit unit9 = Unit.INSTANCE;
                            Unit unit10 = Unit.INSTANCE;
                        }
                        composer2.endReplaceGroup();
                        if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                            composer2.startReplaceGroup(i9);
                            objRememberedValue13 = composer2.rememberedValue();
                            if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                                mutableState9 = mutableState5;
                                objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue13);
                            } else {
                                mutableState9 = mutableState5;
                            }
                            composer2.endReplaceGroup();
                            DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function9 = function6;
                        function10 = function7;
                        function11 = function8;
                    } else {
                        coroutineScope2 = coroutineScope;
                    }
                    recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = new RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1(store, mutableState7, null);
                    composerStartRestartGroup.updateRememberedValue(recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue);
                    composerStartRestartGroup.endReplaceGroup();
                    reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList4, scrollStateRememberScrollState3, function14, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    String strStringResource6 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                    Modifier.Companion companion6 = Modifier.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance2) {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    } else {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    PageKt.PageScaffold(strStringResource6, onBack, null, scrollStateRememberScrollState3, OnGloballyPositionedModifierKt.onGloballyPositioned(companion6, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState6, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState5, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                    composerStartRestartGroup.startReplaceGroup(1226181815);
                    if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                        RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$16 = RecommendedTasksScreen$lambda$6(mutableState);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        z = true;
                        RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$16, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                    } else {
                        RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$17 = RecommendedTasksScreen$lambda$6(mutableState);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        z = true;
                        RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$17, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                    composerStartRestartGroup.startReplaceGroup(1226189398);
                    if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                        composer2 = composerStartRestartGroup;
                        i9 = 5004770;
                        i8 = 54;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(r18);
                        objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            mutableState8 = mutableState2;
                            objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                        } else {
                            mutableState8 = mutableState2;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        i8 = 54;
                        composer2 = composerStartRestartGroup;
                        i9 = 5004770;
                        DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i11) {
                                if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                                }
                                MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                                MikaColors mikaColors = colors;
                                ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                Modifier.Companion companion7 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion7);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                                RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                                composer3.startReplaceGroup(1732355487);
                                if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                    TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                                }
                                composer3.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                        Unit unit11 = Unit.INSTANCE;
                        Unit unit12 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                        composer2.startReplaceGroup(i9);
                        objRememberedValue13 = composer2.rememberedValue();
                        if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                            mutableState9 = mutableState5;
                            objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue13);
                        } else {
                            mutableState9 = mutableState5;
                        }
                        composer2.endReplaceGroup();
                        DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function9 = function6;
                    function10 = function7;
                    function11 = function8;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$39(store, onBack, function9, function10, function11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function4 = function0;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & CpioConstants.C_ISBLK) == 0) {
                    function5 = function2;
                    if (composerStartRestartGroup.changedInstance(function5)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((i3 & 9363) == 9362) {
                    if (i10 != 0) {
                        function6 = null;
                    } else {
                        function6 = function3;
                    }
                    if (i4 != 0) {
                        function7 = null;
                    } else {
                        function7 = function4;
                    }
                    if (i6 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1357381934, i3, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen (RecommendedTasksScreen.kt:62)");
                    }
                    ProvidableCompositionLocal<Context> localContext4 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume4 = composerStartRestartGroup.consume(localContext4);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    applicationContext = ((Context) objConsume4).getApplicationContext();
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(store);
                    Object objRememberedValue17 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                            }
                        }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                            }
                        });
                        composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
                    } else {
                        store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                            }
                        }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                            }
                        });
                        composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    State stateCollectAsState7 = SnapshotStateKt.collectAsState(store.getTasks(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState8 = SnapshotStateKt.collectAsState(store.getUnreadable(), null, composerStartRestartGroup, 0, 1);
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableState = (MutableState) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState2 = (MutableState) objRememberedValue2;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    mutableState3 = (MutableState) objRememberedValue3;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    mutableState4 = (MutableState) objRememberedValue4;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    mutableState5 = (MutableState) objRememberedValue5;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    mutableState6 = (MutableState) objRememberedValue6;
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller4 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller4);
                        objRememberedValue7 = compositionScopedCoroutineScopeCanceller4;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue7).getCoroutineScope();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ScrollState scrollStateRememberScrollState4 = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    mutableState7 = (MutableState) objRememberedValue8;
                    composerStartRestartGroup.endReplaceGroup();
                    List<RecommendedTask> listRecommendedTasksScreen$lambda$6 = RecommendedTasksScreen$lambda$3(stateCollectAsState7);
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRecommendedTasksScreen$lambda$6, 10));
                    it = listRecommendedTasksScreen$lambda$6.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((RecommendedTask) it.next()).getId());
                    }
                    ArrayList arrayList5 = arrayList;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$28$lambda$27(mutableState7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    Function0 function15 = (Function0) objRememberedValue9;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChangedInstance = composerStartRestartGroup.changedInstance(store);
                    recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        coroutineScope2 = coroutineScope;
                        if (recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList5, scrollStateRememberScrollState4, function15, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                        colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                        String strStringResource7 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                        Modifier.Companion companion7 = Modifier.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                        objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance2) {
                            objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        } else {
                            objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        PageKt.PageScaffold(strStringResource7, onBack, null, scrollStateRememberScrollState4, OnGloballyPositionedModifierKt.onGloballyPositioned(companion7, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState8, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState7, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                        composerStartRestartGroup.startReplaceGroup(1226181815);
                        if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                            RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$18 = RecommendedTasksScreen$lambda$6(mutableState);
                            composerStartRestartGroup.startReplaceGroup(-1633490746);
                            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            z = true;
                            RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$18, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                        } else {
                            RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$19 = RecommendedTasksScreen$lambda$6(mutableState);
                            composerStartRestartGroup.startReplaceGroup(-1633490746);
                            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            z = true;
                            RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$19, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                        composerStartRestartGroup.startReplaceGroup(1226189398);
                        if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                            composer2 = composerStartRestartGroup;
                            i9 = 5004770;
                            i8 = 54;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(r18);
                            objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                                mutableState8 = mutableState2;
                                objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                            } else {
                                mutableState8 = mutableState2;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            i8 = 54;
                            composer2 = composerStartRestartGroup;
                            i9 = 5004770;
                            DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i11) {
                                    if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                                    }
                                    MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                                    MikaColors mikaColors = colors;
                                    ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                    Modifier.Companion companion8 = Modifier.INSTANCE;
                                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion8);
                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                                    RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                                    composer3.startReplaceGroup(1732355487);
                                    if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                        TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                                    }
                                    composer3.endReplaceGroup();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                            Unit unit13 = Unit.INSTANCE;
                            Unit unit14 = Unit.INSTANCE;
                        }
                        composer2.endReplaceGroup();
                        if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                            composer2.startReplaceGroup(i9);
                            objRememberedValue13 = composer2.rememberedValue();
                            if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                                mutableState9 = mutableState5;
                                objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue13);
                            } else {
                                mutableState9 = mutableState5;
                            }
                            composer2.endReplaceGroup();
                            DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function9 = function6;
                        function10 = function7;
                        function11 = function8;
                    } else {
                        coroutineScope2 = coroutineScope;
                    }
                    recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = new RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1(store, mutableState7, null);
                    composerStartRestartGroup.updateRememberedValue(recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue);
                    composerStartRestartGroup.endReplaceGroup();
                    reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList5, scrollStateRememberScrollState4, function15, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    String strStringResource8 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                    Modifier.Companion companion8 = Modifier.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance2) {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    } else {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    PageKt.PageScaffold(strStringResource8, onBack, null, scrollStateRememberScrollState4, OnGloballyPositionedModifierKt.onGloballyPositioned(companion8, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState8, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState7, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                    composerStartRestartGroup.startReplaceGroup(1226181815);
                    if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                        RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$110 = RecommendedTasksScreen$lambda$6(mutableState);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        z = true;
                        RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$110, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                    } else {
                        RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$111 = RecommendedTasksScreen$lambda$6(mutableState);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        z = true;
                        RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$111, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                    composerStartRestartGroup.startReplaceGroup(1226189398);
                    if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                        composer2 = composerStartRestartGroup;
                        i9 = 5004770;
                        i8 = 54;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(r18);
                        objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            mutableState8 = mutableState2;
                            objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                        } else {
                            mutableState8 = mutableState2;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        i8 = 54;
                        composer2 = composerStartRestartGroup;
                        i9 = 5004770;
                        DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i11) {
                                if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                                }
                                MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                                MikaColors mikaColors = colors;
                                ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                Modifier.Companion companion9 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion9);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                                RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                                composer3.startReplaceGroup(1732355487);
                                if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                    TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                                }
                                composer3.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                        Unit unit15 = Unit.INSTANCE;
                        Unit unit16 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                        composer2.startReplaceGroup(i9);
                        objRememberedValue13 = composer2.rememberedValue();
                        if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                            mutableState9 = mutableState5;
                            objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue13);
                        } else {
                            mutableState9 = mutableState5;
                        }
                        composer2.endReplaceGroup();
                        DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function9 = function6;
                    function10 = function7;
                    function11 = function8;
                } else {
                    if (i10 != 0) {
                        function6 = null;
                    } else {
                        function6 = function3;
                    }
                    if (i4 != 0) {
                        function7 = null;
                    } else {
                        function7 = function4;
                    }
                    if (i6 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1357381934, i3, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen (RecommendedTasksScreen.kt:62)");
                    }
                    ProvidableCompositionLocal<Context> localContext5 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume5 = composerStartRestartGroup.consume(localContext5);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    applicationContext = ((Context) objConsume5).getApplicationContext();
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(store);
                    Object objRememberedValue18 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                            }
                        }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                            }
                        });
                        composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
                    } else {
                        store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                            }
                        }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                            }
                        });
                        composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    State stateCollectAsState9 = SnapshotStateKt.collectAsState(store.getTasks(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState10 = SnapshotStateKt.collectAsState(store.getUnreadable(), null, composerStartRestartGroup, 0, 1);
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableState = (MutableState) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState2 = (MutableState) objRememberedValue2;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    mutableState3 = (MutableState) objRememberedValue3;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    mutableState4 = (MutableState) objRememberedValue4;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    mutableState5 = (MutableState) objRememberedValue5;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    mutableState6 = (MutableState) objRememberedValue6;
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller5 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller5);
                        objRememberedValue7 = compositionScopedCoroutineScopeCanceller5;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue7).getCoroutineScope();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ScrollState scrollStateRememberScrollState5 = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    mutableState7 = (MutableState) objRememberedValue8;
                    composerStartRestartGroup.endReplaceGroup();
                    List<RecommendedTask> listRecommendedTasksScreen$lambda$7 = RecommendedTasksScreen$lambda$3(stateCollectAsState9);
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRecommendedTasksScreen$lambda$7, 10));
                    it = listRecommendedTasksScreen$lambda$7.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((RecommendedTask) it.next()).getId());
                    }
                    ArrayList arrayList6 = arrayList;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$28$lambda$27(mutableState7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    Function0 function16 = (Function0) objRememberedValue9;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChangedInstance = composerStartRestartGroup.changedInstance(store);
                    recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        coroutineScope2 = coroutineScope;
                        if (recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList6, scrollStateRememberScrollState5, function16, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                        colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                        String strStringResource9 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                        Modifier.Companion companion9 = Modifier.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                        objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance2) {
                            objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        } else {
                            objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        PageKt.PageScaffold(strStringResource9, onBack, null, scrollStateRememberScrollState5, OnGloballyPositionedModifierKt.onGloballyPositioned(companion9, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState10, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState9, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                        composerStartRestartGroup.startReplaceGroup(1226181815);
                        if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                            RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$112 = RecommendedTasksScreen$lambda$6(mutableState);
                            composerStartRestartGroup.startReplaceGroup(-1633490746);
                            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            z = true;
                            RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$112, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                        } else {
                            RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$113 = RecommendedTasksScreen$lambda$6(mutableState);
                            composerStartRestartGroup.startReplaceGroup(-1633490746);
                            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            z = true;
                            RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$113, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                        composerStartRestartGroup.startReplaceGroup(1226189398);
                        if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                            composer2 = composerStartRestartGroup;
                            i9 = 5004770;
                            i8 = 54;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(r18);
                            objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                                mutableState8 = mutableState2;
                                objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                            } else {
                                mutableState8 = mutableState2;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            i8 = 54;
                            composer2 = composerStartRestartGroup;
                            i9 = 5004770;
                            DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i11) {
                                    if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                                    }
                                    MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                                    MikaColors mikaColors = colors;
                                    ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                    Modifier.Companion companion10 = Modifier.INSTANCE;
                                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion10);
                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                                    RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                                    composer3.startReplaceGroup(1732355487);
                                    if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                        TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                                    }
                                    composer3.endReplaceGroup();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                            Unit unit17 = Unit.INSTANCE;
                            Unit unit18 = Unit.INSTANCE;
                        }
                        composer2.endReplaceGroup();
                        if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                            composer2.startReplaceGroup(i9);
                            objRememberedValue13 = composer2.rememberedValue();
                            if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                                mutableState9 = mutableState5;
                                objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue13);
                            } else {
                                mutableState9 = mutableState5;
                            }
                            composer2.endReplaceGroup();
                            DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function9 = function6;
                        function10 = function7;
                        function11 = function8;
                    } else {
                        coroutineScope2 = coroutineScope;
                    }
                    recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = new RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1(store, mutableState7, null);
                    composerStartRestartGroup.updateRememberedValue(recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue);
                    composerStartRestartGroup.endReplaceGroup();
                    reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList6, scrollStateRememberScrollState5, function16, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    String strStringResource10 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                    Modifier.Companion companion10 = Modifier.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance2) {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    } else {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    PageKt.PageScaffold(strStringResource10, onBack, null, scrollStateRememberScrollState5, OnGloballyPositionedModifierKt.onGloballyPositioned(companion10, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState10, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState9, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                    composerStartRestartGroup.startReplaceGroup(1226181815);
                    if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                        RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$114 = RecommendedTasksScreen$lambda$6(mutableState);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        z = true;
                        RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$114, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                    } else {
                        RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$115 = RecommendedTasksScreen$lambda$6(mutableState);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        z = true;
                        RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$115, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                    composerStartRestartGroup.startReplaceGroup(1226189398);
                    if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                        composer2 = composerStartRestartGroup;
                        i9 = 5004770;
                        i8 = 54;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(r18);
                        objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            mutableState8 = mutableState2;
                            objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                        } else {
                            mutableState8 = mutableState2;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        i8 = 54;
                        composer2 = composerStartRestartGroup;
                        i9 = 5004770;
                        DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i11) {
                                if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                                }
                                MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                                MikaColors mikaColors = colors;
                                ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                Modifier.Companion companion11 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion11);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                                RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                                composer3.startReplaceGroup(1732355487);
                                if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                    TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                                }
                                composer3.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                        Unit unit19 = Unit.INSTANCE;
                        Unit unit110 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                        composer2.startReplaceGroup(i9);
                        objRememberedValue13 = composer2.rememberedValue();
                        if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                            mutableState9 = mutableState5;
                            objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue13);
                        } else {
                            mutableState9 = mutableState5;
                        }
                        composer2.endReplaceGroup();
                        DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function9 = function6;
                    function10 = function7;
                    function11 = function8;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$39(store, onBack, function9, function10, function11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= CpioConstants.C_ISBLK;
            function5 = function2;
            if ((i3 & 9363) == 9362) {
                if (i10 != 0) {
                    function6 = null;
                } else {
                    function6 = function3;
                }
                if (i4 != 0) {
                    function7 = null;
                } else {
                    function7 = function4;
                }
                if (i6 != 0) {
                    function8 = null;
                } else {
                    function8 = function5;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1357381934, i3, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen (RecommendedTasksScreen.kt:62)");
                }
                ProvidableCompositionLocal<Context> localContext6 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume6 = composerStartRestartGroup.consume(localContext6);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                applicationContext = ((Context) objConsume6).getApplicationContext();
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(store);
                Object objRememberedValue19 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                        }
                    }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
                } else {
                    store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                        }
                    }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
                }
                composerStartRestartGroup.endReplaceGroup();
                State stateCollectAsState11 = SnapshotStateKt.collectAsState(store.getTasks(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState12 = SnapshotStateKt.collectAsState(store.getUnreadable(), null, composerStartRestartGroup, 0, 1);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState2 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState3 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState4 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState5 = (MutableState) objRememberedValue5;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState6 = (MutableState) objRememberedValue6;
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller6 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller6);
                    objRememberedValue7 = compositionScopedCoroutineScopeCanceller6;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue7).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ScrollState scrollStateRememberScrollState6 = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                mutableState7 = (MutableState) objRememberedValue8;
                composerStartRestartGroup.endReplaceGroup();
                List<RecommendedTask> listRecommendedTasksScreen$lambda$8 = RecommendedTasksScreen$lambda$3(stateCollectAsState11);
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRecommendedTasksScreen$lambda$8, 10));
                it = listRecommendedTasksScreen$lambda$8.iterator();
                while (it.hasNext()) {
                    arrayList.add(((RecommendedTask) it.next()).getId());
                }
                ArrayList arrayList7 = arrayList;
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$28$lambda$27(mutableState7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                Function0 function17 = (Function0) objRememberedValue9;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChangedInstance = composerStartRestartGroup.changedInstance(store);
                recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    coroutineScope2 = coroutineScope;
                    if (recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList7, scrollStateRememberScrollState6, function17, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    String strStringResource11 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                    Modifier.Companion companion11 = Modifier.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance2) {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    } else {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    PageKt.PageScaffold(strStringResource11, onBack, null, scrollStateRememberScrollState6, OnGloballyPositionedModifierKt.onGloballyPositioned(companion11, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState12, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState11, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                    composerStartRestartGroup.startReplaceGroup(1226181815);
                    if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                        RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$116 = RecommendedTasksScreen$lambda$6(mutableState);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        z = true;
                        RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$116, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                    } else {
                        RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$117 = RecommendedTasksScreen$lambda$6(mutableState);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        z = true;
                        RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$117, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                    composerStartRestartGroup.startReplaceGroup(1226189398);
                    if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                        composer2 = composerStartRestartGroup;
                        i9 = 5004770;
                        i8 = 54;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(r18);
                        objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            mutableState8 = mutableState2;
                            objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                        } else {
                            mutableState8 = mutableState2;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        i8 = 54;
                        composer2 = composerStartRestartGroup;
                        i9 = 5004770;
                        DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i11) {
                                if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                                }
                                MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                                MikaColors mikaColors = colors;
                                ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                Modifier.Companion companion12 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion12);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                                RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                                composer3.startReplaceGroup(1732355487);
                                if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                    TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                                }
                                composer3.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                        Unit unit111 = Unit.INSTANCE;
                        Unit unit112 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                        composer2.startReplaceGroup(i9);
                        objRememberedValue13 = composer2.rememberedValue();
                        if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                            mutableState9 = mutableState5;
                            objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue13);
                        } else {
                            mutableState9 = mutableState5;
                        }
                        composer2.endReplaceGroup();
                        DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function9 = function6;
                    function10 = function7;
                    function11 = function8;
                } else {
                    coroutineScope2 = coroutineScope;
                }
                recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = new RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1(store, mutableState7, null);
                composerStartRestartGroup.updateRememberedValue(recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue);
                composerStartRestartGroup.endReplaceGroup();
                reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList7, scrollStateRememberScrollState6, function17, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                String strStringResource12 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                Modifier.Companion companion12 = Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance2) {
                    objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                } else {
                    objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                composerStartRestartGroup.endReplaceGroup();
                PageKt.PageScaffold(strStringResource12, onBack, null, scrollStateRememberScrollState6, OnGloballyPositionedModifierKt.onGloballyPositioned(companion12, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState12, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState11, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                composerStartRestartGroup.startReplaceGroup(1226181815);
                if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                    RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$118 = RecommendedTasksScreen$lambda$6(mutableState);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    z = true;
                    RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$118, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                } else {
                    RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$119 = RecommendedTasksScreen$lambda$6(mutableState);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    z = true;
                    RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$119, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                }
                composerStartRestartGroup.endReplaceGroup();
                recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                composerStartRestartGroup.startReplaceGroup(1226189398);
                if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                    composer2 = composerStartRestartGroup;
                    i9 = 5004770;
                    i8 = 54;
                } else {
                    composerStartRestartGroup.startReplaceGroup(r18);
                    objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        mutableState8 = mutableState2;
                        objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                    } else {
                        mutableState8 = mutableState2;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    i8 = 54;
                    composer2 = composerStartRestartGroup;
                    i9 = 5004770;
                    DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i11) {
                            if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                            }
                            MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                            MikaColors mikaColors = colors;
                            ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Modifier.Companion companion13 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion13);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                            RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                            composer3.startReplaceGroup(1732355487);
                            if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                            }
                            composer3.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                    Unit unit113 = Unit.INSTANCE;
                    Unit unit114 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                    composer2.startReplaceGroup(i9);
                    objRememberedValue13 = composer2.rememberedValue();
                    if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                        mutableState9 = mutableState5;
                        objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue13);
                    } else {
                        mutableState9 = mutableState5;
                    }
                    composer2.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function9 = function6;
                function10 = function7;
                function11 = function8;
            } else {
                if (i10 != 0) {
                    function6 = null;
                } else {
                    function6 = function3;
                }
                if (i4 != 0) {
                    function7 = null;
                } else {
                    function7 = function4;
                }
                if (i6 != 0) {
                    function8 = null;
                } else {
                    function8 = function5;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1357381934, i3, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen (RecommendedTasksScreen.kt:62)");
                }
                ProvidableCompositionLocal<Context> localContext7 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume7 = composerStartRestartGroup.consume(localContext7);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                applicationContext = ((Context) objConsume7).getApplicationContext();
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(store);
                Object objRememberedValue110 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                        }
                    }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
                } else {
                    store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                        }
                    }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
                }
                composerStartRestartGroup.endReplaceGroup();
                State stateCollectAsState13 = SnapshotStateKt.collectAsState(store.getTasks(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState14 = SnapshotStateKt.collectAsState(store.getUnreadable(), null, composerStartRestartGroup, 0, 1);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState2 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState3 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState4 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState5 = (MutableState) objRememberedValue5;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState6 = (MutableState) objRememberedValue6;
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller7 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller7);
                    objRememberedValue7 = compositionScopedCoroutineScopeCanceller7;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue7).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ScrollState scrollStateRememberScrollState7 = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                mutableState7 = (MutableState) objRememberedValue8;
                composerStartRestartGroup.endReplaceGroup();
                List<RecommendedTask> listRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$3(stateCollectAsState13);
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRecommendedTasksScreen$lambda$9, 10));
                it = listRecommendedTasksScreen$lambda$9.iterator();
                while (it.hasNext()) {
                    arrayList.add(((RecommendedTask) it.next()).getId());
                }
                ArrayList arrayList8 = arrayList;
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$28$lambda$27(mutableState7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                Function0 function18 = (Function0) objRememberedValue9;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChangedInstance = composerStartRestartGroup.changedInstance(store);
                recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    coroutineScope2 = coroutineScope;
                    if (recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList8, scrollStateRememberScrollState7, function18, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    String strStringResource13 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                    Modifier.Companion companion13 = Modifier.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance2) {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    } else {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    PageKt.PageScaffold(strStringResource13, onBack, null, scrollStateRememberScrollState7, OnGloballyPositionedModifierKt.onGloballyPositioned(companion13, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState14, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState13, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                    composerStartRestartGroup.startReplaceGroup(1226181815);
                    if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                        RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$1110 = RecommendedTasksScreen$lambda$6(mutableState);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        z = true;
                        RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$1110, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                    } else {
                        RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$1111 = RecommendedTasksScreen$lambda$6(mutableState);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        z = true;
                        RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$1111, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                    composerStartRestartGroup.startReplaceGroup(1226189398);
                    if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                        composer2 = composerStartRestartGroup;
                        i9 = 5004770;
                        i8 = 54;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(r18);
                        objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            mutableState8 = mutableState2;
                            objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                        } else {
                            mutableState8 = mutableState2;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        i8 = 54;
                        composer2 = composerStartRestartGroup;
                        i9 = 5004770;
                        DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i11) {
                                if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                                }
                                MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                                MikaColors mikaColors = colors;
                                ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                Modifier.Companion companion14 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion14);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                                RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                                composer3.startReplaceGroup(1732355487);
                                if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                    TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                                }
                                composer3.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                        Unit unit115 = Unit.INSTANCE;
                        Unit unit116 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                        composer2.startReplaceGroup(i9);
                        objRememberedValue13 = composer2.rememberedValue();
                        if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                            mutableState9 = mutableState5;
                            objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue13);
                        } else {
                            mutableState9 = mutableState5;
                        }
                        composer2.endReplaceGroup();
                        DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function9 = function6;
                    function10 = function7;
                    function11 = function8;
                } else {
                    coroutineScope2 = coroutineScope;
                }
                recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = new RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1(store, mutableState7, null);
                composerStartRestartGroup.updateRememberedValue(recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue);
                composerStartRestartGroup.endReplaceGroup();
                reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList8, scrollStateRememberScrollState7, function18, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                String strStringResource14 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                Modifier.Companion companion14 = Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance2) {
                    objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                } else {
                    objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                composerStartRestartGroup.endReplaceGroup();
                PageKt.PageScaffold(strStringResource14, onBack, null, scrollStateRememberScrollState7, OnGloballyPositionedModifierKt.onGloballyPositioned(companion14, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState14, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState13, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                composerStartRestartGroup.startReplaceGroup(1226181815);
                if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                    RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$1112 = RecommendedTasksScreen$lambda$6(mutableState);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    z = true;
                    RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$1112, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                } else {
                    RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$1113 = RecommendedTasksScreen$lambda$6(mutableState);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    z = true;
                    RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$1113, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                }
                composerStartRestartGroup.endReplaceGroup();
                recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                composerStartRestartGroup.startReplaceGroup(1226189398);
                if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                    composer2 = composerStartRestartGroup;
                    i9 = 5004770;
                    i8 = 54;
                } else {
                    composerStartRestartGroup.startReplaceGroup(r18);
                    objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        mutableState8 = mutableState2;
                        objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                    } else {
                        mutableState8 = mutableState2;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    i8 = 54;
                    composer2 = composerStartRestartGroup;
                    i9 = 5004770;
                    DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i11) {
                            if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                            }
                            MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                            MikaColors mikaColors = colors;
                            ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Modifier.Companion companion15 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion15);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                            RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                            composer3.startReplaceGroup(1732355487);
                            if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                            }
                            composer3.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                    Unit unit117 = Unit.INSTANCE;
                    Unit unit118 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                    composer2.startReplaceGroup(i9);
                    objRememberedValue13 = composer2.rememberedValue();
                    if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                        mutableState9 = mutableState5;
                        objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue13);
                    } else {
                        mutableState9 = mutableState5;
                    }
                    composer2.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function9 = function6;
                function10 = function7;
                function11 = function8;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$39(store, onBack, function9, function10, function11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function3 = function1;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                function4 = function0;
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & CpioConstants.C_ISBLK) == 0) {
                    function5 = function2;
                    if (composerStartRestartGroup.changedInstance(function5)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((i3 & 9363) == 9362) {
                    if (i10 != 0) {
                        function6 = null;
                    } else {
                        function6 = function3;
                    }
                    if (i4 != 0) {
                        function7 = null;
                    } else {
                        function7 = function4;
                    }
                    if (i6 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1357381934, i3, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen (RecommendedTasksScreen.kt:62)");
                    }
                    ProvidableCompositionLocal<Context> localContext8 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume8 = composerStartRestartGroup.consume(localContext8);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    applicationContext = ((Context) objConsume8).getApplicationContext();
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(store);
                    Object objRememberedValue111 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                            }
                        }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                            }
                        });
                        composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
                    } else {
                        store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                            }
                        }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                            }
                        });
                        composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    State stateCollectAsState15 = SnapshotStateKt.collectAsState(store.getTasks(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState16 = SnapshotStateKt.collectAsState(store.getUnreadable(), null, composerStartRestartGroup, 0, 1);
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableState = (MutableState) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState2 = (MutableState) objRememberedValue2;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    mutableState3 = (MutableState) objRememberedValue3;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    mutableState4 = (MutableState) objRememberedValue4;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    mutableState5 = (MutableState) objRememberedValue5;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    mutableState6 = (MutableState) objRememberedValue6;
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller8 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller8);
                        objRememberedValue7 = compositionScopedCoroutineScopeCanceller8;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue7).getCoroutineScope();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ScrollState scrollStateRememberScrollState8 = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    mutableState7 = (MutableState) objRememberedValue8;
                    composerStartRestartGroup.endReplaceGroup();
                    List<RecommendedTask> listRecommendedTasksScreen$lambda$10 = RecommendedTasksScreen$lambda$3(stateCollectAsState15);
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRecommendedTasksScreen$lambda$10, 10));
                    it = listRecommendedTasksScreen$lambda$10.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((RecommendedTask) it.next()).getId());
                    }
                    ArrayList arrayList9 = arrayList;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$28$lambda$27(mutableState7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    Function0 function19 = (Function0) objRememberedValue9;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChangedInstance = composerStartRestartGroup.changedInstance(store);
                    recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        coroutineScope2 = coroutineScope;
                        if (recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList9, scrollStateRememberScrollState8, function19, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                        colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                        String strStringResource15 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                        Modifier.Companion companion15 = Modifier.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                        objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance2) {
                            objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        } else {
                            objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        PageKt.PageScaffold(strStringResource15, onBack, null, scrollStateRememberScrollState8, OnGloballyPositionedModifierKt.onGloballyPositioned(companion15, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState16, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState15, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                        composerStartRestartGroup.startReplaceGroup(1226181815);
                        if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                            RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$1114 = RecommendedTasksScreen$lambda$6(mutableState);
                            composerStartRestartGroup.startReplaceGroup(-1633490746);
                            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            z = true;
                            RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$1114, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                        } else {
                            RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$1115 = RecommendedTasksScreen$lambda$6(mutableState);
                            composerStartRestartGroup.startReplaceGroup(-1633490746);
                            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            z = true;
                            RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$1115, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                        composerStartRestartGroup.startReplaceGroup(1226189398);
                        if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                            composer2 = composerStartRestartGroup;
                            i9 = 5004770;
                            i8 = 54;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(r18);
                            objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                                mutableState8 = mutableState2;
                                objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                            } else {
                                mutableState8 = mutableState2;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            i8 = 54;
                            composer2 = composerStartRestartGroup;
                            i9 = 5004770;
                            DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i11) {
                                    if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                                    }
                                    MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                                    MikaColors mikaColors = colors;
                                    ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                    Modifier.Companion companion16 = Modifier.INSTANCE;
                                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion16);
                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                                    RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                                    composer3.startReplaceGroup(1732355487);
                                    if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                        TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                                    }
                                    composer3.endReplaceGroup();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                            Unit unit119 = Unit.INSTANCE;
                            Unit unit1110 = Unit.INSTANCE;
                        }
                        composer2.endReplaceGroup();
                        if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                            composer2.startReplaceGroup(i9);
                            objRememberedValue13 = composer2.rememberedValue();
                            if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                                mutableState9 = mutableState5;
                                objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue13);
                            } else {
                                mutableState9 = mutableState5;
                            }
                            composer2.endReplaceGroup();
                            DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function9 = function6;
                        function10 = function7;
                        function11 = function8;
                    } else {
                        coroutineScope2 = coroutineScope;
                    }
                    recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = new RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1(store, mutableState7, null);
                    composerStartRestartGroup.updateRememberedValue(recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue);
                    composerStartRestartGroup.endReplaceGroup();
                    reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList9, scrollStateRememberScrollState8, function19, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    String strStringResource16 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                    Modifier.Companion companion16 = Modifier.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance2) {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    } else {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    PageKt.PageScaffold(strStringResource16, onBack, null, scrollStateRememberScrollState8, OnGloballyPositionedModifierKt.onGloballyPositioned(companion16, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState16, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState15, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                    composerStartRestartGroup.startReplaceGroup(1226181815);
                    if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                        RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$1116 = RecommendedTasksScreen$lambda$6(mutableState);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        z = true;
                        RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$1116, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                    } else {
                        RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$1117 = RecommendedTasksScreen$lambda$6(mutableState);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        z = true;
                        RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$1117, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                    composerStartRestartGroup.startReplaceGroup(1226189398);
                    if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                        composer2 = composerStartRestartGroup;
                        i9 = 5004770;
                        i8 = 54;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(r18);
                        objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            mutableState8 = mutableState2;
                            objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                        } else {
                            mutableState8 = mutableState2;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        i8 = 54;
                        composer2 = composerStartRestartGroup;
                        i9 = 5004770;
                        DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i11) {
                                if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                                }
                                MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                                MikaColors mikaColors = colors;
                                ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                Modifier.Companion companion17 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion17);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                                RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                                composer3.startReplaceGroup(1732355487);
                                if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                    TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                                }
                                composer3.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                        Unit unit1111 = Unit.INSTANCE;
                        Unit unit1112 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                        composer2.startReplaceGroup(i9);
                        objRememberedValue13 = composer2.rememberedValue();
                        if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                            mutableState9 = mutableState5;
                            objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue13);
                        } else {
                            mutableState9 = mutableState5;
                        }
                        composer2.endReplaceGroup();
                        DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function9 = function6;
                    function10 = function7;
                    function11 = function8;
                } else {
                    if (i10 != 0) {
                        function6 = null;
                    } else {
                        function6 = function3;
                    }
                    if (i4 != 0) {
                        function7 = null;
                    } else {
                        function7 = function4;
                    }
                    if (i6 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1357381934, i3, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen (RecommendedTasksScreen.kt:62)");
                    }
                    ProvidableCompositionLocal<Context> localContext9 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume9 = composerStartRestartGroup.consume(localContext9);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    applicationContext = ((Context) objConsume9).getApplicationContext();
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(store);
                    Object objRememberedValue112 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                            }
                        }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                            }
                        });
                        composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
                    } else {
                        store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                            }
                        }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                            }
                        });
                        composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    State stateCollectAsState17 = SnapshotStateKt.collectAsState(store.getTasks(), null, composerStartRestartGroup, 0, 1);
                    State stateCollectAsState18 = SnapshotStateKt.collectAsState(store.getUnreadable(), null, composerStartRestartGroup, 0, 1);
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableState = (MutableState) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState2 = (MutableState) objRememberedValue2;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    mutableState3 = (MutableState) objRememberedValue3;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    mutableState4 = (MutableState) objRememberedValue4;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    mutableState5 = (MutableState) objRememberedValue5;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    mutableState6 = (MutableState) objRememberedValue6;
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller9 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller9);
                        objRememberedValue7 = compositionScopedCoroutineScopeCanceller9;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue7).getCoroutineScope();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ScrollState scrollStateRememberScrollState9 = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    mutableState7 = (MutableState) objRememberedValue8;
                    composerStartRestartGroup.endReplaceGroup();
                    List<RecommendedTask> listRecommendedTasksScreen$lambda$11 = RecommendedTasksScreen$lambda$3(stateCollectAsState17);
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRecommendedTasksScreen$lambda$11, 10));
                    it = listRecommendedTasksScreen$lambda$11.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((RecommendedTask) it.next()).getId());
                    }
                    ArrayList arrayList10 = arrayList;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$28$lambda$27(mutableState7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    Function0 function110 = (Function0) objRememberedValue9;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChangedInstance = composerStartRestartGroup.changedInstance(store);
                    recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        coroutineScope2 = coroutineScope;
                        if (recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList10, scrollStateRememberScrollState9, function110, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                        colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                        String strStringResource17 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                        Modifier.Companion companion17 = Modifier.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                        objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance2) {
                            objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        } else {
                            objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        PageKt.PageScaffold(strStringResource17, onBack, null, scrollStateRememberScrollState9, OnGloballyPositionedModifierKt.onGloballyPositioned(companion17, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState18, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState17, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                        composerStartRestartGroup.startReplaceGroup(1226181815);
                        if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                            RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$1118 = RecommendedTasksScreen$lambda$6(mutableState);
                            composerStartRestartGroup.startReplaceGroup(-1633490746);
                            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            z = true;
                            RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$1118, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                        } else {
                            RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$1119 = RecommendedTasksScreen$lambda$6(mutableState);
                            composerStartRestartGroup.startReplaceGroup(-1633490746);
                            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            z = true;
                            RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$1119, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                        composerStartRestartGroup.startReplaceGroup(1226189398);
                        if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                            composer2 = composerStartRestartGroup;
                            i9 = 5004770;
                            i8 = 54;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(r18);
                            objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                                mutableState8 = mutableState2;
                                objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                            } else {
                                mutableState8 = mutableState2;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            i8 = 54;
                            composer2 = composerStartRestartGroup;
                            i9 = 5004770;
                            DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i11) {
                                    if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                                    }
                                    MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                                    MikaColors mikaColors = colors;
                                    ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                    Modifier.Companion companion18 = Modifier.INSTANCE;
                                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion18);
                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                                    RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                                    composer3.startReplaceGroup(1732355487);
                                    if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                        TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                                    }
                                    composer3.endReplaceGroup();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                            Unit unit1113 = Unit.INSTANCE;
                            Unit unit1114 = Unit.INSTANCE;
                        }
                        composer2.endReplaceGroup();
                        if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                            composer2.startReplaceGroup(i9);
                            objRememberedValue13 = composer2.rememberedValue();
                            if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                                mutableState9 = mutableState5;
                                objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue13);
                            } else {
                                mutableState9 = mutableState5;
                            }
                            composer2.endReplaceGroup();
                            DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function9 = function6;
                        function10 = function7;
                        function11 = function8;
                    } else {
                        coroutineScope2 = coroutineScope;
                    }
                    recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = new RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1(store, mutableState7, null);
                    composerStartRestartGroup.updateRememberedValue(recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue);
                    composerStartRestartGroup.endReplaceGroup();
                    reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList10, scrollStateRememberScrollState9, function110, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    String strStringResource18 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                    Modifier.Companion companion18 = Modifier.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance2) {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    } else {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    PageKt.PageScaffold(strStringResource18, onBack, null, scrollStateRememberScrollState9, OnGloballyPositionedModifierKt.onGloballyPositioned(companion18, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState18, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState17, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                    composerStartRestartGroup.startReplaceGroup(1226181815);
                    if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                        RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$11110 = RecommendedTasksScreen$lambda$6(mutableState);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        z = true;
                        RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$11110, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                    } else {
                        RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$11111 = RecommendedTasksScreen$lambda$6(mutableState);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        z = true;
                        RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$11111, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                    composerStartRestartGroup.startReplaceGroup(1226189398);
                    if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                        composer2 = composerStartRestartGroup;
                        i9 = 5004770;
                        i8 = 54;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(r18);
                        objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            mutableState8 = mutableState2;
                            objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                        } else {
                            mutableState8 = mutableState2;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        i8 = 54;
                        composer2 = composerStartRestartGroup;
                        i9 = 5004770;
                        DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i11) {
                                if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                                }
                                MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                                MikaColors mikaColors = colors;
                                ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                Modifier.Companion companion19 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion19);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                                RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                                composer3.startReplaceGroup(1732355487);
                                if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                    TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                                }
                                composer3.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                        Unit unit1115 = Unit.INSTANCE;
                        Unit unit1116 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                        composer2.startReplaceGroup(i9);
                        objRememberedValue13 = composer2.rememberedValue();
                        if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                            mutableState9 = mutableState5;
                            objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue13);
                        } else {
                            mutableState9 = mutableState5;
                        }
                        composer2.endReplaceGroup();
                        DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function9 = function6;
                    function10 = function7;
                    function11 = function8;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$39(store, onBack, function9, function10, function11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= CpioConstants.C_ISBLK;
            function5 = function2;
            if ((i3 & 9363) == 9362) {
                if (i10 != 0) {
                    function6 = null;
                } else {
                    function6 = function3;
                }
                if (i4 != 0) {
                    function7 = null;
                } else {
                    function7 = function4;
                }
                if (i6 != 0) {
                    function8 = null;
                } else {
                    function8 = function5;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1357381934, i3, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen (RecommendedTasksScreen.kt:62)");
                }
                ProvidableCompositionLocal<Context> localContext10 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume10 = composerStartRestartGroup.consume(localContext10);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                applicationContext = ((Context) objConsume10).getApplicationContext();
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(store);
                Object objRememberedValue113 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                        }
                    }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
                } else {
                    store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                        }
                    }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
                }
                composerStartRestartGroup.endReplaceGroup();
                State stateCollectAsState19 = SnapshotStateKt.collectAsState(store.getTasks(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState110 = SnapshotStateKt.collectAsState(store.getUnreadable(), null, composerStartRestartGroup, 0, 1);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState2 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState3 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState4 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState5 = (MutableState) objRememberedValue5;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState6 = (MutableState) objRememberedValue6;
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller10 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller10);
                    objRememberedValue7 = compositionScopedCoroutineScopeCanceller10;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue7).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ScrollState scrollStateRememberScrollState10 = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                mutableState7 = (MutableState) objRememberedValue8;
                composerStartRestartGroup.endReplaceGroup();
                List<RecommendedTask> listRecommendedTasksScreen$lambda$12 = RecommendedTasksScreen$lambda$3(stateCollectAsState19);
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRecommendedTasksScreen$lambda$12, 10));
                it = listRecommendedTasksScreen$lambda$12.iterator();
                while (it.hasNext()) {
                    arrayList.add(((RecommendedTask) it.next()).getId());
                }
                ArrayList arrayList11 = arrayList;
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$28$lambda$27(mutableState7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                Function0 function111 = (Function0) objRememberedValue9;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChangedInstance = composerStartRestartGroup.changedInstance(store);
                recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    coroutineScope2 = coroutineScope;
                    if (recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList11, scrollStateRememberScrollState10, function111, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    String strStringResource19 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                    Modifier.Companion companion19 = Modifier.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance2) {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    } else {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    PageKt.PageScaffold(strStringResource19, onBack, null, scrollStateRememberScrollState10, OnGloballyPositionedModifierKt.onGloballyPositioned(companion19, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState110, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState19, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                    composerStartRestartGroup.startReplaceGroup(1226181815);
                    if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                        RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$11112 = RecommendedTasksScreen$lambda$6(mutableState);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        z = true;
                        RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$11112, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                    } else {
                        RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$11113 = RecommendedTasksScreen$lambda$6(mutableState);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        z = true;
                        RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$11113, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                    composerStartRestartGroup.startReplaceGroup(1226189398);
                    if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                        composer2 = composerStartRestartGroup;
                        i9 = 5004770;
                        i8 = 54;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(r18);
                        objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            mutableState8 = mutableState2;
                            objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                        } else {
                            mutableState8 = mutableState2;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        i8 = 54;
                        composer2 = composerStartRestartGroup;
                        i9 = 5004770;
                        DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i11) {
                                if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                                }
                                MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                                MikaColors mikaColors = colors;
                                ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                Modifier.Companion companion110 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion110);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                                RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                                composer3.startReplaceGroup(1732355487);
                                if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                    TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                                }
                                composer3.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                        Unit unit1117 = Unit.INSTANCE;
                        Unit unit1118 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                        composer2.startReplaceGroup(i9);
                        objRememberedValue13 = composer2.rememberedValue();
                        if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                            mutableState9 = mutableState5;
                            objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue13);
                        } else {
                            mutableState9 = mutableState5;
                        }
                        composer2.endReplaceGroup();
                        DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function9 = function6;
                    function10 = function7;
                    function11 = function8;
                } else {
                    coroutineScope2 = coroutineScope;
                }
                recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = new RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1(store, mutableState7, null);
                composerStartRestartGroup.updateRememberedValue(recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue);
                composerStartRestartGroup.endReplaceGroup();
                reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList11, scrollStateRememberScrollState10, function111, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                String strStringResource110 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                Modifier.Companion companion110 = Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance2) {
                    objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                } else {
                    objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                composerStartRestartGroup.endReplaceGroup();
                PageKt.PageScaffold(strStringResource110, onBack, null, scrollStateRememberScrollState10, OnGloballyPositionedModifierKt.onGloballyPositioned(companion110, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState110, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState19, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                composerStartRestartGroup.startReplaceGroup(1226181815);
                if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                    RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$11114 = RecommendedTasksScreen$lambda$6(mutableState);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    z = true;
                    RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$11114, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                } else {
                    RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$11115 = RecommendedTasksScreen$lambda$6(mutableState);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    z = true;
                    RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$11115, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                }
                composerStartRestartGroup.endReplaceGroup();
                recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                composerStartRestartGroup.startReplaceGroup(1226189398);
                if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                    composer2 = composerStartRestartGroup;
                    i9 = 5004770;
                    i8 = 54;
                } else {
                    composerStartRestartGroup.startReplaceGroup(r18);
                    objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        mutableState8 = mutableState2;
                        objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                    } else {
                        mutableState8 = mutableState2;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    i8 = 54;
                    composer2 = composerStartRestartGroup;
                    i9 = 5004770;
                    DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i11) {
                            if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                            }
                            MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                            MikaColors mikaColors = colors;
                            ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Modifier.Companion companion111 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion111);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                            RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                            composer3.startReplaceGroup(1732355487);
                            if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                            }
                            composer3.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                    Unit unit1119 = Unit.INSTANCE;
                    Unit unit11110 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                    composer2.startReplaceGroup(i9);
                    objRememberedValue13 = composer2.rememberedValue();
                    if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                        mutableState9 = mutableState5;
                        objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue13);
                    } else {
                        mutableState9 = mutableState5;
                    }
                    composer2.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function9 = function6;
                function10 = function7;
                function11 = function8;
            } else {
                if (i10 != 0) {
                    function6 = null;
                } else {
                    function6 = function3;
                }
                if (i4 != 0) {
                    function7 = null;
                } else {
                    function7 = function4;
                }
                if (i6 != 0) {
                    function8 = null;
                } else {
                    function8 = function5;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1357381934, i3, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen (RecommendedTasksScreen.kt:62)");
                }
                ProvidableCompositionLocal<Context> localContext11 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume11 = composerStartRestartGroup.consume(localContext11);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                applicationContext = ((Context) objConsume11).getApplicationContext();
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(store);
                Object objRememberedValue114 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                        }
                    }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
                } else {
                    store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                        }
                    }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
                }
                composerStartRestartGroup.endReplaceGroup();
                State stateCollectAsState111 = SnapshotStateKt.collectAsState(store.getTasks(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState112 = SnapshotStateKt.collectAsState(store.getUnreadable(), null, composerStartRestartGroup, 0, 1);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState2 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState3 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState4 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState5 = (MutableState) objRememberedValue5;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState6 = (MutableState) objRememberedValue6;
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller11);
                    objRememberedValue7 = compositionScopedCoroutineScopeCanceller11;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue7).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ScrollState scrollStateRememberScrollState11 = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                mutableState7 = (MutableState) objRememberedValue8;
                composerStartRestartGroup.endReplaceGroup();
                List<RecommendedTask> listRecommendedTasksScreen$lambda$13 = RecommendedTasksScreen$lambda$3(stateCollectAsState111);
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRecommendedTasksScreen$lambda$13, 10));
                it = listRecommendedTasksScreen$lambda$13.iterator();
                while (it.hasNext()) {
                    arrayList.add(((RecommendedTask) it.next()).getId());
                }
                ArrayList arrayList12 = arrayList;
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$28$lambda$27(mutableState7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                Function0 function112 = (Function0) objRememberedValue9;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChangedInstance = composerStartRestartGroup.changedInstance(store);
                recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    coroutineScope2 = coroutineScope;
                    if (recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList12, scrollStateRememberScrollState11, function112, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    String strStringResource111 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                    Modifier.Companion companion111 = Modifier.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance2) {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    } else {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    PageKt.PageScaffold(strStringResource111, onBack, null, scrollStateRememberScrollState11, OnGloballyPositionedModifierKt.onGloballyPositioned(companion111, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState112, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState111, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                    composerStartRestartGroup.startReplaceGroup(1226181815);
                    if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                        RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$11116 = RecommendedTasksScreen$lambda$6(mutableState);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        z = true;
                        RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$11116, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                    } else {
                        RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$11117 = RecommendedTasksScreen$lambda$6(mutableState);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        z = true;
                        RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$11117, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                    composerStartRestartGroup.startReplaceGroup(1226189398);
                    if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                        composer2 = composerStartRestartGroup;
                        i9 = 5004770;
                        i8 = 54;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(r18);
                        objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            mutableState8 = mutableState2;
                            objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                        } else {
                            mutableState8 = mutableState2;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        i8 = 54;
                        composer2 = composerStartRestartGroup;
                        i9 = 5004770;
                        DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i11) {
                                if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                                }
                                MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                                MikaColors mikaColors = colors;
                                ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                Modifier.Companion companion112 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion112);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                                RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                                composer3.startReplaceGroup(1732355487);
                                if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                    TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                                }
                                composer3.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                        Unit unit11111 = Unit.INSTANCE;
                        Unit unit11112 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                        composer2.startReplaceGroup(i9);
                        objRememberedValue13 = composer2.rememberedValue();
                        if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                            mutableState9 = mutableState5;
                            objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue13);
                        } else {
                            mutableState9 = mutableState5;
                        }
                        composer2.endReplaceGroup();
                        DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function9 = function6;
                    function10 = function7;
                    function11 = function8;
                } else {
                    coroutineScope2 = coroutineScope;
                }
                recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = new RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1(store, mutableState7, null);
                composerStartRestartGroup.updateRememberedValue(recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue);
                composerStartRestartGroup.endReplaceGroup();
                reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList12, scrollStateRememberScrollState11, function112, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                String strStringResource112 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                Modifier.Companion companion112 = Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance2) {
                    objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                } else {
                    objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                composerStartRestartGroup.endReplaceGroup();
                PageKt.PageScaffold(strStringResource112, onBack, null, scrollStateRememberScrollState11, OnGloballyPositionedModifierKt.onGloballyPositioned(companion112, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState112, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState111, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                composerStartRestartGroup.startReplaceGroup(1226181815);
                if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                    RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$11118 = RecommendedTasksScreen$lambda$6(mutableState);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    z = true;
                    RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$11118, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                } else {
                    RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$11119 = RecommendedTasksScreen$lambda$6(mutableState);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    z = true;
                    RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$11119, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                }
                composerStartRestartGroup.endReplaceGroup();
                recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                composerStartRestartGroup.startReplaceGroup(1226189398);
                if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                    composer2 = composerStartRestartGroup;
                    i9 = 5004770;
                    i8 = 54;
                } else {
                    composerStartRestartGroup.startReplaceGroup(r18);
                    objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        mutableState8 = mutableState2;
                        objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                    } else {
                        mutableState8 = mutableState2;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    i8 = 54;
                    composer2 = composerStartRestartGroup;
                    i9 = 5004770;
                    DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i11) {
                            if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                            }
                            MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                            MikaColors mikaColors = colors;
                            ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Modifier.Companion companion113 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion113);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                            RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                            composer3.startReplaceGroup(1732355487);
                            if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                            }
                            composer3.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                    Unit unit11113 = Unit.INSTANCE;
                    Unit unit11114 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                    composer2.startReplaceGroup(i9);
                    objRememberedValue13 = composer2.rememberedValue();
                    if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                        mutableState9 = mutableState5;
                        objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue13);
                    } else {
                        mutableState9 = mutableState5;
                    }
                    composer2.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function9 = function6;
                function10 = function7;
                function11 = function8;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$39(store, onBack, function9, function10, function11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function4 = function0;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & CpioConstants.C_ISBLK) == 0) {
                function5 = function2;
                if (composerStartRestartGroup.changedInstance(function5)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            if ((i3 & 9363) == 9362) {
                if (i10 != 0) {
                    function6 = null;
                } else {
                    function6 = function3;
                }
                if (i4 != 0) {
                    function7 = null;
                } else {
                    function7 = function4;
                }
                if (i6 != 0) {
                    function8 = null;
                } else {
                    function8 = function5;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1357381934, i3, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen (RecommendedTasksScreen.kt:62)");
                }
                ProvidableCompositionLocal<Context> localContext12 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume12 = composerStartRestartGroup.consume(localContext12);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                applicationContext = ((Context) objConsume12).getApplicationContext();
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(store);
                Object objRememberedValue115 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                        }
                    }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
                } else {
                    store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                        }
                    }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
                }
                composerStartRestartGroup.endReplaceGroup();
                State stateCollectAsState113 = SnapshotStateKt.collectAsState(store.getTasks(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState114 = SnapshotStateKt.collectAsState(store.getUnreadable(), null, composerStartRestartGroup, 0, 1);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState2 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState3 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState4 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState5 = (MutableState) objRememberedValue5;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState6 = (MutableState) objRememberedValue6;
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller12 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller12);
                    objRememberedValue7 = compositionScopedCoroutineScopeCanceller12;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue7).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ScrollState scrollStateRememberScrollState12 = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                mutableState7 = (MutableState) objRememberedValue8;
                composerStartRestartGroup.endReplaceGroup();
                List<RecommendedTask> listRecommendedTasksScreen$lambda$14 = RecommendedTasksScreen$lambda$3(stateCollectAsState113);
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRecommendedTasksScreen$lambda$14, 10));
                it = listRecommendedTasksScreen$lambda$14.iterator();
                while (it.hasNext()) {
                    arrayList.add(((RecommendedTask) it.next()).getId());
                }
                ArrayList arrayList13 = arrayList;
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$28$lambda$27(mutableState7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                Function0 function113 = (Function0) objRememberedValue9;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChangedInstance = composerStartRestartGroup.changedInstance(store);
                recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    coroutineScope2 = coroutineScope;
                    if (recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList13, scrollStateRememberScrollState12, function113, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    String strStringResource113 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                    Modifier.Companion companion113 = Modifier.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance2) {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    } else {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    PageKt.PageScaffold(strStringResource113, onBack, null, scrollStateRememberScrollState12, OnGloballyPositionedModifierKt.onGloballyPositioned(companion113, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState114, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState113, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                    composerStartRestartGroup.startReplaceGroup(1226181815);
                    if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                        RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$111110 = RecommendedTasksScreen$lambda$6(mutableState);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        z = true;
                        RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$111110, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                    } else {
                        RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$111111 = RecommendedTasksScreen$lambda$6(mutableState);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        z = true;
                        RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$111111, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                    composerStartRestartGroup.startReplaceGroup(1226189398);
                    if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                        composer2 = composerStartRestartGroup;
                        i9 = 5004770;
                        i8 = 54;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(r18);
                        objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            mutableState8 = mutableState2;
                            objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                        } else {
                            mutableState8 = mutableState2;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        i8 = 54;
                        composer2 = composerStartRestartGroup;
                        i9 = 5004770;
                        DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i11) {
                                if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                                }
                                MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                                MikaColors mikaColors = colors;
                                ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                Modifier.Companion companion114 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion114);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                                RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                                composer3.startReplaceGroup(1732355487);
                                if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                    TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                                }
                                composer3.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                        Unit unit11115 = Unit.INSTANCE;
                        Unit unit11116 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                        composer2.startReplaceGroup(i9);
                        objRememberedValue13 = composer2.rememberedValue();
                        if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                            mutableState9 = mutableState5;
                            objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue13);
                        } else {
                            mutableState9 = mutableState5;
                        }
                        composer2.endReplaceGroup();
                        DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function9 = function6;
                    function10 = function7;
                    function11 = function8;
                } else {
                    coroutineScope2 = coroutineScope;
                }
                recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = new RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1(store, mutableState7, null);
                composerStartRestartGroup.updateRememberedValue(recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue);
                composerStartRestartGroup.endReplaceGroup();
                reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList13, scrollStateRememberScrollState12, function113, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                String strStringResource114 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                Modifier.Companion companion114 = Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance2) {
                    objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                } else {
                    objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                composerStartRestartGroup.endReplaceGroup();
                PageKt.PageScaffold(strStringResource114, onBack, null, scrollStateRememberScrollState12, OnGloballyPositionedModifierKt.onGloballyPositioned(companion114, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState114, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState113, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                composerStartRestartGroup.startReplaceGroup(1226181815);
                if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                    RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$111112 = RecommendedTasksScreen$lambda$6(mutableState);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    z = true;
                    RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$111112, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                } else {
                    RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$111113 = RecommendedTasksScreen$lambda$6(mutableState);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    z = true;
                    RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$111113, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                }
                composerStartRestartGroup.endReplaceGroup();
                recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                composerStartRestartGroup.startReplaceGroup(1226189398);
                if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                    composer2 = composerStartRestartGroup;
                    i9 = 5004770;
                    i8 = 54;
                } else {
                    composerStartRestartGroup.startReplaceGroup(r18);
                    objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        mutableState8 = mutableState2;
                        objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                    } else {
                        mutableState8 = mutableState2;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    i8 = 54;
                    composer2 = composerStartRestartGroup;
                    i9 = 5004770;
                    DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i11) {
                            if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                            }
                            MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                            MikaColors mikaColors = colors;
                            ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Modifier.Companion companion115 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion115);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                            RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                            composer3.startReplaceGroup(1732355487);
                            if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                            }
                            composer3.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                    Unit unit11117 = Unit.INSTANCE;
                    Unit unit11118 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                    composer2.startReplaceGroup(i9);
                    objRememberedValue13 = composer2.rememberedValue();
                    if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                        mutableState9 = mutableState5;
                        objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue13);
                    } else {
                        mutableState9 = mutableState5;
                    }
                    composer2.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function9 = function6;
                function10 = function7;
                function11 = function8;
            } else {
                if (i10 != 0) {
                    function6 = null;
                } else {
                    function6 = function3;
                }
                if (i4 != 0) {
                    function7 = null;
                } else {
                    function7 = function4;
                }
                if (i6 != 0) {
                    function8 = null;
                } else {
                    function8 = function5;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1357381934, i3, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen (RecommendedTasksScreen.kt:62)");
                }
                ProvidableCompositionLocal<Context> localContext13 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume13 = composerStartRestartGroup.consume(localContext13);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                applicationContext = ((Context) objConsume13).getApplicationContext();
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(store);
                Object objRememberedValue116 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                        }
                    }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
                } else {
                    store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                        }
                    }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
                }
                composerStartRestartGroup.endReplaceGroup();
                State stateCollectAsState115 = SnapshotStateKt.collectAsState(store.getTasks(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState116 = SnapshotStateKt.collectAsState(store.getUnreadable(), null, composerStartRestartGroup, 0, 1);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState2 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState3 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState4 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState5 = (MutableState) objRememberedValue5;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState6 = (MutableState) objRememberedValue6;
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller13 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller13);
                    objRememberedValue7 = compositionScopedCoroutineScopeCanceller13;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue7).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ScrollState scrollStateRememberScrollState13 = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                mutableState7 = (MutableState) objRememberedValue8;
                composerStartRestartGroup.endReplaceGroup();
                List<RecommendedTask> listRecommendedTasksScreen$lambda$15 = RecommendedTasksScreen$lambda$3(stateCollectAsState115);
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRecommendedTasksScreen$lambda$15, 10));
                it = listRecommendedTasksScreen$lambda$15.iterator();
                while (it.hasNext()) {
                    arrayList.add(((RecommendedTask) it.next()).getId());
                }
                ArrayList arrayList14 = arrayList;
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$28$lambda$27(mutableState7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                Function0 function114 = (Function0) objRememberedValue9;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChangedInstance = composerStartRestartGroup.changedInstance(store);
                recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    coroutineScope2 = coroutineScope;
                    if (recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList14, scrollStateRememberScrollState13, function114, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    String strStringResource115 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                    Modifier.Companion companion115 = Modifier.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance2) {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    } else {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    PageKt.PageScaffold(strStringResource115, onBack, null, scrollStateRememberScrollState13, OnGloballyPositionedModifierKt.onGloballyPositioned(companion115, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState116, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState115, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                    composerStartRestartGroup.startReplaceGroup(1226181815);
                    if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                        RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$111114 = RecommendedTasksScreen$lambda$6(mutableState);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        z = true;
                        RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$111114, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                    } else {
                        RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$111115 = RecommendedTasksScreen$lambda$6(mutableState);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        z = true;
                        RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$111115, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                    composerStartRestartGroup.startReplaceGroup(1226189398);
                    if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                        composer2 = composerStartRestartGroup;
                        i9 = 5004770;
                        i8 = 54;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(r18);
                        objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            mutableState8 = mutableState2;
                            objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                        } else {
                            mutableState8 = mutableState2;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        i8 = 54;
                        composer2 = composerStartRestartGroup;
                        i9 = 5004770;
                        DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i11) {
                                if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                                }
                                MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                                MikaColors mikaColors = colors;
                                ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                Modifier.Companion companion116 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion116);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                                RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                                composer3.startReplaceGroup(1732355487);
                                if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                    TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                                }
                                composer3.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                        Unit unit11119 = Unit.INSTANCE;
                        Unit unit111110 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                        composer2.startReplaceGroup(i9);
                        objRememberedValue13 = composer2.rememberedValue();
                        if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                            mutableState9 = mutableState5;
                            objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue13);
                        } else {
                            mutableState9 = mutableState5;
                        }
                        composer2.endReplaceGroup();
                        DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function9 = function6;
                    function10 = function7;
                    function11 = function8;
                } else {
                    coroutineScope2 = coroutineScope;
                }
                recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = new RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1(store, mutableState7, null);
                composerStartRestartGroup.updateRememberedValue(recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue);
                composerStartRestartGroup.endReplaceGroup();
                reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList14, scrollStateRememberScrollState13, function114, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                String strStringResource116 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                Modifier.Companion companion116 = Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance2) {
                    objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                } else {
                    objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                composerStartRestartGroup.endReplaceGroup();
                PageKt.PageScaffold(strStringResource116, onBack, null, scrollStateRememberScrollState13, OnGloballyPositionedModifierKt.onGloballyPositioned(companion116, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState116, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState115, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                composerStartRestartGroup.startReplaceGroup(1226181815);
                if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                    RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$111116 = RecommendedTasksScreen$lambda$6(mutableState);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    z = true;
                    RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$111116, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                } else {
                    RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$111117 = RecommendedTasksScreen$lambda$6(mutableState);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    z = true;
                    RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$111117, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                }
                composerStartRestartGroup.endReplaceGroup();
                recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                composerStartRestartGroup.startReplaceGroup(1226189398);
                if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                    composer2 = composerStartRestartGroup;
                    i9 = 5004770;
                    i8 = 54;
                } else {
                    composerStartRestartGroup.startReplaceGroup(r18);
                    objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        mutableState8 = mutableState2;
                        objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                    } else {
                        mutableState8 = mutableState2;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    i8 = 54;
                    composer2 = composerStartRestartGroup;
                    i9 = 5004770;
                    DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i11) {
                            if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                            }
                            MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                            MikaColors mikaColors = colors;
                            ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Modifier.Companion companion117 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion117);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                            RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                            composer3.startReplaceGroup(1732355487);
                            if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                            }
                            composer3.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                    Unit unit111111 = Unit.INSTANCE;
                    Unit unit111112 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                    composer2.startReplaceGroup(i9);
                    objRememberedValue13 = composer2.rememberedValue();
                    if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                        mutableState9 = mutableState5;
                        objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue13);
                    } else {
                        mutableState9 = mutableState5;
                    }
                    composer2.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function9 = function6;
                function10 = function7;
                function11 = function8;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$39(store, onBack, function9, function10, function11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= CpioConstants.C_ISBLK;
        function5 = function2;
        if ((i3 & 9363) == 9362) {
            if (i10 != 0) {
                function6 = null;
            } else {
                function6 = function3;
            }
            if (i4 != 0) {
                function7 = null;
            } else {
                function7 = function4;
            }
            if (i6 != 0) {
                function8 = null;
            } else {
                function8 = function5;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1357381934, i3, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen (RecommendedTasksScreen.kt:62)");
            }
            ProvidableCompositionLocal<Context> localContext14 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume14 = composerStartRestartGroup.consume(localContext14);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            applicationContext = ((Context) objConsume14).getApplicationContext();
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged = composerStartRestartGroup.changed(store);
            Object objRememberedValue117 = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                    }
                }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                    }
                });
                composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
            } else {
                store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                    }
                }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                    }
                });
                composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateCollectAsState117 = SnapshotStateKt.collectAsState(store.getTasks(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState118 = SnapshotStateKt.collectAsState(store.getUnreadable(), null, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            mutableState4 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            mutableState5 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            mutableState6 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller14 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller14);
                objRememberedValue7 = compositionScopedCoroutineScopeCanceller14;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue7).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ScrollState scrollStateRememberScrollState14 = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            mutableState7 = (MutableState) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            List<RecommendedTask> listRecommendedTasksScreen$lambda$16 = RecommendedTasksScreen$lambda$3(stateCollectAsState117);
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRecommendedTasksScreen$lambda$16, 10));
            it = listRecommendedTasksScreen$lambda$16.iterator();
            while (it.hasNext()) {
                arrayList.add(((RecommendedTask) it.next()).getId());
            }
            ArrayList arrayList15 = arrayList;
            composerStartRestartGroup.startReplaceGroup(5004770);
            objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$28$lambda$27(mutableState7);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            Function0 function115 = (Function0) objRememberedValue9;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChangedInstance = composerStartRestartGroup.changedInstance(store);
            recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                coroutineScope2 = coroutineScope;
                if (recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                }
                composerStartRestartGroup.endReplaceGroup();
                reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList15, scrollStateRememberScrollState14, function115, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                String strStringResource117 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                Modifier.Companion companion117 = Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance2) {
                    objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                } else {
                    objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                composerStartRestartGroup.endReplaceGroup();
                PageKt.PageScaffold(strStringResource117, onBack, null, scrollStateRememberScrollState14, OnGloballyPositionedModifierKt.onGloballyPositioned(companion117, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState118, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState117, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                composerStartRestartGroup.startReplaceGroup(1226181815);
                if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                    RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$111118 = RecommendedTasksScreen$lambda$6(mutableState);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    z = true;
                    RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$111118, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                } else {
                    RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$111119 = RecommendedTasksScreen$lambda$6(mutableState);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    z = true;
                    RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$111119, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                }
                composerStartRestartGroup.endReplaceGroup();
                recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                composerStartRestartGroup.startReplaceGroup(1226189398);
                if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                    composer2 = composerStartRestartGroup;
                    i9 = 5004770;
                    i8 = 54;
                } else {
                    composerStartRestartGroup.startReplaceGroup(r18);
                    objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        mutableState8 = mutableState2;
                        objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                    } else {
                        mutableState8 = mutableState2;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    i8 = 54;
                    composer2 = composerStartRestartGroup;
                    i9 = 5004770;
                    DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i11) {
                            if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                            }
                            MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                            MikaColors mikaColors = colors;
                            ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Modifier.Companion companion118 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion118);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                            RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                            composer3.startReplaceGroup(1732355487);
                            if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                            }
                            composer3.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                    Unit unit111113 = Unit.INSTANCE;
                    Unit unit111114 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                    composer2.startReplaceGroup(i9);
                    objRememberedValue13 = composer2.rememberedValue();
                    if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                        mutableState9 = mutableState5;
                        objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue13);
                    } else {
                        mutableState9 = mutableState5;
                    }
                    composer2.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function9 = function6;
                function10 = function7;
                function11 = function8;
            } else {
                coroutineScope2 = coroutineScope;
            }
            recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = new RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1(store, mutableState7, null);
            composerStartRestartGroup.updateRememberedValue(recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue);
            composerStartRestartGroup.endReplaceGroup();
            reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList15, scrollStateRememberScrollState14, function115, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            String strStringResource118 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
            Modifier.Companion companion118 = Modifier.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
            objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance2) {
                objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            } else {
                objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            composerStartRestartGroup.endReplaceGroup();
            PageKt.PageScaffold(strStringResource118, onBack, null, scrollStateRememberScrollState14, OnGloballyPositionedModifierKt.onGloballyPositioned(companion118, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState118, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState117, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
            composerStartRestartGroup.startReplaceGroup(1226181815);
            if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$1111110 = RecommendedTasksScreen$lambda$6(mutableState);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                }
                composerStartRestartGroup.endReplaceGroup();
                z = true;
                RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$1111110, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
            } else {
                RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$1111111 = RecommendedTasksScreen$lambda$6(mutableState);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                }
                composerStartRestartGroup.endReplaceGroup();
                z = true;
                RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$1111111, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
            }
            composerStartRestartGroup.endReplaceGroup();
            recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
            composerStartRestartGroup.startReplaceGroup(1226189398);
            if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                composer2 = composerStartRestartGroup;
                i9 = 5004770;
                i8 = 54;
            } else {
                composerStartRestartGroup.startReplaceGroup(r18);
                objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    mutableState8 = mutableState2;
                    objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                } else {
                    mutableState8 = mutableState2;
                }
                composerStartRestartGroup.endReplaceGroup();
                i8 = 54;
                composer2 = composerStartRestartGroup;
                i9 = 5004770;
                DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i11) {
                        if ((i11 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                        }
                        MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                        MikaColors mikaColors = colors;
                        ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Modifier.Companion companion119 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion119);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                        RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                        composer3.startReplaceGroup(1732355487);
                        if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                            TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                        }
                        composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                Unit unit111115 = Unit.INSTANCE;
                Unit unit111116 = Unit.INSTANCE;
            }
            composer2.endReplaceGroup();
            if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                composer2.startReplaceGroup(i9);
                objRememberedValue13 = composer2.rememberedValue();
                if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    mutableState9 = mutableState5;
                    objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue13);
                } else {
                    mutableState9 = mutableState5;
                }
                composer2.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function9 = function6;
            function10 = function7;
            function11 = function8;
        } else {
            if (i10 != 0) {
                function6 = null;
            } else {
                function6 = function3;
            }
            if (i4 != 0) {
                function7 = null;
            } else {
                function7 = function4;
            }
            if (i6 != 0) {
                function8 = null;
            } else {
                function8 = function5;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1357381934, i3, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen (RecommendedTasksScreen.kt:62)");
            }
            ProvidableCompositionLocal<Context> localContext15 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume15 = composerStartRestartGroup.consume(localContext15);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            applicationContext = ((Context) objConsume15).getApplicationContext();
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged = composerStartRestartGroup.changed(store);
            Object objRememberedValue118 = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                    }
                }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                    }
                });
                composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
            } else {
                store.ensureLoaded(new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$0(applicationContext);
                    }
                }, new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$2$lambda$1();
                    }
                });
                composerStartRestartGroup.updateRememberedValue(Unit.INSTANCE);
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateCollectAsState119 = SnapshotStateKt.collectAsState(store.getTasks(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState1110 = SnapshotStateKt.collectAsState(store.getUnreadable(), null, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            mutableState4 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            mutableState5 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            mutableState6 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller15 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller15);
                objRememberedValue7 = compositionScopedCoroutineScopeCanceller15;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue7).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ScrollState scrollStateRememberScrollState15 = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            mutableState7 = (MutableState) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            List<RecommendedTask> listRecommendedTasksScreen$lambda$17 = RecommendedTasksScreen$lambda$3(stateCollectAsState119);
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRecommendedTasksScreen$lambda$17, 10));
            it = listRecommendedTasksScreen$lambda$17.iterator();
            while (it.hasNext()) {
                arrayList.add(((RecommendedTask) it.next()).getId());
            }
            ArrayList arrayList16 = arrayList;
            composerStartRestartGroup.startReplaceGroup(5004770);
            objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$28$lambda$27(mutableState7);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            Function0 function116 = (Function0) objRememberedValue9;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChangedInstance = composerStartRestartGroup.changedInstance(store);
            recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                coroutineScope2 = coroutineScope;
                if (recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                }
                composerStartRestartGroup.endReplaceGroup();
                reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList16, scrollStateRememberScrollState15, function116, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                String strStringResource119 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
                Modifier.Companion companion119 = Modifier.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance2) {
                    objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                } else {
                    objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                composerStartRestartGroup.endReplaceGroup();
                PageKt.PageScaffold(strStringResource119, onBack, null, scrollStateRememberScrollState15, OnGloballyPositionedModifierKt.onGloballyPositioned(companion119, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState1110, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState119, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
                composerStartRestartGroup.startReplaceGroup(1226181815);
                if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                    RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$1111112 = RecommendedTasksScreen$lambda$6(mutableState);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    z = true;
                    RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$1111112, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                } else {
                    RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$1111113 = RecommendedTasksScreen$lambda$6(mutableState);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    z = true;
                    RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$1111113, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
                }
                composerStartRestartGroup.endReplaceGroup();
                recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
                composerStartRestartGroup.startReplaceGroup(1226189398);
                if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                    composer2 = composerStartRestartGroup;
                    i9 = 5004770;
                    i8 = 54;
                } else {
                    composerStartRestartGroup.startReplaceGroup(r18);
                    objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        mutableState8 = mutableState2;
                        objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                    } else {
                        mutableState8 = mutableState2;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    i8 = 54;
                    composer2 = composerStartRestartGroup;
                    i9 = 5004770;
                    DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i11) {
                            if ((i11 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                            }
                            MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                            MikaColors mikaColors = colors;
                            ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Modifier.Companion companion1110 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion1110);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                            RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                            composer3.startReplaceGroup(1732355487);
                            if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                                TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                            }
                            composer3.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                    Unit unit111117 = Unit.INSTANCE;
                    Unit unit111118 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                    composer2.startReplaceGroup(i9);
                    objRememberedValue13 = composer2.rememberedValue();
                    if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                        mutableState9 = mutableState5;
                        objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue13);
                    } else {
                        mutableState9 = mutableState5;
                    }
                    composer2.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function9 = function6;
                function10 = function7;
                function11 = function8;
            } else {
                coroutineScope2 = coroutineScope;
            }
            recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue = new RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1(store, mutableState7, null);
            composerStartRestartGroup.updateRememberedValue(recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue);
            composerStartRestartGroup.endReplaceGroup();
            reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList16, scrollStateRememberScrollState15, function116, (Function2) recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            String strStringResource1110 = StringResources_androidKt.stringResource(R.string.recommendations_title, composerStartRestartGroup, 0);
            Modifier.Companion companion1110 = Modifier.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChangedInstance2 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
            objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance2) {
                objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            } else {
                objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$31$lambda$30(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            composerStartRestartGroup.endReplaceGroup();
            PageKt.PageScaffold(strStringResource1110, onBack, null, scrollStateRememberScrollState15, OnGloballyPositionedModifierKt.onGloballyPositioned(companion1110, (Function1) objRememberedValue10), ComposableLambdaKt.rememberComposableLambda(508311513, true, new C17633(function7, function8, colors, function6, stateCollectAsState1110, mutableState6, mutableState5, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState119, mutableState, mutableState3, mutableState2, mutableState4, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
            composerStartRestartGroup.startReplaceGroup(1226181815);
            if (RecommendedTasksScreen$lambda$15(mutableState4)) {
                RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$1111114 = RecommendedTasksScreen$lambda$6(mutableState);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                }
                composerStartRestartGroup.endReplaceGroup();
                z = true;
                RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$1111114, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
            } else {
                RecommendedTask recommendedTaskRecommendedTasksScreen$lambda$1111115 = RecommendedTasksScreen$lambda$6(mutableState);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$33$lambda$32(mutableState4, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                }
                composerStartRestartGroup.endReplaceGroup();
                z = true;
                RecommendedTaskDialog(store, recommendedTaskRecommendedTasksScreen$lambda$1111115, (Function0) objRememberedValue11, null, composerStartRestartGroup, (i3 & 14) | 384, 8);
            }
            composerStartRestartGroup.endReplaceGroup();
            recommendedTaskRecommendedTasksScreen$lambda$9 = RecommendedTasksScreen$lambda$9(mutableState2);
            composerStartRestartGroup.startReplaceGroup(1226189398);
            if (recommendedTaskRecommendedTasksScreen$lambda$9 == null) {
                composer2 = composerStartRestartGroup;
                i9 = 5004770;
                i8 = 54;
            } else {
                composerStartRestartGroup.startReplaceGroup(r18);
                objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    mutableState8 = mutableState2;
                    objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(mutableState8);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                } else {
                    mutableState8 = mutableState2;
                }
                composerStartRestartGroup.endReplaceGroup();
                i8 = 54;
                composer2 = composerStartRestartGroup;
                i9 = 5004770;
                DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$361221910$app_release(), ComposableLambdaKt.rememberComposableLambda(-196762153, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$5$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i11) {
                        if ((i11 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-196762153, i11, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:164)");
                        }
                        MutableState<RecommendedTaskError> mutableState10 = mutableState3;
                        MikaColors mikaColors = colors;
                        ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Modifier.Companion companion1111 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion1111);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                        RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$12 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$12(mutableState10);
                        composer3.startReplaceGroup(1732355487);
                        if (recommendedTaskErrorRecommendedTasksScreen$lambda$12 != null) {
                            TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$12, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                        }
                        composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-754746216, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$3(coroutineScope2, store, recommendedTaskRecommendedTasksScreen$lambda$9, mutableState8, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1312730279, z, new RecommendedTasksScreenKt$RecommendedTasksScreen$5$4(mutableState8), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                Unit unit111119 = Unit.INSTANCE;
                Unit unit1111110 = Unit.INSTANCE;
            }
            composer2.endReplaceGroup();
            if (RecommendedTasksScreen$lambda$18(mutableState5)) {
                composer2.startReplaceGroup(i9);
                objRememberedValue13 = composer2.rememberedValue();
                if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    mutableState9 = mutableState5;
                    objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$38$lambda$37(mutableState9);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue13);
                } else {
                    mutableState9 = mutableState5;
                }
                composer2.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$310547085$app_release(), ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8934getLambda$1840936050$app_release(), ComposableLambdaKt.rememberComposableLambda(302548111, true, new C17647(coroutineScope2, store, mutableState9, mutableState6), composer2, i8), ComposableLambdaKt.rememberComposableLambda(-1848935024, true, new C17658(mutableState9), composer2, i8), null, composer2, 224646, 66);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function9 = function6;
            function10 = function7;
            function11 = function8;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$39(store, onBack, function9, function10, function11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List RecommendedTasksScreen$lambda$2$lambda$0(Context context) {
        ChatCopy chatCopy = ChatCopy.INSTANCE;
        Intrinsics.checkNotNull(context);
        return chatCopy.retiredRecommendationSeeds(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List RecommendedTasksScreen$lambda$2$lambda$1() {
        return ChatCopy.INSTANCE.recommendationSeeds();
    }

    private static final RecommendedTask RecommendedTasksScreen$lambda$6(MutableState<RecommendedTask> mutableState) {
        return mutableState.getValue();
    }

    private static final RecommendedTask RecommendedTasksScreen$lambda$9(MutableState<RecommendedTask> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecommendedTaskError RecommendedTasksScreen$lambda$12(MutableState<RecommendedTaskError> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean RecommendedTasksScreen$lambda$15(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RecommendedTasksScreen$lambda$16(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean RecommendedTasksScreen$lambda$18(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RecommendedTasksScreen$lambda$19(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RecommendedTasksScreen$lambda$21(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RecommendedTasksScreen$lambda$22(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecommendedTaskError RecommendedTasksScreen$lambda$24(MutableState<RecommendedTaskError> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedTasksScreen$lambda$28$lambda$27(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RecommendedTasksScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C17633 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $adding$delegate;
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ MutableState<RecommendedTaskError> $deleteError$delegate;
        final /* synthetic */ MutableState<RecommendedTask> $deleting$delegate;
        final /* synthetic */ MutableState<RecommendedTask> $editing$delegate;
        final /* synthetic */ Function0<Unit> $onOpenChecklists;
        final /* synthetic */ Function0<Unit> $onOpenWorkflows;
        final /* synthetic */ Function1<RecommendedTask, Unit> $onPick;
        final /* synthetic */ ReorderableRowsState $reorder;
        final /* synthetic */ MutableState<RecommendedTaskError> $reorderError$delegate;
        final /* synthetic */ MutableState<Boolean> $resetError$delegate;
        final /* synthetic */ MutableState<Boolean> $resetting$delegate;
        final /* synthetic */ State<List<RecommendedTask>> $tasks$delegate;
        final /* synthetic */ State<Boolean> $unreadable$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        C17633(Function0<Unit> function0, Function0<Unit> function1, MikaColors mikaColors, Function1<? super RecommendedTask, Unit> function2, State<Boolean> state, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, ReorderableRowsState reorderableRowsState, State<? extends List<RecommendedTask>> state2, MutableState<RecommendedTask> mutableState3, MutableState<RecommendedTaskError> mutableState4, MutableState<RecommendedTask> mutableState5, MutableState<Boolean> mutableState6, MutableState<RecommendedTaskError> mutableState7) {
            this.$onOpenChecklists = function0;
            this.$onOpenWorkflows = function1;
            this.$c = mikaColors;
            this.$onPick = function2;
            this.$unreadable$delegate = state;
            this.$resetError$delegate = mutableState;
            this.$resetting$delegate = mutableState2;
            this.$reorder = reorderableRowsState;
            this.$tasks$delegate = state2;
            this.$editing$delegate = mutableState3;
            this.$deleteError$delegate = mutableState4;
            this.$deleting$delegate = mutableState5;
            this.$adding$delegate = mutableState6;
            this.$reorderError$delegate = mutableState7;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(MutableState mutableState) {
            RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$19(mutableState, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$3$4, reason: invalid class name */
        /* JADX INFO: compiled from: RecommendedTasksScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $adding$delegate;
            final /* synthetic */ MikaColors $c;
            final /* synthetic */ MutableState<RecommendedTaskError> $deleteError$delegate;
            final /* synthetic */ MutableState<RecommendedTask> $deleting$delegate;
            final /* synthetic */ MutableState<RecommendedTask> $editing$delegate;
            final /* synthetic */ Function1<RecommendedTask, Unit> $onPick;
            final /* synthetic */ ReorderableRowsState $reorder;
            final /* synthetic */ State<List<RecommendedTask>> $tasks$delegate;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass4(ReorderableRowsState reorderableRowsState, State<? extends List<RecommendedTask>> state, Function1<? super RecommendedTask, Unit> function1, MutableState<RecommendedTask> mutableState, MikaColors mikaColors, MutableState<RecommendedTaskError> mutableState2, MutableState<RecommendedTask> mutableState3, MutableState<Boolean> mutableState4) {
                this.$reorder = reorderableRowsState;
                this.$tasks$delegate = state;
                this.$onPick = function1;
                this.$editing$delegate = mutableState;
                this.$c = mikaColors;
                this.$deleteError$delegate = mutableState2;
                this.$deleting$delegate = mutableState3;
                this.$adding$delegate = mutableState4;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1(ReorderableRowsState reorderableRowsState, MutableState mutableState) {
                if (!reorderableRowsState.getBusy()) {
                    RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$16(mutableState, true);
                }
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Composer composer2;
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(691851152, i, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:109)");
                }
                if (RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$3(this.$tasks$delegate).isEmpty()) {
                    composer.startReplaceGroup(-610336313);
                    RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getMessage(), StringResources_androidKt.stringResource(R.string.recommendations_empty, composer, 0), StringResources_androidKt.stringResource(R.string.recommendations_empty_sub, composer, 0), true, 0L, null, null, null, 0L, null, null, 0, null, null, composer, 3078, 0, 16368);
                    composer.endReplaceGroup();
                    composer2 = composer;
                } else {
                    composer2 = composer;
                    composer2.startReplaceGroup(-609998630);
                    List listRecommendedTasksScreen$lambda$3 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$3(this.$tasks$delegate);
                    ReorderableRowsState reorderableRowsState = this.$reorder;
                    Function1<RecommendedTask, Unit> function1 = this.$onPick;
                    MutableState<RecommendedTask> mutableState = this.$editing$delegate;
                    MikaColors mikaColors = this.$c;
                    MutableState<RecommendedTaskError> mutableState2 = this.$deleteError$delegate;
                    MutableState<RecommendedTask> mutableState3 = this.$deleting$delegate;
                    int i2 = 0;
                    for (Object obj : listRecommendedTasksScreen$lambda$3) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        RecommendedTask recommendedTask = (RecommendedTask) obj;
                        composer2.startMovableGroup(149914177, recommendedTask.getId());
                        ReorderableRowsKt.ReorderableRow(reorderableRowsState, recommendedTask.getId(), i2, "recommendations-drag-" + recommendedTask.getId(), ComposableLambdaKt.rememberComposableLambda(-781546861, true, new RecommendedTasksScreenKt$RecommendedTasksScreen$3$4$1$1(recommendedTask, reorderableRowsState, function1, mutableState, mikaColors, mutableState2, mutableState3), composer2, 54), composer, CpioConstants.C_ISBLK);
                        composer.endMovableGroup();
                        i2 = i3;
                    }
                    composer.endReplaceGroup();
                }
                if (RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$3(this.$tasks$delegate).size() < 50) {
                    ImageVector plus = MikaIcons.INSTANCE.getPlus();
                    String strStringResource = StringResources_androidKt.stringResource(R.string.recommendations_add, composer2, 0);
                    composer2.startReplaceGroup(-1633490746);
                    boolean zChangedInstance = composer2.changedInstance(this.$reorder);
                    final ReorderableRowsState reorderableRowsState2 = this.$reorder;
                    final MutableState<Boolean> mutableState4 = this.$adding$delegate;
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$3$4$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.C17633.AnonymousClass4.invoke$lambda$2$lambda$1(reorderableRowsState2, mutableState4);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    RowsKt.m9161ListRowkE2Emc(plus, strStringResource, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, null, composer, 3078, 0, 15860);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        public final void invoke(ColumnScope PageScaffold, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(508311513, i, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous> (RecommendedTasksScreen.kt:91)");
            }
            Function0<Unit> function0 = this.$onOpenChecklists;
            composer.startReplaceGroup(-1138906717);
            if (function0 != null) {
                RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getListChecks(), StringResources_androidKt.stringResource(R.string.checklists_title, composer, 0), null, true, 0L, null, null, null, 0L, function0, null, 0, null, null, composer, 3078, 0, 15860);
                Unit unit = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            Function0<Unit> function1 = this.$onOpenWorkflows;
            composer.startReplaceGroup(-1138901474);
            if (function1 != null) {
                RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getRoute(), StringResources_androidKt.stringResource(R.string.workflows_title, composer, 0), null, false, 0L, null, null, null, 0L, function1, null, 0, null, null, composer, 3078, 0, 15860);
                Unit unit2 = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            if (RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$4(this.$unreadable$delegate)) {
                composer.startReplaceGroup(-946039397);
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.recommendations_unreadable, composer, 0), null, this.$c.getBad(), composer, 0, 2);
                composer.startReplaceGroup(-1138893096);
                if (RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$21(this.$resetError$delegate)) {
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.recommendations_save_failed, composer, 0), null, this.$c.getBad(), composer, 0, 2);
                }
                composer.endReplaceGroup();
                String strStringResource = StringResources_androidKt.stringResource(R.string.recommendations_reset, composer, 0);
                composer.startReplaceGroup(5004770);
                final MutableState<Boolean> mutableState = this.$resetting$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.C17633.invoke$lambda$3$lambda$2(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                ControlsKt.MikaButton(strStringResource, (Function0) objRememberedValue, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null), ButtonKind.Secondary, ButtonSize.Medium, false, composer, 28080, 32);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-945479971);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(691851152, true, new AnonymousClass4(this.$reorder, this.$tasks$delegate, this.$onPick, this.$editing$delegate, this.$c, this.$deleteError$delegate, this.$deleting$delegate, this.$adding$delegate), composer, 54), composer, 48, 1);
                composer.startReplaceGroup(-1138814296);
                if (RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$3(this.$tasks$delegate).size() >= 50) {
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.recommendations_too_many, new Object[]{50}, composer, 0), null, 0L, composer, 0, 6);
                }
                composer.endReplaceGroup();
                RecommendedTaskError recommendedTaskErrorRecommendedTasksScreen$lambda$24 = RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$24(this.$reorderError$delegate);
                composer.startReplaceGroup(-1138807949);
                if (recommendedTaskErrorRecommendedTasksScreen$lambda$24 != null) {
                    RowsKt.m9157FooterNoteFNF3uiM(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTasksScreen$lambda$24, composer, 0), null, this.$c.getBad(), composer, 0, 2);
                    Unit unit3 = Unit.INSTANCE;
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1138805635);
                if (this.$onPick == null && RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$3(this.$tasks$delegate).size() > 1) {
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.recommendations_drag_hint, composer, 0), null, 0L, composer, 0, 6);
                }
                composer.endReplaceGroup();
                if (this.$onPick == null) {
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.recommendations_footer, composer, 0), null, 0L, composer, 0, 6);
                }
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedTasksScreen$lambda$31$lambda$30(ReorderableRowsState reorderableRowsState, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        reorderableRowsState.setViewport(LayoutCoordinatesKt.boundsInWindow(it));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedTasksScreen$lambda$33$lambda$32(MutableState mutableState, MutableState mutableState2) {
        RecommendedTasksScreen$lambda$16(mutableState, false);
        mutableState2.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedTasksScreen$lambda$36$lambda$35$lambda$34(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedTasksScreen$lambda$38$lambda$37(MutableState mutableState) {
        RecommendedTasksScreen$lambda$19(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$7, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RecommendedTasksScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C17647 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $resetError$delegate;
        final /* synthetic */ MutableState<Boolean> $resetting$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ RecommendedTaskStore $store;

        C17647(CoroutineScope coroutineScope, RecommendedTaskStore recommendedTaskStore, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2) {
            this.$scope = coroutineScope;
            this.$store = recommendedTaskStore;
            this.$resetting$delegate = mutableState;
            this.$resetError$delegate = mutableState2;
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
                ComposerKt.traceEventStart(302548111, i, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous> (RecommendedTasksScreen.kt:186)");
            }
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$store);
            final CoroutineScope coroutineScope = this.$scope;
            final MutableState<Boolean> mutableState = this.$resetting$delegate;
            final RecommendedTaskStore recommendedTaskStore = this.$store;
            final MutableState<Boolean> mutableState2 = this.$resetError$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$7$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.C17647.invoke$lambda$1$lambda$0(coroutineScope, mutableState, recommendedTaskStore, mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "recommendations-reset"), false, null, null, null, null, null, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$601861388$app_release(), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CoroutineScope coroutineScope, MutableState mutableState, RecommendedTaskStore recommendedTaskStore, MutableState mutableState2) {
            RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$19(mutableState, false);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new RecommendedTasksScreenKt$RecommendedTasksScreen$7$1$1$1(recommendedTaskStore, mutableState2, null), 3, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$8, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RecommendedTasksScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C17658 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $resetting$delegate;

        C17658(MutableState<Boolean> mutableState) {
            this.$resetting$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$19(mutableState, false);
            return Unit.INSTANCE;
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
                ComposerKt.traceEventStart(-1848935024, i, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous> (RecommendedTasksScreen.kt:194)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$resetting$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$8$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.C17658.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8933getLambda$1549621747$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:104:0x0206  */
    /* JADX WARN: Code duplicated, block: B:107:0x0234  */
    /* JADX WARN: Code duplicated, block: B:110:0x025c  */
    /* JADX WARN: Code duplicated, block: B:113:0x0263  */
    /* JADX WARN: Code duplicated, block: B:115:0x026b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0309  */
    /* JADX WARN: Code duplicated, block: B:120:0x031b  */
    /* JADX WARN: Code duplicated, block: B:122:0x0323  */
    /* JADX WARN: Code duplicated, block: B:126:0x0384  */
    /* JADX WARN: Code duplicated, block: B:129:0x038d  */
    /* JADX WARN: Code duplicated, block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:71:0x010c  */
    /* JADX WARN: Code duplicated, block: B:72:0x010e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0113  */
    /* JADX WARN: Code duplicated, block: B:76:0x0115  */
    /* JADX WARN: Code duplicated, block: B:79:0x011d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0129  */
    /* JADX WARN: Code duplicated, block: B:86:0x014c  */
    /* JADX WARN: Code duplicated, block: B:87:0x014e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0155  */
    /* JADX WARN: Code duplicated, block: B:92:0x015d  */
    /* JADX WARN: Code duplicated, block: B:95:0x018d  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b9  */
    public static final void RecommendedTaskDialog(final RecommendedTaskStore store, final RecommendedTask recommendedTask, final Function0<Unit> onDismiss, String str, Composer composer, final int i, final int i2) {
        int i3;
        String str2;
        int i4;
        final String str3;
        int i5;
        boolean z;
        int i6;
        boolean z2;
        boolean z3;
        Object objRememberedValue;
        String str4;
        boolean z4;
        boolean z5;
        boolean z6;
        Object objRememberedValue2;
        final String str5;
        MutableState mutableStateRememberSaveable;
        boolean z7;
        Object objRememberedValue3;
        MutableState mutableState;
        Object objRememberedValue4;
        final MutableState mutableState2;
        Object objRememberedValue5;
        MutableState mutableState3;
        Object objRememberedValue6;
        MutableState mutableState4;
        Object objRememberedValue7;
        final MutableState mutableState5;
        Object objRememberedValue8;
        boolean z8;
        Object objRememberedValue9;
        final String str6;
        Composer composer2;
        boolean zChanged;
        Object objRememberedValue10;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer composerStartRestartGroup = composer.startRestartGroup(-81812333);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(store) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(recommendedTask) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onDismiss) ? 256 : 128;
        }
        int i7 = i2 & 8;
        if (i7 == 0) {
            if ((i & 3072) == 0) {
                str2 = str;
                i3 |= composerStartRestartGroup.changed(str2) ? 2048 : 1024;
            }
            i4 = i3;
            if ((i4 & 1171) != 1170 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                str6 = str2;
                composer2 = composerStartRestartGroup;
            } else {
                if (i7 != 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-81812333, i4, -1, "com.wangzan101.mika.task.ui.RecommendedTaskDialog (RecommendedTasksScreen.kt:200)");
                }
                Object[] objArr = new Object[0];
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                i5 = i4 & 112;
                if (i5 == 32) {
                    z = true;
                } else {
                    z = false;
                }
                i6 = i4 & 7168;
                if (i6 == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z | z2;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z3 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$41$lambda$40(recommendedTask, str3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                str4 = str3;
                MutableState mutableState6 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 0, 6);
                Object[] objArr2 = new Object[0];
                Saver<TextFieldValue, Object> saver = TextFieldValue.INSTANCE.getSaver();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                if (i5 == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (i6 == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z4 | z5;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!z6 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    str5 = str4;
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$45$lambda$44(recommendedTask, str5);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    str5 = str4;
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableStateRememberSaveable = RememberSaveableKt.rememberSaveable(objArr2, (Saver) saver, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 4);
                Object[] objArr3 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(5004770);
                if (i5 == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!z7 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$49$lambda$48(recommendedTask);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr3, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 0, 6);
                Object[] objArr4 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$53$lambda$52();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr4, (Saver) null, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 6);
                Object[] objArr5 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$57$lambda$56();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState3 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr5, (Saver) null, (String) null, (Function0) objRememberedValue5, composerStartRestartGroup, 3072, 6);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState4 = (MutableState) objRememberedValue6;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                mutableState5 = (MutableState) objRememberedValue7;
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                    objRememberedValue8 = compositionScopedCoroutineScopeCanceller;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue8).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                z8 = (i4 & 896) == 256;
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (!z8 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$67$lambda$66(onDismiss, mutableState5);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                composerStartRestartGroup.endReplaceGroup();
                str6 = str5;
                composer2 = composerStartRestartGroup;
                DialogKt.MikaDialog((Function0) objRememberedValue9, null, ComposableLambdaKt.rememberComposableLambda(-279357828, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt.RecommendedTaskDialog.2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i8) {
                        if ((i8 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-279357828, i8, -1, "com.wangzan101.mika.task.ui.RecommendedTaskDialog.<anonymous> (RecommendedTasksScreen.kt:230)");
                        }
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(recommendedTask == null ? R.string.recommendations_add : R.string.recommendations_edit, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1240983043, true, new AnonymousClass3(mutableState6, mutableStateRememberSaveable, mutableState2, mutableState5, mutableState4), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(2092359038, true, new AnonymousClass4(mutableState6, mutableStateRememberSaveable, mutableState, coroutineScope, recommendedTask, store, onDismiss, mutableState5, mutableState4), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1130733823, true, new AnonymousClass5(onDismiss, mutableState5), composerStartRestartGroup, 54), new DialogProperties(false, false, false, 5, (DefaultConstructorMarker) null), composer2, 1797504, 2);
                if (RecommendedTaskDialog$lambda$54(mutableState2)) {
                    composer2.startReplaceGroup(5004770);
                    zChanged = composer2.changed(mutableState2);
                    objRememberedValue10 = composer2.rememberedValue();
                    if (!zChanged || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$69$lambda$68(mutableState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue10);
                    }
                    composer2.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue10, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8935getLambda$2051369385$app_release(), ComposableLambdaKt.rememberComposableLambda(-2041598824, true, new AnonymousClass7(mutableState3, mutableState5), composer2, 54), ComposableLambdaKt.rememberComposableLambda(-2031828263, true, new AnonymousClass8(mutableState3, mutableStateRememberSaveable, mutableState, mutableState2, mutableState5, mutableState4), composer2, 54), ComposableLambdaKt.rememberComposableLambda(-2022057702, true, new AnonymousClass9(mutableState2), composer2, 54), null, composer2, 224640, 66);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$70(store, recommendedTask, onDismiss, str6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        str2 = str;
        i4 = i3;
        if ((i4 & 1171) != 1170) {
            if (i7 != 0) {
                str3 = "";
            } else {
                str3 = str2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-81812333, i4, -1, "com.wangzan101.mika.task.ui.RecommendedTaskDialog (RecommendedTasksScreen.kt:200)");
            }
            Object[] objArr6 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            i5 = i4 & 112;
            if (i5 == 32) {
                z = true;
            } else {
                z = false;
            }
            i6 = i4 & 7168;
            if (i6 == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z | z2;
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z3) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$41$lambda$40(recommendedTask, str3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$41$lambda$40(recommendedTask, str3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            str4 = str3;
            MutableState mutableState7 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr6, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 0, 6);
            Object[] objArr7 = new Object[0];
            Saver<TextFieldValue, Object> saver2 = TextFieldValue.INSTANCE.getSaver();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            if (i5 == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (i6 == 2048) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = z4 | z5;
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z6) {
                str5 = str4;
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$45$lambda$44(recommendedTask, str5);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                str5 = str4;
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$45$lambda$44(recommendedTask, str5);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableStateRememberSaveable = RememberSaveableKt.rememberSaveable(objArr7, (Saver) saver2, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 4);
            Object[] objArr8 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(5004770);
            if (i5 == 32) {
                z7 = true;
            } else {
                z7 = false;
            }
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (!z7) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$49$lambda$48(recommendedTask);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$49$lambda$48(recommendedTask);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr8, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 0, 6);
            Object[] objArr9 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$53$lambda$52();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr9, (Saver) null, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 6);
            Object[] objArr10 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$57$lambda$56();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState3 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr10, (Saver) null, (String) null, (Function0) objRememberedValue5, composerStartRestartGroup, 3072, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            mutableState4 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            mutableState5 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller2);
                objRememberedValue8 = compositionScopedCoroutineScopeCanceller2;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope2 = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue8).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            if ((i4 & 896) == 256) {
            }
            objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (!z8) {
                objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$67$lambda$66(onDismiss, mutableState5);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            } else {
                objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$67$lambda$66(onDismiss, mutableState5);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            composerStartRestartGroup.endReplaceGroup();
            str6 = str5;
            composer2 = composerStartRestartGroup;
            DialogKt.MikaDialog((Function0) objRememberedValue9, null, ComposableLambdaKt.rememberComposableLambda(-279357828, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt.RecommendedTaskDialog.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i8) {
                    if ((i8 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-279357828, i8, -1, "com.wangzan101.mika.task.ui.RecommendedTaskDialog.<anonymous> (RecommendedTasksScreen.kt:230)");
                    }
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(recommendedTask == null ? R.string.recommendations_add : R.string.recommendations_edit, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1240983043, true, new AnonymousClass3(mutableState7, mutableStateRememberSaveable, mutableState2, mutableState5, mutableState4), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(2092359038, true, new AnonymousClass4(mutableState7, mutableStateRememberSaveable, mutableState, coroutineScope2, recommendedTask, store, onDismiss, mutableState5, mutableState4), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1130733823, true, new AnonymousClass5(onDismiss, mutableState5), composerStartRestartGroup, 54), new DialogProperties(false, false, false, 5, (DefaultConstructorMarker) null), composer2, 1797504, 2);
            if (RecommendedTaskDialog$lambda$54(mutableState2)) {
                composer2.startReplaceGroup(5004770);
                zChanged = composer2.changed(mutableState2);
                objRememberedValue10 = composer2.rememberedValue();
                if (!zChanged) {
                    objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$69$lambda$68(mutableState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue10);
                } else {
                    objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$69$lambda$68(mutableState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue10);
                }
                composer2.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue10, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8935getLambda$2051369385$app_release(), ComposableLambdaKt.rememberComposableLambda(-2041598824, true, new AnonymousClass7(mutableState3, mutableState5), composer2, 54), ComposableLambdaKt.rememberComposableLambda(-2031828263, true, new AnonymousClass8(mutableState3, mutableStateRememberSaveable, mutableState, mutableState2, mutableState5, mutableState4), composer2, 54), ComposableLambdaKt.rememberComposableLambda(-2022057702, true, new AnonymousClass9(mutableState2), composer2, 54), null, composer2, 224640, 66);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            if (i7 != 0) {
                str3 = "";
            } else {
                str3 = str2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-81812333, i4, -1, "com.wangzan101.mika.task.ui.RecommendedTaskDialog (RecommendedTasksScreen.kt:200)");
            }
            Object[] objArr11 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            i5 = i4 & 112;
            if (i5 == 32) {
                z = true;
            } else {
                z = false;
            }
            i6 = i4 & 7168;
            if (i6 == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z | z2;
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z3) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$41$lambda$40(recommendedTask, str3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$41$lambda$40(recommendedTask, str3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            str4 = str3;
            MutableState mutableState8 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr11, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 0, 6);
            Object[] objArr12 = new Object[0];
            Saver<TextFieldValue, Object> saver3 = TextFieldValue.INSTANCE.getSaver();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            if (i5 == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (i6 == 2048) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = z4 | z5;
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z6) {
                str5 = str4;
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$45$lambda$44(recommendedTask, str5);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                str5 = str4;
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$45$lambda$44(recommendedTask, str5);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableStateRememberSaveable = RememberSaveableKt.rememberSaveable(objArr12, (Saver) saver3, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 4);
            Object[] objArr13 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(5004770);
            if (i5 == 32) {
                z7 = true;
            } else {
                z7 = false;
            }
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (!z7) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$49$lambda$48(recommendedTask);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$49$lambda$48(recommendedTask);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr13, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 0, 6);
            Object[] objArr14 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$53$lambda$52();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr14, (Saver) null, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 6);
            Object[] objArr15 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$57$lambda$56();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState3 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr15, (Saver) null, (String) null, (Function0) objRememberedValue5, composerStartRestartGroup, 3072, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            mutableState4 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            mutableState5 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller3);
                objRememberedValue8 = compositionScopedCoroutineScopeCanceller3;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope3 = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue8).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            if ((i4 & 896) == 256) {
            }
            objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (!z8) {
                objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$67$lambda$66(onDismiss, mutableState5);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            } else {
                objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$67$lambda$66(onDismiss, mutableState5);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            composerStartRestartGroup.endReplaceGroup();
            str6 = str5;
            composer2 = composerStartRestartGroup;
            DialogKt.MikaDialog((Function0) objRememberedValue9, null, ComposableLambdaKt.rememberComposableLambda(-279357828, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt.RecommendedTaskDialog.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i8) {
                    if ((i8 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-279357828, i8, -1, "com.wangzan101.mika.task.ui.RecommendedTaskDialog.<anonymous> (RecommendedTasksScreen.kt:230)");
                    }
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(recommendedTask == null ? R.string.recommendations_add : R.string.recommendations_edit, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1240983043, true, new AnonymousClass3(mutableState8, mutableStateRememberSaveable, mutableState2, mutableState5, mutableState4), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(2092359038, true, new AnonymousClass4(mutableState8, mutableStateRememberSaveable, mutableState, coroutineScope3, recommendedTask, store, onDismiss, mutableState5, mutableState4), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1130733823, true, new AnonymousClass5(onDismiss, mutableState5), composerStartRestartGroup, 54), new DialogProperties(false, false, false, 5, (DefaultConstructorMarker) null), composer2, 1797504, 2);
            if (RecommendedTaskDialog$lambda$54(mutableState2)) {
                composer2.startReplaceGroup(5004770);
                zChanged = composer2.changed(mutableState2);
                objRememberedValue10 = composer2.rememberedValue();
                if (!zChanged) {
                    objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$69$lambda$68(mutableState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue10);
                } else {
                    objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$69$lambda$68(mutableState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue10);
                }
                composer2.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue10, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8935getLambda$2051369385$app_release(), ComposableLambdaKt.rememberComposableLambda(-2041598824, true, new AnonymousClass7(mutableState3, mutableState5), composer2, 54), ComposableLambdaKt.rememberComposableLambda(-2031828263, true, new AnonymousClass8(mutableState3, mutableStateRememberSaveable, mutableState, mutableState2, mutableState5, mutableState4), composer2, 54), ComposableLambdaKt.rememberComposableLambda(-2022057702, true, new AnonymousClass9(mutableState2), composer2, 54), null, composer2, 224640, 66);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$70(store, recommendedTask, onDismiss, str6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState RecommendedTaskDialog$lambda$41$lambda$40(RecommendedTask recommendedTask, String str) {
        String strTake;
        if (recommendedTask == null || (strTake = recommendedTask.getTitle()) == null) {
            String str2 = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(str));
            if (str2 == null) {
                str2 = "";
            }
            strTake = StringsKt.take(str2, 60);
        }
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(strTake, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String RecommendedTaskDialog$lambda$42(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextFieldValue RecommendedTaskDialog$lambda$46(MutableState<TextFieldValue> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState RecommendedTaskDialog$lambda$45$lambda$44(RecommendedTask recommendedTask, String str) {
        String prompt;
        String str2 = (recommendedTask == null || (prompt = recommendedTask.getPrompt()) == null) ? str : prompt;
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(str2, TextRangeKt.TextRange(str2.length()), (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState RecommendedTaskDialog$lambda$49$lambda$48(RecommendedTask recommendedTask) {
        boolean z = false;
        if (recommendedTask != null && recommendedTask.getFillIn()) {
            z = true;
        }
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
    }

    private static final boolean RecommendedTaskDialog$lambda$50(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RecommendedTaskDialog$lambda$51(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState RecommendedTaskDialog$lambda$53$lambda$52() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean RecommendedTaskDialog$lambda$54(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RecommendedTaskDialog$lambda$55(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState RecommendedTaskDialog$lambda$57$lambda$56() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String RecommendedTaskDialog$lambda$58(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecommendedTaskError RecommendedTaskDialog$lambda$61(MutableState<RecommendedTaskError> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RecommendedTaskDialog$lambda$64(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RecommendedTaskDialog$lambda$65(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RecommendedTaskDialog$save(CoroutineScope coroutineScope, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<TextFieldValue> mutableState3, MutableState<Boolean> mutableState4, Function0<Unit> function0, RecommendedTask recommendedTask, RecommendedTaskStore recommendedTaskStore, MutableState<RecommendedTaskError> mutableState5) {
        if (RecommendedTaskDialog$lambda$64(mutableState)) {
            return;
        }
        String strRecommendedTaskDialog$lambda$42 = RecommendedTaskDialog$lambda$42(mutableState2);
        String text = RecommendedTaskDialog$lambda$46(mutableState3).getText();
        boolean zRecommendedTaskDialog$lambda$50 = RecommendedTaskDialog$lambda$50(mutableState4);
        RecommendedTaskDialog$lambda$65(mutableState, true);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new RecommendedTasksScreenKt$RecommendedTaskDialog$save$1(function0, recommendedTask, recommendedTaskStore, strRecommendedTaskDialog$lambda$42, text, zRecommendedTaskDialog$lambda$50, mutableState, mutableState5, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedTaskDialog$lambda$67$lambda$66(Function0 function0, MutableState mutableState) {
        if (!RecommendedTaskDialog$lambda$64(mutableState)) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTaskDialog$3, reason: invalid class name */
    /* JADX INFO: compiled from: RecommendedTasksScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $addingField$delegate;
        final /* synthetic */ MutableState<RecommendedTaskError> $error$delegate;
        final /* synthetic */ MutableState<TextFieldValue> $prompt$delegate;
        final /* synthetic */ MutableState<Boolean> $saving$delegate;
        final /* synthetic */ MutableState<String> $title$delegate;

        AnonymousClass3(MutableState<String> mutableState, MutableState<TextFieldValue> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<RecommendedTaskError> mutableState5) {
            this.$title$delegate = mutableState;
            this.$prompt$delegate = mutableState2;
            this.$addingField$delegate = mutableState3;
            this.$saving$delegate = mutableState4;
            this.$error$delegate = mutableState5;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$43(mutableState, it);
            RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$62(mutableState2, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$3$lambda$2(MutableState mutableState, MutableState mutableState2, TextFieldValue it) {
            Intrinsics.checkNotNullParameter(it, "it");
            RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$47(mutableState, it);
            RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$62(mutableState2, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$5$lambda$4(MutableState mutableState) {
            RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$55(mutableState, true);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            final MutableState<RecommendedTaskError> mutableState;
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1240983043, i, -1, "com.wangzan101.mika.task.ui.RecommendedTaskDialog.<anonymous> (RecommendedTasksScreen.kt:232)");
            }
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            final MutableState<String> mutableState2 = this.$title$delegate;
            final MutableState<TextFieldValue> mutableState3 = this.$prompt$delegate;
            final MutableState<Boolean> mutableState4 = this.$addingField$delegate;
            MutableState<Boolean> mutableState5 = this.$saving$delegate;
            final MutableState<RecommendedTaskError> mutableState6 = this.$error$delegate;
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
            String strRecommendedTaskDialog$lambda$42 = RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$42(mutableState2);
            boolean z = !RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$64(mutableState5);
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "saved-task-title");
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(mutableState2);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTaskDialog$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RecommendedTasksScreenKt.AnonymousClass3.invoke$lambda$7$lambda$1$lambda$0(mutableState2, mutableState6, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strRecommendedTaskDialog$lambda$42, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag, z, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$450346493$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1573248, 12582912, 917424);
            TextFieldValue textFieldValueRecommendedTaskDialog$lambda$46 = RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$46(mutableState3);
            boolean z2 = !RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$64(mutableState5);
            float f = 8;
            Modifier modifierTestTag2 = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), "saved-task-prompt");
            composer.startReplaceGroup(-1633490746);
            boolean zChanged2 = composer.changed(mutableState3);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState6;
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTaskDialog$3$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RecommendedTasksScreenKt.AnonymousClass3.invoke$lambda$7$lambda$3$lambda$2(mutableState3, mutableState, (TextFieldValue) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            } else {
                mutableState = mutableState6;
            }
            composer.endReplaceGroup();
            MutableState<RecommendedTaskError> mutableState7 = mutableState;
            TextFieldsKt.MikaTextField(textFieldValueRecommendedTaskDialog$lambda$46, (Function1<? super TextFieldValue, Unit>) objRememberedValue2, modifierTestTag2, z2, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8932getLambda$1546896012$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 8, 4, composer, 1573248, 905969664, 262064);
            boolean z3 = !RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$64(mutableState5);
            Modifier modifierTestTag3 = TestTagKt.testTag(Modifier.INSTANCE, "task-field-add");
            composer.startReplaceGroup(5004770);
            boolean zChanged3 = composer.changed(mutableState4);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTaskDialog$3$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.AnonymousClass3.invoke$lambda$7$lambda$5$lambda$4(mutableState4);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue3, modifierTestTag3, z3, null, null, null, null, null, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$2072256368$app_release(), composer, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
            RecommendedTaskError recommendedTaskErrorRecommendedTaskDialog$lambda$61 = RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$61(mutableState7);
            composer.startReplaceGroup(-1189627944);
            if (recommendedTaskErrorRecommendedTaskDialog$lambda$61 != null) {
                TextKt.m2375Text4IGK_g(RecommendedTasksScreenKt.recommendationError(recommendedTaskErrorRecommendedTaskDialog$lambda$61, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), MikaTheme.INSTANCE.getColors(composer, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 48, 0, 131064);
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

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTaskDialog$4, reason: invalid class name */
    /* JADX INFO: compiled from: RecommendedTasksScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<RecommendedTaskError> $error$delegate;
        final /* synthetic */ MutableState<Boolean> $fillIn$delegate;
        final /* synthetic */ RecommendedTask $initial;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ MutableState<TextFieldValue> $prompt$delegate;
        final /* synthetic */ MutableState<Boolean> $saving$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ RecommendedTaskStore $store;
        final /* synthetic */ MutableState<String> $title$delegate;

        AnonymousClass4(MutableState<String> mutableState, MutableState<TextFieldValue> mutableState2, MutableState<Boolean> mutableState3, CoroutineScope coroutineScope, RecommendedTask recommendedTask, RecommendedTaskStore recommendedTaskStore, Function0<Unit> function0, MutableState<Boolean> mutableState4, MutableState<RecommendedTaskError> mutableState5) {
            this.$title$delegate = mutableState;
            this.$prompt$delegate = mutableState2;
            this.$fillIn$delegate = mutableState3;
            this.$scope = coroutineScope;
            this.$initial = recommendedTask;
            this.$store = recommendedTaskStore;
            this.$onDismiss = function0;
            this.$saving$delegate = mutableState4;
            this.$error$delegate = mutableState5;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, Function0 function0, RecommendedTask recommendedTask, RecommendedTaskStore recommendedTaskStore, MutableState mutableState5) {
            RecommendedTasksScreenKt.RecommendedTaskDialog$save(coroutineScope, mutableState, mutableState2, mutableState3, mutableState4, function0, recommendedTask, recommendedTaskStore, mutableState5);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2092359038, i, -1, "com.wangzan101.mika.task.ui.RecommendedTaskDialog.<anonymous> (RecommendedTasksScreen.kt:257)");
            }
            composer.startReplaceGroup(-1224400529);
            boolean zChanged = composer.changed(this.$title$delegate) | composer.changed(this.$prompt$delegate) | composer.changed(this.$fillIn$delegate) | composer.changedInstance(this.$scope) | composer.changed(this.$initial) | composer.changedInstance(this.$store) | composer.changed(this.$onDismiss);
            final CoroutineScope coroutineScope = this.$scope;
            final MutableState<Boolean> mutableState = this.$saving$delegate;
            final MutableState<String> mutableState2 = this.$title$delegate;
            final MutableState<TextFieldValue> mutableState3 = this.$prompt$delegate;
            final MutableState<Boolean> mutableState4 = this.$fillIn$delegate;
            final Function0<Unit> function0 = this.$onDismiss;
            final RecommendedTask recommendedTask = this.$initial;
            final RecommendedTaskStore recommendedTaskStore = this.$store;
            final MutableState<RecommendedTaskError> mutableState5 = this.$error$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTaskDialog$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.AnonymousClass4.invoke$lambda$1$lambda$0(coroutineScope, mutableState, mutableState2, mutableState3, mutableState4, function0, recommendedTask, recommendedTaskStore, mutableState5);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "recommendations-save"), !RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$64(this.$saving$delegate), null, null, null, null, null, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$2029479547$app_release(), composer, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTaskDialog$5, reason: invalid class name */
    /* JADX INFO: compiled from: RecommendedTasksScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ MutableState<Boolean> $saving$delegate;

        AnonymousClass5(Function0<Unit> function0, MutableState<Boolean> mutableState) {
            this.$onDismiss = function0;
            this.$saving$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function0 function0, MutableState mutableState) {
            if (!RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$64(mutableState)) {
                function0.invoke();
            }
            return Unit.INSTANCE;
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
                ComposerKt.traceEventStart(1130733823, i, -1, "com.wangzan101.mika.task.ui.RecommendedTaskDialog.<anonymous> (RecommendedTasksScreen.kt:261)");
            }
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$onDismiss);
            final Function0<Unit> function0 = this.$onDismiss;
            final MutableState<Boolean> mutableState = this.$saving$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTaskDialog$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.AnonymousClass5.invoke$lambda$1$lambda$0(function0, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$1067854332$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedTaskDialog$lambda$69$lambda$68(MutableState mutableState) {
        RecommendedTaskDialog$lambda$55(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTaskDialog$7, reason: invalid class name */
    /* JADX INFO: compiled from: RecommendedTasksScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass7 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $fieldName$delegate;
        final /* synthetic */ MutableState<Boolean> $saving$delegate;

        AnonymousClass7(MutableState<String> mutableState, MutableState<Boolean> mutableState2) {
            this.$fieldName$delegate = mutableState;
            this.$saving$delegate = mutableState2;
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
                ComposerKt.traceEventStart(-2041598824, i, -1, "com.wangzan101.mika.task.ui.RecommendedTaskDialog.<anonymous> (RecommendedTasksScreen.kt:268)");
            }
            String strRecommendedTaskDialog$lambda$58 = RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$58(this.$fieldName$delegate);
            boolean z = !RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$64(this.$saving$delegate);
            boolean z2 = RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$58(this.$fieldName$delegate).length() > 0 && !TaskTemplate.INSTANCE.validName(StringsKt.trim((CharSequence) RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$58(this.$fieldName$delegate)).toString());
            Function2<Composer, Integer, Unit> function2M8931getLambda$1194162978$app_release = (RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$58(this.$fieldName$delegate).length() <= 0 || TaskTemplate.INSTANCE.validName(StringsKt.trim((CharSequence) RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$58(this.$fieldName$delegate)).toString())) ? null : ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8931getLambda$1194162978$app_release();
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), "task-field-name");
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(this.$fieldName$delegate);
            final MutableState<String> mutableState = this.$fieldName$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTaskDialog$7$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RecommendedTasksScreenKt.AnonymousClass7.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strRecommendedTaskDialog$lambda$58, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag, z, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.getLambda$279071778$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) function2M8931getLambda$1194162978$app_release, z2, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1573248, 12582912, 905136);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$59(mutableState, it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTaskDialog$8, reason: invalid class name */
    /* JADX INFO: compiled from: RecommendedTasksScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass8 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $addingField$delegate;
        final /* synthetic */ MutableState<RecommendedTaskError> $error$delegate;
        final /* synthetic */ MutableState<String> $fieldName$delegate;
        final /* synthetic */ MutableState<Boolean> $fillIn$delegate;
        final /* synthetic */ MutableState<TextFieldValue> $prompt$delegate;
        final /* synthetic */ MutableState<Boolean> $saving$delegate;

        AnonymousClass8(MutableState<String> mutableState, MutableState<TextFieldValue> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5, MutableState<RecommendedTaskError> mutableState6) {
            this.$fieldName$delegate = mutableState;
            this.$prompt$delegate = mutableState2;
            this.$fillIn$delegate = mutableState3;
            this.$addingField$delegate = mutableState4;
            this.$saving$delegate = mutableState5;
            this.$error$delegate = mutableState6;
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
                ComposerKt.traceEventStart(-2031828263, i, -1, "com.wangzan101.mika.task.ui.RecommendedTaskDialog.<anonymous> (RecommendedTasksScreen.kt:279)");
            }
            boolean z = !RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$64(this.$saving$delegate) && TaskTemplate.INSTANCE.validName(StringsKt.trim((CharSequence) RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$58(this.$fieldName$delegate)).toString());
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "task-field-insert");
            composer.startReplaceGroup(-1224400529);
            boolean zChanged = composer.changed(this.$fieldName$delegate) | composer.changed(this.$prompt$delegate) | composer.changed(this.$fillIn$delegate) | composer.changed(this.$addingField$delegate);
            final MutableState<String> mutableState = this.$fieldName$delegate;
            final MutableState<TextFieldValue> mutableState2 = this.$prompt$delegate;
            final MutableState<Boolean> mutableState3 = this.$fillIn$delegate;
            final MutableState<Boolean> mutableState4 = this.$addingField$delegate;
            final MutableState<RecommendedTaskError> mutableState5 = this.$error$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTaskDialog$8$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.AnonymousClass8.invoke$lambda$1$lambda$0(mutableState, mutableState2, mutableState3, mutableState4, mutableState5);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag, z, null, null, null, null, null, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8937getLambda$668994666$app_release(), composer, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5) {
            String str = "{{" + StringsKt.trim((CharSequence) RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$58(mutableState)).toString() + "}}";
            int iM5785getMinimpl = TextRange.m5785getMinimpl(RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$46(mutableState2).getSelection());
            RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$47(mutableState2, new TextFieldValue(StringsKt.replaceRange((CharSequence) RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$46(mutableState2).getText(), iM5785getMinimpl, TextRange.m5784getMaximpl(RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$46(mutableState2).getSelection()), (CharSequence) str).toString(), TextRangeKt.TextRange(iM5785getMinimpl + str.length()), (TextRange) null, 4, (DefaultConstructorMarker) null));
            RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$51(mutableState3, true);
            RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$59(mutableState, "");
            RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$55(mutableState4, false);
            RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$62(mutableState5, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTaskDialog$9, reason: invalid class name */
    /* JADX INFO: compiled from: RecommendedTasksScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass9 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $addingField$delegate;

        AnonymousClass9(MutableState<Boolean> mutableState) {
            this.$addingField$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$55(mutableState, false);
            return Unit.INSTANCE;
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
                ComposerKt.traceEventStart(-2022057702, i, -1, "com.wangzan101.mika.task.ui.RecommendedTaskDialog.<anonymous> (RecommendedTasksScreen.kt:292)");
            }
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(this.$addingField$delegate);
            final MutableState<Boolean> mutableState = this.$addingField$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTaskDialog$9$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt.AnonymousClass9.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$RecommendedTasksScreenKt.INSTANCE.m8936getLambda$659224105$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeleteTaskButton(final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(316318533);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(316318533, i2, -1, "com.wangzan101.mika.task.ui.DeleteTaskButton (RecommendedTasksScreen.kt:299)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.recommendations_delete, composerStartRestartGroup, 0);
            Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM()), RoundedCornerShapeKt.getCircleShape()), false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 3, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM271clickableXHw0xAI$default);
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
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getTrash(), strStringResource, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9239getIconD9Ej5fM()), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), composerStartRestartGroup, 390, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RecommendedTasksScreenKt.DeleteTaskButton$lambda$72(function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String recommendationError(RecommendedTaskError recommendedTaskError, Composer composer, int i) {
        String strStringResource;
        composer.startReplaceGroup(986322951);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(986322951, i, -1, "com.wangzan101.mika.task.ui.recommendationError (RecommendedTasksScreen.kt:310)");
        }
        switch (WhenMappings.$EnumSwitchMapping$0[recommendedTaskError.ordinal()]) {
            case 1:
                composer.startReplaceGroup(-1331412066);
                strStringResource = StringResources_androidKt.stringResource(R.string.recommendations_title_required, composer, 0);
                composer.endReplaceGroup();
                break;
            case 2:
                composer.startReplaceGroup(-1331408993);
                strStringResource = StringResources_androidKt.stringResource(R.string.recommendations_prompt_required, composer, 0);
                composer.endReplaceGroup();
                break;
            case 3:
                composer.startReplaceGroup(-1331406024);
                strStringResource = StringResources_androidKt.stringResource(R.string.recommendations_too_long, composer, 0);
                composer.endReplaceGroup();
                break;
            case 4:
                composer.startReplaceGroup(-1331403059);
                strStringResource = StringResources_androidKt.stringResource(R.string.task_fields_too_many, new Object[]{12}, composer, 0);
                composer.endReplaceGroup();
                break;
            case 5:
                composer.startReplaceGroup(-1331399624);
                strStringResource = StringResources_androidKt.stringResource(R.string.recommendations_too_many, new Object[]{50}, composer, 0);
                composer.endReplaceGroup();
                break;
            case 6:
                composer.startReplaceGroup(-1331395781);
                strStringResource = StringResources_androidKt.stringResource(R.string.recommendations_save_failed, composer, 0);
                composer.endReplaceGroup();
                break;
            case 7:
                composer.startReplaceGroup(-1331392838);
                strStringResource = StringResources_androidKt.stringResource(R.string.recommendations_unreadable, composer, 0);
                composer.endReplaceGroup();
                break;
            default:
                composer.startReplaceGroup(-1331413141);
                composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String promptPreview(String str) {
        String string = StringsKt.trim((CharSequence) new Regex("\\s+").replace(str, StringUtils.SPACE)).toString();
        if (string.codePointCount(0, string.length()) <= 60) {
            return string;
        }
        int iCharCount = 0;
        for (int i = 0; iCharCount < string.length() && i < 60; i++) {
            iCharCount += Character.charCount(string.codePointAt(iCharCount));
        }
        String strSubstring = string.substring(0, iCharCount);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring + "…";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<RecommendedTask> RecommendedTasksScreen$lambda$3(State<? extends List<RecommendedTask>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RecommendedTasksScreen$lambda$4(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RecommendedTaskDialog$lambda$43(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RecommendedTaskDialog$lambda$47(MutableState<TextFieldValue> mutableState, TextFieldValue textFieldValue) {
        mutableState.setValue(textFieldValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RecommendedTaskDialog$lambda$59(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RecommendedTaskDialog$lambda$62(MutableState<RecommendedTaskError> mutableState, RecommendedTaskError recommendedTaskError) {
        mutableState.setValue(recommendedTaskError);
    }
}
