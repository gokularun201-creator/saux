package com.wangzan101.mika.files.ui;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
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
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.HelperHub;
import com.wangzan101.mika.settings.DeviceDirectory;
import com.wangzan101.mika.settings.DeviceDirectoryStore;
import com.wangzan101.mika.shell.IMikaShell;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.lang3.StringUtils;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: DeviceDirectoriesScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a+\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\b¨\u0006\t²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010\f\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\u0010\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u008a\u0084\u0002²\u0006\f\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u008a\u0084\u0002²\u0006\f\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u008a\u0084\u0002²\u0006\f\u0010\u0016\u001a\u0004\u0018\u00010\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\u0016\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u0019X\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\u001aX\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u001aX\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u001aX\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u000bX\u008a\u008e\u0002"}, d2 = {"DeviceDirectoriesScreen", "", "store", "Lcom/wangzan101/mika/settings/DeviceDirectoryStore;", "hub", "Lcom/wangzan101/mika/cap/phone/shell/HelperHub;", "onBack", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/settings/DeviceDirectoryStore;Lcom/wangzan101/mika/cap/phone/shell/HelperHub;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_release", "writeError", "", "authorizationInvalid", "syncAttempt", "", "directories", "", "Lcom/wangzan101/mika/settings/DeviceDirectory;", "syncedRevision", "", "shell", "Lcom/wangzan101/mika/shell/IMikaShell;", "editing", "adding", "statuses", "", "", "name", "path", "description", "error"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DeviceDirectoriesScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeviceDirectoriesScreen$lambda$39(DeviceDirectoryStore deviceDirectoryStore, HelperHub helperHub, Function0 function0, int i, Composer composer, int i2) {
        DeviceDirectoriesScreen(deviceDirectoryStore, helperHub, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x027e  */
    /* JADX WARN: Code duplicated, block: B:109:0x02de  */
    /* JADX WARN: Code duplicated, block: B:111:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:115:0x0309 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x030b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0310  */
    /* JADX WARN: Code duplicated, block: B:119:0x0313  */
    /* JADX WARN: Code duplicated, block: B:123:0x033a  */
    /* JADX WARN: Code duplicated, block: B:125:0x0342 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x0344  */
    /* JADX WARN: Code duplicated, block: B:127:0x0349  */
    /* JADX WARN: Code duplicated, block: B:129:0x034c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0372  */
    /* JADX WARN: Code duplicated, block: B:135:0x037a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x037c  */
    /* JADX WARN: Code duplicated, block: B:137:0x0381  */
    /* JADX WARN: Code duplicated, block: B:140:0x0385  */
    /* JADX WARN: Code duplicated, block: B:144:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:146:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:149:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:150:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:154:0x045f  */
    /* JADX WARN: Instruction removed from duplicated block: B:109:0x02de, please report this as an issue */
    public static final void DeviceDirectoriesScreen(final DeviceDirectoryStore store, final HelperHub hub, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Long lValueOf;
        MutableState mutableState;
        boolean zChanged;
        DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$2$1 deviceDirectoriesScreenKt$DeviceDirectoriesScreen$2$1RememberedValue;
        final MutableState mutableState2;
        DeviceDirectory deviceDirectoryDeviceDirectoriesScreen$lambda$16;
        boolean zChanged2;
        String name;
        SnapshotMutationPolicy snapshotMutationPolicy;
        Object objMutableStateOf$default;
        boolean zChanged3;
        Object objRememberedValue;
        Object path;
        boolean zChanged4;
        Object objRememberedValue2;
        Object description;
        boolean zChanged5;
        Object objRememberedValue3;
        DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$4$1 deviceDirectoriesScreenKt$DeviceDirectoriesScreen$4$1RememberedValue;
        MutableState mutableState3;
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(hub, "hub");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1222329611);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(store) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(hub) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1222329611, i3, -1, "com.wangzan101.mika.files.ui.DeviceDirectoriesScreen (DeviceDirectoriesScreen.kt:21)");
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged6 = composerStartRestartGroup.changed(store);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged6 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                try {
                    objRememberedValue4 = store.directories();
                } catch (IllegalStateException unused) {
                    objRememberedValue4 = null;
                }
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            List listEmptyList = (List) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged7 = composerStartRestartGroup.changed(store);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged7 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(listEmptyList == null), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged8 = composerStartRestartGroup.changed(store);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged8 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            final MutableState mutableState5 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged9 = composerStartRestartGroup.changed(store);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged9 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            final MutableIntState mutableIntState = (MutableIntState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged10 = composerStartRestartGroup.changed(store);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged10 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = FlowKt.m11289catch(store.changes(), new DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$directories$2$1(mutableState4, null));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            Flow flow = (Flow) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(flow, listEmptyList, null, composerStartRestartGroup, 0, 2);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged11 = composerStartRestartGroup.changed(store);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChanged11 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = store.syncedRevision();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateCollectAsState2 = SnapshotStateKt.collectAsState((StateFlow) objRememberedValue9, null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState3 = SnapshotStateKt.collectAsState(hub.getShell(), null, composerStartRestartGroup, 0, 1);
            try {
                lValueOf = Long.valueOf(store.authorizationSnapshot().getRevision());
            } catch (IllegalStateException unused2) {
                lValueOf = null;
            }
            final boolean z = DeviceDirectoriesScreen$lambda$13(stateCollectAsState2) != null && Intrinsics.areEqual(DeviceDirectoriesScreen$lambda$13(stateCollectAsState2), lValueOf);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            final MutableState mutableState6 = (MutableState) objRememberedValue10;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                objRememberedValue11 = mutableStateMutableStateOf$default;
            }
            MutableState mutableState7 = (MutableState) objRememberedValue11;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(MapsKt.emptyMap(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
            }
            final MutableState mutableState8 = (MutableState) objRememberedValue12;
            composerStartRestartGroup.endReplaceGroup();
            Object[] objArr = {hub, DeviceDirectoriesScreen$lambda$14(stateCollectAsState3), lValueOf, Integer.valueOf(DeviceDirectoriesScreen$lambda$8(mutableIntState))};
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged12 = composerStartRestartGroup.changed(lValueOf) | composerStartRestartGroup.changedInstance(hub);
            DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$1$1 deviceDirectoriesScreenKt$DeviceDirectoriesScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged12) {
                mutableState = mutableState7;
            } else {
                mutableState = mutableState7;
                if (deviceDirectoriesScreenKt$DeviceDirectoriesScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(objArr, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) deviceDirectoriesScreenKt$DeviceDirectoriesScreen$1$1RememberedValue, composerStartRestartGroup, 0);
                Object[] objArr2 = {hub, DeviceDirectoriesScreen$lambda$14(stateCollectAsState3), DeviceDirectoriesScreen$lambda$11(stateCollectAsState), DeviceDirectoriesScreen$lambda$13(stateCollectAsState2)};
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                zChanged = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(hub);
                deviceDirectoriesScreenKt$DeviceDirectoriesScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || deviceDirectoriesScreenKt$DeviceDirectoriesScreen$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    deviceDirectoriesScreenKt$DeviceDirectoriesScreen$2$1RememberedValue = new DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$2$1(stateCollectAsState, hub, mutableState8, null);
                    composerStartRestartGroup.updateRememberedValue(deviceDirectoriesScreenKt$DeviceDirectoriesScreen$2$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(objArr2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) deviceDirectoriesScreenKt$DeviceDirectoriesScreen$2$1RememberedValue, composerStartRestartGroup, 0);
                mutableState2 = mutableState;
                PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.device_dirs_title, composerStartRestartGroup, 0), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(87234318, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt.DeviceDirectoriesScreen.3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$3$1, reason: invalid class name */
                    /* JADX INFO: compiled from: DeviceDirectoriesScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ MutableState<Boolean> $adding$delegate;
                        final /* synthetic */ MutableState<Boolean> $authorizationInvalid$delegate;
                        final /* synthetic */ State<List<DeviceDirectory>> $directories$delegate;
                        final /* synthetic */ MutableState<DeviceDirectory> $editing$delegate;
                        final /* synthetic */ MutableState<Map<String, String>> $statuses$delegate;
                        final /* synthetic */ DeviceDirectoryStore $store;
                        final /* synthetic */ MutableIntState $syncAttempt$delegate;
                        final /* synthetic */ boolean $synced;
                        final /* synthetic */ MutableState<Boolean> $writeError$delegate;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass1(boolean z, MutableIntState mutableIntState, State<? extends List<DeviceDirectory>> state, MutableState<Map<String, String>> mutableState, MutableState<DeviceDirectory> mutableState2, DeviceDirectoryStore deviceDirectoryStore, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5) {
                            this.$synced = z;
                            this.$syncAttempt$delegate = mutableIntState;
                            this.$directories$delegate = state;
                            this.$statuses$delegate = mutableState;
                            this.$editing$delegate = mutableState2;
                            this.$store = deviceDirectoryStore;
                            this.$writeError$delegate = mutableState3;
                            this.$authorizationInvalid$delegate = mutableState4;
                            this.$adding$delegate = mutableState5;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(MutableIntState mutableIntState) {
                            DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$9(mutableIntState, DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$8(mutableIntState) + 1);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$4$lambda$3$lambda$2(DeviceDirectory deviceDirectory, MutableState mutableState) {
                            DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$17(mutableState, deviceDirectory);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$6$lambda$5(MutableState mutableState) {
                            DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$20(mutableState, true);
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Code duplicated, block: B:50:0x0155  */
                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            int i2;
                            String strStringResource;
                            String strStringResource2;
                            MutableState<Boolean> mutableState;
                            MutableState<Boolean> mutableState2;
                            DeviceDirectoryStore deviceDirectoryStore;
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1649398629, i, -1, "com.wangzan101.mika.files.ui.DeviceDirectoriesScreen.<anonymous>.<anonymous> (DeviceDirectoriesScreen.kt:66)");
                            }
                            composer.startReplaceGroup(-229149662);
                            if (!this.$synced) {
                                String strStringResource3 = StringResources_androidKt.stringResource(R.string.device_dirs_retry_sync, composer, 0);
                                composer.startReplaceGroup(5004770);
                                boolean zChanged = composer.changed(this.$syncAttempt$delegate);
                                final MutableIntState mutableIntState = this.$syncAttempt$delegate;
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$3$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return DeviceDirectoriesScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$1$lambda$0(mutableIntState);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                RowsKt.m9161ListRowkE2Emc(null, strStringResource3, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableSingletons$DeviceDirectoriesScreenKt.INSTANCE.m7972getLambda$1167467979$app_release(), composer, 3078, 3072, 7668);
                            }
                            composer.endReplaceGroup();
                            Composer composer2 = composer;
                            composer2.startReplaceGroup(-229142893);
                            List listDeviceDirectoriesScreen$lambda$11 = DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$11(this.$directories$delegate);
                            boolean z = this.$synced;
                            MutableState<Map<String, String>> mutableState3 = this.$statuses$delegate;
                            final MutableState<DeviceDirectory> mutableState4 = this.$editing$delegate;
                            DeviceDirectoryStore deviceDirectoryStore2 = this.$store;
                            MutableState<Boolean> mutableState5 = this.$writeError$delegate;
                            MutableState<Boolean> mutableState6 = this.$authorizationInvalid$delegate;
                            int i3 = 0;
                            for (Object obj : listDeviceDirectoriesScreen$lambda$11) {
                                int i4 = i3 + 1;
                                if (i3 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                final DeviceDirectory deviceDirectory = (DeviceDirectory) obj;
                                if (deviceDirectory.getAllowed()) {
                                    i2 = 0;
                                    composer2.startReplaceGroup(1515853972);
                                    String str = (String) DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$22(mutableState3).get(deviceDirectory.getPath());
                                    if (str == null) {
                                        composer2.startReplaceGroup(-1198018409);
                                        strStringResource = StringResources_androidKt.stringResource(R.string.device_dirs_unknown, composer2, 0);
                                        composer.endReplaceGroup();
                                    } else {
                                        int iHashCode = str.hashCode();
                                        if (iHashCode != -1335395429) {
                                            if (iHashCode != 3548) {
                                                if (iHashCode == 1615526678 && str.equals("not_found")) {
                                                    composer2.startReplaceGroup(-1198023177);
                                                    strStringResource = StringResources_androidKt.stringResource(R.string.device_dirs_missing, composer2, 0);
                                                    composer.endReplaceGroup();
                                                } else {
                                                    composer2.startReplaceGroup(-1198018409);
                                                    strStringResource = StringResources_androidKt.stringResource(R.string.device_dirs_unknown, composer2, 0);
                                                    composer.endReplaceGroup();
                                                }
                                            } else if (str.equals("ok")) {
                                                composer2.startReplaceGroup(-1198025799);
                                                strStringResource = StringResources_androidKt.stringResource(R.string.device_dirs_available, composer2, 0);
                                                composer.endReplaceGroup();
                                            } else {
                                                composer2.startReplaceGroup(-1198018409);
                                                strStringResource = StringResources_androidKt.stringResource(R.string.device_dirs_unknown, composer2, 0);
                                                composer.endReplaceGroup();
                                            }
                                        } else if (str.equals("denied")) {
                                            composer2.startReplaceGroup(-1198020714);
                                            strStringResource = StringResources_androidKt.stringResource(R.string.device_dirs_denied, composer2, 0);
                                            composer.endReplaceGroup();
                                        } else {
                                            composer2.startReplaceGroup(-1198018409);
                                            strStringResource = StringResources_androidKt.stringResource(R.string.device_dirs_unknown, composer2, 0);
                                            composer.endReplaceGroup();
                                        }
                                    }
                                } else {
                                    composer2.startReplaceGroup(-1198029602);
                                    i2 = 0;
                                    strStringResource = StringResources_androidKt.stringResource(R.string.device_dirs_not_authorized, composer2, 0);
                                }
                                composer.endReplaceGroup();
                                String source = deviceDirectory.getSource();
                                if (Intrinsics.areEqual(source, "preset")) {
                                    composer2.startReplaceGroup(-1198013603);
                                    strStringResource2 = StringResources_androidKt.stringResource(R.string.device_dirs_source_preset, composer2, i2);
                                    composer.endReplaceGroup();
                                } else if (Intrinsics.areEqual(source, "mika")) {
                                    composer2.startReplaceGroup(-1198011013);
                                    strStringResource2 = StringResources_androidKt.stringResource(R.string.device_dirs_source_mika, composer2, i2);
                                    composer.endReplaceGroup();
                                } else {
                                    composer2.startReplaceGroup(-1198008549);
                                    strStringResource2 = StringResources_androidKt.stringResource(R.string.device_dirs_source_user, composer2, i2);
                                    composer.endReplaceGroup();
                                }
                                String name = deviceDirectory.getName();
                                String str2 = deviceDirectory.getPath() + StringUtils.LF + deviceDirectory.getDescription() + StringUtils.LF + strStringResource + " · " + strStringResource2;
                                boolean z2 = i3 == 0 && z;
                                composer2.startReplaceGroup(-1633490746);
                                boolean zChanged2 = composer2.changed(deviceDirectory);
                                Object objRememberedValue2 = composer.rememberedValue();
                                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$3$1$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return DeviceDirectoriesScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$4$lambda$3$lambda$2(deviceDirectory, mutableState4);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue2);
                                }
                                composer.endReplaceGroup();
                                MutableState<Boolean> mutableState7 = mutableState6;
                                MutableState<Boolean> mutableState8 = mutableState5;
                                DeviceDirectoryStore deviceDirectoryStore3 = deviceDirectoryStore2;
                                MutableState<DeviceDirectory> mutableState9 = mutableState4;
                                MutableState<Map<String, String>> mutableState10 = mutableState3;
                                boolean z3 = z;
                                RowsKt.m9161ListRowkE2Emc(null, name, str2, z2, 0L, null, null, null, 0L, (Function0) objRememberedValue2, null, 0, null, ComposableSingletons$DeviceDirectoriesScreenKt.INSTANCE.m7976getLambda$402113172$app_release(), composer, 6, 3072, 7664);
                                RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.device_dirs_authorize, composer, 0), StringResources_androidKt.stringResource(z3 ? R.string.device_dirs_synced : R.string.device_dirs_not_synced, composer, 0), false, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1019676971, true, new DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$3$1$2$2(deviceDirectory, deviceDirectoryStore3, mutableState8, mutableState7), composer, 54), composer, 6, 3072, 8184);
                                composer.startReplaceGroup(-229098267);
                                if (deviceDirectory.getAllowed()) {
                                    mutableState = mutableState7;
                                    mutableState2 = mutableState8;
                                    deviceDirectoryStore = deviceDirectoryStore3;
                                    RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.device_dirs_recursive, composer, 0), null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1822479921, true, new DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$3$1$2$3(deviceDirectory, deviceDirectoryStore3, mutableState8, mutableState7), composer, 54), composer, 6, 3072, 8188);
                                } else {
                                    mutableState = mutableState7;
                                    mutableState2 = mutableState8;
                                    deviceDirectoryStore = deviceDirectoryStore3;
                                }
                                composer.endReplaceGroup();
                                composer2 = composer;
                                mutableState4 = mutableState9;
                                i3 = i4;
                                mutableState6 = mutableState;
                                mutableState5 = mutableState2;
                                deviceDirectoryStore2 = deviceDirectoryStore;
                                mutableState3 = mutableState10;
                                z = z3;
                            }
                            composer.endReplaceGroup();
                            String strStringResource4 = StringResources_androidKt.stringResource(R.string.device_dirs_add, composer, 0);
                            boolean z4 = DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$11(this.$directories$delegate).isEmpty() && this.$synced;
                            composer.startReplaceGroup(5004770);
                            final MutableState<Boolean> mutableState11 = this.$adding$delegate;
                            Object objRememberedValue3 = composer.rememberedValue();
                            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$3$1$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return DeviceDirectoriesScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$6$lambda$5(mutableState11);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue3);
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(null, strStringResource4, null, z4, 0L, null, null, null, 0L, (Function0) objRememberedValue3, null, 0, null, ComposableSingletons$DeviceDirectoriesScreenKt.INSTANCE.getLambda$1505680602$app_release(), composer, 805306374, 3072, 7668);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    public final void invoke(ColumnScope PageScaffold, Composer composer2, int i4) {
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i4 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(87234318, i4, -1, "com.wangzan101.mika.files.ui.DeviceDirectoriesScreen.<anonymous> (DeviceDirectoriesScreen.kt:61)");
                        }
                        GrantedFoldersSectionKt.GrantedFoldersSection(composer2, 0);
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.device_dirs_explanation, composer2, 0), null, 0L, composer2, 0, 6);
                        composer2.startReplaceGroup(-2067162693);
                        if (DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$2(mutableState4)) {
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.device_dirs_write_failed, composer2, 0), null, 0L, composer2, 0, 6);
                        }
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(-2067159881);
                        if (DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$5(mutableState5)) {
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.device_dirs_invalid, composer2, 0) + StringUtils.SPACE + StringResources_androidKt.stringResource(R.string.device_dirs_edit_path, composer2, 0), null, 0L, composer2, 0, 6);
                        }
                        composer2.endReplaceGroup();
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1649398629, true, new AnonymousClass1(z, mutableIntState, stateCollectAsState, mutableState8, mutableState6, store, mutableState4, mutableState5, mutableState2), composer2, 54), composer2, 48, 1);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (DeviceDirectoriesScreen$lambda$19(mutableState2) || DeviceDirectoriesScreen$lambda$16(mutableState6) != null) {
                    deviceDirectoryDeviceDirectoriesScreen$lambda$16 = DeviceDirectoriesScreen$lambda$16(mutableState6);
                    boolean zDeviceDirectoriesScreen$lambda$19 = DeviceDirectoriesScreen$lambda$19(mutableState2);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChanged2 = composerStartRestartGroup.changed(zDeviceDirectoriesScreen$lambda$19) | composerStartRestartGroup.changed(deviceDirectoryDeviceDirectoriesScreen$lambda$16);
                    Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                        if (deviceDirectoryDeviceDirectoriesScreen$lambda$16 != null) {
                            name = deviceDirectoryDeviceDirectoriesScreen$lambda$16.getName();
                        } else {
                            name = null;
                        }
                        if (name == null) {
                            name = "";
                        }
                        snapshotMutationPolicy = null;
                        objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(name, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
                    } else {
                        objMutableStateOf$default = objRememberedValue13;
                        snapshotMutationPolicy = null;
                    }
                    MutableState mutableState9 = (MutableState) objMutableStateOf$default;
                    composerStartRestartGroup.endReplaceGroup();
                    boolean zDeviceDirectoriesScreen$lambda$110 = DeviceDirectoriesScreen$lambda$19(mutableState2);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChanged3 = composerStartRestartGroup.changed(zDeviceDirectoriesScreen$lambda$110) | composerStartRestartGroup.changed(deviceDirectoryDeviceDirectoriesScreen$lambda$16);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged3 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        if (deviceDirectoryDeviceDirectoriesScreen$lambda$16 != null) {
                            path = deviceDirectoryDeviceDirectoriesScreen$lambda$16.getPath();
                        } else {
                            path = snapshotMutationPolicy;
                        }
                        if (path == null) {
                            path = "";
                        }
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(path, snapshotMutationPolicy, 2, snapshotMutationPolicy);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    MutableState mutableState10 = (MutableState) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    boolean zDeviceDirectoriesScreen$lambda$111 = DeviceDirectoriesScreen$lambda$19(mutableState2);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChanged4 = composerStartRestartGroup.changed(zDeviceDirectoriesScreen$lambda$111) | composerStartRestartGroup.changed(deviceDirectoryDeviceDirectoriesScreen$lambda$16);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged4 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        if (deviceDirectoryDeviceDirectoriesScreen$lambda$16 != null) {
                            description = deviceDirectoryDeviceDirectoriesScreen$lambda$16.getDescription();
                        } else {
                            description = snapshotMutationPolicy;
                        }
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(description != null ? description : "", snapshotMutationPolicy, 2, snapshotMutationPolicy);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    MutableState mutableState11 = (MutableState) objRememberedValue2;
                    composerStartRestartGroup.endReplaceGroup();
                    boolean zDeviceDirectoriesScreen$lambda$112 = DeviceDirectoriesScreen$lambda$19(mutableState2);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChanged5 = composerStartRestartGroup.changed(zDeviceDirectoriesScreen$lambda$112) | composerStartRestartGroup.changed(deviceDirectoryDeviceDirectoriesScreen$lambda$16);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (zChanged5 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, snapshotMutationPolicy, 2, snapshotMutationPolicy);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    MutableState mutableState12 = (MutableState) objRememberedValue3;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    deviceDirectoriesScreenKt$DeviceDirectoriesScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (deviceDirectoriesScreenKt$DeviceDirectoriesScreen$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        mutableState3 = mutableState2;
                        deviceDirectoriesScreenKt$DeviceDirectoriesScreen$4$1RememberedValue = new DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$4$1(mutableState3, mutableState6);
                        composerStartRestartGroup.updateRememberedValue(deviceDirectoriesScreenKt$DeviceDirectoriesScreen$4$1RememberedValue);
                    } else {
                        mutableState3 = mutableState2;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    final MutableState mutableState13 = mutableState3;
                    DialogKt.MikaDialog((Function0) ((KFunction) deviceDirectoriesScreenKt$DeviceDirectoriesScreen$4$1RememberedValue), null, ComposableSingletons$DeviceDirectoriesScreenKt.INSTANCE.getLambda$181533873$app_release(), ComposableLambdaKt.rememberComposableLambda(435923280, true, new AnonymousClass5(mutableState9, mutableState10, mutableState11, deviceDirectoryDeviceDirectoriesScreen$lambda$16, store, mutableState4, mutableState12, mutableState3, mutableState6), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(690312687, true, new AnonymousClass6(store, mutableState10, mutableState9, mutableState11, deviceDirectoryDeviceDirectoriesScreen$lambda$16, mutableState4, mutableState5, mutableState12, mutableState13, mutableState6), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(944702094, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt.DeviceDirectoriesScreen.7
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i4) {
                            if ((i4 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(944702094, i4, -1, "com.wangzan101.mika.files.ui.DeviceDirectoriesScreen.<anonymous> (DeviceDirectoriesScreen.kt:123)");
                            }
                            composer2.startReplaceGroup(-1633490746);
                            MutableState<Boolean> mutableState14 = mutableState13;
                            MutableState<DeviceDirectory> mutableState15 = mutableState6;
                            DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$7$1$1 deviceDirectoriesScreenKt$DeviceDirectoriesScreen$7$1$1RememberedValue = composer2.rememberedValue();
                            if (deviceDirectoriesScreenKt$DeviceDirectoriesScreen$7$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                deviceDirectoriesScreenKt$DeviceDirectoriesScreen$7$1$1RememberedValue = new DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$7$1$1(mutableState14, mutableState15);
                                composer2.updateRememberedValue(deviceDirectoriesScreenKt$DeviceDirectoriesScreen$7$1$1RememberedValue);
                            }
                            composer2.endReplaceGroup();
                            ButtonKt.TextButton((Function0) ((KFunction) deviceDirectoriesScreenKt$DeviceDirectoriesScreen$7$1$1RememberedValue), null, false, null, null, null, null, null, null, ComposableSingletons$DeviceDirectoriesScreenKt.INSTANCE.m7971getLambda$1004562127$app_release(), composer2, 805306374, 510);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            deviceDirectoriesScreenKt$DeviceDirectoriesScreen$1$1RememberedValue = new DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$1$1(lValueOf, hub, null);
            composerStartRestartGroup.updateRememberedValue(deviceDirectoriesScreenKt$DeviceDirectoriesScreen$1$1RememberedValue);
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(objArr, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) deviceDirectoriesScreenKt$DeviceDirectoriesScreen$1$1RememberedValue, composerStartRestartGroup, 0);
            Object[] objArr3 = {hub, DeviceDirectoriesScreen$lambda$14(stateCollectAsState3), DeviceDirectoriesScreen$lambda$11(stateCollectAsState), DeviceDirectoriesScreen$lambda$13(stateCollectAsState2)};
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            zChanged = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(hub);
            deviceDirectoriesScreenKt$DeviceDirectoriesScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                deviceDirectoriesScreenKt$DeviceDirectoriesScreen$2$1RememberedValue = new DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$2$1(stateCollectAsState, hub, mutableState8, null);
                composerStartRestartGroup.updateRememberedValue(deviceDirectoriesScreenKt$DeviceDirectoriesScreen$2$1RememberedValue);
            } else {
                deviceDirectoriesScreenKt$DeviceDirectoriesScreen$2$1RememberedValue = new DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$2$1(stateCollectAsState, hub, mutableState8, null);
                composerStartRestartGroup.updateRememberedValue(deviceDirectoriesScreenKt$DeviceDirectoriesScreen$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(objArr3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) deviceDirectoriesScreenKt$DeviceDirectoriesScreen$2$1RememberedValue, composerStartRestartGroup, 0);
            mutableState2 = mutableState;
            PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.device_dirs_title, composerStartRestartGroup, 0), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(87234318, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt.DeviceDirectoriesScreen.3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$3$1, reason: invalid class name */
                /* JADX INFO: compiled from: DeviceDirectoriesScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $adding$delegate;
                    final /* synthetic */ MutableState<Boolean> $authorizationInvalid$delegate;
                    final /* synthetic */ State<List<DeviceDirectory>> $directories$delegate;
                    final /* synthetic */ MutableState<DeviceDirectory> $editing$delegate;
                    final /* synthetic */ MutableState<Map<String, String>> $statuses$delegate;
                    final /* synthetic */ DeviceDirectoryStore $store;
                    final /* synthetic */ MutableIntState $syncAttempt$delegate;
                    final /* synthetic */ boolean $synced;
                    final /* synthetic */ MutableState<Boolean> $writeError$delegate;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(boolean z, MutableIntState mutableIntState, State<? extends List<DeviceDirectory>> state, MutableState<Map<String, String>> mutableState, MutableState<DeviceDirectory> mutableState2, DeviceDirectoryStore deviceDirectoryStore, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5) {
                        this.$synced = z;
                        this.$syncAttempt$delegate = mutableIntState;
                        this.$directories$delegate = state;
                        this.$statuses$delegate = mutableState;
                        this.$editing$delegate = mutableState2;
                        this.$store = deviceDirectoryStore;
                        this.$writeError$delegate = mutableState3;
                        this.$authorizationInvalid$delegate = mutableState4;
                        this.$adding$delegate = mutableState5;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MutableIntState mutableIntState) {
                        DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$9(mutableIntState, DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$8(mutableIntState) + 1);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$3$lambda$2(DeviceDirectory deviceDirectory, MutableState mutableState) {
                        DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$17(mutableState, deviceDirectory);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$6$lambda$5(MutableState mutableState) {
                        DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$20(mutableState, true);
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:50:0x0155  */
                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        int i2;
                        String strStringResource;
                        String strStringResource2;
                        MutableState<Boolean> mutableState;
                        MutableState<Boolean> mutableState2;
                        DeviceDirectoryStore deviceDirectoryStore;
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1649398629, i, -1, "com.wangzan101.mika.files.ui.DeviceDirectoriesScreen.<anonymous>.<anonymous> (DeviceDirectoriesScreen.kt:66)");
                        }
                        composer.startReplaceGroup(-229149662);
                        if (!this.$synced) {
                            String strStringResource3 = StringResources_androidKt.stringResource(R.string.device_dirs_retry_sync, composer, 0);
                            composer.startReplaceGroup(5004770);
                            boolean zChanged = composer.changed(this.$syncAttempt$delegate);
                            final MutableIntState mutableIntState = this.$syncAttempt$delegate;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$3$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return DeviceDirectoriesScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$1$lambda$0(mutableIntState);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(null, strStringResource3, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableSingletons$DeviceDirectoriesScreenKt.INSTANCE.m7972getLambda$1167467979$app_release(), composer, 3078, 3072, 7668);
                        }
                        composer.endReplaceGroup();
                        Composer composer2 = composer;
                        composer2.startReplaceGroup(-229142893);
                        List listDeviceDirectoriesScreen$lambda$11 = DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$11(this.$directories$delegate);
                        boolean z = this.$synced;
                        MutableState<Map<String, String>> mutableState3 = this.$statuses$delegate;
                        final MutableState mutableState4 = this.$editing$delegate;
                        DeviceDirectoryStore deviceDirectoryStore2 = this.$store;
                        MutableState<Boolean> mutableState5 = this.$writeError$delegate;
                        MutableState<Boolean> mutableState6 = this.$authorizationInvalid$delegate;
                        int i3 = 0;
                        for (Object obj : listDeviceDirectoriesScreen$lambda$11) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            final DeviceDirectory deviceDirectory = (DeviceDirectory) obj;
                            if (deviceDirectory.getAllowed()) {
                                i2 = 0;
                                composer2.startReplaceGroup(1515853972);
                                String str = (String) DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$22(mutableState3).get(deviceDirectory.getPath());
                                if (str == null) {
                                    composer2.startReplaceGroup(-1198018409);
                                    strStringResource = StringResources_androidKt.stringResource(R.string.device_dirs_unknown, composer2, 0);
                                    composer.endReplaceGroup();
                                } else {
                                    int iHashCode = str.hashCode();
                                    if (iHashCode != -1335395429) {
                                        if (iHashCode != 3548) {
                                            if (iHashCode == 1615526678 && str.equals("not_found")) {
                                                composer2.startReplaceGroup(-1198023177);
                                                strStringResource = StringResources_androidKt.stringResource(R.string.device_dirs_missing, composer2, 0);
                                                composer.endReplaceGroup();
                                            } else {
                                                composer2.startReplaceGroup(-1198018409);
                                                strStringResource = StringResources_androidKt.stringResource(R.string.device_dirs_unknown, composer2, 0);
                                                composer.endReplaceGroup();
                                            }
                                        } else if (str.equals("ok")) {
                                            composer2.startReplaceGroup(-1198025799);
                                            strStringResource = StringResources_androidKt.stringResource(R.string.device_dirs_available, composer2, 0);
                                            composer.endReplaceGroup();
                                        } else {
                                            composer2.startReplaceGroup(-1198018409);
                                            strStringResource = StringResources_androidKt.stringResource(R.string.device_dirs_unknown, composer2, 0);
                                            composer.endReplaceGroup();
                                        }
                                    } else if (str.equals("denied")) {
                                        composer2.startReplaceGroup(-1198020714);
                                        strStringResource = StringResources_androidKt.stringResource(R.string.device_dirs_denied, composer2, 0);
                                        composer.endReplaceGroup();
                                    } else {
                                        composer2.startReplaceGroup(-1198018409);
                                        strStringResource = StringResources_androidKt.stringResource(R.string.device_dirs_unknown, composer2, 0);
                                        composer.endReplaceGroup();
                                    }
                                }
                            } else {
                                composer2.startReplaceGroup(-1198029602);
                                i2 = 0;
                                strStringResource = StringResources_androidKt.stringResource(R.string.device_dirs_not_authorized, composer2, 0);
                            }
                            composer.endReplaceGroup();
                            String source = deviceDirectory.getSource();
                            if (Intrinsics.areEqual(source, "preset")) {
                                composer2.startReplaceGroup(-1198013603);
                                strStringResource2 = StringResources_androidKt.stringResource(R.string.device_dirs_source_preset, composer2, i2);
                                composer.endReplaceGroup();
                            } else if (Intrinsics.areEqual(source, "mika")) {
                                composer2.startReplaceGroup(-1198011013);
                                strStringResource2 = StringResources_androidKt.stringResource(R.string.device_dirs_source_mika, composer2, i2);
                                composer.endReplaceGroup();
                            } else {
                                composer2.startReplaceGroup(-1198008549);
                                strStringResource2 = StringResources_androidKt.stringResource(R.string.device_dirs_source_user, composer2, i2);
                                composer.endReplaceGroup();
                            }
                            String name = deviceDirectory.getName();
                            String str2 = deviceDirectory.getPath() + StringUtils.LF + deviceDirectory.getDescription() + StringUtils.LF + strStringResource + " · " + strStringResource2;
                            boolean z2 = i3 == 0 && z;
                            composer2.startReplaceGroup(-1633490746);
                            boolean zChanged2 = composer2.changed(deviceDirectory);
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$3$1$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return DeviceDirectoriesScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$4$lambda$3$lambda$2(deviceDirectory, mutableState4);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue2);
                            }
                            composer.endReplaceGroup();
                            MutableState<Boolean> mutableState7 = mutableState6;
                            MutableState<Boolean> mutableState8 = mutableState5;
                            DeviceDirectoryStore deviceDirectoryStore3 = deviceDirectoryStore2;
                            MutableState<DeviceDirectory> mutableState9 = mutableState4;
                            MutableState<Map<String, String>> mutableState10 = mutableState3;
                            boolean z3 = z;
                            RowsKt.m9161ListRowkE2Emc(null, name, str2, z2, 0L, null, null, null, 0L, (Function0) objRememberedValue2, null, 0, null, ComposableSingletons$DeviceDirectoriesScreenKt.INSTANCE.m7976getLambda$402113172$app_release(), composer, 6, 3072, 7664);
                            RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.device_dirs_authorize, composer, 0), StringResources_androidKt.stringResource(z3 ? R.string.device_dirs_synced : R.string.device_dirs_not_synced, composer, 0), false, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1019676971, true, new DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$3$1$2$2(deviceDirectory, deviceDirectoryStore3, mutableState8, mutableState7), composer, 54), composer, 6, 3072, 8184);
                            composer.startReplaceGroup(-229098267);
                            if (deviceDirectory.getAllowed()) {
                                mutableState = mutableState7;
                                mutableState2 = mutableState8;
                                deviceDirectoryStore = deviceDirectoryStore3;
                                RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.device_dirs_recursive, composer, 0), null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1822479921, true, new DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$3$1$2$3(deviceDirectory, deviceDirectoryStore3, mutableState8, mutableState7), composer, 54), composer, 6, 3072, 8188);
                            } else {
                                mutableState = mutableState7;
                                mutableState2 = mutableState8;
                                deviceDirectoryStore = deviceDirectoryStore3;
                            }
                            composer.endReplaceGroup();
                            composer2 = composer;
                            mutableState4 = mutableState9;
                            i3 = i4;
                            mutableState6 = mutableState;
                            mutableState5 = mutableState2;
                            deviceDirectoryStore2 = deviceDirectoryStore;
                            mutableState3 = mutableState10;
                            z = z3;
                        }
                        composer.endReplaceGroup();
                        String strStringResource4 = StringResources_androidKt.stringResource(R.string.device_dirs_add, composer, 0);
                        boolean z4 = DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$11(this.$directories$delegate).isEmpty() && this.$synced;
                        composer.startReplaceGroup(5004770);
                        final MutableState mutableState11 = this.$adding$delegate;
                        Object objRememberedValue3 = composer.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$3$1$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return DeviceDirectoriesScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$6$lambda$5(mutableState11);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue3);
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(null, strStringResource4, null, z4, 0L, null, null, null, 0L, (Function0) objRememberedValue3, null, 0, null, ComposableSingletons$DeviceDirectoriesScreenKt.INSTANCE.getLambda$1505680602$app_release(), composer, 805306374, 3072, 7668);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                public final void invoke(ColumnScope PageScaffold, Composer composer2, int i4) {
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i4 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(87234318, i4, -1, "com.wangzan101.mika.files.ui.DeviceDirectoriesScreen.<anonymous> (DeviceDirectoriesScreen.kt:61)");
                    }
                    GrantedFoldersSectionKt.GrantedFoldersSection(composer2, 0);
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.device_dirs_explanation, composer2, 0), null, 0L, composer2, 0, 6);
                    composer2.startReplaceGroup(-2067162693);
                    if (DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$2(mutableState4)) {
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.device_dirs_write_failed, composer2, 0), null, 0L, composer2, 0, 6);
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-2067159881);
                    if (DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$5(mutableState5)) {
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.device_dirs_invalid, composer2, 0) + StringUtils.SPACE + StringResources_androidKt.stringResource(R.string.device_dirs_edit_path, composer2, 0), null, 0L, composer2, 0, 6);
                    }
                    composer2.endReplaceGroup();
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1649398629, true, new AnonymousClass1(z, mutableIntState, stateCollectAsState, mutableState8, mutableState6, store, mutableState4, mutableState5, mutableState2), composer2, 54), composer2, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (DeviceDirectoriesScreen$lambda$19(mutableState2)) {
                deviceDirectoryDeviceDirectoriesScreen$lambda$16 = DeviceDirectoriesScreen$lambda$16(mutableState6);
                boolean zDeviceDirectoriesScreen$lambda$113 = DeviceDirectoriesScreen$lambda$19(mutableState2);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged2 = composerStartRestartGroup.changed(zDeviceDirectoriesScreen$lambda$113) | composerStartRestartGroup.changed(deviceDirectoryDeviceDirectoriesScreen$lambda$16);
                Object objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    if (deviceDirectoryDeviceDirectoriesScreen$lambda$16 != null) {
                        name = deviceDirectoryDeviceDirectoriesScreen$lambda$16.getName();
                    } else {
                        name = null;
                    }
                    if (name == null) {
                        name = "";
                    }
                    snapshotMutationPolicy = null;
                    objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(name, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
                } else {
                    if (deviceDirectoryDeviceDirectoriesScreen$lambda$16 != null) {
                        name = deviceDirectoryDeviceDirectoriesScreen$lambda$16.getName();
                    } else {
                        name = null;
                    }
                    if (name == null) {
                        name = "";
                    }
                    snapshotMutationPolicy = null;
                    objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(name, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
                }
                MutableState mutableState14 = (MutableState) objMutableStateOf$default;
                composerStartRestartGroup.endReplaceGroup();
                boolean zDeviceDirectoriesScreen$lambda$114 = DeviceDirectoriesScreen$lambda$19(mutableState2);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged3 = composerStartRestartGroup.changed(zDeviceDirectoriesScreen$lambda$114) | composerStartRestartGroup.changed(deviceDirectoryDeviceDirectoriesScreen$lambda$16);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged3) {
                    if (deviceDirectoryDeviceDirectoriesScreen$lambda$16 != null) {
                        path = deviceDirectoryDeviceDirectoriesScreen$lambda$16.getPath();
                    } else {
                        path = snapshotMutationPolicy;
                    }
                    if (path == null) {
                        path = "";
                    }
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(path, snapshotMutationPolicy, 2, snapshotMutationPolicy);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    if (deviceDirectoryDeviceDirectoriesScreen$lambda$16 != null) {
                        path = deviceDirectoryDeviceDirectoriesScreen$lambda$16.getPath();
                    } else {
                        path = snapshotMutationPolicy;
                    }
                    if (path == null) {
                        path = "";
                    }
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(path, snapshotMutationPolicy, 2, snapshotMutationPolicy);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                MutableState mutableState15 = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                boolean zDeviceDirectoriesScreen$lambda$115 = DeviceDirectoriesScreen$lambda$19(mutableState2);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged4 = composerStartRestartGroup.changed(zDeviceDirectoriesScreen$lambda$115) | composerStartRestartGroup.changed(deviceDirectoryDeviceDirectoriesScreen$lambda$16);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged4) {
                    if (deviceDirectoryDeviceDirectoriesScreen$lambda$16 != null) {
                        description = deviceDirectoryDeviceDirectoriesScreen$lambda$16.getDescription();
                    } else {
                        description = snapshotMutationPolicy;
                    }
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(description != null ? description : "", snapshotMutationPolicy, 2, snapshotMutationPolicy);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    if (deviceDirectoryDeviceDirectoriesScreen$lambda$16 != null) {
                        description = deviceDirectoryDeviceDirectoriesScreen$lambda$16.getDescription();
                    } else {
                        description = snapshotMutationPolicy;
                    }
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(description != null ? description : "", snapshotMutationPolicy, 2, snapshotMutationPolicy);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                MutableState mutableState16 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                boolean zDeviceDirectoriesScreen$lambda$116 = DeviceDirectoriesScreen$lambda$19(mutableState2);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged5 = composerStartRestartGroup.changed(zDeviceDirectoriesScreen$lambda$116) | composerStartRestartGroup.changed(deviceDirectoryDeviceDirectoriesScreen$lambda$16);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChanged5) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, snapshotMutationPolicy, 2, snapshotMutationPolicy);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, snapshotMutationPolicy, 2, snapshotMutationPolicy);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                MutableState mutableState17 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                deviceDirectoriesScreenKt$DeviceDirectoriesScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (deviceDirectoriesScreenKt$DeviceDirectoriesScreen$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    mutableState3 = mutableState2;
                    deviceDirectoriesScreenKt$DeviceDirectoriesScreen$4$1RememberedValue = new DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$4$1(mutableState3, mutableState6);
                    composerStartRestartGroup.updateRememberedValue(deviceDirectoriesScreenKt$DeviceDirectoriesScreen$4$1RememberedValue);
                } else {
                    mutableState3 = mutableState2;
                }
                composerStartRestartGroup.endReplaceGroup();
                final MutableState<Boolean> mutableState18 = mutableState3;
                DialogKt.MikaDialog((Function0) ((KFunction) deviceDirectoriesScreenKt$DeviceDirectoriesScreen$4$1RememberedValue), null, ComposableSingletons$DeviceDirectoriesScreenKt.INSTANCE.getLambda$181533873$app_release(), ComposableLambdaKt.rememberComposableLambda(435923280, true, new AnonymousClass5(mutableState14, mutableState15, mutableState16, deviceDirectoryDeviceDirectoriesScreen$lambda$16, store, mutableState4, mutableState17, mutableState3, mutableState6), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(690312687, true, new AnonymousClass6(store, mutableState15, mutableState14, mutableState16, deviceDirectoryDeviceDirectoriesScreen$lambda$16, mutableState4, mutableState5, mutableState17, mutableState18, mutableState6), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(944702094, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt.DeviceDirectoriesScreen.7
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        if ((i4 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(944702094, i4, -1, "com.wangzan101.mika.files.ui.DeviceDirectoriesScreen.<anonymous> (DeviceDirectoriesScreen.kt:123)");
                        }
                        composer2.startReplaceGroup(-1633490746);
                        MutableState<Boolean> mutableState19 = mutableState18;
                        MutableState<DeviceDirectory> mutableState110 = mutableState6;
                        DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$7$1$1 deviceDirectoriesScreenKt$DeviceDirectoriesScreen$7$1$1RememberedValue = composer2.rememberedValue();
                        if (deviceDirectoriesScreenKt$DeviceDirectoriesScreen$7$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            deviceDirectoriesScreenKt$DeviceDirectoriesScreen$7$1$1RememberedValue = new DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$7$1$1(mutableState19, mutableState110);
                            composer2.updateRememberedValue(deviceDirectoriesScreenKt$DeviceDirectoriesScreen$7$1$1RememberedValue);
                        }
                        composer2.endReplaceGroup();
                        ButtonKt.TextButton((Function0) ((KFunction) deviceDirectoriesScreenKt$DeviceDirectoriesScreen$7$1$1RememberedValue), null, false, null, null, null, null, null, null, ComposableSingletons$DeviceDirectoriesScreenKt.INSTANCE.m7971getLambda$1004562127$app_release(), composer2, 805306374, 510);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
            } else {
                deviceDirectoryDeviceDirectoriesScreen$lambda$16 = DeviceDirectoriesScreen$lambda$16(mutableState6);
                boolean zDeviceDirectoriesScreen$lambda$117 = DeviceDirectoriesScreen$lambda$19(mutableState2);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged2 = composerStartRestartGroup.changed(zDeviceDirectoriesScreen$lambda$117) | composerStartRestartGroup.changed(deviceDirectoryDeviceDirectoriesScreen$lambda$16);
                Object objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    if (deviceDirectoryDeviceDirectoriesScreen$lambda$16 != null) {
                        name = deviceDirectoryDeviceDirectoriesScreen$lambda$16.getName();
                    } else {
                        name = null;
                    }
                    if (name == null) {
                        name = "";
                    }
                    snapshotMutationPolicy = null;
                    objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(name, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
                } else {
                    if (deviceDirectoryDeviceDirectoriesScreen$lambda$16 != null) {
                        name = deviceDirectoryDeviceDirectoriesScreen$lambda$16.getName();
                    } else {
                        name = null;
                    }
                    if (name == null) {
                        name = "";
                    }
                    snapshotMutationPolicy = null;
                    objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(name, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
                }
                MutableState mutableState19 = (MutableState) objMutableStateOf$default;
                composerStartRestartGroup.endReplaceGroup();
                boolean zDeviceDirectoriesScreen$lambda$118 = DeviceDirectoriesScreen$lambda$19(mutableState2);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged3 = composerStartRestartGroup.changed(zDeviceDirectoriesScreen$lambda$118) | composerStartRestartGroup.changed(deviceDirectoryDeviceDirectoriesScreen$lambda$16);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged3) {
                    if (deviceDirectoryDeviceDirectoriesScreen$lambda$16 != null) {
                        path = deviceDirectoryDeviceDirectoriesScreen$lambda$16.getPath();
                    } else {
                        path = snapshotMutationPolicy;
                    }
                    if (path == null) {
                        path = "";
                    }
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(path, snapshotMutationPolicy, 2, snapshotMutationPolicy);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    if (deviceDirectoryDeviceDirectoriesScreen$lambda$16 != null) {
                        path = deviceDirectoryDeviceDirectoriesScreen$lambda$16.getPath();
                    } else {
                        path = snapshotMutationPolicy;
                    }
                    if (path == null) {
                        path = "";
                    }
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(path, snapshotMutationPolicy, 2, snapshotMutationPolicy);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                MutableState mutableState110 = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                boolean zDeviceDirectoriesScreen$lambda$119 = DeviceDirectoriesScreen$lambda$19(mutableState2);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged4 = composerStartRestartGroup.changed(zDeviceDirectoriesScreen$lambda$119) | composerStartRestartGroup.changed(deviceDirectoryDeviceDirectoriesScreen$lambda$16);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged4) {
                    if (deviceDirectoryDeviceDirectoriesScreen$lambda$16 != null) {
                        description = deviceDirectoryDeviceDirectoriesScreen$lambda$16.getDescription();
                    } else {
                        description = snapshotMutationPolicy;
                    }
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(description != null ? description : "", snapshotMutationPolicy, 2, snapshotMutationPolicy);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    if (deviceDirectoryDeviceDirectoriesScreen$lambda$16 != null) {
                        description = deviceDirectoryDeviceDirectoriesScreen$lambda$16.getDescription();
                    } else {
                        description = snapshotMutationPolicy;
                    }
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(description != null ? description : "", snapshotMutationPolicy, 2, snapshotMutationPolicy);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                MutableState mutableState111 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                boolean zDeviceDirectoriesScreen$lambda$1110 = DeviceDirectoriesScreen$lambda$19(mutableState2);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged5 = composerStartRestartGroup.changed(zDeviceDirectoriesScreen$lambda$1110) | composerStartRestartGroup.changed(deviceDirectoryDeviceDirectoriesScreen$lambda$16);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChanged5) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, snapshotMutationPolicy, 2, snapshotMutationPolicy);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, snapshotMutationPolicy, 2, snapshotMutationPolicy);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                MutableState mutableState112 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                deviceDirectoriesScreenKt$DeviceDirectoriesScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (deviceDirectoriesScreenKt$DeviceDirectoriesScreen$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    mutableState3 = mutableState2;
                    deviceDirectoriesScreenKt$DeviceDirectoriesScreen$4$1RememberedValue = new DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$4$1(mutableState3, mutableState6);
                    composerStartRestartGroup.updateRememberedValue(deviceDirectoriesScreenKt$DeviceDirectoriesScreen$4$1RememberedValue);
                } else {
                    mutableState3 = mutableState2;
                }
                composerStartRestartGroup.endReplaceGroup();
                final MutableState<Boolean> mutableState113 = mutableState3;
                DialogKt.MikaDialog((Function0) ((KFunction) deviceDirectoriesScreenKt$DeviceDirectoriesScreen$4$1RememberedValue), null, ComposableSingletons$DeviceDirectoriesScreenKt.INSTANCE.getLambda$181533873$app_release(), ComposableLambdaKt.rememberComposableLambda(435923280, true, new AnonymousClass5(mutableState19, mutableState110, mutableState111, deviceDirectoryDeviceDirectoriesScreen$lambda$16, store, mutableState4, mutableState112, mutableState3, mutableState6), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(690312687, true, new AnonymousClass6(store, mutableState110, mutableState19, mutableState111, deviceDirectoryDeviceDirectoriesScreen$lambda$16, mutableState4, mutableState5, mutableState112, mutableState113, mutableState6), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(944702094, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt.DeviceDirectoriesScreen.7
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        if ((i4 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(944702094, i4, -1, "com.wangzan101.mika.files.ui.DeviceDirectoriesScreen.<anonymous> (DeviceDirectoriesScreen.kt:123)");
                        }
                        composer2.startReplaceGroup(-1633490746);
                        MutableState<Boolean> mutableState114 = mutableState113;
                        MutableState<DeviceDirectory> mutableState115 = mutableState6;
                        DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$7$1$1 deviceDirectoriesScreenKt$DeviceDirectoriesScreen$7$1$1RememberedValue = composer2.rememberedValue();
                        if (deviceDirectoriesScreenKt$DeviceDirectoriesScreen$7$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            deviceDirectoriesScreenKt$DeviceDirectoriesScreen$7$1$1RememberedValue = new DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$7$1$1(mutableState114, mutableState115);
                            composer2.updateRememberedValue(deviceDirectoriesScreenKt$DeviceDirectoriesScreen$7$1$1RememberedValue);
                        }
                        composer2.endReplaceGroup();
                        ButtonKt.TextButton((Function0) ((KFunction) deviceDirectoriesScreenKt$DeviceDirectoriesScreen$7$1$1RememberedValue), null, false, null, null, null, null, null, null, ComposableSingletons$DeviceDirectoriesScreenKt.INSTANCE.m7971getLambda$1004562127$app_release(), composer2, 805306374, 510);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$39(store, hub, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DeviceDirectoriesScreen$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceDirectoriesScreen$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DeviceDirectoriesScreen$lambda$5(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceDirectoriesScreen$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int DeviceDirectoriesScreen$lambda$8(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceDirectoriesScreen$updateAuthorization(DeviceDirectoryStore deviceDirectoryStore, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, DeviceDirectory deviceDirectory, boolean z, boolean z2) {
        try {
            deviceDirectoryStore.setAuthorization(deviceDirectory.getPath(), z, z2);
            DeviceDirectoriesScreen$lambda$3(mutableState, false);
            DeviceDirectoriesScreen$lambda$6(mutableState2, false);
        } catch (IllegalArgumentException unused) {
            DeviceDirectoriesScreen$lambda$6(mutableState2, true);
        } catch (IllegalStateException unused2) {
            DeviceDirectoriesScreen$lambda$3(mutableState, true);
        }
    }

    private static final DeviceDirectory DeviceDirectoriesScreen$lambda$16(MutableState<DeviceDirectory> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean DeviceDirectoriesScreen$lambda$19(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceDirectoriesScreen$lambda$20(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, String> DeviceDirectoriesScreen$lambda$22(MutableState<Map<String, String>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DeviceDirectoriesScreen$lambda$27(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DeviceDirectoriesScreen$lambda$30(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DeviceDirectoriesScreen$lambda$33(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DeviceDirectoriesScreen$lambda$36(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceDirectoriesScreen$lambda$37(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$5, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceDirectoriesScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $adding$delegate;
        final /* synthetic */ MutableState<String> $description$delegate;
        final /* synthetic */ MutableState<DeviceDirectory> $editing$delegate;
        final /* synthetic */ MutableState<Boolean> $error$delegate;
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ DeviceDirectory $original;
        final /* synthetic */ MutableState<String> $path$delegate;
        final /* synthetic */ DeviceDirectoryStore $store;
        final /* synthetic */ MutableState<Boolean> $writeError$delegate;

        AnonymousClass5(MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, DeviceDirectory deviceDirectory, DeviceDirectoryStore deviceDirectoryStore, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5, MutableState<Boolean> mutableState6, MutableState<DeviceDirectory> mutableState7) {
            this.$name$delegate = mutableState;
            this.$path$delegate = mutableState2;
            this.$description$delegate = mutableState3;
            this.$original = deviceDirectory;
            this.$store = deviceDirectoryStore;
            this.$writeError$delegate = mutableState4;
            this.$error$delegate = mutableState5;
            this.$adding$delegate = mutableState6;
            this.$editing$delegate = mutableState7;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$1$lambda$0(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$28(mutableState, StringsKt.take(it, 100));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$3$lambda$2(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$31(mutableState, StringsKt.take(it, 1024));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$5$lambda$4(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$34(mutableState, StringsKt.take(it, 1000));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7$lambda$6(DeviceDirectoryStore deviceDirectoryStore, DeviceDirectory deviceDirectory, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
            try {
                deviceDirectoryStore.remove(deviceDirectory.getPath());
                DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$3(mutableState, false);
                DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$close(mutableState2, mutableState3);
            } catch (IllegalStateException unused) {
                DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$3(mutableState, true);
            }
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(435923280, i, -1, "com.wangzan101.mika.files.ui.DeviceDirectoriesScreen.<anonymous> (DeviceDirectoriesScreen.kt:106)");
            }
            final MutableState<String> mutableState = this.$name$delegate;
            final MutableState<String> mutableState2 = this.$path$delegate;
            final MutableState<String> mutableState3 = this.$description$delegate;
            final DeviceDirectory deviceDirectory = this.$original;
            final DeviceDirectoryStore deviceDirectoryStore = this.$store;
            final MutableState<Boolean> mutableState4 = this.$writeError$delegate;
            MutableState<Boolean> mutableState5 = this.$error$delegate;
            final MutableState<Boolean> mutableState6 = this.$adding$delegate;
            final MutableState<DeviceDirectory> mutableState7 = this.$editing$delegate;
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
            String strDeviceDirectoriesScreen$lambda$27 = DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$27(mutableState);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(mutableState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceDirectoriesScreenKt.AnonymousClass5.invoke$lambda$8$lambda$1$lambda$0(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strDeviceDirectoriesScreen$lambda$27, (Function1<? super String, Unit>) objRememberedValue, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$DeviceDirectoriesScreenKt.INSTANCE.getLambda$1327531344$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, composer, 1573248, 0, 1048504);
            String strDeviceDirectoriesScreen$lambda$30 = DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$30(mutableState2);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            composer.startReplaceGroup(5004770);
            boolean zChanged2 = composer.changed(mutableState2);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$5$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceDirectoriesScreenKt.AnonymousClass5.invoke$lambda$8$lambda$3$lambda$2(mutableState2, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strDeviceDirectoriesScreen$lambda$30, (Function1<? super String, Unit>) objRememberedValue2, modifierFillMaxWidth$default2, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$DeviceDirectoriesScreenKt.INSTANCE.m7977getLambda$457444167$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, composer, 1573248, 0, 1048504);
            String strDeviceDirectoriesScreen$lambda$33 = DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$33(mutableState3);
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            composer.startReplaceGroup(5004770);
            boolean zChanged3 = composer.changed(mutableState3);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$5$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceDirectoriesScreenKt.AnonymousClass5.invoke$lambda$8$lambda$5$lambda$4(mutableState3, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strDeviceDirectoriesScreen$lambda$33, (Function1<? super String, Unit>) objRememberedValue3, modifierFillMaxWidth$default3, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$DeviceDirectoriesScreenKt.INSTANCE.m7975getLambda$1425405096$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, composer, 1573248, 0, 1048504);
            composer.startReplaceGroup(-1161914057);
            if (DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$36(mutableState5)) {
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.device_dirs_invalid, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(-1161911551);
            if (DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$2(mutableState4)) {
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.device_dirs_write_failed, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(-1161908529);
            if (deviceDirectory != null) {
                composer.startReplaceGroup(-1224400529);
                boolean zChangedInstance = composer.changedInstance(deviceDirectoryStore) | composer.changed(deviceDirectory) | composer.changed(mutableState4);
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    Object obj = new Function0() { // from class: com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$5$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DeviceDirectoriesScreenKt.AnonymousClass5.invoke$lambda$8$lambda$7$lambda$6(deviceDirectoryStore, deviceDirectory, mutableState4, mutableState6, mutableState7);
                        }
                    };
                    composer.updateRememberedValue(obj);
                    objRememberedValue4 = obj;
                }
                composer.endReplaceGroup();
                ButtonKt.TextButton((Function0) objRememberedValue4, null, false, null, null, null, null, null, null, ComposableSingletons$DeviceDirectoriesScreenKt.INSTANCE.m7974getLambda$1352659894$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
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
    public static final void DeviceDirectoriesScreen$close(MutableState<Boolean> mutableState, MutableState<DeviceDirectory> mutableState2) {
        DeviceDirectoriesScreen$lambda$20(mutableState, false);
        mutableState2.setValue(null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$6, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceDirectoriesScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $adding$delegate;
        final /* synthetic */ MutableState<Boolean> $authorizationInvalid$delegate;
        final /* synthetic */ MutableState<String> $description$delegate;
        final /* synthetic */ MutableState<DeviceDirectory> $editing$delegate;
        final /* synthetic */ MutableState<Boolean> $error$delegate;
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ DeviceDirectory $original;
        final /* synthetic */ MutableState<String> $path$delegate;
        final /* synthetic */ DeviceDirectoryStore $store;
        final /* synthetic */ MutableState<Boolean> $writeError$delegate;

        AnonymousClass6(DeviceDirectoryStore deviceDirectoryStore, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, DeviceDirectory deviceDirectory, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5, MutableState<Boolean> mutableState6, MutableState<Boolean> mutableState7, MutableState<DeviceDirectory> mutableState8) {
            this.$store = deviceDirectoryStore;
            this.$path$delegate = mutableState;
            this.$name$delegate = mutableState2;
            this.$description$delegate = mutableState3;
            this.$original = deviceDirectory;
            this.$writeError$delegate = mutableState4;
            this.$authorizationInvalid$delegate = mutableState5;
            this.$error$delegate = mutableState6;
            this.$adding$delegate = mutableState7;
            this.$editing$delegate = mutableState8;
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
                ComposerKt.traceEventStart(690312687, i, -1, "com.wangzan101.mika.files.ui.DeviceDirectoriesScreen.<anonymous> (DeviceDirectoriesScreen.kt:118)");
            }
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer.changedInstance(this.$store) | composer.changed(this.$path$delegate) | composer.changed(this.$name$delegate) | composer.changed(this.$description$delegate) | composer.changed(this.$original) | composer.changed(this.$writeError$delegate) | composer.changed(this.$authorizationInvalid$delegate) | composer.changed(this.$error$delegate);
            final DeviceDirectoryStore deviceDirectoryStore = this.$store;
            final DeviceDirectory deviceDirectory = this.$original;
            final MutableState<String> mutableState = this.$path$delegate;
            final MutableState<String> mutableState2 = this.$name$delegate;
            final MutableState<String> mutableState3 = this.$description$delegate;
            final MutableState<Boolean> mutableState4 = this.$writeError$delegate;
            final MutableState<Boolean> mutableState5 = this.$authorizationInvalid$delegate;
            final MutableState<Boolean> mutableState6 = this.$adding$delegate;
            final MutableState<DeviceDirectory> mutableState7 = this.$editing$delegate;
            final MutableState<Boolean> mutableState8 = this.$error$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$6$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceDirectoriesScreenKt.AnonymousClass6.invoke$lambda$1$lambda$0(deviceDirectoryStore, deviceDirectory, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$DeviceDirectoriesScreenKt.INSTANCE.m7973getLambda$1258951534$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(DeviceDirectoryStore deviceDirectoryStore, DeviceDirectory deviceDirectory, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, MutableState mutableState8) {
            try {
                deviceDirectoryStore.save(new DeviceDirectory(DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$30(mutableState), DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$27(mutableState2), DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$33(mutableState3), "user", false, false, 48, null), deviceDirectory != null ? deviceDirectory.getPath() : null);
                DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$3(mutableState4, false);
                DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$6(mutableState5, false);
                DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$close(mutableState6, mutableState7);
            } catch (IllegalArgumentException unused) {
                DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$37(mutableState8, true);
            } catch (IllegalStateException unused2) {
                DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$37(mutableState8, false);
                DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$3(mutableState4, true);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceDirectoriesScreen$lambda$9(MutableIntState mutableIntState, int i) {
        mutableIntState.setIntValue(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<DeviceDirectory> DeviceDirectoriesScreen$lambda$11(State<? extends List<DeviceDirectory>> state) {
        return state.getValue();
    }

    private static final Long DeviceDirectoriesScreen$lambda$13(State<Long> state) {
        return state.getValue();
    }

    private static final IMikaShell DeviceDirectoriesScreen$lambda$14(State<? extends IMikaShell> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceDirectoriesScreen$lambda$17(MutableState<DeviceDirectory> mutableState, DeviceDirectory deviceDirectory) {
        mutableState.setValue(deviceDirectory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceDirectoriesScreen$lambda$28(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceDirectoriesScreen$lambda$31(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceDirectoriesScreen$lambda$34(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}
