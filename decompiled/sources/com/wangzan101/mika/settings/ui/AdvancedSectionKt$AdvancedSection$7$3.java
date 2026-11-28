package com.wangzan101.mika.settings.ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.cap.sandbox.WorkspaceUsage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: AdvancedSection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class AdvancedSectionKt$AdvancedSection$7$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<WorkspaceUsage> $clearing$delegate;
    final /* synthetic */ Function1<WorkspaceUsage, Unit> $onClearWorkspace;
    final /* synthetic */ WorkspaceUsage $w;

    /* JADX WARN: Multi-variable type inference failed */
    AdvancedSectionKt$AdvancedSection$7$3(Function1<? super WorkspaceUsage, Unit> function1, WorkspaceUsage workspaceUsage, MutableState<WorkspaceUsage> mutableState) {
        this.$onClearWorkspace = function1;
        this.$w = workspaceUsage;
        this.$clearing$delegate = mutableState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 function1, WorkspaceUsage workspaceUsage, MutableState mutableState) {
        mutableState.setValue(null);
        function1.invoke(workspaceUsage);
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
            ComposerKt.traceEventStart(-1802844451, i, -1, "com.wangzan101.mika.settings.ui.AdvancedSection.<anonymous>.<anonymous> (AdvancedSection.kt:196)");
        }
        composer.startReplaceGroup(-1746271574);
        boolean zChanged = composer.changed(this.$onClearWorkspace) | composer.changed(this.$w);
        final Function1<WorkspaceUsage, Unit> function1 = this.$onClearWorkspace;
        final WorkspaceUsage workspaceUsage = this.$w;
        final MutableState<WorkspaceUsage> mutableState = this.$clearing$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$AdvancedSection$7$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AdvancedSectionKt$AdvancedSection$7$3.invoke$lambda$1$lambda$0(function1, workspaceUsage, mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$AdvancedSectionKt.INSTANCE.getLambda$1823097600$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
