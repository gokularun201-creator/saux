package com.wangzan101.mika.settings.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.core.model.decision.DecisionConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JevSettingsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class JevSettingsScreenKt$JevSettingsScreen$1$1 extends FunctionReferenceImpl implements Function1<DecisionConfig, Unit> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<DecisionConfig> $config$delegate;
    final /* synthetic */ MutableState<String> $key$delegate;
    final /* synthetic */ MutableState<Integer> $notice$delegate;
    final /* synthetic */ MutableState<JevPreset> $preset$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JevSettingsScreenKt$JevSettingsScreen$1$1(MutableState<Boolean> mutableState, MutableState<DecisionConfig> mutableState2, MutableState<String> mutableState3, MutableState<JevPreset> mutableState4, MutableState<Integer> mutableState5) {
        super(1, Intrinsics.Kotlin.class, "edit", "JevSettingsScreen$edit(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lcom/wangzan101/mika/core/model/decision/DecisionConfig;)V", 0);
        this.$busy$delegate = mutableState;
        this.$config$delegate = mutableState2;
        this.$key$delegate = mutableState3;
        this.$preset$delegate = mutableState4;
        this.$notice$delegate = mutableState5;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(DecisionConfig decisionConfig) {
        invoke2(decisionConfig);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(DecisionConfig p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        JevSettingsScreenKt.JevSettingsScreen$edit(this.$busy$delegate, this.$config$delegate, this.$key$delegate, this.$preset$delegate, this.$notice$delegate, p0);
    }
}
