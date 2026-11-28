package com.wangzan101.mika.plugin.ui;

import android.content.Context;
import android.net.Uri;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.BackHandlerKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.plugin.PluginDisclosure;
import com.wangzan101.mika.plugin.PluginDisclosureKt;
import com.wangzan101.mika.plugin.PluginInstallException;
import com.wangzan101.mika.plugin.PluginInstaller;
import com.wangzan101.mika.plugin.PluginManifest;
import com.wangzan101.mika.plugin.PluginRecord;
import com.wangzan101.mika.plugin.PluginRegistry;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: PluginsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a9\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u000b\u001a\u0015\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010\u0010¨\u0006\u0011²\u0006\u0010\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u0013X\u008a\u0084\u0002²\u0006\f\u0010\u0014\u001a\u0004\u0018\u00010\rX\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\f\u0010\u0017\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002²\u0006\f\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\u0016X\u008a\u008e\u0002"}, d2 = {"PluginsScreen", "", "registry", "Lcom/wangzan101/mika/plugin/PluginRegistry;", "onBack", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/plugin/PluginRegistry;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PluginDetail", "record", "Lcom/wangzan101/mika/plugin/PluginRecord;", "onRemoved", "(Lcom/wangzan101/mika/plugin/PluginRecord;Lcom/wangzan101/mika/plugin/PluginRegistry;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "installErrorText", "", "e", "", "(Ljava/lang/Throwable;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "app_release", "plugins", "", "selectedId", "installing", "", "failure", "pendingDisclosure", "Lcom/wangzan101/mika/plugin/PluginDisclosure;", "confirmUninstall", "viewingRules"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PluginsScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PluginDetail$lambda$45(PluginRecord pluginRecord, PluginRegistry pluginRegistry, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        PluginDetail(pluginRecord, pluginRegistry, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PluginsScreen$lambda$31(PluginRegistry pluginRegistry, Function0 function0, int i, Composer composer, int i2) {
        PluginsScreen(pluginRegistry, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PluginsScreen(final PluginRegistry registry, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        int i3;
        State state;
        final MutableState mutableState;
        PluginRecord pluginRecord;
        Composer composer2;
        boolean z;
        Object next;
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(1934990794);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(registry) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        int i4 = i2;
        if ((i4 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1934990794, i4, -1, "com.wangzan101.mika.plugin.ui.PluginsScreen (PluginsScreen.kt:47)");
            }
            State stateCollectAsState = SnapshotStateKt.collectAsState(registry.getPlugins(), null, composerStartRestartGroup, 0, 1);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                File filesDir = context.getFilesDir();
                Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
                objRememberedValue2 = new PluginInstaller(filesDir, null, 0L, null, 14, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final PluginInstaller pluginInstaller = (PluginInstaller) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            Object[] objArr = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PluginsScreenKt.PluginsScreen$lambda$3$lambda$2();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                i3 = 2;
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                i3 = 2;
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i3, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i3, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            final MutableState mutableState5 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            ActivityResultContracts.OpenDocument openDocument = new ActivityResultContracts.OpenDocument();
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(pluginInstaller) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(registry);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                state = stateCollectAsState;
                mutableState = mutableState4;
                objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PluginsScreenKt.PluginsScreen$lambda$16$lambda$15(coroutineScope, mutableState3, pluginInstaller, context, registry, mutableState5, mutableState, (Uri) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            } else {
                state = stateCollectAsState;
                mutableState = mutableState4;
            }
            composerStartRestartGroup.endReplaceGroup();
            final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument, (Function1) objRememberedValue7, composerStartRestartGroup, 0);
            String strPluginsScreen$lambda$4 = PluginsScreen$lambda$4(mutableState2);
            if (strPluginsScreen$lambda$4 != null) {
                Iterator<T> it = PluginsScreen$lambda$0(state).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((PluginRecord) next).getId(), strPluginsScreen$lambda$4));
                pluginRecord = (PluginRecord) next;
            } else {
                pluginRecord = null;
            }
            if (pluginRecord != null) {
                composerStartRestartGroup.startReplaceGroup(-1738945428);
                composerStartRestartGroup.startReplaceGroup(5004770);
                boolean zChanged = composerStartRestartGroup.changed(mutableState2);
                Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PluginsScreenKt.PluginsScreen$lambda$20$lambda$19(mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                composerStartRestartGroup.endReplaceGroup();
                BackHandlerKt.BackHandler(false, (Function0) objRememberedValue8, composerStartRestartGroup, 0, 1);
                composerStartRestartGroup.startReplaceGroup(5004770);
                boolean zChanged2 = composerStartRestartGroup.changed(mutableState2);
                Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (zChanged2 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PluginsScreenKt.PluginsScreen$lambda$22$lambda$21(mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                Function0 function0 = (Function0) objRememberedValue9;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(5004770);
                boolean zChanged3 = composerStartRestartGroup.changed(mutableState2);
                Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (zChanged3 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PluginsScreenKt.PluginsScreen$lambda$24$lambda$23(mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                composerStartRestartGroup.endReplaceGroup();
                PluginDetail(pluginRecord, registry, function0, (Function0) objRememberedValue10, composerStartRestartGroup, (i4 << 3) & 112);
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                z = true;
            } else {
                composerStartRestartGroup.startReplaceGroup(-1738666769);
                final State state2 = state;
                composer2 = composerStartRestartGroup;
                z = true;
                PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.plugins_title, composerStartRestartGroup, 0), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(1109846261, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt.PluginsScreen.4

                    /* JADX INFO: renamed from: com.wangzan101.mika.plugin.ui.PluginsScreenKt$PluginsScreen$4$1, reason: invalid class name */
                    /* JADX INFO: compiled from: PluginsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ MutableState<Boolean> $installing$delegate;
                        final /* synthetic */ ManagedActivityResultLauncher<String[], Uri> $launcher;

                        AnonymousClass1(ManagedActivityResultLauncher<String[], Uri> managedActivityResultLauncher, MutableState<Boolean> mutableState) {
                            this.$launcher = managedActivityResultLauncher;
                            this.$installing$delegate = mutableState;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            int i2;
                            Function0 function0;
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1717653384, i, -1, "com.wangzan101.mika.plugin.ui.PluginsScreen.<anonymous>.<anonymous> (PluginsScreen.kt:86)");
                            }
                            ImageVector plus = MikaIcons.INSTANCE.getPlus();
                            if (PluginsScreenKt.PluginsScreen$lambda$7(this.$installing$delegate)) {
                                composer.startReplaceGroup(1397463571);
                                i2 = R.string.plugins_installing;
                            } else {
                                composer.startReplaceGroup(1397465136);
                                i2 = R.string.plugins_install;
                            }
                            String strStringResource = StringResources_androidKt.stringResource(i2, composer, 0);
                            composer.endReplaceGroup();
                            composer.startReplaceGroup(1397468563);
                            if (PluginsScreenKt.PluginsScreen$lambda$7(this.$installing$delegate)) {
                                function0 = null;
                            } else {
                                composer.startReplaceGroup(5004770);
                                boolean zChangedInstance = composer.changedInstance(this.$launcher);
                                final ManagedActivityResultLauncher<String[], Uri> managedActivityResultLauncher = this.$launcher;
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt$PluginsScreen$4$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PluginsScreenKt.C15654.AnonymousClass1.invoke$lambda$1$lambda$0(managedActivityResultLauncher);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                function0 = (Function0) objRememberedValue;
                            }
                            composer.endReplaceGroup();
                            final MutableState<Boolean> mutableState = this.$installing$delegate;
                            RowsKt.m9161ListRowkE2Emc(plus, strStringResource, null, true, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-788614487, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt.PluginsScreen.4.1.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-788614487, i3, -1, "com.wangzan101.mika.plugin.ui.PluginsScreen.<anonymous>.<anonymous>.<anonymous> (PluginsScreen.kt:91)");
                                    }
                                    if (!PluginsScreenKt.PluginsScreen$lambda$7(mutableState)) {
                                        RowsKt.RowChevron(composer2, 0);
                                    }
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
                        public static final Unit invoke$lambda$1$lambda$0(ManagedActivityResultLauncher managedActivityResultLauncher) {
                            managedActivityResultLauncher.launch(new String[]{"application/zip"});
                            return Unit.INSTANCE;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                        invoke(columnScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope PageScaffold, Composer composer3, int i5) {
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i5 & 17) == 16 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1109846261, i5, -1, "com.wangzan101.mika.plugin.ui.PluginsScreen.<anonymous> (PluginsScreen.kt:85)");
                        }
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1717653384, true, new AnonymousClass1(managedActivityResultLauncherRememberLauncherForActivityResult, mutableState3), composer3, 54), composer3, 48, 1);
                        if (PluginsScreenKt.PluginsScreen$lambda$0(state2).isEmpty()) {
                            composer3.startReplaceGroup(772173413);
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.plugins_empty, composer3, 0) + "\n\n" + StringResources_androidKt.stringResource(R.string.plugins_empty_sub, composer3, 0), null, 0L, composer3, 0, 6);
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(772334737);
                            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.plugins_title, composer3, 0), null, composer3, 0, 2);
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-2138392788, true, new AnonymousClass2(state2, mutableState2), composer3, 54), composer3, 48, 1);
                            composer3.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.plugin.ui.PluginsScreenKt$PluginsScreen$4$2, reason: invalid class name */
                    /* JADX INFO: compiled from: PluginsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ State<List<PluginRecord>> $plugins$delegate;
                        final /* synthetic */ MutableState<String> $selectedId$delegate;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass2(State<? extends List<PluginRecord>> state, MutableState<String> mutableState) {
                            this.$plugins$delegate = state;
                            this.$selectedId$delegate = mutableState;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1$lambda$0(PluginRecord pluginRecord, MutableState mutableState) {
                            PluginsScreenKt.PluginsScreen$lambda$5(mutableState, pluginRecord.getId());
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
                                ComposerKt.traceEventStart(-2138392788, i, -1, "com.wangzan101.mika.plugin.ui.PluginsScreen.<anonymous>.<anonymous> (PluginsScreen.kt:98)");
                            }
                            List listPluginsScreen$lambda$0 = PluginsScreenKt.PluginsScreen$lambda$0(this.$plugins$delegate);
                            final MutableState<String> mutableState = this.$selectedId$delegate;
                            int i2 = 0;
                            int i3 = 0;
                            for (Object obj : listPluginsScreen$lambda$0) {
                                int i4 = i3 + 1;
                                if (i3 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                final PluginRecord pluginRecord = (PluginRecord) obj;
                                ImageVector spark = MikaIcons.INSTANCE.getSpark();
                                String name = pluginRecord.getName();
                                String str = StringResources_androidKt.stringResource(R.string.plugins_version, new Object[]{pluginRecord.getVersion()}, composer, i2) + " · " + UiTextKt.trPlural(R.plurals.plugins_skill_count, pluginRecord.getSkillNames().size(), new Object[i2]);
                                int i5 = i3 == 0 ? 1 : i2;
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged = composer.changed(mutableState) | composer.changedInstance(pluginRecord);
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt$PluginsScreen$4$2$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PluginsScreenKt.C15654.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(pluginRecord, mutableState);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                RowsKt.m9161ListRowkE2Emc(spark, name, str, i5, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1451509894, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt$PluginsScreen$4$2$1$2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i6) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i6 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1451509894, i6, -1, "com.wangzan101.mika.plugin.ui.PluginsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PluginsScreen.kt:107)");
                                        }
                                        ControlsKt.MikaSwitch(pluginRecord.getEnabled(), null, null, false, composer2, 48, 12);
                                        RowsKt.RowChevron(composer2, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 6, 3072, 7664);
                                i3 = i4;
                                mutableState = mutableState;
                                i2 = i2;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }
                }, composerStartRestartGroup, 54), composer2, (i4 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                composer2.endReplaceGroup();
            }
            final Throwable thPluginsScreen$lambda$10 = PluginsScreen$lambda$10(mutableState);
            composer2.startReplaceGroup(-194586644);
            if (thPluginsScreen$lambda$10 != null) {
                composer2.startReplaceGroup(5004770);
                Object objRememberedValue11 = composer2.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PluginsScreenKt.PluginsScreen$lambda$27$lambda$26$lambda$25(mutableState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue11);
                }
                composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0((Function0) objRememberedValue11, ComposableLambdaKt.rememberComposableLambda(2040975261, z, new PluginsScreenKt$PluginsScreen$5$2(mutableState), composer2, 54), null, null, null, ComposableSingletons$PluginsScreenKt.INSTANCE.m8177getLambda$1890998247$app_release(), ComposableLambdaKt.rememberComposableLambda(1420975672, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt$PluginsScreen$5$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i5) {
                        if ((i5 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1420975672, i5, -1, "com.wangzan101.mika.plugin.ui.PluginsScreen.<anonymous>.<anonymous> (PluginsScreen.kt:120)");
                        }
                        TextKt.m2375Text4IGK_g(PluginsScreenKt.installErrorText(thPluginsScreen$lambda$10, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer2, 1769526, 0, 16284);
                Unit unit = Unit.INSTANCE;
            }
            composer2.endReplaceGroup();
            PluginDisclosure pluginDisclosurePluginsScreen$lambda$13 = PluginsScreen$lambda$13(mutableState5);
            if (pluginDisclosurePluginsScreen$lambda$13 != null) {
                String strStringResource = StringResources_androidKt.stringResource(R.string.plugins_disclosure_prompt, composer2, 0);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.plugins_disclosure_reads, composer2, 0);
                composer2.startReplaceGroup(5004770);
                Object objRememberedValue12 = composer2.rememberedValue();
                if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PluginsScreenKt.PluginsScreen$lambda$30$lambda$29$lambda$28(mutableState5);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue12);
                }
                composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0((Function0) objRememberedValue12, ComposableLambdaKt.rememberComposableLambda(-152877510, z, new PluginsScreenKt$PluginsScreen$6$2(mutableState5), composer2, 54), null, null, null, ComposableSingletons$PluginsScreenKt.INSTANCE.getLambda$1652963646$app_release(), ComposableLambdaKt.rememberComposableLambda(-43059713, z, new PluginsScreenKt$PluginsScreen$6$3(pluginDisclosurePluginsScreen$lambda$13, strStringResource, strStringResource2), composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer2, 1769526, 0, 16284);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
            i = i;
            onBack = onBack;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PluginsScreenKt.PluginsScreen$lambda$31(registry, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState PluginsScreen$lambda$3$lambda$2() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    private static final String PluginsScreen$lambda$4(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PluginsScreen$lambda$7(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PluginsScreen$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final Throwable PluginsScreen$lambda$10(MutableState<Throwable> mutableState) {
        return mutableState.getValue();
    }

    private static final PluginDisclosure PluginsScreen$lambda$13(MutableState<PluginDisclosure> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PluginsScreen$lambda$16$lambda$15(CoroutineScope coroutineScope, MutableState mutableState, PluginInstaller pluginInstaller, Context context, PluginRegistry pluginRegistry, MutableState mutableState2, MutableState mutableState3, Uri uri) {
        if (uri == null) {
            return Unit.INSTANCE;
        }
        PluginsScreen$lambda$8(mutableState, true);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PluginsScreenKt$PluginsScreen$launcher$1$1$1(pluginInstaller, uri, context, pluginRegistry, mutableState2, mutableState3, mutableState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PluginsScreen$lambda$20$lambda$19(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PluginsScreen$lambda$22$lambda$21(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PluginsScreen$lambda$24$lambda$23(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PluginsScreen$lambda$27$lambda$26$lambda$25(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PluginsScreen$lambda$30$lambda$29$lambda$28(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v13 */
    private static final void PluginDetail(final PluginRecord pluginRecord, final PluginRegistry pluginRegistry, final Function0<Unit> function0, final Function0<Unit> function1, Composer composer, final int i) {
        int i2;
        Charset charset;
        int i3;
        ?? r3;
        Composer composer2;
        final MutableState mutableState;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1220202666);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(pluginRecord) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(pluginRegistry) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        int i4 = i2;
        if ((i4 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1220202666, i4, -1, "com.wangzan101.mika.plugin.ui.PluginDetail (PluginsScreen.kt:144)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            String id = pluginRecord.getId();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(id);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = pluginRegistry.manifest(pluginRecord.getId());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            PluginManifest pluginManifest = (PluginManifest) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            final boolean z = (pluginManifest != null ? pluginManifest.getPromptTransform() : null) != null;
            PageKt.PageScaffold(pluginRecord.getName(), function0, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1695146339, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt.PluginDetail.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                    invoke(columnScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.plugin.ui.PluginsScreenKt$PluginDetail$1$3, reason: invalid class name */
                /* JADX INFO: compiled from: PluginsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ PluginRecord $record;
                    final /* synthetic */ PluginRegistry $registry;
                    final /* synthetic */ CoroutineScope $scope;
                    final /* synthetic */ MutableState<Boolean> $viewingRules$delegate;

                    AnonymousClass3(CoroutineScope coroutineScope, PluginRegistry pluginRegistry, PluginRecord pluginRecord, MutableState<Boolean> mutableState) {
                        this.$scope = coroutineScope;
                        this.$registry = pluginRegistry;
                        this.$record = pluginRecord;
                        this.$viewingRules$delegate = mutableState;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                        PluginsScreenKt.PluginDetail$lambda$37(mutableState, true);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1320573387, i, -1, "com.wangzan101.mika.plugin.ui.PluginDetail.<anonymous>.<anonymous> (PluginsScreen.kt:183)");
                        }
                        ImageVector doc = MikaIcons.INSTANCE.getDoc();
                        String strStringResource = StringResources_androidKt.stringResource(R.string.plugins_rules_view, composer, 0);
                        composer.startReplaceGroup(5004770);
                        final MutableState<Boolean> mutableState = this.$viewingRules$delegate;
                        Object objRememberedValue = composer.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt$PluginDetail$1$3$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return PluginsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$1$lambda$0(mutableState);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(doc, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, null, composer, 805309446, 0, 15860);
                        ImageVector wrench = MikaIcons.INSTANCE.getWrench();
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.plugins_rules_restore, composer, 0);
                        composer.startReplaceGroup(-1746271574);
                        boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$registry) | composer.changedInstance(this.$record);
                        final CoroutineScope coroutineScope = this.$scope;
                        final PluginRegistry pluginRegistry = this.$registry;
                        final PluginRecord pluginRecord = this.$record;
                        Object objRememberedValue2 = composer.rememberedValue();
                        if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt$PluginDetail$1$3$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return PluginsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$3$lambda$2(coroutineScope, pluginRegistry, pluginRecord);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(wrench, strStringResource2, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue2, null, 0, null, null, composer, 6, 0, 15868);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(CoroutineScope coroutineScope, PluginRegistry pluginRegistry, PluginRecord pluginRecord) {
                        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getIO(), null, new PluginsScreenKt$PluginDetail$1$3$2$1$1(pluginRegistry, pluginRecord, null), 2, null);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.plugin.ui.PluginsScreenKt$PluginDetail$1$4, reason: invalid class name */
                /* JADX INFO: compiled from: PluginsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $confirmUninstall$delegate;

                    AnonymousClass4(MutableState<Boolean> mutableState) {
                        this.$confirmUninstall$delegate = mutableState;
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
                            ComposerKt.traceEventStart(-2074970456, i, -1, "com.wangzan101.mika.plugin.ui.PluginDetail.<anonymous>.<anonymous> (PluginsScreen.kt:192)");
                        }
                        ImageVector trash = MikaIcons.INSTANCE.getTrash();
                        String strStringResource = StringResources_androidKt.stringResource(R.string.plugins_uninstall, composer, 0);
                        long bad = MikaTheme.INSTANCE.getColors(composer, 6).getBad();
                        composer.startReplaceGroup(5004770);
                        final MutableState<Boolean> mutableState = this.$confirmUninstall$delegate;
                        Object objRememberedValue = composer.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt$PluginDetail$1$4$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return PluginsScreenKt.AnonymousClass1.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(trash, strStringResource, null, true, bad, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, null, composer, 805309446, 0, 15844);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                        PluginsScreenKt.PluginDetail$lambda$34(mutableState, true);
                        return Unit.INSTANCE;
                    }
                }

                public final void invoke(ColumnScope PageScaffold, Composer composer3, int i5) {
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i5 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1695146339, i5, -1, "com.wangzan101.mika.plugin.ui.PluginDetail.<anonymous> (PluginsScreen.kt:151)");
                    }
                    final PluginRecord pluginRecord2 = pluginRecord;
                    final CoroutineScope coroutineScope2 = coroutineScope;
                    final PluginRegistry pluginRegistry2 = pluginRegistry;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-687601680, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt.PluginDetail.1.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                            invoke(columnScope, composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.plugin.ui.PluginsScreenKt$PluginDetail$1$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: PluginsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass2 implements Function3<RowScope, Composer, Integer, Unit> {
                            final /* synthetic */ PluginRecord $record;
                            final /* synthetic */ PluginRegistry $registry;
                            final /* synthetic */ CoroutineScope $scope;

                            AnonymousClass2(PluginRecord pluginRecord, CoroutineScope coroutineScope, PluginRegistry pluginRegistry) {
                                this.$record = pluginRecord;
                                this.$scope = coroutineScope;
                                this.$registry = pluginRegistry;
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
                                    ComposerKt.traceEventStart(-972336966, i, -1, "com.wangzan101.mika.plugin.ui.PluginDetail.<anonymous>.<anonymous>.<anonymous> (PluginsScreen.kt:159)");
                                }
                                boolean enabled = this.$record.getEnabled();
                                composer.startReplaceGroup(-1746271574);
                                boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$registry) | composer.changedInstance(this.$record);
                                final CoroutineScope coroutineScope = this.$scope;
                                final PluginRegistry pluginRegistry = this.$registry;
                                final PluginRecord pluginRecord = this.$record;
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt$PluginDetail$1$1$2$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return PluginsScreenKt.AnonymousClass1.C02121.AnonymousClass2.invoke$lambda$1$lambda$0(coroutineScope, pluginRegistry, pluginRecord, ((Boolean) obj).booleanValue());
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                ControlsKt.MikaSwitch(enabled, (Function1) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "plugin-enabled"), false, composer, 384, 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(CoroutineScope coroutineScope, PluginRegistry pluginRegistry, PluginRecord pluginRecord, boolean z) {
                                BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getIO(), null, new PluginsScreenKt$PluginDetail$1$1$2$1$1$1(pluginRegistry, pluginRecord, z, null), 2, null);
                                return Unit.INSTANCE;
                            }
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer4, int i6) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i6 & 17) == 16 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-687601680, i6, -1, "com.wangzan101.mika.plugin.ui.PluginDetail.<anonymous>.<anonymous> (PluginsScreen.kt:152)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.plugins_version, new Object[]{pluginRecord2.getVersion()}, composer4, 0);
                            String description = pluginRecord2.getDescription();
                            RowsKt.m9161ListRowkE2Emc(null, strStringResource, (description == null || StringsKt.isBlank(description)) ? null : description, true, 0L, null, null, null, 0L, null, null, 0, null, null, composer4, 3078, 0, 16368);
                            RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.plugins_enabled, composer4, 0), null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-972336966, true, new AnonymousClass2(pluginRecord2, coroutineScope2, pluginRegistry2), composer4, 54), composer4, 6, 3072, 8188);
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.plugins_permissions, composer4, 0);
                            composer4.startReplaceGroup(639769966);
                            String strStringResource3 = pluginRecord2.getPermissions().isEmpty() ? StringResources_androidKt.stringResource(R.string.plugins_none, composer4, 0) : CollectionsKt.joinToString$default(pluginRecord2.getPermissions(), null, null, null, 0, null, null, 63, null);
                            composer4.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(null, strStringResource2, strStringResource3, false, 0L, null, null, null, 0L, null, null, 0, null, null, composer4, 6, 0, 16376);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), composer3, 48, 1);
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.plugins_skills, composer3, 0), null, composer3, 0, 2);
                    final PluginRecord pluginRecord3 = pluginRecord;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(76512679, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt.PluginDetail.1.2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                            invoke(columnScope, composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer4, int i6) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i6 & 17) == 16 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(76512679, i6, -1, "com.wangzan101.mika.plugin.ui.PluginDetail.<anonymous>.<anonymous> (PluginsScreen.kt:172)");
                            }
                            boolean z2 = false;
                            if (pluginRecord3.getSkillNames().isEmpty()) {
                                composer4.startReplaceGroup(-1238364268);
                                RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.plugins_no_skills, composer4, 0), null, true, 0L, null, null, null, 0L, null, null, 0, null, null, composer4, 3078, 0, 16372);
                                composer4.endReplaceGroup();
                            } else {
                                composer4.startReplaceGroup(-1238254373);
                                int i7 = 0;
                                for (Object obj : pluginRecord3.getSkillNames()) {
                                    int i8 = i7 + 1;
                                    if (i7 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getDoc(), (String) obj, null, i7 == 0 ? true : z2, 0L, null, null, null, 0L, null, null, 0, null, null, composer4, 6, 0, 16372);
                                    i7 = i8;
                                    z2 = z2;
                                }
                                composer4.endReplaceGroup();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), composer3, 48, 1);
                    composer3.startReplaceGroup(-1242986566);
                    if (z) {
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.plugins_rules, composer3, 0), null, composer3, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1320573387, true, new AnonymousClass3(coroutineScope, pluginRegistry, pluginRecord, mutableState3), composer3, 54), composer3, 48, 1);
                    }
                    composer3.endReplaceGroup();
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-2074970456, true, new AnonymousClass4(mutableState2), composer3, 54), composer3, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i4 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            composerStartRestartGroup.startReplaceGroup(-88607315);
            if (PluginDetail$lambda$33(mutableState2)) {
                composerStartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PluginsScreenKt.PluginDetail$lambda$40$lambda$39(mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                charset = null;
                composer2 = composerStartRestartGroup;
                r3 = 1;
                i3 = 5004770;
                AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0((Function0) objRememberedValue5, ComposableLambdaKt.rememberComposableLambda(-1330399383, true, new AnonymousClass3(coroutineScope, pluginRegistry, pluginRecord, function1, mutableState2), composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-1941668441, true, new AnonymousClass4(mutableState2), composerStartRestartGroup, 54), null, ComposableSingletons$PluginsScreenKt.INSTANCE.getLambda$1742029797$app_release(), ComposableSingletons$PluginsScreenKt.INSTANCE.getLambda$1436395268$app_release(), null, 0L, 0L, 0L, 0L, 0.0f, null, composer2, 1772598, 0, 16276);
            } else {
                charset = null;
                i3 = 5004770;
                r3 = 1;
                composer2 = composerStartRestartGroup;
            }
            composer2.endReplaceGroup();
            if (PluginDetail$lambda$36(mutableState3)) {
                String id2 = pluginRecord.getId();
                composer2.startReplaceGroup(i3);
                boolean zChanged2 = composer2.changed(id2);
                Object objRememberedValue6 = composer2.rememberedValue();
                if (zChanged2 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    File filePluginDir = pluginRegistry.pluginDir(pluginRecord.getId());
                    File file = filePluginDir != null ? new File(filePluginDir, "persona.conf") : charset;
                    objRememberedValue6 = (file == 0 || file.isFile() != r3) ? PluginDisclosureKt.getDEFAULT_PERSONA_CONF() : FilesKt.readText$default(file, charset, r3, charset);
                    composer2.updateRememberedValue(objRememberedValue6);
                }
                final String str = (String) objRememberedValue6;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(i3);
                Object objRememberedValue7 = composer2.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState3;
                    objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PluginsScreenKt.PluginDetail$lambda$44$lambda$43(mutableState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue7);
                } else {
                    mutableState = mutableState3;
                }
                composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0((Function0) objRememberedValue7, ComposableLambdaKt.rememberComposableLambda(-81346592, r3, new AnonymousClass6(mutableState), composer2, 54), null, null, null, ComposableSingletons$PluginsScreenKt.INSTANCE.getLambda$1880563036$app_release(), ComposableLambdaKt.rememberComposableLambda(223556795, r3, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt.PluginDetail.7
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i5) {
                        if ((i5 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(223556795, i5, -1, "com.wangzan101.mika.plugin.ui.PluginDetail.<anonymous> (PluginsScreen.kt:226)");
                        }
                        TextKt.m2375Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer2, 1769526, 0, 16284);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PluginsScreenKt.PluginDetail$lambda$45(pluginRecord, pluginRegistry, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean PluginDetail$lambda$33(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PluginDetail$lambda$34(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean PluginDetail$lambda$36(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PluginDetail$lambda$37(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PluginDetail$lambda$40$lambda$39(MutableState mutableState) {
        PluginDetail$lambda$34(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.plugin.ui.PluginsScreenKt$PluginDetail$3, reason: invalid class name */
    /* JADX INFO: compiled from: PluginsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmUninstall$delegate;
        final /* synthetic */ Function0<Unit> $onRemoved;
        final /* synthetic */ PluginRecord $record;
        final /* synthetic */ PluginRegistry $registry;
        final /* synthetic */ CoroutineScope $scope;

        AnonymousClass3(CoroutineScope coroutineScope, PluginRegistry pluginRegistry, PluginRecord pluginRecord, Function0<Unit> function0, MutableState<Boolean> mutableState) {
            this.$scope = coroutineScope;
            this.$registry = pluginRegistry;
            this.$record = pluginRecord;
            this.$onRemoved = function0;
            this.$confirmUninstall$delegate = mutableState;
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
                ComposerKt.traceEventStart(-1330399383, i, -1, "com.wangzan101.mika.plugin.ui.PluginDetail.<anonymous> (PluginsScreen.kt:207)");
            }
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$registry) | composer.changedInstance(this.$record) | composer.changed(this.$onRemoved);
            final CoroutineScope coroutineScope = this.$scope;
            final MutableState<Boolean> mutableState = this.$confirmUninstall$delegate;
            final Function0<Unit> function0 = this.$onRemoved;
            final PluginRegistry pluginRegistry = this.$registry;
            final PluginRecord pluginRecord = this.$record;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt$PluginDetail$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PluginsScreenKt.AnonymousClass3.invoke$lambda$1$lambda$0(coroutineScope, mutableState, function0, pluginRegistry, pluginRecord);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$PluginsScreenKt.INSTANCE.m8179getLambda$691082612$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CoroutineScope coroutineScope, MutableState mutableState, Function0 function0, PluginRegistry pluginRegistry, PluginRecord pluginRecord) {
            PluginsScreenKt.PluginDetail$lambda$34(mutableState, false);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PluginsScreenKt$PluginDetail$3$1$1$1(function0, pluginRegistry, pluginRecord, null), 3, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.plugin.ui.PluginsScreenKt$PluginDetail$4, reason: invalid class name */
    /* JADX INFO: compiled from: PluginsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmUninstall$delegate;

        AnonymousClass4(MutableState<Boolean> mutableState) {
            this.$confirmUninstall$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            PluginsScreenKt.PluginDetail$lambda$34(mutableState, false);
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
                ComposerKt.traceEventStart(-1941668441, i, -1, "com.wangzan101.mika.plugin.ui.PluginDetail.<anonymous> (PluginsScreen.kt:215)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$confirmUninstall$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt$PluginDetail$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PluginsScreenKt.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$PluginsScreenKt.INSTANCE.m8176getLambda$1302351670$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PluginDetail$lambda$44$lambda$43(MutableState mutableState) {
        PluginDetail$lambda$37(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.plugin.ui.PluginsScreenKt$PluginDetail$6, reason: invalid class name */
    /* JADX INFO: compiled from: PluginsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $viewingRules$delegate;

        AnonymousClass6(MutableState<Boolean> mutableState) {
            this.$viewingRules$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            PluginsScreenKt.PluginDetail$lambda$37(mutableState, false);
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
                ComposerKt.traceEventStart(-81346592, i, -1, "com.wangzan101.mika.plugin.ui.PluginDetail.<anonymous> (PluginsScreen.kt:227)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$viewingRules$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt$PluginDetail$6$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PluginsScreenKt.AnonymousClass6.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$PluginsScreenKt.INSTANCE.getLambda$121747011$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00eb  */
    public static final String installErrorText(Throwable th, Composer composer, int i) {
        String message;
        String strStringResource;
        composer.startReplaceGroup(-1857785411);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1857785411, i, -1, "com.wangzan101.mika.plugin.ui.installErrorText (PluginsScreen.kt:233)");
        }
        PluginInstallException pluginInstallException = th instanceof PluginInstallException ? (PluginInstallException) th : null;
        String code = pluginInstallException != null ? pluginInstallException.getCode() : null;
        if (code != null) {
            switch (code) {
                case "only_skills_supported":
                    composer.startReplaceGroup(1374622132);
                    strStringResource = StringResources_androidKt.stringResource(R.string.plugins_unsupported_in_version, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case "unsafe_path":
                    composer.startReplaceGroup(1374628074);
                    strStringResource = StringResources_androidKt.stringResource(R.string.plugins_error_unsafe, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case "too_large":
                    composer.startReplaceGroup(1374630637);
                    strStringResource = StringResources_androidKt.stringResource(R.string.plugins_error_too_large, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case "missing_manifest":
                    composer.startReplaceGroup(1374633524);
                    strStringResource = StringResources_androidKt.stringResource(R.string.plugins_error_missing_manifest, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case "permissions_unsupported":
                    composer.startReplaceGroup(1374622132);
                    strStringResource = StringResources_androidKt.stringResource(R.string.plugins_unsupported_in_version, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case "invalid_manifest":
                    composer.startReplaceGroup(1374636619);
                    strStringResource = StringResources_androidKt.stringResource(R.string.plugins_error_invalid, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case "app_too_old":
                    composer.startReplaceGroup(1374625419);
                    strStringResource = StringResources_androidKt.stringResource(R.string.plugins_error_too_new, composer, 0);
                    composer.endReplaceGroup();
                    break;
                default:
                    composer.startReplaceGroup(1374638681);
                    int i2 = R.string.plugins_install_failed;
                    message = th.getMessage();
                    if (message != null) {
                        code = message;
                    } else if (code == null) {
                        code = th.getClass().getSimpleName();
                    }
                    strStringResource = StringResources_androidKt.stringResource(i2, new Object[]{code}, composer, 0);
                    composer.endReplaceGroup();
                    break;
            }
        } else {
            composer.startReplaceGroup(1374638681);
            int i3 = R.string.plugins_install_failed;
            message = th.getMessage();
            if (message != null) {
                code = message;
            } else if (code == null) {
                code = th.getClass().getSimpleName();
            }
            strStringResource = StringResources_androidKt.stringResource(i3, new Object[]{code}, composer, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<PluginRecord> PluginsScreen$lambda$0(State<? extends List<PluginRecord>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PluginsScreen$lambda$5(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}
