package com.wangzan101.mika.calls.ui;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.components.ControlsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: CallNumberRuleEditor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$5 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<Boolean> $manual$delegate;

    CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$5(MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2) {
        this.$manual$delegate = mutableState;
        this.$busy$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
        invoke(lazyItemScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1448931658, i, -1, "com.wangzan101.mika.calls.ui.CallNumberRuleEditor.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallNumberRuleEditor.kt:150)");
        }
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{StringResources_androidKt.stringResource(R.string.calls_contacts_tab, composer, 0), StringResources_androidKt.stringResource(R.string.calls_manual_tab, composer, 0)});
        boolean zCallNumberRuleEditor$lambda$19 = CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$19(this.$manual$delegate);
        composer.startReplaceGroup(-1633490746);
        boolean zChanged = composer.changed(this.$manual$delegate);
        final MutableState<Boolean> mutableState = this.$busy$delegate;
        final MutableState<Boolean> mutableState2 = this.$manual$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$5$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$5.invoke$lambda$1$lambda$0(mutableState, mutableState2, ((Integer) obj).intValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ControlsKt.SegmentedControl(listListOf, zCallNumberRuleEditor$lambda$19 ? 1 : 0, (Function1) objRememberedValue, null, CollectionsKt.listOf((Object[]) new String[]{"call-contacts-tab", "call-manual-tab"}), composer, CpioConstants.C_ISBLK, 8);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2, int i) {
        if (!CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$26(mutableState)) {
            CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$20(mutableState2, i == 1);
        }
        return Unit.INSTANCE;
    }
}
