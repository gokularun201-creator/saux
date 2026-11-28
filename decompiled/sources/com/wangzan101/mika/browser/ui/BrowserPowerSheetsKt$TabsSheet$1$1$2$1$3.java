package com.wangzan101.mika.browser.ui;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.browser.BrowserTab;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrowserPowerSheets.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class BrowserPowerSheetsKt$TabsSheet$1$1$2$1$3 implements Function3<RowScope, Composer, Integer, Unit> {
    final /* synthetic */ MikaColors $c;
    final /* synthetic */ Function1<String, Unit> $onClose;
    final /* synthetic */ BrowserTab $t;

    /* JADX WARN: Multi-variable type inference failed */
    BrowserPowerSheetsKt$TabsSheet$1$1$2$1$3(Function1<? super String, Unit> function1, BrowserTab browserTab, MikaColors mikaColors) {
        this.$onClose = function1;
        this.$t = browserTab;
        this.$c = mikaColors;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
        invoke(rowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 function1, BrowserTab browserTab) {
        function1.invoke(browserTab.getId());
        return Unit.INSTANCE;
    }

    public final void invoke(RowScope ListRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(971041153, i, -1, "com.wangzan101.mika.browser.ui.TabsSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BrowserPowerSheets.kt:130)");
        }
        String strTr = UiTextKt.tr(R.string.browser_close_tab, new Object[0]);
        Modifier modifierClip = ClipKt.clip(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(36)), RoundedCornerShapeKt.getCircleShape());
        Role roleM5590boximpl = Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c());
        composer.startReplaceGroup(-1633490746);
        boolean zChanged = composer.changed(this.$onClose) | composer.changed(this.$t);
        final Function1<String, Unit> function1 = this.$onClose;
        final BrowserTab browserTab = this.$t;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserPowerSheetsKt$TabsSheet$1$1$2$1$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BrowserPowerSheetsKt$TabsSheet$1$1$2$1$3.invoke$lambda$1$lambda$0(function1, browserTab);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(modifierClip, false, strTr, roleM5590boximpl, (Function0) objRememberedValue, 1, null);
        Alignment center = Alignment.INSTANCE.getCenter();
        MikaColors mikaColors = this.$c;
        ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM271clickableXHw0xAI$default);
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
        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getClose(), strTr, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), mikaColors.getInk3(), composer, 390, 0);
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
