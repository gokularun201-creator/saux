package com.wangzan101.mika.settings.ui.models;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.graphics.Color;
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
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.settings.RoleChoice;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ModelFallbackSection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u001aS\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0001¢\u0006\u0002\u0010\n¨\u0006\u000b²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u008e\u0002²\u0006\f\u0010\u000e\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002"}, d2 = {"FallbackSection", "", "ui", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;", InterfacesKt.DESCRIBED_ROLE, "Lcom/wangzan101/mika/core/model/ModelRole;", "onPickFallback", "Lkotlin/Function2;", "", "onClearFallback", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;Lcom/wangzan101/mika/core/model/ModelRole;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "app_release", UiStates.EXPANDED, "", "removingSlot"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ModelFallbackSectionKt {

    /* JADX INFO: compiled from: ModelFallbackSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ModelRole.values().length];
            try {
                iArr[ModelRole.Main.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ModelRole.Vision.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ModelRole.Light.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FallbackSection$lambda$0(ModelSetupUi modelSetupUi, ModelRole modelRole, Function2 function2, Function2 function3, int i, int i2, Composer composer, int i3) {
        FallbackSection(modelSetupUi, modelRole, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FallbackSection$lambda$12(ModelSetupUi modelSetupUi, ModelRole modelRole, Function2 function2, Function2 function3, int i, int i2, Composer composer, int i3) {
        FallbackSection(modelSetupUi, modelRole, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void FallbackSection(final ModelSetupUi ui, ModelRole modelRole, final Function2<? super ModelRole, ? super Integer, Unit> onPickFallback, final Function2<? super ModelRole, ? super Integer, Unit> onClearFallback, Composer composer, final int i, final int i2) {
        int i3;
        boolean z;
        String str;
        ModelRole modelRole2;
        final ModelRole modelRole3;
        final String unset;
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(onPickFallback, "onPickFallback");
        Intrinsics.checkNotNullParameter(onClearFallback, "onClearFallback");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1795249460);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(ui) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modelRole == null ? -1 : modelRole.ordinal()) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onPickFallback) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onClearFallback) ? 2048 : 1024;
        }
        if ((i3 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            ModelRole modelRole4 = i4 != 0 ? ModelRole.Main : modelRole;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1795249460, i3, -1, "com.wangzan101.mika.settings.ui.models.FallbackSection (ModelFallbackSection.kt:49)");
            }
            int i5 = WhenMappings.$EnumSwitchMapping$0[modelRole4.ordinal()];
            if (i5 == 1) {
                z = ui.getRoles().getMain() != null;
            } else if (i5 == 2) {
                z = ui.getRoles().getVision() instanceof RoleChoice.Model;
            } else {
                if (i5 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                z = ui.getRoles().getLight() instanceof RoleChoice.Model;
            }
            if (!z) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final ModelRole modelRole5 = modelRole4;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelFallbackSectionKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ModelFallbackSectionKt.FallbackSection$lambda$0(ui, modelRole5, onPickFallback, onClearFallback, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            List<String> listFallbacks = ui.getRoles().fallbacks(modelRole4);
            final String strRoleLabel = ModelsCopy.INSTANCE.roleLabel(modelRole4);
            List<String> list = listFallbacks;
            boolean zIsEmpty = list.isEmpty();
            boolean z2 = !zIsEmpty;
            Object[] objArr = {modelRole4.name()};
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelFallbackSectionKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelFallbackSectionKt.FallbackSection$lambda$2$lambda$1();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            Object[] objArr2 = {modelRole4.name()};
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelFallbackSectionKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelFallbackSectionKt.FallbackSection$lambda$6$lambda$5();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ModelRole modelRole6 = modelRole4;
            Object obj = null;
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-972176225, true, new AnonymousClass2(mutableState, colors, z2, ui, modelRole4, listFallbacks, strRoleLabel, 8, onPickFallback, mutableState2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            Integer numFallbackSection$lambda$7 = FallbackSection$lambda$7(mutableState2);
            composerStartRestartGroup.startReplaceGroup(1342513735);
            if (numFallbackSection$lambda$7 == null || !CollectionsKt.getIndices(list).contains(numFallbackSection$lambda$7.intValue())) {
                str = strRoleLabel;
                modelRole2 = modelRole6;
            } else {
                String str2 = listFallbacks.get(numFallbackSection$lambda$7.intValue());
                for (Object obj2 : ui.getConfigs()) {
                    if (Intrinsics.areEqual(((ProviderConfig) obj2).getId(), str2)) {
                        obj = obj2;
                        break;
                    }
                }
                ProviderConfig providerConfig = (ProviderConfig) obj;
                if (providerConfig == null || (unset = providerConfig.getModel()) == null) {
                    unset = ModelsCopy.INSTANCE.getUNSET();
                }
                composerStartRestartGroup.startReplaceGroup(5004770);
                boolean zChanged = composerStartRestartGroup.changed(mutableState2);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelFallbackSectionKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelFallbackSectionKt.FallbackSection$lambda$11$lambda$10(mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                modelRole2 = modelRole6;
                str = strRoleLabel;
                DialogKt.MikaDialog((Function0) objRememberedValue3, null, ComposableSingletons$ModelFallbackSectionKt.INSTANCE.m8701getLambda$834268025$app_release(), ComposableLambdaKt.rememberComposableLambda(1358245768, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelFallbackSectionKt.FallbackSection.4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i6) {
                        if ((i6 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1358245768, i6, -1, "com.wangzan101.mika.settings.ui.models.FallbackSection.<anonymous> (ModelFallbackSection.kt:312)");
                        }
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.model_fallback_remove_body, new Object[]{unset, strRoleLabel}, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-744207735, true, new AnonymousClass5(mutableState2, onClearFallback, modelRole6, colors), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1448306058, true, new AnonymousClass6(mutableState2), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224640, 66);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (!zIsEmpty && FallbackSection$lambda$3(mutableState)) {
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.model_fallback_footer_note, new Object[]{str}, composerStartRestartGroup, 0), null, 0L, composerStartRestartGroup, 0, 6);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modelRole3 = modelRole2;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modelRole3 = modelRole;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelFallbackSectionKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return ModelFallbackSectionKt.FallbackSection$lambda$12(ui, modelRole3, onPickFallback, onClearFallback, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState FallbackSection$lambda$2$lambda$1() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FallbackSection$lambda$3(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FallbackSection$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState FallbackSection$lambda$6$lambda$5() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer FallbackSection$lambda$7(MutableState<Integer> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelFallbackSectionKt$FallbackSection$2, reason: invalid class name */
    /* JADX INFO: compiled from: ModelFallbackSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ MutableState<Boolean> $expanded$delegate;
        final /* synthetic */ List<String> $fallbacks;
        final /* synthetic */ boolean $hasAny;
        final /* synthetic */ int $maxBackups;
        final /* synthetic */ Function2<ModelRole, Integer, Unit> $onPickFallback;
        final /* synthetic */ MutableState<Integer> $removingSlot$delegate;
        final /* synthetic */ ModelRole $role;
        final /* synthetic */ String $roleLabel;
        final /* synthetic */ ModelSetupUi $ui;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(MutableState<Boolean> mutableState, MikaColors mikaColors, boolean z, ModelSetupUi modelSetupUi, ModelRole modelRole, List<String> list, String str, int i, Function2<? super ModelRole, ? super Integer, Unit> function2, MutableState<Integer> mutableState2) {
            this.$expanded$delegate = mutableState;
            this.$c = mikaColors;
            this.$hasAny = z;
            this.$ui = modelSetupUi;
            this.$role = modelRole;
            this.$fallbacks = list;
            this.$roleLabel = str;
            this.$maxBackups = i;
            this.$onPickFallback = function2;
            this.$removingSlot$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            ModelFallbackSectionKt.FallbackSection$lambda$4(mutableState, !ModelFallbackSectionKt.FallbackSection$lambda$3(mutableState));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$28$lambda$23$lambda$14$lambda$13(Function2 function2, ModelRole modelRole, int i) {
            function2.invoke(modelRole, Integer.valueOf(i));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$28$lambda$23$lambda$22$lambda$20$lambda$19(int i, MutableState mutableState) {
            ModelFallbackSectionKt.FallbackSection$lambda$8(mutableState, Integer.valueOf(i));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$28$lambda$25$lambda$24(Function2 function2, ModelRole modelRole, List list) {
            function2.invoke(modelRole, Integer.valueOf(list.size()));
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:105:0x064e  */
        /* JADX WARN: Code duplicated, block: B:108:0x0664  */
        /* JADX WARN: Code duplicated, block: B:117:0x0688  */
        /* JADX WARN: Code duplicated, block: B:266:0x1183  */
        /* JADX WARN: Code duplicated, block: B:337:0x068b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:339:0x0648 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:341:0x0676 A[SYNTHETIC] */
        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            String str;
            String str2;
            String str3;
            String str4;
            int i2;
            String strStringResource;
            String str5;
            String strSubstringAfterLast$default;
            ArrayList arrayList;
            Iterator<T> it;
            Object next;
            ProviderConfig providerConfig;
            String strSubstringAfterLast$default2;
            String model;
            String model2;
            String str6;
            String str7;
            MikaColors mikaColors;
            String str8;
            String str9;
            ModelSetupUi modelSetupUi;
            String str10;
            String str11;
            String str12;
            String str13;
            String strStringResource2;
            Object next2;
            String unset;
            String name;
            String strProviderName;
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-972176225, i, -1, "com.wangzan101.mika.settings.ui.models.FallbackSection.<anonymous> (ModelFallbackSection.kt:67)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(this.$expanded$delegate);
            final MutableState<Boolean> mutableState = this.$expanded$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelFallbackSectionKt$FallbackSection$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelFallbackSectionKt.AnonymousClass2.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            float f = 16;
            Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(ClickableKt.m271clickableXHw0xAI$default(modifierFillMaxWidth$default, false, null, null, (Function0) objRememberedValue, 7, null), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(13));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            float f2 = 14;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f2));
            boolean z = this.$hasAny;
            MikaColors mikaColors2 = this.$c;
            ModelSetupUi modelSetupUi2 = this.$ui;
            ModelRole modelRole = this.$role;
            List<String> list = this.$fallbacks;
            String str14 = this.$roleLabel;
            MutableState<Boolean> mutableState2 = this.$expanded$delegate;
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM684paddingVpY3zN4);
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
            Modifier modifierM237backgroundbw27NRU = BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(36)), z ? Color.m3841copywmQWz5c$default(mikaColors2.getAccent(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null) : mikaColors2.getNeutralSoft(), MikaShapes.INSTANCE.getTile());
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM237backgroundbw27NRU);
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
            IconKt.m1832Iconww6aTOc(ModelsCopy.INSTANCE.getFALLBACK_ICON(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(18)), z ? mikaColors2.getAccent() : mikaColors2.getInk3(), composer, 432, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, centerVertically2, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor4);
            } else {
                composer.useNode();
            }
            Composer composerM3335constructorimpl4 = Updater.m3335constructorimpl(composer);
            Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.model_fallback_chain_title, new Object[]{str14}, composer, 0), RowScopeInstance.INSTANCE.weight(Modifier.INSTANCE, 1.0f, false), mikaColors2.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBodyStrong(), composer, 0, 1575984, 55288);
            composer.startReplaceGroup(-1518865910);
            if (z) {
                Modifier modifierM684paddingVpY3zN5 = PaddingKt.m684paddingVpY3zN4(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, Color.m3841copywmQWz5c$default(mikaColors2.getAccent(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), MikaShapes.INSTANCE.getPill()), Dp.m6302constructorimpl(7), Dp.m6302constructorimpl(2));
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer, modifierM684paddingVpY3zN5);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor5);
                } else {
                    composer.useNode();
                }
                Composer composerM3335constructorimpl5 = Updater.m3335constructorimpl(composer);
                Updater.m3342setimpl(composerM3335constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                    composerM3335constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM3335constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                }
                Updater.m3342setimpl(composerM3335constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.model_fallback_active_count, new Object[]{Integer.valueOf(list.size())}, composer, 0);
                TextStyle micro = MikaType.INSTANCE.getMicro();
                str3 = "C73@3429L9:Box.kt#2w3rfo";
                str4 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                str2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                str = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo";
                TextKt.m2375Text4IGK_g(strStringResource3, (Modifier) null, mikaColors2.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, micro.m5813copyp1EtxEg((16777183 & 1) != 0 ? micro.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? micro.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? micro.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? micro.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? micro.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? micro.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? micro.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? micro.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? micro.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? micro.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? micro.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? micro.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? micro.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? micro.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? micro.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? micro.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? micro.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? micro.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? micro.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? micro.platformStyle : null, (16777183 & 1048576) != 0 ? micro.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? micro.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? micro.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? micro.paragraphStyle.getTextMotion() : null), composer, 0, 3072, 57338);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
            } else {
                str = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo";
                str2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                str3 = "C73@3429L9:Box.kt#2w3rfo";
                str4 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ModelFallbackSectionKt.FallbackSection$lambda$3(mutableState2)) {
                composer.startReplaceGroup(631893632);
                strStringResource = StringResources_androidKt.stringResource(R.string.model_fallback_collapse_hint, composer, 0);
                composer.endReplaceGroup();
                i2 = 2;
            } else if (z) {
                composer.startReplaceGroup(632013168);
                composer.endReplaceGroup();
                ProviderConfig providerConfigConfigFor = modelSetupUi2.configFor(modelRole);
                if (providerConfigConfigFor == null || (model2 = providerConfigConfigFor.getModel()) == null) {
                    str5 = null;
                    i2 = 2;
                } else {
                    str5 = null;
                    i2 = 2;
                    strSubstringAfterLast$default = StringsKt.substringAfterLast$default(model2, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
                    if (strSubstringAfterLast$default == null) {
                    }
                    arrayList = new ArrayList();
                    for (String str15 : list) {
                        it = modelSetupUi2.getConfigs().iterator();
                        do {
                            if (it.hasNext()) {
                                next = str5;
                                break;
                            }
                            next = it.next();
                        } while (!Intrinsics.areEqual(((ProviderConfig) next).getId(), str15));
                        providerConfig = (ProviderConfig) next;
                        if (providerConfig != null || (model = providerConfig.getModel()) == null) {
                            strSubstringAfterLast$default2 = str5;
                        } else {
                            strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(model, IOUtils.DIR_SEPARATOR_UNIX, str5, i2, str5);
                        }
                        if (strSubstringAfterLast$default2 != null) {
                            arrayList.add(strSubstringAfterLast$default2);
                        }
                    }
                    strStringResource = CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) CollectionsKt.listOf(strSubstringAfterLast$default), (Iterable) arrayList), " ➔ ", null, null, 0, null, null, 62, null);
                }
                strSubstringAfterLast$default = "Primary";
                arrayList = new ArrayList();
                while (r4.hasNext()) {
                    it = modelSetupUi2.getConfigs().iterator();
                    do {
                        if (it.hasNext()) {
                            next = str5;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((ProviderConfig) next).getId(), str15));
                    providerConfig = (ProviderConfig) next;
                    if (providerConfig != null) {
                        strSubstringAfterLast$default2 = str5;
                    } else {
                        strSubstringAfterLast$default2 = str5;
                    }
                    if (strSubstringAfterLast$default2 != null) {
                        arrayList.add(strSubstringAfterLast$default2);
                    }
                }
                strStringResource = CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) CollectionsKt.listOf(strSubstringAfterLast$default), (Iterable) arrayList), " ➔ ", null, null, 0, null, null, 62, null);
            } else {
                i2 = 2;
                composer.startReplaceGroup(632403520);
                strStringResource = StringResources_androidKt.stringResource(R.string.model_fallback_empty_preview, composer, 0);
                composer.endReplaceGroup();
            }
            TextKt.m2375Text4IGK_g(strStringResource, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(i2), 0.0f, 0.0f, 13, null), mikaColors2.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 48, 1575984, 55288);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getChevron(), ModelFallbackSectionKt.FallbackSection$lambda$3(mutableState2) ? "Collapse" : "Expand", RotateKt.rotate(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), ModelFallbackSectionKt.FallbackSection$lambda$3(mutableState2) ? 90.0f : 0.0f), mikaColors2.getInk3(), composer, 6, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ModelFallbackSectionKt.FallbackSection$lambda$3(this.$expanded$delegate)) {
                float f3 = 12;
                Modifier modifierClip = ClipKt.clip(BorderKt.m249borderxT4_qwU(BackgroundKt.m237backgroundbw27NRU(PaddingKt.m687paddingqDBjuR0$default(PaddingKt.m685paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(f3), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(f3), 7, null), this.$c.getFill(), MikaShapes.INSTANCE.getCard()), Dp.m6302constructorimpl((float) 0.5d), this.$c.getEdge(), MikaShapes.INSTANCE.getCard()), MikaShapes.INSTANCE.getCard());
                ModelSetupUi modelSetupUi3 = this.$ui;
                ModelRole modelRole2 = this.$role;
                List<String> list2 = this.$fallbacks;
                int i3 = this.$maxBackups;
                Function2<ModelRole, Integer, Unit> function2 = this.$onPickFallback;
                MikaColors mikaColors3 = this.$c;
                MutableState<Integer> mutableState3 = this.$removingSlot$delegate;
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                String str16 = str2;
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, str16);
                int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer, modifierClip);
                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                MutableState<Integer> mutableState4 = mutableState3;
                Function2<ModelRole, Integer, Unit> function3 = function2;
                String str17 = str4;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, str17);
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor6);
                } else {
                    composer.useNode();
                }
                Composer composerM3335constructorimpl6 = Updater.m3335constructorimpl(composer);
                Updater.m3342setimpl(composerM3335constructorimpl6, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                    composerM3335constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                    composerM3335constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                }
                Updater.m3342setimpl(composerM3335constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ProviderConfig providerConfigConfigFor2 = modelSetupUi3.configFor(modelRole2);
                composer.startReplaceGroup(-1967200946);
                if (providerConfigConfigFor2 != null) {
                    Modifier modifierM684paddingVpY3zN6 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(11));
                    Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_6 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f3));
                    ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_6, centerVertically3, composer, 54);
                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, str16);
                    int currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                    CompositionLocalMap currentCompositionLocalMap7 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer, modifierM684paddingVpY3zN6);
                    Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer, -692256719, str17);
                    if (!(composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer.createNode(constructor7);
                    } else {
                        composer.useNode();
                    }
                    Composer composerM3335constructorimpl7 = Updater.m3335constructorimpl(composer);
                    Updater.m3342setimpl(composerM3335constructorimpl7, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl7.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                        composerM3335constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                        composerM3335constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash7);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    Modifier modifierM237backgroundbw27NRU2 = BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(28)), Color.m3841copywmQWz5c$default(mikaColors3.getAccent(), 0.14f, 0.0f, 0.0f, 0.0f, 14, null), MikaShapes.INSTANCE.getTile());
                    Alignment center2 = Alignment.INSTANCE.getCenter();
                    String str18 = str;
                    ComposerKt.sourceInformationMarkerStart(composer, 733328855, str18);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, str16);
                    int currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                    CompositionLocalMap currentCompositionLocalMap8 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composer, modifierM237backgroundbw27NRU2);
                    Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer, -692256719, str17);
                    if (!(composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer.createNode(constructor8);
                    } else {
                        composer.useNode();
                    }
                    Composer composerM3335constructorimpl8 = Updater.m3335constructorimpl(composer);
                    Updater.m3342setimpl(composerM3335constructorimpl8, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl8.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl8.rememberedValue(), Integer.valueOf(currentCompositeKeyHash8))) {
                        composerM3335constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                        composerM3335constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash8);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                    String str19 = str3;
                    ComposerKt.sourceInformationMarkerStart(composer, -2146769399, str19);
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                    TextStyle caption = MikaType.INSTANCE.getCaption();
                    mikaColors = mikaColors3;
                    str13 = str18;
                    str12 = str19;
                    str11 = "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo";
                    str10 = "C101@5126L9:Row.kt#2w3rfo";
                    TextKt.m2375Text4IGK_g("1", (Modifier) null, mikaColors3.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption.m5813copyp1EtxEg((16777183 & 1) != 0 ? caption.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption.platformStyle : null, (16777183 & 1048576) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), composer, 6, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, str16);
                    int currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                    CompositionLocalMap currentCompositionLocalMap9 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default2);
                    Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer, -692256719, str17);
                    if (!(composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer.createNode(constructor9);
                    } else {
                        composer.useNode();
                    }
                    Composer composerM3335constructorimpl9 = Updater.m3335constructorimpl(composer);
                    Updater.m3342setimpl(composerM3335constructorimpl9, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl9.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl9.rememberedValue(), Integer.valueOf(currentCompositeKeyHash9))) {
                        composerM3335constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                        composerM3335constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash9);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl9, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    str9 = "C88@4444L9:Column.kt#2w3rfo";
                    str8 = str17;
                    str7 = str16;
                    str6 = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo";
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.model_fallback_primary_badge, composer, 0), (Modifier) null, mikaColors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 0, 1575936, 57338);
                    float f4 = 1;
                    TextKt.m2375Text4IGK_g(providerConfigConfigFor2.getModel(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f4), 0.0f, 0.0f, 13, null), mikaColors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBodyStrong(), composer, 48, 1575984, 55224);
                    modelSetupUi = modelSetupUi3;
                    Provider providerProviderOf = modelSetupUi.providerOf(providerConfigConfigFor2);
                    String name2 = (providerProviderOf == null || (strProviderName = ModelsCopy.INSTANCE.providerName(providerProviderOf)) == null) ? providerConfigConfigFor2.getName() : strProviderName;
                    composer.startReplaceGroup(-1968859651);
                    if (name2.length() > 0) {
                        TextKt.m2375Text4IGK_g(name2, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f4), 0.0f, 0.0f, 13, null), mikaColors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 48, 1575984, 55288);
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
                    str6 = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo";
                    str7 = str16;
                    mikaColors = mikaColors3;
                    str8 = str17;
                    str9 = "C88@4444L9:Column.kt#2w3rfo";
                    modelSetupUi = modelSetupUi3;
                    str10 = "C101@5126L9:Row.kt#2w3rfo";
                    str11 = "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo";
                    str12 = str3;
                    str13 = str;
                }
                composer.endReplaceGroup();
                Composer composer2 = composer;
                composer2.startReplaceGroup(-1967124325);
                List<String> list3 = list2;
                final int i4 = 0;
                for (Object obj : list3) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String str20 = (String) obj;
                    RowsKt.m9158HairlinekHDZbjc(Dp.m6302constructorimpl(f2), composer2, 6, 0);
                    Iterator<T> it2 = modelSetupUi.getConfigs().iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                    } while (!Intrinsics.areEqual(((ProviderConfig) next2).getId(), str20));
                    ProviderConfig providerConfig2 = (ProviderConfig) next2;
                    Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    composer2.startReplaceGroup(-1746271574);
                    final Function2<ModelRole, Integer, Unit> function4 = function3;
                    final ModelRole modelRole3 = modelRole2;
                    boolean zChanged2 = composer2.changed(function4) | composer2.changed(modelRole3.ordinal()) | composer2.changed(i4);
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelFallbackSectionKt$FallbackSection$2$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelFallbackSectionKt.AnonymousClass2.invoke$lambda$28$lambda$23$lambda$14$lambda$13(function4, modelRole3, i4);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue2);
                    }
                    composer.endReplaceGroup();
                    modelRole2 = modelRole3;
                    Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(modifierFillMaxWidth$default2, false, null, null, (Function0) objRememberedValue2, 7, null);
                    String lowerCase = modelRole2.name().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    Modifier modifierM684paddingVpY3zN7 = PaddingKt.m684paddingVpY3zN4(TestTagKt.testTag(modifierM271clickableXHw0xAI$default, "role-fallback-" + lowerCase + "-" + i4), Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(11));
                    Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_7 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f3));
                    String str21 = str11;
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, str21);
                    MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_7, centerVertically4, composer2, 54);
                    String str22 = str7;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, str22);
                    int currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap10 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composer2, modifierM684paddingVpY3zN7);
                    Function0<ComposeUiNode> constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                    List<String> list4 = list3;
                    String str23 = str8;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, str23);
                    if (!(composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer2.createNode(constructor10);
                    } else {
                        composer.useNode();
                    }
                    Composer composerM3335constructorimpl10 = Updater.m3335constructorimpl(composer);
                    Updater.m3342setimpl(composerM3335constructorimpl10, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl10, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl10.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl10.rememberedValue(), Integer.valueOf(currentCompositeKeyHash10))) {
                        composerM3335constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                        composerM3335constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash10);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl10, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                    String str24 = str10;
                    ComposerKt.sourceInformationMarkerStart(composer2, -407840262, str24);
                    RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                    Modifier modifierM237backgroundbw27NRU3 = BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(28)), mikaColors.getSurface(), MikaShapes.INSTANCE.getTile());
                    Alignment center3 = Alignment.INSTANCE.getCenter();
                    String str25 = str13;
                    ComposerKt.sourceInformationMarkerStart(composer2, 733328855, str25);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, str22);
                    int currentCompositeKeyHash11 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap11 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composer2, modifierM237backgroundbw27NRU3);
                    Function0<ComposeUiNode> constructor11 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, str23);
                    if (!(composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer2.createNode(constructor11);
                    } else {
                        composer.useNode();
                    }
                    Composer composerM3335constructorimpl11 = Updater.m3335constructorimpl(composer);
                    Updater.m3342setimpl(composerM3335constructorimpl11, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl11, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl11.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl11.rememberedValue(), Integer.valueOf(currentCompositeKeyHash11))) {
                        composerM3335constructorimpl11.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash11));
                        composerM3335constructorimpl11.apply(Integer.valueOf(currentCompositeKeyHash11), setCompositeKeyHash11);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl11, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                    String str26 = str12;
                    ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, str26);
                    BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                    String strValueOf = String.valueOf(i4 + 2);
                    TextStyle caption2 = MikaType.INSTANCE.getCaption();
                    final int i6 = i4;
                    TextKt.m2375Text4IGK_g(strValueOf, (Modifier) null, mikaColors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption2.m5813copyp1EtxEg((16777183 & 1) != 0 ? caption2.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? caption2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption2.platformStyle : null, (16777183 & 1048576) != 0 ? caption2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption2.paragraphStyle.getTextMotion() : null), composer, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    Modifier modifierWeight$default3 = RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null);
                    String str27 = str6;
                    ComposerKt.sourceInformationMarkerStart(composer, -483455358, str27);
                    MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, str22);
                    int currentCompositeKeyHash12 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                    CompositionLocalMap currentCompositionLocalMap12 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default3);
                    Function0<ComposeUiNode> constructor12 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer, -692256719, str23);
                    if (!(composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer.createNode(constructor12);
                    } else {
                        composer.useNode();
                    }
                    Composer composerM3335constructorimpl12 = Updater.m3335constructorimpl(composer);
                    Updater.m3342setimpl(composerM3335constructorimpl12, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl12, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl12.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl12.rememberedValue(), Integer.valueOf(currentCompositeKeyHash12))) {
                        composerM3335constructorimpl12.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash12));
                        composerM3335constructorimpl12.apply(Integer.valueOf(currentCompositeKeyHash12), setCompositeKeyHash12);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl12, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                    String str28 = str9;
                    ComposerKt.sourceInformationMarkerStart(composer, -384784025, str28);
                    ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.model_fallback_backup_badge, new Object[]{Integer.valueOf(i5)}, composer, 0), (Modifier) null, mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 0, 1575936, 57338);
                    if (providerConfig2 == null || (unset = providerConfig2.getModel()) == null) {
                        unset = ModelsCopy.INSTANCE.getUNSET();
                    }
                    float f5 = 1;
                    TextKt.m2375Text4IGK_g(unset, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f5), 0.0f, 0.0f, 13, null), providerConfig2 == null ? mikaColors.getInk3() : mikaColors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBodyStrong(), composer, 48, 1575984, 55224);
                    ModelSetupUi modelSetupUi4 = modelSetupUi;
                    if (providerConfig2 == null) {
                        name = "";
                    } else {
                        Provider providerProviderOf2 = modelSetupUi4.providerOf(providerConfig2);
                        if (providerProviderOf2 == null || (name = ModelsCopy.INSTANCE.providerName(providerProviderOf2)) == null) {
                            name = providerConfig2.getName();
                        }
                        if (name == null) {
                            name = "";
                        }
                    }
                    String str29 = name;
                    composer.startReplaceGroup(-581239182);
                    if (str29.length() > 0) {
                        TextKt.m2375Text4IGK_g(str29, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f5), 0.0f, 0.0f, 13, null), mikaColors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 48, 1575984, 55288);
                    }
                    composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    Modifier modifierClip2 = ClipKt.clip(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(32)), MikaShapes.INSTANCE.getPill());
                    composer.startReplaceGroup(-1633490746);
                    final MutableState<Integer> mutableState5 = mutableState4;
                    boolean zChanged3 = composer.changed(mutableState5) | composer.changed(i6);
                    Object objRememberedValue3 = composer.rememberedValue();
                    if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelFallbackSectionKt$FallbackSection$2$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelFallbackSectionKt.AnonymousClass2.invoke$lambda$28$lambda$23$lambda$22$lambda$20$lambda$19(i6, mutableState5);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue3);
                    }
                    composer.endReplaceGroup();
                    Modifier modifierM271clickableXHw0xAI$default2 = ClickableKt.m271clickableXHw0xAI$default(modifierClip2, false, null, null, (Function0) objRememberedValue3, 7, null);
                    Alignment center4 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composer, 733328855, str25);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(center4, false);
                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, str22);
                    int currentCompositeKeyHash13 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                    CompositionLocalMap currentCompositionLocalMap13 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composer, modifierM271clickableXHw0xAI$default2);
                    Function0<ComposeUiNode> constructor13 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer, -692256719, str23);
                    if (!(composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer.createNode(constructor13);
                    } else {
                        composer.useNode();
                    }
                    Composer composerM3335constructorimpl13 = Updater.m3335constructorimpl(composer);
                    Updater.m3342setimpl(composerM3335constructorimpl13, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl13, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl13.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl13.rememberedValue(), Integer.valueOf(currentCompositeKeyHash13))) {
                        composerM3335constructorimpl13.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash13));
                        composerM3335constructorimpl13.apply(Integer.valueOf(currentCompositeKeyHash13), setCompositeKeyHash13);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl13, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer, -2146769399, str26);
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getClose(), "Remove backup", SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), mikaColors.getInk3(), composer, 438, 0);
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
                    str13 = str25;
                    mutableState4 = mutableState5;
                    str7 = str22;
                    str8 = str23;
                    i4 = i5;
                    str9 = str28;
                    str6 = str27;
                    modelSetupUi = modelSetupUi4;
                    function3 = function4;
                    str11 = str21;
                    str10 = str24;
                    str12 = str26;
                    composer2 = composer;
                    list3 = list4;
                }
                final List<String> list5 = list3;
                Composer composer3 = composer2;
                final Function2<ModelRole, Integer, Unit> function5 = function3;
                String str30 = str13;
                String str31 = str11;
                String str32 = str12;
                String str33 = str10;
                String str34 = str8;
                String str35 = str7;
                composer.endReplaceGroup();
                composer3.startReplaceGroup(-1967019592);
                if (list5.size() < i3) {
                    RowsKt.m9158HairlinekHDZbjc(Dp.m6302constructorimpl(f2), composer3, 6, 0);
                    Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    composer3.startReplaceGroup(-1746271574);
                    final ModelRole modelRole4 = modelRole2;
                    boolean zChanged4 = composer3.changed(function5) | composer3.changed(modelRole4.ordinal()) | composer3.changedInstance(list5);
                    Object objRememberedValue4 = composer.rememberedValue();
                    if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelFallbackSectionKt$FallbackSection$2$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelFallbackSectionKt.AnonymousClass2.invoke$lambda$28$lambda$25$lambda$24(function5, modelRole4, list5);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue4);
                    }
                    composer.endReplaceGroup();
                    Modifier modifierM271clickableXHw0xAI$default3 = ClickableKt.m271clickableXHw0xAI$default(modifierFillMaxWidth$default3, false, null, null, (Function0) objRememberedValue4, 7, null);
                    String lowerCase2 = modelRole4.name().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    Modifier modifierM684paddingVpY3zN8 = PaddingKt.m684paddingVpY3zN4(TestTagKt.testTag(modifierM271clickableXHw0xAI$default3, "role-fallback-" + lowerCase2 + "-" + list5.size()), Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(f3));
                    Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_8 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f3));
                    ComposerKt.sourceInformationMarkerStart(composer3, 693286680, str31);
                    MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_8, centerVertically5, composer3, 54);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, str35);
                    int currentCompositeKeyHash14 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap14 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composer3, modifierM684paddingVpY3zN8);
                    Function0<ComposeUiNode> constructor14 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -692256719, str34);
                    if (!(composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer3.createNode(constructor14);
                    } else {
                        composer.useNode();
                    }
                    Composer composerM3335constructorimpl14 = Updater.m3335constructorimpl(composer);
                    Updater.m3342setimpl(composerM3335constructorimpl14, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl14, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl14.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl14.rememberedValue(), Integer.valueOf(currentCompositeKeyHash14))) {
                        composerM3335constructorimpl14.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash14));
                        composerM3335constructorimpl14.apply(Integer.valueOf(currentCompositeKeyHash14), setCompositeKeyHash14);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl14, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, -407840262, str33);
                    RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                    Modifier modifierM237backgroundbw27NRU4 = BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(28)), Color.m3841copywmQWz5c$default(mikaColors.getAccent(), 0.08f, 0.0f, 0.0f, 0.0f, 14, null), MikaShapes.INSTANCE.getTile());
                    Alignment center5 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composer3, 733328855, str30);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(center5, false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, str35);
                    int currentCompositeKeyHash15 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap15 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composer3, modifierM237backgroundbw27NRU4);
                    Function0<ComposeUiNode> constructor15 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -692256719, str34);
                    if (!(composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer3.createNode(constructor15);
                    } else {
                        composer.useNode();
                    }
                    Composer composerM3335constructorimpl15 = Updater.m3335constructorimpl(composer);
                    Updater.m3342setimpl(composerM3335constructorimpl15, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl15, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl15.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl15.rememberedValue(), Integer.valueOf(currentCompositeKeyHash15))) {
                        composerM3335constructorimpl15.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash15));
                        composerM3335constructorimpl15.apply(Integer.valueOf(currentCompositeKeyHash15), setCompositeKeyHash15);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl15, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, -2146769399, str32);
                    BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getPlus(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(15)), mikaColors.getAccent(), composer, 438, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    if (list5.isEmpty()) {
                        composer3.startReplaceGroup(-172717111);
                        strStringResource2 = StringResources_androidKt.stringResource(R.string.model_fallback_add_first, composer3, 0);
                        composer.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(-172714421);
                        strStringResource2 = StringResources_androidKt.stringResource(R.string.model_fallback_add_another, new Object[]{Integer.valueOf(list5.size() + 1), Integer.valueOf(i3)}, composer3, 0);
                        composer.endReplaceGroup();
                    }
                    TextKt.m2375Text4IGK_g(strStringResource2, (Modifier) null, mikaColors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBodyStrong(), composer, 0, 1575984, 55290);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FallbackSection$lambda$11$lambda$10(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelFallbackSectionKt$FallbackSection$5, reason: invalid class name */
    /* JADX INFO: compiled from: ModelFallbackSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ Function2<ModelRole, Integer, Unit> $onClearFallback;
        final /* synthetic */ MutableState<Integer> $removingSlot$delegate;
        final /* synthetic */ ModelRole $role;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass5(MutableState<Integer> mutableState, Function2<? super ModelRole, ? super Integer, Unit> function2, ModelRole modelRole, MikaColors mikaColors) {
            this.$removingSlot$delegate = mutableState;
            this.$onClearFallback = function2;
            this.$role = modelRole;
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
                ComposerKt.traceEventStart(-744207735, i, -1, "com.wangzan101.mika.settings.ui.models.FallbackSection.<anonymous> (ModelFallbackSection.kt:315)");
            }
            composer.startReplaceGroup(-1746271574);
            boolean zChanged = composer.changed(this.$removingSlot$delegate) | composer.changed(this.$onClearFallback) | composer.changed(this.$role.ordinal());
            final Function2<ModelRole, Integer, Unit> function2 = this.$onClearFallback;
            final ModelRole modelRole = this.$role;
            final MutableState<Integer> mutableState = this.$removingSlot$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelFallbackSectionKt$FallbackSection$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelFallbackSectionKt.AnonymousClass5.invoke$lambda$1$lambda$0(function2, modelRole, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            final MikaColors mikaColors = this.$c;
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(978193670, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelFallbackSectionKt.FallbackSection.5.2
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
                        ComposerKt.traceEventStart(978193670, i2, -1, "com.wangzan101.mika.settings.ui.models.FallbackSection.<anonymous>.<anonymous> (ModelFallbackSection.kt:320)");
                    }
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.model_fallback_remove_confirm, composer2, 0), (Modifier) null, mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131066);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function2 function2, ModelRole modelRole, MutableState mutableState) {
            Integer numFallbackSection$lambda$7 = ModelFallbackSectionKt.FallbackSection$lambda$7(mutableState);
            ModelFallbackSectionKt.FallbackSection$lambda$8(mutableState, null);
            if (numFallbackSection$lambda$7 != null) {
                function2.invoke(modelRole, numFallbackSection$lambda$7);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelFallbackSectionKt$FallbackSection$6, reason: invalid class name */
    /* JADX INFO: compiled from: ModelFallbackSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Integer> $removingSlot$delegate;

        AnonymousClass6(MutableState<Integer> mutableState) {
            this.$removingSlot$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            ModelFallbackSectionKt.FallbackSection$lambda$8(mutableState, null);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1448306058, i, -1, "com.wangzan101.mika.settings.ui.models.FallbackSection.<anonymous> (ModelFallbackSection.kt:324)");
            }
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(this.$removingSlot$delegate);
            final MutableState<Integer> mutableState = this.$removingSlot$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelFallbackSectionKt$FallbackSection$6$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelFallbackSectionKt.AnonymousClass6.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$ModelFallbackSectionKt.INSTANCE.m8700getLambda$1124259833$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FallbackSection$lambda$8(MutableState<Integer> mutableState, Integer num) {
        mutableState.setValue(num);
    }
}
