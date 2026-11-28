package com.wangzan101.mika.proactive;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.proactive.SourceTier;
import com.wangzan101.mika.ui.components.RowsKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: ProactiveScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ProactiveScreenKt$ProactiveScreen$17$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ SourceTier $current;
    final /* synthetic */ MutableState<String> $pickApp$delegate;
    final /* synthetic */ String $pkg;
    final /* synthetic */ ProactiveRuntime $runtime;
    final /* synthetic */ MutableState<Boolean> $unsaved$delegate;

    ProactiveScreenKt$ProactiveScreen$17$3(SourceTier sourceTier, ProactiveRuntime proactiveRuntime, String str, MutableState<Boolean> mutableState, MutableState<String> mutableState2) {
        this.$current = sourceTier;
        this.$runtime = proactiveRuntime;
        this.$pkg = str;
        this.$unsaved$delegate = mutableState;
        this.$pickApp$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$1$lambda$0(ProactiveRuntime proactiveRuntime, String str, MutableState mutableState, MutableState mutableState2) {
        ProactiveScreenKt.ProactiveScreen$lambda$55(mutableState, !proactiveRuntime.setAppReading(str, null) || proactiveRuntime.getAllowed().getDirty());
        ProactiveScreenKt.ProactiveScreen$lambda$52(mutableState2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2(ProactiveRuntime proactiveRuntime, String str, SourceTier sourceTier, MutableState mutableState, MutableState mutableState2) {
        ProactiveScreenKt.ProactiveScreen$lambda$55(mutableState, !proactiveRuntime.setAppReading(str, sourceTier) || proactiveRuntime.getAllowed().getDirty());
        ProactiveScreenKt.ProactiveScreen$lambda$52(mutableState2, null);
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2132192849, i, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous>.<anonymous> (ProactiveScreen.kt:372)");
        }
        SourceTier sourceTier = this.$current;
        final ProactiveRuntime proactiveRuntime = this.$runtime;
        final String str = this.$pkg;
        final MutableState<Boolean> mutableState = this.$unsaved$delegate;
        final MutableState<String> mutableState2 = this.$pickApp$delegate;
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
        String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_app_off, composer, 0);
        boolean z = sourceTier == null;
        String strStringResource2 = StringResources_androidKt.stringResource(R.string.proactive_app_off_sub, composer, 0);
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance = composer.changedInstance(proactiveRuntime) | composer.changed(str);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$17$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ProactiveScreenKt$ProactiveScreen$17$3.invoke$lambda$5$lambda$1$lambda$0(proactiveRuntime, str, mutableState, mutableState2);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        String str2 = str;
        ProactiveRuntime proactiveRuntime2 = proactiveRuntime;
        SourceTier sourceTier2 = sourceTier;
        RowsKt.RadioRow(strStringResource, z, (Function0) objRememberedValue, null, true, false, null, null, null, strStringResource2, null, composer, CpioConstants.C_ISBLK, 0, 1512);
        composer.startReplaceGroup(2027044278);
        Iterator<SourceTier> it = SourceTier.getEntries().iterator();
        while (it.hasNext()) {
            final SourceTier next = it.next();
            String strStringResource3 = StringResources_androidKt.stringResource(ProactiveScreenKt.tierName(next), composer, 0);
            SourceTier sourceTier3 = sourceTier2;
            boolean z2 = next == sourceTier3;
            composer.startReplaceGroup(-1224400529);
            final ProactiveRuntime proactiveRuntime3 = proactiveRuntime2;
            final String str3 = str2;
            boolean zChangedInstance2 = composer.changedInstance(proactiveRuntime3) | composer.changed(str3) | composer.changed(next.ordinal());
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$17$3$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProactiveScreenKt$ProactiveScreen$17$3.invoke$lambda$5$lambda$4$lambda$3$lambda$2(proactiveRuntime3, str3, next, mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(obj);
                objRememberedValue2 = obj;
            }
            composer.endReplaceGroup();
            RowsKt.RadioRow(strStringResource3, z2, (Function0) objRememberedValue2, null, false, false, null, null, null, StringResources_androidKt.stringResource(ProactiveScreenKt.tierDesc(next), composer, 0), null, composer, 0, 0, 1528);
            proactiveRuntime2 = proactiveRuntime3;
            sourceTier2 = sourceTier3;
            str2 = str3;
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
