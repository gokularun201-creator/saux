package com.wangzan101.mika.settings.ui.models;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import com.wangzan101.mika.ui.components.ControlsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelsAllModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ModelsAllModelsKt$UseAsSheet$2$1$2$1 implements Function3<RowScope, Composer, Integer, Unit> {
    final /* synthetic */ ProviderDetailActions $actions;
    final /* synthetic */ String $model;
    final /* synthetic */ boolean $sees;

    ModelsAllModelsKt$UseAsSheet$2$1$2$1(boolean z, ProviderDetailActions providerDetailActions, String str) {
        this.$sees = z;
        this.$actions = providerDetailActions;
        this.$model = str;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
        invoke(rowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(ProviderDetailActions providerDetailActions, String str, boolean z) {
        providerDetailActions.getSetVision().invoke(str, Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    public final void invoke(RowScope ListRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1388679796, i, -1, "com.wangzan101.mika.settings.ui.models.UseAsSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelsAllModels.kt:181)");
        }
        boolean z = this.$sees;
        composer.startReplaceGroup(-1633490746);
        boolean zChanged = composer.changed(this.$actions) | composer.changed(this.$model);
        final ProviderDetailActions providerDetailActions = this.$actions;
        final String str = this.$model;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsAllModelsKt$UseAsSheet$2$1$2$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ModelsAllModelsKt$UseAsSheet$2$1$2$1.invoke$lambda$1$lambda$0(providerDetailActions, str, ((Boolean) obj).booleanValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ControlsKt.MikaSwitch(z, (Function1) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "model-sees-images"), false, composer, 384, 8);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
