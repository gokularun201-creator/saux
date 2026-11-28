package com.wangzan101.mika.calls.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.calls.IncomingCallType;
import com.wangzan101.mika.calls.IncomingScope;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: CallNumberRuleEditor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$1 implements Function3<RowScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ CallNumberDraft $draft;
    final /* synthetic */ MutableState<IncomingScope> $mode$delegate;
    final /* synthetic */ Function0<Unit> $onDismiss;
    final /* synthetic */ Function5<IncomingScope, Set<String>, Set<? extends IncomingCallType>, Integer, Continuation<? super Boolean>, Object> $onSave;
    final /* synthetic */ CallContacts $permission;
    final /* synthetic */ MutableState<Boolean> $saveFailed$delegate;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ MutableIntState $seconds$delegate;
    final /* synthetic */ boolean $showTypes;
    final /* synthetic */ MutableState<Set<IncomingCallType>> $types$delegate;

    /* JADX WARN: Multi-variable type inference failed */
    CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$1(CallNumberDraft callNumberDraft, boolean z, CallContacts callContacts, CoroutineScope coroutineScope, Function5<? super IncomingScope, ? super Set<String>, ? super Set<? extends IncomingCallType>, ? super Integer, ? super Continuation<? super Boolean>, ? extends Object> function5, MutableState<IncomingScope> mutableState, MutableState<Set<IncomingCallType>> mutableState2, MutableIntState mutableIntState, Function0<Unit> function0, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4) {
        this.$draft = callNumberDraft;
        this.$showTypes = z;
        this.$permission = callContacts;
        this.$scope = coroutineScope;
        this.$onSave = function5;
        this.$mode$delegate = mutableState;
        this.$types$delegate = mutableState2;
        this.$seconds$delegate = mutableIntState;
        this.$onDismiss = function0;
        this.$busy$delegate = mutableState3;
        this.$saveFailed$delegate = mutableState4;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
        invoke(rowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    public final void invoke(RowScope TopBar, Composer composer, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(TopBar, "$this$TopBar");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1754011325, i, -1, "com.wangzan101.mika.calls.ui.CallNumberRuleEditor.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallNumberRuleEditor.kt:78)");
        }
        if (CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$26(this.$busy$delegate) || !this.$draft.getValid() || (this.$showTypes && CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$11(this.$types$delegate).isEmpty())) {
            z = false;
        } else {
            CallContacts callContacts = this.$permission;
            if ((callContacts != null ? callContacts.getActionLabel() : null) == null) {
                z = true;
            } else {
                z = false;
            }
        }
        boolean z2 = z;
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$onSave) | composer.changed(this.$mode$delegate) | composer.changedInstance(this.$draft) | composer.changed(this.$types$delegate) | composer.changed(this.$seconds$delegate) | composer.changed(this.$onDismiss);
        final CoroutineScope coroutineScope = this.$scope;
        final MutableState<Boolean> mutableState = this.$busy$delegate;
        final Function5<IncomingScope, Set<String>, Set<? extends IncomingCallType>, Integer, Continuation<? super Boolean>, Object> function5 = this.$onSave;
        final CallNumberDraft callNumberDraft = this.$draft;
        final Function0<Unit> function0 = this.$onDismiss;
        final MutableState<IncomingScope> mutableState2 = this.$mode$delegate;
        final MutableState<Set<IncomingCallType>> mutableState3 = this.$types$delegate;
        final MutableIntState mutableIntState = this.$seconds$delegate;
        final MutableState<Boolean> mutableState4 = this.$saveFailed$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$1.invoke$lambda$1$lambda$0(coroutineScope, mutableState, function5, callNumberDraft, function0, mutableState2, mutableState3, mutableIntState, mutableState4);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, null, z2, null, null, null, null, null, null, ComposableSingletons$CallNumberRuleEditorKt.INSTANCE.getLambda$1903179194$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 506);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(CoroutineScope coroutineScope, MutableState mutableState, Function5 function5, CallNumberDraft callNumberDraft, Function0 function0, MutableState mutableState2, MutableState mutableState3, MutableIntState mutableIntState, MutableState mutableState4) {
        CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$27(mutableState, true);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$1$1$1$1(function5, callNumberDraft, function0, mutableState2, mutableState3, mutableIntState, mutableState4, mutableState, null), 3, null);
        return Unit.INSTANCE;
    }
}
