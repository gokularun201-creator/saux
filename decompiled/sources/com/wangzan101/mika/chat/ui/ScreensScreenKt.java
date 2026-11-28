package com.wangzan101.mika.chat.ui;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.gestures.TransformableKt;
import androidx.compose.foundation.gestures.TransformableState;
import androidx.compose.foundation.gestures.TransformableStateKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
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
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.core.view.PointerIconCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.PhoneServices;
import com.wangzan101.mika.cap.phone.shell.HelperHub;
import com.wangzan101.mika.capsule.CapsulePreviewKt;
import com.wangzan101.mika.shell.IMikaShell;
import com.wangzan101.mika.task.ConfirmationNotifier;
import com.wangzan101.mika.task.TaskCenterState;
import com.wangzan101.mika.task.TaskRun;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.PagePartsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: ScreensScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\u001a\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u001a7\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000bH\u0007¢\u0006\u0002\u0010\r\u001a]\u0010\u000e\u001a\u00020\u00052\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b2\u001e\b\u0002\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u00100\u000bH\u0007¢\u0006\u0002\u0010\u0012\u001a;\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00022\u0010\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u00102\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000bH\u0003¢\u0006\u0002\u0010\u0015\u001a\u001d\u0010\u0016\u001a\u00020\u00052\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010H\u0003¢\u0006\u0002\u0010\u0018\u001a#\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\tH\u0003¢\u0006\u0002\u0010\u001c\u001a)\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\u0010!\u001a0\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\f0#2\u0006\u0010%\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020$0\u0001H\u0082@¢\u0006\u0002\u0010(\u001a\f\u0010)\u001a\u00020\f*\u00020\fH\u0002¨\u0006*²\u0006\u0010\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u0001X\u008a\u0084\u0002²\u0006\u0010\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u008a\u008e\u0002²\u0006\u0016\u0010-\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\f0#X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020/X\u008a\u008e\u0002²\u0006\f\u0010\u001a\u001a\u0004\u0018\u00010\u0011X\u008a\u0084\u0002²\u0006\n\u00100\u001a\u00020/X\u008a\u008e\u0002²\u0006\n\u00101\u001a\u000202X\u008a\u008e\u0002²\u0006\n\u00103\u001a\u000204X\u008a\u008e\u0002"}, d2 = {"orderedScreens", "", "Lcom/wangzan101/mika/chat/ui/ScreenRow;", "rows", "ScreensScreen", "", "taskState", "Lcom/wangzan101/mika/task/TaskCenterState;", "onBack", "Lkotlin/Function0;", "onOpenConversation", "Lkotlin/Function1;", "", "(Lcom/wangzan101/mika/task/TaskCenterState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ScreensContent", "frames", "Lkotlinx/coroutines/flow/StateFlow;", "Landroid/graphics/Bitmap;", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "ScreenCard", "row", "(Lcom/wangzan101/mika/chat/ui/ScreenRow;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "LiveFrame", TaskService.EXTRA_SOURCE, "(Lkotlinx/coroutines/flow/StateFlow;Landroidx/compose/runtime/Composer;I)V", "FrameZoom", "frame", "onDismiss", "(Landroid/graphics/Bitmap;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ZoomableFrame", "description", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroid/graphics/Bitmap;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "foregroundOf", "", "", "context", "Landroid/content/Context;", "ids", "(Landroid/content/Context;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "oneLine", "app_release", "runs", "Lcom/wangzan101/mika/task/TaskRun;", "foreground", AbstractCircuitBreaker.PROPERTY_NAME, "", "zoom", "scale", "", "offset", "Landroidx/compose/ui/geometry/Offset;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ScreensScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FrameZoom$lambda$38(Bitmap bitmap, Function0 function0, int i, Composer composer, int i2) {
        FrameZoom(bitmap, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LiveFrame$lambda$29(StateFlow stateFlow, int i, Composer composer, int i2) {
        LiveFrame(stateFlow, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LiveFrame$lambda$37(StateFlow stateFlow, int i, Composer composer, int i2) {
        LiveFrame(stateFlow, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScreenCard$lambda$26(ScreenRow screenRow, StateFlow stateFlow, Function1 function1, int i, Composer composer, int i2) {
        ScreenCard(screenRow, stateFlow, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScreensContent$lambda$21(List list, Function0 function0, Function1 function1, Function1 function2, int i, int i2, Composer composer, int i3) {
        ScreensContent(list, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScreensScreen$lambda$19(TaskCenterState taskCenterState, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        ScreensScreen(taskCenterState, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ZoomableFrame$lambda$48(Bitmap bitmap, String str, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ZoomableFrame(bitmap, str, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final List<ScreenRow> orderedScreens(List<ScreenRow> rows) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        List<ScreenRow> list = rows;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ScreenRow) obj).getDisplayId() >= 0) {
                arrayList.add(obj);
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt$orderedScreens$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((ScreenRow) t).getDisplayId()), Integer.valueOf(((ScreenRow) t2).getDisplayId()));
            }
        });
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((ScreenRow) obj2).getDisplayId() < 0) {
                arrayList2.add(obj2);
            }
        }
        return CollectionsKt.plus((Collection) listSortedWith, (Iterable) arrayList2);
    }

    public static final void ScreensScreen(final TaskCenterState taskState, final Function0<Unit> onBack, final Function1<? super String, Unit> onOpenConversation, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(taskState, "taskState");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onOpenConversation, "onOpenConversation");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1632313065);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(taskState) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onOpenConversation) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1632313065, i2, -1, "com.wangzan101.mika.chat.ui.ScreensScreen (ScreensScreen.kt:96)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            final State stateCollectAsState = SnapshotStateKt.collectAsState(taskState.getRuns(), null, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            List<TaskRun> listScreensScreen$lambda$3 = ScreensScreen$lambda$3(stateCollectAsState);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged = composerStartRestartGroup.changed(stateCollectAsState);
            ScreensScreenKt$ScreensScreen$1$1 screensScreenKt$ScreensScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || screensScreenKt$ScreensScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                screensScreenKt$ScreensScreen$1$1RememberedValue = new ScreensScreenKt$ScreensScreen$1$1(stateCollectAsState, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(screensScreenKt$ScreensScreen$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(listScreensScreen$lambda$3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) screensScreenKt$ScreensScreen$1$1RememberedValue, composerStartRestartGroup, 0);
            List<ScreenRow> listScreensScreen$lambda$5 = ScreensScreen$lambda$5(mutableState);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged2 = composerStartRestartGroup.changed(listScreensScreen$lambda$5);
            ArrayList arrayListRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || arrayListRememberedValue == Composer.INSTANCE.getEmpty()) {
                List<ScreenRow> listScreensScreen$lambda$6 = ScreensScreen$lambda$5(mutableState);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listScreensScreen$lambda$6) {
                    if (((ScreenRow) obj).getDisplayId() >= 0) {
                        arrayList.add(obj);
                    }
                }
                ArrayList<ScreenRow> arrayList2 = arrayList;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                for (ScreenRow screenRow : arrayList2) {
                    arrayList3.add(TuplesKt.to(Integer.valueOf(screenRow.getDisplayId()), Integer.valueOf(screenRow.getActed())));
                }
                arrayListRememberedValue = arrayList3;
                composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
            }
            List list = (List) arrayListRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(MapsKt.emptyMap(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(list);
            ScreensScreenKt$ScreensScreen$2$1 screensScreenKt$ScreensScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || screensScreenKt$ScreensScreen$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                screensScreenKt$ScreensScreen$2$1RememberedValue = new ScreensScreenKt$ScreensScreen$2$1(context, list, mutableState2, null);
                composerStartRestartGroup.updateRememberedValue(screensScreenKt$ScreensScreen$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(list, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) screensScreenKt$ScreensScreen$2$1RememberedValue, composerStartRestartGroup, 0);
            List<ScreenRow> listOrderedScreens = orderedScreens(ScreensScreen$lambda$5(mutableState));
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listOrderedScreens, 10));
            for (ScreenRow screenRow2 : listOrderedScreens) {
                arrayList4.add(screenRow2.copy((223 & 1) != 0 ? screenRow2.key : null, (223 & 2) != 0 ? screenRow2.conversationId : null, (223 & 4) != 0 ? screenRow2.goal : null, (223 & 8) != 0 ? screenRow2.displayId : 0, (223 & 16) != 0 ? screenRow2.state : null, (223 & 32) != 0 ? screenRow2.foreground : ScreensScreen$lambda$12(mutableState2).get(Integer.valueOf(screenRow2.getDisplayId())), (223 & 64) != 0 ? screenRow2.web : false, (223 & 128) != 0 ? screenRow2.acted : 0));
            }
            ArrayList arrayList5 = arrayList4;
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged3 = composerStartRestartGroup.changed(stateCollectAsState);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ScreensScreenKt.ScreensScreen$lambda$18$lambda$17(stateCollectAsState, (String) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            ScreensContent(arrayList5, onBack, onOpenConversation, (Function1) objRememberedValue3, composerStartRestartGroup, i2 & PointerIconCompat.TYPE_TEXT, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ScreensScreenKt.ScreensScreen$lambda$19(taskState, onBack, onOpenConversation, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final List<ScreenRow> ScreensScreen$lambda$5(MutableState<List<ScreenRow>> mutableState) {
        return mutableState.getValue();
    }

    private static final Map<Integer, String> ScreensScreen$lambda$12(MutableState<Map<Integer, String>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StateFlow ScreensScreen$lambda$18$lambda$17(State state, String key) {
        Object next;
        Intrinsics.checkNotNullParameter(key, "key");
        Iterator<T> it = ScreensScreen$lambda$3(state).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((TaskRun) next).getKey(), key));
        TaskRun taskRun = (TaskRun) next;
        if (taskRun != null) {
            return taskRun.getFrames();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0094  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    public static final void ScreensContent(final List<ScreenRow> rows, final Function0<Unit> onBack, final Function1<? super String, Unit> onOpenConversation, Function1<? super String, ? extends StateFlow<Bitmap>> function1, Composer composer, final int i, final int i2) {
        int i3;
        final Function1<? super String, ? extends StateFlow<Bitmap>> function2;
        final Function1<? super String, ? extends StateFlow<Bitmap>> function3;
        ScreensScreenKt$ScreensContent$1$1 screensScreenKt$ScreensContent$1$1RememberedValue;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onOpenConversation, "onOpenConversation");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1132957896);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(rows) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onOpenConversation) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                function2 = function1;
                i3 |= composerStartRestartGroup.changedInstance(function2) ? 2048 : 1024;
            }
            if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    screensScreenKt$ScreensContent$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (screensScreenKt$ScreensContent$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        screensScreenKt$ScreensContent$1$1RememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt$ScreensContent$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public final Void invoke(String it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                return null;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(screensScreenKt$ScreensContent$1$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function3 = (Function1) screensScreenKt$ScreensContent$1$1RememberedValue;
                } else {
                    function3 = function2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1132957896, i3, -1, "com.wangzan101.mika.chat.ui.ScreensContent (ScreensScreen.kt:137)");
                }
                PageKt.PageScaffold(ScreensCopy.INSTANCE.getTITLE(), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(1831942289, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt.ScreensContent.2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope PageScaffold, Composer composer2, int i5) {
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i5 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1831942289, i5, -1, "com.wangzan101.mika.chat.ui.ScreensContent.<anonymous> (ScreensScreen.kt:139)");
                        }
                        composer2.startReplaceGroup(-440051207);
                        if (rows.isEmpty()) {
                            PagePartsKt.EmptyNote(ScreensCopy.INSTANCE.getEMPTY(), null, composer2, 0, 2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer2.endReplaceGroup();
                            return;
                        }
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(-440047464);
                        List<ScreenRow> list = rows;
                        Function1<String, StateFlow<Bitmap>> function4 = function3;
                        Function1<String, Unit> function5 = onOpenConversation;
                        for (ScreenRow screenRow : list) {
                            ScreensScreenKt.ScreenCard(screenRow, function4.invoke(screenRow.getKey()), function5, composer2, 0);
                        }
                        composer2.endReplaceGroup();
                        RowsKt.m9157FooterNoteFNF3uiM(ScreensCopy.INSTANCE.getNOTE(), null, 0L, composer2, 0, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function2 = function3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ScreensScreenKt.ScreensContent$lambda$21(rows, onBack, onOpenConversation, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function2 = function1;
        if ((i3 & 1171) == 1170) {
            if (i4 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                screensScreenKt$ScreensContent$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (screensScreenKt$ScreensContent$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    screensScreenKt$ScreensContent$1$1RememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt$ScreensContent$1$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Void invoke(String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return null;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(screensScreenKt$ScreensContent$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                function3 = (Function1) screensScreenKt$ScreensContent$1$1RememberedValue;
            } else {
                function3 = function2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1132957896, i3, -1, "com.wangzan101.mika.chat.ui.ScreensContent (ScreensScreen.kt:137)");
            }
            PageKt.PageScaffold(ScreensCopy.INSTANCE.getTITLE(), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(1831942289, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt.ScreensContent.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope PageScaffold, Composer composer2, int i5) {
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i5 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1831942289, i5, -1, "com.wangzan101.mika.chat.ui.ScreensContent.<anonymous> (ScreensScreen.kt:139)");
                    }
                    composer2.startReplaceGroup(-440051207);
                    if (rows.isEmpty()) {
                        PagePartsKt.EmptyNote(ScreensCopy.INSTANCE.getEMPTY(), null, composer2, 0, 2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer2.endReplaceGroup();
                        return;
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-440047464);
                    List<ScreenRow> list = rows;
                    Function1<String, StateFlow<Bitmap>> function4 = function3;
                    Function1<String, Unit> function5 = onOpenConversation;
                    for (ScreenRow screenRow : list) {
                        ScreensScreenKt.ScreenCard(screenRow, function4.invoke(screenRow.getKey()), function5, composer2, 0);
                    }
                    composer2.endReplaceGroup();
                    RowsKt.m9157FooterNoteFNF3uiM(ScreensCopy.INSTANCE.getNOTE(), null, 0L, composer2, 0, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function2 = function3;
        } else {
            if (i4 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                screensScreenKt$ScreensContent$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (screensScreenKt$ScreensContent$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    screensScreenKt$ScreensContent$1$1RememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt$ScreensContent$1$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Void invoke(String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return null;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(screensScreenKt$ScreensContent$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                function3 = (Function1) screensScreenKt$ScreensContent$1$1RememberedValue;
            } else {
                function3 = function2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1132957896, i3, -1, "com.wangzan101.mika.chat.ui.ScreensContent (ScreensScreen.kt:137)");
            }
            PageKt.PageScaffold(ScreensCopy.INSTANCE.getTITLE(), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(1831942289, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt.ScreensContent.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope PageScaffold, Composer composer2, int i5) {
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i5 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1831942289, i5, -1, "com.wangzan101.mika.chat.ui.ScreensContent.<anonymous> (ScreensScreen.kt:139)");
                    }
                    composer2.startReplaceGroup(-440051207);
                    if (rows.isEmpty()) {
                        PagePartsKt.EmptyNote(ScreensCopy.INSTANCE.getEMPTY(), null, composer2, 0, 2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer2.endReplaceGroup();
                        return;
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-440047464);
                    List<ScreenRow> list = rows;
                    Function1<String, StateFlow<Bitmap>> function4 = function3;
                    Function1<String, Unit> function5 = onOpenConversation;
                    for (ScreenRow screenRow : list) {
                        ScreensScreenKt.ScreenCard(screenRow, function4.invoke(screenRow.getKey()), function5, composer2, 0);
                    }
                    composer2.endReplaceGroup();
                    RowsKt.m9157FooterNoteFNF3uiM(ScreensCopy.INSTANCE.getNOTE(), null, 0L, composer2, 0, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function2 = function3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScreensScreenKt.ScreensContent$lambda$21(rows, onBack, onOpenConversation, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScreenCard(final ScreenRow screenRow, final StateFlow<Bitmap> stateFlow, final Function1<? super String, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-301257932);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(screenRow) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(stateFlow) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-301257932, i2, -1, "com.wangzan101.mika.chat.ui.ScreenCard (ScreensScreen.kt:150)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Object[] objArr = {screenRow.getKey()};
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ScreensScreenKt.ScreenCard$lambda$23$lambda$22();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            SurfacesKt.GroupCard(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), ComposableLambdaKt.rememberComposableLambda(-748146041, true, new C12271(screenRow, function1, (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6), colors, stateFlow), composer2, 54), composer2, 54, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScreensScreenKt.ScreenCard$lambda$26(screenRow, stateFlow, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ScreensScreenKt$ScreenCard$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreensScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C12271 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ StateFlow<Bitmap> $frames;
        final /* synthetic */ Function1<String, Unit> $onOpenConversation;
        final /* synthetic */ MutableState<Boolean> $open$delegate;
        final /* synthetic */ ScreenRow $row;

        /* JADX WARN: Multi-variable type inference failed */
        C12271(ScreenRow screenRow, Function1<? super String, Unit> function1, MutableState<Boolean> mutableState, MikaColors mikaColors, StateFlow<Bitmap> stateFlow) {
            this.$row = screenRow;
            this.$onOpenConversation = function1;
            this.$open$delegate = mutableState;
            this.$c = mikaColors;
            this.$frames = stateFlow;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, ScreenRow screenRow) {
            function1.invoke(screenRow.getConversationId());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(MutableState mutableState) {
            ScreensScreenKt.ScreenCard$lambda$25(mutableState, !ScreensScreenKt.ScreenCard$lambda$24(mutableState));
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            StateFlow<Bitmap> stateFlow;
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-748146041, i, -1, "com.wangzan101.mika.chat.ui.ScreenCard.<anonymous> (ScreensScreen.kt:154)");
            }
            ImageVector screens = MikaIcons.INSTANCE.getScreens();
            String strOneLine = ScreensScreenKt.oneLine(this.$row.getGoal());
            String strPlace = ScreensCopy.INSTANCE.place(this.$row);
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$onOpenConversation) | composer.changedInstance(this.$row);
            final Function1<String, Unit> function1 = this.$onOpenConversation;
            final ScreenRow screenRow = this.$row;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt$ScreenCard$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ScreensScreenKt.C12271.invoke$lambda$1$lambda$0(function1, screenRow);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            final ScreenRow screenRow2 = this.$row;
            RowsKt.m9161ListRowkE2Emc(screens, strOneLine, strPlace, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(109146600, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt.ScreenCard.1.2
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
                        ComposerKt.traceEventStart(109146600, i2, -1, "com.wangzan101.mika.chat.ui.ScreenCard.<anonymous>.<anonymous> (ScreensScreen.kt:157)");
                    }
                    RowsKt.RowValue(ScreensCopy.INSTANCE.state(screenRow2.getState()), null, composer2, 0, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 3078, 3072, 7664);
            if (this.$row.getDisplayId() >= 0 || this.$row.getWeb()) {
                String hide_preview = ScreensScreenKt.ScreenCard$lambda$24(this.$open$delegate) ? ScreensCopy.INSTANCE.getHIDE_PREVIEW() : ScreensCopy.INSTANCE.getPREVIEW();
                float f = 8;
                Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), 4, null);
                composer.startReplaceGroup(5004770);
                boolean zChanged2 = composer.changed(this.$open$delegate);
                final MutableState<Boolean> mutableState = this.$open$delegate;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt$ScreenCard$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ScreensScreenKt.C12271.invoke$lambda$3$lambda$2(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                TextKt.m2375Text4IGK_g(hide_preview, TestTagKt.testTag(ClickableKt.m271clickableXHw0xAI$default(modifierM687paddingqDBjuR0$default, false, null, null, (Function0) objRememberedValue2, 7, null), "screens-preview-" + this.$row.getKey()), this.$c.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 0, 1572864, 65528);
                if (ScreensScreenKt.ScreenCard$lambda$24(this.$open$delegate) && (stateFlow = this.$frames) != null) {
                    ScreensScreenKt.LiveFrame(stateFlow, composer, 0);
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ScreenCard$lambda$23$lambda$22() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ScreenCard$lambda$24(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScreenCard$lambda$25(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LiveFrame(final StateFlow<Bitmap> stateFlow, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1808250842);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(stateFlow) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1808250842, i2, -1, "com.wangzan101.mika.chat.ui.LiveFrame (ScreensScreen.kt:175)");
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(stateFlow);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = CapsulePreviewKt.previewFrames$default(FlowKt.filterNotNull(stateFlow), 0L, ScreensScreenKt$LiveFrame$frames$1$1.INSTANCE, 1, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Bitmap bitmapLiveFrame$lambda$28 = LiveFrame$lambda$28(SnapshotStateKt.collectAsState((Flow) objRememberedValue, null, null, composerStartRestartGroup, 48, 2));
            if (bitmapLiveFrame$lambda$28 == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ScreensScreenKt.LiveFrame$lambda$29(stateFlow, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            ImageBitmap imageBitmapAsImageBitmap = AndroidImageBitmap_androidKt.asImageBitmap(bitmapLiveFrame$lambda$28);
            String strStringResource = StringResources_androidKt.stringResource(R.string.screens_zoom, composerStartRestartGroup, 0);
            float f = 16;
            Modifier modifierClip = ClipKt.clip(SizeKt.m714height3ABfNKs(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(12), 2, null), Dp.m6302constructorimpl(260)), MikaShapes.INSTANCE.getTile());
            composerStartRestartGroup.startReplaceGroup(5004770);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ScreensScreenKt.LiveFrame$lambda$34$lambda$33(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            ImageKt.m294Image5hnEew(imageBitmapAsImageBitmap, strStringResource, TestTagKt.testTag(ClickableKt.m271clickableXHw0xAI$default(modifierClip, false, null, null, (Function0) objRememberedValue3, 7, null), "screens-zoom"), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, composerStartRestartGroup, CpioConstants.C_ISBLK, 232);
            if (LiveFrame$lambda$31(mutableState)) {
                composerStartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ScreensScreenKt.LiveFrame$lambda$36$lambda$35(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                FrameZoom(bitmapLiveFrame$lambda$28, (Function0) objRememberedValue4, composerStartRestartGroup, 48);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScreensScreenKt.LiveFrame$lambda$37(stateFlow, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean LiveFrame$lambda$31(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void LiveFrame$lambda$32(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LiveFrame$lambda$34$lambda$33(MutableState mutableState) {
        LiveFrame$lambda$32(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LiveFrame$lambda$36$lambda$35(MutableState mutableState) {
        LiveFrame$lambda$32(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ScreensScreenKt$FrameZoom$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScreensScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Bitmap $frame;
        final /* synthetic */ Function0<Unit> $onDismiss;

        AnonymousClass1(Function0<Unit> function0, Bitmap bitmap) {
            this.$onDismiss = function0;
            this.$frame = bitmap;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function0 function0) {
            function0.invoke();
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1874673846, i, -1, "com.wangzan101.mika.chat.ui.FrameZoom.<anonymous> (ScreensScreen.kt:194)");
            }
            Modifier modifierM238backgroundbw27NRU$default = BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.m3841copywmQWz5c$default(MikaTheme.INSTANCE.getColors(composer, 6).getBg(), 0.96f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(this.$onDismiss);
            final Function0<Unit> function0 = this.$onDismiss;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt$FrameZoom$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ScreensScreenKt.AnonymousClass1.invoke$lambda$1$lambda$0(function0);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            Modifier modifierTestTag = TestTagKt.testTag(ClickableKt.m271clickableXHw0xAI$default(modifierM238backgroundbw27NRU$default, false, null, null, (Function0) objRememberedValue, 7, null), "screens-zoom-dialog");
            Alignment center = Alignment.INSTANCE.getCenter();
            Bitmap bitmap = this.$frame;
            ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierTestTag);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ScreensScreenKt.ZoomableFrame(bitmap, null, PaddingKt.m683padding3ABfNKs(WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), WindowInsets_androidKt.getSafeDrawing(WindowInsets.INSTANCE, composer, 6)), Dp.m6302constructorimpl(8)), composer, 48, 0);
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

    private static final void FrameZoom(final Bitmap bitmap, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-942659277);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(bitmap) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-942659277, i2, -1, "com.wangzan101.mika.chat.ui.FrameZoom (ScreensScreen.kt:192)");
            }
            AndroidDialog_androidKt.Dialog(function0, new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1874673846, true, new AnonymousClass1(function0, bitmap), composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 3) & 14) | 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScreensScreenKt.FrameZoom$lambda$38(bitmap, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x009d  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:57:0x0105  */
    /* JADX WARN: Code duplicated, block: B:59:0x010d  */
    /* JADX WARN: Code duplicated, block: B:62:0x017c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0187  */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    public static final void ZoomableFrame(final Bitmap frame, final String str, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Modifier modifier3;
        Object objRememberedValue;
        final MutableFloatState mutableFloatState;
        Object objRememberedValue2;
        final MutableState mutableState;
        Object objRememberedValue3;
        boolean zChanged;
        Object objRememberedValue4;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(frame, "frame");
        Composer composerStartRestartGroup = composer.startRestartGroup(1991449273);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(frame) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            if ((i3 & 147) != 146 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                modifier4 = modifier2;
            } else {
                if (i4 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1991449273, i3, -1, "com.wangzan101.mika.chat.ui.ZoomableFrame (ScreensScreen.kt:205)");
                }
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = PrimitiveSnapshotStateKt.mutableFloatStateOf(1.0f);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableFloatState = (MutableFloatState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m3590boximpl(Offset.INSTANCE.m3617getZeroF1C5BW0()), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function3() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return ScreensScreenKt.ZoomableFrame$lambda$46$lambda$45(mutableFloatState, mutableState, ((Float) obj).floatValue(), (Offset) obj2, ((Float) obj3).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                TransformableState transformableStateRememberTransformableState = TransformableStateKt.rememberTransformableState((Function3) objRememberedValue3, composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(frame);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = AndroidImageBitmap_androidKt.asImageBitmap(frame);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                ImageKt.m294Image5hnEew((ImageBitmap) objRememberedValue4, str, GraphicsLayerModifierKt.m4003graphicsLayerAp8cVGQ$default(TransformableKt.transformable$default(modifier3, transformableStateRememberTransformableState, false, false, 6, null), ZoomableFrame$lambda$40(mutableFloatState), ZoomableFrame$lambda$40(mutableFloatState), 0.0f, Offset.m3601getXimpl(ZoomableFrame$lambda$43(mutableState)), Offset.m3602getYimpl(ZoomableFrame$lambda$43(mutableState)), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131044, null), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, composerStartRestartGroup, (i3 & 112) | CpioConstants.C_ISBLK, 232);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier4 = modifier3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ScreensScreenKt.ZoomableFrame$lambda$48(frame, str, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        if ((i3 & 147) != 146) {
            if (i4 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1991449273, i3, -1, "com.wangzan101.mika.chat.ui.ZoomableFrame (ScreensScreen.kt:205)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = PrimitiveSnapshotStateKt.mutableFloatStateOf(1.0f);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableFloatState = (MutableFloatState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m3590boximpl(Offset.INSTANCE.m3617getZeroF1C5BW0()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function3() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ScreensScreenKt.ZoomableFrame$lambda$46$lambda$45(mutableFloatState, mutableState, ((Float) obj).floatValue(), (Offset) obj2, ((Float) obj3).floatValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            TransformableState transformableStateRememberTransformableState2 = TransformableStateKt.rememberTransformableState((Function3) objRememberedValue3, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged = composerStartRestartGroup.changed(frame);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue4 = AndroidImageBitmap_androidKt.asImageBitmap(frame);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                objRememberedValue4 = AndroidImageBitmap_androidKt.asImageBitmap(frame);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            ImageKt.m294Image5hnEew((ImageBitmap) objRememberedValue4, str, GraphicsLayerModifierKt.m4003graphicsLayerAp8cVGQ$default(TransformableKt.transformable$default(modifier3, transformableStateRememberTransformableState2, false, false, 6, null), ZoomableFrame$lambda$40(mutableFloatState), ZoomableFrame$lambda$40(mutableFloatState), 0.0f, Offset.m3601getXimpl(ZoomableFrame$lambda$43(mutableState)), Offset.m3602getYimpl(ZoomableFrame$lambda$43(mutableState)), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131044, null), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, composerStartRestartGroup, (i3 & 112) | CpioConstants.C_ISBLK, 232);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
        } else {
            if (i4 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1991449273, i3, -1, "com.wangzan101.mika.chat.ui.ZoomableFrame (ScreensScreen.kt:205)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = PrimitiveSnapshotStateKt.mutableFloatStateOf(1.0f);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableFloatState = (MutableFloatState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m3590boximpl(Offset.INSTANCE.m3617getZeroF1C5BW0()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function3() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ScreensScreenKt.ZoomableFrame$lambda$46$lambda$45(mutableFloatState, mutableState, ((Float) obj).floatValue(), (Offset) obj2, ((Float) obj3).floatValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            TransformableState transformableStateRememberTransformableState3 = TransformableStateKt.rememberTransformableState((Function3) objRememberedValue3, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged = composerStartRestartGroup.changed(frame);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue4 = AndroidImageBitmap_androidKt.asImageBitmap(frame);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                objRememberedValue4 = AndroidImageBitmap_androidKt.asImageBitmap(frame);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            ImageKt.m294Image5hnEew((ImageBitmap) objRememberedValue4, str, GraphicsLayerModifierKt.m4003graphicsLayerAp8cVGQ$default(TransformableKt.transformable$default(modifier3, transformableStateRememberTransformableState3, false, false, 6, null), ZoomableFrame$lambda$40(mutableFloatState), ZoomableFrame$lambda$40(mutableFloatState), 0.0f, Offset.m3601getXimpl(ZoomableFrame$lambda$43(mutableState)), Offset.m3602getYimpl(ZoomableFrame$lambda$43(mutableState)), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131044, null), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, composerStartRestartGroup, (i3 & 112) | CpioConstants.C_ISBLK, 232);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ScreensScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScreensScreenKt.ZoomableFrame$lambda$48(frame, str, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float ZoomableFrame$lambda$40(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    private static final long ZoomableFrame$lambda$43(MutableState<Offset> mutableState) {
        return mutableState.getValue().getPackedValue();
    }

    private static final void ZoomableFrame$lambda$44(MutableState<Offset> mutableState, long j) {
        mutableState.setValue(Offset.m3590boximpl(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ZoomableFrame$lambda$46$lambda$45(MutableFloatState mutableFloatState, MutableState mutableState, float f, Offset offset, float f2) {
        mutableFloatState.setFloatValue(RangesKt.coerceIn(ZoomableFrame$lambda$40(mutableFloatState) * f, 1.0f, 6.0f));
        ZoomableFrame$lambda$44(mutableState, ZoomableFrame$lambda$40(mutableFloatState) <= 1.0f ? Offset.INSTANCE.m3617getZeroF1C5BW0() : Offset.m3606plusMKHz9U(ZoomableFrame$lambda$43(mutableState), offset.getPackedValue()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object foregroundOf(Context context, List<Integer> list, Continuation<? super Map<Integer, String>> continuation) {
        Object objM9749constructorimpl;
        if (list.isEmpty()) {
            return MapsKt.emptyMap();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(PhoneServices.INSTANCE.of(context).getHub());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        HelperHub helperHub = (HelperHub) objM9749constructorimpl;
        return helperHub == null ? MapsKt.emptyMap() : BuildersKt.withContext(Dispatchers.getIO(), new C12282(list, helperHub, context, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ScreensScreenKt$foregroundOf$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreensScreen.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ScreensScreenKt$foregroundOf$2", f = "ScreensScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C12282 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<Integer, ? extends String>>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ HelperHub $hub;
        final /* synthetic */ List<Integer> $ids;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12282(List<Integer> list, HelperHub helperHub, Context context, Continuation<? super C12282> continuation) {
            super(2, continuation);
            this.$ids = list;
            this.$hub = helperHub;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12282 c12282 = new C12282(this.$ids, this.$hub, this.$context, continuation);
            c12282.L$0 = obj;
            return c12282;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<Integer, ? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Map<Integer, String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Map<Integer, String>> continuation) {
            return ((C12282) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            int i;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<Integer> list = this.$ids;
            HelperHub helperHub = this.$hub;
            Context context = this.$context;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                try {
                    Result.Companion companion = Result.INSTANCE;
                    IMikaShell value = helperHub.getShell().getValue();
                    objM9749constructorimpl = Result.m9749constructorimpl((value != null && (i = value.topTaskId(iIntValue)) >= 0) ? value.packageOfTask(i) : null);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = null;
                }
                String str = (String) objM9749constructorimpl;
                Pair pair = str != null ? TuplesKt.to(Boxing.boxInt(iIntValue), ConfirmationNotifier.INSTANCE.appLabel(context, str)) : null;
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            return MapsKt.toMap(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String oneLine(String str) {
        return StringsKt.trim((CharSequence) new Regex("\\s+").replace(str, StringUtils.SPACE)).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<TaskRun> ScreensScreen$lambda$3(State<? extends List<TaskRun>> state) {
        return state.getValue();
    }

    private static final Bitmap LiveFrame$lambda$28(State<Bitmap> state) {
        return state.getValue();
    }
}
