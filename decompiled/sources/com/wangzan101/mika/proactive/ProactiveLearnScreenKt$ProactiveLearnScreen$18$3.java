package com.wangzan101.mika.proactive;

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
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.wangzan101.mika.core.proactive.ContactRelation;
import com.wangzan101.mika.core.proactive.ObservedContact;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ProactiveLearnScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ProactiveLearnScreenKt$ProactiveLearnScreen$18$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ ObservedContact $c;
    final /* synthetic */ MutableState<ObservedContact> $editRelation$delegate;
    final /* synthetic */ ProactiveRuntime $runtime;

    ProactiveLearnScreenKt$ProactiveLearnScreen$18$3(ObservedContact observedContact, ProactiveRuntime proactiveRuntime, MutableState<ObservedContact> mutableState) {
        this.$c = observedContact;
        this.$runtime = proactiveRuntime;
        this.$editRelation$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$3$lambda$2$lambda$1(ProactiveRuntime proactiveRuntime, final ObservedContact observedContact, final ContactRelation contactRelation, MutableState mutableState) {
        proactiveRuntime.onLearn$app_release(new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ProactiveLearnScreen$18$3$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveLearnScreenKt$ProactiveLearnScreen$18$3.invoke$lambda$7$lambda$3$lambda$2$lambda$1$lambda$0(observedContact, contactRelation, (LearnRunner) obj);
            }
        });
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$3$lambda$2$lambda$1$lambda$0(ObservedContact observedContact, ContactRelation contactRelation, LearnRunner onLearn) {
        Intrinsics.checkNotNullParameter(onLearn, "$this$onLearn");
        LearnTopicOpsKt.setContactRelation(onLearn, observedContact.getId(), contactRelation);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6$lambda$5(ProactiveRuntime proactiveRuntime, final ObservedContact observedContact, MutableState mutableState) {
        proactiveRuntime.onLearn$app_release(new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ProactiveLearnScreen$18$3$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveLearnScreenKt$ProactiveLearnScreen$18$3.invoke$lambda$7$lambda$6$lambda$5$lambda$4(observedContact, (LearnRunner) obj);
            }
        });
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6$lambda$5$lambda$4(ObservedContact observedContact, LearnRunner onLearn) {
        Intrinsics.checkNotNullParameter(onLearn, "$this$onLearn");
        LearnTopicOpsKt.setContactRelation(onLearn, observedContact.getId(), null);
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2098832408, i, -1, "com.wangzan101.mika.proactive.ProactiveLearnScreen.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:306)");
        }
        final ObservedContact observedContact = this.$c;
        final ProactiveRuntime proactiveRuntime = this.$runtime;
        final MutableState<ObservedContact> mutableState = this.$editRelation$delegate;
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
        composer.startReplaceGroup(1983793621);
        for (final ContactRelation contactRelation : ContactRelation.getEntries()) {
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer.changedInstance(proactiveRuntime) | composer.changedInstance(observedContact) | composer.changed(contactRelation.ordinal());
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ProactiveLearnScreen$18$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProactiveLearnScreenKt$ProactiveLearnScreen$18$3.invoke$lambda$7$lambda$3$lambda$2$lambda$1(proactiveRuntime, observedContact, contactRelation, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(641520192, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ProactiveLearnScreen$18$3$1$1$2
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
                        ComposerKt.traceEventStart(641520192, i2, -1, "com.wangzan101.mika.proactive.ProactiveLearnScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:311)");
                    }
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(ProactiveLearnScreenKt.relationLabel(contactRelation), composer2, 0) + (observedContact.getUserRelation() == contactRelation ? " ✓" : ""), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            mutableState = mutableState;
        }
        final MutableState<ObservedContact> mutableState2 = mutableState;
        composer.endReplaceGroup();
        composer.startReplaceGroup(1983804118);
        if (observedContact.getUserRelation() != null) {
            composer.startReplaceGroup(-1746271574);
            boolean zChangedInstance2 = composer.changedInstance(proactiveRuntime) | composer.changedInstance(observedContact);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ProactiveLearnScreen$18$3$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProactiveLearnScreenKt$ProactiveLearnScreen$18$3.invoke$lambda$7$lambda$6$lambda$5(proactiveRuntime, observedContact, mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue2, null, false, null, null, null, null, null, null, ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.getLambda$1982422282$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
        }
        composer.endReplaceGroup();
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
