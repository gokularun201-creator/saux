package com.wangzan101.mika.settings.ui.models;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: ModelsProviderDetail.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ModelsProviderDetailKt$ProviderDetailContent$2$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ ProviderDetailActions $actions;
    final /* synthetic */ MutableState<String> $confirmRetest$delegate;
    final /* synthetic */ String $model;

    ModelsProviderDetailKt$ProviderDetailContent$2$3(MutableState<String> mutableState, ProviderDetailActions providerDetailActions, String str) {
        this.$confirmRetest$delegate = mutableState;
        this.$actions = providerDetailActions;
        this.$model = str;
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
            ComposerKt.traceEventStart(-35914564, i, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous>.<anonymous> (ModelsProviderDetail.kt:263)");
        }
        composer.startReplaceGroup(-1746271574);
        boolean zChanged = composer.changed(this.$confirmRetest$delegate) | composer.changed(this.$actions) | composer.changed(this.$model);
        final ProviderDetailActions providerDetailActions = this.$actions;
        final String str = this.$model;
        final MutableState<String> mutableState = this.$confirmRetest$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$2$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ModelsProviderDetailKt$ProviderDetailContent$2$3.invoke$lambda$1$lambda$0(providerDetailActions, str, mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "provider-confirm-retest"), false, null, null, null, null, null, null, ComposableSingletons$ModelsProviderDetailKt.INSTANCE.m8722getLambda$46909191$app_release(), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(ProviderDetailActions providerDetailActions, String str, MutableState mutableState) {
        ModelsProviderDetailKt.ProviderDetailContent$lambda$14(mutableState, null);
        providerDetailActions.getRetestModel().invoke(str);
        return Unit.INSTANCE;
    }
}
