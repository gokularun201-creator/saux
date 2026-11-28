package com.wangzan101.mika.files.ui;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.net.Uri;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.compose.LifecycleEffectKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.sandbox.GrantedFolderFiles;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: GrantedFoldersSection.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0002¨\u0006\u0003²\u0006\u0010\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u0007\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010\t\u001a\u00020\bX\u008a\u008e\u0002"}, d2 = {"GrantedFoldersSection", "", "(Landroidx/compose/runtime/Composer;I)V", "app_release", "grants", "", "Lcom/wangzan101/mika/cap/sandbox/GrantedFolderFiles$Grant;", "busy", "", "error"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GrantedFoldersSectionKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GrantedFoldersSection$lambda$19(int i, Composer composer, int i2) {
        GrantedFoldersSection(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to calculate best type for var: r9v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v0 ??, new type: androidx.compose.runtime.Composer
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
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v0 androidx.compose.runtime.Composer, new type: androidx.compose.runtime.Composer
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
    public static final void GrantedFoldersSection(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-914768752);
        if (i == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-914768752, i, -1, "com.wangzan101.mika.files.ui.GrantedFoldersSection (GrantedFoldersSection.kt:40)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(context);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                objRememberedValue = new GrantedFolderFiles(applicationContext);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final GrantedFolderFiles grantedFolderFiles = (GrantedFolderFiles) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue2 = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue2).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = MutexKt.Mutex$default(false, 1, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final Mutex mutex = (Mutex) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new FolderGrantPicker(false);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            composerStartRestartGroup.endReplaceGroup();
            FolderGrantPicker folderGrantPicker = (FolderGrantPicker) objRememberedValue7;
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(mutex) | composerStartRestartGroup.changedInstance(grantedFolderFiles);
            GrantedFoldersSectionKt$GrantedFoldersSection$readPicker$2$1 grantedFoldersSectionKt$GrantedFoldersSection$readPicker$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || grantedFoldersSectionKt$GrantedFoldersSection$readPicker$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                grantedFoldersSectionKt$GrantedFoldersSection$readPicker$2$1RememberedValue = new GrantedFoldersSectionKt$GrantedFoldersSection$readPicker$2$1(grantedFolderFiles, coroutineScope, mutex, mutableState2, mutableState, mutableState3);
                composerStartRestartGroup.updateRememberedValue(grantedFoldersSectionKt$GrantedFoldersSection$readPicker$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(folderGrantPicker, (Function1) ((KFunction) grantedFoldersSectionKt$GrantedFoldersSection$readPicker$2$1RememberedValue), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new FolderGrantPicker(true);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            composerStartRestartGroup.endReplaceGroup();
            FolderGrantPicker folderGrantPicker2 = (FolderGrantPicker) objRememberedValue8;
            composerStartRestartGroup.startReplaceGroup(r15);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(mutex) | composerStartRestartGroup.changedInstance(grantedFolderFiles);
            GrantedFoldersSectionKt$GrantedFoldersSection$writePicker$2$1 grantedFoldersSectionKt$GrantedFoldersSection$writePicker$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || grantedFoldersSectionKt$GrantedFoldersSection$writePicker$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                grantedFoldersSectionKt$GrantedFoldersSection$writePicker$2$1RememberedValue = new GrantedFoldersSectionKt$GrantedFoldersSection$writePicker$2$1(grantedFolderFiles, coroutineScope, mutex, mutableState2, mutableState, mutableState3);
                composerStartRestartGroup.updateRememberedValue(grantedFoldersSectionKt$GrantedFoldersSection$writePicker$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult2 = ActivityResultRegistryKt.rememberLauncherForActivityResult(folderGrantPicker2, (Function1) ((KFunction) grantedFoldersSectionKt$GrantedFoldersSection$writePicker$2$1RememberedValue), composerStartRestartGroup, 0);
            Lifecycle.Event event = Lifecycle.Event.ON_RESUME;
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(mutex) | composerStartRestartGroup.changedInstance(grantedFolderFiles);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.files.ui.GrantedFoldersSectionKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return GrantedFoldersSectionKt.GrantedFoldersSection$lambda$18$lambda$17(coroutineScope, mutex, mutableState2, grantedFolderFiles, mutableState, mutableState3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            composerStartRestartGroup.endReplaceGroup();
            LifecycleEffectKt.LifecycleEventEffect(event, null, (Function0) objRememberedValue9, composerStartRestartGroup, 6, 2);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(876518365, true, new AnonymousClass2(managedActivityResultLauncherRememberLauncherForActivityResult, managedActivityResultLauncherRememberLauncherForActivityResult2, mutableState, coroutineScope, mutex, grantedFolderFiles, mutableState2, mutableState3), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (GrantedFoldersSection$lambda$9(mutableState3)) {
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.folder_grant_error, composerStartRestartGroup, 0), null, 0L, composerStartRestartGroup, 0, 6);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.files.ui.GrantedFoldersSectionKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GrantedFoldersSectionKt.GrantedFoldersSection$lambda$19(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<GrantedFolderFiles.Grant> GrantedFoldersSection$lambda$3(MutableState<List<GrantedFolderFiles.Grant>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean GrantedFoldersSection$lambda$6(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GrantedFoldersSection$lambda$7(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GrantedFoldersSection$lambda$10(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean GrantedFoldersSection$lambda$9(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    static /* synthetic */ void GrantedFoldersSection$refresh$default(CoroutineScope coroutineScope, Mutex mutex, MutableState mutableState, GrantedFolderFiles grantedFolderFiles, MutableState mutableState2, MutableState mutableState3, Function0 function0, int i, Object obj) {
        if ((i & 64) != 0) {
            function0 = new Function0() { // from class: com.wangzan101.mika.files.ui.GrantedFoldersSectionKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        GrantedFoldersSection$refresh(coroutineScope, mutex, mutableState, grantedFolderFiles, mutableState2, mutableState3, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GrantedFoldersSection$refresh(CoroutineScope coroutineScope, Mutex mutex, MutableState<Boolean> mutableState, GrantedFolderFiles grantedFolderFiles, MutableState<List<GrantedFolderFiles.Grant>> mutableState2, MutableState<Boolean> mutableState3, Function0<Unit> function0) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new GrantedFoldersSectionKt$GrantedFoldersSection$refresh$2(mutex, mutableState, function0, grantedFolderFiles, mutableState2, mutableState3, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GrantedFoldersSection$selected(final GrantedFolderFiles grantedFolderFiles, CoroutineScope coroutineScope, Mutex mutex, MutableState<Boolean> mutableState, MutableState<List<GrantedFolderFiles.Grant>> mutableState2, MutableState<Boolean> mutableState3, final Pair<? extends Uri, Integer> pair) {
        if (pair != null) {
            GrantedFoldersSection$refresh(coroutineScope, mutex, mutableState, grantedFolderFiles, mutableState2, mutableState3, new Function0() { // from class: com.wangzan101.mika.files.ui.GrantedFoldersSectionKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return GrantedFoldersSectionKt.GrantedFoldersSection$selected$lambda$12(grantedFolderFiles, pair);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GrantedFoldersSection$selected$lambda$12(GrantedFolderFiles grantedFolderFiles, Pair pair) {
        grantedFolderFiles.authorize((Uri) pair.getFirst(), ((Number) pair.getSecond()).intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.GrantedFoldersSectionKt$GrantedFoldersSection$2, reason: invalid class name */
    /* JADX INFO: compiled from: GrantedFoldersSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $busy$delegate;
        final /* synthetic */ MutableState<Boolean> $error$delegate;
        final /* synthetic */ GrantedFolderFiles $folders;
        final /* synthetic */ MutableState<List<GrantedFolderFiles.Grant>> $grants$delegate;
        final /* synthetic */ ManagedActivityResultLauncher<Unit, Pair<Uri, Integer>> $readPicker;
        final /* synthetic */ Mutex $refreshLock;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ ManagedActivityResultLauncher<Unit, Pair<Uri, Integer>> $writePicker;

        AnonymousClass2(ManagedActivityResultLauncher<Unit, Pair<Uri, Integer>> managedActivityResultLauncher, ManagedActivityResultLauncher<Unit, Pair<Uri, Integer>> managedActivityResultLauncher2, MutableState<List<GrantedFolderFiles.Grant>> mutableState, CoroutineScope coroutineScope, Mutex mutex, GrantedFolderFiles grantedFolderFiles, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3) {
            this.$readPicker = managedActivityResultLauncher;
            this.$writePicker = managedActivityResultLauncher2;
            this.$grants$delegate = mutableState;
            this.$scope = coroutineScope;
            this.$refreshLock = mutex;
            this.$folders = grantedFolderFiles;
            this.$busy$delegate = mutableState2;
            this.$error$delegate = mutableState3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState) {
            try {
                managedActivityResultLauncher.launch(Unit.INSTANCE);
            } catch (ActivityNotFoundException unused) {
                GrantedFoldersSectionKt.GrantedFoldersSection$lambda$10(mutableState, true);
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            Function0 function0;
            Composer composer2 = composer;
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(876518365, i, -1, "com.wangzan101.mika.files.ui.GrantedFoldersSection.<anonymous> (GrantedFoldersSection.kt:66)");
            }
            composer2.startReplaceGroup(520559889);
            List listGrantedFoldersSection$lambda$3 = GrantedFoldersSectionKt.GrantedFoldersSection$lambda$3(this.$grants$delegate);
            CoroutineScope coroutineScope = this.$scope;
            Mutex mutex = this.$refreshLock;
            GrantedFolderFiles grantedFolderFiles = this.$folders;
            MutableState<Boolean> mutableState = this.$busy$delegate;
            MutableState<List<GrantedFolderFiles.Grant>> mutableState2 = this.$grants$delegate;
            MutableState<Boolean> mutableState3 = this.$error$delegate;
            int i2 = 0;
            int i3 = 0;
            for (Object obj : listGrantedFoldersSection$lambda$3) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                GrantedFolderFiles.Grant grant = (GrantedFolderFiles.Grant) obj;
                RowsKt.m9161ListRowkE2Emc(null, grant.getName(), StringResources_androidKt.stringResource(grant.getAvailable() ? grant.getWritable() ? R.string.folder_grant_writable : R.string.folder_grant_readonly : R.string.folder_grant_unavailable, composer2, i2), i3 == 0 ? 1 : i2, 0L, null, null, grant.getDisplayLocation(), 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1893550441, true, new GrantedFoldersSectionKt$GrantedFoldersSection$2$1$1(coroutineScope, mutex, grantedFolderFiles, grant, mutableState, mutableState2, mutableState3), composer2, 54), composer, 6, 3072, 8048);
                composer2 = composer;
                i3 = i4;
                coroutineScope = coroutineScope;
                mutex = mutex;
                mutableState3 = mutableState3;
                mutableState2 = mutableState2;
                mutableState = mutableState;
                grantedFolderFiles = grantedFolderFiles;
                i2 = 0;
            }
            composer.endReplaceGroup();
            String strStringResource = StringResources_androidKt.stringResource(GrantedFoldersSectionKt.GrantedFoldersSection$lambda$6(this.$busy$delegate) ? R.string.folder_grant_loading : R.string.folder_grant_choose_readonly, composer, 0);
            boolean zIsEmpty = GrantedFoldersSectionKt.GrantedFoldersSection$lambda$3(this.$grants$delegate).isEmpty();
            composer.startReplaceGroup(520583976);
            Function0 function1 = null;
            if (GrantedFoldersSectionKt.GrantedFoldersSection$lambda$6(this.$busy$delegate)) {
                function0 = null;
            } else {
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance = composer.changedInstance(this.$readPicker);
                final ManagedActivityResultLauncher<Unit, Pair<Uri, Integer>> managedActivityResultLauncher = this.$readPicker;
                final MutableState<Boolean> mutableState4 = this.$error$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.files.ui.GrantedFoldersSectionKt$GrantedFoldersSection$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return GrantedFoldersSectionKt.AnonymousClass2.invoke$lambda$2$lambda$1(managedActivityResultLauncher, mutableState4);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                function0 = (Function0) objRememberedValue;
            }
            composer.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(null, strStringResource, null, zIsEmpty, 0L, null, null, null, 0L, function0, null, 0, null, ComposableSingletons$GrantedFoldersSectionKt.INSTANCE.getLambda$8084316$app_release(), composer, 6, 3072, 7668);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.folder_grant_choose, composer, 0);
            composer.startReplaceGroup(520591521);
            if (!GrantedFoldersSectionKt.GrantedFoldersSection$lambda$6(this.$busy$delegate)) {
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance2 = composer.changedInstance(this.$writePicker);
                final ManagedActivityResultLauncher<Unit, Pair<Uri, Integer>> managedActivityResultLauncher2 = this.$writePicker;
                final MutableState<Boolean> mutableState5 = this.$error$delegate;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.files.ui.GrantedFoldersSectionKt$GrantedFoldersSection$2$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return GrantedFoldersSectionKt.AnonymousClass2.invoke$lambda$4$lambda$3(managedActivityResultLauncher2, mutableState5);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                function1 = (Function0) objRememberedValue2;
            }
            composer.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(null, strStringResource2, null, false, 0L, null, null, null, 0L, function1, null, 0, null, ComposableSingletons$GrantedFoldersSectionKt.INSTANCE.getLambda$78365651$app_release(), composer, 6, 3072, 7676);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState) {
            try {
                managedActivityResultLauncher.launch(Unit.INSTANCE);
            } catch (ActivityNotFoundException unused) {
                GrantedFoldersSectionKt.GrantedFoldersSection$lambda$10(mutableState, true);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GrantedFoldersSection$lambda$18$lambda$17(CoroutineScope coroutineScope, Mutex mutex, MutableState mutableState, GrantedFolderFiles grantedFolderFiles, MutableState mutableState2, MutableState mutableState3) {
        GrantedFoldersSection$refresh$default(coroutineScope, mutex, mutableState, grantedFolderFiles, mutableState2, mutableState3, null, 64, null);
        return Unit.INSTANCE;
    }
}
