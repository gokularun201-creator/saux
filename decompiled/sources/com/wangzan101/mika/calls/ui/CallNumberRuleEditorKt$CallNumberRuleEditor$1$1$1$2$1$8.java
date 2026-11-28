package com.wangzan101.mika.calls.ui;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.components.PagePartsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallNumberRuleEditor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$8 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<String> $query$delegate;

    CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$8(MutableState<String> mutableState) {
        this.$query$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
        invoke(lazyItemScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2026079752, i, -1, "com.wangzan101.mika.calls.ui.CallNumberRuleEditor.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallNumberRuleEditor.kt:183)");
        }
        String strCallNumberRuleEditor$lambda$23 = CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$23(this.$query$delegate);
        composer.startReplaceGroup(5004770);
        boolean zChanged = composer.changed(this.$query$delegate);
        final MutableState<String> mutableState = this.$query$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$8$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$8.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        PagePartsKt.SearchField(strCallNumberRuleEditor$lambda$23, (Function1) objRememberedValue, StringResources_androidKt.stringResource(R.string.calls_contacts_search, composer, 0), null, null, composer, 0, 24);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
