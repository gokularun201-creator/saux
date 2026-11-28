package com.wangzan101.mika.personal.ui;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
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
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaSpace;
import com.wangzan101.mika.ui.theme.MikaType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PersonalAgentScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class PersonalAgentScreenKt$PersonalProfileTabs$1$item$1 implements Function5<PersonalProfileTab, String, Modifier, Composer, Integer, Unit> {
    final /* synthetic */ MikaColors $c;
    final /* synthetic */ Function1<PersonalProfileTab, Unit> $onSelect;
    final /* synthetic */ PersonalProfileTab $selected;
    final /* synthetic */ boolean $showIcons;

    /* JADX WARN: Multi-variable type inference failed */
    PersonalAgentScreenKt$PersonalProfileTabs$1$item$1(PersonalProfileTab personalProfileTab, MikaColors mikaColors, Function1<? super PersonalProfileTab, Unit> function1, boolean z) {
        this.$selected = personalProfileTab;
        this.$c = mikaColors;
        this.$onSelect = function1;
        this.$showIcons = z;
    }

    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Unit invoke(PersonalProfileTab personalProfileTab, String str, Modifier modifier, Composer composer, Integer num) {
        invoke(personalProfileTab, str, modifier, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 function1, PersonalProfileTab personalProfileTab) {
        function1.invoke(personalProfileTab);
        return Unit.INSTANCE;
    }

    public final void invoke(final PersonalProfileTab tab, String label, Modifier modifier, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        if ((i & 6) == 0) {
            i2 = (composer.changed(tab.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composer.changed(label) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composer.changed(modifier) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 1171) == 1170 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-370095569, i3, -1, "com.wangzan101.mika.personal.ui.PersonalProfileTabs.<anonymous>.<anonymous> (PersonalAgentScreen.kt:438)");
        }
        boolean z = tab == this.$selected;
        MikaColors mikaColors = this.$c;
        long ink = z ? mikaColors.getInk() : mikaColors.getInk2();
        Modifier modifierM716heightInVpY3zN4$default = SizeKt.m716heightInVpY3zN4$default(modifier, Dp.m6302constructorimpl(42), 0.0f, 2, null);
        Modifier.Companion companionCardSurface = Modifier.INSTANCE;
        if (z) {
            companionCardSurface = SurfacesKt.cardSurface(companionCardSurface, this.$c, RoundedCornerShapeKt.getCircleShape());
        }
        Modifier modifierClip = ClipKt.clip(modifierM716heightInVpY3zN4$default.then(companionCardSurface), RoundedCornerShapeKt.getCircleShape());
        Role roleM5590boximpl = Role.m5590boximpl(Role.INSTANCE.m5603getTabo7Vup1c());
        composer.startReplaceGroup(-1633490746);
        boolean zChanged = composer.changed(this.$onSelect) | ((i3 & 14) == 4);
        final Function1<PersonalProfileTab, Unit> function1 = this.$onSelect;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.personal.ui.PersonalAgentScreenKt$PersonalProfileTabs$1$item$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PersonalAgentScreenKt$PersonalProfileTabs$1$item$1.invoke$lambda$1$lambda$0(function1, tab);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        Modifier modifierM685paddingVpY3zN4$default = PaddingKt.m685paddingVpY3zN4$default(SelectableKt.m937selectableXHw0xAI$default(modifierClip, z, false, roleM5590boximpl, (Function0) objRememberedValue, 2, null), MikaSpace.INSTANCE.m9251getS4D9Ej5fM(), 0.0f, 2, null);
        Arrangement.Horizontal horizontalM564spacedByD5KLDUw = Arrangement.INSTANCE.m564spacedByD5KLDUw(Dp.m6302constructorimpl(4), Alignment.INSTANCE.getCenterHorizontally());
        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
        boolean z2 = this.$showIcons;
        ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalM564spacedByD5KLDUw, centerVertically, composer, 54);
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM685paddingVpY3zN4$default);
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
        composer.startReplaceGroup(-1668377584);
        if (z2) {
            IconKt.m1832Iconww6aTOc(tab.getIcon(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), ink, composer, 432, 0);
        }
        composer.endReplaceGroup();
        TextKt.m2375Text4IGK_g(label, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getLabel(), composer, (i3 >> 3) & 14, 1575936, 57338);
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
