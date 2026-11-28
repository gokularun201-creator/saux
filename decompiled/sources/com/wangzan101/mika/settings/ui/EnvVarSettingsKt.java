package com.wangzan101.mika.settings.ui;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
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
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.settings.EnvVarStore;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import com.wangzan101.mika.ui.theme.MikaTheme;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: EnvVarSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\u0016\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tX\u008a\u0084\u0002²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\r\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010\u000e\u001a\u00020\nX\u008a\u008e\u0002"}, d2 = {"EnvVarSettingsScreen", "", "store", "Lcom/wangzan101/mika/settings/EnvVarStore;", "onBack", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/settings/EnvVarStore;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_release", "vars", "", "", "adding", "", "name", "value"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class EnvVarSettingsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EnvVarSettingsScreen$lambda$12(EnvVarStore envVarStore, Function0 function0, int i, Composer composer, int i2) {
        EnvVarSettingsScreen(envVarStore, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void EnvVarSettingsScreen(final EnvVarStore store, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Composer composer2;
        final MutableState mutableState;
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1236532025);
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
                ComposerKt.traceEventStart(-1236532025, i3, -1, "com.wangzan101.mika.settings.ui.EnvVarSettingsScreen (EnvVarSettings.kt:29)");
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(store.getChanges(), store.all(), null, composerStartRestartGroup, 0, 2);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.env_vars_title, composerStartRestartGroup, 0), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1456910240, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.EnvVarSettingsKt.EnvVarSettingsScreen.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                    invoke(columnScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.EnvVarSettingsKt$EnvVarSettingsScreen$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: EnvVarSettings.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $adding$delegate;

                    AnonymousClass2(MutableState<Boolean> mutableState) {
                        this.$adding$delegate = mutableState;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                        EnvVarSettingsKt.EnvVarSettingsScreen$lambda$3(mutableState, true);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1852945555, i, -1, "com.wangzan101.mika.settings.ui.EnvVarSettingsScreen.<anonymous>.<anonymous> (EnvVarSettings.kt:53)");
                        }
                        String strStringResource = StringResources_androidKt.stringResource(R.string.env_vars_add, composer, 0);
                        composer.startReplaceGroup(5004770);
                        final MutableState<Boolean> mutableState = this.$adding$delegate;
                        Object objRememberedValue = composer.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.EnvVarSettingsKt$EnvVarSettingsScreen$1$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return EnvVarSettingsKt.AnonymousClass1.AnonymousClass2.invoke$lambda$1$lambda$0(mutableState);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(null, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableSingletons$EnvVarSettingsKt.INSTANCE.m8461getLambda$132677588$app_release(), composer, 805309446, 3072, 7668);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                /* JADX WARN: Type inference failed for: r5v0 */
                /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r5v3 */
                public final void invoke(ColumnScope PageScaffold, Composer composer3, int i4) {
                    Composer composer4;
                    int i5;
                    ?? r5;
                    int i6;
                    Modifier modifier;
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i4 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1456910240, i4, -1, "com.wangzan101.mika.settings.ui.EnvVarSettingsScreen.<anonymous> (EnvVarSettings.kt:33)");
                    }
                    if (EnvVarSettingsKt.EnvVarSettingsScreen$lambda$0(stateCollectAsState).isEmpty()) {
                        composer3.startReplaceGroup(2126570087);
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.env_vars_empty, composer3, 0), PaddingKt.m684paddingVpY3zN4(Modifier.INSTANCE, Dp.m6302constructorimpl(20), Dp.m6302constructorimpl(12)), MikaTheme.INSTANCE.getColors(composer3, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131064);
                        composer3.endReplaceGroup();
                        composer4 = composer3;
                        i6 = 48;
                        i5 = 54;
                        r5 = 1;
                        modifier = null;
                    } else {
                        composer4 = composer3;
                        composer4.startReplaceGroup(2126800944);
                        final State<Map<String, String>> state = stateCollectAsState;
                        final EnvVarStore envVarStore = store;
                        Function3<ColumnScope, Composer, Integer, Unit> function3 = new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.EnvVarSettingsKt.EnvVarSettingsScreen.1.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer5, Integer num) {
                                invoke(columnScope, composer5, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer5, int i7) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i7 & 17) == 16 && composer5.getSkipping()) {
                                    composer5.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(377970505, i7, -1, "com.wangzan101.mika.settings.ui.EnvVarSettingsScreen.<anonymous>.<anonymous> (EnvVarSettings.kt:41)");
                                }
                                Set setEntrySet = EnvVarSettingsKt.EnvVarSettingsScreen$lambda$0(state).entrySet();
                                EnvVarStore envVarStore2 = envVarStore;
                                int i8 = 0;
                                for (Object obj : setEntrySet) {
                                    int i9 = i8 + 1;
                                    if (i8 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    Map.Entry entry = (Map.Entry) obj;
                                    String str = (String) entry.getKey();
                                    RowsKt.m9161ListRowkE2Emc(null, str, (String) entry.getValue(), i8 == 0, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1473540673, true, new EnvVarSettingsKt$EnvVarSettingsScreen$1$1$1$1(envVarStore2, str), composer5, 54), composer5, 6, 3072, 8176);
                                    i8 = i9;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        };
                        i5 = 54;
                        r5 = 1;
                        i6 = 48;
                        modifier = null;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(377970505, true, function3, composer4, 54), composer4, 48, 1);
                        composer3.endReplaceGroup();
                    }
                    SurfacesKt.GroupCard(modifier, ComposableLambdaKt.rememberComposableLambda(-1852945555, r5, new AnonymousClass2(mutableState2), composer4, i5), composer4, i6, r5);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (EnvVarSettingsScreen$lambda$2(mutableState2)) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                MutableState mutableState3 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                MutableState mutableState4 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState2;
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.EnvVarSettingsKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EnvVarSettingsKt.EnvVarSettingsScreen$lambda$11$lambda$10(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    mutableState = mutableState2;
                }
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                DialogKt.MikaDialog((Function0) objRememberedValue4, null, ComposableSingletons$EnvVarSettingsKt.INSTANCE.getLambda$65534083$app_release(), ComposableLambdaKt.rememberComposableLambda(1145076130, true, new AnonymousClass3(mutableState3, mutableState4), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-2070349119, true, new AnonymousClass4(store, mutableState3, mutableState4, mutableState), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-990807072, true, new AnonymousClass5(mutableState), composerStartRestartGroup, 54), null, composer2, 224646, 66);
            } else {
                composer2 = composerStartRestartGroup;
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.EnvVarSettingsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EnvVarSettingsKt.EnvVarSettingsScreen$lambda$12(store, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean EnvVarSettingsScreen$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EnvVarSettingsScreen$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String EnvVarSettingsScreen$lambda$5(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String EnvVarSettingsScreen$lambda$8(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EnvVarSettingsScreen$lambda$11$lambda$10(MutableState mutableState) {
        EnvVarSettingsScreen$lambda$3(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.EnvVarSettingsKt$EnvVarSettingsScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: EnvVarSettings.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ MutableState<String> $value$delegate;

        AnonymousClass3(MutableState<String> mutableState, MutableState<String> mutableState2) {
            this.$name$delegate = mutableState;
            this.$value$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$1$lambda$0(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            EnvVarSettingsKt.EnvVarSettingsScreen$lambda$6(mutableState, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            EnvVarSettingsKt.EnvVarSettingsScreen$lambda$9(mutableState, it);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1145076130, i, -1, "com.wangzan101.mika.settings.ui.EnvVarSettingsScreen.<anonymous> (EnvVarSettings.kt:63)");
            }
            final MutableState<String> mutableState = this.$name$delegate;
            final MutableState<String> mutableState2 = this.$value$delegate;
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
            String strEnvVarSettingsScreen$lambda$5 = EnvVarSettingsKt.EnvVarSettingsScreen$lambda$5(mutableState);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            composer.startReplaceGroup(5004770);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.EnvVarSettingsKt$EnvVarSettingsScreen$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EnvVarSettingsKt.AnonymousClass3.invoke$lambda$4$lambda$1$lambda$0(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strEnvVarSettingsScreen$lambda$5, (Function1<? super String, Unit>) objRememberedValue, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$EnvVarSettingsKt.INSTANCE.m8463getLambda$1777904222$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1573296, 12582912, 917432);
            String strEnvVarSettingsScreen$lambda$8 = EnvVarSettingsKt.EnvVarSettingsScreen$lambda$8(mutableState2);
            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null);
            composer.startReplaceGroup(5004770);
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.EnvVarSettingsKt$EnvVarSettingsScreen$3$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EnvVarSettingsKt.AnonymousClass3.invoke$lambda$4$lambda$3$lambda$2(mutableState2, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strEnvVarSettingsScreen$lambda$8, (Function1<? super String, Unit>) objRememberedValue2, modifierM687paddingqDBjuR0$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$EnvVarSettingsKt.INSTANCE.m8464getLambda$1843868533$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1573296, 12582912, 917432);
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

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.EnvVarSettingsKt$EnvVarSettingsScreen$4, reason: invalid class name */
    /* JADX INFO: compiled from: EnvVarSettings.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $adding$delegate;
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ EnvVarStore $store;
        final /* synthetic */ MutableState<String> $value$delegate;

        AnonymousClass4(EnvVarStore envVarStore, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3) {
            this.$store = envVarStore;
            this.$name$delegate = mutableState;
            this.$value$delegate = mutableState2;
            this.$adding$delegate = mutableState3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(EnvVarStore envVarStore, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
            if (!StringsKt.isBlank(EnvVarSettingsKt.EnvVarSettingsScreen$lambda$5(mutableState))) {
                envVarStore.set(StringsKt.trim((CharSequence) EnvVarSettingsKt.EnvVarSettingsScreen$lambda$5(mutableState)).toString(), EnvVarSettingsKt.EnvVarSettingsScreen$lambda$8(mutableState2));
                EnvVarSettingsKt.EnvVarSettingsScreen$lambda$3(mutableState3, false);
            }
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2070349119, i, -1, "com.wangzan101.mika.settings.ui.EnvVarSettingsScreen.<anonymous> (EnvVarSettings.kt:77)");
            }
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer.changedInstance(this.$store);
            final EnvVarStore envVarStore = this.$store;
            final MutableState<String> mutableState = this.$name$delegate;
            final MutableState<String> mutableState2 = this.$value$delegate;
            final MutableState<Boolean> mutableState3 = this.$adding$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.EnvVarSettingsKt$EnvVarSettingsScreen$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EnvVarSettingsKt.AnonymousClass4.invoke$lambda$1$lambda$0(envVarStore, mutableState, mutableState2, mutableState3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$EnvVarSettingsKt.INSTANCE.getLambda$1816974308$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.EnvVarSettingsKt$EnvVarSettingsScreen$5, reason: invalid class name */
    /* JADX INFO: compiled from: EnvVarSettings.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $adding$delegate;

        AnonymousClass5(MutableState<Boolean> mutableState) {
            this.$adding$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            EnvVarSettingsKt.EnvVarSettingsScreen$lambda$3(mutableState, false);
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
                ComposerKt.traceEventStart(-990807072, i, -1, "com.wangzan101.mika.settings.ui.EnvVarSettingsScreen.<anonymous> (EnvVarSettings.kt:81)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$adding$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.EnvVarSettingsKt$EnvVarSettingsScreen$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EnvVarSettingsKt.AnonymousClass5.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$EnvVarSettingsKt.INSTANCE.m8462getLambda$1398450941$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, String> EnvVarSettingsScreen$lambda$0(State<? extends Map<String, String>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EnvVarSettingsScreen$lambda$6(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EnvVarSettingsScreen$lambda$9(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}
