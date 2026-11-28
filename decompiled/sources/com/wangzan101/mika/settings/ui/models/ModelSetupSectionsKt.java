package com.wangzan101.mika.settings.ui.models;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.settings.ModelContextSettings;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.RoleChoice;
import com.wangzan101.mika.settings.VoiceChoice;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TileTone;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: ModelSetupSections.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001a\u001d\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001a\u0081\u0001\u0010\b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\n2\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00010\r2\u001c\b\u0002\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\r2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0001¢\u0006\u0002\u0010\u0016\u001a%\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0013H\u0001¢\u0006\u0002\u0010\u0019\u001a%\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0013H\u0001¢\u0006\u0002\u0010\u0019\u001a\u001d\u0010\u001c\u001a\u00020\u00012\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0013H\u0001¢\u0006\u0002\u0010\u001e¨\u0006\u001f"}, d2 = {"ProvidersSection", "", "ui", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;", "actions", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupActions;", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;Lcom/wangzan101/mika/settings/ui/models/ModelSetupActions;Landroidx/compose/runtime/Composer;I)V", "ProbeNote", "RolesSection", "onPick", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/model/ModelRole;", "onReasoning", "Lkotlin/Function2;", "", "onContext", "Lcom/wangzan101/mika/settings/ModelContextSettings;", "", "onVoice", "Lkotlin/Function0;", "voiceChoice", "Lcom/wangzan101/mika/settings/VoiceChoice;", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/settings/VoiceChoice;Landroidx/compose/runtime/Composer;II)V", "SpeechSection", "onSpeech", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ImageModelSection", "onImage", "VoiceCatalogSection", "onOpenVoiceCatalog", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ModelSetupSectionsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageModelSection$lambda$8(ModelSetupUi modelSetupUi, Function0 function0, int i, Composer composer, int i2) {
        ImageModelSection(modelSetupUi, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageModelSection$lambda$9(ModelSetupUi modelSetupUi, Function0 function0, int i, Composer composer, int i2) {
        ImageModelSection(modelSetupUi, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProbeNote$lambda$4(ModelSetupUi modelSetupUi, ModelSetupActions modelSetupActions, int i, Composer composer, int i2) {
        ProbeNote(modelSetupUi, modelSetupActions, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProvidersSection$lambda$0(ModelSetupUi modelSetupUi, ModelSetupActions modelSetupActions, int i, Composer composer, int i2) {
        ProvidersSection(modelSetupUi, modelSetupActions, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RolesSection$lambda$5(ModelSetupUi modelSetupUi, Function1 function1, Function2 function2, Function2 function3, Function0 function0, VoiceChoice voiceChoice, int i, int i2, Composer composer, int i3) {
        RolesSection(modelSetupUi, function1, function2, function3, function0, voiceChoice, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechSection$lambda$6(ModelSetupUi modelSetupUi, Function0 function0, int i, Composer composer, int i2) {
        SpeechSection(modelSetupUi, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechSection$lambda$7(ModelSetupUi modelSetupUi, Function0 function0, int i, Composer composer, int i2) {
        SpeechSection(modelSetupUi, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCatalogSection$lambda$10(Function0 function0, int i, Composer composer, int i2) {
        VoiceCatalogSection(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCatalogSection$lambda$11(Function0 function0, int i, Composer composer, int i2) {
        VoiceCatalogSection(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ProvidersSection(final ModelSetupUi ui, final ModelSetupActions actions, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1309671278);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(ui) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(actions) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1309671278, i2, -1, "com.wangzan101.mika.settings.ui.models.ProvidersSection (ModelSetupSections.kt:38)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(-168675634);
            if (!ui.getProviders().isEmpty()) {
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(422512036, true, new AnonymousClass1(ui, colors, actions), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            }
            composerStartRestartGroup.endReplaceGroup();
            int i3 = i2 & WebSocketProtocol.PAYLOAD_SHORT;
            ProbeNote(ui, actions, composerStartRestartGroup, i3);
            composerStartRestartGroup.startReplaceGroup(-168647894);
            if (ui.getProviders().isEmpty()) {
                ModelSetupFormKt.AddProviderForm(ui, actions, false, composerStartRestartGroup, i3, 4);
            }
            composerStartRestartGroup.endReplaceGroup();
            RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getKEY_NOTE(), null, 0L, composerStartRestartGroup, 0, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ModelSetupSectionsKt.ProvidersSection$lambda$0(ui, actions, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt$ProvidersSection$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelSetupSections.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ ModelSetupActions $actions;
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ ModelSetupUi $ui;

        AnonymousClass1(ModelSetupUi modelSetupUi, MikaColors mikaColors, ModelSetupActions modelSetupActions) {
            this.$ui = modelSetupUi;
            this.$c = mikaColors;
            this.$actions = modelSetupActions;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1(ModelSetupActions modelSetupActions, Provider provider) {
            modelSetupActions.getOpenProvider().invoke(provider.getId());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(422512036, i, -1, "com.wangzan101.mika.settings.ui.models.ProvidersSection.<anonymous> (ModelSetupSections.kt:42)");
            }
            composer.startReplaceGroup(-1987825139);
            List<Provider> providers = this.$ui.getProviders();
            ModelSetupUi modelSetupUi = this.$ui;
            final ModelSetupActions modelSetupActions = this.$actions;
            int i2 = 0;
            for (Object obj : providers) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final Provider provider = (Provider) obj;
                String chatgpt_signed_out = modelSetupUi.signedOut(provider) ? ModelsCopy.INSTANCE.getCHATGPT_SIGNED_OUT() : ModelsCopy.INSTANCE.providerLine(provider, modelSetupUi.getListing().get(provider.getId()), modelSetupUi.rolesOf(provider));
                String unverified = ModelsCopy.INSTANCE.getUNVERIFIED();
                if (modelSetupUi.unverified(provider).isEmpty() && (!modelSetupUi.untested(provider) || modelSetupUi.rolesOf(provider).isEmpty())) {
                    unverified = null;
                }
                boolean z = i2 == 0;
                composer.startReplaceGroup(-1633490746);
                boolean zChanged = composer.changed(modelSetupActions) | composer.changedInstance(provider);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt$ProvidersSection$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelSetupSectionsKt.AnonymousClass1.invoke$lambda$3$lambda$2$lambda$1(modelSetupActions, provider);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                ModelsScreenKt.ProviderRow(provider, chatgpt_signed_out, z, unverified, (Function0) objRememberedValue, composer, 0, 0);
                i2 = i3;
            }
            composer.endReplaceGroup();
            if (!this.$ui.getShowForm()) {
                RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getPlus(), ModelsCopy.INSTANCE.getADD_PROVIDER(), null, false, this.$c.getAccent(), TileTone.Accent, null, null, 0L, this.$actions.getOpenForm(), null, 0, null, null, composer, 196614, 0, 15820);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    public static final void ProbeNote(final ModelSetupUi ui, final ModelSetupActions actions, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2114836715);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(ui) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(actions) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2114836715, i3, -1, "com.wangzan101.mika.settings.ui.models.ProbeNote (ModelSetupSections.kt:65)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(-838546684);
            if (Intrinsics.areEqual(ui.getForm().getTest(), ListState.Running.INSTANCE) && !ui.getFormOpen() && !ui.getProviders().isEmpty()) {
                RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.getTESTING(), TestTagKt.testTag(Modifier.INSTANCE, "setup-probe-running"), 0L, composerStartRestartGroup, 48, 4);
            }
            composerStartRestartGroup.endReplaceGroup();
            String probeNote = ui.getProbeNote();
            composerStartRestartGroup.startReplaceGroup(-838540575);
            if (probeNote != null) {
                RowsKt.m9157FooterNoteFNF3uiM(probeNote, TestTagKt.testTag(Modifier.INSTANCE, "setup-probe-note"), colors.getWarn(), composerStartRestartGroup, 48, 0);
                Unit unit = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ui.getPickToProbe() == null || ui.getRoles().getHasMain()) {
                composer2 = composerStartRestartGroup;
            } else {
                String pick_main = ModelSetupCopy.INSTANCE.getPICK_MAIN();
                Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(16), 0.0f, 0.0f, Dp.m6302constructorimpl(12), 6, null);
                composerStartRestartGroup.startReplaceGroup(5004770);
                boolean z = (i3 & 112) == 32;
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelSetupSectionsKt.ProbeNote$lambda$3$lambda$2(actions);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(pick_main, PaddingKt.m685paddingVpY3zN4$default(TestTagKt.testTag(ClickableKt.m271clickableXHw0xAI$default(modifierM687paddingqDBjuR0$default, false, null, null, (Function0) objRememberedValue, 7, null), "setup-pick-main"), 0.0f, Dp.m6302constructorimpl(4), 1, null), colors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getLabel(), composer2, 0, 1572864, 65528);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ModelSetupSectionsKt.ProbeNote$lambda$4(ui, actions, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProbeNote$lambda$3$lambda$2(ModelSetupActions modelSetupActions) {
        modelSetupActions.getPickRole().invoke(ModelRole.Main);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt$RolesSection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSetupSections.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C16821 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Function2<String, ModelContextSettings, Boolean> $onContext;
        final /* synthetic */ Function1<ModelRole, Unit> $onPick;
        final /* synthetic */ Function2<ModelRole, String, Unit> $onReasoning;
        final /* synthetic */ Function0<Unit> $onVoice;
        final /* synthetic */ ModelSetupUi $ui;
        final /* synthetic */ VoiceChoice $voiceChoice;

        /* JADX WARN: Multi-variable type inference failed */
        C16821(Function0<Unit> function0, ModelSetupUi modelSetupUi, VoiceChoice voiceChoice, Function1<? super ModelRole, Unit> function1, Function2<? super ModelRole, ? super String, Unit> function2, Function2<? super String, ? super ModelContextSettings, Boolean> function3) {
            this.$onVoice = function0;
            this.$ui = modelSetupUi;
            this.$voiceChoice = voiceChoice;
            this.$onPick = function1;
            this.$onReasoning = function2;
            this.$onContext = function3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$1$lambda$0(Function1 function1, ModelRole modelRole) {
            function1.invoke(modelRole);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$3$lambda$2(Function2 function2, ModelRole modelRole, String str) {
            function2.invoke(modelRole, str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4(Function2 function2, ModelRole modelRole, String str) {
            function2.invoke(modelRole, str);
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            char c;
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(939005477, i, -1, "com.wangzan101.mika.settings.ui.models.RolesSection.<anonymous> (ModelSetupSections.kt:89)");
            }
            composer.startReplaceGroup(441133391);
            EnumEntries<ModelRole> entries = ModelRole.getEntries();
            ModelSetupUi modelSetupUi = this.$ui;
            final Function1<ModelRole, Unit> function1 = this.$onPick;
            final Function2<ModelRole, String, Unit> function2 = this.$onReasoning;
            Function2<String, ModelContextSettings, Boolean> function3 = this.$onContext;
            boolean z = false;
            int i2 = 0;
            for (ModelRole modelRole : entries) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final ModelRole modelRole2 = modelRole;
                ImageVector imageVectorRoleIcon = ModelsCopy.INSTANCE.roleIcon(modelRole2);
                String strRoleLabel = ModelsCopy.INSTANCE.roleLabel(modelRole2);
                ModelsCopy.RoleLine roleLine = ModelsCopy.INSTANCE.roleLine(modelSetupUi, modelRole2);
                boolean z2 = i2 == 0 ? true : z;
                String lowerCase = modelRole2.name().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String str = "role-" + lowerCase;
                composer.startReplaceGroup(-1633490746);
                ModelRole modelRole3 = modelRole2;
                boolean zChanged = composer.changed(function1) | composer.changed(modelRole3.ordinal());
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt$RolesSection$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelSetupSectionsKt.C16821.invoke$lambda$8$lambda$1$lambda$0(function1, modelRole2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                Function1<ModelRole, Unit> function4 = function1;
                boolean z3 = z;
                ModelsScreenKt.RoleCard(imageVectorRoleIcon, strRoleLabel, roleLine, z2, str, (Function0) objRememberedValue, composer, 0, 0);
                if (Intrinsics.areEqual(modelSetupUi.getRoles().get(modelRole2), RoleChoice.SameAsMain.INSTANCE)) {
                    composer.startReplaceGroup(-1876865439);
                    composer.startReplaceGroup(-1633490746);
                    boolean zChanged2 = composer.changed(function2) | composer.changed(modelRole3.ordinal());
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt$RolesSection$1$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ModelSetupSectionsKt.C16821.invoke$lambda$8$lambda$3$lambda$2(function2, modelRole2, (String) obj);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    }
                    composer.endReplaceGroup();
                    ReasoningControlKt.ReasoningControl(modelSetupUi, modelRole2, null, (Function1) objRememberedValue2, composer, 0, 4);
                    composer.endReplaceGroup();
                    function2 = function2;
                    c = 16;
                } else {
                    composer.startReplaceGroup(-1876751917);
                    boolean zHasReasoningAction = ReasoningControlKt.hasReasoningAction(modelSetupUi, modelRole2);
                    char c2 = (function3 == null || !ModelContextControlsKt.hasModelContextControl(modelSetupUi, modelRole2)) ? z3 ? 1 : 0 : (char) 1;
                    if (zHasReasoningAction || c2 != 0) {
                        Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(70), 0.0f, Dp.m6302constructorimpl(16), 0.0f, 10, null);
                        ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, z3 ? 1 : 0);
                        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, z3 ? 1 : 0);
                        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM687paddingqDBjuR0$default);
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
                        RowsKt.m9158HairlinekHDZbjc(Dp.m6302constructorimpl(0), composer, 6, 0);
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
                        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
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
                        composer.startReplaceGroup(-1537654484);
                        if (zHasReasoningAction) {
                            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged3 = composer.changed(function2) | composer.changed(modelRole3.ordinal());
                            Object objRememberedValue3 = composer.rememberedValue();
                            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt$RolesSection$1$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ModelSetupSectionsKt.C16821.invoke$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4(function2, modelRole2, (String) obj);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue3);
                            }
                            composer.endReplaceGroup();
                            c = 16;
                            ReasoningControlKt.ReasoningControl(modelSetupUi, modelRole2, modifierWeight$default, (Function1) objRememberedValue3, composer, 0, 0);
                        } else {
                            c = 16;
                        }
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(-1537650727);
                        if (zHasReasoningAction && c2 != 0) {
                            BoxKt.Box(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.m714height3ABfNKs(SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl((float) 0.5d)), Dp.m6302constructorimpl(14)), MikaTheme.INSTANCE.getColors(composer, 6).getHair(), null, 2, null), composer, 0);
                        }
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(-1537646573);
                        if (function3 != null && c2 != 0) {
                            ModelContextControlsKt.ModelContextControl(modelSetupUi, modelRole2, function3, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0, 0);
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
                    } else {
                        function2 = function2;
                        c = 16;
                    }
                    composer.endReplaceGroup();
                }
                i2 = i3;
                function1 = function4;
                function2 = function2;
                z = false;
            }
            composer.endReplaceGroup();
            if (this.$onVoice != null) {
                ModelsScreenKt.RoleCard(ModelsCopy.INSTANCE.getVOICE_ICON(), StringResources_androidKt.stringResource(R.string.role_voice, composer, 0), ModelsCopy.INSTANCE.voiceLine(this.$ui.getProviders(), this.$voiceChoice), false, "role-voice", this.$onVoice, composer, CpioConstants.C_ISBLK, 8);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0086  */
    /* JADX WARN: Code duplicated, block: B:47:0x0089  */
    /* JADX WARN: Code duplicated, block: B:49:0x008d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:52:0x0098  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:85:0x0111  */
    /* JADX WARN: Code duplicated, block: B:89:0x011d  */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    public static final void RolesSection(final ModelSetupUi ui, final Function1<? super ModelRole, Unit> onPick, final Function2<? super ModelRole, ? super String, Unit> onReasoning, Function2<? super String, ? super ModelContextSettings, Boolean> function2, Function0<Unit> function0, VoiceChoice voiceChoice, Composer composer, final int i, final int i2) {
        int i3;
        Function2<? super String, ? super ModelContextSettings, Boolean> function3;
        int i4;
        final Function0<Unit> function1;
        int i5;
        int i6;
        VoiceChoice voiceChoice2;
        int i7;
        Function2<? super String, ? super ModelContextSettings, Boolean> function4;
        Function0<Unit> function5;
        final VoiceChoice voiceChoice3;
        final Function2<? super String, ? super ModelContextSettings, Boolean> function6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(onPick, "onPick");
        Intrinsics.checkNotNullParameter(onReasoning, "onReasoning");
        Composer composerStartRestartGroup = composer.startRestartGroup(-975917160);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(ui) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onPick) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onReasoning) ? 256 : 128;
        }
        int i8 = i2 & 8;
        if (i8 == 0) {
            if ((i & 3072) == 0) {
                function3 = function2;
                i3 |= composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & CpioConstants.C_ISBLK) == 0) {
                    function1 = function0;
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((196608 & i) == 0) {
                        voiceChoice2 = voiceChoice;
                        if (composerStartRestartGroup.changed(voiceChoice2)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                    if ((74899 & i3) == 74898 || !composerStartRestartGroup.getSkipping()) {
                        if (i8 != 0) {
                            function4 = null;
                        } else {
                            function4 = function3;
                        }
                        if (i4 != 0) {
                            function5 = null;
                        } else {
                            function5 = function1;
                        }
                        if (i6 != 0) {
                            voiceChoice2 = null;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-975917160, i3, -1, "com.wangzan101.mika.settings.ui.models.RolesSection (ModelSetupSections.kt:87)");
                        }
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(939005477, true, new C16821(function5, ui, voiceChoice2, onPick, onReasoning, function4), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        voiceChoice3 = voiceChoice2;
                        function6 = function4;
                        function1 = function5;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        function6 = function3;
                        voiceChoice3 = voiceChoice2;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ModelSetupSectionsKt.RolesSection$lambda$5(ui, onPick, onReasoning, function6, function1, voiceChoice3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                voiceChoice2 = voiceChoice;
                if ((74899 & i3) == 74898) {
                    if (i8 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i4 != 0) {
                        function5 = null;
                    } else {
                        function5 = function1;
                    }
                    if (i6 != 0) {
                        voiceChoice2 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-975917160, i3, -1, "com.wangzan101.mika.settings.ui.models.RolesSection (ModelSetupSections.kt:87)");
                    }
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(939005477, true, new C16821(function5, ui, voiceChoice2, onPick, onReasoning, function4), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    voiceChoice3 = voiceChoice2;
                    function6 = function4;
                    function1 = function5;
                } else {
                    if (i8 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i4 != 0) {
                        function5 = null;
                    } else {
                        function5 = function1;
                    }
                    if (i6 != 0) {
                        voiceChoice2 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-975917160, i3, -1, "com.wangzan101.mika.settings.ui.models.RolesSection (ModelSetupSections.kt:87)");
                    }
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(939005477, true, new C16821(function5, ui, voiceChoice2, onPick, onReasoning, function4), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    voiceChoice3 = voiceChoice2;
                    function6 = function4;
                    function1 = function5;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ModelSetupSectionsKt.RolesSection$lambda$5(ui, onPick, onReasoning, function6, function1, voiceChoice3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= CpioConstants.C_ISBLK;
            function1 = function0;
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    voiceChoice2 = voiceChoice;
                    if (composerStartRestartGroup.changed(voiceChoice2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((74899 & i3) == 74898) {
                    if (i8 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i4 != 0) {
                        function5 = null;
                    } else {
                        function5 = function1;
                    }
                    if (i6 != 0) {
                        voiceChoice2 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-975917160, i3, -1, "com.wangzan101.mika.settings.ui.models.RolesSection (ModelSetupSections.kt:87)");
                    }
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(939005477, true, new C16821(function5, ui, voiceChoice2, onPick, onReasoning, function4), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    voiceChoice3 = voiceChoice2;
                    function6 = function4;
                    function1 = function5;
                } else {
                    if (i8 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i4 != 0) {
                        function5 = null;
                    } else {
                        function5 = function1;
                    }
                    if (i6 != 0) {
                        voiceChoice2 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-975917160, i3, -1, "com.wangzan101.mika.settings.ui.models.RolesSection (ModelSetupSections.kt:87)");
                    }
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(939005477, true, new C16821(function5, ui, voiceChoice2, onPick, onReasoning, function4), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    voiceChoice3 = voiceChoice2;
                    function6 = function4;
                    function1 = function5;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ModelSetupSectionsKt.RolesSection$lambda$5(ui, onPick, onReasoning, function6, function1, voiceChoice3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            voiceChoice2 = voiceChoice;
            if ((74899 & i3) == 74898) {
                if (i8 != 0) {
                    function4 = null;
                } else {
                    function4 = function3;
                }
                if (i4 != 0) {
                    function5 = null;
                } else {
                    function5 = function1;
                }
                if (i6 != 0) {
                    voiceChoice2 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-975917160, i3, -1, "com.wangzan101.mika.settings.ui.models.RolesSection (ModelSetupSections.kt:87)");
                }
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(939005477, true, new C16821(function5, ui, voiceChoice2, onPick, onReasoning, function4), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                voiceChoice3 = voiceChoice2;
                function6 = function4;
                function1 = function5;
            } else {
                if (i8 != 0) {
                    function4 = null;
                } else {
                    function4 = function3;
                }
                if (i4 != 0) {
                    function5 = null;
                } else {
                    function5 = function1;
                }
                if (i6 != 0) {
                    voiceChoice2 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-975917160, i3, -1, "com.wangzan101.mika.settings.ui.models.RolesSection (ModelSetupSections.kt:87)");
                }
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(939005477, true, new C16821(function5, ui, voiceChoice2, onPick, onReasoning, function4), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                voiceChoice3 = voiceChoice2;
                function6 = function4;
                function1 = function5;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ModelSetupSectionsKt.RolesSection$lambda$5(ui, onPick, onReasoning, function6, function1, voiceChoice3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function3 = function2;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & CpioConstants.C_ISBLK) == 0) {
                function1 = function0;
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    voiceChoice2 = voiceChoice;
                    if (composerStartRestartGroup.changed(voiceChoice2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((74899 & i3) == 74898) {
                    if (i8 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i4 != 0) {
                        function5 = null;
                    } else {
                        function5 = function1;
                    }
                    if (i6 != 0) {
                        voiceChoice2 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-975917160, i3, -1, "com.wangzan101.mika.settings.ui.models.RolesSection (ModelSetupSections.kt:87)");
                    }
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(939005477, true, new C16821(function5, ui, voiceChoice2, onPick, onReasoning, function4), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    voiceChoice3 = voiceChoice2;
                    function6 = function4;
                    function1 = function5;
                } else {
                    if (i8 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i4 != 0) {
                        function5 = null;
                    } else {
                        function5 = function1;
                    }
                    if (i6 != 0) {
                        voiceChoice2 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-975917160, i3, -1, "com.wangzan101.mika.settings.ui.models.RolesSection (ModelSetupSections.kt:87)");
                    }
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(939005477, true, new C16821(function5, ui, voiceChoice2, onPick, onReasoning, function4), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    voiceChoice3 = voiceChoice2;
                    function6 = function4;
                    function1 = function5;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ModelSetupSectionsKt.RolesSection$lambda$5(ui, onPick, onReasoning, function6, function1, voiceChoice3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            voiceChoice2 = voiceChoice;
            if ((74899 & i3) == 74898) {
                if (i8 != 0) {
                    function4 = null;
                } else {
                    function4 = function3;
                }
                if (i4 != 0) {
                    function5 = null;
                } else {
                    function5 = function1;
                }
                if (i6 != 0) {
                    voiceChoice2 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-975917160, i3, -1, "com.wangzan101.mika.settings.ui.models.RolesSection (ModelSetupSections.kt:87)");
                }
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(939005477, true, new C16821(function5, ui, voiceChoice2, onPick, onReasoning, function4), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                voiceChoice3 = voiceChoice2;
                function6 = function4;
                function1 = function5;
            } else {
                if (i8 != 0) {
                    function4 = null;
                } else {
                    function4 = function3;
                }
                if (i4 != 0) {
                    function5 = null;
                } else {
                    function5 = function1;
                }
                if (i6 != 0) {
                    voiceChoice2 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-975917160, i3, -1, "com.wangzan101.mika.settings.ui.models.RolesSection (ModelSetupSections.kt:87)");
                }
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(939005477, true, new C16821(function5, ui, voiceChoice2, onPick, onReasoning, function4), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                voiceChoice3 = voiceChoice2;
                function6 = function4;
                function1 = function5;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ModelSetupSectionsKt.RolesSection$lambda$5(ui, onPick, onReasoning, function6, function1, voiceChoice3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= CpioConstants.C_ISBLK;
        function1 = function0;
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                voiceChoice2 = voiceChoice;
                if (composerStartRestartGroup.changed(voiceChoice2)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            if ((74899 & i3) == 74898) {
                if (i8 != 0) {
                    function4 = null;
                } else {
                    function4 = function3;
                }
                if (i4 != 0) {
                    function5 = null;
                } else {
                    function5 = function1;
                }
                if (i6 != 0) {
                    voiceChoice2 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-975917160, i3, -1, "com.wangzan101.mika.settings.ui.models.RolesSection (ModelSetupSections.kt:87)");
                }
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(939005477, true, new C16821(function5, ui, voiceChoice2, onPick, onReasoning, function4), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                voiceChoice3 = voiceChoice2;
                function6 = function4;
                function1 = function5;
            } else {
                if (i8 != 0) {
                    function4 = null;
                } else {
                    function4 = function3;
                }
                if (i4 != 0) {
                    function5 = null;
                } else {
                    function5 = function1;
                }
                if (i6 != 0) {
                    voiceChoice2 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-975917160, i3, -1, "com.wangzan101.mika.settings.ui.models.RolesSection (ModelSetupSections.kt:87)");
                }
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(939005477, true, new C16821(function5, ui, voiceChoice2, onPick, onReasoning, function4), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                voiceChoice3 = voiceChoice2;
                function6 = function4;
                function1 = function5;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ModelSetupSectionsKt.RolesSection$lambda$5(ui, onPick, onReasoning, function6, function1, voiceChoice3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        voiceChoice2 = voiceChoice;
        if ((74899 & i3) == 74898) {
            if (i8 != 0) {
                function4 = null;
            } else {
                function4 = function3;
            }
            if (i4 != 0) {
                function5 = null;
            } else {
                function5 = function1;
            }
            if (i6 != 0) {
                voiceChoice2 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-975917160, i3, -1, "com.wangzan101.mika.settings.ui.models.RolesSection (ModelSetupSections.kt:87)");
            }
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(939005477, true, new C16821(function5, ui, voiceChoice2, onPick, onReasoning, function4), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            voiceChoice3 = voiceChoice2;
            function6 = function4;
            function1 = function5;
        } else {
            if (i8 != 0) {
                function4 = null;
            } else {
                function4 = function3;
            }
            if (i4 != 0) {
                function5 = null;
            } else {
                function5 = function1;
            }
            if (i6 != 0) {
                voiceChoice2 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-975917160, i3, -1, "com.wangzan101.mika.settings.ui.models.RolesSection (ModelSetupSections.kt:87)");
            }
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(939005477, true, new C16821(function5, ui, voiceChoice2, onPick, onReasoning, function4), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            voiceChoice3 = voiceChoice2;
            function6 = function4;
            function1 = function5;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ModelSetupSectionsKt.RolesSection$lambda$5(ui, onPick, onReasoning, function6, function1, voiceChoice3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void SpeechSection(final ModelSetupUi ui, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(ui, "ui");
        Composer composerStartRestartGroup = composer.startRestartGroup(-297342841);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(ui) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-297342841, i2, -1, "com.wangzan101.mika.settings.ui.models.SpeechSection (ModelSetupSections.kt:121)");
            }
            if (function0 == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ModelSetupSectionsKt.SpeechSection$lambda$6(ui, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1714648230, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt.SpeechSection.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope GroupCard, Composer composer2, int i3) {
                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1714648230, i3, -1, "com.wangzan101.mika.settings.ui.models.SpeechSection.<anonymous> (ModelSetupSections.kt:124)");
                    }
                    ImageVector speech_icon = ModelsCopy.INSTANCE.getSPEECH_ICON();
                    String strStringResource = StringResources_androidKt.stringResource(R.string.role_speech, composer2, 0);
                    Function0<Unit> function1 = function0;
                    final ModelSetupUi modelSetupUi = ui;
                    RowsKt.m9161ListRowkE2Emc(speech_icon, strStringResource, null, true, 0L, null, null, null, 0L, function1, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1918582469, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt.SpeechSection.2.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                            invoke(rowScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope ListRow, Composer composer3, int i4) {
                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                            if ((i4 & 17) == 16 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1918582469, i4, -1, "com.wangzan101.mika.settings.ui.models.SpeechSection.<anonymous>.<anonymous> (ModelSetupSections.kt:125)");
                            }
                            RowsKt.RowValue(ModelsCopy.INSTANCE.speechLine(modelSetupUi).getTitle(), null, composer3, 0, 2);
                            RowsKt.RowChevron(composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 3072, 3072, 7668);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ModelSetupSectionsKt.SpeechSection$lambda$7(ui, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void ImageModelSection(final ModelSetupUi ui, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(ui, "ui");
        Composer composerStartRestartGroup = composer.startRestartGroup(-118880421);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(ui) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-118880421, i2, -1, "com.wangzan101.mika.settings.ui.models.ImageModelSection (ModelSetupSections.kt:133)");
            }
            if (function0 == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ModelSetupSectionsKt.ImageModelSection$lambda$8(ui, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1349257390, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt.ImageModelSection.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope GroupCard, Composer composer2, int i3) {
                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1349257390, i3, -1, "com.wangzan101.mika.settings.ui.models.ImageModelSection.<anonymous> (ModelSetupSections.kt:136)");
                    }
                    ImageVector image_icon = ModelsCopy.INSTANCE.getIMAGE_ICON();
                    String strStringResource = StringResources_androidKt.stringResource(R.string.role_image, composer2, 0);
                    Function0<Unit> function1 = function0;
                    final ModelSetupUi modelSetupUi = ui;
                    RowsKt.m9161ListRowkE2Emc(image_icon, strStringResource, null, true, 0L, null, null, null, 0L, function1, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1887148529, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt.ImageModelSection.2.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                            invoke(rowScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope ListRow, Composer composer3, int i4) {
                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                            if ((i4 & 17) == 16 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1887148529, i4, -1, "com.wangzan101.mika.settings.ui.models.ImageModelSection.<anonymous>.<anonymous> (ModelSetupSections.kt:137)");
                            }
                            RowsKt.RowValue(ModelsCopy.INSTANCE.imageLine(modelSetupUi).getTitle(), null, composer3, 0, 2);
                            RowsKt.RowChevron(composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 3072, 3072, 7668);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ModelSetupSectionsKt.ImageModelSection$lambda$9(ui, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void VoiceCatalogSection(final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(889591278);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(889591278, i2, -1, "com.wangzan101.mika.settings.ui.models.VoiceCatalogSection (ModelSetupSections.kt:145)");
            }
            if (function0 == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ModelSetupSectionsKt.VoiceCatalogSection$lambda$10(function0, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1588090245, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt.VoiceCatalogSection.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope GroupCard, Composer composer2, int i3) {
                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1588090245, i3, -1, "com.wangzan101.mika.settings.ui.models.VoiceCatalogSection.<anonymous> (ModelSetupSections.kt:148)");
                    }
                    RowsKt.m9161ListRowkE2Emc(ModelsCopy.INSTANCE.getVOICE_ICON(), StringResources_androidKt.stringResource(R.string.models_voice_catalog, composer2, 0), null, true, 0L, null, null, null, 0L, function0, null, 0, null, ComposableSingletons$ModelSetupSectionsKt.INSTANCE.m8710getLambda$1665933382$app_release(), composer2, 3072, 3072, 7668);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSectionsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ModelSetupSectionsKt.VoiceCatalogSection$lambda$11(function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
