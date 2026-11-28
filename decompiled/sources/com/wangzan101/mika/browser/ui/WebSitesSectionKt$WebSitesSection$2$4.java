package com.wangzan101.mika.browser.ui;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.web.SiteEntry;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.theme.MikaTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: WebSitesSection.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class WebSitesSectionKt$WebSitesSection$2$4 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<String> $notice$delegate;
    final /* synthetic */ MutableState<SiteEntry> $picked$delegate;
    final /* synthetic */ SiteEntry $s;
    final /* synthetic */ WebSitesState $state;

    WebSitesSectionKt$WebSitesSection$2$4(WebSitesState webSitesState, SiteEntry siteEntry, MutableState<SiteEntry> mutableState, MutableState<String> mutableState2) {
        this.$state = webSitesState;
        this.$s = siteEntry;
        this.$picked$delegate = mutableState;
        this.$notice$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$2$lambda$1$lambda$0(Function1 function1, SiteEntry siteEntry, MutableState mutableState) {
        WebSitesSectionKt.WebSitesSection$lambda$2(mutableState, null);
        function1.invoke(siteEntry.getHost());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4$lambda$3(WebSitesState webSitesState, SiteEntry siteEntry, boolean z, MutableState mutableState, MutableState mutableState2) {
        WebSitesSectionKt.WebSitesSection$lambda$2(mutableState, null);
        webSitesState.getOnLogout().invoke(siteEntry.getHost());
        WebSitesSectionKt.WebSitesSection$lambda$8(mutableState2, z ? UiTextKt.tr(R.string.web_cleared, siteEntry.getHost()) : UiTextKt.tr(R.string.web_signed_out, siteEntry.getHost(), WebSitesSectionKt.getWEB_LOGOUT_PARTIAL()));
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2091187345, i, -1, "com.wangzan101.mika.browser.ui.WebSitesSection.<anonymous>.<anonymous> (WebSitesSection.kt:86)");
        }
        final WebSitesState webSitesState = this.$state;
        final SiteEntry siteEntry = this.$s;
        final MutableState<SiteEntry> mutableState = this.$picked$delegate;
        final MutableState<String> mutableState2 = this.$notice$delegate;
        ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
        Modifier.Companion companion = Modifier.INSTANCE;
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
        final Function1<String, Unit> onOpenLogin = webSitesState.getOnOpenLogin();
        composer.startReplaceGroup(1169247826);
        if (onOpenLogin != null) {
            composer.startReplaceGroup(-1746271574);
            boolean zChanged = composer.changed(onOpenLogin) | composer.changed(siteEntry);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.browser.ui.WebSitesSectionKt$WebSitesSection$2$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WebSitesSectionKt$WebSitesSection$2$4.invoke$lambda$5$lambda$2$lambda$1$lambda$0(onOpenLogin, siteEntry, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$WebSitesSectionKt.INSTANCE.m6808getLambda$227979754$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
        }
        composer.endReplaceGroup();
        final boolean zChallenged = siteEntry.challenged(System.currentTimeMillis());
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance = composer.changedInstance(webSitesState) | composer.changed(siteEntry) | composer.changed(zChallenged);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.browser.ui.WebSitesSectionKt$WebSitesSection$2$4$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WebSitesSectionKt$WebSitesSection$2$4.invoke$lambda$5$lambda$4$lambda$3(webSitesState, siteEntry, zChallenged, mutableState, mutableState2);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue2, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1501887582, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.WebSitesSectionKt$WebSitesSection$2$4$1$3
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
                    ComposerKt.traceEventStart(-1501887582, i2, -1, "com.wangzan101.mika.browser.ui.WebSitesSection.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WebSitesSection.kt:95)");
                }
                TextKt.m2375Text4IGK_g(zChallenged ? UiTextKt.tr(R.string.web_clear_site, new Object[0]) : UiTextKt.tr(R.string.web_sign_out_site, new Object[0]), (Modifier) null, MikaTheme.INSTANCE.getColors(composer2, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131066);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }, composer, 54), composer, LZMA2Options.DICT_SIZE_MAX, 510);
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
