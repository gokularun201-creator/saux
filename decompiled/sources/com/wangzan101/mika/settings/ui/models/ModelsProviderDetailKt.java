package com.wangzan101.mika.settings.ui.models;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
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
import androidx.compose.foundation.text.BasicTextFieldKt;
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
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.general.HistoryRead;
import com.wangzan101.mika.core.model.ApiKeyText;
import com.wangzan101.mika.core.model.KeyPoolManager;
import com.wangzan101.mika.core.model.ListedModel;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.core.model.usage.TokenBudgetLimits;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.ModelOption;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.ui.TokenBudgetDialogKt;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.KeyboardDismissKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TileTone;
import com.wangzan101.mika.ui.components.ValueTone;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ModelsProviderDetail.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a3\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u000e\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\rX\u008a\u008e\u0002²\u0006\f\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\rX\u008a\u008e\u0002²\u0006\f\u0010\u0016\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u008e\u0002"}, d2 = {"ProviderDetailContent", "", "ui", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/settings/Provider;", "actions", "Lcom/wangzan101/mika/settings/ui/models/ProviderDetailActions;", "onBack", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;Lcom/wangzan101/mika/settings/Provider;Lcom/wangzan101/mika/settings/ui/models/ProviderDetailActions;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_release", "changingKey", "", "addingKey", "showKeys", "confirmDelete", "confirmRetest", "", "editingBudget", "customBudget", "budgetSaveFailed", "using", "key", HistoryRead.NOTICE, "Lcom/wangzan101/mika/core/model/ApiKeyText$Notice;", "newKeyText", "showAddKey"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ModelsProviderDetailKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderDetailContent$lambda$62(ModelSetupUi modelSetupUi, Provider provider, ProviderDetailActions providerDetailActions, Function0 function0, int i, Composer composer, int i2) {
        ProviderDetailContent(modelSetupUi, provider, providerDetailActions, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ProviderDetailContent(final ModelSetupUi ui, final Provider p, final ProviderDetailActions actions, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        SnapshotMutationPolicy snapshotMutationPolicy;
        final ProviderDetailActions providerDetailActions;
        int i3;
        Composer composer2;
        boolean z;
        Composer composer3;
        MikaColors mikaColors;
        Object obj;
        int i4;
        SnapshotMutationPolicy snapshotMutationPolicy2;
        int i5;
        final MikaColors mikaColors2;
        int i6;
        final MutableState mutableState;
        final MutableState mutableState2;
        SnapshotMutationPolicy snapshotMutationPolicy3;
        final MutableState mutableState3;
        final MutableState mutableState4;
        final MutableState mutableState5;
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(368599891);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(ui) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(p) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(actions) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 2048 : 1024;
        }
        int i7 = i2;
        if ((i7 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(368599891, i7, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent (ModelsProviderDetail.kt:97)");
            }
            final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState6 = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState7 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState8 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState9 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            String id = p.getId();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(id);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final MutableState mutableState10 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            MutableState mutableState11 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                objRememberedValue7 = mutableStateMutableStateOf$default;
            }
            final MutableState mutableState12 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                snapshotMutationPolicy = null;
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            } else {
                snapshotMutationPolicy = null;
            }
            MutableState mutableState13 = (MutableState) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, 2, snapshotMutationPolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            final MutableState mutableState14 = (MutableState) objRememberedValue9;
            composerStartRestartGroup.endReplaceGroup();
            ModelsScreenKt.Page(ModelsCopy.INSTANCE.providerName(p), onBack, ComposableLambdaKt.rememberComposableLambda(-1674518923, true, new AnonymousClass1(p, ui, ui.getListing().get(p.getId()), actions, ui.sortedOptions(p), colors, mutableState8, mutableState7, mutableState12, mutableState13, mutableState11, mutableState14, mutableState10, mutableState9), composerStartRestartGroup, 54), composerStartRestartGroup, ((i7 >> 6) & 112) | 384);
            final String strProviderDetailContent$lambda$13 = ProviderDetailContent$lambda$13(mutableState10);
            composerStartRestartGroup.startReplaceGroup(2037445218);
            if (strProviderDetailContent$lambda$13 == null) {
                providerDetailActions = actions;
                i3 = 5004770;
            } else {
                composerStartRestartGroup.startReplaceGroup(5004770);
                boolean zChanged2 = composerStartRestartGroup.changed(mutableState10);
                Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (zChanged2 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelsProviderDetailKt.ProviderDetailContent$lambda$29$lambda$28$lambda$27(mutableState10);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                composerStartRestartGroup.endReplaceGroup();
                providerDetailActions = actions;
                i3 = 5004770;
                DialogKt.MikaDialog((Function0) objRememberedValue10, null, ComposableSingletons$ModelsProviderDetailKt.INSTANCE.m8718getLambda$1889424070$app_release(), ComposableLambdaKt.rememberComposableLambda(-962669317, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$2$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                        invoke(composer4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i8) {
                        if ((i8 & 3) == 2 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-962669317, i8, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous>.<anonymous> (ModelsProviderDetail.kt:261)");
                        }
                        TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.models_retest_confirm_body, strProviderDetailContent$lambda$13, ModelsCopy.INSTANCE.providerName(p)), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-35914564, true, new ModelsProviderDetailKt$ProviderDetailContent$2$3(mutableState10, actions, strProviderDetailContent$lambda$13), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(890840189, true, new ModelsProviderDetailKt$ProviderDetailContent$2$4(mutableState10), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224640, 66);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(2037466359);
            if (ProviderDetailContent$lambda$16(mutableState11)) {
                String strStringResource = StringResources_androidKt.stringResource(R.string.models_daily_token_budget, composerStartRestartGroup, 0);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.models_daily_token_budget_sub, composerStartRestartGroup, 0);
                Long dailyTokenBudget = p.getDailyTokenBudget();
                String strProviderDetailContent$lambda$19 = ProviderDetailContent$lambda$19(mutableState12);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    mutableState4 = mutableState13;
                    objRememberedValue11 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ModelsProviderDetailKt.ProviderDetailContent$lambda$31$lambda$30(mutableState12, mutableState4, (String) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                } else {
                    mutableState4 = mutableState13;
                }
                Function1 function1 = (Function1) objRememberedValue11;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                boolean z2 = (i7 & 896) == 256;
                Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                if (z2 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    mutableState5 = mutableState11;
                    objRememberedValue12 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ModelsProviderDetailKt.ProviderDetailContent$lambda$33$lambda$32(providerDetailActions, mutableState5, mutableState4, (Long) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                } else {
                    mutableState5 = mutableState11;
                }
                Function1 function2 = (Function1) objRememberedValue12;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(i3);
                Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelsProviderDetailKt.ProviderDetailContent$lambda$35$lambda$34(mutableState5);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                }
                Function0 function0 = (Function0) objRememberedValue13;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(2037483185);
                String strStringResource3 = ProviderDetailContent$lambda$22(mutableState4) ? StringResources_androidKt.stringResource(R.string.models_daily_token_budget_save_failed, composerStartRestartGroup, 0) : null;
                composerStartRestartGroup.endReplaceGroup();
                z = false;
                composer2 = composerStartRestartGroup;
                TokenBudgetDialogKt.TokenBudgetDialog(strStringResource, strStringResource2, dailyTokenBudget, strProviderDetailContent$lambda$19, function1, function2, function0, strStringResource3, null, false, composerStartRestartGroup, 1597440, 768);
            } else {
                composer2 = composerStartRestartGroup;
                z = false;
            }
            composer2.endReplaceGroup();
            String strProviderDetailContent$lambda$25 = ProviderDetailContent$lambda$25(mutableState14);
            composer3 = composer2;
            composer3.startReplaceGroup(2037486787);
            if (strProviderDetailContent$lambda$25 != null) {
                composer3.startReplaceGroup(i3);
                Object objRememberedValue14 = composer3.rememberedValue();
                if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelsProviderDetailKt.ProviderDetailContent$lambda$38$lambda$37$lambda$36(mutableState14);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue14);
                }
                composer3.endReplaceGroup();
                ModelsAllModelsKt.UseAsSheet(ui, p, strProviderDetailContent$lambda$25, actions, (Function0) objRememberedValue14, composer3, (i7 & 14) | CpioConstants.C_ISBLK | (i7 & 112) | ((i7 << 3) & 7168));
                Unit unit3 = Unit.INSTANCE;
                Unit unit4 = Unit.INSTANCE;
            }
            composer3.endReplaceGroup();
            composer3.startReplaceGroup(2037493187);
            if (ProviderDetailContent$lambda$1(mutableState6)) {
                i4 = 1849434622;
                composer3.startReplaceGroup(1849434622);
                Object objRememberedValue15 = composer3.rememberedValue();
                if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                    obj = "";
                    snapshotMutationPolicy3 = null;
                    i5 = 2;
                    objRememberedValue15 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(obj, null, 2, null);
                    composer3.updateRememberedValue(objRememberedValue15);
                } else {
                    obj = "";
                    snapshotMutationPolicy3 = null;
                    i5 = 2;
                }
                final MutableState mutableState15 = (MutableState) objRememberedValue15;
                composer3.endReplaceGroup();
                composer3.startReplaceGroup(1849434622);
                Object objRememberedValue16 = composer3.rememberedValue();
                if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue16 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(ApiKeyText.Notice.None, snapshotMutationPolicy3, i5, snapshotMutationPolicy3);
                    composer3.updateRememberedValue(objRememberedValue16);
                }
                final MutableState mutableState16 = (MutableState) objRememberedValue16;
                composer3.endReplaceGroup();
                boolean z3 = ProviderDetailContent$lambda$43(mutableState16) == ApiKeyText.Notice.IllegalCharacters ? true : z;
                String strProviderDetailContent$lambda$40 = ProviderDetailContent$lambda$40(mutableState15);
                composer3.startReplaceGroup(i3);
                boolean zChanged3 = composer3.changed(strProviderDetailContent$lambda$40);
                Object objRememberedValue17 = composer3.rememberedValue();
                if (zChanged3 || objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue17 = KeyPoolManager.INSTANCE.getShared().parseKeys(ProviderDetailContent$lambda$40(mutableState15));
                    composer3.updateRememberedValue(objRememberedValue17);
                }
                final List list = (List) objRememberedValue17;
                composer3.endReplaceGroup();
                composer3.startReplaceGroup(i3);
                Object objRememberedValue18 = composer3.rememberedValue();
                if (objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                    mutableState3 = mutableState6;
                    objRememberedValue18 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelsProviderDetailKt.ProviderDetailContent$lambda$47$lambda$46(mutableState3);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue18);
                } else {
                    mutableState3 = mutableState6;
                }
                composer3.endReplaceGroup();
                mikaColors = colors;
                snapshotMutationPolicy2 = null;
                DialogKt.MikaDialog((Function0) objRememberedValue18, null, ComposableSingletons$ModelsProviderDetailKt.INSTANCE.getLambda$534791928$app_release(), ComposableLambdaKt.rememberComposableLambda(-1736675817, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt.ProviderDetailContent.8

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$8$1, reason: invalid class name */
                    /* JADX INFO: compiled from: ModelsProviderDetail.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                        final /* synthetic */ MikaColors $c;
                        final /* synthetic */ MutableState<String> $key$delegate;
                        final /* synthetic */ MutableState<ApiKeyText.Notice> $notice$delegate;
                        final /* synthetic */ List<String> $parsedKeys;

                        AnonymousClass1(MikaColors mikaColors, List<String> list, MutableState<String> mutableState, MutableState<ApiKeyText.Notice> mutableState2) {
                            this.$c = mikaColors;
                            this.$parsedKeys = list;
                            this.$key$delegate = mutableState;
                            this.$notice$delegate = mutableState2;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$6$lambda$5$lambda$2$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2, String raw) {
                            Intrinsics.checkNotNullParameter(raw, "raw");
                            ApiKeyText.Accepted acceptedAccept = ApiKeyText.INSTANCE.accept(raw);
                            ModelsProviderDetailKt.ProviderDetailContent$lambda$41(mutableState, acceptedAccept.getText());
                            ModelsProviderDetailKt.ProviderDetailContent$lambda$44(mutableState2, acceptedAccept.getNotice());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$6$lambda$5$lambda$4$lambda$3(MutableState mutableState, MutableState mutableState2) {
                            ApiKeyText.Accepted acceptedAccept = ApiKeyText.INSTANCE.accept("");
                            ModelsProviderDetailKt.ProviderDetailContent$lambda$41(mutableState, acceptedAccept.getText());
                            ModelsProviderDetailKt.ProviderDetailContent$lambda$44(mutableState2, acceptedAccept.getNotice());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer, int i) {
                            final MutableState<String> mutableState;
                            final MutableState<ApiKeyText.Notice> mutableState2;
                            final MutableState<ApiKeyText.Notice> mutableState3;
                            int i2;
                            if ((i & 3) == 2 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(2116789971, i, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous>.<anonymous> (ModelsProviderDetail.kt:295)");
                            }
                            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            MikaColors mikaColors = this.$c;
                            List<String> list = this.$parsedKeys;
                            MutableState<String> mutableState4 = this.$key$delegate;
                            MutableState<ApiKeyText.Notice> mutableState5 = this.$notice$delegate;
                            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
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
                            float f = 12;
                            Modifier modifierM686paddingqDBjuR0 = PaddingKt.m686paddingqDBjuR0(BackgroundKt.m237backgroundbw27NRU(KeyboardDismissKt.keepsKeyboard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), composer, 6), mikaColors.getFill(), MikaShapes.INSTANCE.getButton()), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(4), Dp.m6302constructorimpl(f));
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
                            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM686paddingqDBjuR0);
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
                            Modifier modifierWeight$default = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
                            ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default);
                            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer.startReusableNode();
                            if (composer.getInserting()) {
                                composer.createNode(constructor3);
                            } else {
                                composer.useNode();
                            }
                            Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer);
                            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            composer.startReplaceGroup(709172776);
                            if (ModelsProviderDetailKt.ProviderDetailContent$lambda$40(mutableState4).length() == 0) {
                                TextKt.m2375Text4IGK_g("Paste one or more keys (comma or newline separated)", (Modifier) null, mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer, 6, 1572864, 65530);
                            }
                            composer.endReplaceGroup();
                            String strProviderDetailContent$lambda$40 = ModelsProviderDetailKt.ProviderDetailContent$lambda$40(mutableState4);
                            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "new-key");
                            TextStyle body = MikaType.INSTANCE.getBody();
                            TextStyle textStyleM5813copyp1EtxEg = body.m5813copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m5737getColor0d7_KjU() : mikaColors.getInk(), (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null);
                            SolidColor solidColor = new SolidColor(mikaColors.getAccent(), null);
                            PasswordVisualTransformation passwordVisualTransformation = new PasswordVisualTransformation((char) 0, 1, null);
                            composer.startReplaceGroup(-1633490746);
                            Object objRememberedValue = composer.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                mutableState = mutableState4;
                                mutableState2 = mutableState5;
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$8$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ModelsProviderDetailKt.AnonymousClass8.AnonymousClass1.invoke$lambda$6$lambda$5$lambda$2$lambda$1$lambda$0(mutableState, mutableState2, (String) obj);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            } else {
                                mutableState = mutableState4;
                                mutableState2 = mutableState5;
                            }
                            composer.endReplaceGroup();
                            MutableState<ApiKeyText.Notice> mutableState6 = mutableState2;
                            final MutableState<String> mutableState7 = mutableState;
                            BasicTextFieldKt.BasicTextField(strProviderDetailContent$lambda$40, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag, false, false, textStyleM5813copyp1EtxEg, (KeyboardOptions) null, (KeyboardActions) null, false, 4, 0, (VisualTransformation) passwordVisualTransformation, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) solidColor, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, composer, 905970096, 0, 46296);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            composer.startReplaceGroup(-1203856769);
                            if (ModelsProviderDetailKt.ProviderDetailContent$lambda$40(mutableState7).length() > 0) {
                                i2 = 0;
                                String strStringResource = StringResources_androidKt.stringResource(R.string.model_key_clear, composer, 0);
                                composer.startReplaceGroup(-1633490746);
                                Object objRememberedValue2 = composer.rememberedValue();
                                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    mutableState3 = mutableState6;
                                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$8$1$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return ModelsProviderDetailKt.AnonymousClass8.AnonymousClass1.invoke$lambda$6$lambda$5$lambda$4$lambda$3(mutableState7, mutableState3);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue2);
                                } else {
                                    mutableState3 = mutableState6;
                                }
                                composer.endReplaceGroup();
                                RowsKt.FieldClearButton(strStringResource, (Function0) objRememberedValue2, TestTagKt.testTag(Modifier.INSTANCE, "new-key-clear"), composer, 432, 0);
                            } else {
                                mutableState3 = mutableState6;
                                i2 = 0;
                            }
                            composer.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            if (list.size() > 1) {
                                composer.startReplaceGroup(1360589498);
                                TextKt.m2375Text4IGK_g("✓ Key Pool: " + list.size() + " API keys detected (auto-rotating on 429/timeout)", PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 13, null), mikaColors.getOk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 48, 1572864, 65528);
                                composer.endReplaceGroup();
                            } else {
                                composer.startReplaceGroup(1360966737);
                                ModelSetupFormKt.ApiKeyNoticeNote(ModelsProviderDetailKt.ProviderDetailContent$lambda$43(mutableState3), "new-key-notice", composer, 48, i2);
                                composer.endReplaceGroup();
                            }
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

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                        invoke(composer4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i8) {
                        if ((i8 & 3) == 2 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1736675817, i8, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous> (ModelsProviderDetail.kt:294)");
                        }
                        KeyboardDismissKt.KeyboardDismissArea(null, ComposableLambdaKt.rememberComposableLambda(2116789971, true, new AnonymousClass1(colors, list, mutableState15, mutableState16), composer4, 54), composer4, 48, 1);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer3, 54), ComposableLambdaKt.rememberComposableLambda(286823734, true, new AnonymousClass9(z3, providerDetailActions, mutableState15, mutableState3), composer3, 54), ComposableLambdaKt.rememberComposableLambda(-1984644011, true, new AnonymousClass10(mutableState3), composer3, 54), null, composer3, 224646, 66);
            } else {
                mikaColors = colors;
                obj = "";
                i4 = 1849434622;
                snapshotMutationPolicy2 = null;
                i5 = 2;
            }
            composer3.endReplaceGroup();
            composer3.startReplaceGroup(2037614804);
            if (ProviderDetailContent$lambda$4(mutableState7)) {
                composer3.startReplaceGroup(i4);
                Object objRememberedValue19 = composer3.rememberedValue();
                if (objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue19 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(obj, snapshotMutationPolicy2, i5, snapshotMutationPolicy2);
                    composer3.updateRememberedValue(objRememberedValue19);
                }
                final MutableState mutableState17 = (MutableState) objRememberedValue19;
                composer3.endReplaceGroup();
                composer3.startReplaceGroup(i4);
                Object objRememberedValue20 = composer3.rememberedValue();
                if (objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue20 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), snapshotMutationPolicy2, i5, snapshotMutationPolicy2);
                    composer3.updateRememberedValue(objRememberedValue20);
                }
                final MutableState mutableState18 = (MutableState) objRememberedValue20;
                composer3.endReplaceGroup();
                composer3.startReplaceGroup(i4);
                Object objRememberedValue21 = composer3.rememberedValue();
                if (objRememberedValue21 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue21 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(ApiKeyText.Notice.None, snapshotMutationPolicy2, i5, snapshotMutationPolicy2);
                    composer3.updateRememberedValue(objRememberedValue21);
                }
                final MutableState mutableState19 = (MutableState) objRememberedValue21;
                composer3.endReplaceGroup();
                boolean z4 = ProviderDetailContent$lambda$55(mutableState19) == ApiKeyText.Notice.IllegalCharacters ? true : z;
                String strProviderDetailContent$lambda$49 = ProviderDetailContent$lambda$49(mutableState17);
                composer3.startReplaceGroup(5004770);
                boolean zChanged4 = composer3.changed(strProviderDetailContent$lambda$49);
                Object objRememberedValue22 = composer3.rememberedValue();
                if (zChanged4 || objRememberedValue22 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue22 = KeyPoolManager.INSTANCE.getShared().parseKeys(ProviderDetailContent$lambda$49(mutableState17));
                    composer3.updateRememberedValue(objRememberedValue22);
                }
                final List list2 = (List) objRememberedValue22;
                composer3.endReplaceGroup();
                composer3.startReplaceGroup(5004770);
                Object objRememberedValue23 = composer3.rememberedValue();
                if (objRememberedValue23 == Composer.INSTANCE.getEmpty()) {
                    mutableState2 = mutableState7;
                    objRememberedValue23 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelsProviderDetailKt.ProviderDetailContent$lambda$59$lambda$58(mutableState2);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue23);
                } else {
                    mutableState2 = mutableState7;
                }
                composer3.endReplaceGroup();
                mikaColors2 = mikaColors;
                i6 = 54;
                final boolean z5 = z4;
                DialogKt.MikaDialog((Function0) objRememberedValue23, null, ComposableLambdaKt.rememberComposableLambda(1584661143, true, new AnonymousClass12(mikaColors2, mutableState17, mutableState18), composer3, 54), ComposableLambdaKt.rememberComposableLambda(-686806602, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt.ProviderDetailContent.13

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$13$1, reason: invalid class name */
                    /* JADX INFO: compiled from: ModelsProviderDetail.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                        final /* synthetic */ boolean $blocked;
                        final /* synthetic */ MikaColors $c;
                        final /* synthetic */ MutableState<String> $newKeyText$delegate;
                        final /* synthetic */ MutableState<ApiKeyText.Notice> $notice$delegate;
                        final /* synthetic */ List<String> $parsedAdding;
                        final /* synthetic */ MutableState<Boolean> $showAddKey$delegate;

                        AnonymousClass1(MikaColors mikaColors, List<String> list, boolean z, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<ApiKeyText.Notice> mutableState3) {
                            this.$c = mikaColors;
                            this.$parsedAdding = list;
                            this.$blocked = z;
                            this.$newKeyText$delegate = mutableState;
                            this.$showAddKey$delegate = mutableState2;
                            this.$notice$delegate = mutableState3;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2, String raw) {
                            Intrinsics.checkNotNullParameter(raw, "raw");
                            ApiKeyText.Accepted acceptedAccept = ApiKeyText.INSTANCE.accept(raw);
                            ModelsProviderDetailKt.ProviderDetailContent$lambda$50(mutableState, acceptedAccept.getText());
                            ModelsProviderDetailKt.ProviderDetailContent$lambda$56(mutableState2, acceptedAccept.getNotice());
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Code duplicated, block: B:61:0x044a  */
                        /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
                        public final void invoke(Composer composer, int i) {
                            final MutableState<String> mutableState;
                            final MutableState<ApiKeyText.Notice> mutableState2;
                            if ((i & 3) == 2 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1128308110, i, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous>.<anonymous> (ModelsProviderDetail.kt:379)");
                            }
                            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            MikaColors mikaColors = this.$c;
                            List<String> list = this.$parsedAdding;
                            boolean z = this.$blocked;
                            MutableState<String> mutableState3 = this.$newKeyText$delegate;
                            MutableState<Boolean> mutableState4 = this.$showAddKey$delegate;
                            MutableState<ApiKeyText.Notice> mutableState5 = this.$notice$delegate;
                            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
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
                            float f = 10;
                            TextKt.m2375Text4IGK_g("Paste one key, or multiple keys separated by commas or new lines to add them all at once.", PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(f), 7, null), mikaColors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 54, 1572864, 65528);
                            Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(BackgroundKt.m237backgroundbw27NRU(KeyboardDismissKt.keepsKeyboard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), composer, 6), mikaColors.getFill(), MikaShapes.INSTANCE.getButton()), Dp.m6302constructorimpl(12), Dp.m6302constructorimpl(f));
                            ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM684paddingVpY3zN4);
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
                            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            composer.startReplaceGroup(683486007);
                            if (ModelsProviderDetailKt.ProviderDetailContent$lambda$49(mutableState3).length() == 0) {
                                TextKt.m2375Text4IGK_g("Paste API key(s) here", (Modifier) null, mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer, 6, 1572864, 65530);
                            }
                            composer.endReplaceGroup();
                            String strProviderDetailContent$lambda$49 = ModelsProviderDetailKt.ProviderDetailContent$lambda$49(mutableState3);
                            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "add-key-input");
                            TextStyle body = MikaType.INSTANCE.getBody();
                            TextStyle textStyleM5813copyp1EtxEg = body.m5813copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m5737getColor0d7_KjU() : mikaColors.getInk(), (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : ModelsProviderDetailKt.ProviderDetailContent$lambda$52(mutableState4) ? FontFamily.INSTANCE.getMonospace() : null, (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null);
                            SolidColor solidColor = new SolidColor(mikaColors.getAccent(), null);
                            VisualTransformation none = ModelsProviderDetailKt.ProviderDetailContent$lambda$52(mutableState4) ? VisualTransformation.INSTANCE.getNone() : new PasswordVisualTransformation((char) 0, 1, null);
                            composer.startReplaceGroup(-1633490746);
                            Object objRememberedValue = composer.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                mutableState = mutableState3;
                                mutableState2 = mutableState5;
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$13$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ModelsProviderDetailKt.AnonymousClass13.AnonymousClass1.invoke$lambda$3$lambda$2$lambda$1$lambda$0(mutableState, mutableState2, (String) obj);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            } else {
                                mutableState = mutableState3;
                                mutableState2 = mutableState5;
                            }
                            composer.endReplaceGroup();
                            MutableState<ApiKeyText.Notice> mutableState6 = mutableState2;
                            MutableState<String> mutableState7 = mutableState;
                            BasicTextFieldKt.BasicTextField(strProviderDetailContent$lambda$49, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag, false, false, textStyleM5813copyp1EtxEg, (KeyboardOptions) null, (KeyboardActions) null, false, 5, 0, none, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) solidColor, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, composer, 905970096, 0, 46296);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            if (list.size() <= 1) {
                                if (StringsKt.isBlank(ModelsProviderDetailKt.ProviderDetailContent$lambda$49(mutableState7)) || z) {
                                    composer.startReplaceGroup(-71990632);
                                    ModelSetupFormKt.ApiKeyNoticeNote(ModelsProviderDetailKt.ProviderDetailContent$lambda$55(mutableState6), "add-key-notice", composer, 48, 0);
                                    composer.endReplaceGroup();
                                } else {
                                    composer.startReplaceGroup(2062994640);
                                    TextKt.m2375Text4IGK_g("1 key ready to add", PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 13, null), mikaColors.getOk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 54, 1572864, 65528);
                                    composer.endReplaceGroup();
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                            composer.startReplaceGroup(2062640279);
                            TextKt.m2375Text4IGK_g(list.size() + " keys detected — all will be added to the rotation pool", PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 13, null), mikaColors.getOk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 48, 1572864, 65528);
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

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                        invoke(composer4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i8) {
                        if ((i8 & 3) == 2 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-686806602, i8, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous> (ModelsProviderDetail.kt:378)");
                        }
                        KeyboardDismissKt.KeyboardDismissArea(null, ComposableLambdaKt.rememberComposableLambda(-1128308110, true, new AnonymousClass1(mikaColors2, list2, z5, mutableState17, mutableState18, mutableState19), composer4, 54), composer4, 48, 1);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer3, 54), ComposableLambdaKt.rememberComposableLambda(1336692949, true, new AnonymousClass14(z4, actions, mutableState17, mutableState2, list2), composer3, 54), ComposableLambdaKt.rememberComposableLambda(-934774796, true, new AnonymousClass15(mutableState2), composer3, 54), null, composer3, 224646, 66);
            } else {
                mikaColors2 = mikaColors;
                i6 = 54;
            }
            composer3.endReplaceGroup();
            if (ProviderDetailContent$lambda$10(mutableState9)) {
                composer3.startReplaceGroup(5004770);
                Object objRememberedValue24 = composer3.rememberedValue();
                if (objRememberedValue24 == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState9;
                    objRememberedValue24 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelsProviderDetailKt.ProviderDetailContent$lambda$61$lambda$60(mutableState);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue24);
                } else {
                    mutableState = mutableState9;
                }
                composer3.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue24, null, ComposableLambdaKt.rememberComposableLambda(-1660436938, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt.ProviderDetailContent.17
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                        invoke(composer4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i8) {
                        if ((i8 & 3) == 2 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1660436938, i8, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous> (ModelsProviderDetail.kt:448)");
                        }
                        TextKt.m2375Text4IGK_g(ModelsCopy.INSTANCE.deleteTitle(ModelsCopy.INSTANCE.providerName(p)), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer3, i6), ComposableLambdaKt.rememberComposableLambda(363062613, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt.ProviderDetailContent.18
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                        invoke(composer4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i8) {
                        if ((i8 & 3) == 2 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(363062613, i8, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous> (ModelsProviderDetail.kt:449)");
                        }
                        TextKt.m2375Text4IGK_g(ModelsCopy.INSTANCE.deleteBody(ui.rolesOf(p), providerDetailActions.getVoiceUsage().invoke(p.getId())), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer3, i6), ComposableLambdaKt.rememberComposableLambda(-1908405132, true, new AnonymousClass19(providerDetailActions, mutableState, mikaColors2), composer3, i6), ComposableLambdaKt.rememberComposableLambda(115094419, true, new AnonymousClass20(mutableState), composer3, i6), null, composer3, 224646, 66);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer3 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ModelsProviderDetailKt.ProviderDetailContent$lambda$62(ui, p, actions, onBack, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final boolean ProviderDetailContent$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailContent$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean ProviderDetailContent$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailContent$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProviderDetailContent$lambda$7(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailContent$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean ProviderDetailContent$lambda$10(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailContent$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String ProviderDetailContent$lambda$13(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean ProviderDetailContent$lambda$16(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailContent$lambda$17(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String ProviderDetailContent$lambda$19(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean ProviderDetailContent$lambda$22(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailContent$lambda$23(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String ProviderDetailContent$lambda$25(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelsProviderDetail.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ ProviderDetailActions $actions;
        final /* synthetic */ MutableState<Boolean> $addingKey$delegate;
        final /* synthetic */ MutableState<Boolean> $budgetSaveFailed$delegate;
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ MutableState<Boolean> $confirmDelete$delegate;
        final /* synthetic */ MutableState<String> $confirmRetest$delegate;
        final /* synthetic */ MutableState<String> $customBudget$delegate;
        final /* synthetic */ MutableState<Boolean> $editingBudget$delegate;
        final /* synthetic */ List<ModelOption> $list;
        final /* synthetic */ Provider $p;
        final /* synthetic */ MutableState<Boolean> $showKeys$delegate;
        final /* synthetic */ ListState $state;
        final /* synthetic */ ModelSetupUi $ui;
        final /* synthetic */ MutableState<String> $using$delegate;

        AnonymousClass1(Provider provider, ModelSetupUi modelSetupUi, ListState listState, ProviderDetailActions providerDetailActions, List<ModelOption> list, MikaColors mikaColors, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5, MutableState<String> mutableState6, MutableState<String> mutableState7, MutableState<Boolean> mutableState8) {
            this.$p = provider;
            this.$ui = modelSetupUi;
            this.$state = listState;
            this.$actions = providerDetailActions;
            this.$list = list;
            this.$c = mikaColors;
            this.$showKeys$delegate = mutableState;
            this.$addingKey$delegate = mutableState2;
            this.$customBudget$delegate = mutableState3;
            this.$budgetSaveFailed$delegate = mutableState4;
            this.$editingBudget$delegate = mutableState5;
            this.$using$delegate = mutableState6;
            this.$confirmRetest$delegate = mutableState7;
            this.$confirmDelete$delegate = mutableState8;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1(MutableState mutableState) {
            ModelsProviderDetailKt.ProviderDetailContent$lambda$8(mutableState, !ModelsProviderDetailKt.ProviderDetailContent$lambda$7(mutableState));
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: ModelsProviderDetail.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ ProviderDetailActions $actions;
            final /* synthetic */ MutableState<Boolean> $addingKey$delegate;
            final /* synthetic */ MikaColors $c;
            final /* synthetic */ List<String> $keys;
            final /* synthetic */ MutableState<Boolean> $showKeys$delegate;

            AnonymousClass4(List<String> list, MutableState<Boolean> mutableState, MikaColors mikaColors, ProviderDetailActions providerDetailActions, MutableState<Boolean> mutableState2) {
                this.$keys = list;
                this.$showKeys$delegate = mutableState;
                this.$c = mikaColors;
                this.$actions = providerDetailActions;
                this.$addingKey$delegate = mutableState2;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(771773703, i, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous>.<anonymous> (ModelsProviderDetail.kt:157)");
                }
                if (this.$keys.isEmpty()) {
                    composer.startReplaceGroup(950496963);
                    RowsKt.m9161ListRowkE2Emc(null, "No key configured", "Add a key to connect this provider", true, 0L, null, null, null, 0L, null, null, 0, null, ComposableSingletons$ModelsProviderDetailKt.INSTANCE.m8720getLambda$236468063$app_release(), composer, 3510, 3072, 8176);
                    composer.endReplaceGroup();
                } else {
                    Composer composer2 = composer;
                    composer2.startReplaceGroup(950808513);
                    List<String> list = this.$keys;
                    MutableState<Boolean> mutableState = this.$showKeys$delegate;
                    MikaColors mikaColors = this.$c;
                    ProviderDetailActions providerDetailActions = this.$actions;
                    int i2 = 0;
                    for (Object obj : list) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        String str3 = (String) obj;
                        if (ModelsProviderDetailKt.ProviderDetailContent$lambda$7(mutableState)) {
                            str2 = str3;
                        } else {
                            if (str3.length() > 14) {
                                str = StringsKt.take(str3, 8) + "…" + StringsKt.takeLast(str3, 4);
                            } else if (str3.length() > 8) {
                                str = StringsKt.take(str3, 4) + "…" + StringsKt.takeLast(str3, 4);
                            } else {
                                str = "••••••••";
                            }
                            str2 = str;
                        }
                        RowsKt.m9161ListRowkE2Emc(null, "Key " + i3, str2, i2 == 0, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(2142139408, true, new ModelsProviderDetailKt$ProviderDetailContent$1$4$1$1(list, mikaColors, providerDetailActions, str3, i2), composer2, 54), composer, 6, 3072, 8176);
                        composer2 = composer;
                        list = list;
                        i2 = i3;
                        providerDetailActions = providerDetailActions;
                        mikaColors = mikaColors;
                        mutableState = mutableState;
                    }
                    composer.endReplaceGroup();
                }
                ImageVector plus = MikaIcons.INSTANCE.getPlus();
                String str4 = this.$keys.isEmpty() ? "Paste your key to connect" : "Add another key to the rotation pool";
                boolean zIsEmpty = this.$keys.isEmpty();
                composer.startReplaceGroup(5004770);
                final MutableState<Boolean> mutableState2 = this.$addingKey$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$1$4$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelsProviderDetailKt.AnonymousClass1.AnonymousClass4.invoke$lambda$2$lambda$1(mutableState2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(plus, "Add API Key", str4, zIsEmpty, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableSingletons$ModelsProviderDetailKt.INSTANCE.m8719getLambda$2060036538$app_release(), composer, 805306422, 3072, 7664);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1(MutableState mutableState) {
                ModelsProviderDetailKt.ProviderDetailContent$lambda$5(mutableState, true);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$1$5, reason: invalid class name */
        /* JADX INFO: compiled from: ModelsProviderDetail.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass5 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $budgetSaveFailed$delegate;
            final /* synthetic */ MutableState<String> $customBudget$delegate;
            final /* synthetic */ MutableState<Boolean> $editingBudget$delegate;
            final /* synthetic */ Provider $p;

            AnonymousClass5(Provider provider, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3) {
                this.$p = provider;
                this.$customBudget$delegate = mutableState;
                this.$budgetSaveFailed$delegate = mutableState2;
                this.$editingBudget$delegate = mutableState3;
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
                    ComposerKt.traceEventStart(1948250946, i, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous>.<anonymous> (ModelsProviderDetail.kt:202)");
                }
                ImageVector clock = MikaIcons.INSTANCE.getClock();
                String strStringResource = StringResources_androidKt.stringResource(R.string.models_daily_token_budget, composer, 0);
                Long dailyTokenBudget = this.$p.getDailyTokenBudget();
                String strStringResource2 = dailyTokenBudget != null ? TokenBudgetDialogKt.tokenBudgetNumber(dailyTokenBudget.longValue()) : null;
                composer.startReplaceGroup(-336577878);
                if (strStringResource2 == null) {
                    strStringResource2 = StringResources_androidKt.stringResource(R.string.settings_token_budget_unlimited, composer, 0);
                }
                String str = strStringResource2;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1224400529);
                boolean zChangedInstance = composer.changedInstance(this.$p);
                final Provider provider = this.$p;
                final MutableState<String> mutableState = this.$customBudget$delegate;
                final MutableState<Boolean> mutableState2 = this.$budgetSaveFailed$delegate;
                final MutableState<Boolean> mutableState3 = this.$editingBudget$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$1$5$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelsProviderDetailKt.AnonymousClass1.AnonymousClass5.invoke$lambda$2$lambda$1(provider, mutableState, mutableState2, mutableState3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(clock, strStringResource, str, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, null, composer, 3078, 0, 15856);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1(Provider provider, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
                Long dailyTokenBudget = provider.getDailyTokenBudget();
                String string = null;
                if (dailyTokenBudget != null) {
                    if (TokenBudgetLimits.INSTANCE.getPRESETS().contains(Long.valueOf(dailyTokenBudget.longValue()))) {
                        dailyTokenBudget = null;
                    }
                    if (dailyTokenBudget != null) {
                        string = dailyTokenBudget.toString();
                    }
                }
                if (string == null) {
                    string = "";
                }
                ModelsProviderDetailKt.ProviderDetailContent$lambda$20(mutableState, string);
                ModelsProviderDetailKt.ProviderDetailContent$lambda$23(mutableState2, false);
                ModelsProviderDetailKt.ProviderDetailContent$lambda$17(mutableState3, true);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$1$7, reason: invalid class name */
        /* JADX INFO: compiled from: ModelsProviderDetail.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass7 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ ProviderDetailActions $actions;
            final /* synthetic */ MikaColors $c;
            final /* synthetic */ List<ModelOption> $list;
            final /* synthetic */ Provider $p;
            final /* synthetic */ ModelSetupUi $ui;
            final /* synthetic */ MutableState<String> $using$delegate;

            AnonymousClass7(List<ModelOption> list, MikaColors mikaColors, ProviderDetailActions providerDetailActions, Provider provider, ModelSetupUi modelSetupUi, MutableState<String> mutableState) {
                this.$list = list;
                this.$c = mikaColors;
                this.$actions = providerDetailActions;
                this.$p = provider;
                this.$ui = modelSetupUi;
                this.$using$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(ModelOption modelOption, MutableState mutableState) {
                ModelsProviderDetailKt.ProviderDetailContent$lambda$26(mutableState, modelOption.getId());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$4$lambda$3(MutableState mutableState, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ModelsProviderDetailKt.ProviderDetailContent$lambda$26(mutableState, it);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1572432597, i, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous>.<anonymous> (ModelsProviderDetail.kt:219)");
                }
                composer.startReplaceGroup(720763850);
                List listTake = CollectionsKt.take(this.$list, 3);
                ModelSetupUi modelSetupUi = this.$ui;
                Provider provider = this.$p;
                final MutableState<String> mutableState = this.$using$delegate;
                int i2 = 0;
                for (Object obj : listTake) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final ModelOption modelOption = (ModelOption) obj;
                    List<ModelRole> listRolesOf = modelSetupUi.rolesOf(provider.getId(), modelOption.getId());
                    boolean z = i2 == 0;
                    composer.startReplaceGroup(-1633490746);
                    boolean zChangedInstance = composer.changedInstance(modelOption);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$1$7$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelsProviderDetailKt.AnonymousClass1.AnonymousClass7.invoke$lambda$2$lambda$1$lambda$0(modelOption, mutableState);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    ModelsAllModelsKt.ModelListRow(modelOption, listRolesOf, z, (Function0) objRememberedValue, composer, 0);
                    i2 = i3;
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(720768377);
                if (this.$list.size() > 3) {
                    RowsKt.m9161ListRowkE2Emc(null, ModelsCopy.INSTANCE.viewAll(this.$list.size()), null, false, this.$c.getAccent(), null, null, null, 0L, this.$actions.getShowAll(), null, 0, null, ComposableSingletons$ModelsProviderDetailKt.INSTANCE.m8716getLambda$1090501947$app_release(), composer, 6, 3072, 7660);
                }
                composer.endReplaceGroup();
                Provider provider2 = this.$p;
                boolean zIsEmpty = this.$list.isEmpty();
                composer.startReplaceGroup(5004770);
                final MutableState<String> mutableState2 = this.$using$delegate;
                Object objRememberedValue2 = composer.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$1$7$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ModelsProviderDetailKt.AnonymousClass1.AnonymousClass7.invoke$lambda$4$lambda$3(mutableState2, (String) obj2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                ModelsRolePickerKt.ManualModel(provider2, null, zIsEmpty, (Function1) objRememberedValue2, composer, 3120);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$6$lambda$5(String str, MutableState mutableState) {
            ModelsProviderDetailKt.ProviderDetailContent$lambda$14(mutableState, str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$1$9, reason: invalid class name */
        /* JADX INFO: compiled from: ModelsProviderDetail.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass9 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MikaColors $c;
            final /* synthetic */ MutableState<Boolean> $confirmDelete$delegate;

            AnonymousClass9(MikaColors mikaColors, MutableState<Boolean> mutableState) {
                this.$c = mikaColors;
                this.$confirmDelete$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                ModelsProviderDetailKt.ProviderDetailContent$lambda$11(mutableState, true);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-422600310, i, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous>.<anonymous> (ModelsProviderDetail.kt:253)");
                }
                ImageVector trash = MikaIcons.INSTANCE.getTrash();
                String delete = ModelsCopy.INSTANCE.getDELETE();
                long bad = this.$c.getBad();
                TileTone tileTone = TileTone.Bad;
                composer.startReplaceGroup(5004770);
                final MutableState<Boolean> mutableState = this.$confirmDelete$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$1$9$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelsProviderDetailKt.AnonymousClass1.AnonymousClass9.invoke$lambda$1$lambda$0(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(trash, delete, null, true, bad, tileTone, null, null, 0L, (Function0) objRememberedValue, null, 0, null, null, composer, 805506054, 0, 15812);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX WARN: Type inference failed for: r12v1 */
        /* JADX WARN: Type inference failed for: r12v5 */
        /* JADX WARN: Type inference failed for: r12v8, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r12v9 */
        public final void invoke(Composer composer, int i) {
            ?? r12;
            String str;
            int i2;
            Composer composer2;
            Modifier modifier;
            int i3;
            int i4;
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1674518923, i, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous> (ModelsProviderDetail.kt:112)");
            }
            String str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
            String str3 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
            String str4 = "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo";
            if (this.$p.getKind() == ProviderConfig.Kind.ChatGpt) {
                composer.startReplaceGroup(452042210);
                RowsKt.GroupLabel(ModelsCopy.INSTANCE.getCONNECTION(), null, composer, 0, 2);
                ModelsAccountsKt.ChatGptConnection(this.$ui, this.$state, this.$actions, composer, 0);
                composer.endReplaceGroup();
                str4 = "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo";
                str3 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                str = "C101@5126L9:Row.kt#2w3rfo";
                i2 = 48;
                composer2 = composer;
                modifier = null;
                i3 = 54;
                i4 = 0;
                r12 = 1;
            } else if (this.$p.getKind() == ProviderConfig.Kind.Xai || Intrinsics.areEqual(this.$p.getSignIn(), ProviderStore.OPENROUTER_SIGN_IN)) {
                r12 = 1;
                str4 = "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo";
                str3 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                str = "C101@5126L9:Row.kt#2w3rfo";
                i2 = 48;
                composer2 = composer;
                modifier = null;
                i3 = 54;
                composer2.startReplaceGroup(452240703);
                i4 = 0;
                RowsKt.GroupLabel(ModelsCopy.INSTANCE.getCONNECTION(), null, composer2, 0, 2);
                ModelsAccountsKt.AccountConnection(this.$ui, this.$p, this.$state, this.$actions, composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(452480674);
                RowsKt.GroupLabel(ModelsCopy.INSTANCE.getCONNECTION(), null, composer, 0, 2);
                final ListState listState = this.$state;
                final Provider provider = this.$p;
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1983796194, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt.ProviderDetailContent.1.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                        invoke(columnScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer3, int i5) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i5 & 17) == 16 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1983796194, i5, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous>.<anonymous> (ModelsProviderDetail.kt:122)");
                        }
                        String status = ModelsCopy.INSTANCE.getSTATUS();
                        final ListState listState2 = listState;
                        RowsKt.m9161ListRowkE2Emc(null, status, null, true, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-793448163, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt.ProviderDetailContent.1.1.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                                invoke(rowScope, composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer4, int i6) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i6 & 17) == 16 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-793448163, i6, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous>.<anonymous>.<anonymous> (ModelsProviderDetail.kt:123)");
                                }
                                ListState listState3 = listState2;
                                if (Intrinsics.areEqual(listState3, ListState.Running.INSTANCE)) {
                                    composer4.startReplaceGroup(2000496697);
                                    RowsKt.RowValue(ModelsCopy.INSTANCE.getLISTING(), null, composer4, 0, 2);
                                    composer4.endReplaceGroup();
                                } else if (listState3 instanceof ListState.Failed) {
                                    composer4.startReplaceGroup(2000499148);
                                    RowsKt.RowValue(ModelsCopy.INSTANCE.getLIST_FAILED(), ValueTone.Bad, composer4, 48, 0);
                                    composer4.endReplaceGroup();
                                } else {
                                    composer4.startReplaceGroup(2000501705);
                                    RowsKt.RowValue(ModelsCopy.INSTANCE.getCONNECTED(), ValueTone.Ok, composer4, 48, 0);
                                    composer4.endReplaceGroup();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer3, 54), composer3, 3078, 3072, 8180);
                        String base_url = ModelsCopy.INSTANCE.getBASE_URL();
                        final Provider provider2 = provider;
                        RowsKt.m9161ListRowkE2Emc(null, base_url, null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1633192724, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt.ProviderDetailContent.1.1.2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                                invoke(rowScope, composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer4, int i6) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i6 & 17) == 16 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1633192724, i6, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous>.<anonymous>.<anonymous> (ModelsProviderDetail.kt:129)");
                                }
                                RowsKt.RowValue(ModelsCopy.INSTANCE.shortUrl(provider2.getBaseUrl()), null, composer4, 0, 2);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer3, 54), composer3, 6, 3072, 8188);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 48, 1);
                ListState listState2 = this.$state;
                ListState.Failed failed = listState2 instanceof ListState.Failed ? (ListState.Failed) listState2 : null;
                composer.startReplaceGroup(1400086521);
                if (failed != null) {
                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(failed.getMessage()), null, this.$c.getBad(), composer, 0, 2);
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                composer.endReplaceGroup();
                List<String> listEmptyList = this.$ui.getProviderKeyMap().get(this.$p.getId());
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                List<String> list = listEmptyList;
                int size = list.size();
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r7, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                MikaColors mikaColors = this.$c;
                final MutableState<Boolean> mutableState = this.$showKeys$delegate;
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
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
                RowsKt.GroupLabel(size != 0 ? size != 1 ? "API Key Pool  ·  " + size + " keys  ·  auto-rotating" : "API Key Pool  ·  1 key" : "API Keys", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0, 0);
                composer.startReplaceGroup(366768681);
                if (list.isEmpty()) {
                    str = "C101@5126L9:Row.kt#2w3rfo";
                } else {
                    String str5 = ModelsProviderDetailKt.ProviderDetailContent$lambda$7(mutableState) ? "Hide Keys" : "Show Keys";
                    long accent = mikaColors.getAccent();
                    long sp = TextUnitKt.getSp(13);
                    FontWeight medium = FontWeight.INSTANCE.getMedium();
                    Modifier.Companion companion = Modifier.INSTANCE;
                    composer.startReplaceGroup(5004770);
                    Object objRememberedValue = composer.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelsProviderDetailKt.AnonymousClass1.invoke$lambda$3$lambda$2$lambda$1(mutableState);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companion, false, null, null, (Function0) objRememberedValue, 7, null);
                    float f = 4;
                    str = "C101@5126L9:Row.kt#2w3rfo";
                    TextKt.m2375Text4IGK_g(str5, TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(modifierM271clickableXHw0xAI$default, 0.0f, Dp.m6302constructorimpl(8), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f), 1, null), "toggle-show-keys"), accent, sp, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199680, 0, 131024);
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer2 = composer;
                i3 = 54;
                r12 = 1;
                i2 = 48;
                modifier = null;
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(771773703, true, new AnonymousClass4(list, this.$showKeys$delegate, this.$c, this.$actions, this.$addingKey$delegate), composer2, 54), composer2, 48, 1);
                if (list.size() > 1) {
                    composer2.startReplaceGroup(456167721);
                    RowsKt.m9157FooterNoteFNF3uiM("Keys rotate automatically. Any key that hits a 429 rate-limit or timeout is skipped until it recovers — zero downtime.", null, 0L, composer, 6, 6);
                    composer.endReplaceGroup();
                } else if (list.size() == 1) {
                    composer2.startReplaceGroup(456354155);
                    RowsKt.m9157FooterNoteFNF3uiM("Add more keys to enable automatic failover rotation.", null, 0L, composer, 6, 6);
                    composer.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(456448333);
                    composer.endReplaceGroup();
                }
                composer.endReplaceGroup();
                i4 = 0;
            }
            SurfacesKt.GroupCard(modifier, ComposableLambdaKt.rememberComposableLambda(1948250946, r12, new AnonymousClass5(this.$p, this.$customBudget$delegate, this.$budgetSaveFailed$delegate, this.$editingBudget$delegate), composer2, i3), composer2, i2, r12);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r12, modifier);
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ProviderDetailActions providerDetailActions = this.$actions;
            ListState listState3 = this.$state;
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, str4);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer2, i2);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, str3);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, i4);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, str2);
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer2.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, -407840262, str);
            RowsKt.GroupLabel(ModelsCopy.INSTANCE.getMODELS(), RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, i4, i4);
            float f2 = 0.0f;
            ControlsKt.BarIconButton(MikaIcons.INSTANCE.getRefresh(), ModelsCopy.INSTANCE.getREFRESH(), providerDetailActions.getRefresh(), false, !Intrinsics.areEqual(listState3, ListState.Running.INSTANCE), false, composer, 6, 40);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SurfacesKt.GroupCard(modifier, ComposableLambdaKt.rememberComposableLambda(-1572432597, r12, new AnonymousClass7(this.$list, this.$c, this.$actions, this.$p, this.$ui, this.$using$delegate), composer2, i3), composer2, i2, r12);
            composer2.startReplaceGroup(1400239726);
            if (!this.$list.isEmpty()) {
                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getMODELS_NOTE(), null, 0L, composer, 0, 6);
            }
            composer.endReplaceGroup();
            boolean zUntested = this.$ui.untested(this.$p);
            List<String> listUnverified = this.$ui.unverified(this.$p);
            if (zUntested) {
                composer2.startReplaceGroup(457973626);
                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getUNTESTED_NOTE(), TestTagKt.testTag(Modifier.INSTANCE, "provider-untested"), this.$c.getWarn(), composer, 48, 0);
                composer.endReplaceGroup();
            } else if (listUnverified.isEmpty()) {
                composer2.startReplaceGroup(458247821);
                composer.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(458122891);
                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.unverifiedNote(listUnverified), TestTagKt.testTag(Modifier.INSTANCE, "provider-unverified"), this.$c.getWarn(), composer, 48, 0);
                composer.endReplaceGroup();
            }
            composer2.startReplaceGroup(1400257089);
            List<String> listUsedChatModels = this.$ui.usedChatModels(this.$p);
            ModelSetupUi modelSetupUi = this.$ui;
            Provider provider2 = this.$p;
            final MutableState<String> mutableState2 = this.$confirmRetest$delegate;
            MikaColors mikaColors2 = this.$c;
            for (final String str6 : listUsedChatModels) {
                ListState listState4 = modelSetupUi.getRetest().get(TuplesKt.to(provider2.getId(), str6));
                String testing = Intrinsics.areEqual(listState4, ListState.Running.INSTANCE) ? ModelSetupCopy.INSTANCE.getTESTING() : UiTextKt.tr(R.string.models_retest_model, str6);
                composer2.startReplaceGroup(-1633490746);
                boolean zChanged = composer2.changed(mutableState2) | composer2.changed(str6);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelsProviderDetailKt.AnonymousClass1.invoke$lambda$8$lambda$6$lambda$5(str6, mutableState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                MikaColors mikaColors3 = mikaColors2;
                MutableState<String> mutableState3 = mutableState2;
                Provider provider3 = provider2;
                ModelSetupUi modelSetupUi2 = modelSetupUi;
                ControlsKt.MikaButton(testing, (Function0) objRememberedValue2, TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f2, r12, modifier), 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(8), 7, null), "provider-retest-" + str6), ButtonKind.Secondary, ButtonSize.Medium, !Intrinsics.areEqual(listState4, ListState.Running.INSTANCE), composer, 27648, 0);
                ListState.Failed failed2 = listState4 instanceof ListState.Failed ? (ListState.Failed) listState4 : null;
                composer2.startReplaceGroup(1400273230);
                if (failed2 != null) {
                    RowsKt.m9157FooterNoteFNF3uiM(failed2.getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "provider-retest-failed"), mikaColors3.getBad(), composer, 48, 0);
                    Unit unit3 = Unit.INSTANCE;
                    Unit unit4 = Unit.INSTANCE;
                }
                composer.endReplaceGroup();
                mikaColors2 = mikaColors3;
                mutableState2 = mutableState3;
                modelSetupUi = modelSetupUi2;
                provider2 = provider3;
                modifier = null;
                f2 = 0.0f;
            }
            composer.endReplaceGroup();
            List<ListedModel> models = this.$p.getModels();
            if (models != null && models.isEmpty() == r12 && !zUntested) {
                composer2.startReplaceGroup(1400280184);
                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getNO_LIST_NOTE(), null, 0L, composer, 0, 6);
                composer.endReplaceGroup();
            } else if (this.$p.getModels() == null && this.$list.isEmpty() && !Intrinsics.areEqual(this.$state, ListState.Running.INSTANCE)) {
                composer2.startReplaceGroup(1400283894);
                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getNOT_LISTED(), null, 0L, composer, 0, 6);
                composer.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(459169389);
                composer.endReplaceGroup();
            }
            SurfacesKt.GroupCard(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), ComposableLambdaKt.rememberComposableLambda(-422600310, r12, new AnonymousClass9(this.$c, this.$confirmDelete$delegate), composer2, 54), composer2, 54, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderDetailContent$lambda$29$lambda$28$lambda$27(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderDetailContent$lambda$33$lambda$32(ProviderDetailActions providerDetailActions, MutableState mutableState, MutableState mutableState2, Long l) {
        if (providerDetailActions.getSetDailyBudget().invoke(l).booleanValue()) {
            ProviderDetailContent$lambda$17(mutableState, false);
        } else {
            ProviderDetailContent$lambda$23(mutableState2, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderDetailContent$lambda$35$lambda$34(MutableState mutableState) {
        ProviderDetailContent$lambda$17(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderDetailContent$lambda$38$lambda$37$lambda$36(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ProviderDetailContent$lambda$40(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ApiKeyText.Notice ProviderDetailContent$lambda$43(MutableState<ApiKeyText.Notice> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderDetailContent$lambda$47$lambda$46(MutableState mutableState) {
        ProviderDetailContent$lambda$2(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$9, reason: invalid class name */
    /* JADX INFO: compiled from: ModelsProviderDetail.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass9 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ ProviderDetailActions $actions;
        final /* synthetic */ boolean $blocked;
        final /* synthetic */ MutableState<Boolean> $changingKey$delegate;
        final /* synthetic */ MutableState<String> $key$delegate;

        AnonymousClass9(boolean z, ProviderDetailActions providerDetailActions, MutableState<String> mutableState, MutableState<Boolean> mutableState2) {
            this.$blocked = z;
            this.$actions = providerDetailActions;
            this.$key$delegate = mutableState;
            this.$changingKey$delegate = mutableState2;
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
                ComposerKt.traceEventStart(286823734, i, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous> (ModelsProviderDetail.kt:341)");
            }
            composer.startReplaceGroup(-1224400529);
            boolean zChanged = composer.changed(this.$blocked) | composer.changed(this.$actions);
            final boolean z = this.$blocked;
            final ProviderDetailActions providerDetailActions = this.$actions;
            final MutableState<String> mutableState = this.$key$delegate;
            final MutableState<Boolean> mutableState2 = this.$changingKey$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$9$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelsProviderDetailKt.AnonymousClass9.invoke$lambda$2$lambda$1(z, providerDetailActions, mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            composer.endReplaceGroup();
            ButtonKt.TextButton(function0, null, (StringsKt.isBlank(ModelsProviderDetailKt.ProviderDetailContent$lambda$40(this.$key$delegate)) || this.$blocked) ? false : true, null, null, null, null, null, null, ComposableSingletons$ModelsProviderDetailKt.INSTANCE.getLambda$975600729$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(boolean z, ProviderDetailActions providerDetailActions, MutableState mutableState, MutableState mutableState2) {
            List<String> keys = KeyPoolManager.INSTANCE.getShared().parseKeys(StringsKt.trim((CharSequence) ModelsProviderDetailKt.ProviderDetailContent$lambda$40(mutableState)).toString());
            if (!z && !keys.isEmpty()) {
                List<String> list = keys;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (!ApiKeyText.INSTANCE.isHeaderLegal((String) it.next())) {
                        }
                    }
                }
                ModelsProviderDetailKt.ProviderDetailContent$lambda$2(mutableState2, false);
                providerDetailActions.getChangeKey().invoke(ModelsProviderDetailKt.ProviderDetailContent$lambda$40(mutableState));
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$10, reason: invalid class name */
    /* JADX INFO: compiled from: ModelsProviderDetail.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass10 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $changingKey$delegate;

        AnonymousClass10(MutableState<Boolean> mutableState) {
            this.$changingKey$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            ModelsProviderDetailKt.ProviderDetailContent$lambda$2(mutableState, false);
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
                ComposerKt.traceEventStart(-1984644011, i, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous> (ModelsProviderDetail.kt:351)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$changingKey$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$10$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelsProviderDetailKt.AnonymousClass10.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$ModelsProviderDetailKt.INSTANCE.m8717getLambda$1295867016$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ProviderDetailContent$lambda$49(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProviderDetailContent$lambda$52(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailContent$lambda$53(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ApiKeyText.Notice ProviderDetailContent$lambda$55(MutableState<ApiKeyText.Notice> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$12, reason: invalid class name */
    /* JADX INFO: compiled from: ModelsProviderDetail.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass12 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ MutableState<String> $newKeyText$delegate;
        final /* synthetic */ MutableState<Boolean> $showAddKey$delegate;

        AnonymousClass12(MikaColors mikaColors, MutableState<String> mutableState, MutableState<Boolean> mutableState2) {
            this.$c = mikaColors;
            this.$newKeyText$delegate = mutableState;
            this.$showAddKey$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableState mutableState) {
            ModelsProviderDetailKt.ProviderDetailContent$lambda$53(mutableState, !ModelsProviderDetailKt.ProviderDetailContent$lambda$52(mutableState));
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1584661143, i, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous> (ModelsProviderDetail.kt:363)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            MikaColors mikaColors = this.$c;
            MutableState<String> mutableState = this.$newKeyText$delegate;
            final MutableState<Boolean> mutableState2 = this.$showAddKey$delegate;
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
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
            TextKt.m2375Text4IGK_g("Add API Key", RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131068);
            composer.startReplaceGroup(262502177);
            if (ModelsProviderDetailKt.ProviderDetailContent$lambda$49(mutableState).length() > 0) {
                String str = ModelsProviderDetailKt.ProviderDetailContent$lambda$52(mutableState2) ? "Hide" : "Show";
                long accent = mikaColors.getAccent();
                long sp = TextUnitKt.getSp(13);
                Modifier.Companion companion = Modifier.INSTANCE;
                composer.startReplaceGroup(5004770);
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$12$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelsProviderDetailKt.AnonymousClass12.invoke$lambda$2$lambda$1$lambda$0(mutableState2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                TextKt.m2375Text4IGK_g(str, PaddingKt.m684paddingVpY3zN4(ClickableKt.m271clickableXHw0xAI$default(companion, false, null, null, (Function0) objRememberedValue, 7, null), Dp.m6302constructorimpl(4), Dp.m6302constructorimpl(2)), accent, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3072, 0, 131056);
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
    public static final Unit ProviderDetailContent$lambda$59$lambda$58(MutableState mutableState) {
        ProviderDetailContent$lambda$5(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$14, reason: invalid class name */
    /* JADX INFO: compiled from: ModelsProviderDetail.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass14 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ ProviderDetailActions $actions;
        final /* synthetic */ MutableState<Boolean> $addingKey$delegate;
        final /* synthetic */ boolean $blocked;
        final /* synthetic */ MutableState<String> $newKeyText$delegate;
        final /* synthetic */ List<String> $parsedAdding;

        AnonymousClass14(boolean z, ProviderDetailActions providerDetailActions, MutableState<String> mutableState, MutableState<Boolean> mutableState2, List<String> list) {
            this.$blocked = z;
            this.$actions = providerDetailActions;
            this.$newKeyText$delegate = mutableState;
            this.$addingKey$delegate = mutableState2;
            this.$parsedAdding = list;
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
                ComposerKt.traceEventStart(1336692949, i, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous> (ModelsProviderDetail.kt:432)");
            }
            composer.startReplaceGroup(-1224400529);
            boolean zChanged = composer.changed(this.$blocked) | composer.changed(this.$actions);
            final boolean z = this.$blocked;
            final ProviderDetailActions providerDetailActions = this.$actions;
            final MutableState<String> mutableState = this.$newKeyText$delegate;
            final MutableState<Boolean> mutableState2 = this.$addingKey$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$14$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelsProviderDetailKt.AnonymousClass14.invoke$lambda$2$lambda$1(z, providerDetailActions, mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            composer.endReplaceGroup();
            boolean z2 = (StringsKt.isBlank(ModelsProviderDetailKt.ProviderDetailContent$lambda$49(this.$newKeyText$delegate)) || this.$blocked) ? false : true;
            final List<String> list = this.$parsedAdding;
            ButtonKt.TextButton(function0, null, z2, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(2025469944, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt.ProviderDetailContent.14.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                    invoke(rowScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope TextButton, Composer composer2, int i2) {
                    String save;
                    Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2025469944, i2, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous>.<anonymous> (ModelsProviderDetail.kt:440)");
                    }
                    if (list.size() > 1) {
                        save = "Add " + list.size() + " Keys";
                    } else {
                        save = ModelsCopy.INSTANCE.getSAVE();
                    }
                    TextKt.m2375Text4IGK_g(save, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, LZMA2Options.DICT_SIZE_MAX, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(boolean z, ProviderDetailActions providerDetailActions, MutableState mutableState, MutableState mutableState2) {
            List<String> keys = KeyPoolManager.INSTANCE.getShared().parseKeys(StringsKt.trim((CharSequence) ModelsProviderDetailKt.ProviderDetailContent$lambda$49(mutableState)).toString());
            if (!z && !keys.isEmpty()) {
                List<String> list = keys;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (!ApiKeyText.INSTANCE.isHeaderLegal((String) it.next())) {
                        }
                    }
                }
                ModelsProviderDetailKt.ProviderDetailContent$lambda$5(mutableState2, false);
                providerDetailActions.getAddKey().invoke(StringsKt.trim((CharSequence) ModelsProviderDetailKt.ProviderDetailContent$lambda$49(mutableState)).toString());
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$15, reason: invalid class name */
    /* JADX INFO: compiled from: ModelsProviderDetail.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass15 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $addingKey$delegate;

        AnonymousClass15(MutableState<Boolean> mutableState) {
            this.$addingKey$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            ModelsProviderDetailKt.ProviderDetailContent$lambda$5(mutableState, false);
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
                ComposerKt.traceEventStart(-934774796, i, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous> (ModelsProviderDetail.kt:442)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$addingKey$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$15$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelsProviderDetailKt.AnonymousClass15.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$ModelsProviderDetailKt.INSTANCE.m8721getLambda$245997801$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderDetailContent$lambda$61$lambda$60(MutableState mutableState) {
        ProviderDetailContent$lambda$11(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$19, reason: invalid class name */
    /* JADX INFO: compiled from: ModelsProviderDetail.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass19 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ ProviderDetailActions $actions;
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ MutableState<Boolean> $confirmDelete$delegate;

        AnonymousClass19(ProviderDetailActions providerDetailActions, MutableState<Boolean> mutableState, MikaColors mikaColors) {
            this.$actions = providerDetailActions;
            this.$confirmDelete$delegate = mutableState;
            this.$c = mikaColors;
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
                ComposerKt.traceEventStart(-1908405132, i, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous> (ModelsProviderDetail.kt:451)");
            }
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$actions);
            final ProviderDetailActions providerDetailActions = this.$actions;
            final MutableState<Boolean> mutableState = this.$confirmDelete$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$19$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelsProviderDetailKt.AnonymousClass19.invoke$lambda$1$lambda$0(providerDetailActions, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "confirm-delete");
            final MikaColors mikaColors = this.$c;
            ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1219628137, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt.ProviderDetailContent.19.2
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
                        ComposerKt.traceEventStart(-1219628137, i2, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous>.<anonymous> (ModelsProviderDetail.kt:454)");
                    }
                    TextKt.m2375Text4IGK_g(ModelsCopy.INSTANCE.getDELETE_CONFIRM(), (Modifier) null, mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131066);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ProviderDetailActions providerDetailActions, MutableState mutableState) {
            ModelsProviderDetailKt.ProviderDetailContent$lambda$11(mutableState, false);
            providerDetailActions.getRemove().invoke();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$20, reason: invalid class name */
    /* JADX INFO: compiled from: ModelsProviderDetail.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass20 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmDelete$delegate;

        AnonymousClass20(MutableState<Boolean> mutableState) {
            this.$confirmDelete$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            ModelsProviderDetailKt.ProviderDetailContent$lambda$11(mutableState, false);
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
                ComposerKt.traceEventStart(115094419, i, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous> (ModelsProviderDetail.kt:456)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$confirmDelete$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$20$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelsProviderDetailKt.AnonymousClass20.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$ModelsProviderDetailKt.INSTANCE.getLambda$803871414$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailContent$lambda$14(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailContent$lambda$20(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailContent$lambda$26(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderDetailContent$lambda$31$lambda$30(MutableState mutableState, MutableState mutableState2, String it) throws IOException {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it;
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        mutableState.setValue(StringsKt.take(sb.toString(), 9));
        ProviderDetailContent$lambda$23(mutableState2, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailContent$lambda$41(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailContent$lambda$44(MutableState<ApiKeyText.Notice> mutableState, ApiKeyText.Notice notice) {
        mutableState.setValue(notice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailContent$lambda$50(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProviderDetailContent$lambda$56(MutableState<ApiKeyText.Notice> mutableState, ApiKeyText.Notice notice) {
        mutableState.setValue(notice);
    }
}
