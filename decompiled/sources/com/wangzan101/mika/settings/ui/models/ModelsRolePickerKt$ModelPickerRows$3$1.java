package com.wangzan101.mika.settings.ui.models;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.wangzan101.mika.core.frontdesk.DeskLinesKt;
import com.wangzan101.mika.settings.ModelOption;
import com.wangzan101.mika.settings.Provider;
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

/* JADX INFO: compiled from: ModelsRolePicker.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ModelsRolePickerKt$ModelPickerRows$3$1 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ boolean $forVision;
    final /* synthetic */ Function2<String, String, Boolean> $isSelected;
    final /* synthetic */ ListState $manual;
    final /* synthetic */ Function2<String, String, Unit> $pick;
    final /* synthetic */ Function2<String, String, Unit> $pickManual;
    final /* synthetic */ Provider $provider;
    final /* synthetic */ List<ModelOption> $shown;

    /* JADX WARN: Multi-variable type inference failed */
    ModelsRolePickerKt$ModelPickerRows$3$1(List<ModelOption> list, Function2<? super String, ? super String, Unit> function2, Provider provider, ListState listState, Function2<? super String, ? super String, Boolean> function3, Function2<? super String, ? super String, Unit> function4, boolean z) {
        this.$shown = list;
        this.$pickManual = function2;
        this.$provider = provider;
        this.$manual = listState;
        this.$isSelected = function3;
        this.$pick = function4;
        this.$forVision = z;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function2 function2, Provider provider, ModelOption modelOption) {
        function2.invoke(provider.getId(), modelOption.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3(Function2 function2, Provider provider, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function2.invoke(provider.getId(), it);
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
            ComposerKt.traceEventStart(168146256, i, -1, "com.wangzan101.mika.settings.ui.models.ModelPickerRows.<anonymous>.<anonymous> (ModelsRolePicker.kt:152)");
        }
        composer2.startReplaceGroup(-1620203584);
        List listTake = CollectionsKt.take(this.$shown, 80);
        Function2<String, String, Boolean> function2 = this.$isSelected;
        final Provider provider = this.$provider;
        final Function2<String, String, Unit> function3 = this.$pick;
        ListState listState = this.$manual;
        final boolean z = this.$forVision;
        int i2 = 0;
        for (Object obj : listTake) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final ModelOption modelOption = (ModelOption) obj;
            String id = modelOption.getId();
            boolean zBooleanValue = function2.invoke(provider.getId(), modelOption.getId()).booleanValue();
            composer2.startReplaceGroup(-1746271574);
            boolean zChanged = composer2.changed(function3) | composer2.changedInstance(provider) | composer2.changedInstance(modelOption);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$ModelPickerRows$3$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelsRolePickerKt$ModelPickerRows$3$1.invoke$lambda$2$lambda$1$lambda$0(function3, provider, modelOption);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            composer.endReplaceGroup();
            RowsKt.RadioRow(id, zBooleanValue, function0, null, i2 == 0, !Intrinsics.areEqual(listState, ListState.Running.INSTANCE), ModelContextControlsKt.getModelIdStyle(), ComposableLambdaKt.rememberComposableLambda(-839411322, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$ModelPickerRows$3$1$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i4) {
                    if ((i4 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-839411322, i4, -1, "com.wangzan101.mika.settings.ui.models.ModelPickerRows.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelsRolePicker.kt:157)");
                    }
                    ModelContextControlsKt.Tags(modelOption, z, false, composer3, 0, 4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), null, null, null, composer, 14155776, 0, DeskLinesKt.DESK_RESULT_MAX_CHARS);
            composer2 = composer;
            i2 = i3;
            z = z;
            listState = listState;
            function3 = function3;
            function2 = function2;
            provider = provider;
        }
        composer.endReplaceGroup();
        if (this.$pickManual != null) {
            Provider provider2 = this.$provider;
            ListState listState2 = this.$manual;
            boolean zIsEmpty = this.$shown.isEmpty();
            composer.startReplaceGroup(-1633490746);
            boolean zChanged2 = composer.changed(this.$pickManual) | composer.changedInstance(this.$provider);
            final Function2<String, String, Unit> function4 = this.$pickManual;
            final Provider provider3 = this.$provider;
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$ModelPickerRows$3$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ModelsRolePickerKt$ModelPickerRows$3$1.invoke$lambda$4$lambda$3(function4, provider3, (String) obj2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            ModelsRolePickerKt.ManualModel(provider2, listState2, zIsEmpty, (Function1) objRememberedValue2, composer, 0);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
