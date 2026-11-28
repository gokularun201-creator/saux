package com.wangzan101.mika.calls.ui;

import android.content.res.Configuration;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.SwitchKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.LiveRegionMode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.core.location.LocationRequestCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.calls.CallActionResult;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: CallDtmfKeypad.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u001aW\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052(\u0010\u0006\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0001¢\u0006\u0002\u0010\r¨\u0006\u000e²\u0006\n\u0010\u000f\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\fX\u008a\u008e\u0002²\u0006\f\u0010\u0012\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002²\u0006,\u0010\u0013\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007X\u008a\u0084\u0002"}, d2 = {"CallDtmfKeypadDialog", "", "callId", "", "onDismiss", "Lkotlin/Function0;", "onSend", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/calls/CallActionResult;", "", "externallyBusy", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;ZLandroidx/compose/runtime/Composer;II)V", "app_release", "batch", "input", "sending", "feedback", "sendCallback"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallDtmfKeypadKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallDtmfKeypadDialog$lambda$14(String str, Function0 function0, Function3 function3, boolean z, int i, int i2, Composer composer, int i3) {
        CallDtmfKeypadDialog(str, function0, function3, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    /* JADX WARN: Code duplicated, block: B:53:0x009c  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:65:0x011d  */
    /* JADX WARN: Code duplicated, block: B:68:0x013b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0153 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:74:0x0158  */
    /* JADX WARN: Code duplicated, block: B:77:0x0168  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    public static final void CallDtmfKeypadDialog(final String callId, final Function0<Unit> onDismiss, final Function3<? super String, ? super String, ? super Continuation<? super CallActionResult>, ? extends Object> onSend, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        final boolean z2;
        int i4;
        boolean z3;
        Object objRememberedValue;
        Object objRememberedValue2;
        Object objRememberedValue3;
        Object objRememberedValue4;
        final MutableState mutableState;
        boolean z4;
        Object objRememberedValue5;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onSend, "onSend");
        Composer composerStartRestartGroup = composer.startRestartGroup(1050392047);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(callId) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onDismiss) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onSend) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
            }
            i4 = i3;
            if ((i4 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                if (i5 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1050392047, i4, -1, "com.wangzan101.mika.calls.ui.CallDtmfKeypadDialog (CallDtmfKeypad.kt:40)");
                }
                final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                    objRememberedValue = compositionScopedCoroutineScopeCanceller;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final MutableState mutableState2 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                final MutableState mutableState3 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                if (!CallDtmfKeypadDialog$lambda$7(mutableState) || z3) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                final MutableState mutableState4 = (MutableState) objRememberedValue5;
                composerStartRestartGroup.endReplaceGroup();
                final State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(onSend, composerStartRestartGroup, (i4 >> 6) & 14);
                final String strStringResource = StringResources_androidKt.stringResource(R.string.calls_dtmf_failed, composerStartRestartGroup, 0);
                final String strStringResource2 = StringResources_androidKt.stringResource(R.string.calls_dtmf_sent, composerStartRestartGroup, 0);
                final String strStringResource3 = StringResources_androidKt.stringResource(R.string.calls_dtmf_invalid, composerStartRestartGroup, 0);
                final String strStringResource4 = StringResources_androidKt.stringResource(R.string.calls_dtmf_batch, composerStartRestartGroup, 0);
                final boolean z5 = z4;
                Function2<Composer, Integer, Unit> function2 = new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt.CallDtmfKeypadDialog.1

                    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: CallDtmfKeypad.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class C01441 implements Function2<Composer, Integer, Unit> {
                        final /* synthetic */ MutableState<Boolean> $batch$delegate;
                        final /* synthetic */ String $batchLabel;
                        final /* synthetic */ boolean $blocked;
                        final /* synthetic */ String $callId;
                        final /* synthetic */ MikaColors $colors;
                        final /* synthetic */ String $failed;
                        final /* synthetic */ MutableState<CallActionResult> $feedback$delegate;
                        final /* synthetic */ MutableState<String> $input$delegate;
                        final /* synthetic */ String $invalid;
                        final /* synthetic */ Function0<Unit> $onDismiss;
                        final /* synthetic */ CoroutineScope $scope;
                        final /* synthetic */ State<Function3<String, String, Continuation<? super CallActionResult>, Object>> $sendCallback$delegate;
                        final /* synthetic */ MutableState<Boolean> $sending$delegate;
                        final /* synthetic */ String $sent;

                        /* JADX WARN: Multi-variable type inference failed */
                        C01441(boolean z, MikaColors mikaColors, Function0<Unit> function0, MutableState<CallActionResult> mutableState, String str, String str2, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, CoroutineScope coroutineScope, State<? extends Function3<? super String, ? super String, ? super Continuation<? super CallActionResult>, ? extends Object>> state, String str3, String str4, String str5, MutableState<Boolean> mutableState4) {
                            this.$blocked = z;
                            this.$colors = mikaColors;
                            this.$onDismiss = function0;
                            this.$feedback$delegate = mutableState;
                            this.$invalid = str;
                            this.$batchLabel = str2;
                            this.$batch$delegate = mutableState2;
                            this.$input$delegate = mutableState3;
                            this.$scope = coroutineScope;
                            this.$sendCallback$delegate = state;
                            this.$callId = str3;
                            this.$sent = str4;
                            this.$failed = str5;
                            this.$sending$delegate = mutableState4;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$20$lambda$2$lambda$1(SemanticsPropertyReceiver semantics) {
                            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                            SemanticsPropertiesKt.m5615setLiveRegionhR3wRGc(semantics, LiveRegionMode.INSTANCE.m5589getPolite0phEisY());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$20$lambda$19$lambda$7$lambda$6$lambda$5(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, boolean z) {
                            CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$2(mutableState, z);
                            CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$5(mutableState2, "");
                            CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$11(mutableState3, null);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$20$lambda$19$lambda$7$lambda$4$lambda$3(String str, SemanticsPropertyReceiver semantics) {
                            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                            SemanticsPropertiesKt.setContentDescription(semantics, str);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$20$lambda$19$lambda$10$lambda$9(String str, MutableState mutableState, MutableState mutableState2, String value) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            if (value.length() > 32) {
                                CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$11(mutableState2, new CallActionResult(false, str));
                                break;
                            }
                            String str2 = value;
                            int i = 0;
                            while (true) {
                                if (i >= str2.length()) {
                                    CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$5(mutableState, value);
                                    CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$11(mutableState2, null);
                                    break;
                                }
                                if (!StringsKt.contains$default((CharSequence) "0123456789*#", str2.charAt(i), false, 2, (Object) null)) {
                                    CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$11(mutableState2, new CallActionResult(false, str));
                                    break;
                                }
                                i++;
                            }
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$20$lambda$19$lambda$13$lambda$12$lambda$11(char c, String str, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, boolean z, CoroutineScope coroutineScope, MutableState mutableState4, String str2, String str3, String str4, State state) {
                            if (CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$1(mutableState)) {
                                if (CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$4(mutableState2).length() < 32) {
                                    CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$5(mutableState2, CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$4(mutableState2) + c);
                                    CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$11(mutableState3, null);
                                } else {
                                    CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$11(mutableState3, new CallActionResult(false, str));
                                }
                            } else {
                                CallDtmfKeypadKt.CallDtmfKeypadDialog$send(z, str, coroutineScope, mutableState3, mutableState4, str2, str3, str4, state, mutableState, mutableState2, String.valueOf(c));
                            }
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$20$lambda$19$lambda$18$lambda$15$lambda$14(MutableState mutableState, MutableState mutableState2) {
                            CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$5(mutableState, StringsKt.dropLast(CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$4(mutableState), 1));
                            CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$11(mutableState2, null);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16(MutableState mutableState, boolean z, String str, CoroutineScope coroutineScope, MutableState mutableState2, MutableState mutableState3, String str2, String str3, String str4, State state, MutableState mutableState4) {
                            CallDtmfKeypadKt.CallDtmfKeypadDialog$send(z, str, coroutineScope, mutableState2, mutableState3, str2, str3, str4, state, mutableState4, mutableState, CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$4(mutableState));
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public final void invoke(Composer composer, int i) {
                            boolean z;
                            String strStringResource;
                            final MutableState<Boolean> mutableState;
                            final MutableState<CallActionResult> mutableState2;
                            final MutableState<String> mutableState3;
                            String str;
                            MutableState<CallActionResult> mutableState4;
                            boolean z2;
                            final MutableState<CallActionResult> mutableState5;
                            final MutableState<String> mutableState6;
                            final String str2;
                            final MutableState<String> mutableState7;
                            final MutableState<CallActionResult> mutableState8;
                            if ((i & 3) == 2 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1800399009, i, -1, "com.wangzan101.mika.calls.ui.CallDtmfKeypadDialog.<anonymous>.<anonymous> (CallDtmfKeypad.kt:80)");
                            }
                            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
                            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            Object objConsume = composer.consume(localConfiguration);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m683padding3ABfNKs(SizeKt.m716heightInVpY3zN4$default(modifierFillMaxWidth$default, 0.0f, Dp.m6302constructorimpl(RangesKt.coerceAtLeast(((Configuration) objConsume).screenHeightDp - 48, 160)), 1, null), Dp.m6302constructorimpl(16)), "call-dtmf-dialog");
                            float f = 8;
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                            boolean z3 = this.$blocked;
                            MikaColors mikaColors = this.$colors;
                            Function0<Unit> function0 = this.$onDismiss;
                            MutableState<CallActionResult> mutableState9 = this.$feedback$delegate;
                            final String str3 = this.$invalid;
                            final String str4 = this.$batchLabel;
                            MutableState<Boolean> mutableState10 = this.$batch$delegate;
                            MutableState<String> mutableState11 = this.$input$delegate;
                            CoroutineScope coroutineScope = this.$scope;
                            State<Function3<String, String, Continuation<? super CallActionResult>, Object>> state = this.$sendCallback$delegate;
                            String str5 = this.$callId;
                            String str6 = this.$sent;
                            String str7 = this.$failed;
                            final MutableState<Boolean> mutableState12 = this.$sending$delegate;
                            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
                            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierTestTag);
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
                            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
                            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default2);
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
                            CoroutineScope coroutineScope2 = coroutineScope;
                            State<Function3<String, String, Continuation<? super CallActionResult>, Object>> state2 = state;
                            String str8 = str5;
                            String str9 = str6;
                            String str10 = str7;
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_dtmf_title, composer, 0), RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getTitle(), composer, 0, 1572864, 65532);
                            float f2 = 48;
                            ButtonKt.TextButton(function0, TestTagKt.testTag(SizeKt.m716heightInVpY3zN4$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f2), 0.0f, 2, null), "call-dtmf-close"), false, null, null, null, null, null, null, ComposableSingletons$CallDtmfKeypadKt.INSTANCE.getLambda$187822954$app_release(), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            composer.startReplaceGroup(-818647183);
                            if (z3 || CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$10(mutableState9) != null) {
                                composer.startReplaceGroup(-818644668);
                                if (z3) {
                                    z = false;
                                    strStringResource = StringResources_androidKt.stringResource(R.string.calls_dtmf_sending, composer, 0);
                                } else {
                                    z = false;
                                    CallActionResult callActionResultCallDtmfKeypadDialog$lambda$10 = CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$10(mutableState9);
                                    String message = callActionResultCallDtmfKeypadDialog$lambda$10 != null ? callActionResultCallDtmfKeypadDialog$lambda$10.getMessage() : null;
                                    strStringResource = message == null ? "" : message;
                                }
                                composer.endReplaceGroup();
                                TextStyle caption = MikaType.INSTANCE.getCaption();
                                composer.startReplaceGroup(-818639146);
                                CallActionResult callActionResultCallDtmfKeypadDialog$lambda$11 = CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$10(mutableState9);
                                long ink2 = (callActionResultCallDtmfKeypadDialog$lambda$11 == null || callActionResultCallDtmfKeypadDialog$lambda$11.getOk()) ? mikaColors.getInk2() : MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getError();
                                composer.endReplaceGroup();
                                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                composer.startReplaceGroup(1849434622);
                                Object objRememberedValue = composer.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CallDtmfKeypadKt.AnonymousClass1.C01441.invoke$lambda$20$lambda$2$lambda$1((SemanticsPropertyReceiver) obj);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                TextKt.m2375Text4IGK_g(strStringResource, TestTagKt.testTag(SemanticsModifierKt.semantics$default(modifierFillMaxWidth$default3, z, (Function1) objRememberedValue, 1, null), "call-dtmf-status"), ink2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption, composer, 0, 1572864, 65528);
                            }
                            composer.endReplaceGroup();
                            Modifier modifierTestTag2 = TestTagKt.testTag(ScrollKt.verticalScroll$default(columnScopeInstance.weight(Modifier.INSTANCE, 1.0f, false), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null), "call-dtmf-body");
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer, 6);
                            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierTestTag2);
                            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer.startReusableNode();
                            if (composer.getInserting()) {
                                composer.createNode(constructor3);
                            } else {
                                composer.useNode();
                            }
                            Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer);
                            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                            Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer, 48);
                            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default4);
                            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer.startReusableNode();
                            if (composer.getInserting()) {
                                composer.createNode(constructor4);
                            } else {
                                composer.useNode();
                            }
                            Composer composerM3335constructorimpl4 = Updater.m3335constructorimpl(composer);
                            Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                                composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                                composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            String str11 = "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo";
                            String str12 = "C101@5126L9:Row.kt#2w3rfo";
                            String str13 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                            String str14 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_dtmf_batch, composer, 0), RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer, 0, 1572864, 65532);
                            boolean zCallDtmfKeypadDialog$lambda$1 = CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$1(mutableState10);
                            boolean z4 = !z3;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            composer.startReplaceGroup(5004770);
                            boolean zChanged = composer.changed(str4);
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CallDtmfKeypadKt.AnonymousClass1.C01441.invoke$lambda$20$lambda$19$lambda$7$lambda$4$lambda$3(str4, (SemanticsPropertyReceiver) obj);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            composer.endReplaceGroup();
                            Modifier modifierTestTag3 = TestTagKt.testTag(SemanticsModifierKt.semantics$default(companion, false, (Function1) objRememberedValue2, 1, null), "call-dtmf-batch");
                            composer.startReplaceGroup(-1746271574);
                            Object objRememberedValue3 = composer.rememberedValue();
                            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                mutableState = mutableState10;
                                mutableState2 = mutableState9;
                                mutableState3 = mutableState11;
                                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CallDtmfKeypadKt.AnonymousClass1.C01441.invoke$lambda$20$lambda$19$lambda$7$lambda$6$lambda$5(mutableState, mutableState3, mutableState2, ((Boolean) obj).booleanValue());
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue3);
                            } else {
                                mutableState = mutableState10;
                                mutableState2 = mutableState9;
                                mutableState3 = mutableState11;
                            }
                            composer.endReplaceGroup();
                            MutableState<String> mutableState13 = mutableState3;
                            final MutableState<Boolean> mutableState14 = mutableState;
                            MutableState<CallActionResult> mutableState15 = mutableState2;
                            SwitchKt.Switch(zCallDtmfKeypadDialog$lambda$1, (Function1) objRememberedValue3, modifierTestTag3, null, z4, null, null, composer, 48, LocationRequestCompat.QUALITY_LOW_POWER);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$1(mutableState14) ? R.string.calls_dtmf_batch_hint : R.string.calls_dtmf_hint, composer, 0), (Modifier) null, mikaColors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 0, 1572864, 65530);
                            composer.startReplaceGroup(1319002183);
                            if (CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$1(mutableState14)) {
                                String strCallDtmfKeypadDialog$lambda$4 = CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$4(mutableState13);
                                boolean z5 = !z3;
                                KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m6025getPhonePjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                                Modifier modifierTestTag4 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "call-dtmf-input");
                                composer.startReplaceGroup(-1746271574);
                                boolean zChanged2 = composer.changed(str3);
                                Object objRememberedValue4 = composer.rememberedValue();
                                if (zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                    mutableState7 = mutableState13;
                                    mutableState8 = mutableState15;
                                    objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1$$ExternalSyntheticLambda3
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CallDtmfKeypadKt.AnonymousClass1.C01441.invoke$lambda$20$lambda$19$lambda$10$lambda$9(str3, mutableState7, mutableState8, (String) obj);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue4);
                                } else {
                                    mutableState7 = mutableState13;
                                    mutableState8 = mutableState15;
                                }
                                composer.endReplaceGroup();
                                mutableState13 = mutableState7;
                                mutableState4 = mutableState8;
                                str = str3;
                                z2 = z3;
                                TextFieldsKt.MikaTextField(strCallDtmfKeypadDialog$lambda$4, (Function1<? super String, Unit>) objRememberedValue4, modifierTestTag4, z5, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$CallDtmfKeypadKt.INSTANCE.getLambda$769833136$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, true, 0, 0, composer, 1573248, 12779520, 884656);
                            } else {
                                str = str3;
                                mutableState4 = mutableState15;
                                z2 = z3;
                            }
                            composer.endReplaceGroup();
                            composer.startReplaceGroup(1319031464);
                            int i2 = 4;
                            int i3 = 0;
                            int i4 = 1;
                            int i5 = 2;
                            for (String str15 : CollectionsKt.listOf((Object[]) new String[]{"123", "456", "789", "*0#"})) {
                                Object obj = null;
                                float f3 = 0.0f;
                                Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i4, null);
                                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_6 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                                String str16 = str11;
                                ComposerKt.sourceInformationMarkerStart(composer, 693286680, str16);
                                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_6, Alignment.INSTANCE.getTop(), composer, 6);
                                String str17 = str14;
                                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, str17);
                                int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer, i3);
                                CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default5);
                                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                                String str18 = str13;
                                ComposerKt.sourceInformationMarkerStart(composer, -692256719, str18);
                                if (!(composer.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer.startReusableNode();
                                if (composer.getInserting()) {
                                    composer.createNode(constructor5);
                                } else {
                                    composer.useNode();
                                }
                                Composer composerM3335constructorimpl5 = Updater.m3335constructorimpl(composer);
                                Updater.m3342setimpl(composerM3335constructorimpl5, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3342setimpl(composerM3335constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3335constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                                    composerM3335constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                                    composerM3335constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                                }
                                Updater.m3342setimpl(composerM3335constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                                String str19 = str12;
                                ComposerKt.sourceInformationMarkerStart(composer, -407840262, str19);
                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                composer.startReplaceGroup(-428608327);
                                int length = str15.length();
                                int i6 = i3;
                                while (i6 < length) {
                                    final char cCharAt = str15.charAt(i6);
                                    final boolean z6 = z2;
                                    boolean z7 = !z6;
                                    RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
                                    PaddingValues paddingValuesM677PaddingValuesYgX7TsA = PaddingKt.m677PaddingValuesYgX7TsA(Dp.m6302constructorimpl(i3), Dp.m6302constructorimpl(i2));
                                    Modifier modifierTestTag5 = TestTagKt.testTag(SizeKt.m716heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6302constructorimpl(56), f3, i5, obj), "call-dtmf-key-" + cCharAt);
                                    composer.startReplaceGroup(-1224400529);
                                    String str20 = str;
                                    final CoroutineScope coroutineScope3 = coroutineScope2;
                                    String str21 = str18;
                                    final State<Function3<String, String, Continuation<? super CallActionResult>, Object>> state3 = state2;
                                    String str22 = str19;
                                    final String str23 = str8;
                                    final String str24 = str9;
                                    final String str25 = str10;
                                    boolean zChanged3 = composer.changed(cCharAt) | composer.changed(str20) | composer.changed(z6) | composer.changedInstance(coroutineScope3) | composer.changed(state3) | composer.changed(str23) | composer.changed(str24) | composer.changed(str25);
                                    int i7 = i6;
                                    Object objRememberedValue5 = composer.rememberedValue();
                                    if (zChanged3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                        str2 = str20;
                                        final MutableState<String> mutableState16 = mutableState13;
                                        final MutableState<CallActionResult> mutableState17 = mutableState4;
                                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1$$ExternalSyntheticLambda4
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return CallDtmfKeypadKt.AnonymousClass1.C01441.invoke$lambda$20$lambda$19$lambda$13$lambda$12$lambda$11(cCharAt, str2, mutableState14, mutableState16, mutableState17, z6, coroutineScope3, mutableState12, str23, str24, str25, state3);
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue5);
                                    } else {
                                        str2 = str20;
                                    }
                                    composer.endReplaceGroup();
                                    ButtonKt.FilledTonalButton((Function0) objRememberedValue5, modifierTestTag5, z7, circleShape, null, null, null, paddingValuesM677PaddingValuesYgX7TsA, null, ComposableLambdaKt.rememberComposableLambda(-781643525, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1$1$3$3$2
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                            invoke(rowScope, composer2, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope FilledTonalButton, Composer composer2, int i8) {
                                            Intrinsics.checkNotNullParameter(FilledTonalButton, "$this$FilledTonalButton");
                                            if ((i8 & 17) == 16 && composer2.getSkipping()) {
                                                composer2.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-781643525, i8, -1, "com.wangzan101.mika.calls.ui.CallDtmfKeypadDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallDtmfKeypad.kt:149)");
                                            }
                                            TextKt.m2375Text4IGK_g(String.valueOf(cCharAt), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6184boximpl(TextAlign.INSTANCE.m6191getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getLargeTitle(), composer2, 0, 1572864, 65022);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer, 54), composer, 817889280, 368);
                                    i6 = i7 + 1;
                                    i3 = 0;
                                    z2 = z6;
                                    str15 = str15;
                                    length = length;
                                    str = str2;
                                    str17 = str17;
                                    str8 = str23;
                                    str19 = str22;
                                    state2 = state3;
                                    str18 = str21;
                                    str10 = str25;
                                    str9 = str24;
                                    coroutineScope2 = coroutineScope3;
                                    obj = null;
                                    f3 = 0.0f;
                                    i5 = 2;
                                    i2 = 4;
                                }
                                composer.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                str14 = str17;
                                str12 = str19;
                                str11 = str16;
                                str13 = str18;
                                i5 = 2;
                                i4 = 1;
                                i2 = 4;
                            }
                            int i8 = i3;
                            final CoroutineScope coroutineScope4 = coroutineScope2;
                            final State<Function3<String, String, Continuation<? super CallActionResult>, Object>> state4 = state2;
                            final String str26 = str8;
                            final String str27 = str9;
                            final String str28 = str10;
                            String str29 = str11;
                            String str30 = str12;
                            String str31 = str13;
                            String str32 = str14;
                            final String str33 = str;
                            final boolean z8 = z2;
                            composer.endReplaceGroup();
                            composer.startReplaceGroup(1319072315);
                            if (CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$1(mutableState14)) {
                                Modifier modifierFillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_7 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                                ComposerKt.sourceInformationMarkerStart(composer, 693286680, str29);
                                MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_7, Alignment.INSTANCE.getTop(), composer, 6);
                                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, str32);
                                int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer, i8);
                                CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default6);
                                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(composer, -692256719, str31);
                                if (!(composer.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer.startReusableNode();
                                if (composer.getInserting()) {
                                    composer.createNode(constructor6);
                                } else {
                                    composer.useNode();
                                }
                                Composer composerM3335constructorimpl6 = Updater.m3335constructorimpl(composer);
                                Updater.m3342setimpl(composerM3335constructorimpl6, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3342setimpl(composerM3335constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3335constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                                    composerM3335constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                                    composerM3335constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                                }
                                Updater.m3342setimpl(composerM3335constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer, -407840262, str30);
                                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                                int i9 = (z8 || CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$4(mutableState13).length() <= 0) ? i8 : 1;
                                Modifier modifierTestTag6 = TestTagKt.testTag(SizeKt.m716heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6302constructorimpl(f2), 0.0f, 2, null), "call-dtmf-delete");
                                composer.startReplaceGroup(-1633490746);
                                Object objRememberedValue6 = composer.rememberedValue();
                                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                    mutableState5 = mutableState4;
                                    mutableState6 = mutableState13;
                                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1$$ExternalSyntheticLambda5
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return CallDtmfKeypadKt.AnonymousClass1.C01441.invoke$lambda$20$lambda$19$lambda$18$lambda$15$lambda$14(mutableState6, mutableState5);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue6);
                                } else {
                                    mutableState5 = mutableState4;
                                    mutableState6 = mutableState13;
                                }
                                composer.endReplaceGroup();
                                final MutableState<String> mutableState18 = mutableState6;
                                final MutableState<CallActionResult> mutableState19 = mutableState5;
                                ButtonKt.OutlinedButton((Function0) objRememberedValue6, modifierTestTag6, i9, null, null, null, null, null, null, ComposableSingletons$CallDtmfKeypadKt.INSTANCE.m6956getLambda$1872813555$app_release(), composer, 805306374, TarConstants.SPARSELEN_GNU_SPARSE);
                                boolean z9 = !z8 && CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$4(mutableState18).length() > 0;
                                Modifier modifierTestTag7 = TestTagKt.testTag(SizeKt.m716heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6302constructorimpl(f2), 0.0f, 2, null), "call-dtmf-send");
                                composer.startReplaceGroup(-1224400529);
                                boolean zChanged4 = composer.changed(z8) | composer.changed(str33) | composer.changedInstance(coroutineScope4) | composer.changed(state4) | composer.changed(str26) | composer.changed(str27) | composer.changed(str28);
                                Object objRememberedValue7 = composer.rememberedValue();
                                if (zChanged4 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1$$ExternalSyntheticLambda6
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return CallDtmfKeypadKt.AnonymousClass1.C01441.invoke$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16(mutableState18, z8, str33, coroutineScope4, mutableState19, mutableState12, str26, str27, str28, state4, mutableState14);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue7);
                                }
                                composer.endReplaceGroup();
                                ButtonKt.Button((Function0) objRememberedValue7, modifierTestTag7, z9, null, null, null, null, null, null, ComposableSingletons$CallDtmfKeypadKt.INSTANCE.m6955getLambda$1821189297$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, TarConstants.SPARSELEN_GNU_SPARSE);
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                ComposerKt.sourceInformationMarkerEnd(composer);
                            }
                            composer.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ComposerKt.sourceInformationMarkerEnd(composer);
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

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i6) {
                        if ((i6 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1048313146, i6, -1, "com.wangzan101.mika.calls.ui.CallDtmfKeypadDialog.<anonymous> (CallDtmfKeypad.kt:79)");
                        }
                        SurfaceKt.m2225SurfaceT9BRK9s(null, MikaShapes.INSTANCE.getCard(), colors.getSurface(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1800399009, true, new C01441(z5, colors, onDismiss, mutableState4, strStringResource3, strStringResource4, mutableState2, mutableState3, coroutineScope, stateRememberUpdatedState, callId, strStringResource2, strStringResource, mutableState), composer3, 54), composer3, 12582960, 121);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                };
                composer2 = composerStartRestartGroup;
                AndroidDialog_androidKt.Dialog(onDismiss, null, ComposableLambdaKt.rememberComposableLambda(-1048313146, true, function2, composer2, 54), composer2, ((i4 >> 3) & 14) | 384, 2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z2 = z3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$14(callId, onDismiss, onSend, z2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z2 = z;
        i4 = i3;
        if ((i4 & 1171) == 1170) {
            if (i5 != 0) {
                z3 = false;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1050392047, i4, -1, "com.wangzan101.mika.calls.ui.CallDtmfKeypadDialog (CallDtmfKeypad.kt:40)");
            }
            final MikaColors colors2 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller2);
                objRememberedValue = compositionScopedCoroutineScopeCanceller2;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CoroutineScope coroutineScope2 = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState<Boolean> mutableState5 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState<String> mutableState6 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            mutableState = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            if (CallDtmfKeypadDialog$lambda$7(mutableState)) {
                z4 = true;
            } else {
                z4 = true;
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final MutableState<CallActionResult> mutableState7 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            final State<? extends Function3<? super String, ? super String, ? super Continuation<? super CallActionResult>, ? extends Object>> stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(onSend, composerStartRestartGroup, (i4 >> 6) & 14);
            final String strStringResource5 = StringResources_androidKt.stringResource(R.string.calls_dtmf_failed, composerStartRestartGroup, 0);
            final String strStringResource6 = StringResources_androidKt.stringResource(R.string.calls_dtmf_sent, composerStartRestartGroup, 0);
            final String strStringResource7 = StringResources_androidKt.stringResource(R.string.calls_dtmf_invalid, composerStartRestartGroup, 0);
            final String strStringResource8 = StringResources_androidKt.stringResource(R.string.calls_dtmf_batch, composerStartRestartGroup, 0);
            final boolean z6 = z4;
            Function2<Composer, Integer, Unit> function3 = new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt.CallDtmfKeypadDialog.1

                /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: CallDtmfKeypad.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C01441 implements Function2<Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $batch$delegate;
                    final /* synthetic */ String $batchLabel;
                    final /* synthetic */ boolean $blocked;
                    final /* synthetic */ String $callId;
                    final /* synthetic */ MikaColors $colors;
                    final /* synthetic */ String $failed;
                    final /* synthetic */ MutableState<CallActionResult> $feedback$delegate;
                    final /* synthetic */ MutableState<String> $input$delegate;
                    final /* synthetic */ String $invalid;
                    final /* synthetic */ Function0<Unit> $onDismiss;
                    final /* synthetic */ CoroutineScope $scope;
                    final /* synthetic */ State<Function3<String, String, Continuation<? super CallActionResult>, Object>> $sendCallback$delegate;
                    final /* synthetic */ MutableState<Boolean> $sending$delegate;
                    final /* synthetic */ String $sent;

                    /* JADX WARN: Multi-variable type inference failed */
                    C01441(boolean z, MikaColors mikaColors, Function0<Unit> function0, MutableState<CallActionResult> mutableState, String str, String str2, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, CoroutineScope coroutineScope, State<? extends Function3<? super String, ? super String, ? super Continuation<? super CallActionResult>, ? extends Object>> state, String str3, String str4, String str5, MutableState<Boolean> mutableState4) {
                        this.$blocked = z;
                        this.$colors = mikaColors;
                        this.$onDismiss = function0;
                        this.$feedback$delegate = mutableState;
                        this.$invalid = str;
                        this.$batchLabel = str2;
                        this.$batch$delegate = mutableState2;
                        this.$input$delegate = mutableState3;
                        this.$scope = coroutineScope;
                        this.$sendCallback$delegate = state;
                        this.$callId = str3;
                        this.$sent = str4;
                        this.$failed = str5;
                        this.$sending$delegate = mutableState4;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$20$lambda$2$lambda$1(SemanticsPropertyReceiver semantics) {
                        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                        SemanticsPropertiesKt.m5615setLiveRegionhR3wRGc(semantics, LiveRegionMode.INSTANCE.m5589getPolite0phEisY());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$20$lambda$19$lambda$7$lambda$6$lambda$5(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, boolean z) {
                        CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$2(mutableState, z);
                        CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$5(mutableState2, "");
                        CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$11(mutableState3, null);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$20$lambda$19$lambda$7$lambda$4$lambda$3(String str, SemanticsPropertyReceiver semantics) {
                        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                        SemanticsPropertiesKt.setContentDescription(semantics, str);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$20$lambda$19$lambda$10$lambda$9(String str, MutableState mutableState, MutableState mutableState2, String value) {
                        Intrinsics.checkNotNullParameter(value, "value");
                        if (value.length() > 32) {
                            CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$11(mutableState2, new CallActionResult(false, str));
                            break;
                        }
                        String str2 = value;
                        int i = 0;
                        while (true) {
                            if (i >= str2.length()) {
                                CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$5(mutableState, value);
                                CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$11(mutableState2, null);
                                break;
                            }
                            if (!StringsKt.contains$default((CharSequence) "0123456789*#", str2.charAt(i), false, 2, (Object) null)) {
                                CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$11(mutableState2, new CallActionResult(false, str));
                                break;
                            }
                            i++;
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$20$lambda$19$lambda$13$lambda$12$lambda$11(char c, String str, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, boolean z, CoroutineScope coroutineScope, MutableState mutableState4, String str2, String str3, String str4, State state) {
                        if (CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$1(mutableState)) {
                            if (CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$4(mutableState2).length() < 32) {
                                CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$5(mutableState2, CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$4(mutableState2) + c);
                                CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$11(mutableState3, null);
                            } else {
                                CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$11(mutableState3, new CallActionResult(false, str));
                            }
                        } else {
                            CallDtmfKeypadKt.CallDtmfKeypadDialog$send(z, str, coroutineScope, mutableState3, mutableState4, str2, str3, str4, state, mutableState, mutableState2, String.valueOf(c));
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$20$lambda$19$lambda$18$lambda$15$lambda$14(MutableState mutableState, MutableState mutableState2) {
                        CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$5(mutableState, StringsKt.dropLast(CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$4(mutableState), 1));
                        CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$11(mutableState2, null);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16(MutableState mutableState, boolean z, String str, CoroutineScope coroutineScope, MutableState mutableState2, MutableState mutableState3, String str2, String str3, String str4, State state, MutableState mutableState4) {
                        CallDtmfKeypadKt.CallDtmfKeypadDialog$send(z, str, coroutineScope, mutableState2, mutableState3, str2, str3, str4, state, mutableState4, mutableState, CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$4(mutableState));
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public final void invoke(Composer composer, int i) {
                        boolean z;
                        String strStringResource;
                        final MutableState mutableState;
                        final MutableState mutableState2;
                        final MutableState mutableState3;
                        String str;
                        MutableState<CallActionResult> mutableState4;
                        boolean z2;
                        final MutableState mutableState5;
                        final MutableState mutableState6;
                        final String str2;
                        final MutableState mutableState7;
                        final MutableState mutableState8;
                        if ((i & 3) == 2 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1800399009, i, -1, "com.wangzan101.mika.calls.ui.CallDtmfKeypadDialog.<anonymous>.<anonymous> (CallDtmfKeypad.kt:80)");
                        }
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
                        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume = composer.consume(localConfiguration);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m683padding3ABfNKs(SizeKt.m716heightInVpY3zN4$default(modifierFillMaxWidth$default, 0.0f, Dp.m6302constructorimpl(RangesKt.coerceAtLeast(((Configuration) objConsume).screenHeightDp - 48, 160)), 1, null), Dp.m6302constructorimpl(16)), "call-dtmf-dialog");
                        float f = 8;
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                        boolean z3 = this.$blocked;
                        MikaColors mikaColors = this.$colors;
                        Function0<Unit> function0 = this.$onDismiss;
                        MutableState<CallActionResult> mutableState9 = this.$feedback$delegate;
                        final String str3 = this.$invalid;
                        final String str4 = this.$batchLabel;
                        MutableState<Boolean> mutableState10 = this.$batch$delegate;
                        MutableState<String> mutableState11 = this.$input$delegate;
                        CoroutineScope coroutineScope = this.$scope;
                        State<Function3<String, String, Continuation<? super CallActionResult>, Object>> state = this.$sendCallback$delegate;
                        String str5 = this.$callId;
                        String str6 = this.$sent;
                        String str7 = this.$failed;
                        final MutableState mutableState12 = this.$sending$delegate;
                        ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
                        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierTestTag);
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
                        Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
                        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default2);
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
                        CoroutineScope coroutineScope2 = coroutineScope;
                        State<Function3<String, String, Continuation<? super CallActionResult>, Object>> state2 = state;
                        String str8 = str5;
                        String str9 = str6;
                        String str10 = str7;
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_dtmf_title, composer, 0), RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getTitle(), composer, 0, 1572864, 65532);
                        float f2 = 48;
                        ButtonKt.TextButton(function0, TestTagKt.testTag(SizeKt.m716heightInVpY3zN4$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f2), 0.0f, 2, null), "call-dtmf-close"), false, null, null, null, null, null, null, ComposableSingletons$CallDtmfKeypadKt.INSTANCE.getLambda$187822954$app_release(), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        composer.startReplaceGroup(-818647183);
                        if (z3 || CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$10(mutableState9) != null) {
                            composer.startReplaceGroup(-818644668);
                            if (z3) {
                                z = false;
                                strStringResource = StringResources_androidKt.stringResource(R.string.calls_dtmf_sending, composer, 0);
                            } else {
                                z = false;
                                CallActionResult callActionResultCallDtmfKeypadDialog$lambda$10 = CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$10(mutableState9);
                                String message = callActionResultCallDtmfKeypadDialog$lambda$10 != null ? callActionResultCallDtmfKeypadDialog$lambda$10.getMessage() : null;
                                strStringResource = message == null ? "" : message;
                            }
                            composer.endReplaceGroup();
                            TextStyle caption = MikaType.INSTANCE.getCaption();
                            composer.startReplaceGroup(-818639146);
                            CallActionResult callActionResultCallDtmfKeypadDialog$lambda$11 = CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$10(mutableState9);
                            long ink2 = (callActionResultCallDtmfKeypadDialog$lambda$11 == null || callActionResultCallDtmfKeypadDialog$lambda$11.getOk()) ? mikaColors.getInk2() : MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getError();
                            composer.endReplaceGroup();
                            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            composer.startReplaceGroup(1849434622);
                            Object objRememberedValue = composer.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CallDtmfKeypadKt.AnonymousClass1.C01441.invoke$lambda$20$lambda$2$lambda$1((SemanticsPropertyReceiver) obj);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            TextKt.m2375Text4IGK_g(strStringResource, TestTagKt.testTag(SemanticsModifierKt.semantics$default(modifierFillMaxWidth$default3, z, (Function1) objRememberedValue, 1, null), "call-dtmf-status"), ink2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption, composer, 0, 1572864, 65528);
                        }
                        composer.endReplaceGroup();
                        Modifier modifierTestTag2 = TestTagKt.testTag(ScrollKt.verticalScroll$default(columnScopeInstance.weight(Modifier.INSTANCE, 1.0f, false), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null), "call-dtmf-body");
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                        ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer, 6);
                        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                        CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierTestTag2);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer.startReusableNode();
                        if (composer.getInserting()) {
                            composer.createNode(constructor3);
                        } else {
                            composer.useNode();
                        }
                        Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer);
                        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer, 48);
                        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                        CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default4);
                        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer.startReusableNode();
                        if (composer.getInserting()) {
                            composer.createNode(constructor4);
                        } else {
                            composer.useNode();
                        }
                        Composer composerM3335constructorimpl4 = Updater.m3335constructorimpl(composer);
                        Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                            composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                            composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        String str11 = "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo";
                        String str12 = "C101@5126L9:Row.kt#2w3rfo";
                        String str13 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                        String str14 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_dtmf_batch, composer, 0), RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer, 0, 1572864, 65532);
                        boolean zCallDtmfKeypadDialog$lambda$1 = CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$1(mutableState10);
                        boolean z4 = !z3;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        composer.startReplaceGroup(5004770);
                        boolean zChanged = composer.changed(str4);
                        Object objRememberedValue2 = composer.rememberedValue();
                        if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CallDtmfKeypadKt.AnonymousClass1.C01441.invoke$lambda$20$lambda$19$lambda$7$lambda$4$lambda$3(str4, (SemanticsPropertyReceiver) obj);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        composer.endReplaceGroup();
                        Modifier modifierTestTag3 = TestTagKt.testTag(SemanticsModifierKt.semantics$default(companion, false, (Function1) objRememberedValue2, 1, null), "call-dtmf-batch");
                        composer.startReplaceGroup(-1746271574);
                        Object objRememberedValue3 = composer.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            mutableState = mutableState10;
                            mutableState2 = mutableState9;
                            mutableState3 = mutableState11;
                            objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CallDtmfKeypadKt.AnonymousClass1.C01441.invoke$lambda$20$lambda$19$lambda$7$lambda$6$lambda$5(mutableState, mutableState3, mutableState2, ((Boolean) obj).booleanValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue3);
                        } else {
                            mutableState = mutableState10;
                            mutableState2 = mutableState9;
                            mutableState3 = mutableState11;
                        }
                        composer.endReplaceGroup();
                        MutableState<String> mutableState13 = mutableState3;
                        final MutableState mutableState14 = mutableState;
                        MutableState<CallActionResult> mutableState15 = mutableState2;
                        SwitchKt.Switch(zCallDtmfKeypadDialog$lambda$1, (Function1) objRememberedValue3, modifierTestTag3, null, z4, null, null, composer, 48, LocationRequestCompat.QUALITY_LOW_POWER);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$1(mutableState14) ? R.string.calls_dtmf_batch_hint : R.string.calls_dtmf_hint, composer, 0), (Modifier) null, mikaColors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 0, 1572864, 65530);
                        composer.startReplaceGroup(1319002183);
                        if (CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$1(mutableState14)) {
                            String strCallDtmfKeypadDialog$lambda$4 = CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$4(mutableState13);
                            boolean z5 = !z3;
                            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m6025getPhonePjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                            Modifier modifierTestTag4 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "call-dtmf-input");
                            composer.startReplaceGroup(-1746271574);
                            boolean zChanged2 = composer.changed(str3);
                            Object objRememberedValue4 = composer.rememberedValue();
                            if (zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                mutableState7 = mutableState13;
                                mutableState8 = mutableState15;
                                objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CallDtmfKeypadKt.AnonymousClass1.C01441.invoke$lambda$20$lambda$19$lambda$10$lambda$9(str3, mutableState7, mutableState8, (String) obj);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue4);
                            } else {
                                mutableState7 = mutableState13;
                                mutableState8 = mutableState15;
                            }
                            composer.endReplaceGroup();
                            mutableState13 = mutableState7;
                            mutableState4 = mutableState8;
                            str = str3;
                            z2 = z3;
                            TextFieldsKt.MikaTextField(strCallDtmfKeypadDialog$lambda$4, (Function1<? super String, Unit>) objRememberedValue4, modifierTestTag4, z5, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$CallDtmfKeypadKt.INSTANCE.getLambda$769833136$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, true, 0, 0, composer, 1573248, 12779520, 884656);
                        } else {
                            str = str3;
                            mutableState4 = mutableState15;
                            z2 = z3;
                        }
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(1319031464);
                        int i2 = 4;
                        int i3 = 0;
                        int i4 = 1;
                        int i5 = 2;
                        for (String str15 : CollectionsKt.listOf((Object[]) new String[]{"123", "456", "789", "*0#"})) {
                            Object obj = null;
                            float f3 = 0.0f;
                            Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i4, null);
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_6 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                            String str16 = str11;
                            ComposerKt.sourceInformationMarkerStart(composer, 693286680, str16);
                            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_6, Alignment.INSTANCE.getTop(), composer, 6);
                            String str17 = str14;
                            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, str17);
                            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer, i3);
                            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default5);
                            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                            String str18 = str13;
                            ComposerKt.sourceInformationMarkerStart(composer, -692256719, str18);
                            if (!(composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer.startReusableNode();
                            if (composer.getInserting()) {
                                composer.createNode(constructor5);
                            } else {
                                composer.useNode();
                            }
                            Composer composerM3335constructorimpl5 = Updater.m3335constructorimpl(composer);
                            Updater.m3342setimpl(composerM3335constructorimpl5, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                                composerM3335constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                                composerM3335constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                            String str19 = str12;
                            ComposerKt.sourceInformationMarkerStart(composer, -407840262, str19);
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            composer.startReplaceGroup(-428608327);
                            int length = str15.length();
                            int i6 = i3;
                            while (i6 < length) {
                                final char cCharAt = str15.charAt(i6);
                                final boolean z6 = z2;
                                boolean z7 = !z6;
                                RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
                                PaddingValues paddingValuesM677PaddingValuesYgX7TsA = PaddingKt.m677PaddingValuesYgX7TsA(Dp.m6302constructorimpl(i3), Dp.m6302constructorimpl(i2));
                                Modifier modifierTestTag5 = TestTagKt.testTag(SizeKt.m716heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6302constructorimpl(56), f3, i5, obj), "call-dtmf-key-" + cCharAt);
                                composer.startReplaceGroup(-1224400529);
                                String str20 = str;
                                final CoroutineScope coroutineScope3 = coroutineScope2;
                                String str21 = str18;
                                final State state3 = state2;
                                String str22 = str19;
                                final String str23 = str8;
                                final String str24 = str9;
                                final String str25 = str10;
                                boolean zChanged3 = composer.changed(cCharAt) | composer.changed(str20) | composer.changed(z6) | composer.changedInstance(coroutineScope3) | composer.changed(state3) | composer.changed(str23) | composer.changed(str24) | composer.changed(str25);
                                int i7 = i6;
                                Object objRememberedValue5 = composer.rememberedValue();
                                if (zChanged3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                    str2 = str20;
                                    final MutableState mutableState16 = mutableState13;
                                    final MutableState mutableState17 = mutableState4;
                                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1$$ExternalSyntheticLambda4
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return CallDtmfKeypadKt.AnonymousClass1.C01441.invoke$lambda$20$lambda$19$lambda$13$lambda$12$lambda$11(cCharAt, str2, mutableState14, mutableState16, mutableState17, z6, coroutineScope3, mutableState12, str23, str24, str25, state3);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue5);
                                } else {
                                    str2 = str20;
                                }
                                composer.endReplaceGroup();
                                ButtonKt.FilledTonalButton((Function0) objRememberedValue5, modifierTestTag5, z7, circleShape, null, null, null, paddingValuesM677PaddingValuesYgX7TsA, null, ComposableLambdaKt.rememberComposableLambda(-781643525, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1$1$3$3$2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope FilledTonalButton, Composer composer2, int i8) {
                                        Intrinsics.checkNotNullParameter(FilledTonalButton, "$this$FilledTonalButton");
                                        if ((i8 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-781643525, i8, -1, "com.wangzan101.mika.calls.ui.CallDtmfKeypadDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallDtmfKeypad.kt:149)");
                                        }
                                        TextKt.m2375Text4IGK_g(String.valueOf(cCharAt), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6184boximpl(TextAlign.INSTANCE.m6191getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getLargeTitle(), composer2, 0, 1572864, 65022);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 817889280, 368);
                                i6 = i7 + 1;
                                i3 = 0;
                                z2 = z6;
                                str15 = str15;
                                length = length;
                                str = str2;
                                str17 = str17;
                                str8 = str23;
                                str19 = str22;
                                state2 = state3;
                                str18 = str21;
                                str10 = str25;
                                str9 = str24;
                                coroutineScope2 = coroutineScope3;
                                obj = null;
                                f3 = 0.0f;
                                i5 = 2;
                                i2 = 4;
                            }
                            composer.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            str14 = str17;
                            str12 = str19;
                            str11 = str16;
                            str13 = str18;
                            i5 = 2;
                            i4 = 1;
                            i2 = 4;
                        }
                        int i8 = i3;
                        final CoroutineScope coroutineScope4 = coroutineScope2;
                        final State state4 = state2;
                        final String str26 = str8;
                        final String str27 = str9;
                        final String str28 = str10;
                        String str29 = str11;
                        String str30 = str12;
                        String str31 = str13;
                        String str32 = str14;
                        final String str33 = str;
                        final boolean z8 = z2;
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(1319072315);
                        if (CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$1(mutableState14)) {
                            Modifier modifierFillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_7 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                            ComposerKt.sourceInformationMarkerStart(composer, 693286680, str29);
                            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_7, Alignment.INSTANCE.getTop(), composer, 6);
                            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, str32);
                            int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer, i8);
                            CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default6);
                            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer, -692256719, str31);
                            if (!(composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer.startReusableNode();
                            if (composer.getInserting()) {
                                composer.createNode(constructor6);
                            } else {
                                composer.useNode();
                            }
                            Composer composerM3335constructorimpl6 = Updater.m3335constructorimpl(composer);
                            Updater.m3342setimpl(composerM3335constructorimpl6, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                                composerM3335constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                                composerM3335constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer, -407840262, str30);
                            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            int i9 = (z8 || CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$4(mutableState13).length() <= 0) ? i8 : 1;
                            Modifier modifierTestTag6 = TestTagKt.testTag(SizeKt.m716heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6302constructorimpl(f2), 0.0f, 2, null), "call-dtmf-delete");
                            composer.startReplaceGroup(-1633490746);
                            Object objRememberedValue6 = composer.rememberedValue();
                            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                mutableState5 = mutableState4;
                                mutableState6 = mutableState13;
                                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CallDtmfKeypadKt.AnonymousClass1.C01441.invoke$lambda$20$lambda$19$lambda$18$lambda$15$lambda$14(mutableState6, mutableState5);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue6);
                            } else {
                                mutableState5 = mutableState4;
                                mutableState6 = mutableState13;
                            }
                            composer.endReplaceGroup();
                            final MutableState mutableState18 = mutableState6;
                            final MutableState mutableState19 = mutableState5;
                            ButtonKt.OutlinedButton((Function0) objRememberedValue6, modifierTestTag6, i9, null, null, null, null, null, null, ComposableSingletons$CallDtmfKeypadKt.INSTANCE.m6956getLambda$1872813555$app_release(), composer, 805306374, TarConstants.SPARSELEN_GNU_SPARSE);
                            boolean z9 = !z8 && CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$4(mutableState18).length() > 0;
                            Modifier modifierTestTag7 = TestTagKt.testTag(SizeKt.m716heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6302constructorimpl(f2), 0.0f, 2, null), "call-dtmf-send");
                            composer.startReplaceGroup(-1224400529);
                            boolean zChanged4 = composer.changed(z8) | composer.changed(str33) | composer.changedInstance(coroutineScope4) | composer.changed(state4) | composer.changed(str26) | composer.changed(str27) | composer.changed(str28);
                            Object objRememberedValue7 = composer.rememberedValue();
                            if (zChanged4 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1$$ExternalSyntheticLambda6
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CallDtmfKeypadKt.AnonymousClass1.C01441.invoke$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16(mutableState18, z8, str33, coroutineScope4, mutableState19, mutableState12, str26, str27, str28, state4, mutableState14);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue7);
                            }
                            composer.endReplaceGroup();
                            ButtonKt.Button((Function0) objRememberedValue7, modifierTestTag7, z9, null, null, null, null, null, null, ComposableSingletons$CallDtmfKeypadKt.INSTANCE.m6955getLambda$1821189297$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, TarConstants.SPARSELEN_GNU_SPARSE);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                        }
                        composer.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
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

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i6) {
                    if ((i6 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1048313146, i6, -1, "com.wangzan101.mika.calls.ui.CallDtmfKeypadDialog.<anonymous> (CallDtmfKeypad.kt:79)");
                    }
                    SurfaceKt.m2225SurfaceT9BRK9s(null, MikaShapes.INSTANCE.getCard(), colors2.getSurface(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1800399009, true, new C01441(z6, colors2, onDismiss, mutableState7, strStringResource7, strStringResource8, mutableState5, mutableState6, coroutineScope2, stateRememberUpdatedState2, callId, strStringResource6, strStringResource5, mutableState), composer3, 54), composer3, 12582960, 121);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            };
            composer2 = composerStartRestartGroup;
            AndroidDialog_androidKt.Dialog(onDismiss, null, ComposableLambdaKt.rememberComposableLambda(-1048313146, true, function3, composer2, 54), composer2, ((i4 >> 3) & 14) | 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z2 = z3;
        } else {
            if (i5 != 0) {
                z3 = false;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1050392047, i4, -1, "com.wangzan101.mika.calls.ui.CallDtmfKeypadDialog (CallDtmfKeypad.kt:40)");
            }
            final MikaColors colors3 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller3);
                objRememberedValue = compositionScopedCoroutineScopeCanceller3;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CoroutineScope coroutineScope3 = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState<Boolean> mutableState8 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState<String> mutableState9 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            mutableState = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            if (CallDtmfKeypadDialog$lambda$7(mutableState)) {
                z4 = true;
            } else {
                z4 = true;
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final MutableState<CallActionResult> mutableState10 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            final State<? extends Function3<? super String, ? super String, ? super Continuation<? super CallActionResult>, ? extends Object>> stateRememberUpdatedState3 = SnapshotStateKt.rememberUpdatedState(onSend, composerStartRestartGroup, (i4 >> 6) & 14);
            final String strStringResource9 = StringResources_androidKt.stringResource(R.string.calls_dtmf_failed, composerStartRestartGroup, 0);
            final String strStringResource10 = StringResources_androidKt.stringResource(R.string.calls_dtmf_sent, composerStartRestartGroup, 0);
            final String strStringResource11 = StringResources_androidKt.stringResource(R.string.calls_dtmf_invalid, composerStartRestartGroup, 0);
            final String strStringResource12 = StringResources_androidKt.stringResource(R.string.calls_dtmf_batch, composerStartRestartGroup, 0);
            final boolean z7 = z4;
            Function2<Composer, Integer, Unit> function4 = new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt.CallDtmfKeypadDialog.1

                /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: CallDtmfKeypad.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C01441 implements Function2<Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $batch$delegate;
                    final /* synthetic */ String $batchLabel;
                    final /* synthetic */ boolean $blocked;
                    final /* synthetic */ String $callId;
                    final /* synthetic */ MikaColors $colors;
                    final /* synthetic */ String $failed;
                    final /* synthetic */ MutableState<CallActionResult> $feedback$delegate;
                    final /* synthetic */ MutableState<String> $input$delegate;
                    final /* synthetic */ String $invalid;
                    final /* synthetic */ Function0<Unit> $onDismiss;
                    final /* synthetic */ CoroutineScope $scope;
                    final /* synthetic */ State<Function3<String, String, Continuation<? super CallActionResult>, Object>> $sendCallback$delegate;
                    final /* synthetic */ MutableState<Boolean> $sending$delegate;
                    final /* synthetic */ String $sent;

                    /* JADX WARN: Multi-variable type inference failed */
                    C01441(boolean z, MikaColors mikaColors, Function0<Unit> function0, MutableState<CallActionResult> mutableState, String str, String str2, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, CoroutineScope coroutineScope, State<? extends Function3<? super String, ? super String, ? super Continuation<? super CallActionResult>, ? extends Object>> state, String str3, String str4, String str5, MutableState<Boolean> mutableState4) {
                        this.$blocked = z;
                        this.$colors = mikaColors;
                        this.$onDismiss = function0;
                        this.$feedback$delegate = mutableState;
                        this.$invalid = str;
                        this.$batchLabel = str2;
                        this.$batch$delegate = mutableState2;
                        this.$input$delegate = mutableState3;
                        this.$scope = coroutineScope;
                        this.$sendCallback$delegate = state;
                        this.$callId = str3;
                        this.$sent = str4;
                        this.$failed = str5;
                        this.$sending$delegate = mutableState4;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$20$lambda$2$lambda$1(SemanticsPropertyReceiver semantics) {
                        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                        SemanticsPropertiesKt.m5615setLiveRegionhR3wRGc(semantics, LiveRegionMode.INSTANCE.m5589getPolite0phEisY());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$20$lambda$19$lambda$7$lambda$6$lambda$5(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, boolean z) {
                        CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$2(mutableState, z);
                        CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$5(mutableState2, "");
                        CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$11(mutableState3, null);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$20$lambda$19$lambda$7$lambda$4$lambda$3(String str, SemanticsPropertyReceiver semantics) {
                        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                        SemanticsPropertiesKt.setContentDescription(semantics, str);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$20$lambda$19$lambda$10$lambda$9(String str, MutableState mutableState, MutableState mutableState2, String value) {
                        Intrinsics.checkNotNullParameter(value, "value");
                        if (value.length() > 32) {
                            CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$11(mutableState2, new CallActionResult(false, str));
                            break;
                        }
                        String str2 = value;
                        int i = 0;
                        while (true) {
                            if (i >= str2.length()) {
                                CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$5(mutableState, value);
                                CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$11(mutableState2, null);
                                break;
                            }
                            if (!StringsKt.contains$default((CharSequence) "0123456789*#", str2.charAt(i), false, 2, (Object) null)) {
                                CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$11(mutableState2, new CallActionResult(false, str));
                                break;
                            }
                            i++;
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$20$lambda$19$lambda$13$lambda$12$lambda$11(char c, String str, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, boolean z, CoroutineScope coroutineScope, MutableState mutableState4, String str2, String str3, String str4, State state) {
                        if (CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$1(mutableState)) {
                            if (CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$4(mutableState2).length() < 32) {
                                CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$5(mutableState2, CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$4(mutableState2) + c);
                                CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$11(mutableState3, null);
                            } else {
                                CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$11(mutableState3, new CallActionResult(false, str));
                            }
                        } else {
                            CallDtmfKeypadKt.CallDtmfKeypadDialog$send(z, str, coroutineScope, mutableState3, mutableState4, str2, str3, str4, state, mutableState, mutableState2, String.valueOf(c));
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$20$lambda$19$lambda$18$lambda$15$lambda$14(MutableState mutableState, MutableState mutableState2) {
                        CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$5(mutableState, StringsKt.dropLast(CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$4(mutableState), 1));
                        CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$11(mutableState2, null);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16(MutableState mutableState, boolean z, String str, CoroutineScope coroutineScope, MutableState mutableState2, MutableState mutableState3, String str2, String str3, String str4, State state, MutableState mutableState4) {
                        CallDtmfKeypadKt.CallDtmfKeypadDialog$send(z, str, coroutineScope, mutableState2, mutableState3, str2, str3, str4, state, mutableState4, mutableState, CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$4(mutableState));
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public final void invoke(Composer composer, int i) {
                        boolean z;
                        String strStringResource;
                        final MutableState mutableState;
                        final MutableState mutableState2;
                        final MutableState mutableState3;
                        String str;
                        MutableState<CallActionResult> mutableState4;
                        boolean z2;
                        final MutableState mutableState5;
                        final MutableState mutableState6;
                        final String str2;
                        final MutableState mutableState7;
                        final MutableState mutableState8;
                        if ((i & 3) == 2 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1800399009, i, -1, "com.wangzan101.mika.calls.ui.CallDtmfKeypadDialog.<anonymous>.<anonymous> (CallDtmfKeypad.kt:80)");
                        }
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
                        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume = composer.consume(localConfiguration);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m683padding3ABfNKs(SizeKt.m716heightInVpY3zN4$default(modifierFillMaxWidth$default, 0.0f, Dp.m6302constructorimpl(RangesKt.coerceAtLeast(((Configuration) objConsume).screenHeightDp - 48, 160)), 1, null), Dp.m6302constructorimpl(16)), "call-dtmf-dialog");
                        float f = 8;
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                        boolean z3 = this.$blocked;
                        MikaColors mikaColors = this.$colors;
                        Function0<Unit> function0 = this.$onDismiss;
                        MutableState<CallActionResult> mutableState9 = this.$feedback$delegate;
                        final String str3 = this.$invalid;
                        final String str4 = this.$batchLabel;
                        MutableState<Boolean> mutableState10 = this.$batch$delegate;
                        MutableState<String> mutableState11 = this.$input$delegate;
                        CoroutineScope coroutineScope = this.$scope;
                        State<Function3<String, String, Continuation<? super CallActionResult>, Object>> state = this.$sendCallback$delegate;
                        String str5 = this.$callId;
                        String str6 = this.$sent;
                        String str7 = this.$failed;
                        final MutableState mutableState12 = this.$sending$delegate;
                        ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
                        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierTestTag);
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
                        Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
                        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default2);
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
                        CoroutineScope coroutineScope2 = coroutineScope;
                        State<Function3<String, String, Continuation<? super CallActionResult>, Object>> state2 = state;
                        String str8 = str5;
                        String str9 = str6;
                        String str10 = str7;
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_dtmf_title, composer, 0), RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getTitle(), composer, 0, 1572864, 65532);
                        float f2 = 48;
                        ButtonKt.TextButton(function0, TestTagKt.testTag(SizeKt.m716heightInVpY3zN4$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f2), 0.0f, 2, null), "call-dtmf-close"), false, null, null, null, null, null, null, ComposableSingletons$CallDtmfKeypadKt.INSTANCE.getLambda$187822954$app_release(), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        composer.startReplaceGroup(-818647183);
                        if (z3 || CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$10(mutableState9) != null) {
                            composer.startReplaceGroup(-818644668);
                            if (z3) {
                                z = false;
                                strStringResource = StringResources_androidKt.stringResource(R.string.calls_dtmf_sending, composer, 0);
                            } else {
                                z = false;
                                CallActionResult callActionResultCallDtmfKeypadDialog$lambda$10 = CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$10(mutableState9);
                                String message = callActionResultCallDtmfKeypadDialog$lambda$10 != null ? callActionResultCallDtmfKeypadDialog$lambda$10.getMessage() : null;
                                strStringResource = message == null ? "" : message;
                            }
                            composer.endReplaceGroup();
                            TextStyle caption = MikaType.INSTANCE.getCaption();
                            composer.startReplaceGroup(-818639146);
                            CallActionResult callActionResultCallDtmfKeypadDialog$lambda$11 = CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$10(mutableState9);
                            long ink2 = (callActionResultCallDtmfKeypadDialog$lambda$11 == null || callActionResultCallDtmfKeypadDialog$lambda$11.getOk()) ? mikaColors.getInk2() : MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getError();
                            composer.endReplaceGroup();
                            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            composer.startReplaceGroup(1849434622);
                            Object objRememberedValue = composer.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CallDtmfKeypadKt.AnonymousClass1.C01441.invoke$lambda$20$lambda$2$lambda$1((SemanticsPropertyReceiver) obj);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            TextKt.m2375Text4IGK_g(strStringResource, TestTagKt.testTag(SemanticsModifierKt.semantics$default(modifierFillMaxWidth$default3, z, (Function1) objRememberedValue, 1, null), "call-dtmf-status"), ink2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption, composer, 0, 1572864, 65528);
                        }
                        composer.endReplaceGroup();
                        Modifier modifierTestTag2 = TestTagKt.testTag(ScrollKt.verticalScroll$default(columnScopeInstance.weight(Modifier.INSTANCE, 1.0f, false), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null), "call-dtmf-body");
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                        ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer, 6);
                        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                        CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierTestTag2);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer.startReusableNode();
                        if (composer.getInserting()) {
                            composer.createNode(constructor3);
                        } else {
                            composer.useNode();
                        }
                        Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer);
                        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer, 48);
                        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                        CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default4);
                        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer.startReusableNode();
                        if (composer.getInserting()) {
                            composer.createNode(constructor4);
                        } else {
                            composer.useNode();
                        }
                        Composer composerM3335constructorimpl4 = Updater.m3335constructorimpl(composer);
                        Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                            composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                            composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        String str11 = "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo";
                        String str12 = "C101@5126L9:Row.kt#2w3rfo";
                        String str13 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                        String str14 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_dtmf_batch, composer, 0), RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer, 0, 1572864, 65532);
                        boolean zCallDtmfKeypadDialog$lambda$1 = CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$1(mutableState10);
                        boolean z4 = !z3;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        composer.startReplaceGroup(5004770);
                        boolean zChanged = composer.changed(str4);
                        Object objRememberedValue2 = composer.rememberedValue();
                        if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CallDtmfKeypadKt.AnonymousClass1.C01441.invoke$lambda$20$lambda$19$lambda$7$lambda$4$lambda$3(str4, (SemanticsPropertyReceiver) obj);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        composer.endReplaceGroup();
                        Modifier modifierTestTag3 = TestTagKt.testTag(SemanticsModifierKt.semantics$default(companion, false, (Function1) objRememberedValue2, 1, null), "call-dtmf-batch");
                        composer.startReplaceGroup(-1746271574);
                        Object objRememberedValue3 = composer.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            mutableState = mutableState10;
                            mutableState2 = mutableState9;
                            mutableState3 = mutableState11;
                            objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CallDtmfKeypadKt.AnonymousClass1.C01441.invoke$lambda$20$lambda$19$lambda$7$lambda$6$lambda$5(mutableState, mutableState3, mutableState2, ((Boolean) obj).booleanValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue3);
                        } else {
                            mutableState = mutableState10;
                            mutableState2 = mutableState9;
                            mutableState3 = mutableState11;
                        }
                        composer.endReplaceGroup();
                        MutableState<String> mutableState13 = mutableState3;
                        final MutableState mutableState14 = mutableState;
                        MutableState<CallActionResult> mutableState15 = mutableState2;
                        SwitchKt.Switch(zCallDtmfKeypadDialog$lambda$1, (Function1) objRememberedValue3, modifierTestTag3, null, z4, null, null, composer, 48, LocationRequestCompat.QUALITY_LOW_POWER);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$1(mutableState14) ? R.string.calls_dtmf_batch_hint : R.string.calls_dtmf_hint, composer, 0), (Modifier) null, mikaColors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 0, 1572864, 65530);
                        composer.startReplaceGroup(1319002183);
                        if (CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$1(mutableState14)) {
                            String strCallDtmfKeypadDialog$lambda$4 = CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$4(mutableState13);
                            boolean z5 = !z3;
                            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m6025getPhonePjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                            Modifier modifierTestTag4 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "call-dtmf-input");
                            composer.startReplaceGroup(-1746271574);
                            boolean zChanged2 = composer.changed(str3);
                            Object objRememberedValue4 = composer.rememberedValue();
                            if (zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                mutableState7 = mutableState13;
                                mutableState8 = mutableState15;
                                objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CallDtmfKeypadKt.AnonymousClass1.C01441.invoke$lambda$20$lambda$19$lambda$10$lambda$9(str3, mutableState7, mutableState8, (String) obj);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue4);
                            } else {
                                mutableState7 = mutableState13;
                                mutableState8 = mutableState15;
                            }
                            composer.endReplaceGroup();
                            mutableState13 = mutableState7;
                            mutableState4 = mutableState8;
                            str = str3;
                            z2 = z3;
                            TextFieldsKt.MikaTextField(strCallDtmfKeypadDialog$lambda$4, (Function1<? super String, Unit>) objRememberedValue4, modifierTestTag4, z5, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$CallDtmfKeypadKt.INSTANCE.getLambda$769833136$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, true, 0, 0, composer, 1573248, 12779520, 884656);
                        } else {
                            str = str3;
                            mutableState4 = mutableState15;
                            z2 = z3;
                        }
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(1319031464);
                        int i2 = 4;
                        int i3 = 0;
                        int i4 = 1;
                        int i5 = 2;
                        for (String str15 : CollectionsKt.listOf((Object[]) new String[]{"123", "456", "789", "*0#"})) {
                            Object obj = null;
                            float f3 = 0.0f;
                            Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i4, null);
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_6 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                            String str16 = str11;
                            ComposerKt.sourceInformationMarkerStart(composer, 693286680, str16);
                            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_6, Alignment.INSTANCE.getTop(), composer, 6);
                            String str17 = str14;
                            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, str17);
                            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer, i3);
                            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default5);
                            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                            String str18 = str13;
                            ComposerKt.sourceInformationMarkerStart(composer, -692256719, str18);
                            if (!(composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer.startReusableNode();
                            if (composer.getInserting()) {
                                composer.createNode(constructor5);
                            } else {
                                composer.useNode();
                            }
                            Composer composerM3335constructorimpl5 = Updater.m3335constructorimpl(composer);
                            Updater.m3342setimpl(composerM3335constructorimpl5, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                                composerM3335constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                                composerM3335constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                            String str19 = str12;
                            ComposerKt.sourceInformationMarkerStart(composer, -407840262, str19);
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            composer.startReplaceGroup(-428608327);
                            int length = str15.length();
                            int i6 = i3;
                            while (i6 < length) {
                                final char cCharAt = str15.charAt(i6);
                                final boolean z6 = z2;
                                boolean z7 = !z6;
                                RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
                                PaddingValues paddingValuesM677PaddingValuesYgX7TsA = PaddingKt.m677PaddingValuesYgX7TsA(Dp.m6302constructorimpl(i3), Dp.m6302constructorimpl(i2));
                                Modifier modifierTestTag5 = TestTagKt.testTag(SizeKt.m716heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6302constructorimpl(56), f3, i5, obj), "call-dtmf-key-" + cCharAt);
                                composer.startReplaceGroup(-1224400529);
                                String str20 = str;
                                final CoroutineScope coroutineScope3 = coroutineScope2;
                                String str21 = str18;
                                final State state3 = state2;
                                String str22 = str19;
                                final String str23 = str8;
                                final String str24 = str9;
                                final String str25 = str10;
                                boolean zChanged3 = composer.changed(cCharAt) | composer.changed(str20) | composer.changed(z6) | composer.changedInstance(coroutineScope3) | composer.changed(state3) | composer.changed(str23) | composer.changed(str24) | composer.changed(str25);
                                int i7 = i6;
                                Object objRememberedValue5 = composer.rememberedValue();
                                if (zChanged3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                    str2 = str20;
                                    final MutableState mutableState16 = mutableState13;
                                    final MutableState mutableState17 = mutableState4;
                                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1$$ExternalSyntheticLambda4
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return CallDtmfKeypadKt.AnonymousClass1.C01441.invoke$lambda$20$lambda$19$lambda$13$lambda$12$lambda$11(cCharAt, str2, mutableState14, mutableState16, mutableState17, z6, coroutineScope3, mutableState12, str23, str24, str25, state3);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue5);
                                } else {
                                    str2 = str20;
                                }
                                composer.endReplaceGroup();
                                ButtonKt.FilledTonalButton((Function0) objRememberedValue5, modifierTestTag5, z7, circleShape, null, null, null, paddingValuesM677PaddingValuesYgX7TsA, null, ComposableLambdaKt.rememberComposableLambda(-781643525, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1$1$3$3$2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope FilledTonalButton, Composer composer2, int i8) {
                                        Intrinsics.checkNotNullParameter(FilledTonalButton, "$this$FilledTonalButton");
                                        if ((i8 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-781643525, i8, -1, "com.wangzan101.mika.calls.ui.CallDtmfKeypadDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallDtmfKeypad.kt:149)");
                                        }
                                        TextKt.m2375Text4IGK_g(String.valueOf(cCharAt), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6184boximpl(TextAlign.INSTANCE.m6191getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getLargeTitle(), composer2, 0, 1572864, 65022);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 817889280, 368);
                                i6 = i7 + 1;
                                i3 = 0;
                                z2 = z6;
                                str15 = str15;
                                length = length;
                                str = str2;
                                str17 = str17;
                                str8 = str23;
                                str19 = str22;
                                state2 = state3;
                                str18 = str21;
                                str10 = str25;
                                str9 = str24;
                                coroutineScope2 = coroutineScope3;
                                obj = null;
                                f3 = 0.0f;
                                i5 = 2;
                                i2 = 4;
                            }
                            composer.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            str14 = str17;
                            str12 = str19;
                            str11 = str16;
                            str13 = str18;
                            i5 = 2;
                            i4 = 1;
                            i2 = 4;
                        }
                        int i8 = i3;
                        final CoroutineScope coroutineScope4 = coroutineScope2;
                        final State state4 = state2;
                        final String str26 = str8;
                        final String str27 = str9;
                        final String str28 = str10;
                        String str29 = str11;
                        String str30 = str12;
                        String str31 = str13;
                        String str32 = str14;
                        final String str33 = str;
                        final boolean z8 = z2;
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(1319072315);
                        if (CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$1(mutableState14)) {
                            Modifier modifierFillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_7 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                            ComposerKt.sourceInformationMarkerStart(composer, 693286680, str29);
                            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_7, Alignment.INSTANCE.getTop(), composer, 6);
                            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, str32);
                            int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer, i8);
                            CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default6);
                            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer, -692256719, str31);
                            if (!(composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer.startReusableNode();
                            if (composer.getInserting()) {
                                composer.createNode(constructor6);
                            } else {
                                composer.useNode();
                            }
                            Composer composerM3335constructorimpl6 = Updater.m3335constructorimpl(composer);
                            Updater.m3342setimpl(composerM3335constructorimpl6, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                                composerM3335constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                                composerM3335constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer, -407840262, str30);
                            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            int i9 = (z8 || CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$4(mutableState13).length() <= 0) ? i8 : 1;
                            Modifier modifierTestTag6 = TestTagKt.testTag(SizeKt.m716heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6302constructorimpl(f2), 0.0f, 2, null), "call-dtmf-delete");
                            composer.startReplaceGroup(-1633490746);
                            Object objRememberedValue6 = composer.rememberedValue();
                            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                mutableState5 = mutableState4;
                                mutableState6 = mutableState13;
                                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CallDtmfKeypadKt.AnonymousClass1.C01441.invoke$lambda$20$lambda$19$lambda$18$lambda$15$lambda$14(mutableState6, mutableState5);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue6);
                            } else {
                                mutableState5 = mutableState4;
                                mutableState6 = mutableState13;
                            }
                            composer.endReplaceGroup();
                            final MutableState mutableState18 = mutableState6;
                            final MutableState mutableState19 = mutableState5;
                            ButtonKt.OutlinedButton((Function0) objRememberedValue6, modifierTestTag6, i9, null, null, null, null, null, null, ComposableSingletons$CallDtmfKeypadKt.INSTANCE.m6956getLambda$1872813555$app_release(), composer, 805306374, TarConstants.SPARSELEN_GNU_SPARSE);
                            boolean z9 = !z8 && CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$4(mutableState18).length() > 0;
                            Modifier modifierTestTag7 = TestTagKt.testTag(SizeKt.m716heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6302constructorimpl(f2), 0.0f, 2, null), "call-dtmf-send");
                            composer.startReplaceGroup(-1224400529);
                            boolean zChanged4 = composer.changed(z8) | composer.changed(str33) | composer.changedInstance(coroutineScope4) | composer.changed(state4) | composer.changed(str26) | composer.changed(str27) | composer.changed(str28);
                            Object objRememberedValue7 = composer.rememberedValue();
                            if (zChanged4 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$CallDtmfKeypadDialog$1$1$$ExternalSyntheticLambda6
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CallDtmfKeypadKt.AnonymousClass1.C01441.invoke$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16(mutableState18, z8, str33, coroutineScope4, mutableState19, mutableState12, str26, str27, str28, state4, mutableState14);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue7);
                            }
                            composer.endReplaceGroup();
                            ButtonKt.Button((Function0) objRememberedValue7, modifierTestTag7, z9, null, null, null, null, null, null, ComposableSingletons$CallDtmfKeypadKt.INSTANCE.m6955getLambda$1821189297$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, TarConstants.SPARSELEN_GNU_SPARSE);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                        }
                        composer.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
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

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i6) {
                    if ((i6 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1048313146, i6, -1, "com.wangzan101.mika.calls.ui.CallDtmfKeypadDialog.<anonymous> (CallDtmfKeypad.kt:79)");
                    }
                    SurfaceKt.m2225SurfaceT9BRK9s(null, MikaShapes.INSTANCE.getCard(), colors3.getSurface(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1800399009, true, new C01441(z7, colors3, onDismiss, mutableState10, strStringResource11, strStringResource12, mutableState8, mutableState9, coroutineScope3, stateRememberUpdatedState3, callId, strStringResource10, strStringResource9, mutableState), composer3, 54), composer3, 12582960, 121);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            };
            composer2 = composerStartRestartGroup;
            AndroidDialog_androidKt.Dialog(onDismiss, null, ComposableLambdaKt.rememberComposableLambda(-1048313146, true, function4, composer2, 54), composer2, ((i4 >> 3) & 14) | 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z2 = z3;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallDtmfKeypadKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallDtmfKeypadKt.CallDtmfKeypadDialog$lambda$14(callId, onDismiss, onSend, z2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CallDtmfKeypadDialog$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallDtmfKeypadDialog$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String CallDtmfKeypadDialog$lambda$4(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean CallDtmfKeypadDialog$lambda$7(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallDtmfKeypadDialog$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CallActionResult CallDtmfKeypadDialog$lambda$10(MutableState<CallActionResult> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallDtmfKeypadDialog$send(boolean z, String str, CoroutineScope coroutineScope, MutableState<CallActionResult> mutableState, MutableState<Boolean> mutableState2, String str2, String str3, String str4, State<? extends Function3<? super String, ? super String, ? super Continuation<? super CallActionResult>, ? extends Object>> state, MutableState<Boolean> mutableState3, MutableState<String> mutableState4, String str5) {
        if (z) {
            return;
        }
        String str6 = str5;
        if (str6.length() == 0) {
            return;
        }
        if (str5.length() <= 32) {
            for (int i = 0; i < str6.length(); i++) {
                if (StringsKt.contains$default((CharSequence) "0123456789*#", str6.charAt(i), false, 2, (Object) null)) {
                }
            }
            CallDtmfKeypadDialog$lambda$8(mutableState2, true);
            mutableState.setValue(null);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CallDtmfKeypadKt$CallDtmfKeypadDialog$send$2(str2, str5, str3, str4, state, mutableState, mutableState3, mutableState4, mutableState2, null), 3, null);
            return;
        }
        mutableState.setValue(new CallActionResult(false, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallDtmfKeypadDialog$lambda$5(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallDtmfKeypadDialog$lambda$11(MutableState<CallActionResult> mutableState, CallActionResult callActionResult) {
        mutableState.setValue(callActionResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function3<String, String, Continuation<? super CallActionResult>, Object> CallDtmfKeypadDialog$lambda$12(State<? extends Function3<? super String, ? super String, ? super Continuation<? super CallActionResult>, ? extends Object>> state) {
        return (Function3) state.getValue();
    }
}
