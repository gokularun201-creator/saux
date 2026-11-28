package com.wangzan101.mika.backup.ui;

import android.content.Context;
import android.net.Uri;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.NotificationCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.backup.BackupEngine;
import com.wangzan101.mika.backup.BackupException;
import com.wangzan101.mika.backup.BackupManifest;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TileTone;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: BackupScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005²\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\f\u0010\b\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002²\u0006\f\u0010\n\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002²\u0006\f\u0010\f\u001a\u0004\u0018\u00010\rX\u008a\u008e\u0002²\u0006\f\u0010\u000e\u001a\u0004\u0018\u00010\rX\u008a\u008e\u0002"}, d2 = {"BackupScreen", "", "onBack", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_release", "busy", "", NotificationCompat.CATEGORY_STATUS, "", "pendingImportUri", "Landroid/net/Uri;", "pendingManifest", "Lcom/wangzan101/mika/backup/BackupManifest;", "importedManifest"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BackupScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupScreen$lambda$25(Function0 function0, int i, Composer composer, int i2) {
        BackupScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void BackupScreen(final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        int i3;
        Composer composer2;
        int i4;
        final MutableState mutableState;
        final MutableState mutableState2;
        final MutableState mutableState3;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(1760607359);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onBack) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1760607359, i2, -1, "com.wangzan101.mika.backup.ui.BackupScreen (BackupScreen.kt:55)");
            }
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
                objRememberedValue2 = BackupEngine.INSTANCE.create(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final BackupEngine backupEngine = (BackupEngine) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState5 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final MutableState mutableState6 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            final MutableState mutableState7 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            final MutableState mutableState8 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            ActivityResultContracts.CreateDocument createDocument = new ActivityResultContracts.CreateDocument("application/zip");
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(backupEngine);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                i3 = -1224400529;
                Function1 function1 = new Function1() { // from class: com.wangzan101.mika.backup.ui.BackupScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BackupScreenKt.BackupScreen$lambda$17$lambda$16(coroutineScope, context, mutableState4, mutableState5, backupEngine, (Uri) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function1);
                objRememberedValue8 = function1;
            } else {
                i3 = -1224400529;
            }
            composerStartRestartGroup.endReplaceGroup();
            final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(createDocument, (Function1) objRememberedValue8, composerStartRestartGroup, 0);
            ActivityResultContracts.OpenDocument openDocument = new ActivityResultContracts.OpenDocument();
            composerStartRestartGroup.startReplaceGroup(i3);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(backupEngine);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new Function1() { // from class: com.wangzan101.mika.backup.ui.BackupScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BackupScreenKt.BackupScreen$lambda$19$lambda$18(coroutineScope, backupEngine, context, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, (Uri) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            composerStartRestartGroup.endReplaceGroup();
            final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult2 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument, (Function1) objRememberedValue9, composerStartRestartGroup, 0);
            PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.backup_title, composerStartRestartGroup, 0), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1461583080, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.backup.ui.BackupScreenKt.BackupScreen.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                    invoke(columnScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.backup.ui.BackupScreenKt$BackupScreen$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: BackupScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C01301 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $busy$delegate;
                    final /* synthetic */ ManagedActivityResultLauncher<String, Uri> $exportLauncher;
                    final /* synthetic */ ManagedActivityResultLauncher<String[], Uri> $importLauncher;

                    C01301(ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher, ManagedActivityResultLauncher<String[], Uri> managedActivityResultLauncher2, MutableState<Boolean> mutableState) {
                        this.$exportLauncher = managedActivityResultLauncher;
                        this.$importLauncher = managedActivityResultLauncher2;
                        this.$busy$delegate = mutableState;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState) {
                        if (!BackupScreenKt.BackupScreen$lambda$2(mutableState)) {
                            managedActivityResultLauncher.launch("mika-backup-0.1.51-" + LocalDate.now() + ".zip");
                        }
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-630647515, i, -1, "com.wangzan101.mika.backup.ui.BackupScreen.<anonymous>.<anonymous> (BackupScreen.kt:159)");
                        }
                        ImageVector download = MikaIcons.INSTANCE.getDownload();
                        String strStringResource = StringResources_androidKt.stringResource(R.string.backup_export, composer, 0);
                        composer.startReplaceGroup(-1633490746);
                        boolean zChangedInstance = composer.changedInstance(this.$exportLauncher);
                        final ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher = this.$exportLauncher;
                        final MutableState<Boolean> mutableState = this.$busy$delegate;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.backup.ui.BackupScreenKt$BackupScreen$1$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BackupScreenKt.AnonymousClass1.C01301.invoke$lambda$1$lambda$0(managedActivityResultLauncher, mutableState);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(download, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableSingletons$BackupScreenKt.INSTANCE.m6701getLambda$321136924$app_release(), composer, 3078, 3072, 7668);
                        ImageVector archive = MikaIcons.INSTANCE.getArchive();
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.backup_import, composer, 0);
                        composer.startReplaceGroup(-1633490746);
                        boolean zChangedInstance2 = composer.changedInstance(this.$importLauncher);
                        final ManagedActivityResultLauncher<String[], Uri> managedActivityResultLauncher2 = this.$importLauncher;
                        final MutableState<Boolean> mutableState2 = this.$busy$delegate;
                        Object objRememberedValue2 = composer.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.backup.ui.BackupScreenKt$BackupScreen$1$1$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BackupScreenKt.AnonymousClass1.C01301.invoke$lambda$3$lambda$2(managedActivityResultLauncher2, mutableState2);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(archive, strStringResource2, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue2, null, 0, null, ComposableSingletons$BackupScreenKt.INSTANCE.getLambda$1858933659$app_release(), composer, 6, 3072, 7676);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState) {
                        if (!BackupScreenKt.BackupScreen$lambda$2(mutableState)) {
                            managedActivityResultLauncher.launch(new String[]{"application/zip"});
                        }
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
                        ComposerKt.traceEventStart(-1461583080, i5, -1, "com.wangzan101.mika.backup.ui.BackupScreen.<anonymous> (BackupScreen.kt:145)");
                    }
                    SurfacesKt.StateCard(MikaIcons.INSTANCE.getShield(), StringResources_androidKt.stringResource(R.string.backup_warning_title, composer3, 0), StringResources_androidKt.stringResource(R.string.backup_warning_body, composer3, 0), TileTone.Warn, null, null, composer3, 3078, 48);
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.backup_included_label, composer3, 0), null, composer3, 0, 2);
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_included_body, composer3, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composer3, 6).getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer3, 0, 1572864, 65530);
                    SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(4)), composer3, 6);
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_excluded_body, composer3, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composer3, 6).getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer3, 0, 1572864, 65530);
                    float f = 12;
                    SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer3, 6);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-630647515, true, new C01301(managedActivityResultLauncherRememberLauncherForActivityResult, managedActivityResultLauncherRememberLauncherForActivityResult2, mutableState4), composer3, 54), composer3, 48, 1);
                    String strBackupScreen$lambda$5 = BackupScreenKt.BackupScreen$lambda$5(mutableState5);
                    composer3.startReplaceGroup(-126994880);
                    if (strBackupScreen$lambda$5 != null) {
                        SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer3, 6);
                        TextKt.m2375Text4IGK_g(strBackupScreen$lambda$5, (Modifier) null, MikaTheme.INSTANCE.getColors(composer3, 6).getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer3, 0, 1572864, 65530);
                        Unit unit = Unit.INSTANCE;
                    }
                    composer3.endReplaceGroup();
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_restart_note, composer3, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), MikaTheme.INSTANCE.getColors(composer3, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer3, 48, 1572864, 65528);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 << 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            composerStartRestartGroup.startReplaceGroup(-273266401);
            if (BackupScreen$lambda$11(mutableState7) != null) {
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    mutableState2 = mutableState6;
                    mutableState3 = mutableState7;
                    objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.backup.ui.BackupScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BackupScreenKt.BackupScreen$lambda$21$lambda$20(mutableState3, mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                } else {
                    mutableState2 = mutableState6;
                    mutableState3 = mutableState7;
                }
                composerStartRestartGroup.endReplaceGroup();
                Function2<Composer, Integer, Unit> lambda$739845179$app_release = ComposableSingletons$BackupScreenKt.INSTANCE.getLambda$739845179$app_release();
                Function2<Composer, Integer, Unit> function2M6702getLambda$406695334$app_release = ComposableSingletons$BackupScreenKt.INSTANCE.m6702getLambda$406695334$app_release();
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(coroutineScope, context, backupEngine, mutableState2, mutableState3, mutableState4, mutableState5, mutableState8);
                i4 = 54;
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1553235847, true, anonymousClass3, composerStartRestartGroup, 54);
                ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1595190936, true, new AnonymousClass4(mutableState3, mutableState2), composerStartRestartGroup, 54);
                composer2 = composerStartRestartGroup;
                DialogKt.MikaDialog((Function0) objRememberedValue10, null, lambda$739845179$app_release, function2M6702getLambda$406695334$app_release, composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda2, null, composer2, 224646, 66);
            } else {
                composer2 = composerStartRestartGroup;
                i4 = 54;
            }
            composer2.endReplaceGroup();
            final BackupManifest backupManifestBackupScreen$lambda$14 = BackupScreen$lambda$14(mutableState8);
            if (backupManifestBackupScreen$lambda$14 != null) {
                composer2.startReplaceGroup(5004770);
                Object objRememberedValue11 = composer2.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState8;
                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.backup.ui.BackupScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BackupScreenKt.BackupScreen$lambda$24$lambda$23$lambda$22(mutableState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue11);
                } else {
                    mutableState = mutableState8;
                }
                composer2.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue11, null, ComposableSingletons$BackupScreenKt.INSTANCE.getLambda$843629478$app_release(), ComposableLambdaKt.rememberComposableLambda(-117995737, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.backup.ui.BackupScreenKt$BackupScreen$5$2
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
                            ComposerKt.traceEventStart(-117995737, i5, -1, "com.wangzan101.mika.backup.ui.BackupScreen.<anonymous>.<anonymous> (BackupScreen.kt:213)");
                        }
                        Context context2 = context;
                        BackupManifest backupManifest = backupManifestBackupScreen$lambda$14;
                        ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion);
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
                        String string = context2.getString(R.string.backup_imported_body, Integer.valueOf(backupManifest.getEntries().size()));
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        TextKt.m2375Text4IGK_g(string, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                        SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(8)), composer3, 6);
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_after_import_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, i4), ComposableLambdaKt.rememberComposableLambda(-1079620952, true, new BackupScreenKt$BackupScreen$5$3(context, mutableState), composer2, i4), ComposableLambdaKt.rememberComposableLambda(-2041246167, true, new BackupScreenKt$BackupScreen$5$4(mutableState), composer2, i4), null, composer2, 224646, 66);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.backup.ui.BackupScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BackupScreenKt.BackupScreen$lambda$25(onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean BackupScreen$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackupScreen$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String BackupScreen$lambda$5(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Uri BackupScreen$lambda$8(MutableState<Uri> mutableState) {
        return mutableState.getValue();
    }

    private static final BackupManifest BackupScreen$lambda$11(MutableState<BackupManifest> mutableState) {
        return mutableState.getValue();
    }

    private static final BackupManifest BackupScreen$lambda$14(MutableState<BackupManifest> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x0092  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object BackupScreen$doImport(Context context, BackupEngine backupEngine, MutableState<BackupManifest> mutableState, MutableState<String> mutableState2, Uri uri, boolean z, Continuation<? super Unit> continuation) {
        BackupScreenKt$BackupScreen$doImport$1 backupScreenKt$BackupScreen$doImport$1;
        Context context2;
        MutableState<String> mutableState3;
        Context context3;
        MutableState<BackupManifest> mutableState4;
        MutableState<String> mutableState5;
        String message;
        if (continuation instanceof BackupScreenKt$BackupScreen$doImport$1) {
            backupScreenKt$BackupScreen$doImport$1 = (BackupScreenKt$BackupScreen$doImport$1) continuation;
            if ((backupScreenKt$BackupScreen$doImport$1.label & Integer.MIN_VALUE) != 0) {
                backupScreenKt$BackupScreen$doImport$1.label -= Integer.MIN_VALUE;
            } else {
                backupScreenKt$BackupScreen$doImport$1 = new BackupScreenKt$BackupScreen$doImport$1(continuation);
            }
        } else {
            backupScreenKt$BackupScreen$doImport$1 = new BackupScreenKt$BackupScreen$doImport$1(continuation);
        }
        Object objWithContext = backupScreenKt$BackupScreen$doImport$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = backupScreenKt$BackupScreen$doImport$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            try {
                CoroutineDispatcher io2 = Dispatchers.getIO();
                BackupScreenKt$BackupScreen$doImport$manifest$1 backupScreenKt$BackupScreen$doImport$manifest$1 = new BackupScreenKt$BackupScreen$doImport$manifest$1(context, uri, backupEngine, z, null);
                context2 = context;
                try {
                    backupScreenKt$BackupScreen$doImport$1.L$0 = context2;
                    backupScreenKt$BackupScreen$doImport$1.L$1 = mutableState;
                    mutableState3 = mutableState2;
                    try {
                        backupScreenKt$BackupScreen$doImport$1.L$2 = mutableState3;
                        backupScreenKt$BackupScreen$doImport$1.label = 1;
                        objWithContext = BuildersKt.withContext(io2, backupScreenKt$BackupScreen$doImport$manifest$1, backupScreenKt$BackupScreen$doImport$1);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        context3 = context2;
                        mutableState4 = mutableState;
                        mutableState5 = mutableState3;
                    } catch (BackupException e) {
                        e = e;
                        message = e.getMessage();
                        if (message == null) {
                            message = context2.getString(R.string.backup_import_failed);
                            Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                        }
                        mutableState3.setValue(message);
                    } catch (Exception unused) {
                        mutableState3.setValue(context2.getString(R.string.backup_import_failed));
                    }
                } catch (BackupException e2) {
                    e = e2;
                    mutableState3 = mutableState2;
                    message = e.getMessage();
                    if (message == null) {
                        message = context2.getString(R.string.backup_import_failed);
                        Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                    }
                    mutableState3.setValue(message);
                    return Unit.INSTANCE;
                } catch (Exception unused2) {
                    mutableState3 = mutableState2;
                    mutableState3.setValue(context2.getString(R.string.backup_import_failed));
                    return Unit.INSTANCE;
                }
            } catch (BackupException e3) {
                e = e3;
                context2 = context;
            } catch (Exception unused3) {
                context2 = context;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState5 = (MutableState) backupScreenKt$BackupScreen$doImport$1.L$2;
            mutableState4 = (MutableState) backupScreenKt$BackupScreen$doImport$1.L$1;
            context3 = (Context) backupScreenKt$BackupScreen$doImport$1.L$0;
            try {
                ResultKt.throwOnFailure(objWithContext);
            } catch (BackupException e4) {
                e = e4;
                context2 = context3;
                mutableState3 = mutableState5;
                message = e.getMessage();
                if (message == null) {
                    message = context2.getString(R.string.backup_import_failed);
                    Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                }
                mutableState3.setValue(message);
            } catch (Exception unused4) {
                context2 = context3;
                mutableState3 = mutableState5;
                mutableState3.setValue(context2.getString(R.string.backup_import_failed));
            }
        }
        mutableState4.setValue((BackupManifest) objWithContext);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackupScreen$runImport(CoroutineScope coroutineScope, MutableState<Boolean> mutableState, MutableState<String> mutableState2, Context context, BackupEngine backupEngine, MutableState<BackupManifest> mutableState3, Uri uri, boolean z) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new BackupScreenKt$BackupScreen$runImport$1(uri, z, mutableState, mutableState2, context, backupEngine, mutableState3, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupScreen$lambda$17$lambda$16(CoroutineScope coroutineScope, Context context, MutableState mutableState, MutableState mutableState2, BackupEngine backupEngine, Uri uri) {
        if (uri != null) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new BackupScreenKt$BackupScreen$exportLauncher$1$1$1(context, mutableState, mutableState2, uri, backupEngine, null), 3, null);
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupScreen$lambda$19$lambda$18(CoroutineScope coroutineScope, BackupEngine backupEngine, Context context, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, Uri uri) {
        if (uri != null) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new BackupScreenKt$BackupScreen$importLauncher$1$1$1(backupEngine, uri, context, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, null), 3, null);
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupScreen$lambda$21$lambda$20(MutableState mutableState, MutableState mutableState2) {
        mutableState.setValue(null);
        mutableState2.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.backup.ui.BackupScreenKt$BackupScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: BackupScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $busy$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ BackupEngine $engine;
        final /* synthetic */ MutableState<BackupManifest> $importedManifest$delegate;
        final /* synthetic */ MutableState<Uri> $pendingImportUri$delegate;
        final /* synthetic */ MutableState<BackupManifest> $pendingManifest$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<String> $status$delegate;

        AnonymousClass3(CoroutineScope coroutineScope, Context context, BackupEngine backupEngine, MutableState<Uri> mutableState, MutableState<BackupManifest> mutableState2, MutableState<Boolean> mutableState3, MutableState<String> mutableState4, MutableState<BackupManifest> mutableState5) {
            this.$scope = coroutineScope;
            this.$context = context;
            this.$engine = backupEngine;
            this.$pendingImportUri$delegate = mutableState;
            this.$pendingManifest$delegate = mutableState2;
            this.$busy$delegate = mutableState3;
            this.$status$delegate = mutableState4;
            this.$importedManifest$delegate = mutableState5;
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
                ComposerKt.traceEventStart(-1553235847, i, -1, "com.wangzan101.mika.backup.ui.BackupScreen.<anonymous> (BackupScreen.kt:192)");
            }
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$context) | composer.changedInstance(this.$engine);
            final MutableState<Uri> mutableState = this.$pendingImportUri$delegate;
            final MutableState<BackupManifest> mutableState2 = this.$pendingManifest$delegate;
            final CoroutineScope coroutineScope = this.$scope;
            final MutableState<Boolean> mutableState3 = this.$busy$delegate;
            final MutableState<String> mutableState4 = this.$status$delegate;
            final Context context = this.$context;
            final BackupEngine backupEngine = this.$engine;
            final MutableState<BackupManifest> mutableState5 = this.$importedManifest$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.backup.ui.BackupScreenKt$BackupScreen$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BackupScreenKt.AnonymousClass3.invoke$lambda$1$lambda$0(mutableState, mutableState2, coroutineScope, mutableState3, mutableState4, context, backupEngine, mutableState5);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$BackupScreenKt.INSTANCE.m6699getLambda$1663380836$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2, CoroutineScope coroutineScope, MutableState mutableState3, MutableState mutableState4, Context context, BackupEngine backupEngine, MutableState mutableState5) {
            Uri uriBackupScreen$lambda$8 = BackupScreenKt.BackupScreen$lambda$8(mutableState);
            BackupScreenKt.BackupScreen$lambda$12(mutableState2, null);
            BackupScreenKt.BackupScreen$lambda$9(mutableState, null);
            if (uriBackupScreen$lambda$8 != null) {
                BackupScreenKt.BackupScreen$runImport(coroutineScope, mutableState3, mutableState4, context, backupEngine, mutableState5, uriBackupScreen$lambda$8, true);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.backup.ui.BackupScreenKt$BackupScreen$4, reason: invalid class name */
    /* JADX INFO: compiled from: BackupScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Uri> $pendingImportUri$delegate;
        final /* synthetic */ MutableState<BackupManifest> $pendingManifest$delegate;

        AnonymousClass4(MutableState<BackupManifest> mutableState, MutableState<Uri> mutableState2) {
            this.$pendingManifest$delegate = mutableState;
            this.$pendingImportUri$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2) {
            BackupScreenKt.BackupScreen$lambda$12(mutableState, null);
            BackupScreenKt.BackupScreen$lambda$9(mutableState2, null);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1595190936, i, -1, "com.wangzan101.mika.backup.ui.BackupScreen.<anonymous> (BackupScreen.kt:200)");
            }
            composer.startReplaceGroup(-1633490746);
            final MutableState<BackupManifest> mutableState = this.$pendingManifest$delegate;
            final MutableState<Uri> mutableState2 = this.$pendingImportUri$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.backup.ui.BackupScreenKt$BackupScreen$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BackupScreenKt.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$BackupScreenKt.INSTANCE.getLambda$1485045947$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackupScreen$lambda$24$lambda$23$lambda$22(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackupScreen$lambda$9(MutableState<Uri> mutableState, Uri uri) {
        mutableState.setValue(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackupScreen$lambda$12(MutableState<BackupManifest> mutableState, BackupManifest backupManifest) {
        mutableState.setValue(backupManifest);
    }
}
