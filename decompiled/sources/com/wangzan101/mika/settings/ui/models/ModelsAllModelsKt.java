package com.wangzan101.mika.settings.ui.models;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.core.model.OpenAiServiceTier;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.ModelOption;
import com.wangzan101.mika.settings.ModelOptions;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.PagePartsKt;
import com.wangzan101.mika.ui.components.PillTone;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaRadius;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: ModelsAllModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a3\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\n\u001a\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u001a9\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0001¢\u0006\u0002\u0010\u0019\u001a;\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0001¢\u0006\u0002\u0010\u001e\u001a-\u0010\u001f\u001a\u00020\u00012\b\u0010 \u001a\u0004\u0018\u00010!2\u0014\u0010\"\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010!\u0012\u0004\u0012\u00020\u00170#H\u0003¢\u0006\u0002\u0010$\u001a\u0017\u0010%\u001a\u00020\u001c2\b\u0010&\u001a\u0004\u0018\u00010!H\u0003¢\u0006\u0002\u0010'¨\u0006(²\u0006\n\u0010)\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\f\u0010*\u001a\u0004\u0018\u00010\u001cX\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\u0017X\u008a\u008e\u0002"}, d2 = {"AllModelsContent", "", "ui", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/settings/Provider;", "actions", "Lcom/wangzan101/mika/settings/ui/models/ProviderDetailActions;", "onBack", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;Lcom/wangzan101/mika/settings/Provider;Lcom/wangzan101/mika/settings/ui/models/ProviderDetailActions;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "rowShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "i", "", "n", "ModelListRow", "o", "Lcom/wangzan101/mika/settings/ModelOption;", "roles", "", "Lcom/wangzan101/mika/core/model/ModelRole;", "first", "", "onClick", "(Lcom/wangzan101/mika/settings/ModelOption;Ljava/util/List;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "UseAsSheet", ProviderStore.USE_MODEL, "", "onDismiss", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;Lcom/wangzan101/mika/settings/Provider;Ljava/lang/String;Lcom/wangzan101/mika/settings/ui/models/ProviderDetailActions;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ModelSpeedControl", UiStates.SELECTED, "Lcom/wangzan101/mika/core/model/OpenAiServiceTier;", "onSelect", "Lkotlin/Function1;", "(Lcom/wangzan101/mika/core/model/OpenAiServiceTier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "serviceTierLabel", "tier", "(Lcom/wangzan101/mika/core/model/OpenAiServiceTier;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "app_release", "filter", "using", AbstractCircuitBreaker.PROPERTY_NAME, "saveFailed"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ModelsAllModelsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AllModelsContent$lambda$11(ModelSetupUi modelSetupUi, Provider provider, ProviderDetailActions providerDetailActions, Function0 function0, int i, Composer composer, int i2) {
        AllModelsContent(modelSetupUi, provider, providerDetailActions, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelListRow$lambda$17(ModelOption modelOption, List list, boolean z, Function0 function0, int i, Composer composer, int i2) {
        ModelListRow(modelOption, list, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelSpeedControl$lambda$31(OpenAiServiceTier openAiServiceTier, Function1 function1, int i, Composer composer, int i2) {
        ModelSpeedControl(openAiServiceTier, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UseAsSheet$lambda$20(ModelSetupUi modelSetupUi, Provider provider, String str, ProviderDetailActions providerDetailActions, Function0 function0, int i, Composer composer, int i2) {
        UseAsSheet(modelSetupUi, provider, str, providerDetailActions, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void AllModelsContent(final ModelSetupUi ui, final Provider p, final ProviderDetailActions actions, final Function0<Unit> onBack, Composer composer, final int i) {
        Composer composer2;
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-899027615);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(ui) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(p) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(actions) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-899027615, i3, -1, "com.wangzan101.mika.settings.ui.models.AllModelsContent (ModelsAllModels.kt:75)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Object[] objArr = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelsAllModelsKt.AllModelsContent$lambda$1$lambda$0();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            ListState listState = ui.getListing().get(p.getId());
            List<ModelOption> listSortedOptions = ui.sortedOptions(p);
            String string = StringsKt.trim((CharSequence) AllModelsContent$lambda$2(mutableState)).toString();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSortedOptions) {
                ModelOption modelOption = (ModelOption) obj;
                String str = string;
                if (str.length() == 0 || StringsKt.contains((CharSequence) modelOption.getId(), (CharSequence) str, true)) {
                    arrayList.add(obj);
                }
            }
            composer2 = composerStartRestartGroup;
            SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(1925777695, true, new AnonymousClass1(p, onBack, listState, colors, arrayList, ui, string, listSortedOptions, actions, mutableState, mutableState2), composer2, 54), composer2, 48, 1);
            String strAllModelsContent$lambda$5 = AllModelsContent$lambda$5(mutableState2);
            if (strAllModelsContent$lambda$5 != null) {
                composer2.startReplaceGroup(5004770);
                Object objRememberedValue3 = composer2.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelsAllModelsKt.AllModelsContent$lambda$10$lambda$9$lambda$8(mutableState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue3);
                }
                composer2.endReplaceGroup();
                UseAsSheet(ui, p, strAllModelsContent$lambda$5, actions, (Function0) objRememberedValue3, composer2, (i3 & 14) | CpioConstants.C_ISBLK | (i3 & 112) | ((i3 << 3) & 7168));
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ModelsAllModelsKt.AllModelsContent$lambda$11(ui, p, actions, onBack, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState AllModelsContent$lambda$1$lambda$0() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AllModelsContent$lambda$2(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AllModelsContent$lambda$5(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$AllModelsContent$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelsAllModels.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<BoxScope, Composer, Integer, Unit> {
        final /* synthetic */ ProviderDetailActions $actions;
        final /* synthetic */ List<ModelOption> $all;
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ MutableState<String> $filter$delegate;
        final /* synthetic */ Function0<Unit> $onBack;
        final /* synthetic */ Provider $p;
        final /* synthetic */ String $q;
        final /* synthetic */ List<ModelOption> $shown;
        final /* synthetic */ ListState $state;
        final /* synthetic */ ModelSetupUi $ui;
        final /* synthetic */ MutableState<String> $using$delegate;

        AnonymousClass1(Provider provider, Function0<Unit> function0, ListState listState, MikaColors mikaColors, List<ModelOption> list, ModelSetupUi modelSetupUi, String str, List<ModelOption> list2, ProviderDetailActions providerDetailActions, MutableState<String> mutableState, MutableState<String> mutableState2) {
            this.$p = provider;
            this.$onBack = function0;
            this.$state = listState;
            this.$c = mikaColors;
            this.$shown = list;
            this.$ui = modelSetupUi;
            this.$q = str;
            this.$all = list2;
            this.$actions = providerDetailActions;
            this.$filter$delegate = mutableState;
            this.$using$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer, Integer num) {
            invoke(boxScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$2$lambda$1$lambda$0(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ModelsAllModelsKt.AllModelsContent$lambda$3(mutableState, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8$lambda$7(final List list, final MikaColors mikaColors, final ModelSetupUi modelSetupUi, final Provider provider, final MutableState mutableState, final String str, final List list2, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            final Function2 function2 = new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$AllModelsContent$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ModelsAllModelsKt.AnonymousClass1.invoke$lambda$9$lambda$8$lambda$7$lambda$3(((Integer) obj).intValue(), (ModelOption) obj2);
                }
            };
            LazyColumn.items(list.size(), new Function1<Integer, Object>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$AllModelsContent$1$invoke$lambda$9$lambda$8$lambda$7$$inlined$itemsIndexed$default$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int i) {
                    return function2.invoke(Integer.valueOf(i), list.get(i));
                }
            }, new Function1<Integer, Object>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$AllModelsContent$1$invoke$lambda$9$lambda$8$lambda$7$$inlined$itemsIndexed$default$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int i) {
                    list.get(i);
                    return null;
                }
            }, ComposableLambdaKt.composableLambdaInstance(-1091073711, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$AllModelsContent$1$invoke$lambda$9$lambda$8$lambda$7$$inlined$itemsIndexed$default$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                    invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                    int i3;
                    ComposerKt.sourceInformation(composer, "C188@8866L26:LazyDsl.kt#428nma");
                    if ((i2 & 6) == 0) {
                        i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                    } else {
                        i3 = i2;
                    }
                    if ((i2 & 48) == 0) {
                        i3 |= composer.changed(i) ? 32 : 16;
                    }
                    if ((i3 & 147) == 146 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1091073711, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
                    }
                    final ModelOption modelOption = (ModelOption) list.get(i);
                    composer.startReplaceGroup(507976571);
                    Modifier modifierM238backgroundbw27NRU$default = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ModelsAllModelsKt.rowShape(i, list.size())), mikaColors.getSurface(), null, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM238backgroundbw27NRU$default);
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
                    List<ModelRole> listRolesOf = modelSetupUi.rolesOf(provider.getId(), modelOption.getId());
                    boolean z = i == 0;
                    composer.startReplaceGroup(-1633490746);
                    boolean zChangedInstance = composer.changedInstance(modelOption);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        final MutableState mutableState2 = mutableState;
                        objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$AllModelsContent$1$1$3$1$2$1$1$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                mutableState2.setValue(modelOption.getId());
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    ModelsAllModelsKt.ModelListRow(modelOption, listRolesOf, z, (Function0) objRememberedValue, composer, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1360751959, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$AllModelsContent$1$1$3$1$3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$AllModelsContent$1$1$3$1$3$1, reason: invalid class name */
                /* JADX INFO: compiled from: ModelsAllModels.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Provider $p;
                    final /* synthetic */ MutableState<String> $using$delegate;

                    AnonymousClass1(Provider provider, MutableState<String> mutableState) {
                        this.$p = provider;
                        this.$using$delegate = mutableState;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        mutableState.setValue(it);
                        return Unit.INSTANCE;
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
                            ComposerKt.traceEventStart(1954361276, i, -1, "com.wangzan101.mika.settings.ui.models.AllModelsContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelsAllModels.kt:107)");
                        }
                        Provider provider = this.$p;
                        composer.startReplaceGroup(5004770);
                        final MutableState<String> mutableState = this.$using$delegate;
                        Object objRememberedValue = composer.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x003d: CONSTRUCTOR (r9v6 'objRememberedValue' java.lang.Object) = (r8v1 'mutableState' androidx.compose.runtime.MutableState<java.lang.String> A[DONT_INLINE]) A[MD:(androidx.compose.runtime.MutableState):void (m)] (LINE:108) call: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$AllModelsContent$1$1$3$1$3$1$$ExternalSyntheticLambda0.<init>(androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$AllModelsContent$1$1$3$1$3.1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void, file: classes4.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$AllModelsContent$1$1$3$1$3$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                	... 25 more
                                */
                            /*
                                this = this;
                                java.lang.String r0 = "$this$GroupCard"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                                r9 = r11 & 17
                                r0 = 16
                                if (r9 != r0) goto L16
                                boolean r9 = r10.getSkipping()
                                if (r9 != 0) goto L12
                                goto L16
                            L12:
                                r10.skipToGroupEnd()
                                goto L5a
                            L16:
                                boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                if (r9 == 0) goto L25
                                r9 = -1
                                java.lang.String r0 = "com.wangzan101.mika.settings.ui.models.AllModelsContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelsAllModels.kt:107)"
                                r1 = 1954361276(0x747d2fbc, float:8.0237993E31)
                                androidx.compose.runtime.ComposerKt.traceEventStart(r1, r11, r9, r0)
                            L25:
                                com.wangzan101.mika.settings.Provider r2 = r8.$p
                                r9 = 5004770(0x4c5de2, float:7.013177E-39)
                                r10.startReplaceGroup(r9)
                                androidx.compose.runtime.MutableState<java.lang.String> r8 = r8.$using$delegate
                                java.lang.Object r9 = r10.rememberedValue()
                                androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.INSTANCE
                                java.lang.Object r11 = r11.getEmpty()
                                if (r9 != r11) goto L43
                                com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$AllModelsContent$1$1$3$1$3$1$$ExternalSyntheticLambda0 r9 = new com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$AllModelsContent$1$1$3$1$3$1$$ExternalSyntheticLambda0
                                r9.<init>(r8)
                                r10.updateRememberedValue(r9)
                            L43:
                                r5 = r9
                                kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
                                r10.endReplaceGroup()
                                r7 = 3504(0xdb0, float:4.91E-42)
                                r3 = 0
                                r4 = 1
                                r6 = r10
                                com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt.ManualModel(r2, r3, r4, r5, r6, r7)
                                boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                if (r8 == 0) goto L5a
                                androidx.compose.runtime.ComposerKt.traceEventEnd()
                            L5a:
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$AllModelsContent$1$1$3$1$3.AnonymousClass1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                        }
                    }

                    public final void invoke(LazyItemScope item, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(item, "$this$item");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1360751959, i, -1, "com.wangzan101.mika.settings.ui.models.AllModelsContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelsAllModels.kt:103)");
                        }
                        RowsKt.m9157FooterNoteFNF3uiM((str.length() <= 0 || !list.isEmpty()) ? ModelsCopy.INSTANCE.allModelsNote(list2.size()) : ModelsCopy.INSTANCE.getNO_MATCH(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(10), 0.0f, 0.0f, 13, null), 0L, composer, 48, 4);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1954361276, true, new AnonymousClass1(provider, mutableState), composer, 54), composer, 48, 1);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 3, null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Object invoke$lambda$9$lambda$8$lambda$7$lambda$3(int i, ModelOption o) {
                Intrinsics.checkNotNullParameter(o, "o");
                return o.getId();
            }

            public final void invoke(BoxScope PageBackground, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(PageBackground, "$this$PageBackground");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1925777695, i, -1, "com.wangzan101.mika.settings.ui.models.AllModelsContent.<anonymous> (ModelsAllModels.kt:84)");
                }
                Modifier modifierWindowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, composer, 6)), WindowInsets_androidKt.getIme(WindowInsets.INSTANCE, composer, 6));
                final Provider provider = this.$p;
                Function0<Unit> function0 = this.$onBack;
                final ListState listState = this.$state;
                final MikaColors mikaColors = this.$c;
                final List<ModelOption> list = this.$shown;
                final ModelSetupUi modelSetupUi = this.$ui;
                final String str = this.$q;
                final List<ModelOption> list2 = this.$all;
                final ProviderDetailActions providerDetailActions = this.$actions;
                final MutableState<String> mutableState = this.$filter$delegate;
                final MutableState<String> mutableState2 = this.$using$delegate;
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierWindowInsetsPadding);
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
                ControlsKt.m9138TopBar6oU6zVQ(ModelsCopy.INSTANCE.allModelsTitle(ModelsCopy.INSTANCE.providerName(provider)), MikaIcons.INSTANCE.getBack(), function0, StringResources_androidKt.stringResource(R.string.back, composer, 0), false, ComposableLambdaKt.rememberComposableLambda(-1349881267, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$AllModelsContent$1$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope TopBar, Composer composer2, int i2) {
                        Intrinsics.checkNotNullParameter(TopBar, "$this$TopBar");
                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1349881267, i2, -1, "com.wangzan101.mika.settings.ui.models.AllModelsContent.<anonymous>.<anonymous>.<anonymous> (ModelsAllModels.kt:86)");
                        }
                        ControlsKt.BarIconButton(MikaIcons.INSTANCE.getRefresh(), ModelsCopy.INSTANCE.getREFRESH(), providerDetailActions.getRefresh(), false, !Intrinsics.areEqual(listState, ListState.Running.INSTANCE), false, composer2, 6, 40);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), null, 0L, 0L, null, composer, 196656, 976);
                float f = 16;
                Modifier modifierM686paddingqDBjuR0 = PaddingKt.m686paddingqDBjuR0(Modifier.INSTANCE, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(4), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(10));
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
                String strAllModelsContent$lambda$2 = ModelsAllModelsKt.AllModelsContent$lambda$2(mutableState);
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(mutableState);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$AllModelsContent$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ModelsAllModelsKt.AnonymousClass1.invoke$lambda$9$lambda$2$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                PagePartsKt.SearchField(strAllModelsContent$lambda$2, (Function1) objRememberedValue, ModelsCopy.INSTANCE.getFILTER_HINT(), TestTagKt.testTag(Modifier.INSTANCE, "all-models-filter"), null, composer, 3072, 16);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                    composer.startReplaceGroup(597012147);
                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composer, 0, 6);
                    composer.endReplaceGroup();
                } else if (listState instanceof ListState.Failed) {
                    composer.startReplaceGroup(597014420);
                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState).getMessage()), null, mikaColors.getBad(), composer, 0, 2);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(597017177);
                    composer.endReplaceGroup();
                }
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                PaddingValues paddingValuesM680PaddingValuesa9UjIt4$default = PaddingKt.m680PaddingValuesa9UjIt4$default(Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(24), 2, null);
                composer.startReplaceGroup(-1224400529);
                boolean zChangedInstance = composer.changedInstance(list) | composer.changed(mikaColors) | composer.changedInstance(modelSetupUi) | composer.changedInstance(provider) | composer.changed(str) | composer.changedInstance(list2);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    Object obj = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$AllModelsContent$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ModelsAllModelsKt.AnonymousClass1.invoke$lambda$9$lambda$8$lambda$7(list, mikaColors, modelSetupUi, provider, mutableState2, str, list2, (LazyListScope) obj2);
                        }
                    };
                    composer.updateRememberedValue(obj);
                    objRememberedValue2 = obj;
                }
                composer.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierFillMaxWidth$default, null, paddingValuesM680PaddingValuesa9UjIt4$default, false, null, null, null, false, (Function1) objRememberedValue2, composer, 384, 250);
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
        public static final Unit AllModelsContent$lambda$10$lambda$9$lambda$8(MutableState mutableState) {
            mutableState.setValue(null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final RoundedCornerShape rowShape(int i, int i2) {
            float fM9231getCardD9Ej5fM = MikaRadius.INSTANCE.m9231getCardD9Ej5fM();
            float fM6302constructorimpl = i == 0 ? fM9231getCardD9Ej5fM : Dp.m6302constructorimpl(0);
            float fM6302constructorimpl2 = i == 0 ? fM9231getCardD9Ej5fM : Dp.m6302constructorimpl(0);
            int i3 = i2 - 1;
            float fM6302constructorimpl3 = i == i3 ? fM9231getCardD9Ej5fM : Dp.m6302constructorimpl(0);
            if (i != i3) {
                fM9231getCardD9Ej5fM = Dp.m6302constructorimpl(0);
            }
            return RoundedCornerShapeKt.m967RoundedCornerShapea9UjIt4(fM6302constructorimpl, fM6302constructorimpl2, fM9231getCardD9Ej5fM, fM6302constructorimpl3);
        }

        public static final void ModelListRow(final ModelOption o, final List<? extends ModelRole> roles, final boolean z, final Function0<Unit> onClick, Composer composer, final int i) {
            int i2;
            Composer composer2;
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(roles, "roles");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            Composer composerStartRestartGroup = composer.startRestartGroup(1989470296);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changedInstance(o) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(roles) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(onClick) ? 2048 : 1024;
            }
            if ((i2 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1989470296, i2, -1, "com.wangzan101.mika.settings.ui.models.ModelListRow (ModelsAllModels.kt:124)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(418691633);
                if (!z) {
                    RowsKt.m9158HairlinekHDZbjc(Dp.m6302constructorimpl(16), composerStartRestartGroup, 6, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(TestTagKt.testTag(ClickableKt.m271clickableXHw0xAI$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, null, null, onClick, 7, null), "model-" + o.getId()), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(11));
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM684paddingVpY3zN4);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                Modifier modifierWeight$default = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor3);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                TextKt.m2375Text4IGK_g(o.getId(), (Modifier) null, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, ModelContextControlsKt.getModelIdStyle(), composerStartRestartGroup, 0, 1575984, 55290);
                Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor4);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM3335constructorimpl4 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                composer2 = composerStartRestartGroup;
                int i3 = 0;
                ModelContextControlsKt.Tags(o, false, false, composerStartRestartGroup, (i2 & 14) | 384, 2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.startReplaceGroup(528472210);
                Iterator<T> it = roles.iterator();
                while (it.hasNext()) {
                    ControlsKt.StatusPill(ModelsCopy.INSTANCE.roleName((ModelRole) it.next()), PillTone.Accent, null, composer2, 48, 4);
                    i3 = i3;
                }
                composer2.endReplaceGroup();
                RowsKt.RowChevron(composer2, i3);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ModelsAllModelsKt.ModelListRow$lambda$17(o, roles, z, onClick, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        public static final void UseAsSheet(final ModelSetupUi ui, final Provider p, final String model, final ProviderDetailActions actions, final Function0<Unit> onDismiss, Composer composer, final int i) {
            int i2;
            Object next;
            Composer composer2;
            Intrinsics.checkNotNullParameter(ui, "ui");
            Intrinsics.checkNotNullParameter(p, "p");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(actions, "actions");
            Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
            Composer composerStartRestartGroup = composer.startRestartGroup(-1844888428);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changedInstance(ui) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(p) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= composerStartRestartGroup.changed(model) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i2 |= composerStartRestartGroup.changed(actions) ? 2048 : 1024;
            }
            if ((i & CpioConstants.C_ISBLK) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(onDismiss) ? 16384 : 8192;
            }
            int i3 = i2;
            if ((i3 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1844888428, i3, -1, "com.wangzan101.mika.settings.ui.models.UseAsSheet (ModelsAllModels.kt:147)");
                }
                MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                Iterator<T> it = ui.options(p).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((ModelOption) next).getId(), model));
                ModelOption modelOption = (ModelOption) next;
                boolean z = modelOption != null;
                ListState listState = ui.getManualPick().get(p.getId());
                boolean zAreEqual = Intrinsics.areEqual(listState, ListState.Running.INSTANCE);
                String id = p.getId();
                composerStartRestartGroup.startReplaceGroup(5004770);
                boolean z2 = (i3 & 7168) == 2048;
                ModelsAllModelsKt$UseAsSheet$1$1 modelsAllModelsKt$UseAsSheet$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (z2 || modelsAllModelsKt$UseAsSheet$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    modelsAllModelsKt$UseAsSheet$1$1RememberedValue = new ModelsAllModelsKt$UseAsSheet$1$1(actions, null);
                    composerStartRestartGroup.updateRememberedValue(modelsAllModelsKt$UseAsSheet$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(id, model, (Function2) modelsAllModelsKt$UseAsSheet$1$1RememberedValue, composerStartRestartGroup, (i3 >> 3) & 112);
                composer2 = composerStartRestartGroup;
                ModalBottomSheetKt.m1924ModalBottomSheetdYc4hso(onDismiss, null, ModalBottomSheetKt.rememberModalBottomSheetState(true, null, composerStartRestartGroup, 6, 2), 0.0f, MikaShapes.INSTANCE.getSheetTop(), colors.getSurface(), 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1051154767, true, new C16892(colors, model, p, z, zAreEqual, listState, modelOption, actions, onDismiss, ui), composer2, 54), composer2, ((i3 >> 12) & 14) | CpioConstants.C_ISBLK, 384, 4042);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ModelsAllModelsKt.UseAsSheet$lambda$20(ui, p, model, actions, onDismiss, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$UseAsSheet$2, reason: invalid class name and case insensitive filesystem */
        /* JADX INFO: compiled from: ModelsAllModels.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C16892 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ ProviderDetailActions $actions;
            final /* synthetic */ MikaColors $c;
            final /* synthetic */ boolean $chatCapable;
            final /* synthetic */ String $model;
            final /* synthetic */ Function0<Unit> $onDismiss;
            final /* synthetic */ ModelOption $option;
            final /* synthetic */ Provider $p;
            final /* synthetic */ ListState $pick;
            final /* synthetic */ boolean $running;
            final /* synthetic */ ModelSetupUi $ui;

            C16892(MikaColors mikaColors, String str, Provider provider, boolean z, boolean z2, ListState listState, ModelOption modelOption, ProviderDetailActions providerDetailActions, Function0<Unit> function0, ModelSetupUi modelSetupUi) {
                this.$c = mikaColors;
                this.$model = str;
                this.$p = provider;
                this.$chatCapable = z;
                this.$running = z2;
                this.$pick = listState;
                this.$option = modelOption;
                this.$actions = providerDetailActions;
                this.$onDismiss = function0;
                this.$ui = modelSetupUi;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$6$lambda$2$lambda$1$lambda$0(ProviderDetailActions providerDetailActions, ModelRole modelRole, String str, Function0 function0) {
                providerDetailActions.getUse().invoke(modelRole, str, function0);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean invoke$lambda$6$lambda$5$lambda$4(ProviderDetailActions providerDetailActions, String str, OpenAiServiceTier openAiServiceTier) {
                return providerDetailActions.getSetServiceTier().invoke(str, openAiServiceTier).booleanValue();
            }

            public final void invoke(ColumnScope ModalBottomSheet, Composer composer, int i) {
                String str;
                Composer composer2;
                ProviderDetailActions providerDetailActions;
                Function0<Unit> function0;
                ModelSetupUi modelSetupUi;
                ProviderDetailActions providerDetailActions2;
                String str2;
                Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1051154767, i, -1, "com.wangzan101.mika.settings.ui.models.UseAsSheet.<anonymous> (ModelsAllModels.kt:156)");
                }
                Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(ScrollKt.verticalScroll$default(WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null)), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null), 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(8), 7, null), "use-as");
                MikaColors mikaColors = this.$c;
                String str3 = this.$model;
                Provider provider = this.$p;
                boolean z = this.$chatCapable;
                boolean z2 = this.$running;
                ListState listState = this.$pick;
                ModelOption modelOption = this.$option;
                ProviderDetailActions providerDetailActions3 = this.$actions;
                Function0<Unit> function1 = this.$onDismiss;
                ModelSetupUi modelSetupUi2 = this.$ui;
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
                float f = 16;
                ProviderDetailActions providerDetailActions4 = providerDetailActions3;
                String str4 = str3;
                Function0<Unit> function2 = function1;
                ModelSetupUi modelSetupUi3 = modelSetupUi2;
                TextKt.m2375Text4IGK_g(str4, PaddingKt.m685paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f), 0.0f, 2, null), mikaColors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, ModelContextControlsKt.getModelIdStyle(), composer, 48, 1575984, 55288);
                TextKt.m2375Text4IGK_g(ModelsCopy.INSTANCE.useAsSubtitle(ModelsCopy.INSTANCE.providerName(provider)), PaddingKt.m686paddingqDBjuR0(Modifier.INSTANCE, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(2), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(6)), mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 0, 1572864, 65528);
                if (z) {
                    composer2 = composer;
                    composer2.startReplaceGroup(840903473);
                    int i2 = 0;
                    for (ModelRole modelRole : ModelRole.getEntries()) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        final ModelRole modelRole2 = modelRole;
                        final String str5 = str4;
                        ModelSetupUi modelSetupUi4 = modelSetupUi3;
                        boolean zPicked = modelSetupUi4.picked(modelRole2, provider.getId(), str5);
                        String strRoleName = ModelsCopy.INSTANCE.roleName(modelRole2);
                        boolean z3 = i2 == 0;
                        boolean z4 = !z2;
                        ModelsCopy modelsCopy = ModelsCopy.INSTANCE;
                        String in_use = zPicked ? modelsCopy.getIN_USE() : modelsCopy.roleWhat(modelRole2);
                        Modifier.Companion companion = Modifier.INSTANCE;
                        String lowerCase = modelRole2.name().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        Modifier modifierTestTag2 = TestTagKt.testTag(companion, "model-use-" + lowerCase);
                        composer2.startReplaceGroup(-1224400529);
                        final ProviderDetailActions providerDetailActions5 = providerDetailActions4;
                        final Function0<Unit> function3 = function2;
                        boolean zChanged = composer2.changed(providerDetailActions5) | composer2.changed(modelRole2.ordinal()) | composer2.changed(str5) | composer2.changed(function3);
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$UseAsSheet$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ModelsAllModelsKt.C16892.invoke$lambda$6$lambda$2$lambda$1$lambda$0(providerDetailActions5, modelRole2, str5, function3);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        RowsKt.RadioRow(strRoleName, zPicked, (Function0) objRememberedValue, in_use, z3, z4, null, null, modifierTestTag2, null, null, composer, 0, 0, 1728);
                        i2 = i3;
                        function2 = function3;
                        providerDetailActions4 = providerDetailActions5;
                        modelSetupUi3 = modelSetupUi4;
                        str4 = str5;
                    }
                    str = str4;
                    providerDetailActions = providerDetailActions4;
                    function0 = function2;
                    modelSetupUi = modelSetupUi3;
                    composer.endReplaceGroup();
                } else {
                    str = str4;
                    composer2 = composer;
                    providerDetailActions = providerDetailActions4;
                    function0 = function2;
                    modelSetupUi = modelSetupUi3;
                    composer2.startReplaceGroup(841458745);
                    RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.model_not_chat_capable, new Object[0]), TestTagKt.testTag(Modifier.INSTANCE, "use-as-not-chat-capable"), 0L, composer, 48, 4);
                    composer.endReplaceGroup();
                }
                if (z2) {
                    composer2.startReplaceGroup(-1496869855);
                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.getTESTING(), TestTagKt.testTag(Modifier.INSTANCE, "use-as-testing"), 0L, composer, 48, 4);
                    composer.endReplaceGroup();
                } else if (listState instanceof ListState.Failed) {
                    composer2.startReplaceGroup(-1496866171);
                    RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "use-as-failed"), mikaColors.getBad(), composer, 48, 0);
                    composer.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(841873959);
                    composer.endReplaceGroup();
                }
                composer2.startReplaceGroup(-1496862325);
                if (modelOption == null) {
                    providerDetailActions2 = providerDetailActions;
                    str2 = str;
                } else {
                    String str6 = str;
                    boolean zContains = modelSetupUi.rolesOf(provider.getId(), str6).contains(ModelRole.Vision);
                    ProviderDetailActions providerDetailActions6 = providerDetailActions;
                    providerDetailActions2 = providerDetailActions6;
                    str2 = str6;
                    RowsKt.m9161ListRowkE2Emc(null, ModelsCopy.INSTANCE.getSEES_IMAGES(), ModelsCopy.INSTANCE.seesNote(modelOption, zContains), false, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1388679796, true, new ModelsAllModelsKt$UseAsSheet$2$1$2$1(ModelOptions.INSTANCE.seesImages(modelOption.getCapabilities().getVision(), modelOption.getVisionByUser(), zContains), providerDetailActions6, str6), composer2, 54), composer, 6, 3072, 8184);
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1496848373);
                final String str7 = str2;
                if (Provider.supportsServiceTier$default(provider, str7, null, 2, null)) {
                    OpenAiServiceTier openAiServiceTier = provider.getServiceTiers().get(str7);
                    composer.startReplaceGroup(-1633490746);
                    final ProviderDetailActions providerDetailActions7 = providerDetailActions2;
                    boolean zChanged2 = composer.changed(providerDetailActions7) | composer.changed(str7);
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$UseAsSheet$2$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(ModelsAllModelsKt.C16892.invoke$lambda$6$lambda$5$lambda$4(providerDetailActions7, str7, (OpenAiServiceTier) obj));
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    }
                    composer.endReplaceGroup();
                    ModelsAllModelsKt.ModelSpeedControl(openAiServiceTier, (Function1) objRememberedValue2, composer, 0);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(null, ModelSetupCopy.INSTANCE.getCANCEL(), null, false, mikaColors.getInk2(), null, null, null, 0L, function0, null, 0, null, null, composer, 6, 0, 15852);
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
        public static final void ModelSpeedControl(final OpenAiServiceTier openAiServiceTier, final Function1<? super OpenAiServiceTier, Boolean> function1, Composer composer, final int i) {
            int i2;
            Composer composer2;
            final MutableState mutableState;
            Composer composerStartRestartGroup = composer.startRestartGroup(768633592);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(openAiServiceTier == null ? -1 : openAiServiceTier.ordinal()) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
            }
            if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(768633592, i2, -1, "com.wangzan101.mika.settings.ui.models.ModelSpeedControl (ModelsAllModels.kt:193)");
                }
                composerStartRestartGroup.startReplaceGroup(1849434622);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final MutableState mutableState2 = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final MutableState mutableState3 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                final String strStringResource = StringResources_androidKt.stringResource(R.string.models_response_speed, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelsAllModelsKt.ModelSpeedControl$lambda$28$lambda$27(mutableState3, mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(null, strStringResource, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue3, TestTagKt.testTag(Modifier.INSTANCE, "model-response-speed"), 0, null, ComposableLambdaKt.rememberComposableLambda(2012942071, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt.ModelSpeedControl.2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                        invoke(rowScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer3, int i3) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i3 & 17) == 16 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2012942071, i3, -1, "com.wangzan101.mika.settings.ui.models.ModelSpeedControl.<anonymous> (ModelsAllModels.kt:201)");
                        }
                        RowsKt.RowValue(ModelsAllModelsKt.serviceTierLabel(openAiServiceTier, composer3, 0), null, composer3, 0, 2);
                        RowsKt.RowChevron(composer3, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306374, 3078, 6652);
                if (ModelSpeedControl$lambda$22(mutableState2)) {
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(5004770);
                    Object objRememberedValue4 = composer2.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        mutableState = mutableState2;
                        objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelsAllModelsKt.ModelSpeedControl$lambda$30$lambda$29(mutableState);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue4);
                    } else {
                        mutableState = mutableState2;
                    }
                    composer2.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue4, null, ComposableLambdaKt.rememberComposableLambda(667158972, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt.ModelSpeedControl.4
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
                                ComposerKt.traceEventStart(667158972, i3, -1, "com.wangzan101.mika.settings.ui.models.ModelSpeedControl.<anonymous> (ModelsAllModels.kt:206)");
                            }
                            TextKt.m2375Text4IGK_g(strStringResource, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), ComposableLambdaKt.rememberComposableLambda(860090173, true, new AnonymousClass5(openAiServiceTier, function1, mutableState, mutableState3), composer2, 54), ComposableLambdaKt.rememberComposableLambda(1053021374, true, new AnonymousClass6(mutableState), composer2, 54), null, null, composer2, 28038, 98);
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
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ModelsAllModelsKt.ModelSpeedControl$lambda$31(openAiServiceTier, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        private static final boolean ModelSpeedControl$lambda$22(MutableState<Boolean> mutableState) {
            return mutableState.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void ModelSpeedControl$lambda$23(MutableState<Boolean> mutableState, boolean z) {
            mutableState.setValue(Boolean.valueOf(z));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean ModelSpeedControl$lambda$25(MutableState<Boolean> mutableState) {
            return mutableState.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void ModelSpeedControl$lambda$26(MutableState<Boolean> mutableState, boolean z) {
            mutableState.setValue(Boolean.valueOf(z));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit ModelSpeedControl$lambda$28$lambda$27(MutableState mutableState, MutableState mutableState2) {
            ModelSpeedControl$lambda$26(mutableState, false);
            ModelSpeedControl$lambda$23(mutableState2, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit ModelSpeedControl$lambda$30$lambda$29(MutableState mutableState) {
            ModelSpeedControl$lambda$23(mutableState, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$ModelSpeedControl$5, reason: invalid class name */
        /* JADX INFO: compiled from: ModelsAllModels.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ Function1<OpenAiServiceTier, Boolean> $onSelect;
            final /* synthetic */ MutableState<Boolean> $open$delegate;
            final /* synthetic */ MutableState<Boolean> $saveFailed$delegate;
            final /* synthetic */ OpenAiServiceTier $selected;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass5(OpenAiServiceTier openAiServiceTier, Function1<? super OpenAiServiceTier, Boolean> function1, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2) {
                this.$selected = openAiServiceTier;
                this.$onSelect = function1;
                this.$open$delegate = mutableState;
                this.$saveFailed$delegate = mutableState2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2$lambda$1$lambda$0(Function1 function1, OpenAiServiceTier openAiServiceTier, MutableState mutableState, MutableState mutableState2) {
                if (((Boolean) function1.invoke(openAiServiceTier)).booleanValue()) {
                    ModelsAllModelsKt.ModelSpeedControl$lambda$23(mutableState, false);
                } else {
                    ModelsAllModelsKt.ModelSpeedControl$lambda$26(mutableState2, true);
                }
                return Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void invoke(Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                int i2 = -1;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(860090173, i, -1, "com.wangzan101.mika.settings.ui.models.ModelSpeedControl.<anonymous> (ModelsAllModels.kt:208)");
                }
                int i3 = 0;
                int i4 = 1;
                Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
                OpenAiServiceTier openAiServiceTier = this.$selected;
                final Function1<OpenAiServiceTier, Boolean> function1 = this.$onSelect;
                final MutableState<Boolean> mutableState = this.$open$delegate;
                final MutableState<Boolean> mutableState2 = this.$saveFailed$delegate;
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
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.models_response_speed_note, composer, 0), null, 0L, composer, 0, 6);
                composer.startReplaceGroup(-1410040291);
                int i5 = 0;
                for (Object obj : CollectionsKt.plus((Collection) CollectionsKt.listOf((Object) null), (Iterable) OpenAiServiceTier.getEntries())) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final OpenAiServiceTier openAiServiceTier2 = (OpenAiServiceTier) obj;
                    String strServiceTierLabel = ModelsAllModelsKt.serviceTierLabel(openAiServiceTier2, composer, i3);
                    int i7 = openAiServiceTier == openAiServiceTier2 ? i4 : i3;
                    boolean z = i5 == 0 ? i4 : i3;
                    composer.startReplaceGroup(-1224400529);
                    boolean zChanged = composer.changed(function1) | composer.changed(openAiServiceTier2 == null ? i2 : openAiServiceTier2.ordinal());
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$ModelSpeedControl$5$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelsAllModelsKt.AnonymousClass5.invoke$lambda$3$lambda$2$lambda$1$lambda$0(function1, openAiServiceTier2, mutableState, mutableState2);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    RowsKt.RadioRow(strServiceTierLabel, i7, (Function0) objRememberedValue, null, z, false, null, null, null, null, null, composer, 0, 0, 2024);
                    i5 = i6;
                    i2 = i2;
                    mutableState2 = mutableState2;
                    mutableState = mutableState;
                    function1 = function1;
                    openAiServiceTier = openAiServiceTier;
                    i4 = i4;
                    i3 = 0;
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1410031393);
                if (ModelsAllModelsKt.ModelSpeedControl$lambda$25(mutableState2)) {
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.model_context_save_failed, composer, 0), null, MikaTheme.INSTANCE.getColors(composer, 6).getBad(), composer, 0, 2);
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

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$ModelSpeedControl$6, reason: invalid class name */
        /* JADX INFO: compiled from: ModelsAllModels.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $open$delegate;

            AnonymousClass6(MutableState<Boolean> mutableState) {
                this.$open$delegate = mutableState;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                ModelsAllModelsKt.ModelSpeedControl$lambda$23(mutableState, false);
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
                    ComposerKt.traceEventStart(1053021374, i, -1, "com.wangzan101.mika.settings.ui.models.ModelSpeedControl.<anonymous> (ModelsAllModels.kt:218)");
                }
                composer.startReplaceGroup(5004770);
                final MutableState<Boolean> mutableState = this.$open$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$ModelSpeedControl$6$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelsAllModelsKt.AnonymousClass6.invoke$lambda$1$lambda$0(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$ModelsAllModelsKt.INSTANCE.getLambda$1000863675$app_release(), composer, 805306374, 510);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String serviceTierLabel(OpenAiServiceTier openAiServiceTier, Composer composer, int i) {
            String strStringResource;
            composer.startReplaceGroup(-251143016);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-251143016, i, -1, "com.wangzan101.mika.settings.ui.models.serviceTierLabel (ModelsAllModels.kt:223)");
            }
            if (openAiServiceTier == null) {
                strStringResource = StringResources_androidKt.stringResource(R.string.model_reasoning_default, composer, 0);
            } else if (openAiServiceTier == OpenAiServiceTier.Fast) {
                strStringResource = "Fast";
            } else {
                if (openAiServiceTier != OpenAiServiceTier.Ultrafast) {
                    throw new NoWhenBranchMatchedException();
                }
                strStringResource = "Ultrafast";
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return strStringResource;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void AllModelsContent$lambda$3(MutableState<String> mutableState, String str) {
            mutableState.setValue(str);
        }
    }
