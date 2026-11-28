package com.wangzan101.mika.voice.ui;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ui.models.ListState;
import com.wangzan101.mika.settings.ui.models.ModelContextControlsKt;
import com.wangzan101.mika.settings.ui.models.ModelSetupUi;
import com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt;
import com.wangzan101.mika.ui.components.RowsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeechModelScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class SpeechModelScreenKt$SpeechModelContent$1$2$1 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ SpeechPickActions $actions;
    final /* synthetic */ Provider $p;
    final /* synthetic */ String $picked;
    final /* synthetic */ List<String> $rows;
    final /* synthetic */ boolean $testing;
    final /* synthetic */ ModelSetupUi $ui;

    SpeechModelScreenKt$SpeechModelContent$1$2$1(List<String> list, Provider provider, String str, ModelSetupUi modelSetupUi, SpeechPickActions speechPickActions, boolean z) {
        this.$rows = list;
        this.$p = provider;
        this.$picked = str;
        this.$ui = modelSetupUi;
        this.$actions = speechPickActions;
        this.$testing = z;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(SpeechPickActions speechPickActions, Provider provider, String str) {
        speechPickActions.getPickModel().invoke(provider.getId(), str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4$lambda$3(SpeechPickActions speechPickActions, Provider provider, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        speechPickActions.getPickModel().invoke(provider.getId(), it);
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(910335757, i, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent.<anonymous>.<anonymous>.<anonymous> (SpeechModelScreen.kt:329)");
        }
        composer2.startReplaceGroup(-1340664791);
        List<String> list = this.$rows;
        String str = this.$picked;
        ModelSetupUi modelSetupUi = this.$ui;
        final SpeechPickActions speechPickActions = this.$actions;
        final Provider provider = this.$p;
        boolean z = false;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final String str2 = (String) obj;
            boolean zAreEqual = Intrinsics.areEqual(str2, str);
            boolean z2 = i2 == 0 ? true : z;
            TextStyle modelIdStyle = ModelContextControlsKt.getModelIdStyle();
            boolean z3 = modelSetupUi.getSpeechTesting() == null ? true : z;
            composer2.startReplaceGroup(-1746271574);
            boolean zChanged = composer2.changed(speechPickActions) | composer2.changedInstance(provider) | composer2.changed(str2);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelContent$1$2$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SpeechModelScreenKt$SpeechModelContent$1$2$1.invoke$lambda$2$lambda$1$lambda$0(speechPickActions, provider, str2);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            RowsKt.RadioRow(str2, zAreEqual, (Function0) objRememberedValue, null, z2, z3, modelIdStyle, null, null, null, ComposableSingletons$SpeechModelScreenKt.INSTANCE.m9330getLambda$799257876$app_release(), composer, 1572864, 6, 904);
            composer2 = composer;
            i2 = i3;
            speechPickActions = speechPickActions;
            provider = provider;
            modelSetupUi = modelSetupUi;
            str = str;
            z = false;
        }
        composer.endReplaceGroup();
        Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "speech-manual-" + this.$p.getName());
        final Provider provider2 = this.$p;
        boolean z4 = this.$testing;
        List<String> list2 = this.$rows;
        final SpeechPickActions speechPickActions2 = this.$actions;
        ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
        ListState.Running running = z4 ? ListState.Running.INSTANCE : null;
        boolean zIsEmpty = list2.isEmpty();
        composer.startReplaceGroup(-1633490746);
        boolean zChanged2 = composer.changed(speechPickActions2) | composer.changedInstance(provider2);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelContent$1$2$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return SpeechModelScreenKt$SpeechModelContent$1$2$1.invoke$lambda$5$lambda$4$lambda$3(speechPickActions2, provider2, (String) obj2);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        ModelsRolePickerKt.ManualModel(provider2, running, zIsEmpty, (Function1) objRememberedValue2, composer, 0);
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
