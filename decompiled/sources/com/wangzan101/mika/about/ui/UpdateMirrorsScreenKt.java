package com.wangzan101.mika.about.ui;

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
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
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
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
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
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.about.UpdateMirror;
import com.wangzan101.mika.about.UpdateMirrorError;
import com.wangzan101.mika.about.UpdateMirrorStore;
import com.wangzan101.mika.about.UpdateMirrors;
import com.wangzan101.mika.cap.web.BlobChunks;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.ReorderableRowsKt;
import com.wangzan101.mika.ui.components.ReorderableRowsState;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaSize;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: UpdateMirrorsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\f\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a-\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u000b\u001a\u001b\u0010\f\u001a\u00020\u00012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u000e\u001a\u0015\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0003¢\u0006\u0002\u0010\u0013¨\u0006\u0014²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\u0010\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u0018X\u008a\u0084\u0002²\u0006\n\u0010\u0019\u001a\u00020\u0016X\u008a\u0084\u0002²\u0006\n\u0010\u001a\u001a\u00020\u0016X\u008a\u0084\u0002²\u0006\n\u0010\u001b\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\f\u0010\u001c\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002²\u0006\f\u0010\u001d\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\f\u0010\u001f\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\f\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\f\u0010$\u001a\u0004\u0018\u00010\u0016X\u008a\u008e\u0002"}, d2 = {"UpdateMirrorsScreen", "", "store", "Lcom/wangzan101/mika/about/UpdateMirrorStore;", "onBack", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/about/UpdateMirrorStore;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "MirrorDialog", "initial", "Lcom/wangzan101/mika/about/UpdateMirror;", "onDismiss", "(Lcom/wangzan101/mika/about/UpdateMirrorStore;Lcom/wangzan101/mika/about/UpdateMirror;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DeleteMirrorButton", "onClick", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "mirrorError", "", "error", "Lcom/wangzan101/mika/about/UpdateMirrorError;", "(Lcom/wangzan101/mika/about/UpdateMirrorError;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "app_release", "ready", "", "mirrors", "", PocketGuardManager.ENABLED, BlobChunks.UNREADABLE, "adding", "editing", "deleting", "resetting", "actionError", "name", "prefix", "saving", "testing", "testResult"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UpdateMirrorsScreenKt {

    /* JADX INFO: compiled from: UpdateMirrorsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UpdateMirrorError.values().length];
            try {
                iArr[UpdateMirrorError.InvalidName.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UpdateMirrorError.InvalidPrefix.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UpdateMirrorError.Duplicate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[UpdateMirrorError.TooMany.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[UpdateMirrorError.SaveFailed.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[UpdateMirrorError.Unreadable.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeleteMirrorButton$lambda$59(Function0 function0, int i, Composer composer, int i2) {
        DeleteMirrorButton(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MirrorDialog$lambda$57(UpdateMirrorStore updateMirrorStore, UpdateMirror updateMirror, Function0 function0, int i, Composer composer, int i2) {
        MirrorDialog(updateMirrorStore, updateMirror, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateMirrorsScreen$lambda$36(UpdateMirrorStore updateMirrorStore, Function0 function0, int i, Composer composer, int i2) {
        UpdateMirrorsScreen(updateMirrorStore, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateMirrorsScreen$lambda$4(UpdateMirrorStore updateMirrorStore, Function0 function0, int i, Composer composer, int i2) {
        UpdateMirrorsScreen(updateMirrorStore, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void UpdateMirrorsScreen(final UpdateMirrorStore store, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Composer composer2;
        final UpdateMirrorStore updateMirrorStore;
        final MutableState mutableState;
        final MutableState mutableState2;
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-199243095);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(store) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-199243095, i3, -1, "com.wangzan101.mika.about.ui.UpdateMirrorsScreen (UpdateMirrorsScreen.kt:65)");
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(store);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(store) | composerStartRestartGroup.changed(mutableState3);
            UpdateMirrorsScreenKt$UpdateMirrorsScreen$1$1 updateMirrorsScreenKt$UpdateMirrorsScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || updateMirrorsScreenKt$UpdateMirrorsScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                updateMirrorsScreenKt$UpdateMirrorsScreen$1$1RememberedValue = new UpdateMirrorsScreenKt$UpdateMirrorsScreen$1$1(store, mutableState3, null);
                composerStartRestartGroup.updateRememberedValue(updateMirrorsScreenKt$UpdateMirrorsScreen$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            int i4 = i3 & 14;
            EffectsKt.LaunchedEffect(store, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) updateMirrorsScreenKt$UpdateMirrorsScreen$1$1RememberedValue, composerStartRestartGroup, i4);
            composerStartRestartGroup.startReplaceGroup(1800922671);
            if (!UpdateMirrorsScreen$lambda$1(mutableState3)) {
                PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.about_mirror_sources, composerStartRestartGroup, 0), onBack, null, null, null, ComposableSingletons$UpdateMirrorsScreenKt.INSTANCE.getLambda$1246667915$app_release(), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return UpdateMirrorsScreenKt.UpdateMirrorsScreen$lambda$4(store, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateCollectAsState = SnapshotStateKt.collectAsState(store.getMirrors(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(store.getEnabled(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState3 = SnapshotStateKt.collectAsState(store.getUnreadable(), null, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState5 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState6 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState7 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            final MutableState mutableState8 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue7 = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue7).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ScrollState scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
            List<UpdateMirror> listUpdateMirrorsScreen$lambda$5 = UpdateMirrorsScreen$lambda$5(stateCollectAsState);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listUpdateMirrorsScreen$lambda$5, 10));
            Iterator<T> it = listUpdateMirrorsScreen$lambda$5.iterator();
            while (it.hasNext()) {
                arrayList.add(((UpdateMirror) it.next()).getId());
            }
            ArrayList arrayList2 = arrayList;
            composerStartRestartGroup.startReplaceGroup(5004770);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UpdateMirrorsScreenKt.UpdateMirrorsScreen$lambda$25$lambda$24(mutableState8);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            Function0 function0 = (Function0) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(store);
            UpdateMirrorsScreenKt$UpdateMirrorsScreen$reorder$3$1 updateMirrorsScreenKt$UpdateMirrorsScreen$reorder$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || updateMirrorsScreenKt$UpdateMirrorsScreen$reorder$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                updateMirrorsScreenKt$UpdateMirrorsScreen$reorder$3$1RememberedValue = new UpdateMirrorsScreenKt$UpdateMirrorsScreen$reorder$3$1(store, mutableState8, null);
                composerStartRestartGroup.updateRememberedValue(updateMirrorsScreenKt$UpdateMirrorsScreen$reorder$3$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            final ReorderableRowsState reorderableRowsStateRememberReorderableRowsState = ReorderableRowsKt.rememberReorderableRowsState(arrayList2, scrollStateRememberScrollState, function0, (Function2) updateMirrorsScreenKt$UpdateMirrorsScreen$reorder$3$1RememberedValue, composerStartRestartGroup, 384);
            String strStringResource = StringResources_androidKt.stringResource(R.string.about_mirror_sources, composerStartRestartGroup, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(reorderableRowsStateRememberReorderableRowsState);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpdateMirrorsScreenKt.UpdateMirrorsScreen$lambda$28$lambda$27(reorderableRowsStateRememberReorderableRowsState, (LayoutCoordinates) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            PageKt.PageScaffold(strStringResource, onBack, null, scrollStateRememberScrollState, OnGloballyPositionedModifierKt.onGloballyPositioned(companion, (Function1) objRememberedValue9), ComposableLambdaKt.rememberComposableLambda(-1940131600, true, new C08014(colors, coroutineScope, store, stateCollectAsState3, stateCollectAsState2, mutableState8, mutableState7, reorderableRowsStateRememberReorderableRowsState, stateCollectAsState, mutableState5, mutableState6, mutableState4), composer2, 54), composer2, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 4);
            composer2.startReplaceGroup(1801064036);
            if (UpdateMirrorsScreen$lambda$9(mutableState4) || UpdateMirrorsScreen$lambda$12(mutableState5) != null) {
                UpdateMirror updateMirrorUpdateMirrorsScreen$lambda$12 = UpdateMirrorsScreen$lambda$12(mutableState5);
                composer2.startReplaceGroup(-1633490746);
                Object objRememberedValue10 = composer2.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UpdateMirrorsScreenKt.UpdateMirrorsScreen$lambda$30$lambda$29(mutableState4, mutableState5);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue10);
                }
                composer2.endReplaceGroup();
                updateMirrorStore = store;
                MirrorDialog(updateMirrorStore, updateMirrorUpdateMirrorsScreen$lambda$12, (Function0) objRememberedValue10, composer2, i4 | 384);
            } else {
                updateMirrorStore = store;
            }
            composer2.endReplaceGroup();
            UpdateMirror updateMirrorUpdateMirrorsScreen$lambda$15 = UpdateMirrorsScreen$lambda$15(mutableState6);
            composer2.startReplaceGroup(1801069120);
            if (updateMirrorUpdateMirrorsScreen$lambda$15 != null) {
                composer2.startReplaceGroup(5004770);
                Object objRememberedValue11 = composer2.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    mutableState2 = mutableState6;
                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UpdateMirrorsScreenKt.UpdateMirrorsScreen$lambda$33$lambda$32$lambda$31(mutableState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue11);
                } else {
                    mutableState2 = mutableState6;
                }
                composer2.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue11, null, ComposableSingletons$UpdateMirrorsScreenKt.INSTANCE.m6662getLambda$1130897031$app_release(), ComposableSingletons$UpdateMirrorsScreenKt.INSTANCE.getLambda$979794328$app_release(), ComposableLambdaKt.rememberComposableLambda(-1204481609, true, new UpdateMirrorsScreenKt$UpdateMirrorsScreen$6$2(coroutineScope, store, updateMirrorUpdateMirrorsScreen$lambda$15, mutableState2, mutableState8), composer2, 54), ComposableLambdaKt.rememberComposableLambda(906209750, true, new UpdateMirrorsScreenKt$UpdateMirrorsScreen$6$3(mutableState2), composer2, 54), null, composer2, 224646, 66);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            composer2.endReplaceGroup();
            if (UpdateMirrorsScreen$lambda$18(mutableState7)) {
                composer2.startReplaceGroup(5004770);
                Object objRememberedValue12 = composer2.rememberedValue();
                if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState7;
                    objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UpdateMirrorsScreenKt.UpdateMirrorsScreen$lambda$35$lambda$34(mutableState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue12);
                } else {
                    mutableState = mutableState7;
                }
                composer2.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue12, null, ComposableSingletons$UpdateMirrorsScreenKt.INSTANCE.m6666getLambda$274268187$app_release(), ComposableSingletons$UpdateMirrorsScreenKt.INSTANCE.getLambda$691294630$app_release(), ComposableLambdaKt.rememberComposableLambda(1656857447, true, new AnonymousClass8(coroutineScope, updateMirrorStore, mutableState, mutableState8), composer2, 54), ComposableLambdaKt.rememberComposableLambda(-1672547032, true, new AnonymousClass9(mutableState), composer2, 54), null, composer2, 224646, 66);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
            updateMirrorStore = store;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UpdateMirrorsScreenKt.UpdateMirrorsScreen$lambda$36(updateMirrorStore, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean UpdateMirrorsScreen$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UpdateMirrorsScreen$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UpdateMirrorsScreen$lambda$10(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean UpdateMirrorsScreen$lambda$9(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final UpdateMirror UpdateMirrorsScreen$lambda$12(MutableState<UpdateMirror> mutableState) {
        return mutableState.getValue();
    }

    private static final UpdateMirror UpdateMirrorsScreen$lambda$15(MutableState<UpdateMirror> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean UpdateMirrorsScreen$lambda$18(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UpdateMirrorsScreen$lambda$19(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UpdateMirrorError UpdateMirrorsScreen$lambda$21(MutableState<UpdateMirrorError> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateMirrorsScreen$lambda$25$lambda$24(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$UpdateMirrorsScreen$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UpdateMirrorsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C08014 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<UpdateMirrorError> $actionError$delegate;
        final /* synthetic */ MutableState<Boolean> $adding$delegate;
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ MutableState<UpdateMirror> $deleting$delegate;
        final /* synthetic */ MutableState<UpdateMirror> $editing$delegate;
        final /* synthetic */ State<Boolean> $enabled$delegate;
        final /* synthetic */ State<List<UpdateMirror>> $mirrors$delegate;
        final /* synthetic */ ReorderableRowsState $reorder;
        final /* synthetic */ MutableState<Boolean> $resetting$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ UpdateMirrorStore $store;
        final /* synthetic */ State<Boolean> $unreadable$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        C08014(MikaColors mikaColors, CoroutineScope coroutineScope, UpdateMirrorStore updateMirrorStore, State<Boolean> state, State<Boolean> state2, MutableState<UpdateMirrorError> mutableState, MutableState<Boolean> mutableState2, ReorderableRowsState reorderableRowsState, State<? extends List<UpdateMirror>> state3, MutableState<UpdateMirror> mutableState3, MutableState<UpdateMirror> mutableState4, MutableState<Boolean> mutableState5) {
            this.$c = mikaColors;
            this.$scope = coroutineScope;
            this.$store = updateMirrorStore;
            this.$unreadable$delegate = state;
            this.$enabled$delegate = state2;
            this.$actionError$delegate = mutableState;
            this.$resetting$delegate = mutableState2;
            this.$reorder = reorderableRowsState;
            this.$mirrors$delegate = state3;
            this.$editing$delegate = mutableState3;
            this.$deleting$delegate = mutableState4;
            this.$adding$delegate = mutableState5;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            UpdateMirrorsScreenKt.UpdateMirrorsScreen$lambda$19(mutableState, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$UpdateMirrorsScreen$4$3, reason: invalid class name */
        /* JADX INFO: compiled from: UpdateMirrorsScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $adding$delegate;
            final /* synthetic */ MutableState<UpdateMirror> $deleting$delegate;
            final /* synthetic */ MutableState<UpdateMirror> $editing$delegate;
            final /* synthetic */ State<List<UpdateMirror>> $mirrors$delegate;
            final /* synthetic */ ReorderableRowsState $reorder;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass3(ReorderableRowsState reorderableRowsState, State<? extends List<UpdateMirror>> state, MutableState<UpdateMirror> mutableState, MutableState<UpdateMirror> mutableState2, MutableState<Boolean> mutableState3) {
                this.$reorder = reorderableRowsState;
                this.$mirrors$delegate = state;
                this.$editing$delegate = mutableState;
                this.$deleting$delegate = mutableState2;
                this.$adding$delegate = mutableState3;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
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
                    ComposerKt.traceEventStart(-710673945, i, -1, "com.wangzan101.mika.about.ui.UpdateMirrorsScreen.<anonymous>.<anonymous> (UpdateMirrorsScreen.kt:128)");
                }
                if (UpdateMirrorsScreenKt.UpdateMirrorsScreen$lambda$5(this.$mirrors$delegate).isEmpty()) {
                    composer.startReplaceGroup(-1793643785);
                    RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getLink(), StringResources_androidKt.stringResource(R.string.about_mirrors_empty, composer, 0), StringResources_androidKt.stringResource(R.string.about_mirrors_empty_sub, composer, 0), true, 0L, null, null, null, 0L, null, null, 0, null, null, composer, 3078, 0, 16368);
                    composer.endReplaceGroup();
                    composer2 = composer;
                } else {
                    composer2 = composer;
                    composer2.startReplaceGroup(-1793333692);
                    List listUpdateMirrorsScreen$lambda$5 = UpdateMirrorsScreenKt.UpdateMirrorsScreen$lambda$5(this.$mirrors$delegate);
                    ReorderableRowsState reorderableRowsState = this.$reorder;
                    MutableState<UpdateMirror> mutableState = this.$editing$delegate;
                    MutableState<UpdateMirror> mutableState2 = this.$deleting$delegate;
                    int i2 = 0;
                    for (Object obj : listUpdateMirrorsScreen$lambda$5) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        UpdateMirror updateMirror = (UpdateMirror) obj;
                        composer2.startMovableGroup(-934090357, updateMirror.getId());
                        ReorderableRowsKt.ReorderableRow(reorderableRowsState, updateMirror.getId(), i2, "mirror-drag-" + updateMirror.getId(), ComposableLambdaKt.rememberComposableLambda(-888184410, true, new UpdateMirrorsScreenKt$UpdateMirrorsScreen$4$3$1$1(updateMirror, reorderableRowsState, mutableState, mutableState2), composer2, 54), composer, CpioConstants.C_ISBLK);
                        composer.endMovableGroup();
                        i2 = i3;
                    }
                    composer.endReplaceGroup();
                }
                ImageVector plus = MikaIcons.INSTANCE.getPlus();
                String strStringResource = StringResources_androidKt.stringResource(R.string.about_mirrors_add, composer2, 0);
                composer2.startReplaceGroup(-1633490746);
                boolean zChangedInstance = composer2.changedInstance(this.$reorder);
                final ReorderableRowsState reorderableRowsState2 = this.$reorder;
                final MutableState<Boolean> mutableState3 = this.$adding$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$UpdateMirrorsScreen$4$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UpdateMirrorsScreenKt.C08014.AnonymousClass3.invoke$lambda$2$lambda$1(reorderableRowsState2, mutableState3);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(plus, strStringResource, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, null, composer, 3078, 0, 15860);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1(ReorderableRowsState reorderableRowsState, MutableState mutableState) {
                if (!reorderableRowsState.getBusy()) {
                    UpdateMirrorsScreenKt.UpdateMirrorsScreen$lambda$10(mutableState, true);
                }
                return Unit.INSTANCE;
            }
        }

        public final void invoke(ColumnScope PageScaffold, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1940131600, i, -1, "com.wangzan101.mika.about.ui.UpdateMirrorsScreen.<anonymous> (UpdateMirrorsScreen.kt:102)");
            }
            final CoroutineScope coroutineScope = this.$scope;
            final UpdateMirrorStore updateMirrorStore = this.$store;
            final State<Boolean> state = this.$unreadable$delegate;
            final State<Boolean> state2 = this.$enabled$delegate;
            final MutableState<UpdateMirrorError> mutableState = this.$actionError$delegate;
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(954588483, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt.UpdateMirrorsScreen.4.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope GroupCard, Composer composer2, int i2) {
                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(954588483, i2, -1, "com.wangzan101.mika.about.ui.UpdateMirrorsScreen.<anonymous>.<anonymous> (UpdateMirrorsScreen.kt:103)");
                    }
                    RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getRefresh(), StringResources_androidKt.stringResource(R.string.about_mirror_download, composer2, 0), null, true, 0L, null, null, null, 0L, null, null, 0, StringResources_androidKt.stringResource(R.string.about_mirror_download_detail, composer2, 0), ComposableLambdaKt.rememberComposableLambda(1415226276, true, new C01291(coroutineScope, updateMirrorStore, state, state2, mutableState), composer2, 54), composer2, 3078, 3072, 4084);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$UpdateMirrorsScreen$4$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: UpdateMirrorsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C01291 implements Function3<RowScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<UpdateMirrorError> $actionError$delegate;
                    final /* synthetic */ State<Boolean> $enabled$delegate;
                    final /* synthetic */ CoroutineScope $scope;
                    final /* synthetic */ UpdateMirrorStore $store;
                    final /* synthetic */ State<Boolean> $unreadable$delegate;

                    C01291(CoroutineScope coroutineScope, UpdateMirrorStore updateMirrorStore, State<Boolean> state, State<Boolean> state2, MutableState<UpdateMirrorError> mutableState) {
                        this.$scope = coroutineScope;
                        this.$store = updateMirrorStore;
                        this.$unreadable$delegate = state;
                        this.$enabled$delegate = state2;
                        this.$actionError$delegate = mutableState;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                        invoke(rowScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1415226276, i, -1, "com.wangzan101.mika.about.ui.UpdateMirrorsScreen.<anonymous>.<anonymous>.<anonymous> (UpdateMirrorsScreen.kt:110)");
                        }
                        if (!UpdateMirrorsScreenKt.UpdateMirrorsScreen$lambda$7(this.$unreadable$delegate)) {
                            boolean zUpdateMirrorsScreen$lambda$6 = UpdateMirrorsScreenKt.UpdateMirrorsScreen$lambda$6(this.$enabled$delegate);
                            composer.startReplaceGroup(-1746271574);
                            boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$store);
                            final CoroutineScope coroutineScope = this.$scope;
                            final UpdateMirrorStore updateMirrorStore = this.$store;
                            final MutableState<UpdateMirrorError> mutableState = this.$actionError$delegate;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$UpdateMirrorsScreen$4$1$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return UpdateMirrorsScreenKt.C08014.AnonymousClass1.C01291.invoke$lambda$1$lambda$0(coroutineScope, updateMirrorStore, mutableState, ((Boolean) obj).booleanValue());
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            ControlsKt.MikaSwitch(zUpdateMirrorsScreen$lambda$6, (Function1) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "mirrors-switch"), false, composer, 384, 8);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(CoroutineScope coroutineScope, UpdateMirrorStore updateMirrorStore, MutableState mutableState, boolean z) {
                        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new UpdateMirrorsScreenKt$UpdateMirrorsScreen$4$1$1$1$1$1(updateMirrorStore, z, mutableState, null), 3, null);
                        return Unit.INSTANCE;
                    }
                }
            }, composer, 54), composer, 48, 1);
            if (UpdateMirrorsScreenKt.UpdateMirrorsScreen$lambda$7(this.$unreadable$delegate)) {
                composer.startReplaceGroup(-1084906986);
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.about_mirrors_unreadable, composer, 0), null, this.$c.getBad(), composer, 0, 2);
                String strStringResource = StringResources_androidKt.stringResource(R.string.about_mirrors_reset, composer, 0);
                composer.startReplaceGroup(5004770);
                final MutableState<Boolean> mutableState2 = this.$resetting$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$UpdateMirrorsScreen$4$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UpdateMirrorsScreenKt.C08014.invoke$lambda$1$lambda$0(mutableState2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                ControlsKt.MikaButton(strStringResource, (Function0) objRememberedValue, PaddingKt.m685paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), 0.0f, 2, null), ButtonKind.Tonal, null, false, composer, 3504, 48);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1084533777);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-710673945, true, new AnonymousClass3(this.$reorder, this.$mirrors$delegate, this.$editing$delegate, this.$deleting$delegate, this.$adding$delegate), composer, 54), composer, 48, 1);
                SurfacesKt.GroupCard(null, ComposableSingletons$UpdateMirrorsScreenKt.INSTANCE.getLambda$53440414$app_release(), composer, 48, 1);
                UpdateMirrorError updateMirrorErrorUpdateMirrorsScreen$lambda$21 = UpdateMirrorsScreenKt.UpdateMirrorsScreen$lambda$21(this.$actionError$delegate);
                composer.startReplaceGroup(-450578014);
                if (updateMirrorErrorUpdateMirrorsScreen$lambda$21 != null) {
                    RowsKt.m9157FooterNoteFNF3uiM(UpdateMirrorsScreenKt.mirrorError(updateMirrorErrorUpdateMirrorsScreen$lambda$21, composer, 0), null, this.$c.getBad(), composer, 0, 2);
                    Unit unit = Unit.INSTANCE;
                }
                composer.endReplaceGroup();
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.about_mirrors_intro, composer, 0), null, 0L, composer, 0, 6);
                composer.startReplaceGroup(-450573756);
                if (UpdateMirrorsScreenKt.UpdateMirrorsScreen$lambda$5(this.$mirrors$delegate).size() > 1) {
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.recommendations_drag_hint, composer, 0), null, 0L, composer, 0, 6);
                }
                composer.endReplaceGroup();
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.about_mirrors_reset, composer, 0);
                composer.startReplaceGroup(5004770);
                final MutableState<Boolean> mutableState3 = this.$resetting$delegate;
                Object objRememberedValue2 = composer.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$UpdateMirrorsScreen$4$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UpdateMirrorsScreenKt.C08014.invoke$lambda$4$lambda$3(mutableState3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                ControlsKt.MikaButton(strStringResource2, (Function0) objRememberedValue2, PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(4)), ButtonKind.Tonal, null, false, composer, 3504, 48);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(MutableState mutableState) {
            UpdateMirrorsScreenKt.UpdateMirrorsScreen$lambda$19(mutableState, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateMirrorsScreen$lambda$28$lambda$27(ReorderableRowsState reorderableRowsState, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        reorderableRowsState.setViewport(LayoutCoordinatesKt.boundsInWindow(it));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateMirrorsScreen$lambda$30$lambda$29(MutableState mutableState, MutableState mutableState2) {
        UpdateMirrorsScreen$lambda$10(mutableState, false);
        mutableState2.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateMirrorsScreen$lambda$33$lambda$32$lambda$31(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateMirrorsScreen$lambda$35$lambda$34(MutableState mutableState) {
        UpdateMirrorsScreen$lambda$19(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$UpdateMirrorsScreen$8, reason: invalid class name */
    /* JADX INFO: compiled from: UpdateMirrorsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass8 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<UpdateMirrorError> $actionError$delegate;
        final /* synthetic */ MutableState<Boolean> $resetting$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ UpdateMirrorStore $store;

        AnonymousClass8(CoroutineScope coroutineScope, UpdateMirrorStore updateMirrorStore, MutableState<Boolean> mutableState, MutableState<UpdateMirrorError> mutableState2) {
            this.$scope = coroutineScope;
            this.$store = updateMirrorStore;
            this.$resetting$delegate = mutableState;
            this.$actionError$delegate = mutableState2;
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
                ComposerKt.traceEventStart(1656857447, i, -1, "com.wangzan101.mika.about.ui.UpdateMirrorsScreen.<anonymous> (UpdateMirrorsScreen.kt:199)");
            }
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$store);
            final CoroutineScope coroutineScope = this.$scope;
            final UpdateMirrorStore updateMirrorStore = this.$store;
            final MutableState<Boolean> mutableState = this.$resetting$delegate;
            final MutableState<UpdateMirrorError> mutableState2 = this.$actionError$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$UpdateMirrorsScreen$8$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UpdateMirrorsScreenKt.AnonymousClass8.invoke$lambda$1$lambda$0(coroutineScope, updateMirrorStore, mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "mirrors-reset"), false, null, null, null, null, null, null, ComposableSingletons$UpdateMirrorsScreenKt.INSTANCE.getLambda$459039140$app_release(), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CoroutineScope coroutineScope, UpdateMirrorStore updateMirrorStore, MutableState mutableState, MutableState mutableState2) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new UpdateMirrorsScreenKt$UpdateMirrorsScreen$8$1$1$1(updateMirrorStore, mutableState, mutableState2, null), 3, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$UpdateMirrorsScreen$9, reason: invalid class name */
    /* JADX INFO: compiled from: UpdateMirrorsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass9 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $resetting$delegate;

        AnonymousClass9(MutableState<Boolean> mutableState) {
            this.$resetting$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            UpdateMirrorsScreenKt.UpdateMirrorsScreen$lambda$19(mutableState, false);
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
                ComposerKt.traceEventStart(-1672547032, i, -1, "com.wangzan101.mika.about.ui.UpdateMirrorsScreen.<anonymous> (UpdateMirrorsScreen.kt:206)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$resetting$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$UpdateMirrorsScreen$9$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UpdateMirrorsScreenKt.AnonymousClass9.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$UpdateMirrorsScreenKt.INSTANCE.getLambda$1424601957$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    private static final void MirrorDialog(final UpdateMirrorStore updateMirrorStore, final UpdateMirror updateMirror, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(81814269);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(updateMirrorStore) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(updateMirror) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(81814269, i2, -1, "com.wangzan101.mika.about.ui.MirrorDialog (UpdateMirrorsScreen.kt:212)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                String name = updateMirror != null ? updateMirror.getName() : null;
                if (name == null) {
                    name = "";
                }
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(name, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                String prefix = updateMirror != null ? updateMirror.getPrefix() : null;
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(prefix != null ? prefix : "", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState5 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            MutableState mutableState6 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue7 = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue7).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            boolean z = UpdateMirrors.INSTANCE.normalizePrefix(MirrorDialog$lambda$41(mutableState2)) != null;
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean z2 = (i2 & 896) == 256;
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UpdateMirrorsScreenKt.MirrorDialog$lambda$56$lambda$55(function0, mutableState4);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            DialogKt.MikaDialog((Function0) objRememberedValue8, null, ComposableLambdaKt.rememberComposableLambda(255328230, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt.MirrorDialog.2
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
                        ComposerKt.traceEventStart(255328230, i3, -1, "com.wangzan101.mika.about.ui.MirrorDialog.<anonymous> (UpdateMirrorsScreen.kt:250)");
                    }
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(updateMirror == null ? R.string.about_mirrors_add : R.string.about_mirrors_edit, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(177337959, true, new AnonymousClass3(z, colors, mutableState, mutableState4, mutableState3, mutableState2, mutableState6, coroutineScope, mutableState5), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(99347688, true, new AnonymousClass4(z, coroutineScope, updateMirror, updateMirrorStore, function0, mutableState4, mutableState3, mutableState, mutableState2), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(21357417, true, new AnonymousClass5(function0, mutableState4), composerStartRestartGroup, 54), new DialogProperties(false, false, false, 5, (DefaultConstructorMarker) null), composer2, 1797504, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UpdateMirrorsScreenKt.MirrorDialog$lambda$57(updateMirrorStore, updateMirror, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MirrorDialog$lambda$38(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MirrorDialog$lambda$41(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UpdateMirrorError MirrorDialog$lambda$44(MutableState<UpdateMirrorError> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean MirrorDialog$lambda$47(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MirrorDialog$lambda$48(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean MirrorDialog$lambda$50(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MirrorDialog$lambda$51(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean MirrorDialog$lambda$53(MutableState<Boolean> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MirrorDialog$save(boolean z, CoroutineScope coroutineScope, MutableState<Boolean> mutableState, MutableState<UpdateMirrorError> mutableState2, Function0<Unit> function0, UpdateMirror updateMirror, UpdateMirrorStore updateMirrorStore, MutableState<String> mutableState3, MutableState<String> mutableState4) {
        if (MirrorDialog$lambda$47(mutableState) || !z) {
            return;
        }
        MirrorDialog$lambda$48(mutableState, true);
        mutableState2.setValue(null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new UpdateMirrorsScreenKt$MirrorDialog$save$1(function0, updateMirror, updateMirrorStore, mutableState3, mutableState4, mutableState, mutableState2, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MirrorDialog$test(CoroutineScope coroutineScope, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3) {
        String strNormalizePrefix;
        if (MirrorDialog$lambda$50(mutableState) || (strNormalizePrefix = UpdateMirrors.INSTANCE.normalizePrefix(MirrorDialog$lambda$41(mutableState2))) == null) {
            return;
        }
        MirrorDialog$lambda$51(mutableState, true);
        mutableState3.setValue(null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new UpdateMirrorsScreenKt$MirrorDialog$test$1(strNormalizePrefix, mutableState2, mutableState3, mutableState, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MirrorDialog$lambda$56$lambda$55(Function0 function0, MutableState mutableState) {
        if (!MirrorDialog$lambda$47(mutableState)) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$MirrorDialog$3, reason: invalid class name */
    /* JADX INFO: compiled from: UpdateMirrorsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ MutableState<UpdateMirrorError> $error$delegate;
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ MutableState<String> $prefix$delegate;
        final /* synthetic */ boolean $prefixOk;
        final /* synthetic */ MutableState<Boolean> $saving$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<Boolean> $testResult$delegate;
        final /* synthetic */ MutableState<Boolean> $testing$delegate;

        AnonymousClass3(boolean z, MikaColors mikaColors, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<UpdateMirrorError> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, CoroutineScope coroutineScope, MutableState<Boolean> mutableState6) {
            this.$prefixOk = z;
            this.$c = mikaColors;
            this.$name$delegate = mutableState;
            this.$saving$delegate = mutableState2;
            this.$error$delegate = mutableState3;
            this.$prefix$delegate = mutableState4;
            this.$testResult$delegate = mutableState5;
            this.$scope = coroutineScope;
            this.$testing$delegate = mutableState6;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            UpdateMirrorsScreenKt.MirrorDialog$lambda$39(mutableState, it);
            UpdateMirrorsScreenKt.MirrorDialog$lambda$45(mutableState2, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$3$lambda$2(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            UpdateMirrorsScreenKt.MirrorDialog$lambda$42(mutableState, it);
            UpdateMirrorsScreenKt.MirrorDialog$lambda$45(mutableState2, null);
            UpdateMirrorsScreenKt.MirrorDialog$lambda$54(mutableState3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8$lambda$6$lambda$5(CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
            UpdateMirrorsScreenKt.MirrorDialog$test(coroutineScope, mutableState, mutableState2, mutableState3);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            final MutableState<String> mutableState;
            final MutableState<Boolean> mutableState2;
            final MutableState<UpdateMirrorError> mutableState3;
            final MutableState<Boolean> mutableState4;
            final MutableState<Boolean> mutableState5;
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(177337959, i, -1, "com.wangzan101.mika.about.ui.MirrorDialog.<anonymous> (UpdateMirrorsScreen.kt:252)");
            }
            boolean z = this.$prefixOk;
            MikaColors mikaColors = this.$c;
            final MutableState<String> mutableState6 = this.$name$delegate;
            MutableState<Boolean> mutableState7 = this.$saving$delegate;
            final MutableState<UpdateMirrorError> mutableState8 = this.$error$delegate;
            MutableState<String> mutableState9 = this.$prefix$delegate;
            MutableState<Boolean> mutableState10 = this.$testResult$delegate;
            final CoroutineScope coroutineScope = this.$scope;
            MutableState<Boolean> mutableState11 = this.$testing$delegate;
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
            String strMirrorDialog$lambda$38 = UpdateMirrorsScreenKt.MirrorDialog$lambda$38(mutableState6);
            boolean z2 = !UpdateMirrorsScreenKt.MirrorDialog$lambda$47(mutableState7);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            composer.startReplaceGroup(-1633490746);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$MirrorDialog$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpdateMirrorsScreenKt.AnonymousClass3.invoke$lambda$9$lambda$1$lambda$0(mutableState6, mutableState8, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strMirrorDialog$lambda$38, (Function1<? super String, Unit>) objRememberedValue, modifierFillMaxWidth$default, z2, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$UpdateMirrorsScreenKt.INSTANCE.getLambda$2131597927$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1573296, 12582912, 917424);
            String strMirrorDialog$lambda$41 = UpdateMirrorsScreenKt.MirrorDialog$lambda$41(mutableState9);
            boolean z3 = (StringsKt.isBlank(UpdateMirrorsScreenKt.MirrorDialog$lambda$41(mutableState9)) || z) ? false : true;
            boolean z4 = !UpdateMirrorsScreenKt.MirrorDialog$lambda$47(mutableState7);
            float f = 8;
            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null);
            composer.startReplaceGroup(-1746271574);
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState9;
                mutableState2 = mutableState10;
                mutableState3 = mutableState8;
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$MirrorDialog$3$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpdateMirrorsScreenKt.AnonymousClass3.invoke$lambda$9$lambda$3$lambda$2(mutableState, mutableState3, mutableState2, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            } else {
                mutableState = mutableState9;
                mutableState2 = mutableState10;
                mutableState3 = mutableState8;
            }
            composer.endReplaceGroup();
            MutableState<Boolean> mutableState12 = mutableState2;
            final MutableState<String> mutableState13 = mutableState;
            MutableState<UpdateMirrorError> mutableState14 = mutableState3;
            TextFieldsKt.MikaTextField(strMirrorDialog$lambda$41, (Function1<? super String, Unit>) objRememberedValue2, modifierM687paddingqDBjuR0$default, z4, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$UpdateMirrorsScreenKt.INSTANCE.m6664getLambda$211136802$app_release(), (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$UpdateMirrorsScreenKt.INSTANCE.getLambda$38964477$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, z3, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 14156208, 12582912, 909104);
            composer.startReplaceGroup(-103838127);
            if (!StringsKt.isBlank(UpdateMirrorsScreenKt.MirrorDialog$lambda$41(mutableState13)) && !z) {
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.about_mirrors_invalid_prefix, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 48, 1572864, 65528);
            }
            composer.endReplaceGroup();
            UpdateMirrorError updateMirrorErrorMirrorDialog$lambda$44 = UpdateMirrorsScreenKt.MirrorDialog$lambda$44(mutableState14);
            composer.startReplaceGroup(-103828670);
            if (updateMirrorErrorMirrorDialog$lambda$44 != null) {
                TextKt.m2375Text4IGK_g(UpdateMirrorsScreenKt.mirrorError(updateMirrorErrorMirrorDialog$lambda$44, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 48, 1572864, 65528);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            float f2 = 4;
            Modifier modifierM687paddingqDBjuR0$default2 = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f2), 0.0f, 0.0f, 13, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM687paddingqDBjuR0$default2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            boolean z5 = (!z || UpdateMirrorsScreenKt.MirrorDialog$lambda$50(mutableState11) || UpdateMirrorsScreenKt.MirrorDialog$lambda$47(mutableState7)) ? false : true;
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "mirror-test");
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer.changedInstance(coroutineScope);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                mutableState4 = mutableState11;
                mutableState5 = mutableState12;
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$MirrorDialog$3$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UpdateMirrorsScreenKt.AnonymousClass3.invoke$lambda$9$lambda$8$lambda$6$lambda$5(coroutineScope, mutableState4, mutableState13, mutableState5);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            } else {
                mutableState4 = mutableState11;
                mutableState5 = mutableState12;
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue3, modifierTestTag, z5, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-345894530, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$MirrorDialog$3$1$4$2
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
                        ComposerKt.traceEventStart(-345894530, i2, -1, "com.wangzan101.mika.about.ui.MirrorDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UpdateMirrorsScreen.kt:280)");
                    }
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(UpdateMirrorsScreenKt.MirrorDialog$lambda$50(mutableState4) ? R.string.about_mirrors_testing : R.string.about_mirrors_test, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
            Boolean boolMirrorDialog$lambda$53 = UpdateMirrorsScreenKt.MirrorDialog$lambda$53(mutableState5);
            composer.startReplaceGroup(2140947653);
            if (boolMirrorDialog$lambda$53 != null) {
                boolean zBooleanValue = boolMirrorDialog$lambda$53.booleanValue();
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(zBooleanValue ? R.string.about_mirrors_test_ok : R.string.about_mirrors_test_fail, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f2), 0.0f, 0.0f, 0.0f, 14, null), zBooleanValue ? mikaColors.getOk() : mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 48, 1572864, 65528);
                Unit unit3 = Unit.INSTANCE;
                Unit unit4 = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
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
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$MirrorDialog$4, reason: invalid class name */
    /* JADX INFO: compiled from: UpdateMirrorsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<UpdateMirrorError> $error$delegate;
        final /* synthetic */ UpdateMirror $initial;
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ MutableState<String> $prefix$delegate;
        final /* synthetic */ boolean $prefixOk;
        final /* synthetic */ MutableState<Boolean> $saving$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ UpdateMirrorStore $store;

        AnonymousClass4(boolean z, CoroutineScope coroutineScope, UpdateMirror updateMirror, UpdateMirrorStore updateMirrorStore, Function0<Unit> function0, MutableState<Boolean> mutableState, MutableState<UpdateMirrorError> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4) {
            this.$prefixOk = z;
            this.$scope = coroutineScope;
            this.$initial = updateMirror;
            this.$store = updateMirrorStore;
            this.$onDismiss = function0;
            this.$saving$delegate = mutableState;
            this.$error$delegate = mutableState2;
            this.$name$delegate = mutableState3;
            this.$prefix$delegate = mutableState4;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(boolean z, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, Function0 function0, UpdateMirror updateMirror, UpdateMirrorStore updateMirrorStore, MutableState mutableState3, MutableState mutableState4) {
            UpdateMirrorsScreenKt.MirrorDialog$save(z, coroutineScope, mutableState, mutableState2, function0, updateMirror, updateMirrorStore, mutableState3, mutableState4);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(99347688, i, -1, "com.wangzan101.mika.about.ui.MirrorDialog.<anonymous> (UpdateMirrorsScreen.kt:293)");
            }
            composer.startReplaceGroup(-1224400529);
            boolean zChanged = composer.changed(this.$prefixOk) | composer.changedInstance(this.$scope) | composer.changed(this.$initial) | composer.changedInstance(this.$store) | composer.changed(this.$onDismiss);
            final boolean z = this.$prefixOk;
            final CoroutineScope coroutineScope = this.$scope;
            final MutableState<Boolean> mutableState = this.$saving$delegate;
            final MutableState<UpdateMirrorError> mutableState2 = this.$error$delegate;
            final Function0<Unit> function0 = this.$onDismiss;
            final UpdateMirror updateMirror = this.$initial;
            final UpdateMirrorStore updateMirrorStore = this.$store;
            final MutableState<String> mutableState3 = this.$name$delegate;
            final MutableState<String> mutableState4 = this.$prefix$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$MirrorDialog$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UpdateMirrorsScreenKt.AnonymousClass4.invoke$lambda$1$lambda$0(z, coroutineScope, mutableState, mutableState2, function0, updateMirror, updateMirrorStore, mutableState3, mutableState4);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function1 = (Function0) objRememberedValue;
            composer.endReplaceGroup();
            ButtonKt.TextButton(function1, TestTagKt.testTag(Modifier.INSTANCE, "mirror-save"), !UpdateMirrorsScreenKt.MirrorDialog$lambda$47(this.$saving$delegate) && this.$prefixOk, null, null, null, null, null, null, ComposableSingletons$UpdateMirrorsScreenKt.INSTANCE.m6665getLambda$2146607899$app_release(), composer, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$MirrorDialog$5, reason: invalid class name */
    /* JADX INFO: compiled from: UpdateMirrorsScreen.kt */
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
            if (!UpdateMirrorsScreenKt.MirrorDialog$lambda$47(mutableState)) {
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
                ComposerKt.traceEventStart(21357417, i, -1, "com.wangzan101.mika.about.ui.MirrorDialog.<anonymous> (UpdateMirrorsScreen.kt:297)");
            }
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$onDismiss);
            final Function0<Unit> function0 = this.$onDismiss;
            final MutableState<Boolean> mutableState = this.$saving$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$MirrorDialog$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UpdateMirrorsScreenKt.AnonymousClass5.invoke$lambda$1$lambda$0(function0, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$UpdateMirrorsScreenKt.INSTANCE.getLambda$2070369126$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeleteMirrorButton(final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1594008899);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1594008899, i2, -1, "com.wangzan101.mika.about.ui.DeleteMirrorButton (UpdateMirrorsScreen.kt:304)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.about_mirrors_delete, composerStartRestartGroup, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UpdateMirrorsScreenKt.DeleteMirrorButton$lambda$59(function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String mirrorError(UpdateMirrorError updateMirrorError, Composer composer, int i) {
        String strStringResource;
        composer.startReplaceGroup(779654633);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(779654633, i, -1, "com.wangzan101.mika.about.ui.mirrorError (UpdateMirrorsScreen.kt:315)");
        }
        switch (WhenMappings.$EnumSwitchMapping$0[updateMirrorError.ordinal()]) {
            case 1:
                composer.startReplaceGroup(1923796828);
                strStringResource = StringResources_androidKt.stringResource(R.string.about_mirrors_invalid_name, composer, 0);
                composer.endReplaceGroup();
                break;
            case 2:
                composer.startReplaceGroup(1923799742);
                strStringResource = StringResources_androidKt.stringResource(R.string.about_mirrors_invalid_prefix, composer, 0);
                composer.endReplaceGroup();
                break;
            case 3:
                composer.startReplaceGroup(1923802585);
                strStringResource = StringResources_androidKt.stringResource(R.string.about_mirrors_duplicate, composer, 0);
                composer.endReplaceGroup();
                break;
            case 4:
                composer.startReplaceGroup(1923805227);
                strStringResource = StringResources_androidKt.stringResource(R.string.about_mirrors_too_many, new Object[]{8}, composer, 0);
                composer.endReplaceGroup();
                break;
            case 5:
                composer.startReplaceGroup(1923808507);
                strStringResource = StringResources_androidKt.stringResource(R.string.about_mirrors_save_failed, composer, 0);
                composer.endReplaceGroup();
                break;
            case 6:
                composer.startReplaceGroup(1923811290);
                strStringResource = StringResources_androidKt.stringResource(R.string.about_mirrors_unreadable, composer, 0);
                composer.endReplaceGroup();
                break;
            default:
                composer.startReplaceGroup(1923795668);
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
    public static final List<UpdateMirror> UpdateMirrorsScreen$lambda$5(State<? extends List<UpdateMirror>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean UpdateMirrorsScreen$lambda$6(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean UpdateMirrorsScreen$lambda$7(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MirrorDialog$lambda$39(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MirrorDialog$lambda$42(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MirrorDialog$lambda$45(MutableState<UpdateMirrorError> mutableState, UpdateMirrorError updateMirrorError) {
        mutableState.setValue(updateMirrorError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MirrorDialog$lambda$54(MutableState<Boolean> mutableState, Boolean bool) {
        mutableState.setValue(bool);
    }
}
