package com.wangzan101.mika.task.ui;

import android.content.Context;
import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.core.trigger.TriggerDefinition;
import com.wangzan101.mika.core.trigger.TriggerSnapshot;
import com.wangzan101.mika.task.TriggerRuntime;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: PlansScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class PlansScreenKt$PlansScreen$11$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<TriggerDefinition> $deleting$delegate;
    final /* synthetic */ MutableState<String> $error$delegate;
    final /* synthetic */ TriggerDefinition $plan;
    final /* synthetic */ MutableState<TriggerSnapshot> $snapshot$delegate;

    PlansScreenKt$PlansScreen$11$3(Context context, TriggerDefinition triggerDefinition, MutableState<TriggerSnapshot> mutableState, MutableState<String> mutableState2, MutableState<TriggerDefinition> mutableState3) {
        this.$context = context;
        this.$plan = triggerDefinition;
        this.$snapshot$delegate = mutableState;
        this.$error$delegate = mutableState2;
        this.$deleting$delegate = mutableState3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(final Context context, final TriggerDefinition triggerDefinition, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        PlansScreenKt.PlansScreen$act(context, mutableState, mutableState2, new Function0() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$PlansScreen$11$3$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PlansScreenKt$PlansScreen$11$3.invoke$lambda$2$lambda$1$lambda$0(context, triggerDefinition);
            }
        });
        mutableState3.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Context context, TriggerDefinition triggerDefinition) {
        TriggerRuntime.INSTANCE.remove(context, triggerDefinition.getId());
        return Unit.INSTANCE;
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
            ComposerKt.traceEventStart(-1879576800, i, -1, "com.wangzan101.mika.task.ui.PlansScreen.<anonymous>.<anonymous> (PlansScreen.kt:194)");
        }
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance = composer.changedInstance(this.$context) | composer.changedInstance(this.$plan);
        final Context context = this.$context;
        final TriggerDefinition triggerDefinition = this.$plan;
        final MutableState<TriggerSnapshot> mutableState = this.$snapshot$delegate;
        final MutableState<String> mutableState2 = this.$error$delegate;
        final MutableState<TriggerDefinition> mutableState3 = this.$deleting$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.PlansScreenKt$PlansScreen$11$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlansScreenKt$PlansScreen$11$3.invoke$lambda$2$lambda$1(context, triggerDefinition, mutableState, mutableState2, mutableState3);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$PlansScreenKt.INSTANCE.m8930getLambda$1869921533$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
