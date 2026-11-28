package com.wangzan101.mika.settings.ui.models;

import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.ui.components.ControlsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: ModelSetupForm.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ModelSetupFormKt$AddProviderForm$2$1$1 implements Function3<FlowRowScope, Composer, Integer, Unit> {
    final /* synthetic */ ModelSetupActions $actions;
    final /* synthetic */ AddForm $f;

    ModelSetupFormKt$AddProviderForm$2$1$1(AddForm addForm, ModelSetupActions modelSetupActions) {
        this.$f = addForm;
        this.$actions = modelSetupActions;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer, Integer num) {
        invoke(flowRowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(ModelSetupActions modelSetupActions, ProviderConfig.Kind kind) {
        modelSetupActions.getSetKind().invoke(kind);
        return Unit.INSTANCE;
    }

    public final void invoke(FlowRowScope FlowRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2018485466, i, -1, "com.wangzan101.mika.settings.ui.models.AddProviderForm.<anonymous>.<anonymous>.<anonymous> (ModelSetupForm.kt:91)");
        }
        List<ProviderConfig.Kind> withApiKey = ProviderConfig.Kind.INSTANCE.getWithApiKey();
        AddForm addForm = this.$f;
        final ModelSetupActions modelSetupActions = this.$actions;
        for (final ProviderConfig.Kind kind : withApiKey) {
            String strKindLabel = ModelsCopy.INSTANCE.kindLabel(kind);
            boolean z = addForm.getKind() == kind;
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(modelSetupActions) | composer.changed(kind.ordinal());
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$AddProviderForm$2$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelSetupFormKt$AddProviderForm$2$1$1.invoke$lambda$2$lambda$1$lambda$0(modelSetupActions, kind);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ControlsKt.SelectChip(strKindLabel, z, (Function0) objRememberedValue, null, true, false, composer, CpioConstants.C_ISBLK, 40);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
