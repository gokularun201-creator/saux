package com.wangzan101.mika.settings.ui.models;

import android.content.Context;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.model.ImageCapabilities;
import com.wangzan101.mika.core.model.ImageModel;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.ImageChoice;
import com.wangzan101.mika.settings.ImageModelSettings;
import com.wangzan101.mika.settings.ImageProtocol;
import com.wangzan101.mika.settings.ImageSettingsState;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.settings.ProviderServicesKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaTheme;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ImageModelScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u0084\u0002²\u0006\u0010\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u008a\u0084\u0002²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\f\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u008a\u008e\u0002"}, d2 = {"ImageModelScreen", "", "store", "Lcom/wangzan101/mika/settings/ProviderStore;", "onBack", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/settings/ProviderStore;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_release", "state", "Lcom/wangzan101/mika/settings/ImageSettingsState;", "providers", "", "Lcom/wangzan101/mika/settings/Provider;", ProviderStore.USE_MODEL, "", "test"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ImageModelScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageModelScreen$lambda$11(ProviderStore providerStore, Function0 function0, int i, Composer composer, int i2) {
        ImageModelScreen(providerStore, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0170 A[EDGE_INSN: B:58:0x0170->B:59:0x0171 BREAK  A[LOOP:0: B:52:0x0152->B:57:0x016e]] */
    public static final void ImageModelScreen(final ProviderStore store, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        ImageChoice imageChoice;
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1027788742);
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
                ComposerKt.traceEventStart(-1027788742, i3, -1, "com.wangzan101.mika.settings.ui.models.ImageModelScreen (ImageModelScreen.kt:43)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = ImageModelSettings.INSTANCE.get(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ImageModelSettings imageModelSettings = (ImageModelSettings) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            State stateCollectAsState = SnapshotStateKt.collectAsState(imageModelSettings.getState(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(store.getProviders(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue2 = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue2).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                ImageChoice choice = ImageModelScreen$lambda$1(stateCollectAsState).getChoice();
                String model = choice != null ? choice.getModel() : null;
                if (model == null) {
                    model = "";
                }
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(model, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            List<Provider> listImageModelScreen$lambda$2 = ImageModelScreen$lambda$2(stateCollectAsState2);
            ImageChoice choice2 = ImageModelScreen$lambda$1(stateCollectAsState).getChoice();
            if (choice2 == null) {
                imageChoice = null;
                break;
            }
            List<Provider> list = listImageModelScreen$lambda$2;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        imageChoice = null;
                        break;
                    } else if (Intrinsics.areEqual(((Provider) it.next()).getId(), choice2.getProviderId())) {
                        imageChoice = choice2;
                        break;
                    }
                }
            } else {
                imageChoice = null;
                break;
            }
            ModelsScreenKt.Page(UiTextKt.tr(R.string.role_image, new Object[0]), onBack, ComposableLambdaKt.rememberComposableLambda(-816181416, true, new AnonymousClass1(colors, listImageModelScreen$lambda$2, imageChoice, imageModelSettings, store, coroutineScope, stateCollectAsState, mutableState, mutableState2), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ImageModelScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ImageModelScreenKt.ImageModelScreen$lambda$11(store, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ImageModelScreen$lambda$4(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ImageModelScreen$lambda$7(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ImageModelScreenKt$ImageModelScreen$1, reason: invalid class name */
    /* JADX INFO: compiled from: ImageModelScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ ImageChoice $choice;
        final /* synthetic */ List<Provider> $eligibleProviders;
        final /* synthetic */ MutableState<String> $model$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ ImageModelSettings $settings;
        final /* synthetic */ State<ImageSettingsState> $state$delegate;
        final /* synthetic */ ProviderStore $store;
        final /* synthetic */ MutableState<String> $test$delegate;

        AnonymousClass1(MikaColors mikaColors, List<Provider> list, ImageChoice imageChoice, ImageModelSettings imageModelSettings, ProviderStore providerStore, CoroutineScope coroutineScope, State<ImageSettingsState> state, MutableState<String> mutableState, MutableState<String> mutableState2) {
            this.$c = mikaColors;
            this.$eligibleProviders = list;
            this.$choice = imageChoice;
            this.$settings = imageModelSettings;
            this.$store = providerStore;
            this.$scope = coroutineScope;
            this.$state$delegate = state;
            this.$model$delegate = mutableState;
            this.$test$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ImageModelScreenKt$ImageModelScreen$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: ImageModelScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ ImageChoice $choice;
            final /* synthetic */ List<Provider> $eligibleProviders;
            final /* synthetic */ MutableState<String> $model$delegate;
            final /* synthetic */ ImageModelSettings $settings;
            final /* synthetic */ MutableState<String> $test$delegate;

            AnonymousClass2(List<Provider> list, ImageChoice imageChoice, ImageModelSettings imageModelSettings, MutableState<String> mutableState, MutableState<String> mutableState2) {
                this.$eligibleProviders = list;
                this.$choice = imageChoice;
                this.$settings = imageModelSettings;
                this.$model$delegate = mutableState;
                this.$test$delegate = mutableState2;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(Provider provider, ImageModelSettings imageModelSettings, MutableState mutableState, MutableState mutableState2) {
                imageModelSettings.setChoice(new ImageChoice(provider.getId(), ImageModelScreenKt.ImageModelScreen$lambda$4(mutableState), provider.getKind() == ProviderConfig.Kind.Gemini ? ImageProtocol.GeminiImage : ImageProtocol.OpenAiImages));
                ImageModelScreenKt.ImageModelScreen$lambda$8(mutableState2, null);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1943995953, i, -1, "com.wangzan101.mika.settings.ui.models.ImageModelScreen.<anonymous>.<anonymous> (ImageModelScreen.kt:69)");
                }
                List<Provider> list = this.$eligibleProviders;
                ImageChoice imageChoice = this.$choice;
                final ImageModelSettings imageModelSettings = this.$settings;
                final MutableState<String> mutableState = this.$model$delegate;
                final MutableState<String> mutableState2 = this.$test$delegate;
                int i2 = 0;
                for (Object obj : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final Provider provider = (Provider) obj;
                    String strProviderName = ModelsCopy.INSTANCE.providerName(provider);
                    boolean zAreEqual = Intrinsics.areEqual(imageChoice != null ? imageChoice.getProviderId() : null, provider.getId());
                    boolean z = i2 == 0;
                    String baseUrl = provider.getBaseUrl();
                    composer.startReplaceGroup(-1224400529);
                    boolean zChangedInstance = composer.changedInstance(provider) | composer.changedInstance(imageModelSettings);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ImageModelScreenKt$ImageModelScreen$1$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ImageModelScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(provider, imageModelSettings, mutableState, mutableState2);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    RowsKt.RadioRow(strProviderName, zAreEqual, (Function0) objRememberedValue, baseUrl, z, false, null, null, null, null, null, composer, 0, 0, 2016);
                    i2 = i3;
                    imageChoice = imageChoice;
                    mutableState2 = mutableState2;
                    mutableState = mutableState;
                    imageModelSettings = imageModelSettings;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ImageModelScreenKt$ImageModelScreen$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: ImageModelScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ ImageModelSettings $settings;
            final /* synthetic */ State<ImageSettingsState> $state$delegate;

            AnonymousClass4(ImageModelSettings imageModelSettings, State<ImageSettingsState> state) {
                this.$settings = imageModelSettings;
                this.$state$delegate = state;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(ImageModelSettings imageModelSettings, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Integer intOrNull = StringsKt.toIntOrNull(it);
                if (intOrNull != null) {
                    imageModelSettings.setMaxPerTask(intOrNull.intValue());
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
                    ComposerKt.traceEventStart(663978338, i, -1, "com.wangzan101.mika.settings.ui.models.ImageModelScreen.<anonymous>.<anonymous> (ImageModelScreen.kt:116)");
                }
                String strTr = UiTextKt.tr(R.string.image_max_per_task, new Object[0]);
                String strValueOf = String.valueOf(ImageModelScreenKt.ImageModelScreen$lambda$1(this.$state$delegate).getMaxPerTask());
                int iM6022getNumberPjHm6EE = KeyboardType.INSTANCE.m6022getNumberPjHm6EE();
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance = composer.changedInstance(this.$settings);
                final ImageModelSettings imageModelSettings = this.$settings;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ImageModelScreenKt$ImageModelScreen$1$4$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ImageModelScreenKt.AnonymousClass1.AnonymousClass4.invoke$lambda$1$lambda$0(imageModelSettings, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9160InputRowzpcZPOU(strTr, strValueOf, (Function1) objRememberedValue, "8", true, iM6022getNumberPjHm6EE, false, 0.0f, null, null, null, null, null, composer, 224256, 0, 8128);
                String strTr2 = UiTextKt.tr(R.string.image_save_enabled, new Object[0]);
                String strTr3 = UiTextKt.tr(R.string.image_save_enabled_note, new Object[0]);
                final ImageModelSettings imageModelSettings2 = this.$settings;
                final State<ImageSettingsState> state = this.$state$delegate;
                RowsKt.m9161ListRowkE2Emc(null, strTr2, null, false, 0L, null, null, null, 0L, null, null, 0, strTr3, ComposableLambdaKt.rememberComposableLambda(-673460733, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ImageModelScreenKt.ImageModelScreen.1.4.2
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
                            ComposerKt.traceEventStart(-673460733, i2, -1, "com.wangzan101.mika.settings.ui.models.ImageModelScreen.<anonymous>.<anonymous>.<anonymous> (ImageModelScreen.kt:123)");
                        }
                        boolean saveEnabled = ImageModelScreenKt.ImageModelScreen$lambda$1(state).getSaveEnabled();
                        ImageModelSettings imageModelSettings3 = imageModelSettings2;
                        composer2.startReplaceGroup(5004770);
                        boolean zChangedInstance2 = composer2.changedInstance(imageModelSettings3);
                        ImageModelScreenKt$ImageModelScreen$1$4$2$1$1 imageModelScreenKt$ImageModelScreen$1$4$2$1$1RememberedValue = composer2.rememberedValue();
                        if (zChangedInstance2 || imageModelScreenKt$ImageModelScreen$1$4$2$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            imageModelScreenKt$ImageModelScreen$1$4$2$1$1RememberedValue = new ImageModelScreenKt$ImageModelScreen$1$4$2$1$1(imageModelSettings3);
                            composer2.updateRememberedValue(imageModelScreenKt$ImageModelScreen$1$4$2$1$1RememberedValue);
                        }
                        composer2.endReplaceGroup();
                        ControlsKt.MikaSwitch(saveEnabled, (Function1) ((KFunction) imageModelScreenKt$ImageModelScreen$1$4$2$1$1RememberedValue), null, false, composer2, 0, 12);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 6, 3072, 4092);
                String strTr4 = UiTextKt.tr(R.string.image_ask_before_save, new Object[0]);
                final ImageModelSettings imageModelSettings3 = this.$settings;
                final State<ImageSettingsState> state2 = this.$state$delegate;
                RowsKt.m9161ListRowkE2Emc(null, strTr4, null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(911684268, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ImageModelScreenKt.ImageModelScreen.1.4.3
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
                            ComposerKt.traceEventStart(911684268, i2, -1, "com.wangzan101.mika.settings.ui.models.ImageModelScreen.<anonymous>.<anonymous>.<anonymous> (ImageModelScreen.kt:127)");
                        }
                        boolean askBeforeSave = ImageModelScreenKt.ImageModelScreen$lambda$1(state2).getAskBeforeSave();
                        ImageModelSettings imageModelSettings4 = imageModelSettings3;
                        composer2.startReplaceGroup(5004770);
                        boolean zChangedInstance2 = composer2.changedInstance(imageModelSettings4);
                        ImageModelScreenKt$ImageModelScreen$1$4$3$1$1 imageModelScreenKt$ImageModelScreen$1$4$3$1$1RememberedValue = composer2.rememberedValue();
                        if (zChangedInstance2 || imageModelScreenKt$ImageModelScreen$1$4$3$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            imageModelScreenKt$ImageModelScreen$1$4$3$1$1RememberedValue = new ImageModelScreenKt$ImageModelScreen$1$4$3$1$1(imageModelSettings4);
                            composer2.updateRememberedValue(imageModelScreenKt$ImageModelScreen$1$4$3$1$1RememberedValue);
                        }
                        composer2.endReplaceGroup();
                        ControlsKt.MikaSwitch(askBeforeSave, (Function1) ((KFunction) imageModelScreenKt$ImageModelScreen$1$4$3$1$1RememberedValue), null, ImageModelScreenKt.ImageModelScreen$lambda$1(state2).getSaveEnabled(), composer2, 0, 4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 6, 3072, 8188);
                String strTr5 = UiTextKt.tr(R.string.image_ask_before_generate, new Object[0]);
                final ImageModelSettings imageModelSettings4 = this.$settings;
                final State<ImageSettingsState> state3 = this.$state$delegate;
                RowsKt.m9161ListRowkE2Emc(null, strTr5, null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(426739019, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ImageModelScreenKt.ImageModelScreen.1.4.4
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
                            ComposerKt.traceEventStart(426739019, i2, -1, "com.wangzan101.mika.settings.ui.models.ImageModelScreen.<anonymous>.<anonymous>.<anonymous> (ImageModelScreen.kt:131)");
                        }
                        boolean askBeforeGenerate = ImageModelScreenKt.ImageModelScreen$lambda$1(state3).getAskBeforeGenerate();
                        ImageModelSettings imageModelSettings5 = imageModelSettings4;
                        composer2.startReplaceGroup(5004770);
                        boolean zChangedInstance2 = composer2.changedInstance(imageModelSettings5);
                        ImageModelScreenKt$ImageModelScreen$1$4$4$1$1 imageModelScreenKt$ImageModelScreen$1$4$4$1$1RememberedValue = composer2.rememberedValue();
                        if (zChangedInstance2 || imageModelScreenKt$ImageModelScreen$1$4$4$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            imageModelScreenKt$ImageModelScreen$1$4$4$1$1RememberedValue = new ImageModelScreenKt$ImageModelScreen$1$4$4$1$1(imageModelSettings5);
                            composer2.updateRememberedValue(imageModelScreenKt$ImageModelScreen$1$4$4$1$1RememberedValue);
                        }
                        composer2.endReplaceGroup();
                        ControlsKt.MikaSwitch(askBeforeGenerate, (Function1) ((KFunction) imageModelScreenKt$ImageModelScreen$1$4$4$1$1RememberedValue), null, false, composer2, 0, 12);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 6, 3072, 8188);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(ImageChoice imageChoice, ImageModelSettings imageModelSettings, ProviderStore providerStore, CoroutineScope coroutineScope, MutableState mutableState) {
            ImageModel imageModel;
            if (imageChoice == null) {
                return Unit.INSTANCE;
            }
            ImageCapabilities imageCapabilitiesCapabilities = imageModelSettings.capabilities();
            if (imageCapabilitiesCapabilities != null && (imageModel = ProviderServicesKt.imageModel(providerStore, imageChoice, imageCapabilitiesCapabilities)) != null) {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ImageModelScreenKt$ImageModelScreen$1$5$1$1(imageModel, mutableState, null), 3, null);
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-816181416, i, -1, "com.wangzan101.mika.settings.ui.models.ImageModelScreen.<anonymous> (ImageModelScreen.kt:56)");
            }
            float f = 12;
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.image_hint, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, Dp.m6302constructorimpl(f), 5, null), this.$c.getInk2(), TextUnitKt.getSp(14.5d), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(22), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3120, 6, 130032);
            final ImageModelSettings imageModelSettings = this.$settings;
            final State<ImageSettingsState> state = this.$state$delegate;
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(353968939, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ImageModelScreenKt.ImageModelScreen.1.1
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
                        ComposerKt.traceEventStart(353968939, i2, -1, "com.wangzan101.mika.settings.ui.models.ImageModelScreen.<anonymous>.<anonymous> (ImageModelScreen.kt:58)");
                    }
                    String strTr = UiTextKt.tr(R.string.image_enable, new Object[0]);
                    String strTr2 = UiTextKt.tr(R.string.image_enable_note, new Object[0]);
                    final ImageModelSettings imageModelSettings2 = imageModelSettings;
                    final State<ImageSettingsState> state2 = state;
                    RowsKt.m9161ListRowkE2Emc(null, strTr, null, true, 0L, null, null, null, 0L, null, null, 0, strTr2, ComposableLambdaKt.rememberComposableLambda(312353804, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ImageModelScreenKt.ImageModelScreen.1.1.1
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
                                ComposerKt.traceEventStart(312353804, i3, -1, "com.wangzan101.mika.settings.ui.models.ImageModelScreen.<anonymous>.<anonymous>.<anonymous> (ImageModelScreen.kt:60)");
                            }
                            boolean enabled = ImageModelScreenKt.ImageModelScreen$lambda$1(state2).getEnabled();
                            ImageModelSettings imageModelSettings3 = imageModelSettings2;
                            composer3.startReplaceGroup(5004770);
                            boolean zChangedInstance = composer3.changedInstance(imageModelSettings3);
                            ImageModelScreenKt$ImageModelScreen$1$1$1$1$1 imageModelScreenKt$ImageModelScreen$1$1$1$1$1RememberedValue = composer3.rememberedValue();
                            if (zChangedInstance || imageModelScreenKt$ImageModelScreen$1$1$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                imageModelScreenKt$ImageModelScreen$1$1$1$1$1RememberedValue = new ImageModelScreenKt$ImageModelScreen$1$1$1$1$1(imageModelSettings3);
                                composer3.updateRememberedValue(imageModelScreenKt$ImageModelScreen$1$1$1$1$1RememberedValue);
                            }
                            composer3.endReplaceGroup();
                            ControlsKt.MikaSwitch(enabled, (Function1) ((KFunction) imageModelScreenKt$ImageModelScreen$1$1$1$1$1RememberedValue), null, false, composer3, 0, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 3078, 3072, 4084);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 48, 1);
            RowsKt.GroupLabel(UiTextKt.tr(R.string.image_provider, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), composer, 48, 0);
            if (this.$eligibleProviders.isEmpty()) {
                composer.startReplaceGroup(-1050193401);
                RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.image_no_providers, new Object[0]), null, 0L, composer, 0, 6);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1050102602);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1943995953, true, new AnonymousClass2(this.$eligibleProviders, this.$choice, this.$settings, this.$model$delegate, this.$test$delegate), composer, 54), composer, 48, 1);
                composer.endReplaceGroup();
            }
            ImageChoice imageChoice = this.$choice;
            composer.startReplaceGroup(1628716079);
            if (imageChoice != null) {
                final ImageModelSettings imageModelSettings2 = this.$settings;
                MutableState<String> mutableState = this.$model$delegate;
                MutableState<String> mutableState2 = this.$test$delegate;
                final State<ImageSettingsState> state2 = this.$state$delegate;
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1255124578, true, new ImageModelScreenKt$ImageModelScreen$1$3$1(imageModelSettings2, imageChoice, mutableState, mutableState2), composer, 54), composer, 48, 1);
                RowsKt.GroupLabel(UiTextKt.tr(R.string.image_protocol, new Object[0]), null, composer, 0, 2);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-922252839, true, new ImageModelScreenKt$ImageModelScreen$1$3$2(imageChoice, imageModelSettings2, mutableState2), composer, 54), composer, 48, 1);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1224313626, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ImageModelScreenKt$ImageModelScreen$1$3$3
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
                            ComposerKt.traceEventStart(1224313626, i2, -1, "com.wangzan101.mika.settings.ui.models.ImageModelScreen.<anonymous>.<anonymous>.<anonymous> (ImageModelScreen.kt:107)");
                        }
                        String strTr = UiTextKt.tr(R.string.image_supports_edit, new Object[0]);
                        final ImageModelSettings imageModelSettings3 = imageModelSettings2;
                        final State<ImageSettingsState> state3 = state2;
                        RowsKt.m9161ListRowkE2Emc(null, strTr, null, true, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(174103675, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ImageModelScreenKt$ImageModelScreen$1$3$3.1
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
                                    ComposerKt.traceEventStart(174103675, i3, -1, "com.wangzan101.mika.settings.ui.models.ImageModelScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ImageModelScreen.kt:109)");
                                }
                                boolean supportsEdit = ImageModelScreenKt.ImageModelScreen$lambda$1(state3).getSupportsEdit();
                                ImageModelSettings imageModelSettings4 = imageModelSettings3;
                                composer3.startReplaceGroup(5004770);
                                boolean zChangedInstance = composer3.changedInstance(imageModelSettings4);
                                ImageModelScreenKt$ImageModelScreen$1$3$3$1$1$1 imageModelScreenKt$ImageModelScreen$1$3$3$1$1$1RememberedValue = composer3.rememberedValue();
                                if (zChangedInstance || imageModelScreenKt$ImageModelScreen$1$3$3$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    imageModelScreenKt$ImageModelScreen$1$3$3$1$1$1RememberedValue = new ImageModelScreenKt$ImageModelScreen$1$3$3$1$1$1(imageModelSettings4);
                                    composer3.updateRememberedValue(imageModelScreenKt$ImageModelScreen$1$3$3$1$1$1RememberedValue);
                                }
                                composer3.endReplaceGroup();
                                ControlsKt.MikaSwitch(supportsEdit, (Function1) ((KFunction) imageModelScreenKt$ImageModelScreen$1$3$3$1$1$1RememberedValue), null, false, composer3, 0, 12);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 3078, 3072, 8180);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 48, 1);
                Unit unit = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            RowsKt.GroupLabel(UiTextKt.tr(R.string.image_limits, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), composer, 48, 0);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(663978338, true, new AnonymousClass4(this.$settings, this.$state$delegate), composer, 54), composer, 48, 1);
            String strTr = UiTextKt.tr(R.string.image_test, new Object[0]);
            boolean z = (this.$choice == null || StringsKt.isBlank(ImageModelScreenKt.ImageModelScreen$lambda$4(this.$model$delegate))) ? false : true;
            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(16), 0.0f, 0.0f, 13, null);
            composer.startReplaceGroup(-1224400529);
            boolean zChanged = composer.changed(this.$choice) | composer.changedInstance(this.$settings) | composer.changedInstance(this.$store) | composer.changedInstance(this.$scope);
            final ImageChoice imageChoice2 = this.$choice;
            final ImageModelSettings imageModelSettings3 = this.$settings;
            final ProviderStore providerStore = this.$store;
            final CoroutineScope coroutineScope = this.$scope;
            final MutableState<String> mutableState3 = this.$test$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ImageModelScreenKt$ImageModelScreen$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ImageModelScreenKt.AnonymousClass1.invoke$lambda$2$lambda$1(imageChoice2, imageModelSettings3, providerStore, coroutineScope, mutableState3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ControlsKt.MikaButton(strTr, (Function0) objRememberedValue, modifierM687paddingqDBjuR0$default, null, null, z, composer, 384, 24);
            String strImageModelScreen$lambda$7 = ImageModelScreenKt.ImageModelScreen$lambda$7(this.$test$delegate);
            composer.startReplaceGroup(1628822412);
            if (strImageModelScreen$lambda$7 != null) {
                RowsKt.m9157FooterNoteFNF3uiM(strImageModelScreen$lambda$7, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), 0L, composer, 48, 4);
                Unit unit2 = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.image_footer, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(10), 0.0f, 0.0f, 13, null), 0L, composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageSettingsState ImageModelScreen$lambda$1(State<ImageSettingsState> state) {
        return state.getValue();
    }

    private static final List<Provider> ImageModelScreen$lambda$2(State<? extends List<Provider>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ImageModelScreen$lambda$8(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}
