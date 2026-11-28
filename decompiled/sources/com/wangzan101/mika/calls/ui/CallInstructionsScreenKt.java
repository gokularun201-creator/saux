package com.wangzan101.mika.calls.ui;

import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.platform.WindowInfo;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import com.wangzan101.mika.R;
import com.wangzan101.mika.calls.CallRuntime;
import com.wangzan101.mika.calls.instructions.CallInstruction;
import com.wangzan101.mika.calls.instructions.CallInstructionStore;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.text.DateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: CallInstructionsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\t\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001aA\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u000eH\u0003¢\u0006\u0002\u0010\u000f¨\u0006\u0010²\u0006\u0010\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u0012X\u008a\u0084\u0002²\u0006\f\u0010\u0013\u001a\u0004\u0018\u00010\u000bX\u008a\u0084\u0002²\u0006\f\u0010\u0014\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002²\u0006\f\u0010\u0015\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002²\u0006\f\u0010\u0016\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\f\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u008a\u008e\u0002"}, d2 = {"CallInstructionsScreen", "", "runtime", "Lcom/wangzan101/mika/calls/CallRuntime;", "onBack", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/calls/CallRuntime;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "InstructionEditor", "row", "Lcom/wangzan101/mika/calls/instructions/CallInstruction;", "saveError", "", "onDismiss", "onSave", "Lkotlin/Function1;", "(Lcom/wangzan101/mika/calls/instructions/CallInstruction;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_release", "rules", "", "storageError", "draft", "deleting", "feedback", TerminalActivity.EXTRA_TITLE, "situation", "response", "expiry", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallInstructionsScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallInstructionsScreen$lambda$22(CallRuntime callRuntime, Function0 function0, int i, Composer composer, int i2) {
        CallInstructionsScreen(callRuntime, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstructionEditor$lambda$35(CallInstruction callInstruction, String str, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        InstructionEditor(callInstruction, str, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ String access$InstructionEditor$lambda$24(MutableState mutableState) {
        return InstructionEditor$lambda$24(mutableState);
    }

    public static final /* synthetic */ String access$InstructionEditor$lambda$27(MutableState mutableState) {
        return InstructionEditor$lambda$27(mutableState);
    }

    public static final /* synthetic */ String access$InstructionEditor$lambda$30(MutableState mutableState) {
        return InstructionEditor$lambda$30(mutableState);
    }

    public static final void CallInstructionsScreen(final CallRuntime runtime, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        final String str;
        int i3;
        String str2;
        final CoroutineScope coroutineScope;
        Composer composer2;
        final MutableState mutableState;
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-331706414);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(runtime) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-331706414, i2, -1, "com.wangzan101.mika.calls.ui.CallInstructionsScreen (CallInstructionsScreen.kt:33)");
            }
            final CallInstructionStore instructions = runtime.getInstructions();
            State stateCollectAsState = SnapshotStateKt.collectAsState(instructions.getItems(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(instructions.getError(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope2 = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            final String strStringResource = StringResources_androidKt.stringResource(R.string.call_instructions_saved, composerStartRestartGroup, 0);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.call_instructions_failed, composerStartRestartGroup, 0);
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.call_instructions_delivery, composerStartRestartGroup, 0);
            String strStringResource4 = StringResources_androidKt.stringResource(R.string.call_instructions_delivery_when, composerStartRestartGroup, 0);
            String strStringResource5 = StringResources_androidKt.stringResource(R.string.call_instructions_delivery_reply, composerStartRestartGroup, 0);
            String strStringResource6 = StringResources_androidKt.stringResource(R.string.call_instructions_business, composerStartRestartGroup, 0);
            String strStringResource7 = StringResources_androidKt.stringResource(R.string.call_instructions_business_when, composerStartRestartGroup, 0);
            String strStringResource8 = StringResources_androidKt.stringResource(R.string.call_instructions_business_reply, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(instructions);
            CallInstructionsScreenKt$CallInstructionsScreen$1$1 callInstructionsScreenKt$CallInstructionsScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || callInstructionsScreenKt$CallInstructionsScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                callInstructionsScreenKt$CallInstructionsScreen$1$1RememberedValue = new CallInstructionsScreenKt$CallInstructionsScreen$1$1(instructions, null);
                composerStartRestartGroup.updateRememberedValue(callInstructionsScreenKt$CallInstructionsScreen$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(instructions, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) callInstructionsScreenKt$CallInstructionsScreen$1$1RememberedValue, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            int i4 = i2 & 112;
            boolean z = i4 == 32;
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallInstructionsScreenKt.CallInstructionsScreen$lambda$13$lambda$12(onBack, mutableState2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composerStartRestartGroup.endReplaceGroup();
            BackHandlerKt.BackHandler(false, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 1);
            PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.call_instructions_title, composerStartRestartGroup, 0), onBack, WindowInsetsPadding_androidKt.imePadding(TestTagKt.testTag(Modifier.INSTANCE, "call-instructions")), null, null, ComposableLambdaKt.rememberComposableLambda(-2072594919, true, new AnonymousClass3(mutableState2, stateCollectAsState, strStringResource3, strStringResource4, strStringResource5, strStringResource6, strStringResource7, strStringResource8, coroutineScope2, strStringResource, strStringResource2, instructions, mutableState4, mutableState3, stateCollectAsState2), composerStartRestartGroup, 54), composerStartRestartGroup, 196608 | i4, 24);
            CallInstruction callInstructionCallInstructionsScreen$lambda$3 = CallInstructionsScreen$lambda$3(mutableState2);
            composerStartRestartGroup.startReplaceGroup(-942170157);
            if (callInstructionCallInstructionsScreen$lambda$3 == null) {
                str = strStringResource2;
                coroutineScope = coroutineScope2;
            } else {
                String strCallInstructionsScreen$lambda$9 = CallInstructionsScreen$lambda$9(mutableState4);
                str = strStringResource2;
                if (Boolean.valueOf(Intrinsics.areEqual(strCallInstructionsScreen$lambda$9, str)).booleanValue()) {
                    str2 = strCallInstructionsScreen$lambda$9;
                    i3 = 5004770;
                } else {
                    i3 = 5004770;
                    str2 = null;
                }
                composerStartRestartGroup.startReplaceGroup(i3);
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallInstructionsScreenKt.CallInstructionsScreen$lambda$19$lambda$16$lambda$15(mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                Function0 function0 = (Function0) objRememberedValue6;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                coroutineScope = coroutineScope2;
                boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(instructions) | composerStartRestartGroup.changed(strStringResource) | composerStartRestartGroup.changed(str);
                Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CallInstructionsScreenKt.CallInstructionsScreen$lambda$19$lambda$18$lambda$17(coroutineScope, strStringResource, str, instructions, mutableState2, mutableState4, (CallInstruction) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                composerStartRestartGroup.endReplaceGroup();
                InstructionEditor(callInstructionCallInstructionsScreen$lambda$3, str2, function0, (Function1) objRememberedValue7, composerStartRestartGroup, 384);
                Unit unit = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            if (CallInstructionsScreen$lambda$6(mutableState3) != null) {
                composerStartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState3;
                    objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallInstructionsScreenKt.CallInstructionsScreen$lambda$21$lambda$20(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                } else {
                    mutableState = mutableState3;
                }
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0((Function0) objRememberedValue8, ComposableLambdaKt.rememberComposableLambda(2098191077, true, new AnonymousClass6(coroutineScope, strStringResource, str, instructions, mutableState, mutableState4), composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(775012131, true, new AnonymousClass7(mutableState), composerStartRestartGroup, 54), null, ComposableSingletons$CallInstructionsScreenKt.INSTANCE.m6971getLambda$548166815$app_release(), ComposableSingletons$CallInstructionsScreenKt.INSTANCE.m6966getLambda$1209756288$app_release(), null, 0L, 0L, 0L, 0L, 0.0f, null, composer2, 1772598, 0, 16276);
            } else {
                composer2 = composerStartRestartGroup;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallInstructionsScreenKt.CallInstructionsScreen$lambda$22(runtime, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final CallInstruction CallInstructionsScreen$lambda$3(MutableState<CallInstruction> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CallInstruction CallInstructionsScreen$lambda$6(MutableState<CallInstruction> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String CallInstructionsScreen$lambda$9(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallInstructionsScreen$mutate(CoroutineScope coroutineScope, String str, String str2, MutableState<String> mutableState, Function0<Unit> function0) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CallInstructionsScreenKt$CallInstructionsScreen$mutate$1(function0, str, str2, mutableState, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallInstructionsScreen$lambda$13$lambda$12(Function0 function0, MutableState mutableState) {
        if (CallInstructionsScreen$lambda$3(mutableState) != null) {
            mutableState.setValue(null);
        } else {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$CallInstructionsScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: CallInstructionsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ String $businessReply;
        final /* synthetic */ String $businessTitle;
        final /* synthetic */ String $businessWhen;
        final /* synthetic */ MutableState<CallInstruction> $deleting$delegate;
        final /* synthetic */ String $deliveryReply;
        final /* synthetic */ String $deliveryTitle;
        final /* synthetic */ String $deliveryWhen;
        final /* synthetic */ MutableState<CallInstruction> $draft$delegate;
        final /* synthetic */ String $failedLabel;
        final /* synthetic */ MutableState<String> $feedback$delegate;
        final /* synthetic */ State<List<CallInstruction>> $rules$delegate;
        final /* synthetic */ String $savedLabel;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ State<String> $storageError$delegate;
        final /* synthetic */ CallInstructionStore $store;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(MutableState<CallInstruction> mutableState, State<? extends List<CallInstruction>> state, String str, String str2, String str3, String str4, String str5, String str6, CoroutineScope coroutineScope, String str7, String str8, CallInstructionStore callInstructionStore, MutableState<String> mutableState2, MutableState<CallInstruction> mutableState3, State<String> state2) {
            this.$draft$delegate = mutableState;
            this.$rules$delegate = state;
            this.$deliveryTitle = str;
            this.$deliveryWhen = str2;
            this.$deliveryReply = str3;
            this.$businessTitle = str4;
            this.$businessWhen = str5;
            this.$businessReply = str6;
            this.$scope = coroutineScope;
            this.$savedLabel = str7;
            this.$failedLabel = str8;
            this.$store = callInstructionStore;
            this.$feedback$delegate = mutableState2;
            this.$deleting$delegate = mutableState3;
            this.$storageError$delegate = state2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            CallInstructionsScreenKt.CallInstructionsScreen$lambda$4(mutableState, new CallInstruction("", "", "", "", false, (Long) null, 48, (DefaultConstructorMarker) null));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$3$lambda$2(String str, String str2, String str3, MutableState mutableState) {
            CallInstructionsScreenKt.CallInstructionsScreen$lambda$4(mutableState, new CallInstruction("", str, str2, str3, false, (Long) null, 48, (DefaultConstructorMarker) null));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5$lambda$4(String str, String str2, String str3, MutableState mutableState) {
            CallInstructionsScreenKt.CallInstructionsScreen$lambda$4(mutableState, new CallInstruction("", str, str2, str3, false, (Long) null, 48, (DefaultConstructorMarker) null));
            return Unit.INSTANCE;
        }

        /* JADX WARN: Type inference failed for: r15v1 */
        /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r15v9 */
        public final void invoke(ColumnScope PageScaffold, Composer composer, int i) {
            ?? r15;
            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2072594919, i, -1, "com.wangzan101.mika.calls.ui.CallInstructionsScreen.<anonymous> (CallInstructionsScreen.kt:62)");
            }
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.call_instructions_intro, composer, 0), null, 0L, composer, 0, 6);
            String strStringResource = StringResources_androidKt.stringResource(R.string.call_instructions_add, composer, 0);
            composer.startReplaceGroup(5004770);
            final MutableState<CallInstruction> mutableState = this.$draft$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$CallInstructionsScreen$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallInstructionsScreenKt.AnonymousClass3.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ControlsKt.MikaButton(strStringResource, (Function0) objRememberedValue, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "call-instruction-add"), null, null, false, composer, 432, 56);
            composer.startReplaceGroup(1101117301);
            if (CallInstructionsScreenKt.CallInstructionsScreen$lambda$0(this.$rules$delegate).isEmpty()) {
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.call_instructions_empty, composer, 0), null, 0L, composer, 0, 6);
                RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.call_instructions_presets, composer, 0), null, composer, 0, 2);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8));
                final String str = this.$deliveryTitle;
                final String str2 = this.$deliveryWhen;
                final String str3 = this.$deliveryReply;
                final String str4 = this.$businessTitle;
                final String str5 = this.$businessWhen;
                final String str6 = this.$businessReply;
                final MutableState<CallInstruction> mutableState2 = this.$draft$delegate;
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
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
                composer.startReplaceGroup(-1224400529);
                boolean zChanged = composer.changed(str) | composer.changed(str2) | composer.changed(str3);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$CallInstructionsScreen$3$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallInstructionsScreenKt.AnonymousClass3.invoke$lambda$6$lambda$3$lambda$2(str, str2, str3, mutableState2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                ButtonKt.TextButton((Function0) objRememberedValue2, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1359446251, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$CallInstructionsScreen$3$2$2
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
                            ComposerKt.traceEventStart(-1359446251, i2, -1, "com.wangzan101.mika.calls.ui.CallInstructionsScreen.<anonymous>.<anonymous>.<anonymous> (CallInstructionsScreen.kt:70)");
                        }
                        TextKt.m2375Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, LZMA2Options.DICT_SIZE_MAX, 510);
                composer.startReplaceGroup(-1224400529);
                boolean zChanged2 = composer.changed(str4) | composer.changed(str5) | composer.changed(str6);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$CallInstructionsScreen$3$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallInstructionsScreenKt.AnonymousClass3.invoke$lambda$6$lambda$5$lambda$4(str4, str5, str6, mutableState2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                composer.endReplaceGroup();
                r15 = 1;
                ButtonKt.TextButton((Function0) objRememberedValue3, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(511281228, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$CallInstructionsScreen$3$2$4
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
                            ComposerKt.traceEventStart(511281228, i2, -1, "com.wangzan101.mika.calls.ui.CallInstructionsScreen.<anonymous>.<anonymous>.<anonymous> (CallInstructionsScreen.kt:71)");
                        }
                        TextKt.m2375Text4IGK_g(str4, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, LZMA2Options.DICT_SIZE_MAX, 510);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
            } else {
                r15 = 1;
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(1101135574);
            List listCallInstructionsScreen$lambda$0 = CallInstructionsScreenKt.CallInstructionsScreen$lambda$0(this.$rules$delegate);
            CoroutineScope coroutineScope = this.$scope;
            String str7 = this.$savedLabel;
            String str8 = this.$failedLabel;
            CallInstructionStore callInstructionStore = this.$store;
            MutableState<String> mutableState3 = this.$feedback$delegate;
            MutableState<CallInstruction> mutableState4 = this.$draft$delegate;
            MutableState<CallInstruction> mutableState5 = this.$deleting$delegate;
            Iterator it = listCallInstructionsScreen$lambda$0.iterator();
            while (it.hasNext()) {
                MutableState<CallInstruction> mutableState6 = mutableState5;
                MutableState<CallInstruction> mutableState7 = mutableState4;
                SurfacesKt.MikaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r15, null), null, ComposableLambdaKt.rememberComposableLambda(-366235949, r15, new CallInstructionsScreenKt$CallInstructionsScreen$3$3$1((CallInstruction) it.next(), coroutineScope, str7, str8, callInstructionStore, mutableState3, mutableState7, mutableState6), composer, 54), composer, 390, 2);
                mutableState5 = mutableState6;
                mutableState4 = mutableState7;
                mutableState3 = mutableState3;
                callInstructionStore = callInstructionStore;
            }
            composer.endReplaceGroup();
            String strCallInstructionsScreen$lambda$1 = CallInstructionsScreenKt.CallInstructionsScreen$lambda$1(this.$storageError$delegate);
            String strCallInstructionsScreen$lambda$9 = strCallInstructionsScreen$lambda$1 == null ? CallInstructionsScreenKt.CallInstructionsScreen$lambda$9(this.$feedback$delegate) : strCallInstructionsScreen$lambda$1;
            if (strCallInstructionsScreen$lambda$9 != null) {
                RowsKt.m9157FooterNoteFNF3uiM(strCallInstructionsScreen$lambda$9, null, 0L, composer, 0, 6);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallInstructionsScreen$lambda$19$lambda$16$lambda$15(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallInstructionsScreen$lambda$19$lambda$18$lambda$17(CoroutineScope coroutineScope, String str, String str2, CallInstructionStore callInstructionStore, MutableState mutableState, MutableState mutableState2, CallInstruction edited) {
        Intrinsics.checkNotNullParameter(edited, "edited");
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CallInstructionsScreenKt$CallInstructionsScreen$4$3$1$1(str, str2, callInstructionStore, edited, mutableState, mutableState2, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallInstructionsScreen$lambda$21$lambda$20(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$CallInstructionsScreen$6, reason: invalid class name */
    /* JADX INFO: compiled from: CallInstructionsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<CallInstruction> $deleting$delegate;
        final /* synthetic */ String $failedLabel;
        final /* synthetic */ MutableState<String> $feedback$delegate;
        final /* synthetic */ String $savedLabel;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ CallInstructionStore $store;

        AnonymousClass6(CoroutineScope coroutineScope, String str, String str2, CallInstructionStore callInstructionStore, MutableState<CallInstruction> mutableState, MutableState<String> mutableState2) {
            this.$scope = coroutineScope;
            this.$savedLabel = str;
            this.$failedLabel = str2;
            this.$store = callInstructionStore;
            this.$deleting$delegate = mutableState;
            this.$feedback$delegate = mutableState2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(MutableState mutableState, final CallInstructionStore callInstructionStore, CoroutineScope coroutineScope, String str, String str2, MutableState mutableState2) {
            CallInstruction callInstructionCallInstructionsScreen$lambda$6 = CallInstructionsScreenKt.CallInstructionsScreen$lambda$6(mutableState);
            Intrinsics.checkNotNull(callInstructionCallInstructionsScreen$lambda$6);
            final String id = callInstructionCallInstructionsScreen$lambda$6.getId();
            CallInstructionsScreenKt.CallInstructionsScreen$lambda$7(mutableState, null);
            CallInstructionsScreenKt.CallInstructionsScreen$mutate(coroutineScope, str, str2, mutableState2, new Function0() { // from class: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$CallInstructionsScreen$6$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CallInstructionsScreenKt.AnonymousClass6.invoke$lambda$2$lambda$1$lambda$0(callInstructionStore, id);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(CallInstructionStore callInstructionStore, String str) {
            callInstructionStore.remove(str);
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
                ComposerKt.traceEventStart(2098191077, i, -1, "com.wangzan101.mika.calls.ui.CallInstructionsScreen.<anonymous> (CallInstructionsScreen.kt:104)");
            }
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changed(this.$savedLabel) | composer.changed(this.$failedLabel) | composer.changedInstance(this.$store);
            final MutableState<CallInstruction> mutableState = this.$deleting$delegate;
            final CallInstructionStore callInstructionStore = this.$store;
            final CoroutineScope coroutineScope = this.$scope;
            final String str = this.$savedLabel;
            final String str2 = this.$failedLabel;
            final MutableState<String> mutableState2 = this.$feedback$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$CallInstructionsScreen$6$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallInstructionsScreenKt.AnonymousClass6.invoke$lambda$2$lambda$1(mutableState, callInstructionStore, coroutineScope, str, str2, mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$CallInstructionsScreenKt.INSTANCE.getLambda$1228267784$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$CallInstructionsScreen$7, reason: invalid class name */
    /* JADX INFO: compiled from: CallInstructionsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass7 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<CallInstruction> $deleting$delegate;

        AnonymousClass7(MutableState<CallInstruction> mutableState) {
            this.$deleting$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            CallInstructionsScreenKt.CallInstructionsScreen$lambda$7(mutableState, null);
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
                ComposerKt.traceEventStart(775012131, i, -1, "com.wangzan101.mika.calls.ui.CallInstructionsScreen.<anonymous> (CallInstructionsScreen.kt:105)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<CallInstruction> mutableState = this.$deleting$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$CallInstructionsScreen$7$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallInstructionsScreenKt.AnonymousClass7.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$CallInstructionsScreenKt.INSTANCE.m6972getLambda$94911162$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    private static final void InstructionEditor(final CallInstruction callInstruction, final String str, final Function0<Unit> function0, final Function1<? super CallInstruction, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-947809108);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(callInstruction) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-947809108, i3, -1, "com.wangzan101.mika.calls.ui.InstructionEditor (CallInstructionsScreen.kt:109)");
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(callInstruction.getTitle(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z2 = i4 == 4;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(callInstruction.getSituation(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z3 = i4 == 4;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(callInstruction.getResponse(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z4 = i4 == 4;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (z4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(callInstruction.getExpiresAtMs(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0(function0, ComposableLambdaKt.rememberComposableLambda(-466791068, true, new AnonymousClass1(function1, callInstruction, mutableState, mutableState2, mutableState3, mutableState4), composerStartRestartGroup, 54), WindowInsetsPadding_androidKt.imePadding(Modifier.INSTANCE), ComposableLambdaKt.rememberComposableLambda(1427542818, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt.InstructionEditor.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i5) {
                    if ((i5 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1427542818, i5, -1, "com.wangzan101.mika.calls.ui.InstructionEditor.<anonymous> (CallInstructionsScreen.kt:152)");
                    }
                    ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$CallInstructionsScreenKt.INSTANCE.m6968getLambda$1919274235$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-973090592, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt.InstructionEditor.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i5) {
                    if ((i5 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-973090592, i5, -1, "com.wangzan101.mika.calls.ui.InstructionEditor.<anonymous> (CallInstructionsScreen.kt:114)");
                    }
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(StringsKt.isBlank(callInstruction.getId()) ? R.string.call_instructions_add : R.string.call_instructions_edit, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-25923649, true, new AnonymousClass4(callInstruction, mutableState, mutableState2, mutableState3, mutableState4, str), composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, new DialogProperties(false, false, null, false, false, 15, null), composer2, ((i3 >> 6) & 14) | 1772592, 3072, 8080);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallInstructionsScreenKt.InstructionEditor$lambda$35(callInstruction, str, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String InstructionEditor$lambda$24(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String InstructionEditor$lambda$27(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String InstructionEditor$lambda$30(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long InstructionEditor$lambda$33(MutableState<Long> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$InstructionEditor$4, reason: invalid class name */
    /* JADX INFO: compiled from: CallInstructionsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Long> $expiry$delegate;
        final /* synthetic */ MutableState<String> $response$delegate;
        final /* synthetic */ CallInstruction $row;
        final /* synthetic */ String $saveError;
        final /* synthetic */ MutableState<String> $situation$delegate;
        final /* synthetic */ MutableState<String> $title$delegate;

        AnonymousClass4(CallInstruction callInstruction, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Long> mutableState4, String str) {
            this.$row = callInstruction;
            this.$title$delegate = mutableState;
            this.$situation$delegate = mutableState2;
            this.$response$delegate = mutableState3;
            this.$expiry$delegate = mutableState4;
            this.$saveError = str;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$17$lambda$3$lambda$2(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            CallInstructionsScreenKt.InstructionEditor$lambda$25(mutableState, StringsKt.take(it, 64));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$17$lambda$5$lambda$4(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            CallInstructionsScreenKt.InstructionEditor$lambda$28(mutableState, StringsKt.take(it, 200));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$17$lambda$7$lambda$6(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            CallInstructionsScreenKt.InstructionEditor$lambda$31(mutableState, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$17$lambda$12$lambda$9$lambda$8(MutableState mutableState) {
            CallInstructionsScreenKt.InstructionEditor$lambda$34(mutableState, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$17$lambda$12$lambda$11$lambda$10(MutableState mutableState) {
            CallInstructionsScreenKt.InstructionEditor$lambda$34(mutableState, Long.valueOf(LocalDate.now().plusDays(1L).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$17$lambda$14$lambda$13(MutableState mutableState) {
            CallInstructionsScreenKt.InstructionEditor$lambda$34(mutableState, Long.valueOf(System.currentTimeMillis() + 7200000));
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-25923649, i, -1, "com.wangzan101.mika.calls.ui.InstructionEditor.<anonymous> (CallInstructionsScreen.kt:118)");
            }
            composer.startReplaceGroup(1849434622);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new FocusRequester();
                composer.updateRememberedValue(objRememberedValue);
            }
            FocusRequester focusRequester = (FocusRequester) objRememberedValue;
            composer.endReplaceGroup();
            ProvidableCompositionLocal<WindowInfo> localWindowInfo = CompositionLocalsKt.getLocalWindowInfo();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localWindowInfo);
            ComposerKt.sourceInformationMarkerEnd(composer);
            WindowInfo windowInfo = (WindowInfo) objConsume;
            ProvidableCompositionLocal<SoftwareKeyboardController> localSoftwareKeyboardController = CompositionLocalsKt.getLocalSoftwareKeyboardController();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = composer.consume(localSoftwareKeyboardController);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) objConsume2;
            CallInstruction callInstruction = this.$row;
            composer.startReplaceGroup(-1746271574);
            boolean zChanged = composer.changed(windowInfo) | composer.changed(softwareKeyboardController);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = (Function2) new CallInstructionsScreenKt$InstructionEditor$4$1$1(focusRequester, softwareKeyboardController, windowInfo, null);
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            EffectsKt.LaunchedEffect(callInstruction, windowInfo, (Function2) objRememberedValue2, composer, 0);
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8));
            final MutableState<String> mutableState = this.$title$delegate;
            final MutableState<String> mutableState2 = this.$situation$delegate;
            final MutableState<String> mutableState3 = this.$response$delegate;
            final MutableState<Long> mutableState4 = this.$expiry$delegate;
            String str = this.$saveError;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierVerticalScroll$default);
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
            String strInstructionEditor$lambda$24 = CallInstructionsScreenKt.InstructionEditor$lambda$24(mutableState);
            Modifier modifierTestTag = TestTagKt.testTag(FocusRequesterModifierKt.focusRequester(Modifier.INSTANCE, focusRequester), "call-instruction-title-input");
            composer.startReplaceGroup(5004770);
            boolean zChanged2 = composer.changed(mutableState);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$InstructionEditor$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallInstructionsScreenKt.AnonymousClass4.invoke$lambda$17$lambda$3$lambda$2(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strInstructionEditor$lambda$24, (Function1<? super String, Unit>) objRememberedValue3, modifierTestTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$CallInstructionsScreenKt.INSTANCE.getLambda$1292520383$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1572864, 12582912, 917432);
            String strInstructionEditor$lambda$27 = CallInstructionsScreenKt.InstructionEditor$lambda$27(mutableState2);
            composer.startReplaceGroup(5004770);
            boolean zChanged3 = composer.changed(mutableState2);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$InstructionEditor$4$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallInstructionsScreenKt.AnonymousClass4.invoke$lambda$17$lambda$5$lambda$4(mutableState2, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strInstructionEditor$lambda$27, (Function1<? super String, Unit>) objRememberedValue4, (Modifier) null, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$CallInstructionsScreenKt.INSTANCE.getLambda$1124660968$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 3, 0, composer, 1572864, 100663296, 786364);
            String strInstructionEditor$lambda$30 = CallInstructionsScreenKt.InstructionEditor$lambda$30(mutableState3);
            boolean z = CallInstructionsScreenKt.InstructionEditor$lambda$30(mutableState3).length() > 800;
            composer.startReplaceGroup(5004770);
            boolean zChanged4 = composer.changed(mutableState3);
            Object objRememberedValue5 = composer.rememberedValue();
            if (zChanged4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$InstructionEditor$4$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallInstructionsScreenKt.AnonymousClass4.invoke$lambda$17$lambda$7$lambda$6(mutableState3, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue5);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strInstructionEditor$lambda$30, (Function1<? super String, Unit>) objRememberedValue5, (Modifier) null, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$CallInstructionsScreenKt.INSTANCE.m6970getLambda$532447289$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(963068314, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$InstructionEditor$4$2$4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i2) {
                    if ((i2 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(963068314, i2, -1, "com.wangzan101.mika.calls.ui.InstructionEditor.<anonymous>.<anonymous>.<anonymous> (CallInstructionsScreen.kt:133)");
                    }
                    TextKt.m2375Text4IGK_g(CallInstructionsScreenKt.InstructionEditor$lambda$30(mutableState3).length() + " / 800", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), z, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 7, 3, composer, 1572864, 905970048, 249788);
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.call_instructions_expiry, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelLarge(), composer, 0, 0, 65534);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            boolean z2 = CallInstructionsScreenKt.InstructionEditor$lambda$33(mutableState4) == null;
            composer.startReplaceGroup(5004770);
            boolean zChanged5 = composer.changed(mutableState4);
            Object objRememberedValue6 = composer.rememberedValue();
            if (zChanged5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$InstructionEditor$4$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallInstructionsScreenKt.AnonymousClass4.invoke$lambda$17$lambda$12$lambda$9$lambda$8(mutableState4);
                    }
                };
                composer.updateRememberedValue(objRememberedValue6);
            }
            composer.endReplaceGroup();
            ChipKt.FilterChip(z2, (Function0) objRememberedValue6, ComposableSingletons$CallInstructionsScreenKt.INSTANCE.m6967getLambda$1215357294$app_release(), null, false, null, null, null, null, null, null, null, composer, 384, 0, 4088);
            Long lInstructionEditor$lambda$33 = CallInstructionsScreenKt.InstructionEditor$lambda$33(mutableState4);
            boolean z3 = lInstructionEditor$lambda$33 != null && lInstructionEditor$lambda$33.longValue() == LocalDate.now().plusDays(1L).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
            composer.startReplaceGroup(5004770);
            boolean zChanged6 = composer.changed(mutableState4);
            Object objRememberedValue7 = composer.rememberedValue();
            if (zChanged6 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$InstructionEditor$4$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallInstructionsScreenKt.AnonymousClass4.invoke$lambda$17$lambda$12$lambda$11$lambda$10(mutableState4);
                    }
                };
                composer.updateRememberedValue(objRememberedValue7);
            }
            composer.endReplaceGroup();
            ChipKt.FilterChip(z3, (Function0) objRememberedValue7, ComposableSingletons$CallInstructionsScreenKt.INSTANCE.m6969getLambda$2137147333$app_release(), null, false, null, null, null, null, null, null, null, composer, 384, 0, 4088);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.startReplaceGroup(5004770);
            boolean zChanged7 = composer.changed(mutableState4);
            Object objRememberedValue8 = composer.rememberedValue();
            if (zChanged7 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$InstructionEditor$4$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallInstructionsScreenKt.AnonymousClass4.invoke$lambda$17$lambda$14$lambda$13(mutableState4);
                    }
                };
                composer.updateRememberedValue(objRememberedValue8);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue8, null, false, null, null, null, null, null, null, ComposableSingletons$CallInstructionsScreenKt.INSTANCE.m6964getLambda$1094874260$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            Long lInstructionEditor$lambda$34 = CallInstructionsScreenKt.InstructionEditor$lambda$33(mutableState4);
            composer.startReplaceGroup(646656200);
            if (lInstructionEditor$lambda$34 != null) {
                String str2 = DateFormat.getDateTimeInstance().format(new Date(lInstructionEditor$lambda$34.longValue()));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                TextKt.m2375Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65534);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(646660769);
            if (CallInstructionsScreenKt.InstructionEditor$lambda$30(mutableState3).length() > 800) {
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.call_instructions_review_limit, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(646664450);
            if (str != null) {
                TextKt.m2375Text4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
                Unit unit3 = Unit.INSTANCE;
                Unit unit4 = Unit.INSTANCE;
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

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallInstructionsScreenKt$InstructionEditor$1, reason: invalid class name */
    /* JADX INFO: compiled from: CallInstructionsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Long> $expiry$delegate;
        final /* synthetic */ Function1<CallInstruction, Unit> $onSave;
        final /* synthetic */ MutableState<String> $response$delegate;
        final /* synthetic */ CallInstruction $row;
        final /* synthetic */ MutableState<String> $situation$delegate;
        final /* synthetic */ MutableState<String> $title$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Function1<? super CallInstruction, Unit> function1, CallInstruction callInstruction, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Long> mutableState4) {
            this.$onSave = function1;
            this.$row = callInstruction;
            this.$title$delegate = mutableState;
            this.$situation$delegate = mutableState2;
            this.$response$delegate = mutableState3;
            this.$expiry$delegate = mutableState4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, CallInstruction callInstruction, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4) {
            function1.invoke(CallInstruction.copy$default(callInstruction, null, CallInstructionsScreenKt.InstructionEditor$lambda$24(mutableState), CallInstructionsScreenKt.InstructionEditor$lambda$27(mutableState2), CallInstructionsScreenKt.InstructionEditor$lambda$30(mutableState3), false, CallInstructionsScreenKt.InstructionEditor$lambda$33(mutableState4), 17, null));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v9 ??, still in use, count: 1, list:
              (r1v9 ?? I:java.lang.Object) from 0x0073: INVOKE (r15v0 ?? I:androidx.compose.runtime.Composer), (r1v9 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:159)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
            */
        public final void invoke(
        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v9 ??, still in use, count: 1, list:
              (r1v9 ?? I:java.lang.Object) from 0x0073: INVOKE (r15v0 ?? I:androidx.compose.runtime.Composer), (r1v9 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:159)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            */
        /*  JADX ERROR: Method generation error
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r15v0 ??
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
            	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<CallInstruction> CallInstructionsScreen$lambda$0(State<? extends List<CallInstruction>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String CallInstructionsScreen$lambda$1(State<String> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallInstructionsScreen$lambda$4(MutableState<CallInstruction> mutableState, CallInstruction callInstruction) {
        mutableState.setValue(callInstruction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallInstructionsScreen$lambda$7(MutableState<CallInstruction> mutableState, CallInstruction callInstruction) {
        mutableState.setValue(callInstruction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InstructionEditor$lambda$25(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InstructionEditor$lambda$28(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InstructionEditor$lambda$31(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InstructionEditor$lambda$34(MutableState<Long> mutableState, Long l) {
        mutableState.setValue(l);
    }
}
