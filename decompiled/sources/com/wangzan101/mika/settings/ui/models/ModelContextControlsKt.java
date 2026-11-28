package com.wangzan101.mika.settings.ui.models;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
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
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.agent.ContextLimits;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.settings.ModelContextSettings;
import com.wangzan101.mika.settings.ModelOption;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.settings.ProviderTypesKt;
import com.wangzan101.mika.settings.RoleChoice;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.TagTone;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ModelContextControls.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001aA\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\rH\u0001¢\u0006\u0002\u0010\u000e\u001aG\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\n2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0016H\u0001¢\u0006\u0002\u0010\u0017\u001a)\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00012\b\b\u0002\u0010\u001c\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001d\"\u0014\u0010\u001e\u001a\u00020\u001fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006\"²\u0006\n\u0010#\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u0001X\u008a\u008e\u0002"}, d2 = {"hasModelContextControl", "", "ui", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;", InterfacesKt.DESCRIBED_ROLE, "Lcom/wangzan101/mika/core/model/ModelRole;", "ModelContextControl", "", "onSave", "Lkotlin/Function2;", "", "Lcom/wangzan101/mika/settings/ModelContextSettings;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;Lcom/wangzan101/mika/core/model/ModelRole;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ModelContextDialog", "cfg", "Lcom/wangzan101/mika/settings/ProviderConfig;", "saved", "tagPrefix", "Lkotlin/Function1;", "onDismiss", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/settings/ProviderConfig;Lcom/wangzan101/mika/settings/ModelContextSettings;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Tags", "o", "Lcom/wangzan101/mika/settings/ModelOption;", "forVision", "accent", "(Lcom/wangzan101/mika/settings/ModelOption;ZZLandroidx/compose/runtime/Composer;II)V", "ModelIdStyle", "Landroidx/compose/ui/text/TextStyle;", "getModelIdStyle", "()Landroidx/compose/ui/text/TextStyle;", "app_release", AbstractCircuitBreaker.PROPERTY_NAME, "window", "trigger", "readTimeout", "saveFailed"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ModelContextControlsKt {
    private static final TextStyle ModelIdStyle;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelContextControl$lambda$0(ModelSetupUi modelSetupUi, ModelRole modelRole, Function2 function2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ModelContextControl(modelSetupUi, modelRole, function2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelContextControl$lambda$1(ModelSetupUi modelSetupUi, ModelRole modelRole, Function2 function2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ModelContextControl(modelSetupUi, modelRole, function2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelContextControl$lambda$13(ModelSetupUi modelSetupUi, ModelRole modelRole, Function2 function2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ModelContextControl(modelSetupUi, modelRole, function2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelContextControl$lambda$8(ModelSetupUi modelSetupUi, ModelRole modelRole, Function2 function2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ModelContextControl(modelSetupUi, modelRole, function2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelContextDialog$lambda$33(ProviderConfig providerConfig, ModelContextSettings modelContextSettings, String str, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        ModelContextDialog(providerConfig, modelContextSettings, str, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Tags$lambda$34(ModelOption modelOption, boolean z, boolean z2, int i, int i2, Composer composer, int i3) {
        Tags(modelOption, z, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final boolean hasModelContextControl(ModelSetupUi ui, ModelRole role) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(role, "role");
        return ((ui.getRoles().get(role) instanceof RoleChoice.Model) || (ui.getRoles().get(role) instanceof RoleChoice.Group)) && ui.configFor(role) != null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:102:0x0207  */
    /* JADX WARN: Code duplicated, block: B:103:0x0209  */
    /* JADX WARN: Code duplicated, block: B:106:0x0216  */
    /* JADX WARN: Code duplicated, block: B:108:0x021e  */
    /* JADX WARN: Code duplicated, block: B:111:0x023e  */
    /* JADX WARN: Code duplicated, block: B:113:0x0246  */
    /* JADX WARN: Code duplicated, block: B:116:0x0265  */
    /* JADX WARN: Code duplicated, block: B:119:0x026e  */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:74:0x0104  */
    /* JADX WARN: Code duplicated, block: B:76:0x0119  */
    /* JADX WARN: Code duplicated, block: B:78:0x011f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0131  */
    /* JADX WARN: Code duplicated, block: B:85:0x0158  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:95:0x01df  */
    /* JADX WARN: Code duplicated, block: B:98:0x01e8  */
    public static final void ModelContextControl(final ModelSetupUi ui, final ModelRole role, final Function2<? super String, ? super ModelContextSettings, Boolean> onSave, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Modifier modifier3;
        final ProviderConfig providerConfigConfigFor;
        Provider providerProviderOf;
        ModelContextSettings modelContextSettings;
        ModelContextSettings modelContextSettings2;
        Object objRememberedValue;
        final MutableState mutableState;
        boolean zChanged;
        Object objRememberedValue2;
        boolean z;
        boolean zChangedInstance;
        Object objRememberedValue3;
        boolean zChanged2;
        Object objRememberedValue4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Map<String, ModelContextSettings> contextSettings;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3;
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(onSave, "onSave");
        Composer composerStartRestartGroup = composer.startRestartGroup(-381709159);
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
            i3 |= composerStartRestartGroup.changed(role.ordinal()) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onSave) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            i4 = i3;
            if ((i4 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                if (i5 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-381709159, i4, -1, "com.wangzan101.mika.settings.ui.models.ModelContextControl (ModelContextControls.kt:52)");
                }
                if ((ui.getRoles().get(role) instanceof RoleChoice.Model) && !(ui.getRoles().get(role) instanceof RoleChoice.Group)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup4 = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup4 != null) {
                        final Modifier modifier4 = modifier3;
                        scopeUpdateScopeEndRestartGroup4.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ModelContextControlsKt.ModelContextControl$lambda$0(ui, role, onSave, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                providerConfigConfigFor = ui.configFor(role);
                if (providerConfigConfigFor == null) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        final Modifier modifier5 = modifier3;
                        scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ModelContextControlsKt.ModelContextControl$lambda$1(ui, role, onSave, modifier5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                providerProviderOf = ui.providerOf(providerConfigConfigFor);
                if (providerProviderOf != null || (contextSettings = providerProviderOf.getContextSettings()) == null || (modelContextSettings = contextSettings.get(providerConfigConfigFor.getModel())) == null) {
                    modelContextSettings = new ModelContextSettings(null, null, null, 7, null);
                }
                modelContextSettings2 = modelContextSettings;
                Object[] objArr = {providerConfigConfigFor.getId()};
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelContextControlsKt.ModelContextControl$lambda$3$lambda$2();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                String strStringResource = StringResources_androidKt.stringResource(R.string.model_context_title, composerStartRestartGroup, 0);
                String lowerCase = role.name().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String str = "context-" + lowerCase;
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(mutableState);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelContextControlsKt.ModelContextControl$lambda$7$lambda$6(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                ReasoningControlKt.ModelOptionButton(strStringResource, str, modifier3, (Function0) objRememberedValue2, composerStartRestartGroup, (i4 >> 3) & 896, 0);
                if (!ModelContextControl$lambda$4(mutableState)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final Modifier modifier6 = modifier3;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ModelContextControlsKt.ModelContextControl$lambda$8(ui, role, onSave, modifier6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                if ((i4 & 896) == 256) {
                    z = true;
                } else {
                    z = false;
                }
                zChangedInstance = composerStartRestartGroup.changedInstance(providerConfigConfigFor) | z;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(ModelContextControlsKt.ModelContextControl$lambda$10$lambda$9(onSave, providerConfigConfigFor, (ModelContextSettings) obj));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                Function1 function1 = (Function1) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged2 = composerStartRestartGroup.changed(mutableState);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelContextControlsKt.ModelContextControl$lambda$12$lambda$11(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                ModelContextDialog(providerConfigConfigFor, modelContextSettings2, "context", function1, (Function0) objRememberedValue4, composerStartRestartGroup, 384);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup3 = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup3 != null) {
                final Modifier modifier7 = modifier3;
                scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ModelContextControlsKt.ModelContextControl$lambda$13(ui, role, onSave, modifier7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        modifier2 = modifier;
        i4 = i3;
        if ((i4 & 1171) == 1170) {
            if (i5 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-381709159, i4, -1, "com.wangzan101.mika.settings.ui.models.ModelContextControl (ModelContextControls.kt:52)");
            }
            if (ui.getRoles().get(role) instanceof RoleChoice.Model) {
            }
            providerConfigConfigFor = ui.configFor(role);
            if (providerConfigConfigFor == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    final Modifier modifier8 = modifier3;
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ModelContextControlsKt.ModelContextControl$lambda$1(ui, role, onSave, modifier8, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            providerProviderOf = ui.providerOf(providerConfigConfigFor);
            if (providerProviderOf != null) {
                modelContextSettings = new ModelContextSettings(null, null, null, 7, null);
            } else {
                modelContextSettings = new ModelContextSettings(null, null, null, 7, null);
            }
            modelContextSettings2 = modelContextSettings;
            Object[] objArr2 = {providerConfigConfigFor.getId()};
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelContextControlsKt.ModelContextControl$lambda$3$lambda$2();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.model_context_title, composerStartRestartGroup, 0);
            String lowerCase2 = role.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            String str2 = "context-" + lowerCase2;
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged = composerStartRestartGroup.changed(mutableState);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelContextControlsKt.ModelContextControl$lambda$7$lambda$6(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelContextControlsKt.ModelContextControl$lambda$7$lambda$6(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            ReasoningControlKt.ModelOptionButton(strStringResource2, str2, modifier3, (Function0) objRememberedValue2, composerStartRestartGroup, (i4 >> 3) & 896, 0);
            if (!ModelContextControl$lambda$4(mutableState)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier9 = modifier3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ModelContextControlsKt.ModelContextControl$lambda$8(ui, role, onSave, modifier9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            if ((i4 & 896) == 256) {
                z = true;
            } else {
                z = false;
            }
            zChangedInstance = composerStartRestartGroup.changedInstance(providerConfigConfigFor) | z;
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(ModelContextControlsKt.ModelContextControl$lambda$10$lambda$9(onSave, providerConfigConfigFor, (ModelContextSettings) obj));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(ModelContextControlsKt.ModelContextControl$lambda$10$lambda$9(onSave, providerConfigConfigFor, (ModelContextSettings) obj));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Function1 function2 = (Function1) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged2 = composerStartRestartGroup.changed(mutableState);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged2) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelContextControlsKt.ModelContextControl$lambda$12$lambda$11(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelContextControlsKt.ModelContextControl$lambda$12$lambda$11(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            ModelContextDialog(providerConfigConfigFor, modelContextSettings2, "context", function2, (Function0) objRememberedValue4, composerStartRestartGroup, 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            if (i5 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-381709159, i4, -1, "com.wangzan101.mika.settings.ui.models.ModelContextControl (ModelContextControls.kt:52)");
            }
            if (ui.getRoles().get(role) instanceof RoleChoice.Model) {
            }
            providerConfigConfigFor = ui.configFor(role);
            if (providerConfigConfigFor == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    final Modifier modifier10 = modifier3;
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ModelContextControlsKt.ModelContextControl$lambda$1(ui, role, onSave, modifier10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            providerProviderOf = ui.providerOf(providerConfigConfigFor);
            if (providerProviderOf != null) {
                modelContextSettings = new ModelContextSettings(null, null, null, 7, null);
            } else {
                modelContextSettings = new ModelContextSettings(null, null, null, 7, null);
            }
            modelContextSettings2 = modelContextSettings;
            Object[] objArr3 = {providerConfigConfigFor.getId()};
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelContextControlsKt.ModelContextControl$lambda$3$lambda$2();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr3, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.model_context_title, composerStartRestartGroup, 0);
            String lowerCase3 = role.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            String str3 = "context-" + lowerCase3;
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged = composerStartRestartGroup.changed(mutableState);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelContextControlsKt.ModelContextControl$lambda$7$lambda$6(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelContextControlsKt.ModelContextControl$lambda$7$lambda$6(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            ReasoningControlKt.ModelOptionButton(strStringResource3, str3, modifier3, (Function0) objRememberedValue2, composerStartRestartGroup, (i4 >> 3) & 896, 0);
            if (!ModelContextControl$lambda$4(mutableState)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier11 = modifier3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ModelContextControlsKt.ModelContextControl$lambda$8(ui, role, onSave, modifier11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            if ((i4 & 896) == 256) {
                z = true;
            } else {
                z = false;
            }
            zChangedInstance = composerStartRestartGroup.changedInstance(providerConfigConfigFor) | z;
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(ModelContextControlsKt.ModelContextControl$lambda$10$lambda$9(onSave, providerConfigConfigFor, (ModelContextSettings) obj));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(ModelContextControlsKt.ModelContextControl$lambda$10$lambda$9(onSave, providerConfigConfigFor, (ModelContextSettings) obj));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Function1 function3 = (Function1) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged2 = composerStartRestartGroup.changed(mutableState);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged2) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelContextControlsKt.ModelContextControl$lambda$12$lambda$11(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelContextControlsKt.ModelContextControl$lambda$12$lambda$11(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            ModelContextDialog(providerConfigConfigFor, modelContextSettings2, "context", function3, (Function0) objRememberedValue4, composerStartRestartGroup, 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup3 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 != null) {
            final Modifier modifier12 = modifier3;
            scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ModelContextControlsKt.ModelContextControl$lambda$13(ui, role, onSave, modifier12, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ModelContextControl$lambda$3$lambda$2() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean ModelContextControl$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void ModelContextControl$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelContextControl$lambda$7$lambda$6(MutableState mutableState) {
        ModelContextControl$lambda$5(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ModelContextControl$lambda$10$lambda$9(Function2 function2, ProviderConfig providerConfig, ModelContextSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        return ((Boolean) function2.invoke(providerConfig.getId(), settings)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelContextControl$lambda$12$lambda$11(MutableState mutableState) {
        ModelContextControl$lambda$5(mutableState, false);
        return Unit.INSTANCE;
    }

    public static final void ModelContextDialog(final ProviderConfig cfg, final ModelContextSettings saved, final String tagPrefix, final Function1<? super ModelContextSettings, Boolean> onSave, final Function0<Unit> onDismiss, Composer composer, final int i) {
        int i2;
        boolean z;
        Composer composer2;
        Intrinsics.checkNotNullParameter(cfg, "cfg");
        Intrinsics.checkNotNullParameter(saved, "saved");
        Intrinsics.checkNotNullParameter(tagPrefix, "tagPrefix");
        Intrinsics.checkNotNullParameter(onSave, "onSave");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer composerStartRestartGroup = composer.startRestartGroup(1737510836);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(cfg) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(saved) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(tagPrefix) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onSave) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onDismiss) ? 16384 : 8192;
        }
        int i3 = i2;
        if ((i3 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1737510836, i3, -1, "com.wangzan101.mika.settings.ui.models.ModelContextDialog (ModelContextControls.kt:70)");
            }
            Object[] objArr = {cfg.getId()};
            composerStartRestartGroup.startReplaceGroup(5004770);
            int i4 = i3 & 112;
            boolean z2 = false;
            boolean z3 = i4 == 32;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z3 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelContextControlsKt.ModelContextDialog$lambda$15$lambda$14(saved);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 0, 6);
            Object[] objArr2 = {cfg.getId()};
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z4 = i4 == 32;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z4 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelContextControlsKt.ModelContextDialog$lambda$19$lambda$18(saved);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 6);
            Object[] objArr3 = {cfg.getId()};
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z5 = i4 == 32;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z5 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelContextControlsKt.ModelContextDialog$lambda$23$lambda$22(saved);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            Integer num = null;
            MutableState mutableState3 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr3, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 0, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            Integer numModelContextDialog$positiveInt = ModelContextDialog$positiveInt(ModelContextDialog$lambda$16(mutableState));
            Integer numModelContextDialog$positiveInt2 = ModelContextDialog$positiveInt(ModelContextDialog$lambda$20(mutableState2));
            Integer numModelContextDialog$positiveInt3 = ModelContextDialog$positiveInt(ModelContextDialog$lambda$24(mutableState3));
            if (numModelContextDialog$positiveInt3 != null) {
                int iIntValue = numModelContextDialog$positiveInt3.intValue();
                IntRange model_read_timeout_seconds = ProviderTypesKt.getMODEL_READ_TIMEOUT_SECONDS();
                int first = model_read_timeout_seconds.getFirst();
                if (iIntValue <= model_read_timeout_seconds.getLast() && first <= iIntValue) {
                    num = numModelContextDialog$positiveInt3;
                }
            }
            ModelContextSettings modelContextSettings = new ModelContextSettings(numModelContextDialog$positiveInt, numModelContextDialog$positiveInt2, num);
            int contextTokens = cfg.getCapabilities().getContextTokens();
            ContextLimits contextLimitsLimits = modelContextSettings.limits(contextTokens);
            boolean z6 = !StringsKt.isBlank(ModelContextDialog$lambda$16(mutableState)) && modelContextSettings.getWindowTokens() == null;
            if (StringsKt.isBlank(ModelContextDialog$lambda$20(mutableState2))) {
                z = false;
            } else {
                if (modelContextSettings.getTriggerTokens() != null) {
                    if (!z6) {
                        Integer triggerTokens = modelContextSettings.getTriggerTokens();
                        int trigger = contextLimitsLimits.getTrigger();
                        if (triggerTokens != null && triggerTokens.intValue() == trigger) {
                        }
                    }
                    z = false;
                }
                z = true;
            }
            if (!StringsKt.isBlank(ModelContextDialog$lambda$24(mutableState3)) && modelContextSettings.getReadTimeoutSeconds() == null) {
                z2 = true;
            }
            new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m6022getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            composer2 = composerStartRestartGroup;
            DialogKt.MikaDialog(onDismiss, WindowInsetsPadding_androidKt.imePadding(Modifier.INSTANCE), ComposableSingletons$ModelContextControlsKt.INSTANCE.m8699getLambda$2107543893$app_release(), ComposableLambdaKt.rememberComposableLambda(-1871374070, true, new AnonymousClass1(cfg, z6, z, z2, modelContextSettings, contextLimitsLimits, tagPrefix, mutableState, mutableState2, mutableState3, contextTokens, mutableState4), composer2, 54), ComposableLambdaKt.rememberComposableLambda(-1635204247, true, new AnonymousClass2(z6, z, z2, tagPrefix, onSave, modelContextSettings, onDismiss, mutableState4), composer2, 54), ComposableLambdaKt.rememberComposableLambda(-1399034424, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt.ModelContextDialog.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num2) {
                    invoke(composer3, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i5) {
                    if ((i5 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1399034424, i5, -1, "com.wangzan101.mika.settings.ui.models.ModelContextDialog.<anonymous> (ModelContextControls.kt:123)");
                    }
                    ButtonKt.TextButton(onDismiss, null, false, null, null, null, null, null, null, ComposableSingletons$ModelContextControlsKt.INSTANCE.getLambda$325266219$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), null, composer2, ((i3 >> 12) & 14) | 224640, 64);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ModelContextControlsKt.ModelContextDialog$lambda$33(cfg, saved, tagPrefix, onSave, onDismiss, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ModelContextDialog$lambda$15$lambda$14(ModelContextSettings modelContextSettings) {
        Integer windowTokens = modelContextSettings.getWindowTokens();
        String string = windowTokens != null ? windowTokens.toString() : null;
        if (string == null) {
            string = "";
        }
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(string, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ModelContextDialog$lambda$16(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ModelContextDialog$lambda$19$lambda$18(ModelContextSettings modelContextSettings) {
        Integer triggerTokens = modelContextSettings.getTriggerTokens();
        String string = triggerTokens != null ? triggerTokens.toString() : null;
        if (string == null) {
            string = "";
        }
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(string, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ModelContextDialog$lambda$20(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ModelContextDialog$lambda$23$lambda$22(ModelContextSettings modelContextSettings) {
        Integer readTimeoutSeconds = modelContextSettings.getReadTimeoutSeconds();
        String string = readTimeoutSeconds != null ? readTimeoutSeconds.toString() : null;
        if (string == null) {
            string = "";
        }
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(string, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ModelContextDialog$lambda$24(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ModelContextDialog$lambda$27(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelContextDialog$lambda$28(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final Integer ModelContextDialog$positiveInt(String str) {
        Integer intOrNull;
        String string = StringsKt.trim((CharSequence) str).toString();
        String str2 = string;
        for (int i = 0; i < str2.length(); i++) {
            char cCharAt = str2.charAt(i);
            if ('0' > cCharAt || cCharAt >= ':') {
                string = null;
                break;
            }
        }
        if (string == null || (intOrNull = StringsKt.toIntOrNull(string)) == null || intOrNull.intValue() <= 0) {
            return null;
        }
        return intOrNull;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$ModelContextDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelContextControls.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ boolean $badReadTimeout;
        final /* synthetic */ boolean $badTrigger;
        final /* synthetic */ boolean $badWindow;
        final /* synthetic */ ProviderConfig $cfg;
        final /* synthetic */ ContextLimits $limits;
        final /* synthetic */ int $modelWindow;
        final /* synthetic */ MutableState<String> $readTimeout$delegate;
        final /* synthetic */ MutableState<Boolean> $saveFailed$delegate;
        final /* synthetic */ ModelContextSettings $settings;
        final /* synthetic */ String $tagPrefix;
        final /* synthetic */ MutableState<String> $trigger$delegate;
        final /* synthetic */ MutableState<String> $window$delegate;

        AnonymousClass1(ProviderConfig providerConfig, boolean z, boolean z2, boolean z3, ModelContextSettings modelContextSettings, ContextLimits contextLimits, String str, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, int i, MutableState<Boolean> mutableState4) {
            this.$cfg = providerConfig;
            this.$badWindow = z;
            this.$badTrigger = z2;
            this.$badReadTimeout = z3;
            this.$settings = modelContextSettings;
            this.$limits = contextLimits;
            this.$tagPrefix = str;
            this.$window$delegate = mutableState;
            this.$trigger$delegate = mutableState2;
            this.$readTimeout$delegate = mutableState3;
            this.$modelWindow = i;
            this.$saveFailed$delegate = mutableState4;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$6$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ModelContextControlsKt.ModelContextDialog$lambda$17(mutableState, it);
            ModelContextControlsKt.ModelContextDialog$lambda$28(mutableState2, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$6$lambda$3$lambda$2(MutableState mutableState, MutableState mutableState2, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ModelContextControlsKt.ModelContextDialog$lambda$21(mutableState, it);
            ModelContextControlsKt.ModelContextDialog$lambda$28(mutableState2, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$6$lambda$5$lambda$4(MutableState mutableState, MutableState mutableState2, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ModelContextControlsKt.ModelContextDialog$lambda$25(mutableState, it);
            ModelContextControlsKt.ModelContextDialog$lambda$28(mutableState2, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8$lambda$7(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4) {
            ModelContextControlsKt.ModelContextDialog$lambda$17(mutableState, "");
            ModelContextControlsKt.ModelContextDialog$lambda$21(mutableState2, "");
            ModelContextControlsKt.ModelContextDialog$lambda$25(mutableState3, "");
            ModelContextControlsKt.ModelContextDialog$lambda$28(mutableState4, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            final MutableState<Boolean> mutableState;
            final MutableState<Boolean> mutableState2;
            final MutableState<Boolean> mutableState3;
            Composer composer2;
            String strStringResource;
            String str;
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1871374070, i, -1, "com.wangzan101.mika.settings.ui.models.ModelContextDialog.<anonymous> (ModelContextControls.kt:89)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composer, 6);
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(10));
            ProviderConfig providerConfig = this.$cfg;
            boolean z = this.$badWindow;
            boolean z2 = this.$badTrigger;
            boolean z3 = this.$badReadTimeout;
            ModelContextSettings modelContextSettings = this.$settings;
            ContextLimits contextLimits = this.$limits;
            String str2 = this.$tagPrefix;
            final MutableState<String> mutableState4 = this.$window$delegate;
            final MutableState<String> mutableState5 = this.$trigger$delegate;
            final MutableState<String> mutableState6 = this.$readTimeout$delegate;
            int i2 = this.$modelWindow;
            MutableState<Boolean> mutableState7 = this.$saveFailed$delegate;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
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
            TextKt.m2375Text4IGK_g(providerConfig.getModel() + " · " + StringResources_androidKt.stringResource(R.string.model_context_note, composer, 0), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 0, 1572864, 65530);
            Modifier modifierM238backgroundbw27NRU$default = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MikaShapes.INSTANCE.getButton()), colors.getFill(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM238backgroundbw27NRU$default);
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
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.model_context_window, composer, 0);
            String strModelContextDialog$lambda$16 = ModelContextControlsKt.ModelContextDialog$lambda$16(mutableState4);
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(mutableState4);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState7;
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$ModelContextDialog$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ModelContextControlsKt.AnonymousClass1.invoke$lambda$9$lambda$6$lambda$1$lambda$0(mutableState4, mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            } else {
                mutableState = mutableState7;
            }
            composer.endReplaceGroup();
            float f = 150;
            MutableState<Boolean> mutableState8 = mutableState;
            RowsKt.m9160InputRowzpcZPOU(strStringResource2, strModelContextDialog$lambda$16, (Function1) objRememberedValue, String.valueOf(i2), true, KeyboardType.INSTANCE.m6022getNumberPjHm6EE(), false, Dp.m6302constructorimpl(f), TestTagKt.testTag(Modifier.INSTANCE, str2 + "-window"), null, null, null, null, composer, 12804096, 0, 7744);
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.model_context_trigger, composer, 0);
            String strModelContextDialog$lambda$20 = ModelContextControlsKt.ModelContextDialog$lambda$20(mutableState5);
            composer.startReplaceGroup(-1633490746);
            boolean zChanged2 = composer.changed(mutableState5);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                mutableState2 = mutableState8;
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$ModelContextDialog$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ModelContextControlsKt.AnonymousClass1.invoke$lambda$9$lambda$6$lambda$3$lambda$2(mutableState5, mutableState2, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            } else {
                mutableState2 = mutableState8;
            }
            composer.endReplaceGroup();
            MutableState<Boolean> mutableState9 = mutableState2;
            RowsKt.m9160InputRowzpcZPOU(strStringResource3, strModelContextDialog$lambda$20, (Function1) objRememberedValue2, String.valueOf(contextLimits.getTrigger()), false, KeyboardType.INSTANCE.m6022getNumberPjHm6EE(), false, Dp.m6302constructorimpl(f), TestTagKt.testTag(Modifier.INSTANCE, str2 + "-trigger"), null, null, null, null, composer, 12779520, 0, 7760);
            String strStringResource4 = StringResources_androidKt.stringResource(R.string.model_context_read_timeout, composer, 0);
            String strModelContextDialog$lambda$24 = ModelContextControlsKt.ModelContextDialog$lambda$24(mutableState6);
            composer.startReplaceGroup(-1633490746);
            boolean zChanged3 = composer.changed(mutableState6);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                mutableState3 = mutableState9;
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$ModelContextDialog$1$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ModelContextControlsKt.AnonymousClass1.invoke$lambda$9$lambda$6$lambda$5$lambda$4(mutableState6, mutableState3, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            } else {
                mutableState3 = mutableState9;
            }
            composer.endReplaceGroup();
            final MutableState<Boolean> mutableState10 = mutableState3;
            RowsKt.m9160InputRowzpcZPOU(strStringResource4, strModelContextDialog$lambda$24, (Function1) objRememberedValue3, "120", false, KeyboardType.INSTANCE.m6022getNumberPjHm6EE(), false, Dp.m6302constructorimpl(f), TestTagKt.testTag(Modifier.INSTANCE, "context-read-timeout"), null, null, null, null, composer, 113445888, 0, 7760);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (z || z2) {
                composer2 = composer;
                composer2.startReplaceGroup(-1145644446);
                strStringResource = StringResources_androidKt.stringResource(R.string.model_context_integer, composer2, 0);
                composer.endReplaceGroup();
            } else if (z3) {
                composer2 = composer;
                composer2.startReplaceGroup(-1145641682);
                strStringResource = StringResources_androidKt.stringResource(R.string.model_context_integer, composer2, 0) + " (1–" + ProviderTypesKt.getMODEL_READ_TIMEOUT_SECONDS().getLast() + ")";
                composer.endReplaceGroup();
            } else {
                composer2 = composer;
                if (ModelContextControlsKt.ModelContextDialog$lambda$27(mutableState10)) {
                    composer2.startReplaceGroup(-1145637722);
                    strStringResource = StringResources_androidKt.stringResource(R.string.model_context_save_failed, composer2, 0);
                    composer.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(-1154954071);
                    composer.endReplaceGroup();
                    strStringResource = null;
                }
            }
            composer2.startReplaceGroup(-1145633924);
            if (strStringResource != null) {
                TextKt.m2375Text4IGK_g(strStringResource, (Modifier) null, colors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 0, 1572864, 65530);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(-1145630707);
            if (!z && (StringsKt.isBlank(ModelContextControlsKt.ModelContextDialog$lambda$20(mutableState5)) || modelContextSettings.getTriggerTokens() != null)) {
                String strStringResource5 = StringResources_androidKt.stringResource(R.string.model_context_effective, new Object[]{Integer.valueOf(contextLimits.getWindow()), Integer.valueOf(contextLimits.getTrigger())}, composer, 0);
                composer.startReplaceGroup(-1145624454);
                if (contextLimits.getUsable() > 0) {
                    str = " · " + StringResources_androidKt.stringResource(R.string.model_context_range, new Object[]{Integer.valueOf(RangesKt.coerceAtLeast(contextLimits.getMinTrigger(), 1)), Integer.valueOf(contextLimits.getUsable())}, composer, 0);
                } else {
                    str = "";
                }
                composer.endReplaceGroup();
                TextKt.m2375Text4IGK_g(strStringResource5 + str, TestTagKt.testTag(Modifier.INSTANCE, str2 + "-effective"), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 0, 1572864, 65528);
            }
            composer.endReplaceGroup();
            String strStringResource6 = StringResources_androidKt.stringResource(R.string.reset, composer, 0);
            Modifier modifierClip = ClipKt.clip(Modifier.INSTANCE, MikaShapes.INSTANCE.getChip());
            composer.startReplaceGroup(-1224400529);
            boolean zChanged4 = composer.changed(mutableState4) | composer.changed(mutableState5) | composer.changed(mutableState6);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$ModelContextDialog$1$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelContextControlsKt.AnonymousClass1.invoke$lambda$9$lambda$8$lambda$7(mutableState4, mutableState5, mutableState6, mutableState10);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            composer.endReplaceGroup();
            TextKt.m2375Text4IGK_g(strStringResource6, PaddingKt.m685paddingVpY3zN4$default(ClickableKt.m271clickableXHw0xAI$default(modifierClip, false, null, null, (Function0) objRememberedValue4, 7, null), 0.0f, Dp.m6302constructorimpl(6), 1, null), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getLabel(), composer, 0, 1572864, 65528);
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

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$ModelContextDialog$2, reason: invalid class name */
    /* JADX INFO: compiled from: ModelContextControls.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ boolean $badReadTimeout;
        final /* synthetic */ boolean $badTrigger;
        final /* synthetic */ boolean $badWindow;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ Function1<ModelContextSettings, Boolean> $onSave;
        final /* synthetic */ MutableState<Boolean> $saveFailed$delegate;
        final /* synthetic */ ModelContextSettings $settings;
        final /* synthetic */ String $tagPrefix;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(boolean z, boolean z2, boolean z3, String str, Function1<? super ModelContextSettings, Boolean> function1, ModelContextSettings modelContextSettings, Function0<Unit> function0, MutableState<Boolean> mutableState) {
            this.$badWindow = z;
            this.$badTrigger = z2;
            this.$badReadTimeout = z3;
            this.$tagPrefix = str;
            this.$onSave = function1;
            this.$settings = modelContextSettings;
            this.$onDismiss = function0;
            this.$saveFailed$delegate = mutableState;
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
                ComposerKt.traceEventStart(-1635204247, i, -1, "com.wangzan101.mika.settings.ui.models.ModelContextDialog.<anonymous> (ModelContextControls.kt:120)");
            }
            boolean z = (this.$badWindow || this.$badTrigger || this.$badReadTimeout) ? false : true;
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, this.$tagPrefix + "-save");
            composer.startReplaceGroup(-1224400529);
            boolean zChanged = composer.changed(this.$onSave) | composer.changed(this.$settings) | composer.changed(this.$onDismiss);
            final Function1<ModelContextSettings, Boolean> function1 = this.$onSave;
            final ModelContextSettings modelContextSettings = this.$settings;
            final Function0<Unit> function0 = this.$onDismiss;
            final MutableState<Boolean> mutableState = this.$saveFailed$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$ModelContextDialog$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelContextControlsKt.AnonymousClass2.invoke$lambda$1$lambda$0(function1, modelContextSettings, function0, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag, z, null, null, null, null, null, null, ComposableSingletons$ModelContextControlsKt.INSTANCE.getLambda$89096396$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, TarConstants.SPARSELEN_GNU_SPARSE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, ModelContextSettings modelContextSettings, Function0 function0, MutableState mutableState) {
            if (((Boolean) function1.invoke(modelContextSettings)).booleanValue()) {
                function0.invoke();
            } else {
                ModelContextControlsKt.ModelContextDialog$lambda$28(mutableState, true);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x007e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00da  */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    public static final void Tags(final ModelOption o, boolean z, boolean z2, Composer composer, final int i, final int i2) {
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        final boolean z5;
        final boolean z6;
        final boolean z7;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(o, "o");
        Composer composerStartRestartGroup = composer.startRestartGroup(-124829473);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(o) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                z3 = z;
                i3 |= composerStartRestartGroup.changed(z3) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z4 = z2;
                    if (composerStartRestartGroup.changed(z4)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i3 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                    if (i6 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    if (i4 != 0) {
                        z6 = true;
                    } else {
                        z6 = z4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-124829473, i3, -1, "com.wangzan101.mika.settings.ui.models.Tags (ModelContextControls.kt:130)");
                    }
                    boolean z8 = z6;
                    FlowLayoutKt.FlowRow(null, Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(5)), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-1683463228, true, new Function3<FlowRowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt.Tags.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer2, Integer num) {
                            invoke(flowRowScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(FlowRowScope FlowRow, Composer composer2, int i7) {
                            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
                            if ((i7 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1683463228, i7, -1, "com.wangzan101.mika.settings.ui.models.Tags.<anonymous> (ModelContextControls.kt:132)");
                            }
                            List<Pair<String, Boolean>> listTags = ModelSetupCopy.INSTANCE.tags(o, z5);
                            boolean z9 = z6;
                            Iterator<T> it = listTags.iterator();
                            while (it.hasNext()) {
                                Pair pair = (Pair) it.next();
                                ControlsKt.CapabilityTag((String) pair.component1(), (((Boolean) pair.component2()).booleanValue() && z9) ? TagTone.Accent : TagTone.Neutral, composer2, 0, 0);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 1573296, 57);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z7 = z8;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    z5 = z3;
                    z7 = z4;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final boolean z9 = z5;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ModelContextControlsKt.Tags$lambda$34(o, z9, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            z4 = z2;
            if ((i3 & 147) == 146) {
                if (i6 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-124829473, i3, -1, "com.wangzan101.mika.settings.ui.models.Tags (ModelContextControls.kt:130)");
                }
                boolean z10 = z6;
                FlowLayoutKt.FlowRow(null, Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(5)), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-1683463228, true, new Function3<FlowRowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt.Tags.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer2, Integer num) {
                        invoke(flowRowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(FlowRowScope FlowRow, Composer composer2, int i7) {
                        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
                        if ((i7 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1683463228, i7, -1, "com.wangzan101.mika.settings.ui.models.Tags.<anonymous> (ModelContextControls.kt:132)");
                        }
                        List<Pair<String, Boolean>> listTags = ModelSetupCopy.INSTANCE.tags(o, z5);
                        boolean z11 = z6;
                        Iterator<T> it = listTags.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            ControlsKt.CapabilityTag((String) pair.component1(), (((Boolean) pair.component2()).booleanValue() && z11) ? TagTone.Accent : TagTone.Neutral, composer2, 0, 0);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 1573296, 57);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z7 = z10;
            } else {
                if (i6 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-124829473, i3, -1, "com.wangzan101.mika.settings.ui.models.Tags (ModelContextControls.kt:130)");
                }
                boolean z11 = z6;
                FlowLayoutKt.FlowRow(null, Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(5)), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-1683463228, true, new Function3<FlowRowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt.Tags.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer2, Integer num) {
                        invoke(flowRowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(FlowRowScope FlowRow, Composer composer2, int i7) {
                        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
                        if ((i7 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1683463228, i7, -1, "com.wangzan101.mika.settings.ui.models.Tags.<anonymous> (ModelContextControls.kt:132)");
                        }
                        List<Pair<String, Boolean>> listTags = ModelSetupCopy.INSTANCE.tags(o, z5);
                        boolean z12 = z6;
                        Iterator<T> it = listTags.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            ControlsKt.CapabilityTag((String) pair.component1(), (((Boolean) pair.component2()).booleanValue() && z12) ? TagTone.Accent : TagTone.Neutral, composer2, 0, 0);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 1573296, 57);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z7 = z11;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final boolean z12 = z5;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ModelContextControlsKt.Tags$lambda$34(o, z12, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        z3 = z;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                z4 = z2;
                if (composerStartRestartGroup.changed(z4)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i3 & 147) == 146) {
                if (i6 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-124829473, i3, -1, "com.wangzan101.mika.settings.ui.models.Tags (ModelContextControls.kt:130)");
                }
                boolean z13 = z6;
                FlowLayoutKt.FlowRow(null, Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(5)), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-1683463228, true, new Function3<FlowRowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt.Tags.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer2, Integer num) {
                        invoke(flowRowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(FlowRowScope FlowRow, Composer composer2, int i7) {
                        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
                        if ((i7 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1683463228, i7, -1, "com.wangzan101.mika.settings.ui.models.Tags.<anonymous> (ModelContextControls.kt:132)");
                        }
                        List<Pair<String, Boolean>> listTags = ModelSetupCopy.INSTANCE.tags(o, z5);
                        boolean z14 = z6;
                        Iterator<T> it = listTags.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            ControlsKt.CapabilityTag((String) pair.component1(), (((Boolean) pair.component2()).booleanValue() && z14) ? TagTone.Accent : TagTone.Neutral, composer2, 0, 0);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 1573296, 57);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z7 = z13;
            } else {
                if (i6 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-124829473, i3, -1, "com.wangzan101.mika.settings.ui.models.Tags (ModelContextControls.kt:130)");
                }
                boolean z14 = z6;
                FlowLayoutKt.FlowRow(null, Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(5)), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-1683463228, true, new Function3<FlowRowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt.Tags.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer2, Integer num) {
                        invoke(flowRowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(FlowRowScope FlowRow, Composer composer2, int i7) {
                        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
                        if ((i7 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1683463228, i7, -1, "com.wangzan101.mika.settings.ui.models.Tags.<anonymous> (ModelContextControls.kt:132)");
                        }
                        List<Pair<String, Boolean>> listTags = ModelSetupCopy.INSTANCE.tags(o, z5);
                        boolean z15 = z6;
                        Iterator<T> it = listTags.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            ControlsKt.CapabilityTag((String) pair.component1(), (((Boolean) pair.component2()).booleanValue() && z15) ? TagTone.Accent : TagTone.Neutral, composer2, 0, 0);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 1573296, 57);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z7 = z14;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final boolean z15 = z5;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ModelContextControlsKt.Tags$lambda$34(o, z15, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        z4 = z2;
        if ((i3 & 147) == 146) {
            if (i6 != 0) {
                z5 = false;
            } else {
                z5 = z3;
            }
            if (i4 != 0) {
                z6 = true;
            } else {
                z6 = z4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-124829473, i3, -1, "com.wangzan101.mika.settings.ui.models.Tags (ModelContextControls.kt:130)");
            }
            boolean z16 = z6;
            FlowLayoutKt.FlowRow(null, Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(5)), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-1683463228, true, new Function3<FlowRowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt.Tags.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer2, Integer num) {
                    invoke(flowRowScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(FlowRowScope FlowRow, Composer composer2, int i7) {
                    Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
                    if ((i7 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1683463228, i7, -1, "com.wangzan101.mika.settings.ui.models.Tags.<anonymous> (ModelContextControls.kt:132)");
                    }
                    List<Pair<String, Boolean>> listTags = ModelSetupCopy.INSTANCE.tags(o, z5);
                    boolean z17 = z6;
                    Iterator<T> it = listTags.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        ControlsKt.CapabilityTag((String) pair.component1(), (((Boolean) pair.component2()).booleanValue() && z17) ? TagTone.Accent : TagTone.Neutral, composer2, 0, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 1573296, 57);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z7 = z16;
        } else {
            if (i6 != 0) {
                z5 = false;
            } else {
                z5 = z3;
            }
            if (i4 != 0) {
                z6 = true;
            } else {
                z6 = z4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-124829473, i3, -1, "com.wangzan101.mika.settings.ui.models.Tags (ModelContextControls.kt:130)");
            }
            boolean z17 = z6;
            FlowLayoutKt.FlowRow(null, Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(5)), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-1683463228, true, new Function3<FlowRowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt.Tags.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer2, Integer num) {
                    invoke(flowRowScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(FlowRowScope FlowRow, Composer composer2, int i7) {
                    Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
                    if ((i7 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1683463228, i7, -1, "com.wangzan101.mika.settings.ui.models.Tags.<anonymous> (ModelContextControls.kt:132)");
                    }
                    List<Pair<String, Boolean>> listTags = ModelSetupCopy.INSTANCE.tags(o, z5);
                    boolean z18 = z6;
                    Iterator<T> it = listTags.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        ControlsKt.CapabilityTag((String) pair.component1(), (((Boolean) pair.component2()).booleanValue() && z18) ? TagTone.Accent : TagTone.Neutral, composer2, 0, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 1573296, 57);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z7 = z17;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z18 = z5;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelContextControlsKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ModelContextControlsKt.Tags$lambda$34(o, z18, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static {
        TextStyle value = MikaType.INSTANCE.getValue();
        ModelIdStyle = value.m5813copyp1EtxEg((16777183 & 1) != 0 ? value.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? value.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? value.spanStyle.getFontWeight() : FontWeight.INSTANCE.getMedium(), (16777183 & 8) != 0 ? value.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? value.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? value.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? value.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? value.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? value.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? value.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? value.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? value.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? value.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? value.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? value.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? value.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? value.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? value.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? value.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? value.platformStyle : null, (16777183 & 1048576) != 0 ? value.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? value.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? value.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? value.paragraphStyle.getTextMotion() : null);
    }

    public static final TextStyle getModelIdStyle() {
        return ModelIdStyle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelContextDialog$lambda$17(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelContextDialog$lambda$21(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelContextDialog$lambda$25(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}
