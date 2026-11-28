package com.wangzan101.mika.voice.ui;

import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.components.ControlsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceCatalogScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class VoiceCatalogScreenKt$VoiceCatalogSheet$1$1$1 implements Function3<FlowRowScope, Composer, Integer, Unit> {
    final /* synthetic */ CatalogForm $form;

    VoiceCatalogScreenKt$VoiceCatalogSheet$1$1$1(CatalogForm catalogForm) {
        this.$form = catalogForm;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer, Integer num) {
        invoke(flowRowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(CatalogForm catalogForm) {
        catalogForm.setAccountSource(AccountSource.Existing);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(CatalogForm catalogForm) {
        catalogForm.setAccountSource(AccountSource.Owned);
        return Unit.INSTANCE;
    }

    public final void invoke(FlowRowScope FlowRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2133449827, i, -1, "com.wangzan101.mika.voice.ui.VoiceCatalogSheet.<anonymous>.<anonymous>.<anonymous> (VoiceCatalogScreen.kt:475)");
        }
        String strStringResource = StringResources_androidKt.stringResource(R.string.voice_catalog_account_existing, composer, 0);
        boolean z = this.$form.getAccountSource() == AccountSource.Existing;
        composer.startReplaceGroup(5004770);
        boolean zChanged = composer.changed(this.$form);
        final CatalogForm catalogForm = this.$form;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$VoiceCatalogSheet$1$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return VoiceCatalogScreenKt$VoiceCatalogSheet$1$1$1.invoke$lambda$1$lambda$0(catalogForm);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ControlsKt.SelectChip(strStringResource, z, (Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "voice-catalog-account-existing"), false, false, composer, 3072, 48);
        String strStringResource2 = StringResources_androidKt.stringResource(R.string.voice_catalog_account_owned, composer, 0);
        boolean z2 = this.$form.getAccountSource() == AccountSource.Owned;
        composer.startReplaceGroup(5004770);
        boolean zChanged2 = composer.changed(this.$form);
        final CatalogForm catalogForm2 = this.$form;
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$VoiceCatalogSheet$1$1$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return VoiceCatalogScreenKt$VoiceCatalogSheet$1$1$1.invoke$lambda$3$lambda$2(catalogForm2);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        ControlsKt.SelectChip(strStringResource2, z2, (Function0) objRememberedValue2, TestTagKt.testTag(Modifier.INSTANCE, "voice-catalog-account-owned"), false, false, composer, 3072, 48);
        String strStringResource3 = StringResources_androidKt.stringResource(R.string.voice_catalog_account_none, composer, 0);
        boolean z3 = this.$form.getAccountSource() == AccountSource.None;
        composer.startReplaceGroup(5004770);
        boolean zChanged3 = composer.changed(this.$form);
        final CatalogForm catalogForm3 = this.$form;
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$VoiceCatalogSheet$1$1$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return VoiceCatalogScreenKt$VoiceCatalogSheet$1$1$1.invoke$lambda$5$lambda$4(catalogForm3);
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        composer.endReplaceGroup();
        ControlsKt.SelectChip(strStringResource3, z3, (Function0) objRememberedValue3, TestTagKt.testTag(Modifier.INSTANCE, "voice-catalog-account-none"), false, false, composer, 3072, 48);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(CatalogForm catalogForm) {
        catalogForm.setAccountSource(AccountSource.None);
        return Unit.INSTANCE;
    }
}
